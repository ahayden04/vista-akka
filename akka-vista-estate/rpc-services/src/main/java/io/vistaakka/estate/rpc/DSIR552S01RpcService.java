package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIR552S01RpcService implements VistaRpcService {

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
                "DSIR GET CLERK REQUESTS",
                "DSIR GET ROIS",
                "DSIROI GETCMTS GET COMMENTS",
                "DSIROI GETREQST GET REQUEST",
                "DSIR ADD ANNOTATION",
                "DSIR ADD DOCUMENT",
                "DSIR ADD NONCOMP PAT",
                "DSIR ADD/DEL SENSITIVE PROV",
                "DSIR ADD/EDIT ADDRESS",
                "DSIR ADD/EDIT REQUESTOR",
                "DSIR ADD/EDIT ROI",
                "DSIR BILL HISTORY",
                "DSIR CHANGE PRIMARY ADDRESS",
                "DSIR CHECK PREV REQ",
                "DSIR CLEANUP",
                "DSIR CLEANUP EXEMPTIONS",
                "DSIR CLEAR FOLLOWUP DATES",
                "DSIR CLERKS LIST",
                "DSIR COMB PAY AND AUD HIST",
                "DSIR CURRENT STATUS",
                "DSIR DEFAULT EXAM SETTINGS",
                "DSIR DELETE REQUESTOR",
                "DSIR FIRST CLOSED DATE",
                "DSIR FOLLOWUP REQUIRED LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "DSIR GET CLERK REQUESTS" -> getClerkRequests(req, store);
            case "DSIR GET ROIS" -> getRois(req, store);
            case "DSIROI GETCMTS GET COMMENTS" -> getComments(req, store);
            case "DSIROI GETREQST GET REQUEST" -> getRequest(req, store);
            case "DSIR ADD ANNOTATION" -> addAnnotation(req, store);
            case "DSIR ADD DOCUMENT" -> addDocument(req, store);
            case "DSIR ADD NONCOMP PAT" -> addNonCompPat(req, store);
            case "DSIR ADD/DEL SENSITIVE PROV" -> addDelSensitiveProv(req, store);
            case "DSIR ADD/EDIT ADDRESS" -> addEditAddress(req, store);
            case "DSIR ADD/EDIT REQUESTOR" -> addEditRequestor(req, store);
            case "DSIR ADD/EDIT ROI" -> addEditRoi(req, store);
            case "DSIR BILL HISTORY" -> billHistory(req, store);
            case "DSIR CHANGE PRIMARY ADDRESS" -> changePrimaryAddress(req, store);
            case "DSIR CHECK PREV REQ" -> checkPrevReq(req, store);
            case "DSIR CLEANUP" -> cleanup(req, store);
            case "DSIR CLEANUP EXEMPTIONS" -> cleanupExemptions(req, store);
            case "DSIR CLEAR FOLLOWUP DATES" -> clearFollowupDates(req, store);
            case "DSIR CLERKS LIST" -> clerksList(req, store);
            case "DSIR COMB PAY AND AUD HIST" -> combPayAndAudHist(req, store);
            case "DSIR CURRENT STATUS" -> currentStatus(req, store);
            case "DSIR DEFAULT EXAM SETTINGS" -> defaultExamSettings(req, store);
            case "DSIR DELETE REQUESTOR" -> deleteRequestor(req, store);
            case "DSIR FIRST CLOSED DATE" -> firstClosedDate(req, store);
            case "DSIR FOLLOWUP REQUIRED LIST" -> followupRequiredList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getClerkRequests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clerk = req.arg(0);
        if (clerk == null || clerk.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^The IEN of the clerk was not provided in the call"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DSIR19620")) {
            String node0 = store.get("DSIR19620", ien, "0");
            if (node0 == null) {
                continue;
            }
            String clerkRef = VistaGlobalStore.pieceOf(node0, "^", 3);
            if (!clerk.equals(clerkRef)) {
                continue;
            }
            String status = store.get("DSIR19620", ien, "10");
            String statCode = VistaGlobalStore.pieceOf(status == null ? "" : status, "^", 1);
            String patfoia = VistaGlobalStore.pieceOf(node0, "^", 1);
            String received = VistaGlobalStore.pieceOf(node0, "^", 11);
            String ssn = store.get("DSIR19620", ien, "203");
            out.add(patfoia + "^" + received + "^" + statCode + "^"
                    + (ssn == null ? "" : ssn) + "^" + ien);
        }
        if (out.isEmpty()) {
            out.add("-1^No requests found for this clerk");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getRois(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String stat = req.arg(1);
        String ien = req.arg(2);
        String stdt = req.arg(6);
        String endt = req.arg(7);
        if (type == null || type.isEmpty()) {
            type = "O";
        }
        if (stat == null || stat.isEmpty()) {
            stat = "*";
        }
        // MUMPS GETLIST validates date range before doing any work.
        // If both STDT and ENDT are missing/empty, return "-1^Missing date range."
        boolean hasStdt = stdt != null && !stdt.isEmpty();
        boolean hasEndt = endt != null && !endt.isEmpty();
        if (!hasStdt && !hasEndt) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Missing date range."));
        }
        List<String> out = new ArrayList<>();
        for (String roi : store.orderIens("DSIR19620")) {
            String node0 = store.get("DSIR19620", roi, "0");
            if (node0 == null) {
                continue;
            }
            String patRef = VistaGlobalStore.pieceOf(node0, "^", 1);
            String clerkRef = VistaGlobalStore.pieceOf(node0, "^", 3);
            String status = store.get("DSIR19620", roi, "10");
            String statCode = VistaGlobalStore.pieceOf(status == null ? "" : status, "^", 1);
            boolean match;
            switch (type) {
                case "P" -> match = ien != null && !ien.isEmpty() && patRef.contains(ien);
                case "C" -> match = ien != null && !ien.isEmpty() && clerkRef.equals(ien);
                case "R" -> match = ien != null && !ien.isEmpty()
                        && VistaGlobalStore.pieceOf(node0, "^", 4).equals(ien);
                default -> match = true;
            }
            if (!match) {
                continue;
            }
            if (!"*".equals(stat) && !stat.isEmpty() && !stat.contains(statCode)) {
                continue;
            }
            out.add(roi + "^" + patRef + "^" + statCode);
        }
        if (out.isEmpty()) {
            out.add("-1^No records found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getComments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String sel = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Request IEN"));
        }
        if (sel == null || sel.isEmpty()) {
            sel = "I";
        }
        List<String> out = new ArrayList<>();
        for (String s : sel.split("\\^")) {
            switch (s) {
                case "I" -> {
                    String cmt = store.get("DSIR19620", ien, "32");
                    if (cmt != null && !cmt.isEmpty()) {
                        out.add("$$INTERNALCOMMENTS$$");
                        out.addAll(List.of(cmt.split("\n")));
                    }
                }
                case "P" -> {
                    String cmt = store.get("DSIR19620", ien, "31");
                    if (cmt != null && !cmt.isEmpty()) {
                        out.add("$$PATIENTCOMMENTS$$");
                        out.addAll(List.of(cmt.split("\n")));
                    }
                }
                case "A" -> {
                    String alrt = store.get("DSIR19620", ien, "98");
                    if (alrt != null && !alrt.isEmpty()) {
                        out.add("$$ALERTS$$");
                        out.addAll(List.of(alrt.split("\n")));
                    }
                }
                default -> {
                    // ignore unknown selection
                }
            }
        }
        // MUMPS returns nothing (null) when no comments are found; it does not
        // emit a "-1^No comments found" sentinel.
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getRequest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Request IEN"));
        }
        // MUMPS GETREQST uses GETS^DIQ which returns nothing (null) when the
        // request IEN does not exist; it does not emit a "-1^Request not found".
        if (!store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String node0 = store.get("DSIR19620", ien, "0");
        if (node0 != null) {
            out.add(".01^PATIENT^" + VistaGlobalStore.pieceOf(node0, "^", 1));
        }
        String node10 = store.get("DSIR19620", ien, "10");
        if (node10 != null) {
            out.add("10.01^STATUS^" + VistaGlobalStore.pieceOf(node10, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse addAnnotation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        if (pat == null || pat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing/Invalid Patient Pointer!");
        }
        String file = VistaGlobalStore.pieceOf(pat, ";", 2);
        if (!"DPT(".equals(file) && !"DSIR(19620.96,".equals(file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing/Invalid Patient Pointer!");
        }
        List<String> existing = store.searchByNamePrefix("DSIR19620.98", pat, 1);
        if (!existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), existing.get(0) + "^0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
    }

    private VistaRpc.RpcResponse addDocument(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Missing ROI Instance pointer"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1"));
    }

    private VistaRpc.RpcResponse addNonCompPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String ssn = req.arg(1);
        String ncpi = req.arg(4);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Unable to add/update patient record. Missing data."));
        }
        if (ncpi != null && !ncpi.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("1^" + ncpi + ";DSIR(19620.96,^" + name + ",PATIENT"));
        }
        if (ssn != null && !ssn.isEmpty()) {
            List<String> dup = store.searchByNamePrefix("DPT", ssn, 1);
            if (!dup.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("-1^Social Security Number " + ssn + " on file!"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("1^1;DSIR(19620.96,^" + name + ",PATIENT"));
    }

    private VistaRpc.RpcResponse addDelSensitiveProv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        String del = req.arg(1);
        int provIen;
        try {
            provIen = Integer.parseInt(prov == null ? "" : prov.trim());
        } catch (NumberFormatException e) {
            provIen = 0;
        }
        if (provIen <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Provider Pointer!");
        }
        boolean isDel = "1".equals(del);
        if (isDel) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "@");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(provIen));
    }

    private VistaRpc.RpcResponse addEditAddress(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String patient = req.arg(1);
        if (patient == null || patient.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Patient Pointer");
        }
        if (ien != null && !ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse addEditRequestor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String lookup = req.arg(1);
        if (lookup == null || lookup.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^MISSING LOOK UP NAME, REQUESTOR CREATION ABORTED");
        }
        if (ien != null && !ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse addEditRoi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String roiIen = req.arg(19);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Patient DFN");
        }
        if (roiIen != null && !roiIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), roiIen);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse billHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String biln = req.arg(0);
        if (biln == null || biln.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Invalid Input - Missing Bill Number!"));
        }
        List<String> out = new ArrayList<>();
        for (String hist : store.orderIens("DSIR19620.29")) {
            String node0 = store.get("DSIR19620.29", hist, "0");
            if (node0 == null) {
                continue;
            }
            if (!biln.equals(VistaGlobalStore.pieceOf(node0, "^", 1))) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(node0, "^", 2);
            String by = VistaGlobalStore.pieceOf(node0, "^", 3);
            String fld = VistaGlobalStore.pieceOf(node0, "^", 4);
            String oldv = VistaGlobalStore.pieceOf(node0, "^", 5);
            String newv = VistaGlobalStore.pieceOf(node0, "^", 6);
            out.add(date + "^" + by + "^" + fld + "^" + oldv + "^" + newv);
        }
        if (out.isEmpty()) {
            out.add("-2^No Audit History Records Found!");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse changePrimaryAddress(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rqstr = req.arg(0);
        String addrptr = req.arg(1);
        if (rqstr == null || rqstr.isEmpty() || addrptr == null || addrptr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Input");
        }
        if (!store.exists("DSIR19620.92", addrptr)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^SELECTED ADDRESS DOES NOT EXIST");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^CHANGE COMPLETE");
    }

    private VistaRpc.RpcResponse checkPrevReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String reqIen = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String roi : store.orderIens("DSIR19620")) {
            String node0 = store.get("DSIR19620", roi, "0");
            if (node0 == null) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(node0, "^", 1))) {
                continue;
            }
            String reqRef = VistaGlobalStore.pieceOf(node0, "^", 4);
            if (reqIen != null && !reqIen.isEmpty() && !reqIen.equals(reqRef)) {
                continue;
            }
            String status = store.get("DSIR19620", roi, "10");
            String statCode = VistaGlobalStore.pieceOf(status == null ? "" : status, "^", 1);
            String opdt = VistaGlobalStore.pieceOf(status == null ? "" : status, "^", 6);
            String clerk = VistaGlobalStore.pieceOf(node0, "^", 3);
            out.add(statCode + "^" + opdt + "^" + clerk + "^" + roi);
            cnt++;
        }
        out.add(0, cnt + "^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cleanup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse cleanupExemptions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stdt = req.arg(0);
        if (stdt == null || stdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Start Date Required!"));
        }
        List<String> out = new ArrayList<>();
        for (String roi : store.orderIens("DSIR19620")) {
            String node12 = store.get("DSIR19620", roi, "12");
            if (node12 == null) {
                continue;
            }
            StringBuilder exmp = new StringBuilder();
            for (int p = 10; p <= 14; p++) {
                exmp.append(VistaGlobalStore.pieceOf(node12, "^", p));
            }
            if ("11111".equals(exmp.toString())) {
                out.add(roi);
            }
        }
        if (out.isEmpty()) {
            out.add("-2^No Records Found!");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse clearFollowupDates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        for (String roi : store.orderIens("DSIR19620")) {
            String node2 = store.get("DSIR19620", roi, "2");
            if (node2 != null && !VistaGlobalStore.pieceOf(node2, "^", 6).isEmpty()) {
                continue;
            }
            String node0 = store.get("DSIR19620", roi, "0");
            if (node0 != null && node0.contains("19620.95")) {
                continue;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse clerksList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        Set<String> seen = new java.util.LinkedHashSet<>();
        for (String roi : store.orderIens("DSIR19620")) {
            String node0 = store.get("DSIR19620", roi, "0");
            if (node0 == null) {
                continue;
            }
            String clerk = VistaGlobalStore.pieceOf(node0, "^", 3);
            if (clerk.isEmpty() || !seen.add(clerk)) {
                continue;
            }
            out.add(clerk + "^" + clerk);
        }
        if (out.isEmpty()) {
            out.add("-1^No clerks found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse combPayAndAudHist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String biln = req.arg(0);
        if (biln == null || biln.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Invalid Input - Missing Bill Number!"));
        }
        List<String> out = new ArrayList<>();
        for (String hist : store.orderIens("DSIR19620.29")) {
            String node0 = store.get("DSIR19620.29", hist, "0");
            if (node0 == null) {
                continue;
            }
            if (!biln.equals(VistaGlobalStore.pieceOf(node0, "^", 1))) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(node0, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(node0, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node0, "^", 4));
        }
        if (out.isEmpty()) {
            out.add("-2^No Audit History Records Found!");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse currentStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        String node10 = store.get("DSIR19620", roi, "10");
        String stat = VistaGlobalStore.pieceOf(node10 == null ? "" : node10, "^", 1);
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), stat);
    }

    private VistaRpc.RpcResponse defaultExamSettings(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String beg = VistaGlobalStore.formatFmDate("T-36500");
        String end = VistaGlobalStore.formatFmDate("T");
        return VistaRpc.RpcResponse.single(req.rpcName(), beg + "^" + end + "^9999");
    }

    private VistaRpc.RpcResponse deleteRequestor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rqstr1 = req.arg(0);
        String rqstr2 = req.arg(1);
        int r1;
        try {
            r1 = Integer.parseInt(rqstr1 == null ? "" : rqstr1.trim());
        } catch (NumberFormatException e) {
            r1 = 0;
        }
        if (r1 <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Requestor IEN!");
        }
        boolean hasR2 = rqstr2 != null && !rqstr2.isEmpty();
        if (!hasR2 && !store.exists("DSIR19620.12", String.valueOf(r1))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3^Invalid Requestor #1");
        }
        if (hasR2 && !store.exists("DSIR19620.12", rqstr2)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4^Invalid Requestor #2");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(r1));
    }

    private VistaRpc.RpcResponse firstClosedDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String roi = req.arg(0);
        if (roi == null || roi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        String node10 = store.get("DSIR19620", roi, "10");
        String clDate = VistaGlobalStore.pieceOf(node10 == null ? "" : node10, "^", 7);
        return VistaRpc.RpcResponse.single(req.rpcName(), clDate);
    }

    private VistaRpc.RpcResponse followupRequiredList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String roi : store.orderIens("DSIR19620")) {
            String node2 = store.get("DSIR19620", roi, "2");
            if (node2 != null && !VistaGlobalStore.pieceOf(node2, "^", 6).isEmpty()) {
                continue;
            }
            String node0 = store.get("DSIR19620", roi, "0");
            if (node0 != null && node0.contains("19620.95")) {
                continue;
            }
            out.add(roi + "^");
        }
        if (out.isEmpty()) {
            out.add("-1^No followup requests found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}