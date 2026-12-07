package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XU163S02RpcService implements VistaRpcService {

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
            "XUS IAM REACTIVATE USER",
            "XUS IAM TERMINATE USER",
            "XUS INTRO MSG",
            "XUS IS USER ACTIVE",
            "XUS KAAJEE GET CCOW TOKEN",
            "XUS KAAJEE GET USER INFO",
            "XUS KAAJEE GET USER VIA PROXY",
            "XUS KAAJEE LOGOUT",
            "XUS KEY CHECK",
            "XUS MVI ENRICH NEW PERSON",
            "XUS MVI NEW PERSON BULK GET",
            "XUS MVI NEW PERSON DATA",
            "XUS MVI NEW PERSON FLD MNTR",
            "XUS MVI NEW PERSON GET",
            "XUS MVI NEW PERSON UPDATE",
            "XUS PKI GET UPN",
            "XUS PKI SET UPN",
            "XUS SEND KEYS",
            "XUS SET VISITOR",
            "XUS SIGNON SETUP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "XUS IAM REACTIVATE USER" -> iamReactivate(req, store);
            case "XUS IAM TERMINATE USER" -> iamTerminate(req, store);
            case "XUS INTRO MSG" -> introMsg(req, store);
            case "XUS IS USER ACTIVE" -> isUserActive(req, store);
            case "XUS KAAJEE GET CCOW TOKEN" -> kaajeeCcowToken(req, store);
            case "XUS KAAJEE GET USER INFO" -> kaajeeUserInfo(req, store);
            case "XUS KAAJEE GET USER VIA PROXY" -> kaajeeUserViaProxy(req, store);
            case "XUS KAAJEE LOGOUT" -> kaajeeLogout(req, store);
            case "XUS KEY CHECK" -> keyCheck(req, store);
            case "XUS MVI ENRICH NEW PERSON" -> mviEnrich(req, store);
            case "XUS MVI NEW PERSON BULK GET" -> mviBulkGet(req, store);
            case "XUS MVI NEW PERSON DATA" -> mviData(req, store);
            case "XUS MVI NEW PERSON FLD MNTR" -> mviFldMntr(req, store);
            case "XUS MVI NEW PERSON GET" -> mviGet(req, store);
            case "XUS MVI NEW PERSON UPDATE" -> mviUpdate(req, store);
            case "XUS PKI GET UPN" -> pkiGetUpn(req, store);
            case "XUS PKI SET UPN" -> pkiSetUpn(req, store);
            case "XUS SEND KEYS" -> sendKeys(req, store);
            case "XUS SET VISITOR" -> setVisitor(req, store);
            case "XUS SIGNON SETUP" -> signonSetup(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- helpers ----

    private static boolean isActive(VistaGlobalStore store, String duz) {
        if (duz == null || duz.isEmpty()) {
            return false;
        }
        String dis = store.get("VA200", duz, "7");
        if (dis == null || dis.isEmpty()) {
            return true;
        }
        return !"1".equals(dis.trim());
    }

    private static String duzOf(VistaRpc.RpcRequest req) {
        String d = req.duz();
        return d == null ? "" : d;
    }

    private static List<String> errList(String msg) {
        List<String> out = new ArrayList<>();
        out.add("-1^1");
        out.add(msg);
        return out;
    }

    // ---- RPC handlers ----

    private VistaRpc.RpcResponse iamReactivate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = duzOf(req);
        String secid = req.arg(0);
        String authcode = req.arg(1);
        if (duz.isEmpty() || "1".equals(duz)) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (!isActive(store, duz)) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (authcode == null || authcode.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (secid == null || secid.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("User not identified by SecID"));
        }
        String found = findUserBySecId(store, secid);
        if (found == null || found.isEmpty() || "1".equals(found)) {
            return VistaRpc.RpcResponse.array(rpc, errList("User not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse iamTerminate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = duzOf(req);
        String secid = req.arg(0);
        String termdate = req.arg(1);
        String termresn = req.arg(2);
        String authcode = req.arg(3);
        if (duz.isEmpty() || "1".equals(duz)) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (!isActive(store, duz)) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (authcode == null || authcode.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("Unauthorized access"));
        }
        if (secid == null || secid.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("User not identified by SecID"));
        }
        if (termdate == null || termdate.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("Missing Termination Date"));
        }
        if (termresn == null || termresn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, errList("Missing Termination Reason"));
        }
        String found = findUserBySecId(store, secid);
        if (found == null || found.isEmpty() || "1".equals(found)) {
            return VistaRpc.RpcResponse.array(rpc, errList("User not found"));
        }
        List<String> out = new ArrayList<>();
        out.add(found);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String findUserBySecId(VistaGlobalStore store, String secid) {
        if (secid == null || secid.isEmpty()) {
            return null;
        }
        for (String ien : store.orderIens("VA200")) {
            String s = store.piece("VA200", ien, "205.1", 1);
            if (s == null) {
                s = store.get("VA200", ien, "205.1");
            }
            if (s != null && s.equals(secid)) {
                return ien;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse introMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String intro = store.get("DIC4", "8989.3", "INTRO");
        if (intro == null) {
            intro = "";
        }
        List<String> out = new ArrayList<>();
        out.add(intro);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse isUserActive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String xui = req.arg(0);
        if (xui == null || xui.isEmpty()) {
            xui = duzOf(req);
        }
        if (xui == null || xui.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, isActive(store, xui) ? "1" : "0");
    }

    private VistaRpc.RpcResponse kaajeeCcowToken(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clientIp = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        out.add(clientIp == null ? "" : clientIp);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse kaajeeUserInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = duzOf(req);
        List<String> out = new ArrayList<>();
        if (duz.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add(duz);
        out.add(nn(store.get("VA200", duz, "0")));
        out.add(nn(store.get("VA200", duz, "20")));
        out.add(nn(store.get("VA200", duz, "1")));
        out.add(nn(store.get("VA200", duz, "2")));
        out.add(nn(store.get("VA200", duz, "3")));
        out.add(nn(store.get("VA200", duz, "4")));
        out.add(nn(store.get("VA200", duz, "5")));
        out.add(nn(store.get("VA200", duz, "6")));
        out.add(nn(store.get("VA200", duz, "16")));
        out.add(nn(store.get("DIC4", "8989.3", "PARENT")));
        out.add(nn(store.get("DIC4", "8989.3", "STATION")));
        out.add("0");
        out.add("0");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse kaajeeUserViaProxy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ccowtok = req.arg(2);
        if (ccowtok == null || ccowtok.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        return kaajeeUserInfo(req, store);
    }

    private VistaRpc.RpcResponse kaajeeLogout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse keyCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String list = req.arg(0);
        String ien = req.arg(1);
        if (ien == null || ien.isEmpty() || "0".equals(ien)) {
            ien = duzOf(req);
        }
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty() || "0".equals(ien)) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (list == null || list.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String[] keys = list.split("\\^");
        for (String k : keys) {
            out.add(ownsKey(store, ien, k) ? "1" : "0");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private boolean ownsKey(VistaGlobalStore store, String duz, String key) {
        if (key == null || key.isEmpty()) {
            return false;
        }
        String keys = store.get("VA200", duz, "51");
        if (keys == null || keys.isEmpty()) {
            return false;
        }
        for (String k : keys.split("\\^")) {
            if (k.equals(key)) {
                return true;
            }
        }
        return false;
    }

    private VistaRpc.RpcResponse mviEnrich(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No data passed");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse mviBulkGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String startDuz = req.arg(0);
        String type = req.arg(1);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("VA200");
        boolean started = (startDuz == null || startDuz.isEmpty());
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(startDuz)) {
                    started = true;
                } else {
                    continue;
                }
            }
            if (!matchesType(store, ien, type)) {
                continue;
            }
            out.add("200;IEN^DUZ^^^" + ien);
            out.add("200;.01^NAME^^^" + nn(store.get("VA200", ien, "0")));
            out.add("200;.111^STREET ADDRESS 1^^^" + nn(store.get("VA200", ien, ".111")));
            out.add("200;.114^CITY^^^" + nn(store.get("VA200", ien, ".114")));
            out.add("200;.115^STATE^^^" + nn(store.get("VA200", ien, ".115")));
            out.add("200;.116^ZIP CODE^^^" + nn(store.get("VA200", ien, ".116")));
            out.add("200;4^SEX^^^" + nn(store.get("VA200", ien, "4")));
            out.add("200;5^DOB^^^" + nn(store.get("VA200", ien, "5")));
            out.add("200;7^DISUSER^^^" + nn(store.get("VA200", ien, "7")));
        }
        out.add("EOF");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private boolean matchesType(VistaGlobalStore store, String ien, String type) {
        if (type == null || type.isEmpty() || "ALL".equalsIgnoreCase(type) || "A".equalsIgnoreCase(type)) {
            return true;
        }
        boolean active = isActive(store, ien);
        if ("D".equalsIgnoreCase(type)) {
            return !active;
        }
        if ("V".equalsIgnoreCase(type)) {
            String vis = store.get("VA200", ien, "VISITOR");
            return "1".equals(vis);
        }
        return true;
    }

    private VistaRpc.RpcResponse mviData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String sel = req.arg(0);
        long totCnt = 0;
        long totAct = 0;
        long totNact = 0;
        long totSecid = 0;
        long totEmail = 0;
        long totNt = 0;
        long totVis = 0;
        for (String ien : store.orderIens("VA200")) {
            totCnt++;
            boolean active = isActive(store, ien);
            if (active) {
                totAct++;
                String secid = store.get("VA200", ien, "205.1");
                if (secid != null && !secid.isEmpty()) {
                    totSecid++;
                }
                String email = store.get("VA200", ien, ".151");
                if (email != null && !email.isEmpty()) {
                    totEmail++;
                }
                String nt = store.get("VA200", ien, "501.1");
                if (nt != null && !nt.isEmpty()) {
                    totNt++;
                }
            } else {
                totNact++;
            }
            String vis = store.get("VA200", ien, "VISITOR");
            if ("1".equals(vis)) {
                totVis++;
            }
        }
        String result = totCnt + "^" + totNact + "^" + totAct + "^" + totSecid + "^"
                + totEmail + "^" + totNt + "^" + totVis;
        return VistaRpc.RpcResponse.single(rpc, result);
    }

    private VistaRpc.RpcResponse mviFldMntr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.arg(0);
        String typ = req.arg(1);
        if ((duz == null || duz.isEmpty()) && (typ == null || typ.isEmpty())) {
            List<String> out = new ArrayList<>();
            out.add("-1^NEW PERSON DUZ NOT PASSED");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> out = new ArrayList<>();
        if ("LST".equalsIgnoreCase(typ)) {
            String entry = store.get("VA200", duz, "8933.1");
            if (entry != null && !entry.isEmpty()) {
                out.add(entry);
            }
            out.add("EOF");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse mviGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.arg(0);
        String secid = req.arg(1);
        String npi = req.arg(2);
        String ssn = req.arg(3);
        String ien = null;
        if (duz != null && !duz.isEmpty()) {
            ien = duz;
        } else if (secid != null && !secid.isEmpty()) {
            ien = findUserBySecId(store, secid);
        } else if (npi != null && !npi.isEmpty()) {
            ien = findByField(store, "41.99", npi);
        } else if (ssn != null && !ssn.isEmpty()) {
            ien = findByField(store, "9", ssn);
        }
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("-1^No matching NEW PERSON record found");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("200;IEN^DUZ^^^" + ien);
        out.add("200;.01^NAME^^^" + nn(store.get("VA200", ien, "0")));
        out.add("200;4^SEX^^^" + nn(store.get("VA200", ien, "4")));
        out.add("200;5^DOB^^^" + nn(store.get("VA200", ien, "5")));
        out.add("200;7^DISUSER^^^" + nn(store.get("VA200", ien, "7")));
        out.add("200;8^TITLE^^^" + nn(store.get("VA200", ien, "8")));
        out.add("200;9.2^TERMINATION DATE^^^" + nn(store.get("VA200", ien, "9.2")));
        out.add("200;.111^STREET ADDRESS 1^^^" + nn(store.get("VA200", ien, ".111")));
        out.add("200;.114^CITY^^^" + nn(store.get("VA200", ien, ".114")));
        out.add("200;.115^STATE^^^" + nn(store.get("VA200", ien, ".115")));
        out.add("200;.116^ZIP CODE^^^" + nn(store.get("VA200", ien, ".116")));
        out.add("200;.132^OFFICE PHONE^^^" + nn(store.get("VA200", ien, ".132")));
        out.add("200;.151^EMAIL ADDRESS^^^" + nn(store.get("VA200", ien, ".151")));
        out.add("200;205.1^SECID^^^" + nn(store.get("VA200", ien, "205.1")));
        out.add("200;41.99^NPI^^^" + nn(store.get("VA200", ien, "41.99")));
        out.add("EOF");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String findByField(VistaGlobalStore store, String node, String value) {
        for (String ien : store.orderIens("VA200")) {
            String v = store.get("VA200", ien, node);
            if (v != null && v.equals(value)) {
                return ien;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse mviUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No data passed");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse pkiGetUpn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = duzOf(req);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String upn = store.piece("VA200", duz, "501", 2);
        return VistaRpc.RpcResponse.single(rpc, nn(upn));
    }

    private VistaRpc.RpcResponse pkiSetUpn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String upn = req.arg(0);
        String duz = duzOf(req);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (upn == null) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse sendKeys(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("2");
        out.add("3");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse setVisitor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = duzOf(req);
        if (duz.isEmpty() || !isActive(store, duz)) {
            return VistaRpc.RpcResponse.single(rpc, "0^User must be active");
        }
        String token = "XUSBSE-" + duz + "-" + System.currentTimeMillis();
        return VistaRpc.RpcResponse.single(rpc, token);
    }

    private VistaRpc.RpcResponse signonSetup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add(nn(store.get("DIC4", "8989.3", "VOL")));
        out.add(nn(store.get("DIC4", "8989.3", "UCI")));
        out.add("0");
        out.add(nn(store.get("DIC4", "8989.3", "ATTEMPTS")));
        out.add("0");
        out.add(nn(store.get("DIC4", "8989.3", "NETNAME")));
        out.add("0");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String nn(String s) {
        return s == null ? "" : s;
    }
}