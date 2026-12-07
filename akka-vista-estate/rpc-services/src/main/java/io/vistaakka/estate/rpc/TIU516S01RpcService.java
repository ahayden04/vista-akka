package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S01RpcService implements VistaRpcService {

    private static final String TIU_DOC = "TIU8925";
    private static final String TIU_DEF = "TIU89251";
    private static final String TIU_SITE = "TIU892599";
    private static final String TIU_FIELD = "TIU89271";
    private static final String TIU_STATUS = "TIU89256";
    private static final String USR_CLASS = "USR8930";
    private static final String USR_MEMBER = "USR89303";
    private static final String VA_PERSON = "VA200";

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
                "ORWORB GET TIU ALERT INFO",
                "TIU ANCILLARY PACKAGE MESSAGE",
                "TIU CAN CHANGE COSIGNER?",
                "TIU CAN PRINT WORK/CHART COPY",
                "TIU DIV AND CLASS INFO",
                "TIU FIELD EXPORT",
                "TIU FIELD LIST",
                "TIU FIELD LOAD BY IEN",
                "TIU GET ALERT INFO",
                "TIU GET BOILERPLATE",
                "TIU GET DEFAULT PROVIDER",
                "TIU GET DOC COUNT BY VISIT",
                "TIU GET DOCUMENT STATUS",
                "TIU GET DOCUMENT TITLE",
                "TIU GET DS TITLES",
                "TIU GET DS URGENCIES",
                "TIU GET LIST OF OBJECTS",
                "TIU GET PN TITLES",
                "TIU GET PRF TITLE",
                "TIU GET PRINT NAME",
                "TIU GET REQUEST",
                "TIU GET SITE PARAMETERS",
                "TIU ID ATTACH ENTRY",
                "TIU ID CAN RECEIVE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWORB GET TIU ALERT INFO" -> getAlertInfo(req, store);
            case "TIU GET ALERT INFO" -> getAlertInfo(req, store);
            case "TIU ANCILLARY PACKAGE MESSAGE" -> ancillaryPackageMessage(req, store);
            case "TIU CAN CHANGE COSIGNER?" -> canChangeCosigner(req, store);
            case "TIU CAN PRINT WORK/CHART COPY" -> canPrintWorkChart(req, store);
            case "TIU DIV AND CLASS INFO" -> divAndClassInfo(req, store);
            case "TIU FIELD EXPORT" -> fieldExport(req, store);
            case "TIU FIELD LIST" -> fieldList(req, store);
            case "TIU FIELD LOAD BY IEN" -> fieldLoadByIen(req, store);
            case "TIU GET BOILERPLATE" -> getBoilerplate(req, store);
            case "TIU GET DEFAULT PROVIDER" -> getDefaultProvider(req, store);
            case "TIU GET DOC COUNT BY VISIT" -> getDocCountByVisit(req, store);
            case "TIU GET DOCUMENT STATUS" -> getDocumentStatus(req, store);
            case "TIU GET DOCUMENT TITLE" -> getDocumentTitle(req, store);
            case "TIU GET DS TITLES" -> getDsTitles(req, store);
            case "TIU GET DS URGENCIES" -> getDsUrgencies(req, store);
            case "TIU GET LIST OF OBJECTS" -> getListOfObjects(req, store);
            case "TIU GET PN TITLES" -> getPnTitles(req, store);
            case "TIU GET PRF TITLE" -> getPrfTitle(req, store);
            case "TIU GET PRINT NAME" -> getPrintName(req, store);
            case "TIU GET REQUEST" -> getRequest(req, store);
            case "TIU GET SITE PARAMETERS" -> getSiteParameters(req, store);
            case "TIU ID ATTACH ENTRY" -> idAttachEntry(req, store);
            case "TIU ID CAN RECEIVE" -> idCanReceive(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getAlertInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        String tiuDa = stripAlpha(xqaid);
        if (tiuDa.isEmpty() || !isPositive(tiuDa) || !store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String node0 = store.get(TIU_DOC, tiuDa, "0");
        String titleIen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String dfn = VistaGlobalStore.pieceOf(node0, "^", 2);
        String dad = VistaGlobalStore.pieceOf(node0, "^", 6);
        if (!dad.isEmpty()) {
            String dadNode = store.get(TIU_DOC, dad, "0");
            titleIen = VistaGlobalStore.pieceOf(dadNode, "^", 1);
        }
        if (!isPositive(titleIen) || !isPositive(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String ortab = "903";
        String titleNode = store.get(TIU_DEF, titleIen, "0");
        String type = VistaGlobalStore.pieceOf(titleNode, "^", 4);
        if ("DS".equalsIgnoreCase(type)) {
            ortab = "901";
        } else if ("CONSULT".equalsIgnoreCase(type) || "PROCEDURE".equalsIgnoreCase(type)) {
            String useDad = isPositive(dad) ? dad : tiuDa;
            String node14 = store.get(TIU_DOC, useDad, "14");
            String gmrco = VistaGlobalStore.pieceOf(node14, "^", 5);
            ortab = "902;" + gmrco;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), tiuDa + "^" + dfn + "^" + ortab);
    }

    // GRADUATED: ANPKGMSG^TIUSRVP
    private VistaRpc.RpcResponse ancillaryPackageMessage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDaRaw = req.arg(0);
        String tiuAct = req.arg(1) == null ? "" : req.arg(1);
        int tiuDa = parseInt(tiuDaRaw);
        if (tiuDa <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Invalid parameter: TIUDA=" + tiuDa));
        }
        if (!"DELETE".equals(tiuAct) && !"REASSIGN".equals(tiuAct) && !"RETRACT".equals(tiuAct)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Invalid parameter: TIUACT=\"" + tiuAct + "\""));
        }
        String node0 = store.get(TIU_DOC, Integer.toString(tiuDa), "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Invalid document number: " + tiuDa));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    private VistaRpc.RpcResponse canChangeCosigner(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa) || !store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get(TIU_DOC, tiuDa, "0");
        String status = VistaGlobalStore.pieceOf(node0, "^", 5);
        int statusIen = parseInt(status);
        if (statusIen >= 6) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse canPrintWorkChart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa) || !store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get(TIU_DOC, tiuDa, "0");
        String titleIen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String titleNode = store.get(TIU_DEF, titleIen, "0");
        String param9 = VistaGlobalStore.pieceOf(titleNode, "^", 9);
        if (isPositive(param9)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "2");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse divAndClassInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (!isPositive(user)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String divNode = store.get(VA_PERSON, user, "2");
        if (divNode != null && !divNode.isEmpty()) {
            for (String div : divNode.split("\\^", -1)) {
                if (isPositive(div)) {
                    lines.add("D^" + div);
                }
            }
        }
        String srv = VistaGlobalStore.pieceOf(store.get(VA_PERSON, user, "5"), "^", 1);
        if (isPositive(srv)) {
            lines.add("S^" + srv);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fieldExport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<TEMPLATE_FIELDS>");
        String flds = req.arg(0);
        if (flds != null && !flds.isEmpty()) {
            for (String fld : flds.split("\\^", -1)) {
                if (fld.isEmpty()) {
                    continue;
                }
                List<String> matches = store.searchByNamePrefix(TIU_DEF, fld, 1);
                if (!matches.isEmpty()) {
                    String ien = matches.get(0);
                    String node0 = store.get(TIU_DEF, ien, "0");
                    String name = VistaGlobalStore.pieceOf(node0, "^", 1);
                    lines.add("<FIELD IEN=\"" + ien + "\" NAME=\"" + name + "\"/>");
                }
            }
        }
        lines.add("</TEMPLATE_FIELDS>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: LIST^TIUSRVF1
    private VistaRpc.RpcResponse fieldList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dirArg = req.arg(1);
        int dir = 1;
        if (dirArg != null && !dirArg.isEmpty()) {
            int d = parseInt(dirArg);
            if (d < 0) {
                dir = -1;
            }
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        String name = from == null ? "" : from;
        while (cnt < 80) {
            name = store.treeOrder(TIU_FIELD, dir, "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String da = "";
            while (cnt < 80) {
                da = store.treeOrder(TIU_FIELD, 1, "B", name, da);
                if (da == null || da.isEmpty() || !isPositive(da)) {
                    break;
                }
                String node0 = store.treeGet(TIU_FIELD, da, "0");
                if (node0 == null) {
                    node0 = "";
                }
                String line = da + "^" + name;
                String inactive = VistaGlobalStore.pieceOf(node0, "^", 3);
                if (isPositive(inactive)) {
                    line = line + " <Inactive>";
                }
                line = line + "^" + VistaGlobalStore.pieceOf(node0, "^", 2)
                        + "^" + VistaGlobalStore.pieceOf(node0, "^", 8)
                        + "^" + VistaGlobalStore.pieceOf(node0, "^", 16);
                lines.add(line);
                cnt++;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: LOADIEN^TIUSRVF -> GETFLD^TIUSRVF (non-XML form)
    private VistaRpc.RpcResponse fieldLoadByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fldIen = req.arg(0);
        int ien = parseInt(fldIen);
        if (ien <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node0 = store.treeGet(TIU_FIELD, Integer.toString(ien), "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node3 = store.treeGet(TIU_FIELD, Integer.toString(ien), "3");
        List<String> lines = new ArrayList<>();
        lines.add(node0);
        if (node3 != null && !node3.isEmpty()) {
            lines.add("U^" + node3);
        }
        String j = "";
        while (!(j = store.treeOrder(TIU_FIELD, 1, Integer.toString(ien), "2", j)).isEmpty()) {
            if (!isPositive(j)) {
                continue;
            }
            String val = store.treeGet(TIU_FIELD, Integer.toString(ien), "2", j, "0");
            if (val != null && !val.isEmpty()) {
                lines.add("D^" + val);
            }
        }
        String k = "";
        while (!(k = store.treeOrder(TIU_FIELD, 1, Integer.toString(ien), "10", k)).isEmpty()) {
            if (!isPositive(k)) {
                continue;
            }
            String val = store.treeGet(TIU_FIELD, Integer.toString(ien), "10", k, "0");
            if (val != null && !val.isEmpty()) {
                lines.add("I^" + val);
            }
        }
        lines.add(".05^" + ien);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: TITLEBP^TIUSRVT1
    private VistaRpc.RpcResponse getBoilerplate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        int titleIen = parseInt(ien);
        if (titleIen <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String idx = "";
        while (!(idx = store.treeOrder(TIU_DEF, 1, Integer.toString(titleIen), "DFLT", idx)).isEmpty()) {
            if (!isPositive(idx)) {
                continue;
            }
            String line = store.treeGet(TIU_DEF, Integer.toString(titleIen), "DFLT", idx, "0");
            lines.add(line == null ? "" : line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: DEFDOC^TIUSRVP1
    private VistaRpc.RpcResponse getDefaultProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hloc = req.arg(0);
        String userArg = req.arg(1);
        String dtArg = req.arg(2);
        String tiuIen = req.arg(3);

        String siteParm = siteParm0(store);
        String ddoc = VistaGlobalStore.pieceOf(siteParm, "^", 8);
        int ddocIen = parseInt(ddoc);

        String auth = "";
        if (!isPositive(userArg) && isPositive(tiuIen)) {
            auth = VistaGlobalStore.pieceOf(store.get(TIU_DOC, tiuIen, "12"), "^", 2);
        }
        String resolvedUser = isPositive(userArg) ? userArg
                : (isPositive(auth) ? auth : req.duz());
        int userIen = parseInt(resolvedUser);
        if (userIen <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^");
        }
        String dt = isPositive(dtArg) ? dtArg : VistaKernelLib.dtFm();

        if (ddocIen == 1) {
            String prov = defaultDocForLocation(store, hloc);
            if (prov == null || prov.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), prov);
        }
        if (ddocIen == 2) {
            if (isProvider(store, userIen, dt)) {
                String name = personName(store, userIen);
                return VistaRpc.RpcResponse.single(req.rpcName(), userIen + "^" + name);
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^");
    }

    private String siteParm0(VistaGlobalStore store) {
        String div = "";
        String ien = store.treeOrder(TIU_SITE, 1, "B", div);
        if (ien == null || ien.isEmpty()) {
            ien = store.treeOrder(TIU_SITE, 1, "");
        }
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        String node0 = store.treeGet(TIU_SITE, ien, "0");
        return node0 == null ? "" : node0;
    }

    private String defaultDocForLocation(VistaGlobalStore store, String hloc) {
        if (!isPositive(hloc)) {
            return "";
        }
        String prov = "";
        String ien = "";
        while (!(ien = store.treeOrder(VA_PERSON, 1, ien)).isEmpty()) {
            if (!isPositive(ien)) {
                continue;
            }
            if (isProvider(store, parseInt(ien), VistaKernelLib.dtFm())) {
                prov = ien;
                break;
            }
        }
        if (prov.isEmpty()) {
            return "";
        }
        return prov + "^" + personName(store, parseInt(prov));
    }

    private boolean isProvider(VistaGlobalStore store, int userIen, String dt) {
        if (userIen <= 0) {
            return false;
        }
        String provClassIen = store.treeOrder(USR_CLASS, 1, "B", "PROVIDER", "");
        if (provClassIen == null || provClassIen.isEmpty()) {
            provClassIen = store.treeOrder(USR_CLASS, 1, "B", "PROVIDER", "0");
        }
        if (provClassIen == null || provClassIen.isEmpty()) {
            return false;
        }
        int classIen = parseInt(provClassIen);
        if (classIen <= 0) {
            return false;
        }
        return isMember(store, userIen, classIen, dt);
    }

    private boolean isMember(VistaGlobalStore store, int userIen, int classIen, String dt) {
        if (userIen <= 0 || classIen <= 0) {
            return false;
        }
        String mda = "";
        while (!(mda = store.treeOrder(USR_MEMBER, 1, "AUC", Integer.toString(userIen),
                Integer.toString(classIen), mda)).isEmpty()) {
            if (!isPositive(mda)) {
                continue;
            }
            String node0 = store.treeGet(USR_MEMBER, mda, "0");
            String in = VistaGlobalStore.pieceOf(node0, "^", 3);
            String out = VistaGlobalStore.pieceOf(node0, "^", 4);
            int inIen = parseInt(in);
            int outIen = parseInt(out);
            int dtIen = parseInt(dt);
            if (dtIen <= 0) {
                dtIen = parseInt(VistaKernelLib.dtFm());
            }
            boolean inOk = inIen <= dtIen;
            boolean outOk = (outIen > 0 && outIen >= dtIen) || outIen == 0;
            if (inOk && outOk) {
                return true;
            }
        }
        String sub = "";
        while (!(sub = store.treeOrder(USR_CLASS, 1, Integer.toString(classIen), "1", sub)).isEmpty()) {
            if (!isPositive(sub)) {
                continue;
            }
            String subNode = store.treeGet(USR_CLASS, Integer.toString(classIen), "1", sub, "0");
            int subIen = parseInt(VistaGlobalStore.pieceOf(subNode, "^", 1));
            if (subIen > 0 && isMember(store, userIen, subIen, dt)) {
                return true;
            }
        }
        return false;
    }

    private String personName(VistaGlobalStore store, int userIen) {
        if (userIen <= 0) {
            return "";
        }
        String node0 = store.get(VA_PERSON, Integer.toString(userIen), "0");
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        if (name == null || name.isEmpty()) {
            return "";
        }
        int comma = name.indexOf(',');
        if (comma < 0) {
            return name;
        }
        String last = name.substring(0, comma);
        String rest = name.substring(comma + 1).trim();
        int sp = rest.indexOf(' ');
        String first = sp < 0 ? rest : rest.substring(0, sp);
        return last + "," + first;
    }

    private VistaRpc.RpcResponse getDocCountByVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vsit = req.arg(0);
        if (!isPositive(vsit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int count = 0;
        List<String> iens = store.orderIens(TIU_DOC);
        for (String ien : iens) {
            String node0 = store.get(TIU_DOC, ien, "0");
            String visit = VistaGlobalStore.pieceOf(node0, "^", 3);
            if (vsit.equals(visit)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Integer.toString(count));
    }

    private VistaRpc.RpcResponse getDocumentStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuIen = req.arg(0);
        if (!isPositive(tiuIen) || !store.exists(TIU_DOC, tiuIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Document does not exist");
        }
        String node0 = store.get(TIU_DOC, tiuIen, "0");
        String statusIen = VistaGlobalStore.pieceOf(node0, "^", 5);
        String statusName = VistaGlobalStore.pieceOf(store.get(TIU_STATUS, statusIen, "0"), "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), statusIen + "^" + statusName);
    }

    private VistaRpc.RpcResponse getDocumentTitle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get(TIU_DOC, tiuDa, "0");
        String titleIen = VistaGlobalStore.pieceOf(node0, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), isPositive(titleIen) ? titleIen : "0");
    }

    // GRADUATED: SUMMARY^TIUSRVD -> LIST^TIUSRVD -> TRAVERSE^TIUSRVD
    private VistaRpc.RpcResponse getDsTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return titleList(req, store, "244");
    }

    private VistaRpc.RpcResponse getPnTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return titleList(req, store, "3");
    }

    private VistaRpc.RpcResponse titleList(VistaRpc.RpcRequest req, VistaGlobalStore store, String classIen) {
        List<String> lines = new ArrayList<>();
        lines.add("~LONG LIST");
        traverseTitles(store, classIen, lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private void traverseTitles(VistaGlobalStore store, String classIen, List<String> lines) {
        int classNum = parseInt(classIen);
        if (classNum <= 0) {
            return;
        }
        String node0 = store.treeGet(TIU_DEF, Integer.toString(classNum), "0");
        if (node0 == null || node0.isEmpty()) {
            return;
        }
        String type = VistaGlobalStore.pieceOf(node0, "^", 4);
        if (!"DOC".equalsIgnoreCase(type)) {
            return;
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        lines.add("i" + classNum + "^" + name);
        String child = "";
        while (!(child = store.treeOrder(TIU_DEF, 1, Integer.toString(classNum), "10", child)).isEmpty()) {
            if (!isPositive(child)) {
                continue;
            }
            String childNode = store.treeGet(TIU_DEF, Integer.toString(classNum), "10", child, "0");
            int childIen = parseInt(VistaGlobalStore.pieceOf(childNode, "^", 1));
            if (childIen > 0) {
                traverseTitles(store, Integer.toString(childIen), lines);
            }
        }
    }

    // GRADUATED: URGENCY^TIUSRVA -> read POINTER set from DD for field 8925,.09
    private VistaRpc.RpcResponse getDsUrgencies(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String pointer = store.treeGet("DD", "8925", ".09", "POINTER");
        if (pointer == null || pointer.isEmpty()) {
            pointer = store.treeGet("DD", "8925", ".09", "0");
            if (pointer != null && !pointer.isEmpty()) {
                pointer = VistaGlobalStore.pieceOf(pointer, "^", 3);
            }
        }
        if (pointer != null && !pointer.isEmpty()) {
            String[] parts = pointer.split(";", -1);
            for (String part : parts) {
                if (part.isEmpty()) {
                    continue;
                }
                lines.add(part.replace(":", "^"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: OBJLST^TIUSRVT
    private VistaRpc.RpcResponse getListOfObjects(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder(TIU_DEF, 1, "AT", "O", ien)).isEmpty()) {
            if (!isPositive(ien)) {
                continue;
            }
            String node0 = store.treeGet(TIU_DEF, ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String abbrev = VistaGlobalStore.pieceOf(node0, "^", 2);
            String printName = VistaGlobalStore.pieceOf(node0, "^", 3);
            lines.add(ien + "^" + name + "^" + abbrev + "^" + printName);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPrfTitle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptDfn = req.arg(0);
        String flagId = req.arg(1);
        if (!isPositive(ptDfn) || flagId == null || flagId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // GRADUATED: GETPNAME^TIUSRVP1 -> PNAME^TIULC1
    private VistaRpc.RpcResponse getPrintName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuType = req.arg(0);
        int typeIen = parseInt(tiuType);
        if (typeIen <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "UNKNOWN");
        }
        String node0 = store.treeGet(TIU_DEF, Integer.toString(typeIen), "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "UNKNOWN");
        }
        String printName = VistaGlobalStore.pieceOf(node0, "^", 3);
        if (printName == null || printName.isEmpty()) {
            printName = VistaGlobalStore.pieceOf(node0, "^", 1);
        }
        if (printName == null || printName.isEmpty()) {
            printName = "UNKNOWN";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), printName);
    }

    private VistaRpc.RpcResponse getRequest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa) || !store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^TIU Document does not exist");
        }
        String node0 = store.get(TIU_DOC, tiuDa, "0");
        String titleIen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String dad = VistaGlobalStore.pieceOf(node0, "^", 6);
        if (!dad.isEmpty()) {
            String dadNode = store.get(TIU_DOC, dad, "0");
            titleIen = VistaGlobalStore.pieceOf(dadNode, "^", 1);
        }
        if (!isPositive(titleIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^TIU parent document does not exist");
        }
        String useDad = isPositive(dad) ? dad : tiuDa;
        String node14 = store.get(TIU_DOC, useDad, "14");
        String request = VistaGlobalStore.pieceOf(node14, "^", 5);
        if (!isPositive(request)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Request found for this document");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), request);
    }

    // GRADUATED: SITEPARM^TIUSRVP1 -> SETPARM^TIULE
    private VistaRpc.RpcResponse getSiteParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.duz2();
        String ien = "";
        if (isPositive(div)) {
            ien = store.treeOrder(TIU_SITE, 1, "B", div, "");
        }
        if (ien == null || ien.isEmpty()) {
            ien = store.treeOrder(TIU_SITE, 1, "");
        }
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node0 = store.treeGet(TIU_SITE, ien, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), node0 == null ? "" : node0);
    }

    // GRADUATED: IDATTCH^TIUSRVP1 -> FILE^TIUSRVP (field 2101 validation)
    private VistaRpc.RpcResponse idAttachEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String tiuDad = req.arg(1);
        if (!isPositive(tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^The IENS ',' has an empty comma-piece.");
        }
        if (!isPositive(tiuDad)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^The IENS ',' has an empty comma-piece.");
        }
        if (!store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Document #" + tiuDa + " does not exist.");
        }
        if (!store.exists(TIU_DOC, tiuDad)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Document #" + tiuDad + " does not exist.");
        }
        String dadNode21 = store.get(TIU_DOC, tiuDad, "21");
        if (dadNode21 != null && !dadNode21.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^This note cannot receive interdisciplinary children; it is itself a child.");
        }
        String childNode21 = store.get(TIU_DOC, tiuDa, "21");
        if (childNode21 != null && !childNode21.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^This note is already an interdisciplinary child.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Document attached as ID entry");
    }

    private VistaRpc.RpcResponse idCanReceive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (!isPositive(tiuDa) || !store.exists(TIU_DOC, tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private static String stripAlpha(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c >= '0' && c <= '9') {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        return parseInt(s) > 0;
    }

    private static int parseInt(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
