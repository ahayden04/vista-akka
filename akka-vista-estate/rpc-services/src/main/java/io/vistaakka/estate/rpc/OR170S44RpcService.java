package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S44RpcService implements VistaRpcService {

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
                "ORWDLR32 IMMED COLLECT",
                "ORWDLR32 LAB COLL TIME",
                "ORWDLR32 LOAD",
                "ORWDLR32 MAXDAYS",
                "ORWDLR32 ONE SAMPLE",
                "ORWDLR32 ONE SPECIMEN",
                "ORWDLR32 STOP",
                "ORWDLR33 FUTURE LAB COLLECTS",
                "ORWDLR33 LASTTIME",
                "ORWDLR33 LC TO WC",
                "ORWDPS4 CPINFO",
                "ORWDPS4 CPLST",
                "ORWDPS4 IPOD4OP",
                "ORWDPS4 ISUDIV",
                "ORWDPS4 UPDTDG",
                "ORWDRA32 APPROVAL",
                "ORWDRA32 DEF",
                "ORWDRA32 IMTYPSEL",
                "ORWDRA32 ISOLATN",
                "ORWDRA32 LOCTYPE",
                "ORWDRA32 PROCMSG",
                "ORWDRA32 RADLONG",
                "ORWDRA32 RADSRC",
                "ORWDRA32 RAORDITM");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWDLR32 IMMED COLLECT" -> immedCollect(req, store);
            case "ORWDLR32 LAB COLL TIME" -> labCollTime(req, store);
            case "ORWDLR32 LOAD" -> load(req, store);
            case "ORWDLR32 MAXDAYS" -> maxDays(req, store);
            case "ORWDLR32 ONE SAMPLE" -> oneSample(req, store);
            case "ORWDLR32 ONE SPECIMEN" -> oneSpecimen(req, store);
            case "ORWDLR32 STOP" -> stop(req, store);
            case "ORWDLR33 FUTURE LAB COLLECTS" -> futureLabCollects(req, store);
            case "ORWDLR33 LASTTIME" -> lastTime(req, store);
            case "ORWDLR33 LC TO WC" -> lcToWc(req, store);
            case "ORWDPS4 CPINFO" -> cpInfo(req, store);
            case "ORWDPS4 CPLST" -> cpLst(req, store);
            case "ORWDPS4 IPOD4OP" -> ipod4op(req, store);
            case "ORWDPS4 ISUDIV" -> isuDiv(req, store);
            case "ORWDPS4 UPDTDG" -> updtdg(req, store);
            case "ORWDRA32 APPROVAL" -> approval(req, store);
            case "ORWDRA32 DEF" -> def(req, store);
            case "ORWDRA32 IMTYPSEL" -> imtypSel(req, store);
            case "ORWDRA32 ISOLATN" -> isolatn(req, store);
            case "ORWDRA32 LOCTYPE" -> locType(req, store);
            case "ORWDRA32 PROCMSG" -> procMsg(req, store);
            case "ORWDRA32 RADLONG" -> radLong(req, store);
            case "ORWDRA32 RADSRC" -> radSrc(req, store);
            case "ORWDRA32 RAORDITM" -> raOrdItm(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse immedCollect(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String div = req.duz();
        if (div != null && !div.isEmpty()) {
            String txt = store.get("DIC4", div, "0");
            if (txt != null && !txt.isEmpty()) {
                lines.add("Immediate collect times for division " + VistaGlobalStore.pieceOf(txt, "^", 1));
            }
        }
        if (lines.isEmpty()) {
            lines.add("Immediate collect times not available.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse labCollTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        String loc = req.arg(1);
        if (date == null || date.isEmpty() || loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String time = VistaGlobalStore.pieceOf(date, ".", 2);
        if (time.isEmpty()) {
            time = "0000";
        }
        while (time.length() < 4) {
            time = time + "0";
        }
        String collTimes = store.get("XTV898951", "LR PHLEBOTOMY COLLECTION", "0");
        boolean routine = false;
        if (collTimes != null && !collTimes.isEmpty()) {
            String[] parts = collTimes.split("\\^");
            for (String p : parts) {
                if (p.equals(time)) {
                    routine = true;
                    break;
                }
            }
        }
        if (!routine) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String excepted = store.get("SC", loc, "LR EXCEPTED LOCATIONS");
        if (excepted != null && !excepted.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse load(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String testId = req.arg(0);
        if (testId == null || testId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node0 = store.get("ORD10143", testId, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String testName = VistaGlobalStore.pieceOf(node0, "^", 1);
        String labId = VistaGlobalStore.pieceOf(node0, "^", 2);
        lines.add("~Test Name");
        lines.add("d" + testName);
        lines.add("~Item ID");
        lines.add("d" + VistaGlobalStore.pieceOf(labId, ";", 1));
        String labIen = VistaGlobalStore.pieceOf(labId, ";", 1);
        if (!labIen.isEmpty()) {
            String lab0 = store.get("LAB60", labIen, "0");
            if (lab0 != null && !lab0.isEmpty()) {
                lines.add("~Specimen");
                lines.add("d" + VistaGlobalStore.pieceOf(lab0, "^", 4));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse maxDays(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String sched = req.arg(1);
        String maxDays = store.get("XTV898951", "LR MAX DAYS CONTINUOUS", "0");
        int tmp1 = 0;
        if (maxDays != null && !maxDays.isEmpty()) {
            try {
                tmp1 = Integer.parseInt(VistaGlobalStore.pieceOf(maxDays, "^", 1).trim());
            } catch (NumberFormatException e) {
                tmp1 = 0;
            }
        }
        if (tmp1 == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        int tmp2 = 0;
        if (sched != null && !sched.isEmpty()) {
            try {
                tmp2 = Integer.parseInt(sched.trim());
            } catch (NumberFormatException e) {
                tmp2 = 0;
            }
        }
        int result;
        if (tmp1 == 0 && tmp2 > 0) {
            result = tmp2;
        } else if (tmp2 == 0 && tmp1 > 0) {
            result = tmp1;
        } else if (tmp1 > tmp2) {
            result = tmp2;
        } else if (tmp2 > tmp1) {
            result = tmp1;
        } else if (tmp1 == tmp2) {
            result = tmp1;
        } else {
            result = 0;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(result));
    }

    private VistaRpc.RpcResponse oneSample(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node0 = store.get("LAB62", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        lines.add("~CollSamp");
        String sampName = VistaGlobalStore.pieceOf(node0, "^", 1);
        String specPtr = VistaGlobalStore.pieceOf(node0, "^", 2);
        String tubeTop = VistaGlobalStore.pieceOf(node0, "^", 3);
        String labCollect = VistaGlobalStore.pieceOf(node0, "^", 7);
        StringBuilder sb = new StringBuilder();
        sb.append("i1").append('^').append(ien).append('^').append(sampName).append('^')
                .append(specPtr).append('^').append(tubeTop).append("^^^").append(labCollect);
        String specName = "";
        if (!specPtr.isEmpty()) {
            String spec0 = store.get("LAB61", specPtr, "0");
            if (spec0 != null && !spec0.isEmpty()) {
                specName = VistaGlobalStore.pieceOf(spec0, "^", 1);
            }
        }
        sb.append('^').append(specName);
        lines.add(sb.toString());
        lines.add("~Specimens");
        if (!specPtr.isEmpty()) {
            lines.add(specPtr + "^" + specName);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse oneSpecimen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node0 = store.get("LAB61", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ien + "^" + VistaGlobalStore.pieceOf(node0, "^", 1));
    }

    private VistaRpc.RpcResponse stop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x2 = req.arg(0);
        int days = 0;
        if (x2 != null && !x2.isEmpty()) {
            try {
                days = Integer.parseInt(x2.trim());
            } catch (NumberFormatException e) {
                days = 0;
            }
        }
        java.time.LocalDate today = java.time.LocalDate.now();
        java.time.LocalDate stopDate = today.plusDays(days);
        String fm = String.format("%07d", java.time.temporal.ChronoUnit.DAYS.between(
                java.time.LocalDate.of(1840, 12, 31), stopDate));
        return VistaRpc.RpcResponse.single(req.rpcName(), fm);
    }

    private VistaRpc.RpcResponse futureLabCollects(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String div = req.arg(1);
        String val = store.get("XTV898951", "LR LAB COLLECT FUTURE", "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String num = VistaGlobalStore.pieceOf(val, "^", 1);
        if (num.isEmpty()) {
            num = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), num);
    }

    private VistaRpc.RpcResponse lastTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String collType = store.get("ORD10141", "OR GTX COLLECTION TYPE", "0");
        String startTime = store.get("ORD10141", "OR GTX START DATE/TIME", "0");
        String ct = collType == null ? "" : VistaGlobalStore.pieceOf(collType, "^", 1);
        String st = startTime == null ? "" : VistaGlobalStore.pieceOf(startTime, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), ct + "^" + st);
    }

    private VistaRpc.RpcResponse lcToWc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String txt = store.get("XTV898951", "ORWLR LC CHANGED TO WC", "0");
        if (txt == null || txt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(txt, "^", 1));
    }

    private VistaRpc.RpcResponse cpInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        if (info == null || info.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse cpLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifns = req.arg(0);
        if (ifns == null || ifns.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String[] parts = ifns.split(",");
        for (String p : parts) {
            String ifn = VistaGlobalStore.pieceOf(p, ";", 1);
            if (ifn.isEmpty()) {
                continue;
            }
            String node0 = store.get("OR100", ifn, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String pkg = VistaGlobalStore.pieceOf(node0, "^", 14);
            if (!pkg.isEmpty()) {
                lines.add(ifn + ";" + VistaGlobalStore.pieceOf(p, ";", 2));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ipod4op(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get("OR100", id, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String adg = VistaGlobalStore.pieceOf(node0, "^", 11);
        String aptcls = VistaGlobalStore.pieceOf(node0, "^", 12);
        String apkg = VistaGlobalStore.pieceOf(node0, "^", 14);
        String rxDg = store.get("ORD10098", "O RX", "0");
        String ipPkg = store.get("DIC4", "INPATIENT MEDICATIONS", "0");
        boolean match = "I".equals(aptcls)
                && rxDg != null && !rxDg.isEmpty() && adg.equals(VistaGlobalStore.pieceOf(rxDg, "^", 1))
                && ipPkg != null && !ipPkg.isEmpty() && apkg.equals(VistaGlobalStore.pieceOf(ipPkg, "^", 1));
        return VistaRpc.RpcResponse.single(req.rpcName(), match ? "1" : "0");
    }

    private VistaRpc.RpcResponse isuDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String oi = store.get("OR100", ifn, ".1");
        if (oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String oiIen = VistaGlobalStore.pieceOf(oi, "^", 1);
        if (oiIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ivm = store.get("ORD10143", oiIen, "9");
        boolean hasIvm = ivm != null && !ivm.isEmpty();
        return VistaRpc.RpcResponse.single(req.rpcName(), hasIvm ? "1" : "0");
    }

    private VistaRpc.RpcResponse updtdg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node0 = store.get("OR100", id, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String udDg = store.get("ORD10098", "UD RX", "0");
        String udDgIen = udDg == null ? "" : VistaGlobalStore.pieceOf(udDg, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + udDgIen);
    }

    private VistaRpc.RpcResponse approval(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("VA200");
        for (String ien : iens) {
            String ra = store.get("VA200", ien, "RA");
            if (ra == null || ra.isEmpty()) {
                continue;
            }
            String name = store.get("VA200", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse def(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("~ShortList");
        lines.add("~Common Procedures");
        lines.add("~Modifiers");
        lines.add("~Urgencies");
        lines.add("~Transport");
        lines.add("~Category");
        lines.add("~Submit to");
        lines.add("~Last 7 Days");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse imtypSel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("RA792");
        for (String ien : iens) {
            String node0 = store.get("RA792", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String mnem = VistaGlobalStore.pieceOf(node0, "^", 3);
            String dgrp = store.get("ORD10098", mnem, "0");
            String dgrpIen = dgrp == null ? "" : VistaGlobalStore.pieceOf(dgrp, "^", 1);
            lines.add(ien + "^" + name + "^" + mnem + "^" + dgrpIen);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse isolatn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dpt = store.get("DPT", dfn, "0");
        if (dpt == null || dpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse locType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        String node0 = store.get("SC", loc, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(node0, "^", 3));
    }

    private VistaRpc.RpcResponse procMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String msg = store.get("ORD10143", ien, "8");
        if (msg != null && !msg.isEmpty()) {
            lines.add(msg);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radLong(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imgTyp = req.arg(0);
        String xref = "S." + (imgTyp == null ? "" : imgTyp);
        int max = 100;
        int cnt = 0;
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            if (cnt > max) {
                break;
            }
            String ra = store.get("ORD10143", ien, "RA");
            if (ra != null && !ra.isEmpty()) {
                cnt++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), cnt > max ? "1" : "0");
    }

    private VistaRpc.RpcResponse radSrc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String srcType = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("DIC34");
        for (String ien : iens) {
            String node0 = store.get("DIC34", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (srcType != null && !srcType.isEmpty() && !srcType.equals(type)) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(node0, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse raOrdItm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String imgTyp = req.arg(2);
        String xref = "S." + (imgTyp == null ? "" : imgTyp);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        int cnt = 0;
        int max = 100;
        for (String ien : iens) {
            if (cnt >= max) {
                break;
            }
            String node0 = store.get("ORD10143", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 2);
            String desc = VistaGlobalStore.pieceOf(node0, "^", 4);
            if (from != null && !from.isEmpty() && name.compareTo(from) < 0) {
                continue;
            }
            lines.add(ien + "^" + name + " <" + desc + ">^" + desc + "^");
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}