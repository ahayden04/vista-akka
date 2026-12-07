package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S23RpcService implements VistaRpcService {

    private static final String FAILED = "-1`";
    private static final String RESDEL = "`";

    @Override
    public String packagePrefix() {
        return "MAG";
    }

    @Override
    public int packageIen() {
        return 530;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MAGVA UPDATE ARTIFACT",
                "MAGVA UPDATE LAST ACCESS DT",
                "MAGVA UPDATE PROVAVAILTY",
                "MAGVA UPDATE PROVIDER",
                "MAGVA UPDATE RETPOL PROV MAP",
                "MAGVC WI DELETE",
                "MAGVC WI SUBMIT NEW",
                "MAGVC WI UPDATE STATUS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGVA UPDATE ARTIFACT" -> updArtifact(req, store);
            case "MAGVA UPDATE LAST ACCESS DT" -> updLastAccess(req, store);
            case "MAGVA UPDATE PROVAVAILTY" -> updProvAvail(req, store);
            case "MAGVA UPDATE PROVIDER" -> updProvider(req, store);
            case "MAGVA UPDATE RETPOL PROV MAP" -> updRetPolProvMap(req, store);
            case "MAGVC WI DELETE" -> wiDelete(req, store);
            case "MAGVC WI SUBMIT NEW" -> wiSubmitNew(req, store);
            case "MAGVC WI UPDATE STATUS" -> wiUpdateStatus(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse updArtifact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pk = req.arg(0);
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Input parameter PK is required.");
        }
        if (!store.exists("MAG2005", pk)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Artifact " + pk + " not found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Artifact " + pk + " updated.");
    }

    private VistaRpc.RpcResponse updLastAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pk = req.arg(0);
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Input parameter PK is required.");
        }
        if (!store.exists("MAG20061", pk)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Artifact Instance " + pk + " not found.");
        }
        String artifact = store.piece("MAG20061", pk, "0", 1);
        if (artifact == null || artifact.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Artifact reference missing for " + pk + ".");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Last access updated for " + pk + ".");
    }

    private VistaRpc.RpcResponse updProvAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pk = req.arg(0);
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Input parameter PK is required.");
        }
        String start = idf2fm(req.arg(1));
        String end = idf2fm(req.arg(2));
        if (start.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "START TIME and END TIME are required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Provider availability " + pk + " updated.");
    }

    private VistaRpc.RpcResponse updProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pk = req.arg(0);
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Input parameter PK is required.");
        }
        if (!store.exists("MAG2005", pk)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Storage Provider " + pk + " not found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Storage Provider " + pk + " updated.");
    }

    private VistaRpc.RpcResponse updRetPolProvMap(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pk = req.arg(0);
        if (pk == null || pk.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Input parameter PK is required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Retention Policy Provider Map " + pk + " updated.");
    }

    private VistaRpc.RpcResponse wiDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wiien = req.arg(0);
        if (wiien == null || wiien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Work item IEN is required.");
        }
        if (!store.exists("MAG2005", wiien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), FAILED + RESDEL + "Work item " + wiien + " not found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0`Work item " + wiien + " deleted.");
    }

    private VistaRpc.RpcResponse wiSubmitNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1`Invalid user service account."));
        }
        String msgTags = req.arg(0);
        if (msgTags == null || msgTags.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1`MSGTAGS is required."));
        }
        List<String> out = new ArrayList<>();
        out.add("0`1");
        out.add("1`RECEIVED");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse wiUpdateStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wiien = req.arg(0);
        String newStat = req.arg(1);
        if (wiien == null || wiien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1`Work item IEN is required."));
        }
        if (newStat == null || newStat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1`New status is required."));
        }
        if (!store.exists("MAG2005", wiien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1`Work item " + wiien + " not found."));
        }
        String nowStat = store.piece("MAG2005", wiien, "0", 3);
        if ("IN PROGRESS".equals(nowStat)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2`WI is IN PROGRESS."));
        }
        if (newStat.equals(nowStat)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-4`WI Status is already " + newStat + "."));
        }
        List<String> out = new ArrayList<>();
        out.add("0`" + wiien + "`Status updated to " + newStat + ".");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String idf2fm(String idf) {
        if (idf == null || idf.isEmpty()) {
            return "";
        }
        String s = idf.trim();
        if (s.length() >= 8) {
            String date = s.substring(0, 8);
            String time = s.length() > 9 ? s.substring(9) : "";
            if (time.isEmpty()) {
                return date;
            }
            return date + "." + time;
        }
        return s;
    }
}