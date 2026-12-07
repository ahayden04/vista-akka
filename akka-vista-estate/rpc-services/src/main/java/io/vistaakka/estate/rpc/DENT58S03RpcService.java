package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DENT58S03RpcService implements VistaRpcService {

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
                "DENTV DELETE QL ENTRY",
                "DENTV DELETE TRANSACTIONS",
                "DENTV DELETE UNFILED DATA",
                "DENTV DENTAL PROVIDER",
                "DENTV FEE BASIS ADD",
                "DENTV FILE ADMIN TIME",
                "DENTV FILE CANNED COMMENTS",
                "DENTV FILE PARAMETERS",
                "DENTV GET CATEGORIES",
                "DENTV GET UNFILED DETAIL",
                "DENTV INPATIENT BEDSECTION",
                "DENTV MONITOR QUEUE",
                "DENTV MULT PARAM",
                "DENTV NEW EXTRACT",
                "DENTV PROVIDER ADD UPDATE",
                "DENTV REPORT KLF",
                "DENTV TP ADD ENCOUNTER",
                "DENTV TP CLEAN SLATE",
                "DENTV TP FILE EXAM TRANSACTION",
                "DENTV TP FILE PERIO",
                "DENTV TP FILE RESERVED TXNS",
                "DENTV TP FILE TOOTH NOTE",
                "DENTV TP GET EXAM TRANSACTIONS",
                "DENTV TP GET PROVIDERS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "DENTV DELETE QL ENTRY" -> deleteQlEntry(req, store);
            case "DENTV DELETE TRANSACTIONS" -> deleteTransactions(req, store);
            case "DENTV DELETE UNFILED DATA" -> deleteUnfiledData(req, store);
            case "DENTV DENTAL PROVIDER" -> dentalProvider(req, store);
            case "DENTV FEE BASIS ADD" -> feeBasisAdd(req, store);
            case "DENTV FILE ADMIN TIME" -> fileAdminTime(req, store);
            case "DENTV FILE CANNED COMMENTS" -> fileCannedComments(req, store);
            case "DENTV FILE PARAMETERS" -> fileParameters(req, store);
            case "DENTV GET CATEGORIES" -> getCategories(req, store);
            case "DENTV GET UNFILED DETAIL" -> getUnfiledDetail(req, store);
            case "DENTV INPATIENT BEDSECTION" -> inpatientBedSection(req, store);
            case "DENTV MONITOR QUEUE" -> monitorQueue(req, store);
            case "DENTV MULT PARAM" -> multParam(req, store);
            case "DENTV NEW EXTRACT" -> newExtract(req, store);
            case "DENTV PROVIDER ADD UPDATE" -> providerAddUpdate(req, store);
            case "DENTV REPORT KLF" -> reportKlf(req, store);
            case "DENTV TP ADD ENCOUNTER" -> tpAddEncounter(req, store);
            case "DENTV TP CLEAN SLATE" -> tpCleanSlate(req, store);
            case "DENTV TP FILE EXAM TRANSACTION" -> tpFileExamTransaction(req, store);
            case "DENTV TP FILE PERIO" -> tpFilePerio(req, store);
            case "DENTV TP FILE RESERVED TXNS" -> tpFileReservedTxns(req, store);
            case "DENTV TP FILE TOOTH NOTE" -> tpFileToothNote(req, store);
            case "DENTV TP GET EXAM TRANSACTIONS" -> tpGetExamTransactions(req, store);
            case "DENTV TP GET PROVIDERS" -> tpGetProviders(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse deleteQlEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cpt = req.arg(0);
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT input value received");
        }
        String key = "USR~DENTV CPT QUICK LIST~" + cpt;
        String existing = store.get("XTV898951", key, "0");
        if (existing == null || existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Entry not found in quick list");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse deleteTransactions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing or invalid record number");
        }
        if (!store.exists("DENT228.1", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing or invalid record number");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Records deleted");
    }

    private VistaRpc.RpcResponse deleteUnfiledData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            out.add("1^-1^No data received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String ien : data.split("\\^")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (store.exists("DENT228.7", ien)) {
                out.add(ien + "^0^File record deleted");
            } else {
                out.add(ien + "^-1^Error deleting record");
            }
        }
        if (out.isEmpty()) {
            out.add("1^-1^No records to delete");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dentalProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No provider ien received");
        }
        String provIen = store.get("DENT220.5", ien, "0");
        if (provIen == null || provIen.isEmpty()) {
            String found = store.piece("DENT220.5", ien, "B", 1);
            if (found == null || found.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not found in DENTAL PROVIDER file");
            }
            provIen = found;
        }
        String rec = store.get("DENT220.5", provIen, "0");
        String msg = "";
        if (VistaGlobalStore.pieceOf(rec, "^", 4).isEmpty()) {
            msg = " does not have an 8 digit dental provider Id;";
        }
        if (!VistaGlobalStore.pieceOf(rec, "^", 3).isEmpty()) {
            msg = msg + " not an active dental provider";
        }
        if (!msg.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Provider" + msg);
        }
        String name = store.get("DIC4", ien, "20.2");
        if (name == null || name.isEmpty()) {
            name = store.get("DIC4", ien, "0");
        }
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Problems encountered retrieving data from file 200");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), name);
    }

    private VistaRpc.RpcResponse feeBasisAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String division = VistaGlobalStore.pieceOf(data, "^", 2);
        String category = VistaGlobalStore.pieceOf(data, "^", 3);
        String date = VistaGlobalStore.pieceOf(data, "^", 4);
        String cost = VistaGlobalStore.pieceOf(data, "^", 5);
        String ien = VistaGlobalStore.pieceOf(data, "^", 6);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing patient DFN");
        }
        if (division.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing division");
        }
        String divIen = store.piece("DENT225", division, "B", 1);
        if (divIen == null || divIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid division");
        }
        if (date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid date");
        }
        String rec = dfn + "^" + divIen + "^" + category + "^" + date + "^" + cost;
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record added: " + rec);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record updated: " + rec);
    }

    private VistaRpc.RpcResponse fileAdminTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String duz = VistaGlobalStore.pieceOf(data, "^", 1);
        String cat = VistaGlobalStore.pieceOf(data, "^", 2);
        String time = VistaGlobalStore.pieceOf(data, "^", 3);
        String division = VistaGlobalStore.pieceOf(data, "^", 4);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing provider");
        }
        String prov = store.piece("DENT220.5", duz, "B", 1);
        if (prov == null || prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not a valid dental provider");
        }
        if (cat.isEmpty() || "ARFE".indexOf(cat.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid category");
        }
        if (time.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid time");
        }
        if (division.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid division");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Admin time filed");
    }

    private VistaRpc.RpcResponse fileCannedComments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String prov = VistaGlobalStore.pieceOf(data, "^", 1);
        String typ = VistaGlobalStore.pieceOf(data, "^", 2);
        String cat = VistaGlobalStore.pieceOf(data, "^", 3);
        String ien = VistaGlobalStore.pieceOf(data, "^", 4);
        if ("2".equals(typ) && prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Provider required for a user based comment");
        }
        if (!ien.isEmpty() && !store.exists("DENT227", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Cannot update record. Record does not exist");
        }
        String rec = prov + "^" + typ + "^" + cat;
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Comment added: " + rec);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Comment updated: " + rec);
    }

    private VistaRpc.RpcResponse fileParameters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String par = req.arg(1);
        String inst = req.arg(2);
        String data = req.arg(3);
        if (ent == null || ent.isEmpty() || par == null || par.isEmpty() || data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing input");
        }
        String instance = (inst == null || inst.isEmpty()) ? "1" : inst;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success (" + ent + "/" + par + "/" + instance + ")");
    }

    private VistaRpc.RpcResponse getCategories(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        if (typ == null || typ.isEmpty()) {
            typ = "12";
        }
        Map<String, String> cats = new LinkedHashMap<>();
        if (typ.contains("1")) {
            for (String ien : store.orderIens("DENT228")) {
                String v = store.get("DENT228", ien, "AS1");
                if (v != null && !v.isEmpty()) {
                    cats.put(v, v);
                }
            }
        }
        if (typ.contains("2")) {
            for (String ien : store.orderIens("DENT228")) {
                String v = store.get("DENT228", ien, "AS2");
                if (v != null && !v.isEmpty()) {
                    cats.put(v, v);
                }
            }
        }
        List<String> out = new ArrayList<>();
        for (String v : cats.keySet()) {
            out.add(v.substring(0, 1) + v.substring(1).toLowerCase());
        }
        if (out.isEmpty()) {
            out.add("-1^No categories found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getUnfiledDetail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ien == null || ien.isEmpty()) {
            out.add("-1^No Transaction selected");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("DENT228.7", ien)) {
            out.add("-1^No Transaction found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String wp = store.get("DENT228.7", ien, "1");
        if (wp == null || wp.isEmpty()) {
            out.add("-1^No Transactions Found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String line : wp.split("\\^")) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse inpatientBedSection(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient DFN received");
        }
        String status = store.get("DENT228.1", dfn, "INP");
        if (status == null || status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String spec = VistaGlobalStore.pieceOf(status, "^", 1);
        String bed = VistaGlobalStore.pieceOf(status, "^", 2);
        String specName = spec.isEmpty() ? "" : store.get("DIC220.4", spec, "0");
        String bedName = bed.isEmpty() ? "" : store.get("DIC220.4", bed, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^" + spec + "^" + (specName == null ? "" : specName) + "^" + bed + "^" + (bedName == null ? "" : bedName));
    }

    private VistaRpc.RpcResponse monitorQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Patient param");
        }
        String mon = store.get("DENT220", dfn, "AM");
        if (mon != null && !mon.isEmpty()) {
            if ("2".equals(mon)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), mon + "^Call POLL to get monitor details");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), mon);
        }
        String clas = store.get("DIC2", dfn, "220");
        if (clas == null || clas.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Unknown Patient/Dental class");
        }
        if (",9,11,13,15,".indexOf("," + clas + ",") < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Monitor not applicable for Class " + clas);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse multParam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        List<String> out = new ArrayList<>();
        if (param == null || param.isEmpty()) {
            out.add("1^-1^Missing parameter name");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String flag = req.arg(1);
        if (flag == null || flag.isEmpty()) {
            flag = "iv";
        }
        String other = req.arg(2);
        String base = store.get("XTV898951", param, "0");
        if (base == null || base.isEmpty()) {
            out.add("1^-1^Parameter not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int idx = 1;
        for (String inst : store.orderIens("XTV898951")) {
            String val = store.get("XTV898951", param, inst);
            if (val != null && !val.isEmpty()) {
                out.add(idx + "^" + inst + "^" + val + "^" + (other == null ? "" : other));
                idx++;
            }
        }
        if (out.isEmpty()) {
            out.add("1^-1^No instances found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse newExtract(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String start = VistaGlobalStore.pieceOf(data, "^", 1);
        String end = VistaGlobalStore.pieceOf(data, "^", 2);
        String run = VistaGlobalStore.pieceOf(data, "^", 3);
        String file = VistaGlobalStore.pieceOf(data, "^", 4);
        String ip = VistaGlobalStore.pieceOf(data, "^", 5);
        String port = VistaGlobalStore.pieceOf(data, "^", 6);
        if (start.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid start date");
        }
        if (end.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid end date");
        }
        if (run.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid run date/time");
        }
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing file location");
        }
        if (ip.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid IP address");
        }
        if (port.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing port");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Extract queued");
    }

    private VistaRpc.RpcResponse providerAddUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String person = VistaGlobalStore.pieceOf(data, "^", 1);
        String ien = VistaGlobalStore.pieceOf(data, "^", 2);
        String provnum = VistaGlobalStore.pieceOf(data, "^", 3);
        String oldnum = VistaGlobalStore.pieceOf(data, "^", 4);
        String inactive = VistaGlobalStore.pieceOf(data, "^", 5);
        if (ien.isEmpty() && person.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Person, cannot Add Provider");
        }
        String rec = provnum + "^" + oldnum + "^" + inactive;
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record successfully added: " + rec);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^Record successfully updated: " + rec);
    }

    private VistaRpc.RpcResponse reportKlf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            out.add("-1^No input data received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rpt = VistaGlobalStore.pieceOf(data, "^", 1);
        String stn = VistaGlobalStore.pieceOf(data, "^", 2);
        String start = VistaGlobalStore.pieceOf(data, "^", 3);
        String end = VistaGlobalStore.pieceOf(data, "^", 4);
        if (!stn.isEmpty()) {
            String stnIen = store.piece("DIC4", stn, "B", 1);
            if (stnIen == null || stnIen.isEmpty()) {
                out.add("-1^Invalid station");
                return VistaRpc.RpcResponse.array(req.rpcName(), out);
            }
        }
        if (start.isEmpty()) {
            out.add("-1^Invalid start date");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (end.isEmpty()) {
            out.add("-1^Invalid end date");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("KLF Report^" + (rpt.isEmpty() ? "0" : rpt) + "^" + start + "^" + end);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tpAddEncounter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String pat = VistaGlobalStore.pieceOf(data, "^", 1);
        String loc = VistaGlobalStore.pieceOf(data, "^", 2);
        String prov = VistaGlobalStore.pieceOf(data, "^", 3);
        String dasCat = VistaGlobalStore.pieceOf(data, "^", 4);
        String dasDiv = VistaGlobalStore.pieceOf(data, "^", 5);
        String dasDis = VistaGlobalStore.pieceOf(data, "^", 6);
        if (pat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Location required");
        }
        if (dasCat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^DAS Category required");
        }
        if (dasDiv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^DAS Division required");
        }
        if (dasDis.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^DAS Disposition required");
        }
        String rec = pat + "^" + loc + "^" + prov + "^" + dasCat + "^" + dasDiv + "^" + dasDis;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Encounter added: " + rec);
    }

    private VistaRpc.RpcResponse tpCleanSlate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dpat = req.arg(0);
        String act = req.arg(1);
        if (dpat == null || dpat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient selected");
        }
        boolean undo = "-1".equals(act);
        String unfiled = store.get("DENT228.7", dpat, "UNF");
        if (unfiled != null && !unfiled.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient has unfiled data");
        }
        if (undo) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Undo Clean Slate successful.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Clean Slate successful. Planned care deleted.");
    }

    private VistaRpc.RpcResponse tpFileExamTransaction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String flag = VistaGlobalStore.pieceOf(data, "^", 1);
        String dpat = VistaGlobalStore.pieceOf(data, "^", 2);
        String prov = VistaGlobalStore.pieceOf(data, "^", 3);
        String ien = VistaGlobalStore.pieceOf(data, "^", 4);
        String date = VistaGlobalStore.pieceOf(data, "^", 5);
        if (dpat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient IEN not sent");
        }
        if (prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^A provider is required for this transaction.");
        }
        if ("M".equals(flag) && ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^A record IEN must be passed to modify a record.");
        }
        String rec = dpat + "^" + prov + "^" + date;
        if ("M".equals(flag)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^Exam transaction updated: " + rec);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Exam transaction filed: " + rec);
    }

    private VistaRpc.RpcResponse tpFilePerio(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String enc = VistaGlobalStore.pieceOf(data, "^", 1);
        String per = VistaGlobalStore.pieceOf(data, "^", 2);
        if (per.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Perio data");
        }
        String txnId = VistaGlobalStore.pieceOf(per, "^", 1);
        String examNum = VistaGlobalStore.pieceOf(per, "^", 2);
        String examDate = VistaGlobalStore.pieceOf(per, "^", 3);
        String prov = VistaGlobalStore.pieceOf(per, "^", 4);
        String status = VistaGlobalStore.pieceOf(per, "^", 5);
        if (txnId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Transaction ID");
        }
        if (examDate.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Exam date");
        }
        String rec = enc + "^" + txnId + "^" + examNum + "^" + examDate + "^" + prov + "^" + status;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Perio filed: " + rec);
    }

    private VistaRpc.RpcResponse tpFileReservedTxns(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No input data received");
        }
        String flg = VistaGlobalStore.pieceOf(data, "^", 1);
        String prov = VistaGlobalStore.pieceOf(data, "^", 2);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        if (flg.isEmpty()) {
            flg = "A";
        }
        if ("AD".indexOf(flg.charAt(0)) < 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid action flag");
        }
        if (prov.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Provider required");
        }
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        if ("D".equals(flg)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Reserved transactions deleted");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Reserved transactions saved");
    }

    private VistaRpc.RpcResponse tpFileToothNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isEmpty()) {
            out.add("1^-1^No input data received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String flg = VistaGlobalStore.pieceOf(data, "^", 1);
        String ien = VistaGlobalStore.pieceOf(data, "^", 2);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        String date = VistaGlobalStore.pieceOf(data, "^", 4);
        String tooth = VistaGlobalStore.pieceOf(data, "^", 5);
        String noteType = VistaGlobalStore.pieceOf(data, "^", 6);
        if (flg.isEmpty()) {
            flg = "A";
        }
        if (dfn.isEmpty()) {
            out.add("1^-1^Patient DFN required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (tooth.isEmpty()) {
            out.add("1^-1^Tooth required");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (("U".equals(flg) || "D".equals(flg)) && ien.isEmpty()) {
            out.add("1^-1^IEN required for Update or Delete");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String rec = dfn + "^" + date + "^" + tooth + "^" + noteType;
        if ("D".equals(flg)) {
            out.add("1^Note deleted: " + rec);
        } else if ("U".equals(flg)) {
            out.add("1^Note updated: " + rec);
        } else {
            out.add("1^Note added: " + rec);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tpGetExamTransactions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dpat = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dpat == null || dpat.isEmpty()) {
            out.add("-1^No patient selected");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String[] groups = {"OHA", "OCC", "PAR", "PARC", "TMJ", "TMJC", "SOCH", "SHDA"};
        boolean any = false;
        for (String grp : groups) {
            boolean started = false;
            for (String ien : store.orderIens("DENT228.2")) {
                String node = store.get("DENT228.2", ien, grp);
                if (node == null || node.isEmpty()) {
                    continue;
                }
                if (!started) {
                    out.add("$$START^" + grp);
                    started = true;
                    any = true;
                }
                String rec = store.get("DENT228.2", ien, "0");
                String prov = VistaGlobalStore.pieceOf(rec, "^", 3);
                String date = VistaGlobalStore.pieceOf(rec, "^", 13);
                out.add(VistaGlobalStore.pieceOf(rec, "^", 1) + "^" + date + "^" + prov + "^" + node);
            }
        }
        if (!any) {
            out.add("-1^Patient has no transactions to return");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse tpGetProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dentl = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dentl == null || dentl.isEmpty()) {
            out.add("-1^No patient DFN received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String dfn = VistaGlobalStore.pieceOf(dentl, "^", 1);
        String start = VistaGlobalStore.pieceOf(dentl, "^", 2);
        String end = VistaGlobalStore.pieceOf(dentl, "^", 3);
        if (dfn.isEmpty()) {
            out.add("-1^No patient DFN received");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        Map<String, String> provs = new LinkedHashMap<>();
        for (String ien : store.orderIens("DENT228.1")) {
            String rec = store.get("DENT228.1", ien, "0");
            String prov = VistaGlobalStore.pieceOf(rec, "^", 7);
            if (prov.isEmpty() || provs.containsKey(prov)) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!start.isEmpty() && date.compareTo(start) < 0) {
                continue;
            }
            if (!end.isEmpty() && date.compareTo(end) > 0) {
                continue;
            }
            String name = store.get("DIC4", prov, "0");
            String initials = store.get("DIC4", prov, "1");
            provs.put(prov, prov + "^" + (initials == null ? "" : initials) + "^0^" + (name == null ? "" : name));
        }
        String duz = req.duz();
        if (duz != null && !duz.isEmpty() && !provs.containsKey(duz)) {
            String name = store.get("DIC4", duz, "0");
            String initials = store.get("DIC4", duz, "1");
            provs.put(duz, duz + "^-1^" + (initials == null ? "" : initials) + "^" + (name == null ? "" : name));
        }
        if (provs.isEmpty()) {
            out.add("-1^No providers found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.addAll(provs.values());
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}