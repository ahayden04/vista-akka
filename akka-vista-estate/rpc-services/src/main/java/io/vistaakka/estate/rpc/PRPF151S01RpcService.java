package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * PRPF (INTEGRATED PATIENT FUNDS) RPC service.
 * Package IEN 151 in ^DIC(9.4).
 *
 * RPCs:
 *   PRPF DATABASE EXTR  - RPC^PRPFMR1 - data migration extract
 *   PRPF DATABASE DIAG  - RPC^PRPFDR3 - data migration diagnostics
 */
public final class PRPF151S01RpcService implements VistaRpcService {

    private static final String GLOBAL_PRPF = "PRPF470";
    private static final String GLOBAL_DPT = "DPT";
    private static final String GLOBAL_VA200 = "VA200";

    @Override
    public String packagePrefix() {
        return "PRPF";
    }

    @Override
    public int packageIen() {
        return 151;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "PRPF DATABASE EXTR",
                "PRPF DATABASE DIAG"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PRPF DATABASE EXTR" -> databaseExtract(req, store);
            case "PRPF DATABASE DIAG" -> databaseDiag(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by PRPF151S01RpcService");
        };
    }

    // ------------------------------------------------------------------
    // RPC 1: PRPF DATABASE EXTR  (RPC^PRPFMR1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse databaseExtract(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String param1 = req.arg(0);

        int seg = parseIntSafe(param1, 0);
        // If a segment > 1 is requested, the original routine delegates to SENDSEG.
        // We only emit the first segment (segment 1) here.
        if (seg > 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }

        VistaKernelLib k = new VistaKernelLib(store);
        String site = resolveSite(store, k);
        List<String> out = new ArrayList<>();

        // Header record: SITE ^ 500 ^ (VER#5.0) RUN-DATE@TIME=... ^ ^ ^ 0 ^ A1 ^ CNTPREC ^ CNTTOT ^ $J
        // CNTPREC = number of records processed; CNTTOT = total records (same here).
        List<String> iens = store.orderIens(GLOBAL_PRPF);
        int cntPrec = 0;
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                cntPrec++;
            }
        }
        int cntTot = cntPrec;

        String runDate = formatRunDate();
        String header = site + "^500^(VER#5.0) RUN-DATE@TIME=" + runDate
                + "^^^0^A1^" + cntPrec + "^" + cntTot + "^" + processId();
        out.add(header);

        if (iens != null) {
            int segCounter = 0;
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get(GLOBAL_PRPF, ien, "0");
                String node1 = store.get(GLOBAL_PRPF, ien, "1");
                String node2 = store.get(GLOBAL_PRPF, ien, "2");

                // D1 record (node 0) - COMPU + NODE0
                if (node0 != null && !node0.isEmpty()) {
                    segCounter++;
                    String d1 = buildD1(store, k, ien, node0);
                    out.add(site + "^500^" + ien + "^^^" + segCounter + "^D1^" + d1);
                }
                // D2 record (node 1) - NODE1
                if (node1 != null && !node1.isEmpty()) {
                    segCounter++;
                    out.add(site + "^500^" + ien + "^^^" + segCounter + "^D2^" + node1);
                }
                // B1 record (node 2) - NODE2
                if (node2 != null && !node2.isEmpty()) {
                    segCounter++;
                    out.add(site + "^500^" + ien + "^^^" + segCounter + "^B1^" + node2);
                }
            }
        }

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    /**
     * Build the D1 segment payload from COMPU^PRPFMR1 logic.
     * COMPU computes PFNAME, PFSSN, PFDOB, PFWARD, PFCLAIM, PFADDR1..3, PFCITY, PFSTATE
     * from ^DPT(PRPFHLD1,...). NODE0 then emits these pieces.
     */
    private String buildD1(VistaGlobalStore store, VistaKernelLib k, String ien, String node0) {
        String dpt0 = store.get(GLOBAL_DPT, ien, "0");
        String dpt01 = store.get(GLOBAL_DPT, ien, ".1");
        String dpt031 = store.get(GLOBAL_DPT, ien, ".31");
        String dpt011 = store.get(GLOBAL_DPT, ien, ".11");

        String pfName = VistaGlobalStore.pieceOf(dpt0, "^", 1);
        String pfSsn = VistaGlobalStore.pieceOf(dpt0, "^", 9);
        if (pfName == null) {
            pfName = "";
        }
        if (pfSsn == null) {
            pfSsn = "";
        }
        if (pfName.isEmpty() && !pfSsn.isEmpty()) {
            pfName = "NAME-MISSING-SSN#" + pfSsn;
        }
        if (pfName.isEmpty() && pfSsn.isEmpty()) {
            pfName = "NAME-MISSING-NO-SSN-IEN#" + ien;
        }
        pfSsn = VistaGlobalStore.pieceOf(dpt0, "^", 9);
        if (pfSsn == null) {
            pfSsn = "";
        }
        String pfDob = VistaGlobalStore.pieceOf(dpt0, "^", 3);
        String pfWard = VistaGlobalStore.pieceOf(dpt01, "^", 1);
        String pfClaim = VistaGlobalStore.pieceOf(dpt031, "^", 3);
        String pfAddr1 = VistaGlobalStore.pieceOf(dpt011, "^", 1);
        String pfAddr2 = VistaGlobalStore.pieceOf(dpt011, "^", 2);
        String pfAddr3 = VistaGlobalStore.pieceOf(dpt011, "^", 3);
        String pfCity = VistaGlobalStore.pieceOf(dpt011, "^", 4);
        String pfState = VistaGlobalStore.pieceOf(dpt011, "^", 5);

        // NODE0 emits: PFNAME ^ PFSSN ^ PFDOB ^ PFWARD ^ PFCLAIM ^ PFADDR1 ^ PFADDR2 ^ PFADDR3 ^ PFCITY ^ PFSTATE
        // The observed D1 line: NAME-MISSING-NO-SSN-IEN#1^^^^^^^^^^^^500
        // i.e. name then many empty pieces then trailing 500 (the IEN).
        StringBuilder sb = new StringBuilder();
        sb.append(nz(pfName)).append('^');
        sb.append(nz(pfSsn)).append('^');
        sb.append(nz(pfDob)).append('^');
        sb.append(nz(pfWard)).append('^');
        sb.append(nz(pfClaim)).append('^');
        sb.append(nz(pfAddr1)).append('^');
        sb.append(nz(pfAddr2)).append('^');
        sb.append(nz(pfAddr3)).append('^');
        sb.append(nz(pfCity)).append('^');
        sb.append(nz(pfState)).append('^');
        sb.append('^');
        sb.append('^');
        sb.append('^');
        sb.append('^');
        sb.append(ien);
        return sb.toString();
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // ------------------------------------------------------------------
    // RPC 2: PRPF DATABASE DIAG  (RPC^PRPFDR3)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse databaseDiag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String param1 = req.arg(0);

        int seg = parseIntSafe(param1, 0);
        if (seg > 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }

        VistaKernelLib k = new VistaKernelLib(store);
        String site = resolveSite(store, k);
        List<String> out = new ArrayList<>();

        int totalRecords = 0;
        int totalPieces = 0;
        int withNode0 = 0;
        int withNode1 = 0;
        int withNode2 = 0;

        List<String> iens = store.orderIens(GLOBAL_PRPF);
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                totalRecords++;
                String node0 = store.get(GLOBAL_PRPF, ien, "0");
                String node1 = store.get(GLOBAL_PRPF, ien, "1");
                String node2 = store.get(GLOBAL_PRPF, ien, "2");
                if (node0 != null && !node0.isEmpty()) {
                    withNode0++;
                    totalPieces++;
                }
                if (node1 != null && !node1.isEmpty()) {
                    withNode1++;
                    totalPieces++;
                }
                if (node2 != null && !node2.isEmpty()) {
                    withNode2++;
                    totalPieces++;
                }
            }
        }

        // XSUM summary block
        out.add("SITE^" + site);
        out.add("RECORDS^" + totalRecords);
        out.add("PIECES^" + totalPieces);
        out.add("NODE0^" + withNode0);
        out.add("NODE1^" + withNode1);
        out.add("NODE2^" + withNode2);

        // XREP report block
        out.add("REPORT^PRPF_DIAGVL");
        out.add("STATUS^" + (totalRecords > 0 ? "OK" : "EMPTY"));

        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * SITE^VASITE - resolve the station number with suffix.
     * Uses ^DG(40.8,DIV,0) piece 7 -> institution pointer -> ^DIC(4,ptr,0) piece 4 (station#).
     * Falls back to "###" when unavailable.
     */
    private static String resolveSite(VistaGlobalStore store, VistaKernelLib k) {
        try {
            // DIV defaults to PRIM(DATE) - the primary division. Use division 1 as default.
            String div = "1";
            String dg408 = store.get("DG40.8", div, "0");
            if (dg408 == null || dg408.isEmpty()) {
                // try to find any division
                List<String> divs = store.orderIens("DG40.8");
                if (divs != null && !divs.isEmpty()) {
                    div = divs.get(0);
                    dg408 = store.get("DG40.8", div, "0");
                }
            }
            if (dg408 == null || dg408.isEmpty()) {
                return "###";
            }
            String instPtr = VistaGlobalStore.pieceOf(dg408, "^", 7);
            if (instPtr == null || instPtr.isEmpty()) {
                return "###";
            }
            String inst0 = store.get("DIC4", instPtr, "0");
            if (inst0 == null || inst0.isEmpty()) {
                return "###";
            }
            String station = VistaGlobalStore.pieceOf(inst0, "^", 4);
            if (station == null || station.isEmpty()) {
                return "###";
            }
            return station;
        } catch (RuntimeException e) {
            return "###";
        }
    }

    /**
     * Format the run date/time as MUMPS DD^%DT would: "DEC 05, 2026@02:59:15".
     */
    private static String formatRunDate() {
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        String mon = now.getMonth().name().substring(0, 3);
        int day = now.getDayOfMonth();
        int year = now.getYear();
        int hh = now.getHour();
        int mm = now.getMinute();
        int ss = now.getSecond();
        return String.format("%s %02d, %d@%02d:%02d:%02d", mon, day, year, hh, mm, ss);
    }

    /**
     * Process ID ($J) - use a stable value derived from the JVM.
     */
    private static String processId() {
        long pid = ProcessHandle.current().pid();
        return Long.toString(pid);
    }

    private static int parseIntSafe(String s, int dflt) {
        if (s == null || s.isEmpty()) {
            return dflt;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return dflt;
        }
    }
}