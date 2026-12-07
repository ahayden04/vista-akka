package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSOE355S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSOE";
    }

    @Override
    public int packageIen() {
        return 355;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("PSOERXI1 INCERX");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PSOERXI1 INCERX" -> incerx(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse incerx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String xml = req.arg(0);
        String prchk = req.arg(1);
        String pachk = req.arg(2);
        String dachk = req.arg(3);
        String station = req.arg(4);
        String div = req.arg(5);
        String erxhid = req.arg(6);
        String erxvals = req.arg(7);
        String xml2 = req.arg(8);
        String vadat = req.arg(9);
        String xml3 = req.arg(10);

        if (xml == null || xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "0^XML received. Error creating or finding associated record in the ERX Holding queue.");
        }

        String npi = VistaGlobalStore.pieceOf(div, "^", 2);

        String currRec = parseHolding(xml, erxvals, npi, xml2, xml3, store);
        if (currRec == null || currRec.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "0^XML received. Error creating or finding associated record in the ERX Holding queue.");
        }
        String first = VistaGlobalStore.pieceOf(currRec, "^", 1);
        if (first.isEmpty() || !isPositiveInt(first)) {
            String err = VistaGlobalStore.pieceOf(currRec, "^", 2);
            if (!err.isEmpty()) {
                return VistaRpc.RpcResponse.single(rpc, currRec);
            }
            return VistaRpc.RpcResponse.single(rpc,
                    "0^XML received. Error creating or finding associated record in the ERX Holding queue.");
        }

        if (vadat != null && !vadat.isEmpty()) {
            String v1 = VistaGlobalStore.pieceOf(vadat, "^", 1);
            String v2 = VistaGlobalStore.pieceOf(vadat, "^", 2);
            if (isPositiveInt(v1)) {
                return VistaRpc.RpcResponse.single(rpc, "1^Erx Received.");
            }
            if (!v2.isEmpty()) {
                return VistaRpc.RpcResponse.single(rpc, "1^Erx Received.");
            }
            return VistaRpc.RpcResponse.single(rpc, "1^Erx Received.");
        }

        String v1 = VistaGlobalStore.pieceOf(vadat == null ? "" : vadat, "^", 1);
        if (!v1.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1^Message Filed.");
        }

        return VistaRpc.RpcResponse.single(rpc, "1^Erx Received.");
    }

    private String parseHolding(String xml, String erxvals, String npi,
                                String xml2, String xml3, VistaGlobalStore store) {
        if (xml == null || xml.isEmpty()) {
            return "0^";
        }
        String hid = VistaGlobalStore.pieceOf(erxvals == null ? "" : erxvals, "^", 1);
        if (hid != null && !hid.isEmpty()) {
            return hid;
        }
        List<String> iens = store.orderIens("PSRX");
        if (iens == null || iens.isEmpty()) {
            return "0^";
        }
        String last = iens.get(iens.size() - 1);
        if (last == null || last.isEmpty()) {
            return "0^";
        }
        return last;
    }

    private boolean isPositiveInt(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        try {
            return Integer.parseInt(s) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}