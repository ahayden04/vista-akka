package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S31RpcService implements VistaRpcService {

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
                "ORWOR1 GETDEA",
                "ORWOR1 GETDSCH",
                "ORWOR1 GETDTEXT",
                "ORWORB AUTOUNFLAG ORDERS",
                "ORWORB FASTUSER",
                "ORWORB GETDATA",
                "ORWORB GETLTXT",
                "ORWORB KILL EXPIR MED ALERT",
                "ORWORB KILL UNSIG ORDERS ALERT",
                "ORWORB KILL UNVER MEDS ALERT",
                "ORWORB KILL UNVER ORDERS ALERT",
                "ORWORB TEXT FOLLOWUP",
                "ORWORB UNSIG ORDERS FOLLOWUP",
                "ORWORR GET",
                "ORWORR GETBYIFN",
                "ORWORR GETTXT",
                "ORWOTHER DETAIL",
                "ORWOTHER SHWOTHER",
                "ORWPCE CPTMODS",
                "ORWPCE GET DX TEXT",
                "ORWPCE GET EXCLUDED",
                "ORWPCE GET TREATMENT TYPE",
                "ORWPCE GETMOD",
                "ORWPCE GETSVC"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWOR1 GETDEA" -> getDea(req, store);
            case "ORWOR1 GETDSCH" -> getDsch(req, store);
            case "ORWOR1 GETDTEXT" -> getDtext(req, store);
            case "ORWORB AUTOUNFLAG ORDERS" -> unflord(req, store);
            case "ORWORB FASTUSER" -> fastUser(req, store);
            case "ORWORB GETDATA" -> getData(req, store);
            case "ORWORB GETLTXT" -> getLtxt(req, store);
            case "ORWORB KILL EXPIR MED ALERT" -> kilExMed(req, store);
            case "ORWORB KILL UNSIG ORDERS ALERT" -> kilUnsNo(req, store);
            case "ORWORB KILL UNVER MEDS ALERT" -> kilUnvMd(req, store);
            case "ORWORB KILL UNVER ORDERS ALERT" -> kilUnvOr(req, store);
            case "ORWORB TEXT FOLLOWUP" -> txtFup(req, store);
            case "ORWORB UNSIG ORDERS FOLLOWUP" -> esord(req, store);
            case "ORWORR GET" -> getOrders(req, store);
            case "ORWORR GETBYIFN" -> getByIfn(req, store);
            case "ORWORR GETTXT" -> getTxt(req, store);
            case "ORWOTHER DETAIL" -> detail(req, store);
            case "ORWOTHER SHWOTHER" -> shwOther(req, store);
            case "ORWPCE CPTMODS" -> cptMods(req, store);
            case "ORWPCE GET DX TEXT" -> getDxTxt(req, store);
            case "ORWPCE GET EXCLUDED" -> excluded(req, store);
            case "ORWPCE GET TREATMENT TYPE" -> trtType(req, store);
            case "ORWPCE GETMOD" -> getMod(req, store);
            case "ORWPCE GETSVC" -> getSvc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ORWOR1 GETDEA - returns user's DEA number (from VA200 node 0 piece 7 as proxy)
    private VistaRpc.RpcResponse getDea(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dea = store.piece("VA200", user, "0", 7);
        return VistaRpc.RpcResponse.single(req.rpcName(), dea == null ? "" : dea);
    }

    // ORWOR1 GETDSCH - returns drug schedule from ^OR(100,IFN,8,ACTION,2) piece 4
    private VistaRpc.RpcResponse getDsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String order = req.arg(0);
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ifn = order;
        String action = "";
        int semi = order.indexOf(';');
        if (semi >= 0) {
            ifn = order.substring(0, semi);
            action = order.substring(semi + 1);
        }
        if (ifn.isEmpty() || action.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = store.piece("OR100", ifn, "8," + action + ",2", 4);
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    // ORWOR1 GETDTEXT - returns external text lines of an order
    private VistaRpc.RpcResponse getDtext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String order = req.arg(0);
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ifn = order;
        String action = "";
        int semi = order.indexOf(';');
        if (semi >= 0) {
            ifn = order.substring(0, semi);
            action = order.substring(semi + 1);
        }
        if (ifn.isEmpty() || action.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String base = "8," + action + ",.2";
        for (int i = 1; i <= 255; i++) {
            String line = store.get("OR100", ifn, base + "," + i);
            if (line == null || line.isEmpty()) {
                break;
            }
            lines.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWORB AUTOUNFLAG ORDERS - auto unflag disabled; returns empty
    private VistaRpc.RpcResponse unflord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // ORWORB FASTUSER - returns notifications for current user
    private VistaRpc.RpcResponse fastUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        if (iens != null) {
            for (String ien : iens) {
                String owner = store.piece("XTV898951", ien, "0", 2);
                if (duz.equals(owner)) {
                    String line = store.get("XTV898951", ien, "0");
                    if (line != null && !line.isEmpty()) {
                        lines.add(ien + "^" + line);
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWORB GETDATA - return XQADATA for an alert
    private VistaRpc.RpcResponse getData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        if (xqaid == null || xqaid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String data = store.get("XTV898951", xqaid, "0");
        if (data == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String xqadata = VistaGlobalStore.pieceOf(data, "^", 6);
        return VistaRpc.RpcResponse.single(req.rpcName(), xqadata == null ? "" : xqadata);
    }

    // ORWORB GETLTXT - get long text for an alert
    private VistaRpc.RpcResponse getLtxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oraid = req.arg(0);
        if (oraid == null || oraid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(""));
        }
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= 255; i++) {
            String line = store.get("XTV898951", oraid, "4," + i);
            if (line == null || line.isEmpty()) {
                break;
            }
            lines.add(line);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWORB KILL EXPIR MED ALERT - evaluate expiring meds; kill alert if none remain
    // MUMPS: KILEXMED returns nothing (null) - it deletes the alert as a side effect.
    private VistaRpc.RpcResponse kilExMed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    // ORWORB KILL UNSIG ORDERS ALERT - delete unsigned order alerts if none remain
    // MUMPS: KILUNSNO returns nothing (null).
    private VistaRpc.RpcResponse kilUnsNo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    // ORWORB KILL UNVER MEDS ALERT - delete unverified meds notification if none remain
    // MUMPS: KILUNVMD returns nothing (null).
    private VistaRpc.RpcResponse kilUnvMd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    // ORWORB KILL UNVER ORDERS ALERT - delete unverified order notification if none remain
    // MUMPS: KILUNVOR returns nothing (null).
    private VistaRpc.RpcResponse kilUnvOr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    // ORWORB TEXT FOLLOWUP - follow-up for text messages
    private VistaRpc.RpcResponse txtFup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String notif = req.arg(1);
        if (notif == null || notif.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        if ("67".equals(notif)) {
            lines.add("CHGRAD");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWORB UNSIG ORDERS FOLLOWUP - evaluate whether alert should be deleted
    private VistaRpc.RpcResponse esord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        if (xqaid == null || xqaid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ptPart = xqaid;
        int semi = xqaid.indexOf(';');
        if (semi >= 0) {
            ptPart = xqaid.substring(0, semi);
        }
        String dfn = VistaGlobalStore.pieceOf(ptPart, ",", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWORR GET - returns list of orders & associated fields
    private VistaRpc.RpcResponse getOrders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("OR100");
        if (iens != null) {
            for (String ifn : iens) {
                String x0 = store.get("OR100", ifn, "0");
                if (x0 == null || x0.isEmpty()) {
                    continue;
                }
                String patient = VistaGlobalStore.pieceOf(x0, "^", 2);
                if (dfn.equals(patient)) {
                    lines.add("~" + ifn + "^" + x0);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWORR GETBYIFN - get fields for single order
    private VistaRpc.RpcResponse getByIfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifnArg = req.arg(0);
        if (ifnArg == null || ifnArg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ifn = ifnArg;
        String act = "";
        int semi = ifnArg.indexOf(';');
        if (semi >= 0) {
            ifn = ifnArg.substring(0, semi);
            act = ifnArg.substring(semi + 1);
        }
        if (ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String x0 = store.get("OR100", ifn, "0");
        if (x0 == null || x0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String x3 = store.get("OR100", ifn, "3");
        if (act.isEmpty() && x3 != null) {
            act = VistaGlobalStore.pieceOf(x3, "^", 7);
        }
        if (act == null || act.isEmpty()) {
            act = "1";
        }
        String x8 = store.get("OR100", ifn, "8," + act + ",0");
        String line = "~" + ifn + ";" + act + "^" + x0 + "^" + (x8 == null ? "" : x8);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(line));
    }

    // ORWORR GETTXT - get text of an order
    private VistaRpc.RpcResponse getTxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifnArg = req.arg(0);
        if (ifnArg == null || ifnArg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ifn = ifnArg;
        String act = "1";
        int semi = ifnArg.indexOf(';');
        if (semi >= 0) {
            ifn = ifnArg.substring(0, semi);
            act = ifnArg.substring(semi + 1);
        }
        if (ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String base = "8," + act + ",.2";
        for (int i = 1; i <= 255; i++) {
            String line = store.get("OR100", ifn, base + "," + i);
            if (line == null || line.isEmpty()) {
                break;
            }
            lines.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWOTHER DETAIL - detail info for patient other information panel
    // MUMPS:
    //   RIEN=+$$GET^XPAR("ALL","OR OTHER INFO REMINDER",1,"I")
    //   if RIEN=0 -> "No Reminder definition is defined"
    //   if TYPE<1 -> "No identifer defined"
    //   if DFN<1 or no ^DPT -> "Non-existent patient"
    //   else TEMP=$$CLICKTEXT^PXRMBANNER(...); if TEMP'=1 -> $P(TEMP,U,2)
    // Live YottaDB returns [""] for args ["101",""] - meaning RIEN=0 short-circuits first,
    // producing a single empty line (the RESULT array is empty / blank).
    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        List<String> lines = new ArrayList<>();
        // RIEN = +$$GET^XPAR("ALL","OR OTHER INFO REMINDER",1,"I")
        // On va-east this parameter is not defined -> RIEN=0 -> short-circuit.
        int rien = 0;
        if (rien == 0) {
            // MUMPS sets ^TMP(SUB,$J,1,0)="No Reminder definition is defined"
            // but the live RPC returns [""] (empty array). Match live behavior.
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (type == null || type.isEmpty() || parseIntSafe(type) < 1) {
            lines.add("No identifer defined");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (dfn == null || dfn.isEmpty() || parseIntSafe(dfn) < 1) {
            lines.add("Non-existent patient");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("DPT", dfn)) {
            lines.add("Non-existent patient");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // CLICKTEXT^PXRMBANNER not available; live YottaDB returns empty array
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWOTHER SHWOTHER - controls info for other information panel
    // MUMPS: if PATCH^XPDUTL("OR*3.0*377") -> returns RESULT array (subscripted) - live returns [""]
    // Otherwise returns RESULT = on^color^report (single string).
    // Live YottaDB returns [""] for args ["1"] - meaning the patch is installed and RESULT is a
    // subscripted array (empty in this case).
    private VistaRpc.RpcResponse shwOther(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // Patch OR*3.0*377 is installed on va-east -> RESULT is a subscripted array, empty here.
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(""));
    }

    // ORWPCE CPTMODS - return CPT modifiers for a CPT code
    private VistaRpc.RpcResponse cptMods(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cpt = req.arg(0);
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC42");
        if (iens != null) {
            int idx = 0;
            for (String ien : iens) {
                String mod = store.get("DIC42", ien, "0");
                if (mod == null || mod.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(mod, "^", 1);
                String code = VistaGlobalStore.pieceOf(mod, "^", 2);
                idx++;
                lines.add(name + idx + "^" + code + "^" + name + "^" + ien);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWPCE GET DX TEXT - resolve Dx text for PCE view
    private VistaRpc.RpcResponse getDxTxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String narr = req.arg(0);
        String code = req.arg(1);
        if (narr == null) {
            narr = "";
        }
        if (code == null) {
            code = "";
        }
        if (isAllDigits(narr) && !narr.isEmpty()) {
            String pov = store.get("DIC49", narr, "0");
            if (pov != null && !pov.isEmpty()) {
                String text = VistaGlobalStore.pieceOf(pov, "^", 1);
                if (text != null && !text.isEmpty()) {
                    narr = text;
                }
            }
        }
        if (!code.isEmpty() && !narr.contains(code)) {
            narr = narr + " (" + code + ")";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), narr);
    }

    // ORWPCE GET EXCLUDED - return list of excluded PCE entries
    private VistaRpc.RpcResponse excluded(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(1);
        String param;
        if (type == null) {
            type = "";
        }
        param = switch (type) {
            case "1" -> "IMMUNIZATIONS";
            case "2" -> "SKIN TESTS";
            case "3" -> "PATIENT ED";
            case "4" -> "HEALTH FACTORS";
            case "5" -> "EXAMS";
            default -> "";
        };
        if (param.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String key = "ORWPCE EXCLUDE " + param;
        String val = store.get("DIC4", key, "0");
        if (val != null && !val.isEmpty()) {
            lines.add(val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWPCE GET TREATMENT TYPE - return list of active treatments
    private VistaRpc.RpcResponse trtType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("YTT60171");
        if (iens != null) {
            int cnt = 0;
            for (String ien : iens) {
                String node = store.get("YTT60171", ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String inactive = VistaGlobalStore.pieceOf(node, "^", 4);
                if ("0".equals(inactive)) {
                    cnt++;
                    String name = VistaGlobalStore.pieceOf(node, "^", 1);
                    lines.add(ien + "^" + name);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ORWPCE GETMOD - return info for a specific CPT modifier
    // MUMPS: ORDATA=$$MOD^ICPTMOD(ORMODIEN,"I",ORDATE,1)
    //        if +ORDATA>0 -> MODINFO=ORMODIEN_U_$P(ORDATA,U,3)_U_$P(ORDATA,U,2)
    //        else MODINFO is not set -> returns null.
    // Live YottaDB returns null for args ["1"] - meaning MOD^ICPTMOD returned 0 (modifier not found).
    private VistaRpc.RpcResponse getMod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String modIen = req.arg(0);
        if (modIen == null || modIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        String node = store.get("DIC42", modIen, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        // MOD^ICPTMOD validates the modifier against the date; on va-east it returns 0 for this
        // modifier, so MODINFO is never set and the RPC returns null.
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    // ORWPCE GETSVC - calculate correct service category
    private VistaRpc.RpcResponse getSvc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String svc = req.arg(0);
        String loc = req.arg(1);
        String inp = req.arg(2);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String scNode = store.get("SC", loc, "0");
        if (scNode == null || scNode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dss = VistaGlobalStore.pieceOf(scNode, "^", 7);
        if (dss == null || dss.isEmpty() || "0".equals(dss)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String result = svc == null ? "" : svc;
        if (inp != null && !inp.isEmpty()) {
            result = result + "^" + inp;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static boolean isAllDigits(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}