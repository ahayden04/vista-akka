package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * DVBA (AUTOMATED MED INFO EXCHANGE) CAPRI RPC service.
 * Package IEN 173 in ^DIC(9.4).
 */
public final class DVBA173S02RpcService implements VistaRpcService {

    private static final String PKG = "PKG";
    private static final String AMIE = "PKG.AUTOMATED MED INFO EXCHANGE";

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DVBA CAPRI IEPD DATA",
                "DVBA CAPRI INVALID CHAR LIST",
                "DVBA CAPRI NF DATA",
                "DVBA CAPRI NRE MARK",
                "DVBA CAPRI NRE OPEN",
                "DVBA CAPRI NRE STATIC",
                "DVBA CAPRI PARAM INQ",
                "DVBA CAPRI PASCAL CHECK",
                "DVBA CAPRI PDF SIG FIELD NAMES",
                "DVBA CAPRI PN TOGGLE",
                "DVBA CAPRI REROUTE INFO",
                "DVBA CAPRI SECURITY TOGGLE",
                "DVBA CAPRI SKIP CHILD RESET",
                "DVBA CAPRI SKIP PARENTCHILD",
                "DVBA CAPRI STATUS COUNT",
                "DVBA CAPRI SUPPORT MESSAGE",
                "DVBA CAPRI TEMP DEF LIST",
                "DVBA CAPRI TOGGLE XML HEADER",
                "DVBA CAPRI TRAINEE SIGNATURE",
                "DVBA CAPRI UNCOSIGN COUNT",
                "DVBA CAPRI WORD WRAP",
                "DVBA CAPRI WORKSHEET BY EXAM",
                "DVBA CAPRI XML RAP COMP",
                "DVBA CHECK PATCH"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DVBA CAPRI IEPD DATA" -> iepdData(req, store);
            case "DVBA CAPRI INVALID CHAR LIST" -> invalidCharList(req, store);
            case "DVBA CAPRI NF DATA" -> nfData(req, store);
            case "DVBA CAPRI NRE MARK" -> nreMark(req, store);
            case "DVBA CAPRI NRE OPEN" -> nreOpen(req, store);
            case "DVBA CAPRI NRE STATIC" -> nreStatic(req, store);
            case "DVBA CAPRI PARAM INQ" -> paramInq(req, store);
            case "DVBA CAPRI PASCAL CHECK" -> pascalCheck(req, store);
            case "DVBA CAPRI PDF SIG FIELD NAMES" -> pdfSigFieldNames(req, store);
            case "DVBA CAPRI PN TOGGLE" -> pnToggle(req, store);
            case "DVBA CAPRI REROUTE INFO" -> rerouteInfo(req, store);
            case "DVBA CAPRI SECURITY TOGGLE" -> secToggle(req, store);
            case "DVBA CAPRI SKIP CHILD RESET" -> skipChildReset(req, store);
            case "DVBA CAPRI SKIP PARENTCHILD" -> skipParentChild(req, store);
            case "DVBA CAPRI STATUS COUNT" -> statusCount(req, store);
            case "DVBA CAPRI SUPPORT MESSAGE" -> supportMessage(req, store);
            case "DVBA CAPRI TEMP DEF LIST" -> tempDefList(req, store);
            case "DVBA CAPRI TOGGLE XML HEADER" -> xmlHeaderToggle(req, store);
            case "DVBA CAPRI TRAINEE SIGNATURE" -> traineeSignature(req, store);
            case "DVBA CAPRI UNCOSIGN COUNT" -> uncosignCount(req, store);
            case "DVBA CAPRI WORD WRAP" -> wordWrap(req, store);
            case "DVBA CAPRI WORKSHEET BY EXAM" -> worksheetByExam(req, store);
            case "DVBA CAPRI XML RAP COMP" -> xmlRapComp(req, store);
            case "DVBA CHECK PATCH" -> checkPatch(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers ---------------------------------------------------------

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    /**
     * Resolve a parameter name to its IEN in ^XTV(8989.51,"B",NAME,IEN).
     * Returns "" if not found.
     */
    private static String paramIen(VistaGlobalStore store, String name) {
        if (name == null || name.isEmpty()) {
            return "";
        }
        List<String> hits = store.getSubEntries("XTV898951", "B", name);
        if (hits != null && !hits.isEmpty()) {
            return hits.get(0);
        }
        List<String> byName = store.searchByNamePrefix("XTV898951", name, 1);
        if (byName != null && !byName.isEmpty()) {
            return byName.get(0);
        }
        return "";
    }

    /**
     * GET^XPAR("PKG",NAME,INST,"Q") - single instance value.
     */
    private static String xparGet(VistaGlobalStore store, String entity, String name, String inst) {
        VistaKernelLib k = new VistaKernelLib(store);
        try {
            String v = k.xparGet(entity, name, inst);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        } catch (RuntimeException ignore) {
            // fall through
        }
        String ien = paramIen(store, name);
        if (ien.isEmpty()) {
            return "";
        }
        String def = store.get("XTV898951", ien, "VALUE");
        if (def == null || def.isEmpty()) {
            def = store.piece("XTV898951", ien, "0", 2);
        }
        return nz(def);
    }

    /**
     * GETLST^XPAR(.LIST,ENTITY,NAME,FLAGS) - returns list of instance values.
     * Each entry is "IEN^VALUE" (or just value). We return the raw values.
     */
    private static List<String> xparGetList(VistaGlobalStore store, String entity, String name) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        try {
            List<String> vals = k.xparGetList(entity, name);
            if (vals != null) {
                for (String v : vals) {
                    if (v != null && !v.isEmpty()) {
                        out.add(v);
                    }
                }
            }
        } catch (RuntimeException ignore) {
            // fall through
        }
        if (!out.isEmpty()) {
            return out;
        }
        List<String> insts = store.getSubEntries("XTV89895", PKG, name);
        if (insts != null) {
            for (String inst : insts) {
                String v = store.getSub("XTV89895", PKG, name, inst);
                if (v != null && !v.isEmpty()) {
                    out.add(v);
                }
            }
        }
        return out;
    }

    private static String param(VistaGlobalStore store, String name) {
        return xparGet(store, PKG, name, "1");
    }

    private static String paramInt(VistaGlobalStore store, String name, String dflt) {
        String v = param(store, name);
        return v.isEmpty() ? dflt : v;
    }

    // ---- RPC handlers ----------------------------------------------------

    private VistaRpc.RpcResponse iepdData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String isProd = xparGet(store, PKG, "DVBAB CAPRI SP IEPD ISPROD", "1");
        String iepd;
        if ("0".equals(isProd)) {
            iepd = xparGet(store, PKG, "DVBAB CAPRI SP IEPD TEST", "1");
        } else {
            iepd = xparGet(store, PKG, "DVBAB CAPRI SP IEPD INFO", "1");
        }
        String nf = nfDataString(store);
        String[] parts = nf.split("\\^", -1);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(i < parts.length ? parts[i] : "").append('^');
        }
        sb.append(nz(iepd));
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private String nfDataString(VistaGlobalStore store) {
        return xparGet(store, PKG, "DVBAB CAPRI NF CLIENT", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF TENANT", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF TOKEN", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF TOKEN URL", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF SITEID URL", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF DRIVEID URL", "1") + "^"
                + xparGet(store, PKG, "DVBAB CAPRI NF FILEINFO URL", "1");
    }

    private VistaRpc.RpcResponse nfData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), nfDataString(store));
    }

    private VistaRpc.RpcResponse invalidCharList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // INVALCHAR^DVBUTIL: instance 1 = good chars, instances 2..N = bad chars.
        // For each bad char in instance i (i>=2), pair with good char at position (i-1).
        String good = xparGet(store, PKG, "DVBAB CAPRI INVALID CHARACTERS", "1");
        List<String> out = new ArrayList<>();
        if (good.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] goodChars = good.split(",", -1);
        int seq = 0;
        int inst = 2;
        while (true) {
            String bad = xparGet(store, PKG, "DVBAB CAPRI INVALID CHARACTERS", String.valueOf(inst));
            if (bad.isEmpty()) {
                break;
            }
            String[] badChars = bad.split(",", -1);
            String g = (inst - 2 < goodChars.length) ? goodChars[inst - 2] : "";
            for (String b : badChars) {
                if (b.isEmpty()) {
                    continue;
                }
                seq++;
                out.add(b + "^" + g);
            }
            inst++;
            if (inst > 100) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse nreMark(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String processId = nz(req.arg(0));
        String mark = nz(req.arg(1));
        if (mark.isEmpty() || !mark.matches("[A-Za-z0-9]{1,20}")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid information mark");
        }
        if (processId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Process Id not specified / not found");
        }
        String rec = store.get("ORD10143", processId, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Process Id not specified / not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse nreOpen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String processId = nz(req.arg(0));
        List<String> out = new ArrayList<>();
        if (processId.isEmpty()) {
            out.add("-1^Process Id not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = store.get("ORD10143", processId, "0");
        if (rec == null || rec.isEmpty()) {
            out.add("-1^Process Id not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^File View^DVBANRE_2507s_Export_" + processId + ".csv");
        out.add("C&P New Requests Export - Division: " + VistaGlobalStore.pieceOf(rec, "^", 1));
        out.add("Export generated: " + VistaGlobalStore.pieceOf(rec, "^", 2)
                + ". Last run: " + VistaGlobalStore.pieceOf(rec, "^", 3));
        out.add("");
        out.add("Patient,SSN,DateOfBirth,RequestDate,Requester,ExamCount,CurrentStatus");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse nreStatic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ^DVB(396.1,1,3,"B",DIVID) - division list
        StringBuilder divList = new StringBuilder();
        List<String> divs = store.getSubEntries("DVB3961", "1", "3");
        if (divs != null) {
            for (String d : divs) {
                if (divList.length() > 0) {
                    divList.append(',');
                }
                divList.append(d).append('~').append(nz(store.get("SD40961", d, "0")));
            }
        }
        String purge = xparGet(store, PKG, "DVBAB CAPRI NRE PURGE", "1");
        if (purge.isEmpty()) {
            purge = "30";
        }
        int purgeInt;
        try {
            purgeInt = Integer.parseInt(purge.trim());
        } catch (NumberFormatException e) {
            purgeInt = 30;
        }
        StringBuilder range = new StringBuilder("1~Yesterday and Today~1");
        for (int r : new int[] {7, 14, 30}) {
            if (purgeInt > r) {
                range.append(',').append(r).append("~Last ").append(r).append(" days");
            }
        }
        range.append(',').append(purgeInt).append("~Last ").append(purgeInt).append(" days");
        String result = divList + "^" + range + "^" + purgeInt;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse paramInq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMS^DVBCPUSH: iterate ^XTV(8989.51,"B",NAME,IEN) for names containing "DVBA".
        List<String> out = new ArrayList<>();
        List<String> names = store.getSubEntries("XTV898951", "B", "");
        if (names == null) {
            names = new ArrayList<>();
        }
        if (names.isEmpty()) {
            List<String> iens = store.orderIens("XTV898951");
            if (iens != null) {
                for (String ien : iens) {
                    String nm = nz(store.get("XTV898951", ien, "0"));
                    if (nm.contains("DVBA")) {
                        names.add(nm);
                    }
                }
            }
        }
        int cnt = 0;
        for (String name : names) {
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (!name.contains("DVBA")) {
                continue;
            }
            String ien = paramIen(store, name);
            if (ien.isEmpty()) {
                continue;
            }
            String typ = nz(store.piece("XTV898951", ien, "1.1", 1));
            if (typ.isEmpty()) {
                typ = nz(store.get("XTV898951", ien, "1.1"));
            }
            if (!"W".equals(typ)) {
                List<String> vals = xparGetList(store, PKG, name);
                StringBuilder d = new StringBuilder();
                for (String v : vals) {
                    String p2 = VistaGlobalStore.pieceOf(v, "^", 2);
                    if (p2.isEmpty()) {
                        p2 = v;
                    }
                    d.append('|').append(p2);
                }
                String joined = d.length() > 0 ? d.substring(1) : "";
                out.add(ien + "^" + name + "^" + joined);
                cnt++;
            } else {
                List<String> vals = xparGetList(store, PKG, name);
                StringBuilder d = new StringBuilder();
                for (String v : vals) {
                    d.append('|').append(nz(v));
                }
                String joined = d.length() > 0 ? d.substring(1) : "";
                out.add(ien + "^" + name + "^" + joined);
                cnt++;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pascalCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = nz(req.arg(0));
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING DATA");
        }
        String node3 = store.get("DVB39617", ien, "3");
        if (node3 != null && !node3.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "P");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "C");
    }

    private VistaRpc.RpcResponse pdfSigFieldNames(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETLST^XPAR(.LIST,"PKG","DVBAB CAPRI PDF SIG FLD NAMES","Q",.ERR,1)
        List<String> vals = xparGetList(store, PKG, "DVBAB CAPRI PDF SIG FLD NAMES");
        List<String> out = new ArrayList<>();
        if (vals.isEmpty()) {
            out.add("-1^No data available");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String v : vals) {
            if (v != null && !v.isEmpty()) {
                out.add(v);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No data available");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pnToggle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), paramInt(store, "DVBAB CAPRI PN TOGGLE", "0"));
    }

    private VistaRpc.RpcResponse rerouteInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = nz(req.arg(0));
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing 2507 Request IEN"));
        }
        if (!store.exists("DVB3963", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Not a valid 2507 Request IEN"));
        }
        String node6 = store.get("DVB3963", ien, "6");
        if (node6 == null || node6.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^This 2507 Request has not been Rerouted"));
        }
        String[] p = node6.split("\\^", -1);
        String line = VistaGlobalStore.pieceOf(node6, "^", 7) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 1) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 2) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 3) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 4) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 5) + "^"
                + VistaGlobalStore.pieceOf(node6, "^", 6) + "^"
                + (p.length > 8 ? p[8] : "0");
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(line));
    }

    private VistaRpc.RpcResponse secToggle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SECTOG^DVBUTIL: GET^XPAR("PKG","DVBAB CAPRI SECURITY TOGGLE",1,"I")
        String v = xparGet(store, PKG, "DVBAB CAPRI SECURITY TOGGLE", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), v);
    }

    private VistaRpc.RpcResponse skipChildReset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETLST^XPAR(.LIST,"PKG.AUTOMATED MED INFO EXCHANGE","DVBAB CAPRI SKIP CHILD RESET","I",)
        List<String> vals = xparGetList(store, AMIE, "DVBAB CAPRI SKIP CHILD RESET");
        List<String> out = new ArrayList<>();
        if (vals.isEmpty()) {
            out.add("-1^Parameter Empty");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(String.valueOf(vals.size()));
        for (String v : vals) {
            out.add(nz(v));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse skipParentChild(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETLST^XPAR(.LIST,"PKG.AUTOMATED MED INFO EXCHANGE","DVBAB CAPRI SKIP PARENTCHILD","I",)
        List<String> vals = xparGetList(store, AMIE, "DVBAB CAPRI SKIP PARENTCHILD");
        List<String> out = new ArrayList<>();
        if (vals.isEmpty()) {
            out.add("-1^Parameter Empty");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(String.valueOf(vals.size()));
        for (String v : vals) {
            out.add(nz(v));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse statusCount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int cntA = 0, cntD = 0, cntO = 0, cntP = 0, cntS = 0;
        List<String> iens = store.orderIens("DVB39617");
        if (iens != null) {
            for (String ien : iens) {
                String stat = nz(store.get("DVB39617", ien, "RS"));
                if (stat.isEmpty() || "ADOPS".indexOf(stat.charAt(0)) < 0) {
                    continue;
                }
                String node3 = store.get("DVB39617", ien, "3");
                if (node3 != null && !node3.isEmpty()) {
                    continue;
                }
                String dm = nz(store.get("DVB39617", ien, "2"));
                if ("P".equals(stat)) {
                    cntP++;
                }
                if (!nz(req.duz()).equals(dm)) {
                    continue;
                }
                switch (stat) {
                    case "A" -> cntA++;
                    case "D" -> cntD++;
                    case "O" -> cntO++;
                    case "S" -> cntS++;
                    default -> { }
                }
            }
        }
        String result = cntA + "^" + cntD + "^" + cntO + "^" + cntP + "^" + cntS;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse supportMessage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // HELPINFO^DVBUTIL: GET^XPAR("PKG","DVBAB CAPRI SUPPORT MESSAGE",1,"I")
        String v = xparGet(store, PKG, "DVBAB CAPRI SUPPORT MESSAGE", "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), v);
    }

    private VistaRpc.RpcResponse tempDefList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filt = nz(req.arg(0));
        String sort = nz(req.arg(1));
        if (filt.isEmpty()) {
            filt = "0";
        }
        if (sort.isEmpty()) {
            sort = "0";
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB39618");
        if (iens != null) {
            for (String ien : iens) {
                String name = nz(store.get("DVB39618", ien, "0"));
                String rls = nz(store.get("DVB39618", ien, "9"));
                String usr = nz(store.get("DVB39618", ien, "7"));
                String act = nz(store.get("DVB39618", ien, "3"));
                boolean flagRls = "YES".equalsIgnoreCase(rls);
                boolean flagUsr = "YES".equalsIgnoreCase(usr);
                boolean flagAct = act.isEmpty();
                boolean include = switch (filt) {
                    case "0" -> true;
                    case "1" -> flagRls;
                    case "2" -> flagUsr;
                    case "3" -> flagAct;
                    case "4" -> flagRls && flagUsr;
                    case "5" -> flagRls && flagAct;
                    case "6" -> flagUsr && flagAct;
                    case "7" -> flagRls && flagUsr && flagAct;
                    default -> true;
                };
                if (include) {
                    out.add(ien + "^" + name);
                }
            }
        }
        if ("1".equals(sort)) {
            out.sort(String::compareTo);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse xmlHeaderToggle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), paramInt(store, "DVBAB CAPRI XML HEADER TOGGLE", "0"));
    }

    private VistaRpc.RpcResponse traineeSignature(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = nz(req.arg(0));
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Worksheet IEN sent");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet IEN");
        }
        String node6 = store.get("DVB39617", ien, "6");
        if (node6 == null || node6.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Review Data Saved");
        }
        String[] parts = node6.split("\\^", -1);
        if (parts.length >= 3 && "TRAINEE".equals(parts[0])) {
            return VistaRpc.RpcResponse.single(req.rpcName(), parts[1] + "^" + parts[2]);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No details found");
    }

    private VistaRpc.RpcResponse uncosignCount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int cnt = 0;
        String duz = nz(req.duz());
        List<String> iens = store.orderIens("DVB39617");
        if (iens != null) {
            for (String ien : iens) {
                String h = store.get("DVB39617", ien, "H");
                if (h == null || !h.contains(duz)) {
                    continue;
                }
                String stat = nz(store.get("DVB39617", ien, "11"));
                if ("U".equals(stat)) {
                    cnt++;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(cnt));
    }

    private VistaRpc.RpcResponse wordWrap(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), paramInt(store, "DVBAB CAPRI WORD WRAP", "0"));
    }

    private VistaRpc.RpcResponse worksheetByExam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String exam = nz(req.arg(0));
        if (exam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Exam Reference Number");
        }
        List<String> hits = store.searchByNamePrefix("DVB3964", exam, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Exam Reference Number");
        }
        String examIen = hits.get(0);
        String wksh = nz(store.get("DVB3964", examIen, "2"));
        if (wksh.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO worksheet IEN found");
        }
        if (!store.exists("DVB39617", wksh)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Worksheet pointer saved");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), wksh);
    }

    // ---- GRADUATED RPCs --------------------------------------------------

    /**
     * DVBA CAPRI XML RAP COMP -> XMLRAP^DVBUTIL
     * GETLST^XPAR(.LIST,"PKG.AUTOMATED MED INFO EXCHANGE","DVBAB CAPRI XML RAP COMP","I",)
     * Each returned value has '!' translated to '^'.
     */
    private VistaRpc.RpcResponse xmlRapComp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> vals = xparGetList(store, AMIE, "DVBAB CAPRI XML RAP COMP");
        List<String> out = new ArrayList<>();
        if (vals.isEmpty()) {
            out.add("-1^Parameter Empty");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String v : vals) {
            if (v == null) {
                continue;
            }
            out.add(v.replace('!', '^'));
        }
        if (out.isEmpty()) {
            out.add("-1^Parameter Empty");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    /**
     * DVBA CHECK PATCH -> CHECK^DVBAB1B
     * Uses PATCH^XPDUTL logic: parse "PKG*VER*PATCH", look up package in ^DIC(9.4,"B"),
     * version in ^DIC(9.4,pkgIen,22,"B"), then patch in ^DIC(9.4,pkgIen,22,verIen,"PAH","B").
     */
    private VistaRpc.RpcResponse checkPatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = nz(req.arg(0)).trim();
        boolean installed = patchInstalled(store, patch);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                installed ? "1^Patch Is Installed" : "0^Patch Is Not Installed");
    }

    private static boolean patchInstalled(VistaGlobalStore store, String patch) {
        if (patch == null || patch.isEmpty()) {
            return false;
        }
        // Validate format: PKG*VER*PATCH (PKG up to 4 chars, VER nn.nn, PATCH up to 10 digits)
        if (!patch.matches("[A-Za-z0-9]{1,4}\\*[0-9]{1,2}\\.[0-9]{1,2}[A-Za-z0-9]{0,2}\\*[0-9]{1,10}")) {
            return false;
        }
        String[] parts = patch.split("\\*", -1);
        if (parts.length < 3) {
            return false;
        }
        String pkgName = parts[0];
        String verName = parts[1];
        String patchNum = parts[2];

        // LKPKG: find package IEN in ^DIC(9.4,"B",NAME,IEN)
        String pkgIen = lookupB(store, "DIC94", pkgName);
        if (pkgIen.isEmpty()) {
            return false;
        }
        // Find version IEN in ^DIC(9.4,pkgIen,22,"B",VER,IEN)
        String verIen = lookupB(store, "DIC94", pkgIen, "22", verName);
        if (verIen.isEmpty()) {
            return false;
        }
        // Check ^DIC(9.4,pkgIen,22,verIen,"PAH","B",PATCHNUM,IEN)
        String direct = lookupB(store, "DIC94", pkgIen, "22", verIen, "PAH", patchNum);
        if (!direct.isEmpty()) {
            return true;
        }
        // Check for "PATCHNUM SEQ" variant
        String seqKey = patchNum + " SEQ";
        String seqIen = lookupB(store, "DIC94", pkgIen, "22", verIen, "PAH", seqKey);
        if (seqIen.isEmpty()) {
            return false;
        }
        // Verify the numeric prefix matches
        return patchNum.equals(seqKey.replaceAll("[^0-9].*$", ""));
    }

    /**
     * Look up a name in a "B" cross-reference index of a FileMan global.
     * Returns the IEN (first matching subscript) or "" if not found.
     * The path is: ^<global>(<subs...>,"B",<name>,<ien>)
     */
    private static String lookupB(VistaGlobalStore store, String global, String... subs) {
        if (subs.length == 0) {
            return "";
        }
        String name = subs[subs.length - 1];
        String[] path = new String[subs.length + 1];
        System.arraycopy(subs, 0, path, 0, subs.length - 1);
        path[subs.length - 1] = "B";
        path[subs.length] = name;
        try {
            String ien = store.treeOrder(global, 1, path);
            return nz(ien);
        } catch (RuntimeException e) {
            return "";
        }
    }
}
