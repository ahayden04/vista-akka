package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YS166S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "YS";
    }

    @Override
    public int packageIen() {
        return 166;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "YS GAF API",
                "YTAPI NEW GAF"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "YS GAF API" -> gafApi(req, store);
            case "YTAPI NEW GAF" -> newGaf(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse gafApi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array("YS GAF API",
                    List.of("[ERROR]", "No dfn"));
        }
        long dfnVal;
        try {
            dfnVal = Long.parseLong(dfn.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array("YS GAF API",
                    List.of("[ERROR]", "No dfn"));
        }
        if (dfnVal <= 0) {
            return VistaRpc.RpcResponse.array("YS GAF API",
                    List.of("[ERROR]", "No dfn"));
        }
        return VistaRpc.RpcResponse.array("YS GAF API",
                List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse newGaf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array("YTAPI NEW GAF",
                List.of("[ERROR]", "With DSM 5, no new GAFs allowed"));
    }
}