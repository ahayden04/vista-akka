package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S17RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDEC ELIGIBILITY",
                "SDEC EP CPT",
                "SDEC EP DIAGNOSIS",
                "SDEC EP PROVIDER",
                "SDEC EP STOP CODE",
                "SDEC GETPRER",
                "SDEC GETWLIEN",
                "SDEC SPACEBAR VVS PRO",
                "SDECRMG RECCNT",
                "SDOE FIND FIRST ENCOUNTER",
                "SDOE FIND FIRST STANDALONE",
                "SDOE FIND LAST STANDALONE",
                "SDOE LIST ENCOUNTERS FOR DATES",
                "SDOE LIST ENCOUNTERS FOR PAT",
                "SDOE PARSE GENERAL DATA",
                "SC BLD PAT LIST",
                "SC CHANGE HISTORY OK",
                "SC FILE ALL PAT POS ASGN",
                "SC FILE ALL PAT TM ASGN",
                "SC FILE PAT POS ASGN",
                "SC FILE PAT TM ASGN",
                "SC GLOBAL NODE",
                "SC GLOBAL NODE COUNT",
                "SC KEY CHECK"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDEC ELIGIBILITY" -> eligibility(req, store);
            case "SDEC EP CPT" -> epCpt(req, store);
            case "SDEC EP DIAGNOSIS" -> epDiagnosis(req, store);
            case "SDEC EP PROVIDER" -> epProvider(req, store);
            case "SDEC EP STOP CODE" -> epStopCode(req, store);
            case "SDEC GETPRER" -> getPrer(req, store);
            case "SDEC GETWLIEN" -> getWlien(req, store);
            case "SDEC SPACEBAR VVS PRO" -> spacebarPro(req, store);
            case "SDECRMG RECCNT" -> recCnt(req, store);
            case "SDOE FIND FIRST ENCOUNTER" -> findFirstEncounter(req, store);
            case "SDOE FIND FIRST STANDALONE" -> findFirstStandalone(req, store);
            case "SDOE FIND LAST STANDALONE" -> findLastStandalone(req, store);
            case "SDOE LIST ENCOUNTERS FOR DATES" -> listEncountersDates(req, store);
            case "SDOE LIST ENCOUNTERS FOR PAT" -> listEncountersPat(req, store);
            case "SDOE PARSE GENERAL DATA" -> parseGeneralData(req, store);
            case "SC BLD PAT LIST" -> bldPatList(req, store);
            case "SC CHANGE HISTORY OK" -> changeHistoryOk(req, store);
            case "SC FILE ALL PAT POS ASGN" -> fileAllPatPos(req, store);
            case "SC FILE ALL PAT TM ASGN" -> fileAllPatTm(req, store);
            case "SC FILE PAT POS ASGN" -> filePatPos(req, store);
            case "SC FILE PAT TM ASGN" -> filePatTm(req, store);
            case "SC GLOBAL NODE" -> globalNode(req, store);
            case "SC GLOBAL NODE COUNT" -> globalNodeCount(req, store);
            case "SC KEY CHECK" -> keyCheck(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse eligibility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        StringBuilder rrn = new StringBuilder();
        List<String> elig = store.orderIens("DIC8");
        for (String elgn : elig) {
            if (elgn.isEmpty() || "B".equals(elgn)) {
                continue;
            }
            String nm = store.piece("DIC8", elgn, "0", 1);
            if (nm == null || nm.isEmpty()) {
                continue;
            }
            String mecn = store.piece("DIC8", elgn, "0", 9);
            if (mecn == null || mecn.isEmpty() || "0".equals(mecn)) {
                continue;
            }
            String nm2 = store.piece("DIC8.1", mecn, "0", 1);
            if (nm2 == null || nm2.isEmpty()) {
                continue;
            }
            String vet = store.piece("DIC8.1", mecn, "0", 5);
            String vet1 = "Y".equals(vet) ? "VETERAN" : "N".equals(vet) ? "NON-VETERAN" : "";
            rrn.append(":").append(elgn).append("^").append(nm).append("^")
                    .append(nm2).append("^").append(vet1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rrn.toString());
    }

    private VistaRpc.RpcResponse epCpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String app = req.arg(1);
        if (dfn.isEmpty() || app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String appt = stripZeros(app);
        String enn = store.piece("DPT", dfn, "S", 20);
        if (enn == null || enn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String enc = store.get("SCE", enn, "0");
        if (enc == null || enc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String cpt = VistaGlobalStore.pieceOf(enc, "^", 1);
        String qty = VistaGlobalStore.pieceOf(enc, "^", 16);
        String pnar = VistaGlobalStore.pieceOf(enc, "^", 4);
        StringBuilder rec = new StringBuilder();
        rec.append("^").append(cpt).append(" ").append(qty).append(" ").append(pnar);
        return VistaRpc.RpcResponse.single(req.rpcName(), rec.toString());
    }

    private VistaRpc.RpcResponse epDiagnosis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String app = req.arg(1);
        if (dfn.isEmpty() || app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String appt = stripZeros(app);
        String enumv = store.piece("DPT", dfn, "S", 20);
        if (enumv == null || enumv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String enc = store.get("SCE", enumv, "0");
        if (enc == null || enc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String icdn = VistaGlobalStore.pieceOf(enc, "^", 2);
        if (icdn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.get("ICD9", icdn, "0");
        String nm = name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 1);
        String cnt = store.piece("ICD9", icdn, "67", 3);
        String cnt1 = "";
        if (cnt != null && !cnt.isEmpty()) {
            cnt1 = store.piece("ICD9", icdn, "67," + cnt, 2);
        }
        String ren = nm + " " + (cnt1 == null ? "" : cnt1) + "^";
        return VistaRpc.RpcResponse.single(req.rpcName(), ren);
    }

    private VistaRpc.RpcResponse epProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String appt = req.arg(1);
        if (dfn.isEmpty() || appt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String app = stripZeros(appt);
        String en = store.piece("DPT", dfn, "S", 20);
        if (en == null || en.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String enc = store.get("SCE", en, "0");
        if (enc == null || enc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String prov = VistaGlobalStore.pieceOf(enc, "^", 5);
        if (prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.get("DIC", prov, "0");
        String nm = name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 1);
        String ret = nm.isEmpty() ? "" : nm + "^";
        return VistaRpc.RpcResponse.single(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse epStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String app = req.arg(1);
        if (dfn.isEmpty() || app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String appt = stripZeros(app);
        String enu = store.piece("DPT", dfn, "S", 20);
        if (enu == null || enu.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String lnum = store.piece("SCE", enu, "0", 4);
        if (lnum == null || lnum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String snum = store.piece("SC", lnum, "0", 8);
        String snam = store.get("SC", lnum, "0");
        String snamv = snam == null ? "" : VistaGlobalStore.pieceOf(snam, "^", 8);
        String amis = "";
        if (snum != null && !snum.isEmpty()) {
            String a = store.get("DIC40.7", snum, "0");
            amis = a == null ? "" : VistaGlobalStore.pieceOf(a, "^", 1);
        }
        String snum1 = store.piece("SC", lnum, "0", 2503);
        String snam1 = VistaGlobalStore.pieceOf(snam == null ? "" : snam, "^", 2503);
        String amis1 = "";
        if (snum1 != null && !snum1.isEmpty()) {
            String a = store.get("DIC40.7", snum1, "0");
            amis1 = a == null ? "" : VistaGlobalStore.pieceOf(a, "^", 1);
        }
        String rtu = amis + " " + snamv + "^" + amis1 + " " + snam1 + "^";
        return VistaRpc.RpcResponse.single(req.rpcName(), rtu);
    }

    private VistaRpc.RpcResponse getPrer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String ien = stripZeros(arien);
        String zero = store.treeGet("SDEC", "409.85", ien, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid SDEC APPT REQUEST id " + arien);
        }
        StringBuilder ret = new StringBuilder();
        String cc = "";
        while (!(cc = store.treeOrder("SDEC", 1, "409.85", ien, "8", cc)).isEmpty()) {
            String pr = store.treePiece("SDEC", 1, "409.85", ien, "8", cc, "0");
            if (pr == null || pr.isEmpty()) {
                continue;
            }
            if (ret.length() > 0) {
                ret.append("^");
            }
            ret.append(pr);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ret.toString());
    }

    private VistaRpc.RpcResponse getWlien(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptien = req.arg(0);
        if (apptien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = stripZeros(apptien);
        String wl = store.get("SDEC40984", ien, "0");
        if (wl == null || wl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String wlien = VistaGlobalStore.pieceOf(wl, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), wlien);
    }

    private VistaRpc.RpcResponse spacebarPro(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String pro = store.get("TMP", duz, "SDECPROIEN");
        return VistaRpc.RpcResponse.single(req.rpcName(), pro == null ? "" : pro);
    }

    private VistaRpc.RpcResponse recCnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cnt = store.get("TMP", "SDECIDX", "COUNT");
        return VistaRpc.RpcResponse.single(req.rpcName(), cnt == null ? "" : cnt);
    }

    private VistaRpc.RpcResponse findFirstEncounter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        String flags = req.arg(3);
        String result = exoe(store, dfn, beg, end, flags, false);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse findFirstStandalone(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        String flags = req.arg(3);
        String result = exoe(store, dfn, beg, end, flags, true);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse findLastStandalone(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String flags = req.arg(2);
        String result = getLast(store, dfn, beg, flags);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse listEncountersDates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String beg = req.arg(0);
        String end = req.arg(1);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SDOE40968");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String dt = store.piece("SDOE40968", ien, "0", 2);
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            if (!beg.isEmpty() && dt.compareTo(beg) < 0) {
                continue;
            }
            if (!end.isEmpty() && dt.compareTo(end) > 0) {
                continue;
            }
            lines.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse listEncountersPat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("SDOE40968");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String pat = store.piece("SDOE40968", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String dt = store.piece("SDOE40968", ien, "0", 2);
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            if (!beg.isEmpty() && dt.compareTo(beg) < 0) {
                continue;
            }
            if (!end.isEmpty() && dt.compareTo(end) > 0) {
                continue;
            }
            lines.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse parseGeneralData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String fmt = req.arg(1);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] fields = data.split("\\^", -1);
        String[] fmts = fmt == null ? new String[0] : fmt.split("\\^", -1);
        for (int i = 0; i < fields.length; i++) {
            String label = i < fmts.length ? fmts[i] : String.valueOf(i + 1);
            lines.add(label + "^" + fields[i]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse bldPatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String scval = req.arg(0);
        if (scval == null || scval.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (scval.contains("Start")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String scdfn = VistaGlobalStore.pieceOf(scval, "^", 2);
        if (scdfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse changeHistoryOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String file = VistaGlobalStore.pieceOf(sc, "^", 1);
        String ien = VistaGlobalStore.pieceOf(sc, "^", 2);
        String date = VistaGlobalStore.pieceOf(sc, "^", 3);
        if (file.isEmpty() || ien.isEmpty() || date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fileAllPatPos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String pos = VistaGlobalStore.pieceOf(sc, "^", 1);
        if (pos.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1", "0"));
    }

    private VistaRpc.RpcResponse fileAllPatTm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String team = VistaGlobalStore.pieceOf(sc, "^", 1);
        if (team.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1", "0"));
    }

    private VistaRpc.RpcResponse filePatPos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String pos = VistaGlobalStore.pieceOf(sc, "^", 1);
        if (pos.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1", "0"));
    }

    private VistaRpc.RpcResponse filePatTm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String team = VistaGlobalStore.pieceOf(sc, "^", 1);
        if (team.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1", "0"));
    }

    private VistaRpc.RpcResponse globalNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String root = req.arg(0);
        if (root == null || root.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{{0}}");
        }
        String val = store.get(root, "", "");
        if (val == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{{0}}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse globalNodeCount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        if (sc == null || sc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = VistaGlobalStore.pieceOf(sc, "^", 1);
        String xref = VistaGlobalStore.pieceOf(sc, "^", 2);
        String val = VistaGlobalStore.pieceOf(sc, "^", 3);
        if (node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (xref.isEmpty()) {
            xref = "B";
        }
        List<String> iens = store.orderIens(node);
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x = store.get(node, ien, xref);
            if (x == null) {
                continue;
            }
            if (val.isEmpty() || x.contains(val)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse keyCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String key = req.arg(0);
        String duz = req.duz();
        if (key == null || key.isEmpty() || duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean has = store.exists("XUSEC", key) && store.get("XUSEC", key, duz) != null;
        return VistaRpc.RpcResponse.single(req.rpcName(), has ? "1" : "0");
    }

    private static String stripZeros(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        int i = 0;
        while (i < s.length() - 1 && s.charAt(i) == '0') {
            i++;
        }
        return s.substring(i);
    }

    private static boolean patOk(VistaGlobalStore store, String dfn) {
        if (dfn == null || dfn.isEmpty()) {
            return false;
        }
        String z = store.get("DPT", dfn, "0");
        return z != null && !z.isEmpty();
    }

    private static boolean rangeOk(String beg, String end) {
        if (beg == null || beg.isEmpty() || end == null || end.isEmpty()) {
            return false;
        }
        return beg.compareTo(end) <= 0;
    }

    private static String oe0(VistaGlobalStore store, String sdoe) {
        String x = store.get("SCE", sdoe, "0");
        if (x == null) {
            x = "";
        }
        if (!x.isEmpty()) {
            String[] parts = x.split("\\^", -1);
            if (parts.length >= 9) {
                parts[8] = "";
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < parts.length; i++) {
                    if (i > 0) {
                        sb.append("^");
                    }
                    sb.append(parts[i]);
                }
                x = sb.toString();
            }
        }
        return x;
    }

    private static String exoe(VistaGlobalStore store, String dfn, String beg, String end, String flags, boolean standalone) {
        if (!patOk(store, dfn)) {
            return "";
        }
        if (!rangeOk(beg, end)) {
            return "";
        }
        String sde = end;
        if (!end.contains(".")) {
            sde = end + ".24";
        }
        String sdt = subtractFm(beg, 0.000001);
        List<String> dates = store.getSubEntries("SCE", "ADFN", dfn);
        for (String dt : dates) {
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            if (dt.compareTo(sdt) <= 0) {
                continue;
            }
            if (dt.compareTo(sde) > 0) {
                break;
            }
            List<String> sdoes = store.getSubEntries("SCE", "ADFN", dfn + "," + dt);
            for (String sdoe : sdoes) {
                if (sdoe == null || sdoe.isEmpty()) {
                    continue;
                }
                String x = oe0(store, sdoe);
                String p7 = VistaGlobalStore.pieceOf(x, "^", 7);
                if (flags != null && flags.contains("C") && p7.isEmpty()) {
                    continue;
                }
                if (standalone) {
                    String p6 = VistaGlobalStore.pieceOf(x, "^", 6);
                    if (!p6.isEmpty()) {
                        continue;
                    }
                    String p8 = VistaGlobalStore.pieceOf(x, "^", 8);
                    if (!"2".equals(p8)) {
                        continue;
                    }
                }
                return sdoe;
            }
        }
        return "";
    }

    private static String getLast(VistaGlobalStore store, String dfn, String beg, String flags) {
        String end = "9999999";
        if (!patOk(store, dfn)) {
            return "";
        }
        if (!rangeOk(beg, end)) {
            return "";
        }
        List<String> dates = store.getSubEntries("SCE", "ADFN", dfn);
        for (int i = dates.size() - 1; i >= 0; i--) {
            String dt = dates.get(i);
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            if (dt.compareTo(beg) < 0) {
                break;
            }
            List<String> sdoes = store.getSubEntries("SCE", "ADFN", dfn + "," + dt);
            for (int j = sdoes.size() - 1; j >= 0; j--) {
                String sdoe = sdoes.get(j);
                if (sdoe == null || sdoe.isEmpty()) {
                    continue;
                }
                String x = oe0(store, sdoe);
                String p7 = VistaGlobalStore.pieceOf(x, "^", 7);
                if (flags != null && flags.contains("C") && p7.isEmpty()) {
                    continue;
                }
                String p6 = VistaGlobalStore.pieceOf(x, "^", 6);
                if (!p6.isEmpty()) {
                    continue;
                }
                String p8 = VistaGlobalStore.pieceOf(x, "^", 8);
                if (!"2".equals(p8)) {
                    continue;
                }
                return sdoe;
            }
        }
        return "";
    }

    private static String subtractFm(String fm, double delta) {
        try {
            double v = Double.parseDouble(fm);
            double r = v - delta;
            if (r == Math.floor(r)) {
                return String.valueOf((long) r);
            }
            return String.valueOf(r);
        } catch (NumberFormatException e) {
            return fm;
        }
    }
}
