package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S12RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWDPS32 ALLIVRTE",
                "ORWDPS32 ALLROUTE",
                "ORWDPS32 DRUGMSG",
                "ORWDPS32 FORMALT",
                "ORWDPS32 ISSPLY",
                "ORWDPS32 MEDISIV",
                "ORWDPS32 SCSTS",
                "ORWDPS32 VALQTY",
                "ORWDPS32 VALRATE",
                "ORWDPS32 VALROUTE",
                "ORWDPS33 CLZDS",
                "ORWDPS33 COMPLOC",
                "ORWDPS5 ISVTP",
                "ORWDPS5 LESGRP",
                "ORWDRA DEF",
                "ORWDSD1 ODSLCT",
                "ORWDX WRLST",
                "ORWDX1 ORDMATCH",
                "ORWDX1 STCHANGE",
                "ORWDX2 DCREASON",
                "ORWDXA DCREQIEN",
                "ORWDXA HOLD",
                "ORWDXA UNHOLD",
                "ORWDXA VALID");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDPS32 ALLIVRTE" -> allIvrte(rpc, store);
            case "ORWDPS32 ALLROUTE" -> allRoute(rpc, store);
            case "ORWDPS32 DRUGMSG" -> drugMsg(rpc, req, store);
            case "ORWDPS32 FORMALT" -> formAlt(rpc, req, store);
            case "ORWDPS32 ISSPLY" -> isSply(rpc, req, store);
            case "ORWDPS32 MEDISIV" -> medIsIv(rpc, req, store);
            case "ORWDPS32 SCSTS" -> scSts(rpc, req, store);
            case "ORWDPS32 VALQTY" -> valQty(rpc, req);
            case "ORWDPS32 VALRATE" -> valRate(rpc, req);
            case "ORWDPS32 VALROUTE" -> valRoute(rpc, req, store);
            case "ORWDPS33 CLZDS" -> clzDs(rpc, req, store);
            case "ORWDPS33 COMPLOC" -> compLoc(rpc, req, store);
            case "ORWDPS5 ISVTP" -> isVtp(rpc, req, store);
            case "ORWDPS5 LESGRP" -> lesGrp(rpc, store);
            case "ORWDRA DEF" -> radDef(rpc, store);
            case "ORWDSD1 ODSLCT" -> odSlct(rpc, req, store);
            case "ORWDX WRLST" -> wrLst(rpc, store);
            case "ORWDX1 ORDMATCH" -> ordMatch(rpc, req, store);
            case "ORWDX1 STCHANGE" -> stChange(rpc, req, store);
            case "ORWDX2 DCREASON" -> dcReason(rpc, store);
            case "ORWDXA DCREQIEN" -> dcReqIen(rpc, store);
            case "ORWDXA HOLD" -> hold(rpc, req, store);
            case "ORWDXA UNHOLD" -> unhold(rpc, req, store);
            case "ORWDXA VALID" -> valid(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- ORWDPS32 ----

    private VistaRpc.RpcResponse allIvrte(String rpc, VistaGlobalStore store) {
        // ALLIVRTE^ORWDPS32: iterate MEDICATION ROUTES (#51.2) where IV FLAG (#6) > 0.
        // Output: IEN^NAME^ABBREVIATION^^^^
        List<String> out = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("PS", 1, "51.2", ien)).isEmpty()) {
            String zero = store.treeGet("PS", "51.2", ien, "0");
            if (zero == null) {
                zero = "";
            }
            String ivFlag = VistaGlobalStore.pieceOf(zero, "^", 6);
            int iv;
            try {
                iv = ivFlag.isEmpty() ? 0 : Integer.parseInt(ivFlag.trim());
            } catch (NumberFormatException e) {
                iv = 0;
            }
            if (iv <= 0) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String abb = VistaGlobalStore.pieceOf(zero, "^", 2);
            out.add(ien + "^" + name + "^" + abb + "^^^^");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse allRoute(String rpc, VistaGlobalStore store) {
        // ALLROUTE^ORWDPS32: iterate MEDICATION ROUTES (#51.2) where PACKAGE USE (#3) > 0.
        // Output: IEN^NAME^ABBREVIATION
        List<String> out = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("PS", 1, "51.2", ien)).isEmpty()) {
            String zero = store.treeGet("PS", "51.2", ien, "0");
            if (zero == null) {
                zero = "";
            }
            String pkgUse = VistaGlobalStore.pieceOf(zero, "^", 3);
            int pu;
            try {
                pu = pkgUse.isEmpty() ? 0 : Integer.parseInt(pkgUse.trim());
            } catch (NumberFormatException e) {
                pu = 0;
            }
            if (pu <= 0) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String abb = VistaGlobalStore.pieceOf(zero, "^", 2);
            out.add(ien + "^" + name + "^" + abb);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse drugMsg(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "^");
        }
        String x = store.get("PSRX", ien, "0");
        if (x == null) {
            x = "";
        }
        String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
        String p4 = VistaGlobalStore.pieceOf(x, "^", 4);
        return VistaRpc.RpcResponse.single(rpc, p2 + "^" + p4);
    }

    private VistaRpc.RpcResponse formAlt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // FORMALT^ORWDPS33: return formulary alternatives for a drug IEN.
        // ENRFA^PSJORUTL builds the list from ^PSDRUG("ASP",<NDF>,...) for the drug's
        // national drug file pointer. Each entry: IEN^GENERIC^PRICE^NONFORM^DISPUNIT^REFILLS
        // Then piece 4 is remapped to the ORDERABLE ITEM (#101.43) via "ID" xref "<ndf>;99PSP".
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String drugZero = store.treeGet("PSDRUG", ien, "0");
        if (drugZero == null) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        // National drug file pointer is piece 3 of ^PSDRUG(ien,0)
        String ndf = VistaGlobalStore.pieceOf(drugZero, "^", 3);
        if (ndf.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        // Iterate ^PSDRUG("ASP",ndf,<drugIen>)
        String ddrg = "";
        while (!(ddrg = store.treeOrder("PSDRUG", 1, "ASP", ndf, ddrg)).isEmpty()) {
            String inact = store.treeGet("PSDRUG", ddrg, "I");
            if (inact != null && !inact.isEmpty()) {
                // inactive - skip (simplified: treat any non-empty inactive as inactive)
                continue;
            }
            String nd = store.treeGet("PSDRUG", ddrg, "0");
            if (nd == null) {
                nd = "";
            }
            String y660 = store.treeGet("PSDRUG", ddrg, "660");
            if (y660 == null) {
                y660 = "";
            }
            String generic = VistaGlobalStore.pieceOf(nd, "^", 1);
            String price = VistaGlobalStore.pieceOf(y660, "^", 6);
            String nonForm = VistaGlobalStore.pieceOf(nd, "^", 9);
            String dispUnit = VistaGlobalStore.pieceOf(y660, "^", 8);
            String maxRefills = "";
            String line = ddrg + "^" + generic + "^" + price + "^" + nonForm + "^" + dispUnit + "^" + maxRefills;
            // Remap piece 4 to orderable item via ^ORD(101.43,"ID","<ndf>;99PSP",0)
            String oi = store.treeOrder("ORD", 1, "101.43", "ID", ndf + ";99PSP", "");
            if (!oi.isEmpty()) {
                String oiZero = store.treeGet("ORD", "101.43", oi, "0");
                if (oiZero == null) {
                    oiZero = "";
                }
                String oiName = VistaGlobalStore.pieceOf(oiZero, "^", 1);
                line = VistaGlobalStore.pieceOf(line, "^", 1) + "^"
                        + VistaGlobalStore.pieceOf(line, "^", 2) + "^"
                        + VistaGlobalStore.pieceOf(line, "^", 3) + "^" + oi + "^" + oiName;
            }
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse isSply(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ps = store.get("ORD10143", ien, "PS");
        if (ps == null) {
            ps = "";
        }
        String p5 = VistaGlobalStore.pieceOf(ps, "^", 5);
        return VistaRpc.RpcResponse.single(rpc, "1".equals(p5) ? "1" : "0");
    }

    private VistaRpc.RpcResponse medIsIv(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ps = store.get("ORD10143", ien, "PS");
        if (ps == null) {
            ps = "";
        }
        String p1 = VistaGlobalStore.pieceOf(ps, "^", 1);
        return VistaRpc.RpcResponse.single(rpc, "2".equals(p1) ? "1" : "0");
    }

    private VistaRpc.RpcResponse scSts(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SCSTS^ORWDPS33: return service connected eligibility for patient.
        // ORWP94 = PS MEDS dialog exists in ^ORD(101.41,"AB","PS MEDS",0)
        // If SC^PSOCP returns true -> VAL=0
        // If not ORWP94 and RXST^IBARXEU(dfn)>0 -> VAL=0
        // else VAL=1
        String orvp = req.arg(0);
        String ordrug = req.arg(1);
        boolean orwp94 = !store.treeOrder("ORD", 1, "101.41", "AB", "PS MEDS", "").isEmpty();
        // SC^PSOCP: service connected check via patient's SC status in ^DPT(dfn,.36) or ^DG
        if (!orvp.isEmpty()) {
            String scFlag = store.treeGet("DPT", orvp, ".36");
            if (scFlag == null) {
                scFlag = "";
            }
            String scP1 = VistaGlobalStore.pieceOf(scFlag, "^", 1);
            if ("1".equals(scP1) || "Y".equalsIgnoreCase(scP1)) {
                return VistaRpc.RpcResponse.single(rpc, "0");
            }
        }
        if (!orwp94 && !orvp.isEmpty()) {
            // RXST^IBARXEU(dfn) - check patient's RX copay status
            String rxst = store.treeGet("DPT", orvp, "RXST");
            if (rxst != null && !rxst.isEmpty()) {
                try {
                    if (Integer.parseInt(rxst.trim()) > 0) {
                        return VistaRpc.RpcResponse.single(rpc, "0");
                    }
                } catch (NumberFormatException ignored) {
                    // fall through
                }
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse valQty(String rpc, VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (x.length() > 12) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (!x.matches("\\d{0,8}(\\.\\d{0,2})?")) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        double d;
        try {
            d = Double.parseDouble(x);
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (d <= 0 || d > 99999999) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse valRate(String rpc, VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null) {
            x = "";
        }
        String upper = x.toUpperCase();
        if (upper.endsWith("RH/LM") && x.length() >= 5) {
            x = x.substring(0, x.length() - 5);
        }
        x = x.trim();
        if (x.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^");
        }
        return VistaRpc.RpcResponse.single(rpc, "1^" + x);
    }

    private VistaRpc.RpcResponse valRoute(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null) {
            x = "";
        }
        String upper = x.toUpperCase();
        if (upper.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ien = "";
        while (!(ien = store.treeOrder("PS", 1, "51.2", ien)).isEmpty()) {
            String zero = store.treeGet("PS", "51.2", ien, "0");
            if (zero == null) {
                zero = "";
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String abb = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (abb.isEmpty()) {
                abb = name;
            }
            String nameU = name.toUpperCase();
            String abbU = abb.toUpperCase();
            if (nameU.equals(upper) || abbU.equals(upper)) {
                return VistaRpc.RpcResponse.single(rpc, ien + "^" + abb);
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWDPS33 ----

    private VistaRpc.RpcResponse clzDs(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String drg = req.arg(1);
        String dsup = req.arg(2);
        String oi = req.arg(3);
        if (pat.isEmpty() || drg.isEmpty() || dsup.isEmpty() || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        int dsupVal;
        try {
            dsupVal = Integer.parseInt(dsup.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ordfrStr = store.get("DPT", pat, "CLZDS");
        if (ordfrStr == null || ordfrStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        int ordfr;
        try {
            ordfr = Integer.parseInt(ordfrStr.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (dsupVal <= ordfr && (dsupVal == 7 || dsupVal == 14 || dsupVal == 28)) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        String msg = "Patient eligibility for this medication will only allow a Days Supply of ";
        if (ordfr == 28) {
            return VistaRpc.RpcResponse.single(rpc, "0^" + msg
                    + "28 days with 0 refills, 14 days with up to 1 refill, or 7 days with up to 3 refills.");
        }
        if (ordfr == 14) {
            return VistaRpc.RpcResponse.single(rpc, "0^" + msg
                    + "14 days with 0 refills, or 7 days with up to 1 refill.");
        }
        if (ordfr == 7) {
            return VistaRpc.RpcResponse.single(rpc, "0^" + msg + "7 with 0 refills.");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse compLoc(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        String loc = req.arg(1);
        if (orid.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String zero = store.get("OR100", orid, "0");
        if (zero == null) {
            zero = "";
        }
        String p10 = VistaGlobalStore.pieceOf(zero, "^", 10);
        String locNum = loc == null ? "" : loc.trim();
        if (!locNum.equals(p10)) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWDPS5 ----

    private VistaRpc.RpcResponse isVtp(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String odien = req.arg(0);
        if (odien.isEmpty() || !store.exists("OR100", odien)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String verb = firstIen(store, "ORD10002", "VERBAL");
        String tel = firstIen(store, "ORD10002", "TELEPHONED");
        String pol = firstIen(store, "ORD10002", "POLICY");
        // Last activity: $O(^OR(100,odien,8,"?"),-1)
        String lastAct = store.treeOrder("OR", -1, "100", odien, "8", "");
        if (lastAct.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String node = store.treeGet("OR", "100", odien, "8", lastAct, "0");
        if (node == null) {
            node = "";
        }
        String natr = VistaGlobalStore.pieceOf(node, "^", 12);
        if (natr.equals(verb) || natr.equals(tel) || natr.equals(pol)) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse lesGrp(String rpc, VistaGlobalStore store) {
        // LESGRP^ORWDPS5: return display group IENs for LAB, BLOOD BANK, CHEMISTRY.
        String lab = firstIen(store, "ORD10098", "LAB");
        if (lab.isEmpty()) {
            lab = firstIen(store, "ORD10098", "LABORATORY");
        }
        String bldbk = firstIen(store, "ORD10098", "BLOOD BANK");
        String chem = firstIen(store, "ORD10098", "CHEMISTRY");
        if (lab.isEmpty() || bldbk.isEmpty() || chem.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, lab + "^" + bldbk + "^" + chem);
    }

    // ---- ORWDRA ----

    private VistaRpc.RpcResponse radDef(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~Common Procedures");
        List<String> procs = store.orderIens("RAMIS");
        for (String ien : procs) {
            String name = store.get("RAMIS", ien, "0");
            if (name == null) {
                name = "";
            }
            out.add("i" + ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        out.add("~Modifiers");
        out.add("~Urgencies");
        out.add("~Transport");
        out.add("~Category");
        out.add("~Submit to");
        out.add("~Ask Submit=1");
        out.add("~Last 7 Days");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- ORWDSD1 ----

    private VistaRpc.RpcResponse odSlct(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ODSLCT^ORWDSD1: return default lists for dialog.
        // ~ShortList, ~PreReq, ~Info sections. PreReq/Info read from XPAR.
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        out.add("~ShortList");
        out.add("~PreReq");
        // PREREQ: GETLST^XPAR for "OR SD DIALOG PREREQ" at SYS level
        List<String> pre = k.xparGetList("SYS", "OR SD DIALOG PREREQ");
        for (String line : pre) {
            String val = VistaGlobalStore.pieceOf(line, "^", 2);
            if (!val.isEmpty()) {
                out.add(val);
            }
        }
        out.add("~Info");
        // INFO: GETWP^XPAR for "OR SD ADDITIONAL INFORMATION" at SYS level
        List<String> info = k.xparGetWP("SYS", "OR SD ADDITIONAL INFORMATION", "1");
        for (String line : info) {
            out.add("t" + line);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- ORWDX ----

    private VistaRpc.RpcResponse wrLst(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10141");
        for (String ien : iens) {
            String name = store.get("ORD10141", ien, "0");
            if (name == null) {
                name = "";
            }
            String dlgName = VistaGlobalStore.pieceOf(name, "^", 1);
            out.add(dlgName + "^" + dlgName);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- ORWDX1 ----

    private VistaRpc.RpcResponse ordMatch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oryarr = req.arg(1);
        if (oryarr == null || oryarr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        String[] lines = oryarr.split("\n", -1);
        int match = 1;
        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }
            String orderId = VistaGlobalStore.pieceOf(line, "^", 1);
            String status = VistaGlobalStore.pieceOf(line, "^", 2);
            String ien = VistaGlobalStore.pieceOf(orderId, ";", 1);
            String action = VistaGlobalStore.pieceOf(orderId, ";", 2);
            if ("0".equals(orderId) && action.isEmpty()) {
                continue;
            }
            String node3 = store.get("OR100", ien, "3");
            if (node3 == null) {
                node3 = "";
            }
            if (status.equals(VistaGlobalStore.pieceOf(node3, "^", 3))) {
                continue;
            }
            String statusNode = store.get("ORD10001", status, "0");
            if (statusNode == null) {
                statusNode = "";
            }
            if ("DISCONTINUED/EDIT".equals(VistaGlobalStore.pieceOf(statusNode, "^", 1))) {
                continue;
            }
            String actNode = store.get("OR100", ien, "8," + action);
            if (actNode == null) {
                actNode = "";
            }
            if (!status.equals(VistaGlobalStore.pieceOf(actNode, "^", 15))) {
                match = 0;
                break;
            }
        }
        return VistaRpc.RpcResponse.single(rpc, String.valueOf(match));
    }

    private VistaRpc.RpcResponse stChange(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String oryarr = req.arg(1);
        if (oryarr == null || oryarr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String[] lines = oryarr.split("\n", -1);
        for (String line : lines) {
            if (line.isEmpty()) {
                continue;
            }
            String pharmId = VistaGlobalStore.pieceOf(line, "^", 1);
            String status = VistaGlobalStore.pieceOf(line, "^", 2);
            String current = store.get("PSRX", pharmId, "STATUS");
            if (current == null) {
                current = "";
            }
            if (!status.toUpperCase().equals(current.toUpperCase())) {
                return VistaRpc.RpcResponse.single(rpc, "1");
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWDX2 ----

    private VistaRpc.RpcResponse dcReason(String rpc, VistaGlobalStore store) {
        // DCREASON^ORWDX2: return list of DC reasons.
        // Iterate ^ORD(100.03,ien,0), filter inactive/not-OR-pkg/nature=auto/EHRM.
        // Then apply SYS "OR DC REASON LIST" ordering, then append remaining.
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        out.add("~DCReason");
        String orPkg = firstIen(store, "DIC4", "OR");
        String autoNat = firstIen(store, "ORD10002", "A");
        Map<String, String> byName = new LinkedHashMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("ORD", 1, "100.03", ien)).isEmpty()) {
            String x = store.treeGet("ORD", "100.03", ien, "0");
            if (x == null) {
                x = "";
            }
            if (!VistaGlobalStore.pieceOf(x, "^", 4).isEmpty()) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(x, "^", 5).equals(orPkg)) {
                continue;
            }
            if (VistaGlobalStore.pieceOf(x, "^", 7).equals(autoNat)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x, "^", 1);
            if ("EHRM TRANSITIONED UTILITY".equals(name)) {
                continue;
            }
            if ("EHRM TRANSITIONED".equals(name)) {
                // ONEHR^ORACCESS - skip if not one-HR enabled; treat as not enabled
                continue;
            }
            byName.put(name, "i" + ien + "^" + name);
        }
        // Apply SYS "OR DC REASON LIST" ordering
        List<String> seq = k.xparGetList("SYS", "OR DC REASON LIST");
        for (String entry : seq) {
            String seqIen = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (seqIen.isEmpty()) {
                continue;
            }
            String seqZero = store.treeGet("ORD", "100.03", seqIen, "0");
            if (seqZero == null) {
                continue;
            }
            String seqName = VistaGlobalStore.pieceOf(seqZero, "^", 1);
            if (byName.containsKey(seqName)) {
                out.add("i" + seqIen + "^" + seqName);
                byName.remove(seqName);
            }
        }
        for (String line : byName.values()) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- ORWDXA ----

    private VistaRpc.RpcResponse dcReqIen(String rpc, VistaGlobalStore store) {
        // DCREQIEN^ORWDXA: $O(^ORD(100.03,"S","REQ",0)) - first IEN in "S" xref for REQ
        String ien = store.treeOrder("ORD", 1, "100.03", "S", "REQ", "");
        return VistaRpc.RpcResponse.single(rpc, ien);
    }

    private VistaRpc.RpcResponse hold(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String ien = VistaGlobalStore.pieceOf(orid, ";", 1);
        String zero = store.get("OR100", ien, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String actDa = "1";
        List<String> out = new ArrayList<>();
        out.add(ien + ";" + actDa + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse unhold(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String ien = VistaGlobalStore.pieceOf(orid, ";", 1);
        String zero = store.get("OR100", ien, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String actDa = "1";
        List<String> out = new ArrayList<>();
        out.add(ien + ";" + actDa + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse valid(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        String action = req.arg(1);
        if (orid.isEmpty() || "0".equals(orid)) {
            return VistaRpc.RpcResponse.single(rpc, "This order has been deleted.");
        }
        String ien = VistaGlobalStore.pieceOf(orid, ";", 1);
        if (!store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.single(rpc, "This order has been deleted!");
        }
        if ("XFR".equals(action)) {
            action = "RW";
        }
        if ("VR".equals(action) || "CR".equals(action)) {
            return VistaRpc.RpcResponse.single(rpc, "You are not authorized to verify these orders.");
        }
        return VistaRpc.RpcResponse.single(rpc, "");
    }

    // ---- helpers ----

    private String firstIen(VistaGlobalStore store, String global, String name) {
        List<String> matches = store.searchByNamePrefix(global, name, 1);
        if (matches.isEmpty()) {
            return "";
        }
        return matches.get(0);
    }
}
