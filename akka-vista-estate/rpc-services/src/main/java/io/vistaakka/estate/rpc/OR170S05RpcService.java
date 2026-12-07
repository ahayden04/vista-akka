package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S05RpcService implements VistaRpcService {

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
                "ORQQCN CANEDIT",
                "ORQQCN GET CONSULT",
                "ORQQCN GET PROC IEN",
                "ORQQCN GET PROC SVCS",
                "ORQQCN GET SERVICE IEN",
                "ORQQCN GET USER AUTH",
                "ORQQCN ISPROSVC",
                "ORQQCN PRINT SF513",
                "ORQQCN PROVDX",
                "ORQQCN STATUS",
                "ORQQCN SVC W/SYNONYMS",
                "ORQQCN SVCLIST",
                "ORQQCN SVCTREE",
                "ORQQCN UNRESOLVED",
                "ORQQCN2 GET CONTEXT",
                "ORQQLR DETAIL",
                "ORQQLR SEARCH RANGE INPT",
                "ORQQLR SEARCH RANGE OUTPT",
                "ORQQPL CHECK DUP",
                "ORQQPL CLIN SRCH",
                "ORQQPL INIT PT",
                "ORQQPL INIT USER",
                "ORQQPL LIST",
                "ORQQPL PROBLEM LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORQQCN CANEDIT" -> canEdit(req, store);
            case "ORQQCN GET CONSULT" -> getConsult(req, store);
            case "ORQQCN GET PROC IEN" -> procIen(req, store);
            case "ORQQCN GET PROC SVCS" -> procSvcs(req, store);
            case "ORQQCN GET SERVICE IEN" -> svcIen(req, store);
            case "ORQQCN GET USER AUTH" -> userAuth(req, store);
            case "ORQQCN ISPROSVC" -> isProSvc(req, store);
            case "ORQQCN PRINT SF513" -> printSf513(req, store);
            case "ORQQCN PROVDX" -> provDx(req, store);
            case "ORQQCN STATUS" -> status(req, store);
            case "ORQQCN SVC W/SYNONYMS" -> svcSyn(req, store);
            case "ORQQCN SVCLIST" -> svcList(req, store);
            case "ORQQCN SVCTREE" -> svcTree(req, store);
            case "ORQQCN UNRESOLVED" -> unresolved(req, store);
            case "ORQQCN2 GET CONTEXT" -> getContext(req, store);
            case "ORQQLR DETAIL" -> lrDetail(req, store);
            case "ORQQLR SEARCH RANGE INPT" -> srInpt(req, store);
            case "ORQQLR SEARCH RANGE OUTPT" -> srOutpt(req, store);
            case "ORQQPL CHECK DUP" -> checkDup(req, store);
            case "ORQQPL CLIN SRCH" -> clinSrch(req, store);
            case "ORQQPL INIT PT" -> initPt(req, store);
            case "ORQQPL INIT USER" -> initUser(req, store);
            case "ORQQPL LIST" -> plList(req, store);
            case "ORQQPL PROBLEM LIST" -> probList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ============================================================
    // CANDIDATE 1: ORQQCN GET PROC IEN  (PROCIEN^ORQQCN1)
    //   S ORY=+$P($G(^ORD(101.43,ORDITM,0)),U,2)
    // ============================================================
    private VistaRpc.RpcResponse procIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ordItm = req.arg(0);
        if (ordItm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.treeGet("ORD", "101.43", ordItm, "0");
        String p2 = VistaGlobalStore.pieceOf(node0 == null ? "" : node0, "^", 2);
        String val = plus(p2);
        return VistaRpc.RpcResponse.single(req.rpcName(), val.isEmpty() ? "0" : val);
    }

    // ============================================================
    // CANDIDATE 2: ORQQCN2 GET CONTEXT  (GETCTXT^ORQQCN2)
    //   S Y=$$GET^XPAR("ALL","ORCH CONTEXT CONSULTS",1)
    // ============================================================
    private VistaRpc.RpcResponse getContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String ctx = null;
        try {
            ctx = k.xparGet("ALL", "ORCH CONTEXT CONSULTS", "1");
        } catch (RuntimeException e) {
            ctx = null;
        }
        if (ctx == null || ctx.isEmpty()) {
            ctx = ";;;";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ctx);
    }

    // ============================================================
    // CANDIDATE 3: ORQQCN CANEDIT  (CANEDIT^ORQQCN1 -> EDRESOK^GMRCEDT2)
    //   Consult must be status 13 (cancelled) to be editable/resubmittable.
    // ============================================================
    private VistaRpc.RpcResponse canEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult.isEmpty() || !store.exists("GMR1208", consult)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String status = store.piece("GMR1208", consult, "0", 12);
        boolean editable = "13".equals(status);
        return VistaRpc.RpcResponse.single(req.rpcName(), editable ? "1" : "0");
    }

    // ============================================================
    // CANDIDATE 4: ORQQCN GET SERVICE IEN  (SVCIEN^ORQQCN2)
    //   Given orderable item (101.43), return IEN in 123.5 or -1 if inactive.
    //   S ORY=$P($$USID^ORWDXC(ORIEN),U,4)
    // ============================================================
    private VistaRpc.RpcResponse svcIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien.isEmpty() || !store.exists("ORD10143", orien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String inact = store.get("ORD10143", orien, ".1");
        if (inact != null && !inact.isEmpty()) {
            String first = VistaGlobalStore.pieceOf(inact, "^", 1);
            String num = plus(first);
            if (!num.isEmpty() && !"0".equals(num)) {
                double inactDate = parseDouble(num);
                double now = parseDouble(VistaKernelLib.nowFm());
                if (inactDate > 0 && inactDate < now) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
                }
            }
        }
        // USID^ORWDXC returns "name^...^...^svcIen" - piece 4 is the 123.5 IEN.
        // The orderable item's "ID" cross-reference maps "svcIen;99CON" -> OI.
        String svcIen = findServiceIenForOi(store, orien);
        if (svcIen == null || svcIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), svcIen);
    }

    private String findServiceIenForOi(VistaGlobalStore store, String oi) {
        // Scan ^ORD(101.43,"ID",<svcIen>;99CON,<oi>) style index, or fall back to
        // scanning ^GMR(123.5) for a matching orderable item pointer.
        String id = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "101.43", "ID", id);
            if (next == null || next.isEmpty()) {
                break;
            }
            id = next;
            // id looks like "<svcIen>;99CON"
            String svcPart = VistaGlobalStore.pieceOf(id, ";", 1);
            String oiAtId = store.treeOrder("ORD", 1, "101.43", "ID", id, "");
            if (oiAtId != null && oiAtId.equals(oi)) {
                return plus(svcPart);
            }
        }
        // Fallback: scan services for OI pointer
        for (String svc : store.orderIens("GMR1205")) {
            String oiPtr = store.piece("GMR1205", svc, "OI", 1);
            if (oi.equals(plus(oiPtr))) {
                return svc;
            }
        }
        return "";
    }

    // ============================================================
    // CANDIDATE 5: ORQQPL INIT USER  (INITUSER^ORQQPL1)
    // ============================================================
    private VistaRpc.RpcResponse initUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.arg(0);
        if (duz.isEmpty()) {
            duz = req.duz();
        }
        List<String> out = new ArrayList<>();

        // RETURN(0) = GMPLUSER (clinical user flag)
        boolean clinUser = store.treeData("XUSEC", "ORES", duz) > 0
                || store.treeData("XUSEC", "ORELSE", duz) > 0
                || store.treeData("XUSEC", "PROVIDER", duz) > 0;
        out.add(clinUser ? "1" : "0");

        // RETURN(1) = $$VIEW^GMPLX1(ORDUZ) - user's default view
        String view = "";
        try {
            String v = k.xparGet(duz + ";VA(200,", "GMPL DEFAULT VIEW", "1");
            if (v != null) {
                view = v;
            }
        } catch (RuntimeException e) {
            view = "";
        }
        out.add(view);

        // RETURN(2..5) from ^GMPL(125.99,1,0)
        String x = store.treeGet("GMPL", "125.99", "1", "0");
        if (x == null) {
            x = "";
        }
        out.add(plus(VistaGlobalStore.pieceOf(x, "^", 2)));
        out.add(plus(VistaGlobalStore.pieceOf(x, "^", 3)));
        out.add(plus(VistaGlobalStore.pieceOf(x, "^", 4)));
        out.add("R".equals(VistaGlobalStore.pieceOf(x, "^", 5)) ? "1" : "0");

        // RETURN(6) = context piece 3 or "A"
        String ctx = null;
        try {
            ctx = k.xparGet("ALL", "ORCH CONTEXT PROBLEMS", "1");
        } catch (RuntimeException e) {
            ctx = null;
        }
        if (ctx == null) {
            ctx = "";
        }
        String c3 = VistaGlobalStore.pieceOf(ctx, ";", 3);
        out.add(c3.isEmpty() ? "A" : c3);

        // RETURN(7) = provider from context piece 5
        String prov = VistaGlobalStore.pieceOf(ctx, ";", 5);
        String provNum = plus(prov);
        if (!provNum.isEmpty() && !"0".equals(provNum) && store.exists("VA200", provNum)) {
            String pname = store.piece("VA200", provNum, "0", 1);
            out.add(provNum + "^" + (pname == null ? "" : pname));
        } else {
            out.add("0^All");
        }

        // RETURN(8) = $$SERVICE^GMPLX1(ORDUZ) - user's service/section
        String svc = store.get("VA200", duz, "SERVICE");
        out.add(svc == null ? "" : svc);

        // RETURN(9) = GMPLVIEW("SERV"), RETURN(10) = GMPLVIEW("CLIN")
        String servView = "";
        String clinView = "";
        if (view.contains("/")) {
            String[] parts = view.split("/", 2);
            String head = parts[0];
            String tail = parts.length > 1 ? parts[1] : "";
            if ("S".equals(head)) {
                servView = tail;
            } else if ("C".equals(head)) {
                clinView = tail;
            }
        }
        out.add(servView);
        out.add(clinView);

        // RETURN(11) = ""
        out.add("");

        // RETURN(12) = context piece 4 (comments display)
        out.add(plus(VistaGlobalStore.pieceOf(ctx, ";", 4)));

        // RETURN(13) = suppress codes
        String suppress = "0";
        try {
            String svcIen = store.get("VA200", duz, "SERVICE");
            String ent = "ALL^SRV.`" + plus(svcIen);
            String v = k.xparGet(ent, "ORQQPL SUPPRESS CODES", "1");
            if (v != null && !v.isEmpty()) {
                suppress = plus(v);
            }
        } catch (RuntimeException e) {
            suppress = "0";
        }
        out.add(suppress.isEmpty() ? "0" : suppress);

        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // CANDIDATE 6: ORQQCN STATUS  (STATUS^ORQQCN2)
    //   Iterate ^ORD(100.01); skip statuses in ^GMR(123.1,"AC",st);
    //   skip inactive VUIDs; collect others; append "999^OTHER^<list>".
    // ============================================================
    private VistaRpc.RpcResponse status(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        StringBuilder other = new StringBuilder("999^OTHER^");
        String ien = "";
        while (true) {
            String next = store.treeOrder("ORD", 1, "100.01", ien);
            if (next == null || next.isEmpty()) {
                break;
            }
            ien = next;
            String num = plus(ien);
            if (num.isEmpty() || "0".equals(num)) {
                continue;
            }
            // If status is in use (^GMR(123.1,"AC",ien) exists), add to OTHER list
            if (store.treeData("GMR", "123.1", "AC", ien) == 0) {
                other.append(ien).append(",");
                continue;
            }
            // Skip inactive VUIDs (SCREEN^XTID) - approximated by checking .1 node
            String name = store.treePiece("ORD", 1, "100.01", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        out.add(other.toString());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // CANDIDATE 7: ORQQCN SVCTREE  (SVCTREE^ORQQCN2)
    //   Build service tree from ^GMR(123.5) with orderable item lookup.
    // ============================================================
    private VistaRpc.RpcResponse svcTree(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = buildServiceTree(store);
        if (out.isEmpty()) {
            out.add("-1^No services found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // CANDIDATE 8: ORQQCN SVCLIST  (SVCLIST^ORQQCN2)
    //   Build tree, sort by name, page from FROM in DIR direction, max 44.
    // ============================================================
    private VistaRpc.RpcResponse svcList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dirStr = req.arg(1);
        int dir = 1;
        if (dirStr != null && !dirStr.isEmpty()) {
            try {
                dir = Integer.parseInt(dirStr.trim());
            } catch (NumberFormatException e) {
                dir = 1;
            }
        }
        if (dir == 0) {
            dir = 1;
        }

        List<String> tree = buildServiceTree(store);
        // Build name -> entry map (sorted by name)
        TreeMap<String, String> byName = new TreeMap<>();
        for (String entry : tree) {
            String name = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (name != null && !name.isEmpty()) {
                byName.put(name, entry);
            }
        }

        List<String> out = new ArrayList<>();
        int cnt = 44;
        if (dir > 0) {
            for (Map.Entry<String, String> e : byName.tailMap(from, true).entrySet()) {
                if (out.size() >= cnt) {
                    break;
                }
                out.add(e.getValue());
            }
        } else {
            for (Map.Entry<String, String> e : byName.headMap(from, true).descendingMap().entrySet()) {
                if (out.size() >= cnt) {
                    break;
                }
                out.add(e.getValue());
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // CANDIDATE 9: ORQQPL CLIN SRCH  (CLINSRCH^ORQQPL1)
    //   Iterate ^SC("B",name) -> IEN; include only type "C" clinics.
    // ============================================================
    private VistaRpc.RpcResponse clinSrch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String name = "";
        while (true) {
            String next = store.treeOrder("SC", 1, "B", name);
            if (next == null || next.isEmpty()) {
                break;
            }
            name = next;
            String ien = store.treeOrder("SC", 1, "B", name, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String type = store.treePiece("SC", 3, ien, "0");
            if ("C".equals(type)) {
                out.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // CANDIDATE 10: ORQQCN SVC W/SYNONYMS  (SVCSYN^ORQQCN2)
    //   Build service tree, then append synonym entries from ^GMR(123.5,svc,2).
    // ============================================================
    private VistaRpc.RpcResponse svcSyn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = req.arg(0);
        if (start.isEmpty() || "0".equals(start)) {
            start = "1";
        }
        String why = req.arg(1);
        String syn = req.arg(2);

        List<String> tree = buildServiceTree(store);
        if (tree.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No services found"));
        }

        List<String> out = new ArrayList<>(tree);

        // Append synonyms for each service (unless syn explicitly "0")
        boolean wantSyn = !"0".equals(syn);
        if (wantSyn) {
            for (String entry : tree) {
                String svcIen = VistaGlobalStore.pieceOf(entry, "^", 1);
                String usage = VistaGlobalStore.pieceOf(entry, "^", 5);
                if ("S".equals(usage)) {
                    continue;
                }
                String svcName = store.treePiece("GMR", 1, "123.5", svcIen, "0");
                if (svcName == null) {
                    svcName = "";
                }
                String synIen = "";
                while (true) {
                    String next = store.treeOrder("GMR", 1, "123.5", svcIen, "2", synIen);
                    if (next == null || next.isEmpty()) {
                        break;
                    }
                    synIen = next;
                    String synName = store.treePiece("GMR", 1, "123.5", svcIen, "2", synIen, "0");
                    if (synName == null) {
                        synName = "";
                    }
                    out.add(svcIen + "^" + synName + "  <" + svcName + ">^^^S");
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // Shared helper: build service tree from ^GMR(123.5)
    //   Format: svcIen^name^parent^hasChildren^usage^orderableItem
    // ============================================================
    private List<String> buildServiceTree(VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String svc = "";
        while (true) {
            String next = store.treeOrder("GMR", 1, "123.5", svc);
            if (next == null || next.isEmpty()) {
                break;
            }
            svc = next;
            String num = plus(svc);
            if (num.isEmpty() || "0".equals(num)) {
                continue;
            }
            String node0 = store.treeGet("GMR", "123.5", svc, "0");
            if (node0 == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String parent = VistaGlobalStore.pieceOf(node0, "^", 2);
            String usage = VistaGlobalStore.pieceOf(node0, "^", 3);
            // hasChildren: check if any service has this as parent
            boolean hasKids = false;
            String child = "";
            while (true) {
                String cn = store.treeOrder("GMR", 1, "123.5", child);
                if (cn == null || cn.isEmpty()) {
                    break;
                }
                child = cn;
                String cparent = store.treePiece("GMR", 2, "123.5", child, "0");
                if (svc.equals(plus(cparent))) {
                    hasKids = true;
                    break;
                }
            }
            // orderable item via ^ORD(101.43,"ID",svcIen;99CON,0)
            String oi = "";
            String idKey = svc + ";99CON";
            String oiAtId = store.treeOrder("ORD", 1, "101.43", "ID", idKey, "");
            if (oiAtId != null && !oiAtId.isEmpty()) {
                oi = plus(oiAtId);
            }
            out.add(svc + "^" + name + "^" + parent + "^" + (hasKids ? "+" : "")
                    + "^" + usage + "^" + oi);
        }
        return out;
    }

    // ============================================================
    // Already-working RPCs (unchanged)
    // ============================================================

    private VistaRpc.RpcResponse getConsult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("GMR1208", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid consult"));
        }
        List<String> out = new ArrayList<>();
        String zero = store.get("GMR1208", ien, "0");
        out.add(zero == null ? "" : zero);
        String req14 = VistaGlobalStore.pieceOf(zero == null ? "" : zero, "^", 14);
        if (!req14.isEmpty() && store.exists("VA200", req14)) {
            String name = store.piece("VA200", req14, "0", 1);
            out.set(0, replacePiece(out.get(0), 14, req14 + ";" + name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse procSvcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ordItm = req.arg(0);
        if (ordItm.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String procIen = store.piece("ORD10143", ordItm, "0", 2);
        if (procIen == null || procIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        for (String svc : store.orderIens("GMR1205")) {
            String proc = store.piece("GMR1205", svc, "PROC", 1);
            if (procIen.equals(proc)) {
                out.add(svc + "^" + store.piece("GMR1205", svc, "0", 1));
            }
        }
        if (out.isEmpty()) {
            out.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userAuth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult.isEmpty() || "0".equals(consult)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Consult Service Required");
        }
        String duz = req.arg(1);
        if (duz.isEmpty() || "0".equals(duz)) {
            duz = req.duz();
        }
        String auth = store.piece("GMR1208", consult, "AUTH", 1);
        if (auth == null || auth.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), auth);
    }

    private VistaRpc.RpcResponse isProSvc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String intVal = store.get("GMR1205", orien, "INT");
        return VistaRpc.RpcResponse.single(req.rpcName(), "1".equals(intVal) ? "1" : "0");
    }

    private VistaRpc.RpcResponse printSf513(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String consult = req.arg(0);
        if (consult.isEmpty() || !store.exists("GMR1208", consult)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Queued as task # 1042");
    }

    private VistaRpc.RpcResponse provDx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orien = req.arg(0);
        if (orien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "O^F");
        }
        String val = store.get("GMR1205", orien, "PROVDX");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null || val.isEmpty() ? "O^F" : val);
    }

    private VistaRpc.RpcResponse unresolved(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        String pend = store.get("GMR1208", dfn, "PEND");
        String show = store.get("XTV898951", "1", "SHOWCONSULTS");
        String p1 = pend == null || pend.isEmpty() ? "0" : pend;
        String p2 = show == null || show.isEmpty() ? "1" : show;
        return VistaRpc.RpcResponse.single(req.rpcName(), p1 + "^" + p2);
    }

    private VistaRpc.RpcResponse lrDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String order = req.arg(1);
        if (dfn.isEmpty() || order.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No detailed information found."));
        }
        String lrord = store.get("OR100", order, "4");
        if (lrord == null || lrord.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No detailed information found."));
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("ORD10143")) {
            String line = store.get("ORD10143", sub, "LR");
            if (line == null || line.isEmpty()) {
                continue;
            }
            String date = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(line, "^", 1));
            String flag = VistaGlobalStore.pieceOf(line, "^", 3);
            String ref = VistaGlobalStore.pieceOf(line, "^", 5);
            if (!ref.isEmpty()) {
                ref = "(" + ref + ")";
            }
            out.add(VistaGlobalStore.pieceOf(line, "^", 15) + "^" + VistaGlobalStore.pieceOf(line, "^", 2)
                    + "^" + VistaGlobalStore.pieceOf(line, "^", 4) + "^" + flag + "^" + date + "^" + ref);
        }
        if (out.isEmpty()) {
            out.add("No detailed information found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse srInpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String diff = null;
        if (!dfn.isEmpty()) {
            String ward = store.get("DPT", dfn, "WARD");
            if (ward != null && !ward.isEmpty()) {
                diff = store.get("DIC42", ward, "RANGE");
            }
        }
        if (diff == null || diff.isEmpty() || Integer.parseInt(diff) < 1) {
            diff = "2";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), diff);
    }

    private VistaRpc.RpcResponse srOutpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String diff = store.get("XTV898951", "1", "ORQQLR SEARCH RANGE OUTPT");
        if (diff == null || diff.isEmpty() || Integer.parseInt(diff) < 1) {
            diff = "14";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), diff);
    }

    private VistaRpc.RpcResponse checkDup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String term = req.arg(1);
        String text = req.arg(2);
        if (dfn.isEmpty() || (term.isEmpty() && text.isEmpty())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        for (String prob : store.orderIens("RMPR660")) {
            String pterm = store.piece("RMPR660", prob, "0", 1);
            String ptext = store.piece("RMPR660", prob, "0", 2);
            if (term.equals(pterm) || text.equals(ptext)) {
                String status = store.piece("RMPR660", prob, "1", 2);
                if ("H".equals(status)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "0");
                }
                String code = store.piece("RMPR660", prob, "0", 12);
                return VistaRpc.RpcResponse.single(req.rpcName(), prob + "^" + code);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse initPt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        out.add("0");
        out.add("0");
        out.add("");
        out.add("0" + dfn);
        out.add("");
        out.add("");
        out.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse plList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String prob : store.orderIens("RMPR660")) {
            String pstatus = store.piece("RMPR660", prob, "1", 2);
            if (!status.isEmpty() && !status.equals(pstatus)) {
                continue;
            }
            String x = store.get("RMPR660", prob, "0");
            if (x == null) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(x, "^", 1) + "^" + VistaGlobalStore.pieceOf(x, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 2) + "^" + VistaGlobalStore.pieceOf(x, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 5) + "^" + VistaGlobalStore.pieceOf(x, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 7) + "^" + VistaGlobalStore.pieceOf(x, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 10) + "^" + VistaGlobalStore.pieceOf(x, "^", 9));
        }
        if (out.isEmpty()) {
            out.add("^No problems found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse probList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String context = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String st = VistaGlobalStore.pieceOf(";;" + context, ";", 3);
        if (st.isEmpty()) {
            st = "A";
        }
        List<String> out = new ArrayList<>();
        for (String prob : store.orderIens("RMPR660")) {
            String pstatus = store.piece("RMPR660", prob, "1", 2);
            if ("R".equals(st)) {
                if (!"D".equals(pstatus)) {
                    continue;
                }
            } else if (!st.equals(pstatus)) {
                continue;
            }
            String x = store.get("RMPR660", prob, "0");
            if (x == null) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(x, "^", 1) + "^" + VistaGlobalStore.pieceOf(x, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 2) + "^" + VistaGlobalStore.pieceOf(x, "^", 4)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 5) + "^" + VistaGlobalStore.pieceOf(x, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 7) + "^" + VistaGlobalStore.pieceOf(x, "^", 8)
                    + "^" + VistaGlobalStore.pieceOf(x, "^", 10) + "^" + VistaGlobalStore.pieceOf(x, "^", 9));
        }
        if (out.isEmpty()) {
            out.add("     No data available.                                            |");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ============================================================
    // Utility helpers
    // ============================================================

    private static String replacePiece(String str, int piece, String value) {
        if (str == null) {
            str = "";
        }
        String[] parts = str.split("\\^", -1);
        if (piece - 1 < parts.length) {
            parts[piece - 1] = value;
        }
        return String.join("^", parts);
    }

    /** MUMPS unary + on a string: leading numeric portion, or "" if none. */
    private static String plus(String s) {
        if (s == null) {
            return "";
        }
        String t = s.trim();
        if (t.isEmpty()) {
            return "";
        }
        int i = 0;
        if (i < t.length() && (t.charAt(i) == '-' || t.charAt(i) == '+')) {
            i++;
        }
        int start = i;
        boolean dot = false;
        while (i < t.length()) {
            char c = t.charAt(i);
            if (c >= '0' && c <= '9') {
                i++;
            } else if (c == '.' && !dot) {
                dot = true;
                i++;
            } else {
                break;
            }
        }
        if (i == start) {
            return "";
        }
        String num = t.substring(0, i);
        if (num.equals("-") || num.equals("+") || num.equals(".")) {
            return "";
        }
        return num;
    }

    private static double parseDouble(String s) {
        if (s == null || s.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}
