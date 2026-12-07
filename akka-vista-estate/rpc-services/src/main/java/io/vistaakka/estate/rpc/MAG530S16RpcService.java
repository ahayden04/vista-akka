package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S16RpcService implements VistaRpcService {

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
                "MAG DICOM QUEUE IMAGE",
                "MAG DICOM QUEUE INIT",
                "MAG DICOM RADIOLOGY MODIFIERS",
                "MAG DICOM RADIOLOGY PROCEDURES",
                "MAG DICOM ROUTE EVAL START",
                "MAG DICOM ROUTE EVAL STOP",
                "MAG DICOM ROUTE GET PURGE",
                "MAG DICOM ROUTE GET TRANS ID",
                "MAG DICOM ROUTE LIST DESTI",
                "MAG DICOM ROUTE LOCK TRANSMIT",
                "MAG DICOM ROUTE LOG XMIT",
                "MAG DICOM ROUTE PURGE DONE",
                "MAG DICOM ROUTE REMOVE OBSO",
                "MAG DICOM ROUTE REQUEUE",
                "MAG DICOM ROUTE STATUS",
                "MAG DICOM SET IMAGING LOCATION",
                "MAG DICOM SET PACS PARAMS",
                "MAG DICOM STORE GATEWAY INFO",
                "MAG DICOM UPDATE GATEWAY NAME",
                "MAG DICOM UPDATE SCU LIST",
                "MAG DICOM VISTA AE TITLE",
                "MAG DICOM WORKSTATION VERSION",
                "MAG EVENT AUDIT",
                "MAG FIELD VALIDATE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "MAG DICOM QUEUE IMAGE" -> queueImage(req, store);
            case "MAG DICOM QUEUE INIT" -> queueInit(req, store);
            case "MAG DICOM RADIOLOGY MODIFIERS" -> radModifiers(req, store);
            case "MAG DICOM RADIOLOGY PROCEDURES" -> radProcedures(req, store);
            case "MAG DICOM ROUTE EVAL START" -> routeEvalStart(req, store);
            case "MAG DICOM ROUTE EVAL STOP" -> routeEvalStop(req, store);
            case "MAG DICOM ROUTE GET PURGE" -> routeGetPurge(req, store);
            case "MAG DICOM ROUTE GET TRANS ID" -> routeGetTransId(req, store);
            case "MAG DICOM ROUTE LIST DESTI" -> routeListDest(req, store);
            case "MAG DICOM ROUTE LOCK TRANSMIT" -> routeLockTransmit(req, store);
            case "MAG DICOM ROUTE LOG XMIT" -> routeLogXmit(req, store);
            case "MAG DICOM ROUTE PURGE DONE" -> routePurgeDone(req, store);
            case "MAG DICOM ROUTE REMOVE OBSO" -> routeRemoveObso(req, store);
            case "MAG DICOM ROUTE REQUEUE" -> routeRequeue(req, store);
            case "MAG DICOM ROUTE STATUS" -> routeStatus(req, store);
            case "MAG DICOM SET IMAGING LOCATION" -> setImagingLocation(req, store);
            case "MAG DICOM SET PACS PARAMS" -> setPacsParams(req, store);
            case "MAG DICOM STORE GATEWAY INFO" -> storeGatewayInfo(req, store);
            case "MAG DICOM UPDATE GATEWAY NAME" -> updateGatewayName(req, store);
            case "MAG DICOM UPDATE SCU LIST" -> updateScuList(req, store);
            case "MAG DICOM VISTA AE TITLE" -> vistaAeTitle(req, store);
            case "MAG DICOM WORKSTATION VERSION" -> workstationVersion(req, store);
            case "MAG EVENT AUDIT" -> eventAudit(req, store);
            case "MAG FIELD VALIDATE" -> fieldValidate(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse queueImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String image = req.arg(0);
        String appnam = req.arg(1);
        String location = req.arg(2);
        if (image.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Image specified");
        }
        if (appnam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No Destination specified");
        }
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,No Origin specified");
        }
        String x = store.get("MAG2005", image, "0");
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4,Cannot Queue Image Object Type \"\".");
        }
        String type = VistaGlobalStore.pieceOf(x, "^", 6);
        if (!" 0 11 3 100 ".contains(" " + type + " ")) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-4,Cannot Queue Image Object Type \"" + type + "\".");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0,Image queued for transmission");
    }

    private VistaRpc.RpcResponse queueInit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String countOnly = req.arg(1);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,No origin specified.");
        }
        if (!store.exists("MAG2006.574", "0")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No entries at all in queue.");
        }
        String n = VistaGlobalStore.pieceOf(store.get("MAG2006.574", "0", ""), "^", 4);
        int count = parseIntSafe(n);
        if ("ALL".equals(location)) {
            if (!countOnly.isEmpty() && !"0".equals(countOnly)) {
                if (count > 0) {
                    String s = count == 1 ? "One entry is" : count + " entries are";
                    return VistaRpc.RpcResponse.single(req.rpcName(),
                            s + " present in the Image Transmission Queues for all locations.");
                }
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-2,No entries are present in the Image Transmission Queue.");
            }
            String s = count == 1 ? "one entry was" : count + " entries were";
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "Image Transmission Queue completely initialized, " + s + " deleted.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "Image Transmission Queue initialized for location " + location + ".");
    }

    private VistaRpc.RpcResponse radModifiers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("RAMIS71.2");
        for (String ien : iens) {
            String procmod = store.get("RAMIS71.2", ien, "0");
            if (procmod == null) {
                continue;
            }
            String modifier = VistaGlobalStore.pieceOf(procmod, "^", 1);
            String imagtype = VistaGlobalStore.pieceOf(store.get("RAMIS71.2", ien, "1"), "^", 1);
            if (imagtype.isEmpty() || "0".equals(imagtype)) {
                continue;
            }
            lines.add(modifier + "^" + ien + "^" + imagtype);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse radProcedures(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        if (div.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-2,Institution  does not exist."));
        }
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("RAMIS71");
        for (String ien : iens) {
            String radproc = store.get("RAMIS71", ien, "0");
            if (radproc == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(radproc, "^", 1);
            String inact = VistaGlobalStore.pieceOf(radproc, "^", 5);
            if (!inact.isEmpty() && !"0".equals(inact)) {
                continue;
            }
            lines.add(name + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse routeEvalStart(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String rules = req.arg(1);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Location Specified");
        }
        if (rules.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No Routing Rules Specified");
        }
        String loc = store.get("DIC4", location, "0");
        String locName = loc == null ? location : VistaGlobalStore.pieceOf(loc, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), "0,TaskMan task#0");
    }

    private VistaRpc.RpcResponse routeEvalStop(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse routeGetPurge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String dest = req.arg(1);
        String max = req.arg(2);
        String done = req.arg(3);
        List<String> lines = new ArrayList<>();
        lines.add("1");
        if (dest.isEmpty() || !store.exists("MAG2005.2", dest)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String x = store.get("MAG2005.2", dest, "3");
        String retain = VistaGlobalStore.pieceOf(x, "^", 1);
        if (retain.isEmpty()) {
            retain = "32";
        }
        int r = parseIntSafe(retain);
        if (r < 0) {
            r = 0;
        }
        lines.add("0^" + location + "^" + dest + "^" + r + "^" + max + "^" + done);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse routeGetTransId(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String loc = req.arg(0);
        String place = "";
        if (!loc.isEmpty()) {
            List<String> iens = store.orderIens("MAG2006.1");
            for (String ien : iens) {
                String nm = VistaGlobalStore.pieceOf(store.get("MAG2006.1", ien, "0"), "^", 1);
                if (loc.equals(nm)) {
                    place = ien;
                    break;
                }
            }
        }
        if (place.isEmpty()) {
            List<String> iens = store.orderIens("MAG2006.1");
            place = iens.isEmpty() ? "" : iens.get(0);
        }
        String x = store.get("MAG2006.1", place, "0");
        String site = VistaGlobalStore.pieceOf(x, "^", 9);
        if (site.isEmpty()) {
            site = VistaGlobalStore.pieceOf(x, "^", 2);
        }
        if (site.isEmpty()) {
            site = "!";
        }
        String trans = store.get("MAG2006.1", place, "TRANSACTION");
        int cur = parseIntSafe(trans) + 1;
        String padded = String.format("%12s", String.valueOf(cur)).replace(' ', '0');
        return VistaRpc.RpcResponse.single(req.rpcName(), site + padded);
    }

    private VistaRpc.RpcResponse routeListDest(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        List<String> lines = new ArrayList<>();
        List<String> iens = store.orderIens("MAG2005.2");
        int count = 0;
        for (String d0 : iens) {
            String x = store.get("MAG2005.2", d0, "0");
            if (x == null) {
                continue;
            }
            String rou = VistaGlobalStore.pieceOf(x, "^", 9);
            String oper = VistaGlobalStore.pieceOf(x, "^", 6);
            if (rou.isEmpty() || !"1".equals(oper)) {
                continue;
            }
            count++;
            String p12 = VistaGlobalStore.pieceOf(x, "^", 1) + "^" + VistaGlobalStore.pieceOf(x, "^", 2);
            lines.add(d0 + "^0^" + p12);
        }
        lines.add(0, String.valueOf(count));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse routeLockTransmit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        String location = req.arg(1);
        String plusmin = req.arg(2);
        if (d0.isEmpty() || location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!plusmin.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "2");
    }

    private VistaRpc.RpcResponse routeLogXmit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        String dest = req.arg(1);
        String location = req.arg(2);
        String status = req.arg(3);
        String to = req.arg(4);
        String xmit = req.arg(5);
        String mech = req.arg(6);
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Invalid queue identifier");
        }
        if ("FAILED".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String x = store.get("MAGQUEUE2006.035", d0, "0");
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Queue entry not found");
        }
        String img = VistaGlobalStore.pieceOf(x, "^", 1);
        String tp = VistaGlobalStore.pieceOf(x, "^", 3);
        String queued = VistaGlobalStore.pieceOf(store.get("MAGQUEUE2006.035", d0, "1"), "^", 3);
        String now = VistaGlobalStore.formatFmDate(java.time.LocalDate.now().toString());
        String rec = now + "^" + dest + "^" + tp + "^" + to + "^" + xmit + "^" + queued;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1,Logged transmission for image " + img + " mech=" + mech + " rec=" + rec);
    }

    private VistaRpc.RpcResponse routePurgeDone(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String days = req.arg(0);
        String location = req.arg(1);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Location Specified");
        }
        int count = 0;
        List<String> iens = store.orderIens("MAGQUEUE2006.035");
        for (String d0 : iens) {
            String x1 = store.get("MAGQUEUE2006.035", d0, "1");
            String sts = VistaGlobalStore.pieceOf(x1, "^", 1);
            if ("SENT".equals(sts) || "NOT FOUND".equals(sts)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse routeRemoveObso(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String upto = req.arg(0);
        String location = req.arg(1);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Location Specified");
        }
        int count = 0;
        List<String> iens = store.orderIens("MAGQUEUE2006.035");
        for (String d0 : iens) {
            String x1 = store.get("MAGQUEUE2006.035", d0, "1");
            String st = VistaGlobalStore.pieceOf(x1, "^", 1);
            String rdt = VistaGlobalStore.pieceOf(x1, "^", 3);
            if (!"WAITING".equals(st)) {
                continue;
            }
            if (!upto.isEmpty() && !rdt.isEmpty() && rdt.compareTo(upto) >= 0) {
                continue;
            }
            count++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse routeRequeue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Location Specified");
        }
        int count = 0;
        List<String> iens = store.orderIens("MAGQUEUE2006.035");
        for (String d0 : iens) {
            String x1 = store.get("MAGQUEUE2006.035", d0, "1");
            String st = VistaGlobalStore.pieceOf(x1, "^", 1);
            if ("FAILED".equals(st) || "SENDING".equals(st)) {
                count++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(count));
    }

    private VistaRpc.RpcResponse routeStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        String status = req.arg(1);
        String location = req.arg(2);
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1,Invalid queue identifier: \"" + d0 + "\".");
        }
        String x0 = store.get("MAGQUEUE2006.035", d0, "0");
        String x1 = store.get("MAGQUEUE2006.035", d0, "1");
        if (x0 == null || x0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dest = VistaGlobalStore.pieceOf(x0, "^", 2);
        String prior = VistaGlobalStore.pieceOf(x1, "^", 2);
        if (dest.isEmpty() || prior.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String origin = VistaGlobalStore.pieceOf(x0, "^", 5);
        if (origin.isEmpty()) {
            origin = location;
        }
        if (origin.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1,Status updated to " + status);
    }

    private VistaRpc.RpcResponse setImagingLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String raoien = req.arg(0);
        String ramlc = req.arg(1);
        if (raoien.isEmpty() || parseIntSafe(raoien) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1,Invalid or missing Radiology Order pointer: \"" + raoien + "\".");
        }
        if (ramlc.isEmpty() || parseIntSafe(ramlc) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-2,Invalid or missing Radiology Image Location identifier: \"" + ramlc + "\".");
        }
        String order = store.get("OR75.1", raoien, "0");
        if (order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-3,Missing Radiology Order for pointer: \"" + raoien + "\".");
        }
        String loc = store.get("MAG79.1", ramlc, "0");
        if (loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-4,Missing Radiology Image Location for pointer: \"" + ramlc + "\".");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1,Radiology Image Location set for pointer: \"" + raoien + "\".");
    }

    private VistaRpc.RpcResponse setPacsParams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String d0 = req.arg(0);
        if (d0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Place Specified.");
        }
        if (!store.exists("MAG2006.1", d0)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,Invalid Place Specified.");
        }
        String x = VistaGlobalStore.pieceOf(store.get("MAG2006.1", d0, "1"), "^", 5);
        String y = VistaGlobalStore.pieceOf(store.get("MAG2006.1", d0, "3"), "^", 6);
        String retain = x.isEmpty() ? "30" : x;
        String minFree = y.isEmpty() ? "25" : y;
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1,PACS params set retain=" + retain + " minFree=" + minFree);
    }

    private VistaRpc.RpcResponse storeGatewayInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String hostname = req.arg(0);
        String location = req.arg(1);
        String files = req.arg(2);
        String version = req.arg(3);
        if (hostname.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No HostName provided.");
        }
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-3,No location provided.");
        }
        String lower = hostname.toLowerCase();
        String d0 = "";
        List<String> iens = store.orderIens("MAG2006.87");
        for (String ien : iens) {
            String nm = VistaGlobalStore.pieceOf(store.get("MAG2006.87", ien, "0"), "^", 1);
            if (lower.equals(nm)) {
                d0 = ien;
                break;
            }
        }
        if (d0.isEmpty()) {
            d0 = String.valueOf(iens.size() + 1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1,Gateway info stored for " + lower + " ien=" + d0 + " files=" + files + " ver=" + version);
    }

    private VistaRpc.RpcResponse updateGatewayName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String onam = req.arg(0);
        String nnam = req.arg(1);
        String oloc = req.arg(2);
        String nloc = req.arg(3);
        if (nnam.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Gateway Name specified");
        }
        if (nloc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2,No Gateway Location specified");
        }
        int n = 0;
        List<String> iens = store.orderIens("MAG2006.587");
        for (String d0 : iens) {
            String x = store.get("MAG2006.587", d0, "0");
            if (x == null) {
                continue;
            }
            String p5 = VistaGlobalStore.pieceOf(x, "^", 5);
            if (!p5.equals(onam)) {
                continue;
            }
            n++;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(n));
    }

    private VistaRpc.RpcResponse updateScuList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String app = req.arg(0);
        if (app.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Missing or Inconsistent Parameters.");
        }
        String[] parts = app.split("\\^", -1);
        for (int i = 0; i < 7; i++) {
            if (i >= parts.length || parts[i].isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1,Missing or Inconsistent Parameters.");
            }
        }
        String gwNam = parts[4];
        String gwLoc = parts[6];
        int n = 0;
        List<String> iens = store.orderIens("MAG2006.587");
        for (String d0 : iens) {
            String x = store.get("MAG2006.587", d0, "0");
            if (x == null) {
                continue;
            }
            String p5 = VistaGlobalStore.pieceOf(x, "^", 5);
            String p7 = VistaGlobalStore.pieceOf(x, "^", 7);
            if (gwNam.equals(p5) && gwLoc.equals(p7)) {
                n++;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1,SCU list updated for " + gwNam + " at " + gwLoc + " count=" + n);
    }

    private VistaRpc.RpcResponse vistaAeTitle(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String service = req.arg(0);
        String role = req.arg(1);
        String location = req.arg(2);
        String osep = "^";
        if (location.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + osep + "No LOCATION provided.");
        }
        if (service.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + osep + "No SERVICE provided.");
        }
        if (role.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2" + osep + "No ROLE provided.");
        }
        List<String> iens = store.orderIens("MAGV2006.9192");
        for (String ien : iens) {
            String aedata = store.get("MAGV2006.9192", ien, "0");
            if (aedata == null) {
                continue;
            }
            if (!location.equals(VistaGlobalStore.pieceOf(aedata, "^", 3))) {
                continue;
            }
            String dsrien = VistaGlobalStore.pieceOf(store.get("MAGV2006.9192", ien, "3"), "^", 1);
            if (dsrien.isEmpty()) {
                continue;
            }
            String dservice = VistaGlobalStore.pieceOf(store.get("MAGV2006.919212", dsrien, "0"), "^", 1);
            String drole = VistaGlobalStore.pieceOf(store.get("MAGV2006.919212", dsrien, "0"), "^", 2);
            if (service.equals(dservice) && role.equals(drole)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "0" + osep + VistaGlobalStore.pieceOf(aedata, "^", 6));
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "-1" + osep + "No title for \"" + service + "\", \"" + role + "\" at location \"" + location + "\".");
    }

    private VistaRpc.RpcResponse workstationVersion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String station = req.arg(0);
        String version = req.arg(1);
        if (station.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1,No Station Identifier Specified");
        }
        String d0 = "";
        List<String> iens = store.orderIens("MAG2006.83");
        for (String ien : iens) {
            String nm = VistaGlobalStore.pieceOf(store.get("MAG2006.83", ien, "0"), "^", 1);
            if (station.equals(nm)) {
                d0 = ien;
                break;
            }
        }
        if (d0.isEmpty()) {
            d0 = String.valueOf(iens.size() + 1);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), d0);
    }

    private VistaRpc.RpcResponse eventAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String event = req.arg(0);
        String host = req.arg(1);
        String app = req.arg(2);
        String message = req.arg(3);
        String data = req.arg(4);
        List<String> lines = new ArrayList<>();
        if (event.isEmpty() && host.isEmpty() && app.isEmpty() && message.isEmpty()) {
            lines.add("0");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("0");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fieldValidate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String flags = req.arg(3);
        String value = req.arg(4);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Required parameter missing");
        }
        String fl = flags.isEmpty() ? "EHU" : flags;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + value + "^" + fl);
    }

    private static int parseIntSafe(String s) {
        if (s == null || s.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}