package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DENT58S04RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DENT";
    }

    @Override
    public int packageIen() {
        return 58;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DENTV TP GET RESERVED TXNS",
                "DENTV TP GET TOOTH NOTES",
                "DENTV TP RESERVED INACT CHECK",
                "DENTV UPDATE COMMENT SORT",
                "DENTV UPDATE PCE",
                "DENTV UPDATE PCE DX",
                "DENTVX2 FILEWP",
                "DENTVX2 GETWP"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "DENTV TP GET RESERVED TXNS" -> getReservedTxns(req, store);
            case "DENTV TP GET TOOTH NOTES" -> getToothNotes(req, store);
            case "DENTV TP RESERVED INACT CHECK" -> reservedInactCheck(req, store);
            case "DENTV UPDATE COMMENT SORT" -> updateCommentSort(req, store);
            case "DENTV UPDATE PCE" -> updatePce(req, store);
            case "DENTV UPDATE PCE DX" -> updatePceDx(req, store);
            case "DENTVX2 FILEWP" -> fileWp(req, store);
            case "DENTVX2 GETWP" -> getWp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: DENTV TP GET RESERVED TXNS
    private VistaRpc.RpcResponse getReservedTxns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prov = req.arg(0);
        String dfn = req.arg(1);
        if (prov == null || prov.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTV TP GET RESERVED TXNS", List.of("-1^No provider received"));
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTV TP GET RESERVED TXNS", List.of("-1^No patient received"));
        }
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String ien : store.orderIens("DENT2287")) {
            String p = store.piece("DENT2287", ien, "0", 2);
            String d = store.piece("DENT2287", ien, "0", 3);
            if (prov.equals(p) && dfn.equals(d)) {
                found = true;
                String inac = store.piece("DENT2287", ien, "0", 5);
                String resDat = store.piece("DENT2287", ien, "0", 4);
                out.add(ien + "^" + VistaGlobalStore.formatFmDate(resDat) + "^" + (inac == null ? "" : inac));
            }
        }
        if (!found) {
            return VistaRpc.RpcResponse.array("DENTV TP GET RESERVED TXNS", List.of("-1^No transactions found"));
        }
        return VistaRpc.RpcResponse.array("DENTV TP GET RESERVED TXNS", out);
    }

    // RPC 2: DENTV TP GET TOOTH NOTES
    private VistaRpc.RpcResponse getToothNotes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTV TP GET TOOTH NOTES", List.of("-1^No patient received"));
        }
        List<String> out = new ArrayList<>();
        boolean found = false;
        for (String ien : store.orderIens("DENT2286")) {
            String p = store.piece("DENT2286", ien, "0", 2);
            if (!dfn.equals(p)) {
                continue;
            }
            String typ = store.piece("DENT2286", ien, "0", 6);
            if ("5".equals(typ)) {
                continue;
            }
            found = true;
            String date = store.piece("DENT2286", ien, "0", 3);
            String tooth = store.piece("DENT2286", ien, "0", 5);
            out.add("$START");
            out.add(ien + "^" + VistaGlobalStore.formatFmDate(date) + "^" + (tooth == null ? "" : tooth)
                    + "^" + (typ == null ? "" : typ));
            String line = store.get("DENT2286", ien, "1");
            if (line != null && !line.isEmpty()) {
                out.add(line);
            }
            out.add("$END");
        }
        if (!found) {
            return VistaRpc.RpcResponse.array("DENTV TP GET TOOTH NOTES", List.of("-1^No records found"));
        }
        return VistaRpc.RpcResponse.array("DENTV TP GET TOOTH NOTES", out);
    }

    // RPC 3: DENTV TP RESERVED INACT CHECK
    private VistaRpc.RpcResponse reservedInactCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dentIen = req.arg(0);
        if (dentIen == null || dentIen.isEmpty() || !store.exists("DENT2287", dentIen)) {
            return VistaRpc.RpcResponse.single("DENTV TP RESERVED INACT CHECK",
                    "-1^The IEN " + (dentIen == null ? "" : dentIen) + " was not found.");
        }
        String resDat = store.piece("DENT2287", dentIen, "0", 4);
        long days = 0L;
        try {
            if (resDat != null && !resDat.isEmpty()) {
                long res = Long.parseLong(resDat.trim());
                long now = Long.parseLong(java.time.LocalDate.now()
                        .format(java.time.format.DateTimeFormatter.ofPattern("yyyyMMdd")));
                days = now - res;
            }
        } catch (NumberFormatException e) {
            days = 0L;
        }
        if (days > 8) {
            return VistaRpc.RpcResponse.single("DENTV TP RESERVED INACT CHECK",
                    "1^Reserve Transaction " + dentIen + " exceeds the 8 days alotted and has been inactivated.");
        }
        return VistaRpc.RpcResponse.single("DENTV TP RESERVED INACT CHECK",
                "0^Reserve Transaction " + dentIen + " does not exceed the alotted 8 days.");
    }

    // RPC 4: DENTV UPDATE COMMENT SORT
    private VistaRpc.RpcResponse updateCommentSort(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DENTV UPDATE COMMENT SORT", "-1^Error updating sort");
        }
        boolean any = false;
        for (String line : data.split("\n")) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String cat = VistaGlobalStore.pieceOf(line, "^", 1);
            String sort = VistaGlobalStore.pieceOf(line, "^", 2);
            String cien = VistaGlobalStore.pieceOf(line, "^", 3);
            if (cien == null || cien.isEmpty()) {
                continue;
            }
            String existingCat = store.piece("DENT227", cien, "0", 5);
            if (cat != null && cat.equals(existingCat)) {
                any = true;
            }
        }
        if (any) {
            return VistaRpc.RpcResponse.single("DENTV UPDATE COMMENT SORT", "1^Sort updated");
        }
        return VistaRpc.RpcResponse.single("DENTV UPDATE COMMENT SORT", "-1^Error updating sort");
    }

    // RPC 5: DENTV UPDATE PCE
    private VistaRpc.RpcResponse updatePce(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTV UPDATE PCE", List.of("-1^No data received"));
        }
        List<String> out = new ArrayList<>();
        boolean any = false;
        for (String line : data.split("\n")) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String txnIen = VistaGlobalStore.pieceOf(line, "^", 1);
            if (txnIen == null || txnIen.isEmpty()) {
                continue;
            }
            if (!store.exists("DENT2282", txnIen)) {
                continue;
            }
            String ada = store.piece("DENT2282", txnIen, "0", 4);
            if (ada == null || ada.isEmpty()) {
                continue;
            }
            any = true;
            out.add("0^OK");
        }
        if (!any) {
            return VistaRpc.RpcResponse.array("DENTV UPDATE PCE", List.of("0^OK"));
        }
        return VistaRpc.RpcResponse.array("DENTV UPDATE PCE", out);
    }

    // RPC 6: DENTV UPDATE PCE DX
    private VistaRpc.RpcResponse updatePceDx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DENTV UPDATE PCE DX", "-1^Visit not sent");
        }
        String first = VistaGlobalStore.pieceOf(data, "\n", 1);
        String visitIen = VistaGlobalStore.pieceOf(first, "^", 1);
        if (visitIen == null || visitIen.isEmpty()) {
            return VistaRpc.RpcResponse.single("DENTV UPDATE PCE DX", "-1^Visit not sent");
        }
        boolean hasDx = false;
        boolean hasPrv = false;
        for (String line : data.split("\n")) {
            if (line == null || line.isEmpty()) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(line, "^", 2);
            if ("POV".equals(type)) {
                hasDx = true;
            } else if ("PRV".equals(type)) {
                hasPrv = true;
            }
        }
        if (!hasDx && !hasPrv) {
            return VistaRpc.RpcResponse.single("DENTV UPDATE PCE DX", "-1^No diagnosis or provider sent");
        }
        return VistaRpc.RpcResponse.single("DENTV UPDATE PCE DX", "0^OK");
    }

    // RPC 7: DENTVX2 FILEWP
    private VistaRpc.RpcResponse fileWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String par = req.arg(1);
        String inst = req.arg(2);
        String data = req.arg(3);
        if (ent == null || !ent.contains("SYS")) {
            return VistaRpc.RpcResponse.single("DENTVX2 FILEWP", "-1^Missing or invalid Entity");
        }
        if (par == null || par.isEmpty()) {
            return VistaRpc.RpcResponse.single("DENTVX2 FILEWP", "-1^Missing Parameter");
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("DENTVX2 FILEWP", "-1^Missing data to file");
        }
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        return VistaRpc.RpcResponse.single("DENTVX2 FILEWP", "1^Success");
    }

    // RPC 8: DENTVX2 GETWP
    private VistaRpc.RpcResponse getWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String par = req.arg(1);
        String inst = req.arg(2);
        if (ent == null || !ent.contains("SYS")) {
            return VistaRpc.RpcResponse.array("DENTVX2 GETWP", List.of("-1^Missing or invalid Entity"));
        }
        if (par == null || par.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTVX2 GETWP", List.of("-1^Missing Parameter"));
        }
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        String val = store.get("XTV898951", ent + "," + par + "," + inst, "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.array("DENTVX2 GETWP", List.of("-1^No data"));
        }
        List<String> out = new ArrayList<>();
        for (String line : val.split("\n")) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array("DENTVX2 GETWP", out);
    }
}