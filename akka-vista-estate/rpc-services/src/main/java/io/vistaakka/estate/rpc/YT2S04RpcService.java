package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class YT2S04RpcService implements VistaRpcService {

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
            "YTQ CHOICE ORPHAN DELETE",
            "YTQ CHOICEIDENT",
            "YTQ CHOICETYPE ADD",
            "YTQ CHOICETYPE DELETE",
            "YTQ CHOICETYPE ORPHAN DELETE",
            "YTQ CONSULT CREATE",
            "YTQ DELETE ENTRY",
            "YTQ DELETE SCALES AND GROUP",
            "YTQ DELETE TEST",
            "YTQ HL7",
            "YTQ LEGACY REPORT",
            "YTQ LEGCR",
            "YTQ PN CREATE",
            "YTQ PURGE",
            "YTQ RULEDEL",
            "YTQ SAVE",
            "YTQ SAVE ADMIN",
            "YTQ SCORE SAVE",
            "YTQ SET ANSWER",
            "YTQ SET ANSWER ALL",
            "YTQ SET NATIONAL",
            "YTQ SET SCRATCH",
            "YTQ TEST ADD",
            "YTQ USERQ"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "YTQ CHOICE ORPHAN DELETE" -> orphanChoiceDelete(rpc, store);
            case "YTQ CHOICEIDENT" -> choiceIdent(rpc, req, store);
            case "YTQ CHOICETYPE ADD" -> choiceTypeAdd(rpc, req, store);
            case "YTQ CHOICETYPE DELETE" -> choiceTypeDelete(rpc, req, store);
            case "YTQ CHOICETYPE ORPHAN DELETE" -> orphanChoiceTypeDelete(rpc, store);
            case "YTQ CONSULT CREATE" -> consultCreate(rpc, req, store);
            case "YTQ DELETE ENTRY" -> deleteEntry(rpc, req, store);
            case "YTQ DELETE SCALES AND GROUP" -> deleteScalesGroup(rpc, req, store);
            case "YTQ DELETE TEST" -> deleteTest(rpc, req, store);
            case "YTQ HL7" -> hl7(rpc, req, store);
            case "YTQ LEGACY REPORT" -> legacyReport(rpc, req, store);
            case "YTQ LEGCR" -> legcr(rpc, req, store);
            case "YTQ PN CREATE" -> pnCreate(rpc, req, store);
            case "YTQ PURGE" -> purge(rpc, req, store);
            case "YTQ RULEDEL" -> ruleDel(rpc, req, store);
            case "YTQ SAVE" -> save(rpc, req, store);
            case "YTQ SAVE ADMIN" -> saveAdmin(rpc, req, store);
            case "YTQ SCORE SAVE" -> scoreSave(rpc, req, store);
            case "YTQ SET ANSWER" -> setAnswer(rpc, req, store);
            case "YTQ SET ANSWER ALL" -> setAnswerAll(rpc, req, store);
            case "YTQ SET NATIONAL" -> setNational(rpc, req, store);
            case "YTQ SET SCRATCH" -> setScratch(rpc, req, store);
            case "YTQ TEST ADD" -> testAdd(rpc, req, store);
            case "YTQ USERQ" -> userQ(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse orphanChoiceDelete(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("none");
        for (String ien : store.orderIens("YTT60175")) {
            if (ien == null || ien.isEmpty()) continue;
            String act = store.get("YTT601751", ien, "ACT");
            if (act == null || act.isEmpty()) {
                out.add(ien);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse choiceIdent(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ct = req.arg(0);
        if (ct == null || !ct.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad CT"));
        }
        if (!store.exists("YTT601751", ct)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", ct + "^not found"));
        }
        String id = req.arg(1);
        if (!"1".equals(id) && !"0".equals(id) && !"N".equals(id)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad id"));
        }
        String existing = store.get("YTT60189", ct, "B");
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "edited"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "added"));
    }

    private VistaRpc.RpcResponse choiceTypeAdd(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> choices = new ArrayList<>();
        for (int i = 0; ; i++) {
            String c = req.arg(i);
            if (c == null || c.isEmpty()) break;
            choices.add(c);
        }
        if (choices.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no choice list"));
        }
        for (String c : choices) {
            if (!store.exists("YTT60175", c)) {
                return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad choice in list/" + c));
            }
        }
        int max = 0;
        for (String ien : store.orderIens("YTT601751")) {
            try { max = Math.max(max, Integer.parseInt(ien)); } catch (NumberFormatException ignored) { }
        }
        int newCt = max + 1;
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", newCt + "^added"));
    }

    private VistaRpc.RpcResponse choiceTypeDelete(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ct = req.arg(0);
        if (ct == null || ct.isEmpty() || !store.exists("YTT601751", ct)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ct"));
        }
        List<String> inUse = new ArrayList<>();
        for (String q : store.orderIens("YTT60172")) {
            String act = store.get("YTT60172", q, "ACT");
            if (act != null && act.contains(ct)) {
                inUse.add(q);
            }
        }
        if (!inUse.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("[ERROR]");
            out.addAll(inUse);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", ct + " deleted"));
    }

    private VistaRpc.RpcResponse orphanChoiceTypeDelete(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add("none");
        for (String ct : store.orderIens("YTT601751")) {
            if (ct == null || ct.isEmpty()) continue;
            boolean referenced = false;
            for (String q : store.orderIens("YTT60172")) {
                String act = store.get("YTT60172", q, "ACT");
                if (act != null && act.contains(ct)) { referenced = true; break; }
            }
            if (!referenced) {
                out.add(ct);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse consultCreate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || ad.isEmpty() || !store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad"));
        }
        String hosp = store.piece("YTT60184", ad, "0", 11);
        if (hosp == null || hosp.isEmpty() || "0".equals(hosp)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no location"));
        }
        String con = req.arg(1);
        if (con == null || con.isEmpty() || !store.exists("GMR123", con)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad consult/request"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "consult created"));
    }

    private VistaRpc.RpcResponse deleteEntry(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileStr = req.arg(0);
        int file;
        try { file = Integer.parseInt(fileStr); } catch (NumberFormatException e) { file = 0; }
        if (file < 601 || file > 630) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO FILE NUMBER"));
        }
        String ien = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD IEN"));
        }
        String global = "YTT" + file;
        if (!store.exists(global, ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "ENTRY NOT FOUND"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse deleteScalesGroup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty() || !store.exists("YTT60186", id)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad id"));
        }
        int count = 0;
        for (String s : store.orderIens("YTT60187")) {
            String ac = store.get("YTT60187", s, "AC");
            if (ac != null && ac.contains(id)) count++;
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", count + " scales deleted"));
    }

    private VistaRpc.RpcResponse deleteTest(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO code"));
        }
        String testIen = null;
        for (String ien : store.orderIens("YTT60171")) {
            String b = store.get("YTT60171", ien, "B");
            if (b != null && b.equals(code)) { testIen = ien; break; }
        }
        if (testIen == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad code"));
        }
        String hasOp = store.piece("YTT60171", testIen, "2", 5);
        if ("Y".equals(hasOp)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "has been operational"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse hl7(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (!store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such reference"));
        }
        String dup = store.piece("YTT60184", ad, "2", 1);
        if ("S".equals(dup)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", ad + " is dup"));
        }
        String ins = store.piece("YTT60184", ad, "0", 3);
        String sendFlag = store.piece("YTT60171", ins, "8", 4);
        if (!"Y".equals(sendFlag)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "ins not to be sent"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "hl7 sent"));
    }

    private VistaRpc.RpcResponse legacyReport(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (!store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such reference"));
        }
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        StringBuilder sb = new StringBuilder();
        for (String qn : store.orderIens("YTT60185")) {
            String ac = store.get("YTT60185", qn, "AC");
            if (ac == null || !ac.contains(ad)) continue;
            String ci = store.piece("YTT60185", qn, "0", 4);
            if (ci == null || !ci.matches("\\d+")) continue;
            String lg = store.piece("YTT60175", ci, "0", 2);
            if (lg == null || lg.isEmpty()) lg = " ";
            sb.append(lg);
            if (sb.length() == 200) {
                out.add(sb.toString());
                sb.setLength(0);
            }
        }
        if (sb.length() > 0) out.add(sb.toString());
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse legcr(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        String adate = req.arg(2);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such pt"));
        }
        if (code == null || code.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "INCORRECT TEST CODE"));
        }
        if (adate == null || adate.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad date needs DT"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "scored"));
    }

    private VistaRpc.RpcResponse pnCreate(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || ad.isEmpty() || !store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad"));
        }
        String hosp = store.piece("YTT60184", ad, "0", 11);
        if (hosp == null || hosp.isEmpty() || "0".equals(hosp)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no location"));
        }
        String ins = store.piece("YTT60184", ad, "0", 2);
        String pnOk = store.piece("YTT60171", ins, "28", 1);
        if ("N".equals(pnOk)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "no note for this test"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "pn created"));
    }

    private VistaRpc.RpcResponse purge(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileStr = req.arg(0);
        int file;
        try { file = Integer.parseInt(fileStr); } catch (NumberFormatException e) { file = 0; }
        if (file < 601 || file > 605) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "BAD FILE N"));
        }
        String ien = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such record"));
        }
        String global = "YTT" + file;
        if (!store.exists(global, ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no such record"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "record " + ien + " of " + file + " deleted"));
    }

    private VistaRpc.RpcResponse ruleDel(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty() || !store.exists("YTT60182", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad rule id"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "ok deleted"));
    }

    private VistaRpc.RpcResponse save(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fileStr = req.arg(0);
        int file;
        try { file = Integer.parseInt(fileStr); } catch (NumberFormatException e) { file = 0; }
        if (file < 601 || file > 605) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad filen"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "saved"));
    }

    private VistaRpc.RpcResponse saveAdmin(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien != null && !ien.isEmpty() && !store.exists("YTT60184", ien)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ien"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "saved"));
    }

    private VistaRpc.RpcResponse scoreSave(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (!store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "ad not found"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]"));
    }

    private VistaRpc.RpcResponse setAnswer(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        String qn = req.arg(1);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (qn == null || !qn.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad quest num"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "answer saved"));
    }

    private VistaRpc.RpcResponse setAnswerAll(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ad = req.arg(0);
        if (ad == null || !ad.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ad num"));
        }
        if (!store.exists("YTT60184", ad)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "NO Admin set"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "answers saved"));
    }

    private VistaRpc.RpcResponse setNational(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nat = req.arg(0);
        String y1 = (nat == null || nat.isEmpty()) ? "" : nat.substring(0, 1);
        if (!"Y".equals(y1) && !"N".equals(y1)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "no/BAD setting"));
        }
        if ("N".equals(y1)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "local editing set"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "national editing set"));
    }

    private VistaRpc.RpcResponse setScratch(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        if (dfn == null || !dfn.matches("\\d+")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad DFN setscr"));
        }
        String testIen = null;
        if (code != null && !code.isEmpty()) {
            for (String ien : store.orderIens("YTT60171")) {
                String b = store.get("YTT60171", ien, "B");
                if (b != null && b.equals(code)) { testIen = ien; break; }
            }
        }
        if (testIen == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad test num setcr"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", "scratch saved"));
    }

    private VistaRpc.RpcResponse testAdd(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code == null || code.length() > 50 || code.length() < 3) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", "bad ins name"));
        }
        for (String ien : store.orderIens("YTT60171")) {
            String b = store.get("YTT60171", ien, "B");
            if (b != null && b.equals(code)) {
                return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]", ien + "^duplicate"));
            }
        }
        int max = 0;
        for (String ien : store.orderIens("YTT60171")) {
            try { max = Math.max(max, Integer.parseInt(ien)); } catch (NumberFormatException ignored) { }
        }
        int newIen = max + 1;
        return VistaRpc.RpcResponse.array(rpc, List.of("[DATA]", newIen + "^added"));
    }

    private VistaRpc.RpcResponse userQ(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) duz = req.duz();
        if (duz == null) duz = "";
        String name = store.piece("VA200", duz, "0", 1);
        if (name == null) name = "";
        List<String> out = new ArrayList<>();
        out.add("[DATA]");
        out.add(name + "^" + duz);
        String key = req.arg(1);
        if (key == null || key.isEmpty()) {
            out.add("");
        } else {
            out.add("0^lacks " + key);
        }
        out.add(req.site() + "^" + VistaGlobalStore.formatFmDate(""));
        String title = req.arg(2);
        if (title == null || title.isEmpty()) {
            out.add("^no title sent");
        } else {
            out.add("0^cosigner not required");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }
}