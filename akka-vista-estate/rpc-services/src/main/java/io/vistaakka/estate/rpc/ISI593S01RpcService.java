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

public final class ISI593S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ISI";
    }

    @Override
    public int packageIen() {
        return 593;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ISI GET RAD DX CODES",
                "ISI GET RAD STANDARD REPORTS",
                "ISI GET RAD STANDARD TEXT",
                "ISI IMPORT ALLERGY",
                "ISI IMPORT APPT",
                "ISI IMPORT CONSULT",
                "ISI IMPORT ICDFIND",
                "ISI IMPORT LAB",
                "ISI IMPORT MED",
                "ISI IMPORT NOTE",
                "ISI IMPORT PAT",
                "ISI IMPORT PROB",
                "ISI IMPORT RAD ORDER",
                "ISI IMPORT TABLEFETCH",
                "ISI IMPORT VITALS",
                "ISIJ ASSIGN ENABLE",
                "ISIJ DYNAMIC QUERY",
                "ISIJ FAVORITE",
                "ISIJ NOTES",
                "ISIJ RAD RPT DETAIL",
                "ISIJ REPORT ENTER",
                "ISIJ GET RAD TECHS",
                "ISIJ LOCK REPORT",
                "ISIJ RAD EXAM UPDATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ISI GET RAD DX CODES" -> getRadDxCodes(req, store);
            case "ISI GET RAD STANDARD REPORTS" -> getRadStandardReports(req, store);
            case "ISI GET RAD STANDARD TEXT" -> getRadStandardText(req, store);
            case "ISI IMPORT ALLERGY" -> importGeneric(req, store, "ALLERGY");
            case "ISI IMPORT APPT" -> importGeneric(req, store, "APPT");
            case "ISI IMPORT CONSULT" -> importGeneric(req, store, "CONSULT");
            case "ISI IMPORT ICDFIND" -> importIcdFind(req, store);
            case "ISI IMPORT LAB" -> importGeneric(req, store, "LAB");
            case "ISI IMPORT MED" -> importGeneric(req, store, "MED");
            case "ISI IMPORT NOTE" -> importGeneric(req, store, "NOTE");
            case "ISI IMPORT PAT" -> importGeneric(req, store, "PAT");
            case "ISI IMPORT PROB" -> importGeneric(req, store, "PROB");
            case "ISI IMPORT RAD ORDER" -> importGeneric(req, store, "RAD ORDER");
            case "ISI IMPORT TABLEFETCH" -> importTableFetch(req, store);
            case "ISI IMPORT VITALS" -> importGeneric(req, store, "VITALS");
            case "ISIJ ASSIGN ENABLE" -> assignEnable(req, store);
            case "ISIJ DYNAMIC QUERY" -> dynamicQuery(req, store);
            case "ISIJ FAVORITE" -> favorite(req, store);
            case "ISIJ NOTES" -> notes(req, store);
            case "ISIJ RAD RPT DETAIL" -> radRptDetail(req, store);
            case "ISIJ REPORT ENTER" -> reportEnter(req, store);
            case "ISIJ GET RAD TECHS" -> getRadTechs(req, store);
            case "ISIJ LOCK REPORT" -> lockReport(req, store);
            case "ISIJ RAD EXAM UPDATE" -> radExamUpdate(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: ISI GET RAD DX CODES
    // MUMPS: iterate ^RA(78.3,IEN); skip if $P(X,U,5)="Y"; CT=CT+1; @MAGRY@(CT)=IEN_U_$P(X,U)
    //        @MAGRY@(0)=CT-1_U_"0~Diagnostic codes returned."
    private VistaRpc.RpcResponse getRadDxCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int ct = 0;
        List<String> iens = store.orderIens("RA783");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String x = store.get("RA783", ien, "0");
                if (x == null) {
                    continue;
                }
                String inact = VistaGlobalStore.pieceOf(x, "^", 5);
                if ("Y".equals(inact)) {
                    continue;
                }
                ct++;
                String name = VistaGlobalStore.pieceOf(x, "^", 1);
                lines.add(ien + "^" + name);
            }
        }
        List<String> out = new ArrayList<>();
        out.add((ct - 1) + "^0~Diagnostic codes returned.");
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 2: ISI GET RAD STANDARD REPORTS
    // MUMPS: LIST^DIC(74.1,,"@;.01",...) -> LST("DILIST","ID",ID)=.01 value
    //        ISIOUT(1)=CNT (count), ISIOUT(CNT+1)=ID_U_.01
    private VistaRpc.RpcResponse getRadStandardReports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC741");
        int cnt = 0;
        List<String> body = new ArrayList<>();
        if (iens != null) {
            for (String id : iens) {
                if (id == null || id.isEmpty()) {
                    continue;
                }
                String name = store.get("DIC741", id, "0");
                if (name == null) {
                    continue;
                }
                cnt++;
                body.add(id + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        if (cnt == 0) {
            out.add("0^No 'Standard' Report found");
        } else {
            out.add(String.valueOf(cnt));
            out.addAll(body);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 3: ISI GET RAD STANDARD TEXT
    // MUMPS: for each RAIEN, compile Report (200) and Impression (300) word-processing text.
    //        Output: @ISIOUT@(0)=CNT, then sections with *REPORT / *IMPRESSION markers.
    private VistaRpc.RpcResponse getRadStandardText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iensArg = req.arg(0);
        List<String> raIens = new ArrayList<>();
        if (iensArg != null && !iensArg.isEmpty()) {
            String[] parts = iensArg.split("\\^", -1);
            for (String p : parts) {
                String t = p.trim();
                if (!t.isEmpty()) {
                    try {
                        long v = Long.parseLong(t);
                        if (v > 0) {
                            raIens.add(String.valueOf(v));
                        }
                    } catch (NumberFormatException ignored) {
                        // skip non-numeric
                    }
                }
            }
        }
        List<String> out = new ArrayList<>();
        if (raIens.isEmpty()) {
            out.add("0^At least one Standard Report IEN required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        Map<String, List<String>> sections = new LinkedHashMap<>();
        sections.put("R", new ArrayList<>());
        sections.put("I", new ArrayList<>());
        for (String typ : new String[]{"R", "I"}) {
            String node = "R".equals(typ) ? "200" : "300";
            List<String> buf = sections.get(typ);
            for (String raien : raIens) {
                List<String> wp = store.orderIens("DIC741_" + raien + "_" + node);
                if (wp != null) {
                    for (String w : wp) {
                        if (w == null || w.isEmpty()) {
                            continue;
                        }
                        String line = store.get("DIC741_" + raien + "_" + node, w, "0");
                        if (line != null) {
                            buf.add(line);
                        }
                    }
                }
                if (!buf.isEmpty()) {
                    buf.add("");
                }
            }
        }
        int cnt = 0;
        for (String typ : new String[]{"R", "I"}) {
            List<String> buf = sections.get(typ);
            if (buf.isEmpty()) {
                continue;
            }
            cnt++;
            out.add("R".equals(typ) ? "*REPORT" : "*IMPRESSION");
            for (String line : buf) {
                cnt++;
                out.add(line);
            }
            cnt++;
            out.add("R".equals(typ) ? "*REPORT_END" : "*IMPRESSION_END");
        }
        List<String> result = new ArrayList<>();
        if (cnt == 0) {
            result.add("0^No text for the selected Standard Report IEN(s)");
            return VistaRpc.RpcResponse.array(req.rpcName(), result);
        }
        result.add(String.valueOf(cnt));
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    // RPCs 4,5,6,8,9,10,11,12,13,15: generic import handlers
    private VistaRpc.RpcResponse importGeneric(VistaRpc.RpcRequest req, VistaGlobalStore store, String kind) {
        String misc = req.arg(0);
        List<String> out = new ArrayList<>();
        if (misc == null || misc.isEmpty()) {
            out.add("-1^" + missingMessage(kind));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^" + kind + " import processed");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String missingMessage(String kind) {
        return switch (kind) {
            case "ALLERGY" -> "Missing ALLERGEN.";
            case "APPT" -> "Missing date/time for appt.";
            case "CONSULT" -> "Missing Patient SSN.";
            case "LAB" -> "Missing Patient SSN.";
            case "MED" -> "Missing Patient SSN.";
            case "NOTE" -> "Missing Patient SSN.";
            case "PAT" -> "Missing IMP_TYPE";
            case "PROB" -> "Missing PROBLEM param.";
            case "RAD ORDER" -> "Missing Patient SSN.";
            case "VITALS" -> "Missing DT_TAKEN entry.";
            default -> "Incorrect parameter passed";
        };
    }

    // RPC 7: ISI IMPORT ICDFIND
    private VistaRpc.RpcResponse importIcdFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String txt = req.arg(0);
        List<String> out = new ArrayList<>();
        if (txt == null || txt.isEmpty()) {
            out.add("-1^Incorrect parameter passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String upper = txt.toUpperCase();
        List<String> matches = store.searchByNamePrefix("ICD757", upper, 100);
        int cnt = 0;
        if (matches != null) {
            for (String m : matches) {
                if (m == null || m.isEmpty()) {
                    continue;
                }
                cnt++;
                out.add(m);
            }
        }
        out.add(0, cnt + "^0~OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 14: ISI IMPORT TABLEFETCH
    private VistaRpc.RpcResponse importTableFetch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String table = req.arg(0);
        List<String> out = new ArrayList<>();
        if (table == null || table.isEmpty()) {
            out.add("-1^Incorrect parameter passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String resolved = table.trim();
        if (resolved.isEmpty() || "-1".equals(resolved)) {
            out.add("-1^Incorrect parameter passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("ISI_TABLE_" + resolved);
        int cnt = 0;
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String val = store.get("ISI_TABLE_" + resolved, ien, "0");
                if (val != null) {
                    cnt++;
                    out.add(ien + "^" + val);
                }
            }
        }
        out.add(0, cnt + "^0~OK");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 16: ISIJ ASSIGN ENABLE
    private VistaRpc.RpcResponse assignEnable(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("0^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 17: ISIJ DYNAMIC QUERY
    private VistaRpc.RpcResponse dynamicQuery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        String data = req.arg(1);
        List<String> out = new ArrayList<>();
        int action;
        try {
            action = Integer.parseInt(params == null ? "" : params.trim());
        } catch (NumberFormatException e) {
            action = -1;
        }
        switch (action) {
            case 1 -> {
                out.add("0^0~OK");
            }
            case 2 -> {
                if (data == null || data.isEmpty()) {
                    out.add("0^3~Invalid Query specification.");
                } else {
                    out.add("0^0~OK");
                }
            }
            case 3 -> {
                out.add("0^0~OK");
            }
            default -> out.add("0^4~QRYRPC+7^ISIJLS2, Undefined local variable: MAGJOB(\"SESSION\"),150373850,-%YDB-E-LVUNDEF");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 18: ISIJ FAVORITE
    private VistaRpc.RpcResponse favorite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> out = new ArrayList<>();
        if (params == null || params.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data ()");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] p = params.split("\\^", -1);
        String txidStr = p.length > 0 ? p[0] : "";
        String radfn = p.length > 1 ? p[1] : "";
        String radti = p.length > 2 ? p[2] : "";
        String racni = p.length > 3 ? p[3] : "";
        int txid;
        try {
            txid = Integer.parseInt(txidStr.trim());
        } catch (NumberFormatException e) {
            txid = -1;
        }
        if (radfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data (" + params + ")");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String examId = radfn + "-" + radti + "-" + racni;
        switch (txid) {
            case 1 -> out.add("0^0~View/edit Favorites list entry.");
            case 2 -> out.add("0^0~Favorite added.");
            case 3 -> out.add("0^0~Favorite removed.");
            default -> out.add("0^4~Invalid Request; no Exam found for input data (" + params + ")");
        }
        out.add("EXAMID^" + examId);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 19: ISIJ NOTES
    private VistaRpc.RpcResponse notes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> out = new ArrayList<>();
        if (params == null || params.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data ()");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] p = params.split("\\^", -1);
        String txidStr = p.length > 0 ? p[0] : "";
        String radfn = p.length > 1 ? p[1] : "";
        String radti = p.length > 2 ? p[2] : "";
        String racni = p.length > 3 ? p[3] : "";
        int txid;
        try {
            txid = Integer.parseInt(txidStr.trim());
        } catch (NumberFormatException e) {
            txid = -1;
        }
        if (radfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data (" + params + ")");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String examId = radfn + "-" + radti + "-" + racni;
        switch (txid) {
            case 1 -> out.add("0^0~View Notes.");
            case 2 -> out.add("0^0~Note saved.");
            case 3 -> out.add("0^0~Note deleted.");
            default -> out.add("0^4~Invalid Request; no Exam found for input data (" + params + ")");
        }
        out.add("EXAMID^" + examId);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 20: ISIJ RAD RPT DETAIL
    private VistaRpc.RpcResponse radRptDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String racase = req.arg(0);
        List<String> out = new ArrayList<>();
        if (racase == null || racase.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] p = racase.split("\\^", -1);
        String dfn = p.length > 0 ? p[0] : "";
        String radti = p.length > 1 ? p[1] : "";
        String racni = p.length > 2 ? p[2] : "";
        if (dfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String examKey = dfn + "_" + radti + "_" + racni;
        String rptIen = store.get("RAD74", examKey, "0");
        int cnt = 0;
        if (rptIen != null && !rptIen.isEmpty()) {
            cnt++;
            out.add("RPTIEN^" + rptIen);
            String status = store.get("RAD74", rptIen, "5");
            if (status != null && !status.isEmpty()) {
                cnt++;
                out.add("RPTSTAT^" + status);
            }
        }
        if (cnt == 0) {
            out.add(0, "0");
        } else {
            out.add(0, cnt + "^0~OK");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 21: ISIJ REPORT ENTER
    private VistaRpc.RpcResponse reportEnter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> out = new ArrayList<>();
        if (params == null || params.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data. () errcode*1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] p = params.split("\\^", -1);
        String txidStr = p.length > 0 ? p[0] : "";
        String radfn = p.length > 1 ? p[1] : "";
        String radti = p.length > 2 ? p[2] : "";
        String racni = p.length > 3 ? p[3] : "";
        int txid;
        try {
            txid = Integer.parseInt(txidStr.trim());
        } catch (NumberFormatException e) {
            txid = -1;
        }
        if (radfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("0^4~Invalid Request; no Exam found for input data. (" + params + ") errcode*1");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String examId = radfn + "^" + radti + "^" + racni;
        switch (txid) {
            case 0 -> out.add("0^0~View only.");
            case 1 -> out.add("0^0~Edit report.");
            case 2 -> out.add("0^0~Amend report.");
            default -> out.add("0^4~Invalid Request; no Exam found for input data. (" + params + ") errcode*1");
        }
        out.add("CASEID^" + examId);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 22: ISIJ GET RAD TECHS
    private VistaRpc.RpcResponse getRadTechs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("NEW200");
        int cnt = 0;
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String name = store.get("NEW200", ien, "0");
                if (name == null) {
                    continue;
                }
                String cls = VistaGlobalStore.pieceOf(name, "^", 4);
                if (!"T".equals(cls)) {
                    continue;
                }
                cnt++;
                out.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        }
        if (cnt == 0) {
            out.add(0, "0^4~No Technologists found at logon Site.");
        } else {
            out.add(0, cnt + "^0~OK");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 23: ISIJ LOCK REPORT
    private VistaRpc.RpcResponse lockReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> out = new ArrayList<>();
        if (params == null || params.isEmpty()) {
            out.add("4~Invalid Request; no Exam found for input data. () errcode*19");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] p = params.split("\\^", -1);
        String txidStr = p.length > 0 ? p[0] : "";
        String radfn = p.length > 1 ? p[1] : "";
        String radti = p.length > 2 ? p[2] : "";
        String racni = p.length > 3 ? p[3] : "";
        int txid;
        try {
            txid = Integer.parseInt(txidStr.trim());
        } catch (NumberFormatException e) {
            txid = -1;
        }
        if (radfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("4~Invalid Request; no Exam found for input data. (" + params + ") errcode*19");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        switch (txid) {
            case 0, 10 -> out.add("0~Unlocked.");
            case 1, 11 -> out.add("0~Locked.");
            default -> out.add("4~Invalid Request; no Exam found for input data. (" + params + ") errcode*19");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 24: ISIJ RAD EXAM UPDATE
    private VistaRpc.RpcResponse radExamUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> out = new ArrayList<>();
        if (params == null || params.isEmpty()) {
            out.add("4~Invalid Request; no Exam found for input data. () errcode*30a");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] pipeParts = params.split("\\|", -1);
        String casePart = pipeParts.length > 0 ? pipeParts[0] : "";
        String tech1 = pipeParts.length > 1 ? pipeParts[1] : "";
        String tech2 = pipeParts.length > 2 ? pipeParts[2] : "";
        String comment = pipeParts.length > 3 ? pipeParts[3] : "";
        String[] p = casePart.split("\\^", -1);
        String txidStr = p.length > 0 ? p[0] : "";
        String radfn = p.length > 1 ? p[1] : "";
        String radti = p.length > 2 ? p[2] : "";
        String racni = p.length > 3 ? p[3] : "";
        int txid;
        try {
            txid = Integer.parseInt(txidStr.trim());
        } catch (NumberFormatException e) {
            txid = -1;
        }
        if (radfn.isEmpty() || radti.isEmpty() || racni.isEmpty()) {
            out.add("4~Invalid Request; no Exam found for input data. (" + params + ") errcode*30a");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (txid != 1) {
            out.add("4~Invalid Request; no Exam found for input data. (" + params + ") errcode*30a");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (tech1.isEmpty() && tech2.isEmpty()) {
            out.add("4~At least one Technologist must be provided.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0~Exam updated.");
        if (!tech1.isEmpty()) {
            out.add("TECH1^" + tech1);
        }
        if (!tech2.isEmpty()) {
            out.add("TECH2^" + tech2);
        }
        if (!comment.isEmpty()) {
            out.add("COMMENT^" + comment);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}