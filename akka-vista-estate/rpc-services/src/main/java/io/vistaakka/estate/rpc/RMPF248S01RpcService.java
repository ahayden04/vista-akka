package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RMPF248S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RMPF";
    }

    @Override
    public int packageIen() {
        return 248;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("RMPFDEMOG");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "RMPFDEMOG" -> rmpfdemog(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by RMPF248S01RpcService");
        };
    }

    private VistaRpc.RpcResponse rmpfdemog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single("RMPFDEMOG",
                    "** Must have a DFN defined to continue. Exiting **");
        }
        dfn = dfn.trim();

        List<String> out = new ArrayList<>();
        for (int i = 0; i <= 31; i++) {
            out.add("");
        }

        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single("RMPFDEMOG",
                    "**Problem in retrieving Demographic values. Exiting.**");
        }

        String name = safe(store.get("DPT", dfn, "0"));
        String ssn = safe(VistaGlobalStore.pieceOf(name, "^", 9));
        String dob = safe(VistaGlobalStore.pieceOf(name, "^", 3));
        String nm = safe(VistaGlobalStore.pieceOf(name, "^", 1));

        out.set(11, nm);
        out.set(12, ssn);
        out.set(13, dob);

        String addr = safe(store.get("DPT", dfn, ".11"));
        out.set(14, safe(VistaGlobalStore.pieceOf(addr, "^", 1)));
        out.set(15, safe(VistaGlobalStore.pieceOf(addr, "^", 2)));
        out.set(16, safe(VistaGlobalStore.pieceOf(addr, "^", 3)));

        String phone = safe(store.get("DPT", dfn, ".13"));
        out.set(17, safe(VistaGlobalStore.pieceOf(phone, "^", 1)));

        String sex = safe(store.get("DPT", dfn, "0"));
        out.set(18, safe(VistaGlobalStore.pieceOf(sex, "^", 4)));

        String sensitive = store.get("DPT", dfn, "38.1");
        if (sensitive != null && !sensitive.isBlank()) {
            out.set(26, "1");
        }

        return VistaRpc.RpcResponse.array("RMPFDEMOG", out);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}