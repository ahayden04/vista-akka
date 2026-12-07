package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S06RpcService implements VistaRpcService {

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
                "ORQQPL PROV FILTER LIST",
                "ORQQPL PROVIDER LIST",
                "ORQQPL SRVC SRCH",
                "ORQQPL USER PROB CATS",
                "ORQQPL4 LEX",
                "ORQQPP LIST",
                "ORQQPS DETAIL",
                "ORQQPS LIST",
                "ORQQPX GET FOLDERS",
                "ORQQPX GET HIST LOCATIONS",
                "ORQQPX IMMUN LIST",
                "ORQQPX REM INSERT AT CURSOR",
                "ORQQPX REMINDER DETAIL",
                "ORQQPX REMINDERS LIST",
                "ORQQPX SAVELVL",
                "ORQQPXRM CHECK REM VERSION",
                "ORQQPXRM EDUCATION SUBTOPICS",
                "ORQQPXRM EDUCATION TOPIC",
                "ORQQPXRM GEC STATUS PROMPT",
                "ORQQPXRM GET WH LETTER TEXT",
                "ORQQPXRM MENTAL HEALTH RESULTS",
                "ORQQPXRM MHV",
                "ORQQPXRM REMINDER CATEGORIES",
                "ORQQPXRM REMINDER DETAIL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORQQPL PROV FILTER LIST" -> provFilterList(req, store);
            case "ORQQPL PROVIDER LIST" -> provSearch(req, store);
            case "ORQQPL SRVC SRCH" -> srvcSearch(req, store);
            case "ORQQPL USER PROB CATS" -> userProbCats(req, store);
            case "ORQQPL4 LEX" -> lex(req, store);
            case "ORQQPP LIST" -> ppList(req, store);
            case "ORQQPS DETAIL" -> psDetail(req, store);
            case "ORQQPS LIST" -> psList(req, store);
            case "ORQQPX GET FOLDERS" -> getFolders(req, store);
            case "ORQQPX GET HIST LOCATIONS" -> histLoc(req, store);
            case "ORQQPX IMMUN LIST" -> immList(req, store);
            case "ORQQPX REM INSERT AT CURSOR" -> insCursor(req, store);
            case "ORQQPX REMINDER DETAIL" -> remDetail(req, store);
            case "ORQQPX REMINDERS LIST" -> remindersList(req, store);
            case "ORQQPX SAVELVL" -> saveLvl(req, store);
            case "ORQQPXRM CHECK REM VERSION" -> remVer(req, store);
            case "ORQQPXRM EDUCATION SUBTOPICS" -> eduSubtopics(req, store);
            case "ORQQPXRM EDUCATION TOPIC" -> eduTopic(req, store);
            case "ORQQPXRM GEC STATUS PROMPT" -> gecPrompt(req, store);
            case "ORQQPXRM GET WH LETTER TEXT" -> whLetter(req, store);
            case "ORQQPXRM MENTAL HEALTH RESULTS" -> mhResults(req, store);
            case "ORQQPXRM MHV" -> mhv(req, store);
            case "ORQQPXRM REMINDER CATEGORIES" -> remCategories(req, store);
            case "ORQQPXRM REMINDER DETAIL" -> remDetailPxrm(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // ORQQPL PROVIDER LIST  (PROVSRCH^ORQQPL1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse provSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String flag = req.arg(1);
        String nArg = req.arg(2);
        String from = req.arg(3);
        String part = req.arg(4);
        int n = 50;
        try {
            if (nArg != null && !nArg.isEmpty()) {
                n = Integer.parseInt(nArg.trim());
            }
        } catch (NumberFormatException e) {
            n = 50;
        }
        if (n <= 0) {
            n = 50;
        }
        String start = (part != null && !part.isEmpty()) ? part : (from != null ? from : "");
        List<String> iens = store.searchByNamePrefix("VA200", start, n);
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= n) {
                break;
            }
            String rec = store.get("VA200", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse provFilterList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String inp = req.arg(0);
        if (inp != null && !inp.isEmpty()) {
            for (String ien : inp.split("\\^")) {
                if (ien.isEmpty()) {
                    continue;
                }
                String name = store.get("VA200", ien, "0");
                if (name != null && !name.isEmpty()) {
                    out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
                }
            }
        }
        out.add("-1^<None recorded>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPL SRVC SRCH  (SRVCSRCH^ORQQPL1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse srvcSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String from = req.arg(0);
        String dir = req.arg(1);
        String allArg = req.arg(2);
        boolean all = "1".equals(allArg);
        int dirSign = (dir != null && dir.startsWith("-")) ? -1 : 1;
        int cnt = 44;
        String cur = (from == null) ? "" : from;
        int produced = 0;
        // Walk ^DIC(49,"B",NAME) style ordering via browseByName
        List<String> names = store.browseByName("DIC49", cur, dirSign, cnt * 4);
        for (String name : names) {
            if (produced >= cnt) {
                break;
            }
            if (name == null || name.isEmpty()) {
                continue;
            }
            // find ien for this name
            String ien = null;
            for (String cand : store.searchByNamePrefix("DIC49", name, 5)) {
                String rec = store.get("DIC49", cand, "0");
                if (rec == null) {
                    continue;
                }
                if (name.equals(VistaGlobalStore.pieceOf(rec, "^", 1))) {
                    ien = cand;
                    break;
                }
            }
            if (ien == null) {
                continue;
            }
            String rec = store.get("DIC49", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (!all && !"C".equals(VistaGlobalStore.pieceOf(rec, "^", 9))) {
                continue;
            }
            produced++;
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPL USER PROB CATS  (CAT^ORQQPL3)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse userProbCats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String duz = req.arg(0);
        String clin = req.arg(1);
        VistaKernelLib k = new VistaKernelLib(store);
        String entity = "USR^LOC.`" + (clin == null ? "" : clin) + "`^DIV^SYS^PKG";
        String slst = k.xparGet(entity, "ORQQPL SELECTION LIST", 1);
        if (slst == null) {
            slst = "";
        }
        slst = slst.trim();
        int listIen = 0;
        try {
            if (!slst.isEmpty()) {
                listIen = Integer.parseInt(VistaGlobalStore.pieceOf(slst, "^", 1).trim());
            }
        } catch (NumberFormatException e) {
            listIen = 0;
        }
        if (listIen <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // ^GMPL(125,"AD",listIen,seq,0) -> item ien
        // then ^GMPL(125,listIen,1,itemIen,0) -> group^...^hdr
        List<String> seqs = store.getSubEntries("GMPL125", String.valueOf(listIen), "AD");
        if (seqs == null) {
            seqs = new ArrayList<>();
        }
        List<String> sorted = new ArrayList<>(seqs);
        Collections.sort(sorted, (a, b) -> {
            try {
                return Integer.compare(Integer.parseInt(a), Integer.parseInt(b));
            } catch (NumberFormatException e) {
                return a.compareTo(b);
            }
        });
        for (String seq : sorted) {
            String itemIen = store.getSub("GMPL125", String.valueOf(listIen), "AD", seq);
            if (itemIen == null || itemIen.isEmpty()) {
                continue;
            }
            String item = store.getSub("GMPL125", String.valueOf(listIen), "1", itemIen);
            if (item == null || item.isEmpty()) {
                continue;
            }
            String group = VistaGlobalStore.pieceOf(item, "^", 1);
            String hdr = group + "^" + VistaGlobalStore.pieceOf(item, "^", 3)
                    + "^" + VistaGlobalStore.pieceOf(item, "^", 4);
            out.add(hdr);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPL4 LEX
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse lex(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            out.add("Code search failed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (x.matches("[A-Za-z]{0,2}[0-9]{0,3}\\.?[0-9]{0,2}") && !x.isEmpty()) {
            out.add("icd^Searching by code on the Problems Tab supports SNOMED CT, but not ICD.");
            out.add("Please try a different search");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int n = 0;
        for (String ien : store.orderIens("LEX")) {
            String rec = store.get("LEX", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String pref = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (pref.toUpperCase().startsWith(x.toUpperCase())) {
                n++;
                out.add(ien + "^" + pref);
            }
        }
        if (n == 0) {
            out.add("Code search failed");
        } else {
            out.add(n + " matches found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPP LIST  (LIST^ORQQPP)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ppList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // ENCOVER^TIUPP3: check for patient postings via ^TIU(8925,"ADCPT",dfn,...)
        // If none found, MSG != 0 -> "No patient postings found."
        boolean anyPosting = false;
        // ^TIU(8925,"ADCPT",dfn,doctype,status) - check existence of any sub
        List<String> doctypes = store.getSubEntries("TIU8925", pt, "ADCPT");
        if (doctypes != null && !doctypes.isEmpty()) {
            anyPosting = true;
        }
        if (!anyPosting) {
            out.add("^No patient postings found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // POSTLIST^WVRPCOR: iterate ^XTMP(WVSUB,"POSTINGS",letter)
        String sub = "WV_CCS;" + pt;
        List<String> letters = store.getSubEntries("XTMP", sub, "POSTINGS");
        if (letters != null) {
            List<String> sorted = new ArrayList<>(letters);
            Collections.sort(sorted);
            for (String letter : sorted) {
                String recid = store.getSub("XTMP", sub, "POSTINGS", letter);
                if (recid == null || recid.isEmpty()) {
                    continue;
                }
                String panel = store.getSub("XTMP", sub, recid, "CS PANEL");
                String panelName = "";
                if (panel != null) {
                    panelName = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(panel, "^", 1), ":", 1);
                }
                out.add("WH^" + panelName + "^" + letter);
            }
        }
        if (out.isEmpty()) {
            out.add("^No patient postings found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPS DETAIL / LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse psDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String med = req.arg(1);
        if (med == null || med.isEmpty()) {
            out.add("No detailed information found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(med, ";", 1);
        String rec = store.get("PSRX", ien, "0");
        if (rec == null || rec.isEmpty()) {
            out.add("No detailed information found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String line = "     " + VistaGlobalStore.pieceOf(rec, "^", 1);
        String route = VistaGlobalStore.pieceOf(rec, "^", 2);
        if (!route.isEmpty()) {
            line = line + "  " + route;
        }
        String sched = VistaGlobalStore.pieceOf(rec, "^", 3);
        if (!sched.isEmpty()) {
            line = line + "  " + sched;
        }
        out.add(line);
        String sig = VistaGlobalStore.pieceOf(rec, "^", 4);
        if (!sig.isEmpty()) {
            out.add(sig);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse psList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        boolean found = false;
        for (String ien : store.orderIens("PSRX")) {
            String rec = store.get("PSRX", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (!pt.equals(VistaGlobalStore.pieceOf(rec, "^", 1))) {
                continue;
            }
            found = true;
            String name = VistaGlobalStore.pieceOf(rec, "^", 2);
            String stop = VistaGlobalStore.pieceOf(rec, "^", 3);
            String route = VistaGlobalStore.pieceOf(rec, "^", 4);
            String sched = VistaGlobalStore.pieceOf(rec, "^", 5);
            String refills = VistaGlobalStore.pieceOf(rec, "^", 6);
            out.add(ien + "^" + name + "^" + stop + "^" + route + "^" + sched + "^" + refills);
        }
        if (!found) {
            out.add("^No medications found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPX GET FOLDERS  (GETFLDRS^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getFolders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = k.diqGet1(200, duz, 29, "I");
        }
        if (srv == null) {
            srv = "";
        }
        srv = srv.trim();
        String entity = "USR^SRV.`" + srv + "`^DIV^SYS^PKG";
        List<String> lst = k.xparGetList(entity, "ORQQPX REMINDER FOLDERS");
        String val = "DAO";
        if (lst != null && !lst.isEmpty()) {
            String first = lst.get(0);
            if (first != null && !first.isEmpty()) {
                String p2 = VistaGlobalStore.pieceOf(first, "^", 2);
                if (!p2.isEmpty()) {
                    val = p2;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORQQPX GET HIST LOCATIONS  (HISTLOC^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse histLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        VistaKernelLib k = new VistaKernelLib(store);
        // HISTLOC^ORQQPX: iterate ^AUTTLOC(IDX), PTR=+^AUTTLOC(IDX,0),
        // NAME=$$GET1^DIQ(4,PTR,.01,"I"), emit PTR_U_NAME
        String idx = "";
        while (!(idx = store.treeOrder("AUTTLOC", 1, idx)).isEmpty()) {
            String rec = store.treeGet("AUTTLOC", idx, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String ptrStr = VistaGlobalStore.pieceOf(rec, "^", 1);
            int ptr = 0;
            try {
                ptr = Integer.parseInt(ptrStr.trim());
            } catch (NumberFormatException e) {
                ptr = 0;
            }
            if (ptr <= 0) {
                continue;
            }
            String name = k.diqGet1(4, String.valueOf(ptr), 1, "I");
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(ptr + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPX IMMUN LIST
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse immList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            out.add("^No immunizations found.^2900101^^9999999");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String ien : store.orderIens("GMR1208")) {
            String rec = store.get("GMR1208", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (!pt.equals(VistaGlobalStore.pieceOf(rec, "^", 1))) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 2);
            String dt = VistaGlobalStore.pieceOf(rec, "^", 3);
            String reaction = VistaGlobalStore.pieceOf(rec, "^", 6);
            String flag = VistaGlobalStore.pieceOf(rec, "^", 7);
            String line = ien + "^" + name + "^" + dt;
            if ("1".equals(flag)) {
                line = line + "^" + reaction + "^" + dt;
            } else {
                line = line + "^^" + dt;
            }
            out.add(line);
        }
        if (out.isEmpty()) {
            out.add("^No immunizations found.^2900101^^9999999");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPX REM INSERT AT CURSOR
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse insCursor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String val = null;
        if (duz != null && !duz.isEmpty()) {
            val = k.xparGet("USR^LOC^SRV^DIV^SYS^PKG", "ORQQPX REMINDER TEXT AT CURSOR", 1);
        }
        if (val == null || val.isEmpty()) {
            val = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORQQPX REMINDER DETAIL  (REMDET^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse remDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        String ien = req.arg(1);
        if (pt == null || pt.isEmpty() || ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // MAIN^PXRM(ORPT,ORIEN,5) -> ^TMP("PXRHM",$J,ORIEN,ORTXT,"TXT",J)
        // We approximate by reading ^PXRMD(801.41,ien,...) detail text if present.
        // Fall back to reminder definition text.
        String remRec = store.get("PXD8119", ien, "0");
        if (remRec == null || remRec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // Try to find detail text under ^PXRMD(801.41,ien,"TXT",...)
        List<String> txtSeqs = store.getSubEntries("PXRMD80141", ien, "TXT");
        if (txtSeqs != null && !txtSeqs.isEmpty()) {
            List<String> sorted = new ArrayList<>(txtSeqs);
            Collections.sort(sorted, (a, b) -> {
                try {
                    return Integer.compare(Integer.parseInt(a), Integer.parseInt(b));
                } catch (NumberFormatException e) {
                    return a.compareTo(b);
                }
            });
            for (String s : sorted) {
                String line = store.getSub("PXRMD80141", ien, "TXT", s);
                if (line != null) {
                    out.add(line);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPX REMINDERS LIST  (REMIND^ORQQPX)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse remindersList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        VistaKernelLib k = new VistaKernelLib(store);
        // REMLIST^ORQQPX: get list of cover sheet reminders from XPAR
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = k.diqGet1(200, duz, 29, "I");
        }
        if (srv == null) {
            srv = "";
        }
        srv = srv.trim();
        String entity = "USR^LOC^SRV.`" + srv + "`^DIV^SYS^PKG";
        List<String> remList = k.xparGetList(entity, "ORQQPX SEARCH ITEMS");
        if (remList == null || remList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // AVAL^PXRMRPCA: for each reminder, evaluate. We approximate by reading
        // ^PXD(811.9,ien,0) for print name and priority, and check inactive flag.
        for (String entry : remList) {
            String ien = VistaGlobalStore.pieceOf(entry, "^", 2);
            if (ien == null || ien.isEmpty()) {
                ien = VistaGlobalStore.pieceOf(entry, "^", 1);
            }
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("PXD8119", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            // Inactive check: piece 8 of 0 node (INACTIVE flag)
            String inactive = VistaGlobalStore.pieceOf(rec, "^", 8);
            if ("1".equals(inactive)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            String printName = VistaGlobalStore.pieceOf(rec, "^", 2);
            if (printName.isEmpty()) {
                printName = name;
            }
            String pri = VistaGlobalStore.pieceOf(rec, "^", 10);
            if (pri.isEmpty()) {
                pri = "2";
            }
            // Status: default CNBD (4) when no evaluation data available
            String status = "CNBD";
            String dueDt = "";
            String lastDt = "";
            // Format: ien^printname^duedt^lastdt^pri^status^dlg^^^dlgwipe
            out.add(ien + "^" + printName + "^" + dueDt + "^" + lastDt + "^" + pri
                    + "^4^1^^^^1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPX SAVELVL
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse saveLvl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ------------------------------------------------------------------
    // ORQQPXRM CHECK REM VERSION
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse remVer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String ver = k.xparGet("SYS", "PXRM VERSION", 1);
        if (ver == null || ver.isEmpty()) {
            ver = "2.0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ver);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM EDUCATION SUBTOPICS  (EDS^PXRMRPCB)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse eduSubtopics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String edu = req.arg(0);
        if (edu == null || edu.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // EDS^PXRMRPCB: iterate ^AUTTEDT(EDIEN,0) where piece 3 (parent) = edu
        // Build TEMP(EDSEQ,EDIEN) = EDIEN^EDNAME^EDPNAM^EDSEQ
        Map<String, Map<String, String>> temp = new TreeMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("AUTTEDT", 1, ien)).isEmpty()) {
            String rec = store.treeGet("AUTTEDT", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String parent = VistaGlobalStore.pieceOf(rec, "^", 3);
            if (!edu.equals(parent)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            String pnam = VistaGlobalStore.pieceOf(rec, "^", 4);
            String seq = VistaGlobalStore.pieceOf(rec, "^", 5);
            if (seq.isEmpty()) {
                seq = " ";
            }
            String line = ien + "^" + name + "^" + pnam + "^" + seq;
            temp.computeIfAbsent(seq, x -> new TreeMap<>()).put(ien, line);
        }
        for (Map.Entry<String, Map<String, String>> e : temp.entrySet()) {
            for (Map.Entry<String, String> inner : e.getValue().entrySet()) {
                out.add(inner.getValue());
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM EDUCATION TOPIC  (EDU^PXRMRPCB)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse eduTopic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String edu = req.arg(0);
        if (edu == null || edu.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = store.treeGet("AUTTEDT", edu, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = VistaGlobalStore.pieceOf(rec, "^", 1);
        String pnam = VistaGlobalStore.pieceOf(rec, "^", 4);
        // Construct output array per EDU^PXRMRPCB
        // LITS="NAME : ;PRINT NAME : ;EDUCATIONAL OUTCOME : ;EDUCATIONAL STANDARDS : "
        out.add(" ");
        out.add("NAME : " + name);
        out.add(" ");
        out.add("PRINT NAME : " + pnam);
        out.add(" ");
        out.add("EDUCATIONAL OUTCOME : ");
        out.add(" ");
        out.add(" ");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM GEC STATUS PROMPT
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse gecPrompt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rec = store.get("RMPR660", dfn, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), " No GEC Referral on record.^Current GEC Referral Status");
        }
        String val = VistaGlobalStore.pieceOf(rec, "^", 1);
        if (val.isEmpty()) {
            val = " No GEC Referral on record.^Current GEC Referral Status";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM GET WH LETTER TEXT  (LETTER^WVRPCNO1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse whLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String wvien = req.arg(0);
        if (wvien == null || wvien.isEmpty() || "0".equals(wvien)) {
            out.add("-1^Purpose IEN not greater than 0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // LETTER^WVRPCNO1: ^WV(790.404,WVIEN,0) must exist
        if (store.treeData("WV", "790.404", wvien, "0") == 0) {
            out.add("-1^No such purpose of notification");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // ^WV(790.404,WVIEN,1,WVLOOP,0) - word processing text
        String loop = "";
        boolean any = false;
        while (!(loop = store.treeOrder("WV", 1, "790.404", wvien, "1", loop)).isEmpty()) {
            String line = store.treeGet("WV", "790.404", wvien, "1", loop, "0");
            if (line == null) {
                line = "";
            }
            out.add(line);
            any = true;
        }
        if (!any) {
            out.add("-1^No letter defined for this purpose");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM MENTAL HEALTH RESULTS
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse mhResults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String result = req.arg(0);
        String res = req.arg(1);
        if (result == null || result.isEmpty()) {
            out.add("-1^no results for this test");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = store.get("YTT60171", result, "0");
        if (rec == null || rec.isEmpty()) {
            out.add("-1^no results for this test");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String txt = VistaGlobalStore.pieceOf(rec, "^", 2);
        if (!txt.isEmpty()) {
            out.add(txt);
        }
        if (res != null && !res.isEmpty()) {
            out.add(res);
        }
        if (out.isEmpty()) {
            out.add("-1^no results for this test");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM MHV
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse mhv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String dfn = req.arg(0);
        String name = req.arg(1);
        String ans = req.arg(2);
        if (dfn == null || dfn.isEmpty() || name == null || name.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (ans == null || ans.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = store.get("YTT60171", dfn, "0");
        if (rec == null || rec.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String status = VistaGlobalStore.pieceOf(rec, "^", 2);
        if ("OK".equals(status)) {
            out.add("1");
        } else {
            out.add("0");
            out.add(status);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER CATEGORIES  (CATEGORY^PXRMRPCA)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse remCategories(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        String loc = req.arg(1);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = k.diqGet1(200, duz, 29, "I");
        }
        if (srv == null) {
            srv = "";
        }
        srv = srv.trim();
        String pass;
        if (loc != null && !loc.isEmpty()) {
            pass = "USR^LOC.`" + loc + "`^SRV.`" + srv + "`^DIV^SYS^PKG";
        } else {
            pass = "USR^SRV.`" + srv + "`^DIV^SYS^PKG";
        }
        List<String> cats = k.xparGetList(pass, "PXRM CPRS LOOKUP CATEGORIES");
        if (cats == null || cats.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int uniq = 0;
        for (String catEntry : cats) {
            String catIen = VistaGlobalStore.pieceOf(catEntry, "^", 2);
            if (catIen == null || catIen.isEmpty()) {
                continue;
            }
            uniq++;
            buildCategoryTree(store, catIen, 0, uniq, out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private void buildCategoryTree(VistaGlobalStore store, String catIen, int parent, int uniq, List<String> out) {
        // Category node: ^PXRMD(801.41,catIen,0) -> name^...^type
        String rec = store.get("PXRMD80141", catIen, "0");
        if (rec == null || rec.isEmpty()) {
            return;
        }
        String name = VistaGlobalStore.pieceOf(rec, "^", 1);
        // type: C=category, R=reminder
        String type = VistaGlobalStore.pieceOf(rec, "^", 4);
        if (type.isEmpty()) {
            type = "C";
        }
        // Format: uniq^type^name^parent^child^...
        out.add(uniq + "^" + type + "^" + name + "^" + parent + "^");
        // Recurse into children: ^PXRMD(801.41,catIen,10,childIen,0)
        List<String> children = store.getSubEntries("PXRMD80141", catIen, "10");
        if (children != null && !children.isEmpty()) {
            List<String> sorted = new ArrayList<>(children);
            Collections.sort(sorted, (a, b) -> {
                try {
                    return Integer.compare(Integer.parseInt(a), Integer.parseInt(b));
                } catch (NumberFormatException e) {
                    return a.compareTo(b);
                }
            });
            for (String child : sorted) {
                String childRec = store.getSub("PXRMD80141", catIen, "10", child);
                if (childRec == null || childRec.isEmpty()) {
                    continue;
                }
                String childIen = VistaGlobalStore.pieceOf(childRec, "^", 1);
                if (childIen.isEmpty()) {
                    childIen = child;
                }
                uniq++;
                buildCategoryTree(store, childIen, uniq - 1, uniq, out);
            }
        }
    }

    // ------------------------------------------------------------------
    // ORQQPXRM REMINDER DETAIL
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse remDetailPxrm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String pt = req.arg(0);
        String ien = req.arg(1);
        if (pt == null || pt.isEmpty() || ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = store.get("PXD8119", ien, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String txt = VistaGlobalStore.pieceOf(rec, "^", 2);
        if (!txt.isEmpty()) {
            out.add(txt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}
