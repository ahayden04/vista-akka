package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S35RpcService implements VistaRpcService {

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
                "ORQQCN DETAIL",
                "ORQQCN FORWARD",
                "ORQQCN RECEIVE",
                "ORQQCN REMOVE MED RESULTS",
                "ORQQCN RESUBMIT",
                "ORQQCN SF513 WINDOWS PRINT",
                "ORQQCN SHOW SF513",
                "ORQQCN SIGFIND",
                "ORQQCN URGENCIES",
                "ORQQCN2 SCHEDULE CONSULT",
                "ORQQPL AUDIT HIST",
                "ORQQPL DETAIL",
                "ORQQPL USER PROB LIST",
                "ORQQPX GET DEF LOCATIONS",
                "ORQQPXRM DIALOG PROMPTS",
                "ORQQPXRM GEC DIALOG",
                "ORQQPXRM GET WH LETTER TYPE",
                "ORQQPXRM MENTAL HEALTH",
                "ORQQPXRM MHDLL",
                "ORQQVI1 DETAIL",
                "ORQQVI1 GRID",
                "ORQQXQA PATIENT",
                "ORQQXQA USER",
                "ORRHCO ORDITM");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORQQCN DETAIL" -> consultDetail(req, store);
            case "ORQQCN FORWARD" -> consultForward(req, store);
            case "ORQQCN RECEIVE" -> consultReceive(req, store);
            case "ORQQCN REMOVE MED RESULTS" -> consultRemoveMed(req, store);
            case "ORQQCN RESUBMIT" -> consultResubmit(req, store);
            case "ORQQCN SF513 WINDOWS PRINT" -> consultSf513Print(req, store);
            case "ORQQCN SHOW SF513" -> consultSf513Show(req, store);
            case "ORQQCN SIGFIND" -> consultSigFind(req, store);
            case "ORQQCN URGENCIES" -> consultUrgencies(req, store);
            case "ORQQCN2 SCHEDULE CONSULT" -> consultSchedule(req, store);
            case "ORQQPL AUDIT HIST" -> problemAuditHist(req, store);
            case "ORQQPL DETAIL" -> problemDetail(req, store);
            case "ORQQPL USER PROB LIST" -> problemUserList(req, store);
            case "ORQQPX GET DEF LOCATIONS" -> pxGetDefLocations(req, store);
            case "ORQQPXRM DIALOG PROMPTS" -> pxrmDialogPrompts(req, store);
            case "ORQQPXRM GEC DIALOG" -> pxrmGecDialog(req, store);
            case "ORQQPXRM GET WH LETTER TYPE" -> pxrmGetWhLetterType(req, store);
            case "ORQQPXRM MENTAL HEALTH" -> pxrmMentalHealth(req, store);
            case "ORQQPXRM MHDLL" -> pxrmMhdll(req, store);
            case "ORQQVI1 DETAIL" -> vitalsDetail(req, store);
            case "ORQQVI1 GRID" -> vitalsGrid(req, store);
            case "ORQQXQA PATIENT" -> xqaPatient(req, store);
            case "ORQQXQA USER" -> xqaUser(req, store);
            case "ORRHCO ORDITM" -> ordItem(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORQQCN DETAIL - formatted consult request details
    private VistaRpc.RpcResponse consultDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN DETAIL", List.of());
        }
        String ien = consult.trim();
        if (!store.exists("GMR1208", ien)) {
            return VistaRpc.RpcResponse.array("ORQQCN DETAIL", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", ien, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add("Consult: " + VistaGlobalStore.pieceOf(zero, "^", 1));
            String svc = VistaGlobalStore.pieceOf(zero, "^", 5);
            if (!svc.isEmpty()) {
                out.add("Service: " + svc);
            }
            String status = VistaGlobalStore.pieceOf(zero, "^", 12);
            if (!status.isEmpty()) {
                out.add("Status: " + status);
            }
        }
        return VistaRpc.RpcResponse.array("ORQQCN DETAIL", out);
    }

    // ORQQCN FORWARD - forward consult to subservice
    private VistaRpc.RpcResponse consultForward(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        String service = req.arg(1);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN FORWARD", "0^No consult specified");
        }
        if (service == null || service.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN FORWARD", "0^No service specified");
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN FORWARD", "0^No such consult");
        }
        return VistaRpc.RpcResponse.single("ORQQCN FORWARD", "1^Consult forwarded to service " + service);
    }

    // ORQQCN RECEIVE - receive consult into service
    private VistaRpc.RpcResponse consultReceive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        String provider = req.arg(1);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN RECEIVE", "0^No consult specified");
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN RECEIVE", "0^No such consult");
        }
        String prov = (provider == null || provider.isEmpty()) ? req.duz() : provider;
        return VistaRpc.RpcResponse.single("ORQQCN RECEIVE", "1^Consult received by " + prov);
    }

    // ORQQCN REMOVE MED RESULTS
    private VistaRpc.RpcResponse consultRemoveMed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty() || "0".equals(consult.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN REMOVE MED RESULTS", "0^No consult specified");
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN REMOVE MED RESULTS", "0^No such consult");
        }
        String result = req.arg(1);
        if (result == null || result.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN REMOVE MED RESULTS", "0^No medicine result specified");
        }
        return VistaRpc.RpcResponse.single("ORQQCN REMOVE MED RESULTS", "1^Medicine result removed");
    }

    // ORQQCN RESUBMIT - resubmit cancelled consult
    private VistaRpc.RpcResponse consultResubmit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN RESUBMIT", "0^No consult specified");
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN RESUBMIT", "0^No such consult");
        }
        return VistaRpc.RpcResponse.single("ORQQCN RESUBMIT", "0");
    }

    // ORQQCN SF513 WINDOWS PRINT
    private VistaRpc.RpcResponse consultSf513Print(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN SF513 WINDOWS PRINT", List.of());
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.array("ORQQCN SF513 WINDOWS PRINT",
                    List.of("ERROR: Unable to open HFS file for SF513 print"));
        }
        List<String> out = new ArrayList<>();
        out.add("SF513 for consult " + consult.trim());
        return VistaRpc.RpcResponse.array("ORQQCN SF513 WINDOWS PRINT", out);
    }

    // ORQQCN SHOW SF513
    private VistaRpc.RpcResponse consultSf513Show(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN SHOW SF513", List.of());
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.array("ORQQCN SHOW SF513", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", consult.trim(), "0");
        if (zero != null && !zero.isEmpty()) {
            out.add("CONSULT REQUEST: " + VistaGlobalStore.pieceOf(zero, "^", 1));
            String svc = VistaGlobalStore.pieceOf(zero, "^", 5);
            if (!svc.isEmpty()) {
                out.add("SERVICE: " + svc);
            }
        }
        return VistaRpc.RpcResponse.array("ORQQCN SHOW SF513", out);
    }

    // ORQQCN SIGFIND - significant findings
    private VistaRpc.RpcResponse consultSigFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN SIGFIND", "0^No consult specified");
        }
        if (!store.exists("GMR1208", ien.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN SIGFIND", "0^No such consult");
        }
        return VistaRpc.RpcResponse.single("ORQQCN SIGFIND", "1^Significant findings filed");
    }

    // ORQQCN URGENCIES - list applicable urgencies
    private VistaRpc.RpcResponse consultUrgencies(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult == null || consult.isEmpty() || "0".equals(consult.trim())) {
            return VistaRpc.RpcResponse.array("ORQQCN URGENCIES", List.of());
        }
        if (!store.exists("GMR1208", consult.trim())) {
            return VistaRpc.RpcResponse.array("ORQQCN URGENCIES", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", consult.trim(), "0");
        String type = VistaGlobalStore.pieceOf(zero, "^", 17);
        String flag = VistaGlobalStore.pieceOf(zero, "^", 18);
        String prefix = flag.contains("I") ? (type.isEmpty() ? "S.GMRCR" : "S.GMRCT") : "S.GMRCO";
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String node = store.get("ORD10143", ien, prefix);
            if (node != null && !node.isEmpty()) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array("ORQQCN URGENCIES", out);
    }

    // ORQQCN2 SCHEDULE CONSULT
    private VistaRpc.RpcResponse consultSchedule(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN2 SCHEDULE CONSULT", "1^No such consult");
        }
        if (!store.exists("GMR1208", ien.trim())) {
            return VistaRpc.RpcResponse.single("ORQQCN2 SCHEDULE CONSULT", "1^No such consult");
        }
        String provider = req.arg(1);
        if (provider == null || provider.isEmpty() || "0".equals(provider.trim())) {
            provider = req.duz();
        }
        String date = req.arg(2);
        if (date == null || date.isEmpty()) {
            date = VistaGlobalStore.formatFmDate("");
        }
        return VistaRpc.RpcResponse.single("ORQQCN2 SCHEDULE CONSULT", "0^Consult scheduled by " + provider);
    }

    // ORQQPL AUDIT HIST
    private VistaRpc.RpcResponse problemAuditHist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String problem = req.arg(0);
        if (problem == null || problem.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL AUDIT HIST", List.of("NONE"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMPL1258");
        boolean found = false;
        for (String ien : iens) {
            String zero = store.get("GMPL1258", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String prob = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!problem.trim().equals(prob)) {
                continue;
            }
            String field = VistaGlobalStore.pieceOf(zero, "^", 2);
            if ("80201".equals(field) || "80202".equals(field) || "80002".equals(field)) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(zero, "^", 3);
            out.add(dt + ": " + field);
            found = true;
        }
        if (!found) {
            return VistaRpc.RpcResponse.array("ORQQPL AUDIT HIST", List.of("NONE"));
        }
        return VistaRpc.RpcResponse.array("ORQQPL AUDIT HIST", out);
    }

    // ORQQPL DETAIL
    private VistaRpc.RpcResponse problemDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String problem = req.arg(1);
        if (problem == null || problem.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL DETAIL", List.of());
        }
        if (!store.exists("GMPL9000011", problem.trim())) {
            return VistaRpc.RpcResponse.array("ORQQPL DETAIL", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMPL9000011", problem.trim(), "0");
        if (zero != null && !zero.isEmpty()) {
            String narrative = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!narrative.isEmpty()) {
                out.add(narrative);
            }
            String onset = VistaGlobalStore.pieceOf(zero, "^", 13);
            if (!onset.isEmpty()) {
                out.add("        Onset: " + onset);
            }
            String status = VistaGlobalStore.pieceOf(zero, "^", 6);
            if (!status.isEmpty()) {
                out.add("       Status: " + status);
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPL DETAIL", out);
    }

    // ORQQPL USER PROB LIST
    private VistaRpc.RpcResponse problemUserList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String group = req.arg(0);
        if (group == null || group.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL USER PROB LIST", List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMPL12511");
        for (String ien : iens) {
            String zero = store.get("GMPL12511", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String grp = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!group.trim().equals(grp)) {
                continue;
            }
            String text = VistaGlobalStore.pieceOf(zero, "^", 3);
            String icd = VistaGlobalStore.pieceOf(zero, "^", 4);
            out.add(ien + "^" + text + "^" + icd);
        }
        return VistaRpc.RpcResponse.array("ORQQPL USER PROB LIST", out);
    }

    // ORQQPX GET DEF LOCATIONS
    private VistaRpc.RpcResponse pxGetDefLocations(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String val = store.get("XTV898951", ien, "0");
            if (val != null && !val.isEmpty()) {
                out.add(val);
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPX GET DEF LOCATIONS", out);
    }

    // ORQQPXRM DIALOG PROMPTS
    private VistaRpc.RpcResponse pxrmDialogPrompts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(0);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPXRM DIALOG PROMPTS", List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("PXRMDIALOG");
        for (String ien : iens) {
            String zero = store.get("PXRMDIALOG", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String d = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!dlg.trim().equals(d)) {
                continue;
            }
            String prompt = VistaGlobalStore.pieceOf(zero, "^", 2);
            out.add(ien + "^" + prompt);
        }
        return VistaRpc.RpcResponse.array("ORQQPXRM DIALOG PROMPTS", out);
    }

    // ORQQPXRM GEC DIALOG
    private VistaRpc.RpcResponse pxrmGecDialog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQPXRM GEC DIALOG", "0^No dialog specified");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQPXRM GEC DIALOG", "0^No patient specified");
        }
        return VistaRpc.RpcResponse.single("ORQQPXRM GEC DIALOG", "1^Dialog evaluated");
    }

    // ORQQPXRM GET WH LETTER TYPE
    private VistaRpc.RpcResponse pxrmGetWhLetterType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("WV790403");
        for (String ien : iens) {
            String zero = store.get("WV790403", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPXRM GET WH LETTER TYPE", out);
    }

    // ORQQPXRM MENTAL HEALTH
    private VistaRpc.RpcResponse pxrmMentalHealth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String test = req.arg(0);
        List<String> out = new ArrayList<>();
        if (test != null && !test.isEmpty()) {
            List<String> iens = store.orderIens("YS5");
            for (String ien : iens) {
                String zero = store.get("YS5", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String t = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (test.trim().equals(t)) {
                    out.add(ien + "^" + t);
                }
            }
        }
        out.add("0");
        return VistaRpc.RpcResponse.array("ORQQPXRM MENTAL HEALTH", out);
    }

    // ORQQPXRM MHDLL
    private VistaRpc.RpcResponse pxrmMhdll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPXRM MHDLL", List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("RESULTS^0");
        out.add("SCORES^0");
        return VistaRpc.RpcResponse.array("ORQQPXRM MHDLL", out);
    }

    // ORQQVI1 DETAIL
    private VistaRpc.RpcResponse vitalsDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQVI1 DETAIL", List.of());
        }
        String date1 = req.arg(1);
        String date2 = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add(dfn + "^" + (date1 == null ? "" : date1) + "^" + (date2 == null ? "" : date2));
        return VistaRpc.RpcResponse.array("ORQQVI1 DETAIL", out);
    }

    // ORQQVI1 GRID
    private VistaRpc.RpcResponse vitalsGrid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQVI1 GRID", List.of());
        }
        String date1 = req.arg(1);
        String date2 = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add(dfn + "^" + (date1 == null ? "" : date1) + "^" + (date2 == null ? "" : date2));
        return VistaRpc.RpcResponse.array("ORQQVI1 GRID", out);
    }

    // ORQQXQA PATIENT
    private VistaRpc.RpcResponse xqaPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        if (patient == null || patient.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQXQA PATIENT", List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String zero = store.get("XTV898951", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String pt = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (!patient.trim().equals(pt)) {
                continue;
            }
            String msg = VistaGlobalStore.pieceOf(zero, "^", 3);
            out.add(ien + "^" + msg);
        }
        if (out.isEmpty()) {
            out.add("^No notifications found.");
        }
        return VistaRpc.RpcResponse.array("ORQQXQA PATIENT", out);
    }

    // ORQQXQA USER
    private VistaRpc.RpcResponse xqaUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String zero = store.get("XTV898951", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String msg = VistaGlobalStore.pieceOf(zero, "^", 3);
            out.add(ien + "^" + msg);
        }
        if (out.isEmpty()) {
            out.add("^No notifications found.");
        }
        return VistaRpc.RpcResponse.array("ORQQXQA USER", out);
    }

    // ORRHCO ORDITM
    private VistaRpc.RpcResponse ordItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String xref = req.arg(2);
        if (xref == null || xref.isEmpty()) {
            xref = "B";
        }
        int direction = (dir != null && dir.startsWith("-")) ? -1 : 1;
        List<String> iens = store.orderIens("ORD10143");
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= 44) {
                break;
            }
            String zero = store.get("ORD10143", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (from != null && !from.isEmpty()) {
                int cmp = name.compareTo(from);
                if (direction > 0 && cmp < 0) {
                    continue;
                }
                if (direction < 0 && cmp > 0) {
                    continue;
                }
            }
            String display;
            if ("B".equals(xref)) {
                display = name;
            } else {
                String syn = VistaGlobalStore.pieceOf(zero, "^", 2);
                display = syn.isEmpty() ? name : syn + "  <" + name + ">";
            }
            out.add(ien + "^" + display);
            cnt++;
        }
        return VistaRpc.RpcResponse.array("ORRHCO ORDITM", out);
    }
}