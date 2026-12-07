package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DENT58S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DENT";
    }

    @Override
    public int packageIen() {
        return 58;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DENTV TP GET OLD ENCOUNTERS",
                "DENTV TP GET PERIO",
                "DENTV TP GET PSR",
                "DENTVGUI VERSION GET",
                "DENTVICD ACTICD",
                "DENTVICD ICD GET DIAG",
                "DENTVICD ICD10 ACTIVATION DATE",
                "DENTVICD LIST",
                "DENTV ADA CODES QUICK",
                "DENTV GET CATEG/CODES",
                "DENTV TP FILE HNC",
                "DENTV TP GET LAST STATUS",
                "DENTV ADA GET COSTS",
                "DENTV DD GET DATA",
                "DENTV GET COVER PAGE INFO",
                "DENTV TP GET ADA TABLE",
                "DENTV TP GET TRANSACTIONS",
                "DENTV ACTIVE USER PROVIDER",
                "DENTV ADD QL ENTRY",
                "DENTV DD FIELD UPDATE",
                "DENTV DD GET/ADD RECORD",
                "DENTV DD SECURITY KEY",
                "DENTV DEL CANNED COMMENT",
                "DENTV DELETE HISTORY ENTRY"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "no rpc name");
        }
        return switch (rpc) {
            case "DENTV TP GET OLD ENCOUNTERS" -> oldEncounters(req, store);
            case "DENTV TP GET PERIO" -> perio(req, store);
            case "DENTV TP GET PSR" -> psr(req, store);
            case "DENTVGUI VERSION GET" -> version(req);
            case "DENTVICD ACTICD" -> actIcd(req);
            case "DENTVICD ICD GET DIAG" -> icdGetDiag(req);
            case "DENTVICD ICD10 ACTIVATION DATE" -> icd10Activation(req);
            case "DENTVICD LIST" -> icdList(req);
            case "DENTV ADA CODES QUICK" -> adaCodesQuick(req, store);
            case "DENTV GET CATEG/CODES" -> categCodes(req, store);
            case "DENTV TP FILE HNC" -> fileHnc(req);
            case "DENTV TP GET LAST STATUS" -> lastStatus(req, store);
            case "DENTV ADA GET COSTS" -> adaGetCosts(req, store);
            case "DENTV DD GET DATA" -> ddGetData(req, store);
            case "DENTV GET COVER PAGE INFO" -> coverPageInfo(req, store);
            case "DENTV TP GET ADA TABLE" -> adaTable(req, store);
            case "DENTV TP GET TRANSACTIONS" -> transactions(req, store);
            case "DENTV ACTIVE USER PROVIDER" -> activeUserProvider(req, store);
            case "DENTV ADD QL ENTRY" -> addQlEntry(req);
            case "DENTV DD FIELD UPDATE" -> ddFieldUpdate(req);
            case "DENTV DD GET/ADD RECORD" -> ddGetAddRecord(req);
            case "DENTV DD SECURITY KEY" -> ddSecurityKey(req);
            case "DENTV DEL CANNED COMMENT" -> delCannedComment(req, store);
            case "DENTV DELETE HISTORY ENTRY" -> deleteHistoryEntry(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse oldEncounters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No DFN value received"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT2281");
        for (String ien : iens) {
            String pat = store.get("DENT2281", ien, ".02");
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String deleted = store.get("DENT2281", ien, "1.01");
            if (deleted != null && !deleted.isEmpty() && !"0".equals(deleted)) {
                continue;
            }
            String disp = store.get("DENT2281", ien, ".16");
            int dispNum = parseIntSafe(disp);
            if (dispNum < 2) {
                continue;
            }
            String created = store.get("DENT2281", ien, ".03");
            String dateStr = VistaGlobalStore.formatFmDate(created);
            out.add(dateStr + "^" + (dispNum == 2 ? "COMPLETE" : "TERMINATED"));
        }
        if (out.isEmpty()) {
            out.add("-1^no data for selected patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse perio(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no patient"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT2282");
        for (String ien : iens) {
            String pat = store.get("DENT2282", ien, ".02");
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String type = store.get("DENT2282", ien, ".29");
            if (!"2".equals(type)) {
                continue;
            }
            out.add("$START " + ien);
            String code = store.get("DENT2282", ien, ".01");
            String exam = store.get("DENT2282", ien, "2.01");
            String date = store.get("DENT2282", ien, ".13");
            String prov = store.get("DENT2282", ien, ".03");
            out.add(code + "^" + exam + "^" + VistaGlobalStore.formatFmDate(date) + "^" + prov);
            String perio = store.get("DENT2282", ien, "2.3");
            out.add(perio == null ? "" : perio);
            out.add("$END " + ien);
        }
        if (out.isEmpty()) {
            out.add("-1^No PERIO data found for the patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse psr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no patient"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT2282");
        for (String ien : iens) {
            String pat = store.get("DENT2282", ien, ".02");
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String type = store.get("DENT2282", ien, ".29");
            if (!"3".equals(type)) {
                continue;
            }
            String code = store.get("DENT2282", ien, ".01");
            String date = store.get("DENT2282", ien, ".13");
            String prov = store.get("DENT2282", ien, ".03");
            String score = store.get("DENT2282", ien, "3.01");
            out.add(code + "^" + VistaGlobalStore.formatFmDate(date) + "^" + prov + "^" + score);
        }
        if (out.isEmpty()) {
            out.add("-1^No PSR data found for the patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse version(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "6.6.0.47^DENT*1.2*66");
    }

    private VistaRpc.RpcResponse actIcd(VistaRpc.RpcRequest req) {
        String vicd = req.arg(0);
        String cdt = req.arg(1);
        if (vicd == null || vicd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICD code received");
        }
        if (cdt == null || cdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No date received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse icdGetDiag(VistaRpc.RpcRequest req) {
        String vicd = req.arg(0);
        if (vicd == null || vicd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICD code received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), vicd + "^^^^^^^^^^^^^^^^^");
    }

    private VistaRpc.RpcResponse icd10Activation(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "3151001");
    }

    private VistaRpc.RpcResponse icdList(VistaRpc.RpcRequest req) {
        String lookup = req.arg(0);
        if (lookup == null || lookup.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Search Value is a Required Input Parameter"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No codes found"));
    }

    private VistaRpc.RpcResponse adaCodesQuick(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^This user is not a valid dental user"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT2205");
        for (String ien : iens) {
            String user = store.get("DENT2205", ien, ".01");
            if (user == null || !user.equals(duz)) {
                continue;
            }
            String cpt = store.get("DENT2205", ien, "19600");
            if (cpt != null && !cpt.isEmpty()) {
                out.add(cpt);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse categCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        if (typ == null || typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String upper = typ.toUpperCase();
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT228");
        for (String ien : iens) {
            String sub1 = store.get("DENT228", ien, ".07");
            String sub2 = store.get("DENT228", ien, ".08");
            if ((sub1 != null && sub1.equalsIgnoreCase(upper))
                    || (sub2 != null && sub2.equalsIgnoreCase(upper))) {
                String code = store.get("DENT228", ien, ".01");
                String desc = store.get("DENT228", ien, "1");
                out.add(code + "^" + (desc == null ? "" : desc));
            }
        }
        if (out.isEmpty()) {
            out.add("-1^" + upper + " is an invalid category");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fileHnc(VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Data filed");
    }

    private VistaRpc.RpcResponse lastStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String bestIen = null;
        String bestDisp = null;
        List<String> iens = store.orderIens("DENT2281");
        for (String ien : iens) {
            String pat = store.get("DENT2281", ien, ".02");
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String deleted = store.get("DENT2281", ien, "1");
            if (deleted != null && !deleted.isEmpty() && !"0".equals(deleted)) {
                continue;
            }
            String disp = store.get("DENT2281", ien, ".16");
            if (disp == null || disp.isEmpty()) {
                continue;
            }
            if (bestIen == null || parseIntSafe(ien) > parseIntSafe(bestIen)) {
                bestIen = ien;
                bestDisp = disp;
            }
        }
        if (bestIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        int dispNum = parseIntSafe(bestDisp);
        int status = dispNum == 1 ? 0 : (dispNum == 4 ? 2 : 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), status + "^" + bestDisp + "^" + bestIen);
    }

    private VistaRpc.RpcResponse adaGetCosts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT228");
        for (String ien : iens) {
            String code = store.get("DENT228", ien, ".01");
            if (code == null || code.isEmpty()) {
                continue;
            }
            String desc = store.get("DENT228", ien, "1");
            String cost = store.get("DENT228", ien, "1.14");
            String privCost = store.get("DENT228", ien, "1.15");
            String rvu = store.get("DENT228", ien, ".18");
            String key = code.startsWith("D") ? code : "X" + code;
            out.add(key + "^" + code + "  " + (desc == null ? "" : desc) + "^"
                    + (cost == null ? "" : cost) + "^" + (privCost == null ? "" : privCost)
                    + "^" + (rvu == null ? "" : rvu));
        }
        if (out.isEmpty()) {
            out.add("-1^No data found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ddGetData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cpt = req.arg(0);
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No CPT code received"));
        }
        String ien = findDent228ByCode(store, cpt);
        if (ien == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^CPT " + cpt + " not found in ADA table"));
        }
        List<String> out = new ArrayList<>();
        out.add(".01^ADA CODE^" + cpt + "^" + cpt);
        out.add(".07^SUBCATEGORY-2^" + safe(store.get("DENT228", ien, ".07")) + "^"
                + safe(store.get("DENT228", ien, ".07")));
        out.add(".15^TYPE^" + safe(store.get("DENT228", ien, ".15")) + "^"
                + safe(store.get("DENT228", ien, ".15")));
        out.add(".16^VA-DSS GROUP^" + safe(store.get("DENT228", ien, ".16")) + "^"
                + safe(store.get("DENT228", ien, ".16")));
        out.add(".18^RVU^" + safe(store.get("DENT228", ien, ".18")) + "^"
                + safe(store.get("DENT228", ien, ".18")));
        out.add("1.14^VA COST TO PERFORM^" + safe(store.get("DENT228", ien, "1.14")) + "^"
                + safe(store.get("DENT228", ien, "1.14")));
        out.add("1.15^EQUIVALENT PRIVATE COST^" + safe(store.get("DENT228", ien, "1.15")) + "^"
                + safe(store.get("DENT228", ien, "1.15")));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse coverPageInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no patient"));
        }
        List<String> out = new ArrayList<>();
        String elig = store.get("DPT", dfn, "220");
        String eligExp = store.get("DPT", dfn, "220.1");
        out.add(safe(elig) + ";" + safe(eligExp) + "^^0^^^^^^^^^^0");
        out.add("$START^AMC");
        out.add("$START^DEMO");
        out.add("$START^AN");
        out.add("$START^PL");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse adaTable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT228");
        for (String ien : iens) {
            String code = store.get("DENT228", ien, ".01");
            if (code == null || code.isEmpty()) {
                continue;
            }
            String desc = store.get("DENT228", ien, "1");
            String cond = store.get("DENT228", ien, ".06");
            String area = store.get("DENT228", ien, ".07");
            String material = store.get("DENT228", ien, ".08");
            String diagCode = store.get("DENT228", ien, "5");
            String diagDesc = store.get("DENT228", ien, "5.1");
            String flags = store.get("DENT228", ien, ".17");
            String local = store.get("DENT228", ien, ".15");
            out.add(code + "^" + safe(desc) + "^" + safe(cond) + "^" + safe(area) + "^"
                    + safe(material) + "^" + safe(diagCode) + "^" + safe(diagDesc) + "^"
                    + safe(flags) + "^" + ("L".equals(local) ? "-1" : "0") + "^0");
        }
        if (out.isEmpty()) {
            out.add("-1^No data found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse transactions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no patient"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DENT2282");
        for (String ien : iens) {
            String pat = store.get("DENT2282", ien, ".02");
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String type = store.get("DENT2282", ien, ".29");
            if (!"1".equals(type)) {
                continue;
            }
            String code = store.get("DENT2282", ien, ".01");
            String prov = store.get("DENT2282", ien, ".03");
            String date = store.get("DENT2282", ien, ".13");
            String tooth = store.get("DENT2282", ien, ".04");
            String surface = store.get("DENT2282", ien, ".05");
            out.add(ien + "^" + safe(prov) + "^" + safe(code) + "^^^^^" + safe(tooth) + "^"
                    + safe(surface) + "^^^^" + VistaGlobalStore.formatFmDate(date) + "^^^^^^^^^^^^");
        }
        if (out.isEmpty()) {
            out.add("-1^No transaction data found for the patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse activeUserProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No lookup value received"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.searchByNamePrefix("VA200", val, 50);
        for (String ien : iens) {
            String name = store.get("VA200", ien, ".01");
            String sigName = store.get("VA200", ien, "20.2");
            String sigTitle = store.get("VA200", ien, "20.3");
            String title = store.get("VA200", ien, "8");
            String service = store.get("VA200", ien, "29");
            out.add(ien + "^" + safe(name) + "^" + safe(sigName) + "^" + safe(sigTitle)
                    + "^" + safe(name) + "^^" + safe(title) + "^" + safe(service));
        }
        if (out.isEmpty()) {
            out.add("-1^No active users found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse addQlEntry(VistaRpc.RpcRequest req) {
        String cpt = req.arg(0);
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT input value received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ddFieldUpdate(VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data sent to be filed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Data filed");
    }

    private VistaRpc.RpcResponse ddGetAddRecord(VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT code received");
        }
        String cpt = VistaGlobalStore.pieceOf(data, "^", 1);
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT code received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^" + cpt + " not found in file 228");
    }

    private VistaRpc.RpcResponse ddSecurityKey(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse delCannedComment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cien = req.arg(0);
        if (cien == null || cien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record number received");
        }
        if (!store.exists("DENT227", cien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record to delete");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record deleted and remaining records resorted");
    }

    private VistaRpc.RpcResponse deleteHistoryEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String reason = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record number received");
        }
        if (!store.exists("DENT2281", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record number received");
        }
        String deleted = store.get("DENT2281", ien, "1");
        if (deleted != null && !deleted.isEmpty() && !"0".equals(deleted)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Record already deleted on " + VistaGlobalStore.formatFmDate(deleted));
        }
        String msg = "1^Record " + ien + " has been deleted";
        if (reason != null && !reason.isEmpty()) {
            msg = msg + " (" + (reason.length() > 80 ? reason.substring(0, 80) : reason) + ")";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), msg);
    }

    private static String findDent228ByCode(VistaGlobalStore store, String code) {
        List<String> iens = store.orderIens("DENT228");
        for (String ien : iens) {
            String c = store.get("DENT228", ien, ".01");
            if (c != null && c.equals(code)) {
                return ien;
            }
        }
        return null;
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}