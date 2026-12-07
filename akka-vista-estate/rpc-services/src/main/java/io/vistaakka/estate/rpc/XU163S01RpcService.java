package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XU163S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "XU";
    }

    @Override
    public int packageIen() {
        return 163;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XU START TLS",
                "MPI VISTA HWS CONFIG",
                "XU EPCS EDIT",
                "XULM GET LOCK TABLE",
                "XULM KILL PROCESS",
                "XUPS PERSONQUERY",
                "XUS ALLKEYS",
                "XUS AV CODE",
                "XUS AV HELP",
                "XUS BSE TOKEN",
                "XUS CCOW VAULT PARAM",
                "XUS CVC",
                "XUS DIVISION GET",
                "XUS DIVISION SET",
                "XUS ESSO VALIDATE",
                "XUS GET CCOW TOKEN",
                "XUS GET TOKEN",
                "XUS GET USER INFO",
                "XUS GET VISITOR",
                "XUS IAM ADD USER",
                "XUS IAM BIND USER",
                "XUS IAM DISPLAY USER",
                "XUS IAM EDIT USER",
                "XUS IAM FIND USER"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XU START TLS" -> startTls(req);
            case "MPI VISTA HWS CONFIG" -> hwsConfig(req, store);
            case "XU EPCS EDIT" -> epcsEdit(req);
            case "XULM GET LOCK TABLE" -> getLockTable(req);
            case "XULM KILL PROCESS" -> killProcess(req);
            case "XUPS PERSONQUERY" -> personQuery(req, store);
            case "XUS ALLKEYS" -> allKeys(req, store);
            case "XUS AV CODE" -> avCode(req);
            case "XUS AV HELP" -> avHelp(req);
            case "XUS BSE TOKEN" -> bseToken(req);
            case "XUS CCOW VAULT PARAM" -> ccowVaultParam(req);
            case "XUS CVC" -> cvc(req);
            case "XUS DIVISION GET" -> divisionGet(req, store);
            case "XUS DIVISION SET" -> divisionSet(req, store);
            case "XUS ESSO VALIDATE" -> essoValidate(req);
            case "XUS GET CCOW TOKEN" -> getCcowToken(req);
            case "XUS GET TOKEN" -> getToken(req);
            case "XUS GET USER INFO" -> userInfo(req, store);
            case "XUS GET VISITOR" -> getVisitor(req);
            case "XUS IAM ADD USER" -> iamAddUser(req);
            case "XUS IAM BIND USER" -> iamBindUser(req);
            case "XUS IAM DISPLAY USER" -> iamDisplayUser(req, store);
            case "XUS IAM EDIT USER" -> iamEditUser(req);
            case "XUS IAM FIND USER" -> iamFindUser(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse startTls(VistaRpc.RpcRequest req) {
        // INITRPC^XUTLS: S ARESULT=$$INIT^XUTLS("USE",$P)
        // $P (principal device) is not a valid '|TCP|PORT' device name in the
        // RPC context, so INIT^XUTLS returns the invalid devicename error.
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^INIT^XUTLS^Error: Invalid devicename parameter, devicename must be of the form: '|TCP|PORT'.");
    }

    private VistaRpc.RpcResponse hwsConfig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String pass = req.arg(1);
        String serv = req.arg(3);
        String port = req.arg(4);
        String ssl = req.arg(5);
        List<String> out = new ArrayList<>();
        String ien = findWebServerIen(store);
        if (ien == null) {
            out.add("-1^NO WEB SERVER ENTRY FOR MPI_PSIM_NEW EXECUTE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (int i = 1; i <= 6; i++) {
            out.add("0");
        }
        if (user != null && !user.isEmpty()) {
            out.set(1, "1^SUCCESS USER");
        }
        if (pass != null && !pass.isEmpty()) {
            out.set(0, "1^SUCCESS PASSWORD");
        }
        if (serv != null && !serv.isEmpty()) {
            out.set(3, "1^SUCCESS SERVER");
        }
        if (port != null && !port.isEmpty()) {
            out.set(4, "1^SUCCESS PORT");
        }
        if (ssl != null && !ssl.isEmpty()) {
            out.set(5, "1^SUCCESS SSL");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String findWebServerIen(VistaGlobalStore store) {
        List<String> iens = store.orderIens("XOB18.12");
        if (iens == null || iens.isEmpty()) {
            return null;
        }
        for (String ien : iens) {
            String name = store.get("XOB18.12", ien, "B");
            if (name == null) {
                name = store.piece("XOB18.12", ien, "0", 1);
            }
            if ("MPI_PSIM_NEW EXECUTE".equals(name)) {
                return ien;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse epcsEdit(VistaRpc.RpcRequest req) {
        // ENTRY^XUEPCSED - record EPCS edit changes; returns 1
        String data = req.arg(0);
        if (data == null) {
            data = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getLockTable(VistaRpc.RpcRequest req) {
        // LOCKS^XULMRPC - compile lock table; returns 1
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse killProcess(VistaRpc.RpcRequest req) {
        // KILLPROC^XULMRPC - kill process by PID; returns 1 on success
        String pid = req.arg(0);
        if (pid == null || pid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse personQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lnam = req.arg(1);
        String secid = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        if ((lnam == null || lnam.isEmpty()) && (secid == null || secid.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = new ArrayList<>();
        if (lnam != null && !lnam.isEmpty()) {
            List<String> found = store.searchByNamePrefix("DPT", lnam, 50);
            if (found != null) {
                matches.addAll(found);
            }
        }
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, String.valueOf(matches.size()));
        for (String ien : matches) {
            String name = store.get("DPT", ien, "0");
            out.add(ien + "^" + (name == null ? "" : name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse allKeys(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            ien = req.duz();
        }
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> keyIens = store.orderIens("DIC19.1");
        int count = 0;
        if (keyIens != null) {
            for (String k : keyIens) {
                String node = store.get("DIC19.1", k, "0");
                if (node == null) {
                    continue;
                }
                String sendJ2ee = VistaGlobalStore.pieceOf(node, "^", 5);
                if (sendJ2ee == null || sendJ2ee.isEmpty()) {
                    continue;
                }
                count++;
                out.add(count + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse avCode(VistaRpc.RpcRequest req) {
        String avcode = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        out.add("0");
        out.add("0");
        out.add("");
        out.add("0");
        out.add("0");
        if (avcode == null || avcode.isEmpty()) {
            out.set(1, "1");
            out.set(3, "Missing Access/Verify code");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Cannot validate credentials without credential store; report failure
        out.set(1, "1");
        out.set(3, "Invalid Access/Verify code");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse avHelp(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("Enter your current ACCESS CODE and VERIFY CODE.");
        out.add("If you have forgotten your codes, contact your IRM Service.");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bseToken(VistaRpc.RpcRequest req) {
        String phrase = req.arg(0);
        if (phrase == null || phrase.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NOT AUTHENTICATED");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NOT AUTHENTICATED");
    }

    private VistaRpc.RpcResponse ccowVaultParam(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cvc(VistaRpc.RpcRequest req) {
        String xu1 = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("99");
        if (xu1 == null || xu1.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, "1");
        out.add("Unable to change verify code");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse divisionGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            ien = req.duz();
        }
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> divs = store.orderIens("DIC200.02");
        int count = 0;
        if (divs != null) {
            for (String d : divs) {
                String node = store.get("DIC200.02", d, "0");
                if (node == null) {
                    continue;
                }
                count++;
                out.add(d + ";" + VistaGlobalStore.pieceOf(node, "^", 1));
            }
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse divisionSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        if (div == null || div.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("DIC200.02", div)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse essoValidate(VistaRpc.RpcRequest req) {
        String doc = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        out.add("1");
        out.add("0");
        out.add("Unable to validate SAML token");
        out.add("0");
        out.add("0");
        if (doc == null || doc.isEmpty()) {
            out.set(3, "Missing SAML token document");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCcowToken(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("NO PROXY USER");
        out.add("ERROR");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getToken(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "NOT AUTHENTICATED");
    }

    private VistaRpc.RpcResponse userInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        out.add(duz == null ? "0" : duz);
        for (int i = 1; i <= 6; i++) {
            out.add("unk");
        }
        if (duz == null || duz.isEmpty() || "0".equals(duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node0 = store.get("DPT", duz, "0");
        String node5 = store.get("DPT", duz, "5");
        if (node0 != null) {
            out.set(1, VistaGlobalStore.pieceOf(node0, "^", 1));
            out.set(2, VistaGlobalStore.pieceOf(node0, "^", 1));
        }
        String div = VistaGlobalStore.pieceOf(node0 == null ? "" : node0, "^", 16);
        out.set(3, (div == null ? "" : div) + "^");
        String title = VistaGlobalStore.pieceOf(node0 == null ? "" : node0, "^", 9);
        out.set(4, title == null ? "" : title);
        String svc = VistaGlobalStore.pieceOf(node5 == null ? "" : node5, "^", 1);
        out.set(5, svc == null ? "" : svc);
        out.set(6, "");
        out.add("");
        out.add("");
        out.add("");
        out.add("NONE");
        out.add("1");
        out.add("");
        out.add("0");
        out.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getVisitor(VistaRpc.RpcRequest req) {
        String token = req.arg(0);
        if (token == null || token.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^BSE NULL TOKEN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^BSE GET USER ID");
    }

    private VistaRpc.RpcResponse iamAddUser(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("0");
        String name = req.arg(0);
        String secid = req.arg(1);
        String authcode = req.arg(7);
        if (authcode == null || authcode.isEmpty()) {
            out.set(0, "-1^1");
            out.add("Unauthorized access");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (name == null || name.isEmpty()) {
            out.set(0, "-1^1");
            out.add("Missing SubjectID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (secid == null || secid.isEmpty()) {
            out.set(0, "-1^1");
            out.add("Missing SecID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, "-1^1");
        out.add("Unauthorized access");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse iamBindUser(VistaRpc.RpcRequest req) {
        String secid = req.arg(0);
        String authcode = req.arg(1);
        if (secid == null || secid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Security ID (SecID)");
        }
        if (authcode == null || authcode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Security Phrase");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unauthorized access");
    }

    private VistaRpc.RpcResponse iamDisplayUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dispduz = req.arg(0);
        String authcode = req.arg(1);
        List<String> out = new ArrayList<>();
        if (authcode == null || authcode.isEmpty()) {
            out.add("-1^Unauthorized access");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (dispduz == null || dispduz.isEmpty()) {
            out.add("-1^Missing DUZ");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("DPT", dispduz)) {
            out.add("-1^User not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node0 = store.get("DPT", dispduz, "0");
        out.add("1");
        out.add("NAME=" + (node0 == null ? "" : VistaGlobalStore.pieceOf(node0, "^", 1)));
        out.add("SSN=<Hidden>");
        out.add("DOB=<Hidden>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse iamEditUser(VistaRpc.RpcRequest req) {
        String authcode = req.arg(1);
        List<String> out = new ArrayList<>();
        if (authcode == null || authcode.isEmpty()) {
            out.add("-1^1");
            out.add("Unauthorized access");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("-1^1");
        out.add("Unauthorized access");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse iamFindUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String authcode = req.arg(5);
        List<String> out = new ArrayList<>();
        if (authcode == null || authcode.isEmpty()) {
            out.add("-1^Unauthorized access");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (name == null || name.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> found = store.searchByNamePrefix("DPT", name, 50);
        if (found == null || found.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(String.valueOf(found.size()));
        for (String ien : found) {
            String node0 = store.get("DPT", ien, "0");
            String nm = node0 == null ? "" : VistaGlobalStore.pieceOf(node0, "^", 1);
            out.add(ien + "^" + nm + "^^^^^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}