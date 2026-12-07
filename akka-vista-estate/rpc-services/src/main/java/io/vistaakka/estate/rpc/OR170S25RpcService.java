package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * OR (ORDER ENTRY/RESULTS REPORTING) package RPC service.
 * Package ^DIC(9.4) IEN 170.
 */
public final class OR170S25RpcService implements VistaRpcService {

    private static final String U = "^";

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "OREVNTX1 DFLTDLG",
                "OREVNTX1 DFLTEVT",
                "OREVNTX1 DIV",
                "OREVNTX1 DIV1",
                "OREVNTX1 DONE",
                "OREVNTX1 EMPTY",
                "OREVNTX1 EVT",
                "OREVNTX1 GETSTS",
                "OREVNTX1 GTEVT",
                "OREVNTX1 GTEVT1",
                "OREVNTX1 HAVEPRT",
                "OREVNTX1 ISHDORD",
                "OREVNTX1 LOC",
                "OREVNTX1 LOC1",
                "OREVNTX1 NAME",
                "OREVNTX1 ODPTEVID",
                "OREVNTX1 TYPEXT",
                "OREVNTX1 WRLSTED",
                "ORFEDT BLDLAYOT",
                "ORK TRIGGER",
                "ORPDMPNT RECNTNOTE",
                "ORPRF CLEAR",
                "ORPRF GETFLG",
                "ORQ NULL LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "OREVNTX1 DFLTDLG" -> dfltDlg(req, store);
            case "OREVNTX1 DFLTEVT" -> dfltEvt(req, store);
            case "OREVNTX1 DIV" -> div(req, store);
            case "OREVNTX1 DIV1" -> div1(req, store);
            case "OREVNTX1 DONE" -> done(req, store);
            case "OREVNTX1 EMPTY" -> empty(req, store);
            case "OREVNTX1 EVT" -> evt(req, store);
            case "OREVNTX1 GETSTS" -> getSts(req, store);
            case "OREVNTX1 GTEVT" -> gtEvt(req, store);
            case "OREVNTX1 GTEVT1" -> gtEvt1(req, store);
            case "OREVNTX1 HAVEPRT" -> havePrt(req, store);
            case "OREVNTX1 ISHDORD" -> isHdOrd(req, store);
            case "OREVNTX1 LOC" -> loc(req, store);
            case "OREVNTX1 LOC1" -> loc1(req, store);
            case "OREVNTX1 NAME" -> name(req, store);
            case "OREVNTX1 ODPTEVID" -> odPtevid(req, store);
            case "OREVNTX1 TYPEXT" -> typExt(req, store);
            case "OREVNTX1 WRLSTED" -> wrLsted(req, store);
            case "ORFEDT BLDLAYOT" -> bldLayot(req, store);
            case "ORK TRIGGER" -> orkTrigger(req, store);
            case "ORPDMPNT RECNTNOTE" -> recntNote(req, store);
            case "ORPRF CLEAR" -> clear(req, store);
            case "ORPRF GETFLG" -> getFlg(req, store);
            case "ORQ NULL LIST" -> nullList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- OREVNTX1 helpers ----

    private VistaRpc.RpcResponse dfltDlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evtId = req.arg(0);
        long evt = parseLong(evtId);
        if (evt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String parent = store.piece("ORD10098", String.valueOf(evt), "0", 12);
        long parentId = parseLong(parent);
        if (parentId > 0) {
            evt = parentId;
        }
        if (!store.exists("ORD10098", String.valueOf(evt))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dlg = store.piece("ORD10098", String.valueOf(evt), "0", 4);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(dlg));
    }

    /**
     * DFLTEVT^OREVNTX1: Return default release event based on provider IFN.
     * <pre>
     * DFLTEVT(ORY,PVIFN) ; Return default release event based on provider IFN
     *  N CMEVTLST,IDX
     *  S CMEVTLST="",IDX=0
     *  D GETLST^OREV3(.CMEVTLST)
     *  F  S IDX=$O(CMEVTLST(IDX)) Q:'IDX  D
     *  . I $P($G(CMEVTLST(IDX)),U,2) S ORY=$P($G(CMEVTLST(IDX)),U) Q
     *  Q
     * </pre>
     * GETLST^OREV3 builds the common event list by resolving the XPAR
     * "OREVNT COMMON LIST" (file 8989.51) at USER / USER CLASS / OE/RR TEAM /
     * LOCATION / SERVICE / DIVISION precedence. Each entry is
     * {@code EventIEN^DefaultFlag}. DFLTEVT returns the first entry whose
     * second piece is truthy; if none, ORY is left unchanged (null output).
     */
    private VistaRpc.RpcResponse dfltEvt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> commonList = buildCommonEventList(req, store, k);
        for (String entry : commonList) {
            if (entry == null || entry.isEmpty()) {
                continue;
            }
            String flag = VistaGlobalStore.pieceOf(entry, U, 2);
            if (flag != null && !flag.isEmpty() && !"0".equals(flag)) {
                String evt = VistaGlobalStore.pieceOf(entry, U, 1);
                return VistaRpc.RpcResponse.single(req.rpcName(), nz(evt));
            }
        }
        // No default event found: ORY unchanged -> null output.
        return VistaRpc.RpcResponse.single(req.rpcName(), null);
    }

    /**
     * Emulates GETLST^OREV3: resolve the "OREVNT COMMON LIST" parameter and
     * return the ordered list of {@code EventIEN^DefaultFlag} entries that
     * apply to the current user, honoring USER -> USER CLASS -> OE/RR TEAM ->
     * LOCATION -> SERVICE -> DIVISION precedence.
     */
    private List<String> buildCommonEventList(VistaRpc.RpcRequest req, VistaGlobalStore store, VistaKernelLib k) {
        List<String> result = new ArrayList<>();
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return result;
        }
        // Resolve the parameter definition IEN for "OREVNT COMMON LIST" (file 8989.51).
        // ENVAL^XPAR returns the values defined at all levels for this parameter.
        List<String> values = k.xparGetList(duz + ";VA(200,", "OREVNT COMMON LIST");
        if (values == null || values.isEmpty()) {
            return result;
        }
        // Each value is an entry of the form EventIEN^DefaultFlag (or a bare EventIEN).
        for (String v : values) {
            if (v == null || v.isEmpty()) {
                continue;
            }
            result.add(v);
        }
        return result;
    }

    private VistaRpc.RpcResponse div(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String evt = store.piece("ORD10098", String.valueOf(ptevt), "0", 2);
        long evtId = parseLong(evt);
        if (evtId <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String div = store.piece("ORD10098", String.valueOf(evtId), "0", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(div));
    }

    private VistaRpc.RpcResponse div1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long evt = parseLong(req.arg(0));
        if (evt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String div = store.piece("ORD10098", String.valueOf(evt), "0", 3);
        long d = parseLong(div);
        if (d < 1) {
            d = parseLong(req.duz());
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(d));
    }

    private VistaRpc.RpcResponse done(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // Terminate PTEvt - write acknowledgement
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse empty(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // Return 1 if PTEVT has no orders
        String orders = store.get("ORD10098", String.valueOf(ptevt), "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), (orders == null || orders.isEmpty()) ? "1" : "0");
    }

    private VistaRpc.RpcResponse evt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String evt = store.piece("ORD10098", String.valueOf(ptevt), "0", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(evt));
    }

    private VistaRpc.RpcResponse getSts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETSTS^OREVNTX1: Q:'+ORDID ; Q:'$D(^OR(100,+ORDID,0)) ; ORY=$P($G(^OR(100,+ORDID,3)),U,3)
        long ordId = parseLong(req.arg(0));
        if (ordId <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        if (!store.exists("OR100", String.valueOf(ordId))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), null);
        }
        String sts = store.piece("OR100", String.valueOf(ordId), "3", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(sts));
    }

    private VistaRpc.RpcResponse gtEvt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String evtPtr = store.piece("ORD10098", String.valueOf(ptevt), "0", 2);
        long evtId = parseLong(evtPtr);
        if (evtId <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String prtevt = store.piece("ORD10098", String.valueOf(evtId), "0", 12);
        long prtevtId = parseLong(prtevt);
        String evtType;
        if (prtevtId > 0) {
            evtType = store.piece("ORD10098", String.valueOf(prtevtId), "0", 2);
        } else {
            evtType = store.piece("ORD10098", String.valueOf(evtId), "0", 2);
        }
        String evtName = store.piece("ORD10098", String.valueOf(evtId), "0", 1);
        String evtDisp = store.piece("ORD10098", String.valueOf(evtId), "0", 8);
        String evtDlg = store.piece("ORD10098", String.valueOf(evtId), "0", 4);
        String out = nz(evtType) + U + evtId + U + nz(evtName) + U + nz(evtDisp) + U + nz(evtDlg);
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse gtEvt1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long evt = parseLong(req.arg(0));
        if (evt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String prtevt = store.piece("ORD10098", String.valueOf(evt), "0", 12);
        long prtevtId = parseLong(prtevt);
        String evtType;
        if (prtevtId > 0) {
            evtType = store.piece("ORD10098", String.valueOf(prtevtId), "0", 2);
        } else {
            evtType = store.piece("ORD10098", String.valueOf(evt), "0", 2);
        }
        String evtName = store.piece("ORD10098", String.valueOf(evt), "0", 1);
        String evtDisp = store.piece("ORD10098", String.valueOf(evt), "0", 8);
        String evtDlg = store.piece("ORD10098", String.valueOf(evt), "0", 4);
        String out = nz(evtType) + U + evt + U + nz(evtName) + U + nz(evtDisp) + U + nz(evtDlg);
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse havePrt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node1 = store.get("ORD10098", String.valueOf(ptevt), "1");
        if (node1 == null || node1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String parent = VistaGlobalStore.pieceOf(node1, U, 5);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(parent));
    }

    private VistaRpc.RpcResponse isHdOrd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long orId = parseLong(req.arg(0));
        if (orId <= 0 || !store.exists("OR100", String.valueOf(orId))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String sts = store.piece("OR100", String.valueOf(orId), "3", 3);
        String odgp = store.piece("OR100", String.valueOf(orId), "0", 11);
        // HOLD status IEN lookup
        String hdSts = lookupB("ORD10001", "HOLD");
        String inpt = lookupB("ORD10098", "UD RX");
        String oupt = lookupB("ORD10098", "O RX");
        String meds = lookupB("ORD10098", "RX");
        String ivmd = lookupB("ORD10098", "IV RX");
        String grpSet = U + inpt + U + oupt + U + meds + U + ivmd + U;
        boolean grpMatch = grpSet.contains(U + nz(odgp) + U);
        boolean stsMatch = hdSts != null && hdSts.equals(nz(sts));
        return VistaRpc.RpcResponse.single(req.rpcName(), (grpMatch && stsMatch) ? "1" : "");
    }

    private VistaRpc.RpcResponse loc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String evt = store.piece("ORD10098", String.valueOf(ptevt), "0", 2);
        long evtId = parseLong(evt);
        if (evtId <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String loc = store.piece("ORD10098", String.valueOf(evtId), "0", 9);
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(parseLong(loc)));
    }

    private VistaRpc.RpcResponse loc1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long evt = parseLong(req.arg(0));
        if (evt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String loc = store.piece("ORD10098", String.valueOf(evt), "0", 9);
        long l = parseLong(loc);
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(l));
    }

    private VistaRpc.RpcResponse name(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ptevt = parseLong(req.arg(0));
        if (ptevt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String evt = store.piece("ORD10098", String.valueOf(ptevt), "0", 2);
        long evtId = parseLong(evt);
        if (evtId <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String nm = store.piece("ORD10098", String.valueOf(evtId), "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(nm));
    }

    private VistaRpc.RpcResponse odPtevid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long orId = parseLong(req.arg(0));
        if (orId <= 0 || !store.exists("OR100", String.valueOf(orId))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ptevid = store.piece("OR100", String.valueOf(orId), "0", 17);
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(ptevid));
    }

    private VistaRpc.RpcResponse typExt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long evt = parseLong(req.arg(1));
        if (evt <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // 1 if patient has delayed orders for EVT, 2 if parent/sibling, 0 otherwise
        String orders = store.get("ORD10098", String.valueOf(evt), "1");
        if (orders != null && !orders.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String parent = store.piece("ORD10098", String.valueOf(evt), "0", 12);
        long parentId = parseLong(parent);
        if (parentId > 0) {
            String pOrders = store.get("ORD10098", String.valueOf(parentId), "1");
            if (pOrders != null && !pOrders.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "2");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse wrLsted(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // WRLSTED^OREVNTX1: MNU=$$GET^XPAR(ANENT,"ORWDX WRITE ORDERS EVENT LIST",EVTID,"I")
        // If MNU is empty, no output (null). We cannot resolve XPAR here, so return empty.
        long evtId = parseLong(req.arg(1));
        if (evtId <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        // Without XPAR resolution, MNU is empty -> no lines emitted.
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    private VistaRpc.RpcResponse bldLayot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String control = req.arg(2);
        if ("SKIN TEST".equals(control) || "IMMUNIZATION".equals(control)) {
            // Delegated to ORFSKT / ORFIMM - return empty layout
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    private VistaRpc.RpcResponse orkTrigger(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String mode = req.arg(2);
        List<String> msgs = new ArrayList<>();
        if (parseLong(dfn) < 1) {
            msgs.add("^^^Order Checking Unavailable - invalid patient id");
        }
        if (mode == null || mode.isEmpty()) {
            msgs.add("^^^Order Checking Unavailable - invalid mode/event");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), msgs);
    }

    private VistaRpc.RpcResponse recntNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (parseLong(dfn) < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        // Return most recent completed note date (FM inverse)
        List<String> notes = store.orderIens("TIU8925");
        long latest = 0;
        for (String ien : notes) {
            String status = store.piece("TIU8925", ien, "0", 5);
            if ("COMPLETED".equals(status)) {
                String dt = store.piece("TIU8925", ien, "0", 7);
                long d = parseLong(dt);
                if (d > latest) {
                    latest = d;
                }
            }
        }
        if (latest > 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(9999999L - latest));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse clear(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CLEAR^ORPRF: K ^TMP("ORPRF",$J) ; Q  -- no return value (null output)
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse getFlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flagId = req.arg(1);
        if (flagId == null || flagId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        // Return detailed flag info from temp global - empty in this implementation
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
    }

    private VistaRpc.RpcResponse nullList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(""));
    }

    // ---- helpers ----

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static String lookupB(String global, String name) {
        // Best-effort lookup of "B" cross-reference IEN; not available via store API
        return null;
    }
}