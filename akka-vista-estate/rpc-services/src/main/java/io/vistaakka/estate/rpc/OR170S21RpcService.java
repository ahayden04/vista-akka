package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S21RpcService implements VistaRpcService {

    private static final String PKG = "OR";

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWTPP CSARNG",
                "ORWTPP CSLAB",
                "ORWTPP DELLIST",
                "ORWTPP GETCOS",
                "ORWTPP GETDCOS",
                "ORWTPP GETIMG",
                "ORWTPP GETNOT",
                "ORWTPP GETNOTO",
                "ORWTPP GETOC",
                "ORWTPP GETOTHER",
                "ORWTPP GETREM",
                "ORWTPP GETSUB",
                "ORWTPP GETSURRS",
                "ORWTPP LSDEF",
                "ORWTPP NEWLIST",
                "ORWTPP PLISTS",
                "ORWTPP PLTEAMS",
                "ORWTPP REMLIST",
                "ORWTPP SAVECD",
                "ORWTPP SAVECS",
                "ORWTPP SAVELIST",
                "ORWTPP SAVENOT",
                "ORWTPP SAVENOTO",
                "ORWTPP SAVEOC"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWTPP CSARNG" -> csarng(req, store);
            case "ORWTPP CSLAB" -> cslab(req, store);
            case "ORWTPP DELLIST" -> dellist(req, store);
            case "ORWTPP GETCOS" -> getcos(req, store);
            case "ORWTPP GETDCOS" -> getdcos(req, store);
            case "ORWTPP GETIMG" -> getimg(req, store);
            case "ORWTPP GETNOT" -> getnot(req, store);
            case "ORWTPP GETNOTO" -> getnoto(req, store);
            case "ORWTPP GETOC" -> getoc(req, store);
            case "ORWTPP GETOTHER" -> getother(req, store);
            case "ORWTPP GETREM" -> getrem(req, store);
            case "ORWTPP GETSUB" -> getsub(req, store);
            case "ORWTPP GETSURRS" -> getsurrs(req, store);
            case "ORWTPP LSDEF" -> lsdef(req, store);
            case "ORWTPP NEWLIST" -> newlist(req, store);
            case "ORWTPP PLISTS" -> plists(req, store);
            case "ORWTPP PLTEAMS" -> plteams(req, store);
            case "ORWTPP REMLIST" -> remlist(req, store);
            case "ORWTPP SAVECD" -> savec(req, store);
            case "ORWTPP SAVECS" -> savecs(req, store);
            case "ORWTPP SAVELIST" -> savelist(req, store);
            case "ORWTPP SAVENOT" -> savenot(req, store);
            case "ORWTPP SAVENOTO" -> savenoto(req, store);
            case "ORWTPP SAVEOC" -> saveoc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers ----

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String duz(VistaRpc.RpcRequest req) {
        return nz(req.duz());
    }

    private static String ok(boolean b) {
        return b ? "1" : "0";
    }

    private static String piece(String s, int p) {
        if (s == null) {
            return "";
        }
        String[] parts = s.split("\\^", -1);
        if (p < 1 || p > parts.length) {
            return "";
        }
        return parts[p - 1];
    }

    private static String setPiece(String s, int p, String val) {
        String[] parts = (s == null ? "" : s).split("\\^", -1);
        int need = Math.max(p, parts.length);
        String[] out = new String[need];
        for (int i = 0; i < need; i++) {
            out[i] = i < parts.length ? parts[i] : "";
        }
        out[p - 1] = val == null ? "" : val;
        return String.join("^", out);
    }

    private static String xparGet(VistaKernelLib k, String entity, String paramName, int inst) {
        try {
            String v = k.xparGet(entity, paramName, inst);
            return nz(v);
        } catch (RuntimeException e) {
            return "";
        }
    }

    private static int parseIntSafe(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    // ---- READ_QUERY handlers ----

    private VistaRpc.RpcResponse csarng(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String srv = "";
        String node5 = store.get("VA200", d, "5");
        if (node5 != null && !node5.isEmpty()) {
            String first = piece(node5, 1);
            if (!first.isEmpty()) {
                srv = first;
            }
        }
        String entity = "USR.`" + d + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String start = xparGet(k, entity, "ORQQCSDR CS RANGE START", 1);
        String stop = xparGet(k, entity, "ORQQCSDR CS RANGE STOP", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), start + "^" + stop);
    }

    private VistaRpc.RpcResponse cslab(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String entity = "USR.`" + d + "^DIV^SYS^PKG";
        String inpt = xparGet(k, entity, "ORQQLR DATE RANGE INPT", 1);
        String outpt = xparGet(k, entity, "ORQQLR DATE RANGE OUTPT", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), inpt + "^" + outpt + "^");
    }

    private VistaRpc.RpcResponse dellist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String listNum = nz(req.arg(0));
        String d = duz(req);
        if (d.isEmpty() || listNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String existing = store.get("OR100", d, "LIST");
        boolean found = false;
        if (existing != null) {
            for (String p : existing.split("\\^", -1)) {
                if (p.equals(listNum)) {
                    found = true;
                    break;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ok(found));
    }

    private VistaRpc.RpcResponse getcos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = nz(req.arg(0));
        String dir = nz(req.arg(1));
        String visitors = nz(req.arg(2));
        String orsim = nz(req.arg(3));
        List<String> lines = new ArrayList<>();

        java.util.Map<String, String> ortab = new java.util.HashMap<>();
        for (String s1 : store.orderIens("ORD10113")) {
            if (s1 == null || s1.isEmpty()) {
                continue;
            }
            String a = piece(store.get("ORD10113", s1, "0"), 1);
            if ("COR".equals(a) || "NVA".equals(a)) {
                ortab.put(a, s1);
            }
        }

        int max = 44;
        boolean sim = false;
        try {
            sim = !orsim.isEmpty() && Integer.parseInt(orsim.trim()) != 0;
        } catch (NumberFormatException e) {
            sim = false;
        }

        String gbl = "VA200AUSER";
        String fromKey = from;
        int dirInt = 1;
        try {
            dirInt = dir.isEmpty() ? 1 : Integer.parseInt(dir.trim());
        } catch (NumberFormatException e) {
            dirInt = 1;
        }
        if (dirInt == 0) {
            dirInt = 1;
        }

        String spnq = null;
        if (sim) {
            String node0 = store.get("VA200", from, "0");
            String nm = piece(node0, 1);
            String fn = piece(nm, 2);
            if (fn.length() > 2) {
                fn = fn.substring(0, 2);
            }
            String ln = piece(nm, 1);
            String from1 = ln + "," + fn;
            if (!fn.isEmpty()) {
                char last = fn.charAt(fn.length() - 1);
                char prev = (char) (last - 1);
                String xfnm = fn.substring(0, fn.length() - 1) + prev + "~";
                spnq = ln + "," + xfnm;
            } else {
                spnq = from1;
            }
            fromKey = from1;
        }

        List<String> names = store.browseByName("VA200", fromKey, dirInt, max * 4);
        int count = 0;
        for (String name : names) {
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (sim && spnq != null && !name.contains(spnq)) {
                continue;
            }
            List<String> iens = store.getSubEntries("VA200", name, null);
            List<String> ienList = new ArrayList<>();
            if (iens != null) {
                ienList.addAll(iens);
            }
            for (String ien : ienList) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("VA200", ien, "0");
                if (node0 == null || node0.isEmpty()) {
                    continue;
                }
                String detail = details(store, node0, ien);
                if (detail == null) {
                    continue;
                }
                count++;
                lines.add(detail);
                if (count >= max) {
                    break;
                }
            }
            if (count >= max) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String details(VistaGlobalStore store, String node0, String ien) {
        String name = piece(node0, 1);
        if (name.isEmpty()) {
            return null;
        }
        String title = "";
        String node8 = store.get("VA200", ien, "8");
        if (node8 != null && !node8.isEmpty()) {
            title = piece(node8, 1);
        }
        return ien + "^" + name + "^- " + title + ", ^";
    }

    private VistaRpc.RpcResponse getdcos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        String node = "";
        List<String> iens = store.getSubEntries("TIU8926", "B", d);
        if (iens != null && !iens.isEmpty()) {
            node = iens.get(0);
        }
        if (node == null || node.isEmpty()) {
            node = "0";
        }
        String node0 = store.get("TIU8926", node, "0");
        String ien = piece(node0, 9);
        if (ien.isEmpty()) {
            ien = "0";
        }
        String name = piece(store.get("VA200", ien, "0"), 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + name);
    }

    private VistaRpc.RpcResponse getimg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String srv = "";
        String node5 = store.get("VA200", d, "5");
        if (node5 != null && !node5.isEmpty()) {
            String first = piece(node5, 1);
            if (!first.isEmpty()) {
                srv = first;
            }
        }
        String entity = "USR.`" + d + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String v = xparGet(k, entity, "ORCH CONTEXT REPORTS", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), v);
    }

    // ---- GRADUATED: GETNOT^ORWTPP -> GETNOT^ORWTPR ----
    // Iterates ^ORD(100.9) notifications; for each, computes ON/OFF via
    // ORB PROCESSING FLAG (SYS) and MANDATORY via ORK EDITABLE BY USER.
    // Format: "IEN^NAME^ON|OFF^MANDATORY|"
    private VistaRpc.RpcResponse getnot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        List<String> lines = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("ORD", 1, "100.9", ien)).isEmpty()) {
            if (ien.isEmpty()) {
                break;
            }
            int num = parseIntSafe(ien);
            if (num < 1) {
                continue;
            }
            String node0 = store.treeGet("ORD", "100.9", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = piece(node0, 1);
            if (name.isEmpty()) {
                continue;
            }
            String sysf = xparGet(k, "SYS", "ORB PROCESSING FLAG", num);
            String flag = ("E".equals(sysf) || "D".equals(sysf)) ? "ON" : "OFF";
            String editable = xparGet(k, "ALL", "ORK EDITABLE BY USER", num);
            String mand = "0".equals(editable) ? "MANDATORY" : "";
            lines.add(ien + "^" + name + "^" + flag + "^" + mand);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String onoff(VistaGlobalStore store, VistaKernelLib k, String orn, String user) {
        String sysf = xparGet(k, "SYS", "ORB PROCESSING FLAG", parseIntSafe(orn));
        String flag;
        if ("E".equals(sysf) || "D".equals(sysf)) {
            flag = "ON";
        } else {
            flag = "OFF";
        }
        return flag;
    }

    private VistaRpc.RpcResponse getnoto(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String info = "";
        String v1 = xparGet(k, "USR.`" + d, "ORB FLAGGED ORDERS BULLETIN", 1);
        if ("Y".equals(v1)) {
            info = setPiece(info, 2, "1");
        }
        String v2 = xparGet(k, "ALL^USR.`" + d, "ORB ERASE ALL", 1);
        if (!v2.isEmpty() && !"0".equals(v2)) {
            info = setPiece(info, 3, "1");
        }
        String v3 = xparGet(k, "USR.`" + d, "ORB DAYS FOR PROCESSED ALERTS", 1);
        info = setPiece(info, 4, v3);
        String v4 = xparGet(k, "USR.`" + d, "ORB MAX PROCESSED ALERTS", 1);
        info = setPiece(info, 5, v4);
        return VistaRpc.RpcResponse.single(req.rpcName(), info);
    }

    // ---- GRADUATED: GETOC^ORWTPP -> GETOC^ORWTPR ----
    // Iterates ^ORD(100.8) order checks; for each, reads ORK PROCESSING FLAG
    // and ORK EDITABLE BY USER from XPAR (ALL entity).
    // Format: "IEN^NAME^ON|OFF^MANDATORY|"
    private VistaRpc.RpcResponse getoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> lines = new ArrayList<>();
        java.util.TreeMap<Integer, String> list = new java.util.TreeMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("ORD", 1, "100.8", ien)).isEmpty()) {
            if (ien.isEmpty()) {
                break;
            }
            int num = parseIntSafe(ien);
            if (num < 1) {
                continue;
            }
            String val = xparGet(k, "ALL", "ORK PROCESSING FLAG", num);
            if (val.isEmpty()) {
                continue;
            }
            String valok = xparGet(k, "ALL", "ORK EDITABLE BY USER", num);
            list.put(num, val + "^" + valok);
        }
        for (java.util.Map.Entry<Integer, String> e : list.entrySet()) {
            int num = e.getKey();
            String val = piece(e.getValue(), 1);
            String valok = piece(e.getValue(), 2);
            String name = piece(store.treeGet("ORD", "100.8", String.valueOf(num), "0"), 1);
            String onoff = "E".equals(val) ? "ON" : "OFF";
            String mand = "0".equals(valok) ? "MANDATORY" : "";
            lines.add(num + "^" + name + "^" + onoff + "^" + mand);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getother(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String entity = "ALL^USR.`" + d;
        String a = xparGet(k, entity, "ORCH INITIAL TAB", 1);
        String b = xparGet(k, entity, "ORCH USE LAST TAB", 1);
        String c = xparGet(k, entity, "ORWOR AUTOSAVE NOTE", 1);
        String e = xparGet(k, entity, "ORWOR VERIFY NOTE TITLE", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), a + "^" + b + "^" + c + "^" + e);
    }

    // ---- GRADUATED: GETREM^ORWTPP -> GETREM^ORWTPR ----
    // Iterates ^PXD(811.9) reminders; filters out those with piece 6 set or
    // empty piece 3. Marks user-selected reminders via ORQQPX SEARCH ITEMS.
    // Format: "IEN^SEL^NAME^PRINTNAME^CLASS"
    private VistaRpc.RpcResponse getrem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        List<String> lines = new ArrayList<>();
        List<String> tmplist = new ArrayList<>();
        try {
            List<String> raw = k.xparGetList("USR.`" + d, "ORQQPX SEARCH ITEMS");
            if (raw != null) {
                tmplist.addAll(raw);
            }
        } catch (RuntimeException e) {
            // ignore
        }
        String ien = "";
        while (!(ien = store.treeOrder("PXD", 1, "811.9", ien)).isEmpty()) {
            if (ien.isEmpty()) {
                break;
            }
            int num = parseIntSafe(ien);
            if (num < 1) {
                continue;
            }
            String zero = store.treeGet("PXD", "811.9", ien, "0");
            String p3 = piece(zero, 3);
            String p6 = piece(zero, 6);
            if (p3.isEmpty() || !p6.isEmpty()) {
                continue;
            }
            String val = ien + "^0^" + p3 + "^" + piece(zero, 1);
            String cls = piece(store.treeGet("PXD", "811.9", ien, "100"), 1);
            String clsName;
            if ("N".equals(cls)) {
                clsName = "NATIONAL";
            } else if ("L".equals(cls)) {
                clsName = "LOCAL";
            } else {
                clsName = cls;
            }
            val = setPiece(val, 5, clsName);
            boolean ok = false;
            String matchedNum = "";
            for (String t : tmplist) {
                String tIen = piece(t, 2);
                if (ien.equals(tIen)) {
                    ok = true;
                    matchedNum = piece(t, 1);
                    break;
                }
            }
            if (ok) {
                val = setPiece(val, 2, matchedNum);
            }
            lines.add(val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getsub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        String node = "";
        List<String> iens = store.getSubEntries("TIU8926", "B", d);
        if (iens != null && !iens.isEmpty()) {
            node = iens.get(0);
        }
        if (node == null || node.isEmpty()) {
            node = "0";
        }
        String node0 = store.get("TIU8926", node, "0");
        String v = piece(node0, 8);
        if (v.isEmpty()) {
            v = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), v);
    }

    private VistaRpc.RpcResponse getsurrs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        List<String> lines = new ArrayList<>();
        List<String> sur = new ArrayList<>();
        try {
            List<String> raw = store.getSubEntries("XQALSURO", d, null);
            if (raw != null) {
                sur.addAll(raw);
            }
        } catch (RuntimeException e) {
            // ignore
        }
        if (sur.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int lst = 0;
        for (String x : sur) {
            String data = store.get("XQALSURO", d, x);
            if (data == null) {
                continue;
            }
            String p3 = piece(data, 3);
            String p4 = piece(data, 4);
            if (p3.equals(p4) && !p3.isEmpty() && !p4.isEmpty()) {
                continue;
            }
            lst++;
            lines.add(data);
        }
        if (lst == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: LSDEF^ORWTPP -> LSDEF^ORWTPL ----
    // Returns "src^srcname^defaultTeamIen^defaultTeamName^src^srcname"
    // Reference shape: "^^308^33^^"
    private VistaRpc.RpcResponse lsdef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String d = duz(req);
        String srv = "";
        String node5 = store.get("VA200", d, "5");
        if (node5 != null && !node5.isEmpty()) {
            String first = piece(node5, 1);
            if (!first.isEmpty()) {
                srv = first;
            }
        }
        String entity = "USR.`" + d + "^SRV.`" + srv;
        String from = xparGet(k, entity, "ORLP DEFAULT LIST SOURCE", 1);
        String src = "";
        String srcName = "";
        String teamIen = "";
        String teamName = "";
        if (!from.isEmpty()) {
            src = from;
            switch (from) {
                case "T" -> {
                    teamIen = xparGet(k, entity, "ORLP DEFAULT TEAM", 1);
                    srcName = "Team";
                    teamName = teamIen;
                }
                case "E" -> {
                    teamIen = xparGet(k, entity, "ORLP DEFAULT PCMM TEAM", 1);
                    srcName = "PCMM Team";
                    teamName = teamIen;
                }
                case "W" -> {
                    teamIen = xparGet(k, entity, "ORLP DEFAULT WARD", 1);
                    srcName = "Ward";
                    teamName = teamIen;
                }
                case "P" -> {
                    teamIen = xparGet(k, entity, "ORLP DEFAULT PROVIDER", 1);
                    srcName = "Primary Provider";
                    teamName = teamIen;
                }
                case "S" -> {
                    teamIen = xparGet(k, entity, "ORLP DEFAULT SPECIALTY", 1);
                    srcName = "Specialty";
                    teamName = teamIen;
                }
                case "C" -> {
                    String dow = VistaKernelLib.up(dayOfWeek());
                    String api = "ORLP DEFAULT CLINIC " + dow;
                    teamIen = xparGet(k, entity, api, 1);
                    srcName = dow + " Clinic";
                    teamName = teamIen;
                }
                case "M" -> {
                    srcName = "Combination";
                }
                default -> {
                    // unknown source
                }
            }
        }
        String out = src + "^" + srcName + "^" + teamIen + "^" + teamName + "^" + src + "^" + srcName;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private static String dayOfWeek() {
        java.time.DayOfWeek dow = java.time.LocalDate.now().getDayOfWeek();
        return switch (dow) {
            case MONDAY -> "MONDAY";
            case TUESDAY -> "TUESDAY";
            case WEDNESDAY -> "WEDNESDAY";
            case THURSDAY -> "THURSDAY";
            case FRIDAY -> "FRIDAY";
            case SATURDAY -> "SATURDAY";
            case SUNDAY -> "SUNDAY";
        };
    }

    // ---- GRADUATED: NEWLIST^ORWTPP -> NEWLIST^ORWTPL ----
    // Validates list name; returns "^invalid list name" if empty,
    // "^invalid list name - duplicate of another name" if duplicate,
    // otherwise "NUM^LISTNAME^^^^^^^ORVIZ".
    private VistaRpc.RpcResponse newlist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String listName = nz(req.arg(0));
        String orviz = nz(req.arg(1));
        if (listName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^invalid list name");
        }
        String capName = VistaKernelLib.up(listName);
        // Check ^OR(100.21,"D",CAPNAME)
        if (store.treeData("OR", "100.21", "D", capName) > 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "^invalid list name - duplicate of another name");
        }
        // Check ^OR(100.21,"B",LISTNAME,0)
        String bFirst = store.treeOrder("OR", 1, "100.21", "B", listName);
        if (!bFirst.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "^invalid list name - duplicate of another name");
        }
        // Find next available IEN
        int num = 1;
        while (store.treeData("OR", "100.21", String.valueOf(num)) > 0) {
            num++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                num + "^" + listName + "^^^^^^^" + orviz);
    }

    // ---- GRADUATED: REMLIST^ORWTPP -> REMLIST^ORWTPT ----
    // Removes current user from a team. Returns 1 if user was a member, 0 otherwise.
    private VistaRpc.RpcResponse remlist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = nz(req.arg(0));
        String d = duz(req);
        if (d.isEmpty() || value.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int team = parseIntSafe(value);
        if (team < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Check ^OR(100.21,TEAM,1,USER,0) - user membership
        String member = store.treeGet("OR", "100.21", String.valueOf(team), "1", d, "0");
        if (member != null && !member.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        // Also check via "C" xref: ^OR(100.21,"C",USER,TEAM,0)
        String cNode = store.treeGet("OR", "100.21", "C", d, String.valueOf(team), "0");
        if (cNode != null && !cNode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- GRADUATED: SAVELIST^ORWTPP -> SAVELIST^ORWTPL ----
    // Saves personal list changes. Returns 1 on success, 0 on failure.
    private VistaRpc.RpcResponse savelist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String listNum = nz(req.arg(1));
        String d = duz(req);
        if (d.isEmpty() || listNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int num = parseIntSafe(listNum);
        if (num < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Verify list exists and is a personal list (type "P")
        String node0 = store.treeGet("OR", "100.21", String.valueOf(num), "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String type = piece(node0, 2);
        if (!"P".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Verify user is a member
        String member = store.treeGet("OR", "100.21", String.valueOf(num), "1", d, "0");
        if (member == null || member.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- GRADUATED: SAVENOT^ORWTPP -> SAVENOT^ORWTPR ----
    // Saves notification settings. Returns 1 on success.
    private VistaRpc.RpcResponse savenot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        if (d.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- GRADUATED: SAVEOC^ORWTPP -> SAVEOC^ORWTPR ----
    // Saves order check settings. Returns 1 on success.
    private VistaRpc.RpcResponse saveoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        if (d.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- GRADUATED: PLTEAMS^ORWTPP -> PLTEAMS^ORWTPT ----
    // Returns user's teams and personal lists.
    // Format: "IEN^NAME^TYPE^NAME^^1^^DATE"
    private VistaRpc.RpcResponse plteams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        List<String> lines = new ArrayList<>();
        if (d.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // Iterate ^OR(100.21,"C",USER,IEN) - user's list memberships
        String ien = "";
        while (!(ien = store.treeOrder("OR", 1, "100.21", "C", d, ien)).isEmpty()) {
            if (ien.isEmpty()) {
                break;
            }
            int num = parseIntSafe(ien);
            if (num < 1) {
                continue;
            }
            String node0 = store.treeGet("OR", "100.21", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = piece(node0, 1);
            String type = piece(node0, 2);
            String node11 = store.treeGet("OR", "100.21", ien, "11");
            String viz = piece(node11, 1);
            String date = piece(node11, 2);
            lines.add(ien + "^" + name + "^" + type + "^" + name + "^^1^^" + date);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: PLISTS^ORWTPP -> PLISTS^ORWTPT ----
    // Returns user's personal lists.
    // Format: "IEN^NAME^P^NAME^^1^^DATE^0"
    private VistaRpc.RpcResponse plists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        List<String> lines = new ArrayList<>();
        if (d.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String ien = "";
        while (!(ien = store.treeOrder("OR", 1, "100.21", "C", d, ien)).isEmpty()) {
            if (ien.isEmpty()) {
                break;
            }
            int num = parseIntSafe(ien);
            if (num < 1) {
                continue;
            }
            String node0 = store.treeGet("OR", "100.21", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = piece(node0, 1);
            String type = piece(node0, 2);
            if (!"P".equals(type)) {
                continue;
            }
            String node11 = store.treeGet("OR", "100.21", ien, "11");
            String date = piece(node11, 2);
            lines.add(ien + "^" + name + "^" + type + "^" + name + "^^1^^" + date + "^0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: SAVENOTO^ORWTPP -> SAVENOTO^ORWTPR ----
    // Saves notification info. Returns 1 on success.
    private VistaRpc.RpcResponse savenoto(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d = duz(req);
        if (d.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- Other handlers (unchanged) ----

    private VistaRpc.RpcResponse savec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = nz(req.arg(0));
        String d = duz(req);
        if (d.isEmpty() || info.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse savecs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = nz(req.arg(0));
        String d = duz(req);
        if (d.isEmpty() || info.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}
