package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DI309S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DI";
    }

    @Override
    public int packageIen() {
        return 309;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DDR FIND1",
                "DDR GETS ENTRY DATA",
                "DDR FINDER",
                "DDR GET DD HELP",
                "DDR LISTER",
                "DDR DELETE ENTRY",
                "DDR FILER",
                "DDR KEY VALIDATOR",
                "DDR LOCK/UNLOCK NODE",
                "DDR VALIDATOR");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DDR FIND1" -> find1(req, store);
            case "DDR GETS ENTRY DATA" -> getsEntryData(req, store);
            case "DDR FINDER" -> finder(req, store);
            case "DDR GET DD HELP" -> getDdHelp(req, store);
            case "DDR LISTER" -> lister(req, store);
            case "DDR DELETE ENTRY" -> deleteEntry(req, store);
            case "DDR FILER" -> filer(req, store);
            case "DDR KEY VALIDATOR" -> keyValidator(req, store);
            case "DDR LOCK/UNLOCK NODE" -> lockUnlockNode(req, store);
            case "DDR VALIDATOR" -> validator(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers ----

    private static String arg(VistaRpc.RpcRequest req, int idx) {
        String v = req.arg(idx);
        return v == null ? "" : v;
    }

    private static String piece(String s, int p) {
        return VistaGlobalStore.pieceOf(s, "^", p);
    }

    private static String fileGlobal(String file) {
        if (file == null || file.isEmpty()) {
            return "";
        }
        return "DIC" + file;
    }

    // ---- RPC handlers ----

    private VistaRpc.RpcResponse find1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS^FLAGS^VALUE^XREF^SCREEN^OPT
        String params = arg(req, 0);
        String file = piece(params, 1);
        String iens = piece(params, 2);
        String flags = piece(params, 3);
        String value = piece(params, 4);
        String xref = piece(params, 5);
        String opt = piece(params, 7);

        // Validate FILE parameter. If missing/invalid, emit diERRORS block.
        if (file.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("");
            out.add("[BEGIN_diERRORS]");
            out.add("202^1^^^^1");
            out.add("1^Lookup values");
            out.add("The input parameter that identifies the Lookup values is missing or invalid.");
            out.add("[END_diERRORS]");
            return VistaRpc.RpcResponse.array("DDR FIND1", out);
        }
        String g = fileGlobal(file);
        if (!store.exists(g, "0")) {
            List<String> out = new ArrayList<>();
            out.add("");
            out.add("[BEGIN_diERRORS]");
            out.add("202^1^^^^1");
            out.add("1^Lookup values");
            out.add("The input parameter that identifies the Lookup values is missing or invalid.");
            out.add("[END_diERRORS]");
            return VistaRpc.RpcResponse.array("DDR FIND1", out);
        }
        // Look up by .01 value via searchByNamePrefix
        List<String> hits = store.searchByNamePrefix(g, value, 1);
        String ien = hits.isEmpty() ? "" : hits.get(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single("DDR FIND1", "");
        }
        if (opt.contains("R")) {
            String full = iens.isEmpty() ? ien + "," : ien + iens;
            return VistaRpc.RpcResponse.single("DDR FIND1", full);
        }
        return VistaRpc.RpcResponse.single("DDR FIND1", ien);
    }

    private VistaRpc.RpcResponse getsEntryData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS^FIELDS^FLAGS^OPT
        String params = arg(req, 0);
        String file = piece(params, 1);
        String iens = piece(params, 2);
        String fields = piece(params, 3);
        String opt = piece(params, 5);

        List<String> out = new ArrayList<>();
        if (file.isEmpty() || iens.isEmpty()) {
            out.add("[ERROR]");
            return VistaRpc.RpcResponse.array("DDR GETS ENTRY DATA", out);
        }
        String g = fileGlobal(file);
        String ien = piece(iens, 1);
        if (!store.exists(g, ien)) {
            out.add("[ERROR]");
            return VistaRpc.RpcResponse.array("DDR GETS ENTRY DATA", out);
        }
        if (opt.contains("?")) {
            out.add("[BEGIN_diHELP]");
            out.add("[END_diHELP]");
            return VistaRpc.RpcResponse.array("DDR GETS ENTRY DATA", out);
        }
        String[] flds = fields.isEmpty() ? new String[] {".01"} : fields.split(";");
        for (String f : flds) {
            if (f.isEmpty()) {
                continue;
            }
            String val = store.get(g, ien, f);
            if (val == null) {
                val = "";
            }
            out.add(ien + "," + f + "=" + val);
        }
        return VistaRpc.RpcResponse.array("DDR GETS ENTRY DATA", out);
    }

    private VistaRpc.RpcResponse finder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS^FIELDS^FLAGS^VALUE^MAX^XREF^SCREEN^ID
        String params = arg(req, 0);
        String file = piece(params, 1);
        String flags = piece(params, 4);
        String value = piece(params, 5);
        String maxStr = piece(params, 6);

        List<String> out = new ArrayList<>();
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array("DDR FINDER", out);
        }
        String g = fileGlobal(file);
        if (!store.exists(g, "0")) {
            return VistaRpc.RpcResponse.array("DDR FINDER", out);
        }
        int max = 100;
        try {
            if (!maxStr.isEmpty()) {
                max = Integer.parseInt(maxStr.trim());
            }
        } catch (NumberFormatException ignored) {
            max = 100;
        }
        List<String> hits = store.searchByNamePrefix(g, value, max);
        if (flags.contains("P")) {
            out.add("[MAP]");
            out.add("[BEGIN_diDATA]");
            for (String h : hits) {
                out.add(h);
            }
            out.add("[END_diDATA]");
        } else {
            for (String h : hits) {
                String name = store.get(g, h, "0");
                if (name == null) {
                    name = "";
                }
                out.add(h + "^" + piece(name, 1));
            }
        }
        return VistaRpc.RpcResponse.array("DDR FINDER", out);
    }

    private VistaRpc.RpcResponse getDdHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^FIELD^FLAGS
        String params = arg(req, 0);
        String file = piece(params, 1);
        String field = piece(params, 2);

        List<String> out = new ArrayList<>();
        out.add("[BEGIN_diHELP]");
        if (!file.isEmpty() && !field.isEmpty()) {
            String g = "DIC" + file;
            String dd = store.get(g, "0", field);
            if (dd != null && !dd.isEmpty()) {
                out.add(dd);
            }
        }
        out.add("[END_diHELP]");
        return VistaRpc.RpcResponse.array("DDR GET DD HELP", out);
    }

    private VistaRpc.RpcResponse lister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS^FIELDS^MAX^FROM^PART^XREF^SCREEN^ID^VALUE
        String params = arg(req, 0);
        String file = piece(params, 1);
        String fields = piece(params, 3);
        String maxStr = piece(params, 4);
        String from = piece(params, 5);

        List<String> out = new ArrayList<>();
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array("DDR LISTER", out);
        }
        String g = fileGlobal(file);
        if (!store.exists(g, "0")) {
            return VistaRpc.RpcResponse.array("DDR LISTER", out);
        }
        int max = 100;
        try {
            if (!maxStr.isEmpty()) {
                max = Integer.parseInt(maxStr.trim());
            }
        } catch (NumberFormatException ignored) {
            max = 100;
        }
        List<String> iens = store.orderIens(g);
        int count = 0;
        for (String ien : iens) {
            if (count >= max) {
                break;
            }
            if (!from.isEmpty() && ien.compareTo(from) < 0) {
                continue;
            }
            String name = store.get(g, ien, "0");
            if (name == null) {
                name = "";
            }
            String[] flds = fields.isEmpty() ? new String[] {".01"} : fields.split(";");
            StringBuilder sb = new StringBuilder(ien);
            for (String f : flds) {
                if (f.isEmpty()) {
                    continue;
                }
                String val = store.get(g, ien, f);
                if (val == null) {
                    val = "";
                }
                sb.append('^').append(val);
            }
            out.add(sb.toString());
            count++;
        }
        return VistaRpc.RpcResponse.array("DDR LISTER", out);
    }

    private VistaRpc.RpcResponse deleteEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS
        String params = arg(req, 0);
        String file = piece(params, 1);
        String iens = piece(params, 2);

        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single("DDR DELETE ENTRY", "0");
        }
        String g = fileGlobal(file);
        String ien = piece(iens, 1);
        if (!store.exists(g, ien)) {
            return VistaRpc.RpcResponse.single("DDR DELETE ENTRY", "0");
        }
        // Deletion is a mutation; acknowledge success once entry exists.
        return VistaRpc.RpcResponse.single("DDR DELETE ENTRY", "1");
    }

    private VistaRpc.RpcResponse filer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: MODE^FLAGS^IENS^FDA
        String params = arg(req, 0);
        String mode = piece(params, 1);
        String iens = piece(params, 3);

        List<String> out = new ArrayList<>();
        out.add("[Data]");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array("DDR FILER", out);
        }
        String[] parts = iens.split(",");
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].trim();
            if (p.isEmpty()) {
                continue;
            }
            out.add("+" + (i + 1) + "," + "^" + p);
        }
        return VistaRpc.RpcResponse.array("DDR FILER", out);
    }

    private VistaRpc.RpcResponse keyValidator(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // VALUES TO VALIDATE: FILE^IENS^FIELD^VALUE
        String params = arg(req, 0);
        String file = piece(params, 1);
        String iens = piece(params, 2);
        String field = piece(params, 3);
        String value = piece(params, 4);

        List<String> out = new ArrayList<>();
        out.add("[FILLER]");
        out.add("[Data]");
        if (file.isEmpty() || field.isEmpty()) {
            out.add("^");
            out.add("");
            return VistaRpc.RpcResponse.array("DDR KEY VALIDATOR", out);
        }
        String g = fileGlobal(file);
        String ien = piece(iens, 1);
        String existing = ien.isEmpty() ? null : store.get(g, ien, field);
        if (existing != null && existing.equals(value)) {
            out.add("^");
            out.add("");
        } else {
            out.add(value + "^");
            out.add("");
        }
        return VistaRpc.RpcResponse.array("DDR KEY VALIDATOR", out);
    }

    private VistaRpc.RpcResponse lockUnlockNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: NODE^LOCKMODE^TIMEOUT
        String params = arg(req, 0);
        String node = piece(params, 1);
        String lockMode = piece(params, 2);

        if (node.isEmpty()) {
            return VistaRpc.RpcResponse.single("DDR LOCK/UNLOCK NODE", "0");
        }
        if (!lockMode.isEmpty()) {
            // Lock attempt: acknowledge success.
            return VistaRpc.RpcResponse.single("DDR LOCK/UNLOCK NODE", "1");
        }
        // Unlock: acknowledge success.
        return VistaRpc.RpcResponse.single("DDR LOCK/UNLOCK NODE", "1");
    }

    private VistaRpc.RpcResponse validator(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARAMETERS: FILE^IENS^FIELD^VALUE
        String params = arg(req, 0);
        String file = piece(params, 1);
        String iens = piece(params, 2);
        String field = piece(params, 3);
        String value = piece(params, 4);

        List<String> out = new ArrayList<>();
        out.add("[FILLER]");
        out.add("[Data]");
        if (file.isEmpty() || field.isEmpty()) {
            out.add("^");
            out.add("");
            return VistaRpc.RpcResponse.array("DDR VALIDATOR", out);
        }
        String g = fileGlobal(file);
        String ien = piece(iens, 1);
        String existing = ien.isEmpty() ? null : store.get(g, ien, field);
        if (existing != null && existing.equals(value)) {
            out.add("^");
            out.add("");
        } else {
            out.add(value + "^");
            out.add("");
        }
        return VistaRpc.RpcResponse.array("DDR VALIDATOR", out);
    }
}