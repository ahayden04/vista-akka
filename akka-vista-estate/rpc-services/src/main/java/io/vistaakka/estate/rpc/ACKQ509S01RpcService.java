package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ACKQ509S01RpcService implements VistaRpcService {

    private static final String FILE = "ACK5098509";
    private static final String DPT = "DPT";

    @Override
    public String packagePrefix() {
        return "ACKQ";
    }

    @Override
    public int packageIen() {
        return 509;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("ACKQAUD1", "ACKQAUD2", "ACKQAUD4", "ACKQROES", "ACKQROESD");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ACKQAUD1" -> aud1(req, store);
            case "ACKQAUD2" -> aud2(req, store);
            case "ACKQAUD4" -> aud4(req, store);
            case "ACKQROES" -> roes(req, store);
            case "ACKQROESD" -> roesd(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: ACKQAUD1 - get audiogram data for selected entry
    private VistaRpc.RpcResponse aud1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ien = req.arg(1);
        List<String> out = new ArrayList<>();
        for (int i = 0; i <= 33; i++) {
            out.add("");
        }
        if (!store.exists(FILE, "0")) {
            out.set(0, "**ERROR** QUASAR file 509850.9 (Audiometric Exam Data file) is not available");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (dfn == null || dfn.isEmpty()) {
            out.set(0, "**ERROR** Must have a DFN for Display ");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String name = store.piece(DPT, dfn, "0", 1);
        if (name == null || name.isEmpty()) {
            out.set(0, "**ERROR** patient not in audiogram file");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String targetIen = ien;
        if (targetIen == null || targetIen.isEmpty()) {
            targetIen = lastIenForDfn(store, dfn);
        }
        if (targetIen == null || targetIen.isEmpty()) {
            out.set(0, "**ERROR** No current audiograms for patient in file");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String node0 = store.get(FILE, targetIen, "0");
        if (node0 == null || node0.isEmpty()) {
            out.set(0, "**ERROR** No current audiograms for patient in file");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String dateSeen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String tester = VistaGlobalStore.pieceOf(node0, "^", 3);
        out.set(0, "1");
        out.set(1, targetIen + "^" + name + "^" + dateSeen + "^" + (tester.isEmpty() ? "Unknown" : tester));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 2: ACKQAUD2 - get data values for a specific audiogram
    private VistaRpc.RpcResponse aud2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String dfn = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("0");
        for (int i = 2; i <= 25; i++) {
            out.add("");
        }
        if (ien == null || ien.isEmpty()) {
            out.set(0, "***URGENT ERROR*** File error - missing IEN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String node0 = store.get(FILE, ien, "0");
        if (node0 == null || node0.isEmpty()) {
            out.set(0, "***URGENT ERROR*** File error - record not found: " + ien);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String recDfn = VistaGlobalStore.pieceOf(node0, "^", 2);
        if (dfn != null && !dfn.isEmpty() && !dfn.equals(recDfn)) {
            out.set(0, "***URGENT ERROR*** File error - wrong DFN in xref DFN or record: " + dfn);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String name = store.piece(DPT, recDfn, "0", 1);
        String dateSeen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String tester = VistaGlobalStore.pieceOf(node0, "^", 3);
        out.set(0, "1");
        out.set(1, ien + "^" + name + "^" + dateSeen + "^" + (tester.isEmpty() ? "Unknown" : tester));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 3: ACKQAUD4 - count of audiograms for DFN, list IENs
    private VistaRpc.RpcResponse aud4(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            out.add("0^");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String name = store.piece(DPT, dfn, "0", 1);
        List<String> iens = new ArrayList<>();
        for (String ien : store.orderIens(FILE)) {
            String recDfn = store.piece(FILE, ien, "0", 2);
            if (dfn.equals(recDfn)) {
                iens.add(ien);
            }
        }
        out.add(iens.size() + "^" + (name == null ? "" : name));
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 4: ACKQROES - send signed audiogram data to DDC
    private VistaRpc.RpcResponse roes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ien = req.arg(1);
        String staNum = req.arg(2);
        String usrNam = req.arg(3);
        String usrSer = req.arg(4);
        if (!store.exists(FILE, "0")) {
            return VistaRpc.RpcResponse.single(rpc, "1^File 509850.9 not available");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "2^DFN required");
        }
        String name = store.piece(DPT, dfn, "0", 1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "2^Patient not found");
        }
        String targetIen = ien;
        if (targetIen == null || targetIen.isEmpty()) {
            targetIen = lastIenForDfn(store, dfn);
        }
        if (targetIen == null || targetIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "8^No audiogram record found");
        }
        String node0 = store.get(FILE, targetIen, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "8^Audiogram record not found");
        }
        String recDfn = VistaGlobalStore.pieceOf(node0, "^", 2);
        if (!dfn.equals(recDfn)) {
            return VistaRpc.RpcResponse.single(rpc, "9^DFN mismatch on record");
        }
        String ssn = store.piece(DPT, dfn, "0", 9);
        String dateSeen = VistaGlobalStore.pieceOf(node0, "^", 1);
        String tester = VistaGlobalStore.pieceOf(node0, "^", 3);
        List<String> out = new ArrayList<>();
        out.add("BGN^" + targetIen + "^" + name + "^" + (ssn == null ? "" : ssn)
                + "^^^^^^^^^^^" + dateSeen + "^" + (tester == null ? "" : tester));
        out.add("DDCINFO^" + nz(staNum) + "^" + nz(usrNam) + "^" + nz(usrSer) + "^");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 5: ACKQROESD - send deletion of audiogram to DDC
    private VistaRpc.RpcResponse roesd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ien = req.arg(1);
        String staNum = req.arg(2);
        String usrNam = req.arg(3);
        String usrSer = req.arg(4);
        if (!store.exists(FILE, "0")) {
            return VistaRpc.RpcResponse.single(rpc, "1^File 509850.9 not available");
        }
        if (ien != null && !ien.isEmpty() && store.exists(FILE, ien)) {
            return VistaRpc.RpcResponse.single(rpc, "10^Local IEN not deleted");
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "2^DFN required");
        }
        String name = store.piece(DPT, dfn, "0", 1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "2^Patient not found");
        }
        String ssn = store.piece(DPT, dfn, "0", 9);
        List<String> out = new ArrayList<>();
        out.add("BGN^" + nz(ien) + "^" + name + "^" + (ssn == null ? "" : ssn)
                + "^^^^^^^^^^^" + "^D");
        out.add("DDCINFO^" + nz(staNum) + "^" + nz(usrNam) + "^" + nz(usrSer) + "^"
                + nz(ien) + "^" + (ssn == null ? "" : ssn) + "^^^");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String lastIenForDfn(VistaGlobalStore store, String dfn) {
        String last = null;
        for (String ien : store.orderIens(FILE)) {
            String recDfn = store.piece(FILE, ien, "0", 2);
            if (dfn.equals(recDfn)) {
                last = ien;
            }
        }
        return last;
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}