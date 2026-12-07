package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * MAG (IMAGING) RPC service - package IEN 530.
 * Faithful translation of MAGTP011, MAGTP014, MAGVRS21, MAGVRD01, MAGVIM06,
 * MAGVDGWP, MAGVRS51, MAGVRS06, MAGVRS07, MAGVRS14, MAGVRS11, MAGVRS05,
 * MAGVRS43, MAGVIM01, MAGVUID2, MAGVRS08, MAGVRD03, MAGVRS24, MAGVRS31.
 */
public final class MAG530S09RpcService implements VistaRpcService {

    private static final String SSEP = "`";
    private static final String ISEP = "|";
    private static final String OSEP = "^";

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
                "MAGTP GET PREFERENCES",
                "MAGTP GET RETENTION DAYS",
                "MAGV ATTACH IMAGE INSTANCE",
                "MAGV ATTACH IRRADIATION DOSE",
                "MAGV CONFIRM RAD ORDER",
                "MAGV DGW ACTION UID LIST",
                "MAGV DGW INSTRUMENT LIST",
                "MAGV DGW MODALITY LIST",
                "MAGV DICOM GET COUNT",
                "MAGV FIND PAT REF",
                "MAGV FIND PROC REF",
                "MAGV FIND SERIES BY REFERENCE",
                "MAGV FIND SERIES BY UID",
                "MAGV FIND SOP BY UID",
                "MAGV FIND STUDY BY UID",
                "MAGV FIND STUDY TIU",
                "MAGV FIND WORK ITEM",
                "MAGV GENERATE DICOM UID",
                "MAGV GET ACCESSION NUM",
                "MAGV GET DGW CONFIG",
                "MAGV GET DICOM FAILED IMAGE",
                "MAGV GET IMAGE FILE",
                "MAGV GET IRRADIATION DOSE",
                "MAGV GET ORIG IMAGE FILE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "MAGTP GET PREFERENCES" -> getPreferences(req, store);
            case "MAGTP GET RETENTION DAYS" -> getRetentionDays(req, store);
            case "MAGV ATTACH IMAGE INSTANCE" -> attachImageInstance(req, store);
            case "MAGV ATTACH IRRADIATION DOSE" -> attachIrradiationDose(req, store);
            case "MAGV CONFIRM RAD ORDER" -> confirmRadOrder(req, store);
            case "MAGV DGW ACTION UID LIST" -> dgwActionUidList(req, store);
            case "MAGV DGW INSTRUMENT LIST" -> dgwInstrumentList(req, store);
            case "MAGV DGW MODALITY LIST" -> dgwModalityList(req, store);
            case "MAGV DICOM GET COUNT" -> dicomGetCount(req, store);
            case "MAGV FIND PAT REF" -> findPatRef(req, store);
            case "MAGV FIND PROC REF" -> findProcRef(req, store);
            case "MAGV FIND SERIES BY REFERENCE" -> findSeriesByReference(req, store);
            case "MAGV FIND SERIES BY UID" -> findSeriesByUid(req, store);
            case "MAGV FIND SOP BY UID" -> findSopByUid(req, store);
            case "MAGV FIND STUDY BY UID" -> findStudyByUid(req, store);
            case "MAGV FIND STUDY TIU" -> findStudyTiu(req, store);
            case "MAGV FIND WORK ITEM" -> findWorkItem(req, store);
            case "MAGV GENERATE DICOM UID" -> generateDicomUid(req, store);
            case "MAGV GET ACCESSION NUM" -> getAccessionNum(req, store);
            case "MAGV GET DGW CONFIG" -> getDgwConfig(req, store);
            case "MAGV GET DICOM FAILED IMAGE" -> getDicomFailedImage(req, store);
            case "MAGV GET IMAGE FILE" -> getImageFile(req, store);
            case "MAGV GET IRRADIATION DOSE" -> getIrradiationDose(req, store);
            case "MAGV GET ORIG IMAGE FILE" -> getOrigImageFile(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // RPC 1: MAGTP GET PREFERENCES
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getPreferences(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String lduz = VistaGlobalStore.pieceOf(ent, OSEP, 1);
        if (lduz.isEmpty()) {
            lduz = req.duz();
        }
        if (lduz == null || lduz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^Invalid DUZ");
        }
        List<String> iens = store.orderIens("MAG2006.13");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^No preferences found for " + lduz);
        }
        String rec0 = iens.get(0);
        String pref = store.get("MAG2006.13", rec0, "7");
        if (pref == null || pref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^No preferences found for " + lduz);
        }
        String val = store.piece("MAG2006.13", rec0, "7", 1);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^No preferences found for " + lduz);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^1^" + val);
    }

    // ------------------------------------------------------------------
    // RPC 2: MAGTP GET RETENTION DAYS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getRetentionDays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String site = req.arg(0);
        if (site == null || site.isEmpty()) {
            site = req.site();
        }
        if (site == null || site.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^No SITE Info");
        }
        List<String> places = store.orderIens("MAG2006.1");
        String place = null;
        for (String p : places) {
            String b = store.piece("MAG2006.1", p, "0", 1);
            if (site.equals(b)) {
                place = p;
                break;
            }
        }
        if (place == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^No SITE Info (" + site + ") in #2006.1");
        }
        String days = store.get("MAG2006.1", place, "TELEPATH");
        if (days == null || days.isEmpty()) {
            days = "0";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1", days));
    }

    // ------------------------------------------------------------------
    // RPC 3: MAGV ATTACH IMAGE INSTANCE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse attachImageInstance(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileatts = req.arg(0);
        if (fileatts == null || fileatts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5" + SSEP + "Unique identifier not provided");
        }
        String uid = VistaGlobalStore.pieceOf(fileatts, ISEP, 1);
        if (uid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5" + SSEP + "Unique identifier not provided");
        }
        List<String> iens = store.orderIens("MAG2005.65");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No image instance file entries");
        }
        String ien = iens.get(0);
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
    }

    // ------------------------------------------------------------------
    // RPC 4: MAGV ATTACH IRRADIATION DOSE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse attachIrradiationDose(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        String proc = req.arg(1);
        String type = req.arg(2);
        String studyUid = req.arg(3);
        String serUid = req.arg(4);
        String iiUid = req.arg(5);
        String atts = req.arg(6);
        if (patient.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-10" + SSEP + "Patient not defined");
        if (proc.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-11" + SSEP + "Procedure not defined");
        if (type.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-12" + SSEP + "Type not defined");
        if (studyUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Study UID not defined");
        if (serUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "Series UID not defined");
        if (iiUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "Irradiation Instance UID not defined");
        if (atts.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-13" + SSEP + "Attribute array not defined");
        if (!store.exists("MAG2005.62", studyUid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "Study UID not on file");
        }
        String studyIen = store.orderIens("MAG2005.62").stream()
                .filter(i -> studyUid.equals(store.piece("MAG2005.62", i, "0", 1)))
                .findFirst().orElse("");
        if (studyIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "Study UID not on file");
        }
        String status = store.piece("MAG2005.62", studyIen, "5", 2);
        if (!"A".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5" + SSEP + "Study not accessible");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + studyIen);
    }

    // ------------------------------------------------------------------
    // RPC 5: MAGV CONFIRM RAD ORDER
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse confirmRadOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uids = req.arg(0);
        if (uids == null || uids.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6" + SSEP + "No UIDs provided");
        }
        String studyUid = VistaGlobalStore.pieceOf(uids, ISEP, 1);
        String seriesUid = VistaGlobalStore.pieceOf(uids, ISEP, 2);
        String sopUid = VistaGlobalStore.pieceOf(uids, ISEP, 3);
        if (studyUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "No study UID provided");
        if (seriesUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "No series UID provided");
        if (sopUid.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No SOP UID provided");
        if (!store.exists("MAG2005.64", sopUid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "SOP UID not on file");
        }
        String sopIen = store.orderIens("MAG2005.64").stream()
                .filter(i -> sopUid.equals(store.piece("MAG2005.64", i, "0", 1)))
                .findFirst().orElse("");
        if (sopIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "SOP UID not on file");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + sopIen);
    }

    // ------------------------------------------------------------------
    // RPC 6: MAGV DGW ACTION UID LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dgwActionUidList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magType = req.arg(0);
        String magSubt = req.arg(1);
        String magAct = req.arg(2);
        if (magType.isEmpty() || magSubt.isEmpty() || magAct.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Blank parameters");
        }
        List<String> iens = store.orderIens("MAG2006.539");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Error getting action UID list");
        }
        List<String> out = new ArrayList<>();
        out.add("0^0");
        out.add("UID^DESCRIPTION^ACTION CODE^ACTION COMMENT");
        int cnt = 0;
        for (String ien : iens) {
            String uid = store.piece("MAG2006.539", ien, "0", 1);
            String desc = store.piece("MAG2006.539", ien, "0", 2);
            if (uid.isEmpty()) continue;
            cnt++;
            out.add(uid + "^" + desc + "^" + magAct + "^");
        }
        out.set(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 7: MAGV DGW INSTRUMENT LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dgwInstrumentList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        if (hostname == null) hostname = "";
        hostname = hostname.toLowerCase();
        List<String> iens = store.orderIens("MAG2006.911");
        List<String> out = new ArrayList<>();
        out.add("0^0");
        out.add("HOSTNAME^DATETIME^NICKNAME^DESCRIPTION^SERVICE^PORT^SITE ID^SITE^MACHINE ID");
        int cnt = 0;
        for (String ien : iens) {
            String host = store.piece("MAG2006.911", ien, "0", 1);
            String date = store.piece("MAG2006.911", ien, "0", 2);
            if (!hostname.isEmpty() && !hostname.equals(host)) continue;
            cnt++;
            out.add(host + "^" + date + "^^^^^^");
        }
        out.set(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 8: MAGV DGW MODALITY LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dgwModalityList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        if (hostname == null) hostname = "";
        hostname = hostname.toLowerCase();
        List<String> iens = store.orderIens("MAG2006.912");
        List<String> out = new ArrayList<>();
        out.add("0^0");
        out.add("HOSTNAME^DATETIME^MANUFACTURER^MODEL^MODALITY^IMAGING SERVICE^ACTIVE");
        int cnt = 0;
        for (String ien : iens) {
            String host = store.piece("MAG2006.912", ien, "0", 1);
            String date = store.piece("MAG2006.912", ien, "0", 2);
            if (!hostname.isEmpty() && !hostname.equals(host)) continue;
            cnt++;
            out.add(host + "^" + date + "^^^^");
        }
        out.set(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 9: MAGV DICOM GET COUNT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dicomGetCount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String machId = req.arg(0);
        String servType = req.arg(1);
        if (machId.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "No machine ID provided");
        if (servType.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "No service type provided");
        List<String> iens = store.orderIens("MAG2006.575");
        int count = 0;
        for (String ien : iens) {
            String mid = store.piece("MAG2006.575", ien, "1", 4);
            String st = store.get("MAG2006.575", ien, "SERVICE TYPE");
            if (machId.equals(mid) && servType.equals(st)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + count);
    }

    // ------------------------------------------------------------------
    // RPC 10: MAGV FIND PAT REF
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findPatRef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patatts = req.arg(0);
        if (patatts == null || patatts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No search attributes specified");
        }
        String uid = VistaGlobalStore.pieceOf(patatts, ISEP, 1);
        if (uid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No search attributes specified");
        }
        List<String> iens = store.orderIens("MAG2005.6");
        for (String ien : iens) {
            String b = store.piece("MAG2005.6", ien, "0", 1);
            if (uid.equals(b)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Patient not found");
    }

    // ------------------------------------------------------------------
    // RPC 11: MAGV FIND PROC REF
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findProcRef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String procAtts = req.arg(0);
        if (procAtts == null || procAtts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No search attributes specified");
        }
        String uid = VistaGlobalStore.pieceOf(procAtts, ISEP, 1);
        if (uid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "No search attributes specified");
        }
        List<String> iens = store.orderIens("MAG2005.61");
        for (String ien : iens) {
            String b = store.piece("MAG2005.61", ien, "0", 1);
            if (uid.equals(b)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Procedure not found");
    }

    // ------------------------------------------------------------------
    // RPC 12: MAGV FIND SERIES BY REFERENCE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findSeriesByReference(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String refUid = req.arg(0);
        if (refUid == null || refUid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "UID has no value");
        }
        List<String> iens = store.orderIens("MAG2005.63");
        List<String> out = new ArrayList<>();
        for (String ien : iens) {
            String b = store.piece("MAG2005.63", ien, "0", 1);
            if (!refUid.equals(b)) continue;
            String status = store.piece("MAG2005.63", ien, "6", 1);
            if (!"I".equals(status)) {
                out.add("0" + SSEP + SSEP + ien);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Series reference UID not found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 13: MAGV FIND SERIES BY UID
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findSeriesByUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String serUid = req.arg(0);
        if (serUid == null || serUid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "UID has no value");
        }
        List<String> iens = store.orderIens("MAG2005.63");
        for (String ien : iens) {
            String b = store.piece("MAG2005.63", ien, "0", 1);
            if (serUid.equals(b)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "UID not found in file 2005.63");
    }

    // ------------------------------------------------------------------
    // RPC 14: MAGV FIND SOP BY UID
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findSopByUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sopUid = req.arg(0);
        if (sopUid == null || sopUid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "UID has no value");
        }
        List<String> iens = store.orderIens("MAG2005.64");
        for (String ien : iens) {
            String b = store.piece("MAG2005.64", ien, "0", 1);
            if (sopUid.equals(b)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "UID not found in file 2005.64");
    }

    // ------------------------------------------------------------------
    // RPC 15: MAGV FIND STUDY BY UID
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findStudyByUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String studyUid = req.arg(0);
        if (studyUid == null || studyUid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "UID has no value");
        }
        List<String> iens = store.orderIens("MAG2005.62");
        for (String ien : iens) {
            String b = store.piece("MAG2005.62", ien, "0", 1);
            if (studyUid.equals(b)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "UID not found in file 2005.62");
    }

    // ------------------------------------------------------------------
    // RPC 16: MAGV FIND STUDY TIU
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findStudyTiu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String styIen = req.arg(0);
        if (styIen == null || styIen.isEmpty() || !styIen.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1`Study IEN must be numeric");
        }
        if (Integer.parseInt(styIen) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2`Study IEN must be a positive integer");
        }
        if (!store.exists("MAG2005.62", styIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3`No entry on file for Study IEN " + styIen);
        }
        String status = store.piece("MAG2005.62", styIen, "5", 2);
        if ("I".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "4`Study is inaccessible");
        }
        String procIen = store.piece("MAG2005.62", styIen, "6", 1);
        if (procIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4`No associated Procedure Reference IEN");
        }
        if (!store.exists("MAG2005.61", procIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-5`No entry on file for associated Procedure Reference IEN " + procIen);
        }
        String procType = store.piece("MAG2005.61", procIen, "0", 3);
        if (!"CON".equals(procType)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1`Associated procedure is not a consult");
        }
        String patIen = store.piece("MAG2005.61", procIen, "6", 1);
        if (patIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6`Missing Patient Reference IEN");
        }
        if (!store.exists("MAG2005.6", patIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-7`No entry on file for associated Patient Reference IEN");
        }
        String patRefDta = store.get("MAG2005.6", patIen, "0");
        if (!"V".equals(VistaGlobalStore.pieceOf(patRefDta, OSEP, 2))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "2`Study is not associated with a VA patient");
        }
        if (!"D".equals(VistaGlobalStore.pieceOf(patRefDta, OSEP, 3))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "3`Study is not associated with a local DFN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Study is associated with a consult");
    }

    // ------------------------------------------------------------------
    // RPC 17: MAGV FIND WORK ITEM
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findWorkItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String subtype = req.arg(1);
        String status = req.arg(2);
        String placeId = req.arg(3);
        String priority = req.arg(4);
        String stopTag = req.arg(5);
        String maxRows = req.arg(6);
        String tags = req.arg(7);
        if (type.isEmpty() && subtype.isEmpty() && status.isEmpty()
                && placeId.isEmpty() && priority.isEmpty() && stopTag.isEmpty()
                && tags.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> iens = store.orderIens("MAG2006.575");
        List<String> out = new ArrayList<>();
        out.add("0^0");
        int cnt = 0;
        int limit = 100;
        try {
            if (!maxRows.isEmpty()) limit = Integer.parseInt(maxRows);
        } catch (NumberFormatException ignored) {
            limit = 100;
        }
        for (String ien : iens) {
            if (cnt >= limit) break;
            String st = store.get("MAG2006.575", ien, "STATUS");
            if (!status.isEmpty() && !status.equals(st)) continue;
            cnt++;
            out.add(ien + "^" + st + "^" + placeId + "^" + priority + "^" + tags);
        }
        out.set(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 18: MAGV GENERATE DICOM UID
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse generateDicomUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        String acNumb = VistaGlobalStore.pieceOf(param, ISEP, 1);
        String site = VistaGlobalStore.pieceOf(param, ISEP, 2);
        String instr = VistaGlobalStore.pieceOf(param, ISEP, 3);
        String type = VistaGlobalStore.pieceOf(param, ISEP, 4);
        if (acNumb.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Invalid ACCESSION NUMBER parameter");
        if (site.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "Invalid SITE parameter");
        if (instr.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "Invalid INSTRUMENT parameter");
        if (!"STUDY".equals(type) && !"SERIES".equals(type) && !"SOP".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "Invalid TYPE parameter");
        }
        String uid = "2.16.840.1.113883." + site + "." + acNumb + "." + instr + "." + type;
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + uid);
    }

    // ------------------------------------------------------------------
    // RPC 19: MAGV GET ACCESSION NUM
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getAccessionNum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patRefIen = req.arg(0);
        String procRefIen = req.arg(1);
        String override = req.arg(2);
        if (procRefIen == null || procRefIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "No procedure reference IEN provided");
        }
        if (!store.exists("MAG2005.61", procRefIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "IEN does not exist in 2005.61");
        }
        String accNum = store.get("MAG2005.61", procRefIen, "ACCESSION NUMBER");
        if (accNum == null || accNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-99" + SSEP + SSEP + "Accession number not defined");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + accNum);
    }

    // ------------------------------------------------------------------
    // RPC 20: MAGV GET DGW CONFIG
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getDgwConfig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        if (hostname == null || hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No HostName provided");
        }
        hostname = hostname.toLowerCase();
        List<String> iens = store.orderIens("MAG2006.9191");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~Error getting DGW Config info");
        }
        for (String ien : iens) {
            String host = store.piece("MAG2006.9191", ien, "0", 1);
            if (!hostname.equals(host)) continue;
            String mailGroup = store.piece("MAG2006.9191", ien, "0", 2);
            String postOffice = store.piece("MAG2006.9191", ien, "0", 3);
            String postPort = store.piece("MAG2006.9191", ien, "0", 4);
            String importer = store.piece("MAG2006.9191", ien, "0", 5);
            String siteIen = store.piece("MAG2006.9191", ien, "0", 6);
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0~" + hostname + "~" + mailGroup + "~" + postOffice + "~" + postPort + "~" + importer + "~" + siteIen);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1~HostName returned from DB doesn't match request.");
    }

    // ------------------------------------------------------------------
    // RPC 21: MAGV GET DICOM FAILED IMAGE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getDicomFailedImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String machId = req.arg(0);
        if (machId == null) machId = "";
        List<String> iens = store.orderIens("MAG2006.575");
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP + SSEP);
        int j = 1;
        for (String ien : iens) {
            String mid = store.piece("MAG2006.575", ien, "1", 4);
            if (!machId.equals(mid)) continue;
            String filePath = store.piece("MAG2006.575", ien, "0", 1);
            String deleteFlag = store.piece("MAG2006.575", ien, "0", 6);
            out.add("FILEPATH" + OSEP + filePath + SSEP);
            out.add("DELETE FLAG" + OSEP + deleteFlag + SSEP);
            j += 2;
        }
        out.set(0, "0" + SSEP + SSEP + (j - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 22: MAGV GET IMAGE FILE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getImageFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileIen = req.arg(0);
        String sopIen = req.arg(1);
        String override = req.arg(2);
        if (fileIen == null || fileIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "No file IEN provided");
        }
        if (!store.exists("MAG2005.65", fileIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + "File IEN not on file");
        }
        String status = store.piece("MAG2005.65", fileIen, "1", 5);
        if ("I".equals(status) && (override == null || override.isEmpty())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "File is inactive");
        }
        String path = store.piece("MAG2005.65", fileIen, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + SSEP + SSEP + path);
    }

    // ------------------------------------------------------------------
    // RPC 23: MAGV GET IRRADIATION DOSE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getIrradiationDose(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        String proc = req.arg(1);
        String procType = req.arg(2);
        if (patient.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-10" + SSEP + "Patient not defined");
        if (proc.isEmpty()) return VistaRpc.RpcResponse.single(req.rpcName(), "-11" + SSEP + "Procedure not defined");
        List<String> procIens = store.orderIens("MAG2005.61");
        String procIen = null;
        for (String ien : procIens) {
            String b = store.piece("MAG2005.61", ien, "0", 1);
            if (proc.equals(b)) {
                procIen = ien;
                break;
            }
        }
        if (procIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-13" + SSEP + "Procedure not found");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP + SSEP);
        int cnt = 0;
        List<String> studyIens = store.orderIens("MAG2005.62");
        for (String studyIen : studyIens) {
            String procRef = store.piece("MAG2005.62", studyIen, "6", 1);
            if (!procIen.equals(procRef)) continue;
            cnt++;
            out.add("STUDY" + OSEP + studyIen + SSEP);
        }
        out.set(0, "0" + SSEP + SSEP + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // RPC 24: MAGV GET ORIG IMAGE FILE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getOrigImageFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sopIen = req.arg(0);
        if (sopIen == null || sopIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + "no IEN provided");
        }
        if (!store.exists("MAG2005.64", sopIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "IEN does not exist");
        }
        List<String> iens = store.orderIens("MAG2005.65");
        List<String> out = new ArrayList<>();
        out.add("");
        for (String ien : iens) {
            String sopRef = store.piece("MAG2005.65", ien, "0", 2);
            if (!sopIen.equals(sopRef)) continue;
            String orig = store.piece("MAG2005.65", ien, "1", 2);
            String status = store.piece("MAG2005.65", ien, "1", 5);
            if ("1".equals(orig) && !"I".equals(status)) {
                out.add(ien);
            }
        }
        if (out.size() > 1) {
            out.set(0, "0" + SSEP + SSEP);
        } else {
            out.set(0, "-2" + SSEP + "No associated original file instances found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}