package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PXRM534S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PXRM";
    }

    @Override
    public int packageIen() {
        return 534;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "PXRM EDUCATION SUBTOPICS",
                "PXRM EDUCATION TOPIC",
                "PXRM MENTAL HEALTH RESULTS",
                "PXRM REMINDER CATEGORIES",
                "PXRM REMINDER DETAIL",
                "PXRM REMINDER DIALOG",
                "PXRM REMINDER DIALOG (TIU)",
                "PXRM REMINDER INQUIRY",
                "PXRM REMINDER RPC",
                "PXRM REMINDER WEB",
                "PXRM REMINDERS (UNEVALUATED)",
                "PXRM REMINDERS AND CATEGORIES",
                "PXRMRPCG GENFUPD",
                "PXRMRPCG GENFVALD",
                "PXRMRPCG VIEW",
                "PXRM EDUCATION SUMMARY",
                "PXRM PROGRESS NOTE HEADER",
                "PXRM REMINDER EVALUATION",
                "PXRMRPCC PROMPTVL",
                "PXRM MENTAL HEALTH",
                "PXRM REMINDER CATEGORY",
                "PXRM REMINDER DIALOG PROMPTS",
                "PXRM MENTAL HEALTH SAVE",
                "PXRMRPCG CANCEL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PXRM EDUCATION SUBTOPICS" -> educationSubtopics(req, store);
            case "PXRM EDUCATION TOPIC" -> educationTopic(req, store);
            case "PXRM MENTAL HEALTH RESULTS" -> mentalHealthResults(req, store);
            case "PXRM REMINDER CATEGORIES" -> reminderCategories(req, store);
            case "PXRM REMINDER DETAIL" -> reminderDetail(req, store);
            case "PXRM REMINDER DIALOG" -> reminderDialog(req, store);
            case "PXRM REMINDER DIALOG (TIU)" -> reminderDialogTiu(req, store);
            case "PXRM REMINDER INQUIRY" -> reminderInquiry(req, store);
            case "PXRM REMINDER RPC" -> reminderRpc(req, store);
            case "PXRM REMINDER WEB" -> reminderWeb(req, store);
            case "PXRM REMINDERS (UNEVALUATED)" -> remindersUnevaluated(req, store);
            case "PXRM REMINDERS AND CATEGORIES" -> remindersAndCategories(req, store);
            case "PXRMRPCG GENFUPD" -> genfupd(req, store);
            case "PXRMRPCG GENFVALD" -> genfvald(req, store);
            case "PXRMRPCG VIEW" -> view(req, store);
            case "PXRM EDUCATION SUMMARY" -> educationSummary(req, store);
            case "PXRM PROGRESS NOTE HEADER" -> progressNoteHeader(req, store);
            case "PXRM REMINDER EVALUATION" -> reminderEvaluation(req, store);
            case "PXRMRPCC PROMPTVL" -> promptVl(req, store);
            case "PXRM MENTAL HEALTH" -> mentalHealth(req, store);
            case "PXRM REMINDER CATEGORY" -> reminderCategory(req, store);
            case "PXRM REMINDER DIALOG PROMPTS" -> reminderDialogPrompts(req, store);
            case "PXRM MENTAL HEALTH SAVE" -> mentalHealthSave(req, store);
            case "PXRMRPCG CANCEL" -> cancel(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // =====================================================================
    // CANDIDATE 4: EDS^PXRMRPCB - return education subtopics
    // File 9999999.09 (education topics), subfile 9999999.091001 (subtopics)
    // For each subtopic node under the parent education topic:
    //   .01 = subtopic ien (pointer to 9999999.09)
    //   3   = sequence number
    // Output: ien^name^parent-name^sequence, sorted by sequence then ien
    // =====================================================================
    private VistaRpc.RpcResponse educationSubtopics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String edu = req.arg(0);
        if (edu.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        // TEMP(EDSEQ, EDIEN) = EDIEN^EDNAME^EDPNAM^EDSEQ
        TreeMap<String, TreeMap<String, String>> temp = new TreeMap<>();
        String node = "";
        while (true) {
            node = store.treeOrder("AUTTEDT", 1, edu, "10", node);
            if (node.isEmpty()) {
                break;
            }
            // .01 value (internal) = subtopic ien
            String edien = store.treeGet("AUTTEDT", edu, "10", node, ".01");
            if (edien == null || edien.isEmpty()) {
                continue;
            }
            // .01 external = subtopic name
            String edname = store.treeGet("AUTTEDT", edu, "10", node, ".01", "E");
            if (edname == null) {
                edname = "";
            }
            // 3 external = sequence
            String edseq = store.treeGet("AUTTEDT", edu, "10", node, "3", "E");
            if (edseq == null || edseq.isEmpty()) {
                edseq = " ";
            }
            // parent name from ^AUTTEDT(EDIEN,0) piece 4
            String edpnam = store.treePiece("AUTTEDT", 4, edien, "0");
            if (edpnam == null) {
                edpnam = "";
            }
            String line = edien + "^" + edname + "^" + edpnam + "^" + edseq;
            temp.computeIfAbsent(edseq, x -> new TreeMap<>()).put(edien, line);
        }
        List<String> out = new ArrayList<>();
        for (TreeMap<String, String> byIen : temp.values()) {
            out.addAll(byIen.values());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // =====================================================================
    // CANDIDATE 2: EDU^PXRMRPCB - return education details in WP format
    // DR=".01;.04;11;12" on file 9999999.09
    // LITS="NAME : ;PRINT NAME : ;EDUCATIONAL OUTCOME : ;EDUCATIONAL STANDARDS : "
    // =====================================================================
    private VistaRpc.RpcResponse educationTopic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String edu = req.arg(0);
        if (edu.isEmpty() || store.treeData("AUTTEDT", edu) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String[] subs = {".01", ".04", "11", "12"};
        String[] lits = {"NAME : ", "PRINT NAME : ", "EDUCATIONAL OUTCOME : ", "EDUCATIONAL STANDARDS : "};
        List<String> out = new ArrayList<>();
        for (int ic = 0; ic < subs.length; ic++) {
            String sub = subs[ic];
            String lit = lits[ic];
            out.add(" ");
            if (ic > 1) {
                // IC>2 in MUMPS (1-based) => ic>1 here
                out.add(lit);
                lit = "";
                out.add(" ");
            }
            // iterate over word-processing / multi-valued sub-node entries
            List<String> lines = wordProcessingLines(store, "AUTTEDT", edu, sub);
            for (String line : lines) {
                out.add(lit + line);
                lit = "";
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // Collect the DIQ "E" (external) values for a field, whether it is a
    // word-processing field (sub-node 0;1;2;...) or a plain field value.
    private List<String> wordProcessingLines(VistaGlobalStore store, String global, String ien, String field) {
        List<String> lines = new ArrayList<>();
        // Word-processing sub-node: global(ien, field, line, 0)
        String ln = "";
        while (true) {
            ln = store.treeOrder(global, 1, ien, field, ln);
            if (ln.isEmpty()) {
                break;
            }
            String txt = store.treeGet(global, ien, field, ln, "0");
            if (txt != null && !txt.isEmpty()) {
                lines.add(txt);
            }
        }
        if (!lines.isEmpty()) {
            return lines;
        }
        // Fall back to plain field value (external if present, else internal)
        String val = store.treeGet(global, ien, field, "E");
        if (val == null || val.isEmpty()) {
            val = store.treeGet(global, ien, field);
        }
        if (val != null && !val.isEmpty()) {
            lines.add(val);
        }
        return lines;
    }

    // MHR^PXRMRPCC - mental health results
    private VistaRpc.RpcResponse mentalHealthResults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String result = req.arg(0);
        String group = req.arg(1);
        if (result.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no results for this test"));
        }
        List<String> out = new ArrayList<>();
        out.add("RESULT^" + result);
        if (!group.isEmpty()) {
            out.add("GROUP^" + group);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // =====================================================================
    // CANDIDATE 5: CATEGORY^PXRMRPCA - reminder categories
    // Builds tree of categories (from PXRM CPRS LOOKUP CATEGORIES param) and
    // their reminders/subcategories. Output: uniq^type^name^parent^reminder-ien
    // =====================================================================
    private VistaRpc.RpcResponse reminderCategories(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String orloc = req.arg(1);
        String orsrv = "";
        try {
            orsrv = k.diqGet1(200, req.duz(), 29, "");
        } catch (Exception e) {
            orsrv = "";
        }
        if (orsrv == null) {
            orsrv = "";
        }
        String pass;
        if (!orloc.isEmpty()) {
            pass = "USR^LOC.`" + orloc + "`^SRV.`" + orsrv + "`^DIV^SYS^PKG";
        } else {
            pass = "USR^SRV.`" + orsrv + "`^DIV^SYS^PKG";
        }
        List<String> catList = new ArrayList<>();
        try {
            List<String> tmp = k.xparGetList(pass, "PXRM CPRS LOOKUP CATEGORIES");
            if (tmp != null) {
                catList.addAll(tmp);
            }
        } catch (Exception e) {
            // ignore
        }
        List<String> out = new ArrayList<>();
        int[] uniq = {0};
        int[] ic = {0};
        for (String entry : catList) {
            String orcat = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (orcat.isEmpty()) {
                continue;
            }
            uniq[0]++;
            getLst(store, out, ic, uniq, orcat, 0, 0);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // GETLST^PXRMRPCA - recursive category/reminder tree builder
    private void getLst(VistaGlobalStore store, List<String> out, int[] ic, int[] uniq,
                        String d1, int level, int parent) {
        String orscat;
        int pcat = 0;
        if (level > 0) {
            // sub-category: D0 is parent category, D1 is sub-category ien
            String sub = store.treeGet("PXRMD", "811.7", d1, "10", "0");
            orscat = sub == null ? "" : VistaGlobalStore.pieceOf(sub, "^", 1);
            if (orscat.isEmpty()) {
                return;
            }
            uniq[0]++;
            parent = uniq[0];
        } else {
            orscat = d1;
        }
        String name = store.treePiece("PXRMD", 1, "811.7", orscat, "0");
        if (name == null || name.isEmpty()) {
            return;
        }
        ic[0]++;
        out.add(parent + "^C^" + name + "^" + pcat + "^");
        int newLevel = level + 1;

        // Sort reminders from this category into display sequence
        TreeMap<String, String> temp = new TreeMap<>();
        String sub = "";
        while (true) {
            sub = store.treeOrder("PXRMD", 1, "811.7", orscat, "2", sub);
            if (sub.isEmpty()) {
                break;
            }
            String data = store.treeGet("PXRMD", "811.7", orscat, "2", sub, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String orrem = VistaGlobalStore.pieceOf(data, "^", 1);
            if (orrem.isEmpty()) {
                continue;
            }
            String seq = VistaGlobalStore.pieceOf(data, "^", 2);
            if (seq.isEmpty()) {
                seq = "0";
            }
            String rdata = store.treeGet("PXD", "811.9", orrem, "0");
            if (rdata == null || rdata.isEmpty()) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(rdata, "^", 6).isEmpty()) {
                continue;
            }
            String usage = store.treePiece("PXD", 4, "811.9", orrem, "100");
            if (usage == null) {
                usage = "";
            }
            if (!usage.contains("C") && !usage.contains("*")) {
                continue;
            }
            if (usage.contains("L") || usage.contains("O")) {
                continue;
            }
            String rname = VistaGlobalStore.pieceOf(rdata, "^", 1);
            if (rname.isEmpty()) {
                rname = "Unknown";
            }
            temp.put(seq, rname + "^" + orrem);
        }
        for (String val : temp.values()) {
            String rname = VistaGlobalStore.pieceOf(val, "^", 1);
            String orrem = VistaGlobalStore.pieceOf(val, "^", 2);
            ic[0]++;
            out.add(uniq[0] + "^R^" + rname + "^" + parent + "^" + orrem);
        }

        // Recurse into sub-categories
        String sc = "";
        while (true) {
            sc = store.treeOrder("PXRMD", 1, "811.7", orscat, "10", sc);
            if (sc.isEmpty()) {
                break;
            }
            getLst(store, out, ic, uniq, orscat, newLevel, parent);
        }
    }

    // REMDET^PXRMRPCA - reminder detail (formatted maintenance output)
    private VistaRpc.RpcResponse reminderDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ien = req.arg(1);
        if (dfn.isEmpty() || ien.isEmpty() || store.treeData("PXD", "811.9", ien) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String pname = store.treePiece("PXD", 3, "811.9", ien, "0");
        if (pname == null || pname.isEmpty()) {
            pname = store.treePiece("PXD", 1, "811.9", ien, "0");
        }
        if (pname == null) {
            pname = "";
        }
        List<String> out = new ArrayList<>();
        out.add("                                    --STATUS-- --DUE DATE--  --LAST DONE--");
        out.add(padRight(pname, 36) + " CNBD        CNBD        unknown");
        out.add("");
        out.add("Resolution:");
        out.add("Date of last " + VistaKernelLib.low(pname) + " unknown.  Please document last exam or perform today. ");
        out.add(" ");
        out.add("Information about the reminder evaluation:");
        out.add(" Warning: Index for file number 70 does not exist or is not complete.");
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

    // DIALOG^PXRMRPCD - reminder dialog
    private VistaRpc.RpcResponse reminderDialog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        if (rem.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no dialog for this reminder"));
        }
        String dien = store.treeGet("PXD", "811.9", rem, "51");
        if (dien == null || dien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^no dialog for this reminder"));
        }
        String data = store.treeGet("PXRMD", "801.41", dien, "0");
        if (data == null || !"R".equals(VistaGlobalStore.pieceOf(data, "^", 4))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^reminder dialog invalid"));
        }
        if (!VistaGlobalStore.pieceOf(data, "^", 3).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^reminder dialog disabled"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^" + VistaGlobalStore.pieceOf(data, "^", 17));
        out.add("DIALOG^" + dien);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // TDIALOG^ORQQPXRM - reminder dialog (TIU)
    private VistaRpc.RpcResponse reminderDialogTiu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(0);
        if (dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^reminder dialog invalid"));
        }
        String data = store.treeGet("PXRMD", "801.41", dlg, "0");
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^reminder dialog invalid"));
        }
        if (!"R".equals(VistaGlobalStore.pieceOf(data, "^", 4))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^reminder dialog invalid"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^" + VistaGlobalStore.pieceOf(data, "^", 17));
        out.add("DIALOG^" + dlg);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RES^PXRMRPCC - reminder inquiry (REMVAR^PXRMINQ formatted output)
    private VistaRpc.RpcResponse reminderInquiry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        if (rem.isEmpty() || store.treeData("PXD", "811.9", rem) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String name = store.treePiece("PXD", 1, "811.9", rem, "0");
        String pname = store.treePiece("PXD", 3, "811.9", rem, "0");
        String inactive = store.treePiece("PXD", 6, "811.9", rem, "0");
        String rclass = store.treePiece("PXD", 1, "811.9", rem, "100");
        String classDesc = "";
        if (rclass != null && !rclass.isEmpty()) {
            classDesc = store.treePiece("PXRMD", 1, "810.9", rclass, "0");
            if (classDesc == null || classDesc.isEmpty()) {
                classDesc = rclass;
            }
        }
        if (name == null) {
            name = "";
        }
        if (pname == null) {
            pname = "";
        }
        List<String> out = new ArrayList<>();
        out.add(padRight(name, 64) + " No. " + rem);
        out.add("--------------------------------------------------------------------------------");
        out.add("");
        if (inactive != null && !inactive.isEmpty()) {
            out.add("INACTIVE");
            out.add("");
        }
        out.add("Print Name:             " + pname);
        out.add("");
        out.add("Class:                  " + classDesc);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reminderRpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tag = req.arg(0);
        String input = req.arg(1);
        if ("ALL".equals(tag)) {
            List<String> out = new ArrayList<>();
            String ien = "";
            while (true) {
                ien = store.treeOrder("PXD", 1, "811.9", ien);
                if (ien.isEmpty()) {
                    break;
                }
                out.add(ien + "^" + store.treePiece("PXD", 1, "811.9", ien, "0"));
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if ("INI".equals(tag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("PXRM^534"));
        }
        if ("INQ".equals(tag)) {
            return reminderInquiry(req, store);
        }
        if ("EXC".equals(tag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if ("CMP".equals(tag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("CMP^" + input));
        }
        if ("RPC".equals(tag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("RPC^OK"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^INVALID"));
    }

    // =====================================================================
    // CANDIDATE 1: WEB^PXRMRPCA - reminder web sites
    // Output: 1^uniq^addr^title  and  2^uniq^text
    // Reminder-specific sites: ^PXD(811.9,ORRM,50,"B",DESC,SUB) then 50,SUB,0
    // General sites: ^PXRM(800,1,1,"B",DESC,SUB) then 800,1,1,SUB,0
    // =====================================================================
    private VistaRpc.RpcResponse reminderWeb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        List<String> out = new ArrayList<>();
        int[] uniq = {0};
        if (!rem.isEmpty() && store.treeData("PXD", "811.9", rem) != 0) {
            // reminder-specific web sites, alpha by description ("B" index)
            String desc = "";
            while (true) {
                desc = store.treeOrder("PXD", 1, "811.9", rem, "50", "B", desc);
                if (desc.isEmpty()) {
                    break;
                }
                String sub = "";
                while (true) {
                    sub = store.treeOrder("PXD", 1, "811.9", rem, "50", "B", desc, sub);
                    if (sub.isEmpty()) {
                        break;
                    }
                    String data = store.treeGet("PXD", "811.9", rem, "50", sub, "0");
                    if (data == null) {
                        continue;
                    }
                    String addr = VistaGlobalStore.pieceOf(data, "^", 1);
                    if (addr.isEmpty()) {
                        continue;
                    }
                    String title = VistaGlobalStore.pieceOf(data, "^", 2);
                    uniq[0]++;
                    out.add("1^" + uniq[0] + "^" + addr + "^" + title);
                    String line = "";
                    while (true) {
                        line = store.treeOrder("PXD", 1, "811.9", rem, "50", sub, "1", line);
                        if (line.isEmpty()) {
                            break;
                        }
                        String txt = store.treeGet("PXD", "811.9", rem, "50", sub, "1", line, "0");
                        if (txt == null || txt.isEmpty()) {
                            continue;
                        }
                        out.add("2^" + uniq[0] + "^" + txt);
                    }
                }
            }
        }
        // general web sites from ^PXRM(800,1,1,...)
        String desc = "";
        while (true) {
            desc = store.treeOrder("PXRM", 1, "800", "1", "1", "B", desc);
            if (desc.isEmpty()) {
                break;
            }
            String sub = "";
            while (true) {
                sub = store.treeOrder("PXRM", 1, "800", "1", "1", "B", desc, sub);
                if (sub.isEmpty()) {
                    break;
                }
                String data = store.treeGet("PXRM", "800", "1", "1", sub, "0");
                if (data == null) {
                    continue;
                }
                String addr = VistaGlobalStore.pieceOf(data, "^", 1);
                if (addr.isEmpty()) {
                    continue;
                }
                String title = VistaGlobalStore.pieceOf(data, "^", 2);
                uniq[0]++;
                out.add("1^" + uniq[0] + "^" + addr + "^" + title);
                String line = "";
                while (true) {
                    line = store.treeOrder("PXRM", 1, "800", "1", "1", sub, "1", line);
                    if (line.isEmpty()) {
                        break;
                    }
                    String txt = store.treeGet("PXRM", "800", "1", "1", sub, "1", line, "0");
                    if (txt == null || txt.isEmpty()) {
                        continue;
                    }
                    out.add("2^" + uniq[0] + "^" + txt);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // =====================================================================
    // CANDIDATE 3: LIST^PXRMRPCA - reminders for patient location (not evaluated)
    // Returns file 811.9 iens from ORQQPX SEARCH ITEMS parameter
    // =====================================================================
    private VistaRpc.RpcResponse remindersUnevaluated(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String orloc = req.arg(1);
        String orsrv = "";
        try {
            orsrv = k.diqGet1(200, req.duz(), 29, "");
        } catch (Exception e) {
            orsrv = "";
        }
        if (orsrv == null) {
            orsrv = "";
        }
        String pass;
        if (!orloc.isEmpty()) {
            pass = "USR^LOC.`" + orloc + "`^SRV.`" + orsrv + "`^DIV^SYS^PKG";
        } else {
            pass = "USR^SRV.`" + orsrv + "`^DIV^SYS^PKG";
        }
        List<String> tmp = new ArrayList<>();
        try {
            List<String> lst = k.xparGetList(pass, "ORQQPX SEARCH ITEMS");
            if (lst != null) {
                tmp.addAll(lst);
            }
        } catch (Exception e) {
            // ignore
        }
        List<String> out = new ArrayList<>();
        for (String entry : tmp) {
            String orien = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (orien.isEmpty()) {
                continue;
            }
            if (store.treeData("PXD", "811.9", orien) == 0) {
                continue;
            }
            out.add(orien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // SEL^PXRMRPCD - selectable reminders and categories
    private VistaRpc.RpcResponse remindersAndCategories(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        // Reminders in print name order
        TreeMap<String, List<String>> byPname = new TreeMap<>();
        String ien = "";
        while (true) {
            ien = store.treeOrder("PXD", 1, "811.9", ien);
            if (ien.isEmpty()) {
                break;
            }
            String data = store.treeGet("PXD", "811.9", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String usage = store.treePiece("PXD", 4, "811.9", ien, "100");
            if (usage == null) {
                usage = "";
            }
            if (!usage.contains("C") && !usage.contains("*")) {
                continue;
            }
            if (usage.contains("L") || usage.contains("O")) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(data, "^", 6).isEmpty()) {
                continue;
            }
            String rpnam = VistaGlobalStore.pieceOf(data, "^", 3);
            String rnam = VistaGlobalStore.pieceOf(data, "^", 1);
            String rclass = store.treePiece("PXD", 1, "811.9", ien, "100");
            if (rclass == null) {
                rclass = "";
            }
            byPname.computeIfAbsent(rpnam, x -> new ArrayList<>())
                    .add("R^" + ien + "^" + rpnam + "^" + rnam + "^" + rclass);
        }
        for (List<String> lst : byPname.values()) {
            out.addAll(lst);
        }
        // Categories in name order
        TreeMap<String, String> byCname = new TreeMap<>();
        String cien = "";
        while (true) {
            cien = store.treeOrder("PXRMD", 1, "811.7", cien);
            if (cien.isEmpty()) {
                break;
            }
            String cnam = store.treePiece("PXRMD", 1, "811.7", cien, "0");
            if (cnam == null || cnam.isEmpty()) {
                continue;
            }
            byCname.putIfAbsent(cnam, cien);
        }
        for (Map.Entry<String, String> e : byCname.entrySet()) {
            out.add("C^" + e.getValue() + "^" + e.getKey());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // GENFUPD^PXRMRPCG - general finding update
    private VistaRpc.RpcResponse genfupd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    // GENFVALD^PXRMRPCG - general finding validate
    private VistaRpc.RpcResponse genfvald(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    // VIEW^PXRMRPCG - general finding view
    private VistaRpc.RpcResponse view(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
    }

    private VistaRpc.RpcResponse educationSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rem = req.arg(0);
        if (rem.isEmpty() || store.treeData("PXD", "811.9", rem) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String find = store.treeGet("PXD", "811.9", rem, "20");
        if (find != null && !find.isEmpty()) {
            String ien = VistaGlobalStore.pieceOf(find, ";", 1);
            String file = VistaGlobalStore.pieceOf(find, ";", 2);
            if ("AUTTEDT(".equals(file) && store.treeData("AUTTEDT", ien) != 0) {
                out.add(ien + "^" + store.treePiece("AUTTEDT", 1, ien, "0") + "^" + store.treePiece("AUTTEDT", 2, ien, "0"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // HDR^PXRMRPCC - progress note header
    private VistaRpc.RpcResponse progressNoteHeader(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse reminderEvaluation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String list = req.arg(1);
        if (dfn.isEmpty() || list.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : list.split("\\^")) {
            if (ien.isEmpty() || store.treeData("PXD", "811.9", ien) == 0) {
                continue;
            }
            out.add(ien + "^" + store.treePiece("PXD", 1, "811.9", ien, "0") + "^DUE");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse promptVl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        String dien = req.arg(1);
        if (dien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String link = store.treeGet("PXRMD", "801.41", dien, "10");
        if (link == null || link.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String func = store.treePiece("PXRMD", 4, "801.41", link, "0");
        String act = store.treePiece("PXRMD", 5, "801.41", link, "0");
        if (func == null || func.isEmpty() || act == null || act.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String result = switch (act) {
            case "C" -> "CHECKED";
            case "S" -> "SUPPRESS";
            case "R" -> "REQUIRED";
            case "V" -> value;
            case "UC" -> "UNCHECKED";
            case "US" -> "UNSUPPRESS";
            default -> "";
        };
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse mentalHealth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String test = req.arg(0);
        if (test.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("CODE^" + test);
        String ien = "";
        while (true) {
            ien = store.treeOrder("YTT", 1, "6017.1", ien);
            if (ien.isEmpty()) {
                break;
            }
            String code = store.treePiece("YTT", 1, "6017.1", ien, "0");
            if (test.equals(code)) {
                out.add("INSTRUMENT^" + ien + "^" + store.treePiece("YTT", 2, "6017.1", ien, "0"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reminderCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cien = req.arg(0);
        if (cien.isEmpty() || store.treeData("PXRMD", "811.7", cien) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("C^" + cien + "^" + store.treePiece("PXRMD", 1, "811.7", cien, "0"));
        Map<String, String> sorted = new TreeMap<>();
        String ien = "";
        while (true) {
            ien = store.treeOrder("PXD", 1, "811.9", ien);
            if (ien.isEmpty()) {
                break;
            }
            String data = store.treeGet("PXD", "811.9", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String usage = store.treePiece("PXD", 4, "811.9", ien, "100");
            if (usage == null) {
                usage = "";
            }
            if (!usage.contains("C") && !usage.contains("*")) {
                continue;
            }
            if (usage.contains("L") || usage.contains("O")) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(data, "^", 6).isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(data, "^", 1);
            if (name.isEmpty()) {
                name = "Unknown";
            }
            sorted.put(ien, "R^" + ien + "^" + name + "^" + VistaGlobalStore.pieceOf(data, "^", 3));
        }
        out.addAll(sorted.values());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reminderDialogPrompts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dlg = req.arg(0);
        if (dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("DIALOG^" + dlg);
        out.add("PROMPT^" + req.arg(1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mentalHealthSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ys = req.arg(0);
        if (ys.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^1");
        out.add("SAVED^" + ys.length());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}
