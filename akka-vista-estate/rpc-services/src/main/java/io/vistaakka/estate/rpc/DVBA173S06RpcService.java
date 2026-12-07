package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S06RpcService implements VistaRpcService {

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
                "DVBA CAPRI NRE HISTORY",
                "DVBA CAPRI NRE LOAD",
                "DVBA CAPRI NRE RUNNOW",
                "DVBA CAPRI NRE SUMMARY",
                "DVBA CAPRI PROXY DATA",
                "DVBA CAPRI UNCOSIGNED INFO",
                "DVBA MVI GET CORRESPONDING IDS",
                "DVBAB 2507 PENDING REPORT",
                "DVBAB FIND EXAMS",
                "DVBAB HEALTH SUMMARY TEXT",
                "DVBAB PENDING C&P REPORT",
                "DVBAB PTINQ",
                "DVBAB REPORT 7131INQ",
                "DVBAB REPORT CPDETAILS",
                "DVBAB REPORT LISTS",
                "DVBAB REPORT SPECIAL",
                "DVBAB SC VETERAN REPORT",
                "DVBA CAPRI ADD EXAM",
                "DVBA CAPRI ARP OPTSET",
                "DVBA CAPRI ARP RSKDT",
                "DVBA CAPRI CREATE WORKSHEET",
                "DVBA CAPRI DELETE CHECK",
                "DVBA CAPRI DELETE EXAM",
                "DVBA CAPRI DELETE WORKSHEET");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "DVBA CAPRI NRE HISTORY" -> nreHistory(req, store);
            case "DVBA CAPRI NRE LOAD" -> nreLoad(req, store);
            case "DVBA CAPRI NRE RUNNOW" -> nreRunNow(req, store);
            case "DVBA CAPRI NRE SUMMARY" -> nreSummary(req, store);
            case "DVBA CAPRI PROXY DATA" -> proxyData(req, store);
            case "DVBA CAPRI UNCOSIGNED INFO" -> uncosignedInfo(req, store);
            case "DVBA MVI GET CORRESPONDING IDS" -> mviGetIds(req, store);
            case "DVBAB 2507 PENDING REPORT" -> pending2507(req, store);
            case "DVBAB FIND EXAMS" -> findExams(req, store);
            case "DVBAB HEALTH SUMMARY TEXT" -> healthSummaryText(req, store);
            case "DVBAB PENDING C&P REPORT" -> pendingCp(req, store);
            case "DVBAB PTINQ" -> ptInq(req, store);
            case "DVBAB REPORT 7131INQ" -> report7131(req, store);
            case "DVBAB REPORT CPDETAILS" -> cpDetails(req, store);
            case "DVBAB REPORT LISTS" -> reportLists(req, store);
            case "DVBAB REPORT SPECIAL" -> reportSpecial(req, store);
            case "DVBAB SC VETERAN REPORT" -> scVeteranReport(req, store);
            case "DVBA CAPRI ADD EXAM" -> addExam(req, store);
            case "DVBA CAPRI ARP OPTSET" -> arpOptSet(req, store);
            case "DVBA CAPRI ARP RSKDT" -> arpRskdt(req, store);
            case "DVBA CAPRI CREATE WORKSHEET" -> createWorksheet(req, store);
            case "DVBA CAPRI DELETE CHECK" -> deleteCheck(req, store);
            case "DVBA CAPRI DELETE EXAM" -> deleteExam(req, store);
            case "DVBA CAPRI DELETE WORKSHEET" -> deleteWorksheet(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse nreHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String divId = req.arg(0);
        String rangeId = req.arg(1);
        if (divId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing division"));
        }
        if (!store.exists("DVB3961", divId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No such division"));
        }
        int range;
        try {
            range = Integer.parseInt(rangeId.trim());
        } catch (NumberFormatException e) {
            range = 0;
        }
        if (range <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Range ID not specified/correct"));
        }
        List<String> lines = new ArrayList<>();
        for (String pid : store.orderIens("DVB3962")) {
            String row = store.get("DVB3962", pid, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String div = VistaGlobalStore.pieceOf(row, "^", 1);
            if (!div.equals(divId)) {
                continue;
            }
            String dtm = VistaGlobalStore.pieceOf(row, "^", 2);
            String reqs = VistaGlobalStore.pieceOf(row, "^", 3);
            String mark = VistaGlobalStore.pieceOf(row, "^", 5);
            String run = VistaGlobalStore.pieceOf(row, "^", 6);
            String line = pid + "^" + (dtm.length() > 12 ? dtm.substring(0, 12) : dtm)
                    + "^Complete with " + reqs + " request(s) exported^1^"
                    + mark.toLowerCase() + "^" + run;
            lines.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse nreLoad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String divId = req.arg(0);
        if (divId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Division");
        }
        if (!store.exists("DVB3961", divId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such division");
        }
        String row = store.get("DVB3961", divId, "0");
        String timeList = VistaGlobalStore.pieceOf(row, "^", 2);
        String rowGroup = VistaGlobalStore.pieceOf(row, "^", 3);
        String summary = VistaGlobalStore.pieceOf(row, "^", 10);
        String name = VistaGlobalStore.pieceOf(row, "^", 11);
        String out = divId + "^" + timeList + "^" + rowGroup + "^^^^^^^" + summary + "^" + name;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse nreRunNow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String saveString = req.arg(0);
        if (saveString.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing configuration");
        }
        String divId = VistaGlobalStore.pieceOf(saveString, "^", 1);
        if (divId.isEmpty() || !store.exists("DVB3961", divId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such division");
        }
        String row = store.get("DVB3961", divId, "0");
        String summary = VistaGlobalStore.pieceOf(row, "^", 10);
        String out = "0^Run Complete^" + summary;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse nreSummary(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("C&P New Requests Export");
        lines.add("");
        int count = 0;
        for (String divId : store.orderIens("DVB3961")) {
            String row = store.get("DVB3961", divId, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(row, "^", 11);
            String lastRun = VistaGlobalStore.pieceOf(row, "^", 4);
            String nextRun = VistaGlobalStore.pieceOf(row, "^", 5);
            String pending = VistaGlobalStore.pieceOf(row, "^", 6);
            lines.add("");
            lines.add(name);
            lines.add("-".repeat(name.length()));
            lines.add("  Last Run:  " + lastRun);
            lines.add("  Next Run:  " + nextRun);
            lines.add("  Currently: " + pending + " request(s) pending for export.");
            count++;
        }
        if (count == 0) {
            lines.add("No active divisions found for site.");
        }
        lines.add("");
        lines.add(VistaGlobalStore.formatFmDate(""));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse proxyData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = store.get("XTV898951", "1", "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse uncosignedInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("DVB39617")) {
            String row = store.get("DVB39617", ien, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String stat = VistaGlobalStore.pieceOf(row, "^", 11);
            if (!"U".equals(stat)) {
                continue;
            }
            String ptIen = VistaGlobalStore.pieceOf(row, "^", 1);
            String ptNm = VistaGlobalStore.pieceOf(row, "^", 2);
            String dtUpd = VistaGlobalStore.pieceOf(row, "^", 4);
            String cpFl = VistaGlobalStore.pieceOf(row, "^", 25);
            String tiuDn = VistaGlobalStore.pieceOf(row, "^", 7);
            String tiuDm = store.get("TIU8925", tiuDn, "0");
            String cpTx = "N".equals(cpFl) ? "" : "NON-";
            String text = "UNCOSIGNED " + cpTx + tiuDm + " available for COSIGNATURE";
            cnt++;
            lines.add(ptIen + "^" + ptNm + "^" + dtUpd + "^" + text + "^" + ien + "^" + tiuDn);
        }
        if (cnt <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data available"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse mviGetIds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iid = req.arg(0);
        if (iid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Missing patient identifier"));
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String inst : store.orderIens("DIC4")) {
            String row = store.get("DIC4", inst, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(row, "^", 1);
            String station = VistaGlobalStore.pieceOf(row, "^", 99);
            if (station.isEmpty()) {
                continue;
            }
            lines.add(inst + "^" + name + "^" + station);
            count++;
        }
        List<String> out = new ArrayList<>();
        out.add(count + "^OK");
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pending2507(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return pendingReport(req, store);
    }

    private VistaRpc.RpcResponse pendingCp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return pendingReport(req, store);
    }

    private VistaRpc.RpcResponse pendingReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(0);
        String rstat = req.arg(1);
        String divNum = req.arg(4);
        String delim = req.arg(7);
        String sortText = switch (sort) {
            case "V" -> "VETERAN NAME";
            case "R" -> "Routing location";
            case "S" -> "Status";
            case "A" -> "Age of request";
            default -> "Unknown";
        };
        String site = store.get("DVB3961", "1", "0");
        String siteName = site == null || site.isEmpty() ? "Unknown site" : VistaGlobalStore.pieceOf(site, "^", 1);
        List<String> lines = new ArrayList<>();
        lines.add("Sorted by " + sortText);
        lines.add("Pending 2507 Requests for " + siteName);
        lines.add("Processed on: " + VistaGlobalStore.formatFmDate(""));
        lines.add("");
        int count = 0;
        for (String ien : store.orderIens("DVB396")) {
            String row = store.get("DVB396", ien, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(row, "^", 9);
            if (!rstat.isEmpty() && !"A".equals(rstat) && !rstat.equals(status)) {
                continue;
            }
            String div = VistaGlobalStore.pieceOf(row, "^", 9);
            if (!divNum.isEmpty() && !divNum.equals(div)) {
                continue;
            }
            String line = ien + "^" + status;
            lines.add(",".equals(delim) ? line.replace("^", ",") : line);
            count++;
        }
        if (count == 0) {
            lines.add("No data available");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse findExams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zien = req.arg(0);
        if (zien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DVB3964")) {
            String row = store.get("DVB3964", ien, "0");
            if (row == null || row.isEmpty()) {
                continue;
            }
            String d1 = VistaGlobalStore.pieceOf(row, "^", 2);
            if (!zien.equals(d1)) {
                continue;
            }
            String examIen = VistaGlobalStore.pieceOf(row, "^", 3);
            String examName = store.get("DVB3966", examIen, "0");
            examName = examName == null ? "" : VistaGlobalStore.pieceOf(examName, "^", 1);
            String d3 = VistaGlobalStore.pieceOf(row, "^", 4);
            String status = switch (d3) {
                case "O" -> "[OPEN]";
                case "C" -> "[COMPLETE]";
                case "X" -> "[CANCELED BY MAS]";
                case "RX" -> "[CANCELED BY RO]";
                case "T" -> "[TRANSFERRED OUT]";
                default -> d3;
            };
            lines.add(ien + "^" + examName + " " + status);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse healthSummaryText(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String reportId = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("You must select a patient."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("Health Summary Report");
        lines.add("Patient DFN: " + dfn);
        lines.add("Report ID: " + reportId);
        String pt = store.get("DPT", dfn, "0");
        if (pt != null && !pt.isEmpty()) {
            lines.add("Patient Name: " + VistaGlobalStore.pieceOf(pt, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ptInq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String pt = store.get("DPT", dfn, "0");
        List<String> lines = new ArrayList<>();
        lines.add("PATIENT INQUIRY");
        lines.add("Name: " + VistaGlobalStore.pieceOf(pt, "^", 1));
        lines.add("SSN: " + VistaGlobalStore.pieceOf(pt, "^", 9));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse report7131(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String recIen = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("You must select a patient."));
        }
        String pt = store.get("DPT", dfn, "0");
        String ptName = pt == null ? "" : VistaGlobalStore.pieceOf(pt, "^", 1);
        if (ptName.length() > 25) {
            ptName = ptName.substring(0, 25);
        }
        String row = store.get("DVB396", recIen, "0");
        List<String> lines = new ArrayList<>();
        lines.add(" Patient Name: " + ptName);
        lines.add("          SSN: " + (pt == null ? "" : VistaGlobalStore.pieceOf(pt, "^", 9)));
        lines.add("  Requisition          Status      Status Date    Operator    Current Division");
        lines.add("---------------------------------------------------------------------------");
        lines.add("  Notice/Discharge:   " + VistaGlobalStore.pieceOf(row, "^", 9)
                + "    " + VistaGlobalStore.pieceOf(row, "^", 10));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cpDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String reqDa = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("You must select a patient."));
        }
        String pt = store.get("DPT", dfn, "0");
        String row = store.get("DVB396", reqDa, "0");
        List<String> lines = new ArrayList<>();
        lines.add("                     COMPENSATION AND PENSION EXAM INQUIRY");
        lines.add("                     -------------------------------------");
        lines.add("");
        lines.add("");
        lines.add("                     Name: " + (pt == null ? "" : VistaGlobalStore.pieceOf(pt, "^", 1)));
        lines.add("                      SSN: " + (pt == null ? "" : VistaGlobalStore.pieceOf(pt, "^", 9)));
        lines.add("                 C-Number: " + VistaGlobalStore.pieceOf(row, "^", 1));
        lines.add("                      DOB: " + (pt == null ? "" : VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(pt, "^", 3))));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reportLists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("REPORTS");
        lines.add("1^Patient Inquiry");
        lines.add("2^C&P Exam Inquiry");
        lines.add("3^7131 Request Status Inquiry");
        lines.add("HEALTH SUMMARY TYPES");
        lines.add("1^Standard");
        lines.add("DATE RANGES");
        lines.add("1^Today");
        lines.add("7^Last 7 Days");
        lines.add("30^Last 30 Days");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reportSpecial(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(1);
        String edate = req.arg(2);
        String rep = req.arg(4);
        String delim = req.arg(5);
        if (bdate.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("BEGINNING DATE IS REQUIRED"));
        }
        if (edate.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ENDING DATE IS REQUIRED"));
        }
        if (edate.compareTo(bdate) < 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("BEGINNING DATE MUST BE BEFORE THE ENDING DATE"));
        }
        if (rep.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("REPORT TYPE IS REQUIRED"));
        }
        if (!"A".equals(rep) && !"P".equals(rep)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("REPORT TYPE MUST BE 'A' OR 'P'"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("SPECIAL REPORT");
        lines.add("Begin Date: " + bdate);
        lines.add("End Date: " + edate);
        lines.add("Report Type: " + rep);
        lines.add("Delimiter: " + ("^".equals(delim) ? "^" : ""));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse scVeteranReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("Exam Checklist for the Regional Office");
        lines.add("");
        lines.add("");
        lines.add("VA Regional Office");
        lines.add("");
        lines.add("Compensation and Pension Examination Request Worksheet");
        lines.add("");
        lines.add("Veteran's Name: _______________________________________     VAMC: ____________________");
        lines.add("");
        lines.add("C-Number: _______________         SSN: _______________");
        lines.add("");
        lines.add("Telephone-Day: _______________  Night: _______________     Power of Attorney: _______________");
        lines.add("");
        lines.add("Date Ordered: _______________                               By: _________________________");
        lines.add("");
        lines.add("Priority of Exam: _______________        (   ) Insufficient Exam Dated: _______________");
        lines.add("                                                                        (See Remarks)");
        lines.add("");
        lines.add("(   ) General Medical Examination        (   ) Review of Pertinent Medical Records in");
        lines.add("                                               Claims Folder is Required Prior to Examinations");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse addExam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String examName = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Worksheet IEN");
        }
        if (examName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Exam Name");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Worksheet not found");
        }
        String row = store.get("DVB39617", ien, "1,0");
        int prevSeq = 0;
        try {
            prevSeq = Integer.parseInt(VistaGlobalStore.pieceOf(row, "^", 3).trim());
        } catch (NumberFormatException e) {
            prevSeq = 0;
        }
        int newSeq = prevSeq + 1;
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + examName + "^" + newSeq);
    }

    private VistaRpc.RpcResponse arpOptSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        String opList = req.arg(1);
        if (msg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERROR:Missing Message"));
        }
        if (opList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERROR:Missing Option List"));
        }
        List<String> lines = new ArrayList<>();
        String[] opts = opList.split("\\^", -1);
        for (int i = 0; i < opts.length; i++) {
            String opt = opts[i];
            if (opt.isEmpty()) {
                continue;
            }
            String optIen = store.get("DIC19", opt, "0");
            if (optIen == null || optIen.isEmpty()) {
                lines.add(opt + "^Option not found");
                continue;
            }
            String currentMsg = VistaGlobalStore.pieceOf(optIen, "^", 3);
            if (msg.equals(currentMsg)) {
                lines.add(opt + "^already disabled");
                continue;
            }
            lines.add(opt + "^" + msg);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse arpRskdt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String options = req.arg(0);
        String data = req.arg(1);
        if (options.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERROR:Missing Option List"));
        }
        List<String> lines = new ArrayList<>();
        String[] opts = options.split("\\^", -1);
        for (String opt : opts) {
            if (opt.isEmpty()) {
                continue;
            }
            String optIen = store.get("DIC19", opt, "0");
            if (optIen == null || optIen.isEmpty()) {
                lines.add(opt + "^Option not found");
                continue;
            }
            String currentMsg = VistaGlobalStore.pieceOf(optIen, "^", 3);
            if (currentMsg.isEmpty()) {
                lines.add(opt + "^already enabled");
                continue;
            }
            lines.add(opt + "^1");
        }
        if (!data.isEmpty()) {
            lines.add("DATA^" + data);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse createWorksheet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        String author = req.arg(1);
        String examList = req.arg(2);
        if (patient.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Patient Details"));
        }
        if (author.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Author Details"));
        }
        if (examList.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Exam Name/List"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^Worksheet Created");
        lines.add("Patient^" + patient);
        lines.add("Author^" + author);
        lines.add("Exams^" + examList);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse deleteCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING IEN");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Worksheet not found");
        }
        String row = store.get("DVB39617", ien, "0");
        String author = VistaGlobalStore.pieceOf(row, "^", 2);
        String transcriber = VistaGlobalStore.pieceOf(row, "^", 10);
        String originator = VistaGlobalStore.pieceOf(row, "^", 13);
        String duz = req.duz();
        if (duz.equals(author) || duz.equals(transcriber) || duz.equals(originator)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1^Unable to delete, User is not Document Manager, Transcriber or Worksheet Originator");
    }

    private VistaRpc.RpcResponse deleteExam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String seq = req.arg(1);
        String examName = req.arg(2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING IEN");
        }
        if (seq.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING SEQUENCE");
        }
        String cur = store.get("DVB39617", ien, "1," + seq + ",0");
        if (cur == null || cur.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Exam not found");
        }
        String curName = VistaGlobalStore.pieceOf(cur, "^", 2);
        if (!examName.equals(curName)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Exam Names do not match");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse deleteWorksheet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING IEN");
        }
        if (!store.exists("DVB39617", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unable to delete");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }
}