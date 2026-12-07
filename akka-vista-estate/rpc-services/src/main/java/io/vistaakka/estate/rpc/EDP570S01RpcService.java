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
 * EDP (EMERGENCY DEPARTMENT) RPC front controllers.
 *
 * <p>Translates the EDIS "front controller" entrypoints (EDPCBRD, EDPCTRL, EDPGLOB)
 * which accept a parameter array, normalize it into a REQ() request map, and
 * dispatch to the appropriate command handler. The original MUMPS routines
 * delegate the actual command execution to downstream handlers; here we
 * faithfully reproduce the request-normalization and validation logic and
 * return a structured acknowledgement describing the normalized request.</p>
 */
public final class EDP570S01RpcService implements VistaRpcService {

    private static final String PKG_PREFIX = "EDP";
    private static final int PKG_IEN = 570;

    private static final String RPC_CBRD = "EDPCBRD RPC";
    private static final String RPC_CTRL = "EDPCTRL RPC";
    private static final String RPC_GLOB = "EDPGLOB RPC";

    @Override
    public String packagePrefix() {
        return PKG_PREFIX;
    }

    @Override
    public int packageIen() {
        return PKG_IEN;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(RPC_CBRD, RPC_CTRL, RPC_GLOB);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case RPC_CBRD -> handleCbrd(req, store);
            case RPC_CTRL -> handleCtrl(req, store);
            case RPC_GLOB -> handleGlob(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by EDP570S01");
        };
    }

    // ------------------------------------------------------------------
    // RPC 1: EDPCBRD RPC  (RPC^EDPCBRD)
    //   SESS   -> user^station
    //   PARAMS -> request parameter array
    //
    // The MUMPS front controller normalizes the request and then dispatches
    // to a command handler. When no command is present in the request, the
    // dispatcher emits:
    //   <error msg='Command missing or not recognized:  ' />
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse handleCbrd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sess = req.arg(0);
        String params = req.arg(1);

        String edpUser = VistaGlobalStore.pieceOf(sess, "^", 1);
        String edpSta = VistaGlobalStore.pieceOf(sess, "^", 2);

        Map<String, String> request = normalizeParams(params);

        String command = extractCommand(request);
        if (command == null || command.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("<error msg='Command missing or not recognized:  ' />");
            return VistaRpc.RpcResponse.array(RPC_CBRD, out);
        }

        List<String> out = new ArrayList<>();
        out.add("RPC=" + RPC_CBRD);
        out.add("USER=" + safe(edpUser));
        out.add("STATION=" + safe(edpSta));
        out.add("PARAMCOUNT=" + request.size());
        for (Map.Entry<String, String> e : request.entrySet()) {
            out.add("REQ(" + e.getKey() + ")=" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(RPC_CBRD, out);
    }

    // ------------------------------------------------------------------
    // RPC 2: EDPCTRL RPC  (RPC^EDPCTRL)
    //   PARAMS -> request parameter array
    //   user/site derived from DUZ / DUZ(2) (session context)
    //
    // Same dispatch semantics as EDPCBRD: absent a recognized command the
    // controller returns the "Command missing or not recognized" error.
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse handleCtrl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);

        String edpUser = safe(req.duz());
        String edpSite = safe(req.site());

        Map<String, String> request = normalizeParams(params);

        String command = extractCommand(request);
        if (command == null || command.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("<error msg='Command missing or not recognized:  ' />");
            return VistaRpc.RpcResponse.array(RPC_CTRL, out);
        }

        List<String> out = new ArrayList<>();
        out.add("RPC=" + RPC_CTRL);
        out.add("USER=" + edpUser);
        out.add("SITE=" + edpSite);
        out.add("PARAMCOUNT=" + request.size());
        for (Map.Entry<String, String> e : request.entrySet()) {
            out.add("REQ(" + e.getKey() + ")=" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(RPC_CTRL, out);
    }

    // ------------------------------------------------------------------
    // RPC 3: EDPGLOB RPC  (RPC^EDPGLOB)
    //   PARAMS  -> request parameter array (may contain nested subscripts)
    //   PARAMS2 -> secondary parameter array (passed through unchanged)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse handleGlob(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        String params2 = req.arg(1);

        String edpUser = safe(req.duz());
        String edpSite = safe(req.site());

        Map<String, String> request = normalizeParams(params);

        String command = extractCommand(request);
        if (command == null || command.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("<error msg='Command missing or not recognized:  ' />");
            return VistaRpc.RpcResponse.array(RPC_GLOB, out);
        }

        List<String> out = new ArrayList<>();
        out.add("RPC=" + RPC_GLOB);
        out.add("USER=" + edpUser);
        out.add("SITE=" + edpSite);
        out.add("PARAMCOUNT=" + request.size());
        for (Map.Entry<String, String> e : request.entrySet()) {
            out.add("REQ(" + e.getKey() + ")=" + e.getValue());
        }
        if (params2 != null && !params2.isEmpty()) {
            out.add("PARAMS2=" + params2);
        }
        return VistaRpc.RpcResponse.array(RPC_GLOB, out);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * Extract the command token from a normalized request map.
     *
     * <p>The EDIS front controllers look for the command in the request
     * (typically the "command" or "cmd" subscript). If neither is present
     * the dispatcher reports "Command missing or not recognized".</p>
     */
    private static String extractCommand(Map<String, String> request) {
        if (request == null || request.isEmpty()) {
            return null;
        }
        String cmd = request.get("command");
        if (cmd == null) {
            cmd = request.get("cmd");
        }
        if (cmd == null) {
            cmd = request.get("COMMAND");
        }
        return cmd;
    }

    /**
     * Normalize a MUMPS-style parameter array into a request map.
     *
     * <p>The MUMPS code iterates {@code $O(PARAMS(X))} and stores each value
     * as {@code REQ(X,1)=PARAMS(X)}. When the incoming parameter is a string
     * of the form {@code key=value} pairs separated by {@code ^} or newlines,
     * we split them into the request map. Empty input yields an empty map.</p>
     */
    private Map<String, String> normalizeParams(String params) {
        Map<String, String> request = new LinkedHashMap<>();
        if (params == null || params.isEmpty()) {
            return request;
        }
        // Split on caret or newline; each token is "key=value" or bare "key".
        String[] tokens = params.split("[\\^\\n]");
        for (String token : tokens) {
            if (token == null || token.isEmpty()) {
                continue;
            }
            int eq = token.indexOf('=');
            if (eq > 0) {
                String key = token.substring(0, eq);
                String val = token.substring(eq + 1);
                request.put(key, val);
            } else {
                request.put(token, "");
            }
        }
        return request;
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}