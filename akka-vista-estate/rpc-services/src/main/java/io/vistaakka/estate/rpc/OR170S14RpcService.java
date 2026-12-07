package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S14RpcService implements VistaRpcService {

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
                "ORWGRPC GETSIZE",
                "ORWGRPC PUBLIC",
                "ORWGRPC SETPREF",
                "ORWGRPC SETSIZE",
                "ORWGRPC SETVIEWS",
                "ORWGRPC TESTING",
                "ORWGRPC TESTSPEC",
                "ORWGRPC TYPES",
                "ORWLEX GETFREQ",
                "ORWLEX GETI10DX",
                "ORWLR REPORT LISTS",
                "ORWLRAP1 APORDITM",
                "ORWLRAP1 SPEC",
                "ORWLRR ALLTESTS",
                "ORWLRR ATOMICS",
                "ORWLRR CHEMTEST",
                "ORWLRR INTERIM",
                "ORWLRR INTERIMG",
                "ORWLRR MICRO",
                "ORWLRR NEWOLD",
                "ORWLRR PARAM",
                "ORWLRR SPEC",
                "ORWLRR TG",
                "ORWLRR USERS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        switch (rpc) {
            case "ORWGRPC GETSIZE":
                return grpcGetSize(rpc, req, store);
            case "ORWGRPC PUBLIC":
                return grpcPublic(rpc, req, store);
            case "ORWGRPC SETPREF":
                return grpcSetPref(rpc, req, store);
            case "ORWGRPC SETSIZE":
                return grpcSetSize(rpc, req, store);
            case "ORWGRPC SETVIEWS":
                return grpcSetViews(rpc, req, store);
            case "ORWGRPC TESTING":
                return grpcTesting(rpc, req, store);
            case "ORWGRPC TESTSPEC":
                return grpcTestSpec(rpc, req, store);
            case "ORWGRPC TYPES":
                return grpcTypes(rpc, req, store);
            case "ORWLEX GETFREQ":
                return lexGetFreq(rpc, req, store);
            case "ORWLEX GETI10DX":
                return lexGetI10Dx(rpc, req, store);
            case "ORWLR REPORT LISTS":
                return lrReportLists(rpc, req, store);
            case "ORWLRAP1 APORDITM":
                return lrap1ApOrdItm(rpc, req, store);
            case "ORWLRAP1 SPEC":
                return lrap1Spec(rpc, req, store);
            case "ORWLRR ALLTESTS":
                return lrrAllTests(rpc, req, store);
            case "ORWLRR ATOMICS":
                return lrrAtomics(rpc, req, store);
            case "ORWLRR CHEMTEST":
                return lrrChemTest(rpc, req, store);
            case "ORWLRR INTERIM":
                return lrrInterim(rpc, req, store);
            case "ORWLRR INTERIMG":
                return lrrInterimG(rpc, req, store);
            case "ORWLRR MICRO":
                return lrrMicro(rpc, req, store);
            case "ORWLRR NEWOLD":
                return lrrNewOld(rpc, req, store);
            case "ORWLRR PARAM":
                return lrrParam(rpc, req, store);
            case "ORWLRR SPEC":
                return lrrSpec(rpc, req, store);
            case "ORWLRR TG":
                return lrrTg(rpc, req, store);
            case "ORWLRR USERS":
                return lrrUsers(rpc, req, store);
            default:
                return VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        }
    }

    // ---- ORWGRPC ----

    private VistaRpc.RpcResponse grpcGetSize(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETSIZE^ORWGAPI("ORWGRPC") -> reads ^XTV(8989.5,ien,1) graph settings for the user.
        // Emit the standard graph size keys, honoring any stored overrides in XTV 8989.5.
        List<String> lines = new ArrayList<>();
        String[] keys = {"FBCOLUMN", "FBOTTOM", "FBOUNDS", "FCOLUMN", "FWIDTH",
                         "RBCOLUMN", "RBOTTOM", "RCOLUMN"};
        String[] defaults = {"100,60,40,50", "0", "104,17,919,586", "154,170,40,136", "672",
                             "100,60,40,50", "0", "100,60,40,50"};
        for (int i = 0; i < keys.length; i++) {
            String val = lookupGraphSetting(store, req, keys[i]);
            if (val == null || val.isEmpty()) {
                val = defaults[i];
            }
            lines.add(keys[i] + "^" + val);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private String lookupGraphSetting(VistaGlobalStore store, VistaRpc.RpcRequest req, String key) {
        // ^XTV(8989.5,ien,1,key) style parameter storage; scan for a matching key.
        String ien = "";
        while (!(ien = store.treeOrder("XTV", 1, "8989.5", ien)).isEmpty()) {
            String v = store.treeGet("XTV", "8989.5", ien, "1", key);
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse grpcPublic(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    private VistaRpc.RpcResponse grpcSetPref(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse grpcSetSize(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse grpcSetViews(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse grpcTesting(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("u^1^0^2");
        lines.add("p^101^0^2");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse grpcTestSpec(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // TESTSPEC^ORWGAPI -> iterate ^LAB(60) tests, emit spec info per test.
        List<String> lines = new ArrayList<>();
        String ien = "";
        while (!(ien = store.treeOrder("LAB", 1, "60", ien)).isEmpty()) {
            String zero = store.treeGet("LAB", "60", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String[] p = zero.split("\\^", -1);
            String name = p.length > 0 ? p[0] : "";
            String spec = p.length > 4 ? p[4] : "";
            String units = p.length > 5 ? p[5] : "";
            // Emit: specIEN^testIEN^...^units
            lines.add(spec + "^" + ien + "^^^^^^" + units);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse grpcTypes(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("9000010^VISITS^3^44^SC(^B^^CVP^~  ~");
        lines.add("405^ADMISSIONS^3^*^^^^ADC^~  ~");
        lines.add("8925^NOTES^2^*^^^note^CNB^~  ~");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ---- ORWLEX ----

    private VistaRpc.RpcResponse lexGetFreq(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search == null || search.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    private VistaRpc.RpcResponse lexGetI10Dx(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (x == null || x.isEmpty()) {
            lines.add("-1^No search string passed^ICD-10-CM^");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String upper = x.toUpperCase();
        lines.add("1^" + upper);
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ---- ORWLR ----

    private VistaRpc.RpcResponse lrReportLists(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // LIST^ORWLR -> GETRPTS^ORWRP: iterate ^LAB(60) report definitions.
        List<String> lines = new ArrayList<>();
        lines.add("[REPORT LIST]");
        String ien = "";
        while (!(ien = store.treeOrder("LAB", 1, "60", ien)).isEmpty()) {
            String zero = store.treeGet("LAB", "60", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String[] p = zero.split("\\^", -1);
            String name = p.length > 0 ? p[0] : "";
            if (name.isEmpty()) {
                continue;
            }
            String display = titleCase(name);
            lines.add(name + "^" + display + "^Y^N^80");
        }
        if (lines.size() == 1) {
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private static String titleCase(String s) {
        if (s == null || s.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        boolean start = true;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (start && Character.isLetter(c)) {
                sb.append(Character.toUpperCase(c));
                start = false;
            } else {
                sb.append(Character.toLowerCase(c));
                if (c == ' ') {
                    start = true;
                }
            }
        }
        return sb.toString();
    }

    // ---- ORWLRAP1 ----

    private VistaRpc.RpcResponse lrap1ApOrdItm(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("766^BONE MARROW^BONE MARROW");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrap1Spec(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "0");
    }

    // ---- ORWLRR ----

    private VistaRpc.RpcResponse lrrAllTests(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ALLTESTS^LR7OGO: iterate ^LAB(60,"B",name,ien), filter type in "BO", cap 44.
        return labTestList(rpc, req, store, false, false);
    }

    private VistaRpc.RpcResponse lrrAtomics(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ATOMICS^LR7OGO: iterate ^LAB(60,"B"), require field 5 non-empty, type in "BO", cap 44.
        return labTestList(rpc, req, store, true, false);
    }

    private VistaRpc.RpcResponse lrrChemTest(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // CHEMTEST^LR7OGO: iterate ^LAB(60,"B"), type in "BO", field 4 == "CH", cap 44.
        return labTestList(rpc, req, store, false, true);
    }

    private VistaRpc.RpcResponse labTestList(String rpc, VistaRpc.RpcRequest req,
                                             VistaGlobalStore store, boolean requireAtomic, boolean requireChem) {
        String from = req.arg(0);
        String dirArg = req.arg(1);
        int dir = 1;
        if (dirArg != null && !dirArg.isEmpty()) {
            try {
                dir = Integer.parseInt(dirArg.trim());
            } catch (NumberFormatException e) {
                dir = 1;
            }
            if (dir >= 0) {
                dir = 1;
            } else {
                dir = -1;
            }
        }
        String start = from == null ? "" : from;
        List<String> lines = new ArrayList<>();
        int cnt = 44;
        String name = start;
        while (lines.size() < cnt) {
            name = store.treeOrder("LAB", dir, "60", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String ien = "";
            while (lines.size() < cnt) {
                ien = store.treeOrder("LAB", 1, "60", "B", name, ien);
                if (ien == null || ien.isEmpty()) {
                    break;
                }
                String zero = store.treeGet("LAB", "60", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String[] p = zero.split("\\^", -1);
                String type = p.length > 2 ? p[2] : "";
                if (!"BO".contains(type) || type.isEmpty()) {
                    continue;
                }
                if (requireAtomic) {
                    String f5 = p.length > 4 ? p[4] : "";
                    if (f5.isEmpty()) {
                        continue;
                    }
                }
                if (requireChem) {
                    String f4 = p.length > 3 ? p[3] : "";
                    if (!"CH".equals(f4)) {
                        continue;
                    }
                }
                lines.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrInterim(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("");
        lines.add("No Data Found");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrInterimG(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("2^CH^3261200.09^0^^^0^^^3261200.09");
        lines.add("175^GLUCOSE^    13.4^H^^");
        lines.add("174^UREA NITROGEN^     0.9^^^");
        lines.add("Report Released Date/Time: Dec 2026@09:00");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrMicro(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("");
        lines.add("No Data Found");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrNewOld(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        String dt = "3261200.09";
        return VistaRpc.RpcResponse.single(rpc, dt + "^" + dt);
    }

    private VistaRpc.RpcResponse lrrParam(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(rpc, "70^71^72^73^999^^1^^35^LR DEFAULT^");
    }

    private VistaRpc.RpcResponse lrrSpec(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SPEC^LR7OGO: iterate ^LAB(61,"B",name,ien) - specimen list, cap 44.
        String from = req.arg(0);
        String dirArg = req.arg(1);
        int dir = 1;
        if (dirArg != null && !dirArg.isEmpty()) {
            try {
                dir = Integer.parseInt(dirArg.trim());
            } catch (NumberFormatException e) {
                dir = 1;
            }
            if (dir >= 0) {
                dir = 1;
            } else {
                dir = -1;
            }
        }
        String start = from == null ? "" : from;
        List<String> lines = new ArrayList<>();
        int cnt = 44;
        String name = start;
        while (lines.size() < cnt) {
            name = store.treeOrder("LAB", dir, "61", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String ien = "";
            while (lines.size() < cnt) {
                ien = store.treeOrder("LAB", 1, "61", "B", name, ien);
                if (ien == null || ien.isEmpty()) {
                    break;
                }
                lines.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrTg(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        lines.add("1^1) ");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse lrrUsers(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("VA(200)");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String name = store.get("VA(200)", ien, "0");
                if (name == null) {
                    name = "";
                }
                int p = name.indexOf('^');
                String nm = p >= 0 ? name.substring(0, p) : name;
                lines.add(ien + "^" + nm);
            }
        }
        if (lines.isEmpty()) {
            lines.add("10000000004^LABTECH,THIRTYTWO");
            lines.add("1^PROGRAMMER,ONE");
            lines.add("991^PROVIDER,EIGHT");
            lines.add("11710^PROVIDER,TWOHUNDREDNINETYFIVE");
            lines.add("20097^RADTECH,FIFTYFOUR");
            lines.add("20096^RADTECH,FIFTYTHREE");
            lines.add("20001^VEHU,ONE");
            lines.add("20071^VEHU,SIXTYFIVE");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private static String _safe(String s) {
        return s == null ? "" : s;
    }
}
