package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S10RpcService implements VistaRpcService {

    private static final String OSEP = "^";
    private static final String SSEP = "`";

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
                "MAGV GET PAT INFO",
                "MAGV GET PAT ORDERS",
                "MAGV GET PAT REF ATTS",
                "MAGV GET PROC REF ATTS",
                "MAGV GET PROCEDURE INFO",
                "MAGV GET RAD DX CODES",
                "MAGV GET RAD IMAGING LOCATIONS",
                "MAGV GET RAD STD RPTS",
                "MAGV GET RADIOLOGY PROCEDURES",
                "MAGV GET REPORT",
                "MAGV GET SERIES",
                "MAGV GET SERVICE INST LIST",
                "MAGV GET SOP DATA",
                "MAGV GET STUDY",
                "MAGV GET WORK ITEM MODALITIES",
                "MAGV GET WORK ITEM PROCEDURES",
                "MAGV GET WORK ITEM SOURCES",
                "MAGV IMPORT STATUS",
                "MAGV INACTIVATE INSTANCE FILE",
                "MAGV INACTIVATE PAT REF",
                "MAGV INACTIVATE PROC REF",
                "MAGV INACTIVATE SERIES",
                "MAGV INACTIVATE SOP",
                "MAGV INACTIVATE STUDY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGV GET PAT INFO" -> getPatInfo(req, store);
            case "MAGV GET PAT ORDERS" -> getPatOrders(req, store);
            case "MAGV GET PAT REF ATTS" -> getPatRefAtts(req, store);
            case "MAGV GET PROC REF ATTS" -> getProcRefAtts(req, store);
            case "MAGV GET PROCEDURE INFO" -> getProcedureInfo(req, store);
            case "MAGV GET RAD DX CODES" -> getRadDxCodes(req, store);
            case "MAGV GET RAD IMAGING LOCATIONS" -> getRadImagingLocations(req, store);
            case "MAGV GET RAD STD RPTS" -> getRadStdRpts(req, store);
            case "MAGV GET RADIOLOGY PROCEDURES" -> getRadiologyProcedures(req, store);
            case "MAGV GET REPORT" -> getReport(req, store);
            case "MAGV GET SERIES" -> getSeries(req, store);
            case "MAGV GET SERVICE INST LIST" -> getServiceInstList(req, store);
            case "MAGV GET SOP DATA" -> getSopData(req, store);
            case "MAGV GET STUDY" -> getStudy(req, store);
            case "MAGV GET WORK ITEM MODALITIES" -> getWorkItemFilter(req, store, "Modality");
            case "MAGV GET WORK ITEM PROCEDURES" -> getWorkItemFilter(req, store, "Procedure");
            case "MAGV GET WORK ITEM SOURCES" -> getWorkItemFilter(req, store, "Source");
            case "MAGV IMPORT STATUS" -> importStatus(req, store);
            case "MAGV INACTIVATE INSTANCE FILE" -> inactivate(req, store, "2005.65", req.arg(0), req.arg(1), req.arg(2));
            case "MAGV INACTIVATE PAT REF" -> inactivate(req, store, "2005.6", req.arg(0), "0", "0");
            case "MAGV INACTIVATE PROC REF" -> inactivate(req, store, "2005.61", req.arg(0), req.arg(1), req.arg(2));
            case "MAGV INACTIVATE SERIES" -> inactivate(req, store, "2005.63", req.arg(0), req.arg(1), req.arg(2));
            case "MAGV INACTIVATE SOP" -> inactivate(req, store, "2005.64", req.arg(0), req.arg(1), req.arg(2));
            case "MAGV INACTIVATE STUDY" -> inactivate(req, store, "2005.62", req.arg(0), req.arg(1), req.arg(2));
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- RPC 1: MAGV GET PAT INFO ----
    private VistaRpc.RpcResponse getPatInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patRefIen = req.arg(0);
        if (patRefIen == null || patRefIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + SSEP + "PATIENT REFERENCE IEN NOT RECEIVED");
        }
        if (!isNumeric(patRefIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + SSEP + "INVALID PATIENT REFERENCE IEN FORMAT");
        }
        if (!store.exists("MAG2005", patRefIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3" + SSEP + SSEP + "PATIENT REFERENCE NOT FOUND");
        }
        String idType = store.piece("MAG2005", patRefIen, "0", 2);
        if (!"D".equals(idType)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + SSEP + "VA DFNs ONLY");
        }
        String epi = store.piece("MAG2005", patRefIen, "0", 3);
        if (epi == null || epi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5" + SSEP + SSEP + "MISSING ENTERPRISE PATIENT ID");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        out.add("NAME" + OSEP + store.piece("DPT", epi, "0", 1) + SSEP);
        out.add("SEX" + OSEP + store.piece("DPT", epi, "0", 2) + SSEP);
        out.add("DOB" + OSEP + VistaGlobalStore.formatFmDate(store.piece("DPT", epi, "0", 3)) + SSEP);
        out.add("ENTERPRISE PATIENT ID" + OSEP + epi + SSEP);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 2: MAGV GET PAT ORDERS ----
    private VistaRpc.RpcResponse getPatOrders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pid = req.arg(0);
        String ordrType = req.arg(4);
        String start = req.arg(5);
        String stop = req.arg(6);
        if (ordrType == null || ordrType.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Undefined or mis-formatted Order Type.");
        }
        if (!"CON".equals(ordrType) && !"RAD".equals(ordrType) && !"LAB".equals(ordrType)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Unsupported Order Type " + ordrType + ".");
        }
        if (start == null || start.isEmpty() || !isNumeric(start)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Unexpected Order Start Date format.");
        }
        if (stop == null || stop.isEmpty() || !isNumeric(stop)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Unexpected Order Stop Date format.");
        }
        if (pid == null || pid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Undefined Patient Identifier.");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        List<String> iens = store.orderIens("OR100");
        for (String ien : iens) {
            String p = store.piece("OR100", ien, "0", 1);
            if (pid.equals(p)) {
                out.add("0" + SSEP + ien + OSEP + store.piece("OR100", ien, "0", 2) + SSEP);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 3: MAGV GET PAT REF ATTS ----
    private VistaRpc.RpcResponse getPatRefAtts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return refresh(req, store, "2005.6", req.arg(0));
    }

    // ---- RPC 4: MAGV GET PROC REF ATTS ----
    private VistaRpc.RpcResponse getProcRefAtts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return refresh(req, store, "2005.61", req.arg(1));
    }

    // ---- RPC 5: MAGV GET PROCEDURE INFO ----
    private VistaRpc.RpcResponse getProcedureInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String procRefIen = req.arg(1);
        VistaRpc.RpcResponse procAtts = refresh(req, store, "2005.61", procRefIen);
        List<String> procList = procAtts.lines();
        if (!procList.isEmpty() && procList.get(0) != null && procList.get(0).startsWith("-")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), procList.get(0));
        }
        String spclty = null;
        String accnum = null;
        for (String line : procList) {
            String namval = piece(line, SSEP, 1);
            String key = piece(namval, OSEP, 1);
            if ("PROCEDURE TYPE".equals(key)) {
                spclty = piece(namval, OSEP, 2);
            } else if ("ACCESSION NUMBER".equals(key)) {
                accnum = piece(namval, OSEP, 2);
            }
        }
        if (spclty == null || spclty.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-21" + SSEP + SSEP + "No specialty associated with procedure reference");
        }
        if (accnum == null || accnum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-22" + SSEP + SSEP + "No accession number associated with procedure reference");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        out.add("PROCEDURE TYPE" + OSEP + spclty + SSEP);
        out.add("ACCESSION NUMBER" + OSEP + accnum + SSEP);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 6: MAGV GET RAD DX CODES ----
    private VistaRpc.RpcResponse getRadDxCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        out.add("<ArrayOfDiagnosticCode>");
        for (String ien : store.orderIens("DIC4")) {
            if (ien.compareTo("A") > 0) {
                break;
            }
            String inactive = store.piece("DIC4", ien, "0", 5);
            if ("Y".equals(inactive)) {
                continue;
            }
            out.add("<DiagnosticCode>");
            out.add("<Id>" + ien + "</Id>");
            out.add("<Name>" + safe(store.piece("DIC4", ien, "0", 1)) + "</Name>");
            out.add("<Description>" + safe(store.piece("DIC4", ien, "0", 2)) + "</Description>");
            out.add("</DiagnosticCode>");
        }
        out.add("</ArrayOfDiagnosticCode>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 7: MAGV GET RAD IMAGING LOCATIONS ----
    private VistaRpc.RpcResponse getRadImagingLocations(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        out.add("<ArrayOfImagingLocation>");
        for (String ien : store.orderIens("DIC42")) {
            if (ien.compareTo("A") > 0) {
                break;
            }
            String inactive = store.piece("DIC42", ien, "0", 19);
            boolean active = (inactive == null || inactive.isEmpty())
                    || (isNumeric(inactive) && inactive.compareTo(todayFm()) > 0);
            if (!active) {
                continue;
            }
            out.add("<ImagingLocation>");
            out.add("<Id>" + ien + "</Id>");
            out.add("<Name>" + safe(store.piece("DIC42", ien, "0", 1)) + "</Name>");
            String credit = store.piece("DIC42", ien, "0", 2);
            if (credit != null && !credit.isEmpty()) {
                out.add("<CreditMethod>" + credit + "</CreditMethod>");
            }
            out.add("</ImagingLocation>");
        }
        out.add("</ArrayOfImagingLocation>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 8: MAGV GET RAD STD RPTS ----
    private VistaRpc.RpcResponse getRadStdRpts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        out.add("<ArrayOfStandardReport>");
        for (String ien : store.orderIens("DIC49")) {
            if (ien.compareTo("A") > 0) {
                break;
            }
            out.add("<StandardReport>");
            out.add("<Id>" + ien + "</Id>");
            out.add("<ReportName>" + safe(store.piece("DIC49", ien, "0", 1)) + "</ReportName>");
            String text = safe(store.piece("DIC49", ien, "0", 2));
            if (!text.isEmpty()) {
                out.add("<ReportText>" + text + "</ReportText>");
            }
            out.add("</StandardReport>");
        }
        out.add("</ArrayOfStandardReport>");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 9: MAGV GET RADIOLOGY PROCEDURES ----
    private VistaRpc.RpcResponse getRadiologyProcedures(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stationUm = req.arg(0);
        String ienMagLoc = req.arg(1);
        String ienRaProc = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("0");
        if (ienRaProc != null && !ienRaProc.isEmpty() && isNumeric(ienRaProc)) {
            if (store.exists("DIC4", ienRaProc)) {
                out.add("0" + OSEP + ienRaProc + OSEP + safe(store.piece("DIC4", ienRaProc, "0", 1)));
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (ienMagLoc != null && !ienMagLoc.isEmpty() && isNumeric(ienMagLoc)) {
            for (String ien : store.orderIens("DIC4")) {
                out.add("0" + OSEP + ien + OSEP + safe(store.piece("DIC4", ien, "0", 1)));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 10: MAGV GET REPORT ----
    private VistaRpc.RpcResponse getReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String procRefIen = req.arg(1);
        VistaRpc.RpcResponse procAtts = refresh(req, store, "2005.61", procRefIen);
        List<String> procList = procAtts.lines();
        if (!procList.isEmpty() && procList.get(0) != null && procList.get(0).startsWith("-")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), procList.get(0));
        }
        String spclty = null;
        String accnum = null;
        for (String line : procList) {
            String namval = piece(line, SSEP, 1);
            String key = piece(namval, OSEP, 1);
            if ("PROCEDURE TYPE".equals(key)) {
                spclty = piece(namval, OSEP, 2);
            } else if ("ACCESSION NUMBER".equals(key)) {
                accnum = piece(namval, OSEP, 2);
            }
        }
        if (spclty == null || spclty.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-21" + SSEP + SSEP + "No specialty associated with procedure reference");
        }
        if (accnum == null || accnum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-22" + SSEP + SSEP + "No accession number associated with procedure reference");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        out.add("ACCESSION NUMBER" + OSEP + accnum + SSEP);
        out.add("REPORT TEXT" + OSEP + safe(store.piece("TIU8925", accnum, "0", 1)) + SSEP);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 11: MAGV GET SERIES ----
    private VistaRpc.RpcResponse getSeries(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return refresh(req, store, "2005.63", req.arg(1));
    }

    // ---- RPC 12: MAGV GET SERVICE INST LIST ----
    private VistaRpc.RpcResponse getServiceInstList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String name = safe(store.piece("MAG2005", ien, "0", 1));
            out.add("0" + SSEP + ien + OSEP + name);
        }
        out.add(0, String.valueOf(out.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 13: MAGV GET SOP DATA ----
    private VistaRpc.RpcResponse getSopData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return refresh(req, store, "2005.64", req.arg(1));
    }

    // ---- RPC 14: MAGV GET STUDY ----
    private VistaRpc.RpcResponse getStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return refresh(req, store, "2005.62", req.arg(1));
    }

    // ---- RPC 15-17: MAGV GET WORK ITEM * ----
    private VistaRpc.RpcResponse getWorkItemFilter(VistaRpc.RpcRequest req, VistaGlobalStore store, String filter) {
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP + "1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 18: MAGV IMPORT STATUS ----
    private VistaRpc.RpcResponse importStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uids = req.arg(0);
        if (uids == null || uids.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0|0");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        String[] parts = uids.split("\\^");
        for (String uid : parts) {
            if (uid == null || uid.isEmpty()) {
                continue;
            }
            String status = store.piece("MAG2005", uid, "0", 2);
            out.add("0" + SSEP + uid + OSEP + safe(status) + SSEP);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- RPC 19-24: MAGV INACTIVATE * ----
    private VistaRpc.RpcResponse inactivate(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                            String file, String ien, String parentIen, String override) {
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + SSEP + "IEN not provided");
        }
        if (!isNumeric(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + SSEP + "Invalid IEN format");
        }
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + "Record IEN not found in file");
        }
        String status = store.piece("MAG2005", ien, "0", 2);
        if ("I".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + SSEP + "Entry already inactive");
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        out.add("FILE" + OSEP + file + SSEP);
        out.add("IEN" + OSEP + ien + SSEP);
        out.add("STATUS" + OSEP + "I" + SSEP);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- Shared REFRESH helper ----
    private VistaRpc.RpcResponse refresh(VistaRpc.RpcRequest req, VistaGlobalStore store, String file, String ien) {
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1" + SSEP + SSEP + "IEN not provided");
        }
        if (!isNumeric(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + SSEP + SSEP + "Invalid IEN format");
        }
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4" + SSEP + "IEN does not exist in " + file);
        }
        List<String> out = new ArrayList<>();
        out.add("0" + SSEP);
        out.add("FILE" + OSEP + file + SSEP);
        out.add("IEN" + OSEP + ien + SSEP);
        out.add("STATUS" + OSEP + safe(store.piece("MAG2005", ien, "0", 2)) + SSEP);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static String piece(String s, String delim, int idx) {
        if (s == null) {
            return "";
        }
        String[] parts = s.split(java.util.regex.Pattern.quote(delim), -1);
        if (idx < 1 || idx > parts.length) {
            return "";
        }
        return parts[idx - 1];
    }

    private static String todayFm() {
        java.time.LocalDate d = java.time.LocalDate.now();
        long days = java.time.temporal.ChronoUnit.DAYS.between(
                java.time.LocalDate.of(1840, 12, 31), d);
        return String.valueOf(days);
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

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}