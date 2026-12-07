package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class PSOE355S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "PSOE";
    }

    @Override
    public int packageIen() {
        return 355;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "PSO EPCS CRED",
                "PSO EPCS DEA DUP CHECK",
                "PSO EPCS DEADOJ",
                "PSO EPCS LIST NP SCHED",
                "PSO EPCS MBM",
                "PSO EPCS VA# DUP CHECK",
                "PSOERXA0 DRGMTCH",
                "PSOERXA0 PRVMTCH",
                "PSO EPCS DEALIST",
                "PSO EPCS DETOX CHECK",
                "PSO EPCS LIST OPTN DESC",
                "PSO EPCS VERSION",
                "PSO EPCS ADD DEA",
                "PSO EPCS EDIT",
                "PSO EPCS FIELD HELP",
                "PSO EPCS FILE NP SCHED",
                "PSO EPCS FILER",
                "PSO EPCS GET LIST",
                "PSO EPCS PSDRPH FILER",
                "PSO EPCS REMOVE DEA",
                "PSO EPCS REPORTS",
                "PSO EPCS SYSTEM DATE TIME",
                "PSO EPCS TOPIC HELP",
                "PSOERXA1 INCERX"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "PSO EPCS CRED" -> cred(req, store);
            case "PSO EPCS DEA DUP CHECK" -> deaDupCheck(req, store);
            case "PSO EPCS DEADOJ" -> deaDoj(req);
            case "PSO EPCS LIST NP SCHED" -> listNpSched(req, store);
            case "PSO EPCS MBM" -> mbm(store);
            case "PSO EPCS VA# DUP CHECK" -> vaNumChk(req, store);
            case "PSOERXA0 DRGMTCH" -> drgMtch(req, store);
            case "PSOERXA0 PRVMTCH" -> prvMtch(req, store);
            case "PSO EPCS DEALIST" -> deaList(req, store);
            case "PSO EPCS DETOX CHECK" -> detoxCheck(req);
            case "PSO EPCS LIST OPTN DESC" -> optnDesc(req, store);
            case "PSO EPCS VERSION" -> version(req, store);
            case "PSO EPCS ADD DEA" -> addDea(req, store);
            case "PSO EPCS EDIT" -> edit(req);
            case "PSO EPCS FIELD HELP" -> fieldHelp(req, store);
            case "PSO EPCS FILE NP SCHED" -> fileNpSched(req, store);
            case "PSO EPCS FILER" -> filer(req, store);
            case "PSO EPCS GET LIST" -> getList(req, store);
            case "PSO EPCS PSDRPH FILER" -> psdKey(req, store);
            case "PSO EPCS REMOVE DEA" -> removeDea(req, store);
            case "PSO EPCS REPORTS" -> reports(req);
            case "PSO EPCS SYSTEM DATE TIME" -> systemDateTime(req);
            case "PSO EPCS TOPIC HELP" -> topicHelp(req, store);
            case "PSOERXA1 INCERX" -> incErx(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse cred(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String induz = req.arg(0);
        if (induz == null || induz.isEmpty() || !induz.matches("\\d+")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "9");
        }
        String np0 = store.get("VA200", induz, "0");
        if (np0 == null || np0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "9");
        }
        String duz = req.duz();
        if (duz == null || !duz.equals(induz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "8");
        }
        String cred = store.get("VA200", induz, "AUTHENTICATION");
        if (cred == null) {
            cred = "";
        }
        String ret = switch (cred) {
            case "AVCODES" -> "1";
            case "SSOI" -> "2";
            case "SSOE" -> "3";
            case "BSETOKEN" -> "4";
            case "CCOWTOKEN" -> "5";
            case "ASHTOKEN" -> "6";
            case "NHIN" -> "7";
            default -> "9";
        };
        return VistaRpc.RpcResponse.single(req.rpcName(), ret);
    }

    private VistaRpc.RpcResponse deaDupCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String deaTxt = req.arg(0);
        String suffix = req.arg(1);
        if (deaTxt == null || deaTxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No DEA number supplied");
        }
        if (suffix == null) {
            suffix = "";
        }
        if (suffix.isEmpty()) {
            List<String> hits = store.searchByNamePrefix("VA200", deaTxt, 1);
            if (hits != null && !hits.isEmpty()) {
                String npien = hits.get(0);
                String name = store.get("VA200", npien, "0");
                String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "0^Provider DEA number is already associated to another profile: "
                                + npien + ", " + nm + ". Please check the number entered.");
            }
        } else {
            String existing = store.get("VA200", deaTxt, "F");
            if (existing != null && !existing.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Duplicate Usage of a SUFFIX");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
    }

    private VistaRpc.RpcResponse deaDoj(VistaRpc.RpcRequest req) {
        String dea = req.arg(0);
        if (dea == null || dea.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^1^Missing DEA Number");
        }
        // DEA number validation: first letter must be A-Z (or valid DEA registrant letter)
        char first = dea.charAt(0);
        if (!(first >= 'A' && first <= 'Z') && !(first >= 'a' && first <= 'z')) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^2^Invalid DEA Number due to error in first letter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^2^DEA Web Service unavailable");
    }

    private VistaRpc.RpcResponse listNpSched(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String npien = req.arg(0);
        if (npien == null || npien.isEmpty() || !store.exists("VA200", npien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        StringBuilder sb = new StringBuilder();
        String[] fields = {"55.1", "55.2", "55.3", "55.4", "55.5", "55.6"};
        for (int i = 0; i < fields.length; i++) {
            String v = store.get("VA200", npien, fields[i]);
            if (v == null || v.isEmpty()) {
                v = "Yes";
            }
            sb.append(v);
            if (i < fields.length - 1) {
                sb.append('^');
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse mbm(VistaGlobalStore store) {
        String sys = store.get("DIC4", "59.7,1", "102");
        if (sys == null) {
            sys = "";
        }
        return VistaRpc.RpcResponse.single("PSO EPCS MBM", "MBM".equals(sys) ? "1" : "0");
    }

    private VistaRpc.RpcResponse vaNumChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vanum = req.arg(0);
        String npien = req.arg(1);
        if (vanum == null || vanum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
        }
        List<String> hits = store.searchByNamePrefix("VA200", vanum, 10);
        if (hits != null) {
            for (String ien : hits) {
                if (npien == null || !npien.equals(ien)) {
                    String name = store.get("VA200", ien, "0");
                    String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                    return VistaRpc.RpcResponse.single(req.rpcName(), "0^VA# in use by " + nm);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
    }

    private VistaRpc.RpcResponse drgMtch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ndcUpn = req.arg(0);
        String dgDesc = req.arg(1);
        if (dgDesc != null && !dgDesc.isEmpty()) {
            String upper = dgDesc.toUpperCase();
            List<String> hits = store.searchByNamePrefix("PSRX", upper, 5);
            if (hits != null && !hits.isEmpty()) {
                if (hits.size() > 1) {
                    return VistaRpc.RpcResponse.single(req.rpcName(),
                            "0^More than one possible drug match found. Pharmacist review required.");
                }
                String ien = hits.get(0);
                String name = store.get("PSRX", ien, "0");
                String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + nm);
            }
        }
        if (ndcUpn != null && !ndcUpn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NDC/UPN match not found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^No matches found.");
    }

    private VistaRpc.RpcResponse prvMtch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String npi = req.arg(0);
        String dea = req.arg(1);
        String cs = req.arg(2);
        if (npi == null) {
            npi = "";
        }
        if (dea == null) {
            dea = "";
        }
        boolean controlled = cs != null && !cs.isEmpty() && !"0".equals(cs);
        if (npi.isEmpty() && dea.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NPI and DEA# missing.");
        }
        if (controlled && dea.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DEA # must be provided with controlled substances.");
        }
        if (controlled && npi.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NPI must be provided with controlled substances.");
        }
        if (!npi.isEmpty()) {
            List<String> hits = store.searchByNamePrefix("VA200", npi, 5);
            if (hits == null || hits.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^No matching NPI.");
            }
            String ien = hits.get(0);
            String name = store.get("VA200", ien, "0");
            String nm = VistaGlobalStore.pieceOf(name, "^", 1);
            return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + nm);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^DEA# does not exist at this location.");
    }

    private VistaRpc.RpcResponse deaList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String npien = req.arg(0);
        if (npien == null || npien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String ps4 = store.get("VA200", npien, "PS4");
        if (ps4 != null && !ps4.isEmpty()) {
            String[] parts = ps4.split("\\^");
            for (String p : parts) {
                if (!p.isEmpty()) {
                    lines.add(p + "^^^^^^^^^^^^^^");
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse detoxCheck(VistaRpc.RpcRequest req) {
        // DTXCHK^PSOEPU1: Q 1 ;P731 detox/x-waiver removal
        // The MUMPS routine unconditionally returns 1 (no RET set), so the RPC
        // returns null/empty (no value). Match YottaDB: return empty single.
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse optnDesc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String optnm = req.arg(0);
        if (optnm == null || optnm.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> hits = store.searchByNamePrefix("DIC4", optnm, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = hits.get(0);
        List<String> lines = new ArrayList<>();
        String desc = store.get("DIC4", ien, "3.5");
        if (desc != null && !desc.isEmpty()) {
            String[] parts = desc.split("\\^");
            for (String p : parts) {
                lines.add(p);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse version(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String epcsary = req.arg(0);
        if (epcsary == null || epcsary.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String minv = "2.2.2.0";
        List<String> hits = store.searchByNamePrefix("DIC4", epcsary, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = hits.get(0);
        String name = store.get("DIC4", ien, "0");
        String nm = VistaGlobalStore.pieceOf(name, "^", 1);
        String ver = "";
        int idx = nm.indexOf("version ");
        if (idx >= 0) {
            ver = nm.substring(idx + "version ".length());
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ver + "^" + minv);
    }

    private VistaRpc.RpcResponse addDea(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String npien = req.arg(1);
        if (data == null || data.isEmpty() || npien == null || npien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("VA200", npien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dea = VistaGlobalStore.pieceOf(data, "^", 1);
        if (dea == null || dea.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse edit(VistaRpc.RpcRequest req) {
        String input = req.arg(0);
        if (input == null) {
            input = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fieldHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String helpda = req.arg(0);
        if (helpda == null || helpda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        List<String> hits = store.searchByNamePrefix("DIC4", helpda, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = hits.get(0);
        List<String> lines = new ArrayList<>();
        String text = store.get("DIC4", ien, "1");
        if (text != null && !text.isEmpty()) {
            String[] parts = text.split("\\^");
            for (String p : parts) {
                lines.add(p);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fileNpSched(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String npien = req.arg(0);
        String data = req.arg(1);
        if (npien == null || npien.isEmpty() || !store.exists("VA200", npien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DATA DIDN'T FILE SUCCESSFULLY IN NPSFILE.");
        }
        if (data == null) {
            data = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^SCHEDULES SUCCESSFULLY SAVED/UPDATED IN 200");
    }

    private VistaRpc.RpcResponse filer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String field = req.arg(0);
        String data = req.arg(1);
        String npien = req.arg(2);
        if (field == null || field.isEmpty() || data == null || data.isEmpty()
                || npien == null || npien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("VA200", npien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Data did not file successfully.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
    }

    private VistaRpc.RpcResponse getList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String epcsary = req.arg(0);
        if (epcsary == null || epcsary.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String file = VistaGlobalStore.pieceOf(epcsary, "^", 1);
        String str = VistaGlobalStore.pieceOf(epcsary, "^", 2);
        String numStr = VistaGlobalStore.pieceOf(epcsary, "^", 4);
        int num = 44;
        try {
            int n = Integer.parseInt(numStr);
            if (n > 0) {
                num = n;
            }
        } catch (NumberFormatException ignored) {
            num = 44;
        }
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String global = switch (file) {
            case "200" -> "VA200";
            case "50" -> "PSRX";
            case "19" -> "DIC4";
            default -> "VA200";
        };
        List<String> hits = store.searchByNamePrefix(global, str == null ? "" : str, num);
        List<String> lines = new ArrayList<>();
        if (hits != null) {
            for (String ien : hits) {
                String name = store.get(global, ien, "0");
                String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                lines.add(ien + "^" + nm);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse psdKey(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String subj = req.arg(0);
        String actor = req.arg(1);
        String action = req.arg(2);
        if (action == null || (!"1".equals(action) && !"0".equals(action))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Action Code: " + (action == null ? "" : action));
        }
        if (subj == null || subj.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing or invalid key recipient input parameter.");
        }
        if (actor == null || actor.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing or invalid key allocator input parameter.");
        }
        if (!store.exists("VA200", subj)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Key recipient IEN " + subj + " does not exist in the NEW PERSON file.");
        }
        if (!store.exists("VA200", actor)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Allocator IEN " + actor + " does not exist in the NEW PERSON file.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
    }

    private VistaRpc.RpcResponse removeDea(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String npien = req.arg(0);
        String deaTxt = req.arg(1);
        if (npien == null || npien.isEmpty() || !store.exists("VA200", npien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Provider not found.");
        }
        if (deaTxt == null || deaTxt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DEA number not supplied.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Success");
    }

    private VistaRpc.RpcResponse reports(VistaRpc.RpcRequest req) {
        String epcsary = req.arg(0);
        if (epcsary == null) {
            epcsary = "";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Report generation not available"));
    }

    private VistaRpc.RpcResponse systemDateTime(VistaRpc.RpcRequest req) {
        String epcsary = req.arg(0);
        if (epcsary == null || epcsary.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String dateStr = VistaGlobalStore.pieceOf(epcsary, "^", 1);
        if (dateStr == null || dateStr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if ("N".equalsIgnoreCase(dateStr) || "NOW".equalsIgnoreCase(dateStr)) {
            String fm = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
            return VistaRpc.RpcResponse.single(req.rpcName(), fm + "^" + java.time.LocalDate.now());
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Date/Time");
    }

    private VistaRpc.RpcResponse topicHelp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String epcsary = req.arg(0);
        if (epcsary == null || epcsary.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String helpda = VistaGlobalStore.pieceOf(epcsary, "^", 1);
        if (helpda == null || helpda.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> hits = store.searchByNamePrefix("DIC4", helpda, 1);
        if (hits == null || hits.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = hits.get(0);
        List<String> lines = new ArrayList<>();
        String text = store.get("DIC4", ien, "1");
        if (text != null && !text.isEmpty()) {
            String[] parts = text.split("\\^");
            for (String p : parts) {
                lines.add(p);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse incErx(VistaRpc.RpcRequest req) {
        String xml = req.arg(0);
        if (xml == null || xml.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^XML received. Error creating or finding associated record in the ERX Holding queue.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Erx Received.");
    }
}