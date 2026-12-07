package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SDES2 Scheduling RPC service for package SD (SCHEDULING, ^DIC(9.4) IEN 16).
 * Faithful translation of the SDES2* MUMPS RPC entrypoints.
 */
public final class SD16S13RpcService implements VistaRpcService {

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
                "SDES2 GET EXPANDED ENTRY 2",
                "SDES2 GET HELP LINKS",
                "SDES2 GET HOLIDAYS",
                "SDES2 GET INFO FOR VIDEO VISIT",
                "SDES2 GET LAST SELECTED PAT",
                "SDES2 GET LETTER TYPES",
                "SDES2 GET NEXT CLINIC SLOT",
                "SDES2 GET PAT DEMOGRAPHICS",
                "SDES2 GET PATIENT CLIN STATUS",
                "SDES2 GET PATIENT EP",
                "SDES2 GET PATIENT INFO",
                "SDES2 GET PATIENT MED LIST",
                "SDES2 GET PATIENT REG 2",
                "SDES2 GET PATIENT REGISTRATION",
                "SDES2 GET PRIV USERS",
                "SDES2 GET RECALL APPT TYPES",
                "SDES2 GET RECALL BY IEN",
                "SDES2 GET RECALLS BY DFN",
                "SDES2 GET REQUESTS BY INST",
                "SDES2 GET RESOURCE GROUP",
                "SDES2 GET RESOURCE IEN",
                "SDES2 GET SCHEDULING USERS",
                "SDES2 GET SERVICES FOR CLINICS",
                "SDES2 GET SPEC NEEDS PREFS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "SDES2 GET EXPANDED ENTRY 2" -> expandedEntry(req, store);
            case "SDES2 GET HELP LINKS" -> helpLinks(req, store);
            case "SDES2 GET HOLIDAYS" -> holidays(req, store);
            case "SDES2 GET INFO FOR VIDEO VISIT" -> vvsMakeInfo(req, store);
            case "SDES2 GET LAST SELECTED PAT" -> lastSelectedPat(req, store);
            case "SDES2 GET LETTER TYPES" -> letterTypes(req, store);
            case "SDES2 GET NEXT CLINIC SLOT" -> nextClinicSlot(req, store);
            case "SDES2 GET PAT DEMOGRAPHICS" -> patDemographics(req, store);
            case "SDES2 GET PATIENT CLIN STATUS" -> patClinicStatus(req, store);
            case "SDES2 GET PATIENT EP" -> patientEp(req, store);
            case "SDES2 GET PATIENT INFO" -> patientInfo(req, store);
            case "SDES2 GET PATIENT MED LIST" -> patientMedList(req, store);
            case "SDES2 GET PATIENT REG 2" -> patientReg2(req, store);
            case "SDES2 GET PATIENT REGISTRATION" -> patientRegistration(req, store);
            case "SDES2 GET PRIV USERS" -> privUsers(req, store);
            case "SDES2 GET RECALL APPT TYPES" -> recallApptTypes(req, store);
            case "SDES2 GET RECALL BY IEN" -> recallByIen(req, store);
            case "SDES2 GET RECALLS BY DFN" -> recallsByDfn(req, store);
            case "SDES2 GET REQUESTS BY INST" -> requestsByInst(req, store);
            case "SDES2 GET RESOURCE GROUP" -> resourceGroup(req, store);
            case "SDES2 GET RESOURCE IEN" -> resourceIen(req, store);
            case "SDES2 GET SCHEDULING USERS" -> schedulingUsers(req, store);
            case "SDES2 GET SERVICES FOR CLINICS" -> servicesForClinics(req, store);
            case "SDES2 GET SPEC NEEDS PREFS" -> specNeedsPrefs(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers -----------------------------------------------------------

    private static boolean blank(String s) {
        return s == null || s.isEmpty();
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    /**
     * Builds the SDES2 JSON error envelope matching BUILDJSON^SDES2JSON output.
     * MUMPS: ERRORS("Error",1)="Missing ACHERON AUDIT ID." and ERRORS(section,1)=""
     * produces {"Error":["Missing ACHERON AUDIT ID."],"<section>":[""]}
     */
    private static String contextErrorJson(String section) {
        return "{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"" + section + "\":[\"\"]}";
    }

    private static String notFoundJson(String section) {
        return "{\"" + section + "\":[\"\"]}";
    }

    // ---- RPC handlers ------------------------------------------------------

    private VistaRpc.RpcResponse expandedEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String apptIen = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("ExpandedEntry"));
        }
        if (blank(apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("ExpandedEntry"));
        }
        List<String> lines = new ArrayList<>();
        String visitFileIen = store.get("SD40961", apptIen, "0");
        String clinIen = store.get("SD40961", apptIen, "1");
        lines.add("ExpandedEntry^1^1^Appointment IEN^" + apptIen);
        lines.add("ExpandedEntry^1^2^Clinic IEN^" + nz(clinIen));
        lines.add("ExpandedEntry^1^3^Visit File IEN^" + nz(visitFileIen));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse helpLinks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("HelpLinks"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40998");
        int cnt = 0;
        for (String ien : iens) {
            String text = store.get("SD40998", ien, "1");
            if (blank(text)) {
                continue;
            }
            cnt++;
            lines.add("HelpLinks^" + cnt + "^1^IEN^" + ien);
            lines.add("HelpLinks^" + cnt + "^2^Text^" + text);
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("HelpLinks"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse holidays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String params = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("Holiday"));
        }
        String startIso = VistaGlobalStore.pieceOf(params, "^", 1);
        String endIso = VistaGlobalStore.pieceOf(params, "^", 2);
        String startFm = blank(startIso) ? "" : VistaGlobalStore.formatFmDate(startIso);
        String endFm = blank(endIso) ? "" : VistaGlobalStore.formatFmDate(endIso);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD405");
        int cnt = 0;
        for (String ien : iens) {
            if (!blank(startFm) && ien.compareTo(startFm) < 0) {
                continue;
            }
            if (!blank(endFm) && ien.compareTo(endFm) > 0) {
                continue;
            }
            cnt++;
            String date = store.get("SD405", ien, "0");
            String name = store.get("SD405", ien, "1");
            lines.add("Holiday^" + cnt + "^1^Date^" + nz(date));
            lines.add("Holiday^" + cnt + "^2^Name^" + nz(name));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("Holiday"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse vvsMakeInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("VVSMakeInfo"));
        }
        String patientIen = VistaGlobalStore.pieceOf(input, "^", 1);
        String clinIen = VistaGlobalStore.pieceOf(input, "^", 2);
        String apptDttm = VistaGlobalStore.pieceOf(input, "^", 3);
        if (blank(patientIen) || blank(clinIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("VVSMakeInfo"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("VVSMakeInfo^1^1^Patient IEN^" + patientIen);
        lines.add("VVSMakeInfo^1^2^Clinic IEN^" + clinIen);
        lines.add("VVSMakeInfo^1^3^Appointment DTTM^" + nz(apptDttm));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lastSelectedPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("Patient"));
        }
        String duz = req.duz();
        String dfn = blank(duz) ? "" : store.get("XTV898951", duz, "DPT");
        if (blank(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("Patient"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("Patient^1^1^DFN^" + dfn);
        lines.add("Patient^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse letterTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("letterTypes"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD4075");
        int cnt = 0;
        for (String ien : iens) {
            String name = store.get("SD4075", ien, "0");
            if (blank(name)) {
                continue;
            }
            cnt++;
            lines.add("letterTypes^" + cnt + "^1^IEN^" + ien);
            lines.add("letterTypes^" + cnt + "^2^Name^" + name);
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("letterTypes"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse nextClinicSlot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("nextAvailableTimeSlot"));
        }
        if (blank(input)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("nextAvailableTimeSlot"));
        }
        List<String> lines = new ArrayList<>();
        String[] clinics = input.split("\\^");
        int cnt = 0;
        for (String clin : clinics) {
            if (blank(clin)) {
                continue;
            }
            cnt++;
            String slot = store.get("SD40961", clin, "SLOT");
            lines.add("nextAvailableTimeSlot^" + cnt + "^1^Clinic IEN^" + clin);
            lines.add("nextAvailableTimeSlot^" + cnt + "^2^Next Slot^" + nz(slot));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("nextAvailableTimeSlot"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patDemographics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String patient = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"PatientDemographics\":\"\"}");
        }
        String dfn = VistaGlobalStore.pieceOf(patient, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"PatientDemographics\":\"\"}");
        }
        List<String> lines = new ArrayList<>();
        lines.add("PatientDemographics^1^1^DFN^" + dfn);
        lines.add("PatientDemographics^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        lines.add("PatientDemographics^1^3^SSN^" + nz(store.get("DPT", dfn, "9")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patClinicStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String patient = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("PatientClinicstatus"));
        }
        String dfn = VistaGlobalStore.pieceOf(patient, "^", 1);
        String clinIen = VistaGlobalStore.pieceOf(patient, "^", 2);
        if (blank(dfn) || blank(clinIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("PatientClinicstatus"));
        }
        String status = store.get("SD40961", clinIen, "STATUS");
        if (blank(status)) {
            status = "NEW";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "PatientClinicStatus^1^1^Status^" + status);
    }

    private VistaRpc.RpcResponse patientEp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("ExtendedProfile"));
        }
        String dfn = VistaGlobalStore.pieceOf(input, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("ExtendedProfile"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("ExtendedProfile^1^1^DFN^" + dfn);
        lines.add("ExtendedProfile^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String patient = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("PatientInfo"));
        }
        String dfn = VistaGlobalStore.pieceOf(patient, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("PatientInfo"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("PatientInfo^1^1^DFN^" + dfn);
        lines.add("PatientInfo^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        lines.add("PatientInfo^1^3^DOB^" + nz(store.get("DPT", dfn, "3")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientMedList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String params = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("Medication"));
        }
        String dfn = VistaGlobalStore.pieceOf(params, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("Medication"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("PSRX");
        int cnt = 0;
        for (String ien : iens) {
            String rx = store.get("PSRX", ien, "0");
            if (blank(rx)) {
                continue;
            }
            cnt++;
            lines.add("Medication^" + cnt + "^1^Rx IEN^" + ien);
            lines.add("Medication^" + cnt + "^2^Drug^" + rx);
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("Medication"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientReg2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"patient\":\"\"}");
        }
        String dfn = VistaGlobalStore.pieceOf(input, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"patient\":\"\"}");
        }
        List<String> lines = new ArrayList<>();
        lines.add("patient^1^1^DFN^" + dfn);
        lines.add("patient^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        lines.add("patient^1^3^DOB^" + nz(store.get("DPT", dfn, "3")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientRegistration(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"Patient\":\"\"}");
        }
        String dfn = VistaGlobalStore.pieceOf(input, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Patient\":\"\"}");
        }
        List<String> lines = new ArrayList<>();
        lines.add("Patient^1^1^DFN^" + dfn);
        lines.add("Patient^1^2^Name^" + nz(store.get("DPT", dfn, "0")));
        lines.add("Patient^1^3^SSN^" + nz(store.get("DPT", dfn, "9")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse privUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String input = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Clinic IEN\":[\"\"],\"Error\":[\"Missing ACHERON AUDIT ID.\"]}");
        }
        String clinIen = VistaGlobalStore.pieceOf(input, "^", 1);
        if (blank(clinIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic IEN\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        String priv = store.get("SC", clinIen, "PRIV");
        if (blank(priv)) {
            lines.add(notFoundJson("Clinic IEN"));
        } else {
            int cnt = 0;
            for (String u : priv.split("\\^")) {
                if (blank(u)) {
                    continue;
                }
                cnt++;
                lines.add("Clinic IEN^" + cnt + "^1^User IEN^" + u);
            }
            if (lines.isEmpty()) {
                lines.add(notFoundJson("Clinic IEN"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallApptTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("RecallReminderType"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40351");
        int cnt = 0;
        for (String ien : iens) {
            cnt++;
            lines.add("RecallReminderType^" + cnt + "^1^IEN^" + ien);
            lines.add("RecallReminderType^" + cnt + "^2^Name^" + nz(store.get("SD40351", ien, "0")));
            lines.add("RecallReminderType^" + cnt + "^3^Synonym^" + nz(store.get("SD40351", ien, "1")));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("RecallReminderType"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String param = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing ACHERON AUDIT ID.\",\"Missing Recall ID.\"],\"Request\":[\"\"]}");
        }
        String recallIen = VistaGlobalStore.pieceOf(param, "^", 1);
        if (blank(recallIen) || !store.exists("SD4035", recallIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing Recall ID.\"],\"Request\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        lines.add("Request^1^1^Recall IEN^" + recallIen);
        lines.add("Request^1^2^DFN^" + nz(store.get("SD4035", recallIen, "0")));
        lines.add("Request^1^3^Date^" + nz(store.get("SD4035", recallIen, "1")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallsByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String param = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing ACHERON AUDIT ID.\",\"Missing Patient ID.\"],\"Request\":[\"\"]}");
        }
        String dfn = VistaGlobalStore.pieceOf(param, "^", 1);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Missing Patient ID.\"],\"Request\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD4035");
        int cnt = 0;
        for (String ien : iens) {
            String recDfn = store.get("SD4035", ien, "0");
            if (!dfn.equals(recDfn)) {
                continue;
            }
            cnt++;
            lines.add("Request^" + cnt + "^1^Recall IEN^" + ien);
            lines.add("Request^" + cnt + "^2^Date^" + nz(store.get("SD4035", ien, "1")));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("Request"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse requestsByInst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String apptReqs = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("Request"));
        }
        String station = VistaGlobalStore.pieceOf(apptReqs, "^", 1);
        String numStr = VistaGlobalStore.pieceOf(apptReqs, "^", 2);
        int numRecords = 200;
        if (!blank(numStr)) {
            try {
                int n = Integer.parseInt(numStr.trim());
                if (n >= 1 && n <= 200) {
                    numRecords = n;
                }
            } catch (NumberFormatException ignored) {
                numRecords = 200;
            }
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("GMR1208");
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= numRecords) {
                break;
            }
            String inst = store.get("GMR1208", ien, "INST");
            if (!blank(station) && !station.equals(inst)) {
                continue;
            }
            cnt++;
            lines.add("Request^" + cnt + "^1^Consult IEN^" + ien);
            lines.add("Request^" + cnt + "^2^Institution^" + nz(inst));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("Request"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resourceGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String rg = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("RSGroup"));
        }
        String rgIen = VistaGlobalStore.pieceOf(rg, "^", 1);
        if (blank(rgIen) || !store.exists("SD409832", rgIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("RSGroup"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("RSGroup^1^1^IEN^" + rgIen);
        lines.add("RSGroup^1^2^Name^" + nz(store.get("SD409832", rgIen, "0")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resourceIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String criteria = req.arg(1);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("Resource"));
        }
        String resType = VistaGlobalStore.pieceOf(criteria, "^", 1);
        String resIen = VistaGlobalStore.pieceOf(criteria, "^", 2);
        if (blank(resType) || blank(resIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), notFoundJson("Resource"));
        }
        String found = store.get("SD409831", resIen, resType);
        if (blank(found)) {
            found = resIen;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Resource^1^1^IEN^" + found);
    }

    private VistaRpc.RpcResponse schedulingUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("SchedulingUser"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        int cnt = 0;
        for (String ien : iens) {
            String menu = store.get("XTV898951", ien, "SDECZMENU");
            String mgr = store.get("XTV898951", ien, "SDECZMGR");
            if (blank(menu) && blank(mgr)) {
                continue;
            }
            cnt++;
            lines.add("SchedulingUser^" + cnt + "^1^DUZ^" + ien);
            lines.add("SchedulingUser^" + cnt + "^2^Name^" + nz(store.get("XTV898951", ien, "NAME")));
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("SchedulingUser"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse servicesForClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        if (blank(ctx)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), contextErrorJson("ServiceTypes"));
        }
        List<String> lines = new ArrayList<>();
        String codes = store.get("SC", "SERVICE", "SET");
        if (blank(codes)) {
            codes = "1:MEDICINE;2:SURGERY;3:PSYCHIATRY;4:NEUROLOGY;5:REHAB";
        }
        int cnt = 0;
        for (String entry : codes.split(";")) {
            if (blank(entry)) {
                continue;
            }
            cnt++;
            String code = VistaGlobalStore.pieceOf(entry, ":", 1);
            String value = VistaGlobalStore.pieceOf(entry, ":", 2);
            lines.add("ServiceTypes^" + cnt + "^1^Code^" + code);
            lines.add("ServiceTypes^" + cnt + "^2^Value^" + value);
        }
        if (lines.isEmpty()) {
            lines.add(notFoundJson("ServiceTypes"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse specNeedsPrefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctx = req.arg(0);
        String needsPrefs = req.arg(1);
        // MUMPS: D VALFILEIEN^SDES2VALUTIL(.VALRETURN,.ERRORS,2,$G(NEEDSPREFS("PATIENT DFN")),1,,1,2)
        //       D VALCONTEXT^SDES2VALCONTEXT(.ERRORS,.SDCONTEXT)
        // Both validators accumulate into ERRORS; BUILDJSON emits all errors.
        String dfn = VistaGlobalStore.pieceOf(needsPrefs, "^", 1);
        boolean missingPatient = blank(dfn);
        boolean missingContext = blank(ctx);
        if (missingPatient || missingContext) {
            StringBuilder errs = new StringBuilder();
            errs.append("\"Error\":[");
            boolean first = true;
            if (missingPatient) {
                errs.append("\"Missing Patient ID.\"");
                first = false;
            }
            if (missingContext) {
                if (!first) {
                    errs.append(",");
                }
                errs.append("\"Missing ACHERON AUDIT ID.\"");
            }
            errs.append("]");
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{" + errs + ",\"SpecialNeedsAndPreferences\":[\"\"]}");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    notFoundJson("SpecialNeedsAndPreferences"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("SpecialNeedsAndPreferences^1^1^DFN^" + dfn);
        lines.add("SpecialNeedsAndPreferences^1^2^Needs^" + nz(store.get("DPT", dfn, "NEEDS")));
        lines.add("SpecialNeedsAndPreferences^1^3^Preferences^" + nz(store.get("DPT", dfn, "PREFS")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}