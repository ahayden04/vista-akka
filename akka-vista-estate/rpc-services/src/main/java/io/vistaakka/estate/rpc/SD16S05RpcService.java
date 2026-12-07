package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDEC GET PATIENT CONSULT JSON",
                "SDEC GET PATIENT CONSULTS",
                "SDEC GET PATIENT CONSULTS JSON",
                "SDEC GET PATIENT DEMOG",
                "SDEC GET PATIENT RECALL BY IEN",
                "SDEC GET PATIENT RECALLS",
                "SDEC GET PATIENT RECALLS JSON",
                "SDEC GET RECALL BY IEN JSON",
                "SDEC GET RECALLRMV BY DFN JSON",
                "SDEC GET REQ BY TYPE VET JSON",
                "SDEC GET STATION ID JSON",
                "SDEC GETVVSMAKEINFO",
                "SDEC GETVVSMAKEINFO JSON",
                "SDEC NOAVAIL",
                "SDEC RECAPGET",
                "SDEC RECDSET",
                "SDEC RECGET",
                "SDEC RECPRGET",
                "SDEC RECSET",
                "SDEC REGEVENT",
                "SDEC REP1GET",
                "SDEC REQGET",
                "SDEC RESCE",
                "SDEC RESGPUSR");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDEC GET PATIENT CONSULT JSON" -> consultJson(req, store);
            case "SDEC GET PATIENT CONSULTS" -> consults(req, store);
            case "SDEC GET PATIENT CONSULTS JSON" -> consultsJson(req, store);
            case "SDEC GET PATIENT DEMOG" -> patientDemog(req, store);
            case "SDEC GET PATIENT RECALL BY IEN" -> recallByIen(req, store);
            case "SDEC GET PATIENT RECALLS" -> recalls(req, store);
            case "SDEC GET PATIENT RECALLS JSON" -> recallsJson(req, store);
            case "SDEC GET RECALL BY IEN JSON" -> recallByIenJson(req, store);
            case "SDEC GET RECALLRMV BY DFN JSON" -> recallRmvJson(req, store);
            case "SDEC GET REQ BY TYPE VET JSON" -> reqByTypeVetJson(req, store);
            case "SDEC GET STATION ID JSON" -> stationIdJson(req, store);
            case "SDEC GETVVSMAKEINFO" -> vvsMakeInfo(req, store);
            case "SDEC GETVVSMAKEINFO JSON" -> vvsMakeInfoJson(req, store);
            case "SDEC NOAVAIL" -> noAvail(req, store);
            case "SDEC RECAPGET" -> recApGet(req, store);
            case "SDEC RECDSET" -> recDset(req, store);
            case "SDEC RECGET" -> recGet(req, store);
            case "SDEC RECPRGET" -> recPrGet(req, store);
            case "SDEC RECSET" -> recSet(req, store);
            case "SDEC REGEVENT" -> regEvent(req, store);
            case "SDEC REP1GET" -> rep1Get(req, store);
            case "SDEC REQGET" -> reqGet(req, store);
            case "SDEC RESCE" -> resCe(req, store);
            case "SDEC RESGPUSR" -> resGpUsr(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // Consult helpers
    // ------------------------------------------------------------------

    private static final String CONSULT_HEADER =
            "T00020CONSULTIEN^T00020REQTYPE^T00020ORIGDT^T00030TO_SERVICE^T00010CLINIEN^T00030CLINNAME"
                    + "^T00030DATE_OF_REQUEST^T00030PRIO^T00030PROVIEN^T00030PROVNAME^T00030SERVICE_RENDERED_AS"
                    + "^T00100STOP^T00030PRHBLOC^T00030EARLIEST^T00030CPHONE^T00030CLET^T00030COVID_PRIORITY";

    private static final String RECALL_HEADER =
            "T00030IEN^T00030ACCESION^T00030COMM^T00030FASTING^T00030RRAPPTYP^T00030RRPROVIEN^T00030PROVNAME"
                    + "^T00030CLINIEN^T00030CLINNAME^T00030APPTLEN^T00030DATE^T00030DATE1^T00030DAPTDT^T00030DATE2"
                    + "^T00030DATE3^T00030GAF^T00030SENSITIVE^T00030SIMILAR^T00030CPHONE^T00030CLET";

    private static final String DEMOG_HEADER =
            "T00030NAME^T00030SSN^D00030DOB^T00030GENDER^T00030TYPENAME^T00030LASTSUB^T00030IEN^T00030SENSITIVE";

    private static final String CONSULT_FILE = "ORD123";
    private static final String RECALL_FILE = "SD4035";
    private static final String RECALL_RMV_FILE = "SD40356";
    private static final String REQ_FILE = "SDEC40985";

    private static String consultStatus(VistaGlobalStore store, String ien) {
        // CPRS status field .02 in REQUEST/CONSULTATION (#123)
        String st = store.piece(CONSULT_FILE, ien, "0", 2);
        if (st.isEmpty()) {
            st = store.piece(CONSULT_FILE, ien, "0", 1);
        }
        return st;
    }

    private static boolean isOpenConsult(String status) {
        if (status == null) {
            return false;
        }
        String u = status.toUpperCase();
        return u.contains("ACTIVE") || u.contains("PENDING");
    }

    private static String consultDfn(VistaGlobalStore store, String ien) {
        String dfn = store.piece(CONSULT_FILE, ien, "0", 3);
        if (dfn.isEmpty()) {
            dfn = store.piece(CONSULT_FILE, ien, "0", 2);
        }
        return dfn;
    }

    private static String consultToService(VistaGlobalStore store, String ien) {
        String svc = store.piece(CONSULT_FILE, ien, "0", 4);
        if (svc.isEmpty()) {
            svc = store.piece(CONSULT_FILE, ien, "0", 5);
        }
        return svc;
    }

    private static String consultClinicIen(VistaGlobalStore store, String ien) {
        String c = store.piece(CONSULT_FILE, ien, "0", 6);
        if (c.isEmpty()) {
            c = store.piece(CONSULT_FILE, ien, "0", 5);
        }
        return c;
    }

    private static String consultClinicName(VistaGlobalStore store, String ien) {
        String cien = consultClinicIen(store, ien);
        if (cien.isEmpty()) {
            return "";
        }
        String nm = store.get("SC", cien, "0");
        if (nm == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(nm, "^", 1);
    }

    private static String consultDateOfRequest(VistaGlobalStore store, String ien) {
        String d = store.piece(CONSULT_FILE, ien, "0", 7);
        if (d.isEmpty()) {
            d = store.piece(CONSULT_FILE, ien, "0", 3);
        }
        return d;
    }

    private static String consultUrgency(VistaGlobalStore store, String ien) {
        String u = store.piece(CONSULT_FILE, ien, "0", 8);
        if (u.isEmpty()) {
            u = store.piece(CONSULT_FILE, ien, "0", 9);
        }
        return u;
    }

    private static String consultProviderIen(VistaGlobalStore store, String ien) {
        String p = store.piece(CONSULT_FILE, ien, "0", 9);
        if (p.isEmpty()) {
            p = store.piece(CONSULT_FILE, ien, "0", 10);
        }
        return p;
    }

    private static String consultProviderName(VistaGlobalStore store, String ien) {
        String p = consultProviderIen(store, ien);
        if (p.isEmpty()) {
            return "";
        }
        String nm = store.get("VA200", p, "0");
        if (nm == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(nm, "^", 1);
    }

    private static String consultServiceRenderedAs(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 11);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 12);
        }
        return s;
    }

    private static String consultStopCode(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 12);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 13);
        }
        return s;
    }

    private static String consultProhibited(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 13);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 14);
        }
        return s;
    }

    private static String consultClinicIndicatedDate(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 14);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 15);
        }
        return s;
    }

    private static String consultPhoneContacts(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 15);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 16);
        }
        return s;
    }

    private static String consultLastLetter(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 16);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 17);
        }
        return s;
    }

    private static String consultCovidPriority(VistaGlobalStore store, String ien) {
        String s = store.piece(CONSULT_FILE, ien, "0", 17);
        if (s.isEmpty()) {
            s = store.piece(CONSULT_FILE, ien, "0", 18);
        }
        return s;
    }

    private static String consultRequestType(VistaGlobalStore store, String ien) {
        String t = store.piece(CONSULT_FILE, ien, "0", 2);
        if (t.isEmpty() || t.toUpperCase().contains("ACTIVE") || t.toUpperCase().contains("PENDING")) {
            // fall back to a request-type field
            String rt = store.piece(CONSULT_FILE, ien, "0", 4);
            if (!rt.isEmpty() && !rt.toUpperCase().contains("ACTIVE") && !rt.toUpperCase().contains("PENDING")) {
                return rt;
            }
            return "Consult";
        }
        return t;
    }

    private static String consultFileEntryDate(VistaGlobalStore store, String ien) {
        String d = store.piece(CONSULT_FILE, ien, "0", 3);
        if (d.isEmpty()) {
            d = store.piece(CONSULT_FILE, ien, "0", 7);
        }
        return d;
    }

    private static String jsonEsc(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }

    private static String jsonNumOrStr(String s) {
        if (s == null || s.isEmpty()) {
            return "\"\"";
        }
        boolean numeric = true;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!(Character.isDigit(c) || c == '.' || c == '-')) {
                numeric = false;
                break;
            }
        }
        if (numeric) {
            return s;
        }
        return "\"" + jsonEsc(s) + "\"";
    }

    private VistaRpc.RpcResponse consultJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists(CONSULT_FILE, ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Consult\":\"\"}");
        }
        String status = consultStatus(store, ien);
        if (!isOpenConsult(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Consult\":\"\"}");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"Consult\":[{");
        sb.append("\"AssociateStopCode\":\"").append(jsonEsc(consultStopCode(store, ien))).append("\",");
        sb.append("\"CanEditPid\":0,");
        sb.append("\"ClinicIEN\":").append(jsonNumOrStr(consultClinicIen(store, ien))).append(',');
        sb.append("\"ClinicIndicatedDate\":\"").append(jsonEsc(consultClinicIndicatedDate(store, ien))).append("\",");
        sb.append("\"ClinicName\":\"").append(jsonEsc(consultClinicName(store, ien))).append("\",");
        sb.append("\"ConsultIEN\":").append(jsonNumOrStr(ien)).append(',');
        sb.append("\"CovidPriority\":\"").append(jsonEsc(consultCovidPriority(store, ien))).append("\",");
        sb.append("\"DateOfLastLetter\":\"").append(jsonEsc(consultLastLetter(store, ien))).append("\",");
        sb.append("\"DateOfRequest\":").append(jsonNumOrStr(consultDateOfRequest(store, ien))).append(',');
        sb.append("\"FileEntryDate\":").append(jsonNumOrStr(consultFileEntryDate(store, ien))).append(',');
        sb.append("\"NumberOfEmailContact\":\"\",");
        sb.append("\"NumberOfPhoneContact\":\"").append(jsonEsc(consultPhoneContacts(store, ien))).append("\",");
        sb.append("\"NumberOfSecureMessage\":\"\",");
        sb.append("\"NumberOfTextContact\":\"\",");
        sb.append("\"ProhibitedClinicFlag\":").append(jsonNumOrStr(consultProhibited(store, ien))).append(',');
        sb.append("\"ProviderIEN\":\"").append(jsonEsc(consultProviderIen(store, ien))).append("\",");
        sb.append("\"ProviderName\":\"").append(jsonEsc(consultProviderName(store, ien))).append("\",");
        sb.append("\"RequestType\":\"").append(jsonEsc(consultRequestType(store, ien))).append("\",");
        sb.append("\"ServiceRenderedAs\":\"").append(jsonEsc(consultServiceRenderedAs(store, ien))).append("\",");
        sb.append("\"ToService\":\"").append(jsonEsc(consultToService(store, ien))).append("\",");
        sb.append("\"UrgencyOrEarliestDate\":\"").append(jsonEsc(consultUrgency(store, ien))).append("\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse consults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add(CONSULT_HEADER + "\u001e");
        if (dfn.isEmpty()) {
            lines.add("-1^Invalid patient DFN\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        boolean any = false;
        for (String ien : store.orderIens(CONSULT_FILE)) {
            String pat = consultDfn(store, ien);
            if (!dfn.equals(pat)) {
                continue;
            }
            String status = consultStatus(store, ien);
            if (!isOpenConsult(status)) {
                continue;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^');
            sb.append(consultRequestType(store, ien)).append('^');
            sb.append(consultFileEntryDate(store, ien)).append('^');
            sb.append(consultToService(store, ien)).append('^');
            sb.append(consultClinicIen(store, ien)).append('^');
            sb.append(consultClinicName(store, ien)).append('^');
            sb.append(consultDateOfRequest(store, ien)).append('^');
            sb.append(consultUrgency(store, ien)).append('^');
            sb.append(consultProviderIen(store, ien)).append('^');
            sb.append(consultProviderName(store, ien)).append('^');
            sb.append(consultServiceRenderedAs(store, ien)).append('^');
            sb.append(consultStopCode(store, ien)).append('^');
            sb.append(consultProhibited(store, ien)).append('^');
            sb.append(consultClinicIndicatedDate(store, ien)).append('^');
            sb.append(consultPhoneContacts(store, ien)).append('^');
            sb.append(consultLastLetter(store, ien)).append('^');
            sb.append(consultCovidPriority(store, ien));
            sb.append('\u001e');
            lines.add(sb.toString());
            any = true;
        }
        if (!any) {
            lines.add("0\u001e\u001f");
        } else {
            lines.add("\u001f");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse consultsJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Consult\":\"\"}");
        }
        StringBuilder sb = new StringBuilder();
        boolean any = false;
        StringBuilder items = new StringBuilder();
        for (String ien : store.orderIens(CONSULT_FILE)) {
            String pat = consultDfn(store, ien);
            if (!dfn.equals(pat)) {
                continue;
            }
            String status = consultStatus(store, ien);
            if (!isOpenConsult(status)) {
                continue;
            }
            if (any) {
                items.append(',');
            }
            items.append('{');
            items.append("\"ConsultIEN\":").append(jsonNumOrStr(ien)).append(',');
            items.append("\"RequestType\":\"").append(jsonEsc(consultRequestType(store, ien))).append("\",");
            items.append("\"FileEntryDate\":").append(jsonNumOrStr(consultFileEntryDate(store, ien))).append(',');
            items.append("\"ToService\":\"").append(jsonEsc(consultToService(store, ien))).append("\",");
            items.append("\"ClinicIEN\":").append(jsonNumOrStr(consultClinicIen(store, ien))).append(',');
            items.append("\"ClinicName\":\"").append(jsonEsc(consultClinicName(store, ien))).append("\",");
            items.append("\"DateOfRequest\":").append(jsonNumOrStr(consultDateOfRequest(store, ien))).append(',');
            items.append("\"UrgencyOrEarliestDate\":\"").append(jsonEsc(consultUrgency(store, ien))).append("\",");
            items.append("\"ProviderIEN\":\"").append(jsonEsc(consultProviderIen(store, ien))).append("\",");
            items.append("\"ProviderName\":\"").append(jsonEsc(consultProviderName(store, ien))).append("\",");
            items.append("\"ServiceRenderedAs\":\"").append(jsonEsc(consultServiceRenderedAs(store, ien))).append("\",");
            items.append("\"AssociateStopCode\":\"").append(jsonEsc(consultStopCode(store, ien))).append("\",");
            items.append("\"ProhibitedClinicFlag\":").append(jsonNumOrStr(consultProhibited(store, ien))).append(',');
            items.append("\"ClinicIndicatedDate\":\"").append(jsonEsc(consultClinicIndicatedDate(store, ien))).append("\",");
            items.append("\"NumberOfPhoneContact\":\"").append(jsonEsc(consultPhoneContacts(store, ien))).append("\",");
            items.append("\"DateOfLastLetter\":\"").append(jsonEsc(consultLastLetter(store, ien))).append("\",");
            items.append("\"CovidPriority\":\"").append(jsonEsc(consultCovidPriority(store, ien))).append("\"");
            items.append('}');
            any = true;
        }
        if (!any) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Consult\":\"\"}");
        }
        sb.append("{\"Consult\":[").append(items).append("]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // ------------------------------------------------------------------
    // Patient demographics
    // ------------------------------------------------------------------

    private VistaRpc.RpcResponse patientDemog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prefix = req.arg(0);
        String countStr = req.arg(1);
        String lastSub = req.arg(2);
        prefix = prefix.replace("\r", "").replace("\n", "").replace("\t", "");
        int limit = 10;
        try {
            if (!countStr.isEmpty()) {
                limit = Integer.parseInt(countStr.trim());
            }
        } catch (NumberFormatException e) {
            limit = 10;
        }
        List<String> lines = new ArrayList<>();
        lines.add(DEMOG_HEADER + "\u001e");
        if (prefix.isEmpty()) {
            lines.add("\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> matches = store.searchByNamePrefix("DPT", prefix, limit);
        int count = 0;
        for (String ien : matches) {
            if (count >= limit) {
                break;
            }
            String node0 = store.get("DPT", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
            String dob = VistaGlobalStore.pieceOf(node0, "^", 3);
            String sex = VistaGlobalStore.pieceOf(node0, "^", 2);
            String typeName = "";
            String sens = "";
            StringBuilder sb = new StringBuilder();
            sb.append(name).append('^');
            sb.append(ssn).append('^');
            sb.append(dob).append('^');
            sb.append(sex).append('^');
            sb.append(typeName).append('^');
            sb.append(lastSub).append('^');
            sb.append(ien).append('^');
            sb.append(sens);
            sb.append('\u001e');
            lines.add(sb.toString());
            count++;
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ------------------------------------------------------------------
    // Recall helpers
    // ------------------------------------------------------------------

    private static String recallField(VistaGlobalStore store, String ien, int p) {
        return store.piece(RECALL_FILE, ien, "0", p);
    }

    private static String recallProviderName(VistaGlobalStore store, String ien) {
        String p = recallField(store, ien, 6);
        if (p.isEmpty()) {
            return "";
        }
        String nm = store.get("VA200", p, "0");
        if (nm == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(nm, "^", 1);
    }

    private static String recallClinicName(VistaGlobalStore store, String ien) {
        String c = recallField(store, ien, 8);
        if (c.isEmpty()) {
            return "";
        }
        String nm = store.get("SC", c, "0");
        if (nm == null) {
            return "";
        }
        return VistaGlobalStore.pieceOf(nm, "^", 1);
    }

    private static String buildRecallLine(VistaGlobalStore store, String ien) {
        StringBuilder sb = new StringBuilder();
        sb.append(ien).append('^');
        sb.append(recallField(store, ien, 2)).append('^');
        sb.append(recallField(store, ien, 3)).append('^');
        sb.append(recallField(store, ien, 4)).append('^');
        sb.append(recallField(store, ien, 5)).append('^');
        sb.append(recallField(store, ien, 6)).append('^');
        sb.append(recallProviderName(store, ien)).append('^');
        sb.append(recallField(store, ien, 8)).append('^');
        sb.append(recallClinicName(store, ien)).append('^');
        sb.append(recallField(store, ien, 10)).append('^');
        sb.append(recallField(store, ien, 11)).append('^');
        sb.append(recallField(store, ien, 12)).append('^');
        sb.append(recallField(store, ien, 13)).append('^');
        sb.append(recallField(store, ien, 14)).append('^');
        sb.append(recallField(store, ien, 15)).append('^');
        sb.append(recallField(store, ien, 16)).append('^');
        sb.append(recallField(store, ien, 17)).append('^');
        sb.append(recallField(store, ien, 18)).append('^');
        sb.append(recallField(store, ien, 19)).append('^');
        sb.append(recallField(store, ien, 20));
        return sb.toString();
    }

    private VistaRpc.RpcResponse recallByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add(RECALL_HEADER + "\u001e");
        if (ien.isEmpty() || !store.exists(RECALL_FILE, ien)) {
            lines.add("-1^No recall associated with the IEN.\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add(buildRecallLine(store, ien) + "\u001e");
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recalls(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add(RECALL_HEADER + "\u001e");
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            lines.add("-1^No recall associated with this patient.\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        boolean any = false;
        for (String ien : store.orderIens(RECALL_FILE)) {
            String pat = recallField(store, ien, 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            lines.add(buildRecallLine(store, ien) + "\u001e");
            any = true;
        }
        if (!any) {
            lines.add("-1^No recall associated with this patient.\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse recallsJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Recall\":\"\"}");
        }
        StringBuilder items = new StringBuilder();
        boolean any = false;
        for (String ien : store.orderIens(RECALL_FILE)) {
            String pat = recallField(store, ien, 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            if (any) {
                items.append(',');
            }
            items.append('{');
            items.append("\"RecallIEN\":").append(jsonNumOrStr(ien)).append(',');
            items.append("\"Accession\":\"").append(jsonEsc(recallField(store, ien, 2))).append("\",");
            items.append("\"Comment\":\"").append(jsonEsc(recallField(store, ien, 3))).append("\",");
            items.append("\"Fasting\":\"").append(jsonEsc(recallField(store, ien, 4))).append("\",");
            items.append("\"ApptType\":\"").append(jsonEsc(recallField(store, ien, 5))).append("\",");
            items.append("\"ProviderIEN\":\"").append(jsonEsc(recallField(store, ien, 6))).append("\",");
            items.append("\"ProviderName\":\"").append(jsonEsc(recallProviderName(store, ien))).append("\",");
            items.append("\"ClinicIEN\":\"").append(jsonEsc(recallField(store, ien, 8))).append("\",");
            items.append("\"ClinicName\":\"").append(jsonEsc(recallClinicName(store, ien))).append("\",");
            items.append("\"ApptLen\":\"").append(jsonEsc(recallField(store, ien, 10))).append("\",");
            items.append("\"RecallDate\":\"").append(jsonEsc(recallField(store, ien, 11))).append("\",");
            items.append("\"RecallDatePerPatient\":\"").append(jsonEsc(recallField(store, ien, 12))).append("\",");
            items.append("\"DateReminderSent\":\"").append(jsonEsc(recallField(store, ien, 13))).append("\",");
            items.append("\"SecondPrint\":\"").append(jsonEsc(recallField(store, ien, 14))).append("\",");
            items.append("\"DateTimeAdded\":\"").append(jsonEsc(recallField(store, ien, 15))).append("\",");
            items.append("\"GAF\":\"").append(jsonEsc(recallField(store, ien, 16))).append("\",");
            items.append("\"Sensitive\":\"").append(jsonEsc(recallField(store, ien, 17))).append("\",");
            items.append("\"Similar\":\"").append(jsonEsc(recallField(store, ien, 18))).append("\",");
            items.append("\"CallAttempts\":\"").append(jsonEsc(recallField(store, ien, 19))).append("\",");
            items.append("\"LetterDate\":\"").append(jsonEsc(recallField(store, ien, 20))).append("\"");
            items.append('}');
            any = true;
        }
        if (!any) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Recall\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Recall\":[" + items + "]}");
    }

    private VistaRpc.RpcResponse recallByIenJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Invalid Recall ID.\"]}");
        }
        if (!store.exists(RECALL_FILE, ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Invalid Recall ID.\"]}");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"Recall\":[{");
        sb.append("\"RecallIEN\":").append(jsonNumOrStr(ien)).append(',');
        sb.append("\"Accession\":\"").append(jsonEsc(recallField(store, ien, 2))).append("\",");
        sb.append("\"Comment\":\"").append(jsonEsc(recallField(store, ien, 3))).append("\",");
        sb.append("\"Fasting\":\"").append(jsonEsc(recallField(store, ien, 4))).append("\",");
        sb.append("\"ApptType\":\"").append(jsonEsc(recallField(store, ien, 5))).append("\",");
        sb.append("\"ProviderIEN\":\"").append(jsonEsc(recallField(store, ien, 6))).append("\",");
        sb.append("\"ProviderName\":\"").append(jsonEsc(recallProviderName(store, ien))).append("\",");
        sb.append("\"ClinicIEN\":\"").append(jsonEsc(recallField(store, ien, 8))).append("\",");
        sb.append("\"ClinicName\":\"").append(jsonEsc(recallClinicName(store, ien))).append("\",");
        sb.append("\"ApptLen\":\"").append(jsonEsc(recallField(store, ien, 10))).append("\",");
        sb.append("\"RecallDate\":\"").append(jsonEsc(recallField(store, ien, 11))).append("\",");
        sb.append("\"RecallDatePerPatient\":\"").append(jsonEsc(recallField(store, ien, 12))).append("\",");
        sb.append("\"DateReminderSent\":\"").append(jsonEsc(recallField(store, ien, 13))).append("\",");
        sb.append("\"SecondPrint\":\"").append(jsonEsc(recallField(store, ien, 14))).append("\",");
        sb.append("\"DateTimeAdded\":\"").append(jsonEsc(recallField(store, ien, 15))).append("\",");
        sb.append("\"GAF\":\"").append(jsonEsc(recallField(store, ien, 16))).append("\",");
        sb.append("\"Sensitive\":\"").append(jsonEsc(recallField(store, ien, 17))).append("\",");
        sb.append("\"Similar\":\"").append(jsonEsc(recallField(store, ien, 18))).append("\",");
        sb.append("\"CallAttempts\":\"").append(jsonEsc(recallField(store, ien, 19))).append("\",");
        sb.append("\"LetterDate\":\"").append(jsonEsc(recallField(store, ien, 20))).append("\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse recallRmvJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Missing Recall ID.\"]}");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Missing Recall ID.\"]}");
        }
        String latest = "";
        for (String ien : store.orderIens(RECALL_RMV_FILE)) {
            String pat = store.piece(RECALL_RMV_FILE, ien, "0", 1);
            if (dfn.equals(pat)) {
                latest = ien;
            }
        }
        if (latest.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Missing Recall ID.\"]}");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"Recall\":[{");
        sb.append("\"RecallIEN\":").append(jsonNumOrStr(latest)).append(',');
        sb.append("\"Accession\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 2))).append("\",");
        sb.append("\"Comment\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 3))).append("\",");
        sb.append("\"Fasting\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 4))).append("\",");
        sb.append("\"ApptType\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 5))).append("\",");
        sb.append("\"ProviderIEN\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 6))).append("\",");
        sb.append("\"ClinicIEN\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 8))).append("\",");
        sb.append("\"RecallDate\":\"").append(jsonEsc(store.piece(RECALL_RMV_FILE, latest, "0", 11))).append("\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // ------------------------------------------------------------------
    // Appointment requests by type
    // ------------------------------------------------------------------

    private VistaRpc.RpcResponse reqByTypeVetJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        StringBuilder items = new StringBuilder();
        boolean any = false;
        int count = 0;
        for (String ien : store.orderIens(REQ_FILE)) {
            if (count >= 200) {
                break;
            }
            String type = store.piece(REQ_FILE, ien, "0", 4);
            if (!"VETERAN".equalsIgnoreCase(type)) {
                continue;
            }
            String status = store.piece(REQ_FILE, ien, "0", 23);
            if ("C".equalsIgnoreCase(status)) {
                continue;
            }
            if (any) {
                items.append(',');
            }
            items.append('{');
            items.append("\"IEN\":").append(jsonNumOrStr(ien)).append(',');
            items.append("\"Type\":\"").append(jsonEsc(type)).append("\",");
            items.append("\"Status\":\"").append(jsonEsc(status)).append("\"");
            items.append('}');
            any = true;
            count++;
        }
        if (!any) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appt\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Appt\":[" + items + "]}");
    }

    // ------------------------------------------------------------------
    // Station ID
    // ------------------------------------------------------------------

    private VistaRpc.RpcResponse stationIdJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String station = "";
        // DEFAULTSTATION: default institution station number from ^DIC(4,DUZ(2),...
        String inst = store.get("XTV89895", "1", "0");
        if (inst != null && !inst.isEmpty()) {
            String instIen = VistaGlobalStore.pieceOf(inst, "^", 1);
            if (!instIen.isEmpty()) {
                String stn = store.piece("DIC4", instIen, "0", 2);
                if (!stn.isEmpty()) {
                    station = stn;
                }
            }
        }
        if (station.isEmpty()) {
            // fall back to first institution with a station number
            for (String ien : store.orderIens("DIC4")) {
                String stn = store.piece("DIC4", ien, "0", 2);
                if (!stn.isEmpty()) {
                    station = stn;
                    break;
                }
            }
        }
        if (station.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Default Institution not defined\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Station_ID\":" + jsonNumOrStr(station) + "}");
    }

    // ------------------------------------------------------------------
    // VVS make info
    // ------------------------------------------------------------------

    private VistaRpc.RpcResponse vvsMakeInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patientIen = req.arg(0);
        String clinicIen = req.arg(1);
        if (patientIen.isEmpty() || clinicIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node0 = store.get("DPT", patientIen, "0");
        if (node0 == null) {
            node0 = "";
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        String dob = VistaGlobalStore.pieceOf(node0, "^", 3);
        String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
        String sex = VistaGlobalStore.pieceOf(node0, "^", 2);
        String first = name;
        String last = "";
        int comma = name.indexOf(',');
        if (comma >= 0) {
            last = name.substring(0, comma).trim();
            first = name.substring(comma + 1).trim();
        }
        String clinicNode = store.get("SC", clinicIen, "0");
        String clinicName = clinicNode == null ? "" : VistaGlobalStore.pieceOf(clinicNode, "^", 1);
        String station = "";
        for (String ien : store.orderIens("DIC4")) {
            String stn = store.piece("DIC4", ien, "0", 2);
            if (!stn.isEmpty()) {
                station = stn;
                break;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(patientIen).append('^');
        sb.append(dob).append('^');
        sb.append(first).append('^');
        sb.append("VETERAN").append('^');
        sb.append(ssn).append('^');
        sb.append("^^^");
        sb.append(patientIen).append('^');
        sb.append(station).append("||").append(station).append('^');
        sb.append(clinicName).append('^');
        sb.append("^0^^");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse vvsMakeInfoJson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patientIen = req.arg(0);
        String clinicIen = req.arg(1);
        String apptDttm = req.arg(2);
        if (patientIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Missing Patient ID.\"]}");
        }
        String node0 = store.get("DPT", patientIen, "0");
        if (node0 == null) {
            node0 = "";
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        String clinicNode = clinicIen.isEmpty() ? "" : store.get("SC", clinicIen, "0");
        String clinicName = clinicNode == null ? "" : VistaGlobalStore.pieceOf(clinicNode, "^", 1);
        StringBuilder sb = new StringBuilder();
        sb.append("{\"PatientIEN\":\"").append(jsonEsc(patientIen)).append("\",");
        sb.append("\"PatientName\":\"").append(jsonEsc(name)).append("\",");
        sb.append("\"ClinicIEN\":\"").append(jsonEsc(clinicIen)).append("\",");
        sb.append("\"ClinicName\":\"").append(jsonEsc(clinicName)).append("\",");
        sb.append("\"ApptDTTM\":\"").append(jsonEsc(apptDttm)).append("\"}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // ------------------------------------------------------------------
    // Remaining RPCs
    // ------------------------------------------------------------------

    // CANDIDATE 2: SDEC NOAVAIL (NOAVAIL^SDEC04)
    private VistaRpc.RpcResponse noAvail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("T00030AVAILABILITY\u001e");
        if (clinic.isEmpty() || !store.exists("SC", clinic)) {
            lines.add("-1^Invalid clinic id.\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // $O(^SC(SDCL,"T",0)) - any availability defined for this clinic
        String first = store.treeOrder("SC", 1, clinic, "T", "");
        String avail = (first != null && !first.isEmpty()) ? "YES" : "NO";
        lines.add(avail + "\u001e\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CANDIDATE 4: SDEC RECAPGET (RECAPGET^SDEC52B)
    private VistaRpc.RpcResponse recApGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("T00030RRAPPTYP^T00030RRAPPTYPN\u001e");
        String ien = "";
        boolean any = false;
        while (!(ien = store.treeOrder("SD", 1, "403.51", ien)).isEmpty()) {
            if (ien.startsWith("-")) {
                continue;
            }
            String name = store.treeGet("SD", "403.51", ien, "0");
            if (name == null) {
                name = "";
            }
            name = VistaGlobalStore.pieceOf(name, "^", 1);
            lines.add(ien + "^" + name + "\u001e");
            any = true;
        }
        if (!any) {
            lines.add("\u001f");
        } else {
            // append terminator to last data line
            int last = lines.size() - 1;
            lines.set(last, lines.get(last) + "\u001f");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CANDIDATE 1: SDEC RECDSET (RECDSET^SDEC52A)
    private VistaRpc.RpcResponse recDset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String recallIen = req.arg(0);
        if (recallIen.isEmpty() || !store.exists(RECALL_FILE, recallIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^Invalid RECALL REMINDERS id.\u001e\u001f");
        }
        // Valid recall id: acknowledge deletion (read-only store)
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020ERRORID^T00030ERRORTEXT\u001e0^" + recallIen + "\u001e\u001f");
    }

    // CANDIDATE 9: SDEC RECGET (RECGET^SDEC52)
    private VistaRpc.RpcResponse recGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        List<String> lines = new ArrayList<>();
        lines.add(RECALL_HEADER + "\u001e");
        if (dfn.isEmpty()) {
            lines.add("-1^Invalid patient DFN\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        boolean any = false;
        for (String ien : store.orderIens(RECALL_FILE)) {
            String pat = recallField(store, ien, 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String date = recallField(store, ien, 11);
            if (!beg.isEmpty() && date.compareTo(beg) < 0) {
                continue;
            }
            if (!end.isEmpty() && date.compareTo(end) > 0) {
                continue;
            }
            lines.add(buildRecallLine(store, ien) + "\u001e");
            any = true;
        }
        if (!any) {
            lines.add("-1^No recall associated with this patient.\u001e\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CANDIDATE 8: SDEC RECPRGET (RECPRGET^SDEC52B)
    private VistaRpc.RpcResponse recPrGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inactive = req.arg(0);
        String prefix = req.arg(1);
        String maxRec = req.arg(2);
        String lastSub = req.arg(3);
        int limit = 100;
        try {
            if (!maxRec.isEmpty()) {
                limit = Integer.parseInt(maxRec.trim());
            }
        } catch (NumberFormatException e) {
            limit = 100;
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030RRPROVIEN^T00030PROVIEN^T00030PROVNAME^T00030TEAMID^T00030TEAMNAME"
                + "^T00030DIVIEN^T00030DIVNAME^T00030PTELEPHONE^T00020EXT^T00010RRPSTATUS"
                + "^T00020KEYIEN^T00030KEYNAME^T00030LASTSUB\u001e");
        boolean includeInactive = "1".equals(inactive) || "YES".equalsIgnoreCase(inactive);
        String ien = lastSub;
        int count = 0;
        boolean any = false;
        while (count < limit) {
            ien = store.treeOrder("SD", 1, "403.54", ien);
            if (ien.isEmpty()) {
                break;
            }
            String node0 = store.treeGet("SD", "403.54", ien, "0");
            if (node0 == null) {
                node0 = "";
            }
            String provIen = VistaGlobalStore.pieceOf(node0, "^", 1);
            String provName = "";
            if (!provIen.isEmpty()) {
                String pn = store.get("VA200", provIen, "0");
                if (pn != null) {
                    provName = VistaGlobalStore.pieceOf(pn, "^", 1);
                }
            }
            if (!prefix.isEmpty() && !provName.toUpperCase().contains(prefix.toUpperCase())) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (!includeInactive && "INACTIVE".equalsIgnoreCase(status)) {
                continue;
            }
            String teamId = VistaGlobalStore.pieceOf(node0, "^", 3);
            String teamName = "";
            if (!teamId.isEmpty()) {
                String tn = store.get("SDEC409831", teamId, "0");
                if (tn != null) {
                    teamName = VistaGlobalStore.pieceOf(tn, "^", 1);
                }
            }
            String divIen = VistaGlobalStore.pieceOf(node0, "^", 4);
            String divName = "";
            if (!divIen.isEmpty()) {
                String dn = store.get("DIC4", divIen, "0");
                if (dn != null) {
                    divName = VistaGlobalStore.pieceOf(dn, "^", 1);
                }
            }
            String phone = VistaGlobalStore.pieceOf(node0, "^", 5);
            String ext = VistaGlobalStore.pieceOf(node0, "^", 6);
            String keyIen = VistaGlobalStore.pieceOf(node0, "^", 7);
            String keyName = "";
            if (!keyIen.isEmpty()) {
                String kn = store.get("DIC19.1", keyIen, "0");
                if (kn != null) {
                    keyName = VistaGlobalStore.pieceOf(kn, "^", 1);
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^');
            sb.append(provIen).append('^');
            sb.append(provName).append('^');
            sb.append(teamId).append('^');
            sb.append(teamName).append('^');
            sb.append(divIen).append('^');
            sb.append(divName).append('^');
            sb.append(phone).append('^');
            sb.append(ext).append('^');
            sb.append(status).append('^');
            sb.append(keyIen).append('^');
            sb.append(keyName).append('^');
            sb.append(ien);
            sb.append('\u001e');
            lines.add(sb.toString());
            any = true;
            count++;
        }
        if (!any) {
            lines.add("\u001f");
        } else {
            int last = lines.size() - 1;
            lines.set(last, lines.get(last) + "\u001f");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CANDIDATE 6: SDEC RECSET (RECSET^SDEC52A)
    private VistaRpc.RpcResponse recSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // INP(1)=IEN, INP(2)=DFN, INP(6)=RRAPPTYP, INP(7)=Provider, INP(8)=Clinic, INP(10)=Recall Date
        String dfn = req.arg(1);
        String rrAppTyp = req.arg(5);
        String provider = req.arg(6);
        String clinic = req.arg(7);
        String recallDate = req.arg(9);
        if (provider.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^RECALL REMINDERS PROVIDERS id is required.\u001e\u001f");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^PATIENT id is required.\u001e\u001f");
        }
        if (rrAppTyp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^RECALL REMINDERS APPT TYPE id is required.\u001e\u001f");
        }
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^CLINIC id is required.\u001e\u001f");
        }
        if (recallDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "I00020ERRORID^T00030ERRORTEXT\u001e-1^RECALL DATE is required.\u001e\u001f");
        }
        // Read-only store: acknowledge success with a synthetic IEN
        String newIen = "1";
        String last = "";
        String cur = "";
        while (!(cur = store.treeOrder("SD", 1, "403.5", cur)).isEmpty()) {
            last = cur;
        }
        try {
            newIen = String.valueOf(Integer.parseInt(last) + 1);
        } catch (NumberFormatException e) {
            newIen = "1";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "I00020ERRORID^T00030ERRORTEXT\u001e0^" + newIen + "\u001e\u001f");
    }

    // CANDIDATE 3: SDEC REGEVENT (REGEVENT^SDEC23)
    private VistaRpc.RpcResponse regEvent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // REGEVENT registers client interest; no persistent state in read-only store.
        // Return success (ERRORID=1) matching reference shape.
        List<String> lines = new ArrayList<>();
        lines.add("I00020ERRORID\u001e");
        lines.add("1\u001e");
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse rep1Get(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String maxRec = req.arg(0);
        String prefix = req.arg(2);
        int limit = 100;
        try {
            if (!maxRec.isEmpty()) {
                limit = Integer.parseInt(maxRec.trim());
            }
        } catch (NumberFormatException e) {
            limit = 100;
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^CLINIC NAME");
        List<String> matches = prefix.isEmpty()
                ? store.orderIens("SC")
                : store.searchByNamePrefix("SC", prefix, limit);
        int count = 0;
        for (String ien : matches) {
            if (count >= limit) {
                break;
            }
            String name = store.get("SC", ien, "0");
            lines.add(ien + "^" + (name == null ? "" : name));
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reqGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String beg = req.arg(0);
        String end = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("T00030IEN^STATUS");
        for (String ien : store.orderIens(REQ_FILE)) {
            String status = store.piece(REQ_FILE, ien, "0", 23);
            if (!"RECEIVED".equalsIgnoreCase(status)) {
                continue;
            }
            String date = store.piece(REQ_FILE, ien, "0", 1);
            if (!beg.isEmpty() && date.compareTo(beg) < 0) {
                continue;
            }
            if (!end.isEmpty() && date.compareTo(end) > 0) {
                continue;
            }
            lines.add(ien + "^" + status);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resCe(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String active = req.arg(1);
        String type = req.arg(2);
        String prefix = req.arg(6);
        List<String> lines = new ArrayList<>();
        lines.add("T00030RESOURCEID^HOSPITALID^CLINNAME");
        List<String> matches = prefix.isEmpty()
                ? store.orderIens("SC")
                : store.searchByNamePrefix("SC", prefix, 100);
        for (String ien : matches) {
            String name = store.get("SC", ien, "0");
            if ("H".equalsIgnoreCase(type) || type.isEmpty()) {
                String status = store.piece("SC", ien, "0", 2);
                if ("1".equals(active) || "YES".equalsIgnoreCase(active)) {
                    if ("INACTIVE".equalsIgnoreCase(status)) {
                        continue;
                    }
                }
                lines.add(ien + "^" + ien + "^" + (name == null ? "" : name));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // CANDIDATE 5: SDEC RESGPUSR (RESGPUSR^SDEC01)
    private VistaRpc.RpcResponse resGpUsr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCE_GROUPID^T00030RESOURCE_GROUP^I00020RESOURCE_GROUP_ITEMID"
                + "^T00030RESOURCE_NAME^I00020RESOURCEID\u001e");
        if (duz.isEmpty() || "0".equals(duz)) {
            lines.add("\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // Iterate SDEC RESOURCE GROUP file 409.831; each group has members in subfile 409.832
        String grpIen = "";
        boolean any = false;
        while (!(grpIen = store.treeOrder("SDEC", 1, "409.831", grpIen)).isEmpty()) {
            String grpNode = store.treeGet("SDEC", "409.831", grpIen, "0");
            if (grpNode == null) {
                grpNode = "";
            }
            String grpName = VistaGlobalStore.pieceOf(grpNode, "^", 1);
            // members subfile 409.832 under group
            String itemIen = "";
            while (!(itemIen = store.treeOrder("SDEC", 1, "409.831", grpIen, "1", itemIen)).isEmpty()) {
                String itemNode = store.treeGet("SDEC", "409.831", grpIen, "1", itemIen, "0");
                if (itemNode == null) {
                    itemNode = "";
                }
                String resIen = VistaGlobalStore.pieceOf(itemNode, "^", 1);
                String resName = "";
                if (!resIen.isEmpty()) {
                    String rn = store.get("SDEC409831", resIen, "0");
                    if (rn != null) {
                        resName = VistaGlobalStore.pieceOf(rn, "^", 1);
                    }
                }
                StringBuilder sb = new StringBuilder();
                sb.append(grpIen).append('^');
                sb.append(grpName).append('^');
                sb.append(itemIen).append('^');
                sb.append(resName).append('^');
                sb.append(resIen);
                sb.append('\u001e');
                lines.add(sb.toString());
                any = true;
            }
        }
        if (!any) {
            lines.add("\u001f");
        } else {
            int last = lines.size() - 1;
            lines.set(last, lines.get(last) + "\u001f");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}
