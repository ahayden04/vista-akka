package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIR552S05RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIR";
    }

    @Override
    public int packageIen() {
        return 552;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIROIU LSTIN GET LAST INSTALL",
                "DSIRRPT1 BYCLRK RPT BY CLERK",
                "DSIRRPT1 RTYP REQUESTS BY TYPE",
                "DSIRRPT2 PDH PATIENT DISC HIST",
                "DSIRRPT2 TTIM TURNAROUND TIME",
                "DSIRRPT3 DTR DELIVERY TYPE RPT",
                "DSIRRPT3 RTR HOW RECEIVED RPT",
                "DSIRRPT4 CDD DISCREPANCY RPT",
                "DSIRRPT4 EXP EXPEDITED REPORT",
                "DSIRRPTA AHR GET AD HOC DATA",
                "DSIRRPTB AMTB AMOUNT BILLED",
                "DSIRRPTB FEEO FEES OUT RPT",
                "DSIRRPTB FEER FEES REC RPT",
                "DSIRRPTF FOIA YEAR END REPORT",
                "DSIRRPTR CRPT CHECK REPORTS",
                "DSIRRPTR GETRPT GET RPT DATA",
                "DSIRRPTR KCHK REPORT KILL CHK",
                "DSIRRPTR PRMS GET PARAMETERS",
                "DSIRRPTR STOP CANCEL REPORT",
                "DSIRRPTV FOIAV FOIA VALIDATION"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIROIU LSTIN GET LAST INSTALL" -> lstin(req, store);
            case "DSIRRPT1 BYCLRK RPT BY CLERK" -> byclrk(req, store);
            case "DSIRRPT1 RTYP REQUESTS BY TYPE" -> rtyp(req, store);
            case "DSIRRPT2 PDH PATIENT DISC HIST" -> pdh(req, store);
            case "DSIRRPT2 TTIM TURNAROUND TIME" -> tat(req, store);
            case "DSIRRPT3 DTR DELIVERY TYPE RPT" -> dtr(req, store);
            case "DSIRRPT3 RTR HOW RECEIVED RPT" -> rtr(req, store);
            case "DSIRRPT4 CDD DISCREPANCY RPT" -> cdd(req, store);
            case "DSIRRPT4 EXP EXPEDITED REPORT" -> exp(req, store);
            case "DSIRRPTA AHR GET AD HOC DATA" -> ahr(req, store);
            case "DSIRRPTB AMTB AMOUNT BILLED" -> amtb(req, store);
            case "DSIRRPTB FEEO FEES OUT RPT" -> feeo(req, store);
            case "DSIRRPTB FEER FEES REC RPT" -> feer(req, store);
            case "DSIRRPTF FOIA YEAR END REPORT" -> foia(req, store);
            case "DSIRRPTR CRPT CHECK REPORTS" -> crpt(req, store);
            case "DSIRRPTR GETRPT GET RPT DATA" -> getrpt(req, store);
            case "DSIRRPTR KCHK REPORT KILL CHK" -> kchk(req, store);
            case "DSIRRPTR PRMS GET PARAMETERS" -> prms(req, store);
            case "DSIRRPTR STOP CANCEL REPORT" -> stop(req, store);
            case "DSIRRPTV FOIAV FOIA VALIDATION" -> foiav(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse lstin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> iens = store.orderIens("DIC49");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Problems encountered checking version");
        }
        String bestDate = "";
        String bestVer = null;
        for (String ien : iens) {
            String ver = store.get("DIC49", ien, "0");
            if (ver == null) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(ver, "^", 3);
            String name = VistaGlobalStore.pieceOf(ver, "^", 2);
            if (dt != null && dt.compareTo(bestDate) > 0) {
                bestDate = dt;
                bestVer = name;
            }
        }
        if (bestVer == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String out = bestVer;
        if (bestVer.length() >= 5 && bestVer.charAt(4) == ' ') {
            out = VistaGlobalStore.pieceOf(bestVer, " ", 2);
        } else if (bestVer.length() >= 5 && bestVer.charAt(4) == '*') {
            out = VistaGlobalStore.pieceOf(bestVer, "*", 2) + "." + VistaGlobalStore.pieceOf(bestVer, "*", 3);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse byclrk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String status = req.arg(2);
        String divl = req.arg(3);
        String sched = req.arg(5);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing From Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                String clerk = VistaGlobalStore.pieceOf(rec, "^", 2);
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String ssn = VistaGlobalStore.pieceOf(rec, "^", 4);
                String typ = VistaGlobalStore.pieceOf(rec, "^", 5);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String dc = VistaGlobalStore.pieceOf(rec, "^", 7);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                if (status != null && !status.isEmpty() && !"ALL".equalsIgnoreCase(status) && !status.contains(VistaGlobalStore.pieceOf(rec, "^", 8))) {
                    continue;
                }
                out.add(div + "^" + clerk + "^" + pat + "^" + ssn + "^" + typ + "^" + dr + "^" + dc);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rtyp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String status = req.arg(2);
        String divl = req.arg(3);
        String typs = req.arg(4);
        String sched = req.arg(5);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing From Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                String typ = VistaGlobalStore.pieceOf(rec, "^", 5);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                String dc = VistaGlobalStore.pieceOf(rec, "^", 7);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                if (status != null && !status.isEmpty() && !"ALL".equalsIgnoreCase(status) && !status.contains(st)) {
                    continue;
                }
                if (typs != null && !typs.isEmpty() && !typs.contains(typ)) {
                    continue;
                }
                out.add(div + "^" + typ + "^" + st + "^" + dc + "^" + dr);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pdh(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String frdt = req.arg(1);
        String todt = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing From or To date!"));
        }
        if (pat == null || pat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Must provide patient pointer!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                if (!pat.equals(VistaGlobalStore.pieceOf(rec, "^", 3))) {
                    continue;
                }
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String reqor = VistaGlobalStore.pieceOf(rec, "^", 2);
                String reason = VistaGlobalStore.pieceOf(rec, "^", 9);
                String rtype = VistaGlobalStore.pieceOf(rec, "^", 5);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                out.add("$$REQUEST$$^" + ien + "^" + dr + "^" + reqor + "^" + reason + "^" + rtype + "^" + st);
                out.add("$$ENDOFDOCS$$");
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String clerk = VistaGlobalStore.pieceOf(rec, "^", 2);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String dc = VistaGlobalStore.pieceOf(rec, "^", 7);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                out.add(ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 3) + "^" + clerk + "^" + clerk
                        + "^0^0^0^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(dc)
                        + "^" + st + "^" + div + "^" + div + "^0^0^0^0");
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dtr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String del = VistaGlobalStore.pieceOf(rec, "^", 10);
                out.add("1^" + del);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rtr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String rcv = VistaGlobalStore.pieceOf(rec, "^", 11);
                out.add("1^" + rcv);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String clrk = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^FROM DATE IS A REQUIRED FIELD."));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String clerk = VistaGlobalStore.pieceOf(rec, "^", 2);
                if (clrk != null && !clrk.isEmpty() && !clrk.contains(clerk)) {
                    continue;
                }
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String dc = VistaGlobalStore.pieceOf(rec, "^", 7);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                String sd = VistaGlobalStore.pieceOf(rec, "^", 12);
                String due = VistaGlobalStore.pieceOf(rec, "^", 13);
                out.add(clerk + "^" + VistaGlobalStore.pieceOf(rec, "^", 3) + "^" + dr + "^" + dc + "^" + st + "^" + sd + "^" + due);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse exp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String div = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        out.add("0^0^0^0^0^0");
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String d = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (div != null && !div.isEmpty() && !"ALL".equalsIgnoreCase(div) && !div.contains(d)) {
                    continue;
                }
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String ssn = VistaGlobalStore.pieceOf(rec, "^", 4);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String de = VistaGlobalStore.pieceOf(rec, "^", 14);
                String da = VistaGlobalStore.pieceOf(rec, "^", 15);
                out.add(pat + "^" + ssn + "^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(de) + "^" + VistaGlobalStore.formatFmDate(da));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ahr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inarray = req.arg(0);
        String sched = req.arg(1);
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(req.arg(2))));
        }
        if (inarray == null || inarray.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No report parameters provided."));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec != null) {
                    out.add(ien + "^" + rec);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse amtb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String reqor = VistaGlobalStore.pieceOf(rec, "^", 2);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String be = VistaGlobalStore.pieceOf(rec, "^", 16);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                String amt = VistaGlobalStore.pieceOf(rec, "^", 17);
                out.add(ien + "^" + pat + "^" + reqor + "^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(be) + "^" + st + "^" + amt + "^" + div);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse feeo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String reqor = VistaGlobalStore.pieceOf(rec, "^", 2);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String be = VistaGlobalStore.pieceOf(rec, "^", 16);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                String bal = VistaGlobalStore.pieceOf(rec, "^", 18);
                out.add(ien + "^" + pat + "^" + reqor + "^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(be) + "^" + st + "^" + bal + "^" + div + "^" + div);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse feer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String divl = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String div = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (divl != null && !divl.isEmpty() && !"ALL".equalsIgnoreCase(divl) && !divl.contains(div)) {
                    continue;
                }
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String reqor = VistaGlobalStore.pieceOf(rec, "^", 2);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String be = VistaGlobalStore.pieceOf(rec, "^", 16);
                String st = VistaGlobalStore.pieceOf(rec, "^", 8);
                String pd = VistaGlobalStore.pieceOf(rec, "^", 19);
                String pa = VistaGlobalStore.pieceOf(rec, "^", 20);
                String wv = VistaGlobalStore.pieceOf(rec, "^", 21);
                String al = VistaGlobalStore.pieceOf(rec, "^", 22);
                out.add(ien + "^" + pat + "^" + reqor + "^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(be) + "^" + st + "^" + VistaGlobalStore.formatFmDate(pd) + "^" + pa + "^" + wv + "^" + al + "^" + div);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse foia(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String div = req.arg(2);
        String quick = req.arg(3);
        String sched = req.arg(4);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        if ("1".equals(quick) || "2".equals(quick)) {
            String stored = store.get("DSIR", "FOIA", "0");
            if (stored != null && !stored.isEmpty()) {
                out.add(stored);
            }
        }
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String d = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (div != null && !div.isEmpty() && !"ALL".equalsIgnoreCase(div) && !div.contains(d)) {
                    continue;
                }
                out.add("REQ" + ien + "^" + VistaGlobalStore.pieceOf(rec, "^", 8) + "^REQUEST " + ien);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse crpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^YOU MUST BE SIGNED IN TO MAKE THIS CALL"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String clerk = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (!duz.equals(clerk)) {
                    continue;
                }
                String rpt = VistaGlobalStore.pieceOf(rec, "^", 2);
                String st = VistaGlobalStore.pieceOf(rec, "^", 3);
                String sched = VistaGlobalStore.pieceOf(rec, "^", 4);
                String run = VistaGlobalStore.pieceOf(rec, "^", 5);
                String comp = VistaGlobalStore.pieceOf(rec, "^", 6);
                String kill = VistaGlobalStore.pieceOf(rec, "^", 7);
                String task = VistaGlobalStore.pieceOf(rec, "^", 8);
                out.add(ien + "^" + clerk + "^" + rpt + "^" + st + "^" + sched + "," + run + "^" + comp + "^" + kill + "^" + task);
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getrpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String stfm = req.arg(1);
        String recs = req.arg(2);
        if (ien == null || ien.isEmpty() || !store.exists("DSIR", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid report IEN requested"));
        }
        String status = store.piece("DSIR", ien, "0", 3);
        if (!"C".equals(status)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^The selected report is not completed."));
        }
        List<String> out = new ArrayList<>();
        int start = 0;
        try {
            start = Integer.parseInt(stfm == null || stfm.isEmpty() ? "0" : stfm);
        } catch (NumberFormatException e) {
            start = 0;
        }
        int limit = 0;
        try {
            limit = Integer.parseInt(recs == null || recs.isEmpty() ? "0" : recs);
        } catch (NumberFormatException e) {
            limit = 0;
        }
        int count = 0;
        int last = start;
        for (int i = start + 1; ; i++) {
            String line = store.get("DSIR", ien, "2," + i);
            if (line == null) {
                break;
            }
            out.add(line);
            last = i;
            count++;
            if (limit > 0 && count >= limit) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Nothing was returned for the selected report."));
        }
        if (limit > 0) {
            String next = store.get("DSIR", ien, "2," + (last + 1));
            out.add("***^" + (next != null ? String.valueOf(last) : "EOF"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse kchk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String chkdt = store.get("DSIR", "PARAM", "KILL CHECK DATE");
        String today = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
        if (chkdt != null && !chkdt.isEmpty() && chkdt.compareTo(today) >= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse prms(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty() || !store.exists("DSIR", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid report IEN requested"));
        }
        List<String> out = new ArrayList<>();
        for (int i = 1; ; i++) {
            String p = store.get("DSIR", ien, "1," + i);
            if (p == null) {
                break;
            }
            String val = VistaGlobalStore.pieceOf(p, "=", 2);
            if (val.contains("\"")) {
                val = VistaGlobalStore.pieceOf(val, "\"", 2);
            }
            out.add(val);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No parameters were returned for the selected report."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse stop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String wep = req.arg(1);
        if (ien == null || ien.isEmpty() || !store.exists("DSIR", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid report IEN requested.");
        }
        String status = store.piece("DSIR", ien, "0", 3);
        if ("C".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^REPORT HAS BEEN CANCELLED.");
        }
        if ("1".equals(wep)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^REPORT HAS BEEN CANCELLED.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^A REPORT CANCELLATION HAS BEEN SUBMITTED.");
    }

    private VistaRpc.RpcResponse foiav(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frdt = req.arg(0);
        String todt = req.arg(1);
        String div = req.arg(2);
        String sched = req.arg(3);
        if (frdt == null || frdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Missing Start Date!"));
        }
        if ("1".equals(sched)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^REPORT AFTER " + VistaGlobalStore.formatFmDate(todt)));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DSIR");
        if (iens != null) {
            for (String ien : iens) {
                String rec = store.get("DSIR", ien, "0");
                if (rec == null) {
                    continue;
                }
                String d = VistaGlobalStore.pieceOf(rec, "^", 1);
                if (div != null && !div.isEmpty() && !"ALL".equalsIgnoreCase(div) && !div.contains(d)) {
                    continue;
                }
                String pat = VistaGlobalStore.pieceOf(rec, "^", 3);
                String dr = VistaGlobalStore.pieceOf(rec, "^", 6);
                String dc = VistaGlobalStore.pieceOf(rec, "^", 7);
                out.add(ien + "^" + pat + "^" + VistaGlobalStore.formatFmDate(dr) + "^" + VistaGlobalStore.formatFmDate(dc)
                        + "^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0^0");
            }
        }
        if (out.isEmpty()) {
            out.add("0^NO RECORDS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}