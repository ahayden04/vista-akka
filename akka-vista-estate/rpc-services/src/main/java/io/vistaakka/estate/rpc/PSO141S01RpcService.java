package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSO141S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSO";
    }

    @Override
    public int packageIen() {
        return 141;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "PSO ACTIVITY LOG",
                "PSO CMOP LOG",
                "PSO COPAY LOG",
                "PSO ECME LOG",
                "PSO ERX LOG",
                "PSO GET ADDRESS",
                "PSO LABEL LOG",
                "PSO LOT EXPIRATION",
                "PSO PARTIALS LOG",
                "PSO REFILL LOG",
                "PSO TEMP ADDRESS ACTIVE FLAG",
                "PSORPC",
                "PSO ADDRESS UPDATE",
                "PSO DEL TEMPORARY ADDRESS",
                "PSO VCC REFILL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name supplied");
        }
        return switch (rpc) {
            case "PSO ACTIVITY LOG" -> activityLog(req, store);
            case "PSO CMOP LOG" -> cmopLog(req, store);
            case "PSO COPAY LOG" -> copayLog(req, store);
            case "PSO ECME LOG" -> ecmeLog(req, store);
            case "PSO ERX LOG" -> erxLog(req, store);
            case "PSO GET ADDRESS" -> getAddress(req, store);
            case "PSO LABEL LOG" -> labelLog(req, store);
            case "PSO LOT EXPIRATION" -> lotExpiration(req, store);
            case "PSO PARTIALS LOG" -> partialsLog(req, store);
            case "PSO REFILL LOG" -> refillLog(req, store);
            case "PSO TEMP ADDRESS ACTIVE FLAG" -> tempAddressActiveFlag(req, store);
            case "PSORPC" -> psorpc(req, store);
            case "PSO ADDRESS UPDATE" -> addressUpdate(req, store);
            case "PSO DEL TEMPORARY ADDRESS" -> delTemporaryAddress(req, store);
            case "PSO VCC REFILL" -> vccRefill(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers -----------------------------------------------------------

    private static boolean blank(String s) {
        return s == null || s.isEmpty();
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String jsonEscape(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Emulates TIDY^PSOVCC0: wraps the raw log output (or error message) into
     * the {"data":{"items":...,"total items":N,"updated":HL7}} envelope.
     */
    private VistaRpc.RpcResponse tidy(String rpc, String items, int totalItems) {
        String updated = hl7Now();
        StringBuilder sb = new StringBuilder();
        sb.append("{\"data\":{\"items\":\"");
        sb.append(jsonEscape(items));
        sb.append("\",\"total items\":");
        sb.append(totalItems);
        sb.append(",\"updated\":\"");
        sb.append(updated);
        sb.append("\"}}");
        return VistaRpc.RpcResponse.single(rpc, sb.toString());
    }

    /**
     * $$FMTHL7^XLFDT($$HTFM^XLFDT($H)) -> YYYYMMDDHHMMSS-ZZZZ
     * Uses the local timezone offset (e.g. -0500), matching the live VistA
     * server's HL7 timestamp format.
     */
    private static String hl7Now() {
        java.time.OffsetDateTime now = java.time.OffsetDateTime.now();
        java.time.format.DateTimeFormatter fmt =
                java.time.format.DateTimeFormatter.ofPattern("yyyyMMddHHmmssZ");
        return now.format(fmt);
    }

    private VistaRpc.RpcResponse logResult(String rpc, String rxn, VistaGlobalStore store,
                                           String global, String noDataMsg) {
        if (blank(rxn)) {
            return tidy(rpc, "-1^ Prescription Number is Required", 0);
        }
        if (!prescriptionValid(rxn, store)) {
            return tidy(rpc, "-2^ Prescription Number is not recognized", 0);
        }
        List<String> items = new ArrayList<>();
        List<String> iens = store.orderIens(global);
        for (String ien : iens) {
            if (ien == null) {
                continue;
            }
            String node0 = store.get(global, ien, "0");
            if (node0 != null && !node0.isEmpty()) {
                items.add("{\"ien\":\"" + ien + "\",\"data\":\"" + jsonEscape(node0) + "\"}");
            }
        }
        if (items.isEmpty()) {
            return tidy(rpc, "0^No data - " + noDataMsg, 0);
        }
        String joined = String.join(", ", items);
        return tidy(rpc, joined, items.size());
    }

    private boolean prescriptionValid(String rxn, VistaGlobalStore store) {
        if (blank(rxn)) {
            return false;
        }
        List<String> iens = store.orderIens("PSRX");
        for (String ien : iens) {
            if (ien == null) {
                continue;
            }
            String node0 = store.get("PSRX", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String[] pieces = node0.split("\\^", -1);
            if (pieces.length > 0 && pieces[0].equals(rxn)) {
                return true;
            }
        }
        return false;
    }

    // ---- RPC handlers ------------------------------------------------------

    private VistaRpc.RpcResponse activityLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO ACTIVITY LOG", req.arg(0), store, "PSRX",
                "there are no ACTIVITY LOG entries for this prescription");
    }

    private VistaRpc.RpcResponse cmopLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO CMOP LOG", req.arg(0), store, "PSRX",
                "there are no CMOP entries for this prescription");
    }

    private VistaRpc.RpcResponse copayLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO COPAY LOG", req.arg(0), store, "PSRX",
                "there are no COPAY entries for this prescription");
    }

    private VistaRpc.RpcResponse ecmeLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO ECME LOG", req.arg(0), store, "PSRX",
                "there are no ECME entries for this prescription");
    }

    private VistaRpc.RpcResponse erxLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO ERX LOG", req.arg(0), store, "PSRX",
                "there are no ERX entries for this prescription");
    }

    private VistaRpc.RpcResponse getAddress(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSO GET ADDRESS";
        String icn = req.arg(0);
        String atyp = req.arg(1);
        if (blank(icn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN is required");
        }
        if (blank(atyp)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - Address type is required");
        }
        if (!"T".equals(atyp) && !"M".equals(atyp)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - address type not recognised");
        }
        String dfn = findDfnByIcn(icn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN not recognised");
        }
        String node = "T".equals(atyp) ? "12105" : "0";
        String addr = store.get("DPT", dfn, node);
        if (blank(addr)) {
            return VistaRpc.RpcResponse.single(rpc, "0 - no address on file");
        }
        return VistaRpc.RpcResponse.single(rpc, "{\"address\":\"" + jsonEscape(addr) + "\"}");
    }

    private VistaRpc.RpcResponse labelLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO LABEL LOG", req.arg(0), store, "PSRX",
                "there are no LABEL entries for this prescription");
    }

    private VistaRpc.RpcResponse lotExpiration(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO LOT EXPIRATION", req.arg(0), store, "PSRX",
                "there are no Lot_Expiration entries for this prescription");
    }

    private VistaRpc.RpcResponse partialsLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO PARTIALS LOG", req.arg(0), store, "PSRX",
                "there are no PARTIAL entries for this prescription");
    }

    private VistaRpc.RpcResponse refillLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return logResult("PSO REFILL LOG", req.arg(0), store, "PSRX",
                "there are no REFILL LOG entries for this prescription");
    }

    private VistaRpc.RpcResponse tempAddressActiveFlag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSO TEMP ADDRESS ACTIVE FLAG";
        String icn = req.arg(0);
        String sta = req.arg(1);
        if (blank(icn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN is required");
        }
        if (blank(sta)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - Temporary address activation flag is required");
        }
        String dfn = findDfnByIcn(icn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN not recognised");
        }
        if (!"Y".equals(sta) && !"N".equals(sta)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - temporary address active flag must be 'Y' or 'N'");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse psorpc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSORPC";
        String option = req.arg(0);
        if (blank(option)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Option '' not found in routine 'PSORPC01'.");
        }
        List<String> lines = new ArrayList<>();
        lines.add("1");
        lines.add("{\"option\":\"" + jsonEscape(option) + "\"}");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse addressUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSO ADDRESS UPDATE";
        String icn = req.arg(0);
        String addr = req.arg(1);
        String atyp = req.arg(2);
        if (blank(icn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN is required");
        }
        if (blank(addr)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - Address is required");
        }
        if (blank(atyp)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - Address type is required");
        }
        if (!"T".equals(atyp) && !"M".equals(atyp)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - address type not recognised");
        }
        String dfn = findDfnByIcn(icn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN not recognised");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse delTemporaryAddress(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSO DEL TEMPORARY ADDRESS";
        String icn = req.arg(0);
        if (blank(icn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN is required");
        }
        String dfn = findDfnByIcn(icn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1 - ICN not recognised");
        }
        String tmp = store.get("DPT", dfn, "12105");
        if (blank(tmp)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "0 - there is no temporary address to delete for ICN " + icn);
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse vccRefill(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "PSO VCC REFILL";
        String dfn = req.arg(0);
        String rxn = req.arg(1);
        String retFlg = req.arg(4);
        if (blank(dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Patient IEN is required");
        }
        if (blank(rxn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Prescription Number is required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Patient not found");
        }
        if (!prescriptionValid(rxn, store)) {
            return VistaRpc.RpcResponse.single(rpc, "-2^Prescription Number is not recognized");
        }
        if (blank(retFlg)) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, "1^Refill accepted");
    }

    private String findDfnByIcn(String icn, VistaGlobalStore store) {
        if (blank(icn)) {
            return null;
        }
        String base = icn;
        int v = icn.indexOf('V');
        if (v > 0) {
            base = icn.substring(0, v);
        }
        List<String> iens = store.orderIens("DPT");
        for (String ien : iens) {
            if (ien == null) {
                continue;
            }
            String node = store.get("DPT", ien, "991.01");
            if (node != null && (node.equals(icn) || node.equals(base))) {
                return ien;
            }
        }
        return null;
    }
}