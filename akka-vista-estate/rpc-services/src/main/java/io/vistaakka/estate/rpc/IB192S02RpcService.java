package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class IB192S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "IB";
    }

    @Override
    public int packageIen() {
        return 192;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "IBTAS PCR WRITEBACK",
                "IBTASDB POST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "IBTAS PCR WRITEBACK" -> pcrWriteback(req, store);
            case "IBTASDB POST" -> tasdbPost(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // PUT^IBCEMSRI - mark claim (file 399) as received at FSC
    private VistaRpc.RpcResponse pcrWriteback(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null) {
            ien = "";
        }
        ien = ien.trim();

        int status = 1;
        if (ien.isEmpty()) {
            status = 0;
        } else if (!store.exists("DGCR399", ien)) {
            status = 0;
        }

        Map<String, String> res = new LinkedHashMap<>();
        res.put("ien", ien);
        res.put("status", Integer.toString(status));

        List<String> lines = new ArrayList<>();
        lines.add(encodeJson(res));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // POST^IBTASDB - generic VTU table utility post
    private VistaRpc.RpcResponse tasdbPost(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arg = req.arg(0);
        if (arg == null) {
            arg = "";
        }

        Map<String, String> result = new LinkedHashMap<>();
        if (arg.trim().isEmpty()) {
            result.put("error", "No ARG supplied");
            List<String> lines = new ArrayList<>();
            lines.add(encodeJson(result));
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        // Convert incoming ARG to POSTFDA / PUTFDA; here we acknowledge receipt.
        result.put("status", "1");
        result.put("arg", arg);

        List<String> lines = new ArrayList<>();
        lines.add(encodeJson(result));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String encodeJson(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        boolean first = true;
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(escape(e.getKey())).append("\":\"")
                    .append(escape(e.getValue())).append('"');
        }
        sb.append('}');
        return sb.toString();
    }

    private static String escape(String s) {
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