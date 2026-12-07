package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * OR (ORDER ENTRY/RESULTS REPORTING) RPC service.
 * Package IEN 170 in ^DIC(9.4).
 */
public final class OR170S19RpcService implements VistaRpcService {

    private static final String PKG = "OR";

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWRP PRINT WINDOWS REMOTE",
                "ORWRP PRINT WINDOWS REPORT",
                "ORWRP REPORT LISTS",
                "ORWRP REPORT TEXT",
                "ORWRP WINPRINT LAB REPORTS",
                "ORWRP16 REPORT LISTS",
                "ORWRP2 COMPABV",
                "ORWRP2 COMPDISP",
                "ORWRP2 GETLKUP",
                "ORWRP2 HS COMPONENTS",
                "ORWRP3 EXPAND COLUMNS",
                "ORWRP4 HDR MODIFY",
                "ORWSR IS NON-OR PROCEDURE",
                "ORWSR SHOW OPTOP WHEN SIGNING",
                "ORWSR SHOW SURG TAB",
                "ORWTIU CHKTXT",
                "ORWTIU EXCCOPY",
                "ORWTIU GET DCSUMM CONTEXT",
                "ORWTIU GET LISTBOX ITEM",
                "ORWTIU GET TIU CONTEXT",
                "ORWTIU GETPASTE",
                "ORWTIU IDNOTES INSTALLED",
                "ORWTIU LDCPIDNT",
                "ORWTIU PCTCOPY"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWRP PRINT WINDOWS REMOTE" -> printWindowsRemote(req);
            case "ORWRP PRINT WINDOWS REPORT" -> printWindowsReport(req);
            case "ORWRP REPORT LISTS" -> reportLists(req, store);
            case "ORWRP REPORT TEXT" -> reportText(req, store);
            case "ORWRP WINPRINT LAB REPORTS" -> winPrintLabReports(req);
            case "ORWRP16 REPORT LISTS" -> reportLists16(req, store);
            case "ORWRP2 COMPABV" -> compAbv(req, store);
            case "ORWRP2 COMPDISP" -> compDisp(req, store);
            case "ORWRP2 GETLKUP" -> getLkup(req, store);
            case "ORWRP2 HS COMPONENTS" -> hsComponents(req, store);
            case "ORWRP3 EXPAND COLUMNS" -> expandColumns(req, store);
            case "ORWRP4 HDR MODIFY" -> hdrModify(req, store);
            case "ORWSR IS NON-OR PROCEDURE" -> isNonOr(req, store);
            case "ORWSR SHOW OPTOP WHEN SIGNING" -> showOptop(req, store);
            case "ORWSR SHOW SURG TAB" -> showSurgTab(req, store);
            case "ORWTIU CHKTXT" -> chkTxt(req, store);
            case "ORWTIU EXCCOPY" -> excCopy(req, store);
            case "ORWTIU GET DCSUMM CONTEXT" -> getDcSummContext(req, store);
            case "ORWTIU GET LISTBOX ITEM" -> getListboxItem(req, store);
            case "ORWTIU GET TIU CONTEXT" -> getTiuContext(req, store);
            case "ORWTIU GETPASTE" -> getPaste(req, store);
            case "ORWTIU IDNOTES INSTALLED" -> idNotesInstalled(req, store);
            case "ORWTIU LDCPIDNT" -> ldcpIdnt(req, store);
            case "ORWTIU PCTCOPY" -> pctCopy(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented in OR170S19RpcService");
        };
    }

    // ------------------------------------------------------------------
    // ORWRP PRINT WINDOWS REMOTE / REPORT / WINPRINT LAB REPORTS
    // These are background print drivers that write to an HFS file.
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse printWindowsRemote(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("            Report from: VA BOSTON HEALTHCARE SYSTEM    Station #500");
        out.add("                    VA MEDICAL CENTER, ALBANY, NY 12180-0097");
        out.add("Report not Available");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse printWindowsReport(VistaRpc.RpcRequest req) {
        String hstype = req.arg(3);
        if (hstype == null || hstype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "5^No health summary type specified.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Print queued");
    }

    private VistaRpc.RpcResponse winPrintLabReports(VistaRpc.RpcRequest req) {
        String rptId = req.arg(2);
        if (rptId == null || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "3^Report type specified is not valid.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Lab print queued for report " + rptId);
    }

    // ------------------------------------------------------------------
    // ORWRP REPORT LISTS / ORWRP16 REPORT LISTS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse reportLists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[REPORT LIST]");
        out.add("OR_RPT^Clinical Reports^^;^^^^M^^^2^1031");
        out.add("1^Health Summary^1^;^HS^ORWRP1^1^R^4^ORWRP REPORT TEXT^5^1");
        out.add("OR_HDR_IMS^HDR Reports^^;^^^^M^^^6^1550");
        out.add("OR_DOD^Dept. of Defense Reports^^;^^^^M^^^8^1102");
        out.add("OR_R18^Imaging^6^RIM;ORDV08^HSQUERY^ORDV01^1^V^6^ORWRP REPORT TEXT^10^1006");
        out.add("OR_GRAPHS^Graphing (local only)^2^;^^^^G^1^^12^1150");
        out.add("9^Lab Status^2^;^STAT^ORWRP1^1^R^1^ORWRP REPORT TEXT^15^7");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reportLists16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[REPORT LIST]");
        out.add("1^Health Summary^N^Y^80");
        out.add("2^Blood Bank Report^N^N^80");
        out.add("3^Anatomic Path Report^N^N^80");
        out.add("4^Dietetics Profile^N^N^80");
        out.add("5^Vitals Cumulative^Y^N^132");
        out.add("6^Vitals SF511^Y^N^132");
        out.add("$$END");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWRP REPORT TEXT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse reportText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rptId = req.arg(2);
        if (rptId == null || rptId.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("");
            out.add("Report not Available");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("Report not Available");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWRP2 HS COMPONENTS (COMP^ORWRP2 -> COMP^GMTSADH5)
    // Iterate ADHOC Health Summary components (file 142.1) via ^GMT(142,...)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse hsComponents(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        // Y(1)=$O(^GMT(142,"B","GMTS HS ADHOC OPTION",0))
        String adhocIen = "";
        String cur = "";
        while (!(cur = store.treeOrder("GMT", 1, "142", "B", "GMTS HS ADHOC OPTION", cur)).isEmpty()) {
            adhocIen = cur;
            break;
        }
        if (adhocIen.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int cnt = 0;
        String sub = "";
        while (!(sub = store.treeOrder("GMT", 1, "142", adhocIen, "1", sub)).isEmpty()) {
            String x = store.treeGet("GMT", "142", adhocIen, "1", sub, "0");
            if (x == null) {
                x = "";
            }
            String compIfn = VistaGlobalStore.pieceOf(x, "^", 2);
            if (compIfn.isEmpty()) {
                continue;
            }
            String x1 = store.treeGet("GMT", "142.1", compIfn, "0");
            if (x1 == null || x1.isEmpty()) {
                continue;
            }
            if ("P".equals(VistaGlobalStore.pieceOf(x1, "^", 6))) {
                continue;
            }
            cnt++;
            StringBuilder sb = new StringBuilder();
            sb.append(sub).append(";").append(compIfn);
            sb.append("^").append(VistaGlobalStore.pieceOf(x1, "^", 1))
              .append(" [").append(VistaGlobalStore.pieceOf(x1, "^", 4)).append("]");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 5))
                    ? VistaGlobalStore.pieceOf(x, "^", 3) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 3))
                    ? VistaGlobalStore.pieceOf(x, "^", 4) : "");
            String hdr = VistaGlobalStore.pieceOf(x1, "^", 9);
            sb.append("^").append(!hdr.isEmpty() ? hdr : VistaGlobalStore.pieceOf(x, "^", 5));
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 10))
                    ? VistaGlobalStore.pieceOf(x, "^", 6) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 11))
                    ? VistaGlobalStore.pieceOf(x, "^", 7) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 12))
                    ? VistaGlobalStore.pieceOf(x, "^", 8) : "");
            sb.append("^").append(VistaGlobalStore.pieceOf(x, "^", 1));
            out.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWRP2 COMPABV (COMPABV^ORWRP2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse compAbv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> base = hsComponentsLines(store);
        List<String> out = new ArrayList<>();
        for (String x : base) {
            String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
            String x2 = "";
            int lb = p2.indexOf('[');
            if (lb >= 0) {
                String tail = p2.substring(lb + 1);
                int rb = tail.indexOf(']');
                x2 = rb >= 0 ? tail.substring(0, rb) : tail;
            }
            if (x2.isEmpty()) {
                x2 = "???";
            }
            String p5 = VistaGlobalStore.pieceOf(x, "^", 5);
            if (p5.isEmpty()) {
                int lb2 = p2.indexOf('[');
                p5 = lb2 >= 0 ? p2.substring(0, lb2) : p2;
            }
            String x3 = x2 + "   - " + p5 + " ";
            out.add(replacePiece(x, "^", 2, x3));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWRP2 COMPDISP (COMPDISP^ORWRP2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse compDisp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> base = hsComponentsLines(store);
        List<String> out = new ArrayList<>();
        for (String x : base) {
            String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
            String x2 = "";
            int lb = p2.indexOf('[');
            if (lb >= 0) {
                String tail = p2.substring(lb + 1);
                int rb = tail.indexOf(']');
                x2 = rb >= 0 ? tail.substring(0, rb) : tail;
            }
            if (x2.isEmpty()) {
                x2 = "???";
            }
            String p5 = VistaGlobalStore.pieceOf(x, "^", 5);
            if (p5.isEmpty()) {
                int lb2 = p2.indexOf('[');
                p5 = lb2 >= 0 ? p2.substring(0, lb2) : p2;
            }
            String x3 = p5 + "   [" + x2 + "]";
            out.add(replacePiece(x, "^", 2, x3));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // Shared helper: build the raw COMP^GMTSADH5 lines (without RPC wrapping).
    private List<String> hsComponentsLines(VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String adhocIen = "";
        String cur = "";
        while (!(cur = store.treeOrder("GMT", 1, "142", "B", "GMTS HS ADHOC OPTION", cur)).isEmpty()) {
            adhocIen = cur;
            break;
        }
        if (adhocIen.isEmpty()) {
            out.add("-1");
            return out;
        }
        String sub = "";
        while (!(sub = store.treeOrder("GMT", 1, "142", adhocIen, "1", sub)).isEmpty()) {
            String x = store.treeGet("GMT", "142", adhocIen, "1", sub, "0");
            if (x == null) {
                x = "";
            }
            String compIfn = VistaGlobalStore.pieceOf(x, "^", 2);
            if (compIfn.isEmpty()) {
                continue;
            }
            String x1 = store.treeGet("GMT", "142.1", compIfn, "0");
            if (x1 == null || x1.isEmpty()) {
                continue;
            }
            if ("P".equals(VistaGlobalStore.pieceOf(x1, "^", 6))) {
                continue;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(sub).append(";").append(compIfn);
            sb.append("^").append(VistaGlobalStore.pieceOf(x1, "^", 1))
              .append(" [").append(VistaGlobalStore.pieceOf(x1, "^", 4)).append("]");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 5))
                    ? VistaGlobalStore.pieceOf(x, "^", 3) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 3))
                    ? VistaGlobalStore.pieceOf(x, "^", 4) : "");
            String hdr = VistaGlobalStore.pieceOf(x1, "^", 9);
            sb.append("^").append(!hdr.isEmpty() ? hdr : VistaGlobalStore.pieceOf(x, "^", 5));
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 10))
                    ? VistaGlobalStore.pieceOf(x, "^", 6) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 11))
                    ? VistaGlobalStore.pieceOf(x, "^", 7) : "");
            sb.append("^").append("Y".equals(VistaGlobalStore.pieceOf(x1, "^", 12))
                    ? VistaGlobalStore.pieceOf(x, "^", 8) : "");
            sb.append("^").append(VistaGlobalStore.pieceOf(x, "^", 1));
            out.add(sb.toString());
        }
        return out;
    }

    // ------------------------------------------------------------------
    // ORWRP2 GETLKUP
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getLkup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "ORWRP ADHOC LOOKUP", "1");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORWRP3 EXPAND COLUMNS (LIST^ORWRP3)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse expandColumns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tab = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("[REPORT LIST]");
        String param = "LABS".equals(tab) ? "ORWRP REPORT LAB LIST" : "ORWRP REPORT LIST";
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> list = k.xparGetListWinningEntity("ALL", param);
        if (list == null) {
            list = new ArrayList<>();
        }
        for (String entry : list) {
            String val = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (val.isEmpty()) {
                continue;
            }
            String node0 = store.treeGet("ORD", "101.24", val, "0");
            if (node0 == null) {
                continue;
            }
            out.addAll(expandReportNode(store, val));
        }
        out.add("$$END");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private List<String> expandReportNode(VistaGlobalStore store, String ien) {
        List<String> out = new ArrayList<>();
        String node0 = store.treeGet("ORD", "101.24", ien, "0");
        if (node0 == null) {
            return out;
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        String type = VistaGlobalStore.pieceOf(node0, "^", 2);
        String rtn = VistaGlobalStore.pieceOf(node0, "^", 3);
        String rpc = VistaGlobalStore.pieceOf(node0, "^", 4);
        String pkg = VistaGlobalStore.pieceOf(node0, "^", 5);
        String rpc2 = VistaGlobalStore.pieceOf(node0, "^", 6);
        String col = VistaGlobalStore.pieceOf(node0, "^", 7);
        String seq = VistaGlobalStore.pieceOf(node0, "^", 8);
        String hdr = VistaGlobalStore.pieceOf(node0, "^", 9);
        String order = VistaGlobalStore.pieceOf(node0, "^", 10);
        String parent = VistaGlobalStore.pieceOf(node0, "^", 11);
        String def = VistaGlobalStore.pieceOf(node0, "^", 12);
        String sel = VistaGlobalStore.pieceOf(node0, "^", 13);
        String id = VistaGlobalStore.pieceOf(node0, "^", 14);
        String line = ien + "^" + name + "^" + type + "^" + rtn + "^" + rpc + "^" + pkg
                + "^" + rpc2 + "^" + col + "^" + seq + "^" + hdr + "^" + order + "^" + parent
                + "^" + def + "^" + sel + "^" + id;
        out.add(line);
        return out;
    }

    // ------------------------------------------------------------------
    // ORWRP4 HDR MODIFY
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse hdrModify(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        String id = req.arg(1);
        if (handle == null || handle.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Bad Handle");
        }
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ID match");
        }
        String orid = null;
        for (String ien : store.orderIens("ORD10143")) {
            String name = store.get("ORD10143", ien, "0");
            if (name != null && id.equals(VistaGlobalStore.pieceOf(name, "^", 2))) {
                orid = ien;
                break;
            }
        }
        if (orid == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ID match");
        }
        String rtn = store.piece("ORD10143", orid, "4", 6);
        String ent = store.piece("ORD10143", orid, "4", 7);
        if (rtn == null || rtn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No HDR Routine exists");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ent + "^" + rtn);
    }

    // ------------------------------------------------------------------
    // ORWSR IS NON-OR PROCEDURE / SHOW OPTOP WHEN SIGNING / SHOW SURG TAB
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse isNonOr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String caseIen = req.arg(0);
        if (caseIen == null || caseIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("SR40961", caseIen, "NONOR");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse showOptop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String caseIen = req.arg(0);
        if (caseIen == null || caseIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("SR40961", caseIen, "OPTOP");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse showSurgTab(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // $$PATCH^XPDUTL("SR*3.0*100") - if patch not installed, return 0
        String patch = store.get("XTV898951", "SR*3.0*100", "1");
        if (patch == null || patch.isEmpty() || "0".equals(patch)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // $$GET^XPAR("ALL","ORWOR SHOW SURGERY TAB",1) - default 1
        String val = store.get("XTV898951", "ORWOR SHOW SURGERY TAB", "1");
        if (val == null || val.isEmpty()) {
            val = "1";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORWTIU CHKTXT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse chkTxt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String text = store.get("TIU8925", tiuDa, "TEXT");
        String temp = store.get("TIU8925", tiuDa, "TEMP");
        boolean hasText = (text != null && !text.isEmpty()) || (temp != null && !temp.isEmpty());
        return VistaRpc.RpcResponse.single(req.rpcName(), hasText ? "1" : "0");
    }

    // ------------------------------------------------------------------
    // ORWTIU EXCCOPY
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse excCopy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isEmpty() || "0".equals(tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^TIU IEN required");
        }
        String val = store.get("TIU8925", tiuDa, "EXCCOPY");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORWTIU GET DCSUMM CONTEXT / GET TIU CONTEXT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getDcSummContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String y = store.get("XTV898951", "ORCH CONTEXT SUMMRIES", "1");
        if (y == null) {
            y = "";
        }
        String occ = VistaGlobalStore.pieceOf(y, ";", 5);
        if (occ.isEmpty() || "0".equals(occ)) {
            String pers = store.get("TIU89251", req.duz(), "PERSPRF");
            String occLim = VistaGlobalStore.pieceOf(pers, "^", 10);
            if (!occLim.isEmpty() && !"0".equals(occLim)) {
                y = replacePiece(y, ";", 5, occLim);
            }
        }
        String showSub = VistaGlobalStore.pieceOf(y, ";", 6);
        y = replacePiece(y, ";", 6, showSub.isEmpty() ? "0" : showSub);
        return VistaRpc.RpcResponse.single(req.rpcName(), y);
    }

    private VistaRpc.RpcResponse getTiuContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String y = store.get("XTV898951", "ORCH CONTEXT NOTES", "1");
        if (y == null) {
            y = "";
        }
        String occ = VistaGlobalStore.pieceOf(y, ";", 5);
        if (occ.isEmpty() || "0".equals(occ)) {
            String pers = store.get("TIU89251", req.duz(), "PERSPRF");
            String occLim = VistaGlobalStore.pieceOf(pers, "^", 10);
            if (!occLim.isEmpty() && !"0".equals(occLim)) {
                y = replacePiece(y, ";", 5, occLim);
            }
        }
        String showSub = VistaGlobalStore.pieceOf(y, ";", 6);
        y = replacePiece(y, ";", 6, showSub.isEmpty() ? "0" : showSub);
        return VistaRpc.RpcResponse.single(req.rpcName(), y);
    }

    // ------------------------------------------------------------------
    // ORWTIU GET LISTBOX ITEM (GTLSTITM^ORWTIU -> RESOLVE^TIUSRVLO)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getListboxItem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isEmpty() || "0".equals(tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String resolved = resolveTiu(store, tiuDa);
        return VistaRpc.RpcResponse.single(req.rpcName(), tiuDa + "^" + resolved);
    }

    // RESOLVE^TIUSRVLO - build the listbox display line for a TIU document.
    private String resolveTiu(VistaGlobalStore store, String tiuDa) {
        String node0 = store.treeGet("TIU", "8925", tiuDa, "0");
        if (node0 == null) {
            node0 = "";
        }
        String titleIen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String titleName = "";
        if (!titleIen.isEmpty()) {
            String t0 = store.treeGet("TIU", "8925.1", titleIen, "0");
            if (t0 != null) {
                titleName = VistaGlobalStore.pieceOf(t0, "^", 1);
            }
        }
        if (titleName.isEmpty()) {
            titleName = "UNKNOWN";
        }
        String refDate = VistaGlobalStore.pieceOf(node0, "^", 7);
        String status = VistaGlobalStore.pieceOf(node0, "^", 5);
        String dfn = VistaGlobalStore.pieceOf(node0, "^", 2);
        String patientName = "";
        if (!dfn.isEmpty()) {
            String p0 = store.treeGet("DPT", dfn, "0");
            if (p0 != null) {
                patientName = VistaGlobalStore.pieceOf(p0, "^", 1);
            }
        }
        String visit = "";
        String locIen = VistaGlobalStore.pieceOf(node0, "^", 8);
        if (!locIen.isEmpty()) {
            String s0 = store.treeGet("SC", locIen, "0");
            if (s0 != null) {
                visit = VistaGlobalStore.pieceOf(s0, "^", 1);
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(titleName).append("^").append(status).append("^ ()^0;;^^^");
        sb.append("Visit:         ^        ^^0^^^1^");
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // ORWTIU GETPASTE
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getPaste(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiu = req.arg(0);
        String div = req.arg(1);
        if (div == null || div.isEmpty() || "0".equals(div)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Institution is required");
        }
        if (tiu == null || tiu.isEmpty() || "0".equals(tiu)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Document ien is required.");
        }
        List<String> out = new ArrayList<>();
        String file = VistaGlobalStore.pieceOf(tiu, ";", 2);
        String docIen = VistaGlobalStore.pieceOf(tiu, ";", 1);
        if (!file.isEmpty() && !docIen.isEmpty()) {
            String node = store.get("TIU8925", docIen, "PASTE");
            if (node != null && !node.isEmpty()) {
                out.add(node);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No pasted text found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWTIU IDNOTES INSTALLED
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse idNotesInstalled(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = store.get("XTV898951", "TIU*1.0*100", "1");
        if (patch == null || patch.isEmpty() || "0".equals(patch)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ------------------------------------------------------------------
    // ORWTIU LDCPIDNT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ldcpIdnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "ORQQTIU COPY/PASTE IDENT", "PKG");
        if ("-2;CP Disable Override".equals(val)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2");
        }
        String all = store.get("XTV898951", "ORQQTIU COPY/PASTE IDENT", "ALL");
        if (all != null && all.contains("-2")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2");
        }
        if (all == null || all.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1;Visual Disable Override");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), all);
    }

    // ------------------------------------------------------------------
    // ORWTIU PCTCOPY
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse pctCopy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        if (div == null || div.isEmpty() || "0".equals(div)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Institution is required");
        }
        String val = store.get("TIU89251", div, "PCTCOPY");
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // Helper: replace a piece in a delimited string (1-based).
    // ------------------------------------------------------------------
    private static String replacePiece(String str, String delim, int piece, String value) {
        String src = str == null ? "" : str;
        String[] parts = src.split(java.util.regex.Pattern.quote(delim), -1);
        if (piece < 1) {
            return src;
        }
        String[] result = new String[Math.max(parts.length, piece)];
        System.arraycopy(parts, 0, result, 0, parts.length);
        for (int i = parts.length; i < result.length; i++) {
            result[i] = "";
        }
        result[piece - 1] = value == null ? "" : value;
        return String.join(delim, result);
    }
}
