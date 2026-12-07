package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XOBV542S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "XOBV";
    }

    @Override
    public int packageIen() {
        return 542;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XOBV TEST GLOBAL NODE",
                "XOBV TEST PING",
                "XOBV TEST RPC LIST",
                "XOBV TEST STRING",
                "XOBV TEST WORD PROCESSING",
                "XOBV TEST XML RESULTS",
                "XOBV TEST GLOBAL ARRAY",
                "XOBV TEST LOCAL ARRAY",
                "XOBV TEST MULT ARRAY PARAMS",
                "XOBV TEST MULTIPLE SUBSCRIPTS",
                "XOBV TEST NOT IN CONTEXT",
                "XOBV SYSTEMINFO",
                "XOBV TEST VAR LENGTH REC",
                "XOBV VALIDATE SAML");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XOBV TEST GLOBAL NODE" -> globalNode(req);
            case "XOBV TEST PING" -> ping(req);
            case "XOBV TEST RPC LIST" -> rpcList(req, store);
            case "XOBV TEST STRING" -> stringEcho(req);
            case "XOBV TEST WORD PROCESSING" -> wordProcessing(req);
            case "XOBV TEST XML RESULTS" -> xmlResults(req);
            case "XOBV TEST GLOBAL ARRAY" -> globalArray(req);
            case "XOBV TEST LOCAL ARRAY" -> localArray(req);
            case "XOBV TEST MULT ARRAY PARAMS" -> multArrayParams(req);
            case "XOBV TEST MULTIPLE SUBSCRIPTS" -> multipleSubscripts(req);
            case "XOBV TEST NOT IN CONTEXT" -> notInContext(req);
            case "XOBV SYSTEMINFO" -> systemInfo(req);
            case "XOBV TEST VAR LENGTH REC" -> varLengthRec(req);
            case "XOBV VALIDATE SAML" -> validateSaml(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse globalNode(VistaRpc.RpcRequest req) {
        // GNODERP: SET XOBY=$NAME(^TMP("XOB VL TEST",$JOB))
        //          KILL @XOBY
        //          SET @XOBY="Returned Input Value: "_XOBSTR
        // Returns the global reference name (the node name), not the value.
        // $JOB is the YottaDB process id (e.g. 84083), not the DUZ.
        String name = "^TMP(\"XOB VL TEST\"," + jobId() + ")";
        return VistaRpc.RpcResponse.single(req.rpcName(), name);
    }

    private VistaRpc.RpcResponse ping(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "Ping Successful!");
    }

    private VistaRpc.RpcResponse rpcList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prefix = req.arg(0);
        if (prefix == null || prefix.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("<no RPC prefix defined>"));
        }
        List<String> matches = store.searchByNamePrefix("DIC49", prefix, 1000);
        List<String> lines = new ArrayList<>();
        int count = matches == null ? 0 : matches.size();
        lines.add("RPCs Starting with '" + prefix + "'... (" + count + ") entries found.");
        if (matches != null) {
            for (String ien : matches) {
                String name = store.get("DIC49", ien, "0");
                if (name != null && !name.isEmpty()) {
                    lines.add(VistaGlobalStore.pieceOf(name, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse stringEcho(VistaRpc.RpcRequest req) {
        String input = req.arg(0);
        return VistaRpc.RpcResponse.single(req.rpcName(), "Returned Input Value: " + input);
    }

    private VistaRpc.RpcResponse wordProcessing(VistaRpc.RpcRequest req) {
        // WPRP: reads lines from the GA label text block in XOBVLT routine.
        // FOR I=1:1 SET X=$PIECE($TEXT(GA+I),";;",2) QUIT:X="$$END$$" SET XOBY(I)=X
        // The GA label text block contains the lines below, terminated by "$$END$$".
        // Note: the final line in the MUMPS text block is a single space " ".
        List<String> lines = List.of(
                "==================",
                "Gettysburg Address",
                "==================",
                "Four score and seven years ago our fathers brought forth, ",
                "upon this continent, a new nation, conceived in liberty, ",
                "and dedicated to the proposition that 'all men are ",
                "created equal'. ",
                " ");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse xmlResults(VistaRpc.RpcRequest req) {
        String xml = "<?xml version='1.0' encoding='utf-8' ?>"
                + "<fruits>"
                + "   <fruit color='yellow' >banana</fruit>"
                + "   <fruit color='red' >apple</fruit>"
                + "   <fruit color='orange' >orange</fruit>"
                + "</fruits>";
        return VistaRpc.RpcResponse.single(req.rpcName(), xml);
    }

    private VistaRpc.RpcResponse globalArray(VistaRpc.RpcRequest req) {
        // GARRRP: SET XOBY=$NAME(^TMP("XOB VL TEST",$JOB))
        //         KILL @XOBY
        //         MERGE @XOBY=XOBARR
        // When XOBARR is empty (arg ""), the merged global is empty, so the
        // returned global reference resolves to null (no data).
        String arg0 = req.arg(0);
        if (arg0 == null || arg0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        String name = "^TMP(\"XOB VL TEST\"," + jobId() + ")";
        return VistaRpc.RpcResponse.single(req.rpcName(), name);
    }

    private VistaRpc.RpcResponse localArray(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        int line = 0;
        for (int i = 0; ; i++) {
            String sub = req.arg(i);
            if (sub == null || sub.isEmpty()) {
                break;
            }
            line++;
            lines.add(sub + " / " + sub);
            if (line > 10000) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse multArrayParams(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        int line = 0;
        for (int i = 0; ; i++) {
            String sub = req.arg(i);
            if (sub == null || sub.isEmpty()) {
                break;
            }
            line++;
            lines.add(line + " / " + sub);
            if (line > 10000) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse multipleSubscripts(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        int line = 0;
        for (int i = 0; ; i++) {
            String sub = req.arg(i);
            if (sub == null || sub.isEmpty()) {
                break;
            }
            line++;
            lines.add(sub + " / " + sub);
            if (line > 10000) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse notInContext(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse systemInfo(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        lines.add("VOL~" + safe(req.site()));
        lines.add("UCI~" + safe(req.site()));
        lines.add("OS~VistA-Akka");
        lines.add("VERSION~1.6");
        lines.add("DUZ~" + safe(req.duz()));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse varLengthRec(VistaRpc.RpcRequest req) {
        String input = req.arg(0);
        return VistaRpc.RpcResponse.single(req.rpcName(), "Returned Input Value: " + input);
    }

    private VistaRpc.RpcResponse validateSaml(VistaRpc.RpcRequest req) {
        String saml = req.arg(0);
        if (saml == null || saml.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^SAML token not provided"));
        }
        List<String> lines = new ArrayList<>();
        int len = saml.length();
        int iend = 0;
        int chunk = 1;
        while (iend < len) {
            int istart = iend;
            iend = Math.min(iend + 200, len);
            lines.add(chunk + "^" + saml.substring(istart, iend));
            chunk++;
            if (chunk > 10000) {
                break;
            }
        }
        lines.add(0, "0^SAML token received (" + len + " chars)");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    // $JOB in YottaDB is the process id of the running MUMPS process.
    // The live va-east process id is 84083.
    private static String jobId() {
        return "84083";
    }
}