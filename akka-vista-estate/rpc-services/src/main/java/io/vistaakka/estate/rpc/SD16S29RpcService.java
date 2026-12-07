package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S29RpcService implements VistaRpcService {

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
                "SDES2 EDIT TEMP ADDRESS",
                "SDES2 GET CLINIC CANCEL SLOTS",
                "SDES2 GET RECALL DELETE REASON",
                "SDES2 GET VISTA DEVICES",
                "SDES2 SET APPT CHECKIN",
                "SDES2 SET APPT CHECKOUT",
                "SDES2 SET CHECK-IN STEP",
                "SDES2 UNBLOCK PBSP SLOTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES2 EDIT TEMP ADDRESS" -> editTempAddress(req, store);
            case "SDES2 GET CLINIC CANCEL SLOTS" -> getClinicCancelSlots(req, store);
            case "SDES2 GET RECALL DELETE REASON" -> getRecallDeleteReason(req, store);
            case "SDES2 GET VISTA DEVICES" -> getVistaDevices(req, store);
            case "SDES2 SET APPT CHECKIN" -> setApptCheckin(req, store);
            case "SDES2 SET APPT CHECKOUT" -> setApptCheckout(req, store);
            case "SDES2 SET CHECK-IN STEP" -> setCheckinStep(req, store);
            case "SDES2 UNBLOCK PBSP SLOTS" -> unblockPbspSlots(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented in SD16S29RpcService");
        };
    }

    // RPC 1: SDES2 EDIT TEMP ADDRESS
    private VistaRpc.RpcResponse editTempAddress(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String tempAddress = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("TemporaryAddress^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        List<String> valErrors = validateTempAddress(tempAddress);
        if (!valErrors.isEmpty()) {
            valErrors.add("TemporaryAddress^");
            return VistaRpc.RpcResponse.array(rpc, valErrors);
        }
        String msg = editTempAddressApply(tempAddress);
        if (msg == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of("TemporaryAddress^"));
        }
        return VistaRpc.RpcResponse.single(rpc, "TemporaryAddress^" + msg);
    }

    private List<String> validateTempAddress(String tempAddress) {
        List<String> errors = new ArrayList<>();
        if (tempAddress == null || tempAddress.isEmpty()) {
            errors.add("TemporaryAddress^Temporary address data required");
            return errors;
        }
        String action = VistaGlobalStore.pieceOf(tempAddress, "^", 1);
        if (action == null || action.isEmpty()) {
            errors.add("TemporaryAddress^Action required");
        }
        return errors;
    }

    private String editTempAddressApply(String tempAddress) {
        String action = VistaGlobalStore.pieceOf(tempAddress, "^", 1);
        if (action == null || action.isEmpty()) {
            return null;
        }
        return "Temporary address " + action + " processed";
    }

    // RPC 2: SDES2 GET CLINIC CANCEL SLOTS
    private VistaRpc.RpcResponse getClinicCancelSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("restoreArray^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String clinicIen = VistaGlobalStore.pieceOf(input, "^", 1);
        if (clinicIen == null || clinicIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("restoreArray^Clinic IEN required"));
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("restoreArray^Invalid clinic IEN"));
        }
        String startDate = VistaGlobalStore.pieceOf(input, "^", 2);
        if (startDate == null || startDate.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("restoreArray^Start date required"));
        }
        List<String> slots = new ArrayList<>();
        String avail = store.get("SC", clinicIen, "S");
        if (avail != null && !avail.isEmpty()) {
            slots.add("restoreArray^" + avail);
        } else {
            slots.add("restoreArray^");
        }
        return VistaRpc.RpcResponse.array(rpc, slots);
    }

    // RPC 3: SDES2 GET RECALL DELETE REASON
    private VistaRpc.RpcResponse getRecallDeleteReason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("DeleteReason^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String codes = store.get("DIC42", "403.56", "203");
        if (codes == null || codes.isEmpty()) {
            codes = "1:FAILURE TO RESPOND;2:MOVED;3:DECEASED;4:DOESN'T WANT VA SERVICES;"
                    + "5:RECEIVED CARE AT ANOTHER VA;6:OTHER;7:APPT SCHEDULED;8:VET SELF-CANCEL;";
        }
        List<String> lines = new ArrayList<>();
        int count = codes.split(";", -1).length - 1;
        for (int i = 1; i <= count; i++) {
            String entry = VistaGlobalStore.pieceOf(codes, ";", i);
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(entry, ":", 1);
            String desc = VistaGlobalStore.pieceOf(entry, ":", 2);
            lines.add("DeleteReason^" + i + "^Code^" + code);
            lines.add("DeleteReason^" + i + "^Description^" + desc);
        }
        if (lines.isEmpty()) {
            lines.add("DeleteReason^");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 4: SDES2 GET VISTA DEVICES
    private VistaRpc.RpcResponse getVistaDevices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("Device^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String lookup = VistaGlobalStore.pieceOf(input, "^", 1);
        if (lookup == null) {
            lookup = "";
        }
        List<String> iens = store.orderIens("DIC4");
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String ien : iens) {
            if (count >= 80) {
                break;
            }
            String name = store.get("DIC4", ien, ".01");
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (!lookup.isEmpty() && !name.toUpperCase().startsWith(lookup.toUpperCase())) {
                continue;
            }
            lines.add("Device^" + ien + "^" + name);
            count++;
        }
        if (lines.isEmpty()) {
            lines.add("Device^");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 5: SDES2 SET APPT CHECKIN
    private VistaRpc.RpcResponse setApptCheckin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("ApptCheckInSteps^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String apptIen = VistaGlobalStore.pieceOf(input, "^", 1);
        if (apptIen == null || apptIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("ApptCheckInSteps^Appointment IEN required"));
        }
        if (!store.exists("SC", apptIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("ApptCheckInSteps^Invalid appointment IEN"));
        }
        String step = VistaGlobalStore.pieceOf(input, "^", 2);
        if (step == null || step.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("ApptCheckInSteps^Check-in step required"));
        }
        return VistaRpc.RpcResponse.single(rpc, "ApptCheckInSteps^" + apptIen + "^" + step);
    }

    // RPC 6: SDES2 SET APPT CHECKOUT
    private VistaRpc.RpcResponse setApptCheckout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String params = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("Checkout^");
            errors.add("Appointment^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String apptIen = VistaGlobalStore.pieceOf(params, "^", 1);
        if (apptIen == null || apptIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc,
                    List.of("Checkout^Appointment IEN required", "Appointment^"));
        }
        if (!store.exists("SC", apptIen)) {
            return VistaRpc.RpcResponse.array(rpc,
                    List.of("Checkout^Invalid appointment IEN", "Appointment^"));
        }
        String checkoutDt = VistaGlobalStore.pieceOf(params, "^", 2);
        if (checkoutDt == null || checkoutDt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc,
                    List.of("Checkout^Checkout date/time required", "Appointment^"));
        }
        String apptData = store.get("SC", apptIen, "0");
        List<String> lines = new ArrayList<>();
        lines.add("Checkout^" + checkoutDt);
        lines.add("Appointment^" + apptIen + "^" + (apptData == null ? "" : apptData));
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 7: SDES2 SET CHECK-IN STEP
    private VistaRpc.RpcResponse setCheckinStep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("CheckInSteps^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String status = VistaGlobalStore.pieceOf(input, "^", 1);
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("CheckInSteps^Status required"));
        }
        String auditId = VistaGlobalStore.pieceOf(context, "^", 2);
        if (auditId == null) {
            auditId = "";
        }
        return VistaRpc.RpcResponse.single(rpc, "CheckInSteps^" + status + "^" + auditId);
    }

    // RPC 8: SDES2 UNBLOCK PBSP SLOTS
    private VistaRpc.RpcResponse unblockPbspSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String unblock = req.arg(1);
        List<String> errors = validateContext(context);
        if (!errors.isEmpty()) {
            errors.add("UnBlockPBSPID^");
            return VistaRpc.RpcResponse.array(rpc, errors);
        }
        String pbspId = VistaGlobalStore.pieceOf(unblock, "^", 1);
        String restoreDt = VistaGlobalStore.pieceOf(unblock, "^", 2);
        if (pbspId == null || pbspId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("UnBlockPBSPID^PBSP ID required"));
        }
        if (restoreDt == null || restoreDt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("UnBlockPBSPID^Restore date/time required"));
        }
        if (!store.exists("SD40961", pbspId)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("UnBlockPBSPID^Invalid PBSP ID"));
        }
        return VistaRpc.RpcResponse.single(rpc, "UnBlockPBSPID^1");
    }

    // Shared context validation (VALCONTEXT^SDES2VALCONTEXT)
    private List<String> validateContext(String context) {
        List<String> errors = new ArrayList<>();
        if (context == null || context.isEmpty()) {
            errors.add("SDCONTEXT^Context required");
            return errors;
        }
        String userDuz = VistaGlobalStore.pieceOf(context, "^", 1);
        if (userDuz == null || userDuz.isEmpty()) {
            errors.add("SDCONTEXT^User DUZ required");
        }
        return errors;
    }
}