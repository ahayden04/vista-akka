package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YT2S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "YT";
    }

    @Override
    public int packageIen() {
        return 2;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("YTQ WP FILER", "YTQRCRD DLL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "YTQ WP FILER" -> wpFiler(req, store);
            case "YTQRCRD DLL" -> dll(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unsupported rpc");
        };
    }

    private VistaRpc.RpcResponse wpFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filen = req.arg(0);
        if (filen == null || filen.isEmpty()) {
            return VistaRpc.RpcResponse.array("YTQ WP FILER",
                    List.of("[ERROR]", "bad filen "));
        }
        String ien = req.arg(1);
        if (ien == null || ien.isEmpty() || !ien.matches("\\d+(\\.\\d+)?")) {
            return VistaRpc.RpcResponse.array("YTQ WP FILER",
                    List.of("[ERROR]", "bad IEN "));
        }
        String field = req.arg(2);
        if (field == null || field.isEmpty()) {
            return VistaRpc.RpcResponse.array("YTQ WP FILER",
                    List.of("[ERROR]", "BAD FIELD #"));
        }
        List<String> text = new ArrayList<>();
        int idx = 3;
        while (true) {
            String line = req.arg(idx);
            if (line == null || line.isEmpty()) {
                break;
            }
            text.add(line);
            idx++;
        }
        if (text.isEmpty()) {
            return VistaRpc.RpcResponse.array("YTQ WP FILER",
                    List.of("[ERROR]", "very BAD Update Error"));
        }
        return VistaRpc.RpcResponse.array("YTQ WP FILER",
                List.of("[DATA]", "ZZUpdate ok WP " + ien + ","));
    }

    private VistaRpc.RpcResponse dll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cmd = req.arg(0);
        if (cmd == null) {
            cmd = "";
        }
        Map<String, String> params = new LinkedHashMap<>();
        int i = 1;
        while (true) {
            String line = req.arg(i);
            if (line == null || line.isEmpty()) {
                break;
            }
            int eq = line.indexOf('=');
            if (eq < 0) {
                params.put(line, "");
            } else {
                params.put(line.substring(0, eq), line.substring(eq + 1));
            }
            i++;
        }
        List<String> out = new ArrayList<>();
        switch (cmd) {
            case "setupStaging" -> {
                out.add("setupStaging");
                out.add("test=" + val(params, "test"));
                out.add("dfn=" + val(params, "dfn"));
                out.add("ordBy=" + val(params, "ordBy"));
                out.add("loc=" + val(params, "loc"));
                out.add("hwnd=" + val(params, "hwnd"));
            }
            case "getResults" -> {
                out.add("getResults");
                out.add("test=" + val(params, "test"));
                out.add("guid=" + val(params, "guid"));
            }
            case "commitAdmin" -> {
                out.add("commitAdmin");
                out.add("test=" + val(params, "test"));
                out.add("dfn=" + val(params, "dfn"));
                out.add("ordBy=" + val(params, "ordBy"));
                out.add("admBy=" + val(params, "admBy"));
                out.add("admDt=" + val(params, "admDt"));
                out.add("loc=" + val(params, "loc"));
                out.add("hwnd=" + val(params, "hwnd"));
            }
            case "clearStaging" -> {
                out.add("clearStaging");
                out.add("dfn=" + val(params, "dfn"));
                out.add("test=" + val(params, "test"));
                out.add("hwnd=" + val(params, "hwnd"));
            }
            default -> out.add("Error: command not found");
        }
        return VistaRpc.RpcResponse.array("YTQRCRD DLL", out);
    }

    private static String val(Map<String, String> params, String key) {
        String v = params.get(key);
        return v == null ? "" : v;
    }
}