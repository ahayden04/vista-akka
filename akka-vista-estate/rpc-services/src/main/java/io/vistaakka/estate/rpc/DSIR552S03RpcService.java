package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIR552S03RpcService implements VistaRpcService {

    private static final String U = "^";

    @Override
    public String packagePrefix() {
        return "DSIR";
    }

    @Override
    public int packageIen() {
        return 552;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIR GET SENSITIVE PROVIDERS",
                "DSIR GET STATUS CODES",
                "DSIR IS PATIENT REQUESTOR",
                "DSIR KILL BILL",
                "DSIR LAB INTERIM",
                "DSIR LAB INTERIMS",
                "DSIR LAST CLOSED DATE",
                "DSIR LIST FOIA OFFSETS",
                "DSIR PAYMENT",
                "DSIR REFORMAT REPORTS",
                "DSIR REQUESTS BY DATE",
                "DSIR REQUESTS SINCE DATE",
                "DSIR RPT BY REQUESTOR",
                "DSIR RPT EXPEDITED PROCESSING",
                "DSIR RPT REQUESTORS IN SYS",
                "DSIR RPT REQUESTS BY TYPE",
                "DSIR SET ADDRESS INACTIVE",
                "DSIR SET DOC DATES",
                "DSIR SET FOLLOWUP DATE",
                "DSIR SET LAB LIST",
                "DSIR SET LAB TYPE",
                "DSIR SET LOCKED STATUS",
                "DSIR STATUS HISTORY",
                "DSIR STATUS ON DATE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "DSIR GET SENSITIVE PROVIDERS" -> getSensitiveProviders(rpc, store);
            case "DSIR GET STATUS CODES" -> getStatusCodes(rpc, req, store);
            case "DSIR IS PATIENT REQUESTOR" -> isPatientRequestor(rpc, req, store);
            case "DSIR KILL BILL" -> killBill(rpc, req, store);
            case "DSIR LAB INTERIM" -> labInterim(rpc, req);
            case "DSIR LAB INTERIMS" -> labInterims(rpc, req);
            case "DSIR LAST CLOSED DATE" -> lastClosedDate(rpc, req, store);
            case "DSIR LIST FOIA OFFSETS" -> listFoiaOffsets(rpc, store);
            case "DSIR PAYMENT" -> payment(rpc, req, store);
            case "DSIR REFORMAT REPORTS" -> reformatReports(rpc, req);
            case "DSIR REQUESTS BY DATE" -> requestsByDate(rpc, req, store);
            case "DSIR REQUESTS SINCE DATE" -> requestsSinceDate(rpc, req, store);
            case "DSIR RPT BY REQUESTOR" -> rptByRequestor(rpc, req, store);
            case "DSIR RPT EXPEDITED PROCESSING" -> rptExpedited(rpc, req, store);
            case "DSIR RPT REQUESTORS IN SYS" -> rptRequestorsInSys(rpc, store);
            case "DSIR RPT REQUESTS BY TYPE" -> rptRequestsByType(rpc, req, store);
            case "DSIR SET ADDRESS INACTIVE" -> setAddressInactive(rpc, req, store);
            case "DSIR SET DOC DATES" -> setDocDates(rpc, req, store);
            case "DSIR SET FOLLOWUP DATE" -> setFollowupDate(rpc, req, store);
            case "DSIR SET LAB LIST" -> setLabList(rpc, req, store);
            case "DSIR SET LAB TYPE" -> setLabType(rpc, req, store);
            case "DSIR SET LOCKED STATUS" -> setLockedStatus(rpc, req, store);
            case "DSIR STATUS HISTORY" -> statusHistory(rpc, req, store);
            case "DSIR STATUS ON DATE" -> statusOnDate(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown RPC");
        };
    }

    // RPC 1
    private VistaRpc.RpcResponse getSensitiveProviders(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.get("DIC4", ien, "0");
            if (name == null) {
                continue;
            }
            String title = store.piece("DIC4", ien, "0", 8);
            out.add(ien + U + VistaGlobalStore.pieceOf(name, U, 1) + U + (title == null ? "" : title));
        }
        if (out.isEmpty()) {
            out.add("-1^No Provider Found!");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 2
    private VistaRpc.RpcResponse getStatusCodes(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int actOnly = parseInt(req.arg(0));
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC42")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("DIC42", ien, "0");
            if (node0 == null) {
                continue;
            }
            if (actOnly != 0) {
                String active = VistaGlobalStore.pieceOf(node0, U, 3);
                if (parseInt(active) == 0) {
                    continue;
                }
            }
            out.add(ien + U + node0);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 3
    private VistaRpc.RpcResponse isPatientRequestor(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^PATIENT NOT IN REQUESTOR TABLE");
        }
        for (String ien : store.orderIens("DIC49")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("DIC49", ien, "0");
            if (node0 == null) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(node0, U, 2);
            if (dfn.equals(patient)) {
                return VistaRpc.RpcResponse.single(rpc, ien + U + VistaGlobalStore.pieceOf(node0, U, 1));
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "-1^PATIENT NOT IN REQUESTOR TABLE");
    }

    // RPC 4
    private VistaRpc.RpcResponse killBill(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int bien = parseInt(req.arg(0));
        int admin = parseInt(req.arg(1));
        if (bien <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing Bill Number!");
        }
        if (!store.exists("SC", String.valueOf(bien))) {
            return VistaRpc.RpcResponse.single(rpc, "-2^No Bill on file for Bill IEN!");
        }
        String paidStr = store.get("SC", String.valueOf(bien), "1");
        double paid = 0.0;
        if (paidStr != null) {
            String p = VistaGlobalStore.pieceOf(paidStr, U, 1);
            try {
                paid = Double.parseDouble(p);
            } catch (NumberFormatException e) {
                paid = 0.0;
            }
        }
        if (paid > 0.0 && admin == 0) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-3^Payment(s) received for $" + String.format("%8.2f", paid) + ". Unable to delete!");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RPC 5
    private VistaRpc.RpcResponse labInterim(String rpc, VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing patient identifier"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of());
    }

    // RPC 6
    private VistaRpc.RpcResponse labInterims(String rpc, VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing patient identifier"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of());
    }

    // RPC 7
    private VistaRpc.RpcResponse lastClosedDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty() || parseInt(roi) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid Input!");
        }
        String node10 = store.get("SC", roi, "10");
        if (node10 == null) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String dt = VistaGlobalStore.pieceOf(node10, U, 6);
        return VistaRpc.RpcResponse.single(rpc, dt == null ? "" : dt);
    }

    // RPC 8
    private VistaRpc.RpcResponse listFoiaOffsets(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("SC", ien, "0");
            if (node0 == null) {
                continue;
            }
            String eddt = VistaGlobalStore.pieceOf(node0, U, 1);
            String div = VistaGlobalStore.pieceOf(node0, U, 8);
            out.add(ien + U + (eddt == null ? "" : eddt) + U + (div == null ? "" : div));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 9
    private VistaRpc.RpcResponse payment(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String biln = req.arg(0);
        String amnt = req.arg(1);
        if (biln == null || biln.isEmpty() || amnt == null || amnt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing Required Input Variable(s)");
        }
        if (!store.exists("SC", biln)) {
            return VistaRpc.RpcResponse.single(rpc, "-2^Bill IEN Missing in file 19620.2");
        }
        if ("W".equalsIgnoreCase(amnt)) {
            return VistaRpc.RpcResponse.single(rpc, "-3^Fee Waived, Create New Bill to Record Payment");
        }
        return VistaRpc.RpcResponse.single(rpc, biln);
    }

    // RPC 10
    private VistaRpc.RpcResponse reformatReports(String rpc, VistaRpc.RpcRequest req) {
        int rl = parseInt(req.arg(0));
        int hdc = parseInt(req.arg(1));
        int ftc = parseInt(req.arg(2));
        int inl = parseInt(req.arg(3));
        if (rl <= 0 || inl <= 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid Input!"));
        }
        int tlpp = rl - hdc - ftc;
        if (tlpp <= 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid Input!"));
        }
        List<String> incoming = new ArrayList<>();
        for (int i = 4; ; i++) {
            String line = req.arg(i);
            if (line == null || line.isEmpty()) {
                break;
            }
            incoming.add(line);
        }
        List<String> out = new ArrayList<>();
        int total = incoming.size();
        int pages = total / tlpp + (total % tlpp == 0 ? 0 : 1);
        int idx = 0;
        for (int p = 0; p < pages; p++) {
            for (int h = 0; h < hdc && idx < total; h++) {
                out.add(incoming.get(idx++));
            }
            for (int b = 0; b < tlpp && idx < total; b++) {
                out.add(incoming.get(idx++));
            }
            for (int f = 0; f < ftc && idx < total; f++) {
                out.add(incoming.get(idx++));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 11
    private VistaRpc.RpcResponse requestsByDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String to = req.arg(1);
        if (from == null || from.isEmpty() || to == null || to.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing date range"));
        }
        long f = parseLong(from);
        long t = parseLong(to);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node10 = store.get("SC", ien, "10");
            if (node10 == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node10, U, 6);
            long d = parseLong(dt);
            if (d >= f && d <= t) {
                out.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 12
    private VistaRpc.RpcResponse requestsSinceDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Must specify patient!");
        }
        if (date == null || date.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Must specify date!");
        }
        long d = parseLong(date);
        int count = 0;
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("SC", ien, "0");
            if (node0 == null) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(node0, U, 2);
            if (!dfn.equals(patient)) {
                continue;
            }
            String node10 = store.get("SC", ien, "10");
            if (node10 == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node10, U, 6);
            if (parseLong(dt) >= d) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(rpc, String.valueOf(count));
    }

    // RPC 13
    private VistaRpc.RpcResponse rptByRequestor(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String to = req.arg(1);
        if (from == null || from.isEmpty() || to == null || to.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing date range"));
        }
        long f = parseLong(from);
        long t = parseLong(to);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node10 = store.get("SC", ien, "10");
            if (node10 == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node10, U, 6);
            long d = parseLong(dt);
            if (d >= f && d <= t) {
                out.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 14
    private VistaRpc.RpcResponse rptExpedited(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        if (frdt == null || frdt.isEmpty() || todt == null || todt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing date range"));
        }
        long f = parseLong(frdt);
        long t = parseLong(todt);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node10 = store.get("SC", ien, "10");
            if (node10 == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node10, U, 6);
            long d = parseLong(dt);
            if (d >= f && d <= t) {
                out.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 15
    private VistaRpc.RpcResponse rptRequestorsInSys(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("DIC49", ien, "0");
            if (node0 == null) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(node0, U, 1) + U + ien);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 16
    private VistaRpc.RpcResponse rptRequestsByType(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String to = req.arg(1);
        if (from == null || from.isEmpty() || to == null || to.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing date range"));
        }
        long f = parseLong(from);
        long t = parseLong(to);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node10 = store.get("SC", ien, "10");
            if (node10 == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node10, U, 6);
            long d = parseLong(dt);
            if (d >= f && d <= t) {
                out.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 17
    private VistaRpc.RpcResponse setAddressInactive(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String adrptr = req.arg(0);
        if (adrptr == null || adrptr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING ADDRESS POINTER");
        }
        if (!store.exists("SC", adrptr)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^INVALID ADDRESS POINTER");
        }
        return VistaRpc.RpcResponse.single(rpc, "1^UPDATE COMPLETED");
    }

    // RPC 18
    private VistaRpc.RpcResponse setDocDates(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing request number"));
        }
        if (!store.exists("SC", ifn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid request number " + ifn));
        }
        List<String> out = new ArrayList<>();
        out.add("1^");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 19
    private VistaRpc.RpcResponse setFollowupDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing request number"));
        }
        if (!store.exists("SC", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid request number " + ien));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("1^"));
    }

    // RPC 20
    private VistaRpc.RpcResponse setLabList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty() || !store.exists("SC", roi)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid request number " + (roi == null ? "" : roi));
        }
        String labType = store.piece("SC", roi, "0", 205);
        if (parseInt(labType) != 2) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^Invalid lab type, Lab List cannot be saved for request number " + roi);
        }
        return VistaRpc.RpcResponse.single(rpc, roi);
    }

    // RPC 21
    private VistaRpc.RpcResponse setLabType(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty() || !store.exists("SC", roi)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid request number " + (roi == null ? "" : roi));
        }
        return VistaRpc.RpcResponse.single(rpc, roi);
    }

    // RPC 22
    private VistaRpc.RpcResponse setLockedStatus(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(2);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-2^IEN CANNOT BE BLANK");
        }
        if (!store.exists("SC", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^RECORD NOT FOUND");
        }
        String node0 = store.get("SC", ien, "0");
        String eddt = node0 == null ? "" : VistaGlobalStore.pieceOf(node0, U, 1);
        String div = node0 == null ? "" : VistaGlobalStore.pieceOf(node0, U, 8);
        return VistaRpc.RpcResponse.single(rpc, ien + U + (eddt == null ? "" : eddt) + U + (div == null ? "" : div));
    }

    // RPC 23
    private VistaRpc.RpcResponse statusHistory(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String request = req.arg(0);
        if (request == null || request.isEmpty() || parseInt(request) == 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Missing Request Number!"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("SC", ien, "0");
            if (node0 == null) {
                continue;
            }
            String reqRef = VistaGlobalStore.pieceOf(node0, U, 1);
            if (!request.equals(reqRef)) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node0, U, 8);
            String stdate = VistaGlobalStore.pieceOf(node0, U, 3);
            String clerk = VistaGlobalStore.pieceOf(node0, U, 4);
            out.add(ien + U + (status == null ? "" : status) + U + (stdate == null ? "" : stdate)
                    + U + (clerk == null ? "" : clerk));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 24
    private VistaRpc.RpcResponse statusOnDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String request = req.arg(0);
        if (request == null || request.isEmpty() || parseInt(request) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Request was not found.");
        }
        String node10 = store.get("SC", request, "10");
        if (node10 == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Request was not found.");
        }
        String stcode = VistaGlobalStore.pieceOf(node10, U, 8);
        if (stcode == null || stcode.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Request has an invalid status code.");
        }
        String statusNode = store.get("DIC42", stcode, "0");
        if (statusNode == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Request has an invalid status code.");
        }
        String status = VistaGlobalStore.pieceOf(statusNode, U, 1);
        String descr = VistaGlobalStore.pieceOf(statusNode, U, 2);
        return VistaRpc.RpcResponse.single(rpc,
                (status == null ? "" : status) + ":" + (descr == null ? "" : descr) + ":" + stcode);
    }

    private static int parseInt(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}