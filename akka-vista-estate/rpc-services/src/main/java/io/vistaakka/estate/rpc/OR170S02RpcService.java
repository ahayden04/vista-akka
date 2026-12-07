package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S02RpcService implements VistaRpcService {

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
                "ORB SORT METHOD",
                "ORB3UTL DEFER",
                "ORB3UTL GET DESCRIPTION",
                "ORB3UTL GET EXISTING NOTES",
                "ORB3UTL GET NOTIFICATION",
                "ORBCMA1 CHK94",
                "ORBCMA1 FAILDEA",
                "ORBCMA1 ODSLCT",
                "ORBCMA1 SCHALL",
                "ORBCMA32 DRUGMSG",
                "ORBCMA32 FORMALT",
                "ORBCMA32 ISSPLY",
                "ORBCMA32 VALROUTE",
                "ORBSMART ISSMNOT",
                "ORCDLR2 CHECK ALL LC TO WC",
                "ORCHECK ISMONO",
                "ORCNOTE GET TOTAL",
                "ORDDPAPI ADMTIME",
                "ORDDPAPI RLSMSG",
                "ORDEA CSVALUE",
                "ORDEA DEATEXT",
                "ORDEA HASHINFO",
                "ORDEA LNKMSG",
                "ORDEA SIGINFO");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORB SORT METHOD" -> sortMethod(rpc, store);
            case "ORB3UTL DEFER" -> defer(rpc, req);
            case "ORB3UTL GET DESCRIPTION" -> getDescription(rpc, req, store);
            case "ORB3UTL GET EXISTING NOTES" -> getNotes(rpc, req, store);
            case "ORB3UTL GET NOTIFICATION" -> getNotif(rpc, req, store);
            case "ORBCMA1 CHK94" -> chk94(rpc, store);
            case "ORBCMA1 FAILDEA" -> failDea(rpc, req, store);
            case "ORBCMA1 ODSLCT" -> odslct(rpc, req, store);
            case "ORBCMA1 SCHALL" -> schall(rpc, store);
            case "ORBCMA32 DRUGMSG" -> drugMsg(rpc, req, store);
            case "ORBCMA32 FORMALT" -> formAlt(rpc, req, store);
            case "ORBCMA32 ISSPLY" -> isSply(rpc, req, store);
            case "ORBCMA32 VALROUTE" -> valRoute(rpc, req, store);
            case "ORBSMART ISSMNOT" -> isSmNot(rpc, req, store);
            case "ORCDLR2 CHECK ALL LC TO WC" -> checkLcWc(rpc, req);
            case "ORCHECK ISMONO" -> isMono(rpc);
            case "ORCNOTE GET TOTAL" -> getTot(rpc, req, store);
            case "ORDDPAPI ADMTIME" -> admTime(rpc, store);
            case "ORDDPAPI RLSMSG" -> rlsMsg(rpc, store);
            case "ORDEA CSVALUE" -> csValue(rpc, req, store);
            case "ORDEA DEATEXT" -> deaText(rpc, store);
            case "ORDEA HASHINFO" -> hashInfo(rpc, req, store);
            case "ORDEA LNKMSG" -> lnkMsg(rpc, store);
            case "ORDEA SIGINFO" -> sigInfo(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- CANDIDATE 1: ORB SORT METHOD (SORT^ORQORB) ----
    private VistaRpc.RpcResponse sortMethod(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String v = k.xparGet("USR^DIV^SYS^PKG", "ORB SORT METHOD", "1");
        if (v == null || v.isEmpty()) {
            v = "D";
        }
        return VistaRpc.RpcResponse.single(rpc, v);
    }

    private VistaRpc.RpcResponse defer(String rpc, VistaRpc.RpcRequest req) {
        String prov = req.arg(0);
        String alert = req.arg(1);
        String dt = req.arg(2);
        if (prov.isEmpty() || alert.isEmpty() || dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0^Missing provider, alert, or date");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse getDescription(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String alert = req.arg(0);
        String notId = pieceOf(pieceOf(alert, ";", 1), ",", 3);
        if (notId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("UNABLE TO DETERMINE ALERT"));
        }
        String tiuObj = store.piece("ORD10098", notId, "6", 4);
        if (tiuObj == null || tiuObj.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("NO DATA OBJECT SETUP"));
        }
        String objName = store.get("TIU89251", tiuObj, "0");
        if (objName == null || objName.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("NO DATA OBJECT SETUP"));
        }
        String dfn = pieceOf(pieceOf(alert, ";", 1), ",", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("UNABLE TO DETERMINE PATIENT"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("|" + pieceOf(objName, "^", 1) + "|"));
    }

    // ---- CANDIDATE 9: ORB3UTL GET EXISTING NOTES (GETNOTES^ORB3UTL) ----
    private VistaRpc.RpcResponse getNotes(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String doc = req.arg(0);
        String dfn = req.arg(1);
        List<String> out = new ArrayList<>();
        int count = 0;
        if (!doc.isEmpty() && !dfn.isEmpty()) {
            for (String stat : List.of("7", "8")) {
                String cur = "";
                while (!(cur = store.treeOrder("TIU", 1, "8925", "APT", dfn, doc, stat, cur)).isEmpty()) {
                    String ien = cur;
                    String title = nz(store.treePiece("TIU", 1, "8925", ien, "0"));
                    String f1301 = nz(store.treePiece("TIU", 1, "8925", ien, "1301"));
                    String f1211 = nz(store.treePiece("TIU", 1, "8925", ien, "1211"));
                    count++;
                    out.add(ien + "^" + title + "^" + f1301 + "^" + f1211);
                }
            }
        }
        out.add(0, "COUNT=" + count);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getNotif(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String alert = req.arg(0);
        String dfn = pieceOf(alert, ",", 2);
        String ien = pieceOf(alert, ",", 3);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("PROCESS AS SMART NOTIFICATION=0"));
        }
        String smart = store.piece("ORD10098", ien, "6", 1);
        if (smart == null || smart.isEmpty() || "0".equals(smart)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("PROCESS AS SMART NOTIFICATION=0"));
        }
        List<String> out = new ArrayList<>();
        out.add("PROCESS AS SMART NOTIFICATION=1");
        out.add("NOTE TITLE=" + nz(store.piece("ORD10098", ien, "6", 2)));
        out.add("NOTE TITLE IEN=" + nz(store.piece("ORD10098", ien, "6", 2)));
        out.add("NOTIFICATION IEN=" + ien);
        out.add("NOTIFICATION NAME=" + nz(store.piece("ORD10098", ien, "0", 1)));
        out.add("ALLOW ADDENDUM=" + nz(store.piece("ORD10098", ien, "6", 3)));
        out.add("TIU OBJECT=" + nz(store.piece("ORD10098", ien, "6", 4)));
        out.add("DFN=" + dfn);
        out.add("ALERT=" + alert);
        out.add("PATIENT NAME=" + nz(store.piece("DPT", dfn, "0", 1)));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- CANDIDATE 2: ORBCMA1 CHK94 (CHK94^ORBCMA1) ----
    private VistaRpc.RpcResponse chk94(String rpc, VistaGlobalStore store) {
        String ien = store.treeOrder("ORD", 1, "101.41", "B", "PS MEDS", "");
        if (!ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse failDea(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        String prov = req.arg(1);
        String psType = req.arg(2);
        if (oi.isEmpty() || prov.isEmpty() || psType.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String psOi = store.piece("ORD10143", oi, "0", 2);
        if (psOi == null || psOi.isEmpty() || "0".equals(psOi)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String dea = store.piece("VA200", prov, "PS", 3);
        if (dea == null || dea.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- CANDIDATE 6: ORBCMA1 ODSLCT (ODSLCT^ORBCMA1) ----
    private VistaRpc.RpcResponse odslct(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String psType = req.arg(0);
        String loc = req.arg(3);
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        out.add("~Priority");
        // PRIOR: first "DONE" entry in ^ORD(101.42,"B","DONE",...)
        String doneIen = store.treeOrder("ORD", 1, "101.42", "B", "DONE", "");
        String priorVal = "";
        if (!doneIen.isEmpty()) {
            String node0 = nz(store.treeGet("ORD", "101.42", doneIen, "0"));
            priorVal = doneIen + "^" + pieceOf(node0, "^", 2);
        }
        out.add("d" + priorVal);
        out.add("~DispMsg");
        String dispMsg = k.xparGet("ALL", "ORWDPS SUPPRESS DISPENSE MSG", "1");
        String dispNum = "";
        try {
            dispNum = String.valueOf((long) Double.parseDouble(dispMsg.trim()));
        } catch (Exception e) {
            dispNum = "0";
        }
        out.add("d" + dispNum);
        if ("O".equals(psType)) {
            out.add("~Refills");
            out.add("d0^0");
            out.add("~Pickup");
            out.add("d" + defPick(k, loc));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String defPick(VistaKernelLib k, String loc) {
        String x = "";
        if (!loc.isEmpty()) {
            x = k.xparGet("ALL^LOC.`" + loc, "ORWDPS ROUTING DEFAULT", "1");
        }
        if (x == null) {
            x = "";
        }
        if ("C".equals(x)) {
            return "C^in Clinic";
        }
        if ("M".equals(x)) {
            return "M^by Mail";
        }
        if ("W".equals(x)) {
            return "W^at Window";
        }
        if ("N".equals(x)) {
            return "";
        }
        if (x.isEmpty()) {
            return "W^at Window";
        }
        return x;
    }

    private VistaRpc.RpcResponse schall(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("PSRX");
        for (String ien : iens) {
            String name = store.piece("PSRX", ien, "0", 1);
            if ("STAT".equals(name) || "NOW".equals(name)) {
                String exp = nz(store.piece("PSRX", ien, "0", 8));
                String typ = nz(store.piece("PSRX", ien, "0", 5));
                out.add(name + "^" + exp + "^" + typ);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse drugMsg(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "^");
        }
        String x = store.get("PSRX", ien, "0");
        if (x == null) {
            x = "";
        }
        return VistaRpc.RpcResponse.single(rpc, pieceOf(x, "^", 2) + "^" + pieceOf(x, "^", 4));
    }

    // ---- CANDIDATE 3: ORBCMA32 FORMALT (FORMALT^ORBCMA32) ----
    private VistaRpc.RpcResponse formAlt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        for (String oi : iens) {
            String id = store.piece("ORD10143", oi, "ID", 1);
            if (id != null && id.contains(ien)) {
                String name = nz(store.piece("ORD10143", oi, "0", 1));
                out.add(ien + "^^^" + oi + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse isSply(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String v = store.piece("ORD10143", ien, "PS", 5);
        return VistaRpc.RpcResponse.single(rpc, "1".equals(v) ? "1" : "0");
    }

    private VistaRpc.RpcResponse valRoute(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String up = x.toUpperCase();
        List<String> iens = store.orderIens("PSRX");
        for (String ien : iens) {
            String name = nz(store.piece("PSRX", ien, "0", 1));
            String abbr = nz(store.piece("PSRX", ien, "0", 2));
            if (abbr.isEmpty()) {
                abbr = name;
            }
            if (up.equals(name.toUpperCase()) || up.equals(abbr.toUpperCase())) {
                return VistaRpc.RpcResponse.single(rpc, ien + "^" + abbr);
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse isSmNot(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String smart = store.piece("ORD10098", ien, "6", 1);
        return VistaRpc.RpcResponse.single(rpc, "1".equals(smart) ? "1" : "0");
    }

    private VistaRpc.RpcResponse checkLcWc(String rpc, VistaRpc.RpcRequest req) {
        String orders = req.arg(1);
        if (orders.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("~COUNT", "d0"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("~COUNT", "d0"));
    }

    private VistaRpc.RpcResponse isMono(String rpc) {
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse getTot(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        int count = 0;
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String p = store.piece("TIU8925", ien, "ACLPT", 3);
            if (dfn.equals(p)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(rpc, String.valueOf(count));
    }

    // ---- CANDIDATE 7: ORDDPAPI ADMTIME (ADMTIME^ORDDPAPI) ----
    private VistaRpc.RpcResponse admTime(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> wp = k.xparGetWP("SYS", "OR ADMIN TIME HELP TEXT", "1");
        List<String> out = new ArrayList<>();
        if (wp != null) {
            for (String line : wp) {
                out.add(nz(line));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- CANDIDATE 8: ORDDPAPI RLSMSG (RLSMSG^ORDDPAPI) ----
    private VistaRpc.RpcResponse rlsMsg(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> wp = k.xparGetWP("SYS^PKG", "OR RELEASE FORM TEXT", "1");
        List<String> out = new ArrayList<>();
        if (wp != null) {
            for (String line : wp) {
                out.add(nz(line));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse csValue(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orId = req.arg(0);
        if (orId.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String oi = store.piece("OR100", orId, "0", 2);
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ps = store.piece("ORD10143", oi, "PS", 5);
        return VistaRpc.RpcResponse.single(rpc, "1".equals(ps) ? "1" : "0");
    }

    // ---- CANDIDATE 4: ORDEA DEATEXT (DEATEXT^ORDEA) ----
    private VistaRpc.RpcResponse deaText(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> wp = k.xparGetWP("SYS", "OR DEA TEXT", "1");
        List<String> out = new ArrayList<>();
        if (wp != null) {
            for (String line : wp) {
                out.add(nz(line));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hashInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prov = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("PatientName:" + nz(store.piece("DPT", dfn, "0", 1)));
        out.add("PatientAddress:");
        out.add("IssuanceDate:" + VistaGlobalStore.formatFmDate(""));
        out.add("IssuanceInt:");
        out.add("ProviderName:" + nz(store.piece("VA200", prov, "0", 1)));
        out.add("ProviderNumber:" + prov);
        out.add("ProviderAddress:");
        out.add("ProviderAdd1:");
        out.add("DeaNumber:" + nz(store.piece("VA200", prov, "PS", 3)));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- CANDIDATE 5: ORDEA LNKMSG (LNKMSG^ORDEA) ----
    private VistaRpc.RpcResponse lnkMsg(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> wp = k.xparGetWP("DIV^SYS^PKG", "OR DEA PIV LINK MSG", "1");
        List<String> out = new ArrayList<>();
        if (wp != null) {
            for (String line : wp) {
                out.add(nz(line));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- CANDIDATE 10: ORDEA SIGINFO (SIGINFO^ORDEA) ----
    private VistaRpc.RpcResponse sigInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prov = req.arg(1);
        String oroid = req.arg(2);
        String duz2 = req.duz2();
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        // patient name
        out.add(nz(store.piece("DPT", dfn, "0", 1)));
        // date of issuance
        out.add("Date of Issuance: " + VistaKernelLib.fmte(VistaKernelLib.dtFm(), ""));
        // provider name
        String provName = k.diqGet1(200, prov, ".01", "E");
        out.add("Provider: " + nz(provName));
        // provider address (facility address) from file 4
        String inst0 = nz(store.treeGet("DIC", "4", duz2, "0"));
        String inst1 = nz(store.treeGet("DIC", "4", duz2, "1"));
        String name = pieceOf(inst0, "^", 1);
        String line101 = pieceOf(inst1, "^", 1);
        String line102 = pieceOf(inst1, "^", 2);
        String line103 = pieceOf(inst1, "^", 3);
        String city = pieceOf(inst0, "^", 2);
        String line104 = pieceOf(inst1, "^", 4);
        int addrNum = 0;
        String lastLine = null;
        if (!line101.isEmpty()) {
            out.add(line101);
            addrNum++;
            lastLine = line101;
        }
        if (!line102.isEmpty()) {
            out.add(line102);
            addrNum++;
            lastLine = line102;
        }
        if (!line103.isEmpty()) {
            out.add(line103);
            addrNum++;
            lastLine = line103;
        }
        if (!city.isEmpty()) {
            if (lastLine != null) {
                out.set(out.size() - 1, lastLine + ", " + city);
            }
            addrNum++;
        }
        if (!line104.isEmpty()) {
            if (lastLine != null && !city.isEmpty()) {
                out.set(out.size() - 1, out.get(out.size() - 1) + "  " + line104);
            } else if (lastLine != null) {
                out.set(out.size() - 1, lastLine + "  " + line104);
            }
            addrNum++;
        }
        if (addrNum == 0) {
            out.add("No Address on record");
            if (!name.isEmpty()) {
                out.add("for " + name);
            }
        }
        // dea #
        String dea = nz(store.piece("VA200", prov, "PS", 3));
        out.add("DEA: " + dea);
        // *506 override from order
        if (!oroid.isEmpty()) {
            String oid = oroid;
            String deaNode = nz(store.treeGet("OR", "100", oid, "11.1"));
            String deaPiece = pieceOf(deaNode, "^", 1);
            if (!deaPiece.isEmpty()) {
                out.set(out.size() - 1, "DEA: " + deaPiece);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String pieceOf(String str, String delim, int piece) {
        return VistaGlobalStore.pieceOf(str, delim, piece);
    }
}
