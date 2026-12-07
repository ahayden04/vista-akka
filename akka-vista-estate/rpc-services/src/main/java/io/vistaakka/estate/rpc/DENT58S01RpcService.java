package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DENT58S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DENT";
    }

    @Override
    public int packageIen() {
        return 58;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DENTV ALERTS",
                "DENTV DENT HISTORY ENC",
                "DENTV DENTAL CLASSIFICATIONS",
                "DENTV EXCEL EXTRACT",
                "DENTV FEE BASIS LIST",
                "DENTV GET ALL PROVIDERS",
                "DENTV GET CANNED COMMENTS",
                "DENTV GET CLEAN SLATE LIST",
                "DENTV GET CODE LIST",
                "DENTV GET CODING GUIDELINES",
                "DENTV GET PROVIDER SPECIALTIES",
                "DENTV GET PROVIDER TYPES",
                "DENTV GET VA-DSS PRODUCTS",
                "DENTV MONITOR POLL",
                "DENTV PATIENT PROVIDER",
                "DENTV PERSON CLASS INQUIRY",
                "DENTV PRIMARY PROVIDER",
                "DENTV REPORT DATA",
                "DENTV REPORT PROVIDERS",
                "DENTV TOOTH HISTORY",
                "DENTV TP CODE CHECKS",
                "DENTV TP FILE PSR",
                "DENTV TP FILE TRANSACTIONS",
                "DENTV TP GET HNC");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DENTV ALERTS" -> alerts(req, store);
            case "DENTV DENT HISTORY ENC" -> dentHistoryEnc(req, store);
            case "DENTV DENTAL CLASSIFICATIONS" -> dentalClassifications(req, store);
            case "DENTV EXCEL EXTRACT" -> excelExtract(req, store);
            case "DENTV FEE BASIS LIST" -> feeBasisList(req, store);
            case "DENTV GET ALL PROVIDERS" -> getAllProviders(req, store);
            case "DENTV GET CANNED COMMENTS" -> getCannedComments(req, store);
            case "DENTV GET CLEAN SLATE LIST" -> getCleanSlateList(req, store);
            case "DENTV GET CODE LIST" -> getCodeList(req, store);
            case "DENTV GET CODING GUIDELINES" -> getCodingGuidelines(req, store);
            case "DENTV GET PROVIDER SPECIALTIES" -> getProviderSpecialties(req, store);
            case "DENTV GET PROVIDER TYPES" -> getProviderTypes(req, store);
            case "DENTV GET VA-DSS PRODUCTS" -> getVaDssProducts(req, store);
            case "DENTV MONITOR POLL" -> monitorPoll(req, store);
            case "DENTV PATIENT PROVIDER" -> patientProvider(req, store);
            case "DENTV PERSON CLASS INQUIRY" -> personClassInquiry(req, store);
            case "DENTV PRIMARY PROVIDER" -> primaryProvider(req, store);
            case "DENTV REPORT DATA" -> reportData(req, store);
            case "DENTV REPORT PROVIDERS" -> reportProviders(req, store);
            case "DENTV TOOTH HISTORY" -> toothHistory(req, store);
            case "DENTV TP CODE CHECKS" -> tpCodeChecks(req, store);
            case "DENTV TP FILE PSR" -> tpFilePsr(req, store);
            case "DENTV TP FILE TRANSACTIONS" -> tpFileTransactions(req, store);
            case "DENTV TP GET HNC" -> tpGetHnc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse alerts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Cannot add new Dental Patient");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String p0 = store.get("DPT", ien, "12");
            if (p0 != null && !p0.isEmpty()) {
                out.add("^" + VistaGlobalStore.pieceOf(p0, "^", 1));
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No ALERTS found for the patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dentHistoryEnc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("DPT", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Invalid record number '" + ien + "'"));
        }
        String n0 = store.get("DPT", ien, "0");
        List<String> out = new ArrayList<>();
        StringBuilder l1 = new StringBuilder();
        String[] from1 = {".03", ".04", ".07", ".05", ".11"};
        for (int i = 0; i < from1.length; i++) {
            if (i > 0) {
                l1.append('^');
            }
            l1.append(safe(store.get("DPT", ien, from1[i])));
        }
        out.add(l1.toString());
        StringBuilder l2 = new StringBuilder();
        String[] from2 = {".06", ".13", ".14", ".15", ".16"};
        for (int i = 0; i < from2.length; i++) {
            if (i > 0) {
                l2.append('^');
            }
            l2.append(safe(store.get("DPT", ien, from2[i])));
        }
        out.add(l2.toString());
        if (n0 == null) {
            out.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dentalClassifications(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("DIC", 1, "220.2", ien)).isEmpty()) {
            String n0 = store.treeGet("DIC", "220.2", ien, "0");
            if (n0 == null) {
                continue;
            }
            int ienNum = parseIntSafe(ien);
            String io = ienNum > 8 ? "O" : "I";
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^" + io);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse excelExtract(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String prov = req.arg(2);
        String dfn = req.arg(3);
        if (sdt.isEmpty() || edt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing date range"));
        }
        List<String> out = new ArrayList<>();
        out.add("RECORD#^PATIENT^SSN^GROUP^DATE CREATED^CREATOR^PROVIDER^VISIT^ENC DATE^ENC TIME^DAS^LOCATION^SC^AO^IR^EC^MST^HNC^PRIM PCE^PATIENT CATEGORY^BED SECTION^DIVISION^DISPOSITION^TOOTH NUMBER^SURFACES/ROOTS^ADA CODE^ADA CODE DESCRIPTION^QUADRANT^CANAL#^ISJUVENILE^ICD-1^CTV^FILED TO PCE^ICD-2^ICD-3^ICD-4^ICD-5^RVU^STATUS^TRANSACTION ID^DISTRIBUTED PROVIDER^");
        out.add("$");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse feeBasisList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Patient not found in Patient file (2)"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String n0 = store.get("DPT", ien, "0");
            if (n0 == null) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                continue;
            }
            if (VistaGlobalStore.pieceOf(n0, "^", 9).isEmpty()) {
                out.add(ien + ";" + n0);
            }
        }
        if (out.isEmpty()) {
            out.add("No records for this patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAllProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int num = 1;
        for (String p : store.orderIens("DENT220.5")) {
            String node = store.get("DENT220.5", p, "0");
            if (node == null) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(node, "^", 1);
            if (nm.isEmpty()) {
                nm = "UNKNOWN" + num;
                num++;
            }
            int inactive = parseIntSafe(VistaGlobalStore.pieceOf(node, "^", 3));
            int newId = parseIntSafe(VistaGlobalStore.pieceOf(node, "^", 4));
            out.add(nm + "^" + p + "^" + VistaGlobalStore.pieceOf(node, "^", 2)
                    + "^" + (newId > 0 ? newId : 0)
                    + "^" + (inactive * -1)
                    + "^" + parseIntSafe(node));
        }
        if (out.isEmpty()) {
            out.add("-1^No Providers found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCannedComments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        String typ = req.arg(1);
        String cat = req.arg(2);
        if (typ.isEmpty()) {
            typ = "A";
        }
        List<String> out = new ArrayList<>();
        if ("SA".contains(typ)) {
            for (String ien : store.orderIens("DENT227")) {
                String n0 = store.get("DENT227", ien, "0");
                if (n0 == null) {
                    continue;
                }
                if (!cat.isEmpty() && !cat.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                    continue;
                }
                out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 3) + "^"
                        + VistaGlobalStore.pieceOf(n0, "^", 1));
                if (out.size() >= 12) {
                    break;
                }
            }
        }
        if ("UA".contains(typ) && !prov.isEmpty()) {
            for (String ien : store.orderIens("DENT227")) {
                String n0 = store.get("DENT227", ien, "0");
                if (n0 == null) {
                    continue;
                }
                if (!prov.equals(VistaGlobalStore.pieceOf(n0, "^", 4))) {
                    continue;
                }
                if (!cat.isEmpty() && !cat.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                    continue;
                }
                out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 3) + "^"
                        + VistaGlobalStore.pieceOf(n0, "^", 1));
                if (out.size() >= 12) {
                    break;
                }
            }
        }
        if (out.isEmpty()) {
            out.add("-1^User has no comments");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCleanSlateList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dpat = req.arg(0);
        if (dpat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No clean slate present"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Dates found");
        String last = "";
        for (String ien : store.orderIens("DPT")) {
            String n0 = store.get("DPT", ien, "0");
            if (n0 == null) {
                continue;
            }
            if (!dpat.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                continue;
            }
            String chk = store.get("DPT", ien, "1.9");
            if (chk != null && !chk.isEmpty() && !chk.equals(last)) {
                out.add(chk);
                last = chk;
            }
        }
        if (out.size() == 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No clean slate present"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCodeList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No lookup value sent"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String n0 = store.get("DIC4", ien, "0");
            if (n0 == null) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(n0, "^", 1);
            if (code.startsWith(val) || code.contains(val)) {
                out.add(ien + "^" + code + "^" + VistaGlobalStore.pieceOf(n0, "^", 2));
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No entries found matching '" + val + "'");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCodingGuidelines(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ada = req.arg(0);
        String admg = req.arg(1);
        if (ada.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ADA Code not passed in");
        }
        String ien = null;
        for (String cand : store.orderIens("DIC4")) {
            String n0 = store.get("DIC4", cand, "0");
            if (n0 != null && ada.equals(VistaGlobalStore.pieceOf(n0, "^", 1))) {
                ien = cand;
                break;
            }
        }
        if (ien == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid ADA Code");
        }
        List<String> out = new ArrayList<>();
        if (!admg.isEmpty()) {
            String pa = store.get("DIC4", ien, "3");
            if (pa != null && !pa.isEmpty()) {
                out.add("Admin Note: " + VistaGlobalStore.pieceOf(pa, "^", 1));
            }
        }
        for (String pien : store.orderIens("DIC4")) {
            String p0 = store.get("DIC4", pien, "4");
            if (p0 != null && !p0.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(p0, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getProviderSpecialties(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        Map<String, String> sorted = new LinkedHashMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("DENT", 1, "220.52", ien)).isEmpty()) {
            String node = store.treeGet("DENT", "220.52", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name.isEmpty() || !VistaGlobalStore.pieceOf(node, "^", 3).isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(node, "^", 2);
            if (code.length() == 1) {
                code = "0" + code;
            }
            sorted.put(code, code + "-" + name);
        }
        List<String> out = new ArrayList<>(sorted.values());
        if (out.isEmpty()) {
            out.add("-1^No Provider Specialties found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getProviderTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        Map<String, String> sorted = new LinkedHashMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("DENT", 1, "220.51", ien)).isEmpty()) {
            String node = store.treeGet("DENT", "220.51", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name.isEmpty() || !VistaGlobalStore.pieceOf(node, "^", 3).isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(node, "^", 2);
            if (code.length() == 1) {
                code = "0" + code;
            }
            int inactive = parseIntSafe(VistaGlobalStore.pieceOf(node, "^", 4));
            sorted.put(code, code + "-" + name + "^" + (inactive * -1));
        }
        List<String> out = new ArrayList<>(sorted.values());
        if (out.isEmpty()) {
            out.add("-1^No Provider Types found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getVaDssProducts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("DENT", 1, "228.42", ien)).isEmpty()) {
            String x = store.treeGet("DENT", "228.42", ien, "0");
            if (x == null) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(x, "^", 1) + "-"
                    + VistaGlobalStore.pieceOf(x, "^", 3));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse monitorPoll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Patient param"));
        }
        List<String> out = new ArrayList<>();
        String mon = store.get("DPT", dfn, "AM");
        if (mon == null || mon.isEmpty()) {
            out.add("-1^no results for this date");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(mon);
        if (parseIntSafe(mon) < 2) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String d1 = store.get("DPT", dfn, "3");
        String d2 = store.get("DPT", dfn, "4");
        if ((d1 == null || d1.isEmpty()) && (d2 == null || d2.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        StringBuilder sb = new StringBuilder("F$");
        sb.append(safe(d1)).append('^').append(safe(store.get("DPT", safe(d1), ".04")))
                .append('-').append(safe(store.get("DPT", safe(d1), ".05")))
                .append('^').append(safe(store.get("DPT", safe(d1), "1.05")));
        sb.append('^').append(safe(d2)).append('^').append(safe(store.get("DPT", safe(d2), ".04")))
                .append('-').append(safe(store.get("DPT", safe(d2), ".05")))
                .append('^').append(safe(store.get("DPT", safe(d2), "1.05")));
        out.add(sb.toString());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String flag = req.arg(1);
        if (!flag.isEmpty() && !"0".equals(flag)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^removed patient/provider index");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no patient parameter");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no patient parameter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^none");
    }

    private VistaRpc.RpcResponse personClassInquiry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        if (prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Provider DUZ sent.");
        }
        String dentdat = req.arg(1);
        String date = dentdat.isEmpty() ? VistaKernelLib.dtFm() : dentdat;

        // GETUE^XUA4A72: find active person class entry for provider on date
        if (store.treeData("VA", "200", prov, "0") == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No person class found^");
        }
        String firstUsc = store.treeOrder("VA", 1, "200", prov, "USC1", "");
        if (firstUsc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No person class found^");
        }
        // Walk "AD" cross-reference backwards from date
        String d = store.treeOrder("VA", 1, "200", prov, "USC1", "AD", date);
        if (d.isEmpty()) {
            d = store.treeOrder("VA", -1, "200", prov, "USC1", "AD", date);
        }
        String foundY = "";
        String foundX = "";
        boolean ok = false;
        while (!d.isEmpty() && !ok) {
            String y = "";
            while (!(y = store.treeOrder("VA", -1, "200", prov, "USC1", "AD", d, y)).isEmpty()) {
                String x = store.treeGet("VA", "200", prov, "USC1", y, "0");
                if (x == null) {
                    continue;
                }
                String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
                String p3 = VistaGlobalStore.pieceOf(x, "^", 3);
                if (!p2.isEmpty() && date.compareTo(p2) >= 0
                        && (date.compareTo(p3) <= 0 || p3.isEmpty())) {
                    foundY = y;
                    foundX = x;
                    ok = true;
                    break;
                }
            }
            if (ok) {
                break;
            }
            d = store.treeOrder("VA", -1, "200", prov, "USC1", "AD", d);
        }
        if (!ok) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Inactive person class^");
        }
        // X1 = Y_U_X_U_U ; then X1 = $P(X1,"^",2,99) => X_U_U
        String x1 = foundX + "^";
        String x1p = VistaGlobalStore.pieceOf(x1, "^", 2) + "^" + VistaGlobalStore.pieceOf(x1, "^", 3);
        // +X1 is the person class IEN (first piece of X)
        String pcIen = VistaGlobalStore.pieceOf(foundX, "^", 1);
        String y1 = store.treeGet("USC", "8932.1", pcIen, "0");
        if (y1 == null) {
            y1 = "";
        }
        // Return: +X1 ^ $P(Y1,U,1,3) ^ $P(X1,U,2,3) ^ $P(Y1,U,6) ^ $P(Y1,U,9)
        String ret = pcIen
                + "^" + VistaGlobalStore.pieceOf(y1, "^", 1)
                + "^" + VistaGlobalStore.pieceOf(y1, "^", 2)
                + "^" + VistaGlobalStore.pieceOf(y1, "^", 3)
                + "^" + VistaGlobalStore.pieceOf(x1p, "^", 1)
                + "^" + VistaGlobalStore.pieceOf(x1p, "^", 2)
                + "^" + VistaGlobalStore.pieceOf(y1, "^", 6)
                + "^" + VistaGlobalStore.pieceOf(y1, "^", 9);
        // Append _U_$P($$IEN2DATA^XUA4A72(+RET),U,7)
        String ien2data = store.treeGet("USC", "8932.1", pcIen, "0");
        String p7 = ien2data == null ? "" : VistaGlobalStore.pieceOf(ien2data, "^", 7);
        ret = ret + "^" + p7;
        return VistaRpc.RpcResponse.single(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse primaryProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String psprov = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient");
        }
        if (!psprov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), dfn + "^Successful");
        }
        String p1 = store.get("DPT", dfn, ".09");
        String p2 = store.get("DPT", dfn, ".1");
        String n1 = store.get("DIC4", safe(p1), "0");
        String n2 = store.get("DIC4", safe(p2), "0");
        String r1 = VistaGlobalStore.pieceOf(safe(n1), "^", 1);
        String r2 = VistaGlobalStore.pieceOf(safe(n2), "^", 1);
        if (!safe(store.get("DPT", dfn, ".11")).isEmpty()) {
            r1 = "*Fee Basis";
        }
        if (!safe(store.get("DPT", dfn, ".12")).isEmpty()) {
            r2 = "*Fee Basis";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), r1 + "^" + r2 + "^");
    }

    private VistaRpc.RpcResponse reportData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Report"));
        }
        List<String> out = new ArrayList<>();
        out.add("RPT^" + param);
        for (String ien : store.orderIens("DPT")) {
            String n0 = store.get("DPT", ien, "0");
            if (n0 == null) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 2));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reportProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stn = req.arg(0);
        String act = req.arg(1);
        List<String> out = new ArrayList<>();
        for (String p : store.orderIens("DENT220.5")) {
            String node = store.get("DENT220.5", p, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            String stns = VistaGlobalStore.pieceOf(node, "^", 5);
            if (!stn.isEmpty() && !stns.isEmpty() && !("," + stns + ",").contains(stn)) {
                continue;
            }
            if (!act.isEmpty() && !VistaGlobalStore.pieceOf(node, "^", 2).isEmpty()) {
                continue;
            }
            String pn = VistaGlobalStore.pieceOf(node, "^", 4);
            if (pn.isEmpty()) {
                pn = VistaGlobalStore.pieceOf(node, "^", 1);
            }
            out.add(name + "^" + p + "^" + pn + "^" + stns + "^");
        }
        if (out.isEmpty()) {
            out.add("-1^no active providers found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse toothHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No lookup value received"));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String tooth = VistaGlobalStore.pieceOf(data, "^", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid patient"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String n0 = store.get("DPT", ien, "0");
            if (n0 == null) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                continue;
            }
            String t = VistaGlobalStore.pieceOf(n0, "^", 3);
            if (!tooth.isEmpty() && !tooth.equals(t)) {
                continue;
            }
            out.add(t + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 4) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 5) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 6));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tpCodeChecks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ecode = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not sent, checks not peformed");
        }
        if (ecode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^OK");
        }
        String code = VistaGlobalStore.pieceOf(ecode, ":", 1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Code not valid, checks not performed");
        }
        for (String ien : store.orderIens("DIC4")) {
            String n0 = store.get("DIC4", ien, "0");
            if (n0 == null) {
                continue;
            }
            if (!code.equals(VistaGlobalStore.pieceOf(n0, "^", 1))) {
                continue;
            }
            String e0 = store.get("DIC4", ien, "0");
            String e1 = store.get("DIC4", ien, "1");
            String warnType = VistaGlobalStore.pieceOf(safe(e0), "^", 6);
            if ("W".equals(warnType)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^W::" + safe(e1));
            }
            if ("E".equals(warnType)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^E::" + safe(e1));
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^OK");
    }

    private VistaRpc.RpcResponse tpFilePsr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PSR data not sent");
        }
        String txn = VistaGlobalStore.pieceOf(input, "^", 1);
        String examDate = VistaGlobalStore.pieceOf(input, "^", 2);
        String prov = VistaGlobalStore.pieceOf(input, "^", 3);
        String score = VistaGlobalStore.pieceOf(input, "^", 4);
        String status = VistaGlobalStore.pieceOf(input, "^", 5);
        if (txn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Transaction ID required");
        }
        if (examDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Exam date required");
        }
        if (score.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PSR Score required");
        }
        if ("A".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^PSR record added");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^PSR record updated");
    }

    private VistaRpc.RpcResponse tpFileTransactions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No transaction records received"));
        }
        String des = VistaGlobalStore.pieceOf(data, "^", 1);
        String txn = VistaGlobalStore.pieceOf(data, "^", 2);
        if (des.isEmpty() && txn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No encounter or transaction"));
        }
        if (!des.isEmpty() && !store.exists("DPT", des)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid encounter"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1 DES transactions created"));
    }

    private VistaRpc.RpcResponse tpGetHnc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No HNC data found for the patient"));
        }
        List<String> out = new ArrayList<>();
        for (String tien : store.orderIens("DPT")) {
            String n0 = store.get("DPT", tien, "0");
            if (n0 == null) {
                continue;
            }
            if (!dfn.equals(VistaGlobalStore.pieceOf(n0, "^", 2))) {
                continue;
            }
            String x = tien + "^" + VistaGlobalStore.pieceOf(n0, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 4) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 5) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 6) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 7) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 8) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 9) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 10) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 11) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 12) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 13) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 14) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 15);
            out.add(x);
        }
        if (out.isEmpty()) {
            out.add("-1^No HNC data found for the patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static int parseIntSafe(String s) {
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
