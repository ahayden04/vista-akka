package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S04RpcService implements VistaRpcService {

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
                "DVBA CAPRI DBQ TRANS FAIL LIST",
                "DVBA CAPRI GET EDIPI2",
                "DVBA CAPRI GET EXAM PDF",
                "DVBA CAPRI GET REROUTE",
                "DVBA CAPRI GET TOGGLES",
                "DVBA CAPRI GETCONTREMARKS",
                "DVBA CAPRI MED OPN FIELDS",
                "DVBA CAPRI PDF LOGIC TOGGLE",
                "DVBA CAPRI REROUTE VAMC",
                "DVBA CAPRI SETCONTREMARKS",
                "DVBA CAPRI SPEC INACTIVE",
                "DVBA CAPRI WORKSHEET STAT LIST",
                "DVBA MVI CERNER CORRELATIONS",
                "DVBA REPORT BUILDER",
                "DVBAB 8861 NOTIFICATIONS",
                "DVBAB AMIS REPORT",
                "DVBAB CLRFLG",
                "DVBAB DOD REPORT",
                "DVBAB EXAMS BY DATE",
                "DVBAB FETCH 1U4N",
                "DVBAB GET URL",
                "DVBAB GET VISIT INFO",
                "DVBAB GETFLAG",
                "DVBAB LOAD FORM"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DVBA CAPRI DBQ TRANS FAIL LIST" -> dbqTransFailList(req, store);
            case "DVBA CAPRI GET EDIPI2" -> getEdipi2(req, store);
            case "DVBA CAPRI GET EXAM PDF" -> getExamPdf(req, store);
            case "DVBA CAPRI GET REROUTE" -> getReroute(req, store);
            case "DVBA CAPRI GET TOGGLES" -> getToggles(req, store);
            case "DVBA CAPRI GETCONTREMARKS" -> getContRemarks(req, store);
            case "DVBA CAPRI MED OPN FIELDS" -> medOpnFields(req, store);
            case "DVBA CAPRI PDF LOGIC TOGGLE" -> pdfLogicToggle(req, store);
            case "DVBA CAPRI REROUTE VAMC" -> rerouteVamc(req, store);
            case "DVBA CAPRI SETCONTREMARKS" -> setContRemarks(req, store);
            case "DVBA CAPRI SPEC INACTIVE" -> specInactive(req, store);
            case "DVBA CAPRI WORKSHEET STAT LIST" -> worksheetStatList(req, store);
            case "DVBA MVI CERNER CORRELATIONS" -> mviCernerCorrelations(req, store);
            case "DVBA REPORT BUILDER" -> reportBuilder(req, store);
            case "DVBAB 8861 NOTIFICATIONS" -> notifications8861(req, store);
            case "DVBAB AMIS REPORT" -> amisReport(req, store);
            case "DVBAB CLRFLG" -> clrflg(req, store);
            case "DVBAB DOD REPORT" -> dodReport(req, store);
            case "DVBAB EXAMS BY DATE" -> examsByDate(req, store);
            case "DVBAB FETCH 1U4N" -> fetch1u4n(req, store);
            case "DVBAB GET URL" -> getUrl(req, store);
            case "DVBAB GET VISIT INFO" -> getVisitInfo(req, store);
            case "DVBAB GETFLAG" -> getFlag(req, store);
            case "DVBAB LOAD FORM" -> loadForm(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse dbqTransFailList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        boolean all = duz == null || duz.isEmpty();
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB39617");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String auth = store.piece("DVB39617", ien, "0", 2);
            String wo = store.get("DVB39617", ien, "13");
            if (!all && !duz.equals(auth) && !duz.equals(wo)) {
                continue;
            }
            String pt = store.piece("DVB39617", ien, "0", 1);
            String ct = store.get("DVB39617", ien, "14");
            if (ct == null || ct.isEmpty()) {
                continue;
            }
            out.add(pt + "^" + ien + "^" + ct);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getEdipi2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String edipi = "";
        List<String> iens = store.orderIens("DGCN39191");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node2 = store.get("DGCN39191", ien, "2");
            if (node2 == null || !node2.contains("DOD")) {
                continue;
            }
            edipi = VistaGlobalStore.pieceOf(node2, "^", 2);
            break;
        }
        if (edipi == null || edipi.isEmpty()) {
            edipi = "0";
        }
        String bos = store.get("VASV", "6", "1");
        String branch = VistaGlobalStore.pieceOf(bos == null ? "" : bos, "^", 2);
        if (branch == null || branch.isEmpty()) {
            branch = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), edipi + "^" + branch);
    }

    private VistaRpc.RpcResponse getExamPdf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^MISSING DATA");
        }
        String ien = VistaGlobalStore.pieceOf(arr, "^", 1);
        String nm = VistaGlobalStore.pieceOf(arr, "^", 2);
        if (nm == null || nm.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> sub = store.orderIens("DVB39617_" + ien + "_1");
        for (String ai : sub) {
            if (ai == null || ai.isEmpty()) {
                continue;
            }
            String node0 = store.get("DVB39617_" + ien + "_1", ai, "0");
            if (node0 == null) {
                continue;
            }
            if (!nm.equals(VistaGlobalStore.pieceOf(node0, "^", 2))) {
                continue;
            }
            String ptr = VistaGlobalStore.pieceOf(node0, "^", 3);
            if (ptr == null || ptr.isEmpty() || "0".equals(ptr)) {
                continue;
            }
            String n15 = store.get("DVB39617_" + ien + "_15", ptr, "1");
            String tab = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(n15 == null ? "" : n15, "^", 3), "|", 1);
            out.add(ai + "^" + tab + "^" + nm);
            List<String> pdfs = store.orderIens("DVB39617_" + ien + "_15_" + ptr + "_2");
            for (String ct : pdfs) {
                if (ct == null || ct.isEmpty()) {
                    continue;
                }
                String pdf = store.get("DVB39617_" + ien + "_15_" + ptr + "_2", ct, "0");
                if (pdf != null) {
                    out.add(pdf);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getReroute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rsp = req.arg(0);
        if (rsp == null || rsp.isEmpty() || !rsp.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("DVB3963", rsp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String csite = store.get("VASITE", "0", "3");
        if (csite == null) {
            csite = "";
        }
        String fsite = store.get("DVB3963", rsp, "6,1,2");
        String fs = (fsite == null || fsite.isEmpty()) ? csite : VistaGlobalStore.pieceOf(fsite, "^", 4);
        String rsta = store.piece("DVB3963", rsp, "0", 18);
        int rtn = 0;
        if (csite.equals(fs) && ("1".equals(rsta) || "2".equals(rsta) || "12".equals(rsta))) {
            rtn = 1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rtn + "^" + csite);
    }

    private VistaRpc.RpcResponse getToggles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tog = req.arg(0);
        if (tog == null || tog.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val = store.get("XPAR", tog, "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), val == null ? "" : val);
    }

    private VistaRpc.RpcResponse getContRemarks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String eien = req.arg(0);
        if (eien == null || eien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB3964_" + eien + "_6");
        for (String i : iens) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String rmk = store.get("DVB3964_" + eien + "_6", i, "0");
            if (rmk != null) {
                out.add(rmk);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse medOpnFields(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wp = store.get("XPAR", "DVBAB CAPRI MED OPN FIELDS", "1");
        if (wp == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String line : wp.split("\n", -1)) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pdfLogicToggle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wp = store.get("XPAR", "DVBAB CAPRI DBQ COND LOGIC", "1");
        if (wp == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String first = wp.split("\n", -1)[0];
        if ("ALL".equals(first)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ALL"));
        }
        if ("NONE".equals(first)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        for (String line : wp.split("\n", -1)) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rerouteVamc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sortBy = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB396195");
        List<String[]> rows = new ArrayList<>();
        for (String ien : iens) {
            if (ien == null || ien.isEmpty() || "B".equals(ien)) {
                continue;
            }
            String x = store.get("DVB396195", ien, "0");
            if (x == null) {
                continue;
            }
            String facName = VistaGlobalStore.pieceOf(x, "^", 1);
            String st = VistaGlobalStore.pieceOf(x, "^", 2);
            String station = store.get("DIC4", ien, "99");
            if (station == null || station.isEmpty()) {
                continue;
            }
            rows.add(new String[]{st, facName, ien, station});
        }
        if ("STATE".equals(sortBy)) {
            rows.sort((a, b) -> {
                int c = a[0].compareTo(b[0]);
                return c != 0 ? c : a[2].compareTo(b[2]);
            });
        } else if ("NAME".equals(sortBy)) {
            rows.sort((a, b) -> a[1].compareTo(b[1]));
        }
        for (String[] r : rows) {
            out.add("^" + r[1] + "^" + r[2] + "^" + r[3]);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse setContRemarks(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String eien = req.arg(3);
        String text = req.arg(1);
        if (eien == null || eien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int count = 0;
        String[] parts = eien.split("\\^", -1);
        for (String p : parts) {
            if (p == null || p.isEmpty()) {
                continue;
            }
            count++;
        }
        String ack = "1^" + count + "^" + (text == null ? "" : text);
        return VistaRpc.RpcResponse.single(req.rpcName(), ack);
    }

    private VistaRpc.RpcResponse specInactive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB39625");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty() || "0".equals(ien)) {
                continue;
            }
            String node0 = store.get("DVB39625", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String inactive = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (!"0".equals(inactive)) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(node0, "^", 1) + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse worksheetStatList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stat = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB3966");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty() || "0".equals(ien)) {
                continue;
            }
            String node0 = store.get("DVB3966", ien, "0");
            if (node0 == null) {
                continue;
            }
            String s = VistaGlobalStore.pieceOf(node0, "^", 5);
            if (stat == null || !stat.equals(s)) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(node0, "^", 1) + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mviCernerCorrelations(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String corr = store.get("MPI", icn, "CORR");
        if (corr == null || corr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse reportBuilder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        List<String> out = new ArrayList<>();
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] lines = arr.split("\n", -1);
        for (String line : lines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String rpcName = VistaGlobalStore.pieceOf(line, "^", 1);
            String data = store.get("XWB8994", rpcName, "0");
            if (data == null) {
                continue;
            }
            String tag = VistaGlobalStore.pieceOf(data, "^", 2);
            String rou = VistaGlobalStore.pieceOf(data, "^", 3);
            out.add(rpcName + "^" + tag + "^" + rou);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // GRADUATED: DVBAB 8861 NOTIFICATIONS (ENTER^DVBANTFY)
    // Determines which MailMan notification would be sent based on request status.
    // Returns 1 when a valid notification path is selected, 0 otherwise.
    private VistaRpc.RpcResponse notifications8861(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String stat = req.arg(1);
        if (ien == null || ien.isEmpty() || stat == null || stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String code = switch (stat) {
            case "NEW" -> "NEW";
            case "PENDING" -> "PND";
            case "CANCELLED" -> "CAN";
            default -> "";
        };
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse amisReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bdate = req.arg(0);
        String edate = req.arg(1);
        String ronum = req.arg(2);
        String party = req.arg(5);
        List<String> out = new ArrayList<>();
        out.add("REGIONAL OFFICE 2507 AMIS REPORT");
        String div = VistaGlobalStore.pieceOf(ronum == null ? "" : ronum, "^", 2);
        String ro = VistaGlobalStore.pieceOf(ronum == null ? "" : ronum, "^", 1);
        String examp = "ALL";
        if (party != null && party.contains("BDD")) {
            examp = "BDD,QS";
        } else if (party != null && party.contains("IDES")) {
            examp = "IDES";
        } else if (party != null && party.contains("AO")) {
            examp = "AO";
        }
        out.add("BDATE^" + (bdate == null ? "" : bdate));
        out.add("EDATE^" + (edate == null ? "" : edate));
        out.add("RO^" + ro + "^DIV^" + div);
        out.add("EXAM^" + examp);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // GRADUATED: DVBAB CLRFLG (CLEAR^DVBCPRF)
    // Clears the per-job temp global ^TMP("DVBPRF",$J). Stateless in Tier-1.
    private VistaRpc.RpcResponse clrflg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // GRADUATED: DVBAB DOD REPORT (SENDRPT^DVBABDOD)
    // Delegates to GCPR^OMGCOAS1 which populates ^TMP(DVBABTMP,$J). In Tier-1 we
    // surface the request parameters as the report envelope (no live FHIE call).
    private VistaRpc.RpcResponse dodReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String datatype = req.arg(1);
        String begdate = req.arg(2);
        String enddate = req.arg(3);
        String ormax = req.arg(4);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("DFN^" + ien);
        out.add("DATATYPE^" + (datatype == null ? "" : datatype));
        out.add("BEGDATE^" + (begdate == null ? "" : begdate));
        out.add("ENDDATE^" + (enddate == null ? "" : enddate));
        out.add("ORMAX^" + (ormax == null ? "" : ormax));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse examsByDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String begdt = req.arg(0);
        String enddt = req.arg(1);
        String dlmtr = req.arg(2);
        String delim = "1".equals(dlmtr) ? "," : "0";
        List<String> out = new ArrayList<>();
        if (",".equals(delim)) {
            out.add("SSN" + delim + "PATIENT NAME" + delim + "REQUEST DATE" + delim
                    + "DATE RELEASED" + delim + "DATE PRINTED BY RO" + delim
                    + "REQUEST STATUS" + delim + "CLAIM TYPE" + delim
                    + "SPECIAL CONSIDERATION(S)");
        }
        long beg = parseLong(begdt);
        long end = parseLong(enddt);
        List<String> iens = store.orderIens("DVB3963");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("DVB3963", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String reqDate = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(node0, "^", 2), ".", 1);
            long rd = parseLong(reqDate);
            if (rd <= beg - 1 || rd >= end + 1) {
                continue;
            }
            String dfn = VistaGlobalStore.pieceOf(node0, "^", 1);
            String name = store.piece("DPT", dfn, "0", 1);
            String rel = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(node0, "^", 14), ".", 1);
            String prt = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(node0, "^", 16), ".", 1);
            String stat = VistaGlobalStore.pieceOf(node0, "^", 18);
            out.add((name == null ? "" : name) + delim + reqDate + delim + rel + delim + prt + delim + stat);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fetch1u4n(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        List<String> out = new ArrayList<>();
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] iens = arr.split("\\^", -1);
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String dfn = store.piece("DVB39617", ien, "0", 1);
            String val = "?????";
            if (dfn != null && !dfn.isEmpty()) {
                String v = store.piece("DPT", dfn, "0", 905);
                if (v != null && !v.isEmpty()) {
                    val = v;
                }
            }
            out.add(ien + "^" + val);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getUrl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String which = req.arg(0);
        String url = "";
        if (which == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), url);
        }
        switch (which) {
            case "1" -> url = "http://152.124.238.193/bl/21/rating/Medical/exams/index.htm";
            case "2" -> url = nz(store.get("XPAR", "DVBAB CAPRI DOC LIBRARY", "1"));
            case "3" -> url = "https://vistaweb.domain.ext/CapriPage.aspx";
            case "4" -> url = "M21-1, Part VI, Rating Board Procedures^http://152.124.238.193/bl/21/Publicat/Manuals/Part6/601.htm#Exam";
            case "5" -> url = nz(store.get("XPAR", "DVBAB CAPRI HIA UPDATE URL", "1"));
            case "6" -> url = nz(store.get("XPAR", "DVBAB CAPRI VIRTUALVA PROD URL", "1"));
            case "7" -> url = nz(store.get("XPAR", "DVBAB CAPRI VICAP URL", "1"));
            case "8" -> url = nz(store.get("XPAR", "DVBAB CAPRI VLER DAS URL", "1"));
            case "9" -> url = nz(store.get("XPAR", "DVBAB CAPRI JLV URL", "1"));
            case "10" -> url = nz(store.get("XPAR", "DVBAB CAPRI NEWS SERVER", "1"));
            case "999" -> url = "DEBUG";
            default -> url = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), url);
    }

    private VistaRpc.RpcResponse getVisitInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String vdt = req.arg(1);
        String clin = req.arg(2);
        if (pat == null || pat.isEmpty() || vdt == null || vdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> iens = store.orderIens("AUPNVSIT");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("AUPNVSIT", ien, "0");
            if (node0 == null) {
                continue;
            }
            if (!pat.equals(VistaGlobalStore.pieceOf(node0, "^", 5))) {
                continue;
            }
            String vd = VistaGlobalStore.pieceOf(node0, "^", 1);
            if (vd == null || !vd.startsWith(vdt)) {
                continue;
            }
            String cl = VistaGlobalStore.pieceOf(node0, "^", 9);
            if (clin != null && !clin.isEmpty() && !clin.equals(cl)) {
                continue;
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + vd + "^" + (cl == null ? "" : cl));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // GRADUATED: DVBAB GETFLAG (GETFLG^DVBCPRF)
    // Returns detailed flag info for FLAGID from the per-job temp global
    // ^TMP("DVBPRF",$J,FLAGID,IX). In Tier-1 the temp global is not persisted
    // across calls, so we return an empty array (matching the MUMPS behavior
    // when the temp global has not been populated for this job).
    private VistaRpc.RpcResponse getFlag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String flagId = req.arg(1);
        if (dfn == null || dfn.isEmpty() || flagId == null || flagId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String ix = "";
        while (true) {
            ix = store.treeOrder("TMP", 1, "DVBPRF", req.duz(), flagId, ix);
            if (ix == null || ix.isEmpty()) {
                break;
            }
            String val = store.treeGet("TMP", "DVBPRF", req.duz(), flagId, ix);
            if (val != null) {
                out.add(val);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse loadForm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String form = req.arg(0);
        if (form == null || form.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DVB3961_" + form);
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String line = store.get("DVB3961_" + form, ien, "0");
            if (line != null) {
                out.add(line);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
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

    private static String nz(String s) {
        return s == null ? "" : s;
    }
}
