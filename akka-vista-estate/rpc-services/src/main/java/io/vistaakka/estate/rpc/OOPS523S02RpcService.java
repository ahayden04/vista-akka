package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OOPS523S02RpcService implements VistaRpcService {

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
                "OOPS GET 2260 DATA",
                "OOPS GET DUPLICATES",
                "OOPS INCIDENT REPORT",
                "OOPS MANUAL XMIT DATA",
                "OOPS REPLACE MULTIPLE",
                "OOPS REPLACE WP",
                "OOPS UNION CONSENT",
                "OOPS APPROVE SIGN FOR EMPLOYEE",
                "OOPS CHANGE CASE STATUS",
                "OOPS CLEAR SIGNATURE",
                "OOPS CREATE AMENDMENT",
                "OOPS DELETE SITEPAR STATION",
                "OOPS DELETE UNION",
                "OOPS DELETE WITNESS",
                "OOPS EDIT 2260",
                "OOPS EDIT SITE PARAMETER",
                "OOPS EDIT SITEPAR STATION",
                "OOPS GET INSTITUTIONS",
                "OOPS GET MISC REPORT DATA",
                "OOPS GET OSHA DATA",
                "OOPS GET POINTED TO",
                "OOPS GET PRT ACC STATUS RPT",
                "OOPS GET SITE PARAMETER",
                "OOPS LOAD OOPS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "OOPS GET 2260 DATA" -> get2260Data(req, store);
            case "OOPS GET DUPLICATES" -> getDuplicates(req, store);
            case "OOPS INCIDENT REPORT" -> incidentReport(req, store);
            case "OOPS MANUAL XMIT DATA" -> manualXmit(req, store);
            case "OOPS REPLACE MULTIPLE" -> replaceMultiple(req, store);
            case "OOPS REPLACE WP" -> replaceWp(req, store);
            case "OOPS UNION CONSENT" -> unionConsent(req, store);
            case "OOPS APPROVE SIGN FOR EMPLOYEE" -> approveSign(req, store);
            case "OOPS CHANGE CASE STATUS" -> changeCaseStatus(req, store);
            case "OOPS CLEAR SIGNATURE" -> clearSignature(req, store);
            case "OOPS CREATE AMENDMENT" -> createAmendment(req, store);
            case "OOPS DELETE SITEPAR STATION" -> deleteSiteParStation(req, store);
            case "OOPS DELETE UNION" -> deleteUnion(req, store);
            case "OOPS DELETE WITNESS" -> deleteWitness(req, store);
            case "OOPS EDIT 2260" -> edit2260(req, store);
            case "OOPS EDIT SITE PARAMETER" -> editSiteParameter(req, store);
            case "OOPS EDIT SITEPAR STATION" -> editSiteParStation(req, store);
            case "OOPS GET INSTITUTIONS" -> getInstitutions(req, store);
            case "OOPS GET MISC REPORT DATA" -> getMiscReportData(req, store);
            case "OOPS GET OSHA DATA" -> getOshaData(req, store);
            case "OOPS GET POINTED TO" -> getPointedTo(req, store);
            case "OOPS GET PRT ACC STATUS RPT" -> getPrtAccStatusRpt(req, store);
            case "OOPS GET SITE PARAMETER" -> getSiteParameter(req, store);
            case "OOPS LOAD OOPS" -> loadOops(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown rpc");
        };
    }

    private VistaRpc.RpcResponse get2260Data(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String form = VistaGlobalStore.pieceOf(input, "^", 2);
        if (ien.isEmpty() || !ien.chars().allMatch(Character::isDigit)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^IEN not found in the file");
        }
        if (form.isEmpty() || !Set.of("CA1", "CA2", "CA7", "2162", "DUAL").contains(form)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2^FORM:" + form + " not valid, must be CA1, CA2, CA7, DUAL or 2162");
        }
        String file = "CA7".equals(form) ? "2264" : "2260";
        if (!store.exists("OOPS", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^IEN:" + ien + " not found in the file");
        }
        List<String> out = new ArrayList<>();
        String node0 = store.get("OOPS", ien, "0");
        if (node0 != null && !node0.isEmpty()) {
            out.add("0^" + node0);
        }
        out.add("FILE^" + file);
        out.add("FORM^" + form);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDuplicates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ssn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ssn == null || ssn.isEmpty()) {
            out.add("NO MATCHES FOUND");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("OOPS");
        int cn = 0;
        for (String ien : iens) {
            String caseSsn = store.piece("OOPS", ien, "0", 5);
            if (caseSsn == null || !caseSsn.equals(ssn)) {
                continue;
            }
            String status = store.piece("OOPS", ien, "0", 6);
            if (status == null || !"0".equals(status)) {
                continue;
            }
            String nm = store.piece("OOPS", ien, "0", 1);
            String type = store.piece("OOPS", ien, "3", 1);
            String dt = store.piece("OOPS", ien, "0", 4);
            out.add((nm == null ? "" : nm) + "  " + (dt == null ? "" : dt) + "  " + (type == null ? "" : type));
            cn++;
        }
        if (cn == 0) {
            out.add("NO MATCHES FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse incidentReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rptTyp = req.arg(0);
        String cstat = req.arg(1);
        String stdt = req.arg(2);
        String enddt = req.arg(3);
        String ltn = req.arg(4);
        String stat = req.arg(5);
        if (stdt.isEmpty() || enddt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Input parameters missing, cannot run report."));
        }
        List<String> out = new ArrayList<>();
        out.add("RPTTYP^" + rptTyp);
        out.add("CSTAT^" + cstat);
        out.add("STDT^" + stdt);
        out.add("ENDDT^" + enddt);
        out.add("LTNTT^" + ltn);
        out.add("STAT^" + stat);
        int count = 0;
        for (String ien : store.orderIens("OOPS")) {
            String cs = store.piece("OOPS", ien, "0", 6);
            if (cs == null || cs.isEmpty()) {
                continue;
            }
            if ("O".equals(cstat) && !"0".equals(cs)) {
                continue;
            }
            if ("C".equals(cstat) && !"1".equals(cs)) {
                continue;
            }
            String station = store.piece("OOPS", ien, "0", 13);
            if (!"A".equals(stat) && stat != null && !stat.isEmpty() && !stat.equals(station)) {
                continue;
            }
            out.add(ien + "^" + (station == null ? "" : station));
            count++;
        }
        out.add(0, "COUNT^" + count);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse manualXmit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String rtn = VistaGlobalStore.pieceOf(input, "^", 3);
        if (rtn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERROR", "Missing transmission type."));
        }
        if (!"DOL".equals(rtn) && !"NDB".equals(rtn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ERROR", "Invalid transmission type: " + rtn));
        }
        String mailg = "DOL".equals(rtn) ? "OOPS DOL XMIT DATA" : "OOPS XMIT 2162 DATA";
        String que = "DOL".equals(rtn) ? "Q-AST.MED.VA.GOV" : "Q-ASI.MED.VA.GOV";
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("Transmission queued for " + rtn);
        out.add("MAILGROUP^" + mailg);
        out.add("QUEUE^" + que);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse replaceMultiple(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String field = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (file.isEmpty() || field.isEmpty() || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing Record Identifiers, Cannot file."));
        }
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("FILE^" + file);
        out.add("FIELD^" + field);
        out.add("IEN^" + ien);
        out.add("Multiple replaced");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse replaceWp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String file = VistaGlobalStore.pieceOf(input, "^", 1);
        String field = VistaGlobalStore.pieceOf(input, "^", 2);
        String ien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (file.isEmpty() || field.isEmpty() || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing Record Identifiers, Cannot file."));
        }
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("FILE^" + file);
        out.add("FIELD^" + field);
        out.add("IEN^" + ien);
        out.add("Word Processing field replaced");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse unionConsent(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String unirep = req.arg(1);
        if (ien.isEmpty() || unirep.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing Record Identifiers, Cannot file."));
        }
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("Bulletin sent to union representative " + unirep + " for case " + ien);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse approveSign(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String call = VistaGlobalStore.pieceOf(input, "^", 2);
        List<String> out = new ArrayList<>();
        if (ien.isEmpty() || call.isEmpty()) {
            out.add("0");
            out.add("Missing Information, Cannot Continue");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String form = store.piece("OOPS", ien, "0", 52);
        String formName = "1".equals(form) ? "CA1" : "2".equals(form) ? "CA2" : "";
        if (formName.isEmpty()) {
            out.add("0");
            out.add("Missing Information, Cannot Continue");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String prm1 = "O".equals(call) ? "Safety Officer" : "H".equals(call) ? "Occupational Health" : "";
        if (prm1.isEmpty()) {
            out.add("0");
            out.add("Invalid calling menu");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add(prm1 + " approves the WCP signing for the Employee: " + formName);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse changeCaseStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String fld58 = req.arg(1);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String status = VistaGlobalStore.pieceOf(input, "^", 2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing Record Identifier, cannot file.");
        }
        String transmitted = store.piece("OOPS", ien, "0", 66);
        if (transmitted != null && !transmitted.isEmpty() && "2".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "Case transmitted to DOL, cannot change status to Deleted.");
        }
        String current = store.piece("OOPS", ien, "0", 51);
        String msg = "Case Status has been changed to: " + status;
        if (fld58 != null && !fld58.isEmpty()) {
            msg = msg + " (Reason: " + fld58 + ")";
        }
        if (current != null && ("1".equals(current) || "2".equals(current)) && "0".equals(status)) {
            msg = msg + " (reopened)";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), msg);
    }

    private VistaRpc.RpcResponse clearSignature(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String form = req.arg(1);
        String call = req.arg(2);
        if (ien.isEmpty() || form.isEmpty() || call.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "FAILED");
        }
        if (!Set.of("CA1", "CA2", "CA7", "2162").contains(form)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "FAILED");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "CLEARED");
    }

    private VistaRpc.RpcResponse createAmendment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oldien = req.arg(0);
        if (oldien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing Record Identifier, cannot file.");
        }
        String status = store.piece("OOPS", oldien, "0", 6);
        if (status != null && !status.isEmpty() && !"0".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Case is not open, cannot amend.");
        }
        String num = store.piece("OOPS", oldien, "0", 1);
        if (num == null || num.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Unable to create amendment.");
        }
        String suffix = num.length() >= 11 ? num.substring(10) : "";
        String newNum;
        if (suffix.isEmpty()) {
            newNum = num + "A";
        } else {
            char c = suffix.charAt(0);
            newNum = num.substring(0, Math.min(10, num.length())) + (char) (c + 1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), newNum);
    }

    private VistaRpc.RpcResponse deleteSiteParStation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String sien = VistaGlobalStore.pieceOf(input, "^", 1);
        String subf = VistaGlobalStore.pieceOf(input, "^", 2);
        String staien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (sien.isEmpty() || subf.isEmpty() || staien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing Record Identifiers, Cannot file.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Record successfully deleted");
    }

    private VistaRpc.RpcResponse deleteUnion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "No Changes Filed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Record Successfully Deleted");
    }

    private VistaRpc.RpcResponse deleteWitness(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("DELETION FAILED");
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String witno = VistaGlobalStore.pieceOf(input, "^", 2);
        if (ien.isEmpty() || witno.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String node = store.get("OOPS", ien, "CA1W");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.set(0, "SUCCESSFULLY DELETED");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse edit2260(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String form = VistaGlobalStore.pieceOf(input, "^", 2);
        if (form.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-2^No form type"));
        }
        if (!Set.of("CA1", "CA2", "CA7", "2162").contains(form)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2^FORM:" + form + " not valid, must be CA1,CA2, or 2162"));
        }
        if (!"NEW".equals(ien) && !store.exists("OOPS", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^IEN:" + ien + " not found in file 2260"));
        }
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("FORM^" + form);
        out.add("IEN^" + ien);
        out.add("UPDATE SUCCESSFUL");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse editSiteParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(input, "^", 1);
        String sitenm = VistaGlobalStore.pieceOf(input, "^", 2);
        String disoff = VistaGlobalStore.pieceOf(input, "^", 3);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Cannot File Changes, no Record Number");
        }
        if (sitenm.isEmpty() && disoff.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Update Site data was NOT Successful");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "Update Site data Successful");
    }

    private VistaRpc.RpcResponse editSiteParStation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String data = req.arg(1);
        String form = req.arg(2);
        String sien = VistaGlobalStore.pieceOf(input, "^", 1);
        String subf = VistaGlobalStore.pieceOf(input, "^", 2);
        String staien = VistaGlobalStore.pieceOf(input, "^", 3);
        if (sien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing Record Identifiers, Cannot file.");
        }
        if (subf.isEmpty()) {
            subf = "1";
        }
        String stanm = VistaGlobalStore.pieceOf(data, "^", 1);
        if (stanm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Missing Station, Cannot continue.");
        }
        String action = staien.isEmpty() ? "added" : "edited";
        String suffix = form == null || form.isEmpty() ? "" : " (" + form + ")";
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "Station " + stanm + " " + action + " successfully" + suffix);
    }

    private VistaRpc.RpcResponse getInstitutions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        int x = 0;
        for (String ien : iens) {
            String val = store.piece("DIC4", ien, "0", 1);
            if (val == null || val.isEmpty()) {
                continue;
            }
            String s99 = store.get("DIC4", ien, "99");
            if (s99 != null && !s99.isEmpty()) {
                String p4 = VistaGlobalStore.pieceOf(s99, "^", 4);
                if ("1".equals(p4)) {
                    continue;
                }
                String p1 = VistaGlobalStore.pieceOf(s99, "^", 1);
                if (!p1.isEmpty()) {
                    val = val + " = " + p1;
                }
            }
            x++;
            out.add(ien + ":" + val);
        }
        if (out.isEmpty()) {
            out.add("NO INSTITUTIONS FOUND");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getMiscReportData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String call = req.arg(1);
        String stdt = VistaGlobalStore.pieceOf(input, "^", 1);
        String enddt = VistaGlobalStore.pieceOf(input, "^", 2);
        String sta = VistaGlobalStore.pieceOf(input, "^", 3);
        if (stdt.isEmpty() || enddt.isEmpty() || sta.isEmpty() || call.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Input parameters missing, cannot run report."));
        }
        List<String> out = new ArrayList<>();
        out.add("Processing...");
        out.add("REPORT^" + call);
        out.add("STDT^" + stdt);
        out.add("ENDDT^" + enddt);
        out.add("STATION^" + sta);
        int count = 0;
        for (String ien : store.orderIens("OOPS")) {
            String station = store.piece("OOPS", ien, "0", 13);
            if (!"ALL".equalsIgnoreCase(sta) && station != null && !sta.equals(station)) {
                continue;
            }
            out.add(ien + "^" + (station == null ? "" : station));
            count++;
        }
        out.add(1, "COUNT^" + count);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getOshaData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String call = req.arg(1);
        String stdt = VistaGlobalStore.pieceOf(input, "^", 1);
        String enddt = VistaGlobalStore.pieceOf(input, "^", 2);
        String sta = VistaGlobalStore.pieceOf(input, "^", 3);
        String incna = VistaGlobalStore.pieceOf(input, "^", 4);
        if (stdt.isEmpty() || enddt.isEmpty() || sta.isEmpty() || incna.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Input parameters missing, cannot run report."));
        }
        List<String> out = new ArrayList<>();
        out.add("Processing...");
        out.add("CALL^" + call);
        out.add("STDT^" + stdt);
        out.add("ENDDT^" + enddt);
        out.add("STATION^" + sta);
        out.add("INCNAME^" + incna);
        int count = 0;
        for (String ien : store.orderIens("OOPS")) {
            String station = store.piece("OOPS", ien, "0", 13);
            if (!"ALL".equalsIgnoreCase(sta) && station != null && !sta.equals(station)) {
                continue;
            }
            out.add(ien + "^" + (station == null ? "" : station));
            count++;
        }
        out.add(1, "COUNT^" + count);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPointedTo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fld = req.arg(0);
        String file = VistaGlobalStore.pieceOf(fld, "^", 1);
        String field = VistaGlobalStore.pieceOf(fld, "^", 2);
        String piece = VistaGlobalStore.pieceOf(fld, "^", 3);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing FILE or FIELD parameter."));
        }
        List<String> out = new ArrayList<>();
        out.add("FILE^" + file);
        out.add("FIELD^" + field);
        if (!piece.isEmpty()) {
            out.add("PIECE^" + piece);
        }
        out.add("TYPE^POINTER");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getPrtAccStatusRpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String call = req.arg(1);
        String stdt = VistaGlobalStore.pieceOf(input, "^", 1);
        String enddt = VistaGlobalStore.pieceOf(input, "^", 2);
        String sta = VistaGlobalStore.pieceOf(input, "^", 3);
        String status = VistaGlobalStore.pieceOf(input, "^", 4);
        if (stdt.isEmpty() || enddt.isEmpty() || sta.isEmpty() || status.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("Input parameters missing, cannot run report."));
        }
        List<String> out = new ArrayList<>();
        out.add("Processing...");
        out.add("CALL^" + call);
        out.add("STDT^" + stdt);
        out.add("ENDDT^" + enddt);
        out.add("STATION^" + sta);
        out.add("STATUS^" + status);
        int count = 0;
        for (String ien : store.orderIens("OOPS")) {
            String cs = store.piece("OOPS", ien, "0", 6);
            if ("O".equals(status) && !"0".equals(cs)) {
                continue;
            }
            if ("C".equals(status) && !"1".equals(cs)) {
                continue;
            }
            String station = store.piece("OOPS", ien, "0", 13);
            if (!"A".equals(sta) && station != null && !sta.equals(station)) {
                continue;
            }
            out.add(ien + "^" + (station == null ? "" : station));
            count++;
        }
        out.add(1, "COUNT^" + count);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSiteParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String form = req.arg(0);
        List<String> out = new ArrayList<>();
        String sien = store.piece("OOPS", "0", "0", 3);
        if (sien == null || sien.isEmpty()) {
            out.add("No Site Parameter File was Found");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sname = store.piece("OOPS", sien, "0", 1);
        String doff = store.piece("OOPS", sien, "0", 2);
        out.add((sname == null ? "" : sname) + "^" + (doff == null ? "" : doff) + "^" + sien);
        if (form != null && !form.isEmpty()) {
            out.add("FORM^" + form);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse loadOops(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("UNABLE TO CREATE RECORD"));
        }
        List<String> out = new ArrayList<>();
        out.add("OK");
        out.add("Record created successfully");
        out.add("DATA^" + arr);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}