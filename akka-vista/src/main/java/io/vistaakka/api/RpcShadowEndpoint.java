package io.vistaakka.api;

import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.Get;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.annotations.http.Post;
import akka.javasdk.http.AbstractHttpEndpoint;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.mumps.AkkaMumpsTailRuntime;
import io.vistaakka.estate.rpc.RpcServiceRegistry;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Live 4,340-RPC Shadow Execution Endpoint wiring BOTH:
 *  - Tier 1 (IDIOMATIC_AKKA): all 231 compiled idiomatic akka-vista-rpc-services shards, and
 *  - Tier 2 (AKKA_TAIL_SHIM): self-shrinking pure-JVM AkkaMumpsTailRuntime (zero YottaDB)
 * directly into the live Akka SDK 3.7.3 runtime on akka-node:9000.
 */
@HttpEndpoint("/api/rpc")
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
public class RpcShadowEndpoint extends AbstractHttpEndpoint {

  private static final Logger logger = LoggerFactory.getLogger(RpcShadowEndpoint.class);
  private static volatile VistaGlobalStore cachedStore;
  private static volatile AkkaMumpsTailRuntime cachedTailRuntime;
  private static volatile Set<String> cachedTier1Certified = Set.of();
  private static volatile boolean tailInitialized = false;

  public record ShadowExecRequest(String rpcName, String site, List<String> args) {}

  private static Path resolveDataDir() {
    List<Path> candidates = List.of(
        Path.of(System.getProperty("user.home"), "vista-akka/docs/data"),
        Path.of("../docs/data"),
        Path.of("docs/data"));
    for (Path p : candidates) {
      if (Files.exists(p.resolve("va_east_globals_full.tsv"))) {
        return p;
      }
    }
    return null;
  }

  private static VistaGlobalStore getStore() {
    VistaGlobalStore s = cachedStore;
    if (s != null) return s;
    synchronized (RpcShadowEndpoint.class) {
      if (cachedStore != null) return cachedStore;
      Path dataDir = resolveDataDir();
      if (dataDir != null) {
        try {
          cachedStore = VistaGlobalStore.loadTsv(dataDir.resolve("va_east_globals_full.tsv"));
          logger.info("[RpcShadowEndpoint] Loaded {} VistA globals from {}", cachedStore.globalCount(), dataDir);
          return cachedStore;
        } catch (Exception ex) {
          logger.warn("[RpcShadowEndpoint] Failed loading globals from {}: {}", dataDir, ex.getMessage());
        }
      }
      cachedStore = VistaGlobalStore.empty();
      return cachedStore;
    }
  }

  private static void ensureTailInitialized(VistaGlobalStore store) {
    if (tailInitialized) return;
    synchronized (RpcShadowEndpoint.class) {
      if (tailInitialized) return;
      Path dataDir = resolveDataDir();
      if (dataDir != null) {
        try {
          if (io.vistaakka.estate.mumps.MumpsGlobalTree.resolveTreePath(dataDir) != null) {
            cachedTailRuntime = AkkaMumpsTailRuntime.loadFromDataDir(dataDir, store);
          }
          Path certPath = dataDir.resolve("tier1_certified_rpcs.txt");
          if (Files.exists(certPath)) {
            cachedTier1Certified = RpcServiceRegistry.loadTier1Certified(certPath);
          }
          logger.info("[RpcShadowEndpoint] 2-tier routing ready: tier1Certified={}, tailEntrypoints={}, treeRoots={}",
              cachedTier1Certified.size(),
              cachedTailRuntime == null ? 0 : cachedTailRuntime.registeredEntrypoints(),
              cachedTailRuntime == null ? 0 : cachedTailRuntime.loadedGlobalRoots());
        } catch (Exception ex) {
          logger.warn("[RpcShadowEndpoint] Tail runtime init skipped: {}", ex.getMessage());
        }
      }
      tailInitialized = true;
    }
  }

  @Get("/catalog")
  public Map<String, Object> catalog() {
    VistaGlobalStore store = getStore();
    ensureTailInitialized(store);
    Map<String, Object> out = new LinkedHashMap<>();
    out.put("serviceShards", RpcServiceRegistry.serviceCount());
    out.put("registeredRpcs", RpcServiceRegistry.rpcCount());
    out.put("loadedVistaGlobals", store.globalCount());
    out.put("tier1CertifiedRpcs", cachedTier1Certified.size());
    out.put("tier2TailEntrypoints", cachedTailRuntime == null ? 0 : cachedTailRuntime.registeredEntrypoints());
    out.put("loadedTreeGlobalRoots", cachedTailRuntime == null ? 0 : cachedTailRuntime.loadedGlobalRoots());
    out.put("sampleRpcs", List.of(
        "OR GET COMBAT VET",
        "ORAM PATIENT",
        "ORAM PROVIDER",
        "OR NO PATIENT CSLT LOOKUP",
        "ORACCESS EHRACTIVE",
        "SDES GET PATIENT INFO"));
    return out;
  }

  @Post("/shadow-exec")
  public Map<String, Object> executeShadow(ShadowExecRequest req) {
    long t0 = System.nanoTime();
    String tp = requestContext().requestHeader("traceparent").map(h -> h.value()).orElse(
        "00-" + UUID.randomUUID().toString().replace("-", "") + "-"
            + UUID.randomUUID().toString().replace("-", "").substring(0, 16) + "-01");
    VistaGlobalStore store = getStore();
    ensureTailInitialized(store);
    var rpcReq = new VistaRpc.RpcRequest(
        req == null || req.rpcName() == null ? "" : req.rpcName(),
        req == null || req.site() == null ? "va-east" : req.site(),
        "1",
        req == null || req.args() == null ? List.of() : req.args(),
        store.raw());
    var dispatchRes = RpcServiceRegistry.dispatchWithTier(rpcReq, store, cachedTailRuntime, cachedTier1Certified);
    var resp = dispatchRes.response();
    double ms = (System.nanoTime() - t0) / 1_000_000.0;
    Map<String, Object> out = new LinkedHashMap<>();
    out.put("rpcName", resp.rpcName());
    out.put("supported", resp.supported());
    out.put("execution_tier", resp.executionTier());
    out.put("returnType", resp.returnType());
    out.put("lines", resp.lines());
    out.put("singleValue", resp.singleValue());
    out.put("latencyMs", Math.round(ms * 100.0) / 100.0);
    out.put("traceparent", tp);
    if (dispatchRes.trace() != null) {
      Map<String, Object> tr = new LinkedHashMap<>();
      tr.put("globalsRead", dispatchRes.trace().globalsRead());
      tr.put("routinesCalled", dispatchRes.trace().routinesCalled());
      tr.put("stepsExecuted", dispatchRes.trace().stepsExecuted());
      tr.put("durationMicros", dispatchRes.trace().durationMicros());
      tr.put("budgetExceeded", dispatchRes.trace().budgetExceeded());
      out.put("trace", tr);
    }
    return out;
  }
}
