package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S40RpcService implements VistaRpcService {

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
                "ORWTIU CANLINK",
                "ORWTIU GET SAVED CP FIELDS",
                "ORWTPP GETTD",
                "ORWTPP GETTU",
                "ORWTPP PCMTEAMS",
                "ORWU EXTNAME",
                "ORWU FLDINFO",
                "ORWU GENERIC",
                "ORWU HAS OPTION ACCESS",
                "ORWU HASKEY",
                "ORWU NPHASKEY",
                "ORWU PARAM",
                "ORWU PARAMS",
                "ORWU VERSRV",
                "ORWUBCMA USERINFO",
                "ORWUH POPUP",
                "ORWUL QV4DG",
                "ORAM1 ACDATA",
                "ORAM1 ADDTOP",
                "ORAM1 COMPTEST",
                "ORAM1 LOCK",
                "ORAM1 LOG",
                "ORAM1 PTENTER",
                "ORAM1 TERASE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWTIU CANLINK" -> canLink(req);
            case "ORWTIU GET SAVED CP FIELDS" -> getCp(req, store);
            case "ORWTPP GETTD" -> getTd(req, store);
            case "ORWTPP GETTU" -> getTu(req, store);
            case "ORWTPP PCMTEAMS" -> pcmTeams(req, store);
            case "ORWU EXTNAME" -> extName(req, store);
            case "ORWU FLDINFO" -> fldInfo(req);
            case "ORWU GENERIC" -> generic(req, store);
            case "ORWU HAS OPTION ACCESS" -> hasOptn(req);
            case "ORWU HASKEY" -> hasKey(req);
            case "ORWU NPHASKEY" -> npHasKey(req);
            case "ORWU PARAM" -> param(req);
            case "ORWU PARAMS" -> params(req);
            case "ORWU VERSRV" -> verSrv(req);
            case "ORWUBCMA USERINFO" -> userInfo(req, store);
            case "ORWUH POPUP" -> popup(req);
            case "ORWUL QV4DG" -> qv4dg(req);
            case "ORAM1 ACDATA" -> acData(req, store);
            case "ORAM1 ADDTOP" -> addTop(req);
            case "ORAM1 COMPTEST" -> compTest(req);
            case "ORAM1 LOCK" -> lock(req, store);
            case "ORAM1 LOG" -> logIt(req);
            case "ORAM1 PTENTER" -> ptEnter(req, store);
            case "ORAM1 TERASE" -> tErase(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse canLink(VistaRpc.RpcRequest req) {
        String title = req.arg(0);
        if (title.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getCp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuDa = req.arg(0);
        if (tiuDa.isEmpty() || !store.exists("TIU8925", tiuDa)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String title = store.get("TIU8925", tiuDa, ".01");
        String auth = store.get("TIU8925", tiuDa, "1202");
        String cos = store.get("TIU8925", tiuDa, "1208");
        String psum = store.get("TIU8925", tiuDa, "70201");
        String procdt = store.get("TIU8925", tiuDa, "70202");
        String refdt = store.get("TIU8925", tiuDa, "1301");
        String out = nz(auth) + "^" + nz(cos) + "^" + nz(psum) + "^" + nz(procdt) + "^" + nz(title) + "^" + nz(refdt);
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getTd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String duz = req.duz();
        String val = store.get("OR100", nz(duz), "TD" + nz(cls));
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(val));
    }

    private VistaRpc.RpcResponse getTu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        String node = store.get("OR100", nz(duz), "TU" + nz(cls));
        if (node != null && !node.isEmpty()) {
            String[] parts = node.split("\\^", -1);
            for (String p : parts) {
                if (!p.isEmpty()) {
                    out.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pcmTeams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        String node = store.get("OR100", nz(duz), "PCMTEAMS");
        if (node != null && !node.isEmpty()) {
            for (String p : node.split("\\^", -1)) {
                if (!p.isEmpty()) {
                    out.add(p);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse extName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String fn = req.arg(1);
        if (ien.isEmpty() || fn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String gl = store.get("DIC4", fn, "GL");
        if (gl == null || gl.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.get(gl, ien, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(), nz(VistaGlobalStore.pieceOf(nz(name), "^", 1)));
    }

    private VistaRpc.RpcResponse fldInfo(VistaRpc.RpcRequest req) {
        String file = req.arg(0);
        String field = req.arg(1);
        List<String> out = new ArrayList<>();
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("FILE^" + file);
        out.add("FIELD^" + field);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse generic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String ref = req.arg(2);
        List<String> out = new ArrayList<>();
        if (ref.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int cnt = 44;
        String cur = from;
        while (out.size() < cnt) {
            List<String> iens = store.orderIens(ref);
            if (iens == null || iens.isEmpty()) {
                break;
            }
            for (String ien : iens) {
                if (out.size() >= cnt) {
                    break;
                }
                out.add(ien + "^" + nz(cur));
            }
            break;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse hasOptn(VistaRpc.RpcRequest req) {
        String option = req.arg(0);
        if (option.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse hasKey(VistaRpc.RpcRequest req) {
        String key = req.arg(0);
        if (key.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse npHasKey(VistaRpc.RpcRequest req) {
        String np = req.arg(0);
        String key = req.arg(1);
        if (np.isEmpty() || key.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse param(VistaRpc.RpcRequest req) {
        String aparam = req.arg(0);
        if (aparam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse params(VistaRpc.RpcRequest req) {
        String aparam = req.arg(0);
        List<String> out = new ArrayList<>();
        if (aparam.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse verSrv(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0.0.0.0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0.0.0.0");
    }

    private VistaRpc.RpcResponse userInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String name = store.get("VA200", nz(duz), "0");
        String nm = VistaGlobalStore.pieceOf(nz(name), "^", 1);
        StringBuilder sb = new StringBuilder();
        sb.append(nz(duz)).append('^').append(nm);
        for (int i = 3; i <= 19; i++) {
            sb.append('^');
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse popup(VistaRpc.RpcRequest req) {
        String ctrl = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ctrl.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse qv4dg(VistaRpc.RpcRequest req) {
        String dgrp = req.arg(0);
        if (dgrp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
    }

    private VistaRpc.RpcResponse acData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("OR100", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add(nz(store.get("OR100", dfn, "1")));
        out.add(nz(store.get("OR100", dfn, "2")));
        out.add(nz(store.get("OR100", dfn, "4")));
        out.add("");
        out.add(nz(store.get("OR100", dfn, "5")));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse addTop(VistaRpc.RpcRequest req) {
        String top = req.arg(0);
        if (top.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse compTest(VistaRpc.RpcRequest req) {
        String comm = req.arg(0);
        if (comm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dfn.isEmpty() || !store.exists("OR100", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse logIt(VistaRpc.RpcRequest req) {
        String fs = req.arg(0);
        if (fs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse ptEnter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse tErase(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}