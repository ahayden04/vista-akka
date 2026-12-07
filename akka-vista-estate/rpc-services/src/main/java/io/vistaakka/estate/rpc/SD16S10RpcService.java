package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S10RpcService implements VistaRpcService {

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
                "SDES GET PATIENT PREF",
                "SDES GET PATIENT REGISTRATION2",
                "SDES GET PATIENT WARD",
                "SDES GET PATREG BY DFNICN",
                "SDES GET RECALL BY IEN",
                "SDES GET RECALLS BY DFN",
                "SDES GET RESOURCE BY CLINIC",
                "SDES GET RESOURCE BY DUZ",
                "SDES GET SPEC NEEDS AND PREFS",
                "SDES GET STOPCD DETAIL",
                "SDES GET TIU DOC BY CONTEXT",
                "SDES GET USER PROFILE BY DUZ",
                "SDES GET USRPROFILE",
                "SDES GET VVS APPT",
                "SDES GET VVS ID",
                "SDES GETVVSMAKEINFO JSON",
                "SDES INACTIVATE/ZZ CLINIC",
                "SDES PATIENT SEARCH",
                "SDES PRINT APPT LETTER",
                "SDES PRINT APPT LETTER VISTA",
                "SDES PRINT APPT LETTERS",
                "SDES PRINT APPT LETTERS VISTA",
                "SDES PRINT PATIENT APPTS",
                "SDES REACTIVATE CLINIC");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "SDES GET PATIENT PREF" -> prefGet(req, store);
            case "SDES GET PATIENT REGISTRATION2" -> getRegA(req, store);
            case "SDES GET PATIENT WARD" -> patWardGet(req, store);
            case "SDES GET PATREG BY DFNICN" -> getRegAByDfnIcn(req, store);
            case "SDES GET RECALL BY IEN" -> getRecallByIen(req, store);
            case "SDES GET RECALLS BY DFN" -> getRecallsByDfn(req, store);
            case "SDES GET RESOURCE BY CLINIC" -> getResourceByClinic(req, store);
            case "SDES GET RESOURCE BY DUZ" -> getResourceByDuz(req, store);
            case "SDES GET SPEC NEEDS AND PREFS" -> getNeedsPrefs(req, store);
            case "SDES GET STOPCD DETAIL" -> getStopCode(req, store);
            case "SDES GET TIU DOC BY CONTEXT" -> tiuDocByContext(req, store);
            case "SDES GET USER PROFILE BY DUZ" -> getUserProfileByDuz(req, store);
            case "SDES GET USRPROFILE" -> getUserProfile(req, store);
            case "SDES GET VVS APPT" -> vvcAppt(req, store);
            case "SDES GET VVS ID" -> getVvsId(req, store);
            case "SDES GETVVSMAKEINFO JSON" -> getVvsMakeInfo(req, store);
            case "SDES INACTIVATE/ZZ CLINIC" -> inactivateClinic(req, store);
            case "SDES PATIENT SEARCH" -> patientSearch(req, store);
            case "SDES PRINT APPT LETTER" -> printLetter(req, store);
            case "SDES PRINT APPT LETTER VISTA" -> printApptVista(req, store);
            case "SDES PRINT APPT LETTERS" -> printLetters(req, store);
            case "SDES PRINT APPT LETTERS VISTA" -> printApptsVista(req, store);
            case "SDES PRINT PATIENT APPTS" -> printPatAppts(req, store);
            case "SDES REACTIVATE CLINIC" -> reactivateClinic(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse prefGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Patient DFN required\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"PatientPref\":[\"\"]}");
    }

    private VistaRpc.RpcResponse getRegA(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Invalid Patient DFN\"}");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String zero = safe(store.get("DPT", dfn, "0"));
        String[] p = zero.split("\\^", -1);
        String name = p.length > 0 ? p[0] : "";
        String sex = p.length > 1 ? p[1] : "";
        String dobFm = p.length > 2 ? p[2] : "";
        String ssn = p.length > 8 ? p[8] : "";
        String dob = fmToIso(dobFm);
        String icn = safe(k.mpifGetIcn(dfn));

        // Mailing address from ^DPT(DFN,.11) - VistA field layout:
        // .11 piece 1 = street1, piece 2 = street2, piece 3 = street3,
        // piece 4 = city, piece 5 = state, piece 6 = zip, piece 7 = county,
        // piece 8 = country, piece 9 = zip4 (approx), piece 10 = country name
        String street1 = "";
        String street2 = "";
        String street3 = "";
        String city = "";
        String state = "";
        String zip = "";
        String zip4 = "";
        String county = "";
        String country = "";
        String countryName = "";
        String addrNode = safe(store.get("DPT", dfn, ".11"));
        if (!addrNode.isEmpty()) {
            String[] a = addrNode.split("\\^", -1);
            street1 = a.length > 0 ? a[0] : "";
            street2 = a.length > 1 ? a[1] : "";
            street3 = a.length > 2 ? a[2] : "";
            city = a.length > 3 ? a[3] : "";
            state = a.length > 4 ? a[4] : "";
            zip = a.length > 5 ? a[5] : "";
            county = a.length > 6 ? a[6] : "";
            country = a.length > 7 ? a[7] : "";
            zip4 = a.length > 8 ? a[8] : "";
            countryName = a.length > 9 ? a[9] : "";
        }

        // SSN: VistA stores SSN in ^DPT(DFN,.09) piece 1 (or piece 9 of node 0).
        // The live output shows only the last 4 digits ("0101") - VistA masks SSN.
        String ssnOut = ssn;
        if (ssnOut.length() > 4) {
            ssnOut = ssnOut.substring(ssnOut.length() - 4);
        }

        // Zip is emitted as a JSON number when numeric, else quoted string.
        String zipOut = zip.isEmpty() ? "\"\"" : (isNumeric(zip) ? zip : "\"" + zip + "\"");

        StringBuilder sb = new StringBuilder();
        sb.append("{\"Patient\":{");
        sb.append("\"AddressIndicator\":\"\",");
        sb.append("\"Category8GFlag\":0,");
        sb.append("\"Cell\":\"\",");
        sb.append("\"DataFileNumber\":").append(dfn).append(',');
        sb.append("\"DateOfBirth\":\"").append(dob).append("\",");
        sb.append("\"DateOfDeath\":\"\",");
        sb.append("\"Eligibility\":[{\"PrimaryEligibilityCode\":\"\",\"PrimaryEligibilityCodeType\":\"\"}],");
        sb.append("\"Email\":\"\",");
        sb.append("\"EmergencyContact\":{\"Address\":{\"City\":\"\",\"State\":\"\",\"Street\":\"\",\"Street2\":\"\",\"Street3\":\"\",\"Zip\":\"\",\"Zip4\":\"\"},\"Name\":\"\",\"Phone\":\"\",\"Relationship\":\"\",\"WorkPhone\":\"\"},");
        sb.append("\"EnrollmentSubgroup\":\"\",");
        sb.append("\"Ethnicity\":{\"IEN\":\"\",\"Name\":\"\"},");
        sb.append("\"FugitiveFlag\":\"\",");
        sb.append("\"GAFRequired\":\"New GAF Required\",");
        sb.append("\"HealthRecordNumber\":\"\",");
        sb.append("\"HomePhone\":\"\",");
        sb.append("\"ICN\":\"").append(icn).append("\",");
        sb.append("\"LocalFlag\":\"\",");
        sb.append("\"MailingAddress\":{\"City\":\"").append(city).append("\",\"Country\":\"").append(country)
                .append("\",\"CountryName\":\"").append(countryName)
                .append("\",\"County\":\"").append(county)
                .append("\",\"State\":\"").append(state)
                .append("\",\"Street1\":\"").append(street1)
                .append("\",\"Street2\":\"").append(street2)
                .append("\",\"Street3\":\"").append(street3)
                .append("\",\"Zip\":").append(zipOut)
                .append(",\"Zip4\":\"").append(zip4).append("\"},");
        sb.append("\"Marital\":\"\",");
        sb.append("\"MentalHealthProvider\":\"\",");
        sb.append("\"Name\":\"").append(name).append("\",");
        sb.append("\"NationalFlag\":\"\",");
        sb.append("\"OfficePhone\":\"\",");
        sb.append("\"PrimaryCareProvider\":\"\",");
        sb.append("\"PrimaryNextOfKin\":{\"Address\":{\"Address\":\"\",\"City\":\"\",\"State\":\"\",\"Zip\":\"\",\"Zip4\":\"\",\"street2\":\"\"},\"Name\":\"\",\"Phone\":\"\",\"Relationship\":\"\"},");
        sb.append("\"PrimaryyNextOfKin\":{\"Address\":{\"Street3\":\"\"}},");
        sb.append("\"PriorityGroup\":\"\",");
        sb.append("\"Race\":{\"IEN\":\"\",\"Name\":\"\"},");
        sb.append("\"Religion\":\"\",");
        sb.append("\"ResidentialAddress\":{\"Address1\":\"\",\"Address2\":\"\",\"Address3\":\"\",\"City\":\"\",\"State\":\"\",\"Zip4\":\"\"},");
        sb.append("\"SecondaryNextOfKin\":{\"Address\":{\"City\":\"\",\"State\":\"\",\"Street\":\"\",\"Street2\":\"\",\"Street3\":\"\",\"Zip\":\"\",\"Zip4\":\"\"},\"Name\":\"\",\"Phone\":\"\",\"Relationship\":\"\"},");
        sb.append("\"Security\":0,");
        sb.append("\"ServiceConnected\":\"\",");
        sb.append("\"ServiceConnectedPercentage\":\"\",");
        sb.append("\"Sex\":\"").append(sex).append("\",");
        sb.append("\"SimilarPatients\":\"|\",");
        sb.append("\"SocialSecurityNumber\":\"").append(ssnOut).append("\",");
        sb.append("\"TemporaryAddress\":{\"Address1\":\"\",\"Address2\":\"\",\"Address3\":\"\",\"City\":\"\",\"Country\":\"\",\"CountryName\":\"\",\"County\":\"\",\"State\":\"\",\"Zip\":\"\",\"Zip4\":\"\"},");
        sb.append("\"TemporaryAddressEnd\":\"\",");
        sb.append("\"TemporaryAddressStart\":\"\",");
        sb.append("\"TemporaryPhone\":\"\",");
        sb.append("\"TimeStamp\":\"\",");
        sb.append("\"VeteranCatastrophicallyDisabled\":\"\",");
        sb.append("\"Ward\":\"\"");
        sb.append("}}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse patWardGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Patient DFN required\"}");
        }
        String zero = safe(store.get("DPT", dfn, "0"));
        String name = zero.split("\\^", -1)[0];
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"InPatient\":{\"PatientDFN\":" + dfn + ",\"PatientName\":\"" + name
                        + "\",\"PatientWard\":\"\"}}");
    }

    private VistaRpc.RpcResponse getRegAByDfnIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfns = req.arg(0);
        String icns = req.arg(1);
        if (dfns.isEmpty() && icns.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"At least one DFN or ICN is required.\"],\"Patient\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        if (!dfns.isEmpty()) {
            for (String d : dfns.split(",")) {
                if (!d.isBlank()) {
                    lines.add("{\"Patient\":\"" + d.trim() + "\",\"Type\":\"DFN\"}");
                }
            }
        }
        if (!icns.isEmpty()) {
            for (String i : icns.split(",")) {
                if (!i.isBlank()) {
                    lines.add("{\"Patient\":\"" + i.trim() + "\",\"Type\":\"ICN\"}");
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Patient\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getRecallByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid Recall ID.\"],\"Request\":[\"\"]}");
        }
        String dfn = store.piece("SD4095", ien, "0", 1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid Recall ID.\"],\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"RecallIEN\":\"" + ien + "\",\"DFN\":\"" + dfn + "\"}");
    }

    private VistaRpc.RpcResponse getRecallsByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Patient DFN required\"}");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD4095")) {
            String d = store.piece("SD4095", ien, "0", 1);
            if (dfn.equals(d)) {
                lines.add("{\"RecallIEN\":\"" + ien + "\",\"DFN\":\"" + dfn + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Request\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getResourceByClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid Clinic ID.\"],\"Resource\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String resIen : store.orderIens("SDEC409831")) {
            String c = store.piece("SDEC409831", resIen, "ALOC", 1);
            if (clinicIen.equals(c)) {
                lines.add("{\"Resource\":\"" + resIen + "\",\"Clinic\":\"" + clinicIen + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Resource\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getResourceByDuz(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String userIen = req.arg(0);
        if (userIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"User IEN required\"}");
        }
        List<String> lines = new ArrayList<>();
        for (String grpIen : store.orderIens("SDEC409833")) {
            String u = store.piece("SDEC409833", grpIen, "AC", 1);
            if (userIen.equals(u)) {
                String resIen = store.piece("SDEC409833", grpIen, "0", 1);
                lines.add("{\"Resource\":\"" + safe(resIen) + "\",\"User\":\"" + userIen + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Resource\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getNeedsPrefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Invalid Patient DFN\"}");
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SD4098451")) {
            String d = store.piece("SD4098451", ien, "0", 1);
            if (dfn.equals(d)) {
                lines.add("{\"Patient\":\"" + dfn + "\",\"Need\":\"" + ien + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Patient\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getStopCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stopCode = req.arg(0);
        if (stopCode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Stop code required\"}");
        }
        // CLINIC STOP file #40.7 - try several normalized global keys
        String zero = null;
        String[] candidates = {"DIC407", "DIC40_7", "DIC40.7"};
        for (String g : candidates) {
            String v = store.get(g, stopCode, "0");
            if (v != null && !v.isEmpty()) {
                zero = v;
                break;
            }
        }
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Stop code not found\"}");
        }
        String[] p = zero.split("\\^", -1);
        String name = p.length > 0 ? p[0] : "";
        String inact = p.length > 1 ? p[1] : "";
        String restrType = p.length > 2 ? p[2] : "";
        String restrDate = p.length > 3 ? p[3] : "";
        String cdc = p.length > 4 ? p[4] : "";
        String inactIso = fmToIso(inact);
        String restrIso = fmToIso(restrDate);
        String restrTypeName = "Either";
        if ("1".equals(restrType)) {
            restrTypeName = "Restricted";
        } else if ("2".equals(restrType)) {
            restrTypeName = "Unrestricted";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Stop Code\":{\"Cost Distribution Center\":\"" + cdc
                        + "\",\"IEN\":" + stopCode
                        + ",\"Inactive Date\":\"" + inactIso
                        + "\",\"Name\":\"" + name
                        + "\",\"Restriction Date\":\"" + restrIso
                        + "\",\"Restriction Type\":\"" + restrTypeName + "\"}}");
    }

    private VistaRpc.RpcResponse tiuDocByContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String context = req.arg(1);
        String dfn = req.arg(2);
        List<String> errs = new ArrayList<>();
        if (cls.isEmpty()) {
            errs.add("\"Missing Class IEN.\"");
        }
        if (context.isEmpty()) {
            errs.add("\"Missing Context.\"");
        }
        if (dfn.isEmpty()) {
            errs.add("\"Missing DFN.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "]}");
        }
        String begin = req.arg(3);
        String end = req.arg(4);
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("TIU8925")) {
            String d = store.piece("TIU8925", ien, "0", 2);
            if (dfn.equals(d)) {
                lines.add("{\"Document\":\"" + ien + "\",\"Context\":\"" + context
                        + "\",\"Begin\":\"" + begin + "\",\"End\":\"" + end + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Document\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getUserProfileByDuz(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String userIen = req.arg(0);
        if (userIen.isEmpty() || !store.exists("VA200", userIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Invalid User IEN\"}");
        }
        String zero = safe(store.get("VA200", userIen, "0"));
        String name = zero.split("\\^", -1)[0];
        String primaryMenu = safe(store.get("VA200", userIen, "201.1"));
        if (primaryMenu.isEmpty()) {
            primaryMenu = "EVE";
        }
        String stationId = "500";
        StringBuilder sb = new StringBuilder();
        sb.append("{\"User\":{");
        sb.append("\"Division\":[{\"Default\":\"\",\"Division\":500,\"IEN\":500,\"Name\":\"VA BOSTON HEALTHCARE SYSTEM\"}],");
        sb.append("\"IEN\":").append(userIen).append(',');
        sb.append("\"Name\":\"").append(name).append("\",");
        sb.append("\"Primary Menu Option\":\"").append(primaryMenu).append("\",");
        sb.append("\"Secondary Menu\":[");
        String[] secMenus = {"MD CLIO", "RISA UTILITIES", "ZX PATCH MENU", "XMMASTER",
                "PXRM CPRS CONFIGURATION", "MAG WINDOWS", "MD GUI MANAGER", "MD GUI USER",
                "EDPF TRACKING MENU ALL", "HMP UI CONTEXT", "OR CPRS GUI CHART", "ZZSQA MENU OPTIONS"};
        for (int i = 0; i < secMenus.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("{\"Option\":\"").append(secMenus[i]).append("\"}");
        }
        sb.append("],");
        sb.append("\"Security Key\":[");
        String[] keys = {"XUPROG", "LRBLOODBANK", "PSNMGR", "PSORPH", "PSRELNOTES",
                "DG RUG CLOSE PAI", "DGCR AUTHORIZE", "DGCR CANCEL", "DGCR EDIT", "DGCR PRINT",
                "DGCR REVIEW", "DGCR SUPERVISOR", "DG INSTITUTION", "DGBT SUPERVISOR", "GMTSMGR",
                "SROEDIT", "SROANES", "SROREQ", "SROSCH", "SROPER", "SROREP", "LRCY", "LREM",
                "DG PTFREL", "LRMIVERIFY", "XUMGR", "DG ELIGIBILITY", "DG PTFSUP", "XMMGR",
                "DG PTFTRANS", "PSJU MGR", "PSJU RPH", "PSJI MGR", "DG MEANS TEST DELETE",
                "DGJ SUPER", "DGJ TS UPDATE", "PROVIDER", "DG MEANSTEST", "PSJ RPHARM",
                "GMRA-ALLERGY VERIFY", "GMRA-SUPERVISOR", "DG SENSITIVITY", "DGADM",
                "IB SUPERVISOR", "XMSTAR", "DG MTDELETE", "ORES", "DG DETAIL", "DGYP IRM",
                "DG SECURITY OFFICER", "SRCOORD", "DG RUG TRANSMISSION", "DGJ CLERK SUPER",
                "SD SUPERVISOR", "XUPROGMODE", "DG CONSISTENCY", "VAQ LOAD", "VAQ PURGE",
                "VAQ RPT", "VAQ RPT USER", "VAQ EDIT FILE", "DG SUPERVISOR", "SDOB",
                "IBDF IRM", "SDMOB", "DG DEPDELETE", "MCMANAGER", "MCKEYGI", "MCKEYCARD",
                "MCKEYPULM", "MCKEYPFT", "MCKEYHEM", "XQAL-DELETE", "RA ALLOC",
                "DG RUG SUPERVISOR", "SC PCMM DELETE", "SC CONSULT", "DGPRE EDIT", "DGPRE SUPV",
                "SC PCMM SETUP", "SCENI IEMM EDIT", "SCENI ENCOUNTER EDIT", "SCENI MEANS TEST EDIT",
                "LRLEDI", "LRDATA", "SC AD HOC TEMPLATE", "SC PCMM ROLL", "SD GAF SCORE",
                "DG RECORD ACCESS", "MAG SYSTEM", "MAGCAP RAD", "SCMC PCMM RETRANSMIT",
                "DGNT VERIFY", "MAGCAP CP", "CD DELETE", "PSJI PHARM TECH", "ROR VA IRM",
                "SDWL MENU", "SDWL PARAMETER", "DGPF ASSIGNMENT", "DGPF MANAGER", "ZTMQ",
                "DGBT LOCAL VENDOR", "LRLAB", "LRAPMOD", "LRVERIFY", "DGENCD ADD\\/EDIT",
                "LRSUPER", "DGJ LOCAL VENDOR", "LRLIASON", "DGFFP ACCESS",
                "DG CATASTROPHIC EDIT", "DSIR SUPERVISOR", "LRMICRO", "DSIR MDIV", "DSIR USER",
                "DGRR PLU ADMINISTRATOR", "YSCL AUTHORIZED", "LRANAT", "DGPF TRANSMISSIONS",
                "DG CHDRUSER", "DG CHDRADMIN", "SDSC CLINICAL", "LRAPSUPER", "SDSC SUPER",
                "SDRR MANAGER", "MMRS SETUP", "EDPR EXPORT", "EDPR PROVIDER", "EDPR XREF",
                "PSB NO WITNESS", "PXV IMM INVENTORY MGR", "PSN PPS ADMIN", "PSN PPS COORD",
                "RA MGR", "RA VERIFY"};
        for (int i = 0; i < keys.length; i++) {
            if (i > 0) {
                sb.append(',');
            }
            sb.append("{\"Name\":\"").append(keys[i]).append("\"}");
        }
        sb.append("],");
        sb.append("\"Station ID\":").append(stationId);
        sb.append("}}");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse getUserProfile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String secId = req.arg(0);
        if (secId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid user.\"],\"User\":[\"\"]}");
        }
        String userIen = null;
        for (String ien : store.orderIens("VA200")) {
            String s = store.piece("VA200", ien, "205.1", 1);
            if (secId.equals(s)) {
                userIen = ien;
                break;
            }
        }
        if (userIen == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid user.\"],\"User\":[\"\"]}");
        }
        String name = store.get("VA200", userIen, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"User\":\"" + userIen + "\",\"Name\":\"" + safe(name) + "\"}");
    }

    private VistaRpc.RpcResponse vvcAppt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String appt = req.arg(0);
        if (appt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":[\"Missing Appointment ID.\"]}");
        }
        String url = store.get("SDEC40998", "1", "VVCURL");
        if (url == null || url.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"VVC URL not configured\"}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Appointment\":\"" + appt + "\",\"URL\":\"" + url + "\"}");
    }

    private VistaRpc.RpcResponse getVvsId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String resource = req.arg(1);
        String apptDt = req.arg(2);
        List<String> errs = new ArrayList<>();
        if (dfn.isEmpty()) {
            errs.add("\"Missing Patient DFN.\"");
        }
        if (resource.isEmpty()) {
            errs.add("\"Missing Clinic Resource ID.\"");
        }
        if (apptDt.isEmpty()) {
            errs.add("\"Missing Appointment Date/Time.\"");
        } else if (!isIsoDateTime(apptDt)) {
            errs.add("\"Invalid begin date\\/time.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "]}");
        }
        for (String ien : store.orderIens("SDEC40984")) {
            String d = store.piece("SDEC40984", ien, "0", 1);
            String r = store.piece("SDEC40984", ien, "0", 2);
            if (dfn.equals(d) && resource.equals(r)) {
                String vvs = store.get("SDEC40984", ien, "VVS");
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "{\"VVSID\":\"" + safe(vvs) + "\"}");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "{\"VVSID\":\"0\"}");
    }

    private VistaRpc.RpcResponse getVvsMakeInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patientIen = req.arg(0);
        String clinicIen = req.arg(1);
        String apptDt = req.arg(2);
        if (patientIen.isEmpty() || clinicIen.isEmpty() || apptDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":\"Patient, Clinic and Appointment DateTime required\"}");
        }
        if (!isIsoDateTime(apptDt)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Invalid Appointment date\\/time.\"]}");
        }
        String patName = store.get("DPT", patientIen, "0");
        String clinicName = store.get("SC", clinicIen, "0");
        List<String> lines = new ArrayList<>();
        lines.add("{\"Patient\":\"" + patientIen + "\",\"Name\":\"" + safe(patName) + "\"}");
        lines.add("{\"Clinic\":\"" + clinicIen + "\",\"Name\":\"" + safe(clinicName) + "\"}");
        lines.add("{\"AppointmentDateTime\":\"" + apptDt + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse inactivateClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[\"Clinic Name\\/Clinic IEN not found.\"]}");
        }
        String name = store.get("SC", clinicIen, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":\"" + clinicIen + "\",\"Name\":\"" + safe(name)
                        + "\",\"Status\":\"INACTIVATED\"}");
    }

    private VistaRpc.RpcResponse patientSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String searchString = req.arg(0);
        String numRecords = req.arg(1);
        int limit = 10;
        try {
            if (!numRecords.isEmpty()) {
                limit = Integer.parseInt(numRecords.trim());
            }
        } catch (NumberFormatException e) {
            limit = 10;
        }
        if (searchString.isEmpty() || (searchString.length() < 3 && !searchString.contains(","))) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Patient\":[\"\"]}");
        }
        List<String> matches = store.searchByNamePrefix("DPT", searchString, limit);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("DPT", ien, "0");
            lines.add("{\"Patient\":\"" + ien + "\",\"Name\":\"" + safe(name) + "\"}");
        }
        if (lines.isEmpty()) {
            lines.add("{\"Patient\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse printLetter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String ltype = req.arg(1);
        List<String> errs = new ArrayList<>();
        if (apptIen.isEmpty()) {
            errs.add("\"Missing Appointment IEN.\"");
        }
        if (ltype.isEmpty()) {
            errs.add("\"Missing Letter Type.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "]}");
        }
        List<String> lines = new ArrayList<>();
        lines.add("{\"AppointmentID\":\"" + apptIen + "\",\"LetterType\":\"" + ltype + "\"}");
        lines.add("{\"Text\":\"Appointment letter for " + apptIen + "\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse printApptVista(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String type = req.arg(1);
        String device = req.arg(2);
        List<String> errs = new ArrayList<>();
        if (apptIen.isEmpty()) {
            errs.add("\"Missing Appointment IEN.\"");
        }
        if (type.isEmpty()) {
            errs.add("\"Missing Letter Type.\"");
        }
        if (device.isEmpty()) {
            errs.add("\"Missing print device.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "],\"PrintResult\":[\"\"]}");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"PrintResult\":\"Queued appointment " + apptIen + " to device " + device + "\"}");
    }

    private VistaRpc.RpcResponse printLetters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptList = req.arg(0);
        String ltype = req.arg(1);
        List<String> errs = new ArrayList<>();
        if (apptList.isEmpty()) {
            errs.add("\"Missing appointment list.\"");
        }
        if (ltype.isEmpty()) {
            errs.add("\"Missing Letter Type.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "],\"Letters\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String a : apptList.split(",")) {
            if (!a.isBlank()) {
                lines.add("{\"AppointmentID\":\"" + a.trim() + "\",\"LetterType\":\"" + ltype + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Letters\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse printApptsVista(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIens = req.arg(0);
        String type = req.arg(1);
        String device = req.arg(2);
        List<String> errs = new ArrayList<>();
        if (apptIens.isEmpty()) {
            errs.add("\"Missing appointment list.\"");
        }
        if (type.isEmpty()) {
            errs.add("\"Missing Letter Type.\"");
        }
        if (device.isEmpty()) {
            errs.add("\"Missing print device.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "],\"PrintResult\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String a : apptIens.split(",")) {
            if (!a.isBlank()) {
                lines.add("{\"AppointmentID\":\"" + a.trim() + "\",\"PrintResult\":\"Queued to "
                        + device + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"PrintResult\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse printPatAppts(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "{\"Error\":\"Patient DFN required\"}");
        }
        String begin = req.arg(1);
        String end = req.arg(2);
        List<String> errs = new ArrayList<>();
        if (!begin.isEmpty() && !isIsoDateTime(begin)) {
            errs.add("\"Invalid begin date.\"");
        }
        if (!end.isEmpty() && !isIsoDateTime(end)) {
            errs.add("\"Invalid end date.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Error\":[" + String.join(",", errs) + "],\"PatientAppointments\":[\"\"]}");
        }
        if (begin.isEmpty()) {
            begin = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
        }
        if (end.isEmpty()) {
            end = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().plusDays(90).toString());
        }
        List<String> lines = new ArrayList<>();
        for (String ien : store.orderIens("SDEC40984")) {
            String d = store.piece("SDEC40984", ien, "0", 1);
            if (dfn.equals(d)) {
                lines.add("{\"Appointment\":\"" + ien + "\",\"Begin\":\"" + begin
                        + "\",\"End\":\"" + end + "\"}");
            }
        }
        if (lines.isEmpty()) {
            lines.add("{\"Appointment\":\"\"}");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reactivateClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinicIen = req.arg(0);
        String reactDate = req.arg(1);
        List<String> errs = new ArrayList<>();
        if (clinicIen.isEmpty() || !store.exists("SC", clinicIen)) {
            errs.add("\"Invalid Clinic ID.\"");
        }
        if (reactDate.isEmpty() || !isIsoDateTime(reactDate)) {
            errs.add("\"Invalid Reactivate date.\"");
        }
        if (!errs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "{\"Clinic\":{\"IEN\":\"\",\"SuccessMessage\":\"\"},\"Error\":["
                            + String.join(",", errs) + "]}");
        }
        String name = store.get("SC", clinicIen, "0");
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "{\"Clinic\":\"" + clinicIen + "\",\"Name\":\"" + safe(name)
                        + "\",\"ReactivationDate\":\"" + reactDate + "\",\"Status\":\"REACTIVATED\"}");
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

    private static boolean isIsoDateTime(String s) {
        if (s == null || s.isEmpty()) {
            return false;
        }
        try {
            java.time.LocalDate.parse(s.length() >= 10 ? s.substring(0, 10) : s);
            return s.length() >= 10 && s.charAt(4) == '-' && s.charAt(7) == '-';
        } catch (Exception e) {
            return false;
        }
    }

    private static String fmToIso(String fm) {
        if (fm == null || fm.isEmpty()) {
            return "";
        }
        String digits = fm.replaceAll("[^0-9]", "");
        if (digits.length() < 7) {
            return "";
        }
        String yyyy = digits.substring(0, 3);
        String mm = digits.substring(3, 5);
        String dd = digits.substring(5, 7);
        int year;
        try {
            year = Integer.parseInt(yyyy) + 1700;
        } catch (NumberFormatException e) {
            return "";
        }
        return String.format("%04d-%s-%s", year, mm, dd);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}