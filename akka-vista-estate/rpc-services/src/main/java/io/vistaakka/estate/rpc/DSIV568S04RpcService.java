package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIV568S04RpcService implements VistaRpcService {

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
                "DSIV XPAR REPLACE INST",
                "DSIV XPD INSTALL LIST"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIV XPAR REPLACE INST" -> replaceInst(req, store);
            case "DSIV XPD INSTALL LIST" -> installList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not supported by DSIV568S04");
        };
    }

    // RPC: DSIV XPAR REPLACE INST  (REPL^DSIVXPR -> REPL^DSIVXPR1)
    // DATA = entity^parameter^currentInstance^newInstance
    private VistaRpc.RpcResponse replaceInst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST", "-1^No data supplied");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        String curInst = VistaGlobalStore.pieceOf(data, "^", 3);
        String newInst = VistaGlobalStore.pieceOf(data, "^", 4);
        if (entity.isEmpty() || param.isEmpty() || curInst.isEmpty() || newInst.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST",
                    "-1^Entity, parameter, current instance and new instance are required");
        }
        if (curInst.equals(newInst)) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST", "1^No change required");
        }
        // Validate the entity/parameter entry exists in the parameter store.
        String ien = findParamIen(store, entity, param);
        if (ien == null) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST",
                    "-1^Entity/parameter not found");
        }
        // Validate the current instance is present on the entry.
        String instances = store.get("XTV898951", ien, "INST");
        if (instances == null || instances.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST",
                    "-1^No instances defined for entity/parameter");
        }
        boolean found = false;
        String[] parts = instances.split("\\^", -1);
        for (String p : parts) {
            if (p.equals(curInst)) {
                found = true;
                break;
            }
        }
        if (!found) {
            return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST",
                    "-1^Current instance not found");
        }
        return VistaRpc.RpcResponse.single("DSIV XPAR REPLACE INST",
                "1^Instance " + curInst + " replaced with " + newInst);
    }

    private String findParamIen(VistaGlobalStore store, String entity, String param) {
        List<String> iens = store.orderIens("XTV898951");
        if (iens == null) {
            return null;
        }
        for (String ien : iens) {
            String ent = store.piece("XTV898951", ien, "0", 1);
            String par = store.piece("XTV898951", ien, "0", 2);
            if (entity.equals(ent) && param.equals(par)) {
                return ien;
            }
        }
        return null;
    }

    // RPC: DSIV XPD INSTALL LIST  (INSLIST^DSIVXPDU)
    // Params: DSIKID (build name/partial), DSIALL (0/1), DSISTAT (statuses, default 23)
    private VistaRpc.RpcResponse installList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dsikid = req.arg(0);
        String dsiall = req.arg(1);
        String dsistat = req.arg(2);
        if (dsistat == null || dsistat.isEmpty()) {
            dsistat = "23";
        }
        boolean all = "1".equals(dsiall);
        String name = buildName(dsikid, all);
        if (name.startsWith("-1")) {
            return VistaRpc.RpcResponse.array("DSIV XPD INSTALL LIST", List.of(name));
        }
        List<String> iens = store.orderIens("XPD");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIV XPD INSTALL LIST",
                    List.of("-1^No install entries found"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : iens) {
            String build = store.piece("XPD", ien, "0", 1);
            if (build == null || build.isEmpty()) {
                continue;
            }
            if (!name.isEmpty() && !build.startsWith(name)) {
                continue;
            }
            String stat = store.piece("XPD", ien, "0", 3);
            if (stat == null || stat.isEmpty()) {
                stat = "0";
            }
            if (!dsistat.contains(stat)) {
                continue;
            }
            String date = "";
            if ("3".equals(stat)) {
                String fm = store.piece("XPD", ien, "0", 4);
                if (fm != null && !fm.isEmpty()) {
                    date = VistaGlobalStore.formatFmDate(fm);
                }
            }
            out.add(ien + "^" + build + "^" + date);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIV XPD INSTALL LIST",
                    List.of("-1^No matching install entries"));
        }
        return VistaRpc.RpcResponse.array("DSIV XPD INSTALL LIST", out);
    }

    private String buildName(String dsikid, boolean all) {
        if (dsikid == null || dsikid.isEmpty()) {
            return "";
        }
        String name = dsikid;
        int star = name.indexOf('*');
        if (star >= 0) {
            if (all) {
                name = name.substring(0, star);
            } else {
                name = name.substring(0, star);
            }
        }
        return name;
    }
}