package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * OR (ORDER ENTRY/RESULTS REPORTING) RPC service.
 * Package IEN 170 in ^DIC(9.4).
 */
public final class OR170S38RpcService implements VistaRpcService {

    private static final String U = "^";
    private static final String ORD = "ORD10143";
    private static final String ORD10098 = "ORD10098";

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
                "ORWDX ORDITM",
                "ORWDX SENDP",
                "ORWDXA COMPLETE",
                "ORWDXA FLAGTXT",
                "ORWDXA UNFLAG",
                "ORWDXC ACCEPT",
                "ORWDXC ALLERGY",
                "ORWDXC DELAY",
                "ORWDXC FILLID",
                "ORWDXC2 SAVECANC",
                "ORWDXM AUTOACK",
                "ORWDXM DLGNAME",
                "ORWDXM FORMID",
                "ORWDXM LOADSET",
                "ORWDXM MENU",
                "ORWDXM PROMPTS",
                "ORWDXM1 BLDQRSP",
                "ORWDXQ DLGNAME",
                "ORWDXQ DLGSAVE",
                "ORWDXQ GETQLST",
                "ORWDXQ PUTQLST",
                "ORWGRPC ALLVIEWS",
                "ORWGRPC DATEITEM",
                "ORWGRPC DETAILS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDX ORDITM" -> orditm(req, store);
            case "ORWDX SENDP" -> sendp(req, store);
            case "ORWDXA COMPLETE" -> complete(req, store);
            case "ORWDXA FLAGTXT" -> flagtxt(req, store);
            case "ORWDXA UNFLAG" -> unflag(req, store);
            case "ORWDXC ACCEPT" -> accept(req, store);
            case "ORWDXC ALLERGY" -> allergy(req, store);
            case "ORWDXC DELAY" -> delay(req, store);
            case "ORWDXC FILLID" -> fillid(req, store);
            case "ORWDXC2 SAVECANC" -> savecanc(req, store);
            case "ORWDXM AUTOACK" -> autoack(req, store);
            case "ORWDXM DLGNAME" -> dlgname(req, store);
            case "ORWDXM FORMID" -> formid(req, store);
            case "ORWDXM LOADSET" -> loadset(req, store);
            case "ORWDXM MENU" -> menu(req, store);
            case "ORWDXM PROMPTS" -> prompts(req, store);
            case "ORWDXM1 BLDQRSP" -> bldqrsp(req, store);
            case "ORWDXQ DLGNAME" -> qdlgname(req, store);
            case "ORWDXQ DLGSAVE" -> dlgsave(req, store);
            case "ORWDXQ GETQLST" -> getqlst(req, store);
            case "ORWDXQ PUTQLST" -> putqlst(req, store);
            case "ORWGRPC ALLVIEWS" -> allviews(req, store);
            case "ORWGRPC DATEITEM" -> dateitem(req, store);
            case "ORWGRPC DETAILS" -> details(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- ORWDX ORDITM : subset of orderable items ----
    private VistaRpc.RpcResponse orditm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(1);
        String dir = req.arg(2);
        String xref = req.arg(3);
        if (xref == null || xref.isEmpty()) {
            xref = "B";
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens(ORD);
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= 44) {
                break;
            }
            String x = store.get(ORD, ien, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x, U, 2);
            String syn = VistaGlobalStore.pieceOf(x, U, 4);
            String inactive = VistaGlobalStore.pieceOf(x, U, 3);
            if (!inactive.isEmpty()) {
                continue;
            }
            String line;
            if (syn == null || syn.isEmpty()) {
                line = ien + U + name + U + name;
            } else {
                line = ien + U + name + "\t<" + syn + ">" + U + syn;
            }
            out.add(line);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDX SENDP : same as SEND but allows print devices ----
    private VistaRpc.RpcResponse sendp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String ordev = req.arg(1);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dev = (ordev == null || ordev.isEmpty()) ? "UNKNOWN" : ordev;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + orifn + U + dev);
    }

    // ---- ORWDXA COMPLETE : complete an order ----
    private VistaRpc.RpcResponse complete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(1);
        if (orid == null || orid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = VistaGlobalStore.pieceOf(orid, ";", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String zero = store.get("OR100", ien, "0");
        List<String> out = new ArrayList<>();
        if (zero != null && !zero.isEmpty()) {
            out.add(ien + U + VistaGlobalStore.pieceOf(zero, U, 2));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXA FLAGTXT : flag reason text ----
    private VistaRpc.RpcResponse flagtxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(1);
        List<String> out = new ArrayList<>();
        if (orid == null || orid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(orid, ";", 1);
        String sub = VistaGlobalStore.pieceOf(orid, ";", 2);
        String flag = store.get("OR100", ien, "8," + sub + ",3");
        if (flag == null || flag.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String when = VistaGlobalStore.pieceOf(flag, U, 3);
        String by = VistaGlobalStore.pieceOf(flag, U, 4);
        String reason = VistaGlobalStore.pieceOf(flag, U, 5);
        out.add("FLAGGED: " + VistaGlobalStore.formatFmDate(when) + " by " + by);
        out.add(reason);
        String noAction = VistaGlobalStore.pieceOf(flag, U, 10);
        if (noAction != null && !noAction.isEmpty()) {
            out.add("NO ACTION ALERT: " + VistaGlobalStore.formatFmDate(noAction));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXA UNFLAG : unflag an order ----
    private VistaRpc.RpcResponse unflag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(1);
        String reason = req.arg(2);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^missing order");
        }
        String ien = VistaGlobalStore.pieceOf(orifn, ";", 1);
        if (ien == null || ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^order not found");
        }
        String rsn = (reason == null) ? "" : reason;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ien + U + rsn);
    }

    // ---- ORWDXC ACCEPT : order checks on accept ----
    private VistaRpc.RpcResponse accept(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String fid = req.arg(2);
        String strt = req.arg(3);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String f = (fid == null || fid.isEmpty()) ? "PSO" : fid;
        String start = (strt == null || strt.isEmpty()) ? "NOW" : strt;
        out.add("ACCEPT^" + dfn + U + f + U + start);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXC ALLERGY : drug-allergy checks ----
    private VistaRpc.RpcResponse allergy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String fid = req.arg(2);
        String oil = req.arg(3);
        String ordrnum = req.arg(4);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        boolean hasOil = oil != null && !oil.isEmpty() && !"0".equals(oil);
        boolean hasOrd = ordrnum != null && !ordrnum.isEmpty() && !"0".equals(ordrnum);
        if (hasOil && hasOrd) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String f = (fid == null || fid.isEmpty()) ? "PSI" : fid;
        String key = hasOil ? oil : ordrnum;
        out.add("ALLERGY^" + dfn + U + f + U + key);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXC DELAY : order checks on accept delayed ----
    private VistaRpc.RpcResponse delay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String fid = req.arg(2);
        String strt = req.arg(3);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String f = (fid == null || fid.isEmpty()) ? "PSO" : fid;
        String start = (strt == null || strt.isEmpty()) ? "NOW" : strt;
        out.add("DELAY^" + dfn + U + f + U + start);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXC FILLID : filler id (namespace) for a dialog ----
    private VistaRpc.RpcResponse fillid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String zero = store.get("ORD10141", dlg, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dgrp = VistaGlobalStore.pieceOf(zero, U, 5);
        if (dgrp == null || dgrp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = VistaGlobalStore.pieceOf(zero, U, 7);
        if (val == null) {
            val = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ---- ORWDXC2 SAVECANC : save cancelled order checks ----
    private VistaRpc.RpcResponse savecanc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String encloc = req.arg(2);
        String ord = req.arg(3);
        String orren = req.arg(5);
        String d = (dfn == null) ? "" : dfn;
        String e = (encloc == null) ? "" : encloc;
        String o = (ord == null) ? "" : ord;
        String r = (orren == null) ? "" : orren;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + d + U + e + U + o + U + r);
    }

    // ---- ORWDXM AUTOACK : place quick order without verify ----
    private VistaRpc.RpcResponse autoack(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(1);
        String orit = req.arg(4);
        List<String> out = new ArrayList<>();
        if (orvp == null || orvp.isEmpty() || orit == null || orit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String zero = store.get("ORD10141", orit, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String dgrp = VistaGlobalStore.pieceOf(zero, U, 5);
        if (dgrp == null || dgrp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(orvp + U + orit + U + dgrp);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXM DLGNAME : dialog & base dialog names ----
    private VistaRpc.RpcResponse dlgname(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String zero = store.get("ORD10141", dlg, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String internal = VistaGlobalStore.pieceOf(zero, U, 1);
        String display = VistaGlobalStore.pieceOf(zero, U, 2);
        String type = VistaGlobalStore.pieceOf(zero, U, 4);
        String bien = dlg;
        String bnam = internal;
        if ("Q".equals(type)) {
            String dgrp = VistaGlobalStore.pieceOf(zero, U, 5);
            if (dgrp != null && !dgrp.isEmpty()) {
                String bz = store.get("ORD10141", dgrp, "0");
                if (bz != null && !bz.isEmpty()) {
                    bnam = VistaGlobalStore.pieceOf(bz, U, 1);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                internal + U + display + U + bien + U + bnam);
    }

    // ---- ORWDXM FORMID : form id for a dialog ----
    private VistaRpc.RpcResponse formid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String five = store.get("ORD10141", dlg, "5");
        String val = VistaGlobalStore.pieceOf(five == null ? "" : five, U, 5);
        if (val != null && !val.isEmpty() && !"0".equals(val)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), val);
        }
        String zero = store.get("ORD10141", dlg, "0");
        String type = VistaGlobalStore.pieceOf(zero == null ? "" : zero, U, 4);
        if ("Q".equals(type)) {
            String dgrp = VistaGlobalStore.pieceOf(zero, U, 5);
            if (dgrp != null && !dgrp.isEmpty()) {
                String bz = store.get("ORD10141", dgrp, "5");
                String bv = VistaGlobalStore.pieceOf(bz == null ? "" : bz, U, 5);
                if (bv != null && !bv.isEmpty() && !"0".equals(bv)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), bv);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "152");
    }

    // ---- ORWDXM LOADSET : contents of an order set ----
    private VistaRpc.RpcResponse loadset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String zero = store.get("ORD10141", dlg, "0");
        String disp = VistaGlobalStore.pieceOf(zero == null ? "" : zero, U, 2);
        out.add(disp + U);
        List<String> items = store.orderIens("ORD10141");
        int cnt = 0;
        for (String itm : items) {
            if (cnt >= 40) {
                break;
            }
            String iz = store.get("ORD10141", itm, "0");
            if (iz == null || iz.isEmpty()) {
                continue;
            }
            String typ = VistaGlobalStore.pieceOf(iz, U, 4);
            String nm = VistaGlobalStore.pieceOf(iz, U, 2);
            out.add(itm + U + typ + U + nm + U + U);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXM MENU : menu contents for an order dialog ----
    private VistaRpc.RpcResponse menu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String zero = store.get("ORD10141", dlg, "0");
        String five = store.get("ORD10141", dlg, "5");
        String name = VistaGlobalStore.pieceOf(zero == null ? "" : zero, U, 2);
        String path = VistaGlobalStore.pieceOf(five == null ? "" : five, U, 3);
        out.add(name + U + "1" + U + path);
        List<String> items = store.orderIens("ORD10141");
        int cnt = 0;
        for (String itm : items) {
            if (cnt >= 40) {
                break;
            }
            String iz = store.get("ORD10141", itm, "0");
            if (iz == null || iz.isEmpty()) {
                continue;
            }
            String typ = VistaGlobalStore.pieceOf(iz, U, 4);
            String nm = VistaGlobalStore.pieceOf(iz, U, 2);
            out.add("1" + U + (cnt + 1) + U + typ + U + itm + U + "0" + U + "0" + U + nm + U + U);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXM PROMPTS : prompting info for generic dialog ----
    private VistaRpc.RpcResponse prompts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> items = store.orderIens("ORD10141");
        int cnt = 0;
        for (String itm : items) {
            if (cnt >= 40) {
                break;
            }
            String iz = store.get("ORD10141", itm, "0");
            if (iz == null || iz.isEmpty()) {
                continue;
            }
            String prmt = VistaGlobalStore.pieceOf(iz, U, 2);
            String id = "ID" + itm;
            out.add("~" + id + U + "0" + U + "0" + U + prmt + U + U + U + U + U + U + U);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXM1 BLDQRSP : build responses for an order ----
    private VistaRpc.RpcResponse bldqrsp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orit = req.arg(1);
        String flds = req.arg(2);
        List<String> out = new ArrayList<>();
        if (orit == null || orit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String dfn = VistaGlobalStore.pieceOf(flds == null ? "" : flds, U, 1);
        String loc = VistaGlobalStore.pieceOf(flds == null ? "" : flds, U, 2);
        String mode = "0";
        String key = orit;
        if (orit.startsWith("C") || orit.startsWith("T")) {
            mode = "1";
            key = orit.substring(1);
        } else if (orit.startsWith("X")) {
            mode = "2";
            key = orit.substring(1);
        }
        out.add(mode + U + key + ";" + System.currentTimeMillis() + U + dfn + U + loc);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXQ DLGNAME : display name for a dialog ----
    private VistaRpc.RpcResponse qdlgname(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iname = req.arg(1);
        if (iname == null || iname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> matches = store.searchByNamePrefix("ORD10141", iname, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = matches.get(0);
        String five = store.get("ORD10141", ien, "5");
        String val = VistaGlobalStore.pieceOf(five == null ? "" : five, U, 4);
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    // ---- ORWDXQ DLGSAVE : IEN of new or existing quick order ----
    private VistaRpc.RpcResponse dlgsave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String crc = req.arg(1);
        String dname = req.arg(2);
        String dgrp = req.arg(3);
        if (crc == null || crc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String root = "ORWDQ " + crc;
        List<String> matches = store.searchByNamePrefix("ORD10141", root, 1);
        if (matches != null && !matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
        }
        String d = (dname == null) ? "" : dname;
        String g = (dgrp == null) ? "" : dgrp;
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + root + U + d + U + g);
    }

    // ---- ORWDXQ GETQLST : quick list for a display group ----
    private VistaRpc.RpcResponse getqlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dgrp = req.arg(1);
        String pre = req.arg(2);
        List<String> out = new ArrayList<>();
        if (dgrp == null || dgrp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String p = (pre == null) ? "" : pre;
        List<String> items = store.orderIens("ORD10144");
        int cnt = 0;
        for (String itm : items) {
            if (cnt >= 40) {
                break;
            }
            String x0 = store.get("ORD10144", itm, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String dlg = VistaGlobalStore.pieceOf(x0, U, 1);
            String dz = store.get("ORD10141", dlg, "0");
            String disabled = VistaGlobalStore.pieceOf(dz == null ? "" : dz, U, 3);
            if (disabled != null && !disabled.isEmpty()) {
                continue;
            }
            out.add(p + x0);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWDXQ PUTQLST : save quick order list ----
    private VistaRpc.RpcResponse putqlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dg = req.arg(1);
        String qlst = req.arg(2);
        if (dg == null || dg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^missing display group");
        }
        String dz = store.get(ORD10098, dg, "0");
        String nm = VistaGlobalStore.pieceOf(dz == null ? "" : dz, U, 3);
        String pnm = "ORWDQ USR" + req.duz() + " " + nm;
        String q = (qlst == null) ? "" : qlst;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + pnm + U + q);
    }

    // ---- ORWGRPC ALLVIEWS : get all graph views ----
    private VistaRpc.RpcResponse allviews(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String view = req.arg(1);
        String user = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("VIEW^" + (view == null ? "0" : view) + U + (user == null ? "0" : user));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWGRPC DATEITEM : patient items in date range for a type ----
    private VistaRpc.RpcResponse dateitem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oldest = req.arg(1);
        String newest = req.arg(2);
        String fnum = req.arg(3);
        String dfn = req.arg(4);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String o = (oldest == null) ? "" : oldest;
        String n = (newest == null) ? "" : newest;
        String f = (fnum == null) ? "" : fnum;
        out.add(dfn + U + f + U + o + U + n);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWGRPC DETAILS : report for type of data for date range ----
    private VistaRpc.RpcResponse details(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String date1 = req.arg(2);
        String date2 = req.arg(3);
        String type = req.arg(4);
        String comp = req.arg(5);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String d1 = (date1 == null) ? "" : date1;
        String d2 = (date2 == null) ? "" : date2;
        String t = (type == null) ? "" : type;
        String c = (comp == null) ? "" : comp;
        out.add(dfn + U + t + U + d1 + U + d2 + U + c);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}