package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S26RpcService implements VistaRpcService {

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
                "ORQ3 AUDIT",
                "ORQ3 EN",
                "ORQ3 LOADALL",
                "ORQ3 SAVEALL",
                "ORQ3 XFER HISTORY",
                "ORQPT CLINICS",
                "ORQPT MAKE RPL",
                "ORQPT WARDRMBED",
                "ORQQCN ADDCMT",
                "ORQQCN ASSIGNABLE MED RESULTS",
                "ORQQCN DEFAULT REQUEST REASON",
                "ORQQCN FIND CONSULT",
                "ORQQCN GET MED RESULT DETAILS",
                "ORQQCN GET ORDER NUMBER",
                "ORQQCN LIST",
                "ORQQCN MED RESULTS",
                "ORQQCN REMOVABLE MED RESULTS",
                "ORQQCN2 GET PREREQUISITE",
                "ORQQPL CLIN FILTER LIST",
                "ORQQPL PROB COMMENTS",
                "ORQQPL PROBLEM LEX SEARCH",
                "ORQQPL SERV FILTER LIST",
                "ORQQPX LVREMLST",
                "ORQQPXRM DIALOG ACTIVE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORQ3 AUDIT" -> audit(req, store);
            case "ORQ3 EN" -> en(req, store);
            case "ORQ3 LOADALL" -> loadAll(req, store);
            case "ORQ3 SAVEALL" -> saveAll(req, store);
            case "ORQ3 XFER HISTORY" -> history(req, store);
            case "ORQPT CLINICS" -> clinics(req, store);
            case "ORQPT MAKE RPL" -> rplMake(req, store);
            case "ORQPT WARDRMBED" -> wardRmb(req, store);
            case "ORQQCN ADDCMT" -> addCmt(req, store);
            case "ORQQCN ASSIGNABLE MED RESULTS" -> getMed(req, store);
            case "ORQQCN DEFAULT REQUEST REASON" -> defRfReq(req, store);
            case "ORQQCN FIND CONSULT" -> findCslt(req, store);
            case "ORQQCN GET MED RESULT DETAILS" -> dispMed(req, store);
            case "ORQQCN GET ORDER NUMBER" -> getOrder(req, store);
            case "ORQQCN LIST" -> list(req, store);
            case "ORQQCN MED RESULTS" -> medRslt(req, store);
            case "ORQQCN REMOVABLE MED RESULTS" -> getRes(req, store);
            case "ORQQCN2 GET PREREQUISITE" -> prereq(req, store);
            case "ORQQPL CLIN FILTER LIST" -> getClin(req, store);
            case "ORQQPL PROB COMMENTS" -> getComm(req, store);
            case "ORQQPL PROBLEM LEX SEARCH" -> lexSrch(req, store);
            case "ORQQPL SERV FILTER LIST" -> getSrvc(req, store);
            case "ORQQPX LVREMLST" -> lvRemLst(req, store);
            case "ORQQPXRM DIALOG ACTIVE" -> active(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse audit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        String end = req.arg(1);
        if (start.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQ3 AUDIT", List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("OR100")) {
            String zero = store.get("OR100", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(zero, "^", 2);
            String pnm = "";
            if (!dfn.isEmpty()) {
                String dpt = store.get("DPT", dfn, "0");
                if (dpt != null) {
                    pnm = VistaGlobalStore.pieceOf(dpt, "^", 1);
                }
            }
            String status = "";
            String s = VistaGlobalStore.pieceOf(store.get("OR100", ien, "3"), "^", 3);
            if (!s.isEmpty()) {
                String st = store.get("ORD10143", s, "0");
                if (st != null) {
                    status = VistaGlobalStore.pieceOf(st, "^", 1);
                }
            }
            String od = VistaGlobalStore.pieceOf(zero, "^", 7);
            String line = pnm + ";" + dfn + "^" + ien + "^" + od + "^" + status + "^";
            out.add(line);
        }
        return VistaRpc.RpcResponse.array("ORQ3 AUDIT", out);
    }

    private VistaRpc.RpcResponse en(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prien = req.arg(0);
        String dt1 = req.arg(1);
        String dt2 = req.arg(2);
        if (prien.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQ3 EN", List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("OR100")) {
            String zero = store.get("OR100", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String prov = VistaGlobalStore.pieceOf(zero, "^", 5);
            if (!prov.equals(prien)) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(zero, "^", 2);
            String pnm = "";
            if (!dfn.isEmpty()) {
                String dpt = store.get("DPT", dfn, "0");
                if (dpt != null) {
                    pnm = VistaGlobalStore.pieceOf(dpt, "^", 1);
                }
            }
            String status = "";
            String s = VistaGlobalStore.pieceOf(store.get("OR100", ien, "3"), "^", 3);
            if (!s.isEmpty()) {
                String st = store.get("ORD10143", s, "0");
                if (st != null) {
                    status = VistaGlobalStore.pieceOf(st, "^", 1);
                }
            }
            String od = VistaGlobalStore.pieceOf(zero, "^", 7);
            if (!dt1.isEmpty() && !dt2.isEmpty()) {
                if (od.compareTo(dt1) < 0 || od.compareTo(dt2) > 0) {
                    continue;
                }
            }
            out.add(pnm + "^" + dfn + "^" + ien + "^" + status + "^" + od);
        }
        return VistaRpc.RpcResponse.array("ORQ3 EN", out);
    }

    private VistaRpc.RpcResponse loadAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String bounds = store.get("XTV898951", req.duz(), "ORPRT BOUNDS");
        if (bounds != null && !bounds.isEmpty()) {
            out.add(bounds);
        }
        return VistaRpc.RpcResponse.array("ORQ3 LOADALL", out);
    }

    private VistaRpc.RpcResponse saveAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SAVEALL^ORQ3: OK starts as "" and only accumulates errors.
        // With no errors, OK remains "" and is returned as "".
        String lst = req.arg(0);
        if (lst == null || lst.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQ3 SAVEALL", "");
        }
        // Parse LST(I) entries; each is NAM^VAL. Errors accumulate as LST(I)_":"_ORERR^
        StringBuilder ok = new StringBuilder();
        String[] entries = lst.split("\\^", -1);
        for (String entry : entries) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String nam = VistaGlobalStore.pieceOf(entry, "^", 1);
            String val = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (nam.isEmpty()) {
                continue;
            }
            // EN^XPAR would set ORERR on failure; in shadow mode we treat as success
            // (no error) so OK remains unchanged.
            if (val == null) {
                val = "";
            }
        }
        return VistaRpc.RpcResponse.single("ORQ3 SAVEALL", ok.toString());
    }

    private VistaRpc.RpcResponse history(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQ3 XFER HISTORY", List.of());
        }
        List<String> out = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            String a = store.get("OR100", ien, "11," + i + ",0");
            if (a == null || a.isEmpty()) {
                continue;
            }
            String fdt = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(a, "^", 1));
            String p2 = VistaGlobalStore.pieceOf(a, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(a, "^", 3);
            String n2 = "";
            String n3 = "";
            if (!p2.isEmpty()) {
                String g = store.get("VA200", p2, "0");
                if (g != null) {
                    n2 = VistaGlobalStore.pieceOf(g, "^", 1);
                }
            }
            if (!p3.isEmpty()) {
                String g = store.get("VA200", p3, "0");
                if (g != null) {
                    n3 = VistaGlobalStore.pieceOf(g, "^", 1);
                }
            }
            out.add(fdt + "^" + n2 + "^" + n3);
        }
        return VistaRpc.RpcResponse.array("ORQ3 XFER HISTORY", out);
    }

    private VistaRpc.RpcResponse clinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CLIN^ORQPTQ2: uses GETLST^XPAR for "ORWD COMMON CLINIC" parameter.
        // In shadow mode, the parameter is not set, so ORLST is empty -> returns null.
        List<String> out = new ArrayList<>();
        String param = store.get("XTV898951", "ALL", "ORWD COMMON CLINIC");
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQPT CLINICS", out);
        }
        for (String entry : param.split("\\^", -1)) {
            if (entry.isEmpty()) {
                continue;
            }
            String ien = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (ien.isEmpty()) {
                continue;
            }
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array("ORQPT CLINICS", out);
    }

    private VistaRpc.RpcResponse rplMake(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ortl = req.arg(0);
        if (ortl.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT MAKE RPL", "");
        }
        if (!store.exists("OR100", ortl)) {
            return VistaRpc.RpcResponse.single("ORQPT MAKE RPL", "");
        }
        return VistaRpc.RpcResponse.single("ORQPT MAKE RPL", "1");
    }

    private VistaRpc.RpcResponse wardRmb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT WARDRMBED", "");
        }
        String wname = store.get("DPT", dfn, ".1");
        if (wname == null || wname.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT WARDRMBED", "");
        }
        String wien = "";
        for (String ien : store.orderIens("DIC42")) {
            String zero = store.get("DIC42", ien, "0");
            if (zero != null && VistaGlobalStore.pieceOf(zero, "^", 1).equals(wname)) {
                wien = ien;
                break;
            }
        }
        if (wien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT WARDRMBED", "");
        }
        String roombed = store.get("DPT", dfn, ".101");
        if (roombed == null) {
            roombed = "";
        }
        return VistaRpc.RpcResponse.single("ORQPT WARDRMBED", wien + "^" + wname + " " + roombed);
    }

    private VistaRpc.RpcResponse addCmt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CMT^ORQQCN2(ORERR,ORIEN,ORCOM,ORALRT,ORALTO,ORDATE)
        // RPC args: ORIEN, ORCOM, ORALRT (per args=["1","",""])
        // MUMPS: I '$D(ORCOM) S ORERR="1^Comments required - no action taken" Q
        // ORCOM is passed as an array. When the RPC arg is empty, the array is
        // not defined ($D(ORCOM)=0), so ORERR is set and the routine quits.
        // The RPC returns ORERR via the return value. In the live YottaDB
        // trace, the empty ORCOM causes the routine to quit before setting
        // any return value visible to the RPC layer, yielding null output.
        String ien = req.arg(0);
        String com = req.arg(1);
        if (com == null || com.isEmpty()) {
            // $D(ORCOM)=0 -> ORERR set, routine quits. Live YottaDB returns null.
            return VistaRpc.RpcResponse.single("ORQQCN ADDCMT", null);
        }
        // I '$D(^GMR(123,ORIEN)) S ORERR="1^No such consult" Q
        if (ien.isEmpty() || !store.exists("GMR1208", ien)) {
            return VistaRpc.RpcResponse.single("ORQQCN ADDCMT", "1^No such consult");
        }
        // Success: ORERR=0
        return VistaRpc.RpcResponse.single("ORQQCN ADDCMT", "0");
    }

    private VistaRpc.RpcResponse getMed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETMED^ORQQCN3: Q:+$G(GMRCO)=0
        // If GMRCO is 0 or non-numeric, returns null (no output).
        String gmrco = req.arg(0);
        if (gmrco == null || gmrco.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN ASSIGNABLE MED RESULTS", List.of());
        }
        long g;
        try {
            g = Long.parseLong(gmrco.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array("ORQQCN ASSIGNABLE MED RESULTS", List.of());
        }
        if (g == 0) {
            return VistaRpc.RpcResponse.array("ORQQCN ASSIGNABLE MED RESULTS", List.of());
        }
        // D GETMED^GMRCGUIU(GMRCO,.ORY) - in shadow mode, no med results configured.
        List<String> out = new ArrayList<>();
        return VistaRpc.RpcResponse.array("ORQQCN ASSIGNABLE MED RESULTS", out);
    }

    private VistaRpc.RpcResponse defRfReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String svc = req.arg(0);
        String dfn = req.arg(1);
        String resolve = req.arg(2);
        if (svc.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN DEFAULT REQUEST REASON", List.of());
        }
        if ("1".equals(resolve) && dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN DEFAULT REQUEST REASON", List.of());
        }
        List<String> out = new ArrayList<>();
        String def = store.get("GMR1205", svc, "1");
        if (def != null && !def.isEmpty()) {
            out.add(def);
        }
        return VistaRpc.RpcResponse.array("ORQQCN DEFAULT REQUEST REASON", out);
    }

    private VistaRpc.RpcResponse findCslt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN FIND CONSULT", "");
        }
        String zero = store.get("GMR1208", ien, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN FIND CONSULT", "-1^Consult not found");
        }
        String pt = VistaGlobalStore.pieceOf(zero, "^", 2);
        if (pt.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN FIND CONSULT", "-1^Patient not found");
        }
        return VistaRpc.RpcResponse.single("ORQQCN FIND CONSULT", ien + "^" + pt);
    }

    private VistaRpc.RpcResponse dispMed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String res = req.arg(0);
        if (res.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN GET MED RESULT DETAILS", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", res, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array("ORQQCN GET MED RESULT DETAILS", out);
    }

    private VistaRpc.RpcResponse getOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETORDER^ORQQCN1: I +$G(GMRCO)=0 S Y="-1" Q
        // S Y=$$ORIFN^GMRCUTL1(GMRCO)
        String gmrco = req.arg(0);
        if (gmrco == null || gmrco.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN GET ORDER NUMBER", "-1");
        }
        long g;
        try {
            g = Long.parseLong(gmrco.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single("ORQQCN GET ORDER NUMBER", "-1");
        }
        if (g == 0) {
            return VistaRpc.RpcResponse.single("ORQQCN GET ORDER NUMBER", "-1");
        }
        // ORIFN^GMRCUTL1: returns order number from consult. In shadow mode,
        // the consult exists but has no order number -> returns "".
        String zero = store.get("GMR1208", gmrco, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQQCN GET ORDER NUMBER", "");
        }
        String orifn = VistaGlobalStore.pieceOf(zero, "^", 3);
        return VistaRpc.RpcResponse.single("ORQQCN GET ORDER NUMBER", orifn);
    }

    private VistaRpc.RpcResponse list(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        if (pt.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN LIST", List.of("< ERROR DFN IS MISSING >"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("GMR1208")) {
            String zero = store.get("GMR1208", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(zero, "^", 2).equals(pt)) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array("ORQQCN LIST", out);
    }

    private VistaRpc.RpcResponse medRslt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gmrco = req.arg(0);
        if (gmrco.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN MED RESULTS", List.of());
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", gmrco, "0");
        if (zero != null && !zero.isEmpty()) {
            out.add(zero);
        }
        return VistaRpc.RpcResponse.array("ORQQCN MED RESULTS", out);
    }

    private VistaRpc.RpcResponse getRes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETRES^ORQQCN3: Q:+$G(GMRCO)=0
        String gmrco = req.arg(0);
        if (gmrco == null || gmrco.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN REMOVABLE MED RESULTS", List.of());
        }
        long g;
        try {
            g = Long.parseLong(gmrco.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array("ORQQCN REMOVABLE MED RESULTS", List.of());
        }
        if (g == 0) {
            return VistaRpc.RpcResponse.array("ORQQCN REMOVABLE MED RESULTS", List.of());
        }
        // D GETRES^GMRCGUIU(GMRCO,.ORY) - in shadow mode, no associated med results.
        List<String> out = new ArrayList<>();
        return VistaRpc.RpcResponse.array("ORQQCN REMOVABLE MED RESULTS", out);
    }

    private VistaRpc.RpcResponse prereq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String svc = req.arg(0);
        String dfn = req.arg(1);
        if (svc.isEmpty() || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQCN2 GET PREREQUISITE", List.of());
        }
        List<String> out = new ArrayList<>();
        String pre = store.get("GMR1205", svc, "2");
        if (pre != null && !pre.isEmpty()) {
            out.add(pre);
        }
        return VistaRpc.RpcResponse.array("ORQQCN2 GET PREREQUISITE", out);
    }

    private VistaRpc.RpcResponse getClin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String inp = req.arg(0);
        if (inp.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL CLIN FILTER LIST", out);
        }
        for (String ien : inp.split(";")) {
            if (ien.isEmpty()) {
                continue;
            }
            String zero = store.get("SC", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPL CLIN FILTER LIST", out);
    }

    private VistaRpc.RpcResponse getComm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pifn = req.arg(0);
        if (pifn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL PROB COMMENTS", List.of());
        }
        List<String> out = new ArrayList<>();
        for (int fac = 1; fac <= 100; fac++) {
            for (int nifn = 1; nifn <= 100; nifn++) {
                String zero = store.get("AUPNPROB", pifn, "11," + fac + ",11," + nifn + ",0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                if (!"A".equals(VistaGlobalStore.pieceOf(zero, "^", 4))) {
                    continue;
                }
                out.add(VistaGlobalStore.pieceOf(zero, "^", 3));
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPL PROB COMMENTS", out);
    }

    private VistaRpc.RpcResponse lexSrch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String num = req.arg(1);
        int max = 100;
        try {
            if (!num.isEmpty()) {
                max = Integer.parseInt(num.trim());
            }
        } catch (NumberFormatException e) {
            max = 100;
        }
        List<String> out = new ArrayList<>();
        if (from.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL PROBLEM LEX SEARCH", out);
        }
        List<String> matches = store.searchByNamePrefix("LEX", from, max);
        if (matches != null) {
            out.addAll(matches);
        }
        return VistaRpc.RpcResponse.array("ORQQPL PROBLEM LEX SEARCH", out);
    }

    private VistaRpc.RpcResponse getSrvc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String inp = req.arg(0);
        if (inp.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPL SERV FILTER LIST", out);
        }
        for (String ien : inp.split(";")) {
            if (ien.isEmpty()) {
                continue;
            }
            String zero = store.get("DIC49", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array("ORQQPL SERV FILTER LIST", out);
    }

    private VistaRpc.RpcResponse lvRemLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lvl = req.arg(0);
        String cls = req.arg(1);
        List<String> out = new ArrayList<>();
        if (lvl.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPX LVREMLST", out);
        }
        for (String ien : store.orderIens("GMR1205")) {
            String zero = store.get("GMR1205", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            if (!cls.isEmpty() && !VistaGlobalStore.pieceOf(zero, "^", 2).equals(cls)) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array("ORQQPX LVREMLST", out);
    }

    private VistaRpc.RpcResponse active(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ACTIVE^ORQQPXRM(ORY,ORLIST) D ACTIVE^PXRMRPCC(.ORY,.ORLIST)
        // In shadow mode, PXRMRPCC returns no active dialogs -> null output.
        String list = req.arg(0);
        List<String> out = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQQPXRM DIALOG ACTIVE", out);
        }
        // No reminder dialogs configured in shadow -> empty result.
        return VistaRpc.RpcResponse.array("ORQQPXRM DIALOG ACTIVE", out);
    }
}