package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S19RpcService implements VistaRpcService {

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
                "MAGG VERIFY ESIG",
                "MAGG WRKS UPDATES",
                "MAGGADDIMAGE",
                "MAGGDGRPD",
                "MAGGHS",
                "MAGGRADREPORT",
                "MAGGRPT",
                "MAGGSUR FILE",
                "MAGGUPREFGET",
                "MAGGUPREFSAVE",
                "MAGJ RADACTIVEEXAMS",
                "MAGJ RADCASEIMAGES",
                "MAGJ RADCASELOCKS",
                "MAGJ RADORDERDISP",
                "MAGJ RADSTATUSUPDATE",
                "MAGN ANNOT STORE STUDY",
                "MAGN DELETE IMAGES BY IEN",
                "MAGN PARAM SET LIST",
                "MAGN SET IMAGES PROPS BY IEN",
                "MAGQ ABP",
                "MAGQ ADD RAID GROUP",
                "MAGQ BP UAT",
                "MAGQ COQ",
                "MAGQ DEL NLOC"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGG VERIFY ESIG" -> verifyEsig(req, store);
            case "MAGG WRKS UPDATES" -> wrksUpdates(req, store);
            case "MAGGADDIMAGE" -> addImage(req, store);
            case "MAGGDGRPD" -> dgrpd(req, store);
            case "MAGGHS" -> healthSummary(req, store);
            case "MAGGRADREPORT" -> radReport(req, store);
            case "MAGGRPT" -> imageReport(req, store);
            case "MAGGSUR FILE" -> surFile(req, store);
            case "MAGGUPREFGET" -> uprefGet(req, store);
            case "MAGGUPREFSAVE" -> uprefSave(req, store);
            case "MAGJ RADACTIVEEXAMS" -> radActiveExams(req, store);
            case "MAGJ RADCASEIMAGES" -> radCaseImages(req, store);
            case "MAGJ RADCASELOCKS" -> radCaseLocks(req, store);
            case "MAGJ RADORDERDISP" -> radOrderDisp(req, store);
            case "MAGJ RADSTATUSUPDATE" -> radStatusUpdate(req, store);
            case "MAGN ANNOT STORE STUDY" -> annotStoreStudy(req, store);
            case "MAGN DELETE IMAGES BY IEN" -> deleteImagesByIen(req, store);
            case "MAGN PARAM SET LIST" -> paramSetList(req, store);
            case "MAGN SET IMAGES PROPS BY IEN" -> setImagesProps(req, store);
            case "MAGQ ABP" -> activeBackgroundProcesses(req, store);
            case "MAGQ ADD RAID GROUP" -> addRaidGroup(req, store);
            case "MAGQ BP UAT" -> bpUat(req, store);
            case "MAGQ COQ" -> coq(req, store);
            case "MAGQ DEL NLOC" -> delNloc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse verifyEsig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sig = req.arg(0);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVALID user number");
        }
        String stored = store.get("VA200", duz, "20.4");
        if (stored == null || stored.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing signature parameters");
        }
        if (sig == null || sig.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid signature");
        }
        if (!stored.equals(sig)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid signature");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Signature verified");
    }

    private VistaRpc.RpcResponse wrksUpdates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Workstation Not on file");
        }
        String name = VistaGlobalStore.pieceOf(data, "^", 1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Workstation Not on file");
        }
        List<String> iens = store.searchByNamePrefix("MAG20061", name, 1);
        String ien = (iens == null || iens.isEmpty()) ? "" : iens.get(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Workstation Not on file");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Workstation updated");
    }

    private VistaRpc.RpcResponse addImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No data supplied");
        }
        String fileIen = VistaGlobalStore.pieceOf(data, "^", 2);
        if (fileIen == null || fileIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Image File pointer");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Image entry added");
    }

    private VistaRpc.RpcResponse dgrpd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^-Cannot Open Workstation Redirection Device"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse healthSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Health Summary Report NOT successful"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String hsType = VistaGlobalStore.pieceOf(data, "^", 2);
        if (dfn == null || dfn.isEmpty() || hsType == null || hsType.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Health Summary Report NOT successful"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rarpt = req.arg(0);
        if (rarpt == null || rarpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid Radiology Report pointer"));
        }
        if (!store.exists("RMPR660", rarpt)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Radiology Report not found"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse imageReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        if (magIen == null || magIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("INVALID Image pointer: ''"));
        }
        String ien = VistaGlobalStore.pieceOf(magIen, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("INVALID Image pointer: '" + magIen + "'"));
        }
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image not found"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse surFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        String data = req.arg(1);
        if (magIen == null || magIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Image IEN");
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Surgery data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Image filed to Surgery");
    }

    private VistaRpc.RpcResponse uprefGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Error: Attempting to access user preference"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^User Preferences returned.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse uprefSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error: Saving user preferences.");
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error: Saving user preferences.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Preferences saved.");
    }

    private VistaRpc.RpcResponse radActiveExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Problem with Exams List Compile--."));
        }
        String data01 = VistaGlobalStore.pieceOf(data, "^", 1);
        if ("99999".equals(data01)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^1~           * * *  Use PATIENT LOOKUP button, or select Exam List tab of interest.  * * *"));
        }
        if ("99998".equals(data01)) {
            String radpt = VistaGlobalStore.pieceOf(data, "^", 2);
            String radfn = VistaGlobalStore.pieceOf(data, "^", 4);
            String radtm = VistaGlobalStore.pieceOf(data, "^", 5);
            if (radpt == null || radpt.isEmpty() || radfn == null || radfn.isEmpty()
                    || radtm == null || radtm.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("0^4~Problem with Exams List Compile--" + data + "."));
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radCaseImages(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid Case Pointer"));
        }
        String radfn = VistaGlobalStore.pieceOf(data, "^", 2);
        String radti = VistaGlobalStore.pieceOf(data, "^", 3);
        String racni = VistaGlobalStore.pieceOf(data, "^", 4);
        if (radfn == null || radfn.isEmpty() || radti == null || radti.isEmpty()
                || racni == null || racni.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid Case Pointer"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radCaseLocks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("4~Invalid Caselock request ()."));
        }
        String openFlag = VistaGlobalStore.pieceOf(data, "^", 1);
        if (!"3".equals(openFlag) && !"4".equals(openFlag) && !"5".equals(openFlag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("4~Invalid Caselock request (" + data + ")."));
        }
        String radfn = VistaGlobalStore.pieceOf(data, "^", 2);
        String radti = VistaGlobalStore.pieceOf(data, "^", 3);
        String racni = VistaGlobalStore.pieceOf(data, "^", 4);
        String rarpt = VistaGlobalStore.pieceOf(data, "^", 5);
        if (radfn == null || radfn.isEmpty() || radti == null || radti.isEmpty()
                || racni == null || racni.isEmpty() || rarpt == null || rarpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("4~Caselock Request contains invalid Case Pointer (" + data + ")."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radOrderDisp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Attempting to display order info"));
        }
        String radfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String radti = VistaGlobalStore.pieceOf(data, "^", 2);
        String racni = VistaGlobalStore.pieceOf(data, "^", 3);
        String rarpt = VistaGlobalStore.pieceOf(data, "^", 4);
        if (radfn == null || radfn.isEmpty() || radti == null || radti.isEmpty() || racni == null || racni.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^4~Request Contains Invalid Case Pointer (" + radfn + " " + radti + " " + racni + " " + rarpt + ")."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radStatusUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        if (params == null || params.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid Status Update parameters"));
        }
        String radfn = VistaGlobalStore.pieceOf(params, "^", 2);
        String radti = VistaGlobalStore.pieceOf(params, "^", 3);
        String racni = VistaGlobalStore.pieceOf(params, "^", 4);
        if (radfn == null || radfn.isEmpty() || radti == null || radti.isEmpty() || racni == null || racni.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid Status Update parameters"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse annotStoreStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String studyUid = req.arg(0);
        String pstateUid = req.arg(1);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No DUZ defined"));
        }
        if (studyUid == null || studyUid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No STUDYID"));
        }
        if (pstateUid == null || pstateUid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No PSTATEUID"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse deleteImagesByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] entries = data.split("\\^", -1);
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String ien = VistaGlobalStore.pieceOf(entry, "^", 1);
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            lines.add(ien + "^1^Image deleted");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse paramSetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            param = "MAG USER PREF";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^OK");
    }

    private VistaRpc.RpcResponse setImagesProps(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] entries = data.split("\\^", -1);
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String ien = VistaGlobalStore.pieceOf(entry, "^", 1);
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            lines.add(ien + "^1^Properties updated");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse activeBackgroundProcesses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wstat = req.arg(0);
        String process = req.arg(1);
        if (wstat == null || wstat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Background Processor parameters on system"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse addRaidGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String number = req.arg(0);
        String place = req.arg(1);
        if (place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No Place specified");
        }
        if (number == null || number.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No count specified");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse bpUat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = req.arg(0);
        if (place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No Place specified");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse coq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse delNloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rloc = req.arg(0);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No DUZ defined");
        }
        if (rloc == null || rloc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No Network Location specified");
        }
        String ien = VistaGlobalStore.pieceOf(rloc, "^", 2);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Network Location entry");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}