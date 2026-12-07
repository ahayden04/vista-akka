package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S23RpcService implements VistaRpcService {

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
                "ORWU TOOLMENU",
                "ORWU USERINFO",
                "ORWU VALDT",
                "ORWU1 NAMECVT",
                "ORWU1 NEWLOC",
                "ORWU16 HOSPLOC",
                "ORWU16 NEWPERS",
                "ORWU16 USERINFO",
                "ORWU16 VALDT",
                "ORWU2 COSIGNER",
                "ORWUL FVIDX",
                "ORWUL FVSUB",
                "ORWUL QVIDX",
                "ORWUL QVSUB",
                "ORWUX SYMTAB",
                "ORACCES2 DLGOIINFO",
                "ORALWORD ALLWORD",
                "ORAM INR",
                "ORAM SIGCHECK",
                "ORAM1 FLOWTT",
                "ORAM2 ALLGOAL",
                "ORAM2 PTAPPT",
                "ORAM2 TEAMCHK",
                "ORB FOLLOW-UP ARRAY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWU TOOLMENU" -> toolMenu(req, store);
            case "ORWU USERINFO" -> userInfo(req, store);
            case "ORWU VALDT" -> valDt(req);
            case "ORWU1 NAMECVT" -> nameCvt(req, store);
            case "ORWU1 NEWLOC" -> newLoc(req, store);
            case "ORWU16 HOSPLOC" -> hospLoc(req, store);
            case "ORWU16 NEWPERS" -> newPers(req, store);
            case "ORWU16 USERINFO" -> userInfo16(req, store);
            case "ORWU16 VALDT" -> valDt(req);
            case "ORWU2 COSIGNER" -> cosigner(req, store);
            case "ORWUL FVIDX" -> fvIdx(req, store);
            case "ORWUL FVSUB" -> fvSub(req, store);
            case "ORWUL QVIDX" -> qvIdx(req, store);
            case "ORWUL QVSUB" -> qvSub(req, store);
            case "ORWUX SYMTAB" -> symTab(req);
            case "ORACCES2 DLGOIINFO" -> dlgOiInfo(req, store);
            case "ORALWORD ALLWORD" -> allWord(req, store);
            case "ORAM INR" -> inr(req, store);
            case "ORAM SIGCHECK" -> sigCheck(req, store);
            case "ORAM1 FLOWTT" -> flowTt(req, store);
            case "ORAM2 ALLGOAL" -> allGoal(req, store);
            case "ORAM2 PTAPPT" -> ptAppt(req, store);
            case "ORAM2 TEAMCHK" -> teamChk(req, store);
            case "ORB FOLLOW-UP ARRAY" -> followUp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse toolMenu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        List<String> pkgs = k.xparGetList("PKG", "ORWT TOOLS MENU");
        if (pkgs != null) {
            out.addAll(pkgs);
        }
        String duz = req.duz();
        String svc = store.piece("VA200", duz, "5", 1);
        String entity = "ALL";
        if (svc != null && !svc.isEmpty()) {
            entity = "ALL^SRV.`" + svc;
        }
        List<String> more = k.xparGetList(entity, "ORWT TOOLS MENU");
        if (more != null) {
            out.addAll(more);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String name = store.piece("VA200", duz, "0", 1);
        String[] rec = new String[29];
        for (int i = 0; i < rec.length; i++) {
            rec[i] = "";
        }
        rec[0] = duz == null ? "" : duz;
        rec[1] = name == null ? "" : name;
        boolean ores = hasKey(store, "ORES", duz);
        boolean orelse = hasKey(store, "ORELSE", duz);
        boolean oremas = hasKey(store, "OREMAS", duz);
        boolean provider = hasKey(store, "PROVIDER", duz);
        rec[2] = ores ? "3" : orelse ? "2" : oremas ? "1" : "0";
        rec[3] = (ores && provider) ? "1" : "0";
        rec[4] = provider ? "1" : "0";
        rec[5] = ordRole(store, duz);
        rec[6] = nz(k.xparGet("USR^SYS^PKG", "ORWOR DISABLE ORDERING", 1));
        String timeout = nz(k.xparGet("USR^SYS", "ORWOR TIMEOUT CHART", 1));
        rec[7] = timeout;
        rec[8] = nz(k.xparGet("USR^SYS^PKG", "ORWOR TIMEOUT COUNTDOWN", 1));
        String x = nz(k.xparGet("USR^SYS^PKG", "ORWOR ENABLE VERIFY", 1));
        if ("1".equals(x)) {
            rec[9] = "1";
        } else if ("2".equals(x)) {
            rec[9] = "0";
        } else {
            rec[9] = "0".equals(rec[6]) ? "1" : "0";
        }
        rec[10] = nz(k.xparGet("USR^SYS^PKG", "ORWOR BROADCAST MESSAGES", 1));
        rec[11] = nz(k.xparGet("USR^SYS^PKG", "ORWOR AUTO CLOSE PT MSG", 1));
        rec[12] = nz(k.xparGet("SYS", "XU DEFAULT DOMAIN", 1));
        String svc = store.piece("VA200", duz, "5", 1);
        rec[13] = svc == null ? "0" : svc;
        rec[14] = nz(k.xparGet("USR^SYS^PKG", "ORWOR AUTOSAVE NOTE", 1));
        rec[15] = nz(k.xparGet("USR^DIV^SYS^PKG", "ORCH INITIAL TAB", 1));
        rec[16] = nz(k.xparGet("USR^DIV^SYS^PKG", "ORCH USE LAST TAB", 1));
        rec[17] = nz(k.xparGet("USR^DIV^SYS^PKG", "ORWOR DISABLE WEB ACCESS", 1));
        rec[18] = nz(k.xparGet("SYS^PKG", "ORWOR DISABLE HOLD ORDERS", 1));
        String rpl = store.get("VA200", duz, "101");
        rec[19] = rpl == null ? "" : VistaGlobalStore.pieceOf(rpl, "^", 1);
        rec[20] = rpl == null ? "" : VistaGlobalStore.pieceOf(rpl, "^", 2);
        int cortabs = 0;
        int rpttab = 0;
        String today = VistaKernelLib.dtFm();
        List<String> ordSubs = store.getSubEntries("VA200", duz, "ORD");
        if (ordSubs != null) {
            for (String sub : ordSubs) {
                String tabRec = store.get("VA200", duz, "ORD," + sub + ",0");
                if (tabRec == null || tabRec.isEmpty()) {
                    continue;
                }
                String eff = VistaGlobalStore.pieceOf(tabRec, "^", 2);
                String exp = VistaGlobalStore.pieceOf(tabRec, "^", 3);
                String tabIen = VistaGlobalStore.pieceOf(tabRec, "^", 1);
                if (tabIen == null || tabIen.isEmpty()) {
                    continue;
                }
                String tabName = store.piece("ORD10113", tabIen, "0", 1);
                if (tabName == null || tabName.isEmpty()) {
                    continue;
                }
                tabName = VistaKernelLib.up(tabName);
                boolean dateOk = true;
                if (eff == null || eff.isEmpty() || eff.compareTo(today) > 0) {
                    dateOk = false;
                }
                if (dateOk) {
                    if (exp != null && !exp.isEmpty()) {
                        if (exp.compareTo(today) < 0 || exp.equals(today)) {
                            dateOk = false;
                        }
                    }
                }
                if ("COR".equals(tabName) && dateOk) {
                    cortabs = 1;
                }
                if ("RPT".equals(tabName) && dateOk) {
                    rpttab = 1;
                }
            }
        }
        rec[21] = String.valueOf(cortabs);
        rec[22] = String.valueOf(rpttab);
        String site = store.piece("DIC4", "1", "0", 3);
        rec[23] = site == null ? "" : site;
        rec[24] = nz(k.xparGet("USR^TEA", "PXRM GEC STATUS CHECK", 1));
        rec[25] = "0";
        rec[26] = nz(k.xparGet("ALL", "OR ONE STEP CLINIC ADMIN OFF", 1));
        rec[27] = "0";
        rec[28] = nz(k.xparGet("USR^SYS", "PXRM DIALOG EVAL DEFINITION", 1));
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < rec.length; i++) {
            if (i > 0) {
                sb.append('^');
            }
            sb.append(rec[i]);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private static boolean hasKey(VistaGlobalStore store, String key, String duz) {
        if (duz == null || duz.isEmpty()) {
            return false;
        }
        return store.exists("XUSEC", key + "," + duz) || store.exists("XUSEC", key + "," + duz + ",0");
    }

    private static String ordRole(VistaGlobalStore store, String duz) {
        if (hasKey(store, "ORES", duz)) {
            return "3";
        }
        if (hasKey(store, "ORELSE", duz)) {
            return "2";
        }
        if (hasKey(store, "OREMAS", duz)) {
            return "1";
        }
        return "0";
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // ---- GRADUATED: ORWU VALDT / ORWU16 VALDT (VALDT^ORWU / VALDT^ORWU16) ----
    private VistaRpc.RpcResponse valDt(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String fm = VistaGlobalStore.formatFmDate(x);
        return VistaRpc.RpcResponse.single(req.rpcName(), fm == null ? "-1" : fm);
    }

    private VistaRpc.RpcResponse nameCvt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String nm = k.diqGet1(200, ien, "20.2", null);
        if (nm == null || nm.isEmpty()) {
            nm = store.piece("VA200", ien, "0", 1);
        }
        if (nm == null) {
            nm = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), mixedCase(nm));
    }

    private static String mixedCase(String nm) {
        if (nm == null || nm.isEmpty()) {
            return "";
        }
        String[] parts = nm.split(",", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < parts.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            String p = parts[i];
            if (p.isEmpty()) {
                continue;
            }
            sb.append(Character.toUpperCase(p.charAt(0)));
            if (p.length() > 1) {
                sb.append(p.substring(1).toLowerCase());
            }
        }
        return sb.toString();
    }

    // ---- GRADUATED: ORWU1 NEWLOC (NEWLOC^ORWU1) ----
    private VistaRpc.RpcResponse newLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int direction = "1".equals(dir) ? -1 : 1;
        if (from == null) {
            from = "";
        }
        List<String> out = new ArrayList<>();
        int cnt = 44;
        String cur = from;
        int i = 0;
        while (i < cnt) {
            cur = store.treeOrder("SC", direction, "B", cur);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            String ien = store.treeOrder("SC", direction, "B", cur, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String type = store.treePiece("SC", 3, ien, "0");
            if (type == null || !(type.contains("C") || type.contains("Z"))) {
                continue;
            }
            if (!actLoc(store, ien)) {
                continue;
            }
            i++;
            out.add(ien + "^" + cur);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: ORWU16 HOSPLOC (HOSPLOC^ORWU16) ----
    private VistaRpc.RpcResponse hospLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dir = req.arg(0);
        String from = req.arg(1);
        int direction = "1".equals(dir) ? -1 : 1;
        if (from == null) {
            from = "";
        }
        List<String> out = new ArrayList<>();
        int cnt = 44;
        String cur = from;
        int i = 0;
        while (i < cnt) {
            cur = store.treeOrder("SC", direction, "B", cur);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            String ien = store.treeOrder("SC", direction, "B", cur, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (!actLoc(store, ien)) {
                continue;
            }
            i++;
            out.add(ien + "^" + cur);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: ORWU16 NEWPERS (NEWPERS^ORWU16) ----
    private VistaRpc.RpcResponse newPers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dir = req.arg(0);
        String from = req.arg(1);
        String key = req.arg(2);
        int direction = "1".equals(dir) ? -1 : 1;
        if (from == null) {
            from = "";
        }
        if (key == null) {
            key = "";
        }
        List<String> out = new ArrayList<>();
        int cnt = 44;
        String cur = from;
        int i = 0;
        while (i < cnt) {
            cur = store.treeOrder("VA", direction, "200", "B", cur);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            String ien = store.treeOrder("VA", direction, "200", "B", cur, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (!key.isEmpty() && !hasKey(store, key, ien)) {
                continue;
            }
            i++;
            out.add(ien + "^" + cur);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: ORWU16 USERINFO (USERINFO^ORWU16) ----
    private VistaRpc.RpcResponse userInfo16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String name = store.piece("VA200", duz, "0", 1);
        boolean ores = hasKey(store, "ORES", duz);
        boolean orelse = hasKey(store, "ORELSE", duz);
        boolean oremas = hasKey(store, "OREMAS", duz);
        boolean provider = hasKey(store, "PROVIDER", duz);
        String sigAuth = ores ? "3" : orelse ? "2" : oremas ? "1" : "0";
        String isProv = provider ? "1" : "0";
        String rec = (duz == null ? "" : duz) + "^" + (name == null ? "" : name) + "^" + sigAuth + "^" + isProv;
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse cosigner(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> names = store.browseByName("VA200", from, 1, 44);
        if (names == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String nm : names) {
            if (nm == null || nm.isEmpty()) {
                continue;
            }
            List<String> iens = store.getSubEntries("VA200", "B", nm);
            if (iens == null || iens.isEmpty()) {
                continue;
            }
            String ien = iens.get(0);
            String title = store.piece("VA200", ien, "8", 1);
            String svc = store.piece("VA200", ien, "5", 1);
            String svcName = "";
            if (svc != null && !svc.isEmpty()) {
                svcName = store.piece("DIC49", svc, "0", 1);
                if (svcName == null) {
                    svcName = "";
                }
            }
            String titlePart = title == null ? "" : title;
            out.add(ien + "^" + nm + "^- " + titlePart + ", " + svcName + ", ^");
            if (out.size() >= 44) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fvIdx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String from = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> subs = store.orderIens("ORD10143");
        for (String sub : subs) {
            String nm = store.piece("ORD10143", ien, "20," + sub + ",0", 1);
            if (nm == null || nm.isEmpty()) {
                continue;
            }
            if (from == null || from.isEmpty() || nm.compareTo(from) >= 0) {
                return VistaRpc.RpcResponse.single(req.rpcName(), sub + "^" + nm);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse fvSub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        int first = parseInt(req.arg(1), 1);
        int last = parseInt(req.arg(2), first);
        List<String> out = new ArrayList<>();
        for (int i = first; i <= last; i++) {
            String v = store.get("ORD10143", ien, "20," + i + ",0");
            out.add(v == null || v.isEmpty() ? "@" : v);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: ORWUL QVIDX (QVIDX^ORWUL) ----
    private VistaRpc.RpcResponse qvIdx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String from = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (from == null) {
            from = "";
        }
        // X=$O(^ORD(101.44,IEN,10,"C",FROM))
        String x = store.treeOrder("ORD", 1, "101.44", ien, "10", "C", from);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // I=$O(^ORD(101.44,IEN,10,"C",X,0))
        String i = store.treeOrder("ORD", 1, "101.44", ien, "10", "C", x, "");
        if (i == null || i.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!qoDis(store, ien, i)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), i + "^" + x);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- GRADUATED: ORWUL QVSUB (QVSUB^ORWUL) ----
    private VistaRpc.RpcResponse qvSub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String first = req.arg(1);
        String last = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (first != null && !first.isEmpty() && last != null && !last.isEmpty()) {
            int f = parseInt(first, 1);
            int l = parseInt(last, f);
            for (int i = f; i <= l; i++) {
                String sub = String.valueOf(i);
                int d = store.treeData("ORD", "101.44", ien, "10", sub, "0");
                if (d > 0) {
                    if (!qoDis(store, ien, sub)) {
                        String v = store.treeGet("ORD", "101.44", ien, "10", sub, "0");
                        if (v != null && !v.isEmpty()) {
                            out.add(v);
                        }
                    }
                }
            }
        } else {
            int j = 0;
            String i = "";
            while (true) {
                i = store.treeOrder("ORD", 1, "101.44", ien, "10", i);
                if (i == null || i.isEmpty()) {
                    break;
                }
                if (!qoDis(store, ien, i)) {
                    j++;
                    String v = store.treeGet("ORD", "101.44", ien, "10", i, "0");
                    if (v != null && !v.isEmpty()) {
                        out.add(v);
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // QODIS^ORWUL - returns true if personal quick order is disabled
    private static boolean qoDis(VistaGlobalStore store, String ien, String sub) {
        // I $P($G(^ORD(101.44,IEN,10,SUB,0)),"^",1) -> orderable item IEN
        String oi = store.treePiece("ORD", 1, "101.44", ien, "10", sub, "0");
        if (oi != null && !oi.isEmpty()) {
            // I $P($G(^ORD(101.41,+OI,0)),"^",3)'="" Q 1
            String p3 = store.treePiece("ORD", 3, "101.41", oi, "0");
            if (p3 != null && !p3.isEmpty()) {
                return true;
            }
        }
        int pkgPos = qoPos(store, ien);
        if (pkgPos > 0 && ordItmChk(store, ien, pkgPos, sub)) {
            return true;
        }
        return false;
    }

    // QOPOS^ORWUL - package position for pharmacy (1=UD RX, 2=O RX, 0=outside)
    private static int qoPos(VistaGlobalStore store, String qoIen) {
        String rec = store.treeGet("ORD", "101.44", qoIen, "0");
        if (rec == null) {
            return 0;
        }
        // $P(rec," ",3,4) - pieces 3..4 space-delimited
        String[] sp = rec.split(" ", -1);
        StringBuilder nme = new StringBuilder();
        for (int p = 2; p <= 3; p++) {
            if (p < sp.length) {
                if (nme.length() > 0) {
                    nme.append(' ');
                }
                nme.append(sp[p]);
            }
        }
        String n = nme.toString();
        if ("UD RX".equals(n)) {
            return 1;
        }
        if ("O RX".equals(n)) {
            return 2;
        }
        return 0;
    }

    // ORDITMCHK^ORWUL - returns 1 if orderable item not marked for pharmacy package
    private static boolean ordItmChk(VistaGlobalStore store, String ien, int isMrk, String sub) {
        String oen = store.treePiece("ORD", 1, "101.44", ien, "10", sub, "0");
        if (oen == null || oen.isEmpty()) {
            return false;
        }
        String oif = store.treeGet("ORD", "101.41", oen, "6", "1", "1");
        if (oif == null || oif.isEmpty()) {
            return true;
        }
        String ps = store.treeGet("ORD", "101.43", oif, "PS");
        if (ps == null) {
            return true;
        }
        String val = VistaGlobalStore.pieceOf(ps, "^", isMrk);
        if (val == null || val.isEmpty() || "0".equals(val)) {
            return true;
        }
        return false;
    }

    private VistaRpc.RpcResponse symTab(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("$I=0  $J=0  $S=0");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dlgOiInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(1);
        if (info == null || info.isEmpty() || "0".equals(info)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> dlgIens = store.orderIens("ORD10143");
        for (String dlg : dlgIens) {
            String oi = store.piece("ORD10143", dlg, "6,1,1", 1);
            if (oi == null || oi.isEmpty()) {
                continue;
            }
            String code = store.piece("ORD10143", oi, "LR", 6);
            if (code == null || code.isEmpty()) {
                code = "CH";
            }
            out.add(dlg + "^" + code);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse allWord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orx = req.arg(1);
        String ortype = req.arg(2);
        String oi = "";
        if ("E".equals(ortype)) {
            oi = store.piece("OR100", orx, ".1,1", 1);
        } else if ("Q".equals(ortype)) {
            String qpien = store.piece("ORD10141", "AB", "OR GTX ORDERABLE ITEM", 1);
            if (qpien != null && !qpien.isEmpty()) {
                List<String> subs = store.getSubEntries("ORD10141", orx, "6");
                if (subs != null) {
                    for (String sub : subs) {
                        String v = store.get("ORD10141", orx, "6," + sub + ",0");
                        if (v != null && VistaGlobalStore.pieceOf(v, "^", 1).equals(qpien)) {
                            oi = store.get("ORD10141", orx, "6," + sub + ",1");
                            break;
                        }
                    }
                }
            }
        } else if ("N".equals(ortype)) {
            oi = orx;
        }
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        int oiNum = parseInt(oi, 0);
        if (oiNum <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        boolean cloz = isCloz(store, oi);
        if (!cloz) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    private static boolean isCloz(VistaGlobalStore store, String oi) {
        String v = store.get("ORD10141", oi, "5");
        if (v == null) {
            return false;
        }
        String p8 = VistaGlobalStore.pieceOf(v, "^", 8);
        return "1".equals(p8);
    }

    private VistaRpc.RpcResponse inr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> dates = store.orderIens("LR");
        for (String d : dates) {
            String score = store.get("LR", dfn, "CH," + d);
            if (score == null || score.isEmpty()) {
                continue;
            }
            String inr = VistaGlobalStore.pieceOf(score, "^", 1);
            if (inr == null || inr.isEmpty()) {
                continue;
            }
            out.add(inr + "^^" + d + "^" + d);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sigCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String esCode = req.arg(0);
        if (esCode == null || esCode.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String stored = store.piece("VA200", req.duz(), "20", 4);
        String hashed = VistaKernelLib.up(esCode);
        boolean ok = stored != null && stored.equals(hashed);
        return VistaRpc.RpcResponse.single(req.rpcName(), ok ? "1" : "0");
    }

    private VistaRpc.RpcResponse flowTt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORAM");
        for (String i : iens) {
            String fs = store.get("ORAM", dfn, "3," + i + ",0");
            if (fs == null || fs.isEmpty()) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(fs, "^", 1);
            out.add("0|" + date + "^" + VistaGlobalStore.pieceOf(fs, "^", 2));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse allGoal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String days = req.arg(0);
        String clinic = req.arg(1);
        int d = parseInt(days, 30);
        String now = VistaKernelLib.nowFm();
        String cut = VistaKernelLib.fmAdd(now, -d);
        List<String> out = new ArrayList<>();
        List<String> dfns = store.orderIens("ORAM");
        int cnt = 0;
        int good = 0;
        int bad = 0;
        for (String dfn : dfns) {
            List<String> fsSubs = store.getSubEntries("ORAM", dfn, "3");
            if (fsSubs == null || fsSubs.isEmpty()) {
                continue;
            }
            String fs = fsSubs.get(fsSubs.size() - 1);
            String clin = store.piece("ORAM", dfn, "6", 2);
            if (clinic != null && !clinic.isEmpty() && !clinic.equals(clin)) {
                continue;
            }
            String rec = store.get("ORAM", dfn, "3," + fs + ",0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (date == null || date.isEmpty() || date.compareTo(cut) <= 0) {
                continue;
            }
            String inr = VistaGlobalStore.pieceOf(rec, "^", 3);
            String goal = VistaGlobalStore.pieceOf(rec, "^", 12);
            double glo = 0;
            double ghi = 0;
            try {
                String[] parts = goal.split("-", 2);
                glo = Double.parseDouble(parts[0].trim());
                if (parts.length > 1) {
                    String hi = parts[1].trim();
                    if (hi.contains(" ")) {
                        hi = hi.substring(hi.indexOf(' ') + 1).trim();
                    }
                    ghi = Double.parseDouble(hi);
                } else {
                    ghi = glo;
                }
            } catch (Exception e) {
                glo = 0;
                ghi = 0;
            }
            glo = glo - (0.1 * glo);
            ghi = ghi + (0.1 * ghi);
            cnt++;
            double inrVal = 0;
            try {
                inrVal = Double.parseDouble(inr.trim());
            } catch (Exception e) {
                inrVal = 0;
            }
            if (inrVal >= glo && inrVal <= ghi) {
                good++;
            } else {
                bad++;
                String nm = store.piece("DPT", dfn, "0", 1);
                String ssn = store.piece("DPT", dfn, "0", 9);
                String nmPart = nm == null ? "" : nm.split(",", -1)[0];
                String ssnPart = ssn == null ? "" : (ssn.length() >= 9 ? ssn.substring(5, 9) : ssn);
                String inrDisp = inrVal > 0 ? inr : "N/A";
                String line = pad(nmPart, 15) + " " + pad("(" + ssnPart + ")", 6) + " "
                        + pad(inrDisp, 5) + " " + pad("(" + goal + ")", 9);
                out.add(line);
            }
        }
        String pc = "";
        if (cnt > 0) {
            double pct = ((double) good / cnt) * 100.0;
            pc = String.format("%.1f", pct);
        }
        List<String> result = new ArrayList<>();
        result.add(pc);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private static String pad(String s, int len) {
        if (s == null) {
            s = "";
        }
        if (s.length() >= len) {
            return s.substring(0, len);
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < len) {
            sb.append(' ');
        }
        return sb.toString();
    }

    private VistaRpc.RpcResponse ptAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> dates = store.orderIens("ORAM");
        for (String d : dates) {
            String clin = store.piece("ORAM", d, "6", 2);
            if (clinic != null && !clinic.isEmpty() && !clinic.equals(clin)) {
                continue;
            }
            out.add(d + " - 1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse teamChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String teams = req.arg(0);
        if (teams == null || teams.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        int err = 0;
        String[] parts = teams.split("\\^", -1);
        for (int i = 0; i < parts.length; i++) {
            String nm = parts[i];
            if (nm == null || nm.isEmpty()) {
                continue;
            }
            StringBuilder sb = new StringBuilder(nm);
            while (sb.length() < 20) {
                sb.append(' ');
            }
            if (store.exists("OR10021", nm)) {
                sb.append(store.piece("OR10021", nm, "0", 1));
            } else {
                sb.append("clinic not found.");
                err++;
            }
            out.add(sb.toString());
        }
        out.add(0, String.valueOf(err));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse followUp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        if (xqaid == null || xqaid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = store.piece("XTV89921", "B", xqaid, 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    private static boolean actLoc(VistaGlobalStore store, String loc) {
        String oos = store.get("SC", loc, "OOS");
        if (oos != null && !oos.isEmpty() && !"0".equals(VistaGlobalStore.pieceOf(oos, "^", 1))) {
            return false;
        }
        String ward = store.piece("SC", loc, "42", 1);
        if (ward != null && !ward.isEmpty() && !"0".equals(ward)) {
            return !win(store, ward);
        }
        String inact = store.get("SC", loc, "I");
        if (inact == null || inact.isEmpty()) {
            return true;
        }
        String dt = VistaKernelLib.dtFm();
        String inactDate = VistaGlobalStore.pieceOf(inact, "^", 1);
        String reactDate = VistaGlobalStore.pieceOf(inact, "^", 2);
        if (inactDate == null || inactDate.isEmpty() || "0".equals(inactDate)) {
            return true;
        }
        if (dt.compareTo(inactDate) > 0 && (reactDate == null || reactDate.isEmpty() || dt.compareTo(reactDate) < 0)) {
            return false;
        }
        return true;
    }

    private static boolean win(VistaGlobalStore store, String d0) {
        String dgy = VistaKernelLib.dtFm();
        if (dgy == null || dgy.isEmpty()) {
            return false;
        }
        int dot = dgy.indexOf('.');
        if (dot >= 0) {
            dgy = dgy.substring(0, dot);
        }
        List<String> subs = store.getSubEntries("DIC42", d0, "OOS");
        if (subs == null || subs.isEmpty()) {
            return false;
        }
        String last = subs.get(subs.size() - 1);
        String rec = store.get("DIC42", d0, "OOS," + last + ",0");
        if (rec == null) {
            return false;
        }
        String p6 = VistaGlobalStore.pieceOf(rec, "^", 6);
        String p4 = VistaGlobalStore.pieceOf(rec, "^", 4);
        if (p6 == null || p6.isEmpty() || "0".equals(p6)) {
            return false;
        }
        if (p4 == null || p4.isEmpty() || "0".equals(p4)) {
            return true;
        }
        if (p4.compareTo(dgy) < 0) {
            return false;
        }
        return true;
    }

    private static int parseInt(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}
