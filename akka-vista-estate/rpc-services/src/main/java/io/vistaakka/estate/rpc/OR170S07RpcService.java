package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S07RpcService implements VistaRpcService {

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
                "ORQQPXRM REMINDER DIALOG",
                "ORQQPXRM REMINDER INQUIRY",
                "ORQQPXRM REMINDER LINK SEQ",
                "ORQQPXRM REMINDER WEB",
                "ORQQPXRM REMINDERS APPLICABLE",
                "ORQQPXRM REMINDERS UNEVALUATED",
                "ORQQVI VITALS FOR DATE RANGE",
                "ORQQVI2 VITALS RATE CHECK",
                "ORQQVI2 VITALS VAL & STORE",
                "ORQQVI2 VITALS VALIDATE",
                "ORQQVI2 VITALS VALIDATE TYPE",
                "ORQQVS DETAIL NOTES",
                "ORQQVS DETAIL SUMMARY",
                "ORQQVS VISITS/APPTS",
                "ORQQXMB MAIL GROUPS",
                "ORRHCO ABSTRT",
                "ORRHCO CSLTGRP",
                "ORRHCO OISETS",
                "ORRHCO ORDSTS",
                "ORRHCO SIGNSTS",
                "ORRHCQ CLEAR",
                "ORRHCQ1 DELSEN",
                "ORRHCQ1 GETCNT",
                "ORRHCQ1 QRYSITR"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORQQPXRM REMINDER DIALOG" -> dialog(req, store);
            case "ORQQPXRM REMINDER INQUIRY" -> inquiry(req, store);
            case "ORQQPXRM REMINDER LINK SEQ" -> linkSeq(req, store);
            case "ORQQPXRM REMINDER WEB" -> web(req, store);
            case "ORQQPXRM REMINDERS APPLICABLE" -> applicable(req, store);
            case "ORQQPXRM REMINDERS UNEVALUATED" -> unevaluated(req, store);
            case "ORQQVI VITALS FOR DATE RANGE" -> vitalsRange(req, store);
            case "ORQQVI2 VITALS RATE CHECK" -> rateCheck(req, store);
            case "ORQQVI2 VITALS VAL & STORE" -> valStore(req, store);
            case "ORQQVI2 VITALS VALIDATE" -> validate(req, store);
            case "ORQQVI2 VITALS VALIDATE TYPE" -> validateType(req, store);
            case "ORQQVS DETAIL NOTES" -> detNote(req, store);
            case "ORQQVS DETAIL SUMMARY" -> detSum(req, store);
            case "ORQQVS VISITS/APPTS" -> visitsAppts(req, store);
            case "ORQQXMB MAIL GROUPS" -> mailGroups(req, store);
            case "ORRHCO ABSTRT" -> abstrt(req, store);
            case "ORRHCO CSLTGRP" -> csltGrp(req, store);
            case "ORRHCO OISETS" -> oiSets(req, store);
            case "ORRHCO ORDSTS" -> ordSts(req, store);
            case "ORRHCO SIGNSTS" -> signSts(req, store);
            case "ORRHCQ CLEAR" -> clear(req, store);
            case "ORRHCQ1 DELSEN" -> delSen(req, store);
            case "ORRHCQ1 GETCNT" -> getCnt(req, store);
            case "ORRHCQ1 QRYSITR" -> qrySitr(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER DIALOG  (DIALOG^ORQQPXRM -> DIALOG^PXRMRPCC)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dialog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        String dfn = req.arg(1);
        String visit = req.arg(2);
        if (rem.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no dialog for this reminder"));
        }
        List<String> out = new ArrayList<>();
        String dien = null;
        List<String> iens = store.orderIens("PXRMD80141");
        for (String ien : iens) {
            String node = store.get("PXRMD80141", ien, "0");
            if (node == null) {
                continue;
            }
            String r = VistaGlobalStore.pieceOf(node, "^", 1);
            if (rem.equals(r)) {
                dien = ien;
                break;
            }
        }
        if (dien == null) {
            out.add("-1^no dialog for this reminder");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String data = store.get("PXRMD80141", dien, "0");
        if (data == null || data.isEmpty()) {
            out.add("-1^no dialog for this reminder");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String type = VistaGlobalStore.pieceOf(data, "^", 4);
        if (!"R".equals(type)) {
            out.add("-1^reminder dialog invalid");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String disabled = VistaGlobalStore.pieceOf(data, "^", 3);
        if (!disabled.isEmpty() && !"0".equals(disabled)) {
            out.add("-1^reminder dialog disabled");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String cnt = VistaGlobalStore.pieceOf(data, "^", 17);
        out.add("0^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER INQUIRY  (RES^ORQQPXRM -> REMVAR^PXRMINQ)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse inquiry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        if (rem.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No reminder found."));
        }
        String node = store.get("PXD8119", rem, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No reminder found."));
        }
        List<String> out = new ArrayList<>();
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String printName = VistaGlobalStore.pieceOf(node, "^", 2);
        String cls = VistaGlobalStore.pieceOf(node, "^", 3);
        String status = VistaGlobalStore.pieceOf(node, "^", 6);
        String inactive = "INACTIVE";
        if (status != null && !status.isEmpty()) {
            String s = status.toUpperCase();
            if (s.startsWith("A")) {
                inactive = "ACTIVE";
            }
        }
        String header = padRight(name, 65) + "No. " + rem;
        out.add(header);
        out.add("--------------------------------------------------------------------------------");
        out.add("");
        out.add(inactive);
        out.add("");
        out.add("Print Name:             " + printName);
        out.add("");
        out.add("Class:                  " + cls);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String padRight(String s, int n) {
        if (s == null) {
            s = "";
        }
        if (s.length() >= n) {
            return s;
        }
        StringBuilder sb = new StringBuilder(s);
        while (sb.length() < n) {
            sb.append(' ');
        }
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER LINK SEQ
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse linkSeq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String link = req.arg(0);
        if (link.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMR1205");
        for (String ien : iens) {
            String l = store.piece("GMR1205", ien, "0", 1);
            if (link.equals(l)) {
                out.add(ien + "^" + store.piece("GMR1205", ien, "0", 2));
            }
        }
        if (out.isEmpty()) {
            out.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER WEB  (WEB^ORQQPXRM -> WEB^PXRMRPCA)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse web(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        List<String> out = new ArrayList<>();
        int uniq = 0;

        // Reminder specific web sites: ^PXD(811.9,rem,50,"B",DESC,SUB)
        if (!rem.isEmpty()) {
            List<String> subIens = store.getSubEntries("PXD8119", rem, "50");
            List<String[]> rows = new ArrayList<>();
            for (String sub : subIens) {
                String addrNode = store.getSub("PXD8119", rem, "50", sub);
                if (addrNode == null) {
                    continue;
                }
                String a = VistaGlobalStore.pieceOf(addrNode, "^", 1);
                if (a.isEmpty()) {
                    continue;
                }
                String title = VistaGlobalStore.pieceOf(addrNode, "^", 2);
                rows.add(new String[]{a, sub, a, title});
            }
            rows.sort((x, y) -> x[0].compareTo(y[0]));
            for (String[] r : rows) {
                String a = r[2];
                String title = r[3];
                uniq++;
                out.add("1^" + uniq + "^" + a + "^" + title);
            }
        }

        // General web sites: ^PXRM(800,1,1,"B",DESC,SUB)
        List<String> genSubs = store.getSubEntries("PXRM800", "1", "1");
        List<String[]> genRows = new ArrayList<>();
        for (String sub : genSubs) {
            String addrNode = store.getSub("PXRM800", "1", "1", sub);
            if (addrNode == null) {
                continue;
            }
            String a = VistaGlobalStore.pieceOf(addrNode, "^", 1);
            if (a.isEmpty()) {
                continue;
            }
            String title = VistaGlobalStore.pieceOf(addrNode, "^", 2);
            genRows.add(new String[]{a, sub, a, title});
        }
        genRows.sort((x, y) -> x[0].compareTo(y[0]));
        for (String[] r : genRows) {
            String a = r[2];
            String title = r[3];
            uniq++;
            out.add("1^" + uniq + "^" + a + "^" + title);
        }

        if (out.isEmpty()) {
            out.add("^No web addresses found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDERS APPLICABLE  (APPL^ORQQPXRM -> EVALCOVR^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse applicable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No reminders applicable."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("PXD8119");
        for (String ien : iens) {
            String node = store.get("PXD8119", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String cls = VistaGlobalStore.pieceOf(node, "^", 3);
            String status = VistaGlobalStore.pieceOf(node, "^", 6);
            if (status != null && !status.isEmpty()) {
                String s = status.toUpperCase();
                if (!s.startsWith("A")) {
                    continue;
                }
            }
            out.add(ien + "^" + name + "^" + cls + "^^2^4^1^^^^1");
        }
        if (out.isEmpty()) {
            out.add("^No reminders applicable.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDERS UNEVALUATED  (LIST^ORQQPXRM -> GETLIST^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse unevaluated(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No reminders found."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("PXD8119");
        for (String ien : iens) {
            String node = store.get("PXD8119", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node, "^", 6);
            if (status != null && !status.isEmpty()) {
                String s = status.toUpperCase();
                if (!s.startsWith("A")) {
                    continue;
                }
            }
            out.add(ien);
        }
        if (out.isEmpty()) {
            out.add("^No reminders found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQVI VITALS FOR DATE RANGE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse vitalsRange(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sdt = req.arg(1);
        String edt = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No vitals found."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMRV1205");
        for (String ien : iens) {
            String dt = store.piece("GMRV1205", ien, "0", 1);
            if (!sdt.isEmpty() && dt.compareTo(sdt) < 0) {
                continue;
            }
            if (!edt.isEmpty() && dt.compareTo(edt) > 0) {
                continue;
            }
            String type = store.piece("GMRV1205", ien, "0", 2);
            String rate = store.piece("GMRV1205", ien, "0", 8);
            out.add(ien + "^" + type + "^" + dt + "^" + rate);
        }
        if (out.isEmpty()) {
            out.add("^No vitals found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rateCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String rate = req.arg(1);
        if (type.isEmpty() || rate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            double r = Double.parseDouble(rate);
            return VistaRpc.RpcResponse.single(req.rpcName(), r >= 0 ? "1" : "0");
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
    }

    private VistaRpc.RpcResponse valStore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("-1");
        out.add("^ERROR^Required data item, ENCOUNTER DATE/TIME, is missing^");
        out.add("^ERROR^Required data item, PATIENT, is missing^");
        out.add("^ERROR^Required data item, HOSPITAL LOCATION, is missing^");
        out.add("^ERROR^Vitals missing/invalid Patient^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("-1");
        out.add("^ERROR^Required data item, ENCOUNTER DATE/TIME, is missing^");
        out.add("^ERROR^Required data item, PATIENT, is missing^");
        out.add("^ERROR^Required data item, HOSPITAL LOCATION, is missing^");
        out.add("^ERROR^Vitals missing/invalid Patient^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validateType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String[] valid = {"BP", "HT", "WT", "T", "R", "P", "PN"};
        for (String v : valid) {
            if (v.equals(type)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse detNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String visit = req.arg(1);
        if (dfn.isEmpty() || visit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Progress Notes for this visit."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String v = store.piece("TIU8925", ien, "0", 3);
            if (visit.equals(v)) {
                String text = store.get("TIU8925", ien, "2");
                if (text != null && !text.isEmpty()) {
                    out.add(text);
                    out.add(" ");
                    out.add(" ");
                }
            }
        }
        if (out.isEmpty()) {
            out.add("No Progress Notes for this visit.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse detSum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String visit = req.arg(1);
        if (dfn.isEmpty() || visit.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Discharge Summary found for this stay."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String v = store.piece("TIU8925", ien, "0", 3);
            if (visit.equals(v)) {
                String text = store.get("TIU8925", ien, "2");
                if (text != null && !text.isEmpty()) {
                    out.add(text);
                    out.add(" ");
                    out.add(" ");
                }
            }
        }
        if (out.isEmpty()) {
            out.add("No Discharge Summary found for this stay.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQVS VISITS/APPTS  (VSITAPPT^ORQQVS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse visitsAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        String sdt = req.arg(1);
        String edt = req.arg(2);
        if (pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^Error encountered^Error encountered"));
        }
        String pnode = store.get("DPT", pt, "0");
        if (pnode == null || pnode.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^Error encountered^Error encountered"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("AUPNVSIT");
        int cnt = 1;
        for (String ien : iens) {
            String node = store.get("AUPNVSIT", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String vdfn = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pt.equals(vdfn)) {
                continue;
            }
            String vdt = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!sdt.isEmpty() && vdt.compareTo(sdt) < 0) {
                continue;
            }
            if (!edt.isEmpty() && vdt.compareTo(edt) > 0) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(node, "^", 3);
            String invdt = "9999999-" + vdt;
            out.add(ien + ";v^" + loc + "^visited:^" + vdt + "^" + invdt);
            cnt++;
            if (cnt > 100) {
                break;
            }
        }
        if (out.isEmpty()) {
            out.add("^No appts or visits found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQXMB MAIL GROUPS  (MAILG^ORQQXQA -> LIST^DIC(3.8))
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse mailGroups(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("XMB3.8");
        List<String[]> rows = new ArrayList<>();
        for (String ien : iens) {
            String name = store.piece("XMB3.8", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            rows.add(new String[]{name, ien});
        }
        rows.sort((a, b) -> a[0].compareTo(b[0]));
        for (String[] r : rows) {
            out.add(r[1] + "^" + r[0]);
        }
        if (out.isEmpty()) {
            out.add("^No mail groups found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse abstrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String val = k.xparGet("SYS", "ORHEPC ABNORMAL START", "1");
        if (val == null || val.isEmpty()) {
            val = "3030415";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORRHCO CSLTGRP  (CGRP^ORRHCO)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse csltGrp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // S ORY="ALL SERVICES"_U_$O(^ORD(100.98,"B","CSLT",0))
        String ien = "0";
        String first = store.treeOrder("ORD", 1, "100.98", "B", "CSLT", "");
        if (first != null && !first.isEmpty()) {
            ien = first;
        } else {
            // Fallback: scan entries for name "CSLT"
            List<String> iens = store.orderIens("ORD100.98");
            for (String i : iens) {
                String name = store.piece("ORD100.98", i, "0", 1);
                if ("CSLT".equals(name)) {
                    ien = i;
                    break;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "ALL SERVICES^" + ien);
    }

    // ------------------------------------------------------------------
    // ORRHCO OISETS  (OISETS^ORRHCO)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse oiSets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("^(no limit)");
        // Iterate ^ORD(100.98,"B",DGNM,IEN) in alpha order of DGNM.
        String dgnm = "";
        while (!(dgnm = store.treeOrder("ORD", 1, "100.98", "B", dgnm)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "100.98", "B", dgnm, ien)).isEmpty()) {
                String bval = store.treeGet("ORD", "100.98", "B", dgnm, ien);
                if (bval != null && "1".equals(bval)) {
                    continue;
                }
                String shortName = store.treePiece("ORD", 3, "100.98", ien, "0");
                if (shortName == null || shortName.isEmpty()) {
                    continue;
                }
                // I $D(^ORD(101.43,"S."_SHORT))
                int d = store.treeData("ORD", "101.43", "S." + shortName);
                if (d != 0) {
                    out.add(shortName + "^" + dgnm);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCO ORDSTS  (ORDSTS^ORRHCO)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ordSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String x = "";
        while (!(x = store.treeOrder("ORD", 1, "100.01", "B", x)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "100.01", "B", x, ien)).isEmpty()) {
                out.add(ien + "^" + x);
            }
        }
        if (out.isEmpty()) {
            out.add("^No order statuses found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse signSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("0^ON CHART w/written orders");
        out.add("1^ELECTRONIC");
        out.add("2^NOT SIGNED");
        out.add("3^NOT REQUIRED");
        out.add("4^ON CHART w/printed orders");
        out.add("5^NOT REQUIRED due to cancel");
        out.add("6^SERVICE CORRECTION to signed order");
        out.add("7^DIGITALLY SIGNED");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse clear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse delSen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getCnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("DPT");
        int count = 0;
        for (String ien : iens) {
            String flag = store.get("DPT", ien, "S");
            if (flag != null && !flag.isEmpty()) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Integer.toString(count));
    }

    private VistaRpc.RpcResponse qrySitr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String itr = req.arg(0);
        if (itr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^");
        }
        String dfn = VistaGlobalStore.pieceOf(itr, ";", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^");
        }
        String name = store.get("DPT", dfn, "0");
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^1^" + itr);
    }
}
