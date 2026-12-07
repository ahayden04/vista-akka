package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * RPC service for VistA package DVB (HINQ, ^DIC(9.4) IEN 135).
 *
 * <p>Implements the MPI GETCORRESPONDINGIDS RPC (^DVBC223P, patch DVBA*2.7*223).
 * This RPC is intended to be executed against the MPI environment via HL7 Direct,
 * not locally. When invoked locally, it returns an empty correlation list.</p>
 */
public final class DVB135S01RpcService implements VistaRpcService {

    private static final String RPC_MPI_GETCORRESPONDINGIDS = "MPI GETCORRESPONDINGIDS";

    @Override
    public String packagePrefix() {
        return "DVB";
    }

    @Override
    public int packageIen() {
        return 135;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(RPC_MPI_GETCORRESPONDINGIDS);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName();
        if (rpc == null || rpc.isEmpty()) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        if (!RPC_MPI_GETCORRESPONDINGIDS.equals(rpc)) {
            return VistaRpc.RpcResponse.unsupported(rpc, "RPC not supported by DVB135S01");
        }
        return handleMpiGetCorrespondingIds(req);
    }

    /**
     * MPI GETCORRESPONDINGIDS - returns the list of active correlations for a given ICN.
     *
     * <p>Per the routine header, this RPC should not be run locally; it is designed to be
     * serviced by the MPI environment via HL7 Direct. When invoked locally (as here), the
     * routine performs no work and returns an empty result set. The ICN parameter is
     * validated for presence but otherwise unused.</p>
     */
    private VistaRpc.RpcResponse handleMpiGetCorrespondingIds(VistaRpc.RpcRequest req) {
        String icn = req.arg(0);
        if (icn == null || icn.isBlank()) {
            return VistaRpc.RpcResponse.array(RPC_MPI_GETCORRESPONDINGIDS, List.of());
        }
        // Local execution is a no-op per routine contract; MPI supplies correlations remotely.
        return VistaRpc.RpcResponse.array(RPC_MPI_GETCORRESPONDINGIDS, List.of());
    }
}