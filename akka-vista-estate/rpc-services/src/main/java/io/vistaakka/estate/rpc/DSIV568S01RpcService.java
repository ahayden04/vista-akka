package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIV568S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIV";
    }

    @Override
    public int packageIen() {
        return 568;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "DSIV ACTIVE USER",
            "DSIV DATE CONVERT",
            "DSIV DDR FILER",
            "DSIV DDR FINDER",
            "DSIV DDR GETS ENTRY DATA",
            "DSIV DDR GETS EXTENDED DATA",
            "DSIV DM CHECK",
            "DSIV DM GET STATUS",
            "DSIV DM GET STATUS1",
            "DSIV EXCEPTION REPORT",
            "DSIV EXCEPTION REPORT2",
            "DSIV FM GET FIELD ATTRIB",
            "DSIV FM GET FIELD ATTRIB MULT",
            "DSIV GET EIV PATIENT REPORT",
            "DSIV GET EIV REPORT",
            "DSIV GET ICB AUDIT",
            "DSIV GETS",
            "DSIV GROUP INSURANCE PLAN",
            "DSIV INSURANCE COMPANY",
            "DSIV LIMIT EIV",
            "DSIV LIST ENTERED STATUS",
            "DSIV LIST ENTRIES2",
            "DSIV NO INSURANCE",
            "DSIV PATIENT INSURANCE CHECK"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "DSIV ACTIVE USER" -> activeUser(req, store);
            case "DSIV DATE CONVERT" -> dateConvert(req);
            case "DSIV DDR FILER" -> ddrFiler(req);
            case "DSIV DDR FINDER" -> ddrFinder(req, store);
            case "DSIV DDR GETS ENTRY DATA" -> ddrGets(req, store, false);
            case "DSIV DDR GETS EXTENDED DATA" -> ddrGets(req, store, true);
            case "DSIV DM CHECK" -> dmCheck();
            case "DSIV DM GET STATUS" -> dmGetStatus(req);
            case "DSIV DM GET STATUS1" -> dmGetStatus1(req);
            case "DSIV EXCEPTION REPORT" -> exceptionReport(req);
            case "DSIV EXCEPTION REPORT2" -> exceptionReport2(req);
            case "DSIV FM GET FIELD ATTRIB" -> fmFieldAttrib(req);
            case "DSIV FM GET FIELD ATTRIB MULT" -> fmFieldAttribMult(req);
            case "DSIV GET EIV PATIENT REPORT" -> getEivPatientReport(req, store);
            case "DSIV GET EIV REPORT" -> getEivReport(req, store);
            case "DSIV GET ICB AUDIT" -> getIcbAudit(req, store);
            case "DSIV GETS" -> gets(req, store);
            case "DSIV GROUP INSURANCE PLAN" -> groupInsurancePlan(req, store);
            case "DSIV INSURANCE COMPANY" -> insuranceCompany(req, store);
            case "DSIV LIMIT EIV" -> limitEiv(store);
            case "DSIV LIST ENTERED STATUS" -> listEnteredStatus(store);
            case "DSIV LIST ENTRIES2" -> listEntries2(req, store);
            case "DSIV NO INSURANCE" -> noInsurance(req, store);
            case "DSIV PATIENT INSURANCE CHECK" -> patientInsuranceCheck(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse activeUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("VA200", duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String term = store.piece("VA200", duz, "0", 9);
        if (term != null && !term.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), duz);
    }

    private VistaRpc.RpcResponse dateConvert(VistaRpc.RpcRequest req) {
        String inVal = req.arg(0);
        String inType = req.arg(1);
        String outType = req.arg(2);
        if (inVal == null || inVal.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERR^^No input value received");
        }
        if (outType == null || outType.isEmpty()) {
            outType = "F";
        }
        String fm = VistaGlobalStore.formatFmDate(inVal);
        if (fm == null || fm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERR^^Invalid date");
        }
        String result = switch (outType.toUpperCase()) {
            case "F" -> fm;
            case "E" -> fm;
            case "H" -> fm;
            case "M" -> fm;
            default -> fm;
        };
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse ddrFiler(VistaRpc.RpcRequest req) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String data = req.arg(2);
        if (file == null || file.isEmpty() || iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^Invalid input parameters received",
                "No field values received",
                "No valid fields received"));
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^Invalid input parameters received",
                "No field values received",
                "No valid fields received"));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
    }

    private VistaRpc.RpcResponse ddrFinder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String value = req.arg(5);
        if (file == null || file.isEmpty() || iens == null || iens.isEmpty()
                || field == null || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^1^Lookup values^^^The input parameter that identifies the Lookup values is missing or invalid."));
        }
        if (value == null || value.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^1^Lookup values^^^The input parameter that identifies the Lookup values is missing or invalid."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^0^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrGets(VistaRpc.RpcRequest req, VistaGlobalStore store, boolean extended) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        if (file == null || file.isEmpty() || iens == null || iens.isEmpty()
                || field == null || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data retrieved"));
        }
        if (field.contains("**")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Getting submultiples not supported."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data retrieved"));
    }

    private VistaRpc.RpcResponse dmCheck() {
        return VistaRpc.RpcResponse.single("DSIV DM CHECK", "1");
    }

    private VistaRpc.RpcResponse dmGetStatus(VistaRpc.RpcRequest req) {
        String tranId = req.arg(0);
        if (tranId == null || tranId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Transaction ID required"));
        }
        if (!isNumeric(tranId)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^Input parameter TRANID is invalid: " + tranId));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No status found"));
    }

    private VistaRpc.RpcResponse dmGetStatus1(VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data found, unexpected findings"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data found, unexpected findings"));
    }

    private VistaRpc.RpcResponse exceptionReport(VistaRpc.RpcRequest req) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        if (sdt == null || sdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Start date required"));
        }
        if (edt == null || edt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^End date required"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("~END~"));
    }

    private VistaRpc.RpcResponse exceptionReport2(VistaRpc.RpcRequest req) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String handle = req.arg(2);
        if (sdt == null || sdt.isEmpty() || edt == null || edt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Date range required");
        }
        if (handle == null || handle.isEmpty()) {
            String duz = req.duz() == null || req.duz().isEmpty() ? "0" : req.duz();
            long job = ProcessHandle.current().pid();
            int rnd = (int) (Math.random() * 10000);
            handle = duz + "~" + job + "~" + String.format("%04d", rnd);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1049^" + handle);
    }

    private VistaRpc.RpcResponse fmFieldAttrib(VistaRpc.RpcRequest req) {
        String file = req.arg(0);
        String field = req.arg(1);
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file value received"));
        }
        if (field == null || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No field value received"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No attributes found"));
    }

    private VistaRpc.RpcResponse fmFieldAttribMult(VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file received"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file received"));
    }

    private VistaRpc.RpcResponse getEivPatientReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Patient ien"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Patient ien"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("$$PTPOL$$" + dfn);
        lines.add("$$INS$$^");
        lines.add("$$GRP$$");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getEivReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String buffer = req.arg(0);
        if (buffer == null || buffer.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid Buffer ien"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No eIV Response"));
    }

    private VistaRpc.RpcResponse getIcbAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String buf = req.arg(1);
        String cdt = req.arg(2);
        if (pat == null || pat.isEmpty() || buf == null || buf.isEmpty() || cdt == null || cdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing input parameter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data found");
    }

    private VistaRpc.RpcResponse gets(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String iens = req.arg(0);
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = iens.endsWith(",") ? iens.substring(0, iens.length() - 1) : iens;
        if (!store.exists("IBA355.33", ien) && !store.exists("PSRX", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No data retrieved"));
        }
        List<String> lines = new ArrayList<>();
        String val = store.get("IBA355.33", ien, "0");
        if (val == null || val.isEmpty()) {
            val = store.get("PSRX", ien, "0");
        }
        if (val != null && !val.isEmpty()) {
            lines.add(val);
        }
        if (lines.isEmpty()) {
            lines.add("No data retrieved");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse groupInsurancePlan(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Group Plan name required"));
        }
        List<String> matches = store.searchByNamePrefix("DIC4", name, 50);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No match found"));
        }
        List<String> lines = new ArrayList<>();
        for (String m : matches) {
            lines.add(m);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse insuranceCompany(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Insurance company name required"));
        }
        List<String> matches = store.searchByNamePrefix("DIC4", name, 50);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No match found"));
        }
        List<String> lines = new ArrayList<>();
        for (String m : matches) {
            lines.add(m);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse limitEiv(VistaGlobalStore store) {
        String val = store.get("DIC49", "1", "62.01");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single("DSIV LIMIT EIV", "1^The EIV field is limited");
        }
        if ("0".equals(val)) {
            return VistaRpc.RpcResponse.single("DSIV LIMIT EIV", "0^The EIV field is not limited");
        }
        if ("1".equals(val)) {
            return VistaRpc.RpcResponse.single("DSIV LIMIT EIV", "1^The EIV field is limited");
        }
        return VistaRpc.RpcResponse.single("DSIV LIMIT EIV", val);
    }

    private VistaRpc.RpcResponse listEnteredStatus(VistaGlobalStore store) {
        List<String> iens = store.orderIens("IBA355.33");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array("DSIV LIST ENTERED STATUS", List.of("-1^No Entries Found!"));
        }
        List<String> lines = new ArrayList<>();
        for (String ien : iens) {
            String dt = store.get("IBA355.33", ien, ".01");
            if (dt == null || dt.isEmpty()) {
                dt = store.get("IBA355.33", ien, "0");
            }
            if (dt != null && !dt.isEmpty()) {
                lines.add(ien + "^" + dt);
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No Entries Found!");
        }
        return VistaRpc.RpcResponse.array("DSIV LIST ENTERED STATUS", lines);
    }

    private VistaRpc.RpcResponse listEntries2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String nums = req.arg(3);
        int limit = 50;
        if (nums != null && !nums.isEmpty()) {
            try {
                limit = Integer.parseInt(nums.trim());
            } catch (NumberFormatException e) {
                limit = 50;
            }
        }
        List<String> iens = store.orderIens("IBA355.33");
        if (iens == null || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No records found"));
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String ien : iens) {
            if (count >= limit) {
                break;
            }
            String val = store.get("IBA355.33", ien, "0");
            if (val != null && !val.isEmpty()) {
                lines.add(ien + "^" + val);
                count++;
            }
        }
        if (lines.isEmpty()) {
            lines.add("-1^No records found");
        } else {
            lines.add("$END$");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse noInsurance(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String data = req.arg(1);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid patient"));
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "-1^Invalid input parameters received",
                "No field values received",
                "No valid fields received"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(dfn + "^Data filed successfully"));
    }

    private VistaRpc.RpcResponse patientInsuranceCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String ins = store.get("DPT", dfn, "0");
        if (ins == null || ins.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^MISSING COVERAGE FIELD");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}