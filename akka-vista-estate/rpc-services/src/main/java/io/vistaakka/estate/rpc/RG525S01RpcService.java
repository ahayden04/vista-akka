package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RG525S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RG";
    }

    @Override
    public int packageIen() {
        return 525;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "RG REMOTE HL7 TASK",
                "RG VIEW VISTA EXCEPTIONS",
                "RG REM ACTIVITY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "RG REMOTE HL7 TASK" -> remoteHl7Task(req, store);
            case "RG VIEW VISTA EXCEPTIONS" -> viewVistaExceptions(req, store);
            case "RG REM ACTIVITY" -> remActivity(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // TASK^RGMTRUN - return currently running HL7 tasks
    // MUMPS: D HFS^RGMTHFS("START^RGMTRUN") then M RETURN=^TMP("RGMTHFS",$J)
    // The START^RGMTRUN routine builds the display lines into ^TMP("RGMTHFS",$J).
    // We reconstruct the display from the TASKMAN globals (^%ZTSK / ^%ZTSCH).
    private VistaRpc.RpcResponse remoteHl7Task(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();

        String siteName = lookupSiteName(store);
        lines.add("Running HL7 Tasks at " + siteName + ":");
        lines.add("Date compiled: " + compiledDate(store));

        List<String> taskIens = store.orderIens("ZTSK");
        if (taskIens != null) {
            for (String ien : taskIens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("ZTSK", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                // ^%ZTSK(ien,0) = taskname^routine^...^status
                String taskName = VistaGlobalStore.pieceOf(zero, "^", 1);
                String routine = VistaGlobalStore.pieceOf(zero, "^", 2);
                if (taskName == null) {
                    taskName = "";
                }
                if (routine == null) {
                    routine = "";
                }
                // Only HL7 tasks (HLCSIN / HLCSOUT)
                if (!routine.contains("HLCSIN") && !routine.contains("HLCSOUT")) {
                    continue;
                }
                String desc;
                if (routine.contains("HLCSIN")) {
                    desc = "HL7 Incoming Filer.  No device.  VAH,ROU.";
                } else {
                    desc = "HL7 Outgoing Filer.  No device.  VAH,ROU.";
                }
                lines.add(ien + ": " + taskName + "^" + routine + ", " + desc);
                String from = VistaGlobalStore.pieceOf(zero, "^", 3);
                String by = VistaGlobalStore.pieceOf(zero, "^", 4);
                if (from == null) {
                    from = "";
                }
                if (by == null) {
                    by = "";
                }
                lines.add("      From " + from + ",  By " + by + ".  Started running " + from + ".");
                String job = VistaGlobalStore.pieceOf(zero, "^", 5);
                String updated = VistaGlobalStore.pieceOf(zero, "^", 6);
                if (job != null && !job.isEmpty()) {
                    lines.add("      Job #: " + job + "  Updated: " + safe(updated));
                }
                lines.add("-------------------------------------------------------------------------------");
            }
        }
        if (lines.size() <= 2) {
            lines.add("No HL7 tasks running");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String lookupSiteName(VistaGlobalStore store) {
        String v = store.get("DIC4", "1", "0");
        if (v == null || v.isEmpty()) {
            return "";
        }
        String p = VistaGlobalStore.pieceOf(v, "^", 1);
        return p == null ? "" : p;
    }

    private static String compiledDate(VistaGlobalStore store) {
        String v = store.get("DIC4", "1", "0");
        if (v == null || v.isEmpty()) {
            return "";
        }
        String p = VistaGlobalStore.pieceOf(v, "^", 4);
        return p == null ? "" : p;
    }

    // EN^RGRPC - view VistA exceptions for a patient in a date range
    private VistaRpc.RpcResponse viewVistaExceptions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ssn = req.arg(1);
        String dfn = req.arg(2);
        String brange = req.arg(3);
        String erange = req.arg(4);

        if (isBlank(icn) && isBlank(ssn) && isBlank(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not specified");
        }
        if (isBlank(brange)) {
            brange = "0";
        }
        if (isBlank(erange)) {
            erange = "0";
        }
        if (compareFm(brange, erange) > 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Beginning date is newer than End date");
        }
        if (isBlank(dfn)) {
            if (!isBlank(ssn)) {
                icn = lookupIcnBySsn(store, ssn);
            }
            if (!isBlank(icn)) {
                dfn = lookupDfnByIcn(store, icn);
            }
        }
        if (isBlank(dfn) || "-1".equals(dfn.trim())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Can't find Patient");
        }

        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("TIU8925");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String patient = store.piece("TIU8925", ien, "0", 1);
                if (patient == null || !patient.trim().equals(dfn.trim())) {
                    continue;
                }
                String date = store.piece("TIU8925", ien, "0", 2);
                if (!inRange(date, brange, erange)) {
                    continue;
                }
                String text = store.get("TIU8925", ien, "0");
                lines.add(ien + "^" + (text == null ? "" : text));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No Exceptions found in date range.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // EN^RGACTIV - HL7 message + exception activity for a patient
    private VistaRpc.RpcResponse remActivity(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ssn = req.arg(1);

        if (isBlank(icn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ICN NOT PASSED");
        }
        String dfn = lookupDfnByIcn(store, icn);
        if (isBlank(dfn) || "-1".equals(dfn.trim()) || parseIntSafe(dfn) < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Can't find Patient");
        }
        String site = lookupSite(store);

        List<String> lines = new ArrayList<>();

        // PIVOT - ADT/HL7 PIVOT (#391.71)
        List<String> pivotIens = store.orderIens("ORD10143");
        if (pivotIens != null) {
            for (String msg : pivotIens) {
                if (msg == null || msg.isEmpty()) {
                    continue;
                }
                String patient = store.piece("ORD10143", msg, "0", 1);
                if (patient == null || !patient.trim().equals(dfn.trim())) {
                    continue;
                }
                String f04 = store.piece("ORD10143", msg, "0", 4);
                String f01 = store.piece("ORD10143", msg, "0", 1);
                String f21 = store.piece("ORD10143", msg, "0", 21);
                String msgData = safe(f04) + "^" + safe(f01) + "^" + msg + "^" + safe(f21);
                lines.add(icn + "^" + site + "^PIVOT^" + msgData);
            }
        }

        // EXC - exception information
        List<String> excIens = store.orderIens("TIU89251");
        if (excIens != null) {
            for (String ien : excIens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String patient = store.piece("TIU89251", ien, "0", 1);
                if (patient == null || !patient.trim().equals(dfn.trim())) {
                    continue;
                }
                String text = store.get("TIU89251", ien, "0");
                lines.add(icn + "^" + site + "^EXC^" + safe(text));
            }
        }

        if (lines.isEmpty()) {
            lines.add("0^No activity found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String lookupIcnBySsn(VistaGlobalStore store, String ssn) {
        List<String> iens = store.orderIens("DPT");
        if (iens == null) {
            return "";
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String s = store.piece("DPT", ien, "0", 9);
            if (s != null && s.trim().equals(ssn.trim())) {
                String icn = store.get("DPT", ien, "991.01");
                if (icn != null && !icn.isEmpty()) {
                    return icn;
                }
            }
        }
        return "";
    }

    private static String lookupDfnByIcn(VistaGlobalStore store, String icn) {
        if (isBlank(icn)) {
            return "";
        }
        List<String> iens = store.orderIens("DPT");
        if (iens == null) {
            return "";
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String v = store.get("DPT", ien, "991.01");
            if (v != null && v.trim().equals(icn.trim())) {
                return ien;
            }
        }
        return "";
    }

    private static String lookupSite(VistaGlobalStore store) {
        String v = store.get("DIC4", "1", "0");
        if (v == null || v.isEmpty()) {
            return "";
        }
        String p = VistaGlobalStore.pieceOf(v, "^", 3);
        return p == null ? "" : p;
    }

    private static boolean inRange(String date, String brange, String erange) {
        if (isBlank(date)) {
            return false;
        }
        int d = parseIntSafe(date);
        int b = parseIntSafe(brange);
        int e = parseIntSafe(erange);
        if (b > 0 && d < b) {
            return false;
        }
        if (e > 0 && d > e) {
            return false;
        }
        return true;
    }

    private static int compareFm(String a, String b) {
        return Integer.compare(parseIntSafe(a), parseIntSafe(b));
    }

    private static int parseIntSafe(String s) {
        if (s == null) {
            return 0;
        }
        String t = s.trim();
        if (t.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(t);
        } catch (NumberFormatException ex) {
            return 0;
        }
    }

    private static boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}