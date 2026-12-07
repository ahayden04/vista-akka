package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DVBA ACTIVE DBQ LIST",
                "DVBA CAPRI CLINDOC URLS",
                "DVBA CAPRI CMT IEPD FLDR CHCK",
                "DVBA CAPRI CMT SIGFLD NUM",
                "DVBA CAPRI DBQ STATUS",
                "DVBA CAPRI EXAM RESTORE",
                "DVBA CAPRI FAIL CHECK",
                "DVBA CAPRI GET DIV COMMENT",
                "DVBA CAPRI GET DIV EXAM",
                "DVBA CAPRI GET DIVISION",
                "DVBA CAPRI GET EDIPI",
                "DVBA CAPRI GET EFOLDER TOKEN",
                "DVBA CAPRI GET EXAM IEN",
                "DVBA CAPRI GET EXAMINER INFO",
                "DVBA CAPRI GET GITHUB DATA",
                "DVBA CAPRI GET MET RPT",
                "DVBA CAPRI GET PAR DESC",
                "DVBA CAPRI GET REROUTE CODE",
                "DVBA CAPRI GET SECID",
                "DVBA CAPRI GET XML TRANSTAT",
                "DVBA CAPRI GETCLAIMTYPE",
                "DVBA CAPRI GETSPCLCONSID",
                "DVBA CAPRI GITHUB DATE",
                "DVBA CAPRI GITHUB LOCATION"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DVBA ACTIVE DBQ LIST" -> activeDbqList(rpc, store);
            case "DVBA CAPRI CLINDOC URLS" -> clindocUrls(rpc, store);
            case "DVBA CAPRI CMT IEPD FLDR CHCK" -> iepdCheck(rpc, store);
            case "DVBA CAPRI CMT SIGFLD NUM" -> sigFldNum(rpc, store);
            case "DVBA CAPRI DBQ STATUS" -> dbqStatus(rpc, req, store);
            case "DVBA CAPRI EXAM RESTORE" -> examRestore(rpc, req, store);
            case "DVBA CAPRI FAIL CHECK" -> failCheck(rpc, store);
            case "DVBA CAPRI GET DIV COMMENT" -> getDivComment(rpc, req, store);
            case "DVBA CAPRI GET DIV EXAM" -> getDivExam(rpc, req, store);
            case "DVBA CAPRI GET DIVISION" -> getDivision(rpc, store);
            case "DVBA CAPRI GET EDIPI" -> getEdipi(rpc, req, store);
            case "DVBA CAPRI GET EFOLDER TOKEN" -> getEfolderToken(rpc, store);
            case "DVBA CAPRI GET EXAM IEN" -> getExamIen(rpc, req, store);
            case "DVBA CAPRI GET EXAMINER INFO" -> getExaminerInfo(rpc, req, store);
            case "DVBA CAPRI GET GITHUB DATA" -> getGithubData(rpc, store);
            case "DVBA CAPRI GET MET RPT" -> getMetRpt(rpc, req, store);
            case "DVBA CAPRI GET PAR DESC" -> getParDesc(rpc, req, store);
            case "DVBA CAPRI GET REROUTE CODE" -> getRerouteCode(rpc, store);
            case "DVBA CAPRI GET SECID" -> getSecid(rpc, req, store);
            case "DVBA CAPRI GET XML TRANSTAT" -> getXmlTranstat(rpc, req, store);
            case "DVBA CAPRI GETCLAIMTYPE" -> getClaimType(rpc, req, store);
            case "DVBA CAPRI GETSPCLCONSID" -> getSpclConsid(rpc, req, store);
            case "DVBA CAPRI GITHUB DATE" -> githubDate(rpc, req, store);
            case "DVBA CAPRI GITHUB LOCATION" -> githubLocation(rpc, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse activeDbqList(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB39618")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node4 = store.get("DVB39618", ien, "4");
            if ("9".equals(VistaGlobalStore.pieceOf(node4, "^", 1))) {
                continue;
            }
            String node2 = store.get("DVB39618", ien, "2");
            if (!VistaGlobalStore.pieceOf(node2, "^", 2).isEmpty()) {
                continue;
            }
            if (VistaGlobalStore.pieceOf(node2, "^", 1).isEmpty()) {
                continue;
            }
            String node0 = store.get("DVB39618", ien, "0");
            String nm = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(node0, "^", 1), "~", 1);
            String prod = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node2, "^", 1));
            String ver = VistaGlobalStore.pieceOf(node0, "~", 2);
            String pnfl = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "3,1"), " ", 3);
            out.add(nm + "^" + prod + "^" + ver + "^" + pnfl);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse clindocUrls(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        out.add(xparGet(k, "DVBAB CAPRI PIV URL"));
        out.add(xparGet(k, "DVBAB CAPRI PROXY URL"));
        out.add(xparGet(k, "DVBAB TRANSMISSION PRIORITY"));
        out.add(xparGet(k, "DVBAB PIV RESOURCE"));
        out.add(xparGet(k, "DVBAB PROXY RESOURCE"));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse iepdCheck(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String par = xparGet(k, "DVBAB CAPRI CMT IEPD FLDR CHCK");
        if (par.isEmpty()) {
            par = "-1^DVBAB CAPRI CMT IEPD FLDR CHCK's value is null.";
        }
        return VistaRpc.RpcResponse.single(rpc, par.replace("!", "^"));
    }

    private VistaRpc.RpcResponse sigFldNum(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String par = xparGet(k, "DVBAB CAPRI CMT SIGFLD NUM");
        return VistaRpc.RpcResponse.single(rpc, par.replace("!", "^"));
    }

    private VistaRpc.RpcResponse dbqStatus(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String stat = req.arg(1);
        if (ien.isEmpty() || stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse examRestore(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String seq = req.arg(1);
        String exam = req.arg(2);
        String save = req.arg(3);
        String dtm = req.arg(4);
        String missing = "";
        if (ien.isEmpty()) {
            missing = "Worksheet IEN";
        } else if (seq.isEmpty()) {
            missing = "Exam Seq";
        } else if (exam.isEmpty()) {
            missing = "Exam Name";
        } else if (save.isEmpty()) {
            missing = "Save Seq";
        } else if (dtm.isEmpty()) {
            missing = "Save DateTime";
        }
        if (!missing.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Missing " + missing);
        }
        String datePart = VistaGlobalStore.pieceOf(dtm, "@", 1);
        if (datePart.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Invalid DateTime Format:");
        }
        String data1 = store.get("DVB39617", ien, "1," + seq);
        String d1 = VistaGlobalStore.pieceOf(data1, "^", 1) + "^" + VistaGlobalStore.pieceOf(data1, "^", 2);
        String text1 = seq + "^" + exam;
        if (!d1.equals(text1)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Incorrect Exam Name and Seq Number");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse failCheck(String rpc, VistaGlobalStore store) {
        String patch = "3250901";
        for (String date : store.orderIens("DVB39617C")) {
            if (date == null || date.isEmpty() || date.compareTo(patch) < 0) {
                continue;
            }
            for (String ien : store.orderIens("DVB39617C")) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String hist = store.get("DVB39617", ien, "14");
                if (hist != null && !hist.isEmpty()) {
                    return VistaRpc.RpcResponse.single(rpc, "1");
                }
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse getDivComment(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        List<String> out = new ArrayList<>();
        if (div.isEmpty() || !isNumeric(div)) {
            out.add("No Division comment available ");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        boolean any = false;
        for (String i : store.orderIens("DVB39615")) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String c = store.get("DVB39615", div, "2," + i);
            if (c != null && !c.isEmpty()) {
                out.add(c);
                any = true;
            }
        }
        if (!any) {
            out.add("No Division comment available ");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getDivExam(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        List<String> out = new ArrayList<>();
        if (div.isEmpty() || !isNumeric(div)) {
            out.add("No exam found");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int cnt = 0;
        for (String c2 : store.orderIens("DVB39615")) {
            if (c2 == null || c2.isEmpty() || "B".equals(c2) || cnt >= 100) {
                continue;
            }
            String node0 = store.get("DVB39615", div, "1," + c2);
            String prefix = VistaGlobalStore.pieceOf(node0, "^", 1);
            if (prefix.length() < 7) {
                continue;
            }
            String first7 = prefix.substring(0, 7);
            if (!"DEFAULT ".contains(first7)) {
                continue;
            }
            for (String c3 : store.orderIens("DVB39615")) {
                if (c3 == null || c3.isEmpty() || cnt >= 100) {
                    continue;
                }
                String ex = store.get("DVB39615", div, "1," + c2 + ",3," + c3);
                if (ex == null || ex.isEmpty()) {
                    continue;
                }
                String active = store.get("DVB39615", div, "1," + c2 + ",3," + c3 + ",2");
                if (!"Y".equals(active)) {
                    continue;
                }
                String en = VistaGlobalStore.pieceOf(ex, "^", 1);
                if (!en.isEmpty()) {
                    out.add(en);
                    cnt++;
                }
            }
        }
        if (out.isEmpty()) {
            out.add("No exam found");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getDivision(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String i : store.orderIens("DVB39615")) {
            if (i == null || i.isEmpty() || "B".equals(i)) {
                continue;
            }
            String node3 = store.get("DVB39615", i, "3");
            if ("Y".equals(VistaGlobalStore.pieceOf(node3, "^", 1))) {
                continue;
            }
            String node0 = store.get("DVB39615", i, "0");
            String dvp = VistaGlobalStore.pieceOf(node0, "^", 1);
            if (dvp.isEmpty()) {
                continue;
            }
            String dv0 = store.get("DG408", dvp, "0");
            String dn = VistaGlobalStore.pieceOf(dv0, "^", 1);
            String fnum = VistaGlobalStore.pieceOf(dv0, "^", 2);
            out.add(dn + "  " + fnum + "^" + i);
        }
        if (out.isEmpty()) {
            out.add("No active CAPRI Divisions");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getEdipi(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        for (String ed : store.orderIens("DGCN39191")) {
            if (ed == null || ed.isEmpty()) {
                continue;
            }
            String node2 = store.get("DGCN39191", ed, "2");
            if (!VistaGlobalStore.pieceOf(node2, "^", 1).contains("DOD")) {
                continue;
            }
            String edipi = VistaGlobalStore.pieceOf(node2, "^", 2);
            if (!edipi.isEmpty()) {
                return VistaRpc.RpcResponse.single(rpc, edipi);
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse getEfolderToken(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        return VistaRpc.RpcResponse.single(rpc, xparGet(k, "DVBAB CAPRI CDEFOLD TOKEN"));
    }

    private VistaRpc.RpcResponse getExamIen(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiu = req.arg(0);
        if (tiu.isEmpty() || !isNumeric(tiu) || "0".equals(tiu)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^TIU IEN IS REQUIRED");
        }
        String rv = store.get("DVB39617", tiu, "TIU");
        if (rv == null || rv.isEmpty() || !isNumeric(rv) || Integer.parseInt(rv) <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^TIU DOCUMENT NOT CROSS REFERENCED");
        }
        return VistaRpc.RpcResponse.single(rpc, rv);
    }

    private VistaRpc.RpcResponse getExaminerInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String dvi = req.arg(1);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No User DUZ was provided");
        }
        if (dvi.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No division IEN was provided");
        }
        String exnm = store.get("VA200", duz, "0");
        if (exnm == null || exnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^User with DUZ=" + duz + " does not exist");
        }
        String dvnm = store.get("DIC4", dvi, "0");
        if (dvnm == null || dvnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Division with IEN=" + dvi + " does not exist");
        }
        String name = VistaGlobalStore.pieceOf(dvnm, "^", 1);
        String ad1 = VistaGlobalStore.pieceOf(store.get("DIC4", dvi, "1"), "^", 1);
        String ad2 = VistaGlobalStore.pieceOf(store.get("DIC4", dvi, "1"), "^", 2);
        String city = VistaGlobalStore.pieceOf(store.get("DIC4", dvi, "1"), "^", 3);
        String stateIen = VistaGlobalStore.pieceOf(store.get("DIC4", dvi, "0"), "^", 2);
        String state = VistaGlobalStore.pieceOf(store.get("DIC5", stateIen, "0"), "^", 1);
        String zip = VistaGlobalStore.pieceOf(store.get("DIC4", dvi, "1"), "^", 4);
        String ret = VistaGlobalStore.pieceOf(exnm, "^", 1) + "^" + name + "^" + ad1 + "^" + ad2
                + "^" + city + "^" + state + "^" + zip;
        return VistaRpc.RpcResponse.single(rpc, ret);
    }

    private VistaRpc.RpcResponse getGithubData(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        String app = xparGet(k, "DVBAB CAPRI GITHUB APP ID");
        String id = xparGet(k, "DVBAB CAPRI GITHUB INSTALL ID");
        out.add(app + "^" + id);
        List<String> tok = xparGetWp(k, "DVBAB CAPRI GITHUB TOKEN");
        for (String line : tok) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getMetRpt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        List<String> out = new ArrayList<>();
        if (sdt.isEmpty()) {
            out.add("Beginning date was not entered.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (edt.isEmpty()) {
            edt = sdt;
        }
        out.add("Success Count: 0");
        out.add("Fail Count: 0");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getParDesc(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien.isEmpty()) {
            out.add("Missing Parameter IEN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> desc = paramWordProcessing(store, "XTV898951", ien, "20");
        if (desc.isEmpty()) {
            String d = store.get("XTV898951", ien, "20");
            if (d != null && !d.isEmpty()) {
                desc.add(d);
            }
        }
        out.addAll(desc);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getRerouteCode(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ct : store.orderIens("DVB39655")) {
            if (ct == null || ct.isEmpty() || "B".equals(ct)) {
                continue;
            }
            String r0 = store.get("DVB39655", ct, "0");
            if ("I".equals(VistaGlobalStore.pieceOf(r0, "^", 2))) {
                continue;
            }
            out.add(ct + "^" + VistaGlobalStore.pieceOf(r0, "^", 1));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getSecid(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^User's DUZ is required.");
        }
        if (!store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^User's DUZ does not exist.");
        }
        String secid = store.get("VA200", duz, "205.1");
        if (secid == null || secid.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^User's SecID does not exist.");
        }
        StringBuilder sb = new StringBuilder("1");
        for (String node : new String[]{"205.1", "205.2", "205.3", "205.4", "205.5"}) {
            String v = store.get("VA200", duz, node);
            sb.append('^').append(v == null ? "" : v);
        }
        return VistaRpc.RpcResponse.single(rpc, sb.toString());
    }

    private VistaRpc.RpcResponse getXmlTranstat(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wien = req.arg(0);
        String xien = req.arg(1);
        if (wien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Blank Worksheet IEN");
        }
        if (xien.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Blank XML IEN");
        }
        String hist = store.get("DVB39617", wien, "14," + xien);
        if (hist == null || hist.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^That record has no transmission History");
        }
        String stat = VistaGlobalStore.pieceOf(hist, "^", 2);
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No current Transmission Status");
        }
        return VistaRpc.RpcResponse.single(rpc, stat);
    }

    private VistaRpc.RpcResponse getClaimType(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        List<String> out = new ArrayList<>();
        if (reqIen.isEmpty() || !store.exists("DVB3963", reqIen)) {
            out.add("INVALID REQUEST IEN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        boolean any = false;
        for (String i : store.orderIens("DVB39632")) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String v = store.get("DVB39632", i, "0");
            if (v != null && !v.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(v, "^", 1) + "^" + i);
                any = true;
            }
        }
        if (!any) {
            out.add("NO CLAIM TYPE ON FILE");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getSpclConsid(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqIen = req.arg(0);
        List<String> out = new ArrayList<>();
        if (reqIen.isEmpty() || !store.exists("DVB3963", reqIen)) {
            out.add("INVALID REQUEST IEN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        boolean any = false;
        for (String i : store.orderIens("DVB39631")) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String v = store.get("DVB39631", i, "0");
            if (v != null && !v.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(v, "^", 1) + "^" + i);
                any = true;
            }
        }
        if (!any) {
            out.add("NO SPECIAL CONSIDERATIONS ON FILE");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse githubDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^MISSING DATE");
        }
        return VistaRpc.RpcResponse.single(rpc, "0^SUCCESS");
    }

    private VistaRpc.RpcResponse githubLocation(String rpc, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        out.add(xparGet(k, "DVBAB CAPRI GITHUB LINK"));
        List<String> repos = k.xparGetListWinningEntity("PKG", "DVBAB CAPRI GITHUB REPO");
        if (repos != null) {
            for (String repo : repos) {
                if (repo == null) {
                    continue;
                }
                out.add(VistaGlobalStore.pieceOf(repo, "^", 2));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String xparGet(VistaKernelLib k, String name) {
        String v = k.xparGet("PKG", name, "1");
        return v == null ? "" : v;
    }

    private static List<String> xparGetWp(VistaKernelLib k, String name) {
        List<String> v = k.xparGetWP("PKG", name, "1");
        return v == null ? new ArrayList<>() : v;
    }

    private static List<String> paramWordProcessing(VistaGlobalStore store, String file, String ien, String field) {
        List<String> out = new ArrayList<>();
        String v = store.get(file, ien, field);
        if (v == null || v.isEmpty()) {
            return out;
        }
        String[] lines = v.split("\n", -1);
        for (String line : lines) {
            if (line == null) {
                continue;
            }
            String trimmed = line;
            while (trimmed.endsWith("\r")) {
                trimmed = trimmed.substring(0, trimmed.length() - 1);
            }
            if (trimmed.isEmpty()) {
                continue;
            }
            out.add(trimmed);
        }
        return out;
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c) && c != '.' && c != '-') {
                return false;
            }
        }
        return true;
    }
}
