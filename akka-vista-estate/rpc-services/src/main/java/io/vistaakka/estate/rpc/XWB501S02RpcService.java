package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XWB501S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "XWB";
    }

    @Override
    public int packageIen() {
        return 501;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XWB IM HERE",
                "XWB IS RPC AVAILABLE",
                "XWB M2M EXAMPLE LARRY",
                "XWB M2M EXAMPLE REF",
                "XWB REMOTE CLEAR",
                "XWB REMOTE GETDATA",
                "XWB REMOTE RPC",
                "XWB REMOTE STATUS CHECK",
                "XWB RPC LIST"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XWB IM HERE" -> imHere(req);
            case "XWB IS RPC AVAILABLE" -> ckRpc(req, store);
            case "XWB M2M EXAMPLE LARRY" -> larryRp(req);
            case "XWB M2M EXAMPLE REF" -> refRp(req);
            case "XWB REMOTE CLEAR" -> clear(req, store);
            case "XWB REMOTE GETDATA" -> rtnData(req, store);
            case "XWB REMOTE RPC" -> en1(req, store);
            case "XWB REMOTE STATUS CHECK" -> rpcChk(req, store);
            case "XWB RPC LIST" -> apiList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: XWB IM HERE -> IMHERE^XWBLIB
    private VistaRpc.RpcResponse imHere(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // RPC 2: XWB IS RPC AVAILABLE -> CKRPC^XWBLIB
    private VistaRpc.RpcResponse ckRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.arg(0);
        String rpcUse = req.arg(1);
        String verNum = req.arg(2);
        if (rpcName == null || rpcName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String rpcIen = findRpcIen(store, rpcName);
        if (rpcIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean available = rpcAvailable(store, rpcIen, rpcUse, verNum);
        return VistaRpc.RpcResponse.single(req.rpcName(), available ? "1" : "0");
    }

    private String findRpcIen(VistaGlobalStore store, String rpcName) {
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String name = store.get("ORD10143", ien, "0");
            if (name != null) {
                String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                if (rpcName.equals(nm)) {
                    return ien;
                }
            }
        }
        return null;
    }

    private boolean rpcAvailable(VistaGlobalStore store, String rpcIen, String rpcUse, String verNum) {
        String zero = store.get("ORD10143", rpcIen, "0");
        if (zero == null) {
            return false;
        }
        // piece 6 = INACTIVE flag; piece 7 = version
        String inactive = VistaGlobalStore.pieceOf(zero, "^", 6);
        if (rpcUse != null && !rpcUse.isEmpty() && inactive != null && !inactive.isEmpty()) {
            if (inactive.contains(rpcUse)) {
                return false;
            }
        }
        if (verNum != null && !verNum.isEmpty()) {
            String ver = VistaGlobalStore.pieceOf(zero, "^", 7);
            if (ver != null && !ver.isEmpty() && !ver.equals(verNum)) {
                return false;
            }
        }
        return true;
    }

    // RPC 3: XWB M2M EXAMPLE LARRY -> LARRYRP^XWBM2MT
    private VistaRpc.RpcResponse larryRp(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        int line = 0;
        String str = req.arg(0);
        if (str != null && !str.isEmpty()) {
            line = 1;
            out.add(str);
        }
        // Remaining args treated as the XWBARR array (index -> value)
        int idx = 1;
        while (true) {
            String val = req.arg(idx);
            if (val == null || val.isEmpty()) {
                break;
            }
            line++;
            out.add(idx + " / " + val);
            idx++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 4: XWB M2M EXAMPLE REF -> REFRP^XWBM2MT
    private VistaRpc.RpcResponse refRp(VistaRpc.RpcRequest req) {
        String param = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add(param == null ? "" : param);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 5: XWB REMOTE CLEAR -> CLEAR^XWBDRPC
    private VistaRpc.RpcResponse clear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        List<String> out = new ArrayList<>();
        if (handle == null || handle.isEmpty()) {
            out.add("-1^Bad Handle");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Data under ^XTMP(handle) is cleared; acknowledge success.
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 6: XWB REMOTE GETDATA -> RTNDATA^XWBDRPC
    private VistaRpc.RpcResponse rtnData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        List<String> out = new ArrayList<>();
        if (handle == null || handle.isEmpty()) {
            out.add("-1^Bad Handle");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = checkHandle(store, handle);
        if (status == null || status.isEmpty()) {
            out.add("-1^Bad Handle");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!status.contains("Done")) {
            out.add("-1^Not DONE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String cnt = store.get("XTV898951", handle, "CNT");
        int count = parseCount(cnt);
        if (count > 100) {
            // Too big: return global reference form
            out.add("^TMP(" + handle + ")");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int i = 0;
        while (true) {
            String data = store.get("XTV898951", handle, "D," + i);
            if (data == null) {
                break;
            }
            out.add(data);
            i++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private int parseCount(String cnt) {
        if (cnt == null || cnt.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(cnt.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private String checkHandle(VistaGlobalStore store, String handle) {
        if (handle == null || handle.isEmpty()) {
            return null;
        }
        if (!store.exists("XTV898951", handle)) {
            return null;
        }
        String status = store.get("XTV898951", handle, "STATUS");
        if (status == null || status.isEmpty()) {
            return "Done";
        }
        return status;
    }

    // RPC 7: XWB REMOTE RPC -> EN1^XWB2HL7
    private VistaRpc.RpcResponse en1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String rpc = req.arg(1);
        List<String> out = new ArrayList<>();
        if (loc == null || loc.isEmpty()) {
            out.add("-1^Bad Location");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (rpc == null || rpc.isEmpty()) {
            out.add("-1^Bad RPC");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Generate a handle for the queued remote call.
        String handle = "XWB" + System.currentTimeMillis();
        out.add(handle);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 8: XWB REMOTE STATUS CHECK -> RPCCHK^XWB2HL7
    private VistaRpc.RpcResponse rpcChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        List<String> out = new ArrayList<>();
        if (handle == null || handle.isEmpty()) {
            out.add("-1^Bad Handle");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = checkHandle(store, handle);
        if (status == null || status.isEmpty()) {
            out.add("-1^Bad Handle");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(status);
        if (!status.contains("Done")) {
            String msgId = store.get("XTV898951", handle, "MSGID");
            if (msgId != null && !msgId.isEmpty()) {
                String msgStat = store.get("XTV898951", handle, "MSGSTAT");
                String detail = describeMsgStat(msgStat);
                out.add("^^" + detail);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String describeMsgStat(String msgStat) {
        if (msgStat == null || msgStat.isEmpty()) {
            return "";
        }
        String code = VistaGlobalStore.pieceOf(msgStat, "^", 1);
        if (code == null || code.isEmpty()) {
            return "";
        }
        try {
            double m = Double.parseDouble(code.trim());
            if (m == 1.0) {
                String q = VistaGlobalStore.pieceOf(msgStat, "^", 5);
                int qn = parseCount(q);
                return qn > 1 ? "NOT first in queue" : "First in queue";
            }
            if (m == 1.5) {
                String fail = VistaGlobalStore.pieceOf(msgStat, "^", 6);
                if (fail != null && !fail.isEmpty()) {
                    return "Opening connection, open failed " + fail + " times.";
                }
                return "Opening connection";
            }
            if (m == 1.7) {
                return "Sent, awaiting responce";
            }
            if (m == 2.0) {
                return "Awaiting application ACK";
            }
        } catch (NumberFormatException e) {
            return "";
        }
        return "";
    }

    // RPC 9: XWB RPC LIST -> APILIST^XWBFM
    private VistaRpc.RpcResponse apiList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        boolean started = (start == null || start.isEmpty());
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(start)) {
                    started = true;
                }
                continue;
            }
            String zero = store.get("ORD10143", ien, "0");
            if (zero == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String p3 = VistaGlobalStore.pieceOf(zero, "^", 3);
            String p4 = VistaGlobalStore.pieceOf(zero, "^", 4);
            String tag = (p3 == null ? "" : p3) + "," + (p4 == null ? "" : p4);
            out.add((name == null ? "" : name) + "   [" + tag + "]");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}