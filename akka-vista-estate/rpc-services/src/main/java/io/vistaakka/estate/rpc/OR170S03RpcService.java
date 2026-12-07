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

/**
 * OR (ORDER ENTRY/RESULTS REPORTING) package RPC service.
 * Package IEN 170 in ^DIC(9.4).
 */
public final class OR170S03RpcService implements VistaRpcService {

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
                "ORECS01 CHKESSO",
                "ORECS01 GETDIV",
                "ORECS01 SAVPATH",
                "ORECS01 VSITID",
                "OREDITOR LONGLIST",
                "OREVNTX ACTIVE",
                "OREVNTX1 AUTHMREL",
                "OREVNTX1 EXISTS",
                "OREVNTX1 GETDLG",
                "OREVNTX1 ISDCOD",
                "OREVNTX1 ISPASS",
                "OREVNTX1 ISPASS1",
                "OREVNTX1 MATCH",
                "OREVNTX1 MULTS",
                "OREVNTX1 PRMPTID",
                "OREVNTX1 PROMPT IDS",
                "OREVNTX1 PUTEVNT",
                "ORHRPC LOOKUP",
                "ORIRPCCL GETCLICK",
                "ORNEWPERS NEWPERSON",
                "ORPDMP CHCKTASK",
                "ORPDMP STRTPDMP",
                "ORPDMP VIEWEDREPORT",
                "ORPDMPNT MAKENOTE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORECS01 CHKESSO" -> chkEsso(req, store);
            case "ORECS01 GETDIV" -> getDiv(req, store);
            case "ORECS01 SAVPATH" -> savPath(req);
            case "ORECS01 VSITID" -> vsitId(req, store);
            case "OREDITOR LONGLIST" -> longList(req, store);
            case "OREVNTX ACTIVE" -> active(req, store);
            case "OREVNTX1 AUTHMREL" -> authMrel(req, store);
            case "OREVNTX1 EXISTS" -> exists(req, store);
            case "OREVNTX1 GETDLG" -> getDlg(req, store);
            case "OREVNTX1 ISDCOD" -> isdCod(req, store);
            case "OREVNTX1 ISPASS" -> isPass(req, store);
            case "OREVNTX1 ISPASS1" -> isPass1(req, store);
            case "OREVNTX1 MATCH" -> match(req, store);
            case "OREVNTX1 MULTS" -> mults(req, store);
            case "OREVNTX1 PRMPTID" -> prmptId(req, store);
            case "OREVNTX1 PROMPT IDS" -> prtIds(req, store);
            case "OREVNTX1 PUTEVNT" -> putEvnt(req, store);
            case "ORHRPC LOOKUP" -> lookup(req);
            case "ORIRPCCL GETCLICK" -> getClick(req, store);
            case "ORNEWPERS NEWPERSON" -> newPerson(req);
            case "ORPDMP CHCKTASK" -> chckTask(req);
            case "ORPDMP STRTPDMP" -> strtPdmp(req, store);
            case "ORPDMP VIEWEDREPORT" -> viewedReport(req);
            case "ORPDMPNT MAKENOTE" -> makeNote(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- ORECS01 ----

    private VistaRpc.RpcResponse chkEsso(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // $$PATCH^XPDUTL("XWB*1.1*26") - check if patch XWB*1.1*26 is installed.
        // ^DIC(9.4,"C","XWB") -> package IEN; then ^DIC(9.4,IEN,22,"B","1.1") -> version IEN;
        // then ^DIC(9.4,IEN,22,VERIEN,"PAH","B","26") or "26 SEQ" -> patch installed.
        try {
            String pkgIen = "";
            while (!(pkgIen = store.treeOrder("DIC", 1, "9.4", "C", "XWB", pkgIen)).isEmpty()) {
                if (!pkgIen.isEmpty()) {
                    break;
                }
            }
            if (pkgIen.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
            String verIen = "";
            while (!(verIen = store.treeOrder("DIC", 1, "9.4", pkgIen, "22", "B", "1.1", verIen)).isEmpty()) {
                if (!verIen.isEmpty()) {
                    break;
                }
            }
            if (verIen.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
            String patchIen = "";
            while (!(patchIen = store.treeOrder("DIC", 1, "9.4", pkgIen, "22", verIen, "PAH", "B", "26", patchIen)).isEmpty()) {
                if (!patchIen.isEmpty()) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "1");
                }
            }
            String seqIen = "";
            while (!(seqIen = store.treeOrder("DIC", 1, "9.4", pkgIen, "22", verIen, "PAH", "B", "26 SEQ", seqIen)).isEmpty()) {
                if (!seqIen.isEmpty()) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "1");
                }
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETDIV^ORECS01: S ORY=0 ; S:$G(DUZ(2)) ORY=DUZ(2)
        // DUZ(2) is the user's default division, stored in ^VA(200,DUZ,0) piece 2.
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            duz = "1";
        }
        try {
            String div = store.treePiece("VA", 2, "200", duz, "0");
            if (div != null && !div.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), div);
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse savPath(VistaRpc.RpcRequest req) {
        String ecpath = req.arg(0);
        if (ecpath == null || ecpath.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = VistaGlobalStore.pieceOf(ecpath, "=", 2);
        if (val == null) {
            val = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "\"" + val + "\"");
    }

    private VistaRpc.RpcResponse vsitId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vststr = req.arg(0);
        if (vststr == null || vststr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dtPart = VistaGlobalStore.pieceOf(vststr, ";", 2);
        String ptPart = VistaGlobalStore.pieceOf(vststr, ";", 4);
        String ptid = ptPart == null ? "" : ptPart.replaceAll("[^0-9].*$", "");
        if (ptid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // ^AUPNVSIT("AA",PTID,DTREF) - not in available globals; return 0.
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- OREDITOR ----

    private VistaRpc.RpcResponse longList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // LONGLIST^OREDITOR: decode JSON, validate id/longListId/patientId, then
        // resolve editor id from ^ORI(101.71,...) and execute the long list lookup.
        String json = req.arg(0);
        if (json == null || json.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Panel ID not passed in\",\"success\":false}"));
        }
        String id = extractJsonField(json, "id");
        if (id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Panel ID not passed in\",\"success\":false}"));
        }
        // Resolve editor id from ^ORI(101.71,<top>,"PKG",<pkg>,"LOC",<loc>,"ITM",<panel>,30) piece 5
        String eid = resolveEditorId(store, id);
        if (eid.isEmpty() || "0".equals(eid)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Editor ID not passed in\",\"success\":false}"));
        }
        String longListId = extractJsonField(json, "longListId");
        if (longListId.isEmpty() || "0".equals(longListId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"LongList Lookup ID not passed in\",\"success\":false}"));
        }
        String patientId = extractJsonField(json, "patientId");
        if (patientId.isEmpty() || "0".equals(patientId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Patient id not found\",\"success\":false}"));
        }
        // The actual long-list lookup requires executing an M routine (ONCLICKEXECODE^ORIUTL)
        // which is not available in pure Java. Return success with empty results.
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("{\"success\":true}"));
    }

    /**
     * Resolve the editor id from the panel id string "top;pkg;loc;panel".
     * Reads ^ORI(101.71,top,"PKG",pkg,"LOC",loc,"ITM",panel,30) piece 5.
     */
    private static String resolveEditorId(VistaGlobalStore store, String ids) {
        if (ids == null || ids.isEmpty()) {
            return "";
        }
        String[] parts = ids.split(";", -1);
        String top = parts.length > 0 ? parts[0].trim() : "";
        String pkg = parts.length > 1 ? parts[1].trim() : "";
        String loc = parts.length > 2 ? parts[2].trim() : "";
        String panel = parts.length > 3 ? parts[3].trim() : "";
        if (top.isEmpty() || "0".equals(top)) {
            return "";
        }
        try {
            String node30 = store.treeGet("ORI", "101.71", top, "PKG", pkg, "LOC", loc, "ITM", panel, "30");
            if (node30 == null || node30.isEmpty()) {
                return "";
            }
            String eid = VistaGlobalStore.pieceOf(node30, "^", 5);
            return eid == null ? "" : eid.trim();
        } catch (RuntimeException ignored) {
            return "";
        }
    }

    // ---- OREVNTX ----

    private VistaRpc.RpcResponse active(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type == null) {
            type = "";
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        String nm = "";
        while (!(nm = store.treeOrder("ORD", 1, "100.5", "C", nm)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "100.5", "C", nm, ien)).isEmpty()) {
                String ienNum = ien.replaceAll("[^0-9].*$", "");
                if (ienNum.isEmpty()) {
                    continue;
                }
                String x0 = store.treeGet("ORD", "100.5", ienNum, "0");
                if (x0 == null || x0.isEmpty()) {
                    continue;
                }
                String typeCode = VistaGlobalStore.pieceOf(x0, "^", 2);
                if (typeCode == null || typeCode.isEmpty()) {
                    // Child event: inherit parent's type
                    String parent = VistaGlobalStore.pieceOf(x0, "^", 12);
                    if (parent != null && !parent.isEmpty()) {
                        String parentX0 = store.treeGet("ORD", "100.5", parent, "0");
                        typeCode = VistaGlobalStore.pieceOf(parentX0, "^", 2);
                    }
                }
                if (!type.isEmpty() && (typeCode == null || !type.contains(typeCode))) {
                    continue;
                }
                // Skip parent events (those with children in "DAD")
                String dad = store.treeOrder("ORD", 1, "100.5", "DAD", ienNum, "");
                if (dad != null && !dad.isEmpty()) {
                    continue;
                }
                cnt++;
                out.add(ienNum + "^" + x0);
            }
        }
        if (cnt > 0) {
            out.add(0, cnt + "");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- OREVNTX1 ----

    private VistaRpc.RpcResponse authMrel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // AUTHMREL^OREVNTX1 -> $$CANREL^OREV3
        // CANREL^OREV3 checks if the user holds the ORES key (^XUSEC("ORES",DUZ)).
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            duz = "1";
        }
        try {
            String val = store.treeGet("XUSEC", "ORES", duz);
            if (val != null && !val.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1");
            }
            String val2 = store.treeGet("XUSEC", "ORELSE", duz);
            if (val2 != null && !val2.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1");
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse exists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String evt = req.arg(1);
        if (evt == null || evt.isEmpty() || "0".equals(evt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            String ptevt = store.treeOrder("ORE", 1, "100.2", "AE", dfn, evt, "");
            if (ptevt != null && !ptevt.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ptevt);
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getDlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlgid = req.arg(0);
        if (dlgid == null || dlgid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = dlgid.replaceAll("[^0-9].*$", "");
        if (ien.isEmpty() || "0".equals(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.treeGet("ORD", "101.41", ien, "0");
        if (x0 == null || x0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x5 = store.treeGet("ORD", "101.41", ien, "5");
        String dgrp = VistaGlobalStore.pieceOf(x0, "^", 5);
        String dfid = VistaGlobalStore.pieceOf(x5, "^", 5);
        String dtxt = VistaGlobalStore.pieceOf(x5, "^", 4);
        String dtyp = VistaGlobalStore.pieceOf(x0, "^", 4);
        if (dtxt == null || dtxt.isEmpty()) {
            dtxt = VistaGlobalStore.pieceOf(x0, "^", 2);
        }
        if ("M".equals(dtyp) && (dfid == null || dfid.isEmpty())) {
            dfid = "1001";
        }
        String result = ien + ";" + nz(dfid) + ";" + nz(dgrp) + ";" + nz(dtyp) + "^" + nz(dtxt);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse isdCod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = orifn.replaceAll("[^0-9].*$", "");
        if (ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String x3 = store.get("OR100", ien, "3");
        String status = VistaGlobalStore.pieceOf(x3, "^", 3);
        String pas = ";1;2;7;13;";
        if (status != null && pas.contains(";" + status + ";")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse isPass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptevtid = req.arg(0);
        String evttype = req.arg(1);
        if (ptevtid == null || ptevtid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String evt = VistaGlobalStore.pieceOf(store.get("ORD10098", ptevtid, "0"), "^", 12);
        if (evt == null || evt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pass = VistaGlobalStore.pieceOf(store.get("ORD10098", evt, "0"), "^", 7);
        return VistaRpc.RpcResponse.single(req.rpcName(), passFlag(pass, evttype));
    }

    private VistaRpc.RpcResponse isPass1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evtid = req.arg(0);
        String evttype = req.arg(1);
        if (evtid == null || evtid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pass = VistaGlobalStore.pieceOf(store.get("ORD10098", evtid, "0"), "^", 7);
        return VistaRpc.RpcResponse.single(req.rpcName(), passFlag(pass, evttype));
    }

    private String passFlag(String pass, String evttype) {
        if ("T".equals(evttype) && pass != null && !pass.isEmpty()) {
            try {
                int p = Integer.parseInt(pass.trim());
                if (p > 0 && p < 4) {
                    return "1";
                }
            } catch (NumberFormatException ignored) {
                return "0";
            }
        }
        return "0";
    }

    private VistaRpc.RpcResponse match(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String evt = req.arg(1);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)
                || evt == null || evt.isEmpty() || "0".equals(evt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // $$MATCH^OREVNT - not resolvable; return 0.
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse mults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evtid = req.arg(0);
        if (evtid == null || evtid.isEmpty() || "0".equals(evtid)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String x0 = store.treeGet("ORD", "100.5", evtid, "0");
        String prtevt = VistaGlobalStore.pieceOf(x0, "^", 12);
        String target = evtid;
        if (prtevt != null && !prtevt.isEmpty()) {
            try {
                if (Integer.parseInt(prtevt.trim()) > 0) {
                    target = prtevt;
                }
            } catch (NumberFormatException ignored) {
                // keep evtid
            }
        }
        List<String> out = new ArrayList<>();
        String i = "";
        while (!(i = store.treeOrder("ORD", 1, "100.5", target, "TS", i)).isEmpty()) {
            String x = store.treePiece("ORD", 1, "100.5", target, "TS", i, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String specIen = x.replaceAll("[^0-9].*$", "");
            if (specIen.isEmpty()) {
                continue;
            }
            String name = store.treePiece("DIC", 1, "45.7", specIen, "0");
            out.add(specIen + "^" + nz(name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse prmptId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ^ORD(101.41,"B","OR GTX EVENT") -> IEN
        try {
            String ien = store.treeOrder("ORD", 1, "101.41", "B", "OR GTX EVENT", "");
            if (ien != null && !ien.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ien);
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse prtIds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PRTIDS^OREVNTX1: return treating specialty prompt id ^ attending provider prompt id
        String orts = "";
        String oratt = "";
        try {
            String tsIen = store.treeOrder("ORD", 1, "101.41", "B", "OR GTX TREATING SPECIALTY", "");
            if (tsIen != null && !tsIen.isEmpty()) {
                String node1 = store.treeGet("ORD", "101.41", tsIen, "1");
                if (node1 != null && !node1.isEmpty()) {
                    orts = piecesRange(node1, "^", 2, 3);
                }
            }
            String attIen = store.treeOrder("ORD", 1, "101.41", "B", "OR GTX PROVIDER", "");
            if (attIen != null && !attIen.isEmpty()) {
                String node1 = store.treeGet("ORD", "101.41", attIen, "1");
                if (node1 != null && !node1.isEmpty()) {
                    oratt = piecesRange(node1, "^", 2, 3);
                }
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), orts + "~" + oratt);
    }

    private VistaRpc.RpcResponse putEvnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PUTEVNT^OREVNTX1 -> $$NEW^OREVNT(DFN,EVT,ORIFN)
        // Creates a new patient delayed event in file #100.2. This is a write
        // operation; we cannot mutate the store. Return the existing PTEVT if
        // one already exists for this patient/event, otherwise 0.
        String dfn = req.arg(0);
        String evt = req.arg(1);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)
                || evt == null || evt.isEmpty() || "0".equals(evt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            String ptevt = store.treeOrder("ORE", 1, "100.2", "AE", dfn, evt, "");
            if (ptevt != null && !ptevt.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ptevt);
            }
        } catch (RuntimeException ignored) {
            // fall through
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- ORHRPC ----

    private VistaRpc.RpcResponse lookup(VistaRpc.RpcRequest req) {
        String json = req.arg(0);
        if (json == null || json.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"hasPrevious\":\"false\",\"hasMore\":\"false\"}"));
        }
        String tag = extractJsonField(json, "tag");
        Map<String, String> out = new LinkedHashMap<>();
        out.put("hasPrevious", "false");
        out.put("hasMore", "false");
        if (tag.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(toJson(out)));
        }
        switch (tag) {
            case "actionLookup", "colorLookup", "dataLookup", "imageLookup", "locationLookup" -> {
                out.put("promptValue", tag.substring(0, 1).toUpperCase());
            }
            case "editorLookup", "packageLookup", "providerLookup",
                 "nvaProviderLookup", "similarProvider" -> {
                // no additional data resolvable
            }
            default -> {
                // unknown tag
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(toJson(out)));
    }

    // ---- ORIRPCCL ----

    private VistaRpc.RpcResponse getClick(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETCLICK^ORIRPCCL: decode JSON, validate required fields, resolve info array,
        // then dispatch to the appropriate action handler.
        String json = req.arg(0);
        if (json == null || json.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Problem decoding JSON document.\",\"success\":false}"));
        }
        String id = extractJsonField(json, "id");
        if (id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Panel ids not found\",\"success\":false}"));
        }
        String patientId = extractJsonField(json, "patientId");
        if (patientId.isEmpty() || "0".equals(patientId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Patient id not found.\",\"success\":false}"));
        }
        String pkg = extractJsonField(json, "package");
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Package name not found.\",\"success\":false}"));
        }
        String user = extractJsonField(json, "connectionUser");
        if (user.isEmpty() || "0".equals(user)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Connected user information not found.\",\"success\":false}"));
        }
        String isNat = extractJsonField(json, "isNational");
        if (isNat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Is national value not found.\",\"success\":false}"));
        }
        // Validate the panel id components against ^ORI(101.71,...)
        String[] parts = id.split(";", -1);
        String top = parts.length > 0 ? parts[0].trim() : "";
        String pkIdx = parts.length > 1 ? parts[1].trim() : "";
        String locIdx = parts.length > 2 ? parts[2].trim() : "";
        String panelIdx = parts.length > 3 ? parts[3].trim() : "";
        if (top.isEmpty() || "0".equals(top)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Top level entry in file #101.71 not found.\",\"success\":false}"));
        }
        if (pkIdx.isEmpty() || "0".equals(pkIdx)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Package level entry in file #101.71 entry not found.\",\"success\":false}"));
        }
        if (locIdx.isEmpty() || "0".equals(locIdx)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Location level entry in file #101.71 entry for package entry not found.\",\"success\":false}"));
        }
        if (panelIdx.isEmpty() || "0".equals(panelIdx)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Panel level entry in file #101.71 entry for package entry not found.\",\"success\":false}"));
        }
        // The actual click processing requires executing an M routine (ONCLICKEXECODE^ORIUTL)
        // which is not available in pure Java. Return success with empty results.
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("{\"success\":true}"));
    }

    // ---- ORNEWPERS ----

    private VistaRpc.RpcResponse newPerson(VistaRpc.RpcRequest req) {
        String params = req.arg(0);
        if (params == null || params.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        // Full NEW PERSON search logic depends on many globals not exposed; return empty list.
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    // ---- ORPDMP ----

    private VistaRpc.RpcResponse chckTask(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        String logIens = req.arg(1);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "DFN is null."));
        }
        if (logIens == null || logIens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "ORLOGIENS is null."));
        }
        // ^XTMP(ORXSUB) not available; report still running.
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^" + logIens));
    }

    private VistaRpc.RpcResponse strtPdmp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // STRTPDMP^ORPDMP: validate inputs, check PDMP enablement via XPAR, then
        // either task the query or run it in the foreground.
        String user = req.arg(0);
        String cosigner = req.arg(1);
        String dfn = req.arg(2);
        String vstr = req.arg(3);

        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "DFN is null."));
        }
        if (vstr == null || vstr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "ORVSTR is null."));
        }

        VistaKernelLib k = new VistaKernelLib(store);

        // Check if PDMP is enabled: $$GET^XPAR("ALL","OR PDMP TURN ON",1,"I")
        String pdmpOn = safeXparGet(k, "ALL", "OR PDMP TURN ON", "1");
        if (!isTruthy(pdmpOn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "The PDMP functionality has been DISABLED."));
        }

        // Check if Note write access is disabled: $$GET^XPAR("ALL","OR CPRS TABS WRITE ACCESS","N")
        String writeAccess = safeXparGet(k, "ALL", "OR CPRS TABS WRITE ACCESS", "N");
        if (!isTruthy(writeAccess)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "CPRS write access for 'Notes' has been disabled."));
        }

        // Determine if the user is an authorized provider (holds ORES key).
        String duz = (user == null || user.isEmpty()) ? req.duz() : user;
        if (duz == null || duz.isEmpty()) {
            duz = "1";
        }
        boolean authUser = isAuthorized(store, duz);

        // If not authorized, check delegation enablement.
        if (!authUser) {
            String delegEnabled = safeXparGet(k, "ALL", "OR PDMP DELEGATION ENABLED", "1");
            if (!isTruthy(delegEnabled)) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("-1", "The PDMP delegate feature has been disabled. Only authorized healthcare providers can run a PDMP query."));
            }
            // Delegate must have an email defined.
            if (!hasEmail(store, duz)) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("-1",
                                "Your VistA account does not have your domain email address defined. You need to have it defined to make a PDMP query as a delegate.",
                                " ",
                                "You can log back into CPRS using your PIV card to link your VistA account with your PIV card, and that should populate your VistA account with your domain email address."));
            }
            // Cosigner must be an authorized provider.
            String cos = cosigner == null ? "" : cosigner.trim();
            if (cos.isEmpty() || !isAuthorized(store, cos)) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("-1", "You need to be an authorized healthcare provider to run a PDMP query, or if you are a delegate, you need to select an authorized healthcare provider."));
            }
        }

        // Check if PDMP note title exists (^ORD(100.5,"B","PDMP NOTE") or similar).
        // The national PDMP note title is stored in ^ORD(100.5,"B","PDMP NOTE").
        boolean noteTitleExists = false;
        try {
            String nt = store.treeOrder("ORD", 1, "100.5", "B", "PDMP NOTE", "");
            noteTitleExists = nt != null && !nt.isEmpty();
        } catch (RuntimeException ignored) {
            // fall through
        }
        if (!noteTitleExists) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1", "The national PDMP note title needs to be created in order run a PDMP query."));
        }

        // If background retrieval is enabled, task the job.
        String bgRetrieval = safeXparGet(k, "ALL", "OR PDMP BACKGROUND RETRIEVAL", "1");
        if (isTruthy(bgRetrieval)) {
            // Tasking is not supported in pure Java; return a synthetic handle.
            String handle = duz + "-" + dfn;
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^" + handle));
        }

        // Foreground retrieval is not supported in pure Java; return a synthetic handle.
        String handle = duz + "-" + dfn;
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^" + handle));
    }

    private VistaRpc.RpcResponse viewedReport(VistaRpc.RpcRequest req) {
        String logIens = req.arg(0);
        String status = req.arg(1);
        if (logIens == null || logIens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ORLOGIENS is null.");
        }
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ORSTATUS is null.");
        }
        // UPDATELOG write mutation not supported; acknowledge.
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- ORPDMPNT ----

    private VistaRpc.RpcResponse makeNote(VistaRpc.RpcRequest req) {
        String input = req.arg(0);
        String vdt = req.arg(1);
        String vloc = req.arg(2);
        String vstr = req.arg(3);
        String dfn = req.arg(4);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^DFN is required.");
        }
        boolean hasVdt = vdt != null && !vdt.isEmpty();
        boolean hasVloc = vloc != null && !vloc.isEmpty();
        boolean hasVstr = vstr != null && !vstr.isEmpty();
        if (!hasVdt && !hasVloc && !hasVstr) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Visit info is required.");
        }
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Input text is required.");
        }
        // Note creation write mutation not supported; acknowledge with placeholder.
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^" + java.time.LocalDateTime.now());
    }

    // ---- helpers ----

    private static String safeXparGet(VistaKernelLib k, String entity, String param, String inst) {
        try {
            String v = k.xparGet(entity, param, inst);
            return v == null ? "" : v;
        } catch (RuntimeException ignored) {
            return "";
        }
    }

    private static boolean isTruthy(String v) {
        if (v == null) {
            return false;
        }
        String t = v.trim();
        if (t.isEmpty()) {
            return false;
        }
        if ("0".equals(t)) {
            return false;
        }
        if ("NO".equalsIgnoreCase(t) || "N".equalsIgnoreCase(t) || "FALSE".equalsIgnoreCase(t)) {
            return false;
        }
        return true;
    }

    private static boolean isAuthorized(VistaGlobalStore store, String duz) {
        if (duz == null || duz.isEmpty()) {
            return false;
        }
        try {
            String v = store.treeGet("XUSEC", "ORES", duz);
            if (v != null && !v.isEmpty()) {
                return true;
            }
            String v2 = store.treeGet("XUSEC", "ORELSE", duz);
            return v2 != null && !v2.isEmpty();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private static boolean hasEmail(VistaGlobalStore store, String duz) {
        if (duz == null || duz.isEmpty()) {
            return false;
        }
        try {
            // ^VA(200,DUZ,.15) piece 1 = domain email address
            String node = store.treeGet("VA", "200", duz, ".15");
            if (node == null || node.isEmpty()) {
                return false;
            }
            String email = VistaGlobalStore.pieceOf(node, "^", 1);
            return email != null && !email.trim().isEmpty();
        } catch (RuntimeException ignored) {
            return false;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String piecesRange(String s, String delim, int from, int to) {
        if (s == null) {
            return "";
        }
        String[] parts = s.split(java.util.regex.Pattern.quote(delim), -1);
        StringBuilder sb = new StringBuilder();
        for (int i = from; i <= to; i++) {
            if (i > from) {
                sb.append(delim);
            }
            if (i - 1 < parts.length) {
                sb.append(parts[i - 1]);
            }
        }
        return sb.toString();
    }

    private static String extractJsonField(String json, String field) {
        if (json == null || field == null) {
            return "";
        }
        String key = "\"" + field + "\"";
        int idx = json.indexOf(key);
        if (idx < 0) {
            return "";
        }
        int colon = json.indexOf(':', idx + key.length());
        if (colon < 0) {
            return "";
        }
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++;
        }
        if (i >= json.length()) {
            return "";
        }
        char c = json.charAt(i);
        if (c == '"') {
            int end = json.indexOf('"', i + 1);
            if (end < 0) {
                return "";
            }
            return json.substring(i + 1, end);
        }
        int end = i;
        while (end < json.length()) {
            char ch = json.charAt(end);
            if (ch == ',' || ch == '}' || ch == ']' || Character.isWhitespace(ch)) {
                break;
            }
            end++;
        }
        return json.substring(i, end);
    }

    private static String toJson(Map<String, String> map) {
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(e.getKey()).append("\":\"")
              .append(e.getValue() == null ? "" : e.getValue()).append('"');
        }
        sb.append('}');
        return sb.toString();
    }
}
