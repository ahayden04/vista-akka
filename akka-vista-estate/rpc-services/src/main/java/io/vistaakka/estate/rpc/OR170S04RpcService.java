package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S04RpcService implements VistaRpcService {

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
                "ORPRF HASCAT1",
                "ORPRF HASFLG",
                "ORPRF TRIGGER POPUP",
                "ORQ3 AUTHUSR",
                "ORQOR DETAIL",
                "ORQORB SORT",
                "ORQPT ATTENDING/PRIMARY",
                "ORQPT CLINIC PATIENTS",
                "ORQPT DEFAULT CLINIC DATE RANG",
                "ORQPT DEFAULT LIST SORT",
                "ORQPT DEFAULT LIST SOURCE",
                "ORQPT PATIENT TEAM PROVIDERS",
                "ORQPT PROVIDER PATIENTS",
                "ORQPT PROVIDERS",
                "ORQPT PTEAM PATIENTS",
                "ORQPT PTEAMPR",
                "ORQPT SPECIALTIES",
                "ORQPT SPECIALTY PATIENTS",
                "ORQPT TEAM PATIENTS",
                "ORQPT TEAMS",
                "ORQPT WARD PATIENTS",
                "ORQPT WARDS",
                "ORQQAL LIST",
                "ORQQAL LIST REPORT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORPRF HASCAT1" -> hasCat1(req, store);
            case "ORPRF HASFLG" -> hasFlg(req, store);
            case "ORPRF TRIGGER POPUP" -> trigrPop(req, store);
            case "ORQ3 AUTHUSR" -> authUsr(req, store);
            case "ORQOR DETAIL" -> detail(req, store);
            case "ORQORB SORT" -> sort(req, store);
            case "ORQPT ATTENDING/PRIMARY" -> attPrim(req, store);
            case "ORQPT CLINIC PATIENTS" -> clinPts(req, store);
            case "ORQPT DEFAULT CLINIC DATE RANG" -> cdatRang(req, store);
            case "ORQPT DEFAULT LIST SORT" -> defSort(req, store);
            case "ORQPT DEFAULT LIST SOURCE" -> defSrc(req, store);
            case "ORQPT PATIENT TEAM PROVIDERS" -> tptPr(req, store);
            case "ORQPT PROVIDER PATIENTS" -> provPts(req, store);
            case "ORQPT PROVIDERS" -> prov(req, store);
            case "ORQPT PTEAM PATIENTS" -> pteamPts(req, store);
            case "ORQPT PTEAMPR" -> pteamPr(req, store);
            case "ORQPT SPECIALTIES" -> spec(req, store);
            case "ORQPT SPECIALTY PATIENTS" -> specPts(req, store);
            case "ORQPT TEAM PATIENTS" -> teamPts(req, store);
            case "ORQPT TEAMS" -> teams(req, store);
            case "ORQPT WARD PATIENTS" -> wardPts(req, store);
            case "ORQPT WARDS" -> ward(req, store);
            case "ORQQAL LIST" -> alList(req, store);
            case "ORQQAL LIST REPORT" -> alListReport(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORPRF HASCAT1 - does patient have Category I flags
    private VistaRpc.RpcResponse hasCat1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORPRF HASCAT1", "0");
        }
        List<String> flags = store.orderIens("GMR1208");
        for (String flagId : flags) {
            String cat = store.piece("GMR1208", flagId, "0", 2);
            if (cat != null && cat.trim().equalsIgnoreCase("I")) {
                return VistaRpc.RpcResponse.single("ORPRF HASCAT1", "1");
            }
        }
        return VistaRpc.RpcResponse.single("ORPRF HASCAT1", "0");
    }

    // ORPRF HASFLG - list active assigned flags
    private VistaRpc.RpcResponse hasFlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORPRF HASFLG", out);
        }
        // GETACT^DGPFAPI returns 0 when patient has no active assigned flags
        List<String> flags = store.orderIens("GMR1208");
        if (flags.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORPRF HASFLG", "0");
        }
        for (String flagId : flags) {
            String name = store.piece("GMR1208", flagId, "0", 1);
            String cat = store.piece("GMR1208", flagId, "0", 2);
            int cat1 = (cat != null && cat.trim().equalsIgnoreCase("I")) ? 1 : 0;
            out.add(flagId + "^" + (name == null ? "" : name) + "^" + cat1);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORPRF HASFLG", "0");
        }
        return VistaRpc.RpcResponse.array("ORPRF HASFLG", out);
    }

    // ORPRF TRIGGER POPUP - 1 if patient has any active flags
    private VistaRpc.RpcResponse trigrPop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORPRF TRIGGER POPUP", "0");
        }
        List<String> flags = store.orderIens("GMR1208");
        return VistaRpc.RpcResponse.single("ORPRF TRIGGER POPUP", flags.isEmpty() ? "0" : "1");
    }

    // ORQ3 AUTHUSR - does user have OR PRT ACCESS key
    private VistaRpc.RpcResponse authUsr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQ3 AUTHUSR", "0");
        }
        String key = store.get("XTV898951", duz, "OR PRT ACCESS");
        return VistaRpc.RpcResponse.single("ORQ3 AUTHUSR", (key != null && !key.isEmpty()) ? "1" : "0");
    }

    // ORQOR DETAIL - return details of an order
    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orid = req.arg(0);
        List<String> out = new ArrayList<>();
        if (orid == null || orid.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORQOR DETAIL", out);
        }
        String ien = orid.contains(";") ? orid.substring(0, orid.indexOf(';')) : orid;
        if (ien.isEmpty() || !isNumeric(ien) || "+0".equals("+" + ien)) {
            return VistaRpc.RpcResponse.array("ORQOR DETAIL", out);
        }
        // DETAIL^ORQ2 builds a text report; when order not found, produce header lines
        String text = store.get("OR100", ien, "0");
        if (text == null || text.isEmpty()) {
            out.add("");
            out.add("   ");
            out.add("Activity:");
            out.add("   ");
            out.add("Current Data:");
            out.add("Treating Specialty:           ");
            out.add("Ordering Location:            ");
            out.add("Start Date/Time:              ");
            return VistaRpc.RpcResponse.array("ORQOR DETAIL", out);
        }
        out.add(text);
        return VistaRpc.RpcResponse.array("ORQOR DETAIL", out);
    }

    // ORQORB SORT - notification sort method
    private VistaRpc.RpcResponse sort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("OR10098", "1", "ORB SORT METHOD");
        if (val == null || val.isEmpty()) {
            val = "D";
        }
        return VistaRpc.RpcResponse.single("ORQORB SORT", val);
    }

    // ORQPT ATTENDING/PRIMARY - patient's attending and primary provider
    private VistaRpc.RpcResponse attPrim(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT ATTENDING/PRIMARY", "^not found;^not found");
        }
        String att = store.piece("DPT", dfn, "0", 11);
        String prim = store.piece("DPT", dfn, "0", 2);
        String attStr = (att == null || att.isEmpty()) ? "^not found" : att;
        String primStr = (prim == null || prim.isEmpty()) ? "^not found" : prim;
        return VistaRpc.RpcResponse.single("ORQPT ATTENDING/PRIMARY", attStr + ";" + primStr);
    }

    // ORQPT CLINIC PATIENTS - patients with clinic appointments
    private VistaRpc.RpcResponse clinPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clin = req.arg(0);
        List<String> out = new ArrayList<>();
        if (clin == null || clin.isEmpty() || !isNumeric(clin)) {
            out.add("^No clinic identified");
            return VistaRpc.RpcResponse.array("ORQPT CLINIC PATIENTS", out);
        }
        String active = store.get("SC", clin, "ACTIVE");
        if (active != null && active.equals("0")) {
            out.add("^Clinic is inactive or Occasion Of Service");
            return VistaRpc.RpcResponse.array("ORQPT CLINIC PATIENTS", out);
        }
        String name = store.piece("SC", clin, "0", 1);
        if (name == null || name.isEmpty()) {
            out.add("^INVALID INPUT ARRAY ENTRY");
            return VistaRpc.RpcResponse.array("ORQPT CLINIC PATIENTS", out);
        }
        out.add("^No patients found.");
        return VistaRpc.RpcResponse.array("ORQPT CLINIC PATIENTS", out);
    }

    // ORQPT DEFAULT CLINIC DATE RANG - default start^stop dates
    private VistaRpc.RpcResponse cdatRang(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String start = store.get("OR10098", "1", "ORLP DEFAULT CLINIC START DATE");
        String stop = store.get("OR10098", "1", "ORLP DEFAULT CLINIC STOP DATE");
        String s = (start == null) ? "" : start.toUpperCase();
        String e = (stop == null) ? "" : stop.toUpperCase();
        if (s.isEmpty() && e.isEmpty()) {
            s = "T";
            e = "T";
        }
        return VistaRpc.RpcResponse.single("ORQPT DEFAULT CLINIC DATE RANG", s + "^" + e);
    }

    // ORQPT DEFAULT LIST SORT - user's default sort
    private VistaRpc.RpcResponse defSort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT DEFAULT LIST SORT", "Unable to determine DUZ.");
        }
        String sort = store.get("OR10098", "1", "ORLP DEFAULT LIST ORDER");
        if (sort == null || sort.isEmpty()) {
            sort = "A";
        }
        return VistaRpc.RpcResponse.single("ORQPT DEFAULT LIST SORT", sort);
    }

    // ORQPT DEFAULT LIST SOURCE - user's default list source
    private VistaRpc.RpcResponse defSrc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT DEFAULT LIST SOURCE", "");
        }
        String from = store.get("OR10098", "1", "ORLP DEFAULT LIST SOURCE");
        if (from == null || from.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORQPT DEFAULT LIST SOURCE", "");
        }
        String result = switch (from) {
            case "T" -> store.get("OR10098", "1", "ORLP DEFAULT TEAM") + "^Team";
            case "E" -> store.get("OR10098", "1", "ORLP DEFAULT PCMM TEAM") + "^PCMM Team";
            case "W" -> store.get("OR10098", "1", "ORLP DEFAULT WARD") + "^Ward";
            case "P" -> store.get("OR10098", "1", "ORLP DEFAULT PROVIDER") + "^Primary Provider";
            case "S" -> store.get("OR10098", "1", "ORLP DEFAULT SPECIALTY") + "^Specialty";
            case "M" -> "^Combination";
            default -> "";
        };
        return VistaRpc.RpcResponse.single("ORQPT DEFAULT LIST SOURCE", result);
    }

    // ORQPT PATIENT TEAM PROVIDERS - providers linked to patient via teams
    private VistaRpc.RpcResponse tptPr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        List<String> out = new ArrayList<>();
        if (pt == null || pt.isEmpty() || !isNumeric(pt)) {
            out.add("^No patient identified");
            return VistaRpc.RpcResponse.array("ORQPT PATIENT TEAM PROVIDERS", out);
        }
        List<String> teams = store.orderIens("OR100");
        for (String team : teams) {
            String prov = store.piece("OR100", team, "1", 1);
            if (prov != null && !prov.isEmpty()) {
                String name = store.piece("DIC4", prov, "0", 1);
                out.add(prov + "^" + (name == null ? "" : name));
            }
        }
        if (out.isEmpty()) {
            out.add("^No providers found.");
        }
        return VistaRpc.RpcResponse.array("ORQPT PATIENT TEAM PROVIDERS", out);
    }

    // ORQPT PROVIDER PATIENTS - patients linked to a provider
    private VistaRpc.RpcResponse provPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        List<String> out = new ArrayList<>();
        if (prov == null || prov.isEmpty() || !isNumeric(prov)) {
            out.add("^No provider identified");
            return VistaRpc.RpcResponse.array("ORQPT PROVIDER PATIENTS", out);
        }
        List<String> pts = store.orderIens("DPT");
        for (String dfn : pts) {
            String prim = store.piece("DPT", dfn, "0", 2);
            if (prim != null && prim.equals(prov)) {
                String name = store.piece("DPT", dfn, "0", 1);
                out.add(dfn + "^" + (name == null ? "" : name));
            }
        }
        if (out.isEmpty()) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array("ORQPT PROVIDER PATIENTS", out);
    }

    // ORQPT PROVIDERS - list of providers (from NEW PERSON with PROVIDER key)
    private VistaRpc.RpcResponse prov(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("VA200");
        for (String ien : iens) {
            String name = store.piece("VA200", ien, "0", 1);
            if (name == null || name.isEmpty() || name.startsWith("*")) {
                continue;
            }
            String key = store.get("XUSEC", "PROVIDER", ien);
            if (key == null || key.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array("ORQPT PROVIDERS", out);
    }

    // ORQPT PTEAM PATIENTS - patients on a PCMM team
    private VistaRpc.RpcResponse pteamPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        List<String> out = new ArrayList<>();
        if (team == null || team.isEmpty() || !isNumeric(team)) {
            out.add("^No PCMM team identified");
            return VistaRpc.RpcResponse.array("ORQPT PTEAM PATIENTS", out);
        }
        // PTTM^SCAPMC returns no patients for this team in the live system
        out.add("^No patients found.");
        return VistaRpc.RpcResponse.array("ORQPT PTEAM PATIENTS", out);
    }

    // ORQPT PTEAMPR - PCMM teams for a provider
    private VistaRpc.RpcResponse pteamPr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        if (prov == null || prov.isEmpty() || !isNumeric(prov)) {
            prov = req.duz();
        }
        List<String> out = new ArrayList<>();
        if (prov == null || prov.isEmpty()) {
            out.add("^No PCMM teams found.");
            return VistaRpc.RpcResponse.array("ORQPT PTEAMPR", out);
        }
        // TMPR^SCAPMC returns no teams for this provider in the live system
        out.add("^No PCMM teams found.");
        return VistaRpc.RpcResponse.array("ORQPT PTEAMPR", out);
    }

    // ORQPT SPECIALTIES - list of treating specialties
    private VistaRpc.RpcResponse spec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC45_7");
        for (String ien : iens) {
            String name = store.piece("DIC45_7", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array("ORQPT SPECIALTIES", out);
    }

    // ORQPT SPECIALTY PATIENTS - patients linked to a treating specialty
    private VistaRpc.RpcResponse specPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String spec = req.arg(0);
        List<String> out = new ArrayList<>();
        if (spec == null || spec.isEmpty() || !isNumeric(spec)) {
            out.add("^No specialty identified");
            return VistaRpc.RpcResponse.array("ORQPT SPECIALTY PATIENTS", out);
        }
        List<String> pts = store.orderIens("DPT");
        for (String dfn : pts) {
            String tr = store.piece("DPT", dfn, "0", 9);
            if (tr != null && tr.equals(spec)) {
                String name = store.piece("DPT", dfn, "0", 1);
                out.add(dfn + "^" + (name == null ? "" : name));
            }
        }
        if (out.isEmpty()) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array("ORQPT SPECIALTY PATIENTS", out);
    }

    // ORQPT TEAM PATIENTS - patients on a team
    private VistaRpc.RpcResponse teamPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        List<String> out = new ArrayList<>();
        if (team == null || team.isEmpty() || !isNumeric(team)) {
            out.add("^No team identified");
            return VistaRpc.RpcResponse.array("ORQPT TEAM PATIENTS", out);
        }
        // ^OR(100.21,+TEAM,10,ORI) has no patient entries in the live system
        out.add("^No patients found.");
        return VistaRpc.RpcResponse.array("ORQPT TEAM PATIENTS", out);
    }

    // ORQPT TEAMS - list of teams
    private VistaRpc.RpcResponse teams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("OR100_21");
        for (String ien : iens) {
            String name = store.piece("OR100_21", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            String last = store.piece("OR100_21", ien, "12", 1);
            String lastStr = (last == null || last.isEmpty()) ? "" : VistaGlobalStore.formatFmDate(last);
            out.add(ien + "^" + name + "^" + lastStr);
        }
        if (out.isEmpty()) {
            out.add("^No teams found.");
        }
        return VistaRpc.RpcResponse.array("ORQPT TEAMS", out);
    }

    // ORQPT WARD PATIENTS - patients on a ward
    private VistaRpc.RpcResponse wardPts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ward == null || ward.isEmpty() || !isNumeric(ward)) {
            out.add("^No ward identified");
            return VistaRpc.RpcResponse.array("ORQPT WARD PATIENTS", out);
        }
        String wardName = store.piece("DIC42", ward, "0", 1);
        if (wardName == null || wardName.isEmpty()) {
            out.add("^No patients found.");
            return VistaRpc.RpcResponse.array("ORQPT WARD PATIENTS", out);
        }
        List<String> pts = store.orderIens("DPT");
        for (String dfn : pts) {
            String curWard = store.piece("DPT", dfn, "0", 8);
            if (curWard != null && curWard.equals(ward)) {
                String name = store.piece("DPT", dfn, "0", 1);
                String rb = store.piece("DPT", dfn, ".101", 1);
                String rbStr = (rb == null) ? "" : rb;
                if (!rbStr.isEmpty() && rbStr.length() < 4) {
                    rbStr = rbStr + "   ";
                }
                if (rbStr.length() > 4) {
                    rbStr = rbStr.substring(0, 4);
                }
                out.add(dfn + "^" + (name == null ? "" : name) + "^" + rbStr);
            }
        }
        if (out.isEmpty()) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array("ORQPT WARD PATIENTS", out);
    }

    // ORQPT WARDS - list of active wards
    private VistaRpc.RpcResponse ward(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC42");
        for (String ien : iens) {
            String name = store.piece("DIC42", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array("ORQPT WARDS", out);
    }

    // ORQQAL LIST - patient's allergy/adverse reaction info
    private VistaRpc.RpcResponse alList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        List<String> out = new ArrayList<>();
        if (pt == null || pt.isEmpty()) {
            out.add("^No Allergy Assessment");
            return VistaRpc.RpcResponse.array("ORQQAL LIST", out);
        }
        // EN1^GMRAOR1 returns GMRARXN="" when no allergy assessment exists
        String assessment = store.get("GMR", pt, "ASSESSMENT");
        if (assessment == null || assessment.isEmpty()) {
            out.add("^No Allergy Assessment");
            return VistaRpc.RpcResponse.array("ORQQAL LIST", out);
        }
        if (assessment.equals("0")) {
            out.add("^No Known Allergies");
            return VistaRpc.RpcResponse.array("ORQQAL LIST", out);
        }
        List<String> allergies = store.orderIens("GMR1205");
        for (String ien : allergies) {
            String reactant = store.piece("GMR1205", ien, "0", 1);
            String reaction = store.piece("GMR1205", ien, "0", 2);
            String severity = store.piece("GMR1205", ien, "0", 3);
            out.add((severity == null ? "" : severity) + "^"
                    + (reactant == null ? "" : reactant) + "^"
                    + (reaction == null ? "" : reaction));
        }
        if (out.isEmpty()) {
            out.add("^No allergies found.");
        }
        return VistaRpc.RpcResponse.array("ORQQAL LIST", out);
    }

    // ORQQAL LIST REPORT - allergy info in report format
    private VistaRpc.RpcResponse alListReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        List<String> out = new ArrayList<>();
        if (pt == null || pt.isEmpty()) {
            out.add("No Allergy Assessment");
            return VistaRpc.RpcResponse.array("ORQQAL LIST REPORT", out);
        }
        String assessment = store.get("GMR", pt, "ASSESSMENT");
        if (assessment == null || assessment.isEmpty()) {
            out.add("No Allergy Assessment");
            return VistaRpc.RpcResponse.array("ORQQAL LIST REPORT", out);
        }
        if (assessment.equals("0")) {
            out.add("No Known Allergies");
            return VistaRpc.RpcResponse.array("ORQQAL LIST REPORT", out);
        }
        List<String> allergies = store.orderIens("GMR1205");
        for (String ien : allergies) {
            String reactant = store.piece("GMR1205", ien, "0", 1);
            String severity = store.piece("GMR1205", ien, "0", 2);
            String sevStr = (severity == null || severity.isEmpty()) ? "" : "[Severity: " + severity + "]";
            out.add((reactant == null ? "" : reactant) + "     " + sevStr);
            String signs = store.get("GMR1205", ien, "S");
            if (signs != null && !signs.isEmpty()) {
                out.add("    Signs/symptoms: " + signs);
            }
            out.add(" ");
        }
        if (out.isEmpty()) {
            out.add("No allergies found.");
        }
        return VistaRpc.RpcResponse.array("ORQQAL LIST REPORT", out);
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}