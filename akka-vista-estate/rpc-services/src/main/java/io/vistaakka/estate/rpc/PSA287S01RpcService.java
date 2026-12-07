package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSA287S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSA";
    }

    @Override
    public int packageIen() {
        return 287;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("PSA UPLOAD");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        if (!"PSA UPLOAD".equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by PSA287S01RpcService");
        }
        return psaUpload(req, store);
    }

    private VistaRpc.RpcResponse psaUpload(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tmp0 = req.arg(0);

        if ("******".equals(tmp0)) {
            return VistaRpc.RpcResponse.single("PSA UPLOAD", "OK");
        }
        if ("KEY".equals(tmp0)) {
            return VistaRpc.RpcResponse.single("PSA UPLOAD", "OK");
        }

        List<String> lines = new ArrayList<>();
        int idx = 1;
        while (true) {
            String data = req.arg(idx);
            if (data == null || data.isEmpty()) {
                break;
            }
            String trimmed = VistaGlobalStore.pieceOf(data, "^", 2);
            if (trimmed == null) {
                trimmed = "";
            }
            if (!trimmed.isEmpty()) {
                lines.add(trimmed);
            }
            idx++;
        }

        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single("PSA UPLOAD", "OK");
        }
        return VistaRpc.RpcResponse.array("PSA UPLOAD", lines);
    }
}