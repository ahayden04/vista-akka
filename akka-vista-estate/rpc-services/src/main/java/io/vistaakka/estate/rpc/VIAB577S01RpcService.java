package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VIAB577S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VIAB";
    }

    @Override
    public int packageIen() {
        return 577;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VIAB ACTPROB",
                "VIAB ALLSAMP",
                "VIAB ALLSPEC",
                "VIAB DEATEXT",
                "VIAB DFLTSPLY",
                "VIAB DOWSCH",
                "VIAB FUTURE LAB COLLECTS",
                "VIAB GET LAB TIMES",
                "VIAB GET USER DIVISIONS",
                "VIAB IC VALID",
                "VIAB IMMED COLLECT",
                "VIAB IMOLOC",
                "VIAB INPLOC",
                "VIAB MAXDAYS",
                "VIAB MEDHIST",
                "VIAB NOTEVSTR",
                "VIAB PATCH",
                "VIAB PROVDX",
                "VIAB SCDIS",
                "VIAB SCHALL",
                "VIAB SCSEL",
                "VIAB SITENAME",
                "VIAB TIU SECVST",
                "VIAB VISIT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VIAB ACTPROB" -> actprob(req, store);
            case "VIAB ALLSAMP" -> allsamp(req, store);
            case "VIAB ALLSPEC" -> allspec(req, store);
            case "VIAB DEATEXT" -> deatext(req, store);
            case "VIAB DFLTSPLY" -> dfltsply(req, store);
            case "VIAB DOWSCH" -> dowsch(req, store);
            case "VIAB FUTURE LAB COLLECTS" -> lcfutr(req, store);
            case "VIAB GET LAB TIMES" -> getlabtm(req, store);
            case "VIAB GET USER DIVISIONS" -> userdiv(req, store);
            case "VIAB IC VALID" -> icvalid(req, store);
            case "VIAB IMMED COLLECT" -> immcoll(req, store);
            case "VIAB IMOLOC" -> imoloc(req, store);
            case "VIAB INPLOC" -> inploc(req, store);
            case "VIAB MAXDAYS" -> maxdays(req, store);
            case "VIAB MEDHIST" -> medhist(req, store);
            case "VIAB NOTEVSTR" -> notevstr(req, store);
            case "VIAB PATCH" -> patch(req, store);
            case "VIAB PROVDX" -> provdx(req, store);
            case "VIAB SCDIS" -> scdis(req, store);
            case "VIAB SCHALL" -> schall(req, store);
            case "VIAB SCSEL" -> scsel(req, store);
            case "VIAB SITENAME" -> sname(req, store);
            case "VIAB TIU SECVST" -> secvst(req, store);
            case "VIAB VISIT" -> visit(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse actprob(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String viaDate = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        Map<String, String> seen = new LinkedHashMap<>();
        for (String ien : store.orderIens("GMPL")) {
            String node = store.get("GMPL", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String prob = VistaGlobalStore.pieceOf(node, "^", 2) + "^" + VistaGlobalStore.pieceOf(node, "^", 3);
            if (prob.length() > 255) {
                int idx = prob.indexOf('^');
                if (idx >= 0) {
                    prob = prob.substring(0, 245) + prob.substring(idx);
                } else {
                    prob = prob.substring(0, 245);
                }
            }
            if (prob.startsWith("$")) {
                prob = prob.substring(1);
            }
            if (!seen.containsKey(prob)) {
                seen.put(prob, "");
                lines.add(ien + "^" + prob);
            }
        }
        lines.add(0, String.valueOf(seen.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse allsamp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("~CollSamp");
        for (String ien : store.orderIens("LAB62")) {
            String node = store.get("LAB62", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String specPtr = VistaGlobalStore.pieceOf(node, "^", 2);
            String tubeTop = VistaGlobalStore.pieceOf(node, "^", 3);
            String labCollect = VistaGlobalStore.pieceOf(node, "^", 7);
            String specName = "";
            if (!specPtr.isEmpty()) {
                specName = store.piece("LAB61", specPtr, "0", 1);
            }
            lines.add("i^" + ien + "^" + name + "^" + specPtr + "^" + tubeTop + "^^^" + labCollect + "^^" + specName);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse allspec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int limit = 44;
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("LAB61");
        int count = 0;
        for (String ien : iens) {
            if (count >= limit) {
                break;
            }
            String node = store.get("LAB61", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!from.isEmpty() && name.compareTo(from) < 0) {
                continue;
            }
            String snomed = VistaGlobalStore.pieceOf(node, "^", 2);
            count++;
            lines.add(ien + "^" + name + "  (" + snomed + ")");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse deatext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String text = store.get("XTV898951", "1", "0");
        if (text != null && !text.isEmpty()) {
            String[] parts = text.split("\\^", -1);
            for (String p : parts) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dfltsply(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String upd = req.arg(0);
        String sch = req.arg(1);
        String pat = req.arg(2);
        String drg = req.arg(3);
        String oi = req.arg(4);
        int doses = upd.isEmpty() ? 0 : upd.split("\\^", -1).length;
        int scheds = sch.isEmpty() ? 0 : sch.split("\\^", -1).length;
        int n = Math.max(doses, scheds);
        if (n <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int days = 0;
        if (!drg.isEmpty() || !oi.isEmpty()) {
            days = 30;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(days));
    }

    private VistaRpc.RpcResponse dowsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String locIen = req.arg(1);
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("PS51")) {
            String node = store.get("PS51", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(node, "^", 4);
            if (!"C".equals(type)) {
                continue;
            }
            String freq = store.piece("PS51", ien, "2", 2);
            int f = parseIntSafe(freq);
            if (f == 0 || f > 1440) {
                continue;
            }
            lines.add(VistaGlobalStore.pieceOf(node, "^", 2) + "^" + VistaGlobalStore.pieceOf(node, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + VistaGlobalStore.pieceOf(node, "^", 5));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lcfutr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String div = req.arg(1);
        String val = store.get("XTV898951", "LR LAB COLLECT FUTURE", "1");
        int days = parseIntSafe(val);
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(days));
    }

    private VistaRpc.RpcResponse getlabtm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String viaDate = req.arg(0);
        String loc = req.arg(1);
        if (viaDate.isEmpty() || loc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        String times = store.get("XTV898951", "LR PHLEBOTOMY COLLECTION", "1");
        if (times == null || times.isEmpty()) {
            lines.add("-1^No lab collect times defined for this division");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = times.split("\\^", -1);
        for (String p : parts) {
            if (!p.isEmpty()) {
                lines.add(VistaGlobalStore.pieceOf(p, "^", 2));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^All of today's collection times have passed.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse userdiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String divs = store.get("XTV898951", duz, "DIV");
        if (divs == null || divs.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = divs.split("\\^", -1);
        for (String d : parts) {
            if (d.isEmpty()) {
                continue;
            }
            String num = store.piece("DIC4", d, "0", 99);
            String name = store.piece("DIC4", d, "0", 1);
            lines.add(d + "^" + num + "^" + name + "^0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icvalid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String time = req.arg(0);
        if (time.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Date/time");
        }
        String datePart = VistaGlobalStore.pieceOf(time, ".", 1);
        String timePart = VistaGlobalStore.pieceOf(time, ".", 2);
        if (timePart.length() > 4) {
            timePart = timePart.substring(0, 4);
        }
        String normalized = datePart + "." + timePart;
        String valid = store.get("XTV898951", "LR IMMEDIATE COLLECT", normalized);
        return VistaRpc.RpcResponse.single(req.rpcName(), (valid != null && !valid.isEmpty()) ? "1" : "0");
    }

    private VistaRpc.RpcResponse immcoll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String text = store.get("XTV898951", "LR IMMEDIATE COLLECT", "0");
        if (text != null && !text.isEmpty()) {
            for (String p : text.split("\\^", -1)) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse imoloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String dfn = req.arg(1);
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String type = store.piece("SC", loc, "0", 2);
        if ("C".equals(type)) {
            String ae = store.get("SC", loc, "AE");
            if (ae != null && !ae.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
    }

    private VistaRpc.RpcResponse inploc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int limit = 44;
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (lines.size() >= limit) {
                break;
            }
            String name = store.piece("SC", ien, "0", 1);
            if (!from.isEmpty() && name.compareTo(from) < 0) {
                continue;
            }
            String type = store.piece("SC", ien, "0", 3);
            if (!"W".equals(type)) {
                continue;
            }
            lines.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse maxdays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String sched = req.arg(1);
        String tmp1 = store.get("XTV898951", "LR MAX DAYS CONTINUOUS", "1");
        int maxDays = parseIntSafe(tmp1);
        if (maxDays == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        int schedDays = 0;
        if (parseIntSafe(sched) > 0) {
            schedDays = parseIntSafe(store.piece("PS51", sched, "2", 5));
        }
        int result;
        if (schedDays == 0) {
            result = maxDays;
        } else if (maxDays > schedDays) {
            result = schedDays;
        } else if (schedDays > maxDays) {
            result = maxDays;
        } else {
            result = maxDays;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse medhist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String viaIfn = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || viaIfn.isEmpty()) {
            lines.add("No Medication Administration History found for the IV order.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String pharmId = store.piece("OR100", viaIfn, "0", 4);
        if (pharmId.contains("P") || pharmId.isEmpty()) {
            lines.add("This report is only available using BCMA version 2.0.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String hist = store.get("PSRX", pharmId, "HIST");
        if (hist == null || hist.isEmpty()) {
            lines.add("No Medication Administration History found for the IV order.");
        } else {
            for (String p : hist.split("\\^", -1)) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse notevstr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("TIU8925", ien, "0");
        String x12 = store.get("TIU8925", ien, "12");
        String visit = VistaGlobalStore.pieceOf(x12, "^", 7);
        if (parseIntSafe(visit) > 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), visit);
        }
        String result = VistaGlobalStore.pieceOf(x12, "^", 11) + ";"
                + VistaGlobalStore.pieceOf(x0, "^", 7) + ";"
                + VistaGlobalStore.pieceOf(x0, "^", 13);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse patch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String str = req.arg(0);
        if (str.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String installed = store.get("XTV898951", "PATCH", str);
        return VistaRpc.RpcResponse.single(req.rpcName(), (installed != null && !installed.isEmpty()) ? "1" : "0");
    }

    private VistaRpc.RpcResponse provdx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("GMRC", ien, "PROVDX");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "0" : val);
    }

    private VistaRpc.RpcResponse scdis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            lines.add("Service Connected: NO");
            lines.add("NOT A VETERAN.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String scPct = store.piece("DPT", dfn, "3", 2);
        int sc = parseIntSafe(store.piece("DPT", dfn, "3", 1));
        lines.add("Service Connected: " + (sc > 0 ? scPct + "%" : "NO"));
        int ilst = 1;
        for (String ien : store.orderIens("DGRPDB")) {
            String dis = store.piece("DGRPDB", ien, "0", 1);
            if (dis.isEmpty()) {
                continue;
            }
            String pct = store.piece("DGRPDB", ien, "0", 2);
            String scFlag = store.piece("DGRPDB", ien, "0", 3);
            String scText = parseIntSafe(scFlag) > 0 ? "SC" : (scFlag.isEmpty() ? "not specified" : "NSC");
            ilst++;
            lines.add(dis + " (" + pct + "% " + scText + ")");
        }
        if (ilst == 1) {
            lines.add("Rated Disabilities: NONE STATED");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse schall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String locIen = req.arg(0);
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("PS51")) {
            String node = store.get("PS51", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            lines.add(VistaGlobalStore.pieceOf(node, "^", 2) + "^" + VistaGlobalStore.pieceOf(node, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + VistaGlobalStore.pieceOf(node, "^", 5));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse scsel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String appdt = req.arg(1);
        String hloc = req.arg(2);
        String vst = req.arg(3);
        String sc = store.get("PXUTLSCC", dfn, "SC");
        String ao = store.get("PXUTLSCC", dfn, "AO");
        String ir = store.get("PXUTLSCC", dfn, "IR");
        String ec = store.get("PXUTLSCC", dfn, "EC");
        String mst = store.get("PXUTLSCC", dfn, "MST");
        String hnc = store.get("PXUTLSCC", dfn, "HNC");
        String cv = store.get("PXUTLSCC", dfn, "CV");
        String shad = store.get("PXUTLSCC", dfn, "SHAD");
        String result = nz(sc) + ";" + nz(ao) + ";" + nz(ir) + ";" + nz(ec) + ";"
                + nz(mst) + ";" + nz(hnc) + ";" + nz(cv) + ";" + nz(shad);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse sname(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sid = req.arg(0);
        if (sid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Station Number or Site ID");
        }
        for (String ien : store.orderIens("DIC4")) {
            String station = store.piece("DIC4", ien, "0", 99);
            if (sid.equals(station)) {
                String name = store.piece("DIC4", ien, "0", 1);
                return VistaRpc.RpcResponse.single(req.rpcName(), name);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No site found for this Station Number or Site ID");
    }

    private VistaRpc.RpcResponse secvst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String noteIen = req.arg(0);
        String dfn = req.arg(1);
        String encdt = req.arg(2);
        String hloc = req.arg(3);
        if (parseIntSafe(noteIen) == 0 || parseIntSafe(dfn) == 0
                || parseIntSafe(encdt) == 0 || hloc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String visit = store.get("PXAPI", dfn, "ENC");
        if (visit == null || parseIntSafe(visit) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), visit);
    }

    private VistaRpc.RpcResponse visit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        String viaDate = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String types = store.get("IBDF18A", clinic, "VISIT");
        if (types != null && !types.isEmpty()) {
            for (String p : types.split("\\^", -1)) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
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
}