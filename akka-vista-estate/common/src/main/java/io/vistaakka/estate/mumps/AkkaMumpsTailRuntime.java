package io.vistaakka.estate.mumps;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.mumps.MumpsExprEval.VarRef;
import io.vistaakka.estate.mumps.MumpsInterpreter.CallArg;
import io.vistaakka.estate.mumps.MumpsInterpreter.ExecutionTrace;
import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Self-shrinking pure-JVM MUMPS compatibility engine (Tier 2: AKKA_TAIL_SHIM) for frozen long-tail
 * VistA RPCs on Akka — zero YottaDB required. Executes against an Akka-projected MumpsGlobalTree +
 * bundled VEHU .m routines with a strict per-RPC instruction budget and dynamic ExecutionTrace.
 */
public final class AkkaMumpsTailRuntime {

  public record RpcEntrypoint(String rpcName, String tag, String routine, String returnType) {}

  public record TailExecResult(VistaRpc.RpcResponse response, ExecutionTrace trace) {}

  private final MumpsGlobalTree baseTree;
  private final MumpsRoutineLoader routineLoader;
  private final VistaGlobalStore flatStore;
  private final Map<String, RpcEntrypoint> entrypoints;
  private final int maxSteps;

  public AkkaMumpsTailRuntime(
      MumpsGlobalTree baseTree,
      MumpsRoutineLoader routineLoader,
      VistaGlobalStore flatStore,
      Map<String, RpcEntrypoint> entrypoints,
      int maxSteps) {
    this.baseTree = baseTree == null ? MumpsGlobalTree.empty() : baseTree;
    this.routineLoader = routineLoader == null ? new MumpsRoutineLoader() : routineLoader;
    this.flatStore = flatStore == null ? VistaGlobalStore.empty() : flatStore;
    this.entrypoints = entrypoints == null ? Map.of() : entrypoints;
    this.maxSteps = maxSteps > 0 ? maxSteps : 2_000_000;
  }

  /** Auto-discover and load docs/data/{va_east_global_tree.tsv.gz|.tsv, vehu_tail_routines.zip, rpc_entry_catalog.tsv}. */
  public static AkkaMumpsTailRuntime loadFromDataDir(Path dataDir, VistaGlobalStore flatStore) throws IOException {
    Path treePath = MumpsGlobalTree.resolveTreePath(dataDir);
    Path zipPath = dataDir.resolve("vehu_tail_routines.zip");
    Path catPath = dataDir.resolve("rpc_entry_catalog.tsv");
    MumpsGlobalTree tree = (treePath != null && Files.exists(treePath)) ? MumpsGlobalTree.loadTreeTsv(treePath) : MumpsGlobalTree.empty();
    if (flatStore != null) {
      flatStore.attachTree(tree);
    }
    MumpsRoutineLoader loader = Files.exists(zipPath) ? new MumpsRoutineLoader(zipPath) : new MumpsRoutineLoader();
    Map<String, RpcEntrypoint> cat = Files.exists(catPath) ? loadEntryCatalog(catPath) : Map.of();
    return new AkkaMumpsTailRuntime(tree, loader, flatStore, cat, 2_000_000);
  }

  public static Map<String, RpcEntrypoint> loadEntryCatalog(Path catalogTsv) throws IOException {
    Map<String, RpcEntrypoint> map = new LinkedHashMap<>();
    try (BufferedReader br = Files.newBufferedReader(catalogTsv, StandardCharsets.UTF_8)) {
      String line;
      while ((line = br.readLine()) != null) {
        if (line.isBlank()) continue;
        String[] c = line.split("\t", 4);
        if (c.length < 4) continue;
        map.put(c[0], new RpcEntrypoint(c[0], c[1], c[2], c[3]));
      }
    }
    return Collections.unmodifiableMap(map);
  }

  public int registeredEntrypoints() {
    return entrypoints.size();
  }

  public int loadedGlobalRoots() {
    return baseTree.rootCount();
  }

  public boolean hasEntrypoint(String rpcName) {
    return entrypoints.containsKey(rpcName);
  }

  public TailExecResult execute(VistaRpc.RpcRequest req) {
    long t0 = System.nanoTime();
    RpcEntrypoint ep = entrypoints.get(req.rpcName());
    if (ep == null) {
      return new TailExecResult(
          VistaRpc.RpcResponse.unsupported(req.rpcName(), "No MUMPS entrypoint in rpc_entry_catalog.tsv"),
          new ExecutionTrace(List.of(), List.of(), List.of(), List.of(), 0, 0, false, "NO_ENTRYPOINT"));
    }
    return executeEntrypoint(ep, req.duz(), req.duz2(), req.args(), t0);
  }

  private static final String RET_VAR = "%VISTARET";

  public TailExecResult executeEntrypoint(RpcEntrypoint ep, String duz, String duz2, List<String> args, long startNanos) {
    MumpsInterpreter interp = new MumpsInterpreter(baseTree, routineLoader, flatStore, maxSteps, 128);
    interp.initVistaKernelEnv(duz, duz2);
    String rtNorm = ep.returnType() == null ? "" : ep.returnType().trim().toUpperCase();
    // Match VistA RPC Broker & ZVISTARPC.m: GLOBAL ARRAY (4) pre-initializes output ref=$NA(^TMP("ZVISTARPC",$J))
    // Use unique %VISTARET caller root so RPCs that NEW Y (scratch var) never clobber the pass-by-ref RPC return!
    if ("4".equals(rtNorm) || "GLOBAL ARRAY".equals(rtNorm)) {
      interp.setLocal(RET_VAR, List.of(), "^TMP(\"ZVISTARPC\",10001)");
    }

    List<CallArg> callArgs = new ArrayList<>();
    callArgs.add(CallArg.byRef(RET_VAR));
    if (args != null) {
      for (String a : args) {
        callArgs.add(CallArg.byVal(a));
      }
    }

    String errMsg = "";
    try {
      interp.callDo(ep.tag(), ep.routine(), callArgs);
    } catch (Exception ex) {
      errMsg = ex.getClass().getSimpleName() + ": " + ex.getMessage();
    }

    List<String> lines = extractRpcOutput(interp, ep.returnType());
    String rtype = ep.returnType() == null ? "ARRAY" : ep.returnType().toUpperCase();
    VistaRpc.RpcResponse resp;
    if (("SINGLE VALUE".equals(rtype) || "1".equals(rtype)) && lines.size() <= 1) {
      String single = lines.isEmpty() ? "" : lines.get(0);
      resp = VistaRpc.RpcResponse.single(ep.rpcName(), single, VistaRpc.TIER_AKKA_TAIL_SHIM);
    } else if (lines.isEmpty()) {
      resp = VistaRpc.RpcResponse.empty(ep.rpcName(), VistaRpc.TIER_AKKA_TAIL_SHIM);
    } else {
      resp = VistaRpc.RpcResponse.array(ep.rpcName(), lines, VistaRpc.TIER_AKKA_TAIL_SHIM);
    }
    return new TailExecResult(resp, interp.buildTrace(startNanos, errMsg));
  }

  private static List<String> extractRpcOutput(MumpsInterpreter interp, String returnType) {
    String rt = returnType == null ? "" : returnType.trim().toUpperCase();
    // 1. SINGLE VALUE (if scalar is empty but array children exist, emit children like VistA ZVISTARPC $D(Y)>1)
    if ("1".equals(rt) || "SINGLE VALUE".equals(rt)) {
      String v = interp.getLocal(RET_VAR, List.of());
      if (!v.isEmpty()) return List.of(v);
      MumpsGlobalTree.Node yNode = interp.getLocalNode(RET_VAR);
      if (yNode != null && yNode.children != null && !yNode.children.isEmpty()) {
        List<String> out = new ArrayList<>();
        for (var e : yNode.children.entrySet()) {
          if (e.getValue().value != null) out.add(e.getValue().value);
        }
        if (!out.isEmpty()) return out;
      }
      return List.of(v);
    }
    // 4. GLOBAL ARRAY / 5. GLOBAL INSTANCE (RET_VAR holds a global reference string like "^TMP(\"OR\",10001)")
    String yScalar = interp.getLocal(RET_VAR, List.of());
    if (("4".equals(rt) || "GLOBAL ARRAY".equals(rt) || "5".equals(rt) || "GLOBAL INSTANCE".equals(rt))
        && yScalar.startsWith("^")) {
      return extractGlobalOutput(interp, yScalar, "5".equals(rt) || "GLOBAL INSTANCE".equals(rt));
    }
    // 2. ARRAY / 3. WORD PROCESSING (or fallback if RET_VAR has local subscripts)
    MumpsGlobalTree.Node yNode = interp.getLocalNode(RET_VAR);
    if (yNode != null && yNode.children != null && !yNode.children.isEmpty()) {
      List<String> out = new ArrayList<>();
      for (var e : yNode.children.entrySet()) {
        MumpsGlobalTree.Node child = e.getValue();
        if (child.value != null) {
          out.add(child.value);
        } else if (child.children != null && child.children.containsKey("0")) {
          String v0 = child.children.get("0").value;
          if (v0 != null) out.add(v0);
        }
      }
      return out;
    }
    // If returnType was ARRAY/WP but routine returned a global reference string in Y
    if (yScalar.startsWith("^")) {
      return extractGlobalOutput(interp, yScalar, false);
    }
    if (!yScalar.isEmpty()) {
      return List.of(yScalar);
    }
    return List.of();
  }

  private static List<String> extractGlobalOutput(MumpsInterpreter interp, String globalRef, boolean singleInstance) {
    MumpsExprEval ev = new MumpsExprEval(interp);
    VarRef vr = ev.parseVarRefFromString(globalRef);
    if (vr == null || !vr.isGlobal()) return List.of();
    if (singleInstance) {
      return List.of(interp.getGlobals().get(vr.name(), vr.subs()));
    }
    List<String> out = new ArrayList<>();
    String key = "";
    int guard = 0;
    while (guard++ < 5000) {
      List<String> probe = new ArrayList<>(vr.subs().size() + 1);
      probe.addAll(vr.subs());
      probe.add(key);
      key = interp.getGlobals().order(vr.name(), probe, 1);
      if (key.isEmpty()) break;
      List<String> full = new ArrayList<>(vr.subs().size() + 1);
      full.addAll(vr.subs());
      full.add(key);
      out.add(interp.getGlobals().get(vr.name(), full));
    }
    return out;
  }
}
