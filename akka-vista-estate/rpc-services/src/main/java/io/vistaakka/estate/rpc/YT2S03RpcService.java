package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YT2S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "YT";
    }

    @Override
    public int packageIen() {
        return 2;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "YTAPI SHOWIT",
                "YTQ CHOICES",
                "YTQ GET SCALES",
                "YTQ GET SCRATCH",
                "YTQ GET SCRATCH SCORES",
                "YTQ KILL SCRATCH",
                "YTQ QUESTALL",
                "YTQ SECTION",
                "YTQ SKIP",
                "YTQ TSLIST",
                "YTQREST QADMIN",
                "YTQREST QENTRY",
                "YTQREST QSTAFF",
                "YTAPI ASI SAVE DATA",
                "YTAPI ASI SIGNER",
                "YTAPI NEW ASI",
                "YTAPI PREVIEW",
                "YTAPI SAVE INCOMPLETES",
                "YTAPI SAVE TEST COMMENT",
                "YTAPI SAVEIT",
                "YTQ ADMIN DELETE",
                "YTQ ADMIN SAVE",
                "YTQ BATTDEL",
                "YTQ CHOICE ADD");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "no rpc name");
        }
        return switch (rpc) {
            case "YTAPI SHOWIT" -> showIt(req, store);
            case "YTQ CHOICES" -> choices(req, store);
            case "YTQ GET SCALES" -> getScales(req, store);
            case "YTQ GET SCRATCH" -> getScratch(req, store);
            case "YTQ GET SCRATCH SCORES" -> getScratchScores(req, store);
            case "YTQ KILL SCRATCH" -> killScratch(req, store);
            case "YTQ QUESTALL" -> questAll(req, store);
            case "YTQ SECTION" -> section(req, store);
            case "YTQ SKIP" -> skip(req, store);
            case "YTQ TSLIST" -> tsList(req, store);
            case "YTQREST QADMIN" -> restFront(req, "QADMIN");
            case "YTQREST QENTRY" -> restFront(req, "QENTRY");
            case "YTQREST QSTAFF" -> restFront(req, "QSTAFF");
            case "YTAPI ASI SAVE DATA" -> asiSaveData(req, store);
            case "YTAPI ASI SIGNER" -> asiSigner(req, store);
            case "YTAPI NEW ASI" -> newAsi(req, store);
            case "YTAPI PREVIEW" -> preview(req, store);
            case "YTAPI SAVE INCOMPLETES" -> saveIncompletes(req, store);
            case "YTAPI SAVE TEST COMMENT" -> saveTestComment(req, store);
            case "YTAPI SAVEIT" -> saveIt(req, store);
            case "YTQ ADMIN DELETE" -> adminDelete(req, store);
            case "YTQ ADMIN SAVE" -> adminSave(req, store);
            case "YTQ BATTDEL" -> battDel(req, store);
            case "YTQ CHOICE ADD" -> choiceAdd(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse showIt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String item = req.arg(1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        List<String> iens = store.searchByNamePrefix("YTT601", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        String set = iens.get(0);
        if (!item.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "item number not correct"));
        }
        String p = store.get("YTT601", set, "P");
        String line = code + "^" + VistaGlobalStore.pieceOf(p, "^", 1) + "^" + item;
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", line));
    }

    private VistaRpc.RpcResponse choices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        String testN = iens.get(0);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        Set<String> ctypes = new LinkedHashSet<>();
        for (String ic : store.orderIens("YTT60176")) {
            String qn = VistaGlobalStore.pieceOf(store.get("YTT60176", ic, "0"), "^", 4);
            if (qn.isEmpty()) {
                continue;
            }
            String ctyp = VistaGlobalStore.pieceOf(store.get("YTT60172", qn, "2"), "^", 3);
            if (!ctyp.isEmpty()) {
                ctypes.add(ctyp);
            }
        }
        for (String ctyp : ctypes) {
            for (String n1 : store.orderIens("YTT601751")) {
                for (String cda : store.orderIens("YTT60175")) {
                    String txt = store.get("YTT60175", cda, "1");
                    String leg = VistaGlobalStore.pieceOf(store.get("YTT60175", cda, "0"), "^", 2);
                    out.add(ctyp + "^" + n1 + "^" + cda + "^" + txt + "^" + leg);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getScales(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD CODE"));
        }
        String cn = iens.get(0);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        int g1 = 0;
        int s1 = 0;
        for (String gn : store.orderIens("YTT60186")) {
            for (String gien : store.orderIens("YTT60186")) {
                g1++;
                String gname = VistaGlobalStore.pieceOf(store.get("YTT60186", gien, "0"), "^", 1);
                String gseq = VistaGlobalStore.pieceOf(store.get("YTT60186", gien, "0"), "^", 3);
                out.add("Group" + g1 + "=" + gien + "^" + gname + "^" + gseq);
                for (String n1 : store.orderIens("YTT60187")) {
                    for (String calen : store.orderIens("YTT60187")) {
                        s1++;
                        out.add("Scale" + s1 + "=" + store.get("YTT60187", calen, "0"));
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getScratch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        String handle = req.arg(2);
        List<String> out = new ArrayList<>();
        out.add("[ERROR]");
        if (!dfn.matches("\\d+")) {
            out.add("bad ad num getscr");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            out.add("bad test num getscr");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String tn = iens.get(0);
        out.set(0, "[DATA]");
        for (String ien : store.orderIens("YTT60194")) {
            String g = store.get("YTT60194", ien, "0");
            if (!VistaGlobalStore.pieceOf(g, "^", 2).equals(dfn)) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(g, "^", 4).equals(tn)) {
                continue;
            }
            String qn = VistaGlobalStore.pieceOf(g, "^", 5);
            String val = VistaGlobalStore.pieceOf(g, "^", 6);
            String leg = VistaGlobalStore.pieceOf(g, "^", 7);
            String mc = VistaGlobalStore.pieceOf(g, "^", 8);
            String rdate = VistaGlobalStore.pieceOf(g, "^", 3);
            out.add(qn + "^" + val + "^" + leg + "^" + mc + "^" + rdate);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getScratchScores(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("[ERROR]");
        if (!dfn.matches("\\d+")) {
            out.add("bad ad num getscr");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            out.add("bad test num getscr");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, "[DATA]");
        for (String ien : store.orderIens("YTT60194")) {
            String g = store.get("YTT60194", ien, "0");
            if (!VistaGlobalStore.pieceOf(g, "^", 2).equals(dfn)) {
                continue;
            }
            String qn = VistaGlobalStore.pieceOf(g, "^", 5);
            String val = VistaGlobalStore.pieceOf(g, "^", 6);
            out.add("*" + qn + "~" + val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse killScratch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        if (!dfn.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad DFN killscr"));
        }
        if (code.isEmpty() || "0".equals(code)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]"));
        }
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad test num killscr"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse questAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        String testN = iens.get(0);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        int n3 = 0;
        for (String seqx : store.orderIens("YTT60176")) {
            for (String ic : store.orderIens("YTT60176")) {
                String qn = VistaGlobalStore.pieceOf(store.get("YTT60176", ic, "0"), "^", 4);
                if (qn.isEmpty()) {
                    continue;
                }
                n3++;
                String txt = store.get("YTT60176", ic, "1");
                out.add(qn + "^" + txt);
            }
        }
        out.add("NUMBER OF QUESTIONS=" + n3);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse section(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        String testN = iens.get(0);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String n1 : store.orderIens("YTT60181")) {
            String g = store.get("YTT60181", n1, "0");
            String q = VistaGlobalStore.pieceOf(g, "^", 3);
            if (!q.matches("\\d+")) {
                continue;
            }
            String tab = VistaGlobalStore.pieceOf(g, "^", 4);
            String sec = VistaGlobalStore.pieceOf(g, "^", 5);
            String disp = VistaGlobalStore.pieceOf(g, "^", 6);
            out.add(q + "^" + tab + "^" + sec + "^" + disp);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse skip(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        List<String> iens = store.searchByNamePrefix("YTT60171", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad code"));
        }
        String testN = iens.get(0);
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String n1 : store.orderIens("YTT60179")) {
            String g = store.get("YTT60179", n1, "0");
            String q = VistaGlobalStore.pieceOf(g, "^", 3);
            String k = VistaGlobalStore.pieceOf(g, "^", 4);
            if (q.matches("\\d+") && k.matches("\\d+")) {
                out.add(q + "^" + k);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String name : store.orderIens("YTT60171")) {
            if (name.startsWith("CAT-") || name.startsWith("CAD-")) {
                continue;
            }
            String ien = name;
            String g = store.get("YTT60171", ien, "18");
            String g1 = store.get("YTT60171", ien, "10");
            String g2 = store.get("YTT60171", ien, "11");
            String g3 = store.get("YTT60171", ien, "20");
            String g4 = store.get("YTT60171", ien, "23");
            String g5 = store.get("YTT60171", ien, "9");
            String g6 = store.get("YTT60171", ien, "19");
            String g7 = store.get("YTT60171", ien, "10.5");
            out.add(name + "=" + g + "^" + g1 + "^" + g2 + "^" + g3 + "^" + g4 + "^" + ien
                    + "^" + g5 + "^" + g6 + "^" + g7 + "^^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse restFront(VistaRpc.RpcRequest req, String controller) {
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("[DATA]", "controller=" + controller, "status=ok"));
    }

    private VistaRpc.RpcResponse asiSaveData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "BAD FIELD: missing IEN"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "OK ASI SAVE " + ien));
    }

    private VistaRpc.RpcResponse asiSigner(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String ien = req.arg(1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO SIG SENT"));
        }
        if (!ien.matches("\\d+") || "0".equals(ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO REC NUMBER"));
        }
        if (!store.exists("YSTX604", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "NO REC FOUND"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "1^ASI SIGNED"));
    }

    private VistaRpc.RpcResponse newAsi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "1"));
    }

    private VistaRpc.RpcResponse preview(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        if (!dfn.matches("\\d+") || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no such pt"));
        }
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "preview ok"));
    }

    private VistaRpc.RpcResponse saveIncompletes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String next = req.arg(1);
        String code = req.arg(2);
        String order = req.arg(3);
        if (!dfn.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no pt dfn"));
        }
        if (next.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no next"));
        }
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad test code"));
        }
        if (!order.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad ORDERED BY"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "saved ok"));
    }

    private VistaRpc.RpcResponse saveTestComment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String comment = req.arg(1);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "No test found"));
        }
        if (comment.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "No comment entered"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "Save ok"));
    }

    private VistaRpc.RpcResponse saveIt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String staff = req.arg(0);
        String code = req.arg(1);
        if (!staff.matches("\\d+") || !store.exists("VA200", staff)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no appro staff"));
        }
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "saved ok"));
    }

    private VistaRpc.RpcResponse adminDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (!ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad 601.84 IEN"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", ad + " deleted"));
    }

    private VistaRpc.RpcResponse adminSave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "created"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "updated " + ien));
    }

    private VistaRpc.RpcResponse battDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("YTT60177", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "bad BATTERY id"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[DATA]", "ok batt deleted"));
    }

    private VistaRpc.RpcResponse choiceAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String force = req.arg(0);
        String text = req.arg(1);
        String legacy = req.arg(2);
        if (text.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[ERROR]", "no choice text"));
        }
        List<String> existing = store.searchByNamePrefix("YTT60175", text, 1);
        if (!existing.isEmpty()) {
            String ien = existing.get(0);
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("[DATA]", ien + "^existed", text));
        }
        if (!force.startsWith("Y")) {
            List<String> up = store.searchByNamePrefix("YTT60175", text.toUpperCase(), 1);
            if (!up.isEmpty()) {
                String ien = up.get(0);
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("[DATA]", ien + "^question force", store.get("YTT60175", ien, "1")));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("[DATA]", "1^added", text + (legacy.isEmpty() ? "" : "^" + legacy)));
    }
}