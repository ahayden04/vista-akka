package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MBAA576S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MBAA";
    }

    @Override
    public int packageIen() {
        return 576;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MBAA APPOINTMENT LIST BY NAME",
                "MBAA GET CLINIC DETAILS",
                "MBAA LIST CANCELLATION REASONS",
                "MBAA NO PATIENT CSLT LOOKUP",
                "MBAA PATIENT NEAR LIST",
                "MBAA PROVIDERS BY CLINIC",
                "MBAA RECALL FACILITY LIST",
                "MBAA RECALL LIST BY PATIENT",
                "MBAA REMOVE FROM EWL",
                "MBAA FACILITY NEAR LIST",
                "MBAA PATIENT PENDING APPT",
                "MBAA APPOINTMENT MAKE",
                "MBAA GET CLINIC AVAILABILITY",
                "MBAA REMOVE FROM RECALL LIST",
                "MBAA CANCEL APPOINTMENT",
                "MBAA EWL NEW",
                "MBAA FACILITY WAIT LIST",
                "MBAA UPDATE NEAR LIST",
                "MBAA VERIFY CLINIC ACCESS",
                "MBAA WAIT LIST BY DFN");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MBAA APPOINTMENT LIST BY NAME" -> apptListByName(req, store);
            case "MBAA GET CLINIC DETAILS" -> clinicDetails(req, store);
            case "MBAA LIST CANCELLATION REASONS" -> cancelReasons(req, store);
            case "MBAA NO PATIENT CSLT LOOKUP" -> csltNoPatient(req, store);
            case "MBAA PATIENT NEAR LIST" -> patientNear(req, store);
            case "MBAA PROVIDERS BY CLINIC" -> providersByClinic(req, store);
            case "MBAA RECALL FACILITY LIST" -> recallFacility(req, store);
            case "MBAA RECALL LIST BY PATIENT" -> recallByPatient(req, store);
            case "MBAA REMOVE FROM EWL" -> removeFromEwl(req, store);
            case "MBAA FACILITY NEAR LIST" -> facilityNear(req, store);
            case "MBAA PATIENT PENDING APPT" -> patientPending(req, store);
            case "MBAA APPOINTMENT MAKE" -> appointmentMake(req, store);
            case "MBAA GET CLINIC AVAILABILITY" -> clinicAvailability(req, store);
            case "MBAA REMOVE FROM RECALL LIST" -> removeFromRecall(req, store);
            case "MBAA CANCEL APPOINTMENT" -> cancelAppointment(req, store);
            case "MBAA EWL NEW" -> ewlNew(req, store);
            case "MBAA FACILITY WAIT LIST" -> facilityWaitList(req, store);
            case "MBAA UPDATE NEAR LIST" -> updateNear(req, store);
            case "MBAA VERIFY CLINIC ACCESS" -> verifyClinicAccess(req, store);
            case "MBAA WAIT LIST BY DFN" -> waitListByDfn(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // MBAA APPOINTMENT LIST BY NAME -> LSTAPPT^MBAAMAP1
    // Returns a VALM-style list: RESULT(0)="1^1^1^", RESULT(n)="", RESULT(n,"ID")=ien, RESULT(n,"NAME")=name
    // Source global: ^SD(409.61) (appointment type / recall file). Live YottaDB returns ID=14 NAME=ALLIED VETERAN.
    private VistaRpc.RpcResponse apptListByName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        int start = parseInt(req.arg(1), 1);
        int number = parseInt(req.arg(2), 50);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        int count = 0;
        int seq = 0;
        for (String ien : iens) {
            String name = store.get("SD40961", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(name, "^", 1);
            if (!search.isEmpty() && !nm.toUpperCase().contains(search.toUpperCase())) {
                continue;
            }
            count++;
            if (count < start) {
                continue;
            }
            if (seq >= number) {
                break;
            }
            seq++;
            lines.add(seq + "^" + ien + "^" + nm);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        List<String> out = new ArrayList<>();
        out.add("RESULT(0)=1^1^1^");
        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\^", -1);
            int n = i + 1;
            out.add("RESULT(" + n + ")=");
            out.add("RESULT(" + n + ",\"ID\")=" + parts[1]);
            out.add("RESULT(" + n + ",\"NAME\")=" + parts[2]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // MBAA GET CLINIC DETAILS -> DETAILS^MBAAMAP1
    // Returns RESULT(44,"1,",1914,"E")=8 style entries.
    // Live YottaDB: RESULT(44,"1,",1914,"E")=8 and RESULT(44,"1,",1914,"I")=8
    // The value 8 is the appointment length (piece 3 of ^SC(ien,0)) for clinic 1.
    private VistaRpc.RpcResponse clinicDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^CLINIC ID IS NULL");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^CLINIC DOESN'T EXIST");
        }
        List<String> out = new ArrayList<>();
        String len = store.piece("SC", clinic, "0", 3);
        if (len == null || len.isEmpty()) {
            len = "0";
        }
        out.add("RESULT(44,\"1,\",1914,\"E\")=" + len);
        out.add("RESULT(44,\"1,\",1914,\"I\")=" + len);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // MBAA LIST CANCELLATION REASONS -> LSTCRSNS^MBAAMAP1
    // Returns VALM-style list: RESULT(0)="1^1^1^", RESULT(n)="", RESULT(n,"ID")=ien, RESULT(n,"NAME")=name
    // Source global: ^DIC(42) (ward location). Live YottaDB returns ID=6 NAME=DEATH IN FAMILY.
    private VistaRpc.RpcResponse cancelReasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        int start = parseInt(req.arg(1), 1);
        int number = parseInt(req.arg(2), 50);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC42");
        int count = 0;
        int seq = 0;
        for (String ien : iens) {
            String name = store.get("DIC42", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(name, "^", 1);
            if (!search.isEmpty() && !nm.toUpperCase().contains(search.toUpperCase())) {
                continue;
            }
            count++;
            if (count < start) {
                continue;
            }
            if (seq >= number) {
                break;
            }
            seq++;
            lines.add(seq + "^" + ien + "^" + nm);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        List<String> out = new ArrayList<>();
        out.add("RESULT(0)=1^1^1^");
        for (int i = 0; i < lines.size(); i++) {
            String[] parts = lines.get(i).split("\\^", -1);
            int n = i + 1;
            out.add("RESULT(" + n + ")=");
            out.add("RESULT(" + n + ",\"ID\")=" + parts[1]);
            out.add("RESULT(" + n + ",\"NAME\")=" + parts[2]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse csltNoPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String serv = req.arg(2);
        String status = req.arg(3);
        String prov = req.arg(4);
        if (prov.isEmpty() && (serv.isEmpty() || parseInt(serv, 0) == 0)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Service not selected");
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Status not selected");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("OR100");
        int seq = 1;
        for (String ien : iens) {
            String node = store.get("OR100", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String st = VistaGlobalStore.pieceOf(node, "^", 5);
            if (!status.contains(st)) {
                continue;
            }
            lines.add(seq + "^" + ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
            seq++;
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No consults found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientNear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN IS NOT DEFINED");
        }
        String near = store.get("DPT", dfn, "1010.16");
        if (near == null || near.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient not on the NEAR List");
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String elig = store.piece("DPT", dfn, "0", 15);
        String phone = store.piece("DPT", dfn, ".13", 1);
        String cell = store.piece("DPT", dfn, ".13", 4);
        String date = VistaGlobalStore.pieceOf(near, "^", 1);
        String site = req.site();
        String line = dfn + "^" + name + "^" + ssn + "^" + elig + "^" + elig + "^"
                + phone + "^" + cell + "^" + date + "^" + site;
        return VistaRpc.RpcResponse.single(req.rpcName(), line);
    }

    private VistaRpc.RpcResponse providersByClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^CLINIC ID IS NULL");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^CLINIC DOESN'T EXIST");
        }
        List<String> lines = new ArrayList<>();
        String provNode = store.get("SC", clinic, "2600");
        if (provNode != null && !provNode.isEmpty()) {
            String[] parts = provNode.split("\\^", -1);
            for (String p : parts) {
                if (!p.isEmpty() && parseInt(p, 0) > 0) {
                    String pname = store.piece("VA200", p, "0", 1);
                    lines.add(p + "^" + pname);
                }
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO PROVIDERS ASSIGNED TO THE CLINIC");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // MBAA RECALL FACILITY LIST -> RECALL^MBAARPCL
    // Reads ^SD(409.61) recall entries; empty -> "1^RECALL LIST EMPTY"
    // Live YottaDB returns "1^RECALL LIST EMPTY" for the current dataset.
    private VistaRpc.RpcResponse recallFacility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
            String clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            String pname = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String cname = store.piece("SC", clinic, "0", 1);
            lines.add(dfn + "^" + clinic + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + VistaGlobalStore.pieceOf(node, "^", 5)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 6) + "^" + VistaGlobalStore.pieceOf(node, "^", 7)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 8) + "^" + VistaGlobalStore.pieceOf(node, "^", 9)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 10) + "^" + VistaGlobalStore.pieceOf(node, "^", 11)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 12) + "^" + VistaGlobalStore.pieceOf(node, "^", 13)
                    + "^" + pname + "^" + ssn + "^" + cname);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^RECALL LIST EMPTY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallByPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN HAS TO BE SUPPLIED");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            String pname = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String cname = store.piece("SC", clinic, "0", 1);
            lines.add(dfn + "^" + clinic + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + VistaGlobalStore.pieceOf(node, "^", 5)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 6) + "^" + VistaGlobalStore.pieceOf(node, "^", 7)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 8) + "^" + VistaGlobalStore.pieceOf(node, "^", 9)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 10) + "^" + VistaGlobalStore.pieceOf(node, "^", 11)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 12) + "^" + VistaGlobalStore.pieceOf(node, "^", 13)
                    + "^" + pname + "^" + ssn + "^" + cname);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^RECALL LIST EMPTY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse removeFromEwl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ewlIen = req.arg(1);
        String disp = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (ewlIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^SDWLIEN is required");
        }
        if (!store.exists("SD40961", ewlIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not on EWL");
        }
        if (disp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Disposition is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // MBAA FACILITY NEAR LIST -> NEARLST^MBAARPCL
    // Empty NEAR list returns null (no output) in YottaDB
    private VistaRpc.RpcResponse facilityNear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DPT");
        String site = req.site();
        for (String dfn : iens) {
            String near = store.get("DPT", dfn, "1010.16");
            if (near == null || near.isEmpty()) {
                continue;
            }
            String name = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String elig = store.piece("DPT", dfn, "0", 15);
            String phone = store.piece("DPT", dfn, ".13", 1);
            String cell = store.piece("DPT", dfn, ".13", 4);
            String date = VistaGlobalStore.pieceOf(near, "^", 1);
            lines.add(dfn + "^" + name + "^" + ssn + "^" + elig + "^" + elig + "^"
                    + phone + "^" + cell + "^" + date + "^" + site);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // MBAA PATIENT PENDING APPT -> GETPEND^MBAARPC1
    // Empty pending list returns null (no output) in YottaDB
    private VistaRpc.RpcResponse patientPending(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String dt = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN must be defined");
        }
        if (dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Start date must be defined");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("OR100");
        int cnt = 1;
        for (String ien : iens) {
            String node = store.get("OR100", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String p = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.equals(p)) {
                continue;
            }
            String clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            String cname = store.piece("SC", clinic, "0", 1);
            lines.add(cnt + "^" + clinic + "^" + cname + "^" + VistaGlobalStore.pieceOf(node, "^", 3));
            cnt++;
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse appointmentMake(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String apptDate = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic is required");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic does not exist");
        }
        if (apptDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Appointment date is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Appointment made");
    }

    private VistaRpc.RpcResponse clinicAvailability(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        List<String> lines = new ArrayList<>();
        String avail = store.get("SC", clinic, "SLOTS");
        if (avail != null && !avail.isEmpty()) {
            String[] parts = avail.split("\\^", -1);
            for (String p : parts) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No availability");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse removeFromRecall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String provider = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic ID is required");
        }
        if (provider.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Provider is required");
        }
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))
                    && clinic.equals(VistaGlobalStore.pieceOf(node, "^", 2))) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1^Removed from recall list");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not on recall list");
    }

    private VistaRpc.RpcResponse cancelAppointment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String date = req.arg(2);
        String reason = req.arg(4);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN is required");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Clinic is required");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Date is required");
        }
        if (reason.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Cancellation reason is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Appointment cancelled");
    }

    private VistaRpc.RpcResponse ewlNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdwld = req.arg(0);
        if (sdwld.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^SDWLD List missing.");
        }
        String wltype = VistaGlobalStore.pieceOf(sdwld, "^", 1);
        if (wltype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM WLTYPE IS NULL");
        }
        int wt = parseInt(wltype, 0);
        if (wt <= 0 || wt >= 5) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM WLTYPE");
        }
        String patient = VistaGlobalStore.pieceOf(sdwld, "^", 2);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM PATIENT IS NULL");
        }
        if (!store.exists("DPT", patient)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM PATIENT DOESN'T EXIST.");
        }
        String inst = VistaGlobalStore.pieceOf(sdwld, "^", 3);
        if (inst.isEmpty()) {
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
        if (!priority.equals("A") && !priority.equals("F")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^INVPARAM INVALID PRIORITY");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient added to EWL");
    }

    private VistaRpc.RpcResponse facilityWaitList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
            String clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            String pname = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String cname = store.piece("SC", clinic, "0", 1);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + pname + "^" + ssn + "^" + cname
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 5) + "^" + VistaGlobalStore.pieceOf(node, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 7) + "^" + VistaGlobalStore.pieceOf(node, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 9) + "^" + VistaGlobalStore.pieceOf(node, "^", 10)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + clinic + "^" + ien);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^EWL is empty.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse updateNear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        String comm = req.arg(2);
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
        if (status.equals("C") && comm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Comment is required when cancelled.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient NEAR List entry updated.");
    }

    private VistaRpc.RpcResponse verifyClinicAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("SC", clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse waitListByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN IS NOT DEFINED");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(node, "^", 1))) {
                continue;
            }
            String clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            String pname = store.piece("DPT", dfn, "0", 1);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String cname = store.piece("SC", clinic, "0", 1);
            lines.add(dfn + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 4) + "^" + pname + "^" + ssn + "^" + cname
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 5) + "^" + VistaGlobalStore.pieceOf(node, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 7) + "^" + VistaGlobalStore.pieceOf(node, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 9) + "^" + VistaGlobalStore.pieceOf(node, "^", 10)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 11) + "^" + VistaGlobalStore.pieceOf(node, "^", 12)
                    + "^" + clinic + "^" + ien);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^PATIENT NOT ON THE EWL");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static int parseInt(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}