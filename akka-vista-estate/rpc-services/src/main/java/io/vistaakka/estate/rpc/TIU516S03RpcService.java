package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "TIU";
    }

    @Override
    public int packageIen() {
        return 516;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "TIU TEMPLATE GETPROOT",
                "TIU TEMPLATE GETROOTS",
                "TIU TEMPLATE LISTOWNR",
                "TIU USER CLASS LONG LIST",
                "TIU USER INACTIVE?",
                "TIU DETAILED DISPLAY",
                "TIU DOCUMENTS BY CONTEXT",
                "TIU FIELD DOLMTEXT",
                "TIU FIELD IMPORT",
                "TIU FIELD LIST IMPORT",
                "TIU FIELD LOAD",
                "TIU GET DOCUMENT PARAMETERS",
                "TIU GET PERSONAL PREFERENCES",
                "TIU GET RECORD TEXT",
                "TIU LOAD BOILERPLATE TEXT",
                "TIU MED GET LIST DATA",
                "TIU MED LAST5",
                "TIU NOTES",
                "TIU NOTES 16 BIT",
                "TIU NOTES BY VISIT",
                "TIU SUMMARIES",
                "TIU SUMMARIES BY VISIT",
                "TIU TEMPLATE CHECK BOILERPLATE",
                "TIU TEMPLATE GET DEFAULTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "TIU TEMPLATE GETPROOT" -> getProot(req, store);
            case "TIU TEMPLATE GETROOTS" -> getRoots(req, store);
            case "TIU TEMPLATE LISTOWNR" -> listOwnr(req, store);
            case "TIU USER CLASS LONG LIST" -> clsList(req, store);
            case "TIU USER INACTIVE?" -> usrInact(req, store);
            case "TIU DETAILED DISPLAY" -> detailedDisplay(req, store);
            case "TIU DOCUMENTS BY CONTEXT" -> documentsByContext(req, store);
            case "TIU FIELD DOLMTEXT" -> dolmText(req, store);
            case "TIU FIELD IMPORT" -> fieldImport(req, store);
            case "TIU FIELD LIST IMPORT" -> fieldListImport(req, store);
            case "TIU FIELD LOAD" -> fieldLoad(req, store);
            case "TIU GET DOCUMENT PARAMETERS" -> docParm(req, store);
            case "TIU GET PERSONAL PREFERENCES" -> getPref(req, store);
            case "TIU GET RECORD TEXT" -> getRecordText(req, store);
            case "TIU LOAD BOILERPLATE TEXT" -> loadBoilerplate(req, store);
            case "TIU MED GET LIST DATA" -> medGetListData(req, store);
            case "TIU MED LAST5" -> medLast5(req, store);
            case "TIU NOTES" -> notes(req, store);
            case "TIU NOTES 16 BIT" -> notes16(req, store);
            case "TIU NOTES BY VISIT" -> notesByVisit(req, store);
            case "TIU SUMMARIES" -> summaries(req, store);
            case "TIU SUMMARIES BY VISIT" -> summariesByVisit(req, store);
            case "TIU TEMPLATE CHECK BOILERPLATE" -> bpCheck(req, store);
            case "TIU TEMPLATE GET DEFAULTS" -> getDflt(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- NODEDATA^TIUSRVT ----
    // DATA=TIUDA_$$NP(3)_$$NP(4)_$$NP(1)_$$NP(5)_$$NP(2)_$$NP(6)_U_$$HASITEMS(TIUDA)_U_$P(NODE,U,8,14)
    // NP(n) returns "^"_$P(NODE,U,n)
    // Then piece 15 = RDIEN, piece 16 = RDIEN_^_$P(RDN,U,1), piece 22 = flag, piece 18 = $P(NODE,U,16,19), piece 23 = $P(NODE,U,20)
    private String nodeData(VistaGlobalStore store, String tiuDa) {
        if (!isPositive(tiuDa)) {
            return "";
        }
        String node = safe(store.get("TIU8927", tiuDa, "0"));
        // Build pieces 1..N as a list, then set specific pieces.
        List<String> pieces = new ArrayList<>();
        // piece 1: TIUDA_^_p3_^_p4_^_p1_^_p5_^_p2_^_p6
        String p1 = tiuDa
                + "^" + VistaGlobalStore.pieceOf(node, "^", 3)
                + "^" + VistaGlobalStore.pieceOf(node, "^", 4)
                + "^" + VistaGlobalStore.pieceOf(node, "^", 1)
                + "^" + VistaGlobalStore.pieceOf(node, "^", 5)
                + "^" + VistaGlobalStore.pieceOf(node, "^", 2)
                + "^" + VistaGlobalStore.pieceOf(node, "^", 6);
        pieces.add(p1);
        // piece 2: HASITEMS
        pieces.add(hasItems(store, tiuDa));
        // piece 3: $P(NODE,U,8,14)
        pieces.add(pieceRange(node, 8, 14));

        String rdien = VistaGlobalStore.pieceOf(node, "^", 15);
        if (isPositive(rdien)) {
            String rdn = safe(store.get("PXRMD80141", rdien, "0"));
            if (!rdn.isEmpty()) {
                setPiece(pieces, 16, rdien + "^" + VistaGlobalStore.pieceOf(rdn, "^", 1));
                String p17 = VistaGlobalStore.pieceOf(rdn, "^", 17);
                setPiece(pieces, 22, "1".equals(p17) ? "1" : "0");
            }
        }
        setPiece(pieces, 18, pieceRange(node, 16, 19));
        setPiece(pieces, 23, VistaGlobalStore.pieceOf(node, "^", 20));

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < pieces.size(); i++) {
            if (i > 0) {
                sb.append('^');
            }
            sb.append(pieces.get(i));
        }
        return sb.toString();
    }

    private static void setPiece(List<String> pieces, int pieceNum, String value) {
        while (pieces.size() < pieceNum) {
            pieces.add("");
        }
        pieces.set(pieceNum - 1, value);
    }

    private static String pieceRange(String node, int from, int to) {
        StringBuilder sb = new StringBuilder();
        for (int p = from; p <= to; p++) {
            if (p > from) {
                sb.append('^');
            }
            sb.append(VistaGlobalStore.pieceOf(node, "^", p));
        }
        return sb.toString();
    }

    // HASITEMS^TIUSRVT: check for children under ^TIU(8927,"AITEM",tiuDa,...)
    private String hasItems(VistaGlobalStore store, String tiuDa) {
        String val = store.get("TIU8927", "AITEM", tiuDa);
        if (val != null && !val.isEmpty()) {
            return "1";
        }
        List<String> subs = store.getSubEntries("TIU8927", "AITEM", tiuDa);
        if (subs != null && !subs.isEmpty()) {
            return "1";
        }
        return "0";
    }

    // GETPROOT^TIUSRVT: ADDNODE(.IDX,$O(^TIU(8927,"AROOT",USER,0)),1)
    private VistaRpc.RpcResponse getProot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(user)) {
            String ien = firstIen(store, "TIU8927", "AROOT", user);
            if (ien != null) {
                String data = nodeData(store, ien);
                if (!data.isEmpty()) {
                    out.add(data);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // GETROOTS^TIUSRVT
    private VistaRpc.RpcResponse getRoots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(user)) {
            String ien = firstIen(store, "TIU8927", "AROOT", user);
            if (ien != null) {
                String data = nodeData(store, ien);
                if (!data.isEmpty()) {
                    out.add(data);
                }
            }
        }
        String[][] types = {{"R", "ROOT"}, {"TF", "TITLES"}, {"CF", "CONSULTS"}, {"OF", "PROCEDURES"}};
        for (String[] t : types) {
            String ien = firstIen(store, "TIU8927", "AROOT", t[1]);
            if (ien != null) {
                String data = nodeData(store, ien);
                if (!data.isEmpty()) {
                    out.add(data);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // LISTOWNR^TIUSRVT: LIST^DIC FILE 200 INDEX "B" SCREEN: $O(^TIU(8927,"AROOT",Y,0))
    // DIR=1 -> FLAGS="P" (ascending), else FLAGS="PB" (descending)
    private VistaRpc.RpcResponse listOwnr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int limit = 44;
        List<String> out = new ArrayList<>();
        boolean asc = "1".equals(dir);
        // ^DPT("B",NAME,IEN) - iterate by name
        List<String> names = store.orderIens("DPTB");
        List<String> ordered = new ArrayList<>(names);
        if (!asc) {
            java.util.Collections.reverse(ordered);
        }
        for (String name : ordered) {
            if (out.size() >= limit) {
                break;
            }
            if (from != null && !from.isEmpty()) {
                if (asc && name.compareTo(from) < 0) {
                    continue;
                }
                if (!asc && name.compareTo(from) > 0) {
                    continue;
                }
            }
            String ien = firstIen(store, "DPTB", name, "0");
            if (ien == null) {
                continue;
            }
            // SCREEN: $O(^TIU(8927,"AROOT",Y,0)) - must have AROOT entry
            if (firstIen(store, "TIU8927", "AROOT", ien) == null) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // CLSLIST^TIUSRVT1: iterate ^USR(8930,"B",NAME,IEN), skip if $P(^USR(8930,IEN,0),U,3)="0"
    private VistaRpc.RpcResponse clsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int limit = 44;
        List<String> out = new ArrayList<>();
        boolean asc = "1".equals(dir);
        List<String> names = store.orderIens("USR8930B");
        List<String> ordered = new ArrayList<>(names);
        if (!asc) {
            java.util.Collections.reverse(ordered);
        }
        for (String name : ordered) {
            if (out.size() >= limit) {
                break;
            }
            if (from != null && !from.isEmpty()) {
                if (asc && name.compareTo(from) < 0) {
                    continue;
                }
                if (!asc && name.compareTo(from) > 0) {
                    continue;
                }
            }
            String ien = firstIen(store, "USR8930B", name, "0");
            if (ien == null) {
                continue;
            }
            String zero = safe(store.get("USR8930", ien, "0"));
            String inactive = VistaGlobalStore.pieceOf(zero, "^", 3);
            if ("0".equals(inactive)) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse usrInact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String usr = req.arg(0);
        if (!isPositive(usr)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = VistaGlobalStore.pieceOf(safe(store.get("DPT", usr, "0")), "^", 7);
        return VistaRpc.RpcResponse.single(req.rpcName(), val.isEmpty() ? "0" : val);
    }

    private VistaRpc.RpcResponse detailedDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa) && store.exists("TIU8925", tiuDa)) {
            out.add("^TMP(\"TIUAUDIT\"," + tiuDa + ")");
            out.add("0^" + safe(store.get("TIU8925", tiuDa, "0")));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse documentsByContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String context = req.arg(1);
        String dfn = req.arg(2);
        String early = req.arg(3);
        String late = req.arg(4);
        String person = req.arg(5);
        String occLim = req.arg(6);
        String sequence = req.arg(7);
        List<String> out = new ArrayList<>();
        if (!isPositive(context) || !isPositive(cls)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int ctx = Integer.parseInt(context.trim());
        if (ctx != 1 && ctx != 2 && ctx != 3 && ctx != 4 && ctx != 5) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!isPositive(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int limit = isPositive(occLim) ? Integer.parseInt(occLim.trim()) : 9999999;
        boolean asc = "A".equalsIgnoreCase(sequence);
        List<String> iens = store.orderIens("TIU8925");
        List<String> ordered = new ArrayList<>(iens);
        if (!asc) {
            java.util.Collections.reverse(ordered);
        }
        for (String ien : ordered) {
            if (out.size() >= limit) {
                break;
            }
            String zero = safe(store.get("TIU8925", ien, "0"));
            String docDfn = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (!dfn.equals(docDfn)) {
                continue;
            }
            String docCls = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (!cls.equals(docCls)) {
                continue;
            }
            String refDate = VistaGlobalStore.pieceOf(zero, "^", 7);
            if (isPositive(early) && refDate.compareTo(early) < 0) {
                continue;
            }
            if (isPositive(late) && refDate.compareTo(late) > 0) {
                continue;
            }
            String author = VistaGlobalStore.pieceOf(zero, "^", 4);
            if (isPositive(person) && !person.equals(author)) {
                continue;
            }
            out.add(ien + "^" + zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dolmText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        List<String> out = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] lines = list.split("\n", -1);
        for (int i = 0; i < lines.length; i++) {
            out.add((i + 1) + "^" + lines[i]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fieldImport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fieldListImport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fieldLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fld = req.arg(0);
        List<String> out = new ArrayList<>();
        if (fld == null || fld.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("TIU8926", fld, 1);
        if (matches != null && !matches.isEmpty()) {
            String ien = matches.get(0);
            out.add("0^" + safe(store.get("TIU8926", ien, "0")));
            out.add(".05^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse docParm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String tiuTyp = req.arg(1);
        List<String> out = new ArrayList<>();
        if (!isPositive(tiuTyp) && isPositive(tiuDa)) {
            tiuTyp = VistaGlobalStore.pieceOf(safe(store.get("TIU8925", tiuDa, "0")), "^", 1);
        }
        if (!isPositive(tiuTyp)) {
            out.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String def = safe(store.get("TIU8925", tiuTyp, "0"));
        if (def.isEmpty()) {
            out.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^" + def);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPref(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (!isPositive(user)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String pref = safe(store.get("XTV898951", user, "TIU"));
        return VistaRpc.RpcResponse.single(req.rpcName(), pref);
    }

    private VistaRpc.RpcResponse getRecordText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (!isPositive(tiuDa) || !store.exists("TIU8925", tiuDa)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("^TMP(\"TIUVIEW\"," + tiuDa + ")");
        String text = safe(store.get("TIU8925", tiuDa, "2"));
        if (!text.isEmpty()) {
            String[] lines = text.split("\n", -1);
            for (int i = 0; i < lines.length; i++) {
                out.add((i + 1) + "^" + lines[i]);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse loadBoilerplate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String title = req.arg(0);
        String dfn = req.arg(1);
        List<String> out = new ArrayList<>();
        if (!isPositive(title)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String boiler = safe(store.get("TIU8925", title, "1"));
        if (!boiler.isEmpty()) {
            String[] lines = boiler.split("\n", -1);
            for (int i = 0; i < lines.length; i++) {
                out.add((i + 1) + "^" + lines[i]);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse medGetListData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        List<String> out = new ArrayList<>();
        if (!isPositive(list)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> members = store.orderIens("TIU1002101");
        for (String m : members) {
            String dfn = VistaGlobalStore.pieceOf(safe(store.get("TIU1002101", m, "0")), "^", 1);
            if (isPositive(dfn)) {
                out.add(dfn + "^" + safe(store.get("DPT", dfn, "0")));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse medLast5(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        List<String> out = new ArrayList<>();
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = store.searchByNamePrefix("DPT", id, 5);
        if (matches != null) {
            for (String dfn : matches) {
                out.add(dfn + "^" + safe(store.get("DPT", dfn, "0")));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse notes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String early = req.arg(1);
        String late = req.arg(2);
        String person = req.arg(3);
        String sequence = req.arg(4);
        return contextList(req, store, "3", dfn, early, late, person, sequence);
    }

    private VistaRpc.RpcResponse notes16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String early = req.arg(1);
        String late = req.arg(2);
        return contextList(req, store, "3", dfn, early, late, "", "");
    }

    private VistaRpc.RpcResponse notesByVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String visit = req.arg(0);
        List<String> out = new ArrayList<>();
        if (!isPositive(visit) || !store.exists("AUPNVSIT", visit)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String zero = safe(store.get("TIU8925", ien, "0"));
            String docVisit = VistaGlobalStore.pieceOf(zero, "^", 9);
            if (visit.equals(docVisit)) {
                out.add(ien + "^" + zero);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse summaries(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String early = req.arg(1);
        String late = req.arg(2);
        return contextList(req, store, "244", dfn, early, late, "", "");
    }

    private VistaRpc.RpcResponse summariesByVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String visit = req.arg(0);
        List<String> out = new ArrayList<>();
        if (!isPositive(visit) || !store.exists("AUPNVSIT", visit)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String zero = safe(store.get("TIU8925", ien, "0"));
            String docVisit = VistaGlobalStore.pieceOf(zero, "^", 9);
            String docCls = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (visit.equals(docVisit) && "244".equals(docCls)) {
                out.add(ien + "^" + zero);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bpCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        List<String> out = new ArrayList<>();
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] lines = x.split("\n", -1);
        for (String line : lines) {
            if (line.indexOf('|') < 0) {
                continue;
            }
            String[] parts = line.split("\\|", -1);
            if ((parts.length) % 2 == 0) {
                out.add("Object split between lines, rest of line not checked:");
                out.add(line);
                return VistaRpc.RpcResponse.array(req.rpcName(), out);
            }
            for (int i = 1; i < parts.length; i += 2) {
                String objNm = parts[i];
                if (objNm.isEmpty()) {
                    out.add("Brackets are there, but there's no name inside ||:");
                    out.add(line);
                    return VistaRpc.RpcResponse.array(req.rpcName(), out);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = safe(store.get("XTV898951", "USR", "TIU DEFAULT TEMPLATES"));
        String piece = VistaGlobalStore.pieceOf(val, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), piece);
    }

    private VistaRpc.RpcResponse contextList(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                             String cls, String dfn, String early, String late,
                                             String person, String sequence) {
        List<String> out = new ArrayList<>();
        if (!isPositive(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        boolean asc = "A".equalsIgnoreCase(sequence);
        List<String> iens = store.orderIens("TIU8925");
        List<String> ordered = new ArrayList<>(iens);
        if (!asc) {
            java.util.Collections.reverse(ordered);
        }
        for (String ien : ordered) {
            String zero = safe(store.get("TIU8925", ien, "0"));
            String docDfn = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (!dfn.equals(docDfn)) {
                continue;
            }
            String docCls = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (isPositive(cls) && !cls.equals(docCls)) {
                continue;
            }
            String refDate = VistaGlobalStore.pieceOf(zero, "^", 7);
            if (isPositive(early) && refDate.compareTo(early) < 0) {
                continue;
            }
            if (isPositive(late) && refDate.compareTo(late) > 0) {
                continue;
            }
            String author = VistaGlobalStore.pieceOf(zero, "^", 4);
            if (isPositive(person) && !person.equals(author)) {
                continue;
            }
            out.add(ien + "^" + zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String firstIen(VistaGlobalStore store, String global, String node, String key) {
        String val = store.get(global, key, node);
        if (val == null || val.isEmpty()) {
            return null;
        }
        String first = VistaGlobalStore.pieceOf(val, "^", 1);
        return first.isEmpty() ? null : first;
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Long.parseLong(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}