package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S21RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SCMC GET NEW PERSON",
                "SCMC PRECEPTOR MOVE - MOVE",
                "SCMC VERIFY C/S SYNC",
                "SCRP QUERY DELETE",
                "SCRP QUERY SAVE",
                "SCUT GET USER RECORD",
                "SCUT SET USER QUERY DEFAULT",
                "SD ADD TO RECALL LIST",
                "SD ADDITIONAL CLINIC DETAILS",
                "SD APPOINTMENT CANCEL",
                "SD APPOINTMENT CHECK-OUT DEL",
                "SD CANCEL APPOINTMENT",
                "SD EWL DELETE",
                "SD EWL NEW",
                "SD EWL UPDATE",
                "SD FACILITY WAIT LIST",
                "SD NEW EWL ENTRY",
                "SD REMOVE FROM RECALL LIST",
                "SD UPDATE NEAR LIST",
                "SD VERIFY ACCESS TO CLINIC",
                "SD VERIFY CLINIC ACCESS",
                "SD W/L CREATE DISPOSITION",
                "SD W/L CREATE FILE",
                "SD W/L CREATE M/R");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "SCMC GET NEW PERSON" -> getNewPerson(req, store);
            case "SCMC PRECEPTOR MOVE - MOVE" -> preceptorMove(req, store);
            case "SCMC VERIFY C/S SYNC" -> verifySync(req, store);
            case "SCRP QUERY DELETE" -> queryDelete(req, store);
            case "SCRP QUERY SAVE" -> querySave(req, store);
            case "SCUT GET USER RECORD" -> getUserRecord(req, store);
            case "SCUT SET USER QUERY DEFAULT" -> setUserQueryDefault(req, store);
            case "SD ADD TO RECALL LIST" -> addToRecallList(req, store);
            case "SD ADDITIONAL CLINIC DETAILS" -> additionalClinicDetails(req, store);
            case "SD APPOINTMENT CANCEL" -> appointmentCancel(req, store);
            case "SD APPOINTMENT CHECK-OUT DEL" -> appointmentCheckoutDel(req, store);
            case "SD CANCEL APPOINTMENT" -> cancelAppointment(req, store);
            case "SD EWL DELETE" -> ewlDelete(req, store);
            case "SD EWL NEW" -> ewlNew(req, store);
            case "SD EWL UPDATE" -> ewlUpdate(req, store);
            case "SD FACILITY WAIT LIST" -> facilityWaitList(req, store);
            case "SD NEW EWL ENTRY" -> newEwlEntry(req, store);
            case "SD REMOVE FROM RECALL LIST" -> removeFromRecallList(req, store);
            case "SD UPDATE NEAR LIST" -> updateNearList(req, store);
            case "SD VERIFY ACCESS TO CLINIC" -> verifyAccessToClinic(req, store);
            case "SD VERIFY CLINIC ACCESS" -> verifyClinicAccess(req, store);
            case "SD W/L CREATE DISPOSITION" -> wlCreateDisposition(req, store);
            case "SD W/L CREATE FILE" -> wlCreateFile(req, store);
            case "SD W/L CREATE M/R" -> wlCreateMr(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getNewPerson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vpid = req.arg(0);
        String lname = req.arg(1);
        String duz = req.arg(8);
        if (isBlank(vpid) && isBlank(lname) && isBlank(duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        String ien = null;
        if (!isBlank(vpid)) {
            ien = vpid;
        } else if (!isBlank(lname)) {
            List<String> hits = store.searchByNamePrefix("VA200", lname, 50);
            if (!hits.isEmpty()) {
                ien = hits.get(0);
            }
        } else {
            ien = duz;
        }
        if (ien != null && store.exists("VA200", ien)) {
            String name = store.get("VA200", ien, "0");
            out.add("1");
            out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        } else {
            out.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse preceptorMove(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String to = req.arg(1);
        if (isBlank(from) || isBlank(to)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse verifySync(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = req.arg(0);
        if (isBlank(patch)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse queryDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qdef = req.arg(0);
        if (isBlank(qdef)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Query definition missing"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^"));
    }

    private VistaRpc.RpcResponse querySave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qdef = req.arg(0);
        if (isBlank(qdef)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Query definition missing"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^^0"));
    }

    private VistaRpc.RpcResponse getUserRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (isBlank(duz) || "CURRENT USER".equalsIgnoreCase(duz)) {
            duz = req.duz();
        }
        if (isBlank(duz) || !store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "User not found"));
        }
        String name = VistaGlobalStore.pieceOf(store.get("VA200", duz, "0"), "^", 1);
        String inst = VistaGlobalStore.pieceOf(store.get("DIC4", req.site(), "0"), "^", 1);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(duz + "^" + name + "^^" + inst));
    }

    private VistaRpc.RpcResponse setUserQueryDefault(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String qry = req.arg(1);
        if (isBlank(duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "User ID missing"));
        }
        if (isBlank(qry)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1", "Query ID missing"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse addToRecallList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String recallDt = req.arg(2);
        String ptRecDt = req.arg(3);
        String provider = req.arg(4);
        String len = req.arg(5);
        String fast = req.arg(6);
        String test = req.arg(7);
        String user = req.arg(8);
        if (isBlank(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN is not defined"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Not a patient in this system."));
        }
        if (isBlank(clinic) || !store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic not in the Hospital Location File."));
        }
        if (isBlank(recallDt) || isBlank(ptRecDt)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Recall date not provided or not a valid date."));
        }
        if (isBlank(provider) || !store.exists("VA200", provider)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Provider IEN not provided."));
        }
        if (isBlank(len) || isBlank(fast) || isBlank(test) || isBlank(user)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Required field missing."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse additionalClinicDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicId = req.arg(0);
        if (isBlank(clinicId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing CLINICID"));
        }
        if (!store.exists("SC", clinicId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic doesn't exist."));
        }
        String node = store.get("SC", clinicId, "0");
        if (!"C".equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic doesn't exist."));
        }
        String stopPtr = VistaGlobalStore.pieceOf(node, "^", 7);
        String specPtr = VistaGlobalStore.pieceOf(node, "^", 20);
        String creditPtr = VistaGlobalStore.pieceOf(node, "^", 18);
        String stop = VistaGlobalStore.pieceOf(store.get("DIC40.7", stopPtr, "0"), "^", 1);
        String credit = VistaGlobalStore.pieceOf(store.get("DIC40.7", creditPtr, "0"), "^", 1);
        String spec = VistaGlobalStore.pieceOf(store.get("DIC45.7", specPtr, "0"), "^", 1);
        String specLty = VistaGlobalStore.pieceOf(store.get("DIC45.7", specPtr, "0"), "^", 2);
        String specL = VistaGlobalStore.pieceOf(store.get("DIC42.4", specLty, "0"), "^", 1);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(spec + "^" + stop + "^" + credit + "^" + specL));
    }

    private VistaRpc.RpcResponse appointmentCancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String date = req.arg(2);
        if (isBlank(dfn) || isBlank(clinic) || isBlank(date)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing required parameters"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Appointment cancelled"));
    }

    private VistaRpc.RpcResponse appointmentCheckoutDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        if (isBlank(dfn) || isBlank(date)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing required parameters"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Check-out deleted"));
    }

    private VistaRpc.RpcResponse cancelAppointment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String date = req.arg(2);
        if (isBlank(dfn) || isBlank(clinic) || isBlank(date)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing required parameters");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Appointment cancelled");
    }

    private VistaRpc.RpcResponse ewlDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^EWL IEN missing");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Deleted");
    }

    private VistaRpc.RpcResponse ewlNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1", "0^Data missing"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^EWL entry created"));
    }

    private VistaRpc.RpcResponse ewlUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String data = req.arg(1);
        if (isBlank(ien) || isBlank(data)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Updated");
    }

    private VistaRpc.RpcResponse facilityWaitList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("SDWL409.3");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^EWL is empty."));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String rec : iens) {
            String node = store.get("SDWL409.3", rec, "0");
            if (isBlank(node)) {
                continue;
            }
            if ("C".equals(VistaGlobalStore.pieceOf(node, "^", 17))) {
                continue;
            }
            cnt++;
            String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
            String stop = VistaGlobalStore.pieceOf(node, "^", 2);
            String updated = VistaGlobalStore.pieceOf(node, "^", 3);
            String name = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1);
            String ssn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9);
            String clinic = VistaGlobalStore.pieceOf(node, "^", 4);
            String orig = VistaGlobalStore.pieceOf(node, "^", 5);
            String desired = VistaGlobalStore.pieceOf(node, "^", 6);
            String days = VistaGlobalStore.pieceOf(node, "^", 7);
            String removed = VistaGlobalStore.pieceOf(node, "^", 8);
            String zip = VistaGlobalStore.pieceOf(node, "^", 9);
            String sc = VistaGlobalStore.pieceOf(node, "^", 10);
            String enroll = VistaGlobalStore.pieceOf(node, "^", 11);
            String prio = VistaGlobalStore.pieceOf(node, "^", 12);
            String clinicId = VistaGlobalStore.pieceOf(node, "^", 13);
            out.add(dfn + "^" + stop + "^" + updated + "^" + name + "^" + ssn + "^" + clinic + "^"
                    + orig + "^" + desired + "^" + days + "^" + removed + "^" + zip + "^" + sc + "^"
                    + enroll + "^" + prio + "^" + clinicId + "^" + rec);
        }
        if (cnt == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^EWL is empty."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse newEwlEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^SDWLD List missing."));
        }
        String wltype = VistaGlobalStore.pieceOf(data, "^", 1);
        if (isBlank(wltype)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVPARAM WLTYPE IS NULL"));
        }
        String patient = VistaGlobalStore.pieceOf(data, "^", 2);
        if (isBlank(patient) || !store.exists("DPT", patient)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVPARAM PATIENT DOESN'T EXIST."));
        }
        String institution = VistaGlobalStore.pieceOf(data, "^", 3);
        if (isBlank(institution)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVPARAM INSTITUTION IS NULL"));
        }
        String waitfor = VistaGlobalStore.pieceOf(data, "^", 4);
        if (isBlank(waitfor)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVPARAM WAITFOR IS NULL"));
        }
        String priority = VistaGlobalStore.pieceOf(data, "^", 5);
        if (!"A".equals(priority) && !"F".equals(priority)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVPARAM INVALID PRIORITY"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^EWL entry created"));
    }

    private VistaRpc.RpcResponse removeFromRecallList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        if (isBlank(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN MISSING"));
        }
        if (isBlank(clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^CLINIC ID MISSING"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^NOT A PATIENT"));
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^NOT A CLINIC"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^DELETED"));
    }

    private VistaRpc.RpcResponse updateNearList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        String comm = req.arg(2);
        if (isBlank(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^DFN was not provided."));
        }
        if (isBlank(status)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Status is null. Status is a required field."));
        }
        if ("C".equals(status) && isBlank(comm)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Comments required when cancelled."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Patient NEAR List entry updated."));
    }

    private VistaRpc.RpcResponse verifyAccessToClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (isBlank(clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic ID missing"));
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic doesn't exist."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse verifyClinicAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (isBlank(clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic ID missing"));
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Clinic doesn't exist."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse wlCreateDisposition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (isBlank(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN missing"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Patient not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Disposition created"));
    }

    private VistaRpc.RpcResponse wlCreateFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Data String Missing"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (isBlank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Patient not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^EWL entry created"));
    }

    private VistaRpc.RpcResponse wlCreateMr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Data String Missing"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (isBlank(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Patient not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^M/R entry created"));
    }

    private static boolean isBlank(String s) {
        return s == null || s.isEmpty();
    }
}