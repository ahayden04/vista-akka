package io.vistaakka.estate.rpc;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DVBA173S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DVBA";
    }

    @Override
    public int packageIen() {
        return 173;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DVBA DBQ GEN CHECK",
                "DVBAB APPOINTMENT LIST",
                "DVBAB CAPRI ALLOW CLINDOCS",
                "DVBAB CAPRI EFOLDER LOCATION",
                "DVBAB CHECK CREDENTIALS",
                "DVBAB DATETIME",
                "DVBAB DIVISION",
                "DVBAB DOD INFO",
                "DVBAB DOD REPORT TYPES",
                "DVBAB FIND DFN BY ICN",
                "DVBAB FIND DUPS",
                "DVBAB GET VVA TOKEN",
                "DVBAB HASFLG",
                "DVBAB INST LIST",
                "DVBAB LABLIST",
                "DVBAB MAIL INIT",
                "DVBAB NOTE TITLES",
                "DVBAB PRF POPUP",
                "DVBAB REPORT EXAM CHKLIST",
                "DVBAB REPORTS",
                "DVBAB TEAM PATIENTS",
                "DVBAB TEMPLATE LIST",
                "DVBAB VERSION",
                "DVBAB ZIP2CITY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        return switch (rpc) {
            case "DVBA DBQ GEN CHECK" -> dbqGenCheck(req, store);
            case "DVBAB APPOINTMENT LIST" -> appointmentList(req, store);
            case "DVBAB CAPRI ALLOW CLINDOCS" -> allowClinDocs(req, store);
            case "DVBAB CAPRI EFOLDER LOCATION" -> efolderLocation(req, store);
            case "DVBAB CHECK CREDENTIALS" -> checkCredentials(req, store);
            case "DVBAB DATETIME" -> dateTime(req, store);
            case "DVBAB DIVISION" -> division(req, store);
            case "DVBAB DOD INFO" -> dodInfo(req, store);
            case "DVBAB DOD REPORT TYPES" -> dodReportTypes(req, store);
            case "DVBAB FIND DFN BY ICN" -> findDfnByIcn(req, store);
            case "DVBAB FIND DUPS" -> findDups(req, store);
            case "DVBAB GET VVA TOKEN" -> getVvaToken(req, store);
            case "DVBAB HASFLG" -> hasFlg(req, store);
            case "DVBAB INST LIST" -> instList(req, store);
            case "DVBAB LABLIST" -> labList(req, store);
            case "DVBAB MAIL INIT" -> mailInit(req, store);
            case "DVBAB NOTE TITLES" -> noteTitles(req, store);
            case "DVBAB PRF POPUP" -> prfPopup(req, store);
            case "DVBAB REPORT EXAM CHKLIST" -> reportExamChklist(req, store);
            case "DVBAB REPORTS" -> reports(req, store);
            case "DVBAB TEAM PATIENTS" -> teamPatients(req, store);
            case "DVBAB TEMPLATE LIST" -> templateList(req, store);
            case "DVBAB VERSION" -> version(req, store);
            case "DVBAB ZIP2CITY" -> zip2City(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown RPC");
        };
    }

    // ------------------------------------------------------------------
    // CANDIDATE 1: DVBAB CHECK CREDENTIALS  (CHKCRED^DVBAB1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse checkCredentials(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Your user number is invalid.");
        }
        String div = store.get("VA200", duz, "2");
        if (div == null || div.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Your division number is missing.");
        }
        try {
            if (Integer.parseInt(div.trim()) < 1) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "Invalid division.");
            }
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Invalid division.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "[OK]");
    }

    // ------------------------------------------------------------------
    // CANDIDATE 2: DVBAB DIVISION  (DIVISION^DVBAB1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse division(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String div = duz == null ? "" : store.get("VA200", duz, "2");
        if (div == null || div.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = store.get("DIC4", div, "0");
        String nm = VistaGlobalStore.pieceOf(name, "^", 1);
        String tpPtr = VistaGlobalStore.pieceOf(store.get("DIC4", div, "0"), "^", 13);
        String tp = "";
        if (!tpPtr.isEmpty()) {
            tp = VistaGlobalStore.pieceOf(store.get("DIC41", tpPtr, "0"), "^", 1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), nm + "-" + tp);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 3: DVBAB VERSION  (VERSION^DVBAB1)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse version(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String vers = k.xparGet("PKG", "DVBAB CAPRI MINIMUM VERSION", 1);
        if (vers == null) {
            vers = "";
        }
        String old = k.xparGet("PKG", "DVBAB CAPRI ALLOW OLD VERSION", 1);
        String flag = "1".equals(old == null ? "" : old.trim()) ? "YESOLD" : "NOOLD";
        String zmsg = vers + "^" + flag;

        String guiV = req.arg(0);
        if (guiV != null && !guiV.isEmpty()) {
            String guiC = guiV;
            String[] guiParts = guiC.split("\\.", -1);
            if (guiParts.length >= 3) {
                String minor = guiParts[2];
                int dot = minor.indexOf('.');
                String stripped = dot >= 0 ? minor.substring(0, dot) : minor;
                try {
                    long n = Long.parseLong(stripped.trim());
                    guiParts[2] = Long.toString(n);
                } catch (NumberFormatException ignored) {
                    // leave as-is
                }
                guiC = String.join(".", guiParts);
            }
            String zmsgP2 = VistaGlobalStore.pieceOf(zmsg, "*", 2);
            String guiP3 = VistaGlobalStore.pieceOf(guiC, "*", 3);
            if (!zmsgP2.equals(guiP3)) {
                String prev = k.xparGet("PKG", "DVBAB CAPRI PREVIOUS VERSION", 1);
                if (prev != null && !prev.isEmpty()) {
                    String prevP3 = VistaGlobalStore.pieceOf(prev, "*", 3);
                    if (!guiP3.equals(prevP3)) {
                        String[] zp = zmsg.split("\\*", -1);
                        StringBuilder sb = new StringBuilder();
                        for (int i = 0; i < zp.length; i++) {
                            if (i > 0) {
                                sb.append('*');
                            }
                            if (i == 4) {
                                sb.append("2800101");
                            } else {
                                sb.append(zp[i]);
                            }
                        }
                        if (zp.length < 5) {
                            while (sb.toString().split("\\*", -1).length < 5) {
                                sb.append('*');
                            }
                            String[] parts = sb.toString().split("\\*", -1);
                            parts[4] = "2800101";
                            sb = new StringBuilder(String.join("*", parts));
                        }
                        zmsg = sb.toString();
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), zmsg);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 4: DVBAB HASFLG  (HASFLG^DVBCPRF)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse hasFlg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // GETACT^DGPFAPI: iterate active PRF assignments for patient.
        // ^DGPF(101.43,"B",DFN,assignIen) -> assignment IENs
        List<String> assignIens = new ArrayList<>();
        String a = "";
        while (!(a = store.treeOrder("DGPF", 1, "101.43", "B", dfn, a)).isEmpty()) {
            assignIens.add(a);
        }
        for (String assignIen : assignIens) {
            String node0 = store.treeGet("DGPF", "101.43", assignIen, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            // .01 STATUS: 1=ACTIVE, 0=INACTIVE
            String status = VistaGlobalStore.pieceOf(node0, "^", 1);
            if (!"1".equals(status.trim())) {
                continue;
            }
            // .02 FLAG pointer -> 26.11 or 26.15
            String flagPtr = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (flagPtr.isEmpty()) {
                continue;
            }
            String flagName = "";
            String category = "";
            String natNode = store.treeGet("DGPF", "26.15", flagPtr, "0");
            if (natNode != null && !natNode.isEmpty()) {
                flagName = VistaGlobalStore.pieceOf(natNode, "^", 1);
                category = "I (NATIONAL)";
            } else {
                String locNode = store.treeGet("DGPF", "26.11", flagPtr, "0");
                if (locNode != null && !locNode.isEmpty()) {
                    flagName = VistaGlobalStore.pieceOf(locNode, "^", 1);
                    category = "II (LOCAL)";
                }
            }
            int cat1 = "I (NATIONAL)".equals(category) ? 1 : 0;
            out.add(assignIen + "^" + flagName + "^" + cat1);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // CANDIDATE 5: DVBAB MAIL INIT  (INIT^DVBAB3)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse mailInit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // INIT^XMVVITAE -> XMV("NETNAME") is the local MailMan domain net name.
        String netname = store.get("XMB", "NETNAME", "0");
        if (netname == null || netname.isEmpty()) {
            netname = store.treeGet("XMB", "NETNAME");
        }
        if (netname == null || netname.isEmpty()) {
            netname = store.get("XTV89893", "1", "NETNAME");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), (netname == null ? "" : netname) + "^");
    }

    // ------------------------------------------------------------------
    // CANDIDATE 6: DVBA DBQ GEN CHECK  (DBQCK^DVBCPNCS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dbqGenCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dbq = req.arg(0);
        String date = req.arg(1);
        if (dbq == null || dbq.isEmpty() || date == null || date.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String norm = date.contains("T") ? date.substring(0, date.indexOf('T')) : date;
        norm = norm.replace("-", "");
        if (norm.length() < 5) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        int yr;
        try {
            yr = Integer.parseInt(norm.substring(0, 4)) - 1700;
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String fmDate = yr + norm.substring(4);
        String upper = dbq.toUpperCase(Locale.ROOT);
        String result = "";
        String ien = "";
        while (!(ien = store.treeOrder("DVB", 1, "396.18", ien)).isEmpty()) {
            String node0 = store.treeGet("DVB", "396.18", ien, "0");
            String nm = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(node0, "^", 1), "~", 1);
            if (nm == null || !nm.contains(upper)) {
                continue;
            }
            String node2 = store.treeGet("DVB", "396.18", ien, "2");
            String acdt = VistaGlobalStore.pieceOf(node2, "^", 1);
            String dact = VistaGlobalStore.pieceOf(node2, "^", 2);
            long diff = fmDiff(fmDate, acdt);
            if (!dact.isEmpty()) {
                result = "FALSE";
            } else if (diff >= 0) {
                result = "TRUE";
            } else {
                result = "FALSE";
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    // ------------------------------------------------------------------
    // Already-working RPCs (untouched)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse appointmentList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String choice = req.arg(1);
        List<String> out = new ArrayList<>();
        if (dfn.isEmpty()) {
            out.add("MISSING PATIENT NAME");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (choice.isEmpty()) {
            out.add("MISSING ALL, PAST, OR FUTURE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!"A,F,P".contains(choice)) {
            out.add("INVALID SELECTION");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> appts = store.orderIens("DPT" + dfn + "S");
        if (appts.isEmpty()) {
            out.add("NO APPOINTMENTS FOUND FOR YOUR DATE RANGE");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String a : appts) {
            out.add(a);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse allowClinDocs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^MISSING DFN");
        }
        String vba = store.get("VA200", dfn, "29");
        if (vba != null && vba.toUpperCase().contains("VBA")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String title = store.get("VA200", dfn, "8");
        if (title != null && !title.isEmpty()) {
            String up = title.toUpperCase();
            String list = store.get("XTV898951", "1", "0");
            if (list != null && !list.isEmpty()) {
                for (String t : list.split("\\*")) {
                    if (!t.isEmpty() && t.contains(up)) {
                        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse efolderLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String loc = k.xparGet("PKG", "DVBAB CAPRI EFOLDER LOCATION", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), loc == null ? "" : loc);
    }

    private VistaRpc.RpcResponse dateTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        LocalDateTime now = LocalDateTime.now();
        String ampm = now.getHour() < 12 ? "am" : "pm";
        int h12 = now.getHour() % 12;
        if (h12 == 0) {
            h12 = 12;
        }
        String formatted = String.format(Locale.US, "%s %02d, %04d %d:%02d:%02d %s",
                now.format(DateTimeFormatter.ofPattern("MMM", Locale.US)),
                now.getDayOfMonth(), now.getYear(), h12, now.getMinute(), now.getSecond(), ampm);
        return VistaRpc.RpcResponse.single(req.rpcName(), formatted);
    }

    private VistaRpc.RpcResponse dodInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "NOTE:  DoD data at shared sites is available immediately.  All other sites will be available less than a week after discharge.");
    }

    private VistaRpc.RpcResponse dodReportTypes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("Allergies^ALRG^ORDATA");
        out.add("Expanded ADT^ADT^ORDATA");
        out.add("Consult Report^CONS^ORDATA");
        out.add("Discharge Summary^DS^ORDATA");
        out.add("Lab Orders^LRO^LRO");
        out.add("Chem & Hem^LRC^LRC");
        out.add("Surgical Path^SP^LRA");
        out.add("Cytology^CY^LRCY");
        out.add("Microbiology^MI^LRM");
        out.add("Radiology Report^RR^RAE");
        out.add("Outpatient RX^RXOP^PSOO");
        out.add("Progress Notes^PN^ORDATA");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse findDfnByIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        List<String> out = new ArrayList<>();
        String dfn = "";
        if (!icn.isEmpty()) {
            try {
                if (Long.parseLong(icn.trim()) > 0) {
                    dfn = store.get("DPT", icn, "991.01");
                }
            } catch (NumberFormatException ignored) {
                dfn = "";
            }
        }
        out.add(dfn != null && !dfn.isEmpty() ? dfn : "NOT A VALID ICN");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse findDups(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String nam = req.arg(0);
        String dob = req.arg(1);
        String ssn = req.arg(2);
        List<String> out = new ArrayList<>();
        if (nam.isEmpty() && dob.isEmpty() && ssn.isEmpty()) {
            out.add("-1^Invalid Argument: None Passed - Must be at least 1 argument");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (nam.isEmpty() && ssn.isEmpty() && !dob.isEmpty()) {
            out.add("-1^Invalid Argument: passed with DOB");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> matches = nam.isEmpty() ? store.orderIens("DPT")
                : store.searchByNamePrefix("DPT", nam, 50);
        for (String ien : matches) {
            out.add(ien + "^" + VistaGlobalStore.pieceOf(store.get("DPT", ien, "0"), "^", 1));
        }
        if (out.isEmpty()) {
            out.add("0^No matches found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getVvaToken(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        boolean prod = isProd(store);
        String user;
        String pwd;
        String token;
        if (prod) {
            user = k.xparGet("PKG", "DVBAB CAPRI VVA USER", 1);
            pwd = k.xparGet("PKG", "DVBAB CAPRI VVA PROD PASSWD", 1);
            token = k.xparGet("PKG", "DVBAB CAPRI VVA PROD TOKEN", 1);
        } else {
            user = "BFI_CLIENT";
            pwd = "T3stU$3r";
            token = k.xparGet("PKG", "DVBAB CAPRI VVA TEST TOKEN", 1);
        }
        if (user == null) {
            user = "";
        }
        if (pwd == null) {
            pwd = "";
        }
        if (token == null) {
            token = "";
        }
        if (!user.isEmpty() && !pwd.isEmpty() && !token.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), user + "^" + pwd + "^" + token);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private boolean isProd(VistaGlobalStore store) {
        String sid = store.get("XTV89893", "1", "SID");
        if (sid == null) {
            sid = "";
        }
        String p1 = VistaGlobalStore.pieceOf(sid, "^", 1);
        try {
            return Integer.parseInt(p1.trim()) != 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private VistaRpc.RpcResponse instList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String nm = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 1);
            if (nm.isEmpty()) {
                continue;
            }
            String stn = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 2);
            if (stn.isEmpty()) {
                continue;
            }
            String ds = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 3);
            String st = VistaGlobalStore.pieceOf(store.get("DIC5", stn, "0"), "^", 1);
            String tpPtr = VistaGlobalStore.pieceOf(store.get("DIC4", ien, "0"), "^", 13);
            String tp = tpPtr.isEmpty() ? "" : VistaGlobalStore.pieceOf(store.get("DIC41", tpPtr, "0"), "^", 1);
            out.add(nm + "-" + tp + "^" + st + "^" + ds + "^" + ien + " ");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse labList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("LAB60")) {
            String nm = VistaGlobalStore.pieceOf(store.get("LAB60", ien, "0"), "^", 1);
            out.add(nm + "^" + ien + " ");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse noteTitles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String docnm = "";
        while (!(docnm = store.treeOrder("TIU", 1, "8925.1", "B", docnm)).isEmpty()) {
            String ien = "";
            while (!(ien = store.treeOrder("TIU", 1, "8925.1", "B", docnm, ien)).isEmpty()) {
                String node = store.treeGet("TIU", "8925.1", ien, "0");
                String ty = VistaGlobalStore.pieceOf(node, "^", 4);
                String st = VistaGlobalStore.pieceOf(node, "^", 7);
                out.add(ty + "  " + docnm + "  " + st + "  IEN#" + ien);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse prfPopup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> flags = store.orderIens("DGPF" + dfn);
        return VistaRpc.RpcResponse.single(req.rpcName(), flags.isEmpty() ? "0" : "1");
    }

    private VistaRpc.RpcResponse reportExamChklist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        String site = siteName(store);
        out.add("Exam Checklist for the Regional Office");
        out.add("");
        out.add("");
        out.add("VA Regional Office - " + site);
        out.add("");
        out.add("Compensation and Pension Examination Request Worksheet");
        out.add("");
        out.add("Veteran's Name: _______________________________________     VAMC: ____________________");
        out.add("");
        out.add("C-Number: _______________         SSN: _______________");
        out.add("");
        out.add("Telephone-Day: _______________  Night: _______________     Power of Attorney: _______________");
        out.add("");
        out.add("Date Ordered: _______________                               By: _________________________");
        out.add("");
        out.add("Priority of Exam: _______________        (   ) Insufficient Exam Dated: _______________");
        out.add("                                                                        (See Remarks)");
        out.add("");
        out.add("(   ) General Medical Examination        (   ) Review of Pertinent Medical Records in");
        out.add("                                               Claims Folder is Required Prior to Examinations");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String siteName(VistaGlobalStore store) {
        List<String> iens = store.orderIens("DVB3961");
        if (iens.isEmpty()) {
            return "UNKNOWN";
        }
        String first = iens.get(0);
        String nm = VistaGlobalStore.pieceOf(store.get("DVB3961", first, "0"), "^", 1);
        return nm == null || nm.isEmpty() ? "UNKNOWN" : nm;
    }

    private VistaRpc.RpcResponse reports(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpid = req.arg(0);
        List<String> out = new ArrayList<>();
        int id;
        try {
            id = Integer.parseInt(rpid.trim());
        } catch (NumberFormatException e) {
            id = 0;
        }
        if (id < 1 || id > 15) {
            out.add("0^Undefined Report ID");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Report " + id + " generated");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse teamPatients(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String team = req.arg(0);
        List<String> out = new ArrayList<>();
        int teamIen;
        try {
            teamIen = Integer.parseInt(team.trim());
        } catch (NumberFormatException e) {
            teamIen = 0;
        }
        if (teamIen < 1) {
            out.add("^No team identified");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> pts = store.orderIens("OR10021" + teamIen + "10");
        for (String p : pts) {
            String ptr = store.get("OR10021" + teamIen + "10", p, "0");
            String dfn = VistaGlobalStore.pieceOf(ptr, ";", 1);
            String nm = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 1);
            String ssn = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 9);
            out.add(dfn + "^" + nm + "^" + ssn);
        }
        if (out.isEmpty()) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse templateList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DVB39618")) {
            String nm = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "0"), "^", 1);
            String ad = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "2"), "^", 1);
            String dd = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "2"), "^", 2);
            String sl = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "6"), "^", 1);
            String oc = VistaGlobalStore.pieceOf(store.get("DVB39618", ien, "6"), "^", 2);
            out.add(nm + "^" + ad + "^" + dd + "^" + sl + "^" + oc + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse zip2City(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zip = req.arg(0);
        List<String> out = new ArrayList<>();
        if (zip.isEmpty()) {
            out.add("0^Missing Input Parameter");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> cities = store.orderIens("ZIP" + zip);
        out.add(cities.size() + "^");
        for (String c : cities) {
            String city = store.get("ZIP" + zip, c, "CITY");
            String county = store.get("ZIP" + zip, c, "COUNTY");
            String state = store.get("ZIP" + zip, c, "STATE");
            String sp = store.get("ZIP" + zip, c, "STATE POINTER");
            out.add((city == null ? "" : city) + "^" + (county == null ? "" : county)
                    + "^" + (county == null ? "" : county) + "^" + (state == null ? "" : state)
                    + "^" + (sp == null ? "" : sp));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static long fmDiff(String fm1, String fm2) {
        try {
            long d1 = Long.parseLong(fm1.trim());
            long d2 = Long.parseLong(fm2.trim());
            return d1 - d2;
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}
