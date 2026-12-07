package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S09RpcService implements VistaRpcService {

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
                "ORWCIRN CHECKLINK",
                "ORWCIRN FACLIST",
                "ORWCIRN HDRON",
                "ORWCIRN RESTRICT",
                "ORWCIRN WEBADDR",
                "ORWCOM DETAILS",
                "ORWCOM GETOBJS",
                "ORWCOM PTOBJ",
                "ORWCS PRINT REPORT",
                "ORWCV LAB",
                "ORWCV VST",
                "ORWCV1 COVERSHEET LIST",
                "ORWD DT",
                "ORWD PROVKEY",
                "ORWD VALIDACT",
                "ORWD1 COMLOC",
                "ORWD1 PARAM",
                "ORWD1 PRINTGUI",
                "ORWD1 RVPRINT",
                "ORWD1 SIG4ANY",
                "ORWD1 SIG4ONE",
                "ORWD1 SVONLY",
                "ORWD2 MANUAL",
                "ORWDAL32 ALLERGY MATCH"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWCIRN CHECKLINK" -> checkLink(req);
            case "ORWCIRN FACLIST" -> facList(req, store);
            case "ORWCIRN HDRON" -> hdrOn(req);
            case "ORWCIRN RESTRICT" -> restrict(req, store);
            case "ORWCIRN WEBADDR" -> webAddr(req, store);
            case "ORWCOM DETAILS" -> comDetails(req, store);
            case "ORWCOM GETOBJS" -> comGetObjs(req, store);
            case "ORWCOM PTOBJ" -> comPtObj(req, store);
            case "ORWCS PRINT REPORT" -> printReport(req);
            case "ORWCV LAB" -> cvLab(req, store);
            case "ORWCV VST" -> cvVst(req, store);
            case "ORWCV1 COVERSHEET LIST" -> coverLst(req, store);
            case "ORWD DT" -> dt(req);
            case "ORWD PROVKEY" -> provKey(req, store);
            case "ORWD VALIDACT" -> validAct(req, store);
            case "ORWD1 COMLOC" -> comLoc(req, store);
            case "ORWD1 PARAM" -> param(req, store);
            case "ORWD1 PRINTGUI" -> printGui(req);
            case "ORWD1 RVPRINT" -> rvPrint(req);
            case "ORWD1 SIG4ANY" -> sig4Any(req, store);
            case "ORWD1 SIG4ONE" -> sig4One(req, store);
            case "ORWD1 SVONLY" -> svOnly(req);
            case "ORWD2 MANUAL" -> manual(req, store);
            case "ORWDAL32 ALLERGY MATCH" -> allergyMatch(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORWCIRN CHECKLINK - check HL7 TCP link active
    private VistaRpc.RpcResponse checkLink(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWCIRN FACLIST - remote facilities for patient
    private VistaRpc.RpcResponse facList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("-1^Invalid Patient ID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String allow = store.get("XTV898951", "1", "0");
        if (allow == null || allow.isEmpty()) {
            allow = "1";
        }
        String allowVal = VistaGlobalStore.pieceOf(allow, "^", 1);
        if (allowVal == null || allowVal.isEmpty()) {
            allowVal = allow;
        }
        boolean allowed;
        try {
            allowed = Integer.parseInt(allowVal.trim()) != 0;
        } catch (NumberFormatException e) {
            allowed = false;
        }
        if (!allowed) {
            out.add("-1^Remote access not allowed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String fac = store.get("DPT", dfn, "391");
        if (fac != null && !fac.isEmpty()) {
            String[] parts = fac.split("\\^");
            for (String p : parts) {
                if (p != null && !p.isEmpty()) {
                    out.add(p);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("-1^Could not find Treating Facilities");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWCIRN HDRON - parameter ORWRP HDR ON
    private VistaRpc.RpcResponse hdrOn(VistaRpc.RpcRequest req) {
        String val = req.arg(0);
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ORWCIRN RESTRICT - sensitive patient check
    private VistaRpc.RpcResponse restrict(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patId = req.arg(0);
        List<String> out = new ArrayList<>();
        if (patId == null || patId.isEmpty()) {
            out.add("-1");
            out.add("Invalid Patient ID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String icn = VistaGlobalStore.pieceOf(patId, ";", 2);
        if (icn == null || icn.isEmpty()) {
            out.add("-1");
            out.add("Invalid ICN");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String dfn = store.get("DPT", icn, "0");
        if (dfn == null || dfn.isEmpty()) {
            out.add("-1");
            out.add("Patient not found on remote system");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sec = store.get("DPT", dfn, "1000");
        if (sec != null && !sec.isEmpty()) {
            out.add(sec);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWCIRN WEBADDR - VistaWeb address
    // S ORY=$$GET^XPAR("ALL","ORWRP VISTAWEB ADDRESS",1,"I")
    // I ORY="" S ORY="https://vistaweb.domain.ext" Q
    // I ORY="https://vistaweb.domain.ext" Q
    // S ORY=ORY_"?q9gtw0="_$P($$SITE^VASITE,"^",3)_"&xqi4z="_PATID_"&yiicf="_DUZ
    private VistaRpc.RpcResponse webAddr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patId = req.arg(0);
        if (patId == null) {
            patId = "";
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String addr = k.xparGet("ALL", "ORWRP VISTAWEB ADDRESS", "1");
        if (addr == null) {
            addr = "";
        }
        addr = VistaKernelLib.trim(addr);
        if (addr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "https://vistaweb.domain.ext");
        }
        if ("https://vistaweb.domain.ext".equals(addr)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), addr);
        }
        // $P($$SITE^VASITE,"^",3) - station number with suffix
        String siteNum = siteStationNumber(store);
        // DUZ - current user
        String duz = currentDuz(store);
        String result = addr + "?q9gtw0=" + siteNum + "&xqi4z=" + patId + "&yiicf=" + duz;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    // SITE^VASITE - returns Institution pointer^Institution name^station number with suffix
    // S PRIM=$G(^VA(389.9,+$O(^(+$O(^VA(389.9,"AIVDT",DIV,$$IVDATE(DATE))),0)),0))
    // S SITE=$S('$P(PRIM,"^",6)&($P(PRIM,"^",4)?3N.AN):$P(PRIM,"^",4),1:-1)
    // S:SITE>0 SITE=$P(^DG(40.8,DIV,0),"^",7)_"^"_$P($G(^DIC(4,$P(^DG(40.8,DIV,0),"^",7),0)),"^")_"^"_SITE
    private String siteStationNumber(VistaGlobalStore store) {
        String div = primDivision(store);
        if (div == null || div.isEmpty()) {
            return "";
        }
        String divNode = store.get("DG40.8", div, "0");
        if (divNode == null || divNode.isEmpty()) {
            return "";
        }
        String instIen = VistaGlobalStore.pieceOf(divNode, "^", 7);
        if (instIen == null || instIen.isEmpty()) {
            return "";
        }
        // station number from ^VA(389.9, ...) via AIVDT xref
        String station = stationFromVa3899(store, div);
        if (station == null || station.isEmpty()) {
            return "";
        }
        return station;
    }

    // PRIM^VASITE - returns medical center division of primary medical center division
    private String primDivision(VistaGlobalStore store) {
        String date = VistaKernelLib.nowFm();
        String ivdate = inverseDate(date);
        // ^VA(389.9,"AIVDT1",1,ivdate,ien)
        String sub = store.get("VA389.9AIVDT1", "1", ivdate);
        String ien = null;
        if (sub != null && !sub.isEmpty()) {
            ien = VistaGlobalStore.pieceOf(sub, "^", 1);
        }
        if (ien == null || ien.isEmpty()) {
            // fallback: order through the xref
            List<String> keys = store.orderIens("VA389.9AIVDT1,1");
            String best = null;
            for (String key : keys) {
                if (key == null || key.isEmpty()) {
                    continue;
                }
                if (best == null || key.compareTo(best) > 0) {
                    best = key;
                }
            }
            if (best != null) {
                String node = store.get("VA389.9AIVDT1", "1", best);
                if (node != null && !node.isEmpty()) {
                    ien = VistaGlobalStore.pieceOf(node, "^", 1);
                }
            }
        }
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        String prim = store.get("VA389.9", ien, "0");
        if (prim == null || prim.isEmpty()) {
            return "";
        }
        String p4 = VistaGlobalStore.pieceOf(prim, "^", 4);
        if (p4 != null && p4.matches("\\d{3}")) {
            return VistaGlobalStore.pieceOf(prim, "^", 3);
        }
        return "";
    }

    // station number from ^VA(389.9 via AIVDT xref
    private String stationFromVa3899(VistaGlobalStore store, String div) {
        String date = VistaKernelLib.nowFm();
        String ivdate = inverseDate(date);
        String sub = store.get("VA389.9AIVDT", div, ivdate);
        String ien = null;
        if (sub != null && !sub.isEmpty()) {
            ien = VistaGlobalStore.pieceOf(sub, "^", 1);
        }
        if (ien == null || ien.isEmpty()) {
            List<String> keys = store.orderIens("VA389.9AIVDT," + div);
            String best = null;
            for (String key : keys) {
                if (key == null || key.isEmpty()) {
                    continue;
                }
                if (best == null || key.compareTo(best) > 0) {
                    best = key;
                }
            }
            if (best != null) {
                String node = store.get("VA389.9AIVDT", div, best);
                if (node != null && !node.isEmpty()) {
                    ien = VistaGlobalStore.pieceOf(node, "^", 1);
                }
            }
        }
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        String prim = store.get("VA389.9", ien, "0");
        if (prim == null || prim.isEmpty()) {
            return "";
        }
        String p6 = VistaGlobalStore.pieceOf(prim, "^", 6);
        String p4 = VistaGlobalStore.pieceOf(prim, "^", 4);
        boolean p6Empty = (p6 == null || p6.isEmpty());
        boolean p4Match = (p4 != null && p4.matches("\\d{3}[A-Za-z0-9]*"));
        if (p6Empty && p4Match) {
            return p4;
        }
        return "";
    }

    // IVDATE^VASITE - inverse date reference start
    private String inverseDate(String date) {
        try {
            double d = Double.parseDouble(date);
            double inv = -(d + 0.000001);
            return formatInverse(inv);
        } catch (NumberFormatException e) {
            return "";
        }
    }

    private String formatInverse(double v) {
        // MUMPS numeric formatting: negative with decimal
        String s = String.format(java.util.Locale.ROOT, "%.6f", v);
        // trim trailing zeros but keep at least one decimal
        if (s.contains(".")) {
            s = s.replaceAll("0+$", "");
            if (s.endsWith(".")) {
                s = s + "0";
            }
        }
        return s;
    }

    private String currentDuz(VistaGlobalStore store) {
        String duz = store.get("XTV898951", "3", "0");
        if (duz != null && !duz.isEmpty()) {
            String v = VistaGlobalStore.pieceOf(duz, "^", 1);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        return "1";
    }

    // ORWCOM DETAILS - COM object details
    // DETAILS(ORY,ID)
    //  N NODE
    //  S ORY=0
    //  I +ID D
    //  .S NODE=$G(^ORD(101.15,+ID,0))
    //  .I NODE'="",$P(NODE,U,3)'="I" S ORY=ID_U_NODE
    private VistaRpc.RpcResponse comDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String trimmed = id.trim();
        if (trimmed.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // +ID - numeric coercion; if not numeric, +ID = 0
        String ien;
        try {
            ien = String.valueOf(Integer.parseInt(trimmed));
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if ("0".equals(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.treeGet("ORD", "101.15", ien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String type = VistaGlobalStore.pieceOf(node, "^", 3);
        if ("I".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + node);
    }

    // ORWCOM GETOBJS - list active COM objects
    // GETOBJS(ORY)
    //  N I,J,IDX,NODE
    //  S I="",IDX=0
    //  F  S I=$O(^ORD(101.15,"B",I)) Q:I=""  D
    //  .S J=$O(^ORD(101.15,"B",I,0)) Q:'+J
    //  .S NODE=$G(^ORD(101.15,J,0))
    //  .I $P(NODE,U,3)'="I" D
    //  ..S IDX=IDX+1
    //  ..S ORY(IDX)=J_U_NODE
    private VistaRpc.RpcResponse comGetObjs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String name = "";
        while (true) {
            name = store.treeOrder("ORD", 1, "101.15", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String j = store.treeOrder("ORD", 1, "101.15", "B", name, "");
            if (j == null || j.isEmpty()) {
                continue;
            }
            String ien;
            try {
                ien = String.valueOf(Integer.parseInt(j.trim()));
            } catch (NumberFormatException e) {
                continue;
            }
            if ("0".equals(ien)) {
                continue;
            }
            String node = store.treeGet("ORD", "101.15", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(node, "^", 3);
            if (!"I".equals(type)) {
                out.add(ien + "^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWCOM PTOBJ - patient COM object
    private VistaRpc.RpcResponse comPtObj(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = store.get("XTV898951", "1", "0");
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = VistaGlobalStore.pieceOf(param, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("ORD10115", ien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + node);
    }

    // ORWCS PRINT REPORT - task consult report print
    private VistaRpc.RpcResponse printReport(VistaRpc.RpcRequest req) {
        String device = req.arg(0);
        if (device == null || device.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No device selected.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWCV LAB - labs for cover sheet
    private VistaRpc.RpcResponse cvLab(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("^No orders found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String labs = store.get("DPT", dfn, "63");
        if (labs != null && !labs.isEmpty()) {
            String[] parts = labs.split("\\^");
            for (String p : parts) {
                if (p != null && !p.isEmpty()) {
                    out.add(p);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("^No orders found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWCV VST - visits for cover sheet
    // VST1(ORVISIT,DFN,BEG,END,SKIP) -> D VST(.ORVISIT,DFN,.BEG,.END,$G(SKIP),.ERR,.ERRMSG)
    // Past encounters from ACRP Toolkit via SDQ SCANCB -> CALLBACK^ORWCV
    // Output format: "A;"_DTM_";"_IEN_U_DTM_U_LOC_U_STS
    // where DTM=visit date, IEN=visit ien, LOC=location name, STS=status
    private VistaRpc.RpcResponse cvVst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String now = VistaKernelLib.nowFm();
        String today = VistaGlobalStore.pieceOf(now, ".", 1);
        if (today == null || today.isEmpty()) {
            today = now;
        }
        // Iterate visits for patient via ^AUPNVSIT("V",DFN,date,ien)
        List<String> dates = store.orderIens("AUPNVSITV" + dfn);
        for (String date : dates) {
            if (date == null || date.isEmpty()) {
                continue;
            }
            if (beg != null && !beg.isEmpty() && date.compareTo(beg) < 0) {
                continue;
            }
            if (end != null && !end.isEmpty() && date.compareTo(end) > 0) {
                continue;
            }
            List<String> visitIens = store.orderIens("AUPNVSITV" + dfn + "," + date);
            for (String vien : visitIens) {
                if (vien == null || vien.isEmpty()) {
                    continue;
                }
                String vnode = store.get("AUPNVSIT", vien, "0");
                if (vnode == null || vnode.isEmpty()) {
                    continue;
                }
                // Visit date piece 1, location piece 22
                String dtm = VistaGlobalStore.pieceOf(vnode, "^", 1);
                if (dtm == null || dtm.isEmpty()) {
                    dtm = date;
                }
                String locIen = VistaGlobalStore.pieceOf(vnode, "^", 22);
                String locName = "";
                if (locIen != null && !locIen.isEmpty()) {
                    String locNode = store.get("SC", locIen, "0");
                    locName = VistaGlobalStore.pieceOf(locNode, "^", 1);
                    if (locName == null) {
                        locName = "";
                    }
                }
                String status = "ACTION REQUIRED";
                out.add("A;" + dtm + ";" + vien + "^" + dtm + "^" + locName + "^" + status);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ORWCV1 COVERSHEET LIST - list of cover sheet reports
    // COVERLST(LST)
    //  N I,J,X,X0,X2,CNT,EOF,ROOT,RPC,LIST,DETAIL,HEAD
    //  S EOF="$$END",ROOT=$NA(LST),(CNT,I)=0
    //  D GETLST^XPAR(.LIST,"ALL","ORWCV1 COVERSHEET LIST")
    //  F  S I=$O(LIST(I)) Q:'I  Q:'$D(^ORD(101.24,$P(LIST(I),U,2),0))  S X0=^(0),X2=$G(^(2)) D
    //  . Q:$P(X0,U,12)="L"
    //  . S RPC=$P($G(^XWB(8994,+$P(X0,U,13),0)),U),DETAIL=""
    //  . I $P(X0,U,18) S DETAIL=$P($G(^ORD(101.24,+$P(X0,U,18),0)),U,13),DETAIL=$P($G(^XWB(8994,+DETAIL,0)),U)
    //  . S HEAD=$P(X0,U) I $L($P(X2,U,3)) S HEAD=$P(X2,U,3)
    //  . S X=$P(X0,U,2)_U_HEAD_U_$P(X0,U,3)_U_$P(X0,U,12)_U_$P(X0,U,7)_U_RPC_U_$P(X0,U,9)
    //  . S X=X_U_$P(X0,U,10)_U_$P(X0,U,11)_U_$P(X0,U,14)_U_$P(X0,U,15)_U_$P(X2,U)_U_$P(X0,U,4)_U_$P(X0,U,16)_U_$P(X0,U,17)_U_DETAIL_U_LIST(I)
    //  . S X=X_U_$P(X2,U,5)
    //  . D SETITEM(.ROOT,X)
    private VistaRpc.RpcResponse coverLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> paramList = k.xparGetListWinningEntity("ALL", "ORWCV1 COVERSHEET LIST");
        if (paramList == null) {
            paramList = new ArrayList<>();
        }
        for (String entry : paramList) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            // entry is "inst^val"; LIST(I) = val
            String val = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (val == null || val.isEmpty()) {
                continue;
            }
            // $P(LIST(I),U,2) - the file 101.24 ien
            String ien = VistaGlobalStore.pieceOf(val, "^", 2);
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x0 = store.treeGet("ORD", "101.24", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String x2 = store.treeGet("ORD", "101.24", ien, "2");
            if (x2 == null) {
                x2 = "";
            }
            String type = VistaGlobalStore.pieceOf(x0, "^", 12);
            if ("L".equals(type)) {
                continue;
            }
            // RPC name from ^XWB(8994,+$P(X0,U,13),0)
            String rpcIen = VistaGlobalStore.pieceOf(x0, "^", 13);
            String rpc = "";
            if (rpcIen != null && !rpcIen.isEmpty()) {
                String rpcNode = store.treeGet("XWB", "8994", rpcIen, "0");
                String rpcName = VistaGlobalStore.pieceOf(rpcNode, "^", 1);
                if (rpcName != null) {
                    rpc = rpcName;
                }
            }
            // DETAIL from $P(X0,U,18) -> ^ORD(101.24,ien,0) piece 13 -> ^XWB(8994,ien,0) piece 1
            String detail = "";
            String det18 = VistaGlobalStore.pieceOf(x0, "^", 18);
            if (det18 != null && !det18.isEmpty()) {
                String detNode = store.treeGet("ORD", "101.24", det18, "0");
                String det13 = VistaGlobalStore.pieceOf(detNode, "^", 13);
                if (det13 != null && !det13.isEmpty()) {
                    String detRpcNode = store.treeGet("XWB", "8994", det13, "0");
                    String detName = VistaGlobalStore.pieceOf(detRpcNode, "^", 1);
                    if (detName != null) {
                        detail = detName;
                    }
                }
            }
            // HEAD = $P(X0,U) unless $L($P(X2,U,3))
            String head = VistaGlobalStore.pieceOf(x0, "^", 1);
            if (head == null) {
                head = "";
            }
            String x2p3 = VistaGlobalStore.pieceOf(x2, "^", 3);
            if (x2p3 != null && !x2p3.isEmpty()) {
                head = x2p3;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 2))).append('^');
            sb.append(head).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 3))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 12))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 7))).append('^');
            sb.append(rpc).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 9))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 10))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 11))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 14))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 15))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x2, "^", 1))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 4))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 16))).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x0, "^", 17))).append('^');
            sb.append(detail).append('^');
            sb.append(val).append('^');
            sb.append(nz(VistaGlobalStore.pieceOf(x2, "^", 5)));
            out.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // ORWD DT - internal Fileman date
    private VistaRpc.RpcResponse dt(VistaRpc.RpcRequest req) {
        String input = req.arg(0);
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String fm = VistaGlobalStore.formatFmDate(input);
        if (fm == null || fm.isEmpty()) {
            fm = "-1";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), fm);
    }

    // ORWD PROVKEY - provider key check
    private VistaRpc.RpcResponse provKey(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String userId = req.arg(0);
        if (userId == null || userId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String name = store.get("VA200", userId, "0");
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String pname = VistaGlobalStore.pieceOf(name, "^", 1);
        if (pname == null || pname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String key = store.get("VA200AKPROVIDER", pname, userId);
        if (key != null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String xref = store.get("VA200AKPROVIDER", pname, "0");
        if (xref != null && !xref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ORWD VALIDACT - validate action for order
    private VistaRpc.RpcResponse validAct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String action = req.arg(1);
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        if (action == null || action.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String order = store.get("OR100", orifn, "0");
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String status = VistaGlobalStore.pieceOf(order, "^", 8);
        if (status != null && !status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWD1 COMLOC - common location for orders
    private VistaRpc.RpcResponse comLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orders = req.arg(0);
        if (orders == null || orders.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String[] list = orders.split("\\^");
        String loc = "0";
        for (String o : list) {
            if (o == null || o.isEmpty()) {
                continue;
            }
            String orderIen = VistaGlobalStore.pieceOf(o, "^", 1);
            String action = VistaGlobalStore.pieceOf(o, "^", 2);
            if (action == null || (!action.contains("R") && !action.contains("S"))) {
                continue;
            }
            String order = store.get("OR100", orderIen, "0");
            if (order == null || order.isEmpty()) {
                continue;
            }
            String thisLoc = VistaGlobalStore.pieceOf(order, "^", 10);
            if (thisLoc == null || thisLoc.isEmpty()) {
                continue;
            }
            if ("0".equals(loc)) {
                loc = thisLoc;
            } else if (!loc.equals(thisLoc)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), loc);
    }

    // ORWD1 PARAM - print parameters for location
    private VistaRpc.RpcResponse param(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc == null || loc.isEmpty() || "0".equals(loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String params = store.get("SC", loc, "ORWD1");
        if (params == null || params.isEmpty()) {
            params = "0^0^0^0^^^^^";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), params);
    }

    // ORWD1 PRINTGUI - print orders from GUI
    private VistaRpc.RpcResponse printGui(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWD1 RVPRINT - print orders from review/sign
    private VistaRpc.RpcResponse rvPrint(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWD1 SIG4ANY - any order requires signature
    private VistaRpc.RpcResponse sig4Any(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orders = req.arg(0);
        if (orders == null || orders.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String[] list = orders.split("\\^");
        for (String o : list) {
            if (o == null || o.isEmpty()) {
                continue;
            }
            String orderIen = VistaGlobalStore.pieceOf(o, "^", 1);
            String order = store.get("OR100", orderIen, "0");
            if (order == null || order.isEmpty()) {
                continue;
            }
            String sig = VistaGlobalStore.pieceOf(order, "^", 16);
            if (sig != null && !sig.isEmpty() && !"0".equals(sig)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ORWD1 SIG4ONE - order requires signature
    private VistaRpc.RpcResponse sig4One(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String anorder = req.arg(0);
        if (anorder == null || anorder.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String orderIen = VistaGlobalStore.pieceOf(anorder, "^", 1);
        String order = store.get("OR100", orderIen, "0");
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String sig = VistaGlobalStore.pieceOf(order, "^", 16);
        if (sig != null && !sig.isEmpty() && !"0".equals(sig)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ORWD1 SVONLY - print service copies only
    private VistaRpc.RpcResponse svOnly(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ORWD2 MANUAL - device info for manual prints
    private VistaRpc.RpcResponse manual(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "*^*^*^*");
        }
        String dev = store.get("SC", loc, "ORWD2");
        if (dev == null || dev.isEmpty()) {
            dev = "*^*^*^*";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dev);
    }

    // ORWDAL32 ALLERGY MATCH - allergy search
    // ALLSRCH(Y,X) - iterate roots, produce treeview
    // Roots: ^GMRD(120.82,"B"), ^GMRD(120.82,"D"), $$B^PSNAPIS, $$T^PSNAPIS,
    //        ^PSDRUG("B"), ^PSDRUG("C"), ^PS(50.416,"P"), ^PS(50.605,"C")
    // ORSRC=1,2,3,4,5,6,7,8
    // TOP headers emitted for ORSRC not in {2,6}
    // Matches emitted for ORSRC in {1,2} (via ^GMRD(120.82)) and ORSRC in {3,4,7,8} (via LIST)
    private VistaRpc.RpcResponse allergyMatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        List<String> out = new ArrayList<>();
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String upper = VistaKernelLib.up(input);
        int cnt = 0;

        // ORSRC=1: ^GMRD(120.82,"B") - VA Allergies File
        cnt++;
        out.add(cnt + "^VA Allergies File^^^TOP^+");
        List<String> gmrdB = store.searchByNamePrefix("GMRD12082B", upper, 50);
        for (String ien : gmrdB) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("GMRD12082", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            if ("OTHER ALLERGY/ADVERSE REACTION".equalsIgnoreCase(name)) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            if (p2 == null) {
                p2 = "";
            }
            cnt++;
            out.add(ien + "^" + name + "^GMRD(120.82,\"B\")^" + p2 + "^1");
        }

        // ORSRC=2: ^GMRD(120.82,"D") - National Drug File - Generic Drug Name
        // No TOP header for ORSRC=2
        List<String> gmrdD = store.searchByNamePrefix("GMRD12082D", upper, 50);
        for (String ien : gmrdD) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("GMRD12082", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            if (p2 == null) {
                p2 = "";
            }
            cnt++;
            out.add(ien + "^" + name + " <" + upper + ">^GMRD(120.82,\"D\")^" + p2 + "^1");
        }

        // ORSRC=3: $$B^PSNAPIS - NDF Generic
        cnt++;
        out.add(cnt + "^National Drug File - Generic Drug Name^^^TOP^+");
        List<String> psndfB = store.searchByNamePrefix("PSNDF506B", upper, 50);
        for (String ien : psndfB) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PSNDF506", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PSNDF(50.6,\"B\")^D^3");
        }

        // ORSRC=4: $$T^PSNAPIS - NDF Trade Name
        cnt++;
        out.add(cnt + "^National Drug file - Trade Name^^^TOP^+");
        List<String> psndfT = store.searchByNamePrefix("PSNDF5067T", upper, 50);
        for (String ien : psndfT) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PSNDF5067", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PSNDF(50.67,\"T\")^D^4");
        }

        // ORSRC=5: ^PSDRUG("B") - Local Drug
        cnt++;
        out.add(cnt + "^Local Drug^^^TOP^+");
        List<String> psdrugB = store.searchByNamePrefix("PSDRUG B", upper, 50);
        for (String ien : psdrugB) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PSDRUG", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PSDRUG(\"B\")^D^5");
        }

        // ORSRC=6: ^PSDRUG("C") - Local Drug Class
        // No TOP header for ORSRC=6
        List<String> psdrugC = store.searchByNamePrefix("PSDRUG C", upper, 50);
        for (String ien : psdrugC) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PSDRUG", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PSDRUG(\"C\")^D^6");
        }

        // ORSRC=7: ^PS(50.416,"P") - Drug Class
        cnt++;
        out.add(cnt + "^Drug Class^^^TOP^+");
        List<String> ps416P = store.searchByNamePrefix("PS50416P", upper, 50);
        for (String ien : ps416P) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PS50416", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PS(50.416,\"P\")^D^7");
        }

        // ORSRC=8: ^PS(50.605,"C") - Drug Class Code
        cnt++;
        out.add(cnt + "^Drug Class Code^^^TOP^+");
        List<String> ps605C = store.searchByNamePrefix("PS50605C", upper, 50);
        for (String ien : ps605C) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("PS50605", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name + "^PS(50.605,\"C\")^D^8");
        }

        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}
