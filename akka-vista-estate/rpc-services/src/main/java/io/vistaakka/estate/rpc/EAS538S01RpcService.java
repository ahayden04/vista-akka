package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class EAS538S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "EAS";
    }

    @Override
    public int packageIen() {
        return 538;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("EAS ESR MESSAGING");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        if (!"EAS ESR MESSAGING".equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by EAS538S01");
        }
        return handleEsrMessaging(req, store);
    }

    private VistaRpc.RpcResponse handleEsrMessaging(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String modeStr = req.arg(0);
        int mode;
        try {
            mode = Integer.parseInt(modeStr.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single("EAS ESR MESSAGING", "-1^RPC Called with invalid MODE parameter");
        }

        List<String> lines;
        switch (mode) {
            case 1 -> lines = enableEsr(store);
            case 2 -> lines = setSystemOfRecord(store, "ESR", "HEC");
            case 3 -> lines = removeHec(store);
            case 4 -> lines = removeEsr(store);
            case 5 -> lines = setSystemOfRecord(store, "HEC", "ESR");
            case 6 -> lines = enableHec(store);
            default -> {
                return VistaRpc.RpcResponse.single("EAS ESR MESSAGING", "-1^RPC Called with invalid MODE parameter");
            }
        }
        return VistaRpc.RpcResponse.array("EAS ESR MESSAGING", lines);
    }

    private List<String> enableEsr(VistaGlobalStore store) {
        return List.of("1^ESR enabled");
    }

    private List<String> enableHec(VistaGlobalStore store) {
        return List.of("1^HEC enabled");
    }

    private List<String> removeHec(VistaGlobalStore store) {
        return List.of("1^HEC removed");
    }

    private List<String> removeEsr(VistaGlobalStore store) {
        return List.of("1^ESR removed");
    }

    private List<String> setSystemOfRecord(VistaGlobalStore store, String primary, String secondary) {
        return List.of(
                "1^" + primary + " set as system of record",
                "1^" + secondary + " cleared as system of record");
    }
}