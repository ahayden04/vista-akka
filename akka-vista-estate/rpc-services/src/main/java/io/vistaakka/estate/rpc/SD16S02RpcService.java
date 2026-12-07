package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S02RpcService implements VistaRpcService {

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
                "SCMC PATIENT INFO",
                "SCMC POSITION PC CHECK",
                "SCMC PRECEPTOR MOVE - LIST",
                "SCRP DEFINITION GETRECORD",
                "SCRP QUERY CHECK NAME",
                "SCRP QUERY GETRECORD",
                "SCTM AUTOLINK GETLINK",
                "SCTM AUTOLINK SETRECORD",
                "SD APPOINTMENT LIST BY NAME",
                "SD EWL DETAIL",
                "SD EWL DISPOSITION",
                "SD GET CLINIC DETAILS",
                "SD GET CLINICS BY NAME",
                "SD GET SCHDULING REQUEST TYPES",
                "SD LIST CANCELLATION REASONS",
                "SD NO PATIENT CSLT LOOKUP",
                "SD PATIENT ADMISSIONS",
                "SD PATIENT NEAR LIST",
                "SD PROVIDER TO CLINICS",
                "SD RECALL FACILITY LIST",
                "SD RECALL LIST BY PATIENT",
                "SD REMOVE FROM EWL",
                "SD VALID CLINIC STOP CODE",
                "SD VALID STOP CODE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "SCMC PATIENT INFO" -> patientInfo(req, store);
            case "SCMC POSITION PC CHECK" -> posCheck(req, store);
            case "SCMC PRECEPTOR MOVE - LIST" -> listPrec(req, store);
            case "SCRP DEFINITION GETRECORD" -> defGetRecord(req, store);
            case "SCRP QUERY CHECK NAME" -> queryCheckName(req, store);
            case "SCRP QUERY GETRECORD" -> queryGetRecord(req, store);
            case "SCTM AUTOLINK GETLINK" -> autolinkGetLink(req, store);
            case "SCTM AUTOLINK SETRECORD" -> autolinkSetRecord(req, store);
            case "SD APPOINTMENT LIST BY NAME" -> apptListByName(req, store);
            case "SD EWL DETAIL" -> ewlDetail(req, store);
            case "SD EWL DISPOSITION" -> ewlDisposition(req, store);
            case "SD GET CLINIC DETAILS" -> getClinicDetails(req, store);
            case "SD GET CLINICS BY NAME" -> getClinicsByName(req, store);
            case "SD GET SCHDULING REQUEST TYPES" -> getRequestTypes(req, store);
            case "SD LIST CANCELLATION REASONS" -> listCancelReasons(req, store);
            case "SD NO PATIENT CSLT LOOKUP" -> csltNoPatient(req, store);
            case "SD PATIENT ADMISSIONS" -> patientAdmissions(req, store);
            case "SD PATIENT NEAR LIST" -> patientNearList(req, store);
            case "SD PROVIDER TO CLINICS" -> providerToClinics(req, store);
            case "SD RECALL FACILITY LIST" -> recallFacility(req, store);
            case "SD RECALL LIST BY PATIENT" -> recallByPatient(req, store);
            case "SD REMOVE FROM EWL" -> removeFromEwl(req, store);
            case "SD VALID CLINIC STOP CODE" -> validClinicStop(req, store);
            case "SD VALID STOP CODE" -> validStopCode(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse patientInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing DFN parameter");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient was not found.");
        }
        String name = store.get("DPT", dfn, "0");
        String ssn = VistaGlobalStore.pieceOf(name, "^", 9);
        String dob = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(name, "^", 3));
        String sex = VistaGlobalStore.pieceOf(name, "^", 2);
        String icn = store.get("DPT", dfn, "991");
        String out = dfn + "^" + VistaGlobalStore.pieceOf(name, "^", 1) + "^" + ssn + "^" + dob
                + "^^" + sex + "^^^^^^^" + "^" + (icn == null ? "" : icn);
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse posCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        String stdPos = VistaGlobalStore.pieceOf(info, "^", 3);
        if (stdPos.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Role Must be Entered");
        }
        String pcFlag = store.piece("DIC42", stdPos, "0", 3);
        if (!VistaGlobalStore.pieceOf(info, "^", 2).isEmpty() && "0".equals(pcFlag)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^This Role cannot provide Primary Care");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse listPrec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String posIen = req.arg(0);
        if (posIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        String posName = store.get("SC", posIen, "0");
        out.add(posIen + "^" + VistaGlobalStore.pieceOf(posName, "^", 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse defGetRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpt = req.arg(0);
        if (rpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("ORD10143", rpt, "0");
        if (zero != null) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse queryCheckName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qname = req.arg(0);
        String user = req.arg(1);
        if (qname.isEmpty() || user.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String zero = store.get("ORD10098", ien, "0");
            if (zero != null && qname.equalsIgnoreCase(VistaGlobalStore.pieceOf(zero, "^", 1))) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of(ien));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    private VistaRpc.RpcResponse queryGetRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qry = req.arg(0);
        if (qry.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("ORD10098", qry, "0");
        if (zero != null) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse autolinkGetLink(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String ien = req.arg(1);
        if (type.isEmpty() || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No links found."));
        }
        List<String> out = new ArrayList<>();
        List<String> teams = store.orderIens("SC");
        for (String team : teams) {
            String zero = store.get("SC", team, "0");
            if (zero != null && ien.equals(VistaGlobalStore.pieceOf(zero, "^", 1))) {
                out.add(VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        if (out.isEmpty()) {
            out.add("No links found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse autolinkSetRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(1);
        if (team.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Team is required");
        }
        if (!store.exists("SC", team)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Team not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse apptListByName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        List<String> matches = store.searchByNamePrefix("DPT", search, 50);
        List<String> out = new ArrayList<>();
        for (String dfn : matches) {
            String zero = store.get("DPT", dfn, "0");
            out.add(dfn + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ewlDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        String zero = store.get("SD40961", ien, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(zero));
    }

    private VistaRpc.RpcResponse ewlDisposition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ien = req.arg(1);
        String disp = req.arg(2);
        if (dfn.isEmpty() || ien.isEmpty() || disp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing required parameters");
        }
        if (!store.exists("SD40961", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^EWL entry not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getClinicDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        String zero = store.get("SC", clinic, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(zero));
    }

    private VistaRpc.RpcResponse getClinicsByName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        List<String> matches = store.searchByNamePrefix("SC", search, 50);
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String zero = store.get("SC", ien, "0");
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getRequestTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC42")) {
            String zero = store.get("DIC42", ien, "0");
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listCancelReasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC42")) {
            String zero = store.get("DIC42", ien, "0");
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse csltNoPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String serv = req.arg(2);
        String status = req.arg(3);
        String prov = req.arg(4);
        if (prov.isEmpty() && (serv.isEmpty() || "0".equals(serv))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Service not selected"));
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Status not selected"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String zero = store.get("GMR1208", ien, "0");
            if (zero != null) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientAdmissions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN Missing"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Not a patient at this facility"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String zero = store.get("DPT", ien, "0");
            if (zero != null && dfn.equals(VistaGlobalStore.pieceOf(zero, "^", 1))) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        if (out.isEmpty()) {
            out.add("0^No admissions");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientNearList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^DFN IS NOT DEFINED"));
        }
        String zero = store.get("DPT", dfn, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Patient not on the NEAR List"));
        }
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(zero, "^", 9);
        String elig = store.get("DPT", dfn, "361");
        String phone = store.get("DPT", dfn, ".131");
        String cell = store.piece("DPT", dfn, ".13", 4);
        String out = dfn + "^" + name + "^" + ssn + "^" + (elig == null ? "" : elig)
                + "^^" + (phone == null ? "" : phone) + "^" + (cell == null ? "" : cell) + "^^";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(out));
    }

    private VistaRpc.RpcResponse providerToClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String provider = req.arg(0);
        if (provider.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Provider IEN is required."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String zero = store.get("SC", ien, "0");
            if (zero == null) {
                continue;
            }
            if (!"C".equals(VistaGlobalStore.pieceOf(zero, "^", 3))) {
                continue;
            }
            String prov = store.piece("SC", ien, "PR", 1);
            if (provider.equals(prov)) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        if (out.isEmpty()) {
            out.add("1^Provider is not assigned to any clinics.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse recallFacility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String zero = store.get("SD40961", ien, "0");
            if (zero != null) {
                out.add(zero);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse recallByPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^DFN HAS TO BE SUPPLIED"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String zero = store.get("SD40961", ien, "0");
            if (zero != null && dfn.equals(VistaGlobalStore.pieceOf(zero, "^", 1))) {
                out.add(zero);
            }
        }
        if (out.isEmpty()) {
            out.add("1^RECALL LIST EMPTY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse removeFromEwl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ewlIen = req.arg(1);
        String disp = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN is required"));
        }
        if (ewlIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^SDWLIEN is required"));
        }
        if (!store.exists("SD40961", ewlIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Patient not on EWL"));
        }
        if (disp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Disposition is required"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse validClinicStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cln = req.arg(0);
        if (cln.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic not specified"));
        }
        String zero = store.get("SC", cln, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid clinic"));
        }
        String stop = VistaGlobalStore.pieceOf(zero, "^", 7);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + stop));
    }

    private VistaRpc.RpcResponse validStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Stop code not specified"));
        }
        String zero = store.get("DIC42", sc, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid stop code"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + VistaGlobalStore.pieceOf(zero, "^", 1)));
    }
}