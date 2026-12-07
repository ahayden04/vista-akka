package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S17RpcService implements VistaRpcService {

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
                "ORWPCE PED",
                "ORWPCE PROC",
                "ORWPCE SAVEGAF",
                "ORWPCE SCDIS",
                "ORWPCE SK",
                "ORWPCE TRT",
                "ORWPCE VISIT",
                "ORWPCE XAM",
                "ORWPCE1 NONCOUNT",
                "ORWPCE4 LEX",
                "ORWPCE4 STDCODES",
                "ORWPCE5 REMTAX",
                "ORWPCE5 UCUMLIST",
                "ORWPFSS IS PFSS ACTIVE?",
                "ORWPS MEDHIST",
                "ORWPS REASON",
                "ORWPS1 NEWDLG",
                "ORWPS1 NVADLG",
                "ORWPS1 PICKUP",
                "ORWPT ADMITLST",
                "ORWPT BYWARD",
                "ORWPT CLINRNG",
                "ORWPT DFLTSRC",
                "ORWPT DISCHARGE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWPCE PED" -> ped(req, store);
            case "ORWPCE PROC" -> proc(req, store);
            case "ORWPCE SAVEGAF" -> savegaf(req, store);
            case "ORWPCE SCDIS" -> scdis(req, store);
            case "ORWPCE SK" -> sk(req, store);
            case "ORWPCE TRT" -> trt(req, store);
            case "ORWPCE VISIT" -> visit(req, store);
            case "ORWPCE XAM" -> xam(req, store);
            case "ORWPCE1 NONCOUNT" -> noncount(req, store);
            case "ORWPCE4 LEX" -> lex(req, store);
            case "ORWPCE4 STDCODES" -> stdcodes(req, store);
            case "ORWPCE5 REMTAX" -> remtax(req, store);
            case "ORWPCE5 UCUMLIST" -> ucumlist(req, store);
            case "ORWPFSS IS PFSS ACTIVE?" -> pfssactv(req, store);
            case "ORWPS MEDHIST" -> medhist(req, store);
            case "ORWPS REASON" -> reason(req, store);
            case "ORWPS1 NEWDLG" -> newdlg(req, store);
            case "ORWPS1 NVADLG" -> nvadlg(req, store);
            case "ORWPS1 PICKUP" -> pickup(req, store);
            case "ORWPT ADMITLST" -> admitlst(req, store);
            case "ORWPT BYWARD" -> byward(req, store);
            case "ORWPT CLINRNG" -> clinrng(req, store);
            case "ORWPT DFLTSRC" -> dfltsrc(req, store);
            case "ORWPT DISCHARGE" -> discharge(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ORWPCE PED - education topics for clinic
    private VistaRpc.RpcResponse ped(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = clinic;
        if (store.exists("SC", ien)) {
            String name = store.get("SC", ien, "0");
            if (name != null && !name.isEmpty()) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE PROC - procedures for clinic
    private VistaRpc.RpcResponse proc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.exists("SC", clinic)) {
            String name = store.get("SC", clinic, "0");
            if (name != null && !name.isEmpty()) {
                out.add(clinic + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE SAVEGAF - save GAF score
    private VistaRpc.RpcResponse savegaf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWPCE SCDIS - service connected % and rated disabilities
    private VistaRpc.RpcResponse scdis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("Service Connected: NO");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String scPct = store.piece("DPT", dfn, "0", 3);
        if (scPct != null && !scPct.isEmpty() && !scPct.equals("0")) {
            out.add("Service Connected: " + scPct + "%");
        } else {
            out.add("Service Connected: NO");
        }
        int ilst = 1;
        List<String> disIens = store.orderIens("DPT");
        for (String ien : disIens) {
            String node = store.get("DPT", dfn, ".372");
            if (node == null || node.isEmpty()) {
                break;
            }
            String dis = store.get("DIC4", ien, "0");
            if (dis == null || dis.isEmpty()) {
                continue;
            }
            ilst++;
            out.add(VistaGlobalStore.pieceOf(dis, "^", 1) + " (rated)");
        }
        if (ilst == 1) {
            out.add("Rated Disabilities: NONE STATED");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE SK - skin tests for clinic
    private VistaRpc.RpcResponse sk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.exists("SC", clinic)) {
            String name = store.get("SC", clinic, "0");
            if (name != null && !name.isEmpty()) {
                out.add(clinic + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE TRT - treatments for clinic
    private VistaRpc.RpcResponse trt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.exists("SC", clinic)) {
            String name = store.get("SC", clinic, "0");
            if (name != null && !name.isEmpty()) {
                out.add(clinic + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE VISIT - visit types for clinic
    private VistaRpc.RpcResponse visit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.exists("SC", clinic)) {
            String name = store.get("SC", clinic, "0");
            if (name != null && !name.isEmpty()) {
                out.add(clinic + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE XAM - exams for clinic
    private VistaRpc.RpcResponse xam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.exists("SC", clinic)) {
            String name = store.get("SC", clinic, "0");
            if (name != null && !name.isEmpty()) {
                out.add(clinic + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE1 NONCOUNT - is location a non-count clinic?
    private VistaRpc.RpcResponse noncount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("SC", loc, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String flag = VistaGlobalStore.pieceOf(node, "^", 17);
        return VistaRpc.RpcResponse.single(req.rpcName(), "Y".equals(flag) ? "1" : "0");
    }

    // ORWPCE4 LEX - lexicon lookup
    private VistaRpc.RpcResponse lex(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String app = req.arg(1);
        List<String> out = new ArrayList<>();
        if (x == null || x.isEmpty() || app == null || app.isEmpty()) {
            out.add("-1^No matches found.^" + (app == null ? "" : app));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String searchApp = app;
        if ("CPT".equals(searchApp)) {
            searchApp = "CHP";
        }
        List<String> iens = store.orderIens("DIC4");
        int count = 0;
        for (String ien : iens) {
            String n0 = store.get("DIC4", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            String text = VistaGlobalStore.pieceOf(n0, "^", 1);
            if (text != null && text.toUpperCase().startsWith(x.toUpperCase())) {
                count++;
                out.add(ien + "^" + text + "^" + searchApp + "^^^");
                if (count >= 80) {
                    break;
                }
            }
        }
        if (count == 0) {
            out.add("-1^No matches found.^" + searchApp);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE4 STDCODES - standard codes search
    private VistaRpc.RpcResponse stdcodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String app = req.arg(1);
        List<String> out = new ArrayList<>();
        if (x == null || x.isEmpty() || app == null || app.isEmpty()) {
            out.add("-1^No matches found.^" + (app == null ? "" : app));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("DIC4");
        int count = 0;
        for (String ien : iens) {
            String n0 = store.get("DIC4", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            String text = VistaGlobalStore.pieceOf(n0, "^", 1);
            if (text != null && text.toUpperCase().startsWith(x.toUpperCase())) {
                count++;
                out.add(ien + "^" + text + "^" + app + "^^^");
                if (count >= 80) {
                    break;
                }
            }
        }
        if (count == 0) {
            out.add("-1^No matches found.^" + app);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE5 REMTAX - reminder taxonomies with standard codes
    private VistaRpc.RpcResponse remtax(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("TIU8925");
        int i = 0;
        for (String ien : iens) {
            String n0 = store.get("TIU8925", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            i++;
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPCE5 UCUMLIST - UCUM lookup long list
    private VistaRpc.RpcResponse ucumlist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("TIU89251");
        int count = 0;
        for (String ien : iens) {
            String n0 = store.get("TIU89251", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(n0, "^", 1);
            if (from != null && !from.isEmpty() && name != null && name.compareTo(from) < 0) {
                continue;
            }
            String n1 = store.get("TIU89251", ien, "1");
            count++;
            out.add(ien + "^" + n0 + "^" + VistaGlobalStore.pieceOf(n1 == null ? "" : n1, "^", 1));
            if (count >= 80) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPFSS IS PFSS ACTIVE?
    private VistaRpc.RpcResponse pfssactv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = store.get("XTV898951", "IB*2.0*286", "0");
        if (patch == null || patch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String sw = store.get("XTV898951", "PFSS", "0");
        if (sw == null || sw.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(sw, "^", 1));
    }

    // ORWPS MEDHIST - admin history for a med
    private VistaRpc.RpcResponse medhist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String orifn = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty() || orifn == null || orifn.isEmpty()) {
            out.add("This report is only available using BCMA version 2.0.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String phmid = store.get("OR100", orifn, "4");
        if (phmid == null || phmid.isEmpty() || phmid.contains("P")) {
            out.add("This report is only available using BCMA version 2.0.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String n0 = store.get("OR100", orifn, "0");
        if (n0 == null || n0.isEmpty()) {
            out.add("No Medication Administration History found for the IV order.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("Medication Administration History for order " + orifn);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPS REASON - non-VA med statement/reasons
    private VistaRpc.RpcResponse reason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String n0 = store.get("ORD10143", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPS1 NEWDLG - order dialog info for new medication
    private VistaRpc.RpcResponse newdlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inpat = req.arg(0);
        String key = (inpat != null && !inpat.isEmpty()) ? "i" : "o";
        String x = store.get("ORD10143", "ORWDX NEW MED", key);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0;0;0;0^");
        }
        String ien = VistaGlobalStore.pieceOf(x, "^", 1);
        String x0 = store.get("ORD10143", ien, "0");
        String x5 = store.get("ORD10143", ien, "5");
        String typ = VistaGlobalStore.pieceOf(x0 == null ? "" : x0, "^", 4);
        String dgrp = VistaGlobalStore.pieceOf(x0 == null ? "" : x0, "^", 5);
        String id = VistaGlobalStore.pieceOf(x5 == null ? "" : x5, "^", 5);
        String txt = VistaGlobalStore.pieceOf(x5 == null ? "" : x5, "^", 4);
        String val = ien + ";" + id + ";" + dgrp + ";" + typ + "^" + txt;
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWPS1 NVADLG - order dialog info for non-VA medication
    private VistaRpc.RpcResponse nvadlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("ORD10143");
        String ien = null;
        for (String candidate : iens) {
            String n0 = store.get("ORD10143", candidate, "0");
            if (n0 != null && "PSH OERR".equals(VistaGlobalStore.pieceOf(n0, "^", 1))) {
                ien = candidate;
                break;
            }
        }
        if (ien == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^PSH OERR (Non VA Medications (Documentation)) dialog does not exist");
        }
        String x0 = store.get("ORD10143", ien, "0");
        String x5 = store.get("ORD10143", ien, "5");
        String typ = VistaGlobalStore.pieceOf(x0 == null ? "" : x0, "^", 4);
        String dgrp = VistaGlobalStore.pieceOf(x0 == null ? "" : x0, "^", 5);
        String id = VistaGlobalStore.pieceOf(x5 == null ? "" : x5, "^", 5);
        String txt = VistaGlobalStore.pieceOf(x5 == null ? "" : x5, "^", 4);
        String val = ien + ";" + id + ";" + dgrp + ";" + typ + "^" + txt;
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWPS1 PICKUP - default refill location
    private VistaRpc.RpcResponse pickup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (store.exists("PSRX", "550")) {
            String node = store.get("PSRX", "550", "C");
            if (node != null && !node.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "M");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "W");
    }

    // ORWPT ADMITLST - list of admissions for a patient
    private VistaRpc.RpcResponse admitlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("DPT");
        for (String mov : iens) {
            String x0 = store.get("DPT", dfn, ".101");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String mtime = VistaGlobalStore.pieceOf(x0, "^", 1);
            String ward = VistaGlobalStore.pieceOf(x0, "^", 6);
            String hloc = VistaGlobalStore.pieceOf(x0, "^", 44);
            String locName = "";
            if (ward != null && !ward.isEmpty()) {
                String w0 = store.get("DIC42", ward, "0");
                locName = VistaGlobalStore.pieceOf(w0 == null ? "" : w0, "^", 1);
            }
            out.add(mtime + "^" + hloc + "^" + locName + "^^" + mov + "^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPT BYWARD - patients on a ward
    private VistaRpc.RpcResponse byward(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ward == null || ward.isEmpty() || "0".equals(ward)) {
            out.add("^No ward identified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String w0 = store.get("DIC42", ward, "0");
        if (w0 == null || w0.isEmpty()) {
            out.add("^No ward identified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String wardName = VistaGlobalStore.pieceOf(w0, "^", 1);
        List<String> dfns = store.searchByNamePrefix("DPT", wardName, 100);
        for (String dfn : dfns) {
            String p0 = store.get("DPT", dfn, "0");
            if (p0 == null || p0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(p0, "^", 1);
            String room = store.get("DPT", dfn, ".101");
            out.add(dfn + "^" + name + "^" + (room == null ? "" : room));
        }
        if (out.isEmpty()) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPT CLINRNG - date ranges for clinic appointments
    private VistaRpc.RpcResponse clinrng(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("T;T^Today");
        out.add("T+1;T+1^Tomorrow");
        out.add("T-1;T-1^Yesterday");
        out.add("T-7;T^Past Week");
        out.add("T-31;T^Past Month");
        out.add("S^Specify Date Range...");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWPT DFLTSRC - default patient list source
    private VistaRpc.RpcResponse dfltsrc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String srv = store.get("VA200", duz, "29");
        String val = store.get("XTV898951", "ORLP DEFAULT LIST SOURCE", "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(val, "^", 1));
    }

    // ORWPT DISCHARGE - discharge date/time for admission
    private VistaRpc.RpcResponse discharge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String admitdt = req.arg(1);
        if (admitdt == null || admitdt.isEmpty() || "0".equals(admitdt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node = store.get("DPT", dfn, ".101");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String disch = VistaGlobalStore.pieceOf(node, "^", 1);
        if (disch == null || disch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), disch);
    }
}