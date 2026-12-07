package io.vistaakka.estate.common;

import java.util.List;
import java.util.Map;

/**
 * Shared contract for translated VistA MUMPS -> Akka Java RPC implementations and live shadow comparison.
 */
public final class VistaRpc {
  private VistaRpc() {}

  public record RpcRequest(
      String rpcName,
      String site,
      String duz,
      List<String> args,
      Map<String, Map<String, Map<String, String>>> globalSnapshot) {
    public String arg(int idx) {
      return (args != null && idx >= 0 && idx < args.size() && args.get(idx) != null) ? args.get(idx) : "";
    }

    public String duz2() {
      return "500";
    }
  }

  public static final String TIER_IDIOMATIC_AKKA = "IDIOMATIC_AKKA";
  public static final String TIER_AKKA_TAIL_SHIM = "AKKA_TAIL_SHIM";

  public record RpcResponse(
      String rpcName,
      String returnType,
      List<String> lines,
      String singleValue,
      boolean supported,
      String executionTier) {

    public RpcResponse(String rpcName, String returnType, List<String> lines, String singleValue, boolean supported) {
      this(rpcName, returnType, lines, singleValue, supported, TIER_IDIOMATIC_AKKA);
    }

    public static RpcResponse single(String rpcName, String val) {
      return single(rpcName, val, TIER_IDIOMATIC_AKKA);
    }

    public static RpcResponse single(String rpcName, String val, String tier) {
      String v = val == null ? "" : val;
      return new RpcResponse(rpcName, "SINGLE", List.of(v), v, true, tier);
    }

    public static RpcResponse array(String rpcName, List<String> lines) {
      return array(rpcName, lines, TIER_IDIOMATIC_AKKA);
    }

    public static RpcResponse array(String rpcName, List<String> lines, String tier) {
      List<String> safe = lines == null ? List.of() : List.copyOf(lines);
      return new RpcResponse(rpcName, "ARRAY", safe, safe.isEmpty() ? "" : safe.get(0), true, tier);
    }

    public static RpcResponse empty(String rpcName) {
      return empty(rpcName, TIER_IDIOMATIC_AKKA);
    }

    public static RpcResponse empty(String rpcName, String tier) {
      return new RpcResponse(rpcName, "ARRAY", List.of(), "", true, tier);
    }

    public static RpcResponse unsupported(String rpcName, String reason) {
      return new RpcResponse(rpcName, "UNSUPPORTED", List.of(reason), reason, false, TIER_IDIOMATIC_AKKA);
    }
  }
}
