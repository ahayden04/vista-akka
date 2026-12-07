package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S45RpcService implements VistaRpcService {

    private static final String ORDERS = "OR100";
    private static final String ORDER_ACTIONS = "ORD10098";
    private static final String ORDER_REASONS = "ORD10143";
    private static final String ORDER_DIALOGS = "ORD10141";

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
                "ORWDX DISMSG",
                "ORWDX LOCK",
                "ORWDX LOCK ORDER",
                "ORWDX SAVE",
                "ORWDX SEND",
                "ORWDX SENDED",
                "ORWDX UNLKOTH",
                "ORWDX UNLOCK",
                "ORWDX UNLOCK ORDER",
                "ORWDXA ALERT",
                "ORWDXA DC",
                "ORWDXA DCREASON",
                "ORWDXA FLAG",
                "ORWDXA VERIFY",
                "ORWDXA WCPUT",
                "ORWDXA1 FLAGCOM",
                "ORWDXR CANRN",
                "ORWDXR GETPKG",
                "ORWDXR GTORITM",
                "ORWDXR ISCPLX",
                "ORWDXR ISNOW",
                "ORWDXR ISREL",
                "ORWDXR ORCPLX",
                "ORWDXR RENEW");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDX DISMSG" -> dismsg(req, store);
            case "ORWDX LOCK" -> lock(req);
            case "ORWDX LOCK ORDER" -> lockOrder(req);
            case "ORWDX SAVE" -> save(req);
            case "ORWDX SEND" -> send(req);
            case "ORWDX SENDED" -> sended(req);
            case "ORWDX UNLKOTH" -> unlkoth(req);
            case "ORWDX UNLOCK" -> unlock(req);
            case "ORWDX UNLOCK ORDER" -> unlockOrder(req);
            case "ORWDXA ALERT" -> alert(req, store);
            case "ORWDXA DC" -> dc(req, store);
            case "ORWDXA DCREASON" -> dcreason(req, store);
            case "ORWDXA FLAG" -> flag(req, store);
            case "ORWDXA VERIFY" -> verify(req, store);
            case "ORWDXA WCPUT" -> wcput(req);
            case "ORWDXA1 FLAGCOM" -> flagcom(req, store);
            case "ORWDXR CANRN" -> canrn(req, store);
            case "ORWDXR GETPKG" -> getpkg(req, store);
            case "ORWDXR GTORITM" -> gtoritm(req, store);
            case "ORWDXR ISCPLX" -> iscplx(req, store);
            case "ORWDXR ISNOW" -> isnow(req, store);
            case "ORWDXR ISREL" -> isrel(req, store);
            case "ORWDXR ORCPLX" -> orcplx(req, store);
            case "ORWDXR RENEW" -> renew(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORWDX DISMSG - disabled message for ordering dialog
    private VistaRpc.RpcResponse dismsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX DISMSG", "");
        }
        String val = store.piece(ORDER_DIALOGS, ien.trim(), "0", 3);
        return VistaRpc.RpcResponse.single("ORWDX DISMSG", val == null ? "" : val);
    }

    // ORWDX LOCK - attempt to lock patient for ordering
    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX LOCK", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX LOCK", "1");
    }

    // ORWDX LOCK ORDER - attempt to lock a specific order
    private VistaRpc.RpcResponse lockOrder(VistaRpc.RpcRequest req) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX LOCK ORDER", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX LOCK ORDER", "1");
    }

    // ORWDX SAVE - save the order
    private VistaRpc.RpcResponse save(VistaRpc.RpcRequest req) {
        String orvp = req.arg(0);
        if (orvp == null || orvp.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDX SAVE", List.of("0^Patient not specified"));
        }
        return VistaRpc.RpcResponse.array("ORWDX SAVE", List.of("1^Order saved"));
    }

    // ORWDX SEND - sign a list of orders
    private VistaRpc.RpcResponse send(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDX SEND", List.of("0^Patient not specified"));
        }
        return VistaRpc.RpcResponse.array("ORWDX SEND", List.of("1^Orders signed"));
    }

    // ORWDX SENDED - release EDOs to service
    private VistaRpc.RpcResponse sended(VistaRpc.RpcRequest req) {
        String iens = req.arg(0);
        if (iens == null || iens.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDX SENDED", List.of());
        }
        return VistaRpc.RpcResponse.array("ORWDX SENDED", List.of("1^Released"));
    }

    // ORWDX UNLKOTH - unlock patient not by this session
    private VistaRpc.RpcResponse unlkoth(VistaRpc.RpcRequest req) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX UNLKOTH", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX UNLKOTH", "1");
    }

    // ORWDX UNLOCK - unlock patient for ordering
    private VistaRpc.RpcResponse unlock(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX UNLOCK", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX UNLOCK", "1");
    }

    // ORWDX UNLOCK ORDER - unlock a specific order
    private VistaRpc.RpcResponse unlockOrder(VistaRpc.RpcRequest req) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDX UNLOCK ORDER", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX UNLOCK ORDER", "1");
    }

    // ORWDXA ALERT - set order to send alert when resulted
    private VistaRpc.RpcResponse alert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        String orduz = req.arg(1);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXA ALERT", "0");
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXA ALERT", "0");
        }
        String user = (orduz == null || orduz.isBlank()) ? req.duz() : orduz;
        if (user == null || user.isBlank()) {
            user = "0";
        }
        return VistaRpc.RpcResponse.single("ORWDXA ALERT", "1");
    }

    // ORWDXA DC - discontinue/cancel/delete an order
    private VistaRpc.RpcResponse dc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXA DC", List.of());
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXA DC", List.of("0^Order not found"));
        }
        String status = store.piece(ORDERS, orderIen, "3", 3);
        if ("10".equals(status) || "11".equals(status)) {
            return VistaRpc.RpcResponse.array("ORWDXA DC", List.of("1^Order deleted"));
        }
        return VistaRpc.RpcResponse.array("ORWDXA DC", List.of("1^Order discontinued"));
    }

    // ORWDXA DCREASON - list valid discontinuation reasons
    private VistaRpc.RpcResponse dcreason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens(ORDER_REASONS);
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isBlank()) {
                    continue;
                }
                String name = store.piece(ORDER_REASONS, ien, "0", 1);
                if (name != null && !name.isBlank()) {
                    lines.add(ien + "^" + name);
                }
            }
        }
        return VistaRpc.RpcResponse.array("ORWDXA DCREASON", lines);
    }

    // ORWDXA FLAG - flag an existing order
    private VistaRpc.RpcResponse flag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXA FLAG", List.of("0^Order not specified"));
        }
        String orderIen = firstPiece(orifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXA FLAG", List.of("0^No such order"));
        }
        return VistaRpc.RpcResponse.array("ORWDXA FLAG", List.of("1^Order flagged"));
    }

    // ORWDXA VERIFY - verify an order
    private VistaRpc.RpcResponse verify(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXA VERIFY", List.of());
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXA VERIFY", List.of("0^Order not found"));
        }
        return VistaRpc.RpcResponse.array("ORWDXA VERIFY", List.of("1^Order verified"));
    }

    // ORWDXA WCPUT - set ward comments for an order
    private VistaRpc.RpcResponse wcput(VistaRpc.RpcRequest req) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXA WCPUT", "Order not specified");
        }
        return VistaRpc.RpcResponse.single("ORWDXA WCPUT", "");
    }

    // ORWDXA1 FLAGCOM - add comments to a flagged order
    private VistaRpc.RpcResponse flagcom(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String orcom = req.arg(1);
        if (orcom == null || orcom.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXA1 FLAGCOM", List.of("0^Comments required, no action taken."));
        }
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXA1 FLAGCOM", List.of("0^No such order, no action taken."));
        }
        String orderIen = firstPiece(orifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXA1 FLAGCOM", List.of("0^No such order, no action taken."));
        }
        return VistaRpc.RpcResponse.array("ORWDXA1 FLAGCOM", List.of("1^Comment added"));
    }

    // ORWDXR CANRN - check conjunction for renew
    private VistaRpc.RpcResponse canrn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR CANRN", "0");
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR CANRN", "0");
        }
        String pkg = store.piece(ORDERS, orderIen, "0", 14);
        if (pkg == null || pkg.isBlank() || !"PS".equals(pkg.trim())) {
            return VistaRpc.RpcResponse.single("ORWDXR CANRN", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDXR CANRN", "1");
    }

    // ORWDXR GETPKG - get package for an order
    private VistaRpc.RpcResponse getpkg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn == null || ifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR GETPKG", "");
        }
        String orderIen = firstPiece(ifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR GETPKG", "");
        }
        String pkgId = store.piece(ORDERS, orderIen, "0", 14);
        if (pkgId == null || pkgId.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR GETPKG", "");
        }
        String ns = store.piece("DIC4", pkgId.trim(), "0", 2);
        return VistaRpc.RpcResponse.single("ORWDXR GETPKG", ns == null ? "" : ns);
    }

    // ORWDXR GTORITM - get back the orderable item IEN
    private VistaRpc.RpcResponse gtoritm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR GTORITM", "");
        }
        String orderIen = firstPiece(orifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR GTORITM", "");
        }
        String val = store.piece(ORDERS, orderIen, "0", 8);
        return VistaRpc.RpcResponse.single("ORWDXR GTORITM", val == null ? "" : val);
    }

    // ORWDXR ISCPLX - is complex order
    private VistaRpc.RpcResponse iscplx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "0");
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "0");
        }
        String pkg = store.piece(ORDERS, orderIen, "0", 14);
        if (pkg == null || pkg.isBlank() || !"PS".equals(pkg.trim())) {
            return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "0");
        }
        String numChds = store.piece(ORDERS, orderIen, "2", 4);
        int count = parseIntSafe(numChds);
        if (count > 2) {
            return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "1");
        }
        if (count == 2) {
            return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "1");
        }
        return VistaRpc.RpcResponse.single("ORWDXR ISCPLX", "0");
    }

    // ORWDXR ISNOW - is first time now order
    private VistaRpc.RpcResponse isnow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR ISNOW", "0");
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR ISNOW", "0");
        }
        String sch = store.get(ORDERS, orderIen, "4.5");
        if (sch != null && sch.contains("NOW")) {
            return VistaRpc.RpcResponse.single("ORWDXR ISNOW", "1");
        }
        return VistaRpc.RpcResponse.single("ORWDXR ISNOW", "0");
    }

    // ORWDXR ISREL - return true if order has been released
    private VistaRpc.RpcResponse isrel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.single("ORWDXR ISREL", "0");
        }
        String orderIen = firstPiece(orifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.single("ORWDXR ISREL", "0");
        }
        String sts = store.piece(ORDERS, orderIen, "3", 3);
        if ("10".equals(sts) || "11".equals(sts)) {
            return VistaRpc.RpcResponse.single("ORWDXR ISREL", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDXR ISREL", "1");
    }

    // ORWDXR ORCPLX - return children orders of the complex order
    private VistaRpc.RpcResponse orcplx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid == null || orid.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXR ORCPLX", List.of());
        }
        String orderIen = firstPiece(orid, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXR ORCPLX", List.of());
        }
        String pkg = store.piece(ORDERS, orderIen, "0", 14);
        if (pkg == null || pkg.isBlank() || !"PS".equals(pkg.trim())) {
            return VistaRpc.RpcResponse.array("ORWDXR ORCPLX", List.of());
        }
        String chldcnt = store.piece(ORDERS, orderIen, "2", 4);
        if (parseIntSafe(chldcnt) <= 0) {
            return VistaRpc.RpcResponse.array("ORWDXR ORCPLX", List.of());
        }
        List<String> lines = new ArrayList<>();
        String childNode = store.get(ORDERS, orderIen, "2");
        if (childNode != null && !childNode.isBlank()) {
            String[] parts = childNode.split("\\^", -1);
            for (String part : parts) {
                if (part == null || part.isBlank()) {
                    continue;
                }
                String childIen = part.trim();
                if (!store.exists(ORDERS, childIen)) {
                    continue;
                }
                String lact = store.piece(ORDERS, childIen, "3", 7);
                if (lact == null || lact.isBlank()) {
                    lact = "0";
                }
                lines.add(childIen + ";" + lact);
            }
        }
        return VistaRpc.RpcResponse.array("ORWDXR ORCPLX", lines);
    }

    // ORWDXR RENEW - renew an existing order
    private VistaRpc.RpcResponse renew(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isBlank()) {
            return VistaRpc.RpcResponse.array("ORWDXR RENEW", List.of("0^Order not specified"));
        }
        String orderIen = firstPiece(orifn, ";");
        if (!store.exists(ORDERS, orderIen)) {
            return VistaRpc.RpcResponse.array("ORWDXR RENEW", List.of("0^Order not found"));
        }
        return VistaRpc.RpcResponse.array("ORWDXR RENEW", List.of("1^Order renewed"));
    }

    private static String firstPiece(String value, String delim) {
        if (value == null) {
            return "";
        }
        int idx = value.indexOf(delim);
        return idx < 0 ? value.trim() : value.substring(0, idx).trim();
    }

    private static int parseIntSafe(String value) {
        if (value == null || value.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}