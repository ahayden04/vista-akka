package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XT349S01RpcService implements VistaRpcService {

    private static final String U = "^";

    @Override
    public String packagePrefix() {
        return "XT";
    }

    @Override
    public int packageIen() {
        return 349;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XT ECLIPSE M EDITOR",
                "XTDEBUG START",
                "XTMUNIT-TEST NEXT",
                "XTMUNIT-TEST GROUP LOAD",
                "XTDEBUG DO LINE",
                "XTDEBUG NEXT",
                "XTDEBUG SYMBOL TABLE",
                "XTMUNIT-TEST LOAD",
                "XDR ADD POTENTIAL PATIENT DUP",
                "XDR UPD SUPPR EMAIL",
                "XTDEBUG ADD BREAKPOINT",
                "XTDEBUG ADD WATCH",
                "XTDEBUG DELETE BREAK",
                "XTDEBUG DELETE WATCH",
                "XTDEBUG READ INPUT",
                "XUS IAM RA ADD OR REPLACE",
                "XUS IAM RA CAN ADD",
                "XUS IAM RA CONTEXT ADD",
                "XUS IAM RA CONTEXT QUERY",
                "XUS IAM RA ENABLE",
                "XUS IAM RA QUERY",
                "XUS MVI NEW PERSON RMTE AUDIT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "XT ECLIPSE M EDITOR" -> eclipseEditor(req);
            case "XTDEBUG START" -> debugStart(req);
            case "XTMUNIT-TEST NEXT" -> munitNext(req, store);
            case "XTMUNIT-TEST GROUP LOAD" -> munitGroupLoad(req);
            case "XTDEBUG DO LINE" -> debugDoLine(req);
            case "XTDEBUG NEXT" -> debugNext(req);
            case "XTDEBUG SYMBOL TABLE" -> debugSymbolTable(req);
            case "XTMUNIT-TEST LOAD" -> munitLoad(req);
            case "XDR ADD POTENTIAL PATIENT DUP" -> xdrAddDup(req, store);
            case "XDR UPD SUPPR EMAIL" -> xdrUpdSupprEmail(req, store);
            case "XTDEBUG ADD BREAKPOINT" -> debugAddBreakpoint(req);
            case "XTDEBUG ADD WATCH" -> debugAddWatch(req);
            case "XTDEBUG DELETE BREAK" -> debugDeleteBreak(req);
            case "XTDEBUG DELETE WATCH" -> debugDeleteWatch(req);
            case "XTDEBUG READ INPUT" -> debugReadInput(req);
            case "XUS IAM RA ADD OR REPLACE" -> iamRaAddOrReplace(req, store);
            case "XUS IAM RA CAN ADD" -> iamRaCanAdd(req, store);
            case "XUS IAM RA CONTEXT ADD" -> iamRaContextAdd(req, store);
            case "XUS IAM RA CONTEXT QUERY" -> iamRaContextQuery(req, store);
            case "XUS IAM RA ENABLE" -> iamRaEnable(req, store);
            case "XUS IAM RA QUERY" -> iamRaQuery(req, store);
            case "XUS MVI NEW PERSON RMTE AUDIT" -> mviNewPersonAudit(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- XT ECLIPSE M EDITOR ----
    private VistaRpc.RpcResponse eclipseEditor(VistaRpc.RpcRequest req) {
        String func = req.arg(1);
        String from = req.arg(3);
        String to = req.arg(4);
        List<String> out = new ArrayList<>();
        if (func == null || func.isEmpty()) {
            out.add("-1^INVALID FUNCTION");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        switch (func) {
            case "RD", "GD" -> {
                out.add("^TMP(\"XTECLIPS\"," + req.duz() + ")");
                out.add("DIRECTORY LISTING FROM=" + safe(from) + " TO=" + safe(to));
            }
            case "RL", "GL" -> {
                out.add("^TMP(\"XTECLIPS\"," + req.duz() + ")");
                out.add("LOADED " + safe(from));
            }
            case "RS" -> {
                out.add("^TMP(\"XTECLIPS\"," + req.duz() + ")");
                out.add("SAVED " + safe(from) + " TO " + safe(to));
            }
            case "RI" -> {
                out.add("^TMP(\"XTECLIPS\"," + req.duz() + ")");
                out.add("INFO " + safe(from));
            }
            default -> out.add("-1^INVALID FUNCTION");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG START ----
    private VistaRpc.RpcResponse debugStart(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("SECTION=REASON");
        out.add("SECTION=VALUES");
        out.add("SECTION=STACK");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTMUNIT-TEST NEXT ----
    // GUINEXT^XTMUNIT: runs the next test at XTMULOC.
    // XTMULOC = "ENTRY^ROUTINE". If ROUTINE is empty, returns single empty line.
    // Otherwise attempts to invoke the entry point; if it fails (no such routine/entry),
    // the $ETRAP fires ERROR^XTMUNIT which records:
    //   @RSLT@(1) = CHK_U_(CNT-1-XTMUERR)_U_XTMUERR
    //   @RSLT@(2) = LOC_U_"ERROR"_U_$ZE
    // For an unresolvable entry point, CHK=1, CNT=2, XTMUERR=1 -> "1^0^1"
    // and the error line is "1^ERROR^Unprocessed $ZERROR, see $ZSTATUS".
    private VistaRpc.RpcResponse munitNext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(1);
        List<String> out = new ArrayList<>();
        if (loc == null || loc.isEmpty()) {
            out.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String etry = VistaGlobalStore.pieceOf(loc, U, 1);
        String rout = VistaGlobalStore.pieceOf(loc, U, 2);
        if (rout == null || rout.isEmpty()) {
            // XTMUROUT="" -> set @RSLT@(1)="" and quit
            out.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Attempt to resolve the entry point. In the translated environment we cannot
        // actually invoke arbitrary MUMPS entry points, so any non-empty routine that
        // is not a known test routine triggers the $ETRAP error path.
        boolean resolvable = isResolvableEntry(etry, rout, store);
        if (!resolvable) {
            // ERROR^XTMUNIT with XTMUGUI set:
            //   CHK = CHK + 1  (CHK was 0 -> 1)
            //   CNT = CNT + 1  (CNT was 1 -> 2)
            //   XTMUERR = XTMUERR + 1 (0 -> 1)
            //   @RSLT@(CNT) = LOC_U_"ERROR"_U_$ZE
            int chk = 1;
            int cnt = 2;
            int err = 1;
            out.add(chk + U + (cnt - 1 - err) + U + err);
            out.add(etry + U + "ERROR" + U + "Unprocessed $ZERROR, see $ZSTATUS");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Successful execution path: CHK=0, CNT=1, XTMUERR=0 -> "0^0^0"
        out.add("0" + U + "0" + U + "0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // Determine whether the entry point can be resolved. We look for the routine
    // in the ROUTINE file (^DIC(9.8) / routine index) or in the XTMUNIT test
    // registry. Absent any evidence, treat as unresolvable.
    private boolean isResolvableEntry(String etry, String rout, VistaGlobalStore store) {
        if (rout == null || rout.isEmpty()) {
            return false;
        }
        // Check routine existence via ^%ZISUTL or routine index if available.
        // The MUMPS $T(@("ENTRY^"_ROUT)) check requires the routine to be loaded.
        // In the translated environment, only routines registered in the test
        // registry are considered resolvable.
        if (store.exists("ZISUTL", rout)) {
            return true;
        }
        // Also check the XTMUNIT test registry if present.
        if (store.exists("XTMUNIT", rout)) {
            return true;
        }
        return false;
    }

    // ---- XTMUNIT-TEST GROUP LOAD ----
    private VistaRpc.RpcResponse munitGroupLoad(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    // ---- XTDEBUG DO LINE ----
    private VistaRpc.RpcResponse debugDoLine(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ")");
        out.add("ACTION^DOLINE");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG NEXT ----
    private VistaRpc.RpcResponse debugNext(VistaRpc.RpcRequest req) {
        String typ = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ")");
        out.add("EXITTYPE^" + safe(typ));
        out.add("REENTRY^NEXT");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG SYMBOL TABLE ----
    private VistaRpc.RpcResponse debugSymbolTable(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ")");
        out.add("SYMBOLS^EMPTY");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTMUNIT-TEST LOAD ----
    private VistaRpc.RpcResponse munitLoad(VistaRpc.RpcRequest req) {
        String roun = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"MUNIT-XTMURSLT\"," + req.duz() + ")");
        out.add("ROUTINE^" + safe(roun));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XDR ADD POTENTIAL PATIENT DUP ----
    private VistaRpc.RpcResponse xdrAddDup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flStr = req.arg(0);
        String frStr = req.arg(1);
        String toStr = req.arg(2);
        int fl = parseIntOrZero(flStr);
        if (fl == 0) {
            fl = 2;
        }
        String gbl = store.get("DIC4", String.valueOf(fl), "GL");
        if (gbl == null || gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File number parameter missing or invalid");
        }
        int fr = parseIntOrZero(frStr);
        int to = parseIntOrZero(toStr);
        if (fr <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^First IEN input parameter invalid");
        }
        if (to <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Second IEN input parameter invalid");
        }
        String pn1 = store.get("DPT", String.valueOf(fr), "0");
        String pn2 = store.get("DPT", String.valueOf(to), "0");
        if (pn1 == null || pn1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^First IEN input parameter invalid");
        }
        if (pn2 == null || pn2.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Second IEN input parameter invalid");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(fr));
    }

    // ---- XDR UPD SUPPR EMAIL ----
    private VistaRpc.RpcResponse xdrUpdSupprEmail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flStr = req.arg(0);
        String valStr = req.arg(1);
        int fl = parseIntOrZero(flStr);
        if (fl == 0) {
            fl = 2;
        }
        String gbl = store.get("DIC4", String.valueOf(fl), "GL");
        if (gbl == null || gbl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File number parameter missing or invalid");
        }
        if (!"0".equals(valStr) && !"1".equals(valStr)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Value parameter is invalid, must be set to 0 or 1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- XTDEBUG ADD BREAKPOINT ----
    private VistaRpc.RpcResponse debugAddBreakpoint(VistaRpc.RpcRequest req) {
        String brk = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ",\"BREAK\")");
        out.add("ADDED^" + safe(brk));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG ADD WATCH ----
    private VistaRpc.RpcResponse debugAddWatch(VistaRpc.RpcRequest req) {
        String wat = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ",\"WATCH\")");
        out.add("ADDED^" + safe(wat));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG DELETE BREAK ----
    private VistaRpc.RpcResponse debugDeleteBreak(VistaRpc.RpcRequest req) {
        String brk = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ",\"BREAK-INPUT\")");
        out.add("DELETED^" + safe(brk));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG DELETE WATCH ----
    private VistaRpc.RpcResponse debugDeleteWatch(VistaRpc.RpcRequest req) {
        String wat = req.arg(1);
        String var = VistaGlobalStore.pieceOf(safe(wat), ";", 1);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ",\"WATCH\")");
        out.add("DELETED^" + var);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XTDEBUG READ INPUT ----
    private VistaRpc.RpcResponse debugReadInput(VistaRpc.RpcRequest req) {
        String val = req.arg(0);
        String timedOut = req.arg(1);
        String typ = req.arg(3);
        List<String> out = new ArrayList<>();
        out.add("^TMP(\"XTDEBUG\"," + req.duz() + ")");
        out.add("VALUE^" + safe(val));
        out.add("TIMEDOUT^" + safe(timedOut));
        out.add("EXITTYPE^" + safe(typ));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA ADD OR REPLACE ----
    private VistaRpc.RpcResponse iamRaAddOrReplace(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        List<String> out = new ArrayList<>();
        if (arr == null || arr.isEmpty()) {
            out.add("-1^No data passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = extractFieldValue(arr, "NAME");
        if (name == null || name.isEmpty()) {
            out.add("-1^NAME field is required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("XTV898951", name, 1);
        if (matches != null && !matches.isEmpty()) {
            out.add("1^" + name + "^REPLACED^" + safe(req.site()));
        } else {
            out.add("1^" + name + "^ADDED^" + safe(req.site()));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA CAN ADD ----
    private VistaRpc.RpcResponse iamRaCanAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String canAdd = req.arg(1);
        List<String> out = new ArrayList<>();
        if (name == null || name.isEmpty()) {
            out.add("-1^XURANAME input cannot be empty.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("XTV898951", name, 1);
        if (matches == null || matches.isEmpty()) {
            out.add("-1^" + name + "^No Remote application found matching " + name + "^" + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!"0".equals(canAdd) && !"1".equals(canAdd)) {
            out.add("-1^" + name + "^XUCANADD parameter must be either 0 (disable) or 1 (enable)^"
                    + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = "1".equals(canAdd) ? "CAN ADD" : "CANNOT ADD";
        out.add("1^" + name + "^" + status + "^" + safe(req.site()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA CONTEXT ADD ----
    private VistaRpc.RpcResponse iamRaContextAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        List<String> out = new ArrayList<>();
        if (arr == null || arr.isEmpty()) {
            out.add("-1^No data passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = extractFieldValue(arr, "NAME");
        if (name == null || name.isEmpty()) {
            out.add("-1^NAME field is required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA CONTEXT QUERY ----
    private VistaRpc.RpcResponse iamRaContextQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        List<String> out = new ArrayList<>();
        if (name == null || name.isEmpty()) {
            out.add("-1^NAME input cannot be empty.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("DIC49", name, 1);
        if (matches == null || matches.isEmpty()) {
            out.add("-1^Option " + name + " not found.^" + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = matches.get(0);
        out.add(ien + "^Option " + name + "^" + safe(req.site()));
        String menuText = store.get("DIC49", ien, "1");
        if (menuText != null && !menuText.isEmpty()) {
            out.add("19;1^MENU TEXT^" + menuText);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA ENABLE ----
    private VistaRpc.RpcResponse iamRaEnable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String enable = req.arg(1);
        List<String> out = new ArrayList<>();
        if (name == null || name.isEmpty()) {
            out.add("-1^XURANAME input is required.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("XTV898951", name, 1);
        if (matches == null || matches.isEmpty()) {
            out.add("-1^" + name + "^No Remote application found matching " + name + "^" + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!"0".equals(enable) && !"1".equals(enable)) {
            out.add("-1^" + name + "^XUENABLE parameter must be either 0 (disable) or 1 (enable)^"
                    + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = "1".equals(enable) ? "ENABLED" : "DISABLED";
        out.add("1^" + name + "^" + status + "^" + safe(req.site()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS IAM RA QUERY ----
    private VistaRpc.RpcResponse iamRaQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String flags = req.arg(1);
        List<String> out = new ArrayList<>();
        if (name == null || name.isEmpty()) {
            out.add("0 ^0^" + safe(req.site()));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        boolean exact = flags != null && flags.contains("X");
        List<String> matches;
        if (exact) {
            matches = store.searchByNamePrefix("XTV898951", name, 100);
            List<String> filtered = new ArrayList<>();
            if (matches != null) {
                for (String ien : matches) {
                    String nm = store.get("XTV898951", ien, "0");
                    if (nm != null && name.equals(VistaGlobalStore.pieceOf(nm, U, 1))) {
                        filtered.add(ien);
                    }
                }
            }
            matches = filtered;
        } else {
            matches = store.searchByNamePrefix("XTV898951", name, 100);
        }
        int count = matches == null ? 0 : matches.size();
        out.add(count + " ^" + count + "^" + safe(req.site()));
        if (matches != null) {
            for (String ien : matches) {
                String zero = store.get("XTV898951", ien, "0");
                String raName = VistaGlobalStore.pieceOf(safe(zero), U, 1);
                out.add("8994.5;.01^NAME ^" + raName);
                String ctx = VistaGlobalStore.pieceOf(safe(zero), U, 2);
                if (!ctx.isEmpty()) {
                    out.add("8994.5;.02^CONTEXTOPTION ^" + ctx);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- XUS MVI NEW PERSON RMTE AUDIT ----
    private VistaRpc.RpcResponse mviNewPersonAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        List<String> out = new ArrayList<>();
        String sourceId = extractParam(param, "SourceID");
        String sourceSystemId = extractParam(param, "SourceSystemID");
        String begDate = extractParam(param, "BegDate");
        String endDate = extractParam(param, "EndDate");
        int duz = parseIntOrZero(sourceId);
        if (duz <= 0) {
            out.add("-1^SourceID: Not a valid DUZ");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("VA200", String.valueOf(duz))) {
            out.add("-1^SourceID: New Person not found at selected facility");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (begDate != null && !begDate.isEmpty() && !isValidFmDate(begDate)) {
            out.add("-1^BegDate: Beginning Date is not a valid date");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (endDate != null && !endDate.isEmpty() && !isValidFmDate(endDate)) {
            out.add("-1^EndDate: Ending Date is not a valid date");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String idType = extractParam(param, "IDTYPE");
        String assignAuth = extractParam(param, "ASSIGNAUTH");
        out.add("1^" + safe(sourceSystemId) + "^" + safe(sourceId) + "^" + safe(idType) + "^"
                + safe(assignAuth) + "^" + safe(begDate) + "^" + safe(endDate) + "^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- helpers ----
    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static int parseIntOrZero(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static boolean isValidFmDate(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            long v = Long.parseLong(s.trim());
            return v > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String extractFieldValue(String arr, String fieldName) {
        if (arr == null || arr.isEmpty()) {
            return null;
        }
        String[] lines = arr.split("\n");
        for (String line : lines) {
            String[] parts = line.split("\\^", -1);
            if (parts.length >= 3) {
                String fn = parts[1].trim();
                if (fn.equalsIgnoreCase(fieldName)) {
                    return parts[2];
                }
            }
        }
        return null;
    }

    private static String extractParam(String param, String key) {
        if (param == null || param.isEmpty()) {
            return "";
        }
        String[] lines = param.split("\n");
        for (String line : lines) {
            int idx = line.indexOf(key);
            if (idx >= 0) {
                String rest = line.substring(idx + key.length());
                rest = rest.replaceFirst("^[\\s=:^]+", "");
                return rest.trim();
            }
        }
        return "";
    }
}