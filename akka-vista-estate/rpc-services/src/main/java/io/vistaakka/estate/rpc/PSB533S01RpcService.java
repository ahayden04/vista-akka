package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSB533S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSB";
    }

    @Override
    public int packageIen() {
        return 533;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "PSB ALLERGY",
            "PSB BAG DETAIL",
            "PSB CHECK IV",
            "PSB CHECK SERVER",
            "PSB CLINICLIST",
            "PSB GETINJECTIONSITE",
            "PSB GETPRNS",
            "PSB GETPROVIDER",
            "PSB GETSETWP",
            "PSB MAIL",
            "PSB MAXDAYS",
            "PSB MEDICATION HISTORY",
            "PSB MEDS ON PATIENT",
            "PSB NURS WARDLIST",
            "PSB PARAMETER",
            "PSB SCANPT",
            "PSB USERLOAD",
            "PSB VERSION CHECK",
            "PSB VITAL MEAS FILE",
            "PSB VITALS",
            "PSB WARDLIST",
            "PSB COVERSHEET1",
            "PSB CPRS ORDER",
            "PSB FMDATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "PSB ALLERGY" -> allergy(req, store);
            case "PSB BAG DETAIL" -> bagDetail(req, store);
            case "PSB CHECK IV" -> checkIv(req, store);
            case "PSB CHECK SERVER" -> checkServer(req, store);
            case "PSB CLINICLIST" -> clinicList(req, store);
            case "PSB GETINJECTIONSITE" -> getInjectionSite(req, store);
            case "PSB GETPRNS" -> getPrns(req, store);
            case "PSB GETPROVIDER" -> getProvider(req, store);
            case "PSB GETSETWP" -> getSetWp(req, store);
            case "PSB MAIL" -> mail(req, store);
            case "PSB MAXDAYS" -> maxDays(req, store);
            case "PSB MEDICATION HISTORY" -> medicationHistory(req, store);
            case "PSB MEDS ON PATIENT" -> medsOnPatient(req, store);
            case "PSB NURS WARDLIST" -> nursWardList(req, store);
            case "PSB PARAMETER" -> parameter(req, store);
            case "PSB SCANPT" -> scanPt(req, store);
            case "PSB USERLOAD" -> userLoad(req, store);
            case "PSB VERSION CHECK" -> versionCheck(req, store);
            case "PSB VITAL MEAS FILE" -> vitalMeasFile(req, store);
            case "PSB VITALS" -> vitals(req, store);
            case "PSB WARDLIST" -> wardList(req, store);
            case "PSB COVERSHEET1" -> coverSheet1(req, store);
            case "PSB CPRS ORDER" -> cprsOrder(req, store);
            case "PSB FMDATE" -> fmDate(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown PSB RPC");
        };
    }

    private VistaRpc.RpcResponse allergy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB ALLERGY", List.of("1", "-1^No Patient Selected"));
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        if (store.exists("VA200", dfn)) {
            String name = store.get("VA200", dfn, "0");
            if (name != null && !name.isEmpty()) {
                out.set(0, "1");
                out.add("1^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array("PSB ALLERGY", out);
    }

    private VistaRpc.RpcResponse bagDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String psbuid = req.arg(0);
        if (psbuid == null || psbuid.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB BAG DETAIL", List.of("1", "-1^No History On File"));
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        String ien = null;
        for (String candidate : store.orderIens("PSB53.79")) {
            String auid = store.get("PSB53.79", candidate, "AUID");
            if (auid != null && auid.contains(psbuid)) {
                ien = candidate;
                break;
            }
        }
        if (ien == null) {
            out.set(0, "1");
            out.add("-1^No History On File");
            return VistaRpc.RpcResponse.array("PSB BAG DETAIL", out);
        }
        String zero = store.get("PSB53.79", ien, "0");
        String status = VistaGlobalStore.pieceOf(zero, "^", 9);
        String label = switch (status) {
            case "I" -> "INFUSING";
            case "G" -> "GIVEN";
            case "C" -> "COMPLETE";
            case "H" -> "HELD";
            case "R" -> "REFUSED";
            case "RM" -> "REMOVED";
            case "S" -> "STOPPED";
            case "M" -> "MISSING";
            default -> "NO ACTION";
        };
        out.set(0, "1");
        out.add(VistaGlobalStore.pieceOf(zero, "^", 4) + "^" + VistaGlobalStore.pieceOf(zero, "^", 5) + "^" + label);
        return VistaRpc.RpcResponse.array("PSB BAG DETAIL", out);
    }

    private VistaRpc.RpcResponse checkIv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ordDiv = req.arg(1);
        if (ordDiv == null || ordDiv.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB CHECK IV", List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB CHECK IV", out);
        }
        int count = 0;
        for (String ien : store.orderIens("PSB53.79")) {
            String zero = store.get("PSB53.79", ien, "0");
            String status = VistaGlobalStore.pieceOf(zero, "^", 9);
            if ("I".equals(status) || "S".equals(status)) {
                count++;
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 4) + "^" + status);
            }
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB CHECK IV", out);
    }

    private VistaRpc.RpcResponse checkServer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String what = req.arg(0);
        String data = req.arg(1);
        String result;
        if ("B".equals(what)) {
            result = (data == null || data.isEmpty()) ? "-1^Unknown Package/Build" : "1^" + data;
        } else if ("P".equals(what)) {
            result = (data == null || data.isEmpty()) ? "-1^Patch Is Not Installed" : "1^Patch Is Installed";
        } else {
            result = "-1^Unknown Parameter " + (what == null ? "<PSBWHAT Undefined>" : what);
        }
        return VistaRpc.RpcResponse.array("PSB CHECK SERVER", List.of("1", result));
    }

    private VistaRpc.RpcResponse clinicList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prefix = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        List<String> matches = (prefix == null || prefix.isEmpty())
            ? store.orderIens("SC")
            : store.searchByNamePrefix("SC", prefix, 100);
        int count = 0;
        for (String ien : matches) {
            String name = store.get("SC", ien, "0");
            if (name != null && !name.isEmpty()) {
                count++;
                out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        if (count == 0) {
            out.set(0, "1");
            out.add("-1^Invalid Clinic Lookup");
        } else {
            out.set(0, String.valueOf(count));
        }
        return VistaRpc.RpcResponse.array("PSB CLINICLIST", out);
    }

    private VistaRpc.RpcResponse getInjectionSite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String psboi = req.arg(1);
        String maxStr = req.arg(3);
        int max = 10;
        try {
            if (maxStr != null && !maxStr.isEmpty()) {
                max = Integer.parseInt(maxStr.trim());
            }
        } catch (NumberFormatException ignored) {
            max = 10;
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        if (dfn == null || dfn.isEmpty()) {
            out.set(0, "1");
            out.add("-1^No Patient Selected");
            return VistaRpc.RpcResponse.array("PSB GETINJECTIONSITE", out);
        }
        int count = 0;
        for (String ien : store.orderIens("PSB53.9")) {
            if (count >= max) {
                break;
            }
            String zero = store.get("PSB53.9", ien, "0");
            String oi = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (psboi != null && !psboi.isEmpty() && !psboi.equals(oi)) {
                continue;
            }
            count++;
            out.add(VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + oi + "^" + VistaGlobalStore.pieceOf(zero, "^", 3) + "^" + VistaGlobalStore.pieceOf(zero, "^", 4));
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB GETINJECTIONSITE", out);
    }

    private VistaRpc.RpcResponse getPrns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String psbord = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("0");
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB GETPRNS", out);
        }
        int count = 0;
        for (String ien : store.orderIens("PSB53.79")) {
            String zero = store.get("PSB53.79", ien, "0");
            String ord = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (psbord != null && !psbord.isEmpty() && !psbord.equals(ord)) {
                continue;
            }
            count++;
            out.add(ien + "^" + ord + "^" + VistaGlobalStore.pieceOf(zero, "^", 4));
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB GETPRNS", out);
    }

    private VistaRpc.RpcResponse getProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("-1^No provider matching input.");
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB GETPROVIDER", out);
        }
        List<String> matches = store.searchByNamePrefix("VA200", input.toUpperCase(), 101);
        int count = 0;
        for (String ien : matches) {
            if (count >= 100) {
                out.clear();
                out.add("1");
                out.add("-2");
                return VistaRpc.RpcResponse.array("PSB GETPROVIDER", out);
            }
            String name = store.get("VA200", ien, "0");
            if (name != null && !name.isEmpty()) {
                count++;
                if (count == 1) {
                    out.clear();
                    out.add("0");
                }
                out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        if (count > 0) {
            out.set(0, String.valueOf(count));
        }
        return VistaRpc.RpcResponse.array("PSB GETPROVIDER", out);
    }

    private VistaRpc.RpcResponse getSetWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        String par = req.arg(2);
        List<String> out = new ArrayList<>();
        if (par == null || !par.startsWith("PSB")) {
            out.add("-1^Non PSB Parameter");
            return VistaRpc.RpcResponse.array("PSB GETSETWP", out);
        }
        if ("GETWP".equals(option)) {
            out.add("1^Word Processing Retrieved");
        } else if ("SETWP".equals(option)) {
            out.add("1^Word Processing Set");
        } else {
            out.add("-1^Error calling RPC: PSB GETSETWP at " + (option == null ? "" : option));
        }
        return VistaRpc.RpcResponse.array("PSB GETSETWP", out);
    }

    private VistaRpc.RpcResponse mail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cmd = req.arg(0);
        String data = req.arg(1);
        String result;
        if ("CREATE".equals(cmd)) {
            result = "1^Message created.";
        } else if ("APPEND".equals(cmd)) {
            result = "1^Text appended.";
        } else if ("SUBJECT".equals(cmd)) {
            result = "1^Message subject set to '" + (data == null ? "" : data) + "'";
        } else if ("SENDTO".equals(cmd)) {
            result = "1^Recipients Added.";
        } else if ("EXECUTE".equals(cmd)) {
            result = "1^Message Sent.  ID: 0";
        } else {
            result = "-1^Unknown Error";
        }
        return VistaRpc.RpcResponse.array("PSB MAIL", List.of(result));
    }

    private VistaRpc.RpcResponse maxDays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("ORD10143", "1", ".42");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.array("PSB MAXDAYS", List.of(val));
    }

    private VistaRpc.RpcResponse medicationHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String psboi = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("0");
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("PSB MEDICATION HISTORY", out);
        }
        int count = 0;
        for (String ien : store.orderIens("PSRX")) {
            String zero = store.get("PSRX", ien, "0");
            String oi = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (psboi != null && !psboi.isEmpty() && !psboi.equals(oi)) {
                continue;
            }
            count++;
            out.add(ien + "^" + oi + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB MEDICATION HISTORY", out);
    }

    private VistaRpc.RpcResponse medsOnPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        int infusing = 0;
        int stopped = 0;
        int patch = 0;
        if (dfn != null && !dfn.isEmpty()) {
            for (String ien : store.orderIens("PSB53.79")) {
                String zero = store.get("PSB53.79", ien, "0");
                String status = VistaGlobalStore.pieceOf(zero, "^", 9);
                if ("I".equals(status)) {
                    infusing = 1;
                } else if ("S".equals(status)) {
                    stopped = 1;
                }
            }
        }
        String line = infusing + "^" + stopped + "^" + patch;
        return VistaRpc.RpcResponse.array("PSB MEDS ON PATIENT", List.of("1", line));
    }

    private VistaRpc.RpcResponse nursWardList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("0");
        int count = 0;
        for (String ien : store.orderIens("SC")) {
            String name = store.get("SC", ien, "0");
            if (name != null && !name.isEmpty()) {
                count++;
                out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1) + " [NURS UNIT]^1");
            }
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB NURS WARDLIST", out);
    }

    private VistaRpc.RpcResponse parameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cmd = req.arg(0);
        String ent = req.arg(1);
        String par = req.arg(2);
        List<String> out = new ArrayList<>();
        if ("GETPAR".equals(cmd)) {
            String val = store.get("XTV898951", ent == null ? "1" : ent, par == null ? "1" : par);
            out.add(val == null ? "0" : val);
        } else if ("GETLST".equals(cmd)) {
            out.add("0");
        } else if ("SETPAR".equals(cmd)) {
            out.add("1^Parameter Set");
        } else if ("DELLST".equals(cmd)) {
            out.add("1^Parameter Deleted");
        } else if ("GETDIV".equals(cmd)) {
            out.add(ent == null ? "0" : ent);
        } else {
            out.add("-1^Unknown Internal Error " + (cmd == null ? "" : cmd));
        }
        return VistaRpc.RpcResponse.array("PSB PARAMETER", out);
    }

    private VistaRpc.RpcResponse scanPt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            out.add("1");
            out.add("-1^Invalid Patient Lookup");
            return VistaRpc.RpcResponse.array("PSB SCANPT", out);
        }
        String ssn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (ssn.contains("`")) {
            out.add("1");
            out.add("-1^Invalid Patient Lookup");
            return VistaRpc.RpcResponse.array("PSB SCANPT", out);
        }
        String dfn = null;
        for (String ien : store.orderIens("DPT")) {
            String zero = store.get("DPT", ien, "0");
            String storedSsn = VistaGlobalStore.pieceOf(zero, "^", 9);
            if (ssn.equals(storedSsn)) {
                dfn = ien;
                break;
            }
        }
        if (dfn == null) {
            out.add("1");
            out.add("-1^Invalid Patient Lookup");
        } else {
            out.add("1");
            out.add(dfn);
        }
        return VistaRpc.RpcResponse.array("PSB SCANPT", out);
    }

    private VistaRpc.RpcResponse userLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        out.add(duz == null ? "0" : duz);
        String name = (duz == null || duz.isEmpty()) ? "" : store.get("VA200", duz, "0");
        out.add(name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 1));
        out.add("0");
        out.add("0");
        out.add("0");
        out.add("0");
        out.add("F/F/F/F/0/0/0");
        out.add("0");
        out.add("Undefined Division");
        return VistaRpc.RpcResponse.array("PSB USERLOAD", out);
    }

    private VistaRpc.RpcResponse versionCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String curr = "3.0.157.*";
        String prev = "";
        return VistaRpc.RpcResponse.array("PSB VERSION CHECK", List.of("1", curr + "^" + prev));
    }

    private VistaRpc.RpcResponse vitalMeasFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rate = req.arg(1);
        String vtype = req.arg(2);
        String dttkn = req.arg(3);
        if (vtype == null || vtype.isEmpty()) {
            vtype = "PN";
        }
        if (dttkn == null || dttkn.isEmpty()) {
            dttkn = java.time.LocalDateTime.now().toString();
        }
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("1");
            out.add("-1^ERROR * Pain Score NOT filed successfully.");
            return VistaRpc.RpcResponse.array("PSB VITAL MEAS FILE", out);
        }
        out.add("1");
        out.add("1^Vital Measurement filed successfully.");
        out.add(dfn + "^" + rate + "^" + vtype + "^" + dttkn);
        return VistaRpc.RpcResponse.array("PSB VITAL MEAS FILE", out);
    }

    private VistaRpc.RpcResponse vitals(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("1");
            out.add("No Vitals to report");
            return VistaRpc.RpcResponse.array("PSB VITALS", out);
        }
        out.add("0");
        int count = 0;
        for (String ien : store.orderIens("GMR1208")) {
            String zero = store.get("GMR1208", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                count++;
                out.add(VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + VistaGlobalStore.pieceOf(zero, "^", 2) + "^" + dfn + "^" + VistaGlobalStore.pieceOf(zero, "^", 3));
            }
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB VITALS", out);
    }

    private VistaRpc.RpcResponse wardList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ediv = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("ALL^1^0^1^1^1^1^1");
        int count = 1;
        for (String ien : store.orderIens("DIC42")) {
            String name = store.get("DIC42", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String div = VistaGlobalStore.pieceOf(name, "^", 2);
            if (ediv != null && !ediv.isEmpty() && !ediv.equals(div)) {
                continue;
            }
            count++;
            out.add(VistaGlobalStore.pieceOf(name, "^", 1) + "^0");
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB WARDLIST", out);
    }

    private VistaRpc.RpcResponse coverSheet1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("1");
            out.add("-1^No Patient Selected");
            return VistaRpc.RpcResponse.array("PSB COVERSHEET1", out);
        }
        out.add("1");
        out.add("1^Cover Sheet Data");
        int count = 1;
        for (String ien : store.orderIens("PSRX")) {
            String zero = store.get("PSRX", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                count++;
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + VistaGlobalStore.pieceOf(zero, "^", 2));
            }
        }
        out.set(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("PSB COVERSHEET1", out);
    }

    private VistaRpc.RpcResponse cprsOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hdr = req.arg(0);
        String rec = req.arg(1);
        List<String> out = new ArrayList<>();
        if (hdr == null || hdr.isEmpty()) {
            out.add("1");
            out.add("-1^Data not filed");
            return VistaRpc.RpcResponse.array("PSB CPRS ORDER", out);
        }
        String dfn = VistaGlobalStore.pieceOf(hdr, "^", 1);
        String mon = VistaGlobalStore.pieceOf(hdr, "^", 2);
        String sch = VistaGlobalStore.pieceOf(hdr, "^", 3);
        if (dfn.isEmpty() || mon.isEmpty()) {
            out.add("1");
            out.add("-1^Data not filed");
            return VistaRpc.RpcResponse.array("PSB CPRS ORDER", out);
        }
        out.add("1");
        out.add("1^Data successfully filed");
        out.add(dfn + "^" + mon + "^" + (rec == null ? "" : rec) + "^" + sch);
        return VistaRpc.RpcResponse.array("PSB CPRS ORDER", out);
    }

    private VistaRpc.RpcResponse fmDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        List<String> out = new ArrayList<>();
        if (x == null || x.isEmpty()) {
            out.add("-1^Invalid Date/Time");
            return VistaRpc.RpcResponse.array("PSB FMDATE", out);
        }
        String fm = VistaGlobalStore.formatFmDate(x);
        if (fm == null || fm.isEmpty()) {
            out.add("-1^Invalid Date/Time");
        } else {
            out.add(fm);
        }
        return VistaRpc.RpcResponse.array("PSB FMDATE", out);
    }
}