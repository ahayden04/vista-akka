package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S03RpcService implements VistaRpcService {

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
                "MAG DICOM IMAGE AUDIT GET",
                "MAG DICOM INCORRECT IMAGE CT",
                "MAG DICOM LOOKUP CON STUDY",
                "MAG DICOM LOOKUP RAD STUDY",
                "MAG DICOM LOOKUP STUDY",
                "MAG DICOM PATIENT HISTORY",
                "MAG DICOM ROUTE NEXT FILE",
                "MAG DICOM ROUTE TRANSACT STS",
                "MAG DICOM TEXT AUDIT GET",
                "MAG DICOM VALID LOCATIONS",
                "MAG DIRHASH",
                "MAG DOD GET STUDIES IEN",
                "MAG EKG ONLINE",
                "MAG FILEMAN FIELD ATTS",
                "MAG FILEMAN FIELD LIST",
                "MAG FIND IMAGE TEXT FILE",
                "MAG GET DICOM FMT PATIENT NAME",
                "MAG GET DICOM XMIT ORIGIN",
                "MAG GET ENV",
                "MAG GET NETLOC",
                "MAG IMAGE CURRENT INFO",
                "MAG RAD GET NEXT RPT BY DATE",
                "MAG RAD GET NEXT RPT BY PT",
                "MAG STUDY UID QUERY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "MAG DICOM IMAGE AUDIT GET" -> imageAuditGet(req, store);
            case "MAG DICOM INCORRECT IMAGE CT" -> incorrectImageCt(req, store);
            case "MAG DICOM LOOKUP CON STUDY" -> lookupConStudy(req, store);
            case "MAG DICOM LOOKUP RAD STUDY" -> lookupRadStudy(req, store);
            case "MAG DICOM LOOKUP STUDY" -> lookupStudy(req, store);
            case "MAG DICOM PATIENT HISTORY" -> patientHistory(req, store);
            case "MAG DICOM ROUTE NEXT FILE" -> routeNextFile(req, store);
            case "MAG DICOM ROUTE TRANSACT STS" -> routeTransactSts(req, store);
            case "MAG DICOM TEXT AUDIT GET" -> textAuditGet(req, store);
            case "MAG DICOM VALID LOCATIONS" -> validLocations(req, store);
            case "MAG DIRHASH" -> dirHash(req, store);
            case "MAG DOD GET STUDIES IEN" -> dodGetStudiesIen(req, store);
            case "MAG EKG ONLINE" -> ekgOnline(req, store);
            case "MAG FILEMAN FIELD ATTS" -> filemanFieldAtts(req, store);
            case "MAG FILEMAN FIELD LIST" -> filemanFieldList(req, store);
            case "MAG FIND IMAGE TEXT FILE" -> findImageTextFile(req, store);
            case "MAG GET DICOM FMT PATIENT NAME" -> dicomFmtPatientName(req, store);
            case "MAG GET DICOM XMIT ORIGIN" -> dicomXmitOrigin(req, store);
            case "MAG GET ENV" -> getEnv(req, store);
            case "MAG GET NETLOC" -> getNetloc(req, store);
            case "MAG IMAGE CURRENT INFO" -> imageCurrentInfo(req, store);
            case "MAG RAD GET NEXT RPT BY DATE" -> radNextRptByDate(req, store);
            case "MAG RAD GET NEXT RPT BY PT" -> radNextRptByPt(req, store);
            case "MAG STUDY UID QUERY" -> studyUidQuery(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // CANDIDATE 5: MAG DICOM IMAGE AUDIT GET  (GET2^MAGDRPC7)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse imageAuditGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        long start = parseLong(req.arg(1), 0L) - 1L;
        long stop = parseLong(req.arg(2), 0L);
        int max = (int) parseLong(req.arg(3), 0L);
        int offset = (int) parseLong(req.arg(4), 0L);
        if (max <= 0) {
            max = 100;
        }
        if (start < 0) {
            start = 0;
        }
        if (stop <= 0) {
            stop = 9999999L;
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        int f1 = 0;
        int f2 = 0;
        int last = 0;
        int n = 1;
        Map<String, String> instruments = new TreeMap<>();
        String date = "";
        while (!(date = store.treeOrder("MAGDAUDT", 1, "2006.5762", date)).isEmpty()) {
            long d = parseLong(date, -1L);
            if (d <= 0) {
                continue;
            }
            if (d > stop) {
                break;
            }
            if (d < start) {
                continue;
            }
            if (store.treeData("MAGDAUDT", "2006.5762", date, "1", location) == 0) {
                continue;
            }
            String instr = "";
            while (!(instr = store.treeOrder("MAGDAUDT", 1,
                    "2006.5762", date, "1", location, "1", "B", instr)).isEmpty()) {
                String d2 = store.treeOrder("MAGDAUDT", 1,
                        "2006.5762", date, "1", location, "1", "B", instr, "");
                if (d2.isEmpty()) {
                    continue;
                }
                String x = store.treeGet("MAGDAUDT", "2006.5762", date, "1", location, "1", d2, "0");
                if (x == null) {
                    x = "";
                }
                int count = (int) parseLong(VistaGlobalStore.pieceOf(x, "^", 2), 0L);
                int count4 = (int) parseLong(VistaGlobalStore.pieceOf(x, "^", 4), 0L);
                if (count4 > count) {
                    count = count4;
                }
                if (count <= 0) {
                    continue;
                }
                instruments.put(instr, "");
                f1++;
                if (f1 <= offset) {
                    continue;
                }
                f2++;
                if (f2 > max) {
                    continue;
                }
                last = f1;
                n++;
                out.add(date + "^" + VistaGlobalStore.pieceOf(x, "^", 2) + "^" + instr
                        + "^" + VistaGlobalStore.pieceOf(x, "^", 3) + "^"
                        + VistaGlobalStore.pieceOf(x, "^", 4) + "^"
                        + VistaGlobalStore.pieceOf(x, "^", 5));
            }
        }
        for (String instr : instruments.keySet()) {
            n++;
            out.add("^^" + instr);
        }
        out.set(0, (n - 1) + "," + last);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse incorrectImageCt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String machId = req.arg(1);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Location Specified");
        }
        if (machId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No Gateway Specified");
        }
        int count = 0;
        for (String study : store.orderIens("MAGD")) {
            String d0 = store.get("MAGD", study, "F," + location);
            if (d0 == null || d0.isEmpty()) {
                continue;
            }
            String node1 = store.get("MAGD", d0, "1");
            if (node1 == null) {
                continue;
            }
            if (machId.equals(VistaGlobalStore.pieceOf(node1, "^", 4))) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse lookupConStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String acnumb = req.arg(0);
        if (acnumb.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No Accession Number Specified"));
        }
        String gmrcIen = store.get("GMR1208", acnumb, "0");
        if (gmrcIen == null || gmrcIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,Error in Accession Number Lookup"));
        }
        String node0 = store.get("GMR1208", gmrcIen, "0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,Error in Accession Number Lookup"));
        }
        String dfn = VistaGlobalStore.pieceOf(node0, "^", 1);
        String procedure = VistaGlobalStore.pieceOf(node0, "^", 2);
        String service = VistaGlobalStore.pieceOf(node0, "^", 3);
        String examSts = VistaGlobalStore.pieceOf(node0, "^", 4);
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(dfn + "^" + procedure + "^" + service + "^" + examSts);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lookupRadStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String caseNumb = req.arg(0);
        if (caseNumb.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No Case Number Specified"));
        }
        String raix = store.get("RADPT", caseNumb, "AR");
        if (raix == null || raix.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2,Error in Accession Number Lookup: <<-3^no data associated with this accession number^1>>"));
        }
        String dfn = VistaGlobalStore.pieceOf(raix, "^", 1);
        String examDate = VistaGlobalStore.pieceOf(raix, "^", 2);
        String d2 = VistaGlobalStore.pieceOf(raix, "^", 3);
        String node0 = store.get("RADPT", dfn, "DT," + examDate + ",P," + d2 + ",0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2,Error in Accession Number Lookup: <<-3^no data associated with this accession number^1>>"));
        }
        String procIen = VistaGlobalStore.pieceOf(node0, "^", 2);
        String examSts = VistaGlobalStore.pieceOf(node0, "^", 3);
        String division = VistaGlobalStore.pieceOf(node0, "^", 4);
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(dfn + "^" + examDate + "^" + d2 + "^" + procIen + "^" + examSts + "^" + division);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lookupStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String number = req.arg(0);
        if (number.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2,Need to specify Radiology, Consults, or Lab"));
        }
        if (number.length() > 1 && number.charAt(1) == '`') {
            String ien = number.substring(2);
            String node0 = store.get("MAG", ien, "0");
            if (node0 == null) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-3,Image not found"));
            }
            List<String> out = new ArrayList<>();
            out.add("1");
            out.add(ien + "^" + VistaGlobalStore.pieceOf(node0, "^", 1));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        char examType = number.charAt(0);
        String key = number.substring(1);
        String dfn;
        if (examType == 'R') {
            dfn = VistaGlobalStore.pieceOf(store.get("RADPT", key, "AR"), "^", 1);
        } else if (examType == 'C') {
            dfn = VistaGlobalStore.pieceOf(store.get("GMR1208", key, "0"), "^", 1);
        } else {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2,Need to specify Radiology, Consults, or Lab"));
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,Study not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(dfn + "^" + examType + "^" + key);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 2: MAG DICOM PATIENT HISTORY  (HISTLKUP^MAGDSTA3)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse patientHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0");
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node0 = store.get("DPT", dfn, "0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
        String dob = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node0, "^", 3));
        String sex = VistaGlobalStore.pieceOf(node0, "^", 2);
        String dod = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node0, "^", 12));
        String sexFull = sex.equals("M") ? "MALE" : sex.equals("F") ? "FEMALE" : sex;
        String ssnFmt = formatSsn(ssn);
        String todayCC = VistaGlobalStore.formatFmDate(String.valueOf(System.currentTimeMillis() / 1000L));
        out.add(dfn + "^" + name + "^" + dob + "^" + ssnFmt + "^" + sexFull + "^" + dod + "^^^(" + todayCC + ")");

        // Walk the audit archive ^DIA(2,"B",DFN,DIAIEN) in reverse order (newest first)
        // and emit a history line for each NAME/SEX/DOB/SSN change record.
        String curName = name;
        String curSex = sex;
        String curDob = VistaGlobalStore.pieceOf(node0, "^", 3);
        String curSsn = ssn;
        String diaIen = "";
        while (!(diaIen = store.treeOrder("DIA", -1, "2", "B", dfn, diaIen)).isEmpty()) {
            if (parseLong(diaIen, 0L) == 0L) {
                continue;
            }
            String x = store.treeGet("DIA", "2", diaIen, "0");
            if (x == null) {
                x = "";
            }
            String changeDate = VistaGlobalStore.pieceOf(x, "^", 2);
            String fieldNumber = VistaGlobalStore.pieceOf(x, "^", 3);
            String newVal = store.treeGet("DIA", "2", diaIen, "2");
            String oldVal = store.treeGet("DIA", "2", diaIen, "3");
            if (newVal == null) {
                newVal = "";
            }
            if (oldVal == null) {
                oldVal = "";
            }
            String changed;
            if (fieldNumber.equals(".01")) {
                changed = "NAME";
                curName = newVal;
            } else if (fieldNumber.equals(".02")) {
                changed = "SEX";
                curSex = newVal;
            } else if (fieldNumber.equals(".03")) {
                changed = "DOB";
                curDob = newVal;
            } else if (fieldNumber.equals(".09")) {
                changed = "SSN";
                oldVal = formatSsn(oldVal);
                newVal = formatSsn(newVal);
                curSsn = newVal;
            } else {
                continue;
            }
            String dobFmt = VistaGlobalStore.formatFmDate(curDob);
            String dodFmt = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(node0, "^", 12));
            String sexF = curSex.equals("M") ? "MALE" : curSex.equals("F") ? "FEMALE" : curSex;
            String ssnF = formatSsn(curSsn);
            String changeFmt = VistaGlobalStore.formatFmDate(changeDate);
            out.add(dfn + "^" + curName + "^" + dobFmt + "^" + ssnF + "^" + sexF + "^" + dodFmt
                    + "^^" + changed + "^" + changeFmt);
        }
        out.set(0, String.valueOf(out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String formatSsn(String ssn) {
        if (ssn == null) {
            return "";
        }
        String digits = ssn.replaceAll("[^0-9]", "");
        if (digits.length() == 9) {
            return digits.substring(0, 3) + "-" + digits.substring(3, 5) + "-" + digits.substring(5);
        }
        return ssn;
    }

    private VistaRpc.RpcResponse routeNextFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String dest = req.arg(1);
        String prior = req.arg(2);
        String mech = req.arg(3);
        String dests = req.arg(4);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1,No Location Specified"));
        }
        int mechVal = (int) parseLong(mech, 1L);
        if (mechVal != 1 && mechVal != 2) {
            mechVal = 1;
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        boolean anyDest = false;
        if (dests != null && !dests.isEmpty()) {
            for (String x : dests.split(",")) {
                if (x == null || !x.contains("^")) {
                    continue;
                }
                String p1 = VistaGlobalStore.pieceOf(x, "^", 1);
                String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
                if (!p1.equals(String.valueOf(mechVal))) {
                    continue;
                }
                if (p2.isEmpty()) {
                    continue;
                }
                anyDest = true;
                break;
            }
        }
        if (!anyDest) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2,No Valid Destinations Specified"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 2: MAG DICOM ROUTE TRANSACT STS  (TRANSTS^MAGDRTIM)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse routeTransactSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String transId = req.arg(0);
        if (transId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Transaction ID Specified");
        }
        if (store.treeData("MAGQUEUE", "2006.035", "ID", transId) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,Invalid Transaction ID");
        }
        Map<String, Integer> counts = new LinkedHashMap<>();
        String d0 = "";
        while (!(d0 = store.treeOrder("MAGQUEUE", 1, "2006.035", "ID", transId, d0)).isEmpty()) {
            String node1 = store.treeGet("MAGQUEUE", "2006.035", d0, "1");
            String sts = node1 == null ? "" : VistaGlobalStore.pieceOf(node1, "^", 1);
            if (sts.isEmpty()) {
                sts = "?";
            }
            counts.merge(sts, 1, Integer::sum);
        }
        StringBuilder sb = new StringBuilder();
        for (String sts : List.of("WAITING", "SENDING", "SENT", "FAILED", "?")) {
            sb.append(counts.getOrDefault(sts, 0)).append('=').append(sts).append('^');
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse textAuditGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        long today = parseLong(req.arg(1), 0L);
        List<String> out = new ArrayList<>();
        out.add("1");
        Map<String, String> msgs = new LinkedHashMap<>();
        for (String dateIen : store.orderIens("MAGDAUDT")) {
            long date = parseLong(dateIen, -1L);
            if (today > 0 && date != today) {
                continue;
            }
            String x = store.get("MAGDAUDT", dateIen, "1," + location + ",1,1,0");
            if (x == null) {
                continue;
            }
            int count = (int) parseLong(VistaGlobalStore.pieceOf(x, "^", 2), 0L);
            if (count <= 0) {
                continue;
            }
            String msg = VistaGlobalStore.pieceOf(x, "^", 1);
            String last = VistaGlobalStore.pieceOf(x, "^", 3);
            msgs.put(msg, "");
            out.add(dateIen + "^" + count + "^" + msg + "^" + last);
        }
        for (String msg : msgs.keySet()) {
            out.add("^^" + msg);
        }
        out.set(0, String.valueOf(out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse validLocations(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("0");
        Map<String, String> locs = new LinkedHashMap<>();
        for (String d0 : store.orderIens("MAG")) {
            String node0 = store.get("MAG", d0, "0");
            if (node0 == null) {
                continue;
            }
            String p1 = VistaGlobalStore.pieceOf(node0, "^", 1);
            if (p1.isEmpty()) {
                continue;
            }
            locs.put(p1, "");
        }
        for (String p1 : locs.keySet()) {
            String name = store.get("DIC4", p1, "0");
            String abbr = name == null ? "" : VistaGlobalStore.pieceOf(name, "^", 1);
            out.add(p1 + "^" + abbr + "^");
        }
        out.set(0, String.valueOf(out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dirHash(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fname = req.arg(0);
        String floc = req.arg(1);
        if (fname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        String hash = store.get("MAG2005", fname, "DIRHASH");
        if (hash == null || hash.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), hash + "^" + floc);
    }

    private VistaRpc.RpcResponse dodGetStudiesIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String groups = req.arg(0);
        String reqDfn = req.arg(1);
        String imgLess = req.arg(2);
        String flags = req.arg(3);
        boolean incDel = flags.contains("D");
        boolean incSerd = flags.contains("S");
        List<String> out = new ArrayList<>();
        out.add("1");
        if (groups.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String grp : groups.split(",")) {
            String node0 = store.get("MAG2005", grp, "0");
            if (node0 == null) {
                continue;
            }
            String deleted = VistaGlobalStore.pieceOf(node0, "^", 10);
            if (!incDel && !deleted.isEmpty()) {
                continue;
            }
            String uid = VistaGlobalStore.pieceOf(node0, "^", 1);
            String desc = incSerd ? VistaGlobalStore.pieceOf(node0, "^", 2) : "";
            out.add(grp + "^" + uid + "^" + reqDfn + "^" + imgLess + "^" + desc);
        }
        out.set(0, String.valueOf(out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ekgOnline(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = store.get("MAG2005", req.duz(), "PLACE");
        if (place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ekg = store.get("MAG2005", place, "EKG");
        if (ekg == null || ekg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get("MAG2005", ekg, "0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String status = VistaGlobalStore.pieceOf(node0, "^", 6);
        return VistaRpc.RpcResponse.single(req.rpcName(), status.isEmpty() ? "0" : status);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 3: MAG FILEMAN FIELD ATTS  (FIELDATT^MAGUFFLA)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse filemanFieldAtts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileNo = req.arg(0);
        String fieldNo = req.arg(1);
        if (!isNumeric(fileNo) || store.treeData("DD", fileNo) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1`'" + fileNo + "' not a valid Fileman file or subfile number"));
        }
        if (!isNumeric(fieldNo) || store.treeData("DD", fileNo, fieldNo) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2`'" + fieldNo + "' not a valid field number"));
        }
        List<String> out = new ArrayList<>();
        out.add("0`0");
        String[] atts = {
                "AUDIT", "AUDIT CONDITION", "COMPUTE ALGORITHM", "COMPUTED FIELDS USED",
                "DATE FIELD LAST EDITED", "DECIMAL DEFAULT", "DELETE ACCESS",
                "DESCRIPTION", "FIELD LENGTH", "GLOBAL SUBSCRIPT LOCATION",
                "HELP-PROMPT", "INPUT TRANSFORM", "LABEL", "MULTIPLE-VALUED",
                "OUTPUT TRANSFORM", "POINTER", "READ ACCESS", "SOURCE", "SPECIFIER",
                "TECHNICAL DESCRIPTION", "TITLE", "TYPE", "WRITE ACCESS",
                "XECUTABLE HELP"
        };
        for (String att : atts) {
            int d = store.treeData("DD", fileNo, fieldNo, att);
            if (d == 1) {
                String val = store.treeGet("DD", fileNo, fieldNo, att);
                if (val != null) {
                    out.add(att + "`" + val);
                }
            } else if (d > 1) {
                String wpix = "";
                while (!(wpix = store.treeOrder("DD", 1, fileNo, fieldNo, att, wpix)).isEmpty()) {
                    String val = store.treeGet("DD", fileNo, fieldNo, att, wpix);
                    if (val != null) {
                        out.add(att + "`" + val);
                    }
                }
            }
        }
        out.set(0, "0`" + (out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 4: MAG FILEMAN FIELD LIST  (FIELDLST^MAGUFFLL)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse filemanFieldList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileNo = req.arg(0);
        String order = req.arg(1);
        if (order.isEmpty()) {
            order = "N";
        }
        if (!isNumeric(fileNo) || store.treeData("DD", fileNo) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1`'" + fileNo + "' not a valid Fileman file or subfile number"));
        }
        if (!order.equals("A") && !order.equals("N")) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2`invalid order (must be A or N)"));
        }
        List<String> out = new ArrayList<>();
        out.add("0`0");
        Map<String, String> fieldList = new TreeMap<>();
        int alphaSeq = 0;
        String fieldName = "";
        while (!(fieldName = store.treeOrder("DD", 1, fileNo, "B", fieldName)).isEmpty()) {
            String fieldNo = "";
            while (!(fieldNo = store.treeOrder("DD", 1, fileNo, "B", fieldName, fieldNo)).isEmpty()) {
                if (parseLong(fieldNo, 0L) == 0L) {
                    continue;
                }
                String key;
                if (order.equals("N")) {
                    key = padNumeric(fieldNo);
                } else {
                    alphaSeq++;
                    key = padNumeric(String.valueOf(alphaSeq));
                }
                fieldList.put(key, fieldNo + "`" + fieldName);
            }
        }
        out.addAll(fieldList.values());
        out.set(0, "0`" + (out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String padNumeric(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12 - s.length(); i++) {
            sb.append('0');
        }
        sb.append(s);
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // CANDIDATE 6: MAG FIND IMAGE TEXT FILE  (FINDFIL^MAGDOD01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse findImageTextFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String image = req.arg(0);
        VistaKernelLib k = new VistaKernelLib(store);
        boolean hasKey = false;
        try {
            List<String> priv = k.xparGetListWinningEntity("USR." + req.duz(), "MAG DOD FIX");
            hasKey = priv != null && !priv.isEmpty();
        } catch (RuntimeException e) {
            hasKey = false;
        }
        if (!hasKey) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "|-12,No permission to call this Remote Procedure");
        }
        if (image.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "|-21,Image file name must be specified");
        }
        for (int i = 0; i < image.length(); i++) {
            if (Character.isISOControl(image.charAt(i))) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "|-22,Invalid filename format (no control characters allowed)");
            }
        }
        String fm = "2005";
        String ien = store.treeOrder("MAG", 1, "2005", "F", image, "");
        if (ien.isEmpty()) {
            fm = "2005.1";
            ien = store.treeOrder("MAG", 1, "2005.1", "F", image, "");
        }
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "|-23,Image filename not found on VistA");
        }
        String im0 = store.treeGet("MAG", fm, ien, "0");
        if (im0 == null) {
            im0 = "";
        }
        String out = ien + "|" + image + "|";
        if (!VistaGlobalStore.pieceOf(im0, "^", 12).isEmpty()) {
            out += "|D";
        }
        if (!VistaGlobalStore.pieceOf(im0, "^", 11).isEmpty()) {
            out += "|IQ";
        }
        int canupd = 0;
        String seriesUid = store.treeGet("MAG", fm, ien, "SERIESUID");
        if (seriesUid == null || VistaGlobalStore.pieceOf(seriesUid, "^", 1).isEmpty()) {
            canupd = 1;
        }
        if (canupd == 0) {
            String pacs = store.treeGet("MAG", fm, ien, "PACS");
            if (pacs == null || VistaGlobalStore.pieceOf(pacs, "^", 1).isEmpty()) {
                canupd = 1;
            }
        }
        String parent = VistaGlobalStore.pieceOf(im0, "^", 10);
        if (canupd == 0 && !parent.isEmpty()) {
            String parentPacs = store.treeGet("MAG", fm, parent, "PACS");
            if (parentPacs == null || VistaGlobalStore.pieceOf(parentPacs, "^", 1).isEmpty()) {
                canupd = 1;
            }
            if (canupd == 0) {
                String parent100 = store.treeGet("MAG", fm, parent, "100");
                if (parent100 == null || VistaGlobalStore.pieceOf(parent100, "^", 6).isEmpty()) {
                    canupd = 1;
                }
            }
            if (canupd == 0) {
                String child = "";
                while (!(child = store.treeOrder("MAG", 1, fm, parent, "1", child)).isEmpty()) {
                    if (parseLong(child, 0L) == 0L) {
                        continue;
                    }
                    String child0 = store.treeGet("MAG", fm, parent, "1", child, "0");
                    if (child0 != null && VistaGlobalStore.pieceOf(child0, "^", 1).equals(ien)) {
                        break;
                    }
                }
                if (!child.isEmpty()) {
                    String child0 = store.treeGet("MAG", fm, parent, "1", child, "0");
                    if (child0 != null) {
                        for (int i = 2; i <= 3; i++) {
                            if (VistaGlobalStore.pieceOf(child0, "^", i).isEmpty()) {
                                canupd = 1;
                                break;
                            }
                        }
                    }
                }
            }
        }
        out += "|" + canupd;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dicomFmtPatientName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String delim = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Patient Identified");
        }
        String node0 = store.get("DPT", dfn, "0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No patient found with DFN=" + dfn);
        }
        String family = VistaGlobalStore.pieceOf(node0, "^", 1);
        String given = VistaGlobalStore.pieceOf(node0, "^", 2);
        String middle = VistaGlobalStore.pieceOf(node0, "^", 3);
        String suffix = VistaGlobalStore.pieceOf(node0, "^", 4);
        String prefix = VistaGlobalStore.pieceOf(node0, "^", 5);
        String dicom = family + "^" + given + "^" + middle + "^" + prefix + "^" + suffix;
        if (!delim.isEmpty()) {
            dicom = dicom.replace("^", delim);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dicom);
    }

    private VistaRpc.RpcResponse dicomXmitOrigin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("No entries in transmission queue");
        for (String from : store.orderIens("MAGDOUTP")) {
            String node0 = store.get("DIC4", from, "0");
            String name = node0 == null ? "" : VistaGlobalStore.pieceOf(node0, "^", 1);
            out.add(from + "^" + name);
        }
        if (out.size() > 1) {
            out.set(0, String.valueOf(out.size()));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 1: MAG GET ENV  (GETENV^MAGGTU6)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getEnv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.duz2();
        if (div == null || div.isEmpty()) {
            div = "0";
        }
        String now = VistaKernelLib.nowFm();
        return VistaRpc.RpcResponse.single(req.rpcName(), div + "^" + now);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 8: MAG GET NETLOC  (SHARE^MAGGTU6)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getNetloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type.isEmpty()) {
            type = "ALL";
        }
        List<String> out = new ArrayList<>();
        out.add("1^SUCCESS");
        Map<String, String> tmp = new TreeMap<>();
        String ien = "";
        while (!(ien = store.treeOrder("MAG", 1, "2005.2", ien)).isEmpty()) {
            if (parseLong(ien, 0L) == 0L) {
                continue;
            }
            String data0 = store.treeGet("MAG", "2005.2", ien, "0");
            if (data0 == null) {
                data0 = "";
            }
            String phyRef = VistaGlobalStore.pieceOf(data0, "^", 2);
            String styp = VistaGlobalStore.pieceOf(data0, "^", 7);
            if (!styp.equals("URL") && phyRef.contains(":")) {
                continue;
            }
            if (!type.equals("ALL") && !styp.contains(type)) {
                continue;
            }
            if ("0".equals(VistaGlobalStore.pieceOf(data0, "^", 6))) {
                continue;
            }
            if (!styp.equals("URL") && !phyRef.startsWith("\\\\")) {
                continue;
            }
            String data2 = store.treeGet("MAG", "2005.2", ien, "2");
            if (data2 == null) {
                data2 = "";
            }
            String data3 = store.treeGet("MAG", "2005.2", ien, "3");
            if (data3 == null) {
                data3 = "";
            }
            String data6 = store.treeGet("MAG", "2005.2", ien, "6");
            if (data6 == null) {
                data6 = "";
            }
            String info = phyRef.endsWith("\\") ? phyRef.substring(0, phyRef.length() - 1) : phyRef;
            info += "^" + styp;
            info += "^" + VistaGlobalStore.pieceOf(data0, "^", 6);
            info += "^" + VistaGlobalStore.pieceOf(data2, "^", 1);
            info += "^" + VistaGlobalStore.pieceOf(data2, "^", 2);
            info += "^" + VistaGlobalStore.pieceOf(data6, "^", 1);
            String museIen = VistaGlobalStore.pieceOf(data6, "^", 2);
            String museVer = "";
            if (!museIen.isEmpty()) {
                String muse0 = store.treeGet("MAG", "2006.17", museIen, "0");
                if (muse0 != null) {
                    museVer = VistaGlobalStore.pieceOf(muse0, "^", 1);
                }
            }
            info += "^" + museVer;
            info += "^" + VistaGlobalStore.pieceOf(data3, "^", 5);
            info += "^" + VistaGlobalStore.pieceOf(data0, "^", 10);
            if (!tmp.containsKey(info)) {
                tmp.put(info, ien);
            }
        }
        for (Map.Entry<String, String> e : tmp.entrySet()) {
            out.add(e.getValue() + "^" + e.getKey());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse imageCurrentInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String image = req.arg(0);
        String dbType = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dbType.isEmpty()) {
            out.add("-3,Database type not specified.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        if (image.isEmpty()) {
            out.add("-1,No Image Specified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node0 = store.get("MAG2005", image, "0");
        if (node0 == null) {
            out.add("-2,Image not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sopUid = VistaGlobalStore.pieceOf(node0, "^", 1);
        String studyUid = VistaGlobalStore.pieceOf(node0, "^", 2);
        String seriesUid = VistaGlobalStore.pieceOf(node0, "^", 3);
        String modality = VistaGlobalStore.pieceOf(node0, "^", 4);
        out.add("0008,0018^" + sopUid);
        out.add("0020,000D^" + studyUid);
        out.add("0020,000E^" + seriesUid);
        out.add("0008,0060^" + modality);
        out.add("DBTYPE^" + dbType);
        out.set(0, String.valueOf(out.size() - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse radNextRptByDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String seed = req.arg(0);
        int dir = parseLong(req.arg(1), 1L) < 0 ? -1 : 1;
        String examDate = VistaGlobalStore.pieceOf(seed, "^", 1);
        String dfn = VistaGlobalStore.pieceOf(seed, "^", 2);
        String d2 = VistaGlobalStore.pieceOf(seed, "^", 3);
        if (examDate.isEmpty()) {
            List<String> dates = store.orderIens("RADPT");
            if (dates.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
            }
            examDate = dir > 0 ? dates.get(0) : dates.get(dates.size() - 1);
        }
        if (dfn.isEmpty()) {
            List<String> dfns = store.orderIens("RADPT");
            if (dfns.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
            }
            dfn = dir > 0 ? dfns.get(0) : dfns.get(dfns.size() - 1);
        }
        if (d2.isEmpty()) {
            d2 = dir > 0 ? "0" : " ";
        }
        String node0 = store.get("RADPT", dfn, "DT," + examDate + ",P," + d2 + ",0");
        if (node0 == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String rpt = VistaGlobalStore.pieceOf(node0, "^", 17);
        if (rpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rpt + "^" + examDate + "^" + dfn + "^" + d2);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 1: MAG RAD GET NEXT RPT BY PT  (NXTPTRPT^MAGDRPC9)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse radNextRptByPt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rarpt1 = req.arg(1);
        int dir = parseLong(req.arg(2), 1L) < 0 ? -1 : 1;
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Patient DFN not passed");
        }
        if (store.treeData("RARPT", "C", dfn) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2,Patient does not have any radiology reports");
        }
        String next = store.treeOrder("RARPT", dir, "C", dfn, rarpt1);
        return VistaRpc.RpcResponse.single(req.rpcName(), next);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 7: MAG STUDY UID QUERY  (STUDY^MAGDQR04)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse studyUidQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uid = req.arg(0);
        String prmUid = req.arg(1);
        List<String> out = new ArrayList<>();
        if (uid.isEmpty()) {
            out.add("-1,No UID specified.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!uid.matches("[0-9.]{1,64}")) {
            out.add("-2,Invalid UID format: \"" + uid + "\".");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int prm = (prmUid.length() == 1 && "123".contains(prmUid)) ? Integer.parseInt(prmUid) : 0;
        String pat = "";
        boolean dup = false;
        Map<String, String> iarray = new TreeMap<>();

        // search old DB (^MAG(2005,"P",UID,...))
        String series = "";
        while (!(series = store.treeOrder("MAG", 1, "2005", "P", uid, series)).isEmpty()) {
            if (parseLong(series, 0L) == 0L) {
                continue;
            }
            String x = store.treeGet("MAG", "2005", series, "0");
            if (x == null) {
                x = "";
            }
            String pat0 = VistaGlobalStore.pieceOf(x, "^", 7);
            if (!pat0.isEmpty()) {
                if (pat.isEmpty()) {
                    pat = pat0;
                } else if (prm != 1 && !pat.equals(pat0)) {
                    dup = true;
                    break;
                }
            }
            if (!VistaGlobalStore.pieceOf(x, "^", 10).isEmpty()) {
                iarray.put(series, "OLD");
                continue;
            }
            String d1 = "";
            while (!(d1 = store.treeOrder("MAG", 1, "2005", series, "1", d1)).isEmpty()) {
                if (parseLong(d1, 0L) == 0L) {
                    continue;
                }
                String image = VistaGlobalStore.pieceOf(
                        store.treeGet("MAG", "2005", series, "1", d1, "0"), "^", 1);
                if (!image.isEmpty()) {
                    iarray.put(image, "OLD");
                }
            }
        }
        if (dup) {
            out.add("-13,Duplicate Study UID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        series = "";
        while (!(series = store.treeOrder("MAG", 1, "2005", "SERIESUID", uid, series)).isEmpty()) {
            if (parseLong(series, 0L) == 0L) {
                continue;
            }
            String x = store.treeGet("MAG", "2005", series, "0");
            if (x != null && !VistaGlobalStore.pieceOf(x, "^", 10).isEmpty()) {
                iarray.put(series, "OLD");
                continue;
            }
            String d1 = "";
            while (!(d1 = store.treeOrder("MAG", 1, "2005", series, "1", d1)).isEmpty()) {
                if (parseLong(d1, 0L) == 0L) {
                    continue;
                }
                String image = VistaGlobalStore.pieceOf(
                        store.treeGet("MAG", "2005", series, "1", d1, "0"), "^", 1);
                if (!image.isEmpty()) {
                    iarray.put(image, "OLD");
                }
            }
        }

        // search new DB (^MAGV)
        if (store.treeData("MAGV", "2005.62", "B", uid) > 0) {
            String styix = "";
            while (!(styix = store.treeOrder("MAGV", 1, "2005.62", "B", uid, styix)).isEmpty()) {
                if (parseLong(styix, 0L) == 0L) {
                    continue;
                }
                String procix = VistaGlobalStore.pieceOf(
                        store.treeGet("MAGV", "2005.62", styix, "6"), "^", 1);
                if (procix.isEmpty()) {
                    continue;
                }
                String patix = VistaGlobalStore.pieceOf(
                        store.treeGet("MAGV", "2005.61", procix, "6"), "^", 1);
                if (patix.isEmpty()) {
                    continue;
                }
                String patdta = store.treeGet("MAGV", "2005.6", patix, "0");
                if (patdta == null || patdta.isEmpty()) {
                    continue;
                }
                String pat0 = VistaGlobalStore.pieceOf(patdta, "^", 1);
                if (pat.isEmpty()) {
                    pat = pat0;
                }
                if (!VistaGlobalStore.pieceOf(patdta, "^", 3).equals("D") || !pat.equals(pat0)) {
                    dup = true;
                    break;
                }
                String serix = "";
                while (!(serix = store.treeOrder("MAGV", 1, "2005.63", "C", styix, serix)).isEmpty()) {
                    if (parseLong(serix, 0L) == 0L) {
                        continue;
                    }
                    String sopix = "";
                    while (!(sopix = store.treeOrder("MAGV", 1, "2005.64", "C", serix, sopix)).isEmpty()) {
                        if (parseLong(sopix, 0L) == 0L) {
                            continue;
                        }
                        boolean actvimg = false;
                        String image = "";
                        while (!(image = store.treeOrder("MAGV", 1, "2005.65", "C", sopix, image)).isEmpty()) {
                            if (parseLong(image, 0L) == 0L) {
                                continue;
                            }
                            String node1 = store.treeGet("MAGV", "2005.65", image, "1");
                            if (node1 == null || !VistaGlobalStore.pieceOf(node1, "^", 5).equals("I")) {
                                iarray.put(image, "NEW");
                                actvimg = true;
                                break;
                            }
                        }
                        if (actvimg) {
                            break;
                        }
                    }
                }
            }
        }
        if (dup) {
            out.add("-13,Duplicate Study UID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0");
        int n = 1;
        for (Map.Entry<String, String> e : iarray.entrySet()) {
            String image = e.getKey();
            if (parseLong(image, 0L) == 0L) {
                out.add(image + "^-21,Invalid Image IEN Format");
                continue;
            }
            n++;
            out.add(image + "^" + e.getValue());
        }
        String plural = (n != 2) ? "s" : "";
        out.set(0, "0," + (n - 1) + " image" + plural + " found");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static long parseLong(String s, long def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
