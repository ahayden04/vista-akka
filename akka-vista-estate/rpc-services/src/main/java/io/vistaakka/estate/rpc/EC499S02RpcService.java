package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class EC499S02RpcService implements VistaRpcService {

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
            "EC GETPATELIG",
            "EC GETPATINFO",
            "EC GETPATPROCS",
            "EC GETPXLST",
            "EC GETPXMODIFIER",
            "EC GETPXREASON",
            "EC GETSCNHELP",
            "EC GETVERSION",
            "EC REPORTS",
            "EC GETCAT",
            "EC GETPRBLST",
            "EC VALIDATE SPREADSHEET DATA",
            "EC DELETE FILE ENTRY",
            "EC DELETE TEST PATIENT DATA",
            "EC GETDSSECS",
            "EC GETECSCATS",
            "EC GETECSPROCS",
            "EC GETENCDXS",
            "EC GETIEN",
            "EC GETLIST",
            "EC GETPRODEFS",
            "EC GETUSRDSSUNIT"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "EC GETPATELIG" -> getPatElig(req, store);
            case "EC GETPATINFO" -> getPatInfo(req, store);
            case "EC GETPATPROCS" -> getPatProcs(req, store);
            case "EC GETPXLST" -> getPxLst(req, store);
            case "EC GETPXMODIFIER" -> getPxModifier(req, store);
            case "EC GETPXREASON" -> getPxReason(req, store);
            case "EC GETSCNHELP" -> getScnHelp(req, store);
            case "EC GETVERSION" -> getVersion(req, store);
            case "EC REPORTS" -> reports(req, store);
            case "EC GETCAT" -> getCat(req, store);
            case "EC GETPRBLST" -> getPrbLst(req, store);
            case "EC VALIDATE SPREADSHEET DATA" -> validateSpreadsheet(req, store);
            case "EC DELETE FILE ENTRY" -> deleteFileEntry(req, store);
            case "EC DELETE TEST PATIENT DATA" -> deleteTestPatientData(req, store);
            case "EC GETDSSECS" -> getDssEcs(req, store);
            case "EC GETECSCATS" -> getEcsCats(req, store);
            case "EC GETECSPROCS" -> getEcsProcs(req, store);
            case "EC GETENCDXS" -> getEncDxs(req, store);
            case "EC GETIEN" -> getIen(req, store);
            case "EC GETLIST" -> getList(req, store);
            case "EC GETPRODEFS" -> getProDefs(req, store);
            case "EC GETUSRDSSUNIT" -> getUsrDssUnit(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getPatElig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String primary = store.get("VA200", dfn, "1");
        if (primary == null || primary.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^" + primary);
        List<String> iens = store.orderIens("VA200");
        for (String sub : iens) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            String val = store.get("VA200", dfn, sub);
            if (val != null && !val.isEmpty()) {
                out.add("0^" + val);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPatInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecIen = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecTyp = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (ecIen.isEmpty() || !store.exists("SC", ecIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String node = store.get("SC", ecIen, ecTyp);
        if (node != null && !node.isEmpty()) {
            out.add(node);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPatProcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecLoc = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecPat = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        String ecUnt = VistaGlobalStore.pieceOf(req.arg(0), "^", 3);
        if (ecLoc.isEmpty() || ecPat.isEmpty() || ecUnt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (ecPat.equals(VistaGlobalStore.pieceOf(node, "^", 1))
                && ecLoc.equals(VistaGlobalStore.pieceOf(node, "^", 2))
                && ecUnt.equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPxLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pxStr = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (pxStr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String search = pxStr;
        String file = "DIC4";
        if (pxStr.startsWith("A.")) {
            file = "DIC4";
            search = pxStr.substring(2);
        } else if (pxStr.startsWith("B.")) {
            file = "DIC42";
            search = pxStr.substring(2);
        }
        List<String> matches = store.searchByNamePrefix(file, search, 44);
        for (String ien : matches) {
            String name = store.get(file, ien, "0");
            if (name != null && !name.isEmpty()) {
                out.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPxModifier(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecCpt = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecCpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            String node = store.get("DIC49", ien, "0");
            if (node != null && !node.isEmpty()) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPxReason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecScr = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (ecScr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC42")) {
            String node = store.get("DIC42", ien, "0");
            if (node != null && !node.isEmpty()) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getScnHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hlpda = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (hlpda.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> matches = store.searchByNamePrefix("DIC4", hlpda, 1);
        if (!matches.isEmpty()) {
            String ien = matches.get(0);
            String text = store.get("DIC4", ien, "1");
            if (text != null && !text.isEmpty()) {
                out.add(text);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String opt = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (opt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String minVer = "2.13.0.0";
        List<String> matches = store.searchByNamePrefix("DIC4", opt, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = matches.get(0);
        String node = store.get("DIC4", ien, "0");
        String ver = "";
        if (node != null && !node.isEmpty()) {
            int idx = node.indexOf("version ");
            if (idx >= 0) {
                ver = node.substring(idx + 8).trim();
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ver + "^" + minVer);
    }

    private VistaRpc.RpcResponse reports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arg = req.arg(0);
        if (arg == null || arg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ecDev = VistaGlobalStore.pieceOf(arg, "^", 1);
        String ecPtyp = VistaGlobalStore.pieceOf(arg, "^", 3);
        List<String> out = new ArrayList<>();
        if (ecPtyp.isEmpty()) {
            out.add("0^Report type undefined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!"E".equals(ecPtyp) && ecDev.isEmpty()) {
            out.add("0^Device undefined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Report queued");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stat = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        if (stat.isEmpty()) {
            stat = "A";
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String inact = VistaGlobalStore.pieceOf(node, "^", 3);
            if ("A".equals(stat) && !inact.isEmpty()) {
                continue;
            }
            if ("I".equals(stat) && inact.isEmpty()) {
                continue;
            }
            String crdt = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 2));
            String indt = VistaGlobalStore.formatFmDate(inact);
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + crdt + "^" + indt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPrbLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String stat = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String node = store.get("GMR1208", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String pstat = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!stat.isEmpty() && !stat.equals(pstat)) {
                continue;
            }
            out.add(pstat + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                + VistaGlobalStore.pieceOf(node, "^", 4) + "^"
                + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 5)));
        }
        if (out.isEmpty()) {
            out.add("0^No Problem List found for Patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validateSpreadsheet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            out.add("0^No data received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] cols = data.split("\\^", -1);
        if (cols.length < 3) {
            out.add("0^Insufficient columns in row");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String recNum = cols[0];
        String ssn = cols.length > 2 ? cols[2] : "";
        if (ssn.isEmpty()) {
            out.add(recNum + "^SSN is required");
        }
        if (out.isEmpty()) {
            out.add(recNum + "^OK");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse deleteFileEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecFile = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ien = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        List<String> out = new ArrayList<>();
        if (ecFile.isEmpty()) {
            out.add("0^File Not defined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (ien.isEmpty()) {
            out.add("0^IEN Not defined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if ("720.3".equals(ecFile) || "724".equals(ecFile)) {
            out.add("1^Entry " + ien + " marked for deletion from file " + ecFile);
        } else {
            out.add("0^Deletion Not Available");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse deleteTestPatientData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mode = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        List<String> out = new ArrayList<>();
        if (mode.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if ("I".equals(mode)) {
            out.add("Test^network name undefined^First Time^^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if ("D".equals(mode)) {
            out.add("1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDssEcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecd = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (ecd.isEmpty() && ecl.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(node, "^", 2);
            String dss = VistaGlobalStore.pieceOf(node, "^", 3);
            if (!ecl.isEmpty() && !ecl.equals(loc)) {
                continue;
            }
            if (!ecd.isEmpty() && !ecd.equals(dss)) {
                continue;
            }
            out.add(ien + "^" + node);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getEcsCats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecd = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (ecl.isEmpty() || ecd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (ecl.equals(VistaGlobalStore.pieceOf(node, "^", 2))
                && ecd.equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getEcsProcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecd = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        String ecc = VistaGlobalStore.pieceOf(req.arg(0), "^", 3);
        if (ecl.isEmpty() || ecd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (!ecl.equals(VistaGlobalStore.pieceOf(node, "^", 2))
                || !ecd.equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
                continue;
            }
            if (!ecc.isEmpty() && !ecc.equals(VistaGlobalStore.pieceOf(node, "^", 4))) {
                continue;
            }
            out.add(ien + "^" + node);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getEncDxs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 3);
        String ec4 = VistaGlobalStore.pieceOf(req.arg(0), "^", 4);
        if (dfn.isEmpty() || ecl.isEmpty() || ec4.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))
                && ecl.equals(VistaGlobalStore.pieceOf(node, "^", 2))
                && ec4.equals(VistaGlobalStore.pieceOf(node, "^", 4))) {
                out.add("1^" + VistaGlobalStore.pieceOf(node, "^", 5));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fil = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String txt = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (fil.isEmpty() || txt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String global = switch (fil) {
            case "80" -> "DIC4";
            case "81" -> "DIC4";
            case "81.3" -> "DIC49";
            case "44" -> "DIC4";
            case "723" -> "DIC4";
            case "726" -> "SC";
            default -> "DIC4";
        };
        List<String> matches = store.searchByNamePrefix(global, txt, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
    }

    private VistaRpc.RpcResponse getList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecFil = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecStr = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (ecFil.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String numStr = VistaGlobalStore.pieceOf(req.arg(0), "^", 4);
        int num = 44;
        try {
            int n = Integer.parseInt(numStr);
            if (n > 0) {
                num = n;
            }
        } catch (NumberFormatException ignored) {
            num = 44;
        }
        String global = switch (ecFil) {
            case "80" -> "DIC4";
            case "81" -> "DIC4";
            case "81.3" -> "DIC49";
            case "44" -> "DIC4";
            case "723" -> "DIC4";
            case "726" -> "SC";
            default -> "DIC4";
        };
        List<String> matches = store.searchByNamePrefix(global, ecStr, num);
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String node = store.get(global, ien, "0");
            if (node != null && !node.isEmpty()) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getProDefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecd = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        String ecc = VistaGlobalStore.pieceOf(req.arg(0), "^", 3);
        if (ecl.isEmpty() || ecd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (ecc.isEmpty()) {
            ecc = "0";
        }
        String ecp = VistaGlobalStore.pieceOf(req.arg(0), "^", 4);
        String key = ecl + "-" + ecd + "-" + ecc + "-" + ecp;
        String asc = "";
        String ascNm = "";
        String medSp = "";
        String medSpNm = "";
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node != null && key.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                asc = VistaGlobalStore.pieceOf(store.get("SC", ien, "PRO"), "^", 4);
                break;
            }
        }
        String dssNode = store.get("SC", ecd, "0");
        if (dssNode != null && !dssNode.isEmpty()) {
            medSp = VistaGlobalStore.pieceOf(dssNode, "^", 3);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), asc + "^" + ascNm + "^" + medSp + "^" + medSpNm);
    }

    private VistaRpc.RpcResponse getUsrDssUnit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecl = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        String ecDuz = VistaGlobalStore.pieceOf(req.arg(0), "^", 2);
        if (ecl.isEmpty() && ecDuz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ecDust = VistaGlobalStore.pieceOf(req.arg(0), "^", 4);
        if (ecDust.isEmpty()) {
            ecDust = "B";
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String inact = VistaGlobalStore.pieceOf(node, "^", 3);
            if ("A".equals(ecDust) && !inact.isEmpty()) {
                continue;
            }
            if ("I".equals(ecDust) && inact.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^"
                + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                + VistaGlobalStore.pieceOf(node, "^", 4));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}