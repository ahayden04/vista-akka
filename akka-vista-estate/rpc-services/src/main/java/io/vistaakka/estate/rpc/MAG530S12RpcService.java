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

public final class MAG530S12RpcService implements VistaRpcService {

    private static final String DELIM = "^";
    private static final String RESDEL = "`";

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
                "MAGVA GET CWL",
                "MAGVA GET JUKEBOX WL",
                "MAGVA GET KEYLIST",
                "MAGVA GET NET LOC DETAILS",
                "MAGVA PEEK Q MSG",
                "MAGVC WI GET",
                "MAGVC WI LIST",
                "MAG DICOM FILEMAN GET",
                "MAG DICOM GET ACN PREFIX",
                "MAG DICOM GET AGENCY",
                "MAG DICOM GET CON DATA",
                "MAG DICOM GET PT ID DASHES",
                "MAG DICOM IMAGE PROCESSING",
                "MAG DICOM P350 GET NEXT TO FIX",
                "MAG DICOM PATIENT LOOKUP",
                "MAG OLU CONSULT",
                "MAGG LOG ERROR TEXT",
                "MAGN LOG IMAGE ACCESS BY IEN",
                "MAGOGLU",
                "MAG DICOM FIND LOCATION",
                "MAG DICOM GET IMAGE GROUP",
                "MAG DICOM GET LAB IMAGES",
                "MAG DICOM P350 GET BASIC IMAGE",
                "MAG DICOM P350 MAKE LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAGVA GET CWL" -> getCwl(req, store);
            case "MAGVA GET JUKEBOX WL" -> getJbxWl(req, store);
            case "MAGVA GET KEYLIST" -> getKeyList(req, store);
            case "MAGVA GET NET LOC DETAILS" -> getNetLocDetails(req, store);
            case "MAGVA PEEK Q MSG" -> peekQMsg(req, store);
            case "MAGVC WI GET" -> wiGet(req, store);
            case "MAGVC WI LIST" -> wiList(req, store);
            case "MAG DICOM FILEMAN GET" -> fmGet(req, store);
            case "MAG DICOM GET ACN PREFIX" -> acnPrefix(req, store);
            case "MAG DICOM GET AGENCY" -> agency(req);
            case "MAG DICOM GET CON DATA" -> gmrCData(req, store);
            case "MAG DICOM GET PT ID DASHES" -> dashes(req, store);
            case "MAG DICOM IMAGE PROCESSING" -> imageProcessing(req);
            case "MAG DICOM P350 GET NEXT TO FIX" -> p350GetNext(req, store);
            case "MAG DICOM PATIENT LOOKUP" -> patLkup(req, store);
            case "MAG OLU CONSULT" -> conLu(req, store);
            case "MAGG LOG ERROR TEXT" -> logError(req);
            case "MAGN LOG IMAGE ACCESS BY IEN" -> logAct(req);
            case "MAGOGLU" -> grp(req, store);
            case "MAG DICOM FIND LOCATION" -> findLoc(req, store);
            case "MAG DICOM GET IMAGE GROUP" -> grpImg(req, store);
            case "MAG DICOM GET LAB IMAGES" -> labImages(req);
            case "MAG DICOM P350 GET BASIC IMAGE" -> p350Image(req, store);
            case "MAG DICOM P350 MAKE LIST" -> p350MakeList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getCwl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String instIen = req.arg(0);
        String station = req.arg(1);
        String place = "";
        if (!instIen.isEmpty()) {
            place = instIen;
            if (place.isEmpty() || !place.matches("\\d+")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + DELIM + "Invalid INSTITUTION IEN");
            }
        }
        if (!station.isEmpty() && place.isEmpty()) {
            List<String> hits = store.searchByNamePrefix("DIC4", station, 1);
            if (hits.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-1" + DELIM + "Invalid STATION NUMBER: " + station);
            }
            place = hits.get(0);
        }
        if (place.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1" + DELIM + "STATION NUMBER or INSTITUTION IEN is required");
        }
        String cwl = store.get("MAG2005", place, "CWL");
        if (cwl == null || cwl.isEmpty()) {
            cwl = store.get("MAG2005", place, "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1" + DELIM + DELIM + (cwl == null ? "" : cwl));
    }

    private VistaRpc.RpcResponse getJbxWl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String instIen = req.arg(0);
        String station = req.arg(1);
        String place = "";
        if (!instIen.isEmpty()) {
            place = instIen;
            if (!place.matches("\\d+")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + DELIM + "Invalid INSTITUTION IEN");
            }
        }
        if (!station.isEmpty() && place.isEmpty()) {
            List<String> hits = store.searchByNamePrefix("DIC4", station, 1);
            if (hits.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-1" + DELIM + "Invalid STATION NUMBER: " + station);
            }
            place = hits.get(0);
        }
        if (place.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1" + DELIM + "STATION NUMBER or INSTITUTION IEN is required");
        }
        String jbx = store.get("MAG2005", place, "JBX");
        if (jbx == null || jbx.isEmpty()) {
            jbx = store.get("MAG2005", place, "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1" + DELIM + DELIM + (jbx == null ? "" : jbx));
    }

    private VistaRpc.RpcResponse getKeyList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magda = req.arg(0);
        if (magda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1" + DELIM + "Error getting the list: The input parameter that identifies the IENS is missing or invalid.");
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        String sub = store.get("MAG2005", magda, "KL");
        if (sub != null && !sub.isEmpty()) {
            String[] parts = sub.split("\\^", -1);
            for (String p : parts) {
                if (p.isEmpty()) {
                    continue;
                }
                cnt++;
                lines.add(p);
            }
        }
        List<String> out = new ArrayList<>();
        out.add("1" + DELIM + DELIM + cnt);
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getNetLocDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nlocIen = req.arg(0);
        if (nlocIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + DELIM + "NETWORK LOCATION IEN is required.");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String physRef = diqI(k, "2005.2", nlocIen, "1");
        String user = diqI(k, "2005.2", nlocIen, "15");
        String pass = diqI(k, "2005.2", nlocIen, "16");
        String opStat = diqI(k, "2005.2", nlocIen, "5");
        String place = diqI(k, "2005.2", nlocIen, ".04");
        List<String> out = new ArrayList<>();
        out.add("0" + DELIM + DELIM + "1");
        out.add("PHYSICAL REFERENCE" + DELIM + "USER NAME" + DELIM + "PASSWORD" + DELIM
                + "OPERATIONAL STATUS" + DELIM + "PLACE");
        out.add(nz(physRef) + DELIM + nz(user) + DELIM + nz(pass) + DELIM + nz(opStat) + DELIM + nz(place));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse peekQMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String queue = req.arg(0);
        String groupId = req.arg(1);
        if (queue.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + DELIM + "Input parameter QUEUE is required.");
        }
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String q = store.piece("MAG2005", ien, "0", 1);
            if (!queue.equals(q)) {
                continue;
            }
            String gid = store.piece("MAG2005", ien, "0", 2);
            if (!groupId.isEmpty() && !"*".equals(groupId) && !groupId.equals(gid)) {
                continue;
            }
            String msg = store.get("MAG2005", ien, "1");
            List<String> out = new ArrayList<>();
            out.add("1" + DELIM + DELIM + ien);
            if (msg != null && !msg.isEmpty()) {
                out.add(msg);
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + DELIM + "No message found");
    }

    private VistaRpc.RpcResponse wiGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1`Invalid user service account.");
        }
        String wiIen = req.arg(0);
        String stat = req.arg(1);
        if (wiIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1`Work Item IEN required.");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2`No expected status");
        }
        String status = store.get("MAG2005", wiIen, "3");
        List<String> out = new ArrayList<>();
        out.add("1" + DELIM + DELIM + nz(status));
        String tags = store.get("MAG2005", wiIen, "4");
        if (tags != null && !tags.isEmpty()) {
            out.add(tags);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse wiList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        String limitStr = req.arg(1);
        String lastIen = req.arg(2);
        int limit = 100;
        try {
            if (!limitStr.isEmpty()) {
                limit = Integer.parseInt(limitStr.trim());
            }
        } catch (NumberFormatException e) {
            limit = 100;
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String scien = k.dicFind(2006.9412, "StorageCommit", 1).stream().findFirst().orElse("");
        List<String> iens = store.orderIens("MAG2005");
        List<String> out = new ArrayList<>();
        int counter = 0;
        boolean started = lastIen.isEmpty();
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(lastIen)) {
                    started = true;
                }
                continue;
            }
            if (counter >= limit) {
                break;
            }
            String status = store.get("MAG2005", ien, "3");
            String host = store.get("MAG2005", ien, "4");
            if (!hostname.isEmpty() && host != null && !host.contains(hostname)) {
                continue;
            }
            counter++;
            out.add(ien + DELIM + nz(status) + DELIM + nz(host));
        }
        List<String> result = new ArrayList<>();
        result.add("0" + RESDEL + counter);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse fmGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String d0 = req.arg(1);
        String field = req.arg(2);
        if (file.isEmpty() || d0.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String global = mapFileToGlobal(file);
        String val = store.get(global, d0, field);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(val));
    }

    private VistaRpc.RpcResponse acnPrefix(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("MAG2005", "1", "ANPREFIX");
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(val));
    }

    private VistaRpc.RpcResponse agency(VistaRpc.RpcRequest req) {
        String ag = req.site();
        if (ag == null || "va-east".equals(ag)) {
            ag = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(ag));
    }

    private VistaRpc.RpcResponse gmrCData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gmrcien = req.arg(0);
        String field = req.arg(1);
        String format = req.arg(2);
        if (gmrcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,GMRCIEN required");
        }
        if (field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (format.isEmpty()) {
            format = "E";
        }
        String val = store.get("GMR1208", gmrcien, field);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(val));
    }

    private VistaRpc.RpcResponse dashes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("MAG2005", "1", "DASHES");
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(val));
    }

    private VistaRpc.RpcResponse imageProcessing(VistaRpc.RpcRequest req) {
        String countStr = req.arg(0);
        if (countStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        int count = 0;
        try {
            count = Integer.parseInt(countStr.trim());
        } catch (NumberFormatException e) {
            count = 0;
        }
        List<String> out = new ArrayList<>();
        out.add("1" + DELIM + DELIM + count);
        for (int i = 1; i <= count; i++) {
            String op = req.arg(i);
            if (op.isEmpty()) {
                continue;
            }
            String opcode = VistaGlobalStore.pieceOf(op, "|", 1);
            out.add(opcode + DELIM + "OK");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse p350GetNext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String status = store.get("MAG2005", ien, "C");
            if ("UNKNOWN".equals(status)) {
                String data = store.get("MAG2005", ien, "0");
                return VistaRpc.RpcResponse.single(req.rpcName(), nz(data));
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse patLkup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        List<String> hits = store.searchByNamePrefix("DPT", input, 300);
        List<String> out = new ArrayList<>();
        out.add(String.valueOf(hits.size()));
        for (String dfn : hits) {
            String name = store.piece("DPT", dfn, "0", 1);
            String dob = store.piece("DPT", dfn, "0", 3);
            String ssn = store.piece("DPT", dfn, "0", 9);
            String sex = store.piece("DPT", dfn, "0", 2);
            String dod = store.piece("DPT", dfn, "0", 351);
            String sensitive = store.get("DPT", dfn, "SENS");
            out.add(dfn + DELIM + nz(name) + DELIM + nz(dob) + DELIM + nz(ssn) + DELIM
                    + nz(sex) + DELIM + nz(dod) + DELIM + nz(sensitive));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse conLu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magin = req.arg(0);
        if (magin.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        String magien = VistaGlobalStore.pieceOf(magin, DELIM, 1);
        if (magien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        String sub = store.get("MAG2005", magien, "2");
        if (sub != null && !sub.isEmpty()) {
            String[] parts = sub.split("\\^", -1);
            for (String p : parts) {
                if (p.isEmpty()) {
                    continue;
                }
                count++;
                out.add("B2^" + p);
            }
        }
        List<String> result = new ArrayList<>();
        result.add("1^" + count);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse logError(VistaRpc.RpcRequest req) {
        String text = req.arg(0);
        if (text.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Error text saved to Session file");
    }

    private VistaRpc.RpcResponse logAct(VistaRpc.RpcRequest req) {
        List<String> out = new ArrayList<>();
        int idx = 0;
        while (true) {
            String param = req.arg(idx);
            if (param.isEmpty()) {
                break;
            }
            String ien = VistaGlobalStore.pieceOf(param, DELIM, 1);
            out.add(ien + "^1^OK");
            idx++;
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse grp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magmess = req.arg(0);
        String magog = VistaGlobalStore.pieceOf(magmess, DELIM, 1).trim();
        if (magog.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (!store.exists("MAG2005", magog)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String sub = store.get("MAG2005", magog, "1");
        if (sub == null || sub.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ERROR: There are NO Images defined for this Group");
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        String[] parts = sub.split("\\^", -1);
        for (String p : parts) {
            if (p.isEmpty()) {
                continue;
            }
            count++;
            out.add("B2^" + p);
        }
        List<String> result = new ArrayList<>();
        result.add("1^" + count);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse findLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid location \"\".");
        }
        List<String> hits = store.searchByNamePrefix("DIC4", name, 1);
        if (hits.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid location \"" + name + "\".");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), hits.get(0));
    }

    private VistaRpc.RpcResponse grpImg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid IEN");
        }
        List<String> out = new ArrayList<>();
        int i = 0;
        String sub = store.get("MAG2005", d0, "1");
        if (sub != null && !sub.isEmpty()) {
            String[] parts = sub.split("\\^", -1);
            for (String p : parts) {
                if (p.isEmpty()) {
                    continue;
                }
                i++;
                out.add(p);
            }
        }
        List<String> result = new ArrayList<>();
        result.add(String.valueOf(i));
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse labImages(VistaRpc.RpcRequest req) {
        String lrdfn = req.arg(0);
        String lrss = req.arg(1);
        String lri = req.arg(2);
        if (lrdfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,LRDFN required and may not be null");
        }
        if (lrss.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,LRSS required");
        }
        if (lri.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,LRI required and may not be null");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "-4,Patient has no Anatomic Pathology (CY, EM, or SR) images");
    }

    private VistaRpc.RpcResponse p350Image(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid IEN (" + d0 + ")");
        }
        if (store.exists("MAG2005", d0)) {
            String deleted = store.get("MAG2005", d0, "DEL");
            if (deleted != null && !deleted.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-3,Image #" + d0 + " has been deleted.");
            }
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No data for \"" + d0 + "\".");
        }
        List<String> out = new ArrayList<>();
        int i = 0;
        String node = store.get("MAG2005", d0, "0");
        if (node != null && !node.isEmpty()) {
            String[] parts = node.split("\\^", -1);
            for (int k = 0; k < parts.length; k++) {
                i++;
                out.add((k + 1) + DELIM + parts[k]);
            }
        }
        List<String> result = new ArrayList<>();
        result.add(String.valueOf(i));
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse p350MakeList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String maxStr = req.arg(0);
        String magien = req.arg(1);
        int maxCount = 1000;
        try {
            if (!maxStr.isEmpty()) {
                maxCount = Integer.parseInt(maxStr.trim());
            }
        } catch (NumberFormatException e) {
            maxCount = 1000;
        }
        List<String> iens = store.orderIens("MAG2005");
        List<String> out = new ArrayList<>();
        int count = 0;
        boolean started = magien.isEmpty();
        for (String ien : iens) {
            if (!started) {
                if (ien.equals(magien)) {
                    started = true;
                }
                continue;
            }
            if (count >= maxCount) {
                break;
            }
            count++;
            out.add(ien);
        }
        List<String> result = new ArrayList<>();
        result.add("1" + DELIM + DELIM + count);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private static String diqI(VistaKernelLib k, String file, String ien, String field) {
        try {
            String v = k.diqGet1(file, ien, field, "I");
            return v == null ? "" : v;
        } catch (RuntimeException e) {
            return "";
        }
    }

    private static String mapFileToGlobal(String file) {
        return switch (file) {
            case "2" -> "DPT";
            case "4" -> "DIC4";
            case "123" -> "GMR1208";
            case "2005" -> "MAG2005";
            case "2005.2" -> "MAG2005";
            case "2006.1" -> "MAG2005";
            case "2006.913" -> "MAG2005";
            case "2006.927" -> "MAG2005";
            case "2006.928" -> "MAG2005";
            case "2006.941" -> "MAG2005";
            default -> "MAG2005";
        };
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}