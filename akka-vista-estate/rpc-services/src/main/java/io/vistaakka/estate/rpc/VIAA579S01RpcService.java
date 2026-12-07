package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VIAA579S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VIAA";
    }

    @Override
    public int packageIen() {
        return 579;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VIAA ENG GET PRIMARY STATION",
                "VIAA GET CATHLAB PATCH STATUS",
                "VIAA GET PATIENT DATA",
                "VIAA ENG GET CATEGORY",
                "VIAA ENG GET DATA",
                "VIAA ENG GET EQUIPMENT",
                "VIAA ENG GET LOCATION",
                "VIAA GET EMPLOYEE DATA",
                "VIAA GET INVENTORY POINT ITEMS",
                "VIAA ENG ASSET MOVE",
                "VIAA GET ITEM MASTER UPDATE",
                "VIAA SET PAR LEVELS IN GIP",
                "VIAA SET QUANTITY ON HAND");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VIAA ENG GET PRIMARY STATION" -> primaryStation(req, store);
            case "VIAA GET CATHLAB PATCH STATUS" -> cathlabPatchStatus(req, store);
            case "VIAA GET PATIENT DATA" -> patientData(req, store);
            case "VIAA ENG GET CATEGORY" -> engCategory(req, store);
            case "VIAA ENG GET DATA" -> engData(req, store);
            case "VIAA ENG GET EQUIPMENT" -> engEquipment(req, store);
            case "VIAA ENG GET LOCATION" -> engLocation(req, store);
            case "VIAA GET EMPLOYEE DATA" -> employeeData(req, store);
            case "VIAA GET INVENTORY POINT ITEMS" -> inventoryPointItems(req, store);
            case "VIAA ENG ASSET MOVE" -> assetMove(req, store);
            case "VIAA GET ITEM MASTER UPDATE" -> itemMasterUpdate(req, store);
            case "VIAA SET PAR LEVELS IN GIP" -> setParLevels(req, store);
            case "VIAA SET QUANTITY ON HAND" -> setQuantityOnHand(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: PINGRP^VIAAMB1
    // S PSTATION=+$P($G(^DIC(6910,1,0)),U,2)
    // S RETSTA=PSTATION
    private VistaRpc.RpcResponse primaryStation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // ^DIC(6910,1,0) -> global "DIC", file 6910, ien 1, node 0
        String node = store.treeGet("DIC", "6910", "1", "0");
        String station = VistaGlobalStore.pieceOf(node, "^", 2);
        station = VistaKernelLib.trim(station);
        String numeric = numericPrefix(station);
        if (numeric.isEmpty()) {
            numeric = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), numeric);
    }

    // RPC 2: PINGRP^VIAAMB2
    // S RTLSVER=$$VERSION^XPDUTL("VIAA")
    // S PATCHED=$$PATCH^XPDUTL("VIAA*1.0*4")
    // I +$G(RTLSVER)=1,$G(PATCHED)=1 S RETSTA="RTLS INSTALLED^1^VIAA*1.0*4"
    private VistaRpc.RpcResponse cathlabPatchStatus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patch = "VIAA*1.0*4";
        String rtlsVer = xpdVersion(store, "VIAA");
        boolean patched = xpdPatch(store, patch);
        boolean installed = numericPrefix(rtlsVer).equals("1");
        if (installed && patched) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "RTLS INSTALLED^1^" + patch);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    // $$VERSION^XPDUTL(pkg) -> version string of installed package (File #9.4)
    // ^DIC(9.4,ien,"VERSION") holds the version string
    private String xpdVersion(VistaGlobalStore store, String pkg) {
        String ien = findPackageIen(store, pkg);
        if (ien == null) {
            return "";
        }
        String ver = store.treeGet("DIC", "9.4", ien, "VERSION");
        if (ver == null) {
            ver = "";
        }
        return ver;
    }

    // $$PATCH^XPDUTL(patch) -> 1 if patch installed, else 0
    // Patch format: PKG*VER*PATCHNUM
    // ^DIC(9.4,PKGIEN,22,"B",VER,VERIEN) -> version subfile
    // ^DIC(9.4,PKGIEN,22,VERIEN,"PAH","B",PATCHNUM,0) -> patch entry
    private boolean xpdPatch(VistaGlobalStore store, String patch) {
        if (patch == null || patch.isEmpty()) {
            return false;
        }
        String[] parts = patch.split("\\*", -1);
        if (parts.length < 3) {
            return false;
        }
        String pkgName = parts[0];
        String verName = parts[1];
        String patchNum = parts[2];
        String pkgIen = findPackageIen(store, pkgName);
        if (pkgIen == null) {
            return false;
        }
        // Find version subfile ien via "B" index
        String verIen = store.treeGet("DIC", "9.4", pkgIen, "22", "B", verName, "0");
        if (verIen == null || verIen.isEmpty()) {
            return false;
        }
        // Check patch by number
        String hit = store.treeGet("DIC", "9.4", pkgIen, "22", verIen, "PAH", "B", patchNum, "0");
        if (hit != null) {
            return true;
        }
        // Check patch with " SEQ" suffix
        String seqHit = store.treeGet("DIC", "9.4", pkgIen, "22", verIen, "PAH", "B", patchNum + " SEQ", "0");
        if (seqHit != null) {
            return true;
        }
        return false;
    }

    // $$LKPKG^XPDUTL(pkg) -> package ien from ^DIC(9.4,"B",name)
    private String findPackageIen(VistaGlobalStore store, String pkg) {
        if (pkg == null || pkg.isEmpty()) {
            return null;
        }
        String ien = store.treeGet("DIC", "9.4", "B", pkg, "0");
        if (ien != null && !ien.isEmpty()) {
            return ien;
        }
        // Fallback: scan "B" index
        String key = "";
        while (!(key = store.treeOrder("DIC", 1, "9.4", "B", key)).isEmpty()) {
            String v = store.treeGet("DIC", "9.4", "B", key, "0");
            if (v != null && !v.isEmpty()) {
                return v;
            }
        }
        return null;
    }

    // RPC 3: RTLSPT^VIAAPTR
    private VistaRpc.RpcResponse patientData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        String dataId = req.arg(1);
        if (reqData == null) {
            reqData = "";
        }
        if (dataId == null) {
            dataId = "";
        }
        if (reqData.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-400^REQDATA must be the keyword 'SSN' or 'ICN'"));
        }
        if (dataId.isEmpty()) {
            if ("SSN".equals(reqData)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^SSN cannot be null"));
            }
            if ("ICN".equals(reqData)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^ICN cannot be null"));
            }
        }
        if (!"SSN".equals(reqData) && !"ICN".equals(reqData)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-400^REQDATA must be the keyword 'SSN' or 'ICN'"));
        }
        String ien;
        if ("ICN".equals(reqData)) {
            ien = findPatientByIcn(store, dataId);
        } else {
            ien = findPatientBySsn(store, dataId);
        }
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-404^(" + dataId + ") not a recognized " + reqData));
        }
        String node = store.get("DPT", ien, "0");
        String ssn = VistaGlobalStore.pieceOf(node, "^", 9);
        String icn = store.piece("DPT", ien, "991", 1);
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String sex = VistaGlobalStore.pieceOf(node, "^", 2);
        String dob = VistaGlobalStore.pieceOf(node, "^", 3);
        String roomBed = VistaGlobalStore.pieceOf(node, "^", 101);
        String ward = VistaGlobalStore.pieceOf(node, "^", 10);
        String line = ien + "^" + nz(ssn) + "^" + nz(icn) + "^" + nz(name) + "^" + nz(sex)
                + "^" + nz(dob) + "^" + nz(roomBed) + "^" + nz(ward);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(line));
    }

    private String findPatientBySsn(VistaGlobalStore store, String ssn) {
        for (String ien : store.orderIens("DPT")) {
            String v = store.piece("DPT", ien, "0", 9);
            if (ssn.equals(v)) {
                return ien;
            }
        }
        return null;
    }

    private String findPatientByIcn(VistaGlobalStore store, String icn) {
        for (String ien : store.orderIens("DPT")) {
            String v = store.piece("DPT", ien, "991", 1);
            if (icn.equals(v)) {
                return ien;
            }
        }
        return null;
    }

    // RPC 4: GETCAT^VIAAEUT
    private VistaRpc.RpcResponse engCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        String dataId = req.arg(1);
        if ((reqData == null || reqData.isEmpty()) && (dataId == null || dataId.isEmpty())) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^REQDATA and DATAID parameters are missing."));
        }
        if (reqData == null || reqData.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^REQDATA parameter is null. Legal values are: CATEGORY, NAME, and IEN."));
        }
        if (dataId == null || dataId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^DATAID is null. Legal values are: keyword 'ALL', a category name, or a number greater than zero."));
        }
        if (!"CATEGORY".equals(reqData) && !"NAME".equals(reqData) && !"IEN".equals(reqData)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^REQDATA parameter not recognized."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String name = store.get("DIC4", ien, "0");
            if (name == null) {
                continue;
            }
            String catName = VistaGlobalStore.pieceOf(name, "^", 1);
            if ("ALL".equalsIgnoreCase(dataId)
                    || ("IEN".equals(reqData) && dataId.equals(ien))
                    || ("NAME".equals(reqData) && dataId.equalsIgnoreCase(catName))
                    || ("CATEGORY".equals(reqData) && dataId.equalsIgnoreCase(catName))) {
                out.add(ien + "^" + catName);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^No category entries found."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 5: RTLSDTEX^VIAAEAD
    private VistaRpc.RpcResponse engData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        String dataId = req.arg(1);
        if (reqData == null || reqData.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^REQDATA parameter is null."));
        }
        if (dataId == null || dataId.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^DATAID parameter is null."));
        }
        String global;
        if ("EQUIPMENT".equals(reqData)) {
            global = "DIC4";
        } else if ("CATEGORY".equals(reqData)) {
            global = "DIC4";
        } else if ("LOCATION".equals(reqData)) {
            global = "DIC4";
        } else {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^REQDATA parameter not recognized."));
        }
        List<String> out = new ArrayList<>();
        if ("ALL".equalsIgnoreCase(dataId)) {
            for (String ien : store.orderIens(global)) {
                out.add(ien);
            }
        } else {
            if (!store.exists(global, dataId)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^Entry " + dataId + " not found."));
            }
            String node = store.get(global, dataId, "0");
            out.add(dataId + "^" + (node == null ? "" : node));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^No data found."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 6: LASTEE^VIAAEUT
    private VistaRpc.RpcResponse engEquipment(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        if (reqData == null || reqData.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^EE number cannot be null for look up in EQUIPMENT INV. file, #6914."));
        }
        long last;
        try {
            last = Long.parseLong(reqData.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^" + reqData + " is not a legal EE number in the EQUIPMENT INV. file, #6914."));
        }
        if (last < 1 || last > 9999999999L) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^" + reqData + " is not a legal EE number in the EQUIPMENT INV. file, #6914."));
        }
        if (!store.exists("DIC4", reqData)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^EE number " + reqData + " was not found in the EQUIPMENT INV. file, #6914."));
        }
        List<String> iens = store.orderIens("DIC4");
        List<String> out = new ArrayList<>();
        for (String ien : iens) {
            try {
                if (Long.parseLong(ien) > last) {
                    out.add(ien);
                }
            } catch (NumberFormatException ignored) {
                // skip non-numeric
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^No new EE entries found."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 7: GETLOC^VIAAEUT
    private VistaRpc.RpcResponse engLocation(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        if (reqData == null || reqData.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Location cannot be null for look up in the SPACE file, #6928."));
        }
        if (!"LOCATION".equals(reqData)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Keyword 'LOCATION' is missing."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC4")) {
            String node = store.get("DIC4", ien, "0");
            if (node == null) {
                continue;
            }
            String room = VistaGlobalStore.pieceOf(node, "^", 1);
            String bldNum = VistaGlobalStore.pieceOf(node, "^", 5);
            String bldPtr = VistaGlobalStore.pieceOf(node, "^", 51);
            String div = VistaGlobalStore.pieceOf(node, "^", 6);
            String wing = VistaGlobalStore.pieceOf(node, "^", 10);
            String serv = VistaGlobalStore.pieceOf(node, "^", 15);
            String invLoc = VistaGlobalStore.pieceOf(node, "^", 19);
            out.add(ien + "^" + room + "^" + bldNum + "^" + bldPtr + "^" + div + "^" + wing + "^" + serv + "^" + invLoc);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^No locations found."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // RPC 8: RTLSNP^VIAANPR
    private VistaRpc.RpcResponse employeeData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqData = req.arg(0);
        String dataId = req.arg(1);
        if (reqData == null || reqData.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^REQDATA parameter is null.");
        }
        if (dataId == null || dataId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^DATAID parameter is null.");
        }
        List<String> out = new ArrayList<>();
        if ("IEN".equals(reqData)) {
            if (!store.exists("VA200", dataId)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-404^Employee " + dataId + " not found.");
            }
            out.add(formatEmployee(store, dataId));
        } else if ("NAME".equals(reqData)) {
            List<String> matches = store.searchByNamePrefix("VA200", dataId, 100);
            for (String ien : matches) {
                out.add(formatEmployee(store, ien));
            }
        } else {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^REQDATA parameter not recognized.");
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-404^No employees found.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.join("\n", out));
    }

    private String formatEmployee(VistaGlobalStore store, String ien) {
        String node = store.get("VA200", ien, "0");
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String div = store.piece("VA200", ien, "16", 1);
        String sex = VistaGlobalStore.pieceOf(node, "^", 4);
        String dob = VistaGlobalStore.pieceOf(node, "^", 5);
        String title = VistaGlobalStore.pieceOf(node, "^", 8);
        String service = store.piece("VA200", ien, "29", 1);
        String username = VistaGlobalStore.pieceOf(node, "^", 100);
        return ien + "^" + nz(name) + "^" + nz(div) + "^" + nz(sex) + "^" + nz(dob) + "^" + nz(title) + "^" + nz(service) + "^" + nz(username);
    }

    // RPC 9: IPQRY^VIAAIPDE
    private VistaRpc.RpcResponse inventoryPointItems(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ipName = req.arg(0);
        if (ipName == null || ipName.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Inventory Point name cannot be null"));
        }
        if ("0".equals(ipName)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Inventory Point cannot be zero"));
        }
        String ipIen = findInventoryPoint(store, ipName);
        if (ipIen == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^Inventory Point " + ipName + " is invalid"));
        }
        List<String> out = new ArrayList<>();
        for (String item : store.orderIens("PSRX")) {
            String desc = store.get("PSRX", item, "0");
            if (desc == null) {
                continue;
            }
            String shortDesc = VistaGlobalStore.pieceOf(desc, "^", 1);
            out.add(ipName + "^" + item + "^" + shortDesc);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^No items found in Inventory Point " + ipName));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String findInventoryPoint(VistaGlobalStore store, String ipName) {
        for (String ien : store.orderIens("PSRX")) {
            String name = store.piece("PSRX", ien, "0", 1);
            if (ipName.equals(name)) {
                return ien;
            }
        }
        return null;
    }

    // RPC 10: EQMVUPD^VIAAEAD
    private VistaRpc.RpcResponse assetMove(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aemsId = req.arg(0);
        String roomNum = req.arg(1);
        String tmstmp = req.arg(2);
        if (aemsId == null || aemsId.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^AEMS IEN not specified for look up in the EQUIPMENT INV. file, #6914");
        }
        if (!store.exists("DIC4", aemsId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-404^AEMS IEN " + aemsId + " was not found in the EQUIPMENT INV. file, #6914");
        }
        if (roomNum == null || roomNum.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^Room Number not specified for look up in the ENG SPACE file, #6928");
        }
        if (!store.exists("DIC4", roomNum)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-404^Room number " + roomNum + " not found in the ENG SPACE file, #6928");
        }
        if (tmstmp == null || tmstmp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-400^Time Stamp of equipment move not specified");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^update successful");
    }

    // RPC 11: ITEM^VIAAIMUP
    private VistaRpc.RpcResponse itemMasterUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ipName = req.arg(0);
        String item = req.arg(1);
        if (ipName == null || ipName.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Inventory Point name cannot be null"));
        }
        String ipIen = findInventoryPoint(store, ipName);
        if (ipIen == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^" + ipName + " is not a legal Inventory Point"));
        }
        if (item == null || item.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be null"));
        }
        long itemNum;
        try {
            itemNum = Long.parseLong(item.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be zero"));
        }
        if (itemNum == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be zero"));
        }
        if (!store.exists("PSRX", item)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^Item Master # " + item + " not found in File #441"));
        }
        String node = store.get("PSRX", item, "0");
        String desc = VistaGlobalStore.pieceOf(node, "^", 1);
        String avgCost = VistaGlobalStore.pieceOf(node, "^", 2);
        String unitIssue = VistaGlobalStore.pieceOf(node, "^", 3);
        String vendor = VistaGlobalStore.pieceOf(node, "^", 4);
        String gcCode = VistaGlobalStore.pieceOf(node, "^", 5);
        String line = ipName + "^" + item + "^" + nz(desc) + "^" + nz(avgCost) + "^" + nz(unitIssue) + "^" + nz(vendor) + "^" + nz(gcCode);
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(line));
    }

    // RPC 12: SETPAR^VIAAPAR
    private VistaRpc.RpcResponse setParLevels(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ipName = req.arg(0);
        String item = req.arg(1);
        if (ipName == null || ipName.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Inventory Point name not specified"));
        }
        String ipIen = findInventoryPoint(store, ipName);
        if (ipIen == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^" + ipName + " is not a legal Inventory Point"));
        }
        if (item == null || item.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be null"));
        }
        if (!store.exists("PSRX", item)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^Item Master # " + item + " not found in File #441"));
        }
        for (int i = 2; i <= 6; i++) {
            String par = req.arg(i);
            if (par == null || par.isEmpty()) {
                continue;
            }
            try {
                if (Long.parseLong(par.trim()) < 0) {
                    return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Par level cannot be less than zero"));
                }
            } catch (NumberFormatException e) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Par level " + par + " is not a legal number"));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Par levels set successfully"));
    }

    // RPC 13: QOH^VIAASQH
    private VistaRpc.RpcResponse setQuantityOnHand(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ipName = req.arg(0);
        String item = req.arg(1);
        String qty = req.arg(2);
        String qohFlag = req.arg(3);
        if (ipName == null || ipName.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Inventory Point name cannot be null"));
        }
        String ipIen = findInventoryPoint(store, ipName);
        if (ipIen == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-404^" + ipName + " is not a legal Inventory Point"));
        }
        if (item == null || item.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be null"));
        }
        long itemNum;
        try {
            itemNum = Long.parseLong(item.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # received is not legal"));
        }
        if (itemNum == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item Master # cannot be zero"));
        }
        if (!store.exists("PSRX", item)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Item " + item + " does not exist in the Item Master File"));
        }
        if (qty == null || qty.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Invalid quantity on-hand received - cannot be null"));
        }
        long qtyVal;
        try {
            qtyVal = Long.parseLong(qty.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Invalid quantity on-hand " + qty + " received - cannot be negative"));
        }
        if (qtyVal < 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^Invalid quantity on-hand " + qty + " received - cannot be negative"));
        }
        if (!"U".equals(qohFlag) && !"P".equals(qohFlag)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-400^'" + qohFlag + "' is an invalid transaction flag. Only 'U' or 'P' are allowed"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Quantity on-hand set successfully"));
    }

    // ---- helpers ----

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    // MUMPS numeric coercion: leading numeric portion of a string
    private static String numericPrefix(String s) {
        if (s == null) {
            return "";
        }
        String t = s.trim();
        int i = 0;
        if (i < t.length() && (t.charAt(i) == '-' || t.charAt(i) == '+')) {
            i++;
        }
        int start = i;
        boolean dot = false;
        while (i < t.length()) {
            char c = t.charAt(i);
            if (c >= '0' && c <= '9') {
                i++;
            } else if (c == '.' && !dot) {
                dot = true;
                i++;
            } else {
                break;
            }
        }
        if (i == start) {
            return "";
        }
        return t.substring(0, i);
    }
}
