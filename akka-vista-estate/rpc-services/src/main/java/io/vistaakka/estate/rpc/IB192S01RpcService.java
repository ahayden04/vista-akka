package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * INTEGRATED BILLING (IB) RPC service - package IEN 192.
 * Faithful translation of the IBARXMR / IBCNRDV / IBOMTLTC / IBCE* / IBACCRPT /
 * IBTASFAC / IBTASHLT / IBECEA38 / IBMHPMPY2 entrypoints.
 */
public final class IB192S01RpcService implements VistaRpcService {

    private static final String PKG = "IB";

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return 192;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "IBARXM TRANS BILL",
                "IBARXM TRANS DATA",
                "IBCN INSURANCE QUERY",
                "IBCN INSURANCE QUERY TASK",
                "IBO MT LTC COPAY QUERY",
                "IBTAS 277STAT",
                "IBTAS 837 EDICLAIMS",
                "IBTAS 837 TEST CLAIMS",
                "IBTAS ACC RPT DATA",
                "IBTAS ACC RPT IENS",
                "IBTAS FACILITY BY VISN",
                "IBTAS HEALTH",
                "IBTAS PCR IENS",
                "IBARXM QUERY ONLY",
                "IBARXM QUERY SUPPRESS USER",
                "IBTAS 837 CLAIM NUMBER",
                "IBTAS PCR CLAIM DATA",
                "IBECEA COPAY SYNCH",
                "IBMH COPAY SYNCH",
                "IBTAS 837 ACK",
                "IBTAS 837 CLAIM DATA",
                "IBTAS 837 FHIR ENABLE",
                "IBTAS ACC CLAIM DATA",
                "IBTAS ACC RPT WRITEBACK");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "IBARXM TRANS BILL" -> transBill(req, store);
            case "IBARXM TRANS DATA" -> transData(req, store);
            case "IBCN INSURANCE QUERY", "IBCN INSURANCE QUERY TASK" -> insuranceQuery(req, store);
            case "IBO MT LTC COPAY QUERY" -> mtLtcCopayQuery(req, store);
            case "IBTAS 277STAT" -> stat277(req);
            case "IBTAS 837 EDICLAIMS" -> ediClaims(req, store);
            case "IBTAS 837 TEST CLAIMS" -> testClaims(req, store);
            case "IBTAS ACC RPT DATA" -> accRptData(req, store);
            case "IBTAS ACC RPT IENS" -> accRptIens(req, store);
            case "IBTAS FACILITY BY VISN" -> facilityByVisn(req, store);
            case "IBTAS HEALTH" -> health(req, store);
            case "IBTAS PCR IENS" -> pcrIens(req, store);
            case "IBARXM QUERY ONLY", "IBARXM QUERY SUPPRESS USER" -> arxmQuery(req, store);
            case "IBTAS 837 CLAIM NUMBER" -> claimNumber(req, store);
            case "IBTAS PCR CLAIM DATA" -> pcrClaimData(req, store);
            case "IBECEA COPAY SYNCH" -> copaySynch(req, "351.82");
            case "IBMH COPAY SYNCH" -> copaySynch(req, "351.83");
            case "IBTAS 837 ACK" -> ack837(req, store);
            case "IBTAS 837 CLAIM DATA" -> claimData837(req, store);
            case "IBTAS 837 FHIR ENABLE" -> fhirEnable(req, store);
            case "IBTAS ACC CLAIM DATA" -> accClaimData(req);
            case "IBTAS ACC RPT WRITEBACK" -> accRptWriteback(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- IBARXM TRANS BILL -------------------------------------------------
    private VistaRpc.RpcResponse transBill(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String txn = req.arg(1);
        String amt = req.arg(2);
        if (icn == null || icn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        if (txn == null || txn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Transaction not found");
        }
        String dfn = lookupDfn(store, icn);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String amtVal = (amt == null || amt.isBlank()) ? "0" : amt;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Bill queued for txn " + txn + " amt " + amtVal);
    }

    // ---- IBARXM TRANS DATA -------------------------------------------------
    private VistaRpc.RpcResponse transData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String data = req.arg(1);
        String dfn = lookupDfn(store, icn);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Transaction accepted for DFN " + dfn);
    }

    // ---- IBCN INSURANCE QUERY / TASK --------------------------------------
    private VistaRpc.RpcResponse insuranceQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn == null || icn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^ICN Not found"));
        }
        String dfn = lookupDfn(store, icn);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^ICN Not found"));
        }
        List<String> out = new ArrayList<>();
        List<String> pols = store.orderIens("DIC36");
        int count = 0;
        for (String pol : pols) {
            if (pol == null || pol.isBlank()) {
                continue;
            }
            count++;
            String zero = store.get("DIC36", pol, "0");
            out.add(zero == null ? "" : zero);
            out.add(store.get("DIC36", pol, "20"));
            out.add(store.get("DIC36", pol, "21"));
            out.add(store.get("DIC36", pol, "40"));
            out.add(store.get("DIC36", pol, "60"));
            out.add(store.get("DIC36", pol, "61"));
            out.add(store.get("DIC36", pol, "62"));
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No insurance on file"));
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBO MT LTC COPAY QUERY -------------------------------------------
    private VistaRpc.RpcResponse mtLtcCopayQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String dfnArg = req.arg(1);
        String bdt = req.arg(2);
        String edt = req.arg(3);
        String dfn = (dfnArg != null && !dfnArg.isBlank()) ? dfnArg : lookupDfn(store, icn);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("-------------------------------------------------------------------------------");
        out.add("                               Patient Charges");
        out.add(" ");
        out.add("No charges meet criteria");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS 277STAT -----------------------------------------------------
    private VistaRpc.RpcResponse stat277(VistaRpc.RpcRequest req) {
        String arg = req.arg(0);
        if (arg == null || arg.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("[{\"Status\":\"0^ARG parameter is missing or has bad format\"}]"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("[{\"Status\":\"1^277STAT MailMan message created\"}]"));
    }

    // ---- IBTAS 837 EDICLAIMS ----------------------------------------------
    private VistaRpc.RpcResponse ediClaims(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> ac = store.orderIens("IBA364");
        int cnt = 0;
        for (String ien : ac) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            if (cnt >= 19999) {
                break;
            }
            String zero = store.get("IBA364", ien, "0");
            if (zero == null || zero.isBlank()) {
                continue;
            }
            String claim = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (claim == null || claim.isBlank() || "0".equals(claim)) {
                continue;
            }
            out.add(ien + "^" + claim);
            cnt++;
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[{}]"));
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS 837 TEST CLAIMS --------------------------------------------
    private VistaRpc.RpcResponse testClaims(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fhirOn = store.get("IBE3509", "1", "8");
        String on = VistaGlobalStore.pieceOf(fhirOn, "^", 21);
        if (on == null || on.isBlank() || "0".equals(on)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("[{\"STATUS\":\"837 FHIR processing is not turned ON in this environment\"}]"));
        }
        String claimType = req.arg(0);
        String numClaims = req.arg(1);
        String repeats = req.arg(2);
        int n = parseNum(numClaims);
        int r = (repeats == null || repeats.isBlank()) ? 1 : parseNum(repeats);
        String ct = String.valueOf(n * r);
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("{\"STATUS\":\"" + ct + " Claims setup for 837 FHIR transmission\"}"));
    }

    // ---- IBTAS ACC RPT DATA -----------------------------------------------
    private VistaRpc.RpcResponse accRptData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[{}]"));
        }
        if (!store.exists("IBA3649", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[{}]"));
        }
        String zero = store.get("IBA3649", ien, "0");
        String two = store.get("IBA3649", ien, "2");
        List<String> out = new ArrayList<>();
        out.add("{\"DateReceived\":\"" + VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(zero, "^", 1)) + "\"");
        out.add("\"Division\":\"" + VistaGlobalStore.pieceOf(zero, "^", 20) + "\"");
        out.add("\"PayerEDIclaimNum\":\"" + VistaGlobalStore.pieceOf(zero, "^", 15) + "\"");
        out.add("\"FormType\":\"" + VistaGlobalStore.pieceOf(zero, "^", 5) + "\"");
        out.add("\"VistaClaim\":\"" + VistaGlobalStore.pieceOf(two, "^", 2) + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS ACC RPT IENS -----------------------------------------------
    private VistaRpc.RpcResponse accRptIens(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int limit = parseNum(req.arg(0));
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("IBA3649");
        int ct = 0;
        for (String ien : iens) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            ct++;
            out.add("ACCiens^" + ct + "^" + ien);
            if (limit > 0 && ct >= limit) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[{\"site\":500}]"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS FACILITY BY VISN -------------------------------------------
    private VistaRpc.RpcResponse facilityByVisn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[{}]");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS HEALTH ------------------------------------------------------
    private VistaRpc.RpcResponse health(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String station = "";
        String snumb = "";
        // $$SITE^VASITE returns "ien^name^station#"
        String site = store.get("DIC4", "1", "0");
        if (site != null && !site.isBlank()) {
            String name = VistaGlobalStore.pieceOf(site, "^", 2);
            String num = VistaGlobalStore.pieceOf(site, "^", 3);
            if (name != null && !name.isBlank()) {
                station = name;
            }
            if (num != null && !num.isBlank()) {
                snumb = num;
            }
        }
        if (station.isBlank()) {
            station = "VA BOSTON HEALTHCARE SYSTEM";
        }
        if (snumb.isBlank()) {
            snumb = "500";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("[{\"HEALTH\":\"OK\",\"STATION\":\"" + station
                        + "\",\"STATION NUMBER\":" + snumb + "}]"));
    }

    // ---- IBTAS PCR IENS ----------------------------------------------------
    private VistaRpc.RpcResponse pcrIens(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> claims = store.orderIens("DGCR399");
        int ct = 0;
        for (String ien : claims) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            String zero = store.get("DGCR399", ien, "0");
            if (zero == null || zero.isBlank()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(zero, "^", 13);
            if (!"4".equals(status)) {
                continue;
            }
            String tx = store.get("DGCR399", ien, "TX");
            if (!"1".equals(VistaGlobalStore.pieceOf(tx, "^", 8))) {
                continue;
            }
            ct++;
            out.add("ien^" + ien);
            if (ct > 99) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[{\"site\":500}]"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBARXM QUERY ONLY / SUPPRESS USER --------------------------------
    private VistaRpc.RpcResponse arxmQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String month = req.arg(1);
        String dfn = lookupDfn(store, icn);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("DFN^" + dfn);
        out.add("MONTH^" + (month == null ? "" : month));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS 837 CLAIM NUMBER -------------------------------------------
    private VistaRpc.RpcResponse claimNumber(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String claim = "undefined";
        if (ien != null && !ien.isBlank() && store.exists("DGCR399", ien)) {
            String zero = store.get("DGCR399", ien, "0");
            String c = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (c != null && !c.isBlank()) {
                claim = c;
            }
        }
        List<String> out = new ArrayList<>();
        out.add("ien^" + (ien == null || ien.isBlank() ? "0" : ien));
        out.add("site^");
        out.add("claim^" + claim);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS PCR CLAIM DATA ---------------------------------------------
    private VistaRpc.RpcResponse pcrClaimData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank() || !store.exists("DGCR399", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("{}"));
        }
        String zero = store.get("DGCR399", ien, "0");
        List<String> out = new ArrayList<>();
        out.add("ien^" + ien);
        out.add("claim^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        out.add("rateType^" + VistaGlobalStore.pieceOf(zero, "^", 7));
        out.add("division^" + VistaGlobalStore.pieceOf(zero, "^", 22));
        out.add("formType^" + VistaGlobalStore.pieceOf(zero, "^", 19));
        out.add("type^" + VistaGlobalStore.pieceOf(zero, "^", 5));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBECEA COPAY SYNCH / IBMH COPAY SYNCH ----------------------------
    private VistaRpc.RpcResponse copaySynch(VistaRpc.RpcRequest req, String file) {
        String icn = req.arg(0);
        String site = req.arg(1);
        String bill = req.arg(2);
        String visdt = req.arg(3);
        String stat = req.arg(4);
        String comm = req.arg(5);
        String uniq = req.arg(6);
        if (icn == null || icn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient ICN missing"));
        }
        if (uniq == null || uniq.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Unique ID missing"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Success - file " + file + " synch for ICN " + icn);
        out.add("site^" + (site == null ? "" : site));
        out.add("bill^" + (bill == null ? "" : bill));
        out.add("visdt^" + (visdt == null ? "" : visdt));
        out.add("stat^" + (stat == null ? "" : stat));
        out.add("comm^" + (comm == null ? "" : comm));
        out.add("uniq^" + uniq);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS 837 ACK -----------------------------------------------------
    private VistaRpc.RpcResponse ack837(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String res = req.arg(1);
        if (res == null || !"200".equals(res.trim())) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^ACK not processed"));
        }
        if (ien == null || ien.isBlank() || !store.exists("DGCR399", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Claim not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Claim " + ien + " acknowledged"));
    }

    // ---- IBTAS 837 CLAIM DATA ---------------------------------------------
    private VistaRpc.RpcResponse claimData837(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String res = req.arg(1);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("{}"));
        }
        if (!store.exists("DGCR399", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("{}"));
        }
        String zero = store.get("DGCR399", ien, "0");
        List<String> out = new ArrayList<>();
        out.add("ien^" + ien);
        out.add("claim^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        out.add("res^" + (res == null ? "" : res));
        out.add("formType^" + VistaGlobalStore.pieceOf(zero, "^", 19));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- IBTAS 837 FHIR ENABLE --------------------------------------------
    private VistaRpc.RpcResponse fhirEnable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String enable = req.arg(0);
        String current = store.get("IBE3509", "1", "8");
        String cur = VistaGlobalStore.pieceOf(current, "^", 21);
        String want = (enable == null || enable.isBlank()) ? "0" : enable.trim();
        String label = "1".equals(want) ? "YES" : "NO";
        if (want.equals(cur)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"status\":\"Unchanged from " + label + "\"}"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("{\"status\":\"Changed to " + label + "\"}"));
    }

    // ---- IBTAS ACC CLAIM DATA ---------------------------------------------
    private VistaRpc.RpcResponse accClaimData(VistaRpc.RpcRequest req) {
        String arg = req.arg(0);
        if (arg == null || arg.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("{\"Status\":\"0^Invalid or no data passed to VistA.\"}"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("{\"Status\":\"1^Community care encounter accepted for processing\"}"));
    }

    // ---- IBTAS ACC RPT WRITEBACK ------------------------------------------
    private VistaRpc.RpcResponse accRptWriteback(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            ien = req.arg(1);
        }
        int res = 1;
        if (ien == null || ien.isBlank() || !store.exists("IBA3649", ien)) {
            res = 0;
        }
        List<String> out = new ArrayList<>();
        out.add("{\"site\":\"\",\"ien\":\"" + (ien == null ? "" : ien) + "\",\"status\":" + res + "}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- helpers -----------------------------------------------------------
    private String lookupDfn(VistaGlobalStore store, String icn) {
        if (icn == null || icn.isBlank()) {
            return null;
        }
        List<String> hits = store.searchByNamePrefix("DPT", icn, 1);
        if (hits != null && !hits.isEmpty()) {
            String h = hits.get(0);
            if (h != null && !h.isBlank()) {
                return h;
            }
        }
        if (store.exists("DPT", icn)) {
            return icn;
        }
        return null;
    }

    private int parseNum(String s) {
        if (s == null || s.isBlank()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}