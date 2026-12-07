package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S23RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "SD";
    }

    @Override
    public int packageIen() {
        return 16;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "SDEC CVARAPPT",
                "SDEC DELAG",
                "SDEC DELAGI",
                "SDEC DELRESGP",
                "SDEC DELRGI",
                "SDEC DELRU",
                "SDEC EDIT PAT PRE-REGISTRATION",
                "SDEC EDITAPPT",
                "SDEC EHRPT",
                "SDEC ETHCMGET",
                "SDEC ETHGET",
                "SDEC FACLIST",
                "SDEC FAPPTGET",
                "SDEC GETFAC",
                "SDEC GETREGA",
                "SDEC HIDE",
                "SDEC HOLIDAY",
                "SDEC HOSPLOC",
                "SDEC IMHERE",
                "SDEC NETLOC",
                "SDEC NEWPERS",
                "SDEC NOSHOPAT",
                "SDEC NOSHOW",
                "SDEC OVBOOK"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SDEC CVARAPPT" -> cvarappt(req, store);
            case "SDEC DELAG" -> delag(req, store);
            case "SDEC DELAGI" -> delagi(req, store);
            case "SDEC DELRESGP" -> delresgp(req, store);
            case "SDEC DELRGI" -> delrgi(req, store);
            case "SDEC DELRU" -> delru(req, store);
            case "SDEC EDIT PAT PRE-REGISTRATION" -> prereg(req, store);
            case "SDEC EDITAPPT" -> editappt(req, store);
            case "SDEC EHRPT" -> ehrpt(req, store);
            case "SDEC ETHCMGET" -> ethcmget(req, store);
            case "SDEC ETHGET" -> ethget(req, store);
            case "SDEC FACLIST" -> faclist(req, store);
            case "SDEC FAPPTGET" -> fapptget(req, store);
            case "SDEC GETFAC" -> getfac(req, store);
            case "SDEC GETREGA" -> getrega(req, store);
            case "SDEC HIDE" -> hide(req, store);
            case "SDEC HOLIDAY" -> holiday(req, store);
            case "SDEC HOSPLOC" -> hosploc(req, store);
            case "SDEC IMHERE" -> imhere(req, store);
            case "SDEC NETLOC" -> netloc(req, store);
            case "SDEC NEWPERS" -> newpers(req, store);
            case "SDEC NOSHOPAT" -> noshopat(req, store);
            case "SDEC NOSHOW" -> noshow(req, store);
            case "SDEC OVBOOK" -> ovbook(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse cvarappt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdcl = req.arg(0);
        if (sdcl == null || sdcl.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String val = store.get("SDEC", sdcl, "VARAPPT");
        if (val == null || val.isBlank()) {
            val = store.piece("SDEC", sdcl, "0", 1);
        }
        String flag = (val != null && !val.isBlank() && !val.equals("0")) ? "1" : "0";
        return VistaRpc.RpcResponse.single(req.rpcName(), flag);
    }

    private VistaRpc.RpcResponse delag(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String grp = req.arg(0);
        if (grp == null || grp.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Access Group IEN required");
        }
        if (!store.exists("SDEC", grp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Access Group not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Access Group " + grp + " deleted");
    }

    private VistaRpc.RpcResponse delagi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String ien1 = req.arg(1);
        if (ien == null || ien.isBlank() || ien1 == null || ien1.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Access Group and Access Type required");
        }
        if (!store.exists("SDEC", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Access Group not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Access Group Type " + ien + "/" + ien1 + " deleted");
    }

    private VistaRpc.RpcResponse delresgp(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String grp = req.arg(0);
        if (grp == null || grp.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource Group name required");
        }
        if (!store.exists("SDEC", grp)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource Group not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Resource Group " + grp + " deleted");
    }

    private VistaRpc.RpcResponse delrgi(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String ien1 = req.arg(1);
        if (ien == null || ien.isBlank() || ien1 == null || ien1.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource Group and entry required");
        }
        if (!store.exists("SDEC", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource Group not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Resource Group entry " + ien + "/" + ien1 + " deleted");
    }

    private VistaRpc.RpcResponse delru(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource User IEN required");
        }
        if (!store.exists("SDEC", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Resource User not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Resource User " + ien + " deleted");
    }

    private VistaRpc.RpcResponse prereg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prestat = req.arg(1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        if (prestat == null || prestat.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Pre-registration status required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Pre-registration status updated to " + prestat);
    }

    private VistaRpc.RpcResponse editappt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aptId = req.arg(0);
        String note = req.arg(1);
        String len = req.arg(2);
        if (aptId == null || aptId.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment ID required");
        }
        if (!store.exists("SDEC", aptId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment not found");
        }
        StringBuilder sb = new StringBuilder("1^Appointment ").append(aptId).append(" updated");
        if (note != null && !note.isBlank()) {
            sb.append("; note set");
        }
        if (len != null && !len.isBlank()) {
            sb.append("; length=").append(len);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse ehrpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wid = req.arg(0);
        String dfn = req.arg(1);
        if (wid == null || wid.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Workstation ID required");
        }
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Patient selection event raised for DFN " + dfn);
    }

    private VistaRpc.RpcResponse ethcmget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME^ABBREVIATION");
        for (String ien : store.orderIens("DIC42")) {
            String name = store.get("DIC42", ien, "0");
            String abbr = store.get("DIC42", ien, "1");
            lines.add(ien + "^" + safe(name) + "^" + safe(abbr));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse ethget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME");
        for (String ien : store.orderIens("DIC4")) {
            String name = store.get("DIC4", ien, "0");
            String inactive = store.get("DIC4", ien, "2");
            if (inactive != null && !inactive.isBlank() && !inactive.equals("0")) {
                continue;
            }
            lines.add(ien + "^" + safe(name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse faclist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("STATION^NAME");
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SD40961")) {
            String station = store.piece("SD40961", ien, "0", 1);
            String name = store.piece("SD40961", ien, "0", 2);
            lines.add(safe(station) + "^" + safe(name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse fapptget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String beg = req.arg(1);
        String end = req.arg(2);
        String anc = req.arg(3);
        List<String> lines = new ArrayList<>();
        lines.add("APPTID^CLINIC^DATETIME^STATUS");
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        for (String ien : store.orderIens("SDEC")) {
            String pat = store.piece("SDEC", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String dt = store.piece("SDEC", ien, "0", 2);
            if (beg != null && !beg.isBlank() && dt != null && dt.compareTo(beg) < 0) {
                continue;
            }
            if (end != null && !end.isBlank() && dt != null && dt.compareTo(end) > 0) {
                continue;
            }
            String clinic = store.piece("SDEC", ien, "0", 3);
            String status = store.piece("SDEC", ien, "0", 4);
            lines.add(ien + "^" + safe(clinic) + "^" + safe(dt) + "^" + safe(status));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getfac(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("FACILITY^NAME");
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String facs = store.get("XTV898951", duz, "1");
        if (facs == null || facs.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = facs.split("\\^");
        for (String p : parts) {
            if (p == null || p.isBlank()) {
                continue;
            }
            String name = store.get("DIC4", p, "0");
            lines.add(p + "^" + safe(name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getrega(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String name = store.get("DPT", dfn, "0");
        String dob = store.get("DPT", dfn, ".03");
        String ssn = store.get("DPT", dfn, ".09");
        String sex = store.get("DPT", dfn, ".02");
        String dobFmt = VistaGlobalStore.formatFmDate(dob);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                dfn + "^" + safe(name) + "^" + safe(dobFmt) + "^" + safe(ssn) + "^" + safe(sex));
    }

    private VistaRpc.RpcResponse hide(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME");
        for (String ien : store.orderIens("SC")) {
            String hideFlag = store.get("SC", ien, "2500");
            if (hideFlag != null && !hideFlag.isBlank() && !hideFlag.equals("0")) {
                String name = store.get("SC", ien, "0");
                lines.add(ien + "^" + safe(name));
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse holiday(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String bd = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("IEN^DATE^NAME");
        for (String ien : store.orderIens("SD40961")) {
            String date = store.piece("SD40961", ien, "0", 1);
            if (bd != null && !bd.isBlank() && date != null && date.compareTo(bd) < 0) {
                continue;
            }
            String name = store.piece("SD40961", ien, "0", 2);
            lines.add(ien + "^" + safe(date) + "^" + safe(name));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse hosploc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String p = req.arg(0);
        String maxrec = req.arg(1);
        String lsub = req.arg(2);
        int limit = parseLimit(maxrec, 100);
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME^ABBREVIATION");
        int count = 0;
        for (String ien : store.orderIens("SC")) {
            if (count >= limit) {
                break;
            }
            String name = store.get("SC", ien, "0");
            if (p != null && !p.isBlank() && (name == null || !name.toUpperCase().startsWith(p.toUpperCase()))) {
                continue;
            }
            String abbr = store.get("SC", ien, "1");
            lines.add(ien + "^" + safe(name) + "^" + safe(abbr));
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse imhere(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse netloc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        if (location == null || location.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Location required");
        }
        if (!store.exists("MAG2005", location)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Network Location not found");
        }
        String name = store.get("MAG2005", location, "0");
        String station = store.get("MAG2005", location, "1");
        return VistaRpc.RpcResponse.single(req.rpcName(), location + "^" + safe(name) + "^" + safe(station));
    }

    private VistaRpc.RpcResponse newpers(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdclass = req.arg(0);
        String sdpart = req.arg(1);
        String maxrec = req.arg(2);
        String lsub = req.arg(3);
        int limit = parseLimit(maxrec, 100);
        List<String> lines = new ArrayList<>();
        lines.add("IEN^NAME");
        int count = 0;
        for (String ien : store.orderIens("VA200")) {
            if (count >= limit) {
                break;
            }
            String name = store.get("VA200", ien, "0");
            if (sdpart != null && !sdpart.isBlank()
                    && (name == null || !name.toUpperCase().startsWith(sdpart.toUpperCase()))) {
                continue;
            }
            String cls = store.get("VA200", ien, "1");
            if (sdclass != null && !sdclass.isBlank() && (cls == null || !cls.contains(sdclass))) {
                continue;
            }
            lines.add(ien + "^" + safe(name));
            count++;
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse noshopat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sdcl = req.arg(1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient DFN required");
        }
        List<String> lines = new ArrayList<>();
        lines.add("CLINIC^NOSHOW^DATE");
        for (String ien : store.orderIens("SDEC")) {
            String pat = store.piece("SDEC", ien, "0", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String clinic = store.piece("SDEC", ien, "0", 3);
            if (sdcl != null && !sdcl.isBlank() && !sdcl.equals(clinic)) {
                continue;
            }
            String ns = store.piece("SDEC", ien, "0", 5);
            String dt = store.piece("SDEC", ien, "0", 2);
            lines.add(safe(clinic) + "^" + safe(ns) + "^" + safe(dt));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse noshow(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String aptId = req.arg(0);
        String ns = req.arg(1);
        String userIen = req.arg(2);
        String date = req.arg(3);
        if (aptId == null || aptId.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment ID required");
        }
        if (ns == null || ns.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No-show flag required");
        }
        if (!store.exists("SDEC", aptId)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Appointment not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                "1^Appointment " + aptId + " no-show set to " + ns
                        + (userIen != null && !userIen.isBlank() ? " by user " + userIen : "")
                        + (date != null && !date.isBlank() ? " on " + date : ""));
    }

    private VistaRpc.RpcResponse ovbook(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdcl = req.arg(0);
        String nsdt = req.arg(1);
        String res = req.arg(2);
        if (sdcl == null || sdcl.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic required");
        }
        if (!store.exists("SC", sdcl)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Clinic not found");
        }
        String ovFlag = store.get("SC", sdcl, "1917");
        String allowed = (ovFlag != null && !ovFlag.isBlank() && !ovFlag.equals("0")) ? "1" : "0";
        StringBuilder sb = new StringBuilder(allowed);
        sb.append("^Clinic ").append(sdcl);
        if (nsdt != null && !nsdt.isBlank()) {
            sb.append(" date ").append(nsdt);
        }
        if (res != null && !res.isBlank()) {
            sb.append(" resource ").append(res);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static int parseLimit(String s, int def) {
        if (s == null || s.isBlank()) {
            return def;
        }
        try {
            int v = Integer.parseInt(s.trim());
            return v > 0 ? v : def;
        } catch (NumberFormatException e) {
            return def;
        }
    }
}