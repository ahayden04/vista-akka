package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XQ94S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "XQ";
    }

    @Override
    public int packageIen() {
        return 94;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XU REBUILD MENU TREE",
                "XQAL GUI ALERTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XU REBUILD MENU TREE" -> rebuildMenuTree(req, store);
            case "XQAL GUI ALERTS" -> guiAlerts(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // REBUILD^XQ84 - rebuild menu trees for DUZ; returns 0 or 1
    private VistaRpc.RpcResponse rebuildMenuTree(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.duz();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String prim = store.get("VA200", duz, "201");
        if (prim == null || prim.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        long primNum;
        try {
            primNum = Long.parseLong(prim.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (primNum <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        // Iterate secondary menus in ^VA(200,DUZ,203,"B",XQSEC)
        List<String> secs = store.orderIens("VA200");
        List<String> react = new ArrayList<>();
        react.add(prim.trim());
        for (String sec : secs) {
            if (sec == null || sec.isBlank()) {
                continue;
            }
            String secNum = sec.trim();
            if (!isNumeric(secNum)) {
                continue;
            }
            if (!store.exists("DIC19", secNum)) {
                continue;
            }
            String type = store.piece("DIC19", secNum, "0", 4);
            if ("M".equals(type)) {
                react.add(secNum);
            }
        }
        // REACTQ would build the actual menu tree; here we acknowledge success.
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // ENTRY^XQALGUI - XUAlert component handler
    private VistaRpc.RpcResponse guiAlerts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        // DATA is a serialized array; parse "NAME=value" or "NAME,SUB=value" lines.
        Map<String, String> parsed = new LinkedHashMap<>();
        String[] lines = data.split("\\r?\\n");
        for (String line : lines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            int eq = line.indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String name = line.substring(0, eq);
            String value = line.substring(eq + 1);
            if (name.isEmpty()) {
                continue;
            }
            parsed.put(name, value);
        }
        if (parsed.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        for (Map.Entry<String, String> e : parsed.entrySet()) {
            out.add(e.getKey() + "=" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}