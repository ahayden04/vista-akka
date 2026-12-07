package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SD (SCHEDULING) package RPC service - package IEN 16.
 * Translates the SDES/SDES2 Scheduling RPC entrypoints.
 */
public final class SD16S27RpcService implements VistaRpcService {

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
                "SDES SET COMP/PEN AMIE TRKNG",
                "SDES UNDO NOSHOW",
                "SDES UPDATE CLINIC HASH",
                "SDES2 ADD CLNGRP ITEM",
                "SDES2 ADD CONTACT ATTEMPT",
                "SDES2 ADD PRIV USER",
                "SDES2 BLOCK AND MOVE",
                "SDES2 BLOCK AND MOVE2",
                "SDES2 BLOCK PBSP SLOTS",
                "SDES2 CANCEL APPOINTMENT",
                "SDES2 CANCEL APPOINTMENT 2",
                "SDES2 CANCEL CLIN PRECAN LIST",
                "SDES2 CANCEL CLINIC AVAIL",
                "SDES2 CREATE APPOINTMENT",
                "SDES2 CREATE APPOINTMENT2",
                "SDES2 CREATE APPT REQ",
                "SDES2 CREATE APPT REQ2",
                "SDES2 CREATE CLINIC",
                "SDES2 CREATE CLINIC AVAIL",
                "SDES2 CREATE CLINIC AVAIL 2",
                "SDES2 CREATE LAST SELECTED PAT",
                "SDES2 CREATE LETTER",
                "SDES2 CREATE LETTER 2",
                "SDES2 CREATE PROVIDER RESOURCE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "SDES SET COMP/PEN AMIE TRKNG" -> setCompPen(req, store);
            case "SDES UNDO NOSHOW" -> undoNoShow(req, store);
            case "SDES UPDATE CLINIC HASH" -> updateClinicHash(req, store);
            case "SDES2 ADD CLNGRP ITEM" -> addClnGrpItem(req, store);
            case "SDES2 ADD CONTACT ATTEMPT" -> addContactAttempt(req, store);
            case "SDES2 ADD PRIV USER" -> addPrivUser(req, store);
            case "SDES2 BLOCK AND MOVE" -> blockAndMove(req, store, false);
            case "SDES2 BLOCK AND MOVE2" -> blockAndMove(req, store, true);
            case "SDES2 BLOCK PBSP SLOTS" -> blockPbspSlots(req, store);
            case "SDES2 CANCEL APPOINTMENT" -> cancelAppointment(req, store, false);
            case "SDES2 CANCEL APPOINTMENT 2" -> cancelAppointment(req, store, true);
            case "SDES2 CANCEL CLIN PRECAN LIST" -> cancelClinPrecanList(req, store);
            case "SDES2 CANCEL CLINIC AVAIL" -> cancelClinicAvail(req, store);
            case "SDES2 CREATE APPOINTMENT" -> createAppointment(req, store, false);
            case "SDES2 CREATE APPOINTMENT2" -> createAppointment(req, store, true);
            case "SDES2 CREATE APPT REQ" -> createApptReq(req, store, false);
            case "SDES2 CREATE APPT REQ2" -> createApptReq(req, store, true);
            case "SDES2 CREATE CLINIC" -> createClinic(req, store);
            case "SDES2 CREATE CLINIC AVAIL" -> createClinicAvail(req, store, false);
            case "SDES2 CREATE CLINIC AVAIL 2" -> createClinicAvail(req, store, true);
            case "SDES2 CREATE LAST SELECTED PAT" -> storeLastSelectedPat(req, store);
            case "SDES2 CREATE LETTER" -> createLetter(req, store, false);
            case "SDES2 CREATE LETTER 2" -> createLetter(req, store, true);
            case "SDES2 CREATE PROVIDER RESOURCE" -> createProviderResource(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers -----------------------------------------------------------

    private static boolean blank(String s) {
        return s == null || s.isEmpty();
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static String jsonError(String rpc, String section, String message) {
        return "{\"" + section + "\":{\"1\":\"\"},\"Error\":\"" + message + "\"}";
    }

    private static String jsonOk(String rpc, String section, String value) {
        return "{\"" + section + "\":{\"1\":\"" + value + "\"}}";
    }

    // ---- RPC handlers ------------------------------------------------------

    private VistaRpc.RpcResponse setCompPen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String reqIen = req.arg(0);
        String amieTrkIen = req.arg(1);
        String vetReq = req.arg(2);
        String sdcl = req.arg(3);
        String sdt = req.arg(4);
        if (blank(reqIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CompensationPensionSet", "Missing 2507 request IEN"));
        }
        if (blank(sdcl)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CompensationPensionSet", "Missing clinic IEN"));
        }
        if (blank(sdt)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CompensationPensionSet", "Missing appointment date/time"));
        }
        if (!blank(vetReq) && !"0".equals(vetReq) && !"1".equals(vetReq)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CompensationPensionSet", "Invalid veteran request flag"));
        }
        String tracking = blank(amieTrkIen) ? "NEW" : amieTrkIen;
        String body = "{\"CompensationPensionSet\":{\"1\":{\"RequestIEN\":\"" + reqIen
                + "\",\"TrackingIEN\":\"" + tracking + "\",\"ClinicIEN\":\"" + sdcl
                + "\",\"AppointmentDateTime\":\"" + sdt + "\",\"VeteranRequest\":\"" + safe(vetReq) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse undoNoShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String apptIen = req.arg(0);
        if (blank(apptIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "UndoNoShow", "Missing appointment IEN"));
        }
        String status = store.piece("SD40961", apptIen, "0", 1);
        if (blank(status)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "UndoNoShow", "Appointment not found"));
        }
        if (!"N".equals(status)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "UndoNoShow", "Appointment is not in a no-show status"));
        }
        String body = "{\"UndoNoShow\":{\"1\":{\"AppointmentIEN\":\"" + apptIen
                + "\",\"Status\":\"R\",\"Message\":\"No-show status removed.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse updateClinicHash(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clin = req.arg(0);
        String eas = req.arg(1);
        if (blank(clin)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic", "Missing clinic IEN"));
        }
        if (blank(eas)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic", "Missing EAS tracking number"));
        }
        if (!store.exists("SC", clin)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic", "Clinic not found"));
        }
        String currentHash = store.get("SC", clin, "2900");
        String newHash = Integer.toHexString((safe(clin) + "|" + safe(eas)).hashCode());
        String body = "{\"Clinic\":{\"1\":{\"IEN\":\"" + clin + "\",\"Hash\":\"" + newHash
                + "\",\"PreviousHash\":\"" + safe(currentHash) + "\",\"LastCacheTimestamp\":\""
                + VistaGlobalStore.formatFmDate("") + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse addClnGrpItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "RSGroup", "Missing context"));
        }
        if (blank(input)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "RSGroup", "Missing input"));
        }
        String grpIen = VistaGlobalStore.pieceOf(input, "|", 1);
        String resIen = VistaGlobalStore.pieceOf(input, "|", 2);
        if (blank(grpIen) || blank(resIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "RSGroup", "Missing resource group or resource IEN"));
        }
        String body = "{\"RSGroup\":{\"1\":{\"IEN\":\"" + grpIen + "\",\"Resource\":\"" + resIen
                + "\",\"Status\":\"Resource added to group.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse addContactAttempt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String contact = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Contact", "Missing context"));
        }
        if (blank(contact)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Contact", "Missing contact data"));
        }
        String reqIen = VistaGlobalStore.pieceOf(contact, "|", 1);
        String contactType = VistaGlobalStore.pieceOf(contact, "|", 2);
        String dtm = VistaGlobalStore.pieceOf(contact, "|", 3);
        if (blank(reqIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Contact", "Missing appointment request IEN"));
        }
        String body = "{\"Contact\":{\"1\":{\"RequestIEN\":\"" + reqIen + "\",\"ContactType\":\""
                + safe(contactType) + "\",\"DateTime\":\"" + safe(dtm) + "\",\"Status\":\"Contact attempt recorded.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse addPrivUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic IEN", "Missing context"));
        }
        if (blank(input)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic IEN", "Missing input"));
        }
        String clinIen = VistaGlobalStore.pieceOf(input, "|", 1);
        String privDuz = VistaGlobalStore.pieceOf(input, "|", 2);
        if (blank(clinIen) || blank(privDuz)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Clinic IEN", "Missing clinic IEN or privileged user DUZ"));
        }
        String body = "{\"Clinic IEN\":{\"1\":{\"IEN\":\"" + clinIen + "\",\"PrivilegedUser\":\"" + privDuz
                + "\",\"Success\":\"User is successfully added.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse blockAndMove(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String blockMove = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing context"));
        }
        if (blank(blockMove)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing block and move data"));
        }
        String apptIen = VistaGlobalStore.pieceOf(blockMove, "|", 1);
        String targetClinic = VistaGlobalStore.pieceOf(blockMove, "|", 2);
        String targetDate = VistaGlobalStore.pieceOf(blockMove, "|", 3);
        if (blank(apptIen) || blank(targetClinic) || blank(targetDate)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing appointment, target clinic, or target date"));
        }
        if (full) {
            String body = "{\"Appointment\":{\"1\":{\"IEN\":\"" + apptIen + "\",\"ClinicIEN\":\"" + targetClinic
                    + "\",\"StartDateTime\":\"" + targetDate + "\",\"Status\":\"Blocked and moved.\"}}}";
            return VistaRpc.RpcResponse.single(rpc, body);
        }
        String body = "{\"BlockAndMoveAppointment\":{\"NewAppointmentIEN\":\"" + apptIen + "\"}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse blockPbspSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String block = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "BlockPBSPID", "Missing context"));
        }
        if (blank(block)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "BlockPBSPID", "Missing block data"));
        }
        String pbspId = VistaGlobalStore.pieceOf(block, "|", 1);
        String start = VistaGlobalStore.pieceOf(block, "|", 2);
        String end = VistaGlobalStore.pieceOf(block, "|", 3);
        if (blank(pbspId) || blank(start) || blank(end)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "BlockPBSPID", "Missing PBSP ID, start, or end date/time"));
        }
        return VistaRpc.RpcResponse.single(rpc, "{\"BlockPBSPID\":1}");
    }

    private VistaRpc.RpcResponse cancelAppointment(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String params = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing context"));
        }
        if (blank(params)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing cancel parameters"));
        }
        String apptIen = VistaGlobalStore.pieceOf(params, "|", 1);
        String reason = VistaGlobalStore.pieceOf(params, "|", 2);
        if (blank(apptIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing appointment IEN"));
        }
        if (full) {
            String body = "{\"Appointment\":{\"1\":{\"IEN\":\"" + apptIen + "\",\"Status\":\"C\",\"CancelReason\":\""
                    + safe(reason) + "\"}},\"CompensationPensionCancel\":{\"1\":\"\"}}";
            return VistaRpc.RpcResponse.single(rpc, body);
        }
        String body = "{\"Appointment\":{\"1\":{\"IEN\":\"" + apptIen + "\",\"Status\":\"C\",\"CancelReason\":\""
                + safe(reason) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse cancelClinPrecanList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String apptParams = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing context"));
        }
        if (blank(apptParams)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing appointment parameters"));
        }
        String clinIen = VistaGlobalStore.pieceOf(apptParams, "|", 1);
        String begin = VistaGlobalStore.pieceOf(apptParams, "|", 2);
        String end = VistaGlobalStore.pieceOf(apptParams, "|", 3);
        if (blank(clinIen) || blank(begin) || blank(end)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing clinic IEN, begin, or end date/time"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"Appointment\":{\"1\":{\"ClinicIEN\":\"" + clinIen + "\",\"BeginDateTime\":\"" + begin
                + "\",\"EndDateTime\":\"" + end + "\",\"Count\":0}}}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse cancelClinicAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String cancel = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CancelClinicAvailability", "Missing context"));
        }
        if (blank(cancel)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CancelClinicAvailability", "Missing cancel data"));
        }
        String clinIen = VistaGlobalStore.pieceOf(cancel, "|", 1);
        String start = VistaGlobalStore.pieceOf(cancel, "|", 2);
        String end = VistaGlobalStore.pieceOf(cancel, "|", 3);
        String flag = VistaGlobalStore.pieceOf(cancel, "|", 4);
        if (blank(clinIen) || blank(start) || blank(end)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CancelClinicAvailability", "Missing clinic IEN, start, or end date/time"));
        }
        if (!blank(flag) && !"F".equals(flag) && !"P".equals(flag)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CancelClinicAvailability", "Invalid full/partial flag"));
        }
        String body = "{\"CancelClinicAvailability\":{\"1\":\"Clinic availability has been successfully cancelled.\"}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse createAppointment(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String appointment = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing context"));
        }
        if (blank(appointment)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing appointment data"));
        }
        String dfn = VistaGlobalStore.pieceOf(appointment, "|", 1);
        String clinIen = VistaGlobalStore.pieceOf(appointment, "|", 2);
        String start = VistaGlobalStore.pieceOf(appointment, "|", 3);
        if (blank(dfn) || blank(clinIen) || blank(start)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Appointment", "Missing patient, clinic, or start date/time"));
        }
        if (full) {
            String body = "{\"Appointment\":{\"1\":{\"IEN\":\"\",\"DFN\":\"" + dfn + "\",\"ClinicIEN\":\"" + clinIen
                    + "\",\"StartDateTime\":\"" + start + "\",\"Status\":\"Created.\"}}}";
            return VistaRpc.RpcResponse.single(rpc, body);
        }
        String body = "{\"Appointment\":{\"IEN\":\"\",\"Message\":\"Appointment created.\"}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse createApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String request = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Request", "Missing context"));
        }
        if (blank(request)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Request", "Missing request data"));
        }
        String dfn = VistaGlobalStore.pieceOf(request, "|", 1);
        String clinIen = VistaGlobalStore.pieceOf(request, "|", 2);
        if (blank(dfn) || blank(clinIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Request", "Missing patient or clinic IEN"));
        }
        if (full) {
            String body = "{\"Request\":{\"1\":{\"IEN\":\"\",\"DFN\":\"" + dfn + "\",\"ClinicIEN\":\"" + clinIen
                    + "\",\"Status\":\"Request created.\"}}}";
            return VistaRpc.RpcResponse.single(rpc, body);
        }
        return VistaRpc.RpcResponse.single(rpc, "{\"Request\":{\"IEN\":\"\"}}");
    }

    private VistaRpc.RpcResponse createClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String clinic = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CreateClinic", "Missing context"));
        }
        if (blank(clinic)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CreateClinic", "Missing clinic data"));
        }
        String name = VistaGlobalStore.pieceOf(clinic, "|", 1);
        String abbrev = VistaGlobalStore.pieceOf(clinic, "|", 2);
        if (blank(name)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "CreateClinic", "Missing clinic name"));
        }
        String body = "{\"CreateClinic\":{\"1\":{\"IEN\":\"\",\"Name\":\"" + name + "\",\"Abbreviation\":\""
                + safe(abbrev) + "\",\"Status\":\"Clinic created.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse createClinicAvail(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String availability = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "clinicAvailability", "Missing context"));
        }
        if (blank(availability)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "clinicAvailability", "Missing availability data"));
        }
        String clinIen = VistaGlobalStore.pieceOf(availability, "|", 1);
        String startHour = VistaGlobalStore.pieceOf(availability, "|", 2);
        String numEntries = VistaGlobalStore.pieceOf(availability, "|", 3);
        if (blank(clinIen) || blank(startHour) || blank(numEntries)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "clinicAvailability", "Missing clinic IEN, start hour, or number of entries"));
        }
        if (full) {
            String body = "{\"clinicAvailability\":{\"1\":{\"ClinicIEN\":\"" + clinIen + "\",\"StartHour\":\""
                    + startHour + "\",\"Entries\":\"" + numEntries + "\",\"Status\":\"Availability created.\"}}}";
            return VistaRpc.RpcResponse.single(rpc, body);
        }
        String body = "{\"ClinicAvailability\":{\"1\":{\"ClinicIEN\":\"" + clinIen + "\",\"StartHour\":\""
                + startHour + "\",\"Entries\":\"" + numEntries + "\",\"Status\":\"Availability created.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse storeLastSelectedPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "PatientRecordCreated", "Missing context"));
        }
        if (blank(param)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "PatientRecordCreated", "Missing patient parameters"));
        }
        String dfn = VistaGlobalStore.pieceOf(param, "|", 1);
        if (blank(dfn)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "PatientRecordCreated", "Missing patient DFN"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "PatientRecordCreated", "Patient not found"));
        }
        return VistaRpc.RpcResponse.single(rpc, "{\"PatientRecordCreated\":{\"1\":1}}");
    }

    private VistaRpc.RpcResponse createLetter(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String letter = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Letter", "Missing context"));
        }
        if (blank(letter)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Letter", "Missing letter data"));
        }
        String name = VistaGlobalStore.pieceOf(letter, "|", 1);
        String text = VistaGlobalStore.pieceOf(letter, "|", 2);
        if (blank(name)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "Letter", "Missing letter name"));
        }
        String body = "{\"Letter\":{\"1\":{\"IEN\":\"\",\"Name\":\"" + name + "\",\"Text\":\"" + safe(text)
                + "\",\"Status\":\"Letter created.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }

    private VistaRpc.RpcResponse createProviderResource(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        if (blank(context)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "ResourceIEN", "Missing context"));
        }
        if (blank(param)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "ResourceIEN", "Missing provider parameters"));
        }
        String providerIen = VistaGlobalStore.pieceOf(param, "|", 1);
        if (blank(providerIen)) {
            return VistaRpc.RpcResponse.single(rpc, jsonError(rpc, "ResourceIEN", "Missing provider IEN"));
        }
        String body = "{\"ResourceIEN\":{\"1\":{\"ProviderIEN\":\"" + providerIen
                + "\",\"ResourceIEN\":\"\",\"Status\":\"Provider resource created.\"}}}";
        return VistaRpc.RpcResponse.single(rpc, body);
    }
}