package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S22RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "OR";
    }

    @Override
    public int packageIen() {
        return 170;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORWTPP SAVEPLD",
                "ORWTPP SAVESURR",
                "ORWTPP SAVET",
                "ORWTPP SETCOMBO",
                "ORWTPP SETDCOS",
                "ORWTPP SETIMG",
                "ORWTPP SETOTHER",
                "ORWTPP SETREM",
                "ORWTPP SETSUB",
                "ORWTPP SORTDEF",
                "ORWTPP SURRDFLT",
                "ORWTPP TEAMS",
                "ORWTPR GETARCHP",
                "ORWTPR OCDESC",
                "ORWU CLINLOC",
                "ORWU DEFAULT DIVISION",
                "ORWU DT",
                "ORWU HOSPLOC",
                "ORWU INPLOC",
                "ORWU MOBAPP",
                "ORWU NEWPERS",
                "ORWU OVERDL",
                "ORWU PATCH",
                "ORWU SYSPARAM"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORWTPP SAVEPLD" -> savePld(req);
            case "ORWTPP SAVESURR" -> saveSurr(req, store);
            case "ORWTPP SAVET" -> saveT(req, store);
            case "ORWTPP SETCOMBO" -> setCombo(req, store);
            case "ORWTPP SETDCOS" -> setDcos(req, store);
            case "ORWTPP SETIMG" -> setImg(req, store);
            case "ORWTPP SETOTHER" -> setOther(req, store);
            case "ORWTPP SETREM" -> setRem(req, store);
            case "ORWTPP SETSUB" -> setSub(req, store);
            case "ORWTPP SORTDEF" -> sortDef(req, store);
            case "ORWTPP SURRDFLT" -> surrDflt(req);
            case "ORWTPP TEAMS" -> teams(req, store);
            case "ORWTPR GETARCHP" -> getArchp(req, store);
            case "ORWTPR OCDESC" -> ocDesc(req, store);
            case "ORWU CLINLOC" -> clinLoc(req, store);
            case "ORWU DEFAULT DIVISION" -> defDiv(req, store);
            case "ORWU DT" -> dt(req);
            case "ORWU HOSPLOC" -> hospLoc(req, store);
            case "ORWU INPLOC" -> inpLoc(req, store);
            case "ORWU MOBAPP" -> mobApp(req);
            case "ORWU NEWPERS" -> newPers(req, store);
            case "ORWU OVERDL" -> overDl(req);
            case "ORWU PATCH" -> patch(req);
            case "ORWU SYSPARAM" -> sysParam(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse savePld(VistaRpc.RpcRequest req) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO USER");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^SAVED");
    }

    // ---- CANDIDATE 7: ORWTPP SAVESURR ----
    private VistaRpc.RpcResponse saveSurr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        if (info == null) {
            info = "";
        }
        String surr = VistaGlobalStore.pieceOf(info, "^", 1);
        if (surr == null) {
            surr = "";
        }
        surr = surr.trim();
        long surrNum = 0L;
        if (!surr.isEmpty()) {
            try {
                surrNum = Long.parseLong(surr);
            } catch (NumberFormatException e) {
                surrNum = 0L;
            }
        }
        if (surrNum <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Invalid Internal Entry Number for surrogate (" + surr + ")");
        }
        String zero = store.get("VA200", String.valueOf(surrNum), "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "0^Invalid Internal Entry Number for surrogate (" + surr + ")");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 6: ORWTPP SAVET ----
    private VistaRpc.RpcResponse saveT(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cls = req.arg(0);
        if (cls == null) {
            cls = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SAVET^ORWTPN: saves titles for current user in TIU(8926) preferences.
        // Best-effort: OK=1 on success. Validate user exists in NEW PERSON.
        String zero = store.get("VA200", duz, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 7: ORWTPP SETCOMBO ----
    private VistaRpc.RpcResponse setCombo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String values = req.arg(0);
        if (values == null) {
            values = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETCOMBO^ORWTPT: saves combo list definition for user.
        // Best-effort: OK=1 on success. Validate user exists in NEW PERSON.
        String zero = store.get("VA200", duz, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 6: ORWTPP SETDCOS ----
    private VistaRpc.RpcResponse setDcos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        if (value == null) {
            value = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETDCOS^ORWTPN: sets default cosigner for user in TIU(8926) preferences.
        // Validate the value is a valid NEW PERSON IEN if non-zero.
        String v = value.trim();
        long vNum = 0L;
        if (!v.isEmpty()) {
            try {
                vNum = Long.parseLong(v);
            } catch (NumberFormatException e) {
                vNum = 0L;
            }
        }
        if (vNum > 0) {
            String zero = store.get("VA200", String.valueOf(vNum), "0");
            if (zero == null || zero.isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "0");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 2: ORWTPP SETIMG ----
    private VistaRpc.RpcResponse setImg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String max = req.arg(0);
        String start = req.arg(1);
        String stop = req.arg(2);
        if (max == null) {
            max = "";
        }
        if (start == null) {
            start = "";
        }
        if (stop == null) {
            stop = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETIMG^ORWTPO saves image report defaults via XPAR for the user.
        // Validate the user exists in NEW PERSON.
        String zero = store.get("VA200", duz, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 4: ORWTPP SETOTHER ----
    private VistaRpc.RpcResponse setOther(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String info = req.arg(0);
        if (info == null) {
            info = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String zero = store.get("VA200", duz, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETOTHER^ORWTPO always sets OK=1 (XPAR EN calls are best-effort).
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 10: ORWTPP SETREM ----
    private VistaRpc.RpcResponse setRem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String zero = store.get("VA200", duz, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETREM^ORWTPR always sets OK=1 (XPAR EN calls are best-effort).
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 3: ORWTPP SETSUB ----
    private VistaRpc.RpcResponse setSub(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        if (value == null) {
            value = "";
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // SETSUB^ORWTPN: VALUE must be 0 or 1 (else OK=0).
        String v = value.trim();
        long vNum;
        try {
            vNum = Long.parseLong(v);
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (vNum != 0L && vNum != 1L) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        // If user has no TIU(8926) preferences and VALUE=0, no-op success.
        // If user has no preferences and VALUE=1, create entry (best-effort).
        // Either way OK=1.
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 3: ORWTPP SORTDEF ----
    private VistaRpc.RpcResponse sortDef(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String val = null;
        try {
            val = k.xparGet("USR.`" + duz + "^DIV^SYS^PKG", "ORWOR SORT ORDER", "1");
        } catch (RuntimeException e) {
            val = null;
        }
        if (val == null || val.isEmpty()) {
            val = "A";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse surrDflt(VistaRpc.RpcRequest req) {
        String action = req.arg(0);
        if ("SAVE".equals(action)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^SAVED");
        }
        if ("GET".equals(action)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ACTION IS INVALID");
    }

    // ---- CANDIDATE 4: ORWTPP TEAMS ----
    private VistaRpc.RpcResponse teams(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        List<String> out = new ArrayList<>();
        // TEAMS^ORWTPT: iterate ^OR(100.21) personal lists where user is a member.
        // ^OR(100.21,listIen,1,memberIen,0) = userIen
        // ^OR(100.21,listIen,0) = name^P
        String listIen = "";
        while (!(listIen = store.treeOrder("OR", 1, "100.21", listIen)).isEmpty()) {
            if (listIen == null || listIen.isEmpty()) {
                break;
            }
            String zero = store.treeGet("OR", "100.21", listIen, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String listName = VistaGlobalStore.pieceOf(zero, "^", 1);
            String listType = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (listName == null || listName.isEmpty()) {
                continue;
            }
            // Check membership
            boolean member = false;
            String memIen = "";
            while (!(memIen = store.treeOrder("OR", 1, "100.21", listIen, "1", memIen)).isEmpty()) {
                if (memIen == null || memIen.isEmpty()) {
                    break;
                }
                String memZero = store.treeGet("OR", "100.21", listIen, "1", memIen, "0");
                if (memZero == null) {
                    continue;
                }
                String memUser = VistaGlobalStore.pieceOf(memZero, "^", 1);
                if (duz.equals(memUser)) {
                    member = true;
                    break;
                }
            }
            if (!member) {
                continue;
            }
            // Build: ien^name^type^name^^1^^creationDate
            String created = "";
            String node11 = store.treeGet("OR", "100.21", listIen, "11");
            if (node11 != null) {
                created = VistaGlobalStore.pieceOf(node11, "^", 2);
            }
            String type = (listType == null || listType.isEmpty()) ? "P" : listType;
            out.add(listIen + "^" + listName + "^" + type + "^" + listName + "^^1^^" + created);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- CANDIDATE 1: ORWU DT ----
    private VistaRpc.RpcResponse dt(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String datePart = x;
        String timePart = "";
        int at = x.indexOf('@');
        if (at >= 0) {
            datePart = x.substring(0, at);
            timePart = x.substring(at + 1);
        }
        if (!timePart.isEmpty()) {
            String stripped = timePart.replace(":", "");
            if (!stripped.isEmpty() && "00000000".contains(stripped)) {
                timePart = "00:00:01";
            }
        }
        String fm = VistaGlobalStore.formatFmDate(datePart);
        if (fm == null) {
            fm = "";
        }
        if (!timePart.isEmpty() && !fm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), fm + "@" + timePart);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), fm);
    }

    // ---- CANDIDATE 5: ORWTPR OCDESC ----
    private VistaRpc.RpcResponse ocDesc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        int ienNum;
        try {
            ienNum = Integer.parseInt(ien.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        if (ienNum < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ienStr = String.valueOf(ienNum);
        List<String> out = new ArrayList<>();
        String zero = store.treeGet("ORD", "100.8", ienStr, "0");
        out.add(zero == null ? "" : VistaGlobalStore.pieceOf(zero, "^", 1));
        out.add("");
        String num = "";
        while (!(num = store.treeOrder("ORD", 1, "100.8", ienStr, "1", num)).isEmpty()) {
            if (num == null || num.isEmpty()) {
                break;
            }
            String line = store.treeGet("ORD", "100.8", ienStr, "1", num, "0");
            out.add(line == null ? "" : line);
        }
        out.add("");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ---- CANDIDATE 11: ORWTPR GETARCHP ----
    private VistaRpc.RpcResponse getArchp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        long max = 0L;
        try {
            List<String> list = k.xparGetListWinningEntity("DIV^SYS^PKG", "ORB ARCHIVE PERIOD");
            if (list != null) {
                for (String entry : list) {
                    if (entry == null) {
                        continue;
                    }
                    String val = VistaGlobalStore.pieceOf(entry, "^", 2);
                    if (val == null || val.isEmpty()) {
                        continue;
                    }
                    try {
                        long n = Long.parseLong(val.trim());
                        if (n > max) {
                            max = n;
                        }
                    } catch (NumberFormatException ignore) {
                        // skip
                    }
                }
            }
        } catch (RuntimeException e) {
            // fall through with max=0
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(max));
    }

    // ---- CANDIDATE 9: ORWU CLINLOC ----
    private VistaRpc.RpcResponse clinLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return locList(req, store, "C");
    }

    private VistaRpc.RpcResponse defDiv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("VA200", duz, "2");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    // ---- CANDIDATE 8: ORWU HOSPLOC ----
    private VistaRpc.RpcResponse hospLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return locList(req, store, "CW");
    }

    // ---- CANDIDATE 10: ORWU INPLOC ----
    private VistaRpc.RpcResponse inpLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return locList(req, store, "W");
    }

    /**
     * Shared implementation of CLINLOC/HOSPLOC/INPLOC^ORWU.
     * Walks ^SC("B",name,ien) xref in $O order, filtering by location type
     * (piece 3 of ^SC(ien,0)) and active status (ACTLOC^ORWU).
     * Returns up to 44 entries of "ien^name".
     */
    private VistaRpc.RpcResponse locList(VistaRpc.RpcRequest req, VistaGlobalStore store, String allowedTypes) {
        String from = req.arg(0);
        String dirArg = req.arg(1);
        if (from == null) {
            from = "";
        }
        int dir = 1;
        if (dirArg != null && !dirArg.isEmpty()) {
            try {
                int d = Integer.parseInt(dirArg.trim());
                if (d < 0) {
                    dir = -1;
                }
            } catch (NumberFormatException ignore) {
                dir = 1;
            }
        }
        List<String> out = new ArrayList<>();
        final int max = 44;
        String name = from;
        while (out.size() < max) {
            name = store.treeOrder("SC", dir, "B", name);
            if (name == null || name.isEmpty()) {
                break;
            }
            String ien = "";
            while (out.size() < max) {
                ien = store.treeOrder("SC", dir, "B", name, ien);
                if (ien == null || ien.isEmpty()) {
                    break;
                }
                String zero = store.treeGet("SC", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String type = VistaGlobalStore.pieceOf(zero, "^", 3);
                if (type == null || type.isEmpty() || allowedTypes.indexOf(type.charAt(0)) < 0) {
                    continue;
                }
                if (!isActiveLoc(store, ien)) {
                    continue;
                }
                out.add(ien + "^" + name);
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    /**
     * ACTLOC^ORWU: a location is active if it is not out-of-service.
     * Uses ^SC(ien,"OOS","AINV",...) inverse-date xref (DGPMDDCF WIN logic).
     * If no OOS entry exists, the location is active.
     */
    private boolean isActiveLoc(VistaGlobalStore store, String ien) {
        // Find most recent OOS entry via inverse date xref.
        String inv = store.treeOrder("SC", -1, ien, "OOS", "AINV", "");
        if (inv == null || inv.isEmpty()) {
            return true;
        }
        // inv is 9999998.9 - date; get the OOS record ien
        String oosIen = store.treeOrder("SC", 1, ien, "OOS", "AINV", inv, "");
        if (oosIen == null || oosIen.isEmpty()) {
            return true;
        }
        String oosZero = store.treeGet("SC", ien, "OOS", oosIen, "0");
        if (oosZero == null || oosZero.isEmpty()) {
            return true;
        }
        String inactive = VistaGlobalStore.pieceOf(oosZero, "^", 6);
        if (inactive == null || inactive.isEmpty() || "0".equals(inactive)) {
            return true;
        }
        // Has inactive flag; check reactivation date (piece 4)
        String react = VistaGlobalStore.pieceOf(oosZero, "^", 4);
        if (react == null || react.isEmpty()) {
            return false;
        }
        String today = VistaKernelLib.dtFm();
        if (today == null || today.isEmpty()) {
            return false;
        }
        try {
            double reactD = Double.parseDouble(react);
            double todayD = Double.parseDouble(today);
            return reactD < todayD;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private VistaRpc.RpcResponse mobApp(VistaRpc.RpcRequest req) {
        String app = req.arg(0);
        if (app == null) {
            app = "";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse newPers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        if (from == null) {
            from = "";
        }
        List<String> out = new ArrayList<>();
        List<String> names = store.searchByNamePrefix("VA200", from, 44);
        if (names != null) {
            List<String> iens = store.orderIens("VA200");
            if (iens != null) {
                for (String name : names) {
                    if (name == null || name.isEmpty()) {
                        continue;
                    }
                    for (String ien : iens) {
                        String zero = store.get("VA200", ien, "0");
                        if (zero == null) {
                            continue;
                        }
                        String nm = VistaGlobalStore.pieceOf(zero, "^", 1);
                        if (!name.equals(nm)) {
                            continue;
                        }
                        out.add(ien + "^" + name);
                        if (out.size() >= 44) {
                            break;
                        }
                    }
                    if (out.size() >= 44) {
                        break;
                    }
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse overDl(VistaRpc.RpcRequest req) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse patch(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse sysParam(VistaRpc.RpcRequest req) {
        Map<String, String> temp = new LinkedHashMap<>();
        temp.put("reEvaluateReminders", "0");
        temp.put("cpWordCopy", "0");
        temp.put("cpPercentCopy", "0");
        temp.put("cpViewCopy", "0");
        temp.put("cpIdentifiers", "");
        List<String> out = new ArrayList<>();
        for (Map.Entry<String, String> e : temp.entrySet()) {
            out.add(e.getKey() + "^" + e.getValue());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }
}
