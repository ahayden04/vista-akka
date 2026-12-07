package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VPS574S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VPS";
    }

    @Override
    public int packageIen() {
        return 574;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VPS SAVE CLINICAL SURVEY",
                "VPS STORE VITALS",
                "VPS UPDATE LAST MRAR TIU IEN",
                "VPS WRITE KIOSK PARAMETERS",
                "VPS WRITE MRAR PDO"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VPS SAVE CLINICAL SURVEY" -> saveClinicalSurvey(req, store);
            case "VPS STORE VITALS" -> storeVitals(req, store);
            case "VPS UPDATE LAST MRAR TIU IEN" -> updateLastMrarTiuIen(req, store);
            case "VPS WRITE KIOSK PARAMETERS" -> writeKioskParameters(req, store);
            case "VPS WRITE MRAR PDO" -> writeMrarPdo(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: SAVE^VPSSRVY1
    private VistaRpc.RpcResponse saveClinicalSurvey(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String data = req.arg(1);
        String modflg = req.arg(2);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Patient IEN is required");
        }
        if (!dfn.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid Patient IEN");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Patient not found");
        }
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No survey data supplied");
        }
        String flag = (modflg == null || modflg.isBlank()) ? "0" : modflg.trim();
        if (!flag.equals("0") && !flag.equals("1")) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid MODFLG");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RPC 2: WRITE^VPSVTL02
    private VistaRpc.RpcResponse storeVitals(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String num = req.arg(0);
        String typ = req.arg(1);
        String vtyp = req.arg(2);
        String vval = req.arg(3);
        String dtm = req.arg(4);
        String user = req.arg(5);
        String loc = req.arg(6);
        String qlfs = req.arg(7);
        String oxy = req.arg(8);
        if (num == null || num.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient identifier is required");
        }
        if (typ == null || typ.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient identifier type is required");
        }
        String dfn = resolveDfn(store, typ, num);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient not found");
        }
        if (vtyp == null || vtyp.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Vital type is required");
        }
        if (vval == null || vval.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Vital value is required");
        }
        if (dtm == null || dtm.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Date/Time is required");
        }
        if (user != null && !user.isBlank() && !user.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Invalid user IEN");
        }
        if (loc != null && !loc.isBlank() && !loc.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Invalid location IEN");
        }
        String alert = "";
        if (oxy != null && !oxy.isBlank() && !oxy.contains("^")) {
            alert = "^Abnormal vital value";
        }
        return VistaRpc.RpcResponse.single(rpc, "1" + alert);
    }

    // RPC 3: UPDATE^VPSMRARU
    private VistaRpc.RpcResponse updateLastMrarTiuIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String num = req.arg(0);
        String typ = req.arg(1);
        String tien = req.arg(2);
        if (num == null || num.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient identifier is required");
        }
        if (typ == null || typ.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient identifier type is required");
        }
        String dfn = resolveDfn(store, typ, num);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Patient not found");
        }
        if (tien == null || tien.isBlank() || !tien.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Invalid TIU NOTE IEN");
        }
        String noteDfn = store.piece("TIU8925", tien, "0", 2);
        if (noteDfn == null || noteDfn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0^TIU note not found");
        }
        if (!noteDfn.equals(dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "0^DFN does not match DFN associated with TIU note");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RPC 4: WRITE^VPSPARAM
    private VistaRpc.RpcResponse writeKioskParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String paramTyp = req.arg(0);
        String paramNam = req.arg(1);
        String params = req.arg(2);
        if (paramTyp == null || paramTyp.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Parameter type is required"));
        }
        String t = paramTyp.trim().toUpperCase();
        if (!t.equals("K") && !t.equals("C")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Invalid parameter type"));
        }
        if (paramNam == null || paramNam.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Parameter name is required"));
        }
        if (params == null || params.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^No parameters supplied"));
        }
        List<String> out = new ArrayList<>();
        String[] lines = params.split("\n", -1);
        for (String line : lines) {
            if (line == null || line.isBlank()) {
                continue;
            }
            String fieldName = VistaGlobalStore.pieceOf(line, "^", 1);
            String fieldValue = VistaGlobalStore.pieceOf(line, "^", 2);
            if (fieldName == null || fieldName.isBlank()) {
                out.add(line + "^99^Missing field name");
            } else {
                out.add(fieldName + "^" + (fieldValue == null ? "" : fieldValue) + "^1");
            }
        }
        if (out.isEmpty()) {
            out.add("^0^99^No parameters supplied");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 5: WRITE^VPSMRAR1
    private VistaRpc.RpcResponse writeMrarPdo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String num = req.arg(0);
        String typ = req.arg(1);
        String intfc = req.arg(2);
        String mrar = req.arg(3);
        if (num == null || num.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Patient identifier is required"));
        }
        if (typ == null || typ.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Patient identifier type is required"));
        }
        String dfn = resolveDfn(store, typ, num);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Patient not found"));
        }
        if (intfc == null || intfc.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Interface type is required"));
        }
        String i = intfc.trim().toUpperCase();
        if (!i.equals("S") && !i.equals("P")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^Invalid interface type"));
        }
        if (mrar == null || mrar.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^0^99^No MRAR data supplied"));
        }
        List<String> out = new ArrayList<>();
        String[] lines = mrar.split("\n", -1);
        for (String line : lines) {
            if (line == null || line.isBlank()) {
                continue;
            }
            String fieldName = VistaGlobalStore.pieceOf(line, "^", 1);
            String iens = VistaGlobalStore.pieceOf(line, "^", 2);
            String data = VistaGlobalStore.pieceOf(line, "^", 3);
            if (fieldName == null || fieldName.isBlank()) {
                out.add(line + "^99^Missing field name");
            } else {
                out.add(fieldName + "^" + (iens == null ? "" : iens) + "^"
                        + (data == null ? "" : data) + "^1");
            }
        }
        if (out.isEmpty()) {
            out.add("^0^99^No MRAR data supplied");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String resolveDfn(VistaGlobalStore store, String typ, String num) {
        if (typ == null || num == null) {
            return null;
        }
        String t = typ.trim().toUpperCase();
        String n = num.trim();
        if (n.isEmpty()) {
            return null;
        }
        if (t.equals("DFN")) {
            return n.chars().allMatch(Character::isDigit) && store.exists("DPT", n) ? n : null;
        }
        if (t.equals("SSN")) {
            String digits = n.replace("-", "");
            List<String> iens = store.searchByNamePrefix("DPT", digits, 1);
            if (iens != null && !iens.isEmpty()) {
                return iens.get(0);
            }
            return null;
        }
        if (t.equals("ICN") || t.equals("VIC") || t.equals("CAC")) {
            List<String> iens = store.searchByNamePrefix("DPT", n, 1);
            if (iens != null && !iens.isEmpty()) {
                return iens.get(0);
            }
            return null;
        }
        return null;
    }
}