package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SD (SCHEDULING) package RPC service - ^DIC(9.4) IEN 16.
 * Translates the SDEC / SDWL / SDESCRTWALKIN entrypoints.
 */
public final class SD16S22RpcService implements VistaRpcService {

    private static final String EWL_GLOBAL = "SDWL4093";
    private static final String APPT_REQ_GLOBAL = "SDEC40985";
    private static final String APPT_GLOBAL = "SDEC40984";
    private static final String CONTACT_GLOBAL = "SDEC40986";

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
                "SD W/L NEW ENROLLEE(409.3)",
                "SD WAIT LIST BY DFN",
                "SDEC APPADD",
                "SDEC APPDEL",
                "SDEC APPIDGET",
                "SDEC APPSDGET",
                "SDEC APPSLOTS",
                "SDEC APPTLETR",
                "SDEC APPTYPES",
                "SDEC ARCLOSE",
                "SDEC ARDGET",
                "SDEC ARGET",
                "SDEC ARMRTGET",
                "SDEC ARMRTSET",
                "SDEC AROPEN",
                "SDEC ARPCSET",
                "SDEC ARSET",
                "SDEC AVADD",
                "SDEC AVDEL",
                "SDEC CLINSET",
                "SDEC CONTACT NEW",
                "SDEC CONTACT UPDATE",
                "SDEC CREATE WALKIN APPT JSON",
                "SDEC CURFACG");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SD W/L NEW ENROLLEE(409.3)" -> newEnrollee(req, store);
            case "SD WAIT LIST BY DFN" -> waitListByDfn(req, store);
            case "SDEC APPADD" -> appAdd(req, store);
            case "SDEC APPDEL" -> appDel(req, store);
            case "SDEC APPIDGET" -> appIdGet(req, store);
            case "SDEC APPSDGET" -> appSdGet(req, store);
            case "SDEC APPSLOTS" -> appSlots(req, store);
            case "SDEC APPTLETR" -> apptLetr(req, store);
            case "SDEC APPTYPES" -> apptTypes(req, store);
            case "SDEC ARCLOSE" -> arClose(req, store);
            case "SDEC ARDGET" -> ardGet(req, store);
            case "SDEC ARGET" -> arGet(req, store);
            case "SDEC ARMRTGET" -> armrtGet(req, store);
            case "SDEC ARMRTSET" -> armrtSet(req, store);
            case "SDEC AROPEN" -> arOpen(req, store);
            case "SDEC ARPCSET" -> arpcSet(req, store);
            case "SDEC ARSET" -> arSet(req, store);
            case "SDEC AVADD" -> avAdd(req, store);
            case "SDEC AVDEL" -> avDel(req, store);
            case "SDEC CLINSET" -> clinSet(req, store);
            case "SDEC CONTACT NEW" -> contactNew(req, store);
            case "SDEC CONTACT UPDATE" -> contactUpdate(req, store);
            case "SDEC CREATE WALKIN APPT JSON" -> createWalkin(req, store);
            case "SDEC CURFACG" -> curFacG(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- RPC 1: SD W/L NEW ENROLLEE(409.3) ----
    private VistaRpc.RpcResponse newEnrollee(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME^POINTER");
        for (String ien : store.orderIens(EWL_GLOBAL)) {
            String name = store.get(EWL_GLOBAL, ien, "0");
            String ptr = store.piece(EWL_GLOBAL, ien, "0", 27);
            lines.add(ien + "^" + safe(name) + "^" + safe(ptr));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 2: SD WAIT LIST BY DFN ----
    private VistaRpc.RpcResponse waitListByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^DFN IS NOT DEFINED");
        }
        List<String> lines = new ArrayList<>();
        boolean found = false;
        for (String ien : store.orderIens(EWL_GLOBAL)) {
            String node = store.get(EWL_GLOBAL, ien, "0");
            if (node == null) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.equals(patient)) {
                continue;
            }
            found = true;
            lines.add(buildEwlLine(store, ien, node));
        }
        if (!found) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^PATIENT NOT ON THE EWL");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String buildEwlLine(VistaGlobalStore store, String ien, String node) {
        String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
        String stop = VistaGlobalStore.pieceOf(node, "^", 2);
        String updated = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 3));
        String name = VistaGlobalStore.pieceOf(node, "^", 4);
        String ssn = VistaGlobalStore.pieceOf(node, "^", 5);
        String clinic = VistaGlobalStore.pieceOf(node, "^", 6);
        String origin = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 7));
        String desired = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 8));
        String days = VistaGlobalStore.pieceOf(node, "^", 9);
        String removed = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node, "^", 10));
        String zip = VistaGlobalStore.pieceOf(node, "^", 11);
        String sc = VistaGlobalStore.pieceOf(node, "^", 12);
        String enrollee = VistaGlobalStore.pieceOf(node, "^", 13);
        String priority = VistaGlobalStore.pieceOf(node, "^", 14);
        String clinicId = VistaGlobalStore.pieceOf(node, "^", 15);
        return String.join("^", dfn, stop, updated, name, ssn, clinic, origin, desired,
                days, removed, zip, sc, enrollee, priority, clinicId, ien);
    }

    // ---- RPC 3: SDEC APPADD ----
    private VistaRpc.RpcResponse appAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptType = req.arg(15);
        String ck = VistaGlobalStore.pieceOf(apptType, "|", 1);
        String reqIen = VistaGlobalStore.pieceOf(apptType, "|", 2);
        if (!Set.of("A", "C", "R", "E").contains(ck)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC07 Error: Invalid Appointment Type");
        }
        if (reqIen.isEmpty() || !reqIen.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC07 Error: Invalid Appointment Type");
        }
        String dfn = req.arg(3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC07 Error: Patient DFN required");
        }
        String start = req.arg(1);
        String end = req.arg(2);
        String line = "1^" + dfn + "^" + start + "^" + end + "^" + ck + "^" + reqIen;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020APPOINTMENTID^T00020ERRORID\u001e" + line);
    }

    // ---- RPC 4: SDEC APPDEL ----
    private VistaRpc.RpcResponse appDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptId = req.arg(0);
        if (apptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC08 Error: Appointment ID required");
        }
        String typ = req.arg(1);
        String reason = req.arg(7);
        String line = "1^" + apptId + "^" + typ + "^" + reason;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020APPOINTMENTID^T00020ERRORID\u001e" + line);
    }

    // ---- RPC 5: SDEC APPIDGET ----
    private VistaRpc.RpcResponse appIdGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdId = req.arg(0);
        if (sdId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC55 Error: External ID required");
        }
        for (String ien : store.orderIens(APPT_GLOBAL)) {
            String ext = store.piece(APPT_GLOBAL, ien, "0", 1);
            if (sdId.equals(ext)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "I00020APPOINTMENTID^T00020ERRORID\u001e" + ien + "^" + sdId);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC55 Error: Appointment not found");
    }

    // ---- RPC 6: SDEC APPSDGET ----
    private VistaRpc.RpcResponse appSdGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(6);
        String sdId = req.arg(7);
        List<String> lines = new ArrayList<>();
        lines.add("I00020APPOINTMENTID^T00020DFN^T00020CLINIC^T00020START^T00020STATUS");
        for (String ien : store.orderIens(APPT_GLOBAL)) {
            String node = store.get(APPT_GLOBAL, ien, "0");
            if (node == null) {
                continue;
            }
            String pDfn = VistaGlobalStore.pieceOf(node, "^", 2);
            String pExt = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.isEmpty() && !dfn.equals(pDfn)) {
                continue;
            }
            if (!sdId.isEmpty() && !sdId.equals(pExt)) {
                continue;
            }
            lines.add(ien + "^" + pDfn + "^" + VistaGlobalStore.pieceOf(node, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 5));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 7: SDEC APPSLOTS ----
    private VistaRpc.RpcResponse appSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020SLOT^T00020CLINIC^T00020DATE\u001e1^SDEC57 Error: Clinic required");
        }
        List<String> lines = new ArrayList<>();
        lines.add("I00020SLOT^T00020CLINIC^T00020DATE");
        lines.add("1^" + clinic + "^" + beg + "^" + end);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 8: SDEC APPTLETR ----
    private VistaRpc.RpcResponse apptLetr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptId = req.arg(0);
        String letter = req.arg(1);
        if (apptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC40 Error: Appointment ID required");
        }
        if (!Set.of("NS", "CP", "CC").contains(letter)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020APPOINTMENTID^T00020ERRORID\u001e1^SDEC40 Error: Invalid letter type");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020APPOINTMENTID^T00020ERRORID\u001e1^" + apptId + "^" + letter);
    }

    // ---- RPC 9: SDEC APPTYPES ----
    private VistaRpc.RpcResponse apptTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00020APPTYPEID^T00020NAME^T00020ACTIVE");
        for (String ien : store.orderIens("SDEC4091")) {
            String node = store.get("SDEC4091", ien, "0");
            if (node == null) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!active.isEmpty() && !"1".equals(active)) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + active);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 10: SDEC ARCLOSE ----
    private VistaRpc.RpcResponse arClose(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        String disposition = req.arg(1);
        String user = req.arg(2);
        String dispDt = req.arg(3);
        if (reqIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Request IEN required");
        }
        if (!store.exists(APPT_REQ_GLOBAL, reqIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Request not found");
        }
        String line = "1^" + reqIen + "^" + disposition + "^" + user + "^" + dispDt;
        return VistaRpc.RpcResponse.single(req.rpcName(), line);
    }

    // ---- RPC 11: SDEC ARDGET ----
    private VistaRpc.RpcResponse ardGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00020DISPOSITION^T00020CODE^T00020ACTIVE");
        for (String ien : store.orderIens("SDEC4092")) {
            String node = store.get("SDEC4092", ien, "0");
            if (node == null) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 2));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 12: SDEC ARGET ----
    private VistaRpc.RpcResponse arGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String dfn = req.arg(4);
        List<String> lines = new ArrayList<>();
        lines.add("I00020REQUESTIEN^T00020DFN^T00020STATUS^T00020CLINIC");
        for (String ien : store.orderIens(APPT_REQ_GLOBAL)) {
            if (!arien.isEmpty() && !arien.equals(ien)) {
                continue;
            }
            String node = store.get(APPT_REQ_GLOBAL, ien, "0");
            if (node == null) {
                continue;
            }
            String pDfn = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.isEmpty() && !dfn.equals(pDfn)) {
                continue;
            }
            lines.add(ien + "^" + pDfn + "^" + VistaGlobalStore.pieceOf(node, "^", 5)
                    + "^" + VistaGlobalStore.pieceOf(node, "^", 3));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 13: SDEC ARMRTGET ----
    private VistaRpc.RpcResponse armrtGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        if (arien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020DATE\u001e1^Request IEN required");
        }
        List<String> lines = new ArrayList<>();
        lines.add("I00020REQUESTIEN^T00020DATE");
        String node = store.get(APPT_REQ_GLOBAL, arien, "10");
        if (node != null && !node.isEmpty()) {
            String[] parts = node.split("\\^", -1);
            for (int i = 0; i < parts.length; i++) {
                if (!parts[i].isEmpty()) {
                    lines.add(arien + "^" + VistaGlobalStore.formatFmDate(parts[i]));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 14: SDEC ARMRTSET ----
    private VistaRpc.RpcResponse armrtSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String mrtc = req.arg(1);
        if (arien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request IEN required");
        }
        if (!store.exists(APPT_REQ_GLOBAL, arien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020REQUESTIEN^T00020ERRORID\u001e1^" + arien + "^" + mrtc);
    }

    // ---- RPC 15: SDEC AROPEN ----
    private VistaRpc.RpcResponse arOpen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String arddt = req.arg(1);
        String arapp = req.arg(2);
        if (arien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request IEN required");
        }
        if (!store.exists(APPT_REQ_GLOBAL, arien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020REQUESTIEN^T00020ERRORID\u001e1^" + arien + "^" + arddt + "^" + arapp);
    }

    // ---- RPC 16: SDEC ARPCSET ----
    private VistaRpc.RpcResponse arpcSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inp = req.arg(0);
        String arien = req.arg(1);
        if (arien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request IEN required");
        }
        if (!store.exists(APPT_REQ_GLOBAL, arien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020REQUESTIEN^T00020ERRORID\u001e1^Request not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020REQUESTIEN^T00020ERRORID\u001e1^" + arien + "^" + inp);
    }

    // ---- RPC 17: SDEC ARSET ----
    private VistaRpc.RpcResponse arSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inp = req.arg(0);
        if (inp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Input array required");
        }
        String dfn = VistaGlobalStore.pieceOf(inp, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + dfn);
    }

    // ---- RPC 18: SDEC AVADD ----
    private VistaRpc.RpcResponse avAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        String end = req.arg(1);
        String typId = req.arg(2);
        String res = req.arg(3);
        if (start.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ACCESSBLOCKID^T00020ERRORID\u001e1^SDEC12 Error: Start and End required");
        }
        if (res.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ACCESSBLOCKID^T00020ERRORID\u001e1^SDEC12 Error: Resource required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020ACCESSBLOCKID^T00020ERRORID\u001e1^" + start + "^" + end + "^" + typId + "^" + res);
    }

    // ---- RPC 19: SDEC AVDEL ----
    private VistaRpc.RpcResponse avDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String avId = req.arg(0);
        if (avId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ACCESSBLOCKID^T00020ERRORID\u001e1^SDEC13 Error: Access Block ID required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020ACCESSBLOCKID^T00020ERRORID\u001e1^" + avId);
    }

    // ---- RPC 20: SDEC CLINSET ----
    private VistaRpc.RpcResponse clinSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String noSlot = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020CLINICIEN^T00020NAME^T00020NOSLOT");
        for (String ien : store.orderIens("SC44")) {
            String node = store.get("SC44", ien, "0");
            if (node == null) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!active.isEmpty() && !"1".equals(active)) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + noSlot);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- RPC 21: SDEC CONTACT NEW ----
    private VistaRpc.RpcResponse contactNew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String dtcon = req.arg(5);
        String cont = req.arg(7);
        String dtent = req.arg(11);
        String rien = req.arg(12);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient DFN required");
        }
        if (dtcon.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact date required");
        }
        if (cont.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact type required");
        }
        if (dtent.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Date entered required");
        }
        if (rien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Request IEN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + dfn + "^" + cont + "^" + dtcon);
    }

    // ---- RPC 22: SDEC CONTACT UPDATE ----
    private VistaRpc.RpcResponse contactUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String conDt = req.arg(2);
        String ctype = req.arg(3);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact IEN required");
        }
        if (conDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact date required");
        }
        if (ctype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact type required");
        }
        if (!store.exists(CONTACT_GLOBAL, ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Contact not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ien + "^" + ctype + "^" + conDt);
    }

    // ---- RPC 23: SDEC CREATE WALKIN APPT JSON ----
    private VistaRpc.RpcResponse createWalkin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        String endTm = req.arg(1);
        String dfn = req.arg(2);
        String clinic = req.arg(5);
        String apptType = req.arg(8);
        if (start.isEmpty() || endTm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"error\":\"Appointment start and end required\"}");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"error\":\"Patient DFN required\"}");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"error\":\"Clinic IEN required\"}");
        }
        String json = "{\"appointmentId\":\"\",\"dfn\":\"" + dfn + "\",\"clinic\":\"" + clinic
                + "\",\"start\":\"" + start + "\",\"end\":\"" + endTm
                + "\",\"apptType\":\"" + apptType + "\",\"status\":\"CHECKED IN\"}";
        return VistaRpc.RpcResponse.single(req.rpcName(), json);
    }

    // ---- RPC 24: SDEC CURFACG ----
    private VistaRpc.RpcResponse curFacG(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020DUZ^T00020FACILITY\u001e1^User DUZ required");
        }
        String facility = store.piece("VA200", duz, "0", 1);
        if (facility == null || facility.isEmpty()) {
            facility = store.get("VA200", duz, "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020DUZ^T00020FACILITY\u001e1^" + duz + "^" + safe(facility));
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}