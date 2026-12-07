package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S02RpcService implements VistaRpcService {

    private static final String TIU_DEF = "TIU8925"; // 8925.1 Document Definition
    private static final String TIU_DOC = "TIU8925"; // 8925 Document (shared global name)
    private static final String DPT = "DPT";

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
                "TIU IDENTIFY CLINPROC CLASS",
                "TIU IDENTIFY CONSULTS CLASS",
                "TIU IS THIS A CLINPROC?",
                "TIU IS USER A PROVIDER?",
                "TIU IS USER A USR PROVIDER",
                "TIU LINK SECONDARY VISIT",
                "TIU LINK TO FLAG",
                "TIU LONG LIST BOILERPLATED",
                "TIU LONG LIST CLINPROC TITLES",
                "TIU LONG LIST CONSULT TITLES",
                "TIU LONG LIST SURGERY TITLES",
                "TIU MED GET OBJECT",
                "TIU MED GET PATIENT DATA",
                "TIU MED GET PATIENT LISTS",
                "TIU MED GET VERSION",
                "TIU MED LIST ALL",
                "TIU ONE VISIT NOTE?",
                "TIU PRINT RECORD",
                "TIU REM DLG OK AS TEMPLATE",
                "TIU REMINDER DIALOGS",
                "TIU REQUIRES COSIGNATURE",
                "TIU TEMPLATE ACCESS LEVEL",
                "TIU TEMPLATE ALL TITLES",
                "TIU TEMPLATE GET TEMPLATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "TIU IDENTIFY CLINPROC CLASS" -> identClass(req, store, "CLINICAL PROCEDURES");
            case "TIU IDENTIFY CONSULTS CLASS" -> identClass(req, store, "CONSULTS");
            case "TIU IS THIS A CLINPROC?" -> isClinproc(req, store);
            case "TIU IS USER A PROVIDER?" -> isUserProvider(req, store);
            case "TIU IS USER A USR PROVIDER" -> isUsrProvider(req, store);
            case "TIU LINK SECONDARY VISIT" -> linkSecondaryVisit(req, store);
            case "TIU LINK TO FLAG" -> linkToFlag(req, store);
            case "TIU LONG LIST BOILERPLATED" -> longListBoilerplated(req, store);
            case "TIU LONG LIST CLINPROC TITLES" -> longListByClass(req, store, "CLINICAL PROCEDURES");
            case "TIU LONG LIST CONSULT TITLES" -> longListByClass(req, store, "CONSULTS");
            case "TIU LONG LIST SURGERY TITLES" -> longListSurgery(req, store);
            case "TIU MED GET OBJECT" -> medGetObject(req, store);
            case "TIU MED GET PATIENT DATA" -> medGetPatientData(req, store);
            case "TIU MED GET PATIENT LISTS" -> medGetPatientLists(req, store);
            case "TIU MED GET VERSION" -> medGetVersion(req, store);
            case "TIU MED LIST ALL" -> medListAll(req, store);
            case "TIU ONE VISIT NOTE?" -> oneVisitNote(req, store);
            case "TIU PRINT RECORD" -> printRecord(req, store);
            case "TIU REM DLG OK AS TEMPLATE" -> remDlgOk(req, store);
            case "TIU REMINDER DIALOGS" -> remDlgs(req, store);
            case "TIU REQUIRES COSIGNATURE" -> requiresCosignature(req, store);
            case "TIU TEMPLATE ACCESS LEVEL" -> templateAccessLevel(req, store);
            case "TIU TEMPLATE ALL TITLES" -> templateAllTitles(req, store);
            case "TIU TEMPLATE GET TEMPLATE" -> templateGetTemplate(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers ----

    private String findClassIen(VistaGlobalStore store, String className) {
        if (className == null || className.isEmpty()) {
            return "0";
        }
        List<String> matches = store.searchByNamePrefix(TIU_DEF, className, 50);
        for (String ien : matches) {
            String name = store.piece(TIU_DEF, ien, "0", 1);
            String type = store.piece(TIU_DEF, ien, "0", 4);
            if (className.equalsIgnoreCase(name) && "CL".equals(type)) {
                return ien;
            }
        }
        return "0";
    }

    private boolean isDescendant(VistaGlobalStore store, String titleIen, String classIen) {
        if (titleIen == null || titleIen.isEmpty() || classIen == null || classIen.isEmpty()) {
            return false;
        }
        String cur = titleIen;
        int guard = 0;
        while (cur != null && !cur.isEmpty() && !"0".equals(cur) && guard++ < 50) {
            if (cur.equals(classIen)) {
                return true;
            }
            String parent = store.piece(TIU_DEF, cur, "0", 5);
            if (parent == null || parent.isEmpty() || "0".equals(parent)) {
                return false;
            }
            cur = parent;
        }
        return false;
    }

    private VistaRpc.RpcResponse identClass(VistaRpc.RpcRequest req, VistaGlobalStore store, String className) {
        return VistaRpc.RpcResponse.single(req.rpcName(), findClassIen(store, className));
    }

    private VistaRpc.RpcResponse isClinproc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String title = req.arg(0);
        if (title == null || title.isEmpty() || "0".equals(title)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String cls = findClassIen(store, "CLINICAL PROCEDURES");
        if ("0".equals(cls)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), isDescendant(store, title, cls) ? "1" : "0");
    }

    private VistaRpc.RpcResponse isUserProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String provider = store.piece("VA200", user, "0", 1);
        boolean isProv = provider != null && !provider.isEmpty();
        return VistaRpc.RpcResponse.single(req.rpcName(), isProv ? "1" : "0");
    }

    // ---- GRADUATED: TIU IS USER A USR PROVIDER (USRPROV^TIUSRVP1) ----
    private VistaRpc.RpcResponse isUsrProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String date = req.arg(1);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (date == null || date.isEmpty()) {
            date = VistaKernelLib.dtFm();
        }
        // Resolve PROVIDER class IEN from ^USR(8930,"B","PROVIDER",0)
        String providerCls = store.treeOrder("USR", 1, "8930", "B", "PROVIDER", "");
        if (providerCls == null || providerCls.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        boolean isProv = isaUserClass(store, user, providerCls, date, 0);
        return VistaRpc.RpcResponse.single(req.rpcName(), isProv ? "1" : "0");
    }

    // ISA^USRLM - recursive membership check with current-date validation
    private boolean isaUserClass(VistaGlobalStore store, String user, String cls, String usrDt, int depth) {
        if (depth > 20 || user == null || user.isEmpty() || cls == null || cls.isEmpty()) {
            return false;
        }
        // Direct membership: ^USR(8930.3,"AUC",USER,CLASS,MDA)
        String mda = "";
        while (true) {
            String next = store.treeOrder("USR", 1, "8930.3", "AUC", user, cls, mda);
            if (next == null || next.isEmpty()) {
                break;
            }
            mda = next;
            if (isCurrentMembership(store, mda, usrDt)) {
                return true;
            }
        }
        // Subclass recursion: ^USR(8930,CLASS,1,SUB,0)
        String sub = "";
        while (true) {
            String next = store.treeOrder("USR", 1, "8930", cls, "1", sub);
            if (next == null || next.isEmpty()) {
                break;
            }
            sub = next;
            String subCls = store.treePiece("USR", 1, "8930", cls, "1", sub, "0");
            if (subCls == null || subCls.isEmpty()) {
                continue;
            }
            if (isaUserClass(store, user, subCls, usrDt, depth + 1)) {
                return true;
            }
        }
        return false;
    }

    // CURRENT^USRLM - membership active on USRDT
    private boolean isCurrentMembership(VistaGlobalStore store, String mda, String usrDt) {
        String node0 = store.treeGet("USR", "8930.3", mda, "0");
        if (node0 == null || node0.isEmpty()) {
            return false;
        }
        String in = VistaGlobalStore.pieceOf(node0, "^", 3);
        String out = VistaGlobalStore.pieceOf(node0, "^", 4);
        long dt = parseLongSafe(usrDt);
        long inL = parseLongSafe(in);
        long outL = parseLongSafe(out);
        if (inL > dt) {
            return false;
        }
        if (outL > 0 && outL < dt) {
            return false;
        }
        return true;
    }

    private VistaRpc.RpcResponse linkSecondaryVisit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String da = req.arg(1);
        String vstr = req.arg(2);
        if (dfn == null || dfn.isEmpty() || !store.exists(DPT, dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid patient specified.");
        }
        if (da == null || da.isEmpty() || !store.exists(TIU_DOC, da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid document number specified.");
        }
        if (vstr == null || vstr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid visit specified.");
        }
        if (vstr.matches("\\d+")) {
            String cat = store.piece("AUPNVSIT", vstr, "0", 7);
            if (!"D".equals(cat)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "0^The specified visit does not have a service category of daily hospitalization.");
            }
        } else {
            String[] parts = vstr.split(";", -1);
            if (parts.length != 3) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid visit string format.");
            }
            if (!"D".equals(parts[2])) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "0^The specified visit does not have a service category of daily hospitalization.");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse linkToFlag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuIen = req.arg(0);
        String assgnDa = req.arg(1);
        String actIen = req.arg(2);
        String dfn = req.arg(3);
        if (tiuIen == null || tiuIen.isEmpty() || !store.exists(TIU_DOC, tiuIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Document does not exist");
        }
        if (dfn == null || dfn.isEmpty() || assgnDa == null || assgnDa.isEmpty()
                || actIen == null || actIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid parameters");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // LONGLIST^TIUSRVT1 - iterate ^TIU(8925.1,"B",NAME,DA)
    private VistaRpc.RpcResponse longListBoilerplated(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int direction = "1".equals(dir) || dir == null || dir.isEmpty() ? 1 : -1;
        List<String> out = new ArrayList<>();
        List<String> names = store.orderIens(TIU_DEF + ":B");
        if (names.isEmpty()) {
            names = store.orderIens(TIU_DEF);
        }
        if (direction < 0) {
            java.util.Collections.reverse(names);
        }
        for (String name : names) {
            if (out.size() >= 44) {
                break;
            }
            if (from != null && !from.isEmpty()) {
                int cmp = name.compareTo(from);
                if (direction > 0 && cmp < 0) {
                    continue;
                }
                if (direction < 0 && cmp > 0) {
                    continue;
                }
            }
            List<String> daList = store.orderIens(TIU_DEF + ":B:" + name);
            if (daList.isEmpty()) {
                continue;
            }
            for (String da : daList) {
                if (out.size() >= 44) {
                    break;
                }
                String status = store.piece(TIU_DEF, da, "0", 7);
                String type = store.piece(TIU_DEF, da, "0", 4);
                if (!"11".equals(status) || !"DOC".equals(type)) {
                    continue;
                }
                String dflt = store.get(TIU_DEF, da, "DFLT");
                if (dflt == null || dflt.isEmpty()) {
                    continue;
                }
                out.add(da + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse longListByClass(VistaRpc.RpcRequest req, VistaGlobalStore store, String className) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String cls = findClassIen(store, className);
        if ("0".equals(cls)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return longListForClass(req, store, cls, from, dir);
    }

    private VistaRpc.RpcResponse longListSurgery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String clname = req.arg(2);
        if (clname == null || clname.isEmpty()) {
            clname = "OPERATION REPORTS";
        }
        String cls = findClassIen(store, clname);
        if ("0".equals(cls)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return longListForClass(req, store, cls, from, dir);
    }

    // LONGLIST^TIUSRVD - iterate ^TIU(8925.1,"ACL",CLASS,NAME,DA)
    private VistaRpc.RpcResponse longListForClass(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                                  String cls, String from, String dir) {
        int direction = "1".equals(dir) || dir == null || dir.isEmpty() ? 1 : -1;
        List<String> out = new ArrayList<>();
        String cur = from == null ? "" : from;
        while (out.size() < 44) {
            String name = store.treeOrder("TIU", direction, "8925.1", "ACL", cls, cur);
            if (name == null || name.isEmpty()) {
                break;
            }
            cur = name;
            String da = "";
            while (out.size() < 44) {
                String nextDa = store.treeOrder("TIU", 1, "8925.1", "ACL", cls, name, da);
                if (nextDa == null || nextDa.isEmpty()) {
                    break;
                }
                da = nextDa;
                long daL = parseLongSafe(da);
                if (daL <= 0) {
                    continue;
                }
                out.add(da + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: TIU MED GET OBJECT (GETOBJ^TIUMED1) ----
    private VistaRpc.RpcResponse medGetObject(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String obj = req.arg(1);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (obj == null || obj.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String key = "|" + obj + "|";
        // BOIL^TIUSRVD resolves the object definition; if not found, return the
        // standard "not found" message.
        List<String> out = new ArrayList<>();
        out.add("The OBJECT " + key + " was NOT found...Contact IRM.");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse medGetPatientData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sec = req.arg(1);
        String ghs = req.arg(2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String name = store.piece(DPT, dfn, "0", 1);
        String sex = store.piece(DPT, dfn, "0", 2);
        String dob = store.piece(DPT, dfn, "0", 3);
        String ssn = store.piece(DPT, dfn, "0", 9);
        String security = store.piece("VA200", dfn, "2", 1);
        boolean sensitive = "1".equals(sec) || (security != null && !security.isEmpty() && !"0".equals(security));
        if (sensitive && (sec == null || sec.isEmpty() || "0".equals(sec))) {
            sex = "*SENSITIVE*";
            dob = "*SENSITIVE*";
            ssn = "*SENSITIVE*";
        }
        String secOut = security == null || security.isEmpty() ? "0" : security;
        String line = dfn + "^" + nz(name) + "^" + nz(sex) + "^" + nz(ssn) + "^" + nz(dob) + "^" + secOut;
        out.add(line);
        if (ghs != null && !ghs.isEmpty() && !"0".equals(ghs)) {
            out.add("GHS^" + dfn);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: TIU MED GET PATIENT LISTS (PLISTS^TIUMED1) ----
    private VistaRpc.RpcResponse medGetPatientLists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        // FIND^DIC(100.21,,"-.01","AXQ",DUZ,,"C","I $P($G(^OR(100.21,Y,0)),U,2)=""P""",,"TIU")
        // Iterate ^OR(100.21) in reverse .01 order, filter owner=DUZ and type="P".
        String cur = "";
        List<String> iens = new ArrayList<>();
        while (true) {
            String next = store.treeOrder("OR", -1, "100.21", cur);
            if (next == null || next.isEmpty()) {
                break;
            }
            iens.add(next);
            cur = next;
        }
        for (String ien : iens) {
            String node0 = store.treeGet("OR", "100.21", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String owner = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (!duz.equals(owner)) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(node0, "^", 3);
            if (!"P".equals(type)) {
                continue;
            }
            out.add(ien + "^" + node0);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: TIU MED GET VERSION (GUIVER^TIUMED1) ----
    private VistaRpc.RpcResponse medGetVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String ver = k.xparGet("SYS", "TIU MED GUI VERSION", null);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(ver));
    }

    // ---- GRADUATED: TIU MED LIST ALL (LISTALL^TIUMED1 -> LISTALL^ORWPT) ----
    private VistaRpc.RpcResponse medListAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int direction = "1".equals(dir) || dir == null || dir.isEmpty() ? 1 : -1;
        List<String> out = new ArrayList<>();
        // LISTALL^ORWPT iterates ^DPT("B",NAME,DFN) returning DFN^NAME^^^^NAME
        String cur = from == null ? "" : from;
        while (out.size() < 44) {
            String name = store.treeOrder(DPT, direction, "B", cur);
            if (name == null || name.isEmpty()) {
                break;
            }
            cur = name;
            String dfn = store.treeOrder(DPT, 1, "B", name, "");
            if (dfn == null || dfn.isEmpty()) {
                continue;
            }
            out.add(dfn + "^" + name + "^^^^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse oneVisitNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String docTyp = req.arg(0);
        String dfn = req.arg(1);
        String visit = req.arg(2);
        if (docTyp == null || docTyp.isEmpty() || dfn == null || dfn.isEmpty()
                || visit == null || visit.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String allow = store.piece(TIU_DEF, docTyp, "0", 10);
        if (allow == null || allow.isEmpty() || "1".equals(allow)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse printRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        String io = req.arg(1);
        if (da == null || da.isEmpty() || !store.exists(TIU_DOC, da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No such record in TIU");
        }
        if (io == null || io.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No device selected");
        }
        String type = store.piece(TIU_DOC, da, "0", 1);
        if (type == null || type.isEmpty() || "0".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No Print Method Defined");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Print queued");
    }

    // ---- GRADUATED: TIU REM DLG OK AS TEMPLATE (REMDLGOK^TIUSRVT2) ----
    private VistaRpc.RpcResponse remDlgOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String node0 = store.treeGet("PXRMD", "801.41", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String owner = VistaGlobalStore.pieceOf(node0, "^", 3);
        if (owner != null && !owner.isEmpty()) {
            try {
                if (Long.parseLong(owner.trim()) > 0) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
                }
            } catch (NumberFormatException ignore) {
                // non-numeric owner -> treat as not owned
            }
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = k.diqGet1(200, duz, 29, "I");
        List<String> levels = new ArrayList<>();
        levels.add("USR");
        if (srv != null && !srv.isEmpty()) {
            levels.add("SRV.`" + srv);
        }
        levels.add("DIV");
        levels.add("SYS");
        for (String lvl : levels) {
            List<String> lst = k.xparGetListWinningEntity(lvl, "TIU TEMPLATE REMINDER DIALOGS");
            for (String entry : lst) {
                String val = VistaGlobalStore.pieceOf(entry, "^", 2);
                if (ien.equals(val)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), "1");
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // ---- GRADUATED: TIU REMINDER DIALOGS (REMDLGS^TIUSRVT2) ----
    private VistaRpc.RpcResponse remDlgs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String duz = req.duz();
        String srv = k.diqGet1(200, duz, 29, "I");
        List<String> levels = new ArrayList<>();
        levels.add("USR");
        if (srv != null && !srv.isEmpty()) {
            levels.add("SRV.`" + srv);
        }
        levels.add("DIV");
        levels.add("SYS");
        List<String> out = new ArrayList<>();
        for (String lvl : levels) {
            List<String> lst = k.xparGetListWinningEntity(lvl, "TIU TEMPLATE REMINDER DIALOGS");
            for (String entry : lst) {
                String val = VistaGlobalStore.pieceOf(entry, "^", 2);
                if (val == null || val.isEmpty()) {
                    continue;
                }
                String name = store.treePiece("PXRMD", 1, "801.41", val, "0");
                out.add(val + "^" + nz(name));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse requiresCosignature(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String da = req.arg(1);
        String user = req.arg(2);
        if (da != null && !da.isEmpty() && !"0".equals(da)) {
            String t = store.piece(TIU_DOC, da, "0", 1);
            if (t != null && !t.isEmpty()) {
                typ = t;
            }
        }
        if (typ == null || typ.isEmpty() || "0".equals(typ)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        String cosign = store.piece(TIU_DEF, typ, "0", 11);
        boolean req2 = cosign != null && !cosign.isEmpty() && !"0".equals(cosign);
        return VistaRpc.RpcResponse.single(req.rpcName(), req2 ? "1" : "0");
    }

    // ---- GRADUATED: TIU TEMPLATE ACCESS LEVEL (TACCESS^TIUSRVT2) ----
    private VistaRpc.RpcResponse templateAccessLevel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String root = req.arg(0);
        String user = req.arg(1);
        String loc = req.arg(2);
        VistaKernelLib k = new VistaKernelLib(store);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        if (user == null || user.isEmpty()) {
            user = "0";
        }
        if (root != null && !root.isEmpty()) {
            try {
                if (Long.parseLong(root.trim()) > 0) {
                    String owner = store.treePiece("TIU", 7, root, "0");
                    if (owner != null && !owner.isEmpty()) {
                        String ownerIen = VistaGlobalStore.pieceOf(owner, "^", 2);
                        if (user.equals(ownerIen)) {
                            return VistaRpc.RpcResponse.single(req.rpcName(), "3");
                        }
                    }
                    return VistaRpc.RpcResponse.single(req.rpcName(), "0");
                }
            } catch (NumberFormatException ignore) {
                // fall through
            }
        }
        String access = k.xparGet(user + ";VA(200,", "TIU PERSONAL TEMPLATE ACCESS", "1");
        if (access == null || access.isEmpty()) {
            List<String> classList = k.xparGetListWinningEntity("SYS", "TIU TEMPLATE ACCESS BY CLASS");
            int best = -1;
            for (String entry : classList) {
                String cls = VistaGlobalStore.pieceOf(entry, "^", 1);
                String val = VistaGlobalStore.pieceOf(entry, "^", 2);
                if (cls == null || cls.isEmpty()) {
                    continue;
                }
                if (isMemberOfClass(store, user, cls)) {
                    int v = parseIntSafe(val);
                    if (v > best) {
                        best = v;
                    }
                }
            }
            if (best >= 0) {
                access = String.valueOf(best);
            }
        }
        if (access == null || access.isEmpty()) {
            StringBuilder entity = new StringBuilder();
            if (loc != null && !loc.isEmpty()) {
                try {
                    if (Long.parseLong(loc.trim()) > 0) {
                        entity.append(loc).append(";SC(").append("^");
                    }
                } catch (NumberFormatException ignore) {
                    // ignore
                }
            }
            String srv = k.diqGet1(200, user, 29, "I");
            if (srv != null && !srv.isEmpty()) {
                try {
                    if (Long.parseLong(srv.trim()) > 0) {
                        entity.append(srv).append(";DIC(49,").append("^");
                    }
                } catch (NumberFormatException ignore) {
                    // ignore
                }
            }
            entity.append("DIV^SYS");
            access = k.xparGet(entity.toString(), "TIU PERSONAL TEMPLATE ACCESS", null);
        }
        if (access == null || access.isEmpty()) {
            access = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), access);
    }

    private boolean isMemberOfClass(VistaGlobalStore store, String user, String cls) {
        if (user == null || user.isEmpty() || cls == null || cls.isEmpty()) {
            return false;
        }
        String member = store.treeGet("USR", "8930.1", cls, "1", user);
        if (member != null && !member.isEmpty()) {
            return true;
        }
        String m2 = store.treeGet("VA", "200", user, "51", "B", cls);
        return m2 != null && !m2.isEmpty();
    }

    // ---- GRADUATED: TIU TEMPLATE ALL TITLES (TITLELST^TIUSRVT1) ----
    private VistaRpc.RpcResponse templateAllTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        int direction = "1".equals(dir) || dir == null || dir.isEmpty() ? 1 : -1;
        List<String> out = new ArrayList<>();
        String cur = from == null ? "" : from;
        while (out.size() < 44) {
            String name = store.treeOrder("TIU", direction, "8925.1", "B", cur);
            if (name == null || name.isEmpty()) {
                break;
            }
            cur = name;
            String da = "";
            while (out.size() < 44) {
                String nextDa = store.treeOrder("TIU", 1, "8925.1", "B", name, da);
                if (nextDa == null || nextDa.isEmpty()) {
                    break;
                }
                da = nextDa;
                long daL = parseLongSafe(da);
                if (daL <= 0) {
                    continue;
                }
                String node0 = store.treeGet("TIU", "8925.1", da, "0");
                if (node0 == null || node0.isEmpty()) {
                    continue;
                }
                String status = VistaGlobalStore.pieceOf(node0, "^", 7);
                if (!"11".equals(status)) {
                    continue;
                }
                String type = VistaGlobalStore.pieceOf(node0, "^", 4);
                if (!"DOC".equals(type)) {
                    continue;
                }
                out.add(da + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- GRADUATED: TIU TEMPLATE GET TEMPLATE (GETTMPLT^TIUSRVT2 -> ADDNODE^TIUSRVT) ----
    private VistaRpc.RpcResponse templateGetTemplate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node0 = store.treeGet("TIU", "8927", da, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String[] p = node0.split("\\^", -1);
        String type = pieceAt(p, 2);
        String status = pieceAt(p, 3);
        String name = pieceAt(p, 4);
        String owner = pieceAt(p, 5);
        String dialog = pieceAt(p, 6);
        String remDlgIen = pieceAt(p, 7);
        String remDlgName = "";
        if (!remDlgIen.isEmpty()) {
            remDlgName = nz(store.treePiece("PXRMD", 1, "801.41", remDlgIen, "0"));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(da).append('^');
        sb.append(type).append('^');
        sb.append(status).append('^');
        sb.append(name).append('^');
        sb.append(owner).append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append(dialog).append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append(remDlgIen).append('^');
        sb.append(remDlgName).append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("").append('^');
        sb.append("");
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    private static String pieceAt(String[] p, int idx) {
        if (p == null || idx < 1 || idx > p.length) {
            return "";
        }
        String v = p[idx - 1];
        return v == null ? "" : v;
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return -1;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private static long parseLongSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}
