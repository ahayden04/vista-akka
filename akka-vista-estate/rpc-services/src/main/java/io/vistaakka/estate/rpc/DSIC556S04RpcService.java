package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIC556S04RpcService implements VistaRpcService {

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
                "DSIC WARD PTF SPECIALTY",
                "DSIC XIP",
                "DSIC XPAR ADD",
                "DSIC XPAR ADD WP",
                "DSIC XPAR CHG WP",
                "DSIC XPAR DEL",
                "DSIC XPAR DEL ALL",
                "DSIC XPAR EDIT",
                "DSIC XPAR GET ALL",
                "DSIC XPAR GET ALL FOR ENT",
                "DSIC XPAR GET PARAM LIST",
                "DSIC XPAR GET VALUE",
                "DSIC XPAR GET WP",
                "DSIC XPAR MULT ACTION",
                "DSIC XPAR REPLACE INST",
                "DSIC XPD INSTALL LIST",
                "DSIC XPD PATCH",
                "DSIC XUPROD"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "DSIC WARD PTF SPECIALTY" -> wardPtfSpecialty(req, store);
            case "DSIC XIP" -> zipCode(req, store);
            case "DSIC XPAR ADD" -> xparAdd(req, store);
            case "DSIC XPAR ADD WP" -> xparAddWp(req, store);
            case "DSIC XPAR CHG WP" -> xparChgWp(req, store);
            case "DSIC XPAR DEL" -> xparDel(req, store);
            case "DSIC XPAR DEL ALL" -> xparDelAll(req, store);
            case "DSIC XPAR EDIT" -> xparEdit(req, store);
            case "DSIC XPAR GET ALL" -> xparGetAll(req, store);
            case "DSIC XPAR GET ALL FOR ENT" -> xparGetAllForEnt(req, store);
            case "DSIC XPAR GET PARAM LIST" -> xparGetParamList(req, store);
            case "DSIC XPAR GET VALUE" -> xparGetValue(req, store);
            case "DSIC XPAR GET WP" -> xparGetWp(req, store);
            case "DSIC XPAR MULT ACTION" -> xparMultAction(req, store);
            case "DSIC XPAR REPLACE INST" -> xparReplaceInst(req, store);
            case "DSIC XPD INSTALL LIST" -> xpdInstallList(req, store);
            case "DSIC XPD PATCH" -> xpdPatch(req, store);
            case "DSIC XUPROD" -> xuProd(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse wardPtfSpecialty(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        if (ward == null || ward.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC WARD PTF SPECIALTY", "-1^No ward received");
        }
        String ien = findWard(store, ward);
        if (ien == null) {
            return VistaRpc.RpcResponse.single("DSIC WARD PTF SPECIALTY",
                    "-1^Ward '" + ward + "' not found");
        }
        String specCode = store.get("DIC42", ien, ".017");
        if (specCode == null || specCode.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC WARD PTF SPECIALTY",
                    "-1^No PTF Specialty code found for ward: " + ward);
        }
        String specIen = specCode;
        String name = store.get("DIC42", specIen, ".01");
        String service = store.get("DIC42", specIen, "3");
        String ret = specIen + "^" + nz(name) + "^" + nz(service);
        return VistaRpc.RpcResponse.single("DSIC WARD PTF SPECIALTY", ret);
    }

    private String findWard(VistaGlobalStore store, String ward) {
        if (ward.matches("\\d+")) {
            if (store.exists("DIC42", ward)) {
                return ward;
            }
        }
        List<String> matches = store.searchByNamePrefix("DIC42", ward, 1);
        if (matches != null && !matches.isEmpty()) {
            return matches.get(0);
        }
        return null;
    }

    private VistaRpc.RpcResponse zipCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pcode = req.arg(0);
        String actDate = req.arg(1);
        if (pcode == null || pcode.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XIP", "-1^No zipcode received");
        }
        String ien = findZip(store, pcode);
        if (ien == null) {
            return VistaRpc.RpcResponse.single("DSIC XIP", "-1^Zipcode not found");
        }
        String inactive = store.get("DIC4", ien, "2");
        if (inactive != null && !inactive.isEmpty() && actDate != null && !actDate.isEmpty()) {
            try {
                long inact = Long.parseLong(inactive);
                long act = Long.parseLong(actDate);
                if (act >= inact) {
                    return VistaRpc.RpcResponse.single("DSIC XIP",
                            "-1^" + pcode + " inactive as of " + VistaGlobalStore.formatFmDate(inactive));
                }
            } catch (NumberFormatException ignored) {
                // fall through
            }
        }
        String city = store.get("DIC4", ien, "1");
        String statePtr = store.get("DIC4", ien, "3");
        String county = store.get("DIC4", ien, "4");
        String fips = store.get("DIC4", ien, "5");
        String countyPtr = store.get("DIC4", ien, "6");
        String stateName = "";
        if (statePtr != null && !statePtr.isEmpty()) {
            stateName = nz(store.get("SC", statePtr, "1"));
        }
        String ret = pcode + "^" + nz(city) + "^" + stateName + "^" + nz(county) + "^"
                + nz(fips) + "^" + stateName + "^" + nz(statePtr) + "^" + nz(countyPtr);
        return VistaRpc.RpcResponse.single("DSIC XIP", ret);
    }

    private String findZip(VistaGlobalStore store, String pcode) {
        List<String> matches = store.searchByNamePrefix("DIC4", pcode, 1);
        if (matches != null && !matches.isEmpty()) {
            return matches.get(0);
        }
        return null;
    }

    private VistaRpc.RpcResponse xparAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR ADD", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR ADD", "-1^Entity and parameter required");
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR ADD", "1^Parameter added");
    }

    private VistaRpc.RpcResponse xparAddWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR ADD WP", List.of("-1^No data received"));
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR ADD WP",
                    List.of("-1^Entity and parameter required"));
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR ADD WP", List.of("1^Word-processing parameter added"));
    }

    private VistaRpc.RpcResponse xparChgWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR CHG WP", List.of("-1^No data received"));
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR CHG WP",
                    List.of("-1^Entity and parameter required"));
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR CHG WP", List.of("1^Word-processing parameter changed"));
    }

    private VistaRpc.RpcResponse xparDel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR DEL", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR DEL", "-1^Entity and parameter required");
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR DEL", "1^Parameter deleted");
    }

    private VistaRpc.RpcResponse xparDelAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR DEL ALL", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR DEL ALL", "-1^Entity and parameter required");
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR DEL ALL", "1^All instances deleted");
    }

    private VistaRpc.RpcResponse xparEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR EDIT", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR EDIT", "-1^Entity and parameter required");
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR EDIT", "1^Parameter edited");
    }

    private VistaRpc.RpcResponse xparGetAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL", List.of("-1^No data received"));
        }
        String param = VistaGlobalStore.pieceOf(data, "^", 1);
        if (param.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL", List.of("-1^Parameter required"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String p = store.get("XTV898951", ien, "1");
            if (param.equals(p)) {
                String code = store.get("XTV898951", ien, "2");
                String value = store.get("XTV898951", ien, "3");
                lines.add(nz(code) + "^" + ien + "^" + nz(value));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No entities found");
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL", lines);
    }

    private VistaRpc.RpcResponse xparGetAllForEnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL FOR ENT", List.of("-1^No data received"));
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL FOR ENT",
                    List.of("-1^Entity and parameter required"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String p = store.get("XTV898951", ien, "1");
            String e = store.get("XTV898951", ien, "2");
            if (param.equals(p) && entity.equals(e)) {
                String inst = store.get("XTV898951", ien, "3");
                String value = store.get("XTV898951", ien, "4");
                lines.add(nz(inst) + "^" + nz(inst) + "^" + nz(value) + "^" + nz(value));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No instances found");
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR GET ALL FOR ENT", lines);
    }

    private VistaRpc.RpcResponse xparGetParamList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String prefix = req.arg(1);
        if ((name == null || name.isEmpty()) && (prefix == null || prefix.isEmpty())) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET PARAM LIST",
                    List.of("-1^Name or prefix required"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String pname = store.get("XTV898951", ien, ".01");
            if (pname == null) {
                continue;
            }
            boolean match;
            if (name != null && !name.isEmpty()) {
                match = name.equals(pname);
            } else {
                match = pname.startsWith(prefix);
            }
            if (match) {
                String desc = store.get("XTV898951", ien, "1");
                lines.add(ien + "^" + pname + "^" + nz(desc));
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No parameters found");
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR GET PARAM LIST", lines);
    }

    private VistaRpc.RpcResponse xparGetValue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR GET VALUE", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        String instance = VistaGlobalStore.pieceOf(data, "^", 3);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR GET VALUE", "-1^Entity and parameter required");
        }
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String p = store.get("XTV898951", ien, "1");
            String e = store.get("XTV898951", ien, "2");
            String inst = store.get("XTV898951", ien, "3");
            if (param.equals(p) && entity.equals(e) && (instance.isEmpty() || instance.equals(inst))) {
                String value = store.get("XTV898951", ien, "4");
                return VistaRpc.RpcResponse.single("DSIC XPAR GET VALUE", nz(value));
            }
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR GET VALUE", "-1^Value not found");
    }

    private VistaRpc.RpcResponse xparGetWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET WP", List.of("-1^No data received"));
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        if (entity.isEmpty() || param.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR GET WP", List.of("-1^Entity and parameter required"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        for (String ien : iens) {
            String p = store.get("XTV898951", ien, "1");
            String e = store.get("XTV898951", ien, "2");
            if (param.equals(p) && entity.equals(e)) {
                String text = store.get("XTV898951", ien, "5");
                if (text != null && !text.isEmpty()) {
                    lines.add(text);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No word-processing text found");
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR GET WP", lines);
    }

    private VistaRpc.RpcResponse xparMultAction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        if (list == null || list.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPAR MULT ACTION", List.of("-1^No action list received"));
        }
        List<String> lines = new ArrayList<>();
        String[] actions = list.split("\\^");
        for (String action : actions) {
            if (action == null || action.isEmpty()) {
                continue;
            }
            String flag = VistaGlobalStore.pieceOf(action, ";", 1);
            if (flag.isEmpty()) {
                lines.add("-1^Invalid action line");
                continue;
            }
            lines.add("1^Action " + flag + " processed");
        }
        if (lines.isEmpty()) {
            lines.add("-1^No valid actions");
        }
        return VistaRpc.RpcResponse.array("DSIC XPAR MULT ACTION", lines);
    }

    private VistaRpc.RpcResponse xparReplaceInst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR REPLACE INST", "-1^No data received");
        }
        String entity = VistaGlobalStore.pieceOf(data, "^", 1);
        String param = VistaGlobalStore.pieceOf(data, "^", 2);
        String curInst = VistaGlobalStore.pieceOf(data, "^", 3);
        String newInst = VistaGlobalStore.pieceOf(data, "^", 4);
        if (entity.isEmpty() || param.isEmpty() || curInst.isEmpty() || newInst.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPAR REPLACE INST",
                    "-1^Entity, parameter, current and new instance required");
        }
        return VistaRpc.RpcResponse.single("DSIC XPAR REPLACE INST", "1^Instance replaced");
    }

    private VistaRpc.RpcResponse xpdInstallList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dsikid = req.arg(0);
        String dsiall = req.arg(1);
        String dsistat = req.arg(2);
        if (dsikid == null || dsikid.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIC XPD INSTALL LIST", List.of("-1^No build name received"));
        }
        String statuses = (dsistat == null || dsistat.isEmpty()) ? "23" : dsistat;
        String namePart = dsikid;
        if (!"1".equals(dsiall) && dsikid.contains("*")) {
            namePart = VistaGlobalStore.pieceOf(dsikid, "*", 1);
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("XPD");
        for (String ien : iens) {
            String buildName = store.get("XPD", ien, "1");
            if (buildName == null || !buildName.startsWith(namePart)) {
                continue;
            }
            String stat = store.get("XPD", ien, "3");
            if (stat == null || stat.isEmpty() || !statuses.contains(stat)) {
                continue;
            }
            String date = store.get("XPD", ien, "4");
            lines.add(ien + "^" + buildName + "^" + nz(date));
        }
        if (lines.isEmpty()) {
            lines.add("-1^No installs found");
        }
        return VistaRpc.RpcResponse.array("DSIC XPD INSTALL LIST", lines);
    }

    private VistaRpc.RpcResponse xpdPatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pkg = req.arg(0);
        if (pkg == null || pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPD PATCH", "0");
        }
        String pkgName = VistaGlobalStore.pieceOf(pkg, "*", 1);
        String patchNum = VistaGlobalStore.pieceOf(pkg, "*", 3);
        if (pkgName.isEmpty() || patchNum.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIC XPD PATCH", "0");
        }
        List<String> iens = store.orderIens("DIC9");
        for (String ien : iens) {
            String name = store.get("DIC9", ien, ".01");
            if (pkgName.equals(name)) {
                String patch = store.get("DIC9", ien, "22");
                if (patch != null && patch.contains(patchNum)) {
                    return VistaRpc.RpcResponse.single("DSIC XPD PATCH", "1");
                }
            }
        }
        return VistaRpc.RpcResponse.single("DSIC XPD PATCH", "0");
    }

    private VistaRpc.RpcResponse xuProd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prod = store.get("XTV898951", "1", "PROD");
        if (prod == null || prod.isEmpty()) {
            prod = "0";
        }
        return VistaRpc.RpcResponse.single("DSIC XUPROD", prod);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}