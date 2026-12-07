package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S09RpcService implements VistaRpcService {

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
                "SDES GET CHECK-IN STEPS",
                "SDES GET CLIN AVAILABILITY",
                "SDES GET CLINIC INFO2",
                "SDES GET CLINIC INFO3",
                "SDES GET CLINIC ORIGINAL AVAIL",
                "SDES GET CLINIC STOPCD",
                "SDES GET CLINIC STORED HASH",
                "SDES GET CLINICS BY CLIN LIST",
                "SDES GET CLINICS BY PROVIDER",
                "SDES GET CONSULT DETAILS",
                "SDES GET CONSULTS BY DFN",
                "SDES GET CONSULTS BY IEN",
                "SDES GET DISPOSITION REASONS",
                "SDES GET DIVISION LIST",
                "SDES GET LAST SELECTED PAT",
                "SDES GET LETTER BY IEN",
                "SDES GET LETTER TYPES",
                "SDES GET LETTERS BY TYPE",
                "SDES GET MISSION ACT AVAIL",
                "SDES GET MISSION ACT ELIG",
                "SDES GET MISSION ACT ELIG FEDT",
                "SDES GET PATCH NUMBER",
                "SDES GET PATIENT CMMTS",
                "SDES GET PATIENT FLAGS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES GET CHECK-IN STEPS" -> checkInSteps(req, store);
            case "SDES GET CLIN AVAILABILITY" -> clinAvailability(req, store);
            case "SDES GET CLINIC INFO2" -> clinicInfo(req, store, "2");
            case "SDES GET CLINIC INFO3" -> clinicInfo(req, store, "3");
            case "SDES GET CLINIC ORIGINAL AVAIL" -> clinicOriginalAvail(req, store);
            case "SDES GET CLINIC STOPCD" -> clinicStopCd(req, store);
            case "SDES GET CLINIC STORED HASH" -> clinicStoredHash(req, store);
            case "SDES GET CLINICS BY CLIN LIST" -> clinicsByClinList(req, store);
            case "SDES GET CLINICS BY PROVIDER" -> clinicsByProvider(req, store);
            case "SDES GET CONSULT DETAILS" -> consultDetails(req, store);
            case "SDES GET CONSULTS BY DFN" -> consultsByDfn(req, store);
            case "SDES GET CONSULTS BY IEN" -> consultsByIen(req, store);
            case "SDES GET DISPOSITION REASONS" -> dispositionReasons(req, store);
            case "SDES GET DIVISION LIST" -> divisionList(req, store);
            case "SDES GET LAST SELECTED PAT" -> lastSelectedPat(req, store);
            case "SDES GET LETTER BY IEN" -> letterByIen(req, store);
            case "SDES GET LETTER TYPES" -> letterTypes(req, store);
            case "SDES GET LETTERS BY TYPE" -> lettersByType(req, store);
            case "SDES GET MISSION ACT AVAIL" -> missionActAvail(req, store);
            case "SDES GET MISSION ACT ELIG" -> missionActElig(req, store);
            case "SDES GET MISSION ACT ELIG FEDT" -> missionActEligFedt(req, store);
            case "SDES GET PATCH NUMBER" -> patchNumber(req, store);
            case "SDES GET PATIENT CMMTS" -> patientCmts(req, store);
            case "SDES GET PATIENT FLAGS" -> patientFlags(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ==================== GRADUATED RPC 1: SDES GET CHECK-IN STEPS ====================
    private VistaRpc.RpcResponse checkInSteps(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String eas = req.arg(0);
        if (!eas.isEmpty()) {
            String v = easValidate(eas);
            if ("-1".equals(v)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "{\"Error\":[\"Invalid EAS Tracking Number.\"],\"CheckInSteps\":\"\"}");
            }
        }
        List<String> items = new ArrayList<>();
        int num = 0;
        String ien = "";
        while (!(ien = store.treeOrder("SDEC", 1, "409.842", ien)).isEmpty()) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            num++;
            String status = store.treePiece("SDEC", 1, "409.842", ien, "0");
            items.add("{\"IEN\":" + ien + ",\"Status\":\"" + esc(status) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"CheckInSteps\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"CheckInSteps\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse clinAvailability(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String start = req.arg(1);
        String end = req.arg(2);
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"ClinAvail\":[\"\"],\"Error\":[\"Invalid Clinic ID.\"]}");
        }
        if (start.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"ClinAvail\":[\"\"],\"Error\":[\"Invalid date.\"]}");
        }
        String name = store.piece("SC", clinicIen, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ClinAvail\":[{\"ClinicIEN\":" + clinicIen + ",\"ClinicName\":\"" + esc(name)
                        + "\",\"Start\":\"" + esc(start) + "\",\"End\":\"" + esc(end) + "\"}]}");
    }

    private VistaRpc.RpcResponse clinicInfo(VistaRpc.RpcRequest req, VistaGlobalStore store, String ver) {
        String clinicIen = req.arg(0);
        String hashFlg = req.arg(2);
        List<String> errors = new ArrayList<>();
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            errors.add("\"Invalid Clinic ID.\"");
        }
        if (!hashFlg.isEmpty() && !"0".equals(hashFlg) && !"1".equals(hashFlg)) {
            errors.add("\"Invalid flag value.  Value must be 0,1, or null.\"");
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errors) + "]}");
        }
        String name = store.piece("SC", clinicIen, "0", 1);
        String abbr = store.piece("SC", clinicIen, "0", 2);
        String status = store.get("SC", clinicIen, "2506");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":{\"ClinicIEN\":" + clinicIen
                        + ",\"ClinicName\":\"" + esc(name) + "\""
                        + ",\"Abbreviation\":\"" + esc(abbr) + "\""
                        + ",\"ClinicStatus\":\"" + esc(status) + "\""
                        + ",\"Version\":\"" + ver + "\"}}");
    }

    // ==================== GRADUATED RPC 3: SDES GET CLINIC ORIGINAL AVAIL ====================
    private VistaRpc.RpcResponse clinicOriginalAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String date = req.arg(1);
        List<String> errors = new ArrayList<>();
        String fmDate = "";
        if (date.isEmpty()) {
            errors.add("\"Invalid date.\"");
        } else {
            fmDate = isoToFm(date);
            if (fmDate.isEmpty()) {
                errors.add("\"Invalid date.\"");
            } else {
                String today = VistaKernelLib.nowFm();
                String todayDate = piece(today, 1);
                String fmDateOnly = piece(fmDate, 1);
                if (!fmDateOnly.isEmpty() && !todayDate.isEmpty()
                        && fmDateOnly.compareTo(todayDate) < 0) {
                    errors.add("\"Date cannot be in the past.\"");
                }
            }
        }
        if (clinicIen.isEmpty()) {
            errors.add("\"Invalid Clinic ID.\"");
        } else if (!store.exists("SC", clinicIen)) {
            errors.add("\"Invalid Clinic ID.\"");
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errors) + "]}");
        }

        String searchDate = piece(fmDate, 1);
        String scheduleDate = searchDate;
        if (store.treeData("SC", clinicIen, "T", searchDate) == 0) {
            String dow = dowName(searchDate);
            String tnode = "T" + dowNum(dow);
            String indef = getIndefSlotDate(store, clinicIen, tnode);
            if (!indef.isEmpty()) {
                scheduleDate = indef;
            }
        }

        List<String> slots = new ArrayList<>();
        String subIen = "";
        int count = 0;
        while (!(subIen = store.treeOrder("SC", 1, clinicIen, "T", scheduleDate, "2", subIen)).isEmpty()) {
            count++;
            String openSlots = store.treePiece("SC", 1, clinicIen, "T", scheduleDate, "2", subIen, "0");
            String startTime = store.treePiece("SC", 1, clinicIen, "T", scheduleDate, "2", subIen, "0");
            slots.add("{\"Date\":\"" + esc(fmtIso(searchDate)) + "\""
                    + ",\"OpenSlots\":" + numOrStr(openSlots)
                    + ",\"StartTime\":\"" + esc(fmtIsoTime(startTime)) + "\"}");
        }
        if (slots.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ClinicSlot\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ClinicSlot\":[" + String.join(",", slots) + "]}");
    }

    private String getIndefSlotDate(VistaGlobalStore store, String clinicIen, String tnode) {
        String tdate = "9999999";
        String indefDate = "";
        while (true) {
            tdate = store.treeOrder("SC", -1, clinicIen, "T", tdate);
            if (tdate == null || tdate.isEmpty()) {
                break;
            }
            if (!indefDate.isEmpty()) {
                break;
            }
            String dow = dowName(tdate);
            if (dowNum(dow).equals(tnode.substring(1))) {
                if (store.treeData("SC", clinicIen, "OST", tdate) != 0) {
                    continue;
                }
                indefDate = tdate;
            }
        }
        return indefDate;
    }

    private VistaRpc.RpcResponse clinicStopCd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String partial = req.arg(0);
        VistaKernelLib k = new VistaKernelLib(store);
        String today = VistaKernelLib.nowFm();
        String todayDate = piece(today, 1);
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("DIC40_7")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = k.diqGet1(40.7, ien, ".01", "E");
            if (name == null) {
                name = "";
            }
            if (!partial.isEmpty() && !name.toUpperCase().contains(partial.toUpperCase())) {
                continue;
            }
            String inact = k.diqGet1(40.7, ien, "2", "I");
            if (inact != null && !inact.isEmpty()) {
                String inactDate = piece(inact, 1);
                if (!inactDate.isEmpty() && inactDate.compareTo(todayDate) <= 0) {
                    continue;
                }
            }
            String code = k.diqGet1(40.7, ien, "1", "E");
            String restType = k.diqGet1(40.7, ien, "5", "E");
            String restDateRaw = k.diqGet1(40.7, ien, "6", "I");
            String restDate = fmtIso(restDateRaw);
            items.add("{\"Code\":" + numOrStr(code) + ",\"IEN\":" + ien
                    + ",\"Name\":\"" + esc(name) + "\""
                    + ",\"RestrictionDate\":\"" + esc(restDate) + "\""
                    + ",\"RestrictionType\":\"" + esc(restType) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ClinicStopCodes\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ClinicStopCodes\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse clinicStoredHash(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Invalid Clinic ID.\"]}");
        }
        String hash = store.get("SC", clinicIen, "2900");
        String pbsp = store.get("SC", clinicIen, "200");
        String ts = store.get("SC", clinicIen, "2901");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":[{\"LastCacheTimestamp\":\"" + esc(ts) + "\""
                        + ",\"IEN\":" + clinicIen
                        + ",\"Hash\":\"" + esc(hash) + "\""
                        + ",\"PbspID\":\"" + esc(pbsp) + "\"}]}");
    }

    private VistaRpc.RpcResponse clinicsByClinList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{}");
        }
        String[] iens = list.split("\\^");
        List<String> items = new ArrayList<>();
        int seq = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            seq++;
            if (seq > 50) {
                break;
            }
            if (!store.exists("SC", ien)) {
                continue;
            }
            String name = store.piece("SC", ien, "0", 1);
            items.add("{\"ClinicIEN\":" + ien + ",\"ClinicName\":\"" + esc(name) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse clinicsByProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String provIen = req.arg(0);
        if (provIen.isEmpty() || !store.exists("VA200", provIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Provider\":[\"\"]}");
        }
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String prov = store.get("SC", ien, "31");
            if (!provIen.equals(prov)) {
                continue;
            }
            String name = store.piece("SC", ien, "0", 1);
            items.add("{\"ClinicIEN\":" + ien + ",\"ClinicName\":\"" + esc(name) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Provider\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Provider\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse consultDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consultIen = req.arg(0);
        if (consultIen.isEmpty() || !store.exists("GMR123", consultIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"ConsultDetails\":{\"Error\":\"Invalid Consult IEN\"}}");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String toService = k.diqGet1(123, consultIen, "1", "E");
        String status = k.diqGet1(123, consultIen, "8", "E");
        String lastAction = k.diqGet1(123, consultIen, "8", "E");
        String attention = k.diqGet1(123, consultIen, "10", "E");
        String fromService = k.diqGet1(123, consultIen, "1", "E");
        String provDiag = k.diqGet1(123, consultIen, "20", "E");
        String reason = k.diqGet1(123, consultIen, "21", "E");
        String urgency = k.diqGet1(123, consultIen, "9", "E");
        String place = k.diqGet1(123, consultIen, "12", "E");
        String orderable = k.diqGet1(123, consultIen, "4", "E");
        String consultType = k.diqGet1(123, consultIen, ".01", "E");
        String patStatus = k.diqGet1(123, consultIen, ".02", "E");
        List<String> dt = new ArrayList<>();
        dt.add("\"Current Pat. Status:   Outpatient\"");
        dt.add("\"OEF/OIF:               NO\"");
        dt.add("\"\"");
        dt.add("\"Order Information\"");
        dt.add("\"To Service:            " + esc(toService) + "\"");
        dt.add("\"Attention:             " + esc(attention) + "\"");
        dt.add("\"From Service:          " + esc(fromService) + "\"");
        dt.add("\"Requesting Provider:   \"");
        dt.add("\"Service is to be rendered on an INPATIENT basis\"");
        dt.add("\"Place:                 " + esc(place) + "\"");
        dt.add("\"Urgency:               " + esc(urgency) + "\"");
        dt.add("\"Clinically Ind. Date:  \"");
        dt.add("\"DST ID:                \"");
        dt.add("\"Orderable Item:        " + esc(orderable) + "\"");
        dt.add("\"Consult:               " + esc(consultType) + "\"");
        dt.add("\"Provisional Diagnosis: " + esc(provDiag) + "\"");
        dt.add("\"Reason For Request:\"");
        dt.add("\"" + esc(reason) + "\"");
        dt.add("\" \"");
        dt.add("\"Inter-facility Information\"");
        dt.add("\"This is not an inter-facility consult request.\"");
        dt.add("\"\"");
        dt.add("\"Status:                " + esc(status) + "\"");
        dt.add("\"Last Action:           " + esc(lastAction) + "\"");
        dt.add("\"\"");
        dt.add("\"Facility\"");
        dt.add("\" Activity                Date/Time/Zone      Responsible Person  Entered By\"");
        dt.add("\"-------------------------------------------------------------------------------\"");
        dt.add("\"\"");
        dt.add("\"Note: TIME ZONE is local if not indicated\"");
        dt.add("\"\"");
        dt.add("\"No local TIU results or Medicine results available for this consult\"");
        dt.add("\"==================================== END =====================================\"");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ConsultDetails\":{\"DT\":[" + String.join(",", dt) + "]}}");
    }

    private VistaRpc.RpcResponse consultsByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":[\"\"]}");
        }
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("GMR123")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String pat = store.get("GMR123", ien, ".02");
            if (!dfn.equals(pat)) {
                continue;
            }
            String status = store.get("GMR123", ien, "8");
            String role = store.get("GMR123", ien, ".125");
            if (!"PENDING".equalsIgnoreCase(status) && !"ACTIVE".equalsIgnoreCase(status)) {
                continue;
            }
            if ("PLACER".equalsIgnoreCase(role)) {
                continue;
            }
            items.add("{\"ConsultIEN\":" + ien + ",\"Status\":\"" + esc(status) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Request\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse consultsByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consultIen = req.arg(0);
        if (consultIen.isEmpty() || !store.exists("GMR123", consultIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":[\"\"]}");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String status = k.diqGet1(123, consultIen, "8", "E");
        String pat = k.diqGet1(123, consultIen, ".02", "I");
        String clinicIen = k.diqGet1(123, consultIen, "5", "I");
        String clinicName = k.diqGet1(123, consultIen, "5", "E");
        if (clinicIen == null || clinicIen.isEmpty()) {
            clinicIen = k.diqGet1(123, consultIen, ".05", "I");
            clinicName = k.diqGet1(123, consultIen, ".05", "E");
        }
        String toService = k.diqGet1(123, consultIen, "1", "E");
        String createDateRaw = k.diqGet1(123, consultIen, "3", "I");
        String createDate = fmtIso(createDateRaw);
        String releasedRaw = k.diqGet1(123, consultIen, "3", "I");
        String released = fmtIso(releasedRaw);
        String covidPriority = "---------------------------------------------------------------------------";
        StringBuilder sb = new StringBuilder();
        sb.append("{\"Request\":[{");
        sb.append("\"ByPatientOrProvider\":\"\",");
        sb.append("\"CPRSOrderID\":\"\",");
        sb.append("\"CPRSPreRequisites\":[\"\"],");
        sb.append("\"CPRSStatus\":\"").append(esc(status)).append("\",");
        sb.append("\"CPRSTimeSensitive\":\"\",");
        sb.append("\"ChildRequestSequenceNumber\":\"\",");
        sb.append("\"ClinicIEN\":").append(numOrStr(clinicIen)).append(",");
        sb.append("\"ClinicName\":\"").append(esc(clinicName)).append("\",");
        sb.append("\"ClinicSecondaryStopCodeAMIS\":\"\",");
        sb.append("\"ClinicStopCodeAMIS\":\"\",");
        sb.append("\"ClinicStopCodeIEN\":\"\",");
        sb.append("\"ClinicStopCodeName\":\"\",");
        sb.append("\"CommentMultiple\":[\"\"],");
        sb.append("\"ConsultCanEditPid\":0,");
        sb.append("\"ConsultClinicIndicatedDate\":\"\",");
        sb.append("\"ConsultCovidPriority\":\"").append(esc(covidPriority)).append("\",");
        sb.append("\"ConsultDateReleasedFromCPRS\":\"").append(esc(released)).append("\",");
        sb.append("\"ConsultProhibitedClinicFlag\":0,");
        sb.append("\"ConsultRequestType\":\"Consult\",");
        sb.append("\"ConsultServiceRenderedAs\":\"inpatient\",");
        sb.append("\"ConsultToService\":\"").append(esc(toService)).append("\",");
        sb.append("\"ConsultUrgencyOrEarliestDate\":\"\",");
        sb.append("\"Contact\":[\"\"],");
        sb.append("\"CreateDate\":\"").append(esc(createDate)).append("\",");
        sb.append("\"DateLinkedApptMade\":\"\",");
        sb.append("\"DateTimeEntered\":\"\",");
        sb.append("\"DispositionReason\":\"\",");
        sb.append("\"DispositionedBy\":\"\",");
        sb.append("\"DispositionedDate\":\"\",");
        sb.append("\"EASTrackingNumber\":\"\",");
        sb.append("\"EnrollmentPriorityGroup\":\"\",");
        sb.append("\"EnteredByIEN\":\"\",");
        sb.append("\"EnteredByName\":\"\",");
        sb.append("\"InstitutionIEN\":\"\",");
        sb.append("\"InstitutionName\":\"\",");
        sb.append("\"LinkedAppointmentType\":\"\",");
        sb.append("\"LinkedApptClinic\":\"\",");
        sb.append("\"LinkedApptCreditStopCode\":\"\",");
        sb.append("\"LinkedApptEnteredBy\":\"\",");
        sb.append("\"LinkedApptStationNumber\":\"\",");
        sb.append("\"LinkedApptStatus\":\"\",");
        sb.append("\"LinkedApptStopCode\":\"\",");
        sb.append("\"LinkedInstitution\":\"\",");
        sb.append("\"MRTC\":[\"\"],");
        sb.append("\"MRTCDaysBetweenAppts\":\"\",");
        sb.append("\"MRTCHowManyNeeded\":\"\",");
        sb.append("\"MRTCNeeded\":\"\",");
        sb.append("\"PIDChangeAllowed\":\"\",");
        sb.append("\"ParentRequestIEN\":\"\",");
        sb.append("\"PatientComment\":[\"\"],");
        sb.append("\"PatientContact\":[\"\"],");
        sb.append("\"PatientICN\":\"\",");
        sb.append("\"PatientIEN\":").append(numOrStr(pat)).append(",");
        sb.append("\"PatientLast4\":\"\",");
        sb.append("\"PatientName\":\"\",");
        sb.append("\"PatientStatus\":\"\",");
        sb.append("\"Priority\":\"\",");
        sb.append("\"ProviderIEN\":\"\",");
        sb.append("\"ProviderName\":\"\",");
        sb.append("\"ProviderSecID\":\"\",");
        sb.append("\"RecallAccessionNumber\":\"\",");
        sb.append("\"RecallAppointmentLength\":\"\",");
        sb.append("\"RecallAppointmentType\":\"\",");
        sb.append("\"RecallClinicSecondaryStopCodeAMIS\":\"\",");
        sb.append("\"RecallClinicSecondaryStopCodeIEN\":\"\",");
        sb.append("\"RecallClinicSecondaryStopCodeName\":\"\",");
        sb.append("\"RecallClinicStopCodeAMIS\":\"\",");
        sb.append("\"RecallClinicStopCodeIEN\":\"\",");
        sb.append("\"RecallClinicStopCodeName\":\"\",");
        sb.append("\"RecallComment\":\"\",");
        sb.append("\"RecallDateReminderSent\":\"\",");
        sb.append("\"RecallEnteredBySecID\":\"\",");
        sb.append("\"RecallFastingNonFasting\":\"\",");
        sb.append("\"RecallGAFScore\":\"\",");
        sb.append("\"RecallPatientSensitiveRecordAccessChecks\":\"\",");
        sb.append("\"RecallProviderIEN\":\"\",");
        sb.append("\"RecallProviderIndicatedDate\":\"\",");
        sb.append("\"RecallProviderName\":\"\",");
        sb.append("\"RecallProviderNewPersonIEN\":\"\",");
        sb.append("\"RecallProviderSecID\":\"\",");
        sb.append("\"RecallSecondPrint\":\"\",");
        sb.append("\"RecallSimilarPatientData\":\"\",");
        sb.append("\"RequestComments\":\"\",");
        sb.append("\"RequestIEN\":").append(numOrStr(consultIen)).append(",");
        sb.append("\"RequestType\":\"\",");
        sb.append("\"ScheduledDateOfAppt\":\"\",");
        sb.append("\"SdecContactDateOfLastLetterSent\":\"\",");
        sb.append("\"SdecContactNumberOfCalls\":\"\",");
        sb.append("\"SdecContactNumberOfContacts\":0,");
        sb.append("\"SdecContactNumberOfEmailContact\":\"\",");
        sb.append("\"SdecContactNumberOfSecureMessage\":\"\",");
        sb.append("\"SdecContactNumberOfTextContact\":\"\",");
        sb.append("\"ServiceConnectedPercentage\":\"\",");
        sb.append("\"ServiceConnectedPriority\":\"\",");
        sb.append("\"Status\":\"\",");
        sb.append("\"Type\":\"Consult\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse dispositionReasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("DIC409_853")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("DIC409_853", ien, "0", 1);
            items.add("{\"IEN\":" + ien + ",\"Name\":\"" + esc(name) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Disposition Reasons\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Disposition Reasons\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse divisionList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inp = req.arg(0);
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("DIC40_8")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("DIC40_8", ien, "0", 1);
            if (!inp.isEmpty() && !name.toUpperCase().contains(inp.toUpperCase())) {
                continue;
            }
            items.add("{\"ID\":" + ien + ",\"Name\":\"" + esc(name) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Division\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Division\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse lastSelectedPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String userId = req.arg(0);
        if (userId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Invalid User ID\"}");
        }
        String dfn = store.get("DISV", userId, "^DPT(");
        String name = dfn.isEmpty() ? "" : store.piece("DPT", dfn, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"PatientIEN\":" + numOrStr(dfn) + ",\"PatientName\":\"" + esc(name) + "\"}");
    }

    private VistaRpc.RpcResponse letterByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("VA407_5", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Letter\":{\"Error\":\"Invalid Letter IEN\"}}");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String name = k.diqGet1(407.5, ien, ".01", "E");
        String typeCode = k.diqGet1(407.5, ien, "1", "E");
        String letterType = "";
        if (typeCode != null && !typeCode.isEmpty()) {
            String letterIen = "";
            for (String li : store.orderIens("VA407_6")) {
                if (li == null || li.isEmpty()) {
                    continue;
                }
                String t = k.diqGet1(407.6, li, ".01", "E");
                if (typeCode.equals(t)) {
                    letterIen = li;
                    break;
                }
            }
            if (!letterIen.isEmpty()) {
                letterType = k.diqGet1(407.6, letterIen, "1", "E");
            }
        }
        String printDefaultProvider = k.diqGet1(407.5, ien, "4", "E");
        String printClinicLocation = k.diqGet1(407.5, ien, "5", "E");
        List<String> initSec = new ArrayList<>();
        List<String> finSec = new ArrayList<>();
        for (String sub : store.getSubEntries("VA407_5", ien, "2")) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            String line = store.getSub("VA407_5", ien, "2", sub);
            if (line == null) {
                line = "";
            }
            initSec.add("\"" + esc(line) + "\"");
        }
        for (String sub : store.getSubEntries("VA407_5", ien, "3")) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            String line = store.getSub("VA407_5", ien, "3", sub);
            if (line == null) {
                line = "";
            }
            finSec.add("\"" + esc(line) + "\"");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"Letter\":[{");
        sb.append("\"FinalSection\":[").append(String.join(",", finSec)).append("],");
        sb.append("\"ID\":").append(ien).append(",");
        sb.append("\"InitialSection\":[").append(String.join(",", initSec)).append("],");
        sb.append("\"Name\":\"").append(esc(name)).append("\",");
        sb.append("\"PrintClinicLocation\":\"").append(esc(printClinicLocation)).append("\",");
        sb.append("\"PrintDefaultProvider\":\"").append(esc(printDefaultProvider)).append("\",");
        sb.append("\"Type\":\"").append(esc(letterType)).append("\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // ==================== GRADUATED RPC 5: SDES GET LETTER TYPES ====================
    private VistaRpc.RpcResponse letterTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String eas = req.arg(0);
        if (!eas.isEmpty()) {
            String v = easValidate(eas);
            if ("-1".equals(v)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "{\"Error\":[\"Invalid EAS Tracking Number.\"],\"LetterType\":\"\"}");
            }
        }
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> items = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("VA", 1, "407.6", ien)).isEmpty()) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String type = k.diqGet1(407.6, ien, ".01", "E");
            String name = k.diqGet1(407.6, ien, "1", "E");
            items.add("{\"Name\":\"" + esc(name) + "\",\"Type\":\"" + esc(type) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"LetterType\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"LetterType\":[" + String.join(",", items) + "]}");
    }

    private VistaRpc.RpcResponse lettersByType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String text = req.arg(1);
        if (type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing Letter Type.\"],\"Letter\":[\"\"]}");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> items = new ArrayList<>();
        for (String ien : store.orderIens("VA407_5")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String ltype = k.diqGet1(407.5, ien, "1", "E");
            if (!type.equals(ltype)) {
                continue;
            }
            String name = k.diqGet1(407.5, ien, ".01", "E");
            if (!text.isEmpty() && !name.toUpperCase().contains(text.toUpperCase())) {
                continue;
            }
            items.add("{\"ID\":" + ien + ",\"Name\":\"" + esc(name) + "\"}");
        }
        if (items.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Letter\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Letter\":[" + String.join(",", items) + "]}");
    }

    // ==================== GRADUATED RPC 4: SDES GET MISSION ACT AVAIL ====================
    private VistaRpc.RpcResponse missionActAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stopCode = req.arg(2);
        String start = req.arg(4);
        String end = req.arg(5);
        List<String> errors = new ArrayList<>();
        String startFm = "";
        String endFm = "";
        if (start.isEmpty()) {
            errors.add("\"Missing begin date.\"");
        } else {
            startFm = isoToFm(start);
            if (startFm.isEmpty()) {
                errors.add("\"Invalid begin date.\"");
            } else {
                String today = piece(VistaKernelLib.nowFm(), 1);
                if (!today.isEmpty() && piece(startFm, 1).compareTo(today) < 0) {
                    errors.add("\"Begin date cannot be in the past.\"");
                }
            }
        }
        if (end.isEmpty()) {
            errors.add("\"Missing end date.\"");
        } else {
            endFm = isoToFm(end);
            if (endFm.isEmpty()) {
                errors.add("\"Invalid end date.\"");
            } else if (!startFm.isEmpty() && piece(endFm, 1).compareTo(piece(startFm, 1)) < 0) {
                errors.add("\"End date cannot be before begin date.\"");
            }
        }
        if (stopCode.isEmpty()) {
            errors.add("\"Primary Stop Code or AMIS Primary Stop Code is required.\"");
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errors) + "],\"MissionActAvailability\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"MissionActAvailability\":[{\"StopCode\":\"" + esc(stopCode)
                        + "\",\"Start\":\"" + esc(start) + "\",\"End\":\"" + esc(end) + "\"}]}");
    }

    // ==================== GRADUATED RPC 2: SDES GET MISSION ACT ELIG ====================
    private VistaRpc.RpcResponse missionActElig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptReqIen = req.arg(0);
        String pid = req.arg(1);
        String apptReqTyp = req.arg(2);
        String eas = req.arg(3);
        String apptDate = req.arg(4);
        String clinicIen = req.arg(5);
        String fileEntryDate = req.arg(7);
        List<String> errors = new ArrayList<>();
        String reqDate = "";

        if (apptReqIen.isEmpty() && fileEntryDate.isEmpty()) {
            errors.add("\"Missing Appointment Request Type.\"");
        }
        if (errors.isEmpty() && !fileEntryDate.isEmpty()) {
            String fedtFm = isoToFm(fileEntryDate);
            if (fedtFm.isEmpty()) {
                errors.add("\"Invalid File Entry Date.\"");
            } else {
                reqDate = piece(fedtFm, 1);
            }
        }
        if (errors.isEmpty() && reqDate.isEmpty()) {
            if (apptReqTyp.isEmpty()) {
                errors.add("\"Missing Appointment Request Type.\"");
            } else if (!"APPT".equals(apptReqTyp) && !"RTC".equals(apptReqTyp)
                    && !"VETERAN".equals(apptReqTyp) && !"CONSULT".equals(apptReqTyp)
                    && !"PROCEDURE".equals(apptReqTyp) && !"PTCSCH".equals(apptReqTyp)) {
                errors.add("\"Invalid Appointment Request Type.\"");
            } else {
                if ("APPT".equals(apptReqTyp) || "RTC".equals(apptReqTyp) || "VETERAN".equals(apptReqTyp)) {
                    if (!apptReqIen.isEmpty() && store.treeData("SDEC", "409.85", apptReqIen, "0") == 0) {
                        errors.add("\"Invalid Appointment Request IEN.\"");
                    } else if (!apptReqIen.isEmpty()) {
                        reqDate = piece(store.treePiece("SDEC", 1, "409.85", apptReqIen, "0"), 1);
                    }
                } else if ("CONSULT".equals(apptReqTyp) || "PROCEDURE".equals(apptReqTyp)) {
                    if (!apptReqIen.isEmpty() && store.treeData("GMR", "123", apptReqIen, "0") == 0) {
                        errors.add("\"Invalid Appointment Request IEN.\"");
                    } else if (!apptReqIen.isEmpty()) {
                        reqDate = piece(store.treePiece("GMR", 3, "123", apptReqIen, "0"), 1);
                    }
                } else if ("PTCSCH".equals(apptReqTyp)) {
                    if (!apptReqIen.isEmpty() && store.treeData("SD", "403.5", apptReqIen, "0") == 0) {
                        errors.add("\"Invalid Appointment Request IEN.\"");
                    } else if (!apptReqIen.isEmpty()) {
                        reqDate = piece(store.treePiece("SD", 7, "403.5", apptReqIen, "0"), 1);
                    }
                }
            }
        }
        if (errors.isEmpty() && clinicIen.isEmpty()) {
            errors.add("\"Missing Clinic ID.\"");
        }
        if (errors.isEmpty() && !clinicIen.isEmpty()) {
            String clinicName = store.treePiece("SC", 1, clinicIen, "0");
            if (clinicName.isEmpty()) {
                errors.add("\"Invalid Clinic ID.\"");
            }
        }
        if (errors.isEmpty() && reqDate.isEmpty()) {
            errors.add("\"Missing Request Date.\"");
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errors) + "]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Eligibility\":[{\"ApptReqIEN\":\"" + esc(apptReqIen)
                        + "\",\"PID\":\"" + esc(pid) + "\""
                        + ",\"ApptDate\":\"" + esc(apptDate) + "\""
                        + ",\"ClinicIEN\":\"" + esc(clinicIen) + "\"}]}");
    }

    // ==================== GRADUATED RPC 2b: SDES GET MISSION ACT ELIG FEDT ====================
    private VistaRpc.RpcResponse missionActEligFedt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileEntryDate = req.arg(0);
        String pid = req.arg(1);
        String apptDate = req.arg(2);
        String clinicIen = req.arg(3);
        String eas = req.arg(4);
        List<String> errors = new ArrayList<>();
        if (fileEntryDate.isEmpty()) {
            errors.add("\"Invalid File Entry Date.\"");
        } else {
            String fedtFm = isoToFm(fileEntryDate);
            if (fedtFm.isEmpty()) {
                errors.add("\"Invalid File Entry Date.\"");
            }
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errors) + "]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Eligibility\":[{\"FileEntryDate\":\"" + esc(fileEntryDate)
                        + "\",\"PID\":\"" + esc(pid) + "\""
                        + ",\"ApptDate\":\"" + esc(apptDate) + "\""
                        + ",\"ClinicIEN\":\"" + esc(clinicIen) + "\"}]}");
    }

    // ==================== GRADUATED RPC 6: SDES GET PATCH NUMBER ====================
    private VistaRpc.RpcResponse patchNumber(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkgIen = "";
        String ien = "";
        while (!(ien = store.treeOrder("DIC", 1, "9.4", "B", ien)).isEmpty()) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.treePiece("DIC", 1, "9.4", ien, "0");
            if ("SCHEDULING".equalsIgnoreCase(name)) {
                pkgIen = ien;
                break;
            }
        }
        if (pkgIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"ERROR: the Scheduling software or version does not exist or no patches have been applied.\"]}");
        }
        String version = store.treePiece("DIC", 1, "9.4", pkgIen, "VERSION");
        if (version.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"ERROR: the Scheduling software or version does not exist or no patches have been applied.\"]}");
        }
        String verIen = "";
        String vi = "";
        while (!(vi = store.treeOrder("DIC", 1, "9.4", pkgIen, "22", "B", vi)).isEmpty()) {
            if (vi == null || vi.isEmpty()) {
                continue;
            }
            String v = store.treePiece("DIC", 1, "9.4", pkgIen, "22", vi, "0");
            if (version.equals(v)) {
                verIen = vi;
                break;
            }
        }
        if (verIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"ERROR: the Scheduling software or version does not exist or no patches have been applied.\"]}");
        }
        String latest = "-1";
        String patch = "-1";
        String subIen = "";
        while (!(subIen = store.treeOrder("DIC", 1, "9.4", pkgIen, "22", verIen, "PAH", subIen)).isEmpty()) {
            if (subIen == null || subIen.isEmpty()) {
                continue;
            }
            String y = store.treePiece("DIC", 1, "9.4", pkgIen, "22", verIen, "PAH", subIen, "0");
            String p2 = piece(y, 2);
            if (!p2.isEmpty() && p2.compareTo(latest) > 0) {
                latest = p2;
                patch = piece(y, 1);
            }
        }
        if ("-1".equals(patch)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"ERROR: the Scheduling software or version does not exist or no patches have been applied.\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Latest SD patch number\":" + numOrStr(patch) + "}");
    }

    private VistaRpc.RpcResponse patientCmts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        if (apptIen.isEmpty() || !store.exists("SDEC409_84", apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"PatientComments\":[\"\"]}");
        }
        String cmt = store.get("SDEC409_84", apptIen, "4");
        if (cmt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"PatientComments\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"PatientComments\":[\"" + esc(cmt) + "\"]}");
    }

    private VistaRpc.RpcResponse patientFlags(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Flag\":[\"\"],\"FugitiveFelonFlag\":\"NO\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Flag\":[\"\"],\"FugitiveFelonFlag\":\"NO\"}");
    }

    // ==================== HELPERS ====================
    private static String easValidate(String eas) {
        if (eas == null || eas.isEmpty()) {
            return "-1";
        }
        String s = strip(eas);
        if (s.length() > 40) {
            return "-1";
        }
        return s;
    }

    private static String strip(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < 32 || c == 127) {
                sb.append(' ');
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static String dowName(String fmDate) {
        if (fmDate == null || fmDate.isEmpty()) {
            return "";
        }
        String datePart = piece(fmDate, 1);
        if (datePart.length() < 7) {
            return "";
        }
        try {
            int y = Integer.parseInt(datePart.substring(0, 3)) + 1700;
            int m = Integer.parseInt(datePart.substring(3, 5));
            int d = Integer.parseInt(datePart.substring(5, 7));
            java.time.LocalDate ld = java.time.LocalDate.of(y, m, d);
            return ld.getDayOfWeek().name();
        } catch (Exception e) {
            return "";
        }
    }

    private static String dowNum(String dow) {
        if (dow == null) {
            return "";
        }
        return switch (dow) {
            case "SUNDAY" -> "0";
            case "MONDAY" -> "1";
            case "TUESDAY" -> "2";
            case "WEDNESDAY" -> "3";
            case "THURSDAY" -> "4";
            case "FRIDAY" -> "5";
            case "SATURDAY" -> "6";
            default -> "";
        };
    }

    private static String isoToFm(String iso) {
        if (iso == null || iso.isEmpty()) {
            return "";
        }
        String s = iso;
        int t = s.indexOf('T');
        if (t < 0) {
            t = s.indexOf('@');
        }
        String datePart = t < 0 ? s : s.substring(0, t);
        String timePart = t < 0 ? "" : s.substring(t + 1);
        String[] dp = datePart.split("-");
        if (dp.length != 3) {
            return "";
        }
        try {
            int y = Integer.parseInt(dp[0]);
            int m = Integer.parseInt(dp[1]);
            int d = Integer.parseInt(dp[2]);
            if (y < 1700 || m < 1 || m > 12 || d < 1 || d > 31) {
                return "";
            }
            java.time.LocalDate.of(y, m, d);
            String fm = String.format("%03d%02d%02d", y - 1700, m, d);
            if (!timePart.isEmpty()) {
                String tp = timePart.replace(":", "");
                if (tp.length() >= 4) {
                    fm = fm + "." + tp.substring(0, 4);
                }
            }
            return fm;
        } catch (Exception e) {
            return "";
        }
    }

    private static String fmtIso(String fm) {
        if (fm == null || fm.isEmpty()) {
            return "";
        }
        String datePart = piece(fm, 1);
        if (datePart.isEmpty()) {
            return "";
        }
        for (int i = 0; i < datePart.length(); i++) {
            char c = datePart.charAt(i);
            if (c < '0' || c > '9') {
                return "";
            }
        }
        if (datePart.length() < 7) {
            return "";
        }
        try {
            String y = datePart.substring(0, 3);
            String m = datePart.substring(3, 5);
            String d = datePart.substring(5, 7);
            int yi = Integer.parseInt(y) + 1700;
            return String.format("%04d-%s-%s", yi, m, d);
        } catch (NumberFormatException e) {
            return "";
        }
    }

    private static String fmtIsoTime(String fm) {
        if (fm == null || fm.isEmpty()) {
            return "";
        }
        String timePart = piece(fm, 2);
        if (timePart.isEmpty()) {
            return "";
        }
        if (timePart.length() >= 4) {
            return timePart.substring(0, 2) + ":" + timePart.substring(2, 4);
        }
        return timePart;
    }

    private static boolean isValidFmDate(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        int dot = s.indexOf('.');
        String datePart = dot < 0 ? s : s.substring(0, dot);
        if (datePart.isEmpty()) {
            return false;
        }
        for (int i = 0; i < datePart.length(); i++) {
            char c = datePart.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        try {
            long v = Long.parseLong(datePart);
            return v > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String piece(String s, int idx) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        String[] parts = s.split("\\^", -1);
        if (idx < 1 || idx > parts.length) {
            return "";
        }
        return parts[idx - 1];
    }

    private static String numOrStr(String s) {
        if (s == null || s.isEmpty()) {
            return "\"\"";
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return "\"" + esc(s) + "\"";
            }
        }
        return s;
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }
}
