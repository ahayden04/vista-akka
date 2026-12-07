package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S41RpcService implements VistaRpcService {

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
                "ORAM1 UNLOCK",
                "ORAM2 REMIND",
                "ORAM3 COMPENT",
                "ORAMSET GET",
                "ORB DELETE ALERT",
                "ORBCMA5 GETIVID",
                "ORBCMA5 GETUD",
                "ORBCMA5 GETUDID",
                "ORBCMA5 JOB",
                "ORBCMA5 LOCK",
                "ORBCMA5 ODITMBC",
                "ORBCMA5 UNLOCK",
                "ORDEA AUINTENT",
                "ORDEA PINLKCHK",
                "ORDEA PINLKSET",
                "OREDITOR SAVE",
                "OREVNTX PAT",
                "ORHEDITOR SAVE",
                "ORIMO IMOLOC",
                "ORIMO IMOOD",
                "ORIMO ISCLOC",
                "ORIMO ISIVQO",
                "ORNORC CANCEL",
                "OROTHCL GET");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORAM1 UNLOCK" -> oram1Unlock(req, store);
            case "ORAM2 REMIND" -> oram2Remind(req, store);
            case "ORAM3 COMPENT" -> oram3Compent(req, store);
            case "ORAMSET GET" -> oramsetGet(req, store);
            case "ORB DELETE ALERT" -> orbDeleteAlert(req, store);
            case "ORBCMA5 GETIVID" -> orbcm5Getivid(req, store);
            case "ORBCMA5 GETUD" -> orbcm5Getud(req, store);
            case "ORBCMA5 GETUDID" -> orbcm5Getudid(req, store);
            case "ORBCMA5 JOB" -> orbcm5Job(req, store);
            case "ORBCMA5 LOCK" -> orbcm5Lock(req, store);
            case "ORBCMA5 ODITMBC" -> orbcm5Oditmbc(req, store);
            case "ORBCMA5 UNLOCK" -> orbcm5Unlock(req, store);
            case "ORDEA AUINTENT" -> ordeaAuIntent(req, store);
            case "ORDEA PINLKCHK" -> ordeaPinlkchk(req, store);
            case "ORDEA PINLKSET" -> ordeaPinlkset(req, store);
            case "OREDITOR SAVE" -> oreditorSave(req, store);
            case "OREVNTX PAT" -> orevntxPat(req, store);
            case "ORHEDITOR SAVE" -> orheditorSave(req, store);
            case "ORIMO IMOLOC" -> orimoImoloc(req, store);
            case "ORIMO IMOOD" -> orimoImood(req, store);
            case "ORIMO ISCLOC" -> orimoIscloc(req, store);
            case "ORIMO ISIVQO" -> orimoIsivqo(req, store);
            case "ORNORC CANCEL" -> ornorcCancel(req, store);
            case "OROTHCL GET" -> orothclGet(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse oram1Unlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || parseInt(dfn) < 1) {
            return VistaRpc.RpcResponse.single("ORAM1 UNLOCK", "0");
        }
        if (!store.exists("ORAM103", dfn)) {
            return VistaRpc.RpcResponse.single("ORAM1 UNLOCK", "0");
        }
        return VistaRpc.RpcResponse.single("ORAM1 UNLOCK", "1");
    }

    private VistaRpc.RpcResponse oram2Remind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String dt = req.arg(1);
        String rem = req.arg(2);
        if (parseInt(dfn) <= 0 || dt.isEmpty() || rem.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORAM2 REMIND", "0");
        }
        if (!store.exists("ORAM103", dfn)) {
            return VistaRpc.RpcResponse.single("ORAM2 REMIND", "0");
        }
        return VistaRpc.RpcResponse.single("ORAM2 REMIND", "1");
    }

    private VistaRpc.RpcResponse oram3Compent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String duz = req.arg(1);
        String ccode = req.arg(2);
        String cdate = req.arg(4);
        if (parseInt(dfn) <= 0 || duz.isEmpty() || parseInt(ccode) <= 0 || cdate.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORAM3 COMPENT", "0");
        }
        if (!store.exists("ORAM103", dfn)) {
            return VistaRpc.RpcResponse.single("ORAM3 COMPENT", "0");
        }
        return VistaRpc.RpcResponse.single("ORAM3 COMPENT", "1");
    }

    private VistaRpc.RpcResponse oramsetGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String vdt = req.arg(1);
        String div = ent.isEmpty() ? "ALL" : ent;
        List<String> lines = new ArrayList<>();
        lines.add("DIVISION^" + div);
        lines.add("VISIT DATE^" + (vdt.isEmpty() ? "" : VistaGlobalStore.formatFmDate(vdt)));
        lines.add("ICD VERSION^ICD-9-CM");
        lines.add("ADDRESS LINE 1^" + nz(store.get("XTV898951", div, "1")));
        lines.add("ADDRESS LINE 2^" + nz(store.get("XTV898951", div, "2")));
        lines.add("ADDRESS LINE 3^" + nz(store.get("XTV898951", div, "3")));
        lines.add("CLINIC PHONE^" + nz(store.get("XTV898951", div, "10")));
        lines.add("CLINIC FAX^" + nz(store.get("XTV898951", div, "11")));
        lines.add("TOLL FREE PHONE^" + nz(store.get("XTV898951", div, "12")));
        return VistaRpc.RpcResponse.array("ORAMSET GET", lines);
    }

    private VistaRpc.RpcResponse orbDeleteAlert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        if (xqaid.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORB DELETE ALERT", "FALSE");
        }
        return VistaRpc.RpcResponse.single("ORB DELETE ALERT", "TRUE");
    }

    private VistaRpc.RpcResponse orbcm5Getivid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = findByName(store, "ORD10141", "PSJI OR PAT FLUID OE");
        return VistaRpc.RpcResponse.single("ORBCMA5 GETIVID", ien.isEmpty() ? "0" : ien);
    }

    private VistaRpc.RpcResponse orbcm5Getud(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oditm = req.arg(0);
        if (oditm.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORBCMA5 GETUD", "");
        }
        String udien = findByName(store, "ORD10144", "ORWDSET UD RX");
        if (udien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORBCMA5 GETUD", "");
        }
        List<String> subs = store.orderIens("ORD10144");
        for (String sub : subs) {
            String val = store.get("ORD10144", udien, "20," + sub);
            if (val != null && oditm.equals(VistaGlobalStore.pieceOf(val, "^", 1))) {
                return VistaRpc.RpcResponse.single("ORBCMA5 GETUD", val);
            }
        }
        return VistaRpc.RpcResponse.single("ORBCMA5 GETUD", "");
    }

    private VistaRpc.RpcResponse orbcm5Getudid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = findByName(store, "ORD10141", "PSJ OR PAT OE");
        return VistaRpc.RpcResponse.single("ORBCMA5 GETUDID", ien.isEmpty() ? "0" : ien);
    }

    private VistaRpc.RpcResponse orbcm5Job(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single("ORBCMA5 JOB", "1");
    }

    private VistaRpc.RpcResponse orbcm5Lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orjob = req.arg(1);
        if (parseInt(dfn) <= 0) {
            return VistaRpc.RpcResponse.single("ORBCMA5 LOCK", "0^Invalid patient");
        }
        if (orjob.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORBCMA5 LOCK", "0^Invalid Job");
        }
        return VistaRpc.RpcResponse.single("ORBCMA5 LOCK", "1");
    }

    private VistaRpc.RpcResponse orbcm5Oditmbc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("0^0");
        return VistaRpc.RpcResponse.array("ORBCMA5 ODITMBC", lines);
    }

    private VistaRpc.RpcResponse orbcm5Unlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orjob = req.arg(1);
        if (parseInt(dfn) <= 0 || orjob.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORBCMA5 UNLOCK", "0");
        }
        return VistaRpc.RpcResponse.single("ORBCMA5 UNLOCK", "1");
    }

    private VistaRpc.RpcResponse ordeaAuIntent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String state = req.arg(1);
        if (parseInt(orifn) <= 0) {
            return VistaRpc.RpcResponse.single("ORDEA AUINTENT", "0");
        }
        if (!store.exists("OR100", orifn)) {
            return VistaRpc.RpcResponse.single("ORDEA AUINTENT", "0");
        }
        if (!"1".equals(state) && !"0".equals(state)) {
            return VistaRpc.RpcResponse.single("ORDEA AUINTENT", "0");
        }
        return VistaRpc.RpcResponse.single("ORDEA AUINTENT", "1");
    }

    private VistaRpc.RpcResponse ordeaPinlkchk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORDEA PINLKCHK", "0");
        }
        String lock = store.get("XTMP", "OR DEA PIN LOCK", duz);
        if (lock == null || lock.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORDEA PINLKCHK", "0");
        }
        return VistaRpc.RpcResponse.single("ORDEA PINLKCHK", "1");
    }

    private VistaRpc.RpcResponse ordeaPinlkset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORDEA PINLKSET", "");
        }
        return VistaRpc.RpcResponse.single("ORDEA PINLKSET", "1");
    }

    private VistaRpc.RpcResponse oreditorSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String json = req.arg(0);
        if (json.isEmpty()) {
            return VistaRpc.RpcResponse.array("OREDITOR SAVE", List.of("error^No input"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("success^true");
        return VistaRpc.RpcResponse.array("OREDITOR SAVE", lines);
    }

    private VistaRpc.RpcResponse orevntxPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (parseInt(dfn) <= 0) {
            return VistaRpc.RpcResponse.array("OREVNTX PAT", List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^0");
        return VistaRpc.RpcResponse.array("OREVNTX PAT", lines);
    }

    private VistaRpc.RpcResponse orheditorSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String json = req.arg(0);
        if (json.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORHEDITOR SAVE", List.of("error^No input"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("success^true");
        return VistaRpc.RpcResponse.array("ORHEDITOR SAVE", lines);
    }

    private VistaRpc.RpcResponse orimoImoloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String dfn = req.arg(1);
        if (parseInt(loc) <= 0) {
            return VistaRpc.RpcResponse.single("ORIMO IMOLOC", "-1");
        }
        String type = store.piece("SC", loc, "0", 3);
        if ("C".equals(type)) {
            return VistaRpc.RpcResponse.single("ORIMO IMOLOC", "1");
        }
        return VistaRpc.RpcResponse.single("ORIMO IMOLOC", "-1");
    }

    private VistaRpc.RpcResponse orimoImood(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orderId = req.arg(0);
        if (parseInt(orderId) <= 0 || !store.exists("OR100", orderId)) {
            return VistaRpc.RpcResponse.single("ORIMO IMOOD", "0");
        }
        String dgrp = store.piece("OR100", orderId, "0", 11);
        String cmgrp = findByName(store, "ORD10098", "CLINIC MEDICATIONS");
        String cigrp = findByName(store, "ORD10098", "CLINIC INFUSIONS");
        if (dgrp.equals(cmgrp) || dgrp.equals(cigrp)) {
            return VistaRpc.RpcResponse.single("ORIMO IMOOD", "1");
        }
        return VistaRpc.RpcResponse.single("ORIMO IMOOD", "0");
    }

    private VistaRpc.RpcResponse orimoIscloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aloc = req.arg(0);
        if (parseInt(aloc) <= 0 || !store.exists("SC", aloc)) {
            return VistaRpc.RpcResponse.single("ORIMO ISCLOC", "0");
        }
        String type = store.piece("SC", aloc, "0", 3);
        return VistaRpc.RpcResponse.single("ORIMO ISCLOC", "C".equals(type) ? "1" : "0");
    }

    private VistaRpc.RpcResponse orimoIsivqo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlgid = req.arg(0);
        if (parseInt(dlgid) <= 0 || !store.exists("ORD10141", dlgid)) {
            return VistaRpc.RpcResponse.single("ORIMO ISIVQO", "0");
        }
        String ivgrp = findByName(store, "ORD10098", "IV RX");
        String dlgtyp = store.piece("ORD10141", dlgid, "0", 4);
        String dlggrp = store.piece("ORD10141", dlgid, "0", 5);
        if ("Q".equals(dlgtyp) && dlggrp.equals(ivgrp)) {
            return VistaRpc.RpcResponse.single("ORIMO ISIVQO", "1");
        }
        return VistaRpc.RpcResponse.single("ORIMO ISIVQO", "0");
    }

    private VistaRpc.RpcResponse ornorcCancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (parseInt(dfn) <= 0) {
            return VistaRpc.RpcResponse.single("ORNORC CANCEL", "0");
        }
        return VistaRpc.RpcResponse.single("ORNORC CANCEL", "1");
    }

    private VistaRpc.RpcResponse orothclGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ordt = req.arg(1);
        if (parseInt(dfn) <= 0) {
            return VistaRpc.RpcResponse.array("OROTHCL GET", List.of("-1^patient IEN is not defined"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^0");
        return VistaRpc.RpcResponse.array("OROTHCL GET", lines);
    }

    private static String findByName(VistaGlobalStore store, String global, String name) {
        List<String> hits = store.searchByNamePrefix(global, name, 1);
        if (hits == null || hits.isEmpty()) {
            return "";
        }
        return hits.get(0);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static int parseInt(String s) {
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