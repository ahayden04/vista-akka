package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class CWMA566S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "CWMA";
    }

    @Override
    public int packageIen() {
        return 566;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("CW MAIL API");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        if (!"CW MAIL API".equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by CWMA package");
        }
        return handleMailApi(req, store);
    }

    private VistaRpc.RpcResponse handleMailApi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cwinput = req.arg(0);
        if (cwinput == null) {
            cwinput = "";
        }
        String call = VistaGlobalStore.pieceOf(cwinput, ";", 1);
        String duz = VistaGlobalStore.pieceOf(cwinput, ";", 2);
        String rest = VistaGlobalStore.pieceOf(cwinput, ";", 3);

        String tag = "%" + (call == null ? "" : call.toUpperCase());
        if (duz == null) {
            duz = "";
        }
        if (rest == null) {
            rest = "";
        }

        String status = resolveMailStatus(store, duz);
        String basket = resolveBasket(store, duz);

        List<String> lines = List.of(
                "1^" + tag + "^" + duz + "^" + status + "^" + basket + "^" + rest);
        return VistaRpc.RpcResponse.array("CW MAIL API", lines);
    }

    private String resolveMailStatus(VistaGlobalStore store, String duz) {
        if (duz.isEmpty()) {
            return "";
        }
        String status = store.get("VA200", duz, "0");
        if (status == null || status.isEmpty()) {
            return "0";
        }
        return status;
    }

    private String resolveBasket(VistaGlobalStore store, String duz) {
        if (duz.isEmpty()) {
            return "";
        }
        String basket = store.piece("VA200", duz, "0", 2);
        if (basket == null) {
            return "";
        }
        return basket;
    }
}