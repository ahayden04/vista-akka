package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S14RpcService implements VistaRpcService {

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
            "SDES2 GET SUMMS BY PATIENT DFN",
            "SDES2 GET URGENCY LIST",
            "SDES2 GET USER PROF BY SECID",
            "SDES2 GET USER PROFILE BY DUZ",
            "SDES2 GET VIDEO VISIT PROV",
            "SDES2 GET VVC STOP CODES",
            "SDES2 INACTIVATE CLINIC",
            "SDES2 NO-SHOW",
            "SDES2 NO-SHOW2",
            "SDES2 PATIENT SEARCH",
            "SDES2 PRINT APPT LETTER",
            "SDES2 PRINT APPT LETTERS",
            "SDES2 PRINT APT LETTER VISTA",
            "SDES2 PRINT APT LETTERS VISTA",
            "SDES2 QUERY APPT REQUESTS",
            "SDES2 REACTIVATE CLINIC",
            "SDES2 REACTIVATE CLINIC 2",
            "SDES2 REMAP CLINIC/DIVISION",
            "SDES2 RESTORE CLIN AVAIL",
            "SDES2 SEARCH CLIN BY STOP CODE",
            "SDES2 SEARCH CLINIC ATTRIBUTES",
            "SDES2 SEARCH CLINIC SLOTS",
            "SDES2 SEARCH LETTER",
            "SDES2 SEARCH PROVIDERS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "SDES2 GET SUMMS BY PATIENT DFN" -> getSummsByPatientDfn(req, store);
            case "SDES2 GET URGENCY LIST" -> getUrgencyList(req, store);
            case "SDES2 GET USER PROF BY SECID" -> getUserProfBySecId(req, store);
            case "SDES2 GET USER PROFILE BY DUZ" -> getUserProfByDuz(req, store);
            case "SDES2 GET VIDEO VISIT PROV" -> getVideoVisitProv(req, store);
            case "SDES2 GET VVC STOP CODES" -> getVvcStopCodes(req, store);
            case "SDES2 INACTIVATE CLINIC" -> inactivateClinic(req, store);
            case "SDES2 NO-SHOW" -> noShow(req, store);
            case "SDES2 NO-SHOW2" -> noShow2(req, store);
            case "SDES2 PATIENT SEARCH" -> patientSearch(req, store);
            case "SDES2 PRINT APPT LETTER" -> printApptLetter(req, store);
            case "SDES2 PRINT APPT LETTERS" -> printApptLetters(req, store);
            case "SDES2 PRINT APT LETTER VISTA" -> printAptLetterVista(req, store);
            case "SDES2 PRINT APT LETTERS VISTA" -> printAptLettersVista(req, store);
            case "SDES2 QUERY APPT REQUESTS" -> queryApptRequests(req, store);
            case "SDES2 REACTIVATE CLINIC" -> reactivateClinic(req, store);
            case "SDES2 REACTIVATE CLINIC 2" -> reactivateClinic2(req, store);
            case "SDES2 REMAP CLINIC/DIVISION" -> remapClinicDivision(req, store);
            case "SDES2 RESTORE CLIN AVAIL" -> restoreClinAvail(req, store);
            case "SDES2 SEARCH CLIN BY STOP CODE" -> searchClinByStopCode(req, store);
            case "SDES2 SEARCH CLINIC ATTRIBUTES" -> searchClinicAttributes(req, store);
            case "SDES2 SEARCH CLINIC SLOTS" -> searchClinicSlots(req, store);
            case "SDES2 SEARCH LETTER" -> searchLetter(req, store);
            case "SDES2 SEARCH PROVIDERS" -> searchProviders(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---------------------------------------------------------------------
    // Context validation helper. Mirrors VALCONTEXT^SDES2VALCONTEXT.
    // The SDCONTEXT array is passed as the first argument (arg 0). When the
    // ACHERON AUDIT ID is missing, VALCONTEXT sets ERRORS("Error") and the
    // calling RPC returns that error with the RPC-specific list key set to "".
    // ---------------------------------------------------------------------
    private static boolean missingAcheronAuditId(VistaRpc.RpcRequest req) {
        String ctx = req.arg(0);
        if (ctx == null || ctx.isBlank()) {
            return true;
        }
        String auditId = extractContextField(ctx, "ACHERON AUDIT ID");
        return auditId == null || auditId.isBlank();
    }

    private static String extractContextField(String ctx, String field) {
        if (ctx == null) {
            return null;
        }
        String needle = field + "=";
        int idx = ctx.indexOf(needle);
        if (idx < 0) {
            return null;
        }
        int start = idx + needle.length();
        int end = ctx.indexOf('^', start);
        if (end < 0) {
            end = ctx.length();
        }
        return ctx.substring(start, end);
    }

    // BUILDJSON^SDES2JSON emits the RPC-specific list key first (the caller
    // sets ERRORS(<listKey>,1)="" BEFORE merging ERRORS into the return array),
    // so YottaDB preserves that insertion order: list key first, then Error.
    private static VistaRpc.RpcResponse contextError(String rpc, String listKey) {
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"" + listKey + "\":[\"\"],\"Error\":[\"Missing ACHERON AUDIT ID.\"]}"));
    }

    private VistaRpc.RpcResponse getSummsByPatientDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ApptSummary");
        }
        String dfn = req.arg(1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ApptSummary\":[{\"Error\":\"Missing patient DFN\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40984");
        int rec = 0;
        for (String ien : iens) {
            String pat = store.piece("SD40984", ien, "0", 1);
            if (dfn.equals(pat)) {
                rec++;
                String dt = store.piece("SD40984", ien, "0", 2);
                lines.add("{\"ApptSummary\":{\"Record\":" + rec + ",\"ApptIEN\":\"" + ien
                    + "\",\"DateTime\":\"" + VistaGlobalStore.formatFmDate(dt) + "\"}}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"ApptSummary\":[{\"Error\":\"No appointments found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getUrgencyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Urgency");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD101");
        int count = 0;
        for (String ien : iens) {
            String name = store.get("ORD101", ien, "0");
            if (name == null) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(name, "^", 1);
            if (nm.startsWith("GMRCURGENCY")) {
                count++;
                lines.add("{\"Urgency\":{\"Id\":\"" + ien + "\",\"Name\":\"" + nm + "\"}}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Urgency\":[{\"Error\":\"No urgency values found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getUserProfBySecId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "User");
        }
        String secId = req.arg(1);
        if (secId == null || secId.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"User\":[{\"Error\":\"Missing USER SECID\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("VA200");
        for (String ien : iens) {
            String sec = store.piece("VA200", ien, "0", 9);
            if (secId.equals(sec)) {
                String name = store.piece("VA200", ien, "0", 1);
                lines.add("{\"User\":{\"DUZ\":\"" + ien + "\",\"Name\":\"" + name + "\"}}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"User\":[{\"Error\":\"User not found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse getUserProfByDuz(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "User");
        }
        String duz = req.arg(1);
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"User\":[{\"Error\":\"Missing USER DUZ\"}]}"));
        }
        if (!store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"User\":[{\"Error\":\"User not found\"}]}"));
        }
        String name = store.piece("VA200", duz, "0", 1);
        String active = store.piece("VA200", duz, "0", 7);
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"User\":{\"DUZ\":\"" + duz + "\",\"Name\":\"" + name + "\",\"Active\":\"" + active + "\"}}"));
    }

    private VistaRpc.RpcResponse getVideoVisitProv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "VVSProvider");
        }
        String prov = store.get("SDEC40998", "1", "VVS PROVIDER");
        if (prov == null || prov.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"VVSProvider\":[{\"Error\":\"No provider set\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"VVSProvider\":{\"Provider\":\"" + prov + "\"}}"));
    }

    private VistaRpc.RpcResponse getVvcStopCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "VVCStopCode");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SDEC40998");
        for (String ien : iens) {
            String code = store.piece("SDEC40998", ien, "0", 1);
            if (code != null && !code.isBlank()) {
                lines.add("{\"VVCStopCode\":{\"IEN\":\"" + ien + "\",\"Code\":\"" + code + "\"}}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"VVCStopCode\":[{\"Error\":\"No VVC stop codes found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse inactivateClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ClinicInactivate");
        }
        String clinicIen = req.arg(1);
        if (clinicIen == null || clinicIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ClinicInactivate\":[{\"Error\":\"Missing CLINIC IEN\"}]}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ClinicInactivate\":[{\"Error\":\"Clinic not found\"}]}"));
        }
        String name = store.piece("SC", clinicIen, "0", 1);
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"ClinicInactivate\":{\"ClinicIEN\":\"" + clinicIen + "\",\"Name\":\"" + name
                + "\",\"Status\":\"INACTIVATED\"}}"));
    }

    private VistaRpc.RpcResponse noShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "NoShow");
        }
        String apptIen = req.arg(1);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"NoShow\":[{\"Error\":\"Missing APPOINTMENT IEN\"}]}"));
        }
        if (!store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"NoShow\":[{\"Error\":\"Appointment not found\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"NoShow\":{\"AppointmentIEN\":\"" + apptIen + "\",\"Status\":\"NO-SHOW\"}}"));
    }

    private VistaRpc.RpcResponse noShow2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Appointment");
        }
        String apptIen = req.arg(1);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Appointment\":[{\"Error\":\"Missing APPOINTMENT IEN\"}]}"));
        }
        if (!store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Appointment\":[{\"Error\":\"Appointment not found\"}]}"));
        }
        String dfn = store.piece("SD40984", apptIen, "0", 1);
        String dt = store.piece("SD40984", apptIen, "0", 2);
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"Appointment\":{\"AppointmentIEN\":\"" + apptIen + "\",\"DFN\":\"" + dfn
                + "\",\"DateTime\":\"" + VistaGlobalStore.formatFmDate(dt) + "\",\"Status\":\"NO-SHOW\"}}"));
    }

    private VistaRpc.RpcResponse patientSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Patient");
        }
        String searchString = req.arg(1);
        if (searchString == null || searchString.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Patient\":[{\"Error\":\"Missing search string\"}]}"));
        }
        List<String> matches = store.searchByNamePrefix("DPT", searchString, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.piece("DPT", ien, "0", 1);
            String dob = store.piece("DPT", ien, "0", 3);
            lines.add("{\"Patient\":{\"DFN\":\"" + ien + "\",\"Name\":\"" + name
                + "\",\"DOB\":\"" + VistaGlobalStore.formatFmDate(dob) + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Patient\":[{\"Error\":\"No patients found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse printApptLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "letters");
        }
        String apptIen = req.arg(1);
        String letterType = req.arg(2);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"letters\":[{\"Error\":\"Missing Appointment IEN\"}]}"));
        }
        if (letterType == null || letterType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"letters\":[{\"Error\":\"Missing Letter Type\"}]}"));
        }
        if (!store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"letters\":[{\"Error\":\"Appointment not found\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"letters\":{\"appointmentID\":\"" + apptIen + "\",\"letterType\":\"" + letterType
                + "\",\"text\":\"Appointment letter generated\"}}"));
    }

    private VistaRpc.RpcResponse printApptLetters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "letters");
        }
        String letterType = req.arg(1);
        if (letterType == null || letterType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"letters\":[{\"Error\":\"Missing Letter Type\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40984");
        int cnt = 0;
        for (String ien : iens) {
            cnt++;
            lines.add("{\"letters\":{\"appointmentID\":\"" + ien + "\",\"letterType\":\"" + letterType
                + "\",\"text\":\"Appointment letter generated\"}}");
            if (cnt >= 100) {
                break;
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"letters\":[{\"Error\":\"No appointments found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse printAptLetterVista(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "PrintResults");
        }
        String apptIen = req.arg(1);
        String letterType = req.arg(2);
        String device = req.arg(3);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"PrintResults\":[{\"Error\":\"Missing APPT IEN\"}]}"));
        }
        if (letterType == null || letterType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"PrintResults\":[{\"Error\":\"Missing LETTER TYPE\"}]}"));
        }
        if (device == null || device.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"PrintResults\":[{\"Error\":\"Missing DEVICE\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"PrintResults\":{\"appointmentID\":\"" + apptIen + "\",\"device\":\"" + device
                + "\",\"status\":\"QUEUED\"}}"));
    }

    private VistaRpc.RpcResponse printAptLettersVista(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "PrintResults");
        }
        String letterType = req.arg(1);
        String device = req.arg(2);
        if (letterType == null || letterType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"PrintResults\":[{\"Error\":\"Missing LETTER TYPE\"}]}"));
        }
        if (device == null || device.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"PrintResults\":[{\"Error\":\"Missing DEVICE\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40984");
        int cnt = 0;
        for (String ien : iens) {
            cnt++;
            lines.add("{\"PrintResults\":{\"appointmentID\":\"" + ien + "\",\"device\":\"" + device
                + "\",\"status\":\"QUEUED\"}}");
            if (cnt >= 100) {
                break;
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"PrintResults\":[{\"Error\":\"No appointments found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse queryApptRequests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "QueryResults");
        }
        String startDate = req.arg(1);
        String endDate = req.arg(2);
        if (startDate == null || startDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"QueryResults\":[{\"Error\":\"Missing START DATE\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40985");
        int cnt = 0;
        for (String ien : iens) {
            String orig = store.piece("SD40985", ien, "0", 2);
            if (endDate != null && !endDate.isBlank() && orig != null && orig.compareTo(endDate) > 0) {
                continue;
            }
            cnt++;
            lines.add("{\"QueryResults\":{\"RequestIEN\":\"" + ien + "\",\"OrigDate\":\""
                + VistaGlobalStore.formatFmDate(orig) + "\"}}");
            if (cnt >= 100) {
                break;
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"QueryResults\":[{\"Error\":\"No requests found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse reactivateClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ReactivateClinic");
        }
        String clinicIen = req.arg(1);
        String reactDate = req.arg(2);
        if (clinicIen == null || clinicIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Missing CLINIC IEN\"}]}"));
        }
        if (reactDate == null || reactDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Missing REACTIVATION DATE\"}]}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Clinic not found\"}]}"));
        }
        String name = store.piece("SC", clinicIen, "0", 1);
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"ReactivateClinic\":{\"ClinicIEN\":\"" + clinicIen + "\",\"Name\":\"" + name
                + "\",\"Status\":\"REACTIVATED\"}}"));
    }

    private VistaRpc.RpcResponse reactivateClinic2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ReactivateClinic");
        }
        String clinicIen = req.arg(1);
        String reactDate = req.arg(2);
        if (clinicIen == null || clinicIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Missing CLINIC IEN\"}]}"));
        }
        if (reactDate == null || reactDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Missing REACTIVATION DATE\"}]}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ReactivateClinic\":[{\"Error\":\"Clinic not found\"}]}"));
        }
        String name = store.piece("SC", clinicIen, "0", 1);
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"ReactivateClinic\":{\"ClinicIEN\":\"" + clinicIen + "\",\"Name\":\"" + name
                + "\",\"Status\":\"REACTIVATED\"}}"));
    }

    private VistaRpc.RpcResponse remapClinicDivision(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ClinicRemap");
        }
        String startDate = req.arg(1);
        String endDate = req.arg(2);
        if (startDate == null || startDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ClinicRemap\":[{\"Error\":\"Missing START DATE\"}]}"));
        }
        if (endDate == null || endDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"ClinicRemap\":[{\"Error\":\"Missing END DATE\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"ClinicRemap\":{\"StartDate\":\"" + startDate + "\",\"EndDate\":\"" + endDate
                + "\",\"Status\":\"QUEUED\"}}"));
    }

    private VistaRpc.RpcResponse restoreClinAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Restore");
        }
        String clinicIen = req.arg(1);
        String dateTime = req.arg(2);
        String restoreType = req.arg(3);
        if (clinicIen == null || clinicIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Restore\":[{\"Error\":\"Missing CLINIC IEN\"}]}"));
        }
        if (dateTime == null || dateTime.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Restore\":[{\"Error\":\"Missing DATETIME\"}]}"));
        }
        if (restoreType == null || restoreType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Restore\":[{\"Error\":\"Missing RESTORE TYPE\"}]}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Restore\":[{\"Error\":\"Clinic not found\"}]}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"Restore\":{\"ClinicIEN\":\"" + clinicIen + "\",\"DateTime\":\"" + dateTime
                + "\",\"RestoreType\":\"" + restoreType + "\",\"Status\":\"RESTORED\"}}"));
    }

    private VistaRpc.RpcResponse searchClinByStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "ClinicAudit");
        }
        String station = req.arg(1);
        String startCode = req.arg(2);
        String endCode = req.arg(3);
        if ((station == null || station.isBlank()) && (startCode == null || startCode.isBlank())) {
            return VistaRpc.RpcResponse.array(rpc, List.of(
                "{\"Clinic\":[{\"Error\":\"Either STATION or STARTING STOP CODE required\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        int cnt = 0;
        for (String ien : iens) {
            String sc = store.piece("SC", ien, "0", 8);
            if (sc == null || sc.isBlank()) {
                continue;
            }
            if (startCode != null && !startCode.isBlank() && sc.compareTo(startCode) < 0) {
                continue;
            }
            if (endCode != null && !endCode.isBlank() && sc.compareTo(endCode) > 0) {
                continue;
            }
            String name = store.piece("SC", ien, "0", 1);
            cnt++;
            lines.add("{\"Clinic\":{\"IEN\":\"" + ien + "\",\"Name\":\"" + name + "\",\"StopCode\":\"" + sc + "\"}}");
            if (cnt >= 100) {
                break;
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Clinic\":[{\"Error\":\"No clinics found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse searchClinicAttributes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Clinic");
        }
        String searchString = req.arg(1);
        if (searchString == null || searchString.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Clinic\":[{\"Error\":\"Missing SEARCHSTRING\"}]}"));
        }
        List<String> matches = store.searchByNamePrefix("SC", searchString, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.piece("SC", ien, "0", 1);
            String abbr = store.piece("SC", ien, "0", 2);
            String len = store.piece("SC", ien, "0", 3);
            lines.add("{\"Clinic\":{\"IEN\":\"" + ien + "\",\"Name\":\"" + name + "\",\"Abbreviation\":\""
                + abbr + "\",\"LengthOfAppointment\":\"" + len + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Clinic\":[{\"Error\":\"No clinics found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse searchClinicSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "slotSearch");
        }
        String clinicIen = req.arg(1);
        String startDate = req.arg(2);
        String length = req.arg(3);
        if (clinicIen == null || clinicIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"slotSearch\":[{\"Error\":\"Missing CLINIC IEN\"}]}"));
        }
        if (startDate == null || startDate.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"slotSearch\":[{\"Error\":\"Missing START DATE\"}]}"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"slotSearch\":[{\"Error\":\"Clinic not found\"}]}"));
        }
        String len = (length == null || length.isBlank()) ? "30" : length;
        return VistaRpc.RpcResponse.array(rpc, List.of(
            "{\"slotSearch\":{\"ClinicIEN\":\"" + clinicIen + "\",\"StartDate\":\"" + startDate
                + "\",\"Length\":\"" + len + "\",\"Slots\":[]}}"));
    }

    private VistaRpc.RpcResponse searchLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Search");
        }
        String letterType = req.arg(1);
        String searchString = req.arg(2);
        if (letterType == null || letterType.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Search\":[{\"Error\":\"Missing LETTER TYPE\"}]}"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD4075");
        for (String ien : iens) {
            String name = store.piece("SD4075", ien, "0", 1);
            if (name == null || name.isBlank()) {
                continue;
            }
            if (searchString != null && !searchString.isBlank()
                && !name.toUpperCase().startsWith(searchString.toUpperCase())) {
                continue;
            }
            lines.add("{\"Search\":{\"IEN\":\"" + ien + "\",\"Name\":\"" + name + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Search\":[{\"Error\":\"No letters found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse searchProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (missingAcheronAuditId(req)) {
            return contextError(rpc, "Provider");
        }
        String searchString = req.arg(1);
        if (searchString == null || searchString.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"Provider\":[{\"Error\":\"Missing SEARCHSTRING\"}]}"));
        }
        String clean = searchString.replace("\r", "").replace("\n", "").replace("\t", "");
        List<String> matches = store.searchByNamePrefix("VA200", clean, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.piece("VA200", ien, "0", 1);
            lines.add("{\"Provider\":{\"DUZ\":\"" + ien + "\",\"Name\":\"" + name + "\"}}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Provider\":[{\"Error\":\"No providers found\"}]}");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }
}