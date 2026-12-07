package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S18RpcService implements VistaRpcService {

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
                "MAG3 TIU IMAGE",
                "MAG3 TIU NEW",
                "MAG3 TIU SIGN RECORD",
                "MAG4 ADD IMAGE",
                "MAG4 CP UPDATE CONSULT",
                "MAG4 CT PRESETS SAVE",
                "MAG4 FILTER DELETE",
                "MAG4 FILTER SAVE",
                "MAG4 INDEX GET EVENT",
                "MAG4 POST PROCESS ACTIONS",
                "MAG4 POST PROCESSING",
                "MAG4 VALIDATE DATA",
                "MAG4 VERSION STATUS",
                "MAGG GET TIMEOUT",
                "MAGG IMAGE DELETE",
                "MAGG IMAGE LOCK",
                "MAGG IMAGE SET PROPERTIES",
                "MAGG IMAGE STATISTICS BY USER",
                "MAGG IMAGE STATISTICS QUE",
                "MAGG IMAGE UNLOCK",
                "MAGG IS DOC CLASS",
                "MAGG LOGOFF",
                "MAGG MED NEW",
                "MAGG MULTI IMAGE PRINT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG3 TIU IMAGE" -> tiuImage(req, store);
            case "MAG3 TIU NEW" -> tiuNew(req, store);
            case "MAG3 TIU SIGN RECORD" -> tiuSign(req, store);
            case "MAG4 ADD IMAGE" -> addImage(req, store);
            case "MAG4 CP UPDATE CONSULT" -> cpUpdateConsult(req, store);
            case "MAG4 CT PRESETS SAVE" -> ctPresetsSave(req, store);
            case "MAG4 FILTER DELETE" -> filterDelete(req, store);
            case "MAG4 FILTER SAVE" -> filterSave(req, store);
            case "MAG4 INDEX GET EVENT" -> indexGetEvent(req, store);
            case "MAG4 POST PROCESS ACTIONS" -> postProcessActions(req, store);
            case "MAG4 POST PROCESSING" -> postProcessing(req, store);
            case "MAG4 VALIDATE DATA" -> validateData(req, store);
            case "MAG4 VERSION STATUS" -> versionStatus(req, store);
            case "MAGG GET TIMEOUT" -> getTimeout(req, store);
            case "MAGG IMAGE DELETE" -> imageDelete(req, store);
            case "MAGG IMAGE LOCK" -> imageLock(req, store);
            case "MAGG IMAGE SET PROPERTIES" -> setProperties(req, store);
            case "MAGG IMAGE STATISTICS BY USER" -> statsByUser(req, store);
            case "MAGG IMAGE STATISTICS QUE" -> statsQue(req, store);
            case "MAGG IMAGE UNLOCK" -> imageUnlock(req, store);
            case "MAGG IS DOC CLASS" -> isDocClass(req, store);
            case "MAGG LOGOFF" -> logoff(req, store);
            case "MAGG MED NEW" -> medNew(req, store);
            case "MAGG MULTI IMAGE PRINT" -> multiImagePrint(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse tiuImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magda = req.arg(0);
        String tiuda = req.arg(1);
        if (magda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Image IEN");
        }
        if (!store.exists("MAG2005", magda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Image entry not found");
        }
        if (tiuda.isEmpty() || "0".equals(tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Unable to create TIU note");
        }
        String noteDfn = store.piece("TIU8925", tiuda, "0", 2);
        String imgDfn = store.piece("MAG2005", magda, "0", 7);
        if (noteDfn != null && imgDfn != null && !noteDfn.equals(imgDfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient Mismatch.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Image pointer filed successfully");
    }

    private VistaRpc.RpcResponse tiuNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String title = req.arg(1);
        if (dfn.isEmpty() || title.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN and Title are required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Patient DFN");
        }
        if (!store.exists("TIU89251", title)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Document Title");
        }
        String adcl = req.arg(2);
        String mode = req.arg(3);
        if ("1".equals(adcl) && mode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Admin closure mode required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Note created successfully");
    }

    private VistaRpc.RpcResponse tiuSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String tiuda = req.arg(1);
        String es = req.arg(2);
        if (dfn.isEmpty() || tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN and Note IEN are required");
        }
        if (!store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Note IEN");
        }
        if (es.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Electronic signature required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Note signed successfully");
    }

    private VistaRpc.RpcResponse addImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No input data"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^Image entry added");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cpUpdateConsult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cons = req.arg(0);
        String tiu = req.arg(1);
        String cmp = req.arg(2);
        if (cons.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Consult IEN required");
        }
        if (tiu.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^TIU IEN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Consult updated, status pr");
    }

    private VistaRpc.RpcResponse ctPresetsSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        String data = req.arg(1);
        if (value == null || value.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No preset value supplied");
        }
        String which = VistaGlobalStore.pieceOf(data, "^", 1);
        if ("2".equals(which)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^CT Presets 2 saved.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^CT Presets saved.");
    }

    private VistaRpc.RpcResponse filterDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fltien = req.arg(0);
        if (fltien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Filter IEN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Deleted");
    }

    private VistaRpc.RpcResponse filterSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gz = req.arg(0);
        if (gz == null || gz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No input data, Operation CANCELED");
        }
        String ien = VistaGlobalStore.pieceOf(gz, "^", 1);
        if (!ien.isEmpty() && !"IEN".equals(ien) && !"0".equals(ien)) {
            if (!store.exists("MAG2005", ien)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Filter IEN: " + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Filter saved");
    }

    private VistaRpc.RpcResponse indexGetEvent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String spec = req.arg(2);
        String flgs = req.arg(1);
        String ign = VistaGlobalStore.pieceOf(flgs, "^", 1);
        String incl = VistaGlobalStore.pieceOf(flgs, "^", 2);
        String inst = VistaGlobalStore.pieceOf(flgs, "^", 3);
        List<String> out = new ArrayList<>();
        int n = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null) {
                continue;
            }
            String c = VistaGlobalStore.pieceOf(node, "^", 2);
            String status = VistaGlobalStore.pieceOf(node, "^", 3);
            if (!cls.isEmpty() && !c.isEmpty() && !cls.contains(c)) {
                continue;
            }
            if (!"1".equals(ign) && "I".equals(status)) {
                continue;
            }
            n++;
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^').append(VistaGlobalStore.pieceOf(node, "^", 1));
            if ("1".equals(incl)) {
                sb.append('^').append(c);
            }
            if ("1".equals(inst)) {
                sb.append('^').append(status);
            }
            out.add(sb.toString());
        }
        if (n == 0) {
            out.add("0^No entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse postProcessActions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magien = req.arg(0);
        if (magien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image IEN required"));
        }
        if (!store.exists("MAG2005", magien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image not found"));
        }
        String type = store.piece("MAG2005", magien, "40", 3);
        if (type == null || type.isEmpty() || "0".equals(type)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^No Post Processing required for Image ID: " + magien));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Post processing action performed"));
    }

    private VistaRpc.RpcResponse postProcessing(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magien = req.arg(0);
        if (magien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image IEN required"));
        }
        String ctg = store.get("MAG2005", magien, "100");
        if (ctg == null || ctg.isEmpty() || "0".equals(ctg)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^No Post Processing required for Image ID: " + magien));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Post processing action performed"));
    }

    private VistaRpc.RpcResponse validateData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        String all = req.arg(1);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No input data, Operation CANCELED"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Image Data is Valid.");
        if ("1".equals(all)) {
            out.add("1^All fields validated");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse versionStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ver = req.arg(0);
        if (ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Version required");
        }
        String kids = "MAG*" + VistaGlobalStore.pieceOf(ver, ".", 1) + "*" + VistaGlobalStore.pieceOf(ver, ".", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), "3^Released Version.");
    }

    private VistaRpc.RpcResponse getTimeout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String app = req.arg(0);
        if (app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String keys = store.get("MAG2005", "1", "KEYS");
        String val = "";
        switch (app) {
            case "DISPLAY" -> val = VistaGlobalStore.pieceOf(keys, "^", 2);
            case "CAPTURE" -> val = VistaGlobalStore.pieceOf(keys, "^", 3);
            case "VISTARAD" -> val = VistaGlobalStore.pieceOf(keys, "^", 4);
            case "TELEREADER" -> val = VistaGlobalStore.pieceOf(keys, "^", 6);
            case "IMPORTER" -> val = VistaGlobalStore.pieceOf(keys, "^", 8);
            case "TELEPATHOLOGY" -> val = VistaGlobalStore.pieceOf(keys, "^", 9);
            default -> val = "";
        }
        if (val.isEmpty() && ("DISPLAY".equals(app) || "CAPTURE".equals(app) || "TELEREADER".equals(app))) {
            val = "6";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse imageDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magien = req.arg(0);
        String grpdf = req.arg(1);
        String reason = req.arg(2);
        if (magien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image IEN required"));
        }
        if (!store.exists("MAG2005", magien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image ID# " + magien + " not found"));
        }
        if (reason.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Deletion reason required"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Image deleted"));
    }

    private VistaRpc.RpcResponse imageLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flags = req.arg(0);
        String imglst = req.arg(1);
        if (imglst == null || imglst.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No images to lock"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Ok"));
    }

    private VistaRpc.RpcResponse setProperties(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imgien = req.arg(0);
        String flags = req.arg(1);
        String propvals = req.arg(2);
        if (imgien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Image IEN required"));
        }
        if (!store.exists("MAG2005", imgien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid Image IEN"));
        }
        if (propvals == null || propvals.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No property values supplied"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Ok"));
    }

    private VistaRpc.RpcResponse statsByUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz.isEmpty()) {
            duz = req.duz();
        }
        List<String> out = new ArrayList<>();
        out.add("1^0 Reports found for user " + duz);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse statsQue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flags = req.arg(0);
        String from = req.arg(1);
        String to = req.arg(2);
        String mque = req.arg(3);
        if (flags.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^FLAGS required"));
        }
        if (mque.isEmpty()) {
            mque = "Q";
        }
        List<String> out = new ArrayList<>();
        out.add("1^Statistics queued");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse imageUnlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flags = req.arg(0);
        String imglst = req.arg(1);
        if (imglst == null || imglst.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No images to unlock"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Ok"));
    }

    private VistaRpc.RpcResponse isDocClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String tiufile = req.arg(1);
        String cls = req.arg(2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid IEN");
        }
        if ("8925.1".equals(tiufile)) {
            if (!store.exists("TIU89251", ien)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Title IEN");
            }
        } else if ("8925".equals(tiufile)) {
            if (!store.exists("TIU8925", ien)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Note IEN");
            }
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid TIU File");
        }
        if (cls.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Document Class required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Document Class matches");
    }

    private VistaRpc.RpcResponse logoff(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse medNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No data supplied");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Procedure stub created");
    }

    private VistaRpc.RpcResponse multiImagePrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String imgarr = req.arg(1);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No data supplied");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN required");
        }
        if (imgarr == null || imgarr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No images supplied");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Print logged");
    }
}