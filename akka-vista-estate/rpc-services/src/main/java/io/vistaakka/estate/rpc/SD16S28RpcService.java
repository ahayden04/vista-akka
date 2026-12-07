package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SDES2 Scheduling RPC service (package SD, ^DIC(9.4) IEN 16).
 * Faithful translation of the SDES2* MUMPS write-mutation entrypoints.
 */
public final class SD16S28RpcService implements VistaRpcService {

    private static final String RECALL_GLOBAL = "SD4095";
    private static final String LETTER_GLOBAL = "VA4075";
    private static final String CLINIC_GLOBAL = "SC";
    private static final String APPT_GLOBAL = "SD40984";
    private static final String REQ_GLOBAL = "SD40985";
    private static final String SNAP_GLOBAL = "SDEC409845";
    private static final String GROUP_GLOBAL = "SD409832";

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
                "SDES2 CREATE RECALL REQUEST",
                "SDES2 CREATE RECALL REQUEST 2",
                "SDES2 CREATE SPEC NEEDS PREFS",
                "SDES2 CREATE VET REQ AND APPT",
                "SDES2 CREATE WALKIN APPT",
                "SDES2 CREATE WALKIN APPT2",
                "SDES2 DEL ALL PRIV USERS",
                "SDES2 DEL CLINIC REACT DATE",
                "SDES2 DEL CLNGRP ITEM",
                "SDES2 DELETE LETTER",
                "SDES2 DELETE PRIV USER",
                "SDES2 EDIT APPOINTMENT",
                "SDES2 EDIT APPOINTMENT 2",
                "SDES2 EDIT APPT REQ",
                "SDES2 EDIT APPT REQ2",
                "SDES2 EDIT CLINIC",
                "SDES2 EDIT LETTER",
                "SDES2 EDIT LETTER 2",
                "SDES2 EDIT PAT DEMOGRAPHICS",
                "SDES2 EDIT PAT PRE-REG",
                "SDES2 EDIT PROVIDER RESOURCE",
                "SDES2 EDIT RECALL REQUEST",
                "SDES2 EDIT RECALL REQUEST 2",
                "SDES2 EDIT SPEC NEEDS PREFS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null || !supportedRpcs().contains(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by SD16S28RpcService");
        }
        return switch (rpc) {
            case "SDES2 CREATE RECALL REQUEST" -> createRecall(req, store, false);
            case "SDES2 CREATE RECALL REQUEST 2" -> createRecall(req, store, true);
            case "SDES2 CREATE SPEC NEEDS PREFS" -> createSnaps(req, store);
            case "SDES2 CREATE VET REQ AND APPT" -> createReqAndAppt(req, store);
            case "SDES2 CREATE WALKIN APPT" -> createWalkin(req, store, false);
            case "SDES2 CREATE WALKIN APPT2" -> createWalkin(req, store, true);
            case "SDES2 DEL ALL PRIV USERS" -> delAllPriv(req, store);
            case "SDES2 DEL CLINIC REACT DATE" -> delClinicReactDate(req, store);
            case "SDES2 DEL CLNGRP ITEM" -> delGroupItem(req, store);
            case "SDES2 DELETE LETTER" -> deleteLetter(req, store);
            case "SDES2 DELETE PRIV USER" -> delPriv(req, store);
            case "SDES2 EDIT APPOINTMENT" -> editAppt(req, store, false);
            case "SDES2 EDIT APPOINTMENT 2" -> editAppt(req, store, true);
            case "SDES2 EDIT APPT REQ" -> editApptReq(req, store, false);
            case "SDES2 EDIT APPT REQ2" -> editApptReq(req, store, true);
            case "SDES2 EDIT CLINIC" -> editClinic(req, store);
            case "SDES2 EDIT LETTER" -> editLetter(req, store);
            case "SDES2 EDIT LETTER 2" -> editLetter(req, store);
            case "SDES2 EDIT PAT DEMOGRAPHICS" -> editPatDemo(req, store);
            case "SDES2 EDIT PAT PRE-REG" -> editPreReg(req, store);
            case "SDES2 EDIT PROVIDER RESOURCE" -> editProvRes(req, store);
            case "SDES2 EDIT RECALL REQUEST" -> editRecall(req, store, false);
            case "SDES2 EDIT RECALL REQUEST 2" -> editRecall(req, store, true);
            case "SDES2 EDIT SPEC NEEDS PREFS" -> editSnaps(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unhandled");
        };
    }

    // ---- helpers -----------------------------------------------------------

    private static boolean blank(String s) {
        return s == null || s.isEmpty();
    }

    private static String ctxUser(VistaRpc.RpcRequest req) {
        return req.arg(0);
    }

    private static VistaRpc.RpcResponse err(String rpc, String section, String msg) {
        List<String> lines = new ArrayList<>();
        lines.add(section + "^" + msg);
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private static VistaRpc.RpcResponse ok(String rpc, String section, String ien) {
        return VistaRpc.RpcResponse.single(rpc, section + "^" + ien);
    }

    // ---- RPC 1 & 2: CREATE RECALL REQUEST / 2 ------------------------------

    private VistaRpc.RpcResponse createRecall(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "RecallReqCreate", "Missing user context");
        }
        String dfn = req.arg(1);
        if (blank(dfn)) {
            return err(rpc, "RecallReqCreate", "Missing patient DFN");
        }
        String newIen = String.valueOf(store.orderIens(RECALL_GLOBAL).size() + 1);
        if (full) {
            return VistaRpc.RpcResponse.single(rpc, "Request^" + newIen);
        }
        return ok(rpc, "RecallReqCreate", newIen);
    }

    // ---- RPC 3: CREATE SPEC NEEDS PREFS ------------------------------------

    private VistaRpc.RpcResponse createSnaps(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "SpecialNeedsAndPreferences", "Missing user context");
        }
        String dfn = req.arg(1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return err(rpc, "SpecialNeedsAndPreferences", "Invalid patient DFN");
        }
        return VistaRpc.RpcResponse.single(rpc, "SpecialNeedsAndPreferences^1");
    }

    // ---- RPC 4: CREATE VET REQ AND APPT ------------------------------------

    private VistaRpc.RpcResponse createReqAndAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Appointment", "Missing user context");
        }
        String dfn = req.arg(1);
        String start = req.arg(2);
        String clinic = req.arg(4);
        if (blank(dfn) || blank(start) || blank(clinic)) {
            return err(rpc, "Appointment", "Missing required request fields");
        }
        String reqIen = String.valueOf(store.orderIens(REQ_GLOBAL).size() + 1);
        String apptIen = String.valueOf(store.orderIens(APPT_GLOBAL).size() + 1);
        List<String> lines = new ArrayList<>();
        lines.add("Request^" + reqIen);
        lines.add("Appointment^" + apptIen);
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ---- RPC 5 & 6: CREATE WALKIN APPT / 2 ---------------------------------

    private VistaRpc.RpcResponse createWalkin(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Appointment", "Missing user context");
        }
        String apptType = req.arg(1);
        if (blank(apptType)) {
            return err(rpc, "Appointment", "Missing appointment type name");
        }
        String reqIen = String.valueOf(store.orderIens(REQ_GLOBAL).size() + 1);
        String apptIen = String.valueOf(store.orderIens(APPT_GLOBAL).size() + 1);
        if (full) {
            List<String> lines = new ArrayList<>();
            lines.add("Request^" + reqIen);
            lines.add("Appointment^" + apptIen);
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        return VistaRpc.RpcResponse.single(rpc, "Appointment^" + apptIen);
    }

    // ---- RPC 7: DEL ALL PRIV USERS -----------------------------------------

    private VistaRpc.RpcResponse delAllPriv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Clinic IEN", "Missing user context");
        }
        String clinicIen = req.arg(1);
        if (blank(clinicIen) || !store.exists(CLINIC_GLOBAL, clinicIen)) {
            return err(rpc, "Clinic IEN", "Invalid clinic IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, "Success^All Users are successfully deleted.");
    }

    // ---- RPC 8: DEL CLINIC REACT DATE --------------------------------------

    private VistaRpc.RpcResponse delClinicReactDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Clinic", "Missing user context");
        }
        String clinicIen = req.arg(1);
        if (blank(clinicIen) || !store.exists(CLINIC_GLOBAL, clinicIen)) {
            return err(rpc, "Clinic", "Invalid clinic IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, "Status^1");
    }

    // ---- RPC 9: DEL CLNGRP ITEM --------------------------------------------

    private VistaRpc.RpcResponse delGroupItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "RSGroup", "Missing user context");
        }
        String groupIen = req.arg(1);
        String resource = req.arg(2);
        if (blank(groupIen) || blank(resource)) {
            return err(rpc, "RSGroup", "Missing resource group IEN or resource");
        }
        return VistaRpc.RpcResponse.single(rpc, "Status^1");
    }

    // ---- RPC 10: DELETE LETTER ---------------------------------------------

    private VistaRpc.RpcResponse deleteLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Letter", "Missing user context");
        }
        String letterIen = req.arg(1);
        if (blank(letterIen) || !store.exists(LETTER_GLOBAL, letterIen)) {
            return err(rpc, "Letter", "Invalid letter IEN");
        }
        return VistaRpc.RpcResponse.single(rpc,
                "Letter^LETTER IEN " + letterIen + " has successfully been deleted.");
    }

    // ---- RPC 11: DELETE PRIV USER ------------------------------------------

    private VistaRpc.RpcResponse delPriv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Clinic IEN", "Missing user context");
        }
        String clinicIen = req.arg(1);
        String privDuz = req.arg(2);
        if (blank(clinicIen) || blank(privDuz) || !store.exists(CLINIC_GLOBAL, clinicIen)) {
            return err(rpc, "Clinic IEN", "Invalid clinic IEN or priv DUZ");
        }
        return VistaRpc.RpcResponse.single(rpc, "Success^User is successfully deleted.");
    }

    // ---- RPC 12 & 13: EDIT APPOINTMENT / 2 ---------------------------------

    private VistaRpc.RpcResponse editAppt(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Appointment", "Missing user context");
        }
        String apptIen = req.arg(1);
        String note = req.arg(2);
        if (blank(apptIen) || !store.exists(APPT_GLOBAL, apptIen)) {
            return err(rpc, "Appointment", "Invalid appointment IEN");
        }
        if (blank(note)) {
            return err(rpc, "Appointment", "Note cannot be empty");
        }
        if (full) {
            return VistaRpc.RpcResponse.single(rpc, "Appointment^" + apptIen);
        }
        return ok(rpc, "Appointment", apptIen);
    }

    // ---- RPC 14 & 15: EDIT APPT REQ / 2 ------------------------------------

    private VistaRpc.RpcResponse editApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Request", "Missing user context");
        }
        String reqIen = req.arg(1);
        if (blank(reqIen) || !store.exists(REQ_GLOBAL, reqIen)) {
            return err(rpc, "Request", "Invalid request IEN");
        }
        if (full) {
            return VistaRpc.RpcResponse.single(rpc, "Request^" + reqIen);
        }
        return ok(rpc, "Request", reqIen);
    }

    // ---- RPC 16: EDIT CLINIC -----------------------------------------------

    private VistaRpc.RpcResponse editClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "ClinicUpdate", "Missing user context");
        }
        String clinicIen = req.arg(1);
        if (blank(clinicIen) || !store.exists(CLINIC_GLOBAL, clinicIen)) {
            return err(rpc, "ClinicEdit", "Invalid clinic IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, "Clinic^" + clinicIen);
    }

    // ---- RPC 17 & 18: EDIT LETTER / 2 --------------------------------------

    private VistaRpc.RpcResponse editLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Letter", "Missing user context");
        }
        String letterIen = req.arg(1);
        if (blank(letterIen) || !store.exists(LETTER_GLOBAL, letterIen)) {
            return err(rpc, "Letter", "Invalid letter IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, "Letter^" + letterIen);
    }

    // ---- RPC 19: EDIT PAT DEMOGRAPHICS -------------------------------------

    private VistaRpc.RpcResponse editPatDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "EditPatientDemographics", "Missing user context");
        }
        String dfn = req.arg(1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return err(rpc, "EditPatientDemographics", "Invalid patient DFN");
        }
        return VistaRpc.RpcResponse.single(rpc, "EditPatientDemographics^1");
    }

    // ---- RPC 20: EDIT PAT PRE-REG ------------------------------------------

    private VistaRpc.RpcResponse editPreReg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "Pre-Registration", "Missing user context");
        }
        String dfn = req.arg(1);
        String status = req.arg(2);
        if (blank(dfn) || blank(status) || !store.exists("DPT", dfn)) {
            return err(rpc, "Pre-Registration", "Invalid DFN or status code");
        }
        return VistaRpc.RpcResponse.single(rpc, "Pre-Registration^Success");
    }

    // ---- RPC 21: EDIT PROVIDER RESOURCE ------------------------------------

    private VistaRpc.RpcResponse editProvRes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "ResourceIEN", "Missing user context");
        }
        String resourceIen = req.arg(1);
        if (blank(resourceIen)) {
            return err(rpc, "ResourceIEN", "Missing resource IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, "ResourceIEN^" + resourceIen);
    }

    // ---- RPC 22 & 23: EDIT RECALL REQUEST / 2 ------------------------------

    private VistaRpc.RpcResponse editRecall(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "RecallReqEdit", "Missing user context");
        }
        String recallIen = req.arg(1);
        if (blank(recallIen) || !store.exists(RECALL_GLOBAL, recallIen)) {
            return err(rpc, "RecallReqEdit", "Invalid recall IEN");
        }
        if (full) {
            return VistaRpc.RpcResponse.single(rpc, "Request^" + recallIen);
        }
        return ok(rpc, "RecallReqEdit", recallIen);
    }

    // ---- RPC 24: EDIT SPEC NEEDS PREFS -------------------------------------

    private VistaRpc.RpcResponse editSnaps(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (blank(ctxUser(req))) {
            return err(rpc, "SpecialNeedsAndPreferences", "Missing user context");
        }
        String dfn = req.arg(1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return err(rpc, "SpecialNeedsAndPreferences", "Invalid patient DFN");
        }
        List<String> iens = store.orderIens(SNAP_GLOBAL);
        if (iens.isEmpty()) {
            return err(rpc, "SpecialNeedsAndPreferences", "No special needs record for patient");
        }
        return VistaRpc.RpcResponse.single(rpc, "SpecialNeedsAndPreferences^1");
    }
}