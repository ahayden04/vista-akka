package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VPR572S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VPR";
    }

    @Override
    public int packageIen() {
        return 572;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VPR DATA VERSION",
                "VPR GET PATIENT DATA JSON",
                "VPR GET CHECKSUM",
                "VPR GET PATIENT DATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "VPR DATA VERSION" -> dataVersion(req, store);
            case "VPR GET PATIENT DATA JSON" -> getPatientDataJson(req, store);
            case "VPR GET CHECKSUM" -> getChecksum(req, store);
            case "VPR GET PATIENT DATA" -> getPatientData(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // VERSION^VPRD -- return current version of data extracts
    // S RET=$$GET^XPAR("ALL","VPR VERSION")
    private VistaRpc.RpcResponse dataVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String version = getXpar(store, "VPR VERSION");
        if (version == null || version.isEmpty()) {
            version = "1.13";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), version);
    }

    // GET^VPRDJ -- return search results as JSON
    private VistaRpc.RpcResponse getPatientDataJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patientId = req.arg(0);
        String domain = req.arg(1);
        if (domain == null || domain.isEmpty()) {
            domain = "all";
        }
        String dfn = resolveDfn(patientId, store);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            String sysName = getXpar(store, "VPR SYSTEM NAME");
            if (sysName == null || sysName.isEmpty()) {
                sysName = "GOLD.VAINNOVATION.US";
            }
            String sysId = getXpar(store, "VPR SYSTEM ID");
            if (sysId == null || sysId.isEmpty()) {
                sysId = "9E5A";
            }
            String dfnShown = dfn.isEmpty() ? "0" : dfn;
            List<String> lines = new ArrayList<>();
            lines.add("{\"apiVersion\":\"1.01\",\"params\":{\"domain\":\"" + sysName
                    + "\",\"systemId\":\"" + sysId + "\"},");
            lines.add("\"error\":{\"message\":\"Patient with dfn '" + dfnShown + "' not found\"}}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String version = getXpar(store, "VPR VERSION");
        if (version == null || version.isEmpty()) {
            version = "1.13";
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"results\":{\"version\":\"" + version + "\",\"domain\":\"" + domain
                + "\",\"patientId\":\"" + dfn + "\",\"total\":0}}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CHECK^VPRDCRC -- return CRC32 checksums of VistA data
    private VistaRpc.RpcResponse getChecksum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String system = req.arg(0);
        String patientId = req.arg(1);
        if (system == null || system.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (patientId == null || patientId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String dfn = resolveDfn(patientId, store);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node = "VPRDCRC " + system + "--" + dfn;
        List<String> lines = new ArrayList<>();
        lines.add(node);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GET^VPRD -- return search results as XML
    private VistaRpc.RpcResponse getPatientData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfnArg = req.arg(0);
        String type = req.arg(1);
        String start = req.arg(2);
        String stop = req.arg(3);
        String max = req.arg(4);
        String id = req.arg(5);

        String dfn = resolveDfn(dfnArg, store);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("<results><error>patient not found</error></results>"));
        }
        if (type == null || type.isEmpty()) {
            type = "all";
        } else {
            type = type.toLowerCase();
        }
        if (start == null || start.isEmpty()) {
            start = "1410102";
        }
        if (stop == null || stop.isEmpty()) {
            stop = "4141015";
        }
        if (max == null || max.isEmpty()) {
            max = "9999";
        }
        if (id == null) {
            id = "";
        }
        if (!stop.contains(".")) {
            stop = stop + ".24";
        }
        if (stop.compareTo(start) < 0) {
            String tmp = start;
            start = stop;
            stop = tmp;
        }

        String version = getXpar(store, "VPR VERSION");
        if (version == null || version.isEmpty()) {
            version = "1.13";
        }
        List<String> lines = new ArrayList<>();
        lines.add("<results version='" + version + "' >");
        for (String tag : type.split(";")) {
            if (tag.isEmpty()) {
                continue;
            }
            lines.add("<" + tag + " total='0' >");
            lines.add("</" + tag + ">");
        }
        lines.add("</results>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // $$GET^XPAR -- retrieve parameter value from ^XTV(8989.51,...) / ^XTV(8989.52,...)
    private String getXpar(VistaGlobalStore store, String paramName) {
        if (paramName == null || paramName.isEmpty()) {
            return null;
        }
        // Find parameter IEN in ^XTV(8989.51,"B",paramName)
        String paramIen = store.get("XTV898951", "B", paramName);
        if (paramIen == null || paramIen.isEmpty()) {
            return null;
        }
        // Instance value: ^XTV(8989.52,"B",paramIen, ...) -- try common instance
        // Fall back to default value stored at ^XTV(8989.51,paramIen,1)
        String val = store.get("XTV898951", paramIen, "1");
        if (val != null && !val.isEmpty()) {
            return val;
        }
        return null;
    }

    private String resolveDfn(String patientId, VistaGlobalStore store) {
        if (patientId == null || patientId.isEmpty()) {
            return "";
        }
        String dfnPart = VistaGlobalStore.pieceOf(patientId, ";", 1);
        String icnPart = VistaGlobalStore.pieceOf(patientId, ";", 2);
        long dfn = parseLong(dfnPart);
        if (dfn >= 1) {
            return Long.toString(dfn);
        }
        long icn = parseLong(icnPart);
        if (icn >= 1) {
            return Long.toString(icn);
        }
        return "";
    }

    private long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}