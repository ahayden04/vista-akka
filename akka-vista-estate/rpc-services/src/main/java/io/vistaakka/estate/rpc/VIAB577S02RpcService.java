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

public final class VIAB577S02RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VIAB";
    }

    @Override
    public int packageIen() {
        return 577;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VIABDXC ON",
                "VIABPCE2 GET HFACTORS TYPE",
                "VIABPCE4 LEX",
                "VIAB ADMIN",
                "VIAB CPTMODS",
                "VIAB CURSPE",
                "VIAB DEA SIGINFO",
                "VIAB DEFAULT REQUEST REASON",
                "VIAB GETSURR",
                "VIAB ISPROSVC",
                "VIAB RADSRC",
                "VIAB SRGY RPTLIST",
                "VIAB BMS",
                "VIAB EFR",
                "VIAB GET IMMUNIZATION TYPE",
                "VIAB GETDEM",
                "VIAB VALSCH",
                "VIABU EXTNAME",
                "VIAB DEVICE",
                "VIAB EDIT DEFAULT REASON",
                "VIABPCE SAVE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "missing rpc name");
        }
        return switch (rpc) {
            case "VIABDXC ON" -> dxcOn(req, store);
            case "VIABPCE2 GET HFACTORS TYPE" -> hfType(req, store);
            case "VIABPCE4 LEX" -> lex(req, store);
            case "VIAB ADMIN" -> admin(req, store);
            case "VIAB CPTMODS" -> cptMods(req, store);
            case "VIAB CURSPE" -> curSpe(req, store);
            case "VIAB DEA SIGINFO" -> sigInfo(req, store);
            case "VIAB DEFAULT REQUEST REASON" -> defRfReq(req, store);
            case "VIAB GETSURR" -> getSurr(req, store);
            case "VIAB ISPROSVC" -> isProSvc(req, store);
            case "VIAB RADSRC" -> radSrc(req, store);
            case "VIAB SRGY RPTLIST" -> rptList(req, store);
            case "VIAB BMS" -> bms(req, store);
            case "VIAB EFR" -> efr(req, store);
            case "VIAB GET IMMUNIZATION TYPE" -> immType(req, store);
            case "VIAB GETDEM" -> getDem(req, store);
            case "VIAB VALSCH" -> valSch(req, store);
            case "VIABU EXTNAME" -> extName(req, store);
            case "VIAB DEVICE" -> device(req, store);
            case "VIAB EDIT DEFAULT REASON" -> editDrfr(req, store);
            case "VIABPCE SAVE" -> save(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "unknown RPC");
        };
    }

    private VistaRpc.RpcResponse dxcOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String val = k.xparGet("DIV^SYS^PKG", "ORK SYSTEM ENABLE/DISABLE", null);
        if (val == null || val.isEmpty()) {
            val = "D";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    private VistaRpc.RpcResponse hfType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String addCatsArg = req.arg(0);
        int addCats = parseIntSafe(addCatsArg);
        List<String> out = new ArrayList<>();
        List<String> bindexes = store.getSubEntries("AUTTHF", "B", null);
        if (bindexes == null) {
            bindexes = new ArrayList<>();
        }
        for (String bindex : bindexes) {
            if (bindex == null || bindex.isEmpty()) {
                continue;
            }
            List<String> iens = store.getSubEntries("AUTTHF", "B", bindex);
            if (iens == null) {
                continue;
            }
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String rec = store.get("AUTTHF", ien, "0");
                if (rec == null) {
                    rec = "";
                }
                if (parseIntSafe(VistaGlobalStore.pieceOf(rec, "^", 11)) > 0) {
                    rec = "";
                }
                if (addCats == 0 && "C".equals(VistaGlobalStore.pieceOf(rec, "^", 10))) {
                    rec = "";
                }
                if (!rec.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(ien).append('^').append(VistaGlobalStore.pieceOf(rec, "^", 1));
                    if (addCats != 0) {
                        sb.append('^').append(VistaGlobalStore.pieceOf(rec, "^", 10))
                                .append('^').append(VistaGlobalStore.pieceOf(rec, "^", 3));
                    }
                    out.add(sb.toString());
                }
            }
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse lex(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String app = req.arg(1);
        String viaDate = req.arg(2);
        String viaXtnd = req.arg(3);
        String viaInSyn = req.arg(4);

        if (x == null) {
            x = "";
        }
        if (app == null) {
            app = "";
        }

        String implDt = lexImplDate(store);

        String effApp = app;
        if ("CPT".equals(effApp)) {
            effApp = "CHP";
        }
        if ("ICD".equals(effApp) && parseIntSafe(viaXtnd) == 0) {
            effApp = looksLikeIcd(x) ? "ICD" : "GMPX";
        }
        if (viaDate == null || viaDate.isEmpty()) {
            viaDate = VistaKernelLib.dtFm();
        }
        int inSyn = parseIntSafe(viaInSyn);
        if ("ICD".equals(effApp) && !implDt.isEmpty() && viaDate.compareTo(implDt) >= 0) {
            effApp = "10D";
        }
        String subset;
        if ("GMPX".equals(effApp)) {
            subset = (!implDt.isEmpty() && viaDate.compareTo(implDt) < 0) ? "PLS" : "CLF";
        } else {
            subset = effApp;
        }

        String upX = VistaKernelLib.up(x);

        List<String> out = new ArrayList<>();
        if (upX.isEmpty()) {
            out.add("-1^No matches found.^");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("LEXT7572");
        if (iens == null) {
            iens = new ArrayList<>();
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("LEXT7572", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String prefText = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (prefText == null || prefText.isEmpty()) {
                continue;
            }
            if (!VistaKernelLib.up(prefText).startsWith(upX)) {
                continue;
            }
            String codeSys = VistaGlobalStore.pieceOf(rec, "^", 2);
            String conceptId = VistaGlobalStore.pieceOf(rec, "^", 3);
            String icdVer = VistaGlobalStore.pieceOf(rec, "^", 4);
            String desigId = VistaGlobalStore.pieceOf(rec, "^", 5);
            String parentSub = VistaGlobalStore.pieceOf(rec, "^", 6);
            StringBuilder sb = new StringBuilder();
            sb.append(ien).append('^').append(prefText).append('^').append(codeSys)
                    .append('^').append(conceptId).append('^').append(icdVer)
                    .append('^').append(desigId).append('^').append(parentSub);
            out.add(sb.toString());
        }
        if (out.isEmpty()) {
            out.add("-1^No matches found.^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String lexImplDate(VistaGlobalStore store) {
        String rec = store.get("LEXT7572", "10D", "0");
        if (rec == null || rec.isEmpty()) {
            return "";
        }
        String d = VistaGlobalStore.pieceOf(rec, "^", 4);
        return d == null ? "" : d;
    }

    private boolean looksLikeIcd(String x) {
        if (x == null || x.length() < 3) {
            return false;
        }
        String head = x.substring(0, 3);
        return Character.isLetter(head.charAt(0))
                && Character.isDigit(head.charAt(1))
                && Character.isDigit(head.charAt(2));
    }

    private VistaRpc.RpcResponse admin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String sch = req.arg(1);
        String oi = req.arg(2);
        String loc = req.arg(3);
        String admin = req.arg(4);
        if (oi == null || oi.isEmpty() || loc == null || loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String oiRec = store.get("ORD10143", oi, "0");
        String oiVal = VistaGlobalStore.pieceOf(oiRec, "^", 2);
        String locRec = store.get("SC", loc, "0");
        String locVal = VistaGlobalStore.pieceOf(locRec, "^", 42);
        String result = "";
        String ward = store.get("DPT", dfn, ".1");
        if (ward != null && !ward.isEmpty()) {
            result = firstAdmin(dfn, locVal, oiVal, sch, admin, store);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private String firstAdmin(String dfn, String loc, String oi, String sch, String admin, VistaGlobalStore store) {
        String rec = store.get("DPT", dfn, "ADMIN");
        if (rec == null || rec.isEmpty()) {
            return "";
        }
        String startText = VistaGlobalStore.pieceOf(rec, "^", 1);
        String startTime = VistaGlobalStore.pieceOf(rec, "^", 2);
        String duration = VistaGlobalStore.pieceOf(rec, "^", 3);
        String firstAdmin = VistaGlobalStore.pieceOf(rec, "^", 4);
        return startText + "^" + startTime + "^" + duration + "^" + firstAdmin;
    }

    private VistaRpc.RpcResponse cptMods(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cptCode = req.arg(0);
        String viaDate = req.arg(1);
        if (viaDate == null || viaDate.isEmpty()) {
            viaDate = "TODAY";
        }
        List<String> out = new ArrayList<>();
        if (cptCode == null || cptCode.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("DIC42");
        int idx = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("DIC42", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!cptCode.equals(code)) {
                continue;
            }
            idx++;
            String modName = VistaGlobalStore.pieceOf(rec, "^", 2);
            String modIen = VistaGlobalStore.pieceOf(rec, "^", 3);
            out.add(modName + idx + "^" + modIen + "^" + modName + "^" + ien);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse curSpe(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String spec = store.get("DPT", dfn, "SPEC");
        if (spec == null || spec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String name = VistaGlobalStore.pieceOf(spec, "^", 3);
        String ien = VistaGlobalStore.pieceOf(spec, "^", 2);
        String obs = VistaGlobalStore.pieceOf(spec, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), name + "^" + ien + "^" + obs);
    }

    private VistaRpc.RpcResponse sigInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String prov = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        if (prov == null || prov.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        String patRec = store.get("DPT", dfn, "0");
        if (patRec == null || patRec.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        String provRec = store.get("VA200", prov, "0");
        if (provRec == null || provRec.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }

        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();

        String patName = VistaGlobalStore.pieceOf(patRec, "^", 1);
        out.add(patName == null ? "" : patName);

        out.add("Date of Issuance: " + VistaKernelLib.fmte(VistaKernelLib.dtFm(), ""));

        String provName = k.diqGet1(200, prov, ".01", "E");
        if (provName == null) {
            provName = VistaGlobalStore.pieceOf(provRec, "^", 1);
        }
        out.add("Provider: " + (provName == null ? "" : provName));

        String inst = req.site();
        if (inst == null || inst.isEmpty()) {
            inst = "1";
        }
        String instRec = store.get("DIC4", inst, "0");
        String line1 = VistaGlobalStore.pieceOf(instRec, "^", 1);
        String city = VistaGlobalStore.pieceOf(instRec, "^", 2);
        String state = VistaGlobalStore.pieceOf(instRec, "^", 3);
        String zip = VistaGlobalStore.pieceOf(instRec, "^", 4);
        String name = VistaGlobalStore.pieceOf(instRec, "^", 5);

        int addrCount = 0;
        StringBuilder addr = new StringBuilder();
        if (line1 != null && !line1.isEmpty()) {
            addr.append(line1);
            addrCount++;
        }
        if (city != null && !city.isEmpty()) {
            if (addrCount > 0) {
                addr.append(", ");
            }
            addr.append(city);
            addrCount++;
        }
        if (state != null && !state.isEmpty()) {
            if (addrCount > 0) {
                addr.append("  ");
            }
            addr.append(state);
            addrCount++;
        }
        if (zip != null && !zip.isEmpty()) {
            if (addrCount > 0) {
                addr.append("  ");
            }
            addr.append(zip);
            addrCount++;
        }
        if (addrCount == 0) {
            out.add("No Address on record");
            if (name != null && !name.isEmpty()) {
                out.add("for " + name);
            }
        } else {
            out.add(addr.toString());
        }

        String dea = deaXuser(store, prov, null);
        out.add("DEA: " + (dea == null ? "" : dea));

        String detox = detoxXuser(store, prov, null);
        if (detox != null && !detox.isEmpty()) {
            out.add("Detox: " + detox);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String deaXuser(VistaGlobalStore store, String ien, String date) {
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        if (date == null || date.isEmpty()) {
            date = VistaKernelLib.dtFm();
        }
        String n = store.get("VA200", ien, "PS");
        String nva = store.get("VA200", ien, "TPB");
        String p6 = VistaGlobalStore.pieceOf(n, "^", 6);
        String nvaP1 = VistaGlobalStore.pieceOf(nva, "^", 1);
        boolean fb = "4".equals(p6) || "3".equals(p6) || "1".equals(nvaP1);

        String ret = "";
        String altret = "";

        List<String> ps4Iens = store.getSubEntries("VA200", ien, "PS4");
        if (ps4Iens == null) {
            ps4Iens = new ArrayList<>();
        }
        for (String j : ps4Iens) {
            if (j == null || j.isEmpty()) {
                continue;
            }
            String rec0 = store.getSub("VA200", ien, "PS4", j);
            if (rec0 == null) {
                rec0 = "";
            }
            String kIen = VistaGlobalStore.pieceOf(rec0, "^", 3);
            if (kIen == null || kIen.isEmpty()) {
                continue;
            }
            String xtvRec = store.get("XTV89919", kIen, "0");
            String p6x = VistaGlobalStore.pieceOf(xtvRec, "^", 6);
            if ("1".equals(p6x)) {
                String xdt = VistaGlobalStore.pieceOf(xtvRec, "^", 4);
                if (xdt == null || xdt.isEmpty()) {
                    ret = "Q";
                } else if (!"Q".equals(ret)) {
                    if (xdt.compareTo(date) >= 0) {
                        ret = VistaGlobalStore.pieceOf(rec0, "^", 1);
                    }
                    if (xdt.compareTo(date) < 0) {
                        ret = "E";
                    }
                }
            }
            String p7x = VistaGlobalStore.pieceOf(xtvRec, "^", 7);
            if (ret.length() <= 6 && altret.isEmpty() && "1".equals(p7x)) {
                String xdt = VistaGlobalStore.pieceOf(xtvRec, "^", 4);
                if (xdt != null && !xdt.isEmpty() && xdt.compareTo(date) >= 0) {
                    altret = VistaGlobalStore.pieceOf(rec0, "^", 1);
                    String suf = VistaGlobalStore.pieceOf(rec0, "^", 2);
                    if (suf != null && !suf.isEmpty()) {
                        altret = altret + "-" + suf;
                    }
                }
            }
        }

        if (ret.length() > 6) {
            return ret;
        }
        if (fb && !altret.isEmpty()) {
            return altret;
        }
        if ("Q".equals(ret) || "E".equals(ret)) {
            return ret;
        }
        return "";
    }

    private String detoxXuser(VistaGlobalStore store, String ien, String date) {
        if (ien == null || ien.isEmpty()) {
            return "";
        }
        if (date == null || date.isEmpty()) {
            date = VistaKernelLib.dtFm();
        }
        List<String> ps4Iens = store.getSubEntries("VA200", ien, "PS4");
        if (ps4Iens == null) {
            return "";
        }
        for (String j : ps4Iens) {
            if (j == null || j.isEmpty()) {
                continue;
            }
            String rec0 = store.getSub("VA200", ien, "PS4", j);
            if (rec0 == null) {
                continue;
            }
            String kIen = VistaGlobalStore.pieceOf(rec0, "^", 3);
            if (kIen == null || kIen.isEmpty()) {
                continue;
            }
            String xtvRec = store.get("XTV89919", kIen, "0");
            String p6x = VistaGlobalStore.pieceOf(xtvRec, "^", 6);
            if ("1".equals(p6x)) {
                String xdt = VistaGlobalStore.pieceOf(xtvRec, "^", 4);
                if (xdt != null && !xdt.isEmpty() && xdt.compareTo(date) >= 0) {
                    return VistaGlobalStore.pieceOf(rec0, "^", 1);
                }
            }
        }
        return "";
    }

    private VistaRpc.RpcResponse defRfReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String viaIen = req.arg(0);
        String dfn = req.arg(1);
        String resolve = req.arg(2);
        if (parseIntSafe(viaIen) == 0) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        int res = parseIntSafe(resolve);
        if (res != 0 && parseIntSafe(dfn) == 0) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        String rec = store.get("ORD10098", viaIen, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        String text = VistaGlobalStore.pieceOf(rec, "^", 1);
        if (text == null) {
            text = "";
        }
        if (res != 0) {
            String patRec = store.get("DPT", dfn, "0");
            String patName = VistaGlobalStore.pieceOf(patRec, "^", 1);
            if (patName != null && !patName.isEmpty()) {
                text = text.replace("{PATIENT}", patName);
            }
        }
        List<String> out = new ArrayList<>();
        out.add(text);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getSurr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rec = store.get("VA200", user, "SURR");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = VistaGlobalStore.pieceOf(rec, "^", 1);
        if (parseIntSafe(ien) < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    private VistaRpc.RpcResponse isProSvc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String gmrcien = req.arg(0);
        if (gmrcien == null || gmrcien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rec = store.get("ORD10098", gmrcien, "0");
        String p131 = VistaGlobalStore.pieceOf(rec, "^", 131);
        if ("1".equals(p131)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "");
    }

    private VistaRpc.RpcResponse radSrc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String srcType = req.arg(0);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DIC34");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("DIC34", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(rec, "^", 2);
            if (srcType != null && !srcType.isEmpty() && !srcType.equals(p2)) {
                continue;
            }
            String inactive = store.get("DIC34", ien, "I");
            if (inactive != null && !inactive.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(rec, "^", 1);
            out.add(ien + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rptList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (parseIntSafe(dfn) == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String siteRec = store.get("DIC4", req.site(), "0");
        String siteName = VistaGlobalStore.pieceOf(siteRec, "^", 2);
        String siteNum = VistaGlobalStore.pieceOf(siteRec, "^", 3);
        String site = (siteName == null ? "" : siteName) + ";" + (siteNum == null ? "" : siteNum);
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("SRF");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("SRF", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!dfn.equals(pat)) {
                continue;
            }
            String p2 = VistaGlobalStore.pieceOf(rec, "^", 2);
            String p3 = VistaGlobalStore.pieceOf(rec, "^", 3);
            String p4 = VistaGlobalStore.pieceOf(rec, "^", 4);
            String p4Tail = p4.contains(";") ? p4.substring(p4.indexOf(';') + 1) : p4;
            String labWork = store.get("SRF", ien, "49");
            String labFlag = (labWork != null && !labWork.isEmpty()) ? "Yes" : "No";
            String status = store.get("SRF", ien, "STATUS");
            if (status == null || status.isEmpty()) {
                status = "UNKNOWN";
            }
            String spec = store.get("SRF", ien, "SPEC");
            String prinPx = store.get("SRF", ien, "PRINPX");
            StringBuilder sb = new StringBuilder();
            sb.append(site).append('^').append(ien).append('^').append(p3).append('^').append(p2)
                    .append('^').append(p4Tail).append('^').append("LAB WORK-").append(labFlag)
                    .append('^').append("STATUS-").append(status)
                    .append('^').append("SPEC-").append(spec == null ? "" : spec)
                    .append('^').append("").append('^').append("").append('^')
                    .append("PRINPX-").append(prinPx == null ? "" : prinPx);
            out.add(sb.toString());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse bms(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String path = req.arg(0);
        if (path == null || path.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing PATH Parameters"));
        }
        String rec = store.get("VIABMS", path, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("Missing Parameters"));
        }
        List<String> out = new ArrayList<>();
        String[] parts = rec.split("\\^", -1);
        for (String p : parts) {
            out.add(p);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse efr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String via = req.arg(0);
        List<String> out = new ArrayList<>();
        if (via == null || via.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("RESEARCH");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("RESEARCH", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String key = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (key == null || !key.equals(via)) {
                continue;
            }
            String labRec = store.get("LAB", ien, "0");
            out.add(ien + "^" + (labRec == null ? "" : labRec));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse immType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cvxs = req.arg(0);
        List<String> out = new ArrayList<>();
        if (cvxs != null && !cvxs.isEmpty()) {
            String[] codes = cvxs.split(",");
            for (String code : codes) {
                String trimmed = code.trim();
                if (trimmed.isEmpty()) {
                    continue;
                }
                String rec = store.get("IMM", trimmed, "0");
                if (rec == null || rec.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(rec, "^", 1);
                out.add(trimmed + "^" + name);
            }
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> iens = store.orderIens("IMM");
        Map<String, String> seen = new LinkedHashMap<>();
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("IMM", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String type = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!"IMM".equals(type)) {
                continue;
            }
            String code = VistaGlobalStore.pieceOf(rec, "^", 3);
            String name = VistaGlobalStore.pieceOf(rec, "^", 2);
            seen.put(code + "^" + name, "");
        }
        for (String key : seen.keySet()) {
            String[] parts = key.split("\\^", -1);
            String code = parts.length > 0 ? parts[0] : "";
            String name = parts.length > 1 ? parts[1] : "";
            out.add(name + "^" + code);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getDem(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("DFN REQUIRED - NOT RECEIVED"));
        }
        String rec = store.get("DPT", dfn, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("PATIENT NOT FOUND"));
        }
        List<String> out = new ArrayList<>();
        out.add(VistaGlobalStore.pieceOf(rec, "^", 1));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 9));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 3));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 4));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 5));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 6));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 7));
        out.add("");
        out.add(VistaGlobalStore.pieceOf(rec, "^", 8));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 10));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 11));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 12));
        out.add(VistaGlobalStore.pieceOf(rec, "^", 13));
        out.add("BID^" + VistaGlobalStore.pieceOf(rec, "^", 14));
        out.add("PID^" + VistaGlobalStore.pieceOf(rec, "^", 15));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse valSch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String psType = req.arg(1);
        if (psType == null || psType.isEmpty()) {
            psType = "I";
        }
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String rec = store.get("PSRX", x, "SCH");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse extName(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rec = store.get("VA200", ien, "0");
        String name = VistaGlobalStore.pieceOf(rec, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), name == null ? "" : name);
    }

    private VistaRpc.RpcResponse device(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String rec = store.get("DEVICE", ien, "0");
        String name = VistaGlobalStore.pieceOf(rec, "^", 1);
        return VistaRpc.RpcResponse.single(req.rpcName(), name == null ? "" : name);
    }

    private VistaRpc.RpcResponse editDrfr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String viaIen = req.arg(0);
        String text = req.arg(1);
        if (parseIntSafe(viaIen) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Invalid IEN");
        }
        if (text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Missing text");
        }
        String rec = store.get("ORD10098", viaIen, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^Record not found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + text);
    }

    private VistaRpc.RpcResponse save(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String data = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^DFN REQUIRED");
        }
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^NO DATA");
        }
        String rec = store.get("DPT", dfn, "0");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^PATIENT NOT FOUND");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^SAVED");
    }

    private int parseIntSafe(String s) {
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