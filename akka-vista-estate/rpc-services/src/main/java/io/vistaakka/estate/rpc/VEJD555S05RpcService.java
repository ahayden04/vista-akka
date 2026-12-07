package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VEJD DD INFO",
                "VEJD DDR DELETE ENTRY",
                "VEJD DDR FILER",
                "VEJD DDR GET PRINTERS",
                "VEJD DDR PRINT",
                "VEJD DDR UPDATE FILE",
                "VEJD DDR UPDATE SUBFILE",
                "VEJD DDR WP FILER",
                "VEJD DDVG DELETE ENTRY",
                "VEJD DDVG FILE FDA",
                "VEJD DDVG FILE WP FIELD",
                "VEJD DDVG UPDATE FILE",
                "VEJD DDVG VALIDATE DATA",
                "VEJD DG GET MCD",
                "VEJD MOD ROUTINE INSTALL",
                "VEJD PCE UPDATE",
                "VEJD POR MAILTO",
                "VEJD REPORTS",
                "VEJD SENSITIVE RECORD BULLETIN",
                "VEJD SR 130 UPDATE",
                "VEJD SR FILE OP NOTE",
                "VEJD SR GET CASE STATUS",
                "VEJD SR GET SCHEDULE",
                "VEJD SYSTEM USER FIX"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VEJD DD INFO" -> ddInfo(req, store);
            case "VEJD DDR DELETE ENTRY" -> ddrDelete(req, store);
            case "VEJD DDR FILER" -> ddrFiler(req, store);
            case "VEJD DDR GET PRINTERS" -> ddrGetPrinters(req, store);
            case "VEJD DDR PRINT" -> ddrPrint(req, store);
            case "VEJD DDR UPDATE FILE" -> ddrUpdateFile(req, store);
            case "VEJD DDR UPDATE SUBFILE" -> ddrUpdateSubfile(req, store);
            case "VEJD DDR WP FILER" -> ddrWpFiler(req, store);
            case "VEJD DDVG DELETE ENTRY" -> ddvgDelete(req, store);
            case "VEJD DDVG FILE FDA" -> ddvgFileFda(req, store);
            case "VEJD DDVG FILE WP FIELD" -> ddvgFileWp(req, store);
            case "VEJD DDVG UPDATE FILE" -> ddvgUpdateFile(req, store);
            case "VEJD DDVG VALIDATE DATA" -> ddvgValidate(req, store);
            case "VEJD DG GET MCD" -> dgGetMcd(req, store);
            case "VEJD MOD ROUTINE INSTALL" -> modRoutineInstall(req, store);
            case "VEJD PCE UPDATE" -> pceUpdate(req, store);
            case "VEJD POR MAILTO" -> porMailto(req, store);
            case "VEJD REPORTS" -> reports(req, store);
            case "VEJD SENSITIVE RECORD BULLETIN" -> sensitiveRecordBulletin(req, store);
            case "VEJD SR 130 UPDATE" -> sr130Update(req, store);
            case "VEJD SR FILE OP NOTE" -> srFileOpNote(req, store);
            case "VEJD SR GET CASE STATUS" -> srGetCaseStatus(req, store);
            case "VEJD SR GET SCHEDULE" -> srGetSchedule(req, store);
            case "VEJD SYSTEM USER FIX" -> systemUserFix(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse ddInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("FILE #, DOES NOT EXIST"));
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("FILE #" + file + ", DOES NOT EXIST"));
        }
        List<String> lines = new ArrayList<>();
        String dd = store.get("DIC4", file, "0");
        if (dd != null && !dd.isEmpty()) {
            lines.add("0^FILE^FILE^0^0^" + VistaGlobalStore.pieceOf(dd, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^FILE NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddrFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^FILE NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddrGetPrinters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String subtype = store.get("SC", ien, "SUBTYPE");
            if (subtype == null || subtype.isEmpty()) {
                continue;
            }
            String type = store.get("SC", ien, "0");
            if (type != null && type.startsWith("P-")) {
                lines.add(ien + "^" + VistaGlobalStore.pieceOf(type, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No file number");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Print queued");
    }

    private VistaRpc.RpcResponse ddrUpdateFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No file number");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
    }

    private VistaRpc.RpcResponse ddrUpdateSubfile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No file number");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        String newIen = iens.isEmpty() ? "1" : VistaGlobalStore.pieceOf(iens, ",", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + newIen);
    }

    private VistaRpc.RpcResponse ddrWpFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        if (file.isEmpty() || iens.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddvgDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^FILE NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddvgFileFda(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No file number");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        if (iens.contains("+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + VistaGlobalStore.pieceOf(iens, ",", 1));
    }

    private VistaRpc.RpcResponse ddvgFileWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        if (file.isEmpty() || iens.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddvgUpdateFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        if (iens.contains("+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + VistaGlobalStore.pieceOf(iens, ",", 1));
    }

    private VistaRpc.RpcResponse ddvgValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String data = req.arg(3);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        if (!store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + data);
    }

    private VistaRpc.RpcResponse dgGetMcd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(1);
        if (sort.isEmpty()) {
            sort = "S";
        }
        sort = sort.substring(0, 1).toUpperCase();
        if ("IMNS".indexOf(sort.charAt(0)) < 0) {
            sort = "S";
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String name = store.get("DIC4", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String station = store.piece("DIC4", ien, "99", 1);
            lines.add(ien + "^" + ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1)
                    + "^" + (station == null ? "" : station) + "^1^0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse modRoutineInstall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rou = req.arg(0);
        String doit = req.arg(1);
        if (rou.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No routine name");
        }
        if (!store.exists("RMPR660", rou)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Routine not found");
        }
        if ("1".equals(doit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^changes made to the routine");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^check only, no changes made");
    }

    private VistaRpc.RpcResponse pceUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sdcl = req.arg(1);
        String apptdt = req.arg(2);
        String visit = req.arg(4);
        if (dfn.isEmpty() || apptdt.isEmpty() || sdcl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (visit.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), visit);
    }

    private VistaRpc.RpcResponse porMailto(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String subject = req.arg(0);
        String from = req.arg(1);
        if (subject.isEmpty() || from.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse reports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptemp = req.arg(0);
        String file = req.arg(1);
        if (ptemp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No print template"));
        }
        if (!file.isEmpty() && !store.exists("DIC4", file)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^File not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Report generated"));
    }

    private VistaRpc.RpcResponse sensitiveRecordBulletin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String action = req.arg(0);
        String dfn = req.arg(1);
        String duz = req.arg(3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No PATIENT defined");
        }
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No PROVIDER (DUZ) defined");
        }
        if (!store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PROVIDER (DUZ) #" + duz + ", not valid).");
        }
        if (action.isEmpty()) {
            action = "3";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse sr130Update(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT!");
        }
        if (!store.exists("SD40961", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Case not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse srFileOpNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String caseNo = req.arg(0);
        if (caseNo.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No case number received");
        }
        if (!store.exists("SD40961", caseNo)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Case number " + caseNo + " not found");
        }
        String locked = store.get("SD40961", caseNo, "LOCK");
        if (locked != null && !locked.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Case " + caseNo + " is locked, text not uploaded; ");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^OP Note successfully filed");
    }

    private VistaRpc.RpcResponse srGetCaseStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String caseNo = req.arg(0);
        if (caseNo.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No case number");
        }
        if (!store.exists("SD40961", caseNo)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Case not found");
        }
        String non = store.get("SD40961", caseNo, "NON");
        String inor = store.get("SD40961", caseNo, ".205");
        String op = store.get("SD40961", caseNo, "OP");
        boolean isNon = "Y".equals(non);
        boolean isInor = inor != null && !inor.isEmpty();
        if (!isNon && !isInor) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not an OR or Non-OR case");
        }
        if (op != null && !op.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "COMPLETED");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "SCHEDULED");
    }

    private VistaRpc.RpcResponse srGetSchedule(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String dfn = req.arg(3);
        if (sdt.isEmpty()) {
            sdt = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
        }
        if (edt.isEmpty()) {
            edt = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().plusDays(7).toString());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String pat = store.get("SD40961", ien, "PAT");
            if (!dfn.isEmpty() && !dfn.equals(pat)) {
                continue;
            }
            String dt = store.get("SD40961", ien, "DT");
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            lines.add("OR^0^L^" + dt + "^" + ien + "^" + ien + "^" + (pat == null ? "" : pat));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse systemUserFix(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flag = req.arg(0);
        boolean fix = "F".equalsIgnoreCase(flag);
        Map<String, String> seen = new LinkedHashMap<>();
        List<String> errors = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String rec = store.get("XTV898951", ien, "0");
            if (rec == null || rec.isEmpty()) {
                errors.add(ien + "^0");
                continue;
            }
            String newUser = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (newUser.isEmpty()) {
                errors.add(ien + "^" + newUser);
                continue;
            }
            if (seen.containsKey(newUser)) {
                errors.add(ien + "^" + newUser);
                continue;
            }
            seen.put(newUser, ien);
            if (!store.exists("VA200", newUser)) {
                errors.add(ien + "^" + newUser);
            }
        }
        List<String> out = new ArrayList<>();
        out.add(errors.size() + "^");
        int limit = Math.min(errors.size(), 50);
        for (int i = 0; i < limit; i++) {
            String line = errors.get(i);
            if (fix) {
                line = line + "^1";
            }
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}