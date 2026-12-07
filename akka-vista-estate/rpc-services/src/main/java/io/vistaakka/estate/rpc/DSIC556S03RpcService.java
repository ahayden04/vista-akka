package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIC556S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIC";
    }

    @Override
    public int packageIen() {
        return 556;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIC DPT GET ID",
                "DSIC ACTIVE USER LIST",
                "DSIC ADD PROBLEM",
                "DSIC CPT ACTIVE/VALIDATE",
                "DSIC CPT FIND",
                "DSIC CPT GET MODIFIER LIST",
                "DSIC DDR DELETE ENTRY",
                "DSIC DDR UPDATE FILE",
                "DSIC DDR UPDATE SUBFILE",
                "DSIC DDR WP FILER",
                "DSIC DM ADD/DELETE QUEUE",
                "DSIC DM GET STATUS",
                "DSIC FM DINUM",
                "DSIC FM FILER",
                "DSIC FM VERIFY FIELD",
                "DSIC FM VERIFY FILE",
                "DSIC ICD9 GET LIST",
                "DSIC LOCK",
                "DSIC PX PRIMARY",
                "DSIC SEND ALERT",
                "DSIC SEND MAIL MSG",
                "DSIC TIU GET RECORD TEXT",
                "DSIC UPDATE PROBLEM",
                "DSIC VA DEFAULT SITE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIC DPT GET ID" -> dptGetId(req, store);
            case "DSIC ACTIVE USER LIST" -> activeUserList(req, store);
            case "DSIC ADD PROBLEM" -> addProblem(req, store);
            case "DSIC CPT ACTIVE/VALIDATE" -> cptActive(req, store);
            case "DSIC CPT FIND" -> cptFind(req, store);
            case "DSIC CPT GET MODIFIER LIST" -> cptModifierList(req, store);
            case "DSIC DDR DELETE ENTRY" -> ddrDelete(req, store);
            case "DSIC DDR UPDATE FILE" -> ddrUpdateFile(req, store);
            case "DSIC DDR UPDATE SUBFILE" -> ddrUpdateSubfile(req, store);
            case "DSIC DDR WP FILER" -> ddrWpFiler(req, store);
            case "DSIC DM ADD/DELETE QUEUE" -> dmAddDeleteQueue(req, store);
            case "DSIC DM GET STATUS" -> dmGetStatus(req, store);
            case "DSIC FM DINUM" -> fmDinum(req, store);
            case "DSIC FM FILER" -> fmFiler(req, store);
            case "DSIC FM VERIFY FIELD" -> fmVerifyField(req, store);
            case "DSIC FM VERIFY FILE" -> fmVerifyFile(req, store);
            case "DSIC ICD9 GET LIST" -> icd9GetList(req, store);
            case "DSIC LOCK" -> lock(req, store);
            case "DSIC PX PRIMARY" -> pxPrimary(req, store);
            case "DSIC SEND ALERT" -> sendAlert(req, store);
            case "DSIC SEND MAIL MSG" -> sendMailMsg(req, store);
            case "DSIC TIU GET RECORD TEXT" -> tiuGetRecordText(req, store);
            case "DSIC UPDATE PROBLEM" -> updateProblem(req, store);
            case "DSIC VA DEFAULT SITE" -> vaDefaultSite(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse dptGetId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String isssn = req.arg(1);
        String vaptyp = req.arg(2);
        if (pat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient received");
        }
        String ssn = store.piece("DPT", pat, "0", 9);
        if (ssn == null || ssn.isEmpty()) {
            ssn = isssn;
        }
        if (ssn == null || ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No SSN on file");
        }
        String dashed = ssn.length() == 9
                ? ssn.substring(0, 3) + "-" + ssn.substring(3, 5) + "-" + ssn.substring(5)
                : ssn;
        String brief = ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn;
        String typ = vaptyp.isEmpty() ? "VA" : vaptyp;
        return VistaRpc.RpcResponse.single(req.rpcName(), dashed + "^" + brief + "^" + typ);
    }

    private VistaRpc.RpcResponse activeUserList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = val.isEmpty() ? store.orderIens("VA200")
                : store.searchByNamePrefix("VA200", val, 100);
        int n = 0;
        for (String ien : iens) {
            String name = store.get("VA200", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            String term = store.piece("VA200", ien, "0", 9);
            if ("1".equals(term)) {
                continue;
            }
            n++;
            String p2 = VistaGlobalStore.pieceOf(name, "^", 1);
            String p3 = store.piece("VA200", ien, "20", 1);
            String p4 = store.piece("VA200", ien, "20", 2);
            String p5 = store.piece("VA200", ien, "0", 2);
            String p6 = store.piece("VA200", ien, "0", 3);
            String p7 = store.piece("VA200", ien, "8", 1);
            String p8 = store.piece("VA200", ien, "29", 1);
            String p9 = store.piece("VA200", ien, "16", 1);
            lines.add(n + "^" + ien + "^" + p2 + "^" + p3 + "^" + p4 + "^" + p5
                    + "^" + p6 + "^" + p7 + "^" + p8 + "^" + p9);
        }
        if (lines.isEmpty()) {
            lines.add("1^-1^No active users found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse addProblem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data received");
        }
        String patient = VistaGlobalStore.pieceOf(data, "^", 1);
        String narrative = VistaGlobalStore.pieceOf(data, "^", 2);
        String provider = VistaGlobalStore.pieceOf(data, "^", 3);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not defined");
        }
        if (narrative.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Narrative not defined");
        }
        if (provider.isEmpty()) {
            provider = req.duz();
        }
        if (!store.exists("DPT", patient)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String newIen = String.valueOf(store.orderIens("GMPL").size() + 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + newIen);
    }

    private VistaRpc.RpcResponse cptActive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String cdt = req.arg(1);
        String src = req.arg(2);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT code received");
        }
        String ien = findCptIen(store, code);
        if (ien == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Code not found");
        }
        String inactive = store.piece("DIC4", ien, "0", 4);
        if (inactive != null && !inactive.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Code inactive");
        }
        if ("0".equals(src) || src.isEmpty()) {
            String lvl = store.piece("DIC4", ien, "0", 3);
            if ("3".equals(lvl)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Level III code not accepted");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + code);
    }

    private VistaRpc.RpcResponse cptFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = val.isEmpty() ? store.orderIens("DIC4")
                : store.searchByNamePrefix("DIC4", val, 100);
        int n = 0;
        for (String ien : iens) {
            String node = store.get("DIC4", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String inactive = VistaGlobalStore.pieceOf(node, "^", 4);
            if (inactive != null && !inactive.isEmpty()) {
                continue;
            }
            n++;
            String p1 = VistaGlobalStore.pieceOf(node, "^", 1);
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            lines.add(n + "^" + ien + "^" + p1 + "^" + p2);
        }
        if (lines.isEmpty()) {
            lines.add("1^-1^No CPT codes found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cptModifierList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String cdt = req.arg(1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^No CPT code received"));
        }
        String ien = findCptIen(store, code);
        if (ien == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^Code not found"));
        }
        List<String> lines = new ArrayList<>();
        List<String> mods = store.orderIens("DIC42");
        int n = 0;
        for (String mod : mods) {
            String node = store.get("DIC42", mod, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if (!cdt.isEmpty()) {
                String inactive = VistaGlobalStore.pieceOf(node, "^", 4);
                if (inactive != null && !inactive.isEmpty()) {
                    continue;
                }
            }
            n++;
            String p1 = VistaGlobalStore.pieceOf(node, "^", 1);
            String p2 = VistaGlobalStore.pieceOf(node, "^", 2);
            lines.add(n + "^" + p1 + "^" + p2 + "^" + mod);
        }
        if (lines.isEmpty()) {
            lines.add("1^-1^No modifiers found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0^File number required"));
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0^IENS required"));
        }
        String ien = VistaGlobalStore.pieceOf(iens, ",", 1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0^Invalid IENS"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1^"));
    }

    private VistaRpc.RpcResponse ddrUpdateFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String data = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^File number required"));
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^No data received"));
        }
        String newIen = String.valueOf(store.orderIens("DIC4").size() + 1);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1^" + newIen));
    }

    private VistaRpc.RpcResponse ddrUpdateSubfile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String data = req.arg(2);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^File number required"));
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^IENS required"));
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^No data received"));
        }
        String parent = VistaGlobalStore.pieceOf(iens, ",", 1);
        String newIen = String.valueOf(store.orderIens("DIC4").size() + 1);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1^" + newIen + "," + parent + ","));
    }

    private VistaRpc.RpcResponse ddrWpFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String data = req.arg(4);
        if (file.isEmpty() || iens.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^File, IENS and field required"));
        }
        if (data == null) {
            data = "";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1^"));
    }

    private VistaRpc.RpcResponse dmAddDeleteQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String act = req.arg(0);
        String tranid = req.arg(1);
        String queue = req.arg(2);
        String app = req.arg(3);
        if (act.isEmpty()) {
            act = "A";
        }
        if (app.isEmpty()) {
            app = "DM";
        }
        if ("D".equals(act)) {
            if (tranid.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Transaction ID required for delete");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record deleted^" + tranid);
        }
        if ("DM".equals(app) && tranid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Transaction ID required for DocManager");
        }
        String id = tranid.isEmpty() ? String.valueOf(store.orderIens("ORD10143").size() + 1) : tranid;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record added^" + id);
    }

    private VistaRpc.RpcResponse dmGetStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tranid = req.arg(0);
        String which = req.arg(1);
        String del = req.arg(2);
        String app = req.arg(3);
        if (app.isEmpty()) {
            app = "DM";
        }
        List<String> lines = new ArrayList<>();
        if (!tranid.isEmpty()) {
            String status = store.piece("ORD10143", tranid, "0", 2);
            if (status == null || status.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                        List.of("1^-1^Transaction not found: " + tranid));
            }
            lines.add("1^" + tranid + "^" + status);
            lines.add("2^$END");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (which.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("1^-1^Either TRANID or WHICH required"));
        }
        int n = 0;
        for (String ien : store.orderIens("ORD10143")) {
            String status = store.piece("ORD10143", ien, "0", 2);
            if (status == null || status.isEmpty()) {
                continue;
            }
            if (!"A".equals(which) && !which.contains(status)) {
                continue;
            }
            n++;
            lines.add(n + "^" + ien + "^" + status);
        }
        if (lines.isEmpty()) {
            lines.add("1^-1^No transactions found");
        } else {
            lines.add((n + 1) + "^$END");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fmDinum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String val = req.arg(2);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File number required");
        }
        if (ien.isEmpty() && val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Either IEN or VAL required");
        }
        if (!ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Lookup value not found: " + val);
    }

    private VistaRpc.RpcResponse fmFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String input = req.arg(3);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^File number required"));
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^IENS required"));
        }
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^No input received"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^1^"));
    }

    private VistaRpc.RpcResponse fmVerifyField(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File number required");
        }
        if (field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Field number required");
        }
        if (!isNumeric(file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid file number");
        }
        if (!isNumeric(field)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid field number");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), field);
    }

    private VistaRpc.RpcResponse fmVerifyFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^File number required");
        }
        if (!isNumeric(file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid file number");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), file);
    }

    private VistaRpc.RpcResponse icd9GetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lookup = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = lookup.isEmpty() ? store.orderIens("DIC49")
                : store.searchByNamePrefix("DIC49", lookup, 100);
        int n = 0;
        for (String ien : iens) {
            String node = store.get("DIC49", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            n++;
            String code = VistaGlobalStore.pieceOf(node, "^", 1);
            String desc = VistaGlobalStore.pieceOf(node, "^", 3);
            lines.add(n + "^" + ien + "^" + code + "^" + desc);
        }
        if (lines.isEmpty()) {
            lines.add("1^-1^No ICD9 codes found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ref = req.arg(0);
        String ifn = req.arg(1);
        String flag = req.arg(2);
        if (ref.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Reference required");
        }
        if (isNumeric(ref) && ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^IEN required for file reference");
        }
        int f = flag.isEmpty() ? 1 : parseIntSafe(flag, 1);
        if (f == -1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse pxPrimary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Visit ien received");
        }
        String diag = store.piece("SC", ien, "0", 1);
        String prov = store.piece("SC", ien, "0", 2);
        if (diag == null || diag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No primary diagnosis found");
        }
        String desc = store.piece("DIC49", diag, "0", 3);
        String provName = store.piece("VA200", prov, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                desc + "^" + diag + "^" + prov + "^" + provName);
    }

    private VistaRpc.RpcResponse sendAlert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No alert data received");
        }
        String msg = VistaGlobalStore.pieceOf(data, "^", 1);
        if (msg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Alert message required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse sendMailMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No mail data received");
        }
        String subj = VistaGlobalStore.pieceOf(arr, "^", 2);
        if (subj.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Subject required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse tiuGetRecordText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^-1^No TIU IFN received"));
        }
        String text = store.get("TIU8925", ien, "2");
        if (text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("1^-1^No note text retrieved for IFN " + ien));
        }
        List<String> lines = new ArrayList<>();
        String[] parts = text.split("\n", -1);
        for (int i = 0; i < parts.length; i++) {
            lines.add((i + 1) + "^" + parts[i]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse updateProblem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data received");
        }
        String problem = VistaGlobalStore.pieceOf(data, "^", 1);
        if (problem.isEmpty() || !isNumeric(problem) || parseIntSafe(problem, 0) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Problem IEN not defined.");
        }
        String provider = VistaGlobalStore.pieceOf(data, "^", 2);
        if (provider.isEmpty()) {
            provider = req.duz();
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + problem);
    }

    private VistaRpc.RpcResponse vaDefaultSite(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        String date = req.arg(1);
        if (date.isEmpty()) {
            date = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
        }
        String siteIen = div.isEmpty() ? "1" : div;
        String siteName = store.piece("DIC4", siteIen, "0", 1);
        if (siteName == null || siteName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^error calling $$SITE^VASITE API");
        }
        String station = store.piece("DIC4", siteIen, "99", 1);
        String prim = store.piece("DIC4", siteIen, "99", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                siteIen + "^" + siteName + "^" + station + "^" + prim);
    }

    private String findCptIen(VistaGlobalStore store, String code) {
        if (code.isEmpty()) {
            return null;
        }
        List<String> iens = store.searchByNamePrefix("DIC4", code, 10);
        for (String ien : iens) {
            String p1 = store.piece("DIC4", ien, "0", 1);
            if (code.equals(p1)) {
                return ien;
            }
        }
        return null;
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c) && c != '.' && c != '-') {
                return false;
            }
        }
        return true;
    }

    private static int parseIntSafe(String s, int def) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}