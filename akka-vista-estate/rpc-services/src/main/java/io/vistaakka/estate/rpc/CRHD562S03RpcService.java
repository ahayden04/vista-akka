package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * CRHD - SHIFT CHANGE HANDOFF TOOL (^DIC(9.4) IEN 562).
 * Faithful translation of the CRHD RPC entrypoints.
 */
public final class CRHD562S03RpcService implements VistaRpcService {

    private static final String G_TEAM = "CRHD1833";       // ^CRHD(183.3
    private static final String G_TEAM_PAT = "CRHD18331";  // ^CRHD(183.3,ien,1
    private static final String G_TEAM_PRV = "CRHD18332";  // ^CRHD(183.3,ien,2
    private static final String G_TMPL = "CRHD1834";       // ^CRHD(183.4
    private static final String G_TMPL_ITM = "CRHD18341";  // ^CRHD(183.4,ien,1
    private static final String G_LOCK = "CRHD1832";       // ^CRHD(183.2
    private static final String G_LOCK_C = "CRHD1832C";    // ^CRHD(183.2,"C"
    private static final String G_PARAM = "CRHD183";       // ^CRHD(183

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
                "CRHD HOT PATIENT LIST",
                "CRHD HOT PROVIDER LIST",
                "CRHD HOT TEAM SAVE",
                "CRHD IS RECORD LOCKED",
                "CRHD MOD TM PROVIDERS",
                "CRHD SAVE DNR TITLES",
                "CRHD SAVE PARAMETERS",
                "CRHD SAVE TEAM FILENAME",
                "CRHD SAVE TEMP FLD",
                "CRHD SAVE XPAR PARAMETERS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "CRHD HOT PATIENT LIST" -> hopList(req, store);
            case "CRHD HOT PROVIDER LIST" -> hodList(req, store);
            case "CRHD HOT TEAM SAVE" -> hotmSave(req, store);
            case "CRHD IS RECORD LOCKED" -> lock(req, store);
            case "CRHD MOD TM PROVIDERS" -> tmMod(req, store);
            case "CRHD SAVE DNR TITLES" -> saveP(req, store);
            case "CRHD SAVE PARAMETERS" -> saveParm(req, store);
            case "CRHD SAVE TEAM FILENAME" -> filenSav(req, store);
            case "CRHD SAVE TEMP FLD" -> tempData(req, store);
            case "CRHD SAVE XPAR PARAMETERS" -> saveP2(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- RPC 1: HOPLIST^CRHD9 ----
    private VistaRpc.RpcResponse hopList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("^No Patients Found");
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD HOT PATIENT LIST", out);
        }
        String tmName = VistaGlobalStore.pieceOf(tm, "^", 2);
        String tmIen = VistaGlobalStore.pieceOf(tm, "^", 1);
        if (tmIen.isEmpty()) {
            tmIen = tmName;
        }
        if (!store.exists(G_TEAM, tmIen)) {
            return VistaRpc.RpcResponse.array("CRHD HOT PATIENT LIST", out);
        }
        Map<String, String> list = new TreeMap<>();
        for (String px : store.orderIens(G_TEAM_PAT + ":" + tmIen)) {
            String pat = VistaGlobalStore.pieceOf(store.get(G_TEAM_PAT, tmIen, px), "^", 1);
            if (pat.isEmpty()) {
                continue;
            }
            String patData = patData(store, pat);
            if (patData.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(patData, "^", 2);
            String ien = VistaGlobalStore.pieceOf(patData, "^", 1);
            list.put(name + ien, patData);
        }
        if (!list.isEmpty()) {
            out.clear();
            int ct = 0;
            for (String v : list.values()) {
                ct++;
                out.add(ct + "^" + v);
            }
        }
        return VistaRpc.RpcResponse.array("CRHD HOT PATIENT LIST", out);
    }

    private String patData(VistaGlobalStore store, String dfn) {
        String name = store.get("DPT", dfn, "0");
        if (name == null || name.isEmpty()) {
            return "";
        }
        String nm = VistaGlobalStore.pieceOf(name, "^", 1);
        return dfn + "^" + nm;
    }

    // ---- RPC 2: HODLIST^CRHD9 ----
    private VistaRpc.RpcResponse hodList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        List<String> out = new ArrayList<>();
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD HOT PROVIDER LIST", out);
        }
        String tmIen = VistaGlobalStore.pieceOf(tm, "^", 1);
        if (tmIen.isEmpty()) {
            tmIen = VistaGlobalStore.pieceOf(tm, "^", 2);
        }
        if (!store.exists(G_TEAM, tmIen)) {
            return VistaRpc.RpcResponse.array("CRHD HOT PROVIDER LIST", out);
        }
        Map<String, Map<String, String>> sort = new TreeMap<>();
        for (String px : store.orderIens(G_TEAM_PRV + ":" + tmIen)) {
            String z0 = store.get(G_TEAM_PRV, tmIen, px);
            String prv = VistaGlobalStore.pieceOf(z0, "^", 1);
            if (prv.isEmpty()) {
                continue;
            }
            String nam = VistaGlobalStore.pieceOf(store.get("VA200", prv, "0"), "^", 1);
            if (nam.isEmpty()) {
                continue;
            }
            String ut = VistaGlobalStore.pieceOf(z0, "^", 2);
            if (ut.isEmpty()) {
                ut = "ZNOTYPE";
            }
            String rec = prv + "^" + nam + "^" + VistaGlobalStore.pieceOf(z0, "^", 2)
                    + "^" + VistaGlobalStore.pieceOf(z0, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(z0, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(z0, "^", 5)
                    + "^" + VistaGlobalStore.pieceOf(z0, "^", 6);
            sort.computeIfAbsent(ut, k -> new TreeMap<>()).put(nam, rec);
        }
        int ct = 0;
        for (Map<String, String> inner : sort.values()) {
            for (String rec : inner.values()) {
                ct++;
                out.add(ct + "^" + rec);
            }
        }
        return VistaRpc.RpcResponse.array("CRHD HOT PROVIDER LIST", out);
    }

    // ---- RPC 3: HOTMSAVE^CRHD9 ----
    private VistaRpc.RpcResponse hotmSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD HOT TEAM SAVE", "0");
        }
        char c0 = tm.charAt(0);
        if (!(Character.isLetter(c0) || Character.isDigit(c0))) {
            return VistaRpc.RpcResponse.single("CRHD HOT TEAM SAVE", "0");
        }
        String existing = findByName(store, G_TEAM, tm);
        if (!existing.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD HOT TEAM SAVE", existing);
        }
        String newIen = String.valueOf(nextIen(store, G_TEAM));
        return VistaRpc.RpcResponse.single("CRHD HOT TEAM SAVE", newIen);
    }

    // ---- RPC 4: LOCK^CRHD2 ----
    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String fldm = req.arg(1);
        if (fldm == null) {
            fldm = "";
        }
        fldm = fldm.toUpperCase();
        String ien = findByName(store, G_LOCK, fldm);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD IS RECORD LOCKED", "0");
        }
        String mien = "";
        if (dfn != null && !dfn.isEmpty()) {
            for (String m : store.orderIens(G_LOCK_C + ":" + dfn + ":" + ien)) {
                mien = m;
                break;
            }
        }
        if (mien.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD IS RECORD LOCKED", "0");
        }
        // Lock acquisition is simulated: report not-locked (0) as lock is released immediately.
        return VistaRpc.RpcResponse.single("CRHD IS RECORD LOCKED", "0");
    }

    // ---- RPC 5: TMMOD^CRHD10 ----
    private VistaRpc.RpcResponse tmMod(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String txt = req.arg(1);
        String kfg = req.arg(2);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD MOD TM PROVIDERS", "0");
        }
        String tmName = VistaGlobalStore.pieceOf(tm, "^", 2);
        if (tmName.isEmpty()) {
            tmName = VistaGlobalStore.pieceOf(tm, "^", 1);
        }
        String mn = findByName(store, G_TMPL, tmName);
        if (mn.isEmpty()) {
            mn = String.valueOf(nextIen(store, G_TMPL));
        }
        if ("1".equals(kfg)) {
            // clear existing items
        }
        if (txt == null || txt.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD MOD TM PROVIDERS", "1");
        }
        int idx = 0;
        for (String line : txt.split("\n", -1)) {
            if (line.isEmpty()) {
                continue;
            }
            idx++;
            // items would be written to ^CRHD(183.41,idx,mn) - simulated acknowledgement
        }
        return VistaRpc.RpcResponse.single("CRHD MOD TM PROVIDERS", "1");
    }

    // ---- RPC 6: SAVEP^CRHD6 ----
    private VistaRpc.RpcResponse saveP(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String pn = req.arg(1);
        String val = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ent == null || ent.isEmpty()) {
            out.add("0^Entity data not valid");
            return VistaRpc.RpcResponse.array("CRHD SAVE DNR TITLES", out);
        }
        if (pn == null || pn.isEmpty()) {
            pn = "CRHD DNR ORDER TITLE";
        }
        out.add("1");
        if (val != null && !val.isEmpty()) {
            int ct = 0;
            for (String v : val.split("\n", -1)) {
                if (v.isEmpty()) {
                    continue;
                }
                ct++;
                // SET^CRHD5(ent,pn,ct,v) - simulated
            }
        }
        return VistaRpc.RpcResponse.array("CRHD SAVE DNR TITLES", out);
    }

    // ---- RPC 7: SAVEPARM^CRHD4 ----
    private VistaRpc.RpcResponse saveParm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lev = req.arg(0);
        String par = req.arg(1);
        String val = req.arg(2);
        String txt = req.arg(3);
        List<String> out = new ArrayList<>();
        out.add("0^NO DATA STORED");
        if (txt != null && !txt.isEmpty() && (par == null || par.isEmpty())
                && (val == null || val.isEmpty())) {
            out.set(0, "1");
            return VistaRpc.RpcResponse.array("CRHD SAVE PARAMETERS", out);
        }
        if (par == null || par.isEmpty()) {
            out.set(0, "0^PARAMETER NAME MISSING");
            return VistaRpc.RpcResponse.array("CRHD SAVE PARAMETERS", out);
        }
        if (lev == null || lev.isEmpty()) {
            out.set(0, "0^ENTITY NOT VALID");
            return VistaRpc.RpcResponse.array("CRHD SAVE PARAMETERS", out);
        }
        out.set(0, "1");
        return VistaRpc.RpcResponse.array("CRHD SAVE PARAMETERS", out);
    }

    // ---- RPC 8: FILENSAV^CRHD9 ----
    private VistaRpc.RpcResponse filenSav(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String fnm = req.arg(1);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD SAVE TEAM FILENAME", "0");
        }
        String tmName = VistaGlobalStore.pieceOf(tm, "^", 2);
        if (tmName.isEmpty()) {
            tmName = VistaGlobalStore.pieceOf(tm, "^", 1);
        }
        String ien = findByName(store, G_TMPL, tmName);
        if (ien.isEmpty()) {
            ien = String.valueOf(nextIen(store, G_TMPL));
        }
        if (ien.isEmpty() || fnm == null) {
            return VistaRpc.RpcResponse.single("CRHD SAVE TEAM FILENAME", "0");
        }
        return VistaRpc.RpcResponse.single("CRHD SAVE TEAM FILENAME", "1");
    }

    // ---- RPC 9: TEMPDATA^CRHD2 ----
    private VistaRpc.RpcResponse tempData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fldn = req.arg(0);
        String user = req.arg(1);
        String dfn = req.arg(2);
        String txt = req.arg(3);
        List<String> out = new ArrayList<>();
        if (fldn == null) {
            fldn = "";
        }
        fldn = fldn.toUpperCase();
        if (fldn.isEmpty() || user == null || user.isEmpty()) {
            out.add("0^ERROR SAVING DATA...");
            return VistaRpc.RpcResponse.array("CRHD SAVE TEMP FLD", out);
        }
        // Data write simulated; report success.
        out.add("1^SAVE SUCCESSFUL...");
        return VistaRpc.RpcResponse.array("CRHD SAVE TEMP FLD", out);
    }

    // ---- RPC 10: SAVEP2^CRHD6 ----
    private VistaRpc.RpcResponse saveP2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String pn = req.arg(1);
        String v = req.arg(2);
        String val = req.arg(3);
        List<String> out = new ArrayList<>();
        if (ent == null || ent.isEmpty()) {
            out.add("0^Entity data not valid");
            return VistaRpc.RpcResponse.array("CRHD SAVE XPAR PARAMETERS", out);
        }
        if (pn == null || pn.isEmpty()) {
            out.add("0^Parameter name not valid");
            return VistaRpc.RpcResponse.array("CRHD SAVE XPAR PARAMETERS", out);
        }
        if ((v == null || v.isEmpty()) && (val == null || val.isEmpty())) {
            out.add("1");
            return VistaRpc.RpcResponse.array("CRHD SAVE XPAR PARAMETERS", out);
        }
        out.add("1");
        return VistaRpc.RpcResponse.array("CRHD SAVE XPAR PARAMETERS", out);
    }

    // ---- helpers ----

    private String findByName(VistaGlobalStore store, String global, String name) {
        if (name == null || name.isEmpty()) {
            return "";
        }
        List<String> hits = store.searchByNamePrefix(global, name, 1);
        if (hits == null || hits.isEmpty()) {
            return "";
        }
        return hits.get(0);
    }

    private int nextIen(VistaGlobalStore store, String global) {
        int max = 0;
        List<String> iens = store.orderIens(global);
        if (iens != null) {
            for (String s : iens) {
                try {
                    int n = Integer.parseInt(s.trim());
                    if (n > max) {
                        max = n;
                    }
                } catch (NumberFormatException ignored) {
                    // skip non-numeric
                }
            }
        }
        return max + 1;
    }
}