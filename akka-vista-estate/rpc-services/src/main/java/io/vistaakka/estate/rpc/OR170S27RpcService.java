package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S27RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORQQPXRM EDUCATION SUMMARY",
                "ORQQPXRM GEC FINISHED?",
                "ORQQPXRM GET WH REPORT TEXT",
                "ORQQPXRM PROGRESS NOTE HEADER",
                "ORQQPXRM REMINDER EVALUATION",
                "ORQQVI NOTEVIT",
                "ORQQVI SWPVIT",
                "ORQQVI VITALS",
                "ORQQVI2 VITALS HELP",
                "ORRHCQ PTINFO",
                "ORRHCQ RNGFM",
                "ORRHCQ SETUP",
                "ORRHCQ SUBDTA",
                "ORRHCQ1 GETSLN",
                "ORRHCQ1 GETSPT",
                "ORRHCR USRRPT",
                "ORRHCU BYREG",
                "ORRHCU COLTYP",
                "ORRHCU DFLDS",
                "ORRHCU ID2EXT",
                "ORTO GETRVW",
                "ORTO UAPOFF",
                "ORVIMM GETCODES",
                "ORWCH LOADSIZ"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORQQPXRM EDUCATION SUMMARY" -> educationSummary(req, store);
            case "ORQQPXRM GEC FINISHED?" -> gecFinished(req, store);
            case "ORQQPXRM GET WH REPORT TEXT" -> whReportText(req, store);
            case "ORQQPXRM PROGRESS NOTE HEADER" -> progressNoteHeader(req, store);
            case "ORQQPXRM REMINDER EVALUATION" -> reminderEvaluation(req, store);
            case "ORQQVI NOTEVIT" -> noteVit(req, store);
            case "ORQQVI SWPVIT" -> swapVit(req, store);
            case "ORQQVI VITALS" -> vitals(req, store);
            case "ORQQVI2 VITALS HELP" -> vitalsHelp(req, store);
            case "ORRHCQ PTINFO" -> ptInfo(req, store);
            case "ORRHCQ RNGFM" -> rngFm(req, store);
            case "ORRHCQ SETUP" -> setup(req, store);
            case "ORRHCQ SUBDTA" -> subDta(req, store);
            case "ORRHCQ1 GETSLN" -> getSln(req, store);
            case "ORRHCQ1 GETSPT" -> getSpt(req, store);
            case "ORRHCR USRRPT" -> usrRpt(req, store);
            case "ORRHCU BYREG" -> byReg(req, store);
            case "ORRHCU COLTYP" -> colTyp(req, store);
            case "ORRHCU DFLDS" -> dFlds(req, store);
            case "ORRHCU ID2EXT" -> id2Ext(req, store);
            case "ORTO GETRVW" -> getRvw(req, store);
            case "ORTO UAPOFF" -> uapOff(req, store);
            case "ORVIMM GETCODES" -> getCodes(req, store);
            case "ORWCH LOADSIZ" -> loadSiz(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse educationSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reminderId = req.arg(0);
        if (reminderId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String edu = store.get("GMR1208", reminderId, "EDU");
        if (edu != null && !edu.isEmpty()) {
            out.add(reminderId + "^" + edu);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse gecFinished(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String fin = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String flag = store.get("GMR1205", dfn, "GEC");
        if (flag == null || flag.isEmpty()) {
            flag = fin;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), flag);
    }

    private VistaRpc.RpcResponse whReportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String text = store.get("GMR1208", ien, "WH");
        if (text != null && !text.isEmpty()) {
            out.add(text);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse progressNoteHeader(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String hdr = store.get("GMR1208", loc, "HDR");
        return VistaRpc.RpcResponse.single(req.rpcName(), hdr == null ? "" : hdr);
    }

    private VistaRpc.RpcResponse reminderEvaluation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String eval = store.get("GMR1208", patient, "EVAL");
        if (eval != null && !eval.isEmpty()) {
            out.add(patient + "^" + eval);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse noteVit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String noteIen = req.arg(1);
        if (dfn.isEmpty() || noteIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String vstr = store.get("TIU8925", noteIen, "VSTR");
        if (vstr == null || vstr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String datePart = VistaGlobalStore.pieceOf(vstr, ";", 2);
        if (datePart.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return fastVitals(req, store, dfn, datePart, "", req.arg(2));
    }

    private VistaRpc.RpcResponse swapVit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String f1 = req.arg(1);
        String f2 = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return fastVitals(req, store, dfn, f1, f2, req.arg(3));
    }

    private VistaRpc.RpcResponse vitals(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String f1 = req.arg(1);
        String f2 = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return fastVitals(req, store, dfn, f1, f2, "");
    }

    private VistaRpc.RpcResponse fastVitals(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                            String dfn, String f1, String f2, String param1) {
        String dt1;
        if (!f1.isEmpty() && isPositive(f1)) {
            if (f2.isEmpty() && f1.contains(".")) {
                String p1 = VistaGlobalStore.pieceOf(f1, ".", 1);
                String p2 = VistaGlobalStore.pieceOf(f1, ".", 2);
                if (p2.length() > 4) {
                    p2 = p2.substring(0, 4);
                }
                dt1 = p1 + "." + p2;
            } else {
                dt1 = f1;
            }
        } else {
            dt1 = "1";
        }
        String dt2;
        if (!f2.isEmpty() && isPositive(f2)) {
            dt2 = f2;
        } else if (isGreaterThanOne(dt1)) {
            dt2 = dt1;
        } else {
            dt2 = "9999998";
        }
        List<String> out = new ArrayList<>();
        String[] types = {"TEMPERATURE", "PULSE", "RESPIRATION", "BLOOD PRESSURE", "HEIGHT",
                "WEIGHT", "PAIN", "PULSE OXIMETRY", "CENTRAL VENOUS PRESSURE",
                "CIRCUMFERENCE/GIRTH", "BODY MASS INDEX"};
        for (String type : types) {
            collectVital(store, dfn, type, dt1, dt2, out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private void collectVital(VistaGlobalStore store, String dfn, String type,
                              String dt1, String dt2, List<String> out) {
        String node = store.get("GMR1208", dfn, type);
        if (node == null || node.isEmpty()) {
            return;
        }
        String ien = VistaGlobalStore.pieceOf(node, "^", 1);
        String rate = VistaGlobalStore.pieceOf(node, "^", 2);
        String dt = VistaGlobalStore.pieceOf(node, "^", 3);
        if (dt.isEmpty()) {
            return;
        }
        if (compareFm(dt, dt1) >= 0 && compareFm(dt, dt2) <= 0) {
            out.add(ien + "^" + type + "^" + rate + "^" + dt);
        }
    }

    private VistaRpc.RpcResponse vitalsHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String help = store.get("GMR1208", type, "HELP");
        if (help != null && !help.isEmpty()) {
            out.add(help);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ptInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String kind = VistaGlobalStore.pieceOf(id, ":", 1);
        String ien = VistaGlobalStore.pieceOf(id, ":", 2);
        String dfn = "";
        if ("ORD".equals(kind) || "CST".equals(kind)) {
            String zero = store.get("OR100", ien, "0");
            dfn = VistaGlobalStore.pieceOf(zero, "^", 2);
        } else if ("DOC".equals(kind)) {
            String zero = store.get("TIU8925", ien, "0");
            dfn = VistaGlobalStore.pieceOf(zero, "^", 2);
        }
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("DPT", dfn, "0");
        String x1 = store.get("DPT", dfn, ".1");
        String x101 = store.get("DPT", dfn, ".101");
        String name = VistaGlobalStore.pieceOf(x0, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(x0, "^", 9);
        String val = name + "^" + ssn + "^" + (x1 == null ? "" : x1) + " " + (x101 == null ? "" : x101);
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse rngFm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rng = req.arg(0);
        if (rng.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rngToFm(rng));
    }

    private VistaRpc.RpcResponse setup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qry = req.arg(0);
        if (qry == null || qry.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        int count = 0;
        String[] parts = qry.split("\\^");
        for (String part : parts) {
            if (!part.isEmpty()) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Integer.toString(count));
    }

    private VistaRpc.RpcResponse subDta(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String first = req.arg(0);
        String last = req.arg(1);
        if (first.isEmpty() || last.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        int f = parseIntSafe(first, 0);
        int l = parseIntSafe(last, 0);
        for (int seq = f; seq <= l; seq++) {
            String id = store.get("OR100", Integer.toString(seq), "SEQ");
            if (id == null || id.isEmpty()) {
                continue;
            }
            out.add("RowItemID=" + id);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSln(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String code = store.get("OR100", dfn, "S");
        if (code != null && !code.isEmpty()) {
            String msg = store.get("OR100", dfn, "SMSG");
            if (msg != null && !msg.isEmpty()) {
                out.add(msg);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        String len = req.arg(1);
        int length = parseIntSafe(len, 0);
        if (length < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("OR100");
        int count = 0;
        for (String ien : iens) {
            if (count >= length) {
                break;
            }
            String entry = store.get("OR100", ien, "SB");
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            if (!start.isEmpty() && entry.compareTo(start) <= 0) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(entry, "!", 2);
            String name = VistaGlobalStore.pieceOf(entry, "!", 1);
            String level = store.get("OR100", ien, "S");
            out.add(dfn + "^" + name + "^" + (level == null ? "" : level));
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse usrRpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dtx = req.arg(0);
        if (dtx.isEmpty() || !dtx.startsWith("RPTU")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rnm = dtx.toUpperCase();
        List<String> matches = store.searchByNamePrefix("ORD10143", rnm, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
    }

    private VistaRpc.RpcResponse byReg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nam = req.arg(0);
        String mod = req.arg(1);
        if (nam.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("OR10098");
        for (String ien : iens) {
            String patId = store.get("OR10098", ien, "PAT");
            if (patId == null || patId.isEmpty()) {
                continue;
            }
            String zero = store.get("DPT", patId, "0");
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            out.add(patId + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse colTyp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String src = req.arg(0);
        if (src.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String[] cols = src.split("\\^");
        for (String col : cols) {
            if (col.isEmpty()) {
                continue;
            }
            List<String> matches = store.searchByNamePrefix("ORD10143", col, 1);
            if (matches.isEmpty()) {
                out.add(col + "^0");
            } else {
                String zero = store.get("ORD10143", matches.get(0), "0");
                String sortType = VistaGlobalStore.pieceOf(zero, "^", 4);
                out.add(col + "^" + sortType);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dFlds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String translated = translateDfld(typ);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String x0 = store.get("ORD10143", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String firstChar = x0.substring(0, 1);
            if (!translated.contains(firstChar)) {
                continue;
            }
            out.add("DisplayName=" + VistaGlobalStore.pieceOf(x0, "^", 2));
            out.add("InternalName=" + VistaGlobalStore.pieceOf(x0, "^", 1));
            out.add("HeaderName=" + VistaGlobalStore.pieceOf(x0, "^", 3));
            out.add("SortType=" + VistaGlobalStore.pieceOf(x0, "^", 4));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse id2Ext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fn = req.arg(0);
        String idLst = req.arg(1);
        if (fn.isEmpty() || idLst.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String[] ids = idLst.split("\\^");
        for (String id : ids) {
            if (id.isEmpty()) {
                continue;
            }
            if (!isPositive(id)) {
                out.add(id);
                continue;
            }
            String zero = store.get("ORD10143", id, "0");
            String ext = VistaGlobalStore.pieceOf(zero, "^", 1);
            out.add(id + "^" + ext);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getRvw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orIen = req.arg(0);
        if (orIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("OR100", orIen, ".61");
        String code = VistaGlobalStore.pieceOf(node, "^", 1);
        String result = switch (code) {
            case "0" -> " ";
            case "1" -> "yes";
            case "C" -> "cont";
            case "D" -> "dc";
            case "G" -> "chg";
            case "N" -> "new";
            case "R" -> "renew";
            default -> "";
        };
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse uapOff(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "OR UNIFIED ACTION PROFILE OFF", "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    private VistaRpc.RpcResponse getCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String visit = req.arg(0);
        String itemList = req.arg(1);
        if (visit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String codes = store.get("OR100", visit, "IMM");
        if (codes != null && !codes.isEmpty()) {
            String[] items = itemList.isEmpty() ? new String[]{codes} : itemList.split("\\^");
            for (String item : items) {
                if (!item.isEmpty()) {
                    out.add(item + "^" + codes);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse loadSiz(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nam = req.arg(0);
        if (nam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = store.get("XTV898951", nam, "ORWCH BOUNDS");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    private static String rngToFm(String rng) {
        if (rng.isEmpty()) {
            return "";
        }
        String[] parts = rng.split("\\^");
        if (parts.length >= 2) {
            return parts[0] + "^" + parts[1];
        }
        return rng;
    }

    private static String translateDfld(String typ) {
        String t = typ.toUpperCase();
        if ("CONSULTS".equals(t) || "ORDERS".equals(t)) {
            return "CO";
        }
        return t;
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(s) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static boolean isGreaterThanOne(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(s) > 1;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static int compareFm(String a, String b) {
        try {
            double da = Double.parseDouble(a);
            double db = Double.parseDouble(b);
            return Double.compare(da, db);
        } catch (NumberFormatException e) {
            return a.compareTo(b);
        }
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
}