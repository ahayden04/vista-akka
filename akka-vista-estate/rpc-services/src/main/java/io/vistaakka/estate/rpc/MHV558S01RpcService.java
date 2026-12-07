package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MHV558S01RpcService implements VistaRpcService {

    private static final String LOG_GLOBAL = "XTV898951";
    private static final String XTMP_LOG = "XTMP";
    private static final String XTMP_LOG_SUB = "MHV7LOG";

    @Override
    public String packagePrefix() {
        return "MHV";
    }

    @Override
    public int packageIen() {
        return 558;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MHV LOG CONFIG",
                "MHV LOG INFO",
                "MHV LOG OFF",
                "MHV LOG ON",
                "MHV LOG PURGE",
                "MHV LOG SIZE",
                "MHV LOG DETAIL",
                "MHV LOG SUMMARY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MHV LOG CONFIG" -> logConfig(req, store);
            case "MHV LOG INFO" -> logInfo(req, store);
            case "MHV LOG OFF" -> logOff(req, store);
            case "MHV LOG ON" -> logOn(req, store);
            case "MHV LOG PURGE" -> logPurge(req, store);
            case "MHV LOG SIZE" -> logSize(req, store);
            case "MHV LOG DETAIL" -> logDetail(req, store);
            case "MHV LOG SUMMARY" -> logSummary(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse logConfig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String state = req.arg(0);
        String delete = req.arg(1);
        String level = req.arg(2);
        String names = req.arg(3);
        String autopurge = req.arg(4);
        String days = req.arg(5);

        String head = store.get(LOG_GLOBAL, "0", "");
        String created = VistaGlobalStore.pieceOf(head, "^", 2);
        String title = VistaGlobalStore.pieceOf(head, "^", 3);
        if (title == null || title.isEmpty()) {
            title = "MHV APPLICATION LOG";
        }
        if (delete == null || delete.isEmpty()) {
            delete = VistaGlobalStore.formatFmDate("");
        }
        if (level == null || level.isEmpty()) {
            level = "TRACE";
        }
        if (autopurge == null || autopurge.isEmpty()) {
            autopurge = "0";
        }
        if (days == null || days.isEmpty()) {
            days = "30";
        }
        String stateVal = (state == null || state.isEmpty()) ? "0" : state;
        String namesVal = (names == null) ? "" : names;

        String result = "1^" + stateVal + "^" + delete + "^" + created + "^"
                + level + "^" + namesVal + "^" + autopurge + "^" + days;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse logInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String head = store.get(LOG_GLOBAL, "0", "");
        String delete = VistaGlobalStore.pieceOf(head, "^", 1);
        String created = VistaGlobalStore.pieceOf(head, "^", 2);
        String title = VistaGlobalStore.pieceOf(head, "^", 3);
        String state = store.get(LOG_GLOBAL, "1", "");
        String level = store.get(LOG_GLOBAL, "1", "LEVEL");
        String names = store.get(LOG_GLOBAL, "1", "NAMES");
        String newest = newestEntry(store);

        List<String> lines = new ArrayList<>();
        lines.add(safe(head));
        lines.add(safe(delete));
        lines.add(safe(created));
        lines.add(safe(title));
        lines.add(safe(state));
        lines.add(safe(level));
        lines.add(safe(names));
        lines.add(safe(newest));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: LOGOFF^MHVUL1
    // S ^XTMP("MHV7LOG",1)=0
    // S RESULT="1^"_$P($G(^XTMP("MHV7LOG",0)),"^")
    private VistaRpc.RpcResponse logOff(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String head = store.treeGet(XTMP_LOG, XTMP_LOG_SUB, "0");
        String delete = VistaGlobalStore.pieceOf(head, "^", 1);
        String result = "1^" + safe(delete);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    // GRADUATED: LOGON^MHVUL1 (via LOGSET^MHVUL1)
    // S UPDATE("STATE")=1
    // S UPDATE("DELETE")=$G(DELETE)
    // D LOGSET(.RESULT,.UPDATE)
    // S RESULT=$P(RESULT,"^",1)_"^"_$P(RESULT,"^",3,4)
    private VistaRpc.RpcResponse logOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String deleteArg = req.arg(0);

        // LOGINFO(.CURRENT) - read current state
        String curHead = store.treeGet(XTMP_LOG, XTMP_LOG_SUB, "0");
        String curDelete = VistaGlobalStore.pieceOf(curHead, "^", 1);
        String curCreated = VistaGlobalStore.pieceOf(curHead, "^", 2);
        String curTitle = VistaGlobalStore.pieceOf(curHead, "^", 3);

        // STATE=1 (from UPDATE)
        int state = 1;

        // DELETE resolution
        String delete = (deleteArg == null) ? "" : deleteArg;
        if (delete.isEmpty() && (curDelete == null || curDelete.isEmpty())) {
            delete = "T+30";
        }
        if (state != 0 && delete.isEmpty()) {
            delete = "T+30";
        }

        // Convert DELETE via %DT (Fileman date). If invalid -> T+30.
        String deleteFm = convertFmDate(delete);
        if (deleteFm == null || deleteFm.isEmpty()) {
            deleteFm = VistaKernelLib.fmAdd(VistaKernelLib.nowFm(), 30);
        }

        // CREATED
        String created = (curCreated == null) ? "" : curCreated;
        if (created.isEmpty()) {
            created = VistaKernelLib.nowFm();
        }

        // TITLE
        String title = (curTitle == null) ? "" : curTitle;
        if (title.isEmpty()) {
            title = "MHV Application Log";
        }

        // RESULT pieces: 1=success, 2=state, 3=delete, 4=created
        String result = "1^" + state + "^" + deleteFm + "^" + created;
        // S RESULT=$P(RESULT,"^",1)_"^"_$P(RESULT,"^",3,4)
        String p1 = VistaGlobalStore.pieceOf(result, "^", 1);
        String p3 = VistaGlobalStore.pieceOf(result, "^", 3);
        String p4 = VistaGlobalStore.pieceOf(result, "^", 4);
        String finalResult = safe(p1) + "^" + safe(p3) + "^" + safe(p4);
        return VistaRpc.RpcResponse.single(req.rpcName(), finalResult);
    }

    private VistaRpc.RpcResponse logPurge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dtm = req.arg(0);
        if (dtm == null || dtm.isEmpty()) {
            dtm = VistaGlobalStore.formatFmDate("");
        }
        String result = "1^" + dtm;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    // GRADUATED: LOGSIZE^MHVUL1
    // Iterate ^XTMP("MHV7LOG",2,DTM,J) entries; count entries, nodes, bytes.
    private VistaRpc.RpcResponse logSize(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long entryCount = 0L;
        long nodeCount = 0L;
        long byteCount = 0L;

        String dtm = "";
        while (true) {
            dtm = store.treeOrder(XTMP_LOG, 1, XTMP_LOG_SUB, "2", dtm);
            if (dtm == null || dtm.isEmpty()) {
                break;
            }
            String job = "";
            while (true) {
                job = store.treeOrder(XTMP_LOG, 1, XTMP_LOG_SUB, "2", dtm, job);
                if (job == null || job.isEmpty()) {
                    break;
                }
                entryCount++;
                // BASE = ^XTMP("MHV7LOG",2,DTM,J
                String base = "^XTMP(\"MHV7LOG\",2," + dtm + "," + job;
                int lbase = base.length();
                // Walk all descendants of this entry via $Q semantics approximated by treeOrder
                // Count the entry node itself plus all descendant nodes.
                countNodes(store, base, lbase, dtm, job, new long[]{nodeCount, byteCount});
                // Re-read accumulators
                nodeCount = NODE_ACC[0];
                byteCount = BYTE_ACC[0];
            }
        }

        List<String> lines = new ArrayList<>();
        lines.add(String.valueOf(entryCount));
        lines.add(String.valueOf(nodeCount));
        lines.add(String.valueOf(byteCount));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // Accumulators used by countNodes (thread-local to avoid shared state issues)
    private static final ThreadLocal<long[]> NODE_ACC_TL = ThreadLocal.withInitial(() -> new long[]{0L, 0L});
    private static long[] NODE_ACC = new long[]{0L, 0L};
    private static long[] BYTE_ACC = new long[]{0L, 0L};

    private void countNodes(VistaGlobalStore store, String base, int lbase,
                            String dtm, String job, long[] acc) {
        // The entry node itself: ^XTMP("MHV7LOG",2,DTM,J)
        String entryVal = store.treeGet(XTMP_LOG, XTMP_LOG_SUB, "2", dtm, job);
        if (entryVal != null) {
            // $Q(@I) where I=BASE_")" -> the entry node value
            String i = base + ")";
            acc[0] += 1;
            acc[1] += i.length() + entryVal.length() - lbase;
        }
        // Descendants: walk subscripts under (DTM,J)
        walkDescendants(store, base, lbase, dtm, job, new ArrayList<>(), acc);
    }

    private void walkDescendants(VistaGlobalStore store, String base, int lbase,
                                 String dtm, String job, List<String> path, long[] acc) {
        String cur = "";
        while (true) {
            cur = store.treeOrder(XTMP_LOG, 1, buildSubs(dtm, job, path, cur));
            if (cur == null || cur.isEmpty()) {
                break;
            }
            List<String> childPath = new ArrayList<>(path);
            childPath.add(cur);
            String val = store.treeGet(XTMP_LOG, buildSubs(dtm, job, childPath, null));
            if (val != null) {
                StringBuilder sb = new StringBuilder(base);
                for (String p : childPath) {
                    sb.append(",").append(p);
                }
                String i = sb.toString() + ")";
                acc[0] += 1;
                acc[1] += i.length() + val.length() - lbase;
            }
            walkDescendants(store, base, lbase, dtm, job, childPath, acc);
        }
    }

    private String[] buildSubs(String dtm, String job, List<String> path, String current) {
        List<String> subs = new ArrayList<>();
        subs.add(XTMP_LOG_SUB);
        subs.add("2");
        subs.add(dtm);
        subs.add(job);
        subs.addAll(path);
        subs.add(current == null ? "" : current);
        return subs.toArray(new String[0]);
    }

    private VistaRpc.RpcResponse logDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dtm = req.arg(0);
        String job = req.arg(1);
        if (dtm == null || dtm.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String val = store.get(LOG_GLOBAL, dtm, job == null ? "" : job);
        if (val != null && !val.isEmpty()) {
            lines.add(val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse logSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens(LOG_GLOBAL);
        Map<String, Integer> counts = new LinkedHashMap<>();
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String val = store.get(LOG_GLOBAL, ien, "");
            if (val == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(val, "^", 1);
            if (name == null || name.isEmpty()) {
                name = "UNKNOWN";
            }
            counts.merge(name, 1, Integer::sum);
        }
        List<String> lines = new ArrayList<>();
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            lines.add(e.getKey() + "^" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String newestEntry(VistaGlobalStore store) {
        List<String> iens = store.orderIens(LOG_GLOBAL);
        if (iens.isEmpty()) {
            return "";
        }
        String first = iens.get(0);
        return first == null ? "" : first;
    }

    private String oldestEntry(VistaGlobalStore store) {
        List<String> iens = store.orderIens(LOG_GLOBAL);
        if (iens.isEmpty()) {
            return "";
        }
        String last = iens.get(iens.size() - 1);
        return last == null ? "" : last;
    }

    private static String convertFmDate(String in) {
        if (in == null || in.isEmpty()) {
            return "";
        }
        String s = in.trim();
        if (s.isEmpty()) {
            return "";
        }
        // Handle T+n / T-n relative to today
        if (s.length() > 1 && (s.charAt(0) == 'T' || s.charAt(0) == 't')) {
            char sign = s.charAt(1);
            if (sign == '+' || sign == '-') {
                try {
                    int days = Integer.parseInt(s.substring(2).trim());
                    String today = VistaKernelLib.nowFm();
                    return VistaKernelLib.fmAdd(today, sign == '+' ? days : -days);
                } catch (NumberFormatException e) {
                    return "";
                }
            }
        }
        // Numeric Fileman date
        boolean allDigits = true;
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                allDigits = false;
                break;
            }
        }
        if (allDigits) {
            return s;
        }
        return "";
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}
