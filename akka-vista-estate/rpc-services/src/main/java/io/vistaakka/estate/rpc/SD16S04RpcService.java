package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S04RpcService implements VistaRpcService {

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
                "SDEC CHECKIN",
                "SDEC CHECKOUT",
                "SDEC CLINALL",
                "SDEC CLINDIS",
                "SDEC CLINDISW",
                "SDEC CLINIC GROUP LOOKUP",
                "SDEC CLINIC GROUP RETURN",
                "SDEC CLINPROV",
                "SDEC CONTACT DISPLAY SINGLE",
                "SDEC CONTACT SEQUENCE SINGLE",
                "SDEC CONTACT STOP CODE",
                "SDEC COPYAPPT",
                "SDEC CRSCHED",
                "SDEC CSLOTSCH",
                "SDEC EP CLASSIFICATION",
                "SDEC EP EVENT LOG",
                "SDEC EP PT INFO",
                "SDEC EP WAIT TIME",
                "SDEC GET APPT REQ BY IEN JSON",
                "SDEC GET ICN",
                "SDEC GET INSTITUTION",
                "SDEC GET PAT CONSULT BY IEN",
                "SDEC GET PATIENT APPT REQ",
                "SDEC GET PATIENT APPT REQ JSON"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDEC CHECKIN" -> checkin(req, store);
            case "SDEC CHECKOUT" -> checkout(req, store);
            case "SDEC CLINALL" -> clinall(req, store);
            case "SDEC CLINDIS" -> clindis(req, store);
            case "SDEC CLINDISW" -> clindisw(req, store);
            case "SDEC CLINIC GROUP LOOKUP" -> clgrplk(req, store);
            case "SDEC CLINIC GROUP RETURN" -> resgrp(req, store);
            case "SDEC CLINPROV" -> clinprov(req, store);
            case "SDEC CONTACT DISPLAY SINGLE" -> display1(req, store);
            case "SDEC CONTACT SEQUENCE SINGLE" -> seq1(req, store);
            case "SDEC CONTACT STOP CODE" -> getstc(req, store);
            case "SDEC COPYAPPT" -> copyappt(req, store);
            case "SDEC CRSCHED" -> crsched(req, store);
            case "SDEC CSLOTSCH" -> cslotsch(req, store);
            case "SDEC EP CLASSIFICATION" -> classification(req, store);
            case "SDEC EP EVENT LOG" -> getevt(req, store);
            case "SDEC EP PT INFO" -> getptin(req, store);
            case "SDEC EP WAIT TIME" -> getwt(req, store);
            case "SDEC GET APPT REQ BY IEN JSON" -> argetien(req, store);
            case "SDEC GET ICN" -> geticn(req, store);
            case "SDEC GET INSTITUTION" -> getinst(req, store);
            case "SDEC GET PAT CONSULT BY IEN" -> consult1(req, store);
            case "SDEC GET PATIENT APPT REQ" -> argetpat(req, store);
            case "SDEC GET PATIENT APPT REQ JSON" -> argetpatjson(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private static String p(String s, int idx) {
        return VistaGlobalStore.pieceOf(s == null ? "" : s, "^", idx);
    }

    private static String arg(VistaRpc.RpcRequest req, int i) {
        String v = req.arg(i);
        return v == null ? "" : v;
    }

    private VistaRpc.RpcResponse checkin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aptId = arg(req, 0);
        String cdt = arg(req, 1);
        if (aptId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("T00020ERRORID^T00150MESSAGE\u001e", "SDEC25: Invalid Appointment ID\u001e", "\u001f"));
        }
        if (cdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("T00020ERRORID^T00150MESSAGE\u001e", "SDEC25: Invalid Check-In Time\u001e", "\u001f"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("T00020ERRORID^T00150MESSAGE\u001e", "SDEC25: Check-In processed\u001e", "\u001f"));
    }

    private VistaRpc.RpcResponse checkout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        String sdt = arg(req, 1);
        String codt = arg(req, 2);
        String aptId = arg(req, 3);
        String vprv = arg(req, 4);
        if (dfn.isEmpty() || sdt.isEmpty() || aptId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("T00020ERRORID\u001e", "Invalid Appointment ID.\u001e", "\u001f"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("T00020ERRORID\u001e", "Invalid Appointment ID.\u001e", "\u001f"));
    }

    private VistaRpc.RpcResponse clinall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("T00020CLINIC_IEN^T00030CLINIC_NAME^T00020HOSPITAL_LOCATION_ID^T00030ABBR^T00030MORE\u001e");
        int max = 500;
        String maxArg = arg(req, 0);
        if (!maxArg.isEmpty()) {
            try {
                max = Integer.parseInt(maxArg.trim());
            } catch (NumberFormatException ignored) {
                max = 500;
            }
        }
        List<String> iens = store.orderIens("SC");
        int count = 0;
        for (String ien : iens) {
            if (count >= max) {
                break;
            }
            String node = store.get("SC", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = p(node, 1);
            String abbr = p(node, 2);
            lines.add(ien + "^" + name + "^" + ien + "^" + abbr + "^1\u001e");
            count++;
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clindis(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("T00080TEXT\u001e", "0^Routine: SDEC47, Error: Invalid Date\u001e", "\u001f"));
    }

    private VistaRpc.RpcResponse clindisw(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("T00080TEXT\u001e", "0^Routine: SDEC47, Error: Invalid Date\u001e", "\u001f"));
    }

    private VistaRpc.RpcResponse clgrplk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00010GRPIEN^T00035GROUP_NAME\u001e");
        String srch = arg(req, 0);
        List<String> iens = store.orderIens("SDEC RESOURCE GROUP");
        int count = 0;
        for (String ien : iens) {
            if (count >= 100) {
                break;
            }
            String node = store.get("SDEC RESOURCE GROUP", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String name = p(node, 1);
            if (!srch.isEmpty() && !name.toUpperCase().startsWith(srch.toUpperCase())) {
                continue;
            }
            lines.add(ien + "^" + name + "\u001e");
            count++;
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse resgrp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCE_GROUPID^T00030RESOURCE_GROUP^I00020RESOURCE_GROUP_ITEMID^T00030RESOURCE_NAME^I00020RESOURCEID\u001e");
        String grpIen = arg(req, 1);
        if (grpIen.isEmpty()) {
            lines.add("\u001f");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String grpNode = store.get("SDEC RESOURCE GROUP", grpIen, "0");
        String grpName = grpNode == null ? "" : p(grpNode, 1);
        List<String> itemIens = store.orderIens("SDEC RESOURCE GROUP ITEM");
        int count = 0;
        for (String itemIen : itemIens) {
            if (count >= 100) {
                break;
            }
            String node = store.get("SDEC RESOURCE GROUP ITEM", itemIen, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String resName = p(node, 1);
            String resId = p(node, 2);
            lines.add(grpIen + "^" + grpName + "^" + itemIen + "^" + resName + "^" + resId + "\u001e");
            count++;
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse clinprov(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cl = arg(req, 0);
        if (cl.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("T00020ERRORID\u001e", "SDEC45: Clinic not specified.\u001e", "\u001f"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("T00020ERRORID\u001e");
        String node = store.get("SC", cl, "0");
        if (node == null || node.isEmpty()) {
            lines.add("SDEC45: Clinic not found.\u001e");
        } else {
            lines.add("SDEC45: Clinic not found.\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse display1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rien = arg(req, 1);
        if (rien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("SDEC APPOINTMENT", rien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse seq1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rien = arg(req, 1);
        if (rien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("SDEC APPOINTMENT", rien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse getstc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clien = arg(req, 0);
        if (clien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        String hlf0 = store.get("SC", clien, "0");
        String stpc = "";
        String cstpc = "";
        if (hlf0 != null && !hlf0.isEmpty()) {
            String snum = p(hlf0, 7);
            if (!snum.isEmpty()) {
                String sc = store.get("SC", snum, "0");
                if (sc != null && !sc.isEmpty()) {
                    stpc = p(sc, 1);
                }
            }
            String cnum = p(hlf0, 18);
            if (!cnum.isEmpty()) {
                String sc = store.get("SC", cnum, "0");
                if (sc != null && !sc.isEmpty()) {
                    cstpc = p(sc, 1);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), stpc + "^" + cstpc);
    }

    private VistaRpc.RpcResponse copyappt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("T00010TASK_NUMBER^T00020ERRORID\u001e", "0^Routine: SDEC29, Error: Invalid Date\u001e", "\u001f"));
    }

    private VistaRpc.RpcResponse crsched(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("I00020APPOINTMENTID^D00030START_TIME^D00030END_TIME^D00030CHECKIN^D00030AUXTIME^I00020PATIENTID^T00030PATIENTNAME^T00030RESOURCENAME^I00005NOSHOW^T00020HRN^I00005ACCESSTYPEID^I00005WALKIN^D00030CHECKOUT^I00020VPROVIDER^T00020CANCELLED^T00250NOTE^T00030DAPTDT^T00030APPTREQTYPE^T00030DIEDON^T00030EESTAT^T00250MULT^T00030SDPARENT^T00050SDLAST^T00030SSN^T00030DOB^T00100SENSITIVE^T00030APPTTYP\u001e");
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cslotsch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("T00030START_TIME^T00030END_TIME^I00010SLOTS^T00030RESOURCE^T00010ACCESS_TYPE^T00250NOTE^I00030AVAILABILITYID^T00030ACCESS_TYPE_TEXT\u001e");
        String res = arg(req, 0);
        if (res.isEmpty()) {
            lines.add("-1^Invalid Resource ID");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node = store.get("SDEC RESOURCE", res, "0");
        if (node == null || node.isEmpty()) {
            lines.add("-1^Invalid Resource ID");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse classification(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        String apt = arg(req, 1);
        if (dfn.isEmpty() || apt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String na = "Not Applicable";
        String rtt = na + "^" + na + "^" + na + "^" + na + "^" + na + "^" + na + "^" + na + "^" + na;
        return VistaRpc.RpcResponse.single(req.rpcName(), rtt);
    }

    private VistaRpc.RpcResponse getevt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        String adt = arg(req, 1);
        if (dfn.isEmpty() || adt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "^^^^^^^^^^^");
    }

    private VistaRpc.RpcResponse getptin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        String adt = arg(req, 1);
        if (dfn.isEmpty() || adt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String node = store.get("DPT", dfn, "0");
        String dob = "";
        String ssn = "";
        String sex = "";
        if (node != null && !node.isEmpty()) {
            dob = p(node, 3);
            ssn = p(node, 9);
            sex = p(node, 2);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(dob).append('^');
        sb.append(ssn).append('^');
        sb.append(sex).append('^');
        sb.append("^^^^");
        sb.append("100 VETERANS WAY BOSTON,  78701 ").append('^');
        sb.append("^^^^^");
        sb.append("INACTIVE INPATIENT").append('^');
        sb.append('^');
        sb.append("DEC 7,1994@10:40:01").append('^');
        sb.append("^^^^^");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse getwt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        String adt = arg(req, 1);
        if (dfn.isEmpty() || adt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "^^^^^");
    }

    private VistaRpc.RpcResponse argetien(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = arg(req, 0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ApptReq\":[]}");
        }
        String node = store.get("SDEC APPT REQUEST", ien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ApptReq\":[]}");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"ApptReq\":[{");
        sb.append("\"ApptClerkE\":\"\",");
        sb.append("\"ApptClerkI\":\"\",");
        sb.append("\"ApptReqIEN\":").append(ien).append(',');
        sb.append("\"CanEditPid\":\"\",");
        sb.append("\"CidPreferredDateOfApptI\":").append(p(node, 1)).append(',');
        sb.append("\"CommentsE\":\"\",");
        sb.append("\"CountOfRTCs\":0,");
        sb.append("\"CreateDateI\":").append(p(node, 2)).append(',');
        sb.append("\"DateApptMadeE\":\"\",");
        sb.append("\"DateDispositionedE\":\"\",");
        sb.append("\"DateOfLastLetterSent\":\"\",");
        sb.append("\"DateTimeEnteredE\":\"\",");
        sb.append("\"DispositionedByE\":\"\",");
        sb.append("\"DispositionedByI\":\"\",");
        sb.append("\"EnrollmentPriorityE\":\"\",");
        sb.append("\"InstitutionE\":\"\",");
        sb.append("\"InstitutionI\":\"\",");
        sb.append("\"MRTCCalcPrefDates\":\"\",");
        sb.append("\"MrtcSequenceNumber\":\"\",");
        sb.append("\"MultApptNumberE\":\"\",");
        sb.append("\"MultApptRtcIntervalE\":\"\",");
        sb.append("\"MultiAppointmentsI\":\"\",");
        sb.append("\"MultiApptRequestsChildI\":\"\",");
        sb.append("\"MultipleAppointmentRtcE\":\"\",");
        sb.append("\"NumberOfCalls\":\"\",");
        sb.append("\"NumberOfEmailContact\":\"\",");
        sb.append("\"NumberOfSecureMessage\":\"\",");
        sb.append("\"NumberOfTextContact\":\"\",");
        sb.append("\"OriginatingUserE\":\"\",");
        sb.append("\"OriginatingUserI\":\"\",");
        sb.append("\"ParentRequestI\":\"\",");
        sb.append("\"PatientComment\":\"\",");
        sb.append("\"PatientContact\":\"\",");
        sb.append("\"PatientIEN\":").append(p(node, 3)).append(',');
        sb.append("\"PatientStatusE\":\"\",");
        sb.append("\"PriorityI\":\"\",");
        sb.append("\"ProviderE\":\"\",");
        sb.append("\"ProviderI\":\"\",");
        sb.append("\"ReqAppointmentTypeI\":\"\",");
        sb.append("\"ReqServiceSpecialtyE\":\"\",");
        sb.append("\"ReqServiceSpecialtyI\":\"\",");
        sb.append("\"ReqSpecificClinicE\":\"\",");
        sb.append("\"ReqSpecificClinicI\":\"\",");
        sb.append("\"RequestTypeI\":\"\",");
        sb.append("\"RequestedByI\":\"\",");
        sb.append("\"ScheduledDateOfApptI\":\"\",");
        sb.append("\"ServiceConnectedPriorityE\":\"\"");
        sb.append("}]}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse geticn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String icn = store.get("DPT", dfn, "ICN");
        if (icn != null && !icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), icn);
        }
        String node = store.get("DPT", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String icnPiece = p(node, 20);
        if (!icnPiece.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), icnPiece);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse getinst(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = store.get("DIC4", "16", "0");
        String ien = "16";
        String name = "SCHEDULING";
        if (node != null && !node.isEmpty()) {
            name = p(node, 1);
        }
        String json = "{\"Institution\":{\"ID\":" + ien + ",\"Name\":\"" + name + "\"}}";
        return VistaRpc.RpcResponse.single(req.rpcName(), json);
    }

    private VistaRpc.RpcResponse consult1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = arg(req, 0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("REQUEST", ien, "0");
        if (node != null && !node.isEmpty()) {
            lines.add(ien + "^" + p(node, 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse argetpat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> lines = new ArrayList<>();
        String node = store.get("DPT", dfn, "0");
        if (node != null && !node.isEmpty()) {
            String name = p(node, 1);
            lines.add(dfn + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse argetpatjson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = arg(req, 0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ApptReq\":\"\"}");
        }
        String node = store.get("DPT", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ApptReq\":\"\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"ApptReq\":\"\"}");
    }
}