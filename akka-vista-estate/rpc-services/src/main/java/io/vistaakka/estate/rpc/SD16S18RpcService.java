package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S18RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SC PAT ENROLL CLN",
                "SC PATIENT LOOKUP",
                "SC PRTP",
                "SC USER CLASS STATUS",
                "SCMC BLD POS PAT LIST",
                "SCMC BLD REASSIGN PAT LIST",
                "SCMC DIS TEAM POS",
                "SCMC FILE PAT POS REASGN",
                "SCMC LISTER",
                "SCMC PCDETAIL",
                "SCMC PCMM CHECK FTEE",
                "SCMC ROLE",
                "SCRP QUERY VALIDATE",
                "SCRP REPORT PRINT",
                "SD APPOINTMENT CHECK",
                "SD APPOINTMENT CHECK-IN",
                "SD APPOINTMENT CHECK-OUT",
                "SD APPOINTMENT MAKE",
                "SD APPOINTMENT MAKE UNSCH",
                "SD APPOINTMENT NOSHOW",
                "SD EWL LIST",
                "SD GET PATIENT APPOINTMENTS",
                "SD W/L CURRENT STATUS(409.3)",
                "SD W/L DISPOSITION(409.3)"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SC PAT ENROLL CLN" -> scPatEnrollCln(req, store);
            case "SC PATIENT LOOKUP" -> scPatientLookup(req, store);
            case "SC PRTP" -> scPrtp(req, store);
            case "SC USER CLASS STATUS" -> scUserClassStatus(req, store);
            case "SCMC BLD POS PAT LIST" -> scmcBldPosPatList(req, store);
            case "SCMC BLD REASSIGN PAT LIST" -> scmcBldReassignPatList(req, store);
            case "SCMC DIS TEAM POS" -> scmcDisTeamPos(req, store);
            case "SCMC FILE PAT POS REASGN" -> scmcFilePatPosReasgn(req, store);
            case "SCMC LISTER" -> scmcLister(req, store);
            case "SCMC PCDETAIL" -> scmcPcDetail(req, store);
            case "SCMC PCMM CHECK FTEE" -> scmcPcmmCheckFtee(req, store);
            case "SCMC ROLE" -> scmcRole(req, store);
            case "SCRP QUERY VALIDATE" -> scrpQueryValidate(req, store);
            case "SCRP REPORT PRINT" -> scrpReportPrint(req, store);
            case "SD APPOINTMENT CHECK" -> sdAppointmentCheck(req, store);
            case "SD APPOINTMENT CHECK-IN" -> sdAppointmentCheckIn(req, store);
            case "SD APPOINTMENT CHECK-OUT" -> sdAppointmentCheckOut(req, store);
            case "SD APPOINTMENT MAKE" -> sdAppointmentMake(req, store);
            case "SD APPOINTMENT MAKE UNSCH" -> sdAppointmentMakeUnsch(req, store);
            case "SD APPOINTMENT NOSHOW" -> sdAppointmentNoShow(req, store);
            case "SD EWL LIST" -> sdEwlList(req, store);
            case "SD GET PATIENT APPOINTMENTS" -> sdGetPatientAppointments(req, store);
            case "SD W/L CURRENT STATUS(409.3)" -> sdWlCurrentStatus(req, store);
            case "SD W/L DISPOSITION(409.3)" -> sdWlDisposition(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse scPatEnrollCln(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        if (dfn.isEmpty() || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String enrolled = store.get("DPT", dfn, "DE");
        if (enrolled != null && !enrolled.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse scPatientLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        if (value.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> matches = store.searchByNamePrefix("DPT", value, 300);
        List<String> out = new ArrayList<>();
        for (String dfn : matches) {
            String name = store.get("DPT", dfn, "0");
            String dob = store.get("DPT", dfn, ".03");
            String ssn = store.get("DPT", dfn, ".09");
            String dod = store.get("DPT", dfn, ".351");
            String dobFmt = VistaGlobalStore.formatFmDate(dob);
            String ssnFmt = formatSsn(ssn);
            String pid = ssnFmt;
            out.add(dfn + "^" + safe(name) + "^" + safe(dobFmt) + "^" + safe(pid) + "^" + safe(dod));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String formatSsn(String ssn) {
        if (ssn == null || ssn.length() < 9) {
            return safe(ssn);
        }
        return ssn.substring(0, 3) + "-" + ssn.substring(3, 5) + "-" + ssn.substring(5, 9);
    }

    private VistaRpc.RpcResponse scPrtp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || "0".equals(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pos = store.get("SC", ien, "0");
        if (pos == null || pos.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String staff = VistaGlobalStore.pieceOf(pos, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), safe(staff));
    }

    private VistaRpc.RpcResponse scUserClassStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pcmm = store.get("SD40961", val, "PCMM");
        if (pcmm == null || pcmm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse scmcBldPosPatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pos = req.arg(0);
        if (pos.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> patients = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        for (String dfn : patients) {
            String node = store.get("SC", dfn, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scmcBldReassignPatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (val.contains("Start")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String dfn = VistaGlobalStore.pieceOf(val, "^", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse scmcDisTeamPos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String tmasgn = req.arg(1);
        if (dfn.isEmpty() || tmasgn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse scmcFilePatPosReasgn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String posTo = req.arg(0);
        String posFrom = req.arg(1);
        if (posTo.isEmpty() && posFrom.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scmcLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scmcPcDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        String name = store.get("DPT", dfn, "0");
        out.add(dfn + "^" + safe(VistaGlobalStore.pieceOf(name, "^", 1)));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scmcPcmmCheckFtee(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String paien = req.arg(0);
        if (paien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String fteeStr = VistaGlobalStore.pieceOf(paien, "^", 2);
        if (fteeStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        double ftee;
        try {
            ftee = Double.parseDouble(fteeStr.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99.1");
        }
        if (ftee < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99.1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ftee));
    }

    private VistaRpc.RpcResponse scmcRole(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        if (info.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String roleStr = VistaGlobalStore.pieceOf(info, "^", 1);
        String tpStr = VistaGlobalStore.pieceOf(info, "^", 2);
        if (roleStr.isEmpty() || tpStr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String roleNode = store.get("SD40961", roleStr, "0");
        String roleVal = roleNode == null ? "0" : VistaGlobalStore.pieceOf(roleNode, "^", 3);
        List<String> out = new ArrayList<>();
        out.add(roleVal + "^0^0^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scrpQueryValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qdef = req.arg(0);
        String mode = req.arg(1);
        if (qdef.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Query definition is empty"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scrpReportPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String printer = req.arg(0);
        String qdef = req.arg(3);
        if (qdef.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Query definition is empty"));
        }
        if (printer.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Printer not specified"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        String dfn = req.arg(1);
        String date = req.arg(2);
        if (clinic.isEmpty() || dfn.isEmpty() || date.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentCheckIn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        String clinic = req.arg(2);
        if (dfn.isEmpty() || date.isEmpty() || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentCheckOut(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentMake(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String appDate = req.arg(2);
        if (dfn.isEmpty() || clinic.isEmpty() || appDate.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentMakeUnsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        if (dfn.isEmpty() || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdAppointmentNoShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse sdEwlList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdGetPatientAppointments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdWlCurrentStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String node = store.get("SD40961", "23", "0");
        if (node != null && !node.isEmpty()) {
            out.add("23^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sdWlDisposition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String node = store.get("SD40961", "21", "0");
        if (node != null && !node.isEmpty()) {
            out.add("21^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}