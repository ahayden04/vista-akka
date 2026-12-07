package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S36RpcService implements VistaRpcService {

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
                "ORRHCQ DETAIL",
                "ORRHCQ QRYITR",
                "ORRHCQ SORTBY",
                "ORRHCR OWNED",
                "ORRHCR TAGDEF",
                "ORTO DGROUP",
                "ORVIMM GETHIST",
                "ORVIMM GETITEMS",
                "ORVIMM MAKENOTE",
                "ORVIMM VIMMREM",
                "ORWCOM ORDEROBJ",
                "ORWCS REPORT TEXT",
                "ORWD DEF",
                "ORWD FORMID",
                "ORWD GET4EDIT",
                "ORWD KEY",
                "ORWD OI",
                "ORWD SAVEACT",
                "ORWD2 DEVINFO",
                "ORWDCN32 DEF",
                "ORWDCN32 ORDRMSG",
                "ORWDFH ADDLATE",
                "ORWDFH ATTR",
                "ORWDFH FINDTYP");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORRHCQ DETAIL" -> detail(req, store);
            case "ORRHCQ QRYITR" -> qryitr(req, store);
            case "ORRHCQ SORTBY" -> sortby(req, store);
            case "ORRHCR OWNED" -> owned(req, store);
            case "ORRHCR TAGDEF" -> tagdef(req, store);
            case "ORTO DGROUP" -> dgroup(req, store);
            case "ORVIMM GETHIST" -> gethist(req, store);
            case "ORVIMM GETITEMS" -> getitems(req, store);
            case "ORVIMM MAKENOTE" -> makenote(req, store);
            case "ORVIMM VIMMREM" -> vimmrem(req, store);
            case "ORWCOM ORDEROBJ" -> orderobj(req, store);
            case "ORWCS REPORT TEXT" -> reportText(req, store);
            case "ORWD DEF" -> wdDef(req, store);
            case "ORWD FORMID" -> formid(req, store);
            case "ORWD GET4EDIT" -> get4edit(req, store);
            case "ORWD KEY" -> key(req, store);
            case "ORWD OI" -> oi(req, store);
            case "ORWD SAVEACT" -> saveact(req, store);
            case "ORWD2 DEVINFO" -> devinfo(req, store);
            case "ORWDCN32 DEF" -> cnDef(req, store);
            case "ORWDCN32 ORDRMSG" -> ordrmsg(req, store);
            case "ORWDFH ADDLATE" -> addlate(req, store);
            case "ORWDFH ATTR" -> attr(req, store);
            case "ORWDFH FINDTYP" -> findtyp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORRHCQ DETAIL", List.of());
        }
        if (id.indexOf(':') >= 0) {
            id = VistaGlobalStore.pieceOf(id, ":", 2);
        }
        String ien = numericPrefix(id);
        if (ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.array("ORRHCQ DETAIL", List.of());
        }
        String zero = store.get("OR100", ien, "0");
        String vp = VistaGlobalStore.pieceOf(zero, "^", 2);
        List<String> lines = new ArrayList<>();
        lines.add("~0");
        lines.add("tOrder: " + ien);
        if (vp != null && !vp.isEmpty()) {
            lines.add("tPatient: " + vp);
        }
        return VistaRpc.RpcResponse.array("ORRHCQ DETAIL", lines);
    }

    private VistaRpc.RpcResponse qryitr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String itr = req.arg(0);
        if (itr == null || itr.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORRHCQ QRYITR", "0^0^");
        }
        String searched = VistaGlobalStore.pieceOf(itr, ";", 2);
        String found = "0";
        String next = "";
        if (searched != null && !searched.isEmpty()) {
            found = String.valueOf(store.orderIens("DPT").size());
            next = searched + ";1";
        }
        return VistaRpc.RpcResponse.single("ORRHCQ QRYITR", "1^" + found + "^" + next);
    }

    private VistaRpc.RpcResponse sortby(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fnm = req.arg(0);
        String fwd = req.arg(1);
        if (fnm == null || fnm.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORRHCQ SORTBY", "0");
        }
        boolean forward = !"0".equals(fwd);
        List<String> iens = store.orderIens("OR100");
        Map<String, String> keyed = new LinkedHashMap<>();
        for (String ien : iens) {
            String key = store.get("OR100", ien, fnm);
            if (key == null || key.isEmpty()) {
                key = "~~~~~~~~~~~~~~~~";
            }
            if (key.length() > 64) {
                key = key.substring(0, 64);
            }
            key = key.toUpperCase();
            if (key.isEmpty()) {
                key = " ";
            }
            keyed.put(key + "|" + ien, ien);
        }
        List<String> sorted = new ArrayList<>(keyed.values());
        if (!forward) {
            java.util.Collections.reverse(sorted);
        }
        return VistaRpc.RpcResponse.array("ORRHCQ SORTBY", sorted);
    }

    private VistaRpc.RpcResponse owned(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpt = req.arg(0);
        String duz = req.duz();
        if (rpt == null || rpt.isEmpty() || duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORRHCR OWNED", "0");
        }
        String zero = store.get("ORD10143", rpt, "0");
        if (zero == null) {
            zero = store.get("OR100", rpt, "0");
        }
        String owner = VistaGlobalStore.pieceOf(zero, "^", 5);
        return VistaRpc.RpcResponse.single("ORRHCR OWNED", duz.equals(owner) ? "1" : "0");
    }

    private VistaRpc.RpcResponse tagdef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tag = req.arg(0);
        if (tag == null || tag.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORRHCR TAGDEF", List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("Name=" + tag);
        lines.add("DisplayText=" + tag);
        return VistaRpc.RpcResponse.array("ORRHCR TAGDEF", lines);
    }

    private VistaRpc.RpcResponse dgroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orx = req.arg(0);
        if (orx == null || orx.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORTO DGROUP", "");
        }
        String zero = store.get("ORD10098", orx, "0");
        return VistaRpc.RpcResponse.single("ORTO DGROUP", VistaGlobalStore.pieceOf(zero, "^", 1));
    }

    private VistaRpc.RpcResponse gethist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String defien = req.arg(0);
        String type = req.arg(2);
        if (defien == null || defien.isEmpty() || type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORVIMM GETHIST", List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("0");
        return VistaRpc.RpcResponse.array("ORVIMM GETHIST", lines);
    }

    private VistaRpc.RpcResponse getitems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String defien = req.arg(0);
        String type = req.arg(1);
        if (defien == null || defien.isEmpty() || type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORVIMM GETITEMS", List.of());
        }
        return VistaRpc.RpcResponse.array("ORVIMM GETITEMS", List.of());
    }

    private VistaRpc.RpcResponse makenote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(5);
        String user = req.arg(6);
        if (pat == null || pat.isEmpty() || user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORVIMM MAKENOTE", "0");
        }
        String title = store.get("TIU8925", "1", "0");
        if (title == null || title.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORVIMM MAKENOTE", "0");
        }
        return VistaRpc.RpcResponse.single("ORVIMM MAKENOTE", "0");
    }

    private VistaRpc.RpcResponse vimmrem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        if (pat == null || pat.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORVIMM VIMMREM", List.of());
        }
        return VistaRpc.RpcResponse.array("ORVIMM VIMMREM", List.of());
    }

    private VistaRpc.RpcResponse orderobj(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String grp = req.arg(0);
        if (grp == null || grp.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWCOM ORDEROBJ", "");
        }
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String zero = store.get("ORD10143", ien, "0");
            if (zero != null && zero.contains(grp)) {
                return VistaRpc.RpcResponse.single("ORWCOM ORDEROBJ", ien + "^" + zero);
            }
        }
        return VistaRpc.RpcResponse.single("ORWCOM ORDEROBJ", "");
    }

    private VistaRpc.RpcResponse reportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orid = req.arg(1);
        if (dfn == null || dfn.isEmpty() || orid == null || orid.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWCS REPORT TEXT", List.of());
        }
        String ien = numericPrefix(orid);
        if (ien.isEmpty() || !store.exists("GMR1208", ien)) {
            return VistaRpc.RpcResponse.array("ORWCS REPORT TEXT", List.of());
        }
        List<String> lines = new ArrayList<>();
        String zero = store.get("GMR1208", ien, "0");
        if (zero != null && !zero.isEmpty()) {
            lines.add(zero);
        }
        return VistaRpc.RpcResponse.array("ORWCS REPORT TEXT", lines);
    }

    private VistaRpc.RpcResponse wdDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(0);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWD DEF", List.of("0^0"));
        }
        List<String> iens = store.searchByNamePrefix("ORD10143", dlg, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWD DEF", List.of("0^0"));
        }
        String ien = iens.get(0);
        String zero = store.get("ORD10143", ien, "0");
        String fmt = VistaGlobalStore.pieceOf(zero, "^", 5);
        List<String> lines = new ArrayList<>();
        lines.add(fmt + "^" + ien);
        return VistaRpc.RpcResponse.array("ORWD DEF", lines);
    }

    private VistaRpc.RpcResponse formid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWD FORMID", "0");
        }
        String ien = numericPrefix(orifn);
        if (ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.single("ORWD FORMID", "0");
        }
        String zero = store.get("OR100", ien, "0");
        String x = VistaGlobalStore.pieceOf(zero, "^", 5);
        if (!x.contains("ORD(101.41,")) {
            return VistaRpc.RpcResponse.single("ORWD FORMID", "0");
        }
        String dlgIen = numericPrefix(VistaGlobalStore.pieceOf(x, ";", 1));
        if (dlgIen.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWD FORMID", "0");
        }
        String dlg5 = store.get("ORD10143", dlgIen, "5");
        return VistaRpc.RpcResponse.single("ORWD FORMID", VistaGlobalStore.pieceOf(dlg5, "^", 5));
    }

    private VistaRpc.RpcResponse get4edit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWD GET4EDIT", List.of("0"));
        }
        String ien = numericPrefix(orifn);
        if (ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.array("ORWD GET4EDIT", List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        String zero = store.get("OR100", ien, "0");
        String dlg = VistaGlobalStore.pieceOf(zero, "^", 5);
        lines.add("~1^1^" + dlg);
        lines.add("d" + zero);
        return VistaRpc.RpcResponse.array("ORWD GET4EDIT", lines);
    }

    private VistaRpc.RpcResponse key(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String keyname = req.arg(0);
        String userid = req.arg(1);
        if (keyname == null || keyname.isEmpty() || userid == null || userid.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWD KEY", "0");
        }
        String node = store.get("XTV898951", userid, keyname);
        return VistaRpc.RpcResponse.single("ORWD KEY", node != null ? "1" : "0");
    }

    private VistaRpc.RpcResponse oi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xref = req.arg(0);
        String dir = req.arg(1);
        String from = req.arg(2);
        if (xref == null || xref.isEmpty()) {
            xref = "B";
        }
        boolean reverse = "1".equals(dir);
        List<String> iens = store.orderIens("ORD10143");
        List<String> names = new ArrayList<>();
        for (String ien : iens) {
            String zero = store.get("ORD10143", ien, "0");
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (name != null && !name.isEmpty()) {
                names.add(name + "|" + ien);
            }
        }
        names.sort(String::compareTo);
        if (reverse) {
            java.util.Collections.reverse(names);
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String entry : names) {
            if (from != null && !from.isEmpty()) {
                String name = entry.substring(0, entry.indexOf('|'));
                if (reverse ? name.compareTo(from) >= 0 : name.compareTo(from) <= 0) {
                    continue;
                }
            }
            if (cnt >= 44) {
                break;
            }
            String ien = entry.substring(entry.indexOf('|') + 1);
            out.add(ien + "^" + entry.substring(0, entry.indexOf('|')));
            cnt++;
        }
        return VistaRpc.RpcResponse.array("ORWD OI", out);
    }

    private VistaRpc.RpcResponse saveact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String action = req.arg(1);
        if (orifn == null || orifn.isEmpty() || action == null || action.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWD SAVEACT", List.of("~0"));
        }
        String ien = numericPrefix(orifn);
        if (ien.isEmpty() || !store.exists("OR100", ien)) {
            return VistaRpc.RpcResponse.array("ORWD SAVEACT", List.of("~0"));
        }
        List<String> lines = new ArrayList<>();
        if ("DC".equals(action)) {
            lines.add("~0");
            lines.add("tDELETED - order " + ien);
        } else {
            lines.add("~1");
            lines.add("tSaved action " + action + " for order " + ien);
        }
        return VistaRpc.RpcResponse.array("ORWD SAVEACT", lines);
    }

    private VistaRpc.RpcResponse devinfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String natr = req.arg(1);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWD2 DEVINFO", List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^0^0^0^0^0^0^0");
        if (natr != null && !natr.isEmpty()) {
            lines.add("^0^0^0^0^0");
        }
        return VistaRpc.RpcResponse.array("ORWD2 DEVINFO", lines);
    }

    private VistaRpc.RpcResponse cnDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String why = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("~ShortList");
        if ("C".equals(why)) {
            lines.add("~Inpt Cslt Urgencies");
        }
        if ("P".equals(why)) {
            lines.add("~Inpt Proc Urgencies");
        }
        lines.add("~Outpt Urgencies");
        lines.add("~Inpt Place");
        lines.add("~Outpt Place");
        lines.add("~Clin Ind Date");
        return VistaRpc.RpcResponse.array("ORWDCN32 DEF", lines);
    }

    private VistaRpc.RpcResponse ordrmsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orditm = req.arg(0);
        if (orditm == null || orditm.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDCN32 ORDRMSG", List.of());
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("ORD10143", orditm, "8");
        if (node != null && !node.isEmpty()) {
            lines.add(node);
        }
        return VistaRpc.RpcResponse.array("ORWDCN32 ORDRMSG", lines);
    }

    private VistaRpc.RpcResponse addlate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(0);
        String meal = req.arg(4);
        if (orvp == null || orvp.isEmpty() || meal == null || meal.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDFH ADDLATE", List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("~0");
        lines.add("tLate tray order for meal " + meal);
        return VistaRpc.RpcResponse.array("ORWDFH ADDLATE", lines);
    }

    private VistaRpc.RpcResponse attr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDFH ATTR", "0^");
        }
        String zero = store.get("ORD10143", oi, "0");
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        String fh = store.get("ORD10143", oi, "FH");
        return VistaRpc.RpcResponse.single("ORWDFH ATTR", oi + "^" + name + "^" + (fh == null ? "" : fh));
    }

    private VistaRpc.RpcResponse findtyp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dgrp = req.arg(0);
        if (dgrp == null || dgrp.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDFH FINDTYP", "");
        }
        String zero = store.get("ORD10098", dgrp, "0");
        String val = VistaGlobalStore.pieceOf(zero, "^", 3);
        if ("D AO".equals(val)) {
            val = "A";
        }
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDFH FINDTYP", "");
        }
        return VistaRpc.RpcResponse.single("ORWDFH FINDTYP", val.substring(0, 1));
    }

    private static String numericPrefix(String s) {
        if (s == null) {
            return "";
        }
        int i = 0;
        while (i < s.length() && Character.isDigit(s.charAt(i))) {
            i++;
        }
        return s.substring(0, i);
    }
}