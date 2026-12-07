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

public final class GMPL402S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "GMPL";
    }

    @Override
    public int packageIen() {
        return 402;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "GMPLSPECAUTH SAFORPROBLEMS",
                "GMPLSPECAUTH SPECAUTHDEF");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "GMPLSPECAUTH SAFORPROBLEMS" -> safOrProblems(req, store);
            case "GMPLSPECAUTH SPECAUTHDEF" -> specAuthDef(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse safOrProblems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String jsonIn = req.arg(0);
        Map<String, String> input = parseFlatJson(jsonIn);
        Map<String, String> output = new LinkedHashMap<>();

        String dfnStr = input.getOrDefault("patientId", "");
        long dfn = parseLong(dfnStr);
        if (dfn == 0L) {
            output.put("error", "Patient Id not found.");
            output.put("success", "false");
            return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
        }

        if (!showSa(store)) {
            output.put("error", "Problem Code switch off");
            output.put("success", "false");
            return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
        }

        output.put("patientId", Long.toString(dfn));

        Map<String, String> allowed = getPatSa(store, dfn);
        boolean found = false;
        for (Map.Entry<String, String> e : allowed.entrySet()) {
            if (parseLong(e.getValue()) > 0L) {
                found = true;
                break;
            }
        }
        if (!found) {
            output.put("success", "true");
            return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
        }

        List<String> problemIds = collectProblemIds(input);
        int pidx = 0;
        for (String pid : problemIds) {
            long pidNum = parseLong(pid);
            if (pidNum <= 0L) {
                continue;
            }
            String ien = Long.toString(pidNum);
            if (!store.exists("AUPNPROB", ien)) {
                continue;
            }
            String owner = store.piece("AUPNPROB", ien, "0", 2);
            if (parseLong(owner) != dfn) {
                continue;
            }
            pidx++;
            output.put("problems." + pidx + ".problemId", ien);
            output.put("problems." + pidx + ".specialAuthorities", joinAllowed(allowed));
        }

        if (!output.containsKey("success")) {
            output.put("success", "true");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
    }

    private VistaRpc.RpcResponse specAuthDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String jsonIn = req.arg(0);
        Map<String, String> output = new LinkedHashMap<>();

        if (jsonIn == null) {
            output.put("success", "false");
            output.put("error", "Missing 1 or more parameter elements");
            return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
        }

        Map<String, String> param = parseFlatJson(jsonIn);
        String dfnStr = param.getOrDefault("patientId", "");
        long dfn = parseLong(dfnStr);

        if (!showSa(store)) {
            output.put("error", "Problem Code switch off");
            output.put("success", "false");
            return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
        }

        boolean loadStruct = "true".equalsIgnoreCase(param.getOrDefault("loadStructure", "false"));

        Map<String, String> sa = getPatSa(store, dfn);
        int idx = 0;
        for (Map.Entry<String, String> e : sa.entrySet()) {
            idx++;
            output.put("specialAuthorities." + idx + ".code", e.getKey());
            output.put("specialAuthorities." + idx + ".visible",
                    parseLong(e.getValue()) > 0L ? "true" : "false");
        }

        if (loadStruct) {
            output.put("structure.loaded", "true");
        }

        output.put("facility", "500");
        output.put("patientId", dfnStr == null ? "" : dfnStr);
        output.put("success", "true");
        return VistaRpc.RpcResponse.single(req.rpcName(), encodeJson(output));
    }

    private boolean showSa(VistaGlobalStore store) {
        String val = store.get("GMPL", "1", "SHOWSA");
        if (val == null || val.isBlank()) {
            return true;
        }
        return parseLong(val) != 0L;
    }

    private Map<String, String> getPatSa(VistaGlobalStore store, long dfn) {
        Map<String, String> result = new LinkedHashMap<>();
        if (dfn <= 0L) {
            return result;
        }
        String ien = Long.toString(dfn);
        if (!store.exists("GMPLSA", ien)) {
            return result;
        }
        List<String> codes = store.orderIens("GMPLSA");
        for (String code : codes) {
            if (code == null || code.isBlank()) {
                continue;
            }
            String val = store.get("GMPLSA", ien, code);
            if (val != null) {
                result.put(code, val);
            }
        }
        return result;
    }

    private List<String> collectProblemIds(Map<String, String> input) {
        List<String> ids = new ArrayList<>();
        for (Map.Entry<String, String> e : input.entrySet()) {
            String key = e.getKey();
            if (key.startsWith("problems.") && key.endsWith(".problemId")) {
                ids.add(e.getValue());
            }
        }
        return ids;
    }

    private String joinAllowed(Map<String, String> allowed) {
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> e : allowed.entrySet()) {
            if (parseLong(e.getValue()) > 0L) {
                if (sb.length() > 0) {
                    sb.append('^');
                }
                sb.append(e.getKey());
            }
        }
        return sb.toString();
    }

    private static long parseLong(String s) {
        if (s == null || s.isBlank()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException ex) {
            return 0L;
        }
    }

    private static Map<String, String> parseFlatJson(String json) {
        Map<String, String> map = new LinkedHashMap<>();
        if (json == null || json.isBlank()) {
            return map;
        }
        String s = json.trim();
        if (s.startsWith("{")) {
            s = s.substring(1);
        }
        if (s.endsWith("}")) {
            s = s.substring(0, s.length() - 1);
        }
        int i = 0;
        int n = s.length();
        while (i < n) {
            int keyStart = s.indexOf('"', i);
            if (keyStart < 0) {
                break;
            }
            int keyEnd = s.indexOf('"', keyStart + 1);
            if (keyEnd < 0) {
                break;
            }
            String key = s.substring(keyStart + 1, keyEnd);
            int colon = s.indexOf(':', keyEnd + 1);
            if (colon < 0) {
                break;
            }
            int valStart = colon + 1;
            while (valStart < n && Character.isWhitespace(s.charAt(valStart))) {
                valStart++;
            }
            String value;
            if (valStart < n && s.charAt(valStart) == '"') {
                int valEnd = s.indexOf('"', valStart + 1);
                if (valEnd < 0) {
                    break;
                }
                value = s.substring(valStart + 1, valEnd);
                i = valEnd + 1;
            } else {
                int valEnd = valStart;
                while (valEnd < n && s.charAt(valEnd) != ',' && s.charAt(valEnd) != '}') {
                    valEnd++;
                }
                value = s.substring(valStart, valEnd).trim();
                i = valEnd;
            }
            map.put(key, value);
            int comma = s.indexOf(',', i);
            if (comma < 0) {
                break;
            }
            i = comma + 1;
        }
        return map;
    }

    private static String encodeJson(Map<String, String> map) {
        StringBuilder sb = new StringBuilder();
        sb.append('{');
        boolean first = true;
        for (Map.Entry<String, String> e : map.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append('"').append(escape(e.getKey())).append("\":");
            String v = e.getValue();
            if ("true".equals(v) || "false".equals(v)) {
                sb.append(v);
            } else if (isNumeric(v)) {
                sb.append(v);
            } else {
                sb.append('"').append(escape(v)).append('"');
            }
        }
        sb.append('}');
        return sb.toString();
    }

    private static boolean isNumeric(String v) {
        if (v == null || v.isBlank()) {
            return false;
        }
        try {
            Long.parseLong(v.trim());
            return true;
        } catch (NumberFormatException ex) {
            return false;
        }
    }

    private static String escape(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }
}