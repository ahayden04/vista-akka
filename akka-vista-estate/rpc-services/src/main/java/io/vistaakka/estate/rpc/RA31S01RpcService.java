package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * RADIOLOGY/NUCLEAR MEDICINE (RA) remote procedure service.
 * Package: RA, ^DIC(9.4) IEN 31.
 */
public final class RA31S01RpcService implements VistaRpcService {

    private static final String G_ORDERS = "ORD10098";   // ^RA(75.1) RAD/NUC MED ORDERS
    private static final String G_PATIENT = "ORD10143";  // ^RA(70) RAD/NUC MED PATIENT

    @Override
    public String packagePrefix() {
        return "RA";
    }

    @Override
    public int packageIen() {
        return 31;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "RAMAG EXAM COMPLETE",
                "RAMAG EXAM ORDER",
                "RAMAG EXAM REGISTER",
                "RAMAG EXAM STATUS REQUIREMENTS",
                "RAMAG EXAMINED",
                "RAMAG EXAM CANCEL",
                "RAMAG ORDER CANCEL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName() == null ? "" : req.rpcName();
        return switch (rpc) {
            case "RAMAG EXAM COMPLETE" -> examComplete(req, store);
            case "RAMAG EXAM ORDER" -> examOrder(req, store);
            case "RAMAG EXAM REGISTER" -> examRegister(req, store);
            case "RAMAG EXAM STATUS REQUIREMENTS" -> examStatusRequirements(req, store);
            case "RAMAG EXAMINED" -> examined(req, store);
            case "RAMAG EXAM CANCEL" -> examCancel(req, store);
            case "RAMAG ORDER CANCEL" -> orderCancel(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by RA package");
        };
    }

    // ------------------------------------------------------------------
    // RAMAG EXAM COMPLETE  (COMPLETE^RAMAGRP1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examComplete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAM COMPLETE";
        String raCase = req.arg(0);
        if (raCase == null || raCase.isBlank()) {
            return missingRequired(rpc, "RACASE");
        }
        String caseIen = firstPiece(raCase);
        if (caseIen.isEmpty() || !store.exists(G_PATIENT, caseIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam/case not found: " + raCase));
        }
        String status = store.get(G_PATIENT, caseIen, "0");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam/case has no status"));
        }
        String statusCode = VistaGlobalStore.pieceOf(status, "^", 1);
        if ("C".equals(statusCode)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam already cancelled"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(caseIen + "^" + statusCode + "^COMPLETE");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG EXAM ORDER  (ORDER^RAMAGRP1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAM ORDER";
        String dfn = req.arg(0);
        String procedure = req.arg(2);
        String reqDate = req.arg(3);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing patient DFN"));
        }
        // REQDTE validation: empty/undefined -> invalid value error (matches YDB).
        String fmDate = VistaGlobalStore.formatFmDate(reqDate);
        if (fmDate == null || fmDate.isEmpty() || "0".equals(fmDate)) {
            String shown = (reqDate == null || reqDate.isEmpty())
                    ? "<UNDEFINED>"
                    : "'" + reqDate + "'";
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-3^1",
                    "-3^Parameter 'REQDTE' has an invalid value.^ORDER+19~RAMAGRP1^E",
                    "^REQDTE=" + shown));
        }
        if (procedure == null || procedure.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing procedure"));
        }
        // Allocate a new order IEN by scanning existing orders.
        List<String> iens = store.orderIens(G_ORDERS);
        long max = 0L;
        if (iens != null) {
            for (String s : iens) {
                try {
                    long v = Long.parseLong(s.trim());
                    if (v > max) {
                        max = v;
                    }
                } catch (NumberFormatException ignored) {
                    // skip non-numeric
                }
            }
        }
        long newIen = max + 1;
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(Long.toString(newIen));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG EXAM REGISTER  (REGISTER^RAMAGRP1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examRegister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAM REGISTER";
        String orderIen = req.arg(0);
        String examDate = req.arg(1);
        // MUMPS: S EXMDTE1=$$HL7TFM^XLFDT($G(EXMDTE))  I EXMDTE1'>0 -> IPVE error
        // HL7TFM converts an HL7 timestamp (YYYYMMDDHHMMSS) to FileMan date.
        // A bare 7-digit value like "3261204" is NOT a valid HL7 TS -> returns 0.
        String fmDate = hl7ToFm(examDate);
        if (fmDate == null || fmDate.isEmpty() || "0".equals(fmDate)) {
            String shown = (examDate == null || examDate.isEmpty())
                    ? "<UNDEFINED>"
                    : "'" + examDate + "'";
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-3^1",
                    "-3^Parameter 'EXMDTE' has an invalid value.^REGISTER+17~RAMAGRP1^E",
                    "^EXMDTE=" + shown));
        }
        if (orderIen == null || orderIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing order IEN"));
        }
        String oIen = firstPiece(orderIen);
        if (oIen.isEmpty() || !store.exists(G_ORDERS, oIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Order not found: " + orderIen));
        }
        // Allocate a new case IEN in the patient file.
        List<String> iens = store.orderIens(G_PATIENT);
        long max = 0L;
        if (iens != null) {
            for (String s : iens) {
                try {
                    long v = Long.parseLong(s.trim());
                    if (v > max) {
                        max = v;
                    }
                } catch (NumberFormatException ignored) {
                    // skip
                }
            }
        }
        long newCase = max + 1;
        List<String> out = new ArrayList<>();
        out.add("1");
        // Case IEN ^ order IEN ^ ... ^ exam date (piece 6)
        out.add(newCase + "^" + oIen + "^^^^" + fmDate);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG EXAM STATUS REQUIREMENTS  (EXMSTREQ^RAMAGRP2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examStatusRequirements(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAM STATUS REQUIREMENTS";
        String action = req.arg(0);
        // RACTION validation: empty/undefined -> invalid value error (matches YDB).
        if (action == null || action.isBlank()) {
            String shown = (action == null || action.isEmpty())
                    ? "''"
                    : "'" + action + "'";
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-3^1",
                    "-3^Parameter 'RACTION' has an invalid value.^EXMSTREQ+19~RAMAGRP2^E",
                    "^RACTION=" + shown));
        }
        String act = action.trim().toUpperCase();
        String statusIen;
        if ("C".equals(act)) {
            statusIen = "9"; // cancelled status
        } else if ("E".equals(act)) {
            statusIen = "1"; // examined status
        } else {
            return VistaRpc.RpcResponse.array(rpc, List.of(
                    "-3^1",
                    "-3^Parameter 'RACTION' has an invalid value.^EXMSTREQ+19~RAMAGRP2^E",
                    "^RACTION='" + action + "'"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(statusIen);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG EXAMINED  (EXAMINED^RAMAGRP2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examined(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAMINED";
        String raCase = req.arg(0);
        if (raCase == null || raCase.isBlank()) {
            return missingRequired(rpc, "RACASE");
        }
        String caseIen = firstPiece(raCase);
        if (caseIen.isEmpty() || !store.exists(G_PATIENT, caseIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam/case not found: " + raCase));
        }
        String status = store.get(G_PATIENT, caseIen, "0");
        String statusCode = status == null ? "" : VistaGlobalStore.pieceOf(status, "^", 1);
        if ("C".equals(statusCode)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam already cancelled"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(caseIen + "^EXAMINED");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG EXAM CANCEL  (EXAMCANC^RAMAGRP1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse examCancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG EXAM CANCEL";
        String raCase = req.arg(0);
        String reason = req.arg(1);
        if (raCase == null || raCase.isBlank()) {
            return missingRequired(rpc, "RACASE");
        }
        if (reason == null || reason.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing cancellation reason"));
        }
        String caseIen = firstPiece(raCase);
        if (caseIen.isEmpty() || !store.exists(G_PATIENT, caseIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam/case not found: " + raCase));
        }
        String status = store.get(G_PATIENT, caseIen, "0");
        String statusCode = status == null ? "" : VistaGlobalStore.pieceOf(status, "^", 1);
        if ("C".equals(statusCode)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Exam already cancelled"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(caseIen + "^CANCELLED^" + reason);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // RAMAG ORDER CANCEL  (ORDCANC^RAMAGRP1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse orderCancel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = "RAMAG ORDER CANCEL";
        String orderIen = req.arg(0);
        String reason = req.arg(1);
        if (orderIen == null || orderIen.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing order IEN"));
        }
        if (reason == null || reason.isBlank()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Missing cancellation reason"));
        }
        String oIen = firstPiece(orderIen);
        if (oIen.isEmpty() || !store.exists(G_ORDERS, oIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Order not found: " + orderIen));
        }
        String status = store.get(G_ORDERS, oIen, "0");
        String statusCode = status == null ? "" : VistaGlobalStore.pieceOf(status, "^", 1);
        if ("C".equals(statusCode)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0", "-1^Order already cancelled"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(oIen + "^CANCELLED^" + reason);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
    private static VistaRpc.RpcResponse missingRequired(String rpc, String param) {
        return VistaRpc.RpcResponse.array(rpc, List.of(
                "-10^2",
                "-10^Missing required parameters.^CHKREQ+6~RAUTL22^E",
                "-8^Required parameter '" + param + "' has no value.^CHKREQ+5~RAUTL22^E"));
    }

    private static String firstPiece(String value) {
        if (value == null) {
            return "";
        }
        String p = VistaGlobalStore.pieceOf(value, "^", 1);
        return p == null ? "" : p.trim();
    }

    /**
     * Faithful reimplementation of HL7TFM^XLFDT: converts an HL7 timestamp
     * (YYYY[MM[DD[HH[MM[SS]]]]]) to a FileMan date/time. Returns "0" (or null)
     * when the input is not a valid HL7 timestamp. A bare 7-digit value such as
     * "3261204" is not a valid HL7 TS and yields 0, matching YottaDB behavior.
     */
    private static String hl7ToFm(String hl7) {
        if (hl7 == null) {
            return "0";
        }
        String s = hl7.trim();
        if (s.isEmpty()) {
            return "0";
        }
        // Strip optional timezone / precision suffix after a '.' or '+'/'-'
        int cut = s.length();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '.' || c == '+' || c == '-' || c == ' ') {
                cut = i;
                break;
            }
        }
        s = s.substring(0, cut);
        if (s.isEmpty()) {
            return "0";
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return "0";
            }
        }
        int len = s.length();
        // HL7 TS must be at least 4 digits (year) and at most 14 (YYYYMMDDHHMMSS).
        if (len < 4 || len > 14) {
            return "0";
        }
        // Only even-length precision steps are valid: 4,6,8,10,12,14
        if ((len & 1) != 0) {
            return "0";
        }
        int year;
        int month = 1;
        int day = 1;
        int hour = 0;
        int minute = 0;
        int second = 0;
        try {
            year = Integer.parseInt(s.substring(0, 4));
            if (len >= 6) {
                month = Integer.parseInt(s.substring(4, 6));
            }
            if (len >= 8) {
                day = Integer.parseInt(s.substring(6, 8));
            }
            if (len >= 10) {
                hour = Integer.parseInt(s.substring(8, 10));
            }
            if (len >= 12) {
                minute = Integer.parseInt(s.substring(10, 12));
            }
            if (len >= 14) {
                second = Integer.parseInt(s.substring(12, 14));
            }
        } catch (NumberFormatException e) {
            return "0";
        }
        if (year < 1) {
            return "0";
        }
        if (month < 1 || month > 12) {
            return "0";
        }
        if (day < 1 || day > 31) {
            return "0";
        }
        if (hour < 0 || hour > 23) {
            return "0";
        }
        if (minute < 0 || minute > 59) {
            return "0";
        }
        if (second < 0 || second > 59) {
            return "0";
        }
        // FileMan date: (year-1700)*10000 + month*100 + day
        long fmDate = (long) (year - 1700) * 10000L + (long) month * 100L + day;
        if (fmDate <= 0) {
            return "0";
        }
        // Append time as fractional part: .HHMMSS
        if (len >= 10) {
            StringBuilder sb = new StringBuilder();
            sb.append(fmDate);
            sb.append('.');
            sb.append(String.format("%02d", hour));
            sb.append(String.format("%02d", minute));
            sb.append(String.format("%02d", second));
            return sb.toString();
        }
        return Long.toString(fmDate);
    }
}