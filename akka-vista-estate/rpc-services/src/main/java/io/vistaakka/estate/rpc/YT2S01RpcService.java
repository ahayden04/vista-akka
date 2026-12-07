package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YT2S01RpcService implements VistaRpcService {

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
                "YTAPI ASI LISTER",
                "YTAPI ASI PNOTE",
                "YTAPI CLERK RESPONSES",
                "YTAPI GET ASI RESPONSES",
                "YTAPI GET INCOMPLETE",
                "YTAPI LISTALL",
                "YTAPI LISTONE",
                "YTAPI OUTNOTE",
                "YTAPI PRIVLEGE",
                "YTAPI TEST BATTERY",
                "YTAPI TEST BULLETIN",
                "YTQ ADMINS BOTH",
                "YTQ ALL ANSWERS",
                "YTQ ALL CHOICES",
                "YTQ ALLKEYS",
                "YTQ ASI LISTER",
                "YTQ ASI SIGNOK",
                "YTQ BATTC",
                "YTQ CAPIE",
                "YTQ CHOICETYPE DESCRIBE",
                "YTQ COPY TEST",
                "YTQ DISPLAY",
                "YTQ EXPORT",
                "YTQ EXPORTED MAIL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "YTAPI ASI LISTER" -> asiLister(req, store);
            case "YTAPI ASI PNOTE" -> asiPnote(req, store);
            case "YTAPI CLERK RESPONSES" -> clerkResponses(req, store);
            case "YTAPI GET ASI RESPONSES" -> getAsiResponses(req, store);
            case "YTAPI GET INCOMPLETE" -> getIncomplete(req, store);
            case "YTAPI LISTALL" -> inactive(rpc);
            case "YTAPI LISTONE" -> inactive(rpc);
            case "YTAPI OUTNOTE" -> outNote(req, store);
            case "YTAPI PRIVLEGE" -> privilege(req, store);
            case "YTAPI TEST BATTERY" -> testBattery(req, store);
            case "YTAPI TEST BULLETIN" -> testBulletin(req, store);
            case "YTQ ADMINS BOTH" -> adminsBoth(req, store);
            case "YTQ ALL ANSWERS" -> allAnswers(req, store);
            case "YTQ ALL CHOICES" -> allChoices(req, store);
            case "YTQ ALLKEYS" -> allKeys(req, store);
            case "YTQ ASI LISTER" -> asiListerQ(req, store);
            case "YTQ ASI SIGNOK" -> asiSignOk(req, store);
            case "YTQ BATTC" -> battc(req, store);
            case "YTQ CAPIE" -> capie(req, store);
            case "YTQ CHOICETYPE DESCRIBE" -> ctDescribe(req, store);
            case "YTQ COPY TEST" -> copyTest(req, store);
            case "YTQ DISPLAY" -> display(req, store);
            case "YTQ EXPORT" -> exportTest(req, store);
            case "YTQ EXPORTED MAIL" -> exportedMail(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse inactive(String rpc) {
        return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "THIS RPC IS NO LONGER ACTIVE"));
    }

    private VistaRpc.RpcResponse asiLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || !dfn.matches("\\d+") || parseIntSafe(dfn) < 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD DFN"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        int count = 0;
        for (String ien : store.orderIens("YSTX604")) {
            String c = store.piece("YSTX604", ien, "C", 1);
            if (dfn.equals(c)) {
                count++;
                String date = VistaGlobalStore.formatFmDate(store.get("YSTX604", ien, "0"));
                String cls = store.piece("YSTX604", ien, "0", 4);
                String spec = store.piece("YSTX604", ien, "0", 11);
                String esig = store.piece("YSTX604", ien, "0", 51);
                String inter = store.piece("YSTX604", ien, "0", 9);
                out.add(ien + "^" + date + "^" + cls + "^" + spec + "^" + esig + "^" + inter);
            }
        }
        if (out.size() > 1) {
            out.set(1, String.valueOf(count));
        } else {
            out.add(String.valueOf(count));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse asiPnote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD ASI IEN"));
        }
        if (!store.exists("YSTX604", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "ASI-TIU not fully ready"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "OK Progress Note created"));
    }

    private VistaRpc.RpcResponse clerkResponses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no code"));
        }
        String set = null;
        for (String ien : store.orderIens("YTT601")) {
            if (code.equals(store.piece("YTT601", ien, "B", 1))) {
                set = ien;
                break;
            }
        }
        if (set == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad code"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String item : store.orderIens("YTT601Q")) {
            String q = store.get("YTT601Q", item, "0");
            if (q != null && !q.isEmpty()) {
                out.add(item + "^" + q);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getAsiResponses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String dfn = req.arg(1);
        if (ien == null || ien.isEmpty() || !store.exists("YSTX604", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD IEN"));
        }
        String storedDfn = store.piece("YSTX604", ien, "0", 2);
        if (dfn == null || !dfn.equals(storedDfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD DFN MATCH"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add(".02^NAME^1^" + store.piece("YSTX604", ien, "0", 2));
        out.add(".51^ELECTRONICALLY SIGNED^1^" + store.piece("YSTX604", ien, "0", 51));
        for (String n : store.orderIens("YSTX60466D")) {
            String g = store.get("YSTX60466", n, "0");
            if (g != null && !g.isEmpty()) {
                String x = store.piece("YSTX604", ien, "0", parseIntSafe(n));
                out.add(n + "^" + VistaGlobalStore.pieceOf(g, "^", 2) + "^"
                        + VistaGlobalStore.pieceOf(g, "^", 8) + "^" + (x == null ? "" : x));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getIncomplete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String code = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no pt dfn"));
        }
        String ysCode = code;
        if (ysCode == null || ysCode.isEmpty()) {
            ysCode = "ERROR";
        }
        if (!ysCode.matches("\\d+")) {
            String found = null;
            String name = "";
            while (!(name = store.treeOrder("YTT", 1, "601", "B", name)).isEmpty()) {
                String ien = store.treeGet("YTT", "601", "B", name, "0");
                if (ysCode.equals(ien)) {
                    found = name;
                    break;
                }
            }
            ysCode = found == null ? "" : found;
        }
        if (ysCode.isEmpty() || store.treeData("YTT", "601", ysCode) == 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad test code"));
        }
        if (store.treeData("YTD", "601.4", dfn) == 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no inc for dfn"));
        }
        String clerk = "";
        String cname = "";
        while (!(cname = store.treeOrder("YTT", 1, "601", "B", cname)).isEmpty()) {
            String ien = store.treeGet("YTT", "601", "B", cname, "0");
            if ("CLERK".equals(ien)) {
                clerk = cname;
                break;
            }
        }
        String clerkN = clerk.isEmpty() ? "" : store.treePiece("YTD", 6, "601.4", dfn, "1", clerk, "0");
        if (store.treeData("YTD", "601.4", dfn, "1", ysCode) == 0 && !ysCode.equals(clerkN)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no data for test"));
        }
        String ent = ysCode.equals(clerkN) ? clerk : ysCode;
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add(nz(store.treeGet("YTD", "601.4", dfn, "1", ent, "0")));
        out.add(nz(store.treeGet("YTD", "601.4", dfn, "1", ent, "1")));
        out.add(nz(store.treeGet("YTD", "601.4", dfn, "1", ent, "2")));
        out.add(nz(store.treeGet("YTD", "601.4", dfn, "1", ent, "3")));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse outNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ys2 = req.arg(1);
        if (ys2 == null || ys2.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ysdata to outnote"));
        }
        String code = VistaGlobalStore.pieceOf(ys2, "^", 2);
        String ncode = null;
        for (String ien : store.orderIens("YTT601")) {
            if (code != null && code.equals(store.piece("YTT601", ien, "B", 1))) {
                ncode = ien;
                break;
            }
        }
        if (ncode == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no mh mult outcome code"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String n : store.orderIens("YTT6016")) {
            String line = store.get("YTT6016", ncode, "3,1," + n + ",0");
            if (line != null && !line.isEmpty()) {
                out.add(line);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse privilege(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD TEST CODE"));
        }
        if ("GAF".equals(code) || "ASI".equals(code)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "1^exempt test"));
        }
        if (store.exists("YTT60171", code)) {
            String key = store.piece("YTT60171", code, "0", 9);
            if (key == null || key.isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "1^exempt test"));
            }
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "1^user privileged"));
        }
        if (!store.exists("YTT601", code)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD TEST CODE"));
        }
        String type = store.piece("YTT601", code, "0", 9);
        if ("I".equals(type)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "1^interview"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "0^no access"));
    }

    private VistaRpc.RpcResponse testBattery(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String n = "";
        while (!(n = store.treeOrder("YTT", 1, "601", n)).isEmpty()) {
            if (parseIntSafe(n) <= 0) {
                continue;
            }
            String g = store.treeGet("YTT", "601", n, "0");
            if (g == null || !"B".equals(VistaGlobalStore.pieceOf(g, "^", 9))) {
                continue;
            }
            String a = store.treeGet("YTT", "601", n, "A");
            if (a == null) {
                a = "";
            }
            String trimmed;
            if (a.length() >= 14) {
                trimmed = a.substring(13, a.length() - 1);
            } else {
                trimmed = "";
            }
            if (trimmed.isEmpty()) {
                continue;
            }
            StringBuilder sb = new StringBuilder(VistaGlobalStore.pieceOf(g, "^", 1));
            for (String t : trimmed.split("\\^", -1)) {
                if (t.isEmpty()) {
                    break;
                }
                sb.append('^').append(store.treePiece("YTT", 1, "601", t, "0"));
            }
            out.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse testBulletin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String ord = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO DFN"));
        }
        if (ord == null || ord.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO ORD"));
        }
        String test = req.arg(2);
        if (test == null || test.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no tests"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "OK"));
    }

    private VistaRpc.RpcResponse adminsBoth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String complete = req.arg(1);
        if (dfn == null || !dfn.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad DFN"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no pt"));
        }
        if (!"Y".equals(complete) && !"N".equals(complete)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad complete flag"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String ien : store.orderIens("YTT60184")) {
            String g = store.get("YTT60184", ien, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            if (!complete.equals(VistaGlobalStore.pieceOf(g, "^", 9))) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(g, "^", 2);
            if (code == null || code.isEmpty()) {
                continue;
            }
            String dg = VistaGlobalStore.pieceOf(g, "^", 4);
            String rest = VistaGlobalStore.pieceOf(g, "^", 5) + "^" + VistaGlobalStore.pieceOf(g, "^", 6)
                    + "^" + VistaGlobalStore.pieceOf(g, "^", 7) + "^" + VistaGlobalStore.pieceOf(g, "^", 8);
            out.add(ien + "^" + code + "^" + dg + "^" + rest + "^" + VistaGlobalStore.pieceOf(g, "^", 10));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse allAnswers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ad = req.arg(0);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (!store.exists("YTT60185", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such reference"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String g = store.get("YTT60184", ad, "0");
        out.add(ad + "^" + VistaGlobalStore.pieceOf(g, "^", 1) + "^" + VistaGlobalStore.pieceOf(g, "^", 2)
                + "^" + VistaGlobalStore.pieceOf(g, "^", 3) + "^" + VistaGlobalStore.pieceOf(g, "^", 8));
        for (String qn : store.orderIens("YTT60185AC")) {
            String ans = store.get("YTT60185", qn, "0");
            if (ans != null && !ans.isEmpty()) {
                out.add(qn + "^1^" + VistaGlobalStore.pieceOf(ans, "^", 4));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse allChoices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String ct : store.orderIens("YTT601751")) {
            for (String seq : store.orderIens("YTT601751AC" + ct)) {
                for (String cda : store.orderIens("YTT601751AC" + ct + "," + seq)) {
                    String text = store.get("YTT60175", cda, "1");
                    out.add(ct + "^" + seq + "^" + cda + "^" + (text == null ? "" : text));
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse allKeys(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            ien = req.duz();
        }
        if (ien == null || ien.isEmpty() || !ien.matches("\\d+") || parseIntSafe(ien) < 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String k = "";
        while (!(k = store.treeOrder("VA", 1, "200", ien, "51", k)).isEmpty()) {
            if (parseIntSafe(k) <= 0) {
                continue;
            }
            String key = store.treeGet("DIC", "19.1", k, "0");
            if (key != null && !key.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(key, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse asiListerQ(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || !dfn.matches("\\d+") || parseIntSafe(dfn) < 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]^bad DFN"));
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("YSTX604")) {
            if (dfn.equals(store.piece("YSTX604", ien, "C", 1))) {
                count++;
                String date = VistaGlobalStore.formatFmDate(store.get("YSTX604", ien, "0"));
                String cls = store.piece("YSTX604", ien, "0", 4);
                String spec = store.piece("YSTX604", ien, "0", 11);
                String esig = store.piece("YSTX604", ien, "0", 51);
                String inter = store.piece("YSTX604", ien, "0", 9);
                out.add(ien + "=" + date + "^" + cls + "^" + spec + "^" + esig + "^" + inter + "^" + inter);
            }
        }
        out.add(0, "[DATA]^" + count);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse asiSignOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty() || !store.exists("YSTX604", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD IEN"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("1^OK TO SIGN");
        String cls = store.piece("YSTX604", ien, "0", 4);
        int clsN = parseIntSafe(cls) + 3;
        for (String n1 : store.orderIens("YSTX60466")) {
            String g = store.get("YSTX60466", n1, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String req8 = VistaGlobalStore.pieceOf(g, "^", 8);
            String clsField = VistaGlobalStore.pieceOf(g, "^", clsN);
            if (req8 != null && !req8.isEmpty() && clsField != null && !clsField.isEmpty()) {
                String fld = VistaGlobalStore.pieceOf(g, "^", 3);
                String val = store.piece("YSTX604", ien, "0", parseIntSafe(fld));
                if (val == null || val.isEmpty()) {
                    out.add(g);
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse battc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String sub : store.orderIens("YTT601781AC")) {
            String bid = store.piece("YTT601781", sub, "0", 3);
            String bname = store.piece("YTT60177", bid, "0", 2);
            if (bname == null || bname.isEmpty()) {
                continue;
            }
            for (String bats : store.orderIens("YTT60178AC")) {
                String conid = store.get("YTT60178", bid, "AC," + bats);
                if (conid == null || conid.isEmpty()) {
                    continue;
                }
                String g7 = store.get("YTT60178", conid, "0");
                out.add(VistaGlobalStore.pieceOf(g7, "^", 2) + "^" + bname + "^"
                        + VistaGlobalStore.pieceOf(g7, "^", 3) + "^" + VistaGlobalStore.pieceOf(g7, "^", 4)
                        + "^" + store.piece("YTT60178", conid, "0", 3));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse capie(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String filen = req.arg(0);
        String fields = req.arg(1);
        String iens = req.arg(2);
        if (filen == null || !filen.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD FILE N"));
        }
        if (fields == null || fields.isEmpty()) {
            fields = "**";
        }
        if ("*".equals(fields)) {
            fields = "**";
        }
        if (iens == null || !iens.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD IENS"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        String global = "FILE" + filen;
        if (store.exists(global, iens)) {
            String node = store.get(global, iens, "0");
            if (node != null && !node.isEmpty()) {
                out.add("0^RECORD^" + node);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ctDescribe(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String ct = req.arg(0);
        if (ct == null || ct.isEmpty() || !store.exists("YTT601751", ct)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ct ien"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String ctn : store.orderIens("YTT601751")) {
            String g = store.get("YTT601751", ctn, "0");
            if (g == null || g.isEmpty()) {
                continue;
            }
            String seq = VistaGlobalStore.pieceOf(g, "^", 2);
            String ch = VistaGlobalStore.pieceOf(g, "^", 3);
            String text = "";
            if (ch != null && ch.matches("\\d+")) {
                text = store.get("YTT60175", ch, "1");
            }
            out.add(ct + "^" + ctn + "^" + seq + "^" + ch + "^" + (text == null ? "" : text));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse copyTest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String oldName = req.arg(0);
        String newName = req.arg(1);
        if (oldName == null || oldName.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad orig"));
        }
        if (newName == null || newName.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "missing new name"));
        }
        if (!store.exists("YTT601", oldName)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad old test"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse display(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (int i = 0; i < 20; i++) {
            String id = req.arg(i);
            if (id == null || id.isEmpty()) {
                break;
            }
            String node = store.get("YTT60188", id, "0");
            if (node == null || node.isEmpty()) {
                out.add(id + "^[ERROR] bad id");
            } else {
                out.add(node);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse exportTest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no code"));
        }
        if (!store.exists("YTT601", code)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad test code"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse exportedMail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        for (String n : store.orderIens("XM")) {
            String subj = store.get("XM", n, "SUBJ");
            if (subj != null && subj.startsWith("EXPORT OF")) {
                String date = store.get("XM", n, "DATE");
                out.add(n + "^" + subj + "^" + (date == null ? "" : VistaGlobalStore.pieceOf(date, "^", 1)));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
