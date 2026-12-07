package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S39RpcService implements VistaRpcService {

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
                "ORWGRPC GETVIEWS",
                "ORWLR CUMULATIVE SECTION",
                "ORWLRR CHART",
                "ORWLRR GRID",
                "ORWLRR UTGD",
                "ORWLRR UTGR",
                "ORWORB KILL EXPIR OI ALERT",
                "ORWORB PROUSER",
                "ORWORDG IEN",
                "ORWORR RGET",
                "ORWPCE CPTREQD",
                "ORWPCE DIAG",
                "ORWPCE GET VISIT",
                "ORWPCE HASVISIT",
                "ORWPCE MH TEST AUTHORIZED",
                "ORWPCE SCSEL",
                "ORWPCE5 REPLCODE",
                "ORWPCE5 TAXCODES",
                "ORWPS1 REFILL",
                "ORWPT PTINQ",
                "ORWPT SHARE",
                "ORWPT16 GETVSIT",
                "ORWRP16 REPORT TEXT",
                "ORWRP2 HS FILE LOOKUP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWGRPC GETVIEWS" -> getViews(req, store);
            case "ORWLR CUMULATIVE SECTION" -> cumulativeSection(req, store);
            case "ORWLRR CHART" -> chart(req, store);
            case "ORWLRR GRID" -> grid(req, store);
            case "ORWLRR UTGD" -> utgd(req, store);
            case "ORWLRR UTGR" -> utgr(req, store);
            case "ORWORB KILL EXPIR OI ALERT" -> killExpirOiAlert(req, store);
            case "ORWORB PROUSER" -> proUser(req, store);
            case "ORWORDG IEN" -> ordgIen(req, store);
            case "ORWORR RGET" -> rget(req, store);
            case "ORWPCE CPTREQD" -> cptReqd(req, store);
            case "ORWPCE DIAG" -> diag(req, store);
            case "ORWPCE GET VISIT" -> getVisit(req, store);
            case "ORWPCE HASVISIT" -> hasVisit(req, store);
            case "ORWPCE MH TEST AUTHORIZED" -> mhAuthorized(req, store);
            case "ORWPCE SCSEL" -> scSel(req, store);
            case "ORWPCE5 REPLCODE" -> replCode(req, store);
            case "ORWPCE5 TAXCODES" -> taxCodes(req, store);
            case "ORWPS1 REFILL" -> refill(req, store);
            case "ORWPT PTINQ" -> ptInq(req, store);
            case "ORWPT SHARE" -> share(req, store);
            case "ORWPT16 GETVSIT" -> getVsit(req, store);
            case "ORWRP16 REPORT TEXT" -> reportText(req, store);
            case "ORWRP2 HS FILE LOOKUP" -> fileLookup(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getViews(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String name = store.get("ORD10143", ien, "0");
                if (name == null || name.isEmpty()) {
                    continue;
                }
                lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cumulativeSection(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rptId = req.arg(1);
        String section = req.arg(3);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        if (section != null && !section.isEmpty()) {
            lines.add("1^1");
            lines.add("SECTION: " + section);
        } else {
            lines.add("1^1");
            lines.add("CUMULATIVE REPORT " + (rptId == null ? "" : rptId) + " FOR DFN " + dfn);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse chart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date1 = req.arg(1);
        String date2 = req.arg(2);
        String spec = req.arg(3);
        String test = req.arg(4);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("CHART^" + dfn + "^" + VistaGlobalStore.formatFmDate(date1)
                + "^" + VistaGlobalStore.formatFmDate(date2)
                + "^" + (spec == null ? "" : spec)
                + "^" + (test == null ? "" : test));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse grid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date1 = req.arg(1);
        String date2 = req.arg(2);
        String spec = req.arg(3);
        String tests = req.arg(4);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("GRID^" + dfn + "^" + VistaGlobalStore.formatFmDate(date1)
                + "^" + VistaGlobalStore.formatFmDate(date2)
                + "^" + (spec == null ? "" : spec)
                + "^" + (tests == null ? "" : tests));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse utgd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tgrp = req.arg(0);
        if (tgrp == null || tgrp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "UTGD^" + tgrp);
    }

    private VistaRpc.RpcResponse utgr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tests = req.arg(0);
        String tgrp = req.arg(1);
        if (tgrp == null || tgrp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "UTGR^" + (tests == null ? "" : tests) + "^" + tgrp);
    }

    private VistaRpc.RpcResponse killExpirOiAlert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String nifn = req.arg(1);
        if (dfn == null || dfn.isEmpty() || nifn == null || nifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String alertDef = store.get("ORD10098", nifn, "0");
        String alertId = VistaGlobalStore.pieceOf(alertDef == null ? "" : alertDef, "^", 2);
        String ack = alertId + "," + dfn + "," + nifn;
        return VistaRpc.RpcResponse.single(req.rpcName(), "DELETED^" + ack);
    }

    private VistaRpc.RpcResponse proUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String startDate = req.arg(0);
        String stopDate = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("PROCESSED ALERTS");
        lines.add("FROM^" + VistaGlobalStore.formatFmDate(startDate));
        lines.add("THRU^" + VistaGlobalStore.formatFmDate(stopDate));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ordgIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> iens = store.orderIens("ORD10098");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String name = store.piece("ORD10098", ien, "0", 1);
                if (x.equalsIgnoreCase(name)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), ien);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse rget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String filter = req.arg(1);
        String groups = req.arg(2);
        String dtFrom = req.arg(3);
        String dtThru = req.arg(4);
        String event = req.arg(5);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("DFN^" + dfn);
        lines.add("FILTER^" + (filter == null ? "" : filter));
        lines.add("GROUPS^" + (groups == null ? "" : groups));
        lines.add("FROM^" + VistaGlobalStore.formatFmDate(dtFrom));
        lines.add("THRU^" + VistaGlobalStore.formatFmDate(dtThru));
        lines.add("EVENT^" + (event == null ? "" : event));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cptReqd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.piece("TIU8925", ien, "0", 11);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(Integer.parseInt(val.trim())));
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
    }

    private VistaRpc.RpcResponse diag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        String orDate = req.arg(1);
        String dfn = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("1");
        lines.add("CLINIC^" + clinic + "^DATE^" + VistaGlobalStore.formatFmDate(orDate)
                + "^DFN^" + (dfn == null ? "" : dfn));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        String vsitStr = req.arg(2);
        if (ien != null && !ien.isEmpty()) {
            String visit = store.piece("TIU8925", ien, "12", 7);
            if (visit != null && !visit.isEmpty() && !"0".equals(visit.trim())) {
                return VistaRpc.RpcResponse.single(req.rpcName(), visit);
            }
            String v2 = store.piece("TIU8925", ien, "0", 3);
            return VistaRpc.RpcResponse.single(req.rpcName(), v2 == null ? "" : v2);
        }
        if (dfn == null || dfn.isEmpty() || vsitStr == null || vsitStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(vsitStr, ";", 1));
    }

    private VistaRpc.RpcResponse hasVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        String orLoc = req.arg(2);
        String orDte = req.arg(3);
        int ory = -1;
        String visit = "";
        if (ien != null && !ien.isEmpty()) {
            visit = store.piece("TIU8925", ien, "0", 3);
        }
        if (visit == null || visit.isEmpty() || "0".equals(visit.trim())) {
            if (dfn == null || dfn.isEmpty() || orLoc == null || orLoc.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ory));
            }
            visit = "1";
        }
        try {
            if (Integer.parseInt(visit.trim()) > 0) {
                ory = 1;
            }
        } catch (NumberFormatException e) {
            ory = -1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ory));
    }

    private VistaRpc.RpcResponse mhAuthorized(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String test = req.arg(0);
        String user = req.arg(1);
        if (test == null || test.isEmpty() || user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String priv = store.get("YTT60171", user, "1");
        if (priv == null || priv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(priv, "^", 1));
    }

    private VistaRpc.RpcResponse scSel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String atm = req.arg(1);
        String loc = req.arg(2);
        String vst = req.arg(3);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ";;;;;;;;");
        }
        String sc = store.get("DPT", dfn, "SC");
        String ao = store.get("DPT", dfn, "AO");
        String ir = store.get("DPT", dfn, "IR");
        String ec = store.get("DPT", dfn, "EC");
        String mst = store.get("DPT", dfn, "MST");
        String hnc = store.get("DPT", dfn, "HNC");
        String cv = store.get("DPT", dfn, "CV");
        String shad = store.get("DPT", dfn, "SHAD");
        String val = safe(sc) + ";" + safe(ao) + ";" + safe(ir) + ";" + safe(ec)
                + ";" + safe(mst) + ";" + safe(hnc) + ";" + safe(cv) + ";" + safe(shad);
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse replCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String encDate = req.arg(0);
        String codeSys = req.arg(1);
        String code = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (codeSys == null || codeSys.isEmpty() || code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("DIC42");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String c = store.piece("DIC42", ien, "0", 1);
                if (c == null || c.isEmpty() || c.equals(code)) {
                    continue;
                }
                lines.add(c + "^" + VistaGlobalStore.formatFmDate(encDate));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse taxCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String taxonomy = req.arg(0);
        String date = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (taxonomy == null || taxonomy.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("DIC49");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String code = store.piece("DIC49", ien, "0", 1);
                String desc = store.piece("DIC49", ien, "0", 2);
                if (code == null || code.isEmpty() || desc == null || desc.isEmpty()) {
                    continue;
                }
                lines.add(desc + "^SCT^" + code + "^" + desc);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse refill(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orderId = req.arg(0);
        String refLoc = req.arg(1);
        String orVp = req.arg(2);
        if (orderId == null || orderId.isEmpty() || orVp == null || orVp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String status = store.piece("OR100", orderId, "0", 1);
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "REFILL^" + orderId + "^" + (refLoc == null ? "" : refLoc));
    }

    private VistaRpc.RpcResponse ptInq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            lines.add("Invalid patient number.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("DPT", dfn)) {
            lines.add("Patient not found on local system.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String dob = store.piece("DPT", dfn, "0", 3);
        lines.add("NAME: " + (name == null ? "" : name));
        lines.add("SSN: " + (ssn == null ? "" : ssn));
        lines.add("DOB: " + VistaGlobalStore.formatFmDate(dob));
        lines.add("Preferred Language: ");
        lines.add("");
        String pgulf = store.get("DPT", dfn, "PGULF");
        lines.add(pgulf == null ? "" : pgulf);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse share(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ip = req.arg(0);
        String hwnd = req.arg(1);
        String dfn = req.arg(2);
        if (ip == null || ip.isEmpty() || hwnd == null || hwnd.isEmpty() || dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ip + "^" + hwnd + "^" + dfn);
    }

    private VistaRpc.RpcResponse getVsit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(1);
        String aDate = req.arg(2);
        if (dfn == null || dfn.isEmpty() || loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String locName = store.piece("SC", loc, "0", 1);
        String locName2 = store.piece("SC", loc, "0", 2);
        String visitIen = store.get("DPT", dfn, "VSIT");
        if (visitIen == null || visitIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = visitIen + "^" + loc + "^" + safe(locName) + "^" + safe(locName2);
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse reportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rptId = req.arg(1);
        String hsType = req.arg(2);
        String dtRange = req.arg(3);
        String section = req.arg(4);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            lines.add("Invalid patient number.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (section != null && !section.isEmpty()) {
            lines.add("SECTION: " + section);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String id = rptId == null ? "" : rptId.trim();
        switch (id) {
            case "1" -> lines.add("HEALTH SUMMARY " + (hsType == null ? "" : hsType));
            case "2" -> lines.add("BRIEF REPORT");
            case "3" -> lines.add("PATHOLOGY REPORT");
            case "4" -> lines.add("DIET REPORT");
            case "5" -> lines.add("VITALS CUMULATIVE " + VistaGlobalStore.formatFmDate(dtRange));
            case "6" -> lines.add("VITALS 5/11 " + VistaGlobalStore.formatFmDate(dtRange));
            default -> lines.add("Report not yet available.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fileLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String from = req.arg(1);
        String dir = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String global = switch (file) {
            case "60" -> "SC";
            case "9999999.64" -> "DIC4";
            case "811.9" -> "DIC42";
            case "8925.1" -> "TIU89251";
            case "81" -> "DIC49";
            default -> null;
        };
        if (global == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens(global);
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String name = store.piece(global, ien, "0", 1);
                if (name == null || name.isEmpty()) {
                    continue;
                }
                if (from != null && !from.isEmpty() && "1".equals(dir) && name.compareToIgnoreCase(from) < 0) {
                    continue;
                }
                lines.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}