package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIR552S04RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIR";
    }

    @Override
    public int packageIen() {
        return 552;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIR TEST PEND CLARIFICATION",
                "DSIR UPDATE ADDRESS",
                "DSIR UPDATE BILL",
                "DSIR UPDATE FEE WAIVER",
                "DSIR UPDATE FOIA OFFSETS",
                "DSIR UPDATE INCLUDE ON BILL",
                "DSIR UPDATE STATUS",
                "DSIRBIL0 BLSOUT BILLS DUE",
                "DSIROI STBLFLG SET BILL FLAG",
                "DSIROI1 DEL1LBL DELETE 1 LABEL",
                "DSIROI1 PRINTLBL PRINT LABELS",
                "DSIROI1 PURGELBL PURGE LABELS",
                "DSIROI1 QUEUELBL QUEUE A LABEL",
                "DSIROI3 CKRQ CHK PAT REQUESTOR",
                "DSIROI4 BTCH BATCH PROCESSING",
                "DSIROI4 EDOCS ELECT DOC CHECK",
                "DSIROI4 GETDEM GET DEMOGRAPHIC",
                "DSIROIC CLKDAT GET CLERK INFO",
                "DSIROIC DOD GET DATE OF DEATH",
                "DSIROIC GETSTLST STATE LIST",
                "DSIROIC PATID GET DFN AND NAME",
                "DSIROIC WPFILER WP FILER",
                "DSIROIC ZIP CODE LOOKUP",
                "DSIROIR PRL PAT REQUEST LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "DSIR TEST PEND CLARIFICATION" -> pendClr(req, store);
            case "DSIR UPDATE ADDRESS" -> updAddr(req, store);
            case "DSIR UPDATE BILL" -> updBill(req, store);
            case "DSIR UPDATE FEE WAIVER" -> updateFw(req, store);
            case "DSIR UPDATE FOIA OFFSETS" -> manuFoia(req, store);
            case "DSIR UPDATE INCLUDE ON BILL" -> inconBil(req, store);
            case "DSIR UPDATE STATUS" -> statRpc(req, store);
            case "DSIRBIL0 BLSOUT BILLS DUE" -> blsOut(req, store);
            case "DSIROI STBLFLG SET BILL FLAG" -> stblFlg(req, store);
            case "DSIROI1 DEL1LBL DELETE 1 LABEL" -> del1Lbl(req, store);
            case "DSIROI1 PRINTLBL PRINT LABELS" -> printLbl(req, store);
            case "DSIROI1 PURGELBL PURGE LABELS" -> purgeLbl(req, store);
            case "DSIROI1 QUEUELBL QUEUE A LABEL" -> queueLbl(req, store);
            case "DSIROI3 CKRQ CHK PAT REQUESTOR" -> ckrq(req, store);
            case "DSIROI4 BTCH BATCH PROCESSING" -> btch(req, store);
            case "DSIROI4 EDOCS ELECT DOC CHECK" -> edocs(req, store);
            case "DSIROI4 GETDEM GET DEMOGRAPHIC" -> getDem(req, store);
            case "DSIROIC CLKDAT GET CLERK INFO" -> clkDat(req, store);
            case "DSIROIC DOD GET DATE OF DEATH" -> dod(req, store);
            case "DSIROIC GETSTLST STATE LIST" -> getStLst(req, store);
            case "DSIROIC PATID GET DFN AND NAME" -> patInfo(req, store);
            case "DSIROIC WPFILER WP FILER" -> wpFiler(req, store);
            case "DSIROIC ZIP CODE LOOKUP" -> zip(req, store);
            case "DSIROIR PRL PAT REQUEST LIST" -> prl(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse pendClr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^NO DATA FOUND FOR THIS REQUEST");
        }
        String node = store.get("DSIR19620", ien, "10");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^NO DATA FOUND FOR THIS REQUEST");
        }
        String p9 = VistaGlobalStore.pieceOf(node, "^", 9);
        long val = parseLong(p9);
        return VistaRpc.RpcResponse.single(rpc, Long.toString(val));
    }

    private VistaRpc.RpcResponse updAddr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String rec = req.arg(0);
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing address record");
        }
        String ien = VistaGlobalStore.pieceOf(rec, "^", 1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing address IEN");
        }
        if (!store.exists("DSIR19620.92", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Address record not found");
        }
        return VistaRpc.RpcResponse.single(rpc, ien + "^ADDRESS UPDATED");
    }

    private VistaRpc.RpcResponse updBill(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String reqn = req.arg(0);
        String biln = req.arg(1);
        String data = req.arg(2);
        if (reqn.isEmpty() || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing Required Input Variable(s)");
        }
        if (!store.exists("DSIR19620", reqn)) {
            return VistaRpc.RpcResponse.single(rpc, "-2^Request IEN Missing in file 19620");
        }
        long b = parseLong(biln);
        if (b > 0 && !store.exists("DSIR19620.2", biln)) {
            return VistaRpc.RpcResponse.single(rpc, "-3^Bill IEN Missing in file 19620.2");
        }
        if (b < 0) {
            return VistaRpc.RpcResponse.single(rpc, "-4^Unable to add Bill");
        }
        String ret = b > 0 ? biln : "NEW";
        return VistaRpc.RpcResponse.single(rpc, ret);
    }

    private VistaRpc.RpcResponse updateFw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^IEN/REQUEST NOT ON FILE");
        }
        return VistaRpc.RpcResponse.single(rpc, ien);
    }

    private VistaRpc.RpcResponse manuFoia(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String foia = req.arg(0);
        String data = req.arg(1);
        if (foia.isEmpty() || !store.exists("DSIR19620.3", foia)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing FOIA Pointer!");
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Nothing Updated!");
        }
        return VistaRpc.RpcResponse.single(rpc, foia);
    }

    private VistaRpc.RpcResponse inconBil(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String ind = req.arg(1);
        if (ien.isEmpty() || !store.exists("DSIR19620.1", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid IEN");
        }
        return VistaRpc.RpcResponse.single(rpc, ien + "^" + ind);
    }

    private VistaRpc.RpcResponse statRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String roi = req.arg(0);
        String stat = req.arg(1);
        String stadt = req.arg(2);
        if (roi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^INVALID REQUEST IEN - STATUS UPDATE FAILED");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^STATUS IS MISSING - STATUS UPDATE FAILED");
        }
        if (parseLong(stadt) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^STATUS DATE IS INVALID - STATUS UPDATE FAILED");
        }
        return VistaRpc.RpcResponse.single(rpc, roi + "^STATUS UPDATED");
    }

    private VistaRpc.RpcResponse blsOut(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (ien.isEmpty() || !store.exists("DSIR19620", ien)) {
            lines.add("-1^Request not found");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String rname = store.piece("DSIR19620", ien, "0", 11);
        lines.add("OUTSTANDING BILLS FOR " + (rname == null ? "" : rname));
        lines.add("");
        lines.add("    AMOUNT DATE RCVD    PATIENT");
        lines.add("========== ============ ==============================");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse stblFlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^IEN is missing or invalid");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse del1Lbl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cien = req.arg(0);
        String rien = req.arg(1);
        String aien = req.arg(2);
        if (parseLong(cien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISISNG CLERK");
        }
        if (parseLong(rien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING REQUESTOR");
        }
        if (parseLong(aien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING ADDRESS");
        }
        return VistaRpc.RpcResponse.single(rpc, "-1^LABEL DOES NOT EXIST");
    }

    private VistaRpc.RpcResponse printLbl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cien = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (parseLong(cien) == 0) {
            lines.add("-1^MISSING CLERK");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse purgeLbl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cien = req.arg(0);
        if (parseLong(cien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "0^LABELS PURGED");
        }
        return VistaRpc.RpcResponse.single(rpc, "0^LABELS PURGED");
    }

    private VistaRpc.RpcResponse queueLbl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cien = req.arg(0);
        String rien = req.arg(1);
        String aien = req.arg(2);
        if (parseLong(cien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISISNG CLERK");
        }
        if (parseLong(rien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING REQUESTOR");
        }
        if (parseLong(aien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING ADDRESS");
        }
        if (!store.exists("VA200", cien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^INVALID CLERK");
        }
        if (!store.exists("DSIR19620.12", rien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^INVALID REQUESTOR");
        }
        if (!store.exists("DSIR19620.92", aien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1INVALID ADDRESS");
        }
        return VistaRpc.RpcResponse.single(rpc, "NEW^LABEL QUEUED FOR PRINTING");
    }

    private VistaRpc.RpcResponse ckrq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            lines.add("-1^PATIENT NOT IN REQUESTOR TABLE");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens = store.orderIens("DSIR19620.12");
        for (String ien : iens) {
            String pat = store.piece("DSIR19620.12", ien, "0", 2);
            if (dfn.equals(pat)) {
                String name = store.piece("DSIR19620.12", ien, "0", 1);
                lines.add(ien + "^" + (name == null ? "" : name));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^PATIENT NOT IN REQUESTOR TABLE");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse btch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String type = req.arg(0);
        String ien = req.arg(1);
        String selList = req.arg(2);
        long t = parseLong(type);
        if (t != 1 && t != 2) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^TYPE must be a 1 for multiple patient or 2 for multiple requestors.");
        }
        long i = parseLong(ien);
        if (i == 0 || !store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^ROI Instance file does not have an IEN of " + ien + ".");
        }
        if (selList == null || selList.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No selection list provided.");
        }
        return VistaRpc.RpcResponse.single(rpc, "1 BATCH REQUEST HAS BEEN CREATED");
    }

    private VistaRpc.RpcResponse edocs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^THE REQUEST IEN IS A REQUIRED FIELD.");
        }
        List<String> iens = store.orderIens("DSIR19620.1");
        for (String dien : iens) {
            String reqPtr = store.piece("DSIR19620.1", dien, "0", 2);
            if (ien.equals(reqPtr)) {
                String media = store.piece("DSIR19620.1", dien, "0", 4);
                if (media == null || media.isEmpty()) {
                    return VistaRpc.RpcResponse.single(rpc, "1");
                }
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse getDem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ifn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (parseLong(ifn) == 0) {
            lines.add("-1^Missing IFN. This is a required field.");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        if (!store.exists("DPT", ifn)) {
            lines.add("-1^Provided IFN is invalid.");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String name = store.piece("DPT", ifn, "0", 1);
        lines.add("NAME^" + (name == null ? "" : name));
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse clkDat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^A valid IEN must be provided");
        }
        String name = store.piece("VA200", ien, "0", 1);
        String phone = store.piece("VA200", ien, "0", 132);
        String sigName = store.piece("VA200", ien, "20", 2);
        String sigTitle = store.piece("VA200", ien, "20", 3);
        String service = store.piece("VA200", ien, "0", 29);
        String out = nz(name) + "^" + nz(phone) + "^" + nz(sigName) + "^" + nz(sigTitle) + "^" + nz(service);
        return VistaRpc.RpcResponse.single(rpc, out);
    }

    private VistaRpc.RpcResponse dod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^A valid IEN must be provided");
        }
        String dod = store.piece("DPT", ien, "0", 351);
        if (dod == null || dod.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String ext = VistaGlobalStore.formatFmDate(dod);
        int at = ext.indexOf('@');
        return VistaRpc.RpcResponse.single(rpc, at >= 0 ? ext.substring(0, at) : ext);
    }

    private VistaRpc.RpcResponse getStLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC5");
        for (String ien : iens) {
            String name = store.piece("DIC5", ien, "0", 1);
            String abbr = store.piece("DIC5", ien, "0", 2);
            lines.add(ien + "^" + nz(name) + "^" + nz(abbr));
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse patInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^A valid IEN must be provided");
        }
        if (!store.exists("DSIR19620", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Lookup failed for request #" + ien);
        }
        String dfn = store.piece("DSIR19620", ien, "0", 1);
        String name = store.piece("DSIR19620", ien, "0", 1);
        return VistaRpc.RpcResponse.single(rpc, nz(dfn) + "^" + nz(name));
    }

    private VistaRpc.RpcResponse wpFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String type = req.arg(1);
        String strList = req.arg(2);
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^A missing or invalid IEN was specified.");
        }
        if (type.isEmpty() || type.length() > 1 || "CIAR".indexOf(type.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^Invalid type specified. Must be \"C\", \"I\", \"A\", or \"R\"");
        }
        if (strList == null || strList.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^Invalid word processing data passed.  Must be a list of lines");
        }
        return VistaRpc.RpcResponse.single(rpc, ien);
    }

    private VistaRpc.RpcResponse zip(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String pcode = req.arg(0);
        if (pcode.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No zipcode received");
        }
        return VistaRpc.RpcResponse.single(rpc, pcode + "^^^^^^^^");
    }

    private VistaRpc.RpcResponse prl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String pat = req.arg(0);
        String stdt = req.arg(1);
        String endt = req.arg(2);
        List<String> lines = new ArrayList<>();
        long p = parseLong(pat);
        if (p == 0) {
            lines.add("-1^Must have patient pointer!");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        long start = parseLong(stdt);
        long end = parseLong(endt);
        if (end == 0) {
            end = Long.MAX_VALUE;
        }
        List<String> iens = store.orderIens("DSIR19620");
        for (String ien : iens) {
            String patPtr = store.piece("DSIR19620", ien, "0", 1);
            if (pat.equals(patPtr)) {
                String dt = store.piece("DSIR19620", ien, "0", 2);
                long d = parseLong(dt);
                if (d >= start && d <= end) {
                    lines.add(ien);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("-2^No records found for patient!");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}