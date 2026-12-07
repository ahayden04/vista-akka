package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S24RpcService implements VistaRpcService {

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
                "ORB FOLLOW-UP STRING",
                "ORB3U2 GETRCPNT",
                "ORBCMA1 DOSEALT",
                "ORBCMA1 FORMALT",
                "ORBCMA32 IVAMT",
                "ORBCMA32 VALRATE",
                "ORBSMART INSMALRT",
                "ORBSMART OUSMALRT",
                "ORCDLR2 CHECK ONE LC TO WC",
                "ORCHECK DELMONO",
                "ORCHECK GETMONOL",
                "ORDDPAPI CLOZMSG",
                "ORDEA ORDHINFO",
                "ORECS01 ECPRINT",
                "ORECS01 ECRPT",
                "OREVNTX LIST",
                "OREVNTX1 CHGEVT",
                "OREVNTX1 CMEVTS",
                "OREVNTX1 COMP",
                "OREVNTX1 CPACT",
                "OREVNTX1 CURSPE",
                "OREVNTX1 DEFLTS",
                "OREVNTX1 DELDFLT",
                "OREVNTX1 DELPTEVT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORB FOLLOW-UP STRING" -> orbFollowUpString(req, store);
            case "ORB3U2 GETRCPNT" -> orb3u2Getrcpnt(req, store);
            case "ORBCMA1 DOSEALT" -> orbCma1Dosealt(req, store);
            case "ORBCMA1 FORMALT" -> orbCma1Formalt(req, store);
            case "ORBCMA32 IVAMT" -> orbCma32Ivamt(req, store);
            case "ORBCMA32 VALRATE" -> orbCma32Valrate(req, store);
            case "ORBSMART INSMALRT" -> orbSmartInsMalrt(req, store);
            case "ORBSMART OUSMALRT" -> orbSmartOusMalrt(req, store);
            case "ORCDLR2 CHECK ONE LC TO WC" -> orcdlr2CheckOneLcToWc(req, store);
            case "ORCHECK DELMONO" -> orcheckDelmono(req, store);
            case "ORCHECK GETMONOL" -> orcheckGetmonol(req, store);
            case "ORDDPAPI CLOZMSG" -> orddpapiClozmsg(req, store);
            case "ORDEA ORDHINFO" -> ordeaOrdHinfo(req, store);
            case "ORECS01 ECPRINT" -> orecs01Ecprint(req, store);
            case "ORECS01 ECRPT" -> orecs01Ecrpt(req, store);
            case "OREVNTX LIST" -> orevntxList(req, store);
            case "OREVNTX1 CHGEVT" -> orevntx1Chgevt(req, store);
            case "OREVNTX1 CMEVTS" -> orevntx1Cmevts(req, store);
            case "OREVNTX1 COMP" -> orevntx1Comp(req, store);
            case "OREVNTX1 CPACT" -> orevntx1Cpact(req, store);
            case "OREVNTX1 CURSPE" -> orevntx1Curspe(req, store);
            case "OREVNTX1 DEFLTS" -> orevntx1Deflts(req, store);
            case "OREVNTX1 DELDFLT" -> orevntx1Deldflt(req, store);
            case "OREVNTX1 DELPTEVT" -> orevntx1Delptevt(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: ORB FOLLOW-UP STRING - GUI^ORB3FUP1 sets ORENVIR and calls PROCESS; no ORY output
    private VistaRpc.RpcResponse orbFollowUpString(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 2: ORB3U2 GETRCPNT - list alert recipients from XQALBUTL USERLIST
    // GETRCPNT^ORB3U2 calls USERLIST^XQALBUTL(ALERTID) which populates XQALUSRS
    // from ^XTV(8992,ALERTID,"XQA",n,0) where piece 2 is the recipient
    // (DUZ;VA(200,ien) form). We extract the display name from the
    // recipient's FileMan #200 entry, sort alphabetically, and emit
    // "Alert Recipients:" header followed by "  <name>" lines.
    private VistaRpc.RpcResponse orb3u2Getrcpnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String alertId = req.arg(0);
        List<String> out = new ArrayList<>();
        long aid = parseLong(alertId);
        if (aid <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String aidStr = String.valueOf(aid);
        // Walk ^XTV(8992,ALERTID,"XQA",n,0) - the recipient subfile
        TreeMap<String, String> sort = new TreeMap<>();
        String n = "";
        while (!(n = store.treeOrder("XTV", 1, "8992", aidStr, "XQA", n)).isEmpty()) {
            String node0 = store.treeGet("XTV", "8992", aidStr, "XQA", n, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String recip = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (recip == null || recip.isEmpty()) {
                continue;
            }
            // recip is "DUZ;VA(200,ien)" - extract the #200 IEN
            String uname = resolveRecipientName(store, recip);
            if (uname != null && !uname.isEmpty()) {
                sort.put(uname, "");
            }
        }
        if (!sort.isEmpty()) {
            out.add("Alert Recipients:");
            for (String u : sort.keySet()) {
                out.add("  " + u);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // Resolve a recipient string "DUZ;VA(200,ien)" to a display name from ^VA(200,ien,0).
    private static String resolveRecipientName(VistaGlobalStore store, String recip) {
        if (recip == null || recip.isEmpty()) {
            return "";
        }
        // Split on ';' - second piece is the file reference "VA(200,ien)"
        String fileRef = VistaGlobalStore.pieceOf(recip, ";", 2);
        if (fileRef == null || fileRef.isEmpty()) {
            return "";
        }
        // Extract the IEN from "VA(200,ien)"
        int open = fileRef.indexOf('(');
        int comma = fileRef.indexOf(',');
        int close = fileRef.indexOf(')');
        if (open < 0 || comma < 0 || close < 0 || close <= comma) {
            return "";
        }
        String fileNum = fileRef.substring(open + 1, comma).trim();
        String ien = fileRef.substring(comma + 1, close).trim();
        if (ien.isEmpty()) {
            return "";
        }
        if ("200".equals(fileNum)) {
            String name0 = store.treeGet("VA", "200", ien, "0");
            if (name0 != null && !name0.isEmpty()) {
                String nm = VistaGlobalStore.pieceOf(name0, "^", 1);
                if (nm != null && !nm.isEmpty()) {
                    return nm;
                }
            }
        }
        return "";
    }

    // RPC 3: ORBCMA1 DOSEALT - formulary alternatives for dose
    private VistaRpc.RpcResponse orbCma1Dosealt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ddrug = req.arg(0);
        String curOi = req.arg(1);
        List<String> out = new ArrayList<>();
        if (ddrug == null || ddrug.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        long cur = parseLong(curOi);
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String id = store.piece("ORD10143", ien, "0", 4);
            if (id != null && id.equals(ddrug)) {
                long oi = parseLong(ien);
                if (oi > 0 && oi != cur) {
                    String name = store.piece("ORD10143", ien, "0", 1);
                    out.add(oi + "^" + (name == null ? "" : name));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 4: ORBCMA1 FORMALT - formulary alternatives list
    private VistaRpc.RpcResponse orbCma1Formalt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ienArg = req.arg(0);
        List<String> out = new ArrayList<>();
        long ien = parseLong(ienArg);
        if (ien <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String psid = store.piece("ORD10143", String.valueOf(ien), "0", 2);
        if (psid == null || psid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("ORD10143");
        for (String oi : iens) {
            String id = store.piece("ORD10143", oi, "0", 4);
            if (id != null && id.equals(psid)) {
                String name = store.piece("ORD10143", oi, "0", 1);
                out.add(oi + "^" + (name == null ? "" : name));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 5: ORBCMA32 IVAMT - return UNITS^AMOUNT^AMOUNT... for IV soln
    private VistaRpc.RpcResponse orbCma32Ivamt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oi = req.arg(0);
        String orwtyp = req.arg(1);
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ivflag = VistaGlobalStore.pieceOf(oi, "^", 2);
        long oiNum = parseLong(oi);
        String psOi = store.piece("ORD10143", String.valueOf(oiNum), "0", 2);
        if (psOi == null) {
            psOi = "";
        }
        psOi = psOi + (orwtyp == null ? "" : orwtyp);
        if ("A".equals(orwtyp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "ML^LITER^MCG^MG^GM^UNITS^IU^MEQ^MM^MU^THOUU^MG-PE^NANOGRAM^MMOL");
        }
        if ("B".equals(orwtyp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ML");
        }
        if ("NF".equals(ivflag) || ivflag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 6: ORBCMA32 VALRATE - validate IV rate text
    private VistaRpc.RpcResponse orbCma32Valrate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null) {
            x = "";
        }
        String trimmed = x.trim();
        String upper = trimmed.toUpperCase();
        if (upper.endsWith("ML/HR") && trimmed.length() > 5) {
            trimmed = trimmed.substring(0, trimmed.length() - 5).trim();
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), trimmed);
    }

    // RPC 7: ORBSMART INSMALRT - sets ^TMP only; no ORY output
    private VistaRpc.RpcResponse orbSmartInsMalrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 8: ORBSMART OUSMALRT - clear current smart alert
    private VistaRpc.RpcResponse orbSmartOusMalrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 9: ORCDLR2 CHECK ONE LC TO WC - validate child times LC/IC
    private VistaRpc.RpcResponse orcdlr2CheckOneLcToWc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        String date = req.arg(1);
        String type = req.arg(2);
        String sch = req.arg(3);
        String dur = req.arg(4);
        List<String> out = new ArrayList<>();
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String or0 = store.get("OR100", orifn, "0");
        if (or0 == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delayed = VistaGlobalStore.pieceOf(or0, "^", 17);
        if (delayed != null && !delayed.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (date == null || date.isEmpty() || type == null || type.isEmpty()
                || sch == null || sch.isEmpty() || dur == null || dur.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if ("SPWC".contains(type)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String start = VistaGlobalStore.formatFmDate(date);
        if (start == null || start.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(start + "^1^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 10: ORCHECK DELMONO - deletes ^TMP only; no ORY output
    private VistaRpc.RpcResponse orcheckDelmono(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 11: ORCHECK GETMONOL - list monographs from ^TMP($J,"ORMONOGRAPH")
    private VistaRpc.RpcResponse orcheckGetmonol(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 12: ORDDPAPI CLOZMSG - return clozapine input message word processing
    private VistaRpc.RpcResponse orddpapiClozmsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String msg = store.get("XTV898951", "OR CLOZ INPT MSG", "0");
        if (msg != null && !msg.isEmpty()) {
            out.add(msg);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 13: ORDEA ORDHINFO - DEA related order info
    private VistaRpc.RpcResponse ordeaOrdHinfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (orifn == null || orifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String or0 = store.get("OR100", orifn, "0");
        if (or0 == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(or0);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 14: ORECS01 ECPRINT - print ECS report
    private VistaRpc.RpcResponse orecs01Ecprint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        if (ecary == null || ecary.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ecary);
    }

    // RPC 15: ORECS01 ECRPT - EC report
    private VistaRpc.RpcResponse orecs01Ecrpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ecary = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ecary == null || ecary.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(ecary);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 16: OREVNTX LIST - list processed events for patient
    // MUMPS walks ^ORE(100.2,"AC",DFN,IDT,DA) index. If that index is empty
    // (no processed events for the patient), ORY is never set and the RPC
    // returns null. We must mirror that: only emit output when the "AC"
    // cross-reference actually yields entries.
    private VistaRpc.RpcResponse orevntxList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        long dfnNum = parseLong(dfn);
        if (dfnNum <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // Walk the "AC" cross-reference: ^ORE(100.2,"AC",DFN,IDT,DA)
        // IDT is the event date/time (subscript), DA is the patient event IEN.
        // If there are no entries under this patient, MUMPS leaves ORY unset
        // and the RPC returns null.
        TreeMap<Long, List<String>> byIdt = new TreeMap<>();
        List<String> idtIens = store.orderIens("ORD1002AC" + dfnNum);
        if (idtIens == null || idtIens.isEmpty()) {
            // No processed events for this patient -> null output
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        for (String idtStr : idtIens) {
            long idt = parseLong(idtStr);
            if (idt < 1) {
                continue;
            }
            List<String> daIens = store.orderIens("ORD1002AC" + dfnNum + "," + idtStr);
            if (daIens == null) {
                continue;
            }
            List<String> bucket = byIdt.computeIfAbsent(idt, k -> new ArrayList<>());
            for (String da : daIens) {
                if (parseLong(da) >= 1) {
                    bucket.add(da);
                }
            }
        }
        if (byIdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // Iterate in reverse chronological order (descending IDT)
        for (Long idt : byIdt.descendingKeySet()) {
            List<String> daList = byIdt.get(idt);
            for (String da : daList) {
                String x0 = store.get("ORD1002", da, "0");
                String x1 = store.get("ORD1002", da, "1");
                if (x0 == null) {
                    continue;
                }
                String parent = VistaGlobalStore.pieceOf(x1 == null ? "" : x1, "^", 5);
                if (parent != null && !parent.isEmpty()) {
                    continue;
                }
                String evt = VistaGlobalStore.pieceOf(x0, "^", 2);
                String dc = VistaGlobalStore.pieceOf(x1 == null ? "" : x1, "^", 3);
                long evtNum = parseLong(evt);
                long dcNum = parseLong(dc);
                // Skip if no orders attached and no completed flag
                String completed = VistaGlobalStore.pieceOf(x0, "^", 4);
                boolean hasOrders = false;
                List<String> ord2 = store.orderIens("ORD1002," + da + ",2");
                if (ord2 != null && !ord2.isEmpty()) {
                    hasOrders = true;
                }
                List<String> ord3 = store.orderIens("ORD1002," + da + ",3");
                if (ord3 != null && !ord3.isEmpty()) {
                    hasOrders = true;
                }
                if ((completed == null || completed.isEmpty()) && !hasOrders) {
                    continue;
                }
                // Check event status in subfile 10 "B" - skip if LP or CA
                List<String> sub10 = store.orderIens("ORD1002," + da + ",10,B");
                if (sub10 != null && !sub10.isEmpty()) {
                    String lastIen = sub10.get(sub10.size() - 1);
                    String sub0 = store.get("ORD1002," + da + ",10", lastIen, "0");
                    String status = VistaGlobalStore.pieceOf(sub0 == null ? "" : sub0, "^", 2);
                    if ("LP".equals(status) || "CA".equals(status)) {
                        continue;
                    }
                }
                String display;
                if (evtNum > 0) {
                    String evt0 = store.get("ORD1005", String.valueOf(evtNum), "0");
                    display = VistaGlobalStore.pieceOf(evt0 == null ? "" : evt0, "^", 8);
                } else if (dcNum > 0) {
                    String dc0 = store.get("ORD1006", String.valueOf(dcNum), "0");
                    display = VistaGlobalStore.pieceOf(dc0 == null ? "" : dc0, "^", 5);
                } else {
                    display = "UNSPECIFIED EVENT";
                }
                if (display == null || display.isEmpty()) {
                    display = "UNSPECIFIED EVENT";
                }
                String dt = VistaGlobalStore.pieceOf(x1 == null ? "" : x1, "^", 1);
                cnt++;
                out.add(da + "^" + display.toLowerCase() + "^" + (dt == null ? "" : dt));
            }
        }
        if (cnt == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 17: OREVNTX1 CHGEVT - change order's event; no ORY output
    private VistaRpc.RpcResponse orevntx1Chgevt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 18: OREVNTX1 CMEVTS - return common event list
    // CMEVTS^OREVNTX1 calls GETLST^OREV3(.ORY) which populates ORY from the
    // common event list (^ORD(100.5) entries flagged as common). Then for
    // each entry it resolves the display name from piece 2 of ^ORD(100.5,ien,0),
    // falling back to the parent event's name via piece 12. Output format is
    // "<ien>^<name>". If no common events exist, ORY remains "" (single empty).
    private VistaRpc.RpcResponse orevntx1Cmevts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cloc = req.arg(0);
        long clocNum = parseLong(cloc);
        List<String> out = new ArrayList<>();
        // GETLST^OREV3 walks ^ORD(100.5,"C",...) - the "C" cross-reference
        // of common events. Fall back to scanning all events if the index
        // is not present in the projection.
        List<String> commonIens = new ArrayList<>();
        String c = "";
        while (!(c = store.treeOrder("ORD", 1, "100.5", "C", c)).isEmpty()) {
            // ^ORD(100.5,"C",<name>,<ien>) - the IEN is the last subscript
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "100.5", "C", c, ien)).isEmpty()) {
                if (parseLong(ien) > 0) {
                    commonIens.add(ien);
                }
            }
        }
        if (commonIens.isEmpty()) {
            // No "C" index in projection - scan all events and include those
            // flagged as common (piece 10 of node 0 = "1").
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "100.5", ien)).isEmpty()) {
                if (parseLong(ien) <= 0) {
                    continue;
                }
                String x0 = store.treeGet("ORD", "100.5", ien, "0");
                if (x0 == null || x0.isEmpty()) {
                    continue;
                }
                String commonFlag = VistaGlobalStore.pieceOf(x0, "^", 10);
                if ("1".equals(commonFlag)) {
                    commonIens.add(ien);
                }
            }
        }
        if (commonIens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // Sort by IEN ascending to mirror $O walk order
        TreeMap<Long, String> sorted = new TreeMap<>();
        for (String ien : commonIens) {
            long i = parseLong(ien);
            if (i > 0) {
                sorted.put(i, ien);
            }
        }
        for (Long ienNum : sorted.keySet()) {
            String ien = sorted.get(ienNum);
            String x0 = store.treeGet("ORD", "100.5", ien, "0");
            if (x0 == null || x0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x0, "^", 2);
            if (name == null || name.isEmpty()) {
                String parent = VistaGlobalStore.pieceOf(x0, "^", 12);
                long p = parseLong(parent);
                if (p > 0) {
                    String p0 = store.treeGet("ORD", "100.5", String.valueOf(p), "0");
                    name = VistaGlobalStore.pieceOf(p0 == null ? "" : p0, "^", 2);
                }
            }
            out.add(ien + "^" + (name == null ? "" : name));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 19: OREVNTX1 COMP - return 1 or 0 if PTEVT completed; no ORY output when PTEVT<=0
    private VistaRpc.RpcResponse orevntx1Comp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptevt = req.arg(0);
        long p = parseLong(ptevt);
        if (p <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("ORD10098", String.valueOf(p), "0");
        if (x0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String completed = VistaGlobalStore.pieceOf(x0, "^", 4);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (completed != null && !completed.isEmpty()) ? "1" : "0");
    }

    // RPC 20: OREVNTX1 CPACT - return active orders flag for event; no ORY output when EVT<=0
    private VistaRpc.RpcResponse orevntx1Cpact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evt = req.arg(0);
        long e = parseLong(evt);
        if (e <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("ORD1005", String.valueOf(e), "0");
        if (x0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String flag = VistaGlobalStore.pieceOf(x0, "^", 11);
        return VistaRpc.RpcResponse.single(req.rpcName(), flag == null ? "0" : flag);
    }

    // RPC 21: OREVNTX1 CURSPE - return current treating specialty
    private VistaRpc.RpcResponse orevntx1Curspe(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptifn = req.arg(0);
        long p = parseLong(ptifn);
        if (p <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String spec = store.get("DPT", String.valueOf(p), "0");
        if (spec == null || spec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = VistaGlobalStore.pieceOf(spec, "^", 3);
        String ien = VistaGlobalStore.pieceOf(spec, "^", 2);
        String obs = VistaGlobalStore.pieceOf(spec, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                (name == null ? "" : name) + "^" + (ien == null ? "" : ien) + "^" + (obs == null ? "" : obs));
    }

    // RPC 22: OREVNTX1 DEFLTS - return default specialty for event
    private VistaRpc.RpcResponse orevntx1Deflts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evtid = req.arg(0);
        long e = parseLong(evtid);
        if (e <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("ORD1005", String.valueOf(e), "0");
        if (x0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String prtevt = VistaGlobalStore.pieceOf(x0, "^", 12);
        long p = parseLong(prtevt);
        if (p > 0) {
            e = p;
        }
        String def = store.get("ORD1005", String.valueOf(e), "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), def == null ? "" : def);
    }

    // RPC 23: OREVNTX1 DELDFLT - delete default release event; no ORY output when PVIFN<=0
    private VistaRpc.RpcResponse orevntx1Deldflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pvifn = req.arg(0);
        long p = parseLong(pvifn);
        if (p <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // RPC 24: OREVNTX1 DELPTEVT - delete patient event in #100.2; no ORY output when PTEVT<=0
    private VistaRpc.RpcResponse orevntx1Delptevt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptevt = req.arg(0);
        long p = parseLong(ptevt);
        if (p <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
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
