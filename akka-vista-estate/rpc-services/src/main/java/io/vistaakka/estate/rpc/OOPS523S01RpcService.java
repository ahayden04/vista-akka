package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OOPS523S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OOPS";
    }

    @Override
    public int packageIen() {
        return 523;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "OOPS EMPLOYEE DATA",
                "OOPS GET ASISTS CASE",
                "OOPS GET BODY PART",
                "OOPS GET CKRANGE",
                "OOPS GET DEFAULT MD",
                "OOPS GET DETAIL LOCATION",
                "OOPS GET SINGLE FIELD",
                "OOPS GET STATION INFORMATION",
                "OOPS GET SUPERVISOR",
                "OOPS MULTIPLE DATA",
                "OOPS REMOTE GET USER OPTIONS",
                "OOPS REPLACE DATE/TIME",
                "OOPS SENSITIVE DATA",
                "OOPS VALIDATE TIME",
                "OOPS ZIP CODE MISMATCH CHECK",
                "OOPS GET CASE NUMBERS",
                "OOPS GET DATA",
                "OOPS GET FAC SHORT LIST",
                "OOPS GET NOI CODE",
                "OOPS GET UNION",
                "OOPS GET WITNESSES",
                "OOPS LIST CAS",
                "OOPS WCEDIT",
                "OOPS CHECK PAID EMP DATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "OOPS EMPLOYEE DATA" -> employeeData(req, store);
            case "OOPS GET ASISTS CASE" -> asistsCase(req, store);
            case "OOPS GET BODY PART" -> bodyPart(req, store);
            case "OOPS GET CKRANGE" -> ckRange(req, store);
            case "OOPS GET DEFAULT MD" -> defaultMd(req, store);
            case "OOPS GET DETAIL LOCATION" -> detailLocation(req, store);
            case "OOPS GET SINGLE FIELD" -> singleField(req, store);
            case "OOPS GET STATION INFORMATION" -> stationInfo(req, store);
            case "OOPS GET SUPERVISOR" -> supervisor(req, store);
            case "OOPS MULTIPLE DATA" -> multipleData(req, store);
            case "OOPS REMOTE GET USER OPTIONS" -> userOptions(req, store);
            case "OOPS REPLACE DATE/TIME" -> replaceDateTime(req, store);
            case "OOPS SENSITIVE DATA" -> sensitiveData(req, store);
            case "OOPS VALIDATE TIME" -> validateTime(req, store);
            case "OOPS ZIP CODE MISMATCH CHECK" -> zipCheck(req, store);
            case "OOPS GET CASE NUMBERS" -> caseNumbers(req, store);
            case "OOPS GET DATA" -> getData(req, store);
            case "OOPS GET FAC SHORT LIST" -> facShortList(req, store);
            case "OOPS GET NOI CODE" -> noiCode(req, store);
            case "OOPS GET UNION" -> union(req, store);
            case "OOPS GET WITNESSES" -> witnesses(req, store);
            case "OOPS LIST CAS" -> listCas(req, store);
            case "OOPS WCEDIT" -> wcEdit(req, store);
            case "OOPS CHECK PAID EMP DATA" -> checkPaidEmp(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse employeeData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO SSN OR NAME PROVIDED"));
        }
        List<String> matches = store.searchByNamePrefix("VA200", name, 500);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO PAID EMPLOYEE FOUND"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String ssn = VistaGlobalStore.pieceOf(store.get("VA200", ien, "0"), "^", 9);
            if (ssn.startsWith("000")) {
                continue;
            }
            String term = store.get("VA200", ien, "9.2");
            if (!term.isEmpty() && term.compareTo(java.time.LocalDate.now().toString()) < 0) {
                continue;
            }
            String line = store.get("VA200", ien, "0");
            out.add(line);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO PAID EMPLOYEE FOUND"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse asistsCase(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO SSN OR NAME PROVIDED"));
        }
        List<String> matches = store.searchByNamePrefix("DPT", name, 500);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO ASISTS CASE FOUND"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String line = store.get("DPT", ien, "0");
            if (line.isEmpty()) {
                continue;
            }
            out.add(line);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO SELECTABLE CASES FOUND"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bodyPart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("SC")) {
            String data = store.get("SC", ien, "0");
            if (data.isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(data, "^", 2);
            if (code.isEmpty() || isNumeric(code)) {
                continue;
            }
            String grpIen = VistaGlobalStore.pieceOf(data, "^", 3);
            String grpName = "";
            if (!grpIen.isEmpty()) {
                grpName = VistaGlobalStore.pieceOf(store.get("SC", grpIen, "0"), "^", 1);
            }
            out.add(VistaGlobalStore.pieceOf(data, "^", 1) + " - " + code + "^" + grpName);
            count++;
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ckRange(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String field = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (ien.isEmpty() || file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("*"));
        }
        String code = store.get("DIC4", ien, field);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("*"));
        }
        StringBuilder sb = new StringBuilder("*");
        for (String part : code.split(",")) {
            if (part.isEmpty()) {
                continue;
            }
            if (part.contains("-")) {
                String[] range = part.split("-");
                try {
                    int lo = Integer.parseInt(range[0].trim());
                    int hi = Integer.parseInt(range[1].trim());
                    for (int d = lo; d <= hi; d++) {
                        sb.append(",").append(d);
                    }
                } catch (NumberFormatException ignored) {
                    // skip malformed range
                }
            } else {
                sb.append(",").append(part.trim());
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
    }

    private VistaRpc.RpcResponse defaultMd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("0^No Valid Results");
        if (ien.isEmpty() || !isNumeric(ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sta = VistaGlobalStore.pieceOf(store.get("DPT", ien, "2162A"), "^", 9);
        if (sta.isEmpty() || !isNumeric(sta)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String pIen = "";
        for (String cand : store.orderIens("VA200")) {
            if (cand.equals(sta)) {
                pIen = cand;
                break;
            }
        }
        if (pIen.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String data = store.get("VA200", pIen, "0");
        if (VistaGlobalStore.pieceOf(data, "^", 2).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, "1^Valid Results");
        out.add(VistaGlobalStore.pieceOf(data, "^", 2));
        out.add(VistaGlobalStore.pieceOf(data, "^", 3));
        out.add(VistaGlobalStore.pieceOf(data, "^", 4));
        out.add("");
        out.add(VistaGlobalStore.pieceOf(data, "^", 6));
        out.add(VistaGlobalStore.pieceOf(data, "^", 7));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse detailLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String sta = VistaGlobalStore.pieceOf(input, "^", 2);
        String fien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (file.isEmpty() || sta.isEmpty() || fien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("MISSING PARAMETERS"));
        }
        String rec = "";
        for (String cand : store.orderIens("DIC4")) {
            if (cand.equals(sta)) {
                rec = cand;
                break;
            }
        }
        if (rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("NO DETAIL LOCATIONS LOADED"));
        }
        List<String> out = new ArrayList<>();
        for (String data : store.orderIens("DIC42")) {
            out.add(data + "^" + rec);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("NO DETAIL LOCATIONS LOADED"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse singleField(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String fld = req.arg(1);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No data.  Missing Record Identifier.");
        }
        String file = VistaGlobalStore.pieceOf(fld, "^", 1);
        String field = VistaGlobalStore.pieceOf(fld, "^", 2);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No data.  Missing File or Field information.");
        }
        String data = store.get("DPT", ien, field);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No data.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), data);
    }

    private VistaRpc.RpcResponse stationInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sta = req.arg(0);
        if (sta.isEmpty() || !store.exists("DIC4", sta)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("INVALID STATION"));
        }
        String name = store.get("DIC4", sta, "0");
        if (VistaGlobalStore.pieceOf(name, "^", 1).isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("INVALID STATION"));
        }
        String state = store.get("DIC4", sta, ".02");
        String city = store.get("DIC4", sta, "1.03");
        String addr = store.get("DIC4", sta, "1.01");
        String zip = store.get("DIC4", sta, "1.04");
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of(addr + "^" + city + "^" + state + "^" + zip));
    }

    private VistaRpc.RpcResponse supervisor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String empSsn = req.arg(1);
        if (name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO SSN OR NAME PROVIDED"));
        }
        List<String> matches = store.searchByNamePrefix("VA200", name, 500);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO NEW PERSON FOUND"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : matches) {
            String line = store.get("VA200", ien, "0");
            if (line.isEmpty()) {
                continue;
            }
            String ssn = VistaGlobalStore.pieceOf(line, "^", 3);
            if (!empSsn.isEmpty() && ssn.equals(empSsn)) {
                continue;
            }
            out.add(line);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO VALID SELECTION"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse multipleData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String data = req.arg(1);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String field = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (ien.isEmpty() || file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Invalid parameters cannot continue"));
        }
        if (!data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Record Accessed, no data"));
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("DPT")) {
            String line = store.get("DPT", sub, field);
            if (!line.isEmpty()) {
                out.add(line);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Record Accessed, no data"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userOptions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^^^^^^^");
        }
        String ssn = store.get("VA200", duz, "9");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                duz + "^0^0^0^0^0^0^" + ssn + "^2.31.1.0");
    }

    private VistaRpc.RpcResponse replaceDateTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String date = req.arg(0);
        String flag = req.arg(1);
        if (date.isEmpty() || flag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String formatted = VistaGlobalStore.formatFmDate(date);
        if (formatted == null || formatted.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "DATE ERROR");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), formatted);
    }

    private VistaRpc.RpcResponse sensitiveData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sduz = req.arg(0);
        String emp = req.arg(1);
        if (sduz.isEmpty() || emp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "MISSING PARAMETERS");
        }
        String name = store.get("VA200", sduz, "0");
        String supName = VistaGlobalStore.pieceOf(name, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "OOPS SENSITIVE DATA^" + supName + "^" + emp);
    }

    private VistaRpc.RpcResponse validateTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String idt = req.arg(0);
        String pdt = req.arg(1);
        String flag = req.arg(2);
        if (flag.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("FLAG ERROR"));
        }
        if (idt.isEmpty() || pdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DATE ERROR"));
        }
        int f;
        try {
            f = Integer.parseInt(flag.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("FLAG ERROR"));
        }
        String idtF = VistaGlobalStore.formatFmDate(idt);
        String pdtF = VistaGlobalStore.formatFmDate(pdt);
        if (idtF == null || idtF.isEmpty() || pdtF == null || pdtF.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DATE ERROR"));
        }
        int cmp = pdtF.compareTo(idtF);
        boolean valid = switch (f) {
            case -2 -> cmp <= 0;
            case -1 -> cmp < 0;
            case 0 -> cmp == 0;
            case 1 -> cmp > 0;
            case 2 -> cmp >= 0;
            default -> false;
        };
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of(valid ? "VALID DATE" : "DATE ERROR"));
    }

    private VistaRpc.RpcResponse zipCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String zip = VistaGlobalStore.pieceOf(data, "^", 1);
        String state = VistaGlobalStore.pieceOf(data, "^", 2);
        if (zip.isEmpty() || state.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "MISSING PARAMETERS");
        }
        String found = "";
        for (String ien : store.orderIens("DIC49")) {
            String z = store.get("DIC49", ien, "0");
            if (VistaGlobalStore.pieceOf(z, "^", 1).equals(zip)) {
                found = VistaGlobalStore.pieceOf(z, "^", 2);
                break;
            }
        }
        if (found.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ZIP CODE NOT FOUND");
        }
        if (!found.equals(state)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "STATE MISMATCH ON ZIP");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "VALID ZIP/STATE");
    }

    private VistaRpc.RpcResponse caseNumbers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String person = req.arg(0);
        if (person.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        String type = VistaGlobalStore.pieceOf(person, "^", 1);
        if ("4".equals(type)) {
            String cnum = VistaGlobalStore.pieceOf(person, "^", 2);
            if (cnum.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Cases Selectable"));
            }
            for (String ien : store.orderIens("DPT")) {
                String line = store.get("DPT", ien, "0");
                if (VistaGlobalStore.pieceOf(line, "^", 1).equals(cnum)) {
                    out.add(cnum + "^" + ien);
                }
            }
            if (out.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Cases Selectable"));
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String ien : store.orderIens("DPT")) {
            String line = store.get("DPT", ien, "0");
            if (!line.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(line, "^", 1) + "^" + ien);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Cases Selectable"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String field = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (ien.isEmpty() || file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String data = store.get("DPT", ien, field);
        if (data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(data));
    }

    private VistaRpc.RpcResponse facShortList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String name = store.get("DIC4", ien, "0");
            String sname = VistaGlobalStore.pieceOf(name, "^", 1);
            if (sname.isEmpty()) {
                continue;
            }
            String snum = store.get("DIC4", ien, "99");
            out.add(ien + ":" + sname + " = " + snum);
        }
        out.add("999999:All Stations");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse noiCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String opt = req.arg(0);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String data = store.get("SC", ien, "0");
            if (data.isEmpty()) {
                continue;
            }
            String des = VistaGlobalStore.pieceOf(data, "^", 1);
            String code = VistaGlobalStore.pieceOf(data, "^", 2);
            if ("CA1".equals(opt) && code.startsWith("T")) {
                out.add(ien + ":" + des + " - " + code);
            } else if ("CA2".equals(opt) && !code.startsWith("T")) {
                out.add(ien + ":" + des + " - " + code);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse union(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            String data = store.get("SC", ien, "0");
            if (data.isEmpty()) {
                continue;
            }
            String supIen = VistaGlobalStore.pieceOf(data, "^", 3);
            String supName = "";
            if (!supIen.isEmpty()) {
                supName = VistaGlobalStore.pieceOf(store.get("VA200", supIen, "0"), "^", 1);
            }
            out.add(data + "^" + supName + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse witnesses(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("DPT")) {
            String line = store.get("DPT", sub, "CA1W");
            if (line.isEmpty()) {
                continue;
            }
            out.add(line);
            String comment = store.get("DPT", sub, "CA1W1");
            if (!comment.isEmpty()) {
                out.add(comment);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listCas(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ssn = VistaGlobalStore.pieceOf(input, "^", 1);
        String file = VistaGlobalStore.pieceOf(input, "^", 2);
        String caller = VistaGlobalStore.pieceOf(input, "^", 3);
        if (ssn.isEmpty() || file.isEmpty() || caller.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Missing parameters - cannot continue"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String line = store.get("DPT", ien, "0");
            if (line.isEmpty()) {
                continue;
            }
            String cnum = VistaGlobalStore.pieceOf(line, "^", 1);
            out.add(cnum + "^" + ien);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No Cases Selectable"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse wcEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String caller = req.arg(1);
        String form = req.arg(2);
        if (ien.isEmpty() || caller.isEmpty() || form.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        if (!"CA1".equals(form)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String duz = req.duz();
        String sup = "";
        if (duz != null && !duz.isEmpty()) {
            sup = VistaGlobalStore.pieceOf(store.get("VA200", duz, "0"), "^", 1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sup);
    }

    private VistaRpc.RpcResponse checkPaidEmp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String form = VistaGlobalStore.pieceOf(input, "^", 1);
        String ien = VistaGlobalStore.pieceOf(input, "^", 2);
        if (ien.isEmpty() || form.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "Invalid Input, cannot continue.");
        }
        String status = store.get("DPT", ien, "2");
        String payPlan = store.get("DPT", ien, "10");
        if (!"1".equals(status) || !"OT".equals(payPlan)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Valid");
        }
        String grade = store.get("DPT", ien, "16");
        String step = store.get("DPT", ien, "17");
        String retirement = store.get("DPT", ien, "60");
        if (grade.isEmpty() || step.isEmpty() || retirement.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Invalid data on claim");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Valid");
    }

    private static boolean isNumeric(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (!Character.isDigit(s.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}