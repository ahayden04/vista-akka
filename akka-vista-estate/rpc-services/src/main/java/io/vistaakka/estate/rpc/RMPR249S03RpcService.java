package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RMPR249S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RMPR";
    }

    @Override
    public int packageIen() {
        return 249;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "RMPR PT ADD",
            "RMPR SEND PURCHASE ORDER",
            "RMPR SUSPENSE LOCK",
            "RMPR SUSPENSE UNLOCK"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "RMPR PT ADD" -> handlePtAdd(req, store);
            case "RMPR SEND PURCHASE ORDER" -> handleSendPo(req, store);
            case "RMPR SUSPENSE LOCK" -> handleSuspenseLock(req, store);
            case "RMPR SUSPENSE UNLOCK" -> handleSuspenseUnlock(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse handlePtAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("RMPR PT ADD", List.of("999^NOTHING TO REPORT"));
        }
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("RMPR PT ADD", List.of("999^NOTHING TO REPORT"));
        }
        String name = store.get("DPT", dfn, "0");
        String ssn = store.piece("DPT", dfn, "0", 9);
        String dob = store.get("DPT", dfn, ".03");
        String sex = store.get("DPT", dfn, ".02");
        String dod = store.get("DPT", dfn, ".351");
        String race = store.get("DPT", dfn, ".06");
        String religion = store.get("DPT", dfn, ".08");
        String marital = store.get("DPT", dfn, ".05");
        String pid = store.get("DPT", dfn, ".09");
        String bid = store.get("DPT", dfn, ".09");
        String addr1 = store.get("DPT", dfn, ".111");
        String city = store.get("DPT", dfn, ".114");
        String state = store.get("DPT", dfn, ".115");
        List<String> out = List.of(
            "0^" + safe(name),
            "1^" + safe(ssn),
            "2^" + safe(dob),
            "3^" + "",
            "4^" + safe(sex),
            "5^" + safe(dod),
            "6^" + safe(race),
            "7^" + safe(religion),
            "8^" + safe(marital),
            "9^" + safe(pid),
            "10^" + safe(bid),
            "12^" + safe(addr1),
            "13^" + safe(city),
            "14^" + safe(state)
        );
        return VistaRpc.RpcResponse.array("RMPR PT ADD", out);
    }

    private VistaRpc.RpcResponse handleSendPo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sig = req.arg(0);
        if (sig == null || sig.isEmpty() || sig.startsWith("^")) {
            return VistaRpc.RpcResponse.single("RMPR SEND PURCHASE ORDER",
                "1^Not Valid, Try Again...");
        }
        return VistaRpc.RpcResponse.single("RMPR SEND PURCHASE ORDER", "0^OK");
    }

    private VistaRpc.RpcResponse handleSuspenseLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("RMPR SUSPENSE LOCK",
                List.of("0^1^Invalid IEN"));
        }
        boolean exists = store.exists("RMPR668", ien);
        if (!exists) {
            return VistaRpc.RpcResponse.array("RMPR SUSPENSE LOCK",
                List.of("0^1^Someone else is Editing this record, Please try later!"));
        }
        return VistaRpc.RpcResponse.array("RMPR SUSPENSE LOCK", List.of("0^0"));
    }

    private VistaRpc.RpcResponse handleSuspenseUnlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("RMPR SUSPENSE UNLOCK", List.of("0^0"));
        }
        return VistaRpc.RpcResponse.array("RMPR SUSPENSE UNLOCK", List.of("0^0"));
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}