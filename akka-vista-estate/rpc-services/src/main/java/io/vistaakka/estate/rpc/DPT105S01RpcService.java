package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DPT105S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DPT";
    }

    @Override
    public int packageIen() {
        return 105;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DG CHK BS5 XREF ARRAY",
                "DG CHK BS5 XREF Y/N",
                "DG CHK MEANS TEST DIV DISPLAY",
                "DG CHK PAT MEANS TEST REQUIRED",
                "DG CHK PAT/DIV MEANS TEST",
                "DG VIC PATIENT LOOKUP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DG CHK BS5 XREF ARRAY" -> bs5Array(req, store);
            case "DG CHK BS5 XREF Y/N" -> bs5Yn(req, store);
            case "DG CHK MEANS TEST DIV DISPLAY" -> mtDivDisplay(req, store);
            case "DG CHK PAT MEANS TEST REQUIRED" -> mtRequired(req, store);
            case "DG CHK PAT/DIV MEANS TEST" -> mtPatDiv(req, store);
            case "DG VIC PATIENT LOOKUP" -> vicLookup(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // RPC 1: DG CHK BS5 XREF ARRAY
    private VistaRpc.RpcResponse bs5Array(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String zero = store.get("DPT", dfn, "0");
        if (zero == null || zero.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(zero, "^", 9);
        String last = VistaGlobalStore.pieceOf(name, ",", 1);
        String ssnTail = ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn;
        String bs5 = name + ssnTail;
        List<String> matches = new ArrayList<>();
        List<String> iens = store.orderIens("DPT");
        for (String ien : iens) {
            if (ien == null || ien.equals(dfn)) {
                continue;
            }
            String z = store.get("DPT", ien, "0");
            if (z == null || z.isEmpty()) {
                continue;
            }
            String n = VistaGlobalStore.pieceOf(z, "^", 1);
            String l = VistaGlobalStore.pieceOf(n, ",", 1);
            if (!l.equals(last)) {
                continue;
            }
            String s = VistaGlobalStore.pieceOf(z, "^", 9);
            String st = s.length() >= 4 ? s.substring(s.length() - 4) : s;
            if (!(n + st).equals(bs5)) {
                continue;
            }
            matches.add(ien);
        }
        if (matches.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1");
        out.add("0^There is more than one patient whose last name is " + last);
        out.add("0^and whose social security number ends with " + ssnTail);
        for (String ien : matches) {
            String z = store.get("DPT", ien, "0");
            String n = VistaGlobalStore.pieceOf(z, "^", 1);
            String dob = VistaGlobalStore.pieceOf(z, "^", 3);
            String s = VistaGlobalStore.pieceOf(z, "^", 9);
            out.add("1^" + ien + "^" + n + "^" + VistaGlobalStore.formatFmDate(dob) + "^" + s);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 2: DG CHK BS5 XREF Y/N
    private VistaRpc.RpcResponse bs5Yn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String zero = store.get("DPT", dfn, "0");
        if (zero == null || zero.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(zero, "^", 9);
        String last = VistaGlobalStore.pieceOf(name, ",", 1);
        String ssnTail = ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn;
        String bs5 = name + ssnTail;
        boolean found = false;
        for (String ien : store.orderIens("DPT")) {
            if (ien == null || ien.equals(dfn)) {
                continue;
            }
            String z = store.get("DPT", ien, "0");
            if (z == null || z.isEmpty()) {
                continue;
            }
            String n = VistaGlobalStore.pieceOf(z, "^", 1);
            String l = VistaGlobalStore.pieceOf(n, ",", 1);
            if (!l.equals(last)) {
                continue;
            }
            String s = VistaGlobalStore.pieceOf(z, "^", 9);
            String st = s.length() >= 4 ? s.substring(s.length() - 4) : s;
            if ((n + st).equals(bs5)) {
                found = true;
                break;
            }
        }
        if (!found) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1");
        out.add("There is more than one patient whose last name is " + last);
        out.add("and whose social security number ends with " + ssnTail);
        out.add("Are you sure you wish to continue?");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 3: DG CHK MEANS TEST DIV DISPLAY
    private VistaRpc.RpcResponse mtDivDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz2 = req.arg(0);
        List<String> out = new ArrayList<>();
        if (duz2 == null || duz2.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String div = findDivision(store, duz2);
        if (div == null) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("0");
        String mt = store.get("DIC4", div, "MT");
        if (mt != null && "Y".equals(VistaGlobalStore.pieceOf(mt, "^", 3))) {
            out.set(0, "1");
            out.add("MEANS TEST REQUIRED");
            out.add(VistaGlobalStore.pieceOf(mt, "^", 2));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 4: DG CHK PAT MEANS TEST REQUIRED
    // MUMPS: S DGMTLST=$$CMTS^DGMTU(DFN) ; I $P(DGMTLST,U,4)'="R" Q ; S GUIDATA=1
    // CMTS^DGMTU returns MT IEN^Date of Test^Status Name^Status Code^Source of Test.
    // The status code (piece 4) is derived from the primary means test in the
    // ANNUAL MEANS TEST file (#408.31), field .03 (STATUS), for the patient's
    // current means test IEN. CHKPT^DGMTU4 cross-checks ^DPT(DFN,.14) against
    // ^DGMT(408.31,DGMTI,0) piece 3.
    private VistaRpc.RpcResponse mtRequired(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String status = currentMtStatusCode(store, dfn);
        return VistaRpc.RpcResponse.single(rpc, "R".equals(status) ? "1" : "0");
    }

    // RPC 5: DG CHK PAT/DIV MEANS TEST
    private VistaRpc.RpcResponse mtPatDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String duz2 = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty() || duz2 == null || duz2.isEmpty()) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String div = findDivision(store, duz2);
        if (div == null) {
            out.add("-1");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("0");
        String status = currentMtStatusCode(store, dfn);
        if (!"R".equals(status)) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String divMt = store.get("DIC4", div, "MT");
        if (divMt != null && "Y".equals(VistaGlobalStore.pieceOf(divMt, "^", 3))) {
            out.set(0, "1");
            out.add("MEANS TEST REQUIRED");
            out.add(VistaGlobalStore.pieceOf(divMt, "^", 2));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 6: DG VIC PATIENT LOOKUP
    private VistaRpc.RpcResponse vicLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dptx = req.arg(0);
        if (dptx == null || dptx.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String x = dptx.toUpperCase();
        String ssn = null;
        if (x.startsWith("%")) {
            if (!x.contains("?")) {
                return VistaRpc.RpcResponse.single(rpc, "-1");
            }
            if (x.length() >= 10) {
                ssn = x.substring(1, 10);
            }
        } else if (x.length() == 9 && x.chars().allMatch(Character::isDigit)) {
            ssn = x;
        } else if (x.length() >= 18) {
            ssn = x.substring(9, 15);
        }
        if (ssn == null || ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String tail = ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn;
        for (String ien : store.orderIens("DPT")) {
            if (ien == null) {
                continue;
            }
            String z = store.get("DPT", ien, "0");
            if (z == null || z.isEmpty()) {
                continue;
            }
            String s = VistaGlobalStore.pieceOf(z, "^", 9);
            if (s == null || s.isEmpty()) {
                continue;
            }
            String st = s.length() >= 4 ? s.substring(s.length() - 4) : s;
            if (st.equals(tail)) {
                return VistaRpc.RpcResponse.single(rpc, ien);
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "-1");
    }

    // Derive the current means test status code for a patient.
    // Mirrors CMTS^DGMTU -> LST^DGMTU -> CHKPT^DGMTU4:
    //   - CHKPT reads ^DPT(DFN,.14) (current MT status) and the primary MT in
    //     ^DGMT(408.31,DGMTI,0) piece 3, syncing .14 to the 408.31 value.
    //   - LST returns the most current MT record; its status code is piece 4.
    // We resolve the current MT IEN from ^DPT(DFN,"MT") (the pointer stored by
    // the means test package) and read the status from ^DGMT(408.31,IEN,0) p3.
    private String currentMtStatusCode(VistaGlobalStore store, String dfn) {
        // Current MT status stored on the patient record (.14)
        String patMt = store.get("DPT", dfn, ".14");
        String patStatus = patMt == null ? "" : VistaGlobalStore.pieceOf(patMt, "^", 1);

        // Resolve the current means test IEN. The patient's "MT" node holds the
        // pointer to the current annual means test (408.31).
        String mtNode = store.get("DPT", dfn, "MT");
        String mtIen = null;
        if (mtNode != null && !mtNode.isEmpty()) {
            mtIen = VistaGlobalStore.pieceOf(mtNode, "^", 1);
            if (mtIen != null) {
                mtIen = mtIen.trim();
            }
        }

        String status408 = null;
        if (mtIen != null && !mtIen.isEmpty()) {
            String mt0 = store.get("DGMT40831", mtIen, "0");
            if (mt0 != null && !mt0.isEmpty()) {
                status408 = VistaGlobalStore.pieceOf(mt0, "^", 3);
            }
        }

        // CHKPT syncs .14 to the 408.31 status when they differ; prefer 408.31.
        if (status408 != null && !status408.isEmpty()) {
            return status408;
        }
        if (patStatus != null && !patStatus.isEmpty()) {
            return patStatus;
        }
        return "";
    }

    private String findDivision(VistaGlobalStore store, String duz2) {
        for (String ien : store.orderIens("DIC4")) {
            if (ien == null) {
                continue;
            }
            String ad = store.get("DIC4", ien, "AD");
            if (ad == null) {
                continue;
            }
            String first = VistaGlobalStore.pieceOf(ad, "^", 1);
            if (duz2.equals(first)) {
                return ien;
            }
        }
        return null;
    }
}