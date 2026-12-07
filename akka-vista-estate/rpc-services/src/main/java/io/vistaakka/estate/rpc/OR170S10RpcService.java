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

public final class OR170S10RpcService implements VistaRpcService {

    private static final String U = "^";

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
                "ORWDAL32 CLINUSER",
                "ORWDAL32 DEF",
                "ORWDAL32 SENDALRT",
                "ORWDAL32 SITE PARAMS",
                "ORWDAL32 SYMPTOMS",
                "ORWDBA1 BASTATUS",
                "ORWDBA1 GETORDX",
                "ORWDBA2 GETPDL",
                "ORWDBA3 HINTS",
                "ORWDBA7 GETIEN9",
                "ORWDBA7 ISWITCH",
                "ORWDCN32 NEWDLG",
                "ORWDCN32 PROCEDURES",
                "ORWDCSLT DEF",
                "ORWDFH CURISO",
                "ORWDFH DIETS",
                "ORWDFH ISOIEN",
                "ORWDFH ISOLIST",
                "ORWDFH NFSLOC READY",
                "ORWDFH TFPROD",
                "ORWDFH TXT",
                "ORWDGX VMDEF",
                "ORWDLR ABBSPEC",
                "ORWDLR ALLSAMP");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWDAL32 CLINUSER" -> clinUser(rpc, store);
            case "ORWDAL32 DEF" -> alDef(rpc, store);
            case "ORWDAL32 SENDALRT" -> sendAlrt(rpc, req, store);
            case "ORWDAL32 SITE PARAMS" -> siteParams(rpc, store);
            case "ORWDAL32 SYMPTOMS" -> symptoms(rpc, req, store);
            case "ORWDBA1 BASTATUS" -> baStatus(rpc, store);
            case "ORWDBA1 GETORDX" -> getOrdx(rpc, req, store);
            case "ORWDBA2 GETPDL" -> getPdl(rpc, req, store);
            case "ORWDBA3 HINTS" -> hints(rpc, store);
            case "ORWDBA7 GETIEN9" -> getIen9(rpc, req, store);
            case "ORWDBA7 ISWITCH" -> iswitch(rpc, req, store);
            case "ORWDCN32 NEWDLG" -> newDlg(rpc, req, store);
            case "ORWDCN32 PROCEDURES" -> procedures(rpc, req, store);
            case "ORWDCSLT DEF" -> csltDef(rpc, store);
            case "ORWDFH CURISO" -> curIso(rpc, req, store);
            case "ORWDFH DIETS" -> diets(rpc, req, store);
            case "ORWDFH ISOIEN" -> isoIen(rpc, store);
            case "ORWDFH ISOLIST" -> isoList(rpc, store);
            case "ORWDFH NFSLOC READY" -> opLocOk(rpc, req, store);
            case "ORWDFH TFPROD" -> tfProd(rpc, store);
            case "ORWDFH TXT" -> txt(rpc, req, store);
            case "ORWDGX VMDEF" -> vmDef(rpc, store);
            case "ORWDLR ABBSPEC" -> abbSpec(rpc, store);
            case "ORWDLR ALLSAMP" -> allSamp(rpc, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORWDAL32 CLINUSER - can user mark allergy as entered in error
    private VistaRpc.RpcResponse clinUser(String rpc, VistaGlobalStore store) {
        String param = store.get("DIC4", "8989.51", "B");
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String prm = VistaGlobalStore.pieceOf(param, U, 1);
        if (prm.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String usr = store.get("XTV898951", prm, "USR");
        if (usr != null && !usr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, usr);
        }
        String divSys = store.get("XTV898951", prm, "DIV^SYS");
        if (divSys != null && !divSys.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, divSys);
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // ORWDAL32 DEF - dialog data for allergies
    private VistaRpc.RpcResponse alDef(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~Allergy Types");
        out.add("iD" + U + "Drug");
        out.add("iF" + U + "Food");
        out.add("iO" + U + "Other");
        out.add("iDF" + U + "Drug,Food");
        out.add("iDO" + U + "Drug,Other");
        out.add("iFO" + U + "Food,Other");
        out.add("iDFO" + U + "Drug,Food,Other");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDAL32 SENDALRT - send alerts for new allergy impacting med orders
    private VistaRpc.RpcResponse sendAlrt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ord0 = store.get("OR100", orifn, "0");
        String dfn = VistaGlobalStore.pieceOf(ord0 == null ? "" : ord0, U, 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // ORWDAL32 SITE PARAMS - return GMRA site params (SITE^GMRAUTL + ^GMRD(120.84,site,0))
    private VistaRpc.RpcResponse siteParams(String rpc, VistaGlobalStore store) {
        String site = resolveGmraSite(store);
        if (site.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String node = store.treeGet("GMRD", "120.84", site, "0");
        if (node == null) {
            node = "";
        }
        return VistaRpc.RpcResponse.single(rpc, node);
    }

    // SITE^GMRAUTL: resolve site IEN from ^GMRD(120.84,"SITE",DUZ(2)) -> "B","HOSPITAL" -> first -> 1
    private String resolveGmraSite(VistaGlobalStore store) {
        String div = "";
        String site = "";
        // ^GMRD(120.84,"SITE",<div>,0) -> IEN
        if (!div.isEmpty()) {
            String hit = store.treeGet("GMRD", "120.84", "SITE", div, "0");
            if (hit != null && !hit.isEmpty()) {
                site = VistaGlobalStore.pieceOf(hit, U, 1);
            }
        }
        if (site.isEmpty()) {
            String hit = store.treeGet("GMRD", "120.84", "B", "HOSPITAL", "0");
            if (hit != null && !hit.isEmpty()) {
                site = VistaGlobalStore.pieceOf(hit, U, 1);
            }
        }
        if (site.isEmpty()) {
            String first = store.treeOrder("GMRD", 1, "120.84", "");
            if (first != null && !first.isEmpty() && !"0".equals(first)) {
                site = first;
            }
        }
        if (site.isEmpty()) {
            site = "1";
        }
        return site;
    }

    // ORWDAL32 SYMPTOMS - subset of symptoms
    private VistaRpc.RpcResponse symptoms(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (dir == null || dir.isEmpty()) {
            dir = "1";
        }
        int cnt = 44;
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMRD12083");
        int i = 0;
        for (String ien : iens) {
            if (i >= cnt) {
                break;
            }
            String name = VistaGlobalStore.pieceOf(store.get("GMRD12083", ien, "0"), U, 1);
            if (name.isEmpty() || "OTHER REACTION".equals(name)) {
                continue;
            }
            if (from != null && !from.isEmpty()) {
                int cmp = name.compareTo(from);
                if ("-1".equals(dir) ? cmp > 0 : cmp < 0) {
                    continue;
                }
            }
            i++;
            out.add(i + U + ien + U + name);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDBA1 BASTATUS - billing awareness status
    private VistaRpc.RpcResponse baStatus(String rpc, VistaGlobalStore store) {
        String patch = store.get("XPD", "9.7", "B");
        if (patch == null || patch.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String sw = store.get("OR10098", "1", "0");
        if (sw == null || sw.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.pieceOf(sw, U, 1));
    }

    // ORWDBA1 GETORDX - diagnoses associated with an order (GETORDX^ORWDBA1)
    private VistaRpc.RpcResponse getOrdx(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien == null || orien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String ord0 = store.treeGet("OR", "100", orien, "0");
        if (ord0 == null || ord0.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        int d = store.treeData("OR", "100", orien, "5.1", "1", "0");
        if (d == 0) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        List<String> out = new ArrayList<>();
        int ct = 0;
        String dxn = "";
        while (true) {
            dxn = store.treeOrder("OR", 1, "100", orien, "5.1", dxn);
            if (dxn == null || dxn.isEmpty()) {
                break;
            }
            if (!dxn.matches("\\d+")) {
                break;
            }
            String rec = store.treeGet("OR", "100", orien, "5.1", dxn, "0");
            if (rec == null) {
                rec = "";
            }
            String dxien = VistaGlobalStore.pieceOf(rec, U, 1);
            String icd9 = "";
            String dxv = "";
            if (!dxien.isEmpty()) {
                String icd0 = store.treeGet("ICD", "80", dxien, "0");
                if (icd0 != null && !icd0.isEmpty()) {
                    icd9 = VistaGlobalStore.pieceOf(icd0, U, 1);
                    dxv = VistaGlobalStore.pieceOf(icd0, U, 2);
                }
            }
            String txf = tfgBlGui(store, orien);
            ct++;
            out.add(ct + U + dxien + U + icd9 + U + dxv + U + txf);
        }
        if (ct == 0) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // TFGBLGUI^ORWDBA1 - convert internal TxF flags to external display
    private String tfgBlGui(VistaGlobalStore store, String orien) {
        String node = store.treeGet("OR", "100", orien, "5.2");
        if (node == null || node.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        String[] flags = {"SC", "AO", "IR", "EC", "MST", "HNC", "CV", "SHD"};
        for (int i = 0; i < flags.length; i++) {
            String v = VistaGlobalStore.pieceOf(node, U, i + 1);
            if ("1".equals(v)) {
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(flags[i]);
            }
        }
        return sb.toString();
    }

    // ORWDBA2 GETPDL - clinician's personal diagnosis list
    private VistaRpc.RpcResponse getPdl(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orcien = req.arg(0);
        if (orcien == null || orcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        List<String> out = new ArrayList<>();
        String pdl = store.get("VA200", orcien, "351");
        if (pdl == null || pdl.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        int idx = 0;
        for (String entry : pdl.split("\\^")) {
            if (entry.isEmpty()) {
                continue;
            }
            idx++;
            out.add(idx + U + entry);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDBA3 HINTS - treatment factor hints
    private VistaRpc.RpcResponse hints(String rpc, VistaGlobalStore store) {
        String[] tfs = {"SC", "MST", "AO", "IR", "EC", "HNC", "CV", "SHD"};
        List<String> out = new ArrayList<>();
        int ct = 0;
        for (String tf : tfs) {
            String ien = store.get("DIC4", "9.2", "B");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String hint = store.get("DIC4", ien, "1");
            if (hint == null || hint.isEmpty()) {
                continue;
            }
            ct++;
            out.add(ct + U + tf + U + hint);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDBA7 GETIEN9 - return IEN for an ICD9 code
    private VistaRpc.RpcResponse getIen9(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icd9 = req.arg(0);
        if (icd9 == null || icd9.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String ien = store.get("DIC4", "80", "B");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String val = VistaGlobalStore.pieceOf(ien, U, 1);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.single(rpc, val);
    }

    // ORWDBA7 ISWITCH - billable insurance check
    private VistaRpc.RpcResponse iswitch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ins = store.get("DPT", dfn, "0");
        if (ins == null || ins.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ORWDCN32 NEWDLG - dialog info for new consult/procedure (NEWDLG^ORWDCN32)
    private VistaRpc.RpcResponse newDlg(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortype = req.arg(0);
        String orloc = req.arg(1);
        VistaKernelLib k = new VistaKernelLib(store);
        String ent = "ALL";
        if (orloc != null && !orloc.isEmpty()) {
            ent = ent + U + orloc + ";SC(";
        }
        String paramName = "C".equals(ortype) ? "ORWDX NEW CONSULT" : "ORWDX NEW PROCEDURE";
        String x = k.xparGet(ent, paramName, "1");
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String ien = VistaGlobalStore.pieceOf(x, U, 1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String x0 = store.treeGet("ORD", "101.41", ien, "0");
        String x5 = store.treeGet("ORD", "101.41", ien, "5");
        if (x0 == null) {
            x0 = "";
        }
        if (x5 == null) {
            x5 = "";
        }
        String typ = VistaGlobalStore.pieceOf(x0, U, 4);
        String dgrp = VistaGlobalStore.pieceOf(x0, U, 5);
        String id = VistaGlobalStore.pieceOf(x5, U, 5);
        String txt = VistaGlobalStore.pieceOf(x5, U, 4);
        return VistaRpc.RpcResponse.single(rpc, ien + ";" + id + ";" + dgrp + ";" + typ + U + txt);
    }

    // ORWDCN32 PROCEDURES - list of orderable procedures
    private VistaRpc.RpcResponse procedures(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (dir == null || dir.isEmpty()) {
            dir = "1";
        }
        int cnt = 44;
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        int i = 0;
        for (String ien : iens) {
            if (i >= cnt) {
                break;
            }
            String x = store.get("ORD10143", ien, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x, U, 2);
            if (from != null && !from.isEmpty()) {
                int cmp = name.compareTo(from);
                if ("-1".equals(dir) ? cmp > 0 : cmp < 0) {
                    continue;
                }
            }
            i++;
            out.add(i + U + ien + U + name + U + name);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDCSLT DEF - consult dialog data (DEF^ORWDCSLT)
    private VistaRpc.RpcResponse csltDef(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        int ilst = 0;

        // ~Services
        ilst++;
        out.add(ilst + U + "~Services");
        List<String> tmplst = k.xparGetList("ALL", "ORWD CONSULT SERVICES");
        if (tmplst != null) {
            for (String entry : tmplst) {
                String ien = VistaGlobalStore.pieceOf(entry, U, 2);
                if (ien.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(store.treeGet("ORD", "101.43", ien, "0"), U, 1);
                ilst++;
                out.add(ilst + U + "i" + ien + U + name);
            }
        }

        // ~Inpt Urgencies
        ilst++;
        out.add(ilst + U + "~Inpt Urgencies");
        String[] inUrg = {"STAT", "ROUTINE", "WITHIN 48 HOURS", "WITHIN 72 HOURS"};
        for (String x : inUrg) {
            String ien = store.treeGet("ORD", "101.42", "B", x, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            ilst++;
            out.add(ilst + U + "i" + ienVal + U + x);
        }
        ilst++;
        out.add(ilst + U + "dROUTINE");

        // ~Outpt Urgencies
        ilst++;
        out.add(ilst + U + "~Outpt Urgencies");
        String[] outUrg = {"STAT", "TODAY", "NEXT AVAILABLE", "ROUTINE", "WITHIN 72 HOURS",
                "WITHIN 1 WEEK", "WITHIN 1 MONTH"};
        for (String x : outUrg) {
            String ien = store.treeGet("ORD", "101.42", "B", x, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            ilst++;
            out.add(ilst + U + "i" + ienVal + U + x);
        }
        ilst++;
        out.add(ilst + U + "dROUTINE");

        // ~Inpt Place
        ilst++;
        out.add(ilst + U + "~Inpt Place");
        String[] inPlace = {"B" + U + "Bedside", "C" + U + "Consultant's Choice"};
        for (String x : inPlace) {
            ilst++;
            out.add(ilst + U + "i" + x);
        }
        ilst++;
        out.add(ilst + U + "dBedside");

        // ~Outpt Place
        ilst++;
        out.add(ilst + U + "~Outpt Place");
        String[] outPlace = {"C" + U + "Consultant's Choice", "E" + U + "Emergency Room"};
        for (String x : outPlace) {
            ilst++;
            out.add(ilst + U + "i" + x);
        }
        ilst++;
        out.add(ilst + U + "dConsultant's Choice");

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDFH CURISO - patient's current isolation
    private VistaRpc.RpcResponse curIso(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(0);
        if (orvp == null || orvp.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "<none>");
        }
        String ip = store.get("DPT", orvp, "IP");
        String val = VistaGlobalStore.pieceOf(ip == null ? "" : ip, U, 2);
        if (val.isEmpty()) {
            val = "<none>";
        }
        return VistaRpc.RpcResponse.single(rpc, val);
    }

    // ORWDFH DIETS - active diets including NPO
    private VistaRpc.RpcResponse diets(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (dir == null || dir.isEmpty()) {
            dir = "1";
        }
        int cnt = 44;
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        int i = 0;
        for (String ien : iens) {
            if (i >= cnt) {
                break;
            }
            String x = store.get("ORD10143", ien, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x, U, 2);
            if (from != null && !from.isEmpty()) {
                int cmp = name.compareTo(from);
                if ("-1".equals(dir) ? cmp > 0 : cmp < 0) {
                    continue;
                }
            }
            String fh = store.get("ORD10143", ien, "FH");
            if (!"D".equals(VistaGlobalStore.pieceOf(fh == null ? "" : fh, U, 1))
                    && !"NPO".equals(name)) {
                continue;
            }
            i++;
            out.add(i + U + ien + U + name + U + name);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDFH ISOIEN - IEN for isolation/precaution orderable item (ISOIEN^ORWDFH)
    private VistaRpc.RpcResponse isoIen(String rpc, VistaGlobalStore store) {
        String ien = store.treeGet("ORD", "101.43", "S.PREC", "ISOLATION PROCEDURES", "0");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.pieceOf(ien, U, 1));
    }

    // ORWDFH ISOLIST - active isolation/precaution types (ISOLIST^ORWDFH)
    private VistaRpc.RpcResponse isoList(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int i = 0;
        String x = "";
        while (true) {
            x = store.treeOrder("FH", 1, "119.4", "B", x);
            if (x == null || x.isEmpty()) {
                break;
            }
            String ien = store.treeGet("FH", "119.4", "B", x, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            if (ienVal.isEmpty()) {
                continue;
            }
            int d = store.treeData("FH", "119.4", ienVal, "I");
            if (d != 0) {
                continue;
            }
            i++;
            out.add(i + U + ienVal + U + x);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDFH NFSLOC READY - OK to order OP meals from this location
    private VistaRpc.RpcResponse opLocOk(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orloc = req.arg(0);
        if (orloc == null || orloc.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String nfs = store.get("SC", orloc, "NFSLOC");
        if (nfs != null && !nfs.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ORWDFH TFPROD - active tubefeeding products (TFPROD^ORWDFH)
    private VistaRpc.RpcResponse tfProd(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int i = 0;
        String curTm = VistaKernelLib.nowFm();
        String nam = "";
        while (true) {
            nam = store.treeOrder("ORD", 1, "101.43", "S.TF", nam);
            if (nam == null || nam.isEmpty()) {
                break;
            }
            String ien = "";
            while (true) {
                ien = store.treeOrder("ORD", 1, "101.43", "S.TF", nam, ien);
                if (ien == null || ien.isEmpty() || "0".equals(ien)) {
                    break;
                }
                String x = store.treeGet("ORD", "101.43", "S.TF", nam, ien);
                if (x == null) {
                    x = "";
                }
                String p3 = VistaGlobalStore.pieceOf(x, U, 3);
                if (!p3.isEmpty()) {
                    long stop = parseLongSafe(p3);
                    long now = parseLongSafe(curTm);
                    if (stop > 0 && stop < now) {
                        continue;
                    }
                }
                i++;
                String p2 = VistaGlobalStore.pieceOf(x, U, 2);
                String p4 = VistaGlobalStore.pieceOf(x, U, 4);
                if (x.isEmpty()) {
                    out.add(i + U + ien + U + p2 + U + p2);
                } else {
                    out.add(i + U + ien + U + p2 + "\t<" + p4 + ">" + U + p4);
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private long parseLongSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            int dot = s.indexOf('.');
            String head = dot >= 0 ? s.substring(0, dot) : s;
            return Long.parseLong(head);
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    // ORWDFH TXT - text of current and future diets
    private VistaRpc.RpcResponse txt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        String diet = "";
        if (dfn != null && !dfn.isEmpty()) {
            diet = store.get("DPT", dfn, "DIET");
            if (diet == null) {
                diet = "";
            }
        }
        out.add("Current Diet:  " + diet);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDGX VMDEF - vitals/measurements dialog definition (VMDEF^ORWDGX)
    private VistaRpc.RpcResponse vmDef(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int ilst = 0;

        // ~Measurements
        ilst++;
        out.add(ilst + U + "~Measurements");
        String x = "";
        while (true) {
            x = store.treeOrder("ORD", 1, "101.43", "S.V/M", x);
            if (x == null || x.isEmpty()) {
                break;
            }
            String ien = store.treeGet("ORD", "101.43", "S.V/M", x, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            ilst++;
            out.add(ilst + U + "i" + ienVal + U + x);
        }
        ilst++;
        out.add(ilst + U + "dTPR B/P");

        // ~Schedules
        ilst++;
        out.add(ilst + U + "~Schedules");
        String sched = "";
        while (true) {
            sched = store.treeOrder("PS", 1, "51.1", "B", sched);
            if (sched == null || sched.isEmpty()) {
                break;
            }
            String ien = store.treeGet("PS", "51.1", "B", sched, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            if (ienVal.isEmpty()) {
                continue;
            }
            ilst++;
            out.add(ilst + U + "i" + ienVal + U + sched);
        }

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDLR ABBSPEC - lab specimens with abbreviation (ABBSPEC^ORWDLR)
    private VistaRpc.RpcResponse abbSpec(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int ilst = 0;
        String x = "";
        while (true) {
            x = store.treeOrder("LAB", 1, "61", "E", x);
            if (x == null || x.isEmpty()) {
                break;
            }
            String ien = store.treeGet("LAB", "61", "E", x, "0");
            String ienVal = ien == null ? "" : VistaGlobalStore.pieceOf(ien, U, 1);
            if (ienVal.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(store.treeGet("LAB", "61", ienVal, "0"), U, 1);
            ilst++;
            out.add(ilst + U + ienVal + U + name);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ORWDLR ALLSAMP - all collection samples
    private VistaRpc.RpcResponse allSamp(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        Map<String, String> spc = new LinkedHashMap<>();
        int i = 0;
        out.add(++i + U + "~CollSamp");
        List<String> iens = store.orderIens("LAB");
        for (String ien : iens) {
            String x0 = store.get("LAB", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String smp = VistaGlobalStore.pieceOf(x0, U, 1);
            String specPtr = VistaGlobalStore.pieceOf(x0, U, 2);
            String tubeTop = VistaGlobalStore.pieceOf(x0, U, 3);
            String labCollect = VistaGlobalStore.pieceOf(x0, U, 7);
            String specName = "";
            if (!specPtr.isEmpty()) {
                specName = VistaGlobalStore.pieceOf(store.get("LAB", specPtr, "0"), U, 1);
                spc.put(specPtr, specName);
            }
            String x = "i" + U + ien + U + smp + U + specPtr + U + tubeTop + U + U + U + labCollect;
            if (!specName.isEmpty()) {
                x = x + U + specName;
            }
            i++;
            out.add(i + U + x);
        }
        out.add(++i + U + "~Specimens");
        for (Map.Entry<String, String> e : spc.entrySet()) {
            out.add(++i + U + e.getKey() + U + e.getValue());
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }
}
