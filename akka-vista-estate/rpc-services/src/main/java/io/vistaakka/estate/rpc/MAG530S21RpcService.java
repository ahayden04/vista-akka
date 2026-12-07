package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S21RpcService implements VistaRpcService {

    private static final String STATSEP = "^";
    private static final String OUTSEP = "^";
    private static final String INPUTSEP = "^";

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
            "MAGV ATTACH PAT PROC REF",
            "MAGV ATTACH SERIES",
            "MAGV ATTACH SOP",
            "MAGV ATTACH STUDY",
            "MAGV CREATE DICOM FAILED IMAGE",
            "MAGV CREATE PAT REF",
            "MAGV CREATE WORK ITEM",
            "MAGV DELETE DICOM FAILED IMAGE",
            "MAGV DELETE WORK ITEM",
            "MAGV DICOM SET INSTRUMENT LIST",
            "MAGV DICOM SET MODALITY LIST",
            "MAGV GET NEXT WORK ITEM",
            "MAGV GET RAD PROVIDER",
            "MAGV GET WORK ITEM",
            "MAGV GET WORKLISTS",
            "MAGV IMPORT MEDIA LOG STORE",
            "MAGV IMPORT STUDY LOG REPORT",
            "MAGV IMPORT STUDY LOG STORE",
            "MAGV SET DGW CONFIG",
            "MAGV SET DICOM FAILED IMAGE",
            "MAGV UPDATE IMAGE FILE",
            "MAGV UPDATE PAT PROC REF",
            "MAGV UPDATE PAT REF",
            "MAGV UPDATE SERIES"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "MAGV ATTACH PAT PROC REF" -> attach(req, store, "2005.61", "Procedure Reference");
            case "MAGV ATTACH SERIES" -> attach(req, store, "2005.63", "Image Series");
            case "MAGV ATTACH SOP" -> attach(req, store, "2005.64", "Image SOP Instance");
            case "MAGV ATTACH STUDY" -> attach(req, store, "2005.62", "Image Study");
            case "MAGV CREATE PAT REF" -> attach(req, store, "2005.6", "Patient Reference");
            case "MAGV CREATE DICOM FAILED IMAGE" -> createFailedImage(req, store);
            case "MAGV SET DICOM FAILED IMAGE" -> createFailedImage(req, store);
            case "MAGV CREATE WORK ITEM" -> createWorkItem(req, store);
            case "MAGV DELETE DICOM FAILED IMAGE" -> deleteFailedImage(req, store);
            case "MAGV DELETE WORK ITEM" -> deleteWorkItem(req, store);
            case "MAGV DICOM SET INSTRUMENT LIST" -> setInstrumentList(req, store);
            case "MAGV DICOM SET MODALITY LIST" -> setModalityList(req, store);
            case "MAGV GET NEXT WORK ITEM" -> getNextWorkItem(req, store);
            case "MAGV GET RAD PROVIDER" -> getRadProvider(req, store);
            case "MAGV GET WORK ITEM" -> getWorkItem(req, store);
            case "MAGV GET WORKLISTS" -> getWorklists(req, store);
            case "MAGV IMPORT MEDIA LOG STORE" -> importMediaLogStore(req, store);
            case "MAGV IMPORT STUDY LOG REPORT" -> importStudyLogReport(req, store);
            case "MAGV IMPORT STUDY LOG STORE" -> importStudyLogStore(req, store);
            case "MAGV SET DGW CONFIG" -> setDgwConfig(req, store);
            case "MAGV UPDATE IMAGE FILE" -> updateImageFile(req, store);
            case "MAGV UPDATE PAT PROC REF" -> updateAttach(req, store, "2005.61");
            case "MAGV UPDATE PAT REF" -> updateAttach(req, store, "2005.6");
            case "MAGV UPDATE SERIES" -> updateAttach(req, store, "2005.63");
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse attach(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                        String file, String label) {
        String atts = req.arg(0);
        if (atts == null || atts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No attributes provided"));
        }
        String uid = VistaGlobalStore.pieceOf(atts, INPUTSEP, 1);
        if (uid == null || uid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No UID provided for " + label));
        }
        List<String> out = new ArrayList<>();
        out.add("0" + STATSEP + "Attached to " + label + " file " + file);
        out.add("1" + OUTSEP + uid);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse updateAttach(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                              String file) {
        String atts = req.arg(0);
        String override = req.arg(1);
        if (atts == null || atts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No attributes provided"));
        }
        String ien = VistaGlobalStore.pieceOf(atts, INPUTSEP, 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No IEN provided"));
        }
        boolean exists = store.exists("MAG2005", ien);
        if (!exists && (override == null || override.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-2" + STATSEP + "Record " + ien + " not found in " + file));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
            List.of("0" + STATSEP + "Updated " + file + " IEN " + ien));
    }

    private VistaRpc.RpcResponse createFailedImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String atts = req.arg(0);
        if (atts == null || atts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No FILEPATH identified"));
        }
        String filepath = VistaGlobalStore.pieceOf(atts, INPUTSEP, 1);
        if (filepath == null || filepath.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No FILEPATH identified"));
        }
        List<String> existing = store.searchByNamePrefix("MAG2005", filepath, 1);
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-4" + STATSEP + "Non-unique FILEPATH"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
            List.of("0" + STATSEP + STATSEP + "1"));
    }

    private VistaRpc.RpcResponse deleteFailedImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filepath = req.arg(0);
        if (filepath == null || filepath.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + STATSEP + "No Filepath provided");
        }
        List<String> matches = store.searchByNamePrefix("MAG2005", filepath, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0" + STATSEP + STATSEP);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + STATSEP + STATSEP);
    }

    private VistaRpc.RpcResponse createWorkItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String subtype = req.arg(1);
        String status = req.arg(2);
        String placeId = req.arg(3);
        String priority = req.arg(4);
        String crtUser = req.arg(6);
        String crtApp = req.arg(7);
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6" + STATSEP + "No work item TYPE provided");
        }
        if (subtype == null || subtype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-7" + STATSEP + "No work item SUBTYPE provided");
        }
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-8" + STATSEP + "No work item STATUS provided");
        }
        if (placeId == null || placeId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-9" + STATSEP + "No work item LOCATION provided");
        }
        if (priority == null || priority.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-10" + STATSEP + "No work item PRIORITY provided");
        }
        if ((crtUser == null || crtUser.isEmpty()) && (crtApp == null || crtApp.isEmpty())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-11" + STATSEP + "No work item USER/APPLICATION provided");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0" + STATSEP + "1");
    }

    private VistaRpc.RpcResponse deleteWorkItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + STATSEP + "Work item not found.");
        }
        boolean exists = store.exists("MAG2005", id);
        if (!exists) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1" + STATSEP + "Work item " + id + " not found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
            "0" + STATSEP + "Work item " + id + " deleted.");
    }

    private VistaRpc.RpcResponse setInstrumentList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        String location = req.arg(1);
        if (hostname == null || hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No HostName provided.");
        }
        if (location == null || location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No location provided.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Instrument list updated");
    }

    private VistaRpc.RpcResponse setModalityList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        String location = req.arg(1);
        if (hostname == null || hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No HostName provided.");
        }
        if (location == null || location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No location provided.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Modality list updated");
    }

    private VistaRpc.RpcResponse getNextWorkItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String etype = req.arg(0);
        String expStat = req.arg(1);
        String newStat = req.arg(2);
        String updUser = req.arg(3);
        String updApp = req.arg(4);
        String location = req.arg(5);
        if (etype == null || etype.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "Work Item type not specified"));
        }
        if (expStat == null || expStat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-2" + STATSEP + "Work Item expected status not specified"));
        }
        if (newStat == null || newStat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-3" + STATSEP + "Work Item new status not specified"));
        }
        if ((updUser == null || updUser.isEmpty()) && (updApp == null || updApp.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-4" + STATSEP + "No updated by user/application provided"));
        }
        if (location == null || location.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-5" + STATSEP + "Work Item Place ID not specified"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
            List.of("0" + STATSEP + "No matching work item found"));
    }

    private VistaRpc.RpcResponse getRadProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("1", "-1^No provider matching input."));
        }
        List<String> providers = store.searchByNamePrefix("VA200", input.toUpperCase(), 100);
        if (providers == null || providers.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("1", "-1^No provider matching input."));
        }
        List<String> out = new ArrayList<>();
        out.add(String.valueOf(providers.size()));
        for (String p : providers) {
            out.add(p);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getWorkItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        String expStat = req.arg(1);
        String newStat = req.arg(2);
        String updUser = req.arg(3);
        String updApp = req.arg(4);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No work item ID"));
        }
        if (expStat == null || expStat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-2" + STATSEP + "No expected status"));
        }
        if (newStat == null || newStat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-3" + STATSEP + "No new status"));
        }
        if ((updUser == null || updUser.isEmpty()) && (updApp == null || updApp.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-4" + STATSEP + "No updated by user/application"));
        }
        boolean exists = store.exists("MAG2005", id);
        if (!exists) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-5" + STATSEP + "No work item with matching ID"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
            List.of("0" + STATSEP + "Work item " + id));
    }

    private VistaRpc.RpcResponse getWorklists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("MAG2005");
        List<String> out = new ArrayList<>();
        int count = 0;
        if (iens != null) {
            for (String ien : iens) {
                String name = store.piece("MAG2005", ien, "0", 1);
                String status = store.piece("MAG2005", ien, "0", 2);
                if (name == null) {
                    name = "";
                }
                if (status == null) {
                    status = "";
                }
                count++;
                out.add(name + OUTSEP + status);
            }
        }
        if (count > 0) {
            out.add(0, "0" + STATSEP + count);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse importMediaLogStore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String wkst = req.arg(1);
        String medType = req.arg(2);
        String medValid = req.arg(3);
        String medMsg = req.arg(4);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No user DUZ provided"));
        }
        if (medType == null || medType.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No media type provided"));
        }
        List<String> out = new ArrayList<>();
        out.add("0" + STATSEP + "1");
        out.add("1" + OUTSEP + (wkst == null ? "" : wkst));
        out.add("2" + OUTSEP + (medValid == null ? "" : medValid));
        out.add("3" + OUTSEP + (medMsg == null ? "" : medMsg));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse importStudyLogReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String report = req.arg(0);
        String startDt = req.arg(1);
        String stopDt = req.arg(2);
        if (report == null || report.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "REPORT TYPE NOT SPECIFIED."));
        }
        if (!"0".equals(report) && !"1".equals(report) && !"2".equals(report) && !"3".equals(report)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "REPORT TYPE " + report + " UNDEFINED."));
        }
        List<String> out = new ArrayList<>();
        out.add("0" + STATSEP + (startDt == null ? "" : startDt) + STATSEP + (stopDt == null ? "" : stopDt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse importStudyLogStore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String duz2 = req.arg(1);
        String dfn = req.arg(2);
        String accession = req.arg(3);
        String studyUid = req.arg(4);
        String studyLoc = req.arg(5);
        String studyType = req.arg(6);
        String seriesCount = req.arg(7);
        String mediaIen = req.arg(9);
        String objFail = req.arg(10);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No user DUZ provided"));
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No patient DFN provided"));
        }
        List<String> out = new ArrayList<>();
        out.add("0" + STATSEP + "1");
        out.add("1" + OUTSEP + (duz2 == null ? "" : duz2));
        out.add("2" + OUTSEP + (accession == null ? "" : accession));
        out.add("3" + OUTSEP + (studyUid == null ? "" : studyUid));
        out.add("4" + OUTSEP + (studyLoc == null ? "" : studyLoc));
        out.add("5" + OUTSEP + (studyType == null ? "" : studyType));
        out.add("6" + OUTSEP + (seriesCount == null ? "" : seriesCount));
        out.add("7" + OUTSEP + (mediaIen == null ? "" : mediaIen));
        out.add("8" + OUTSEP + (objFail == null ? "" : objFail));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse setDgwConfig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        String mailgroup = req.arg(1);
        String postoffice = req.arg(2);
        String postport = req.arg(3);
        String location = req.arg(5);
        if (hostname == null || hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No HostName provided.");
        }
        if (mailgroup == null || mailgroup.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No MailGroup provided.");
        }
        if (postoffice == null || postoffice.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No PostOffice provided.");
        }
        if (postport == null || postport.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No PostPort provided.");
        }
        if (location == null || location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1~No Location provided.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0~DGW Config info update ok");
    }

    private VistaRpc.RpcResponse updateImageFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileAtts = req.arg(0);
        String override = req.arg(1);
        if (fileAtts == null || fileAtts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No attributes provided"));
        }
        String ien = VistaGlobalStore.pieceOf(fileAtts, INPUTSEP, 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1" + STATSEP + "No IEN provided"));
        }
        boolean exists = store.exists("MAG2005", ien);
        if (!exists && (override == null || override.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-2" + STATSEP + "Record " + ien + " not found in 2005.65"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
            List.of("0" + STATSEP + "Updated 2005.65 IEN " + ien));
    }
}