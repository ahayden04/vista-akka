package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OOPS523S03RpcService implements VistaRpcService {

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
                "OOPS NEEDLESTICK LOG",
                "OOPS NEW PERSON DATA",
                "OOPS PUT UNION",
                "OOPS RELEASE RECORD LOCK",
                "OOPS SELECT CA7",
                "OOPS SET DETAIL LOCATION",
                "OOPS SET DUAL BENEFITS DATA",
                "OOPS SET FIELD",
                "OOPS SET OSHA300A",
                "OOPS SET RECORD LOCK",
                "OOPS SIGN CA7",
                "OOPS SIGNATURE VALIDATION",
                "OOPS VALIDATE AND SIGN",
                "OOPS WITNESS CREATE",
                "OOPS WITNESS DELETE",
                "OOPS WITNESS EDIT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "OOPS NEEDLESTICK LOG" -> needlestickLog(req, store);
            case "OOPS NEW PERSON DATA" -> newPersonData(req, store);
            case "OOPS PUT UNION" -> putUnion(req, store);
            case "OOPS RELEASE RECORD LOCK" -> releaseRecordLock(req, store);
            case "OOPS SELECT CA7" -> selectCa7(req, store);
            case "OOPS SET DETAIL LOCATION" -> setDetailLocation(req, store);
            case "OOPS SET DUAL BENEFITS DATA" -> setDualBenefits(req, store);
            case "OOPS SET FIELD" -> setField(req, store);
            case "OOPS SET OSHA300A" -> setOsha300a(req, store);
            case "OOPS SET RECORD LOCK" -> setRecordLock(req, store);
            case "OOPS SIGN CA7" -> signCa7(req, store);
            case "OOPS SIGNATURE VALIDATION" -> signatureValidation(req, store);
            case "OOPS VALIDATE AND SIGN" -> validateAndSign(req, store);
            case "OOPS WITNESS CREATE" -> witnessCreate(req, store);
            case "OOPS WITNESS DELETE" -> witnessDelete(req, store);
            case "OOPS WITNESS EDIT" -> witnessEdit(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse needlestickLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String startDate = VistaGlobalStore.pieceOf(input, "^", 1);
        String endDate = VistaGlobalStore.pieceOf(input, "^", 2);
        String station = VistaGlobalStore.pieceOf(input, "^", 3);
        String includeName = VistaGlobalStore.pieceOf(input, "^", 4);
        if (isBlank(startDate) || isBlank(endDate) || isBlank(station) || isBlank(includeName)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Input parameters missing, cannot run report."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("Processing...");
        List<String> iens = store.orderIens("OOPS2260");
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String occ = store.piece("OOPS2260", ien, "0", 4);
            if (isBlank(occ)) {
                continue;
            }
            String occFm = VistaGlobalStore.formatFmDate(occ);
            if (occFm == null || occFm.compareTo(startDate) < 0 || occFm.compareTo(endDate) > 0) {
                continue;
            }
            String st = store.piece("OOPS2260", ien, "0", 3);
            if (!"ALL".equalsIgnoreCase(station) && !station.equals(st)) {
                continue;
            }
            String person = store.piece("OOPS2260", ien, "0", 1);
            String name = store.get("DPT", person, "0");
            String display = "Y".equalsIgnoreCase(includeName) ? name : "*****";
            count++;
            lines.add(count + "^" + ien + "^" + occFm + "^" + display);
        }
        if (count == 0) {
            lines.add("No records found for the selected criteria.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse newPersonData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        if (isBlank(name)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^NO SSN OR NAME PROVIDED"));
        }
        List<String> matches = store.searchByNamePrefix("DPT", name, 500);
        List<String> lines = new ArrayList<>();
        if (matches == null || matches.isEmpty()) {
            lines.add("^NO NEW PERSON FOUND");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String duz = req.duz();
        boolean sameFlag = false;
        int idx = 0;
        for (String ien : matches) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String ssn = store.piece("DPT", ien, "0", 5);
            if (!isBlank(ssn) && store.exists("VA200", ssn)) {
                continue;
            }
            if (duz != null && duz.equals(ien)) {
                sameFlag = true;
                continue;
            }
            String term = store.get("DPT", ien, "9.2");
            if (!isBlank(term)) {
                String termFm = VistaGlobalStore.formatFmDate(term);
                String today = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
                if (termFm != null && today != null && termFm.compareTo(today) < 0) {
                    continue;
                }
            }
            idx++;
            String rec = store.get("DPT", ien, "0");
            lines.add(idx + "^" + (rec == null ? "" : rec));
        }
        if (lines.isEmpty()) {
            if (sameFlag) {
                lines.add("^CANNOT CREATE CASE FOR YOURSELF");
            } else {
                lines.add("^NO SELECTABLE CASES FOUND");
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse putUnion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String name = VistaGlobalStore.pieceOf(input, "^", 2);
        if (isBlank(name)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No Changes Filed");
        }
        String acronym = VistaGlobalStore.pieceOf(input, "^", 3);
        String rep = VistaGlobalStore.pieceOf(input, "^", 4);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Union Add Successful.");
        }
        if (!store.exists("OOPS2263.7", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Union Update NOT Successful.");
        }
        String existing = store.get("OOPS2263.7", ien, "0");
        if (existing != null && existing.equals(name + "^" + acronym + "^" + rep)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No Changes Filed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Union Update Successful.");
    }

    private VistaRpc.RpcResponse releaseRecordLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Need Record Number to proceed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "RECORD UNLOCKED");
    }

    private VistaRpc.RpcResponse selectCa7(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String person = req.arg(0);
        String call = req.arg(1);
        String file = VistaGlobalStore.pieceOf(call, "^", 1);
        String caller = VistaGlobalStore.pieceOf(call, "^", 2);
        List<String> lines = new ArrayList<>();
        if (isBlank(person) || isBlank(call) || isBlank(file)) {
            lines.add("Not enough info - can't process request");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String duz = req.duz();
        String essn = isBlank(duz) ? "" : store.piece("DPT", duz, "0", 9);
        if ("E".equals(caller) && !person.equals(essn)) {
            lines.add("User SSN, file SSN do not match-form aborted");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        Map<String, String> arr = new LinkedHashMap<>();
        List<String> iens = store.orderIens("OOPS" + file);
        for (String caien : iens) {
            if (caien == null || caien.isEmpty()) {
                continue;
            }
            String ssn = store.piece("OOPS" + file, caien, "SSN", 1);
            if (!person.equals(ssn)) {
                continue;
            }
            if ("E".equals(caller)) {
                String s7 = store.piece("OOPS" + file, caien, "CA7S7", 2);
                String s15 = store.piece("OOPS" + file, caien, "CA7S15", 2);
                if (!isBlank(s7) && !isBlank(s15)) {
                    continue;
                }
            }
            if ("W".equals(caller) && person.equals(essn)) {
                continue;
            }
            String ca7 = store.piece("OOPS" + file, caien, "0", 1);
            arr.put(ca7 == null ? "" : ca7, caien);
        }
        if (arr.isEmpty()) {
            lines.add("No CA7's Selectable");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> keys = new ArrayList<>(arr.keySet());
        int cn = 0;
        for (int i = keys.size() - 1; i >= 0; i--) {
            String ca7 = keys.get(i);
            String caien = arr.get(ca7);
            String doi = store.piece("OOPS" + file, caien, "0", 4);
            cn++;
            lines.add(cn + "^" + ca7 + "^" + caien + "^" + (doi == null ? "" : doi));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse setDetailLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String p1 = req.arg(0);
        String data = req.arg(1);
        String loc = VistaGlobalStore.pieceOf(p1, "^", 1);
        String sta = VistaGlobalStore.pieceOf(p1, "^", 2);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO DATA TO FILE, CANNOT CONTINUE");
        }
        if (isBlank(sta)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO STATION SENT, COULDN'T FILE");
        }
        if (isBlank(loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO LOCATION SENT, COULDN'T FILE");
        }
        if (!store.exists("OOPS2261.4", loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "PROBLEM FILING NEW STATION SUBRECORD");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Filing Successful");
    }

    private VistaRpc.RpcResponse setDualBenefits(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String data = req.arg(1);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No IEN passed in - save failed");
        }
        if (isBlank(data) || data.replace("^", "").isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No data to save");
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No Changes Filed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "UPDATE COMPLETED");
    }

    private VistaRpc.RpcResponse setField(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String value = req.arg(1);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String fldNum = VistaGlobalStore.pieceOf(input, "^", 2);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("UPDATE FAILED"));
        }
        if (!store.exists("OOPS2260", ien) || isBlank(fldNum)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("UPDATE FAILED"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("UPDATE COMPLETE"));
    }

    private VistaRpc.RpcResponse setOsha300a(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sta = req.arg(0);
        String data = req.arg(1);
        if (isBlank(data)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO DATA TO FILE, CANNOT CONTINUE");
        }
        if (isBlank(sta)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOT ENOUGH PARAMETERS, COULDN'T FILE");
        }
        if (!store.exists("OOPS2262", sta)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NO STATION RECORD, COULDN'T FILE");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Filing Successful");
    }

    private VistaRpc.RpcResponse setRecordLock(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Need Record Number to proceed");
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Another User Editing Record, Try Again Later.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "RECORD LOCKED");
    }

    private VistaRpc.RpcResponse signCa7(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String sign = req.arg(1);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String fld = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (isBlank(ien) || isBlank(file) || isBlank(fld)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Invalid Parameters"));
        }
        if (isBlank(sign)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No signature passed in");
        }
        String call;
        if ("48".equals(fld)) {
            call = "E";
        } else if ("84".equals(fld)) {
            call = "W";
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Invalid field number");
        }
        String duz = req.duz();
        String sigBlock = isBlank(duz) ? "" : store.piece("DPT", duz, "20", 2);
        if (isBlank(sigBlock)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No signature block on file");
        }
        if (!store.exists("OOPS" + file, ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Invalid Electronic Signature");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "SIGNED");
    }

    private VistaRpc.RpcResponse signatureValidation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String call = req.arg(1);
        String form = req.arg(2);
        if (isBlank(ien) || isBlank(call) || isBlank(form)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String file;
        if ("CA7".equals(form)) {
            file = "2264";
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node;
        if ("E".equals(call)) {
            node = "CA7S7";
        } else if ("W".equals(call)) {
            node = "CA7S15";
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ver = store.piece("OOPS" + file, ien, "CA7S7", 5);
        if (!"1".equals(ver)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String val;
        if ("E".equals(call)) {
            val = store.piece("OOPS" + file, ien, "CA7S7", 4);
        } else {
            val = store.piece("OOPS" + file, ien, "CA7S15", 11);
        }
        if (isBlank(val)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String esVal = store.piece("OOPS" + file, ien, node, 2);
        if (isBlank(esVal)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String userNum = store.piece("OOPS" + file, ien, node, 1);
        if (isBlank(userNum)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.piece("DPT", userNum, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), name == null ? "" : name);
    }

    private VistaRpc.RpcResponse validateAndSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String sign = req.arg(1);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String form = VistaGlobalStore.pieceOf(input, "^", 2);
        String fld = VistaGlobalStore.pieceOf(input, "^", 3);
        if (isBlank(ien) || isBlank(fld)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("User not Authorized to sign form"));
        }
        if (isBlank(sign)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No signature passed in"));
        }
        if (isBlank(form)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Invalid form"));
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Case not found"));
        }
        String duz = req.duz();
        String sigBlock = isBlank(duz) ? "" : store.piece("DPT", duz, "20", 2);
        if (isBlank(sigBlock)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("No signature block on file"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("SIGNED"));
    }

    private VistaRpc.RpcResponse witnessCreate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String info = req.arg(1);
        String comment = req.arg(2);
        if (isBlank(ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("WITNESS CREATION FAILED"));
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("WITNESS CREATION FAILED"));
        }
        String name = VistaGlobalStore.pieceOf(info, "^", 1);
        if (isBlank(name)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("WITNESS CREATION FAILED"));
        }
        String street = VistaGlobalStore.pieceOf(info, "^", 2);
        String city = VistaGlobalStore.pieceOf(info, "^", 3);
        String state = VistaGlobalStore.pieceOf(info, "^", 4);
        String zip = VistaGlobalStore.pieceOf(info, "^", 5);
        String witDate = VistaGlobalStore.pieceOf(info, "^", 6);
        List<String> lines = new ArrayList<>();
        lines.add("WITNESS CREATED");
        lines.add(name + "^" + street + "^" + city + "^" + state + "^" + zip + "^" + witDate);
        if (!isBlank(comment)) {
            lines.add(comment);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse witnessDelete(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (isBlank(input)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DELETION FAILED"));
        }
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String witNo = VistaGlobalStore.pieceOf(input, "^", 2);
        if (isBlank(ien) || isBlank(witNo)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DELETION FAILED"));
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DELETION FAILED"));
        }
        String witRec = store.get("OOPS2260", ien, "CA1W");
        if (witRec == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DELETION FAILED"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("SUCCESSFULLY DELETED"));
    }

    private VistaRpc.RpcResponse witnessEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String info = req.arg(1);
        String comment = req.arg(2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String witNo = VistaGlobalStore.pieceOf(input, "^", 2);
        if (isBlank(ien) || isBlank(witNo)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("EDIT FAILED"));
        }
        if (!store.exists("OOPS2260", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("EDIT FAILED"));
        }
        String name = VistaGlobalStore.pieceOf(info, "^", 1);
        if (isBlank(name)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("EDIT FAILED"));
        }
        String street = VistaGlobalStore.pieceOf(info, "^", 2);
        String city = VistaGlobalStore.pieceOf(info, "^", 3);
        String state = VistaGlobalStore.pieceOf(info, "^", 4);
        String zip = VistaGlobalStore.pieceOf(info, "^", 5);
        String witDate = VistaGlobalStore.pieceOf(info, "^", 6);
        List<String> lines = new ArrayList<>();
        lines.add("EDIT SUCCESSFUL");
        lines.add(name + "^" + street + "^" + city + "^" + state + "^" + zip + "^" + witDate);
        if (!isBlank(comment)) {
            lines.add(comment);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static boolean isBlank(String s) {
        return s == null || s.isEmpty();
    }
}