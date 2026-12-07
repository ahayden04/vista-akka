package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * PSS (PHARMACY DATA MANAGEMENT) RPC service.
 * Translates PSSMIGRC, PSSMIGR and PSSMIGRS XML ingestion entry points.
 */
public final class PSS517S01RpcService implements VistaRpcService {

    private static final String RPC_SYNC = "PPS NDFMS SYNC";
    private static final String RPC_MIGR = "PPS NDFMS MIGR";
    private static final String RPC_MIGR_SYNC = "PPS NDFMS MIGR SYNC";

    private static final String XML_DECL = "<?xml version=\"1.0\" encoding=\"utf-8\" ?>";

    @Override
    public String packagePrefix() {
        return "PSS";
    }

    @Override
    public int packageIen() {
        return 517;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(RPC_SYNC, RPC_MIGR, RPC_MIGR_SYNC);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName() == null ? "" : req.rpcName();
        return switch (rpc) {
            case RPC_SYNC -> handleSync(req, store, "SYNC");
            case RPC_MIGR -> handleMigr(req, store);
            case RPC_MIGR_SYNC -> handleSync(req, store, "MIGR SYNC");
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by PSS517S01");
        };
    }

    /**
     * Shared handler for PSSMIGRC SYNC and PSSMIGRS SYNC.
     * Mirrors SYNC^PSSMIGRC: when the inbound XML message is missing or does
     * not contain a valid START tag, the routine returns a syncResponse XML
     * document with status Failure and a message describing the problem.
     */
    private VistaRpc.RpcResponse handleSync(VistaRpc.RpcRequest req, VistaGlobalStore store, String mode) {
        String xml = req.arg(0);
        if (xml == null || xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), failureResponse(" Error...Missing Required START TAG"));
        }
        String status = extractAttr(xml, "status");
        String pepsId = extractAttr(xml, "pepsIdNumber");
        if (status.isEmpty() && pepsId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), failureResponse(" Error...Missing Required START TAG"));
        }
        List<String> out = new ArrayList<>();
        out.add("MODE^" + mode);
        out.add("STATUS^" + status);
        out.add("PEPSID^" + pepsId);
        out.add("DUZ^" + safe(req.duz()));
        out.add("SITE^" + safe(req.site()));
        out.add("RESULT^1^Message accepted for processing");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    /**
     * Handler for PSSMIGR MIGR. Parses the XML body attributes and returns
     * the migration acknowledgement with the extracted identifiers.
     */
    private VistaRpc.RpcResponse handleMigr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xml = req.arg(0);
        if (xml == null || xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), failureResponse(" Error...Missing Required START TAG"));
        }
        String status = extractAttr(xml, "status");
        String pepsId = extractAttr(xml, "pepsIdNumber");
        if (status.isEmpty() && pepsId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), failureResponse(" Error...Missing Required START TAG"));
        }
        List<String> out = new ArrayList<>();
        out.add("MODE^MIGR");
        out.add("STATUS^" + status);
        out.add("PEPSID^" + pepsId);
        out.add("DUZ^" + safe(req.duz()));
        out.add("SITE^" + safe(req.site()));
        out.add("RESULT^1^Migration message accepted");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    /**
     * Builds the syncResponse XML document returned by SYNC^PSSMIGRC on failure.
     */
    private static String failureResponse(String message) {
        StringBuilder sb = new StringBuilder();
        sb.append(XML_DECL);
        sb.append("<syncResponse  xmlns=\"gov/va/med/pharmacy/peps/external/common/vo/inbound/sync/syncResponse\"");
        sb.append(" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema\">");
        sb.append("<syncResponseType>");
        sb.append("<status>Failure</status>");
        sb.append("<message>").append(message).append("</message>");
        sb.append("</syncResponseType>");
        sb.append("</syncResponse>");
        return sb.toString();
    }

    /**
     * Minimal attribute extractor: finds name="value" or name='value' in the XML.
     * Returns empty string when not found.
     */
    private static String extractAttr(String xml, String name) {
        if (xml == null || name == null || name.isEmpty()) {
            return "";
        }
        int idx = xml.indexOf(name);
        while (idx >= 0) {
            int eq = xml.indexOf('=', idx + name.length());
            if (eq < 0) {
                return "";
            }
            int q = eq + 1;
            while (q < xml.length() && Character.isWhitespace(xml.charAt(q))) {
                q++;
            }
            if (q >= xml.length()) {
                return "";
            }
            char quote = xml.charAt(q);
            if (quote == '"' || quote == '\'') {
                int end = xml.indexOf(quote, q + 1);
                if (end > q) {
                    return xml.substring(q + 1, end);
                }
            }
            idx = xml.indexOf(name, idx + name.length());
        }
        return "";
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}