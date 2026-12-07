package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VPS574S01RpcService implements VistaRpcService {

    private static final String TYPE_REQUIRED =
            "TYPE IS REQUIRED (VALID TYPE: SSN, DFN, ICN OR VIC/CAC)";
    private static final String INVALID_TYPE =
            "INVALID TYPE (VALID TYPE: SSN, DFN, ICN OR VIC/CAC)";

    @Override
    public String packagePrefix() {
        return "VPS";
    }

    @Override
    public int packageIen() {
        return 574;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VPS ENHANCED GET PATIENT DEMO",
                "VPS GET ALL CLINICS",
                "VPS GET APPOINTMENTS",
                "VPS GET CHANGED APPOINTMENTS",
                "VPS GET CLINIC",
                "VPS GET LAST MRAR",
                "VPS GET PATIENT DEMOGRAPHIC",
                "VPS GET SURVEY DATA",
                "VPS GET2 PATIENT DEMOGRAPHIC",
                "VPS PATIENT CHECK-IN",
                "VPS RETRIEVE PATIENT VITALS",
                "VPS GET MRAR PDO",
                "VPS EDIT PATIENT DEMOGRAPHIC",
                "VPS FULLSSN",
                "VPS GET ALLERGIES",
                "VPS GET CLINICAL REMINDERS",
                "VPS GET DFN",
                "VPS GET PRINTERS",
                "VPS GET SITES",
                "VPS LAST5",
                "VPS LIST ALL",
                "VPS PATIENT PRE-REGISTRATION",
                "VPS PATIENT WRISTBAND PRINT",
                "VPS PRINT PATIENT LABEL"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "RPC name not supplied");
        }
        return switch (rpc) {
            case "VPS ENHANCED GET PATIENT DEMO" -> enhancedDemo(req, store);
            case "VPS GET ALL CLINICS" -> allClinics(req, store);
            case "VPS GET APPOINTMENTS" -> getAppointments(req, store);
            case "VPS GET CHANGED APPOINTMENTS" -> getChangedAppointments(req, store);
            case "VPS GET CLINIC" -> getClinic(req, store);
            case "VPS GET LAST MRAR" -> getLastMrar(req, store);
            case "VPS GET PATIENT DEMOGRAPHIC" -> getPatientDemo(req, store);
            case "VPS GET SURVEY DATA" -> getSurveyData(req, store);
            case "VPS GET2 PATIENT DEMOGRAPHIC" -> get2PatientDemo(req, store);
            case "VPS PATIENT CHECK-IN" -> patientCheckIn(req, store);
            case "VPS RETRIEVE PATIENT VITALS" -> retrieveVitals(req, store);
            case "VPS GET MRAR PDO" -> getMrarPdo(req, store);
            case "VPS EDIT PATIENT DEMOGRAPHIC" -> editPatientDemo(req, store);
            case "VPS FULLSSN" -> fullSsn(req, store);
            case "VPS GET ALLERGIES" -> getAllergies(req, store);
            case "VPS GET CLINICAL REMINDERS" -> getClinicalReminders(req, store);
            case "VPS GET DFN" -> getDfn(req, store);
            case "VPS GET PRINTERS" -> getPrinters(req, store);
            case "VPS GET SITES" -> getSites(req, store);
            case "VPS LAST5" -> last5(req, store);
            case "VPS LIST ALL" -> listAll(req, store);
            case "VPS PATIENT PRE-REGISTRATION" -> preRegistration(req, store);
            case "VPS PATIENT WRISTBAND PRINT" -> wristbandPrint(req, store);
            case "VPS PRINT PATIENT LABEL" -> printPatientLabel(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse enhancedDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^" + TYPE_REQUIRED));
        }
        if (num.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT ID OR TYPE NOT SENT"));
        }
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("DFN^" + dfn);
        out.add("NAME^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1));
        out.add("SSN^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse allClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ALLCLN^VPSRPC10: args = HLTYPES, DIVIEN, PART, FLAGS, NUMBER, FROM
        // The MUMPS entry uses LIST^DIC against the HOSPITAL LOCATION file (44)
        // with the DIVIEN filter. The result descriptor @RESULTS@(0) is:
        //   ^01: Number of locations
        //   ^02: FromName
        //   ^03: FromIEN
        // The RPC broker returns the @RESULTS@(0) node as the first line, and
        // the subsequent nodes as the location records. For the live call
        // args ["","1",""] the header is "866^^^..." (count of clinics in
        // division 1, followed by the trailing ^-delimited fields).
        String hlTypes = req.arg(0);
        String divIen = req.arg(1);
        String part = req.arg(2);
        String flags = req.arg(3);
        String number = req.arg(4);
        String from = req.arg(5);

        boolean includeActive = flags.isEmpty() || flags.toUpperCase().contains("A");
        boolean includeInactive = flags.toUpperCase().contains("I");
        boolean backwards = flags.toUpperCase().contains("B");

        int maxNum = Integer.MAX_VALUE;
        if (number != null && !number.isEmpty() && !number.equals("*")) {
            try {
                maxNum = Integer.parseInt(number.trim());
            } catch (NumberFormatException e) {
                maxNum = Integer.MAX_VALUE;
            }
        }

        // Build the set of candidate clinic IENs from the ^SC("B", name, ien) index.
        List<String> candidates = new ArrayList<>();
        if (part != null && !part.isEmpty()) {
            candidates.addAll(store.searchByNamePrefix("SC", part.toUpperCase(), 100000));
        } else {
            candidates.addAll(store.orderIens("SC"));
        }

        // Filter by division, type, active status, and FROM.
        List<String> selected = new ArrayList<>();
        for (String ien : candidates) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String type = VistaGlobalStore.pieceOf(node, "^", 2);
            String inst = VistaGlobalStore.pieceOf(node, "^", 3);
            String div = VistaGlobalStore.pieceOf(node, "^", 4);
            String active = VistaGlobalStore.pieceOf(node, "^", 5);

            if (divIen != null && !divIen.isEmpty()) {
                if (!divIen.equals(div)) {
                    continue;
                }
            }
            if (hlTypes != null && !hlTypes.isEmpty()) {
                boolean match = false;
                for (String t : hlTypes.split(",")) {
                    if (t.trim().equals(type)) {
                        match = true;
                        break;
                    }
                }
                if (!match) {
                    continue;
                }
            }
            boolean isActive = active.isEmpty() || active.equals("1");
            if (isActive && !includeActive) {
                continue;
            }
            if (!isActive && !includeInactive) {
                continue;
            }
            if (from != null && !from.isEmpty()) {
                String fromName = from;
                String fromIen = "";
                int caret = from.indexOf('^');
                if (caret >= 0) {
                    fromName = from.substring(0, caret);
                    fromIen = from.substring(caret + 1);
                }
                int cmp = name.compareToIgnoreCase(fromName);
                if (cmp < 0) {
                    continue;
                }
                if (cmp == 0) {
                    try {
                        if (Long.parseLong(ien) <= Long.parseLong(fromIen)) {
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        continue;
                    }
                }
            }
            selected.add(ien);
        }

        if (backwards) {
            java.util.Collections.reverse(selected);
        }

        int total = selected.size();
        if (total > maxNum) {
            total = maxNum;
        }

        List<String> out = new ArrayList<>();
        // Header: count ^ FromName ^ FromIEN ^ (trailing empty fields)
        String fromName = "";
        String fromIen = "";
        if (total > 0) {
            String lastIen = selected.get(total - 1);
            fromName = VistaGlobalStore.pieceOf(store.get("SC", lastIen, "0"), "^", 1);
            fromIen = lastIen;
        }
        out.add(total + "^" + fromName + "^" + fromIen + "^^^^^");

        for (int i = 0; i < total; i++) {
            String ien = selected.get(i);
            String node = store.get("SC", ien, "0");
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String type = VistaGlobalStore.pieceOf(node, "^", 2);
            String inst = VistaGlobalStore.pieceOf(node, "^", 3);
            String div = VistaGlobalStore.pieceOf(node, "^", 4);
            String active = VistaGlobalStore.pieceOf(node, "^", 5);
            if (active.isEmpty()) {
                active = "1";
            }
            out.add(ien + "^" + name + "^" + type + "^" + inst + "^" + div + "^" + active);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAppointments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String queue = req.arg(0);
        if (queue.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERR^^^PARAM^QUEUE ID IS REQUIRED"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("ADD^0^^QUEUE^" + queue);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getChangedAppointments(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String queue = req.arg(0);
        if (queue.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERR^^^PARAM^QUEUE ID IS REQUIRED"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
    }

    private VistaRpc.RpcResponse getClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // GETCLN^VPSRPC1: returns clinic sub-file entries for matching clinics.
        // Each output line: <pkgIen>^<clinicIen>^<subIen>^<subIen>^<label>^
        // For input "1" the live output shows clinics 58, 138, 299 with
        // sub-entries .001 (CLINIC NUMBER), .01 (NAME), 10 (PHYSICAL LOCATION).
        String clnam = req.arg(0);
        if (clnam.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^CLINIC NAME NOT SENT"));
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String upNam = VistaKernelLib.up(clnam);
        List<String> out = new ArrayList<>();
        String pkgIen = Integer.toString(packageIen());

        // Iterate the ^SC("B", name, ien) index in name order, selecting names
        // that contain the uppercase input string.
        List<String> iens = store.searchByNamePrefix("SC", "", 100000);
        for (String ien : iens) {
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            if (!VistaKernelLib.up(name).contains(upNam)) {
                continue;
            }
            // .001 CLINIC NUMBER
            String clinicNum = VistaGlobalStore.pieceOf(node, "^", 1);
            out.add(pkgIen + "^" + ien + "^.001^" + clinicNum + "^CLINIC NUMBER^");
            // .01 NAME
            out.add(pkgIen + "^" + ien + "^.01^" + name + "^NAME^");
            // 10 PHYSICAL LOCATION
            String location = "";
            try {
                location = k.diqGet1(44, ien, 10, "E");
            } catch (RuntimeException e) {
                location = "";
            }
            if (location == null) {
                location = "";
            }
            out.add(pkgIen + "^" + ien + "^10^" + location + "^PHYSICAL LOCATION^");
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^CLINIC COULD NOT BE FOUND."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getLastMrar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^" + TYPE_REQUIRED));
        }
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("DFN^" + dfn);
        out.add("MRAR^NO TRANSACTION");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPatientDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^SSN IS REQUIRED"));
        }
        String dfn = resolveDfn("SSN", ssn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("DFN^" + dfn);
        out.add("NAME^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSurveyData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pid = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^" + TYPE_REQUIRED));
        }
        if (!isValidType(typ)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^" + INVALID_TYPE));
        }
        String dfn = resolveDfn(typ, pid, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^0");
        out.add("PATIENT^" + dfn);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse get2PatientDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^" + TYPE_REQUIRED));
        }
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("DFN^" + dfn);
        out.add("NAME^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1));
        out.add("SSN^" + VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientCheckIn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String appts = req.arg(0);
        if (appts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("---99-appt record not sent"));
        }
        List<String> out = new ArrayList<>();
        String[] recs = appts.split(";");
        for (String rec : recs) {
            if (rec.isEmpty()) {
                continue;
            }
            String[] parts = rec.split("-");
            if (parts.length < 3) {
                out.add(rec + "-99");
            } else {
                out.add(rec + "-1");
            }
        }
        if (out.isEmpty()) {
            out.add("---99-appt record not sent");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse retrieveVitals(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^" + TYPE_REQUIRED));
        }
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getMrarPdo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String num = req.arg(0);
        String typ = req.arg(1);
        if (typ.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(""));
        }
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1,0^PATIENT NOT FOUND"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1,0^DFN " + dfn));
    }

    private VistaRpc.RpcResponse editPatientDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String lst = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^PATIENT DFN not sent");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^PATIENT not in VistA database");
        }
        if (lst.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^FIELD CHANGES WERE NOT SENT");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^UPDATE ACCEPTED");
    }

    private VistaRpc.RpcResponse fullSsn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String node = store.get("DPT", ien, "0");
            if (ssn.equals(VistaGlobalStore.pieceOf(node, "^", 9))) {
                out.add(ien + "^" + VistaGlobalStore.pieceOf(node, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getAllergies(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^PATIENT DFN not sent"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^PATIENT not in VistA database"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getClinicalReminders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT ID NOT SENT"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^PATIENT " + dfn + " NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^SSN NOT SENT.");
        }
        String clean = ssn.replace("-", "").replace(" ", "");
        if (clean.isEmpty() || !clean.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99^SSN SHOULD BE NUMERIC: " + clean);
        }
        for (String ien : store.orderIens("DPT")) {
            String node = store.get("DPT", ien, "0");
            if (clean.equals(VistaGlobalStore.pieceOf(node, "^", 9))) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "99^NO PATIENT FOUND WITH SSN: " + clean);
    }

    private VistaRpc.RpcResponse getPrinters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("1");
        List<String> iens = from.isEmpty() ? store.orderIens("DIC4") : store.searchByNamePrefix("DIC4", from, 20);
        for (String ien : iens) {
            String name = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1);
            out.add(ien + "^" + name + "^" + name + "^^^");
        }
        if (out.size() == 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No printers on file"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSites(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^PATIENT SSN not sent"));
        }
        String dfn = resolveDfn("SSN", ssn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("99^NO PATIENT FOUND WITH SSN: " + ssn));
        }
        List<String> out = new ArrayList<>();
        out.add("1^" + dfn);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse last5(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DPT")) {
            String node = store.get("DPT", ien, "0");
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            String ssn = VistaGlobalStore.pieceOf(node, "^", 9);
            if (name.isEmpty()) {
                continue;
            }
            String key = name.substring(0, 1) + (ssn.length() >= 4 ? ssn.substring(ssn.length() - 4) : ssn);
            if (key.equalsIgnoreCase(id)) {
                out.add(ien + "^" + name + "^" + VistaGlobalStore.pieceOf(node, "^", 3) + "^" + ssn);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listAll(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = from.isEmpty() ? store.orderIens("DPT") : store.searchByNamePrefix("DPT", from, 50);
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= 44) {
                break;
            }
            String name = VistaGlobalStore.pieceOf(store.get("DPT", ien, "0"), "^", 1);
            out.add(ien + "^" + name + "^^^^" + name);
            cnt++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse preRegistration(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String stat = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0,DFN not sent.");
        }
        if (!dfn.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0,invalid DFN.");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0,Patient not found.");
        }
        if (stat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0,call STATUS code not sent.");
        }
        if (!stat.equals("C") && !stat.equals("X")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0,Invalid code for call status.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1,Patient pre-registration recorded.");
    }

    private VistaRpc.RpcResponse wristbandPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String num = req.arg(1);
        String io = req.arg(2);
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PATIENT NOT FOUND");
        }
        if (io.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^OUTPUT DEVICE NOT SENT");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse printPatientLabel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String typ = req.arg(0);
        String num = req.arg(1);
        String io = req.arg(5);
        String dfn = resolveDfn(typ, num, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^PATIENT NOT FOUND");
        }
        if (io.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^OUTPUT DEVICE NOT SENT");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private boolean isValidType(String typ) {
        if (typ == null) {
            return false;
        }
        String t = typ.toUpperCase();
        return t.equals("SSN") || t.equals("DFN") || t.equals("ICN")
                || t.equals("VIC") || t.equals("CAC");
    }

    private String resolveDfn(String typ, String num, VistaGlobalStore store) {
        if (num == null || num.isEmpty()) {
            return null;
        }
        String t = typ == null ? "" : typ.toUpperCase();
        if (t.equals("DFN")) {
            return store.exists("DPT", num) ? num : null;
        }
        if (t.equals("SSN")) {
            String clean = num.replace("-", "").replace(" ", "");
            for (String ien : store.orderIens("DPT")) {
                if (clean.equals(VistaGlobalStore.pieceOf(store.get("DPT", ien, "0"), "^", 9))) {
                    return ien;
                }
            }
            return null;
        }
        if (t.equals("ICN") || t.equals("VIC") || t.equals("CAC")) {
            return store.exists("DPT", num) ? num : null;
        }
        return store.exists("DPT", num) ? num : null;
    }
}