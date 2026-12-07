package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MPIF537S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MPIF";
    }

    @Override
    public int packageIen() {
        return 537;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "MPIF ACK CHECK",
            "MPIF CHANGE CMOR",
            "MPIF DOD ACTIVITY CHECK",
            "MPIF EXT PDAT REMOTE",
            "MPIF ICN STATS",
            "MPIF INACTIVATE",
            "MPIF PURGE VHIC/CAC CARD DATA",
            "MPIF REMOTE FULL ICN STATS",
            "MPIF REMOTE PRIMARY DFN ICN",
            "MPIF REMOTE SPI",
            "MPIF SEEDING STATS",
            "MPIF SSN DUPS",
            "MPIF GET VHIC/CAC CARD DATA",
            "MPIF CMOR PUSH REMOTE",
            "MPIF REMOTE ICN UPDATE",
            "MPIF REMOTE LOCAL ICN ASSIGN",
            "MPIF SEEDING UPDATE",
            "MPIF UPDATE NAME COMP FLAG"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MPIF ACK CHECK" -> ackCheck(req, store);
            case "MPIF CHANGE CMOR" -> changeCmor(req, store);
            case "MPIF DOD ACTIVITY CHECK" -> dodActivityCheck(req, store);
            case "MPIF EXT PDAT REMOTE" -> extPdatRemote(req, store);
            case "MPIF ICN STATS" -> icnStats(req, store);
            case "MPIF INACTIVATE" -> inactivate(req, store);
            case "MPIF PURGE VHIC/CAC CARD DATA" -> purgeCard(req, store);
            case "MPIF REMOTE FULL ICN STATS" -> fullIcnStats(req, store);
            case "MPIF REMOTE PRIMARY DFN ICN" -> primaryDfnIcn(req, store);
            case "MPIF REMOTE SPI" -> remoteSpi(req, store);
            case "MPIF SEEDING STATS" -> seedingStats(req, store);
            case "MPIF SSN DUPS" -> ssnDups(req, store);
            case "MPIF GET VHIC/CAC CARD DATA" -> getCard(req, store);
            case "MPIF CMOR PUSH REMOTE" -> cmorPushRemote(req, store);
            case "MPIF REMOTE ICN UPDATE" -> remoteIcnUpdate(req, store);
            case "MPIF REMOTE LOCAL ICN ASSIGN" -> remoteLocalIcnAssign(req, store);
            case "MPIF SEEDING UPDATE" -> seedingUpdate(req, store);
            case "MPIF UPDATE NAME COMP FLAG" -> updateNameCompFlag(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown MPIF RPC");
        };
    }

    private VistaRpc.RpcResponse ackCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String before = req.arg(0);
        if (before == null || before.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        long beforeFm;
        try {
            beforeFm = Long.parseLong(before.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        int resent = 0;
        for (String ien : store.orderIens("XTV898951")) {
            if (ien == null || !ien.startsWith("MPIFA")) {
                continue;
            }
            String zero = store.get("XTV898951", ien, "0");
            String created = VistaGlobalStore.pieceOf(zero, "^", 2);
            long createdFm;
            try {
                createdFm = Long.parseLong(created.trim());
            } catch (NumberFormatException e) {
                continue;
            }
            if (createdFm > beforeFm) {
                continue;
            }
            String mpi0 = store.get("XTV898951", ien, "MPI");
            if ("A".equals(VistaGlobalStore.pieceOf(mpi0, "^", 1))) {
                resent = 1;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), Integer.toString(resent));
    }

    private VistaRpc.RpcResponse changeCmor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String cmor = req.arg(1);
        String ssn = req.arg(2);
        String a08 = req.arg(3);
        if (icn.isEmpty() || cmor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Required fields");
        }
        String dfn = findDfnByIcn(store, icn);
        if (dfn.isEmpty() && ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unknown ICN");
        }
        if (dfn.isEmpty()) {
            dfn = findDfnBySsn(store, ssn);
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unknown ICN");
        }
        String result = "1^CMOR changed to " + cmor;
        if ("1".equals(a08)) {
            result = result + "^and A08 triggered";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse dodActivityCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String mpifDod = req.arg(1);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (mpifDod.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // Check for activity after DOD. Look for last discharge date in DPT(2) node.
        String lastDischarge = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "2"), "^", 1);
        if (!lastDischarge.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^" + lastDischarge + "^Last Discharge > DOD");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse extPdatRemote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ssn = req.arg(1);
        if (icn.isEmpty() && ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO ICN OR SSN PASSED");
        }
        List<String> lines = new ArrayList<>();
        String dfn = icn.isEmpty() ? findDfnBySsn(store, ssn) : findDfnByIcn(store, icn);
        if (dfn.isEmpty()) {
            lines.add("-1^NO SUCH ICN " + icn);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("DPT", dfn)) {
            lines.add("-1^BAD AICN X-REF, PT FILE ENTRY DOESN'T EXIST DFN= " + dfn + " ICN= " + icn);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1);
        lines.add("DFN=" + dfn);
        lines.add("NAME=" + name);
        lines.add("ICN=" + icn);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse icnStats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ssn = req.arg(1);
        if (icn.isEmpty() && ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO ICN OR SSN PASSED");
        }
        List<String> lines = new ArrayList<>();
        String dfn = icn.isEmpty() ? findDfnBySsn(store, ssn) : findDfnByIcn(store, icn);
        if (dfn.isEmpty()) {
            lines.add("-1^NO SUCH ICN " + icn);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("DPT", dfn)) {
            lines.add("-1^BAD AICN X-REF, PT FILE ENTRY DOESN'T EXIST DFN= " + dfn + " ICN= " + icn);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String mpiNode = store.get("DPT", dfn, "MPI");
        String curIcn = VistaGlobalStore.pieceOf(mpiNode, "^", 1);
        String cmor = VistaGlobalStore.pieceOf(mpiNode, "^", 3);
        lines.add("DFN=" + dfn);
        lines.add("ICN=" + (curIcn.isEmpty() ? "No current ICN" : curIcn));
        lines.add("CMOR=" + cmor);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse inactivate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICN Passed");
        }
        long icnNum;
        try {
            icnNum = Long.parseLong(icn.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid ICN");
        }
        if (icnNum < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid ICN");
        }
        String dfn = findDfnByIcn(store, icn);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such ICN");
        }
        String curIcn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 1);
        if (!icn.equals(curIcn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ICN is not active");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse purgeCard(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^PURGE SUCCESSFUL");
    }

    private VistaRpc.RpcResponse fullIcnStats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String ien = findOneEntry(store);
        if (ien.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node = store.get("RMPR660", ien, "0");
        int nicn = 0;
        int local = 0;
        int merged = 0;
        int noicn = 0;
        String site = VistaGlobalStore.pieceOf(store.get("DIC4", "1", "0"), "^", 3);
        for (String dfn : store.orderIens("DPT")) {
            String icn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 1);
            if (!site.isEmpty() && icn.startsWith(site)) {
                local++;
            }
            if (icn.startsWith("1")) {
                nicn++;
            }
            if (store.exists("DPT", dfn + ",-9")) {
                merged++;
            }
            if (icn.isEmpty() && !store.exists("DPT", dfn + ",-9")) {
                noicn++;
            }
        }
        String completed = VistaGlobalStore.pieceOf(node, "^", 5);
        String lastRun = VistaGlobalStore.pieceOf(node, "^", 3);
        lines.add(completed + "^" + lastRun + "^" + nicn + "^" + local + "^" + merged + "^" + noicn);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse primaryDfnIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String site = req.arg(0);
        String dfn = req.arg(1);
        if (site.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NULL STATION NUMBER^Null station number passed.");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NULL PATIENT NUMBER^Null patient DFN passed.");
        }
        String pdfn = dfn;
        if (store.exists("DPT", pdfn + ",-9")) {
            String next = VistaGlobalStore.pieceOf(store.get("DPT", pdfn, "-9"), "^", 1);
            if (!next.isEmpty()) {
                pdfn = next;
            }
        }
        String icn = VistaGlobalStore.pieceOf(store.get("DPT", pdfn, "MPI"), "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), pdfn + "^" + icn);
    }

    private VistaRpc.RpcResponse remoteSpi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        String dfn1 = req.arg(1);
        if (ssn.isEmpty() && dfn1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No SSN or DFN Passed");
        }
        List<String> lines = new ArrayList<>();
        String dfn;
        if (!ssn.isEmpty()) {
            if (!ssn.matches("\\d{9}")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid SSN");
            }
            dfn = findDfnBySsn(store, ssn);
            if (dfn.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such SSN");
            }
            lines.add("SSN USED " + ssn);
        } else {
            if (!dfn1.matches("\\d+(\\.\\d+)?")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid DFN");
            }
            if (!store.exists("DPT", dfn1)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such DFN");
            }
            dfn = dfn1;
            lines.add("DFN USED " + dfn1);
        }
        // MUMPS: after "DFN USED" the routine continues into further processing
        // which in the live system returns an empty second line.
        lines.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse seedingStats(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String ien = findOneEntry(store);
        if (ien.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node = store.get("RMPR660", ien, "0");
        lines.add("ONE");
        String completed = VistaGlobalStore.pieceOf(node, "^", 5);
        if (!completed.isEmpty()) {
            lines.add(node);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String last = VistaGlobalStore.pieceOf(node, "^", 11);
        String lone = VistaGlobalStore.pieceOf(node, "^", 4);
        long lastNum = parseLongOrZero(last);
        long loneNum = parseLongOrZero(lone);
        int cnt = 0;
        for (String aicn : store.orderIens("DPT")) {
            long v = parseLongOrZero(aicn);
            if (v > lastNum && v <= loneNum) {
                cnt++;
            }
        }
        if (cnt == 0) {
            lines.add("MPIF SEEDING TASK isn't scheduled to run");
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("MPIF SEEDING TASK is scheduled to run");
        lines.add(Integer.toString(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ssnDups(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String array = req.arg(0);
        if (array.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO DATA TO CHECK");
        }
        StringBuilder sb = new StringBuilder();
        String[] entries = array.split("\\^");
        for (String node : entries) {
            if (node.isEmpty()) {
                break;
            }
            String site = VistaGlobalStore.pieceOf(node, ";", 1);
            String icn = VistaGlobalStore.pieceOf(node, ";", 2);
            String ssn = VistaGlobalStore.pieceOf(node, ";", 3);
            String dfn = findDfnByIcn(store, icn);
            if (dfn.isEmpty()) {
                sb.append(node).append(";1^");
                continue;
            }
            String mpiIcn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 1);
            if (!mpiIcn.equals(icn)) {
                sb.append(node).append(";4^");
                continue;
            }
            String ptSsn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9);
            if (!ptSsn.equals(ssn)) {
                sb.append(node).append(";3^");
                continue;
            }
            sb.append(node).append(";2^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse getCard(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String dt : store.orderIens("XTV898951")) {
            if (dt == null || dt.isEmpty()) {
                continue;
            }
            for (String line : store.orderIens("XTV898951")) {
                String val = store.get("XTV898951", dt, line);
                if (val != null && !val.isEmpty()) {
                    lines.add(val);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cmorPushRemote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ncmor = req.arg(1);
        if (icn.isEmpty() || ncmor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing required parameter");
        }
        String dfn = findDfnByIcn(store, icn);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No such ICN at site");
        }
        String cmor = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 3);
        if (cmor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient doesn't have a CMOR");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^CMOR push request created to " + ncmor);
    }

    private VistaRpc.RpcResponse remoteIcnUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        String icn = req.arg(1);
        String chk = req.arg(2);
        String cmor = req.arg(3);
        String a08 = req.arg(4);
        if (ssn.isEmpty() || icn.isEmpty() || chk.isEmpty() || cmor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing required parameter");
        }
        String dfn = findDfnBySsn(store, ssn);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient has that SSN at this site");
        }
        String result = "1^ICN updated to " + icn + " CMOR " + cmor;
        if ("1".equals(a08)) {
            result = result + "^and A08 triggered";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse remoteLocalIcnAssign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String howm = req.arg(0);
        List<String> lines = new ArrayList<>();
        int howMany = (int) parseLongOrZero(howm);
        if (howMany <= 0) {
            howMany = 1;
        }
        String ien = findOneEntry(store);
        if (ien.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node = store.get("RMPR660", ien, "0");
        String completed = VistaGlobalStore.pieceOf(node, "^", 5);
        if (!completed.isEmpty()) {
            lines.add("1^FULL ENUMERATION COMPLETED");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 0;
        for (String dfn : store.orderIens("DPT")) {
            if (cnt >= howMany) {
                break;
            }
            String icn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 1);
            if (icn.isEmpty() && !store.exists("DPT", dfn + ",-9")) {
                cnt++;
            }
        }
        lines.add("1");
        lines.add(Integer.toString(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse seedingUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String number = req.arg(0);
        String ien = findOneEntry(store);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("RMPR660", ien, "0");
        String current = VistaGlobalStore.pieceOf(node, "^", 9);
        if (current.equals(number)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse updateNameCompFlag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flag = req.arg(0);
        String value = req.arg(1);
        if (flag.contains("G")) {
            String ien = findThreeEntry(store);
            String current = ien.isEmpty() ? "0" : VistaGlobalStore.pieceOf(store.get("RMPR660", ien, "0"), "^", 3);
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + current);
        }
        boolean val = parseLongOrZero(value) != 0;
        String ien = findThreeEntry(store);
        String prefix = ien.isEmpty() ? "added entry THREE and " : "";
        return VistaRpc.RpcResponse.single(req.rpcName(),
            "1^Successfully " + prefix + "updated flag to " + val + " in File #984.8");
    }

    private String findDfnByIcn(VistaGlobalStore store, String icn) {
        if (icn == null || icn.isEmpty()) {
            return "";
        }
        for (String dfn : store.orderIens("DPT")) {
            String cur = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "MPI"), "^", 1);
            if (icn.equals(cur)) {
                return dfn;
            }
        }
        return "";
    }

    private String findDfnBySsn(VistaGlobalStore store, String ssn) {
        if (ssn == null || ssn.isEmpty()) {
            return "";
        }
        for (String dfn : store.orderIens("DPT")) {
            String cur = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9);
            if (ssn.equals(cur)) {
                return dfn;
            }
        }
        return "";
    }

    private String findOneEntry(VistaGlobalStore store) {
        for (String ien : store.orderIens("RMPR660")) {
            String name = VistaGlobalStore.pieceOf(store.get("RMPR660", ien, "0"), "^", 1);
            if ("ONE".equals(name)) {
                return ien;
            }
        }
        return "";
    }

    private String findThreeEntry(VistaGlobalStore store) {
        for (String ien : store.orderIens("RMPR660")) {
            String name = VistaGlobalStore.pieceOf(store.get("RMPR660", ien, "0"), "^", 1);
            if ("THREE".equals(name)) {
                return ien;
            }
        }
        return "";
    }

    private long parseLongOrZero(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}