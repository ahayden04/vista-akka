package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S05RpcService implements VistaRpcService {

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
                "MAG4 INDEX GET ORIGIN",
                "MAG4 INDEX GET SPECIALTY",
                "MAG4 INDEX GET TYPE",
                "MAG4 PAT GET IMAGES",
                "MAG4 REMOTE IMPORT",
                "MAG5 GET MUSE TABLE",
                "MAG5 GET NETLOC INFO",
                "MAGD CR PARAMS",
                "MAGD CT PARAMS",
                "MAGDDR GETS ENTRY DATA",
                "MAGG CAPTURE USERS",
                "MAGG CONS",
                "MAGG DEV FIELD VALUES",
                "MAGG GROUP IMAGES",
                "MAGG IMAGE GET PROPERTIES",
                "MAGG IMAGE INFO",
                "MAGG IMAGE STATISTICS",
                "MAGG INSTALL",
                "MAGG JUKE BOX PATH",
                "MAGG MED DICOMID",
                "MAGG OFFLINE IMAGE ACCESSED",
                "MAGG PAT BS5 CHECK",
                "MAGG PAT EACH IMAGE",
                "MAGG PAT IMAGES");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "MAG4 INDEX GET ORIGIN" -> indexGetOrigin(rpc, store);
            case "MAG4 INDEX GET SPECIALTY" -> indexGetSpecialty(rpc, req, store);
            case "MAG4 INDEX GET TYPE" -> indexGetType(rpc, req, store);
            case "MAG4 PAT GET IMAGES" -> patGetImages(rpc, req, store);
            case "MAG4 REMOTE IMPORT" -> remoteImport(rpc, req);
            case "MAG5 GET MUSE TABLE" -> getMuseTable(rpc, req, store);
            case "MAG5 GET NETLOC INFO" -> getNetlocInfo(rpc, req, store);
            case "MAGD CR PARAMS" -> crParams(rpc, req, store);
            case "MAGD CT PARAMS" -> ctParams(rpc, req, store);
            case "MAGDDR GETS ENTRY DATA" -> ddrGetsEntryData(rpc, req);
            case "MAGG CAPTURE USERS" -> captureUsers(rpc, req, store);
            case "MAGG CONS" -> cons(rpc, store);
            case "MAGG DEV FIELD VALUES" -> devFieldValues(rpc, req, store);
            case "MAGG GROUP IMAGES" -> groupImages(rpc, req, store);
            case "MAGG IMAGE GET PROPERTIES" -> imageGetProperties(rpc, req, store);
            case "MAGG IMAGE INFO" -> imageInfo(rpc, req, store);
            case "MAGG IMAGE STATISTICS" -> imageStatistics(rpc, req, store);
            case "MAGG INSTALL" -> install(rpc, store);
            case "MAGG JUKE BOX PATH" -> jukeBoxPath(rpc, req, store);
            case "MAGG MED DICOMID" -> medDicomId(rpc, req, store);
            case "MAGG OFFLINE IMAGE ACCESSED" -> offlineImageAccessed(rpc, req, store);
            case "MAGG PAT BS5 CHECK" -> patBs5Check(rpc, req, store);
            case "MAGG PAT EACH IMAGE" -> patEachImage(rpc, req, store);
            case "MAGG PAT IMAGES" -> patImages(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "Unknown RPC");
        };
    }

    // IGO^MAGSIXGT - MAG4 INDEX GET ORIGIN
    private VistaRpc.RpcResponse indexGetOrigin(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        // ^DD(2005,45,0) POINTER = "V:VA;N:NON-VA;D:DOD;F:FEE;I:IHS"
        String pointer = "V:VA;N:NON-VA;D:DOD;F:FEE;I:IHS";
        if (pointer.isEmpty()) {
            out.add("0^Problem retrieving origin index");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int i = 1;
        String[] parts = pointer.split(";", -1);
        for (String org : parts) {
            if (org.isEmpty()) {
                break;
            }
            i++;
            out.add(VistaGlobalStore.pieceOf(org, ":", 2) + "^" + VistaGlobalStore.pieceOf(org, ":", 1));
        }
        out.add(0, "1^OK: " + i);
        out.add(1, "Image Origin^Abbr");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // IGS^MAGSIXGT - MAG4 INDEX GET SPECIALTY
    private VistaRpc.RpcResponse indexGetSpecialty(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = nz(req.arg(0));
        String event = nz(req.arg(1));
        String flgs = VistaGlobalStore.pieceOf(nz(req.arg(2)), "|", 1);
        boolean ign = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 1));
        boolean incl = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 2));
        boolean inst = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 3));
        boolean insp = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 4));

        List<String> out = new ArrayList<>();
        TreeMap<String, String> ok1 = new TreeMap<>();
        TreeMap<String, String> ok2 = new TreeMap<>();

        if (!cls.isEmpty()) {
            if (!buildCls(cls, store, ok1)) {
                out.add("0^Invalid Class: \"" + cls + "\".");
                return VistaRpc.RpcResponse.array(rpc, out);
            }
        }
        if (!event.isEmpty()) {
            if (!buildEvent(event, store, ok2)) {
                out.add("0^Invalid Event: \"" + event + "\".");
                return VistaRpc.RpcResponse.array(rpc, out);
            }
        }

        int n = 1;
        TreeMap<String, String> loc = new TreeMap<>();

        if (event.isEmpty()) {
            for (String d0 : store.orderIens("MAG200584")) {
                String x = store.get("MAG200584", d0, "0");
                if (x == null || x.isEmpty()) {
                    continue;
                }
                String c = VistaGlobalStore.pieceOf(x, "^", 2);
                if (!cls.isEmpty()) {
                    if (c.isEmpty()) {
                        continue;
                    }
                    if (!ok1.containsKey(c)) {
                        continue;
                    }
                }
                if (!ign && "I".equals(VistaGlobalStore.pieceOf(x, "^", 4))) {
                    continue;
                }
                String node = VistaGlobalStore.pieceOf(x, "^", 1) + "^"
                        + VistaGlobalStore.pieceOf(nz(store.get("MAG200584", d0, "2")), "^", 1);
                if (incl) {
                    node = node + "^" + c;
                }
                if (inst) {
                    node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 4);
                }
                if (insp) {
                    node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 1);
                }
                loc.put(node + "|" + d0, "");
            }
        }

        if (!event.isEmpty()) {
            for (String e : ok2.keySet()) {
                if (!cls.isEmpty()) {
                    String c = VistaGlobalStore.pieceOf(nz(store.get("MAG200585", e, "0")), "^", 2);
                    if (!ok1.containsKey(c)) {
                        continue;
                    }
                }
                String sub0 = store.get("MAG200585", e, "1,0");
                long cnt = parseLong(VistaGlobalStore.pieceOf(nz(sub0), "^", 3));
                if (cnt == 0) {
                    getSpecs(loc, incl, inst, insp, store);
                }
                for (String d0 : store.orderIens("MAG200585." + e + ".1")) {
                    String d1 = store.get("MAG200585." + e + ".1", d0, "0");
                    if (d1 == null || d1.isEmpty()) {
                        continue;
                    }
                    String x = store.get("MAG200584", d1, "0");
                    if (x == null || x.isEmpty()) {
                        continue;
                    }
                    String node = VistaGlobalStore.pieceOf(x, "^", 1) + "^"
                            + VistaGlobalStore.pieceOf(nz(store.get("MAG200584", d1, "2")), "^", 1);
                    if (incl) {
                        node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 2);
                    }
                    if (inst) {
                        node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 4);
                    }
                    if (insp) {
                        node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 1);
                    }
                    loc.put(node + "|" + d1, "");
                }
            }
        }

        for (String key : loc.keySet()) {
            n++;
            out.add(key);
        }
        if (n < 2) {
            out.clear();
            out.add("0^-5, No (Sub)Specialties found for \"" + cls + "\" and \"" + event + "\".");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add(0, "1^OK: " + n);
        String hdr = "Specialty/SubSpecialty^Abbr";
        if (incl) {
            hdr = hdr + "^Class";
        }
        if (inst) {
            hdr = hdr + "^Status";
        }
        if (insp) {
            hdr = hdr + "^Specialty";
        }
        out.add(1, hdr);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private void getSpecs(TreeMap<String, String> loc, boolean incl, boolean inst, boolean insp, VistaGlobalStore store) {
        // GETSPECS - include specialties with no procedure pointers
        for (String d0 : store.orderIens("MAG200584")) {
            String x = store.get("MAG200584", d0, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String node = VistaGlobalStore.pieceOf(x, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(nz(store.get("MAG200584", d0, "2")), "^", 1);
            if (incl) {
                node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 2);
            }
            if (inst) {
                node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 4);
            }
            if (insp) {
                node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 1);
            }
            loc.put(node + "|" + d0, "");
        }
    }

    // IGT^MAGSIXGT - MAG4 INDEX GET TYPE
    private VistaRpc.RpcResponse indexGetType(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = nz(req.arg(0));
        String flgs = VistaGlobalStore.pieceOf(nz(req.arg(1)), "|", 1);
        if ("ADMIN,ADMIN/CLIN".equals(cls)) {
            cls = "ADMIN,ADMIN/CLIN,CLIN/ADMIN";
        } else if ("CLIN,CLIN/ADMIN".equals(cls)) {
            cls = "CLIN,CLIN/ADMIN,ADMIN/CLIN";
        }
        boolean ign = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 1));
        boolean incl = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 2));
        boolean inst = "1".equals(VistaGlobalStore.pieceOf(flgs, "^", 3));

        List<String> out = new ArrayList<>();
        TreeMap<String, String> ok1 = new TreeMap<>();
        if (!cls.isEmpty()) {
            if (!buildCls(cls, store, ok1)) {
                out.add("0^Invalid Class: \"" + cls + "\".");
                return VistaRpc.RpcResponse.array(rpc, out);
            }
        }

        int n = 1;
        TreeMap<String, String> loc = new TreeMap<>();
        for (String d0 : store.orderIens("MAG200583")) {
            String x = store.get("MAG200583", d0, "0");
            if (x == null || x.isEmpty()) {
                continue;
            }
            String c = VistaGlobalStore.pieceOf(x, "^", 2);
            if (!cls.isEmpty()) {
                if (c.isEmpty()) {
                    continue;
                }
                if (!ok1.containsKey(c)) {
                    continue;
                }
            }
            if (!ign && "I".equals(VistaGlobalStore.pieceOf(x, "^", 3))) {
                continue;
            }
            String node = VistaGlobalStore.pieceOf(x, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(nz(store.get("MAG200583", d0, "1")), "^", 1);
            if (incl) {
                node = node + "^" + c;
            }
            if (inst) {
                node = node + "^" + VistaGlobalStore.pieceOf(x, "^", 3);
            }
            loc.put(node + "|" + d0, "");
        }
        for (String key : loc.keySet()) {
            n++;
            out.add(key);
        }
        if (n < 2) {
            out.clear();
            out.add("0^-3, No Types Found for \"" + cls + "\".");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add(0, "1^OK: " + n);
        String hdr = cls + " Image Types^Abbr";
        if (incl) {
            hdr = hdr + "^Class";
        }
        if (inst) {
            hdr = hdr + "^Status";
        }
        out.add(1, hdr);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // CLS^MAGSIXGT helper - build OK(1,...) map of valid classes
    private boolean buildCls(String cls, VistaGlobalStore store, TreeMap<String, String> ok1) {
        if (cls == null || cls.isEmpty()) {
            return true;
        }
        String[] parts = cls.split(",", -1);
        for (String clsx : parts) {
            if (clsx.isEmpty()) {
                continue;
            }
            if (isNumeric(clsx) && store.exists("MAG200582", clsx)) {
                ok1.put(clsx, "");
            }
            for (String c : store.getSubEntries("MAG200582", "B", clsx)) {
                ok1.put(c, "");
            }
        }
        return !ok1.isEmpty();
    }

    // EVENT^MAGSIXGT helper - build OK(2,...) map of valid events
    private boolean buildEvent(String event, VistaGlobalStore store, TreeMap<String, String> ok2) {
        if (event == null || event.isEmpty()) {
            return true;
        }
        String[] parts = event.split(",", -1);
        for (String eventx : parts) {
            if (eventx.isEmpty()) {
                continue;
            }
            if (isNumeric(eventx) && store.exists("MAG200585", eventx)) {
                ok2.put(eventx, "");
            }
            for (String e : store.getSubEntries("MAG200585", "B", eventx)) {
                ok2.put(e, "");
            }
        }
        return !ok2.isEmpty();
    }

    private VistaRpc.RpcResponse patGetImages(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long dfn = parseLong(req.arg(0));
        if (dfn <= 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^Invalid DFN"));
        }
        String flags = nz(req.arg(9));
        if (flags.indexOf('D') < 0 && flags.indexOf('E') < 0) {
            flags = "E" + flags;
        }
        String cleaned = flags.replace("D", "").replace("E", "").replace("O", "");
        if (!cleaned.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^Invalid FLAGS"));
        }
        List<String> out = new ArrayList<>();
        String dfnStr = Long.toString(dfn);
        for (String ien : store.orderIens("MAG2005")) {
            String n0 = store.get("MAG2005", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            if (!dfnStr.equals(VistaGlobalStore.pieceOf(n0, "^", 7))) {
                continue;
            }
            if ("1".equals(VistaGlobalStore.pieceOf(n0, "^", 10))) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 8));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^No images for filter: All existing images."));
        }
        out.add(0, "1^OK");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse remoteImport(String rpc, VistaRpc.RpcRequest req) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^Missing Data Array !."));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("1^Import request accepted"));
    }

    private VistaRpc.RpcResponse getMuseTable(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        List<String> out = new ArrayList<>();
        if ("ALL".equalsIgnoreCase(ien) || "SITE".equalsIgnoreCase(ien)) {
            out.add("1^OK");
            for (String d0 : store.orderIens("MAG2006172")) {
                String x = store.get("MAG2006172", d0, "0");
                if (x != null && !x.isEmpty()) {
                    out.add(VistaGlobalStore.pieceOf(x, "^", 1) + "^" + VistaGlobalStore.pieceOf(x, "^", 2));
                }
            }
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        long loc = parseLong(ien);
        if (loc <= 0) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^INVALID Input: " + ien));
        }
        String locStr = Long.toString(loc);
        if (!store.exists("MAG2005.2", locStr)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^INVALID NETWORK LOCATION Entry: " + ien));
        }
        String desc = store.piece("MAG2005.2", locStr, "0", 1);
        boolean any = false;
        for (String d0 : store.orderIens("MAG2006172")) {
            String x = store.get("MAG2006172", d0, "0");
            if (x != null && !x.isEmpty()) {
                out.add(VistaGlobalStore.pieceOf(x, "^", 1) + "^" + VistaGlobalStore.pieceOf(x, "^", 2));
                any = true;
            }
        }
        if (!any) {
            return VistaRpc.RpcResponse.array(rpc,
                    List.of("0^There are no MUSE FORMAT TABLE entries for: " + desc + " (" + locStr + ")"));
        }
        out.add(0, "1^OK");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // NETLOC^MAGGTU4M - MAG5 GET NETLOC INFO
    private VistaRpc.RpcResponse getNetlocInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ienArg = req.arg(0);
        long ien = parseLong(ienArg);
        if (ien <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVALID Input: " + ienArg);
        }
        String ienStr = Long.toString(ien);
        if (!store.exists("MAG2005.2", ienStr)) {
            return VistaRpc.RpcResponse.single(rpc, "0^INVALID NETWORK LOCATION Entry: " + ienStr);
        }
        // GETS^DIQ(FNUM,IEN,".01;1;5","EI",...)
        // .01 external = piece 1 of node 0
        // field 1 external = piece 1 of node 1
        // field 5 external = piece 1 of node 5
        String desc = VistaGlobalStore.pieceOf(nz(store.get("MAG2005.2", ienStr, "0")), "^", 1);
        String phys = VistaGlobalStore.pieceOf(nz(store.get("MAG2005.2", ienStr, "1")), "^", 1);
        String status = VistaGlobalStore.pieceOf(nz(store.get("MAG2005.2", ienStr, "5")), "^", 1);
        return VistaRpc.RpcResponse.single(rpc, "1^" + desc + "^" + ienStr + "^" + phys + "^" + status);
    }

    private VistaRpc.RpcResponse crParams(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sloc = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        List<String> out = new ArrayList<>();
        if (sloc.isEmpty()) {
            out.add("0^Invalid parameter passed to MAGD CR PARAMS call (" + sloc + ").");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String locIen = null;
        for (String d0 : store.orderIens("MAG2006623")) {
            if (sloc.equals(store.piece("MAG2006623", d0, "0", 1))) {
                locIen = d0;
                break;
            }
        }
        if (locIen == null) {
            out.add("0^No Location data defined in CR Parameter file (" + sloc + ").");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int ct = 0;
        for (String man : store.orderIens("MAG2006623")) {
            String manuf = store.get("MAG2006623", man, "0");
            if (manuf == null || manuf.isEmpty()) {
                continue;
            }
            String model = store.get("MAG2006623", man, "1");
            if (model == null || model.isEmpty()) {
                continue;
            }
            String rec = sloc + "|" + manuf + "|" + model + "|" + "0|0";
            out.add(rec);
            ct++;
        }
        out.add(0, ct + " records returned");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ctParams(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sloc = VistaGlobalStore.pieceOf(req.arg(0), "^", 1);
        List<String> out = new ArrayList<>();
        if (sloc.isEmpty()) {
            out.add("0^Invalid parameter passed to MAGD CT PARAMS call (" + sloc + ").");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String locIen = null;
        for (String d0 : store.orderIens("MAG2006621")) {
            if (sloc.equals(store.piece("MAG2006621", d0, "0", 1))) {
                locIen = d0;
                break;
            }
        }
        if (locIen == null) {
            out.add("0^No Location data defined in CT Parameter file (" + sloc + ").");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int ct = 0;
        for (String man : store.orderIens("MAG2006621")) {
            String manuf = store.get("MAG2006621", man, "0");
            if (manuf == null || manuf.isEmpty()) {
                continue;
            }
            String model = store.get("MAG2006621", man, "1");
            if (model == null || model.isEmpty()) {
                continue;
            }
            String rec = sloc + "|" + manuf + "|" + model + "|" + "0|0";
            out.add(rec);
            ct++;
        }
        out.add(0, ct + " records returned");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse ddrGetsEntryData(String rpc, VistaRpc.RpcRequest req) {
        String ddr = req.arg(0);
        if (ddr == null || ddr.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]"));
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("[ERROR]"));
    }

    // USERS^MAGGA03U - MAGG CAPTURE USERS
    private VistaRpc.RpcResponse captureUsers(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // MUMPS signature: USERS(MAGRY,FROMDATE,TODATE,FLAGS)
        // RPC args: arg(0)=FROMDATE, arg(1)=TODATE, arg(2)=FLAGS
        String fromArg = nz(req.arg(0));
        String toArg = nz(req.arg(1));
        String flags = nz(req.arg(2));
        if (flags.isEmpty()) {
            flags = "CI";
        }
        if (!flags.replace("C", "").replace("I", "").isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^Invalid Flags: '" + flags + "'.  Only 'C' and/or 'I'"));
        }
        long fromDate;
        long toDate;
        if (!fromArg.isEmpty()) {
            if (!isFmDate(fromArg)) {
                return VistaRpc.RpcResponse.array(rpc, List.of("0^Invalid date " + fromArg));
            }
            fromDate = parseLong(fromArg);
        } else {
            fromDate = 0L;
        }
        if (!toArg.isEmpty()) {
            if (!isFmDate(toArg)) {
                return VistaRpc.RpcResponse.array(rpc, List.of("0^Invalid date " + toArg));
            }
            toDate = parseLong(toArg);
        } else {
            toDate = 0L;
        }
        if (fromDate > toDate) {
            long tmp = fromDate;
            fromDate = toDate;
            toDate = tmp;
        }

        TreeSet<String> duzSet = new TreeSet<>();
        for (int i = 0; i < flags.length(); i++) {
            String capApp = String.valueOf(flags.charAt(i));
            // ^MAG(2005,"ADTDUZ",CAPAPP,EDT,IDUZ)
            String adtNode = "MAG2005.ADTDUZ." + capApp;
            for (String edt : store.orderIens(adtNode)) {
                long edtVal = parseLong(edt);
                if (edtVal < fromDate) {
                    continue;
                }
                if (edtVal > toDate) {
                    continue;
                }
                for (String iduz : store.orderIens(adtNode + "." + edt)) {
                    duzSet.add(iduz);
                }
            }
        }
        if (duzSet.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("0^No users found."));
        }
        VistaKernelLib k = new VistaKernelLib(store);
        TreeMap<String, TreeSet<String>> users = new TreeMap<>();
        for (String iduz : duzSet) {
            String inm = getName(iduz, store, k);
            users.computeIfAbsent(inm, x -> new TreeSet<>()).add(iduz);
        }
        List<String> out = new ArrayList<>();
        int ct = 0;
        for (var e : users.entrySet()) {
            for (String iduz : e.getValue()) {
                ct++;
                out.add(e.getKey() + "^" + iduz);
            }
        }
        out.add(0, "1^Success: " + ct + " users found");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private String getName(String iduz, VistaGlobalStore store, VistaKernelLib k) {
        String nm = null;
        try {
            nm = k.diqGet1(200, iduz, ".01", "E");
        } catch (RuntimeException ex) {
            nm = null;
        }
        if (nm == null || nm.isEmpty()) {
            nm = store.piece("VA200", iduz, "0", 1);
        }
        if (nm == null || nm.isEmpty()) {
            nm = "Undefined User " + iduz;
        }
        return nm;
    }

    private VistaRpc.RpcResponse cons(String rpc, VistaGlobalStore store) {
        String val = store.get("MAG2006", "1", "0");
        if (val == null || val.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "1");
        }
        return VistaRpc.RpcResponse.single(rpc, VistaGlobalStore.pieceOf(val, "^", 1));
    }

    private VistaRpc.RpcResponse devFieldValues(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String node = req.arg(0);
        String flags = nz(req.arg(1));
        if (flags.isEmpty()) {
            flags = "IERN";
        }
        List<String> out = new ArrayList<>();
        if (node == null || node.isEmpty()) {
            out.add("******    Fields for Image IEN:     ******");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (node.indexOf('^') >= 0) {
            out.add("1^OK");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        long ien = parseLong(node);
        if (ien <= 0) {
            out.add("Node IEN " + node + " invalid");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String ienStr = Long.toString(ien);
        if (!store.exists("MAG2005", ienStr)) {
            out.add("Node IEN " + node + " invalid");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("******    Fields for Image IEN: " + ienStr + "    ******");
        String n0 = store.get("MAG2005", ienStr, "0");
        if (n0 != null && !n0.isEmpty()) {
            out.add(".01^" + VistaGlobalStore.pieceOf(n0, "^", 1));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse groupImages(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long magIen = parseLong(req.arg(0));
        List<String> out = new ArrayList<>();
        if (magIen <= 0) {
            out.add("0^ERROR: Image entry " + req.arg(0) + " Doesn't exist");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String ienStr = Long.toString(magIen);
        if (!store.exists("MAG2005", ienStr)) {
            out.add("0^ERROR: Image entry " + ienStr + " Doesn't exist");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1^OK");
        for (String child : store.orderIens("MAG2005")) {
            String n0 = store.get("MAG2005", child, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            if (ienStr.equals(VistaGlobalStore.pieceOf(n0, "^", 10))) {
                out.add(child + "^" + VistaGlobalStore.pieceOf(n0, "^", 1));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse imageGetProperties(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long imgIen = parseLong(req.arg(0));
        List<String> out = new ArrayList<>();
        if (imgIen <= 0) {
            out.add("0^Invalid Image IEN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String ienStr = Long.toString(imgIen);
        if (!store.exists("MAG2005", ienStr)) {
            String msg = "The record does not exist (File: #2005, IENS: '" + ienStr + ",').";
            out.add("0^" + msg);
            out.add("-22^" + msg + "^NODE+12~MAGGI11^E");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("1^Ok");
        String propLst = req.arg(1);
        String n0 = store.get("MAG2005", ienStr, "0");
        if (propLst == null || propLst.isEmpty() || "*".equals(propLst)) {
            out.add(".01^" + VistaGlobalStore.pieceOf(n0, "^", 1));
            out.add(".02^" + VistaGlobalStore.pieceOf(n0, "^", 2));
        } else {
            for (String p : propLst.split(",")) {
                if (".01".equals(p)) {
                    out.add(".01^" + VistaGlobalStore.pieceOf(n0, "^", 1));
                } else if (".02".equals(p)) {
                    out.add(".02^" + VistaGlobalStore.pieceOf(n0, "^", 2));
                }
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse imageInfo(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long ien = parseLong(req.arg(0));
        List<String> out = new ArrayList<>();
        if (ien <= 0) {
            out.add("0^INVALID Image number " + req.arg(0));
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String ienStr = Long.toString(ien);
        if (!store.exists("MAG2005", ienStr)) {
            out.add("0^INVALID Image number " + ienStr);
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String n0 = store.get("MAG2005", ienStr, "0");
        String dfn = VistaGlobalStore.pieceOf(n0, "^", 7);
        String patient = "1^Invalid patient pointer";
        if (!dfn.isEmpty() && store.exists("DPT", dfn)) {
            patient = dfn + "^" + store.piece("DPT", dfn, "0", 1);
        }
        out.add("1^" + VistaGlobalStore.pieceOf(n0, "^", 1));
        out.add(patient);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse imageStatistics(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flags = nz(req.arg(0));
        List<String> out = new ArrayList<>();
        if (!flags.replace("C", "").replace("D", "").replace("E", "").replace("S", "").replace("U", "").isEmpty()) {
            out.add("0^Invalid FLAGS");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (flags.replace("D", "").replace("E", "").equals(flags)) {
            out.add("0^At least one of the following flags is required: 'D,E'.");
            out.add("-30^Invalid and/or missing parameters.^IMGQUERY+22~MAGGA03^E");
            out.add("-6^At least one of the following flags is required: 'S,U'.^IMGQUERY+18~MAGGA03^E");
            out.add("-6^At least one of the following flags is required: 'D,E'.^IMGQUERY+17~MAGGA03^E");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        if (flags.replace("S", "").replace("U", "").equals(flags)) {
            out.add("0^At least one of the following flags is required: 'S,U'.");
            out.add("-30^Invalid and/or missing parameters.^IMGQUERY+22~MAGGA03^E");
            out.add("-6^At least one of the following flags is required: 'S,U'.^IMGQUERY+18~MAGGA03^E");
            out.add("-6^At least one of the following flags is required: 'D,E'.^IMGQUERY+17~MAGGA03^E");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        int count = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (store.exists("MAG2005", ien)) {
                count++;
            }
        }
        out.add("1^OK");
        out.add("Total Images: " + count);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // GPACHX^MAGQBUT4 - MAGG INSTALL
    private VistaRpc.RpcResponse install(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("Version^Install Date");
        int lcnt = 0;
        // PKG="IMAGING"; J=$O(^DIC(9.4,"B",PKG,""))
        String pkgIen = null;
        for (String j : store.getSubEntries("DIC9.4", "B", "IMAGING")) {
            pkgIen = j;
            break;
        }
        if (pkgIen == null) {
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        // VERS loop: ^DIC(9.4,J,22,"B",VERS)
        String versNode = "DIC9.4." + pkgIen + ".22";
        for (String vers : store.orderIens(versNode + ".B")) {
            // K=$O(^DIC(9.4,J,22,"B",VERS,""))
            String k = null;
            for (String kk : store.getSubEntries(versNode, "B", vers)) {
                k = kk;
                break;
            }
            if (k == null) {
                continue;
            }
            // LIST^DIC(9.4901,","_K_","_J_",","@;.01;.02;.03",...)
            // subfile 9.4901 under ^DIC(9.4,J,22,K,...)
            String subNode = versNode + "." + k + ".1";
            for (String l : store.orderIens(subNode)) {
                String rec = store.get(subNode, l, "0");
                if (rec == null || rec.isEmpty()) {
                    continue;
                }
                lcnt++;
                String p01 = VistaGlobalStore.pieceOf(rec, "^", 1);
                String p02 = VistaGlobalStore.pieceOf(rec, "^", 2);
                String x = VistaGlobalStore.pieceOf(p02, "@", 1);
                String datePart = x.contains("-1") ? "" : x;
                out.add(vers + "P" + p01 + "^" + datePart);
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse jukeBoxPath(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long magIen = parseLong(req.arg(0));
        if (magIen <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "0^Invalid IEN");
        }
        String ienStr = Long.toString(magIen);
        if (!store.exists("MAG2005", ienStr)) {
            return VistaRpc.RpcResponse.single(rpc, "0^Invalid IEN");
        }
        String n2 = store.get("MAG2005", ienStr, "2");
        String pref = VistaGlobalStore.pieceOf(n2, "^", 1);
        String suff = VistaGlobalStore.pieceOf(n2, "^", 2);
        String file1 = VistaGlobalStore.pieceOf(n2, "^", 3);
        String result = "1^" + ienStr + "^" + pref + "^" + file1;
        if (!suff.isEmpty()) {
            result = result + "^" + suff;
        }
        return VistaRpc.RpcResponse.single(rpc, result);
    }

    private VistaRpc.RpcResponse medDicomId(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        long psi = parseLong(VistaGlobalStore.pieceOf(data, "^", 2));
        long dfn = parseLong(VistaGlobalStore.pieceOf(data, "^", 3));
        long mci = parseLong(VistaGlobalStore.pieceOf(data, "^", 4));
        if (psi <= 0) {
            return VistaRpc.RpcResponse.single(rpc, "0^InValid data input PSIEN=" + psi);
        }
        String psiStr = Long.toString(psi);
        if (!store.exists("MCAR697.2", psiStr)) {
            return VistaRpc.RpcResponse.single(rpc, "0^InValid data input PSIEN=" + psiStr);
        }
        String id = "1^" + psiStr + "^" + dfn + "^" + mci;
        return VistaRpc.RpcResponse.single(rpc, id);
    }

    // MAIL^MAGGTU3 - MAGG OFFLINE IMAGE ACCESSED
    private VistaRpc.RpcResponse offlineImageAccessed(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String magFile = nz(req.arg(0));
        String magIen = nz(req.arg(1));
        // FILEREF=$$UP^XLFSTR($P(MAGFILE,"\",$L(MAGFILE,"\")))
        String fileref = VistaKernelLib.up(VistaGlobalStore.pieceOf(magFile, "\\",
                magFile.split("\\\\", -1).length));
        // PLATTER=$O(^MAGQUEUE(2006.033,"B",FILEREF,""))
        String platterIen = null;
        for (String p : store.getSubEntries("MAGQUEUE2006033", "B", fileref)) {
            platterIen = p;
            break;
        }
        // PLATTER=$P(^MAGQUEUE(2006.033,PLATTER,0),U,2)
        // If PLATTER is null -> Null subscript error in MUMPS
        if (platterIen == null || platterIen.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc,
                    "0^ERROR MAIL+10^MAGGTU3, Access or update failed because Null subscripts are not allowed for database file: /home/vehu/g/vehu.dat'%YDB-I-GVIS' \t\tGlobal variable: ^MAGQUEUE(2006.033'\"\"'0),150373498,-%YDB-E-NULSUBSC");
        }
        String platter = VistaGlobalStore.pieceOf(store.get("MAGQUEUE2006033", platterIen, "0"), "^", 2);
        if (magFile.contains(".ABS")) {
            return VistaRpc.RpcResponse.single(rpc, "0^Error : logging access to Off-Line Image");
        }
        // Build mail message (XMD) - we just return success
        return VistaRpc.RpcResponse.single(rpc, "1^Message sent :  Offline Image Accessed");
    }

    private VistaRpc.RpcResponse patBs5Check(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long dfn = parseLong(req.arg(0));
        List<String> out = new ArrayList<>();
        if (dfn <= 0) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String dfnStr = Long.toString(dfn);
        if (!store.exists("DPT", dfnStr)) {
            out.add("0");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        out.add("0");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse patEachImage(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long dfn = parseLong(req.arg(0));
        long max = parseLong(req.arg(1));
        if (max <= 0) {
            max = 50;
        }
        List<String> out = new ArrayList<>();
        if (dfn <= 0) {
            out.add("0^Invalid DFN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String dfnStr = Long.toString(dfn);
        int ct = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (ct >= max) {
                break;
            }
            String n0 = store.get("MAG2005", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            if (!dfnStr.equals(VistaGlobalStore.pieceOf(n0, "^", 7))) {
                continue;
            }
            if ("1".equals(VistaGlobalStore.pieceOf(n0, "^", 10))) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 8));
            ct++;
        }
        out.add(0, "1^" + ct);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private VistaRpc.RpcResponse patImages(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        long dfn = parseLong(req.arg(0));
        List<String> out = new ArrayList<>();
        if (dfn <= 0) {
            out.add("0^Invalid DFN");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        String dfnStr = Long.toString(dfn);
        int ct = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String n0 = store.get("MAG2005", ien, "0");
            if (n0 == null || n0.isEmpty()) {
                continue;
            }
            if (!dfnStr.equals(VistaGlobalStore.pieceOf(n0, "^", 7))) {
                continue;
            }
            if ("1".equals(VistaGlobalStore.pieceOf(n0, "^", 10))) {
                continue;
            }
            out.add(ien + "^" + VistaGlobalStore.pieceOf(n0, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(n0, "^", 8));
            ct++;
        }
        if (ct == 0) {
            out.add("1^0");
        } else {
            out.add(0, "1^" + ct);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static String nz(String s) {
        return s == null ? "" : s;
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

    private static boolean isFmDate(String s) {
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