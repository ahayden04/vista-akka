package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VEJD POR PCP",
                "VEJD POR VC",
                "VEJD SR 130 GET",
                "VEJD TPA SENSITIVE PAT CK",
                "VEJD VESTING",
                "VEJD VG AUTHENTICATE USER",
                "VEJD XUTIL DATE CONVERSION",
                "VEJD XUTIL REVERSE RETRIEVE",
                "VEJD XVA PERSON CLASS INFO",
                "VEJDIC ALL APPOINTMENTS",
                "VEJDIC FIND ENTRIES",
                "VEJDIC GET ICB AUDIT",
                "VEJDIC GETS",
                "VEJDIC GROUP INSURANCE PLAN",
                "VEJDIC INSURANCE COMPANY",
                "VEJDIC LIST ENTRIES",
                "VEJDIC ONE LOC APPOINTMENTS",
                "VEJDIC PATIENT INSURANCE CHECK",
                "VEJDIC PATIENT INSURANCE DATA",
                "VEJDIC POLL APPOINTMENTS",
                "VEJDIC REPORT DATA",
                "VEJDSD GET LOC BY STOP CODE",
                "VEJDSD GET PAT SCHED APPTS",
                "VEJDSD GET SCHEDULED APPTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "VEJD POR PCP" -> porPcp(req, store);
            case "VEJD POR VC" -> porVc(req, store);
            case "VEJD SR 130 GET" -> sr130Get(req, store);
            case "VEJD TPA SENSITIVE PAT CK" -> tpaSensitive(req, store);
            case "VEJD VESTING" -> vesting(req, store);
            case "VEJD VG AUTHENTICATE USER" -> vgAuth(req, store);
            case "VEJD XUTIL DATE CONVERSION" -> dateConv(req, store);
            case "VEJD XUTIL REVERSE RETRIEVE" -> revRetrieve(req, store);
            case "VEJD XVA PERSON CLASS INFO" -> personClass(req, store);
            case "VEJDIC ALL APPOINTMENTS" -> icAllAppts(req, store);
            case "VEJDIC FIND ENTRIES" -> icFind(req, store);
            case "VEJDIC GET ICB AUDIT" -> icGetAudit(req, store);
            case "VEJDIC GETS" -> icGets(req, store);
            case "VEJDIC GROUP INSURANCE PLAN" -> icGroupPlan(req, store);
            case "VEJDIC INSURANCE COMPANY" -> icInsCo(req, store);
            case "VEJDIC LIST ENTRIES" -> icList(req, store);
            case "VEJDIC ONE LOC APPOINTMENTS" -> icOneLoc(req, store);
            case "VEJDIC PATIENT INSURANCE CHECK" -> icPatInsCheck(req, store);
            case "VEJDIC PATIENT INSURANCE DATA" -> icPatInsData(req, store);
            case "VEJDIC POLL APPOINTMENTS" -> icPoll(req, store);
            case "VEJDIC REPORT DATA" -> icReport(req, store);
            case "VEJDSD GET LOC BY STOP CODE" -> sdLocByStop(req, store);
            case "VEJDSD GET PAT SCHED APPTS" -> sdPatAppts(req, store);
            case "VEJDSD GET SCHEDULED APPTS" -> sdSchedAppts(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse porPcp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String pct = "";
        String pcp = "";
        String att = store.get("DPT", dfn, ".1041");
        if (att != null && !att.isEmpty()) {
            String name = VistaGlobalStore.pieceOf(store.get("VA200", att, "0"), "^", 1);
            att = att + ":" + name;
        } else {
            att = "";
        }
        String out = pct + "^" + pcp + "^" + att;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse porVc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vyc = req.arg(0);
        if (vyc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        String stored = VistaGlobalStore.pieceOf(store.get("VA200", duz, ".1"), "^", 2);
        String result = stored.equals(vyc) ? "1" : "0";
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse sr130Get(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn.isEmpty() || !store.exists("SC", ifn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^INVALID INPUT!"));
        }
        List<String> lines = new ArrayList<>();
        String main = store.get("SC", ifn, "0");
        lines.add("MAIN^" + VistaGlobalStore.pieceOf(main, "^", 1));
        String main2 = store.get("SC", ifn, "1");
        lines.add("MAIN2^" + VistaGlobalStore.pieceOf(main2, "^", 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse tpaSensitive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid patient");
        }
        String duz = req.duz();
        if (duz.isEmpty() || !store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "3");
        }
        String sens = store.get("DGSL", dfn, "0");
        boolean sensitive = sens != null && !VistaGlobalStore.pieceOf(sens, "^", 1).isEmpty();
        if (!sensitive) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String key = store.get("VA200", duz, "51");
        boolean hasKey = key != null && key.contains("DG SENSITIVITY");
        return VistaRpc.RpcResponse.single(req.rpcName(), hasKey ? "1" : "2");
    }

    private VistaRpc.RpcResponse vesting(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String elig = store.get("DPT", dfn, ".36");
        String code = VistaGlobalStore.pieceOf(elig, "^", 1);
        boolean vested = !code.isEmpty() && !code.equals("0");
        return VistaRpc.RpcResponse.single(req.rpcName(), vested ? "1" : "0");
    }

    private VistaRpc.RpcResponse vgAuth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String accver = req.arg(0);
        if (accver.isEmpty()) {
            String duz = req.duz();
            if (duz == null || duz.isEmpty() || duz.equals("0")) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("-1^Nil ACCESS/VERIFY code, but user is not logged in"));
            }
            return buildAuthResult(req, store, duz);
        }
        String acc = VistaGlobalStore.pieceOf(accver, ";", 1);
        List<String> iens = store.searchByNamePrefix("VA200", acc, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Access code: " + acc + " does not exist."));
        }
        String aduz = iens.get(0);
        return buildAuthResult(req, store, aduz);
    }

    private VistaRpc.RpcResponse buildAuthResult(VistaRpc.RpcRequest req, VistaGlobalStore store, String aduz) {
        List<String> out = new ArrayList<>();
        String verifyExp = VistaGlobalStore.pieceOf(store.get("VA200", aduz, ".1"), "^", 2);
        String x1 = "-1";
        if (verifyExp != null && !verifyExp.isEmpty()) {
            x1 = "0";
        }
        out.add(aduz + "^0^" + x1 + "^1");
        // Option keys held by the user (^XUSEC) - enumerate from VA200 "51" node if present
        String keys = store.get("VA200", aduz, "51");
        if (keys != null && !keys.isEmpty()) {
            String[] parts = keys.split("\\^");
            for (String k : parts) {
                if (k != null && !k.isEmpty()) {
                    out.add(k);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dateConv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        String time = req.arg(1);
        if (date.isEmpty() && time.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        boolean nodt = date.isEmpty();
        if (!nodt && isFmDate(date)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), date);
        }
        String fm = date.isEmpty() ? time : date;
        String formatted = VistaGlobalStore.formatFmDate(fm);
        if (nodt) {
            int dot = formatted.indexOf('.');
            if (dot >= 0) {
                formatted = formatted.substring(dot + 1);
            } else {
                formatted = "";
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), formatted);
    }

    private static boolean isFmDate(String s) {
        if (s == null || s.length() < 7) {
            return false;
        }
        for (int i = 0; i < 7; i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    private VistaRpc.RpcResponse revRetrieve(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String fields = req.arg(1);
        String records = req.arg(2);
        if (file.isEmpty() || fields.isEmpty() || records.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Input!"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        int limit = parsePositive(records, 100);
        for (int i = 0; i < iens.size() && i < limit; i++) {
            lines.add(iens.get(i));
        }
        if (lines.isEmpty()) {
            lines.add("-1^No Records Found!");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse personClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Input!"));
        }
        List<String> lines = new ArrayList<>();
        String usc = store.get("VA200", dfn, "USC1");
        if (usc == null || usc.isEmpty()) {
            lines.add("0^No Person Classes Found!");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("1^" + usc);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icAllAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        if (handle.isEmpty()) {
            String duz = req.duz();
            if (duz == null || duz.isEmpty()) {
                duz = "0";
            }
            long job = ProcessHandle.current().pid();
            int rnd = (int) (Math.random() * 10000);
            String rndStr = String.format("%04d", rnd);
            handle = duz + "~" + job + "~" + rndStr;
        }
        // TaskMan task number returned by ^%ZTLOAD; not available in store.
        String task = "1048";
        return VistaRpc.RpcResponse.single(req.rpcName(), task + "^" + handle);
    }

    private VistaRpc.RpcResponse icFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC49");
        int idx = 0;
        for (String ien : iens) {
            String node = store.get("DIC49", ien, "0");
            String val = VistaGlobalStore.pieceOf(node, "^", 1);
            String p5 = VistaGlobalStore.pieceOf(node, "^", 5);
            if (val.equals(dfn) && p5.isEmpty()) {
                idx++;
                lines.add(ien + "^" + val + "^0^0");
            }
        }
        if (lines.isEmpty()) {
            lines.add("No matches found matching input value^     ^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icGetAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String buf = req.arg(1);
        String cdt = req.arg(2);
        if (pat.isEmpty() || buf.isEmpty() || cdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing input parameter");
        }
        String key = pat + "," + buf + "," + cdt;
        List<String> iens = store.orderIens("DIC49");
        for (String ien : iens) {
            if (ien.equals(key)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data found");
    }

    private VistaRpc.RpcResponse icGets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iens = req.arg(0);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = VistaGlobalStore.pieceOf(iens, ",", 1);
        if (!store.exists("DIC49", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No data retrieved"));
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("DIC49", ien, "0");
        lines.add("1^" + node);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icGroupPlan(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Group Plan name required"));
        }
        List<String> matches = store.searchByNamePrefix("DIC42", name, 50);
        List<String> lines = new ArrayList<>();
        if (matches.isEmpty()) {
            lines.add("0^No match found");
        } else {
            for (String m : matches) {
                lines.add(m);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icInsCo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Insurance company name required"));
        }
        List<String> matches = store.searchByNamePrefix("DIC4", name, 50);
        List<String> lines = new ArrayList<>();
        if (matches.isEmpty()) {
            lines.add("0^No match found");
        } else {
            for (String m : matches) {
                lines.add(m);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String flds = req.arg(2);
        if (sdt.isEmpty()) {
            sdt = "0";
        }
        if (edt.isEmpty()) {
            edt = "9999999";
        }
        if (flds.isEmpty()) {
            flds = ".01I;.01";
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC49");
        for (String ien : iens) {
            String node = store.get("DIC49", ien, "0");
            String dt = VistaGlobalStore.pieceOf(node, "^", 1);
            String p5 = VistaGlobalStore.pieceOf(node, "^", 5);
            if (dt.compareTo(sdt) >= 0 && dt.compareTo(edt) <= 0 && p5.isEmpty()) {
                lines.add(ien + "^" + node);
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^Problems encountered^^^ ^");
            lines.add("No matches found matching input value^^^^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icOneLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Location"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            if (VistaGlobalStore.pieceOf(node, "^", 1).equals(loc)) {
                lines.add(ien + "^" + node + "^0");
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No appointments found for input criteria^" + loc);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icPatInsCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String ins = store.get("DPT", dfn, ".312");
        String flag = (ins == null || ins.isEmpty()) ? "1" : "0";
        return VistaRpc.RpcResponse.single(req.rpcName(), flag);
    }

    private VistaRpc.RpcResponse icPatInsData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient ID Required"));
        }
        List<String> lines = new ArrayList<>();
        String ins = store.get("DPT", dfn, ".312");
        if (ins == null || ins.isEmpty()) {
            lines.add("0^No data found");
        } else {
            lines.add("1^" + ins);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icPoll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        if (handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Handle"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Results not ready"));
    }

    private VistaRpc.RpcResponse icReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String index = req.arg(2);
        String fields = req.arg(3);
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing START date"));
        }
        if (edt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing END date"));
        }
        if (index.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing INDEX"));
        }
        if (fields.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing FIELDS to retrieve"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC49");
        for (String ien : iens) {
            String node = store.get("DIC49", ien, "0");
            String dt = VistaGlobalStore.pieceOf(node, "^", 1);
            if (dt.compareTo(sdt) >= 0 && dt.compareTo(edt) <= 0) {
                lines.add(ien + "^" + node);
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No records found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse sdLocByStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stop = req.arg(0);
        if (stop.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No clinics found matching for these stop codes"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            String code = VistaGlobalStore.pieceOf(node, "^", 7);
            if (code.equals(stop)) {
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                lines.add(ien + "^" + name + "^" + code + "^^");
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No clinics found matching for these stop codes");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse sdPatAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sdt = req.arg(1);
        String edt = req.arg(2);
        if (dfn.isEmpty() || sdt.isEmpty() || edt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Input!"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 4);
            if (pat.equals(dfn)) {
                String dt = VistaGlobalStore.pieceOf(node, "^", 5);
                if (dt.compareTo(sdt) >= 0 && dt.compareTo(edt) <= 0) {
                    lines.add(ien + "^" + dt + "^" + ien + "^" + dfn + "^^");
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No visits, appointments, admissions found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse sdSchedAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String data = req.arg(2);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No lookup data received"));
        }
        if (sdt.isEmpty()) {
            sdt = "0";
        }
        if (edt.isEmpty()) {
            edt = "9999999";
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            String dt = VistaGlobalStore.pieceOf(node, "^", 5);
            if (dt.compareTo(sdt) >= 0 && dt.compareTo(edt) <= 0) {
                lines.add(ien + "^" + dt + "^" + ien + "^^^");
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No appointments found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static int parsePositive(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            int v = Integer.parseInt(s.trim());
            return v > 0 ? v : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }
}