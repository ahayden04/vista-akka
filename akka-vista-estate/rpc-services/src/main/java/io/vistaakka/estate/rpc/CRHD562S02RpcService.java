package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class CRHD562S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "CRHD";
    }

    @Override
    public int packageIen() {
        return 562;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "CRHD INPT LIST",
                "CRHD PAT DEMO",
                "CRHD SERVICE INFO",
                "CRHD SORT PRINT LIST",
                "CRHD SPECIALTY INFO",
                "CRHD USER PHONE INFO",
                "CRHD GET CONSULT",
                "CRHD GET IMAGING",
                "CRHD GET LABS",
                "CRHD GET TEMP FLD",
                "CRHD HOT PROVIDER BY CLASS",
                "CRHD HOT PROVIDER LIST2",
                "CRHD HOT PROVIDER PATIENTS",
                "CRHD HOT TEAM PHONE INFO",
                "CRHD TM PRV INFO",
                "CRHD DELETE A PREFERENCE",
                "CRHD GET ONE PARAMETER",
                "CRHD GET PREFERENCES",
                "CRHD GET XPAR PARAM",
                "CRHD GET XPAR VALUES",
                "CRHD HOT CAN EDIT",
                "CRHD HOT DELETE PAT/PRV",
                "CRHD HOT DELETE TEAM LIST",
                "CRHD HOT MODIFY LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "CRHD INPT LIST" -> inptList(req, store);
            case "CRHD PAT DEMO" -> patDemo(req, store);
            case "CRHD SERVICE INFO" -> serviceInfo(req, store);
            case "CRHD SORT PRINT LIST" -> sortPrintList(req, store);
            case "CRHD SPECIALTY INFO" -> specialtyInfo(req, store);
            case "CRHD USER PHONE INFO" -> userPhoneInfo(req, store);
            case "CRHD GET CONSULT" -> getOrders(req, store, "CONSULTS");
            case "CRHD GET IMAGING" -> getOrders(req, store, "IMAGING");
            case "CRHD GET LABS" -> getOrders(req, store, "LABORATORY");
            case "CRHD GET TEMP FLD" -> getTempFld(req, store);
            case "CRHD HOT PROVIDER BY CLASS" -> hotProviderByClass(req, store);
            case "CRHD HOT PROVIDER LIST2" -> hotProviderList2(req, store);
            case "CRHD HOT PROVIDER PATIENTS" -> hotProviderPatients(req, store);
            case "CRHD HOT TEAM PHONE INFO" -> hotTeamPhoneInfo(req, store);
            case "CRHD TM PRV INFO" -> tmPrvInfo(req, store);
            case "CRHD DELETE A PREFERENCE" -> deletePreference(req, store);
            case "CRHD GET ONE PARAMETER" -> getOneParameter(req, store);
            case "CRHD GET PREFERENCES" -> getPreferences(req, store);
            case "CRHD GET XPAR PARAM" -> getXparParam(req, store);
            case "CRHD GET XPAR VALUES" -> getXparValues(req, store);
            case "CRHD HOT CAN EDIT" -> hotCanEdit(req, store);
            case "CRHD HOT DELETE PAT/PRV" -> hotDeletePatPrv(req, store);
            case "CRHD HOT DELETE TEAM LIST" -> hotDeleteTeamList(req, store);
            case "CRHD HOT MODIFY LIST" -> hotModifyList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // GRADUATED: CRHD INPT LIST (LISTINPT^CRHD3)
    // Builds ^TMP("CRHDACA",$J,NAME,IEN) from ^DPT("ACA",PM,IEN) cross-ref,
    // then walks the name-sorted index in the requested direction, emitting
    // up to 44 entries of IEN^NAME^^^^^NAME.
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse inptList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String crhdfrm = req.arg(0);
        String crhddir = req.arg(1);

        int dir = 1;
        if (crhddir != null && !crhddir.isEmpty()) {
            try {
                int d = Integer.parseInt(crhddir.trim());
                if (d < 0) {
                    dir = -1;
                }
            } catch (NumberFormatException ignored) {
                dir = 1;
            }
        }

        // Build the name-sorted index: name -> (ien -> "")
        TreeMap<String, TreeMap<String, String>> aca = new TreeMap<>();
        String pm = "";
        while (true) {
            pm = store.treeOrder("DPT", 1, "ACA", pm);
            if (pm == null || pm.isEmpty()) {
                break;
            }
            String ien = "";
            while (true) {
                ien = store.treeOrder("DPT", 1, "ACA", pm, ien);
                if (ien == null || ien.isEmpty()) {
                    break;
                }
                String zero = store.treeGet("DPT", ien, "0");
                if (zero == null) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (name == null || name.isEmpty()) {
                    continue;
                }
                aca.computeIfAbsent(name, k -> new TreeMap<>()).put(ien, "");
            }
        }

        if (aca.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }

        int max = 44;
        int count = 0;

        // Determine starting name and optional starting ien from CRHDFRM (IEN^NAME).
        String startName = null;
        String startIen = null;
        if (crhdfrm != null && !crhdfrm.isEmpty()) {
            String p2 = VistaGlobalStore.pieceOf(crhdfrm, "^", 2);
            if (p2 != null && !p2.isEmpty()) {
                startIen = VistaGlobalStore.pieceOf(crhdfrm, "^", 1);
                startName = p2;
            }
        }

        // Iterate names in the requested direction.
        List<String> names = new ArrayList<>(aca.keySet());
        if (dir < 0) {
            java.util.Collections.reverse(names);
        }

        boolean started = (startName == null);
        for (String name : names) {
            if (count >= max) {
                break;
            }
            if (!started) {
                if (dir > 0) {
                    if (name.compareTo(startName) < 0) {
                        continue;
                    }
                } else {
                    if (name.compareTo(startName) > 0) {
                        continue;
                    }
                }
                started = true;
            }
            TreeMap<String, String> iens = aca.get(name);
            List<String> ienList = new ArrayList<>(iens.keySet());
            if (dir < 0) {
                java.util.Collections.reverse(ienList);
            }
            for (String ien : ienList) {
                if (count >= max) {
                    break;
                }
                // Skip the starting IEN itself when resuming (MUMPS $O semantics).
                if (startIen != null && name.equals(startName) && ien.equals(startIen)) {
                    startIen = null;
                    continue;
                }
                String zero = store.treeGet("DPT", ien, "0");
                String nm = zero == null ? "" : VistaGlobalStore.pieceOf(zero, "^", 1);
                out.add(ien + "^" + name + "^^^^^" + nm);
                count++;
            }
        }

        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String str = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(str, "^", 1);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String dob = VistaGlobalStore.formatFmDate(store.piece("DPT", dfn, "0", 3));
        String sex = store.piece("DPT", dfn, "0", 2);
        String ward = store.get("DPT", dfn, ".1");
        String spec = store.get("DPT", dfn, ".1041");
        String result = name + "^" + ssn + "^" + dob + "^^" + sex + "^^" + spec + "^" + ward;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse serviceInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String srv = req.arg(0);
        if (srv == null || srv.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> users = store.orderIens("VA200");
        for (String u : users) {
            String svc = store.piece("VA200", u, "8", 1);
            if (srv.equals(svc)) {
                String name = store.piece("VA200", u, "0", 1);
                out.add(u + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sortPrintList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String plist = req.arg(0);
        if (plist == null || plist.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String dfn : plist.split(",")) {
            String d = dfn.trim();
            if (d.isEmpty() || !store.exists("DPT", d)) {
                continue;
            }
            String name = store.piece("DPT", d, "0", 1);
            String rm = store.get("DPT", d, ".1");
            String ward = store.get("DPT", d, ".101");
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (rm == null || rm.isEmpty()) {
                rm = "UNK";
            }
            if (ward == null || ward.isEmpty()) {
                ward = "UNK";
            }
            out.add(d + "^" + name + "^" + rm + "^" + ward);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse specialtyInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String spec = req.arg(0);
        if (spec == null || spec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> users = store.orderIens("VA200");
        for (String u : users) {
            String svc = store.piece("VA200", u, "8", 1);
            if (spec.equals(svc)) {
                String name = store.piece("VA200", u, "0", 1);
                out.add(u + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userPhoneInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String emp = req.arg(0);
        if (emp == null || emp.isEmpty() || !store.exists("VA200", emp)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String name = store.piece("VA200", emp, "0", 1);
        String phone = store.get("VA200", emp, ".132");
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(emp + "^" + name + "^" + phone));
    }

    private VistaRpc.RpcResponse getOrders(VistaRpc.RpcRequest req, VistaGlobalStore store, String group) {
        List<String> out = new ArrayList<>();
        String str = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(str, "^", 1);
        String lenStr = VistaGlobalStore.pieceOf(str, "^", 5);
        int len = 20;
        try {
            if (lenStr != null && !lenStr.isEmpty()) {
                len = Integer.parseInt(lenStr.trim());
            }
        } catch (NumberFormatException ignored) {
            len = 20;
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> orders = store.orderIens("OR100");
        for (String o : orders) {
            if (out.size() >= len) {
                break;
            }
            String ordDfn = store.piece("OR100", o, "0", 2);
            if (!dfn.equals(ordDfn)) {
                continue;
            }
            String text = store.get("OR100", o, "5");
            if (text == null || text.isEmpty()) {
                text = store.piece("OR100", o, "0", 1);
            }
            out.add(o + "^" + group + "^" + text);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getTempFld(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String fld = req.arg(0);
        String user = req.arg(1);
        String dfn = req.arg(2);
        if (fld == null || fld.isEmpty() || user == null || user.isEmpty()
                || dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String text = store.get("TIU8925", dfn, "1");
        if (text != null && !text.isEmpty()) {
            out.add(text);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hotProviderByClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String clas = req.arg(4);
        List<String> members = store.orderIens("VA200");
        int max = 44;
        for (String m : members) {
            if (out.size() >= max) {
                break;
            }
            String name = store.piece("VA200", m, "0", 1);
            String cls = store.piece("VA200", m, "8", 1);
            if (clas != null && !clas.isEmpty() && !clas.equals(cls)) {
                continue;
            }
            out.add(m + "^" + name + "^" + cls);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hotProviderList2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> members = store.orderIens("VA200");
        int max = 44;
        for (String m : members) {
            if (out.size() >= max) {
                break;
            }
            String name = store.piece("VA200", m, "0", 1);
            out.add(m + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hotProviderPatients(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String prv = req.arg(2);
        List<String> iens = store.orderIens("DPT");
        int max = 44;
        for (String ien : iens) {
            if (out.size() >= max) {
                break;
            }
            String name = store.piece("DPT", ien, "0", 1);
            String attn = store.get("DPT", ien, ".1041");
            if (prv != null && !prv.isEmpty() && !prv.equals(attn)) {
                continue;
            }
            out.add(name + "^" + attn + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hotTeamPhoneInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String tm = req.arg(0);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> users = store.orderIens("VA200");
        for (String u : users) {
            String name = store.piece("VA200", u, "0", 1);
            String phone = store.get("VA200", u, ".132");
            out.add(u + "^" + name + "^" + phone);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmPrvInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String phy = req.arg(2);
        if (tm == null || tm.isEmpty() || phy == null || phy.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (!store.exists("VA200", phy)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.piece("VA200", phy, "0", 1);
        String cls = store.piece("VA200", phy, "8", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), phy + "^" + name + "^" + cls + "^^^");
    }

    private VistaRpc.RpcResponse deletePreference(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String e = req.arg(0);
        if (e == null || e.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String ien = VistaGlobalStore.pieceOf(e, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        boolean existed = store.exists("DIC4", ien);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(existed ? "1" : "0"));
    }

    private VistaRpc.RpcResponse getOneParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String e = req.arg(0);
        String pname = req.arg(1);
        if (e == null || e.isEmpty() || pname == null || pname.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(e, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String val = store.get("DIC4", ien, "1");
        if (val != null && !val.isEmpty()) {
            out.add(val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPreferences(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String e = req.arg(0);
        if (e == null || e.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(e, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String val = store.get("DIC4", ien, "1");
        if (val != null && !val.isEmpty()) {
            out.add(ien + "^" + val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getXparParam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = store.get("XTV898951", param, "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    private VistaRpc.RpcResponse getXparValues(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String e = req.arg(0);
        String pname = req.arg(1);
        if (e == null || e.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Entity data not valid"));
        }
        if (pname == null || pname.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Parameter name not valid"));
        }
        String ien = VistaGlobalStore.pieceOf(e, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Entity data not valid"));
        }
        String val = store.get("XTV898951", ien, "1");
        if (val != null && !val.isEmpty()) {
            out.add(val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hotCanEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String duz = req.arg(1);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        String term = store.get("VA200", duz, "3");
        if (term != null && term.contains("@")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
        }
        String mgr = store.get("VA200", duz, "8");
        if (mgr != null && !mgr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
    }

    private VistaRpc.RpcResponse hotDeletePatPrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String ty = req.arg(1);
        String p = req.arg(2);
        if (tm == null || tm.isEmpty() || p == null || p.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean isPatient = "P".equals(ty);
        String global = isPatient ? "DPT" : "VA200";
        boolean existed = store.exists(global, p);
        return VistaRpc.RpcResponse.single(req.rpcName(), existed ? "1" : "0");
    }

    private VistaRpc.RpcResponse hotDeleteTeamList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = VistaGlobalStore.pieceOf(tm, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean existed = store.exists("VA200", ien);
        return VistaRpc.RpcResponse.single(req.rpcName(), existed ? "1" : "0");
    }

    private VistaRpc.RpcResponse hotModifyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String ltyp = req.arg(1);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = VistaGlobalStore.pieceOf(tm, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ltyp == null || ltyp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean valid = "P".equals(ltyp) || "D".equals(ltyp);
        return VistaRpc.RpcResponse.single(req.rpcName(), valid ? "1" : "0");
    }
}
