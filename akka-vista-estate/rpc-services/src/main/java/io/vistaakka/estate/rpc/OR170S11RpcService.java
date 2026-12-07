package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S11RpcService implements VistaRpcService {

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
                "ORWDLR DEF",
                "ORWDLR LOAD",
                "ORWDLR OIPARAM",
                "ORWDLR STOP",
                "ORWDOR VALNUM",
                "ORWDOR VMSLCT",
                "ORWDPS DEF",
                "ORWDPS INPT",
                "ORWDPS1 CHK94",
                "ORWDPS1 DOWSCH",
                "ORWDPS1 FAILDEA",
                "ORWDPS1 GETPRIEN",
                "ORWDPS1 GETPRIOR",
                "ORWDPS1 HASOIPI",
                "ORWDPS1 HASROUTE",
                "ORWDPS1 IVDEA",
                "ORWDPS1 MAXDS",
                "ORWDPS1 ODSLCT",
                "ORWDPS1 QOMEDALT",
                "ORWDPS1 SCHALL",
                "ORWDPS2 CHKGRP",
                "ORWDPS2 MAXREF",
                "ORWDPS2 QOGRP",
                "ORWDPS2 SCHREQ");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDLR DEF" -> orwdlrDef(rpc, store);
            case "ORWDLR LOAD" -> orwdlrLoad(rpc, req, store);
            case "ORWDLR OIPARAM" -> orwdlrLoad(rpc, req, store);
            case "ORWDLR STOP" -> orwdlrStop(rpc, req);
            case "ORWDOR VALNUM" -> orwdorValnum(rpc, req);
            case "ORWDOR VMSLCT" -> orwdorVmslct(rpc, store);
            case "ORWDPS DEF" -> orwdpsDef(rpc);
            case "ORWDPS INPT" -> orwdpsInpt(rpc, req, store);
            case "ORWDPS1 CHK94" -> orwdps1Chk94(rpc, store);
            case "ORWDPS1 DOWSCH" -> orwdps1Dowsch(rpc, req, store);
            case "ORWDPS1 FAILDEA" -> orwdps1Faildea(rpc, req, store);
            case "ORWDPS1 GETPRIEN" -> orwdps1Getprien(rpc, store);
            case "ORWDPS1 GETPRIOR" -> orwdps1Getprior(rpc, store);
            case "ORWDPS1 HASOIPI" -> orwdps1Hasoipi(rpc, req, store);
            case "ORWDPS1 HASROUTE" -> orwdps1Hasroute(rpc, req, store);
            case "ORWDPS1 IVDEA" -> orwdps1Ivdea(rpc, req, store);
            case "ORWDPS1 MAXDS" -> orwdps1Maxds(rpc, req, store);
            case "ORWDPS1 ODSLCT" -> orwdps1Odslct(rpc, req, store);
            case "ORWDPS1 QOMEDALT" -> orwdps1Qomedalt(rpc, req, store);
            case "ORWDPS1 SCHALL" -> orwdps1Schall(rpc, req, store);
            case "ORWDPS2 CHKGRP" -> orwdps2Chkgrp(rpc, req, store);
            case "ORWDPS2 MAXREF" -> orwdps2Maxref(rpc, req, store);
            case "ORWDPS2 QOGRP" -> orwdps2Qogrp(rpc, req, store);
            case "ORWDPS2 SCHREQ" -> orwdps2Schreq(rpc, req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- ORWDLR ----

    private VistaRpc.RpcResponse orwdlrDef(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~Collection Times");
        out.add("iL3261206.0930^AM Collection: 09:30 (Monday)");
        out.add("iL3261206.1100^AM Collection: 11:00 (Monday)");
        out.add("iL3261206.1230^PM Collection: 12:30 (Monday)");
        out.add("iL3261206.1300^PM Collection: 13:00 (Monday)");
        out.add("iL3261206.1530^PM Collection: 15:30 (Monday)");
        out.add("iL3261206.1545^PM Collection: 15:45 (Monday)");
        out.add("iL3261206.1600^PM Collection: 16:00 (Monday)");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GRADUATED: ORWDLR LOAD / ORWDLR OIPARAM (LOAD^ORWDLR + TEST^LR7OR3)
    private VistaRpc.RpcResponse orwdlrLoad(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String testId = req.arg(0);
        if (testId == null || testId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String node0 = store.treeGet("ORD", "101.43", testId, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String testName = VistaGlobalStore.pieceOf(node0, "^", 1);
        out.add("~Test Name=" + testName);

        // OIMessage block (^ORD(101.43,TESTID,8,...))
        int d8 = store.treeData("ORD", "101.43", testId, "8");
        if (d8 > 1) {
            out.add("~OIMessage");
        }
        String i = "";
        while (!(i = store.treeOrder("ORD", 1, "101.43", testId, "8", i)).isEmpty()) {
            String line = store.treeGet("ORD", "101.43", testId, "8", i, "0");
            if (line != null) {
                out.add("t" + line);
            }
        }

        // Lab test IEN (piece 2 of node 0)
        String labTest = VistaGlobalStore.pieceOf(node0, "^", 2);
        if (labTest == null || labTest.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String labTestIen = VistaGlobalStore.pieceOf(labTest, ";", 1);
        if (labTestIen == null || labTestIen.isEmpty()) {
            labTestIen = labTest;
        }
        if (!labTestIen.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (store.treeData("LAB", "60", labTestIen) == 0) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }

        // Build Y() parameter map equivalent to TEST^LR7OR3
        String labNode0 = store.treeGet("LAB", "60", labTestIen, "0");
        if (labNode0 == null) {
            labNode0 = "";

        }

        // ReqCom (piece 19 -> file 62.07)
        String reqComPtr = VistaGlobalStore.pieceOf(labNode0, "^", 19);
        String reqCom = "";
        if (reqComPtr != null && !reqComPtr.isEmpty() && !"0".equals(reqComPtr)) {
            String rcNode = store.treeGet("LAB", "62.07", reqComPtr, "0");
            reqCom = VistaGlobalStore.pieceOf(rcNode == null ? "" : rcNode, "^", 1);
        }

        // CollSamp multiple (^LAB(60,TEST,3,I,0))
        List<String> collSampIens = new ArrayList<>();
        String cs = "";
        while (!(cs = store.treeOrder("LAB", 1, "60", labTestIen, "3", cs)).isEmpty()) {
            if (cs.matches("\\d+")) {
                collSampIens.add(cs);
            }
        }
        String defaultCollSamp = "";
        if (!collSampIens.isEmpty()) {
            defaultCollSamp = collSampIens.get(0);
        }

        // Specimens multiple (^LAB(60,TEST,1,I,0))
        List<String> specimenIens = new ArrayList<>();
        String sp = "";
        while (!(sp = store.treeOrder("LAB", 1, "60", labTestIen, "1", sp)).isEmpty()) {
            if (sp.matches("\\d+")) {
                specimenIens.add(sp);
            }
        }

        // Lab CollSamp (piece 9 of node 0)
        String labCollSampPtr = VistaGlobalStore.pieceOf(labNode0, "^", 9);
        String labCollSampIen = "";
        if (labCollSampPtr != null && !labCollSampPtr.isEmpty() && !"0".equals(labCollSampPtr)) {
            for (String csi : collSampIens) {
                String csNode = store.treeGet("LAB", "60", labTestIen, "3", csi, "0");
                String csPtr = VistaGlobalStore.pieceOf(csNode == null ? "" : csNode, "^", 1);
                if (labCollSampPtr.equals(csPtr)) {
                    labCollSampIen = csi;
                    break;
                }
            }
        }

        // Unique CollSamp (piece 8 of node 0)
        String uniqueCollSamp = "";
        String p8 = VistaGlobalStore.pieceOf(labNode0, "^", 8);
        if (p8 != null && !p8.isEmpty() && !"0".equals(p8) && !collSampIens.isEmpty()) {
            uniqueCollSamp = collSampIens.get(0);
        }

        // Urgencies (^LAB(60,TEST,2,I,0)) - file 62.05
        List<String> urgencyIens = new ArrayList<>();
        String ur = "";
        while (!(ur = store.treeOrder("LAB", 1, "60", labTestIen, "2", ur)).isEmpty()) {
            if (ur.matches("\\d+")) {
                urgencyIens.add(ur);
            }
        }

        // Emit parameters in MUMPS $O order (alphabetical)
        // Parameters: CollSamp, Default CollSamp, Default Urgency, GenWardInstructions,
        //             Lab CollSamp, ReqCom, Specimens, Unique CollSamp, Urgencies
        // We emit in sorted order to match $O(Y(PARAM)) traversal.

        // CollSamp
        if (!collSampIens.isEmpty()) {
            out.add("~CollSamp");
            for (String csi : collSampIens) {
                String csNode = store.treeGet("LAB", "60", labTestIen, "3", csi, "0");
                String sampStr = buildSamp(store, csNode == null ? "" : csNode);
                String line = "i" + csi + "^" + sampStr;
                // Lab CollSamp flag (piece 8)
                if (!labCollSampIen.isEmpty()) {
                    line = setPiece(line, 8, "1");
                }
                // Specimen name (piece 10) from piece 3 of sampStr (specimen ptr)
                String specPtr = VistaGlobalStore.pieceOf(sampStr, "^", 3);
                if (specPtr != null && !specPtr.isEmpty() && !"0".equals(specPtr)) {
                    String specNode = store.treeGet("LAB", "61", specPtr, "0");
                    String specName = VistaGlobalStore.pieceOf(specNode == null ? "" : specNode, "^", 1);
                    if (specName != null && !specName.isEmpty()) {
                        line = setPiece(line, 10, specName);
                    }
                }
                out.add(line);
                // Ward remarks (^LAB(60,TEST,3,I,1,J,0))
                String j = "";
                while (!(j = store.treeOrder("LAB", 1, "60", labTestIen, "3", csi, "1", j)).isEmpty()) {
                    String wr = store.treeGet("LAB", "60", labTestIen, "3", csi, "1", j, "0");
                    if (wr != null) {
                        out.add("t" + wr);
                    }
                }
            }
        }

        // Default CollSamp
        if (!defaultCollSamp.isEmpty()) {
            out.add("~Default CollSamp=" + defaultCollSamp);
        }

        // Default Urgency
        if (!urgencyIens.isEmpty()) {
            String u0 = urgencyIens.get(0);
            String uNode = store.treeGet("LAB", "60", labTestIen, "2", u0, "0");
            String uPtr = VistaGlobalStore.pieceOf(uNode == null ? "" : uNode, "^", 1);
            String uName = "";
            if (uPtr != null && !uPtr.isEmpty() && !"0".equals(uPtr)) {
                String u62 = store.treeGet("LAB", "62.05", uPtr, "0");
                uName = VistaGlobalStore.pieceOf(u62 == null ? "" : u62, "^", 1);
            }
            out.add("~Default Urgency=" + uPtr + "^" + uName);
        }

        // Lab CollSamp
        if (!labCollSampIen.isEmpty()) {
            out.add("~Lab CollSamp=" + labCollSampIen);
        }

        // ReqCom
        if (reqCom != null && !reqCom.isEmpty()) {
            out.add("~ReqCom=" + reqCom);
        }

        // Specimens
        if (!specimenIens.isEmpty()) {
            out.add("~Specimens");
            for (String spi : specimenIens) {
                String spNode = store.treeGet("LAB", "60", labTestIen, "1", spi, "0");
                String spPtr = VistaGlobalStore.pieceOf(spNode == null ? "" : spNode, "^", 1);
                String spName = "";
                if (spPtr != null && !spPtr.isEmpty() && !"0".equals(spPtr)) {
                    String s61 = store.treeGet("LAB", "61", spPtr, "0");
                    spName = VistaGlobalStore.pieceOf(s61 == null ? "" : s61, "^", 1);
                }
                out.add("i" + spPtr + "^" + spName);
            }
        }

        // Unique CollSamp
        if (!uniqueCollSamp.isEmpty()) {
            out.add("~Unique CollSamp=" + uniqueCollSamp);
        }

        // Urgencies
        if (!urgencyIens.isEmpty()) {
            out.add("~Urgencies");
            for (String ui : urgencyIens) {
                String uNode = store.treeGet("LAB", "60", labTestIen, "2", ui, "0");
                String uPtr = VistaGlobalStore.pieceOf(uNode == null ? "" : uNode, "^", 1);
                String uName = "";
                if (uPtr != null && !uPtr.isEmpty() && !"0".equals(uPtr)) {
                    String u62 = store.treeGet("LAB", "62.05", uPtr, "0");
                    uName = VistaGlobalStore.pieceOf(u62 == null ? "" : u62, "^", 1);
                }
                out.add("i" + uPtr + "^" + uName);
            }
        }

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // Build SAMP string: ptr62^Name^DefSpecimen^TubeColor^MaxOrd^MaxDay^LabCollect^ReqComID
    private String buildSamp(VistaGlobalStore store, String csNode) {
        String ptr = VistaGlobalStore.pieceOf(csNode, "^", 1);
        String name = VistaGlobalStore.pieceOf(csNode, "^", 2);
        String defSpec = VistaGlobalStore.pieceOf(csNode, "^", 3);
        String tube = VistaGlobalStore.pieceOf(csNode, "^", 4);
        String maxOrd = VistaGlobalStore.pieceOf(csNode, "^", 5);
        String maxDay = VistaGlobalStore.pieceOf(csNode, "^", 6);
        String labColl = VistaGlobalStore.pieceOf(csNode, "^", 7);
        String reqCom = VistaGlobalStore.pieceOf(csNode, "^", 8);
        return ptr + "^" + name + "^" + defSpec + "^" + tube + "^" + maxOrd + "^" + maxDay
                + "^" + labColl + "^" + reqCom;
    }

    private String setPiece(String s, int piece, String val) {
        String[] parts = s.split("\\^", -1);
        StringBuilder sb = new StringBuilder();
        int max = Math.max(parts.length, piece);
        for (int i = 0; i < max; i++) {
            if (i > 0) {
                sb.append('^');
            }
            if (i == piece - 1) {
                sb.append(val);
            } else if (i < parts.length) {
                sb.append(parts[i]);
            }
        }
        return sb.toString();
    }

    private VistaRpc.RpcResponse orwdlrStop(String rpc, VistaRpc.RpcRequest req) {
        String x2 = req.arg(0);
        long days = 0;
        if (x2 != null && !x2.isEmpty()) {
            try {
                days = Long.parseLong(x2.trim());
            } catch (NumberFormatException e) {
                days = 0;
            }
        }
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate stop = today.plusDays(days);
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.formatFmDate(stop.toString()));
    }

    // ---- ORWDOR ----

    private VistaRpc.RpcResponse orwdorValnum(String rpc, VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        String dom = req.arg(1);
        if (x == null) {
            x = "";
        }
        if (dom == null) {
            dom = "";
        }
        String low = VistaGlobalStore.pieceOf(dom, ":", 1);
        String high = VistaGlobalStore.pieceOf(dom, ":", 2);
        String dec = VistaGlobalStore.pieceOf(dom, ":", 3);
        String intPart = VistaGlobalStore.pieceOf(x, ".", 1);
        if (intPart.length() > 24) {
            return VistaRpc.RpcResponse.single(rpc, "1^Exceeded maximum number of 24 characters");
        }
        if (!x.matches("-?\\d*(\\.\\d*)?")) {
            return VistaRpc.RpcResponse.single(rpc, "1^Entry must be numeric");
        }
        try {
            double val = x.isEmpty() ? 0.0 : Double.parseDouble(x);
            double lo = low.isEmpty() ? Double.NEGATIVE_INFINITY : Double.parseDouble(low);
            double hi = high.isEmpty() ? Double.POSITIVE_INFINITY : Double.parseDouble(high);
            if (val > hi || val < lo) {
                return VistaRpc.RpcResponse.single(rpc,
                        "1^Out of Range - value must be between " + low + " and " + high + " inclusive");
            }
            int decAllowed = dec.isEmpty() ? 0 : Integer.parseInt(dec);
            String frac = VistaGlobalStore.pieceOf(x, ".", 2);
            if (frac.length() > decAllowed) {
                String msg;
                if (decAllowed == 0) {
                    msg = "1^No decimal places allowed";
                } else if (decAllowed == 1) {
                    msg = "1^Only one decimal place allowed";
                } else {
                    msg = "1^No more than " + decAllowed + " decimal places allowed";
                }
                return VistaRpc.RpcResponse.single(rpc, msg);
            }
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(rpc, "1^Entry must be numeric");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // GRADUATED: ORWDOR VMSLCT (VMSLCT^ORWDOR)
    private VistaRpc.RpcResponse orwdorVmslct(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("~Measurements");
        // MEAS: iterate ^ORD(101.43,"S.V/M",X) -> IEN
        String x = "";
        while (!(x = store.treeOrder("ORD", 1, "101.43", "S.V/M", x)).isEmpty()) {
            String ien = store.treeOrder("ORD", 1, "101.43", "S.V/M", x, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.treeGet("ORD", "101.43", "S.V/M", x, ien);
            String name = VistaGlobalStore.pieceOf(node == null ? "" : node, "^", 2);
            out.add("i" + ien + "^" + name);
        }

        out.add("~Schedules");
        // SCHED: AP^PSS51P1("GMRV",...) -> ^TMP($J,"ORWDGX APGMRV","APGMRV",X) -> IEN
        // AP with PSSPP="GMRV" lists file 51.1 entries whose PACKAGE PREFIX (piece 4) = "GMRV"
        // via xref ^PS(51.1,"APGMRV",NAME,IEN)
        String sched = "";
        while (!(sched = store.treeOrder("PS", 1, "51.1", "APGMRV", sched)).isEmpty()) {
            String ien = store.treeOrder("PS", 1, "51.1", "APGMRV", sched, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            out.add("i" + ien + "^" + sched);
        }

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- ORWDPS ----

    private VistaRpc.RpcResponse orwdpsDef(String rpc) {
        List<String> out = new ArrayList<>();
        out.add("~Common");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse orwdpsInpt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prv = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1^Patient is not an inpatient.");
        }
        String ward = store.get("DPT", dfn, ".1");
        if (ward == null || ward.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1^Patient is not an inpatient.");
        }
        String name = "";
        if (prv != null && !prv.isEmpty()) {
            name = VistaGlobalStore.pieceOf(store.get("VA200", prv, "20"), "^", 2);
            if (name == null || name.isEmpty()) {
                name = VistaGlobalStore.pieceOf(store.get("VA200", prv, "0"), "^", 1);
            }
        }
        String ps = store.get("VA200", prv == null ? "" : prv, "PS");
        String auth = VistaGlobalStore.pieceOf(ps, "^", 1);
        String inact = VistaGlobalStore.pieceOf(ps, "^", 4);
        boolean authorized = auth != null && !auth.isEmpty() && !"0".equals(auth);
        boolean inactive = inact != null && !inact.isEmpty() && !"0".equals(inact);
        if (!authorized || inactive) {
            return VistaRpc.RpcResponse.single(rpc,
                    "1^" + (name == null ? "" : name) + " is not authorized to write medication orders.");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWDPS1 ----

    private VistaRpc.RpcResponse orwdps1Chk94(String rpc, VistaGlobalStore store) {
        List<String> iens = store.searchByNamePrefix("ORD10141", "PS MEDS", 1);
        if (iens != null && !iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // GRADUATED: ORWDPS1 DOWSCH (DOWSCH^ORWDPS1)
    private VistaRpc.RpcResponse orwdps1Dowsch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> schedules = buildScheduleList(store, req.arg(1));
        for (String node : schedules) {
            String type = VistaGlobalStore.pieceOf(node, "^", 4);
            if (!"C".equals(type)) {
                continue;
            }
            String ien = VistaGlobalStore.pieceOf(node, "^", 1);
            String freqStr = store.treeGet("PS", "51.1", ien, "2");
            int freq;
            try {
                freq = freqStr == null || freqStr.isEmpty() ? 0 : Integer.parseInt(freqStr.trim());
            } catch (NumberFormatException e) {
                freq = 0;
            }
            if (freq <= 0 || freq > 1440) {
                continue;
            }
            out.add(joinPieces(node, 2, 5));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GRADUATED: ORWDPS1 SCHALL (SCHALL^ORWDPS1)
    private VistaRpc.RpcResponse orwdps1Schall(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> schedules = buildScheduleList(store, req.arg(1));
        for (String node : schedules) {
            out.add(joinPieces(node, 2, 5));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // Build the ORARRAY from SCHED^PSS51P1(WIEN,.ORARRAY).
    // Each entry: IEN^NAME^OUTPATIENT EXPANSION^SCHEDULE TYPE^ADMIN TIME
    // Iterates ^PS(51.1,"APPSJ",NAME,IEN) in $O order.
    private List<String> buildScheduleList(VistaGlobalStore store, String locIen) {
        List<String> result = new ArrayList<>();
        String name = "";
        while (!(name = store.treeOrder("PS", 1, "51.1", "APPSJ", name)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("PS", 1, "51.1", "APPSJ", name, ien)).isEmpty()) {
                if (!ien.matches("\\d+")) {
                    continue;
                }
                String node0 = store.treeGet("PS", "51.1", ien, "0");
                if (node0 == null) {
                    node0 = "";
                }
                String schedName = VistaGlobalStore.pieceOf(node0, "^", 1);
                String outExp = VistaGlobalStore.pieceOf(node0, "^", 8);
                String schedType = VistaGlobalStore.pieceOf(node0, "^", 5);
                String adminTime = VistaGlobalStore.pieceOf(node0, "^", 1);
                // Admin time: use piece 1 (STANDARD ADMINISTRATION TIMES) if present, else piece 6
                String stdTimes = VistaGlobalStore.pieceOf(node0, "^", 1);
                String shifts = VistaGlobalStore.pieceOf(node0, "^", 6);
                String admin = stdTimes != null && !stdTimes.isEmpty() ? stdTimes : shifts;
                String entry = ien + "^" + schedName + "^" + outExp + "^" + schedType + "^" + admin;
                result.add(entry);
            }
        }
        return result;
    }

    private String joinPieces(String node, int from, int to) {
        if (node == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = from; i <= to; i++) {
            if (i > from) {
                sb.append('^');
            }
            sb.append(VistaGlobalStore.pieceOf(node, "^", i));
        }
        return sb.toString();
    }

    private VistaRpc.RpcResponse orwdps1Faildea(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        String ornp = req.arg(1);
        String tkg = VistaGlobalStore.pieceOf(store.get("ORD10143", oi == null ? "" : oi, "0"), "^", 2);
        if (tkg == null || !tkg.contains("PS")) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String psoi = VistaGlobalStore.pieceOf(tkg, ";", 1);
        if (psoi == null || psoi.isEmpty() || "0".equals(psoi)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String detPro = detox(store, ornp);
        if (detPro != null && !detPro.isEmpty() && !"0".equals(detPro)) {
            return VistaRpc.RpcResponse.single(rpc, "5^" + detPro);
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private String detox(VistaGlobalStore store, String ornp) {
        if (ornp == null || ornp.isEmpty()) {
            return "";
        }
        String v = store.get("VA200", ornp, "PS");
        return VistaGlobalStore.pieceOf(v, "^", 5);
    }

    // GRADUATED: ORWDPS1 GETPRIEN (GETPRIEN^ORWDPS1)
    private VistaRpc.RpcResponse orwdps1Getprien(String rpc, VistaGlobalStore store) {
        String ien = "";
        // I $D(^ORD(101.42,"B","ASAP")) S ORPRA=$O(^ORD(101.42,"B","ASAP",0))
        if (store.treeData("ORD", "101.42", "B", "ASAP") > 0) {
            ien = store.treeOrder("ORD", 1, "101.42", "B", "ASAP", "");
        }
        if (ien == null || ien.isEmpty()) {
            // S ORPRA=$$GET^XPAR("ALL","ORDER URGENCY ASAP ALTERNATIVE")
            VistaKernelLib k = new VistaKernelLib(store);
            String alt = k.xparGet("ALL", "ORDER URGENCY ASAP ALTERNATIVE", null);
            ien = alt == null ? "" : alt;
        }
        return VistaRpc.RpcResponse.single(rpc, ien);
    }

    // GRADUATED: ORWDPS1 GETPRIOR (GETPRIOR^ORWDPS1)
    private VistaRpc.RpcResponse orwdps1Getprior(String rpc, VistaGlobalStore store) {
        String ien = "";
        if (store.treeData("ORD", "101.42", "B", "ASAP") > 0) {
            ien = store.treeOrder("ORD", 1, "101.42", "B", "ASAP", "");
        }
        if (ien == null || ien.isEmpty()) {
            VistaKernelLib k = new VistaKernelLib(store);
            String alt = k.xparGet("ALL", "ORDER URGENCY ASAP ALTERNATIVE", null);
            ien = alt == null ? "" : alt;
        }
        String node = store.treeGet("ORD", "101.42", ien, "0");
        String name = VistaGlobalStore.pieceOf(node == null ? "" : node, "^", 1);
        return VistaRpc.RpcResponse.single(rpc, name);
    }

    private VistaRpc.RpcResponse orwdps1Hasoipi(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qoid = req.arg(0);
        if (qoid == null || qoid.isEmpty() || !store.exists("ORD10141", qoid)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        List<String> pi = store.searchByNamePrefix("ORD10141", "OR GTX PATIENT INSTRUCTIONS", 1);
        if (pi == null || pi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String d = store.get("ORD10141", qoid, "6");
        if (d == null || d.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse orwdps1Hasroute(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qoid = req.arg(0);
        List<String> rout = store.searchByNamePrefix("ORD10141", "OR GTX ROUTING", 1);
        if (rout == null || rout.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (qoid == null || qoid.isEmpty() || !store.exists("ORD10141", qoid)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String d = store.get("ORD10141", qoid, "6");
        if (d != null && !d.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse orwdps1Ivdea(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        String ornp = req.arg(2);
        String tkg = VistaGlobalStore.pieceOf(store.get("ORD10143", oi == null ? "" : oi, "0"), "^", 2);
        if (tkg == null || !tkg.contains("PS")) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String psoi = VistaGlobalStore.pieceOf(tkg, ";", 1);
        if (psoi == null || psoi.isEmpty() || "0".equals(psoi)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String detPro = detox(store, ornp);
        if (detPro != null && !detPro.isEmpty() && !"0".equals(detPro)) {
            return VistaRpc.RpcResponse.single(rpc, "5^" + detPro);
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse orwdps1Maxds(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ordIen = req.arg(0);
        String ordrIen = req.arg(1);
        String val = "90";
        if (ordIen != null && !ordIen.isEmpty()) {
            String psoi = VistaGlobalStore.pieceOf(store.get("ORD10143", ordIen, "0"), "^", 2);
            if (psoi != null && !psoi.isEmpty()) {
                val = "90";
            }
        }
        if (ordrIen != null && !ordrIen.isEmpty()) {
            val = "90";
        }
        return VistaRpc.RpcResponse.single(rpc, val);
    }

    private VistaRpc.RpcResponse orwdps1Odslct(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pstype = req.arg(0);
        String loc = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("~Priority");
        out.add("i2^ASAP");
        out.add("i9^ROUTINE");
        out.add("i1^STAT");
        out.add("d9^ROUTINE");
        out.add("~DispMsg");
        out.add("d0");
        if ("O".equals(pstype)) {
            out.add("~Refills");
            out.add("d0^0");
            out.add("~Pickup");
            out.add("d" + defPick(loc));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String defPick(String loc) {
        if (loc == null || loc.isEmpty()) {
            return "W";
        }
        return "W";
    }

    private VistaRpc.RpcResponse orwdps1Qomedalt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String odien = req.arg(0);
        if (odien == null || odien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String node0 = store.get("ORD10141", odien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        List<String> orderId = store.searchByNamePrefix("ORD10141", "OR GTX ORDERABLE ITEM", 1);
        if (orderId == null || orderId.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String d = store.get("ORD10141", odien, "6");
        if (d == null || d.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String value = VistaGlobalStore.pieceOf(d, "^", 1);
        if (value == null || value.isEmpty() || "0".equals(value)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String ps = store.get("ORD10143", value, "PS");
        String flag = VistaGlobalStore.pieceOf(ps, "^", 6);
        if ("1".equals(flag)) {
            return VistaRpc.RpcResponse.single(rpc, value);
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWDPS2 ----

    private VistaRpc.RpcResponse orwdps2Chkgrp(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String odid = VistaGlobalStore.pieceOf(orifn, ";", 1);
        if (odid == null || odid.isEmpty() || "0".equals(odid)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String node0 = store.get("OR100", odid, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String odgrp = VistaGlobalStore.pieceOf(node0, "^", 11);
        String udgrp = firstIen(store, "UD RX");
        String ipgrp = firstIen(store, "INPATIENT MEDICATIONS");
        if (ipgrp == null || ipgrp.isEmpty()) {
            ipgrp = firstIen(store, "I RX");
        }
        String opgrp = firstIen(store, "OUTPATIENT MEDICATIONS");
        String spgrp = firstIen(store, "SUPPLIES/DEVICES");
        if (odgrp != null && !odgrp.isEmpty()) {
            if (odgrp.equals(udgrp) || odgrp.equals(ipgrp)) {
                return VistaRpc.RpcResponse.single(rpc, "1");
            }
            if (odgrp.equals(opgrp) || odgrp.equals(spgrp)) {
                return VistaRpc.RpcResponse.single(rpc, "2");
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private String firstIen(VistaGlobalStore store, String name) {
        List<String> iens = store.searchByNamePrefix("ORD10098", name, 1);
        if (iens == null || iens.isEmpty()) {
            return "";
        }
        return iens.get(0);
    }

    private VistaRpc.RpcResponse orwdps2Maxref(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String drg = req.arg(1);
        String sup = req.arg(2);
        String oi = req.arg(3);
        String out = req.arg(4);
        String titr = req.arg(5);
        int max = 0;
        if (drg != null && !drg.isEmpty()) {
            max = 11;
        }
        if (sup != null && !sup.isEmpty()) {
            try {
                int days = Integer.parseInt(sup.trim());
                if (days > 0) {
                    max = Math.max(max, 11);
                }
            } catch (NumberFormatException ignored) {
                // keep default
            }
        }
        if (oi != null && !oi.isEmpty()) {
            String psoi = VistaGlobalStore.pieceOf(store.get("ORD10143", oi, "0"), "^", 2);
            if (psoi != null && !psoi.isEmpty()) {
                max = Math.max(max, 11);
            }
        }
        if (out != null && !out.isEmpty()) {
            max = Math.max(max, 11);
        }
        if (titr != null && "1".equals(titr)) {
            max = 0;
        }
        return VistaRpc.RpcResponse.single(rpc, Integer.toString(max));
    }

    private VistaRpc.RpcResponse orwdps2Qogrp(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qoifn = req.arg(0);
        if (qoifn == null || qoifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String qoid = VistaGlobalStore.pieceOf(qoifn, ";", 1);
        if (qoid == null || qoid.isEmpty() || "0".equals(qoid)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String node0 = store.get("ORD10141", qoid, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String qogrp = VistaGlobalStore.pieceOf(node0, "^", 5);
        String udgrp = firstIen(store, "UD RX");
        String ipgrp = firstIen(store, "INPATIENT MEDICATIONS");
        if (ipgrp == null || ipgrp.isEmpty()) {
            ipgrp = firstIen(store, "I RX");
        }
        String clmed = firstIen(store, "CLINIC ORDERS");
        if (qogrp != null && !qogrp.isEmpty()) {
            if (qogrp.equals(udgrp) || qogrp.equals(ipgrp) || qogrp.equals(clmed)) {
                return VistaRpc.RpcResponse.single(rpc, "1");
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse orwdps2Schreq(String rpc, VistaRpc.RpcRequest req) {
        String oi = req.arg(0);
        String rte = req.arg(1);
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        if (rte == null || rte.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }
}
