package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S42RpcService implements VistaRpcService {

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
                "ORPDMP GETCACHE",
                "ORPDMP STOPTASK",
                "ORQ3 XFER",
                "ORQQCN DISCONTINUE",
                "ORQQCN EDIT DEFAULT REASON",
                "ORQQCN LOAD FOR EDIT",
                "ORQQCN SET ACT MENUS",
                "ORQQCN2 SAVE CONTEXT",
                "ORQQPL ADD SAVE",
                "ORQQPL DELETE",
                "ORQQPL EDIT LOAD",
                "ORQQPL EDIT SAVE",
                "ORQQPL INACTIVATE",
                "ORQQPL PROBLEM NTRT BULLETIN",
                "ORQQPL REPLACE",
                "ORQQPL SAVEVIEW",
                "ORQQPL UPDATE",
                "ORQQPL VERIFY",
                "ORQQPX NEW COVER SHEET ACTIVE",
                "ORQQPX NEW COVER SHEET REMS",
                "ORQQPX NEW REMINDERS ACTIVE",
                "ORQQPX SET FOLDERS",
                "ORQQPXRM MENTAL HEALTH SAVE",
                "ORQQPXRM MST UPDATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORPDMP GETCACHE" -> getCache(req, store);
            case "ORPDMP STOPTASK" -> stopTask(req, store);
            case "ORQ3 XFER" -> xfer(req, store);
            case "ORQQCN DISCONTINUE" -> dc(req, store);
            case "ORQQCN EDIT DEFAULT REASON" -> editDrfr(req, store);
            case "ORQQCN LOAD FOR EDIT" -> editLoad(req, store);
            case "ORQQCN SET ACT MENUS" -> setActM(req, store);
            case "ORQQCN2 SAVE CONTEXT" -> saveCtxt(req, store);
            case "ORQQPL ADD SAVE" -> addSave(req, store);
            case "ORQQPL DELETE" -> delete(req, store);
            case "ORQQPL EDIT LOAD" -> edLoad(req, store);
            case "ORQQPL EDIT SAVE" -> edSave(req, store);
            case "ORQQPL INACTIVATE" -> inact(req, store);
            case "ORQQPL PROBLEM NTRT BULLETIN" -> ntrtBull(req, store);
            case "ORQQPL REPLACE" -> replace(req, store);
            case "ORQQPL SAVEVIEW" -> saveView(req, store);
            case "ORQQPL UPDATE" -> update(req, store);
            case "ORQQPL VERIFY" -> verify(req, store);
            case "ORQQPX NEW COVER SHEET ACTIVE" -> newCvOk(req, store);
            case "ORQQPX NEW COVER SHEET REMS" -> remList(req, store);
            case "ORQQPX NEW REMINDERS ACTIVE" -> newActiv(req, store);
            case "ORQQPX SET FOLDERS" -> setFldrs(req, store);
            case "ORQQPXRM MENTAL HEALTH SAVE" -> mhs(req, store);
            case "ORQQPXRM MST UPDATE" -> mst(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORPDMP GETCACHE - return cached PDMP results for patient/user
    private VistaRpc.RpcResponse getCache(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String user = req.arg(1);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String cache = store.get("ORD10143", dfn, "PDMPCACHE");
        if (cache == null || cache.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add(cache);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORPDMP STOPTASK - stop background PDMP task
    private VistaRpc.RpcResponse stopTask(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String logIens = req.arg(0);
        if (logIens == null || logIens.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("-1");
            out.add("ORLOGIENS is null.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String task = store.get("ORD10143", logIens, "TASKNUM");
        if (task == null || task.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQ3 XFER - transfer orders to new providers
    private VistaRpc.RpcResponse xfer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lst = req.arg(0);
        List<String> out = new ArrayList<>();
        if (lst == null || lst.isEmpty()) {
            out.add("0^No orders to transfer");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] entries = lst.split("\\^");
        int cnt = 0;
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            cnt++;
            String orderIen = VistaGlobalStore.pieceOf(entry, ";", 1);
            if (orderIen.isEmpty() || !store.exists("ORD100", orderIen)) {
                out.add(orderIen + "^0^Order not found");
            } else {
                out.add(orderIen + "^1");
            }
        }
        if (cnt == 0) {
            out.add("0^No valid orders");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQCN DISCONTINUE - discontinue or deny a consult
    private VistaRpc.RpcResponse dc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consultId = req.arg(0);
        String providerId = req.arg(1);
        String dateAction = req.arg(2);
        String actionType = req.arg(3);
        String comments = req.arg(4);
        if (consultId == null || consultId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Consult ID required");
        }
        if (providerId == null || providerId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Provider ID required");
        }
        if (comments == null || comments.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Comment is required");
        }
        if (!store.exists("GMR1208", consultId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Consult not found");
        }
        String act = (actionType == null || actionType.isEmpty()) ? "DC" : actionType;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + act + " recorded");
    }

    // ORQQCN EDIT DEFAULT REASON - can reason for request be edited?
    private VistaRpc.RpcResponse editDrfr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String svcId = req.arg(0);
        if (svcId == null || svcId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("GMR1208", svcId, "REAF");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORQQCN LOAD FOR EDIT - load cancelled consult for editing
    private VistaRpc.RpcResponse editLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consultIen = req.arg(0);
        List<String> out = new ArrayList<>();
        if (consultIen == null || consultIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("GMR1208", consultIen)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String zero = store.get("GMR1208", consultIen, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQCN SET ACT MENUS - action menu flags for consult
    private VistaRpc.RpcResponse setActM(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consultId = req.arg(0);
        if (consultId == null || consultId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String flags = store.get("GMR1208", consultId, "ACTM");
        if (flags == null || flags.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), flags);
    }

    // ORQQCN2 SAVE CONTEXT - save consult view preferences
    private VistaRpc.RpcResponse saveCtxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ctxt = req.arg(0);
        if (ctxt == null || ctxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL ADD SAVE - add new problem record
    private VistaRpc.RpcResponse addSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prov = req.arg(1);
        String vamc = req.arg(2);
        String addArray = req.arg(3);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (prov == null || prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (addArray == null || addArray.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!addArray.contains("GMPFLD")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL DELETE - delete a problem
    private VistaRpc.RpcResponse delete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        String prov = req.arg(1);
        String vamc = req.arg(2);
        String reason = req.arg(3);
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("GMPL", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String status = store.piece("GMPL", ifn, "1", 2);
        if ("H".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL EDIT LOAD - load edit arrays for problem
    private VistaRpc.RpcResponse edLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("GMPL", ifn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String zero = store.get("GMPL", ifn, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add("GMPFLD(1)=\"" + zero + "\"");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPL EDIT SAVE - save edited problem
    private VistaRpc.RpcResponse edSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        String prov = req.arg(1);
        String vamc = req.arg(2);
        String edArray = req.arg(4);
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (edArray == null || edArray.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!edArray.contains("GMPFLD") && !edArray.contains("GMPORIG")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("GMPL", ifn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL INACTIVATE - inactivate a problem
    private VistaRpc.RpcResponse inact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ifn == null || ifn.isEmpty()) {
            out.add("-1");
            out.add("Problem IFN required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("GMPL", ifn)) {
            out.add("-1");
            out.add("Problem not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = store.piece("GMPL", ifn, "0", 12);
        if (!"A".equals(status)) {
            out.add("-1");
            out.add("Problem Already Inactive");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPL PROBLEM NTRT BULLETIN - send NTRT request bulletin
    private VistaRpc.RpcResponse ntrtBull(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String term = req.arg(0);
        String np = req.arg(1);
        String pt = req.arg(2);
        String comm = req.arg(3);
        if (term == null || term.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Empty String - a valid term must be sent.");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^A valid user must be identified.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL REPLACE - replace a previously deleted problem
    private VistaRpc.RpcResponse replace(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("GMPL", da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String status = store.piece("GMPL", da, "1", 2);
        if (!"H".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPL SAVEVIEW - save preferred view
    private VistaRpc.RpcResponse saveView(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String view = req.arg(0);
        List<String> out = new ArrayList<>();
        if (view == null || view.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPL UPDATE - update problem record
    private VistaRpc.RpcResponse update(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String updArray = req.arg(0);
        List<String> out = new ArrayList<>();
        if (updArray == null || updArray.isEmpty()) {
            out.add("0");
            out.add("Unexpected array value.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!updArray.contains("ORARRAY")) {
            out.add("0");
            out.add("Unexpected array value.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPL VERIFY - verify a transcribed problem
    private VistaRpc.RpcResponse verify(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ifn == null || ifn.isEmpty()) {
            out.add("-1");
            out.add("Problem IFN required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("GMPL", ifn)) {
            out.add("-1");
            out.add("Problem not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = store.piece("GMPL", ifn, "1", 2);
        if (!"T".equals(status)) {
            out.add("-1");
            out.add("Problem Already Verified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPX NEW COVER SHEET ACTIVE - new cover sheet params in use?
    private VistaRpc.RpcResponse newCvOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("XTV898951", duz, "NEWREMINDER");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String piece = VistaGlobalStore.pieceOf(val, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), piece.isEmpty() ? "0" : piece);
    }

    // ORQQPX NEW COVER SHEET REMS - list cover sheet reminders
    private VistaRpc.RpcResponse remList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        List<String> out = new ArrayList<>();
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String list = store.get("XTV898951", duz, "REMS");
        if (list == null || list.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] parts = list.split("\\^");
        int idx = 0;
        for (String p : parts) {
            if (p == null || p.isEmpty()) {
                continue;
            }
            idx++;
            out.add(idx + "^" + p);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPX NEW REMINDERS ACTIVE - interactive reminders active?
    private VistaRpc.RpcResponse newActiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("XTV898951", duz, "GUIREMACTIVE");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            int n = Integer.parseInt(val.trim());
            return VistaRpc.RpcResponse.single(req.rpcName(), n > 0 ? "1" : "0");
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
    }

    // ORQQPX SET FOLDERS - set reminder folders for user
    private VistaRpc.RpcResponse setFldrs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fldrs = req.arg(0);
        if (fldrs == null || fldrs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORQQPXRM MENTAL HEALTH SAVE - store MH test results
    private VistaRpc.RpcResponse mhs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String results = req.arg(0);
        List<String> out = new ArrayList<>();
        if (results == null || results.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORQQPXRM MST UPDATE - save MST data
    private VistaRpc.RpcResponse mst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        String date = req.arg(1);
        String stat = req.arg(2);
        String prov = req.arg(3);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (date == null || date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (stat == null || stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}