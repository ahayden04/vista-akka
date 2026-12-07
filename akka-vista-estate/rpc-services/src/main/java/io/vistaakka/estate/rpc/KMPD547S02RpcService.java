package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class KMPD547S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "KMPD";
    }

    @Override
    public int packageIen() {
        return 547;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "KMPD NODES",
                "KMPD ROUTINE SAVE",
                "KMPD RUM START/STOP",
                "KMPD TMG START/STOP");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "KMPD NODES" -> nodes(req, store);
            case "KMPD ROUTINE SAVE" -> routineSave(req, store);
            case "KMPD RUM START/STOP" -> rumStartStop(req, store);
            case "KMPD TMG START/STOP" -> tmgStartStop(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse nodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("KMPD-NODES");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array("KMPD NODES", List.of());
        }
        List<String> out = new java.util.ArrayList<>();
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.get("KMPD-NODES", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(name, "^", 2);
            if (active == null || active.isEmpty() || "1".equals(active)) {
                String nodeName = VistaGlobalStore.pieceOf(name, "^", 1);
                if (nodeName != null && !nodeName.isEmpty()) {
                    out.add(nodeName);
                }
            }
        }
        return VistaRpc.RpcResponse.array("KMPD NODES", out);
    }

    private VistaRpc.RpcResponse routineSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String routineName = req.arg(0);
        String routineCode = req.arg(1);
        if (routineName == null || routineName.isEmpty()) {
            return VistaRpc.RpcResponse.single("KMPD ROUTINE SAVE", "[Routine Name not defined]");
        }
        if (routineName.length() > 8) {
            return VistaRpc.RpcResponse.single("KMPD ROUTINE SAVE",
                    "[Routine Name must not be greater than 8 characters]");
        }
        if (routineCode == null || routineCode.isEmpty()) {
            return VistaRpc.RpcResponse.single("KMPD ROUTINE SAVE",
                    "[There is no Routine code (text) to save]");
        }
        return VistaRpc.RpcResponse.single("KMPD ROUTINE SAVE", "<Routine Saved>");
    }

    private VistaRpc.RpcResponse rumStartStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String raw = req.arg(0);
        int flag = 0;
        if (raw != null && !raw.isEmpty()) {
            try {
                flag = Integer.parseInt(raw.trim());
            } catch (NumberFormatException e) {
                flag = 0;
            }
        }
        if (flag == 1) {
            return VistaRpc.RpcResponse.single("KMPD RUM START/STOP",
                    "Resource Usage Monitor (RUM) has been started.");
        }
        return VistaRpc.RpcResponse.single("KMPD RUM START/STOP",
                "Resource Usage Monitor (RUM) has been stopped.");
    }

    private VistaRpc.RpcResponse tmgStartStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String raw = req.arg(0);
        int flag = 0;
        if (raw != null && !raw.isEmpty()) {
            try {
                flag = Integer.parseInt(raw.trim());
            } catch (NumberFormatException e) {
                flag = 0;
            }
        }
        if (flag > 1) {
            flag = 1;
        }
        return VistaRpc.RpcResponse.single("KMPD TMG START/STOP", Integer.toString(flag));
    }
}