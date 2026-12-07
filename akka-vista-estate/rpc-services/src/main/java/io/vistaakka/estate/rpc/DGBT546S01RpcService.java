package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DGBT546S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DGBT";
    }

    @Override
    public int packageIen() {
        return 546;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("DGBT CLAIM DEDUCTIBLE PAID");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        if (!"DGBT CLAIM DEDUCTIBLE PAID".equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by DGBT package");
        }
        return handleClaimDeductiblePaid(req, store);
    }

    private VistaRpc.RpcResponse handleClaimDeductiblePaid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String icn = req.arg(0);
        String claimDate = req.arg(1);

        if (icn == null || icn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^ICN Not found");
        }

        String dfn = resolveDfn(store, icn);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^ICN Not found");
        }

        String waived = computeWaived(store, dfn, claimDate);
        if (waived == null || waived.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No BT Claims on File");
        }

        return VistaRpc.RpcResponse.single(rpc, waived);
    }

    private String resolveDfn(VistaGlobalStore store, String icn) {
        if (icn == null || icn.isBlank()) {
            return null;
        }
        List<String> iens = store.orderIens("DPT");
        if (iens == null) {
            return null;
        }
        for (String ien : iens) {
            if (ien == null) {
                continue;
            }
            String icnVal = store.get("DPT", ien, "991.01");
            if (icnVal == null) {
                icnVal = store.piece("DPT", ien, "991", 1);
            }
            if (icnVal != null && icnVal.trim().equals(icn.trim())) {
                return ien;
            }
        }
        return null;
    }

    private String computeWaived(VistaGlobalStore store, String dfn, String claimDate) {
        if (dfn == null || dfn.isBlank()) {
            return null;
        }
        String node = store.get("DPT", dfn, "546");
        if (node == null || node.isBlank()) {
            return null;
        }
        String waived = VistaGlobalStore.pieceOf(node, "^", 1);
        if (waived == null || waived.isBlank()) {
            return null;
        }
        return waived;
    }
}