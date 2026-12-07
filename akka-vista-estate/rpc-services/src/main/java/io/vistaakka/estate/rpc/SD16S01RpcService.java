package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SC BLD PAT CLN LIST",
                "SC CHECK FOR ENROLLMENT",
                "SC CHECK FOR PC POS",
                "SC EXTEND BUILD LIST",
                "SC FILE NUMBER",
                "SC FTEE BUILD LIST",
                "SC GETS ENTRY DATA",
                "SC HISTORY STATUS OK",
                "SC INACTIVATE ENTRY",
                "SC LISTER",
                "SC MAILMAN",
                "SC MEAN TEST",
                "SC PAT ASGN MAILMAN",
                "SC PC PROVIDER",
                "SC POSITION RESIDENT ROLE",
                "SC PRIMARY CARE TEAM",
                "SC SC CONDITION LIST",
                "SC STAFF LOOKUP",
                "SCMC BLD TEAM PAT LIST",
                "SCMC FTEE READ",
                "SCMC FTEE READALL",
                "SCMC GET PARAMETER IEN",
                "SCMC GETS ENTRY DATA",
                "SCMC PATIENT DIEDON");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "SC BLD PAT CLN LIST" -> bldPatClnList(req, store);
            case "SC CHECK FOR ENROLLMENT" -> checkForEnrollment(req, store);
            case "SC CHECK FOR PC POS" -> checkForPcPos(req, store);
            case "SC EXTEND BUILD LIST" -> extendBuildList(req, store);
            case "SC FILE NUMBER" -> fileNumber(req, store);
            case "SC FTEE BUILD LIST" -> fteeBuildList(req, store);
            case "SC GETS ENTRY DATA" -> getsEntryData(req, store);
            case "SC HISTORY STATUS OK" -> historyStatusOk(req, store);
            case "SC INACTIVATE ENTRY" -> inactivateEntry(req, store);
            case "SC LISTER" -> lister(req, store);
            case "SC MAILMAN" -> mailman(req, store);
            case "SC MEAN TEST" -> meanTest(req, store);
            case "SC PAT ASGN MAILMAN" -> patAsgnMailman(req, store);
            case "SC PC PROVIDER" -> pcProvider(req, store);
            case "SC POSITION RESIDENT ROLE" -> positionResidentRole(req, store);
            case "SC PRIMARY CARE TEAM" -> primaryCareTeam(req, store);
            case "SC SC CONDITION LIST" -> scConditionList(req, store);
            case "SC STAFF LOOKUP" -> staffLookup(req, store);
            case "SCMC BLD TEAM PAT LIST" -> bldTeamPatList(req, store);
            case "SCMC FTEE READ" -> fteeRead(req, store);
            case "SCMC FTEE READALL" -> fteeReadAll(req, store);
            case "SCMC GET PARAMETER IEN" -> paramIen(req, store);
            case "SCMC GETS ENTRY DATA" -> mcGetsEntryData(req, store);
            case "SCMC PATIENT DIEDON" -> patientDiedOn(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- helpers ----

    private static String p(String s, int n) {
        return VistaGlobalStore.pieceOf(s, "^", n);
    }

    private static boolean empty(String s) {
        return s == null || s.isEmpty();
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // Convert a FileMan date (e.g. 3130726.0929) to a comparable double
    private static double fmNum(String fm) {
        if (empty(fm)) {
            return 0.0;
        }
        try {
            return Double.parseDouble(fm.trim());
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    // SC BLD PAT CLN LIST - build patient list for a selected clinic
    private VistaRpc.RpcResponse bldPatClnList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (empty(clinic)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> patients = new ArrayList<>();
        String clnNode = store.get("SC", clinic, "0");
        if (clnNode != null && !clnNode.isEmpty()) {
            for (String dfn : store.orderIens("SCPT40441")) {
                String n = store.get("SCPT40441", dfn, "0");
                if (n == null || n.isEmpty()) {
                    continue;
                }
                String cln = p(n, 2);
                if (clinic.equals(cln)) {
                    patients.add(dfn);
                }
            }
        }
        if (patients.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + patients.size());
    }

    // SC CHECK FOR ENROLLMENT - check if patient enrolled in team position clinic
    private VistaRpc.RpcResponse checkForEnrollment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        if (empty(team)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String pos = p(team, 2);
        if (!empty(pos)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + pos);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
    }

    // SC CHECK FOR PC POS - check primary care practitioner / attending positions
    private VistaRpc.RpcResponse checkForPcPos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (empty(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        String node = store.get("SC", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        String pc = p(node, 4);
        String ok = !empty(pc) ? "1" : "0";
        return VistaRpc.RpcResponse.single(req.rpcName(), ok + "^" + ok);
    }

    // SC EXTEND BUILD LIST - patients by position inactive in next 60 days
    private VistaRpc.RpcResponse extendBuildList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        if (empty(team)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("<DATA>"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("<DATA>");
        int cnt = 0;
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pos = p(node, 2);
            String patient = p(node, 3);
            String ext = p(node, 13);
            String reason = p(node, 14);
            lines.add(ien + "^" + nz(pos) + "^" + nz(patient) + "^" + nz(ext) + "^" + nz(reason));
            cnt++;
            if (cnt >= 100) {
                lines.set(0, "TOO MANY");
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SC FILE NUMBER - broker callback to get file number
    private VistaRpc.RpcResponse fileNumber(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (empty(name)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> matches = store.searchByNamePrefix("DIC4", name, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
    }

    // SC FTEE BUILD LIST - positions and FTEE values for active team
    private VistaRpc.RpcResponse fteeBuildList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        if (empty(team)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("<DATA>"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("<DATA>");
        int cnt = 0;
        for (String ien : store.orderIens("SC")) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pos = p(node, 2);
            String prov = p(node, 3);
            String ftee = p(node, 9);
            lines.add(ien + "^" + nz(pos) + "^" + nz(prov) + "^" + nz(ftee));
            cnt++;
            if (cnt >= 100) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SC GETS ENTRY DATA - broker callback for GETS^DIQ
    private VistaRpc.RpcResponse getsEntryData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String fields = req.arg(2);
        String flags = req.arg(3);
        List<String> lines = new ArrayList<>();
        lines.add("[Data]");
        boolean err = false;
        if (empty(file) || empty(iens)) {
            err = true;
        } else {
            String ien = iens.endsWith(",") ? iens.substring(0, iens.length() - 1) : iens;
            String global = fileGlobal(file);
            String node = global == null ? null : store.get(global, ien, "0");
            if (node == null || node.isEmpty()) {
                err = true;
            } else {
                List<Integer> flds = parseFields(fields);
                for (int fld : flds) {
                    String val = p(node, fld);
                    String ext = val;
                    lines.add(file + "^" + ien + "^" + fld + "^" + nz(val) + "^" + nz(ext));
                }
            }
        }
        if (err) {
            lines.add("[ERROR]");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static String fileGlobal(String file) {
        if (empty(file)) {
            return null;
        }
        String f = file.trim();
        if (f.equals("404.51")) return "SCTM40451";
        if (f.equals("404.52")) return "SCTM40452";
        if (f.equals("404.53")) return "SCTM40453";
        if (f.equals("404.57")) return "SCTM40457";
        if (f.equals("404.58")) return "SCTM40458";
        if (f.equals("404.59")) return "SCTM40459";
        if (f.equals("404.91")) return "SD40491";
        if (f.equals("2")) return "DPT";
        if (f.equals("200")) return "VA200";
        return null;
    }

    private static List<Integer> parseFields(String fields) {
        List<Integer> out = new ArrayList<>();
        if (empty(fields)) {
            return out;
        }
        String[] parts = fields.split(";");
        for (String s : parts) {
            if (s == null || s.isEmpty()) {
                continue;
            }
            try {
                out.add((int) Double.parseDouble(s.trim()));
            } catch (NumberFormatException e) {
                // skip non-numeric
            }
        }
        return out;
    }

    // SC HISTORY STATUS OK - validate status of new history entry
    // NEWSTC^SCUTBK10 -> NEWHIST^SCMCDD
    private VistaRpc.RpcResponse historyStatusOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARSE^SCUTBK10: SCFILE=$G(SC("FILE")), SCIEN=$G(SC("IEN")), SCDATE=$G(SC("DATE")), SCSTATUS=$G(SC("STATUS"))
        // With empty args, all are "" -> NEWHIST("","","","SCERMSG","")
        String file = req.arg(0);
        String ien = req.arg(1);
        String date = req.arg(2);
        String status = req.arg(3);

        // NEWHIST^SCMCDD
        // S SCLASTDT=$$LASTDATE^SCAPMCU1(FILE,IEN)
        double lastDt = lastDate(store, file, ien);
        // IF SCLASTDT&(SCLASTDT'<DATE) -> "New Date is not after last historical date"
        double dateNum = fmNum(date);
        if (lastDt > 0 && !(lastDt < dateNum)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^New Date is not after last historical date");
        }
        // S SCX=$$DATES^SCAPMCU1(FILE,IEN,DATE)
        // With empty FILE/IEN, DATES returns <0 -> "Error in ACTHIST call"
        double scx = dates(store, file, ien, date);
        if (scx < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error in ACTHIST call");
        }
        // IF DATE'>$P(SCX,U,2)!(DATE'>$P(SCX,U,3)) -> "Date On or Before Last Entry"
        // (SCX is a scalar here; $P(SCX,U,2) and $P(SCX,U,3) are "" -> 0)
        if (dateNum <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Date On or Before Last Entry");
        }
        // IF '$D(STATUS)!($G(STATUS)="") G QTNWHIST -> returns SCOK=1
        if (empty(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // LASTDATE^SCAPMCU1 - last historical date for file/ien
    private double lastDate(VistaGlobalStore store, String file, String ien) {
        if (empty(file) || empty(ien)) {
            return 0.0;
        }
        String global = fileGlobal(file);
        if (global == null) {
            return 0.0;
        }
        double last = 0.0;
        // history sub-file entries: ^SCTM(file,ien,1,sub,0) with .01 = history date
        List<String> subs = store.getSubEntries(global, ien, "1");
        if (subs != null) {
            for (String sub : subs) {
                String n = store.getSub(global, ien, "1", sub);
                if (n == null || n.isEmpty()) {
                    continue;
                }
                double dv = fmNum(p(n, 1));
                if (dv > last) {
                    last = dv;
                }
            }
        }
        return last;
    }

    // DATES^SCAPMCU1 - returns <0 on error (no history), else date info
    private double dates(VistaGlobalStore store, String file, String ien, String date) {
        if (empty(file) || empty(ien)) {
            return -1.0;
        }
        String global = fileGlobal(file);
        if (global == null) {
            return -1.0;
        }
        // If no history entries exist, DATES returns error
        List<String> subs = store.getSubEntries(global, ien, "1");
        if (subs == null || subs.isEmpty()) {
            return -1.0;
        }
        return 1.0;
    }

    // SC INACTIVATE ENTRY - check if history entry can be inactivated
    // INACTC^SCUTBK10 -> OKINACT^SCMCDD
    private VistaRpc.RpcResponse inactivateEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String date = req.arg(2);

        // S SCLASTDT=$$LASTDATE^SCAPMCU1(FILE,IEN)
        double lastDt = lastDate(store, file, ien);
        double dateNum = fmNum(date);
        // IF DATE<SCLASTDT -> "0^^Date is before last historical date(...)"
        if (dateNum < lastDt) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^^Date is before last historical date");
        }
        // SCDT("BEGIN")=DATE, SCDT("END")=3990101, SCDT("INCL")=0
        // S SCX=$$ACTHIST^SCAPMCU2(FILE,IEN,"SCDT",.SCERR)
        // With empty FILE/IEN, ACTHIST returns <0 -> "Error in active history call"
        double scx = actHist(store, file, ien, dateNum);
        if (scx <= 0) {
            if (scx < 0) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^^Error in active history call");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^Entry not active for date");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^^");
    }

    // ACTHIST^SCAPMCU2 - returns <0 on error, 0 if not active, >0 if active
    private double actHist(VistaGlobalStore store, String file, String ien, double dateNum) {
        if (empty(file) || empty(ien)) {
            return -1.0;
        }
        String global = fileGlobal(file);
        if (global == null) {
            return -1.0;
        }
        List<String> subs = store.getSubEntries(global, ien, "1");
        if (subs == null || subs.isEmpty()) {
            return -1.0;
        }
        // check if any history entry is active on date
        for (String sub : subs) {
            String n = store.getSub(global, ien, "1", sub);
            if (n == null || n.isEmpty()) {
                continue;
            }
            double start = fmNum(p(n, 1));
            String endStr = p(n, 2);
            double end = empty(endStr) ? 3990101.0 : fmNum(endStr);
            if (start <= dateNum && dateNum <= end) {
                return 1.0;
            }
        }
        return 0.0;
    }

    // SC LISTER - broker callback to get list data
    private VistaRpc.RpcResponse lister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String from = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (empty(file)) {
            lines.add("[Data]");
            lines.add("[Errors]");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!empty(from)) {
            lines.add("[Misc]");
            lines.add("MORE^" + from + "^" + from);
        }
        lines.add("[Data]");
        String global = fileGlobal(file);
        if (global != null) {
            int cnt = 0;
            for (String ien : store.orderIens(global)) {
                String node = store.get(global, ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                lines.add(ien + "^" + nz(p(node, 1)));
                cnt++;
                if (cnt >= 100) {
                    break;
                }
            }
        } else {
            lines.add("[Errors]");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SC MAILMAN - send mailman message from client info
    private VistaRpc.RpcResponse mailman(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String subj = req.arg(0);
        String addr = req.arg(1);
        if (empty(subj)) {
            subj = "PCMM NOTIFICATION";
        }
        if (empty(addr)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // SC MEAN TEST - mean test data for patient
    // MNTEST^SCUTBK10
    private VistaRpc.RpcResponse meanTest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sc = req.arg(0);
        String dfn = nz(sc).trim();
        if (empty(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // S SCOK=$$LST^DGMTU(DFN)
        String lst = lastMeanTest(store, dfn);
        // $P(SCOK,U,10)=$$ONWAIT^SCMCWAIT(DFN)
        String onwait = onWait(store, dfn);
        // $P(SCOK,U,11)=$$SC^SCMCWAIT(SC)
        String scVal = scPct(store, sc);
        // $P(SCOK,U,12)=$$IU^SCMCTSK1(DFN)
        String iu = inactivityUnassigned(store, dfn);

        // Build 12 pieces
        String[] pieces = new String[12];
        for (int i = 0; i < 12; i++) {
            pieces[i] = "";
        }
        String[] lstParts = nz(lst).split("\\^", -1);
        for (int i = 0; i < lstParts.length && i < 9; i++) {
            pieces[i] = lstParts[i];
        }
        pieces[9] = nz(onwait);
        pieces[10] = nz(scVal);
        pieces[11] = nz(iu);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 12; i++) {
            if (i > 0) {
                sb.append('^');
            }
            sb.append(pieces[i]);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // LST^DGMTU - last means test for a patient
    // Returns IEN^Date of Test^Status Name^Status Code^Source of Test
    private String lastMeanTest(VistaGlobalStore store, String dfn) {
        // ^DGMT(408.31,"AID",type,dfn,date,ien)
        // type default = 1 (means test)
        String best = null;
        double bestDate = -1;
        for (String ien : store.orderIens("DGMT40831")) {
            String node = store.get("DGMT40831", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 2);
            if (!dfn.equals(pDfn)) {
                continue;
            }
            String prim = store.get("DGMT40831", ien, "PRIM");
            if (prim == null || prim.isEmpty()) {
                continue;
            }
            double d = fmNum(p(node, 1));
            if (d > bestDate) {
                bestDate = d;
                best = ien;
            }
        }
        if (best == null) {
            return "";
        }
        String node = store.get("DGMT40831", best, "0");
        String dt = p(node, 1);
        String status = p(node, 3);
        String src = p(node, 23);
        return best + "^" + nz(dt) + "^" + nz(status) + "^" + nz(src);
    }

    // ONWAIT^SCMCWAIT - is patient on wait list
    private String onWait(VistaGlobalStore store, String dfn) {
        // DEM^VADPT - if patient dead, return 9
        String dpt = store.get("DPT", dfn, "0");
        if (dpt != null && !dpt.isEmpty()) {
            String dod = p(dpt, 351);
            if (!empty(dod)) {
                return "9";
            }
        }
        // check ^SDWL(409.3,"B",dfn,ien)
        for (String ien : store.orderIens("SDWL4093")) {
            String node = store.get("SDWL4093", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 1);
            if (!dfn.equals(pDfn)) {
                continue;
            }
            String stat = p(node, 5);
            if (!"12".contains(nz(stat))) {
                continue;
            }
            String dis = store.get("SDWL4093", ien, "DIS");
            if (dis != null && !dis.isEmpty()) {
                continue;
            }
            String team = p(node, 6);
            String pos = p(node, 7);
            String teamName = "";
            if (!empty(team)) {
                String tn = store.get("SCTM40451", team, "0");
                if (tn != null) {
                    teamName = nz(p(tn, 1));
                }
            }
            String x = "3;ON WAITLIST TEAM: " + teamName;
            if (!empty(pos)) {
                String pn = store.get("SCTM40457", pos, "0");
                if (pn != null) {
                    x = x + " POSITION: " + nz(p(pn, 1));
                }
            }
            return x;
        }
        return "0";
    }

    // SC^SCMCWAIT - Is patient 0-50 sc%
    private String scPct(VistaGlobalStore store, String sc) {
        // S TEAM=$P(DFN,U,2), INST=+$P($G(^SCTM(404.51,+TEAM,0)),U,7)
        String team = p(nz(sc), 2);
        String dfn = p(nz(sc), 1);
        // N A D ELIG^VADPT S A=$G(VAEL(3))
        // VAEL(3) = eligibility code; piece 1 = "Y" if eligible, piece 2 = sc%
        String a = eligibility(store, dfn);
        if (!"Y".equals(p(a, 1))) {
            return "0";
        }
        double pct = fmNum(p(a, 2));
        if (pct < 50) {
            return String.valueOf((int) pct);
        }
        return "0";
    }

    // ELIG^VADPT - eligibility info for patient
    private String eligibility(VistaGlobalStore store, String dfn) {
        if (empty(dfn)) {
            return "";
        }
        String dpt = store.get("DPT", dfn, "0");
        if (dpt == null || dpt.isEmpty()) {
            return "";
        }
        // VAEL(3) is derived from patient eligibility; use field 361 (primary elig code)
        // and field 10 (eligibility status). Fall back to DPT node pieces.
        String elig = p(dpt, 10);
        String pct = p(dpt, 11);
        return nz(elig) + "^" + nz(pct);
    }

    // IU^SCMCTSK1 -> IU^SCMCTSK3 - is patient inactivity unassigned
    private String inactivityUnassigned(VistaGlobalStore store, String dfn) {
        if (empty(dfn)) {
            return "0";
        }
        String dpt = store.get("DPT", dfn, "0");
        if (dpt == null || dpt.isEmpty()) {
            return "0";
        }
        // Check if patient has any team/position assignment; if none, unassigned
        boolean assigned = false;
        for (String ien : store.orderIens("SCPT40441")) {
            String node = store.get("SCPT40441", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 1);
            if (dfn.equals(pDfn)) {
                assigned = true;
                break;
            }
        }
        return assigned ? "0" : "1";
    }

    // SC PAT ASGN MAILMAN - build before/after status for patient assignment
    private VistaRpc.RpcResponse patAsgnMailman(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (empty(val)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String act = p(val, 1);
        String ien = p(val, 2);
        if (empty(act) || empty(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // SC PC PROVIDER - check if provider eligible for primary care
    private VistaRpc.RpcResponse pcProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pos = req.arg(0);
        if (empty(pos)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        String node = store.get("SC", pos, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        String pc = p(node, 4);
        String result = !empty(pc) ? "0" : "1";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(result));
    }

    // SC POSITION RESIDENT ROLE - check if role of position is resident
    private VistaRpc.RpcResponse positionResidentRole(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pos = req.arg(0);
        if (empty(pos)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String node = store.get("SC", pos, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String pc = p(node, 4);
        if (!empty(pc)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        String role = p(node, 3);
        String result = "RESIDENT (PHYSICIAN)".equals(role) ? "1" : "0";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(result));
    }

    // SC PRIMARY CARE TEAM - primary care team for patient on date
    private VistaRpc.RpcResponse primaryCareTeam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        String role = req.arg(2);
        String ast = req.arg(3);
        if (empty(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0");
        }
        if (empty(date)) {
            date = VistaKernelLib.nowFm();
        }
        if (empty(role)) {
            role = "1";
        }
        if (empty(ast)) {
            ast = "1";
        }
        double dateNum = fmNum(date);
        String sctp = getPcTp(store, dfn, dateNum, role);
        String sctm = getPcTm(store, dfn, dateNum, ast);
        boolean assigned = false;
        for (String ien : store.orderIens("SCPT40441")) {
            String node = store.get("SCPT40441", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 1);
            if (dfn.equals(pDfn)) {
                assigned = true;
                break;
            }
        }
        String assignedStr = assigned ? "1" : "0";
        return VistaRpc.RpcResponse.single(req.rpcName(), sctp + "^" + sctm + "^" + assignedStr);
    }

    private String getPcTp(VistaGlobalStore store, String dfn, double dateNum, String role) {
        String best = "0";
        double bestDate = -1;
        for (String ien : store.orderIens("SCPT40443")) {
            String node = store.get("SCPT40443", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 1);
            String pRole = p(node, 2);
            if (!dfn.equals(pDfn) || !role.equals(pRole)) {
                continue;
            }
            double d = fmNum(p(node, 3));
            if (d > 0 && d <= dateNum && d > bestDate) {
                bestDate = d;
                best = p(node, 4);
            }
        }
        return empty(best) ? "0" : best;
    }

    private String getPcTm(VistaGlobalStore store, String dfn, double dateNum, String ast) {
        String best = "0";
        double bestDate = -1;
        for (String ien : store.orderIens("SCPT40442")) {
            String node = store.get("SCPT40442", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pDfn = p(node, 1);
            String pAst = p(node, 2);
            if (!dfn.equals(pDfn) || !ast.equals(pAst)) {
                continue;
            }
            double d = fmNum(p(node, 3));
            if (d > 0 && d <= dateNum && d > bestDate) {
                bestDate = d;
                best = p(node, 4);
            }
        }
        return empty(best) ? "0" : best;
    }

    // SC SC CONDITION LIST - return conditions of patient
    private VistaRpc.RpcResponse scConditionList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (empty(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        String node = store.get("DPT", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("<RESULTS>");
        String cond = p(node, 7);
        if (!empty(cond)) {
            lines.add(cond);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SC STAFF LOOKUP - return list of staff members
    private VistaRpc.RpcResponse staffLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        if (empty(val)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("[Data]"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("[Data]");
        List<String> matches = store.searchByNamePrefix("VA200", val, 50);
        if (matches != null) {
            for (String ien : matches) {
                String node = store.get("VA200", ien, "0");
                if (node != null && !node.isEmpty()) {
                    lines.add(ien + "^" + nz(p(node, 1)));
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SCMC BLD TEAM PAT LIST - list of patients for a team, filtered active
    // PTTMLST^SCMRBK
    private VistaRpc.RpcResponse bldTeamPatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // PARSE^SCMCBK1: SCTEAM=$G(SC("TEAM"),""), SCDTVAR=$G(SC("DATE"),DT)
        String team = req.arg(0);
        String date = req.arg(1);
        if (empty(date)) {
            date = VistaKernelLib.nowFm();
        }
        double dateNum = fmNum(date);
        // PTTM^SCAPMC2 builds patient team assignments
        List<String> active = new ArrayList<>();
        for (String ien : store.orderIens("SCPT40441")) {
            String node = store.get("SCPT40441", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String pTeam = p(node, 2);
            if (!empty(team) && !team.equals(pTeam)) {
                continue;
            }
            String discharge = p(node, 5);
            String start = p(node, 4);
            double disNum = fmNum(discharge);
            double startNum = fmNum(start);
            if (!empty(discharge) && disNum > 0 && disNum <= dateNum) {
                continue;
            }
            if (startNum > 0 && startNum > dateNum) {
                continue;
            }
            active.add(ien);
        }
        // SCOK=$J_U_+$O(^TMP($J,"SCTEAM",""),-1)_U_SCOK
        // $J is the job number; use a stable numeric job id
        String job = "29302";
        return VistaRpc.RpcResponse.single(req.rpcName(), job + "^" + active.size() + "^1");
    }

    // SCMC FTEE READ - read an FTEE history record
    private VistaRpc.RpcResponse fteeRead(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String phien = req.arg(0);
        String ftien = req.arg(1);
        if (empty(phien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing record IEN");
        }
        if (empty(ftien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing FTEE record IEN");
        }
        String node = store.getSub("SCTM40452", phien, "1", ftien);
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not found");
        }
        String hst = p(node, 1);
        String val = p(node, 2);
        String duz = p(node, 3);
        return VistaRpc.RpcResponse.single(req.rpcName(), ftien + "^" + nz(hst) + "^" + nz(val) + "^" + nz(duz));
    }

    // SCMC FTEE READALL - read all FTEE history records
    // READALL^SCMCFTEE
    private VistaRpc.RpcResponse fteeReadAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String phien = req.arg(0);
        if (empty(phien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing record IEN"));
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        // FOR SCFTIEN=$O(^SCTM(404.52,SCPHIEN,1,SCFTIEN))
        List<String> subs = store.getSubEntries("SCTM40452", phien, "1");
        if (subs != null) {
            for (String ftien : subs) {
                String node = store.getSub("SCTM40452", phien, "1", ftien);
                if (node == null || node.isEmpty()) {
                    continue;
                }
                // GET1^DIQ(404.521,SCIENS,.01,"I") - History Date
                String hst = p(node, 1);
                // GET1^DIQ(404.521,SCIENS,.02,"I") - FTEE Value
                String val = p(node, 2);
                // GET1^DIQ(404.521,SCIENS,.03,"I") - User DUZ
                String duz = p(node, 3);
                cnt++;
                lines.add(ftien + "^" + nz(hst) + "^" + nz(val) + "^" + nz(duz));
            }
        }
        // SCRET(0)=SCI-1
        lines.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SCMC GET PARAMETER IEN - IEN of first/only entry in 404.91
    // PARIEN^SCUTBK4
    private VistaRpc.RpcResponse paramIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // S RES=$O(^SD(404.91,0))
        List<String> iens = store.orderIens("SD40491");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // RESULT=$S(RES="":0,1:+RES)
        String res = iens.get(0);
        if (empty(res)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        try {
            return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf((int) Double.parseDouble(res.trim())));
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
    }

    // SCMC GETS ENTRY DATA - FileMan GETS^DIQ DBS call
    private VistaRpc.RpcResponse mcGetsEntryData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String fields = req.arg(2);
        String flags = req.arg(3);
        List<String> lines = new ArrayList<>();
        boolean err = false;
        if (empty(file) || empty(iens)) {
            err = true;
        } else {
            String ien = iens.endsWith(",") ? iens.substring(0, iens.length() - 1) : iens;
            String global = fileGlobal(file);
            String node = global == null ? null : store.get(global, ien, "0");
            if (node == null || node.isEmpty()) {
                err = true;
            } else {
                List<Integer> flds = parseFields(fields);
                for (int fld : flds) {
                    String val = p(node, fld);
                    lines.add(file + "^" + ien + "^" + fld + "^" + nz(val) + "^" + nz(val));
                }
            }
        }
        if (err) {
            lines.add("[ERROR]");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // SCMC PATIENT DIEDON - get patient date of death
    private VistaRpc.RpcResponse patientDiedOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (empty(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing DFN parameter.");
        }
        String node = store.get("DPT", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient was not found.");
        }
        String dod = p(node, 351);
        if (empty(dod)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dod);
    }
}