package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * SD (SCHEDULING) package RPC service - ^DIC(9.4) IEN 16.
 * Translates the SDES / SDES2 scheduling RPC entrypoints.
 */
public final class SD16S11RpcService implements VistaRpcService {

    private static final String PKG = "SD";

    @Override
    public String packagePrefix() {
        return PKG;
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDES READ CLINIC GROUP",
                "SDES READ PRIV USERS",
                "SDES SEARCH CLINIC",
                "SDES SEARCH CLINIC ATTRIBUTES",
                "SDES SEARCH CLINIC GRP",
                "SDES SEARCH PRIVILEGED USER",
                "SDES SEARCH RECALL CLINICS",
                "SDES SEARCH RECALL PROVIDERS",
                "SDES SEARCH VVS PROVIDERS JSON",
                "SDES SPACEBAR VVS PRO",
                "SDES UNDO CHECKOUT",
                "SDES2 ADDEDIT CLINIC GRP",
                "SDES2 CHECK CLIN AVAIL DEFINED",
                "SDES2 CHECKIN",
                "SDES2 CLONE CLINIC SLOTS",
                "SDES2 DISPOSITION APPT REQ",
                "SDES2 DISPOSITION RECALL REQ",
                "SDES2 GET APPT BY APPT IEN",
                "SDES2 GET APPT REQ BY DFN",
                "SDES2 GET APPT REQ BY IEN",
                "SDES2 GET APPT REQ BY TYP VET",
                "SDES2 GET APPT REQ LIST BY DFN",
                "SDES2 GET APPT TYPES BY DFN",
                "SDES2 GET APPTS BY APPT IENS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDES READ CLINIC GROUP" -> readClinicGroup(req, store);
            case "SDES READ PRIV USERS" -> readPrivUsers(req, store);
            case "SDES SEARCH CLINIC" -> searchClinic(req, store);
            case "SDES SEARCH CLINIC ATTRIBUTES" -> searchClinicAttributes(req, store);
            case "SDES SEARCH CLINIC GRP" -> searchClinicGrp(req, store);
            case "SDES SEARCH PRIVILEGED USER" -> searchPrivilegedUser(req, store);
            case "SDES SEARCH RECALL CLINICS" -> searchRecallClinics(req, store);
            case "SDES SEARCH RECALL PROVIDERS" -> searchRecallProviders(req, store);
            case "SDES SEARCH VVS PROVIDERS JSON" -> searchVvsProviders(req, store);
            case "SDES SPACEBAR VVS PRO" -> spacebarVvsPro(req, store);
            case "SDES UNDO CHECKOUT" -> undoCheckout(req, store);
            case "SDES2 ADDEDIT CLINIC GRP" -> addEditClinicGrp(req, store);
            case "SDES2 CHECK CLIN AVAIL DEFINED" -> checkClinAvailDefined(req, store);
            case "SDES2 CHECKIN" -> checkin(req, store);
            case "SDES2 CLONE CLINIC SLOTS" -> cloneClinicSlots(req, store);
            case "SDES2 DISPOSITION APPT REQ" -> dispositionApptReq(req, store);
            case "SDES2 DISPOSITION RECALL REQ" -> dispositionRecallReq(req, store);
            case "SDES2 GET APPT BY APPT IEN" -> getApptByApptIen(req, store);
            case "SDES2 GET APPT REQ BY DFN" -> getApptReqByDfn(req, store);
            case "SDES2 GET APPT REQ BY IEN" -> getApptReqByIen(req, store);
            case "SDES2 GET APPT REQ BY TYP VET" -> getApptReqByTypVet(req, store);
            case "SDES2 GET APPT REQ LIST BY DFN" -> getApptReqListByDfn(req, store);
            case "SDES2 GET APPT TYPES BY DFN" -> getApptTypesByDfn(req, store);
            case "SDES2 GET APPTS BY APPT IENS" -> getApptsByApptIens(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ------------------------------------------------------------------
    // SDES READ CLINIC GROUP  (RTNRG^SDESRTNRG)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse readClinicGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String rgi = req.arg(0);
        if (rgi.isEmpty() || !isNumeric(rgi) || !store.exists("SD409832", rgi)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid Clinic\\/Resource Group IEN.\"]}");
        }
        String inact = store.get("SD409832", rgi, ".02");
        String name = store.get("SD409832", rgi, ".01");
        String resources = store.get("SD409832", rgi, "1");
        String line = rgi + "^" + VistaGlobalStore.formatFmDate(inact) + "^" + name + "^" + resources;
        return VistaRpc.RpcResponse.single(rpc, line);
    }

    // ------------------------------------------------------------------
    // SDES READ PRIV USERS  (RTNAUSR^SDES -> RTNALLUSR^SDESLOC)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse readPrivUsers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String locIen = req.arg(0);
        if (locIen.isEmpty() || !isNumeric(locIen) || !store.exists("SC", locIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid Clinic ID.\"],\"Privileged User\":[{\"IEN\":\"\",\"Name\":\"\"}]}");
        }
        List<String> lines = new ArrayList<>();
        String priv = store.get("SC", locIen, "1918");
        if (priv != null && !priv.isEmpty()) {
            for (String p : priv.split("\\^")) {
                if (!p.isEmpty()) {
                    lines.add(p);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH CLINIC  (CLINICRSCSEARCH^SDES -> CLINICRSC^SDES01C)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "{\"Error\":[\"Search string cannot be null.\"]}");
        }
        List<String> matches = store.searchByNamePrefix("SC", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("SC", ien, ".01");
            lines.add(ien + "^" + name);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH CLINIC ATTRIBUTES  (SEARCHCLIN^SDESCLNSEARCH)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchClinicAttributes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        String station = req.arg(1);
        if (search.length() < 3 || search.length() > 30) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Clinic\":[\"\"],\"Error\":[\"Search string must be 3 through 30 characters.\"]}");
        }
        List<String> matches = store.searchByNamePrefix("SC", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("SC", ien, ".01");
            String pfName = store.get("SC", ien, "1918.1");
            String provIen = store.get("SC", ien, "1918.2");
            String stopCode = store.get("SC", ien, "1918.3");
            String status = store.get("SC", ien, "1918.4");
            String line = ien + "^" + name + "^" + pfName + "^" + provIen + "^" + stopCode
                    + "^" + status + "^" + station;
            lines.add(line);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH CLINIC GRP  (CLGRPLK^SDES2 -> CLGRPLK^SDESCLNGRP)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchClinicGrp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "{\"Error\":[\"Search string cannot be null.\"]}");
        }
        List<String> matches = store.searchByNamePrefix("SD409832", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("SD409832", ien, ".01");
            lines.add(ien + "^" + name);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH PRIVILEGED USER  (SEARCHPRIVUSER^SDES2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchPrivilegedUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.length() < 3 || search.length() > 35) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Search string must be between 3 and 35 characters.\"],\"NewPerson\":[\"\"]}");
        }
        List<String> matches = store.searchByNamePrefix("VA200", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("VA200", ien, ".01");
            String secId = store.get("VA200", ien, "205.1");
            lines.add(ien + "^" + name + "^" + secId);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH RECALL CLINICS  (CLINICSEARCH^SDESSEARCHRCLN)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchRecallClinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "{\"Error\":[\"Search string cannot be null.\"]}");
        }
        if (search.length() < 3 || search.length() > 35) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Search string must be between 3 and 35 characters.\"]}");
        }
        List<String> matches = store.searchByNamePrefix("SC", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("SC", ien, ".01");
            String recall = store.get("SC", ien, "1918.5");
            if (recall != null && !recall.isEmpty()) {
                lines.add(ien + "^" + name);
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH RECALL PROVIDERS  (SEARCHRECALLPROV^SDESRECPROVSRCH)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchRecallProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.length() < 3 || search.length() > 35) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Search string must be between 3 and 35 characters.\"],\"Provider\":[\"\"]}");
        }
        List<String> matches = store.searchByNamePrefix("VA200", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("VA200", ien, ".01");
            String phone = store.get("VA200", ien, ".132");
            String email = store.get("VA200", ien, ".151");
            String title = store.get("VA200", ien, "8");
            lines.add(name + "^" + ien + "^" + phone + "^" + email + "^" + title);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SEARCH VVS PROVIDERS JSON  (JSONPRVLIST^SDESPRVSRCHJSON)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse searchVvsProviders(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String search = req.arg(0);
        if (search.length() < 2) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Search String length is less than 2 characters.\"]}");
        }
        List<String> matches = store.searchByNamePrefix("VA200", search, 50);
        List<String> lines = new ArrayList<>();
        for (String ien : matches) {
            String name = store.get("VA200", ien, ".01");
            String phone = store.get("VA200", ien, ".132");
            String email = store.get("VA200", ien, ".151");
            String title = store.get("VA200", ien, "8");
            String provClass = store.get("VA200", ien, "53.5");
            lines.add(name + "^" + ien + "^" + phone + "^" + email + "^" + title + "^" + provClass);
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES SPACEBAR VVS PRO  (GETSPACEBARPRO^SDESVVS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse spacebarVvsPro(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String duz = req.duz();
        String proIen = "";
        if (duz != null && !duz.isEmpty()) {
            String p = store.get("XTV898951", duz, "SDECPROIEN");
            if (p != null) {
                proIen = p;
            }
        }
        String name = "";
        String phone = "";
        String email = "";
        String title = "";
        String provClass = "";
        if (!proIen.isEmpty() && store.exists("VA200", proIen)) {
            name = nz(store.get("VA200", proIen, ".01"));
            phone = nz(store.get("VA200", proIen, ".132"));
            email = nz(store.get("VA200", proIen, ".151"));
            title = nz(store.get("VA200", proIen, "8"));
            provClass = nz(store.get("VA200", proIen, "53.5"));
        }
        String obj = "{\"VVSProvider\":{"
                + "\"ProviderCell\":\"" + esc(phone) + "\","
                + "\"ProviderClass\":\"" + esc(provClass) + "\","
                + "\"ProviderEmail\":\"" + esc(email) + "\","
                + "\"ProviderIEN\":\"" + esc(proIen) + "\","
                + "\"ProviderName\":\"" + esc(name) + "\","
                + "\"ProviderTitle\":\"" + esc(title) + "\"}}";
        return VistaRpc.RpcResponse.single(rpc, obj);
    }

    // ------------------------------------------------------------------
    // SDES UNDO CHECKOUT  (UNDOCHECKOUT^SDESUNDOCHECKOUT)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse undoCheckout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String apptIen = req.arg(0);
        if (apptIen.isEmpty() || !isNumeric(apptIen) || !store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Appointment is not checked out. Cannot undo checkout.\"]}");
        }
        String startTime = store.get("SD40984", apptIen, ".01");
        String dfn = store.get("SD40984", apptIen, ".05");
        String resourceIen = store.get("SD40984", apptIen, ".07");
        String clinicIen = store.get("SD409831", resourceIen, ".04");
        String ack = "{\"UndoCheckOut\":{\"1\":\"Undo Check Out Completed.\","
                + "\"AppointmentIEN\":\"" + esc(apptIen) + "\","
                + "\"DFN\":\"" + esc(nz(dfn)) + "\","
                + "\"StartTime\":\"" + esc(nz(VistaGlobalStore.formatFmDate(startTime))) + "\","
                + "\"ClinicIEN\":\"" + esc(nz(clinicIen)) + "\"}}";
        return VistaRpc.RpcResponse.single(rpc, ack);
    }

    // ------------------------------------------------------------------
    // SDES2 ADDEDIT CLINIC GRP  (RGADDEDIT^SDES2ADDRG)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse addEditClinicGrp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"RSGroup\":[\"\"],\"Status\":\"\"}");
        }
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Missing input.\"],\"RSGroup\":[\"\"],\"Status\":\"\"}");
        }
        String rgIen = VistaGlobalStore.pieceOf(input, "^", 1);
        String rgName = VistaGlobalStore.pieceOf(input, "^", 2);
        if (rgName.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Resource Group Name required.\"],\"RSGroup\":[\"\"],\"Status\":\"\"}");
        }
        String ack = "{\"RSGroup\":{\"1\":{\"IEN\":\"" + esc(rgIen) + "\",\"Name\":\"" + esc(rgName) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, ack);
    }

    // ------------------------------------------------------------------
    // SDES2 CHECK CLIN AVAIL DEFINED  (CHECKAVAIL^SDES2CHKCAVAIL)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse checkClinAvailDefined(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"ClinicAvailabilityDefined\":\"\",\"Error\":[\"" + ctxErr + "\"]}");
        }
        String clinicIen = VistaGlobalStore.pieceOf(param, "^", 1);
        if (clinicIen.isEmpty() || !isNumeric(clinicIen) || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"ClinicAvailabilityDefined\":\"\",\"Error\":[\"Invalid Clinic IEN.\"]}");
        }
        String avail = store.get("SC", clinicIen, "1918.6");
        int flag = (avail != null && !avail.isEmpty()) ? 1 : 0;
        return VistaRpc.RpcResponse.single(rpc, "{\"ClinicAvailabilityDefined\":" + flag + "}");
    }

    // ------------------------------------------------------------------
    // SDES2 CHECKIN  (CHECKIN^SDES2CHECKIN)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse checkin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Checkin\":[\"\"],\"Error\":[\"" + ctxErr + "\"]}");
        }
        String apptIen = VistaGlobalStore.pieceOf(param, "^", 1);
        String checkinDt = VistaGlobalStore.pieceOf(param, "^", 2);
        if (apptIen.isEmpty() || !isNumeric(apptIen) || !store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Checkin\":[\"\"],\"Error\":[\"Invalid Appointment IEN.\"]}");
        }
        if (checkinDt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Checkin\":[\"\"],\"Error\":[\"Check-in date/time required.\"]}");
        }
        String ack = "{\"Checkin\":{\"1\":\"Checked In.\",\"AppointmentIEN\":\"" + esc(apptIen)
                + "\",\"CheckinDateTime\":\"" + esc(checkinDt) + "\"}}";
        return VistaRpc.RpcResponse.single(rpc, ack);
    }

    // ------------------------------------------------------------------
    // SDES2 CLONE CLINIC SLOTS  (CLONECLINICSLOTS^SDES2CLONESLOTS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse cloneClinicSlots(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String clinic = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"cloneClinicSlots\":[\"\"]}");
        }
        String clinicIen = VistaGlobalStore.pieceOf(clinic, "^", 1);
        if (clinicIen.isEmpty() || !isNumeric(clinicIen) || !store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid Clinic IEN.\"],\"cloneClinicSlots\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        String slots = store.get("SC", clinicIen, "1918.7");
        if (slots != null && !slots.isEmpty()) {
            for (String s : slots.split("\\^")) {
                if (!s.isEmpty()) {
                    lines.add(s);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES2 DISPOSITION APPT REQ  (DISPOSITION^SDES2ARCLOSE)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dispositionApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"ApptReqDisposition\":[\"\"],\"Error\":[\"" + ctxErr + "\"]}");
        }
        String arIen = VistaGlobalStore.pieceOf(input, "^", 1);
        String disp = VistaGlobalStore.pieceOf(input, "^", 2);
        String dispDt = VistaGlobalStore.pieceOf(input, "^", 3);
        String pcmt = VistaGlobalStore.pieceOf(input, "^", 4);
        if (arIen.isEmpty() || !isNumeric(arIen) || !store.exists("SD40985", arIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"ApptReqDisposition\":[\"\"],\"Error\":[\"Invalid Appointment Request IEN.\"]}");
        }
        if (disp.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"ApptReqDisposition\":[\"\"],\"Error\":[\"Disposition required.\"]}");
        }
        String ack = "{\"ApptReqDisposition\":{\"1\":{\"IEN\":\"" + esc(arIen) + "\",\"Disposition\":\""
                + esc(disp) + "\",\"DispositionDate\":\"" + esc(dispDt) + "\",\"Comment\":\"" + esc(pcmt) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, ack);
    }

    // ------------------------------------------------------------------
    // SDES2 DISPOSITION RECALL REQ  (DISPRECALL^SDES2DISPRECALL)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dispositionRecallReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"PtCSchReqDisposition\":[\"\"]}");
        }
        String recallIen = VistaGlobalStore.pieceOf(input, "^", 1);
        if (recallIen.isEmpty() || !isNumeric(recallIen) || !store.exists("SD4035", recallIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid Recall IEN.\"],\"PtCSchReqDisposition\":[\"\"]}");
        }
        String ack = "{\"PtCSchReqDisposition\":{\"IEN\":\"" + esc(recallIen) + "\"}}";
        return VistaRpc.RpcResponse.single(rpc, ack);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT BY APPT IEN  (BYAPPTIEN^SDES2GETAPPTRPCS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptByApptIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Error\":[\"" + ctxErr + "\"]}");
        }
        String apptIen = VistaGlobalStore.pieceOf(param, "^", 1);
        if (apptIen.isEmpty() || !isNumeric(apptIen) || !store.exists("SD40984", apptIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Error\":[\"Invalid Appointment IEN.\"]}");
        }
        String startTime = store.get("SD40984", apptIen, ".01");
        String dfn = store.get("SD40984", apptIen, ".05");
        String resourceIen = store.get("SD40984", apptIen, ".07");
        String clinicIen = store.get("SD409831", resourceIen, ".04");
        String obj = "{\"Appointment\":{\"1\":{\"IEN\":\"" + esc(apptIen) + "\",\"StartTime\":\""
                + esc(nz(VistaGlobalStore.formatFmDate(startTime))) + "\",\"DFN\":\"" + esc(nz(dfn))
                + "\",\"ClinicIEN\":\"" + esc(nz(clinicIen)) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, obj);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT REQ BY DFN  (GETREQSBYDFN^SDES2GETAPPTREQ)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"Request\":[\"\"]}");
        }
        String dfn = VistaGlobalStore.pieceOf(input, "^", 1);
        if (dfn.isEmpty() || !isNumeric(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid patient DFN.\"],\"Request\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String reqIen : store.orderIens("SD40985")) {
            String reqDfn = store.get("SD40985", reqIen, ".02");
            if (dfn.equals(reqDfn)) {
                String status = store.get("SD40985", reqIen, "23");
                if (!"C".equals(status)) {
                    lines.add(reqIen);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT REQ BY IEN  (GETREQBYREQIEN^SDES2GETAPPTREQ)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByIen(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"Request\":[\"\"]}");
        }
        String reqIen = VistaGlobalStore.pieceOf(input, "^", 1);
        if (reqIen.isEmpty() || !isNumeric(reqIen) || !store.exists("SD40985", reqIen)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid request IEN.\"],\"Request\":[\"\"]}");
        }
        String dfn = store.get("SD40985", reqIen, ".02");
        String status = store.get("SD40985", reqIen, "23");
        String obj = "{\"Request\":{\"1\":{\"IEN\":\"" + esc(reqIen) + "\",\"DFN\":\"" + esc(nz(dfn))
                + "\",\"Status\":\"" + esc(nz(status)) + "\"}}}";
        return VistaRpc.RpcResponse.single(rpc, obj);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT REQ BY TYP VET  (GETREQBYTYPEVET^SDES2GETAPPTREQ)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqByTypVet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"Request\":[\"\"]}");
        }
        String maxStr = VistaGlobalStore.pieceOf(input, "^", 1);
        int maxReqs = 400;
        if (!maxStr.isEmpty()) {
            try {
                maxReqs = Integer.parseInt(maxStr.trim());
            } catch (NumberFormatException e) {
                return VistaRpc.RpcResponse.single(rpc,
                        "{\"Error\":[\"Max records must be a 1 to 4 digit number\"],\"Request\":[\"\"]}");
            }
        }
        if (maxReqs < 1 || maxReqs > 1000) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Max records must be less than 1001\"],\"Request\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String reqIen : store.orderIens("SD40985")) {
            if (count >= maxReqs) {
                break;
            }
            String type = store.get("SD40985", reqIen, "TYPE");
            if ("VETERAN".equals(type)) {
                count++;
                lines.add(reqIen);
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT REQ LIST BY DFN  (GETREQLISTBYDFN^SDES2GETREQS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptReqListByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String input = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"" + ctxErr + "\"],\"Request\":[\"\"]}");
        }
        String dfn = VistaGlobalStore.pieceOf(input, "^", 1);
        if (dfn.isEmpty() || !isNumeric(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Error\":[\"Invalid patient DFN.\"],\"Request\":[\"\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String reqIen : store.orderIens("SD40985")) {
            String reqDfn = store.get("SD40985", reqIen, ".02");
            if (dfn.equals(reqDfn)) {
                String status = store.get("SD40985", reqIen, "23");
                if (!"C".equals(status)) {
                    lines.add("APPTREQ^" + reqIen);
                }
            }
        }
        for (String recallIen : store.orderIens("SD4035")) {
            String recallDfn = store.get("SD4035", recallIen, ".01");
            if (dfn.equals(recallDfn)) {
                lines.add("RECALL^" + recallIen);
            }
        }
        for (String consultIen : store.orderIens("GMR1208")) {
            String consultDfn = store.get("GMR1208", consultIen, ".02");
            if (dfn.equals(consultDfn)) {
                String cprsStatus = store.get("GMR1208", consultIen, "8");
                String ifcRole = store.get("GMR1208", consultIen, ".125");
                if (("PENDING".equals(cprsStatus) || "ACTIVE".equals(cprsStatus))
                        && !"PLACER".equals(ifcRole)) {
                    lines.add("CONSULT^" + consultIen);
                }
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPT TYPES BY DFN  (GETAPTYDFN^SDES2APPTYPES)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptTypesByDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"AppointmentTypes\":[\"\"],\"Error\":[\"" + ctxErr + "\"]}");
        }
        String dfn = VistaGlobalStore.pieceOf(param, "^", 1);
        if (dfn.isEmpty() || !isNumeric(dfn) || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"AppointmentTypes\":[\"\"],\"Error\":[\"Invalid patient DFN.\"]}");
        }
        List<String> lines = new ArrayList<>();
        for (String typeIen : store.orderIens("SD4091")) {
            String active = store.get("SD4091", typeIen, ".02");
            if (active == null || active.isEmpty() || "1".equals(active)) {
                String name = store.get("SD4091", typeIen, ".01");
                lines.add(typeIen + "^" + name);
            }
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // SDES2 GET APPTS BY APPT IENS  (APPTSBYIENLIST^SDES2GETAPPTRPCS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getApptsByApptIens(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String context = req.arg(0);
        String param = req.arg(1);
        String ctxErr = validateContext(context);
        if (ctxErr != null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Error\":[\"" + ctxErr + "\"]}");
        }
        if (param.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "{\"Appointment\":[\"\"],\"Error\":[\"Appointment IEN list required.\"]}");
        }
        List<String> lines = new ArrayList<>();
        int recCnt = 0;
        for (String apptIen : param.split("\\^")) {
            if (apptIen.isEmpty()) {
                continue;
            }
            recCnt++;
            if (recCnt > 50) {
                return VistaRpc.RpcResponse.single(rpc,
                        "{\"Appointment\":[\"\"],\"Error\":[\"Too many records (max 50).\"]}");
            }
            if (!isNumeric(apptIen) || !store.exists("SD40984", apptIen)) {
                lines.add(apptIen + "^ERROR^Appointment not found");
                continue;
            }
            String startTime = store.get("SD40984", apptIen, ".01");
            String dfn = store.get("SD40984", apptIen, ".05");
            String resourceIen = store.get("SD40984", apptIen, ".07");
            String clinicIen = store.get("SD409831", resourceIen, ".04");
            lines.add(apptIen + "^" + nz(VistaGlobalStore.formatFmDate(startTime)) + "^"
                    + nz(dfn) + "^" + nz(clinicIen));
        }
        if (lines.isEmpty()) {
            lines.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------

    /**
     * Validate the SDCONTEXT array. Returns null if valid, otherwise the
     * MUMPS error message text (without JSON escaping).
     * VALCONTEXT^SDES2VALCONTEXT requires ACHERON AUDIT ID first.
     */
    private static String validateContext(String context) {
        if (context == null || context.isEmpty()) {
            return "Missing ACHERON AUDIT ID.";
        }
        String auditId = VistaGlobalStore.pieceOf(context, "^", 1);
        if (auditId.isEmpty()) {
            return "Missing ACHERON AUDIT ID.";
        }
        return null;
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

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(s.length() + 8);
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            switch (c) {
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }
}