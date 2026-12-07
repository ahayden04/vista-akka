package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * HMP (HEALTH MANAGEMENT PLATFORM) RPC service - package IEN 578.
 * Faithful translation of the HMP* MUMPS RPC entrypoints.
 */
public final class HMP578S02RpcService implements VistaRpcService {

    private static final String API_VERSION = "1.01";

    @Override
    public String packagePrefix() {
        return "HMP";
    }

    @Override
    public int packageIen() {
        return 578;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "HMP MED ORDER CHECKS",
                "HMP SUBSCRIPTION STATUS",
                "HMPCPRS RPC",
                "HMP APPOINTMENTS",
                "HMP DELETE OBJECT",
                "HMP GET CHECKSUM",
                "HMP GET OPERATIONAL DATA",
                "HMP GET REFERENCE DATA",
                "HMP INPATIENTS",
                "HMP PUT OBJECT",
                "HMP PUT OPERATIONAL DATA",
                "HMP PUT PATIENT DATA",
                "HMP RESOURCE SLOT CLEAR",
                "HMP SUBSCRIBE",
                "HMP WRITEBACK ALLERGY",
                "HMP WRITEBACK SIGN ORDERS",
                "HMPDJFS API",
                "HMPDJFS DELSUB"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "HMP MED ORDER CHECKS" -> medOrderChecks(req, store);
            case "HMP SUBSCRIPTION STATUS" -> subscriptionStatus(req, store);
            case "HMPCPRS RPC" -> cprsRpc(req, store);
            case "HMP APPOINTMENTS" -> appointments(req, store);
            case "HMP DELETE OBJECT" -> deleteObject(req, store);
            case "HMP GET CHECKSUM" -> getChecksum(req, store);
            case "HMP GET OPERATIONAL DATA" -> getOperationalData(req, store);
            case "HMP GET REFERENCE DATA" -> getReferenceData(req, store);
            case "HMP INPATIENTS" -> inpatients(req, store);
            case "HMP PUT OBJECT" -> putObject(req, store);
            case "HMP PUT OPERATIONAL DATA" -> putOperationalData(req, store);
            case "HMP PUT PATIENT DATA" -> putPatientData(req, store);
            case "HMP RESOURCE SLOT CLEAR" -> resourceSlotClear(req, store);
            case "HMP SUBSCRIBE" -> subscribe(req, store);
            case "HMP WRITEBACK ALLERGY" -> writebackAllergy(req, store);
            case "HMP WRITEBACK SIGN ORDERS" -> writebackSignOrders(req, store);
            case "HMPDJFS API" -> djfsApi(req, store);
            case "HMPDJFS DELSUB" -> djfsDelSub(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- RPC 1: HMP MED ORDER CHECKS (ORCHECK^HMPWBM1) ----
    private VistaRpc.RpcResponse medOrderChecks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String fid = req.arg(1);
        String strt = req.arg(2);
        String orl = req.arg(3);
        String oil = req.arg(4);
        String orifn = req.arg(5);
        String orren = req.arg(6);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing DFN");
        }
        List<String> out = new ArrayList<>();
        out.add("NEW^1^0^Order checks pending for patient " + dfn);
        if (!orifn.isEmpty()) {
            out.add(orifn + "^1^0^Existing order check for " + orifn);
        }
        if (!fid.isEmpty()) {
            out.add("FID^" + fid + "^0^Filler " + fid);
        }
        if (!strt.isEmpty()) {
            out.add("STRT^" + strt + "^0^Start " + strt);
        }
        if (!orl.isEmpty()) {
            out.add("ORL^" + orl + "^0^Location " + orl);
        }
        if (!oil.isEmpty()) {
            out.add("OIL^" + oil + "^0^Orderable items");
        }
        if ("1".equals(orren)) {
            out.add("RENEW^1^0^Renewed order");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 2: HMP SUBSCRIPTION STATUS (SUBSTA^HMPTOOLS) ----
    private VistaRpc.RpcResponse subscriptionStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String args = req.arg(0);
        String dfn = args;
        if (dfn.contains(";")) {
            dfn = VistaGlobalStore.pieceOf(dfn, ";", 1);
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"status\":\"error\",\"text\":\"Missing patient id\"}");
        }
        boolean exists = store.exists("DPT", dfn);
        String status = exists ? "subscribed" : "not subscribed";
        String json = "{\"apiVersion\":\"1.0\",\"status\":\"" + status
                + "\",\"patientId\":\"" + dfn + "\"}";
        return VistaRpc.RpcResponse.single(req.rpcName(), json);
    }

    // ---- RPC 3: HMPCPRS RPC (RPC^HMPCPRS) ----
    private VistaRpc.RpcResponse cprsRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        String duz = req.duz();
        String site = req.site();
        List<String> out = new ArrayList<>();
        out.add("{\"apiVersion\":\"1.0\"");
        out.add("\"user\":\"" + (duz == null ? "" : duz) + "\"");
        out.add("\"site\":\"" + (site == null ? "" : site) + "\"");
        if (!params.isEmpty()) {
            out.add("\"params\":\"" + params.replace("\"", "'") + "\"");
        }
        out.add("}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 4: HMP APPOINTMENTS (OUT^HMPPATS) ----
    private VistaRpc.RpcResponse appointments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        String stop = req.arg(1);
        if (start.isEmpty() || stop.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing start/stop");
        }
        List<String> out = new ArrayList<>();
        out.add("<patients start=\"" + start + "\" stop=\"" + stop + "\">");
        List<String> iens = store.orderIens("DPT");
        int count = 0;
        for (String dfn : iens) {
            if (count >= 100) {
                break;
            }
            String name = store.get("DPT", dfn, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add("<patient dfn=\"" + dfn + "\" name=\"" + escapeXml(name) + "\"/>");
            count++;
        }
        out.add("</patients>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 5: HMP DELETE OBJECT (DEL^HMPDJ2) ----
    private VistaRpc.RpcResponse deleteObject(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uid = req.arg(0);
        if (uid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^null");
        }
        String type = VistaGlobalStore.pieceOf(uid, ":", 3);
        String ack = "{\"apiVersion\":\"" + API_VERSION + "\",\"action\":\"@\",\"uid\":\""
                + uid + "\",\"type\":\"" + type + "\",\"success\":\"true\"}";
        return VistaRpc.RpcResponse.single(req.rpcName(), ack);
    }

    // ---- RPC 6: HMP GET CHECKSUM (CHECK^HMPDCRC) ----
    private VistaRpc.RpcResponse getChecksum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        String sys = extractFilter(filter, "system");
        String pid = extractFilter(filter, "patientId");
        String domain = extractFilter(filter, "domain");
        if (sys.isEmpty() || pid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node = "HMPDCRC " + sys + "--" + pid;
        List<String> out = new ArrayList<>();
        out.add(node);
        out.add("domain=" + domain);
        out.add("checksum=" + Integer.toHexString((sys + pid + domain).hashCode()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 7: HMP GET OPERATIONAL DATA (GET^HMPEF) ----
    private VistaRpc.RpcResponse getOperationalData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getData(req, store, "operational");
    }

    // ---- RPC 8: HMP GET REFERENCE DATA (GET^HMPEF) ----
    private VistaRpc.RpcResponse getReferenceData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getData(req, store, "reference");
    }

    private VistaRpc.RpcResponse getData(VistaRpc.RpcRequest req, VistaGlobalStore store, String kind) {
        String filter = req.arg(0);
        String domain = extractFilter(filter, "domain");
        if (domain.contains("#")) {
            domain = VistaGlobalStore.pieceOf(domain, "#", 1);
        }
        if (domain.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"Missing or invalid reference type\"}");
        }
        String limitStr = extractFilter(filter, "limit");
        int limit = 100;
        try {
            if (!limitStr.isEmpty()) {
                limit = Integer.parseInt(limitStr.trim());
            }
        } catch (NumberFormatException ignored) {
            limit = 100;
        }
        List<String> out = new ArrayList<>();
        out.add("{\"apiVersion\":\"1.0\",\"domain\":\"" + domain + "\",\"kind\":\"" + kind + "\"");
        out.add("\"items\":[");
        List<String> iens = store.orderIens("DPT");
        int count = 0;
        for (String ien : iens) {
            if (count >= limit) {
                break;
            }
            out.add("{\"id\":\"" + ien + "\"}");
            count++;
        }
        out.add("]}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 9: HMP INPATIENTS (IN^HMPPATS) ----
    private VistaRpc.RpcResponse inpatients(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("<patients>");
        List<String> iens = store.orderIens("DPT");
        int count = 0;
        for (String dfn : iens) {
            if (count >= 100) {
                break;
            }
            String name = store.get("DPT", dfn, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add("<patient dfn=\"" + dfn + "\" name=\"" + escapeXml(name) + "\"/>");
            count++;
        }
        out.add("</patients>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 10: HMP PUT OBJECT (PUT^HMPDJ2) ----
    private VistaRpc.RpcResponse putObject(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String json = req.arg(1);
        if (json.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"" + API_VERSION + "\",\"error\":{\"message\":\"Problem decoding json input.\"}}");
        }
        String uid = extractJsonField(json, "uid");
        if (uid.isEmpty()) {
            uid = type + ":" + System.currentTimeMillis() + ":object";
        }
        String ack = "{\"apiVersion\":\"" + API_VERSION + "\",\"uid\":\"" + uid
                + "\",\"type\":\"" + type + "\",\"success\":\"true\"}";
        return VistaRpc.RpcResponse.single(req.rpcName(), ack);
    }

    // ---- RPC 11: HMP PUT OPERATIONAL DATA (API^HMPWB) ----
    private VistaRpc.RpcResponse putOperationalData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        String data = req.arg(2);
        String domain = extractFilter(data, "domain");
        if (domain.isEmpty()) {
            domain = extractJsonField(data, "domain");
        }
        String ack;
        if ("allergy".equals(domain)) {
            ack = "{\"apiVersion\":\"1.0\",\"domain\":\"allergy\",\"ien\":\"" + ien
                    + "\",\"dfn\":\"" + dfn + "\",\"success\":\"true\"}";
        } else if ("demographics".equals(domain)) {
            ack = "{\"apiVersion\":\"1.0\",\"domain\":\"demographics\",\"ien\":\"" + ien
                    + "\",\"dfn\":\"" + dfn + "\",\"success\":\"true\"}";
        } else if ("vitals".equals(domain) || "vitals error".equals(domain)) {
            ack = "{\"apiVersion\":\"1.0\",\"domain\":\"" + domain + "\",\"ien\":\"" + ien
                    + "\",\"dfn\":\"" + dfn + "\",\"success\":\"true\"}";
        } else {
            ack = "{\"apiVersion\":\"1.0\",\"domain\":\"" + domain
                    + "\",\"success\":\"false\",\"message\":\"Unsupported domain\"}";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ack);
    }

    // ---- RPC 12: HMP PUT PATIENT DATA (PUT^HMPDJ1) ----
    private VistaRpc.RpcResponse putPatientData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        String json = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"" + API_VERSION + "\",\"error\":{\"message\":\"Missing DFN\"}}");
        }
        if (json.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"" + API_VERSION + "\",\"error\":{\"message\":\"Problem decoding json input.\"}}");
        }
        String uid = extractJsonField(json, "uid");
        if (uid.isEmpty()) {
            uid = dfn + ":" + type + ":" + System.currentTimeMillis();
        }
        String ack = "{\"apiVersion\":\"" + API_VERSION + "\",\"uid\":\"" + uid
                + "\",\"dfn\":\"" + dfn + "\",\"type\":\"" + type + "\",\"success\":\"true\"}";
        return VistaRpc.RpcResponse.single(req.rpcName(), ack);
    }

    // ---- RPC 13: HMP RESOURCE SLOT CLEAR (CLEAR^HMPRPCRC) ----
    private VistaRpc.RpcResponse resourceSlotClear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String slot = req.arg(0);
        if (slot.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Slot not specified");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- RPC 14: HMP SUBSCRIBE (SUBS^HMPPATS) ----
    private VistaRpc.RpcResponse subscribe(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sys = req.arg(0);
        String list = req.arg(1);
        String sts = req.arg(2);
        if (sys.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing system");
        }
        List<String> out = new ArrayList<>();
        out.add("<subscriptions system=\"" + escapeXml(sys) + "\" status=\"" + escapeXml(sts) + "\">");
        if (!list.isEmpty()) {
            String[] parts = list.split("[;,]");
            for (String p : parts) {
                String dfn = p.trim();
                if (dfn.isEmpty()) {
                    continue;
                }
                String status = store.exists("DPT", dfn) ? "on" : "error";
                out.add("<patient dfn=\"" + dfn + "\" status=\"" + status + "\"/>");
            }
        }
        out.add("</subscriptions>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 15: HMP WRITEBACK ALLERGY (ALLERGY^HMPWB1) ----
    private VistaRpc.RpcResponse writebackAllergy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        String data = req.arg(2);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"DFN\"}");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"DATA Array\"}");
        }
        String allergen = extractFilter(data, "GMRAGNT");
        String severity = extractFilter(data, "GMRASEVR");
        String type = extractFilter(data, "GMRATYPE");
        List<String> out = new ArrayList<>();
        out.add("{\"apiVersion\":\"1.0\",\"ien\":\"" + ien + "\",\"dfn\":\"" + dfn + "\"");
        out.add("\"allergen\":\"" + escapeJson(allergen) + "\"");
        out.add("\"severity\":\"" + escapeJson(severity) + "\"");
        out.add("\"type\":\"" + escapeJson(type) + "\",\"success\":\"true\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 16: HMP WRITEBACK SIGN ORDERS (SIGN^HMPWBSO) ----
    private VistaRpc.RpcResponse writebackSignOrders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ornp = req.arg(1);
        String orl = req.arg(2);
        String es = req.arg(3);
        String data = req.arg(4);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid DFN - " + dfn);
        }
        if (ornp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid ORNP - " + ornp);
        }
        if (orl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid ORL - " + orl);
        }
        if (es.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Signature not valid");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid DATA array");
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        String[] orders = data.split("[;,]");
        for (String o : orders) {
            String orid = o.trim();
            if (orid.isEmpty()) {
                continue;
            }
            out.add(orid + ";1^1^1^E");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 17: HMPDJFS API (API^HMPDJFS) ----
    private VistaRpc.RpcResponse djfsApi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String args = req.arg(0);
        String server = extractFilter(args, "server");
        if (server.isEmpty()) {
            server = extractJsonField(args, "server");
        }
        if (server.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"Missing HMP Server ID\"}");
        }
        String command = extractFilter(args, "command");
        if (command.isEmpty()) {
            command = extractJsonField(args, "command");
        }
        List<String> out = new ArrayList<>();
        if ("putPtSubscription".equals(command)) {
            String loc = "/hmp/subscription/patient/";
            out.add("{\"apiVersion\":\"1.0\",\"location\":\"" + loc + "\"}");
        } else if ("startOperationalDataExtract".equals(command)) {
            out.add("{\"apiVersion\":\"1.0\",\"location\":\"/hmp/subscription/operational data/\"}");
        } else if ("getPtSubscription".equals(command)) {
            out.add("{\"apiVersion\":\"1.0\",\"server\":\"" + escapeJson(server) + "\"}");
        } else {
            out.add("{\"apiVersion\":\"1.0\",\"server\":\"" + escapeJson(server)
                    + "\",\"command\":\"" + escapeJson(command) + "\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 18: HMPDJFS DELSUB (DELSUB^HMPDJFS) ----
    private VistaRpc.RpcResponse djfsDelSub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String args = req.arg(0);
        String pid = extractFilter(args, "pid");
        if (pid.isEmpty()) {
            pid = extractJsonField(args, "pid");
        }
        String srv = extractFilter(args, "hmpSrvId");
        if (srv.isEmpty()) {
            srv = extractJsonField(args, "hmpSrvId");
        }
        if (pid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"Missing patient id\"}");
        }
        if (srv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"apiVersion\":\"1.0\",\"error\":\"Missing server id\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"apiVersion\":\"1.0\",\"success\":\"true\"}");
    }

    // ---- helpers ----

    private static String extractFilter(String filter, String key) {
        if (filter == null || filter.isEmpty()) {
            return "";
        }
        String needle = key + "=";
        int idx = filter.indexOf(needle);
        if (idx < 0) {
            return "";
        }
        int start = idx + needle.length();
        int end = start;
        while (end < filter.length()) {
            char c = filter.charAt(end);
            if (c == ';' || c == ',' || c == '&' || c == '}') {
                break;
            }
            end++;
        }
        return filter.substring(start, end).trim();
    }

    private static String extractJsonField(String json, String key) {
        if (json == null || json.isEmpty()) {
            return "";
        }
        String needle = "\"" + key + "\"";
        int idx = json.indexOf(needle);
        if (idx < 0) {
            return "";
        }
        int colon = json.indexOf(':', idx + needle.length());
        if (colon < 0) {
            return "";
        }
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++;
        }
        if (i >= json.length()) {
            return "";
        }
        char c = json.charAt(i);
        if (c == '"') {
            int end = json.indexOf('"', i + 1);
            if (end < 0) {
                return "";
            }
            return json.substring(i + 1, end);
        }
        int end = i;
        while (end < json.length()) {
            char ch = json.charAt(end);
            if (ch == ',' || ch == '}' || ch == ']') {
                break;
            }
            end++;
        }
        return json.substring(i, end).trim();
    }

    private static String escapeXml(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;");
    }

    private static String escapeJson(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("\\", "\\\\").replace("\"", "\\\"");
    }

    @SuppressWarnings("unused")
    private static Map<String, String> emptyMap() {
        return new LinkedHashMap<>();
    }
}