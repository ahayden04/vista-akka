package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S47RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWTIU SAVE DCSUMM CONTEXT",
                "ORWTIU SAVE TIU CONTEXT",
                "ORWTPD ACTDF",
                "ORWTPD DELDFLT",
                "ORWTPD GETDFLT",
                "ORWTPD GETIMG",
                "ORWTPD GETOCM",
                "ORWTPD GETOCMIN",
                "ORWTPD GETOCMOP",
                "ORWTPD GETSETS",
                "ORWTPD PUTOCM",
                "ORWTPD PUTOCMIN",
                "ORWTPD PUTOCMOP",
                "ORWTPD RSDFLT",
                "ORWTPD SUDF",
                "ORWTPD SUINDV",
                "ORWU DEVICE",
                "ORWU VALIDSIG",
                "ORWU16 DEVICE",
                "ORWU16 VALIDSIG",
                "ORWUL FV4DG");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWTIU SAVE DCSUMM CONTEXT" -> saveContext(req, "ORCH CONTEXT SUMMRIES");
            case "ORWTIU SAVE TIU CONTEXT" -> saveContext(req, "ORCH CONTEXT NOTES");
            case "ORWTPD ACTDF" -> actdf(req, store);
            case "ORWTPD DELDFLT" -> deldflt(req);
            case "ORWTPD GETDFLT" -> getdflt(req);
            case "ORWTPD GETIMG" -> getimg(req, store);
            case "ORWTPD GETOCM" -> getOcm(req, "ORCH CONTEXT MEDS");
            case "ORWTPD GETOCMIN" -> getOcm(req, "ORCH CONTEXT MEDS INPAT");
            case "ORWTPD GETOCMOP" -> getOcm(req, "ORCH CONTEXT MEDS OUTPAT NONVA");
            case "ORWTPD GETSETS" -> getsets(req, store);
            case "ORWTPD PUTOCM" -> putOcm(req, "ORCH CONTEXT MEDS");
            case "ORWTPD PUTOCMIN" -> putOcm(req, "ORCH CONTEXT MEDS INPAT");
            case "ORWTPD PUTOCMOP" -> putOcm(req, "ORCH CONTEXT MEDS OUTPAT NONVA");
            case "ORWTPD RSDFLT" -> rsdflt(req);
            case "ORWTPD SUDF" -> sudf(req);
            case "ORWTPD SUINDV" -> suindv(req, store);
            case "ORWU DEVICE" -> device(req, store, true);
            case "ORWU VALIDSIG" -> validsig(req, store);
            case "ORWU16 DEVICE" -> device(req, store, false);
            case "ORWU16 VALIDSIG" -> validsig(req, store);
            case "ORWUL FV4DG" -> fv4dg(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse saveContext(VistaRpc.RpcRequest req, String param) {
        String ctx = req.arg(0);
        if (ctx == null || ctx.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse actdf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10124");
        if (iens == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x0 = store.get("ORD10124", ien, "0");
            if (x0 == null) {
                continue;
            }
            String p8 = VistaGlobalStore.pieceOf(x0, "^", 8);
            String p12 = VistaGlobalStore.pieceOf(x0, "^", 12);
            if ("R".equals(p8) && !"M".equals(p12)) {
                lines.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse deldflt(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getdflt(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse getimg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imgId = null;
        List<String> iens = store.orderIens("ORD10124");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String x0 = store.get("ORD10124", ien, "0");
                if (x0 != null && "ORRP IMAGING".equals(VistaGlobalStore.pieceOf(x0, "^", 1))) {
                    imgId = ien;
                    break;
                }
            }
        }
        if (imgId == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = store.get("ORD10124", imgId, "2");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String beg = VistaGlobalStore.pieceOf(val, "^", 1);
        String end = VistaGlobalStore.pieceOf(val, "^", 2);
        String max = VistaGlobalStore.pieceOf(val, "^", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), beg + "^" + end + "^" + max);
    }

    private VistaRpc.RpcResponse getOcm(VistaRpc.RpcRequest req, String param) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse getsets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10124");
        if (iens == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x0 = store.get("ORD10124", ien, "0");
            if (x0 == null) {
                continue;
            }
            String p12 = VistaGlobalStore.pieceOf(x0, "^", 12);
            if ("M".equals(p12)) {
                continue;
            }
            String cat = VistaGlobalStore.pieceOf(x0, "^", 7);
            String sec = VistaGlobalStore.pieceOf(x0, "^", 8);
            String name = VistaGlobalStore.pieceOf(x0, "^", 1);
            boolean include = "1".equals(cat) || "6".equals(cat) || "ORRP IMAGING".equals(name);
            if (!include) {
                continue;
            }
            String node2 = store.get("ORD10124", ien, "2");
            String p4 = node2 == null ? "" : VistaGlobalStore.pieceOf(node2, "^", 4);
            String p3 = node2 == null ? "" : VistaGlobalStore.pieceOf(node2, "^", 3);
            String label = (p4 != null && !p4.isEmpty()) ? p4 : p3;
            lines.add(ien + "^" + label + " [" + sec + "]^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse putOcm(VistaRpc.RpcRequest req, String param) {
        String val = req.arg(0);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse rsdflt(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse sudf(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse suindv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpts = req.arg(0);
        if (rpts == null || rpts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String[] parts = rpts.split("\\^", -1);
        for (String rptId : parts) {
            if (rptId == null || rptId.isEmpty()) {
                continue;
            }
            String x0 = store.get("ORD10124", rptId, "0");
            if (x0 == null) {
                continue;
            }
            String p1 = VistaGlobalStore.pieceOf(x0, "^", 1);
            String p7 = VistaGlobalStore.pieceOf(x0, "^", 7);
            if ("02345".contains(p7) && !"ORRP IMAGING".equals(p1)) {
                continue;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse device(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean full) {
        List<String> lines = new ArrayList<>();
        String from = req.arg(0);
        if (from == null) {
            from = "";
        }
        List<String> iens = store.orderIens("ZIS1");
        if (iens == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (cnt >= 20) {
                break;
            }
            String x0 = store.get("ZIS1", ien, "0");
            if (x0 == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x0, "^", 1);
            if (from != null && !from.isEmpty() && (name == null || !name.startsWith(from))) {
                continue;
            }
            String subtype = store.get("ZIS1", ien, "SUBTYPE");
            String subtypeIen = subtype == null ? "" : VistaGlobalStore.pieceOf(subtype, "^", 1);
            String subtype0 = subtypeIen.isEmpty() ? null : store.get("ZIS2", subtypeIen, "0");
            if (subtype0 == null || !"P".equals(VistaGlobalStore.pieceOf(subtype0, "^", 1))) {
                continue;
            }
            String p12 = VistaGlobalStore.pieceOf(x0, "^", 12);
            if ("2".equals(p12)) {
                continue;
            }
            String x1 = store.get("ZIS1", ien, "1");
            String x90 = store.get("ZIS1", ien, "90");
            String x91 = store.get("ZIS1", ien, "91");
            String loc = x1 == null ? "" : VistaGlobalStore.pieceOf(x1, "^", 1);
            String rmar = x91 == null ? "" : VistaGlobalStore.pieceOf(x91, "^", 1);
            String plen = x91 == null ? "" : VistaGlobalStore.pieceOf(x91, "^", 3);
            String show = name;
            if (full && from != null && !from.isEmpty() && !from.equals(name)) {
                show = from + "  <" + name + ">";
            }
            lines.add(ien + ";" + name + "^" + show + "^" + loc + "^" + rmar + "^" + plen);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse validsig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sig = req.arg(0);
        if (sig == null || sig.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node20 = store.get("VA200", duz, "20");
        if (node20 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String stored = VistaGlobalStore.pieceOf(node20, "^", 4);
        if (stored != null && stored.equals(sig)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse fv4dg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dgnm = req.arg(0);
        if (dgnm == null || dgnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String key = "ORWDSET " + dgnm;
        String val = null;
        List<String> iens = store.orderIens("ORD10144");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String x0 = store.get("ORD10144", ien, "0");
                if (x0 != null && key.equals(VistaGlobalStore.pieceOf(x0, "^", 1))) {
                    val = ien;
                    break;
                }
            }
        }
        if (val == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node20 = store.get("ORD10144", val, "20");
        String count = node20 == null ? "" : VistaGlobalStore.pieceOf(node20, "^", 4);
        return VistaRpc.RpcResponse.single(req.rpcName(), val + "^" + count);
    }
}