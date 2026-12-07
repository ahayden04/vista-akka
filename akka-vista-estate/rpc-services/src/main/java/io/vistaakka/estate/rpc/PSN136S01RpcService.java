package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSN136S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSN";
    }

    @Override
    public int packageIen() {
        return 136;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("PSN FDA MED GUIDE PRINT QUEUE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PSN FDA MED GUIDE PRINT QUEUE" -> fdaMedGuidePrintQueue(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse fdaMedGuidePrintQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vaprdien = req.arg(0);
        if (vaprdien == null || vaprdien.isBlank()) {
            return VistaRpc.RpcResponse.single("PSN FDA MED GUIDE PRINT QUEUE",
                    "There is no FDA Medication Guide associated with this medication.");
        }
        String fdamgfn = lookupFdaMedGuideFile(store, vaprdien.trim());
        if (fdamgfn == null || fdamgfn.isBlank()) {
            return VistaRpc.RpcResponse.single("PSN FDA MED GUIDE PRINT QUEUE",
                    "There is no FDA Medication Guide associated with this medication.");
        }
        String webUrl = store.get("PS", "59.7", "100");
        if (webUrl == null) {
            webUrl = "";
        }
        String fdamgurl = webUrl + fdamgfn;
        List<String> lines = List.of(
                "",
                "The following URL provides the link to the FDA Medication Guide associated",
                "with this medication. Copy/paste the URL below into a browser to access",
                "the FDA Medication Guide for this drug:",
                "",
                fdamgurl);
        return VistaRpc.RpcResponse.array("PSN FDA MED GUIDE PRINT QUEUE", lines);
    }

    private String lookupFdaMedGuideFile(VistaGlobalStore store, String vaprdien) {
        String direct = store.get("PSNAPIS", vaprdien, "FDAMG");
        if (direct != null && !direct.isBlank()) {
            return direct;
        }
        String viaNdc = store.get("PSNDF", vaprdien, "FDAMG");
        if (viaNdc != null && !viaNdc.isBlank()) {
            return viaNdc;
        }
        return "";
    }
}