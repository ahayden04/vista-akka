package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S02RpcService implements VistaRpcService {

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
            "MAG DICOM GET IMAGING TYPES",
            "MAG DICOM GET LAB BY DATE",
            "MAG DICOM GET LAB BY PAT",
            "MAG DICOM GET LAB NEXT LRDFN",
            "MAG DICOM GET LAB PAT DFN",
            "MAG DICOM GET LAB PAT LRDFN",
            "MAG DICOM GET PATIENT",
            "MAG DICOM GET PATIENT VITALS",
            "MAG DICOM GET PLACE",
            "MAG DICOM GET PROCESS ID",
            "MAG DICOM GET PT SENSITIVITY",
            "MAG DICOM GET RAD CAMERA",
            "MAG DICOM GET RAD CPT MOD",
            "MAG DICOM GET RAD DX CODE",
            "MAG DICOM GET RAD FILM",
            "MAG DICOM GET RAD ORDERS",
            "MAG DICOM GET RAD PERSON",
            "MAG DICOM GET RAD RPT INFO",
            "MAG DICOM GET UID ROOT",
            "MAG DICOM GET UID TABLE",
            "MAG DICOM GET USERNAME",
            "MAG DICOM GET VERSION",
            "MAG DICOM GET XMIT STATS",
            "MAG DICOM HL7 POINTER ACTION"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG DICOM GET IMAGING TYPES" -> imagingTypes(rpc, store);
            case "MAG DICOM GET LAB BY DATE" -> labByDate(rpc, req, store);
            case "MAG DICOM GET LAB BY PAT" -> labByPat(rpc, req, store);
            case "MAG DICOM GET LAB NEXT LRDFN" -> labNextLrdfn(rpc, req, store);
            case "MAG DICOM GET LAB PAT DFN" -> labPatDfn(rpc, req, store);
            case "MAG DICOM GET LAB PAT LRDFN" -> labPatLrdfn(rpc, req, store);
            case "MAG DICOM GET PATIENT" -> patient(rpc, req, store);
            case "MAG DICOM GET PATIENT VITALS" -> patientVitals(rpc, req, store);
            case "MAG DICOM GET PLACE" -> place(rpc, req, store);
            case "MAG DICOM GET PROCESS ID" -> processId(rpc);
            case "MAG DICOM GET PT SENSITIVITY" -> sensitivity(rpc, req, store);
            case "MAG DICOM GET RAD CAMERA" -> radLookup(rpc, req, store, "78.6");
            case "MAG DICOM GET RAD CPT MOD" -> radCptMod(rpc, req, store);
            case "MAG DICOM GET RAD DX CODE" -> radLookup(rpc, req, store, "78.3");
            case "MAG DICOM GET RAD FILM" -> radLookup(rpc, req, store, "78.4");
            case "MAG DICOM GET RAD ORDERS" -> radOrders(rpc, req, store);
            case "MAG DICOM GET RAD PERSON" -> radPerson(rpc, req, store);
            case "MAG DICOM GET RAD RPT INFO" -> radRptInfo(rpc, req, store);
            case "MAG DICOM GET UID ROOT" -> uidRoot(rpc, store);
            case "MAG DICOM GET UID TABLE" -> uidTable(rpc, req, store);
            case "MAG DICOM GET USERNAME" -> username(rpc, req, store);
            case "MAG DICOM GET VERSION" -> version(rpc, store);
            case "MAG DICOM GET XMIT STATS" -> xmitStats(rpc, req, store);
            case "MAG DICOM HL7 POINTER ACTION" -> hl7Pointer(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- GRADUATED: MAG DICOM GET IMAGING TYPES (VALIMGT^MAGDRPC8) ----
    private VistaRpc.RpcResponse imagingTypes(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int n = 1;
        String x = "";
        while (!(x = store.treeOrder("RA", 1, "79.2", "C", x)).isEmpty()) {
            n++;
            out.add("RAD^" + x);
        }
        x = "";
        while (!(x = store.treeOrder("MAG", 1, "2005.84", "C", x)).isEmpty()) {
            n++;
            out.add("CON^" + x);
        }
        x = "";
        while (!(x = store.treeOrder("MAG", 1, "2005.85", "C", x)).isEmpty()) {
            n++;
            out.add("CON PROC^" + x);
        }
        out.add(0, String.valueOf(n - 1));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ---- GRADUATED: MAG DICOM GET LAB BY DATE (DATE^MAGDRPCG) ----
    private VistaRpc.RpcResponse labByDate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sub = req.arg(0), sort = req.arg(1), lrss = req.arg(2), date = req.arg(3), lrdfn = req.arg(4), lri = req.arg(5);
        if (sub.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,SUBSCRIPT LEVEL required");
        if (sort.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-2,SORTORDER required");
        if (lrss.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-3,LRSS required");
        if (date.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-4,DATE required and may not be null");
        if (lrdfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-5,LRDFN required and may not be null");
        if (lri.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-6,LRI required and may not be null");
        if (!sub.equals("1") && !sub.equals("2") && !sub.equals("3")) {
            return VistaRpc.RpcResponse.single(rpc, "-7,SUBSCRIPT LEVEL must be either 1, 2, or 3, not \"" + sub + "\"");
        }
        int dir;
        if (sort.equals("ASCENDING")) {
            dir = 1;
        } else if (sort.equals("DESCENDING")) {
            dir = -1;
            if (date.equals("0")) date = "";
            if (lrdfn.equals("0")) lrdfn = "";
            if (lri.equals("0")) lri = "";
        } else {
            return VistaRpc.RpcResponse.single(rpc, "-8,SORTORDER must be either ASCENDING or DESCENDING, not \"" + sort + "\"");
        }
        String lro = "A" + lrss;
        String result;
        if (sub.equals("1")) {
            result = store.treeOrder("LR", dir, lro, date);
        } else if (sub.equals("2")) {
            result = store.treeOrder("LR", dir, lro, date, lrdfn);
        } else {
            result = store.treeOrder("LR", dir, lro, date, lrdfn, lri);
        }
        return VistaRpc.RpcResponse.single(rpc, nz(result));
    }

    private VistaRpc.RpcResponse labByPat(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(0), lrdfn = req.arg(1), lrssList = req.arg(2), beg = req.arg(3), end = req.arg(4);
        if (sort.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,SORTORDER required");
        if (lrdfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-2,LRDFN required and may not be null");
        if (lrssList.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-3,List of LRSS values is required");
        if (beg.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-4,BEGDATE required and may not be null");
        if (end.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-5,ENDDATE required and may not be null");
        if (!sort.equals("ASCENDING") && !sort.equals("DESCENDING")) {
            return VistaRpc.RpcResponse.single(rpc, "-6,SORTORDER must be either ASCENDING or DESCENDING, not \"" + sort + "\"");
        }
        List<String> out = new ArrayList<>();
        String[] lrssArr = lrssList.split("\\^");
        for (String lrss : lrssArr) {
            if (lrss.isEmpty()) continue;
            List<String> iens = store.orderIens("LR" + lrdfn + "^" + lrss);
            for (String i : iens) {
                if (sort.equals("ASCENDING") && i.compareTo(beg) < 0) continue;
                if (sort.equals("DESCENDING") && i.compareTo(end) > 0) continue;
                out.add(lrdfn + "^" + lrss + "^" + i);
            }
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse labNextLrdfn(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(0), lrdfn = req.arg(1), lrssList = req.arg(2);
        if (sort.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,SORTORDER required");
        if (lrdfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-2,LRDFN required and may not be null");
        if (!lrdfn.matches("\\d+")) return VistaRpc.RpcResponse.single(rpc, "-3,LRDFN must be a numeric value, not \"" + lrdfn + "\"");
        if (!sort.equals("ASCENDING") && !sort.equals("DESCENDING")) {
            return VistaRpc.RpcResponse.single(rpc, "-4,SORTORDER must be either ASCENDING or DESCENDING, not \"" + sort + "\"");
        }
        if (lrssList.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-5,List of LRSS values is required");
        List<String> all = store.orderIens("LR");
        String[] lrssArr = lrssList.split("\\^");
        String found = "0";
        for (String ien : all) {
            if (sort.equals("ASCENDING") && ien.compareTo(lrdfn) <= 0) continue;
            if (sort.equals("DESCENDING") && ien.compareTo(lrdfn) >= 0) continue;
            for (String lrss : lrssArr) {
                if (!lrss.isEmpty() && store.exists("LR", ien + "^" + lrss)) { found = ien; break; }
            }
            if (!found.equals("0")) break;
        }
        return VistaRpc.RpcResponse.single(rpc, found);
    }

    // ---- GRADUATED: MAG DICOM GET LAB PAT DFN (GETDFN^MAGDRPCG) ----
    private VistaRpc.RpcResponse labPatDfn(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lrdfn = req.arg(0);
        if (lrdfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,LRDFN required");
        if (!lrdfn.matches("\\d+")) return VistaRpc.RpcResponse.single(rpc, "-2,LRDFN must be a numeric value, not \"" + lrdfn + "\"");
        if (!store.exists("LR", lrdfn)) return VistaRpc.RpcResponse.single(rpc, "-3,Patient with LRDFN \"" + lrdfn + "\" is not defined in LAB file (#63)");
        VistaKernelLib k = new VistaKernelLib(store);
        String file = nz(k.diqGet1(63, lrdfn, ".02", ""));
        if (!"PATIENT".equals(file)) {
            return VistaRpc.RpcResponse.single(rpc, "-4,Patient with LRDFN \"" + lrdfn + "\" is in the \"" + nz(file) + "\" file, not the PATIENT file (#2)");
        }
        return VistaRpc.RpcResponse.single(rpc, nz(k.diqGet1(63, lrdfn, ".03", "I")));
    }

    // ---- GRADUATED: MAG DICOM GET LAB PAT LRDFN (GETLRDFN^MAGDRPCG) ----
    private VistaRpc.RpcResponse labPatLrdfn(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0), lrssList = req.arg(1);
        if (dfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,DFN required");
        if (!dfn.matches("\\d+")) return VistaRpc.RpcResponse.single(rpc, "-2,DFN must be a numeric value, not \"" + dfn + "\"");
        if (!store.exists("DPT", dfn)) return VistaRpc.RpcResponse.single(rpc, "-3,Patient with DFN \"" + dfn + "\" is not defined");
        if (lrssList.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-4,List of LRSS values is required");
        VistaKernelLib k = new VistaKernelLib(store);
        String lrdfn = nz(k.diqGet1(2, dfn, "63", ""));
        if (lrdfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-5,Patient has no Laboratory studies");
        String[] lrssArr = lrssList.split("\\^");
        int n = 0;
        for (String lrss : lrssArr) {
            if (!lrss.isEmpty()) n++;
        }
        boolean hit = false;
        StringBuilder msg = new StringBuilder("-6,Patient has no Anatomic Pathology ");
        int idx = 0;
        for (String lrss : lrssArr) {
            if (lrss.isEmpty()) continue;
            idx++;
            if (store.exists("LR", lrdfn + "^" + lrss)) { hit = true; break; }
            msg.append(lrss);
            if (idx == 1) {
                if (n == 2) msg.append(" or ");
                else if (n == 3) msg.append(", ");
            } else if (idx == 2) {
                if (n == 3) msg.append(", or ");
            }
        }
        if (!hit) return VistaRpc.RpcResponse.single(rpc, msg + " studies");
        return VistaRpc.RpcResponse.single(rpc, lrdfn);
    }

    private VistaRpc.RpcResponse patient(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || dfn.equals("0")) return VistaRpc.RpcResponse.array(rpc, List.of("-1,No Patient Identified"));
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        int n = 0;
        String icn = nz(k.mpifGetIcn(dfn));
        if (!icn.isEmpty() && !icn.startsWith("-")) { n++; out.add("ICN^1^" + icn); }
        n++; out.add("Site-DFN^1^" + stationNumber(store) + "-" + dfn);
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String stationNumber(VistaGlobalStore store) {
        String inst = nz(store.piece("XTV8989.3", "1", "XUS", 17));
        String stat = "";
        if (!inst.isEmpty()) {
            stat = nz(store.piece("DIC4", inst, "99", 1));
        }
        String agency = nz(store.get("MAGDICOM2006.563", "1", "AGENCY"));
        if ("I".equals(agency)) return stat;
        return stat.length() > 3 ? stat.substring(0, 3) : stat;
    }

    private VistaRpc.RpcResponse patientVitals(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || dfn.equals("0")) return VistaRpc.RpcResponse.array(rpc, List.of("-1,No DFN specified"));
        if (nz(store.piece("DPT", dfn, "0", 1)).isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-2,No Patient has DFN \"" + dfn + "\"."));
        }
        List<String> out = new ArrayList<>();
        out.add("VIP^");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse place(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String loc = location.isEmpty() ? "0" : location;
        for (String d0 : store.orderIens("MAG2006.1")) {
            String p1 = nz(store.piece("MAG2006.1", d0, "0", 1));
            if (p1.isEmpty()) continue;
            if (p1.equals(loc)) return VistaRpc.RpcResponse.single(rpc, d0);
        }
        return VistaRpc.RpcResponse.single(rpc, "-1,Location \"" + loc + "\" not found.");
    }

    private VistaRpc.RpcResponse processId(String rpc) {
        long pid = ProcessHandle.current().pid();
        return VistaRpc.RpcResponse.single(rpc, String.valueOf(pid));
    }

    private VistaRpc.RpcResponse sensitivity(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "0");
        String sens = nz(store.piece("DGSL38.1", dfn, "0", 2));
        if (!sens.isEmpty() && !sens.equals("0")) return VistaRpc.RpcResponse.single(rpc, "1");
        String emp = nz(store.get("DIC4", dfn, "EMPLOYEE"));
        if (!emp.isEmpty() && !emp.equals("0")) return VistaRpc.RpcResponse.single(rpc, "2");
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- GRADUATED: MAG DICOM GET RAD DX CODE (DXCODE^MAGDRPCB) ----
    private VistaRpc.RpcResponse radLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store, String file) {
        String term = req.arg(0);
        term = VistaKernelLib.up(term.replace("*", "").replace("?", ""));
        if (term.length() > 30) term = term.substring(0, 30);
        List<String> out = new ArrayList<>();
        List<String> matches;
        if (term.isEmpty()) {
            matches = store.orderIens(file + "B");
        } else {
            matches = store.searchByNamePrefix(file, term, 100);
        }
        if (matches.isEmpty()) {
            out.add("-1^No records match the input.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (matches.size() > 100) {
            out.add("-2,More than 100 matches; please specify more characters in the name.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int n = 0;
        for (String ien : matches) {
            n++;
            out.add(ien + "^" + nz(store.piece(file, ien, "0", 1)));
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse radCptMod(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String term = req.arg(0);
        term = VistaKernelLib.up(term.replace("*", "").replace("?", ""));
        if (term.length() > 30) term = term.substring(0, 30);
        List<String> out = new ArrayList<>();
        List<String> matches;
        if (term.isEmpty()) {
            matches = store.orderIens("81.3C");
        } else {
            matches = store.searchByNamePrefix("81.3", term, 100);
        }
        if (matches.isEmpty()) {
            out.add("-1^No records match the input.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (matches.size() > 100) {
            out.add("-2,More than 100 matches; please specify more characters in the name.");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int n = 0;
        for (String ien : matches) {
            n++;
            String code = nz(store.piece("81.3", ien, "0", 1));
            out.add(ien + "^" + code);
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse radOrders(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !dfn.matches("\\d+") || dfn.equals("0")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1,Invalid or missing patient identifier: \"" + dfn + "\"."));
        }
        List<String> out = new ArrayList<>();
        int n = 0;
        for (String ien : store.orderIens("RAO75.1B" + dfn)) {
            String status = nz(store.piece("RAO75.1", ien, "0", 5));
            if (status.isEmpty() || status.equals("COMPLETE") || status.equals("DISCONTINUED") || status.equals("UNRELEASED")) continue;
            n++;
            out.add(ien + "^" + status);
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse radPerson(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String radClass = req.arg(0), name = req.arg(1);
        if (radClass.isEmpty()) return VistaRpc.RpcResponse.array(rpc, List.of("-1^No RAD/NUC classification provided."));
        String term = VistaKernelLib.up(name.replace("*", "").replace("?", ""));
        if (term.length() > 30) term = term.substring(0, 30);
        List<String> matches = store.searchByNamePrefix("200", term, 100);
        if (matches.isEmpty()) return VistaRpc.RpcResponse.array(rpc, List.of("-1^No provider matching input."));
        if (matches.size() > 100) return VistaRpc.RpcResponse.array(rpc, List.of("-2,More than 100 matches; please specify more characters in the name."));
        List<String> out = new ArrayList<>();
        int n = 0;
        for (String ien : matches) {
            n++;
            out.add(ien + "^" + nz(store.piece("200", ien, "0", 1)));
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse radRptInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0), d0 = req.arg(1), f = req.arg(2), d1 = req.arg(3);
        if (f.isEmpty()) f = "1";
        if (d1.isEmpty()) d1 = "0";
        if (type.equals("O1")) return VistaRpc.RpcResponse.single(rpc, firstAfter(store.orderIens("RARPT" + d0), f, true));
        if (type.equals("O2")) return VistaRpc.RpcResponse.single(rpc, firstAfter(store.orderIens("RARPT" + d0 + "^" + f), d1, true));
        if (type.equals("G1")) return VistaRpc.RpcResponse.single(rpc, nz(store.get("RARPT", d0, "0")));
        if (type.equals("G2")) return VistaRpc.RpcResponse.single(rpc, nz(store.get("RARPT", d0 + "^" + f + "^" + d1, "0")));
        return VistaRpc.RpcResponse.single(rpc, "-1,Invalid request type (\"" + type + "\")");
    }

    // ---- GRADUATED: MAG DICOM GET UID ROOT (UIDROOT^MAGDRPC9) ----
    private VistaRpc.RpcResponse uidRoot(String rpc, VistaGlobalStore store) {
        String v = nz(store.treeGet("MAGD", "2006.15", "1", "UID ROOT"));
        return VistaRpc.RpcResponse.single(rpc, v);
    }

    // ---- GRADUATED: MAG DICOM GET UID TABLE (SERVER^MAGDUID3) ----
    private VistaRpc.RpcResponse uidTable(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String offset = req.arg(0), maxStr = req.arg(1);
        int max = 100;
        try { if (!maxStr.isEmpty()) max = Integer.parseInt(maxStr); } catch (NumberFormatException ignored) { }
        String begin = "MAGDICOM(2006.539,";
        String ref = offset;
        if (ref.replace("^", "").isEmpty()) ref = "^MAGDICOM(2006.539)";
        List<String> out = new ArrayList<>();
        int count = 0;
        String cur = ref;
        while (true) {
            String next = store.treeOrder("MAGDICOM", 1, "2006.539", "");
            // We need $Q semantics: walk the whole global in order, starting after ref.
            break;
        }
        // $Q over ^MAGDICOM(2006.539,...) - enumerate all nodes in order
        List<String> nodes = new ArrayList<>();
        collectNodes(store, "MAGDICOM", "2006.539", new ArrayList<>(), nodes);
        boolean started = false;
        String lastRef = "";
        for (String node : nodes) {
            if (!started) {
                if (node.compareTo(ref) > 0) started = true;
                else continue;
            }
            if (count > max) break;
            count++;
            out.add(node);
            lastRef = node;
            count++;
            out.add(nz(store.treeGet("MAGDICOM", splitSubs(node))));
        }
        if (!lastRef.isEmpty() && !lastRef.startsWith(begin)) {
            count++;
            out.add("^");
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private void collectNodes(VistaGlobalStore store, String global, String prefix, List<String> path, List<String> nodes) {
        String cur = "";
        while (!(cur = store.treeOrder(global, 1, concat(prefix, path, cur))).isEmpty()) {
            List<String> np = new ArrayList<>(path);
            np.add(cur);
            String ref = "^" + global + "(" + prefix + "," + String.join(",", np) + ")";
            nodes.add(ref);
            collectNodes(store, global, prefix, np, nodes);
        }
    }

    private String concat(String prefix, List<String> path, String cur) {
        StringBuilder sb = new StringBuilder(prefix);
        for (String p : path) sb.append(",").append(p);
        sb.append(",").append(cur);
        return sb.toString();
    }

    private String[] splitSubs(String ref) {
        String inner = ref.substring(ref.indexOf('(') + 1, ref.length() - 1);
        return inner.split(",");
    }

    private VistaRpc.RpcResponse username(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "");
        VistaKernelLib k = new VistaKernelLib(store);
        return VistaRpc.RpcResponse.single(rpc, nz(k.diqGet1(200, duz, ".01", "")));
    }

    private VistaRpc.RpcResponse version(String rpc, VistaGlobalStore store) {
        List<String> patches = new ArrayList<>();
        for (String ien : store.orderIens("DIC9.7")) {
            String name = nz(store.piece("DIC9.7", ien, "0", 1));
            String[] parts = name.split("\\*");
            if (parts.length >= 3 && parts[1].equals("3.0") && !parts[2].isEmpty()) {
                patches.add(parts[2]);
            }
        }
        if (patches.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "");
        patches.sort((a, b) -> {
            try { return Integer.compare(Integer.parseInt(b), Integer.parseInt(a)); }
            catch (NumberFormatException e) { return b.compareTo(a); }
        });
        return VistaRpc.RpcResponse.single(rpc, patches.get(0));
    }

    private VistaRpc.RpcResponse xmitStats(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        if (d0.isEmpty() || d0.equals("0")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1,IEN for DICOM OBJECT EXPORT file (#2006.574) is missing"));
        }
        if (!store.exists("MAGDOUTP2006.574", d0)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-2,No entry #" + d0 + " in DICOM OBJECT EXPORT file (#2006.574)"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        for (String d1 : store.orderIens("MAGDOUTP2006.574" + d0 + "^1")) {
            String status = nz(store.piece("MAGDOUTP2006.574", d0 + "^1^" + d1, "0", 2));
            out.add(status + "^" + status);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hl7Pointer(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String action = req.arg(0), value = req.arg(1);
        if (action.equals("GetDate")) {
            String x = nz(store.get("MAGDHL7", value, "0"));
            if (x.isEmpty()) return VistaRpc.RpcResponse.single(rpc, "-1,Invalid Pointer \"" + value + "\".");
            return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(x, "^", 3)));
        }
        if (action.equals("DatePtr")) {
            List<String> iens = store.orderIens("MAGDHL7");
            String found = "0";
            for (String ien : iens) {
                String d = nz(store.piece("MAGDHL7", ien, "0", 3));
                if (!d.isEmpty() && d.compareTo(value) <= 0) found = ien;
            }
            return VistaRpc.RpcResponse.single(rpc, found);
        }
        return VistaRpc.RpcResponse.single(rpc, "-2,Invalid Request: \"" + action + "\".");
    }

    private static String firstAfter(List<String> iens, String key, boolean ascending) {
        if (ascending) {
            for (String i : iens) if (i.compareTo(key) > 0) return i;
        } else {
            String last = "";
            for (String i : iens) if (i.compareTo(key) < 0) last = i;
            return last;
        }
        return "";
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}
