package io.vistaakka.estate.rpc;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;
import io.vistaakka.estate.mumps.AkkaMumpsTailRuntime;
import io.vistaakka.estate.mumps.MumpsInterpreter.ExecutionTrace;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/** Central registry of all 231 translated VistA RPC service shards across all active RPC-bearing packages. */
public final class RpcServiceRegistry {
  private static final List<VistaRpcService> SERVICES = List.of(
        new OR170S01RpcService(),
        new OR170S02RpcService(),
        new OR170S03RpcService(),
        new OR170S04RpcService(),
        new OR170S05RpcService(),
        new OR170S06RpcService(),
        new OR170S07RpcService(),
        new OR170S08RpcService(),
        new OR170S09RpcService(),
        new OR170S10RpcService(),
        new OR170S11RpcService(),
        new OR170S12RpcService(),
        new OR170S13RpcService(),
        new OR170S14RpcService(),
        new OR170S15RpcService(),
        new OR170S16RpcService(),
        new OR170S17RpcService(),
        new OR170S18RpcService(),
        new OR170S19RpcService(),
        new OR170S20RpcService(),
        new OR170S21RpcService(),
        new OR170S22RpcService(),
        new OR170S23RpcService(),
        new OR170S24RpcService(),
        new OR170S25RpcService(),
        new OR170S26RpcService(),
        new OR170S27RpcService(),
        new OR170S28RpcService(),
        new OR170S29RpcService(),
        new OR170S30RpcService(),
        new OR170S31RpcService(),
        new OR170S32RpcService(),
        new OR170S33RpcService(),
        new OR170S34RpcService(),
        new OR170S35RpcService(),
        new OR170S36RpcService(),
        new OR170S37RpcService(),
        new OR170S38RpcService(),
        new OR170S39RpcService(),
        new OR170S40RpcService(),
        new OR170S41RpcService(),
        new OR170S42RpcService(),
        new OR170S43RpcService(),
        new OR170S44RpcService(),
        new OR170S45RpcService(),
        new OR170S46RpcService(),
        new OR170S47RpcService(),
        new SD16S01RpcService(),
        new SD16S02RpcService(),
        new SD16S03RpcService(),
        new SD16S04RpcService(),
        new SD16S05RpcService(),
        new SD16S06RpcService(),
        new SD16S07RpcService(),
        new SD16S08RpcService(),
        new SD16S09RpcService(),
        new SD16S10RpcService(),
        new SD16S11RpcService(),
        new SD16S12RpcService(),
        new SD16S13RpcService(),
        new SD16S14RpcService(),
        new SD16S15RpcService(),
        new SD16S16RpcService(),
        new SD16S17RpcService(),
        new SD16S18RpcService(),
        new SD16S19RpcService(),
        new SD16S20RpcService(),
        new SD16S21RpcService(),
        new SD16S22RpcService(),
        new SD16S23RpcService(),
        new SD16S24RpcService(),
        new SD16S25RpcService(),
        new SD16S26RpcService(),
        new SD16S27RpcService(),
        new SD16S28RpcService(),
        new SD16S29RpcService(),
        new MAG530S01RpcService(),
        new MAG530S02RpcService(),
        new MAG530S03RpcService(),
        new MAG530S04RpcService(),
        new MAG530S05RpcService(),
        new MAG530S06RpcService(),
        new MAG530S07RpcService(),
        new MAG530S08RpcService(),
        new MAG530S09RpcService(),
        new MAG530S10RpcService(),
        new MAG530S11RpcService(),
        new MAG530S12RpcService(),
        new MAG530S13RpcService(),
        new MAG530S14RpcService(),
        new MAG530S15RpcService(),
        new MAG530S16RpcService(),
        new MAG530S17RpcService(),
        new MAG530S18RpcService(),
        new MAG530S19RpcService(),
        new MAG530S20RpcService(),
        new MAG530S21RpcService(),
        new MAG530S22RpcService(),
        new MAG530S23RpcService(),
        new DVBA173S01RpcService(),
        new DVBA173S02RpcService(),
        new DVBA173S03RpcService(),
        new DVBA173S04RpcService(),
        new DVBA173S05RpcService(),
        new DVBA173S06RpcService(),
        new DVBA173S07RpcService(),
        new DVBA173S08RpcService(),
        new DVBA173S09RpcService(),
        new VEJD555S01RpcService(),
        new VEJD555S02RpcService(),
        new VEJD555S03RpcService(),
        new VEJD555S04RpcService(),
        new VEJD555S05RpcService(),
        new VEJD555S06RpcService(),
        new VEJD555S07RpcService(),
        new DSIR552S01RpcService(),
        new DSIR552S02RpcService(),
        new DSIR552S03RpcService(),
        new DSIR552S04RpcService(),
        new DSIR552S05RpcService(),
        new TIU516S01RpcService(),
        new TIU516S02RpcService(),
        new TIU516S03RpcService(),
        new TIU516S04RpcService(),
        new TIU516S05RpcService(),
        new TIU516S06RpcService(),
        new YT2S01RpcService(),
        new YT2S02RpcService(),
        new YT2S03RpcService(),
        new YT2S04RpcService(),
        new YT2S05RpcService(),
        new DSIC556S01RpcService(),
        new DSIC556S02RpcService(),
        new DSIC556S03RpcService(),
        new DSIC556S04RpcService(),
        new DENT58S01RpcService(),
        new DENT58S02RpcService(),
        new DENT58S03RpcService(),
        new DENT58S04RpcService(),
        new DSIV568S01RpcService(),
        new DSIV568S02RpcService(),
        new DSIV568S03RpcService(),
        new DSIV568S04RpcService(),
        new OOPS523S01RpcService(),
        new OOPS523S02RpcService(),
        new OOPS523S03RpcService(),
        new CRHD562S01RpcService(),
        new CRHD562S02RpcService(),
        new CRHD562S03RpcService(),
        new RMPR249S01RpcService(),
        new RMPR249S02RpcService(),
        new RMPR249S03RpcService(),
        new ROR540S01RpcService(),
        new ROR540S02RpcService(),
        new ROR540S03RpcService(),
        new VIAB577S01RpcService(),
        new VIAB577S02RpcService(),
        new EC499S01RpcService(),
        new EC499S02RpcService(),
        new PSB533S01RpcService(),
        new PSB533S02RpcService(),
        new XU163S01RpcService(),
        new XU163S02RpcService(),
        new HMP578S01RpcService(),
        new HMP578S02RpcService(),
        new NUPA573S01RpcService(),
        new NUPA573S02RpcService(),
        new XWB501S01RpcService(),
        new XWB501S02RpcService(),
        new VPS574S01RpcService(),
        new VPS574S02RpcService(),
        new KMPD547S01RpcService(),
        new KMPD547S02RpcService(),
        new IB192S01RpcService(),
        new IB192S02RpcService(),
        new PXRM534S01RpcService(),
        new PSOE355S01RpcService(),
        new PSOE355S02RpcService(),
        new DG114S01RpcService(),
        new ISI593S01RpcService(),
        new MD557S01RpcService(),
        new PX507S01RpcService(),
        new XT349S01RpcService(),
        new MBAA576S01RpcService(),
        new MPIF537S01RpcService(),
        new RMIM548S01RpcService(),
        new Z12S01RpcService(),
        new ANRV521S01RpcService(),
        new IBD485S01RpcService(),
        new XHD544S01RpcService(),
        new PSO141S01RpcService(),
        new VBEC565S01RpcService(),
        new XOBV542S01RpcService(),
        new VA44S01RpcService(),
        new VIAA579S01RpcService(),
        new DI309S01RpcService(),
        new MHV558S01RpcService(),
        new WV522S01RpcService(),
        new RA31S01RpcService(),
        new DPT105S01RpcService(),
        new WEBG587S01RpcService(),
        new ACKQ509S01RpcService(),
        new RG525S01RpcService(),
        new XOBE561S01RpcService(),
        new BPS553S01RpcService(),
        new ORRC545S01RpcService(),
        new VPR572S01RpcService(),
        new ZLV575S01RpcService(),
        new EDP570S01RpcService(),
        new GMRC294S01RpcService(),
        new PRC121S01RpcService(),
        new PSS517S01RpcService(),
        new YSA481S01RpcService(),
        new GMPL402S01RpcService(),
        new PRPF151S01RpcService(),
        new PRS230S01RpcService(),
        new XQ94S01RpcService(),
        new YS166S01RpcService(),
        new CWMA566S01RpcService(),
        new DGBT546S01RpcService(),
        new DVB135S01RpcService(),
        new EAS538S01RpcService(),
        new FSC524S01RpcService(),
        new LHS590S01RpcService(),
        new NHIN581S01RpcService(),
        new ONC150S01RpcService(),
        new PRCA261S01RpcService(),
        new PSA287S01RpcService(),
        new PSN136S01RpcService(),
        new RMPF248S01RpcService(),
        new WII564S01RpcService()
  );

  private static final Map<String, VistaRpcService> BY_RPC = buildIndex();

  private static Map<String, VistaRpcService> buildIndex() {
    Map<String, VistaRpcService> map = new LinkedHashMap<>();
    for (VistaRpcService s : SERVICES) {
      for (String rpc : s.supportedRpcs()) {
        map.putIfAbsent(rpc, s);
      }
    }
    return Map.copyOf(map);
  }

  public static int serviceCount() { return SERVICES.size(); }
  public static int rpcCount() { return BY_RPC.size(); }
  public static boolean supports(String rpcName) { return BY_RPC.containsKey(rpcName); }

  public record DispatchResult(VistaRpc.RpcResponse response, ExecutionTrace trace) {}

  public static Set<String> loadTier1Certified(Path file) throws IOException {
    if (file == null || !Files.exists(file)) return Set.of();
    Set<String> set = new HashSet<>();
    for (String ln : Files.readAllLines(file, StandardCharsets.UTF_8)) {
      String t = ln.trim();
      if (!t.isEmpty() && !t.startsWith("#")) set.add(t);
    }
    return Set.copyOf(set);
  }

  public static VistaRpc.RpcResponse dispatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
    VistaRpcService svc = BY_RPC.get(req.rpcName());
    if (svc == null) {
      return VistaRpc.RpcResponse.unsupported(req.rpcName(), "No translated service registered");
    }
    try {
      return svc.execute(req, store);
    } catch (Exception ex) {
      return VistaRpc.RpcResponse.unsupported(req.rpcName(), "Execution error: " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
    }
  }

  /**
   * Explicit, auditable self-shrinking 2-tier dispatch:
   *  - Tier 1 (IDIOMATIC_AKKA): Always executes idiomatic translated Java for every certified 0-diff RPC (zero MUMPS!).
   *  - Tier 2 (AKKA_TAIL_SHIM): Routes ONLY ungraduated long-tail RPCs to sandboxed pure-JVM AkkaMumpsTailRuntime (zero YottaDB!).
   */
  public static DispatchResult dispatchWithTier(
      VistaRpc.RpcRequest req,
      VistaGlobalStore store,
      AkkaMumpsTailRuntime tailRuntime,
      Set<String> tier1Certified) {
    String rpc = req.rpcName();
    boolean useTier1 = tier1Certified == null
        || tier1Certified.isEmpty()
        || tier1Certified.contains(rpc)
        || tailRuntime == null
        || !tailRuntime.hasEntrypoint(rpc);
    if (useTier1) {
      return new DispatchResult(dispatch(req, store), null);
    }
    var tailRes = tailRuntime.execute(req);
    return new DispatchResult(tailRes.response(), tailRes.trace());
  }
}
