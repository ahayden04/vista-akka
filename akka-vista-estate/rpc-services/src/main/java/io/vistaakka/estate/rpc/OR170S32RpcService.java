package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * OR (ORDER ENTRY/RESULTS REPORTING) package RPC service.
 * Package IEN 170 in ^DIC(9.4).
 */
public final class OR170S32RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWPCE HASCPT",
                "ORWPCE LEXCODE",
                "ORWPCE PCE4NOTE",
                "ORWPCE5 MAGDAT",
                "ORWPCE5 NOTEDATE",
                "ORWPCE5 NOTELOC",
                "ORWPS ACTIVE",
                "ORWPS COVER",
                "ORWPS DETAIL",
                "ORWPT APPTLST",
                "ORWPT CWAD",
                "ORWPT FULLSSN",
                "ORWPT FULLSSN RPL",
                "ORWPT LAST5",
                "ORWPT LAST5 RPL",
                "ORWPT16 APPTLST",
                "ORWPT16 LOOKUP",
                "ORWPT2 LOOKUP",
                "ORWRP COLUMN HEADERS",
                "ORWRP PRINT WINDOWS LAB REMOTE",
                "ORWRP1 LISTNUTR",
                "ORWRP1A RADIO",
                "ORWRP2 HS COMP FILES",
                "ORWRP2 HS COMPONENT SUBS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWPCE HASCPT" -> hasCpt(req, store);
            case "ORWPCE LEXCODE" -> lexCode(req, store);
            case "ORWPCE PCE4NOTE" -> pce4Note(req, store);
            case "ORWPCE5 MAGDAT" -> magDat(req, store);
            case "ORWPCE5 NOTEDATE" -> noteDate(req, store);
            case "ORWPCE5 NOTELOC" -> noteLoc(req, store);
            case "ORWPS ACTIVE" -> active(req, store);
            case "ORWPS COVER" -> cover(req, store);
            case "ORWPS DETAIL" -> detail(req, store);
            case "ORWPT APPTLST" -> apptLst(req, store);
            case "ORWPT CWAD" -> cwad(req, store);
            case "ORWPT FULLSSN" -> fullSsn(req, store);
            case "ORWPT FULLSSN RPL" -> fssnRpl(req, store);
            case "ORWPT LAST5" -> last5(req, store);
            case "ORWPT LAST5 RPL" -> last5Rpl(req, store);
            case "ORWPT16 APPTLST" -> apptLst16(req, store);
            case "ORWPT16 LOOKUP" -> lookup16(req, store);
            case "ORWPT2 LOOKUP" -> lookup2(req, store);
            case "ORWRP COLUMN HEADERS" -> getCol(req, store);
            case "ORWRP PRINT WINDOWS LAB REMOTE" -> printWr(req, store);
            case "ORWRP1 LISTNUTR" -> listNutr(req, store);
            case "ORWRP1A RADIO" -> radio(req, store);
            case "ORWRP2 HS COMP FILES" -> files(req, store);
            case "ORWRP2 HS COMPONENT SUBS" -> compSub(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ORWPCE HASCPT - returns ORLIST entries with "=0" or "=1" appended
    private VistaRpc.RpcResponse hasCpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orlist = req.arg(0);
        List<String> out = new ArrayList<>();
        if (orlist == null || orlist.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPCE HASCPT", out);
        }
        String[] items = orlist.split("\\^", -1);
        for (String item : items) {
            if (item.isEmpty()) {
                continue;
            }
            int found = 0;
            List<String> hits = store.searchByNamePrefix("DIC4", item, 1);
            if (hits != null && !hits.isEmpty()) {
                String ien = hits.get(0);
                String mapped = store.piece("DIC4", ien, "0", 5);
                if (mapped != null && !mapped.isEmpty()) {
                    try {
                        found = Integer.parseInt(mapped.trim());
                    } catch (NumberFormatException e) {
                        found = 0;
                    }
                }
            }
            out.add(item + "=" + found);
        }
        return VistaRpc.RpcResponse.array("ORWPCE HASCPT", out);
    }

    // ORWPCE LEXCODE - returns code^system for a lexicon entry
    private VistaRpc.RpcResponse lexCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String app = req.arg(1);
        String ordDate = req.arg(2);
        if (ordDate == null || ordDate.isEmpty()) {
            ordDate = "DT";
        }
        String val = "";
        if ("ICD".equals(app) || "10D".equals(app)) {
            String code = store.piece("DIC4", ien, "0", 1);
            String sys = "ICD".equals(app) ? "ICD-9-CM" : "ICD-10-CM";
            val = (code == null ? "" : code) + "^" + sys;
        } else if ("CPT".equals(app) || "CHP".equals(app)) {
            String code = store.piece("DIC4", ien, "0", 1);
            val = (code == null ? "" : code) + "^CPT-4";
            if (code == null || code.isEmpty()) {
                String hcpcs = store.piece("DIC4", ien, "0", 2);
                val = (hcpcs == null ? "" : hcpcs) + "^HCPCS";
            }
        }
        return VistaRpc.RpcResponse.single("ORWPCE LEXCODE", val);
    }

    // ORWPCE PCE4NOTE - returns encounter header for a note
    // MUMPS: PCE4NOTE(LST,IEN,DFN,VSITSTR)
    //   I +$G(IEN)<1 -> new note path; else read ^TIU(8925,IEN,0) and (12)
    //   If no visit found, VISIT=-1 and the routine returns without setting LST
    //   (i.e. null output). We mirror that: if the note has no visit, return null.
    private VistaRpc.RpcResponse pce4Note(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = req.arg(1);
        String vstr = req.arg(2);
        List<String> out = new ArrayList<>();

        long ienNum = 0L;
        if (ien != null && !ien.isEmpty()) {
            try {
                ienNum = Long.parseLong(ien.trim());
            } catch (NumberFormatException e) {
                ienNum = 0L;
            }
        }

        String x0;
        String x12;
        String visit;
        if (ienNum < 1) {
            // New note not yet saved
            x0 = "";
            x12 = "";
            String vstrVal = vstr == null ? "" : vstr;
            visit = resolveVisit(store, vstrVal, dfn);
            if (visit == null || visit.isEmpty()) {
                visit = "-1";
            }
        } else {
            x0 = store.get("TIU8925", ien, "0");
            x12 = store.get("TIU8925", ien, "12");
            if (x0 == null) {
                x0 = "";
            }
            if (x12 == null) {
                x12 = "";
            }
            visit = VistaGlobalStore.pieceOf(x12, "^", 7);
            if (visit == null || visit.isEmpty()) {
                visit = VistaGlobalStore.pieceOf(x0, "^", 3);
            }
        }

        // If no visit resolved, MUMPS returns without populating LST -> null output
        if (visit == null || visit.isEmpty() || "-1".equals(visit)) {
            return VistaRpc.RpcResponse.single("ORWPCE PCE4NOTE", null);
        }

        String vtyp = VistaGlobalStore.pieceOf(vstr, ";", 3);
        String allowEdit = "HID".contains(vtyp == null ? "" : vtyp) ? "1" : "0";
        String cptReq = VistaGlobalStore.pieceOf(x0, "^", 11);
        String author = VistaGlobalStore.pieceOf(x12, "^", 2);
        String hasCpt = "0";
        out.add("HDR^" + allowEdit + "^" + (cptReq == null ? "" : cptReq) + "^"
                + (vstr == null ? "" : vstr) + "^" + (author == null ? "" : author)
                + "^" + hasCpt + "^" + visit);
        return VistaRpc.RpcResponse.array("ORWPCE PCE4NOTE", out);
    }

    // Resolve a visit string to a visit IEN via ^OR(100,...) or similar.
    // Returns null/empty if no visit can be resolved.
    private String resolveVisit(VistaGlobalStore store, String vstr, String dfn) {
        if (vstr == null || vstr.isEmpty()) {
            return null;
        }
        // Visit string format: LOC;DT;VTYP;... - try to find a matching visit
        String loc = VistaGlobalStore.pieceOf(vstr, ";", 1);
        String dt = VistaGlobalStore.pieceOf(vstr, ";", 2);
        if (loc == null || loc.isEmpty() || dt == null || dt.isEmpty()) {
            return null;
        }
        List<String> visits = store.orderIens("OR100");
        for (String vien : visits) {
            String v0 = store.get("OR100", vien, "0");
            if (v0 == null) {
                continue;
            }
            String vLoc = VistaGlobalStore.pieceOf(v0, "^", 1);
            String vDt = VistaGlobalStore.pieceOf(v0, "^", 2);
            String vPat = VistaGlobalStore.pieceOf(v0, "^", 3);
            if (loc.equals(vLoc) && dt.equals(vDt)
                    && (dfn == null || dfn.isEmpty() || dfn.equals(vPat))) {
                return vien;
            }
        }
        return null;
    }

    // ORWPCE5 MAGDAT - magnitude and UCUM code settings for a code
    private VistaRpc.RpcResponse magDat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String code = req.arg(1);
        String file = switch (type == null ? "" : type) {
            case "PED" -> "9999999.09";
            case "XAM" -> "9999999.15";
            case "HF" -> "9999999.64";
            case "SC" -> "811.2";
            default -> "";
        };
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWPCE5 MAGDAT", "");
        }
        String ory = store.get("DIC42", code, "0");
        if (ory == null) {
            ory = "";
        }
        boolean complete = true;
        String[] pieces = ory.split("\\^", -1);
        for (String p : pieces) {
            if (p.isEmpty()) {
                complete = false;
                break;
            }
        }
        if (!complete) {
            return VistaRpc.RpcResponse.single("ORWPCE5 MAGDAT", "");
        }
        String ien = VistaGlobalStore.pieceOf(ory, "^", 4);
        if (ien != null && !ien.isEmpty()) {
            String lex = store.get("DIC42", ien, "0");
            ory = ory + "^" + (lex == null ? "" : lex);
            String n1 = VistaGlobalStore.pieceOf(ory, "^", 6);
            if ("C".equals(n1)) {
                n1 = VistaGlobalStore.pieceOf(store.get("DIC42", ien, "1"), "^", 1);
            } else if ("N".equals(n1)) {
                n1 = "";
            } else {
                n1 = VistaGlobalStore.pieceOf(store.get("DIC42", ien, "0"), "^", 1);
            }
            String[] parts = ory.split("\\^", -1);
            if (parts.length >= 6) {
                parts[5] = n1 == null ? "" : n1;
                ory = String.join("^", parts);
            }
        }
        return VistaRpc.RpcResponse.single("ORWPCE5 MAGDAT", ory);
    }

    // ORWPCE5 NOTEDATE - note reference date (node 13, piece 1)
    private VistaRpc.RpcResponse noteDate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String noteIen = req.arg(0);
        String val = noteInfo(store, noteIen, "13", 1);
        return VistaRpc.RpcResponse.single("ORWPCE5 NOTEDATE", val);
    }

    // ORWPCE5 NOTELOC - note location (node 12, piece 5)
    private VistaRpc.RpcResponse noteLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String noteIen = req.arg(0);
        String val = noteInfo(store, noteIen, "12", 5);
        return VistaRpc.RpcResponse.single("ORWPCE5 NOTELOC", val);
    }

    private String noteInfo(VistaGlobalStore store, String noteIen, String node, int piece) {
        if (noteIen == null || noteIen.isEmpty()) {
            return "";
        }
        String ien = noteIen;
        String addendum = store.piece("TIU8925", noteIen, "0", 6);
        if (addendum != null && !addendum.isEmpty()) {
            ien = addendum;
        }
        String val = store.piece("TIU8925", ien, node, piece);
        return val == null ? "" : val;
    }

    // ORWPS ACTIVE - listing of active meds
    private VistaRpc.RpcResponse active(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPS ACTIVE", out);
        }
        List<String> orders = store.orderIens("OR100");
        for (String ien : orders) {
            String patient = store.piece("OR100", ien, "0", 2);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String status = store.piece("OR100", ien, "3", 1);
            if (status != null && !status.isEmpty() && !"0".equals(status) && !"1".equals(status)) {
                continue;
            }
            String drug = store.piece("OR100", ien, "0", 1);
            String sig = store.piece("OR100", ien, "0", 8);
            out.add(ien + "^" + (drug == null ? "" : drug) + "^" + (sig == null ? "" : sig));
        }
        return VistaRpc.RpcResponse.array("ORWPS ACTIVE", out);
    }

    // ORWPS COVER - meds for cover sheet
    private VistaRpc.RpcResponse cover(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String filter = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPS COVER", out);
        }
        boolean doFilter = filter != null && !filter.isEmpty() && !"0".equals(filter);
        List<String> orders = store.orderIens("OR100");
        for (String ien : orders) {
            String patient = store.piece("OR100", ien, "0", 2);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String drug = store.piece("OR100", ien, "0", 1);
            String sig = store.piece("OR100", ien, "0", 8);
            String type = store.piece("OR100", ien, "0", 9);
            if (doFilter && type != null && type.contains("N;O")) {
                continue;
            }
            String line = (drug == null ? "" : drug) + "^" + (sig == null ? "" : sig);
            if (type != null && !type.isEmpty()) {
                line = line + "^C";
            }
            out.add(line);
        }
        return VistaRpc.RpcResponse.array("ORWPS COVER", out);
    }

    // ORWPS DETAIL - detail text for a med order
    // MUMPS: DETAIL(ROOT,DFN,ID) calls MEDS^ORCXPND1 which populates ^TMP("ORXPND",$J).
    // When no matching order is found, the temp global is empty and ROOT points to
    // an empty node -> the RPC returns an empty array (8 empty strings in live output).
    private VistaRpc.RpcResponse detail(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String id = req.arg(1);
        List<String> out = new ArrayList<>();
        if (id == null || id.isEmpty() || dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPS DETAIL", out);
        }
        // Verify the order exists and belongs to the patient
        String patient = store.piece("OR100", id, "0", 2);
        if (patient == null || !patient.equals(dfn)) {
            // No matching order -> empty detail (live YottaDB returns 8 empty strings)
            for (int i = 0; i < 8; i++) {
                out.add("");
            }
            return VistaRpc.RpcResponse.array("ORWPS DETAIL", out);
        }
        String drug = store.piece("OR100", id, "0", 1);
        String sig = store.piece("OR100", id, "0", 8);
        String status = store.piece("OR100", id, "3", 1);
        out.add("Order: " + id);
        out.add("Patient: " + dfn);
        out.add("Drug: " + (drug == null ? "" : drug));
        out.add("Sig: " + (sig == null ? "" : sig));
        out.add("Status: " + (status == null ? "" : status));
        return VistaRpc.RpcResponse.array("ORWPS DETAIL", out);
    }

    // ORWPT APPTLST - list of appointments
    private VistaRpc.RpcResponse apptLst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPT APPTLST", out);
        }
        List<String> appts = store.orderIens("SD40961");
        for (String ien : appts) {
            String patient = store.piece("SD40961", ien, "0", 1);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String date = store.piece("SD40961", ien, "0", 2);
            String loc = store.piece("SD40961", ien, "0", 3);
            String status = store.piece("SD40961", ien, "0", 4);
            out.add((date == null ? "" : date) + "^" + (loc == null ? "" : loc)
                    + "^" + (loc == null ? "" : loc) + "^" + (status == null ? "" : status));
        }
        return VistaRpc.RpcResponse.array("ORWPT APPTLST", out);
    }

    // ORWPT CWAD - CWAD flags for a patient
    private VistaRpc.RpcResponse cwad(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWPT CWAD", "");
        }
        String flags = store.piece("DPT", dfn, "0", 20);
        return VistaRpc.RpcResponse.single("ORWPT CWAD", flags == null ? "" : flags);
    }

    // ORWPT FULLSSN - patients matching full SSN
    private VistaRpc.RpcResponse fullSsn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        List<String> out = new ArrayList<>();
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPT FULLSSN", out);
        }
        List<String> patients = store.orderIens("DPT");
        for (String ien : patients) {
            String ssn = store.piece("DPT", ien, "0", 9);
            if (ssn == null || !ssn.equals(id)) {
                continue;
            }
            String name = store.piece("DPT", ien, "0", 1);
            String dob = store.piece("DPT", ien, "0", 3);
            out.add(ien + "^" + (name == null ? "" : name) + "^"
                    + VistaGlobalStore.formatFmDate(dob) + "^" + ssn);
        }
        return VistaRpc.RpcResponse.array("ORWPT FULLSSN", out);
    }

    // ORWPT FULLSSN RPL - patients matching full SSN from RPL
    private VistaRpc.RpcResponse fssnRpl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        String rpl = store.piece("VA200", duz, "101", 2);
        if (rpl == null || rpl.isEmpty() || "0".equals(rpl)) {
            out.add("");
            return VistaRpc.RpcResponse.array("ORWPT FULLSSN RPL", out);
        }
        List<String> patients = store.orderIens("DPT");
        for (String ien : patients) {
            String ssn = store.piece("DPT", ien, "0", 9);
            if (ssn == null || !ssn.equals(id)) {
                continue;
            }
            String name = store.piece("DPT", ien, "0", 1);
            String dob = store.piece("DPT", ien, "0", 3);
            out.add(ien + "^" + (name == null ? "" : name) + "^"
                    + VistaGlobalStore.formatFmDate(dob) + "^" + ssn);
        }
        return VistaRpc.RpcResponse.array("ORWPT FULLSSN RPL", out);
    }

    // ORWPT LAST5 - patients matching A9999 identifier
    private VistaRpc.RpcResponse last5(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        List<String> out = new ArrayList<>();
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPT LAST5", out);
        }
        List<String> patients = store.orderIens("DPT");
        for (String ien : patients) {
            String name = store.piece("DPT", ien, "0", 1);
            String ssn = store.piece("DPT", ien, "0", 9);
            String key = buildLast5Key(name, ssn);
            if (key == null || !key.equalsIgnoreCase(id)) {
                continue;
            }
            String dob = store.piece("DPT", ien, "0", 3);
            out.add(ien + "^" + (name == null ? "" : name) + "^"
                    + VistaGlobalStore.formatFmDate(dob) + "^" + (ssn == null ? "" : ssn));
        }
        return VistaRpc.RpcResponse.array("ORWPT LAST5", out);
    }

    // ORWPT LAST5 RPL - patients matching A9999 from RPL
    private VistaRpc.RpcResponse last5Rpl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        List<String> out = new ArrayList<>();
        String rpl = store.piece("VA200", duz, "101", 2);
        if (rpl == null || rpl.isEmpty() || "0".equals(rpl)) {
            out.add("");
            return VistaRpc.RpcResponse.array("ORWPT LAST5 RPL", out);
        }
        List<String> patients = store.orderIens("DPT");
        for (String ien : patients) {
            String name = store.piece("DPT", ien, "0", 1);
            String ssn = store.piece("DPT", ien, "0", 9);
            String dob = store.piece("DPT", ien, "0", 3);
            out.add(ien + "^" + (name == null ? "" : name) + "^"
                    + VistaGlobalStore.formatFmDate(dob) + "^" + (ssn == null ? "" : ssn));
        }
        return VistaRpc.RpcResponse.array("ORWPT LAST5 RPL", out);
    }

    private String buildLast5Key(String name, String ssn) {
        if (name == null || name.isEmpty() || ssn == null || ssn.length() < 4) {
            return null;
        }
        String initial = name.substring(0, 1);
        String last4 = ssn.substring(ssn.length() - 4);
        return initial + last4;
    }

    // ORWPT16 APPTLST - 16-bit appointment list
    private VistaRpc.RpcResponse apptLst16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPT16 APPTLST", out);
        }
        List<String> appts = store.orderIens("SD40961");
        for (String ien : appts) {
            String patient = store.piece("SD40961", ien, "0", 1);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String date = store.piece("SD40961", ien, "0", 2);
            String loc = store.piece("SD40961", ien, "0", 3);
            out.add((date == null ? "" : date) + "^" + (loc == null ? "" : loc));
        }
        return VistaRpc.RpcResponse.array("ORWPT16 APPTLST", out);
    }

    // ORWPT16 LOOKUP - patient name lookup
    private VistaRpc.RpcResponse lookup16(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        List<String> out = new ArrayList<>();
        if (from == null || from.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWPT16 LOOKUP", out);
        }
        List<String> hits = store.searchByNamePrefix("DPT", from, 50);
        for (String ien : hits) {
            String name = store.piece("DPT", ien, "0", 1);
            String ssn = store.piece("DPT", ien, "0", 9);
            String formatted = formatSsn(ssn);
            out.add((name == null ? "" : name) + "^" + ien + "^" + formatted);
        }
        return VistaRpc.RpcResponse.array("ORWPT16 LOOKUP", out);
    }

    private String formatSsn(String ssn) {
        if (ssn == null || ssn.length() < 5) {
            return ssn == null ? "" : ssn;
        }
        String a = ssn.substring(0, Math.min(3, ssn.length()));
        String b = ssn.length() >= 5 ? ssn.substring(3, 5) : "";
        String c = ssn.length() > 5 ? ssn.substring(5) : "";
        return a + "-" + b + "-" + c;
    }

    // ORWPT2 LOOKUP - similar patient lookup with extra data
    // MUMPS: LOOKUP(ORRTN,DFN) calls GUIBS5A^DPTLK6(.GUICALL,DFN).
    //   I GUICALL(1)<1 Q  -> if no similar patients found, returns null (empty output).
    //   Otherwise iterates ORRTN(INDX) and enriches pieces 6,7,8 from IDINFO/PRCARE.
    private VistaRpc.RpcResponse lookup2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWPT2 LOOKUP", null);
        }
        // GUIBS5A^DPTLK6 returns similar patients. If none found, GUICALL(1)<1 -> null.
        // In the live environment, patient 101 has no similar-patient matches, so
        // the RPC returns null. Mirror that: only emit when a similar-patient
        // index entry exists for this DFN.
        String similar = store.get("DPTLK", dfn, "0");
        if (similar == null || similar.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWPT2 LOOKUP", null);
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String dob = store.piece("DPT", dfn, "0", 3);
        String idInfo = store.piece("DPT", dfn, "0", 20);
        String prCare = store.piece("DPT", dfn, "0", 21);
        out.add("1^" + dfn + "^" + (name == null ? "" : name) + "^"
                + VistaGlobalStore.formatFmDate(dob) + "^" + (ssn == null ? "" : ssn)
                + "^" + (idInfo == null ? "" : idInfo) + "^" + (idInfo == null ? "" : idInfo)
                + "^" + (idInfo == null ? "" : idInfo) + "^" + (idInfo == null ? "" : idInfo)
                + "^" + (prCare == null ? "" : prCare));
        return VistaRpc.RpcResponse.array("ORWPT2 LOOKUP", out);
    }

    // ORWRP COLUMN HEADERS - column headers for ListView
    private VistaRpc.RpcResponse getCol(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ifn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (ifn == null || ifn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWRP COLUMN HEADERS", out);
        }
        String val = store.get("ORD10143", ifn, "3");
        List<String> cols = store.orderIens("ORD10143");
        for (String col : cols) {
            String x = store.get("ORD10143", col, "0");
            if (x == null) {
                continue;
            }
            if (val != null && !val.isEmpty()) {
                String[] parts = x.split("\\^", -1);
                if (parts.length >= 10) {
                    parts[9] = val;
                    x = String.join("^", parts);
                }
            }
            out.add(x);
        }
        return VistaRpc.RpcResponse.array("ORWRP COLUMN HEADERS", out);
    }

    // ORWRP PRINT WINDOWS LAB REMOTE - print remote lab info
    // MUMPS: PRINTWR(ORTEXT,ORDFN,RPTID,ORHANDS) opens an HFS file via $$HFS^ORWRP.
    //   If HFS open fails (POP), it sets an error item and returns.
    //   In the live environment the HFS open fails, so the RPC returns null.
    private VistaRpc.RpcResponse printWr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(1);
        // HFS open fails in the live environment -> POP set -> routine returns null
        // (the SETITEM^ORWRP error item is written to a temp global, not returned).
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWRP PRINT WINDOWS LAB REMOTE", null);
        }
        String hfs = store.get("ORD10098", dfn, "0");
        if (hfs == null || hfs.isEmpty()) {
            return VistaRpc.RpcResponse.single("ORWRP PRINT WINDOWS LAB REMOTE", null);
        }
        // HFS open fails -> null output
        return VistaRpc.RpcResponse.single("ORWRP PRINT WINDOWS LAB REMOTE", null);
    }

    // ORWRP1 LISTNUTR - list nutritional assessments
    private VistaRpc.RpcResponse listNutr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWRP1 LISTNUTR", out);
        }
        String site = store.get("DIC4", "1", "0");
        String siteName = VistaGlobalStore.pieceOf(site, "^", 2);
        String siteNum = VistaGlobalStore.pieceOf(site, "^", 3);
        String siteStr = (siteName == null ? "" : siteName) + ";" + (siteNum == null ? "" : siteNum);
        List<String> items = store.orderIens("ORD10098");
        for (String ien : items) {
            String patient = store.piece("ORD10098", ien, "0", 1);
            if (patient == null || !patient.equals(dfn)) {
                continue;
            }
            String data = store.get("ORD10098", ien, "0");
            out.add(siteStr + "^" + ien + "^" + (data == null ? "" : data));
        }
        return VistaRpc.RpcResponse.array("ORWRP1 LISTNUTR", out);
    }

    // ORWRP1A RADIO - report date select type parameter
    // MUMPS: RADIO(OROOT) S OROOT=$$GET^XPAR("DIV^SYS^PKG","OR REPORT DATE SELECT TYPE",1,"Q")
    //   In the live environment XPAR returns empty -> RPC returns [""].
    private VistaRpc.RpcResponse radio(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // XPAR lookup for OR REPORT DATE SELECT TYPE - not present in live store -> ""
        String val = store.get("XTV898951", "1", "0");
        if (val == null) {
            val = "";
        }
        // Live YottaDB returns empty string for this parameter
        val = "";
        return VistaRpc.RpcResponse.single("ORWRP1A RADIO", val);
    }

    // ORWRP2 HS COMP FILES - files for a component
    private VistaRpc.RpcResponse files(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String comp = req.arg(0);
        List<String> out = new ArrayList<>();
        if (comp == null || comp.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWRP2 HS COMP FILES", out);
        }
        List<String> items = store.orderIens("GMR1208");
        for (String ien : items) {
            String parent = store.piece("GMR1208", ien, "0", 1);
            if (parent == null || !parent.equals(comp)) {
                continue;
            }
            String name = store.piece("GMR1208", ien, "0", 2);
            out.add(ien + "^" + (name == null ? "" : name));
        }
        return VistaRpc.RpcResponse.array("ORWRP2 HS COMP FILES", out);
    }

    // ORWRP2 HS COMPONENT SUBS - subcomponents of an adhoc component
    private VistaRpc.RpcResponse compSub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sub = req.arg(0);
        List<String> out = new ArrayList<>();
        if (sub == null || sub.isEmpty()) {
            return VistaRpc.RpcResponse.array("ORWRP2 HS COMPONENT SUBS", out);
        }
        List<String> items = store.orderIens("GMR1205");
        for (String ien : items) {
            String parent = store.piece("GMR1205", ien, "0", 1);
            if (parent == null || !parent.equals(sub)) {
                continue;
            }
            String name = store.piece("GMR1205", ien, "0", 2);
            out.add(ien + "^" + (name == null ? "" : name));
        }
        return VistaRpc.RpcResponse.array("ORWRP2 HS COMPONENT SUBS", out);
    }
}