package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S24RpcService implements VistaRpcService {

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
                "SDEC PATAPPTD",
                "SDEC PATAPPTH",
                "SDEC PCSGET",
                "SDEC PCST2GET",
                "SDEC PCSTGET",
                "SDEC PREFGET",
                "SDEC PREFGETV",
                "SDEC PREFSET",
                "SDEC PRIV",
                "SDEC PROVALL",
                "SDEC PROVCLIN",
                "SDEC PTINQ",
                "SDEC PTLOOKRS",
                "SDEC PTSET",
                "SDEC RACEGET",
                "SDEC RAISEVNT",
                "SDEC REBKLIST",
                "SDEC REBKNEXT",
                "SDEC VVS DELETE ID",
                "SDEC VVS SAVE ID",
                "SDECAR1 ARGUID",
                "SDECAR3 AREDIT",
                "SDECCAP CAN",
                "SDECCAP GET"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDEC PATAPPTD" -> patApptd(req, store);
            case "SDEC PATAPPTH" -> patAppth(req, store);
            case "SDEC PCSGET" -> pcsGet(req, store);
            case "SDEC PCST2GET" -> pcst2Get(req, store);
            case "SDEC PCSTGET" -> pcstGet(req, store);
            case "SDEC PREFGET" -> prefGet(req, store);
            case "SDEC PREFGETV" -> prefGetV(req, store);
            case "SDEC PREFSET" -> prefSet(req, store);
            case "SDEC PRIV" -> priv(req, store);
            case "SDEC PROVALL" -> provAll(req, store);
            case "SDEC PROVCLIN" -> provClin(req, store);
            case "SDEC PTINQ" -> ptInq(req, store);
            case "SDEC PTLOOKRS" -> ptLookRs(req, store);
            case "SDEC PTSET" -> ptSet(req, store);
            case "SDEC RACEGET" -> raceGet(req, store);
            case "SDEC RAISEVNT" -> raiseVnt(req, store);
            case "SDEC REBKLIST" -> rebkList(req, store);
            case "SDEC REBKNEXT" -> rebkNext(req, store);
            case "SDEC VVS DELETE ID" -> vvsDeleteId(req, store);
            case "SDEC VVS SAVE ID" -> vvsSaveId(req, store);
            case "SDECAR1 ARGUID" -> arGuid(req, store);
            case "SDECAR3 AREDIT" -> arEdit(req, store);
            case "SDECCAP CAN" -> capCan(req, store);
            case "SDECCAP GET" -> capGet(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse patApptd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030NAME^T00030APPT"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030NAME^T00030APPT");
        String name = store.get("DPT", dfn, "0");
        lines.add(dfn + "^" + VistaGlobalStore.pieceOf(name, "^", 1) + "^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patAppth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030NAME^T00030HISTORY"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030NAME^T00030HISTORY");
        String name = store.get("DPT", dfn, "0");
        lines.add(dfn + "^" + VistaGlobalStore.pieceOf(name, "^", 1) + "^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pcsGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String svsp = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030NAME^T00030STOP");
        for (String ien : store.orderIens("SC")) {
            String stop = store.piece("SC", ien, "0", 8);
            if (svsp.isEmpty() || svsp.equals(stop)) {
                String name = store.piece("SC", ien, "0", 1);
                lines.add(ien + "^" + name + "^" + stop);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pcst2Get(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String stop = req.arg(1);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030STOP^T00030SEEN"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030STOP^T00030SEEN");
        lines.add(dfn + "^" + stop + "^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pcstGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cl = req.arg(1);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030CLINIC^T00030SEEN"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030CLINIC^T00030SEEN");
        lines.add(dfn + "^" + cl + "^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse prefGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030PREF^T00030REMARK"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030PREF^T00030REMARK");
        lines.add(dfn + "^^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse prefGetV(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030PREF");
        for (String ien : store.orderIens("SD40961")) {
            String pref = store.piece("SD40961", ien, "0", 1);
            lines.add(ien + "^" + pref);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse prefSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String pref = req.arg(1);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid patient ID.");
        }
        if (pref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Preference required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Preference saved.");
    }

    private VistaRpc.RpcResponse priv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clien = req.arg(0);
        String user = req.arg(1);
        if (clien.isEmpty() || !store.exists("SC", clien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid clinic ID.");
        }
        if (user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid user.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not privileged.");
    }

    private VistaRpc.RpcResponse provAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cl = req.arg(0);
        if (cl.isEmpty() || !store.exists("SC", cl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030IEN^T00030NAME"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030NAME");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse provClin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prv = req.arg(0);
        if (prv.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030IEN^T00030NAME"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030NAME");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptInq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030DFN^T00030NAME"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030NAME");
        String name = store.piece("DPT", dfn, "0", 1);
        lines.add(dfn + "^" + name);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptLookRs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String partial = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("T00030DFN^T00030NAME^T00030DOB");
        List<String> iens = partial.isEmpty()
                ? store.orderIens("DPT")
                : store.searchByNamePrefix("DPT", partial, 50);
        for (String ien : iens) {
            String name = store.piece("DPT", ien, "0", 1);
            String dob = VistaGlobalStore.formatFmDate(store.piece("DPT", ien, "0", 3));
            lines.add(ien + "^" + name + "^" + dob);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient ID required.");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid patient ID.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient demographics updated.");
    }

    private VistaRpc.RpcResponse raceGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030NAME^T00030ABBR");
        for (String ien : store.orderIens("DIC4")) {
            String name = store.piece("DIC4", ien, "0", 1);
            String abbr = store.piece("DIC4", ien, "0", 2);
            lines.add(ien + "^" + name + "^" + abbr);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse raiseVnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String event = req.arg(0);
        if (event.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Event required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Event raised.");
    }

    private VistaRpc.RpcResponse rebkList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030APPTID^T00030DFN^T00030DATE"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030APPTID^T00030DFN^T00030DATE");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse rebkNext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        String res = req.arg(1);
        if (date.isEmpty() || res.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Date and resource required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^No access block found.");
    }

    private VistaRpc.RpcResponse vvsDeleteId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String resource = req.arg(1);
        String appt = req.arg(2);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid patient ID.");
        }
        if (resource.isEmpty() || appt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource and appointment required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Video Visit ID deleted.");
    }

    private VistaRpc.RpcResponse vvsSaveId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String resource = req.arg(1);
        String appt = req.arg(2);
        String vvsid = req.arg(3);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid patient ID.");
        }
        if (resource.isEmpty() || appt.isEmpty() || vvsid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource, appointment and VVS ID required.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Video Visit ID saved.");
    }

    private VistaRpc.RpcResponse arGuid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String guid = req.arg(0);
        if (guid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("T00030IEN^T00030GUID^T00030STATUS"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^T00030GUID^T00030STATUS");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse arEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String ien = req.arg(1);
        if (typ.isEmpty() || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Request type and IEN required.");
        }
        if (!typ.equals("A") && !typ.equals("E") && !typ.equals("R")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid request type.");
        }
        String comment = req.arg(5);
        if (!comment.isEmpty() && comment.length() > 60) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Comment must be 1-60 characters.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^Request updated.");
    }

    private VistaRpc.RpcResponse capCan(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cl = req.arg(1);
        String sdt = req.arg(2);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid patient ID."));
        }
        if (cl.isEmpty() || !store.exists("SC", cl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid clinic ID."));
        }
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid appointment date/time."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^C&P exam tracking cancelled."));
    }

    private VistaRpc.RpcResponse capGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cl = req.arg(1);
        String sdt = req.arg(2);
        String type = req.arg(3);
        String aptype = req.arg(4);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid patient ID."));
        }
        if (cl.isEmpty() || !store.exists("SC", cl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid clinic ID."));
        }
        if (sdt.isEmpty() || type.isEmpty() || aptype.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing required parameters."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030REQIEN^T00030IEN^T00030NAME^T00030DATE^T00030EXISTS_T00250APPT_LINKS");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}