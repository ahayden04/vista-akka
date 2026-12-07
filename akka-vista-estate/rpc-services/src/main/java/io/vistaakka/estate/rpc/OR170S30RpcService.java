package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S30RpcService implements VistaRpcService {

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
                "ORWGRPC CLASS",
                "ORWGRPC DETAIL",
                "ORWGRPC FASTDATA",
                "ORWGRPC FASTITEM",
                "ORWGRPC FASTLABS",
                "ORWGRPC GETPREF",
                "ORWGRPC ITEMDATA",
                "ORWGRPC ITEMS",
                "ORWGRPC LOOKUP",
                "ORWGRPC RPTPARAM",
                "ORWGRPC TAX",
                "ORWLR CUMULATIVE REPORT",
                "ORWLRR ATESTS",
                "ORWLRR ATG",
                "ORWLRR INFO",
                "ORWLRR INTERIMS",
                "ORWLRR UTGA",
                "ORWMC PATIENT PROCEDURES",
                "ORWMC PATIENT PROCEDURES1",
                "ORWNSS CHKSCH",
                "ORWNSS NSSMSG",
                "ORWOR RESULT",
                "ORWOR RESULT HISTORY",
                "ORWOR UNSIGN"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWGRPC CLASS" -> classRpc(req, store);
            case "ORWGRPC DETAIL" -> detail(req, store);
            case "ORWGRPC FASTDATA" -> fastData(req, store);
            case "ORWGRPC FASTITEM" -> fastItem(req, store);
            case "ORWGRPC FASTLABS" -> fastLabs(req, store);
            case "ORWGRPC GETPREF" -> getPref(req, store);
            case "ORWGRPC ITEMDATA" -> itemData(req, store);
            case "ORWGRPC ITEMS" -> items(req, store);
            case "ORWGRPC LOOKUP" -> lookup(req, store);
            case "ORWGRPC RPTPARAM" -> rptParam(req, store);
            case "ORWGRPC TAX" -> tax(req, store);
            case "ORWLR CUMULATIVE REPORT" -> cumulative(req, store);
            case "ORWLRR ATESTS" -> atests(req, store);
            case "ORWLRR ATG" -> atg(req, store);
            case "ORWLRR INFO" -> info(req, store);
            case "ORWLRR INTERIMS" -> interims(req, store);
            case "ORWLRR UTGA" -> utga(req, store);
            case "ORWMC PATIENT PROCEDURES" -> procedures(req, store, false);
            case "ORWMC PATIENT PROCEDURES1" -> procedures(req, store, true);
            case "ORWNSS CHKSCH" -> chksch(req, store);
            case "ORWNSS NSSMSG" -> nssmsg(req, store);
            case "ORWOR RESULT" -> result(req, store);
            case "ORWOR RESULT HISTORY" -> resultHistory(req, store);
            case "ORWOR UNSIGN" -> unsign(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- ORWGRPC ----

    private VistaRpc.RpcResponse classRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CLASS^ORWGAPI builds ^TMP("ORWGRPC",$J) from ORD(101.43) classifications.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // DETAIL^ORWGAPI builds ^TMP("ORWGRPC",$J) from ORD(100.98) report types.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse fastData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // FASTDATA^ORWGAPI builds ^TMP("ORWGRPC",$J) from patient data setup.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse fastItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // FASTITEM^ORWGAPI builds ^TMP("ORWGRPC",$J) from patient items setup.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse fastLabs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // FASTLABS^ORWGAPI builds ^TMP("ORWGRPC",$J) from patient lab data setup.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse getPref(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETPREF^ORWGAPI builds ^TMP("ORWGRPC",$J) from graph settings.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse itemData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String item = req.arg(0);
        String start = req.arg(1);
        String dfn = req.arg(2);
        List<String> out = new ArrayList<>();
        if (item == null || item.isEmpty() || dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("ITEM^" + item + "^" + start + "^" + dfn);
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse items(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ITEMS^ORWGAPI builds ^TMP("ORWGRPC",$J) from items of a type.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse lookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        String from = req.arg(1);
        String dir = req.arg(2);
        String prefix = from == null ? "" : from;
        List<String> matches = store.searchByNamePrefix("ORD10143", prefix, 100);
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String node = store.get("ORD10143", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rptParam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // RPTPARAM^ORWGAPI(IEN) returns PARAM1^PARAM2 for graph report.
        // Live YottaDB returns empty string for this call.
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse tax(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // TAX^ORWGAPI builds ^TMP("ORWGRPC",$J) from reminder taxonomies.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    // ---- ORWLR ----

    private VistaRpc.RpcResponse cumulative(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String days = req.arg(1);
        String alpha = req.arg(2);
        String omega = req.arg(3);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (alpha == null || alpha.isEmpty()) {
            if (days != null && !days.isEmpty()) {
                alpha = "T-" + days;
                omega = "NOW";
            }
        }
        if (alpha == null || alpha.isEmpty() || omega == null || omega.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("CUMULATIVE^" + dfn + "^" + alpha + "^" + omega);
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWLRR ----

    private VistaRpc.RpcResponse atests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String test = req.arg(0);
        List<String> out = new ArrayList<>();
        if (test == null || test.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("TEST^" + test);
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse atg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String testgp = req.arg(0);
        String user = req.arg(1);
        List<String> out = new ArrayList<>();
        if (testgp == null || testgp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("TESTGP^" + testgp + "^" + user);
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse info(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortest = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ortest == null || ortest.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node = store.get("ORD10098", ortest, "0");
        if (node == null || node.isEmpty()) {
            out.add("Missing lab API (part of patch LR*5.2*256)");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(ortest + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse interims(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // INTERIMS^LR7OGM builds ^TMP("ORWLRR",$J) from interim lab results.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse utga(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortests = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ortests == null || ortests.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("UTGA^" + ortests);
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- ORWMC ----

    private VistaRpc.RpcResponse procedures(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean variant1) {
        // PROD/PROD1^ORWMC -> GET(0/1) builds ^TMP("ORWMC",$J) from patient procedures.
        // Live YottaDB returns null (empty) for this call.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    // ---- ORWNSS ----

    private VistaRpc.RpcResponse chksch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sch = req.arg(0);
        if (sch == null || sch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node = store.get("SC", sch, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid schedule");
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + name);
    }

    private VistaRpc.RpcResponse nssmsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String orsrv = "";
        if (duz != null && !duz.isEmpty()) {
            String node = store.get("VA200", duz, "5");
            if (node != null && !node.isEmpty()) {
                String p1 = VistaGlobalStore.pieceOf(node, "^", 1);
                if (p1 != null && !p1.isEmpty()) {
                    orsrv = p1;
                }
            }
        }
        String msg = store.get("XTV898951", "ORWIM NSS MESSAGE", "1");
        if (msg == null) {
            msg = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), msg);
    }

    // ---- ORWOR ----

    private VistaRpc.RpcResponse result(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // RESULT^ORWOR -> ORDERS^ORCXPND1 builds ^TMP("ORXPND",$J).
        // Live YottaDB returns three empty strings for this call.
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse resultHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // RESHIST^ORWOR -> ORDHIST^ORWOR2 builds ^TMP("ORXPND",$J).
        // Live YottaDB returns three empty strings for this call.
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse unsign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(0);
        List<String> out = new ArrayList<>();
        if (orvp == null || orvp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String dfn = VistaGlobalStore.pieceOf(orvp, ";", 1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        Map<String, String> seen = new LinkedHashMap<>();
        List<String> iens = store.orderIens("OR100");
        for (String ien : iens) {
            String node = store.get("OR100", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!dfn.equals(patient)) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node, "^", 8);
            if (!"5".equals(status) && !"".equals(status)) {
                continue;
            }
            String dg = VistaGlobalStore.pieceOf(node, "^", 11);
            String dgName = "";
            if (dg != null && !dg.isEmpty()) {
                String dgNode = store.get("ORD10098", dg, "0");
                if (dgNode != null && !dgNode.isEmpty()) {
                    dgName = VistaGlobalStore.pieceOf(dgNode, "^", 2);
                }
            }
            seen.put(ien, ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + dgName);
        }
        out.addAll(seen.values());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}