package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class EC499S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "EC";
    }

    @Override
    public int packageIen() {
        return 499;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "EC CLASHELP",
                "EC DIEDON",
                "EC FILER",
                "EC GET DEFAULT PROVIDER",
                "EC GETDSSUNIT",
                "EC GETECLOC",
                "EC GETECSCREEN",
                "EC GETLOC",
                "EC GETPROVIDER",
                "EC GETVISITINFO",
                "EC ICD10IMPLEMENTATIONDATE",
                "EC RECENT VISITS",
                "EC SPACEBAR",
                "ECOB FACTORY",
                "ECOB METHOD",
                "EC DSSCATCHECK",
                "EC GETBATPROCS",
                "EC GETCPTLST",
                "EC GETDATE",
                "EC GETDSSUNITUSRS",
                "EC GETECSDETAIL",
                "EC GETNATPX",
                "EC GETPATCH",
                "EC GETPATCLASTAT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "EC CLASHELP" -> clasHelp(req, store);
            case "EC DIEDON" -> diedOn(req, store);
            case "EC FILER" -> filer(req, store);
            case "EC GET DEFAULT PROVIDER" -> getDefaultProvider(req, store);
            case "EC GETDSSUNIT" -> getDssUnit(req, store);
            case "EC GETECLOC" -> getEcLoc(req, store);
            case "EC GETECSCREEN" -> getEcScreen(req, store);
            case "EC GETLOC" -> getLoc(req, store);
            case "EC GETPROVIDER" -> getProvider(req, store);
            case "EC GETVISITINFO" -> getVisitInfo(req, store);
            case "EC ICD10IMPLEMENTATIONDATE" -> icd10ImplementationDate(req, store);
            case "EC RECENT VISITS" -> recentVisits(req, store);
            case "EC SPACEBAR" -> spaceBar(req, store);
            case "ECOB FACTORY" -> obFactory(req, store);
            case "ECOB METHOD" -> obMethod(req, store);
            case "EC DSSCATCHECK" -> dssCatCheck(req, store);
            case "EC GETBATPROCS" -> getBatProcs(req, store);
            case "EC GETCPTLST" -> getCptLst(req, store);
            case "EC GETDATE" -> getDate(req, store);
            case "EC GETDSSUNITUSRS" -> getDssUnitUsrs(req, store);
            case "EC GETECSDETAIL" -> getEcsDetail(req, store);
            case "EC GETNATPX" -> getNatPx(req, store);
            case "EC GETPATCH" -> getPatch(req, store);
            case "EC GETPATCLASTAT" -> getPatClaStat(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse clasHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String key = VistaGlobalStore.pieceOf(ecary, "^", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC CLASHELP", List.of("0^Patient IEN not defined"));
        }
        if (key.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC CLASHELP", List.of("0^Help Key not defined"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array("EC CLASHELP", List.of("0^Patient IEN not found"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("Classification Help for Patient " + dfn);
        lines.add("Key: " + key);
        return VistaRpc.RpcResponse.array("EC CLASHELP", lines);
    }

    private VistaRpc.RpcResponse diedOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC DIEDON", "0^Patient DFN not defined");
        }
        String dod = store.get("DPT", dfn, "6");
        if (dod == null || dod.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC DIEDON", "^");
        }
        String ext = VistaGlobalStore.formatFmDate(dod);
        return VistaRpc.RpcResponse.single("EC DIEDON", dod + "^[PATIENT DIED ON " + ext + "]");
    }

    private VistaRpc.RpcResponse filer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecfile = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecfile.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC FILER", List.of("0^File Not defined"));
        }
        String msg = switch (ecfile) {
            case "721", "722", "724", "720.3", "720.4", "725", "726", "4", "200", "200A" ->
                    "1^Data filed to file " + ecfile;
            default -> "0^Filer Not Available";
        };
        return VistaRpc.RpcResponse.array("EC FILER", List.of(msg));
    }

    private VistaRpc.RpcResponse getDefaultProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String dssien = VistaGlobalStore.pieceOf(ecary, "^", 1);
        if (dssien.isEmpty() || !dssien.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single("EC GET DEFAULT PROVIDER", "-1^");
        }
        String duz = req.duz();
        if (duz != null && !duz.isEmpty() && store.exists("VA200", duz)) {
            String name = store.get("VA200", duz, "0");
            if (name != null && !name.isEmpty()) {
                return VistaRpc.RpcResponse.single("EC GET DEFAULT PROVIDER",
                        duz + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.single("EC GET DEFAULT PROVIDER", "-1^");
    }

    // DSSUNT^ECUMRPC1 - file 724 (^ECD)
    private VistaRpc.RpcResponse getDssUnit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String stat = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String dnm = VistaGlobalStore.pieceOf(ecary, "^", 2);
        String dien = VistaGlobalStore.pieceOf(ecary, "^", 3);
        String dunit = VistaGlobalStore.pieceOf(ecary, "^", 4);
        if (dnm != null && !dnm.isEmpty()) {
            dnm = VistaKernelLib.up(dnm);
        } else {
            dnm = "";
        }
        if (dunit != null && !dunit.isEmpty()) {
            dunit = VistaKernelLib.up(dunit);
        } else {
            dunit = "";
        }
        if (stat == null || stat.isEmpty()) {
            stat = "A";
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        boolean get1 = false;
        String start = "";
        if (dien != null && !dien.isEmpty()) {
            try {
                double d = Double.parseDouble(dien);
                start = fmtNum(d - 0.001);
            } catch (NumberFormatException e) {
                start = "";
            }
            get1 = true;
        }
        for (String unt : store.orderIens("ECD")) {
            if (start != null && !start.isEmpty()) {
                if (compareNum(unt, start) <= 0) {
                    continue;
                }
            }
            if (get1 && dien != null && !dien.isEmpty()) {
                if (compareNum(unt, dien) > 0) {
                    break;
                }
            }
            String node = store.get("ECD", unt, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String ecs = VistaGlobalStore.pieceOf(node, "^", 8);
            String actRaw = VistaGlobalStore.pieceOf(node, "^", 6);
            boolean act = !actRaw.isEmpty() && !"0".equals(actRaw);
            if (ecs.isEmpty()) {
                continue;
            }
            boolean hasDien = dien != null && !dien.isEmpty();
            if (!hasDien) {
                boolean keep = ("A".equals(stat) && act) || ("I".equals(stat) && !act);
                if (!keep) {
                    continue;
                }
            }
            if (!dnm.isEmpty() && !VistaKernelLib.up(VistaGlobalStore.pieceOf(node, "^", 1)).contains(dnm)) {
                continue;
            }
            if (!dunit.isEmpty() && !VistaKernelLib.up(VistaGlobalStore.pieceOf(node, "^", 5)).contains(dunit)) {
                continue;
            }
            if (hasDien && !VistaKernelLib.up(unt).contains(dien)) {
                continue;
            }
            cnt++;
            String catRaw = VistaGlobalStore.pieceOf(node, "^", 11);
            String cat = (!catRaw.isEmpty() && !"0".equals(catRaw)) ? "Y" : "N";
            String uno = VistaGlobalStore.pieceOf(node, "^", 5);
            String srv = diqName(store, "DIC49", VistaGlobalStore.pieceOf(node, "^", 2));
            String med = diqName(store, "DIC723", VistaGlobalStore.pieceOf(node, "^", 3));
            String cst = diqName(store, "DIC4201", VistaGlobalStore.pieceOf(node, "^", 4));
            String inactRaw = VistaGlobalStore.pieceOf(node, "^", 6);
            String inact = (!inactRaw.isEmpty() && !"0".equals(inactRaw)) ? "I" : "A";
            String asc = VistaGlobalStore.pieceOf(node, "^", 10);
            String csc = VistaGlobalStore.pieceOf(node, "^", 13);
            String char4 = VistaGlobalStore.pieceOf(node, "^", 15);
            if (!asc.isEmpty()) {
                asc = diqName(store, "DIC407", asc);
            }
            if (!csc.isEmpty()) {
                csc = diqName(store, "DIC407", csc);
            }
            if (!char4.isEmpty()) {
                char4 = diqName(store, "DIC728441", char4);
            }
            String dfd = "N".equals(VistaGlobalStore.pieceOf(node, "^", 12)) ? "N" : "X";
            String pce = VistaGlobalStore.pieceOf(node, "^", 14);
            if (pce.isEmpty()) {
                pce = "N";
            }
            String adss = VistaGlobalStore.pieceOf(node, "^", 16);
            if (adss.isEmpty()) {
                adss = "N";
            }
            String str = unt + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + unt + "^" + inact + "^"
                    + pce + "^" + uno + "^" + srv + "^" + med + "^" + cst + "^" + asc + "^" + cat + "^"
                    + dfd + "^" + csc + "^" + char4 + "^" + adss;
            lines.add(str);
        }
        return VistaRpc.RpcResponse.array("EC GETDSSUNIT", lines);
    }

    // ECLOC^ECUMRPC - GETLOC^ECL : iterate ^DIC(4,"LOC",X)
    private VistaRpc.RpcResponse getEcLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String x = "";
        while (!(x = store.treeOrder("DIC", 1, "4", "LOC", x)).isEmpty()) {
            String y = store.treeOrder("DIC", 1, "4", "LOC", x, "");
            if (y == null) {
                y = "";
            }
            lines.add(x + "^" + y);
        }
        return VistaRpc.RpcResponse.array("EC GETECLOC", lines);
    }

    // ECSCN^ECUMRPC - file 720.3 (^ECJ)
    private VistaRpc.RpcResponse getEcScreen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String stat = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String locien = VistaGlobalStore.pieceOf(ecary, "^", 2);
        String dssien = VistaGlobalStore.pieceOf(ecary, "^", 3);
        if (stat == null || stat.isEmpty()) {
            stat = "A";
        }
        List<String> lines = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("ECJ", 1, ien)).isEmpty()) {
            String node = store.treeGet("ECJ", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String act = VistaGlobalStore.pieceOf(node, "^", 2);
            String ecscr = VistaGlobalStore.pieceOf(node, "^", 1)
                    .replace("-", "^").replace(";", "^").replace(",", "^");
            boolean keep = ("A".equals(stat) && !act.isEmpty()) || ("I".equals(stat) && act.isEmpty());
            if (!keep) {
                continue;
            }
            if (!locien.isEmpty() && !locien.equals(VistaGlobalStore.pieceOf(ecscr, "^", 1))) {
                continue;
            }
            if (!dssien.isEmpty() && !dssien.equals(VistaGlobalStore.pieceOf(ecscr, "^", 2))) {
                continue;
            }
            String loc = diqName(store, "DIC4", VistaGlobalStore.pieceOf(ecscr, "^", 1));
            String unt = diqName(store, "DIC49", VistaGlobalStore.pieceOf(ecscr, "^", 2));
            String cat = diqName(store, "DIC726", VistaGlobalStore.pieceOf(ecscr, "^", 3));
            String px = "";
            String p4 = VistaGlobalStore.pieceOf(ecscr, "^", 4);
            String p5 = VistaGlobalStore.pieceOf(ecscr, "^", 5);
            if (p5.contains("EC")) {
                String pro = store.treeGet("EC", "725", p4, "0");
                px = VistaGlobalStore.pieceOf(pro, "^", 2) + " " + VistaGlobalStore.pieceOf(pro, "^", 1);
            } else {
                String pro = store.treeGet("ICPT", p4, "0");
                px = VistaGlobalStore.pieceOf(pro, "^", 2) + " " + VistaGlobalStore.pieceOf(pro, "^", 3);
            }
            lines.add(ien + "^" + loc + "^" + unt + "^" + cat + "^" + px);
        }
        return VistaRpc.RpcResponse.array("EC GETECSCREEN", lines);
    }

    // GLOC^ECUMRPC2 - file 4 (^DIC(4))
    private VistaRpc.RpcResponse getLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stat = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (stat == null || stat.isEmpty()) {
            stat = "A";
        }
        // Build set of event capture locations from ^DIC(4,"LOC",X)
        Set<String> eloc = new java.util.HashSet<>();
        String x = "";
        while (!(x = store.treeOrder("DIC", 1, "4", "LOC", x)).isEmpty()) {
            String y = store.treeOrder("DIC", 1, "4", "LOC", x, "");
            if (y != null && !y.isEmpty()) {
                eloc.add(y);
            }
        }
        List<String> lines = new ArrayList<>();
        for (String loc : store.orderIens("DIC4")) {
            String node = store.get("DIC4", loc, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (VistaGlobalStore.pieceOf(node, "^", 1).isEmpty()) {
                continue;
            }
            boolean act = false;
            String inact = VistaGlobalStore.pieceOf(node, "^", 11);
            String node99 = store.get("DIC4", loc, "99");
            String p99_4 = VistaGlobalStore.pieceOf(node99, "^", 4);
            if ("I".equals(inact) || (!p99_4.isEmpty() && !"0".equals(p99_4))) {
                act = true;
            }
            boolean keep = ("A".equals(stat) && act) || ("I".equals(stat) && !act);
            if (!keep) {
                continue;
            }
            String cloc = eloc.contains(loc) ? "YES" : "";
            String st = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!st.isEmpty()) {
                st = diqName(store, "DIC5", st);
            }
            String node3 = store.get("DIC4", loc, "3");
            String ftIen = VistaGlobalStore.pieceOf(node3, "^", 1);
            String ecft = "";
            if (!ftIen.isEmpty()) {
                ecft = VistaGlobalStore.pieceOf(store.get("DIC41", ftIen, "0"), "^", 1);
            }
            String ecsn = VistaGlobalStore.pieceOf(node99, "^", 1);
            lines.add(loc + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + st + "^" + cloc + "^" + ecft + "^" + ecsn);
        }
        return VistaRpc.RpcResponse.array("EC GETLOC", lines);
    }

    // PRVDER^ECUERPC - providers via ^XUSEC("PROVIDER",IEN) and GET^XUA4A72
    private VistaRpc.RpcResponse getProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecdt = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecdt == null || ecdt.isEmpty()) {
            ecdt = VistaKernelLib.dtFm();
        }
        List<String> lines = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("XUSEC", 1, "PROVIDER", ien)).isEmpty()) {
            String usr = store.treeGet("VA", "200", ien, "0");
            if (usr == null || usr.isEmpty()) {
                continue;
            }
            String ecutn = getXua4a72(store, ien, ecdt);
            if (ecutn == null || ecutn.isEmpty()) {
                continue;
            }
            String first = VistaGlobalStore.pieceOf(ecutn, "^", 1);
            if (first.isEmpty() || first.startsWith("-")) {
                continue;
            }
            String tail = VistaGlobalStore.pieceOf(ecutn, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(ecutn, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(ecutn, "^", 4);
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(usr, "^", 1) + "^" + tail);
        }
        return VistaRpc.RpcResponse.array("EC GETPROVIDER", lines);
    }

    // GET^XUA4A72 : returns IEN^Occupation^specialty^sub-specialty^...
    private String getXua4a72(VistaGlobalStore store, String ien, String date) {
        String x1 = getue(store, ien, date);
        if (x1 == null || x1.isEmpty()) {
            return "";
        }
        String first = VistaGlobalStore.pieceOf(x1, "^", 1);
        if (first.isEmpty() || first.startsWith("-")) {
            return x1;
        }
        // X1 = $P(X1,"^",2,99)
        String x1rest = VistaGlobalStore.pieceOf(x1, "^", 2) + "^"
                + VistaGlobalStore.pieceOf(x1, "^", 3) + "^"
                + VistaGlobalStore.pieceOf(x1, "^", 4);
        String y1 = store.treeGet("USC", "8932.1", first, "0");
        if (y1 == null) {
            y1 = "";
        }
        String occ = VistaGlobalStore.pieceOf(y1, "^", 1);
        String spec = VistaGlobalStore.pieceOf(y1, "^", 2);
        String sub = VistaGlobalStore.pieceOf(y1, "^", 3);
        String x1p2 = VistaGlobalStore.pieceOf(x1rest, "^", 1);
        String x1p3 = VistaGlobalStore.pieceOf(x1rest, "^", 2);
        String x1p4 = VistaGlobalStore.pieceOf(x1rest, "^", 3);
        String y1p6 = VistaGlobalStore.pieceOf(y1, "^", 6);
        String y1p9 = VistaGlobalStore.pieceOf(y1, "^", 9);
        return first + "^" + occ + "^" + spec + "^" + sub + "^" + x1p2 + "^" + x1p3 + "^" + x1p4
                + "^" + y1p6 + "^" + y1p9;
    }

    // GETUE^XUA4A72 : returns Y^X^^ or -1/-2
    private String getue(VistaGlobalStore store, String ien, String date) {
        if (!store.exists("VA200", ien)) {
            return "-1";
        }
        // check ^VA(200,IEN,"USC1",0) exists
        if (store.treeData("VA", "200", ien, "USC1") == 0) {
            return "-1";
        }
        // Iterate AD cross-ref: ^VA(200,IEN,"USC1","AD",DATE,Y)
        // Find latest D <= date
        String bestD = null;
        String d = "";
        while (!(d = store.treeOrder("VA", 1, "200", ien, "USC1", "AD", d)).isEmpty()) {
            if (compareNum(d, date) <= 0) {
                if (bestD == null || compareNum(d, bestD) > 0) {
                    bestD = d;
                }
            }
        }
        if (bestD == null) {
            return "-2";
        }
        // Iterate Y descending within bestD
        String y = "";
        while (!(y = store.treeOrder("VA", -1, "200", ien, "USC1", "AD", bestD, y)).isEmpty()) {
            String x = store.treeGet("VA", "200", ien, "USC1", y, "0");
            if (x == null) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(x, "^", 3);
            if (!p2.isEmpty() && compareNum(date, p2) >= 0
                    && (p3.isEmpty() || compareNum(date, p3) <= 0)) {
                return y + "^" + x + "^^";
            }
        }
        return "-2";
    }

    private VistaRpc.RpcResponse getVisitInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vsn = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (vsn.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC GETVISITINFO", "0^Visit undefined");
        }
        String node = store.get("OR100", vsn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC GETVISITINFO", "0^Visit not on File");
        }
        String locIen = VistaGlobalStore.pieceOf(node, "^", 4);
        String untIen = VistaGlobalStore.pieceOf(node, "^", 7);
        String pxdt = VistaGlobalStore.pieceOf(node, "^", 3);
        String dfn = VistaGlobalStore.pieceOf(node, "^", 2);
        String locName = VistaGlobalStore.pieceOf(store.get("DIC4", locIen, "0"), "^", 1);
        String untNode = store.get("DIC49", untIen, "0");
        String untName = VistaGlobalStore.pieceOf(untNode, "^", 1);
        String dssf = VistaGlobalStore.pieceOf(untNode, "^", 14);
        if (dssf.isEmpty()) {
            dssf = "N";
        }
        String readable = VistaGlobalStore.formatFmDate(pxdt);
        return VistaRpc.RpcResponse.single("EC GETVISITINFO",
                locIen + "^" + locName + "^" + untIen + "^" + untName + "^" + dssf + "^" + pxdt + "^" + readable + "^" + dfn);
    }

    // ICD10^ECVICDDT - IMPDATE^LEXU("10D") -> file 757.03 field 11
    private VistaRpc.RpcResponse icd10ImplementationDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imp = impDate(store, "10D");
        if (imp == null || imp.isEmpty() || imp.startsWith("-")) {
            String err = (imp == null || imp.isEmpty()) ? "-1^ICD-10 Implementation Date not found" : imp;
            return VistaRpc.RpcResponse.array("EC ICD10IMPLEMENTATIONDATE", List.of(err));
        }
        // imp is FileMan date YYYMMDD
        String mo = imp.length() >= 5 ? imp.substring(3, 5) : "";
        String dy = imp.length() >= 7 ? imp.substring(5, 7) : "";
        String yr = imp.length() >= 3 ? imp.substring(0, 3) : "";
        String formatted = mo + "/" + dy + "/" + yr;
        return VistaRpc.RpcResponse.array("EC ICD10IMPLEMENTATIONDATE", List.of(formatted));
    }

    // IMPDATE^LEXU5 : find 757.03 entry by SAB, return field 11 (FileMan date)
    private String impDate(VistaGlobalStore store, String sys) {
        if (sys == null || sys.isEmpty()) {
            return "-1^Coding System missing";
        }
        String csien = null;
        // If numeric, treat as IEN
        if (sys.chars().allMatch(Character::isDigit)) {
            if (store.treeData("LEX", "757.03", sys) > 0) {
                csien = sys;
            }
        }
        if (csien == null) {
            // lookup by .01 (SAB) - iterate
            String ien = "";
            while (!(ien = store.treeOrder("LEX", 1, "757.03", ien)).isEmpty()) {
                String node = store.treeGet("LEX", "757.03", ien, "0");
                if (node == null) {
                    continue;
                }
                String sab = VistaGlobalStore.pieceOf(node, "^", 1);
                if (sys.equalsIgnoreCase(sab)) {
                    csien = ien;
                    break;
                }
            }
        }
        if (csien == null) {
            return "-1^Coding System not found";
        }
        String val = store.treeGet("LEX", "757.03", csien, "11");
        if (val == null) {
            val = "";
        }
        return VistaGlobalStore.pieceOf(val, "^", 1);
    }

    private VistaRpc.RpcResponse recentVisits(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String loc = VistaGlobalStore.pieceOf(ecary, "^", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC RECENT VISITS", List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("OR100")) {
            if (count >= 40) {
                break;
            }
            String node = store.get("OR100", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String vdfn = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!dfn.equals(vdfn)) {
                continue;
            }
            String vloc = VistaGlobalStore.pieceOf(node, "^", 4);
            if (!loc.isEmpty() && !loc.equals(vloc)) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node, "^", 3);
            String clinic = VistaGlobalStore.pieceOf(node, "^", 5);
            lines.add(dt + "^" + VistaGlobalStore.formatFmDate(dt) + "^" + clinic);
            count++;
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC RECENT VISITS", List.of("0"));
        }
        return VistaRpc.RpcResponse.array("EC RECENT VISITS", lines);
    }

    private VistaRpc.RpcResponse spaceBar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecfile = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecfile.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC SPACEBAR", "0^File not defined");
        }
        String global = switch (ecfile) {
            case "4" -> "DIC4";
            case "200" -> "VA200";
            case "724" -> "DIC49";
            case "725" -> "SC";
            default -> null;
        };
        if (global == null) {
            return VistaRpc.RpcResponse.single("EC SPACEBAR", "0^Nothing found");
        }
        List<String> iens = store.orderIens(global);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC SPACEBAR", "0^Nothing found");
        }
        String first = iens.get(0);
        String name = VistaGlobalStore.pieceOf(store.get(global, first, "0"), "^", 1);
        return VistaRpc.RpcResponse.single("EC SPACEBAR", first + "^" + name);
    }

    private VistaRpc.RpcResponse obFactory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String argument = req.arg(0);
        if (argument.isEmpty()) {
            return VistaRpc.RpcResponse.array("ECOB FACTORY", List.of("-1^Invalid Factory Parameters"));
        }
        String arg1 = VistaGlobalStore.pieceOf(argument, ".", 1);
        String arg2 = VistaGlobalStore.pieceOf(argument, ".", 2);
        if ("Constructor".equals(arg1)) {
            if (arg2.isEmpty()) {
                return VistaRpc.RpcResponse.array("ECOB FACTORY", List.of("-1^Invalid Class Name"));
            }
            return VistaRpc.RpcResponse.array("ECOB FACTORY", List.of("1^" + arg2));
        }
        if ("Destructor".equals(arg1)) {
            return VistaRpc.RpcResponse.array("ECOB FACTORY", List.of("1^Destroyed"));
        }
        return VistaRpc.RpcResponse.array("ECOB FACTORY", List.of("-1^Invalid Factory Parameters"));
    }

    private VistaRpc.RpcResponse obMethod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String argument = req.arg(0);
        if (argument.isEmpty()) {
            return VistaRpc.RpcResponse.array("ECOB METHOD", List.of("-1^Invalid method"));
        }
        return VistaRpc.RpcResponse.array("ECOB METHOD", List.of("1^Method executed"));
    }

    private VistaRpc.RpcResponse dssCatCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecda = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecda.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC DSSCATCHECK", "");
        }
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String scr = VistaGlobalStore.pieceOf(node, "^", 1);
            String dss = VistaGlobalStore.pieceOf(scr, "^", 2);
            if (ecda.equals(dss)) {
                return VistaRpc.RpcResponse.single("EC DSSCATCHECK", "1");
            }
        }
        return VistaRpc.RpcResponse.single("EC DSSCATCHECK", "0");
    }

    private VistaRpc.RpcResponse getBatProcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String loc = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String unt = VistaGlobalStore.pieceOf(ecary, "^", 2);
        String cat = VistaGlobalStore.pieceOf(ecary, "^", 3);
        String px = VistaGlobalStore.pieceOf(ecary, "^", 4);
        if (loc.isEmpty() || unt.isEmpty() || cat.isEmpty() || px.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC GETBATPROCS", List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("OR10098")) {
            String node = store.get("OR10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String nloc = VistaGlobalStore.pieceOf(node, "^", 1);
            String nunt = VistaGlobalStore.pieceOf(node, "^", 2);
            String ncat = VistaGlobalStore.pieceOf(node, "^", 3);
            String npx = VistaGlobalStore.pieceOf(node, "^", 4);
            if (!loc.equals(nloc) || !unt.equals(nunt) || !cat.equals(ncat) || !px.equals(npx)) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node, "^", 5);
            String pxdt = VistaGlobalStore.pieceOf(node, "^", 6);
            String pname = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1);
            lines.add(ien + "^" + pname + "^" + pxdt + "^" + dfn);
        }
        return VistaRpc.RpcResponse.array("EC GETBATPROCS", lines);
    }

    private VistaRpc.RpcResponse getCptLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cptstr = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (cptstr.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC GETCPTLST", List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.searchByNamePrefix("DIC42", cptstr, 50)) {
            String node = store.get("DIC42", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(node, "^", 1);
            String name = VistaGlobalStore.pieceOf(node, "^", 2);
            lines.add(ien + "^" + code + "^" + name);
        }
        return VistaRpc.RpcResponse.array("EC GETCPTLST", lines);
    }

    private VistaRpc.RpcResponse getDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String dtstr = VistaGlobalStore.pieceOf(ecary, "^", 1);
        if (dtstr.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC GETDATE", "");
        }
        String fm = dtstr.replaceAll("[^0-9]", "");
        if (fm.length() < 7) {
            return VistaRpc.RpcResponse.single("EC GETDATE", "0^Invalid Date/Time");
        }
        String ext = VistaGlobalStore.formatFmDate(fm);
        return VistaRpc.RpcResponse.single("EC GETDATE", fm + "^" + ext);
    }

    private VistaRpc.RpcResponse getDssUnitUsrs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String unt = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (unt.isEmpty()) {
            return VistaRpc.RpcResponse.array("EC GETDSSUNITUSRS", List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String duz : store.orderIens("VA200")) {
            if (!store.exists("VA200", duz)) {
                continue;
            }
            String node = store.get("VA200", duz, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            lines.add(name + "^" + duz);
        }
        return VistaRpc.RpcResponse.array("EC GETDSSUNITUSRS", lines);
    }

    private VistaRpc.RpcResponse getEcsDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ien.isEmpty() || !store.exists("SC", ien)) {
            return VistaRpc.RpcResponse.single("EC GETECSDETAIL", "");
        }
        String node = store.get("SC", ien, "0");
        String key = VistaGlobalStore.pieceOf(node, "^", 1);
        String act = VistaGlobalStore.pieceOf(node, "^", 2);
        String stat = act.isEmpty() ? "Y" : "N";
        String pro = store.get("SC", ien, "PRO");
        String syn = VistaGlobalStore.pieceOf(pro, "^", 2);
        String vol = VistaGlobalStore.pieceOf(pro, "^", 3);
        String cln = VistaGlobalStore.pieceOf(pro, "^", 4);
        String reason = VistaGlobalStore.pieceOf(pro, "^", 5);
        String spce = VistaGlobalStore.pieceOf(node, "-", 2);
        String dssNode = store.get("DIC49", spce, "0");
        String sendPce = VistaGlobalStore.pieceOf(dssNode, "^", 14);
        String spceFlag = "A".equals(sendPce) ? "1" : "0";
        String str = ien + "^" + key + "^" + syn + "^" + vol + "^" + cln + "^" + reason + "^" + stat + "^" + spceFlag;
        return VistaRpc.RpcResponse.single("EC GETECSDETAIL", str);
    }

    private VistaRpc.RpcResponse getNatPx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String ecpx = VistaGlobalStore.pieceOf(ecary, "^", 1);
        String stat = VistaGlobalStore.pieceOf(ecary, "^", 2);
        if (ecpx.isEmpty()) {
            ecpx = "L";
        }
        if (stat.isEmpty()) {
            stat = "A";
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String act = VistaGlobalStore.pieceOf(node, "^", 3);
            String cpt = VistaGlobalStore.pieceOf(node, "^", 5);
            boolean active = act.isEmpty();
            if ("A".equals(stat) && !active) {
                continue;
            }
            if ("I".equals(stat) && active) {
                continue;
            }
            String cptCode = "";
            String cptName = "";
            if (!cpt.isEmpty()) {
                String cptNode = store.get("DIC42", cpt, "0");
                cptCode = VistaGlobalStore.pieceOf(cptNode, "^", 1);
                cptName = VistaGlobalStore.pieceOf(cptNode, "^", 2);
            }
            lines.add(ien + "^" + name + "^" + act + "^" + cpt + "^" + cptCode + "^" + cptName);
        }
        return VistaRpc.RpcResponse.array("EC GETNATPX", lines);
    }

    private VistaRpc.RpcResponse getPatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = req.arg(0);
        if (patch.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC GETPATCH", "");
        }
        String installed = store.get("XTV898951", patch, "0");
        return VistaRpc.RpcResponse.single("EC GETPATCH", (installed != null && !installed.isEmpty()) ? "1" : "0");
    }

    private VistaRpc.RpcResponse getPatClaStat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(ecary, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("EC GETPATCLASTAT", "");
        }
        String node = store.get("DPT", dfn, "0");
        String patStat = "O";
        if (node != null && !node.isEmpty()) {
            String inout = VistaGlobalStore.pieceOf(node, "^", 6);
            if ("I".equals(inout)) {
                patStat = "I";
            }
        }
        String scdat = ";;;";
        String result = patStat + "^" + "^^^^^^" + (scdat.isEmpty() ? "" : "~" + scdat);
        return VistaRpc.RpcResponse.single("EC GETPATCLASTAT", result);
    }

    // ---- helpers ----

    private String diqName(VistaGlobalStore store, String global, String ien) {
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        String node = store.get(global, ien, "0");
        if (node == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(node, "^", 1);
    }

    private String firstSubIen(VistaGlobalStore store, String global, String sub) {
        List<String> subs = store.getSubEntries(global, sub, "0");
        if (subs != null && !subs.isEmpty()) {
            return subs.get(0);
        }
        // fallback: try getSub with "0"
        String v = store.getSub(global, sub, "0", "0");
        if (v != null && !v.isEmpty()) {
            return VistaGlobalStore.pieceOf(v, "^", 1);
        }
        return "";
    }

    private static String fmtNum(double d) {
        if (d == Math.floor(d) && !Double.isInfinite(d)) {
            return String.valueOf((long) d);
        }
        return String.valueOf(d);
    }

    private static int compareNum(String a, String b) {
        if (a == null) {
            a = "";
        }
        if (b == null) {
            b = "";
        }
        try {
            double da = a.isEmpty() ? 0 : Double.parseDouble(a);
            double db = b.isEmpty() ? 0 : Double.parseDouble(b);
            return Double.compare(da, db);
        } catch (NumberFormatException e) {
            return a.compareTo(b);
        }
    }
}
