package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S37RpcService implements VistaRpcService {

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
                "ORWDGX LOAD",
                "ORWDOR LKSCRN",
                "ORWDPS LOAD",
                "ORWDPS OUTPT",
                "ORWDPS1 DFLTSPLY",
                "ORWDPS2 ADMIN",
                "ORWDPS2 CHKPI",
                "ORWDPS2 DAY2QTY",
                "ORWDPS2 OISLCT",
                "ORWDPS2 QTY2DAY",
                "ORWDPS32 AUTH",
                "ORWDPS32 AUTHNVA",
                "ORWDPS32 DLGSLCT",
                "ORWDPS32 DOSES",
                "ORWDPS32 IVAMT",
                "ORWDPS32 OISLCT",
                "ORWDPS32 VALSCH",
                "ORWDPS33 IVDOSFRM",
                "ORWDX AGAIN",
                "ORWDX DGNM",
                "ORWDX DGRP",
                "ORWDX DLGDEF",
                "ORWDX DLGID",
                "ORWDX FORMID");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDGX LOAD" -> loadGx(req, store);
            case "ORWDOR LKSCRN" -> lkscrn(req, store);
            case "ORWDPS LOAD" -> loadPs(req, store);
            case "ORWDPS OUTPT" -> outpt(req, store);
            case "ORWDPS1 DFLTSPLY" -> dfltsply(req, store);
            case "ORWDPS2 ADMIN" -> admin(req, store);
            case "ORWDPS2 CHKPI" -> chkpi(req, store);
            case "ORWDPS2 DAY2QTY" -> day2qty(req, store);
            case "ORWDPS2 OISLCT" -> oislctPs2(req, store);
            case "ORWDPS2 QTY2DAY" -> qty2day(req, store);
            case "ORWDPS32 AUTH" -> auth(req, store);
            case "ORWDPS32 AUTHNVA" -> authnva(req, store);
            case "ORWDPS32 DLGSLCT" -> dlgslct(req, store);
            case "ORWDPS32 DOSES" -> doses(req, store);
            case "ORWDPS32 IVAMT" -> ivamt(req, store);
            case "ORWDPS32 OISLCT" -> oislctPs32(req, store);
            case "ORWDPS32 VALSCH" -> valsch(req, store);
            case "ORWDPS33 IVDOSFRM" -> ivdosfrm(req, store);
            case "ORWDX AGAIN" -> again(req, store);
            case "ORWDX DGNM" -> dgnm(req, store);
            case "ORWDX DGRP" -> dgrp(req, store);
            case "ORWDX DLGDEF" -> dlgdef(req, store);
            case "ORWDX DLGID" -> dlgid(req, store);
            case "ORWDX FORMID" -> formid(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORWDGX LOAD - list of activity orders (dialog^name)
    private VistaRpc.RpcResponse loadGx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10141");
        int idx = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("ORD10141", ien, "0", 2);
            if (name == null) {
                name = "";
            }
            idx++;
            lines.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array("ORWDGX LOAD", lines);
    }

    // ORWDOR LKSCRN - lookup similar to GENERIC^ORWU
    private VistaRpc.RpcResponse lkscrn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(1);
        String dir = req.arg(2);
        String gbl = req.arg(4);
        if (from == null) {
            from = "";
        }
        boolean forward = !"1".equals(dir) && !"-1".equals(dir) ? true : !"-1".equals(dir);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10141");
        int cnt = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("ORD10141", ien, "0", 2);
            if (name == null) {
                name = "";
            }
            if (forward) {
                if (!from.isEmpty() && name.compareTo(from) < 0) {
                    continue;
                }
            } else {
                if (!from.isEmpty() && name.compareTo(from) > 0) {
                    continue;
                }
            }
            cnt++;
            lines.add(ien + "^" + name);
            if (cnt >= 44) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array("ORWDOR LKSCRN", lines);
    }

    // ORWDPS LOAD - load dialog data for pharmacy order
    private VistaRpc.RpcResponse loadPs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptyp = req.arg(2);
        List<String> lines = new ArrayList<>();
        lines.add("~FORMULTN");
        lines.add("~INSTRUCT");
        lines.add("~ROUTE");
        lines.add("~SCHEDULE");
        lines.add("~PRIORITY");
        lines.add("~MESSAGE");
        if ("O".equals(ptyp)) {
            lines.add("~PICKUP");
            lines.add("~SCSTATUS");
            lines.add("~REFILLS");
        }
        return VistaRpc.RpcResponse.array("ORWDPS LOAD", lines);
    }

    // ORWDPS OUTPT - check restrictions for outpatient meds
    private VistaRpc.RpcResponse outpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prv = req.arg(1);
        if (prv == null || prv.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS OUTPT", "0");
        }
        String name = store.piece("VA200", prv, "20", 2);
        if (name == null || name.isEmpty()) {
            name = store.piece("VA200", prv, "0", 1);
        }
        if (name == null) {
            name = "";
        }
        String auth = store.piece("VA200", prv, "PS", 1);
        String inact = store.piece("VA200", prv, "PS", 4);
        boolean noAuth = auth == null || auth.isEmpty() || "0".equals(auth);
        boolean inactive = inact != null && !inact.isEmpty() && !"0".equals(inact);
        if (noAuth || inactive) {
            return VistaRpc.RpcResponse.single("ORWDPS OUTPT",
                    "1^" + name + " is not authorized to write medication orders.");
        }
        return VistaRpc.RpcResponse.single("ORWDPS OUTPT", "0");
    }

    // ORWDPS1 DFLTSPLY - return days supply given quantity
    private VistaRpc.RpcResponse dfltsply(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String upd = req.arg(1);
        String sch = req.arg(2);
        String oi = req.arg(5);
        int doses = countPieces(upd);
        if (doses <= 0) {
            return VistaRpc.RpcResponse.single("ORWDPS1 DFLTSPLY", "");
        }
        String tPkg = "";
        if (oi != null && !oi.isEmpty()) {
            tPkg = store.piece("ORD10143", oi, "0", 2);
            if (tPkg == null) {
                tPkg = "";
            }
        }
        if (!tPkg.contains("PS")) {
            return VistaRpc.RpcResponse.single("ORWDPS1 DFLTSPLY", "");
        }
        // Simplified: default days supply derived from dose count
        return VistaRpc.RpcResponse.single("ORWDPS1 DFLTSPLY", String.valueOf(doses));
    }

    // ORWDPS2 ADMIN - return administration time info
    private VistaRpc.RpcResponse admin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        String loc = req.arg(4);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS2 ADMIN", "");
        }
        String ward = store.get("DPT", dfn, ".1");
        if (ward == null || ward.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS2 ADMIN", "");
        }
        String locIen = "";
        if (loc != null && !loc.isEmpty()) {
            String v = store.get("SC", loc, "42");
            if (v != null && !v.isEmpty()) {
                locIen = v;
            }
        }
        return VistaRpc.RpcResponse.single("ORWDPS2 ADMIN", locIen);
    }

    // ORWDPS2 CHKPI - return pre-existing patient instructions
    private VistaRpc.RpcResponse chkpi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String odifn = req.arg(1);
        if (odifn == null || odifn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS2 CHKPI", "");
        }
        String val = store.get("OR100", odifn, "4.5");
        if (val == null) {
            val = "";
        }
        return VistaRpc.RpcResponse.single("ORWDPS2 CHKPI", val);
    }

    // ORWDPS2 DAY2QTY - return qty for days supply
    private VistaRpc.RpcResponse day2qty(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String day = req.arg(1);
        String upd = req.arg(2);
        int doses = countPieces(upd);
        if (doses <= 0) {
            return VistaRpc.RpcResponse.single("ORWDPS2 DAY2QTY", "");
        }
        long days = parseLong(day);
        if (days <= 0) {
            return VistaRpc.RpcResponse.single("ORWDPS2 DAY2QTY", "");
        }
        long qty = days * doses;
        return VistaRpc.RpcResponse.single("ORWDPS2 DAY2QTY", String.valueOf(qty));
    }

    // ORWDPS2 OISLCT - defaults for pharmacy orderable item
    private VistaRpc.RpcResponse oislctPs2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(1);
        String pstype = req.arg(2);
        List<String> lines = new ArrayList<>();
        String medName = "";
        if (oi != null && !oi.isEmpty()) {
            medName = store.piece("ORD10143", oi, "0", 1);
            if (medName == null) {
                medName = "";
            }
        }
        lines.add("~Medication");
        lines.add("d" + (oi == null ? "" : oi) + "^" + medName);
        lines.add("~Verb");
        lines.add("d");
        lines.add("~Preposition");
        lines.add("d");
        if ("Y".equals(req.arg(4))) {
            lines.add("~PtInstr");
        }
        lines.add("~AllDoses");
        if ("U".equals(pstype)) {
            lines.add("~Dispense");
        }
        return VistaRpc.RpcResponse.array("ORWDPS2 OISLCT", lines);
    }

    // ORWDPS2 QTY2DAY - return days supply given quantity
    private VistaRpc.RpcResponse qty2day(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qty = req.arg(1);
        String upd = req.arg(2);
        int doses = countPieces(upd);
        if (doses <= 0) {
            return VistaRpc.RpcResponse.single("ORWDPS2 QTY2DAY", "");
        }
        long q = parseLong(qty);
        if (q <= 0) {
            return VistaRpc.RpcResponse.single("ORWDPS2 QTY2DAY", "");
        }
        long days = q / doses;
        return VistaRpc.RpcResponse.single("ORWDPS2 QTY2DAY", String.valueOf(days));
    }

    // ORWDPS32 AUTH - check restrictions for inpatient meds
    private VistaRpc.RpcResponse auth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prv = req.arg(1);
        if (prv == null || prv.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS32 AUTH", "0");
        }
        String name = store.piece("VA200", prv, "20", 2);
        if (name == null || name.isEmpty()) {
            name = store.piece("VA200", prv, "0", 1);
        }
        if (name == null) {
            name = "";
        }
        String auth = store.piece("VA200", prv, "PS", 1);
        String inact = store.piece("VA200", prv, "PS", 4);
        boolean noAuth = auth == null || auth.isEmpty() || "0".equals(auth);
        boolean inactive = inact != null && !inact.isEmpty() && !"0".equals(inact);
        if (noAuth || inactive) {
            return VistaRpc.RpcResponse.single("ORWDPS32 AUTH",
                    "1^" + name + " is not authorized to write medication orders.");
        }
        return VistaRpc.RpcResponse.single("ORWDPS32 AUTH", "0");
    }

    // ORWDPS32 AUTHNVA - check restrictions for non-VA meds
    private VistaRpc.RpcResponse authnva(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prv = req.arg(1);
        if (prv == null || prv.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS32 AUTHNVA", "0");
        }
        String name = store.piece("VA200", prv, "20", 2);
        if (name == null || name.isEmpty()) {
            name = store.piece("VA200", prv, "0", 1);
        }
        if (name == null) {
            name = "";
        }
        String auth = store.piece("VA200", prv, "PS", 1);
        String inact = store.piece("VA200", prv, "PS", 4);
        boolean noAuth = auth == null || auth.isEmpty() || "0".equals(auth);
        boolean inactive = inact != null && !inact.isEmpty() && !"0".equals(inact);
        if (noAuth || inactive) {
            return VistaRpc.RpcResponse.single("ORWDPS32 AUTHNVA",
                    "1^" + name + " is not authorized to write medication orders.");
        }
        return VistaRpc.RpcResponse.single("ORWDPS32 AUTHNVA", "0");
    }

    // ORWDPS32 DLGSLCT - default lists for order dialogs
    private VistaRpc.RpcResponse dlgslct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pstype = req.arg(0);
        List<String> lines = new ArrayList<>();
        if ("F".equals(pstype)) {
            lines.add("~ShortList");
            lines.add("~Priorities");
            lines.add("~Route");
            return VistaRpc.RpcResponse.array("ORWDPS32 DLGSLCT", lines);
        }
        lines.add("~ShortList");
        lines.add("~Priorities");
        if ("O".equals(pstype)) {
            lines.add("~Pickup");
            lines.add("~SCStatus");
        }
        return VistaRpc.RpcResponse.array("ORWDPS32 DLGSLCT", lines);
    }

    // ORWDPS32 DOSES - return doses for an orderable item
    private VistaRpc.RpcResponse doses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS32 DOSES", lines);
        }
        String psoi = store.piece("ORD10143", oi, "0", 2);
        if (psoi == null || psoi.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS32 DOSES", lines);
        }
        // Simplified: return the pharmacy orderable item as a single dose entry
        lines.add(psoi + " ");
        return VistaRpc.RpcResponse.array("ORWDPS32 DOSES", lines);
    }

    // ORWDPS32 IVAMT - return UNITS^AMOUNT for IV solutions
    private VistaRpc.RpcResponse ivamt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orwtyp = req.arg(2);
        if ("A".equals(orwtyp)) {
            return VistaRpc.RpcResponse.single("ORWDPS32 IVAMT",
                    "ML^LITER^MCG^MG^GM^UNITS^IU^MEQ^MM^MU^THOUU^MG-PE^NANOGRAM^MMOL");
        }
        if ("B".equals(orwtyp)) {
            return VistaRpc.RpcResponse.single("ORWDPS32 IVAMT", "ML");
        }
        return VistaRpc.RpcResponse.single("ORWDPS32 IVAMT", "");
    }

    // ORWDPS32 OISLCT - defaults for pharmacy orderable items
    private VistaRpc.RpcResponse oislctPs32(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("~Dispense");
        lines.add("~Instruct");
        lines.add("~Route");
        lines.add("~Message");
        return VistaRpc.RpcResponse.array("ORWDPS32 OISLCT", lines);
    }

    // ORWDPS32 VALSCH - validate a schedule
    private VistaRpc.RpcResponse valsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(1);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS32 VALSCH", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDPS32 VALSCH", "1");
    }

    // ORWDPS33 IVDOSFRM - IV dose form defaults
    private VistaRpc.RpcResponse ivdosfrm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String orderIds = req.arg(1);
        if (orderIds == null || orderIds.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS33 IVDOSFRM", lines);
        }
        String[] ids = orderIds.split("\\^");
        for (String id : ids) {
            if (id == null || id.isEmpty()) {
                continue;
            }
            String poi = store.piece("ORD10143", id, "0", 2);
            if (poi == null || poi.isEmpty() || "0".equals(poi)) {
                continue;
            }
            lines.add(poi);
        }
        return VistaRpc.RpcResponse.array("ORWDPS33 IVDOSFRM", lines);
    }

    // ORWDX AGAIN - return true to keep dlg for another order
    private VistaRpc.RpcResponse again(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX AGAIN", "1");
        }
        String v = store.piece("ORD10141", dlg, "0", 9);
        if (v == null || v.isEmpty() || "0".equals(v)) {
            return VistaRpc.RpcResponse.single("ORWDX AGAIN", "1");
        }
        return VistaRpc.RpcResponse.single("ORWDX AGAIN", "0");
    }

    // ORWDX DGNM - display grp pointer for name
    private VistaRpc.RpcResponse dgnm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nm = req.arg(1);
        if (nm == null || nm.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX DGNM", "0");
        }
        List<String> iens = store.searchByNamePrefix("ORD10098", nm, 1);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX DGNM", "0");
        }
        return VistaRpc.RpcResponse.single("ORWDX DGNM", iens.get(0));
    }

    // ORWDX DGRP - display grp pointer for a dlg
    private VistaRpc.RpcResponse dgrp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX DGRP", "");
        }
        String ien;
        if (dlg.startsWith("`")) {
            ien = dlg.substring(1);
        } else {
            List<String> found = store.searchByNamePrefix("ORD10141", dlg, 1);
            if (found == null || found.isEmpty()) {
                return VistaRpc.RpcResponse.single("ORWDX DGRP", "");
            }
            ien = found.get(0);
        }
        String val = store.piece("ORD10141", ien, "0", 5);
        return VistaRpc.RpcResponse.single("ORWDX DGRP", val == null ? "" : val);
    }

    // ORWDX DLGDEF - format mapping for a dlg
    private VistaRpc.RpcResponse dlgdef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDX DLGDEF", lines);
        }
        String name = store.piece("ORD10141", dlg, "0", 2);
        if (name == null) {
            name = "";
        }
        lines.add(dlg + "^" + name);
        return VistaRpc.RpcResponse.array("ORWDX DLGDEF", lines);
    }

    // ORWDX DLGID - return dlg IEN for order
    private VistaRpc.RpcResponse dlgid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(1);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX DLGID", "0");
        }
        String val = store.piece("OR100", orifn, "0", 5);
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX DLGID", "0");
        }
        String file = VistaGlobalStore.pieceOf(val, ";", 2);
        if ("ORD(101.41,".equals(file)) {
            String ien = VistaGlobalStore.pieceOf(val, ";", 1);
            return VistaRpc.RpcResponse.single("ORWDX DLGID", ien == null ? "0" : ien);
        }
        return VistaRpc.RpcResponse.single("ORWDX DLGID", "0");
    }

    // ORWDX FORMID - base dlg FormID for an order
    private VistaRpc.RpcResponse formid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(1);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX FORMID", "0");
        }
        String dlg = store.piece("OR100", orifn, "0", 5);
        if (dlg == null || dlg.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX FORMID", "0");
        }
        String file = VistaGlobalStore.pieceOf(dlg, ";", 2);
        if (!"ORD(101.41,".equals(file)) {
            return VistaRpc.RpcResponse.single("ORWDX FORMID", "0");
        }
        String ien = VistaGlobalStore.pieceOf(dlg, ";", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDX FORMID", "0");
        }
        String formId = store.piece("ORD10141", ien, "0", 1);
        return VistaRpc.RpcResponse.single("ORWDX FORMID", formId == null ? "0" : formId);
    }

    private static int countPieces(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '^') {
                count++;
            }
        }
        return count;
    }

    private static long parseLong(String s) {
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