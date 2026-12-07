package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RMPR249S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RMPR";
    }

    @Override
    public int packageIen() {
        return 249;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "RMPR TRANS HOME O2 RX",
                "RMPR CHECK FUND CONTROL POINT",
                "RMPR CHECK PA AUTHORIZATION",
                "RMPR DOR",
                "RMPR LIST BOC",
                "RMPR LIST COST CENTER",
                "RMPR LIST PCARD",
                "RMPR OWL ITEM LIST",
                "RMPR OWL PC PRINT",
                "RMPR OWL SUSPENSE ACTIONS",
                "RMPR OWL TECH/HOUR/RATE LIST",
                "RMPR OWL VISTA PRINT",
                "RMPR PT DEM",
                "RMPR PURCHASE ORDER CONTROL",
                "RMPR SUSPENSE ACTIONS",
                "RMPR TRANS LIST EXPANDED",
                "RMPR CREATE PO",
                "RMPR CREATE WORK ORDER",
                "RMPR DELETE PO",
                "RMPR OWL ADD ON LIST",
                "RMPR OWL ENTER/EDIT ADD ON",
                "RMPR OWL ENTER/EDIT HCPCS CODE",
                "RMPR OWL ENTER/EDIT HRS/RATE",
                "RMPR OWL LOCK FILE");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "RMPR TRANS HOME O2 RX" -> transHomeO2Rx(req, store);
            case "RMPR CHECK FUND CONTROL POINT" -> checkFundControlPoint(req, store);
            case "RMPR CHECK PA AUTHORIZATION" -> checkPaAuthorization(req, store);
            case "RMPR DOR" -> dor(req, store);
            case "RMPR LIST BOC" -> listBoc(req, store);
            case "RMPR LIST COST CENTER" -> listCostCenter(req, store);
            case "RMPR LIST PCARD" -> listPcard(req, store);
            case "RMPR OWL ITEM LIST" -> owlItemList(req, store);
            case "RMPR OWL PC PRINT" -> owlPrint(req, store);
            case "RMPR OWL SUSPENSE ACTIONS" -> owlSuspenseActions(req, store);
            case "RMPR OWL TECH/HOUR/RATE LIST" -> owlTechHourRateList(req, store);
            case "RMPR OWL VISTA PRINT" -> owlPrint(req, store);
            case "RMPR PT DEM" -> ptDem(req, store);
            case "RMPR PURCHASE ORDER CONTROL" -> purchaseOrderControl(req, store);
            case "RMPR SUSPENSE ACTIONS" -> suspenseActions(req, store);
            case "RMPR TRANS LIST EXPANDED" -> transListExpanded(req, store);
            case "RMPR CREATE PO" -> createPo(req, store);
            case "RMPR CREATE WORK ORDER" -> createWorkOrder(req, store);
            case "RMPR DELETE PO" -> deletePo(req, store);
            case "RMPR OWL ADD ON LIST" -> owlAddOnList(req, store);
            case "RMPR OWL ENTER/EDIT ADD ON" -> owlEnterEditAddOn(req, store);
            case "RMPR OWL ENTER/EDIT HCPCS CODE" -> owlEnterEditHcpcs(req, store);
            case "RMPR OWL ENTER/EDIT HRS/RATE" -> owlEnterEditHrsRate(req, store);
            case "RMPR OWL LOCK FILE" -> owlLockFile(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse transHomeO2Rx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("RMPR660", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        String dfn = store.piece("RMPR660", ien, "0", 2);
        List<String> out = new ArrayList<>();
        out.add("DFN^" + dfn);
        String rx = store.get("RMPR660", ien, "1");
        if (rx != null && !rx.isEmpty()) {
            out.add("RX^" + rx);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse checkFundControlPoint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String site = req.arg(1);
        String fcp = req.arg(2);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Is Undefined");
        }
        String fcpNum = fcp.isEmpty() ? "0" : fcp.replaceAll("[^0-9].*$", "");
        if (fcpNum.isEmpty()) {
            fcpNum = "0";
        }
        String key = duz + "," + site + "," + fcpNum;
        if (store.exists("PRC420C", key)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^FCP OK");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^You are not set up for this fund control point " + fcpNum
                        + " check with your supervisor or Ficsal Service.");
    }

    private VistaRpc.RpcResponse checkPaAuthorization(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String r668 = req.arg(2);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Is Undefined");
        }
        if (!store.exists("PRC4405H", duz) && !store.exists("PRC4405C", duz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^You are not an authorized Purchase Card User, CONTACT FISCAL!");
        }
        String dfn = store.piece("RMPR668", r668, "0", 2);
        if (dfn.isEmpty() || !store.exists("RMPR665", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^Patient not defined in PROSTHETICS PATIENT FILE please use the option: AP     "
                            + "Add/Edit Patient to Prosthetics and try again.");
        }
        String who = store.get("RMPR6699", duz, "5");
        if (who == null || who.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Not Defined in Site Parmeters File.");
        }
        String ssn = store.piece("VA200", duz, "1", 9);
        if (ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Does Not have an SSN in File 200.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ssn + "^" + who + "^" + dfn);
    }

    private VistaRpc.RpcResponse dor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(5);
        String date = req.arg(6);
        if (sort.isEmpty() || date.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("RMPR668")) {
            String status = store.piece("RMPR668", ien, "0", 10);
            if (status.contains("P") || status.contains("O")) {
                String dfn = store.piece("RMPR668", ien, "0", 2);
                out.add(ien + "^" + dfn + "^" + status);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listBoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String site = req.arg(1);
        String ifcap = store.piece("RMPR6699", site, "4", 1);
        if (ifcap.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "IFCAP Site is undefined in #669.9");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("PRC4202")) {
            String s = store.piece("PRC4202", ien, "0", 1);
            if (s.startsWith(ifcap)) {
                out.add(ien + "^" + s);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listCostCenter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fcp = req.arg(0);
        String site = req.arg(1);
        String ifcap = store.piece("RMPR6699", site, "4", 1);
        if (ifcap.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "IFCAP Site is undefined in #669.9");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("PRC4201")) {
            String s = store.piece("PRC4201", ien, "0", 1);
            if (s.startsWith(fcp) || fcp.isEmpty()) {
                out.add(ien + "^" + s);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse listPcard(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String site = req.arg(1);
        String ifcap = store.piece("RMPR6699", site, "4", 1);
        if (ifcap.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "IFCAP Site is undefined in #669.9");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("PRC4405")) {
            String holder = store.piece("PRC4405", ien, "0", 1);
            if (holder.equals(duz)) {
                String card = store.piece("PRC4405", ien, "0", 2);
                out.add(ien + "^" + card);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlItemList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("RMPR6641", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String wo = store.piece("RMPR6641", ien, "0", 13);
        if (wo.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        out.add("WO^" + wo);
        String rmpra = store.piece("RMPR6641", ien, "0", 8);
        if (!rmpra.isEmpty()) {
            String stn = store.piece("RMPR668", rmpra, "0", 7);
            String dfn = store.piece("RMPR668", rmpra, "0", 2);
            out.add("STN^" + stn);
            out.add("DFN^" + dfn);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlPrint(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmpra = req.arg(0);
        if (rmpra.isEmpty() || !store.exists("RMPR6641", rmpra)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        String inst = store.piece("RMPR6641", rmpra, "0", 15);
        String dfn = store.piece("RMPR6641", rmpra, "0", 2);
        List<String> out = new ArrayList<>();
        out.add("           REQUEST AND RECEIPT FOR PROSTHETIC APPLIANCES OR SERVICES           ");
        out.add("INSTITUTION^" + inst);
        out.add("DFN^" + dfn);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlSuspenseActions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmie68 = req.arg(0);
        String duz = req.arg(1);
        String status = req.arg(2);
        String r6641 = req.arg(3);
        String txt = req.arg(4);
        if (rmie68.isEmpty() || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing required parameters");
        }
        List<String> out = new ArrayList<>();
        out.add("0^Action posted");
        out.add("STATUS^" + status);
        out.add("WO^" + r6641);
        if (!txt.isEmpty()) {
            out.add("NOTE^" + txt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlTechHourRateList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String r6642 = req.arg(0);
        if (r6642.isEmpty() || !store.exists("RMPR6642", r6642)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String rm660 = store.piece("RMPR6642", r6642, "0", 2);
        if (rm660.isEmpty() || "0".equals(rm660)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^No Appliance/Repair record for this work order");
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("RMPR6643")) {
            String linked = store.piece("RMPR6643", ien, "0", 2);
            if (rm660.equals(linked)) {
                String dt = store.piece("RMPR6643", ien, "0", 1);
                out.add(ien + "^" + dt);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ptDem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String dfn = store.piece("RMPR668", ien, "0", 2);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        List<String> out = new ArrayList<>();
        out.add("NAME^" + store.piece("DPT", dfn, "0", 1));
        out.add("SSN^" + store.piece("DPT", dfn, "0", 9));
        out.add("DOB^" + VistaGlobalStore.formatFmDate(store.piece("DPT", dfn, "0", 3)));
        out.add("SEX^" + store.piece("DPT", dfn, "0", 5));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse purchaseOrderControl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sort = req.arg(5);
        String date = req.arg(6);
        if (sort.isEmpty() || date.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("RMPR664")) {
            String status = store.piece("RMPR664", ien, "0", 10);
            if (status.contains("P") || status.contains("O")) {
                String po = store.piece("RMPR664", ien, "0", 1);
                out.add(ien + "^" + po + "^" + status);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse suspenseActions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmie68 = req.arg(0);
        String duz = req.arg(1);
        String status = req.arg(2);
        String r664 = req.arg(3);
        String txt = req.arg(4);
        if (rmie68.isEmpty() || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing required parameters");
        }
        List<String> out = new ArrayList<>();
        out.add("0^Action posted");
        out.add("STATUS^" + status);
        out.add("PO^" + r664);
        if (!txt.isEmpty()) {
            out.add("NOTE^" + txt);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse transListExpanded(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien.isEmpty() || !store.exists("RMPR660", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTHING TO REPORT");
        }
        String dfn = store.piece("RMPR660", ien, "0", 2);
        String vendor = store.piece("RMPR660", ien, "0", 9);
        List<String> out = new ArrayList<>();
        out.add("DATE^" + VistaGlobalStore.formatFmDate(store.piece("RMPR660", ien, "0", 1)));
        out.add("PATIENT^" + store.piece("DPT", dfn, "0", 1));
        out.add("SSN^" + store.piece("DPT", dfn, "0", 9));
        out.add("DOB^" + VistaGlobalStore.formatFmDate(store.piece("DPT", dfn, "0", 3)));
        if (!vendor.isEmpty()) {
            out.add("VENDOR^" + store.piece("PRC440", vendor, "0", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse createPo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String site = req.arg(2);
        if (duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^User Is Undefined");
        }
        String ifcap = store.piece("RMPR6699", site, "4", 1);
        if (ifcap.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "IFCAP Site is undefined in #669.9");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^PO created for site " + ifcap);
    }

    private VistaRpc.RpcResponse createWorkOrder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmpra = req.arg(0);
        String site = req.arg(1);
        String r668 = req.arg(2);
        if (rmpra.isEmpty() || !store.exists("RMPR6641", rmpra)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Work order record not found");
        }
        String scr = store.piece("RMPR6641", rmpra, "0", 11);
        String wo = store.piece("RMPR6641", rmpra, "0", 13);
        if (wo.isEmpty()) {
            wo = "WO-" + rmpra;
        }
        List<String> out = new ArrayList<>();
        out.add("0^Work order created");
        out.add("WO^" + wo + "-" + scr);
        out.add("SITE^" + site);
        out.add("R668^" + r668);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse deletePo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String da = req.arg(0);
        if (da.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No record specified");
        }
        if (!store.exists("RMPR664", da)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record " + da + " deleted");
    }

    private VistaRpc.RpcResponse owlAddOnList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String r6642 = req.arg(0);
        if (r6642.isEmpty() || !store.exists("RMPR6642", r6642)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("RMPR66422")) {
            String parent = store.piece("RMPR66422", ien, "0", 1);
            if (r6642.equals(parent)) {
                String item = store.piece("RMPR66422", ien, "0", 2);
                String qty = store.piece("RMPR66422", ien, "0", 3);
                out.add(ien + "^" + item + "^" + qty);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlEnterEditAddOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmaed = req.arg(0);
        String rmie1 = req.arg(1);
        String rmie2 = req.arg(2);
        if (rmie1.isEmpty() || rmie2.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing required parameters");
        }
        if ("D".equals(rmaed)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Add-on deleted");
        }
        List<String> out = new ArrayList<>();
        out.add("0^Add-on saved");
        out.add("WO^" + rmie2);
        out.add("ITEM^" + req.arg(4));
        out.add("QTY^" + req.arg(5));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlEnterEditHcpcs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmaed = req.arg(0);
        String rmie1 = req.arg(3);
        if (rmie1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing work order IEN");
        }
        if ("D".equals(rmaed)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^HCPCS code deleted");
        }
        List<String> out = new ArrayList<>();
        out.add("0^HCPCS code saved");
        out.add("ITEM^" + req.arg(5));
        out.add("HCPCS^" + req.arg(11));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlEnterEditHrsRate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmaed = req.arg(0);
        String rmie1 = req.arg(2);
        String rmie2 = req.arg(3);
        if (rmie1.isEmpty() || rmie2.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Missing required parameters");
        }
        if ("D".equals(rmaed)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Labor entry deleted");
        }
        List<String> out = new ArrayList<>();
        out.add("0^Labor entry saved");
        out.add("WO^" + rmie2);
        out.add("HOURS^" + req.arg(5));
        out.add("RATE^" + req.arg(6));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse owlLockFile(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmie1 = req.arg(0);
        if (rmie1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^No record specified");
        }
        if (!store.exists("RMPR6641", rmie1)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Record not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }
}