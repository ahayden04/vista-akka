package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S13RpcService implements VistaRpcService {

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
            "MAG DICOM PACS CUTOFF DATE",
            "MAG DICOM PACS MINIMUM SPACE",
            "MAG DICOM ROUTE EVAL LOG",
            "MAG DICOM ROUTE VALID DEST",
            "MAG DICOM TEXT PROCESSING",
            "MAG DOD GET STUDIES UID",
            "MAG FLD ATT",
            "MAG3 LOOKUP ANY",
            "MAG4 GET FILE FORMAT INFO",
            "MAG4 GET IMAGE INFO",
            "MAG4 STATUS CALLBACK",
            "MAG4 VERSION CHECK",
            "MAGDDR LISTER",
            "MAGG CPRS RAD EXAM",
            "MAGG DEV SHOW NODE",
            "MAGG DTTM",
            "MAGG IMAGE GROUP BIG",
            "MAGG PAT FIND",
            "MAGG SYS WRKS DISPLAY",
            "MAGG SYS WRKS SESSIONS",
            "MAGJ CUSTOM LISTS",
            "MAGOLU",
            "MAGQ ALL SERVER",
            "MAGQ CUPDTE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG DICOM PACS CUTOFF DATE" -> cutoff(req, store);
            case "MAG DICOM PACS MINIMUM SPACE" -> minspace(req, store);
            case "MAG DICOM ROUTE EVAL LOG" -> evallog(req, store);
            case "MAG DICOM ROUTE VALID DEST" -> valdest(req, store);
            case "MAG DICOM TEXT PROCESSING" -> textproc(req, store);
            case "MAG DOD GET STUDIES UID" -> study1(req, store);
            case "MAG FLD ATT" -> fldatt(req, store);
            case "MAG3 LOOKUP ANY" -> lookupAny(req, store);
            case "MAG4 GET FILE FORMAT INFO" -> fileFormatInfo(req, store);
            case "MAG4 GET IMAGE INFO" -> imageInfo(req, store);
            case "MAG4 STATUS CALLBACK" -> statusCb(req, store);
            case "MAG4 VERSION CHECK" -> versionCheck(req, store);
            case "MAGDDR LISTER" -> ddrLister(req, store);
            case "MAGG CPRS RAD EXAM" -> cprsRadExam(req, store);
            case "MAGG DEV SHOW NODE" -> devShowNode(req, store);
            case "MAGG DTTM" -> dttm(req, store);
            case "MAGG IMAGE GROUP BIG" -> imageGroupBig(req, store);
            case "MAGG PAT FIND" -> patFind(req, store);
            case "MAGG SYS WRKS DISPLAY" -> wrksDisplay(req, store);
            case "MAGG SYS WRKS SESSIONS" -> wrksSessions(req, store);
            case "MAGJ CUSTOM LISTS" -> customLists(req, store);
            case "MAGOLU" -> magolu(req, store);
            case "MAGQ ALL SERVER" -> allServer(req, store);
            case "MAGQ CUPDTE" -> cupdte(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse cutoff(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        String pacs = store.piece("MAG20061", d0, "PACS", 1);
        if (pacs == null || pacs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No PACS Installed");
        }
        String x = store.piece("MAG20061", d0, "1", 5);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,PACS Retention Parameter not defined");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), x);
    }

    private VistaRpc.RpcResponse minspace(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        String pacs = store.piece("MAG20061", d0, "PACS", 1);
        if (pacs == null || pacs.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No PACS Installed");
        }
        String x = store.piece("MAG20061", d0, "3", 5);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "-3,PACS Minimum Space Percentage Parameter not defined");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), x);
    }

    private VistaRpc.RpcResponse evallog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String task = req.arg(0);
        String msg = req.arg(1);
        String max = req.arg(2);
        long taskNum = parseLong(task);
        int maxNum = (int) parseLong(max);
        if (taskNum <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-1,No task #" + taskNum));
        }
        if (maxNum < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("-2,MAXIMUM parameter = " + max + " < 1"));
        }
        List<String> lines = new ArrayList<>();
        long start = parseLong(msg);
        int n = 0;
        String last = "";
        for (String key : store.orderIens("MAG20061")) {
            long k = parseLong(key);
            if (k <= start) {
                continue;
            }
            if (n >= maxNum) {
                break;
            }
            n++;
            last = key;
            lines.add(store.get("MAG20061", key, "LASTROUTE"));
        }
        if (lines.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0 "));
        }
        lines.add(0, n + " " + last);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse valdest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String invalid = "-1,\"" + name + "\" is not a valid destination";
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), invalid);
        }
        for (String ien : store.orderIens("MAG20052")) {
            String nm = store.piece("MAG20052", ien, "0", 1);
            if (name.equals(nm)) {
                String flag = store.piece("MAG20052", ien, "0", 9);
                if (flag != null && !flag.isEmpty()) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), ien);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), invalid);
    }

    private VistaRpc.RpcResponse textproc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String request = req.arg(0);
        String msgNo = VistaGlobalStore.pieceOf(request, "|", 1);
        long num = parseLong(msgNo);
        if (num <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No HL7 message"));
        }
        String seg = store.get("MAGDHL7", String.valueOf(num), "0");
        if (seg == null || seg.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No HL7 message"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(seg));
    }

    private VistaRpc.RpcResponse study1(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String studies = req.arg(0);
        if (studies == null || studies.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No studies provided"));
        }
        List<String> lines = new ArrayList<>();
        int count = 0;
        for (String uid : studies.split("\\^")) {
            if (uid.isEmpty()) {
                continue;
            }
            String ien = findStudyByUid(store, uid);
            if (ien != null) {
                count++;
                lines.add(uid + "^" + ien);
            }
        }
        lines.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String findStudyByUid(VistaGlobalStore store, String uid) {
        for (String ien : store.orderIens("MAG2005")) {
            String u = store.piece("MAG2005", ien, "0", 20);
            if (uid.equals(u)) {
                return ien;
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse fldatt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String attr = req.arg(3);
        if (file == null || file.isEmpty() || field == null || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid file or field"));
        }
        String val = store.get("DIC4", file, field);
        List<String> lines = new ArrayList<>();
        if (val != null && !val.isEmpty()) {
            lines.add(attr + "^" + val);
        }
        lines.add(0, String.valueOf(lines.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lookupAny(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magin = req.arg(1);
        String file = VistaGlobalStore.pieceOf(magin, "^", 1);
        String text = VistaGlobalStore.pieceOf(magin, "^", 3);
        if (file == null || file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Invalid file"));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = (text == null || text.isEmpty())
            ? store.orderIens("DIC4")
            : store.searchByNamePrefix("DIC4", text, 200);
        int n = 0;
        for (String ien : iens) {
            n++;
            String name = store.piece("DIC4", ien, "0", 1);
            lines.add(name + "|" + ien);
        }
        lines.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fileFormatInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ext = req.arg(0);
        if (ext == null || ext.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No extension"));
        }
        for (String ien : store.orderIens("MAG2005021")) {
            String name = store.piece("MAG2005021", ien, "0", 1);
            if (ext.equalsIgnoreCase(name)) {
                String n0 = store.get("MAG2005021", ien, "0");
                String p1to5 = VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 4) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 5);
                String line = p1to5 + "|" + ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1)
                    + "^" + VistaGlobalStore.pieceOf(n0, "^", 6);
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1", line));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Unknown extension"));
    }

    private VistaRpc.RpcResponse imageInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No image IEN"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("Image ID#:     " + ien);
        String parent = store.piece("MAG2005", ien, "0", 10);
        if (parent != null && !parent.isEmpty()) {
            lines.add(" is in Group#: " + parent);
        }
        String m40 = store.get("MAG2005", ien, "40");
        if (m40 != null && !m40.isEmpty()) {
            lines.add("Info: " + VistaGlobalStore.pieceOf(m40, "^", 3));
        }
        lines.add(0, String.valueOf(lines.size()));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse statusCb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stat = req.arg(0);
        String docb = req.arg(3);
        boolean call = docb == null || docb.isEmpty() || parseLong(docb) != 0;
        String msg = call ? "Status Callback was called" : "Status Callback was NOT called";
        String result = "1^" + msg;
        List<String> lines = new ArrayList<>();
        if (stat != null && !stat.isEmpty()) {
            lines.add(stat);
        }
        lines.add(result);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse versionCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String clver = req.arg(0);
        if (clver == null || clver.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No client version"));
        }
        String version = VistaGlobalStore.pieceOf(clver, "|", 1);
        String clname = VistaGlobalStore.pieceOf(clver, "|", 3);
        if (clname == null || clname.isEmpty()) {
            clname = "DISPLAY";
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^" + clname + " " + version);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ddrLister(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ddr = req.arg(0);
        if (ddr == null || ddr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No DDR request"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^DDR Lister");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cprsRadExam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^INVALID Data : Attempt to access Exam failed."));
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        String exam = VistaGlobalStore.pieceOf(data, "^", 5);
        if (dfn == null || dfn.isEmpty() || exam == null || exam.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^INVALID Data : Attempt to access Exam failed."));
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^Exam " + exam + " for patient " + dfn);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse devShowNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = req.arg(0);
        if (node == null || node.isEmpty()) {
            List<String> iens = store.orderIens("MAG2005");
            if (iens.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No images"));
            }
            node = iens.get(iens.size() - 1);
        }
        String val = store.get("MAG2005", node, "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No data"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + val));
    }

    private VistaRpc.RpcResponse dttm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String indt = req.arg(0);
        String nofdt = req.arg(1);
        if (indt == null || indt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Incorrect date format: ");
        }
        String fm = VistaGlobalStore.formatFmDate(indt);
        if (fm == null || fm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Incorrect date format: " + indt);
        }
        String result = "1^" + fm + "^" + fm;
        if (parseLong(nofdt) != 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), result);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse imageGroupBig(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mess = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(mess, "^", 1);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No group IEN"));
        }
        String count = store.piece("MAG2005", ien, "1", 4);
        List<String> lines = new ArrayList<>();
        lines.add("1^" + (count == null ? "0" : count));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patFind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zy = req.arg(1);
        String val = VistaGlobalStore.pieceOf(zy, "^", 2);
        int num = (int) parseLong(VistaGlobalStore.pieceOf(zy, "^", 1));
        if (num <= 0) {
            num = 100;
        }
        List<String> iens = (val == null || val.isEmpty())
            ? store.orderIens("DPT")
            : store.searchByNamePrefix("DPT", val, num);
        List<String> lines = new ArrayList<>();
        int n = 0;
        for (String ien : iens) {
            if (n >= num) {
                break;
            }
            n++;
            String name = store.piece("DPT", ien, "0", 1);
            lines.add(name + "^" + ien);
        }
        lines.add(0, n + "^Found " + n + " entries");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wrksDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zy = req.arg(0);
        String dtfr = VistaGlobalStore.pieceOf(zy, "^", 2);
        String dtto = VistaGlobalStore.pieceOf(zy, "^", 3);
        List<String> lines = new ArrayList<>();
        int ct = 0;
        for (String ien : store.orderIens("MAG200681")) {
            ct++;
            String name = store.piece("MAG200681", ien, "0", 1);
            lines.add(name + "^" + ien);
        }
        lines.add(0, ct + "^Workstations " + dtfr + "-" + dtto);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse wrksSessions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String wien = VistaGlobalStore.pieceOf(data, "^", 1);
        if (wien == null || wien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No workstation IEN"));
        }
        List<String> lines = new ArrayList<>();
        int ct = 0;
        for (String ien : store.orderIens("MAG200682")) {
            String w = store.piece("MAG200682", ien, "0", 5);
            if (wien.equals(w)) {
                ct++;
                lines.add(store.get("MAG200682", ien, "0"));
            }
        }
        if (ct == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^No Sessions in Date Range."));
        }
        lines.add(0, ct + "^Workstation sessions ");
        lines.add(1, "User^Service/Section^Last Logon^Logoff^Pat ct^Image ct^Cap ct^Actions^Error");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse customLists(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int n = 0;
        for (String ien : store.orderIens("MAG2006631")) {
            String x = store.get("MAG2006631", ien, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String active = VistaGlobalStore.pieceOf(x, "^", 6);
            if (active == null || active.isEmpty() || parseLong(active) == 0) {
                continue;
            }
            n++;
            String label = VistaGlobalStore.pieceOf(x, "^", 1);
            String listNum = VistaGlobalStore.pieceOf(x, "^", 2);
            String hints = VistaGlobalStore.pieceOf(x, "^", 3);
            String type = VistaGlobalStore.pieceOf(x, "^", 4);
            lines.add(label + "^" + listNum + "^" + hints + "^" + type);
        }
        lines.add(0, String.valueOf(n));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse magolu(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mess = req.arg(1);
        String dfn = VistaGlobalStore.pieceOf(mess, "^", 1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0"));
        }
        List<String> lines = new ArrayList<>();
        int ct = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String ac = store.piece("MAG2005", ien, "0", 3);
            if (dfn.equals(ac)) {
                ct++;
                if (ct > 250) {
                    break;
                }
                lines.add("B2^" + ien);
            }
        }
        lines.add(0, "1^" + ct);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse allServer(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String grp = req.arg(1);
        List<String> lines = new ArrayList<>();
        int cnt = 1;
        for (String ien : store.orderIens("MAG20052")) {
            String data = store.get("MAG20052", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String share = VistaGlobalStore.pieceOf(data, "^", 2);
            if (share != null && share.contains(":")) {
                continue;
            }
            String free = VistaGlobalStore.pieceOf(data, "^", 5);
            String total = VistaGlobalStore.pieceOf(data, "^", 3);
            String name = VistaGlobalStore.pieceOf(data, "^", 1);
            String group = VistaGlobalStore.pieceOf(data, "^", 6);
            String type = VistaGlobalStore.pieceOf(data, "^", 7);
            lines.add(share + "^" + ien + "^" + free + "^" + total + "^" + name
                + "^" + group + "^" + type);
            cnt++;
        }
        lines.add(0, String.valueOf(cnt - 1));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cupdte(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filepath = req.arg(0);
        String fname = req.arg(1);
        String ien = req.arg(3);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No IEN provided");
        }
        if (filepath == null || filepath.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No file path provided");
        }
        String existing = store.get("MAG2005", ien, "0");
        if (existing == null || existing.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Image not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
            "1^Updated " + ien + " to " + filepath + "/" + fname);
    }

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }
}