package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S19RpcService implements VistaRpcService {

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
                "SD W/L PACKAGE(409.3)",
                "SD W/L PRIORITY(#409.3)",
                "SD W/L REQ BY(409.3)",
                "SD W/L RETRIVE DISPOSITION",
                "SD W/L RETRIVE HOSP LOC(#44)",
                "SD W/L RETRIVE MEDICAL REVIEW",
                "SD W/L TYPE(409.3)",
                "SDEC CLINLET",
                "SDEC CLINLETW",
                "SDEC CLINSTOP",
                "SDEC CONTACT MULTI-DISPLAY",
                "SDEC CPCANC",
                "SDEC CPSTAT",
                "SDEC ELIG RETURN",
                "SDEC EP DEMOGRAPHICS",
                "SDEC HLTHSUMM",
                "SDEC PWH",
                "SDEC RESLETRF",
                "SDEC RESLETRS",
                "SDEC SEARCHAV",
                "SDEC SETRBOOK",
                "SDEC WLOPEN",
                "SDECRMG RMG",
                "SDECRMGP PUTRMGUP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SD W/L PACKAGE(409.3)" -> wlPackage(req, store);
            case "SD W/L PRIORITY(#409.3)" -> wlPriority(req, store);
            case "SD W/L REQ BY(409.3)" -> wlReqBy(req, store);
            case "SD W/L RETRIVE DISPOSITION" -> wlDisposition(req, store);
            case "SD W/L RETRIVE HOSP LOC(#44)" -> wlHospLoc(req, store);
            case "SD W/L RETRIVE MEDICAL REVIEW" -> wlMedicalReview(req, store);
            case "SD W/L TYPE(409.3)" -> wlType(req, store);
            case "SDEC CLINLET" -> clinlet(req, store);
            case "SDEC CLINLETW" -> clinletw(req, store);
            case "SDEC CLINSTOP" -> clinstop(req, store);
            case "SDEC CONTACT MULTI-DISPLAY" -> contactMultiDisplay(req, store);
            case "SDEC CPCANC" -> cpCanc(req, store);
            case "SDEC CPSTAT" -> cpStat(req, store);
            case "SDEC ELIG RETURN" -> eligReturn(req, store);
            case "SDEC EP DEMOGRAPHICS" -> epDemographics(req, store);
            case "SDEC HLTHSUMM" -> hlthSumm(req, store);
            case "SDEC PWH" -> pwh(req, store);
            case "SDEC RESLETRF" -> resLetRf(req, store);
            case "SDEC RESLETRS" -> resLetRs(req, store);
            case "SDEC SEARCHAV" -> searchAv(req, store);
            case "SDEC SETRBOOK" -> setRbook(req, store);
            case "SDEC WLOPEN" -> wlOpen(req, store);
            case "SDECRMG RMG" -> rmg(req, store);
            case "SDECRMGP PUTRMGUP" -> putRmgUp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ---- Wait List RPCs (SDWLRP3 / SDWLRP1 / SDWLRP2) ----

    private VistaRpc.RpcResponse wlPackage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            String name = store.get("DIC49", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlPriority(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            String name = store.get("DIC49", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlReqBy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            String name = store.get("DIC49", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlDisposition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String b = store.get("SD40961", ien, "B");
            if (b == null || !b.contains(dfn)) {
                continue;
            }
            String date = store.piece("SD40961", ien, "0", 19);
            String by = store.piece("SD40961", ien, "0", 20);
            String disp = store.piece("SD40961", ien, "0", 21);
            lines.add(date + "^" + by + "^" + disp);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlHospLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String name = store.piece("SC", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (name.length() >= 2 && name.substring(0, 2).equalsIgnoreCase("ZZ")) {
                continue;
            }
            lines.add(ien + "^" + name);
            if (lines.size() >= 500) {
                break;
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlMedicalReview(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String b = store.get("SD40961", ien, "B");
            if (b == null || !b.contains(dfn)) {
                continue;
            }
            String origDate = store.piece("SD40961", ien, "0", 2);
            String inst = store.piece("SD40961", ien, "0", 3);
            String clinic = store.piece("SD40961", ien, "0", 4);
            String wlType = store.piece("SD40961", ien, "0", 5);
            String team = store.piece("SD40961", ien, "0", 6);
            lines.add(origDate + "^" + inst + "^" + clinic + "^" + wlType + "^" + team);
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wlType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC49")) {
            String name = store.get("DIC49", ien, "0");
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- SDEC RPCs ----

    private VistaRpc.RpcResponse clinlet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clst = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        if (clst.isEmpty() || beg.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String appt = store.piece("SD40961", ien, "0", 1);
            if (appt.isEmpty() || appt.compareTo(beg) < 0 || appt.compareTo(end) > 0) {
                continue;
            }
            String clinic = store.piece("SD40961", ien, "0", 2);
            if (!clst.contains(clinic)) {
                continue;
            }
            lines.add(ien + "^" + appt + "^" + clinic);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clinletw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clst = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        if (clst.isEmpty() || beg.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String appt = store.piece("SD40961", ien, "0", 1);
            if (appt.isEmpty() || appt.compareTo(beg) < 0 || appt.compareTo(end) > 0) {
                continue;
            }
            String clinic = store.piece("SD40961", ien, "0", 2);
            if (!clst.contains(clinic)) {
                continue;
            }
            String walkin = store.piece("SD40961", ien, "0", 3);
            if (!"1".equals(walkin)) {
                continue;
            }
            lines.add(ien + "^" + appt + "^" + clinic);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clinstop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("DIC42")) {
            String name = store.piece("DIC42", ien, "0", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse contactMultiDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cien = req.arg(0);
        if (cien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        StringBuilder sb = new StringBuilder();
        for (String sub : store.orderIens("SD40961")) {
            String rec2 = store.get("SD40961", cien, sub);
            if (rec2 == null || rec2.isEmpty()) {
                continue;
            }
            String endt = store.piece("SD40961", cien, sub, 1);
            String entun = VistaGlobalStore.pieceOf(rec2, "^", 5);
            String entu = "";
            if (!entun.isEmpty()) {
                try {
                    int n = Integer.parseInt(entun);
                    if (n > 0) {
                        entu = store.piece("VA200", entun, "0", 1);
                    }
                } catch (NumberFormatException ignored) {
                    entu = "";
                }
            }
            sb.append("^").append(rec2).append("^").append(entu).append("^").append(endt).append(";");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse cpCanc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tsk = req.arg(0);
        if (tsk.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^"));
        }
        String status = store.get("XTV898951", tsk, "0");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + VistaGlobalStore.pieceOf(status, "^", 1)));
    }

    private VistaRpc.RpcResponse cpStat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tsk = req.arg(0);
        if (tsk.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^"));
        }
        String status = store.get("XTV898951", tsk, "0");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + VistaGlobalStore.pieceOf(status, "^", 1)));
    }

    private VistaRpc.RpcResponse eligReturn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptien = req.arg(0);
        String clien = req.arg(1);
        String adt = req.arg(2);
        if (ptien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ecode = "";
        if (!clien.isEmpty() && !adt.isEmpty()) {
            String hlapiens = store.get("SC", clien, "S");
            if (hlapiens != null && !hlapiens.isEmpty()) {
                ecode = VistaGlobalStore.pieceOf(hlapiens, "^", 10);
            }
        }
        if (ecode.isEmpty()) {
            ecode = store.piece("DPT", ptien, ".36", 1);
        }
        if (ecode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String nm1 = store.piece("DIC49", ecode, "0", 1);
        if (nm1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String mecn1 = store.piece("DIC49", ecode, "0", 9);
        if (mecn1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String nm3 = store.piece("DIC49", mecn1, "0", 1);
        if (nm3.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String vet2 = store.piece("DIC49", mecn1, "0", 5);
        String vet3 = "";
        if ("N".equals(vet2)) {
            vet3 = "NON-VETERAN";
        } else if ("Y".equals(vet2)) {
            vet3 = "VETERAN";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ":" + ecode + "^" + nm1 + "^" + nm3 + "^" + vet3);
    }

    private VistaRpc.RpcResponse epDemographics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String adt = req.arg(1);
        if (dfn.isEmpty() || adt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.piece("DPT", dfn, "0", 1);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^The detail for the selected record is no longer available in VistA. "
                            + "Select the more recent record for Expanded Entry.");
        }
        String ssn = store.piece("DPT", dfn, "0", 9);
        String dob = store.piece("DPT", dfn, "0", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                name + "^" + ssn + "^" + dob + "^" + adt);
    }

    private VistaRpc.RpcResponse hlthSumm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String name = store.piece("DPT", dfn, "0", 1);
        if (!name.isEmpty()) {
            lines.add("Patient: " + name);
        }
        String dob = store.piece("DPT", dfn, "0", 3);
        if (!dob.isEmpty()) {
            lines.add("DOB: " + VistaGlobalStore.formatFmDate(dob));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse pwh(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("TIU8925")) {
            String name = store.piece("TIU8925", ien, "0", 1);
            if (name.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resLetRf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String res = req.arg(0);
        String lt = req.arg(1);
        if (res.isEmpty() || lt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String text = store.get("SD40961", res, lt);
        if (text != null && !text.isEmpty()) {
            lines.add(text);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resLetRs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String list = req.arg(0);
        String ltr = req.arg(1);
        String nos = req.arg(2);
        String can = req.arg(3);
        if (list.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            if (!list.contains(ien)) {
                continue;
            }
            String name = store.piece("SD40961", ien, "0", 1);
            String letter = store.piece("SD40961", ien, "0", 2);
            String noshow = store.piece("SD40961", ien, "0", 3);
            String cancel = store.piece("SD40961", ien, "0", 4);
            if (!ltr.isEmpty() && !ltr.equals(letter)) {
                continue;
            }
            if (!nos.isEmpty() && !nos.equals(noshow)) {
                continue;
            }
            if (!can.isEmpty() && !can.equals(cancel)) {
                continue;
            }
            lines.add(ien + "^" + name + "^" + letter);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse searchAv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String res = req.arg(0);
        String strt = req.arg(1);
        String end = req.arg(2);
        String types = req.arg(3);
        if (res.isEmpty() || strt.isEmpty() || end.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            String resource = store.piece("SD40961", ien, "0", 1);
            if (!res.contains(resource)) {
                continue;
            }
            String start = store.piece("SD40961", ien, "0", 2);
            if (start.isEmpty() || start.compareTo(strt) < 0 || start.compareTo(end) > 0) {
                continue;
            }
            String type = store.piece("SD40961", ien, "0", 3);
            if (!types.isEmpty() && !types.contains(type)) {
                continue;
            }
            lines.add(ien + "^" + resource + "^" + start + "^" + type);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse setRbook(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String appt = req.arg(0);
        String date = req.arg(1);
        if (appt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid appointment"));
        }
        if (!store.exists("SD40961", appt)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Appointment not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^" + date));
    }

    private VistaRpc.RpcResponse wlOpen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wlapp = req.arg(0);
        String wlien = req.arg(1);
        String wlddt = req.arg(2);
        if (wlien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid wait list IEN"));
        }
        if (!store.exists("SD40961", wlien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Wait list entry not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^" + wlapp + "^" + wlien + "^" + wlddt));
    }

    private VistaRpc.RpcResponse rmg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String maxrec = req.arg(0);
        String lastsub = req.arg(1);
        String filter = req.arg(2);
        String sort = req.arg(3);
        String mgiens = req.arg(4);
        int max = 9999999;
        if (!maxrec.isEmpty()) {
            try {
                int n = Integer.parseInt(maxrec);
                if (n > 0) {
                    max = n;
                }
            } catch (NumberFormatException ignored) {
                max = 9999999;
            }
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD40961")) {
            if (lines.size() >= max) {
                break;
            }
            if (!lastsub.isEmpty() && ien.compareTo(lastsub) <= 0) {
                continue;
            }
            String type = store.piece("SD40961", ien, "0", 1);
            String key = store.piece("SD40961", ien, "0", 2);
            if (!filter.isEmpty() && !filter.contains(key)) {
                continue;
            }
            lines.add(type + "^" + ien + "^" + key);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse putRmgUp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String filter = req.arg(1);
        if (user.isEmpty()) {
            user = req.duz();
        }
        if (user.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid user ID"));
        }
        if (!store.exists("VA200", user)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid user ID " + user));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^" + user + "^" + filter));
    }
}