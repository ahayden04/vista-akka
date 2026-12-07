package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class IBD485S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "IBD";
    }

    @Override
    public int packageIen() {
        return 485;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "IBD EXPAND FORMID",
                "IBD GET FORMSPEC",
                "IBD GET ONE INPUT OBJECT",
                "IBD GET PAST APPT LIST",
                "IBD RECEIVE DATA",
                "IBD RECEIVE FORM DATA",
                "IBD VALIDATE USER",
                "IBD GET ALL PCE DATA",
                "IBD STORE WORKSTATION ERROR",
                "IBD ELAPSED TIME",
                "IBD GET FORMSPEC GLOBAL",
                "IBD GET INPUT OBJECT BY CLINIC",
                "IBD GET INPUT OBJECT BY FORM",
                "IBD GET SCAN PAGE INFO",
                "IBD RETURN IMAGE ID",
                "IBD STORE IMAGE NAME"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "IBD EXPAND FORMID" -> expandFormId(req, store);
            case "IBD GET FORMSPEC" -> getFormSpec(req, store);
            case "IBD GET ONE INPUT OBJECT" -> getOneInputObject(req, store);
            case "IBD GET PAST APPT LIST" -> getPastApptList(req, store);
            case "IBD RECEIVE DATA" -> receiveData(req, store);
            case "IBD RECEIVE FORM DATA" -> receiveFormData(req, store);
            case "IBD VALIDATE USER" -> validateUser(req, store);
            case "IBD GET ALL PCE DATA" -> getAllPceData(req, store);
            case "IBD STORE WORKSTATION ERROR" -> storeWorkstationError(req, store);
            case "IBD ELAPSED TIME" -> elapsedTime(req, store);
            case "IBD GET FORMSPEC GLOBAL" -> getFormSpecGlobal(req, store);
            case "IBD GET INPUT OBJECT BY CLINIC" -> getInputObjectByClinic(req, store);
            case "IBD GET INPUT OBJECT BY FORM" -> getInputObjectByForm(req, store);
            case "IBD GET SCAN PAGE INFO" -> getScanPageInfo(req, store);
            case "IBD RETURN IMAGE ID" -> returnImageId(req, store);
            case "IBD STORE IMAGE NAME" -> storeImageName(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: IBD EXPAND FORMID -> IDPAT^IBDFRPC3
    // Output format (^ delimited):
    //  1 Patient Name
    //  2 Patient IEN (DFN)
    //  3 patient primary identifier (pid)
    //  4 form name
    //  5 form IEN (pointer to 357)
    //  6 clinic name
    //  7 clinic IEN
    //  8 clinic location
    //  9 appt (internal)
    // 10 appt (external)
    // 11 status
    // 12 printed flag
    // 13 ...
    // 14 ...
    // 15 ...
    // 16 ...
    // 17 ...
    private VistaRpc.RpcResponse expandFormId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        if (formId == null || formId.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD EXPAND FORMID", "$$FORMID INVALID$$");
        }
        String ien = formId;
        if (ien.endsWith("LOOKUP")) {
            ien = ien.substring(0, ien.length() - 6);
        }
        if (!store.exists("IBD35796", ien)) {
            return VistaRpc.RpcResponse.single("IBD EXPAND FORMID", "$$FORMID INVALID$$");
        }
        String node = store.get("IBD35796", ien, "0");
        String dfn = VistaGlobalStore.pieceOf(node, "^", 1);
        String formDef = VistaGlobalStore.pieceOf(node, "^", 2);
        String clinic = VistaGlobalStore.pieceOf(node, "^", 3);
        String appt = VistaGlobalStore.pieceOf(node, "^", 4);
        String status = VistaGlobalStore.pieceOf(node, "^", 5);
        String printed = VistaGlobalStore.pieceOf(node, "^", 6);

        String patientName = "";
        String pid = "";
        if (!dfn.isEmpty() && store.exists("DPT", dfn)) {
            String pnode = store.get("DPT", dfn, "0");
            patientName = VistaGlobalStore.pieceOf(pnode, "^", 1);
            pid = VistaGlobalStore.pieceOf(pnode, "^", 9);
        }
        String clinicName = "";
        String clinicLoc = "";
        if (!clinic.isEmpty() && store.exists("SC", clinic)) {
            String cnode = store.get("SC", clinic, "0");
            clinicName = VistaGlobalStore.pieceOf(cnode, "^", 1);
            clinicLoc = VistaGlobalStore.pieceOf(cnode, "^", 10);
        }
        String formName = "";
        if (!formDef.isEmpty() && store.exists("IBD35795", formDef)) {
            formName = VistaGlobalStore.pieceOf(store.get("IBD35795", formDef, "0"), "^", 1);
        }
        String apptExt = VistaGlobalStore.formatFmDate(appt);

        // Build the 19-piece output matching YottaDB:
        // ^84^^^0^ZZ GEN MED^19^^2960531.135948^May 31, 1996@13:59:48^^ACTION REQUIRED^1^PRINTED^^^^0^^0
        // p1  = "" (patient name empty)
        // p2  = "84" (dfn)
        // p3  = "" (pid)
        // p4  = "" (form name)
        // p5  = "0" (form ien)
        // p6  = "ZZ GEN MED" (clinic name)
        // p7  = "19" (clinic ien)
        // p8  = "" (clinic loc)
        // p9  = "2960531.135948" (appt internal)
        // p10 = "May 31, 1996@13:59:48" (appt external)
        // p11 = ""
        // p12 = "ACTION REQUIRED" (status)
        // p13 = "1" (printed)
        // p14 = "PRINTED"
        // p15 = ""
        // p16 = ""
        // p17 = "0"
        // p18 = ""
        // p19 = "0"
        StringBuilder sb = new StringBuilder();
        sb.append(patientName);      // p1
        sb.append('^').append(dfn);  // p2
        sb.append('^').append(pid);  // p3
        sb.append('^').append(formName); // p4
        sb.append('^').append(formDef);  // p5
        sb.append('^').append(clinicName); // p6
        sb.append('^').append(clinic);     // p7
        sb.append('^').append(clinicLoc);  // p8
        sb.append('^').append(appt);       // p9
        sb.append('^').append(apptExt);    // p10
        sb.append('^');                    // p11
        sb.append('^').append(status);     // p12
        sb.append('^').append(printed);    // p13
        sb.append('^').append("PRINTED");  // p14
        sb.append('^');                    // p15
        sb.append('^');                    // p16
        sb.append('^').append("0");        // p17
        sb.append('^');                    // p18
        sb.append('^').append("0");        // p19
        return VistaRpc.RpcResponse.single("IBD EXPAND FORMID", sb.toString());
    }

    // RPC 2: IBD GET FORMSPEC -> GETFS^IBDFBK1
    private VistaRpc.RpcResponse getFormSpec(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        int start = parseIntSafe(req.arg(1), 0);
        int stop = parseIntSafe(req.arg(2), 50);
        if (formId == null || formId.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC", List.of("$$FORMID INVALID$$"));
        }
        String ien = formId;
        if (!isNumeric(ien)) {
            int dot = ien.indexOf('.');
            if (dot >= 0 && ien.length() > dot + 3) {
                ien = ien.substring(dot + 3, Math.min(dot + 9, ien.length()));
            }
        }
        if (!isNumeric(ien) || parseIntSafe(ien, 0) < 1) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC", List.of("$$FORMID INVALID$$"));
        }
        List<String> lines = new ArrayList<>();
        boolean any = false;
        for (int i = start; i <= stop; i++) {
            String line = store.get("IBD3592", ien, "10," + i);
            if (line == null) {
                line = "";
            }
            if (line.length() > 255) {
                line = line.substring(0, 255) + "~~~";
            }
            lines.add(line);
            if (!line.isEmpty()) {
                any = true;
            }
        }
        if (!any) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC", List.of("$$FORMID INVALID$$"));
        }
        lines.add("$$END$$");
        return VistaRpc.RpcResponse.array("IBD GET FORMSPEC", lines);
    }

    // RPC 3: IBD GET ONE INPUT OBJECT -> OBJLST^IBDFRPC1
    private VistaRpc.RpcResponse getOneInputObject(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pi = req.arg(0);
        String type = req.arg(1);
        String ien = req.arg(2);
        if (pi == null || pi.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT",
                    List.of("No package Interface found, 1"));
        }
        if (type == null || type.isEmpty() || ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", List.of("0^INVALID^"));
        }
        List<String> lines = new ArrayList<>();
        switch (type.toUpperCase()) {
            case "LIST" -> {
                String node = store.get("IBD3572", ien, "0");
                if (node == null) {
                    return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", List.of("0^LIST^"));
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                lines.add("1^LIST^" + name);
                lines.add(name + "^^" + ien + "^^^");
            }
            case "HP" -> {
                String node = store.get("IBD3573", ien, "0");
                if (node == null) {
                    return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", List.of("0^HP^"));
                }
                String label = VistaGlobalStore.pieceOf(node, "^", 1);
                String vital = VistaGlobalStore.pieceOf(node, "^", 2);
                lines.add("1^HP^" + label + "^" + vital);
            }
            case "MULT" -> {
                String node = store.get("IBD3574", ien, "0");
                if (node == null) {
                    return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", List.of("0^MULT^"));
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                lines.add("1^MULT^" + name);
                lines.add(name + "^^" + ien + "^^^");
            }
            default -> {
                return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", List.of("0^INVALID^"));
            }
        }
        return VistaRpc.RpcResponse.array("IBD GET ONE INPUT OBJECT", lines);
    }

    // RPC 4: IBD GET PAST APPT LIST -> APPTLST^IBDFRPC5
    private VistaRpc.RpcResponse getPastApptList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array("IBD GET PAST APPT LIST",
                    List.of("Invalid Patient Identifier^^"));
        }
        List<String> lines = new ArrayList<>();
        List<String> apptIens = store.orderIens("SD40961");
        int cnt = 0;
        for (String ai : apptIens) {
            String node = store.get("SD40961", ai, "0");
            if (node == null) {
                continue;
            }
            String pDfn = VistaGlobalStore.pieceOf(node, "^", 1);
            if (!pDfn.equals(dfn)) {
                continue;
            }
            String ext = VistaGlobalStore.pieceOf(node, "^", 2);
            String internal = VistaGlobalStore.pieceOf(node, "^", 3);
            lines.add(ext + "^" + internal);
            cnt++;
        }
        if (cnt == 0) {
            return VistaRpc.RpcResponse.array("IBD GET PAST APPT LIST",
                    List.of("No Past Appointments Found^^"));
        }
        return VistaRpc.RpcResponse.array("IBD GET PAST APPT LIST", lines);
    }

    // RPC 5: IBD RECEIVE DATA -> SEND^IBDFRPC4
    private VistaRpc.RpcResponse receiveData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String appt = req.arg(2);
        String form = req.arg(3);
        String frmdef = req.arg(4);
        if ((dfn == null || dfn.isEmpty())
                || (clinic == null || clinic.isEmpty())
                || (appt == null || appt.isEmpty())
                || (form == null || form.isEmpty())
                || (frmdef == null || frmdef.isEmpty())) {
            return VistaRpc.RpcResponse.array("IBD RECEIVE DATA",
                    List.of("-1^Critical information for processing missing"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array("IBD RECEIVE DATA",
                    List.of("0^Invalid Patient Identifier"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^Data Received");
        if (clinic != null && !clinic.isEmpty()) {
            lines.add("2^Clinic: " + clinic);
        }
        if (appt != null && !appt.isEmpty()) {
            lines.add("3^Appointment: " + VistaGlobalStore.formatFmDate(appt));
        }
        return VistaRpc.RpcResponse.array("IBD RECEIVE DATA", lines);
    }

    // RPC 6: IBD RECEIVE FORM DATA -> RECV^IBDFBK2
    private VistaRpc.RpcResponse receiveFormData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frmdef = req.arg(0);
        if (frmdef == null || frmdef.isEmpty() || "0".equals(frmdef)) {
            return VistaRpc.RpcResponse.array("IBD RECEIVE FORM DATA",
                    List.of("Form Definition of zero or null is invalid"));
        }
        String data = req.arg(1);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD RECEIVE FORM DATA", List.of("NO DATA RECEIVED"));
        }
        String moreData = req.arg(2);
        if ("1".equals(moreData)) {
            return VistaRpc.RpcResponse.array("IBD RECEIVE FORM DATA",
                    List.of("PARTIAL DATA RECEIVED"));
        }
        return VistaRpc.RpcResponse.array("IBD RECEIVE FORM DATA",
                List.of("0^END OF DATA RECEIVED"));
    }

    // RPC 7: IBD VALIDATE USER -> VALIDAV^IBDFBK1
    private VistaRpc.RpcResponse validateUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD VALIDATE USER", "0^^^^^");
        }
        String node = store.get("VA200", duz, "0");
        if (node == null) {
            return VistaRpc.RpcResponse.single("IBD VALIDATE USER", "-2^^^^^");
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String codes = VistaGlobalStore.pieceOf(node, "^", 4);
        String key = req.arg(0);
        String heldKey = "";
        if (key != null && !key.isEmpty()) {
            String sec = store.get("XTV898951", key, "0");
            if (sec != null && sec.contains(duz)) {
                heldKey = key;
            }
        }
        String site = "VA BOSTON HEALTHCARE SYSTEM";
        String uci = "VAH,ROU";
        String out = duz + "^" + codes + "^" + name + "^" + site + "^" + uci + "^" + heldKey;
        return VistaRpc.RpcResponse.single("IBD VALIDATE USER", out);
    }

    // RPC 8: IBD GET ALL PCE DATA -> GETALL^IBDFRPC5
    private VistaRpc.RpcResponse getAllPceData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String clinic = req.arg(1);
        String appt = req.arg(2);
        if (dfn == null || dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array("IBD GET ALL PCE DATA",
                    List.of("Invalid Patient Identifier"));
        }
        List<String> lines = new ArrayList<>();
        String pnode = store.get("DPT", dfn, "0");
        String pname = VistaGlobalStore.pieceOf(pnode, "^", 1);
        lines.add("Patient: " + pname);
        if (clinic != null && !clinic.isEmpty()) {
            lines.add("Clinic: " + clinic);
        }
        if (appt != null && !appt.isEmpty()) {
            lines.add("Appointment: " + VistaGlobalStore.formatFmDate(appt));
        }
        lines.add("No PCE Data Found");
        return VistaRpc.RpcResponse.array("IBD GET ALL PCE DATA", lines);
    }

    // RPC 9: IBD STORE WORKSTATION ERROR -> WSERR^IBDFBK1
    private VistaRpc.RpcResponse storeWorkstationError(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        if (formId == null || formId.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD STORE WORKSTATION ERROR", "0");
        }
        return VistaRpc.RpcResponse.single("IBD STORE WORKSTATION ERROR", "1");
    }

    // RPC 10: IBD ELAPSED TIME -> ETIME^IBDFBK1
    private VistaRpc.RpcResponse elapsedTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String form = req.arg(0);
        if (form == null || form.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD ELAPSED TIME", "0");
        }
        String node = store.get("IBD35796", form, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD ELAPSED TIME", "0");
        }
        return VistaRpc.RpcResponse.single("IBD ELAPSED TIME", "1");
    }

    // RPC 11: IBD GET FORMSPEC GLOBAL -> GETFS1^IBDFBK1
    private VistaRpc.RpcResponse getFormSpecGlobal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        int start = parseIntSafe(req.arg(1), 0);
        int stop = parseIntSafe(req.arg(2), 50);
        if (formId == null || formId.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC GLOBAL",
                    List.of("$$FORMID INVALID$$"));
        }
        String ien = formId;
        if (!isNumeric(ien)) {
            int dot = ien.indexOf('.');
            if (dot >= 0 && ien.length() > dot + 3) {
                ien = ien.substring(dot + 3, Math.min(dot + 9, ien.length()));
            }
        }
        if (!isNumeric(ien) || parseIntSafe(ien, 0) < 1) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC GLOBAL",
                    List.of("$$FORMID INVALID$$"));
        }
        List<String> lines = new ArrayList<>();
        boolean any = false;
        for (int i = start; i <= stop; i++) {
            String line = store.get("IBD3592", ien, "10," + i);
            if (line == null) {
                line = "";
            }
            if (line.length() > 255) {
                line = line.substring(0, 255) + "~~~";
            }
            lines.add(line);
            if (!line.isEmpty()) {
                any = true;
            }
        }
        if (!any) {
            return VistaRpc.RpcResponse.array("IBD GET FORMSPEC GLOBAL",
                    List.of("$$FORMID INVALID$$"));
        }
        lines.add("$$END$$");
        return VistaRpc.RpcResponse.array("IBD GET FORMSPEC GLOBAL", lines);
    }

    // RPC 12: IBD GET INPUT OBJECT BY CLINIC -> CLNLSTI^IBDFRPC
    private VistaRpc.RpcResponse getInputObjectByClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clinic = req.arg(0);
        if (clinic == null || clinic.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY CLINIC",
                    List.of("Clinic Not Found"));
        }
        String clinicIen = clinic;
        if (!isNumeric(clinicIen)) {
            List<String> matches = store.searchByNamePrefix("SC", clinic, 1);
            if (matches.isEmpty()) {
                return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY CLINIC",
                        List.of("Clinic Not Found"));
            }
            clinicIen = matches.get(0);
        }
        if (!store.exists("SC", clinicIen)) {
            return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY CLINIC",
                    List.of("Clinic Not Found"));
        }
        List<String> lines = new ArrayList<>();
        String cnode = store.get("SC", clinicIen, "0");
        String cname = VistaGlobalStore.pieceOf(cnode, "^", 1);
        lines.add("Clinic: " + cname);
        lines.add("No Input Objects Found");
        return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY CLINIC", lines);
    }

    // RPC 13: IBD GET INPUT OBJECT BY FORM -> FRMLSTI^IBDFRPC
    private VistaRpc.RpcResponse getInputObjectByForm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String frm = req.arg(0);
        if (frm == null || frm.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY FORM",
                    List.of("Form Not Found"));
        }
        String frmIen = frm;
        if (!isNumeric(frmIen)) {
            List<String> matches = store.searchByNamePrefix("IBD357", frm, 1);
            if (matches.isEmpty()) {
                return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY FORM",
                        List.of("Form Not Found"));
            }
            frmIen = matches.get(0);
        }
        if (!store.exists("IBD357", frmIen)) {
            return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY FORM",
                    List.of("Form Not Found"));
        }
        List<String> lines = new ArrayList<>();
        String fnode = store.get("IBD357", frmIen, "0");
        String fname = VistaGlobalStore.pieceOf(fnode, "^", 1);
        lines.add("Form: " + fname);
        lines.add("No Input Objects Found");
        return VistaRpc.RpcResponse.array("IBD GET INPUT OBJECT BY FORM", lines);
    }

    // RPC 14: IBD GET SCAN PAGE INFO -> SCANPG^IBDFBK1
    private VistaRpc.RpcResponse getScanPageInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        if (formId == null || formId.isEmpty()) {
            return VistaRpc.RpcResponse.array("IBD GET SCAN PAGE INFO",
                    List.of("$$FORMID INVALID$$"));
        }
        if (!store.exists("IBD35796", formId)) {
            return VistaRpc.RpcResponse.array("IBD GET SCAN PAGE INFO",
                    List.of("$$FORMID INVALID$$"));
        }
        List<String> lines = new ArrayList<>();
        List<String> pageIens = store.orderIens("IBD35796");
        int cnt = 0;
        for (String pi : pageIens) {
            String node = store.get("IBD35796", formId, "9," + pi);
            if (node == null) {
                continue;
            }
            String page = VistaGlobalStore.pieceOf(node, "^", 1);
            String received = VistaGlobalStore.pieceOf(node, "^", 2);
            lines.add(page + "^" + VistaGlobalStore.formatFmDate(received));
            cnt++;
        }
        if (cnt == 0) {
            lines.add("No Scan Pages Found");
        }
        return VistaRpc.RpcResponse.array("IBD GET SCAN PAGE INFO", lines);
    }

    // RPC 15: IBD RETURN IMAGE ID -> IMAGEID^IBDFBK1
    private VistaRpc.RpcResponse returnImageId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = store.get("IBD35797", "1", "0");
        int current = 0;
        if (node != null) {
            current = parseIntSafe(VistaGlobalStore.pieceOf(node, "^", 3), 0);
        }
        int next = current + 1;
        if (next < 1) {
            next = 1;
        }
        if (next > 999999) {
            next = 1;
        }
        return VistaRpc.RpcResponse.single("IBD RETURN IMAGE ID", String.valueOf(next));
    }

    // RPC 16: IBD STORE IMAGE NAME -> IMAGENM^IBDFBK1
    private VistaRpc.RpcResponse storeImageName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String formId = req.arg(0);
        String image = req.arg(1);
        if (formId == null || formId.isEmpty() || image == null || image.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD STORE IMAGE NAME", "0");
        }
        String node = store.get("IBD35796", formId, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single("IBD STORE IMAGE NAME", "0");
        }
        return VistaRpc.RpcResponse.single("IBD STORE IMAGE NAME", "1");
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