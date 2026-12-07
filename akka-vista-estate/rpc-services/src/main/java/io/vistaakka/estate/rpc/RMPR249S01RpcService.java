package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RMPR249S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RMPR";
    }

    @Override
    public int packageIen() {
        return 249;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "RMPR CHECK PROS PATIENT",
                "RMPR CLINIC ENROLLMENT",
                "RMPR CLINIC LETTER DISPLAY",
                "RMPR CLINIC LETTER LIST",
                "RMPR CPRS DISPLAY",
                "RMPR CRITICAL COM",
                "RMPR DIS LIST",
                "RMPR DIS LIST 660",
                "RMPR LAST PT MOVEMENTS",
                "RMPR PENDING APPOINTMENTS",
                "RMPR PFFS INS",
                "RMPR TRANS HISA",
                "RMPR TRANS HOME O2",
                "RMPR TRANS LIST",
                "RMPR VIEW REQ",
                "RMPR VIEW REQ COMP NOTE",
                "RMPR VIEW REQ DESC",
                "RMPR VIEW REQ IA NOTE",
                "RMPR MANAGER COMMENT",
                "RMPR NPPD LIST",
                "RMPR NPPD LIST X",
                "RMPR OWL WORK ORDER LIST",
                "RMPR PC PO PRINT",
                "RMPR PFFS LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "RMPR CHECK PROS PATIENT" -> checkProsPatient(req, store);
            case "RMPR CLINIC ENROLLMENT" -> clinicEnrollment(req, store);
            case "RMPR CLINIC LETTER DISPLAY" -> clinicLetterDisplay(req, store);
            case "RMPR CLINIC LETTER LIST" -> clinicLetterList(req, store);
            case "RMPR CPRS DISPLAY" -> cprsDisplay(req, store);
            case "RMPR CRITICAL COM" -> criticalCom(req, store);
            case "RMPR DIS LIST" -> disList(req, store, "668");
            case "RMPR DIS LIST 660" -> disList(req, store, "660");
            case "RMPR LAST PT MOVEMENTS" -> lastPtMovements(req, store);
            case "RMPR PENDING APPOINTMENTS" -> pendingAppointments(req, store);
            case "RMPR PFFS INS" -> pffsIns(req, store);
            case "RMPR TRANS HISA" -> transList(req, store, "HISA");
            case "RMPR TRANS HOME O2" -> transList(req, store, "O2");
            case "RMPR TRANS LIST" -> transList(req, store, "ALL");
            case "RMPR VIEW REQ" -> viewReq(req, store);
            case "RMPR VIEW REQ COMP NOTE" -> viewReqSub(req, store, "4");
            case "RMPR VIEW REQ DESC" -> viewReqSub(req, store, "2");
            case "RMPR VIEW REQ IA NOTE" -> viewReqSub(req, store, "3");
            case "RMPR MANAGER COMMENT" -> managerComment(req, store);
            case "RMPR NPPD LIST" -> nppdList(req, store);
            case "RMPR NPPD LIST X" -> nppdListX(req, store);
            case "RMPR OWL WORK ORDER LIST" -> owlWorkOrderList(req, store);
            case "RMPR PC PO PRINT" -> pcPoPrint(req, store);
            case "RMPR PFFS LIST" -> pffsList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse checkProsPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient not defined in PROSTHETICS PATIENT FILE please use the option: AP     Add/Edit Patient to Prosthetics and try again.");
        }
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty() || !store.exists("RMPR665", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient not defined in PROSTHETICS PATIENT FILE please use the option: AP     Add/Edit Patient to Prosthetics and try again.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse clinicEnrollment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        List<String> enroll = store.orderIens("VAEN");
        for (String ro : enroll) {
            String e = store.get("VAEN", ro, "E");
            if (e == null || e.isEmpty()) {
                continue;
            }
            lines.add(VistaGlobalStore.pieceOf(e, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(e, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(e, "^", 3));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // EN1^RMPR9CL - graduated Tier-1: read ^RMPR(665.4,IEN,1,sub,0), replace "TAB" pieces with 4 spaces,
    // strip "|" delimiters, emit each sub-node line.
    private VistaRpc.RpcResponse clinicLetterDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || store.treeData("RMPR", "665.4", ien) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        if (store.treeData("RMPR", "665.4", ien, "1") == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        String rtst = "";
        while (true) {
            rtst = store.treeOrder("RMPR", 1, "665.4", ien, "1", rtst);
            if (rtst == null || rtst.isEmpty()) {
                break;
            }
            String node0 = store.treeGet("RMPR", "665.4", ien, "1", rtst, "0");
            if (node0 == null) {
                continue;
            }
            String[] pieces = node0.split("\\|", -1);
            StringBuilder sb = new StringBuilder();
            for (String p : pieces) {
                if (p.contains("TAB")) {
                    sb.append("    ");
                } else {
                    sb.append(p);
                }
            }
            lines.add(sb.toString());
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clinicLetterList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> letters = store.orderIens("RMPR665.4:AH:" + dfn);
        if (letters.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        for (String da : letters) {
            String p01 = store.piece("RMPR665.4", da, "0", 1);
            String p1 = store.piece("RMPR665.4", da, "0", 1);
            String p4 = store.piece("RMPR665.4", da, "0", 4);
            String p2 = store.piece("RMPR665.4", da, "0", 2);
            String p11 = store.piece("RMPR665.4", da, "0", 11);
            String date = p4 != null && p4.length() > 15 ? p4.substring(0, 15) : (p4 == null ? "" : p4);
            lines.add(da + "^" + nz(p01) + "^" + nz(p1) + "^" + date + "^" + nz(p2) + nz(p11));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cprsDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        String oer = store.piece("RMPR668", da, "0", 15);
        if (oer == null || oer.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        List<String> subs = store.orderIens("GMRCR:DT:" + oer);
        for (String sub : subs) {
            String line = store.get("GMRCR", sub, "DT,0");
            if (line != null && !line.isEmpty()) {
                lines.add(line);
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse criticalCom(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        List<String> subs = store.orderIens("RMPR665:" + dfn + ":30");
        for (String sub : subs) {
            String line = store.get("RMPR665", dfn, "30," + sub);
            if (line != null && !line.isEmpty()) {
                lines.add(line);
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse disList(VistaRpc.RpcRequest req, VistaGlobalStore store, String file) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR" + file, ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING FOUND");
        }
        List<String> recs = store.orderIens("DPT:" + dfn + ":2.04");
        if (recs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING FOUND");
        }
        List<String> lines = new ArrayList<>();
        for (String rec : recs) {
            String p01 = store.get("DPT", dfn, "2.04," + rec + ",.01");
            String p2 = store.get("DPT", dfn, "2.04," + rec + ",2");
            String p3 = store.get("DPT", dfn, "2.04," + rec + ",3");
            lines.add(nz(p01) + "^" + nz(p2) + "^" + nz(p3));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lastPtMovements(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        lines.add(nz(store.get("DPT", dfn, "0")));
        lines.add(nz(store.piece("DPT", dfn, "0", 9)));
        lines.add(nz(store.piece("DPT", dfn, "0", 3)));
        lines.add(nz(store.get("DPT", dfn, "ELIG,7")));
        String vaip1 = store.get("VA200", dfn, "1");
        lines.add(vaip1 != null && !vaip1.isEmpty() ? "1" : "0");
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "2")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "3")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "4")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "5")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "7")), "^", 2)));
        lines.add(nz(store.get("VA200", dfn, "9")));
        String vaip13 = store.get("VA200", dfn, "13");
        lines.add(vaip13 != null && !vaip13.isEmpty() ? "1" : "0");
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "13,2")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "13,1")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "13,3")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "13,4")), "^", 2)));
        lines.add(nz(VistaGlobalStore.pieceOf(nz(store.get("VA200", dfn, "13,5")), "^", 2)));
        lines.add(nz(store.get("VA200", dfn, "13,7")));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pendingAppointments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> appts = store.orderIens("VASD:" + dfn);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        for (String ro : appts) {
            String e = store.get("VASD", ro, "E");
            if (e == null || e.isEmpty()) {
                continue;
            }
            lines.add(VistaGlobalStore.pieceOf(e, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(e, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(e, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(e, "^", 4));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pffsIns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR660", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING FOUND");
        }
        List<String> ins = store.orderIens("IBBAPI:INSUR:" + dfn);
        if (ins.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No Insurance Information");
        }
        List<String> lines = new ArrayList<>();
        for (String x : ins) {
            String insur = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,1")), "^", 2);
            String subid = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,14")), "^", 1);
            String holder = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,12")), "^", 2);
            String cob = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,7")), "^", 2);
            if (cob.length() > 1) {
                cob = cob.substring(0, 1);
            }
            String ind = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,11")), "^", 1);
            String insurG = VistaGlobalStore.pieceOf(nz(store.get("IBBAPI", x, "INSUR,8")), "^", 1);
            lines.add(insur + "^" + subid + "^" + insurG + "^" + holder + "^" + ind + "^" + cob);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse transList(VistaRpc.RpcRequest req, VistaGlobalStore store, String mode) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> trans = store.orderIens("RMPR660:AC:" + dfn);
        if (trans.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        for (String bc : trans) {
            if ("O2".equals(mode) && !store.exists("RMPO665.72", bc)) {
                continue;
            }
            String gn = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", bc, "AMS")), "^", 1);
            String nd = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", bc, "1")), "^", 4);
            if (nd.isEmpty()) {
                nd = "2";
            }
            if (gn.isEmpty()) {
                gn = bc;
            }
            String desc = store.piece("RMPR661.1", nd, "0", 8);
            lines.add(bc + "^" + gn + "^" + nz(desc));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse viewReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmpra = req.arg(0);
        if (rmpra.isEmpty() || !store.exists("RMPR668", rmpra)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        // RESULTS(0) = order date (FM -> mm/dd/yy)
        lines.add(dat1(nz(store.piece("RMPR668", rmpra, "0", 1))));
        // RESULTS(1) = requestor
        String req1 = nz(store.piece("RMPR668", rmpra, "0", 11));
        String who;
        if (!req1.isEmpty()) {
            who = who(store, req1, "", rmpra);
        } else {
            who = who(store, "", "12", rmpra);
        }
        lines.add(nz(who));
        // RESULTS(2) = suspended by
        String susp = nz(store.piece("RMPR668", rmpra, "0", 4));
        if (!susp.isEmpty()) {
            susp = nz(store.piece("VA200", susp, "0", 1));
        }
        lines.add(nz(susp));
        // RESULTS(3) = initial action date
        lines.add(dat1(nz(store.piece("RMPR668", rmpra, "0", 9))));
        // RESULTS(4) = completion date
        String comp = nz(store.piece("RMPR668", rmpra, "0", 5));
        if (!comp.isEmpty()) {
            try {
                if (Double.parseDouble(comp) > 0) {
                    comp = dat1(comp);
                }
            } catch (NumberFormatException ex) {
                // leave as-is
            }
        }
        lines.add(nz(comp));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // EN2/EN3/EN4^RMPR9VR - graduated Tier-1: read ^RMPR(668,RMPRA,node,sub,0) lines.
    private VistaRpc.RpcResponse viewReqSub(VistaRpc.RpcRequest req, VistaGlobalStore store, String node) {
        String rmpra = req.arg(0);
        if (rmpra.isEmpty() || store.treeData("RMPR", "668", rmpra) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        if (store.treeData("RMPR", "668", rmpra, node) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> lines = new ArrayList<>();
        String rmpRd = "";
        while (true) {
            rmpRd = store.treeOrder("RMPR", 1, "668", rmpra, node, rmpRd);
            if (rmpRd == null || rmpRd.isEmpty()) {
                break;
            }
            int rmpRdNum;
            try {
                rmpRdNum = Integer.parseInt(rmpRd.trim());
            } catch (NumberFormatException ex) {
                continue;
            }
            if (rmpRdNum <= 0) {
                continue;
            }
            String line = store.treeGet("RMPR", "668", rmpra, node, rmpRd, "0");
            if (line != null) {
                lines.add(line);
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse managerComment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("RMPR669.9");
        StringBuilder sb = new StringBuilder();
        for (String ien : iens) {
            String c = VistaGlobalStore.pieceOf(nz(store.get("RMPR669.9", ien, "6")), "^", 1);
            sb.append(c);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse nppdList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date1 = req.arg(0);
        String date2 = req.arg(1);
        if (date1.isEmpty() || date2.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("RMPR660:B");
        for (String rmpb : iens) {
            String date = store.piece("RMPR660", rmpb, "B", 1);
            if (date == null || date.isEmpty()) {
                continue;
            }
            String dateOnly = date.contains(".") ? date.substring(0, date.indexOf('.')) : date;
            if (dateOnly.compareTo(date2) > 0) {
                continue;
            }
            String p15 = store.piece("RMPR660", rmpb, "0", 15);
            if (p15 != null && p15.contains("*")) {
                String hstv = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "HSTV1")), "^", 3);
                if (hstv.isEmpty()) {
                    continue;
                }
            }
            String phcpcs = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "1")), "^", 4);
            if (phcpcs.isEmpty() || phcpcs.equals("0")) {
                continue;
            }
            String hdes = store.piece("RMPR661.1", phcpcs, "0", 2);
            String type = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "0")), "^", 4);
            String line;
            if ("X5".indexOf(type.isEmpty() ? ' ' : type.charAt(0)) < 0) {
                line = store.piece("RMPR661.1", phcpcs, "0", 7);
            } else {
                line = store.piece("RMPR661.1", phcpcs, "0", 6);
            }
            String cal = store.piece("RMPR661.1", phcpcs, "0", 8);
            if (cal != null && !cal.isEmpty()) {
                cal = "*";
            }
            String dfn = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "0")), "^", 2);
            String name = store.piece("DPT", dfn, "0", 1);
            lines.add(nz(date) + "^" + nz(dfn) + "^" + nz(name) + "^" + nz(hdes) + "^" + nz(line) + "^" + nz(cal));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse nppdListX(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse owlWorkOrderList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("RMPR664.1");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        List<String> lines = new ArrayList<>();
        for (String wo : iens) {
            String p13 = store.piece("RMPR664.1", wo, "0", 13);
            if (p13 == null || p13.isEmpty()) {
                continue;
            }
            String rmsts = store.piece("RMPR664.1", wo, "0", 17);
            if ("PC".equals(rmsts)) {
                continue;
            }
            if ("CA".equals(rmsts)) {
                rmsts = "X";
            }
            String rmprA = store.piece("RMPR664.1", wo, "0", 8);
            if (rmprA == null || rmprA.isEmpty() || rmprA.equals("0")) {
                continue;
            }
            String stn = store.piece("RMPR668", rmprA, "0", 7);
            String dfn = store.piece("RMPR668", rmprA, "0", 2);
            String name = store.piece("DPT", dfn, "0", 1);
            lines.add(wo + "^" + nz(rmsts) + "^" + nz(stn) + "^" + nz(dfn) + "^" + nz(name));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pcPoPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmprA = req.arg(0);
        String ptr = req.arg(2);
        if (!"WINDOWS".equals(ptr)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        if (rmprA.isEmpty() || !store.exists("RMPR664", rmprA)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        List<String> lines = new ArrayList<>();
        String po = VistaGlobalStore.pieceOf(nz(store.get("RMPR664", rmprA, "4")), "^", 5);
        lines.add("                           OMB Number 2900-0188                    PO#: " + po);
        lines.add("By receiving this purchase order you agree to take appropriate measures to");
        lines.add("secure the information and ensure the confidentiality of the patient information");
        lines.add("is maintained. ORIGINAL PO AND INVOICE MUST BE SUBMITTED TO THE VAMC BELOW");
        String duz = VistaGlobalStore.pieceOf(nz(store.get("RMPR664", rmprA, "0")), "^", 9);
        String duzName = store.piece("VA200", duz, "0", 1);
        lines.add("Requestor: " + nz(duzName));
        String dfn = VistaGlobalStore.pieceOf(nz(store.get("RMPR664", rmprA, "0")), "^", 2);
        String patName = store.piece("DPT", dfn, "0", 1);
        lines.add("Patient: " + nz(patName));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pffsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date1 = req.arg(0);
        String date2 = req.arg(1);
        if (date1.isEmpty() || date2.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("RMPR660:B");
        for (String rmpb : iens) {
            String date = store.piece("RMPR660", rmpb, "B", 1);
            if (date == null || date.isEmpty()) {
                continue;
            }
            String dateOnly = date.contains(".") ? date.substring(0, date.indexOf('.')) : date;
            if (dateOnly.compareTo(date2) > 0) {
                continue;
            }
            String p15 = store.piece("RMPR660", rmpb, "0", 15);
            if (p15 != null && p15.contains("*")) {
                continue;
            }
            String p14 = store.piece("RMPR660", rmpb, "0", 14);
            if (p14 == null || !p14.contains("C")) {
                continue;
            }
            String am3 = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "AM")), "^", 3);
            if (am3.isEmpty()) {
                continue;
            }
            int am3v;
            try {
                am3v = Integer.parseInt(am3.trim());
            } catch (NumberFormatException ex) {
                continue;
            }
            if (am3v < 2) {
                continue;
            }
            String phcpcs = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "1")), "^", 4);
            if (phcpcs.isEmpty() || phcpcs.equals("0")) {
                continue;
            }
            String hdes = store.piece("RMPR661.1", phcpcs, "0", 2);
            String dfn = VistaGlobalStore.pieceOf(nz(store.get("RMPR660", rmpb, "0")), "^", 2);
            String name = store.piece("DPT", dfn, "0", 1);
            lines.add(nz(date) + "^" + nz(dfn) + "^" + nz(name) + "^" + nz(phcpcs) + "^" + nz(hdes));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // DAT1^RMPRUTL1 - convert FM date to mm/dd/yy
    private static String dat1(String x) {
        if (x == null || x.isEmpty()) {
            return "";
        }
        String s = x;
        String mm = s.length() >= 5 ? s.substring(3, 5) : "";
        String dd = s.length() >= 7 ? s.substring(5, 7) : "";
        String yy = s.length() >= 3 ? s.substring(1, 3) : "";
        return mm + "/" + dd + "/" + yy;
    }

    // WHO^RMPREOU - requestor or provider
    private static String who(VistaGlobalStore store, String da, String rl, String rmpra) {
        String who = "";
        if (da == null || da.isEmpty()) {
            who = VistaGlobalStore.pieceOf(nz(store.get("RMPR668", rmpra, "IFC1")), "^", 3);
        }
        if (!who.isEmpty() && rl != null && !rl.isEmpty()) {
            who = trunc(who, rl);
        }
        if (!who.isEmpty()) {
            return who;
        }
        // DIC=200, DR=.01, DIQ(0)="EN" -> external name
        String name = store.piece("VA200", da, "0", 1);
        who = nz(name);
        if (rl != null && !rl.isEmpty()) {
            who = trunc(who, rl);
        }
        return who;
    }

    private static String trunc(String s, String rl) {
        int n;
        try {
            n = Integer.parseInt(rl.trim());
        } catch (NumberFormatException ex) {
            return s;
        }
        if (n <= 0) {
            return s;
        }
        return s.length() > n ? s.substring(0, n) : s;
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}
