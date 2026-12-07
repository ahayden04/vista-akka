package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class KMPD547S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "KMPD";
    }

    @Override
    public int packageIen() {
        return 547;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "KMPD ENVIRONMENT",
                "KMPD ERROR LOG DATE",
                "KMPD FM DATE",
                "KMPD GLOBAL LIST",
                "KMPD REPORT DEFINITION",
                "KMPD ROUTINE INQ",
                "KMPD ROUTINE STATS",
                "KMPD RUM ENV",
                "KMPD TMG DATES",
                "KMPD TMG MON DATA",
                "KMPD TMG REPORTS",
                "KMPD USER PARAMETERS",
                "KMPD VERSION",
                "KMPD TMG STATUS",
                "KMPD APPL STATUS",
                "KMPD ERROR LOG DATA",
                "KMPD ERROR LOG LIST",
                "KMPD FILE INQUIRY",
                "KMPD FILE SEARCH",
                "KMPD ROUTINE FIND",
                "KMPD ROUTINE LINE SRCH",
                "KMPD SEARCH BY LIST",
                "KMPD ASSOC ROUTINE ADD/DEL",
                "KMPD DATA ELEMENTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "KMPD ENVIRONMENT" -> environment(rpc, req, store);
            case "KMPD ERROR LOG DATE" -> errorLogDate(rpc, req, store);
            case "KMPD FM DATE" -> fmDate(rpc, req);
            case "KMPD GLOBAL LIST" -> globalList(rpc, req, store);
            case "KMPD REPORT DEFINITION" -> reportDefinition(rpc, req, store);
            case "KMPD ROUTINE INQ" -> routineInq(rpc, req, store);
            case "KMPD ROUTINE STATS" -> routineStats(rpc, req, store);
            case "KMPD RUM ENV" -> rumEnv(rpc);
            case "KMPD TMG DATES" -> tmgDates(rpc, req, store);
            case "KMPD TMG MON DATA" -> tmgMonData(rpc, req, store);
            case "KMPD TMG REPORTS" -> tmgReports(rpc, req, store);
            case "KMPD USER PARAMETERS" -> userParameters(rpc, req, store);
            case "KMPD VERSION" -> version(rpc, store);
            case "KMPD TMG STATUS" -> tmgStatus(rpc, store);
            case "KMPD APPL STATUS" -> applStatus(rpc, req, store);
            case "KMPD ERROR LOG DATA" -> errorLogData(rpc, req, store);
            case "KMPD ERROR LOG LIST" -> errorLogList(rpc, req, store);
            case "KMPD FILE INQUIRY" -> fileInquiry(rpc, req, store);
            case "KMPD FILE SEARCH" -> fileSearch(rpc, req, store);
            case "KMPD ROUTINE FIND" -> routineFind(rpc, req, store);
            case "KMPD ROUTINE LINE SRCH" -> routineLineSrch(rpc, req, store);
            case "KMPD SEARCH BY LIST" -> searchByList(rpc, req, store);
            case "KMPD ASSOC ROUTINE ADD/DEL" -> assocRoutineAddDel(rpc, req, store);
            case "KMPD DATA ELEMENTS" -> dataElements(rpc);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse environment(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String uci = store.get("DIC4", "1", "0");
        out.add(uci == null ? "" : uci);
        String site = store.get("DIC4", "1", "1");
        out.add(site == null ? "" : site);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse errorLogDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Date entry not defined]");
        }
        if (!"*".equals(date)) {
            String ext = VistaGlobalStore.formatFmDate(date);
            String ien = store.get("DIC4", date, "0");
            String cnt = store.piece("DIC4", date, "1", 3);
            return VistaRpc.RpcResponse.single(rpc, ext + "^" + (ien == null ? "" : ien) + "^" + (cnt == null ? "" : cnt));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String ext = VistaGlobalStore.formatFmDate(ien);
            String cnt = store.piece("DIC4", ien, "1", 3);
            out.add(ext + "^" + ien + "^" + (cnt == null ? "" : cnt));
        }
        if (out.isEmpty()) {
            out.add("[No dates available]");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse fmDate(String rpc, VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "^");
        }
        String internal = x;
        String external = VistaGlobalStore.formatFmDate(x);
        return VistaRpc.RpcResponse.array(rpc, List.of(internal, external));
    }

    private VistaRpc.RpcResponse globalList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gbl = req.arg(0);
        String start = req.arg(1);
        String linesStr = req.arg(2);
        String lenStr = req.arg(3);
        int lines = parseInt(linesStr, 0);
        int len = parseInt(lenStr, 80);
        if (len <= 0) {
            len = 80;
        }
        if (lines <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "[Number of lines not defined]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global name not defined]");
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens(gbl);
        boolean started = start.isEmpty();
        int count = 0;
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(start)) {
                    started = true;
                }
                continue;
            }
            String data = store.get(gbl, ien, "0");
            if (data == null) {
                data = "";
            }
            while (data.length() > len) {
                out.add(data.substring(0, len));
                data = data.substring(len);
                if (++count >= lines) {
                    return VistaRpc.RpcResponse.array(rpc, out);
                }
            }
            out.add(data);
            if (++count >= lines) {
                break;
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse reportDefinition(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Missing Report Name]");
        }
        String ien = null;
        for (String candidate : store.searchByNamePrefix("DIC4", name, 1)) {
            ien = candidate;
            break;
        }
        if (ien == null) {
            return VistaRpc.RpcResponse.single(rpc, "[" + name + " is not a valid report name]");
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, sub);
            if (line != null) {
                out.add(line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Definition for Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse routineInq(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rou = req.arg(0);
        if (rou.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Routine name not defined]");
        }
        if (rou.length() > 8) {
            return VistaRpc.RpcResponse.single(rpc, "<" + rou + " contains invalid characters or is greater than 8 characters in length>");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, "0");
            if (line != null && line.startsWith(rou)) {
                out.add(line);
            }
        }
        if (out.isEmpty()) {
            out.add("[Routine '" + rou + "' not defined]");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse routineStats(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iens = req.arg(0);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN data not defined]");
        }
        List<String> out = new ArrayList<>();
        for (String ien : iens.split(",")) {
            String trimmed = ien.trim();
            if (trimmed.isEmpty()) {
                continue;
            }
            String name = store.piece("DIC4", trimmed, "0", 1);
            String cpu = store.piece("DIC4", trimmed, "0", 4);
            String dio = store.piece("DIC4", trimmed, "0", 5);
            String bio = store.piece("DIC4", trimmed, "0", 6);
            String pf = store.piece("DIC4", trimmed, "0", 7);
            String mcl = store.piece("DIC4", trimmed, "0", 8);
            String gr = store.piece("DIC4", trimmed, "0", 9);
            String cnt = store.piece("DIC4", trimmed, "0", 10);
            StringBuilder sb = new StringBuilder();
            sb.append(nz(name)).append("^^^").append(nz(cpu)).append('^').append(nz(dio)).append('^')
                    .append(nz(bio)).append('^').append(nz(pf)).append('^').append(nz(mcl)).append('^')
                    .append(nz(gr)).append('^').append(nz(cnt));
            out.add(sb.toString());
        }
        if (out.isEmpty()) {
            out.add("[No data to report]");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse rumEnv(String rpc) {
        return VistaRpc.RpcResponse.single(rpc, "0^OK");
    }

    private VistaRpc.RpcResponse tmgDates(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ss = req.arg(0);
        if (ss.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Timing Subscript is not defined]");
        }
        List<String> out = new ArrayList<>();
        String start = store.get("DIC4", ss, "0");
        String end = store.get("DIC4", ss, "1");
        if (start == null && end == null) {
            return VistaRpc.RpcResponse.single(rpc, "<There are no Timing Monitor Dates available>");
        }
        String s = start == null ? "" : start;
        String e = end == null ? "" : end;
        out.add(s + "^" + VistaGlobalStore.formatFmDate(s) + "^" + e + "^" + VistaGlobalStore.formatFmDate(e));
        for (String ien : store.orderIens("DIC4")) {
            out.add(ien + "^" + VistaGlobalStore.formatFmDate(ien));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse tmgMonData(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        List<String> out = new ArrayList<>();
        String data = store.get("DIC4", "1", "19");
        if (data == null) {
            return VistaRpc.RpcResponse.single(rpc, "<No Timing Monitor Data to Report>");
        }
        String lastUpd = VistaGlobalStore.pieceOf(data, "^", 1);
        String runTime = VistaGlobalStore.pieceOf(data, "^", 2);
        String updMin = VistaGlobalStore.pieceOf(data, "^", 3);
        String alertSec = VistaGlobalStore.pieceOf(data, "^", 4);
        String st = start.isEmpty() ? lastUpd : start;
        out.add(nz(lastUpd) + "^" + nz(runTime) + "^" + nz(updMin) + "^" + nz(alertSec) + "^" + nz(st));
        for (String ien : store.orderIens("DIC4")) {
            String hour = store.piece("DIC4", ien, "0", 1);
            String delta = store.piece("DIC4", ien, "0", 2);
            String cnt = store.piece("DIC4", ien, "0", 3);
            out.add(nz(hour) + "^" + nz(delta) + "^" + nz(cnt));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse tmgReports(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpt = req.arg(0);
        String tm = req.arg(1);
        String date = req.arg(2);
        if (rpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[There is no Report Name]");
        }
        if (tm.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[There is no Time Frame]");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[There is no Ending Date]");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, "0");
            if (line != null) {
                out.add(line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse userParameters(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String type = req.arg(1);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[User 'DUZ' not defined]");
        }
        int ty = parseInt(type, 0);
        if (ty < 1 || ty > 2) {
            return VistaRpc.RpcResponse.single(rpc, "[Type parameter out of bounds]");
        }
        List<String> out = new ArrayList<>();
        if (ty == 1) {
            String[] opts = {"ErrorLog1", "GlobalList1", "RoutineSearch1", "Lookups1", "CodeStats1", "CodeEvaluator2"};
            for (String opt : opts) {
                String val = store.get("XTV898951", duz, opt);
                out.add(opt + "^" + (val == null ? "" : val));
            }
        } else {
            out.add("<Update Complete>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse version(String rpc, VistaGlobalStore store) {
        String ver = store.piece("DIC4", "1", "0", 2);
        String os = store.get("DIC4", "1", "OS");
        return VistaRpc.RpcResponse.array(rpc, List.of(nz(ver), nz(os)));
    }

    private VistaRpc.RpcResponse tmgStatus(String rpc, VistaGlobalStore store) {
        String status = store.get("DIC4", "1", "STATUS");
        return VistaRpc.RpcResponse.single(rpc, status == null ? "0" : status);
    }

    private VistaRpc.RpcResponse applStatus(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String app = req.arg(0);
        String gbl = req.arg(1);
        if (app.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Type of Application not defined]");
        }
        if (app.length() > 1) {
            return VistaRpc.RpcResponse.single(rpc, "[Incorrect Application identifier format]");
        }
        if ("HRST".indexOf(app.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(rpc, "[Incorrect Application identifier]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, "0");
            if (line != null) {
                out.add(line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse errorLogData(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String gbl = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN not defined]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        String ien1 = VistaGlobalStore.pieceOf(ien, ",", 1);
        String ien2 = VistaGlobalStore.pieceOf(ien, ",", 2);
        if (ien1.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN1 not defined]");
        }
        if (ien2.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN not defined]");
        }
        String data = store.get("DIC4", ien2, "0");
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[No data for " + ien + "]");
        }
        List<String> out = new ArrayList<>();
        out.add(data);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse errorLogList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String th = req.arg(0);
        String gbl = req.arg(2);
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        if (th.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[The Error Date is not defined]");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String ze = store.piece("DIC4", ien, "ZE", 1);
            String h = store.piece("DIC4", ien, "H", 1);
            out.add(ien + "^" + nz(ze) + "^" + nz(h));
        }
        if (out.isEmpty()) {
            out.add("[There is no data to report]");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse fileInquiry(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fn = req.arg(0);
        String ien = req.arg(1);
        String gbl = req.arg(2);
        if (fn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[File Number not defined]");
        }
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN not defined]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, sub);
            if (line != null) {
                out.add(sub + "^" + line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse fileSearch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fn = req.arg(0);
        String fld = req.arg(1);
        String src = req.arg(2);
        String gbl = req.arg(3);
        if (fn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[File Number not defined]");
        }
        if (fld.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[No fields have been requested]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        List<String> out = new ArrayList<>();
        List<String> iens = src.isEmpty() || "*".equals(src)
                ? store.orderIens("DIC4")
                : store.searchByNamePrefix("DIC4", src, 100);
        for (String ien : iens) {
            String name = store.piece("DIC4", ien, "0", 1);
            out.add(ien + "^" + nz(name));
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse routineFind(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rnm = req.arg(0);
        String gbl = req.arg(1);
        if (rnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Routine not defined]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        String clean = rnm.replace(" ", "");
        List<String> out = new ArrayList<>();
        for (String ien : store.searchByNamePrefix("DIC4", clean, 100)) {
            String name = store.piece("DIC4", ien, "0", 1);
            String size = store.piece("DIC4", ien, "0", 2);
            String chk = store.piece("DIC4", ien, "0", 3);
            out.add(nz(name) + "^" + nz(size) + "^" + nz(chk));
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse routineLineSrch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String txt = req.arg(0);
        String gbl = req.arg(1);
        String rou = req.arg(2);
        if (rou.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Routine(s) name not defined]");
        }
        if (txt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Search text not defined]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        List<String> out = new ArrayList<>();
        String upper = txt.toUpperCase();
        for (String ien : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, "0");
            if (line != null && line.toUpperCase().contains(upper)) {
                out.add(ien + "^" + line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse searchByList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        String ss = req.arg(1);
        String gbl = req.arg(2);
        int listType = parseInt(list, 0);
        if (listType < 2 || listType > 3) {
            return VistaRpc.RpcResponse.single(rpc, "[Search By entry is invalid]");
        }
        if (ss.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Subscript is null]");
        }
        if (gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[Global for storage is not defined]");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String line = store.get("DIC4", ien, "0");
            if (line != null) {
                out.add(ien + "^" + line);
            }
        }
        if (out.isEmpty()) {
            out.add("<No Data to Report>");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse assocRoutineAddDel(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String rou = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN not defined]");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "[IEN #" + ien + " not defined for this file]");
        }
        if (rou.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "<Update Complete>");
        }
        return VistaRpc.RpcResponse.single(rpc, "<Update Complete>");
    }

    private VistaRpc.RpcResponse dataElements(String rpc) {
        List<String> out = new ArrayList<>();
        out.add("4^CPU Time");
        out.add("5^DIO References");
        out.add("6^BIO References");
        out.add("7^Page Faults");
        out.add("8^M Commands/Lines");
        out.add("9^Global References");
        out.add("10^Count");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static int parseInt(String s, int def) {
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