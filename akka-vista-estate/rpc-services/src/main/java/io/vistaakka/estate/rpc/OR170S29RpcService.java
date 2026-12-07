package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S29RpcService implements VistaRpcService {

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
                "ORWDSD1 GETINFO",
                "ORWDX CHANGE",
                "ORWDX DLGQUIK",
                "ORWDX LOADRSP",
                "ORWDX MSG",
                "ORWDX1 DCORIG",
                "ORWDX1 DCREN",
                "ORWDX1 PATWARD",
                "ORWDX1 UNDCORIG",
                "ORWDXA ISACTOI",
                "ORWDXA OFCPLX",
                "ORWDXA WCGET",
                "ORWDXA1 FLAGACT",
                "ORWDXA1 FLAGTXTS",
                "ORWDXC CLRALLGY",
                "ORWDXC DISPLAY",
                "ORWDXC SESSION",
                "ORWDXQ GETQNAM",
                "ORWDXQ PUTQNAM",
                "ORWDXVB RAW",
                "ORWDXVB RESULTS",
                "ORWDXVB SUBCHK",
                "ORWDXVB VBTNS",
                "ORWGN GNLOC"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "ORWDSD1 GETINFO" -> getInfo(req, store);
            case "ORWDX CHANGE" -> change(req, store);
            case "ORWDX DLGQUIK" -> dlgQuik(req, store);
            case "ORWDX LOADRSP" -> loadRsp(req, store);
            case "ORWDX MSG" -> msg(req, store);
            case "ORWDX1 DCORIG" -> dcOrig(req, store);
            case "ORWDX1 DCREN" -> dcRen(req, store);
            case "ORWDX1 PATWARD" -> patWard(req, store);
            case "ORWDX1 UNDCORIG" -> undcOrig(req, store);
            case "ORWDXA ISACTOI" -> isActOi(req, store);
            case "ORWDXA OFCPLX" -> ofCplx(req, store);
            case "ORWDXA WCGET" -> wcGet(req, store);
            case "ORWDXA1 FLAGACT" -> flagAct(req, store);
            case "ORWDXA1 FLAGTXTS" -> flagTxts(req, store);
            case "ORWDXC CLRALLGY" -> clrAllgy(req, store);
            case "ORWDXC DISPLAY" -> display(req, store);
            case "ORWDXC SESSION" -> session(req, store);
            case "ORWDXQ GETQNAM" -> getQnam(req, store);
            case "ORWDXQ PUTQNAM" -> putQnam(req, store);
            case "ORWDXVB RAW" -> raw(req, store);
            case "ORWDXVB RESULTS" -> results(req, store);
            case "ORWDXVB SUBCHK" -> subChk(req, store);
            case "ORWDXVB VBTNS" -> vbtns(req, store);
            case "ORWGN GNLOC" -> gnLoc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hloc = req.arg(0);
        String what = req.arg(1);
        if (hloc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String div = store.piece("SC", hloc, "0", 4);
        String clstp = store.piece("SC", hloc, "0", 7);
        StringBuilder ent = new StringBuilder("LOC.`").append(hloc);
        if (!clstp.isEmpty() && isPositive(clstp)) {
            ent.append('^').append("CST.`").append(clstp);
        }
        if (!div.isEmpty() && isPositive(div)) {
            ent.append('^').append("DIV.`").append(div);
        }
        ent.append('^').append("SYS");
        List<String> lines = new ArrayList<>();
        if ("INFO".equals(what)) {
            String v = store.get("XTV898951", ent.toString(), "OR SD ADDITIONAL INFORMATION");
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        } else if ("PRE".equals(what)) {
            String v = store.get("XTV898951", ent.toString(), "OR SD DIALOG PREREQ");
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse change(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orclst = req.arg(0);
        String dfn = req.arg(1);
        if (orclst.isEmpty() || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> lines = new ArrayList<>();
        String[] items = orclst.split("\\^");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String orien = item;
            int semi = orien.indexOf(';');
            if (semi >= 0) {
                orien = orien.substring(0, semi);
            }
            if (orien.isEmpty()) {
                continue;
            }
            String orloc = VistaGlobalStore.pieceOf(item, "^", 2);
            String ordg = store.piece("OR100", orien, "0", 11);
            String dial = store.piece("OR100", orien, "3", 4);
            lines.add(orien + "^" + orloc + "^" + ordg + "^" + dial);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dlgQuik(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qo = req.arg(0);
        if (qo.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return loadRspInternal(req, store, qo, "");
    }

    private VistaRpc.RpcResponse loadRsp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rspid = req.arg(0);
        String trans = req.arg(1);
        if (rspid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return loadRspInternal(req, store, rspid, trans);
    }

    private VistaRpc.RpcResponse loadRspInternal(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                                 String rspid, String trans) {
        List<String> lines = new ArrayList<>();
        if (rspid.contains("-")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (rspid.startsWith("X")) {
            String orifn = rspid.substring(1);
            int semi = orifn.indexOf(';');
            if (semi >= 0) {
                orifn = orifn.substring(0, semi);
            }
            if (orifn.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
            List<String> iens = store.orderIens("OR100");
            for (String ien : iens) {
                if (ien.equals(orifn)) {
                    String v = store.get("OR100", ien, "4.5");
                    if (v != null && !v.isEmpty()) {
                        lines.add(v);
                    }
                }
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (isPositive(rspid)) {
            String v = store.get("ORD10143", rspid, "6");
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse msg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String v = store.get("ORD10143", ien, "8");
        if (v != null && !v.isEmpty()) {
            lines.add(v);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dcOrig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse dcRen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oryarr = req.arg(0);
        if (oryarr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] items = oryarr.split("\\^");
        for (String orgid : items) {
            if (orgid.isEmpty()) {
                continue;
            }
            String orid = orgid;
            int semi = orid.indexOf(';');
            if (semi >= 0) {
                orid = orid.substring(0, semi);
            }
            if (orid.isEmpty()) {
                continue;
            }
            String or3 = store.get("OR100", orid, "3");
            if (or3 == null) {
                continue;
            }
            String statusIen = VistaGlobalStore.pieceOf(or3, "^", 3);
            String statusName = store.get("ORD10001", statusIen, "0");
            if (statusName == null || !"PENDING".equals(VistaGlobalStore.pieceOf(statusName, "^", 1))) {
                continue;
            }
            String org = VistaGlobalStore.pieceOf(or3, "^", 5);
            if (org.isEmpty() || !isPositive(org)) {
                continue;
            }
            String origStatus = store.piece("OR100", org, "3", 3);
            String origStatusName = store.get("ORD10001", origStatus, "0");
            if (origStatusName != null && "EXPIRED".equals(VistaGlobalStore.pieceOf(origStatusName, "^", 1))) {
                continue;
            }
            String renewed = VistaGlobalStore.pieceOf(or3, "^", 11);
            if (!"2".equals(renewed)) {
                continue;
            }
            String act = store.piece("OR100", org, "3", 7);
            lines.add(orgid + "^" + org + ";" + act + "^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patWard(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ward = store.get("DPT", dfn, ".1");
        if (ward == null || ward.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> matches = store.searchByNamePrefix("DIC42", ward, 1);
        String wardIen = matches.isEmpty() ? "" : matches.get(0);
        String roomBed = wardIen.isEmpty() ? "" : store.piece("DIC42", wardIen, "44", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), ward + "^" + roomBed);
    }

    private VistaRpc.RpcResponse undcOrig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oryarr = req.arg(0);
        if (oryarr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] items = oryarr.split("\\^");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String orien = item;
            int semi = orien.indexOf(';');
            if (semi >= 0) {
                orien = orien.substring(0, semi);
            }
            if (orien.isEmpty()) {
                continue;
            }
            lines.add(orien + "^0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse isActOi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        if (oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String inact = store.get("ORD10143", oi, ".1");
        if (inact != null && !inact.isEmpty()) {
            String name = store.piece("ORD10143", oi, "0", 1);
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    name + " has been inactivated and may not be ordered anymore.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse ofCplx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        String prtorder = req.arg(1);
        if (orid.isEmpty() || !store.exists("OR100", orid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String pkg = store.piece("OR100", orid, "0", 14);
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String or3 = store.get("OR100", orid, "3");
        if (or3 != null && !or3.isEmpty()) {
            String p9 = VistaGlobalStore.pieceOf(or3, "^", 9);
            if (p9.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "");
            }
            prtorder = p9;
        }
        if (prtorder.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x3 = store.get("OR100", prtorder, "3");
        String orda = x3 == null ? "" : VistaGlobalStore.pieceOf(x3, "^", 7);
        String prtKey = prtorder + ";" + orda;
        String numchds = store.piece("OR100", prtKey, "2", 4);
        if (!numchds.isEmpty() && isPositive(numchds) && Integer.parseInt(numchds) > 2) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "COMPLEX-PSI^" + prtKey);
        }
        String nowVal = store.get("OR100", prtKey, "4.5");
        if (nowVal != null && "1".equals(VistaGlobalStore.pieceOf(nowVal, "^", 1))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "COMPLEX-PSI^" + prtKey);
    }

    private VistaRpc.RpcResponse wcGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String orifn = orid;
        int semi = orifn.indexOf(';');
        String act = "";
        if (semi >= 0) {
            act = orifn.substring(semi + 1);
            orifn = orifn.substring(0, semi);
        }
        if (orifn.isEmpty() || act.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String v = store.get("OR100", orifn, "8," + act + ",5");
        if (v != null && !v.isEmpty()) {
            lines.add(v);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse flagAct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String action = req.arg(1);
        if (action.isEmpty()) {
            action = "ALL";
        }
        if (orifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        if ("RECIPIENTS".equals(action) || "ALL".equals(action)) {
            String v = store.get("OR100", orifn, "FLAG");
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
            if (!"ALL".equals(action)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        if ("COMMENTS".equals(action) || "ALL".equals(action)) {
            String v = store.get("OR100", orifn, "FLAGCOM");
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse flagTxts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifns = req.arg(0);
        if (ifns.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] items = ifns.split("\\^");
        for (String ifn : items) {
            if (ifn.isEmpty()) {
                continue;
            }
            String orifn = ifn;
            int semi = orifn.indexOf(';');
            if (semi >= 0) {
                orifn = orifn.substring(0, semi);
            }
            if (orifn.isEmpty()) {
                continue;
            }
            String reason = store.get("OR100", orifn, "FLAGREASON");
            if (reason != null && !reason.isEmpty()) {
                lines.add(orifn + "^" + reason);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clrAllgy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !isPositive(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse display(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String fid = req.arg(1);
        if (dfn.isEmpty() || fid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String v = store.get("OR100", dfn, "CHK|" + fid);
        if (v != null && !v.isEmpty()) {
            lines.add(VistaGlobalStore.pieceOf(v, "^", 4));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse session(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(0);
        String orlst = req.arg(1);
        if (orvp.isEmpty() || orlst.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] items = orlst.split("\\^");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(item, ";", 2);
            if (!"1".equals(p2)) {
                continue;
            }
            String p3 = VistaGlobalStore.pieceOf(item, "^", 3);
            if ("0".equals(p3)) {
                continue;
            }
            lines.add(VistaGlobalStore.pieceOf(item, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getQnam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String crc = req.arg(0);
        if (crc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String root = "ORWDQ " + crc;
        List<String> matches = store.searchByNamePrefix("ORD10141", root, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dlg = matches.get(0);
        String name = store.piece("ORD10141", dlg, "0", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), name);
    }

    private VistaRpc.RpcResponse putQnam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse raw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orx = req.arg(1);
        if (dfn.isEmpty() || orx.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] items = orx.split("\\^");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String ortst = VistaGlobalStore.pieceOf(item, "^", 1);
            if (ortst.isEmpty()) {
                continue;
            }
            String v = store.get("LRRR", dfn, ortst);
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse results(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orx = req.arg(1);
        if (dfn.isEmpty() || orx.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("RECENT LAB RESULTS:");
        lines.add("Test    Result    Units      Range     Collected       Accession     Sts");
        lines.add("----    ------    -----      -----     ---------       ---------     ---");
        String[] items = orx.split("\\^");
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String ortst = VistaGlobalStore.pieceOf(item, "^", 1);
            if (ortst.isEmpty()) {
                continue;
            }
            String v = store.get("LRRR", dfn, ortst);
            if (v != null && !v.isEmpty()) {
                lines.add(v);
            }
        }
        if (lines.size() < 4) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse subChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tstnm = req.arg(0);
        if (tstnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> vbts = store.searchByNamePrefix("ORD10143", tstnm, 1);
        if (!vbts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "t");
        }
        List<String> vbcs = store.searchByNamePrefix("ORD10143", tstnm, 1);
        if (!vbcs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "c");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse vbtns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String v = store.get("XTV898951", "ALL", "ORWDXVB VBECS TNS CHECK");
        if (v == null || v.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), v);
    }

    private VistaRpc.RpcResponse gnLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orfrom = req.arg(0);
        String dir = req.arg(1);
        if (dir.isEmpty()) {
            dir = "1";
        }
        List<String> lines = new ArrayList<>();
        String v = store.get("XTV898951", "ALL", "OR GN LOCATIONS");
        if (v == null || v.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] items = v.split("\\^");
        int cnt = 0;
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(item, "^", 2);
            if (name.isEmpty()) {
                continue;
            }
            if (!orfrom.isEmpty()) {
                int cmp = name.compareTo(orfrom);
                if ("1".equals(dir) && cmp <= 0) {
                    continue;
                }
                if ("-1".equals(dir) && cmp >= 0) {
                    continue;
                }
            }
            lines.add(item);
            cnt++;
            if (cnt >= 44) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}