package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S20RpcService implements VistaRpcService {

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
                "ORWTIU STOP",
                "ORWTIU SVCOPY",
                "ORWTIU SVCPIDNT",
                "ORWTIU SVPASTE",
                "ORWTIU TEMPLATE PREFERENCES",
                "ORWTIU VIEWCOPY",
                "ORWTIU WRDCOPY",
                "ORWTPD1 GETCSDEF",
                "ORWTPD1 GETCSRNG",
                "ORWTPD1 GETEAFL",
                "ORWTPD1 GETEDATS",
                "ORWTPD1 GETEFDAT",
                "ORWTPD1 PUTCSRNG",
                "ORWTPD1 PUTEDATS",
                "ORWTPN GETCLASS",
                "ORWTPO CSARNGD",
                "ORWTPO CSLABD",
                "ORWTPO GETIMGD",
                "ORWTPO GETTABS",
                "ORWTPP ADDLIST",
                "ORWTPP CHKSURR",
                "ORWTPP CLDAYS",
                "ORWTPP CLEARNOT",
                "ORWTPP CLRANGE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "ORWTIU STOP" -> stop(req);
            case "ORWTIU SVCOPY" -> svcopy(req);
            case "ORWTIU SVCPIDNT" -> svcpidnt(req);
            case "ORWTIU SVPASTE" -> svpaste(req);
            case "ORWTIU TEMPLATE PREFERENCES" -> reqdfld(req);
            case "ORWTIU VIEWCOPY" -> viewcopy(req);
            case "ORWTIU WRDCOPY" -> wrdcopy(req);
            case "ORWTPD1 GETCSDEF" -> getcsdef(req, store);
            case "ORWTPD1 GETCSRNG" -> getcsrng(req, store);
            case "ORWTPD1 GETEAFL" -> geteafl(req, store);
            case "ORWTPD1 GETEDATS" -> getedats(req, store);
            case "ORWTPD1 GETEFDAT" -> getefdat(req, store);
            case "ORWTPD1 PUTCSRNG" -> putcsrng(req);
            case "ORWTPD1 PUTEDATS" -> putedats(req);
            case "ORWTPN GETCLASS" -> getclass(req, store);
            case "ORWTPO CSARNGD" -> csarngd(req, store);
            case "ORWTPO CSLABD" -> cslabd(req, store);
            case "ORWTPO GETIMGD" -> getimgd(req, store);
            case "ORWTPO GETTABS" -> gettabs(req, store);
            case "ORWTPP ADDLIST" -> addlist(req, store);
            case "ORWTPP CHKSURR" -> chksurr(req, store);
            case "ORWTPP CLDAYS" -> cldays(req, store);
            case "ORWTPP CLEARNOT" -> clearnot(req);
            case "ORWTPP CLRANGE" -> clrange(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse stop(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        String ip = req.arg(1);
        String hwnd = req.arg(2);
        if (dfn == null || dfn.isEmpty() || parseLong(dfn) < 1) {
            dfn = req.duz();
        }
        if (ip == null || ip.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (hwnd == null || hwnd.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse svcopy(VistaRpc.RpcRequest req) {
        String ortxt = req.arg(0);
        String div = req.arg(1);
        if (parseLong(div) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Institution is required");
        }
        if (ortxt == null || ortxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Copied text not received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse svcpidnt(VistaRpc.RpcRequest req) {
        String val = req.arg(0);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Input parameter is missing");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse svpaste(VistaRpc.RpcRequest req) {
        String ortxt = req.arg(0);
        String div = req.arg(1);
        if (parseLong(div) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Institution is required");
        }
        if (ortxt == null || ortxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Pasted text not received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse reqdfld(VistaRpc.RpcRequest req) {
        String action = req.arg(0);
        String input = req.arg(1);
        if (action == null || action.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Action parameter");
        }
        if ("GET".equalsIgnoreCase(action)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (input == null) {
            input = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse viewcopy(VistaRpc.RpcRequest req) {
        String user = req.arg(0);
        String ien = req.arg(1);
        String inst = req.arg(2);
        if (parseLong(user) <= 0) {
            user = req.duz();
        }
        if (parseLong(inst) == 0) {
            inst = "0";
        }
        if (ien == null) {
            ien = "";
        }
        if (parseLong(ien) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse wrdcopy(VistaRpc.RpcRequest req) {
        String div = req.arg(0);
        if (parseLong(div) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Institution is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getcsdef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String start = chkrng(k.xparGet("DIV^SYS^PKG", "ORQQCSDR CS RANGE START", "1"), 999);
        String stop = chkrng(k.xparGet("DIV^SYS^PKG", "ORQQCSDR CS RANGE STOP", "1"), 999);
        return VistaRpc.RpcResponse.single(req.rpcName(), start + "^" + stop);
    }

    private VistaRpc.RpcResponse getcsrng(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = serviceSection(store, duz);
        String entity = "USR.`" + duz + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String start = chkrng(k.xparGet(entity, "ORQQCSDR CS RANGE START", "1"), 999);
        String stop = chkrng(k.xparGet(entity, "ORQQCSDR CS RANGE STOP", "1"), 999);
        return VistaRpc.RpcResponse.single(req.rpcName(), start + "^" + stop);
    }

    private VistaRpc.RpcResponse geteafl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String v = k.xparGet("DIV^SYS^PKG^USR", "ORQQEAFL ENC APPT FUTURE LIMIT", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), v == null ? "" : v);
    }

    private VistaRpc.RpcResponse getedats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = serviceSection(store, duz);
        String entity = "USR.`" + duz + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String start = k.xparGet(entity, "ORQQEAPT ENC APPT START", "1");
        String stop = k.xparGet(entity, "ORQQEAPT ENC APPT STOP", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (start == null ? "" : start) + "^" + (stop == null ? "" : stop));
    }

    private VistaRpc.RpcResponse getefdat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String start = k.xparGet("DIV^SYS^PKG", "ORQQEAPT ENC APPT START", "1");
        if (parseLong(start) == 0) {
            start = "60";
        }
        String stop = k.xparGet("DIV^SYS^PKG", "ORQQEAPT ENC APPT STOP", "1");
        if (parseLong(stop) == 0) {
            stop = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), start + "^" + stop);
    }

    private VistaRpc.RpcResponse putcsrng(VistaRpc.RpcRequest req) {
        String info = req.arg(0);
        if (info == null) {
            info = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse putedats(VistaRpc.RpcRequest req) {
        String y = req.arg(0);
        if (y == null) {
            y = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // GRADUATED: ORWTPN GETCLASS
    private VistaRpc.RpcResponse getclass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String num = "";
        int guard = 0;
        while (guard++ < 100000) {
            num = store.treeOrder("TIU", 1, "8925.1", "AT", "CL", num);
            if (num == null || num.isEmpty()) {
                break;
            }
            long ien = parseLong(num);
            if (ien < 1) {
                break;
            }
            if (!claspick(store, 38L, ien, "CL")) {
                continue;
            }
            String node = store.treeGet("TIU", "8925.1", num, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            lines.add(num + "^" + node);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse csarngd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String start = k.xparGet("DIV^SYS^PKG", "ORQQCSDR CS RANGE START", "1");
        String stop = k.xparGet("DIV^SYS^PKG", "ORQQCSDR CS RANGE STOP", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (start == null ? "" : start) + "^" + (stop == null ? "" : stop));
    }

    private VistaRpc.RpcResponse cslabd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        StringBuilder sb = new StringBuilder();
        for (String rng : new String[] { "INPT", "OUTPT" }) {
            String v = k.xparGet("DIV^SYS^PKG", "ORQQLR DATE RANGE " + rng, "1");
            sb.append(v == null ? "" : v).append('^');
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse getimgd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String srv = serviceSection(store, req.duz());
        String entity = "SRV.`" + srv + "^DIV^SYS^PKG";
        String v = k.xparGet(entity, "ORCH CONTEXT REPORTS", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), v == null ? "" : v);
    }

    // GRADUATED: ORWTPO GETTABS
    private VistaRpc.RpcResponse gettabs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        long paramIen = pdlkup(store, "ORCH INITIAL TAB");
        if (paramIen <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node = store.treeGet("XTV", "8989.51", String.valueOf(paramIen), "1");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!"S".equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String codes = VistaGlobalStore.pieceOf(node, "^", 2);
        if (codes == null || codes.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = codes.split(";", -1);
        int num = 0;
        for (String code : parts) {
            if (code == null || code.isEmpty()) {
                break;
            }
            num++;
            String c = VistaGlobalStore.pieceOf(code, ":", 1);
            String d = VistaGlobalStore.pieceOf(code, ":", 2);
            lines.add(num + "^" + c + "^" + d);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse addlist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        if (value == null || value.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse chksurr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String surr = req.arg(0);
        long user = parseLong(req.duz());
        long surrIen = parseLong(surr);
        if (user == surrIen) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^You cannot specify yourself as your own surrogate!");
        }
        String startStr = store.treePiece("XTV", 3, "8992", String.valueOf(surrIen), "0");
        long start = parseLong(startStr);
        if (start < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        if (start == user) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^You are designated as the surrogate for this user - can't do it!");
        }
        boolean ok = true;
        long cur = start;
        int guard = 0;
        while (cur > 0 && guard++ < 1000) {
            String nextStr = store.treePiece("XTV", 3, "8992", String.valueOf(cur), "0");
            long next = parseLong(nextStr);
            if (next <= 0) {
                break;
            }
            if (next == user) {
                ok = false;
                break;
            }
            cur = next;
        }
        if (!ok) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^This forms a circle which leads back to you - can't do it!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // GRADUATED: ORWTPP CLDAYS
    private VistaRpc.RpcResponse cldays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = serviceSection(store, duz);
        String entity = "USR.`" + duz + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String[] params = {
                "ORQQCL CLINIC DAYS",
                "ORQQCL CLINIC START",
                "ORQQCL CLINIC STOP",
                "ORQQCL CLINIC INPT",
                "ORQQCL CLINIC OUTPT",
                "ORQQCL CLINIC FUTURE",
                "ORQQCL CLINIC PAST"
        };
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < params.length; i++) {
            String v = k.xparGet(entity, params[i], "1");
            sb.append(v == null ? "" : v);
            if (i < params.length - 1) {
                sb.append('^');
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse clearnot(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // GRADUATED: ORWTPP CLRANGE
    private VistaRpc.RpcResponse clrange(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = serviceSection(store, duz);
        String entity = "USR.`" + duz + "^SRV.`" + srv + "^DIV^SYS^PKG";
        String start = k.xparGet(entity, "ORQQCL CLINIC START", "1");
        String stop = k.xparGet(entity, "ORQQCL CLINIC STOP", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (start == null ? "" : start) + "^" + (stop == null ? "" : stop));
    }

    // ---- helpers ----

    private static long pdlkup(VistaGlobalStore store, String name) {
        if (name == null || name.isEmpty()) {
            return 0L;
        }
        String ien = store.treeOrder("XTV", 1, "8989.51", "B", name);
        if (ien == null || ien.isEmpty()) {
            return 0L;
        }
        return parseLong(ien);
    }

    // CLASPICK^TIULA4 - screen selection of classes
    private static boolean claspick(VistaGlobalStore store, long parent, long y, String types) {
        if (y <= 0) {
            return false;
        }
        String node = store.treeGet("TIU", "8925.1", String.valueOf(y), "0");
        if (node == null || node.isEmpty()) {
            return false;
        }
        String type = VistaGlobalStore.pieceOf(node, "^", 4);
        if (type == null) {
            type = "";
        }
        if (type.isEmpty()) {
            return false;
        }
        boolean typeMatch = types != null && types.contains(type);
        if (!typeMatch) {
            return false;
        }
        if (!isa(store, y, parent)) {
            return false;
        }
        return canpick(store, y);
    }

    // ISA^TIULX - is document type a member of a class (walk ^TIU(8925.1,"AD",DA,parent))
    private static boolean isa(VistaGlobalStore store, long da, long cls) {
        if (da <= 0 || cls <= 0) {
            return false;
        }
        String cur = "";
        int guard = 0;
        while (guard++ < 10000) {
            cur = store.treeOrder("TIU", 1, "8925.1", "AD", String.valueOf(da), cur);
            if (cur == null || cur.isEmpty()) {
                return false;
            }
            long i = parseLong(cur);
            if (i <= 0) {
                return false;
            }
            if (i == cls) {
                return true;
            }
            if (isa(store, i, cls)) {
                return true;
            }
        }
        return false;
    }

    // CANPICK^TIULP - simplified: title must be active (status not inactive)
    private static boolean canpick(VistaGlobalStore store, long ien) {
        if (ien <= 0) {
            return false;
        }
        String node = store.treeGet("TIU", "8925.1", String.valueOf(ien), "0");
        if (node == null || node.isEmpty()) {
            return false;
        }
        // Field 7 = INACTIVE flag; if set to 1, cannot pick
        String inactive = VistaGlobalStore.pieceOf(node, "^", 7);
        return parseLong(inactive) != 1;
    }

    private static String serviceSection(VistaGlobalStore store, String duz) {
        String node = store.treeGet("VA", "200", duz, "5");
        if (node == null || node.isEmpty()) {
            return "0";
        }
        String first = VistaGlobalStore.pieceOf(node, "^", 1);
        long n = parseLong(first);
        return n > 0 ? String.valueOf(n) : "0";
    }

    private static String chkrng(String val, int max) {
        if (val == null || val.isEmpty()) {
            return "";
        }
        long n = parseLong(val);
        if (n > max) {
            return String.valueOf(max);
        }
        return val;
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}
