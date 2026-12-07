package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S34RpcService implements VistaRpcService {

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
                "ORAM1 GETPT",
                "ORB FOLLOW-UP TYPE",
                "ORB FORWARD ALERT",
                "ORB3UTL NOTIFPG",
                "ORBCMA32 AUTH",
                "ORBCMA32 DLGSLCT",
                "ORBCMA32 VALSCH",
                "ORCHECK GETMONO",
                "ORCHECK GETXTRA",
                "ORDEA PNDHLD",
                "ORDEBUG SAVEDESC",
                "ORDEBUG SAVERPCS",
                "OREVNTX1 DLGIEN",
                "OREVNTX1 SETDFLT",
                "ORFEDT BLDRESLT",
                "ORFEDT GETLAYOT",
                "ORIRPC GETPANELS",
                "ORQOR LIST",
                "ORQPT DEFAULT PATIENT LIST",
                "ORQPT KILL RPL",
                "ORQPT READ RPL",
                "ORQQAL DETAIL",
                "ORQQCN ADMIN COMPLETE",
                "ORQQCN ATTACH MED RESULTS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORAM1 GETPT" -> getPt(req, store);
            case "ORB FOLLOW-UP TYPE" -> followUpType(req, store);
            case "ORB FORWARD ALERT" -> forwardAlert(req);
            case "ORB3UTL NOTIFPG" -> notifPg(req, store);
            case "ORBCMA32 AUTH" -> auth(req, store);
            case "ORBCMA32 DLGSLCT" -> dlgSlct(req);
            case "ORBCMA32 VALSCH" -> valSch(req);
            case "ORCHECK GETMONO" -> getMono(req);
            case "ORCHECK GETXTRA" -> getXtra(req);
            case "ORDEA PNDHLD" -> pndHld(req, store);
            case "ORDEBUG SAVEDESC" -> saveDesc(req);
            case "ORDEBUG SAVERPCS" -> saveRpcs(req);
            case "OREVNTX1 DLGIEN" -> dlgIen(req, store);
            case "OREVNTX1 SETDFLT" -> setDflt(req, store);
            case "ORFEDT BLDRESLT" -> bldReslt(req);
            case "ORFEDT GETLAYOT" -> getLayot(req);
            case "ORIRPC GETPANELS" -> getPanels(req);
            case "ORQOR LIST" -> orqorList(req, store);
            case "ORQPT DEFAULT PATIENT LIST" -> defList(req);
            case "ORQPT KILL RPL" -> killRpl(req);
            case "ORQPT READ RPL" -> readRpl(req);
            case "ORQQAL DETAIL" -> alDetail(req, store);
            case "ORQQCN ADMIN COMPLETE" -> admCompl(req);
            case "ORQQCN ATTACH MED RESULTS" -> medComp(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getPt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DPT");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("DPT", ien, "0");
                String name = VistaGlobalStore.pieceOf(zero, "^", 1);
                String ssn = VistaGlobalStore.pieceOf(zero, "^", 9);
                String tail = ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn;
                lines.add(ien + "^" + name + "^" + tail);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse followUpType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        String nien = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(xqaid, ";", 1), ",", 3);
        String val = store.get("ORD10098", nien, "3");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "INFO^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(val, "^", 2));
    }

    private VistaRpc.RpcResponse forwardAlert(VistaRpc.RpcRequest req) {
        String lst = req.arg(0);
        if (lst == null || lst.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse notifPg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (pat == null || pat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String zero = store.get("DPT", pat, "0");
        if (zero != null && !zero.isEmpty()) {
            lines.add(pat + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse auth(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prv = req.duz();
        String name = VistaGlobalStore.pieceOf(store.get("VA200", prv, "20"), "^", 2);
        if (name == null || name.isEmpty()) {
            name = VistaGlobalStore.pieceOf(store.get("VA200", prv, "0"), "^", 1);
        }
        String ps = store.get("VA200", prv, "PS");
        String auth = VistaGlobalStore.pieceOf(ps, "^", 1);
        String inact = VistaGlobalStore.pieceOf(ps, "^", 4);
        if (auth == null || auth.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^" + name + " is not authorized to write medication orders.");
        }
        if (inact != null && !inact.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^" + name + " is not authorized to write medication orders.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse dlgSlct(VistaRpc.RpcRequest req) {
        String pstype = req.arg(0);
        List<String> lines = new ArrayList<>();
        if ("F".equals(pstype)) {
            lines.add("~ShortList");
            lines.add("~Priorities");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("~ShortList");
        lines.add("~Schedules");
        lines.add("~Priorities");
        if ("O".equals(pstype)) {
            lines.add("~Pickup");
            lines.add("~SCStatus");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse valSch(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getMono(VistaRpc.RpcRequest req) {
        String mono = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (mono == null || mono.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getXtra(VistaRpc.RpcRequest req) {
        String gl = req.arg(0);
        String rule = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (gl == null || gl.isEmpty() || rule == null || rule.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pndHld(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = VistaGlobalStore.pieceOf(id, "^", 1);
        String node8 = store.get("OR100", ien, "8");
        if (node8 == null || node8.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String act = VistaGlobalStore.pieceOf(node8, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), "HD".equals(act) ? "1" : "0");
    }

    private VistaRpc.RpcResponse saveDesc(VistaRpc.RpcRequest req) {
        String key = req.arg(0);
        String data = req.arg(1);
        if (key == null || key.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), data == null ? "" : "1");
    }

    private VistaRpc.RpcResponse saveRpcs(VistaRpc.RpcRequest req) {
        String key = req.arg(0);
        String data = req.arg(1);
        if (key == null || key.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), data == null ? "" : "1");
    }

    private VistaRpc.RpcResponse dlgIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> matches = store.searchByNamePrefix("ORD10143", name, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
    }

    private VistaRpc.RpcResponse setDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String evt = req.arg(0);
        if (evt == null || evt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String zero = store.get("ORD1005", evt, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse bldReslt(VistaRpc.RpcRequest req) {
        String type = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getLayot(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPanels(VistaRpc.RpcRequest req) {
        String json = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (json == null || json.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse orqorList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        String group = req.arg(1);
        String flag = req.arg(2);
        String sd = req.arg(3);
        String ed = req.arg(4);
        List<String> lines = new ArrayList<>();
        if (patient == null || patient.isEmpty()) {
            lines.add("^No orders found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (sd != null && !sd.isEmpty() && "-1".equals(sd)) {
            lines.add("^Error in date range.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (ed != null && !ed.isEmpty() && "-1".equals(ed)) {
            lines.add("^Error in date range.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String gi = "";
        if (group != null && !group.isEmpty()) {
            List<String> g = store.searchByNamePrefix("ORD10098", group, 1);
            if (g != null && !g.isEmpty()) {
                gi = g.get(0);
            }
        }
        List<String> iens = store.orderIens("OR100");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("OR100", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String p = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (!patient.equals(p)) {
                    continue;
                }
                String tx = store.get("OR100", ien, "TX");
                String tx1 = VistaGlobalStore.pieceOf(tx, "^", 1);
                if (tx1.length() > 60) {
                    tx1 = tx1.substring(0, 60);
                }
                lines.add(VistaGlobalStore.pieceOf(zero, "^", 1) + "^" + tx1 + "^"
                        + VistaGlobalStore.pieceOf(zero, "^", 4) + "^"
                        + VistaGlobalStore.pieceOf(zero, "^", 6));
            }
        }
        if (lines.isEmpty()) {
            lines.add("^No orders found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse defList(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse killRpl(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse readRpl(VistaRpc.RpcRequest req) {
        String from = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (from == null || from.isEmpty()) {
            lines.add("No data available.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse alDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String allr = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (allr == null || allr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String gmract = store.get("GMR1208", allr, "0");
        String agent = VistaGlobalStore.pieceOf(gmract, "^", 1);
        String nat = VistaGlobalStore.pieceOf(gmract, "^", 6);
        String natText = switch (nat == null ? "" : nat) {
            case "ALLERGY" -> "Allergy";
            case "PHARMACOLOGIC" -> "Adverse Reaction";
            case "UNKNOWN" -> "Unknown";
            default -> "";
        };
        lines.add("    Causative agent: " + agent);
        lines.add(" Nature of Reaction: " + natText);
        lines.add(" ");
        String orig = VistaGlobalStore.pieceOf(gmract, "^", 2);
        String origTitle = VistaGlobalStore.pieceOf(gmract, "^", 3);
        String origLine = "         Originator: " + orig;
        if (origTitle != null && !origTitle.isEmpty()) {
            origLine = origLine + " (" + origTitle + ")";
        }
        lines.add(origLine);
        lines.add("         Originated: " + VistaGlobalStore.pieceOf(gmract, "^", 10));
        String verified = VistaGlobalStore.pieceOf(gmract, "^", 4);
        String verText = "VERIFIED".equals(verified) ? VistaGlobalStore.pieceOf(gmract, "^", 8) : "No";
        lines.add("           Verified: " + verText);
        String obs = VistaGlobalStore.pieceOf(gmract, "^", 5);
        String obsText = switch (obs == null ? "" : obs) {
            case "OBSERVED" -> "Observed";
            case "HISTORICAL" -> "Historical";
            default -> "";
        };
        lines.add("Observed/Historical: " + obsText);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse admCompl(VistaRpc.RpcRequest req) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse medComp(VistaRpc.RpcRequest req) {
        String co = req.arg(0);
        if (co == null || co.isEmpty() || "0".equals(co)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}