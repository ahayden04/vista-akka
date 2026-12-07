package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class XOBE561S01RpcService implements VistaRpcService {

    private static final String NEW_PERSON = "DPT";
    private static final int FILE_200 = 200;

    @Override
    public String packagePrefix() {
        return "XOBE";
    }

    @Override
    public int packageIen() {
        return 561;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XOBE ESIG GET DATA",
                "XOBE ESIG IS DEFINED",
                "XOBE ESIG GET CODE",
                "XOBE ESIG SET CODE",
                "XOBE ESIG SET DATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "XOBE ESIG GET DATA" -> getData(req, store);
            case "XOBE ESIG IS DEFINED" -> isDefined(req, store);
            case "XOBE ESIG GET CODE" -> getCode(req, store);
            case "XOBE ESIG SET CODE" -> setCode(req, store);
            case "XOBE ESIG SET DATA" -> setData(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private static String resolveDuz(VistaRpc.RpcRequest req) {
        String duz = req.duz();
        if (duz == null || duz.trim().isEmpty()) {
            return null;
        }
        return duz.trim();
    }

    private boolean validUser(String ien, VistaGlobalStore store) {
        if (ien == null || ien.isEmpty()) {
            return false;
        }
        return store.exists(NEW_PERSON, ien);
    }

    private VistaRpc.RpcResponse getData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = resolveDuz(req);
        if (!validUser(ien, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> lines = new ArrayList<>();
        lines.add(value(k.diqGet1(FILE_200, ien, "1", "I")));
        lines.add(value(k.diqGet1(FILE_200, ien, "20.2", "I")));
        lines.add(value(k.diqGet1(FILE_200, ien, "20.3", "I")));
        lines.add(value(k.diqGet1(FILE_200, ien, ".132", "I")));
        lines.add(value(k.diqGet1(FILE_200, ien, ".137", "I")));
        lines.add(value(k.diqGet1(FILE_200, ien, ".138", "I")));
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse isDefined(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = resolveDuz(req);
        if (!validUser(ien, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String esig = k.diqGet1(FILE_200, ien, "20.4", "I");
        if (esig != null && !esig.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse getCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = resolveDuz(req);
        if (!validUser(ien, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String esig = k.diqGet1(FILE_200, ien, "20.4", "I");
        if (esig == null || esig.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        return VistaRpc.RpcResponse.single(rpc, encrypt(esig));
    }

    private VistaRpc.RpcResponse setCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = resolveDuz(req);
        if (!validUser(ien, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String oldEsig = k.diqGet1(FILE_200, ien, "20.4", "I");
        String newEsig = req.arg(0);
        if (newEsig == null || newEsig.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String decoded = decrypt(newEsig);
        if (!isValidEsigFormat(decoded)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String hashed = hash(decoded);
        if (hashed.equals(oldEsig)) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse setData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = resolveDuz(req);
        if (!validUser(ien, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2");
        }
        String initial = req.arg(0);
        String printedName = req.arg(1);
        String title = req.arg(2);
        String officePhone = req.arg(3);
        String voicePager = req.arg(4);
        String digitalPager = req.arg(5);
        List<String> lines = new ArrayList<>();
        lines.add("1");
        lines.add("initial=" + value(initial));
        lines.add("signature block printed name=" + value(printedName));
        lines.add("signature block title=" + value(title));
        lines.add("office phone=" + value(officePhone));
        lines.add("voice pager=" + value(voicePager));
        lines.add("digital pager=" + value(digitalPager));
        lines.add("ien=" + ien);
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private static String value(String s) {
        return (s == null || s.isEmpty()) ? "@" : s;
    }

    private static boolean isValidEsigFormat(String s) {
        if (s == null) {
            return false;
        }
        int len = s.length();
        if (len < 6 || len > 20) {
            return false;
        }
        for (int i = 0; i < len; i++) {
            char c = s.charAt(i);
            if (c < 0x20 || c > 0x7E) {
                return false;
            }
        }
        return true;
    }

    private static String encrypt(String s) {
        return s;
    }

    private static String decrypt(String s) {
        return s;
    }

    private static String hash(String s) {
        return s;
    }
}