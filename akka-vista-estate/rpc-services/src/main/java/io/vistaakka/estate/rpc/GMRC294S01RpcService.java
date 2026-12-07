package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class GMRC294S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "GMRC";
    }

    @Override
    public int packageIen() {
        return 294;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "GMRC LIST CONSULT REQUESTS",
                "GMRCSTLM SERVICE AND STATUS",
                "GMRCSTU COMPLETION STATISTICS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "GMRC LIST CONSULT REQUESTS" -> listConsultRequests(req, store);
            case "GMRCSTLM SERVICE AND STATUS" -> serviceAndStatus(req, store);
            case "GMRCSTU COMPLETION STATISTICS" -> completionStatistics(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse listConsultRequests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank() || !dfn.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.array("GMRC LIST CONSULT REQUESTS", List.of("0"));
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("GMR1208")) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            String patient = store.piece("GMR1208", ien, "0", 1);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String status = store.piece("GMR1208", ien, "0", 5);
            if (status != null && (status.equals("9") || status.equals("2"))) {
                continue;
            }
            String name = store.piece("GMR1208", ien, "0", 2);
            String parent = store.piece("GMR1208", ien, "0", 3);
            String grouper = store.piece("GMR1208", ien, "0", 4);
            String flag = "+".equals(grouper) ? "+" : "";
            String st = status == null ? "" : status;
            lines.add(ien + "^" + (name == null ? "" : name) + "^"
                    + (parent == null ? "" : parent) + "^" + flag + "^" + st);
            count++;
        }
        lines.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array("GMRC LIST CONSULT REQUESTS", lines);
    }

    private VistaRpc.RpcResponse serviceAndStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String service = req.arg(0);
        String startDate = req.arg(1);
        String endDate = req.arg(2);
        String statuses = req.arg(3);
        String listControl = req.arg(4);

        if (service == null || service.isBlank()) {
            service = "1";
        }
        if (!store.exists("DIC49", service)) {
            return VistaRpc.RpcResponse.array("GMRCSTLM SERVICE AND STATUS", List.of());
        }
        if (startDate == null || startDate.isBlank()) {
            startDate = "ALL";
        }
        if ("ALL".equalsIgnoreCase(startDate)) {
            endDate = "0";
        }
        Set<String> wanted = new java.util.HashSet<>();
        if (statuses != null && !statuses.isBlank()) {
            for (String s : statuses.split(",")) {
                String t = s.trim();
                if (!t.isEmpty()) {
                    wanted.add(t);
                }
            }
        }
        int ctrl = 0;
        try {
            ctrl = listControl == null || listControl.isBlank() ? 0 : Integer.parseInt(listControl.trim());
        } catch (NumberFormatException e) {
            ctrl = 0;
        }
        boolean withIen = (ctrl & 1) != 0;
        boolean withLine = (ctrl & 10) != 0;
        boolean withNum = (ctrl & 20) != 0;
        boolean abbrev = (ctrl & 100) != 0;

        List<String> lines = new ArrayList<>();
        int lineNo = 0;
        for (String ien : store.orderIens("GMR1208")) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            String svc = store.piece("GMR1208", ien, "0", 6);
            if (svc == null || !svc.equals(service)) {
                continue;
            }
            String status = store.piece("GMR1208", ien, "0", 5);
            String st = status == null ? "" : status;
            if (!wanted.isEmpty() && !wanted.contains(st)) {
                continue;
            }
            String date = store.piece("GMR1208", ien, "0", 7);
            if (!"ALL".equalsIgnoreCase(startDate) && date != null && !date.isBlank()) {
                if (startDate.compareTo(date) > 0) {
                    continue;
                }
                if (endDate != null && !endDate.isBlank() && !"0".equals(endDate)
                        && endDate.compareTo(date) < 0) {
                    continue;
                }
            }
            String name = store.piece("GMR1208", ien, "0", 2);
            String display = (name == null ? "" : name) + "  " + (abbrev ? abbrevStatus(st) : st);
            lineNo++;
            StringBuilder sb = new StringBuilder();
            if (withIen) {
                sb.append(ien).append('^');
            }
            if (withLine) {
                sb.append(lineNo).append(". ");
            }
            if (withNum) {
                sb.append('[').append(ien).append("] ");
            }
            sb.append(display);
            lines.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array("GMRCSTLM SERVICE AND STATUS", lines);
    }

    private VistaRpc.RpcResponse completionStatistics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String service = req.arg(0);
        String startDate = req.arg(1);
        String endDate = req.arg(2);

        if (service == null || service.isBlank()) {
            service = "1";
        }
        if (!store.exists("DIC49", service)) {
            return VistaRpc.RpcResponse.array("GMRCSTU COMPLETION STATISTICS", List.of());
        }
        if (startDate == null || startDate.isBlank()) {
            startDate = "ALL";
        }
        if ("ALL".equalsIgnoreCase(startDate)) {
            endDate = "0";
        }
        long total = 0;
        long count = 0;
        long min = Long.MAX_VALUE;
        long max = Long.MIN_VALUE;
        for (String ien : store.orderIens("GMR1208")) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            String svc = store.piece("GMR1208", ien, "0", 6);
            if (svc == null || !svc.equals(service)) {
                continue;
            }
            String status = store.piece("GMR1208", ien, "0", 5);
            if (status == null || !status.equals("2")) {
                continue;
            }
            String date = store.piece("GMR1208", ien, "0", 7);
            if (!"ALL".equalsIgnoreCase(startDate) && date != null && !date.isBlank()) {
                if (startDate.compareTo(date) > 0) {
                    continue;
                }
                if (endDate != null && !endDate.isBlank() && !"0".equals(endDate)
                        && endDate.compareTo(date) < 0) {
                    continue;
                }
            }
            String elapsed = store.piece("GMR1208", ien, "0", 8);
            long days = 0;
            if (elapsed != null && !elapsed.isBlank()) {
                try {
                    days = Long.parseLong(elapsed.trim());
                } catch (NumberFormatException e) {
                    days = 0;
                }
            }
            total += days;
            count++;
            if (days < min) {
                min = days;
            }
            if (days > max) {
                max = days;
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add("SERVICE^" + service);
        lines.add("COUNT^" + count);
        if (count > 0) {
            long avg = total / count;
            lines.add("AVERAGE^" + avg);
            lines.add("MINIMUM^" + min);
            lines.add("MAXIMUM^" + max);
        } else {
            lines.add("AVERAGE^0");
            lines.add("MINIMUM^0");
            lines.add("MAXIMUM^0");
        }
        return VistaRpc.RpcResponse.array("GMRCSTU COMPLETION STATISTICS", lines);
    }

    private static String abbrevStatus(String status) {
        if (status == null) {
            return "";
        }
        return switch (status) {
            case "1" -> "PEND";
            case "2" -> "COMP";
            case "3" -> "ACT";
            case "4" -> "SCH";
            case "5" -> "INCOMP";
            case "6" -> "CANC";
            case "9" -> "DIS";
            default -> status;
        };
    }
}