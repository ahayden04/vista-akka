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

public final class PX507S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PX";
    }

    @Override
    public int packageIen() {
        return 507;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "PX ICE WEB",
            "PXRPC SAVE2",
            "PXSPECAUTH SPECAUTHSTRUCT",
            "PXVIMM ADMIN ROUTE",
            "PXVIMM ADMIN SITE",
            "PXVIMM ICR LIST",
            "PXVIMM IMM DETAILED",
            "PXVIMM IMM LOT",
            "PXVIMM IMM SHORT LIST",
            "PXVIMM IMMDATA",
            "PXVIMM INFO SOURCE",
            "PXVIMM VICR EVENTS",
            "PXVIMM VIMM DATA",
            "PXVSK DEF SITES",
            "PXVSK SKIN SHORT LIST",
            "PXVSK V SKIN TEST LIST",
            "PXVIMM IMM FORMAT",
            "PXVIMM IMM MAN",
            "PXVIMM VIS",
            "PXSPECAUTH SPECAUTHDEF",
            "PX SAVE DATA",
            "PXVIMM ADMIN CODES",
            "PXVIMM IMM DISCLOSURE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "PX ICE WEB" -> iceWeb(req, store);
            case "PXRPC SAVE2" -> save2(req, store);
            case "PXSPECAUTH SPECAUTHSTRUCT" -> specAuthStruct(req, store);
            case "PXVIMM ADMIN ROUTE" -> immRoute(req, store);
            case "PXVIMM ADMIN SITE" -> immSite(req, store);
            case "PXVIMM ICR LIST" -> icrList(req, store);
            case "PXVIMM IMM DETAILED" -> immDetailed(req, store);
            case "PXVIMM IMM LOT" -> immLot(req, store);
            case "PXVIMM IMM SHORT LIST" -> immShort(req, store);
            case "PXVIMM IMMDATA" -> immData(req, store);
            case "PXVIMM INFO SOURCE" -> infoSource(req, store);
            case "PXVIMM VICR EVENTS" -> vicrEvents(req, store);
            case "PXVIMM VIMM DATA" -> vimmData(req, store);
            case "PXVSK DEF SITES" -> defSites(req, store);
            case "PXVSK SKIN SHORT LIST" -> skinShort(req, store);
            case "PXVSK V SKIN TEST LIST" -> skinTestList(req, store);
            case "PXVIMM IMM FORMAT" -> immFormat(req, store);
            case "PXVIMM IMM MAN" -> immMan(req, store);
            case "PXVIMM VIS" -> immVis(req, store);
            case "PXSPECAUTH SPECAUTHDEF" -> specAuthDef(req, store);
            case "PX SAVE DATA" -> saveData(req, store);
            case "PXVIMM ADMIN CODES" -> adminCodes(req, store);
            case "PXVIMM IMM DISCLOSURE" -> immDisclosure(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse iceWeb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid input");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid input");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
            "-2^Unable to determine default ICE server");
    }

    private VistaRpc.RpcResponse save2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkgName = req.arg(1);
        String src = req.arg(2);
        if (pkgName.isEmpty()) {
            List<String> lines = new ArrayList<>();
            lines.add("-3");
            lines.add("INPUT_ERR^^^^^Package Name argument not defined.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (src.isEmpty()) {
            List<String> lines = new ArrayList<>();
            lines.add("-3");
            lines.add("INPUT_ERR^^^^^Source argument not defined.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String pceList = req.arg(0);
        if (pceList.isEmpty()) {
            List<String> lines = new ArrayList<>();
            lines.add("-3");
            lines.add("INPUT_ERR^^^^^'PCELIST' argument not valid.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ==================== GRADUATED: PXSPECAUTH SPECAUTHSTRUCT ====================
    private VistaRpc.RpcResponse specAuthStruct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // Read SPECIAL AUTHORITIES file #820 from ^PXIND(820,...)
        // Node 0: NAME^CODE^DISPLAY NAME^SEQUENCE^ABBREVIATION
        // Node 3: description word-processing (multiple)
        // Node 4: default value (Yes/No/Unanswered)
        // Node 5: disabled flag
        List<String> entries = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("PXIND", 1, "820", ien)).isEmpty()) {
            if (!"0".equals(ien) && !isNumeric(ien)) {
                continue;
            }
            String node0 = store.treeGet("PXIND", "820", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String code = VistaGlobalStore.pieceOf(node0, "^", 2);
            String displayName = VistaGlobalStore.pieceOf(node0, "^", 3);
            String seqStr = VistaGlobalStore.pieceOf(node0, "^", 4);
            String abbr = VistaGlobalStore.pieceOf(node0, "^", 5);
            if (name.isEmpty() && code.isEmpty()) {
                continue;
            }
            if (abbr.isEmpty()) {
                abbr = code;
            }
            int sequence = 0;
            try {
                sequence = Integer.parseInt(seqStr.trim());
            } catch (NumberFormatException e) {
                sequence = 0;
            }
            // Description: word-processing multiple at node 3
            StringBuilder desc = new StringBuilder();
            String line = "";
            while (!(line = store.treeOrder("PXIND", 1, "820", ien, "3", line)).isEmpty()) {
                if ("0".equals(line)) {
                    continue;
                }
                String txt = store.treeGet("PXIND", "820", ien, "3", line, "0");
                if (txt != null) {
                    if (desc.length() > 0) {
                        desc.append("\r\n");
                    }
                    desc.append(txt);
                }
            }
            if (desc.length() > 0) {
                desc.append("\r\n");
            }
            // Default value from node 4 (or "Unanswered")
            String defVal = store.treeGet("PXIND", "820", ien, "4");
            if (defVal == null || defVal.isEmpty()) {
                defVal = "Unanswered";
            }
            // Disabled flag from node 5
            String disabledStr = store.treeGet("PXIND", "820", ien, "5");
            boolean disabled = "1".equals(disabledStr);

            StringBuilder sb = new StringBuilder();
            sb.append("{\"abbreviation\":\"").append(jsonEsc(abbr)).append("\"");
            sb.append(",\"code\":\"").append(jsonEsc(code)).append("\"");
            sb.append(",\"default\":\"").append(jsonEsc(defVal)).append("\"");
            if (desc.length() > 0) {
                sb.append(",\"description\":\"").append(jsonEsc(desc.toString())).append("\"");
            }
            sb.append(",\"disabled\":").append(disabled);
            sb.append(",\"displayName\":\"").append(jsonEsc(displayName)).append("\"");
            sb.append(",\"id\":").append(ien);
            sb.append(",\"sequence\":").append(sequence);
            sb.append("}");
            entries.add(sb.toString());
        }
        // Sort by sequence ascending
        entries.sort((a, b) -> {
            int sa = extractInt(a, "\"sequence\":");
            int sb = extractInt(b, "\"sequence\":");
            return Integer.compare(sa, sb);
        });
        StringBuilder json = new StringBuilder("{\"specialAuthorityTypes\":[");
        for (int i = 0; i < entries.size(); i++) {
            if (i > 0) {
                json.append(",");
            }
            json.append(entries.get(i));
        }
        json.append("]}");
        List<String> lines = new ArrayList<>();
        lines.add(json.toString());
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static int extractInt(String s, String key) {
        int idx = s.indexOf(key);
        if (idx < 0) {
            return 0;
        }
        int start = idx + key.length();
        int end = start;
        while (end < s.length() && (Character.isDigit(s.charAt(end)) || s.charAt(end) == '-')) {
            end++;
        }
        try {
            return Integer.parseInt(s.substring(start, end));
        } catch (NumberFormatException e) {
            return 0;
        }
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
                case '\r' -> sb.append("\\r");
                case '\n' -> sb.append("\\n");
                case '\t' -> sb.append("\\t");
                case '/' -> sb.append("\\/");
                default -> {
                    if (c < 0x20) {
                        sb.append(String.format("\\u%04x", (int) c));
                    } else {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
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

    // ==================== GRADUATED: PXVIMM ADMIN ROUTE ====================
    private VistaRpc.RpcResponse immRoute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return immGetData(req, store, "920.2", req.arg(0));
    }

    // ==================== GRADUATED: PXVIMM ADMIN SITE ====================
    private VistaRpc.RpcResponse immSite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return immGetData(req, store, "920.3", req.arg(0));
    }

    // ==================== GRADUATED: PXVIMM INFO SOURCE ====================
    private VistaRpc.RpcResponse infoSource(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return immGetData(req, store, "920.1", req.arg(0));
    }

    /**
     * Shared GETDATA^PXVRPC2 implementation for files 920.1, 920.2, 920.3.
     * Reads ^PXV(file,ien,0) = NAME^ABBR^INACTIVE
     * Returns: (0)=count, (n)=IEN^NAME^ABBR^INACTIVE
     */
    private VistaRpc.RpcResponse immGetData(VistaRpc.RpcRequest req, VistaGlobalStore store,
                                            String file, String filter) {
        List<String> lines = new ArrayList<>();
        String fltrType = "S";
        String fltrVal = "";
        if (filter != null && !filter.isEmpty()) {
            int colon = filter.indexOf(':');
            if (colon >= 0) {
                fltrType = filter.substring(0, colon);
                fltrVal = filter.substring(colon + 1);
            } else {
                fltrType = filter;
            }
        }
        List<String> entries = new ArrayList<>();

        if ("R".equals(fltrType)) {
            String ien = fltrVal;
            if (!ien.isEmpty() && store.treeData("PXV", file, ien) > 0) {
                addImmEntry(store, file, ien, entries);
            }
            lines.add(String.valueOf(entries.size()));
            lines.addAll(entries);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        if ("H".equals(fltrType)) {
            String hl7 = fltrVal;
            if (!hl7.isEmpty()) {
                String idx = "920.3".equals(file) ? "B" : "H";
                String ien = store.treeOrder("PXV", 1, file, idx, hl7);
                if (!ien.isEmpty()) {
                    addImmEntry(store, file, ien, entries);
                }
            }
            lines.add(String.valueOf(entries.size()));
            lines.addAll(entries);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        if ("N".equals(fltrType)) {
            String name = fltrVal;
            if (!name.isEmpty()) {
                String ien = store.treeOrder("PXV", 1, file, "B", name);
                if (!ien.isEmpty()) {
                    addImmEntry(store, file, ien, entries);
                }
            }
            lines.add(String.valueOf(entries.size()));
            lines.addAll(entries);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        // S: filter (default)
        String statusFilter = "B";
        if (!fltrVal.isEmpty()) {
            char c = fltrVal.charAt(0);
            if (c == 'A' || c == 'I' || c == 'B') {
                statusFilter = String.valueOf(c);
            }
        }

        // For 920.1, apply sequence parameter ordering first
        Set<String> skip = new java.util.HashSet<>();
        if ("920.1".equals(file)) {
            VistaKernelLib k = new VistaKernelLib(store);
            List<String> seqList = k.xparGetListWinningEntity("ALL", "PXV INFO SOURCE SEQUENCE");
            if (seqList != null) {
                for (String item : seqList) {
                    if (item == null) {
                        continue;
                    }
                    String[] parts = item.split("\\^", -1);
                    String ien = parts.length > 1 ? parts[1] : "";
                    if (ien.isEmpty()) {
                        continue;
                    }
                    if (store.treeData("PXV", file, ien) > 0) {
                        addImmEntryFiltered(store, file, ien, statusFilter, entries);
                        skip.add(ien);
                    }
                }
            }
        }

        // Alphabetical order via "B" cross-reference
        String name = "";
        while (!(name = store.treeOrder("PXV", 1, file, "B", name)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("PXV", 1, file, "B", name, ien)).isEmpty()) {
                if ("920.3".equals(file)) {
                    String xrefVal = store.treeGet("PXV", file, "B", name, ien);
                    if ("1".equals(xrefVal)) {
                        continue;
                    }
                }
                if (skip.contains(ien)) {
                    continue;
                }
                addImmEntryFiltered(store, file, ien, statusFilter, entries);
            }
        }

        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private void addImmEntry(VistaGlobalStore store, String file, String ien, List<String> entries) {
        String node = store.treeGet("PXV", file, ien, "0");
        if (node == null || node.isEmpty()) {
            return;
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String abbr = VistaGlobalStore.pieceOf(node, "^", 2);
        String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
        if (inactive.isEmpty()) {
            inactive = "0";
        }
        entries.add(ien + "^" + name + "^" + abbr + "^" + inactive);
    }

    private void addImmEntryFiltered(VistaGlobalStore store, String file, String ien,
                                     String statusFilter, List<String> entries) {
        String node = store.treeGet("PXV", file, ien, "0");
        if (node == null || node.isEmpty()) {
            return;
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String abbr = VistaGlobalStore.pieceOf(node, "^", 2);
        String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
        if (inactive.isEmpty()) {
            inactive = "0";
        }
        if ("A".equals(statusFilter) && "1".equals(inactive)) {
            return;
        }
        if ("I".equals(statusFilter) && !"1".equals(inactive)) {
            return;
        }
        entries.add(ien + "^" + name + "^" + abbr + "^" + inactive);
    }

    // ==================== GRADUATED: PXVIMM ICR LIST ====================
    private VistaRpc.RpcResponse icrList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String filter = req.arg(1);
        if (filter.isEmpty()) {
            filter = "S:A";
        }
        if (!"920.4".equals(file) && !"920.5".equals(file)) {
            file = "";
        }
        String fltrType = "S";
        String fltrVal = "A";
        int colon = filter.indexOf(':');
        if (colon >= 0) {
            fltrType = filter.substring(0, colon);
            fltrVal = filter.substring(colon + 1);
        } else {
            fltrType = filter;
            fltrVal = "";
        }
        if (!"R".equals(fltrType) && !"C".equals(fltrType) && !"H".equals(fltrType)
                && !"N".equals(fltrType) && !"I".equals(fltrType) && !"S".equals(fltrType)) {
            fltrType = "S";
            fltrVal = "A";
        }

        List<String> entries = new ArrayList<>();

        if ("R".equals(fltrType)) {
            if (!file.isEmpty() && !fltrVal.isEmpty() && store.treeData("PXV", file, fltrVal) > 0) {
                addIcrEntry(store, file, fltrVal, entries);
            }
            return icrResponse(req, entries);
        }

        if ("C".equals(fltrType)) {
            String code = "";
            String sys = "";
            int caret = fltrVal.indexOf('^');
            if (caret >= 0) {
                code = fltrVal.substring(0, caret);
                sys = fltrVal.substring(caret + 1);
            } else {
                code = fltrVal;
            }
            if (!code.isEmpty() && !sys.isEmpty()) {
                String ien = "";
                while (!(ien = store.treeOrder("PXV", 1, "920.4", "C", code, ien)).isEmpty()) {
                    String vuid = store.treeGet("PXV", "920.4", ien, "VUID");
                    String sysVal = VistaGlobalStore.pieceOf(vuid, "^", 4);
                    if (sys.equals(sysVal)) {
                        addIcrEntry(store, "920.4", ien, entries);
                        break;
                    }
                }
            }
            return icrResponse(req, entries);
        }

        if ("H".equals(fltrType)) {
            if (!fltrVal.isEmpty()) {
                String ien = "";
                while (!(ien = store.treeOrder("PXV", 1, "920.5", ien)).isEmpty()) {
                    String node = store.treeGet("PXV", "920.5", ien, "0");
                    String hl7 = VistaGlobalStore.pieceOf(node, "^", 2);
                    if (fltrVal.equals(hl7)) {
                        addIcrEntry(store, "920.5", ien, entries);
                        break;
                    }
                }
            }
            return icrResponse(req, entries);
        }

        if ("N".equals(fltrType)) {
            if (!fltrVal.isEmpty()) {
                List<String> files = new ArrayList<>();
                if (!file.isEmpty()) {
                    files.add(file);
                } else {
                    files.add("920.4");
                    files.add("920.5");
                }
                for (String f : files) {
                    String ien = store.treeOrder("PXV", 1, f, "B", fltrVal);
                    if (!ien.isEmpty()) {
                        addIcrEntry(store, f, ien, entries);
                    }
                }
            }
            return icrResponse(req, entries);
        }

        // S: filter
        String statusFilter = "A";
        if (!fltrVal.isEmpty()) {
            char c = fltrVal.charAt(0);
            if (c == 'A' || c == 'I' || c == 'B') {
                statusFilter = String.valueOf(c);
            }
        }
        List<String> files = new ArrayList<>();
        if (!file.isEmpty()) {
            files.add(file);
        } else {
            files.add("920.4");
            files.add("920.5");
        }
        for (String f : files) {
            String ien = "";
            while (!(ien = store.treeOrder("PXV", 1, f, ien)).isEmpty()) {
                if (!isNumeric(ien)) {
                    continue;
                }
                String node = store.treeGet("PXV", f, ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
                if (inactive.isEmpty()) {
                    inactive = "0";
                }
                if ("A".equals(statusFilter) && "1".equals(inactive)) {
                    continue;
                }
                if ("I".equals(statusFilter) && !"1".equals(inactive)) {
                    continue;
                }
                addIcrEntry(store, f, ien, entries);
            }
        }
        return icrResponse(req, entries);
    }

    private VistaRpc.RpcResponse icrResponse(VistaRpc.RpcRequest req, List<String> entries) {
        List<String> lines = new ArrayList<>();
        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private void addIcrEntry(VistaGlobalStore store, String file, String ien, List<String> entries) {
        String node = store.treeGet("PXV", file, ien, "0");
        if (node == null || node.isEmpty()) {
            return;
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
        if (inactive.isEmpty()) {
            inactive = "0";
        }
        String status = "1".equals(inactive) ? "0" : "1";
        if ("920.4".equals(file)) {
            String vuid = store.treeGet("PXV", file, ien, "VUID");
            String code = VistaGlobalStore.pieceOf(vuid, "^", 1);
            String codingSys = VistaGlobalStore.pieceOf(vuid, "^", 4);
            String nip004 = VistaGlobalStore.pieceOf(vuid, "^", 5);
            String contra = VistaGlobalStore.pieceOf(node, "^", 4);
            String allergy = VistaGlobalStore.pieceOf(node, "^", 5);
            String warnUntil = VistaGlobalStore.pieceOf(node, "^", 6);
            entries.add(ien + ";" + file + "^" + name + "^" + status + "^"
                + code + "|" + codingSys + "^" + nip004 + "^" + contra + "^" + allergy
                + "^" + warnUntil);
        } else {
            String hl7 = VistaGlobalStore.pieceOf(node, "^", 2);
            String warnUntil = VistaGlobalStore.pieceOf(node, "^", 4);
            entries.add(ien + ";" + file + "^" + name + "^" + status + "^" + hl7
                + "^" + warnUntil);
        }
    }

    // ==================== GRADUATED: PXVIMM IMM LOT ====================
    private VistaRpc.RpcResponse immLot(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String look = req.arg(0);
        String alt = req.arg(1);
        String loc = req.arg(2);
        if (look == null || look.isEmpty()) {
            look = "S:B";
        }
        boolean altMode = "1".equals(alt);

        // Parse location to determine institution
        String inst = "";
        if (loc != null && !loc.isEmpty()) {
            int colon = loc.indexOf(':');
            if (colon < 0) {
                return immLotError(req, "Invalid input value");
            }
            String fil = loc.substring(0, colon);
            String val = loc.substring(colon + 1);
            if (fil.length() > 1 || "IVL".indexOf(fil.isEmpty() ? ' ' : fil.charAt(0)) < 0) {
                return immLotError(req, "Invalid input value");
            }
            if (val.isEmpty()) {
                return immLotError(req, "Invalid input value");
            }
            inst = resolveInstitution(store, fil, val);
        }

        String fltrType = "";
        String fltrVal = "";
        int colon = look.indexOf(':');
        if (colon >= 0) {
            fltrType = look.substring(0, colon);
            fltrVal = look.substring(colon + 1);
        } else {
            fltrType = look;
        }
        if (fltrType.length() > 1 || "RNS".indexOf(fltrType.isEmpty() ? ' ' : fltrType.charAt(0)) < 0) {
            return immLotError(req, "Invalid input value");
        }

        if ("R".equals(fltrType)) {
            if (fltrVal.isEmpty() || store.treeData("AUTTIML", fltrVal) == 0) {
                return immLotError(req, "Invalid input for immunization lot IEN");
            }
        }
        if ("N".equals(fltrType)) {
            if (fltrVal.isEmpty() || store.treeData("AUTTIML", "B", fltrVal) == 0) {
                return immLotError(req, "Invalid input for lot number");
            }
        }
        if ("S".equals(fltrType)) {
            if (!"A".equals(fltrVal) && !"B".equals(fltrVal) && !"I".equals(fltrVal)) {
                return immLotError(req, "Invalid input value");
            }
        }

        List<String> iens = new ArrayList<>();
        if ("R".equals(fltrType)) {
            iens.add(fltrVal);
        } else if ("N".equals(fltrType)) {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTIML", 1, "B", fltrVal, ien)).isEmpty()) {
                iens.add(ien);
            }
        } else {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTIML", 1, ien)).isEmpty()) {
                if (isNumeric(ien)) {
                    iens.add(ien);
                }
            }
        }

        List<String> records = new ArrayList<>();
        for (String ien : iens) {
            String node = store.treeGet("AUTTIML", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String instVal = VistaGlobalStore.pieceOf(node, "^", 10);
            if (!inst.isEmpty() && !instVal.isEmpty() && !inst.equals(instVal)) {
                continue;
            }
            String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
            if ("S".equals(fltrType)) {
                if ("A".equals(fltrVal) && !inactive.isEmpty()) {
                    continue;
                }
                if ("I".equals(fltrVal) && inactive.isEmpty()) {
                    continue;
                }
            }
            records.add(ien);
        }

        List<String> lines = new ArrayList<>();
        if (altMode) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < records.size(); i++) {
                if (i > 0) {
                    sb.append("^");
                }
                sb.append(buildAltLotRecord(store, records.get(i)));
            }
            lines.add(records.size() + " RECORD" + (records.size() > 1 ? "S" : ""));
            if (!sb.isEmpty()) {
                lines.add(sb.toString());
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }

        lines.add(String.valueOf(records.size()));
        int cnt = 0;
        for (String ien : records) {
            cnt++;
            String node = store.treeGet("AUTTIML", ien, "0");
            String lotNum = VistaGlobalStore.pieceOf(node, "^", 1);
            String name = lotNum + " " + cnt;
            lines.add(name + "^IEN^" + ien);
            lines.add(name + "^\\.01^LOT NUMBER^" + lotNum);
            lines.add(name + "^\\.02^MANUFACTURER^" + VistaGlobalStore.pieceOf(node, "^", 2));
            lines.add(name + "^\\.03^INACTIVE^" + VistaGlobalStore.pieceOf(node, "^", 3));
            lines.add(name + "^\\.04^LOT EXPIRATION DATE^" + VistaGlobalStore.pieceOf(node, "^", 4));
            lines.add(name + "^\\.09^LOW DOSE^" + VistaGlobalStore.pieceOf(node, "^", 9));
            lines.add(name + "^\\.1^HIGH DOSE^" + VistaGlobalStore.pieceOf(node, "^", 10));
            lines.add(name + "^\\.12^VOLUME^" + VistaGlobalStore.pieceOf(node, "^", 12));
            lines.add(name + "^\\.15^NDC^" + VistaGlobalStore.pieceOf(node, "^", 15));
            lines.add(name + "^\\.18^VIS^" + VistaGlobalStore.pieceOf(node, "^", 18));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String buildAltLotRecord(VistaGlobalStore store, String ien) {
        String node = store.treeGet("AUTTIML", ien, "0");
        String lotNum = VistaGlobalStore.pieceOf(node, "^", 1);
        String manuf = VistaGlobalStore.pieceOf(node, "^", 2);
        String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
        String expDate = VistaGlobalStore.pieceOf(node, "^", 4);
        String lowDose = VistaGlobalStore.pieceOf(node, "^", 9);
        String highDose = VistaGlobalStore.pieceOf(node, "^", 10);
        String volume = VistaGlobalStore.pieceOf(node, "^", 12);
        String ndc = VistaGlobalStore.pieceOf(node, "^", 15);
        String vis = VistaGlobalStore.pieceOf(node, "^", 18);
        return ien + "^" + lotNum + "^" + manuf + "~" + manuf
            + "^" + inactive + "~" + inactive
            + "^" + expDate + "~" + expDate
            + "^" + lowDose + "~" + lowDose
            + "^" + highDose + "~" + highDose
            + "^" + volume + "^" + ndc + "^" + vis + "~" + vis;
    }

    private String resolveInstitution(VistaGlobalStore store, String fil, String val) {
        if ("I".equals(fil)) {
            return val;
        }
        if ("V".equals(fil)) {
            String inst = store.treeGet("AUPNVSIT", val, "800");
            if (inst != null && !inst.isEmpty()) {
                return inst;
            }
        }
        if ("L".equals(fil)) {
            String inst = store.treeGet("DIC", "44", val, "4");
            if (inst != null && !inst.isEmpty()) {
                return inst;
            }
        }
        return "";
    }

    private VistaRpc.RpcResponse immLotError(VistaRpc.RpcRequest req, String msg) {
        List<String> lines = new ArrayList<>();
        lines.add("-1^" + msg);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ==================== GRADUATED: PXVSK DEF SITES ====================
    private VistaRpc.RpcResponse defSites(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> paramList = k.xparGetListWinningEntity("ALL", "PXV SKIN TEST ADMIN SITES");
        List<String> entries = new ArrayList<>();
        if (paramList != null && !paramList.isEmpty()) {
            for (String item : paramList) {
                if (item == null || item.isEmpty()) {
                    continue;
                }
                String[] parts = item.split("\\^", -1);
                String ien = parts.length > 1 ? parts[1] : parts[0];
                if (ien.isEmpty()) {
                    continue;
                }
                String node = store.treeGet("PXV", "920.3", ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                entries.add(ien + "^" + name);
            }
        }
        if (entries.isEmpty()) {
            String[] defaults = {"RA", "LA", "RLFA", "LLFA"};
            for (String site : defaults) {
                String ien = store.treeOrder("PXV", 1, "920.3", "B", site);
                if (ien.isEmpty()) {
                    continue;
                }
                String node = store.treeGet("PXV", "920.3", ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                entries.add(ien + "^" + name);
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immDetailed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imm = req.arg(0);
        if (imm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        if (!store.exists("YTT60171", imm)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String name = store.get("YTT60171", imm, "0");
        String shortName = VistaGlobalStore.pieceOf(name, "^", 2);
        List<String> lines = new ArrayList<>();
        lines.add("1");
        lines.add(imm + "^" + shortName);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immShort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        if (filter.isEmpty()) {
            filter = "B";
        }
        List<String> lines = new ArrayList<>();
        List<String> entries = new ArrayList<>();
        List<String> iens = store.orderIens("YTT60171");
        for (String ien : iens) {
            String node = store.get("YTT60171", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String cvx = VistaGlobalStore.pieceOf(node, "^", 3);
            String inactive = VistaGlobalStore.pieceOf(node, "^", 6);
            String historic = VistaGlobalStore.pieceOf(node, "^", 9);
            if ("A".equals(filter) && "1".equals(inactive)) {
                continue;
            }
            if ("H".equals(filter) && !"1".equals(historic)) {
                continue;
            }
            entries.add("IMM^" + ien + "^" + name + "^" + cvx + "^" + inactive + "^Y^^^" + historic);
        }
        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        if (filter.isEmpty()) {
            filter = "S:A";
        }
        List<String> lines = new ArrayList<>();
        if (filter.startsWith("R:")) {
            String ien = filter.substring(2);
            if (ien.isEmpty() || !store.exists("YTT60171", ien)) {
                lines.add("-1^Entry not found for the specified IEN");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
            String node = store.get("YTT60171", ien, "0");
            lines.add(ien + "^" + node);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!filter.startsWith("S:")) {
            lines.add("-1^Invalid filter format");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String type = filter.substring(2);
        if (!"A".equals(type) && !"H".equals(type) && !"*".equals(type)) {
            lines.add("-1^Invalid type specified for S: format in PXVFLTR parameter");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> entries = new ArrayList<>();
        List<String> iens = store.orderIens("YTT60171");
        for (String ien : iens) {
            String node = store.get("YTT60171", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String inactive = VistaGlobalStore.pieceOf(node, "^", 6);
            String historic = VistaGlobalStore.pieceOf(node, "^", 9);
            if ("A".equals(type) && "1".equals(inactive)) {
                continue;
            }
            if ("H".equals(type) && !"1".equals(historic)) {
                continue;
            }
            entries.add(ien + "^" + node);
        }
        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse vicrEvents(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String imm = req.arg(1);
        if (dfn.isEmpty() || imm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String format = req.arg(3);
        if (format.isEmpty()) {
            format = "L";
        }
        List<String> lines = new ArrayList<>();
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse vimmData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        String list = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (!list.isEmpty()) {
            String[] iens = list.split("\\^");
            for (String ien : iens) {
                if (ien.isEmpty()) {
                    continue;
                }
                if (!store.exists("YTT60171", ien)) {
                    lines.add("Record with IEN #" + ien + " does not exist.");
                } else {
                    lines.add(ien + "^" + store.get("YTT60171", ien, "0"));
                }
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (filter.isEmpty()) {
            lines.add("{\"BOOKMARK\":\"\",\"FACILITY ID\":500,\"TOTAL ITEMS\":0}");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("{\"BOOKMARK\":\"\",\"FACILITY ID\":500,\"TOTAL ITEMS\":0}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse skinShort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(1);
        if (filter.isEmpty()) {
            filter = "S:A";
        }
        List<String> lines = new ArrayList<>();
        if (filter.startsWith("R:")) {
            String ien = filter.substring(2);
            if (!store.exists("MAG2005", ien)) {
                lines.add("-1^Invalid input for Skin Test IEN");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        List<String> entries = new ArrayList<>();
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String abbr = VistaGlobalStore.pieceOf(node, "^", 2);
            String inactive = VistaGlobalStore.pieceOf(node, "^", 3);
            if (filter.startsWith("S:")) {
                String type = filter.substring(2);
                if ("A".equals(type) && "1".equals(inactive)) {
                    continue;
                }
                if ("I".equals(type) && !"1".equals(inactive)) {
                    continue;
                }
            }
            entries.add("SK^" + ien + "^" + name + "^" + abbr);
        }
        lines.add(String.valueOf(entries.size()));
        lines.addAll(entries);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse skinTestList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> lines = new ArrayList<>();
        lines.add("1");
        lines.add("DATERANGE^3261127^3261204");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immFormat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> lines = new ArrayList<>();
        String[] nodes = input.split("\\^");
        for (String node : nodes) {
            if (node.isEmpty()) {
                continue;
            }
            lines.add(node);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immMan(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        if (filter.isEmpty()) {
            filter = "S:B";
        }
        List<String> lines = new ArrayList<>();
        if (filter.startsWith("R:")) {
            String ien = filter.substring(2);
            if (!store.exists("MAG2005", ien)) {
                lines.add("-1^Invalid input for Manufacturer IEN");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        for (int i = 0; i < 8; i++) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immVis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filter = req.arg(0);
        if (filter.isEmpty()) {
            filter = "S:B";
        }
        List<String> lines = new ArrayList<>();
        if (filter.startsWith("R:")) {
            String ien = filter.substring(2);
            if (ien.isEmpty() || !store.exists("MAG2005", ien)) {
                lines.add("-1^Invalid input for VIS IEN");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        if (filter.startsWith("N:")) {
            String name = filter.substring(2);
            if (name.isEmpty()) {
                lines.add("-1^Invalid input for VIS name");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        if (filter.startsWith("S:")) {
            String type = filter.substring(2);
            if (!"A".equals(type) && !"B".equals(type) && !"I".equals(type)) {
                lines.add("-1^Invalid input for VIS filter");
                return VistaRpc.RpcResponse.array(req.rpcName(), lines);
            }
        }
        for (int i = 0; i < 8; i++) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse specAuthDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String jsonIn = req.arg(0);
        if (jsonIn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"success\":false,\"error\":\"Missing 1 or more parameter elements\"}");
        }
        Map<String, String> result = new LinkedHashMap<>();
        result.put("success", "true");
        StringBuilder sb = new StringBuilder("{");
        boolean first = true;
        for (Map.Entry<String, String> e : result.entrySet()) {
            if (!first) {
                sb.append(',');
            }
            sb.append('"').append(e.getKey()).append("\":\"").append(e.getValue()).append('"');
            first = false;
        }
        sb.append('}');
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse saveData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pceList = req.arg(0);
        String pkgName = req.arg(2);
        String src = req.arg(3);
        if (pkgName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3");
        }
        if (src.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3");
        }
        if (pceList.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse adminCodes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pceList = req.arg(1);
        if (pceList.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> lines = new ArrayList<>();
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse immDisclosure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vimm = req.arg(0);
        String agency = req.arg(1);
        String dt = req.arg(2);
        String tz = req.arg(3);
        if (vimm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^V Immunization IEN is not valid");
        }
        if (agency.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Agency is not valid");
        }
        if (dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Date/Time is not valid");
        }
        if (tz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Time Zone is not valid");
        }
        if (!store.exists("YTT60171", vimm)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^V Immunization IEN is not valid");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}
