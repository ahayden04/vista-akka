package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S04RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VEJDWPB USER/PAID DATA",
                "VEJD DDR GETS ENTRY DATA",
                "VEJD DDR LISTER",
                "VEJD DDVG LIST FILE",
                "VEJD ORWCV VST",
                "VEJD SR 130 LOOKUP",
                "VEJD TPA SENSITIVE PAT TEXT",
                "VEJDG TIU DOCUMENTS BY CONTEXT",
                "VEJDWPB ORQQVI VITALS",
                "VEJDWPB ORWCS LST CONSULT RPTS",
                "VEJDWPB ORWMC PATIENT PROCED",
                "VEJDWPB ORWRA REPORT TEXT",
                "VEJD DDVG LIST FILE 1",
                "VEJD HL7 EXPAND",
                "VEJD HL7 EXPAND 773",
                "VEJD HL7 EXPAND ONE",
                "VEJD HL7 SIZE",
                "VEJD XUTIL GET WORD",
                "VEJDVG MED ORDER ENTRY",
                "VEJDVG RADIOLOGY GET LISTS",
                "VEJDWPB ORQOR LIST",
                "VEJDWPB ORQQAL DETAIL",
                "VEJDWPB ORWCS REPORT TEXT",
                "VEJDWPB ORWPT PTINQ");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "VEJDWPB USER/PAID DATA" -> paidData(rpc, req, store);
            case "VEJD DDR GETS ENTRY DATA" -> ddrGet(rpc, req, store);
            case "VEJD DDR LISTER" -> ddrList(rpc, req, store);
            case "VEJD DDVG LIST FILE" -> ddvgList(rpc, req, store);
            case "VEJD ORWCV VST" -> orwcvVst(rpc, req, store);
            case "VEJD SR 130 LOOKUP" -> srLookup(rpc, req, store);
            case "VEJD TPA SENSITIVE PAT TEXT" -> tpaText(rpc, req);
            case "VEJDG TIU DOCUMENTS BY CONTEXT" -> tiuContext(rpc, req, store);
            case "VEJDWPB ORQQVI VITALS" -> vitals(rpc, req, store);
            case "VEJDWPB ORWCS LST CONSULT RPTS" -> consultList(rpc, req, store);
            case "VEJDWPB ORWMC PATIENT PROCED" -> patientProc(rpc, req, store);
            case "VEJDWPB ORWRA REPORT TEXT" -> imagingRpt(rpc, req, store);
            case "VEJD DDVG LIST FILE 1" -> ddvgList1(rpc, req, store);
            case "VEJD HL7 EXPAND" -> hl7Expand(rpc, req, store);
            case "VEJD HL7 EXPAND 773" -> hl7Expand773(rpc, req, store);
            case "VEJD HL7 EXPAND ONE" -> hl7ExpandOne(rpc, req, store);
            case "VEJD HL7 SIZE" -> hl7Size(rpc, req, store);
            case "VEJD XUTIL GET WORD" -> getWord(rpc, req, store);
            case "VEJDVG MED ORDER ENTRY" -> medOrderEntry(rpc, req, store);
            case "VEJDVG RADIOLOGY GET LISTS" -> radLists(rpc, req, store);
            case "VEJDWPB ORQOR LIST" -> orqorList(rpc, req, store);
            case "VEJDWPB ORQQAL DETAIL" -> allergyDetail(rpc, req, store);
            case "VEJDWPB ORWCS REPORT TEXT" -> consultRpt(rpc, req, store);
            case "VEJDWPB ORWPT PTINQ" -> ptInq(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown RPC");
        };
    }

    private VistaRpc.RpcResponse paidData(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        String name = store.get("VA200", duz, "0");
        out.add(VistaGlobalStore.pieceOf(name, "^", 1) + "^" + duz);
        String paid = store.get("VA200", duz, "450");
        String paidIen = VistaGlobalStore.pieceOf(paid, "^", 1);
        if (paidIen.isEmpty() || "0".equals(paidIen)) {
            String ssn = VistaGlobalStore.pieceOf(store.get("VA200", duz, "1"), "^", 9);
            if (!ssn.isEmpty()) {
                List<String> hits = store.searchByNamePrefix("VA200", ssn, 1);
                if (!hits.isEmpty()) {
                    paidIen = hits.get(0);
                }
            }
        }
        if (!paidIen.isEmpty() && !"0".equals(paidIen)) {
            String[] flds = {"2", "6", "8", "9", "15.5", "16", "17", "42", "49", "95", "458", "590"};
            for (String f : flds) {
                out.add(store.get("VA200", paidIen, f));
            }
        }
        while (out.size() < 13) {
            out.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ddrGet(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        if (field.contains("**")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Getting submultiples not supported."));
        }
        String norm = field.replace("^", ";");
        List<String> out = new ArrayList<>();
        String[] parts = norm.split(";");
        for (String f : parts) {
            if (f.isEmpty()) {
                continue;
            }
            String val = store.get("DIC" + file, iens, f);
            out.add(file + "^" + iens + "^" + f + "^" + val);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ddrList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC" + file);
        for (String ien : iens) {
            String val = store.get("DIC" + file, ien, field);
            out.add(file + "^" + field + "^" + ien + "^" + val);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ddvgList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String fields = req.arg(4);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC" + file);
        for (String ien : iens) {
            String val = store.get("DIC" + file, ien, fields);
            out.add(ien + "^" + fields + "^" + val);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse orwcvVst(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No Patient Specified"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            String node = store.get("SD40961", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pat.equals(dfn)) {
                continue;
            }
            String dtm = VistaGlobalStore.pieceOf(node, "^", 2);
            String loc = VistaGlobalStore.pieceOf(node, "^", 3);
            String sts = VistaGlobalStore.pieceOf(node, "^", 4);
            out.add("A;" + dtm + ";" + ien + "^" + dtm + "^" + loc + "^" + sts);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse srLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String stdt = req.arg(1);
        String endt = req.arg(2);
        if (dfn.isEmpty() || stdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^INVALID INPUT!"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SRF");
        for (String ien : iens) {
            String node = store.get("SRF", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pat.equals(dfn)) {
                continue;
            }
            String doo = VistaGlobalStore.pieceOf(node, "^", 9);
            String vst = VistaGlobalStore.pieceOf(node, "^", 15);
            if (doo.compareTo(stdt) >= 0 && (endt.isEmpty() || doo.compareTo(endt) <= 0)) {
                out.add(ien + "^" + vst + "^" + doo);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse tpaText(String rpc, VistaRpc.RpcRequest req) {
        int sen = parseIntSafe(req.arg(0));
        String[] lines = {
                "                           *** WARNING ***",
                "                      *** RESTRICTED RECORD ***",
                "This record is protected by the Privacy Act of 1974. If you elect",
                "to proceed, you will be required to prove you have a need to know.",
                "Accessing this patient is tracked, and your station Security Officer",
                "will contact you for your justification.",
                "  Do you want to continue processing this patient record?",
                "",
                "Your NEW PERSON file record does not have your SSN.  Contact your",
                "ADP Coordinator.  Access to the PATIENT file is not allowed.",
                "",
                "Security regulations prhibit computer access to your own medical record."
        };
        int a;
        int b;
        switch (sen) {
            case 1 -> { a = 1; b = 2; }
            case 2 -> { a = 1; b = 7; }
            case 3 -> { a = 9; b = 10; }
            case 4 -> { a = 12; b = 12; }
            default -> { a = 0; b = 0; }
        }
        List<String> out = new ArrayList<>();
        for (int i = a; i <= b && i > 0 && i <= lines.length; i++) {
            String x = lines[i - 1];
            if (i == 3 || i == 4 || i == 5 || i == 6) {
                x = "* " + x;
            }
            out.add(x);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse tiuContext(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String context = req.arg(1);
        String dfn = req.arg(2);
        if (context.isEmpty() || "0".equals(context)) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("TIU8925");
        for (String ien : iens) {
            String node = store.get("TIU8925", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!dfn.isEmpty() && !pat.equals(dfn)) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node, "^", 5);
            String dt = VistaGlobalStore.pieceOf(node, "^", 7);
            out.add(ien + "^" + dt + "^" + status);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse vitals(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No Patient Specified"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMR1208");
        for (String ien : iens) {
            String node = store.get("GMR1208", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pat.equals(dfn)) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(node, "^", 2);
            String rate = VistaGlobalStore.pieceOf(node, "^", 3);
            String dt = VistaGlobalStore.pieceOf(node, "^", 4);
            out.add(ien + "^" + type + "^" + rate + "^" + dt);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse consultList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("GMR1205");
        for (String ien : iens) {
            String node = store.get("GMR1205", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.isEmpty() && !pat.equals(dfn)) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(node, "^", 2);
            String stat = VistaGlobalStore.pieceOf(node, "^", 3);
            String proc = VistaGlobalStore.pieceOf(node, "^", 5);
            out.add(ien + "^" + date + "^" + proc + "^" + stat);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse patientProc(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("OR100");
        for (String ien : iens) {
            String node = store.get("OR100", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!dfn.isEmpty() && !pat.equals(dfn)) {
                continue;
            }
            out.add(ien + "^" + node);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse imagingRpt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String examId = req.arg(1);
        if (dfn.isEmpty() || examId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid Input"));
        }
        // RPT^VEJDWPCP: build ^TMP("ORXPND",$J) report text from imaging exam.
        // If no report text exists for the exam, MUMPS returns nothing (null).
        String node = store.get("MAG2005", examId, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String reportText = store.get("MAG2005", examId, "1");
        if (reportText == null || reportText.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        out.add(reportText);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ddvgList1(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String fields = req.arg(4);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC" + file);
        for (String ien : iens) {
            String val = store.get("DIC" + file, ien, fields);
            out.add(ien + "^" + fields + "^" + val);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hl7Expand(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String meth = req.arg(1);
        String quant = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("HL7 GLOBAL NODES FOUND... " + type);
        int limit = parseIntSafe(quant);
        if (limit <= 0) {
            limit = 100;
        }
        List<String> iens = store.orderIens("HL772");
        int ct = 0;
        for (String ien : iens) {
            if (ct >= limit) {
                break;
            }
            String node = store.get("HL772", ien, "0");
            String cls = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!type.isEmpty() && !cls.equals(type)) {
                continue;
            }
            ct++;
            out.add(ien + " | " + node);
        }
        out.add("~");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hl7Expand773(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String en = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("NO RECORD FOUND");
        if (en.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String rec = store.get("HLMA", en, "0");
        if (rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.set(0, "Record #: " + en);
        out.add("ZERO NODE: " + rec);
        out.add("MSH 0: " + store.get("HLMA", en, "MSH0"));
        out.add("MSH 1: " + store.get("HLMA", en, "MSH1"));
        out.add("~");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hl7ExpandOne(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String en = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("NOTHING FOUND");
        out.add("~");
        if (en.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.set(0, "RECORD " + en);
        out.add("ZERO: " + store.get("HL772", en, "0"));
        out.add("IN 0: " + store.get("HL772", en, "IN0"));
        String pnode = store.get("HL772", en, "P");
        if (!pnode.isEmpty()) {
            out.add("P NODE:  " + pnode);
        }
        String snode = store.get("HL772", en, "S");
        if (!snode.isEmpty()) {
            out.add("S NODE:  " + snode);
        }
        out.add("~");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse hl7Size(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String zero = store.get("HL772", "0", "0");
        String ct = VistaGlobalStore.pieceOf(zero, "^", 4);
        out.add(ct.isEmpty() ? "0" : ct);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getWord(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String field = req.arg(2);
        if (file.isEmpty() || ien.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid Input!"));
        }
        List<String> out = new ArrayList<>();
        List<String> subs = store.orderIens("DIC" + file + "_" + ien + "_" + field);
        if (subs.isEmpty()) {
            out.add("0^No Text Found!");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        for (String sub : subs) {
            out.add(store.get("DIC" + file + "_" + ien + "_" + field, sub, "0"));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse medOrderEntry(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orvp = req.arg(0);
        String ornp = req.arg(1);
        String udiv = req.arg(3);
        if (orvp.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No Patient Specified"));
        }
        if (!store.exists("DPT", orvp)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Patient does not exist"));
        }
        if (ornp.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No Provider Specified"));
        }
        if (!store.exists("VA200", ornp)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Provider does not exist"));
        }
        String dlg = switch (udiv) {
            case "UD" -> "PSJ OR PAT OE";
            case "IV" -> "PSJI OR PAT FLUID OE";
            case "RAD" -> "RA OERR EXAM";
            case "OPM" -> "PSO OERR";
            case "WP" -> "OR GXTEXT WORD PROCESSING ORDER";
            case "LAB" -> "LR OTHER LAB TESTS";
            case "CON" -> "GMRCOR CONSULT";
            case "PROC" -> "GMRCOR REQUEST";
            case "DIET" -> "FHW1";
            default -> "";
        };
        if (dlg.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NOT DEFINED CORRECTLY"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Order dialog " + dlg + " accepted");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse radLists(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imgtyp = req.arg(1);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            String node = store.get("ORD10143", ien, "0");
            String name = VistaGlobalStore.pieceOf(node, "^", 2);
            out.add(ien + "^" + name + "^" + imgtyp);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse orqorList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No orders found."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10098");
        for (String ien : iens) {
            String node = store.get("ORD10098", ien, "0");
            String pat = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pat.equals(patient)) {
                continue;
            }
            String text = VistaGlobalStore.pieceOf(node, "^", 2);
            String stat = VistaGlobalStore.pieceOf(node, "^", 4);
            String dt = VistaGlobalStore.pieceOf(node, "^", 6);
            out.add(ien + "^" + text + "^" + stat + "^" + dt);
        }
        if (out.isEmpty()) {
            out.add("^No orders found.");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse allergyDetail(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String allr = req.arg(0);
        if (allr.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid Allergy ID"));
        }
        String node = store.get("GMR1208", allr, "0");
        List<String> out = new ArrayList<>();
        out.add("    Causative agent: " + VistaGlobalStore.pieceOf(node, "^", 1));
        out.add(" ");
        out.add("         Originated: " + VistaGlobalStore.pieceOf(node, "^", 2) + "  " + VistaGlobalStore.pieceOf(node, "^", 3));
        String verified = VistaGlobalStore.pieceOf(node, "^", 4);
        out.add("           Verified: " + ("VERIFIED".equals(verified) ? "Yes" : "No"));
        String obs = VistaGlobalStore.pieceOf(node, "^", 5);
        String obsText = "OBSERVED".equals(obs) ? "Observed" : ("HISTORICAL".equals(obs) ? "Historical" : "");
        out.add("Observed/Historical: " + obsText);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse consultRpt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(1);
        if (orid.isEmpty() || "0".equals(orid)) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        List<String> out = new ArrayList<>();
        String node = store.get("GMR1205", orid, "0");
        out.add(node);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ptInq(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No Patient Specified"));
        }
        List<String> out = new ArrayList<>();
        String node = store.get("DPT", dfn, "0");
        out.add(VistaGlobalStore.pieceOf(node, "^", 1));
        out.add(VistaGlobalStore.pieceOf(node, "^", 9));
        return VistaRpc.RpcResponse.array(rpc, out);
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