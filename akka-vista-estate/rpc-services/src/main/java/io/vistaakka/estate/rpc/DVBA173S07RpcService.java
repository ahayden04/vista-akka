package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S07RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DVBA CAPRI EXAM LINK TIU",
                "DVBA CAPRI EXAM XML",
                "DVBA CAPRI GET WORKSHEET",
                "DVBA CAPRI LISTCLAIMTYPE",
                "DVBA CAPRI LISTINSUFRSN",
                "DVBA CAPRI LISTSPCLCONSID",
                "DVBA CAPRI NRE SAVE",
                "DVBA CAPRI OPEN ACCESS CHECK",
                "DVBA CAPRI PARAM UPDATE",
                "DVBA CAPRI PURGE MET",
                "DVBA CAPRI REROUTE STATUS",
                "DVBA CAPRI SAVE DBQ XML",
                "DVBA CAPRI SAVE EXAM PDF",
                "DVBA CAPRI SAVE REVIEW DATA",
                "DVBA CAPRI SAVE SIGNER",
                "DVBA CAPRI SEND REROUTE",
                "DVBA CAPRI SET METRICS",
                "DVBA CAPRI SETCLAIMTYPE",
                "DVBA CAPRI SETSPCLCONSID",
                "DVBA CAPRI SPEC ADD",
                "DVBA CAPRI SPEC STATUS",
                "DVBA CAPRI TRAINEE DOC MANAGER",
                "DVBA CAPRI UNLOCK EXAM",
                "DVBA CAPRI UPDATE DBQ TRANSTAT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "DVBA CAPRI EXAM LINK TIU" -> linkTiu(req, store);
            case "DVBA CAPRI EXAM XML" -> examXml(req, store);
            case "DVBA CAPRI GET WORKSHEET" -> getWorksheet(req, store);
            case "DVBA CAPRI LISTCLAIMTYPE" -> listClaimType(req, store);
            case "DVBA CAPRI LISTINSUFRSN" -> listInsufRsn(req, store);
            case "DVBA CAPRI LISTSPCLCONSID" -> listSpclConsid(req, store);
            case "DVBA CAPRI NRE SAVE" -> nreSave(req, store);
            case "DVBA CAPRI OPEN ACCESS CHECK" -> openAccessCheck(req, store);
            case "DVBA CAPRI PARAM UPDATE" -> paramUpdate(req, store);
            case "DVBA CAPRI PURGE MET" -> purgeMet(req, store);
            case "DVBA CAPRI REROUTE STATUS" -> rerouteStatus(req, store);
            case "DVBA CAPRI SAVE DBQ XML" -> saveDbqXml(req, store);
            case "DVBA CAPRI SAVE EXAM PDF" -> saveExamPdf(req, store);
            case "DVBA CAPRI SAVE REVIEW DATA" -> saveReviewData(req, store);
            case "DVBA CAPRI SAVE SIGNER" -> saveSigner(req, store);
            case "DVBA CAPRI SEND REROUTE" -> sendReroute(req, store);
            case "DVBA CAPRI SET METRICS" -> setMetrics(req, store);
            case "DVBA CAPRI SETCLAIMTYPE" -> setClaimType(req, store);
            case "DVBA CAPRI SETSPCLCONSID" -> setSpclConsid(req, store);
            case "DVBA CAPRI SPEC ADD" -> specAdd(req, store);
            case "DVBA CAPRI SPEC STATUS" -> specStatus(req, store);
            case "DVBA CAPRI TRAINEE DOC MANAGER" -> traineeDocManager(req, store);
            case "DVBA CAPRI UNLOCK EXAM" -> unlockExam(req, store);
            case "DVBA CAPRI UPDATE DBQ TRANSTAT" -> updateDbqTranstat(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse linkTiu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String examIen = req.arg(0);
        String tiuIen = req.arg(1);
        if (examIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^EXAM IEN IS REQUIRED");
        }
        if (tiuIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^TIU IEN IS REQUIRED");
        }
        if (!store.exists("DIC4", examIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^FAILED TO BUILD LINK FROM EXAM TO TIU");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse examXml(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String examIen = req.arg(0);
        String das = req.arg(1);
        String xml = req.arg(2);
        if (examIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERROR EXAM IEN IS MISSING");
        }
        if (das.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERROR DAS Conformation IS MISSING");
        }
        if (xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERROR XML MESSAGE IS MISSING");
        }
        if (!store.exists("DIC4", examIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERROR EXAM IEN NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getWorksheet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING DATA");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^WORKSHEET NOT FOUND");
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^" + VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1));
        lines.add("2^" + VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 2));
        lines.add("3^" + VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 11));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse listClaimType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int ctr = 0;
        for (String ien : store.orderIens("DIC4")) {
            String zero = store.get("DIC4", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            ctr++;
            lines.add(ctr + "^" + VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse listInsufRsn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int ctr = 0;
        for (String ien : store.orderIens("DIC42")) {
            String zero = store.get("DIC42", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            if ("Y".equals(VistaGlobalStore.pieceOf(zero, "^", 4))) {
                continue;
            }
            ctr++;
            lines.add(ctr + "^" + VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse listSpclConsid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int ctr = 0;
        for (String ien : store.orderIens("DIC49")) {
            String zero = store.get("DIC49", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            if (!"1".equals(VistaGlobalStore.pieceOf(zero, "^", 2))) {
                continue;
            }
            ctr++;
            lines.add(ctr + "^" + VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse nreSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String saveString = req.arg(0);
        if (saveString.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing save string^");
        }
        String divId = VistaGlobalStore.pieceOf(saveString, "^", 1);
        if (divId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing division IEN^");
        }
        String timeList = VistaGlobalStore.pieceOf(saveString, "^", 2);
        String rowGroup = VistaGlobalStore.pieceOf(saveString, "^", 3);
        if (timeList.isEmpty() && rowGroup.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing configuration data^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Configuration saved^");
    }

    private VistaRpc.RpcResponse openAccessCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String duz = req.duz();
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet Number.");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Worksheet data found.");
        }
        String docMan = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 2);
        if (docMan.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Document Manager");
        }
        if (docMan.equals(duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String trans = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "5"), "^", 1);
        if (trans.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Transcriber");
        }
        if (trans.equals(duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String workOg = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 6);
        if (workOg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet Originator");
        }
        if (workOg.equals(duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse paramUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String val = req.arg(1);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing parameter name");
        }
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "The entire parameter list has been deleted");
        }
        int count = val.split("\\|", -1).length;
        return VistaRpc.RpcResponse.single(req.rpcName(), count + "/" + count + " were successful");
    }

    private VistaRpc.RpcResponse purgeMet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String date = req.arg(1);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing DUZ");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Date");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse rerouteStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rien = req.arg(0);
        String rrst = req.arg(1);
        if (rien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing 2507 Request IEN");
        }
        if (!store.exists("DIC4", rien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a valid 2507 Request IEN");
        }
        if (rrst.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Reroute Status");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse saveDbqXml(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String ct = req.arg(1);
        String xml = req.arg(2);
        String stat = req.arg(3);
        String resp = req.arg(4);
        String ien = req.arg(5);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing DBQ Name");
        }
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet IEN");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        if (xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing XML Data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse saveExamPdf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String seq = req.arg(1);
        String examName = req.arg(2);
        String pdfData = req.arg(3);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet IEN");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        if (seq.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Incorrect Seq Number");
        }
        if (examName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Exam Name");
        }
        if (pdfData.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PDF data not saved");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse saveReviewData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String typ = req.arg(1);
        String cmt = req.arg(2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Worksheet IEN sent");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Status");
        }
        if ("TPSA".indexOf(typ.charAt(0)) < 0 || typ.length() != 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Status");
        }
        if ("T".equals(typ) && cmt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Trainee Comments");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse saveSigner(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String cosigner = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Worksheet IEN sent");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        if (cosigner.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Signed Ready for Transmission");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "2^Signed Ready for CoSignature");
    }

    private VistaRpc.RpcResponse sendReroute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqDa = req.arg(0);
        String sNum = req.arg(1);
        String pIen = req.arg(2);
        String rDiv = req.arg(3);
        String rr = req.arg(4);
        if (reqDa.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing request number number");
        }
        if (sNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing CAPRI Reroute Site number");
        }
        if (pIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Patient IEN");
        }
        if (rDiv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Routing Location");
        }
        if (rr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Reroute Reason");
        }
        if (!store.exists("DIC4", reqDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a valad request number");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse setMetrics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String auth = req.arg(0);
        String pIen = req.arg(1);
        String trans = req.arg(2);
        String stat = req.arg(3);
        if (auth.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING AUTHORIZED USER IEN");
        }
        if (pIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING PATIENT IEN");
        }
        if (trans.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING TRANSMISSION PATH");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING TRANSMISSION STATUS");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse setClaimType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String arrayCt = req.arg(1);
        if (reqIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^INVALID REQUEST IEN"));
        }
        if (!store.exists("DIC4", reqIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^INVALID EXAM IEN"));
        }
        List<String> lines = new ArrayList<>();
        if (arrayCt.isEmpty()) {
            lines.add("1^NO CLAIM TYPES PASSED");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = arrayCt.split("\\|", -1);
        int ctr = 0;
        for (String part : parts) {
            ctr++;
            if (part.isEmpty()) {
                lines.add(ctr + "^" + part + "^NOT A VALID CLAIM TYPE");
            } else {
                lines.add(ctr + "^" + part + "^SET");
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse setSpclConsid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String arraySc = req.arg(1);
        if (reqIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^INVALID REQUEST IEN");
        }
        if (!store.exists("DIC4", reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^INVALID REQUEST IEN");
        }
        if (arraySc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^NO SPECIAL CONSIDERATIONS PASSED");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse specAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Special Considerations name");
        }
        for (String ien : store.orderIens("DIC49")) {
            String zero = store.get("DIC49", ien, "0");
            if (zero != null && name.equals(VistaGlobalStore.pieceOf(zero, "^", 1))) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Duplicate");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record added");
    }

    private VistaRpc.RpcResponse specStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String stat = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing IEN");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Status");
        }
        if (!store.exists("DIC49", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not disabled");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record disabled");
    }

    private VistaRpc.RpcResponse traineeDocManager(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Worksheet IEN sent");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        String trainee = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "16"), "^", 1);
        if (trainee.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Trainee");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse unlockExam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String lock = req.arg(1);
        String duz = req.duz();
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet IEN");
        }
        if (lock.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Lock Flag");
        }
        if (!"U".equals(lock) && !"L".equals(lock)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Lock Flag");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        String lockSta = store.get("DIC4", ien, "17");
        if ("L".equals(lock) && lockSta != null && !lockSta.isEmpty()) {
            String owner = VistaGlobalStore.pieceOf(lockSta, ":", 3);
            if (!owner.equals(duz)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-1^Current worksheet is locked by " + VistaGlobalStore.pieceOf(lockSta, "@", 1)
                                + " and cannot be viewed, edited, copied or deleted at this time");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse updateDbqTranstat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String ct = req.arg(1);
        String name = req.arg(2);
        String stat = req.arg(3);
        String resp = req.arg(4);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet IEN");
        }
        if (!store.exists("DIC4", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing DBQ Name");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Status");
        }
        Map<String, String> ack = new LinkedHashMap<>();
        ack.put("ien", ien);
        ack.put("ct", ct);
        ack.put("status", "1".equals(stat) ? "C" : "E");
        ack.put("response", resp.isEmpty() ? "TRANSMISSION COMPLETE" : resp);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}