package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * PRS package (PAID, ^DIC(9.4) IEN 230) RPC service.
 *
 * Implements:
 *   PRSN NURS LOCATION EXTRACTION  (NURSLOC^PRSN9A)
 *   PRSN POC DAILY TIME EXTRACTION (POCTIME^PRSN9B)
 */
public final class PRS230S01RpcService implements VistaRpcService {

    private static final String RPC_NURSLOC = "PRSN NURS LOCATION EXTRACTION";
    private static final String RPC_POCTIME = "PRSN POC DAILY TIME EXTRACTION";

    @Override
    public String packagePrefix() {
        return "PRS";
    }

    @Override
    public int packageIen() {
        return 230;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(RPC_NURSLOC, RPC_POCTIME);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        if (req == null) {
            return VistaRpc.RpcResponse.unsupported("", "null request");
        }
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case RPC_NURSLOC -> nursLoc(req, store);
            case RPC_POCTIME -> pocTime(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented by PRS230S01RpcService");
        };
    }

    // ------------------------------------------------------------------
    // PRSN NURS LOCATION EXTRACTION  (NURSLOC^PRSN9A)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse nursLoc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prsnDt = req.arg(0);
        if (prsnDt == null || prsnDt.isBlank()) {
            return VistaRpc.RpcResponse.array(RPC_NURSLOC, List.of());
        }
        // convert yyyymmdd to fileman date
        long fmDate;
        try {
            fmDate = Long.parseLong(prsnDt.trim()) - 17000000L;
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(RPC_NURSLOC, List.of());
        }

        // ACTIVLOC^PRSNUT01: build map of active locations for the date.
        // ACTLOC(ien) = name^instName^instIen^station
        List<String> activeIens = new ArrayList<>();
        java.util.Map<String, String> actLoc = new java.util.LinkedHashMap<>();

        List<String> locIens = store.orderIens("NURSF2114");
        for (String ien : locIens) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            String active = isActive(store, fmDate, ien);
            if (active == null) {
                continue;
            }
            // active = "1^name^instName^instIen^station"
            String[] ap = active.split("\\^", -1);
            if (ap.length < 1 || !"1".equals(ap[0])) {
                continue;
            }
            String name = ap.length > 1 ? ap[1] : "";
            String instName = ap.length > 2 ? ap[2] : "";
            String instIen = ap.length > 3 ? ap[3] : "";
            String station = ap.length > 4 ? ap[4] : "";
            actLoc.put(ien, name + "^" + instName + "^" + instIen + "^" + station);
            activeIens.add(ien);
        }

        List<String> lines = new ArrayList<>();
        int seq = 0;

        for (String ien : activeIens) {
            String prsnB = actLoc.get(ien);
            if (prsnB == null) {
                prsnB = "^^^";
            }
            String[] bp = prsnB.split("\\^", -1);
            String bName = bp.length > 0 ? bp[0] : "";
            String bInstName = bp.length > 1 ? bp[1] : "";
            String bInstIen = bp.length > 2 ? bp[2] : "";
            String bStation = bp.length > 3 ? bp[3] : "";

            String prsnC = store.get("NURSF2114", ien, "1");
            if (prsnC == null) {
                prsnC = "";
            }
            String c5 = VistaGlobalStore.pieceOf(prsnC, "^", 5);
            String c6 = VistaGlobalStore.pieceOf(prsnC, "^", 6);

            String zero = store.get("NURSF2114", ien, "0");
            String locIenVal = "";
            if (zero != null && !zero.isBlank()) {
                locIenVal = VistaGlobalStore.pieceOf(zero, "^", 1);
            }

            String wardName = "";
            if (c6 != null && !c6.isBlank()) {
                String wZero = store.get("NURSF2128", c6, "0");
                if (wZero != null && !wZero.isBlank()) {
                    wardName = VistaGlobalStore.pieceOf(wZero, "^", 1);
                }
            }

            // PRSNLOC = locIen ^ name ^ station ^ instName ^ c5 ^ wardName
            // then piece 10 = station (from PRSNB piece 4)
            StringBuilder loc = new StringBuilder();
            loc.append(locIenVal).append('^')
               .append(bName).append('^')
               .append(bStation).append('^')
               .append(bInstName).append('^')
               .append(c5 == null ? "" : c5).append('^')
               .append(wardName);
            // pieces 7,8,9 empty; piece 10 = station
            loc.append("^^^").append(bStation);

            seq++;
            lines.add(ien + "^L^" + loc);

            // ward records in MAS WARD multiple field #3 of file 211.4
            List<String> wardSubs = store.getSubEntries("NURSF2114", ien, "3");
            for (String wSub : wardSubs) {
                if (wSub == null || wSub.isBlank()) {
                    continue;
                }
                String prsnF = store.getSub("NURSF2114", ien, "3", wSub);
                if (prsnF == null) {
                    prsnF = "";
                }
                String wIen = VistaGlobalStore.pieceOf(prsnF, "^", 1);
                String wName = "";
                if (wIen != null && !wIen.isBlank()) {
                    String wZero = store.get("DIC42", wIen, "0");
                    if (wZero != null && !wZero.isBlank()) {
                        wName = VistaGlobalStore.pieceOf(wZero, "^", 1);
                    }
                }
                // set pieces 7,8 of PRSNLOC = wardIen ^ wardName
                StringBuilder wLoc = new StringBuilder();
                wLoc.append(locIenVal).append('^')
                    .append(bName).append('^')
                    .append(bStation).append('^')
                    .append(bInstName).append('^')
                    .append(c5 == null ? "" : c5).append('^')
                    .append(wardName).append('^')
                    .append(wIen == null ? "" : wIen).append('^')
                    .append(wName).append('^')
                    .append("^").append(bStation);
                seq++;
                lines.add(ien + "^W^" + wLoc);
            }
        }

        // header node: site^seq
        String site = resolveSite(store);
        List<String> out = new ArrayList<>();
        out.add(site + "^" + seq);
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(RPC_NURSLOC, out);
    }

    // ------------------------------------------------------------------
    // ISACTIVE^PRSNUT01: return "1^name^instName^instIen^station" if active
    // on the given fileman date, else null.
    // ------------------------------------------------------------------
    private String isActive(VistaGlobalStore store, long prsd, String lien) {
        // Check the service date multiple (field #1) index for activity.
        // The service date multiple is ^NURSF(211.4,IEN,1,sub,0) with
        // piece 1 = effective date, piece 2 = inactive date (or blank).
        List<String> subs = store.getSubEntries("NURSF2114", lien, "1");
        boolean active = false;
        for (String sub : subs) {
            if (sub == null || sub.isBlank()) {
                continue;
            }
            String node = store.getSub("NURSF2114", lien, "1", sub);
            if (node == null || node.isBlank()) {
                continue;
            }
            String effStr = VistaGlobalStore.pieceOf(node, "^", 1);
            String inactStr = VistaGlobalStore.pieceOf(node, "^", 2);
            long eff = parseFm(effStr);
            long inact = parseFm(inactStr);
            if (eff <= 0L) {
                continue;
            }
            if (prsd >= eff && (inact <= 0L || prsd < inact)) {
                active = true;
                break;
            }
        }
        if (!active) {
            return null;
        }
        // Build the 5-piece return: 1 ^ name ^ instName ^ instIen ^ station
        String zero = store.get("NURSF2114", lien, "0");
        String name = "";
        String instIen = "";
        if (zero != null && !zero.isBlank()) {
            name = VistaGlobalStore.pieceOf(zero, "^", 1);
            instIen = VistaGlobalStore.pieceOf(zero, "^", 2);
        }
        String instName = "";
        String station = "";
        if (instIen != null && !instIen.isBlank()) {
            String instZero = store.get("DIC4", instIen, "0");
            if (instZero != null && !instZero.isBlank()) {
                instName = VistaGlobalStore.pieceOf(instZero, "^", 1);
            }
            String st = store.get("DIC4", instIen, "99");
            if (st != null && !st.isBlank()) {
                station = VistaGlobalStore.pieceOf(st, "^", 1);
            }
        }
        return "1^" + name + "^" + instName + "^" + instIen + "^" + station;
    }

    private static long parseFm(String s) {
        if (s == null || s.isBlank()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    // ------------------------------------------------------------------
    // PRSN POC DAILY TIME EXTRACTION  (POCTIME^PRSN9B)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse pocTime(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String seqArg = req.arg(0);
        String recArg = req.arg(1);
        long startSeq;
        long maxRec;
        try {
            startSeq = (seqArg == null || seqArg.isBlank()) ? 0L : Long.parseLong(seqArg.trim());
            maxRec = (recArg == null || recArg.isBlank()) ? Long.MAX_VALUE : Long.parseLong(recArg.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.array(RPC_POCTIME, List.of());
        }

        List<String> allIens = store.orderIens("PRSR4517");
        long end = 0L;
        for (String ien : allIens) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            try {
                long v = Long.parseLong(ien.trim());
                if (v > end) {
                    end = v;
                }
            } catch (NumberFormatException ignored) {
                // skip non-numeric iens
            }
        }

        List<String> lines = new ArrayList<>();
        long count = 0L;
        long first = 0L;
        long last = 0L;
        for (String ien : allIens) {
            if (ien == null || ien.isBlank()) {
                continue;
            }
            long v;
            try {
                v = Long.parseLong(ien.trim());
            } catch (NumberFormatException e) {
                continue;
            }
            if (v <= startSeq) {
                continue;
            }
            if (v > end) {
                break;
            }
            if (count >= maxRec) {
                break;
            }
            String zero = store.get("PRSR4517", ien, "0");
            if (zero == null) {
                zero = "";
            }
            if (first == 0L) {
                first = v;
            }
            last = v;
            count++;
            lines.add(ien + "^" + zero);
        }

        String site = resolveSite(store);
        List<String> out = new ArrayList<>();
        out.add(site + "^" + first + "^" + last + "^" + count + "^" + end);
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(RPC_POCTIME, out);
    }

    // ------------------------------------------------------------------
    // helper: resolve site station number from ^XMB(1,1,"XUS") piece 17
    // ------------------------------------------------------------------
    private String resolveSite(VistaGlobalStore store) {
        String xus = store.get("XTV898951", "1", "XUS");
        if (xus == null || xus.isBlank()) {
            return "";
        }
        String siteIen = VistaGlobalStore.pieceOf(xus, "^", 17);
        if (siteIen == null || siteIen.isBlank()) {
            return "";
        }
        try {
            if (Long.parseLong(siteIen.trim()) <= 0L) {
                return "";
            }
        } catch (NumberFormatException e) {
            return "";
        }
        String st = store.get("DIC4", siteIen, "99");
        if (st == null || st.isBlank()) {
            return "";
        }
        return VistaGlobalStore.pieceOf(st, "^", 1);
    }
}