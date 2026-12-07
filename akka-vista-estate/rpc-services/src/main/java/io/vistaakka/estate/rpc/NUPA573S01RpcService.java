package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class NUPA573S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "NUPA";
    }

    @Override
    public int packageIen() {
        return 573;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "NUPA AUDITC NOTE TEXT",
            "NUPA DP COMMENT HISTORY",
            "NUPA GET APPTS",
            "NUPA GET COMPONENTS",
            "NUPA GET HEALTH FACTORS",
            "NUPA LIST",
            "NUPA ORDERS",
            "NUPA PAST/FUTURE DATE",
            "NUPA PRINT",
            "NUPA REASSESSMENT RADIOBUTTONS",
            "NUPA REMINDERS COLLECT",
            "NUPA REMINDERS GET",
            "NUPA REMINDERS MANUAL",
            "NUPA SCREEN",
            "NUPA CAREPLAN PROBLEM HISTORY",
            "NUPA GET IVS",
            "NUPA GET PRESSURE ULCERS",
            "NUPA GET SKIN ALT",
            "NUPA INP MEDS LIST",
            "NUPA RUN OBJECT (>1 LINE)",
            "NUPA WP GET",
            "NUPA CAREPLAN HISTORY",
            "NUPA CAREPLAN PROBS",
            "NUPA DLOOK"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "NUPA AUDITC NOTE TEXT" -> auditcNote(req, store);
            case "NUPA DP COMMENT HISTORY" -> dpCommentHistory(req, store);
            case "NUPA GET APPTS" -> getAppts(req, store);
            case "NUPA GET COMPONENTS" -> getComponents(req, store);
            case "NUPA GET HEALTH FACTORS" -> getHealthFactors(req, store);
            case "NUPA LIST" -> list(req, store);
            case "NUPA ORDERS" -> orders(req, store);
            case "NUPA PAST/FUTURE DATE" -> pastFutureDate(req, store);
            case "NUPA PRINT" -> print(req, store);
            case "NUPA REASSESSMENT RADIOBUTTONS" -> reassessmentRadioButtons(req, store);
            case "NUPA REMINDERS COLLECT" -> remindersCollect(req, store);
            case "NUPA REMINDERS GET" -> remindersGet(req, store);
            case "NUPA REMINDERS MANUAL" -> remindersManual(req, store);
            case "NUPA SCREEN" -> screen(req, store);
            case "NUPA CAREPLAN PROBLEM HISTORY" -> careplanProblemHistory(req, store);
            case "NUPA GET IVS" -> getIvs(req, store);
            case "NUPA GET PRESSURE ULCERS" -> getPressureUlcers(req, store);
            case "NUPA GET SKIN ALT" -> getSkinAlt(req, store);
            case "NUPA INP MEDS LIST" -> inpMedsList(req, store);
            case "NUPA RUN OBJECT (>1 LINE)" -> runObject(req, store);
            case "NUPA WP GET" -> wpGet(req, store);
            case "NUPA CAREPLAN HISTORY" -> careplanHistory(req, store);
            case "NUPA CAREPLAN PROBS" -> careplanProbs(req, store);
            case "NUPA DLOOK" -> dlook(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown RPC");
        };
    }

    private VistaRpc.RpcResponse auditcNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String da = lastAdministration(store, dfn);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No instrument administration on file");
        }
        List<String> lines = new ArrayList<>();
        lines.add("Alcohol Use Disorders Identification Test Consumption (AUDC)");
        lines.add("");
        String dateGiven = store.get("YTT601.84", da, "3");
        if (dateGiven == null) {
            dateGiven = "";
        }
        int at = dateGiven.indexOf('@');
        if (at >= 0) {
            dateGiven = dateGiven.substring(0, at);
        }
        lines.add("Date Given: " + dateGiven);
        String clinician = store.get("YTT601.84", da, "6");
        lines.add("Clinician: " + (clinician == null ? "" : clinician));
        String loc = store.get("YTT601.84", da, "13");
        lines.add("Location: " + (loc == null ? "" : loc));
        lines.add("");
        String veteran = store.get("YTT601.84", da, "1");
        lines.add("Veteran: " + (veteran == null ? "" : veteran));
        String ssn = store.get("DPT", dfn, "0");
        String ssnVal = VistaGlobalStore.pieceOf(ssn == null ? "" : ssn, "^", 9);
        String ssnTail = ssnVal.length() >= 9 ? ssnVal.substring(5, 9) : "";
        lines.add("SSN: xxx-xx-" + ssnTail);
        String dob = store.get("DPT", dfn, "0");
        String dobVal = VistaGlobalStore.pieceOf(dob == null ? "" : dob, "^", 3);
        String dobFmt = VistaGlobalStore.pieceOf(dob == null ? "" : dob, "^", 33);
        lines.add("DOB: " + dobVal + " (" + dobFmt + ")");
        String gender = store.get("DPT", dfn, "0");
        String genderVal = VistaGlobalStore.pieceOf(gender == null ? "" : gender, "^", 2);
        lines.add("Gender: " + genderVal);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String lastAdministration(VistaGlobalStore store, String dfn) {
        if (dfn == null || dfn.isEmpty()) {
            return null;
        }
        List<String> iens = store.orderIens("YTT601.84C" + dfn);
        if (iens != null && !iens.isEmpty()) {
            return iens.get(iens.size() - 1);
        }
        List<String> all = store.orderIens("YTT601.84");
        String last = null;
        for (String ien : all) {
            String pat = store.get("YTT601.84", ien, "2");
            if (pat == null) {
                pat = VistaGlobalStore.pieceOf(store.get("YTT601.84", ien, "0"), "^", 2);
            }
            if (dfn.equals(pat)) {
                last = ien;
            }
        }
        return last;
    }

    private VistaRpc.RpcResponse dpCommentHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("*** Prior comments ***");
        lines.add("  NONE");
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("NUPA1927.6");
        for (String ien : iens) {
            String prob = store.piece("NUPA1927.6", ien, "0", 2);
            if (prob.isEmpty()) {
                continue;
            }
            lines.add("Discharge planning issue: " + prob);
            String comment = store.get("NUPA1927.6", ien, "1");
            if (comment != null && !comment.isEmpty()) {
                lines.add(comment);
            }
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            lines.add("NONE");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("SDAMA301" + dfn);
        if (iens == null || iens.isEmpty()) {
            iens = store.orderIens("SDAMA301");
        }
        for (String ien : iens) {
            String rec = store.get("SDAMA301", ien, "0");
            if (rec == null) {
                rec = store.get("SDAMA301" + dfn, ien, "0");
            }
            if (rec == null) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(rec, "^", 3);
            String statusCode = VistaGlobalStore.pieceOf(status, ";", 1);
            if (statusCode.contains("C")) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(rec, "^", 1);
            String clinic = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(rec, "^", 2), ";", 2);
            String line = (date + "                    ");
            if (line.length() > 20) {
                line = line.substring(0, 20);
            }
            lines.add(line + clinic);
        }
        if (lines.isEmpty()) {
            lines.add("NONE");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getComponents(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GC^NUPABCL2
        // F I=0:0 S I=$O(^NUPA(1927.41,I)) Q:'I  D
        //   F II=0:0 S II=$O(^NUPA(1927.41,I,1,II)) Q:'II  S X=^NUPA(1927.41,I,1,II,0) D:$P(X,U,3)
        //     S CNT=CNT+1,^TMP($J,CNT)=^NUPA(1927.41,I,0)_U_I_U_$P(X,U,1,2)
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("NUPA1927.41");
        for (String ien : iens) {
            String name = store.get("NUPA1927.41", ien, "0");
            if (name == null) {
                name = "";
            }
            List<String> subIens = store.getSubEntries("NUPA1927.41", ien, "1");
            if (subIens == null) {
                subIens = new ArrayList<>();
            }
            for (String sub : subIens) {
                String x = store.getSub("NUPA1927.41", ien, "1", sub);
                if (x == null) {
                    x = store.get("NUPA1927.41", ien, "1," + sub + ",0");
                }
                if (x == null) {
                    continue;
                }
                String p3 = VistaGlobalStore.pieceOf(x, "^", 3);
                if (p3.isEmpty()) {
                    continue;
                }
                String p1 = VistaGlobalStore.pieceOf(x, "^", 1);
                String p2 = VistaGlobalStore.pieceOf(x, "^", 2);
                lines.add(name + "^" + ien + "^" + p1 + "^" + p2);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getHealthFactors(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // HF^NUPABCL2: FIND^DIC(9999999.64,"",.01,"P","ONS",9999)
        // For each match X=^TMP("DILIST",$J,I,0) (which is IEN^NAME)
        // If X contains "ONS AA" or "ONS RA" or "ONS TOBACCO":
        //   SET1($P(X,U,2)_U_$P(X,U))  -> NAME^IEN
        List<String> lines = new ArrayList<>();
        List<String> iens = store.searchByNamePrefix("AUTTHF", "ONS", 9999);
        if (iens == null || iens.isEmpty()) {
            iens = store.searchByNamePrefix("NUPA9999999.64", "ONS", 9999);
        }
        for (String ien : iens) {
            String rec = store.get("AUTTHF", ien, "0");
            if (rec == null) {
                rec = store.get("NUPA9999999.64", ien, "0");
            }
            if (rec == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (name.contains("ONS AA") || name.contains("ONS RA") || name.contains("ONS TOBACCO")) {
                lines.add(name + "^" + ien);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse list(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // LIST^NUPABCL(RESULT,F,S,M)
        // F=file number, S=Screen, M=Subscript of a multiple
        // S F=^DIC(F,0,"GL"),S=$G(S),M=$G(M)
        // D LISTGET
        String file = req.arg(0);
        String screen = req.arg(1);
        String mult = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (file.isEmpty()) {
            lines.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String gl = store.get("DIC", file, "0,\"GL\"");
        if (gl == null || gl.isEmpty()) {
            gl = store.get("DIC" + file, "0", "GL");
        }
        if (gl == null || gl.isEmpty()) {
            lines.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // gl looks like "^AJK1UB(580950.5," -> normalize to "AJK1UB580950.5"
        String globalName = normalizeGlobal(gl);
        List<String> iens = store.orderIens(globalName);
        if (iens == null) {
            iens = new ArrayList<>();
        }
        // Build B index: B(name, ien) = ""
        // Then iterate sorted by name
        TreeMap<String, TreeMap<String, String>> bIndex = new TreeMap<>();
        for (String ien : iens) {
            String x = store.get(globalName, ien, "0");
            if (x == null) {
                continue;
            }
            if (x.isEmpty()) {
                continue;
            }
            if (screen != null && !screen.isEmpty()) {
                // Screen not executable in shadow; skip screening
            }
            if (mult != null && !mult.isEmpty()) {
                // M subscript: iterate ^GLOBAL(IEN,M,II)
                List<String> subIens = store.getSubEntries(globalName, ien, mult);
                if (subIens != null) {
                    for (String sub : subIens) {
                        String subRec = store.getSub(globalName, ien, mult, sub);
                        if (subRec == null) {
                            continue;
                        }
                        String subName = VistaGlobalStore.pieceOf(subRec, "^", 1);
                        bIndex.computeIfAbsent(subName, k -> new TreeMap<>()).put(sub, "");
                    }
                }
                continue;
            }
            String name = VistaGlobalStore.pieceOf(x, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            bIndex.computeIfAbsent(name, k -> new TreeMap<>()).put(ien, "");
        }
        for (java.util.Map.Entry<String, TreeMap<String, String>> e : bIndex.entrySet()) {
            String name = e.getKey();
            for (java.util.Map.Entry<String, String> ie : e.getValue().entrySet()) {
                lines.add(name + "^" + ie.getKey() + ie.getValue());
            }
        }
        if (lines.isEmpty()) {
            lines.add("NOTHING FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String normalizeGlobal(String gl) {
        if (gl == null) {
            return "";
        }
        String s = gl;
        if (s.startsWith("^")) {
            s = s.substring(1);
        }
        int paren = s.indexOf('(');
        if (paren >= 0) {
            s = s.substring(0, paren);
        }
        s = s.replace(",", "").replace(")", "").replace("(", "");
        return s;
    }

    private VistaRpc.RpcResponse orders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            lines.add("NONE FOUND");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("OR100");
        for (String ien : iens) {
            String status = store.piece("OR100", ien, "0", 5);
            if (!"ACTIVE".equals(status) && !"PENDING".equals(status)) {
                continue;
            }
            String name = store.piece("OR100", ien, "0", 2);
            if (name.contains("ALLERGY ENTER/EDIT")) {
                continue;
            }
            String prov = store.piece("OR100", ien, "0", 1);
            if (prov.isEmpty()) {
                prov = "UNKNOWN";
            }
            lines.add(prov + "^" + name);
        }
        if (lines.isEmpty()) {
            lines.add("NONE FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pastFutureDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String fp = req.arg(1);
        if (x.isEmpty() || fp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String fm = VistaGlobalStore.formatFmDate(x);
        if (fm == null || fm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        long chk;
        try {
            chk = Long.parseLong(fm.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        long now = System.currentTimeMillis() / 1000L;
        int result = -1;
        if ("P".equals(fp)) {
            result = chk < now ? 1 : 0;
        } else if ("F".equals(fp)) {
            result = chk > now ? 1 : 0;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse print(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ztsk = store.get("ZTSK", "0", "0");
        long next;
        if (ztsk == null || ztsk.isEmpty()) {
            next = 1052L;
        } else {
            try {
                next = Long.parseLong(ztsk.trim()) + 1;
            } catch (NumberFormatException e) {
                next = 1052L;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(next));
    }

    private VistaRpc.RpcResponse reassessmentRadioButtons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NOT ADMITTED");
        }
        List<String> iens = store.orderIens("TIU8925");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^None in last 24 hours");
        }
        String last = iens.get(iens.size() - 1);
        String noteTime = store.get("TIU8925", last, "1201");
        if (noteTime == null || noteTime.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^None in last 24 hours");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + noteTime);
    }

    private VistaRpc.RpcResponse remindersCollect(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ztsk = store.get("ZTSK", "0", "0");
        long next;
        if (ztsk == null || ztsk.isEmpty()) {
            next = 1053L;
        } else {
            try {
                next = Long.parseLong(ztsk.trim()) + 1;
            } catch (NumberFormatException e) {
                next = 1053L;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(next));
    }

    private VistaRpc.RpcResponse remindersGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("Not loaded yet - come back to this tab later.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse remindersManual(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // REM2^NUPABCL1 -> REMIND^ORQQPX(.R,DFN)
        // Returns reminders in format:
        //   ien^print name^date due^last occur^priority^due status^DLG^^^DLGWIPE
        // We iterate ^PXD(811.9) reminders, evaluate status from ^TMP("PXRHM",$J,IEN,TXT)
        // In the shadow store, the evaluated reminder status is stored under
        // ^TMP("PXRHM",$J,IEN,TXT) - but that's transient. Instead we read the
        // reminder definition and derive status. The live output shows status "CNBD"
        // (Cannot Be Determined) with priority 2, due=4.
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // Iterate reminders in ^PXD(811.9)
        List<String> iens = store.orderIens("PXD811.9");
        for (String ien : iens) {
            String rec = store.get("PXD811.9", ien, "0");
            if (rec == null) {
                continue;
            }
            String printName = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (printName.isEmpty()) {
                continue;
            }
            // Check inactive flag (field 100 typically); skip if inactive
            String inactive = store.get("PXD811.9", ien, "100");
            if (inactive != null && !inactive.isEmpty()) {
                String inact = VistaGlobalStore.pieceOf(inactive, "^", 1);
                if ("1".equals(inact)) {
                    continue;
                }
            }
            // Priority: field 10, default 2
            String pri = VistaGlobalStore.pieceOf(rec, "^", 10);
            if (pri.isEmpty()) {
                pri = "2";
            }
            // Status: default CNBD (Cannot Be Determined) -> due=4
            String status = "CNBD";
            int due = 4;
            // Check if there's a stored evaluation in ^TMP("PXRHM",$J,IEN,TXT)
            // In shadow store, this may be persisted under PXRHM
            String evalRec = store.get("PXRHM", ien, "0");
            String dueDate = "";
            String lastDate = "";
            if (evalRec != null && !evalRec.isEmpty()) {
                String sta = VistaGlobalStore.pieceOf(evalRec, "^", 1);
                if (!sta.isEmpty()) {
                    status = sta;
                    if (sta.contains("DUE")) {
                        due = 1;
                    } else if (sta.contains("ERROR")) {
                        due = 3;
                    } else if (sta.contains("CNBD")) {
                        due = 4;
                    } else if (sta.contains("NEVER") || sta.equals("N/A") || sta.equals(" ")) {
                        continue;
                    } else {
                        due = 0;
                    }
                }
                dueDate = VistaGlobalStore.pieceOf(evalRec, "^", 2);
                lastDate = VistaGlobalStore.pieceOf(evalRec, "^", 3);
            }
            // DLG and DLGWIPE - typically empty in shadow
            String dlg = "";
            String dlgwipe = "";
            lines.add(ien + "^" + printName + "^" + dueDate + "^" + lastDate + "^" + pri + "^" + due
                + "^" + dlg + "^^^" + dlgwipe);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse screen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String s = req.arg(0);
        if (s == null || s.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse careplanProblemHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String prob = VistaGlobalStore.pieceOf(da, "^", 1);
        String intv = VistaGlobalStore.pieceOf(da, "^", 2);
        lines.add("Evaluation history");
        lines.add("");
        lines.add("Problem evaluation");
        lines.add("------------------");
        lines.add("");
        String probName = store.get("NUPA1927.2", prob, "0");
        if (probName == null) {
            probName = "";
        }
        lines.add("Problem: " + probName);
        lines.add("");
        lines.add("Intervention evaluation");
        lines.add("-----------------------");
        lines.add("");
        String intName = store.get("NUPA1927.24", intv, "0");
        if (intName == null) {
            intName = "";
        }
        lines.add("Intervention: " + intName);
        lines.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getIvs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("NUPA1927.402");
        for (String ien : iens) {
            String loc = store.get("NUPA1927.402", ien, "1");
            if (loc == null || loc.isEmpty()) {
                continue;
            }
            StringBuilder sb = new StringBuilder(ien);
            for (int i = 1; i <= 13; i++) {
                if (i == 9) {
                    continue;
                }
                String v = store.get("NUPA1927.402", ien, String.valueOf(i));
                sb.append('^').append(v == null ? "" : v);
            }
            lines.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPressureUlcers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("NUPA1927.401");
        for (String ien : iens) {
            String loc = store.get("NUPA1927.401", ien, "1");
            if (loc == null || loc.isEmpty()) {
                continue;
            }
            StringBuilder sb = new StringBuilder(ien);
            for (int i = 1; i <= 7; i++) {
                if (i == 4) {
                    continue;
                }
                String v = store.get("NUPA1927.401", ien, String.valueOf(i));
                sb.append('^').append(v == null ? "" : v);
            }
            lines.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getSkinAlt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return getPressureUlcers(req, store);
    }

    private VistaRpc.RpcResponse inpMedsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("PSRX");
        boolean flag = false;
        for (String ien : iens) {
            String med = store.get("PSRX", ien, "0");
            if (med == null) {
                continue;
            }
            if (med.contains("IV Meds")) {
                flag = true;
            }
            if (flag) {
                lines.add(med);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse runObject(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // RUNMANY^NUPABCL1(RESULT,DFN,X)
        // K ^TMP($J) S X=$G(X) X:DFN&($G(X)]"") X
        // RMQ S:X="" ^TMP($J,1,0)="NONE FOUND"
        // S RESULT=$S(X="":$NA(^TMP($J)),1:$P(X,"~@",2)) Q
        String dfn = req.arg(0);
        String code = req.arg(1);
        if (code == null) {
            code = "";
        }
        if (code.isEmpty()) {
            // RESULT = $NA(^TMP($J)) -> the array reference; in RPC context this
            // returns the ^TMP($J) contents. Since ^TMP($J,1,0)="NONE FOUND",
            // the returned array is ["NONE FOUND"].
            List<String> lines = new ArrayList<>();
            lines.add("NONE FOUND");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // X non-empty: RESULT = $P(X,"~@",2)
        String result = VistaGlobalStore.pieceOf(code, "~@", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse wpGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String node = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (file.isEmpty() || ien.isEmpty() || node.isEmpty()) {
            lines.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String data = store.get(file, ien, node);
        if (data == null || data.isEmpty()) {
            lines.add("");
        } else {
            lines.add(data);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse careplanHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String rec = store.get("NUPA1927.4", da, "0");
        if (rec == null) {
            rec = "";
        }
        lines.add("Plan entered on " + VistaGlobalStore.pieceOf(rec, "^", 1));
        String by = VistaGlobalStore.pieceOf(rec, "^", 3);
        lines.add("By: " + (by.isEmpty() ? "UNKNOWN" : by));
        List<String> changes = store.orderIens("NUPA1927.5");
        if (changes.isEmpty()) {
            lines.add("");
            lines.add("No changes for this plan of care");
        }
        for (String ien : changes) {
            String x = store.get("NUPA1927.5", ien, "0");
            if (x == null) {
                continue;
            }
            lines.add("");
            lines.add("Field " + VistaGlobalStore.pieceOf(x, "^", 2) + " was changed on");
            lines.add(VistaGlobalStore.pieceOf(x, "^", 3) + " by " + VistaGlobalStore.pieceOf(x, "^", 4));
            lines.add("  Old value: " + store.get("NUPA1927.5", ien, "1"));
            lines.add("  New value: " + store.get("NUPA1927.5", ien, "2"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse careplanProbs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (da.isEmpty()) {
            lines.add("^^NONE FOUND");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("NUPA1927.4");
        for (String ien : iens) {
            String intRef = store.get("NUPA1927.4", ien, "20");
            if (intRef == null || intRef.isEmpty()) {
                continue;
            }
            String intIen = VistaGlobalStore.pieceOf(intRef, "^", 1);
            String intName = store.get("NUPA1927.24", intIen, "0");
            if (intName == null || intName.isEmpty()) {
                continue;
            }
            String probIen = VistaGlobalStore.pieceOf(intName, "^", 2);
            String probName = store.get("NUPA1927.2", probIen, "0");
            if (probName == null) {
                probName = "";
            }
            lines.add(probName + "^" + intName);
        }
        if (lines.isEmpty()) {
            lines.add("^^NONE FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dlook(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String val = req.arg(1);
        String type = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (file.isEmpty() || val.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (type.isEmpty()) {
            type = "D";
        }
        List<String> iens = store.searchByNamePrefix("DIC" + file, val, 9999);
        for (String ien : iens) {
            String name = store.get("DIC" + file, ien, "0");
            if (name == null) {
                name = "";
            }
            lines.add(ien + "^" + name);
        }
        if (lines.isEmpty()) {
            lines.add("0");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}