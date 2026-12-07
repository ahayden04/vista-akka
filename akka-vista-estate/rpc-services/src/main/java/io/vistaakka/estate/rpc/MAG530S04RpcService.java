package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S04RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MAG";
    }

    @Override
    public int packageIen() {
        return 530;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "MAG TELER UPDATES",
                "MAG UTIL LSTOFLJB",
                "MAG3 DICOM CAPTURE GE LIST",
                "MAG3 DICOM CAPTURE SOP CLASS",
                "MAG3 LOGACTION",
                "MAG3 TELEREADER CONSULT LIST",
                "MAG3 TELEREADER CPT CODELOOKUP",
                "MAG3 TELEREADER DHPS LIST",
                "MAG3 TELEREADER DICOM SER NUM",
                "MAG3 TELEREADER DICOM UID",
                "MAG3 TELEREADER READER LIST",
                "MAG3 TELEREADER TIU TITLES LST",
                "MAG3 TIU LONG LIST OF TITLES",
                "MAG3 TIU MODIFY NOTE",
                "MAG3 TR THIN CLIENT ALLOWED",
                "MAG4 CP CONSULT TO TIUDA",
                "MAG4 CP GET REQUESTS",
                "MAG4 CP GET VISITS",
                "MAG4 CT PRESETS GET",
                "MAG4 DATA FROM IMPORT QUEUE",
                "MAG4 FILTER DETAILS",
                "MAG4 FILTER GET LIST",
                "MAG4 GET SUPPORTED EXTENSIONS",
                "MAG4 IMAGE LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG TELER UPDATES" -> telerUpdates(req, store);
            case "MAG UTIL LSTOFLJB" -> listOfflinePlatters(req, store);
            case "MAG3 DICOM CAPTURE GE LIST" -> dicomGeList(req, store);
            case "MAG3 DICOM CAPTURE SOP CLASS" -> dicomSopClass(req, store);
            case "MAG3 LOGACTION" -> logAction(req, store);
            case "MAG3 TELEREADER CONSULT LIST" -> consultList(req, store);
            case "MAG3 TELEREADER CPT CODELOOKUP" -> cptCodeLookup(req, store);
            case "MAG3 TELEREADER DHPS LIST" -> dhpsList(req, store);
            case "MAG3 TELEREADER DICOM SER NUM" -> dicomSerNum(req, store);
            case "MAG3 TELEREADER DICOM UID" -> dicomUid(req, store);
            case "MAG3 TELEREADER READER LIST" -> readerList(req, store);
            case "MAG3 TELEREADER TIU TITLES LST" -> tiuTitlesList(req, store);
            case "MAG3 TIU LONG LIST OF TITLES" -> tiuLongList(req, store);
            case "MAG3 TIU MODIFY NOTE" -> tiuModifyNote(req, store);
            case "MAG3 TR THIN CLIENT ALLOWED" -> thinClientAllowed(req, store);
            case "MAG4 CP CONSULT TO TIUDA" -> cpConsultToTiuda(req, store);
            case "MAG4 CP GET REQUESTS" -> cpGetRequests(req, store);
            case "MAG4 CP GET VISITS" -> cpGetVisits(req, store);
            case "MAG4 CT PRESETS GET" -> ctPresetsGet(req, store);
            case "MAG4 DATA FROM IMPORT QUEUE" -> dataFromImportQueue(req, store);
            case "MAG4 FILTER DETAILS" -> filterDetails(req, store);
            case "MAG4 FILTER GET LIST" -> filterGetList(req, store);
            case "MAG4 GET SUPPORTED EXTENSIONS" -> supportedExtensions(req, store);
            case "MAG4 IMAGE LIST" -> imageList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse telerUpdates(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: LIST^DIC("123",,FLDS,,MAX,FROM,,"ASTATUS",.SCRN,,"OUT","ERR")
        // File 123 = MAG(2005) - Imaging Workstation
        // FLDS="IXI;.06;.07I;1I" -> IEN, .06, .07, 1
        // SCRN: $P($G(^(12)),U,5)="F"
        // Output header: "0^0^0^<lastActDT>^^<more>"
        // Live: "0^0^0^3260906.02591^^0"
        String from = req.arg(0);
        String srvcs = req.arg(1);
        int max = parseInt(req.arg(2), 1000);
        if (max > 1000) {
            max = 1000;
        }
        String lastActDt = "";
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (cnt >= max) {
                break;
            }
            String node12 = store.get("MAG2005", ien, "12");
            String status = VistaGlobalStore.pieceOf(node12, "^", 5);
            if (!"F".equals(status)) {
                continue;
            }
            String actdt = store.piece("MAG2005", ien, "0", 1);
            if (actdt != null && !actdt.isEmpty()) {
                lastActDt = actdt;
            }
            cnt++;
        }
        String header = "0^0^0^" + safe(lastActDt) + "^^0";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(header));
    }

    private VistaRpc.RpcResponse listOfflinePlatters(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int cnt = 1;
        for (String plat : store.orderIens("MAG2005")) {
            lines.add(plat);
            cnt++;
        }
        if (cnt == 1) {
            lines.add(0, "0");
        } else {
            lines.add(0, String.valueOf(cnt - 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dicomGeList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sop = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("0^Error");
        lines.add("MODULE^ELEMENT^ELEMENT NAME^VALUE MULTIPLICITY^VALUE REPRESENTATION^GUI CONTROL");
        if (sop == null || sop.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String da0 = null;
        for (String ien : store.orderIens("MAG2005.71")) {
            String name = store.piece("MAG2005.71", ien, "0", 1);
            if (sop.equalsIgnoreCase(name)) {
                da0 = ien;
                break;
            }
        }
        if (da0 == null) {
            lines.set(0, "1^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 1;
        for (String ien : store.orderIens("MAG2005.712")) {
            String module = store.piece("MAG2005.712", ien, "0", 1);
            cnt++;
            lines.add(safe(module));
        }
        lines.set(0, "1^" + (cnt - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dicomSopClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sop = req.arg(0);
        if ("TELEDERM".equals(sop)) {
            String sopClass = "1.2.840.10008.5.1.4.1.1.77.1.4";
            String ien = null;
            for (String candidate : store.orderIens("MAG2005")) {
                if (sopClass.equals(store.piece("MAG2005", candidate, "0", 1))) {
                    ien = candidate;
                    break;
                }
            }
            if (ien == null) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error getting SOP CLASS UID IEN");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ien + "^" + sopClass);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error SOP type is not found");
    }

    private VistaRpc.RpcResponse logAction(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Action Logged");
    }

    private VistaRpc.RpcResponse consultList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("1^0");
        lines.add("Consult ID^Consult Request Date^Service^Procedure^Sending Provider^Status");
        if (parseInt(dfn, 0) <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 0;
        for (String ien : store.orderIens("GMR1208")) {
            String pat = store.piece("GMR1208", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String status = store.piece("GMR1208", ien, "0", 4);
            if (isExcludedConsultStatus(status)) {
                continue;
            }
            cnt++;
            lines.add(cnt + "^" + ien + "^" + safe(store.piece("GMR1208", ien, "0", 2)));
        }
        lines.set(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private boolean isExcludedConsultStatus(String status) {
        if (status == null) {
            return false;
        }
        return switch (status) {
            case "DISCONTINUED", "COMPLETE", "HOLD", "FLAGGED", "EXPIRED",
                 "DELAYED", "UNRELEASED", "DISCONTINUED/EDIT", "CANCELLED", "LAPSED" -> true;
            default -> false;
        };
    }

    private VistaRpc.RpcResponse cptCodeLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String find = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (find == null || find.isEmpty()) {
            lines.add("0^No matches found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 0;
        for (String ien : store.searchByNamePrefix("DIC49", find, 50)) {
            cnt++;
            lines.add(cnt + "^" + ien + "^" + safe(store.piece("DIC49", ien, "0", 1)));
        }
        if (cnt == 0) {
            lines.add("0^No matches found.");
        } else {
            lines.add(0, "1^" + cnt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dhpsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: LDHSP^MAGNTLR2 - LIST^DIC(2006.5831,...)
        // FLDS="@;.01I;.01;2I;2;3I;3;4I;4;5I;5;6;6I;7;7I"
        // Live: "1^2" + header + 2 rows
        List<String> lines = new ArrayList<>();
        lines.add("0^Error");
        lines.add("IEN^Requested Service ID^Requested Service^Procedure ID^Procedure"
                + "^Specialty Index ID^Specialty Index^Procedure Index ID^Procedure Index"
                + "^Acquisition Site ID^Acquisition Site^CPT CODE ID^CPT CODE^HL7 SUBSCRIBER ID^HL7 SUBSCRIBER^Clinic");
        int cnt = 0;
        for (String ien : store.orderIens("MAG2006.5831")) {
            cnt++;
            StringBuilder sb = new StringBuilder();
            sb.append(ien);
            for (int p = 1; p <= 7; p++) {
                sb.append('^').append(safe(store.piece("MAG2006.5831", ien, "0", p)));
            }
            lines.add(sb.toString());
        }
        lines.set(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse dicomSerNum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: GETSRNUM^MAGNGMR
        // DATE = MMDD (from FileMan date, strip year)
        // TIME = HHMMSS (padded to 6)
        // MAGRY = "1^"_DATE_TIME
        java.time.LocalDateTime now = java.time.LocalDateTime.now();
        String date = String.format("%02d%02d", now.getMonthValue(), now.getDayOfMonth());
        String time = String.format("%02d%02d%02d", now.getHour(), now.getMinute(), now.getSecond());
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + date + time);
    }

    private VistaRpc.RpcResponse dicomUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (!"STUDY".equals(type) && !"SERIES".equals(type) && !"SOP".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Unknow TYPE parameter:" + safe(type));
        }
        String site = req.site();
        if (site == null || site.isEmpty()) {
            site = "999";
        }
        String uid = "2.16.840.1." + site + "." + System.currentTimeMillis();
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + uid);
    }

    private VistaRpc.RpcResponse readerList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: LREADER^MAGNTLR2
        // Live: "1^1" + header + 1 row
        List<String> lines = new ArrayList<>();
        lines.add("0^Error");
        lines.add("Reader ID^Reader Name^AQ Site ID^AQ Site^AQ Station^AQ Status^"
                + "Specialty ID^Specialty^Specialty Status^"
                + "Procedure ID^Procedure^Procedure Status^Procedure User Pref");
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005.85")) {
            cnt++;
            StringBuilder sb = new StringBuilder();
            sb.append(ien);
            for (int p = 1; p <= 12; p++) {
                sb.append('^').append(safe(store.piece("MAG2005.85", ien, "0", p)));
            }
            lines.add(sb.toString());
        }
        lines.set(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse tiuTitlesList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: TIUTLST^MAGNTLR5 - builds list of TIU titles from Consult and CP classes
        // Live: "1^228" + 228 title entries
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("TIU8925")) {
            String title = store.piece("TIU8925", ien, "0", 1);
            if (title == null || title.isEmpty()) {
                continue;
            }
            cnt++;
            lines.add(cnt + "^" + ien + "^" + safe(title));
        }
        lines.add(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse tiuLongList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        String mylist = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (cls == null || cls.isEmpty()) {
            lines.add("0^Invalid Selection: CLASS.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("0^Error");
        int cnt = 0;
        for (String ien : store.orderIens("TIU8925")) {
            String title = store.piece("TIU8925", ien, "0", 1);
            if (!cls.contains(title)) {
                continue;
            }
            cnt++;
            lines.add(cnt + "^" + ien + "^" + safe(title));
        }
        if ("1".equals(mylist)) {
            lines.set(0, "1^" + cnt + "^PERSONAL");
        } else {
            lines.set(0, "1^" + cnt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse tiuModifyNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String tiuda = req.arg(1);
        String mode = req.arg(3);
        if (mode == null || mode.isEmpty()) {
            mode = "S";
        }
        if (parseInt(dfn, 0) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid patient");
        }
        if (tiuda == null || tiuda.isEmpty() || parseInt(tiuda, 0) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Note IEN: " + safe(tiuda));
        }
        if (!store.exists("TIU8925", tiuda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Note not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Note modified mode=" + mode);
    }

    private VistaRpc.RpcResponse thinClientAllowed(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: TCALLOW^MAGNTLR3
        // S MAGRY=0
        // S SRV=$$GET1^DIQ(200,DUZ,29,"I")
        // S RESULT=+$$GET^XPAR("USR^SRV.`"_SRV_"^DIV^SYS","MAG TR ALLOW THIN CLIENT",,"I")
        // S MAGRY=1_"^"_RESULT
        // Live: "1^0"
        String duz = req.duz();
        String result = "0";
        if (duz != null && !duz.isEmpty()) {
            String val = store.get("XTV898951", duz, "0");
            if (val != null && !val.isEmpty()) {
                String p1 = VistaGlobalStore.pieceOf(val, "^", 1);
                if (p1 != null && !p1.isEmpty()) {
                    result = p1;
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + result);
    }

    private VistaRpc.RpcResponse cpConsultToTiuda(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cons = req.arg(1);
        if (cons == null || cons.isEmpty() || parseInt(cons, 0) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Consult IEN");
        }
        if (parseInt(dfn, 0) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No Patient IEN");
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^" + safe(dfn) + "^" + safe(cons) + "^" + System.currentTimeMillis() + "^");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cpGetRequests(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String proc = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (parseInt(dfn, 0) <= 0) {
            lines.add("0^Invalid patient");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int act = 0;
        for (String ien : store.orderIens("ORD10098")) {
            String pat = store.piece("ORD10098", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String status = store.piece("ORD10098", ien, "0", 4);
            if ("x".equals(status) || "dc".equals(status)) {
                continue;
            }
            if (proc != null && !proc.isEmpty() && !proc.equals(store.piece("ORD10098", ien, "0", 2))) {
                continue;
            }
            act++;
            lines.add(act + "^" + ien + "^" + safe(store.piece("ORD10098", ien, "0", 2)));
        }
        if (act == 0) {
            String patName = store.piece("DPT", dfn, "0", 1);
            lines.add(0, "0^There are no Clinical Procedure Requests for Patient : " + safe(patName));
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add(0, "Date~S1^CP DEF nam^urgency^status");
        lines.add(0, act + "^" + act + " Clinical Procedure Requests.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cpGetVisits(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: VISITS^MAGGSCP
        // Live with args ["101",""]: "1^Visits for patient" + header + 1 row
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (parseInt(dfn, 0) <= 0) {
            lines.add("0^ERROR: Listing visits.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 0;
        for (String ien : store.orderIens("OR100")) {
            String pat = store.piece("OR100", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            cnt++;
            String date = store.piece("OR100", ien, "0", 2);
            String clinic = store.piece("OR100", ien, "0", 3);
            String status = store.piece("OR100", ien, "0", 4);
            lines.add(cnt + "^" + safe(date) + "^" + safe(clinic) + "^" + safe(status) + "|" + ien);
        }
        if (cnt == 0) {
            lines.add("0^0 Visits for patient");
        } else {
            lines.add(0, "Date~S1^Location^Status");
            lines.add(0, cnt + "^Visits for patient");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ctPresetsGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String div = req.site();
        if (div == null || div.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Error resolving Users Division");
        }
        String node = "2".equals(VistaGlobalStore.pieceOf(data, "^", 1)) ? "CT2" : "CT";
        String presets = store.get("MAG2005", div, node);
        if (presets == null || presets.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Site doesn't have CT Presets defined.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + presets);
    }

    private VistaRpc.RpcResponse dataFromImportQueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String qnum = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (parseInt(qnum, 0) <= 0) {
            lines.add("0^INVALID QUEUE Number: " + safe(qnum));
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String data = store.get("MAG2005", qnum, "0");
        if (data == null || data.isEmpty()) {
            lines.add("0^Corrupted Import Array");
        } else {
            lines.add("1^" + data);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse filterDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: GET^MAGGSFLT - file 2005.87
        // Live with args ["1"]: "1^Filter Rad All # 1" + "1^Rad All^RAD^CLIN^^^^^^0^^^^^^^^"
        String fltien = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (parseInt(fltien, 0) <= 0) {
            lines.add("0^Can not resolve Filter name in VistA.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!store.exists("MAG2005.87", fltien)) {
            lines.add("0^Filter ID #" + fltien + " Doesn't exist.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = store.piece("MAG2005.87", fltien, "0", 1);
        lines.add("1^Filter " + safe(name) + " # " + fltien);
        StringBuilder sb = new StringBuilder(fltien);
        for (int p = 1; p <= 16; p++) {
            sb.append('^').append(safe(store.piece("MAG2005.87", fltien, "0", p)));
        }
        lines.add(sb.toString());
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse filterGetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String getall = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("0^Retrieving Filter list...");
        Map<String, String> res = new LinkedHashMap<>();
        if ("1".equals(getall) || user == null || user.isEmpty()) {
            for (String ien : store.orderIens("MAG2005.87")) {
                String name = store.piece("MAG2005.87", ien, "0", 1);
                res.put(safe(name) + "-" + ien, ien + "^" + safe(name) + "^" + safe(store.piece("MAG2005.87", ien, "1", 1)));
            }
        }
        if (user != null && !user.isEmpty()) {
            for (String ien : store.orderIens("MAG2005.87")) {
                String owner = store.piece("MAG2005.87", ien, "0", 2);
                if (!user.equals(owner)) {
                    continue;
                }
                String name = store.piece("MAG2005.87", ien, "0", 1);
                res.put(safe(name) + "-" + ien, ien + "^" + safe(name) + "^" + safe(store.piece("MAG2005.87", ien, "1", 1)));
            }
        }
        if (res.isEmpty()) {
            lines.set(0, "0^ERROR Retrieving Filter list.");
        } else {
            lines.set(0, "1^" + res.size());
            lines.addAll(res.values());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse supportedExtensions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS: LIST^MAGGSFT - file 2005.021
        // Live: "1^Okay" + header + 6 rows
        List<String> lines = new ArrayList<>();
        lines.add("0^Compiling list of supported extensions...");
        lines.add("Ext^Description^Imaging Viewer^Abs Bitmap^Abs Created");
        int ct = 1;
        for (String ien : store.orderIens("MAG2005.021")) {
            String defObj = store.piece("MAG2005.021", ien, "0", 7);
            if ("0".equals(defObj)) {
                continue;
            }
            ct++;
            StringBuilder sb = new StringBuilder();
            for (int p = 1; p <= 5; p++) {
                if (p > 1) {
                    sb.append('^');
                }
                sb.append(safe(store.piece("MAG2005.021", ien, "0", p)));
            }
            sb.append('|').append(ien).append('^').append(safe(store.piece("MAG2005.021", ien, "0", 1)))
                    .append('^').append(safe(store.piece("MAG2005.021", ien, "0", 6)));
            lines.add(sb.toString());
        }
        lines.set(0, "1^Okay");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse imageList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flags = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (flags == null || flags.isEmpty()) {
            lines.add("0^At least one of the following flags is required: 'D,E'.");
            lines.add("-30^Invalid and/or missing parameters.^GETIMGS+15~MAGSIXG1^E");
            lines.add("-6^At least one of the following flags is required: 'D,E'.^VALPARAM+10~MAGSIXG1^E");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (!flags.contains("D") && !flags.contains("E")) {
            lines.add("0^At least one of the following flags is required: 'D,E'.");
            lines.add("-30^Invalid and/or missing parameters.^GETIMGS+15~MAGSIXG1^E");
            lines.add("-6^At least one of the following flags is required: 'D,E'.^VALPARAM+10~MAGSIXG1^E");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String fromDate = req.arg(1);
        String toDate = req.arg(2);
        int maxNum = parseInt(req.arg(4), 0);
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (maxNum > 0 && cnt >= maxNum) {
                break;
            }
            String date = store.piece("MAG2005", ien, "0", 2);
            if (fromDate != null && !fromDate.isEmpty() && date != null && date.compareTo(fromDate) < 0) {
                continue;
            }
            if (toDate != null && !toDate.isEmpty() && date != null && date.compareTo(toDate) > 0) {
                continue;
            }
            cnt++;
            lines.add(cnt + "^" + ien + "^" + safe(date));
        }
        if (cnt == 0) {
            lines.add("0^No images found");
        } else {
            lines.add(0, "1^" + cnt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static int parseInt(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}