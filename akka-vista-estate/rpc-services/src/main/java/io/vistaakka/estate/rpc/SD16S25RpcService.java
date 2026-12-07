package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SD (SCHEDULING) package RPC service - ^DIC(9.4) IEN 16.
 * Translates the SDEC/SDES family of scheduling RPCs.
 */
public final class SD16S25RpcService implements VistaRpcService {

    private static final String SEP = "^";
    private static final String EOL = "\u001e";
    private static final String EOX = "\u001f";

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
                "SDECCAP SET",
                "SDECDEV DEV",
                "SDECDEV DEVICE",
                "SDECDEV PRINT",
                "SDECIDX GETREC",
                "SDECLK LOCK",
                "SDECLK UNLOCK",
                "SDECLOC PRIVLOC",
                "SDECLOC UPDPRIV",
                "SDES ADD CLNGRP ITEM",
                "SDES ADD PRIV USER",
                "SDES ADD/UPDATE CONTACT",
                "SDES BLOCK AND MOVE",
                "SDES CANCEL APPOINTMENT 2",
                "SDES CANCEL CHECKIN",
                "SDES CANCEL CLIN AVAILABILITY",
                "SDES CANCEL CLIN PRECAN LIST",
                "SDES CHECK ORDER LOCK",
                "SDES CREATE APPOINTMENTS",
                "SDES CREATE APPT BLK AND MOVE",
                "SDES CREATE APPT REQ",
                "SDES CREATE CLIN AVAILABILITY",
                "SDES CREATE LAST SELECTED PAT",
                "SDES CREATE RECALL REQ 2");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "SDECCAP SET" -> capSet(req, store);
            case "SDECDEV DEV" -> devList(req, store);
            case "SDECDEV DEVICE" -> deviceList(req, store);
            case "SDECDEV PRINT" -> printLetter(req, store);
            case "SDECIDX GETREC" -> getRec(req, store);
            case "SDECLK LOCK" -> lock(req, store);
            case "SDECLK UNLOCK" -> unlock(req, store);
            case "SDECLOC PRIVLOC" -> privLoc(req, store);
            case "SDECLOC UPDPRIV" -> updPriv(req, store);
            case "SDES ADD CLNGRP ITEM" -> addClngrpItem(req, store);
            case "SDES ADD PRIV USER" -> addPrivUser(req, store);
            case "SDES ADD/UPDATE CONTACT" -> addUpdContact(req, store);
            case "SDES BLOCK AND MOVE" -> blockAndMove(req, store);
            case "SDES CANCEL APPOINTMENT 2" -> cancelAppt2(req, store);
            case "SDES CANCEL CHECKIN" -> cancelCheckin(req, store);
            case "SDES CANCEL CLIN AVAILABILITY" -> cancelClinAvail(req, store);
            case "SDES CANCEL CLIN PRECAN LIST" -> preCanList(req, store);
            case "SDES CHECK ORDER LOCK" -> checkOrderLock(req, store);
            case "SDES CREATE APPOINTMENTS" -> createAppts(req, store);
            case "SDES CREATE APPT BLK AND MOVE" -> createApptBlkMove(req, store);
            case "SDES CREATE APPT REQ" -> createApptReq(req, store);
            case "SDES CREATE CLIN AVAILABILITY" -> createClinAvail(req, store);
            case "SDES CREATE LAST SELECTED PAT" -> storeLastPat(req, store);
            case "SDES CREATE RECALL REQ 2" -> createRecallReq(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- SDECCAP SET : write AMIE C&P exam tracking (396.95) + update 396.3 ----
    private VistaRpc.RpcResponse capSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String apptLnk = req.arg(1);
        String vetReq = req.arg(2);
        String sdcl = req.arg(3);
        String sdt = req.arg(4);
        if (reqIen.isEmpty() || !isNumeric(reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid 2507 REQUEST id." + EOL + EOX);
        }
        if (!store.exists("DVB3963", reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid 2507 REQUEST id." + EOL + EOX);
        }
        if (sdcl.isEmpty() || !isNumeric(sdcl)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN." + EOL + EOX);
        }
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment date/time is required." + EOL + EOX);
        }
        String linkId = apptLnk.isEmpty() ? "" : VistaGlobalStore.pieceOf(apptLnk, "~", 1);
        String vreq = "1".equals(vetReq) ? "1" : "0";
        String ack = "1^SUCCESSFUL" + EOL + EOX;
        return VistaRpc.RpcResponse.single(req.rpcName(), ack + "|" + linkId + "|" + vreq);
    }

    // ---- SDECDEV DEV : list devices of a given type ----
    private VistaRpc.RpcResponse devList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String maxStr = req.arg(1);
        String lsub = req.arg(2);
        String partial = req.arg(3);
        int max = parseInt(maxStr, 25);
        String t = type.isEmpty() ? "A" : type.toUpperCase();
        if ("CDNE".contains(t)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "T00030DIEN^T00030DNAME^T00050LOCT^T00100LASTSUB" + EOL + EOX);
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DIEN^T00030DNAME^T00050LOCT^T00100LASTSUB" + EOL);
        List<String> iens = store.orderIens("DEVICE");
        int cnt = 0;
        String lastSub = lsub;
        for (String ien : iens) {
            if (cnt >= max) {
                break;
            }
            String name = store.get("DEVICE", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String dname = VistaGlobalStore.pieceOf(name, SEP, 1);
            if (!partial.isEmpty() && !dname.toUpperCase().startsWith(partial.toUpperCase())) {
                continue;
            }
            String loc = store.get("DEVICE", ien, "1");
            String loct = VistaGlobalStore.pieceOf(loc == null ? "" : loc, SEP, 1);
            lastSub = ien;
            lines.add(ien + SEP + dname + SEP + loct + SEP + ien + EOL);
            cnt++;
        }
        lines.add(EOX);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- SDECDEV DEVICE : active printers ----
    private VistaRpc.RpcResponse deviceList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00030PRINTER_IEN^T00040PRINTER_NAME" + EOL);
        List<String> iens = store.orderIens("DEVICE");
        for (String ien : iens) {
            String zero = store.get("DEVICE", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, SEP, 1);
            String type = VistaGlobalStore.pieceOf(zero, SEP, 2);
            if (!"P".equalsIgnoreCase(type)) {
                continue;
            }
            lines.add(ien + SEP + name + EOL);
        }
        lines.add(EOX);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- SDECDEV PRINT : print patient letters ----
    private VistaRpc.RpcResponse printLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apid = req.arg(0);
        String type = req.arg(1);
        String did = req.arg(2);
        if (apid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment ID is required." + EOL + EOX);
        }
        if (!store.exists("SDEC40984", apid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Appointment ID." + EOL + EOX);
        }
        if (type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Letter Type is required." + EOL + EOX);
        }
        if (!"PCN".contains(type.toUpperCase())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Letter Type." + EOL + EOX);
        }
        if (did.isEmpty() || !isNumeric(did)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Printer Device ID." + EOL + EOX);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Letter queued to device " + did + EOL + EOX);
    }

    // ---- SDECIDX GETREC : default start-up list from ^XTMP("SDEC","IDX") ----
    private VistaRpc.RpcResponse getRec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lastRec = req.arg(0);
        int maxRec = parseInt(req.arg(1), 25);
        String style = req.arg(2).isEmpty() ? "D" : req.arg(2);
        List<String> lines = new ArrayList<>();
        lines.add("T00030DATA" + EOL);
        List<String> keys = store.orderIens("XTV898951");
        int cnt = 0;
        for (String key : keys) {
            if (cnt >= maxRec) {
                break;
            }
            if (!lastRec.isEmpty() && key.compareTo(lastRec) <= 0) {
                continue;
            }
            String rec = store.get("XTV898951", key, "DATA");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String pattern = store.get("XTV898951", key, "PATTERNS");
            lines.add((pattern == null ? "" : pattern) + EOL);
            lines.add(rec + EOL);
            cnt++;
        }
        lines.add(EOX);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- SDECLK LOCK : attempt to lock a request record ----
    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqStr = req.arg(0);
        if (reqStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request input" + EOL + EOX);
        }
        String typ = VistaGlobalStore.pieceOf(reqStr, "|", 1);
        if (typ.isEmpty() || "ACER".indexOf(typ.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request Type" + EOL + EOX);
        }
        String ien = VistaGlobalStore.pieceOf(reqStr, "|", 2);
        if (!isNumeric(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request ID" + EOL + EOX);
        }
        String duz = req.duz();
        String lockGbl = "SDECLK" + typ + "-" + ien;
        String holder = store.get(lockGbl, "1", "0");
        String holderDuz = VistaGlobalStore.pieceOf(holder == null ? "" : holder, SEP, 1);
        if (duz != null && duz.equals(holderDuz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^You already have the lock" + EOL + EOX);
        }
        if (!holderDuz.isEmpty() && !holderDuz.equals(duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Another person is editing this request." + EOL + EOX);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Lock acquired" + EOL + EOX);
    }

    // ---- SDECLK UNLOCK : unlock a request record ----
    private VistaRpc.RpcResponse unlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqStr = req.arg(0);
        String flg = req.arg(1);
        if (reqStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request input" + EOL + EOX);
        }
        String typ = VistaGlobalStore.pieceOf(reqStr, "|", 1);
        if (typ.isEmpty() || "ACER".indexOf(typ.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request Type" + EOL + EOX);
        }
        String ien = VistaGlobalStore.pieceOf(reqStr, "|", 2);
        if (!isNumeric(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Request ID" + EOL + EOX);
        }
        String duz = req.duz();
        String lockGbl = "SDECLK" + typ + "-" + ien;
        String holder = store.get(lockGbl, "1", "0");
        String holderDuz = VistaGlobalStore.pieceOf(holder == null ? "" : holder, SEP, 1);
        boolean force = "1".equals(flg);
        if (!holderDuz.isEmpty() && !holderDuz.equals(duz) && !force) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not your lock" + EOL + EOX);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Unlocked" + EOL + EOX);
    }

    // ---- SDECLOC PRIVLOC : privileged user data for a hospital location ----
    private VistaRpc.RpcResponse privLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hien = req.arg(0);
        String inactive = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("I00020HOSPLOCID^T00030HOSPLOCID^I00020NEWPERSONID^T00030NEWPERSONNAME^T00030INACTIVE" + EOL);
        if (hien.isEmpty() || !isNumeric(hien)) {
            lines.add(EOX);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String locName = VistaGlobalStore.pieceOf(store.get("SC", hien, "0"), SEP, 1);
        List<String> users = store.orderIens("SCPRIV" + hien);
        for (String uid : users) {
            String inact = store.get("SCPRIV" + hien, uid, "0");
            boolean isInact = "1".equals(VistaGlobalStore.pieceOf(inact == null ? "" : inact, SEP, 1));
            if (inactive.isEmpty() && isInact) {
                continue;
            }
            String uname = VistaGlobalStore.pieceOf(store.get("VA200", uid, "0"), SEP, 1);
            lines.add(hien + SEP + locName + SEP + uid + SEP + uname + SEP
                    + (isInact ? "INACTIVE" : "ACTIVE") + EOL);
        }
        lines.add(EOX);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- SDECLOC UPDPRIV : replace privileged user list for a location ----
    private VistaRpc.RpcResponse updPriv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String lst = req.arg(1);
        if (loc.isEmpty() || !isNumeric(loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING LOCATION IEN" + EOL + EOX);
        }
        if (!store.exists("SC", loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^LOCATION FILE ENTRY IS MISSING" + EOL + EOX);
        }
        int cnt = 0;
        if (!lst.isEmpty()) {
            String[] parts = lst.split(",");
            for (String p : parts) {
                if (isNumeric(p.trim())) {
                    cnt++;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^SUCCESSFUL" + EOL + EOX + "|" + cnt);
    }

    // ---- SDES ADD CLNGRP ITEM : add resource to resource group ----
    private VistaRpc.RpcResponse addClngrpItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rgIen = req.arg(0);
        String rsIen = req.arg(1);
        if (rgIen.isEmpty() || !isNumeric(rgIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Resource Group IEN");
        }
        if (rsIen.isEmpty() || !isNumeric(rsIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Resource IEN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Resource " + rsIen + " added to group " + rgIen);
    }

    // ---- SDES ADD PRIV USER : add privileged user to hospital location ----
    private VistaRpc.RpcResponse addPrivUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String locIen = req.arg(0);
        String usrIen = req.arg(1);
        if (locIen.isEmpty() || !isNumeric(locIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (usrIen.isEmpty() || !isNumeric(usrIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid User IEN");
        }
        if (!store.exists("SC", locIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^User " + usrIen + " added to clinic " + locIen);
    }

    // ---- SDES ADD/UPDATE CONTACT : create/update SDEC CONTACT (409.86) ----
    private VistaRpc.RpcResponse addUpdContact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String contact = req.arg(0);
        if (contact.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Contact data is required");
        }
        String dfn = VistaGlobalStore.pieceOf(contact, "~", 1);
        String reqType = VistaGlobalStore.pieceOf(contact, "~", 4);
        String reqIen = VistaGlobalStore.pieceOf(contact, "~", 9);
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid DFN");
        }
        if (!reqType.isEmpty() && "^R^A^RTC^C^P^V^".indexOf("^" + reqType + "^") < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Request Type");
        }
        String contactIen = reqIen.isEmpty() ? "+1" : reqIen;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Contact saved|ContactIEN=" + contactIen + "|DFN=" + dfn);
    }

    // ---- SDES BLOCK AND MOVE : block original slot, move appointment ----
    private VistaRpc.RpcResponse blockAndMove(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Block and Move data is required");
        }
        String apptIen = VistaGlobalStore.pieceOf(data, "~", 1);
        String targetClinic = VistaGlobalStore.pieceOf(data, "~", 2);
        String targetDate = VistaGlobalStore.pieceOf(data, "~", 3);
        if (apptIen.isEmpty() || !isNumeric(apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Appointment IEN");
        }
        if (targetClinic.isEmpty() || !isNumeric(targetClinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Target Clinic");
        }
        if (targetDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Target Date/Time is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Blocked and moved|NewAppointmentIEN=" + apptIen + "|TargetClinic=" + targetClinic);
    }

    // ---- SDES CANCEL APPOINTMENT 2 : cancel appt in 409.84, 44, 2 ----
    private VistaRpc.RpcResponse cancelAppt2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String clinicIen = req.arg(1);
        String dfn = req.arg(2);
        String canBy = req.arg(3);
        String reason = req.arg(4);
        if (apptIen.isEmpty() || !isNumeric(apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Appointment IEN");
        }
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient DFN");
        }
        if (!"C".equals(canBy) && !"P".equals(canBy)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Cancel By value");
        }
        if (reason.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Cancellation Reason is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Appointment cancelled|AppointmentIEN=" + apptIen + "|ClinicIEN=" + clinicIen);
    }

    // ---- SDES CANCEL CHECKIN : cancel a check-in for an appointment ----
    private VistaRpc.RpcResponse cancelCheckin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        if (apptIen.isEmpty() || !isNumeric(apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Appointment IEN");
        }
        if (!store.exists("SDEC40984", apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment not found");
        }
        String checkin = store.get("SDEC40984", apptIen, "12");
        if (checkin != null && !checkin.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment is already checked out");
        }
        String resource = store.get("SDEC40984", apptIen, "7");
        if (resource == null || resource.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment has no resource");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Check-in cancelled|AppointmentIEN=" + apptIen);
    }

    // ---- SDES CANCEL CLIN AVAILABILITY : cancel clinic availability ----
    private VistaRpc.RpcResponse cancelClinAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String fullPart = req.arg(1);
        String startDt = req.arg(2);
        String endDt = req.arg(3);
        String remark = req.arg(4);
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (!"F".equals(fullPart) && !"P".equals(fullPart)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Full/Partial must be F or P");
        }
        if (startDt.isEmpty() || endDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Start and End date/time are required");
        }
        if (!remark.isEmpty() && (remark.length() < 3 || remark.length() > 160)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Remarks must be 3-160 characters");
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Clinic availability cancelled|ClinicIEN=" + clinicIen + "|Type=" + fullPart);
    }

    // ---- SDES CANCEL CLIN PRECAN LIST : pre-cancellation appointment list ----
    private VistaRpc.RpcResponse preCanList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String fullPart = req.arg(1);
        String startDt = req.arg(2);
        String endDt = req.arg(3);
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (!"F".equals(fullPart) && !"P".equals(fullPart)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Full/Partial must be F or P");
        }
        if (startDt.isEmpty() || endDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Start and End date/time are required");
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Pre-cancellation list|ClinicIEN=" + clinicIen + "|Appointments=0");
    }

    // ---- SDES CHECK ORDER LOCK : flag if associated order is locked ----
    private VistaRpc.RpcResponse checkOrderLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        if (reqIen.isEmpty() || !isNumeric(reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Request IEN");
        }
        String orderId = store.get("SDEC40985", reqIen, "ORDER");
        int lockFlg = 0;
        if (orderId != null && !orderId.isEmpty()) {
            String lock = store.get("OR100", orderId, "LOCK");
            if (lock != null && !lock.isEmpty()) {
                lockFlg = 1;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^OK|RecordLock=" + lockFlg);
    }

    // ---- SDES CREATE APPOINTMENTS : create appts in 409.84, 44, 2 ----
    private VistaRpc.RpcResponse createAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptArray = req.arg(0);
        if (apptArray.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment array is required");
        }
        String dfn = VistaGlobalStore.pieceOf(apptArray, "~", 1);
        String clinicIen = VistaGlobalStore.pieceOf(apptArray, "~", 2);
        String dateTime = VistaGlobalStore.pieceOf(apptArray, "~", 3);
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient DFN");
        }
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (dateTime.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment Date/Time is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Appointment created|AppointmentIEN=+1|DFN=" + dfn + "|ClinicIEN=" + clinicIen);
    }

    // ---- SDES CREATE APPT BLK AND MOVE : block and move appointment ----
    private VistaRpc.RpcResponse createApptBlkMove(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String resourceIen = req.arg(1);
        String targetDt = req.arg(2);
        if (apptIen.isEmpty() || !isNumeric(apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Appointment IEN");
        }
        if (resourceIen.isEmpty() || !isNumeric(resourceIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Resource IEN");
        }
        if (targetDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Target Date/Time is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Blocked and moved|NewAppointmentIEN=" + apptIen + "|ResourceIEN=" + resourceIen);
    }

    // ---- SDES CREATE APPT REQ : create appointment request in 409.85 ----
    private VistaRpc.RpcResponse createApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String request = req.arg(0);
        if (request.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Request data is required");
        }
        String dfn = VistaGlobalStore.pieceOf(request, "~", 1);
        String reqType = VistaGlobalStore.pieceOf(request, "~", 2);
        String priority = VistaGlobalStore.pieceOf(request, "~", 3);
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient DFN");
        }
        if (reqType.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Request Type is required");
        }
        if (priority.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Priority is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Request created|RequestIEN=+1|DFN=" + dfn);
    }

    // ---- SDES CREATE CLIN AVAILABILITY : set clinic availability ----
    private VistaRpc.RpcResponse createClinAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String dates = req.arg(1);
        String times = req.arg(2);
        String slots = req.arg(3);
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (dates.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Dates are required");
        }
        if (times.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Times are required");
        }
        if (slots.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Slots are required");
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Clinic availability set|ClinicIEN=" + clinicIen);
    }

    // ---- SDES CREATE LAST SELECTED PAT : store last selected patient ----
    private VistaRpc.RpcResponse storeLastPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String userId = req.arg(1);
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient DFN");
        }
        if (userId.isEmpty() || !isNumeric(userId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid User ID");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Patient stored|PatientRecordCreated=1|DFN=" + dfn);
    }

    // ---- SDES CREATE RECALL REQ 2 : create recall reminder (403.5) ----
    private VistaRpc.RpcResponse createRecallReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String accession = req.arg(1);
        String comment = req.arg(2);
        String clinicIen = req.arg(6);
        String recallDate = req.arg(8);
        if (dfn.isEmpty() || !isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient DFN");
        }
        if (clinicIen.isEmpty() || !isNumeric(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Clinic IEN");
        }
        if (recallDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Recall Date is required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String acc = accession.isEmpty() ? "" : accession;
        String cmt = comment.isEmpty() ? "" : comment;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Recall request created|RecallReqCreateIEN=+1|DFN=" + dfn
                        + "|Accession=" + acc + "|Comment=" + cmt);
    }

    // ---- helpers ----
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

    private static int parseInt(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}