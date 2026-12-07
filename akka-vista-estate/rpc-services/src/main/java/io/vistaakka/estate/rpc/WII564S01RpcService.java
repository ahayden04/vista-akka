package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class WII564S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "WII";
    }

    @Override
    public int packageIen() {
        return 564;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("WII ADT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "WII ADT" -> wiiAdt(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse wiiAdt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wiiStdt = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (wiiStdt == null || wiiStdt.isEmpty()) {
            List<String> iens = store.orderIens("WII9877");
            if (iens != null) {
                for (String ien : iens) {
                    if (ien == null || ien.isEmpty()) {
                        continue;
                    }
                    String status = store.piece("WII9877", ien, "0", 1);
                    if ("1".equals(status)) {
                        buildLine(store, ien, lines);
                    }
                }
            }
        } else {
            List<String> iens = store.orderIens("WII9877");
            if (iens != null) {
                for (String ien : iens) {
                    if (ien == null || ien.isEmpty()) {
                        continue;
                    }
                    String date = store.piece("WII9877", ien, "0", 2);
                    if (wiiStdt.equals(date)) {
                        buildLine(store, ien, lines);
                    }
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("No data has been transmitted with the date you selected");
        }
        return VistaRpc.RpcResponse.array("WII ADT", lines);
    }

    private void buildLine(VistaGlobalStore store, String ien, List<String> lines) {
        String zero = store.get("WII9877", ien, "0");
        if (zero == null || zero.isEmpty()) {
            return;
        }
        lines.add(ien + "^" + zero);
    }
}