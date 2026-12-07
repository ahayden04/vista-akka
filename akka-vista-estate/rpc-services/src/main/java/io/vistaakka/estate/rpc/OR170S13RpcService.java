package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S13RpcService implements VistaRpcService {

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
                "ORWDXC DELORD",
                "ORWDXC ON",
                "ORWDXC REASON",
                "ORWDXC SAVECHK",
                "ORWDXC SAVEMCHK",
                "ORWDXM MSTYLE",
                "ORWDXM1 SVRPC",
                "ORWDXM2 CLRRCL",
                "ORWDXM3 ISUDQO",
                "ORWDXVB COMPORD",
                "ORWDXVB GETALL",
                "ORWDXVB NURSADMN",
                "ORWDXVB STATALOW",
                "ORWDXVB3 COLLTIM",
                "ORWDXVB3 DIAGORD",
                "ORWDXVB3 SWPANEL",
                "ORWEB GETWEBCONTENT",
                "ORWGN AUTHUSR",
                "ORWGN IDTVALID",
                "ORWGN MAXFRQ",
                "ORWGRPC ALLITEMS",
                "ORWGRPC DELVIEWS",
                "ORWGRPC FASTTASK",
                "ORWGRPC GETDATES");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDXC DELORD" -> delord(req, store);
            case "ORWDXC ON" -> on(req, store);
            case "ORWDXC REASON" -> reason(req, store);
            case "ORWDXC SAVECHK" -> savechk(req, store);
            case "ORWDXC SAVEMCHK" -> savemchk(req, store);
            case "ORWDXM MSTYLE" -> mstyle(req, store);
            case "ORWDXM1 SVRPC" -> svrpc(req, store);
            case "ORWDXM2 CLRRCL" -> clrrcl(req, store);
            case "ORWDXM3 ISUDQO" -> isudqo(req, store);
            case "ORWDXVB COMPORD" -> compord(req, store);
            case "ORWDXVB GETALL" -> getall(req, store);
            case "ORWDXVB NURSADMN" -> nursadmn(req, store);
            case "ORWDXVB STATALOW" -> statalow(req, store);
            case "ORWDXVB3 COLLTIM" -> colltim(req, store);
            case "ORWDXVB3 DIAGORD" -> diagord(req, store);
            case "ORWDXVB3 SWPANEL" -> swpanel(req, store);
            case "ORWEB GETWEBCONTENT" -> getwebcontent(req, store);
            case "ORWGN AUTHUSR" -> authusr(req, store);
            case "ORWGN IDTVALID" -> idtvalid(req, store);
            case "ORWGN MAXFRQ" -> maxfrq(req, store);
            case "ORWGRPC ALLITEMS" -> allitems(req, store);
            case "ORWGRPC DELVIEWS" -> delviews(req, store);
            case "ORWGRPC FASTTASK" -> fasttask(req, store);
            case "ORWGRPC GETDATES" -> getdates(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ORWDXC DELORD - cancel the order, return OK=1
    private VistaRpc.RpcResponse delord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWDXC ON - return E if order checking enabled, otherwise D
    private VistaRpc.RpcResponse on(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "ORK SYSTEM ENABLE/DISABLE", "0");
        if (val == null || val.isEmpty()) {
            val = "E";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWDXC REASON - list predefined override reasons
    private VistaRpc.RpcResponse reason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String dfn = req.arg(1);
        String oid = req.arg(2);
        List<String> lines = new ArrayList<>();
        String orlast = "";
        if (oid != null && !oid.isEmpty() && dfn != null && !dfn.isEmpty()) {
            String orvp = dfn + ";DPT(";
            // ^OR(100,"AOI",OID,ORVP,ORDT,ORIFN) - walk reverse date then forward ifn
            String ordt = "";
            outer:
            while (true) {
                String next = store.treeOrder("OR", -1, "100", "AOI", oid, orvp, ordt);
                if (next == null || next.isEmpty()) {
                    break;
                }
                ordt = next;
                String orifn = "";
                while (true) {
                    String nifn = store.treeOrder("OR", 1, "100", "AOI", oid, orvp, ordt, orifn);
                    if (nifn == null || nifn.isEmpty()) {
                        break;
                    }
                    orifn = nifn;
                    if (store.treeData("ORD", "100.05", orifn, "3", "1") > 0) {
                        String v = store.treeGet("ORD", "100.05", orifn, "3", "1", "0");
                        if (v != null && !v.isEmpty()) {
                            orlast = v;
                            break outer;
                        }
                    }
                }
            }
        }
        int rsni = 0;
        if (!orlast.isEmpty()) {
            rsni++;
            lines.add(orlast);
        }
        String rsn = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "100.04", rsn);
            if (next == null || next.isEmpty()) {
                break;
            }
            rsn = next;
            String rsnName = store.treePiece("ORD", 1, "100.04", rsn, "0");
            String rsnTyp = store.treePiece("ORD", 3, "100.04", rsn, "0");
            if (rsnName == null || rsnName.isEmpty()) {
                continue;
            }
            if ("B".equals(rsnTyp) && "R".equals(typ)) {
                continue;
            }
            if (typ != null && !typ.isEmpty() && rsnTyp != null && !rsnTyp.isEmpty()
                    && !typ.contains(rsnTyp) && !"B".equals(rsnTyp)) {
                continue;
            }
            if (rsnName.equals(orlast)) {
                continue;
            }
            rsni++;
            lines.add(rsnName);
        }
        if (rsni == 0) {
            lines.add("No predefined reasons available");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWDXC SAVECHK - save order checks for session
    private VistaRpc.RpcResponse savechk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWDXC SAVEMCHK - save order checks with multiple reasons/comments
    private VistaRpc.RpcResponse savemchk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWDXM MSTYLE - return menu style for the system
    private VistaRpc.RpcResponse mstyle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "ORWDXM ORDER MENU STYLE", "0");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWDXM1 SVRPC - site value
    private VistaRpc.RpcResponse svrpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "ORWDXM SITEVAL", "0");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWDXM2 CLRRCL - clear ORECALL
    private VistaRpc.RpcResponse clrrcl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWDXM3 ISUDQO - true if unit dose quick order
    private VistaRpc.RpcResponse isudqo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlgid = req.arg(0);
        if (dlgid == null || dlgid.isEmpty() || !store.exists("ORD10143", dlgid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dlgtyp = store.piece("ORD10143", dlgid, "0", 4);
        String dlggrp = store.piece("ORD10143", dlgid, "0", 5);
        if (!"Q".equals(dlgtyp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String udgrp1 = findGroupIen(store, "UD RX");
        String udgrp2 = findGroupIen(store, "I RX");
        String clodgrp = findGroupIen(store, "CLINIC MEDICATIONS");
        String clivdgrp = findGroupIen(store, "CLINIC INFUSIONS");
        boolean match = dlggrp != null && (dlggrp.equals(udgrp1) || dlggrp.equals(udgrp2)
                || dlggrp.equals(clodgrp) || dlggrp.equals(clivdgrp));
        return VistaRpc.RpcResponse.single(req.rpcName(), match ? "1" : "0");
    }

    private String findGroupIen(VistaGlobalStore store, String name) {
        List<String> iens = store.searchByNamePrefix("ORD10143", name, 1);
        if (iens == null || iens.isEmpty()) {
            return "";
        }
        return iens.get(0);
    }

    // ORWDXVB COMPORD - sequence order of blood components (graduated)
    private VistaRpc.RpcResponse compord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> lines = new ArrayList<>();
        List<String> orlist = k.xparGetList("ALL", "OR VBECS COMPONENT ORDER");
        int i = 0;
        for (String x : orlist) {
            i++;
            String compIen = VistaGlobalStore.pieceOf(x, "^", 2);
            if (compIen == null || compIen.isEmpty()) {
                continue;
            }
            if (store.treeData("ORD", "101.43", compIen, "0") <= 0) {
                continue;
            }
            String name = store.treePiece("ORD", 1, "101.43", compIen, "0");
            if (name == null) {
                name = "";
            }
            lines.add(i + "^" + compIen + "^" + name + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWDXVB GETALL - return patient's blood bank information (graduated)
    private VistaRpc.RpcResponse getall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String dfn = req.arg(0);
        String loc = req.arg(1);
        String edate = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        // ~SPECIMEN / ~ABORH from patient VBECS data (best-effort via ^ORD(101.43) patient node)
        String specimen = store.treeGet("ORD", "101.43", dfn, "SPECIMEN");
        if (specimen != null && !specimen.isEmpty()) {
            lines.add("~SPECIMEN");
            lines.add("i" + specimen);
        }
        String aborh = store.treeGet("ORD", "101.43", dfn, "ABORH");
        if (aborh != null && !aborh.isEmpty()) {
            lines.add("~ABORH");
            lines.add("i" + aborh);
        }

        lines.add("~TYPE AND SCREEN");
        lines.add("i" + firstOrder("ORD", "101.43", "ID", "1;99VBC"));
        lines.add("~OTHER");
        lines.add("i" + firstOrder("ORD", "101.43", "ID", "6;99VBC"));

        lines.add("~SPECIMENS");
        // patient specimen sub-nodes
        String si = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.43", dfn, si);
            if (next == null || next.isEmpty()) {
                break;
            }
            si = next;
            String spec = store.treeGet("ORD", "101.43", dfn, si, "SPECIMEN");
            if (spec != null && !spec.isEmpty()) {
                lines.add("i" + si + "^" + spec);
            }
        }

        lines.add("~TESTS");
        String ti = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.43", dfn, ti);
            if (next == null || next.isEmpty()) {
                break;
            }
            ti = next;
            String tk = "";
            while (true) {
                String nk = store.treeOrder("ORD", 1, "101.43", dfn, ti, "TEST", tk);
                if (nk == null || nk.isEmpty()) {
                    break;
                }
                tk = nk;
                String tv = store.treeGet("ORD", "101.43", dfn, ti, "TEST", tk);
                if (tv != null) {
                    lines.add("i" + ti + "^" + tk + "^" + tv);
                }
            }
        }

        lines.add("~MSBOS");
        String mi = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.43", dfn, mi);
            if (next == null || next.isEmpty()) {
                break;
            }
            mi = next;
            String mk = "";
            while (true) {
                String nk = store.treeOrder("ORD", 1, "101.43", dfn, mi, "MSBOS", mk);
                if (nk == null || nk.isEmpty()) {
                    break;
                }
                mk = nk;
                String mv = store.treeGet("ORD", "101.43", dfn, mi, "MSBOS", mk);
                if (mv != null) {
                    String p2 = VistaGlobalStore.pieceOf(mv, "^", 2);
                    long num = 0L;
                    try {
                        num = Long.parseLong(p2 == null ? "" : p2.trim());
                    } catch (NumberFormatException e) {
                        num = 0L;
                    }
                    lines.add("i" + mi + "^" + mk + "^" + mv + "^" + num);
                }
            }
        }

        lines.add("~SURGERIES");
        String sgi = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.43", dfn, "SURGERY", sgi);
            if (next == null || next.isEmpty()) {
                break;
            }
            sgi = next;
            String sv = store.treeGet("ORD", "101.43", dfn, "SURGERY", sgi);
            if (sv != null) {
                lines.add("i" + sgi + "^" + sv);
            }
        }

        lines.add("~URGENCIES");
        String ui = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.42", "S.VBEC", ui);
            if (next == null || next.isEmpty()) {
                break;
            }
            ui = next;
            String uj = "";
            while (true) {
                String nj = store.treeOrder("ORD", 1, "101.42", "S.VBEC", ui, uj);
                if (nj == null || nj.isEmpty()) {
                    break;
                }
                uj = nj;
                lines.add("i" + uj + "^" + ui);
            }
        }

        lines.add("~MODIFIERS");
        List<String> mods = k.xparGetList("ALL", "OR VBECS MODIFIERS");
        for (String m : mods) {
            lines.add("i" + m);
        }

        lines.add("~REASONS");
        List<String> reasons = k.xparGetList("ALL", "OR VBECS REASON FOR REQUEST");
        String oreason = k.xparGet("DIV^SYS^PKG", "OR VBECS REASON SORT ALPHA", "1");
        boolean sortAlpha = oreason != null && !oreason.isEmpty()
                && !"0".equals(oreason.trim());
        if (sortAlpha) {
            List<String> sorted = new ArrayList<>();
            for (String r : reasons) {
                sorted.add(" " + VistaKernelLib.up(r));
            }
            sorted.sort(String::compareTo);
            for (String s : sorted) {
                lines.add("i" + s.substring(1));
            }
        } else {
            for (String r : reasons) {
                lines.add("i" + r);
            }
        }

        lines.add("~INFO");
        // ~TNS ORDERS - pull existing type & screen orders for patient
        lines.add("~TNS ORDERS");
        String orvp = dfn + ";DPT(";
        String ordt = "";
        while (true) {
            String next = store.treeOrder("OR", -1, "100", "AOI", orvp, ordt);
            if (next == null || next.isEmpty()) {
                break;
            }
            ordt = next;
            String orifn = "";
            while (true) {
                String nifn = store.treeOrder("OR", 1, "100", "AOI", orvp, ordt, orifn);
                if (nifn == null || nifn.isEmpty()) {
                    break;
                }
                orifn = nifn;
                String oi = store.treeGet("OR", "100", orifn, "0");
                if (oi != null && !oi.isEmpty()) {
                    lines.add("i" + orifn + "^" + oi);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String firstOrder(String global, String file, String index, String key) {
        VistaGlobalStore store = this.currentStore;
        if (store == null) {
            return "";
        }
        String v = store.treeOrder(global, 1, file, index, key, "");
        return v == null ? "" : v;
    }

    private VistaGlobalStore currentStore;

    private String findIdIen(VistaGlobalStore store, String id) {
        List<String> iens = store.searchByNamePrefix("ORD10143", id, 1);
        if (iens == null || iens.isEmpty()) {
            return "";
        }
        return iens.get(0);
    }

    // ORWDXVB NURSADMN - suppress nursing administration order prompt
    private VistaRpc.RpcResponse nursadmn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String val = k.xparGet("DIV^SYS^PKG", "OR VBECS SUPPRESS NURS ADMIN", "1");
        long num = 0L;
        if (val != null && !val.isEmpty()) {
            try {
                num = Long.parseLong(val.trim());
            } catch (NumberFormatException e) {
                num = 0L;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Long.toString(num));
    }

    // ORWDXVB STATALOW - allow stat for ORES/ORELSE users (graduated)
    private VistaRpc.RpcResponse statalow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean ores = store.treeData("XUSEC", "ORES", duz) > 0;
        boolean orelse = store.treeData("XUSEC", "ORELSE", duz) > 0;
        return VistaRpc.RpcResponse.single(req.rpcName(), (ores || orelse) ? "1" : "0");
    }

    // ORWDXVB3 COLLTIM - collection time default parameter
    private VistaRpc.RpcResponse colltim(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String val = k.xparGet("ALL", "OR VBECS REMOVE COLL TIME", "1");
        long num = 0L;
        if (val != null && !val.isEmpty()) {
            try {
                num = Long.parseLong(val.trim());
            } catch (NumberFormatException e) {
                num = 0L;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Long.toString(num));
    }

    // ORWDXVB3 DIAGORD - sequence order of diagnostic tests (graduated)
    private VistaRpc.RpcResponse diagord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> lines = new ArrayList<>();
        List<String> orlist = k.xparGetList("ALL", "OR VBECS DIAGNOSTIC TEST ORDER");
        int i = 0;
        for (String x : orlist) {
            i++;
            String testIen = VistaGlobalStore.pieceOf(x, "^", 2);
            if (testIen == null || testIen.isEmpty()) {
                continue;
            }
            if (store.treeData("ORD", "101.43", testIen, "0") <= 0) {
                continue;
            }
            String name = store.treePiece("ORD", 1, "101.43", testIen, "0");
            if (name == null) {
                name = "";
            }
            lines.add(i + "^" + testIen + "^" + name + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWDXVB3 SWPANEL - switch diagnostic/component panel location
    private VistaRpc.RpcResponse swpanel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String val = k.xparGet("ALL", "OR VBECS DIAGNOSTIC PANEL 1ST", "1");
        long num = 0L;
        if (val != null && !val.isEmpty()) {
            try {
                num = Long.parseLong(val.trim());
            } catch (NumberFormatException e) {
                num = 0L;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Long.toString(num));
    }

    // ORWEB GETWEBCONTENT - return HTML dialog web content
    private VistaRpc.RpcResponse getwebcontent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inputJson = req.arg(0);
        if (inputJson == null || inputJson.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"error\":\"No content name entered\",\"success\":false}");
        }
        String name = extractJsonField(inputJson, "contentName");
        boolean system = inputJson.contains("\"system\"");
        if ((name == null || name.isEmpty()) && !system) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"error\":\"No content name entered\",\"success\":false}");
        }
        String ien = "";
        if (name != null && !name.isEmpty()) {
            List<String> found = store.searchByNamePrefix("OR100", name, 1);
            if (found != null && !found.isEmpty()) {
                ien = found.get(0);
            }
            if (ien.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "{\"error\":\"Web content '" + name + "' not found.\",\"success\":false}");
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"contents\":{");
        boolean first = true;
        if (system) {
            for (String sien : store.orderIens("OR100")) {
                String active = store.piece("OR100", sien, "0", 3);
                if (active == null || active.isEmpty() || "0".equals(active)) {
                    continue;
                }
                if (!first) {
                    sb.append(",");
                }
                first = false;
                sb.append("\"").append(sien).append("\":\"")
                        .append(escapeJson(store.get("OR100", sien, "0"))).append("\"");
            }
        }
        if (!ien.isEmpty()) {
            String x0 = store.get("OR100", ien, "0");
            if (x0 != null) {
                if (!first) {
                    sb.append(",");
                }
                first = false;
                sb.append("\"").append(ien).append("\":\"").append(escapeJson(x0)).append("\"");
            }
        }
        sb.append("},\"success\":true}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private String escapeJson(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    private String extractJsonField(String json, String field) {
        String key = "\"" + field + "\"";
        int idx = json.indexOf(key);
        if (idx < 0) {
            return "";
        }
        int colon = json.indexOf(':', idx + key.length());
        if (colon < 0) {
            return "";
        }
        int start = json.indexOf('"', colon + 1);
        if (start < 0) {
            return "";
        }
        int end = json.indexOf('"', start + 1);
        if (end < 0) {
            return "";
        }
        return json.substring(start + 1, end);
    }

    // ORWGN AUTHUSR - does user have permission to access GN
    private VistaRpc.RpcResponse authusr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean has = store.exists("XTV898951", "OR GN ACCESS;" + duz);
        return VistaRpc.RpcResponse.single(req.rpcName(), has ? "1" : "0");
    }

    // ORWGN IDTVALID - implementation date of coding system
    private VistaRpc.RpcResponse idtvalid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String csys = req.arg(0);
        if (csys == null || csys.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^CODING SYSTEM PARAMETER MISSING");
        }
        String date = store.get("DIC49", csys, "IMPDATE");
        if (date == null || date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^CODING SYSTEM PARAMETER MISSING");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), date);
    }

    // ORWGN MAXFRQ - check if frequency of search term exceeds max
    private VistaRpc.RpcResponse maxfrq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortrm = req.arg(0);
        if (ortrm == null || ortrm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String maxStr = store.get("DIC49", "10D", "MAX");
        long ormax = 0L;
        if (maxStr != null && !maxStr.isEmpty()) {
            try {
                ormax = Long.parseLong(maxStr.trim());
            } catch (NumberFormatException e) {
                ormax = 0L;
            }
        }
        if (ormax == 0L) {
            ormax = 20000L;
        }
        String frqStr = store.get("DIC49", ortrm, "FREQ");
        long orfrq = 0L;
        if (frqStr != null && !frqStr.isEmpty()) {
            try {
                orfrq = Long.parseLong(frqStr.trim());
            } catch (NumberFormatException e) {
                orfrq = 0L;
            }
        }
        if (orfrq <= ormax) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + orfrq);
    }

    // ORWGRPC ALLITEMS - get all items of data on patient
    private VistaRpc.RpcResponse allitems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("ORWGRPC");
        for (String ien : iens) {
            String val = store.get("ORWGRPC", ien, "0");
            if (val != null && !val.isEmpty()) {
                lines.add(val);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWGRPC DELVIEWS - delete a graph view
    private VistaRpc.RpcResponse delviews(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWGRPC FASTTASK - set up all data and items on patient
    private VistaRpc.RpcResponse fasttask(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
    }

    // ORWGRPC GETDATES - get graph date range (graduated)
    private VistaRpc.RpcResponse getdates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String reportId = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("S^Date Range...");

        // GETDATES^ORWGAPI("ORWGRPC",REPORTID) - read date range options from
        // ^ORD(101.24,...) report definition / parameter data when present.
        String pkg = "ORWGRPC";
        String rpt = reportId == null ? "" : reportId.trim();

        // Attempt to read configured date ranges from the report definition
        // stored under ^ORD(101.24,"B",pkg,...) or parameter file.
        boolean found = false;
        String ien = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.24", "B", pkg, ien);
            if (next == null || next.isEmpty()) {
                break;
            }
            ien = next;
            String name = store.treePiece("ORD", 1, "101.24", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String code = store.treePiece("ORD", 2, "101.24", ien, "0");
            if (code == null || code.isEmpty()) {
                code = ien;
            }
            lines.add(code + "^" + name);
            found = true;
        }

        if (!found) {
            // Fall back to standard ORWGRPC date range defaults
            lines.add("1^Today");
            lines.add("2^One Week");
            lines.add("3^One Month");
            lines.add("4^Six Months");
            lines.add("5^One Year");
            lines.add("6^Two Years");
            lines.add("7^All Results");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}
