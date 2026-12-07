package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S28RpcService implements VistaRpcService {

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
                "ORWCH SAVEALL",
                "ORWCH SAVECOL",
                "ORWCIRN JLV LABEL",
                "ORWCS LIST OF CONSULT REPORTS",
                "ORWCV DTLVST",
                "ORWDAL32 CHKMEDS",
                "ORWDAL32 GETPROV",
                "ORWDBA1 ORPKGTYP",
                "ORWDBA1 SCLST",
                "ORWDBA2 GETDUDC",
                "ORWDBA4 GETBAUSR",
                "ORWDBA4 GETTFCI",
                "ORWDCSLT LOOK200",
                "ORWDFH CURRENT MEALS",
                "ORWDFH OPDIETS",
                "ORWDFH PARAM",
                "ORWDFH QTY2CC",
                "ORWDPS1 DOSEALT",
                "ORWDPS1 FORMALT",
                "ORWDPS1 LOCPICK",
                "ORWDPS2 REQST",
                "ORWDPS33 GETADDFR",
                "ORWDPS33 IVIND",
                "ORWDPS5 LESAPI");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "ORWCH SAVEALL" -> saveAll(req);
            case "ORWCH SAVECOL" -> saveCol(req);
            case "ORWCIRN JLV LABEL" -> jlvLabel(req);
            case "ORWCS LIST OF CONSULT REPORTS" -> listConsults(req, store);
            case "ORWCV DTLVST" -> dtlvst(req);
            case "ORWDAL32 CHKMEDS" -> chkMeds(req);
            case "ORWDAL32 GETPROV" -> getProv(req);
            case "ORWDBA1 ORPKGTYP" -> orPkgTyp(req);
            case "ORWDBA1 SCLST" -> scLst(req);
            case "ORWDBA2 GETDUDC" -> getDudc(req);
            case "ORWDBA4 GETBAUSR" -> getBaUsr(req);
            case "ORWDBA4 GETTFCI" -> getTfci(req);
            case "ORWDCSLT LOOK200" -> look200(req, store);
            case "ORWDFH CURRENT MEALS" -> curMeals(req);
            case "ORWDFH OPDIETS" -> opDiets(req);
            case "ORWDFH PARAM" -> param(req);
            case "ORWDFH QTY2CC" -> qty2cc(req);
            case "ORWDPS1 DOSEALT" -> doseAlt(req);
            case "ORWDPS1 FORMALT" -> formAlt(req);
            case "ORWDPS1 LOCPICK" -> locPick(req);
            case "ORWDPS2 REQST" -> reqst(req);
            case "ORWDPS33 GETADDFR" -> getAddFr(req);
            case "ORWDPS33 IVIND" -> ivInd(req);
            case "ORWDPS5 LESAPI" -> lesApi(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse saveAll(VistaRpc.RpcRequest req) {
        List<String> lines = req.args();
        StringBuilder ok = new StringBuilder();
        for (String line : lines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String typ = VistaGlobalStore.pieceOf(line, "^", 1);
            String nam = VistaGlobalStore.pieceOf(line, "^", 2);
            String val = VistaGlobalStore.pieceOf(line, "^", 3);
            String par = switch (typ) {
                case "B" -> "ORWCH BOUNDS";
                case "W" -> "ORWCH WIDTH";
                case "C" -> "ORWCH COLUMNS";
                default -> "ORWCH " + typ;
            };
            if (nam.isEmpty() || par.isEmpty()) {
                ok.append(line).append(":invalid parameter^");
            }
        }
        return VistaRpc.RpcResponse.single("ORWCH SAVEALL", ok.toString());
    }

    private VistaRpc.RpcResponse saveCol(VistaRpc.RpcRequest req) {
        String col = req.arg(0);
        if (col == null || col.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWCH SAVECOL", "");
        }
        String nam = VistaGlobalStore.pieceOf(col, "^", 1);
        String val = VistaGlobalStore.pieceOf(col, "^", 2);
        if (nam.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWCH SAVECOL", col + ":invalid parameter");
        }
        return VistaRpc.RpcResponse.single("ORWCH SAVECOL", "");
    }

    private VistaRpc.RpcResponse jlvLabel(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single("ORWCIRN JLV LABEL", "");
    }

    private VistaRpc.RpcResponse listConsults(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWCS LIST OF CONSULT REPORTS", List.of());
        }
        List<String> out = new ArrayList<>();
        // LIST^ORWCS calls OER^GMRCSLM1(DFN,SERV,BEGDT,ENDDT,STATUS) which builds
        // ^TMP("GMRCR",$J,"CS",...) from the consult request file ^GMR(123,DFN,...
        // The consult requests for a patient live under ^GMR(123,DFN,1,...) - the
        // "1" subscript is the consult request multiple. Each entry's 0-node holds
        // the request data. We iterate the patient's consult request multiple.
        String gmr = "GMR123";
        // Consult requests are stored in ^GMR(123,DFN,1,ien,0)
        List<String> iens = store.getSubEntries(gmr, dfn, "1");
        int ln = 0;
        if (iens != null) {
            for (String ien : iens) {
                String orx = store.getSub(gmr, dfn, "1", ien);
                if (orx == null || orx.isEmpty()) {
                    continue;
                }
                String id = VistaGlobalStore.pieceOf(orx, "^", 1);
                String date = VistaGlobalStore.pieceOf(orx, "^", 2);
                String stat = VistaGlobalStore.pieceOf(orx, "^", 3);
                String proc = VistaGlobalStore.pieceOf(orx, "^", 5);
                if ("Consult".equals(proc)) {
                    proc = VistaKernelLib.up(VistaGlobalStore.pieceOf(orx, "^", 4) + " " + proc);
                }
                ln++;
                out.add(id + "^" + date + "^" + proc + "^" + stat);
            }
        }
        return VistaRpc.RpcResponse.array("ORWCS LIST OF CONSULT REPORTS", out);
    }

    private VistaRpc.RpcResponse dtlvst(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        String ien = req.arg(1);
        String apptInfo = req.arg(2);
        if (dfn == null || dfn.isEmpty() || apptInfo == null || apptInfo.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWCV DTLVST", List.of());
        }
        String kind = VistaGlobalStore.pieceOf(apptInfo, ";", 1);
        List<String> out = new ArrayList<>();
        if ("A".equals(kind) || "V".equals(kind) || "I".equals(kind)) {
            out.add("");
        }
        return VistaRpc.RpcResponse.array("ORWCV DTLVST", out);
    }

    private VistaRpc.RpcResponse chkMeds(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.array("ORWDAL32 CHKMEDS", List.of());
    }

    private VistaRpc.RpcResponse getProv(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.array("ORWDAL32 GETPROV", List.of());
    }

    private VistaRpc.RpcResponse orPkgTyp(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.array("ORWDBA1 ORPKGTYP", List.of());
    }

    private VistaRpc.RpcResponse scLst(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDBA1 SCLST", List.of());
        }
        return VistaRpc.RpcResponse.array("ORWDBA1 SCLST", List.of());
    }

    private VistaRpc.RpcResponse getDudc(VistaRpc.RpcRequest req) {
        String orcien = req.arg(0);
        String orptien = req.arg(1);
        if (orcien == null || orcien.isEmpty() || orptien == null || orptien.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDBA2 GETDUDC", List.of());
        }
        return VistaRpc.RpcResponse.array("ORWDBA2 GETDUDC", List.of());
    }

    private VistaRpc.RpcResponse getBaUsr(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single("ORWDBA4 GETBAUSR", "");
    }

    private VistaRpc.RpcResponse getTfci(VistaRpc.RpcRequest req) {
        List<String> lines = req.args();
        List<String> out = new ArrayList<>();
        for (String line : lines) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            out.add(line + "^NNNNNNNN");
        }
        return VistaRpc.RpcResponse.array("ORWDBA4 GETTFCI", out);
    }

    private VistaRpc.RpcResponse look200(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDCSLT LOOK200", "");
        }
        List<String> hits = store.searchByNamePrefix("VA200", x, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDCSLT LOOK200", "");
        }
        return VistaRpc.RpcResponse.single("ORWDCSLT LOOK200", hits.get(0));
    }

    private VistaRpc.RpcResponse curMeals(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDFH CURRENT MEALS", List.of());
        }
        return VistaRpc.RpcResponse.array("ORWDFH CURRENT MEALS", List.of());
    }

    private VistaRpc.RpcResponse opDiets(VistaRpc.RpcRequest req) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (from == null) {
            from = "";
        }
        if (dir == null) {
            dir = "";
        }
        return VistaRpc.RpcResponse.array("ORWDFH OPDIETS", List.of());
    }

    private VistaRpc.RpcResponse param(VistaRpc.RpcRequest req) {
        String orvp = req.arg(0);
        String orloc = req.arg(1);
        if (orvp == null || orvp.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDFH PARAM", List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("");
        out.add("");
        out.add("TCD");
        out.add("");
        out.add("");
        return VistaRpc.RpcResponse.array("ORWDFH PARAM", out);
    }

    private VistaRpc.RpcResponse qty2cc(VistaRpc.RpcRequest req) {
        String prd = req.arg(0);
        String str = req.arg(1);
        String qty = req.arg(2);
        if (prd == null || prd.isEmpty() || str == null || str.isEmpty() || qty == null || qty.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDFH QTY2CC", "");
        }
        return VistaRpc.RpcResponse.single("ORWDFH QTY2CC", "");
    }

    private VistaRpc.RpcResponse doseAlt(VistaRpc.RpcRequest req) {
        String ddrug = req.arg(0);
        String curoi = req.arg(1);
        String pstype = req.arg(2);
        if (ddrug == null || ddrug.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS1 DOSEALT", List.of());
        }
        if (curoi == null) {
            curoi = "";
        }
        if (pstype == null) {
            pstype = "";
        }
        return VistaRpc.RpcResponse.array("ORWDPS1 DOSEALT", List.of());
    }

    private VistaRpc.RpcResponse formAlt(VistaRpc.RpcRequest req) {
        String orien = req.arg(0);
        String pstype = req.arg(1);
        if (orien == null || orien.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS1 FORMALT", List.of());
        }
        if (pstype == null) {
            pstype = "";
        }
        return VistaRpc.RpcResponse.array("ORWDPS1 FORMALT", List.of());
    }

    private VistaRpc.RpcResponse locPick(VistaRpc.RpcRequest req) {
        String loc = req.arg(0);
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS1 LOCPICK", "");
        }
        return VistaRpc.RpcResponse.single("ORWDPS1 LOCPICK", "");
    }

    private VistaRpc.RpcResponse reqst(VistaRpc.RpcRequest req) {
        String dfn = req.arg(0);
        String sch = req.arg(1);
        String oi = req.arg(2);
        if (sch == null || sch.isEmpty() || oi == null || oi.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS2 REQST", "");
        }
        if (dfn == null) {
            dfn = "";
        }
        return VistaRpc.RpcResponse.single("ORWDPS2 REQST", "");
    }

    private VistaRpc.RpcResponse getAddFr(VistaRpc.RpcRequest req) {
        String oiien = req.arg(0);
        if (oiien == null || oiien.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWDPS33 GETADDFR", "");
        }
        return VistaRpc.RpcResponse.single("ORWDPS33 GETADDFR", "");
    }

    private VistaRpc.RpcResponse ivInd(VistaRpc.RpcRequest req) {
        List<String> orderIds = req.args();
        Set<String> uniq = new LinkedHashSet<>();
        for (String id : orderIds) {
            if (id == null || id.isEmpty()) {
                continue;
            }
            uniq.add("i" + id);
        }
        return VistaRpc.RpcResponse.array("ORWDPS33 IVIND", new ArrayList<>(uniq));
    }

    private VistaRpc.RpcResponse lesApi(VistaRpc.RpcRequest req) {
        String flds = req.arg(0);
        if (flds == null || flds.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWDPS5 LESAPI", List.of(""));
        }
        return VistaRpc.RpcResponse.array("ORWDPS5 LESAPI", List.of(""));
    }
}