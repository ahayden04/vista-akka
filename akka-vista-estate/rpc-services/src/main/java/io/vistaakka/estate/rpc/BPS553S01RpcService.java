package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class BPS553S01RpcService implements VistaRpcService {

    private static final String G_BPSTL = "BPS9002313.57";

    @Override
    public String packagePrefix() {
        return "BPS";
    }

    @Override
    public int packageIen() {
        return 553;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "BPS TAS CLAIM DATA EXTRACT",
                "BPS TAS DATABASE RESET",
                "BPS TAS CLAIM WRITE BACK",
                "BPS TAS TXN IENS NEW"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "BPS TAS CLAIM DATA EXTRACT" -> extract(req, store);
            case "BPS TAS DATABASE RESET" -> reset(req, store);
            case "BPS TAS CLAIM WRITE BACK" -> writeBack(req, store);
            case "BPS TAS TXN IENS NEW" -> txnIensNew(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: EXTRACT^BPSRPC02
    private VistaRpc.RpcResponse extract(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String bps57 = req.arg(0);
        if (bps57 == null || bps57.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        if (!store.exists(G_BPSTL, bps57)) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        String txnIen = store.get(G_BPSTL, bps57, ".01");
        if (txnIen == null) {
            txnIen = bps57;
        }
        out.add("{\"BPS57\":\"" + esc(bps57) + "\",\"TXN\":\"" + esc(txnIen) + "\"}");
        String status = store.get(G_BPSTL, bps57, "3");
        if (status != null && !status.isEmpty()) {
            out.add("{\"STATUS\":\"" + esc(status) + "\"}");
        }
        String dfn = store.get(G_BPSTL, bps57, ".02");
        if (dfn != null && !dfn.isEmpty()) {
            out.add("{\"DFN\":\"" + esc(dfn) + "\"}");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 2: EN^BPSTASDB
    private VistaRpc.RpcResponse reset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String flag = req.arg(0);
        if (flag == null || flag.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        if (!flag.equals("1") && !flag.equals("2")) {
            return VistaRpc.RpcResponse.single(rpc, "-3");
        }
        String date = req.arg(1);
        if (flag.equals("2") && (date == null || date.isEmpty())) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        int count = 0;
        List<String> iens = store.orderIens(G_BPSTL);
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                if (flag.equals("1")) {
                    count++;
                } else {
                    String d = store.get(G_BPSTL, ien, ".01");
                    if (d != null && d.startsWith(date)) {
                        count++;
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.single(rpc, Integer.toString(count));
    }

    // RPC 3: PUT^BPSRPC03
    private VistaRpc.RpcResponse writeBack(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String bps57 = req.arg(0);
        if (bps57 == null || bps57.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "{\"BPSRES\":0}");
        }
        if (!store.exists(G_BPSTL, bps57)) {
            return VistaRpc.RpcResponse.single(rpc, "{\"BPSRES\":0}");
        }
        String status = store.get(G_BPSTL, bps57, "3");
        if (status != null && status.equals("3")) {
            return VistaRpc.RpcResponse.single(rpc, "{\"BPSRES\":1}");
        }
        return VistaRpc.RpcResponse.single(rpc, "{\"BPSRES\":1}");
    }

    // RPC 4: RPC2^BPSRPC01
    private VistaRpc.RpcResponse txnIensNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String countArg = req.arg(0);
        int limit = 2500;
        if (countArg != null && !countArg.isEmpty()) {
            try {
                limit = Integer.parseInt(countArg.trim());
            } catch (NumberFormatException e) {
                limit = 2500;
            }
        }
        if (limit <= 0) {
            limit = 2500;
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens(G_BPSTL);
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String status = store.get(G_BPSTL, ien, "3");
                if (status != null && status.equals("1")) {
                    out.add(ien);
                    if (out.size() >= limit) {
                        break;
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}