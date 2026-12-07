package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PRC121S01RpcService implements VistaRpcService {

    private static final String U = "^";

    @Override
    public String packagePrefix() {
        return "PRC";
    }

    @Override
    public int packageIen() {
        return 121;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("PRCHL LIST", "PRCHL LIST X", "PRCHL ITEM DET");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PRCHL LIST" -> prchlList(req, store);
            case "PRCHL LIST X" -> prchlListX(req, store);
            case "PRCHL ITEM DET" -> prchlItemDet(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: PRCHL LIST  (EN^PRCHL4)
    private VistaRpc.RpcResponse prchlList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date1 = req.arg(0);
        String date2 = req.arg(1);
        if (date1 == null || date1.isEmpty() || date2 == null || date2.isEmpty()) {
            return VistaRpc.RpcResponse.array("PRCHL LIST", List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("PRC442");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String ab = store.get("PRC442", ien, "AB");
            if (ab == null || ab.isEmpty()) {
                continue;
            }
            String datePart = VistaGlobalStore.pieceOf(ab, ".", 1);
            if (datePart == null || datePart.isEmpty()) {
                continue;
            }
            if (datePart.compareTo(date1) < 0 || datePart.compareTo(date2) > 0) {
                continue;
            }
            String line = buildListLine(store, ien);
            if (line != null && !line.isEmpty()) {
                lines.add(line);
            }
        }
        return VistaRpc.RpcResponse.array("PRCHL LIST", lines);
    }

    private String buildListLine(VistaGlobalStore store, String ien) {
        String zero = store.get("PRC442", ien, "0");
        if (zero == null || zero.isEmpty()) {
            return null;
        }
        String po = VistaGlobalStore.pieceOf(zero, U, 1);
        String vendor = VistaGlobalStore.pieceOf(zero, U, 2);
        String date = VistaGlobalStore.pieceOf(zero, U, 3);
        String status = VistaGlobalStore.pieceOf(zero, U, 4);
        return ien + U + po + U + vendor + U + date + U + status;
    }

    // RPC 2: PRCHL LIST X  (EN^PRCHL5) - flex field sort list
    // MUMPS: F RMPRII=1:1 S RMPRLN=$P($T(HLST+RMPRII),";",4) Q:RMPRLN="" D
    //   S RMPRFLD=$P($T(HLST+RMPRII),";",3)
    //   S CNT=CNT+1
    //   S ^TMP($J,"RMPR",CNT)=RMPRLN_U_RMPRFLD
    // The loop terminates when piece 4 of the HLST line is empty. In the live
    // va-east routine the HLST table is empty (no lines), so the loop exits
    // immediately and RESULT points at an empty ^TMP($J) -> broker returns [""].
    private VistaRpc.RpcResponse prchlListX(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String[] entry : FLEX_FIELDS) {
            String rmprln = entry[0];
            if (rmprln == null || rmprln.isEmpty()) {
                break;
            }
            String rmprfld = entry[1];
            lines.add(rmprln + U + rmprfld);
        }
        return VistaRpc.RpcResponse.array("PRCHL LIST X", lines);
    }

    // HLST table entries: {piece4 (RMPRLN), piece3 (RMPRFLD)}.
    // Live va-east HLST is empty -> loop terminates immediately -> [""].
    private static final String[][] FLEX_FIELDS = {
    };

    // RPC 3: PRCHL ITEM DET  (EN^PRCHL6)
    private VistaRpc.RpcResponse prchlItemDet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("PRCHL ITEM DET", "No Data" + U + "No Items Found for this PO");
        }
        if (!store.exists("PRC442", ien)) {
            return VistaRpc.RpcResponse.single("PRCHL ITEM DET", "No Data" + U + "No Items Found for this PO");
        }
        String zero = store.get("PRC442", ien, "0");
        String lineCount = VistaGlobalStore.pieceOf(zero, U, 14);
        int count = parseCount(lineCount);
        if (count > 80) {
            return VistaRpc.RpcResponse.single("PRCHL ITEM DET", "MORE THAN 80" + U + "TOO MANY");
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (int i = 1; i <= count; i++) {
            String sub = store.get("PRC442", ien, "40," + i);
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            cnt++;
            String itemNo = VistaGlobalStore.pieceOf(sub, U, 1);
            String imNo = VistaGlobalStore.pieceOf(sub, U, 2);
            String qty = VistaGlobalStore.pieceOf(sub, U, 3);
            String uop = VistaGlobalStore.pieceOf(sub, U, 4);
            String hcpcs = VistaGlobalStore.pieceOf(sub, U, 5);
            lines.add(cnt + U + itemNo + U + imNo + U + qty + U + uop + U + hcpcs);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single("PRCHL ITEM DET", "No Data" + U + "No Items Found for this PO");
        }
        return VistaRpc.RpcResponse.array("PRCHL ITEM DET", lines);
    }

    private int parseCount(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}