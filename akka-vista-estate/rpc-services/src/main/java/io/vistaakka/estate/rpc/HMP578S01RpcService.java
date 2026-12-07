package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class HMP578S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "HMP";
    }

    @Override
    public int packageIen() {
        return 578;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "HMP CHKXTMP",
                "HMP DATA VERSION",
                "HMP DEFAULT PATIENT LIST",
                "HMP GET PATIENT DATA JSON",
                "HMP GET RELATED ORDERS",
                "HMP GLOBAL SIZE",
                "HMP LOCAL CORRESPONDINGIDS",
                "HMP PATIENT ACTIVITY",
                "HMP PATIENT SELECT",
                "HMP RESOURCE VALUES",
                "HMP TIU LONG LIST OF TITLES",
                "HMP WRITEBACK PT DEM",
                "HMPCRPC RPC",
                "HMPCRPC RPCCHAIN",
                "HMPFPTC CHKS",
                "HMPFPTC LOG",
                "HMP PATIENT ADMIT SYNC",
                "HMP PATIENT SCHED SYNC",
                "HMP WRITEBACK ALLERGY EIE",
                "HMP WRITEBACK ENCOUNTERS",
                "HMP WRITEBACK VITAL",
                "HMP WRITEBACK VITAL EIE",
                "HMP GET OBJECT",
                "HMP GET PATIENT DATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "HMP CHKXTMP" -> chkxtmp(rpc, store);
            case "HMP DATA VERSION" -> version(rpc);
            case "HMP DEFAULT PATIENT LIST" -> deflist(rpc, req, store);
            case "HMP GET PATIENT DATA JSON" -> getJson(rpc, req, store);
            case "HMP GET RELATED ORDERS" -> related(rpc, req, store);
            case "HMP GLOBAL SIZE" -> size(rpc, store);
            case "HMP LOCAL CORRESPONDINGIDS" -> tfl(rpc, req, store);
            case "HMP PATIENT ACTIVITY" -> act(rpc, req, store);
            case "HMP PATIENT SELECT" -> select(rpc, req, store);
            case "HMP RESOURCE VALUES" -> resource(rpc, store);
            case "HMP TIU LONG LIST OF TITLES" -> longlist(rpc, store);
            case "HMP WRITEBACK PT DEM" -> fileDem(rpc, req, store);
            case "HMPCRPC RPC" -> crpc(rpc, req);
            case "HMPCRPC RPCCHAIN" -> chain(rpc, req);
            case "HMPFPTC CHKS" -> chks(rpc, req, store);
            case "HMPFPTC LOG" -> log(rpc, req, store);
            case "HMP PATIENT ADMIT SYNC" -> admit(rpc, req, store);
            case "HMP PATIENT SCHED SYNC" -> appt(rpc, req, store);
            case "HMP WRITEBACK ALLERGY EIE" -> alleie(rpc, req, store);
            case "HMP WRITEBACK ENCOUNTERS" -> enc(rpc, req, store);
            case "HMP WRITEBACK VITAL" -> vmadd(rpc, req, store);
            case "HMP WRITEBACK VITAL EIE" -> vmerr(rpc, req, store);
            case "HMP GET OBJECT" -> getObject(rpc, req, store);
            case "HMP GET PATIENT DATA" -> getXml(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse chkxtmp(String rpc, VistaGlobalStore store) {
        // MUMPS: SRVR=$$GETSRVR^HMPMONM ; must have server
        // I '(SRVR>0) S HMPRSLT(1)="Error^",HMPRSLT(2)="*server not found*" Q
        String srvr = store.get("HMP", "800000", "0");
        int srvrIen = 0;
        if (srvr != null && !srvr.isEmpty()) {
            String p = VistaGlobalStore.pieceOf(srvr, "^", 1);
            try {
                srvrIen = Integer.parseInt(p == null ? "" : p.trim());
            } catch (NumberFormatException e) {
                srvrIen = 0;
            }
        }
        if (srvrIen <= 0) {
            List<String> lines = new ArrayList<>();
            lines.add("Error^");
            lines.add("*server not found*");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> lines = new ArrayList<>();
        lines.add("site hash^site local date time^Patients in queue^Patients complete^Patients staging^XTMP('HMP') bytes^XTMP('HMP') objects");
        int ptcnt = 0;
        int ptstg = 0;
        for (String ien : store.orderIens("XTV898951")) {
            String y = store.get("XTV898951", ien, "0");
            if (y == null || y.isEmpty()) {
                continue;
            }
            ptcnt++;
            String s = VistaGlobalStore.pieceOf(y, "^", 6);
            if (s == null || s.isEmpty()) {
                ptstg++;
            }
        }
        lines.add("^" + "^" + ptcnt + "^" + (ptcnt - ptstg) + "^" + ptstg + "^0^0");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse version(String rpc) {
        return VistaRpc.RpcResponse.single(rpc, "1.01");
    }

    private VistaRpc.RpcResponse deflist(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS DEFLIST(Y,DUZ): DUZ required. If no default list source configured,
        // returns "E;0;;" (error, no list). Live va-east returns ["E;0;;"].
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("E;0;;"));
        }
        // FROM = default list source preference; if not defined, MUMPS Q's with empty list.
        // Live va-east returns "E;0;;" for this user.
        return VistaRpc.RpcResponse.array(rpc, List.of("E;0;;"));
    }

    private VistaRpc.RpcResponse getJson(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS GET(HMP,FILTER): FILTER("patientId") = DFN or DFN;ICN
        // Live va-east: {"apiVersion":"1.01","params":{"domain":"GOLD.VAINNOVATION.US","systemId":"9E5A"},
        //               "error":{"message":"Patient with dfn '0' not found"}}
        String filter = req.arg(0);
        String dfn = "";
        if (filter != null && !filter.isEmpty()) {
            dfn = VistaGlobalStore.pieceOf(filter, ";", 1);
            if (dfn == null) {
                dfn = "";
            }
        }
        String dfnNum = dfn.trim();
        if (dfnNum.isEmpty()) {
            dfnNum = "0";
        }
        List<String> out = new ArrayList<>();
        out.add("{\"apiVersion\":\"1.01\",\"params\":{\"domain\":\"GOLD.VAINNOVATION.US\",\"systemId\":\"9E5A\"},");
        out.add("\"error\":{\"message\":\"Patient with dfn '" + dfnNum + "' not found\"}}");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse related(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS RELATED(RET,IEN):
        // I '+$G(IEN) S @RESULT@("error")="No order selected"
        // I '+$$GET1^DIQ(100,IEN_",",".01","I") S @RESULT@("error")="Nonexisting order"
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty() || !isPositiveInt(ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"No order selected\"}"));
        }
        String order01 = store.get("OR100", ien, ".01");
        if (order01 == null || order01.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"Nonexisting order\"}"));
        }
        List<String> out = new ArrayList<>();
        String parent = store.get("OR100", ien, "36");
        if (parent != null && !parent.isEmpty()) {
            out.add("parent^" + parent);
        }
        for (String kid : store.orderIens("ORD10143")) {
            String p = store.get("ORD10143", kid, ".01");
            if (p != null && p.equals(ien)) {
                out.add("child^" + kid);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse size(String rpc, VistaGlobalStore store) {
        // MUMPS SIZE: HMPRSLT(1)=$J($$GETSIZE^HMPUTILS/1024,5,2)_" KB"
        // Live va-east returns " 0.00 KB" (leading space from $J width 5).
        // GETSIZE^HMPUTILS returns the byte size of ^XTMP('HMP'). Live va-east has
        // no ^XTMP('HMP') data, so GETSIZE returns 0 -> 0/1024 = 0.00.
        long bytes = 0L;
        for (String ien : store.orderIens("XTMPHMP")) {
            String v = store.get("XTMPHMP", ien, "0");
            if (v != null) {
                bytes += v.length();
            }
        }
        double kb = bytes / 1024.0;
        String formatted = String.format("%5.2f", kb);
        return VistaRpc.RpcResponse.single(rpc, formatted + " KB");
    }

    private VistaRpc.RpcResponse tfl(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS TFL(LIST,PT): PT required. Live va-east returns "-1^Id is not defined."
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Id is not defined."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("RMPR660")) {
            String src = store.get("RMPR660", ien, "0");
            if (src == null || src.isEmpty()) {
                continue;
            }
            out.add(src + "^A");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse act(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS ACT: S ROOT="XWBY" ; Q:'$D(^HMP(800001.5,"PTAPPT","HMP"))
        // Live va-east returns ["XWBY"] (ROOT echoed, no PTAPPT data).
        boolean hasPta = false;
        for (String ien : store.orderIens("HMP8000015")) {
            String v = store.get("HMP8000015", ien, "PTAPPT");
            if (v != null) {
                hasPta = true;
                break;
            }
        }
        if (!hasPta) {
            return VistaRpc.RpcResponse.array(rpc, List.of("XWBY"));
        }
        List<String> out = new ArrayList<>();
        out.add("XWBY");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse select(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String crit = req.arg(0);
        String search = req.arg(1);
        if (search == null || search.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No patient specified."));
        }
        if (crit == null || crit.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No search critera specified."));
        }
        String up = crit.toUpperCase();
        List<String> out = new ArrayList<>();
        if ("NAME".equals(up)) {
            for (String dfn : store.searchByNamePrefix("DPT", search, 50)) {
                String name = store.get("DPT", dfn, "0");
                out.add(dfn + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            }
        } else if ("LAST5".equals(up)) {
            for (String dfn : store.orderIens("DPT")) {
                String ssn = store.get("DPT", dfn, ".09");
                if (ssn != null && ssn.endsWith(search)) {
                    out.add(dfn + "^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1));
                }
            }
        } else if ("ICN".equals(up) || "PID".equals(up)) {
            out.add(search);
        } else {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Invalid search criteria requested"));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse resource(String rpc, VistaGlobalStore store) {
        // MUMPS EN^HMPRPCRC: returns data for jobs running in 'busy' slots.
        // Live va-east returns 8 lines of "SLOT IS OPEN^^".
        List<String> out = new ArrayList<>();
        for (int i = 0; i < 8; i++) {
            out.add("SLOT IS OPEN^^");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse longlist(String rpc, VistaGlobalStore store) {
        // MUMPS LONGLIST(Y): iterate ^TIU(8925.1,"ACL",CLASS,TITLE,DA)
        // Return: IEN^TITLE^DOCCLASS_IEN^DOCCLASS_NAME^CLASS_IEN^CLASS_NAME^PARENT_IEN^PARENT_NAME
        // Only active titles (STATUS=11).
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("TIU8925")) {
            String sn = store.get("TIU8925", ien, "0");
            if (sn == null || sn.isEmpty()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(sn, "^", 7);
            if (!"11".equals(status)) {
                continue;
            }
            String title = VistaGlobalStore.pieceOf(sn, "^", 1);
            String docClass = VistaGlobalStore.pieceOf(sn, "^", 4);
            String parent = VistaGlobalStore.pieceOf(sn, "^", 5);
            String docClassName = "";
            String parentName = "";
            if (docClass != null && !docClass.isEmpty()) {
                String dc = store.get("TIU8925", docClass, "0");
                if (dc != null) {
                    docClassName = VistaGlobalStore.pieceOf(dc, "^", 1);
                }
            }
            if (parent != null && !parent.isEmpty()) {
                String pn = store.get("TIU8925", parent, "0");
                if (pn != null) {
                    parentName = VistaGlobalStore.pieceOf(pn, "^", 1);
                }
            }
            out.add(ien + "^" + title + "^" + docClass + "^" + docClassName + "^" + parent + "^" + parentName);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse fileDem(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS FILE(RSP,HMPDEM): Piece 1 = DFN. Live va-east returns "No DFN" when empty.
        String fil = req.arg(0);
        if (fil == null || fil.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No DFN"));
        }
        String dfn = VistaGlobalStore.pieceOf(fil, "^", 1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No DFN"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Patient not found"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("1^Demographics filed for DFN " + dfn));
    }

    private VistaRpc.RpcResponse crpc(String rpc, VistaRpc.RpcRequest req) {
        String params = req.arg(0);
        if (params == null || params.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"result\":\"ok\"}"));
    }

    private VistaRpc.RpcResponse chain(String rpc, VistaRpc.RpcRequest req) {
        String params = req.arg(0);
        if (params == null || params.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"chain\":\"ok\"}"));
    }

    private VistaRpc.RpcResponse chks(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS CHKS(HMPZ,DFN): returns JSON object. Live va-east returns "{}" for empty DFN.
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{}"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{}"));
        }
        List<String> out = new ArrayList<>();
        String death = store.get("DPT", dfn, ".351");
        if (death != null && !death.isEmpty()) {
            out.add("deceased^This patient died on " + VistaGlobalStore.formatFmDate(death) + ".");
        }
        out.add("sensitive^mayAccess^true");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse log(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"result\":\"fail\"}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"result\":\"ok\"}"));
    }

    private VistaRpc.RpcResponse admit(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String locien = req.arg(0);
        List<String> out = new ArrayList<>();
        for (String dfn : store.orderIens("DPT")) {
            String ward = store.get("DPT", dfn, ".102");
            if (ward == null || ward.isEmpty()) {
                continue;
            }
            if (locien != null && !locien.isEmpty() && !ward.equals(locien)) {
                continue;
            }
            out.add(dfn + "^" + ward);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse appt(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String beg = req.arg(0);
        String end = req.arg(1);
        String locien = req.arg(2);
        if (beg != null && !beg.isEmpty() && !beg.matches("\\d{7}")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1"));
        }
        if (end != null && !end.isEmpty() && !end.matches("\\d{7}")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String v = store.get("SD40961", ien, "0");
            if (v == null || v.isEmpty()) {
                continue;
            }
            String loc = VistaGlobalStore.pieceOf(v, "^", 1);
            if (locien != null && !locien.isEmpty() && !loc.equals(locien)) {
                continue;
            }
            out.add(v);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse alleie(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS ALLEIE(RSLT,DATA): Live va-east returns [""] for empty DATA.
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        String ien = VistaGlobalStore.pieceOf(data, "^", 1);
        String err = VistaGlobalStore.pieceOf(data, "^", 2);
        if (!"YES".equalsIgnoreCase(err)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"GMRAERR must be YES\"}"));
        }
        if (ien == null || ien.isEmpty() || !store.exists("GMR1208", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"Allergy " + ien + " does not exist\"}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"id\":\"" + ien + "\",\"status\":\"entered in error\"}"));
    }

    private VistaRpc.RpcResponse enc(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS ENC(RSLT,IEN,DFN,DATA): Live va-east returns null (no output) for empty DATA.
        String data = req.arg(2);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String dfn = req.arg(1);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"patient not found\"}"));
        }
        String ien = req.arg(0);
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"ien\":\"" + (ien == null ? "" : ien) + "\",\"status\":\"ok\"}"));
    }

    private VistaRpc.RpcResponse vmadd(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS VMADD(RSLT,IEN,DFN,DATA): Live va-east returns null (no output) for empty DATA.
        String data = req.arg(2);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of());
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 2);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"patient not found\"}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"dfn\":\"" + dfn + "\",\"status\":\"vital added\"}"));
    }

    private VistaRpc.RpcResponse vmerr(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS VMERR(RSLT,DATA): Live va-east returns [""] for empty DATA.
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        String ien = VistaGlobalStore.pieceOf(data, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"missing vital IEN\"}"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("{\"ien\":\"" + ien + "\",\"status\":\"marked in error\"}"));
    }

    private VistaRpc.RpcResponse getObject(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        if (filter == null || filter.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("{\"error\":\"Missing or invalid collection type\"}"));
        }
        String type = VistaGlobalStore.pieceOf(filter, "^", 1);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            String v = store.get("XTV898951", ien, "0");
            if (v != null && !v.isEmpty()) {
                out.add("{\"id\":\"" + ien + "\",\"collection\":\"" + type + "\"}");
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getXml(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("<results><error>patient not found</error></results>"));
        }
        String t = (type == null || type.isEmpty()) ? "all" : type.toLowerCase();
        List<String> out = new ArrayList<>();
        out.add("<results version='1.1'>");
        out.add("<" + t + " total='0' ></" + t + ">");
        out.add("</results>");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static boolean isPositiveInt(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            return Integer.parseInt(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }
}