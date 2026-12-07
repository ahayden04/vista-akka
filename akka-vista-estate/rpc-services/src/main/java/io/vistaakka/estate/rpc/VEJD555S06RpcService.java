package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S06RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "VEJD TPA GET KIDS STATUS",
            "VEJD TPA SENSITIVE PAT LOG",
            "VEJD XUTIL ADD DATA",
            "VEJD XUTIL GET KEY",
            "VEJD XUTIL MOVE DATA",
            "VEJD XWB RPC TEST",
            "VEJDIC ACCEPT BUFFER ENTRY",
            "VEJDIC ADD BUFFER ENTRY",
            "VEJDIC CANCEL APPOINTMENT LIST",
            "VEJDIC PURGE AUDIT",
            "VEJDIC REJECT BUFFER ENTRY",
            "VEJDSD GET LOCATION",
            "VEJDSD PRIMARY CARE PROV",
            "VEJDVG CONSULT",
            "VEJDVG DELETE CPRS ORDER",
            "VEJDVG LAB PLACE ORDER",
            "VEJDVG RADIOLOGY PLACE ORDER",
            "VEJDVG VALIDSIG",
            "VEJDWPB ADD PROBLEM",
            "VEJDWPB GET SCHED APPTS",
            "VEJDWPB GET VISITS ONLY",
            "VEJDWPB GET VISITS/APPOINTMENT",
            "VEJDWPB LOAD VITALS",
            "VEJDWPB ORWU DEVICE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VEJD TPA GET KIDS STATUS" -> kidsStatus(req, store);
            case "VEJD TPA SENSITIVE PAT LOG" -> sensitiveLog(req, store);
            case "VEJD XUTIL ADD DATA" -> addData(req, store);
            case "VEJD XUTIL GET KEY" -> getKey(req, store);
            case "VEJD XUTIL MOVE DATA" -> moveData(req, store);
            case "VEJD XWB RPC TEST" -> rpcTest(req, store);
            case "VEJDIC ACCEPT BUFFER ENTRY" -> acceptBuffer(req, store);
            case "VEJDIC ADD BUFFER ENTRY" -> addBuffer(req, store);
            case "VEJDIC CANCEL APPOINTMENT LIST" -> cancelAppt(req, store);
            case "VEJDIC PURGE AUDIT" -> purgeAudit(req, store);
            case "VEJDIC REJECT BUFFER ENTRY" -> rejectBuffer(req, store);
            case "VEJDSD GET LOCATION" -> getLocation(req, store);
            case "VEJDSD PRIMARY CARE PROV" -> primaryCareProv(req, store);
            case "VEJDVG CONSULT" -> consult(req, store);
            case "VEJDVG DELETE CPRS ORDER" -> deleteOrder(req, store);
            case "VEJDVG LAB PLACE ORDER" -> labOrder(req, store);
            case "VEJDVG RADIOLOGY PLACE ORDER" -> radOrder(req, store);
            case "VEJDVG VALIDSIG" -> validSig(req, store);
            case "VEJDWPB ADD PROBLEM" -> addProblem(req, store);
            case "VEJDWPB GET SCHED APPTS" -> schedAppts(req, store);
            case "VEJDWPB GET VISITS ONLY" -> visitsOnly(req, store);
            case "VEJDWPB GET VISITS/APPOINTMENT" -> visitsAppt(req, store);
            case "VEJDWPB LOAD VITALS" -> loadVitals(req, store);
            case "VEJDWPB ORWU DEVICE" -> device(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse kidsStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        String dfn = val;
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String sens = store.piece("DPT", dfn, "0", 2);
        if (sens.isEmpty() || "0".equals(sens)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "2");
    }

    private VistaRpc.RpcResponse sensitiveLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String sens = store.piece("DPT", dfn, "0", 2);
        if (sens.isEmpty() || "0".equals(sens)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse addData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String data = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        if (!store.exists("VEJDTMP", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Entry not found!");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data supplied");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getKey(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("VEJDTMP");
        int next = 1;
        for (String i : iens) {
            try {
                int v = Integer.parseInt(i.trim());
                if (v >= next) {
                    next = v + 1;
                }
            } catch (NumberFormatException ignored) {
                // skip non-numeric
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(next));
    }

    private VistaRpc.RpcResponse moveData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String toIen = req.arg(1);
        String mult = req.arg(2);
        String getFrom = req.arg(3);
        if (file.isEmpty() || toIen.isEmpty() || mult.isEmpty() || getFrom.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Input!");
        }
        if (!store.exists("VEJDTMP", getFrom)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Source entry not found!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse rpcTest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vejdn = req.arg(0);
        if (vejdn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^RPC name required"));
        }
        List<String> out = new ArrayList<>();
        out.add("RPC^" + vejdn + "^2");
        out.add("!TEXT");
        out.add("RPC information for " + vejdn);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse acceptBuffer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ibbufda = req.arg(0);
        String dfn = req.arg(1);
        if (ibbufda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INSURANCE BUFFER IEN required");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PATIENT IEN required");
        }
        String status = store.piece("IBBUF", ibbufda, "0", 4);
        if ("A".equals(status) || "R".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1^INSURANCE BUFFER ENTRY PREVIOUSLY PROCESSED");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Accepted");
    }

    private VistaRpc.RpcResponse addBuffer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        String insco = req.arg(2);
        String data = req.arg(3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN required");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Nothing to file");
        }
        String t = type.isEmpty() ? "X" : type;
        if ("X".equals(t) && insco.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Insurance company name required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Buffer entry added");
    }

    private VistaRpc.RpcResponse cancelAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        String flag = req.arg(1);
        if (handle.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Handle^");
        }
        if (!store.exists("XTMP", handle)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^List not found");
        }
        if (!flag.isEmpty() && !"0".equals(flag)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String done = store.piece("XTMP", handle, "0", 2);
        if (!done.isEmpty() && !"0".equals(done)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Processing complete");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse purgeAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vejd = req.arg(0);
        if (vejd.isEmpty() || !vejd.matches("\\d{1,7}")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid purge parameter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse rejectBuffer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ibbufda = req.arg(0);
        if (ibbufda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INSURANCE BUFFER IEN required");
        }
        String status = store.piece("IBBUF", ibbufda, "0", 4);
        if ("A".equals(status) || "R".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1^INSURANCE BUFFER ENTRY PREVIOUSLY PROCESSED");
        }
        String dfn = store.piece("IBBUF", ibbufda, "0", 60);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1^PATIENT IEN MISSING FROM BUFFER ENTRY");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Location value required");
        }
        String ien = val;
        if (!store.exists("SC", ien)) {
            List<String> found = store.searchByNamePrefix("SC", val, 1);
            if (found.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Location not found");
            }
            ien = found.get(0);
        }
        String name = store.piece("SC", ien, "0", 1);
        String code = store.piece("SC", ien, "0", 8);
        String inst = store.piece("SC", ien, "0", 3);
        String div = store.piece("SC", ien, "0", 4);
        String active = store.piece("SC", ien, "0", 2505);
        String act = active.isEmpty() ? "1" : "0";
        String out = ien + "^" + name + "^" + code + "^" + inst + "^" + div + "^" + act;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse primaryCareProv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        String role = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String r = role.isEmpty() ? "1" : role;
        String prov = store.piece("DPT", dfn, "0", "1".equals(r) ? 10 : 11);
        if (prov.isEmpty() || "0".equals(prov)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not found");
        }
        String name = store.piece("VA200", prov, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), prov + "^" + name);
    }

    private VistaRpc.RpcResponse consult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oien = req.arg(2);
        String category = req.arg(7);
        String orl = req.arg(4);
        String urgency = req.arg(3);
        if (oien.isEmpty() || !store.exists("ORD10143", oien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Orderable Item is null or invalid"));
        }
        if (orl.isEmpty() || "0".equals(orl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^LOCATION is NULL or ZERO"));
        }
        if (urgency.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Urgency Code is null"));
        }
        String cat = category.contains("^") ? category.substring(0, category.indexOf('^')) : category;
        if (!"I".equals(cat) && !"O".equals(cat)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("CATEGORY MUST BE 'I' OR 'O'"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Consult order placed"));
    }

    private VistaRpc.RpcResponse deleteOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String ornp = req.arg(1);
        String orl = req.arg(2);
        String es = req.arg(4);
        if (orifn.isEmpty() || "0".equals(orifn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^ORDER NUMBER NOT DEFINED"));
        }
        if (ornp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^No Provider Specified"));
        }
        if (!store.exists("VA200", ornp)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Provider does not exist"));
        }
        if (orl.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^ORDERING LOCATION NOT DEFINED"));
        }
        if (!store.exists("SC", orl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^ORDERING LOCATION NOT FOUND"));
        }
        if (es.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^NO ES code entered"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Order cancelled"));
    }

    private VistaRpc.RpcResponse labOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oien = req.arg(2);
        String orl = req.arg(9);
        String spec = req.arg(7);
        String collect = req.arg(5);
        String urgency = req.arg(4);
        if (oien.isEmpty() || !store.exists("ORD10143", oien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Orderable Item is null or invalid"));
        }
        if (orl.isEmpty() || "0".equals(orl)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("LOCATION is NULL or ZERO"));
        }
        if (spec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("SPECIMEN is NULL"));
        }
        if (collect.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^COLLECT CODE IS NULL"));
        }
        if (urgency.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Urgency Code is null"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Lab order placed"));
    }

    private VistaRpc.RpcResponse radOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cpt = req.arg(2);
        String trans = req.arg(3);
        String urgency = req.arg(4);
        String category = req.arg(5);
        String submit = req.arg(6);
        if (cpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^CPT Code is null"));
        }
        if (trans.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Transport Code is null"));
        }
        if (urgency.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Urgency Code is null"));
        }
        if (category.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Category is null"));
        }
        if (submit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1^Submit Code is null"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Radiology order placed"));
    }

    private VistaRpc.RpcResponse validSig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String sig = req.arg(1);
        if (sig.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no signature passed");
        }
        if (duz.isEmpty() || !store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^invalid signature");
        }
        String stored = store.piece("VA200", duz, "20", 4);
        if (!stored.isEmpty() && stored.equals(sig)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^invalid signature");
    }

    private VistaRpc.RpcResponse addProblem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No problem data supplied");
        }
        String patient = VistaGlobalStore.pieceOf(data, "^", 1);
        String narrative = VistaGlobalStore.pieceOf(data, "^", 2);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PATIENT required");
        }
        if (narrative.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NARRATIVE required");
        }
        if (!store.exists("DPT", patient)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Problem added");
    }

    private VistaRpc.RpcResponse schedAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^DATA required"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient IEN required"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^No appointments found");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse visitsOnly(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient IEN required"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^No visits found");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse visitsAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^DATA required"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient IEN required"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^No visits or appointments found");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse loadVitals(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String single = req.arg(0);
        if (single.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO SSN REQUESTED");
        }
        String ssn = VistaGlobalStore.pieceOf(single, "^", 1);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO SSN REQUESTED");
        }
        List<String> matches = store.searchByNamePrefix("DPT", ssn, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "INCORRECT SSN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "DONE");
    }

    private VistaRpc.RpcResponse device(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ZIS");
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= 20) {
                break;
            }
            String name = store.piece("ZIS", ien, "0", 1);
            if (name.isEmpty()) {
                continue;
            }
            if (!from.isEmpty() && name.compareTo(from) < 0) {
                continue;
            }
            String subtype = store.piece("ZIS", ien, "0", 2);
            if ("0".equals(subtype)) {
                continue;
            }
            String show = name;
            if (!from.isEmpty() && !name.equals(from)) {
                show = from + "  <" + name + ">";
            }
            String loc = store.piece("ZIS", ien, "1", 1);
            String rmar = store.piece("ZIS", ien, "91", 1);
            String plen = store.piece("ZIS", ien, "91", 3);
            out.add(ien + ";" + name + "^" + show + "^" + loc + "^" + rmar + "^" + plen);
            cnt++;
        }
        if (out.isEmpty()) {
            out.add("0^No devices found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}