package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ZLV575S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ZLV";
    }

    @Override
    public int packageIen() {
        return 575;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ZZLV GET OUT PATIENTS",
                "ZLV EWL NEW",
                "ZZLV ADD RECALL PATIENT",
                "ZZLV SET NEAR LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "ZZLV GET OUT PATIENTS" -> getOutPatients(rpc, store);
            case "ZLV EWL NEW" -> newEwl(rpc, req);
            case "ZZLV ADD RECALL PATIENT" -> addRecallPatient(rpc, req, store);
            case "ZZLV SET NEAR LIST" -> setNearList(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // GETPAT^ZLVTEST
    private VistaRpc.RpcResponse getOutPatients(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        List<String> iens = store.orderIens("DPT");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String pat = store.get("DPT", ien, "0");
                if (pat == null) {
                    pat = "";
                }
                String fname = VistaGlobalStore.pieceOf(pat, ",", 2);
                if ("PATIENT".equals(fname) || "OUTPATIENT".equals(fname)) {
                    lines.add(cnt + "^" + ien + "^" + pat);
                    cnt++;
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // NEWEWL^ZLVTEST
    private VistaRpc.RpcResponse newEwl(String rpc, VistaRpc.RpcRequest req) {
        String sdwld = req.arg(0);
        if (sdwld == null || sdwld.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^SDWLD List missing.");
        }
        String wltype = VistaGlobalStore.pieceOf(sdwld, "^", 1);
        String patient = VistaGlobalStore.pieceOf(sdwld, "^", 2);
        String institution = VistaGlobalStore.pieceOf(sdwld, "^", 3);
        String priority = VistaGlobalStore.pieceOf(sdwld, "^", 5);
        String reqby = VistaGlobalStore.pieceOf(sdwld, "^", 6);
        String dsrddt = VistaGlobalStore.pieceOf(sdwld, "^", 10);

        if (!isPositive(patient)) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM PATIENT");
        }
        if (!isPositive(institution)) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM INSTITUTION");
        }
        if (wltype == null || wltype.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM WLTYPE");
        }
        if (priority == null || priority.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM PRIORITY");
        }
        if (dsrddt == null || dsrddt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM SDRDD");
        }
        if ("3".equals(wltype) || "4".equals(wltype)) {
            if (!"1".equals(reqby) && !"2".equals(reqby)) {
                return VistaRpc.RpcResponse.single(rpc, "0^INVPARAM REQBY");
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RECALL^ZLVTEST
    private VistaRpc.RpcResponse addRecallPatient(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String recallDt = req.arg(2);
        String ptRecDt = req.arg(3);
        String provider = req.arg(4);
        String len = req.arg(5);
        String fast = req.arg(6);
        String test = req.arg(7);
        String user = req.arg(8);

        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^DFN is not defined");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Not a patient in this system.");
        }
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Clinic not provided.");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Clinic not in the Hospital Location File.");
        }
        if (recallDt == null || recallDt.isEmpty() || !isPositive(recallDt)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Provider Recall date not provided.");
        }
        if (ptRecDt == null || ptRecDt.isEmpty() || !isPositive(ptRecDt)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient recall date not provided.");
        }
        if (provider == null || provider.isEmpty() || !store.exists("VA200", provider)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Provider IEN not provided.");
        }
        if (!isPositive(len)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Appointment length not provided.");
        }
        if (fast == null || fast.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^FAST code not provided.");
        }
        if (!isPositive(test)) {
            return VistaRpc.RpcResponse.single(rpc, "0^TEST code not provided.");
        }
        if (!isPositive(user) || !store.exists("VA200", user)) {
            return VistaRpc.RpcResponse.single(rpc, "0^User IEN not provided.");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // NEAR^ZLVTEST
    private VistaRpc.RpcResponse setNearList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^DFN IS REQUIRED");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "0^NOT A PATIENT");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}