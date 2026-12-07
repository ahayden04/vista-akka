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

public final class MAG530S01RpcService implements VistaRpcService {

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
                "MAG ANNOT GET IMAGE",
                "MAG ANNOT GET IMAGE DETAIL",
                "MAG ANNOT IMAGE ALLOW",
                "MAG DICOM AUDIT RANGE",
                "MAG DICOM CON GET TELE READER",
                "MAG DICOM CON UNREAD ACQ SITES",
                "MAG DICOM ET PHONE HOME",
                "MAG DICOM EXPORT QUEUE STATE",
                "MAG DICOM FORMAT PATIENT NAME",
                "MAG DICOM GET AE ENTRY",
                "MAG DICOM GET AE ENTRY LOC",
                "MAG DICOM GET BASIC IMAGE",
                "MAG DICOM GET CON BY DATE",
                "MAG DICOM GET CON BY GMRCIEN",
                "MAG DICOM GET CON BY PATIENT",
                "MAG DICOM GET CON IMAGES",
                "MAG DICOM GET CON SERVICES",
                "MAG DICOM GET DOMAIN",
                "MAG DICOM GET EXPORT IMAGE STS",
                "MAG DICOM GET EXPORT QUEUE STS",
                "MAG DICOM GET GATEWAY INFO",
                "MAG DICOM GET HIGHEST HL7",
                "MAG DICOM GET HOSP LOCATION",
                "MAG DICOM GET ICN");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG ANNOT GET IMAGE" -> annotGetImage(req, store);
            case "MAG ANNOT GET IMAGE DETAIL" -> annotGetImageDetail(req, store);
            case "MAG ANNOT IMAGE ALLOW" -> annotImageAllow(req, store);
            case "MAG DICOM AUDIT RANGE" -> auditRange(req, store);
            case "MAG DICOM CON GET TELE READER" -> conGetTeleReader(req, store);
            case "MAG DICOM CON UNREAD ACQ SITES" -> conUnreadAcqSites(req, store);
            case "MAG DICOM ET PHONE HOME" -> etPhoneHome(req, store);
            case "MAG DICOM EXPORT QUEUE STATE" -> exportQueueState(req, store);
            case "MAG DICOM FORMAT PATIENT NAME" -> formatPatientName(req, store);
            case "MAG DICOM GET AE ENTRY" -> getAeEntry(req, store);
            case "MAG DICOM GET AE ENTRY LOC" -> getAeEntryLoc(req, store);
            case "MAG DICOM GET BASIC IMAGE" -> getBasicImage(req, store);
            case "MAG DICOM GET CON BY DATE" -> getConByDate(req, store);
            case "MAG DICOM GET CON BY GMRCIEN" -> getConByGmrcien(req, store);
            case "MAG DICOM GET CON BY PATIENT" -> getConByPatient(req, store);
            case "MAG DICOM GET CON IMAGES" -> getConImages(req, store);
            case "MAG DICOM GET CON SERVICES" -> getConServices(req, store);
            case "MAG DICOM GET DOMAIN" -> getDomain(req, store);
            case "MAG DICOM GET EXPORT IMAGE STS" -> getExportImageSts(req, store);
            case "MAG DICOM GET EXPORT QUEUE STS" -> getExportQueueSts(req, store);
            case "MAG DICOM GET GATEWAY INFO" -> getGatewayInfo(req, store);
            case "MAG DICOM GET HIGHEST HL7" -> getHighestHl7(req, store);
            case "MAG DICOM GET HOSP LOCATION" -> getHospLocation(req, store);
            case "MAG DICOM GET ICN" -> getIcn(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse annotGetImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien.isEmpty() || !store.exists("MAG2005", ien)) {
            out.add("0^0^The record does not exist (File: #2005, IENS: '" + ien + ",').");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int cnt = 0;
        List<String> layers = store.orderIens("MAG2005");
        for (String l : layers) {
            if (l == null || l.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(cnt + "^" + l);
        }
        if (cnt == 0) {
            out.add(0, "1^0^No annotation for image IEN#" + ien);
        } else {
            out.add(0, "1^" + cnt + "^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse annotGetImageDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String lay = req.arg(1);
        List<String> out = new ArrayList<>();
        if (ien.isEmpty() || !store.exists("MAG2005", ien)) {
            out.add("0^0^The record does not exist (File: #2005, IENS: '" + ien + ",').");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String data = store.get("MAG2005", ien, lay.isEmpty() ? "1" : lay);
        if (data == null || data.isEmpty()) {
            out.add("1^0^No annotation for image IEN#" + ien + " (" + lay + ")");
        } else {
            out.add("1^1^");
            out.add(data);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse annotImageAllow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        int result = 1;
        if (duz != null && !duz.isEmpty()) {
            String key = store.get("XTV898951", duz, "MAG ANNOTATE MGR");
            if (key != null && !key.isEmpty()) {
                result = 1;
            } else {
                result = 0;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + result);
    }

    private VistaRpc.RpcResponse auditRange(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int n = 1;
        for (String fm : new String[]{"2006.5761", "2006.5762"}) {
            List<String> iens = store.orderIens("MAG2005");
            String df = iens.isEmpty() ? "" : iens.get(0);
            String dl = iens.isEmpty() ? "" : iens.get(iens.size() - 1);
            n++;
            out.add(fm + "^" + df + "^" + dl);
        }
        n++;
        out.add("-END-");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse conGetTeleReader(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> sites = store.orderIens("MAG2005");
        int i = 0;
        for (String s : sites) {
            if (s == null || s.isEmpty()) {
                continue;
            }
            String acq = store.get("MAG2005", s, "0");
            if (acq == null) {
                continue;
            }
            i++;
            out.add(acq);
        }
        out.add(0, String.valueOf(i));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse conUnreadAcqSites(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        int j = 0;
        String ien = "";
        while (!(ien = store.treeOrder("MAG", 1, "2006.5842", ien)).isEmpty()) {
            String x = store.treeGet("MAG", "2006.5842", ien, "0");
            if (x == null) {
                continue;
            }
            j++;
            String acqSite = VistaGlobalStore.pieceOf(x, "^", 1);
            String primary = VistaGlobalStore.pieceOf(x, "^", 2);
            String admnSite = VistaGlobalStore.pieceOf(x, "^", 3);
            String lockTime = VistaGlobalStore.pieceOf(x, "^", 4);
            String primaryStation = k.diqGet1(4, primary, 99, "");
            String acqStation = k.diqGet1(4, acqSite, 99, "");
            String acqName = k.diqGet1(4, acqSite, ".01", "");
            out.add(acqStation + "|" + acqName + "|" + primaryStation + "|" + admnSite + "|" + lockTime);
        }
        out.add(0, String.valueOf(j));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse etPhoneHome(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        List<String> out = new ArrayList<>();
        int n = 2;
        // Site-ID
        out.add(resolveDomain(store));
        // Text Gateway Statistics
        String fst = VistaKernelLib.fmAdd(VistaKernelLib.dtFm(), -25);
        boolean a = false;
        String d0 = "";
        while (!(d0 = store.treeOrder("MAGDAUDT", 1, "2006.5761", d0)).isEmpty()) {
            if (d0.compareTo(fst) < 0) {
                continue;
            }
            String d2 = "";
            while (!(d2 = store.treeOrder("MAGDAUDT", 1, "2006.5761", d0, "1", location, "1", d2)).isEmpty()) {
                String x = store.treeGet("MAGDAUDT", "2006.5761", d0, "1", location, "1", d2, "0");
                if (x == null) {
                    continue;
                }
                String m = VistaGlobalStore.pieceOf(x, "^", 2);
                if (m.isEmpty() || "0".equals(m)) {
                    continue;
                }
                if (!a) {
                    n++;
                    out.add("Audit");
                    a = true;
                }
                n++;
                out.add("STTX=" + d0 + "^" + VistaGlobalStore.pieceOf(x, "^", 1) + "^" + m);
            }
        }
        out.add(0, String.valueOf(n - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse exportQueueState(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        Map<String, Map<String, Integer>> stateArray = new TreeMap<>();
        List<String> iens = store.orderIens("MAG2005");
        for (String i : iens) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String state = store.piece("MAG2005", i, "0", 2);
            if (state == null || state.isEmpty()) {
                continue;
            }
            if ("SUCCESS".equals(state) || "IGNORE".equals(state) || "NOT ON FILE".equals(state)) {
                continue;
            }
            stateArray.computeIfAbsent(i, k -> new TreeMap<>()).merge(state, 1, Integer::sum);
        }
        int nout = 1;
        for (Map.Entry<String, Map<String, Integer>> e : stateArray.entrySet()) {
            String x = store.get("MAG2005", e.getKey(), "0");
            nout++;
            out.add((x == null ? "" : x) + "^" + e.getKey());
            for (Map.Entry<String, Integer> s : e.getValue().entrySet()) {
                nout++;
                out.add("^" + s.getKey() + "^" + s.getValue());
            }
        }
        out.add(0, String.valueOf(nout - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse formatPatientName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Patient Identified");
        }
        String hl7 = store.get("DPT", dfn, "0");
        if (hl7 == null || hl7.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No patient found with DFN=" + dfn);
        }
        String family = VistaGlobalStore.pieceOf(hl7, "^", 1);
        String given = VistaGlobalStore.pieceOf(hl7, "^", 2);
        String middle = VistaGlobalStore.pieceOf(hl7, "^", 3);
        String suffix = VistaGlobalStore.pieceOf(hl7, "^", 4);
        String prefix = VistaGlobalStore.pieceOf(hl7, "^", 5);
        String dicom = family + "^" + given + "^" + middle + "^" + prefix + "^" + suffix;
        return VistaRpc.RpcResponse.single(req.rpcName(), dicom);
    }

    private VistaRpc.RpcResponse getAeEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String app = req.arg(0);
        String location = req.arg(1);
        List<String> out = new ArrayList<>();
        if (app.isEmpty()) {
            out.add("-1,No Application Name specified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (location.isEmpty()) {
            out.add("-3,No Location specified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("MAG2005");
        int match = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String inst = store.get("MAG2005", ien, "0");
            if (inst == null) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(inst, "^", 3);
            String name = VistaGlobalStore.pieceOf(inst, "^", 1);
            if (location.equals(loc) && app.equals(name)) {
                match++;
                if (match == 1) {
                    out.add("SERVICE MESSAGE=");
                }
                out.add(inst);
            }
        }
        if (match == 0) {
            out.add("-2,No entry for Application Name \"" + app + "\" at location \"" + location + "\".");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAeEntryLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String service = req.arg(0);
        String role = req.arg(1);
        String location = req.arg(2);
        List<String> out = new ArrayList<>();
        if (location.isEmpty()) {
            out.add("-2`No LOCATION provided.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (service.isEmpty()) {
            out.add("-2`No SERVICE provided.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (role.isEmpty()) {
            out.add("-2`No ROLE provided.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String data = store.get("MAG2005", ien, "0");
            if (data == null) {
                continue;
            }
            if (!location.equals(VistaGlobalStore.pieceOf(data, "^", 3))) {
                continue;
            }
            String ds = store.get("MAG2005", ien, "3");
            if (ds != null && !ds.isEmpty()) {
                out.add(data);
                break;
            }
        }
        if (out.isEmpty()) {
            out.add("-1`No title for \"" + service + "\", \"" + role + "\" at location \"" + location + "\".");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getBasicImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        List<String> out = new ArrayList<>();
        if (d0.isEmpty()) {
            out.add("-1,Invalid IEN (" + d0 + ")");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("MAG2005", d0)) {
            out.add("-2,No data for \"" + d0 + "\".");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String data = store.get("MAG2005", d0, "0");
        if (data != null && !data.isEmpty()) {
            out.add("0^" + data);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getConByDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(0);
        String service = req.arg(1);
        String status = req.arg(2);
        String date = req.arg(3);
        String gmrcien = req.arg(4);
        if (sort.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,SORTORDER required");
        }
        if (!"ASCENDING".equals(sort) && !"DESCENDING".equals(sort)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2,SORTORDER must be either ASCENDING or DESCENDING, not \"" + sort + "\"");
        }
        if (service.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,SERVICE required");
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4,STATUS (2, 5, 6, 8 or 9) required");
        }
        if (!"2".equals(status) && !"5".equals(status) && !"6".equals(status)
                && !"8".equals(status) && !"9".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-5,STATUS (2, 5, 6, 8 or 9) required, not \"" + status + "\"");
        }
        if (date.isEmpty() && gmrcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6,DATE required (may be null)");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), gmrcien);
    }

    private VistaRpc.RpcResponse getConByGmrcien(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gmrcien = req.arg(0);
        String direction = req.arg(1);
        String services = req.arg(2);
        if (direction.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,DIRECTION required");
        }
        if (!"ASCENDING".equals(direction) && !"DESCENDING".equals(direction)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2,DIRECTION must be either ASCENDING or DESCENDING, not \"" + direction + "\"");
        }
        if (gmrcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,GMRCIEN is required (may be null)");
        }
        if (services.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4,SERVICES is required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), gmrcien);
    }

    private VistaRpc.RpcResponse getConByPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(0);
        String dfn = req.arg(1);
        String date = req.arg(2);
        String gmrcien = req.arg(3);
        if (sort.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,SORTORDER required");
        }
        if (!"ASCENDING".equals(sort) && !"DESCENDING".equals(sort)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2,SORTORDER must be either ASCENDING or DESCENDING, not \"" + sort + "\"");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,DFN required and may not be null");
        }
        if (date.isEmpty() && gmrcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4,DATE required and may not be null");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), gmrcien);
    }

    private VistaRpc.RpcResponse getConImages(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gmrcien = req.arg(0);
        List<String> out = new ArrayList<>();
        int i = 1;
        if (!gmrcien.isEmpty()) {
            String tiu = store.get("TIU8925", gmrcien, "16");
            if (tiu != null && !tiu.isEmpty()) {
                List<String> iens = store.orderIens("TIU89251");
                for (String t : iens) {
                    if (t == null || t.isEmpty()) {
                        continue;
                    }
                    String mag = store.piece("TIU89251", t, "0", 2);
                    if (mag != null && !mag.isEmpty()) {
                        i++;
                        out.add(mag);
                    }
                }
            }
        }
        out.add(0, String.valueOf(i - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getConServices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        Map<String, String> alpha = new TreeMap<>();
        String service = "";
        while (!(service = store.treeOrder("MAG", 1, "2006.5831", "B", service)).isEmpty()) {
            String ien = store.treeOrder("MAG", 1, "2006.5831", "B", service, "");
            if (ien.isEmpty()) {
                continue;
            }
            String name = k.diqGet1(123.5, ien, ".01", "E");
            if (name == null || name.isEmpty()) {
                name = service;
            }
            alpha.put(name, ien);
        }
        int nout = 1;
        for (Map.Entry<String, String> e : alpha.entrySet()) {
            out.add(e.getKey() + "^" + e.getValue());
            nout++;
        }
        if (out.isEmpty()) {
            out.add(String.valueOf(nout - 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDomain(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), resolveDomain(store));
    }

    private String resolveDomain(VistaGlobalStore store) {
        // KSP^XUPARAM("WHERE") -> $P($G(^DIC(4.2,(+^XTV(8989.3,1,0)),0)),"^")
        String inst = store.get("XTV89893", "1", "0");
        String instIen = inst == null ? "" : VistaGlobalStore.pieceOf(inst, "^", 1);
        if (!instIen.isEmpty()) {
            String dic42 = store.get("DIC42", instIen, "0");
            if (dic42 != null) {
                String where = VistaGlobalStore.pieceOf(dic42, "^", 1);
                if (where != null && !where.isEmpty()) {
                    return where;
                }
            }
        }
        // Fallback: ^DD("SITE")
        String site = store.get("DD", "SITE", "0");
        if (site == null) {
            site = "";
        }
        if (!site.contains(".DOMAIN")) {
            site = site + ".DOMAIN";
        }
        return site;
    }

    private VistaRpc.RpcResponse getExportImageSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        Map<String, Map<String, Integer>> count = new LinkedHashMap<>();
        List<String> iens = store.orderIens("MAG2005");
        for (String d0 : iens) {
            if (d0 == null || d0.isEmpty()) {
                continue;
            }
            String y = store.get("MAG2005", d0, "1");
            if (y == null || y.isEmpty()) {
                continue;
            }
            String state = VistaGlobalStore.pieceOf(y, "^", 2);
            String dt = VistaGlobalStore.pieceOf(y, "^", 3);
            if (state.isEmpty() || dt.isEmpty()) {
                continue;
            }
            count.computeIfAbsent(state, k -> new TreeMap<>()).merge(dt, 1, Integer::sum);
        }
        int n = 0;
        for (Map.Entry<String, Map<String, Integer>> e : count.entrySet()) {
            for (Map.Entry<String, Integer> t : e.getValue().entrySet()) {
                n++;
                out.add(e.getKey() + "^" + t.getKey() + "^" + t.getValue());
            }
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getExportQueueSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String site = req.arg(0);
        List<String> out = new ArrayList<>();
        if (site.isEmpty()) {
            out.add("-1,Location not specified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        Map<String, Integer> counts = new TreeMap<>();
        List<String> iens = store.orderIens("MAG2005");
        for (String d0 : iens) {
            if (d0 == null || d0.isEmpty()) {
                continue;
            }
            String y = store.get("MAG2005", d0, "0");
            if (y == null) {
                continue;
            }
            String state = VistaGlobalStore.pieceOf(y, "^", 2);
            if ("FAIL".equals(state) || "WAITING".equals(state) || "XMIT".equals(state)) {
                counts.merge(state, 1, Integer::sum);
            }
        }
        int nout = 1;
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            nout++;
            out.add(e.getKey() + "^" + e.getValue());
        }
        out.add(0, String.valueOf(nout - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getGatewayInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String host = req.arg(0);
        List<String> out = new ArrayList<>();
        if (host.isEmpty()) {
            out.add("-1,No HostName provided.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String lower = host.toLowerCase();
        String d0 = null;
        List<String> iens = store.orderIens("MAG2005");
        for (String i : iens) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String name = store.get("MAG2005", i, "0");
            if (name != null && name.toLowerCase().equals(lower)) {
                d0 = i;
                break;
            }
        }
        if (d0 == null) {
            out.add("-2,Cannot find info for \"" + lower + "\".");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int n = 1;
        String x = store.get("MAG2005", d0, "0");
        if (x != null) {
            String loc = VistaGlobalStore.pieceOf(x, "^", 3);
            if (!loc.isEmpty()) {
                n++;
                out.add("Loc=" + loc);
            }
        }
        out.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getHighestHl7(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // S OUT=+$O(^MAGDHL7(2006.5," "),-1)
        String highest = store.treeOrder("MAGDHL7", -1, "2006.5", " ");
        if (highest == null || highest.isEmpty()) {
            highest = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), highest);
    }

    private VistaRpc.RpcResponse getHospLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        int count = 0;
        for (String i : iens) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String name = store.get("DIC4", i, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (!location.isEmpty() && !name.toLowerCase().startsWith(location.toLowerCase())) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(name, "^", 3);
            if (!"C".equals(type) && !"M".equals(type) && !"W".equals(type)
                    && !"Z".equals(type) && !"N".equals(type) && !"OR".equals(type)) {
                continue;
            }
            count++;
            out.add(VistaGlobalStore.pieceOf(name, "^", 1) + "^" + VistaGlobalStore.pieceOf(name, "^", 2));
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MPI");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String icn = k.mpifGetIcn(dfn);
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MPI");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), icn);
    }
}
