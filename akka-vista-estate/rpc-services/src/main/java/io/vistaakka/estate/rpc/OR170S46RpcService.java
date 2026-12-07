package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S46RpcService implements VistaRpcService {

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
                "ORWDXR RNWFLDS",
                "ORWDXR01 CANCHG",
                "ORWDXR01 ISSPLY",
                "ORWDXR01 OXDATA",
                "ORWDXR01 SAVCHG",
                "ORWDXR01 WARN",
                "ORWLRAP1 CONFIG",
                "ORWOR1 SETDTEXT",
                "ORWOR1 SIG",
                "ORWPCE DELETE",
                "ORWPCE GET SET OF CODES",
                "ORWPCE SAVE",
                "ORWPT DIEDON",
                "ORWPT SELECT",
                "ORWPT16 DEMOG",
                "ORWRA DEFAULT EXAM SETTINGS",
                "ORWRA IMAGING EXAMS",
                "ORWRA IMAGING EXAMS1",
                "ORWRA REPORT TEXT",
                "ORWRA REPORT TEXT1",
                "ORWRP GET DEFAULT PRINTER",
                "ORWRP SAVE DEFAULT PRINTER",
                "ORWRP WINPRINT DEFAULT",
                "ORWSR SAVE SURG CONTEXT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWDXR RNWFLDS" -> rnwflds(req, store);
            case "ORWDXR01 CANCHG" -> canchg(req, store);
            case "ORWDXR01 ISSPLY" -> issply(req, store);
            case "ORWDXR01 OXDATA" -> oxdata(req, store);
            case "ORWDXR01 SAVCHG" -> savchg(req, store);
            case "ORWDXR01 WARN" -> warn(req, store);
            case "ORWLRAP1 CONFIG" -> config(req, store);
            case "ORWOR1 SETDTEXT" -> setdtext(req, store);
            case "ORWOR1 SIG" -> sig(req, store);
            case "ORWPCE DELETE" -> pceDelete(req, store);
            case "ORWPCE GET SET OF CODES" -> getSet(req, store);
            case "ORWPCE SAVE" -> pceSave(req, store);
            case "ORWPT DIEDON" -> diedon(req, store);
            case "ORWPT SELECT" -> select(req, store);
            case "ORWPT16 DEMOG" -> demog(req, store);
            case "ORWRA DEFAULT EXAM SETTINGS" -> getDef(req, store);
            case "ORWRA IMAGING EXAMS" -> exams(req, store, false);
            case "ORWRA IMAGING EXAMS1" -> exams(req, store, true);
            case "ORWRA REPORT TEXT" -> reportText(req, store);
            case "ORWRA REPORT TEXT1" -> reportText(req, store);
            case "ORWRP GET DEFAULT PRINTER" -> getDfPrt(req, store);
            case "ORWRP SAVE DEFAULT PRINTER" -> savDfPrt(req, store);
            case "ORWRP WINPRINT DEFAULT" -> winDflt(req, store);
            case "ORWSR SAVE SURG CONTEXT" -> svSurCtx(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse rnwflds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String ifn = firstPiece(orifn, ";");
        if (ifn.isEmpty() || !store.exists("OR100", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^^^^^^");
        }
        String x0 = store.get("OR100", ifn, "0");
        String pkg = VistaGlobalStore.pieceOf(x0, "^", 14);
        String pkgName = "";
        if (!pkg.isEmpty() && store.exists("DIC4", pkg)) {
            pkgName = VistaGlobalStore.pieceOf(store.get("DIC4", pkg, "0"), "^", 2);
            if (pkgName.length() > 2) {
                pkgName = pkgName.substring(0, 2);
            }
        }
        String renewType = "OR".equals(pkgName) ? "999" : "0";
        String refills = store.piece("OR100", ifn, "4.5", 1);
        String pickup = store.piece("OR100", ifn, "4.5", 1);
        String supply = store.piece("OR100", ifn, "4.5", 1);
        String qty = store.piece("OR100", ifn, "4.5", 1);
        String line = renewType + "^^^^" + refills + "^" + pickup + "^" + supply + "^" + qty;
        return VistaRpc.RpcResponse.single(req.rpcName(), line);
    }

    private VistaRpc.RpcResponse canchg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String ifn = firstPiece(orifn, ";");
        if (ifn.isEmpty() || !store.exists("OR100", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String grp = store.piece("OR100", ifn, "0", 11);
        String rel = store.piece("OR100", ifn, "3", 3);
        String type = store.piece("OR100", ifn, "3", 11);
        String lstAct = store.piece("OR100", ifn, "3", 7);
        String sig = store.piece("OR100", ifn, "8," + lstAct, 4);
        boolean ok = "2".equals(type) && "2".equals(sig);
        return VistaRpc.RpcResponse.single(req.rpcName(), ok ? "1" : "0");
    }

    private VistaRpc.RpcResponse issply(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlgid = req.arg(0);
        String qodlg = req.arg(1);
        if (dlgid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ifn = dlgid.startsWith("X") ? dlgid.substring(1) : dlgid;
        if (ifn.isEmpty() || !store.exists("ORD10141", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = VistaGlobalStore.pieceOf(store.get("ORD10141", ifn, "0"), "^", 1);
        boolean isSupply = "PSO SUPPLY".equals(name);
        boolean q = "1".equals(qodlg);
        return VistaRpc.RpcResponse.single(req.rpcName(), (isSupply || q) ? "1" : "");
    }

    private VistaRpc.RpcResponse oxdata(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien.isEmpty() || !store.exists("OR100", orien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dispId = store.piece("OR100", orien, "0", 11);
        String drugId = store.get("OR100", orien, "4.5");
        String oiId = store.get("OR100", orien, "4.5");
        String result = dispId + "^" + drugId + "^" + oiId;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse savchg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        String parm1 = req.arg(1);
        String parm2 = req.arg(2);
        String ifn = firstPiece(orid, ";");
        if (ifn.isEmpty() || !store.exists("OR100", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String act = VistaGlobalStore.pieceOf(orid, ";", 2);
        if (act.isEmpty()) {
            act = "1";
        }
        String refills = store.get("OR100", ifn, "4.5");
        String pickup = store.get("OR100", ifn, "4.5");
        String result = "1^" + parm1 + "^" + parm2 + "^" + refills + "^" + pickup + "^" + act;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse warn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String action = req.arg(1);
        String ifn = firstPiece(orifn, ";");
        if (ifn.isEmpty() || !store.exists("OR100", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String titr = store.piece("OR100", ifn, "0", 1);
        boolean isTitr = "1".equals(titr);
        if (!isTitr) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String msg = switch (action) {
            case "RW" -> "1^This prescription has been marked as a titration order. Creating a COPY of the order will repeat the titration instructions. If you only want to copy the maintenance portion, please use the RENEW action. Do you wish to proceed? ";
            case "XX" -> "1^This prescription has been marked as a titration order. Do you wish to proceed? ";
            case "RN" -> "1^This prescription has been marked as a titration order. Only the maintenance portion of the RX will be renewed. If you want to re-titrate, please use the COPY action. ";
            default -> "0";
        };
        return VistaRpc.RpcResponse.single(req.rpcName(), msg);
    }

    private VistaRpc.RpcResponse config(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String ien = req.arg(1);
        if (ien.isEmpty() || typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0");
        if (!store.exists("ORD10145", ien)) {
            lines.add("DEFAULT^" + typ);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if ("O".equals(typ)) {
            String od = store.get("ORD10145", ien, "1");
            lines.add("O^" + (od == null ? "" : od));
        } else if ("OCM".equals(typ)) {
            lines.add(store.get("ORD10145", ien, "4"));
        } else if ("P".equals(typ) || typ.startsWith("PG;")) {
            String pg = store.get("ORD10145", ien, "2");
            lines.add("P^" + (pg == null ? "" : pg));
        } else if (typ.startsWith("SP;")) {
            String sp = store.get("ORD10145", ien, "3");
            lines.add("SP^" + (sp == null ? "" : sp));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse setdtext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String order = req.arg(0);
        String ordea = req.arg(1);
        String signer = req.arg(2);
        String ifn = firstPiece(order, ";");
        String act = VistaGlobalStore.pieceOf(order, ";", 2);
        if (ifn.isEmpty() || ordea.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Digital Text failed to build");
        }
        if (signer.isEmpty()) {
            signer = req.duz();
        }
        String existing = store.get("OR100", ifn, "8," + act + ",.2");
        String result = existing == null ? "0" : existing;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse sig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        String hash = req.arg(1);
        String dfn = req.arg(6);
        String ifn = firstPiece(id, ";");
        if (ifn.isEmpty() || hash.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String existing = store.get("ORPA10152", ifn, "0");
        if (existing != null && VistaGlobalStore.pieceOf(existing, "^", 3).equals(hash)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String result = "1^" + ifn + "^" + hash + "^" + (dfn == null ? "" : dfn);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse pceDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vstr = req.arg(0);
        String dfn = req.arg(1);
        String visit = req.arg(2);
        if (visit.isEmpty() && (dfn.isEmpty() || vstr.isEmpty())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!visit.isEmpty()) {
            try {
                if (Long.parseLong(visit) < 0) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "0");
                }
            } catch (NumberFormatException e) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
        }
        String result = "1^" + (visit.isEmpty() ? vstr : visit);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse getSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String nullFlag = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (file.isEmpty() || field.isEmpty()) {
            if ("1".equals(nullFlag)) {
                lines.add("@^(None selected)");
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String pointer = store.get("DIC4", file, field);
        if (pointer != null && !pointer.isEmpty()) {
            String[] parts = pointer.split(";");
            int idx = 1;
            for (String part : parts) {
                if (part.isEmpty()) {
                    continue;
                }
                String code = VistaGlobalStore.pieceOf(part, ":", 1);
                String text = VistaGlobalStore.pieceOf(part, ":", 2);
                lines.add(code + "^" + text);
                idx++;
            }
        }
        if ("1".equals(nullFlag)) {
            lines.add(0, "@^(None selected)");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pceSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pcelist = req.arg(0);
        String noteIen = req.arg(1);
        String orloc = req.arg(2);
        if (pcelist == null || pcelist.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No PCE data");
        }
        String vstr = VistaGlobalStore.pieceOf(pcelist, "^", 4);
        String result = "1^" + vstr + "^" + noteIen + "^" + orloc;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse diedon(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dod = store.piece("DPT", dfn, ".35", 1);
        if (dod == null || dod.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dod);
    }

    private VistaRpc.RpcResponse select(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^^^^^Patient is unknown to CPRS.");
        }
        String x = store.get("DPT", dfn, "0");
        String name = VistaGlobalStore.pieceOf(x, "^", 1);
        String sex = VistaGlobalStore.pieceOf(x, "^", 2);
        String dob = VistaGlobalStore.pieceOf(x, "^", 3);
        String ssn = VistaGlobalStore.pieceOf(x, "^", 9);
        String loc = store.get("DPT", dfn, ".1");
        String room = store.get("DPT", dfn, ".101");
        String line = name + "^" + sex + "^" + dob + "^" + ssn + "^^" + (loc == null ? "" : loc)
                + "^" + (room == null ? "" : room);
        return VistaRpc.RpcResponse.single(req.rpcName(), line);
    }

    private VistaRpc.RpcResponse demog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x = store.get("DPT", dfn, "0");
        String name = VistaGlobalStore.pieceOf(x, "^", 1);
        String sex = VistaGlobalStore.pieceOf(x, "^", 2);
        String dob = VistaGlobalStore.pieceOf(x, "^", 3);
        String ssn = VistaGlobalStore.pieceOf(x, "^", 9);
        String ward = store.get("DPT", dfn, ".1");
        String room = store.get("DPT", dfn, ".101");
        String line = name + "^" + sex + "^" + dob + "^" + ssn + "^^" + (ward == null ? "" : ward)
                + "^" + (room == null ? "" : room);
        return VistaRpc.RpcResponse.single(req.rpcName(), line);
    }

    private VistaRpc.RpcResponse getDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String context = store.get("XTV898951", "ORCH CONTEXT REPORTS", "0");
        if (context == null || context.isEmpty()) {
            context = "T-36500;T;;;100";
        }
        String beg = VistaGlobalStore.pieceOf(context, ";", 1);
        String end = VistaGlobalStore.pieceOf(context, ";", 2);
        String max = VistaGlobalStore.pieceOf(context, ";", 5);
        if (max.isEmpty()) {
            max = "100";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), beg + "^" + end + "^" + max);
    }

    private VistaRpc.RpcResponse exams(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean v1) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String mag = store.get("MAG2005", dfn, "0");
        if (mag != null && !mag.isEmpty()) {
            lines.add("1^" + mag);
        }
        if (v1) {
            lines.add(0, "0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String examId = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || examId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String id = examId.replace("-", "^");
        String report = store.get("MAG20061", id, "0");
        if (report != null && !report.isEmpty()) {
            lines.add(report);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getDfPrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String win = store.get("XTV898951", "ORWDP WINPRINT DEFAULT", "0");
        if ("1".equals(win)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "WIN;Windows Printer");
        }
        String ien = store.get("XTV898951", "ORWDP DEFAULT PRINTER", "0");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.get("XTV898951", ien, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + ";" + (name == null ? "" : name));
    }

    private VistaRpc.RpcResponse savDfPrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ordev = req.arg(0);
        if (ordev == null || ordev.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String win = "WIN".equals(ordev) ? "Y" : "N";
        String result = "1^" + win + "^" + ordev;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse winDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String win = store.get("XTV898951", "ORWDP WINPRINT DEFAULT", "0");
        if (win == null || win.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), win);
    }

    private VistaRpc.RpcResponse svSurCtx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orctxt = req.arg(0);
        if (orctxt == null || orctxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String existing = store.get("XTV898951", "ORCH CONTEXT SURGERY", "0");
        String result = existing == null ? "1^" + orctxt : "1^" + orctxt + "^" + existing;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private static String firstPiece(String s, String delim) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        int idx = s.indexOf(delim);
        return idx < 0 ? s : s.substring(0, idx);
    }
}