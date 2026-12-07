package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S16RpcService implements VistaRpcService {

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
                "SCMC FILE PAT TM REASGN",
                "SCMC FINDER",
                "SCMC GET PATIENT ENCOUNTERS",
                "SCMC POSITION ASSIGN LIST",
                "SCMC WAIT LIST ENTRY",
                "SCRP FILE ENTRY GETSELECTION",
                "SCRP SELECTION SOURCE",
                "SCTM AUTOLINK GETRECORD",
                "SD EWL IS PATIENT ON LIST",
                "SD FACILITY NEAR LIST",
                "SD GET APPOINTMENT TYPE",
                "SD GET CLINIC AVAILABILITY",
                "SD GET ELIGIBILITY DETAILS",
                "SD GET FIRST AVAILABLE APPT",
                "SD GET PATIENT PENDING APPTS",
                "SD HAS PATIENT PENDING APPTS",
                "SD PATIENT PENDING APPT",
                "SD VSE REPORT RPC",
                "SD W/L RETRIVE FULL DATA",
                "SD W/L RETRIVE INSTITUTION(#4)",
                "SDEC APPT STATUS",
                "SDEC BOOKHLDY",
                "SDEC CONTACT DISPLAY",
                "SDEC CONTACT SEQUENCE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SCMC FILE PAT TM REASGN" -> filePatTmReasgn(req, store);
            case "SCMC FINDER" -> finder(req, store);
            case "SCMC GET PATIENT ENCOUNTERS" -> getPatientEncounters(req, store);
            case "SCMC POSITION ASSIGN LIST" -> positionAssignList(req, store);
            case "SCMC WAIT LIST ENTRY" -> waitListEntry(req, store);
            case "SCRP FILE ENTRY GETSELECTION" -> fileEntryGetSelection(req, store);
            case "SCRP SELECTION SOURCE" -> selectionSource(req, store);
            case "SCTM AUTOLINK GETRECORD" -> autolinkGetRecord(req, store);
            case "SD EWL IS PATIENT ON LIST" -> ewlIsPatientOnList(req, store);
            case "SD FACILITY NEAR LIST" -> facilityNearList(req, store);
            case "SD GET APPOINTMENT TYPE" -> getAppointmentType(req, store);
            case "SD GET CLINIC AVAILABILITY" -> getClinicAvailability(req, store);
            case "SD GET ELIGIBILITY DETAILS" -> getEligibilityDetails(req, store);
            case "SD GET FIRST AVAILABLE APPT" -> getFirstAvailableAppt(req, store);
            case "SD GET PATIENT PENDING APPTS" -> getPatientPendingAppts(req, store);
            case "SD HAS PATIENT PENDING APPTS" -> hasPatientPendingAppts(req, store);
            case "SD PATIENT PENDING APPT" -> patientPendingAppt(req, store);
            case "SD VSE REPORT RPC" -> vseReport(req, store);
            case "SD W/L RETRIVE FULL DATA" -> wlRetrieveFullData(req, store);
            case "SD W/L RETRIVE INSTITUTION(#4)" -> wlRetrieveInstitution(req, store);
            case "SDEC APPT STATUS" -> apptStatus(req, store);
            case "SDEC BOOKHLDY" -> bookHldy(req, store);
            case "SDEC CONTACT DISPLAY" -> contactDisplay(req, store);
            case "SDEC CONTACT SEQUENCE" -> contactSequence(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // PTFILE^SCMRBK - files patient team assignments. With empty args, PARSE sets
    // SCJOB="" so the routine bails to FILEQ with no output -> null.
    private VistaRpc.RpcResponse filePatTmReasgn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String job = req.arg(9);
        if (job == null || job.isEmpty()) {
            // G:+$G(SCJOB)=0 FILEQ -> no output
            return VistaRpc.RpcResponse.empty(rpc);
        }
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Patient DFN required");
        }
        List<String> out = new ArrayList<>();
        out.add("0^1");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // FINDC^SCMCDDR0 - FIND^DIC. With empty args, SCFILE="" -> no results -> empty.
    private VistaRpc.RpcResponse finder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String file = req.arg(0);
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        String val = req.arg(4);
        String flags = req.arg(3);
        String global = fileToGlobal(file);
        if (global == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens(global);
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String name = store.get(global, ien, "0");
            if (name == null) {
                continue;
            }
            if (val != null && !val.isEmpty()) {
                String nm = VistaGlobalStore.pieceOf(name, "^", 1);
                if (nm == null || !nm.toUpperCase().contains(val.toUpperCase())) {
                    continue;
                }
            }
            count++;
            out.add(count + "^" + ien + "^" + VistaGlobalStore.pieceOf(name, "^", 1));
            if (count >= 100) {
                break;
            }
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ENCT^SCMCENCT - get patient encounters. With empty DFN and no ^SCE data -> empty.
    private VistaRpc.RpcResponse getPatientEncounters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String daysStr = req.arg(1);
        String endStr = req.arg(2);
        int days = parseIntSafe(daysStr, 30);
        int end = parseIntSafe(endStr, 0);
        if (end >= days) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^End Days must be less than Number of Days."));
        }
        if (dfn != null && !dfn.isEmpty()) {
            String name = store.get("DPT", dfn, "0");
            if (name == null) {
                return VistaRpc.RpcResponse.array(rpc, List.of("-1^Patient was not found."));
            }
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SCE");
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("SCE", ien, "0");
            if (zero == null) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (dfn != null && !dfn.isEmpty() && (pat == null || !pat.equals(dfn))) {
                continue;
            }
            count++;
            out.add(count + "^" + zero);
            if (count >= 200) {
                break;
            }
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // PSALST^SCUTBK11 - position assignment list. With empty args, no DFN -> no data -> null.
    private VistaRpc.RpcResponse positionAssignList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SCPT40442");
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("SCPT40442", ien, "0");
            if (zero == null) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            count++;
            out.add(count + "^" + zero);
            if (count >= 200) {
                break;
            }
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // WAIT^SCMCWAIT - place patient on wait list. With empty args, DFN="" -> no output -> null.
    private VistaRpc.RpcResponse waitListEntry(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        out.add("0^1");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GETSEL^SCRPBK11 - get selection entity data. With empty type/ien -> no output -> null.
    private VistaRpc.RpcResponse fileEntryGetSelection(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String type = req.arg(0);
        String ien = req.arg(1);
        if (type == null || type.isEmpty() || ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        int inc = 0;
        if ("TEAM".equals(type)) {
            String zero = store.get("SCTM40451", ien, "0");
            inc++;
            out.add(inc + "^Team Description:");
            inc++;
            out.add(inc + "^-----------------");
            String desc = store.get("SCTM40451", ien, "50");
            if (desc != null && !desc.isEmpty()) {
                inc++;
                out.add(inc + "^" + desc);
            } else {
                inc++;
                out.add(inc + "^<none specified>");
            }
        } else if ("DIVISION".equals(type)) {
            inc++;
            out.add(inc + "^Teams in  Division:");
            inc++;
            out.add(inc + "^------------------");
            List<String> teams = store.getSubEntries("SCTM40451", "AINST", ien);
            for (String t : teams) {
                if (t == null || t.isEmpty()) {
                    continue;
                }
                String zero = store.get("SCTM40451", t, "0");
                if (zero == null) {
                    continue;
                }
                inc++;
                out.add(inc + "^" + VistaGlobalStore.pieceOf(zero, "^", 1));
            }
        } else if ("PRACTITIONER".equals(type)) {
            String initials = store.piece("VA200", ien, "0", 1);
            String mail = store.piece("VA200", ien, "0", 28);
            String title = store.piece("VA200", ien, "0", 8);
            inc++;
            out.add(inc + "^ Initials: " + (initials == null || initials.isEmpty() ? "<none specified>" : initials));
            inc++;
            out.add(inc + "^Mail Code: " + (mail == null || mail.isEmpty() ? "<none specified>" : mail));
            inc++;
            out.add(inc + "^    Title: " + (title == null || title.isEmpty() ? "<none specified>" : title));
        } else if ("ROLE".equals(type)) {
            inc++;
            out.add(inc + "^Role Description:");
            inc++;
            out.add(inc + "^-----------------");
            String desc = store.get("SD40346", ien, "1");
            if (desc != null && !desc.isEmpty()) {
                inc++;
                out.add(inc + "^" + desc);
            } else {
                inc++;
                out.add(inc + "^<none specified>");
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GETDATA^SCRPBK1 - get file type entries for Selections form. Empty type -> no output -> null.
    private VistaRpc.RpcResponse selectionSource(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String type = req.arg(0);
        String text = req.arg(3);
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        if ("DIVISION".equals(type)) {
            List<String> iens = store.orderIens("SCTM40451");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("SCTM40451", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        } else if ("TEAM".equals(type)) {
            List<String> iens = store.orderIens("SCTM40451");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("SCTM40451", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        } else if ("PRACTITIONER".equals(type)) {
            List<String> iens = store.orderIens("VA200");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("VA200", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        } else if ("ROLE".equals(type)) {
            List<String> iens = store.orderIens("SD40346");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("SD40346", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        } else if ("CLINIC".equals(type)) {
            List<String> iens = store.orderIens("SC");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("SC", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        } else if ("USERCLASS".equals(type)) {
            List<String> iens = store.orderIens("USR8930");
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String zero = store.get("USR8930", ien, "0");
                if (zero == null) {
                    continue;
                }
                String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                if (text != null && !text.isEmpty() && (nm == null || !nm.toUpperCase().contains(text.toUpperCase()))) {
                    continue;
                }
                count++;
                out.add(count + "^" + (nm == null ? "" : nm) + "^" + type + "^" + ien);
                if (count >= 100) {
                    break;
                }
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GETREC^SCAPMCU3 - get team record with autolink data. Empty team -> GETEAM returns "" -> empty.
    private VistaRpc.RpcResponse autolinkGetRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String team = req.arg(0);
        if (team == null || team.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        String zero = store.get("SCTM40451", team, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.array(rpc, List.of(""));
        }
        List<String> out = new ArrayList<>();
        out.add("0^" + zero);
        List<String> links = store.getSubEntries("SCTM40456", "APRIMARY", team);
        int inc = 1;
        for (String link : links) {
            if (link == null || link.isEmpty()) {
                continue;
            }
            String glb = null;
            String type = null;
            if (link.contains("DIC(42,")) {
                glb = "DIC42";
                type = "WARD";
            } else if (link.contains("DIC(45.7,")) {
                glb = "DIC457";
                type = "SPECIALTY";
            } else if (link.contains("VA(200,")) {
                glb = "VA200";
                type = "PRACTITIONER";
            } else if (link.contains("DG(405.4,")) {
                glb = "DG4054";
                type = "ROOM";
            } else if (link.contains("SC(")) {
                glb = "SC";
                type = "CLINIC";
            }
            if (glb == null) {
                continue;
            }
            String ien = extractIen(link);
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.get(glb, ien, "0");
            if (node == null) {
                continue;
            }
            out.add(inc + "^" + VistaGlobalStore.pieceOf(node, "^", 1) + "^" + type + "^" + ien);
            inc++;
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // ISEWL^SDMRPC1 - SD EWL IS PATIENT ON LIST.
    // HASENTRY^SDWLAPI1 -> HASENTRY^SDWLDAL: $D(^SDWL(409.3,"B",DFN))>0.
    // MERGE^SDMRPC copies RESULT (a scalar 0/1) into RV(1)="RESULT=0/1".
    private VistaRpc.RpcResponse ewlIsPatientOnList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        int d = parseIntSafe(dfn, 0);
        if (d <= 0) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        // $D(^SDWL(409.3,"B",DFN))>0
        int dd = store.treeData("SDWL", "409.3", "B", dfn);
        String val = (dd > 0) ? "1" : "0";
        List<String> out = new ArrayList<>();
        out.add("1^RESULT=" + val);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // NEARLST^SDRPCLV - get NEAR list for a facility. No input params -> null.
    private VistaRpc.RpcResponse facilityNearList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        return VistaRpc.RpcResponse.empty(rpc);
    }

    // GETAPPT^SDMRPC2 - SD GET APPOINTMENT TYPE. Empty type -> GETREC returns nothing -> null.
    private VistaRpc.RpcResponse getAppointmentType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String type = req.arg(0);
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        String zero = store.get("ORD10143", type, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        out.add("1^" + zero);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getClinicAvailability(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinic = req.arg(0);
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String name = store.get("SC", clinic, "0");
        if (name == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.pieceOf(name, "^", 1));
    }

    // GETELIG^SDMRPC2 - SD GET ELIGIBILITY DETAILS. Empty elig -> GETREC returns nothing -> null.
    private VistaRpc.RpcResponse getEligibilityDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String elig = req.arg(0);
        if (elig == null || elig.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        String zero = store.get("DIC8", elig, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        List<String> out = new ArrayList<>();
        out.add("1^" + zero);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse getFirstAvailableAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinic = req.arg(0);
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        String name = store.get("SC", clinic, "0");
        if (name == null) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.pieceOf(name, "^", 1));
    }

    // GETPEND^SDMRPC1 - SD GET PATIENT PENDING APPTS.
    // GETPEND^SDMAPI1 -> GETPEND^SDMDAL2 walks ^DPT(PAT,"S",Y) forward from DT.
    // MERGE^SDMRPC flattens RESULT(...) into RV(n)="RESULT(...)=value".
    private VistaRpc.RpcResponse getPatientPendingAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String dt = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        if (dt == null || dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        int d = parseIntSafe(dfn, 0);
        if (d <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        List<String> out = new ArrayList<>();
        int counter = 1;
        String y = dt;
        // $O(^DPT(PAT,"S",Y)) forward from DT
        String cur = dt;
        while (true) {
            String next = store.treeOrder("DPT", 1, dfn, "S", cur);
            if (next == null || next.isEmpty()) {
                break;
            }
            cur = next;
            String ap = store.treeGet("DPT", dfn, "S", cur, "0");
            if (ap == null) {
                continue;
            }
            String p1 = VistaGlobalStore.pieceOf(ap, "^", 1);
            String p2 = VistaGlobalStore.pieceOf(ap, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(ap, "^", 3);
            String p4 = VistaGlobalStore.pieceOf(ap, "^", 4);
            String p5 = VistaGlobalStore.pieceOf(ap, "^", 5);
            String p11 = VistaGlobalStore.pieceOf(ap, "^", 11);
            String p16 = VistaGlobalStore.pieceOf(ap, "^", 16);
            out.add(counter++ + "^RESULT(" + cur + ",.01)=" + nz(p1));
            out.add(counter++ + "^RESULT(" + cur + ",13)=" + nz(p11));
            out.add(counter++ + "^RESULT(" + cur + ",9.5)=" + nz(p16));
            out.add(counter++ + "^RESULT(" + cur + ",2)=" + nz(p3));
            out.add(counter++ + "^RESULT(" + cur + ",3)=" + nz(p4));
            out.add(counter++ + "^RESULT(" + cur + ",4)=" + nz(p5));
            out.add(counter++ + "^RESULT(" + cur + ",5)=" + nz(p4));
            out.add(counter++ + "^RESULT(" + cur + ",10)=" + nz(p2));
            if (counter > 5000) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // HASPEND^SDMRPC1 - SD HAS PATIENT PENDING APPTS.
    // HASPEND^SDMAPI1 -> HASPEND^SDMDAL2 returns 1 if patient has pending appt.
    // MERGE^SDMRPC copies scalar RESULT into RV(1)="RESULT=0/1".
    private VistaRpc.RpcResponse hasPatientPendingAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String dt = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        if (dt == null || dt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        int d = parseIntSafe(dfn, 0);
        if (d <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1");
        }
        // Walk ^DPT(PAT,"S",Y) forward from DT; if any entry exists -> pending
        String cur = dt;
        String next = store.treeOrder("DPT", 1, dfn, "S", cur);
        String val = (next != null && !next.isEmpty()) ? "1" : "0";
        List<String> out = new ArrayList<>();
        out.add("1^RESULT=" + val);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GETPEND^SDRPCL1 - SD PATIENT PENDING APPT.
    // Returns RV(0)="1^DFN must be defined" / "1^Start date must be defined" for missing args.
    // Otherwise walks ^DPT(PAT,"S",Y) and builds RETURN(CNT,...) fields, then MERGE^SDMRPC.
    private VistaRpc.RpcResponse patientPendingAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String dt = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("1^RV(0)=1^DFN must be defined"));
        }
        if (dt == null || dt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("1^RV(0)=1^Start date must be defined"));
        }
        int d = parseIntSafe(dfn, 0);
        if (d <= 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("1^RV(0)=1^DFN must be defined"));
        }
        List<String> out = new ArrayList<>();
        int counter = 1;
        int cnt = 0;
        String cur = dt;
        while (true) {
            String next = store.treeOrder("DPT", 1, dfn, "S", cur);
            if (next == null || next.isEmpty()) {
                break;
            }
            cur = next;
            String ap = store.treeGet("DPT", dfn, "S", cur, "0");
            if (ap == null) {
                continue;
            }
            cnt++;
            String p1 = VistaGlobalStore.pieceOf(ap, "^", 1);
            String p2 = VistaGlobalStore.pieceOf(ap, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(ap, "^", 3);
            String p4 = VistaGlobalStore.pieceOf(ap, "^", 4);
            String p5 = VistaGlobalStore.pieceOf(ap, "^", 5);
            String p11 = VistaGlobalStore.pieceOf(ap, "^", 11);
            String p16 = VistaGlobalStore.pieceOf(ap, "^", 16);
            out.add(counter++ + "^RETURN(" + cnt + ",\"COLLATERAL VISIT\")=" + nz(p11));
            out.add(counter++ + "^RETURN(" + cnt + ",\"LAB\")=" + nz(p3));
            out.add(counter++ + "^RETURN(" + cnt + ",\"XRAY\")=" + nz(p4));
            out.add(counter++ + "^RETURN(" + cnt + ",\"EKG\")=" + nz(p5));
            out.add(counter++ + "^RETURN(" + cnt + ",\"CLINIC ID\")=" + nz(p1));
            out.add(counter++ + "^RETURN(" + cnt + ",\"APPOINTMENT TYPE\")=" + nz(p16));
            if (counter > 5000) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("1^RETURN=0"));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // REPORT^SDECXML - SD VSE REPORT RPC.
    // Builds XML report data into ^TMP($J,"SDECXML"). With empty args and no
    // ^XTMP("SDVSE","DT",...) data, START bails at $O -> no output -> null.
    private VistaRpc.RpcResponse vseReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        // Check for ^XTMP("SDVSE","DT",...) activity data
        int dd = store.treeData("XTMP", "SDVSE", "DT");
        if (dd <= 0) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        // If activity data exists, walk it and emit report lines
        List<String> out = new ArrayList<>();
        int counter = 1;
        String dt = "";
        while (true) {
            String next = store.treeOrder("XTMP", 1, "SDVSE", "DT", dt);
            if (next == null || next.isEmpty()) {
                break;
            }
            dt = next;
            String node = store.treeGet("XTMP", "SDVSE", "DT", dt);
            out.add(counter++ + "^" + dt + "^" + nz(node));
            if (counter > 5000) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // OUTPUT^SDWLRP1 - SD W/L RETRIVE FULL DATA.
    // If no ^SDWL(409.3,"B",DFN) entry -> SDWLRES=-1, no output -> null.
    // Otherwise FIND^DIC(409.3,...) returns DILIST data.
    private VistaRpc.RpcResponse wlRetrieveFullData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        int d = parseIntSafe(dfn, 0);
        if (d <= 0) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        // I '$D(^SDWL(409.3,"B",SDWLDFN)) S SDWLRES=-1 Q
        int dd = store.treeData("SDWL", "409.3", "B", dfn);
        if (dd <= 0) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        // Walk ^SDWL(409.3,"B",DFN,IEN) -> collect IENs
        List<String> out = new ArrayList<>();
        int counter = 1;
        String ien = "";
        while (true) {
            String next = store.treeOrder("SDWL", 1, "409.3", "B", dfn, ien);
            if (next == null || next.isEmpty()) {
                break;
            }
            ien = next;
            String zero = store.treeGet("SDWL", "409.3", ien, "0");
            if (zero == null) {
                continue;
            }
            out.add(counter++ + "^" + ien + "^" + zero);
            if (counter > 5000) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(rpc);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse wlRetrieveInstitution(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC4");
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("DIC4", ien, "0");
            if (zero == null) {
                continue;
            }
            count++;
            out.add(count + "^" + ien + "^" + zero);
            if (count >= 500) {
                break;
            }
        }
        out.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse apptStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String app = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        if (app == null || app.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String node = store.get("DPT", dfn, "S");
        if (node == null) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String status = VistaGlobalStore.pieceOf(node, "^", 2);
        return VistaRpc.RpcResponse.single(rpc, status == null ? "" : status);
    }

    // BOOKHLDY^SDEC -> BOOKHLDY^SDEC32. Returns can-book-on-holiday flag for a clinic.
    // With empty clinic arg, SDECCL="" -> no clinic -> returns 0.
    private VistaRpc.RpcResponse bookHldy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String clinic = req.arg(0);
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        int c = parseIntSafe(clinic, 0);
        if (c <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        // Check clinic exists in ^SC
        String zero = store.get("SC", clinic, "0");
        if (zero == null) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        // Check for holiday booking flag in ^SC(clinic,"1918.5") or similar
        String node = store.get("SC", clinic, "1918.5");
        if (node == null) {
            return VistaRpc.RpcResponse.single(rpc, "0");
        }
        return VistaRpc.RpcResponse.single(rpc, node);
    }

    private VistaRpc.RpcResponse contactDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        String cln = req.arg(1);
        String pdt = req.arg(2);
        String reqt = req.arg(3);
        String ser = req.arg(4);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        if (pdt == null || pdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        if (reqt == null) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("SD40961", ien, "0");
            if (rec == null) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (pat == null || !pat.equals(dfn)) {
                continue;
            }
            String recPdt = VistaGlobalStore.pieceOf(rec, "^", 3);
            if (recPdt == null || !recPdt.equals(pdt)) {
                continue;
            }
            if (cln != null && !cln.isEmpty()) {
                String recCln = VistaGlobalStore.pieceOf(rec, "^", 2);
                if (recCln == null || !recCln.equals(cln)) {
                    continue;
                }
            }
            if (ser != null && !ser.isEmpty()) {
                String recSer = VistaGlobalStore.pieceOf(rec, "^", 6);
                if (recSer == null || !recSer.equals(ser)) {
                    continue;
                }
            }
            String recReqt = VistaGlobalStore.pieceOf(rec, "^", 4);
            if (recReqt == null || !recReqt.equals(reqt)) {
                continue;
            }
            return VistaRpc.RpcResponse.single(rpc, ien + "^" + rec);
        }
        return VistaRpc.RpcResponse.single(rpc, "");
    }

    private VistaRpc.RpcResponse contactSequence(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String df1 = req.arg(0);
        String cl1 = req.arg(1);
        String pdate = req.arg(2);
        String rtype = req.arg(3);
        String srr = req.arg(4);
        if (df1 == null || df1.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        if (pdate == null || pdate.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "");
        }
        String cl = cl1 == null ? "" : cl1;
        String sr = srr == null ? "" : srr;
        List<String> iens = store.orderIens("SD40961");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("SD40961", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (pat == null || !pat.equals(df1)) {
                continue;
            }
            String squ = store.piece("SD40961", ien, "1", 3);
            if (squ == null || squ.isEmpty()) {
                continue;
            }
            String recPdate = VistaGlobalStore.pieceOf(rec, "^", 3);
            if (recPdate == null || !recPdate.equals(pdate)) {
                continue;
            }
            String recRtype = VistaGlobalStore.pieceOf(rec, "^", 4);
            if (rtype != null && !rtype.isEmpty() && (recRtype == null || !recRtype.equals(rtype))) {
                continue;
            }
            String recCl = VistaGlobalStore.pieceOf(rec, "^", 2);
            String recSrr = VistaGlobalStore.pieceOf(rec, "^", 6);
            boolean matchCl = recCl != null && recCl.equals(cl);
            boolean matchSrr = recSrr != null && recSrr.equals(sr);
            if (matchCl || matchSrr) {
                int next = parseIntSafe(squ, 0) + 1;
                return VistaRpc.RpcResponse.single(rpc, String.valueOf(next));
            }
        }
        return VistaRpc.RpcResponse.single(rpc, "");
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String fileToGlobal(String file) {
        if (file == null || file.isEmpty()) {
            return null;
        }
        String f = file.trim();
        if (f.equals("2")) {
            return "DPT";
        }
        if (f.equals("4")) {
            return "DIC4";
        }
        if (f.equals("8")) {
            return "DIC8";
        }
        if (f.equals("200")) {
            return "VA200";
        }
        if (f.equals("44")) {
            return "SC";
        }
        if (f.equals("409.1")) {
            return "ORD10143";
        }
        if (f.equals("404.51")) {
            return "SCTM40451";
        }
        if (f.equals("404.57")) {
            return "SCTM40457";
        }
        if (f.equals("403.46")) {
            return "SD40346";
        }
        if (f.equals("8930")) {
            return "USR8930";
        }
        return null;
    }

    private static String extractIen(String link) {
        if (link == null) {
            return null;
        }
        int comma = link.lastIndexOf(',');
        if (comma < 0) {
            return null;
        }
        int start = comma;
        while (start > 0 && Character.isDigit(link.charAt(start - 1))) {
            start--;
        }
        if (start == comma) {
            return null;
        }
        return link.substring(start, comma);
    }

    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }
}
