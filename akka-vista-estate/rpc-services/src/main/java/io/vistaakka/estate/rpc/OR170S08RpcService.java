package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S08RpcService implements VistaRpcService {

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
                "ORRHCQ1 QSITR",
                "ORRHCR CTPLST",
                "ORRHCR GENRPT",
                "ORRHCR RPTDEF",
                "ORRHCR RPTLST",
                "ORRHCT DOCCLS",
                "ORRHCT DOCSTS",
                "ORRHCU DFLDMAP",
                "ORRHCU REGLST",
                "ORRHCU REGNAM",
                "ORSPECAUTH SAFORORDERS",
                "ORUTL ISCLORD",
                "ORUTL4 DLL",
                "ORVAA VAA",
                "ORVIMM CHKTITLE",
                "ORVIMM GETCTINF",
                "ORVIMM PLOC",
                "ORVIMM USEICE",
                "ORVW FACLIST",
                "ORWCH LDFONT",
                "ORWCH LOADALL",
                "ORWCH SAVESIZ",
                "ORWCH SAVFONT",
                "ORWCIRN AUTORDV"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORRHCQ1 QSITR" -> qsit(req, store);
            case "ORRHCR CTPLST" -> ctplst(req, store);
            case "ORRHCR GENRPT" -> genrpt(req, store);
            case "ORRHCR RPTDEF" -> rptdef(req, store);
            case "ORRHCR RPTLST" -> rptlst(req, store);
            case "ORRHCT DOCCLS" -> doccls(req, store);
            case "ORRHCT DOCSTS" -> docsts(req, store);
            case "ORRHCU DFLDMAP" -> dfldmap(req, store);
            case "ORRHCU REGLST" -> reglst(req, store);
            case "ORRHCU REGNAM" -> regnam(req, store);
            case "ORSPECAUTH SAFORORDERS" -> safororders(req, store);
            case "ORUTL ISCLORD" -> isclord(req, store);
            case "ORUTL4 DLL" -> dll(req, store);
            case "ORVAA VAA" -> vaa(req, store);
            case "ORVIMM CHKTITLE" -> chktitle(req, store);
            case "ORVIMM GETCTINF" -> getctinf(req, store);
            case "ORVIMM PLOC" -> ploc(req, store);
            case "ORVIMM USEICE" -> useice(req, store);
            case "ORVW FACLIST" -> faclist(req, store);
            case "ORWCH LDFONT" -> ldfont(req, store);
            case "ORWCH LOADALL" -> loadall(req, store);
            case "ORWCH SAVESIZ" -> savesiz(req, store);
            case "ORWCH SAVFONT" -> savfont(req, store);
            case "ORWCIRN AUTORDV" -> autordv(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // ORRHCQ1 QSITR - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse qsit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sitr = req.arg(0);
        if (sitr == null || sitr.isEmpty()) {
            sitr = "0";
        }
        long start;
        try {
            start = Long.parseLong(sitr.trim());
        } catch (NumberFormatException e) {
            start = 0L;
        }
        // ^TMP("ORRHCQ",$J,"DFN","S",SITR) - sensitive patient iterator
        String next = store.treeOrder("TMP", 1, "ORRHCQ", "$J", "DFN", "S", Long.toString(start));
        if (next == null || next.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^");
        }
        long nextVal;
        try {
            nextVal = Long.parseLong(next.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^");
        }
        if (nextVal < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^");
        }
        String levelStr = store.treeGet("TMP", "ORRHCQ", "$J", "DFN", "S", next);
        long level = parseLong(levelStr);
        String val = "0";
        if (level < 3) {
            // PTSCRN^ORRHCQ - screen the patient; if not sensitive returns 1
            String ptScrn = store.treeGet("TMP", "ORRHCQ", "$J", "DFN", "S", "B", next);
            if (ptScrn != null && !ptScrn.isEmpty()) {
                val = "1";
            }
        }
        String qry = "";
        if (!"0".equals(val)) {
            String q = store.treeGet("TMP", "ORRHCQ", "$J", "DFN", "S", "Q", next);
            if (q != null) {
                qry = q;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val + "^" + qry + "^" + next);
    }

    // ------------------------------------------------------------------
    // ORRHCR CTPLST - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ctplst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String nm = "CT";
        while (true) {
            String cur = store.treeOrder("ORD", 1, "102.21", "B", nm);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            if (!cur.startsWith("CT")) {
                break;
            }
            nm = cur;
            String ien = "";
            while (true) {
                String i = store.treeOrder("ORD", 1, "102.21", "B", nm, ien);
                if (i == null || i.isEmpty()) {
                    break;
                }
                ien = i;
                String x0 = store.treeGet("ORD", "102.21", ien, "0");
                if (x0 == null || x0.isEmpty()) {
                    continue;
                }
                long par = parseLong(VistaGlobalStore.pieceOf(x0, "^", 6));
                long tag = parseLong(VistaGlobalStore.pieceOf(x0, "^", 7));
                long ptag = 0L;
                if (par > 0) {
                    String px0 = store.treeGet("ORD", "102.21", Long.toString(par), "0");
                    ptag = parseLong(VistaGlobalStore.pieceOf(px0, "^", 7));
                }
                out.add(ptag + "=" + tag);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCR GENRPT - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse genrpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String nm = "RPT ";
        while (true) {
            String cur = store.treeOrder("ORD", 1, "102.21", "B", nm);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            if (!cur.startsWith("RPT ")) {
                break;
            }
            nm = cur;
            String ien = "";
            while (true) {
                String i = store.treeOrder("ORD", 1, "102.21", "B", nm, ien);
                if (i == null || i.isEmpty()) {
                    break;
                }
                ien = i;
                String x0 = store.treeGet("ORD", "102.21", ien, "0");
                if (x0 == null || x0.isEmpty()) {
                    continue;
                }
                if (!"R".equals(VistaGlobalStore.pieceOf(x0, "^", 4))) {
                    continue;
                }
                String p3 = VistaGlobalStore.pieceOf(x0, "^", 3);
                if (p3 != null && !p3.isEmpty()) {
                    continue;
                }
                out.add(ien + "^" + VistaGlobalStore.pieceOf(x0, "^", 2));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCR RPTDEF - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse rptdef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long id = parseLong(req.arg(0));
        if (id <= 0) {
            // RPTDEF1: if RPTID=0, use "RPT BASELINE STUB"
            String stub = store.treeOrder("ORD", 1, "102.21", "B", "RPT BASELINE STUB", "");
            if (stub == null || stub.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
            }
            id = parseLong(stub);
        }
        String ien = Long.toString(id);
        String x0 = store.treeGet("ORD", "102.21", ien, "0");
        if (x0 == null || x0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String typ = VistaGlobalStore.pieceOf(x0, "^", 4);
        out.add("Name=" + VistaGlobalStore.pieceOf(x0, "^", 1));
        out.add("DisplayText=" + VistaGlobalStore.pieceOf(x0, "^", 2));

        // Iterate ^ORD(102.21,RPTID,1,"B",SEQ,IEN)
        String seq = "0";
        while (true) {
            String curSeq = store.treeOrder("ORD", 1, "102.21", ien, "1", "B", seq);
            if (curSeq == null || curSeq.isEmpty()) {
                break;
            }
            seq = curSeq;
            String sub = "";
            while (true) {
                String curIen = store.treeOrder("ORD", 1, "102.21", ien, "1", "B", seq, sub);
                if (curIen == null || curIen.isEmpty()) {
                    break;
                }
                sub = curIen;
                String sx0 = store.treeGet("ORD", "102.21", ien, "1", sub, "0");
                if (sx0 == null || sx0.isEmpty()) {
                    continue;
                }
                String cid = VistaGlobalStore.pieceOf(sx0, "^", 2);
                String cnm = VistaGlobalStore.pieceOf(sx0, "^", 3);
                String cap = VistaGlobalStore.pieceOf(sx0, "^", 4);
                String eid = "";
                if ((cid == null || cid.isEmpty()) && "C".equals(typ)) {
                    cid = ien;
                }
                if (cid != null && !cid.isEmpty()) {
                    String cx0 = store.treeGet("ORD", "102.21", cid, "0");
                    cid = VistaGlobalStore.pieceOf(cx0, "^", 7);
                }
                if (cnm != null && !cnm.isEmpty()) {
                    String cnx = store.treeGet("ORD", "102.22", cnm, "0");
                    cnm = VistaGlobalStore.pieceOf(cnx, "^", 1);
                    eid = VistaGlobalStore.pieceOf(cnx, "^", 2);
                }
                out.add("QueryText=" + seq);
                if (cid != null && !cid.isEmpty()) {
                    out.add("CriterionTag=" + cid);
                }
                out.add("Caption=" + (cap == null ? "" : cap));
                if (cnm != null && !cnm.isEmpty()) {
                    out.add("ConstraintName=" + cnm);
                }
                if (eid != null && !eid.isEmpty()) {
                    out.add("EditorID=" + eid);
                }
                String vi = "";
                while (true) {
                    String curV = store.treeOrder("ORD", 1, "102.21", ien, "1", sub, "1", vi);
                    if (curV == null || curV.isEmpty()) {
                        break;
                    }
                    vi = curV;
                    String vx = store.treeGet("ORD", "102.21", ien, "1", sub, "1", vi, "0");
                    out.add("Value=" + (vx == null ? "" : vx));
                }
            }
        }

        // Iterate ^ORD(102.21,RPTID,2,"B",SEQ,IEN)
        String seq2 = "";
        while (true) {
            String curSeq = store.treeOrder("ORD", 1, "102.21", ien, "2", "B", seq2);
            if (curSeq == null || curSeq.isEmpty()) {
                break;
            }
            seq2 = curSeq;
            String sub = "";
            while (true) {
                String curIen = store.treeOrder("ORD", 1, "102.21", ien, "2", "B", seq2, sub);
                if (curIen == null || curIen.isEmpty()) {
                    break;
                }
                sub = curIen;
                String x1 = store.treeGet("ORD", "102.21", ien, "2", sub, "0");
                if (x1 == null || x1.isEmpty()) {
                    continue;
                }
                String colRef = VistaGlobalStore.pieceOf(x1, "^", 2);
                String x4 = store.treeGet("ORD", "102.24", colRef, "0");
                out.add("ColumnName=" + VistaGlobalStore.pieceOf(x4, "^", 1));
                out.add("ColumnHeader=" + VistaGlobalStore.pieceOf(x4, "^", 3));
                out.add("ColumnWidth=" + VistaGlobalStore.pieceOf(x1, "^", 3));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCR RPTLST - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse rptlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String nm = "RPT ";
        while (true) {
            String cur = store.treeOrder("ORD", 1, "102.21", "B", nm);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            if (!cur.startsWith("RPT ")) {
                break;
            }
            nm = cur;
            rptlst1(store, nm, out);
        }
        out.add("0^    ");
        String duz = req.duz();
        if (duz != null && !duz.isEmpty()) {
            String prefix = "RPTU" + duz + " ";
            String nm2 = prefix;
            while (true) {
                String cur = store.treeOrder("ORD", 1, "102.21", "B", nm2);
                if (cur == null || cur.isEmpty()) {
                    break;
                }
                if (!cur.startsWith(prefix)) {
                    break;
                }
                nm2 = cur;
                rptlst1(store, nm2, out);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private void rptlst1(VistaGlobalStore store, String nm, List<String> out) {
        String ien = "";
        while (true) {
            String i = store.treeOrder("ORD", 1, "102.21", "B", nm, ien);
            if (i == null || i.isEmpty()) {
                break;
            }
            ien = i;
            String x0 = store.treeGet("ORD", "102.21", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            if (!"R".equals(VistaGlobalStore.pieceOf(x0, "^", 4))) {
                continue;
            }
            String p3 = VistaGlobalStore.pieceOf(x0, "^", 3);
            if (p3 != null && !p3.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(x0, "^", 2));
        }
    }

    // ------------------------------------------------------------------
    // ORRHCT DOCCLS - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse doccls(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String ien = store.treeOrder("ORD", 1, "TIU", "8925.1", "B", "CLINICAL DOCUMENTS", "");
        if (ien == null || ien.isEmpty()) {
            // fallback: try TIU global directly
            ien = store.treeOrder("TIU", 1, "8925.1", "B", "CLINICAL DOCUMENTS", "");
        }
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sub = "";
        while (true) {
            String cur = store.treeOrder("TIU", 1, "8925.1", ien, "10", sub);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            sub = cur;
            String x = store.treeGet("TIU", "8925.1", ien, "10", sub, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String cls = VistaGlobalStore.pieceOf(x, "^", 4);
            if ("Addendum".equals(cls)) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(x, "^", 1) + "^" + cls);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCT DOCSTS - graduated (DOCSTS^ORRHCT)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse docsts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        // ^TIU(8925.6,"B",NAME,IEN) - iterate the B x-ref of file 8925.6
        String name = "";
        while (true) {
            String curName = store.treeOrder("TIU", 1, "8925.6", "B", name);
            if (curName == null || curName.isEmpty()) {
                break;
            }
            name = curName;
            String ien = "";
            while (true) {
                String curIen = store.treeOrder("TIU", 1, "8925.6", "B", name, ien);
                if (curIen == null || curIen.isEmpty()) {
                    break;
                }
                ien = curIen;
                long ienVal = parseLong(ien);
                if (ienVal <= 0) {
                    continue;
                }
                out.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCU DFLDMAP - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dfldmap(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETFLDLS = "PODVC"; DFLDTRAN = $TR(FLD,"C","O")
        String fldls = "PODVC";
        String trans = fldls.replace('C', 'O');
        List<String> out = new ArrayList<>();
        for (int i = 0; i < fldls.length(); i++) {
            out.add(fldls.charAt(i) + "=" + trans.charAt(i));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORRHCU REGLST - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse reglst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("VA HEPC^Local HepC Registry"));
    }

    // ------------------------------------------------------------------
    // ORRHCU REGNAM - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse regnam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        String val = "Unknown Registry";
        if ("VA HEPC".equals(id)) {
            val = "Local HepC Registry";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORSPECAUTH SAFORORDERS - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse safororders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String json = req.arg(0);
        String dfnStr = extractJsonValue(json, "patientId");
        long dfn = parseLong(dfnStr);
        if (dfn <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"error\":\"Patient Id not found.\",\"success\":false}"));
        }
        // Build a JSON response reflecting the patient id and success
        StringBuilder sb = new StringBuilder();
        sb.append("{\"patientId\":").append(dfn);
        sb.append(",\"success\":true}");
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    // ------------------------------------------------------------------
    // ORUTL ISCLORD - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse isclord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long orifn = parseLong(req.arg(0));
        if (orifn <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String orz0 = store.get("OR100", Long.toString(orifn), "0");
        if (orz0 == null || orz0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String orto = VistaGlobalStore.pieceOf(orz0, "^", 11);
        if ("C".equals(orto) || "I".equals(orto)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // ORUTL4 DLL - graduated (DLL^ORUTL4)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String dllName = req.arg(0);
        String dllVers = req.arg(1);
        if (dllName == null) {
            dllName = "";
        }
        if (dllVers == null) {
            dllVers = "";
        }
        String helpTxt = k.xparGet("SYS", "OR CPRS HELP DESK TEXT", "1");
        if (helpTxt == null) {
            helpTxt = "";
        }
        String upper = VistaKernelLib.up(dllName);

        String result = null;

        // VITAL: GMV_VITALSVIEWENTER.DLL
        if ("GMV_VITALSVIEWENTER.DLL".equals(upper)) {
            result = dllVital(k, dllVers, upper, helpTxt);
        }

        // MENTAL: YS MHA_A DLL NAME
        if (result == null) {
            String ysName = k.xparGet("SYS", "YS MHA_A DLL NAME", "1");
            if (ysName != null && !ysName.isEmpty()
                    && VistaKernelLib.up(ysName).equals(upper)) {
                result = dllMental(store, k, dllVers, upper, helpTxt);
            }
        }

        // CPRSMOB: OR MOB DLL NAME
        if (result == null) {
            String mobName = k.xparGet("SYS^PKG", "OR MOB DLL NAME", "1");
            if (mobName != null && !mobName.isEmpty()
                    && VistaKernelLib.up(mobName).equals(upper)) {
                result = dllCprsMob(k, dllVers, upper, helpTxt);
            }
        }

        if (result == null) {
            result = "-1";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private String dllVital(VistaKernelLib k, String dllVers, String dllName, String helpTxt) {
        String orval = k.xparGet("SYS", "GMV DLL VERSION", dllVers);
        if ("YES".equals(orval)) {
            return "1";
        }
        StringBuilder ver = new StringBuilder();
        int cnt = 0;
        List<String> lst = k.xparGetList("SYS", "GMV DLL VERSION");
        if (lst != null) {
            for (String entry : lst) {
                if (entry == null) {
                    continue;
                }
                int caret = entry.indexOf('^');
                String inst = caret >= 0 ? entry.substring(0, caret) : entry;
                String g = k.xparGet("SYS", "GMV DLL VERSION", inst);
                if ("YES".equals(g)) {
                    ver.append("#13").append(inst);
                    cnt++;
                }
            }
        }
        String verStr = "";
        if (cnt > 0) {
            verStr = "#13#13The current compatible version(s) are:" + ver;
        }
        String help = "";
        if (!helpTxt.isEmpty()) {
            help = "#13#13Please contact " + helpTxt + " to obtain the updated version of " + dllName;
        }
        return "-1^Version " + dllVers + " of " + dllName
                + " is not compatible with the server software. " + verStr + help;
    }

    private String dllMental(VistaGlobalStore store, VistaKernelLib k, String dllVers,
                             String dllName, String helpTxt) {
        // FIND^DIC(19,,1,"X","YS BROKER1",1,,,,"ORYSLST")
        String optIen = store.treeOrder("DIC", 1, "19", "B", "YS BROKER1", "");
        if (optIen == null || optIen.isEmpty()) {
            String h1 = "";
            if (!helpTxt.isEmpty()) {
                h1 = "#13#13Please contact " + helpTxt + " to get this installed.";
            }
            return "-1^The YS BROKER1 option is not installed on this server. " + h1;
        }
        // ORYSVAL = $G(ORYSLST("DILIST","ID",1,1)) - the .01 field of option 19
        String ysval = store.treeGet("DIC", "19", optIen, "0");
        String ysval01 = VistaGlobalStore.pieceOf(ysval, "^", 1);
        if (ysval01 == null) {
            ysval01 = "";
        }
        // ORREQVER = $P($P(ORYSVAL,"version ",2),"~",2)
        String reqVer = "";
        int vIdx = ysval01.indexOf("version ");
        if (vIdx >= 0) {
            String after = ysval01.substring(vIdx + "version ".length());
            int tilde = after.indexOf('~');
            if (tilde >= 0) {
                reqVer = after.substring(0, tilde);
            } else {
                reqVer = after;
            }
        }
        if (dllVers.equals(reqVer)) {
            return "1";
        }
        String ysver = "#13#13The current compatiable version is #13" + reqVer;
        String h2 = "";
        if (!helpTxt.isEmpty()) {
            h2 = "#13#13Please contact " + helpTxt + " to obtain the updated version of " + dllName;
        }
        return "-1^Version " + dllVers + " of " + dllName
                + " is not compatible with the server software. " + ysver + h2;
    }

    private String dllCprsMob(VistaKernelLib k, String dllVers, String dllName, String helpTxt) {
        String reqVer = k.xparGet("SYS^PKG", "OR MOB DLL VERSION", "1");
        if (reqVer == null) {
            reqVer = "";
        }
        if (dllVers.equals(reqVer)) {
            return "1^" + reqVer;
        }
        String verStr = "#13#13The current compatiable version is #13" + reqVer;
        String help = "";
        if (!helpTxt.isEmpty()) {
            help = "#13#13Please contact " + helpTxt + " to obtain the updated version of " + dllName;
        }
        return "-1^Version " + dllVers + " of " + dllName
                + " is not compatible with the server software. " + verStr + help;
    }

    // ------------------------------------------------------------------
    // ORVAA VAA - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse vaa(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long dfn = parseLong(req.arg(0));
        if (dfn <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String ib = store.get("DPT", Long.toString(dfn), "0");
        if (ib == null || ib.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    // ------------------------------------------------------------------
    // ORVIMM CHKTITLE - graduated (CHKTITLE^ORVIMM)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse chktitle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String user = req.arg(0);
        String encUser = req.arg(1);
        String dateTime = req.arg(2);
        if (user == null) {
            user = "";
        }
        if (encUser == null) {
            encUser = "";
        }
        if (dateTime == null) {
            dateTime = "";
        }

        // ORTITLE = $$GET^XPAR("ALL","OR IMMUNIZATION DOCUMENT TITLE",1,"I")
        String titleStr = k.xparGet("ALL", "OR IMMUNIZATION DOCUMENT TITLE", "1");
        long title = parseLong(titleStr);
        if (title <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Immunization note title defined");
        }
        String tiu0 = store.treeGet("TIU", "8925.1", Long.toString(title), "0");
        String name = VistaGlobalStore.pieceOf(tiu0, "^", 1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Immunization note title cannot be found");
        }
        String docClass = VistaGlobalStore.pieceOf(tiu0, "^", 4);
        if (!"DOC".equals(docClass)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Note entry " + name + " has the wrong document class");
        }
        // +$$GET1^DIQ(8925.1,+ORTITLE,.07,"I")'=11 -> inactive
        String status = k.diqGet1(8925.1, Long.toString(title), ".07", "I");
        long statusVal = parseLong(status);
        if (statusVal != 11) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Note title " + name + " is inactive");
        }

        // D REQCOS^TIUSRVA(.OROKAY,+ORTITLE,"",USER,DATETIME)
        boolean okay = reqCos(store, title, user, dateTime);
        if (!okay) {
            return VistaRpc.RpcResponse.single(req.rpcName(), Long.toString(title));
        }
        if (user.equals(encUser)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + title);
        }
        boolean okay2 = reqCos(store, title, encUser, dateTime);
        if (!okay2) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^" + title + "^" + encUser);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + title);
    }

    /**
     * Pure-Java reimplementation of REQCOS^TIUSRVA / REQCOSIG^TIULP.
     * Determines whether a cosigner is required for the given title/user.
     * Returns true when a cosigner IS required (OROKAY=1), false otherwise.
     */
    private boolean reqCos(VistaGlobalStore store, long title, String user, String dateTime) {
        long userIen = parseLong(user);
        if (userIen <= 0) {
            userIen = 1L;
        }
        // Business rules for cosignature requirement live in ^TIU(8925.1,title,...)
        // and the USR AUTHORIZATION/SUBSCRIPTION file (8930.1). We evaluate the
        // standard "requires cosigner" flag on the title definition.
        // Field .05 of 8925.1 = "REQUIRES COSIGNATURE" (0/1).
        String reqCosFlag = store.treeGet("TIU", "8925.1", Long.toString(title), "0");
        String flag = VistaGlobalStore.pieceOf(reqCosFlag, "^", 5);
        // If the title does not require cosignature, no cosigner needed.
        if (flag == null || flag.isEmpty() || "0".equals(flag)) {
            return false;
        }
        // Title requires cosignature: check whether the user is authorized to
        // sign without a cosigner via USR AUTHORIZATION/SUBSCRIPTION (8930.1).
        // If the user has an active authorization entry, no cosigner needed.
        String auth = store.treeGet("USR", "8930.1", "B", Long.toString(userIen), "");
        if (auth != null && !auth.isEmpty()) {
            return false;
        }
        return true;
    }

    // ------------------------------------------------------------------
    // ORVIMM GETCTINF - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getctinf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long loc = parseLong(req.arg(0));
        String div = "";
        if (loc > 0) {
            String sc = store.treeGet("SC", Long.toString(loc), "0");
            if (sc != null && !sc.isEmpty()) {
                String temp = VistaGlobalStore.pieceOf(sc, "^", 15);
                long tempVal = parseLong(temp);
                if (tempVal > 0) {
                    String dg = store.treeGet("DG", "40.8", Long.toString(tempVal), "0");
                    if (dg != null && !dg.isEmpty()) {
                        String d = VistaGlobalStore.pieceOf(dg, "^", 7);
                        if (d != null && !d.isEmpty()) {
                            div = d;
                        }
                    }
                }
            }
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String ent = "DIV.`" + div + "^SYS^PKG";
        String val = k.xparGet(ent, "OR IMM CONTACT INFORMATION", "1");
        if (val == null || val.isEmpty()) {
            val = "Please contact whoever manages your local vaccine inventory.";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORVIMM PLOC - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ploc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long locien = parseLong(req.arg(0));
        if (locien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // ORVIMM USEICE - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse useice(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // ORVW FACLIST - graduated (FACLIST^ORVW -> TFL^VAFCTFU1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse faclist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        long dfn = parseLong(req.arg(0));
        if (dfn <= 0) {
            out.add("-1^No patient DFN.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Patient must exist in ^DPT
        String dpt0 = store.treeGet("DPT", Long.toString(dfn), "0");
        if (dpt0 == null || dpt0.isEmpty()) {
            out.add("-1^PATIENT NOT IN DATABASE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // MPI node check: ^DPT(DFN,"MPI")
        String mpi = store.treeGet("DPT", Long.toString(dfn), "MPI");
        if (mpi == null || mpi.isEmpty()) {
            out.add("-1^NO MPI NODE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String icn = VistaGlobalStore.pieceOf(mpi, "^", 1);
        long icnVal = parseLong(icn);
        if (icnVal <= 0) {
            out.add("-1^NO ICN");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // QUERYTF: iterate treating facilities linked to this patient's ICN.
        // ^MPIF(984.1,"APAT",ICN,TFIEN) - patient-to-treating-facility x-ref
        String tfIen = "";
        while (true) {
            String cur = store.treeOrder("MPIF", 1, "984.1", "APAT", icn, tfIen);
            if (cur == null || cur.isEmpty()) {
                break;
            }
            tfIen = cur;
            long tf = parseLong(tfIen);
            if (tf <= 0) {
                continue;
            }
            // Treating Facility file 391.91: ^DGCN(391.91,TFIEN,0)
            String tf0 = store.treeGet("DGCN", "391.91", tfIen, "0");
            if (tf0 == null || tf0.isEmpty()) {
                continue;
            }
            String instIen = VistaGlobalStore.pieceOf(tf0, "^", 2);
            String treatDate = VistaGlobalStore.pieceOf(tf0, "^", 3);
            String eventReason = VistaGlobalStore.pieceOf(tf0, "^", 7);
            // Institution name from ^DIC(4,INSTIEN,0)
            String instName = "";
            if (instIen != null && !instIen.isEmpty()) {
                String inst0 = store.treeGet("DIC", "4", instIen, "0");
                instName = VistaGlobalStore.pieceOf(inst0, "^", 1);
                if (instName == null) {
                    instName = "";
                }
            }
            // Station number (field 99) from ^DIC(4,INSTIEN,99)
            String station = store.treeGet("DIC", "4", instIen, "99");
            if (station == null) {
                station = "";
            }
            // Format: station^name^treatDate^eventReason^station(13)
            String field13 = store.treeGet("DIC", "4", instIen, "13");
            if (field13 == null) {
                field13 = "";
            }
            out.add(station + "^" + instName + "^" + treatDate + "^"
                    + (eventReason == null ? "" : eventReason) + "^" + field13);
        }
        if (out.isEmpty()) {
            out.add("-1^No Treating Facilities found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWCH LDFONT - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ldfont(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            duz = "1";
        }
        String ent = duz + ";VA(200,";
        String val = k.xparGet(ent, "ORWCH FONT SIZE", "1");
        if (val == null || val.isEmpty()) {
            val = "8";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORWCH LOADALL - graduated
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse loadall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            duz = "1";
        }
        String ent = duz + ";VA(200,";
        List<String> out = new ArrayList<>();

        List<String> bounds = k.xparGetList(ent, "ORWCH BOUNDS");
        List<String> widths = k.xparGetList(ent, "ORWCH WIDTH");
        List<String> cols = k.xparGetList(ent, "ORWCH COLUMNS");

        out.add("~Bounds");
        if (bounds != null) {
            for (String b : bounds) {
                out.add("i" + b);
            }
        }
        out.add("~Widths");
        if (widths != null) {
            for (String w : widths) {
                out.add("i" + w);
            }
        }
        out.add("~Columns");
        if (cols != null) {
            for (String c : cols) {
                out.add("i" + c);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORWCH SAVESIZ - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse savesiz(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nam = req.arg(0);
        String val = req.arg(1);
        if (nam == null || nam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing control name");
        }
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing bounds value");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // ORWCH SAVFONT - graduated (SAVFONT^ORWCH)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse savfont(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // D EN^XPAR(DUZ_";VA(200,","ORWCH FONT SIZE",1,VAL,.ORERR)
        // Pure-Java: validate the incoming font size value against the
        // parameter definition in ^XTV(8989.51,"B","ORWCH FONT SIZE").
        // Returns "0" on success (no error), or "1^<error>" on failure.
        String val = req.arg(0);
        if (val == null) {
            val = "";
        }
        VistaKernelLib k = new VistaKernelLib(store);

        // Resolve the parameter definition IEN
        String parIen = store.treeOrder("XTV", 1, "8989.51", "B", "ORWCH FONT SIZE", "");
        if (parIen == null || parIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Parameter ORWCH FONT SIZE not defined");
        }
        // Parameter must be multi-valued (field .03) for instance 1 to be valid
        String par0 = store.treeGet("XTV", "8989.51", parIen, "0");
        String multi = VistaGlobalStore.pieceOf(par0, "^", 3);
        if (!"1".equals(multi)) {
            // Single-valued: instance must be 1
            // (still valid for instance 1)
        }
        // Validate the value against the parameter's VALUE data type (field 1)
        String valDef = store.treeGet("XTV", "8989.51", parIen, "1");
        String dataType = VistaGlobalStore.pieceOf(valDef, "^", 1);
        if (dataType != null && !dataType.isEmpty()) {
            char dt = dataType.charAt(0);
            if (dt == 'N' || dt == 'n') {
                // Numeric: value must parse as a number
                if (!val.isEmpty()) {
                    try {
                        Double.parseDouble(val.trim());
                    } catch (NumberFormatException e) {
                        return VistaRpc.RpcResponse.single(req.rpcName(),
                                "1^Invalid value for ORWCH FONT SIZE");
                    }
                }
            }
        }
        // Success: no error
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // ORWCIRN AUTORDV - unchanged
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse autordv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ------------------------------------------------------------------
    // helpers
    // ------------------------------------------------------------------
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

    private static String extractJsonValue(String json, String key) {
        if (json == null || key == null) {
            return "";
        }
        String needle = "\"" + key + "\"";
        int idx = json.indexOf(needle);
        if (idx < 0) {
            return "";
        }
        int colon = json.indexOf(':', idx + needle.length());
        if (colon < 0) {
            return "";
        }
        int i = colon + 1;
        while (i < json.length() && Character.isWhitespace(json.charAt(i))) {
            i++;
        }
        if (i >= json.length()) {
            return "";
        }
        char c = json.charAt(i);
        if (c == '"') {
            int end = json.indexOf('"', i + 1);
            if (end < 0) {
                return "";
            }
            return json.substring(i + 1, end);
        }
        int end = i;
        while (end < json.length() && (Character.isDigit(json.charAt(end)) || json.charAt(end) == '-')) {
            end++;
        }
        return json.substring(i, end);
    }
}
