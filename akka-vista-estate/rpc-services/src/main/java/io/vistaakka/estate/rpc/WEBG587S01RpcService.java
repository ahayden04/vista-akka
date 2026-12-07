package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class WEBG587S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "WEBG";
    }

    @Override
    public int packageIen() {
        return 587;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "WEBG GMRV VERSRV",
                "WEBG VERIFY CODE EXP DATE",
                "WEBG XPAR ADD",
                "WEBG XPAR DELETE",
                "WEBG XPAR GET",
                "WEBG XPAR UPDATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "WEBG GMRV VERSRV" -> versrv(req, store);
            case "WEBG VERIFY CODE EXP DATE" -> vercdexp(req, store);
            case "WEBG XPAR ADD" -> addparam(req, store);
            case "WEBG XPAR DELETE" -> delparam(req, store);
            case "WEBG XPAR GET" -> getparam(req, store);
            case "WEBG XPAR UPDATE" -> updparam(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse versrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        List<String> results;
        try {
            results = k.xparGetList("SYS", "GMV DLL VERSION");
        } catch (RuntimeException e) {
            out.add("An error has occurred.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (results == null || results.isEmpty()) {
            out.add("No entries found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int vercnt = 0;
        for (String entry : results) {
            if (entry == null) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(entry, "^", 2);
            if ("YES".equals(active)) {
                String name = VistaGlobalStore.pieceOf(entry, "^", 1);
                vercnt++;
                out.add(name);
            }
        }
        if (vercnt == 0) {
            out.add("No active versions.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> finalOut = new ArrayList<>();
        finalOut.add(Integer.toString(vercnt));
        finalOut.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), finalOut);
    }

    private VistaRpc.RpcResponse vercdexp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        int expdays = 0;
        String expdaysStr = store.get("DIC4", "8989.3", "214");
        if (expdaysStr == null || expdaysStr.isEmpty()) {
            expdaysStr = store.piece("DIC4", "8989.3", "0", 214);
        }
        if (expdaysStr != null && !expdaysStr.isEmpty()) {
            try {
                expdays = Integer.parseInt(expdaysStr.trim());
            } catch (NumberFormatException e) {
                expdays = 0;
            }
        }
        if (expdays <= 0) {
            expdays = 90;
        }
        String lastchg = store.get("VA200", duz, "11.2");
        if (lastchg == null || lastchg.isEmpty()) {
            lastchg = store.piece("VA200", duz, "11", 2);
        }
        if (lastchg == null || lastchg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        long fm;
        try {
            fm = Long.parseLong(lastchg.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        long expFm = fm + expdays;
        String formatted = VistaGlobalStore.formatFmDate(Long.toString(expFm));
        if (formatted == null) {
            formatted = "";
        }
        int at = formatted.indexOf('@');
        if (at >= 0) {
            formatted = formatted.substring(0, at);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), formatted);
    }

    private VistaRpc.RpcResponse addparam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entity = req.arg(0);
        String param = req.arg(1);
        String value = req.arg(2);
        String inst = req.arg(3);
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        if (entity == null || entity.isEmpty() || param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Required parameter missing");
        }
        String key = entity + ":" + param + ":" + inst;
        String existing = store.get("XTV898951", key, "0");
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Parameter already exists");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse delparam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entity = req.arg(0);
        String param = req.arg(1);
        String inst = req.arg(2);
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        if (entity == null || entity.isEmpty() || param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Required parameter missing");
        }
        String key = entity + ":" + param + ":" + inst;
        String existing = store.get("XTV898951", key, "0");
        if (existing == null || existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Parameter not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getparam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entity = req.arg(0);
        String param = req.arg(1);
        String inst = req.arg(2);
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        if (entity == null || entity.isEmpty() || param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String key = entity + ":" + param + ":" + inst;
        String val = store.get("XTV898951", key, "0");
        if (val == null) {
            val = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse updparam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entity = req.arg(0);
        String param = req.arg(1);
        String value = req.arg(2);
        String inst = req.arg(3);
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        if (entity == null || entity.isEmpty() || param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Required parameter missing");
        }
        String key = entity + ":" + param + ":" + inst;
        String existing = store.get("XTV898951", key, "0");
        if (existing == null || existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Parameter not found");
        }
        if (value == null) {
            value = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }
}