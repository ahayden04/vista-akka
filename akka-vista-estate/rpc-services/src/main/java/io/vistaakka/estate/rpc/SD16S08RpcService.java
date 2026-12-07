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

public final class SD16S08RpcService implements VistaRpcService {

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
                "SDES GET ALL CLINIC HASHES",
                "SDES GET APPT BY APPT IEN",
                "SDES GET APPT BY REQ/APPT TYP2",
                "SDES GET APPT CHECK-IN STEP 2",
                "SDES GET APPT CHECK-IN STEPS 2",
                "SDES GET APPT REQ BY IEN",
                "SDES GET APPT REQ BY PAT ALL",
                "SDES GET APPT REQ BY PAT OPEN",
                "SDES GET APPT REQ BY PATIENT",
                "SDES GET APPT REQ BY TYPE VET",
                "SDES GET APPT REQ LIST BY DFN",
                "SDES GET APPT REQS BY IENS2",
                "SDES GET APPT TYPES",
                "SDES GET APPTREQ BY INST",
                "SDES GET APPTREQ BY INST2",
                "SDES GET APPTS BY CLIN IEN 3",
                "SDES GET APPTS BY CLIN LIST2",
                "SDES GET APPTS BY CLINIEN LIST",
                "SDES GET APPTS BY IENS2",
                "SDES GET APPTS BY PATIENT DFN3",
                "SDES GET APPTS BY RESOURCE",
                "SDES GET AVAIL BY STOP CODE",
                "SDES GET CANCMTS",
                "SDES GET CHECK-IN STEP");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES GET ALL CLINIC HASHES" -> getAllClinicHashes(req, store);
            case "SDES GET APPT BY APPT IEN" -> getApptByApptIen(req, store);
            case "SDES GET APPT BY REQ/APPT TYP2" -> getApptByReqApptTyp(req, store);
            case "SDES GET APPT CHECK-IN STEP 2" -> getApptCheckInStep(req, store);
            case "SDES GET APPT CHECK-IN STEPS 2" -> getApptCheckInSteps(req, store);
            case "SDES GET APPT REQ BY IEN" -> getApptReqByIen(req, store);
            case "SDES GET APPT REQ BY PAT ALL" -> getApptReqByPatAll(req, store);
            case "SDES GET APPT REQ BY PAT OPEN" -> getApptReqByPatOpen(req, store);
            case "SDES GET APPT REQ BY PATIENT" -> getApptReqByPatient(req, store);
            case "SDES GET APPT REQ BY TYPE VET" -> getApptReqByTypeVet(req, store);
            case "SDES GET APPT REQ LIST BY DFN" -> getApptReqListByDfn(req, store);
            case "SDES GET APPT REQS BY IENS2" -> getApptReqsByIens2(req, store);
            case "SDES GET APPT TYPES" -> getApptTypes(req, store);
            case "SDES GET APPTREQ BY INST" -> getApptReqByInst(req, store);
            case "SDES GET APPTREQ BY INST2" -> getApptReqByInst2(req, store);
            case "SDES GET APPTS BY CLIN IEN 3" -> getApptsByClinIen3(req, store);
            case "SDES GET APPTS BY CLIN LIST2" -> getApptsByClinList2(req, store);
            case "SDES GET APPTS BY CLINIEN LIST" -> getApptsByClinIenList(req, store);
            case "SDES GET APPTS BY IENS2" -> getApptsByIens2(req, store);
            case "SDES GET APPTS BY PATIENT DFN3" -> getApptsByPatientDfn3(req, store);
            case "SDES GET APPTS BY RESOURCE" -> getApptsByResource(req, store);
            case "SDES GET AVAIL BY STOP CODE" -> getAvailByStopCode(req, store);
            case "SDES GET CANCMTS" -> getCancmts(req, store);
            case "SDES GET CHECK-IN STEP" -> getCheckInStep(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // SDES GET ALL CLINIC HASHES
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getAllClinicHashes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String isoDate = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!isoDate.isEmpty() && !isoDate.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
            lines.add("{\"Error\":[\"Invalid ISO 8601 Format.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String hash = store.get("SD40961", ien, "HASH");
            if (hash == null || hash.isEmpty()) {
                continue;
            }
            lines.add("{\"ClinicIEN\":\"" + ien + "\",\"Hash\":\"" + hash + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"ClinicHash\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT BY APPT IEN  (GETAPPTBYIEN^SDESGETAPPTRPCS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptByApptIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (apptIen.isEmpty() || !isNumeric(apptIen)) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[\"Invalid Appointment IEN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("SD40961", apptIen)) {
            lines.add("{\"Appointment\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String dfn = store.get("SD40961", apptIen, "DFN");
        String dt = store.get("SD40961", apptIen, "DATE");
        lines.add("{\"AppointmentIEN\":\"" + apptIen + "\",\"DFN\":\"" + safe(dfn)
                + "\",\"Date\":\"" + safe(dt) + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT BY REQ/APPT TYP2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptByReqApptTyp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String reqType = req.arg(1);
        String eas = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (reqType.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[\"Missing Appointment type.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (reqIen.isEmpty() || !isNumeric(reqIen)) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[\"Invalid Request IEN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String type = store.get("SD40961", reqIen, "TYPE");
        if (type == null || type.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("{\"RequestIEN\":\"" + reqIen + "\",\"Type\":\"" + type + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT CHECK-IN STEP 2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptCheckInStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String status = req.arg(1);
        String eas = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (status.isEmpty()) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"No status sent.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (ien.isEmpty() || !isNumeric(ien)) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"Invalid Appointment IEN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String step = store.get("SD40961", ien, "STEP");
        if (step == null || step.isEmpty() || !status.equals(step)) {
            lines.add("{\"ApptCheckInSteps\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"Status\":\"" + step + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT CHECK-IN STEPS 2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptCheckInSteps(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (ien.isEmpty() || !isNumeric(ien)) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"Invalid Appointment IEN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String steps = store.get("SD40961", ien, "STEPS");
        if (steps == null || steps.isEmpty()) {
            lines.add("{\"ApptCheckInSteps\":[\"\"],\"Error\":[\"No statuses available.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"Steps\":\"" + steps + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ BY IEN  (GETREQBYREQIEN^SDES)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (reqIen.isEmpty() || !isNumeric(reqIen)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid Request IEN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("SD40961", reqIen)) {
            lines.add("{\"Request\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String dfn = store.get("SD40961", reqIen, "DFN");
        String status = store.get("SD40961", reqIen, "STATUS");
        lines.add("{\"RequestIEN\":\"" + reqIen + "\",\"DFN\":\"" + safe(dfn)
                + "\",\"Status\":\"" + safe(status) + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ BY PAT ALL  (GETREQSBYDFNALL^SDES2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByPatAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String eas = req.arg(1);
        String startDate = req.arg(2);
        String endDate = req.arg(3);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid Patient DFN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            if (!dfn.equals(rdfn)) {
                continue;
            }
            String dt = store.get("SD40961", ien, "DATE");
            if (!startDate.isEmpty() && dt != null && dt.compareTo(startDate) < 0) {
                continue;
            }
            if (!endDate.isEmpty() && dt != null && dt.compareTo(endDate) > 0) {
                continue;
            }
            lines.add("{\"RequestIEN\":\"" + ien + "\",\"Date\":\"" + safe(dt) + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ BY PAT OPEN
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByPatOpen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid Patient DFN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            String status = store.get("SD40961", ien, "STATUS");
            if (dfn.equals(rdfn) && "O".equals(status)) {
                lines.add("{\"RequestIEN\":\"" + ien + "\",\"Status\":\"O\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ BY PATIENT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid Patient DFN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            if (dfn.equals(rdfn)) {
                lines.add("{\"RequestIEN\":\"" + ien + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ BY TYPE VET
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByTypeVet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String eas = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int count = 0;
        for (String ien : store.orderIens("SD40961")) {
            if (count >= 200) {
                break;
            }
            String type = store.get("SD40961", ien, "TYPE");
            String status = store.get("SD40961", ien, "STATUS");
            if ("VETERAN".equals(type) && !"C".equals(status)) {
                count++;
                lines.add("{\"RequestIEN\":\"" + ien + "\",\"Type\":\"VETERAN\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQ LIST BY DFN
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqListByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid Patient DFN.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"Request\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            String status = store.get("SD40961", ien, "STATUS");
            if (dfn.equals(rdfn) && !"C".equals(status)) {
                lines.add("{\"RequestIEN\":\"" + ien + "\",\"Type\":\"APPTREQ\"}");
            }
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            if (dfn.equals(rdfn)) {
                lines.add("{\"RecallIEN\":\"" + ien + "\",\"Type\":\"RECALL\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT REQS BY IENS2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqsByIens2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String easAuditId = req.arg(0);
        String reqIens = req.arg(1);
        String easNums = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (reqIens == null || reqIens.isEmpty()) {
            lines.add("{}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] iens = reqIens.split("\\^");
        String[] eases = easNums == null ? new String[0] : easNums.split("\\^");
        int seq = 0;
        for (String ien : iens) {
            seq++;
            if (seq > 50) {
                lines.add("{\"Error\":[\"Too many requests (max 50)\"]}");
                break;
            }
            if (ien.isEmpty() || !isNumeric(ien)) {
                lines.add("{\"Error\":[\"Invalid Request IEN: " + ien + "\"]}");
                continue;
            }
            String eas = seq - 1 < eases.length ? eases[seq - 1] : "";
            if (!eas.isEmpty() && !isNumeric(eas)) {
                lines.add("{\"Error\":[\"Invalid EAS for IEN: " + ien + "\"]}");
                continue;
            }
            if (store.exists("SD40961", ien)) {
                lines.add("{\"RequestIEN\":\"" + ien + "\",\"AuditId\":\"" + safe(easAuditId) + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPT TYPES
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("{\"AppointmentTypes\":[\"COMPENSATION & PENSION\",\"CLASS II DENTAL\",\"ORGAN DONORS\","
                + "\"EMPLOYEE\",\"PRIMA FACIA\",\"RESEARCH\",\"COLLATERAL OF VET.\",\"SHARING AGREEMENT\","
                + "\"REGULAR\",\"SERVICE CONNECTED\",\"HUD\\/VASH\",\"ALLIED VETERAN\",\"REGISTRY EXAM\"]}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTREQ BY INST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByInst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inst = req.arg(0);
        String year = req.arg(1);
        String eas = req.arg(2);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (inst.isEmpty() || !isNumeric(inst)) {
            errs.add("\"Missing Institution ID.\"");
        }
        if (year.isEmpty() || !isNumeric(year)) {
            errs.add("\"Missing Year.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rinst = store.get("SD40961", ien, "INST");
            String status = store.get("SD40961", ien, "STATUS");
            String dt = store.get("SD40961", ien, "DATE");
            if (!inst.equals(rinst) || "C".equals(status) || dt == null || dt.isEmpty()) {
                continue;
            }
            if (!dt.startsWith(year)) {
                continue;
            }
            lines.add("{\"RequestIEN\":\"" + ien + "\",\"Date\":\"" + dt + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTREQ BY INST2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByInst2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inst = req.arg(0);
        String year = req.arg(1);
        String eas = req.arg(2);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (inst.isEmpty() || !isNumeric(inst)) {
            errs.add("\"Missing Institution ID.\"");
        }
        if (year.isEmpty() || !isNumeric(year)) {
            errs.add("\"Missing Year.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int count = 0;
        for (String ien : store.orderIens("SD40961")) {
            if (count >= 100) {
                break;
            }
            String rinst = store.get("SD40961", ien, "INST");
            String status = store.get("SD40961", ien, "STATUS");
            String dt = store.get("SD40961", ien, "DATE");
            if (!inst.equals(rinst) || "C".equals(status) || dt == null || dt.isEmpty()) {
                continue;
            }
            if (!dt.startsWith(year)) {
                continue;
            }
            count++;
            lines.add("{\"RequestIEN\":\"" + ien + "\",\"Date\":\"" + dt + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY CLIN IEN 3  (BYCLINIEN^SDESGETAPPTRPCS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByClinIen3(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinIen = req.arg(0);
        String begin = req.arg(1);
        String end = req.arg(2);
        String eas = req.arg(3);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (clinIen.isEmpty() || !isNumeric(clinIen)) {
            errs.add("\"Invalid Clinic ID.\"");
        }
        if (begin.isEmpty()) {
            errs.add("\"Missing begin date.\"");
        }
        if (end.isEmpty()) {
            errs.add("\"Missing end date.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rclin = store.get("SD40961", ien, "CLINIC");
            String dt = store.get("SD40961", ien, "DATE");
            if (!clinIen.equals(rclin) || dt == null || dt.isEmpty()) {
                continue;
            }
            if (dt.compareTo(begin) < 0) {
                continue;
            }
            if (dt.compareTo(end) > 0) {
                continue;
            }
            lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"Date\":\"" + dt + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY CLIN LIST2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByClinList2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinIens = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (clinIens == null || clinIens.isEmpty()) {
            lines.add("{\"Error\":[\"Missing Clinic ID.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] iens = clinIens.split("\\^");
        for (String clin : iens) {
            if (clin.isEmpty() || !isNumeric(clin)) {
                continue;
            }
            String station = store.get("SD40961", clin, "STATION");
            lines.add("{\"Clinics\":{\"IEN\":\"" + clin + "\",\"Station\":\"" + safe(station) + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Error\":[\"Missing Clinic ID.\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY CLINIEN LIST  (APPTBYCLNLISTEAS^SDESAPPT4)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByClinIenList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinIens = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (clinIens == null || clinIens.isEmpty()) {
            lines.add("{\"Error\":[\"Missing Clinic ID.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] iens = clinIens.split("\\^");
        for (String clin : iens) {
            if (clin.isEmpty() || !isNumeric(clin)) {
                continue;
            }
            String station = store.get("SD40961", clin, "STATION");
            lines.add("{\"Clinics\":{\"IEN\":\"" + clin + "\",\"Station\":\"" + safe(station) + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Error\":[\"Missing Clinic ID.\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY IENS2
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByIens2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String easAuditId = req.arg(0);
        String apptIens = req.arg(1);
        String easArray = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (apptIens == null || apptIens.isEmpty()) {
            lines.add("{}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] iens = apptIens.split("\\^");
        String[] eases = easArray == null ? new String[0] : easArray.split("\\^");
        int seq = 0;
        for (String ien : iens) {
            seq++;
            if (seq > 50) {
                lines.add("{\"Error\":[\"Too many appointments (max 50)\"]}");
                break;
            }
            if (ien.isEmpty() || !isNumeric(ien)) {
                lines.add("{\"Error\":[\"Invalid Appointment IEN: " + ien + "\"]}");
                continue;
            }
            String eas = seq - 1 < eases.length ? eases[seq - 1] : "";
            if (!eas.isEmpty() && !isNumeric(eas)) {
                lines.add("{\"Error\":[\"Invalid EAS for IEN: " + ien + "\"]}");
                continue;
            }
            if (store.exists("SD40961", ien)) {
                lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"AuditId\":\"" + safe(easAuditId) + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY PATIENT DFN3
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByPatientDfn3(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String begin = req.arg(1);
        String end = req.arg(2);
        String eas = req.arg(3);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            errs.add("\"Invalid Patient DFN.\"");
        }
        if (begin.isEmpty()) {
            errs.add("\"Missing begin date.\"");
        }
        if (end.isEmpty()) {
            errs.add("\"Missing end date.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"],\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rdfn = store.get("SD40961", ien, "DFN");
            String dt = store.get("SD40961", ien, "DATE");
            if (!dfn.equals(rdfn) || dt == null || dt.isEmpty()) {
                continue;
            }
            if (dt.compareTo(begin) < 0) {
                continue;
            }
            if (dt.compareTo(end) > 0) {
                continue;
            }
            lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"Date\":\"" + dt + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Appointment\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET APPTS BY RESOURCE  (APPTBYRESOURCE^SDES)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByResource(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String resIen = req.arg(0);
        String begin = req.arg(1);
        String end = req.arg(2);
        String eas = req.arg(3);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (resIen.isEmpty() || !isNumeric(resIen)) {
            errs.add("\"Invalid Resource IEN.\"");
        }
        if (begin.isEmpty()) {
            errs.add("\"Missing begin date\\/time.\"");
        }
        if (end.isEmpty()) {
            errs.add("\"Missing end date\\/time.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Appt\":[\"\"],\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rres = store.get("SD40961", ien, "RESOURCE");
            String dt = store.get("SD40961", ien, "DATE");
            if (!resIen.equals(rres) || dt == null || dt.isEmpty()) {
                continue;
            }
            if (dt.compareTo(begin) < 0) {
                continue;
            }
            if (dt.compareTo(end) > 0) {
                continue;
            }
            lines.add("{\"AppointmentIEN\":\"" + ien + "\",\"Date\":\"" + dt + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Appt\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET AVAIL BY STOP CODE  (SCAVAIL^SDESGETAVAILSC)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getAvailByStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String easAuditId = req.arg(0);
        String stopCode = req.arg(1);
        String credStopCodes = req.arg(2);
        String startDate = req.arg(3);
        String endDate = req.arg(4);
        String numberRet = req.arg(5);
        String eas = req.arg(6);
        List<String> lines = new ArrayList<>();
        List<String> errs = new ArrayList<>();
        if (startDate.isEmpty()) {
            errs.add("\"Missing begin date.\"");
        } else if (!startDate.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
            errs.add("\"Invalid Start Date.\"");
        }
        if (endDate.isEmpty()) {
            errs.add("\"Missing end date.\"");
        } else if (!endDate.matches("\\d{4}-\\d{2}-\\d{2}.*")) {
            errs.add("\"Invalid End Date.\"");
        }
        if (stopCode.isEmpty() && (credStopCodes == null || credStopCodes.isEmpty())) {
            errs.add("\"Primary Stop Code or AMIS Primary Stop Code is required.\"");
        } else if (!stopCode.isEmpty() && !isNumeric(stopCode)) {
            errs.add("\"Invalid Primary Stop Code.\"");
        }
        if (!numberRet.isEmpty() && !isNumeric(numberRet)) {
            errs.add("\"Invalid Number to Return.\"");
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            errs.add("\"Invalid EAS tracking number\"");
        }
        if (!errs.isEmpty()) {
            lines.add("{\"Availability\":[\"\"],\"Error\":[" + String.join(",", errs) + "]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int limit = numberRet.isEmpty() ? 10 : Integer.parseInt(numberRet);
        int count = 0;
        for (String ien : store.orderIens("SD40961")) {
            if (count >= limit) {
                break;
            }
            String rstop = store.get("SD40961", ien, "STOPCODE");
            if (stopCode.equals(rstop)) {
                count++;
                lines.add("{\"ClinicIEN\":\"" + ien + "\",\"StopCode\":\"" + stopCode
                        + "\",\"AuditId\":\"" + safe(easAuditId) + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Availability\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET CANCMTS  (CANCMTGET^SDES2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getCancmts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (type == null || type.isEmpty()) {
            lines.add("{\"Error\":[\"MISSING COMMENT TYPE.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!"NATIONAL".equals(type) && !"LOCAL".equals(type)) {
            lines.add("{\"Error\":[\"INVALID COMMENT TYPE.\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String rtype = store.get("SD40961", ien, "TYPE");
            if (!type.equals(rtype)) {
                continue;
            }
            String hash = store.get("SD40961", ien, "HASH");
            String text = store.get("SD40961", ien, "TEXT");
            lines.add("{\"IEN\":\"" + ien + "\",\"Type\":\"" + safe(rtype)
                    + "\",\"Hash\":\"" + safe(hash) + "\",\"Text\":\"" + safe(text) + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"CancellationComment\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // SDES GET CHECK-IN STEP  (GETCKNSTEP^SDESCKNSTEP)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getCheckInStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String eas = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (ien.isEmpty() || !isNumeric(ien)) {
            lines.add("{\"CheckInSteps\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!eas.isEmpty() && !isNumeric(eas)) {
            lines.add("{\"CheckInSteps\":[\"\"],\"Error\":[\"Invalid EAS tracking number\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String status = store.get("SD40961", ien, "STATUS");
        if (status == null || status.isEmpty()) {
            lines.add("{\"CheckInSteps\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("{\"CheckInSteps\":{\"0\":{\"Status\":\"" + status + "\"},\"IEN\":\"" + ien + "\"}}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}