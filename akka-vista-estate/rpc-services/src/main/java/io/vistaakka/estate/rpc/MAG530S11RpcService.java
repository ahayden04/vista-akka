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

public final class MAG530S11RpcService implements VistaRpcService {

    private static final String SEP_STAT = "`";
    private static final String SEP_OUT = "~";
    private static final String SEP_IN = "~";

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
                "MAGV RAD EXAM ORDER",
                "MAGV RAD STAT COMPLETE",
                "MAGV RAD STAT EXAMINED",
                "MAGV SEARCH BY ATTRIBUTE",
                "MAGV STUDY LOOKUP",
                "MAGV TRAVERSE IMAGE FILE",
                "MAGV TRAVERSE PROC REF",
                "MAGV TRAVERSE SERIES",
                "MAGV TRAVERSE SOP",
                "MAGV TRAVERSE STUDY",
                "MAGVA DEQUEUE Q MSG",
                "MAGVA FIND KEYLIST",
                "MAGVA GET A AIS ARPS AND RPFFS",
                "MAGVA GET A W KL AND AIS",
                "MAGVA GET A W KL AND AIS BY KL",
                "MAGVA GET A W KL AND AIS BY PK",
                "MAGVA GET ALL ADS",
                "MAGVA GET ALL NETWORK LOCATION",
                "MAGVA GET ALL PROVAVAILS",
                "MAGVA GET ALL PROVIDERS",
                "MAGVA GET ALL RETPOL PROV MAPS",
                "MAGVA GET ALL RETPOLS",
                "MAGVA GET ALL SITE PARAM IDS",
                "MAGVA GET ARTIFACT W KL"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGV RAD EXAM ORDER" -> radExamOrder(req, store);
            case "MAGV RAD STAT COMPLETE" -> radStatComplete(req, store);
            case "MAGV RAD STAT EXAMINED" -> radStatExamined(req, store);
            case "MAGV SEARCH BY ATTRIBUTE" -> searchByAttribute(req, store);
            case "MAGV STUDY LOOKUP" -> studyLookup(req, store);
            case "MAGV TRAVERSE IMAGE FILE" -> traverse(req, store, "2005.64");
            case "MAGV TRAVERSE PROC REF" -> traverse(req, store, "2005.6");
            case "MAGV TRAVERSE SERIES" -> traverse(req, store, "2005.62");
            case "MAGV TRAVERSE SOP" -> traverse(req, store, "2005.63");
            case "MAGV TRAVERSE STUDY" -> traverse(req, store, "2005.61");
            case "MAGVA DEQUEUE Q MSG" -> dequeueQMsg(req, store);
            case "MAGVA FIND KEYLIST" -> findKeyList(req, store);
            case "MAGVA GET A AIS ARPS AND RPFFS" -> getArtifactByToken(req, store, "KIR");
            case "MAGVA GET A W KL AND AIS" -> getArtifactByToken(req, store, "KI");
            case "MAGVA GET A W KL AND AIS BY KL" -> getArtifactByKeyList(req, store);
            case "MAGVA GET A W KL AND AIS BY PK" -> getArtifactByPk(req, store);
            case "MAGVA GET ALL ADS" -> getAllList(req, store, "2006.915");
            case "MAGVA GET ALL NETWORK LOCATION" -> getAllList(req, store, "2005.2");
            case "MAGVA GET ALL PROVAVAILS" -> getAllList(req, store, "2006.924");
            case "MAGVA GET ALL PROVIDERS" -> getAllList(req, store, "2006.917");
            case "MAGVA GET ALL RETPOL PROV MAPS" -> getAllList(req, store, "2006.923");
            case "MAGVA GET ALL RETPOLS" -> getAllList(req, store, "2006.914");
            case "MAGVA GET ALL SITE PARAM IDS" -> getAllSiteParamIds(req, store);
            case "MAGVA GET ARTIFACT W KL" -> getArtifactByToken(req, store, "K");
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- RPC 1: MAGV RAD EXAM ORDER ----
    private VistaRpc.RpcResponse radExamOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ramlc = req.arg(1);
        String radproc = req.arg(2);
        String studydat = req.arg(3);
        String racat = req.arg(4);
        String reqloc = req.arg(5);
        String reqphys = req.arg(6);
        String reason = req.arg(7);
        String misc = req.arg(8);

        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-1" + SEP_STAT + "1 error line returned.",
                    "-1001" + SEP_STAT + "Required parameter RADFN missing or invalid."));
        }
        String fmDay = VistaGlobalStore.formatFmDate(studydat);
        if (fmDay == null || fmDay.isEmpty() || fmDay.startsWith("-")) {
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-1" + SEP_STAT + "1 error line returned.",
                    "-1001" + SEP_STAT + "Illegal or non-existent STUDYDAT=\"" + studydat + "\""));
        }
        String proc1 = VistaGlobalStore.pieceOf(radproc, "^", 1);
        if (proc1.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-1" + SEP_STAT + "1 error line returned.",
                    "-1001" + SEP_STAT + "Required parameter RAPROC missing or invalid."));
        }
        String orderIen = "1";
        List<String> out = new ArrayList<>();
        out.add("0" + SEP_STAT + SEP_STAT + orderIen);
        out.add("Order created for DFN=" + dfn + " PROC=" + proc1 + " DATE=" + fmDay
                + " CAT=" + racat + " LOC=" + reqloc + " PHYS=" + reqphys
                + " REASON=" + reason + " MISC=" + misc + " RAMLC=" + ramlc);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 2: MAGV RAD STAT COMPLETE ----
    private VistaRpc.RpcResponse radStatComplete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String radpt = req.arg(0);
        String raexam1 = req.arg(1);
        String raexam2 = req.arg(2);
        String magvusr = req.arg(3);
        String magvusrdv = req.arg(4);
        String raimgtyp = req.arg(5);
        String rastdrpt = req.arg(6);
        String radxprim = req.arg(7);
        String radxscnd = req.arg(8);

        String[] required = {radpt, raexam1, raexam2, magvusr, magvusrdv, raimgtyp};
        String[] names = {"RADPT", "RAEXAM1", "RAEXAM2", "MAGVUSR", "MAGVUSRDV", "RAIMGTYP"};
        for (int i = 0; i < required.length; i++) {
            if (required[i] == null || required[i].isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of(
                        "-1" + SEP_STAT + "Required parameter " + names[i] + " missing or invalid."));
            }
        }
        String raexam = radpt + "^" + raexam1 + "^" + raexam2;
        List<String> out = new ArrayList<>();
        out.add("0" + SEP_STAT + SEP_STAT + "1");
        out.add("Exam " + raexam + " marked complete by " + magvusr
                + " site=" + magvusrdv + " imgtyp=" + raimgtyp
                + " stdrpt=" + rastdrpt + " prim=" + radxprim + " scnd=" + radxscnd);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 3: MAGV RAD STAT EXAMINED ----
    private VistaRpc.RpcResponse radStatExamined(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String radfn = req.arg(0);
        String raexam1 = req.arg(1);
        String raexam2 = req.arg(2);
        String magvusr = req.arg(3);
        String magvusrdv = req.arg(4);
        String raimgtyp = req.arg(5);

        String[] required = {radfn, raexam1, raexam2, magvusr, magvusrdv, raimgtyp};
        String[] names = {"RADFN", "RAEXAM1", "RAEXAM2", "MAGVUSR", "MAGVUSRDV", "RAIMGTYP"};
        for (int i = 0; i < required.length; i++) {
            if (required[i] == null || required[i].isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of(
                        "-1" + SEP_STAT + "Required parameter " + names[i] + " missing or invalid."));
            }
        }
        String raexam = radfn + "^" + raexam1 + "^" + raexam2;
        List<String> out = new ArrayList<>();
        out.add("0" + SEP_STAT + SEP_STAT + "1");
        out.add("Exam " + raexam + " marked examined by " + magvusr
                + " site=" + magvusrdv + " imgtyp=" + raimgtyp);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 4: MAGV SEARCH BY ATTRIBUTE ----
    private VistaRpc.RpcResponse searchByAttribute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String file = req.arg(0);
        String attsary = req.arg(1);
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1" + SEP_STAT + "No file specified"));
        }
        String prefix = file.length() >= 4 ? file.substring(0, 4) : file;
        if (!"2005".equals(prefix) && !"2006".equals(prefix)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-12" + SEP_STAT + "File not in valid search range"));
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SEP_STAT + SEP_STAT + "0");
        if (attsary != null && !attsary.isEmpty()) {
            out.add("Search on file " + file + " attributes=" + attsary);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 5: MAGV STUDY LOOKUP ----
    private VistaRpc.RpcResponse studyLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String casenumb = req.arg(0);
        String imgsvc = req.arg(1);
        String pnamedcm = req.arg(2);
        String piddcm = req.arg(3);
        String pdobdcm = req.arg(4);
        String psexdcm = req.arg(5);
        String picndcm = req.arg(6);

        if (casenumb == null || casenumb.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1~Case number not specified");
        }
        if (imgsvc == null || imgsvc.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1~INVALID IMAGE SERVICE");
        }
        List<String> iens = store.searchByNamePrefix("DPT", casenumb, 1);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1~Case number not found");
        }
        String dfn = iens.get(0);
        String site = imgsvc;
        StringBuilder sb = new StringBuilder();
        sb.append("0~").append(dfn).append("~").append(site);
        sb.append("~").append(pidCheck(store, dfn, pnamedcm, piddcm, pdobdcm, psexdcm, picndcm));
        return VistaRpc.RpcResponse.single(rpc, sb.toString());
    }

    private String pidCheck(VistaGlobalStore store, String dfn, String pnamedcm, String piddcm,
                            String pdobdcm, String psexdcm, String picndcm) {
        String name = store.get("DPT", dfn, "0");
        String nm = VistaGlobalStore.pieceOf(name, "^", 1);
        String ss = VistaGlobalStore.pieceOf(name, "^", 9);
        String db = VistaGlobalStore.pieceOf(name, "^", 3);
        String sx = VistaGlobalStore.pieceOf(name, "^", 2);
        StringBuilder sb = new StringBuilder();
        sb.append("0").append(SEP_OUT);
        sb.append(matchOrEmpty(nm, pnamedcm)).append(SEP_OUT);
        sb.append(matchOrEmpty(ss, piddcm)).append(SEP_OUT);
        sb.append(matchOrEmpty(db, pdobdcm)).append(SEP_OUT);
        sb.append(matchOrEmpty(sx, psexdcm)).append(SEP_OUT);
        sb.append(matchOrEmpty("", picndcm));
        return sb.toString();
    }

    private String matchOrEmpty(String actual, String expected) {
        if (expected == null || expected.isEmpty()) {
            return "1";
        }
        return actual != null && actual.equalsIgnoreCase(expected) ? "1" : "0";
    }

    // ---- RPCs 6-10: TRAVERSE ----
    private VistaRpc.RpcResponse traverse(VistaRpc.RpcRequest req, VistaGlobalStore store, String file) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String dir = req.arg(1);
        String childIen = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("0" + SEP_STAT + SEP_STAT + "0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (!store.exists(file, ien)) {
            out.add("-7" + SEP_STAT + "IEN " + ien + " not found in file " + file);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String d = (dir == null || dir.isEmpty()) ? "1" : dir;
        List<String> children = store.orderIens(file);
        List<String> filtered = new ArrayList<>();
        if (children != null) {
            for (String c : children) {
                if (c != null && !c.isEmpty()) {
                    filtered.add(c);
                }
            }
        }
        int start = 0;
        if (childIen != null && !childIen.isEmpty()) {
            int idx = filtered.indexOf(childIen);
            if (idx >= 0) {
                start = "1".equals(d) ? idx + 1 : idx - 1;
            }
        }
        if (start < 0 || start >= filtered.size()) {
            out.add("0" + SEP_STAT + SEP_STAT + "0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String next = filtered.get(start);
        out.add("0" + SEP_STAT + SEP_STAT + "1");
        out.add(next);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 11: MAGVA DEQUEUE Q MSG ----
    private VistaRpc.RpcResponse dequeueQMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String param = req.arg(0);
        String queue = VistaGlobalStore.pieceOf(param, "^", 1);
        String groupId = VistaGlobalStore.pieceOf(param, "^", 2);
        if (queue == null || queue.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Input parameter QUEUE is required."));
        }
        List<String> iens = store.orderIens("MAG20061");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("1" + SEP_STAT + SEP_STAT + "0"));
        }
        for (String ien : iens) {
            String q = store.get("MAG20061", ien, "0");
            String qQueue = VistaGlobalStore.pieceOf(q, "^", 1);
            String qGroup = VistaGlobalStore.pieceOf(q, "^", 2);
            if (!queue.equals(qQueue)) {
                continue;
            }
            if (groupId != null && !groupId.isEmpty() && !"*".equals(groupId)) {
                if (!groupId.equals(qGroup)) {
                    continue;
                }
            }
            List<String> out = new ArrayList<>();
            out.add("1" + SEP_STAT + SEP_STAT + ien);
            out.add(q);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("1" + SEP_STAT + SEP_STAT + "0"));
    }

    // ---- RPC 12: MAGVA FIND KEYLIST ----
    private VistaRpc.RpcResponse findKeyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String klist = req.arg(0);
        List<String> out = new ArrayList<>();
        if (klist == null || klist.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String[] keys = klist.split("\\^");
        Map<String, Integer> found = new LinkedHashMap<>();
        int count = 0;
        for (String key : keys) {
            if (key == null || key.isEmpty()) {
                continue;
            }
            count++;
            List<String> iens = store.orderIens("MAG20061");
            if (iens == null) {
                continue;
            }
            for (String ien : iens) {
                String val = store.get("MAG20061", ien, "0");
                if (val != null && val.contains(key)) {
                    found.merge(ien, 1, Integer::sum);
                }
            }
        }
        out.add("1" + SEP_STAT + SEP_STAT + found.size());
        for (Map.Entry<String, Integer> e : found.entrySet()) {
            if (e.getValue() == count) {
                out.add(e.getKey());
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPCs 13, 14, 24: GET ARTIFACT BY TOKEN ----
    private VistaRpc.RpcResponse getArtifactByToken(VistaRpc.RpcRequest req, VistaGlobalStore store, String flags) {
        String rpc = req.rpcName();
        String token = req.arg(0);
        List<String> out = new ArrayList<>();
        if (token == null || token.isEmpty()) {
            out.add("-1^Token is empty.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> iens = store.orderIens("MAG20061");
        String artifactIen = null;
        if (iens != null) {
            for (String ien : iens) {
                String val = store.get("MAG20061", ien, "0");
                if (val != null && val.contains(token)) {
                    artifactIen = ien;
                    break;
                }
            }
        }
        if (artifactIen == null) {
            out.add("0" + SEP_STAT + "Artifact not found for token " + token);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1" + SEP_STAT + SEP_STAT + artifactIen);
        out.add("Artifact " + artifactIen + " token=" + token + " flags=" + flags);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 15: MAGVA GET A W KL AND AIS BY KL ----
    private VistaRpc.RpcResponse getArtifactByKeyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String klist = req.arg(0);
        List<String> out = new ArrayList<>();
        if (klist == null || klist.isEmpty()) {
            out.add("0^^3");
            out.add("<?xml version=\"1.0\" encoding=\"utf-8\"?>");
            out.add("<ARTIFACTS>");
            out.add("</ARTIFACTS>");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> iens = store.orderIens("MAG20061");
        int cnt = 0;
        if (iens != null) {
            for (String ien : iens) {
                String val = store.get("MAG20061", ien, "0");
                if (val != null && val.contains(klist)) {
                    cnt++;
                    out.add(ien);
                }
            }
        }
        out.add(0, "1" + SEP_STAT + SEP_STAT + cnt);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPC 16: MAGVA GET A W KL AND AIS BY PK ----
    private VistaRpc.RpcResponse getArtifactByPk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("0" + SEP_STAT + "IEN missing");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        // GAKLAISP^MAGVAG02 -> ISAFTDEL check, then GAFTBYID^MAGVAG04.
        // If artifact does not exist in ARTIFACT file (#2006.916), GAFTBYID fails
        // with "The entry does not exist."
        if (!store.exists("MAG2006.916", ien) && !store.exists("MAG20061", ien)) {
            out.add("-1^Error getting values: The entry does not exist.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String val = store.get("MAG2006.916", ien, "0");
        if (val == null) {
            val = store.get("MAG20061", ien, "0");
        }
        out.add("1" + SEP_STAT + SEP_STAT + ien);
        out.add(val == null ? "" : val);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- RPCs 17-22: GET ALL LIST (GALLLST^MAGVAF03) ----
    private VistaRpc.RpcResponse getAllList(VistaRpc.RpcRequest req, VistaGlobalStore store, String file) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        String global = "MAG" + file;
        List<String> iens = store.orderIens(global);
        if (iens == null) {
            out.add("0" + SEP_STAT + "Error getting the list");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> rows = new ArrayList<>();
        int cnt = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String val = store.get(global, ien, "0");
            if (val == null) {
                val = "";
            }
            cnt++;
            rows.add(ien + "^" + val);
        }
        out.add("0" + SEP_STAT + SEP_STAT + cnt);
        out.add(headerFor(file));
        out.addAll(rows);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String headerFor(String file) {
        return switch (file) {
            case "2006.915" -> "IEN^RETENTION POLICY^ARTIFACT TYPE^ARTIFACT FORMAT^FILE EXTENSION^ACTIVE";
            case "2005.2" -> "IEN^NETWORK LOCATION^PLACE^PHYSICAL REFERENCE^TOTAL SPACE^SPACE USED^FREE SPACE^Reachability Status^READ ONLY^STORAGE TYPE^HASH SUBDIRECTORY^Site supports 'ABSTRACT' files^Site supports 'FULL' files^Site supports 'BIG' files^TEXT^Site supports 'DICOM' files^Type of data compression^User name^Password^MAINTAINCONNECTION^MAX # RETRY ON CONNECT^MAX # RETRY ON TRANSMIT^Syntax for physical name^SUBDIRECTORY^RETENTION PERIOD^LAST PURGE DATE^SITE^ROUTER^TIME OFFLINE^MUSE SITE #^MUSE VERSION #^GROUP MEMBER";
            case "2006.924" -> "IEN^STORAGE PROVIDER^SOURCE PLACE^START TIME^END TIME";
            case "2006.917" -> "IEN^STORAGE PLACE^STORAGE PROVIDER TYPE^ACTIVE^ARCHIVE^PRIMARY STORAGE^WRITABLE";
            case "2006.923" -> "IEN^RETENTION POLICY^STORAGE PROVIDER^SOURCE PLACE^SYNCHRONOUS^OFFSITE";
            case "2006.914" -> "IEN^DISPLAY NAME^ARCHIVE DURATION YEARS^ARCHIVE DURATION TRIGGER^MINIMUM ARCHIVE COPIES^MINIMUM OFFSITE COPIES^BUSINESS KEY^ACTIVE";
            default -> "IEN^VALUE^FILE=" + file;
        };
    }

    // ---- RPC 23: MAGVA GET ALL SITE PARAM IDS ----
    private VistaRpc.RpcResponse getAllSiteParamIds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        String file = "2006.1";
        String global = "MAG" + file;
        List<String> iens = store.orderIens(global);
        if (iens == null) {
            out.add("0" + SEP_STAT + "Error getting values");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        List<String> rows = new ArrayList<>();
        int cnt = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get(global, ien, "0");
            if (node0 == null) {
                node0 = "";
            }
            String instName = VistaGlobalStore.pieceOf(node0, "^", 1);
            String station = VistaGlobalStore.pieceOf(node0, "^", 2);
            String netUser = store.get(global, ien, "50");
            String netPass = store.get(global, ien, "51");
            if (netUser == null) {
                netUser = "";
            }
            if (netPass == null) {
                netPass = "";
            }
            cnt++;
            rows.add(ien + "^" + station + "^" + station + "^" + instName
                    + "^" + netUser + "^" + netPass);
        }
        out.add("0" + SEP_STAT + SEP_STAT + cnt);
        out.add("IEN^Site IEN^Site Number^Site Name^Net UserName^Net Password");
        out.addAll(rows);
        return VistaRpc.RpcResponse.array(rpc, out);
    }
}