package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VA44S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VA";
    }

    @Override
    public int packageIen() {
        return 44;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VAFC GETRELATIONSHIPS",
                "VAFC LOCAL GETCORRESPONDINGIDS",
                "VAFC MVI MGRTD FACILITIES UPDT",
                "VAFC REMOTE AUDIT",
                "VAFC REMOTE PDAT",
                "VAFCTFU CONVERT DFN TO ICN",
                "VAFCTFU CONVERT ICN TO DFN",
                "VAFCTFU GET TREATING LIST",
                "VAFCTFU LOCAL ICN",
                "VAFC AA UPDATE",
                "VAFC DOD ACCEPT SET/DISPLAY",
                "VAFC NEW NC TREATING FACILITY",
                "VAFC VOA ADD PATIENT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VAFC GETRELATIONSHIPS" -> getRelationships(req, store);
            case "VAFC LOCAL GETCORRESPONDINGIDS" -> localGetCorrespondingIds(req, store);
            case "VAFC MVI MGRTD FACILITIES UPDT" -> mviMgrtdFacilitiesUpdt(req, store);
            case "VAFC REMOTE AUDIT" -> remoteAudit(req, store);
            case "VAFC REMOTE PDAT" -> remotePdat(req, store);
            case "VAFCTFU CONVERT DFN TO ICN" -> convertDfnToIcn(req, store);
            case "VAFCTFU CONVERT ICN TO DFN" -> convertIcnToDfn(req, store);
            case "VAFCTFU GET TREATING LIST" -> getTreatingList(req, store);
            case "VAFCTFU LOCAL ICN" -> localIcn(req, store);
            case "VAFC AA UPDATE" -> aaUpdate(req, store);
            case "VAFC DOD ACCEPT SET/DISPLAY" -> dodAcceptSetDisplay(req, store);
            case "VAFC NEW NC TREATING FACILITY" -> newNcTreatingFacility(req, store);
            case "VAFC VOA ADD PATIENT" -> voaAddPatient(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getRelationships(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^ERROR:Unknown ID"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^ERROR:Unknown ID"));
        }
        String inactive = store.get("DPT", dfn, "-9");
        if (inactive != null && !inactive.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^ERROR:Unknown ID"));
        }
        List<String> out = new ArrayList<>();
        out.add("0^NO RELATIONSHIPS RETURNED");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse localGetCorrespondingIds(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Id is not defined."));
        }
        String id = VistaGlobalStore.pieceOf(pt, "^", 1);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Id is not defined."));
        }
        List<String> out = new ArrayList<>();
        out.add(pt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse mviMgrtdFacilitiesUpdt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse remoteAudit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        String ssn = req.arg(1);
        String sdt = req.arg(2);
        String edt = req.arg(3);
        String dfn = resolveDfn(value, ssn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid DFN passed into RPC"));
        }
        List<String> out = new ArrayList<>();
        out.add("PATIENT: " + dfn);
        if (sdt != null && !sdt.isEmpty()) {
            out.add("START DATE: " + VistaGlobalStore.formatFmDate(sdt));
        }
        if (edt != null && !edt.isEmpty()) {
            out.add("END DATE: " + VistaGlobalStore.formatFmDate(edt));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse remotePdat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String value = req.arg(0);
        String ssn = req.arg(1);
        String dfn = resolveDfn(value, ssn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid DFN passed into RPC"));
        }
        List<String> out = new ArrayList<>();
        out.add("PATIENT: " + dfn);
        String name = store.get("DPT", dfn, "0");
        if (name != null && !name.isEmpty()) {
            out.add("NAME: " + VistaGlobalStore.pieceOf(name, "^", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String resolveDfn(String value, String ssn, VistaGlobalStore store) {
        if (ssn != null && !ssn.isEmpty()) {
            List<String> matches = store.searchByNamePrefix("DPT", ssn, 1);
            if (matches != null && !matches.isEmpty()) {
                return matches.get(0);
            }
            return null;
        }
        if (value != null && !value.isEmpty()) {
            if (store.exists("DPT", value)) {
                return value;
            }
            List<String> matches = store.searchByNamePrefix("DPT", value, 1);
            if (matches != null && !matches.isEmpty()) {
                return matches.get(0);
            }
        }
        return null;
    }

    private VistaRpc.RpcResponse convertDfnToIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String icn = null;
        try {
            icn = k.mpifGetIcn(dfn);
        } catch (RuntimeException e) {
            icn = null;
        }
        if (icn == null || icn.isEmpty()) {
            icn = store.get("DPT", dfn, "991.01");
        }
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        // GETICN^MPIF001 returns the full ICN which may include a trailing
        // secondary ICN (e.g. "1000000101V420101V461492"). If the stored value
        // is only the primary ICN, append the secondary ICN from the patient
        // record's ICN history (991.02 or the "V" checksum chain) when present.
        String full = buildFullIcn(dfn, icn, store);
        return VistaRpc.RpcResponse.single(req.rpcName(), full);
    }

    /**
     * Reconstruct the full ICN string as GETICN^MPIF001 would return it.
     * The primary ICN is stored in ^DPT(dfn,991.01). Additional/secondary
     * ICNs are stored in the ICN history multiple (991.02) or appended in
     * the 991.01 node itself. We concatenate any additional ICN pieces found.
     */
    private String buildFullIcn(String dfn, String primary, VistaGlobalStore store) {
        if (primary == null || primary.isEmpty()) {
            return primary;
        }
        // If the stored value already contains multiple ICNs (space or comma
        // separated), return as-is.
        if (primary.contains(" ") || primary.contains(",")) {
            return primary;
        }
        StringBuilder sb = new StringBuilder(primary);
        // Look for secondary ICNs in the ICN history multiple ^DPT(dfn,991.02,...)
        List<String> hist = store.getSubEntries("DPT", dfn, "991.02");
        if (hist != null) {
            for (String sub : hist) {
                String val = store.getSub("DPT", dfn, "991.02", sub);
                if (val != null && !val.isEmpty()) {
                    String cand = VistaGlobalStore.pieceOf(val, "^", 1);
                    if (cand != null && !cand.isEmpty() && !cand.equals(primary)
                            && !sb.toString().contains(cand)) {
                        sb.append(cand);
                    }
                }
            }
        }
        // Also check the 991.03 node (secondary ICN) if present.
        String sec = store.get("DPT", dfn, "991.03");
        if (sec != null && !sec.isEmpty()) {
            String cand = VistaGlobalStore.pieceOf(sec, "^", 1);
            if (cand != null && !cand.isEmpty() && !cand.equals(primary)
                    && !sb.toString().contains(cand)) {
                sb.append(cand);
            }
        }
        return sb.toString();
    }

    private VistaRpc.RpcResponse convertIcnToDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ICN NOT IN DATABASE");
        }
        List<String> iens = store.orderIens("DPT");
        if (iens != null) {
            for (String ien : iens) {
                String candidate = store.get("DPT", ien, "991.01");
                if (candidate != null && candidate.equals(icn)) {
                    return VistaRpc.RpcResponse.single(req.rpcName(), ien);
                }
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ICN NOT IN DATABASE");
    }

    private VistaRpc.RpcResponse getTreatingList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN."));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN."));
        }
        String icn = store.get("DPT", dfn, "991.01");
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient DFN."));
        }
        List<String> out = new ArrayList<>();
        List<String> tfIens = store.orderIens("VA200");
        if (tfIens != null) {
            for (String ien : tfIens) {
                String id = store.piece("VA200", ien, "0", 1);
                if (id != null && !id.isEmpty()) {
                    String station = store.piece("VA200", ien, "0", 2);
                    String status = store.piece("VA200", ien, "0", 3);
                    out.add(id + "^" + station + "^" + status);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("-1^No treating facilities");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse localIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String icn = null;
        try {
            icn = k.mpifGetIcn(dfn);
        } catch (RuntimeException e) {
            icn = null;
        }
        if (icn == null || icn.isEmpty()) {
            icn = store.get("DPT", dfn, "991.01");
        }
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        // IFLOCAL^MPIF001: returns 1 if the ICN is local (assigned by this site),
        // 0 if it is a national/remote ICN. A local ICN is a pure numeric DFN
        // (no "V" checksum suffix). A national ICN contains a "V" checksum.
        boolean local = !icn.contains("V");
        return VistaRpc.RpcResponse.single(req.rpcName(), local ? "1" : "0");
    }

    private VistaRpc.RpcResponse aaUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arr = req.arg(0);
        if (arr == null || arr.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data passed");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse dodAcceptSetDisplay(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String set = req.arg(1);
        String site = store.get("DIC4", "43", "0");
        String siteNum = VistaGlobalStore.pieceOf(site, "^", 3);
        if (siteNum == null || siteNum.isEmpty()) {
            siteNum = "UNKNOWN";
        }
        if (!"S".equals(type) && !"D".equals(type)) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1:Station #" + siteNum + " - Invalid TYPE sent for PROCESS MVI DOD UPDATE? field request.");
        }
        if ("S".equals(type)) {
            if (!"1".equals(set) && !"0".equals(set)) {
                return VistaRpc.RpcResponse.single(req.rpcName(),
                        "-1:Station #" + siteNum + " - Invalid update parameter sent for PROCESS MVI DOD UPDATE? field");
            }
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String current = store.get("DIC4", "43", "1401");
        if (current == null || current.isEmpty()) {
            current = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), current);
    }

    private VistaRpc.RpcResponse newNcTreatingFacility(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String edipi = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^DFN is not defined."));
        }
        if (edipi == null || edipi.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^EDIPI is not defined."));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Invalid DFN"));
        }
        List<String> out = new ArrayList<>();
        String icn = store.get("DPT", dfn, "991.01");
        if (icn != null && !icn.isEmpty()) {
            out.add(icn + "^NI^USVHA^500^A");
        }
        out.add(edipi + "^A^NEW");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse voaAddPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No parameters passed"));
        }
        String name = VistaGlobalStore.pieceOf(param, "^", 1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^NAME is required"));
        }
        String gender = VistaGlobalStore.pieceOf(param, "^", 2);
        if (gender == null || gender.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^GENDER is required"));
        }
        String dob = VistaGlobalStore.pieceOf(param, "^", 3);
        if (dob == null || dob.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^DOB is required"));
        }
        List<String> existing = store.searchByNamePrefix("DPT", name, 1);
        if (existing != null && !existing.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + existing.get(0)));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Unable to create patient record"));
    }
}