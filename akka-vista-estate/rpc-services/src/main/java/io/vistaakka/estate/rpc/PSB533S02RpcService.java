package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSB533S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSB";
    }

    @Override
    public int packageIen() {
        return 533;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "PSB GETIVPAR",
                "PSB GETORDERTAB",
                "PSB IV ORDER HISTORY",
                "PSB MED LOG LOOKUP",
                "PSB MOB DRUG LIST",
                "PSB PUTIVPAR",
                "PSB SCANMED",
                "PSB USERSAVE",
                "PSB VALIDATE ORDER",
                "PSB DEVICE",
                "PSB INSTRUCTOR",
                "PSB LOCK",
                "PSB MAN SCAN FAILURE",
                "PSB REPORT",
                "PSB SERVER CLOCK VARIANCE",
                "PSB SUBMIT MISSING DOSE",
                "PSB TRANSACTION",
                "PSB UTL XSTATUS SRCH",
                "PSB VALIDATE ESIG",
                "PSB WITNESS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PSB GETIVPAR" -> getIvPar(req, store);
            case "PSB GETORDERTAB" -> getOrderTab(req, store);
            case "PSB IV ORDER HISTORY" -> ivOrderHistory(req, store);
            case "PSB MED LOG LOOKUP" -> medLogLookup(req, store);
            case "PSB MOB DRUG LIST" -> mobDrugList(req, store);
            case "PSB PUTIVPAR" -> putIvPar(req, store);
            case "PSB SCANMED" -> scanMed(req, store);
            case "PSB USERSAVE" -> userSave(req, store);
            case "PSB VALIDATE ORDER" -> validateOrder(req, store);
            case "PSB DEVICE" -> device(req, store);
            case "PSB INSTRUCTOR" -> instructor(req, store);
            case "PSB LOCK" -> lock(req, store);
            case "PSB MAN SCAN FAILURE" -> manScanFailure(req, store);
            case "PSB REPORT" -> report(req, store);
            case "PSB SERVER CLOCK VARIANCE" -> clockVariance(req, store);
            case "PSB SUBMIT MISSING DOSE" -> submitMissingDose(req, store);
            case "PSB TRANSACTION" -> transaction(req, store);
            case "PSB UTL XSTATUS SRCH" -> xstatusSearch(req, store);
            case "PSB VALIDATE ESIG" -> validateEsig(req, store);
            case "PSB WITNESS" -> witness(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getIvPar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        String ivType = req.arg(1);
        String div = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ward.isEmpty()) {
            out.add("-1^Ward is not defined in BCMA IV PARAMETERS file 53.66");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String divKey = div.isEmpty() ? "" : "DIV.`" + div;
        if ("0".equals(ward)) {
            String par = ivType + "^" + divKey + "^" + ivType;
            out.add(par);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("PSB53.66", ward)) {
            out.add("-1^IV PARAMETERS NOT DEFINED FOR WARD");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node = store.get("PSB53.66", ward, "1");
        out.add(node == null ? "" : node);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getOrderTab(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String tab = req.arg(1);
        String dt = req.arg(2);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty()) {
            out.add("-1^Patient not defined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String deceased = store.get("DPT", dfn, ".35");
        if (deceased != null && !deceased.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String now = dt.isEmpty() ? VistaGlobalStore.formatFmDate("") : dt;
        out.add("0^" + tab + "^" + now);
        List<String> orders = store.orderIens("OR100");
        int cnt = 0;
        for (String ord : orders) {
            String ordDfn = store.piece("OR100", ord, "0", 2);
            if (dfn.equals(ordDfn)) {
                cnt++;
                out.add(ord + "^" + store.piece("OR100", ord, "0", 1));
            }
        }
        out.set(0, cnt + "^" + tab + "^" + now);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ivOrderHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ord = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty() || ord.isEmpty()) {
            out.add("-1^No History On File");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> bags = store.orderIens("PSB53.79");
        int cnt = 0;
        for (String bag : bags) {
            String bagDfn = store.piece("PSB53.79", bag, "0", 2);
            if (!dfn.equals(bagDfn)) {
                continue;
            }
            cnt++;
            out.add(ord + "^" + bag + "^" + store.piece("PSB53.79", bag, "0", 6)
                    + "^" + store.piece("PSB53.79", bag, "0", 9));
        }
        if (cnt == 0) {
            out.add("-1^No History On File");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse medLogLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rec = req.arg(0);
        String mode = VistaGlobalStore.pieceOf(rec, "^", 1);
        if (mode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid lookup mode");
        }
        String ien = VistaGlobalStore.pieceOf(rec, "^", 2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record specified");
        }
        String val = store.get("PSB53.79", ien, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    private VistaRpc.RpcResponse mobDrugList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String scan = req.arg(0);
        String otyp = req.arg(1);
        List<String> out = new ArrayList<>();
        if (scan.isEmpty()) {
            out.add("-1^No scan value");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String drug = scan.length() > 31 ? scan.substring(0, 31) : scan;
        drug = drug.toUpperCase();
        if (!store.exists("DIC50", drug)) {
            out.add("-1^Drug not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = store.piece("DIC50", drug, "0", 1);
        out.add("DD^" + drug + "^" + name + "^" + otyp);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse putIvPar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        String pars = req.arg(1);
        String div = req.arg(2);
        List<String> out = new ArrayList<>();
        if (div.isEmpty()) {
            out.add("-1^Division IEN required for ward" + ward);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (ward.isEmpty() || pars.isEmpty()) {
            out.add("-1^Ward and parameters required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String wardName = VistaGlobalStore.pieceOf(ward, "^", 1);
        if ("ALL".equals(wardName)) {
            out.add("1^Parameters Saved");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("PSB53.66", wardName)) {
            out.add("-1^Data NOT filed - invalid Division IEN");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Parameters Saved");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse scanMed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String scan = req.arg(0);
        String tab = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("-1^Invalid Medication Lookup");
        if (scan.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String val = scan.length() > 40 ? scan.substring(0, 40) : scan;
        if (!store.exists("DIC50", val)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = store.piece("DIC50", val, "0", 1);
        out.set(0, "DD^" + val + "^" + name);
        if ("UDTAB".equals(tab)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String win = req.arg(0);
        String vdl = req.arg(1);
        if (win.isEmpty() && vdl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^FAILED - Parameters Save");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Parameters Saved");
    }

    private VistaRpc.RpcResponse validateOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ien = req.arg(1);
        String type = req.arg(2);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty() || ien.isEmpty()) {
            out.add("-1^***Unable to determine administration");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ord = ien + type;
        String status = store.get("OR100", ord, "0");
        if (status == null || status.isEmpty()) {
            out.add("-1^***Unable to determine administration");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^Okay to administer");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse device(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        List<String> out = new ArrayList<>();
        List<String> devices = store.orderIens("XTV898951");
        int cnt = 0;
        for (String dev : devices) {
            if (cnt >= 20) {
                break;
            }
            String name = store.piece("XTV898951", dev, "0", 1);
            if (from.isEmpty() || name.startsWith(from)) {
                cnt++;
                out.add(dev + ";" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse instructor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String acc = req.arg(0);
        String ver = req.arg(1);
        if (acc.isEmpty() || ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Instructor Sign-On");
        }
        String ien = store.get("XTV898951", acc, "0");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Instructor Sign-On");
        }
        String name = store.piece("XTV898951", acc, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), acc + "^" + name);
    }

    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Locking no longer used");
    }

    private VistaRpc.RpcResponse manScanFailure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to Scan documentation NOT successful!");
        }
        String dfn = VistaGlobalStore.pieceOf(param, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to Scan documentation NOT successful!");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Documentation Filed");
    }

    private VistaRpc.RpcResponse report(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String dfn = req.arg(1);
        List<String> out = new ArrayList<>();
        if (type.isEmpty()) {
            out.add("-1^Error: Report type required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (dfn.isEmpty()) {
            out.add("-1^Error: Patient not defined");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Report generated for " + type);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse clockVariance(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No client time supplied");
        }
        String variance = store.get("DIC4", "PSB SERVER CLOCK VARIANCE", "0");
        if (variance == null || variance.isEmpty()) {
            variance = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + variance);
    }

    private VistaRpc.RpcResponse submitMissingDose(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String drug = req.arg(1);
        String dose = req.arg(2);
        if (dfn.isEmpty() || drug.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to create missing dose request");
        }
        String ien = store.get("PSRX", dfn, "0");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to create missing dose request");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing Dose Request Submitted");
    }

    private VistaRpc.RpcResponse transaction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hdr = req.arg(0);
        String rec = req.arg(1);
        if (hdr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No header supplied");
        }
        String ien = VistaGlobalStore.pieceOf(hdr, "^", 1);
        String tran = VistaGlobalStore.pieceOf(hdr, "^", 2);
        if (ien.isEmpty() || tran.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid transaction header");
        }
        if (rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No record data supplied");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Data Filed");
    }

    private VistaRpc.RpcResponse xstatusSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(params, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ERROR - MISSING PARAMETER (DFN REQ.)");
        }
        String on = VistaGlobalStore.pieceOf(params, "^", 2);
        List<String> out = new ArrayList<>();
        out.add("0^None found");
        if (!on.isEmpty()) {
            String status = store.get("OR100", on, "0");
            if (status != null && !status.isEmpty()) {
                out.set(0, "1^" + status);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validateEsig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String esig = req.arg(0);
        if (esig.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Must Supply ESig");
        }
        String stored = store.get("XTV898951", req.duz(), "20.4");
        if (stored == null || stored.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid ESig");
        }
        if (stored.equals(esig)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^ESig Verified");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid ESig");
    }

    private VistaRpc.RpcResponse witness(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String acc = req.arg(0);
        String ver = req.arg(1);
        if (acc.isEmpty() || ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Witness sign-on");
        }
        String ien = store.get("XTV898951", acc, "0");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Witness sign-on");
        }
        if (acc.equals(req.duz())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Cannot Witness for yourself");
        }
        String name = store.piece("XTV898951", acc, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), acc + "^" + name);
    }
}