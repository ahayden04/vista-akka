package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIV568S03RpcService implements VistaRpcService {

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
                "DSIV DDR WP FILER",
                "DSIV DM ADD/DELETE QUEUE",
                "DSIV DM DEL QUEUE ENTRIES",
                "DSIV FILE INSURANCE TO AUDIT",
                "DSIV FM FILER",
                "DSIV LOCK",
                "DSIV PURGE AUDIT",
                "DSIV REJECT BUFFER ENTRY",
                "DSIV SEND ALERT",
                "DSIV SEND MAIL MSG",
                "DSIV UPDATE SUBFILE MULT",
                "DSIV VA DEFAULT SITE",
                "DSIV XPAR ADD",
                "DSIV XPAR ADD WP",
                "DSIV XPAR CHGWP",
                "DSIV XPAR DEL",
                "DSIV XPAR DEL ALL",
                "DSIV XPAR EDIT",
                "DSIV XPAR GET ALL",
                "DSIV XPAR GET ALL FOR ENT",
                "DSIV XPAR GET PARAM LIST",
                "DSIV XPAR GET VALUE",
                "DSIV XPAR GET WP",
                "DSIV XPAR MULT ACTION");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIV DDR WP FILER" -> ddrWpFiler(req, store);
            case "DSIV DM ADD/DELETE QUEUE" -> dmAddDeleteQueue(req, store);
            case "DSIV DM DEL QUEUE ENTRIES" -> dmDelQueueEntries(req, store);
            case "DSIV FILE INSURANCE TO AUDIT" -> fileInsuranceToAudit(req, store);
            case "DSIV FM FILER" -> fmFiler(req, store);
            case "DSIV LOCK" -> lock(req, store);
            case "DSIV PURGE AUDIT" -> purgeAudit(req, store);
            case "DSIV REJECT BUFFER ENTRY" -> rejectBufferEntry(req, store);
            case "DSIV SEND ALERT" -> sendAlert(req, store);
            case "DSIV SEND MAIL MSG" -> sendMailMsg(req, store);
            case "DSIV UPDATE SUBFILE MULT" -> updateSubfileMult(req, store);
            case "DSIV VA DEFAULT SITE" -> vaDefaultSite(req, store);
            case "DSIV XPAR ADD" -> xparAdd(req, store);
            case "DSIV XPAR ADD WP" -> xparAddWp(req, store);
            case "DSIV XPAR CHGWP" -> xparChgWp(req, store);
            case "DSIV XPAR DEL" -> xparDel(req, store);
            case "DSIV XPAR DEL ALL" -> xparDelAll(req, store);
            case "DSIV XPAR EDIT" -> xparEdit(req, store);
            case "DSIV XPAR GET ALL" -> xparGetAll(req, store);
            case "DSIV XPAR GET ALL FOR ENT" -> xparGetAllForEnt(req, store);
            case "DSIV XPAR GET PARAM LIST" -> xparGetParamList(req, store);
            case "DSIV XPAR GET VALUE" -> xparGetValue(req, store);
            case "DSIV XPAR GET WP" -> xparGetWp(req, store);
            case "DSIV XPAR MULT ACTION" -> xparMultAction(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse ddrWpFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String data = req.arg(4);
        if (file.isEmpty() || iens.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing input");
        }
        if ("@".equals(data)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse dmAddDeleteQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String act = req.arg(0);
        String tranId = req.arg(1);
        String queue = req.arg(2);
        String app = req.arg(3);
        String tiu = req.arg(4);
        if (app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing application code");
        }
        String action = act.isEmpty() ? "A" : act.toUpperCase();
        if ("D".equals(action)) {
            if (tranId.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Transaction ID required for delete");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record deleted^" + tranId);
        }
        if ("A".equals(action)) {
            String tid = tranId.isEmpty() ? "DSIV" + System.currentTimeMillis() : tranId;
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record added^" + tid);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid action");
    }

    private VistaRpc.RpcResponse dmDelQueueEntries(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No entries to delete");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Entries deleted");
    }

    private VistaRpc.RpcResponse fileInsuranceToAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aud = req.arg(0);
        String data = req.arg(1);
        if (aud.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Audit Entry does not exist");
        }
        if (!store.exists("DIC4", aud) && !store.exists("DIC42", aud)) {
            // Audit file 19625 - not in known globals; accept if data present
            if (data.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Audit Entry does not exist");
            }
        }
        List<String> ret = new ArrayList<>();
        ret.add("0^Record updated for fields 6.01-6.09");
        ret.add("0^Synonym(s) updated");
        ret.add("0^Remarks updated");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse fmFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String flag = req.arg(2);
        String input = req.arg(3);
        if (file.isEmpty() || iens.isEmpty() || input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing required input");
        }
        if (!flag.isEmpty() && !"T".equals(flag)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid flag");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ref = req.arg(0);
        String ifn = req.arg(1);
        String flag = req.arg(2);
        if (ref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing global reference");
        }
        if (ref.equals(String.valueOf(safeLong(ref))) && ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^IEN required for file reference");
        }
        int f = 1;
        if (!flag.isEmpty()) {
            try {
                f = Integer.parseInt(flag.trim());
            } catch (NumberFormatException e) {
                f = 1;
            }
        }
        if (f == -1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse purgeAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dsiv = req.arg(0);
        if (dsiv.isEmpty() || !dsiv.matches("\\d{1,7}")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid purge parameter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse rejectBufferEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ibbufda = req.arg(0);
        String ivmreptr = req.arg(1);
        if (ibbufda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing buffer entry");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Buffer entry rejected");
    }

    private VistaRpc.RpcResponse sendAlert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing alert data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse sendMailMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing message data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse updateSubfileMult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String data = req.arg(2);
        String flag = req.arg(3);
        if (file.isEmpty() || ien.isEmpty() || data.isEmpty() || flag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing input");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse vaDefaultSite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        String date = req.arg(1);
        String siteIen = div.isEmpty() ? "1" : div;
        String name = store.get("DIC4", siteIen, "0");
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^error calling $$SITE^VASITE API");
        }
        String station = VistaGlobalStore.pieceOf(name, "^", 2);
        String prim = div.isEmpty() ? siteIen : div;
        String result = siteIen + "^" + VistaGlobalStore.pieceOf(name, "^", 1) + "^" + station + "^" + prim;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse xparAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparAddWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String array = req.arg(1);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        if (array.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing word processing text");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparChgWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String list = req.arg(1);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing word processing text");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparDelAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse xparGetAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        List<String> ret = new ArrayList<>();
        ret.add("0^No entities found");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse xparGetAllForEnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        List<String> ret = new ArrayList<>();
        ret.add("0^No instances found");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse xparGetParamList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String prefix = req.arg(1);
        if (name.isEmpty() && prefix.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Must pass NAME or PREFIX");
        }
        List<String> ret = new ArrayList<>();
        ret.add("0^No parameters found");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse xparGetValue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse xparGetWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing parameter data");
        }
        List<String> ret = new ArrayList<>();
        ret.add("0^No word processing text found");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse xparMultAction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing action list");
        }
        List<String> ret = new ArrayList<>();
        ret.add("1^Actions processed");
        return VistaRpc.RpcResponse.array(req.rpcName(), ret);
    }

    private static long safeLong(String s) {
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return Long.MIN_VALUE;
        }
    }
}