package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SDES2 Scheduling RPC service (package SD, ^DIC(9.4) IEN 16).
 * Faithful translation of the SDES2* MUMPS entrypoints into a single
 * VistaRpcService. All handlers are defensive against missing/empty input.
 */
public final class SD16S12RpcService implements VistaRpcService {

    private static final String PKG = "SD";
    private static final int PKG_IEN = 16;

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return PKG_IEN;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDES2 GET APPTS BY CLIN LIST",
                "SDES2 GET APPTS BY CLINIC IEN",
                "SDES2 GET APPTS BY CLN RES IEN",
                "SDES2 GET APPTS BY PAT DFN2",
                "SDES2 GET APPTS BY PATIENT DFN",
                "SDES2 GET APPTS CLINIEN LIST",
                "SDES2 GET CANCELLED SLOTS",
                "SDES2 GET CLINIC AVAIL BY SVC",
                "SDES2 GET CLINIC BY STOP CODE",
                "SDES2 GET CLINIC GRPS BY STN",
                "SDES2 GET CLINIC INFO",
                "SDES2 GET CLINICS BY CLIN LIST",
                "SDES2 GET CLINICS BY PROVIDER",
                "SDES2 GET CLINICS BY STATION",
                "SDES2 GET CLN GRPS BY CLN IEN",
                "SDES2 GET CONSULT BY IEN",
                "SDES2 GET CONSULTS BY DFN",
                "SDES2 GET CONTACT ATTEMPTS",
                "SDES2 GET DEMOGRAPHICS",
                "SDES2 GET DISP CONT ATTEMPTS",
                "SDES2 GET DIVISION LIST",
                "SDES2 GET ELIGIBILITY CODES",
                "SDES2 GET EXPANDED ENTRY"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "SDES2 GET APPTS BY CLIN LIST" -> apptsByClinList(req, store);
            case "SDES2 GET APPTS BY CLINIC IEN" -> apptsByClinicIen(req, store);
            case "SDES2 GET APPTS BY CLN RES IEN" -> apptsByClnResIen(req, store);
            case "SDES2 GET APPTS BY PAT DFN2" -> apptsByPatDfn2(req, store);
            case "SDES2 GET APPTS BY PATIENT DFN" -> apptsByPatientDfn(req, store);
            case "SDES2 GET APPTS CLINIEN LIST" -> apptsClinicIenList(req, store);
            case "SDES2 GET CANCELLED SLOTS" -> cancelledSlots(req, store);
            case "SDES2 GET CLINIC AVAIL BY SVC" -> clinicAvailBySvc(req, store);
            case "SDES2 GET CLINIC BY STOP CODE" -> clinicByStopCode(req, store);
            case "SDES2 GET CLINIC GRPS BY STN" -> clinicGrpsByStn(req, store);
            case "SDES2 GET CLINIC INFO" -> clinicInfo(req, store);
            case "SDES2 GET CLINICS BY CLIN LIST" -> clinicsByClinList(req, store);
            case "SDES2 GET CLINICS BY PROVIDER" -> clinicsByProvider(req, store);
            case "SDES2 GET CLINICS BY STATION" -> clinicsByStation(req, store);
            case "SDES2 GET CLN GRPS BY CLN IEN" -> clnGrpsByClnIen(req, store);
            case "SDES2 GET CONSULT BY IEN" -> consultByIen(req, store);
            case "SDES2 GET CONSULTS BY DFN" -> consultsByDfn(req, store);
            case "SDES2 GET CONTACT ATTEMPTS" -> contactAttempts(req, store);
            case "SDES2 GET DEMOGRAPHICS" -> demographics(req, store);
            case "SDES2 GET DISP CONT ATTEMPTS" -> dispContAttempts(req, store);
            case "SDES2 GET DIVISION LIST" -> divisionList(req, store);
            case "SDES2 GET ELIGIBILITY CODES" -> eligibilityCodes(req, store);
            case "SDES2 GET EXPANDED ENTRY" -> expandedEntry(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by SD16S12RpcService");
        };
    }

    // ---- helpers -----------------------------------------------------------

    private static boolean blank(String s) {
        return s == null || s.isEmpty();
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String jsonEscape(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }

    private static String jsonObj(Map<String, String> fields) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> e : fields.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(jsonEscape(e.getKey())).append("\":\"")
              .append(jsonEscape(e.getValue())).append('"');
        }
        return sb.append('}').toString();
    }

    private static String jsonArr(List<String> objs) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < objs.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append(objs.get(i));
        }
        return sb.append(']').toString();
    }

    /**
     * Build the SDES2 BUILDJSON-style error envelope:
     *   {"<Section>":<value>,"Error":["<msg>",...]}
     * where <value> is either "" (empty string) or an array of "" entries.
     */
    private static String buildJsonError(String section, String sectionValue, List<String> errors) {
        StringBuilder sb = new StringBuilder("{");
        sb.append('"').append(jsonEscape(section)).append("\":").append(sectionValue);
        sb.append(",\"Error\":[");
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append('"').append(jsonEscape(errors.get(i))).append('"');
        }
        sb.append("]}");
        return sb.toString();
    }

    private static String buildJsonError(String section, String sectionValue, String error) {
        List<String> errs = new ArrayList<>();
        errs.add(error);
        return buildJsonError(section, sectionValue, errs);
    }

    /**
     * VALCONTEXT^SDES2VALCONTEXT: requires ACHERON AUDIT ID and USER DUZ.
     * Returns null if valid, otherwise the error message.
     */
    private static String validateContext(VistaRpc.RpcRequest req) {
        String auditId = req.arg(0);
        if (blank(auditId)) {
            return "Missing ACHERON AUDIT ID.";
        }
        String duz = req.arg(1);
        if (blank(duz)) {
            return "Missing USER DUZ in SDCONTEXT";
        }
        return null;
    }

    private static String clinicName(VistaGlobalStore store, String ien) {
        if (blank(ien)) {
            return "";
        }
        String name = store.get("SC", ien, "0");
        return VistaGlobalStore.pieceOf(name, "^", 1);
    }

    private static String clinicStatus(VistaGlobalStore store, String ien) {
        String node = store.get("SC", ien, "0");
        String status = VistaGlobalStore.pieceOf(node, "^", 2);
        return "C".equals(status) ? "ACTIVE" : "INACTIVE";
    }

    private static String clinicStopCode(VistaGlobalStore store, String ien) {
        String node = store.get("SC", ien, "0");
        return VistaGlobalStore.pieceOf(node, "^", 7);
    }

    private static String clinicDivision(VistaGlobalStore store, String ien) {
        String node = store.get("SC", ien, "0");
        return VistaGlobalStore.pieceOf(node, "^", 15);
    }

    private static String clinicAbbrev(VistaGlobalStore store, String ien) {
        String node = store.get("SC", ien, "0");
        return VistaGlobalStore.pieceOf(node, "^", 2);
    }

    private static String buildClinicRecord(VistaGlobalStore store, String ien) {
        Map<String, String> f = new LinkedHashMap<>();
        f.put("ClinicIEN", nz(ien));
        f.put("ClinicName", clinicName(store, ien));
        f.put("Abbreviation", clinicAbbrev(store, ien));
        f.put("ClinicStatus", clinicStatus(store, ien));
        f.put("PrimaryStopCode", clinicStopCode(store, ien));
        f.put("DivisionIEN", clinicDivision(store, ien));
        return jsonObj(f);
    }

    private static String buildApptRecord(VistaGlobalStore store, String apptIen) {
        String node = store.get("SDEC", apptIen, "0");
        Map<String, String> f = new LinkedHashMap<>();
        f.put("AppointmentIEN", nz(apptIen));
        f.put("PatientDFN", VistaGlobalStore.pieceOf(node, "^", 1));
        f.put("ClinicIEN", VistaGlobalStore.pieceOf(node, "^", 2));
        f.put("AppointmentDate", VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 3)));
        f.put("Status", VistaGlobalStore.pieceOf(node, "^", 4));
        return jsonObj(f);
    }

    private static List<String> collectAppts(VistaGlobalStore store, String index, String key) {
        List<String> out = new ArrayList<>();
        if (blank(key)) {
            return out;
        }
        List<String> iens = store.orderIens("SDEC");
        for (String ien : iens) {
            String node = store.get("SDEC", ien, "0");
            String idxVal = VistaGlobalStore.pieceOf(node, "^", "APTDT".equals(index) ? 1 : 2);
            if (key.equals(idxVal)) {
                out.add(buildApptRecord(store, ien));
            }
        }
        return out;
    }

    // ---- RPC handlers ------------------------------------------------------

    private VistaRpc.RpcResponse apptsByClinList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            // APPTBYCLINICLIST^SDES2CLINICLIST:
            //   I $D(ERRORS) S ERRORS("Clinics")="" D BUILDJSON^SDES2JSON(.RETNJSON,.ERRORS) Q
            // BUILDJSON emits {"Clinics":"","Error":["<msg>"]}
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinics", "\"\"", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen)) {
            // VALPARAM: no clinic array -> ERRLOG 18, then BUILDCLINICS not reached;
            // MUMPS sets ERRORS("Clinics")="" and BUILDJSON emits {"Clinics":"","Error":[...]}
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinics", "\"\"", "No clinic array to build"));
        }
        List<String> appts = collectAppts(store, "ARSRC", clinicIen);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinics\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinics\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse apptsByClinicIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen) || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", "Invalid ClinicIEN"));
        }
        List<String> appts = collectAppts(store, "ARSRC", clinicIen);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse apptsByClnResIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", err));
        }
        String resourceIen = req.arg(2);
        if (blank(resourceIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", "Missing ResourceIEN"));
        }
        List<String> appts = collectAppts(store, "ARSRC", resourceIen);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse apptsByPatDfn2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", err));
        }
        String dfn = req.arg(2);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", "Invalid Patient DFN"));
        }
        List<String> appts = collectAppts(store, "APTDT", dfn);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse apptsByPatientDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", err));
        }
        String dfn = req.arg(2);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Appointment", "[\"\"]", "Invalid Patient DFN"));
        }
        List<String> appts = collectAppts(store, "APTDT", dfn);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse apptsClinicIenList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinics", "\"\"", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinics", "\"\"", "Missing ClinicIEN"));
        }
        List<String> appts = collectAppts(store, "ARSRC", clinicIen);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appointment\":" + jsonArr(appts) + "}");
    }

    private VistaRpc.RpcResponse cancelledSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("CancelledSlots", "[\"\"]", err));
        }
        String clinicIen = req.arg(2);
        String start = req.arg(3);
        String end = req.arg(4);
        if (blank(clinicIen) || blank(start) || blank(end)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("CancelledSlots", "[\"\"]",
                            "Missing CLINICIEN, SDESSTART, or SDESENDDATE"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("CancelledSlots", "[\"\"]", "Invalid CLINICIEN"));
        }
        List<String> slots = new ArrayList<>();
        for (String ien : store.orderIens("SDEC")) {
            String node = store.get("SDEC", ien, "0");
            String c = VistaGlobalStore.pieceOf(node, "^", 2);
            String status = VistaGlobalStore.pieceOf(node, "^", 4);
            if (clinicIen.equals(c) && "CANCELLED".equalsIgnoreCase(status)) {
                slots.add(buildApptRecord(store, ien));
            }
        }
        if (slots.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"CancelledSlots\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"CancelledSlots\":" + jsonArr(slots) + "}");
    }

    private VistaRpc.RpcResponse clinicAvailBySvc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicAvailability", "[\"\"]", err));
        }
        String station = req.arg(2);
        String primaryAmis = req.arg(3);
        if (blank(station)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicAvailability", "[\"\"]", "Missing STATION"));
        }
        List<String> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String stop = clinicStopCode(store, ien);
            if (blank(primaryAmis) || primaryAmis.equals(stop)) {
                clinics.add(buildClinicRecord(store, ien));
            }
        }
        if (clinics.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ClinicAvailability\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ClinicAvailability\":" + jsonArr(clinics) + "}");
    }

    private VistaRpc.RpcResponse clinicByStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "[\"\"]", err));
        }
        String primary = req.arg(2);
        String credit = req.arg(3);
        if (blank(primary) && blank(credit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "[\"\"]", "Missing PRIMARY STOP CODE"));
        }
        List<String> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String stop = clinicStopCode(store, ien);
            if ((!blank(primary) && primary.equals(stop))
                    || (!blank(credit) && credit.equals(stop))) {
                clinics.add(buildClinicRecord(store, ien));
            }
        }
        if (clinics.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":" + jsonArr(clinics) + "}");
    }

    private VistaRpc.RpcResponse clinicGrpsByStn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicGroups", "[\"\"]", err));
        }
        String station = req.arg(2);
        if (blank(station)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicGroups", "[\"\"]", "Missing STATION NUMBER"));
        }
        List<String> groups = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String div = clinicDivision(store, ien);
            if (station.equals(div)) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("ClinicIEN", nz(ien));
                f.put("ClinicName", clinicName(store, ien));
                f.put("Station", div);
                groups.add(jsonObj(f));
            }
        }
        if (groups.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ClinicGroups\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ClinicGroups\":" + jsonArr(groups) + "}");
    }

    private VistaRpc.RpcResponse clinicInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "\"\"", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen) || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "\"\"", "Invalid ClinicIEN"));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":" + buildClinicRecord(store, clinicIen) + "}");
    }

    private VistaRpc.RpcResponse clinicsByClinList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "\"\"", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "\"\"", "Missing ClinicIEN"));
        }
        List<String> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (clinicIen.equals(ien)) {
                clinics.add(buildClinicRecord(store, ien));
            }
        }
        if (clinics.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":" + jsonArr(clinics) + "}");
    }

    private VistaRpc.RpcResponse clinicsByProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            // MUMPS: S ERRORS("Provider",1)="" D BUILDJSON^SDES2JSON(.SDRETURN,.ERRORS)
            // BUILDJSON emits {"Error":[...],"Provider":[""]}
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"" + jsonEscape(err) + "\"],\"Provider\":[\"\"]}");
        }
        String providerIen = req.arg(2);
        if (blank(providerIen) || !store.exists("VA200", providerIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid PROVIDER IEN\"],\"Provider\":[\"\"]}");
        }
        List<String> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String prov = VistaGlobalStore.pieceOf(store.get("SC", ien, "0"), "^", 12);
            if (providerIen.equals(prov)) {
                clinics.add(buildClinicRecord(store, ien));
            }
        }
        if (clinics.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Provider\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Provider\":" + jsonArr(clinics) + "}");
    }

    private VistaRpc.RpcResponse clinicsByStation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "[\"\"]", err));
        }
        String station = req.arg(2);
        if (blank(station)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Clinic", "[\"\"]", "Missing STATION NUMBER"));
        }
        List<String> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String div = clinicDivision(store, ien);
            if (station.equals(div)) {
                clinics.add(buildClinicRecord(store, ien));
            }
        }
        if (clinics.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Clinic\":" + jsonArr(clinics) + "}");
    }

    private VistaRpc.RpcResponse clnGrpsByClnIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicGroups", "[\"\"]", err));
        }
        String clinicIen = req.arg(2);
        if (blank(clinicIen) || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicGroups", "[\"\"]", "Invalid CLINIC IEN"));
        }
        if (!"C".equals(VistaGlobalStore.pieceOf(store.get("SC", clinicIen, "0"), "^", 2))) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ClinicGroups", "[\"\"]", "Clinic is not a valid clinic type"));
        }
        Map<String, String> f = new LinkedHashMap<>();
        f.put("ClinicIEN", nz(clinicIen));
        f.put("ClinicName", clinicName(store, clinicIen));
        f.put("DivisionIEN", clinicDivision(store, clinicIen));
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ClinicGroups\":[" + jsonObj(f) + "]}");
    }

    private VistaRpc.RpcResponse consultByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"" + jsonEscape(err) + "\"],\"Request\":[\"\"]}");
        }
        String consultIen = req.arg(2);
        if (blank(consultIen) || !store.exists("GMR1208", consultIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Request", "[\"\"]", "Invalid CONSULT IEN"));
        }
        String node = store.get("GMR1208", consultIen, "0");
        Map<String, String> f = new LinkedHashMap<>();
        f.put("ConsultIEN", nz(consultIen));
        f.put("PatientDFN", VistaGlobalStore.pieceOf(node, "^", 1));
        f.put("Status", VistaGlobalStore.pieceOf(node, "^", 8));
        f.put("IFCRole", VistaGlobalStore.pieceOf(node, "^", 125));
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":" + jsonObj(f) + "}");
    }

    private VistaRpc.RpcResponse consultsByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"" + jsonEscape(err) + "\"],\"Request\":[\"\"]}");
        }
        String dfn = req.arg(2);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Request", "[\"\"]", "Invalid PATIENT IEN"));
        }
        List<String> consults = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String node = store.get("GMR1208", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            String status = VistaGlobalStore.pieceOf(node, "^", 8);
            String role = VistaGlobalStore.pieceOf(node, "^", 125);
            if (dfn.equals(pat)
                    && ("PENDING".equalsIgnoreCase(status) || "ACTIVE".equalsIgnoreCase(status))
                    && !"PLACER".equalsIgnoreCase(role)) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("ConsultIEN", nz(ien));
                f.put("PatientDFN", pat);
                f.put("Status", status);
                f.put("IFCRole", role);
                consults.add(jsonObj(f));
            }
        }
        if (consults.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Request\":" + jsonArr(consults) + "}");
    }

    private VistaRpc.RpcResponse contactAttempts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Contact", "[\"\"]", err));
        }
        String reqType = req.arg(2);
        String reqIen = req.arg(3);
        if (blank(reqType) || blank(reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Contact", "[\"\"]", "Missing request type or IEN"));
        }
        List<String> contacts = new ArrayList<>();
        for (String ien : store.orderIens("SDEC")) {
            String node = store.get("SDEC", ien, "0");
            String type = VistaGlobalStore.pieceOf(node, "^", 5);
            String ref = VistaGlobalStore.pieceOf(node, "^", 6);
            if (reqType.equals(type) && reqIen.equals(ref)) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("ContactIEN", nz(ien));
                f.put("RequestType", type);
                f.put("RequestIEN", ref);
                contacts.add(jsonObj(f));
            }
        }
        if (contacts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Contact\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Contact\":" + jsonArr(contacts) + "}");
    }

    private VistaRpc.RpcResponse demographics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Demographics\":\"\",\"Error\":[\"" + jsonEscape(err) + "\"]}");
        }
        List<String> races = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            Map<String, String> f = new LinkedHashMap<>();
            f.put("IEN", nz(ien));
            f.put("Name", VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1));
            races.add(jsonObj(f));
        }
        Map<String, String> out = new LinkedHashMap<>();
        out.put("Race", jsonArr(races));
        out.put("Ethnicity", "[]");
        out.put("Religion", "[]");
        out.put("MaritalStatus", "[]");
        return VistaRpc.RpcResponse.single(req.rpcName(), jsonObj(out));
    }

    private VistaRpc.RpcResponse dispContAttempts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Contact", "[\"\"]", err));
        }
        String dfn = req.arg(2);
        if (blank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Contact", "[\"\"]", "Invalid PATIENT DFN"));
        }
        List<String> contacts = new ArrayList<>();
        for (String ien : store.orderIens("SDEC")) {
            String node = store.get("SDEC", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (dfn.equals(pat)) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("ContactIEN", nz(ien));
                f.put("PatientDFN", pat);
                contacts.add(jsonObj(f));
            }
        }
        if (contacts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Contact\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Contact\":" + jsonArr(contacts) + "}");
    }

    private VistaRpc.RpcResponse divisionList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("Division", "[\"\"]", err));
        }
        String searchTerm = req.arg(2);
        List<String> divisions = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String name = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1);
            if (blank(searchTerm) || name.toUpperCase().startsWith(searchTerm.toUpperCase())) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("DivisionIEN", nz(ien));
                f.put("DivisionName", name);
                divisions.add(jsonObj(f));
            }
        }
        if (divisions.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Division\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Division\":" + jsonArr(divisions) + "}");
    }

    private VistaRpc.RpcResponse eligibilityCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("EligibilityCodes", "[\"\"]", err));
        }
        String name = req.arg(2);
        List<String> codes = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String codeName = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1);
            if (blank(name) || name.equalsIgnoreCase(codeName)) {
                Map<String, String> f = new LinkedHashMap<>();
                f.put("EligibilityCodeIEN", nz(ien));
                f.put("EligibilityCodeName", codeName);
                codes.add(jsonObj(f));
            }
        }
        if (codes.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"EligibilityCodes\":[]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"EligibilityCodes\":" + jsonArr(codes) + "}");
    }

    private VistaRpc.RpcResponse expandedEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String err = validateContext(req);
        if (err != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"" + jsonEscape(err) + "\"]}");
        }
        String apptIen = req.arg(2);
        if (blank(apptIen) || !store.exists("SDEC", apptIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    buildJsonError("ExpandedEntry", "[\"\"]", "Invalid APPOINTMENT IEN"));
        }
        String node = store.get("SDEC", apptIen, "0");
        Map<String, String> f = new LinkedHashMap<>();
        f.put("AppointmentIEN", nz(apptIen));
        f.put("PatientDFN", VistaGlobalStore.pieceOf(node, "^", 1));
        f.put("ClinicIEN", VistaGlobalStore.pieceOf(node, "^", 2));
        f.put("AppointmentDate", VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 3)));
        f.put("Status", VistaGlobalStore.pieceOf(node, "^", 4));
        f.put("VisitFileIEN", VistaGlobalStore.pieceOf(node, "^", 7));
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"ExpandedEntry\":" + jsonObj(f) + "}");
    }
}