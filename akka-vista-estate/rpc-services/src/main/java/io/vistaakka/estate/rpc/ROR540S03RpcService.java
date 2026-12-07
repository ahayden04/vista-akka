package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ROR540S03RpcService implements VistaRpcService {

    private static final String PKG = "ROR";

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return 540;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ROR UPDATE LOCAL FIELDS",
                "ROR UPDATE LOCAL LAB TESTS",
                "RORHEPC PATIENT LOAD",
                "RORHEPC PATIENT SAVE",
                "RORICR CDC CANCEL",
                "RORICR CDC LOAD",
                "RORICR CDC SAVE",
                "RORICR PATIENT LOAD",
                "RORICR PATIENT SAVE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ROR UPDATE LOCAL FIELDS" -> updateLocalFields(req, store);
            case "ROR UPDATE LOCAL LAB TESTS" -> updateLocalLabTests(req, store);
            case "RORHEPC PATIENT LOAD" -> hepcPatientLoad(req, store);
            case "RORHEPC PATIENT SAVE" -> hepcPatientSave(req, store);
            case "RORICR CDC CANCEL" -> icrCdcCancel(req, store);
            case "RORICR CDC LOAD" -> icrCdcLoad(req, store);
            case "RORICR CDC SAVE" -> icrCdcSave(req, store);
            case "RORICR PATIENT LOAD" -> icrPatientLoad(req, store);
            case "RORICR PATIENT SAVE" -> icrPatientSave(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by ROR540S03");
        };
    }

    // ---- helpers ---------------------------------------------------------

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Long.parseLong(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String paramError(String name, String val) {
        return "-88^Invalid parameter " + name + " (" + (val == null ? "" : val) + ")";
    }

    private static String prrien(String patientIen, String regIen, VistaGlobalStore store) {
        // Approximate PRRIEN^RORUTL01: locate registry record IEN for patient.
        if (!isPositive(patientIen) || !isPositive(regIen)) {
            return "0";
        }
        String key = patientIen + "^" + regIen;
        if (store.exists("ROR100", key)) {
            return key;
        }
        // Fallback: scan registry records for matching patient
        for (String ien : store.orderIens("ROR100")) {
            String p = store.piece("ROR100", ien, "0", 1);
            String r = store.piece("ROR100", ien, "0", 2);
            if (patientIen.equals(p) && regIen.equals(r)) {
                return ien;
            }
        }
        return "0";
    }

    private static List<String> splitLines(String data) {
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            return out;
        }
        for (String line : data.split("\n", -1)) {
            out.add(line);
        }
        return out;
    }

    // ---- RPC 1: ROR UPDATE LOCAL FIELDS ---------------------------------

    private VistaRpc.RpcResponse updateLocalFields(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String cancel = req.arg(1);
        String lflst = req.arg(2);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        boolean doCancel = "1".equals(cancel);
        if (!doCancel) {
            List<String> lines = splitLines(lflst);
            int ecnt = 0;
            for (String line : lines) {
                if (line == null || line.isEmpty()) {
                    continue;
                }
                String ien = VistaGlobalStore.pieceOf(line, "^", 1);
                if (isPositive(ien)) {
                    ecnt++;
                }
            }
            results.add("ECNT=" + ecnt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 2: ROR UPDATE LOCAL LAB TESTS ------------------------------

    private VistaRpc.RpcResponse updateLocalLabTests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String ltlst = req.arg(1);
        String group = req.arg(2);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        int ecnt = 0;
        for (String line : splitLines(ltlst)) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String ien = VistaGlobalStore.pieceOf(line, "^", 1);
            if (isPositive(ien)) {
                ecnt++;
            }
        }
        results.add("ECNT=" + ecnt);
        if (isPositive(group)) {
            results.add("GROUP=" + group.trim());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 3: RORHEPC PATIENT LOAD ------------------------------------

    private VistaRpc.RpcResponse hepcPatientLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String lock = req.arg(2);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PATIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        String iens = prrien(patIen, regIen, store);
        if (isPositive(iens)) {
            results.add("IENS=" + iens);
            if ("1".equals(lock)) {
                results.add("LOCKED=1");
            }
        }
        String name = store.get("DPT", patIen.trim(), "0");
        if (name != null && !name.isEmpty()) {
            results.add("NAME=" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 4: RORHEPC PATIENT SAVE ------------------------------------

    private VistaRpc.RpcResponse hepcPatientSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String data = req.arg(2);
        String cancel = req.arg(3);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PTIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        if ("1".equals(cancel)) {
            results.add("CANCELLED=1");
            return VistaRpc.RpcResponse.array(req.rpcName(), results);
        }
        String iens = prrien(patIen, regIen, store);
        if (isPositive(iens)) {
            results.add("IENS=" + iens);
        }
        int fields = 0;
        for (String line : splitLines(data)) {
            if (line != null && !line.isEmpty()) {
                fields++;
            }
        }
        results.add("FIELDS=" + fields);
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 5: RORICR CDC CANCEL ---------------------------------------

    private VistaRpc.RpcResponse icrCdcCancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PATIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        String iens = prrien(patIen, regIen, store);
        if (isPositive(iens)) {
            results.add("UNLOCKED=" + iens);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 6: RORICR CDC LOAD -----------------------------------------

    private VistaRpc.RpcResponse icrCdcLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String lock = req.arg(2);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PATIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        String name = store.get("DPT", patIen.trim(), "0");
        if (name != null && !name.isEmpty()) {
            results.add("NAME=" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        String ien = prrien(patIen, regIen, store);
        if (isPositive(ien)) {
            results.add("IEN=" + ien);
            if ("1".equals(lock)) {
                results.add("LOCKED=1");
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 7: RORICR CDC SAVE -----------------------------------------

    private VistaRpc.RpcResponse icrCdcSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String data = req.arg(2);
        String flags = req.arg(3);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PATIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        String ien = prrien(patIen, regIen, store);
        if (isPositive(ien)) {
            results.add("IEN=" + ien);
        }
        int segs = 0;
        for (String line : splitLines(data)) {
            if (line != null && !line.isEmpty()) {
                segs++;
            }
        }
        results.add("SEGMENTS=" + segs);
        if (flags != null && !flags.isEmpty()) {
            results.add("FLAGS=" + flags.trim().toUpperCase());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 8: RORICR PATIENT LOAD -------------------------------------

    private VistaRpc.RpcResponse icrPatientLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String lock = req.arg(2);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PATIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        String iens = prrien(patIen, regIen, store);
        if (isPositive(iens)) {
            results.add("IENS=" + iens);
            if ("1".equals(lock)) {
                results.add("LOCKED=1");
            }
        }
        String name = store.get("DPT", patIen.trim(), "0");
        if (name != null && !name.isEmpty()) {
            results.add("NAME=" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }

    // ---- RPC 9: RORICR PATIENT SAVE -------------------------------------

    private VistaRpc.RpcResponse icrPatientSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regIen = req.arg(0);
        String patIen = req.arg(1);
        String data = req.arg(2);
        String cancel = req.arg(3);
        if (!isPositive(regIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("REGIEN", regIen)));
        }
        if (!isPositive(patIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(paramError("PTIEN", patIen)));
        }
        List<String> results = new ArrayList<>();
        results.add("0");
        if ("1".equals(cancel)) {
            results.add("CANCELLED=1");
            return VistaRpc.RpcResponse.array(req.rpcName(), results);
        }
        String iens = prrien(patIen, regIen, store);
        if (isPositive(iens)) {
            results.add("IENS=" + iens);
        }
        int fields = 0;
        for (String line : splitLines(data)) {
            if (line != null && !line.isEmpty()) {
                fields++;
            }
        }
        results.add("FIELDS=" + fields);
        return VistaRpc.RpcResponse.array(req.rpcName(), results);
    }
}