package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S08RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "DVBA CAPRI VISTA BUTTON",
            "DVBA CAPRI WORKSHEET NAME ED",
            "DVBA CAPRI WORKSHEET STATUS",
            "DVBA CAPRI WORKSHEET UPDATE",
            "DVBA DBQ CHECK",
            "DVBA MVI SEARCH PERSON",
            "DVBAB CAPRI PROVIDER",
            "DVBAB CCOW",
            "DVBAB FORM COPY",
            "DVBAB FORM DATA BACKUP",
            "DVBAB FORM DATA BACKUP DELETE",
            "DVBAB FORM DATA BACKUP RESTORE",
            "DVBAB GET SET",
            "DVBAB INCREASE EXAM COUNT",
            "DVBAB NEW PERSON FILE",
            "DVBAB REPORT ADMINQ",
            "DVBAB REPORT ADMISSION INQUIRY",
            "DVBAB REPORT ADMISSIONS",
            "DVBAB REPORT CHECKLIST",
            "DVBAB REPORT DISCHARGE",
            "DVBAB REPORT INCOMPVET",
            "DVBAB REPORT NEW NOTICES DC",
            "DVBAB REPORT READMIT",
            "DVBAB SAVE FORM"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DVBA CAPRI VISTA BUTTON" -> vbutton(req, store);
            case "DVBA CAPRI WORKSHEET NAME ED" -> exedit(req, store);
            case "DVBA CAPRI WORKSHEET STATUS" -> exinact(req, store);
            case "DVBA CAPRI WORKSHEET UPDATE" -> wkshtsave(req, store);
            case "DVBA DBQ CHECK" -> dbqcheck(req, store);
            case "DVBA MVI SEARCH PERSON" -> fndpat(req, store);
            case "DVBAB CAPRI PROVIDER" -> provider(req, store);
            case "DVBAB CCOW" -> ccow(req, store);
            case "DVBAB FORM COPY" -> copy(req, store);
            case "DVBAB FORM DATA BACKUP" -> backup(req, store);
            case "DVBAB FORM DATA BACKUP DELETE" -> delete(req, store);
            case "DVBAB FORM DATA BACKUP RESTORE" -> restore(req, store);
            case "DVBAB GET SET" -> getset(req, store);
            case "DVBAB INCREASE EXAM COUNT" -> incexam(req, store);
            case "DVBAB NEW PERSON FILE" -> start(req, store);
            case "DVBAB REPORT ADMINQ" -> enbroke2(req, store);
            case "DVBAB REPORT ADMISSION INQUIRY" -> enbroker(req, store);
            case "DVBAB REPORT ADMISSIONS" -> strtAdmissions(req, store);
            case "DVBAB REPORT CHECKLIST" -> report1(req, store);
            case "DVBAB REPORT DISCHARGE" -> strtDischarge(req, store);
            case "DVBAB REPORT INCOMPVET" -> strtIncompvet(req, store);
            case "DVBAB REPORT NEW NOTICES DC" -> enbrokerDc(req, store);
            case "DVBAB REPORT READMIT" -> strtReadmit(req, store);
            case "DVBAB SAVE FORM" -> save(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse vbutton(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dvbsrv = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dvbsrv == null || dvbsrv.isEmpty()) {
            out.add("-1^New Entry not Built");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^VistA Button logged for service " + dvbsrv);
        out.add("This option will be removed in 2028.");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse exedit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String name = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing IEN");
        }
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing Name");
        }
        if (!store.exists("DVB3966", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not edited");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record edited");
    }

    private VistaRpc.RpcResponse exinact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String stat = req.arg(1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not edited");
        }
        if (stat == null || stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not edited");
        }
        String cur = store.piece("DVB3966", ien, "0", 5);
        if (stat.equals(cur)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record edited");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not edited");
    }

    private VistaRpc.RpcResponse wkshtsave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String auth = req.arg(1);
        String tran = req.arg(2);
        String dbq = req.arg(3);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("-1^Missing IEN");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String lockdt = store.piece("DVB39617", ien, "0", 5);
        if (auth != null && !auth.isEmpty()) {
            if (!auth.matches("\\d+")) {
                out.add("-1^Author Invalid Format");
            } else if (lockdt != null && !lockdt.isEmpty() && !"2800101".equals(lockdt)) {
                out.add("-1^Worksheet is Signed and Locked, Can not Update Document Manager");
            } else {
                out.add("1^Document Manager has been updated");
            }
        }
        if (tran != null && !tran.isEmpty()) {
            if (!tran.matches("\\d+")) {
                out.add("-1^Transcriber Invalid Format");
            } else {
                out.add("1^Transcriber has been updated");
            }
        }
        if (dbq != null && !dbq.isEmpty()) {
            if (!"YN".contains(dbq)) {
                out.add("-1^DBQ Referral Invalid Format");
            } else {
                out.add("1^DBQ Referral has been updated");
            }
        }
        if (out.isEmpty()) {
            out.add("1^No updates requested");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dbqcheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("FALSE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> subs = store.orderIens("DVB39617_" + ien + "_1");
        int ctr = 0;
        for (String sub : subs) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            ctr++;
            String dbq = store.piece("DVB39617_" + ien + "_1", sub, "0", 1);
            String stat = "TRUE";
            if (dbq != null && !dbq.isEmpty()) {
                String inact = store.piece("DVB39618", dbq, "2", 2);
                if (inact != null && !inact.isEmpty()) {
                    stat = "FALSE";
                }
            }
            String p2 = store.piece("DVB39617_" + ien + "_1", sub, "0", 2);
            out.add(stat + "^" + (p2 == null ? "" : p2));
        }
        if (out.isEmpty()) {
            out.add("FALSE");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fndpat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dem = req.arg(0);
        String quant = req.arg(1);
        String frmt = req.arg(2);
        List<String> out = new ArrayList<>();
        if (dem == null || dem.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String first = VistaGlobalStore.pieceOf(dem, "^", 1);
        String last = VistaGlobalStore.pieceOf(dem, "^", 3);
        String ssn = VistaGlobalStore.pieceOf(dem, "^", 4);
        String dob = VistaGlobalStore.pieceOf(dem, "^", 5);
        if (first == null || first.isEmpty() || last == null || last.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int limit = 10;
        if (quant != null && quant.matches("\\d+")) {
            limit = Integer.parseInt(quant);
        }
        String full;
        if ("1".equals(frmt)) {
            full = last + "," + first;
        } else {
            full = first + " " + last;
        }
        String dobExt = (dob == null || dob.isEmpty()) ? "" : VistaGlobalStore.formatFmDate(dob);
        out.add(full + "^" + (ssn == null ? "" : ssn) + "^" + dobExt + "^^^^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse provider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String prov = store.get("VA200", dfn, "PROVIDER");
        if (prov != null && !prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String xuores = store.get("VA200", dfn, "XUORES");
        if (xuores != null && !xuores.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse ccow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(1);
        if ("1".equals(type)) {
            String site = store.get("DIC4", "1", "0");
            return VistaRpc.RpcResponse.single(req.rpcName(), site == null ? "-1" : site);
        }
        if ("2".equals(type)) {
            String prod = store.get("XTV898951", "1", "0");
            return VistaRpc.RpcResponse.single(req.rpcName(), prod == null ? "-1" : prod);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
    }

    private VistaRpc.RpcResponse copy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        String dfn = req.arg(1);
        if (da == null || !da.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID ARGUMENT");
        }
        if (!store.exists("DVB39617", da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^RECORD NOT FOUND");
        }
        if (dfn == null || dfn.isEmpty()) {
            dfn = store.piece("DVB39617", da, "0", 1);
        }
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PATIENT NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Form copied");
    }

    private VistaRpc.RpcResponse backup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String txt = req.arg(1);
        if (ien == null || !ien.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID ARGUMENT");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^RECORD NOT FOUND");
        }
        String note = (txt != null && !txt.isEmpty()) ? txt : "Automatic Save";
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Backup created: " + note);
    }

    private VistaRpc.RpcResponse delete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || !ien.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^INVALID ARGUMENT");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^RECORD NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Backup deleted");
    }

    private VistaRpc.RpcResponse restore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String sn = req.arg(1);
        if (ien == null || !ien.matches("\\d+") || sn == null || !sn.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID ARGUMENT");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^RECORD NOT FOUND");
        }
        if (!store.exists("DVB39617_" + ien + "_9", sn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^SUB-RECORD NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^RESTORE COMPLETE");
    }

    private VistaRpc.RpcResponse getset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fil = req.arg(0);
        String fld = req.arg(1);
        List<String> out = new ArrayList<>();
        if (fil == null || fil.isEmpty() || fld == null || fld.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String set = store.get("DIC42", fil + "_" + fld, "POINTER");
        if (set == null || set.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] parts = set.split(";");
        for (String part : parts) {
            if (part == null || part.isEmpty()) {
                continue;
            }
            String internal = VistaGlobalStore.pieceOf(part, ":", 1);
            String external = VistaGlobalStore.pieceOf(part, ":", 2);
            out.add(internal + "^" + external);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse incexam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cur = store.get("DVB3961", "1", "5");
        long n = 0L;
        if (cur != null && !cur.isEmpty()) {
            try {
                n = Long.parseLong(cur.trim());
            } catch (NumberFormatException e) {
                n = 0L;
            }
        }
        n = n + 1;
        return VistaRpc.RpcResponse.single(req.rpcName(), Long.toString(n));
    }

    private VistaRpc.RpcResponse start(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("VA200");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.piece("VA200", ien, "0", 1);
            String div = store.get("VA200", ien, "2");
            String divI = div == null ? "" : VistaGlobalStore.pieceOf(div, "^", 1);
            String divE = div == null ? "" : VistaGlobalStore.pieceOf(div, "^", 2);
            out.add(ien + "^" + (name == null ? "" : name) + "^" + divI + "^" + divE + "\r");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse enbroke2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String dlmtr = req.arg(5);
        List<String> out = new ArrayList<>();
        if (bdate == null || bdate.isEmpty() || edate == null || edate.isEmpty()) {
            out.add("-1^Missing date range");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delim = (dlmtr != null && !dlmtr.isEmpty()) ? "," : "";
        out.add("TOTAL ADMISSION REPORT" + delim);
        out.add("FROM " + VistaGlobalStore.formatFmDate(bdate) + " TO " + VistaGlobalStore.formatFmDate(edate));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse enbroker(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String dtar = store.get("DVB3961", "1", "0");
        String lastRun = dtar == null ? "" : VistaGlobalStore.pieceOf(dtar, "^", 3);
        out.add("VARO COMPLETE ADMISSION REPORT");
        out.add("FOR " + (dtar == null ? "" : VistaGlobalStore.pieceOf(dtar, "^", 1)));
        out.add("");
        out.add("Please enter dates for search, oldest date first, most recent date last.");
        out.add("");
        out.add("Last report was run on " + (lastRun == null ? "" : lastRun));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse strtAdmissions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String dlmtr = req.arg(2);
        List<String> out = new ArrayList<>();
        if (bdate == null || bdate.isEmpty() || edate == null || edate.isEmpty()) {
            out.add("-1^Missing date range");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delim = (dlmtr != null && !dlmtr.isEmpty()) ? "^" : "";
        out.add("ADMISSIONS REPORT" + delim);
        out.add("FROM " + VistaGlobalStore.formatFmDate(bdate) + " TO " + VistaGlobalStore.formatFmDate(edate));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse report1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("EXAM WORKSHEET");
        out.add("Patient Name:");
        out.add("Claim No:");
        out.add("Claim Folder Loc:");
        out.add("Social Sec No:");
        out.add("Discharge Date:");
        out.add("Type of Discharge:");
        out.add("Length of Stay:");
        out.add("Bed Service:");
        out.add("Recv A&A?:");
        out.add("Pension?:");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse strtDischarge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String adtype = req.arg(2);
        String dlmtr = req.arg(3);
        List<String> out = new ArrayList<>();
        if (bdate == null || bdate.isEmpty() || edate == null || edate.isEmpty()) {
            out.add("-1^Missing date range");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delim = (dlmtr != null && !dlmtr.isEmpty()) ? "^" : "";
        out.add("DISCHARGE REPORT" + delim);
        out.add("FROM " + VistaGlobalStore.formatFmDate(bdate) + " TO " + VistaGlobalStore.formatFmDate(edate));
        out.add("ADTYPE: " + (adtype == null ? "" : adtype));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse strtIncompvet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String dlmtr = req.arg(2);
        List<String> out = new ArrayList<>();
        if (bdate == null || bdate.isEmpty() || edate == null || edate.isEmpty()) {
            out.add("-1^Missing date range");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delim = (dlmtr != null && !dlmtr.isEmpty()) ? "," : "";
        out.add("INCOMPETENT VETERAN REPORT" + delim);
        out.add("FROM " + VistaGlobalStore.formatFmDate(bdate) + " TO " + VistaGlobalStore.formatFmDate(edate));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse enbrokerDc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("NEW NOTICES OF DISCHARGE");
        out.add("Report generated.");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse strtReadmit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String dvbah = req.arg(2);
        String dlmtr = req.arg(3);
        List<String> out = new ArrayList<>();
        if (bdate == null || bdate.isEmpty() || edate == null || edate.isEmpty()) {
            out.add("-1^Missing date range");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String delim = (dlmtr != null && !dlmtr.isEmpty()) ? "^" : "";
        out.add("READMISSION REPORT" + delim);
        out.add("FROM " + VistaGlobalStore.formatFmDate(bdate) + " TO " + VistaGlobalStore.formatFmDate(edate));
        out.add("HOSPITAL: " + (dvbah == null ? "" : dvbah));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse save(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String lines = req.arg(1);
        String linec = req.arg(2);
        String lineb = req.arg(3);
        if (ien == null || !ien.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^INVALID ARGUMENT");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^RECORD NOT FOUND");
        }
        int count = 0;
        if (linec != null && linec.matches("\\d+")) {
            count = Integer.parseInt(linec);
        }
        if (lineb != null && lineb.matches("\\d+")) {
            count += Integer.parseInt(lineb);
        }
        if (lines == null || lines.isEmpty()) {
            count = 0;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Integer.toString(count));
    }
}