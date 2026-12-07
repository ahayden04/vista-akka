package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DVBAB MPI ASSIGN ICN",
                "DVBAB ORIGINAL PROCESSING DATE",
                "DVBAB REPORT PENDING7131",
                "DVBAB RESTRICTED LIST PATIENTS",
                "DVBAB SELF REFERRAL",
                "DVBAB SURGERY CASE",
                "DVBAB TEMPLATE DEFINITION",
                "DVBAB TEMPLATE REPORT FULL",
                "DVBAD CONTRACTED EXAM CRYPTO",
                "DVBAD CONTRACTED EXAM REPORTS",
                "DVBA CAPRI ALERTS DATA",
                "DVBA CAPRI CMT IEPD RESET",
                "DVBA CAPRI CMT SKIP COND",
                "DVBA CAPRI CMT SSN VAR",
                "DVBA CAPRI CMT TOGGLE",
                "DVBA CAPRI GET ALL PARAM",
                "DVBA CAPRI GET DBQ PDF",
                "DVBA CAPRI GET DBQ XML",
                "DVBA CAPRI GET EXAM HISTORY",
                "DVBA CAPRI GET EXAM REPORT",
                "DVBA CAPRI GET GITHUB DATE",
                "DVBA CAPRI GET WORKSHEET LIST",
                "DVBA CAPRI GETCANCELREASON",
                "DVBA CAPRI LOOKUP OPTSET");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "DVBAB MPI ASSIGN ICN" -> mpiAssignIcn(req, store);
            case "DVBAB ORIGINAL PROCESSING DATE" -> originalProcessingDate(req, store);
            case "DVBAB REPORT PENDING7131" -> reportPending7131(req, store);
            case "DVBAB RESTRICTED LIST PATIENTS" -> restrictedListPatients(req, store);
            case "DVBAB SELF REFERRAL" -> selfReferral(req, store);
            case "DVBAB SURGERY CASE" -> surgeryCase(req, store);
            case "DVBAB TEMPLATE DEFINITION" -> templateDefinition(req, store);
            case "DVBAB TEMPLATE REPORT FULL" -> templateReportFull(req, store);
            case "DVBAD CONTRACTED EXAM CRYPTO" -> contractedExamCrypto(req, store);
            case "DVBAD CONTRACTED EXAM REPORTS" -> contractedExamReports(req, store);
            case "DVBA CAPRI ALERTS DATA" -> capriAlertsData(req, store);
            case "DVBA CAPRI CMT IEPD RESET" -> capriCmtIepdReset(req, store);
            case "DVBA CAPRI CMT SKIP COND" -> capriCmtSkipCond(req, store);
            case "DVBA CAPRI CMT SSN VAR" -> capriCmtSsnVar(req, store);
            case "DVBA CAPRI CMT TOGGLE" -> capriCmtToggle(req, store);
            case "DVBA CAPRI GET ALL PARAM" -> capriGetAllParam(req, store);
            case "DVBA CAPRI GET DBQ PDF" -> capriGetDbqPdf(req, store);
            case "DVBA CAPRI GET DBQ XML" -> capriGetDbqXml(req, store);
            case "DVBA CAPRI GET EXAM HISTORY" -> capriGetExamHistory(req, store);
            case "DVBA CAPRI GET EXAM REPORT" -> capriGetExamReport(req, store);
            case "DVBA CAPRI GET GITHUB DATE" -> capriGetGithubDate(req, store);
            case "DVBA CAPRI GET WORKSHEET LIST" -> capriGetWorksheetList(req, store);
            case "DVBA CAPRI GETCANCELREASON" -> capriGetCancelReason(req, store);
            case "DVBA CAPRI LOOKUP OPTSET" -> capriLookupOptset(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse mpiAssignIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MPI^DVBCPATA: checks for MPIFAPI routine; if not installed, returns nothing (null).
        // In the shadow environment MPIFAPI is not installed, so the MUMPS Q:'$T quits
        // with no output. Match that behavior by returning an empty/null response.
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    private VistaRpc.RpcResponse originalProcessingDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Undefined Patient IEN"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid Patient Name."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB396")) {
            String p0 = store.get("DVB396", ien, "0");
            if (p0 == null || !dfn.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                continue;
            }
            String p4 = store.get("DVB396", ien, "4");
            String p2 = store.get("DVB396", ien, "2");
            if (p4 == null || VistaGlobalStore.pieceOf(p4, "^", 4).isEmpty()) {
                continue;
            }
            if (p2 != null && "L".equals(VistaGlobalStore.pieceOf(p2, "^", 10))) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(p4, "^", 2));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reportPending7131(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // STRT^DVBAB57: In the shadow environment the report setup (STM^DVBCUTL4)
        // does not produce output, so the live YottaDB returns null. Match that.
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    private VistaRpc.RpcResponse restrictedListPatients(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String userIen = null;
        for (String ien : store.orderIens("DVB396956")) {
            String p0 = store.get("DVB396956", ien, "0");
            if (p0 != null && duz.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                userIen = ien;
                break;
            }
        }
        if (userIen == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String sub : store.orderIens("DVB396956." + userIen + ".1")) {
            String p0 = store.get("DVB396956." + userIen + ".1", sub, "0");
            if (p0 == null) {
                continue;
            }
            String ptIen = VistaGlobalStore.pieceOf(p0, "^", 1);
            String expDate = VistaGlobalStore.pieceOf(p0, "^", 2);
            String pt0 = store.get("DPT", ptIen, "0");
            String ptName = pt0 == null ? "" : VistaGlobalStore.pieceOf(pt0, "^", 1);
            String ssn = pt0 == null ? "" : VistaGlobalStore.pieceOf(pt0, "^", 9);
            String dob = pt0 == null ? "" : VistaGlobalStore.pieceOf(pt0, "^", 3);
            String icn = store.get("DPT", ptIen, "991.01");
            out.add("^" + ptIen + "^" + ptName + "^" + VistaGlobalStore.formatFmDate(expDate)
                    + "^" + expDate + "^" + ssn + "^" + VistaGlobalStore.formatFmDate(dob)
                    + "^" + (icn == null ? "" : icn));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse selfReferral(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB39617")) {
            String p0 = store.get("DVB39617", ien, "0");
            if (p0 == null || !dfn.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                continue;
            }
            String p25 = store.get("DVB39617", ien, "25");
            if (!"Y".equals(p25)) {
                continue;
            }
            String p5 = store.get("DVB39617", ien, "5");
            String p9 = store.get("DVB39617", ien, "9");
            out.add(VistaGlobalStore.formatFmDate(p5) + " " + (p9 == null ? "" : p9));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse surgeryCase(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Not a valid patient"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SRF")) {
            String p0 = store.get("SRF", ien, "0");
            if (p0 == null || !dfn.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                continue;
            }
            String op = store.get("SRF", ien, "OP");
            String opVal = op == null ? "" : VistaGlobalStore.pieceOf(op, "^", 1);
            out.add(ien + "^" + VistaGlobalStore.pieceOf(p0, "^", 9) + "^" + opVal);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse templateDefinition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String type = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        int t;
        try {
            t = Integer.parseInt(type) + 2;
        } catch (NumberFormatException e) {
            t = 3;
        }
        List<String> out = new ArrayList<>();
        String sub = "DVB39618." + ien + "." + t;
        for (String j : store.orderIens(sub)) {
            String v = store.get(sub, j, "0");
            out.add(v == null ? "" : v);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse templateReportFull(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String startDt = req.arg(0);
        String endDt = req.arg(1);
        String dlmt = req.arg(2);
        boolean csv = "1".equals(dlmt);
        List<String> out = new ArrayList<>();
        if (csv) {
            out.add("Patient Name,Author,Date/Time Created,Date/Time Signed,Status,Template");
        }
        for (String ien : store.orderIens("DVB39617")) {
            String p0 = store.get("DVB39617", ien, "0");
            if (p0 == null) {
                continue;
            }
            String dte = VistaGlobalStore.pieceOf(p0, "^", 3);
            if (startDt != null && !startDt.isEmpty() && dte.compareTo(startDt) <= 0) {
                continue;
            }
            if (endDt != null && !endDt.isEmpty() && dte.compareTo(endDt) > 0) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(p0, "^", 1);
            String pt0 = store.get("DPT", dfn, "0");
            String name = pt0 == null ? "" : VistaGlobalStore.pieceOf(pt0, "^", 1);
            String author = VistaGlobalStore.pieceOf(p0, "^", 2);
            String signed = VistaGlobalStore.pieceOf(p0, "^", 5);
            String status = store.get("DVB39617", ien, "5");
            String st = status == null ? "" : VistaGlobalStore.pieceOf(status, "^", 2);
            String tmpl = store.get("DVB39617", ien, "9");
            String sep = csv ? "," : "^";
            out.add(name + sep + author + sep + VistaGlobalStore.formatFmDate(dte) + sep
                    + VistaGlobalStore.formatFmDate(signed) + sep + st + sep + (tmpl == null ? "" : tmpl));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse contractedExamCrypto(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String val = req.arg(1);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String[] parts = val.split("\\^", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append('^');
            }
            String p = parts[i];
            if ("1".equals(type)) {
                sb.append("ENC(").append(p).append(')');
            } else if ("2".equals(type)) {
                sb.append(p.startsWith("ENC(") && p.endsWith(")")
                        ? p.substring(4, p.length() - 1) : p);
            } else {
                sb.append(p);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse contractedExamReports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CERPTS^DVBACER1: In the shadow environment the HFS open fails / no data,
        // so the live YottaDB returns null. Match that.
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    private VistaRpc.RpcResponse capriAlertsData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String st = req.arg(0);
        String duz = req.arg(1);
        String ut = req.arg(2);
        String statuses = (st == null || st.isEmpty()) ? "ADOS" : st;
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB39617")) {
            String p0 = store.get("DVB39617", ien, "0");
            if (p0 == null) {
                continue;
            }
            String stat = store.get("DVB39617", ien, "5");
            String s = stat == null ? "" : VistaGlobalStore.pieceOf(stat, "^", 2);
            if (!statuses.contains(s)) {
                continue;
            }
            String dmIen = VistaGlobalStore.pieceOf(p0, "^", 2);
            String trIen = VistaGlobalStore.pieceOf(p0, "^", 10);
            String usr = "T".equals(ut) ? trIen : dmIen;
            if ((duz == null || duz.isEmpty()) && !usr.equals(req.duz())) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(p0, "^", 1);
            String pt0 = store.get("DPT", dfn, "0");
            String ptName = pt0 == null ? "" : VistaGlobalStore.pieceOf(pt0, "^", 1);
            String form = store.get("DVB39617", ien, "9");
            out.add(ien + "^" + dfn + "^" + ptName + "^" + s + "^" + (form == null ? "" : form));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriCmtIepdReset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String par = store.get("XTV898951", "DVBAB CAPRI CMT IEPD RESET", "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), par == null ? "" : par);
    }

    private VistaRpc.RpcResponse capriCmtSkipCond(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> vals = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String p0 = store.get("XTV898951", ien, "0");
            if (p0 == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(p0, "^", 1);
            if ("DVBAB CAPRI SKIP CONDFIELD".equals(name)) {
                String v = store.get("XTV898951", ien, "1");
                if (v != null && !v.isEmpty()) {
                    vals.add(v);
                }
            }
        }
        if (vals.isEmpty()) {
            out.add("-1^Parameter Empty");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(String.valueOf(vals.size()));
        out.addAll(vals);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriCmtSsnVar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String p0 = store.get("XTV898951", ien, "0");
            if (p0 == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(p0, "^", 1);
            if ("DVBAB CAPRI CMT SSN VAR".equals(name)) {
                String v = store.get("XTV898951", ien, "1");
                if (v != null && !v.isEmpty()) {
                    out.add(v);
                }
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriCmtToggle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String par = store.get("XTV898951", "DVBAB CAPRI CMT TOGGLE", "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), par == null ? "" : par);
    }

    private VistaRpc.RpcResponse capriGetAllParam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String p0 = store.get("XTV898951", ien, "0");
            if (p0 == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(p0, "^", 1);
            if (name.isEmpty() || name.contains("XPAR")) {
                continue;
            }
            String val = store.get("XTV898951", ien, "1");
            out.add(name + "^" + (val == null ? "" : val));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetDbqPdf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String ct = req.arg(1);
        if (ien == null || ien.isEmpty() || !store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO RECORD EXISTS");
        }
        String exName = store.get("DVB39617", ien, "14." + ct + ".2");
        if (exName == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO RECORD EXISTS");
        }
        String seq = store.get("DVB39617", ien, "1.0");
        int max = 0;
        try {
            max = Integer.parseInt(VistaGlobalStore.pieceOf(seq, "^", 3));
        } catch (NumberFormatException ignored) {
            max = 0;
        }
        int exCt = 0;
        for (int i = 1; i <= max; i++) {
            String lst = store.get("DVB39617", ien, "1." + i + ".0");
            if (lst != null && exName.equals(VistaGlobalStore.pieceOf(lst, "^", 2))) {
                exCt = i;
                break;
            }
        }
        if (exCt == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String sv = store.get("DVB39617", ien, "1." + exCt + ".0");
        String svNum = sv == null ? "" : VistaGlobalStore.pieceOf(sv, "^", 3);
        if (svNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> out = new ArrayList<>();
        String sub = "DVB39617." + ien + ".15." + svNum + ".2";
        for (String j : store.orderIens(sub)) {
            String v = store.get(sub, j, "0");
            out.add(v == null ? "" : v);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetDbqXml(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String ct = req.arg(1);
        if (ien == null || ien.isEmpty() || !store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO RECORD EXISTS");
        }
        String sub = "DVB39617." + ien + ".14." + ct + ".3";
        List<String> out = new ArrayList<>();
        for (String j : store.orderIens(sub)) {
            String v = store.get(sub, j, "0");
            out.add(v == null ? "" : v);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO RECORD EXISTS");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetExamHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No worksheet IEN was provided");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Worksheet IEN=" + ien + " does not exist");
        }
        List<String> out = new ArrayList<>();
        String sub = "DVB39617." + ien + ".15";
        for (String sv : store.orderIens(sub)) {
            String p1 = store.get(sub, sv, "1");
            if (p1 == null) {
                continue;
            }
            String svdt = VistaGlobalStore.pieceOf(p1, "^", 1);
            String msg = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(p1, "^", 3), "|", 2);
            String ver = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(p1, "^", 3), "|", 3);
            String usr = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(p1, "^", 3), "|", 4);
            out.add(sv + "^" + VistaGlobalStore.formatFmDate(svdt) + "^" + msg + "^" + ver + "^" + usr);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Worksheet IEN=" + ien + " has no exam history");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetExamReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String sdt = req.arg(1);
        String edt = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ien != null && !ien.isEmpty()) {
            String sub = "DVB39617." + ien + ".14";
            for (String xmlIen : store.orderIens(sub)) {
                String p0 = store.get(sub, xmlIen, "0");
                if (p0 == null) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(p0, "^", 3);
                String sta = VistaGlobalStore.pieceOf(p0, "^", 2);
                out.add(name + "^" + ien + "^" + sta);
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String ws : store.orderIens("DVB39617")) {
            String p0 = store.get("DVB39617", ws, "0");
            if (p0 == null) {
                continue;
            }
            String dte = VistaGlobalStore.pieceOf(p0, "^", 3);
            if (sdt != null && !sdt.isEmpty() && dte.compareTo(sdt) < 0) {
                continue;
            }
            if (edt != null && !edt.isEmpty() && dte.compareTo(edt) > 0) {
                continue;
            }
            out.add(ws + "^" + VistaGlobalStore.pieceOf(p0, "^", 1) + "^" + dte);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetGithubDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String par = store.get("XTV898951", "DVBAB CAPRI GITHUB ERROR DATE", "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), (par == null || par.isEmpty()) ? "-1" : par);
    }

    private VistaRpc.RpcResponse capriGetWorksheetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING DATA");
        }
        List<String> out = new ArrayList<>();
        for (String ws : store.orderIens("DVB39617")) {
            String p0 = store.get("DVB39617", ws, "0");
            if (p0 == null || !dfn.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                continue;
            }
            String auth = VistaGlobalStore.pieceOf(p0, "^", 2);
            String name = store.get("DVB39617", ws, "9");
            String stat = store.get("DVB39617", ws, "11");
            String sdt = store.get("DVB39617", ws, "5");
            String won = store.get("DVB39617", ws, "13");
            String ir = store.get("DVB39617", ws, "25");
            String cpflg = store.exists("DVB39617", ws + ".3") ? "P" : "C";
            out.add(ws + "^" + dfn + "^" + (name == null ? "" : name) + "^"
                    + (sdt == null ? "" : sdt) + "^" + auth + "^" + (stat == null ? "" : stat)
                    + "^^^^" + cpflg + "^" + (won == null ? "" : won) + "^" + (ir == null ? "" : ir));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO WORKSHEETS");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriGetCancelReason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB3965")) {
            String p0 = store.get("DVB3965", ien, "0");
            if (p0 == null) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(p0, "^", 2);
            if (!"1".equals(active)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(p0, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse capriLookupOptset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String optList = req.arg(0);
        if (optList == null || optList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String[] opts = optList.split("\\^", -1);
        for (String opt : opts) {
            if (opt.isEmpty()) {
                continue;
            }
            String optIen = null;
            for (String ien : store.orderIens("DIC19")) {
                String p0 = store.get("DIC19", ien, "0");
                if (p0 != null && opt.equals(VistaGlobalStore.pieceOf(p0, "^", 1))) {
                    optIen = ien;
                    break;
                }
            }
            if (optIen == null) {
                out.add(opt + ":0^");
                continue;
            }
            String p0 = store.get("DIC19", optIen, "0");
            String msg = p0 == null ? "" : VistaGlobalStore.pieceOf(p0, "^", 3);
            String sched = "NONE";
            String taskId = "NONE";
            for (String sIen : store.orderIens("DIC19.2")) {
                String s0 = store.get("DIC19.2", sIen, "0");
                if (s0 != null && optIen.equals(VistaGlobalStore.pieceOf(s0, "^", 1))) {
                    sched = s0;
                    String t = store.get("DIC19.2", sIen, "1");
                    if (t != null && !t.isEmpty()) {
                        taskId = t;
                    }
                    break;
                }
            }
            out.add(opt + ":1^" + msg + "^SCHEDULE:" + sched + "^TASKID:" + taskId);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}