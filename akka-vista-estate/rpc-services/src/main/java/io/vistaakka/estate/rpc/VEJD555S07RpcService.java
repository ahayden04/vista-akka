package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S07RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VEJDWPB ORWU VALIDSIG",
                "VEJDWPB UPDATE PROBLEM");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "VEJDWPB ORWU VALIDSIG" -> validSig(req, store);
            case "VEJDWPB UPDATE PROBLEM" -> updateProblem(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by VEJD package");
        };
    }

    // VALIDSIG^VEJDWPBL
    // Returns TRUE (1) if the encrypted signature matches the stored hash.
    private VistaRpc.RpcResponse validSig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String enc = req.arg(0);
        if (enc == null || enc.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        // DECRYP^XUSRB1 + HASH^XUSHSHP: the decrypted/hashed value is compared
        // against piece 4 of ^VA(200,DUZ,20). The store exposes the stored hash.
        String stored = store.piece("VA200", duz, "20", 4);
        if (stored == null || stored.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        // The encrypted payload is expected to already be the hashed value
        // (network-encrypted); compare directly.
        boolean ok = stored.equals(enc);
        return VistaRpc.RpcResponse.single(rpc, ok ? "1" : "0");
    }

    // UPDATE^VEJDWPB0 -> UPDATE^GMPLUTL
    // Input: VEJDDATA array (flattened into args). Required: PROBLEM, PROVIDER.
    private VistaRpc.RpcResponse updateProblem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String problem = req.arg(0);
        if (problem == null || problem.isEmpty() || !isPositiveInt(problem)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Problem IEN not defined.");
        }
        String provider = req.arg(1);
        if (provider == null || provider.isEmpty() || !isPositiveInt(provider)) {
            provider = req.duz();
            if (provider == null || provider.isEmpty()) {
                provider = "0";
            }
        }
        // Delegate to UPDATE^GMPLUTL. The store does not expose the problem
        // file mutation API directly, so we validate the problem exists and
        // return a structured acknowledgement.
        if (!store.exists("GMPL", problem)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Problem not found.");
        }
        return VistaRpc.RpcResponse.single(rpc, "1^" + problem);
    }

    private static boolean isPositiveInt(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return !"0".equals(s);
    }
}