package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class CRHD562S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "CRHD";
    }

    @Override
    public int packageIen() {
        return 562;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "CRHD ADDITIONAL USER INFO",
                "CRHD GET ORDERABLE ITEMS",
                "CRHD GET USER DIVISIONS",
                "CRHD HOT TEAM LIST",
                "CRHD HOT TEAM MGR",
                "CRHD LIST DIVISIONS",
                "CRHD LIST SERVICES",
                "CRHD MGR",
                "CRHD PAT ACTMEDS",
                "CRHD PAT ALLERGIES",
                "CRHD PAT CODESTS",
                "CRHD TM PRV LIST",
                "CRHD USER PHONE NUMBERS",
                "CRHD ALL USER PARAMETERS",
                "CRHD AVAILABLE PARAMETERS",
                "CRHD COMB TM LIST",
                "CRHD DEFAULT PREFERENCE",
                "CRHD GET DNR TITLES",
                "CRHD GET PAT LIST",
                "CRHD GET TEAM FILENAME",
                "CRHD GET TEAM PHONE NUMBERS",
                "CRHD GET USER PARAMETERS",
                "CRHD HOT PATPRV",
                "CRHD HOT PRV INFO"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "CRHD ADDITIONAL USER INFO" -> additionalUserInfo(req, store);
            case "CRHD GET ORDERABLE ITEMS" -> getOrderableItems(req, store);
            case "CRHD GET USER DIVISIONS" -> getUserDivisions(req, store);
            case "CRHD HOT TEAM LIST" -> hotTeamList(req, store);
            case "CRHD HOT TEAM MGR" -> hotTeamMgr(req, store);
            case "CRHD LIST DIVISIONS" -> listDivisions(req, store);
            case "CRHD LIST SERVICES" -> listServices(req, store);
            case "CRHD MGR" -> mgr(req, store);
            case "CRHD PAT ACTMEDS" -> patActMeds(req, store);
            case "CRHD PAT ALLERGIES" -> patAllergies(req, store);
            case "CRHD PAT CODESTS" -> patCodests(req, store);
            case "CRHD TM PRV LIST" -> tmPrvList(req, store);
            case "CRHD USER PHONE NUMBERS" -> userPhoneNumbers(req, store);
            case "CRHD ALL USER PARAMETERS" -> allUserParameters(req, store);
            case "CRHD AVAILABLE PARAMETERS" -> availableParameters(req, store);
            case "CRHD COMB TM LIST" -> combTmList(req, store);
            case "CRHD DEFAULT PREFERENCE" -> defaultPreference(req, store);
            case "CRHD GET DNR TITLES" -> getDnrTitles(req, store);
            case "CRHD GET PAT LIST" -> getPatList(req, store);
            case "CRHD GET TEAM FILENAME" -> getTeamFilename(req, store);
            case "CRHD GET TEAM PHONE NUMBERS" -> getTeamPhoneNumbers(req, store);
            case "CRHD GET USER PARAMETERS" -> getUserParameters(req, store);
            case "CRHD HOT PATPRV" -> hotPatPrv(req, store);
            case "CRHD HOT PRV INFO" -> hotPrvInfo(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static String pieceOf(String s, String delim, int p) {
        return VistaGlobalStore.pieceOf(s, delim, p);
    }

    // AUSRINFO^CRHDUT2
    private VistaRpc.RpcResponse additionalUserInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String usr = req.arg(0);
        if (usr == null || usr.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD ADDITIONAL USER INFO", List.of("^^"));
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String office = k.diqGet1(200, usr, 132, "E");
        String pager = k.diqGet1(200, usr, 138, "E");
        String team = k.xparGet("USR." + usr, "ORLP DEFAULT TEAM", 1);
        String line = safe(office) + "^" + safe(pager) + "^" + safe(team);
        return VistaRpc.RpcResponse.array("CRHD ADDITIONAL USER INFO", List.of(line));
    }

    // LORDITM^CRHDDR
    private VistaRpc.RpcResponse getOrderableItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (dir == null || dir.isEmpty()) {
            dir = "1";
        }
        boolean forward = !"-1".equals(dir);
        int max = 44;
        String today = VistaKernelLib.dtFm();
        List<String> out = new ArrayList<>();
        int count = 0;
        String cur = from == null ? "" : from;
        while (count < max) {
            String nextName = nextName(store, cur, forward);
            if (nextName == null || nextName.isEmpty()) {
                break;
            }
            cur = nextName;
            List<String> iens = store.getSubEntries("ORD10143", "B", cur);
            if (iens == null) {
                iens = new ArrayList<>();
            }
            if (!forward) {
                java.util.Collections.reverse(iens);
            }
            for (String ien : iens) {
                if (count >= max) {
                    break;
                }
                String node1 = store.get("ORD10143", ien, ".1");
                if (node1 != null && !node1.isEmpty()) {
                    String p1 = pieceOf(node1, "^", 1);
                    long inact = parseLong(p1);
                    long todayL = parseLong(today);
                    if (inact > 0 && todayL > 0 && inact < todayL) {
                        continue;
                    }
                }
                count++;
                out.add(ien + "^" + cur);
            }
        }
        return VistaRpc.RpcResponse.array("CRHD GET ORDERABLE ITEMS", out);
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static String nextName(VistaGlobalStore store, String cur, boolean forward) {
        List<String> browsed = store.browseByName("ORD10143", cur, forward ? 1 : -1, 1);
        if (browsed != null && !browsed.isEmpty()) {
            String n = browsed.get(0);
            if (n != null && !n.equals(cur)) {
                return n;
            }
        }
        return null;
    }

    // USERDIV^CRHD5
    private VistaRpc.RpcResponse getUserDivisions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> out = new ArrayList<>();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD GET USER DIVISIONS", out);
        }
        Map<String, String> divs = new LinkedHashMap<>();
        List<String> divIens = store.getSubEntries("VA200", duz, "2");
        if (divIens != null) {
            for (String divIen : divIens) {
                String node = store.getSub("VA200", duz, "2", divIen);
                String val = pieceOf(node, "^", 2);
                divs.put(divIen, val == null ? "" : val);
            }
        }
        int c = 0;
        for (Map.Entry<String, String> e : divs.entrySet()) {
            if ("1".equals(e.getValue())) {
                c++;
                String name = store.piece("DIC4", e.getKey(), "0", 1);
                out.add(e.getKey() + "^" + safe(name) + "^1");
            }
        }
        for (Map.Entry<String, String> e : divs.entrySet()) {
            if (!"1".equals(e.getValue())) {
                c++;
                String name = store.piece("DIC4", e.getKey(), "0", 1);
                out.add(e.getKey() + "^" + safe(name) + "^0");
            }
        }
        return VistaRpc.RpcResponse.array("CRHD GET USER DIVISIONS", out);
    }

    // HOLIST^CRHD9
    private VistaRpc.RpcResponse hotTeamList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("0^No List Found");
        List<String> teams = store.orderIens("CRHD1833");
        int c = 0;
        for (String ien : teams) {
            String name = store.piece("CRHD1833", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            c++;
            out.add(ien + "^" + name + "^HOTEAM");
        }
        if (c > 0) {
            out.remove(0);
        }
        return VistaRpc.RpcResponse.array("CRHD HOT TEAM LIST", out);
    }

    // HOTMMGR^CRHD1
    private VistaRpc.RpcResponse hotTeamMgr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD HOT TEAM MGR", "0");
        }
        String keys = store.get("VA200", duz, "51");
        boolean has = keys != null && keys.contains("CRHD HOT TEAM MGR");
        return VistaRpc.RpcResponse.single("CRHD HOT TEAM MGR", has ? "1" : "0");
    }

    // DIV^CRHD5
    private VistaRpc.RpcResponse listDivisions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        List<String> names = store.getSubEntries("DIC4", "B", null);
        if (names == null) {
            names = new ArrayList<>();
        }
        for (String name : names) {
            List<String> iens = store.getSubEntries("DIC4", "B", name);
            if (iens == null || iens.isEmpty()) {
                continue;
            }
            String ien = iens.get(0);
            String ina = k.diqGet1(4, ien, 101, "I");
            if (ina == null || ina.isEmpty() || "0".equals(ina)) {
                out.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array("CRHD LIST DIVISIONS", out);
    }

    // SRV^CRHD5
    // F  S CRHDNAME=$O(^DIC(49,"B",CRHDNAME)) Q:CRHDNAME=""  S CRHDIEN=$O(^(CRHDNAME,0)) D
    //   . S CRHDY(CRHDI)=CRHDIEN_"^"_CRHDNAME,CRHDI=CRHDI+1
    private VistaRpc.RpcResponse listServices(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String name = "";
        while (true) {
            String next = store.treeOrder("DIC", 1, "49", "B", name);
            if (next == null || next.isEmpty()) {
                break;
            }
            name = next;
            String ien = store.treeOrder("DIC", 1, "49", "B", name, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array("CRHD LIST SERVICES", out);
    }

    // MGR^CRHD7
    private VistaRpc.RpcResponse mgr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD MGR", "0");
        }
        String keys = store.get("VA200", duz, "51");
        boolean has = keys != null && keys.contains("CRHD SHIFT CHG HANDOFF MGR");
        return VistaRpc.RpcResponse.single("CRHD MGR", has ? "1" : "0");
    }

    // ACTMED^CRHD -> ACTMED^CRHDUT
    // Reads active meds from ^PS(55,DFN,...) / ^PSRX via ORWPS-style data.
    // Returns count line at position tnum, then med lines.
    private VistaRpc.RpcResponse patActMeds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String str = req.arg(0);
        List<String> out = new ArrayList<>();
        if (str == null) {
            str = "";
        }
        String dfn = pieceOf(str, "^", 1);
        String cat = pieceOf(str, "^", 2);
        if (cat == null || cat.isEmpty()) {
            cat = "I";
        }
        String hdr = pieceOf(str, "^", 5);
        int num = (int) parseLong(pieceOf(str, "^", 4));
        int tnum = num + 1;
        num = num + 1;
        num = num + 1;

        List<String> meds = new ArrayList<>();
        if (dfn != null && !dfn.isEmpty()) {
            // Active outpatient meds: ^PSRX("AC",DFN,...) or ^PS(55,DFN,5,...)
            // Use ^PS(55,DFN,5) for unit dose / active orders
            List<String> rxIens = store.getSubEntries("PS55", dfn, "5");
            if (rxIens != null) {
                for (String rxIen : rxIens) {
                    String node = store.getSub("PS55", dfn, "5", rxIen);
                    if (node == null || node.isEmpty()) {
                        continue;
                    }
                    String drug = pieceOf(node, "^", 1);
                    if (drug == null || drug.isEmpty()) {
                        continue;
                    }
                    String drugName = store.piece("PS50", drug, "0", 1);
                    if (drugName == null || drugName.isEmpty()) {
                        drugName = drug;
                    }
                    meds.add(drugName);
                }
            }
            // Active outpatient meds from ^PSRX("AC",DFN)
            List<String> acIens = store.getSubEntries("PSRX", "AC", dfn);
            if (acIens != null) {
                for (String rxIen : acIens) {
                    String node = store.get("PSRX", rxIen, "0");
                    if (node == null || node.isEmpty()) {
                        continue;
                    }
                    String drug = pieceOf(node, "^", 6);
                    if (drug == null || drug.isEmpty()) {
                        continue;
                    }
                    String drugName = store.piece("PS50", drug, "0", 1);
                    if (drugName == null || drugName.isEmpty()) {
                        drugName = drug;
                    }
                    meds.add(drugName);
                }
            }
        }

        List<String> finalOut = new ArrayList<>();
        finalOut.add(String.valueOf(meds.size()));
        if (hdr != null && !hdr.isEmpty()) {
            finalOut.add("Meds: ");
        }
        finalOut.addAll(meds);
        return VistaRpc.RpcResponse.array("CRHD PAT ACTMEDS", finalOut);
    }

    // ALG^CRHD -> ALG^CRHDUT -> LIST^ORQQAL
    // Reads patient allergies from ^GMR(120.8,"B",DFN,...) / ^GMR(120.85)
    private VistaRpc.RpcResponse patAllergies(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String str = req.arg(0);
        List<String> out = new ArrayList<>();
        if (str == null) {
            str = "";
        }
        String dfn = pieceOf(str, "^", 1);
        String hdr = pieceOf(str, "^", 3);
        int num = (int) parseLong(pieceOf(str, "^", 2));
        int tnum = num + 1;
        num = num + 1;
        num = num + 1;

        List<String> algLines = new ArrayList<>();
        boolean hasAssessment = false;
        boolean hasAllergies = false;

        if (dfn != null && !dfn.isEmpty()) {
            // Check allergy assessment: ^GMR(120.8,"B",DFN) or patient file 120.86
            // Allergy entries: ^GMR(120.8,"B",DFN,ien) -> ien in 120.8
            List<String> algIens = store.getSubEntries("GMR1208", "B", dfn);
            if (algIens != null && !algIens.isEmpty()) {
                hasAssessment = true;
                for (String algIen : algIens) {
                    String node = store.get("GMR1208", algIen, "0");
                    if (node == null || node.isEmpty()) {
                        continue;
                    }
                    // piece 1 = patient, piece 2 = allergen/reactant
                    String allergen = pieceOf(node, "^", 2);
                    if (allergen == null || allergen.isEmpty()) {
                        continue;
                    }
                    hasAllergies = true;
                    // Resolve allergen name if pointer
                    String allergenName = allergen;
                    if (allergen.startsWith("`")) {
                        allergenName = allergen.substring(1);
                    }
                    // Severity: piece 3
                    String severity = pieceOf(node, "^", 3);
                    // Signs/symptoms: ^GMR(120.8,algIen,"S",...)
                    StringBuilder signs = new StringBuilder();
                    String sIdx = "";
                    while (true) {
                        String nextS = store.treeOrder("GMR", 1, "120.8", algIen, "S", sIdx);
                        if (nextS == null || nextS.isEmpty()) {
                            break;
                        }
                        sIdx = nextS;
                        String sNode = store.treeGet("GMR", "120.8", algIen, "S", sIdx);
                        if (sNode == null || sNode.isEmpty()) {
                            continue;
                        }
                        String sign = pieceOf(sNode, ";", 1);
                        if (sign == null || sign.isEmpty()) {
                            continue;
                        }
                        if (signs.length() > 0) {
                            signs.append("; ");
                        }
                        signs.append(sign);
                    }
                    String line = safe(severity) + "^" + safe(allergenName) + "^" + signs;
                    algLines.add(line);
                }
            }
        }

        List<String> finalOut = new ArrayList<>();
        if (!hasAssessment) {
            finalOut.add("1");
            if (hdr != null && !hdr.isEmpty()) {
                finalOut.add("Allergies: ");
            }
            finalOut.add("No Allergy Assessment");
            return VistaRpc.RpcResponse.array("CRHD PAT ALLERGIES", finalOut);
        }
        if (!hasAllergies) {
            finalOut.add("1");
            if (hdr != null && !hdr.isEmpty()) {
                finalOut.add("Allergies: ");
            }
            finalOut.add("No Known Allergies");
            return VistaRpc.RpcResponse.array("CRHD PAT ALLERGIES", finalOut);
        }
        finalOut.add(String.valueOf(algLines.size()));
        if (hdr != null && !hdr.isEmpty()) {
            finalOut.add("Allergies: ");
        }
        for (String line : algLines) {
            finalOut.add(safe(pieceOf(line, "^", 2)));
        }
        return VistaRpc.RpcResponse.array("CRHD PAT ALLERGIES", finalOut);
    }

    // CODESTS^CRHD -> CODESTS^CRHD2
    private VistaRpc.RpcResponse patCodests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String str = req.arg(0);
        List<String> out = new ArrayList<>();
        if (str == null) {
            str = "";
        }
        out.add("1");
        out.add("Code Status Not Found");
        return VistaRpc.RpcResponse.array("CRHD PAT CODESTS", out);
    }

    // TMLIST^CRHD10
    private VistaRpc.RpcResponse tmPrvList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("No list found");
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD TM PRV LIST", out);
        }
        String teamName = pieceOf(tm, "^", 2);
        if (teamName == null || teamName.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD TM PRV LIST", out);
        }
        List<String> teams = store.searchByNamePrefix("CRHD1834", teamName, 1);
        if (teams.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD TM PRV LIST", out);
        }
        out.remove(0);
        Map<String, String> sorted = new LinkedHashMap<>();
        List<String> provs = store.orderIens("CRHD1834");
        for (String provIen : provs) {
            String prov = store.piece("CRHD1834", provIen, "0", 1);
            if (prov == null || prov.isEmpty()) {
                continue;
            }
            String pname = store.piece("VA200", prov, "0", 1);
            if (pname == null || pname.isEmpty()) {
                continue;
            }
            String type = store.piece("CRHD1834", provIen, "0", 2);
            if (type == null || type.isEmpty()) {
                type = "ZNOTYPE";
            }
            sorted.put(type + "|" + pname, prov + "^" + pname + "^" + safe(type));
        }
        out.addAll(sorted.values());
        return VistaRpc.RpcResponse.array("CRHD TM PRV LIST", out);
    }

    // USERPHPG^CRHD9
    private VistaRpc.RpcResponse userPhoneNumbers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD USER PHONE NUMBERS", "^");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String office = k.diqGet1(200, duz, 132, "E");
        String pager = k.diqGet1(200, duz, 138, "E");
        String o = (office != null && office.length() > 2) ? office : "";
        String p = (pager != null && pager.length() > 2) ? pager : "";
        return VistaRpc.RpcResponse.single("CRHD USER PHONE NUMBERS", o + "^" + p);
    }

    // GETALLP^CRHD4
    private VistaRpc.RpcResponse allUserParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String usr = req.arg(0);
        String div = req.arg(1);
        List<String> out = new ArrayList<>();
        if (usr == null || usr.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD ALL USER PARAMETERS", out);
        }
        List<String> params = store.orderIens("CRHD183");
        for (String p : params) {
            String name = store.piece("CRHD183", p, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(p + "^" + name);
        }
        if (div != null && !div.isEmpty()) {
            out.add("DIV^" + div);
        }
        return VistaRpc.RpcResponse.array("CRHD ALL USER PARAMETERS", out);
    }

    // GETALLPL^CRHD11
    private VistaRpc.RpcResponse availableParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String div = req.arg(1);
        List<String> out = new ArrayList<>();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD AVAILABLE PARAMETERS", out);
        }
        List<String> params = store.orderIens("CRHD183");
        for (String p : params) {
            String name = store.piece("CRHD183", p, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(p + "^" + name);
        }
        if (div != null && !div.isEmpty()) {
            out.add("DIV^" + div);
        }
        return VistaRpc.RpcResponse.array("CRHD AVAILABLE PARAMETERS", out);
    }

    // TMCOMB^CRHD10
    private VistaRpc.RpcResponse combTmList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> out = new ArrayList<>();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD COMB TM LIST", out);
        }
        List<String> srcs = store.orderIens("OR10024");
        for (String src : srcs) {
            String val = store.get("OR10024", src, "0");
            if (val == null || val.isEmpty()) {
                continue;
            }
            String fn = pieceOf(pieceOf(val, ";", 2), "(", 2);
            String name = store.piece("VA200", fn, "0", 1);
            out.add(val + "^" + safe(name));
        }
        return VistaRpc.RpcResponse.array("CRHD COMB TM LIST", out);
    }

    // DEFPREF^CRHD11
    private VistaRpc.RpcResponse defaultPreference(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String usr = req.arg(0);
        List<String> out = new ArrayList<>();
        if (usr == null || usr.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD DEFAULT PREFERENCE", out);
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String pref = k.xparGet("USR." + usr, "ORLP DEFAULT TEAM", 1);
        if (pref == null || pref.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD DEFAULT PREFERENCE", out);
        }
        if (!pref.contains("|")) {
            String name = store.piece("CRHD183", pref, "0", 1);
            out.add(pref + "^" + safe(name) + "^" + safe(name) + "^DEF");
        } else {
            String second = pieceOf(pref, "^", 2);
            out.add(second.replace("|", "^") + "^D");
        }
        return VistaRpc.RpcResponse.array("CRHD DEFAULT PREFERENCE", out);
    }

    // GETDNRT^CRHD4
    private VistaRpc.RpcResponse getDnrTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String usr = req.arg(0);
        String div = req.arg(1);
        List<String> out = new ArrayList<>();
        if (usr == null || usr.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD GET DNR TITLES", out);
        }
        List<String> dnrs = store.orderIens("CRHD183");
        for (String d : dnrs) {
            String title = store.piece("CRHD183", d, "0", 2);
            if (title == null || title.isEmpty()) {
                continue;
            }
            out.add(title);
        }
        if (div != null && !div.isEmpty()) {
            out.add("DIV^" + div);
        }
        return VistaRpc.RpcResponse.array("CRHD GET DNR TITLES", out);
    }

    // GETPTLST^CRHD3
    private VistaRpc.RpcResponse getPatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tml = req.arg(0);
        if (tml == null || tml.isEmpty()) {
            return VistaRpc.RpcResponse.empty("CRHD GET PAT LIST");
        }
        String lstt = VistaKernelLib.up(pieceOf(tml, "^", 3));
        if (lstt == null) {
            lstt = "";
        }
        boolean isTeam = "P".equals(lstt) || tml.contains("^TEAM") || "TEAM".equals(lstt);
        boolean isSpec = "SPECIALTY".equals(lstt);
        boolean isPatList = "PATLIST".equals(lstt) || tml.contains("PATLIST");
        boolean isWard = "WARD".equals(lstt);
        boolean isProv = "PROVIDER".equals(lstt) || tml.contains("PROVIDER");
        if (!isTeam && !isSpec && !isPatList && !isWard && !isProv) {
            return VistaRpc.RpcResponse.empty("CRHD GET PAT LIST");
        }
        return VistaRpc.RpcResponse.empty("CRHD GET PAT LIST");
    }

    // FILENGET^CRHD9
    private VistaRpc.RpcResponse getTeamFilename(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD GET TEAM FILENAME", "");
        }
        String teamName = pieceOf(tm, "^", 2);
        if (teamName == null || teamName.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD GET TEAM FILENAME", "");
        }
        List<String> teams = store.searchByNamePrefix("CRHD1834", teamName, 1);
        if (teams.isEmpty()) {
            return VistaRpc.RpcResponse.single("CRHD GET TEAM FILENAME", "");
        }
        String filename = store.piece("CRHD1834", teams.get(0), "0", 2);
        return VistaRpc.RpcResponse.single("CRHD GET TEAM FILENAME", safe(filename));
    }

    // TEAMMEM^CRHD7
    private VistaRpc.RpcResponse getTeamPhoneNumbers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        List<String> out = new ArrayList<>();
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD GET TEAM PHONE NUMBERS", out);
        }
        String type = pieceOf(tm, "^", 2);
        if ("USR".equals(type)) {
            String usr = pieceOf(tm, "^", 1);
            VistaKernelLib k = new VistaKernelLib(store);
            tm = k.xparGet("USR." + usr, "ORLP DEFAULT TEAM", 1);
            if (tm == null) {
                tm = "";
            }
        }
        String teamIen = pieceOf(tm, "^", 1);
        if (teamIen == null || teamIen.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD GET TEAM PHONE NUMBERS", out);
        }
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> provs = store.orderIens("OR10021");
        Map<String, String> sorted = new LinkedHashMap<>();
        for (String provIen : provs) {
            String prov = store.piece("OR10021", provIen, "0", 1);
            if (prov == null || prov.isEmpty()) {
                continue;
            }
            String name = store.piece("VA200", prov, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            String office = k.diqGet1(200, prov, 132, "E");
            String pager = k.diqGet1(200, prov, 138, "E");
            sorted.put(name, prov + "^" + name + "^" + safe(office) + "^" + safe(pager));
        }
        out.addAll(sorted.values());
        return VistaRpc.RpcResponse.array("CRHD GET TEAM PHONE NUMBERS", out);
    }

    // GETIT^CRHD11
    private VistaRpc.RpcResponse getUserParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (mn == null || mn.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD GET USER PARAMETERS", out);
        }
        List<String> params = store.orderIens("CRHD183");
        for (String p : params) {
            String name = store.piece("CRHD183", p, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(p + "^" + name);
        }
        return VistaRpc.RpcResponse.array("CRHD GET USER PARAMETERS", out);
    }

    // PATPRV^CRHD9
    private VistaRpc.RpcResponse hotPatPrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("CRHD HOT PATPRV", out);
        }
        List<String> provs = store.orderIens("OR10021");
        for (String provIen : provs) {
            String prov = store.piece("OR10021", provIen, "0", 1);
            if (prov == null || prov.isEmpty()) {
                continue;
            }
            String name = store.piece("VA200", prov, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(prov + "^" + name);
        }
        return VistaRpc.RpcResponse.array("CRHD HOT PATPRV", out);
    }

    // PRVINFO^CRHD9
    private VistaRpc.RpcResponse hotPrvInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tm = req.arg(0);
        String duz = req.arg(1);
        if (tm == null || tm.isEmpty()) {
            return VistaRpc.RpcResponse.empty("CRHD HOT PRV INFO");
        }
        if (duz == null || duz.isEmpty()) {
            duz = "0";
        }
        String tmIen = tm;
        List<String> prvIens = store.getSubEntries("CRHD1833", tmIen, "2");
        if (prvIens == null || prvIens.isEmpty()) {
            return VistaRpc.RpcResponse.empty("CRHD HOT PRV INFO");
        }
        String prvIen = null;
        for (String pi : prvIens) {
            String node = store.getSub("CRHD1833", tmIen, "2", pi);
            if (node == null) {
                continue;
            }
            String p1 = pieceOf(node, "^", 1);
            if (duz.equals(p1)) {
                prvIen = pi;
                break;
            }
        }
        if (prvIen == null) {
            return VistaRpc.RpcResponse.empty("CRHD HOT PRV INFO");
        }
        String z0 = store.getSub("CRHD1833", tmIen, "2", prvIen);
        if (z0 == null) {
            z0 = "";
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String keys = store.get("VA200", duz, "51");
        boolean isMgr = keys != null && keys.contains("CRHD SHIFT CHG HANDOFF MGR");
        String termStat = k.diqGet1(200, duz, 3, "E");
        if ((termStat != null && termStat.contains("@")) || isMgr) {
            z0 = setPiece(z0, "^", 3, "1");
            z0 = setPiece(z0, "^", 4, "1");
        }
        String p1 = pieceOf(z0, "^", 1);
        String name = k.diqGet1(200, p1, 0.01, "E");
        int len = countPieces(z0, "^");
        StringBuilder rest = new StringBuilder();
        for (int i = 2; i <= len; i++) {
            if (i > 2) {
                rest.append("^");
            }
            rest.append(safe(pieceOf(z0, "^", i)));
        }
        String line = safe(p1) + "^" + safe(name) + "^" + rest.toString();
        return VistaRpc.RpcResponse.single("CRHD HOT PRV INFO", line);
    }

    private static String setPiece(String s, String delim, int p, String val) {
        if (s == null) {
            s = "";
        }
        String[] parts = s.split(java.util.regex.Pattern.quote(delim), -1);
        List<String> list = new ArrayList<>(java.util.Arrays.asList(parts));
        while (list.size() < p) {
            list.add("");
        }
        list.set(p - 1, val);
        return String.join(delim, list);
    }

    private static int countPieces(String s, String delim) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        return s.split(java.util.regex.Pattern.quote(delim), -1).length;
    }
}
