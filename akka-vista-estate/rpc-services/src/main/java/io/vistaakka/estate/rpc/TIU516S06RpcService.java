package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class TIU516S06RpcService implements VistaRpcService {

    private static final String TEMPLATE = "TIU8927";
    private static final String DOCUMENT = "TIU8925";
    private static final String SIGNER = "TIU89257";

    @Override
    public String packagePrefix() {
        return "TIU";
    }

    @Override
    public int packageIen() {
        return 516;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "TIU TEMPLATE CREATE/MODIFY",
                "TIU TEMPLATE DELETE",
                "TIU TEMPLATE LOCK",
                "TIU TEMPLATE SET DEFAULTS",
                "TIU TEMPLATE SET ITEMS",
                "TIU TEMPLATE UNLOCK",
                "TIU UNLOCK RECORD",
                "TIU UPDATE ADDITIONAL SIGNERS",
                "TIU UPDATE RECORD");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "TIU TEMPLATE CREATE/MODIFY" -> setTmplt(req, store);
            case "TIU TEMPLATE DELETE" -> delete(req, store);
            case "TIU TEMPLATE LOCK" -> lock(req, store);
            case "TIU TEMPLATE SET DEFAULTS" -> setDflt(req, store);
            case "TIU TEMPLATE SET ITEMS" -> setItems(req, store);
            case "TIU TEMPLATE UNLOCK" -> unlock(req, store);
            case "TIU UNLOCK RECORD" -> unlockRecord(req, store);
            case "TIU UPDATE ADDITIONAL SIGNERS" -> idSignrs(req, store);
            case "TIU UPDATE RECORD" -> update(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: TIU TEMPLATE CREATE/MODIFY
    private VistaRpc.RpcResponse setTmplt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String tiuX = req.arg(1);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Template IEN required");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Template IEN");
        }
        if (ien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Template IEN");
        }
        if (!store.exists(TEMPLATE, String.valueOf(ien))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Template not found");
        }
        if (tiuX == null || tiuX.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ien));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ien));
    }

    // RPC 2: TIU TEMPLATE DELETE
    private VistaRpc.RpcResponse delete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list == null || list.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int deleted = 0;
        for (String token : list.split("[,\\^]")) {
            String t = token.trim();
            if (t.isEmpty()) {
                continue;
            }
            long da;
            try {
                da = Long.parseLong(t);
            } catch (NumberFormatException e) {
                continue;
            }
            if (da <= 0) {
                continue;
            }
            if (!store.exists(TEMPLATE, String.valueOf(da))) {
                continue;
            }
            deleted++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(deleted));
    }

    // RPC 3: TIU TEMPLATE LOCK
    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ien <= 0 || !store.exists(TEMPLATE, String.valueOf(ien))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // RPC 4: TIU TEMPLATE SET DEFAULTS
    private VistaRpc.RpcResponse setDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String settings = req.arg(0);
        if (settings == null || settings.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // RPC 5: TIU TEMPLATE SET ITEMS
    private VistaRpc.RpcResponse setItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String tiuX = req.arg(1);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Template IEN required");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Template IEN");
        }
        if (ien <= 0 || !store.exists(TEMPLATE, String.valueOf(ien))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Template not found");
        }
        List<String> out = new ArrayList<>();
        if (tiuX == null || tiuX.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int seq = 0;
        for (String token : tiuX.split("[,\\^]")) {
            String t = token.trim();
            if (t.isEmpty()) {
                continue;
            }
            seq++;
            long item;
            try {
                item = Long.parseLong(t);
            } catch (NumberFormatException e) {
                out.add(seq + "^0^Invalid item IEN");
                continue;
            }
            if (item <= 0) {
                out.add(seq + "^0^Invalid item IEN");
                continue;
            }
            out.add(seq + "^" + item);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 6: TIU TEMPLATE UNLOCK
    private VistaRpc.RpcResponse unlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // RPC 7: TIU UNLOCK RECORD
    private VistaRpc.RpcResponse unlockRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (ien <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // RPC 8: TIU UPDATE ADDITIONAL SIGNERS
    private VistaRpc.RpcResponse idSignrs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        String list = req.arg(1);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Document IEN required");
        }
        long docIen;
        try {
            docIen = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Document IEN");
        }
        if (docIen <= 0 || !store.exists(DOCUMENT, String.valueOf(docIen))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Document not found");
        }
        if (list == null || list.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> added = new ArrayList<>();
        for (String entry : list.split("[,\\n]")) {
            String e = entry.trim();
            if (e.isEmpty()) {
                continue;
            }
            String userPiece = VistaGlobalStore.pieceOf(e, "^", 1);
            String action = VistaGlobalStore.pieceOf(e, "^", 3);
            long user;
            try {
                user = Long.parseLong(userPiece.trim());
            } catch (NumberFormatException ex) {
                continue;
            }
            if (user <= 0) {
                continue;
            }
            if ("REMOVE".equalsIgnoreCase(action)) {
                continue;
            }
            added.add(String.valueOf(user));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\u0001", added));
    }

    // RPC 9: TIU UPDATE RECORD
    private VistaRpc.RpcResponse update(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(1);
        String tiuX = req.arg(2);
        String suppress = req.arg(3);
        if (tiuDa == null || tiuDa.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Cannot update a non-existent document...");
        }
        long ien;
        try {
            ien = Long.parseLong(tiuDa.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Cannot update a non-existent document...");
        }
        if (ien <= 0 || !store.exists(DOCUMENT, String.valueOf(ien))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^ Cannot update a non-existent document...");
        }
        String status = store.piece(DOCUMENT, String.valueOf(ien), "0", 5);
        long statusCode;
        try {
            statusCode = Long.parseLong(status == null ? "0" : status.trim());
        } catch (NumberFormatException e) {
            statusCode = 0L;
        }
        if (statusCode > 6) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^ TIU Document #" + ien + " is already signed...");
        }
        if (tiuX == null || tiuX.isBlank()) {
            if (suppress != null && !suppress.isBlank() && !"0".equals(suppress.trim())) {
                return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ien));
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ien));
        }
        Map<String, String> fields = new LinkedHashMap<>();
        for (String token : tiuX.split("[,\\n]")) {
            String t = token.trim();
            if (t.isEmpty()) {
                continue;
            }
            String key = VistaGlobalStore.pieceOf(t, "^", 1);
            String val = VistaGlobalStore.pieceOf(t, "^", 2);
            if (key != null && !key.isBlank()) {
                fields.put(key, val == null ? "" : val);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(ien));
    }
}