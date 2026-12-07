package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class Z12S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "Z";
    }

    @Override
    public int packageIen() {
        return 12;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ZOM PATIENT ADMISSIONS",
                "ZOR NO PATIENT CSLT LOOKUP",
                "ZSD PATIENT NEAR LIST",
                "ZSD PROVIDER TO CLINICS",
                "ZSD RECALL FACILITY LIST",
                "ZSD RECALL LIST BY PATIENT",
                "ZSD REMOVE FROM EWL",
                "ZSD FACILITY NEAR LIST",
                "ZSD PATIENT PENDING APPT",
                "ZSD ADD TO RECALL LIST",
                "ZSD ADDITIONAL CLINIC DETAILS",
                "ZSD CANCEL APPOINTMENT",
                "ZSD EWL NEW",
                "ZSD FACILITY WAIT LIST",
                "ZSD REMOVE FROM RECALL LIST",
                "ZSD UPDATE NEAR LIST",
                "ZSD VERIFY CLINIC ACCESS",
                "ZSD WAIT LIST BY DFN");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ZOM PATIENT ADMISSIONS" -> admits(req, store);
            case "ZOR NO PATIENT CSLT LOOKUP" -> csltnp(req, store);
            case "ZSD PATIENT NEAR LIST" -> neardfn(req, store);
            case "ZSD PROVIDER TO CLINICS" -> provclin(req, store);
            case "ZSD RECALL FACILITY LIST" -> recallFacility(req, store);
            case "ZSD RECALL LIST BY PATIENT" -> rcldfn(req, store);
            case "ZSD REMOVE FROM EWL" -> updtewl(req, store);
            case "ZSD FACILITY NEAR LIST" -> nearlst(req, store);
            case "ZSD PATIENT PENDING APPT" -> getpend(req, store);
            case "ZSD ADD TO RECALL LIST" -> recallAdd(req, store);
            case "ZSD ADDITIONAL CLINIC DETAILS" -> clndata(req, store);
            case "ZSD CANCEL APPOINTMENT" -> cancel(req, store);
            case "ZSD EWL NEW" -> newewl(req, store);
            case "ZSD FACILITY WAIT LIST" -> facewl(req, store);
            case "ZSD REMOVE FROM RECALL LIST" -> remrec(req, store);
            case "ZSD UPDATE NEAR LIST" -> editnear(req, store);
            case "ZSD VERIFY CLINIC ACCESS" -> clnrght(req, store);
            case "ZSD WAIT LIST BY DFN" -> ewl(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse admits(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !isPositive(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN Missing");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a patient at this facility");
        }
        List<String> lines = new ArrayList<>();
        for (String rec : store.orderIens("DGPM")) {
            String node = store.get("DGPM", rec, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String ward = store.piece("DIC42", VistaGlobalStore.pieceOf(node, "^", 6), "0", 1);
            String roomBed = store.piece("DIC4054", VistaGlobalStore.pieceOf(node, "^", 7), "0", 1);
            String admDate = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 1));
            String disDate = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 17));
            String disFlag = VistaGlobalStore.pieceOf(node, "^", 17).isEmpty() ? "0" : "1";
            lines.add(disFlag + "^" + admDate + "^" + VistaGlobalStore.pieceOf(node, "^", 9)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 8) + "^" + VistaGlobalStore.pieceOf(node, "^", 10)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 16) + "^" + nz(ward) + "^" + nz(roomBed)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 13) + "^" + disDate
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 18));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No admissions");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse csltnp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orserv = req.arg(2);
        String orstatus = req.arg(3);
        String orprov = req.arg(4);
        if (orprov.isEmpty() && (orserv.isEmpty() || !isPositive(orserv))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Service not selected");
        }
        if (orstatus.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Status not selected");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String node = store.get("GMR1208", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node, "^", 5);
            if (!orstatus.contains(status)) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 2) + "^" + status);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No consults found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse neardfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN IS NOT DEFINED");
        }
        String near = store.get("DPT", dfn, "1010.16");
        if (near == null || near.isEmpty() || !VistaGlobalStore.pieceOf(near, "^", 1).isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient not on the NEAR List");
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String elig = store.piece("DPT", dfn, "0", 15);
        String phone = store.piece("DPT", dfn, ".13", 1);
        String cell = store.piece("DPT", dfn, ".13", 4);
        String date = store.get("DPT", dfn, "1010.1511");
        String site = req.site();
        return VistaRpc.RpcResponse.single(req.rpcName(), dfn + "^" + nz(name) + "^" + nz(ssn) + "^"
                + nz(elig) + "^" + nz(elig) + "^" + nz(phone) + "^" + nz(cell) + "^" + nz(date) + "^" + nz(site));
    }

    private VistaRpc.RpcResponse provclin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String provider = req.arg(0);
        if (provider.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Provider IEN is required.");
        }
        List<String> lines = new ArrayList<>();
        for (String clin : store.orderIens("SC")) {
            String node = store.get("SC", clin, "0");
            if (node == null || !"C".equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
                continue;
            }
            String prov = store.get("SC", clin, "PR");
            if (prov != null && prov.contains(provider)) {
                lines.add(clin + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Provider is not assigned to any clinics.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallFacility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
            String clinic = store.piece("SC", VistaGlobalStore.pieceOf(node, "^", 2), "0", 1);
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 3) + "^" + VistaGlobalStore.pieceOf(node, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 5) + "^" + VistaGlobalStore.pieceOf(node, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 7) + "^" + VistaGlobalStore.pieceOf(node, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 9) + "^" + VistaGlobalStore.pieceOf(node, "^", 10)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 13) + "^" + nz(name) + "^" + nz(ssn)
                    + "^" + nz(clinic));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^RECALL LIST EMPTY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse rcldfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN HAS TO BE SUPPLIED");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || !dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String clinic = store.piece("SC", VistaGlobalStore.pieceOf(node, "^", 2), "0", 1);
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 3) + "^" + VistaGlobalStore.pieceOf(node, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 5) + "^" + VistaGlobalStore.pieceOf(node, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 7) + "^" + VistaGlobalStore.pieceOf(node, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 9) + "^" + VistaGlobalStore.pieceOf(node, "^", 10)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 13) + "^" + nz(name) + "^" + nz(ssn)
                    + "^" + nz(clinic));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^RECALL LIST EMPTY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse updtewl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ewlien = req.arg(1);
        String disp = req.arg(3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (ewlien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^SDWLIEN is required");
        }
        if (!store.exists("SDWL4093", ewlien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not on EWL");
        }
        if (disp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Disposition is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse nearlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String dfn : store.orderIens("DPT")) {
            String near = store.get("DPT", dfn, "1010.16");
            if (near == null || near.isEmpty() || !VistaGlobalStore.pieceOf(near, "^", 1).isEmpty()) {
                continue;
            }
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String elig = store.piece("DPT", dfn, "0", 15);
            String phone = store.piece("DPT", dfn, ".13", 1);
            String cell = store.piece("DPT", dfn, ".13", 4);
            String date = store.get("DPT", dfn, "1010.1511");
            lines.add(dfn + "^" + nz(name) + "^" + nz(ssn) + "^" + nz(elig) + "^" + nz(elig) + "^"
                    + nz(phone) + "^" + nz(cell) + "^" + nz(date) + "^" + nz(req.site()));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^NEAR List is empty.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getpend(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String dt = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN must be defined");
        }
        if (dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Start date must be defined");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || !dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String clinic = store.piece("SC", VistaGlobalStore.pieceOf(node, "^", 2), "0", 1);
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 2) + "^" + nz(clinic));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No pending appointments");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String recallDt = req.arg(2);
        String ptrDt = req.arg(3);
        String provider = req.arg(4);
        String len = req.arg(5);
        String fast = req.arg(6);
        String test = req.arg(7);
        String user = req.arg(8);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is not defined");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a patient in this system.");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic not provided.");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic not in the Hospital Location File.");
        }
        if (recallDt.isEmpty() || ptrDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Recall date not provided or not a valid date.");
        }
        if (provider.isEmpty() || !store.exists("VA200", provider)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Provider IEN not provided.");
        }
        if (!isPositive(len)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Appointment length not provided.");
        }
        if (fast.isEmpty() || "nf".indexOf(fast.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^FAST code not provided.");
        }
        if (!isPositive(test)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^TEST code not provided.");
        }
        if (!isPositive(user) || !store.exists("VA200", user)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^User IEN not provided.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse clndata(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicId = req.arg(0);
        if (clinicId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing CLINICID");
        }
        String node = store.get("SC", clinicId, "0");
        if (node == null || !"C".equals(VistaGlobalStore.pieceOf(node, "^", 3))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic doesn't exist.");
        }
        String stopPtr = VistaGlobalStore.pieceOf(node, "^", 7);
        String specPtr = VistaGlobalStore.pieceOf(node, "^", 20);
        String creditPtr = VistaGlobalStore.pieceOf(node, "^", 18);
        String stopCode = store.piece("DIC40.7", stopPtr, "0", 1);
        String credit = store.piece("DIC40.7", creditPtr, "0", 1);
        String spec = store.piece("DIC45.7", specPtr, "0", 1);
        String specLty = store.piece("DIC45.7", specPtr, "0", 2);
        String specL = store.piece("DIC42.4", specLty, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(spec) + "^" + nz(stopCode) + "^"
                + nz(credit) + "^" + nz(specL));
    }

    private VistaRpc.RpcResponse cancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String date = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic is required");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Date is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Appointment cancelled");
    }

    private VistaRpc.RpcResponse newewl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdwld = req.arg(0);
        if (sdwld.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^SDWLD List missing.");
        }
        String wltype = VistaGlobalStore.pieceOf(sdwld, "^", 1);
        if (wltype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM WLTYPE IS NULL");
        }
        if (!isPositive(wltype) || Integer.parseInt(wltype) >= 5) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM WLTYPE");
        }
        String patient = VistaGlobalStore.pieceOf(sdwld, "^", 2);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM PATIENT IS NULL");
        }
        if (!store.exists("DPT", patient)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM PATIENT DOESN'T EXIST.");
        }
        String institution = VistaGlobalStore.pieceOf(sdwld, "^", 3);
        if (institution.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM INSTITUTION IS NULL");
        }
        String waitfor = VistaGlobalStore.pieceOf(sdwld, "^", 4);
        if (waitfor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM WAITFOR IS NULL");
        }
        String priority = VistaGlobalStore.pieceOf(sdwld, "^", 5);
        if (priority.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM PRIORITY IS NULL");
        }
        if (!"A".equals(priority) && !"F".equals(priority)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM INVALID PRIORITY");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse facewl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SDWL4093")) {
            String node = store.get("SDWL4093", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if ("C".equals(VistaGlobalStore.pieceOf(node, "^", 17))) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String clinic = store.piece("SC", VistaGlobalStore.pieceOf(node, "^", 15), "0", 1);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 3)) + "^" + nz(name)
                    + "^" + nz(ssn) + "^" + nz(clinic) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 7)) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 8)) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 9) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 10)) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 13) + "^" + VistaGlobalStore.pieceOf(node, "^", 14)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 15) + "^" + ien);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^EWL is empty.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse remrec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN MISSING");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^CLINIC ID MISSING");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NOT A PATIENT");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NOT A CLINIC");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^DELETED");
    }

    private VistaRpc.RpcResponse editnear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN was not provided.");
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Status is null. Status is a required field.");
        }
        String near = store.get("DPT", dfn, "1010.16");
        if (near == null || near.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient is not on the NEAR List.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient NEAR List entry updated.");
    }

    private VistaRpc.RpcResponse clnrght(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic ID is required");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic doesn't exist.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ewl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN IS NOT DEFINED");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SDWL4093")) {
            String node = store.get("SDWL4093", ien, "0");
            if (node == null || !dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String clinic = store.piece("SC", VistaGlobalStore.pieceOf(node, "^", 15), "0", 1);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 3)) + "^" + nz(name)
                    + "^" + nz(ssn) + "^" + nz(clinic) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 7)) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 8)) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 9) + "^"
                    + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 10)) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 13) + "^" + VistaGlobalStore.pieceOf(node, "^", 14)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 15) + "^" + ien);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^PATIENT NOT ON THE EWL");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Double.parseDouble(s) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}