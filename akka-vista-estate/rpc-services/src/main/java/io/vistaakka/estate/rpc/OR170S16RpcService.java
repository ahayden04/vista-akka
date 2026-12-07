package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S16RpcService implements VistaRpcService {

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
            "ORWPCE ALWAYS CHECKOUT",
            "ORWPCE ANYTIME",
            "ORWPCE ASKPCE",
            "ORWPCE AUTO VISIT TYPE SELECT",
            "ORWPCE CXNOSHOW",
            "ORWPCE FORCE",
            "ORWPCE GAFOK",
            "ORWPCE GAFURL",
            "ORWPCE GET EDUCATION TOPICS",
            "ORWPCE GET EXAM TYPE",
            "ORWPCE GET HEALTH FACTORS TY",
            "ORWPCE GET IMMUNIZATION TYPE",
            "ORWPCE GET SKIN TEST TYPE",
            "ORWPCE HF",
            "ORWPCE HNCOK",
            "ORWPCE I10IMPDT",
            "ORWPCE ICDVER",
            "ORWPCE IMM",
            "ORWPCE ISCLINIC",
            "ORWPCE LEX",
            "ORWPCE LOADGAF",
            "ORWPCE MHCLINIC",
            "ORWPCE MHTESTOK",
            "ORWPCE NOTEVSTR"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWPCE ALWAYS CHECKOUT" -> alwaysCheckout(req, store);
            case "ORWPCE ANYTIME" -> anytime(req, store);
            case "ORWPCE ASKPCE" -> askpce(req, store);
            case "ORWPCE AUTO VISIT TYPE SELECT" -> autoVisitType(req, store);
            case "ORWPCE CXNOSHOW" -> cxNoShow(req, store);
            case "ORWPCE FORCE" -> force(req, store);
            case "ORWPCE GAFOK" -> gafok(req);
            case "ORWPCE GAFURL" -> gafurl(req);
            case "ORWPCE GET EDUCATION TOPICS" -> getEducationTopics(req, store);
            case "ORWPCE GET EXAM TYPE" -> getExamType(req, store);
            case "ORWPCE GET HEALTH FACTORS TY" -> getHealthFactors(req, store);
            case "ORWPCE GET IMMUNIZATION TYPE" -> getImmunizationType(req, store);
            case "ORWPCE GET SKIN TEST TYPE" -> getSkinTestType(req, store);
            case "ORWPCE HF" -> hf(req, store);
            case "ORWPCE HNCOK" -> hncok(req);
            case "ORWPCE I10IMPDT" -> i10impdt(req);
            case "ORWPCE ICDVER" -> icdver(req);
            case "ORWPCE IMM" -> imm(req, store);
            case "ORWPCE ISCLINIC" -> isclinic(req, store);
            case "ORWPCE LEX" -> lex(req);
            case "ORWPCE LOADGAF" -> loadgaf(req);
            case "ORWPCE MHCLINIC" -> mhclinic(req, store);
            case "ORWPCE MHTESTOK" -> mhtestok(req, store);
            case "ORWPCE NOTEVSTR" -> notevstr(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse alwaysCheckout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", duz, "5"), "^", 1);
        }
        String param = lookupParam(store, duz, loc, srv, "ORWPCE DISABLE AUTO CHECKOUT");
        int val = parseIntSafe(param);
        if (val != 0) {
            val = 1;
        }
        int result = (val == 0) ? 1 : 0;
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse anytime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", duz, "5"), "^", 1);
        }
        String param = lookupParam(store, duz, null, srv, "ORWPCE ANYTIME ENCOUNTERS");
        int val = parseIntSafe(param);
        if (val != 0) {
            val = 1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    private VistaRpc.RpcResponse askpce(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String loc = req.arg(1);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        String srv = "";
        if (user != null && !user.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", user, "5"), "^", 1);
        }
        String param = lookupParam(store, user, loc, srv, "ORWPCE ASK ENCOUNTER UPDATE");
        int val = parseIntSafe(VistaGlobalStore.pieceOf(param, "^", 2));
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    private VistaRpc.RpcResponse autoVisitType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", duz, "5"), "^", 1);
        }
        String param = lookupParam(store, duz, loc, srv, "ORWPCE DISABLE AUTO VISIT TYPE");
        int val = parseIntSafe(param);
        if (val != 0) {
            val = 1;
        }
        int result = (val == 0) ? 1 : 0;
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse cxNoShow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String docIen = req.arg(0);
        if (docIen == null || docIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String x0 = store.get("TIU8925", docIen, "0");
        String title = VistaGlobalStore.pieceOf(x0, "^", 1);
        int result = title.isEmpty() ? 0 : 1;
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse force(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String loc = req.arg(1);
        if (user == null || user.isEmpty()) {
            user = req.duz();
        }
        String srv = "";
        if (user != null && !user.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", user, "5"), "^", 1);
        }
        String param = lookupParam(store, user, loc, srv, "ORWPCE FORCE PCE ENTRY");
        int val = parseIntSafe(VistaGlobalStore.pieceOf(param, "^", 2));
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    private VistaRpc.RpcResponse gafok(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse gafurl(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "http://vaww.mentalhealth.va.gov/gafsheet");
    }

    // GRADUATED: EDTTYPE^ORWPCE2 - active education topics via ^AUTTEDT("B",name,ien)
    private VistaRpc.RpcResponse getEducationTopics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String bindex = "";
        while (!(bindex = store.treeOrder("AUTTEDT", 1, "B", bindex)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTEDT", 1, "B", bindex, ien)).isEmpty()) {
                if (parseIntSafe(ien) <= 0) {
                    continue;
                }
                if (store.treeData("AUTTEDT", ien, "0") != 1) {
                    continue;
                }
                String rec = store.treeGet("AUTTEDT", ien, "0");
                if (rec == null) {
                    continue;
                }
                if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 3)) == 0) {
                    lines.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: EXAMTYPE^ORWPCE2 - active exams via ^AUTTEXAM("B",name,ien)
    private VistaRpc.RpcResponse getExamType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String bindex = "";
        while (!(bindex = store.treeOrder("AUTTEXAM", 1, "B", bindex)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTEXAM", 1, "B", bindex, ien)).isEmpty()) {
                if (parseIntSafe(ien) <= 0) {
                    continue;
                }
                if (store.treeData("AUTTEXAM", ien, "0") != 1) {
                    continue;
                }
                String rec = store.treeGet("AUTTEXAM", ien, "0");
                if (rec == null) {
                    continue;
                }
                if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 4)) == 0) {
                    lines.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getHealthFactors(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int addCats = parseIntSafe(req.arg(0));
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("AUTTHF")) {
            String rec = store.get("AUTTHF", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 11)) != 0) {
                continue;
            }
            String cat = VistaGlobalStore.pieceOf(rec, "^", 10);
            if (addCats == 0 && "C".equals(cat)) {
                continue;
            }
            String line = ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1);
            if (addCats != 0) {
                line = line + "^" + cat + "^" + VistaGlobalStore.pieceOf(rec, "^", 3);
            }
            lines.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: IMMTYPE^ORWPCE2 - active immunizations via ^AUTTIMM("B",name,ien)
    private VistaRpc.RpcResponse getImmunizationType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String bindex = "";
        while (!(bindex = store.treeOrder("AUTTIMM", 1, "B", bindex)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTIMM", 1, "B", bindex, ien)).isEmpty()) {
                if (parseIntSafe(ien) <= 0) {
                    continue;
                }
                if (store.treeData("AUTTIMM", ien, "0") != 1) {
                    continue;
                }
                String rec = store.treeGet("AUTTIMM", ien, "0");
                if (rec == null) {
                    continue;
                }
                if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 7)) == 0) {
                    lines.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // GRADUATED: SKTYPE^ORWPCE2 - active skin tests via ^AUTTSK("B",name,ien)
    private VistaRpc.RpcResponse getSkinTestType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String bindex = "";
        while (!(bindex = store.treeOrder("AUTTSK", 1, "B", bindex)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("AUTTSK", 1, "B", bindex, ien)).isEmpty()) {
                if (parseIntSafe(ien) <= 0) {
                    continue;
                }
                if (store.treeData("AUTTSK", ien, "0") != 1) {
                    continue;
                }
                String rec = store.treeGet("AUTTSK", ien, "0");
                if (rec == null) {
                    continue;
                }
                if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 3)) == 0) {
                    lines.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 1));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String rec = store.get("SC", clinic, "0");
        if (rec != null && !rec.isEmpty()) {
            lines.add(rec);
        } else {
            lines.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hncok(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse i10impdt(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "3151001");
    }

    private VistaRpc.RpcResponse icdver(VistaRpc.RpcRequest req) {
        String ordt = req.arg(0);
        int dt = parseIntSafe(ordt);
        if (dt == 0) {
            dt = 3261204;
        }
        String result = "ICD^ICD-9-CM";
        if (3151001 <= dt) {
            result = "10D^ICD-10-CM";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse imm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (clinic == null || clinic.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String rec = store.get("SC", clinic, "0");
        if (rec != null && !rec.isEmpty()) {
            lines.add(rec);
        } else {
            lines.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse isclinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        int result = 0;
        if (loc != null && !loc.isEmpty()) {
            String typ = store.get("SC", loc, "2");
            if ("C".equals(typ) || "M".equals(typ)) {
                result = 1;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse lex(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        String app = req.arg(1);
        String ordDate = req.arg(2);
        if (app == null || app.isEmpty()) {
            app = "ICD";
        }
        if ("CPT".equals(app)) {
            app = "CHP";
        }
        int ordt = parseIntSafe(ordDate);
        if (ordt == 0) {
            ordt = 3261204;
        }
        if ("ICD".equals(app) && ordt >= 3151001) {
            app = "10D";
        }
        List<String> lines = new ArrayList<>();
        lines.add("-1^No matches found.^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse loadgaf(VistaRpc.RpcRequest req) {
        List<String> lines = new ArrayList<>();
        lines.add("[ERROR]");
        lines.add("No dfn");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse mhclinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        int result = 0;
        if (ien != null && !ien.isEmpty()) {
            String rec = store.get("SC", ien, "0");
            if (rec != null && !rec.isEmpty()) {
                result = 1;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse mhtestok(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String srv = "";
        if (duz != null && !duz.isEmpty()) {
            srv = VistaGlobalStore.pieceOf(store.get("VA200", duz, "5"), "^", 1);
        }
        String param = lookupParam(store, duz, null, srv, "PXRM MENTAL HEALTH ACTIVE");
        int val = parseIntSafe(param);
        if (val != 0) {
            val = 1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    private VistaRpc.RpcResponse notevstr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String x0 = store.get("TIU8925", ien, "0");
        String x12 = store.get("TIU8925", ien, "12");
        int visit = parseIntSafe(VistaGlobalStore.pieceOf(x12, "^", 7));
        String val;
        if (visit != 0) {
            val = String.valueOf(visit);
        } else {
            String p11 = VistaGlobalStore.pieceOf(x12, "^", 11);
            String p7 = VistaGlobalStore.pieceOf(x0, "^", 7);
            String p13 = VistaGlobalStore.pieceOf(x0, "^", 13);
            val = p11 + ";" + p7 + ";" + p13;
            if ("H".equals(VistaGlobalStore.pieceOf(val, ";", 3))) {
                String p0 = VistaGlobalStore.pieceOf(x12, "^", 1);
                val = p11 + ";" + p0 + ";D";
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private String lookupParam(VistaGlobalStore store, String user, String loc, String srv, String paramName) {
        VistaKernelLib k = new VistaKernelLib(store);
        if (user != null && !user.isEmpty()) {
            String v = k.xparGet("USR." + user, paramName, 1);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        if (loc != null && !loc.isEmpty()) {
            String v = k.xparGet("LOC." + loc, paramName, 1);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        if (srv != null && !srv.isEmpty()) {
            String v = k.xparGet("SRV." + srv, paramName, 1);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        String v = k.xparGet("DIV", paramName, 1);
        if (v != null && !v.isEmpty()) {
            return v;
        }
        v = k.xparGet("SYS", paramName, 1);
        if (v != null && !v.isEmpty()) {
            return v;
        }
        return "";
    }

    private int parseIntSafe(String s) {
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
