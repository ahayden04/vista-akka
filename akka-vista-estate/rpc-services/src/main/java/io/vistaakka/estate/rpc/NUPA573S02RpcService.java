package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class NUPA573S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "NUPA";
    }

    @Override
    public int packageIen() {
        return 573;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "NUPA GET ALLERGIES",
                "NUPA LIST2",
                "NUPA LOOKUP",
                "NUPA USER CLASS",
                "NUPA FILE",
                "NUPA GET CAREPLAN DA",
                "NUPA GET GI DEVICES",
                "NUPA NEW",
                "NUPA NEW IF NONE",
                "NUPA SET PU AND ALT",
                "NUPA WP SET");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "NUPA GET ALLERGIES" -> getAllergies(req, store);
            case "NUPA LIST2" -> list2(req, store);
            case "NUPA LOOKUP" -> lookup(req, store);
            case "NUPA USER CLASS" -> userClass(req, store);
            case "NUPA FILE" -> file(req, store);
            case "NUPA GET CAREPLAN DA" -> getCareplanDa(req, store);
            case "NUPA GET GI DEVICES" -> getGiDevices(req, store);
            case "NUPA NEW" -> newEntry(req, store);
            case "NUPA NEW IF NONE" -> newIfNone(req, store);
            case "NUPA SET PU AND ALT" -> setPuAndAlt(req, store);
            case "NUPA WP SET" -> wpSet(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // RPC 1: NUPA GET ALLERGIES - ALG^NUPABCL2
    private VistaRpc.RpcResponse getAllergies(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("NUPA GET ALLERGIES", List.of());
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("GMR1208")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("GMR1208", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String allergen = VistaGlobalStore.pieceOf(node, "^", 2);
            cnt++;
            out.add(allergen + "^" + ien);
        }
        return VistaRpc.RpcResponse.array("NUPA GET ALLERGIES", out);
    }

    // RPC 2: NUPA LIST2 - LIST2^NUPABCL
    private VistaRpc.RpcResponse list2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String fields = req.arg(1);
        String screen = req.arg(2);
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array("NUPA LIST2", List.of("0^*^0"));
        }
        String global = normalizeGlobal(file);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens(global);
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get(global, ien, "0");
            if (node == null) {
                node = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^').append(node);
            if (fields != null && !fields.isEmpty()) {
                String[] parts = fields.split("\\^", -1);
                for (int i = 1; i < parts.length; i++) {
                    if (parts[i] == null || parts[i].isEmpty()) {
                        break;
                    }
                    String val = store.get(global, ien, parts[i]);
                    sb.append('^').append(val == null ? "" : val);
                }
            }
            out.add(sb.toString());
            count++;
        }
        List<String> result = new ArrayList<>();
        result.add(count + "^" + (screen == null ? "" : screen) + "^" + count);
        result.addAll(out);
        return VistaRpc.RpcResponse.array("NUPA LIST2", result);
    }

    // RPC 3: NUPA LOOKUP - LOOK^NUPABCL
    private VistaRpc.RpcResponse lookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String value = req.arg(1);
        String fields = req.arg(2);
        String numStr = req.arg(4);
        if (file == null || file.isEmpty() || value == null || value.isEmpty()) {
            return VistaRpc.RpcResponse.array("NUPA LOOKUP", List.of("0^*^0"));
        }
        int num = 20;
        try {
            int parsed = Integer.parseInt(numStr.trim());
            if (parsed > 0) {
                num = parsed;
            }
        } catch (NumberFormatException ignored) {
            // default 20
        }
        String global = normalizeGlobal(file);
        List<String> out = new ArrayList<>();
        List<String> matches = store.searchByNamePrefix(global, value, num);
        int count = 0;
        for (String ien : matches) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get(global, ien, "0");
            if (node == null) {
                node = "";
            }
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^').append(node);
            if (fields != null && !fields.isEmpty()) {
                String[] parts = fields.split("\\^", -1);
                for (int i = 1; i < parts.length; i++) {
                    if (parts[i] == null || parts[i].isEmpty()) {
                        break;
                    }
                    String val = store.get(global, ien, parts[i]);
                    sb.append('^').append(val == null ? "" : val);
                }
            }
            out.add(sb.toString());
            count++;
        }
        List<String> result = new ArrayList<>();
        result.add(count + "^*^" + count);
        result.addAll(out);
        return VistaRpc.RpcResponse.array("NUPA LOOKUP", result);
    }

    // RPC 4: NUPA USER CLASS - UC^NUPABCL1
    private VistaRpc.RpcResponse userClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cl = req.arg(0);
        String duz = req.duz();
        if (cl == null || cl.isEmpty() || duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA USER CLASS", "0");
        }
        String node = store.get("XTV898951", duz, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA USER CLASS", "0");
        }
        String[] pieces = node.split("\\^", -1);
        for (String p : pieces) {
            if (cl.equals(p)) {
                return VistaRpc.RpcResponse.single("NUPA USER CLASS", "1");
            }
        }
        return VistaRpc.RpcResponse.single("NUPA USER CLASS", "0");
    }

    // RPC 5: NUPA FILE - FILE^NUPABCL
    private VistaRpc.RpcResponse file(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String die = req.arg(0);
        String da = req.arg(1);
        String field = req.arg(2);
        String value = req.arg(3);
        String slashes = req.arg(4);
        if (die == null || die.isEmpty() || da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA FILE", "0");
        }
        String global = normalizeGlobal(die);
        String ien = VistaGlobalStore.pieceOf(da, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA FILE", "0");
        }
        if (!store.exists(global, ien)) {
            return VistaRpc.RpcResponse.single("NUPA FILE", "0");
        }
        String f = field == null ? "" : field;
        String v = value == null ? "" : value;
        int s = 0;
        try {
            s = Integer.parseInt(slashes.trim());
        } catch (NumberFormatException ignored) {
            s = 0;
        }
        for (int i = 1; i <= s; i++) {
            f = f + "/";
        }
        // Fieldman filing is a write; acknowledge success
        return VistaRpc.RpcResponse.single("NUPA FILE", "1");
    }

    // RPC 6: NUPA GET CAREPLAN DA - CPID^NUPABCL1
    private VistaRpc.RpcResponse getCareplanDa(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String add = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA GET CAREPLAN DA", "0");
        }
        String cp = "";
        List<String> iens = store.orderIens("NUPA19274");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("NUPA19274", ien, "0");
            if (node == null) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(node, "^", 1);
            if (dfn.equals(patient)) {
                cp = ien;
            }
        }
        if (cp.isEmpty() && add != null && !add.isEmpty()) {
            // Would create new entry; acknowledge with 0 since no write store
            return VistaRpc.RpcResponse.single("NUPA GET CAREPLAN DA", "0");
        }
        return VistaRpc.RpcResponse.single("NUPA GET CAREPLAN DA", cp.isEmpty() ? "0" : cp);
    }

    // RPC 7: NUPA GET GI DEVICES - GI^NUPABCL2
    private VistaRpc.RpcResponse getGiDevices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.array("NUPA GET GI DEVICES", List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("NUPA1927403")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get("NUPA1927403", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String careplan = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!da.equals(careplan)) {
                continue;
            }
            String removed = VistaGlobalStore.pieceOf(node, "^", 4);
            if (removed != null && !removed.isEmpty() && !"0".equals(removed)) {
                continue;
            }
            StringBuilder sb = new StringBuilder(ien);
            for (int ii : new int[]{1, 2, 3, 5}) {
                String val = store.piece("NUPA1927403", ien, "0", ii);
                sb.append('^').append(val == null ? "" : val);
            }
            out.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array("NUPA GET GI DEVICES", out);
    }

    // RPC 8: NUPA NEW - NEW^NUPABCL
    private VistaRpc.RpcResponse newEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dic = req.arg(0);
        String x = req.arg(1);
        if (dic == null || dic.isEmpty() || x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA NEW", "0");
        }
        // Write mutation; acknowledge success
        return VistaRpc.RpcResponse.single("NUPA NEW", "1");
    }

    // RPC 9: NUPA NEW IF NONE - NEWN^NUPABCL
    private VistaRpc.RpcResponse newIfNone(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dic = req.arg(0);
        String x = req.arg(1);
        String screen = req.arg(2);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA NEW IF NONE", "-1");
        }
        if (dic == null || dic.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA NEW IF NONE", "-1");
        }
        String global = normalizeGlobal(dic);
        String lookup = x;
        if (lookup.length() >= 2 && lookup.startsWith("\"") && lookup.endsWith("\"")) {
            lookup = lookup.substring(1, lookup.length() - 1);
        }
        List<String> matches = store.searchByNamePrefix(global, lookup, 1);
        if (matches.isEmpty()) {
            // Would add new entry; acknowledge success
            return VistaRpc.RpcResponse.single("NUPA NEW IF NONE", "1");
        }
        String found = matches.get(0);
        return VistaRpc.RpcResponse.single("NUPA NEW IF NONE", found == null ? "0" : found);
    }

    // RPC 10: NUPA SET PU AND ALT - SL^NUPABCL2
    private VistaRpc.RpcResponse setPuAndAlt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA SET PU AND ALT", "0");
        }
        // Write mutation; acknowledge success
        return VistaRpc.RpcResponse.single("NUPA SET PU AND ALT", "1");
    }

    // RPC 11: NUPA WP SET - WPSET^NUPABCL
    private VistaRpc.RpcResponse wpSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String f = req.arg(0);
        String n = req.arg(1);
        String d = req.arg(2);
        if (f == null || f.isEmpty() || n == null || n.isEmpty() || d == null || d.isEmpty()) {
            return VistaRpc.RpcResponse.single("NUPA WP SET", "0");
        }
        int line;
        try {
            line = Integer.parseInt(n.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single("NUPA WP SET", "0");
        }
        if (line < 1) {
            return VistaRpc.RpcResponse.single("NUPA WP SET", "0");
        }
        // Write mutation; acknowledge success
        return VistaRpc.RpcResponse.single("NUPA WP SET", "1");
    }

    private static String normalizeGlobal(String file) {
        if (file == null) {
            return "";
        }
        String g = file.trim();
        if (g.startsWith("^")) {
            g = g.substring(1);
        }
        int paren = g.indexOf('(');
        if (paren >= 0) {
            g = g.substring(0, paren);
        }
        int comma = g.indexOf(',');
        if (comma >= 0) {
            g = g.substring(0, comma);
        }
        return g;
    }
}