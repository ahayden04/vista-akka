package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S15RpcService implements VistaRpcService {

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
                "MAG DICOM AUDIT PURGE",
                "MAG DICOM CHECK AE TITLE",
                "MAG DICOM CON SET TELE READER",
                "MAG DICOM CON UNREADLIST GET",
                "MAG DICOM CON UNREADLIST LOCK",
                "MAG DICOM CORRECT VALIDATE",
                "MAG DICOM EXPORT QUEUE HOLD",
                "MAG DICOM GET DFN",
                "MAG DICOM GET MACHINE ID",
                "MAG DICOM GET NEW SOP DB IMAGE",
                "MAG DICOM GET NEXT QUEUE ENTRY",
                "MAG DICOM GET RAD INFO BY ACN",
                "MAG DICOM GET SERVICE INFO",
                "MAG DICOM IMPORTER CHECK UIDS",
                "MAG DICOM IMPORTER DELETE",
                "MAG DICOM IMPORTER LOOKUP",
                "MAG DICOM LIST GLOBAL VARIABLE",
                "MAG DICOM NETWORK STATUS",
                "MAG DICOM NEW SOP DB LOOKUP",
                "MAG DICOM P350 FIX FAIL IMAGES",
                "MAG DICOM P350 FIX ONE IMAGE",
                "MAG DICOM P350 UPDATE FIELDS",
                "MAG DICOM PURGE HL7",
                "MAG DICOM Q/R CLIENT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAG DICOM AUDIT PURGE" -> auditPurge(req, store);
            case "MAG DICOM CHECK AE TITLE" -> checkAeTitle(req, store);
            case "MAG DICOM CON SET TELE READER" -> setTeleReader(req, store);
            case "MAG DICOM CON UNREADLIST GET" -> unreadListGet(req, store);
            case "MAG DICOM CON UNREADLIST LOCK" -> unreadListLock(req, store);
            case "MAG DICOM CORRECT VALIDATE" -> correctValidate(req, store);
            case "MAG DICOM EXPORT QUEUE HOLD" -> exportQueueHold(req, store);
            case "MAG DICOM GET DFN" -> getDfn(req, store);
            case "MAG DICOM GET MACHINE ID" -> getMachineId(req, store);
            case "MAG DICOM GET NEW SOP DB IMAGE" -> getNewSopDbImage(req, store);
            case "MAG DICOM GET NEXT QUEUE ENTRY" -> getNextQueueEntry(req, store);
            case "MAG DICOM GET RAD INFO BY ACN" -> getRadInfoByAcn(req, store);
            case "MAG DICOM GET SERVICE INFO" -> getServiceInfo(req, store);
            case "MAG DICOM IMPORTER CHECK UIDS" -> importerCheckUids(req, store);
            case "MAG DICOM IMPORTER DELETE" -> importerDelete(req, store);
            case "MAG DICOM IMPORTER LOOKUP" -> importerLookup(req, store);
            case "MAG DICOM LIST GLOBAL VARIABLE" -> listGlobalVariable(req, store);
            case "MAG DICOM NETWORK STATUS" -> networkStatus(req, store);
            case "MAG DICOM NEW SOP DB LOOKUP" -> newSopDbLookup(req, store);
            case "MAG DICOM P350 FIX FAIL IMAGES" -> p350FixFailImages(req, store);
            case "MAG DICOM P350 FIX ONE IMAGE" -> p350FixOneImage(req, store);
            case "MAG DICOM P350 UPDATE FIELDS" -> p350UpdateFields(req, store);
            case "MAG DICOM PURGE HL7" -> purgeHl7(req, store);
            case "MAG DICOM Q/R CLIENT" -> qrClient(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse auditPurge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileNum = req.arg(0);
        String date = req.arg(1);
        if (fileNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No file number specified");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No date specified");
        }
        String daysStr = store.piece("MAGDAUDT", fileNum, "0", 4);
        int days = parseIntSafe(daysStr, 0);
        int purged = 0;
        for (String ien : store.orderIens("MAGDAUDT")) {
            if (ien.isEmpty()) {
                continue;
            }
            if (ien.compareTo(date) >= 0) {
                break;
            }
            purged++;
            days--;
        }
        if (days < 1) {
            days = 0;
        }
        String suffix = purged == 1 ? "" : "s";
        return VistaRpc.RpcResponse.single(req.rpcName(), purged + " day" + suffix + " purged.");
    }

    private VistaRpc.RpcResponse checkAeTitle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String title = req.arg(0);
        String location = req.arg(3);
        if (title.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No AE Title specified"));
        }
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-3,No Location specified"));
        }
        List<String> out = new ArrayList<>();
        String upperTitle = title.toUpperCase();
        int match = 0;
        for (String aeIen : store.orderIens("MAGV")) {
            if (aeIen.isEmpty()) {
                continue;
            }
            String aeInst = store.get("MAGV", aeIen, "0");
            if (aeInst == null || aeInst.isEmpty()) {
                continue;
            }
            String locIen = VistaGlobalStore.pieceOf(aeInst, "^", 3);
            if (locIen.isEmpty()) {
                continue;
            }
            String station = store.get("DIC4", locIen, "0");
            String stationNum = station == null ? "" : VistaGlobalStore.pieceOf(station, "^", 1);
            String aeName = VistaGlobalStore.pieceOf(aeInst, "^", 6).toUpperCase();
            if (location.equals(stationNum) && upperTitle.equals(aeName)) {
                match++;
                if (match == 1) {
                    out.add("SERVICE MESSAGE=" + aeInst);
                }
            }
        }
        if (match == 0) {
            out.add("-2,No matching AE Title found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse setTeleReader(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String statNumb = req.arg(0);
        String specIdx = req.arg(1);
        String procIdx = req.arg(2);
        String userPref = req.arg(3);
        if (statNumb.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1, ACQUISITION STATION NUMBER PARAMETER IS NOT DEFINED");
        }
        if (specIdx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2, SPECIALTY PARAMETER IS NOT DEFINED");
        }
        if (procIdx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3, PROCEDURE PARAMETER IS NOT DEFINED");
        }
        if (userPref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4, USER PREFERENCE SELCTION IS NOT DEFINED");
        }
        if (!userPref.equals("0") && !userPref.equals("1")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5, ILLEGAL VALUE FOR USER PREFERENCE: <<" + userPref + ">>");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6, USER (DUZ) #" + duz + " IS NOT DEFINED IN FILE 2006.5849");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1, User preference set for DUZ " + duz);
    }

    private VistaRpc.RpcResponse unreadListGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String statNumb = req.arg(0);
        if (statNumb.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No Acquisition Station Number specified"));
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String acqSite = VistaGlobalStore.pieceOf(data, "^", 2);
            if (!statNumb.equals(acqSite)) {
                continue;
            }
            count++;
            out.add(ien + "^" + data);
        }
        if (count == 0) {
            out.add("-2,No unread entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse unreadListLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String unread = req.arg(0);
        String lockFlag = req.arg(1);
        if (unread.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1|No UNREAD parameter set");
        }
        if (!store.exists("MAG", unread)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2|UNREAD parameter wrong -- ^MAG(2006.5849," + unread + ",0) is undefined");
        }
        String listData = store.get("MAG", unread, "0");
        String status = listData == null ? "" : VistaGlobalStore.pieceOf(listData, "^", 11);
        if (!lockFlag.isEmpty() && !lockFlag.equals("0")) {
            if ("L".equals(status)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-3|Study already locked");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "1|Study locked");
        }
        if (!"L".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4|Study not locked");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1|Study unlocked");
    }

    private VistaRpc.RpcResponse correctValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String menu = req.arg(0);
        int menuVal = parseIntSafe(menu, 0);
        int total = 0;
        int fixed = 0;
        for (String ien : store.orderIens("MAGD")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAGD", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            total++;
            String fixd = store.get("MAGD", ien, "FIXD");
            if (fixd != null && !fixd.isEmpty() && parseIntSafe(fixd, 0) > 0) {
                fixed++;
            }
        }
        String msg = "Validated " + total + " entries, " + fixed + " fixed";
        if (menuVal > 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), msg);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), msg);
    }

    private VistaRpc.RpcResponse exportQueueHold(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String studyIen = req.arg(0);
        String newState = req.arg(1);
        if (studyIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,^MAGDOUTP(2006.574,...) STUDYIEN must be the first input parameter"));
        }
        if (!store.exists("MAGDOUTP", studyIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,^MAGDOUTP(2006.574,...) STUDYIEN \"" + studyIen + "\" is not in the export queue"));
        }
        if (newState.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-3,NEWSTATE must be the second input parameter"));
        }
        if (!newState.equals("HOLD") && !newState.equals("RELEASE") && !newState.equals("RETRY")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-4,NEWSTATE must be either HOLD, RELEASE, or RETRY"));
        }
        String target = newState.equals("HOLD") ? "HOLD" : "WAITING";
        int count = 0;
        for (String imgIen : store.orderIens("MAGDOUTP")) {
            if (imgIen.isEmpty()) {
                continue;
            }
            String imgData = store.get("MAGDOUTP", imgIen, "0");
            if (imgData == null || imgData.isEmpty()) {
                continue;
            }
            String oldState = VistaGlobalStore.pieceOf(imgData, "^", 2);
            if ("SUCCESS".equals(oldState)) {
                continue;
            }
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1," + count + " images set to " + target));
    }

    private VistaRpc.RpcResponse getDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MPI");
        }
        String dfn = store.get("DPT", icn, "0");
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MPI");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(dfn, "^", 1));
    }

    private VistaRpc.RpcResponse getMachineId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0).toUpperCase();
        if (hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Hostname Specified");
        }
        for (String ien : store.orderIens("MAGDICOM")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAGDICOM", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String host = VistaGlobalStore.pieceOf(data, "^", 2);
            if (hostname.equals(host)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getNewSopDbImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String artifactIx = req.arg(0);
        if (artifactIx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid IEN (" + artifactIx + ")");
        }
        String artifactInstIx = "";
        for (String ien : store.orderIens("MAGV")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAGV", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            if (artifactIx.equals(VistaGlobalStore.pieceOf(data, "^", 1))) {
                artifactInstIx = ien;
                break;
            }
        }
        if (artifactInstIx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No data for \"" + artifactIx + "\".");
        }
        String fileRef = store.piece("MAGV", artifactInstIx, "0", 6);
        String diskVolume = store.piece("MAGV", artifactInstIx, "0", 7);
        String physicalRef = store.piece("MAG", diskVolume, "0", 1);
        String filePath = store.piece("MAGV", artifactInstIx, "0", 8);
        return VistaRpc.RpcResponse.single(req.rpcName(), physicalRef + filePath + fileRef);
    }

    private VistaRpc.RpcResponse getNextQueueEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No Origin Specified"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("MAGDOUTP")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAGDOUTP", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(data, "^", 4);
            if (!location.equals(loc)) {
                continue;
            }
            out.add(ien + "^" + data);
            break;
        }
        if (out.isEmpty()) {
            out.add("-2,No queue entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getRadInfoByAcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String acnumb = req.arg(0);
        if (acnumb.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Accession Number specified");
        }
        for (String ien : store.orderIens("RADPT")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("RADPT", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String acc = VistaGlobalStore.pieceOf(data, "^", 1);
            if (acnumb.equals(acc)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ien + "^" + data);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No matching study found");
    }

    private VistaRpc.RpcResponse getServiceInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = "";
        for (String ien : store.orderIens("MAG")) {
            if (!ien.isEmpty()) {
                d0 = ien;
                break;
            }
        }
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Imaging Site Parameters defined");
        }
        String gw = store.get("MAG", d0, "GW");
        if (gw == null || gw.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Imaging Site Parameters defined");
        }
        String p1 = VistaGlobalStore.pieceOf(gw, "^", 1);
        String p2 = VistaGlobalStore.pieceOf(gw, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), p1 + ";" + p2);
    }

    private VistaRpc.RpcResponse importerCheckUids(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uidList = req.arg(0);
        String level = req.arg(1);
        if (uidList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,A list of UIDs must be supplied."));
        }
        if (level.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,Study or SOP Instance level must be specified."));
        }
        if (!level.equals("STUDY") && !level.equals("SOP")) {
            List<String> out = new ArrayList<>();
            out.add("-3,Level must be either \"STUDY\" or \"SOP -- \"");
            out.add("the value \"" + level + "\" was specified.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        String[] uids = uidList.split(",");
        int count = 0;
        for (String uid : uids) {
            if (uid.isEmpty()) {
                continue;
            }
            count++;
            String magIen = "";
            for (String ien : store.orderIens("MAG")) {
                if (ien.isEmpty()) {
                    continue;
                }
                String data = store.get("MAG", ien, "0");
                if (data == null || data.isEmpty()) {
                    continue;
                }
                if (uid.equals(VistaGlobalStore.pieceOf(data, "^", 1))) {
                    magIen = ien;
                    break;
                }
            }
            if (magIen.isEmpty()) {
                out.add(count + "^0");
            } else {
                out.add(count + "^" + magIen);
            }
        }
        if (out.isEmpty()) {
            out.add("-4,Count of UIDs in list must be greater than zero.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse importerDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imageUid = req.arg(0);
        String machId = req.arg(1);
        String filePath = req.arg(2);
        if (imageUid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No IMAGEUID specified"));
        }
        if (machId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,No MACHID specified"));
        }
        if (filePath.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-3,No FILEPATH specified"));
        }
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String uid = VistaGlobalStore.pieceOf(data, "^", 1);
            String host = VistaGlobalStore.pieceOf(data, "^", 2);
            String path = VistaGlobalStore.pieceOf(data, "^", 3);
            if (imageUid.equals(uid) && machId.equals(host) && filePath.equals(path)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1,Entry " + ien + " deleted"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-4,No matching entry found"));
    }

    private VistaRpc.RpcResponse importerLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        if (magIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No MAGIEN specified");
        }
        String data = store.get("MAG", magIen, "0");
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,Entry " + magIen + " not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), data);
    }

    private VistaRpc.RpcResponse listGlobalVariable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wild = req.arg(0);
        String max = req.arg(1);
        String start = req.arg(2);
        if (wild.isEmpty() || !wild.startsWith("^")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,Invalid wild-card: " + wild));
        }
        int maxVal = parseIntSafe(max, 100);
        int startVal = parseIntSafe(start, 0);
        if (startVal < 1) {
            startVal = 0;
        }
        List<String> out = new ArrayList<>();
        String globalName = wild.substring(1);
        int count = 0;
        for (String ien : store.orderIens(globalName)) {
            if (ien.isEmpty()) {
                continue;
            }
            count++;
            if (count <= startVal) {
                continue;
            }
            if (count > startVal + maxVal) {
                break;
            }
            out.add(ien);
        }
        if (out.isEmpty()) {
            out.add("-2,Invalid Global Variable Name " + wild);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse networkStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dest = req.arg(0);
        String status = req.arg(1);
        if (dest.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Network Location Specified");
        }
        int statusVal = status.isEmpty() ? 0 : 1;
        String net = store.piece("MAG", dest, "0", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse newSopDbLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String procIx = req.arg(0);
        if (procIx.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No PROCIX specified"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String proc = VistaGlobalStore.pieceOf(data, "^", 6);
            if (procIx.equals(proc)) {
                out.add(ien + "^" + data);
            }
        }
        if (out.isEmpty()) {
            out.add("-2,No entries found for PROCIX " + procIx);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse p350FixFailImages(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int count = 0;
        long lowestIen = 999999999999999999L;
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String magIen = VistaGlobalStore.pieceOf(data, "^", 1);
            if (magIen.isEmpty()) {
                continue;
            }
            count++;
            long magIenVal = parseLongSafe(magIen, 0);
            if (magIenVal < lowestIen) {
                lowestIen = magIenVal;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse p350FixOneImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        String newStatus = req.arg(1);
        String errorMsg = req.arg(2);
        String sopUid = req.arg(3);
        if (magIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No MAGIEN specified");
        }
        String d0 = "";
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            if (magIen.equals(VistaGlobalStore.pieceOf(data, "^", 1))) {
                d0 = ien;
                break;
            }
        }
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Entry #" + magIen + " not found in file 2006.59935");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse p350UpdateFields(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int completed = 0;
        int updated = 0;
        int notProcessed = 0;
        int error1 = 0;
        int error2 = 0;
        for (String ien : store.orderIens("MAG")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG", ien, "0");
            if (data == null || data.isEmpty()) {
                error1++;
                continue;
            }
            String completedField = VistaGlobalStore.pieceOf(data, "^", 9);
            if (!completedField.isEmpty()) {
                completed++;
                continue;
            }
            String sopUid = VistaGlobalStore.pieceOf(data, "^", 7);
            if (sopUid.isEmpty()) {
                error2++;
                continue;
            }
            String newImageIen = "";
            for (String magIen : store.orderIens("MAG")) {
                if (magIen.isEmpty()) {
                    continue;
                }
                String magData = store.get("MAG", magIen, "0");
                if (magData == null || magData.isEmpty()) {
                    continue;
                }
                if (sopUid.equals(VistaGlobalStore.pieceOf(magData, "^", 1))) {
                    newImageIen = magIen;
                    break;
                }
            }
            if (newImageIen.isEmpty()) {
                notProcessed++;
                continue;
            }
            updated++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "Completed=" + completed + ", Updated=" + updated + ", NotProcessed=" + notProcessed
                        + ", Error1=" + error1 + ", Error2=" + error2);
    }

    private VistaRpc.RpcResponse purgeHl7(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cutoff = req.arg(0);
        if (cutoff.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No CUTOFF specified");
        }
        int purged = 0;
        for (String ien : store.orderIens("MAGDHL7")) {
            if (ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAGDHL7", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(data, "^", 1);
            if (date.isEmpty()) {
                continue;
            }
            if (date.compareTo(cutoff) >= 0) {
                break;
            }
            purged++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(purged));
    }

    private VistaRpc.RpcResponse qrClient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String request = req.arg(0);
        if (request.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No REQUEST specified"));
        }
        List<String> out = new ArrayList<>();
        String[] items = request.split("\\|");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String opcode = VistaGlobalStore.pieceOf(item, "|", 1);
            if ("NEXT".equals(opcode)) {
                out.add("QR-REQUEST^NONE");
            } else {
                out.add("QR-REQUEST^" + item);
            }
        }
        if (out.isEmpty()) {
            out.add("QR-REQUEST^NONE");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static long parseLongSafe(String s, long def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}