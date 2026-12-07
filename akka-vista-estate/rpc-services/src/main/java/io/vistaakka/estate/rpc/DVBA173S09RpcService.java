package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S09RpcService implements VistaRpcService {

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
                "DVBAB SEND MSG",
                "DVBAB SEND MSG TWO",
                "DVBAB SET DIVISION");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "NULL RPC NAME");
        }
        return switch (rpc) {
            case "DVBAB SEND MSG" -> sendMsg(req, store);
            case "DVBAB SEND MSG TWO" -> sendMsgTwo(req, store);
            case "DVBAB SET DIVISION" -> setDivision(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC NOT SUPPORTED");
        };
    }

    // MSG^DVBAB1
    private VistaRpc.RpcResponse sendMsg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String xmsub = req.arg(1);
        String xmtext = req.arg(2);
        String mgn = req.arg(3);

        if (isBlank(duz)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MISSING DUZ");
        }
        if (isBlank(xmsub)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MISSING SUBJECT");
        }
        if (isBlank(xmtext)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MISSING TEXT");
        }
        if (isBlank(mgn)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MISSING MAIL GROUP NAME");
        }

        // DVBA C 2507 EXAM READY: build email and quit without bulletin
        if ("DVBA C 2507 EXAM READY".equals(mgn)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MESSAGE SENT");
        }

        // Validate mail group name exists in ^XMB(3.8
        String groupIen = findMailGroup(store, mgn);
        if (groupIen == null) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "INVALID MAIL GROUP NAME");
        }

        String bulletin = "";
        if ("DVBA C NEW C&P VETERAN".equals(mgn)) {
            bulletin = "DVBA CAPRI NEW C&P VETERAN";
        } else if ("DVBA C 2507 CANCELLATION".equals(mgn)) {
            bulletin = "DVBA CAPRI 2507 CANCELLATION";
        }
        if (bulletin.isEmpty()) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "UNABLE TO SET BULLETIN");
        }

        return VistaRpc.RpcResponse.single("DVBAB SEND MSG", "MESSAGE SENT");
    }

    // MSG2^DVBAB1A
    private VistaRpc.RpcResponse sendMsgTwo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String rien = req.arg(1);
        String elist = req.arg(2);

        if (isBlank(duz)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG TWO", "NO DUZ PASSED");
        }
        if (isBlank(rien)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG TWO", "NO REQUEST IEN PASSED");
        }
        if (isBlank(elist)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG TWO", "NO EXAM LIST PASSED");
        }

        // Validate the 2507 request exists in #396.3
        if (!store.exists("DIC49", rien)) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG TWO", "REQUEST IEN NOT FOUND");
        }

        List<String> lines = new ArrayList<>();
        String[] exams = elist.split("\\^", -1);
        int sent = 0;
        for (String exam : exams) {
            if (isBlank(exam)) {
                continue;
            }
            String examIen = exam.trim();
            if (!store.exists("DIC49", examIen)) {
                continue;
            }
            String status = store.get("DIC49", examIen, "0");
            if (status == null) {
                continue;
            }
            lines.add(examIen + "^" + status);
            sent++;
        }

        if (sent == 0) {
            return VistaRpc.RpcResponse.single("DVBAB SEND MSG TWO", "NO VALID EXAMS IN LIST");
        }
        lines.add(0, "MESSAGES SENT^" + sent);
        return VistaRpc.RpcResponse.array("DVBAB SEND MSG TWO", lines);
    }

    // DUZ2^DVBAB84
    private VistaRpc.RpcResponse setDivision(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String prefix = "0^STATION NUMBER ";

        if (isBlank(num)) {
            return VistaRpc.RpcResponse.single("DVBAB SET DIVISION", prefix + "IS REQUIRED");
        }

        String ien = findDivisionByStation(store, num);
        if (ien == null) {
            return VistaRpc.RpcResponse.single("DVBAB SET DIVISION", prefix + "DOES NOT EXIST");
        }

        String zero = store.get("DIC4", ien, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single("DVBAB SET DIVISION", prefix + "HAS A BAD X-REF");
        }

        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        return VistaRpc.RpcResponse.single("DVBAB SET DIVISION", ien + "^" + name);
    }

    private String findMailGroup(VistaGlobalStore store, String name) {
        List<String> iens = store.orderIens("XTV898951");
        if (iens == null) {
            return null;
        }
        for (String ien : iens) {
            String zero = store.get("XTV898951", ien, "0");
            if (zero == null) {
                continue;
            }
            String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (name.equals(nm)) {
                return ien;
            }
        }
        return null;
    }

    private String findDivisionByStation(VistaGlobalStore store, String station) {
        List<String> iens = store.orderIens("DIC4");
        if (iens == null) {
            return null;
        }
        for (String ien : iens) {
            String zero = store.get("DIC4", ien, "0");
            if (zero == null) {
                continue;
            }
            String stn = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (station.equals(stn)) {
                return ien;
            }
        }
        return null;
    }

    private static boolean isBlank(String s) {
        return s == null || s.isEmpty();
    }
}