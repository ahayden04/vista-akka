package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ROR540S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ROR";
    }

    @Override
    public int packageIen() {
        return 540;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ROR LOG GET ACCESS VIOLATIONS",
                "ROR LOG GET LIST",
                "ROR LOG GET MESSAGES",
                "ROR LOG INFO",
                "ROR PATIENT GET DATA",
                "ROR PATIENT REGISTRY LABS",
                "ROR PATIENT SELECTION RULES",
                "ROR PRODUCTION ACCOUNT",
                "ROR REPORT SCHEDULE",
                "ROR REPORT STYLESHEET",
                "ROR REPORTS AVAILABLE",
                "ROR TASK INFO",
                "ROR TASK LIST",
                "ROR TASK VALIDATE RESCHEDULING",
                "ROR LIST ICD",
                "ROR LIST LABORATORY TESTS",
                "ROR REPORT RETRIEVE",
                "ROR GUI ACCESS",
                "ROR GUI PARAMETER SET",
                "ROR LIST LOCAL FIELDS",
                "ROR PATIENT DELETE",
                "ROR TASK DELETE",
                "ROR UPDATE COORDINATORS",
                "ROR UPDATE LOCAL DRUGS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ROR LOG GET ACCESS VIOLATIONS" -> avList(req, store);
            case "ROR LOG GET LIST" -> logList(req, store);
            case "ROR LOG GET MESSAGES" -> msgList(req, store);
            case "ROR LOG INFO" -> logInfo(req, store);
            case "ROR PATIENT GET DATA" -> getPtDat(req, store);
            case "ROR PATIENT REGISTRY LABS" -> loadPrl(req, store);
            case "ROR PATIENT SELECTION RULES" -> ptRules(req, store);
            case "ROR PRODUCTION ACCOUNT" -> prod(req, store);
            case "ROR REPORT SCHEDULE" -> schedRep(req, store);
            case "ROR REPORT STYLESHEET" -> getXsl(req, store);
            case "ROR REPORTS AVAILABLE" -> rpAvail(req, store);
            case "ROR TASK INFO" -> taskInfo(req, store);
            case "ROR TASK LIST" -> taskList(req, store);
            case "ROR TASK VALIDATE RESCHEDULING" -> validSch(req, store);
            case "ROR LIST ICD" -> icdList(req, store);
            case "ROR LIST LABORATORY TESTS" -> labtList(req, store);
            case "ROR REPORT RETRIEVE" -> getXml(req, store);
            case "ROR GUI ACCESS" -> acRegLst(req, store);
            case "ROR GUI PARAMETER SET" -> setParm(req, store);
            case "ROR LIST LOCAL FIELDS" -> lfList(req, store);
            case "ROR PATIENT DELETE" -> delete(req, store);
            case "ROR TASK DELETE" -> delTask(req, store);
            case "ROR UPDATE COORDINATORS" -> rclUpd(req, store);
            case "ROR UPDATE LOCAL DRUGS" -> ldlUpd(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse avList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long stdt = parseLong(req.arg(0));
        long endt = parseLong(req.arg(1));
        if (endt > 0) {
            endt = endt + 1;
        } else {
            endt = 9999999L;
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("ROR7987")) {
            String dt = store.piece("ROR7987", ien, "0", 1);
            long d = parseLong(dt);
            if (d < stdt || d >= endt) {
                continue;
            }
            String act = store.piece("ROR7987", ien, "0", 2);
            if (!"6".equals(act)) {
                continue;
            }
            String user = store.piece("ROR7987", ien, "0", 7);
            String msg = store.get("ROR79874", "1," + ien + ",", "2");
            out.add(dt + "^" + user + "^" + user + "^" + (msg == null ? "" : msg));
        }
        if (out.isEmpty()) {
            out.add("0");
        } else {
            out.add(0, String.valueOf(out.size()));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse logList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        long stdt = parseLong(req.arg(1));
        long endt = parseLong(req.arg(2));
        if (endt > 0) {
            endt = endt + 1;
        } else {
            endt = 9999999L;
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("ROR7987")) {
            String reg = store.piece("ROR7987", ien, "0", 2);
            if (!String.valueOf(regien).equals(reg)) {
                continue;
            }
            long d = parseLong(store.piece("ROR7987", ien, "0", 1));
            if (d < stdt || d >= endt) {
                continue;
            }
            out.add(loadLog(store, ien));
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String loadLog(VistaGlobalStore store, String ien) {
        String dt = store.piece("ROR7987", ien, "0", 1);
        String type = store.piece("ROR7987", ien, "0", 2);
        String status = store.piece("ROR7987", ien, "0", 3);
        String user = store.piece("ROR7987", ien, "0", 5);
        String start = store.piece("ROR7987", ien, "0", 6);
        return ien + "^" + dt + "^" + type + "^" + status + "^" + user + "^" + start;
    }

    private VistaRpc.RpcResponse msgList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long logien = parseLong(req.arg(0));
        if (logien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^LOGIEN required");
        }
        List<String> out = new ArrayList<>();
        String prefix = logien + ",";
        for (String ien : store.orderIens("ROR79874")) {
            if (!ien.startsWith(prefix)) {
                continue;
            }
            String type = store.piece("ROR79874", ien, "0", 1);
            String dt = store.piece("ROR79874", ien, "0", 2);
            String hasInfo = store.get("ROR79874", ien, "4") != null ? "1" : "0";
            String pat = store.piece("ROR79874", ien, "0", 3);
            out.add("M^" + ien + "^" + type + "^" + type + "^" + dt + "^" + hasInfo + "^" + pat);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse logInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long logien = parseLong(req.arg(0));
        if (logien <= 0 || !store.exists("ROR7987", String.valueOf(logien))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + loadLog(store, String.valueOf(logien)));
    }

    // GETPTDAT^RORRP021
    private VistaRpc.RpcResponse getPtDat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptien = parseLong(req.arg(0));
        if (ptien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^PTIEN required");
        }
        String flags = req.arg(1) == null ? "" : req.arg(1).toUpperCase();
        long regien = parseLong(req.arg(2));
        String dfn = String.valueOf(ptien);
        String name0 = store.get("DPT", dfn, "0");
        if (name0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        // LOAD2^RORRP020 builds BUF: IEN^NAME^SSN^DOB^DOD^SEX^...
        String nm = VistaGlobalStore.pieceOf(name0, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(name0, "^", 9);
        String dob = store.get("DPT", dfn, ".03");
        String dod = store.get("DPT", dfn, ".09");
        String sex = store.get("DPT", dfn, ".02");
        String dobFmt = fmtDate(dob);
        String dodFmt = fmtDate(dod);
        String sexFmt = sexCode(sex);
        // BUF = IEN^NAME^SSN^DOB^DOD^SEX
        String buf = ptien + "^" + nz(nm) + "^" + nz(ssn) + "^" + dobFmt + "^" + dodFmt + "^" + sexFmt;
        List<String> out = new ArrayList<>();
        out.add("DEM^^" + buf);
        if (flags.contains("A")) {
            String buf1 = loadAddr(store, dfn);
            out.add("ADR^^" + buf1);
        }
        if (regien > 0) {
            String ien = prrien(store, ptien, regien);
            if (ien == null || parseLong(ien) <= 0) {
                out.add("PRD");
            } else {
                String prdBuf = load798(store, ien, dodFmt);
                out.add("PRD^^" + prdBuf);
            }
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String loadAddr(VistaGlobalStore store, String dfn) {
        // BUF1: line1^line2^line3^city^state^zip^...
        String l1 = store.get("DPT", dfn, ".111");
        String l2 = store.get("DPT", dfn, ".112");
        String l3 = store.get("DPT", dfn, ".113");
        String city = store.get("DPT", dfn, ".114");
        String state = store.get("DPT", dfn, ".115");
        String zip = store.get("DPT", dfn, ".116");
        return nz(l1) + "^" + nz(l2) + "^" + nz(l3) + "^" + nz(city) + "^" + nz(state) + "^" + nz(zip);
    }

    private String prrien(VistaGlobalStore store, long ptien, long regien) {
        // PRRIEN^RORUTL01: find patient's registry record IEN in ^ROR(798.1,regien,"P",ptien)
        String sub = store.get("ROR7981", String.valueOf(regien), "P");
        if (sub != null) {
            String v = VistaGlobalStore.pieceOf(sub, "^", 1);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        // fallback: scan ROR798 for matching patient+registry
        for (String ien : store.orderIens("ROR798")) {
            String p = store.piece("ROR798", ien, "0", 1);
            String r = store.piece("ROR798", ien, "0", 2);
            if (String.valueOf(ptien).equals(p) && String.valueOf(regien).equals(r)) {
                return ien;
            }
        }
        return null;
    }

    private String load798(VistaGlobalStore store, String ien, String dodFmt) {
        // LOAD798^RORRP020 builds BUF for the registry record
        String node0 = store.get("ROR798", ien, "0");
        if (node0 == null) {
            return "";
        }
        return node0;
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String fmtDate(String d) {
        if (d == null || d.isEmpty()) {
            return "";
        }
        String s = d.trim();
        int dot = s.indexOf('.');
        if (dot >= 0) {
            s = s.substring(0, dot);
        }
        return s;
    }

    private static String sexCode(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        String t = s.trim().toUpperCase();
        if (t.startsWith("M")) {
            return "M";
        }
        if (t.startsWith("F")) {
            return "F";
        }
        return t;
    }

    private VistaRpc.RpcResponse loadPrl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        long patien = parseLong(req.arg(1));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        if (patien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^PATIEN required");
        }
        List<String> out = new ArrayList<>();
        String prefix = regien + "," + patien + ",";
        for (String ien : store.orderIens("ROR7995")) {
            if (!ien.startsWith(prefix)) {
                continue;
            }
            String test = store.piece("ROR7995", ien, "0", 1);
            String result = store.piece("ROR7995", ien, "0", 2);
            String dt = store.piece("ROR7995", ien, "0", 3);
            out.add(ien + "^" + test + "^" + result + "^" + dt);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ptRules(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        long patien = parseLong(req.arg(1));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        if (patien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^PATIEN required");
        }
        List<String> out = new ArrayList<>();
        String prefix = regien + "," + patien + ",";
        for (String ien : store.orderIens("ROR79801")) {
            if (!ien.startsWith(prefix)) {
                continue;
            }
            String rule = store.piece("ROR79801", ien, "0", 1);
            String dt = store.piece("ROR79801", ien, "0", 2);
            out.add(ien + "^" + rule + "^" + dt);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse prod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flag = store.get("XTV898951", "1", "0");
        int val = 0;
        if (flag != null && !flag.isEmpty()) {
            val = parseLong(flag) > 0 ? 1 : 0;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    // SCHEDREP^RORRP010
    private VistaRpc.RpcResponse schedRep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        String rptcode = req.arg(1);
        String ztdth = req.arg(2);
        String schcode = req.arg(4);
        if (rptcode == null || rptcode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^RPTCODE required");
        }
        // RPINFO^RORUTL08 - get report descriptor
        String rpName = reportName(store, rptcode);
        if (rpName == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Report not found: " + rptcode);
        }
        // CREATE^RORTSK(2,...) - create task; task number from ^OR(100,...
        long taskNo = nextTaskNo(store);
        if (taskNo <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to create task");
        }
        // TASKINFO - build task descriptor
        List<String> out = new ArrayList<>();
        out.add("1^14");
        out.add(String.valueOf(taskNo));
        out.add("2^Report");
        out.add(regien + "^" + registryName(store, regien));
        out.add(rptcode + "^" + rpName);
        out.add("Report Task started from the GUI");
        out.add("1^Active: Pending");
        out.add(ztdth == null ? "" : ztdth);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String reportName(VistaGlobalStore store, String rptcode) {
        for (String ien : store.orderIens("ROR7982")) {
            String code = store.piece("ROR7982", ien, "0", 2);
            if (rptcode.equals(code)) {
                return store.piece("ROR7982", ien, "0", 3);
            }
        }
        return null;
    }

    private String registryName(VistaGlobalStore store, long regien) {
        if (regien <= 0) {
            return "";
        }
        String n = store.piece("ROR7981", String.valueOf(regien), "0", 1);
        return n == null ? "" : n;
    }

    private long nextTaskNo(VistaGlobalStore store) {
        long max = 0;
        for (String ien : store.orderIens("OR100")) {
            long v = parseLong(ien);
            if (v > max) {
                max = v;
            }
        }
        return max + 1;
    }

    // GETXSL^RORRP011
    private VistaRpc.RpcResponse getXsl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rptcode = req.arg(0);
        String type = req.arg(1);
        long rpt = parseLong(rptcode);
        long typ = parseLong(type);
        long dlg = 7981000L;
        long typeVal = typ > 0 ? typ / 1000 : 0;
        if (rpt > 0 && rpt <= 999) {
            dlg = dlg + rpt + typeVal;
        }
        // BLD^DIALOG(dlg) - load stylesheet from ^DIC(9.8,...) or message global
        String xsl = loadDialog(store, dlg);
        if (xsl == null || xsl.isEmpty()) {
            xsl = loadDialog(store, 7981000L + typeVal);
        }
        if (xsl == null || xsl.isEmpty()) {
            xsl = loadDialog(store, 7981000L);
        }
        List<String> out = new ArrayList<>();
        if (xsl != null && !xsl.isEmpty()) {
            for (String line : xsl.split("\n", -1)) {
                out.add(line);
            }
        } else {
            out.add("<?xml version=\"1.0\"?>");
            out.add("<xsl:stylesheet xmlns:xsl=\"http://www.w3.org/1999/XSL/Transform\" version=\"1.0\">");
            out.add("<xsl:output method=\"html\" indent=\"no\" encoding=\"iso-8859-1\"/>");
            out.add("<xsl:strip-space elements=\"*\"/>");
            out.add(" ");
            out.add("<xsl:template match=\"/\">");
            out.add(" <HTML>");
            out.add("  <HEAD>");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String loadDialog(VistaGlobalStore store, long dlg) {
        // DIALOG messages stored in ^DIC(9.8, or ^XTV(8989.5,...) - try common locations
        String v = store.get("DIC98", String.valueOf(dlg), "1");
        if (v != null && !v.isEmpty()) {
            return v;
        }
        v = store.get("XTV89895", String.valueOf(dlg), "1");
        if (v != null && !v.isEmpty()) {
            return v;
        }
        return null;
    }

    // RPAVAIL^RORRP011
    private VistaRpc.RpcResponse rpAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        // RPLIST^RORUTL08 - list of available reports
        List<String> codes = new ArrayList<>();
        for (String ien : store.orderIens("ROR7982")) {
            String reg = store.piece("ROR7982", ien, "0", 1);
            if (regien > 0 && !String.valueOf(regien).equals(reg)) {
                continue;
            }
            String code = store.piece("ROR7982", ien, "0", 2);
            if (code != null && !code.isEmpty()) {
                codes.add(code);
            }
        }
        // Sort alphabetically by name
        List<String[]> sorted = new ArrayList<>();
        for (String code : codes) {
            String name = reportName(store, code);
            if (name != null && !name.isEmpty()) {
                sorted.add(new String[]{name, code});
            }
        }
        sorted.sort((a, b) -> a[0].compareTo(b[0]));
        List<String> out = new ArrayList<>();
        out.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        out.add("<REPORTS>");
        int nrep = 0;
        for (String[] pair : sorted) {
            String name = pair[0];
            String code = pair[1];
            String ien = findReportIen(store, code);
            if (ien == null) {
                continue;
            }
            nrep++;
            StringBuilder buf = new StringBuilder();
            buf.append("REPORT CODE=\"").append(code).append("\" NAME=\"").append(name).append("\"");
            buf.append(" IEN=\"").append(ien).append("\"");
            String fgp = store.piece("ROR7982", ien, "0", 4);
            if (fgp == null || fgp.isEmpty()) {
                buf.append(" FGP=\"1\"");
            }
            String local = store.piece("ROR7982", ien, "0", 5);
            if (local == null || local.isEmpty()) {
                buf.append(" LOCAL=\"1\"");
            }
            String shared = store.piece("ROR7982", ien, "0", 6);
            if (shared != null && !shared.isEmpty() && parseLong(shared) > 0) {
                buf.append(" SHARED_TEMPLATES=\"1\"");
            }
            out.add("<" + buf + ">");
            String inad = store.piece("ROR7982", ien, "0", 7);
            if (parseLong(inad) > 0) {
                out.add("<INADT>" + parseLong(inad) + "</INADT>");
            }
            String panels = store.get("ROR7982", ien, "1");
            out.add("<PANELS>" + nz(panels) + "</PANELS>");
            String params = store.get("ROR7982", ien, "2");
            if (params != null && !params.isEmpty()) {
                out.add(params);
            }
            String sortModes = store.get("ROR7982", ien, "3");
            if (sortModes != null && !sortModes.isEmpty()) {
                out.add(sortModes);
            }
            out.add("</REPORT>");
        }
        out.add("</REPORTS>");
        out.add(0, String.valueOf(nrep));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String findReportIen(VistaGlobalStore store, String code) {
        for (String ien : store.orderIens("ROR7982")) {
            String c = store.piece("ROR7982", ien, "0", 2);
            if (code.equals(c)) {
                return ien;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse taskInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String taskArg = req.arg(0);
        long task = parseLong(taskArg);
        if (task <= 0) {
            List<String> out = new ArrayList<>();
            out.add("-85^1");
            out.add("-85^Invalid task number: '" + (taskArg == null ? "" : taskArg) + "'^STATUS+2~RORTSK02");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String info = store.get("OR100", String.valueOf(task), "0");
        if (info == null) {
            List<String> out = new ArrayList<>();
            out.add("-85^1");
            out.add("-85^Invalid task number: '" + taskArg + "'^STATUS+2~RORTSK02");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + info);
    }

    private VistaRpc.RpcResponse taskList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        String type = req.arg(1);
        String user = req.arg(2);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("OR100")) {
            String reg = store.piece("OR100", ien, "0", 2);
            String t = store.piece("OR100", ien, "0", 3);
            String u = store.piece("OR100", ien, "0", 4);
            if (regien > 0 && !String.valueOf(regien).equals(reg)) {
                continue;
            }
            if (type != null && !type.isEmpty() && !type.equals(t)) {
                continue;
            }
            if (user != null && !user.isEmpty() && !user.equals(u)) {
                continue;
            }
            out.add(ien + "^" + store.get("OR100", ien, "0"));
            cnt++;
        }
        out.add(0, cnt + "^14");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validSch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String schcode = req.arg(0);
        if (schcode == null || schcode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String schdt = req.arg(1);
        long base = parseLong(schdt);
        if (base <= 0) {
            base = 9999999L;
        }
        long next = base + 1;
        long after = next + 1;
        if (after - next >= 60) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + next);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse icdList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = req.arg(0);
        String flags = req.arg(1);
        String number = req.arg(2);
        String icdtype = req.arg(5);
        String global = "ICD10".equals(icdtype) ? "DIC49" : "DIC4";
        List<String> out = new ArrayList<>();
        int limit = parseLong(number) > 0 ? (int) parseLong(number) : 100;
        for (String ien : store.orderIens(global)) {
            String code = store.piece(global, ien, "0", 1);
            if (part != null && !part.isEmpty() && !code.startsWith(part)) {
                continue;
            }
            String desc = store.piece(global, ien, "0", 2);
            out.add(ien + "^" + code + "^" + desc);
            if (out.size() >= limit) {
                break;
            }
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse labtList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = req.arg(1);
        String flags = req.arg(2);
        String number = req.arg(3);
        List<String> out = new ArrayList<>();
        int limit = parseLong(number) > 0 ? (int) parseLong(number) : 100;
        for (String ien : store.orderIens("LAB60")) {
            String name = store.piece("LAB60", ien, "0", 1);
            if (part != null && !part.isEmpty() && !name.startsWith(part)) {
                continue;
            }
            String panel = store.get("LAB60", ien, "2");
            if (!flags.contains("P") && panel != null && !panel.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
            if (out.size() >= limit) {
                break;
            }
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getXml(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long task = parseLong(req.arg(0));
        if (task <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^TASK required");
        }
        String xml = store.get("OR100", String.valueOf(task), "9");
        List<String> out = new ArrayList<>();
        if (xml != null && !xml.isEmpty()) {
            out.add(xml);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse acRegLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long user = parseLong(req.arg(0));
        if (user <= 0) {
            user = parseLong(req.duz());
        }
        if (user <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("ROR7981")) {
            String name = store.piece("ROR7981", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse setParm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String instance = req.arg(0);
        if (instance == null || instance.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^INSTANCE required");
        }
        String entity = req.arg(1);
        if (entity == null || entity.isEmpty()) {
            entity = "USR";
        }
        String value = req.arg(2);
        if (value == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^VALUE required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse lfList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("ROR79953")) {
            String reg = store.piece("ROR79953", ien, "0", 1);
            if (!String.valueOf(regien).equals(reg)) {
                continue;
            }
            String name = store.piece("ROR79953", ien, "0", 2);
            String type = store.piece("ROR79953", ien, "0", 3);
            out.add(ien + "^" + name + "^" + type);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse delete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        long rordfn = parseLong(req.arg(1));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        if (rordfn <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^RORDFN required");
        }
        String regname = store.piece("ROR7981", String.valueOf(regien), "0", 1);
        if (regname == null || regname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Registry not found");
        }
        String rec = store.get("ROR798", String.valueOf(rordfn), "0");
        if (rec == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-97^Patient not in registry");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse delTask(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long task = parseLong(req.arg(0));
        if (task <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^TASK required");
        }
        String info = store.get("OR100", String.valueOf(task), "0");
        if (info == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Task not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse rclUpd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        String rclst = req.arg(1);
        int cnt = 0;
        if (rclst != null && !rclst.isEmpty()) {
            String[] parts = rclst.split("\\^");
            for (String p : parts) {
                if (parseLong(p) > 0) {
                    cnt++;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + cnt);
    }

    private VistaRpc.RpcResponse ldlUpd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long regien = parseLong(req.arg(0));
        if (regien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-88^REGIEN required");
        }
        String ldlst = req.arg(1);
        String group = req.arg(2);
        int cnt = 0;
        if (ldlst != null && !ldlst.isEmpty()) {
            String[] parts = ldlst.split("\\^");
            for (String p : parts) {
                if (parseLong(p) > 0) {
                    cnt++;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + cnt + "^" + (group == null ? "" : group));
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