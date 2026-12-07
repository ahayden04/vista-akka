package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S18RpcService implements VistaRpcService {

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
                "ORWPT ENCTITL",
                "ORWPT GET FULL ICN",
                "ORWPT ID INFO",
                "ORWPT INPLOC",
                "ORWPT LEGACY",
                "ORWPT LIST ALL",
                "ORWPT SAVDFLT",
                "ORWPT SELCHK",
                "ORWPT TOP",
                "ORWPT1 PCDETAIL",
                "ORWPT1 PRCARE",
                "ORWPT16 ADMITLST",
                "ORWPT16 ID INFO",
                "ORWPT16 LIST ALL",
                "ORWPT16 PSCNVT",
                "ORWPT2 COVID",
                "ORWPT2 ID INFO",
                "ORWRA PRINT REPORT",
                "ORWRP LAB REPORT LISTS",
                "ORWRP PRINT LAB REMOTE",
                "ORWRP PRINT LAB REPORTS",
                "ORWRP PRINT REMOTE REPORT",
                "ORWRP PRINT REPORT",
                "ORWRP PRINT V REPORT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "ORWPT ENCTITL" -> enctitl(req, store);
            case "ORWPT GET FULL ICN" -> getFicn(req, store);
            case "ORWPT ID INFO" -> idInfo(req, store);
            case "ORWPT INPLOC" -> inpLoc(req, store);
            case "ORWPT LEGACY" -> legacy(req, store);
            case "ORWPT LIST ALL" -> listAll(req, store);
            case "ORWPT SAVDFLT" -> savDflt(req, store);
            case "ORWPT SELCHK" -> selChk(req, store);
            case "ORWPT TOP" -> top(req, store);
            case "ORWPT1 PCDETAIL" -> pcDetail(req, store);
            case "ORWPT1 PRCARE" -> prCare(req, store);
            case "ORWPT16 ADMITLST" -> admitLst(req, store);
            case "ORWPT16 ID INFO" -> idInfo16(req, store);
            case "ORWPT16 LIST ALL" -> listAll16(req, store);
            case "ORWPT16 PSCNVT" -> psCnvt(req, store);
            case "ORWPT2 COVID" -> covid(req, store);
            case "ORWPT2 ID INFO" -> idInfo2(req, store);
            case "ORWRA PRINT REPORT" -> printImaging(req, store);
            case "ORWRP LAB REPORT LISTS" -> labList(req, store);
            case "ORWRP PRINT LAB REMOTE" -> printLabRemote(req, store);
            case "ORWRP PRINT LAB REPORTS" -> printLabReports(req, store);
            case "ORWRP PRINT REMOTE REPORT" -> printRemoteReport(req, store);
            case "ORWRP PRINT REPORT" -> printReport(req, store);
            case "ORWRP PRINT V REPORT" -> printVReport(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse enctitl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(1);
        String prov = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Error: Patient identifier value is missing.");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Error: Patient not found in record.");
        }
        String locName = VistaGlobalStore.pieceOf(store.get("SC", loc, "0"), "^", 1);
        String locAbbr = VistaGlobalStore.pieceOf(store.get("SC", loc, "0"), "^", 2);
        String roomBed = store.get("DPT", dfn, ".101");
        String provName = store.get("VA200", prov, "0");
        String rec = locName + "^" + locAbbr + "^" + roomBed + "^" + provName;
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse getFicn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^UNKNOWN ERROR");
        }
        String icn = store.get("DPT", dfn, ".0901");
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^UNKNOWN ERROR");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), icn);
    }

    private VistaRpc.RpcResponse idInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("DPT", dfn, "0");
        String x1 = store.get("DPT", dfn, ".1");
        String x101 = store.get("DPT", dfn, ".101");
        String ssn = VistaGlobalStore.pieceOf(x0, "^", 9);
        String dob = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(x0, "^", 3));
        String sex = VistaGlobalStore.pieceOf(x0, "^", 2);
        String vet = "N";
        String scPct = "";
        String ward = VistaGlobalStore.pieceOf(x1, "^", 1);
        String rmBed = VistaGlobalStore.pieceOf(x101, "^", 1);
        String name = VistaGlobalStore.pieceOf(x0, "^", 1);
        String att = store.get("DPT", dfn, ".1041");
        if (att != null && !att.isEmpty()) {
            att = store.get("VA200", att, "0");
        }
        String rec = ssn + "^" + dob + "^" + sex + "^" + vet + "^" + scPct + "^"
                + ward + "^" + rmBed + "^" + name + "^" + "" + "^" + (att == null ? "" : att);
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse inpLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rec = "0";
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), rec);
        }
        String x = store.get("DPT", dfn, ".102");
        if (x != null && !x.isEmpty()) {
            String ward = VistaGlobalStore.pieceOf(store.get("DGPM", x, "0"), "^", 6);
            if (!ward.isEmpty()) {
                String wardIen = ward;
                String locIen = store.get("DIC42", wardIen, "44");
                String wardName = VistaGlobalStore.pieceOf(store.get("DIC42", wardIen, "0"), "^", 1);
                String wardAbbr = VistaGlobalStore.pieceOf(store.get("DIC42", wardIen, "0"), "^", 3);
                rec = (locIen == null ? "" : locIen) + "^" + wardName + "^" + wardAbbr;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse legacy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse listAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int direction = "1".equals(dir) ? -1 : 1;
        String prefix = VistaGlobalStore.pieceOf(from, "^", 2);
        if (prefix.isEmpty()) {
            prefix = from;
        }
        List<String> names = store.searchByNamePrefix("DPT", prefix, 44);
        List<String> out = new ArrayList<>();
        for (String name : names) {
            String ien = store.get("DPT", name, ".01");
            if (ien == null) {
                ien = name;
            }
            out.add(ien + "^" + name + "^^^^^" + name);
        }
        if (direction < 0) {
            java.util.Collections.reverse(out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse savDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse selChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String sens = store.get("DPT", dfn, ".1011");
        return VistaRpc.RpcResponse.single(req.rpcName(), (sens != null && !sens.isEmpty()) ? "1" : "0");
    }

    private VistaRpc.RpcResponse top(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = store.get("XTV898951", duz, "DPT");
        if (ien != null && !ien.isEmpty()) {
            String name = VistaGlobalStore.pieceOf(store.get("DPT", ien, "0"), "^", 1);
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pcDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            out.add("No Primary Care Team Assigned.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String team = store.get("DPT", dfn, ".1042");
        if (team != null && !team.isEmpty()) {
            out.add("        Primary Care Team:  " + team);
        } else {
            out.add("No Primary Care Team Assigned.");
        }
        out.add(" ");
        String prov = store.get("DPT", dfn, ".1043");
        if (prov != null && !prov.isEmpty()) {
            out.add("    Primary Care Provider:  " + prov);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse prCare(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^^^^^");
        }
        String pct = store.get("DPT", dfn, ".1042");
        String pcp = store.get("DPT", dfn, ".1043");
        String att = store.get("DPT", dfn, ".1041");
        if (att != null && !att.isEmpty()) {
            att = VistaGlobalStore.pieceOf(store.get("VA200", att, "0"), "^", 1);
        }
        String ass = "";
        String mhtc = "";
        String inprov = store.get("DPT", dfn, ".104");
        if (inprov != null && !inprov.isEmpty()) {
            inprov = VistaGlobalStore.pieceOf(store.get("VA200", inprov, "0"), "^", 1);
        }
        String val = nz(pct) + "^" + nz(pcp) + "^" + nz(att) + "^" + nz(ass) + "^" + nz(mhtc) + "^" + nz(inprov);
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse admitLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> moves = store.orderIens("DGPM");
        int count = 0;
        for (String mov : moves) {
            if (count >= 44) {
                break;
            }
            String x0 = store.get("DGPM", mov, "0");
            String mdfn = VistaGlobalStore.pieceOf(x0, "^", 1);
            if (!dfn.equals(mdfn)) {
                continue;
            }
            String mtime = VistaGlobalStore.pieceOf(x0, "^", 1);
            String xtime = VistaGlobalStore.formatFmDate(mtime);
            String xtyp = VistaGlobalStore.pieceOf(store.get("DG4051", VistaGlobalStore.pieceOf(x0, "^", 4), "0"), "^", 1);
            String xloc = VistaGlobalStore.pieceOf(store.get("DIC42", VistaGlobalStore.pieceOf(x0, "^", 6), "0"), "^", 1);
            String hloc = store.get("DIC42", VistaGlobalStore.pieceOf(x0, "^", 6), "44");
            out.add(mtime + "^" + nz(hloc) + "^" + xtime + "^" + nz(xtyp) + "^TO: " + nz(xloc));
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse idInfo16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String or0 = store.get("DPT", dfn, "0");
        String or36 = store.get("DPT", dfn, ".36");
        String or1 = store.get("DPT", dfn, ".1");
        String or101 = store.get("DPT", dfn, ".101");
        String pid = VistaGlobalStore.pieceOf(or36, "^", 3);
        String dob = VistaGlobalStore.pieceOf(or0, "^", 3);
        String sex = VistaGlobalStore.pieceOf(or0, "^", 2);
        String ward = VistaGlobalStore.pieceOf(or1, "^", 1);
        String rmBed = VistaGlobalStore.pieceOf(or101, "^", 1);
        String name = VistaGlobalStore.pieceOf(or0, "^", 1);
        String ory = pid + "^" + dob + "^^" + sex + "^^" + ward + "^" + rmBed + "^" + name;
        return VistaRpc.RpcResponse.single(req.rpcName(), ory);
    }

    private VistaRpc.RpcResponse listAll16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dir = req.arg(0);
        String from = req.arg(1);
        int direction = "1".equals(dir) ? -1 : 1;
        List<String> names = store.searchByNamePrefix("DPT", from, 44);
        List<String> out = new ArrayList<>();
        for (String name : names) {
            String ien = store.get("DPT", name, ".01");
            if (ien == null) {
                ien = name;
            }
            out.add(ien + "^" + name);
        }
        if (direction < 0) {
            java.util.Collections.reverse(out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse psCnvt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse covid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Reminder definition is defined");
        }
        String status = store.get("DPT", dfn, ".2019");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Reminder definition is defined");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), status);
    }

    private VistaRpc.RpcResponse idInfo2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^^^");
        }
        String inprov = store.get("DPT", dfn, ".104");
        if (inprov != null && !inprov.isEmpty()) {
            inprov = VistaGlobalStore.pieceOf(store.get("VA200", inprov, "0"), "^", 1);
        }
        String pcp = store.get("DPT", dfn, ".1043");
        String lastLoc = store.get("DPT", dfn, ".103");
        String lastVisit = store.get("DPT", dfn, ".1041");
        String rec = nz(inprov) + "^" + nz(pcp) + "^" + nz(lastLoc) + "^" + nz(lastVisit);
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse printImaging(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String examId = req.arg(2);
        if (device.isEmpty() || dfn.isEmpty() || examId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private VistaRpc.RpcResponse labList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[LAB REPORT LIST]");
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String x0 = store.get("ORD10143", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            if ("L".equals(VistaGlobalStore.pieceOf(x0, "^", 12))) {
                continue;
            }
            String head = VistaGlobalStore.pieceOf(x0, "^", 1);
            String x2 = store.get("ORD10143", ien, "2");
            String x2p3 = VistaGlobalStore.pieceOf(x2, "^", 3);
            if (!x2p3.isEmpty()) {
                head = x2p3;
            }
            String rpc = store.get("ORD10143", ien, "13");
            String line = VistaGlobalStore.pieceOf(x0, "^", 2) + "^" + head + "^"
                    + VistaGlobalStore.pieceOf(x0, "^", 3) + "^" + VistaGlobalStore.pieceOf(x0, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(x0, "^", 7) + "^" + nz(rpc) + "^" + ien;
            out.add(line);
        }
        out.add("$$END");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse printLabRemote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String rptId = req.arg(2);
        if (device.isEmpty() || dfn.isEmpty() || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private VistaRpc.RpcResponse printLabReports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String rptId = req.arg(2);
        if (device.isEmpty() || dfn.isEmpty() || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private VistaRpc.RpcResponse printRemoteReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String rptId = req.arg(2);
        if (device.isEmpty() || dfn.isEmpty() || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private VistaRpc.RpcResponse printReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String rptId = req.arg(2);
        if (device.isEmpty() || dfn.isEmpty() || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private VistaRpc.RpcResponse printVReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String device = req.arg(0);
        String dfn = req.arg(1);
        String header = req.arg(2);
        String report = req.arg(3);
        if (device.isEmpty() || dfn.isEmpty() || header.isEmpty() || report.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^Task Rejected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report queued. (Task #1)");
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}