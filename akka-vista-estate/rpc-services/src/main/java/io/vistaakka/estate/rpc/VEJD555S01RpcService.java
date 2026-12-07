package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S01RpcService implements VistaRpcService {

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
                "VEJD AUDIT CHECK",
                "VEJD AUDIT SEARCH",
                "VEJD CPT MODIFIERS LIST",
                "VEJD DDR FINDER",
                "VEJD DDR GET FIELDS FOR FILE",
                "VEJD DDR GET FILE LIST",
                "VEJD DDR GET TEMPLATES",
                "VEJD DDVG CLEANUP",
                "VEJD DDVG CONVERT DATE",
                "VEJD DDVG GET DATA DIC",
                "VEJD DDVG GET PARAMETERS",
                "VEJD HL7 COUNT",
                "VEJD HL7 CT",
                "VEJD HL7 DRAEGER",
                "VEJD HL7 NOW",
                "VEJD HL7 PICK TIME",
                "VEJD HL7 THERADOC",
                "VEJD HL7 TIME",
                "VEJD HL7 VACC",
                "VEJD MOD ROUTINE DISPLAY",
                "VEJD MOD ROUTINE LIST",
                "VEJD PCE VALIDATE",
                "VEJD PCE VISIT LIST",
                "VEJD PCE VISIT RETRIEVE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "VEJD AUDIT CHECK" -> auditCheck(req, store);
            case "VEJD AUDIT SEARCH" -> auditSearch(req, store);
            case "VEJD CPT MODIFIERS LIST" -> cptModifiers(req, store);
            case "VEJD DDR FINDER" -> ddrFinder(req, store);
            case "VEJD DDR GET FIELDS FOR FILE" -> ddrGetFields(req, store);
            case "VEJD DDR GET FILE LIST" -> ddrGetFileList(req, store);
            case "VEJD DDR GET TEMPLATES" -> ddrGetTemplates(req, store);
            case "VEJD DDVG CLEANUP" -> ddvgCleanup(req, store);
            case "VEJD DDVG CONVERT DATE" -> ddvgConvertDate(req, store);
            case "VEJD DDVG GET DATA DIC" -> ddvgGetDataDic(req, store);
            case "VEJD DDVG GET PARAMETERS" -> ddvgGetParameters(req, store);
            case "VEJD HL7 COUNT" -> hl7Count(req, store);
            case "VEJD HL7 CT" -> hl7Ct(req, store);
            case "VEJD HL7 DRAEGER" -> hl7Draeger(req, store);
            case "VEJD HL7 NOW" -> hl7Now(req, store);
            case "VEJD HL7 PICK TIME" -> hl7PickTime(req, store);
            case "VEJD HL7 THERADOC" -> hl7Theradoc(req, store);
            case "VEJD HL7 TIME" -> hl7Time(req, store);
            case "VEJD HL7 VACC" -> hl7Vacc(req, store);
            case "VEJD MOD ROUTINE DISPLAY" -> modRoutineDisplay(req, store);
            case "VEJD MOD ROUTINE LIST" -> modRoutineList(req, store);
            case "VEJD PCE VALIDATE" -> pceValidate(req, store);
            case "VEJD PCE VISIT LIST" -> pceVisitList(req, store);
            case "VEJD PCE VISIT RETRIEVE" -> pceVisitRetrieve(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse auditCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^N");
        }
        String audit = store.piece("DIC4", file, field, 1);
        String x = audit == null || audit.isEmpty() ? "N" : audit.substring(0, 1);
        if (x.isEmpty()) {
            x = "N";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + x);
    }

    private VistaRpc.RpcResponse auditSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String fields = req.arg(1);
        if (fields.isEmpty()) {
            fields = "*";
        }
        String begdat = req.arg(2);
        String enddat = req.arg(3);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        int count = 0;
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!begdat.isEmpty() && dt.compareTo(begdat) < 0) {
                continue;
            }
            if (!enddat.isEmpty() && dt.compareTo(enddat) > 0) {
                continue;
            }
            count++;
            lines.add(ien);
        }
        List<String> out = new ArrayList<>();
        out.add(String.valueOf(count));
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cptModifiers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cptifn = req.arg(0);
        if (cptifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID INPUT");
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String p5 = VistaGlobalStore.pieceOf(node, "^", 5);
            if (p5.isEmpty()) {
                String p12 = VistaGlobalStore.pieceOf(node, "^", 1) + "-" + VistaGlobalStore.pieceOf(node, "^", 2);
                lines.add(p12);
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MODIFIERS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrFinder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String number = req.arg(3);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^0^0"));
        }
        int requested = number.isEmpty() ? Integer.MAX_VALUE : parseIntSafe(number, Integer.MAX_VALUE);
        List<String> lines = new ArrayList<>();
        List<String> iensList = iens.isEmpty() ? store.orderIens("DIC4") : List.of(iens);
        int found = 0;
        for (String ien : iensList) {
            if (found >= requested) {
                break;
            }
            if (!store.exists("DIC4", ien)) {
                continue;
            }
            StringBuilder sb = new StringBuilder(ien);
            if (!field.isEmpty()) {
                String[] parts = field.split("[;^]");
                for (String f : parts) {
                    if (f.isEmpty()) {
                        continue;
                    }
                    String val = store.get("DIC4", ien, f);
                    sb.append('^').append(val == null ? "" : val);
                }
            }
            lines.add(sb.toString());
            found++;
        }
        String more = found >= requested ? "1" : "0";
        List<String> out = new ArrayList<>();
        out.add(found + "^" + requested + "^" + more);
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ddrGetFields(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            lines.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrGetFileList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!name.isEmpty()) {
                lines.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrGetTemplates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String p4 = VistaGlobalStore.pieceOf(node, "^", 4);
            if (p4.equals(file)) {
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                lines.add("P^" + ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddvgCleanup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddvgConvertDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String extdate = req.arg(0);
        if (extdate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String fm = VistaGlobalStore.formatFmDate(extdate);
        return VistaRpc.RpcResponse.single(req.rpcName(), fm == null ? "" : fm);
    }

    private VistaRpc.RpcResponse ddvgGetDataDic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filenum = req.arg(0);
        if (filenum.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            lines.add("[" + name + "]");
            lines.add("NUMBER=" + ien);
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddvgGetParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpccall = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("[PARAMETERS]");
        if (rpccall.isEmpty()) {
            lines.add("PARAMETER1=ERROR IN LOOKUP");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> matches = store.searchByNamePrefix("DIC4", rpccall, 1);
        if (matches.isEmpty()) {
            lines.add("PARAMETER1=ERROR IN LOOKUP");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String ien = matches.get(0);
        String tag = store.piece("DIC4", ien, "0", 2);
        String routine = store.piece("DIC4", ien, "0", 3);
        lines.add("PARAMETER1=" + (tag == null ? "" : tag));
        lines.add("PARAMETER2=" + (routine == null ? "" : routine));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hl7Count(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String countArg = req.arg(0);
        int count = parseIntSafe(countArg, 0);
        List<String> lines = new ArrayList<>();
        lines.add("HL7 COUNT LOOKBACK = 0");
        lines.add("~");
        if (count < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        Map<String, Integer> types = new TreeMap<>();
        List<String> iens = store.orderIens("DIC4");
        int total = 0;
        for (int i = iens.size() - 1; i >= 0 && total < count; i--) {
            String ien = iens.get(i);
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String cls = VistaGlobalStore.pieceOf(node, "^", 2);
            if (cls.isEmpty() || "0".equals(cls)) {
                cls = VistaGlobalStore.pieceOf(node, "^", 3);
            }
            types.merge(cls, 1, Integer::sum);
            total++;
        }
        for (Map.Entry<String, Integer> e : types.entrySet()) {
            lines.add(e.getValue() + "^" + e.getKey());
        }
        lines.set(0, "     HL7 COUNT LOOKBACK   =  " + total);
        lines.add("~");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hl7Ct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ct = store.get("DIC4", "0", "0");
        String val = ct == null ? "" : VistaGlobalStore.pieceOf(ct, "^", 4);
        if (val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse hl7Draeger(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("Draeger setup files: ");
        lines.add("");
        lines.add("Protocols:");
        lines.add("HL7 Applications");
        lines.add("HL LOGICAL LINKS");
        lines.add("~");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hl7Now(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String now = VistaGlobalStore.formatFmDate(java.time.LocalDateTime.now().toString());
        return VistaRpc.RpcResponse.single(req.rpcName(), now == null ? "" : now);
    }

    private VistaRpc.RpcResponse hl7PickTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String min = req.arg(0);
        String sdtm = req.arg(1);
        return hl7TimeLookback(req, store, min, sdtm);
    }

    private VistaRpc.RpcResponse hl7Theradoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("TheraDoc setup files: ");
        lines.add("");
        lines.add("Protocols:");
        lines.add("HL7 Applications");
        lines.add("HL LOGICAL LINKS");
        lines.add("~");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hl7Time(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String min = req.arg(0);
        return hl7TimeLookback(req, store, min, "");
    }

    private VistaRpc.RpcResponse hl7TimeLookback(VistaRpc.RpcRequest req, VistaGlobalStore store, String min, String sdtm) {
        int minutes = parseIntSafe(min, 0);
        List<String> lines = new ArrayList<>();
        Map<String, Integer> types = new TreeMap<>();
        List<String> iens = store.orderIens("DIC4");
        int total = 0;
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String cls = VistaGlobalStore.pieceOf(node, "^", 2);
            if (cls.isEmpty() || "0".equals(cls)) {
                cls = VistaGlobalStore.pieceOf(node, "^", 3);
            }
            types.merge(cls, 1, Integer::sum);
            total++;
        }
        for (Map.Entry<String, Integer> e : types.entrySet()) {
            lines.add(e.getValue() + "^" + e.getKey());
        }
        lines.add("~");
        lines.add(0, "HL7 " + minutes + " minute Lookback    =  " + total);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hl7Vacc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<<MedRec Site Parameters: ");
        lines.add("NAME:                    " + safe(store.get("DIC4", "1", "0")));
        lines.add("FILE:                    " + safe(store.piece("DIC4", "1", "0", 1)));
        lines.add("LAST INDEX:              " + safe(store.piece("DIC4", "1", "0", 2)));
        lines.add("LOOK-BACK DAYS:          " + safe(store.piece("DIC4", "1", "0", 3)));
        lines.add("Observation Treating Specialties found: ");
        lines.add("");
        lines.add("<<Protocols:");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse modRoutineDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rou = req.arg(0);
        if (rou.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No routine name received");
        }
        List<String> lines = new ArrayList<>();
        lines.add("  " + rou + "  ");
        String l2 = store.get("DIC4", rou, "1");
        if (l2 == null || l2.isEmpty()) {
            lines.add("The patch list from the second line of your routine is");
            lines.add("   ");
            lines.add("That patch list does not exist my files");
            lines.add("Changes WILL NOT be made to the routine " + rou);
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse modRoutineList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String rou = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!rou.isEmpty()) {
                lines.add(rou);
            }
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No routines found matching second lines");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pceValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String visit = req.arg(0);
        if (visit.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^VISIT MUST BE SPECIFIED");
        }
        String enc = store.get("SC", visit, "0");
        if (enc == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO ENCOUNTER FOR THIS VISIT");
        }
        String xmt = VistaGlobalStore.pieceOf(enc, "^", 6);
        if (xmt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO XMIT RECORD FOR VISIT: " + visit);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^");
    }

    private VistaRpc.RpcResponse pceVisitList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("SC");
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            if (node == null) {
                continue;
            }
            String child = VistaGlobalStore.pieceOf(node, "^", 12);
            if (!child.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
        }
        if (lines.isEmpty() && !data.isEmpty()) {
            lines.add("-1^NO VISITS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pceVisitRetrieve(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^MISSING IFN"));
        }
        if (!store.exists("SC", ifn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^NO ENTRY FOUND IN VISIT FILE"));
        }
        String node = store.get("SC", ifn, "0");
        List<String> lines = new ArrayList<>();
        String p7 = VistaGlobalStore.pieceOf(node, "^", 7);
        String p18 = VistaGlobalStore.pieceOf(node, "^", 18);
        String p22 = VistaGlobalStore.pieceOf(node, "^", 22);
        lines.add(p7 + "^" + p18 + "^" + p22);
        lines.add("~^0^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}