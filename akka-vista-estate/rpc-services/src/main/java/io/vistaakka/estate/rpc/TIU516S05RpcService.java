package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "TIU";
    }

    @Override
    public int packageIen() {
        return 516;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "TIU WHICH SIGNATURE ACTION",
                "TIU AUTHORIZATION",
                "TIU CREATE ADDENDUM RECORD",
                "TIU CREATE RECORD",
                "TIU DELETE RECORD",
                "TIU FIELD CAN EDIT",
                "TIU FIELD DELETE",
                "TIU FIELD LIST ADD",
                "TIU FIELD LOCK",
                "TIU FIELD SAVE",
                "TIU FIELD UNLOCK",
                "TIU GET LINKED PRF NOTES",
                "TIU GET PRF ACTIONS",
                "TIU JUSTIFY DELETE?",
                "TIU LINK DOCUMENT TO IMAGE",
                "TIU LOAD RECORD FOR EDIT",
                "TIU LOCK RECORD",
                "TIU MED GET HEALTH SUMMARY",
                "TIU MED PATIENT MANAGEMENT",
                "TIU NEED TO SIGN?",
                "TIU REMOVE LINK TO IMAGE",
                "TIU SET ADMINISTRATIVE CLOSURE",
                "TIU SET DOCUMENT TEXT",
                "TIU SIGN RECORD");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "TIU WHICH SIGNATURE ACTION" -> whichSignatureAction(req, store);
            case "TIU AUTHORIZATION" -> authorization(req, store);
            case "TIU CREATE ADDENDUM RECORD" -> createAddendum(req, store);
            case "TIU CREATE RECORD" -> createRecord(req, store);
            case "TIU DELETE RECORD" -> deleteRecord(req, store);
            case "TIU FIELD CAN EDIT" -> fieldCanEdit(req, store);
            case "TIU FIELD DELETE" -> fieldDelete(req, store);
            case "TIU FIELD LIST ADD" -> fieldListAdd(req, store);
            case "TIU FIELD LOCK" -> fieldLock(req, store);
            case "TIU FIELD SAVE" -> fieldSave(req, store);
            case "TIU FIELD UNLOCK" -> fieldUnlock(req, store);
            case "TIU GET LINKED PRF NOTES" -> getLinkedPrfNotes(req, store);
            case "TIU GET PRF ACTIONS" -> getPrfActions(req, store);
            case "TIU JUSTIFY DELETE?" -> justifyDelete(req, store);
            case "TIU LINK DOCUMENT TO IMAGE" -> linkDocumentToImage(req, store);
            case "TIU LOAD RECORD FOR EDIT" -> loadRecordForEdit(req, store);
            case "TIU LOCK RECORD" -> lockRecord(req, store);
            case "TIU MED GET HEALTH SUMMARY" -> medGetHealthSummary(req, store);
            case "TIU MED PATIENT MANAGEMENT" -> medPatientManagement(req, store);
            case "TIU NEED TO SIGN?" -> needToSign(req, store);
            case "TIU REMOVE LINK TO IMAGE" -> removeLinkToImage(req, store);
            case "TIU SET ADMINISTRATIVE CLOSURE" -> setAdministrativeClosure(req, store);
            case "TIU SET DOCUMENT TEXT" -> setDocumentText(req, store);
            case "TIU SIGN RECORD" -> signRecord(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse whichSignatureAction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "SIGNATURE");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        String d12 = store.get("TIU8925", tiuda, "12");
        String signer = VistaGlobalStore.pieceOf(d12, "^", 4);
        String cosigner = VistaGlobalStore.pieceOf(d12, "^", 8);
        String duz = req.duz();
        boolean extraSigner = false;
        if (!duz.equals(signer) && !duz.equals(cosigner)) {
            List<String> ae = store.orderIens("TIU89257");
            for (String ien : ae) {
                String node = store.get("TIU89257", ien, "0");
                if (VistaGlobalStore.pieceOf(node, "^", 1).equals(tiuda)
                        && VistaGlobalStore.pieceOf(node, "^", 2).equals(duz)) {
                    extraSigner = true;
                    break;
                }
            }
        }
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        String result = (status <= 5 || extraSigner) ? "SIGNATURE" : "COSIGNATURE";
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse authorization(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String tiuact = req.arg(1);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid document");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        if (status > 5 && "EDIT RECORD".equals(tiuact)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^ You may not edit uncosigned or completed documents");
        }
        if (tiuact.contains("SIGNAT")) {
            String d12 = store.get("TIU8925", tiuda, "12");
            String cosigner = VistaGlobalStore.pieceOf(d12, "^", 8);
            if (cosigner.isEmpty() || "0".equals(cosigner)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "0^ You must name a cosigner before signing this document.");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ OK");
    }

    private VistaRpc.RpcResponse createAddendum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Document Pointer.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Addendum created for document " + tiuda);
    }

    private VistaRpc.RpcResponse createRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String title = req.arg(1);
        if (dfn.isEmpty() || title.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Patient and Title are required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Patient Pointer.");
        }
        if (!store.exists("TIU89251", title)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Document Definition.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Document created for patient " + dfn);
    }

    private VistaRpc.RpcResponse deleteRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "89250003^ Entry does not exist");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        if (status >= 6) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Document marked deleted");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Document deleted");
    }

    private VistaRpc.RpcResponse fieldCanEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz.isEmpty() || "0".equals(duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fieldDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Template Field");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fieldListAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xmlset = req.arg(0);
        String xmlin = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (xmlset.isEmpty() && xmlin.isEmpty()) {
            lines.add("0");
        } else {
            lines.add("1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fieldLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fieldSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String name = req.arg(1);
        if (name.isEmpty() && tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Template Field name must be at least 3 characters");
        }
        if (!name.isEmpty() && name.length() < 3) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Template Field name must be at least 3 characters");
        }
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Template Field created");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), tiuda);
    }

    private VistaRpc.RpcResponse fieldUnlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getLinkedPrfNotes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ttl = req.arg(1);
        String reverse = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || ttl.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("TIU8925");
        List<String> matched = new ArrayList<>();
        for (String ien : iens) {
            String d0 = store.get("TIU8925", ien, "0");
            String patient = VistaGlobalStore.pieceOf(d0, "^", 2);
            String title = VistaGlobalStore.pieceOf(d0, "^", 1);
            int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
            if (dfn.equals(patient) && ttl.equals(title) && status >= 6) {
                String d12 = store.get("TIU8925", ien, "12");
                String author = VistaGlobalStore.pieceOf(d12, "^", 2);
                String date = VistaGlobalStore.pieceOf(d0, "^", 7);
                matched.add(date + "^" + ien + "^SIGNED^" + date + "^" + author);
            }
        }
        if ("1".equals(reverse)) {
            java.util.Collections.reverse(matched);
        }
        lines.add(String.valueOf(matched.size()));
        lines.addAll(matched);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPrfActions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ttl = req.arg(0);
        String dfn = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (ttl.isEmpty() || dfn.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse justifyDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        return VistaRpc.RpcResponse.single(req.rpcName(), status >= 6 ? "1" : "0");
    }

    private VistaRpc.RpcResponse linkDocumentToImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String imgda = req.arg(1);
        if (imgda.isEmpty() || !store.exists("MAG2005", imgda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Image Pointer.");
        }
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Document Pointer.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Image linked to document");
    }

    private VistaRpc.RpcResponse loadRecordForEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            lines.add("~Invalid Document Pointer");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        lines.add(".01^" + VistaGlobalStore.pieceOf(d0, "^", 1) + "^" + VistaGlobalStore.pieceOf(d0, "^", 1));
        lines.add("TEXT^$TXT");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lockRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Invalid Document Pointer.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse medGetHealthSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            lines.add("No Default Health Summary Selected");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("Health Summary for patient " + dfn);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse medPatientManagement(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse needToSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        String d12 = store.get("TIU8925", tiuda, "12");
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        String duz = req.duz();
        String signer = VistaGlobalStore.pieceOf(d12, "^", 4);
        String cosigner = VistaGlobalStore.pieceOf(d12, "^", 8);
        boolean result = false;
        if (status >= 6) {
            if (status == 6 && duz.equals(cosigner)) {
                result = true;
            }
        }
        if (status <= 5) {
            if (duz.equals(signer) || duz.equals(cosigner)) {
                result = true;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result ? "1" : "0");
    }

    private VistaRpc.RpcResponse removeLinkToImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String imgda = req.arg(1);
        if (tiuda.isEmpty() || imgda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^ Document and Image not currently linked.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse setAdministrativeClosure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String mode = req.arg(1);
        String person = req.arg(2);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Attempt to file data in a Nonexistent Entry.");
        }
        if (mode.isEmpty()) {
            mode = "S";
        }
        if (person.isEmpty()) {
            person = req.duz();
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Administrative closure set");
    }

    private VistaRpc.RpcResponse setDocumentText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        String hdr = req.arg(1);
        String suppress = req.arg(2);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^0^0^Attempt to file data in a Nonexistent Entry.");
        }
        String page = VistaGlobalStore.pieceOf(hdr, "^", 1);
        String pages = VistaGlobalStore.pieceOf(hdr, "^", 2);
        if (page.isEmpty() || "0".equals(page) || pages.isEmpty() || "0".equals(pages)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^Invalid text block header");
        }
        if ("1".equals(suppress)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Text buffered");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Text saved");
    }

    private VistaRpc.RpcResponse signRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda.isEmpty() || !store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Invalid Document Pointer.");
        }
        String d0 = store.get("TIU8925", tiuda, "0");
        int status = parseIntSafe(VistaGlobalStore.pieceOf(d0, "^", 5));
        if (status >= 7) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Document already signed.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^ Document signed");
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}