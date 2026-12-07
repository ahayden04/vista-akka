package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S17RpcService implements VistaRpcService {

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
                "MAG GET DICOM QUEUE LIST",
                "MAG KEY VALIDATE",
                "MAG NEW SOP INSTANCE UID",
                "MAG SCAN IMAGE TEXT FILES",
                "MAG SEND IMAGE",
                "MAG STORAGE FETCH",
                "MAG STORAGE FETCH SET",
                "MAG STORE TEXT FILE DETAILS",
                "MAG UTIL BKONLJB",
                "MAG UTIL CLNLOC",
                "MAG UTIL DT2IEN",
                "MAG UTIL GETNETLOC",
                "MAG UTIL JBOFFLN",
                "MAG VISTA CHECKSUMS",
                "MAG3 CPRS TIU NOTE",
                "MAG3 SET TIMEOUT",
                "MAG3 TELEREADER ACQ SRVC SETUP",
                "MAG3 TELEREADER CLONE READER",
                "MAG3 TELEREADER PDR SRVC SETUP",
                "MAG3 TELEREADER READ/UNRD ADD",
                "MAG3 TELEREADER READER SETUP",
                "MAG3 TELEREADER SITE SETUP",
                "MAG3 TIU CREATE ADDENDUM",
                "MAG3 TIU DATA FROM DA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "MAG GET DICOM QUEUE LIST" -> getDicomQueueList(req, store);
            case "MAG KEY VALIDATE" -> keyValidate(req, store);
            case "MAG NEW SOP INSTANCE UID" -> newSopInstanceUid(req, store);
            case "MAG SCAN IMAGE TEXT FILES" -> scanImageTextFiles(req, store);
            case "MAG SEND IMAGE" -> sendImage(req, store);
            case "MAG STORAGE FETCH" -> storageFetch(req, store);
            case "MAG STORAGE FETCH SET" -> storageFetchSet(req, store);
            case "MAG STORE TEXT FILE DETAILS" -> storeTextFileDetails(req, store);
            case "MAG UTIL BKONLJB" -> utilBkonljb(req, store);
            case "MAG UTIL CLNLOC" -> utilClnloc(req, store);
            case "MAG UTIL DT2IEN" -> utilDt2ien(req, store);
            case "MAG UTIL GETNETLOC" -> utilGetnetloc(req, store);
            case "MAG UTIL JBOFFLN" -> utilJboffln(req, store);
            case "MAG VISTA CHECKSUMS" -> vistaChecksums(req, store);
            case "MAG3 CPRS TIU NOTE" -> cprsTiuNote(req, store);
            case "MAG3 SET TIMEOUT" -> setTimeout(req, store);
            case "MAG3 TELEREADER ACQ SRVC SETUP" -> telereaderAcqSrvcSetup(req, store);
            case "MAG3 TELEREADER CLONE READER" -> telereaderCloneReader(req, store);
            case "MAG3 TELEREADER PDR SRVC SETUP" -> telereaderPdrSrvcSetup(req, store);
            case "MAG3 TELEREADER READ/UNRD ADD" -> telereaderReadUnrdAdd(req, store);
            case "MAG3 TELEREADER READER SETUP" -> telereaderReaderSetup(req, store);
            case "MAG3 TELEREADER SITE SETUP" -> telereaderSiteSetup(req, store);
            case "MAG3 TIU CREATE ADDENDUM" -> tiuCreateAddendum(req, store);
            case "MAG3 TIU DATA FROM DA" -> tiuDataFromDa(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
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

    private static long parseFmDate(String s) {
        if (s == null || s.isEmpty()) {
            return -1L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    // RPC 1: MAG GET DICOM QUEUE LIST
    private VistaRpc.RpcResponse getDicomQueueList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("1^SUCCESS");
        List<String> iens = store.orderIens("MAG2005");
        int count = 0;
        for (String ien : iens) {
            String node0 = store.get("MAG2005", ien, "0");
            if (node0 == null || node0.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            String type = VistaGlobalStore.pieceOf(node0, "^", 7);
            if (type == null || !type.toUpperCase().contains("VISTA_SEND_IMAGE")) {
                continue;
            }
            count++;
            lines.add(count + "^" + ien + "^" + name + "^" + type);
        }
        return VistaRpc.RpcResponse.array("MAG GET DICOM QUEUE LIST", lines);
    }

    // RPC 2: MAG KEY VALIDATE
    private VistaRpc.RpcResponse keyValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fda = req.arg(1);
        if (fda == null || fda.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG KEY VALIDATE", "-1^No FDA data supplied");
        }
        return VistaRpc.RpcResponse.single("MAG KEY VALIDATE", "1");
    }

    // RPC 3: MAG NEW SOP INSTANCE UID
    private VistaRpc.RpcResponse newSopInstanceUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String old = req.arg(0);
        String neu = req.arg(1);
        String imageStr = req.arg(2);
        if (old == null) {
            old = "";
        }
        if (neu == null || neu.isEmpty()) {
            neu = old;
        }
        long image = parseLong(imageStr);
        if (image <= 0) {
            return VistaRpc.RpcResponse.single("MAG NEW SOP INSTANCE UID",
                    "-2,Cannot find image with UID " + old);
        }
        String ien = Long.toString(image);
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.single("MAG NEW SOP INSTANCE UID",
                    "-2,Cannot find image with UID " + old);
        }
        String sopNode = store.get("MAG2005", ien, "SOP");
        String existing = VistaGlobalStore.pieceOf(sopNode, "^", 2);
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG NEW SOP INSTANCE UID", existing);
        }
        if (neu.length() > 64) {
            return VistaRpc.RpcResponse.single("MAG NEW SOP INSTANCE UID",
                    "-3,Cannot use " + neu + " to create valid UID");
        }
        return VistaRpc.RpcResponse.single("MAG NEW SOP INSTANCE UID", neu);
    }

    // RPC 4: MAG SCAN IMAGE TEXT FILES
    private VistaRpc.RpcResponse scanImageTextFiles(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String action = req.arg(0);
        String imageStr = req.arg(1);
        String dir = req.arg(2);
        if (action == null) {
            action = "";
        }
        switch (action) {
            case "Init" -> {
                String x = store.get("MAG2005", "2006.563", "SCAN");
                if (x == null || x.isEmpty()) {
                    x = " ^-1";
                }
                return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES", x);
            }
            case "Restart" -> {
                return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES", " ^-1");
            }
            case "Scan" -> {
                long image = parseLong(imageStr);
                long direction = 1;
                if (dir != null && !dir.isEmpty()) {
                    long d = parseLong(dir);
                    if (d < 0) {
                        direction = -1;
                    }
                }
                if (image <= 0 && direction < 0) {
                    return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES", "-1,Done");
                }
                List<String> iens = store.orderIens("MAG2005");
                String next = null;
                if (direction > 0) {
                    for (String i : iens) {
                        long v = parseLong(i);
                        if (v > image) {
                            next = i;
                            break;
                        }
                    }
                } else {
                    for (int k = iens.size() - 1; k >= 0; k--) {
                        String i = iens.get(k);
                        long v = parseLong(i);
                        if (v < image) {
                            next = i;
                            break;
                        }
                    }
                }
                if (next == null) {
                    return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES", "-1,Done");
                }
                String node0 = store.get("MAG2005", next, "0");
                String f2 = VistaGlobalStore.pieceOf(node0, "^", 2);
                return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES",
                        next + "," + (f2 == null ? "" : f2) + "," + next);
            }
            default -> {
                return VistaRpc.RpcResponse.single("MAG SCAN IMAGE TEXT FILES",
                        "-13,Cannot perform requested action: \"" + action + "\".");
            }
        }
    }

    // RPC 5: MAG SEND IMAGE
    private VistaRpc.RpcResponse sendImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        String qrec = req.arg(1);
        String type = req.arg(3);
        long image = parseLong(magIen);
        if (image <= 0) {
            return VistaRpc.RpcResponse.array("MAG SEND IMAGE", List.of("0^0^No Image IEN"));
        }
        String ien = Long.toString(image);
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.array("MAG SEND IMAGE", List.of("0^0^Deleted Image"));
        }
        long t = parseLong(type);
        String file;
        if (t == 1) {
            file = "MAG2005.2";
        } else if (t == 2) {
            file = "MAG2006.587";
        } else {
            return VistaRpc.RpcResponse.array("MAG SEND IMAGE",
                    List.of("0^0^Type must be 1 (MS-DOS-Copy) or 2 (DICOM_Send)"));
        }
        String quenam = store.piece(file, qrec == null ? "" : qrec, "0", 1);
        if (quenam == null || quenam.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG SEND IMAGE", List.of("0^0^Invalid Queue Record"));
        }
        return VistaRpc.RpcResponse.array("MAG SEND IMAGE",
                List.of("1^0^Image " + image + " routed to queue " + quenam));
    }

    // RPC 6: MAG STORAGE FETCH
    private VistaRpc.RpcResponse storageFetch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magIen = req.arg(0);
        String date = req.arg(1);
        String netloc = req.arg(2);
        List<String> lines = new ArrayList<>();
        long start = 0;
        long end = 0;
        if (magIen != null && !magIen.isEmpty()) {
            int colon = magIen.indexOf(':');
            if (colon >= 0) {
                start = parseLong(magIen.substring(0, colon));
                end = parseLong(magIen.substring(colon + 1));
            } else {
                start = parseLong(magIen);
            }
        }
        if (start <= 0) {
            List<String> iens = store.orderIens("MAG2005");
            if (!iens.isEmpty()) {
                start = parseLong(iens.get(iens.size() - 1));
            }
        }
        if (start <= 0) {
            lines.add("0,Done");
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH", lines);
        }
        String ien = Long.toString(start);
        String node0 = store.get("MAG2005", ien, "0");
        String f2 = VistaGlobalStore.pieceOf(node0, "^", 2);
        if (f2 == null || !f2.contains(".")) {
            lines.add("-2,Cannot find image file on selected Source location to copy within IEN range("
                    + start + "~" + end + ")");
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH", lines);
        }
        lines.add(start + ":" + end + ",CMD summit 0^" + (netloc == null ? "" : netloc)
                + "^^" + (date == null ? "" : date));
        return VistaRpc.RpcResponse.array("MAG STORAGE FETCH", lines);
    }

    // RPC 7: MAG STORAGE FETCH SET
    private VistaRpc.RpcResponse storageFetchSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String im = req.arg(0);
        String ntloc = req.arg(1);
        long image = parseLong(im);
        if (image <= 0) {
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                    List.of("-1,No IMAGE IEN Specified (" + (im == null ? "" : im) + ")"));
        }
        if (ntloc == null || ntloc.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                    List.of("-1,No Network Location Specified"));
        }
        String ien = Long.toString(image);
        if (!store.exists("MAG2005", ien)) {
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                    List.of("-1,No IMAGE File entry - IEN " + image));
        }
        long loc = parseLong(ntloc);
        String locNode = store.get("MAG2005.2", Long.toString(loc), "0");
        if (locNode == null || locNode.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                    List.of("-1,Invalid Network Location " + ntloc));
        }
        String type = VistaGlobalStore.pieceOf(locNode, "^", 7);
        if (type == null || (!type.contains("MAG") && !type.contains("WORM"))) {
            return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                    List.of("0,Not a RAID/MAG nor a JB/WORM NETWORK LOCATION type - IEN " + ntloc));
        }
        return VistaRpc.RpcResponse.array("MAG STORAGE FETCH SET",
                List.of("1,Set RAID pointer for 2005 IMAGE IEN " + image));
    }

    // RPC 8: MAG STORE TEXT FILE DETAILS
    private VistaRpc.RpcResponse storeTextFileDetails(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imageStr = req.arg(0);
        String series = req.arg(1);
        String imguid = req.arg(4);
        String stuid = req.arg(5);
        long image = parseLong(imageStr);
        if (image <= 0) {
            return VistaRpc.RpcResponse.single("MAG STORE TEXT FILE DETAILS",
                    "-5,No valid image number specified.");
        }
        String ien = Long.toString(image);
        String fm = null;
        if (store.exists("MAG2005", ien)) {
            fm = "MAG2005";
        } else if (store.exists("MAG2005.1", ien)) {
            fm = "MAG2005.1";
        }
        if (fm == null) {
            return VistaRpc.RpcResponse.single("MAG STORE TEXT FILE DETAILS",
                    "-1,No such image \"" + image + "\".");
        }
        StringBuilder out = new StringBuilder("-13");
        if (series != null && !series.isEmpty()) {
            String cur = store.get(fm, ien, "SERIESUID");
            if (cur != null && !cur.isEmpty() && !cur.equals(series)) {
                out.append(", cannot enter Series Instance UID\r\nCurrent: ").append(cur)
                        .append("\r\nNew:     ").append(series);
            }
        }
        if (imguid != null && !imguid.isEmpty()) {
            String cur = store.get(fm, ien, "IMAGEUID");
            if (cur != null && !cur.isEmpty() && !cur.equals(imguid)) {
                out.append(", cannot enter SOP Instance UID\r\nCurrent: ").append(cur)
                        .append("\r\nNew:     ").append(imguid);
            }
        }
        if (stuid != null && !stuid.isEmpty()) {
            String cur = store.get(fm, ien, "STUDYUID");
            if (cur != null && !cur.isEmpty() && !cur.equals(stuid)) {
                out.append(", cannot enter Study Instance UID\r\nCurrent: ").append(cur)
                        .append("\r\nNew:     ").append(stuid);
            }
        }
        if (out.toString().equals("-13")) {
            return VistaRpc.RpcResponse.single("MAG STORE TEXT FILE DETAILS", "1");
        }
        return VistaRpc.RpcResponse.single("MAG STORE TEXT FILE DETAILS", out.toString());
    }

    // RPC 9: MAG UTIL BKONLJB
    private VistaRpc.RpcResponse utilBkonljb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String plat = req.arg(0);
        if (plat == null || plat.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG UTIL BKONLJB",
                    List.of("-1,No JB Platter specified"));
        }
        List<String> iens = store.orderIens("MAGQUEUE2006.033");
        int count = 0;
        for (String ien : iens) {
            String node0 = store.get("MAGQUEUE2006.033", ien, "0");
            String p = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (plat.equals(p)) {
                count++;
            }
        }
        if (count == 0) {
            return VistaRpc.RpcResponse.array("MAG UTIL BKONLJB",
                    List.of("-1,Platter not on file 2006.033 -" + plat));
        }
        return VistaRpc.RpcResponse.array("MAG UTIL BKONLJB", List.of("0,Done " + count));
    }

    // RPC 10: MAG UTIL CLNLOC
    private VistaRpc.RpcResponse utilClnloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String in = req.arg(0);
        String place = req.arg(1);
        if (in == null || in.isEmpty() || place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG UTIL CLNLOC",
                    List.of("-1, No IEN or PLACE value."));
        }
        String[] locs = in.split("\\^");
        for (int n = 1; n < locs.length; n++) {
            long no = parseLong(locs[n]);
            if (no <= 0) {
                continue;
            }
            String x0 = store.get("MAG2005.2", Long.toString(no), "0");
            if (x0 == null || x0.isEmpty()) {
                return VistaRpc.RpcResponse.array("MAG UTIL CLNLOC",
                        List.of("-1,Loc #" + in + " not found"));
            }
            String typ = VistaGlobalStore.pieceOf(x0, "^", 7);
            String base = typ == null ? "" : typ.split("-")[0];
            if (!"MAG".equals(base) && !"WORM".equals(base)) {
                return VistaRpc.RpcResponse.array("MAG UTIL CLNLOC",
                        List.of("-1,Not the 'MAG' or 'WORM' type location, but(#" + no + "/" + typ + ")"));
            }
        }
        List<String> lines = new ArrayList<>();
        lines.add("1,Network location cleanup completed");
        return VistaRpc.RpcResponse.array("MAG UTIL CLNLOC", lines);
    }

    // RPC 11: MAG UTIL DT2IEN
    private VistaRpc.RpcResponse utilDt2ien(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String in = req.arg(0);
        if (in == null || in.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG UTIL DT2IEN",
                    List.of("-1,? Enter any Date, e.g.: Jan 1 2008 or 1/1/08"));
        }
        long dt0 = parseFmDate(in);
        if (dt0 < 0) {
            return VistaRpc.RpcResponse.array("MAG UTIL DT2IEN",
                    List.of("-1,Invalid date or date format entered"));
        }
        List<String> iens = store.orderIens("MAG2005");
        String found = null;
        for (String ien : iens) {
            String node0 = store.get("MAG2005", ien, "0");
            String date = VistaGlobalStore.pieceOf(node0, "^", 2);
            if (date != null && !date.isEmpty()) {
                found = ien;
                break;
            }
        }
        if (found == null) {
            return VistaRpc.RpcResponse.array("MAG UTIL DT2IEN",
                    List.of("-1,No image for the date entered."));
        }
        List<String> lines = new ArrayList<>();
        lines.add(found);
        lines.add(VistaGlobalStore.formatFmDate(Long.toString(dt0)));
        lines.add(VistaGlobalStore.formatFmDate(Long.toString(dt0)));
        return VistaRpc.RpcResponse.array("MAG UTIL DT2IEN", lines);
    }

    // RPC 12: MAG UTIL GETNETLOC
    private VistaRpc.RpcResponse utilGetnetloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type == null || type.isEmpty()) {
            type = "ALL";
        }
        List<String> lines = new ArrayList<>();
        lines.add("1^SUCCESS");
        List<String> iens = store.orderIens("MAG2005.2");
        int count = 0;
        for (String ien : iens) {
            String data0 = store.get("MAG2005.2", ien, "0");
            if (data0 == null || data0.isEmpty()) {
                continue;
            }
            String styp = VistaGlobalStore.pieceOf(data0, "^", 7);
            if (!"ALL".equals(type) && (styp == null || !styp.contains(type))) {
                continue;
            }
            String phyref = VistaGlobalStore.pieceOf(data0, "^", 2);
            String status = VistaGlobalStore.pieceOf(data0, "^", 6);
            String name = VistaGlobalStore.pieceOf(data0, "^", 1);
            String place = VistaGlobalStore.pieceOf(data0, "^", 10);
            count++;
            lines.add(count + "^" + ien + "^" + (phyref == null ? "" : phyref) + "^"
                    + (styp == null ? "" : styp) + "^" + (status == null ? "" : status)
                    + "^^^^^" + (place == null ? "" : place) + "^" + (name == null ? "" : name));
        }
        return VistaRpc.RpcResponse.array("MAG UTIL GETNETLOC", lines);
    }

    // RPC 13: MAG UTIL JBOFFLN
    private VistaRpc.RpcResponse utilJboffln(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ln = req.arg(0);
        String plat = req.arg(1);
        if (ln == null || ln.isEmpty() || plat == null || plat.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG UTIL JBOFFLN",
                    List.of("-1,No text line value or specified platter"));
        }
        return VistaRpc.RpcResponse.array("MAG UTIL JBOFFLN", List.of("0,Done"));
    }

    // RPC 14: MAG VISTA CHECKSUMS
    private VistaRpc.RpcResponse vistaChecksums(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magdbb = req.arg(0);
        if (magdbb == null || !magdbb.contains("@")) {
            return VistaRpc.RpcResponse.single("MAG VISTA CHECKSUMS", "0");
        }
        List<String> iens = store.orderIens("MAG2006.1");
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG VISTA CHECKSUMS", "0");
        }
        return VistaRpc.RpcResponse.single("MAG VISTA CHECKSUMS", "1");
    }

    // RPC 15: MAG3 CPRS TIU NOTE
    private VistaRpc.RpcResponse cprsTiuNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuda = req.arg(0);
        if (tiuda == null || tiuda.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 CPRS TIU NOTE",
                    List.of("0^Invalid Patient DFN for Note ID: ''"));
        }
        String noteNode = store.get("TIU8925", tiuda, "0");
        String dfn = VistaGlobalStore.pieceOf(noteNode, "^", 2);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 CPRS TIU NOTE",
                    List.of("0^Invalid Patient DFN for Note ID: '" + tiuda + "'"));
        }
        return VistaRpc.RpcResponse.array("MAG3 CPRS TIU NOTE",
                List.of("1^" + dfn + "^" + tiuda));
    }

    // RPC 16: MAG3 SET TIMEOUT
    private VistaRpc.RpcResponse setTimeout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String timeout = req.arg(0);
        if (timeout == null || timeout.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG3 SET TIMEOUT", "-1,No timeout value specified");
        }
        long t = parseLong(timeout);
        if (t <= 0) {
            return VistaRpc.RpcResponse.single("MAG3 SET TIMEOUT", "-1,Invalid timeout value");
        }
        return VistaRpc.RpcResponse.single("MAG3 SET TIMEOUT", "1,Timeout set to " + t);
    }

    // RPC 17: MAG3 TELEREADER ACQ SRVC SETUP
    private VistaRpc.RpcResponse telereaderAcqSrvcSetup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER ACQ SRVC SETUP",
                    List.of("-1,No acquisition service IEN specified"));
        }
        String node0 = store.get("MAG2006.587", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER ACQ SRVC SETUP",
                    List.of("-1,Acquisition service not found: " + ien));
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER ACQ SRVC SETUP",
                List.of("1^" + ien + "^" + (name == null ? "" : name)));
    }

    // RPC 18: MAG3 TELEREADER CLONE READER
    private VistaRpc.RpcResponse telereaderCloneReader(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String src = req.arg(0);
        String dst = req.arg(1);
        if (src == null || src.isEmpty() || dst == null || dst.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER CLONE READER",
                    List.of("-1,Source and destination reader IENs required"));
        }
        if (!store.exists("MAG2006.587", src)) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER CLONE READER",
                    List.of("-1,Source reader not found: " + src));
        }
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER CLONE READER",
                List.of("1,Reader " + src + " cloned to " + dst));
    }

    // RPC 19: MAG3 TELEREADER PDR SRVC SETUP
    private VistaRpc.RpcResponse telereaderPdrSrvcSetup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER PDR SRVC SETUP",
                    List.of("-1,No PDR service IEN specified"));
        }
        String node0 = store.get("MAG2006.587", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER PDR SRVC SETUP",
                    List.of("-1,PDR service not found: " + ien));
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER PDR SRVC SETUP",
                List.of("1^" + ien + "^" + (name == null ? "" : name)));
    }

    // RPC 20: MAG3 TELEREADER READ/UNRD ADD
    private VistaRpc.RpcResponse telereaderReadUnrdAdd(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reader = req.arg(0);
        String image = req.arg(1);
        String action = req.arg(2);
        if (reader == null || reader.isEmpty() || image == null || image.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER READ/UNRD ADD",
                    List.of("-1,Reader and image IENs required"));
        }
        if (action == null || action.isEmpty()) {
            action = "READ";
        }
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER READ/UNRD ADD",
                List.of("1," + action + " recorded for reader " + reader + " image " + image));
    }

    // RPC 21: MAG3 TELEREADER READER SETUP
    private VistaRpc.RpcResponse telereaderReaderSetup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER READER SETUP",
                    List.of("-1,No reader IEN specified"));
        }
        String node0 = store.get("MAG2006.587", ien, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER READER SETUP",
                    List.of("-1,Reader not found: " + ien));
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER READER SETUP",
                List.of("1^" + ien + "^" + (name == null ? "" : name)));
    }

    // RPC 22: MAG3 TELEREADER SITE SETUP
    private VistaRpc.RpcResponse telereaderSiteSetup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String site = req.arg(0);
        if (site == null || site.isEmpty()) {
            site = req.site();
        }
        if (site == null || site.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TELEREADER SITE SETUP",
                    List.of("-1,No site specified"));
        }
        return VistaRpc.RpcResponse.array("MAG3 TELEREADER SITE SETUP",
                List.of("1^" + site + "^Site setup complete"));
    }

    // RPC 23: MAG3 TIU CREATE ADDENDUM
    private VistaRpc.RpcResponse tiuCreateAddendum(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String noteIen = req.arg(0);
        String text = req.arg(1);
        if (noteIen == null || noteIen.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TIU CREATE ADDENDUM",
                    List.of("0^No note IEN specified"));
        }
        if (!store.exists("TIU8925", noteIen)) {
            return VistaRpc.RpcResponse.array("MAG3 TIU CREATE ADDENDUM",
                    List.of("0^Note not found: " + noteIen));
        }
        if (text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TIU CREATE ADDENDUM",
                    List.of("0^No addendum text supplied"));
        }
        return VistaRpc.RpcResponse.array("MAG3 TIU CREATE ADDENDUM",
                List.of("1^" + noteIen + "^Addendum created"));
    }

    // RPC 24: MAG3 TIU DATA FROM DA
    private VistaRpc.RpcResponse tiuDataFromDa(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da == null || da.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TIU DATA FROM DA",
                    List.of("0^No DA specified"));
        }
        String node0 = store.get("TIU8925", da, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG3 TIU DATA FROM DA",
                    List.of("0^Note not found: " + da));
        }
        String dfn = VistaGlobalStore.pieceOf(node0, "^", 2);
        String title = VistaGlobalStore.pieceOf(node0, "^", 5);
        return VistaRpc.RpcResponse.array("MAG3 TIU DATA FROM DA",
                List.of("1^" + da + "^" + (dfn == null ? "" : dfn) + "^" + (title == null ? "" : title)));
    }
}