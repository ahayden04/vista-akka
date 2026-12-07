package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIC556S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIC";
    }

    @Override
    public int packageIen() {
        return 556;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIC GET SC CONDITIONS",
                "DSIC GET SCHED APPTS",
                "DSIC GET VISITS ONLY",
                "DSIC GET VISITS/APPOINTMENT",
                "DSIC ICD9 ACTIVE",
                "DSIC ICD9 GET DIAGNOSIS",
                "DSIC PX GET SELECTED VISITS",
                "DSIC PX GET VISIT FLDS",
                "DSIC PX GET VISIT INFO",
                "DSIC PX GET VISIT INFO2",
                "DSIC PX IMMUN LIST",
                "DSIC SR DETAIL",
                "DSIC SR LIST",
                "DSIC TIU LIST SPECIAL DOCS",
                "DSIC USER DEF DIV",
                "DSIC USER ID",
                "DSIC USR CLASS MEMBERSHIP",
                "DSIC XPD LAST INSTALL",
                "DSIC XPD VERSION",
                "DSIC XUTIL NAME COMPONENT",
                "DSIC DDR LISTER",
                "DSIC DPT TEST PATIENT",
                "DSIC FM FIND",
                "DSIC FM LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIC GET SC CONDITIONS" -> scConditions(req, store);
            case "DSIC GET SCHED APPTS" -> schedAppts(req, store);
            case "DSIC GET VISITS ONLY" -> visitsOnly(req, store);
            case "DSIC GET VISITS/APPOINTMENT" -> visitsAppt(req, store);
            case "DSIC ICD9 ACTIVE" -> icd9Active(req, store);
            case "DSIC ICD9 GET DIAGNOSIS" -> icd9Diagnosis(req, store);
            case "DSIC PX GET SELECTED VISITS" -> pxSelectedVisits(req, store);
            case "DSIC PX GET VISIT FLDS" -> pxVisitFlds(req, store);
            case "DSIC PX GET VISIT INFO" -> pxVisitInfo(req, store);
            case "DSIC PX GET VISIT INFO2" -> pxVisitInfo2(req, store);
            case "DSIC PX IMMUN LIST" -> pxImmunList(req, store);
            case "DSIC SR DETAIL" -> srDetail(req, store);
            case "DSIC SR LIST" -> srList(req, store);
            case "DSIC TIU LIST SPECIAL DOCS" -> tiuListSpecial(req, store);
            case "DSIC USER DEF DIV" -> userDefDiv(req, store);
            case "DSIC USER ID" -> userId(req, store);
            case "DSIC USR CLASS MEMBERSHIP" -> usrClassMembership(req, store);
            case "DSIC XPD LAST INSTALL" -> xpdLastInstall(req, store);
            case "DSIC XPD VERSION" -> xpdVersion(req, store);
            case "DSIC XUTIL NAME COMPONENT" -> nameComponent(req, store);
            case "DSIC DDR LISTER" -> ddrLister(req, store);
            case "DSIC DPT TEST PATIENT" -> dptTestPatient(req, store);
            case "DSIC FM FIND" -> fmFind(req, store);
            case "DSIC FM LIST" -> fmList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // DSICDPT1 GET - validate lookup value, return DFN^name^ssn or -1^err
    // ------------------------------------------------------------------
    private String dsicDptGet(VistaGlobalStore store, String x, String type) {
        String pat = x == null ? "" : x;
        String typ = type == null ? "" : type;
        if (pat.isEmpty()) {
            return "-1^No lookup value received";
        }
        String dfn = null;
        boolean isNum = pat.equals(String.valueOf(parseLongSafe(pat, Long.MIN_VALUE)));
        if (typ.isEmpty() && isNum && store.exists("DPT", pat)) {
            dfn = pat;
        }
        if (dfn == null) {
            // SSN lookup: 9N.1"P"
            if (pat.matches("\\d{9}P?")) {
                String ssn = pat.endsWith("P") ? pat.substring(0, 9) : pat;
                String found = findDptBySsn(store, ssn);
                if (found != null) {
                    dfn = found;
                }
            }
            if (dfn == null) {
                String found = findDptByName(store, pat);
                if (found != null) {
                    dfn = found;
                }
            }
        }
        if (dfn == null) {
            return "-1^No match found for lookup value: " + pat;
        }
        String z = store.get("DPT", dfn, "0");
        if (z == null || z.isEmpty()) {
            return "-1^Bad data detected, ^DPT(" + dfn + ",0) does not exist";
        }
        String name = VistaGlobalStore.pieceOf(z, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(z, "^", 9);
        String ssnOut = ssn;
        if (!ssn.isEmpty()) {
            String d1 = ssn.length() >= 3 ? ssn.substring(0, 3) : ssn;
            String d2 = ssn.length() >= 5 ? ssn.substring(3, 5) : "";
            String d3 = ssn.length() > 5 ? ssn.substring(5) : "";
            ssnOut = ssn + ";" + d1 + "-" + d2 + "-" + d3;
        }
        return dfn + "^" + name + "^" + ssnOut;
    }

    private String findDptBySsn(VistaGlobalStore store, String ssn) {
        for (String ien : store.orderIens("DPT")) {
            String rec = store.get("DPT", ien, "0");
            if (rec == null) {
                continue;
            }
            if (ssn.equals(VistaGlobalStore.pieceOf(rec, "^", 9))) {
                return ien;
            }
        }
        return null;
    }

    private String findDptByName(VistaGlobalStore store, String name) {
        String up = VistaKernelLib.up(name);
        for (String ien : store.orderIens("DPT")) {
            String rec = store.get("DPT", ien, "0");
            if (rec == null) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (VistaKernelLib.up(nm).startsWith(up)) {
                return ien;
            }
        }
        return null;
    }

    // ------------------------------------------------------------------
    // DSIC GET SC CONDITIONS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse scConditions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String appt = VistaGlobalStore.pieceOf(data, "^", 2);
        String vst = VistaGlobalStore.pieceOf(data, "^", 4);
        String lookup = dfn.isEmpty() ? "0" : dfn;
        String get = dsicDptGet(store, lookup, "");
        if (get.startsWith("-1^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(get));
        }
        String realDfn = VistaGlobalStore.pieceOf(get, "^", 1);
        if (appt.isEmpty() && vst.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No appointment/visit date"));
        }
        String[] keys = {"AO", "EC", "IR", "SC", "MST", "HNC", "CV", "SHAD"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) {
                sb.append('^');
            }
            String v = store.piece("DPT", realDfn, "SCCOND", i + 1);
            sb.append(v == null || v.isEmpty() ? "" : "1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    // ------------------------------------------------------------------
    // DSIC GET SCHED APPTS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse schedAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String scr = req.arg(1);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String lookup = dfn.isEmpty() ? "0" : dfn;
        String get = dsicDptGet(store, lookup, "");
        if (get.startsWith("-1^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(get));
        }
        String realDfn = VistaGlobalStore.pieceOf(get, "^", 1);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String pat = store.get("SD40961", ien, "0");
            if (pat == null || !realDfn.equals(VistaGlobalStore.pieceOf(pat, "^", 1))) {
                continue;
            }
            if (!scr.isEmpty() && !matchesScreen(scr, pat)) {
                continue;
            }
            out.add(ien + "^" + pat);
        }
        if (out.isEmpty()) {
            out.add("-1^No appointments found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private boolean matchesScreen(String scr, String rec) {
        for (String part : scr.split(";")) {
            String key = VistaGlobalStore.pieceOf(part, "^", 1);
            String val = VistaGlobalStore.pieceOf(part, "^", 2);
            if (key.isEmpty() || val.isEmpty()) {
                continue;
            }
            if (!rec.contains(val)) {
                return false;
            }
        }
        return true;
    }

    // ------------------------------------------------------------------
    // DSIC GET VISITS ONLY
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse visitsOnly(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN"));
        }
        String get = dsicDptGet(store, dfn, "");
        if (get.startsWith("-1^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(get));
        }
        String realDfn = VistaGlobalStore.pieceOf(get, "^", 1);
        List<String> out = new ArrayList<>();
        // Iterate visits in file 9000010 (^AUPNVSIT) - global key AUPNVSIT
        List<String> iens = store.orderIens("AUPNVSIT");
        for (String ien : iens) {
            String rec = store.get("AUPNVSIT", ien, "0");
            if (rec == null) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 2);
            if (!realDfn.equals(pat)) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!beg.isEmpty() && dt.compareTo(beg) < 0) {
                continue;
            }
            if (!end.isEmpty() && dt.compareTo(end) > 0) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(rec, "^", 4);
            String extDt = VistaKernelLib.fmte(dt, "M");
            String extLoc = locName(store, loc);
            out.add("V^" + ien + "^" + extDt + "^" + extLoc + "^" + dt + "^" + loc);
        }
        if (out.isEmpty()) {
            out.add("-1^No visits found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String locName(VistaGlobalStore store, String loc) {
        if (loc == null || loc.isEmpty()) {
            return "";
        }
        String rec = store.get("SC", loc, "0");
        if (rec == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(rec, "^", 1);
    }

    // ------------------------------------------------------------------
    // DSIC GET VISITS/APPOINTMENT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse visitsAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String lookup = dfn.isEmpty() ? "0" : dfn;
        String get = dsicDptGet(store, lookup, "");
        if (get.startsWith("-1^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(get));
        }
        String realDfn = VistaGlobalStore.pieceOf(get, "^", 1);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("AUPNVSIT")) {
            String rec = store.get("AUPNVSIT", ien, "0");
            if (rec == null) {
                continue;
            }
            if (realDfn.equals(VistaGlobalStore.pieceOf(rec, "^", 2))) {
                out.add(ien + "^" + rec);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No visits/appointments found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse icd9Active(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vicd = req.arg(0);
        String cdt = req.arg(1);
        if (vicd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICD code received");
        }
        String rec = store.get("DIC42", vicd, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Code " + vicd + " not found");
        }
        String inact = VistaGlobalStore.pieceOf(rec, "^", 12);
        if (!inact.isEmpty() && !cdt.isEmpty() && inact.compareTo(cdt) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Inactive as of " + cdt);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse icd9Diagnosis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vicd = req.arg(0);
        String cdt = req.arg(2);
        if (vicd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICD code received");
        }
        String rec = store.get("DIC42", vicd, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Code " + vicd + " not found");
        }
        String inact = VistaGlobalStore.pieceOf(rec, "^", 12);
        if (!inact.isEmpty() && !cdt.isEmpty() && inact.compareTo(cdt) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Code inactive as of " + cdt);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), vicd + "^" + rec);
    }

    private VistaRpc.RpcResponse pxSelectedVisits(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No DFN valued received"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("AUPNVSIT")) {
            String rec = store.get("AUPNVSIT", ien, "0");
            if (rec == null) {
                continue;
            }
            if (dfn.equals(VistaGlobalStore.pieceOf(rec, "^", 2))) {
                out.add(ien + "^" + rec);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No selected visits found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pxVisitFlds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dsicd = req.arg(0);
        if (dsicd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No visit ifn received"));
        }
        String ien = VistaGlobalStore.pieceOf(dsicd, "^", 1);
        String fld = VistaGlobalStore.pieceOf(dsicd, "^", 2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No visit ifn received"));
        }
        String rec = store.get("AUPNVSIT", ien, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Visit not found"));
        }
        if (fld.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(ien + "^" + rec));
        }
        String val = VistaGlobalStore.pieceOf(rec, "^", parseIntSafe(fld, 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(fld + "^" + val + "^" + val));
    }

    // ------------------------------------------------------------------
    // DSIC PX GET VISIT INFO
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse pxVisitInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Visit ien received"));
        }
        String rec = store.get("AUPNVSIT", ien, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Visit not found"));
        }
        String dt = VistaGlobalStore.pieceOf(rec, "^", 1);
        String ext = VistaKernelLib.fmte(dt, "M");
        // p1=fm dt, p2=ext dt, p3..p12 empty unless PCE data present
        StringBuilder sb = new StringBuilder();
        sb.append(dt).append('^').append(ext);
        // p3..p12 - attempt to read PCE diagnosis/providers from VST node 800
        String vst800 = store.getSub("AUPNVSIT", ien, "VST", ien);
        String sc = "";
        if (vst800 != null) {
            // pieces 1..6 -> y if 1
            StringBuilder scb = new StringBuilder();
            for (int i = 1; i <= 6; i++) {
                String v = VistaGlobalStore.pieceOf(vst800, "^", i);
                scb.append("1".equals(v) ? "y" : "");
            }
            sc = scb.toString();
        }
        // p3..p6 empty (no PCE diag/providers in this slice)
        sb.append("^^^^");
        sb.append(sc);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    private VistaRpc.RpcResponse pxVisitInfo2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No input value received"));
        }
        String ien = VistaGlobalStore.pieceOf(data, "^", 1);
        String fmt = VistaGlobalStore.pieceOf(data, "^", 2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No input value received"));
        }
        String rec = store.get("AUPNVSIT", ien, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Visit not found"));
        }
        List<String> out = new ArrayList<>();
        String[] codes = {".01", ".02", ".03", ".05", ".06", ".07", ".08"};
        for (int i = 0; i < codes.length; i++) {
            String val = VistaGlobalStore.pieceOf(rec, "^", i + 1);
            String ext = "E".equals(fmt) || "B".equals(fmt) || fmt.isEmpty()
                    ? VistaKernelLib.fmte(val, "M") : val;
            out.add(codes[i] + "^" + val + "^" + ext);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pxImmunList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String rec = store.get("GMR1208", ien, "0");
            if (rec == null) {
                continue;
            }
            if (dfn.equals(VistaGlobalStore.pieceOf(rec, "^", 1))) {
                out.add(ien + "^" + rec);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No immunizations found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse srDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sr = req.arg(0);
        String flag = req.arg(1);
        if (sr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No surgical case number received"));
        }
        if (flag.isEmpty()) {
            flag = "AO";
        }
        if ("*".equals(flag)) {
            flag = "OPAN";
        }
        String rec = store.get("SC", sr, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Surgical case not found"));
        }
        List<String> out = new ArrayList<>();
        String[] types = {"O", "P", "A", "N"};
        String[] titles = {"OPERATION REPORT", "PROCEDURE REPORT", "ANESTHESIA REPORT", "NURSE REPORT"};
        for (int i = 0; i < types.length; i++) {
            if (flag.contains(types[i])) {
                out.add("---------------------------------------------------------------");
                out.add("                    " + titles[i]);
                out.add("---------------------------------------------------------------");
                out.add(VistaGlobalStore.pieceOf(rec, "^", i + 1));
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No reports requested");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse srList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String alpha = req.arg(1);
        String omega = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String rec = store.get("SC", ien, "0");
            if (rec == null) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 1);
            String dt = VistaGlobalStore.pieceOf(rec, "^", 3);
            if (!dfn.equals(pat)) {
                continue;
            }
            if (!alpha.isEmpty() && dt.compareTo(alpha) < 0) {
                continue;
            }
            if (!omega.isEmpty() && dt.compareTo(omega) > 0) {
                continue;
            }
            out.add(ien + "^" + rec);
        }
        if (out.isEmpty()) {
            out.add("-1^No cases found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tiuListSpecial(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vp = req.arg(0);
        String rec = req.arg(2);
        if (vp.isEmpty() && rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No valid DSICVP nor REC values received"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("TIU8925")) {
            String r = store.get("TIU8925", ien, "0");
            if (r == null) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(r, "^", 7);
            if (!"S".equals(status) && !"signed".equalsIgnoreCase(status)) {
                continue;
            }
            if (!vp.isEmpty() && !r.contains(vp)) {
                continue;
            }
            if (!rec.isEmpty() && !r.contains(rec)) {
                continue;
            }
            out.add(ien + "^" + r);
        }
        if (out.isEmpty()) {
            out.add("-1^No documents found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // DSIC USER DEF DIV
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse userDefDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String site = req.arg(1);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No user DUZ value received");
        }
        // DIV4^XUSER - read ^VA(200,duz,2,ien,0) piece 2 = institution
        Map<String, String> divs = new LinkedHashMap<>();
        List<String> sub = store.getSubEntries("VA200", duz, "2");
        if (sub != null) {
            for (String ien : sub) {
                String rec = store.get("VA200", duz, "2," + ien + ",0");
                if (rec == null) {
                    rec = store.getSub("VA200", duz, "2", ien);
                }
                if (rec == null) {
                    continue;
                }
                String inst = VistaGlobalStore.pieceOf(rec, "^", 2);
                divs.put(ien, inst);
            }
        }
        if (divs.isEmpty()) {
            if (!site.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), siteResult(store));
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^User has no divisions defined");
        }
        // find default: entry with empty value (marked default) or single entry
        String def = null;
        int count = 0;
        for (Map.Entry<String, String> e : divs.entrySet()) {
            count++;
            if (e.getValue() == null || e.getValue().isEmpty()) {
                def = e.getKey();
            }
        }
        String chosen = null;
        if (def != null) {
            chosen = def;
        } else if (count == 1) {
            chosen = divs.keySet().iterator().next();
        }
        if (chosen == null) {
            if (!site.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), siteResult(store));
            }
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^User has division(s), none marked as default");
        }
        // chosen is a division ien in file 40.8; NS^XUAF4 gives name^station
        String divRec = store.get("DG40.8", chosen, "0");
        String instPtr = divRec == null ? "" : VistaGlobalStore.pieceOf(divRec, "^", 7);
        String instRec = store.get("DIC4", instPtr, "0");
        String name = instRec == null ? "" : VistaGlobalStore.pieceOf(instRec, "^", 1);
        String station = "";
        if (!instPtr.isEmpty()) {
            String st = store.get("DIC4", instPtr, "99");
            if (st != null) {
                station = VistaGlobalStore.pieceOf(st, "^", 1);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), chosen + "^" + name + "^" + station);
    }

    private String siteResult(VistaGlobalStore store) {
        // SITE^VASITE - return primary institution
        String prim = store.get("VA389.9", "1", "0");
        if (prim == null) {
            return "-1";
        }
        String div = VistaGlobalStore.pieceOf(prim, "^", 1);
        String divRec = store.get("DG40.8", div, "0");
        String instPtr = divRec == null ? "" : VistaGlobalStore.pieceOf(divRec, "^", 7);
        String instRec = store.get("DIC4", instPtr, "0");
        String name = instRec == null ? "" : VistaGlobalStore.pieceOf(instRec, "^", 1);
        String station = "";
        if (!instPtr.isEmpty()) {
            String st = store.get("DIC4", instPtr, "99");
            if (st != null) {
                station = VistaGlobalStore.pieceOf(st, "^", 1);
            }
        }
        return instPtr + "^" + name + "^" + station;
    }

    // ------------------------------------------------------------------
    // DSIC USER ID
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse userId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String flags = req.arg(1);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No user DUZ value received"));
        }
        String rec = store.get("VA200", duz, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^NEW PERSON record " + duz + " does not exist"));
        }
        if (flags.isEmpty()) {
            flags = "ADNSTVv";
        }
        if (flags.contains("A") && flags.contains("a")) {
            flags = flags.replace("a", "");
        }
        List<String> out = new ArrayList<>();
        // SSN field 9
        if (flags.contains("S")) {
            String ssn = VistaGlobalStore.pieceOf(rec, "^", 9);
            if (!ssn.isEmpty()) {
                out.add("SSN^" + ssn);
            }
        }
        // DEA field 53.2
        if (flags.contains("D")) {
            String dea = store.piece("VA200", duz, "53.2", 1);
            if (dea == null) {
                dea = store.getSub("VA200", duz, "53.2", "0");
                if (dea != null) {
                    dea = VistaGlobalStore.pieceOf(dea, "^", 1);
                }
            }
            if (dea != null && !dea.isEmpty()) {
                out.add("DEA^" + dea);
            }
        }
        // NPI field 41.99
        if (flags.contains("N")) {
            String npi = store.piece("VA200", duz, "41.99", 1);
            if (npi == null) {
                npi = store.getSub("VA200", duz, "41.99", "0");
                if (npi != null) {
                    npi = VistaGlobalStore.pieceOf(npi, "^", 1);
                }
            }
            if (npi != null && !npi.isEmpty()) {
                out.add("NPI^" + npi);
            }
        }
        // TAX field 53.92
        if (flags.contains("T")) {
            String tax = store.piece("VA200", duz, "53.92", 1);
            if (tax == null) {
                tax = store.getSub("VA200", duz, "53.92", "0");
                if (tax != null) {
                    tax = VistaGlobalStore.pieceOf(tax, "^", 1);
                }
            }
            if (tax != null && !tax.isEmpty()) {
                out.add("TAX^" + tax);
            }
        }
        // VA# field 53.3
        if (flags.contains("v")) {
            String va = store.piece("VA200", duz, "53.3", 1);
            if (va == null) {
                va = store.getSub("VA200", duz, "53.3", "0");
                if (va != null) {
                    va = VistaGlobalStore.pieceOf(va, "^", 1);
                }
            }
            if (va != null && !va.isEmpty()) {
                out.add("VA^" + va);
            }
        }
        // VPID field 9000
        if (flags.contains("V")) {
            String vpid = store.piece("VA200", duz, "9000", 1);
            if (vpid == null) {
                vpid = store.getSub("VA200", duz, "9000", "0");
                if (vpid != null) {
                    vpid = VistaGlobalStore.pieceOf(vpid, "^", 1);
                }
            }
            if (vpid != null && !vpid.isEmpty()) {
                out.add("VPID^" + vpid);
            }
        }
        // Alternate IDs field 21600 (multiple 200.0216)
        if (flags.contains("A") || flags.contains("a")) {
            List<String> altSub = store.getSubEntries("VA200", duz, "21600");
            if (altSub != null) {
                for (String ien : altSub) {
                    String altRec = store.get("VA200", duz, "21600," + ien + ",0");
                    if (altRec == null) {
                        altRec = store.getSub("VA200", duz, "21600", ien);
                    }
                    if (altRec == null) {
                        continue;
                    }
                    String val = VistaGlobalStore.pieceOf(altRec, "^", 1);
                    if (val.isEmpty()) {
                        continue;
                    }
                    String loc = VistaGlobalStore.pieceOf(altRec, "^", 4);
                    out.add("OAI^" + val + "^" + loc);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("-1^Either invalid flags received, or file 200 fields do not exist");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse usrClassMembership(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No INPUT array received"));
        }
        String user = "";
        String date = "";
        for (String part : input.split(";")) {
            String name = VistaGlobalStore.pieceOf(part, "^", 1).toUpperCase();
            String val = VistaGlobalStore.pieceOf(part, "^", 2);
            if ("USER".equals(name)) {
                user = val;
            } else if ("DATE".equals(name)) {
                date = val;
            }
        }
        if (user.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No USER received"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String rec = store.get("XTV898951", ien, "0");
            if (rec == null) {
                continue;
            }
            if (!user.equals(VistaGlobalStore.pieceOf(rec, "^", 1))) {
                continue;
            }
            String eff = VistaGlobalStore.pieceOf(rec, "^", 4);
            String exp = VistaGlobalStore.pieceOf(rec, "^", 5);
            if (!date.isEmpty() && !"*".equals(date) && !"T".equals(date)) {
                if (!eff.isEmpty() && eff.compareTo(date) > 0) {
                    continue;
                }
                if (!exp.isEmpty() && exp.compareTo(date) < 0) {
                    continue;
                }
            }
            out.add(ien + "^" + rec);
        }
        if (out.isEmpty()) {
            out.add("-1^No class memberships found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse xpdLastInstall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkg = req.arg(0);
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No KIDS INSTALL name received");
        }
        String last = "";
        for (String ien : store.orderIens("XTV898951")) {
            String rec = store.get("XTV898951", ien, "0");
            if (rec == null) {
                continue;
            }
            if (rec.contains(pkg)) {
                String dt = VistaGlobalStore.pieceOf(rec, "^", 2);
                if (dt.compareTo(last) > 0) {
                    last = dt;
                }
            }
        }
        if (last.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No matches found for " + pkg);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), last);
    }

    private VistaRpc.RpcResponse xpdVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkg = req.arg(0);
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String rec = store.get("DIC9", pkg, "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String ver = VistaGlobalStore.pieceOf(rec, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), ver.isEmpty() ? "-1" : ver);
    }

    private VistaRpc.RpcResponse nameComponent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vname = req.arg(0);
        if (vname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No name received");
        }
        String last = VistaGlobalStore.pieceOf(vname, ",", 1);
        String rest = VistaGlobalStore.pieceOf(vname, ",", 2);
        String first = VistaGlobalStore.pieceOf(rest, " ", 1);
        String middle = VistaGlobalStore.pieceOf(rest, " ", 2);
        String suffix = VistaGlobalStore.pieceOf(rest, " ", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                last + "^" + first + "^" + middle + "^" + suffix);
    }

    // ------------------------------------------------------------------
    // DSIC DDR LISTER
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ddrLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String number = req.arg(4);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file number received"));
        }
        String global = mapFileToGlobal(file);
        if (global == null) {
            // LIST^DIC returns nothing for unsupported file -> empty output
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        int max = "*".equals(number) || number.isEmpty() ? Integer.MAX_VALUE : parseIntSafe(number, 100);
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens(global)) {
            if (count >= max) {
                break;
            }
            String rec = store.get(global, ien, "0");
            if (rec == null) {
                continue;
            }
            if (!iens.isEmpty() && !iens.contains(ien)) {
                continue;
            }
            if (field.isEmpty()) {
                out.add(file + "^" + ien + "^.01^" + VistaGlobalStore.pieceOf(rec, "^", 1));
            } else {
                for (String f : field.split(";")) {
                    int p = parseIntSafe(f, 1);
                    out.add(file + "^" + ien + "^" + f + "^" + VistaGlobalStore.pieceOf(rec, "^", p));
                }
            }
            count++;
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // DSIC DPT TEST PATIENT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dptTestPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String isSsn = req.arg(1);
        String get = dsicDptGet(store, pat, isSsn);
        if (get.startsWith("-1^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(get));
        }
        String dfn = VistaGlobalStore.pieceOf(get, "^", 1);
        long dfnNum = parseLongSafe(dfn, 0);
        if (dfnNum <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(""));
        }
        // TESTPAT^VADPT - test patient flag
        String test = store.piece("DPT", dfn, "TEST", 1);
        if (test == null) {
            test = store.getSub("DPT", dfn, "TEST", "0");
            if (test != null) {
                test = VistaGlobalStore.pieceOf(test, "^", 1);
            }
        }
        if (test != null && "1".equals(test)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    private VistaRpc.RpcResponse fmFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("", ""));
        }
        String file = "";
        String val = "";
        for (String part : input.split(";")) {
            String name = VistaGlobalStore.pieceOf(part, "^", 1).toUpperCase();
            String v = VistaGlobalStore.pieceOf(part, "^", 2);
            if ("FILE".equals(name)) {
                file = v;
            } else if ("VAL".equals(name)) {
                val = v;
            }
        }
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No FILE received"));
        }
        String global = mapFileToGlobal(file);
        if (global == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^File " + file + " not supported"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens(global)) {
            String rec = store.get(global, ien, "0");
            if (rec == null) {
                continue;
            }
            if (!val.isEmpty() && !rec.contains(val)) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
        }
        if (out.isEmpty()) {
            out.add("-1^No matches found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fmList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("", ""));
        }
        String file = "";
        String part = "";
        String number = "";
        for (String p : input.split(";")) {
            String name = VistaGlobalStore.pieceOf(p, "^", 1).toUpperCase();
            String v = VistaGlobalStore.pieceOf(p, "^", 2);
            if ("FILE".equals(name)) {
                file = v;
            } else if ("PART".equals(name)) {
                part = v;
            } else if ("NUMBER".equals(name)) {
                number = v;
            }
        }
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No FILE received"));
        }
        String global = mapFileToGlobal(file);
        if (global == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^File " + file + " not supported"));
        }
        int max = "*".equals(number) || number.isEmpty() ? Integer.MAX_VALUE : parseIntSafe(number, 100);
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens(global)) {
            if (count >= max) {
                break;
            }
            String rec = store.get(global, ien, "0");
            if (rec == null) {
                continue;
            }
            if (!part.isEmpty() && !rec.contains(part)) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
            count++;
        }
        if (out.isEmpty()) {
            out.add("-1^No records found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String mapFileToGlobal(String file) {
        return switch (file) {
            case "2" -> "DPT";
            case "4" -> "DIC4";
            case "9.4" -> "DIC9";
            case "40.7" -> "DIC49";
            case "44" -> "SC";
            case "130" -> "SC";
            case "200" -> "VA200";
            case "9000010" -> "AUPNVSIT";
            case "9000010.11" -> "GMR1208";
            case "8925" -> "TIU8925";
            case "8930" -> "XTV898951";
            case "8930.3" -> "XTV898951";
            default -> null;
        };
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long parseLongSafe(String s, long def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}