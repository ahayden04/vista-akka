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

public final class XWB501S01RpcService implements VistaRpcService {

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
                "XWB ARE RPCS AVAILABLE",
                "XWB CREATE CONTEXT",
                "XWB DEFERRED CLEAR",
                "XWB DEFERRED CLEARALL",
                "XWB DEFERRED GETDATA",
                "XWB DEFERRED RPC",
                "XWB DEFERRED STATUS",
                "XWB DIRECT RPC",
                "XWB EGCHO BIG LIST",
                "XWB EGCHO LIST",
                "XWB EGCHO MEMO",
                "XWB EGCHO SORT LIST",
                "XWB EGCHO STRING",
                "XWB EXAMPLE BIG TEXT",
                "XWB EXAMPLE ECHO STRING",
                "XWB EXAMPLE GET LIST",
                "XWB EXAMPLE GLOBAL SORT",
                "XWB EXAMPLE SORT NUMBERS",
                "XWB EXAMPLE TRAP PARAMS",
                "XWB EXAMPLE WPTEXT",
                "XWB FILE LIST",
                "XWB FILENAME CHECK",
                "XWB GET BROKER INFO",
                "XWB GET VARIABLE VALUE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XWB ARE RPCS AVAILABLE" -> areRpcsAvailable(req, store);
            case "XWB CREATE CONTEXT" -> createContext(req, store);
            case "XWB DEFERRED CLEAR" -> deferredClear(req, store);
            case "XWB DEFERRED CLEARALL" -> deferredClearAll(req, store);
            case "XWB DEFERRED GETDATA" -> deferredGetData(req, store);
            case "XWB DEFERRED RPC" -> deferredRpc(req, store);
            case "XWB DEFERRED STATUS" -> deferredStatus(req, store);
            case "XWB DIRECT RPC" -> directRpc(req, store);
            case "XWB EGCHO BIG LIST" -> egchoBigList(req, store);
            case "XWB EGCHO LIST" -> egchoList(req, store);
            case "XWB EGCHO MEMO" -> egchoMemo(req, store);
            case "XWB EGCHO SORT LIST" -> egchoSortList(req, store);
            case "XWB EGCHO STRING" -> egchoString(req, store);
            case "XWB EXAMPLE BIG TEXT" -> exampleBigText(req, store);
            case "XWB EXAMPLE ECHO STRING" -> exampleEchoString(req, store);
            case "XWB EXAMPLE GET LIST" -> exampleGetList(req, store);
            case "XWB EXAMPLE GLOBAL SORT" -> exampleGlobalSort(req, store);
            case "XWB EXAMPLE SORT NUMBERS" -> exampleSortNumbers(req, store);
            case "XWB EXAMPLE TRAP PARAMS" -> exampleTrapParams(req, store);
            case "XWB EXAMPLE WPTEXT" -> exampleWpText(req, store);
            case "XWB FILE LIST" -> fileList(req, store);
            case "XWB FILENAME CHECK" -> fileNameCheck(req, store);
            case "XWB GET BROKER INFO" -> getBrokerInfo(req, store);
            case "XWB GET VARIABLE VALUE" -> getVariableValue(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: XWB ARE RPCS AVAILABLE
    private VistaRpc.RpcResponse areRpcsAvailable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        List<String> lines = new ArrayList<>();
        String rpcList = req.arg(0);
        if (rpcList == null || rpcList.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        String[] entries = rpcList.split("\n", -1);
        int idx = 0;
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(entry, "^", 1);
            String ver = VistaGlobalStore.pieceOf(entry, "^", 2);
            int avail = 0;
            if (name != null && !name.isEmpty()) {
                List<String> iens = store.searchByNamePrefix("ORD10143", name, 1);
                if (iens != null && !iens.isEmpty()) {
                    String ien = iens.get(0);
                    String inactive = store.get("ORD10143", ien, "INACTIVE");
                    if (inactive == null || inactive.isEmpty() || "0".equals(inactive)) {
                        if (ver == null || ver.isEmpty()) {
                            avail = 1;
                        } else {
                            String storedVer = store.get("ORD10143", ien, "VERSION");
                            if (storedVer != null && storedVer.equals(ver)) {
                                avail = 1;
                            }
                        }
                    }
                }
            }
            lines.add(idx + "^" + avail);
            idx++;
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 2: XWB CREATE CONTEXT
    private VistaRpc.RpcResponse createContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "1");
        }
        List<String> iens = store.searchByNamePrefix("DIC49", option, 1);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName,
                    "The context '" + option + "' does not exist on server.");
        }
        String ien = iens.get(0);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "0");
        }
        String progMode = store.get("XTV898951", duz, "XUPROGMODE");
        if (progMode != null && !progMode.isEmpty() && !"0".equals(progMode)) {
            return VistaRpc.RpcResponse.single(rpcName, "1");
        }
        String access = store.get("DIC49", ien, "ACCESS");
        if (access != null && !access.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "1");
        }
        return VistaRpc.RpcResponse.single(rpcName, "0");
    }

    // RPC 3: XWB DEFERRED CLEAR
    private VistaRpc.RpcResponse deferredClear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String handle = req.arg(0);
        if (handle == null || handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^1"));
        }
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^1"));
    }

    // RPC 4: XWB DEFERRED CLEARALL
    private VistaRpc.RpcResponse deferredClearAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^1"));
    }

    // RPC 5: XWB DEFERRED GETDATA
    private VistaRpc.RpcResponse deferredGetData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String handle = req.arg(0);
        if (handle == null || handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^Bad Handle"));
        }
        String status = store.get("XTV898951", handle, "STATUS");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^Bad Handle"));
        }
        if (!status.contains("Done")) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^Not DONE"));
        }
        List<String> lines = new ArrayList<>();
        String cnt = store.get("XTV898951", handle, "CNT");
        int count = 0;
        if (cnt != null && !cnt.isEmpty()) {
            try {
                count = Integer.parseInt(cnt.trim());
            } catch (NumberFormatException e) {
                count = 0;
            }
        }
        if (count > 100) {
            lines.add("0^@GLOBAL");
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        int i = 0;
        while (true) {
            String data = store.get("XTV898951", handle, "D" + i);
            if (data == null) {
                break;
            }
            lines.add(i + "^" + data);
            i++;
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 6: XWB DEFERRED RPC
    private VistaRpc.RpcResponse deferredRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String targetRpc = req.arg(0);
        if (targetRpc == null || targetRpc.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^RPC not found"));
        }
        String name = VistaGlobalStore.pieceOf(targetRpc, "^", 1);
        List<String> iens = store.searchByNamePrefix("ORD10143", name, 1);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^RPC not found"));
        }
        String ien = iens.get(0);
        String inactive = store.get("ORD10143", ien, "INACTIVE");
        if (inactive != null && !inactive.isEmpty() && !"0".equals(inactive)) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^RPC Access Blocked"));
        }
        String handle = "XWB" + System.currentTimeMillis();
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^" + handle));
    }

    // RPC 7: XWB DEFERRED STATUS
    private VistaRpc.RpcResponse deferredStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String handle = req.arg(0);
        if (handle == null || handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^Bad Handle"));
        }
        String status = store.get("XTV898951", handle, "STATUS");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^Bad Handle"));
        }
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^" + status));
    }

    // RPC 8: XWB DIRECT RPC
    private VistaRpc.RpcResponse directRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String loc = req.arg(0);
        String targetRpc = req.arg(1);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^No Location"));
        }
        if (targetRpc == null || targetRpc.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^No RPC"));
        }
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^-1^No Message returned"));
    }

    // RPC 9: XWB EGCHO BIG LIST
    private VistaRpc.RpcResponse egchoBigList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            if (i > 0) {
                sb.append('D');
            }
        }
        String z = sb.toString();
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= 2048; i++) {
            lines.add(i + "^" + z);
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 10: XWB EGCHO LIST
    private VistaRpc.RpcResponse egchoList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= 28; i++) {
            lines.add(i + "^List Item #" + i);
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 11: XWB EGCHO MEMO
    private VistaRpc.RpcResponse egchoMemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String memo = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("-9000^DHCP RECEIVED:");
        if (memo != null && !memo.isEmpty()) {
            String[] parts = memo.split("\n", -1);
            int idx = 0;
            for (String part : parts) {
                lines.add(idx + "^" + part);
                idx++;
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 12: XWB EGCHO SORT LIST
    private VistaRpc.RpcResponse egchoSortList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String direction = req.arg(0);
        String array = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (array == null || array.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        TreeMap<Long, String> sorted = new TreeMap<>();
        String[] parts = array.split("\n", -1);
        for (String part : parts) {
            if (part == null || part.isEmpty()) {
                continue;
            }
            String key = VistaGlobalStore.pieceOf(part, "^", 1);
            if (key == null || key.isEmpty()) {
                continue;
            }
            try {
                long k = Long.parseLong(key.trim());
                sorted.put(k, key);
            } catch (NumberFormatException e) {
                // skip non-numeric
            }
        }
        int idx = 1;
        if ("LO".equals(direction)) {
            for (Map.Entry<Long, String> e : sorted.entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        } else if ("HI".equals(direction)) {
            for (Map.Entry<Long, String> e : sorted.descendingMap().entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 13: XWB EGCHO STRING
    private VistaRpc.RpcResponse egchoString(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String input = req.arg(0);
        return VistaRpc.RpcResponse.single(rpcName, input == null ? "" : input);
    }

    // RPC 14: XWB EXAMPLE BIG TEXT
    private VistaRpc.RpcResponse exampleBigText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String array = req.arg(0);
        int charCount = 0;
        int lineCount = 0;
        if (array != null && !array.isEmpty()) {
            String[] parts = array.split("\n", -1);
            for (String part : parts) {
                if (part == null) {
                    continue;
                }
                lineCount++;
                charCount += part.length();
            }
        }
        return VistaRpc.RpcResponse.single(rpcName, charCount + "^" + lineCount);
    }

    // RPC 15: XWB EXAMPLE ECHO STRING
    private VistaRpc.RpcResponse exampleEchoString(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String input = req.arg(0);
        return VistaRpc.RpcResponse.single(rpcName, input == null ? "" : input);
    }

    // RPC 16: XWB EXAMPLE GET LIST
    private VistaRpc.RpcResponse exampleGetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String what = req.arg(0);
        String qtyStr = req.arg(1);
        int qty = 0;
        if (qtyStr != null && !qtyStr.isEmpty()) {
            try {
                qty = Integer.parseInt(qtyStr.trim());
            } catch (NumberFormatException e) {
                qty = 0;
            }
        }
        List<String> lines = new ArrayList<>();
        if ("LINES".equals(what)) {
            StringBuilder l = new StringBuilder();
            for (int i = 0; i < 128; i++) {
                if (i > 0) {
                    l.append('-');
                }
            }
            String pad = l.toString();
            for (int i = 1; i <= qty; i++) {
                String v = "Line #" + i;
                int vlen = v.length();
                if (i > vlen) {
                    int need = qty + vlen > 255 ? 255 - vlen : qty - vlen;
                    if (need > 0) {
                        v = v + pad.substring(0, Math.min(need, pad.length()));
                    }
                }
                lines.add(i + "^" + v);
            }
        } else {
            for (int i = 1; i <= qty; i++) {
                for (int j = 1; j <= 64; j++) {
                    String s = i + "-Kilobyte******";
                    String v = s.length() > 16 ? s.substring(0, 16) : s;
                    lines.add((i * 100 + j) + "^" + v);
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 17: XWB EXAMPLE GLOBAL SORT
    private VistaRpc.RpcResponse exampleGlobalSort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String direction = req.arg(0);
        String root = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (root == null || root.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        TreeMap<Long, String> sorted = new TreeMap<>();
        List<String> iens = store.orderIens("XTV898951");
        if (iens != null) {
            for (String ien : iens) {
                String v = store.get("XTV898951", ien, "VALUE");
                if (v == null || v.isEmpty()) {
                    continue;
                }
                try {
                    long k = Long.parseLong(v.trim());
                    sorted.put(k, v);
                } catch (NumberFormatException e) {
                    // skip
                }
            }
        }
        int idx = 1;
        if ("LO".equals(direction)) {
            for (Map.Entry<Long, String> e : sorted.entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        } else {
            for (Map.Entry<Long, String> e : sorted.descendingMap().entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 18: XWB EXAMPLE SORT NUMBERS
    private VistaRpc.RpcResponse exampleSortNumbers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String direction = req.arg(0);
        String array = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (array == null || array.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        TreeMap<Long, String> sorted = new TreeMap<>();
        String[] parts = array.split("\n", -1);
        for (String part : parts) {
            if (part == null || part.isEmpty()) {
                continue;
            }
            String val = VistaGlobalStore.pieceOf(part, "^", 2);
            if (val == null || val.isEmpty()) {
                val = VistaGlobalStore.pieceOf(part, "^", 1);
            }
            if (val == null || val.isEmpty()) {
                continue;
            }
            try {
                long k = Long.parseLong(val.trim());
                sorted.put(k, val);
            } catch (NumberFormatException e) {
                // skip
            }
        }
        int idx = 1;
        if ("LO".equals(direction)) {
            for (Map.Entry<Long, String> e : sorted.entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        } else {
            for (Map.Entry<Long, String> e : sorted.descendingMap().entrySet()) {
                lines.add(idx + "^" + e.getValue());
                idx++;
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 19: XWB EXAMPLE TRAP PARAMS
    private VistaRpc.RpcResponse exampleTrapParams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        return VistaRpc.RpcResponse.single(rpcName, "1");
    }

    // RPC 20: XWB EXAMPLE WPTEXT
    private VistaRpc.RpcResponse exampleWpText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        List<String> lines = new ArrayList<>();
        String desc = store.get("ORD10143", "1", "DESCRIPTION");
        if (desc != null && !desc.isEmpty()) {
            String[] parts = desc.split("\n", -1);
            int idx = 1;
            for (String part : parts) {
                lines.add(idx + "^" + part);
                idx++;
            }
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 21: XWB FILE LIST
    private VistaRpc.RpcResponse fileList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String start = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpcName, lines);
        }
        int idx = 1;
        boolean started = start == null || start.isEmpty();
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(start)) {
                    started = true;
                } else {
                    continue;
                }
            }
            String name = store.get("DIC4", ien, "NAME");
            String num = store.get("DIC4", ien, "NUMBER");
            if (name == null) {
                name = "";
            }
            if (num == null) {
                num = "";
            }
            lines.add(idx + "^" + name + "   [" + num + "]");
            idx++;
        }
        return VistaRpc.RpcResponse.array(rpcName, lines);
    }

    // RPC 22: XWB FILENAME CHECK
    private VistaRpc.RpcResponse fileNameCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String fname = req.arg(0);
        if (fname == null || fname.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "0");
        }
        List<String> iens = store.searchByNamePrefix("DIC4", fname, 1);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "0");
        }
        return VistaRpc.RpcResponse.single(rpcName, iens.get(0));
    }

    // RPC 23: XWB GET BROKER INFO
    private VistaRpc.RpcResponse getBrokerInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String timeout = store.get("XTV898951", "1", "BROKER_TIMEOUT");
        if (timeout == null || timeout.isEmpty()) {
            timeout = "0";
        }
        return VistaRpc.RpcResponse.array(rpcName, List.of("0^" + timeout));
    }

    // RPC 24: XWB GET VARIABLE VALUE
    private VistaRpc.RpcResponse getVariableValue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpcName = req.rpcName();
        String variable = req.arg(0);
        if (variable == null || variable.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpcName, "");
        }
        String upper = variable.toUpperCase();
        if (upper.contains("$G(^") || upper.contains("$GET(^")
                || upper.contains("$O(^") || upper.contains("$ORDER(^")) {
            return VistaRpc.RpcResponse.single(rpcName, "");
        }
        String duz = req.duz();
        if (duz != null && !duz.isEmpty()) {
            String loa = store.get("XTV898951", duz, "LOA");
            if (loa != null && !loa.isEmpty()) {
                try {
                    int loaVal = Integer.parseInt(loa.trim());
                    if (loaVal < 2) {
                        return VistaRpc.RpcResponse.single(rpcName, "");
                    }
                } catch (NumberFormatException e) {
                    // ignore
                }
            }
        }
        return VistaRpc.RpcResponse.single(rpcName, variable);
    }
}