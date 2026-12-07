package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIR552S02RpcService implements VistaRpcService {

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
                "DSIR GET AD HOC REPORT",
                "DSIR GET ADDRESSES",
                "DSIR GET AOD",
                "DSIR GET AUTHORITY",
                "DSIR GET BILL DOCS",
                "DSIR GET BILL INFO",
                "DSIR GET DIVISIONS",
                "DSIR GET DOC DATES",
                "DSIR GET DOCUMENT TYPES",
                "DSIR GET DOCUMENTS",
                "DSIR GET EXEMPTION 3 INFO",
                "DSIR GET FOIA OFFSETS",
                "DSIR GET FULL STATUS TYPES",
                "DSIR GET LAB LIST",
                "DSIR GET LAB TYPE",
                "DSIR GET PATIENT DISC HIST",
                "DSIR GET PAYMENT HISTORY",
                "DSIR GET REASONS FOR REQUEST",
                "DSIR GET REPORT LIST",
                "DSIR GET REQUEST TYPES",
                "DSIR GET REQUESTOR TYPES",
                "DSIR GET REQUESTORS",
                "DSIR GET ROUTINE VERSION",
                "DSIR GET SELECTION ITEMS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIR GET AD HOC REPORT" -> getAdHocReport(req, store);
            case "DSIR GET ADDRESSES" -> getAddresses(req, store);
            case "DSIR GET AOD" -> getAod(req, store);
            case "DSIR GET AUTHORITY" -> getAuthority(req, store);
            case "DSIR GET BILL DOCS" -> getBillDocs(req, store);
            case "DSIR GET BILL INFO" -> getBillInfo(req, store);
            case "DSIR GET DIVISIONS" -> getDivisions(req, store);
            case "DSIR GET DOC DATES" -> getDocDates(req, store);
            case "DSIR GET DOCUMENT TYPES" -> getDocumentTypes(req, store);
            case "DSIR GET DOCUMENTS" -> getDocuments(req, store);
            case "DSIR GET EXEMPTION 3 INFO" -> getExemption3(req, store);
            case "DSIR GET FOIA OFFSETS" -> getFoiaOffsets(req, store);
            case "DSIR GET FULL STATUS TYPES" -> getFullStatusTypes(req, store);
            case "DSIR GET LAB LIST" -> getLabList(req, store);
            case "DSIR GET LAB TYPE" -> getLabType(req, store);
            case "DSIR GET PATIENT DISC HIST" -> getPatientDiscHist(req, store);
            case "DSIR GET PAYMENT HISTORY" -> getPaymentHistory(req, store);
            case "DSIR GET REASONS FOR REQUEST" -> getReasons(req, store);
            case "DSIR GET REPORT LIST" -> getReportList(req, store);
            case "DSIR GET REQUEST TYPES" -> getRequestTypes(req, store);
            case "DSIR GET REQUESTOR TYPES" -> getRequestorTypes(req, store);
            case "DSIR GET REQUESTORS" -> getRequestors(req, store);
            case "DSIR GET ROUTINE VERSION" -> getRoutineVersion(req, store);
            case "DSIR GET SELECTION ITEMS" -> getSelectionItems(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private VistaRpc.RpcResponse getInfo(VistaRpc.RpcRequest req, VistaGlobalStore store, String node) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String zero = store.get("DSIR", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(zero, "^", 3);
            if ("0".equals(active)) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(zero, "^", 1);
            String desc = VistaGlobalStore.pieceOf(zero, "^", 2);
            String extra = safe(store.get("DSIR", ien, node));
            out.add(ien + "^" + code + "^" + desc + "^" + extra);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No entries found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 1
    private VistaRpc.RpcResponse getAdHocReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpt = req.arg(0);
        if (rpt == null || rpt.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Report IEN!");
        }
        if (!store.exists("DSIR", rpt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^Report not found for IEN: " + rpt);
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("DSIR", rpt, "0");
        out.add(safe(zero));
        for (int node = 1; node <= 20; node++) {
            String n = store.get("DSIR", rpt, String.valueOf(node));
            if (n != null && !n.isEmpty()) {
                out.add(n);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 2
    private VistaRpc.RpcResponse getAddresses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rqstr = req.arg(0);
        if (rqstr == null || rqstr.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Unknown Patient/Requestor!"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String hldr = store.piece("DSIR", ien, "HLDR", 1);
            if (rqstr.equals(hldr)) {
                String zero = safe(store.get("DSIR", ien, "0"));
                String n1 = safe(store.get("DSIR", ien, "1"));
                String n5 = safe(store.get("DSIR", ien, "5"));
                out.add(ien + "^" + zero + "^" + n1 + "^" + n5);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Addresses found for selected patient/requestor!"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 3
    private VistaRpc.RpcResponse getAod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aodien = req.arg(0);
        if (aodien == null || aodien.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Request IEN!"));
        }
        if (!store.exists("DSIR", aodien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^Request not found for this IEN: " + aodien + "."));
        }
        List<String> out = new ArrayList<>();
        String zero = safe(store.get("DSIR", aodien, "0"));
        String n10 = safe(store.get("DSIR", aodien, "10"));
        out.add("$$AOD$$^" + aodien + "^" + VistaGlobalStore.pieceOf(n10, "^", 6) + "^"
                + VistaGlobalStore.pieceOf(zero, "^", 11) + "^" + VistaGlobalStore.pieceOf(n10, "^", 2)
                + "^" + VistaGlobalStore.pieceOf(zero, "^", 12) + "^" + VistaGlobalStore.pieceOf(n10, "^", 5));
        String comment = safe(store.get("DSIR", aodien, "31"));
        for (int i = 1; i <= 3; i++) {
            String line = VistaGlobalStore.pieceOf(comment, "^", i);
            if (!line.isEmpty()) {
                out.add("$$COMMENT" + i + "$$^" + line);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 4
    private VistaRpc.RpcResponse getAuthority(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getInfo(req, store, "51");
    }

    // RPC 5
    private VistaRpc.RpcResponse getBillDocs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Patient Number!"));
        }
        List<String> out = new ArrayList<>();
        String dxfn = dfn + ";DPT(";
        for (String roi : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", roi, "B", 1);
            if (!dxfn.equals(b)) {
                continue;
            }
            String rty = store.piece("DSIR", roi, "10", 4);
            if (!"1".equals(rty)) {
                continue;
            }
            for (String doc : store.orderIens("DSIR")) {
                String docRoi = store.piece("DSIR", doc, "B", 1);
                if (roi.equals(docRoi)) {
                    String p2 = store.piece("DSIR", doc, "0", 2);
                    String p3 = store.piece("DSIR", doc, "0", 3);
                    String p201 = store.piece("DSIR", doc, "2", 1);
                    out.add(safe(p2) + "^" + safe(p3) + "^" + safe(p201));
                }
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^No Documents Found!"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 6
    private VistaRpc.RpcResponse getBillInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dsir = req.arg(0);
        if (dsir == null || dsir.isBlank() || "0".equals(dsir)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Request Number!");
        }
        String billIen = null;
        for (String ien : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", ien, "B", 1);
            if (dsir.equals(b)) {
                billIen = ien;
                break;
            }
        }
        if (billIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^No Bill on File!");
        }
        List<String> out = new ArrayList<>();
        out.add(".001^" + billIen);
        String zero = safe(store.get("DSIR", billIen, "0"));
        int pieces = zero.split("\\^", -1).length;
        for (int fld = 1; fld <= pieces; fld++) {
            String val = VistaGlobalStore.pieceOf(zero, "^", fld);
            if (!val.isEmpty()) {
                out.add(fld + "^" + val + "^" + val);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 7
    private VistaRpc.RpcResponse getDivisions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String div : store.orderIens("DSIR")) {
            String adiv = store.piece("DSIR", div, "ADIV", 1);
            if (adiv != null && !adiv.isEmpty()) {
                String name = store.piece("DIC4", div, "0", 1);
                String station = store.piece("DIC4", div, "99", 1);
                out.add(div + "^" + safe(name) + "^" + safe(station));
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Divisions Available!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 8
    private VistaRpc.RpcResponse getDocDates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn == null || ifn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Request IEN!");
        }
        String[] nodes = {"MED", "VITALS", "RADS", "IMM", "CONSLT", "POSTS", "DCGSUM", "PRGNTS", "LABS", "SURG"};
        List<String> out = new ArrayList<>();
        for (String node : nodes) {
            out.add(safe(store.get("DSIR", ifn, node)));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 9
    private VistaRpc.RpcResponse getDocumentTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getInfo(req, store, "4");
    }

    // RPC 10
    private VistaRpc.RpcResponse getDocuments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn == null || ifn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Request IEN!"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", ien, "B", 1);
            if (ifn.equals(b)) {
                out.add(ien + "^");
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Documents Found!"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 11
    private VistaRpc.RpcResponse getExemption3(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isBlank() || !store.exists("DSIR", roi)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ROI Instance Not Found!");
        }
        String roi13 = safe(store.get("DSIR", roi, "13"));
        List<String> out = new ArrayList<>();
        for (int i = 1; i <= 4; i++) {
            String p = VistaGlobalStore.pieceOf(roi13, "^", i);
            out.add(p.isEmpty() ? "0" : p);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 5; i <= 10; i++) {
            String p = VistaGlobalStore.pieceOf(roi13, "^", i);
            if (!p.isEmpty()) {
                if (sb.length() > 0) {
                    sb.append('^');
                }
                sb.append(p);
            }
        }
        out.add(sb.toString());
        String p11 = VistaGlobalStore.pieceOf(roi13, "^", 11);
        out.add(p11.isEmpty() ? "0" : p11);
        String p12 = VistaGlobalStore.pieceOf(roi13, "^", 12);
        out.add(p12.isEmpty() ? "0" : p12);
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 12
    private VistaRpc.RpcResponse getFoiaOffsets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^IEN CANNOT BE BLANK");
        }
        if (!store.exists("DSIR", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^RECORD NOT FOUND");
        }
        List<String> out = new ArrayList<>();
        String zero = safe(store.get("DSIR", ien, "0"));
        int pieces = zero.split("\\^", -1).length;
        for (int fld = 1; fld <= pieces; fld++) {
            String val = VistaGlobalStore.pieceOf(zero, "^", fld);
            if (!val.isEmpty()) {
                out.add(fld + "^" + val + "^" + val + "^");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 13
    private VistaRpc.RpcResponse getFullStatusTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String act = req.arg(0);
        boolean activeOnly = "1".equals(act);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String zero = store.get("DSIR", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(zero, "^", 3);
            if (activeOnly && !"1".equals(active)) {
                continue;
            }
            String seq = VistaGlobalStore.pieceOf(zero, "^", 4);
            String code = VistaGlobalStore.pieceOf(zero, "^", 1);
            String desc = VistaGlobalStore.pieceOf(zero, "^", 2);
            out.add(seq + "^" + ien + "^" + code + "^" + desc);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No entries found in file 41");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 14
    private VistaRpc.RpcResponse getLabList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isBlank() || !store.exists("DSIR", roi)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid request number " + safe(roi));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", ien, "B", 1);
            if (roi.equals(b)) {
                String zero = safe(store.get("DSIR", ien, "0"));
                out.add(zero);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No selected labs found for this request number " + roi);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 15
    private VistaRpc.RpcResponse getLabType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isBlank() || !store.exists("DSIR", roi)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid request number" + safe(roi));
        }
        String val = store.get("DSIR", roi, "205");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // RPC 16
    private VistaRpc.RpcResponse getPatientDiscHist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String frdt = req.arg(1);
        String todt = req.arg(2);
        if (frdt == null || frdt.isBlank() || todt == null || todt.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing From or To date!"));
        }
        if (pat == null || pat.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^Must have patient pointer!"));
        }
        List<String> out = new ArrayList<>();
        String dxfn = pat + ";DPT(";
        boolean anyForPatient = false;
        for (String ien : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", ien, "B", 1);
            if (!dxfn.equals(b)) {
                continue;
            }
            anyForPatient = true;
            String n10 = safe(store.get("DSIR", ien, "10"));
            String recv = VistaGlobalStore.pieceOf(n10, "^", 6);
            if (recv.compareTo(frdt) < 0 || recv.compareTo(todt) > 0) {
                continue;
            }
            String zero = safe(store.get("DSIR", ien, "0"));
            out.add("$$REQUEST$$^" + ien + "^" + recv + "^" + VistaGlobalStore.pieceOf(zero, "^", 11)
                    + "^" + VistaGlobalStore.pieceOf(n10, "^", 2) + "^" + VistaGlobalStore.pieceOf(zero, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(n10, "^", 5));
            String comment = safe(store.get("DSIR", ien, "31"));
            for (int i = 1; i <= 3; i++) {
                String line = VistaGlobalStore.pieceOf(comment, "^", i);
                if (!line.isEmpty()) {
                    out.add("$$COMMENT" + i + "$$^" + line);
                }
            }
            out.add("$$ENDOFDOCS$$");
        }
        if (!anyForPatient) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-3^No records found for patient!"));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-4^Patient has requsts but not in the selected date range!"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 17
    private VistaRpc.RpcResponse getPaymentHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String biln = req.arg(0);
        if (biln == null || biln.isBlank() || "0".equals(biln)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Bill Number!");
        }
        if (!store.exists("DSIR", biln)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^Bill Number not on File!");
        }
        List<String> out = new ArrayList<>();
        for (String pays : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", pays, "B", 1);
            if (!biln.equals(b)) {
                continue;
            }
            String zero = safe(store.get("DSIR", pays, "0"));
            String amt = VistaGlobalStore.pieceOf(zero, "^", 2);
            String by = VistaGlobalStore.pieceOf(zero, "^", 3);
            String dt = VistaGlobalStore.pieceOf(zero, "^", 4);
            String waived = VistaGlobalStore.pieceOf(zero, "^", 5);
            String p101 = VistaGlobalStore.pieceOf(zero, "^", 6);
            String p07 = VistaGlobalStore.pieceOf(zero, "^", 7);
            out.add(pays + "^" + amt + ";" + amt + "^" + by + ";" + by + "^" + dt + ";" + dt + "^"
                    + waived + "^" + p101 + "^" + p07);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3^No History Records for Bill!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 18
    private VistaRpc.RpcResponse getReasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getInfo(req, store, "31");
    }

    // RPC 19
    private VistaRpc.RpcResponse getReportList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rname = req.arg(0);
        boolean hasName = rname != null && !rname.isBlank();
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String zero = store.get("DSIR", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!hasName || rname.equals(name)) {
                out.add(ien + "^" + name);
            }
        }
        if (hasName && out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^REPORT NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    // RPC 20
    private VistaRpc.RpcResponse getRequestTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getInfo(req, store, "61");
    }

    // RPC 21
    private VistaRpc.RpcResponse getRequestorTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getInfo(req, store, "71");
    }

    // RPC 22
    private VistaRpc.RpcResponse getRequestors(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pref = req.arg(0);
        String styp = req.arg(1);
        boolean corp = "C".equals(styp);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String zero = store.get("DSIR", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (pref != null && !pref.isBlank() && !name.startsWith(pref)) {
                continue;
            }
            String n1 = safe(store.get("DSIR", ien, "1"));
            String n5 = safe(store.get("DSIR", ien, "5"));
            if (n5.isEmpty()) {
                continue;
            }
            String fullName = corp ? "" : name;
            String corpName = VistaGlobalStore.pieceOf(n1, "^", 1);
            String city = VistaGlobalStore.pieceOf(n5, "^", 1);
            String state = VistaGlobalStore.pieceOf(n5, "^", 2);
            String phone = VistaGlobalStore.pieceOf(n5, "^", 3);
            String patPtr = VistaGlobalStore.pieceOf(zero, "^", 3);
            out.add(fullName + "^" + corpName + "^" + city + "^" + state + "^" + phone + "^" + ien + "^" + patPtr);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^NO DATA FOUND"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 23
    private VistaRpc.RpcResponse getRoutineVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rtn = req.arg(0);
        if (rtn == null || rtn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        String ver = store.get("DSIR", rtn, "VER");
        if (ver == null || ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ver);
    }

    // RPC 24
    private VistaRpc.RpcResponse getSelectionItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isBlank() || !store.exists("DSIR", roi)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid request number " + safe(roi)));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR")) {
            String b = store.piece("DSIR", ien, "B", 1);
            if (roi.equals(b)) {
                String zero = safe(store.get("DSIR", ien, "0"));
                out.add(ien + "^" + zero);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^No selection items found for request " + roi));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}