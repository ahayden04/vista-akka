package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIV568S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIV";
    }

    @Override
    public int packageIen() {
        return 568;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIV PATIENT INSURANCE DATA",
                "DSIV POLL PRODUCTIVITY",
                "DSIV POLL REPORT",
                "DSIV POLLED DATA",
                "DSIV PRODUCTIVITY REPORT",
                "DSIV REPORT DATA",
                "DSIV REPORT QUEUE",
                "DSIV USER DEF DIV",
                "DSIV VALIDATE VI INDEX TERMS",
                "DSIV XPD LAST INSTALL",
                "DSIV XPD VERSION",
                "DSIV DDR LISTER",
                "DSIV FM FIND",
                "DSIV FM LIST",
                "DSIV ACCEPT BUFFER ENTRY",
                "DSIV FIND ENTRIES",
                "DSIV ONE LOC APPOINTMENTS",
                "DSIV ONE LOC APPTS",
                "DSIV ACTIVE USER LIST",
                "DSIV ADD BUFFER ENTRY",
                "DSIV ADD VIEWING AUDIT",
                "DSIV DDR DELETE ENTRY",
                "DSIV DDR UPDATE FILE",
                "DSIV DDR UPDATE SUBFILE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "DSIV PATIENT INSURANCE DATA" -> patientInsurance(req, store);
            case "DSIV POLL PRODUCTIVITY" -> pollProductivity(req, store);
            case "DSIV POLL REPORT" -> pollReport(req, store);
            case "DSIV POLLED DATA" -> polledData(req, store);
            case "DSIV PRODUCTIVITY REPORT" -> productivityReport(req, store);
            case "DSIV REPORT DATA" -> reportData(req, store);
            case "DSIV REPORT QUEUE" -> reportQueue(req, store);
            case "DSIV USER DEF DIV" -> userDefDiv(req, store);
            case "DSIV VALIDATE VI INDEX TERMS" -> validateViIndex(req, store);
            case "DSIV XPD LAST INSTALL" -> xpdLastInstall(req, store);
            case "DSIV XPD VERSION" -> xpdVersion(req, store);
            case "DSIV DDR LISTER" -> ddrLister(req, store);
            case "DSIV FM FIND" -> fmFind(req, store);
            case "DSIV FM LIST" -> fmList(req, store);
            case "DSIV ACCEPT BUFFER ENTRY" -> acceptBuffer(req, store);
            case "DSIV FIND ENTRIES" -> findEntries(req, store);
            case "DSIV ONE LOC APPOINTMENTS" -> oneLocAppts(req, store);
            case "DSIV ONE LOC APPTS" -> oneLocAppts(req, store);
            case "DSIV ACTIVE USER LIST" -> activeUserList(req, store);
            case "DSIV ADD BUFFER ENTRY" -> addBuffer(req, store);
            case "DSIV ADD VIEWING AUDIT" -> addViewingAudit(req, store);
            case "DSIV DDR DELETE ENTRY" -> ddrDelete(req, store);
            case "DSIV DDR UPDATE FILE" -> ddrUpdateFile(req, store);
            case "DSIV DDR UPDATE SUBFILE" -> ddrUpdateSubfile(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse patientInsurance(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient ID Required");
        }
        String flds = req.arg(3);
        if (flds.isEmpty()) {
            flds = "1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17";
        }
        List<String> out = new ArrayList<>();
        String ins = store.get("DPT", dfn, "INS");
        if (ins == null || ins.isEmpty()) {
            out.add("0^No data found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int i = 0;
        for (String piece : ins.split("\\^")) {
            i++;
            out.add(i + "," + flds + "^" + piece);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pollProductivity(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        if (handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Handle"));
        }
        String head = store.get("XTV898951", handle, "1");
        if (head == null || head.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^List not found"));
        }
        if (!VistaGlobalStore.pieceOf(head, "^", 3).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Request was cancelled"));
        }
        if (!VistaGlobalStore.pieceOf(head, "^", 4).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Error in background"));
        }
        if (VistaGlobalStore.pieceOf(head, "^", 2).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Results not ready"));
        }
        List<String> out = new ArrayList<>();
        out.add("$START$" + VistaGlobalStore.pieceOf(head, "^", 5) + "^" + VistaGlobalStore.pieceOf(head, "^", 6));
        int nums = parseInt(req.arg(1), 999);
        for (String ien : store.orderIens("XTV898951")) {
            if (out.size() >= nums) {
                break;
            }
            String row = store.get("XTV898951", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(row);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pollReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        if (handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Handle"));
        }
        String head = store.get("XTV898951", handle, "1");
        if (head == null || head.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^List not found"));
        }
        if (!VistaGlobalStore.pieceOf(head, "^", 3).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Request was cancelled"));
        }
        if (!VistaGlobalStore.pieceOf(head, "^", 4).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Error in background"));
        }
        if (VistaGlobalStore.pieceOf(head, "^", 2).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^Results not ready^" + VistaGlobalStore.pieceOf(head, "^", 8)));
        }
        List<String> out = new ArrayList<>();
        out.add("$START$" + VistaGlobalStore.pieceOf(head, "^", 5) + "^" + VistaGlobalStore.pieceOf(head, "^", 6));
        int nums = parseInt(req.arg(1), 999);
        for (String ien : store.orderIens("XTV898951")) {
            if (out.size() >= nums) {
                break;
            }
            String row = store.get("XTV898951", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(row);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse polledData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        if (handle.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Handle"));
        }
        String head = store.get("XTV898951", handle, "1");
        if (head == null || head.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^List not found"));
        }
        if (!VistaGlobalStore.pieceOf(head, "^", 4).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in background^" + VistaGlobalStore.pieceOf(head, "^", 4)));
        }
        if (VistaGlobalStore.pieceOf(head, "^", 2).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^Results not ready^" + VistaGlobalStore.pieceOf(head, "^", 8)));
        }
        int nums = parseInt(req.arg(1), 999);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("XTV898951")) {
            if (out.size() >= nums) {
                break;
            }
            String row = store.get("XTV898951", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(row);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse productivityReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String rpt = req.arg(2);
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Start Date");
        }
        if (edt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing End Date");
        }
        if (parseDouble(sdt) > parseDouble(edt) + 0.9) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Start Date after End Date");
        }
        if (rpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Report Type Missing");
        }
        if (!",C,U,CU,UC,".contains("," + rpt + ",")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Report Type (C,U,CU,UC allowed)");
        }
        String handle = req.arg(3);
        if (handle.isEmpty()) {
            handle = req.duz() + "~" + System.currentTimeMillis() % 10000;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), handle);
    }

    private VistaRpc.RpcResponse reportData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String index = req.arg(2);
        String fields = req.arg(3);
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing START date"));
        }
        if (edt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing END date"));
        }
        if (index.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing INDEX"));
        }
        if (!"CDEFH".contains(index)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid INDEX"));
        }
        if (fields.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing FIELDS to retrieve"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("ORD10143")) {
            String row = store.get("ORD10143", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(ien + "^" + row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No data found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reportQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String handle = req.arg(0);
        String rpt = req.arg(1);
        String sdt = req.arg(2);
        String edt = req.arg(3);
        String index = req.arg(4);
        String fields = req.arg(5);
        if (sdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing START date");
        }
        if (edt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing END date");
        }
        if (index.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing INDEX");
        }
        if (!"CDEFH".contains(index)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid INDEX");
        }
        if (fields.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing FIELDS to retrieve");
        }
        if (rpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing REPORT field");
        }
        if (handle.isEmpty()) {
            handle = req.duz() + "~" + System.currentTimeMillis() % 10000;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), handle);
    }

    private VistaRpc.RpcResponse userDefDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // DIV^DSIVDUZ -> DIV^DSIVDUZ1 -> DIV4^XUSER
        // Return default division for user: p1^p2^p3
        //   p1 = pointer to file 4, p2 = institution name, p3 = station number
        String duz = req.arg(0);
        String site = req.arg(1);
        if (duz == null || duz.isEmpty()) {
            duz = req.duz();
        }
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No default division");
        }
        boolean siteFlag = site != null && !site.isEmpty();

        // DIV4^XUSER: gather divisions from file 200 DIVISION multiple (200.02).
        // DSIVX(I) = "" for non-default, = I for default.
        List<String> divIens = new ArrayList<>();
        java.util.Map<String, Boolean> divIsDefault = new java.util.LinkedHashMap<>();

        // Primary: sub-file 200.02 via getSubEntries on "DIV" node
        List<String> subEntries = store.getSubEntries("VA200", duz, "DIV");
        if (subEntries != null && !subEntries.isEmpty()) {
            for (String sub : subEntries) {
                String zero = store.getSub("VA200", duz, "DIV", sub);
                if (zero == null) {
                    continue;
                }
                String divPtr = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (divPtr.isEmpty()) {
                    continue;
                }
                String defFlag = VistaGlobalStore.pieceOf(zero, "^", 2);
                divIens.add(divPtr);
                divIsDefault.put(divPtr, "1".equals(defFlag) || "Y".equalsIgnoreCase(defFlag));
            }
        }

        // Fallback: some stores keep the DIV multiple as a single node "DIV" with
        // semicolon-separated entries "divIen;flag^divIen;flag^..."
        if (divIens.isEmpty()) {
            String divMultiple = store.get("VA200", duz, "DIV");
            if (divMultiple != null && !divMultiple.isEmpty()) {
                for (String entry : divMultiple.split("\\^")) {
                    if (entry.isEmpty()) {
                        continue;
                    }
                    String divPtr = VistaGlobalStore.pieceOf(entry, ";", 1);
                    String defFlag = VistaGlobalStore.pieceOf(entry, ";", 2);
                    if (divPtr.isEmpty()) {
                        continue;
                    }
                    divIens.add(divPtr);
                    divIsDefault.put(divPtr, "1".equals(defFlag) || "Y".equalsIgnoreCase(defFlag));
                }
            }
        }

        // DIV^DSIVDUZ1 logic:
        //   X = DIV4 result (1 if any divisions, 0 if none)
        //   If no divisions and no SITE -> ERR(8)
        //   If no divisions and SITE -> SITE^VASITE
        //   Count non-default entries (A) and find default (X)
        //   Y = default if found, else if A=1 and X (single non-default) use it, else 0
        //   If Y -> Y_U_NS^XUAF4(Y)
        //   If SITE -> SITE^VASITE
        //   Else ERR(9)
        if (divIens.isEmpty()) {
            if (!siteFlag) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No default division");
            }
            return siteInfo(store, req.rpcName());
        }

        // Count non-default entries and find the default
        int nonDefaultCount = 0;
        String defaultDiv = null;
        String singleNonDefault = null;
        for (String divIen : divIens) {
            boolean isDefault = Boolean.TRUE.equals(divIsDefault.get(divIen));
            if (isDefault) {
                if (defaultDiv == null) {
                    defaultDiv = divIen;
                }
            } else {
                nonDefaultCount++;
                if (singleNonDefault == null) {
                    singleNonDefault = divIen;
                }
            }
        }

        String chosen;
        if (defaultDiv != null) {
            chosen = defaultDiv;
        } else if (nonDefaultCount == 1 && singleNonDefault != null) {
            chosen = singleNonDefault;
        } else {
            chosen = null;
        }

        if (chosen != null) {
            return institutionInfo(store, req.rpcName(), chosen);
        }

        if (siteFlag) {
            return siteInfo(store, req.rpcName());
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No default division");
    }

    // NS^XUAF4: return institution name and station number for a file 4 IEN.
    private VistaRpc.RpcResponse institutionInfo(VistaGlobalStore store, String rpc, String divIen) {
        String zero = store.get("DIC4", divIen, "0");
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        String station = store.get("DIC4", divIen, "99");
        if (station == null) {
            station = "";
        }
        return VistaRpc.RpcResponse.single(rpc, divIen + "^" + name + "^" + station);
    }

    // SITE^VASITE: return the current site's division info from file 4.
    private VistaRpc.RpcResponse siteInfo(VistaGlobalStore store, String rpc) {
        // VASITE returns the site's division IEN, name, and station number.
        // The site division is typically stored in ^DIC(4,"B",...) or via the
        // site parameter. Fall back to the first institution in file 4.
        String siteIen = store.get("XTV89895", "1", "SITE");
        if (siteIen == null || siteIen.isEmpty()) {
            siteIen = store.get("XTV89895", "SITE", "1");
        }
        if (siteIen == null || siteIen.isEmpty()) {
            // Fall back to first institution
            List<String> iens = store.orderIens("DIC4");
            if (iens != null && !iens.isEmpty()) {
                siteIen = iens.get(0);
            }
        }
        if (siteIen == null || siteIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No default division");
        }
        return institutionInfo(store, rpc, siteIen);
    }

    private VistaRpc.RpcResponse validateViIndex(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(1);
        String spec = req.arg(2);
        String proc = req.arg(0);
        if (type.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Type is Required.");
        }
        String typeIen = store.get("MAG2005", type, "B");
        if (typeIen == null || typeIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Type.");
        }
        if ("I".equals(VistaGlobalStore.pieceOf(store.get("MAG2005", typeIen, "0"), "^", 3))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Type is Inactive.");
        }
        if (!spec.isEmpty()) {
            String specIen = store.get("MAG20061", spec, "B");
            if (specIen == null || specIen.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Specialty/SubSpecialty.");
            }
        }
        if (!proc.isEmpty()) {
            String procIen = store.get("MAG20061", proc, "B");
            if (procIen == null || procIen.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Procedure/Event.");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Okay");
    }

    private VistaRpc.RpcResponse xpdLastInstall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkg = req.arg(0);
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No KIDS INSTALL name received");
        }
        String ien = store.get("XTV898951", pkg, "LAST");
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien);
    }

    private VistaRpc.RpcResponse xpdVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkg = req.arg(0);
        if (pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String ver = store.get("DIC4", pkg, "VERSION");
        if (ver == null || ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ver);
    }

    private VistaRpc.RpcResponse ddrLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^File required"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), new ArrayList<>());
    }

    private VistaRpc.RpcResponse fmFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("", ""));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String row = store.get("DIC4", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(ien + "^" + row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fmList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("", ""));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String row = store.get("DIC4", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(ien + "^" + row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse acceptBuffer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bufda = req.arg(0);
        String dfn = req.arg(1);
        if (bufda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Buffer IEN required");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN required");
        }
        if (!store.exists("SC", bufda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Buffer entry not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse findEntries(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient IEN required"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String row = store.get("SC", ien, "0");
            if (row != null && dfn.equals(VistaGlobalStore.pieceOf(row, "^", 5))) {
                out.add(ien + "^" + row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No entries found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse oneLocAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Location IEN required"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String row = store.get("SD40961", ien, "0");
            if (row != null && loc.equals(VistaGlobalStore.pieceOf(row, "^", 1))) {
                out.add(row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No appointments found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse activeUserList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = val.isEmpty()
                ? store.orderIens("VA200")
                : store.searchByNamePrefix("VA200", val, 100);
        for (String ien : iens) {
            String row = store.get("VA200", ien, "0");
            if (row != null && !row.isEmpty()) {
                out.add(ien + "^" + row);
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No users found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse addBuffer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        String insco = req.arg(2);
        String data = req.arg(3);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN required");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Nothing to file");
        }
        if (type.isEmpty()) {
            type = "X";
        }
        if ("X".equals(type) && insco.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Insurance company name required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Buffer entry added");
    }

    private VistaRpc.RpcResponse addViewingAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String loc = req.arg(1);
        String apdt = req.arg(2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no patient");
        }
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no location");
        }
        if (apdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^no appt date");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Audit entry added");
    }

    private VistaRpc.RpcResponse ddrDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^File required");
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^IENS required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddrUpdateFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String data = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File required");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^New Entry Number");
    }

    private VistaRpc.RpcResponse ddrUpdateSubfile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String data = req.arg(2);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File required");
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^IENS required");
        }
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data received");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^New Entry Number");
    }

    private static int parseInt(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static double parseDouble(String s) {
        if (s == null || s.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
}