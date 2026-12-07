package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ANRV521S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ANRV";
    }

    @Override
    public int packageIen() {
        return 521;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ANRV GET PN TITLES",
                "ANRV GUI PARAMETER",
                "ANRV TANRVMESSAGE",
                "ANRV FULLSSN",
                "ANRV PROBLEM LIST",
                "ANRV GET OUTCOME TEXT",
                "ANRV GET PT OUTCOMES",
                "ANRV GET PTALL",
                "ANRV GET PTLAST5",
                "ANRV PTINFO CORE",
                "ANRV TANRVPATIENT",
                "ANRV TANRVUSER",
                "ANRVJ1_RPC_MAIN",
                "ANRV CREATE ENCOUNTER",
                "ANRV CREATE OUTCOME",
                "ANRV OUTCOME SECTION TEXT",
                "ANRV SET RECORD STATUS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ANRV GET PN TITLES" -> getPnTitles(req, store);
            case "ANRV GUI PARAMETER" -> guiParameter(req, store);
            case "ANRV TANRVMESSAGE" -> tanrvMessage(req, store);
            case "ANRV FULLSSN" -> fullSsn(req, store);
            case "ANRV PROBLEM LIST" -> problemList(req, store);
            case "ANRV GET OUTCOME TEXT" -> getOutcomeText(req, store);
            case "ANRV GET PT OUTCOMES" -> getPtOutcomes(req, store);
            case "ANRV GET PTALL" -> getPtAll(req, store);
            case "ANRV GET PTLAST5" -> getPtLast5(req, store);
            case "ANRV PTINFO CORE" -> ptInfoCore(req, store);
            case "ANRV TANRVPATIENT" -> tanrvPatient(req, store);
            case "ANRV TANRVUSER" -> tanrvUser(req, store);
            case "ANRVJ1_RPC_MAIN" -> anrvj1RpcMain(req, store);
            case "ANRV CREATE ENCOUNTER" -> createEncounter(req, store);
            case "ANRV CREATE OUTCOME" -> createOutcome(req, store);
            case "ANRV OUTCOME SECTION TEXT" -> outcomeSectionText(req, store);
            case "ANRV SET RECORD STATUS" -> setRecordStatus(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // =====================================================================
    // RPC 1: ANRV GET PN TITLES - NOTES^TIUSRVD -> LIST(.TIUY,3)
    // =====================================================================
    private VistaRpc.RpcResponse getPnTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null) {
            duz = "";
        }
        String classIen = "3";
        String type = "DOC";

        java.util.TreeMap<Integer, String> tiuy = new java.util.TreeMap<>();
        int tiuk = 0;

        // I +$O(^TIU(8925.98,"AC",DUZ,CLASS,0)) D PERSLIST(.TIUY,DUZ,CLASS,.TIUK,1)
        String persListIen = firstAcIen(store, duz, classIen);
        if (persListIen != null && !persListIen.isEmpty()) {
            tiuk = persList(store, tiuy, duz, classIen, tiuk, true);
        }

        // S TIUK=+$G(TIUK)+1 S TIUY(TIUK)="~LONG LIST"
        tiuk = tiuk + 1;
        tiuy.put(tiuk, "~LONG LIST");

        // D TRAVERSE(.TIUY,CLASS,$G(TYPE),.TIUK)
        tiuk = traverse(store, tiuy, classIen, type, tiuk);

        // S TIUDFLT=$$PERSDOC^TIULE(DUZ,+CLASS)
        // I +TIUDFLT S TIUK=+$G(TIUK)+1,TIUY(TIUK)="d"_$P(TIUDFLT,U,2)
        String[] persDoc = persDoc(store, duz, classIen);
        if (persDoc != null && persDoc[0] != null && !persDoc[0].isEmpty()
                && parseIntSafe(persDoc[0]) > 0) {
            tiuk = tiuk + 1;
            tiuy.put(tiuk, "d" + (persDoc[1] == null ? "" : persDoc[1]));
        }

        List<String> lines = new ArrayList<>(tiuy.values());
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // PERSLIST^TIUSRVD - returns updated TIUC (tiuk)
    private int persList(VistaGlobalStore store, java.util.TreeMap<Integer, String> tiuy,
                         String duz, String classIen, int tiuk, boolean flag) {
        String tiuda = firstAcIen(store, duz, classIen);
        if (tiuda == null || tiuda.isEmpty()) {
            return tiuk;
        }
        int tiuc = tiuk;
        if (flag) {
            tiuc = 1;
            tiuy.put(tiuc, "~SHORT LIST");
        }
        // F  S TIUI=$O(^TIU(8925.98,TIUDA,10,TIUI)) Q:+TIUI'>0
        List<String> subIens = store.getSubEntries("TIU8925.98", tiuda, "10");
        if (subIens != null) {
            for (String s : subIens) {
                if (s == null || s.isEmpty()) {
                    continue;
                }
                int si = parseIntSafe(s);
                if (si <= 0) {
                    continue;
                }
                String tiupl = store.getSub("TIU8925.98", tiuda, "10", s);
                if (tiupl == null) {
                    tiupl = "";
                }
                String tiudtyp = VistaGlobalStore.pieceOf(tiupl, "^", 1);
                if (tiudtyp == null) {
                    tiudtyp = "";
                }
                // I $S(+$$CANENTR^TIULP(TIUDTYP)'>0:1,+$$CANPICK^TIULP(TIUDTYP)'>0:1,1:0) Q
                if (!canEnter(store, tiudtyp) || !canPick(store, tiudtyp)) {
                    continue;
                }
                String tiutnm = VistaGlobalStore.pieceOf(tiupl, "^", 3);
                if (tiutnm == null || tiutnm.isEmpty()) {
                    tiutnm = pname(store, tiudtyp);
                }
                int tiuseq = parseIntSafe(VistaGlobalStore.pieceOf(tiupl, "^", 2));
                tiuc = tiuc + 1;
                if (tiuseq > 0) {
                    if (!tiuy.containsKey(tiuseq)) {
                        // keep tiuseq
                    } else {
                        tiuseq = tiuseq + 1;
                    }
                } else {
                    tiuseq = tiuc;
                }
                tiuy.put(tiuseq, "i" + tiudtyp + "^" + (tiutnm == null ? "" : tiutnm));
                tiuc = tiuseq;
            }
        }
        if (flag) {
            return tiuc;
        }
        // Non-flag path: append default
        String[] persDoc = persDoc(store, duz, classIen);
        int inLst = 0;
        if (persDoc != null && persDoc[0] != null && !persDoc[0].isEmpty()
                && parseIntSafe(persDoc[0]) > 0) {
            String target = "i" + parseIntSafe(persDoc[0]);
            for (java.util.Map.Entry<Integer, String> e : tiuy.entrySet()) {
                String ln = e.getValue();
                if (ln == null) {
                    continue;
                }
                String p1 = VistaGlobalStore.pieceOf(ln, "^", 1);
                if (target.equals(p1)) {
                    inLst = e.getKey();
                    break;
                }
            }
            tiuc = tiuc + 1;
            if (inLst == 0) {
                tiuy.put(tiuc, "i" + parseIntSafe(persDoc[0]) + "^"
                        + (persDoc[1] == null ? "" : persDoc[1]));
            }
            tiuc = tiuc + 1;
            tiuy.put(tiuc, "d" + parseIntSafe(persDoc[0]) + "^"
                    + (persDoc[1] == null ? "" : persDoc[1]));
        }
        return tiuc;
    }

    // TRAVERSE^TIUSRVD - returns updated TIUK
    private int traverse(VistaGlobalStore store, java.util.TreeMap<Integer, String> tiuy,
                         String classIen, String type, int tiuk) {
        if (!canEnter(store, classIen) || !canPick(store, classIen)) {
            return tiuk;
        }
        String classRec = store.get("TIU8925.1", classIen, "0");
        if (classRec == null) {
            classRec = "";
        }
        String curtyp = VistaGlobalStore.pieceOf(classRec, "^", 4);
        if (curtyp == null) {
            curtyp = "";
        }
        boolean typMatch = typMatch(store, type, curtyp);
        if (!typMatch) {
            return tiuk;
        }
        // Walk ^TIU(8925.1 entries; emit those whose type matches CURTYP and are selectable
        List<String> iens = store.orderIens("TIU8925.1");
        if (iens == null) {
            return tiuk;
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("TIU8925.1", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String entryType = VistaGlobalStore.pieceOf(rec, "^", 4);
            if (entryType == null || !entryType.equals(curtyp)) {
                continue;
            }
            if (!canPick(store, ien)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (name == null) {
                name = "";
            }
            tiuk = tiuk + 1;
            tiuy.put(tiuk, "i" + ien + "^" + name);
        }
        return tiuk;
    }

    // PERSDOC^TIULE - returns [ien, name] or null
    private String[] persDoc(VistaGlobalStore store, String user, String tiuclass) {
        String tiuda = firstAcIen(store, user, tiuclass);
        if (tiuda == null || tiuda.isEmpty()) {
            return null;
        }
        String rec = store.get("TIU8925.98", tiuda, "0");
        if (rec == null) {
            rec = "";
        }
        String tiutype = VistaGlobalStore.pieceOf(rec, "^", 3);
        if (tiutype == null || tiutype.isEmpty()) {
            return null;
        }
        if (!canPick(store, tiutype)) {
            return null;
        }
        String name = store.piece("TIU8925.1", tiutype, "0", 1);
        return new String[]{tiutype, name == null ? "" : name};
    }

    // CANENTR^TIULP: title exists and is enterable (piece 5 not "0")
    private boolean canEnter(VistaGlobalStore store, String ien) {
        if (ien == null || ien.isEmpty()) {
            return false;
        }
        if (!store.exists("TIU8925.1", ien)) {
            return false;
        }
        String sel = store.piece("TIU8925.1", ien, "0", 5);
        if (sel != null && "0".equals(sel)) {
            return false;
        }
        return true;
    }

    // CANPICK^TIULP: title exists and is selectable (piece 5 not "0")
    private boolean canPick(VistaGlobalStore store, String ien) {
        if (ien == null || ien.isEmpty()) {
            return false;
        }
        if (!store.exists("TIU8925.1", ien)) {
            return false;
        }
        String sel = store.piece("TIU8925.1", ien, "0", 5);
        if (sel != null && "0".equals(sel)) {
            return false;
        }
        return true;
    }

    // PNAME^TIULC1 - get name of title
    private String pname(VistaGlobalStore store, String ien) {
        String name = store.piece("TIU8925.1", ien, "0", 1);
        return name == null ? "" : name;
    }

    // TYPMATCH^TIULA1 - check if TYPE matches CURTYP
    private boolean typMatch(VistaGlobalStore store, String type, String curtyp) {
        if (type == null || type.isEmpty()) {
            return true;
        }
        if (curtyp == null || curtyp.isEmpty()) {
            return false;
        }
        if (type.equalsIgnoreCase(curtyp)) {
            return true;
        }
        String typeName = store.piece("TIU8925.1", curtyp, "0", 1);
        if (typeName != null && typeName.equalsIgnoreCase(type)) {
            return true;
        }
        return false;
    }

    // Helper: +$O(^TIU(8925.98,"AC",DUZ,CLASS,0))
    // The "AC" cross-ref is ^TIU(8925.98,"AC",USER,CLASS,DA)="" where DA is the
    // 8925.98 ien. We look up the sub-entries under "AC",USER,CLASS.
    private String firstAcIen(VistaGlobalStore store, String user, String classIen) {
        if (user == null || user.isEmpty()) {
            return null;
        }
        // getSubEntries(global, ien, sub1) -> entries under ^GLOBAL(ien,sub1)
        // We need ^TIU(8925.98,"AC",USER,CLASS,DA). Try nested lookups.
        List<String> classEntries = store.getSubEntries("TIU8925.98", "AC", user);
        if (classEntries == null) {
            return null;
        }
        // classEntries are the CLASS subscripts under "AC",USER
        for (String cls : classEntries) {
            if (cls == null || cls.isEmpty()) {
                continue;
            }
            if (!cls.equals(classIen)) {
                continue;
            }
            // Now get the DA entries under "AC",USER,CLASS
            List<String> daEntries = store.getSubEntries("TIU8925.98", "AC", user + "," + cls);
            if (daEntries != null && !daEntries.isEmpty()) {
                for (String da : daEntries) {
                    if (da != null && !da.isEmpty()) {
                        return da;
                    }
                }
            }
        }
        return null;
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

    // =====================================================================
    // RPC 2: ANRV GUI PARAMETER - RPCA^ANRVOA
    // =====================================================================
    private VistaRpc.RpcResponse guiParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // S INST=$G(INST,1)
        // S PAR=$G(PAR,"ANRV")
        String par = req.arg(2);
        if (par == null || par.isEmpty()) {
            par = "ANRV";
        }
        // I PAR'?1"ANRV".E S ^TMP($J,0)="-1^Non VIST Outcomes Parameter" Q
        // Pattern: 1"ANRV" followed by .E (any chars). So must start with "ANRV".
        if (!par.startsWith("ANRV")) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Non VIST Outcomes Parameter"));
        }
        // D:$T(@OPTION)]"" @OPTION
        String option = req.arg(1);
        if (option == null || option.isEmpty()) {
            // No option routine -> no data written -> falls through to "No data returned"
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No data returned"));
        }
        // The option routine would populate ^TMP($J). We don't have the option
        // routine body, so we attempt a parameter lookup and otherwise report
        // no data returned.
        String val = store.get("XTV898951", par, "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No data returned"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + val));
    }

    // RPC 3: ANRV TANRVMESSAGE - SNDTXT^ANRVOB
    private VistaRpc.RpcResponse tanrvMessage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cmd = req.arg(0);
        String data = req.arg(1);
        if (cmd == null || cmd.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Unknown Error"));
        }
        String result;
        switch (cmd) {
            case "CREATE" -> result = "1^Message created.";
            case "APPEND" -> result = "1^Text appended.";
            case "SUBJECT" -> result = "1^Message subject set to '" + (data == null ? "" : data) + "'";
            case "SENDTO" -> result = "1^Send to set.";
            case "SEND" -> result = "1^Message sent.";
            default -> result = "-1^Unknown Error";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(result));
    }

    // RPC 4: ANRV FULLSSN - FULLSSN^ANRVOA
    private VistaRpc.RpcResponse fullSsn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("DPT");
        int i = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String ssn = store.piece("DPT", ien, "0", 9);
            if (ssn == null || !ssn.equals(id)) {
                continue;
            }
            i++;
            String name = store.piece("DPT", ien, "0", 1);
            String dob = VistaGlobalStore.formatFmDate(store.piece("DPT", ien, "0", 3));
            lines.add(i + "^" + ien + "^" + (name == null ? "" : name) + "^"
                    + (dob == null ? "" : dob) + "^" + ssn);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 5: ANRV PROBLEM LIST - LIST^ORQQPL
    private VistaRpc.RpcResponse problemList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("OR100");
        int i = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("OR100", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String recStatus = VistaGlobalStore.pieceOf(rec, "^", 6);
            if (status != null && !status.isEmpty() && !status.equalsIgnoreCase(recStatus)) {
                continue;
            }
            i++;
            String desc = VistaGlobalStore.pieceOf(rec, "^", 2);
            String icd = VistaGlobalStore.pieceOf(rec, "^", 3);
            String onset = VistaGlobalStore.pieceOf(rec, "^", 4);
            lines.add(i + "^" + ien + "^" + desc + "^" + icd + "^" + onset);
        }
        if (lines.isEmpty()) {
            lines.add("^No problems found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 6: ANRV GET OUTCOME TEXT - GETTXT^ANRVOB
    private VistaRpc.RpcResponse getOutcomeText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String subrec = req.arg(1);
        String toprec = req.arg(2);
        if (subrec == null || subrec.isEmpty() || toprec == null || toprec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String text = store.get("ANRV2048", toprec, "1," + subrec + ",1");
        if (text == null) {
            text = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), text);
    }

    // RPC 7: ANRV GET PT OUTCOMES - GETREC^ANRVOB
    private VistaRpc.RpcResponse getPtOutcomes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptDfn = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (ptDfn == null || ptDfn.isEmpty()) {
            lines.add("^0^No Outcome's On Record");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("ANRV2048");
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("ANRV2048", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String patient = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!ptDfn.equals(patient)) {
                continue;
            }
            count++;
            String idate = VistaGlobalStore.pieceOf(rec, "^", 2);
            String status = VistaGlobalStore.pieceOf(rec, "^", 3);
            String type = VistaGlobalStore.pieceOf(rec, "^", 4);
            String date = VistaGlobalStore.formatFmDate(idate);
            lines.add(count + "^" + ien + "^" + date + "^" + status + "^" + type);
        }
        if (count == 0) {
            lines.add("^0^No Outcome's On Record");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 8: ANRV GET PTALL - LISTALL^ANRVOA
    private VistaRpc.RpcResponse getPtAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(1);
        String dir = req.arg(2);
        int cnt = 44;
        List<String> lines = new ArrayList<>();
        if (from == null) {
            from = "";
        }
        boolean descending = dir != null && dir.startsWith("-");
        List<String> names = store.searchByNamePrefix("DPT", from, cnt);
        if (names == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> ordered = new ArrayList<>(names);
        if (descending) {
            java.util.Collections.reverse(ordered);
        }
        int i = 0;
        for (String name : ordered) {
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (i >= cnt) {
                break;
            }
            i++;
            lines.add(i + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 9: ANRV GET PTLAST5 - LAST5^ANRVOA
    private VistaRpc.RpcResponse getPtLast5(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptid = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (ptid == null || ptid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("DPT");
        int i = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("DPT", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            String last5 = name.length() >= 5 ? name.substring(0, 5) : name;
            if (!last5.equalsIgnoreCase(ptid)) {
                continue;
            }
            i++;
            String dob = VistaGlobalStore.formatFmDate(store.piece("DPT", ien, "0", 3));
            String ssn = store.piece("DPT", ien, "0", 9);
            lines.add(i + "^" + ien + "^" + name + "^" + (dob == null ? "" : dob) + "^"
                    + (ssn == null ? "" : ssn));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 10: ANRV PTINFO CORE - PINF^ANRVOA
    private VistaRpc.RpcResponse ptInfoCore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptDfn = req.arg(0);
        if (ptDfn == null || ptDfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not found");
        }
        if (!store.exists("DPT", ptDfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Patient not found");
        }
        String rec = store.get("DPT", ptDfn, "0");
        if (rec == null) {
            rec = "";
        }
        StringBuilder sb = new StringBuilder("1^");
        sb.append(VistaGlobalStore.pieceOf(rec, "^", 1)).append('^');
        sb.append(VistaGlobalStore.pieceOf(rec, "^", 2)).append('^');
        sb.append(VistaGlobalStore.pieceOf(rec, "^", 3)).append('^');
        sb.append(VistaGlobalStore.pieceOf(rec, "^", 4)).append('^');
        sb.append(VistaGlobalStore.pieceOf(rec, "^", 9)).append('^');
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    // RPC 11: ANRV TANRVPATIENT - RPC^ANRVOA
    private VistaRpc.RpcResponse tanrvPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        String dfn = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (option == null || option.isEmpty()) {
            lines.add("-1^No results returned");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            lines.add("-1^No results returned");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = store.piece("DPT", dfn, "0", 1);
        lines.add("1^" + dfn + "^" + (name == null ? "" : name));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 12: ANRV TANRVUSER - RPC^ANRVOA
    private VistaRpc.RpcResponse tanrvUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> lines = new ArrayList<>();
        if (duz == null || duz.isEmpty()) {
            lines.add("-1^No results returned");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = store.get("VA200", duz, "0");
        if (name == null || name.isEmpty()) {
            lines.add("-1^No results returned");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("1^" + duz + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 13: ANRVJ1_RPC_MAIN - RPC^ANRVJ1
    private VistaRpc.RpcResponse anrvj1RpcMain(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        String val1 = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (option == null || option.isEmpty()) {
            lines.add("0^No results returned");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if ("GETDFN".equalsIgnoreCase(option)) {
            if (val1 == null || val1.isEmpty()) {
                lines.add("0^No results returned");
            } else {
                lines.add("1^" + val1);
            }
        } else if ("GETPAR".equalsIgnoreCase(option)) {
            String ver = store.get("XTV898951", val1 == null ? "" : val1, "0");
            lines.add((ver == null || ver.isEmpty()) ? "0^NO" : ver);
        } else {
            lines.add("0^No results returned");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // RPC 14: ANRV CREATE ENCOUNTER - ENCNTR^ANRVJ1
    private VistaRpc.RpcResponse createEncounter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not specified");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Encounter created for patient " + dfn);
    }

    // RPC 15: ANRV CREATE OUTCOME - MKREC^ANRVOB
    private VistaRpc.RpcResponse createOutcome(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptDfn = req.arg(1);
        String status = req.arg(2);
        String type = req.arg(3);
        if (ptDfn == null || ptDfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not specified");
        }
        if (!store.exists("DPT", ptDfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String st = (status == null || status.isEmpty()) ? "I" : status;
        String ty = (type == null || type.isEmpty()) ? "R" : type;
        List<String> iens = store.orderIens("ANRV2048");
        int max = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            try {
                int v = Integer.parseInt(ien);
                if (v > max) {
                    max = v;
                }
            } catch (NumberFormatException ignored) {
                // skip non-numeric
            }
        }
        int newIen = max + 1;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^" + newIen + "^" + ptDfn + "^" + st + "^" + ty);
    }

    // RPC 16: ANRV OUTCOME SECTION TEXT - ADDTXT^ANRVOB
    private VistaRpc.RpcResponse outcomeSectionText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String subrec = req.arg(1);
        String toprec = req.arg(2);
        String status = req.arg(3);
        String otctxt = req.arg(4);
        if (subrec == null || subrec.isEmpty() || toprec == null || toprec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing section or record");
        }
        if (!store.exists("ANRV2048", toprec)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Outcome record not found");
        }
        String st = (status == null || status.isEmpty()) ? "I" : status;
        String txt = (otctxt == null) ? "" : otctxt;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Section Updated^" + subrec + "^" + st + "^" + txt.length());
    }

    // RPC 17: ANRV SET RECORD STATUS - UPREC^ANRVOB
    private VistaRpc.RpcResponse setRecordStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String toprec = req.arg(1);
        String status = req.arg(2);
        if (toprec == null || toprec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Record not specified");
        }
        if (!store.exists("ANRV2048", toprec)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Outcome record not found");
        }
        String st = (status == null || status.isEmpty()) ? "I" : status;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^SECTION UPDATED^" + st);
    }
}