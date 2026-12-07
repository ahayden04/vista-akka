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

public final class YT2S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "YT";
    }

    @Override
    public int packageIen() {
        return 2;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "YTQ FIRST WP",
                "YTQ GAF HX",
                "YTQ GENERIC LISTER",
                "YTQ GET ADMINISTRATIONS",
                "YTQ GET REPORT",
                "YTQ GET RESULTS",
                "YTQ GETANS",
                "YTQ KEYS",
                "YTQ PATIENT INFO",
                "YTQ RULES",
                "YTQ SCALEGROUP",
                "YTQ SCORE ADMIN",
                "YTQ TEST ORDER",
                "YTQ TSLIST1",
                "YTQ VERSRV",
                "YTQ WP ALL",
                "YTQRRPC SELECT",
                "YTQ IMPORT",
                "YTQ PATIENT LOOKUP",
                "YTRP INSTRUMENT REPORT",
                "YTAPI LIST INCOMPLETES",
                "YTAPI QUEST",
                "YTAPI SCOREIT",
                "YTAPI SHOWALL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "YTQ FIRST WP" -> firstWp(req, store);
            case "YTQ GAF HX" -> gafHx(req, store);
            case "YTQ GENERIC LISTER" -> genericLister(req, store);
            case "YTQ GET ADMINISTRATIONS" -> getAdmins(req, store);
            case "YTQ GET REPORT" -> getReport(req, store);
            case "YTQ GET RESULTS" -> getResults(req, store);
            case "YTQ GETANS" -> getAns(req, store);
            case "YTQ KEYS" -> keys(req, store);
            case "YTQ PATIENT INFO" -> patientInfo(req, store);
            case "YTQ RULES" -> rules(req, store);
            case "YTQ SCALEGROUP" -> scaleGroup(req, store);
            case "YTQ SCORE ADMIN" -> scoreAdmin(req, store);
            case "YTQ TEST ORDER" -> testOrder(req, store);
            case "YTQ TSLIST1" -> tsList1(req, store);
            case "YTQ VERSRV" -> verSrv(req, store);
            case "YTQ WP ALL" -> fullWp(req, store);
            case "YTQRRPC SELECT" -> select(req, store);
            case "YTQ IMPORT" -> importRpc(req, store);
            case "YTQ PATIENT LOOKUP" -> findP(req, store);
            case "YTRP INSTRUMENT REPORT" -> instrumentReport(req, store);
            case "YTAPI LIST INCOMPLETES" -> listInc(req, store);
            case "YTAPI QUEST" -> quest(req, store);
            case "YTAPI SCOREIT" -> scoreIt(req, store);
            case "YTAPI SHOWALL" -> showAll(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private static boolean isNumeric(String s) {
        return s != null && !s.isEmpty() && s.chars().allMatch(Character::isDigit);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // VFILE^DILFD - returns file number if valid file, else 0
    private static int vfile(VistaGlobalStore store, String filen) {
        if (!isNumeric(filen)) {
            return 0;
        }
        int f = Integer.parseInt(filen);
        if (f <= 0) {
            return 0;
        }
        // File exists if ^YTT(filen,0) exists OR any ^YTT(filen,...) exists
        if (store.exists("YTT", String.valueOf(f))) {
            return f;
        }
        return 0;
    }

    // VFIELD^DILFD - returns field number if valid field, else 0
    private static int vfield(VistaGlobalStore store, String filen, String field) {
        if (!isNumeric(filen) || !isNumeric(field)) {
            return 0;
        }
        int f = Integer.parseInt(filen);
        int fld = Integer.parseInt(field);
        if (f <= 0 || fld <= 0) {
            return 0;
        }
        // Field exists if any ^YTT(filen,ien,field,...) exists
        for (String ien : store.orderIens("YTT")) {
            if (store.get("YTT", ien, field) != null) {
                return fld;
            }
            if (store.get("YTT", ien, field + ",0") != null) {
                return fld;
            }
            if (store.get("YTT", ien, field + ",1,0") != null) {
                return fld;
            }
        }
        return 0;
    }

    private VistaRpc.RpcResponse firstWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filen = req.arg(0);
        String field = req.arg(1);
        if (vfile(store, filen) < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD FILE N"));
        }
        if (vfield(store, filen, field) < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD field"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String ien : store.orderIens("YTT")) {
            String line = store.get("YTT", ien, field + ",1,0");
            if (line != null && !line.isEmpty()) {
                out.add(ien + "^" + line);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse gafHx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (!isNumeric(dfn) || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "No dfn"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String gaf = store.get("YTT", dfn, "GAF");
        if (gaf != null && !gaf.isEmpty()) {
            out.add(gaf);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse genericLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filen = req.arg(0);
        String field = req.arg(1);
        if (!isNumeric(filen) || "0".equals(filen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("[ERROR]", "The input parameter that identifies the file is missing or invalid."));
        }
        if (!isNumeric(field) || "0".equals(field)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD FIELD N"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        List<String> iens = store.orderIens("YTT");
        out.add(String.valueOf(iens.size()));
        for (String ien : iens) {
            String val = store.get("YTT", ien, field);
            out.add(ien + "^" + (val == null ? "" : val));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAdmins(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (!isNumeric(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad DFN"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no pt"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        int count = 0;
        for (String ien : store.orderIens("YTT")) {
            String g = store.get("YTT", ien, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String inst = VistaGlobalStore.pieceOf(g, "^", 2);
            String dg = VistaGlobalStore.pieceOf(g, "^", 4);
            String ds = VistaGlobalStore.pieceOf(g, "^", 5);
            out.add(ien + "=" + inst + "^" + dg + "^" + ds);
            count++;
        }
        if (out.size() > 1) {
            out.set(1, count + " administrations");
        } else {
            out.add(count + " administrations");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        List<String> out = new ArrayList<>();
        String iens = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                iens = ien;
            }
        }
        if (iens == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        out.add("[DATA]^" + iens);
        for (String line : store.orderIens("YTT")) {
            String txt = store.get("YTT", iens, "1," + line + ",0");
            if (txt != null && !txt.isEmpty()) {
                out.add(txt);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getResults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (!isNumeric(ad)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "Bad ADMIN # in LDSCORES"));
        }
        String inst = store.piece("YTT", ad, "0", 2);
        if (!isNumeric(inst)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "No Instrument in 601.84"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String scale : store.orderIens("YTT")) {
            String g = store.get("YTT", scale, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String sc = VistaGlobalStore.pieceOf(g, "^", 3);
            String raw = VistaGlobalStore.pieceOf(g, "^", 4);
            String extra = VistaGlobalStore.pieceOf(g, "^", 5);
            out.add(sc + "=" + raw + (extra.isEmpty() ? "" : "^" + extra));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        String qn = req.arg(1);
        if (!isNumeric(ad)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad ad num"));
        }
        if (!isNumeric(qn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad quest num"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String g : store.orderIens("YTT")) {
            String node = store.get("YTT", g, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String q = VistaGlobalStore.pieceOf(node, "^", 4);
            if (qn.equals(q)) {
                out.add(q);
                for (String g1 : store.orderIens("YTT")) {
                    String line = store.get("YTT", g, "1," + g1 + ",0");
                    if (line != null && !line.isEmpty()) {
                        out.add(line);
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse keys(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            code = "0";
        }
        String coden = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                coden = ien;
            }
        }
        if (coden == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no ins"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String scale : store.orderIens("YTT")) {
            String g = store.get("YTT", scale, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String scName = VistaGlobalStore.pieceOf(g, "^", 1);
            out.add("SCALE=" + scName + "^" + scale + "^");
            for (String key : store.orderIens("YTT")) {
                String kg = store.get("YTT", key, "0");
                if (kg == null || kg.isEmpty()) {
                    continue;
                }
                String qn = VistaGlobalStore.pieceOf(kg, "^", 3);
                String targ = VistaGlobalStore.pieceOf(kg, "^", 4);
                String val = VistaGlobalStore.pieceOf(kg, "^", 5);
                out.add("KEY=" + qn + "^" + targ + "^" + val + "^" + key);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (!isNumeric(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad dfn"));
        }
        String name = store.get("DPT", dfn, "0");
        String ssn = store.get("DPT", dfn, "SSN");
        String dob = store.get("DPT", dfn, "DOB");
        String sex = store.get("DPT", dfn, "SEX");
        String dod = store.get("DPT", dfn, "DOD");
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add((name == null ? "" : name) + "^name");
        out.add((ssn == null ? "" : ssn) + "^ssn");
        out.add((dob == null ? "" : dob) + "^dob");
        out.add("^age");
        out.add((sex == null ? "" : sex) + "^sex");
        out.add((dod == null ? "0" : dod) + "^^date of death");
        out.add("^service connected");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rules(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO code"));
        }
        String testn = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                testn = ien;
            }
        }
        if (testn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        boolean any = false;
        for (String n : store.orderIens("YTT")) {
            String g = store.get("YTT", n, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String rid = VistaGlobalStore.pieceOf(g, "^", 4);
            String rg = store.get("YTT", rid, "0");
            if (rg == null || rg.isEmpty()) {
                continue;
            }
            any = true;
            String qid = VistaGlobalStore.pieceOf(rg, "^", 2);
            String bool = VistaGlobalStore.pieceOf(rg, "^", 6);
            out.add(VistaGlobalStore.pieceOf(rg, "^", 1) + "=" + qid + "^"
                    + VistaGlobalStore.pieceOf(rg, "^", 4) + "^"
                    + VistaGlobalStore.pieceOf(rg, "^", 5) + "^"
                    + VistaGlobalStore.pieceOf(rg, "^", 3) + "^"
                    + bool + "^" + VistaGlobalStore.pieceOf(rg, "^", 7));
        }
        if (!any) {
            out.add("No Rules");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scaleGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            code = "0";
        }
        String coden = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                coden = ien;
            }
        }
        if (coden == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no ins"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String seq : store.orderIens("YTT")) {
            String g = store.get("YTT", seq, "0");
            if (g != null && !g.isEmpty()) {
                out.add(g);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scoreAdmin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (!isNumeric(ad)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad ad num in GETSCORE"));
        }
        String code = store.piece("YTT", ad, "0", 2);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no ins"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String scale : store.orderIens("YTT")) {
            String g = store.get("YTT", scale, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String sc = VistaGlobalStore.pieceOf(g, "^", 3);
            String raw = VistaGlobalStore.pieceOf(g, "^", 4);
            String extra = VistaGlobalStore.pieceOf(g, "^", 5);
            out.add(sc + "=" + raw + (extra.isEmpty() ? "" : "^" + extra));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse testOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ord = req.arg(1);
        String test1 = req.arg(2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO DFN"));
        }
        if (ord == null || ord.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO ORD"));
        }
        if (test1 == null || test1.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no tests"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "OK"));
    }

    private VistaRpc.RpcResponse tsList1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO code"));
        }
        String testn = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                testn = ien;
            }
        }
        if (testn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("IEN=" + testn);
        String[] fields = {".01", "2", "3", "4", "5", "7", "8", "9", "10", "11", "12", "13",
                "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26",
                "27", "28", "29", "30"};
        for (String f : fields) {
            String v = store.get("YTT", testn, f);
            out.add(f + "=" + (v == null ? "" : v));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse verSrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ysb = req.arg(0);
        if (ysb == null || ysb.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no opt"));
        }
        String val = store.get("XTV898951", ysb, "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no version found"));
        }
        String ver = VistaGlobalStore.pieceOf(val, "version ", 2);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add(VistaGlobalStore.pieceOf(ver, "~", 1));
        out.add(VistaGlobalStore.pieceOf(ver, "~", 2));
        out.add(VistaGlobalStore.pieceOf(ver, "~", 3));
        out.add(store.get("XTV898951", "ALL", "YS MHA_AUX DLL LOCATION"));
        out.add(store.get("XTV898951", "ALL", "YS MHA SECURE DESKTOP DISABLE"));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fullWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filen = req.arg(0);
        String field = req.arg(1);
        if (vfile(store, filen) < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD FILE N"));
        }
        if (vfield(store, filen, field) < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD field"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String ien : store.orderIens("YTT")) {
            for (String n1 : store.orderIens("YTT")) {
                String line = store.get("YTT", ien, field + "," + n1 + ",0");
                if (line != null && !line.isEmpty()) {
                    out.add(ien + "^" + line);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse select(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cmd = req.arg(0);
        if (cmd == null || cmd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Error: command not found"));
        }
        Map<String, String> params = new LinkedHashMap<>();
        for (int i = 1; i < 20; i++) {
            String p = req.arg(i);
            if (p == null || p.isEmpty()) {
                break;
            }
            params.put(VistaGlobalStore.pieceOf(p, "=", 1), VistaGlobalStore.pieceOf(p, "=", 2));
        }
        List<String> out = new ArrayList<>();
        switch (cmd) {
            case "getCurrentUser" -> {
                out.add(req.duz() + "^" + store.get("VA200", req.duz(), "0"));
            }
            case "getPatientInfo" -> {
                String pid = params.getOrDefault("patientId", "");
                out.add(store.get("DPT", pid, "0") + "^" + pid);
            }
            case "subsetOfPersons", "subsetOfLocations" -> {
                for (String ien : store.orderIens("DPT")) {
                    out.add(ien + "^" + store.get("DPT", ien, "0"));
                }
            }
            case "deleteAssignment" -> out.add("ok");
            default -> out.add("Error: command not found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse importRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        if (msg == null || msg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no msg #"));
        }
        if (!isNumeric(msg)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad msg #"));
        }
        // GET1^DIQ(3.9,msg,3) - check if message exists in file 3.9
        String body = store.get("XTV898951", msg, "3");
        if (body == null || body.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no load"));
        }
        // Success path: RAWLOAD + POINT, no output lines
        return VistaRpc.RpcResponse.empty(req.rpcName());
    }

    private VistaRpc.RpcResponse findP(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        String number = req.arg(1);
        int limit = isNumeric(number) ? Integer.parseInt(number) : 100;
        List<String> out = new ArrayList<>();
        List<String> matches = (value == null || value.isEmpty())
                ? store.orderIens("DPT")
                : store.searchByNamePrefix("DPT", value, limit);
        out.add("[DATA]^" + matches.size());
        for (String dfn : matches) {
            String node = store.get("DPT", dfn, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String dob = store.get("DPT", dfn, "DOB");
            String ssn = store.get("DPT", dfn, "SSN");
            String sex = store.get("DPT", dfn, "SEX");
            String dssn = (ssn != null && ssn.length() >= 6)
                    ? "xxx-xx-" + ssn.substring(Math.max(0, ssn.length() - 4))
                    : "";
            out.add(dfn + "^" + name + "^" + (dob == null ? "" : dob) + "^" + dssn + "^"
                    + (sex == null ? "" : sex));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse instrumentReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String xt = req.arg(1);
        if (!isNumeric(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad dfn"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String name = store.get("DPT", dfn, "0");
        out.add("Patient: " + (name == null ? "" : name));
        String test = store.get("YTT", xt, "0");
        if (test != null && !test.isEmpty()) {
            out.add("Instrument: " + VistaGlobalStore.pieceOf(test, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listInc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no pt dfn"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String n1 : store.orderIens("YTD")) {
            String g = store.get("YTD", dfn, "1," + n1 + ",0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(g, "^", 1);
            String test = store.get("YTT", code, "0");
            if (test == null || !"T".equals(VistaGlobalStore.pieceOf(test, "^", 9))) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(test, "^", 1);
            String date = VistaGlobalStore.pieceOf(g, "^", 2);
            out.add(name + "^" + date + "^restartable");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse quest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String item = req.arg(1);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        String set = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                set = ien;
            }
        }
        if (set == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String p = store.get("YTT", set, "P");
        out.add(code + "^" + (p == null ? "" : p) + "^"
                + (isNumeric(item) && !"0".equals(item) ? "item: " + item : "all Items"));
        for (String q : store.orderIens("YTT")) {
            String qn = store.get("YTT", set, "Q," + q + ",0");
            if (qn != null && !qn.isEmpty()) {
                out.add(q + "^" + qn);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scoreIt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        String set = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                set = ien;
            }
        }
        if (set == null && !"ASI".equals(code)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add(code + "^" + set);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse showAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        String set = null;
        for (String ien : store.orderIens("YTT")) {
            String name = store.get("YTT", ien, "B");
            if (code.equals(name)) {
                set = ien;
            }
        }
        if (set == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String p = store.get("YTT", set, "P");
        out.add(code + "^" + (p == null ? "" : p));
        for (String q : store.orderIens("YTT")) {
            String qn = store.get("YTT", set, "Q," + q + ",0");
            if (qn != null && !qn.isEmpty()) {
                out.add(q + "^" + qn);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}