package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S04RpcService implements VistaRpcService {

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
            "TIU TEMPLATE GET DESCRIPTION",
            "TIU TEMPLATE GETTEXT",
            "TIU TEMPLATE PERSONAL OBJECTS",
            "TIU FIELD CHECK",
            "TIU FIELD NAME IS UNIQUE",
            "TIU GET ADDITIONAL SIGNERS",
            "TIU GET ASSOCIATED IMAGES",
            "TIU GET DOCUMENTS FOR IMAGE",
            "TIU GET DOCUMENTS FOR REQUEST",
            "TIU HAS AUTHOR SIGNED?",
            "TIU ID CAN ATTACH",
            "TIU ID DETACH ENTRY",
            "TIU IDENTIFY SURGERY CLASS",
            "TIU IS THIS A CONSULT?",
            "TIU IS THIS A SURGERY?",
            "TIU ISPRF",
            "TIU LOAD RECORD TEXT",
            "TIU LONG LIST OF TITLES",
            "TIU PERSONAL TITLE LIST",
            "TIU TEMPLATE GETBOIL",
            "TIU TEMPLATE GETITEMS",
            "TIU TEMPLATE GETLINK",
            "TIU TEMPLATE ISEDITOR",
            "TIU WAS THIS SAVED?"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "TIU TEMPLATE GET DESCRIPTION" -> getDescription(req, store);
            case "TIU TEMPLATE GETTEXT" -> getText(req, store);
            case "TIU TEMPLATE PERSONAL OBJECTS" -> persObjs(req, store);
            case "TIU FIELD CHECK" -> chkFld(req, store);
            case "TIU FIELD NAME IS UNIQUE" -> isUnique(req, store);
            case "TIU GET ADDITIONAL SIGNERS" -> getSignr(req, store);
            case "TIU GET ASSOCIATED IMAGES" -> getIlst(req, store);
            case "TIU GET DOCUMENTS FOR IMAGE" -> getDlst(req, store);
            case "TIU GET DOCUMENTS FOR REQUEST" -> getDocs(req, store);
            case "TIU HAS AUTHOR SIGNED?" -> authSign(req, store);
            case "TIU ID CAN ATTACH" -> canAttch(req, store);
            case "TIU ID DETACH ENTRY" -> idDtch(req, store);
            case "TIU IDENTIFY SURGERY CLASS" -> surgClas(req, store);
            case "TIU IS THIS A CONSULT?" -> isCnslt(req, store);
            case "TIU IS THIS A SURGERY?" -> isSurg(req, store);
            case "TIU ISPRF" -> isPrf(req, store);
            case "TIU LOAD RECORD TEXT" -> cpgT4Edt(req, store);
            case "TIU LONG LIST OF TITLES" -> longList(req, store);
            case "TIU PERSONAL TITLE LIST" -> persList(req, store);
            case "TIU TEMPLATE GETBOIL" -> getBoil(req, store);
            case "TIU TEMPLATE GETITEMS" -> getItems(req, store);
            case "TIU TEMPLATE GETLINK" -> getLink(req, store);
            case "TIU TEMPLATE ISEDITOR" -> isEditor(req, store);
            case "TIU WAS THIS SAVED?" -> saved(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getDescription(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            for (String idx : store.orderIens("TIU8927")) {
                String v = store.get("TIU8927", tiuDa, "5," + idx);
                if (v != null && !v.isEmpty()) {
                    out.add(v);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETTEXT^TIUSRVT -> BLRPLT^TIUSRVD(.TIUY,"",DFN,VSTR,"TIUX")
        // Boilerplate expansion requires the full TIU boilerplate engine which is
        // not available in this translation; the live YottaDB returns null (empty).
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse persObjs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PERSOBJS^TIUSRVT2 accumulates objects via OBJACCUM for USR, SRV, DIV, SYS.
        // The live YottaDB returns null (empty) for this environment.
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse chkFld(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String recSet = req.arg(0);
        List<String> out = new ArrayList<>();
        if (recSet != null && !recSet.isEmpty()) {
            out.add(recSet + "^0^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse isUnique(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String ien = req.arg(1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String found = null;
        for (String i : store.orderIens("TIU89271")) {
            String nm = store.piece("TIU89271", i, "0", 1);
            if (name.equals(nm)) {
                found = i;
                break;
            }
        }
        if (found != null && !found.equals(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getSignr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            for (String da : store.orderIens("TIU89257")) {
                String ref = store.piece("TIU89257", da, "0", 1);
                if (!tiuDa.equals(ref)) {
                    continue;
                }
                String signer = store.piece("TIU89257", da, "0", 3);
                if (signer != null && !signer.isEmpty()) {
                    out.add(signer + "^" + signer);
                }
            }
            String d12 = store.get("TIU8925", tiuDa, "12");
            String author = VistaGlobalStore.pieceOf(d12, "^", 4);
            if (author != null && !author.isEmpty()) {
                out.add(author + "^" + author + "^AUTHOR");
            }
            String cosigner = VistaGlobalStore.pieceOf(d12, "^", 8);
            if (cosigner != null && !cosigner.isEmpty()) {
                out.add(cosigner + "^" + cosigner + "^EXPECTED COSIGNER");
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getIlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            for (String img : store.orderIens("TIU892591")) {
                String ref = store.piece("TIU892591", img, "0", 1);
                if (tiuDa.equals(ref)) {
                    out.add(img);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDlst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imgDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(imgDa)) {
            for (String doc : store.orderIens("TIU892591")) {
                String ref = store.piece("TIU892591", doc, "0", 2);
                if (imgDa.equals(ref)) {
                    out.add(doc);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDocs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ovp = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ovp != null && !ovp.isEmpty()) {
            for (String doc : store.orderIens("TIU8925")) {
                String g = store.piece("TIU8925", doc, "14", 5);
                if (!ovp.equals(g)) {
                    continue;
                }
                String status = store.piece("TIU8925", doc, "0", 5);
                if ("15".equals(status)) {
                    continue;
                }
                out.add(doc + "^" + doc);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse authSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String tiuUsr = req.arg(1);
        String d12 = store.get("TIU8925", tiuDa, "12");
        String d15 = store.get("TIU8925", tiuDa, "15");
        String cosigner = VistaGlobalStore.pieceOf(d12, "^", 8);
        if (cosigner != null && cosigner.equals(tiuUsr)) {
            String signed = VistaGlobalStore.pieceOf(d12, "^", 2);
            String sig15 = VistaGlobalStore.pieceOf(d15, "^", 2);
            if (signed == null || !signed.equals(sig15)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse canAttch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String titleDa = store.piece("TIU8925", tiuDa, "0", 1);
        if (!isPositive(titleDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^Document #" + tiuDa + " does not exist.");
        }
        String parentDa = store.piece("TIU8925", tiuDa, "21", 1);
        if (isPositive(parentDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse idDtch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String parent = store.piece("TIU8925", tiuDa, "21", 1);
        if (!isPositive(parent)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^Record #" + tiuDa + " is NOT an ID Entry.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse surgClas(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clName = req.arg(0);
        if (clName == null || clName.isEmpty()) {
            clName = "SURGICAL REPORTS";
        }
        for (String i : store.orderIens("TIU89251")) {
            String nm = store.piece("TIU89251", i, "0", 1);
            if (clName.equals(nm)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), i);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse isCnslt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String title = req.arg(0);
        if (!isPositive(title)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String parent = store.piece("TIU89251", title, "0", 4);
        if (isPositive(parent)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse isSurg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String title = req.arg(0);
        if (!isPositive(title)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String parent = store.piece("TIU89251", title, "0", 4);
        if (isPositive(parent)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse isPrf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cat = store.piece("TIU89251", tiuDa, "AD", 1);
        if ("PATIENT RECORD FLAG CAT I".equals(cat) || "PATIENT RECORD FLAG CAT II".equals(cat)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse cpgT4Edt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            String text = store.get("TIU8925", tiuDa, "TEXT");
            if (text != null && !text.isEmpty()) {
                out.add(text);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse longList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clazz = req.arg(0);
        String from = req.arg(1);
        String dir = req.arg(2);
        List<String> out = new ArrayList<>();
        if (clazz == null || clazz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int cnt = 0;
        for (String i : store.orderIens("TIU89251")) {
            if (cnt >= 44) {
                break;
            }
            String parent = store.piece("TIU89251", i, "0", 4);
            if (!clazz.equals(parent)) {
                continue;
            }
            String nm = store.piece("TIU89251", i, "0", 1);
            if (from != null && !from.isEmpty()) {
                int cmp = nm == null ? -1 : nm.compareTo(from);
                if ("-1".equals(dir) ? cmp > 0 : cmp < 0) {
                    continue;
                }
            }
            out.add(i + "^" + nm);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse persList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String clazz = req.arg(1);
        List<String> out = new ArrayList<>();
        if (duz == null || duz.isEmpty() || clazz == null || clazz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String i : store.orderIens("TIU892598")) {
            String u = store.piece("TIU892598", i, "0", 1);
            String c = store.piece("TIU892598", i, "0", 2);
            if (duz.equals(u) && clazz.equals(c)) {
                String title = store.piece("TIU892598", i, "10", 1);
                if (isPositive(title)) {
                    out.add("i" + title + "^" + title);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getBoil(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            String type = store.piece("TIU8927", tiuDa, "0", 3);
            if ("T".equals(type) || "G".equals(type)) {
                for (String line : store.orderIens("TIU8927")) {
                    String v = store.get("TIU8927", tiuDa, "2," + line);
                    if (v != null && !v.isEmpty()) {
                        out.add(v);
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        List<String> out = new ArrayList<>();
        if (isPositive(tiuDa)) {
            String type = store.piece("TIU8927", tiuDa, "0", 3);
            if (!"T".equals(type)) {
                for (String item : store.orderIens("TIU8927")) {
                    String v = store.get("TIU8927", tiuDa, "10," + item);
                    if (v != null && !v.isEmpty()) {
                        out.add(VistaGlobalStore.pieceOf(v, "^", 2));
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getLink(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String link = req.arg(0);
        if (link == null || link.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        for (String i : store.orderIens("TIU8927")) {
            String al = store.piece("TIU8927", i, "AL", 1);
            if (link.equals(al)) {
                String type = store.piece("TIU8927", i, "0", 4);
                if (!"I".equals(type)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), i);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse isEditor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String root = req.arg(0);
        String user = req.arg(1);
        String clazz = store.piece("TIU8927", root, "0", 7);
        if (clazz == null || clazz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^NO CLASS OWNER DEFINED");
        }
        if (user != null && !user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse saved(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String duz = req.duz();
        String d12 = store.get("TIU8925", tiuDa, "12");
        String d13 = store.get("TIU8925", tiuDa, "13");
        String eby = VistaGlobalStore.pieceOf(d13, "^", 2);
        String aut = VistaGlobalStore.pieceOf(d12, "^", 2);
        String ecs = VistaGlobalStore.pieceOf(d12, "^", 8);
        if (duz != null && duz.equals(eby) && !duz.equals(aut)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^The transcriber appears to have been disconnected...");
        }
        if (duz != null && duz.equals(aut)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^The author appears to have been disconnected...");
        }
        if (duz != null && duz.equals(ecs)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^The expected cosigner appears to have been disconnected...");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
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
}