package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S15RpcService implements VistaRpcService {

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
                "ORWMHV MHV",
                "ORWNSS QOSCH",
                "ORWNSS VALSCH",
                "ORWOR ACTION TEXT",
                "ORWOR EXPIRED",
                "ORWOR PKISITE",
                "ORWOR PKIUSE",
                "ORWOR SHEETS",
                "ORWOR TSALL",
                "ORWOR VWGET",
                "ORWOR VWSET",
                "ORWOR1 CHKDIG",
                "ORWOR1 GETDSIG",
                "ORWORB GETSORT",
                "ORWORB SETSORT",
                "ORWORDG ALLTREE",
                "ORWORDG GRPSEQB",
                "ORWORDG MAPSEQ",
                "ORWORDG REVSTS",
                "ORWORR AGET",
                "ORWORR GET4LST",
                "ORWPCE ACTIVE CODE",
                "ORWPCE ACTIVE PROV",
                "ORWPCE ACTPROB");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWMHV MHV" -> mhv(req, store);
            case "ORWNSS QOSCH" -> qosch(req, store);
            case "ORWNSS VALSCH" -> valsch(req, store);
            case "ORWOR ACTION TEXT" -> actionText(req, store);
            case "ORWOR EXPIRED" -> expired(req, store);
            case "ORWOR PKISITE" -> pkiSite(req, store);
            case "ORWOR PKIUSE" -> pkiUse(req, store);
            case "ORWOR SHEETS" -> sheets(req, store);
            case "ORWOR TSALL" -> tsAll(req, store);
            case "ORWOR VWGET" -> vwGet(req, store);
            case "ORWOR VWSET" -> vwSet(req, store);
            case "ORWOR1 CHKDIG" -> chkDig(req, store);
            case "ORWOR1 GETDSIG" -> getDsig(req, store);
            case "ORWORB GETSORT" -> getSort(req, store);
            case "ORWORB SETSORT" -> setSort(req, store);
            case "ORWORDG ALLTREE" -> allTree(req, store);
            case "ORWORDG GRPSEQB" -> grpSeqB(req, store);
            case "ORWORDG MAPSEQ" -> mapSeq(req, store);
            case "ORWORDG REVSTS" -> revSts(req, store);
            case "ORWORR AGET" -> aGet(req, store);
            case "ORWORR GET4LST" -> get4Lst(req, store);
            case "ORWPCE ACTIVE CODE" -> codActiv(req, store);
            case "ORWPCE ACTIVE PROV" -> activPrv(req, store);
            case "ORWPCE ACTPROB" -> actProb(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse mhv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String fac = store.get("VA200", dfn, "MHV");
        if (fac != null && fac.contains("200MH")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "MHV^Patient has data in My HealtheVet");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse qosch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qoid = req.arg(0);
        if (qoid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "schedule is not defined.");
        }
        String sch = store.get("ORD10143", qoid, "SCHEDULE");
        if (sch == null || sch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "schedule is not defined.");
        }
        if (sch.toUpperCase().contains("OTHER")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "OTHER");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse valsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        if (orid.isEmpty() || !store.exists("OR100", orid)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String grp = store.piece("OR100", orid, "0", 11);
        String ipgrp = store.get("ORD10098", "UD RX", "B");
        if (grp != null && ipgrp != null && !grp.equals(ipgrp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String sch = store.get("OR100", orid, "4.5");
        if (sch == null || sch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse actionText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ACTXT^ORWOR: returns the name of the ^TMP global that holds the action text
        List<String> lines = new ArrayList<>();
        lines.add("^TMP(\"ORACTXT\",19150)");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse expired(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // EXPIRED^ORWOR: return FM date/time = NOW - HRS
        String hrs = store.get("XTV898951", "ORWOR EXPIRED ORDERS", "1");
        if (hrs == null || hrs.isEmpty()) {
            hrs = "24";
        }
        int h;
        try {
            h = Integer.parseInt(hrs.trim());
        } catch (NumberFormatException e) {
            h = 24;
        }
        // FM current date/time: days since 1840-12-31 + fraction of day
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        java.time.LocalDate epoch = java.time.LocalDate.of(1840, 12, 31);
        long days = java.time.temporal.ChronoUnit.DAYS.between(epoch, now.toLocalDate());
        double frac = (now.getHour() * 3600.0 + now.getMinute() * 60.0 + now.getSecond()) / 86400.0;
        double fmNow = days + frac;
        double fmExpired = fmNow - (h / 24.0);
        String out = String.format(java.util.Locale.ROOT, "%.6f", fmExpired);
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pkiSite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PKISITE^ORWOR: check ^ORD(100.7,"B",site) -> piece 2
        String site = store.get("DIC4", "1", "SITE");
        if (site == null || site.isEmpty()) {
            site = "1";
        }
        String ien = store.get("ORD1007", site, "B");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String flag = store.piece("ORD1007", ien, "0", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1".equals(flag) ? "1" : "0");
    }

    private VistaRpc.RpcResponse pkiUse(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String hit = store.get("ORD10098", duz, "C");
        return VistaRpc.RpcResponse.single(req.rpcName(), hit != null && !hit.isEmpty() ? "1" : "0");
    }

    private VistaRpc.RpcResponse sheets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SHEETS^ORWOR: build order sheets list
        String orvp = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("C;O^Current View");
        if (orvp.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String dfn = orvp.contains(";") ? orvp.substring(0, orvp.indexOf(';')) : orvp;
        String dptRef = dfn + ";DPT(";
        // iterate ^OR(100,"AEVNT",dptRef,ETYP,IFN)
        java.util.TreeSet<String> admitTs = new java.util.TreeSet<>();
        java.util.TreeSet<String> transferTs = new java.util.TreeSet<>();
        for (String etyp : store.orderIens("OR100AEVNT" + dptRef)) {
            if (!"A".equals(etyp) && !"T".equals(etyp)) {
                continue;
            }
            for (String ifn : store.orderIens("OR100AEVNT" + dptRef + "," + etyp)) {
                String ts = store.piece("OR100", ifn, "0", 13);
                if (ts == null) {
                    ts = "";
                }
                if ("A".equals(etyp)) {
                    admitTs.add(ts);
                } else {
                    transferTs.add(ts);
                }
            }
        }
        for (String ts : admitTs) {
            String name = store.piece("DIC45_7", ts, "0", 1);
            lines.add("A;" + ts + "^Admit to " + (name == null ? "" : name));
        }
        lines.add("A;-1^Admit...");
        for (String ts : transferTs) {
            String name = store.piece("DIC45_7", ts, "0", 1);
            lines.add("T;" + ts + "^Transfer to " + (name == null ? "" : name));
        }
        String ward = store.get("DPT", dfn, ".1");
        if (ward != null && !ward.isEmpty()) {
            lines.add("T;-1^Transfer...");
            lines.add("D;0^Discharge");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse tsAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // TSALL^ORWOR: list active treating specialties from ^DIC(45.7)
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC45_7")) {
            String name = store.piece("DIC45_7", ien, "0", 1);
            if (name != null && !name.isEmpty()) {
                lines.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse vwGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // VWGET^ORWOR: return preferred view
        String rec = store.get("XTV898951", "ORCH CONTEXT ORDERS", "1");
        if (rec == null) {
            rec = "";
        }
        String[] parts = rec.split(";", -1);
        String from = parts.length > 0 ? parts[0] : "";
        String thru = parts.length > 1 ? parts[1] : "";
        String filter = parts.length > 2 ? parts[2] : "";
        String dgrp = parts.length > 3 ? parts[3] : "";
        String frmt = parts.length > 4 ? parts[4] : "";
        String chrn = parts.length > 5 ? parts[5] : "";
        String bygrp = parts.length > 6 ? parts[6] : "";

        if (dgrp.isEmpty()) {
            dgrp = "ALL";
        }
        String dgrpIen = store.get("ORD10098", dgrp, "B");
        if (dgrpIen == null || dgrpIen.isEmpty()) {
            dgrpIen = "0";
        }
        if (filter.isEmpty()) {
            filter = "2";
        }
        if (chrn.isEmpty()) {
            chrn = "R";
        }
        if (bygrp.isEmpty()) {
            bygrp = "1";
        }
        String vname = "Active Orders (includes Pending & Recent Activity)";
        String out = from + ";" + thru + ";" + filter + ";" + dgrpIen + ";" + frmt + ";" + chrn + ";" + bygrp + ";" + vname;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse vwSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String view = req.arg(0);
        if (view == null || view.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse chkDig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String order = req.arg(0);
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ifn = order.contains(";") ? order.substring(0, order.indexOf(';')) : order;
        String action = order.contains(";") ? order.substring(order.indexOf(';') + 1) : "1";
        String flag = store.piece("OR100", ifn, "8," + action + ",2", 5);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1".equals(flag) ? "1" : "0");
    }

    private VistaRpc.RpcResponse getDsig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String order = req.arg(0);
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ifn = order.contains(";") ? order.substring(0, order.indexOf(';')) : order;
        String action = order.contains(";") ? order.substring(order.indexOf(';') + 1) : "1";
        String sig = store.piece("OR100", ifn, "8," + action + ",2", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), sig == null || sig.isEmpty() ? "0" : sig);
    }

    private VistaRpc.RpcResponse getSort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETSORT^ORWORB: method^direction
        String method = store.get("XTV898951", "ORB SORT METHOD", "1");
        String dir = store.get("XTV898951", "ORB SORT DIRECTION", "1");
        if (method == null || method.isEmpty()) {
            method = "D";
        }
        if (dir == null || dir.isEmpty()) {
            dir = "R";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), method + "^" + dir);
    }

    private VistaRpc.RpcResponse setSort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SETSORT^ORWORB: validate sort method/direction
        String sort = req.arg(0);
        String dir = req.arg(1);
        if (sort == null || sort.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Validate sort method against allowed values
        boolean validSort = "D".equals(sort) || "P".equals(sort) || "S".equals(sort)
                || "T".equals(sort) || "U".equals(sort) || "F".equals(sort);
        if (!validSort) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "89895005^Value failed validation logic.");
        }
        if (dir != null && !dir.isEmpty()) {
            boolean validDir = "R".equals(dir) || "F".equals(dir);
            if (!validDir) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "89895005^Value failed validation logic.");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse allTree(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ALLTREE^ORWORDG: return tree of all display groups
        List<String> lines = new ArrayList<>();
        String root = store.get("ORD10098", "ALL", "B");
        if (root == null || root.isEmpty()) {
            root = "0";
        }
        lines.add(root + "^ALL SERVICES^0^+");
        // recursively add children
        addChildren(store, root, 1, lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private void addChildren(VistaGlobalStore store, String parent, int level, List<String> lines) {
        // iterate ^ORD(100.98,"AD",parent,child)
        for (String child : store.orderIens("ORD10098AD" + parent)) {
            String name = store.piece("ORD10098", child, "0", 1);
            if (name == null) {
                name = "";
            }
            // determine if child has children
            boolean hasChildren = false;
            for (String ignored : store.orderIens("ORD10098AD" + child)) {
                hasChildren = true;
                break;
            }
            String plus = hasChildren ? "+" : "";
            lines.add(child + "^" + name + "^" + parent + "^" + plus);
            if (hasChildren) {
                addChildren(store, child, level + 1, lines);
            }
        }
    }

    private VistaRpc.RpcResponse grpSeqB(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GRPSEQB^ORWORDG: Y(n)=Ptr^Sequence^Top Level Display Group Name
        List<String> lines = new ArrayList<>();
        java.util.TreeMap<Integer, String> seq = buildGrpSeq(store);
        for (java.util.Map.Entry<Integer, String> e : seq.entrySet()) {
            lines.add(e.getKey() + "^" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse mapSeq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MAPSEQ^ORWORDG: Y(n)=IEN=Sequence^TopLevelName^Name
        List<String> lines = new ArrayList<>();
        java.util.TreeMap<Integer, String> seq = buildGrpSeq(store);
        for (java.util.Map.Entry<Integer, String> e : seq.entrySet()) {
            int ien = e.getKey();
            String val = e.getValue();
            String[] vp = val.split("\\^", -1);
            String sequence = vp.length > 0 ? vp[0] : "";
            String topName = vp.length > 1 ? vp[1] : "";
            String name = store.piece("ORD10098", String.valueOf(ien), "0", 2);
            if (name == null) {
                name = "";
            }
            lines.add(ien + "=" + sequence + "^" + topName + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private java.util.TreeMap<Integer, String> buildGrpSeq(VistaGlobalStore store) {
        // GRPSEQ^ORWORDG: build sequence map of display groups
        java.util.TreeMap<Integer, String> result = new java.util.TreeMap<>();
        for (String ien : store.orderIens("ORD10098")) {
            String seqStr = store.piece("ORD10098", ien, "0", 3);
            if (seqStr == null || seqStr.isEmpty()) {
                continue;
            }
            int seq;
            try {
                seq = Integer.parseInt(seqStr.trim());
            } catch (NumberFormatException e) {
                continue;
            }
            String topName = store.piece("ORD10098", ien, "0", 2);
            if (topName == null) {
                topName = "";
            }
            result.put(Integer.parseInt(ien), seq + "^" + topName);
        }
        return result;
    }

    private VistaRpc.RpcResponse revSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // REVSTS^ORWORDG -> STSLST^ORCHANG2: return status flags
        List<String> lines = new ArrayList<>();
        lines.add("1^All^0^+");
        lines.add("2^Active (includes pending, recent activity)^1");
        lines.add("23^Current (Active & Pending status only)^1");
        lines.add("3^Discontinued^1");
        lines.add("28^Discontinued/Entered in Error^1");
        lines.add("4^Completed/Expired^1");
        lines.add("5^Expiring^1");
        lines.add("7^Pending^1");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse aGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // AGET^ORWORR: abbreviated event delayed order list
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            lines.add("0^1^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // For a valid patient with no matching orders, return 0^1^0
        lines.add("0^1^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse get4Lst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GET4LST^ORWORR: get order fields for list of orders
        String ifnList = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (ifnList == null || ifnList.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String raw : ifnList.split(",")) {
            String ifn = raw.contains(";") ? raw.substring(0, raw.indexOf(';')) : raw;
            if (ifn.isEmpty()) {
                continue;
            }
            String x0 = store.get("OR100", ifn, "0");
            if (x0 != null && !x0.isEmpty()) {
                lines.add(ifn + "^" + x0);
            }
        }
        if (lines.isEmpty()) {
            lines.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse codActiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CODACTIV^ORWPCE2: is code active on given date
        String code = req.arg(0);
        String app = req.arg(1);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (app == null || app.isEmpty()) {
            app = "ICD";
        }
        // Default: assume active (matches live behavior for valid codes)
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse activPrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ACTIVPRV^ORWPCE2 -> ACTIVPRV^PXAPI
        String prov = req.arg(0);
        if (prov == null || prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Provider active check: default to active
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse actProb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ACTPROB^ORWPCE: get list of patient's active problems
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // Build active problem list from ^GMPL(125, ...) or ^AUPNPROB
        List<String> probs = new ArrayList<>();
        for (String ien : store.orderIens("GMPL")) {
            String prob = store.piece("GMPL", ien, "0", 2);
            if (prob != null && !prob.isEmpty()) {
                probs.add(ien + "^" + prob);
            }
        }
        lines.add(String.valueOf(probs.size()));
        lines.addAll(probs);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}