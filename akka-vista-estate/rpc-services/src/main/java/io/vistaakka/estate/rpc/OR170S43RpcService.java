package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S43RpcService implements VistaRpcService {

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
                "ORQQPXRM WOMEN HEALTH SAVE",
                "ORRHCR DELETE",
                "ORRHCR SAVDEF",
                "ORSPECAUTH UPDATEORDERSA",
                "ORTO SET UAP FLAG",
                "ORTO SETRVW",
                "ORWCV POLL",
                "ORWCV START",
                "ORWCV STOP",
                "ORWD SAVE",
                "ORWD SIGN",
                "ORWDAL32 LOAD FOR EDIT",
                "ORWDAL32 SAVE ALLERGY",
                "ORWDAL32 SEND BULLETIN",
                "ORWDBA1 RCVORCI",
                "ORWDBA2 ADDPDL",
                "ORWDBA2 DELPDL",
                "ORWDLR32 ABBSPEC",
                "ORWDLR32 ALLSAMP",
                "ORWDLR32 ALLSPEC",
                "ORWDLR32 DEF",
                "ORWDLR32 GET LAB TIMES",
                "ORWDLR32 IC DEFAULT",
                "ORWDLR32 IC VALID");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORQQPXRM WOMEN HEALTH SAVE" -> womenHealthSave(req, store);
            case "ORRHCR DELETE" -> rhcrDelete(req, store);
            case "ORRHCR SAVDEF" -> rhcrSavDef(req, store);
            case "ORSPECAUTH UPDATEORDERSA" -> specAuthUpdate(req, store);
            case "ORTO SET UAP FLAG" -> setUapFlag(req, store);
            case "ORTO SETRVW" -> setRvw(req, store);
            case "ORWCV POLL" -> wcvPoll(req, store);
            case "ORWCV START" -> wcvStart(req, store);
            case "ORWCV STOP" -> wcvStop(req, store);
            case "ORWD SAVE" -> wdSave(req, store);
            case "ORWD SIGN" -> wdSign(req, store);
            case "ORWDAL32 LOAD FOR EDIT" -> al32LoadForEdit(req, store);
            case "ORWDAL32 SAVE ALLERGY" -> al32SaveAllergy(req, store);
            case "ORWDAL32 SEND BULLETIN" -> al32SendBulletin(req, store);
            case "ORWDBA1 RCVORCI" -> ba1RcvOrci(req, store);
            case "ORWDBA2 ADDPDL" -> ba2AddPdl(req, store);
            case "ORWDBA2 DELPDL" -> ba2DelPdl(req, store);
            case "ORWDLR32 ABBSPEC" -> lr32AbbSpec(req, store);
            case "ORWDLR32 ALLSAMP" -> lr32AllSamp(req, store);
            case "ORWDLR32 ALLSPEC" -> lr32AllSpec(req, store);
            case "ORWDLR32 DEF" -> lr32Def(req, store);
            case "ORWDLR32 GET LAB TIMES" -> lr32GetLabTimes(req, store);
            case "ORWDLR32 IC DEFAULT" -> lr32IcDefault(req, store);
            case "ORWDLR32 IC VALID" -> lr32IcValid(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse womenHealthSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String result = req.arg(0);
        if (result == null || result.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No result data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Saved");
    }

    private VistaRpc.RpcResponse rhcrDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No record specified");
        }
        if (!store.exists("ORD10221", da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Deleted");
    }

    private VistaRpc.RpcResponse rhcrSavDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String def = req.arg(0);
        if (def == null || def.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Name of report not found");
        }
        String displayText = null;
        String name = null;
        for (String line : def.split("\\^")) {
            if (line == null) {
                continue;
            }
            int eq = line.indexOf('=');
            if (eq <= 0) {
                continue;
            }
            String nam = line.substring(0, eq);
            String val = line.substring(eq + 1);
            if ("DisplayText".equals(nam)) {
                displayText = val;
            } else if ("Name".equals(nam)) {
                name = val;
            }
        }
        if (displayText == null || displayText.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Name of report not found");
        }
        String rnm = "RPTU" + req.duz() + " " + displayText.toUpperCase();
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + rnm);
    }

    private VistaRpc.RpcResponse specAuthUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String json = req.arg(0);
        if (json == null || json.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("error^No input data"));
        }
        List<String> out = new ArrayList<>();
        if (!json.contains("patientId")) {
            out.add("error^Patient Id not found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("success^true");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse setUapFlag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flag = req.arg(0);
        int uap = 0;
        if (flag != null && !flag.isEmpty()) {
            try {
                uap = Integer.parseInt(flag.trim());
            } catch (NumberFormatException e) {
                uap = 0;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(uap >= 0 ? 1 : 0));
    }

    private VistaRpc.RpcResponse setRvw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rvw = req.arg(0);
        String orien = req.arg(1);
        if (orien == null || orien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (rvw == null || rvw.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("OR100", orien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse wcvPoll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ip = req.arg(1);
        String hwnd = req.arg(2);
        if (dfn == null || dfn.isEmpty() || ip == null || ip.isEmpty() || hwnd == null || hwnd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node = "ORWCV " + ip + "-" + hwnd + "-" + dfn;
        List<String> out = new ArrayList<>();
        String storedDfn = store.get("XTMP", node, "DFN");
        if (storedDfn == null || storedDfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!storedDfn.equals(dfn)) {
            out.add("~DONE=1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String done = store.get("XTMP", node, "DONE");
        if (done != null && !done.isEmpty()) {
            out.add("~DONE=1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse wcvStart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ip = req.arg(1);
        String hwnd = req.arg(2);
        if (dfn == null || dfn.isEmpty() || ip == null || ip.isEmpty() || hwnd == null || hwnd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node = "ORWCV " + ip + "-" + hwnd + "-" + dfn;
        String existing = store.get("XTMP", node, "0");
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse wcvStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ip = req.arg(1);
        String hwnd = req.arg(2);
        if (dfn == null || dfn.isEmpty() || ip == null || ip.isEmpty() || hwnd == null || hwnd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse wdSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(2);
        String dlg = req.arg(3);
        String action = req.arg(4);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (action == null || action.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String cat = "";
        String dlgName = store.piece("ORD10141", dlg, "0", 1);
        if ("PSO OERR".equals(dlgName)) {
            cat = "O";
        } else if ("PSJ OR PAT OE".equals(dlgName)) {
            cat = "I";
        }
        List<String> out = new ArrayList<>();
        out.add("CAT^" + cat);
        out.add("LOC^" + (loc == null ? "" : loc));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse wdSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(2);
        String signList = req.arg(3);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        if (signList == null || signList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] entries = signList.split("\\^");
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String orifn = VistaGlobalStore.pieceOf(entry, ";", 1);
            if (orifn == null || orifn.isEmpty()) {
                continue;
            }
            out.add(orifn);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse al32LoadForEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oralien = req.arg(0);
        if (oralien == null || oralien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        int ien;
        try {
            ien = Integer.parseInt(oralien.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (ien == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", oralien, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse al32SaveAllergy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oralien = req.arg(0);
        String ordfn = req.arg(1);
        String edited = req.arg(2);
        if (ordfn == null || ordfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (edited == null || edited.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (edited.contains("GMRAERR=YES")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        if (edited.contains("GMRANKA=YES")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse al32SendBulletin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String dfn = req.arg(1);
        String text = req.arg(2);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ba1RcvOrci(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String diag = req.arg(0);
        if (diag == null || diag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String[] entries = diag.split("\\^");
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String orien = VistaGlobalStore.pieceOf(entry, ";", 1);
            if (orien == null || orien.isEmpty()) {
                continue;
            }
            if (!orien.matches("\\d+")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ba2AddPdl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orcien = req.arg(0);
        String ordxa = req.arg(1);
        if (orcien == null || orcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ordxa == null || ordxa.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ba2DelPdl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orcien = req.arg(0);
        String ordxa = req.arg(1);
        if (orcien == null || orcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ordxa == null || ordxa.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse lr32AbbSpec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("LAB61");
        int idx = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("LAB61", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            idx++;
            out.add(idx + "^" + ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lr32AllSamp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~CollSamp");
        List<String> iens = store.orderIens("LAB62");
        int idx = 0;
        Map<String, String> specimens = new LinkedHashMap<>();
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x0 = store.get("LAB62", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String sampName = VistaGlobalStore.pieceOf(x0, "^", 1);
            String specPtr = VistaGlobalStore.pieceOf(x0, "^", 2);
            String tubeTop = VistaGlobalStore.pieceOf(x0, "^", 3);
            String labCollect = VistaGlobalStore.pieceOf(x0, "^", 7);
            String specName = "";
            if (specPtr != null && !specPtr.isEmpty()) {
                specName = store.piece("LAB61", specPtr, "0", 1);
                if (specName == null) {
                    specName = "";
                }
                specimens.put(specPtr, specName);
            }
            idx++;
            out.add("i^" + ien + "^" + sampName + "^" + specPtr + "^" + tubeTop + "^^^" + labCollect + "^^" + specName);
        }
        out.add("~Specimens");
        for (Map.Entry<String, String> e : specimens.entrySet()) {
            out.add(e.getKey() + "^" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lr32AllSpec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("LAB61");
        int cnt = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (cnt >= 44) {
                break;
            }
            String x0 = store.get("LAB61", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x0, "^", 1);
            String abbr = VistaGlobalStore.pieceOf(x0, "^", 2);
            cnt++;
            out.add(ien + "^" + name + "  (" + abbr + ")");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lr32Def(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~ShortList");
        out.add("~Lab Collection Times");
        out.add("~Ward Collection Times");
        out.add("~Send Patient Times");
        out.add("~Collection Types");
        out.add("~Default Urgency");
        out.add("~Schedules");
        out.add("~Common");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lr32GetLabTimes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ordate = req.arg(0);
        String orloc = req.arg(1);
        List<String> out = new ArrayList<>();
        if (ordate == null || ordate.isEmpty() || orloc == null || orloc.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String orda = VistaGlobalStore.pieceOf(ordate, ".", 1);
        if (orda == null || orda.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lr32IcDefault(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        if (div == null || div.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse lr32IcValid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortime = req.arg(0);
        if (ortime == null || ortime.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String datePart = VistaGlobalStore.pieceOf(ortime, ".", 1);
        String timePart = VistaGlobalStore.pieceOf(ortime, ".", 2);
        if (datePart == null || datePart.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String normalized = datePart + "." + (timePart == null ? "" : timePart);
        return VistaRpc.RpcResponse.single(req.rpcName(), normalized);
    }
}