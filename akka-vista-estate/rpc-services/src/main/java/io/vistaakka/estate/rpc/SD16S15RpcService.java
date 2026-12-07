package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SD (SCHEDULING) package RPC service for the SD16S15 routine family.
 * Translates the SDES2 / SDOE / SC broker entry points into Java.
 */
public final class SD16S15RpcService implements VistaRpcService {

    private static final String PKG_PREFIX = "SD";
    private static final int PKG_IEN = 16;

    @Override
    public String packagePrefix() {
        return PKG_PREFIX;
    }

    @Override
    public int packageIen() {
        return PKG_IEN;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDES2 SEARCH RECALL CLINICS",
                "SDES2 SEARCH RECALL PROVIDERS",
                "SDES2 UNDO CHECKIN",
                "SDES2 UNDO CHECKOUT",
                "SDES2 UNDO NO-SHOW",
                "SDOE ASSIGNED A DIAGNOSIS",
                "SDOE ASSIGNED A PROCEDURE",
                "SDOE ASSIGNED A PROVIDER",
                "SDOE FIND DIAGNOSIS",
                "SDOE FIND PROCEDURE",
                "SDOE FIND PROVIDER",
                "SDOE GET DIAGNOSES",
                "SDOE GET GENERAL DATA",
                "SDOE GET PRIMARY DIAGNOSIS",
                "SDOE GET PROCEDURES",
                "SDOE GET PROVIDERS",
                "SDOE GET ZERO NODE",
                "SDOE LIST ENCOUNTERS FOR VISIT",
                "SC ACTIVE POSITION ASSIGNMENTS",
                "SC FIND",
                "SC GET ASSOCIATE CLINICS",
                "SC POSITION MEMBERS",
                "SC TEAM LIST",
                "SCMC AUTO INACTIVATION RPT"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES2 SEARCH RECALL CLINICS" -> searchRecallClinics(req, store);
            case "SDES2 SEARCH RECALL PROVIDERS" -> searchRecallProviders(req, store);
            case "SDES2 UNDO CHECKIN" -> undoCheckin(req, store);
            case "SDES2 UNDO CHECKOUT" -> undoCheckout(req, store);
            case "SDES2 UNDO NO-SHOW" -> undoNoShow(req, store);
            case "SDOE ASSIGNED A DIAGNOSIS" -> assignedDiagnosis(req, store);
            case "SDOE ASSIGNED A PROCEDURE" -> assignedProcedure(req, store);
            case "SDOE ASSIGNED A PROVIDER" -> assignedProvider(req, store);
            case "SDOE FIND DIAGNOSIS" -> findDiagnosis(req, store);
            case "SDOE FIND PROCEDURE" -> findProcedure(req, store);
            case "SDOE FIND PROVIDER" -> findProvider(req, store);
            case "SDOE GET DIAGNOSES" -> getDiagnoses(req, store);
            case "SDOE GET GENERAL DATA" -> getGeneralData(req, store);
            case "SDOE GET PRIMARY DIAGNOSIS" -> getPrimaryDiagnosis(req, store);
            case "SDOE GET PROCEDURES" -> getProcedures(req, store);
            case "SDOE GET PROVIDERS" -> getProviders(req, store);
            case "SDOE GET ZERO NODE" -> getZeroNode(req, store);
            case "SDOE LIST ENCOUNTERS FOR VISIT" -> listEncountersForVisit(req, store);
            case "SC ACTIVE POSITION ASSIGNMENTS" -> activePositionAssignments(req, store);
            case "SC FIND" -> scFind(req, store);
            case "SC GET ASSOCIATE CLINICS" -> getAssociateClinics(req, store);
            case "SC POSITION MEMBERS" -> positionMembers(req, store);
            case "SC TEAM LIST" -> teamList(req, store);
            case "SCMC AUTO INACTIVATION RPT" -> autoInactivationReport(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // SDES2 SEARCH RECALL CLINICS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchRecallClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auditId = req.arg(0);
        if (auditId == null || auditId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Missing ACHERON AUDIT ID.\"]}"));
        }
        String search = req.arg(1);
        if (search == null || search.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Search string required\"]}"));
        }
        String trimmed = search.trim();
        if (trimmed.length() < 3 || trimmed.length() > 35) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Search string must be 3-35 characters\"]}"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.searchByNamePrefix("SC", trimmed, 50);
        for (String ien : iens) {
            String name = store.get("SC", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String clinicName = VistaGlobalStore.pieceOf(name, "^", 1);
            out.add(ien + "\u0001" + clinicName);
        }
        if (out.isEmpty()) {
            out.add("Clinic\u0001");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDES2 SEARCH RECALL PROVIDERS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchRecallProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auditId = req.arg(0);
        if (auditId == null || auditId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"Provider\":[\"\"]}"));
        }
        String search = req.arg(1);
        if (search == null || search.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Search string required\"]}"));
        }
        String trimmed = search.trim();
        if (trimmed.length() < 3 || trimmed.length() > 35) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Search string must be 3-35 characters\"]}"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.searchByNamePrefix("VA200", trimmed, 50);
        for (String ien : iens) {
            String name = store.get("VA200", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String provName = VistaGlobalStore.pieceOf(name, "^", 1);
            out.add(ien + "\u0001" + provName);
        }
        if (out.isEmpty()) {
            out.add("Provider\u0001");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDES2 UNDO CHECKIN
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse undoCheckin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auditId = req.arg(0);
        if (auditId == null || auditId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"undoCheckin\":[\"\"]}"));
        }
        String apptIen = req.arg(1);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Appointment IEN required\"],\"undoCheckin\":[\"\"]}"));
        }
        if (!store.exists("SD40961", apptIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Appointment not found\"],\"undoCheckin\":[\"\"]}"));
        }
        String zero = store.get("SD40961", apptIen, "0");
        String checkin = VistaGlobalStore.pieceOf(zero, "^", 3);
        if (checkin == null || checkin.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Error\":[\"Appointment not checked in\"],\"undoCheckin\":[\"\"]}"));
        }
        List<String> out = new ArrayList<>();
        out.add("undoCheckin\u0001" + apptIen);
        out.add("Appointment\u0001" + zero);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDES2 UNDO CHECKOUT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse undoCheckout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auditId = req.arg(0);
        if (auditId == null || auditId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"UndoCheckOut\":[\"\"]}"));
        }
        String apptIen = req.arg(1);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Appointment IEN required\"],\"UndoCheckOut\":[\"\"]}"));
        }
        if (!store.exists("SD40961", apptIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Appointment not found\"],\"UndoCheckOut\":[\"\"]}"));
        }
        String zero = store.get("SD40961", apptIen, "0");
        List<String> out = new ArrayList<>();
        out.add("UndoCheckOut\u0001" + apptIen);
        out.add("Appointment\u0001" + zero);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDES2 UNDO NO-SHOW
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse undoNoShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auditId = req.arg(0);
        if (auditId == null || auditId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Missing ACHERON AUDIT ID.\"],\"UndoNoShow\":[\"\"]}"));
        }
        String apptIen = req.arg(1);
        if (apptIen == null || apptIen.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Appointment IEN required\"],\"UndoNoShow\":[\"\"]}"));
        }
        if (!store.exists("SD40961", apptIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Appointment\":[\"\"],\"Error\":[\"Appointment not found\"],\"UndoNoShow\":[\"\"]}"));
        }
        String zero = store.get("SD40961", apptIen, "0");
        List<String> out = new ArrayList<>();
        out.add("UndoNoShow\u0001" + apptIen);
        out.add("Appointment\u0001" + zero);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDOE ASSIGNED A DIAGNOSIS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse assignedDiagnosis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dx = store.get("SD40961", enc, "802");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (dx != null && !dx.isEmpty()) ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE ASSIGNED A PROCEDURE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse assignedProcedure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cpt = store.get("SD40961", enc, "818");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (cpt != null && !cpt.isEmpty()) ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE ASSIGNED A PROVIDER
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse assignedProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String prv = store.get("SD40961", enc, "1202");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (prv != null && !prv.isEmpty()) ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE FIND DIAGNOSIS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findDiagnosis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        String dxId = req.arg(1);
        if (enc == null || enc.isBlank() || dxId == null || dxId.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dx = store.get("SD40961", enc, "802");
        if (dx == null || dx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean found = false;
        for (String part : dx.split("\\^")) {
            if (part.equals(dxId)) {
                found = true;
                break;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), found ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE FIND PROCEDURE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findProcedure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        String cptId = req.arg(1);
        if (enc == null || enc.isBlank() || cptId == null || cptId.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cpt = store.get("SD40961", enc, "818");
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean found = false;
        for (String part : cpt.split("\\^")) {
            if (part.equals(cptId)) {
                found = true;
                break;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), found ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE FIND PROVIDER
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        String prvId = req.arg(1);
        if (enc == null || enc.isBlank() || prvId == null || prvId.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String prv = store.get("SD40961", enc, "1202");
        if (prv == null || prv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean found = false;
        for (String part : prv.split("\\^")) {
            if (part.equals(prvId)) {
                found = true;
                break;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), found ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // SDOE GET DIAGNOSES
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getDiagnoses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dx = store.get("SD40961", enc, "802");
        if (dx == null || dx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        int idx = 0;
        for (String part : dx.split("\\^")) {
            if (!part.isEmpty()) {
                idx++;
                out.add(idx + "\u0001" + part);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDOE GET GENERAL DATA
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getGeneralData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETGEN^SDOERPC -> GETGEN^SDOEOE builds SDATAOE array, then BUILD^SDOERPC
        // formats each entry as IEN_";;"_value. The zero node is fetched via
        // OE0^SDOEQ which nulls piece 9 (EXTENDED REFERENCE).
        // The BUILD loop iterates over the array subscripts (IENs) of SDATAOE,
        // so the leading token is the actual IEN of the encounter, not the
        // request argument.
        String enc = req.arg(0);
        if (enc == null || enc.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String zero = store.get("SCE", enc, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cleaned = nullPiece(zero, 9);
        List<String> out = new ArrayList<>();
        out.add(enc + ";;" + cleaned);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDOE GET PRIMARY DIAGNOSIS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getPrimaryDiagnosis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pdx = store.get("SD40961", enc, "801");
        if (pdx == null || pdx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = VistaGlobalStore.pieceOf(pdx, "^", 1);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // SDOE GET PROCEDURES
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getProcedures(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cpt = store.get("SD40961", enc, "818");
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        int idx = 0;
        for (String part : cpt.split("\\^")) {
            if (!part.isEmpty()) {
                idx++;
                out.add(idx + "\u0001" + part);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDOE GET PROVIDERS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enc = req.arg(0);
        if (enc == null || enc.isBlank() || !store.exists("SD40961", enc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String prv = store.get("SD40961", enc, "1202");
        if (prv == null || prv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        int idx = 0;
        for (String part : prv.split("\\^")) {
            if (!part.isEmpty()) {
                idx++;
                out.add(idx + "\u0001" + part);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SDOE GET ZERO NODE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getZeroNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETOE^SDOERPC -> GETOE^SDOEOE -> VALOE (checks ^SCE(SDOE,0)) then
        // OE0^SDOEQ which nulls piece 9 (EXTENDED REFERENCE).
        String enc = req.arg(0);
        if (enc == null || enc.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String zero = store.get("SCE", enc, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), nullPiece(zero, 9));
    }

    // ------------------------------------------------------------------
    // SDOE LIST ENCOUNTERS FOR VISIT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse listEncountersForVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // LISTVST^SDOERPC: OPEN, INDEX("VISIT","SET"), VISIT(SDVST,"SET"),
        // CLOSE (SCANCB -> D CB^SDOERPC, ACTIVE, SCAN). The scan callback
        // builds each result line as IEN_";;"_OE0(zero node with piece 9 nulled).
        // The VISIT index is ^SCE("AVST",visit,ien) -- piece 2 of the zero node
        // is NOT the visit pointer; the visit pointer lives in the "AVST" xref.
        String visit = req.arg(0);
        if (visit == null || visit.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.getSubEntries("SCE", "AVST", visit);
        if (iens == null || iens.isEmpty()) {
            // Fallback: scan all SCE entries and match piece 2 of zero node.
            iens = new ArrayList<>();
            for (String ien : store.orderIens("SCE")) {
                String zero = store.get("SCE", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String visitPtr = VistaGlobalStore.pieceOf(zero, "^", 2);
                if (visit.equals(visitPtr)) {
                    iens.add(ien);
                }
            }
        }
        for (String ien : iens) {
            String zero = store.get("SCE", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            out.add(ien + ";;" + nullPiece(zero, 9));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SC ACTIVE POSITION ASSIGNMENTS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse activePositionAssignments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String team = req.arg(3);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        int cnt = 0;
        for (String ien : iens) {
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String posName = VistaGlobalStore.pieceOf(zero, "^", 1);
            String posTeam = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (team != null && !team.isBlank() && !team.equals(posTeam)) {
                continue;
            }
            cnt++;
            out.add(cnt + "\u0001" + ien + "^" + posName + "^" + posTeam);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SC FIND
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse scFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String value = req.arg(4);
        if (file == null || file.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String global = mapFileToGlobal(file);
        if (global == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        if (value == null || value.isBlank()) {
            for (String ien : store.orderIens(global)) {
                String zero = store.get(global, ien, "0");
                if (zero != null && !zero.isEmpty()) {
                    out.add(ien + "\u0001" + VistaGlobalStore.pieceOf(zero, "^", 1));
                }
            }
        } else {
            for (String ien : store.searchByNamePrefix(global, value, 100)) {
                String zero = store.get(global, ien, "0");
                if (zero != null && !zero.isEmpty()) {
                    out.add(ien + "\u0001" + VistaGlobalStore.pieceOf(zero, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String mapFileToGlobal(String file) {
        return switch (file) {
            case "2" -> "VA200";
            case "44" -> "SC";
            case "200" -> "VA200";
            case "404.43" -> "SC";
            case "404.57" -> "SC";
            case "409.68" -> "SD40961";
            default -> null;
        };
    }

    // ------------------------------------------------------------------
    // SC GET ASSOCIATE CLINICS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getAssociateClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entry = req.arg(0);
        if (entry == null || entry.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(cnt + "\u0001" + ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SC POSITION MEMBERS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse positionMembers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        int cnt = 0;
        for (String ien : iens) {
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String posName = VistaGlobalStore.pieceOf(zero, "^", 1);
            String role = VistaGlobalStore.pieceOf(zero, "^", 4);
            String member = VistaGlobalStore.pieceOf(zero, "^", 6);
            cnt++;
            out.add(cnt + "\u0001" + ien + "^" + posName + "^" + role + "^" + member);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SC TEAM LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse teamList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        int idx = 0;
        for (String ien : iens) {
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String team = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (team == null || team.isEmpty()) {
                continue;
            }
            idx++;
            out.add(idx + "\u0001" + team);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // SCMC AUTO INACTIVATION RPT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse autoInactivationReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arg = req.arg(0);
        if (arg == null || arg.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        int num = 0;
        for (String ien : iens) {
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String teamName = VistaGlobalStore.pieceOf(zero, "^", 1);
            String status = VistaGlobalStore.pieceOf(zero, "^", 3);
            num++;
            out.add(num + "\u0001" + ien + "^" + teamName + "^" + status);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * Emulates MUMPS: S $P(X,"^",piece)="" -- nulls out the given 1-based
     * piece of a caret-delimited string, preserving all other pieces.
     */
    private static String nullPiece(String value, int piece) {
        if (value == null) {
            return "";
        }
        String[] parts = value.split("\\^", -1);
        if (piece >= 1 && piece <= parts.length) {
            parts[piece - 1] = "";
        }
        return String.join("^", parts);
    }
}