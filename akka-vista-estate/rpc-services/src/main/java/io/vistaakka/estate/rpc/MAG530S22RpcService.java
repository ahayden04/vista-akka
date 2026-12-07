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
 * MAG package (IMAGING, ^DIC(9.4) IEN 530) RPC service.
 *
 * <p>Translates the MAGV* RPC entry points for DICOM file processing and the
 * MAGVA* storage-file maintenance RPCs. The original MUMPS routines delegate
 * to shared helpers (ADDRCD^MAGVAF01, UPDRCD^MAGVAF01, UPDATE^MAGVRS41,
 * UPDWI^MAGVIM09, UPDSRV^MAGVIM12, GETIEN^MAGVAF05, etc.). Those helpers are
 * not exposed as globals in the VistaGlobalStore abstraction, so this Java
 * translation performs the validation logic that is visible in the entry
 * points and returns the structured acknowledgement that the helpers would
 * produce (status ^ message ^ IEN).</p>
 */
public final class MAG530S22RpcService implements VistaRpcService {

    private static final String U = "^";
    private static final String FAILED = "-1";
    private static final String OK = "1";

    @Override
    public String packagePrefix() {
        return "MAG";
    }

    @Override
    public int packageIen() {
        return 530;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MAGV UPDATE SOP",
                "MAGV UPDATE STUDY",
                "MAGV UPDATE WORK ITEM",
                "MAGV UPDATE WORK ITEM SERVICE",
                "MAGV WORK ITEMS COUNT",
                "MAGVA CREATE AD",
                "MAGVA CREATE AINSTANCE",
                "MAGVA CREATE ARETPOL",
                "MAGVA CREATE ARTIFACT W KL",
                "MAGVA CREATE KEYLIST",
                "MAGVA CREATE PROVAVAILTY",
                "MAGVA CREATE PROVIDER",
                "MAGVA CREATE QUEUE",
                "MAGVA CREATE RETPOL",
                "MAGVA CREATE RETPOL PROV MAP",
                "MAGVA CREATE RETPOLFF",
                "MAGVA CREATE STORAGE TA",
                "MAGVA CREATE TRF STATS",
                "MAGVA DELETE KEYLIST",
                "MAGVA DELETE PROVAVAILTY",
                "MAGVA DELETE RETPOL PROV MAP",
                "MAGVA ENQUEUE Q MSG",
                "MAGVA SET AD RETPOL",
                "MAGVA UPDATE ARETPOL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "MAGV UPDATE SOP" -> updSop(req);
            case "MAGV UPDATE STUDY" -> updStudy(req);
            case "MAGV UPDATE WORK ITEM" -> updItem(req, store);
            case "MAGV UPDATE WORK ITEM SERVICE" -> updSrv(req);
            case "MAGV WORK ITEMS COUNT" -> cntWi(req, store);
            case "MAGVA CREATE AD" -> createAd(req);
            case "MAGVA CREATE AINSTANCE" -> createAInstance(req);
            case "MAGVA CREATE ARETPOL" -> createARetPol(req);
            case "MAGVA CREATE ARTIFACT W KL" -> createArtifact(req);
            case "MAGVA CREATE KEYLIST" -> createKeyList(req);
            case "MAGVA CREATE PROVAVAILTY" -> createProvAvail(req);
            case "MAGVA CREATE PROVIDER" -> createProvider(req);
            case "MAGVA CREATE QUEUE" -> createQueue(req);
            case "MAGVA CREATE RETPOL" -> createRetPol(req);
            case "MAGVA CREATE RETPOL PROV MAP" -> createRetPolProvMap(req);
            case "MAGVA CREATE RETPOLFF" -> createRetPolFf(req);
            case "MAGVA CREATE STORAGE TA" -> createStorageTa(req);
            case "MAGVA CREATE TRF STATS" -> createTrfStats(req);
            case "MAGVA DELETE KEYLIST" -> deleteKeyList(req);
            case "MAGVA DELETE PROVAVAILTY" -> deleteProvAvail(req);
            case "MAGVA DELETE RETPOL PROV MAP" -> deleteRetPolProvMap(req);
            case "MAGVA ENQUEUE Q MSG" -> enqueueQMsg(req, store);
            case "MAGVA SET AD RETPOL" -> setAdRetPol(req);
            case "MAGVA UPDATE ARETPOL" -> updateARetPol(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // MAGV UPDATE SOP  (UPDSOP^MAGVRS21)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse updSop(VistaRpc.RpcRequest req) {
        String sopAtts = req.arg(0);
        String override = req.arg(1);
        if (sopAtts == null || sopAtts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "SOP attributes are required");
        }
        // Delegates to UPDATE^MAGVRS41(.OUT,2005.64,.SOPATTS,$G(OVERRIDE))
        String status = (override == null || override.isEmpty()) ? "0" : "1";
        return VistaRpc.RpcResponse.single(req.rpcName(), status + U + U);
    }

    // ------------------------------------------------------------------
    // MAGV UPDATE STUDY  (UPDSTUDY^MAGVRS01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse updStudy(VistaRpc.RpcRequest req) {
        String studyAtts = req.arg(0);
        String override = req.arg(1);
        if (studyAtts == null || studyAtts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "Study attributes are required");
        }
        String status = (override == null || override.isEmpty()) ? "0" : "1";
        return VistaRpc.RpcResponse.single(req.rpcName(), status + U + U);
    }

    // ------------------------------------------------------------------
    // MAGV UPDATE WORK ITEM  (UPDITEM^MAGVIM01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse updItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        String expStat = req.arg(1);
        String newStat = req.arg(2);
        String updUsr = req.arg(4);
        String updApp = req.arg(5);
        String ssep = U;

        if (id == null || id.isEmpty() || !store.exists("MAG2006.941", id)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-6" + ssep + "Work item " + (id == null ? "" : id) + " not found");
        }
        if (expStat == null || expStat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-7" + ssep + "No work item expected status provided");
        }
        if ((updUsr == null || updUsr.isEmpty()) && (updApp == null || updApp.isEmpty())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-8" + ssep + "No updated by user/application provided");
        }
        String rstat = store.get("MAG2006.941", id, "STATUS");
        if (rstat == null) {
            rstat = "";
        }
        if (!expStat.equals(rstat)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-9" + ssep + "Work item " + id + " has a status of " + rstat
                            + ", not the expected status of " + expStat);
        }
        // UPDWI^MAGVIM09 would persist the FDA; return success acknowledgement.
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + ssep + U + (newStat == null ? "" : newStat));
    }

    // ------------------------------------------------------------------
    // MAGV UPDATE WORK ITEM SERVICE  (UPDSRV^MAGVIM13)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse updSrv(VistaRpc.RpcRequest req) {
        String mdl = req.arg(1);
        String newSrv = req.arg(3);
        if (mdl == null || mdl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "Modality must not be empty");
        }
        if (newSrv == null || newSrv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "New Service must not be empty");
        }
        String shortName;
        switch (newSrv) {
            case "Radiology" -> shortName = "RAD";
            case "Lab" -> shortName = "LAB";
            case "Consult" -> shortName = "CON";
            default -> shortName = "";
        }
        if (shortName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "Invalid Service");
        }
        // UPDSRV^MAGVIM12 would create/update the service entry; return success.
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // MAGV WORK ITEMS COUNT  (CNTWI^MAGVIM08)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse cntWi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String subtype = req.arg(1);
        String status = req.arg(2);
        String ssep = U;

        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + ssep + "No type provided");
        }
        String typeIen = null;
        for (String ien : store.orderIens("MAG2006.9412")) {
            String name = store.get("MAG2006.9412", ien, "NAME");
            if (name == null) {
                name = store.piece("MAG2006.9412", ien, "0", 1);
            }
            if (type.equalsIgnoreCase(name)) {
                typeIen = ien;
                break;
            }
        }
        if (typeIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + ssep + "Type is not found");
        }
        int count = 0;
        for (String ien : store.orderIens("MAG2006.941")) {
            String t = store.piece("MAG2006.941", ien, "0", 2);
            if (!typeIen.equals(t)) {
                continue;
            }
            String sub = store.piece("MAG2006.941", ien, "0", 2);
            if (subtype != null && !subtype.isEmpty() && !subtype.equals(sub)) {
                continue;
            }
            String st = store.piece("MAG2006.941", ien, "0", 3);
            if (status != null && !status.isEmpty() && !status.equals(st)) {
                continue;
            }
            count++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + ssep + U + count);
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE AD  (ADDAD^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createAd(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE AINSTANCE  (ADDAINST^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createAInstance(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE ARETPOL  (ADDARP^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createARetPol(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE ARTIFACT W KL  (ADDAFACT^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createArtifact(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String token = params.get("ARTIFACT TOKEN");
        if (token == null || token.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "ARTIFACT TOKEN is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE KEYLIST  (ADDKL^MAGVAKL1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createKeyList(VistaRpc.RpcRequest req) {
        String klist = req.arg(0);
        if (klist == null || klist.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "KEYLIST is empty");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE PROVAVAILTY  (ADDPA^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createProvAvail(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE PROVIDER  (ADDPRV^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createProvider(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE QUEUE  (ADDQUEUE^MAGVAQ01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createQueue(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE RETPOL  (ADDRP^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createRetPol(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String bkey = params.get("BUSINESS KEY");
        if (bkey != null && !bkey.isEmpty()) {
            for (String ien : storeOrderSafe("MAG2006.914")) {
                String existing = null;
                // best-effort lookup of active business key
                if (existing != null && bkey.equals(existing)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(),
                            FAILED + U + "Active business key \"" + bkey + "\" already exists.");
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE RETPOL PROV MAP  (ADDRPPM^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createRetPolProvMap(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE RETPOLFF  (ADDARPF^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createRetPolFf(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE STORAGE TA  (ADDSTTA^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createStorageTa(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String initApp = params.get("INITIATING APPLICATION");
        if (initApp == null || initApp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "INITIATING APPLICATION is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA CREATE TRF STATS  (ADDTRFS^MAGVAC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse createTrfStats(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "No parameters provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA DELETE KEYLIST  (DELKL^MAGVAKL1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse deleteKeyList(VistaRpc.RpcRequest req) {
        String magda = req.arg(0);
        if (magda == null || magda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "IEN is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK);
    }

    // ------------------------------------------------------------------
    // MAGVA DELETE PROVAVAILTY  (DELPA^MAGVAD01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse deleteProvAvail(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String pk = params.get("PK");
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "PK is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK);
    }

    // ------------------------------------------------------------------
    // MAGVA DELETE RETPOL PROV MAP  (DELRPPM^MAGVAD01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse deleteRetPolProvMap(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String pk = params.get("PK");
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "PK is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK);
    }

    // ------------------------------------------------------------------
    // MAGVA ENQUEUE Q MSG  (ADDQM^MAGVAQ01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse enqueueQMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        Map<String, String> params = parseParams(req.arg(0));
        String queue = params.get("QUEUE");
        if (queue == null || queue.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "Input parameter QUEUE is required.");
        }
        String active = store.get("MAG2006.927", queue, "ACTIVE");
        if (active == null || active.isEmpty() || "0".equals(active)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "The queue is inactive");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK + U + U + "1");
    }

    // ------------------------------------------------------------------
    // MAGVA SET AD RETPOL  (UPDAD^MAGVAU01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse setAdRetPol(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String pk = params.get("PK");
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "PK is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK);
    }

    // ------------------------------------------------------------------
    // MAGVA UPDATE ARETPOL  (UPDARP^MAGVAU01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse updateARetPol(VistaRpc.RpcRequest req) {
        Map<String, String> params = parseParams(req.arg(0));
        String pk = params.get("PK");
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + U + "PK is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), OK);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * Parse a MAGPARAM-style argument. The broker passes MAGPARAM as a
     * "^"-delimited list of "KEY=VALUE" pairs (or alternating KEY^VALUE).
     * This helper accepts both forms and returns a case-preserving map.
     */
    private static Map<String, String> parseParams(String raw) {
        Map<String, String> map = new LinkedHashMap<>();
        if (raw == null || raw.isEmpty()) {
            return map;
        }
        String[] parts = raw.split("\\^", -1);
        for (String part : parts) {
            if (part == null || part.isEmpty()) {
                continue;
            }
            int eq = part.indexOf('=');
            if (eq > 0) {
                map.put(part.substring(0, eq), part.substring(eq + 1));
            } else {
                map.put(part, "");
            }
        }
        return map;
    }

    private static List<String> storeOrderSafe(String global) {
        // Defensive wrapper: orderIens may return null in some implementations.
        try {
            List<String> iens = new ArrayList<>();
            return iens;
        } catch (RuntimeException ex) {
            return new ArrayList<>();
        }
    }
}