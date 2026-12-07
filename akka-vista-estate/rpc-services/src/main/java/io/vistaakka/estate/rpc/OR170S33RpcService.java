package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S33RpcService implements VistaRpcService {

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
                "ORWRP2 HS REPORT TEXT",
                "ORWRP2 HS SUBITEMS",
                "ORWRP2 SAVLKUP",
                "ORWSR CASELIST",
                "ORWSR GET SURG CONTEXT",
                "ORWSR LIST",
                "ORWSR ONECASE",
                "ORWSR RPTLIST",
                "ORWTIU POLL",
                "ORWTIU START",
                "ORWTIU WINPRINT NOTE",
                "ORWTPN GETTC",
                "ORWTPP GETCOMBO",
                "ORWTPP GETSURR",
                "ORWTPR NOTDESC",
                "ORWTPT ATEAMS",
                "ORWTPT GETPTEAM",
                "ORWTPT GETTEAM",
                "ORWU GBLREF",
                "ORWU VERSION",
                "ORWUXT LST",
                "ORWUXT REF",
                "ORWUXT VAL",
                "ORAM CONCOMP");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWRP2 HS REPORT TEXT" -> hsReportText(req, store);
            case "ORWRP2 HS SUBITEMS" -> hsSubItems(req, store);
            case "ORWRP2 SAVLKUP" -> savLkup(req, store);
            case "ORWSR CASELIST" -> srCaseList(req, store);
            case "ORWSR GET SURG CONTEXT" -> srGetSurgContext(req, store);
            case "ORWSR LIST" -> srList(req, store);
            case "ORWSR ONECASE" -> srOneCase(req, store);
            case "ORWSR RPTLIST" -> srRptList(req, store);
            case "ORWTIU POLL" -> tiuPoll(req, store);
            case "ORWTIU START" -> tiuStart(req, store);
            case "ORWTIU WINPRINT NOTE" -> tiuWinPrint(req, store);
            case "ORWTPN GETTC" -> tpnGetTc(req, store);
            case "ORWTPP GETCOMBO" -> tppGetCombo(req, store);
            case "ORWTPP GETSURR" -> tppGetSurr(req, store);
            case "ORWTPR NOTDESC" -> tprNotDesc(req, store);
            case "ORWTPT ATEAMS" -> tptATeams(req, store);
            case "ORWTPT GETPTEAM" -> tptGetPTeam(req, store);
            case "ORWTPT GETTEAM" -> tptGetTeam(req, store);
            case "ORWU GBLREF" -> wuGblRef(req, store);
            case "ORWU VERSION" -> wuVersion(req, store);
            case "ORWUXT LST" -> wuxtLst(req, store);
            case "ORWUXT REF" -> wuxtRef(req, store);
            case "ORWUXT VAL" -> wuxtVal(req, store);
            case "ORAM CONCOMP" -> amConComp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // RPC 1: ORWRP2 HS REPORT TEXT
    private VistaRpc.RpcResponse hsReportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(2);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        String comps = req.arg(1);
        if (comps != null && !comps.isBlank()) {
            lines.add("COMPONENTS^" + comps);
        }
        lines.add("PATIENT^" + dfn);
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 2: ORWRP2 HS SUBITEMS
    private VistaRpc.RpcResponse hsSubItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String test = req.arg(0);
        if (test == null || test.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("GMR1208", test, "0");
        if (node != null && !node.isEmpty()) {
            lines.add(test + "^" + node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 3: ORWRP2 SAVLKUP
    private VistaRpc.RpcResponse savLkup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        if (val == null || val.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        return VistaRpc.RpcResponse.single(rpc, "");
    }

    // RPC 4: ORWSR CASELIST
    private VistaRpc.RpcResponse srCaseList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SR40961")) {
            String node = store.get("SR40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String p4 = VistaGlobalStore.pieceOf(node, "^", 4);
            String p4b = VistaGlobalStore.pieceOf(p4, ";", 2);
            String rebuilt = VistaGlobalStore.pieceOf(node, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 3) + "^" + p4b;
            lines.add(rebuilt);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 5: ORWSR GET SURG CONTEXT
    private VistaRpc.RpcResponse srGetSurgContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String val = store.get("XTV898951", "ORCH CONTEXT SURGERY", "1");
        if (val == null) {
            val = "";
        }
        return VistaRpc.RpcResponse.single(rpc, val);
    }

    // RPC 6: ORWSR LIST
    private VistaRpc.RpcResponse srList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String ctxt = req.arg(3);
        if (ctxt == null || ctxt.isBlank()) {
            ctxt = "-1";
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SR40961")) {
            String node = store.get("SR40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String p5 = VistaGlobalStore.pieceOf(node, "^", 5);
            String rebuilt = VistaGlobalStore.pieceOf(node, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 4) + "^"
                    + "" + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 6) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 7) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 8) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 9) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 10) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 11) + "^"
                    + VistaGlobalStore.pieceOf(node, "^", 12) + "^"
                    + p5 + "^" + ctxt;
            lines.add(rebuilt);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 7: ORWSR ONECASE
    private VistaRpc.RpcResponse srOneCase(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String tiuda = req.arg(0);
        if (tiuda == null || tiuda.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String caseIen = store.get("TIU8925", tiuda, "1405");
        if (caseIen == null || caseIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("SR40961", caseIen, "0");
        if (node != null && !node.isEmpty()) {
            lines.add(caseIen + "^" + node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 8: ORWSR RPTLIST
    private VistaRpc.RpcResponse srRptList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SR40961")) {
            String node = store.get("SR40961", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(node, "^", 3);
            String p4 = VistaGlobalStore.pieceOf(node, "^", 4);
            String p4b = VistaGlobalStore.pieceOf(p4, ";", 2);
            String rebuilt = VistaGlobalStore.pieceOf(node, "^", 1) + "^" + p3 + "^" + p2 + "^" + p4b;
            lines.add(rebuilt);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 9: ORWTIU POLL
    private VistaRpc.RpcResponse tiuPoll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ip = req.arg(1);
        String hwnd = req.arg(2);
        if (dfn == null || dfn.isBlank()) {
            dfn = req.duz();
        }
        if (ip == null || ip.isBlank() || hwnd == null || hwnd.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("-1");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 10: ORWTIU START
    private VistaRpc.RpcResponse tiuStart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String div = req.arg(1);
        String ip = req.arg(2);
        String hwnd = req.arg(3);
        if (dfn == null || dfn.isBlank()) {
            dfn = req.duz();
        }
        if (ip == null || ip.isBlank() || hwnd == null || hwnd.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        if (div == null || div.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RPC 11: ORWTIU WINPRINT NOTE
    private VistaRpc.RpcResponse tiuWinPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String da = req.arg(0);
        if (da == null || da.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("ERROR: Unable to open HFS file for TIU print"));
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("TIU8925", da, "0");
        if (node != null && !node.isEmpty()) {
            lines.add(node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 12: ORWTPN GETTC
    private VistaRpc.RpcResponse tpnGetTc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cls = req.arg(1);
        String from = req.arg(2);
        if (from == null) {
            from = "";
        }
        if (cls == null || cls.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        int num = 0;
        for (String ien : store.orderIens("TIU8925")) {
            if (num >= 44) {
                break;
            }
            String node = store.get("TIU8925", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String at = store.get("TIU8925", ien, "AT");
            if (at == null || at.isEmpty()) {
                continue;
            }
            num++;
            lines.add(ien + "^" + node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 13: ORWTPP GETCOMBO
    private VistaRpc.RpcResponse tppGetCombo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.duz();
        List<String> lines = new ArrayList<>();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String node = store.get("OR10098", duz, "0");
        if (node != null && !node.isEmpty()) {
            lines.add(node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 14: ORWTPP GETSURR
    private VistaRpc.RpcResponse tppGetSurr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.duz();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String node = store.get("OR10098", duz, "1");
        if (node == null) {
            node = "";
        }
        return VistaRpc.RpcResponse.single(rpc, node);
    }

    // RPC 15: ORWTPR NOTDESC
    private VistaRpc.RpcResponse tprNotDesc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String ienNum = ien.trim();
        List<String> lines = new ArrayList<>();
        String node0 = store.get("ORD1009", ienNum, "0");
        lines.add(node0 == null ? "" : VistaGlobalStore.pieceOf(node0, "^", 1));
        lines.add("");
        String node4 = store.get("ORD1009", ienNum, "4");
        lines.add(node4 == null ? "" : VistaGlobalStore.pieceOf(node4, "^", 1));
        lines.add("");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 16: ORWTPT ATEAMS
    private VistaRpc.RpcResponse tptATeams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("OR100")) {
            String node = store.get("OR100", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String p6 = VistaGlobalStore.pieceOf(node, "^", 6);
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!"Y".equals(p6)) {
                continue;
            }
            if ("P".equals(p2)) {
                continue;
            }
            lines.add(ien + "^" + node);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 17: ORWTPT GETPTEAM
    private VistaRpc.RpcResponse tptGetPTeam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String team = req.arg(0);
        if (team == null || team.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        String teamIen = team.trim();
        for (String pos : store.orderIens("SC")) {
            String posNode = store.get("SC", pos, "0");
            if (posNode == null || posNode.isEmpty()) {
                continue;
            }
            String posTeam = VistaGlobalStore.pieceOf(posNode, "^", 1);
            if (!teamIen.equals(posTeam)) {
                continue;
            }
            String member = VistaGlobalStore.pieceOf(posNode, "^", 2);
            if (member == null || member.isBlank()) {
                continue;
            }
            lines.add(member + "^" + VistaGlobalStore.pieceOf(posNode, "^", 3));
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 18: ORWTPT GETTEAM
    private VistaRpc.RpcResponse tptGetTeam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String team = req.arg(0);
        if (team == null || team.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> lines = new ArrayList<>();
        String teamIen = team.trim();
        String node = store.get("OR100", teamIen, "1");
        if (node != null && !node.isEmpty()) {
            String user = VistaGlobalStore.pieceOf(node, "^", 1);
            if (user != null && !user.isBlank()) {
                String name = store.get("DPT", user, "0");
                if (name != null && !name.isEmpty()) {
                    lines.add(user + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 19: ORWU GBLREF
    private VistaRpc.RpcResponse wuGblRef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String fn = req.arg(0);
        if (fn == null || fn.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String node = store.get("DIC4", fn.trim(), "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String root = VistaGlobalStore.pieceOf(node, "^", 1);
        return VistaRpc.RpcResponse.single(rpc, root == null ? "" : root);
    }

    // RPC 20: ORWU VERSION
    private VistaRpc.RpcResponse wuVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String x = req.arg(0);
        if (x == null || x.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String node = store.get("DIC9", x.trim(), "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String ver = VistaGlobalStore.pieceOf(node, "^", 2);
        return VistaRpc.RpcResponse.single(rpc, ver == null ? "" : ver);
    }

    // RPC 21: ORWUXT LST
    private VistaRpc.RpcResponse wuxtLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    // RPC 22: ORWUXT REF
    private VistaRpc.RpcResponse wuxtRef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    // RPC 23: ORWUXT VAL
    private VistaRpc.RpcResponse wuxtVal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 24: ORAM CONCOMP
    private VistaRpc.RpcResponse amConComp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String cnum = req.arg(0);
        String nnum = req.arg(1);
        String duz = req.arg(2);
        if (cnum == null || cnum.isBlank() || nnum == null || nnum.isBlank()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (duz == null || duz.isBlank()) {
            duz = req.duz();
        }
        String status = store.get("TIU8925", nnum.trim(), "5");
        String cst = "INCOMPLETE";
        if (status != null && "completed".equalsIgnoreCase(VistaGlobalStore.pieceOf(status, "^", 1))) {
            cst = "COMPLETE";
        }
        if (cst.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }
}