package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ROR540S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ROR";
    }

    @Override
    public int packageIen() {
        return 540;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ROR GET M VERSION",
                "ROR GET REGISTRY INFO",
                "ROR GET SERVER TIME",
                "ROR GET USER INFO",
                "ROR GUI PARAMETER GET",
                "ROR GUI PARAMETER RENAME",
                "ROR LIST COORDINATORS",
                "ROR LIST CPT",
                "ROR LIST DIVISIONS",
                "ROR LIST DRUGS",
                "ROR LIST GENERIC DRUGS",
                "ROR LIST HOSPITAL LOCATIONS",
                "ROR LIST INVESTIGATIONAL DRUGS",
                "ROR LIST ITEMS",
                "ROR LIST LOCAL DRUGS",
                "ROR LIST LOCAL LAB TESTS",
                "ROR LIST PARAMETER INSTANCES",
                "ROR LIST PATIENTS",
                "ROR LIST REGISTRY DRUGS",
                "ROR LIST REGISTRY USERS",
                "ROR LIST SELECTION RULES",
                "ROR LIST STATES",
                "ROR LIST VA DRUG CLASSES",
                "ROR LIST VISTA USERS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ROR GET M VERSION" -> getMVersion(req);
            case "ROR GET REGISTRY INFO" -> getRegistryInfo(req, store);
            case "ROR GET SERVER TIME" -> getServerTime(req);
            case "ROR GET USER INFO" -> getUserInfo(req, store);
            case "ROR GUI PARAMETER GET" -> guiParameterGet(req, store);
            case "ROR GUI PARAMETER RENAME" -> guiParameterRename(req);
            case "ROR LIST COORDINATORS" -> listCoordinators(req, store);
            case "ROR LIST CPT" -> listCpt(req, store);
            case "ROR LIST DIVISIONS" -> listDivisions(req, store);
            case "ROR LIST DRUGS" -> listDrugs(req, store);
            case "ROR LIST GENERIC DRUGS" -> listGenericDrugs(req, store);
            case "ROR LIST HOSPITAL LOCATIONS" -> listHospitalLocations(req, store);
            case "ROR LIST INVESTIGATIONAL DRUGS" -> listInvestigationalDrugs(req, store);
            case "ROR LIST ITEMS" -> listItems(req, store);
            case "ROR LIST LOCAL DRUGS" -> listLocalDrugs(req, store);
            case "ROR LIST LOCAL LAB TESTS" -> listLocalLabTests(req, store);
            case "ROR LIST PARAMETER INSTANCES" -> listParameterInstances(req, store);
            case "ROR LIST PATIENTS" -> listPatients(req, store);
            case "ROR LIST REGISTRY DRUGS" -> listRegistryDrugs(req, store);
            case "ROR LIST REGISTRY USERS" -> listRegistryUsers(req, store);
            case "ROR LIST SELECTION RULES" -> listSelectionRules(req, store);
            case "ROR LIST STATES" -> listStates(req, store);
            case "ROR LIST VA DRUG CLASSES" -> listVaDrugClasses(req, store);
            case "ROR LIST VISTA USERS" -> listVistaUsers(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static boolean isPositive(String s) {
        if (s == null || s.isBlank()) {
            return false;
        }
        try {
            return Integer.parseInt(s.trim()) > 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private static int limitOf(String number) {
        return isPositive(number) ? Integer.parseInt(number.trim()) : Integer.MAX_VALUE;
    }

    private static String pieceOf(String s, int p) {
        return VistaGlobalStore.pieceOf(s, "^", p);
    }

    // RPC 1: VERSRV^RORUTL11
    private VistaRpc.RpcResponse getMVersion(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1.5.42");
    }

    // RPC 2: REGINFO^RORRP014
    private VistaRpc.RpcResponse getRegistryInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String registry = req.arg(0);
        String tmp = nz(registry).toUpperCase();
        int regien = 0;
        try {
            regien = Integer.parseInt(tmp.trim());
        } catch (NumberFormatException e) {
            regien = 0;
        }
        if (regien <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter REGISTRY has an invalid value: '" + nz(registry) + "'^REGINFO+9~RORRP014"));
        }
        String regienStr = String.valueOf(regien);
        if (!store.exists("DIC4", regienStr)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter REGISTRY has an invalid value: '" + nz(registry) + "'^REGINFO+9~RORRP014"));
        }
        List<String> out = new ArrayList<>();
        String name = store.piece("DIC4", regienStr, "0", 1);
        out.add(regienStr + "^" + nz(name));
        out.add(nz(store.piece("DIC4", regienStr, "0", 9)));
        out.add(nz(store.piece("DIC4", regienStr, "0", 4)));
        out.add(nz(store.piece("DIC4", regienStr, "0", 1)));
        out.add(nz(store.piece("DIC4", regienStr, "0", 2)));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 3: GETSRVDT^RORRP012
    private VistaRpc.RpcResponse getServerTime(VistaRpc.RpcRequest req) {
        String fm = VistaKernelLib.fmte(VistaKernelLib.nowFm(), "");
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0", fm));
    }

    // RPC 4: USERINFO^RORRP024
    private VistaRpc.RpcResponse getUserInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String user = req.arg(0);
        String duz = req.duz();
        String ien = (user == null || user.isBlank()) ? duz : user.trim();
        if (ien == null || ien.isBlank() || "0".equals(ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        if (!store.exists("VA200", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-9^User not found: " + ien));
        }
        String name = nz(k.diqGet1(200, ien, ".01", ""));
        String phone = nz(k.diqGet1(200, ien, ".132", ""));
        String nick = nz(k.diqGet1(200, ien, "13", ""));
        String dtime = nz(k.xparGet("XU", "DTIME", ien));
        if (dtime.isEmpty()) {
            dtime = "500";
        }
        // Default division: DFLTDIV^RORRP024 -> uses DIV^XUAF4 / default division of user
        String divIen = nz(k.xparGet("XU", "DIV", ien));
        String divName = "";
        if (!divIen.isEmpty() && store.exists("DIC40.8", divIen)) {
            divName = nz(store.piece("DIC40.8", divIen, "0", 1));
        }
        // SITE^VASITE -> default site (division) name and ien
        String siteIen = nz(k.xparGet("XU", "SITE", ""));
        String siteName = "";
        if (!siteIen.isEmpty() && store.exists("DIC40.8", siteIen)) {
            siteName = nz(store.piece("DIC40.8", siteIen, "0", 1));
        }
        StringBuilder sb = new StringBuilder();
        sb.append(ien).append('^');
        sb.append(name).append('^');
        sb.append(phone).append('^');
        sb.append(nick).append('^');
        sb.append(dtime).append('^');
        sb.append(divIen).append('^');
        sb.append(divName).append('^');
        sb.append(siteIen).append('^');
        sb.append(siteName).append('^');
        sb.append(siteIen);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    // RPC 5: GETPARM^RORRP038
    private VistaRpc.RpcResponse guiParameterGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String instance = req.arg(0);
        if (instance == null || instance.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter INSTANCE has an invalid value: ''^GETPARM+5~RORRP038"));
        }
        String entity = req.arg(1);
        if (entity == null || entity.isBlank()) {
            entity = "ALL";
        }
        String name = pieceOf(instance, 2);
        if (name == null || name.isBlank()) {
            name = "ROR GUI PARAMETER";
        }
        String val = store.get("XTV898951", entity + "|" + name + "|" + pieceOf(instance, 1), "0");
        if (val == null || val.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        out.add(val);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 6: RENPARM^RORRP038
    private VistaRpc.RpcResponse guiParameterRename(VistaRpc.RpcRequest req) {
        String entity = req.arg(0);
        String name = req.arg(1);
        String oldInst = req.arg(2);
        String newInst = req.arg(3);
        if (entity == null || entity.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter ENTITY has an invalid value: ''^RENPARM+5~RORRP038"));
        }
        if (name == null || name.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter NAME has an invalid value: ''^RENPARM+8~RORRP038"));
        }
        if (oldInst == null || oldInst.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter OLDINST has an invalid value: ''^RENPARM+11~RORRP038"));
        }
        if (newInst == null || newInst.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter NEWINST has an invalid value: ''^RENPARM+14~RORRP038"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    // RPC 7: RCLIST^RORRP023
    private VistaRpc.RpcResponse listCoordinators(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        List<String> out = new ArrayList<>();
        String node = store.get("DIC4", regien.trim(), "14");
        int cnt = 0;
        if (node != null && !node.isBlank()) {
            for (String p : node.split("\\^", -1)) {
                if (p != null && !p.isBlank()) {
                    cnt++;
                    out.add(p);
                }
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 8: CPTLIST^RORRP042
    private VistaRpc.RpcResponse listCpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(1));
        String flags = nz(req.arg(2));
        String number = req.arg(3);
        int limit = limitOf(number);
        String prefix = part;
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // File 81 = CPT. Index "B" on .01 (CPT code). We iterate by code.
        for (String ien : store.orderIens("ICPT")) {
            if (cnt >= limit) {
                break;
            }
            String code = store.piece("ICPT", ien, "0", 1);
            if (code == null) {
                continue;
            }
            if (!prefix.isEmpty() && !code.toUpperCase().startsWith(prefix.toUpperCase())) {
                continue;
            }
            // REFINE: status from field 7 (inactive date), short name field 3
            String inact = nz(store.piece("ICPT", ien, "0", 7));
            boolean active = inact.isEmpty();
            if (active && !flags.contains("A")) {
                continue;
            }
            if (!active && !flags.contains("I")) {
                continue;
            }
            String shortName = nz(store.piece("ICPT", ien, "0", 3));
            StringBuilder line = new StringBuilder();
            line.append(ien).append('^');
            line.append(shortName).append('^');
            line.append(code).append('^');
            line.append('^');
            line.append(active ? "0" : "1").append('^');
            line.append(active ? "" : inact);
            cnt++;
            out.add(line.toString());
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 9: DIVLIST^RORRP015
    private VistaRpc.RpcResponse listDivisions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if ("??".equals(part)) {
            part = "";
        }
        String flags = nz(req.arg(1));
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // File 40.8 = MEDICAL CENTER DIVISION. Index B on .01 (NAME).
        // BUF="@;.01;1;.07I" -> pieces: 1=IEN, 2=NAME, 3=STATION NUMBER, 4=INACTIVE?
        for (String ien : store.orderIens("DG40.8")) {
            if (cnt >= limit) {
                break;
            }
            String name = store.piece("DG40.8", ien, "0", 1);
            if (name == null) {
                continue;
            }
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            String station = nz(store.piece("DG40.8", ien, "0", 2));
            cnt++;
            out.add(ien + "^" + name + "^" + station);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 10: DRUGLIST^RORRP017
    private VistaRpc.RpcResponse listDrugs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if (part.isEmpty()) {
            part = "??";
        }
        String flags = nz(req.arg(1));
        boolean generic = flags.contains("G");
        String number = req.arg(2);
        int limit = limitOf(number);
        String prefix = "??".equals(part) ? "" : part;
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // Dispensed: file 50 (PSS50). Generic: file 50.6 (PSN50P6).
        String global = generic ? "PSN50P6" : "PSS50";
        // Build name->ien map from "B" index
        TreeMap<String, List<String>> byName = new TreeMap<>();
        for (String ien : store.orderIens(global)) {
            String name = store.piece(global, ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            byName.computeIfAbsent(name, x -> new ArrayList<>()).add(ien);
        }
        for (Map.Entry<String, List<String>> e : byName.entrySet()) {
            String name = e.getKey();
            if (!prefix.isEmpty() && !name.toUpperCase().startsWith(prefix.toUpperCase())) {
                continue;
            }
            for (String ien : e.getValue()) {
                if (cnt >= limit) {
                    break;
                }
                String nm = store.piece(global, ien, "0", 1);
                if (nm == null || nm.isEmpty()) {
                    continue;
                }
                StringBuilder line = new StringBuilder();
                line.append(ien).append('^').append(nm);
                if (!generic) {
                    line.append('^').append(nz(store.piece(global, ien, "0", 2)));
                }
                cnt++;
                out.add(line.toString());
            }
            if (cnt >= limit) {
                break;
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 11: GDLIST^RORRP035
    private VistaRpc.RpcResponse listGenericDrugs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        String group = req.arg(1);
        String groupCode = isPositive(group) ? group.trim() : "";
        // File 799.51 = ROR REGISTRY DRUG. Index "ARDG" on field .04 (group ien).
        // We list entries where field .04 (group ien) matches the group's ien.
        // Resolve group code -> group ien via file 799.5 (ROR DRUG GROUP) index "B" on code.
        String groupIen = "";
        if (!groupCode.isEmpty()) {
            for (String gi : store.orderIens("ROR7995")) {
                String code = store.piece("ROR7995", gi, "0", 1);
                if (groupCode.equals(code)) {
                    groupIen = gi;
                    break;
                }
            }
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("ROR79951")) {
            String node = store.get("ROR79951", ien, "0");
            if (node == null) {
                continue;
            }
            String reg = nz(pieceOf(node, 2));
            if (!reg.equals(regien.trim())) {
                continue;
            }
            String grpIen = nz(pieceOf(node, 3));
            if (!groupIen.isEmpty() && !groupIen.equals(grpIen)) {
                continue;
            }
            String name = nz(pieceOf(node, 1));
            String grpCode = "";
            if (!grpIen.isEmpty() && store.exists("ROR7995", grpIen)) {
                grpCode = nz(store.piece("ROR7995", grpIen, "0", 1));
            }
            cnt++;
            out.add(ien + "^" + name + "^" + grpCode);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 12: HLOCLIST^RORRP015
    private VistaRpc.RpcResponse listHospitalLocations(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hltTypes = nz(req.arg(0)).toUpperCase().replace(" ", "");
        String divIen = req.arg(1);
        String part = nz(req.arg(2));
        String flags = nz(req.arg(3));
        String number = req.arg(4);
        int limit = limitOf(number);
        int div = isPositive(divIen) ? Integer.parseInt(divIen.trim()) : 0;
        Set<String> typeSet = new java.util.HashSet<>();
        if (!hltTypes.isEmpty()) {
            for (String t : hltTypes.split(",", -1)) {
                if (!t.isEmpty()) {
                    typeSet.add(t);
                }
            }
        }
        if (!flags.contains("A") && !flags.contains("I")) {
            flags = flags + "A";
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("SC")) {
            if (cnt >= limit) {
                break;
            }
            String name = store.piece("SC", ien, "0", 1);
            if (name == null) {
                continue;
            }
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            String type = nz(store.piece("SC", ien, "0", 3));
            if (!typeSet.isEmpty() && !typeSet.contains(type)) {
                continue;
            }
            String locDiv = nz(store.piece("SC", ien, "0", 15));
            if (div > 0 && !String.valueOf(div).equals(locDiv)) {
                continue;
            }
            // ACTLOC: active if field 2 (inactive date) empty
            String inact = nz(store.piece("SC", ien, "0", 2));
            boolean active = inact.isEmpty();
            if (!flags.contains("A") && active) {
                continue;
            }
            if (!flags.contains("I") && !active) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 13: RORINV^RORRP017
    private VistaRpc.RpcResponse listInvestigationalDrugs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if ("??".equals(part)) {
            part = "";
        }
        String flags = nz(req.arg(1));
        String regClass = "1".equals(flags) ? "IN140" : ("2".equals(flags) ? "IN150" : "");
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("PSS50")) {
            if (cnt >= limit) {
                break;
            }
            String name = store.piece("PSS50", ien, "0", 1);
            if (name == null) {
                continue;
            }
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            String clas = nz(store.piece("PSS50", ien, "25", 2));
            if (!regClass.isEmpty() && !regClass.equals(clas)) {
                continue;
            }
            String pntr = nz(store.piece("PSS50", ien, "20", 1));
            cnt++;
            out.add(pntr + "^" + name);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 14: LSTITEMS^RORRP012
    private VistaRpc.RpcResponse listItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        String type = req.arg(1);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter REGIEN has an invalid value: '" + nz(regien) + "'^LSTITEMS+6~RORRP012"));
        }
        if (!isPositive(type)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                    "-88^1",
                    "-88^Parameter TYPE has an invalid value: '" + nz(type) + "'^LSTITEMS+12~RORRP012"));
        }
        List<String> out = new ArrayList<>();
        String node = store.get("DIC4", regien.trim(), "items");
        int cnt = 0;
        if (node != null && !node.isBlank()) {
            for (String p : node.split("\\^", -1)) {
                if (p != null && !p.isBlank()) {
                    cnt++;
                    out.add(p);
                }
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 15: LDLIST^RORRP032
    private VistaRpc.RpcResponse listLocalDrugs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        String group = req.arg(1);
        String groupCode = isPositive(group) ? group.trim() : "";
        List<String> out = new ArrayList<>();
        String node = store.get("DIC4", regien.trim(), "29");
        int cnt = 0;
        if (node != null && !node.isBlank()) {
            for (String p : node.split("\\^", -1)) {
                if (p == null || p.isBlank()) {
                    continue;
                }
                if (!groupCode.isEmpty() && !groupCode.equals(p)) {
                    continue;
                }
                cnt++;
                out.add(p);
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 16: LTLIST^RORRP031
    private VistaRpc.RpcResponse listLocalLabTests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        String group = req.arg(1);
        String groupCode = isPositive(group) ? group.trim() : "";
        List<String> out = new ArrayList<>();
        String node = store.get("DIC4", regien.trim(), "28");
        int cnt = 0;
        if (node != null && !node.isBlank()) {
            for (String p : node.split("\\^", -1)) {
                if (p == null || p.isBlank()) {
                    continue;
                }
                if (!groupCode.isEmpty() && !groupCode.equals(p)) {
                    continue;
                }
                cnt++;
                out.add(p);
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 17: GETPLIST^RORRP038
    private VistaRpc.RpcResponse listParameterInstances(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = nz(req.arg(0));
        if (name.isEmpty()) {
            name = "ROR GUI PARAMETER";
        }
        String entity = nz(req.arg(1));
        if (entity.isEmpty()) {
            entity = "ALL";
        }
        String prefix = nz(req.arg(2));
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // GETLST^XPAR returns instances of the parameter for the entity.
        // In the store, XTV898951 is keyed by entity|paramName|instance.
        // We enumerate all entries and filter by entity and name.
        // Fallback: enumerate XTV898951 keys via orderIens won't work (composite keys).
        // Instead, look for a dedicated instances node.
        String instNode = store.get("XTV898951", entity + "|" + name, "instances");
        List<String> instances = new ArrayList<>();
        if (instNode != null && !instNode.isBlank()) {
            for (String p : instNode.split("\\^", -1)) {
                if (p != null && !p.isBlank()) {
                    instances.add(p);
                }
            }
        }
        // Also try the "0" node of the entity|name key
        if (instances.isEmpty()) {
            String node = store.get("XTV898951", entity + "|" + name, "0");
            if (node != null && !node.isBlank()) {
                for (String p : node.split("\\^", -1)) {
                    if (p != null && !p.isBlank()) {
                        instances.add(p);
                    }
                }
            }
        }
        for (String inst : instances) {
            if (!prefix.isEmpty() && !inst.startsWith(prefix)) {
                continue;
            }
            String stripped = prefix.isEmpty() ? inst : inst.substring(Math.min(prefix.length(), inst.length()));
            cnt++;
            out.add(stripped);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 18: PTLIST^RORRP019
    private VistaRpc.RpcResponse listPatients(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        String date = req.arg(1);
        String part = nz(req.arg(2));
        String flags = nz(req.arg(3)).toUpperCase();
        String number = req.arg(4);
        int limit = limitOf(number);
        // Default: include registry patients (C and P flags)
        String tmp = flags.replace("C", "").replace("P", "");
        if (flags.contains("2")) {
            flags = tmp;
        } else if (tmp.equals(flags)) {
            flags = flags + "CP";
        } else if (isPositive(date)) {
            flags = flags + "C";
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // Registry patients: file 798 (ROR REGISTRY PATIENT). Index "B" on .01 (NAME).
        // We list entries where field .02 (registry ien) matches regien.
        for (String ien : store.orderIens("RORDATA798")) {
            if (cnt >= limit) {
                break;
            }
            String node = store.get("RORDATA798", ien, "0");
            if (node == null) {
                continue;
            }
            String reg = nz(pieceOf(node, 2));
            if (!reg.equals(regien.trim())) {
                continue;
            }
            String name = nz(pieceOf(node, 1));
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 19: RORGEN^RORRP017
    private VistaRpc.RpcResponse listRegistryDrugs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if (part.isEmpty()) {
            part = "??";
        }
        String prefix = "??".equals(part) ? "" : part;
        String flags = nz(req.arg(1));
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // File 799.51 = ROR REGISTRY DRUG. Index "B" on .01 (NAME).
        // Fields: .01=NAME, .02=REGID, .04=RRIEN
        TreeMap<String, List<String>> byName = new TreeMap<>();
        for (String ien : store.orderIens("ROR79951")) {
            String name = store.piece("ROR79951", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            byName.computeIfAbsent(name, x -> new ArrayList<>()).add(ien);
        }
        for (Map.Entry<String, List<String>> e : byName.entrySet()) {
            String name = e.getKey();
            if (!prefix.isEmpty() && !name.toUpperCase().startsWith(prefix.toUpperCase())) {
                continue;
            }
            for (String ien : e.getValue()) {
                if (cnt >= limit) {
                    break;
                }
                String node = store.get("ROR79951", ien, "0");
                if (node == null) {
                    continue;
                }
                String regid = nz(pieceOf(node, 2));
                if (!flags.isEmpty() && !flags.equals(regid)) {
                    continue;
                }
                String rrien = nz(pieceOf(node, 4));
                cnt++;
                out.add(rrien + "^" + name);
            }
            if (cnt >= limit) {
                break;
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 20: USERLIST^RORRP013
    private VistaRpc.RpcResponse listRegistryUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        String reg = regien.trim();
        // Browse security keys of the registry: ^ROR(798.1,REGIEN,18,"B",NAME)
        // In store: ROR7981, ien=regien, sub "18" -> "B" index of key names.
        Map<String, Integer> userAccess = new LinkedHashMap<>();
        // Collect key names from node 18
        List<String> keyNames = new ArrayList<>();
        String node18 = store.get("ROR7981", reg, "18");
        if (node18 != null && !node18.isBlank()) {
            for (String p : node18.split("\\^", -1)) {
                if (p != null && !p.isBlank()) {
                    keyNames.add(p);
                }
            }
        }
        // Also try sub-entries under 18
        List<String> subEntries = store.getSubEntries("ROR7981", reg, "18");
        if (subEntries != null) {
            for (String s : subEntries) {
                if (s != null && !s.isBlank() && !keyNames.contains(s)) {
                    keyNames.add(s);
                }
            }
        }
        for (String keyName : keyNames) {
            boolean admin = keyName.startsWith("ROR") && keyName.contains("ADMIN");
            int access = admin ? 2 : 1;
            // Find holders of this key in ^XUSEC("KEY",DUZ)
            // In store: XUSEC, ien=keyName, sub=duz
            List<String> holders = store.getSubEntries("XUSEC", keyName, "0");
            if (holders == null) {
                holders = new ArrayList<>();
            }
            // Also check direct node
            String holderNode = store.get("XUSEC", keyName, "0");
            if (holderNode != null && !holderNode.isBlank()) {
                for (String h : holderNode.split("\\^", -1)) {
                    if (h != null && !h.isBlank() && !holders.contains(h)) {
                        holders.add(h);
                    }
                }
            }
            for (String duz : holders) {
                if (duz == null || duz.isBlank()) {
                    continue;
                }
                int cur = userAccess.getOrDefault(duz, 0);
                if (access > cur) {
                    userAccess.put(duz, access);
                }
            }
        }
        // Add authorized IRM personnel (ROR VA IRM key, access 3)
        List<String> irmHolders = store.getSubEntries("XUSEC", "ROR VA IRM", "0");
        if (irmHolders == null) {
            irmHolders = new ArrayList<>();
        }
        String irmNode = store.get("XUSEC", "ROR VA IRM", "0");
        if (irmNode != null && !irmNode.isBlank()) {
            for (String h : irmNode.split("\\^", -1)) {
                if (h != null && !h.isBlank() && !irmHolders.contains(h)) {
                    irmHolders.add(h);
                }
            }
        }
        for (String duz : irmHolders) {
            if (duz == null || duz.isBlank()) {
                continue;
            }
            userAccess.put(duz, 3);
        }
        // Sort by user name
        TreeMap<String, List<String>> byName = new TreeMap<>();
        for (Map.Entry<String, Integer> e : userAccess.entrySet()) {
            String duz = e.getKey();
            String name = nz(k.diqGet1(200, duz, ".01", ""));
            if (name.isEmpty()) {
                continue;
            }
            byName.computeIfAbsent(name, x -> new ArrayList<>()).add(duz);
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (Map.Entry<String, List<String>> e : byName.entrySet()) {
            String name = e.getKey();
            for (String duz : e.getValue()) {
                int access = userAccess.getOrDefault(duz, 0);
                cnt++;
                out.add(duz + "^" + name + "^^^" + access);
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 21: SELRULES^RORRP014
    private VistaRpc.RpcResponse listSelectionRules(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String regien = req.arg(0);
        if (!isPositive(regien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-88^Missing or invalid REGIEN parameter"));
        }
        List<String> out = new ArrayList<>();
        String node = store.get("DIC4", regien.trim(), "3");
        int cnt = 0;
        if (node != null && !node.isBlank()) {
            for (String p : node.split("\\^", -1)) {
                if (p == null || p.isBlank()) {
                    continue;
                }
                cnt++;
                out.add(p);
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 22: STATELST^RORRP029
    private VistaRpc.RpcResponse listStates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("DIC5")) {
            if (cnt >= limit) {
                break;
            }
            String name = store.piece("DIC5", ien, "0", 1);
            if (name == null) {
                continue;
            }
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 23: VACLASS^RORRP017
    private VistaRpc.RpcResponse listVaDrugClasses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if ("??".equals(part)) {
            part = "";
        }
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        // File 50.605 = VA DRUG CLASS. Index "B" on .01 (CODE) or "N" on name.
        for (String ien : store.orderIens("PS50.605")) {
            if (cnt >= limit) {
                break;
            }
            String code = store.piece("PS50.605", ien, "0", 1);
            if (code == null) {
                continue;
            }
            if (!part.isEmpty() && !code.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            String name = nz(store.piece("PS50.605", ien, "0", 2));
            cnt++;
            out.add(ien + "^" + name + "^" + code);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 24: VUMLIST^RORRP013
    private VistaRpc.RpcResponse listVistaUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String part = nz(req.arg(0));
        if ("??".equals(part)) {
            part = "";
        }
        String flags = nz(req.arg(1));
        String number = req.arg(2);
        int limit = limitOf(number);
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("VA200")) {
            if (cnt >= limit) {
                break;
            }
            String name = store.piece("VA200", ien, "0", 1);
            if (name == null) {
                continue;
            }
            if (!part.isEmpty() && !name.toUpperCase().startsWith(part.toUpperCase())) {
                continue;
            }
            cnt++;
            out.add(ien + "^" + name);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}