package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * ONC VACCR RPC - outputs OncoTrax data in VACCR record layout format.
 * Translated from EN1^ONCRPC.
 */
public final class ONC150S01RpcService implements VistaRpcService {

    private static final String RPC_VACCR = "ONC VACCR RPC";

    @Override
    public String packagePrefix() {
        return "ONC";
    }

    @Override
    public int packageIen() {
        return 150;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(RPC_VACCR);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName();
        if (rpc == null || !RPC_VACCR.equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc == null ? "" : rpc, "unsupported RPC");
        }
        return handleVaccr(req, store);
    }

    private VistaRpc.RpcResponse handleVaccr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dateUsed = req.arg(0);
        String start = req.arg(1);
        String end = req.arg(2);

        List<String> lines = new ArrayList<>();

        // S VERSION=$O(^ONCO(160.16,"B","VACCR EXTRACT"))
        String version = firstOrdered(store, "ONCO16016", "VACCR EXTRACT");
        if (version == null || version.isEmpty()) {
            // No extract definition found; return empty result set.
            return VistaRpc.RpcResponse.array(RPC_VACCR, lines);
        }

        // S EXTRACT=$O(^ONCO(160.16,"B",VERSION,0))
        String extract = firstOrdered(store, "ONCO16016", version);
        if (extract == null) {
            extract = "";
        }

        // Header line: version ^ extract ^ dateused ^ start ^ end
        lines.add(version + "^" + extract + "^" + safe(dateUsed) + "^" + safe(start) + "^" + safe(end));

        // D SETUP - iterate extract records and emit VACCR layout lines.
        List<String> iens = store.orderIens("ONCO16016");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String rec = store.get("ONCO16016", ien, "0");
                if (rec == null || rec.isEmpty()) {
                    continue;
                }
                lines.add(ien + "^" + rec);
            }
        }

        return VistaRpc.RpcResponse.array(RPC_VACCR, lines);
    }

    private static String firstOrdered(VistaGlobalStore store, String global, String prefix) {
        if (prefix == null || prefix.isEmpty()) {
            return null;
        }
        List<String> matches = store.searchByNamePrefix(global, prefix, 1);
        if (matches == null || matches.isEmpty()) {
            return null;
        }
        String first = matches.get(0);
        return first == null ? null : first;
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}