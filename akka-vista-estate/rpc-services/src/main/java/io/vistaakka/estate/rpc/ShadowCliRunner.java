package io.vistaakka.estate.rpc;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.mumps.AkkaMumpsTailRuntime;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

/**
 * CLI batch runner executed on build-node to evaluate both:
 *  - Tier 1 (IDIOMATIC_AKKA): translated Java 21 Akka RPC services, and
 *  - Tier 2 (AKKA_TAIL_SHIM): self-shrinking pure-JVM AkkaMumpsTailRuntime (zero YottaDB)
 * against live va-east ground truth.
 */
public final class ShadowCliRunner {
  public record InputItem(String pkg_prefix, String ien, String name, List<String> args) {}

  public static void main(String[] args) throws Exception {
    if (args.length < 3) {
      System.err.println("Usage: ShadowCliRunner <globals.tsv> <requests.jsonl> <outputs.jsonl> [--data-dir=<dir>] [--tier1-only]");
      System.exit(1);
    }
    Path globalsPath = Path.of(args[0]);
    Path reqPath = Path.of(args[1]);
    Path outPath = Path.of(args[2]);
    Path dataDir = null;
    boolean tier1Only = false;
    for (int i = 3; i < args.length; i++) {
      if (args[i].startsWith("--data-dir=")) {
        dataDir = Path.of(args[i].substring("--data-dir=".length()));
      } else if ("--tier1-only".equals(args[i])) {
        tier1Only = true;
      }
    }

    VistaGlobalStore store = VistaGlobalStore.loadTsv(globalsPath);
    AkkaMumpsTailRuntime tailRuntime = null;
    Set<String> tier1Certified = Set.of();
    if (!tier1Only && dataDir != null && Files.isDirectory(dataDir)) {
      tailRuntime = AkkaMumpsTailRuntime.loadFromDataDir(dataDir, store);
      Path certPath = dataDir.resolve("tier1_certified_rpcs.txt");
      if (Files.exists(certPath)) {
        tier1Certified = RpcServiceRegistry.loadTier1Certified(certPath);
      }
    } else {
      // Even in --tier1-only mode, attach projected multi-subscript tree if present so graduated Tier-1 services can query it directly
      Path treeCandidate = io.vistaakka.estate.mumps.MumpsGlobalTree.resolveTreePath(dataDir != null ? dataDir : globalsPath.toAbsolutePath().getParent());
      if (Files.exists(treeCandidate)) {
        store.attachTree(io.vistaakka.estate.mumps.MumpsGlobalTree.loadTreeTsv(treeCandidate));
      }
    }

    ObjectMapper om = new ObjectMapper();
    List<InputItem> items = new ArrayList<>();
    try (BufferedReader br = Files.newBufferedReader(reqPath)) {
      String line;
      while ((line = br.readLine()) != null) {
        if (line.isBlank()) continue;
        items.add(om.readValue(line, InputItem.class));
      }
    }

    final AkkaMumpsTailRuntime finalTail = tailRuntime;
    final Set<String> finalCert = tier1Certified;
    int threads = Math.min(24, Math.max(4, Runtime.getRuntime().availableProcessors()));
    ExecutorService pool = Executors.newFixedThreadPool(threads);
    List<Future<String>> futures = new ArrayList<>(items.size());
    for (InputItem item : items) {
      Callable<String> task = () -> {
        var req = new VistaRpc.RpcRequest(
            item.name(), "va-east", "1",
            item.args() == null ? List.of() : item.args(),
            store.raw());
        var res = (finalTail != null)
            ? RpcServiceRegistry.dispatchWithTier(req, store, finalTail, finalCert)
            : new RpcServiceRegistry.DispatchResult(RpcServiceRegistry.dispatch(req, store), null);
        var resp = res.response();
        Map<String, Object> outObj = new LinkedHashMap<>();
        outObj.put("pkg_prefix", item.pkg_prefix() == null ? "" : item.pkg_prefix());
        outObj.put("ien", item.ien() == null ? "" : item.ien());
        outObj.put("name", item.name());
        outObj.put("supported", resp.supported());
        outObj.put("return_type", resp.returnType());
        outObj.put("execution_tier", resp.executionTier());
        outObj.put("lines", resp.lines());
        if (res.trace() != null) {
          outObj.put("globals_read", res.trace().globalsRead());
          outObj.put("routines_called", res.trace().routinesCalled());
          if (!res.trace().missingRoutines().isEmpty()) outObj.put("missing_routines", res.trace().missingRoutines());
          if (!res.trace().emptyGlobals().isEmpty()) outObj.put("empty_globals", res.trace().emptyGlobals());
          outObj.put("steps", res.trace().stepsExecuted());
          outObj.put("budget_exceeded", res.trace().budgetExceeded());
          if (!res.trace().error().isEmpty()) {
            outObj.put("error", res.trace().error());
          }
        }
        return om.writeValueAsString(outObj);
      };
      futures.add(pool.submit(task));
    }

    int total = 0;
    try (BufferedWriter bw = Files.newBufferedWriter(outPath)) {
      for (Future<String> f : futures) {
        bw.write(f.get());
        bw.newLine();
        total++;
      }
    } finally {
      pool.shutdown();
    }
    System.out.println("SHADOW_RUNNER_DONE total=" + total
        + " registered_rpcs=" + RpcServiceRegistry.rpcCount()
        + " tier1_certified=" + tier1Certified.size()
        + " tail_entrypoints=" + (tailRuntime == null ? 0 : tailRuntime.registeredEntrypoints()));
  }
}
