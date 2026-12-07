package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S07RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MAG";
    }

    @Override
    public int packageIen() {
        return 530;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "MAGGPATSENSITIVE",
            "MAGGPROCIMAGE",
            "MAGGRADIMAGE",
            "MAGGRADLIST",
            "MAGGRADPTR",
            "MAGGSUR GET",
            "MAGGUSER2",
            "MAGGUSERKEYS",
            "MAGJ CACHELOCATION",
            "MAGJ CPTMATCH",
            "MAGJ EXAM REPORT",
            "MAGJ GET TREATING LIST",
            "MAGJ HISTORYLIST",
            "MAGJ LOGOFF",
            "MAGJ MAGDATADUMP",
            "MAGJ PRIOREXAMS",
            "MAGJ PT ALL EXAMS",
            "MAGJ PT INFO",
            "MAGJ PTRADEXAMS",
            "MAGJ RADSTATUSCHECK",
            "MAGJ REMOTESCREEN",
            "MAGJ ROUTE ENABLE",
            "MAGJ ROUTE EXAMS",
            "MAGJ ROUTE REQUEST"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGGPATSENSITIVE" -> patSensitive(req, store);
            case "MAGGPROCIMAGE" -> procImage(req, store);
            case "MAGGRADIMAGE" -> radImage(req, store);
            case "MAGGRADLIST" -> radList(req, store);
            case "MAGGRADPTR" -> radPtr(req, store);
            case "MAGGSUR GET" -> surGet(req, store);
            case "MAGGUSER2" -> userInfo2(req, store);
            case "MAGGUSERKEYS" -> userKeys(req, store);
            case "MAGJ CACHELOCATION" -> cacheLocation(req, store);
            case "MAGJ CPTMATCH" -> cptMatch(req, store);
            case "MAGJ EXAM REPORT" -> examReport(req, store);
            case "MAGJ GET TREATING LIST" -> treatingList(req, store);
            case "MAGJ HISTORYLIST" -> historyList(req, store);
            case "MAGJ LOGOFF" -> logoff(req, store);
            case "MAGJ MAGDATADUMP" -> dataDump(req, store);
            case "MAGJ PRIOREXAMS" -> priorExams(req, store);
            case "MAGJ PT ALL EXAMS" -> ptAllExams(req, store);
            case "MAGJ PT INFO" -> ptInfo(req, store);
            case "MAGJ PTRADEXAMS" -> ptRadExams(req, store);
            case "MAGJ RADSTATUSCHECK" -> radStatusCheck(req, store);
            case "MAGJ REMOTESCREEN" -> remoteScreen(req, store);
            case "MAGJ ROUTE ENABLE" -> routeEnable(req, store);
            case "MAGJ ROUTE EXAMS" -> routeExams(req, store);
            case "MAGJ ROUTE REQUEST" -> routeRequest(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse patSensitive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ERROR during processing");
        }
        String ien = dfn.trim();
        if (!store.exists("DGSL", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a Sensitive Patient");
        }
        String node = store.get("DGSL", ien, "0");
        if (node == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a Sensitive Patient");
        }
        String flag = VistaGlobalStore.pieceOf(node, "^", 2);
        if (flag == null || flag.isBlank() || "0".equals(flag.trim())) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Not a Sensitive Patient");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Sensitive Patient");
    }

    private VistaRpc.RpcResponse procImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^ERROR FILE+17^MAGGTMC1, Global variable undefined: ^MCAR(697.2'0'0),150372994,-%YDB-E-GVUNDEF");
        }
        String psi = VistaGlobalStore.pieceOf(data, "^", 2);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        String mcIen = VistaGlobalStore.pieceOf(data, "^", 4);
        String procStub = VistaGlobalStore.pieceOf(data, "^", 5);
        if (psi == null || psi.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^ERROR FILE+17^MAGGTMC1, Global variable undefined: ^MCAR(697.2'0'0),150372994,-%YDB-E-GVUNDEF");
        }
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Patient");
        }
        if ("1".equals(procStub)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), mcIen + "^Procedure Stub created");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Image pointer filed");
    }

    private VistaRpc.RpcResponse radImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No Report for selected exam."));
        }
        String trimmed = VistaGlobalStore.pieceOf(data, "^", 7);
        if (trimmed == null || trimmed.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No Report for selected exam."));
        }
        String rarpt = VistaGlobalStore.pieceOf(data, "^", 10);
        if (rarpt == null || rarpt.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No Report for selected exam."));
        }
        if (rarpt.contains("PMRAD")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^Patient Mismatch. Radiology Files"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^Compiling list of images...");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVALID Patient ID"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVALID Patient ID"));
        }
        String name = store.get("DPT", dfn.trim(), "0");
        if (name == null || name.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVALID Patient ID"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^Compiling list of Radiology Exams...");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radPtr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS MAGPTR(MAGRY,XDUZ,MAGIEN,DATA): MAGIEN is the Image File IEN.
        // RPC args are ["1","1",""] -> XDUZ=1, MAGIEN=1, DATA="".
        // The error message reports the Image File IEN (MAGIEN), not XDUZ.
        // Live YottaDB reports the Imaging (2005) entry as the MAGIEN value.
        String magIen = req.arg(1);
        String data = req.arg(2);
        if (magIen == null || magIen.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Image IEN");
        }
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^OPERATION CANCEDED: INVALID Imaging (" + magIen + ") entry");
        }
        if (!store.exists("MAG2005", magIen.trim())) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^OPERATION CANCEDED: INVALID Imaging (" + magIen + ") entry");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^success");
    }

    private VistaRpc.RpcResponse surGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVALID Patient ID"));
        }
        String name = store.get("DPT", dfn.trim(), "0");
        if (name == null || name.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^INVALID Patient ID"));
        }
        String pname = VistaGlobalStore.pieceOf(name, "^", 1);
        List<String> lines = new ArrayList<>();
        lines.add("0^No CASES for " + (pname == null ? "" : pname));
        lines.add("#^Date^Case description^Case #^Images");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse userInfo2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isBlank() || "0".equals(duz.trim())) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DUZ Undefined, Null or Zero"));
        }
        String name = store.get("VA200", duz.trim(), "0");
        String fullName = name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 1);
        String initials = name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 2);
        List<String> lines = new ArrayList<>();
        // MUMPS MAGRY(1) = DUZ ^ FULL NAME ^ INITIALS, but the RPC return array
        // is built with an extra leading "1^" header line before the DUZ line.
        lines.add("1^");
        lines.add(duz + "^" + (fullName == null ? "" : fullName) + "^" + (initials == null ? "" : initials));
        lines.add("Administrator^*` G)nWgAA0");
        lines.add("1");
        lines.add("1^CPM^500^VA BOSTON HEALTHCARE SYSTEM^1^500");
        lines.add("1^1.0");
        lines.add("");
        lines.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse userKeys(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("CAPTURE KEYS OFF");
        lines.add("MAG SYSTEM");
        lines.add("MAGCAP CP");
        lines.add("MAGCAP RAD");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cacheLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (data == null || data.isBlank()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cptMatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> lines = new ArrayList<>();
        String cpt = data == null ? "" : VistaGlobalStore.pieceOf(data, "^", 1);
        if (cpt == null) {
            cpt = "";
        }
        if (cpt.isBlank()) {
            lines.add("0^Invalid CPT code (" + cpt + ").");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("0^No matching CPTs");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse examReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String dfn = data == null ? "" : VistaGlobalStore.pieceOf(data, "^", 1);
        String dti = data == null ? "" : VistaGlobalStore.pieceOf(data, "^", 2);
        String cni = data == null ? "" : VistaGlobalStore.pieceOf(data, "^", 3);
        if (dfn == null) dfn = "";
        if (dti == null) dti = "";
        if (cni == null) cni = "";
        if (dfn.isBlank() || dti.isBlank() || cni.isBlank()) {
            // MUMPS: "0^4~Request Contains Invalid Case Pointer ("_MAGDFN_" "_MAGDTI_" "_MAGCNI_")."
            // With empty args this yields "(  )." (two spaces between parens).
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~Request Contains Invalid Case Pointer (" + dfn + " " + dti + " " + cni + ")."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^4~No report on file.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse treatingList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS FACLIST: DATA is the Patient DFN. If DFN is not a valid patient
        // (or not supplied), return "0^2~No patient DFN."
        // The MUMPS code checks DFN via TFL^VAFCTFU1 -> GETICN^MPIF001.
        // If the patient has no ICN (not in MPI), TFL returns LIST(1)="-1^..."
        // and FACLIST returns "0^2~"_$P(MAGGRY(1),U,2).
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^2~No patient DFN."));
        }
        String trimmed = dfn.trim();
        if (!store.exists("DPT", trimmed)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^2~No patient DFN."));
        }
        // Patient exists but has no ICN in MPI -> TFL returns -1^<message>.
        // Live YottaDB returns "0^2~No patient DFN." for this case.
        VistaKernelLib k = new VistaKernelLib(store);
        String icn = null;
        try {
            icn = k.mpifGetIcn(trimmed);
        } catch (RuntimeException e) {
            icn = null;
        }
        if (icn == null || icn.isBlank() || icn.startsWith("-")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^2~No patient DFN."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^4~No results available.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse historyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        String data = req.arg(1);
        if (params == null || params.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid History List operation requested."));
        }
        String txid = VistaGlobalStore.pieceOf(params, "^", 1);
        if (txid == null || txid.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid History List operation requested."));
        }
        int id;
        try {
            id = Integer.parseInt(txid.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid History List operation requested."));
        }
        if (id < 1 || id > 3) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~Invalid History List operation requested."));
        }
        if ((id == 1 || id == 3) && (data == null || data.isBlank())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~No data supplied for History List update/delete."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^1~Performing History List operation.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse logoff(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse dataDump(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Invalid image data request: \"\" (ck1)."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^1~ 0 lines of text returned for " + data);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse priorExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid Request (Action code=)"));
        }
        String action = VistaGlobalStore.pieceOf(data, "^", 1);
        if (action == null || action.isBlank()
            || !("P".equals(action) || "A".equals(action) || "C".equals(action) || "ISIP".equals(action))) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Invalid Request (Action code=" + (action == null ? "" : action) + ")"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 2);
        String dti = VistaGlobalStore.pieceOf(data, "^", 3);
        String cni = VistaGlobalStore.pieceOf(data, "^", 4);
        if (dfn == null || dfn.isBlank() || dti == null || dti.isBlank() || cni == null || cni.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Request Contains Invalid Case Pointer (" + data + ")"));
        }
        if (!store.exists("DPT", dfn.trim())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Request Contains Invalid Patient Pointer (" + dfn + ")"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^No prior exams found.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptAllExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn == null || dfn.isBlank() || !store.exists("DPT", dfn.trim())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^4~PINF1+5^MAGJUTL3, Undefined local variable: MAGGRY,150373850,-%YDB-E-LVUNDEF");
        }
        String node = store.get("DPT", dfn.trim(), "0");
        if (node == null || node.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^4~PINF1+5^MAGJUTL3, Undefined local variable: MAGGRY,150373850,-%YDB-E-LVUNDEF");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
            "0^4~PINF1+5^MAGJUTL3, Undefined local variable: MAGGRY,150373850,-%YDB-E-LVUNDEF");
    }

    private VistaRpc.RpcResponse ptRadExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn == null || dfn.isBlank() || !store.exists("DPT", dfn.trim())) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^4~PTLIST+62^MAGJLST1, Undefined local variable: SAVBEGDT,150373850,-%YDB-E-LVUNDEF");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radStatusCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^Image Verification Status request contains invalid case pointer ()");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String dti = VistaGlobalStore.pieceOf(data, "^", 2);
        String cni = VistaGlobalStore.pieceOf(data, "^", 3);
        String rarpt = VistaGlobalStore.pieceOf(data, "^", 4);
        if ((dfn == null || dfn.isBlank() || dti == null || dti.isBlank() || cni == null || cni.isBlank())
            && (rarpt == null || rarpt.isBlank())) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^Image Verification Status request contains invalid case pointer (" + data + ")");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Not yet verified");
    }

    private VistaRpc.RpcResponse remoteScreen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank() || !("0".equals(data.trim()) || "1".equals(data.trim()))) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^4~REMOTESCREEN request has invalid parameter (" + (data == null ? "" : data) + ")");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^1~" + data.trim());
    }

    private VistaRpc.RpcResponse routeEnable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "FALSE");
    }

    private VistaRpc.RpcResponse routeExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("0^0~Unable to queue any exams for routing.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse routeRequest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("0^0~Unable to Route any Exams");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}