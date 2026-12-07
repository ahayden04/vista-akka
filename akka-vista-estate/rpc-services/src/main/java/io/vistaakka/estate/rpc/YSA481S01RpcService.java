package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YSA481S01RpcService implements VistaRpcService {

    private static final String ASI_GLOBAL = "YSTX604";

    @Override
    public String packagePrefix() {
        return "YSA";
    }

    @Override
    public int packageIen() {
        return 481;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "YTAPI ASI FACTORS",
                "YSRP ASI ITEM",
                "YSRP ASI NARRATIVE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "NO RPC NAME");
        }
        return switch (rpc) {
            case "YTAPI ASI FACTORS" -> asiFactors(req, store);
            case "YSRP ASI ITEM" -> asiItem(req, store);
            case "YSRP ASI NARRATIVE" -> asiNarrative(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC NOT SUPPORTED");
        };
    }

    private VistaRpc.RpcResponse asiFactors(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO IEN"));
        }
        if (!store.exists(ASI_GLOBAL, ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO IEN"));
        }

        double[] vals = new double[13];
        String[] fields = {
                "10.01", "10.04", "11.09", "11.14", "11.16", "11.165",
                "10.07", "10.22", "10.25", "10.42", "10.05", "10.06", "10.08"
        };
        for (int i = 0; i < fields.length; i++) {
            String raw = store.get(ASI_GLOBAL, ien, fields[i]);
            if (raw == null || raw.isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", fields[i] + " NOT NUMERIC"));
            }
            try {
                vals[i] = Double.parseDouble(raw.trim());
            } catch (NumberFormatException e) {
                return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", fields[i] + " NOT NUMERIC"));
            }
        }

        double alc = factor(vals[0], 8.1, 10.4) + factor(vals[1], 6.2, 9.8)
                + factor(vals[2], 42.1, 98.0) + factor(vals[3], 4.4, 9.1)
                + factor(vals[4], 0.8, 1.4) + factor(vals[5], 0.0, 1.0);
        double drug = factor(vals[6], 0.0, 1.0) + factor(vals[7], 0.0, 1.0)
                + factor(vals[8], 0.0, 1.0) + factor(vals[9], 0.0, 1.0)
                + factor(vals[10], 0.0, 1.0) + factor(vals[11], 0.0, 1.0)
                + factor(vals[12], 0.0, 1.0);

        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("ALCOHOL FACTOR: " + fmt(alc));
        out.add("DRUG FACTOR: " + fmt(drug));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse asiItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO IEN"));
        }
        if (!store.exists(ASI_GLOBAL, ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO SUCH ASI"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("ASI ITEM REPORT");
        out.add("ASI IEN: " + ien);
        String date = store.get(ASI_GLOBAL, ien, "0");
        if (date != null && !date.isEmpty()) {
            out.add("DATE: " + VistaGlobalStore.formatFmDate(date));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse asiNarrative(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO IEN"));
        }
        if (!store.exists(ASI_GLOBAL, ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO SUCH ASI"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("ASI NARRATIVE REPORT");
        out.add("ASI IEN: " + ien);
        String date = store.get(ASI_GLOBAL, ien, "0");
        if (date != null && !date.isEmpty()) {
            out.add("DATE: " + VistaGlobalStore.formatFmDate(date));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static double factor(double value, double min, double max) {
        double range = max - min;
        if (range == 0.0) {
            return 10.0;
        }
        return (((value - min) / range) * 3.0) + 10.0;
    }

    private static String fmt(double d) {
        return String.format(java.util.Locale.ROOT, "%.2f", d);
    }
}