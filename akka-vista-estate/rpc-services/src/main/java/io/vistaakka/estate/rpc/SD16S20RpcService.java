package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S20RpcService implements VistaRpcService {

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
                "SDES GET AVAIL BY CLIN LIST",
                "SDES GET PATIENT INQUIRY",
                "SDES SEARCH PROVIDERS",
                "SC BLD NOPC TM LIST",
                "SC BLD PAT APT LIST",
                "SC BLD PAT POS LIST",
                "SC BLD PAT SCDE LIST",
                "SC BLD PAT TM LIST",
                "SC DELETE ENTRY",
                "SC DELETE HISTORY",
                "SC EXTEND FILE LIST",
                "SC FILE ASSOCIATE CLINICS",
                "SC FILE SINGLE VALUE",
                "SC FILER",
                "SC FTEE FILE LIST",
                "SC GET PAT BLOCK",
                "SC LOCK/UNLOCK NODE",
                "SC NEW HISTORY OK",
                "SC VALIDATOR",
                "SCMC FILE INACTIVATION END",
                "SCMC FILER",
                "SCMC FTEE CREATE",
                "SCMC FTEE DELETE",
                "SCMC FTEE UPDATE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "SDES GET AVAIL BY CLIN LIST" -> getAvailByClinList(req, store);
            case "SDES GET PATIENT INQUIRY" -> getPatientInquiry(req, store);
            case "SDES SEARCH PROVIDERS" -> searchProviders(req, store);
            case "SC BLD NOPC TM LIST" -> bldNopcTmList(req, store);
            case "SC BLD PAT APT LIST" -> bldPatAptList(req, store);
            case "SC BLD PAT POS LIST" -> bldPatPosList(req, store);
            case "SC BLD PAT SCDE LIST" -> bldPatScdeList(req, store);
            case "SC BLD PAT TM LIST" -> bldPatTmList(req, store);
            case "SC DELETE ENTRY" -> deleteEntry(req, store);
            case "SC DELETE HISTORY" -> deleteHistory(req, store);
            case "SC EXTEND FILE LIST" -> extendFileList(req, store);
            case "SC FILE ASSOCIATE CLINICS" -> fileAssociateClinics(req, store);
            case "SC FILE SINGLE VALUE" -> fileSingleValue(req, store);
            case "SC FILER" -> filer(req, store);
            case "SC FTEE FILE LIST" -> fteeFileList(req, store);
            case "SC GET PAT BLOCK" -> getPatBlock(req, store);
            case "SC LOCK/UNLOCK NODE" -> lockUnlockNode(req, store);
            case "SC NEW HISTORY OK" -> newHistoryOk(req, store);
            case "SC VALIDATOR" -> validator(req, store);
            case "SCMC FILE INACTIVATION END" -> fileInactivationEnd(req, store);
            case "SCMC FILER" -> smcFiler(req, store);
            case "SCMC FTEE CREATE" -> fteeCreate(req, store);
            case "SCMC FTEE DELETE" -> fteeDelete(req, store);
            case "SCMC FTEE UPDATE" -> fteeUpdate(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse getAvailByClinList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinics = req.arg(1);
        String start = req.arg(2);
        String end = req.arg(3);
        List<String> errors = new ArrayList<>();
        if (clinics == null || clinics.isBlank()) {
            errors.add("Missing clinic list");
        }
        if (start == null || start.isBlank()) {
            errors.add("Missing start date/time");
        }
        if (end == null || end.isBlank()) {
            errors.add("Missing end date/time");
        }
        if (!errors.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), errors);
        }
        List<String> out = new ArrayList<>();
        out.add("ClinicSchedules^" + clinics + "^" + start + "^" + end);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPatientInquiry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("PatientInquiryDetails^0^Missing DFN"));
        }
        String name = store.get("DPT", dfn, "0");
        List<String> out = new ArrayList<>();
        out.add("PatientInquiryDetails^" + dfn + "^" + (name == null ? "" : name));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse searchProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search == null) {
            search = "";
        }
        search = search.replace("\r", "").replace("\n", "").replace("\t", "");
        if (search.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Providers^0^Missing search string"));
        }
        List<String> matches = store.searchByNamePrefix("VA200", search, 50);
        List<String> out = new ArrayList<>();
        out.add("Providers^" + matches.size());
        for (String ien : matches) {
            String name = store.get("VA200", ien, "0");
            out.add(ien + "^" + (name == null ? "" : name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bldNopcTmList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        if (team == null || team.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^0");
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        out.add("SCPCNO^" + iens.size());
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bldPatAptList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        String range = req.arg(1);
        if (clinic == null || clinic.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^0");
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        out.add("SCAPP^" + clinic + "^" + (range == null ? "" : range) + "^" + iens.size());
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bldPatPosList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pos = req.arg(0);
        if (pos == null || pos.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^0");
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        out.add("SCPOS^" + pos + "^" + iens.size());
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bldPatScdeList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String scde = req.arg(0);
        if (scde == null || scde.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^0");
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        out.add("SCSCDE^" + scde + "^" + iens.size());
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bldPatTmList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        if (team == null || team.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^0^0^0");
        }
        List<String> iens = store.orderIens("SC");
        List<String> out = new ArrayList<>();
        out.add("SCTEAM^" + team + "^" + iens.size());
        for (String ien : iens) {
            out.add(ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse deleteEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String root = req.arg(0);
        String ien = req.arg(1);
        if (root == null || root.isBlank() || ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse deleteHistory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        if (file == null || file.isBlank() || ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!"404.52".equals(file) && !"404.58".equals(file) && !"404.59".equals(file)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse extendFileList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fileAssociateClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String entry = req.arg(0);
        if (entry == null || entry.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fileSingleValue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String field = req.arg(2);
        if (file == null || file.isBlank() || ien == null || ien.isBlank() || field == null || field.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse filer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mode = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("[Data]");
        if (mode == null || mode.isBlank()) {
            out.add("[Errors]");
            out.add("An error has occurred.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("+1^1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fteeFileList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse getPatBlock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String job = req.arg(0);
        String jobId = req.arg(1);
        String start = req.arg(2);
        String end = req.arg(3);
        if (job == null || job.isBlank() || jobId == null || jobId.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        int s = parseIntSafe(start, 1);
        int e = parseIntSafe(end, s);
        List<String> out = new ArrayList<>();
        for (int i = s; i <= e; i++) {
            out.add(i + "^" + job + "^" + jobId);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lockUnlockNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = req.arg(0);
        String lockMode = req.arg(1);
        if (node == null || node.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (node.contains(",)")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        if (lockMode != null && !lockMode.isBlank() && !"0".equals(lockMode)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse newHistoryOk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String ien = req.arg(1);
        String date = req.arg(2);
        if (file == null || file.isBlank() || ien == null || ien.isBlank() || date == null || date.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse validator(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String value = req.arg(3);
        List<String> out = new ArrayList<>();
        out.add("[FILLER]");
        out.add("[Data]");
        if (file == null || file.isBlank() || field == null || field.isBlank()) {
            out.add("[Errors]");
            out.add("Missing file or field");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add(value == null ? "" : value);
        out.add(iens == null ? "" : iens);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fileInactivationEnd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        if (info == null || info.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse smcFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mode = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("[Data]");
        if (mode == null || mode.isBlank()) {
            out.add("[Errors]");
            out.add("An error has occurred.");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("+1,^1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fteeCreate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String phien = req.arg(0);
        if (phien == null || phien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing record IEN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fteeDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String phien = req.arg(0);
        String ftien = req.arg(1);
        if (phien == null || phien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing record IEN");
        }
        if (ftien == null || ftien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing FTEE record IEN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse fteeUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String phien = req.arg(0);
        String ftien = req.arg(1);
        if (phien == null || phien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing record IEN");
        }
        if (ftien == null || ftien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing FTEE record IEN");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isBlank()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException ex) {
            return def;
        }
    }
}