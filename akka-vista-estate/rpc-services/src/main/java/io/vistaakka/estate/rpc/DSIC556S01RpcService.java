package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DSIC556S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DSIC";
    }

    @Override
    public int packageIen() {
        return 556;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DSIC ACTIVE CPRS PROVIDER",
                "DSIC ACTIVE PERSON CLASS",
                "DSIC ACTIVE USER",
                "DSIC CPT GET CODE",
                "DSIC CPT GET DETAIL DESC",
                "DSIC CPT GET MODIFIER",
                "DSIC CPT MOD PAIR",
                "DSIC DATE CONVERT",
                "DSIC DDR FILER",
                "DSIC DDR FINDER",
                "DSIC DDR GETS ENTRY DATA",
                "DSIC DDVG XLATE DATA2IDX",
                "DSIC DDVG XLATE IDX2DATA",
                "DSIC DM CHECK",
                "DSIC DPT GET DEMO",
                "DSIC DPT GET ICN",
                "DSIC DPT ICN TO DFN",
                "DSIC DPT INP INFO",
                "DSIC DPT INP INFO BRIEF",
                "DSIC FM EXTERNAL",
                "DSIC FM GET FIELD ATTRIB",
                "DSIC FM GET FIELD ATTRIB MULT",
                "DSIC FM MULTIPLE FILER",
                "DSIC FM PULL LIST");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "DSIC ACTIVE CPRS PROVIDER" -> activeCprsProvider(req, store);
            case "DSIC ACTIVE PERSON CLASS" -> activePersonClass(req, store);
            case "DSIC ACTIVE USER" -> activeUser(req, store);
            case "DSIC CPT GET CODE" -> cptGetCode(req, store);
            case "DSIC CPT GET DETAIL DESC" -> cptGetDetailDesc(req, store);
            case "DSIC CPT GET MODIFIER" -> cptGetModifier(req, store);
            case "DSIC CPT MOD PAIR" -> cptModPair(req, store);
            case "DSIC DATE CONVERT" -> dateConvert(req, store);
            case "DSIC DDR FILER" -> ddrFiler(req, store);
            case "DSIC DDR FINDER" -> ddrFinder(req, store);
            case "DSIC DDR GETS ENTRY DATA" -> ddrGetsEntryData(req, store);
            case "DSIC DDVG XLATE DATA2IDX" -> ddvgXlateData2Idx(req, store);
            case "DSIC DDVG XLATE IDX2DATA" -> ddvgXlateIdx2Data(req, store);
            case "DSIC DM CHECK" -> dmCheck(req, store);
            case "DSIC DPT GET DEMO" -> dptGetDemo(req, store);
            case "DSIC DPT GET ICN" -> dptGetIcn(req, store);
            case "DSIC DPT ICN TO DFN" -> dptIcnToDfn(req, store);
            case "DSIC DPT INP INFO" -> dptInpInfo(req, store);
            case "DSIC DPT INP INFO BRIEF" -> dptInpInfoBrief(req, store);
            case "DSIC FM EXTERNAL" -> fmExternal(req, store);
            case "DSIC FM GET FIELD ATTRIB" -> fmGetFieldAttrib(req, store);
            case "DSIC FM GET FIELD ATTRIB MULT" -> fmGetFieldAttribMult(req, store);
            case "DSIC FM MULTIPLE FILER" -> fmMultipleFiler(req, store);
            case "DSIC FM PULL LIST" -> fmPullList(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse activeCprsProvider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xduz = req.arg(0);
        String rdv = req.arg(1);
        if (xduz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No user specified");
        }
        if (!store.exists("VA200", xduz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not a valid user");
        }
        String key = store.get("VA200", xduz, "KEY");
        if (key != null && key.contains("XUORES")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "2");
        }
        if ("1".equals(rdv)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "3");
    }

    // PER^DSICDUZ -> PER^DSICDUZ1 -> GET^XUA4A72
    private VistaRpc.RpcResponse activePersonClass(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String date = req.arg(1);
        // CK^DSICDUZ1
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No user DUZ value received");
        }
        long duz;
        try {
            duz = Long.parseLong(user.trim());
        } catch (NumberFormatException e) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid user DUZ value received: " + user);
        }
        if (duz < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid user DUZ value received: " + user);
        }
        String userIen = String.valueOf(duz);
        String node0 = store.get("VA200", userIen, "0");
        if (node0 == null || node0.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^NEW PERSON record " + user + " does not exist");
        }
        // Determine effective date (FM). Default DT (today).
        String effDate = VistaGlobalStore.formatFmDate(date);
        if (effDate == null || effDate.isEmpty()) {
            effDate = VistaKernelLib.nowFm();
        }
        // GET^XUA4A72: find active person class on date
        // GETUE(IEN,DATE) returns file 200 ien_^_NODE where NODE points into ^VA(200,IEN,"USC1",...)
        // We look at ^VA(200,IEN,"USC1",n,0) = pcIen^effDate^expDate
        String activePc = null;
        String activeEff = null;
        String activeExp = null;
        List<String> usc1 = store.getSubEntries("VA200", userIen, "USC1");
        if (usc1 != null) {
            for (String sub : usc1) {
                String line = store.getSub("VA200", userIen, "USC1", sub);
                if (line == null || line.isEmpty()) {
                    continue;
                }
                String pcIen = VistaGlobalStore.pieceOf(line, "^", 1);
                String eff = VistaGlobalStore.pieceOf(line, "^", 2);
                String exp = VistaGlobalStore.pieceOf(line, "^", 3);
                if (pcIen == null || pcIen.isEmpty()) {
                    continue;
                }
                if (eff != null && !eff.isEmpty() && effDate.compareTo(eff) < 0) {
                    continue;
                }
                if (exp != null && !exp.isEmpty() && effDate.compareTo(exp) > 0) {
                    continue;
                }
                if (activeEff == null || (eff != null && eff.compareTo(activeEff) > 0)) {
                    activeEff = eff == null ? "" : eff;
                    activeExp = exp == null ? "" : exp;
                    activePc = pcIen;
                }
            }
        }
        if (activePc == null) {
            String extDate = VistaKernelLib.fmte(effDate, "E");
            if (extDate == null || extDate.isEmpty()) {
                extDate = effDate;
            }
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Person does not have an active Person Class for " + extDate);
        }
        // Y1 = ^USC(8932.1,pcIen,0)
        // IEN^Occupation^specialty^sub-specialty^Effective date^expiration date^VA Code^specialty code
        String y1 = store.get("USC8932.1", activePc, "0");
        if (y1 == null) {
            y1 = "";
        }
        String occ = VistaGlobalStore.pieceOf(y1, "^", 1);
        String spec = VistaGlobalStore.pieceOf(y1, "^", 2);
        String sub = VistaGlobalStore.pieceOf(y1, "^", 3);
        String vaCode = VistaGlobalStore.pieceOf(y1, "^", 6);
        String specCode = VistaGlobalStore.pieceOf(y1, "^", 9);
        // Q +X1_U_$P(Y1,U,1,3)_U_$P(X1,U,2,3)_U_$P(Y1,U,6)_U_$P(Y1,U,9)
        // X1 = pcIen^eff^exp
        String x1p2 = VistaGlobalStore.pieceOf(activePc + "^" + nz(activeEff) + "^" + nz(activeExp), "^", 2);
        String x1p3 = VistaGlobalStore.pieceOf(activePc + "^" + nz(activeEff) + "^" + nz(activeExp), "^", 3);
        String result = activePc + "^"
                + nz(occ) + "^" + nz(spec) + "^" + nz(sub) + "^"
                + nz(x1p2) + "^" + nz(x1p3) + "^"
                + nz(vaCode) + "^" + nz(specCode);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse activeUser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xduz = req.arg(0);
        String dsscr = req.arg(1);
        if (xduz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No user specified");
        }
        if (!store.exists("VA200", xduz)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Not a valid user");
        }
        String status = store.piece("VA200", xduz, "STATUS", 1);
        if (status != null && "0".equals(status)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^User is inactive");
        }
        if (!dsscr.isEmpty()) {
            String scr = store.get("VA200", xduz, "SCREEN");
            if (scr == null || !scr.contains(dsscr)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1^User failed screening");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), xduz);
    }

    private VistaRpc.RpcResponse cptGetCode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String cdt = req.arg(1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT code received");
        }
        List<String> iens = store.searchByNamePrefix("DIC42", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Code not found");
        }
        String ien = iens.get(0);
        String cpt = store.piece("DIC42", ien, "0", 1);
        String shortName = store.piece("DIC42", ien, "0", 2);
        String category = store.piece("DIC42", ien, "0", 3);
        String source = store.piece("DIC42", ien, "0", 6);
        String eff = VistaGlobalStore.formatFmDate(cdt);
        String status = store.piece("DIC42", ien, "60", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ien + "^" + cpt + "^" + shortName + "^" + category + "^" + source + "^" + eff + "^" + status);
    }

    private VistaRpc.RpcResponse cptGetDetailDesc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No CPT code received"));
        }
        List<String> iens = store.searchByNamePrefix("DIC42", code, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Code not found"));
        }
        String ien = iens.get(0);
        String desc = store.get("DIC42", ien, "D");
        if (desc == null || desc.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No detailed description found"));
        }
        List<String> lines = new ArrayList<>();
        lines.add(desc);
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse cptGetModifier(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mod = req.arg(0);
        String cdt = req.arg(1);
        if (mod.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO MODIFIER SELECTED");
        }
        List<String> iens = store.searchByNamePrefix("DIC49", mod, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Modifier not found");
        }
        String ien = iens.get(0);
        String m = store.piece("DIC49", ien, "0", 1);
        String name = store.piece("DIC49", ien, "0", 2);
        String altCode = store.piece("DIC49", ien, "0", 3);
        String source = store.piece("DIC49", ien, "0", 4);
        String eff = VistaGlobalStore.formatFmDate(cdt);
        String status = store.piece("DIC49", ien, "60", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                ien + "^" + m + "^" + name + "^" + altCode + "^" + source + "^" + eff + "^" + status);
    }

    private VistaRpc.RpcResponse cptModPair(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String code = req.arg(0);
        String mod = req.arg(1);
        if (code.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No CPT code received");
        }
        if (mod.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No modifier specified");
        }
        List<String> iens = store.searchByNamePrefix("DIC49", mod, 1);
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = iens.get(0);
        String name = store.piece("DIC49", ien, "0", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), ien + "^" + name);
    }

    private VistaRpc.RpcResponse dateConvert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inval = req.arg(0);
        String intype = req.arg(1);
        String outtype = req.arg(2);
        if (inval.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERR^^No input value received");
        }
        if (intype.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERR^^No input type received");
        }
        String fm = VistaGlobalStore.formatFmDate(inval);
        if (fm == null || fm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "ERR^^Invalid date");
        }
        if (outtype.isEmpty() || outtype.contains("A")) {
            outtype = "DEFGHM";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), fm);
    }

    private VistaRpc.RpcResponse ddrFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String data = req.arg(3);
        if (file.isEmpty() || iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Invalid input parameters received",
                            "No field values received",
                            "No valid fields received"));
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Invalid input parameters received",
                            "No field values received",
                            "No valid fields received"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^"));
    }

    private VistaRpc.RpcResponse ddrFinder(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String value = req.arg(5);
        String number = req.arg(4);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file specified"));
        }
        if (value.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^1^Lookup values^^^The input parameter that identifies the Lookup values is missing or invalid."));
        }
        int limit = 100;
        if (!number.isEmpty()) {
            try {
                limit = Integer.parseInt(number);
            } catch (NumberFormatException e) {
                limit = 100;
            }
        }
        List<String> matches = store.searchByNamePrefix("DIC4", value, limit);
        List<String> out = new ArrayList<>();
        out.add(matches.size() + "^" + limit + "^0");
        for (String ien : matches) {
            out.add(ien + "^" + store.piece("DIC4", ien, "0", 1));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse ddrGetsEntryData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String field = req.arg(2);
        String flags = req.arg(3);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file specified"));
        }
        if (iens.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No IENS specified"));
        }
        if (field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No data retrieved"));
        }
        if (field.contains("**")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Getting submultiples not supported."));
        }
        if (flags == null) {
            flags = "";
        }
        if (flags.contains("W") && !flags.equals("W")) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^The W flag must be used by itself"));
        }
        String val = store.get("DIC4", iens, field);
        if (val == null) {
            val = "";
        }
        String fmt = flags.contains("I") ? "I" : "E";
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of(file + "^" + iens + "^" + field + "^" + val + "^" + fmt));
    }

    private VistaRpc.RpcResponse ddvgXlateData2Idx(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String iens = req.arg(1);
        String value = req.arg(2);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file specified"));
        }
        if (value.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^No input value(s) received for: VALUE, "));
        }
        List<String> matches = store.searchByNamePrefix("DIC4", value, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Value not found"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + matches.get(0)));
    }

    private VistaRpc.RpcResponse ddvgXlateIdx2Data(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String value = req.arg(2);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file specified"));
        }
        if (field.isEmpty() || value.isEmpty()) {
            StringBuilder sb = new StringBuilder("-1^No input value(s) received for: ");
            if (value.isEmpty()) {
                sb.append("VALUE, ");
            }
            if (field.isEmpty()) {
                sb.append("FIELD, ");
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(sb.toString()));
        }
        String ext = store.get("DIC4", value, field);
        if (ext == null) {
            ext = "";
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + ext));
    }

    private VistaRpc.RpcResponse dmCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String imp = store.get("MAG2005", "1", "IMPORT");
        if (imp == null || imp.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), imp);
    }

    // DEM^DSICDPT -> DEM^DSICDPT1
    private VistaRpc.RpcResponse dptGetDemo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String ssn = req.arg(1);
        if (dfn.isEmpty() && ssn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient specified"));
        }
        String ien = dfn;
        if (ien.isEmpty()) {
            List<String> matches = store.searchByNamePrefix("DPT", ssn, 1);
            if (matches.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
            }
            ien = matches.get(0);
        }
        if (!store.exists("DPT", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        // DEM^DSICDPT1 returns:
        //   p1 = name (DPT 0;1)
        //   p2 = SSN;formatted SSN (DPT 0;9 ; "666-11-0101")
        //   p3 = DOB internal;external (DPT 0;3)
        //   p4 = age (computed)
        //   p5 = sex (DPT 0;2)
        //   p6 = date of death int;ext
        //   p7 = race
        //   p8 = religion
        //   p9 = marital status
        String name = nz(store.piece("DPT", ien, "0", 1));
        String ssnRaw = nz(store.piece("DPT", ien, "0", 9));
        String ssnFmt = formatSsn(ssnRaw);
        String dobRaw = nz(store.piece("DPT", ien, "0", 3));
        String dobExt = VistaGlobalStore.formatFmDate(dobRaw);
        if (dobExt == null) {
            dobExt = "";
        }
        String age = computeAge(dobRaw);
        String sex = nz(store.piece("DPT", ien, "0", 2));
        String dodRaw = nz(store.piece("DPT", ien, "0", 12));
        String dodExt = "";
        if (!dodRaw.isEmpty()) {
            String e = VistaGlobalStore.formatFmDate(dodRaw);
            dodExt = e == null ? "" : e;
        }
        String race = nz(store.get("DPT", ien, "RACE"));
        String religion = nz(store.get("DPT", ien, "RELIGION"));
        String marital = nz(store.get("DPT", ien, "MARITAL"));
        List<String> out = new ArrayList<>();
        out.add(name);
        out.add(ssnRaw + ";" + ssnFmt);
        out.add(dobRaw + ";" + dobExt);
        out.add(age);
        out.add(sex);
        // p6: date of death int;ext - only include ";" if dodRaw is non-empty
        if (dodRaw.isEmpty()) {
            out.add("");
        } else {
            out.add(dodRaw + ";" + dodExt);
        }
        out.add(race);
        out.add(religion);
        out.add(marital);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ICN^DSICDPT -> ICN^DSICDPT3 -> GET^DSICDPT1, GETICN^MPIF001, IFLOCAL^MPIF001
    private VistaRpc.RpcResponse dptGetIcn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pat = req.arg(0);
        String isssn = req.arg(1);
        // GET^DSICDPT1: validate input value
        String dfn = resolveDfn(pat, isssn, store);
        if (dfn == null) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient specified");
        }
        if (dfn.startsWith("-1^")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), dfn);
        }
        // GETICN^MPIF001
        String icn = getIcn(dfn, store);
        if (icn == null || icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No ICN found");
        }
        // IFLOCAL^MPIF001: 1 if local, 0 if national
        int local = isLocal(dfn, store);
        String flag = String.valueOf("NL".charAt(local));
        return VistaRpc.RpcResponse.single(req.rpcName(), icn + "^" + flag);
    }

    // GET^DSICDPT1: validate input value, return DFN or -1^error
    private String resolveDfn(String x, String type, VistaGlobalStore store) {
        String pat = x == null ? "" : x;
        boolean isSsn = "1".equals(type);
        if (pat.isEmpty()) {
            return "-1^No lookup value received";
        }
        String dfn = null;
        if (!isSsn && pat.equals(String.valueOf(parseLongOrNeg(pat))) && store.exists("DPT", pat)) {
            dfn = pat;
        }
        if (dfn == null) {
            // Try SSN lookup if 9 digits (optionally with trailing P)
            if (pat.matches("\\d{9}P?")) {
                String ssn = pat.endsWith("P") ? pat.substring(0, 9) : pat;
                dfn = findBySsn(ssn, store);
            }
            if (dfn == null) {
                // Try name lookup
                List<String> matches = store.searchByNamePrefix("DPT", pat, 1);
                if (!matches.isEmpty()) {
                    dfn = matches.get(0);
                }
            }
        }
        if (dfn == null) {
            return "-1^No matches found";
        }
        String node0 = store.get("DPT", dfn, "0");
        if (node0 == null || node0.isEmpty()) {
            return "-1^No data found for this record";
        }
        return dfn;
    }

    private String findBySsn(String ssn, VistaGlobalStore store) {
        List<String> iens = store.orderIens("DPT");
        for (String ien : iens) {
            String s = store.piece("DPT", ien, "0", 9);
            if (s != null && s.equals(ssn)) {
                return ien;
            }
        }
        return null;
    }

    // GETICN^MPIF001: return ICN for DFN
    private String getIcn(String dfn, VistaGlobalStore store) {
        // ^DPT(dfn,"VICN") or ^DPT(dfn,"ICN")
        String icn = store.get("DPT", dfn, "VICN");
        if (icn != null && !icn.isEmpty()) {
            return icn;
        }
        icn = store.get("DPT", dfn, "ICN");
        if (icn != null && !icn.isEmpty()) {
            return icn;
        }
        // Try ^VAFCTF or ^DGCN
        icn = store.get("VAFCTF", dfn, "ICN");
        if (icn != null && !icn.isEmpty()) {
            return icn;
        }
        return null;
    }

    // IFLOCAL^MPIF001: 1 if local ICN, 0 if national
    private int isLocal(String dfn, VistaGlobalStore store) {
        String local = store.get("DPT", dfn, "ICN LOCAL");
        if (local != null && !local.isEmpty()) {
            try {
                return Integer.parseInt(local.trim());
            } catch (NumberFormatException e) {
                return 0;
            }
        }
        // If ICN ends with checksum pattern typical of national, treat as national
        String icn = getIcn(dfn, store);
        if (icn != null && icn.length() > 10) {
            return 0;
        }
        return 1;
    }

    private VistaRpc.RpcResponse dptIcnToDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        if (icn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^NO ICN");
        }
        List<String> iens = store.orderIens("DPT");
        for (String ien : iens) {
            String val = store.get("DPT", ien, "VICN");
            if (val == null || val.isEmpty()) {
                val = store.get("DPT", ien, "ICN");
            }
            if (val != null && val.equals(icn)) {
                return VistaRpc.RpcResponse.single(req.rpcName(), ien);
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^ICN not found");
    }

    private VistaRpc.RpcResponse dptInpInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String date = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No patient specified"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
        }
        String adm = store.get("DPT", dfn, "ADMISSION");
        if (adm == null || adm.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("0^Patient is not currently an inpatient");
            out.add("");
            out.add("");
            out.add("");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String fm = VistaGlobalStore.formatFmDate(date);
        List<String> out = new ArrayList<>();
        out.add(dfn + "^" + adm + "^" + fm);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse dptInpInfoBrief(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String flag = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No patient specified");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String adm = store.get("DPT", dfn, "ADMISSION");
        if (adm == null || adm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient is not currently an inpatient");
        }
        if (flag.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), adm);
        }
        String val = store.piece("DPT", dfn, "ADMISSION", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse fmExternal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String value = req.arg(2);
        if (value.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No internal value received");
        }
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No file specified");
        }
        if (field.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No field specified");
        }
        String ext = store.get("DIC4", value, field);
        if (ext == null) {
            ext = value;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ext);
    }

    private VistaRpc.RpcResponse fmGetFieldAttrib(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String att = req.arg(3);
        if (file.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file specified"));
        }
        if (field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No field value received"));
        }
        if (att.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No attribute specified"));
        }
        List<String> out = new ArrayList<>();
        String[] atts = att.split(";");
        for (String a : atts) {
            if (a.isEmpty()) {
                continue;
            }
            String val = store.get("DIC4", field, a);
            if (val == null) {
                val = "";
            }
            out.add(a + "^" + val);
        }
        if (out.isEmpty()) {
            out.add("-1^No attributes found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fmGetFieldAttribMult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file received"));
        }
        List<String> out = new ArrayList<>();
        String[] parts = input.split("\\^", -1);
        if (parts.length < 1 || parts[0].isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No file received"));
        }
        String file = parts[0];
        if (parts.length < 2 || parts[1].isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No field received"));
        }
        String fields = parts[1];
        String[] flds = fields.split(";");
        for (String f : flds) {
            if (f.isEmpty()) {
                continue;
            }
            String val = store.get("DIC4", f, "0");
            if (val == null) {
                val = "";
            }
            out.add(f + "^" + val);
        }
        if (out.isEmpty()) {
            out.add("-1^No fields found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fmMultipleFiler(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        if (input.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No valid input"));
        }
        String[] parts = input.split("\\^", -1);
        if (parts.length < 1 || parts[0].isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^No valid input"));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^"));
    }

    private VistaRpc.RpcResponse fmPullList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String file = req.arg(0);
        String field = req.arg(1);
        String start = req.arg(2);
        String max = req.arg(3);
        String mask = req.arg(4);
        if (file.isEmpty() || field.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Missing or invalid FILE or FIELD parameter"));
        }
        int limit = 100;
        if (!max.isEmpty()) {
            try {
                limit = Integer.parseInt(max);
            } catch (NumberFormatException e) {
                limit = 100;
            }
        }
        List<String> matches;
        if (mask.isEmpty()) {
            matches = store.orderIens("DIC4");
        } else {
            matches = store.searchByNamePrefix("DIC4", mask, limit);
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : matches) {
            if (count >= limit) {
                break;
            }
            if (!start.isEmpty() && ien.compareTo(start) < 0) {
                continue;
            }
            String val = store.piece("DIC4", ien, "0", 1);
            out.add(ien + "^" + val);
            count++;
        }
        if (out.isEmpty()) {
            out.add("-1^No matches found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private static long parseLongOrNeg(String s) {
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return -1L;
        }
    }

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String formatSsn(String ssn) {
        if (ssn == null || ssn.isEmpty()) {
            return "";
        }
        String digits = ssn.replaceAll("[^0-9]", "");
        if (digits.length() == 9) {
            return digits.substring(0, 3) + "-" + digits.substring(3, 5) + "-" + digits.substring(5);
        }
        return ssn;
    }

    private static String computeAge(String fmDob) {
        if (fmDob == null || fmDob.isEmpty()) {
            return "";
        }
        try {
            int y;
            int m;
            int d;
            if (fmDob.length() >= 7) {
                y = Integer.parseInt(fmDob.substring(0, 3)) + 1700;
                m = Integer.parseInt(fmDob.substring(3, 5));
                d = Integer.parseInt(fmDob.substring(5, 7));
            } else {
                return "";
            }
            java.time.LocalDate dob = java.time.LocalDate.of(y, m, d);
            java.time.LocalDate now = java.time.LocalDate.now();
            int age = now.getYear() - dob.getYear();
            if (now.getMonthValue() < dob.getMonthValue()
                    || (now.getMonthValue() == dob.getMonthValue() && now.getDayOfMonth() < dob.getDayOfMonth())) {
                age--;
            }
            return String.valueOf(age);
        } catch (Exception e) {
            return "";
        }
    }
}