package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S26RpcService implements VistaRpcService {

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
                "SDES CREATE SPEC NEEDS PREFS",
                "SDES CREATE VET REQ SCHED APPT",
                "SDES CREATE WALKIN APPT",
                "SDES DELETE CLINIC GROUP",
                "SDES DELETE CLNGRP ITEM",
                "SDES DELETE PRIV USER",
                "SDES DELETE PRIV USERS",
                "SDES DELETE VVS ID",
                "SDES EDIT APPOINTMENT",
                "SDES EDIT APPT REQ",
                "SDES EDIT CHECK-IN STEP",
                "SDES EDIT CLINIC AVAILABILITY",
                "SDES EDIT RECALL REQ 2",
                "SDES EDIT SPEC NEEDS PREFS",
                "SDES GET ALL CANCEL COMMENTS",
                "SDES GET CANCEL REASONS",
                "SDES GET COMP/PEN 2507",
                "SDES GET INSURANCE VERIFY LIST",
                "SDES GET INSURANCE VERIFY REQ",
                "SDES GET VISTA DEVICES",
                "SDES NOSHOW",
                "SDES SAVE VVS ID",
                "SDES SET APPT CHECK-IN STEP",
                "SDES SET CHECK-IN STEP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES CREATE SPEC NEEDS PREFS" -> createSpecNeedsPrefs(req, store);
            case "SDES CREATE VET REQ SCHED APPT" -> createVetReqSchedAppt(req, store);
            case "SDES CREATE WALKIN APPT" -> createWalkinAppt(req, store);
            case "SDES DELETE CLINIC GROUP" -> deleteClinicGroup(req, store);
            case "SDES DELETE CLNGRP ITEM" -> deleteClnGrpItem(req, store);
            case "SDES DELETE PRIV USER" -> deletePrivUser(req, store);
            case "SDES DELETE PRIV USERS" -> deletePrivUsers(req, store);
            case "SDES DELETE VVS ID" -> deleteVvsId(req, store);
            case "SDES EDIT APPOINTMENT" -> editAppointment(req, store);
            case "SDES EDIT APPT REQ" -> editApptReq(req, store);
            case "SDES EDIT CHECK-IN STEP" -> editCheckInStep(req, store);
            case "SDES EDIT CLINIC AVAILABILITY" -> editClinicAvailability(req, store);
            case "SDES EDIT RECALL REQ 2" -> editRecallReq2(req, store);
            case "SDES EDIT SPEC NEEDS PREFS" -> editSpecNeedsPrefs(req, store);
            case "SDES GET ALL CANCEL COMMENTS" -> getAllCancelComments(req, store);
            case "SDES GET CANCEL REASONS" -> getCancelReasons(req, store);
            case "SDES GET COMP/PEN 2507" -> getCompPen2507(req, store);
            case "SDES GET INSURANCE VERIFY LIST" -> getInsuranceVerifyList(req, store);
            case "SDES GET INSURANCE VERIFY REQ" -> getInsuranceVerifyReq(req, store);
            case "SDES GET VISTA DEVICES" -> getVistaDevices(req, store);
            case "SDES NOSHOW" -> noShow(req, store);
            case "SDES SAVE VVS ID" -> saveVvsId(req, store);
            case "SDES SET APPT CHECK-IN STEP" -> setApptCheckInStep(req, store);
            case "SDES SET CHECK-IN STEP" -> setCheckInStep(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse createSpecNeedsPrefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Patient DFN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"NeedsPrefs\":{\"PatientDFN\":\"" + dfn + "\",\"Created\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse createVetReqSchedAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String clinicIen = req.arg(1);
        if (dfn.isEmpty() || clinicIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN and Clinic IEN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"Request\":{\"IEN\":\"1\",\"DFN\":\"" + dfn + "\",\"ClinicIEN\":\"" + clinicIen + "\"}}");
        lines.add("{\"Appointment\":{\"IEN\":\"1\",\"Status\":\"Scheduled\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse createWalkinAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String clinicIen = req.arg(1);
        if (dfn.isEmpty() || clinicIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN and Clinic IEN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"Request\":{\"IEN\":\"1\",\"DFN\":\"" + dfn + "\"}}");
        lines.add("{\"Appointment\":{\"IEN\":\"1\",\"Status\":\"CheckedIn\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse deleteClinicGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Resource Group Name required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"ResourceGroup\":{\"Name\":\"" + name + "\",\"Deleted\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse deleteClnGrpItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String rgIen = req.arg(0);
        String rsIen = req.arg(1);
        if (rgIen.isEmpty() || rsIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Resource Group IEN and Resource IEN required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"ResourceGroupItem\":{\"GroupIEN\":\"" + rgIen + "\",\"ResourceIEN\":\"" + rsIen + "\",\"Deleted\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse deletePrivUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinicIen = req.arg(0);
        String userIen = req.arg(1);
        if (clinicIen.isEmpty() || userIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Clinic IEN and User IEN required\"}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"PrivUser\":{\"ClinicIEN\":\"" + clinicIen + "\",\"UserIEN\":\"" + userIen + "\",\"Deleted\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse deletePrivUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinicIen = req.arg(0);
        if (clinicIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Clinic IEN required\"}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"PrivUsers\":{\"ClinicIEN\":\"" + clinicIen + "\",\"Deleted\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse deleteVvsId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String resource = req.arg(1);
        String apptDt = req.arg(2);
        if (dfn.isEmpty() || resource.isEmpty() || apptDt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN, Resource, and Appointment DateTime required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"VVS\":{\"DFN\":\"" + dfn + "\",\"Resource\":\"" + resource + "\",\"Deleted\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editAppointment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String apptIen = req.arg(0);
        String note = req.arg(1);
        if (note.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Note required\"}"));
        }
        if (apptIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Appointment IEN required\"}"));
        }
        String truncated = note.length() > 150 ? note.substring(0, 150) : note;
        truncated = truncated.replace("^", "");
        List<String> lines = new ArrayList<>();
        lines.add("{\"Appointment\":{\"IEN\":\"" + apptIen + "\",\"Note\":\"" + truncated + "\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String reqIen = req.arg(0);
        if (reqIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Request IEN required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"Request\":{\"IEN\":\"" + reqIen + "\",\"Edited\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editCheckInStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String status = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"CheckInSteps\":\"\",\"Error\":\"IEN required\"}"));
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"CheckInSteps\":\"\",\"Error\":\"Status required\"}"));
        }
        if (!status.equals("@") && (status.length() < 3 || status.length() > 30)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"CheckInSteps\":\"\",\"Error\":\"Status length invalid\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"CheckInSteps\":{\"IEN\":\"" + ien + "\",\"Status\":\"" + status + "\",\"FilingSuccess\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editClinicAvailability(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinic = req.arg(0);
        String dates = req.arg(1);
        String times = req.arg(2);
        String slots = req.arg(3);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Clinic IEN required\"}"));
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"ClinicAvailability\":{\"ClinicIEN\":\"" + clinic + "\",\"Dates\":\"" + dates
                + "\",\"Times\":\"" + times + "\",\"Slots\":\"" + slots + "\",\"Created\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editRecallReq2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String recallIen = req.arg(0);
        String dfn = req.arg(1);
        if (recallIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Recall IEN required\"}"));
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"RecallReqEdit\":{\"IEN\":\"" + recallIen + "\",\"DFN\":\"" + dfn + "\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse editSpecNeedsPrefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Patient DFN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"NeedsPrefs\":{\"PatientDFN\":\"" + dfn + "\",\"Edited\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getAllCancelComments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("{\"CancelComments\":{\"Local\":\"\",\"National\":\"\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getCancelReasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String reasonStat = req.arg(0);
        if (reasonStat.isEmpty()) {
            reasonStat = "0";
        }
        if (!reasonStat.equals("0") && !reasonStat.equals("1")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid parameter flag value\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"CancelReasons\":{\"ShowInactive\":\"" + reasonStat + "\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getCompPen2507(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String apptDate = req.arg(2);
        if (dfn.isEmpty() || clinic.isEmpty() || apptDate.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN, Clinic, and Appointment Date required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Clinic IEN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"CompensationPensionRequest\":{\"DFN\":\"" + dfn + "\",\"ClinicIEN\":\"" + clinic
                + "\",\"ApptDate\":\"" + apptDate + "\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getInsuranceVerifyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfns = req.arg(0);
        if (dfns.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN list required\"}"));
        }
        List<String> lines = new ArrayList<>();
        String[] parts = dfns.split(",");
        for (String p : parts) {
            String d = p.trim();
            if (d.isEmpty()) {
                continue;
            }
            boolean valid = store.exists("DPT", d);
            lines.add("{\"InsuranceIndicator\":{\"DFN\":\"" + d + "\",\"Valid\":\"" + (valid ? "1" : "0") + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"InsuranceIndicator\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getInsuranceVerifyReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"DFN required\"}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Invalid Patient DFN\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"InsuranceVerifyReq\":{\"DFN\":\"" + dfn + "\",\"NeedsVerify\":\"0\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getVistaDevices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String lookup = req.arg(0);
        if (lookup.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Lookup required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"Device\":{\"Lookup\":\"" + lookup + "\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse noShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String apptIen = req.arg(0);
        if (apptIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"NoShow\":\"\",\"Error\":\"Appointment IEN required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"NoShow\":{\"AppointmentIEN\":\"" + apptIen + "\",\"Status\":\"N\"}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse saveVvsId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String vvsId = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"Appointment IEN required\"}"));
        }
        if (vvsId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Error\":\"VVS ID required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"VVS\":{\"AppointmentIEN\":\"" + ien + "\",\"VVSID\":\"" + vvsId + "\",\"Saved\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse setApptCheckInStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String status = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ApptCheckInSteps\":\"\",\"Error\":\"Appointment IEN required\"}"));
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ApptCheckInSteps\":\"\",\"Error\":\"Status required\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"ApptCheckInSteps\":{\"AppointmentIEN\":\"" + ien + "\",\"Status\":\"" + status
                + "\",\"FilingSuccess\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse setCheckInStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String status = req.arg(0);
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"CheckInSteps\":\"\",\"Error\":\"Status required\"}"));
        }
        if (status.length() < 3 || status.length() > 30) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"CheckInSteps\":\"\",\"Error\":\"Status length invalid\"}"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"CheckInSteps\":{\"Status\":\"" + status + "\",\"FilingSuccess\":1}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }
}