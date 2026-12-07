package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MD557S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MD";
    }

    @Override
    public int packageIen() {
        return 557;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MD TMDCIDC",
                "MD TMDPARAMETER",
                "MD TMDENCOUNTER",
                "MD TMDLEX",
                "MD CLIO",
                "MD GATEWAY",
                "MD TMDNOTE",
                "MD TMDOUTPUT",
                "MD TMDPATIENT",
                "MD TMDPROCEDURE",
                "MD TMDRECORDID",
                "MD TMDTRANSACTION",
                "MD TMDUSER",
                "MD TMDWIDGET",
                "MD UTILITIES",
                "MDCP MESSAGE BY IEN",
                "MDCP RESULTS BY STATUS",
                "MDK GET VISTA DATA",
                "MDK UTILITY",
                "MDCP CORRECTIONS BY IEN",
                "MDCP UPDATE MESSAGE REASON",
                "MDCP UPDATE MESSAGE STATUS",
                "MDK GET/SET RENAL DATA"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "MD TMDCIDC" -> tmdCidc(req, store);
            case "MD TMDPARAMETER" -> tmdParameter(req, store);
            case "MD TMDENCOUNTER" -> tmdEncounter(req, store);
            case "MD TMDLEX" -> tmdLex(req, store);
            case "MD CLIO" -> clio(req, store);
            case "MD GATEWAY" -> gateway(req, store);
            case "MD TMDNOTE" -> tmdNote(req, store);
            case "MD TMDOUTPUT" -> tmdOutput(req, store);
            case "MD TMDPATIENT" -> tmdPatient(req, store);
            case "MD TMDPROCEDURE" -> tmdProcedure(req, store);
            case "MD TMDRECORDID" -> tmdRecordId(req, store);
            case "MD TMDTRANSACTION" -> tmdTransaction(req, store);
            case "MD TMDUSER" -> tmdUser(req, store);
            case "MD TMDWIDGET" -> tmdWidget(req, store);
            case "MD UTILITIES" -> utilities(req, store);
            case "MDCP MESSAGE BY IEN" -> mdcpMessageByIen(req, store);
            case "MDCP RESULTS BY STATUS" -> mdcpResultsByStatus(req, store);
            case "MDK GET VISTA DATA" -> mdkGetVistaData(req, store);
            case "MDK UTILITY" -> mdkUtility(req, store);
            case "MDCP CORRECTIONS BY IEN" -> mdcpCorrectionsByIen(req, store);
            case "MDCP UPDATE MESSAGE REASON" -> mdcpUpdateMessageReason(req, store);
            case "MDCP UPDATE MESSAGE STATUS" -> mdcpUpdateMessageStatus(req, store);
            case "MDK GET/SET RENAL DATA" -> mdkGetSetRenalData(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse tmdCidc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mdstud = req.arg(1);
        if (mdstud == null || mdstud.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Study."));
        }
        String study0 = store.get("MDD702", mdstud, "0");
        if (study0 == null || study0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Study."));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Study " + mdstud);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: PAR is the 4th RPC parameter (index 3). When PAR is empty,
        // the parameter name is not in the Clinical Procedures namespace,
        // so the routine returns "-1^Non Clinical Procedures Parameter".
        String par = req.arg(3);
        if (par == null || par.isEmpty() || !par.startsWith("MD")) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Non Clinical Procedures Parameter"));
        }
        String option = req.arg(1);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error: 0 Invalid option"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Parameter " + par);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdEncounter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String study = req.arg(0);
        if (study == null || study.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String study0 = store.get("MDD702", study, "0");
        if (study0 == null || study0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String dfn = VistaGlobalStore.pieceOf(study0, "^", 1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String study1 = store.get("MDD702", study, "1");
        String vstr = VistaGlobalStore.pieceOf(study1, "^", 1);
        List<String> out = new ArrayList<>();
        out.add("1^Encounter for DFN " + dfn);
        if (vstr != null && !vstr.isEmpty()) {
            out.add("VSTR^" + vstr);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdLex(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mdapp = req.arg(1);
        String study = req.arg(2);
        if (study == null || study.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String study0 = store.get("MDD702", study, "0");
        if (study0 == null || study0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (mdapp == null || mdapp.isEmpty()) {
            mdapp = "ICD";
        }
        List<String> out = new ArrayList<>();
        out.add("1^Lexicon search for " + mdapp);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse clio(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Option '' not found in routine MDCLIO."));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Clio command " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse gateway(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No option"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Gateway " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDNOTE at _MDRPCNT"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Note option " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdOutput(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDOUTPUT at _MDRPCOO"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Output " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDPATIENT at _MDRPCOP"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Patient " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdProcedure(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDPROCEDURE at _MDRPCOD"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Procedure " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdRecordId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDRECORDID at _MDRPCOR"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^RecordId " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdTransaction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDTRANSACTION at _MDRPCOT"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Transaction " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDUSER at _MDRPCOU"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^User " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tmdWidget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD TMDWIDGET at _MDRPCOW"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Widget " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse utilities(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MD UTILITIES at _MDRPCU"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Utility " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mdcpMessageByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        if (msg == null || msg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String rec0 = store.get("MDC704002", msg, "0");
        if (rec0 == null || rec0.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String dfn = VistaGlobalStore.pieceOf(rec0, "^", 6);
        String ien = VistaGlobalStore.pieceOf(rec0, "^", 4);
        String iens = VistaGlobalStore.pieceOf(rec0, "^", 5);
        List<String> out = new ArrayList<>();
        out.add(iens + "^" + dfn + "^");
        if (ien != null && !ien.isEmpty()) {
            String msh = store.get("HLMA", ien, "MSH");
            if (msh != null && !msh.isEmpty()) {
                out.add(msh);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mdcpResultsByStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stat = req.arg(0);
        if (stat == null || stat.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^1"));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("MDC704002");
        int i = 1;
        for (String ien : iens) {
            String rec0 = store.get("MDC704002", ien, "0");
            if (rec0 == null) {
                continue;
            }
            String s = VistaGlobalStore.pieceOf(rec0, "^", 2);
            if (stat.equals(s)) {
                out.add(i + "^" + ien);
                i++;
            }
        }
        out.add(0, "0^" + i);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mdkGetVistaData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No results returned");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + option);
    }

    private VistaRpc.RpcResponse mdkUtility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Error in RPC: MDK UTILITIES at _MDKUTLR"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Utility " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mdcpCorrectionsByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        if (msg == null || msg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No message");
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("MDC704004");
        for (String ien : iens) {
            String rec0 = store.get("MDC704004", ien, "0");
            if (rec0 == null) {
                continue;
            }
            String m = VistaGlobalStore.pieceOf(rec0, "^", 1);
            if (msg.equals(m)) {
                out.add(ien + "^" + rec0);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join(";", out));
    }

    private VistaRpc.RpcResponse mdcpUpdateMessageReason(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        if (msg == null || msg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No message"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Message Log Updated");
        out.add("1^Message Log Updated");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mdcpUpdateMessageStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String msg = req.arg(0);
        String stat = req.arg(1);
        if (msg == null || msg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No message");
        }
        if (stat == null || stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No status");
        }
        String rec0 = store.get("MDC704002", msg, "0");
        if (rec0 == null || rec0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Message not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Status Updated");
    }

    private VistaRpc.RpcResponse mdkGetSetRenalData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String option = req.arg(0);
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No Results"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^Renal " + option);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}