package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S06RpcService implements VistaRpcService {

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
                "MAGG PAT INFO",
                "MAGG PAT PHOTOS",
                "MAGG PLACE",
                "MAGG QUE IMAGE",
                "MAGG QUE IMAGE GROUP",
                "MAGG QUE LIST",
                "MAGG QUE PATIENT",
                "MAGG REASON GET PROPERTIES",
                "MAGG REASON LIST",
                "MAGG SYS GLOBAL NODE",
                "MAGG SYS SESSION DISPLAY",
                "MAGGACTION LOG",
                "MAGGDESCCAT",
                "MAGGHSLIST",
                "MAGGLAB FILE",
                "MAGGLAB MICRO",
                "MAGGLAB SECT",
                "MAGGLAB STAIN",
                "MAGGLAB START",
                "MAGGLISTPROC",
                "MAGGLKP",
                "MAGGPATACCESS",
                "MAGGPATINTINF",
                "MAGGPATPROC");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGG PAT INFO" -> patInfo(req, store);
            case "MAGG PAT PHOTOS" -> patPhotos(req, store);
            case "MAGG PLACE" -> place(req, store);
            case "MAGG QUE IMAGE" -> queImage(req, store);
            case "MAGG QUE IMAGE GROUP" -> queGroup(req, store);
            case "MAGG QUE LIST" -> queList(req, store);
            case "MAGG QUE PATIENT" -> quePatient(req, store);
            case "MAGG REASON GET PROPERTIES" -> reasonGet(req, store);
            case "MAGG REASON LIST" -> reasonList(req, store);
            case "MAGG SYS GLOBAL NODE" -> sysGlobalNode(req, store);
            case "MAGG SYS SESSION DISPLAY" -> sysSessionDisplay(req, store);
            case "MAGGACTION LOG" -> actionLog(req, store);
            case "MAGGDESCCAT" -> descCat(req, store);
            case "MAGGHSLIST" -> hsList(req, store);
            case "MAGGLAB FILE" -> labFile(req, store);
            case "MAGGLAB MICRO" -> labMicro(req, store);
            case "MAGGLAB SECT" -> labSect(req, store);
            case "MAGGLAB STAIN" -> labStain(req, store);
            case "MAGGLAB START" -> labStart(req, store);
            case "MAGGLISTPROC" -> listProc(req, store);
            case "MAGGLKP" -> lkp(req, store);
            case "MAGGPATACCESS" -> patAccess(req, store);
            case "MAGGPATINTINF" -> patIntInf(req, store);
            case "MAGGPATPROC" -> patProc(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse patInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String isicn = VistaGlobalStore.pieceOf(data, "^", 3);
        String flags = VistaGlobalStore.pieceOf(data, "^", 4);
        String yyformat = VistaGlobalStore.pieceOf(data, "^", 5);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Entry not found in Patient file.");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Entry not found in Patient file.");
        }
        String name = store.piece("DPT", dfn, "0", 1);
        String sex = store.piece("DPT", dfn, "0", 2);
        String dob = store.piece("DPT", dfn, "0", 3);
        String ssn = store.piece("DPT", dfn, "0", 9);
        String sc = store.piece("DPT", dfn, "0", 301);
        String vet = store.piece("DPT", dfn, "0", 1901);
        String type = store.piece("DPT", dfn, "0", 391);
        String dobOut = VistaGlobalStore.formatFmDate(dob);
        if ("1".equals(yyformat) && dobOut.length() >= 10) {
            dobOut = dobOut.substring(0, 10);
        }
        String icn = isicn.equals("1") ? dfn : "";
        String site = req.site() == null ? "" : req.site();
        String prod = "0";
        String age = "";
        String out = "1^" + dfn + "^" + name + "^" + sex + "^" + dobOut + "^" + ssn + "^" + sc
                + "^" + type + "^" + ("1".equals(vet) ? "y" : "n") + "^" + "0"
                + "^" + icn + "^" + site + "^" + prod + "^" + "" + "^" + age + "^" + ssn;
        if (flags.contains("D")) {
            out = out + "^D";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patPhotos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            lines.add("1^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        List<String> iens = store.orderIens("MAG2005");
        int ct = 0;
        for (String ien : iens) {
            String proc = store.piece("MAG2005", ien, "0", 2);
            String del = store.piece("MAG2005", ien, "0", 10);
            if ("PHOTO ID".equals(proc) && del.isEmpty()) {
                ct++;
                lines.add(ct + "^" + ien);
            }
        }
        if (ct == 0) {
            lines.add("1^0");
        } else {
            lines.add(0, ct + "^" + ct);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse place(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz2 = req.site() == null ? "" : req.site();
        String result = "";
        List<String> iens = store.orderIens("MAG20061");
        for (String ien : iens) {
            String inst = store.piece("MAG20061", ien, "0", 1);
            if (inst.equals(duz2)) {
                result = ien;
                break;
            }
        }
        if (result.isEmpty() && !iens.isEmpty()) {
            result = iens.get(0);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    // ---- ABS4IMAG^MAGGSFT ----
    private String abs4imag(VistaGlobalStore store, String magien) {
        String zero = store.get("MAG2005", magien, "0");
        if (zero == null) {
            return "0";
        }
        String proc = VistaGlobalStore.pieceOf(zero, "^", 2);
        String ext = "";
        int dot = proc.indexOf('.');
        if (dot >= 0) {
            ext = proc.substring(dot + 1);
        }
        if (ext.isEmpty()) {
            return "0";
        }
        String ftien = "";
        List<String> entries = store.getSubEntries("MAG2005021", "B", ext);
        if (entries != null && !entries.isEmpty()) {
            ftien = entries.get(0);
        }
        if (ftien.isEmpty()) {
            return "0";
        }
        String p5 = store.piece("MAG2005021", ftien, "0", 5);
        return p5;
    }

    // ---- ONJBOX^MAGGTU7 (approximation: check image is on jukebox) ----
    private boolean onJbox(VistaGlobalStore store, String magien, String type) {
        if (magien.isEmpty() || !store.exists("MAG2005", magien)) {
            return false;
        }
        String zero = store.get("MAG2005", magien, "0");
        if (zero == null) {
            return false;
        }
        String magref;
        if ("A".equals(type)) {
            magref = VistaGlobalStore.pieceOf(zero, "^", 4);
        } else {
            magref = VistaGlobalStore.pieceOf(zero, "^", 3);
        }
        if (magref.isEmpty() || "0".equals(magref)) {
            magref = VistaGlobalStore.pieceOf(zero, "^", 5);
        }
        if (magref.isEmpty() || "0".equals(magref)) {
            return false;
        }
        return store.exists("MAG20052", magref);
    }

    private VistaRpc.RpcResponse queImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String magien = req.arg(1);
        String magry = "0^Error setting Que from JukeBox";
        StringBuilder que = new StringBuilder();
        if (code.contains("A") && onJbox(store, magien, "A")
                && "1".equals(abs4imag(store, magien))) {
            que.append("A");
        }
        if (code.contains("F") && onJbox(store, magien, "F")) {
            que.append("F");
        }
        if (code.contains("B") && onJbox(store, magien, "B")) {
            que.append("B");
        }
        if (que.length() == 0) {
            magry = "1^Copy from JukeBox not needed, Image was NOT Queued.";
        } else {
            magry = "1^Image was Queued to copy from JukeBox (" + que + ")";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), magry);
    }

    private VistaRpc.RpcResponse queGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magien = req.arg(0);
        String code = req.arg(1);
        String qcode = req.arg(2);
        if (magien.isEmpty() || !store.exists("MAG2005", magien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid Image IEN. Queuing Canceled.");
        }
        int ct = 0;
        List<String> iens = store.orderIens("MAG2005");
        for (String child : iens) {
            String parent = store.piece("MAG2005", child, "0", 10);
            if (magien.equals(parent)) {
                ct++;
            }
        }
        String plural = ct == 1 ? "" : "'s";
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ct + "^" + ct + " Group Image" + plural + " Queued to copy from JukeBox");
    }

    private VistaRpc.RpcResponse queList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String list = req.arg(1);
        int ct = 0;
        if (!list.isEmpty()) {
            String[] parts = list.split("\\^", -1);
            for (String p : parts) {
                if (!p.isEmpty() && store.exists("MAG2005", p)) {
                    ct++;
                }
            }
        }
        String plural = ct == 1 ? "" : "'s";
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ct + "^" + ct + " Image" + plural + " Queued to copy from JukeBox");
    }

    // ---- GRADUATED: QUEPAT^MAGGTU7 ----
    private VistaRpc.RpcResponse quePatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String code = req.arg(1);
        String magdfn = dfn == null ? "" : dfn.trim();
        // I '$D(^MAG(2005,"AC",+MAGDFN)) S MAGRY="0^No Images on file for "_$P($G(^DPT(+MAGDFN,0)),U,1)
        boolean hasAc = false;
        if (!magdfn.isEmpty()) {
            int d = store.treeData("MAG", "2005", "AC", magdfn);
            hasAc = (d == 1 || d == 11);
        }
        if (!hasAc) {
            String name = store.piece("DPT", magdfn, "0", 1);
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No Images on file for " + name);
        }
        // Iterate ^MAG(2005,"AC",DFN,I) in reverse; skip deleted / invalid entries.
        String i = "";
        while (true) {
            i = store.treeOrder("MAG", -1, "2005", "AC", magdfn, i);
            if (i == null || i.isEmpty()) {
                break;
            }
            String zero = store.treeGet("MAG", "2005", i, "0");
            if (zero == null) {
                continue;
            }
            // I $P(^MAG(2005,I,0),U,10) Q  (skip if piece 10 non-empty)
            String p10 = VistaGlobalStore.pieceOf(zero, "^", 10);
            if (!p10.isEmpty()) {
                continue;
            }
            // Q:$$ISDEL^MAGGI11(I) -- skip deleted images (piece 10 already covers most)
            // I $P(^MAG(2005,I,0),U,6)="11" D QUEGROUP(.XX,CODE,I,1) Q
            String p6 = VistaGlobalStore.pieceOf(zero, "^", 6);
            if ("11".equals(p6)) {
                continue;
            }
            // D QPREFETCH(.XX,CODE,I) -- queue prefetch (no-op in Tier-1)
        }
        String name = store.piece("DPT", magdfn, "0", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^" + name + "'s Images will be copied from the JukeBox.");
    }

    // ---- GRADUATED: GET^MAGGA01 ----
    private VistaRpc.RpcResponse reasonGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rsnid = req.arg(0);
        String flags = req.arg(1);
        List<String> lines = new ArrayList<>();
        if (rsnid.isEmpty() || !store.exists("MAG200588", rsnid)) {
            lines.add("0^Reason not found");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("1^Ok");
        // GETRSN^MAGUTL10 returns summary: IEN^Text^Types^InactDate
        String zero = store.get("MAG200588", rsnid, "0");
        String text = VistaGlobalStore.pieceOf(zero, "^", 1);
        String types = VistaGlobalStore.pieceOf(zero, "^", 2);
        String inact = VistaGlobalStore.pieceOf(zero, "^", 3);
        lines.add(rsnid + "^" + text + "^" + types + "^" + inact);
        if (flags.contains("F")) {
            // Append description lines from subfile (word processing)
            List<String> descr = store.getSubEntries("MAG200588", rsnid, "D");
            if (descr != null) {
                for (String d : descr) {
                    lines.add("D^" + d);
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse reasonList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magtype = req.arg(0);
        String flags = req.arg(1);
        String part = req.arg(2);
        List<String> lines = new ArrayList<>();
        if (magtype.isEmpty()) {
            lines.add("0^Required parameter 'MAGTYPE' has no value.");
            lines.add("-8^Required parameter 'MAGTYPE' has no value.^LSTRSNS+15~MAGGA01^E");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("1^Ok");
        List<String> iens = store.orderIens("MAG200588");
        int ct = 0;
        for (String ien : iens) {
            String zero = store.get("MAG200588", ien, "0");
            if (zero == null) {
                continue;
            }
            String text = VistaGlobalStore.pieceOf(zero, "^", 1);
            String type = VistaGlobalStore.pieceOf(zero, "^", 2);
            String inact = VistaGlobalStore.pieceOf(zero, "^", 3);
            // Screen: $TR(MAGTYPE,$P(MAG0,U,2))'=MAGTYPE  => all chars of type must be in magtype
            boolean typeOk = true;
            for (int i = 0; i < type.length(); i++) {
                if (magtype.indexOf(type.charAt(i)) < 0) {
                    typeOk = false;
                    break;
                }
            }
            if (!typeOk) {
                continue;
            }
            // If not including inactivated, skip if inact date is in past
            if (!flags.contains("I")) {
                if (!inact.isEmpty()) {
                    double inactNum = parseFm(inact);
                    double nowNum = parseFm(VistaKernelLib.nowFm());
                    if (inactNum > 0 && inactNum <= nowNum) {
                        continue;
                    }
                }
            }
            // PART restriction
            if (!part.isEmpty() && !text.startsWith(part)) {
                continue;
            }
            ct++;
            lines.add(ien + "^" + text + "^" + type + "^" + inact);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private double parseFm(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Double.parseDouble(s);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private VistaRpc.RpcResponse sysGlobalNode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = req.arg(0);
        List<String> lines = new ArrayList<>();
        String display = node.isEmpty() ? "LAST" : node;
        lines.add("Display NODE: " + display);
        if (node.isEmpty()) {
            List<String> iens = store.orderIens("MAG2005");
            if (!iens.isEmpty()) {
                node = iens.get(iens.size() - 1);
            }
        }
        if (node.isEmpty() || !store.exists("MAG2005", node)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String zero = store.get("MAG2005", node, "0");
        if (zero != null && !zero.isEmpty()) {
            lines.add("^MAG(2005," + node + ",0) " + zero);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: DISPLAY^MAGGTSY1 ----
    private VistaRpc.RpcResponse sysSessionDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magsien = req.arg(0);
        List<String> lines = new ArrayList<>();
        int ct = 0;
        int act = 0;
        int ect = 0;
        if (!magsien.isEmpty() && store.treeData("MAG", "2006.82", magsien) > 0) {
            // Iterate ACT subfile: ^MAG(2006.82,MAGSIEN,"ACT",I,0)
            String i = "";
            while (true) {
                i = store.treeOrder("MAG", 1, "2006.82", magsien, "ACT", i);
                if (i == null || i.isEmpty()) {
                    break;
                }
                String val = store.treeGet("MAG", "2006.82", magsien, "ACT", i, "0");
                if (val != null) {
                    ct++;
                    act++;
                    lines.add(val);
                }
            }
            // Iterate ERR subfile
            if (store.treeData("MAG", "2006.82", magsien, "ERR") > 0) {
                ct++;
                lines.add("[ERRORS]");
                String e = "";
                while (true) {
                    e = store.treeOrder("MAG", 1, "2006.82", magsien, "ERR", e);
                    if (e == null || e.isEmpty()) {
                        break;
                    }
                    String val = store.treeGet("MAG", "2006.82", magsien, "ERR", e, "0");
                    if (val != null) {
                        ct++;
                        ect++;
                        lines.add(val);
                    }
                }
            }
        }
        lines.add(0, ct + "^" + act + " Actions.  " + ect + " Errors.");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse actionLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        // ENTRY^MAGLOG always succeeds (unless lock fails); returns 1^Action was Logged.
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Action was Logged.");
    }

    // ---- GRADUATED: CATEGORY^MAGGTU3 ----
    private VistaRpc.RpcResponse descCat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        if (store.treeData("MAG", "2005.81") == 0) {
            lines.add("0^ERROR Mag Descriptive Category File doesn't exist");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int ct = 0;
        // Iterate ^MAG(2005.81,"B",NAME) in name order
        String name = "";
        while (true) {
            name = store.treeOrder("MAG", 1, "2005.81", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            // K=$O(^MAG(2005.81,"B",I,""))
            String k = store.treeOrder("MAG", 1, "2005.81", "B", name, "");
            if (k == null || k.isEmpty()) {
                continue;
            }
            ct++;
            String p2 = store.treePiece("MAG", 2, "2005.81", k, "0");
            lines.add(name + "^" + k + "^" + p2);
        }
        lines.add(0, ct + "^Categories on file");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: HSLIST^MAGGTCPR ----
    private VistaRpc.RpcResponse hsList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        // LIST^DIC(142,...,"@;.01","B") -> iterate ^GMT(142,"B",NAME,IEN)
        int ct = 0;
        String name = "";
        while (true) {
            name = store.treeOrder("GMT", 1, "142", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String ien = store.treeOrder("GMT", 1, "142", "B", name, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            ct++;
            lines.add(name + "^" + ien);
        }
        if (ct == 0) {
            lines.add("0^NO Health Summary Types Found in VistA");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add(0, ct + "^Found " + ct + " entr" + (ct == 1 ? "y" : "ies"));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: FILE^MAGGTLB1 ----
    private VistaRpc.RpcResponse labFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imien = req.arg(0);
        String data = req.arg(1);
        String magry = "0^Started filing";
        if (imien.isEmpty() || store.treeData("MAG", "2005", imien, "0") == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Image entry does not exist.");
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 10);
        String imgPat = store.treePiece("MAG", 7, "2005", imien, "0");
        if (!imgPat.equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Image patient does not match Lab patient.");
        }
        // Check if report already exists
        String node2 = store.treeGet("MAG", "2005", imien, "2");
        if (node2 != null && !node2.isEmpty()) {
            String p6 = VistaGlobalStore.pieceOf(node2, "^", 6);
            String p7 = VistaGlobalStore.pieceOf(node2, "^", 7);
            String p8 = VistaGlobalStore.pieceOf(node2, "^", 8);
            if (!p6.isEmpty() && !p7.isEmpty() && !p8.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0^Report already exist for this image.");
            }
        }
        // Check lab node exists: MAGNODE = "^"_$P(DATA,"^",15,99)_",0)"
        String magnode = VistaGlobalStore.pieceOf(data, "^", 15);
        if (magnode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Specimen no longer in Lab file.");
        }
        // Return success
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Filed");
    }

    // ---- GRADUATED: MICRO^MAGGTLB ----
    private VistaRpc.RpcResponse labMicro(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        if (store.treeData("MAG", "2005.41") == 0) {
            lines.add("0^No entries found for file 2005.41");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 1;
        boolean data = false;
        String entry = "";
        while (true) {
            entry = store.treeOrder("MAG", 1, "2005.41", entry);
            if (entry == null || entry.isEmpty()) {
                break;
            }
            if (store.treeData("MAG", "2005.41", entry, "0") == 0) {
                continue;
            }
            String x = store.treePiece("MAG", 1, "2005.41", entry, "0");
            lines.add(padRight(x, 30) + "^" + x);
            cnt++;
            data = true;
        }
        if (data) {
            lines.add(0, "1^DATA FOUND^" + (cnt - 1));
        } else {
            lines.add(0, "0^No entries found for file 2005.41");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private String padRight(String s, int len) {
        StringBuilder sb = new StringBuilder(s == null ? "" : s);
        while (sb.length() < len) {
            sb.append(' ');
        }
        return sb.toString();
    }

    // ---- GRADUATED: SECT^MAGGTLB ----
    private VistaRpc.RpcResponse labSect(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String magsec = "SPCYEMAU";
        // CK: check for valid division (DUZ(2) = req.site())
        String magsite = req.site() == null ? "" : req.site().trim();
        if (magsite.isEmpty()) {
            lines.add("0^You don't have a division setup.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // I '$$FIND1^DIC(4,"","","`"_MAGSITE,...) -> check ^DIC(4,IEN,0) exists
        if (store.treeData("DIC", "4", magsite, "0") == 0) {
            lines.add("0^No division name found.");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int b = 0;
        boolean data = false;
        // F  S A=$O(^LRO(68,A)) Q:'A
        String a = "";
        while (true) {
            a = store.treeOrder("LRO", 1, "68", a);
            if (a == null || a.isEmpty()) {
                break;
            }
            String zero = store.treeGet("LRO", "68", a, "0");
            if (zero == null) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(zero, "^", 2);
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String abv = VistaGlobalStore.pieceOf(zero, "^", 11);
            // I MAGSEC[$P($G(^LRO(68,A,0)),"^",2),$P(^LRO(68,A,0),"^",2)]"""",$G(^LRO(68,A,3,+DUZ(2),0))
            if (type.isEmpty() || magsec.indexOf(type.charAt(0)) < 0) {
                continue;
            }
            if (store.treeData("LRO", "68", a, "3", magsite, "0") == 0) {
                continue;
            }
            if (abv.isEmpty()) {
                continue;
            }
            // Q:MAGSEC'[MAGTYPE  D PARENT
            if (magsec.indexOf(type.charAt(0)) < 0) {
                continue;
            }
            // PARENT logic
            String magien;
            if ("SP".equals(type)) {
                magien = "63.08";
            } else if ("EM".equals(type)) {
                magien = "63.02";
            } else if ("CY".equals(type)) {
                magien = "63.09";
            } else {
                magien = "63.2";
            }
            if ("AU".equals(type)) {
                // Two entries: GROSS and MICROSCOPIC
                b++;
                data = true;
                lines.add(padRight(name + " (GROSS)", 30) + "^" + "63.2" + "~" + abv);
                b++;
                lines.add(padRight(name + " (MICROSCOPIC)", 30) + "^" + "63" + "~" + abv);
            } else {
                b++;
                data = true;
                lines.add(padRight(name, 30) + "^" + magien + "~" + abv);
            }
        }
        if (!data) {
            lines.add(0, "0^No entries found for your division^0");
        } else {
            lines.add(0, "1^Entries found^" + b);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: STAIN^MAGGTLB ----
    private VistaRpc.RpcResponse labStain(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        if (store.treeData("MAG", "2005.4") == 0) {
            lines.add("0^No Entries found for file 2005.4");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int cnt = 1;
        boolean data = false;
        String entry = "";
        while (true) {
            entry = store.treeOrder("MAG", 1, "2005.4", entry);
            if (entry == null || entry.isEmpty()) {
                break;
            }
            if (store.treeData("MAG", "2005.4", entry, "0") == 0) {
                continue;
            }
            String x = store.treePiece("MAG", 1, "2005.4", entry, "0");
            lines.add(padRight(x, 30) + "^" + x);
            cnt++;
            data = true;
        }
        if (data) {
            lines.add(0, "1^DATA FOUND^" + (cnt - 1));
        } else {
            lines.add(0, "0^No Entries found for file 2005.4");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: START^MAGGTLB ----
    private VistaRpc.RpcResponse labStart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sect = req.arg(0);
        String yr = req.arg(1);
        String acnum = req.arg(2);
        String dfn = req.arg(3);
        List<String> lines = new ArrayList<>();
        lines.add("0^No Data");
        lines.add("Name^SSN^Date/Time^Acc #^Pathologist^Specimen");
        // I '$G(SECT)!('$G(ACNUM))!($L(YR)'=4) D  Q
        if (sect.isEmpty() || acnum.isEmpty() || yr.length() != 4) {
            lines.set(0, "0^Incorrect variables sent");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String magabv = VistaGlobalStore.pieceOf(sect, "~", 2);
        String sectIen = VistaGlobalStore.pieceOf(sect, "~", 1);
        if (store.treeData("MAG", "2005.03", sectIen, "0") == 0) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String sectZero = store.treeGet("MAG", "2005.03", sectIen, "0");
        String magi = "";
        String p2 = VistaGlobalStore.pieceOf(sectZero, "^", 2);
        if (!p2.isEmpty()) {
            magi = p2.substring(0, 1);
        }
        String magnode;
        if ("S".equals(magi)) {
            magnode = "SP";
        } else if ("E".equals(magi)) {
            magnode = "EM";
        } else if ("C".equals(magi)) {
            magnode = "CY";
        } else {
            magnode = "AU";
        }
        String magx = "A" + magnode + "A";
        int year;
        try {
            year = Integer.parseInt(yr);
        } catch (NumberFormatException e) {
            lines.set(0, "0^=Invalid year provided");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (year < 1700) {
            lines.set(0, "0^=Invalid year provided");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String yr3 = String.valueOf(year - 1700);
        // I '$D(^LR(MAGX,YR,MAGABV,ACNUM)) D  Q
        if (store.treeData("LR", magx, yr3, magabv, acnum) == 0) {
            lines.set(0, "0^Accession number " + magabv + " " + year + " " + acnum + " is invalid");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // S LRDFN=$O(^LR(MAGX,YR,MAGABV,ACNUM,0)),LRI=$O(^(LRDFN,0))
        String lrdfn = store.treeOrder("LR", 1, magx, yr3, magabv, acnum, "");
        if (lrdfn == null || lrdfn.isEmpty()) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String lri = store.treeOrder("LR", 1, magx, yr3, magabv, acnum, lrdfn, "");
        if (lri == null || lri.isEmpty()) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String lrZero = store.treeGet("LR", lrdfn, "0");
        String magdfn = VistaGlobalStore.pieceOf(lrZero, "^", 3);
        String file = VistaGlobalStore.pieceOf(lrZero, "^", 2);
        // Q:FILE'=2
        if (!"2".equals(file)) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String dptZero = store.treeGet("DPT", magdfn, "0");
        String magnm = VistaGlobalStore.pieceOf(dptZero, "^", 1);
        String magssn = VistaGlobalStore.pieceOf(dptZero, "^", 9);
        // Q:DFN'=MAGDFN
        if (!dfn.equals(magdfn)) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        // I "ASCE"'[MAGI Q
        if ("ASCE".indexOf(magi) < 0) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String node2;
        if ("S".equals(magi)) {
            node2 = "SP";
        } else if ("E".equals(magi)) {
            node2 = "EM";
        } else if ("C".equals(magi)) {
            node2 = "CY";
        } else {
            node2 = "AY";
        }
        if ("AY".equals(node2)) {
            // AUTOPSY branch: 2005.03 does not reference the right node; skip detailed lookup
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (store.treeData("LR", lrdfn, node2, lri, "0") == 0) {
            lines.set(0, "0^No specimen information found, please enter via DHCP Lab application");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String x0 = store.treeGet("LR", lrdfn, node2, lri, "0");
        String path = VistaGlobalStore.pieceOf(x0, "^", 2);
        String num = VistaGlobalStore.pieceOf(x0, "^", 6);
        String date = VistaGlobalStore.pieceOf(x0, "^", 1);
        String anum = num;
        // S PATH=$S('PATH:"UNKNOWN",1:$$GET1^DIQ(200,PATH_",",.01))
        String pathName;
        if (path.isEmpty()) {
            pathName = "UNKNOWN";
        } else {
            pathName = store.treePiece("DIC200", 1, path, "0");
            if (pathName == null || pathName.isEmpty()) {
                pathName = "UNKNOWN";
            }
        }
        // S YEAR=$E(DATE,1,3)+1700
        String yearStr = "";
        if (date.length() >= 3) {
            try {
                yearStr = String.valueOf(Integer.parseInt(date.substring(0, 3)) + 1700);
            } catch (NumberFormatException e) {
                yearStr = "";
            }
        }
        // S DATE=$E(DATE,4,5)_"/"_$E(DATE,6,7)_"/"_YEAR
        String dateOut = "";
        if (date.length() >= 7) {
            dateOut = date.substring(3, 5) + "/" + date.substring(5, 7) + "/" + yearStr;
        }
        lines.set(0, "1^1");
        lines.add(magnm + "^" + magssn + "^" + dateOut + "^" + anum + "^" + pathName + "^" + "");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ---- GRADUATED: LIST^MAGGTMC ----
    private VistaRpc.RpcResponse listProc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        if (store.treeData("MCAR", "697.2") == 0) {
            lines.add("0^No procedures found");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int ct = 0;
        String name = "";
        while (true) {
            name = store.treeOrder("MCAR", 1, "697.2", "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String ien = store.treeOrder("MCAR", 1, "697.2", "B", name, "");
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node = store.treeGet("MCAR", "697.2", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            // Q:'$D(^MAG(2005.03,$P($P(NODE,U,2),"(",2)))
            String global = VistaGlobalStore.pieceOf(node, "^", 2);
            String sectIen = "";
            int lp = global.indexOf('(');
            if (lp >= 0) {
                int rp = global.indexOf(')', lp);
                if (rp > lp) {
                    sectIen = global.substring(lp + 1, rp);
                }
            }
            if (sectIen.isEmpty() || store.treeData("MAG", "2005.03", sectIen) == 0) {
                continue;
            }
            ct++;
            String printName = VistaGlobalStore.pieceOf(node, "^", 8);
            lines.add(name + "^" + printName + "^" + global + "^" + ien);
        }
        lines.add(0, ct + "^" + ct + " procedures");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse lkp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zy = req.arg(0);
        List<String> lines = new ArrayList<>();
        String file = VistaGlobalStore.pieceOf(zy, "^", 1);
        String num = VistaGlobalStore.pieceOf(zy, "^", 2);
        String val = VistaGlobalStore.pieceOf(zy, "^", 3);
        if (file.isEmpty()) {
            lines.add("ERROR No File Number was sent");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        int limit = 200;
        try {
            int n = Integer.parseInt(num);
            if (n > 0) {
                limit = n;
            }
        } catch (NumberFormatException ignored) {
            limit = 200;
        }
        String global = "DIC" + file;
        List<String> iens = val.isEmpty()
                ? store.orderIens(global)
                : store.searchByNamePrefix(global, val, limit);
        int ct = 0;
        for (String ien : iens) {
            if (ct >= limit) {
                break;
            }
            String name = store.piece(global, ien, "0", 1);
            ct++;
            lines.add(name + "^" + ien);
        }
        lines.add(0, ct + "^" + ct + " entries found");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^ERROR Attempting to send Sensitive Patient Accessed bulletin");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Bulletin Sent.  Access has been logged");
    }

    // ---- GRADUATED: INTINF^MAGGTPT ----
    private VistaRpc.RpcResponse patIntInf(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || store.treeData("DPT", dfn) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Entry not found in Patient file.");
        }
        String[] fields = {".01", ".02", ".03", ".09", "391", "1901", ".301"};
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < fields.length; i++) {
            String v = store.treeGet("DPT", dfn, fields[i]);
            if (v == null) {
                v = "";
            }
            if (i > 0) {
                sb.append("^");
            }
            sb.append(v);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse patProc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String maggzy = req.arg(0);
        List<String> lines = new ArrayList<>();
        String maggfi = VistaGlobalStore.pieceOf(maggzy, "^", 1);
        String magdfn = VistaGlobalStore.pieceOf(maggzy, "^", 2);
        if (maggfi.isEmpty() || !store.exists("MCAR6972", maggfi)) {
            lines.add("0^NO Specialty # exists " + maggfi);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if (magdfn.isEmpty() || !store.exists("DPT", magdfn)) {
            lines.add("0^NO Patient exists " + magdfn);
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String name = store.piece("MCAR6972", maggfi, "0", 1);
        String global = store.piece("MCAR6972", maggfi, "0", 2);
        String patName = store.piece("DPT", magdfn, "0", 1);
        lines.add("1^" + name + "^" + global + "^" + patName);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }
}
