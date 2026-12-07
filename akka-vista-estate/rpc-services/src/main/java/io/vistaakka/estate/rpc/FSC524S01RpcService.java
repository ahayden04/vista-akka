package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class FSC524S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "FSC";
    }

    @Override
    public int packageIen() {
        return 524;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("FSC RPC");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("FSC RPC", "null request");
        }
        String rpc = req.rpcName();
        if (!"FSC RPC".equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "unsupported RPC");
        }
        return handleFscRpc(req, store);
    }

    private VistaRpc.RpcResponse handleFscRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> args = req.args();
        if (args == null || args.isEmpty()) {
            return VistaRpc.RpcResponse.array("FSC RPC", List.of("^0"));
        }

        String firstLine = args.get(0);
        if (firstLine == null) {
            firstLine = "";
        }

        boolean isFirst = "1".equals(VistaGlobalStore.pieceOf(firstLine, "^", 10));
        if (isFirst) {
            String shutdown = VistaGlobalStore.pieceOf(firstLine, "^", 1);
            if (shutdown == null) {
                shutdown = "";
            }
            if ("1".equals(shutdown)) {
                return VistaRpc.RpcResponse.array("FSC RPC", List.of("^1"));
            }
            return VistaRpc.RpcResponse.array("FSC RPC", List.of("^0"));
        }

        String moreInput = VistaGlobalStore.pieceOf(firstLine, "^", 4);
        if (moreInput != null && !moreInput.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("^0");
            return VistaRpc.RpcResponse.array("FSC RPC", out);
        }

        return VistaRpc.RpcResponse.array("FSC RPC", List.of("^0"));
    }
}