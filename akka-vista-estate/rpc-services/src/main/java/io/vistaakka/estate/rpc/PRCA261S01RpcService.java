package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PRCA261S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PRCA";
    }

    @Override
    public int packageIen() {
        return 261;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("RCTAS 835EFT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "RCTAS 835EFT" -> handleRctas835eft(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by PRCA261S01");
        };
    }

    private VistaRpc.RpcResponse handleRctas835eft(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arg = req.arg(0);
        if (arg == null || arg.isEmpty()) {
            return VistaRpc.RpcResponse.array("RCTAS 835EFT",
                    List.of("[{\"Status\":\"0^ARG parameter is missing or has bad format\"}]"));
        }
        String returnVal = parseEft(arg);
        if (returnVal == null || returnVal.isEmpty()) {
            returnVal = "0^Unable to parse 835 EFT message";
        }
        String status = escapeJson(returnVal);
        return VistaRpc.RpcResponse.array("RCTAS 835EFT",
                List.of("[{\"Status\":\"" + status + "\"}]"));
    }

    private String parseEft(String arg) {
        String trimmed = arg.trim();
        if (trimmed.isEmpty()) {
            return "0^ARG parameter is missing or has bad format";
        }
        if (!trimmed.startsWith("{") && !trimmed.startsWith("[")) {
            return "0^Invalid 835 EFT message format";
        }
        return "1^835 EFT message received";
    }

    private String escapeJson(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }
}