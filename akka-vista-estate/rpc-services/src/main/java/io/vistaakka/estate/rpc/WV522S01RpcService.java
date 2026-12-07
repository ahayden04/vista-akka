package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class WV522S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "WV";
    }

    @Override
    public int packageIen() {
        return 522;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "WVRPCOR CONSAVE",
                "WVRPCOR COVER",
                "WVRPCOR POSTREP",
                "WVRPCOR REASONS",
                "WVRPCOR SITES",
                "WVRPCOR DETAIL",
                "WVRPCOR EIE",
                "WVRPCOR SAVEDATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name supplied");
        }
        return switch (rpc) {
            case "WVRPCOR CONSAVE" -> consave(req, store);
            case "WVRPCOR COVER" -> cover(req, store);
            case "WVRPCOR POSTREP" -> postrep(req, store);
            case "WVRPCOR REASONS" -> reasons(req, store);
            case "WVRPCOR SITES" -> sites(req, store);
            case "WVRPCOR DETAIL" -> detail(req, store);
            case "WVRPCOR EIE" -> eie(req, store);
            case "WVRPCOR SAVEDATA" -> savedata(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by WV522S01RpcService");
        };
    }

    private static boolean isNumeric(String s) {
        return s != null && !s.isEmpty() && s.chars().allMatch(Character::isDigit);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static final int NODE_PREGNANCY = 4;
    private static final int NODE_LACTATION = 5;

    private static String[] wvType(int node) {
        if (node == NODE_PREGNANCY) {
            return new String[]{"VA-WH UPDATE PREGNANCY STATUS", "790.05", "Pregnant:", "Pregnancy", "3"};
        }
        if (node == NODE_LACTATION) {
            return new String[]{"VA-WH UPDATE LACTATION STATUS", "790.16", "Lactating:", "Lactation", "2"};
        }
        return null;
    }

    // APPL^WVRPCOR: determine if data type is applicable to patient.
    // Returns "0" (not applicable), "1" (applicable), or "-1^reason".
    // Approximation of reminder evaluation: if there is no stored status record
    // for this patient/type, the type is considered applicable (1).
    private String appl(VistaGlobalStore store, String dfn, int node) {
        String[] t = wvType(node);
        if (t == null) {
            return "1";
        }
        String rec = store.get("WV790", dfn, String.valueOf(node));
        if (rec == null || rec.isEmpty()) {
            return "1";
        }
        return "1";
    }

    private VistaRpc.RpcResponse consave(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (!isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0\u0000");
        }
        List<String> warns = new ArrayList<>();
        int[] nodes = {NODE_PREGNANCY, NODE_LACTATION};
        for (int node : nodes) {
            String appl = appl(store, dfn, node);
            if (appl.startsWith("-1")) {
                return VistaRpc.RpcResponse.single(req.rpcName(), appl);
            }
            if ("0".equals(appl)) {
                String[] t = wvType(node);
                String label = t[3];
                if (!warns.isEmpty()) {
                    label = VistaKernelLib.low(label);
                }
                warns.add(label);
            }
        }
        String rienIen = "";
        String b = store.get("PXRMD80141", "B", "VA-WH TD PREGNANCY STATUS YES LMPD");
        if (b != null && !b.isEmpty()) {
            rienIen = VistaGlobalStore.pieceOf(b, "^", 1);
        }
        String second = "datesCal\u0000" + nz(rienIen);
        if (warns.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0\u0000", second));
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < warns.size(); i++) {
            if (i > 0) {
                sb.append(i == warns.size() - 1 ? " and " : ", ");
            }
            sb.append(warns.get(i));
        }
        String verb = warns.size() < 2 ? "is" : "are";
        String msg = "1\u0000" + sb + " data " + verb
                + " not required for this patient. Do you want to continue updating data for this patient?";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(msg, second));
    }

    private VistaRpc.RpcResponse cover(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (!isNumeric(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000Invalid patient identifier: WVDFN=" + nz(dfn));
        }
        List<String> out = new ArrayList<>();
        String header = "1\u0000";
        int[] nodes = {NODE_PREGNANCY, NODE_LACTATION};
        for (int node : nodes) {
            String[] t = wvType(node);
            String appl = appl(store, dfn, node);
            if (appl.startsWith("-1")) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-1\u0000Could not determine applicability; " + VistaGlobalStore.pieceOf(appl, "^", 2));
            }
            String status;
            String recid;
            if ("0".equals(appl)) {
                status = node == NODE_PREGNANCY ? "Unable to Conceive" : "Not Applicable";
                recid = node + ";0," + dfn + ",";
            } else {
                String found = getlrec(store, dfn, node);
                String ien = VistaGlobalStore.pieceOf(found, "^", 1);
                if (found == null || "0".equals(found) || ien.isEmpty() || "0".equals(ien)) {
                    status = "No data available";
                    recid = node + ";0," + dfn + ",";
                } else {
                    status = VistaGlobalStore.pieceOf(found, "^", 4);
                    recid = node + ";" + ien + "," + dfn + ",";
                }
            }
            String panel = t[2] + "\u0000" + status;
            out.add(recid + "\u0000" + panel);
        }
        List<String> result = new ArrayList<>();
        result.add(header);
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    // GETLREC^WVUTL11: return "IEN^DATE^ENTERED BY^STATUS" of most recent record
    private String getlrec(VistaGlobalStore store, String dfn, int node) {
        String nodeStr = String.valueOf(node);
        List<String> iens = store.orderIens("WV790");
        String bestIen = null;
        for (String ien : iens) {
            if (!isNumeric(ien)) {
                continue;
            }
            String rec = store.get("WV790", dfn, nodeStr + "," + ien);
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (bestIen == null || Integer.parseInt(ien) > Integer.parseInt(bestIen)) {
                bestIen = ien;
            }
        }
        if (bestIen == null) {
            return "0";
        }
        String rec = store.get("WV790", dfn, nodeStr + "," + bestIen);
        String date = VistaGlobalStore.pieceOf(rec, "^", 1);
        String enteredBy = VistaGlobalStore.pieceOf(rec, "^", 2);
        String status = "1";
        if (node == NODE_PREGNANCY) {
            String sub2 = store.get("WV790", dfn, nodeStr + "," + bestIen + ",2");
            if (sub2 != null && "2".equals(VistaGlobalStore.pieceOf(sub2, "^", 1))) {
                status = "2";
            }
        }
        return bestIen + "^" + date + "^" + enteredBy + "^" + status;
    }

    private VistaRpc.RpcResponse postrep(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String type = req.arg(1);
        if (!isNumeric(dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("1", "Invalid patient identifier: WVDFN=" + nz(dfn)));
        }
        if (type == null || type.isEmpty() || !type.chars().allMatch(Character::isUpperCase)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Invalid report type specified: '" + nz(type) + "'."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("No Women's Health postings available."));
    }

    private VistaRpc.RpcResponse reasons(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String site = req.site();
        if (isNumeric(site)) {
            List<String> seqs = store.getSubEntries("WV79002", site, "43");
            if (seqs != null) {
                for (String seq : seqs) {
                    List<String> iens = store.getSubEntries("WV79002", site, "43," + seq);
                    if (iens == null) {
                        continue;
                    }
                    for (String ien : iens) {
                        if (!isNumeric(ien)) {
                            continue;
                        }
                        String rec = store.get("WV79002", site, "43," + ien + ",0");
                        if (rec == null) {
                            rec = store.get("WV79002", site, "43," + ien);
                        }
                        String reason = VistaGlobalStore.pieceOf(rec, "^", 2);
                        if (!reason.isEmpty()) {
                            out.add(reason);
                        }
                    }
                }
            }
        }
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> pkg = k.xparGetList("PKG", "WV ENTERED IN ERROR REASONS");
        if (pkg != null) {
            for (String p : pkg) {
                String reason = VistaGlobalStore.pieceOf(p, "^", 2);
                if (!reason.isEmpty()) {
                    out.add(reason);
                }
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Wrong patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sites(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> sites = k.xparGetList("ALL", "WV COVER SHEET WEBSITES");
        if (sites != null) {
            for (String s : sites) {
                if (s != null && !s.isEmpty()) {
                    out.add(s);
                }
            }
        }
        out.add(0, "Informational Web Sites");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String recid = req.arg(0);
        if (recid == null || recid.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        int line = 1;
        while (true) {
            String det = store.get("XTV898951", recid, "CS DETAIL," + line);
            if (det == null || det.isEmpty()) {
                break;
            }
            out.add(det);
            line++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse eie(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String recid = req.arg(0);
        String reason = req.arg(1);
        if (recid == null || recid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000No record ID specified.");
        }
        if (reason == null || reason.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000No reason(s) specified.");
        }
        String node = VistaGlobalStore.pieceOf(recid, ";", 1);
        String iens = VistaGlobalStore.pieceOf(recid, ";", 2);
        if (node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000Invalid record ID specified: " + recid);
        }
        String ien = VistaGlobalStore.pieceOf(iens, ",", 1);
        if (!isNumeric(ien) || Integer.parseInt(ien) < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000Invalid record ID specified: " + recid);
        }
        String dfn = VistaGlobalStore.pieceOf(iens, ",", 2);
        String rec = store.get("WV790", dfn, node + "," + ien);
        if (rec != null && !VistaGlobalStore.pieceOf(rec, "^", 6).isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1\u0000That record is already marked as entered in error. Please refresh the Women's Health panel before continuing.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1\u0000");
    }

    private VistaRpc.RpcResponse savedata(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000No data specified.");
        }
        String patient = null;
        for (String pair : data.split("\\^")) {
            int eq = pair.indexOf('=');
            if (eq > 0 && "PATIENT".equals(pair.substring(0, eq))) {
                patient = pair.substring(eq + 1);
            }
        }
        if (!isNumeric(patient)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1\u0000Invalid or missing PATIENT value.");
        }
        String pkg = store.get("DIC4", "B", "ORDER ENTRY/RESULTS REPORTING");
        if (pkg == null || pkg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1\u0000Cannot find the ORDER ENTRY/RESULTS REPORTING software package in the PACKAGE file.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1\u0000");
    }
}