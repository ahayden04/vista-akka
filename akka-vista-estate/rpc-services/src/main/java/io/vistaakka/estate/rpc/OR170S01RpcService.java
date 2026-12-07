package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class OR170S01RpcService implements VistaRpcService {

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
                "OR GET COMBAT VET",
                "OR NO PATIENT CSLT LOOKUP",
                "ORACCES2 DIETINFO",
                "ORACCES2 LABSBYXREF",
                "ORACCESS EHRACTIVE",
                "ORACCESS GETNOTES",
                "ORALEAPI REPORT",
                "ORAM APPTMTCH",
                "ORAM HCT",
                "ORAM ORDER",
                "ORAM PATIENT",
                "ORAM PROVIDER",
                "ORAM1 OUTINR",
                "ORAM1 PCGOAL",
                "ORAM1 PTCHECK",
                "ORAM2 NOACT",
                "ORAM2 SHOWRATE",
                "ORAM3 PTADR",
                "ORAM3 PTFONE",
                "ORAMSET GETCLINS",
                "ORAMSET INDICS",
                "ORAMX CONSULT",
                "ORAMX PCESET",
                "ORB RENEW ALERT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "OR GET COMBAT VET" -> combatVet(req, store);
            case "OR NO PATIENT CSLT LOOKUP" -> csltNoPatient(req, store);
            case "ORACCES2 DIETINFO" -> dietInfo(req, store);
            case "ORACCES2 LABSBYXREF" -> labsByXref(req, store);
            case "ORACCESS EHRACTIVE" -> ehrActive(req, store);
            case "ORACCESS GETNOTES" -> getNotes(req, store);
            case "ORALEAPI REPORT" -> alertReport(req, store);
            case "ORAM APPTMTCH" -> apptMatch(req, store);
            case "ORAM HCT" -> hct(req, store);
            case "ORAM ORDER" -> order(req, store);
            case "ORAM PATIENT" -> patient(req, store);
            case "ORAM PROVIDER" -> provider(req, store);
            case "ORAM1 OUTINR" -> outInr(req, store);
            case "ORAM1 PCGOAL" -> pcGoal(req, store);
            case "ORAM1 PTCHECK" -> ptCheck(req, store);
            case "ORAM2 NOACT" -> noAct(req, store);
            case "ORAM2 SHOWRATE" -> showRate(req, store);
            case "ORAM3 PTADR" -> ptAdr(req, store);
            case "ORAM3 PTFONE" -> ptFone(req, store);
            case "ORAMSET GETCLINS" -> getClins(req, store);
            case "ORAMSET INDICS" -> indics(req, store);
            case "ORAMX CONSULT" -> consult(req, store);
            case "ORAMX PCESET" -> pceSet(req, store);
            case "ORB RENEW ALERT" -> renewAlert(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    private VistaRpc.RpcResponse combatVet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTCV");
        }
        String cv = store.get("DPT", dfn, "CV");
        if (cv == null || cv.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTCV");
        }
        String p1 = VistaGlobalStore.pieceOf(cv, "^", 1);
        String p3 = VistaGlobalStore.pieceOf(cv, "^", 3);
        if (!"1".equals(p1) || "0".equals(p3)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NOTCV");
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^" + VistaGlobalStore.pieceOf(cv, "^", 2));
        lines.add("1^" + VistaGlobalStore.pieceOf(cv, "^", 4));
        lines.add("2^" + VistaGlobalStore.pieceOf(cv, "^", 5));
        lines.add("3^" + VistaGlobalStore.pieceOf(cv, "^", 6));
        lines.add("4^" + VistaGlobalStore.pieceOf(cv, "^", 7));
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse csltNoPatient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String serv = req.arg(2);
        String status = req.arg(3);
        String prov = req.arg(4);
        if (prov.isEmpty() && (serv.isEmpty() || "0".equals(serv))) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Service not selected"));
        }
        if (status.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Status not selected"));
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ien : store.orderIens("GMR1208")) {
            String node = store.get("GMR1208", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String st = VistaGlobalStore.pieceOf(node, "^", 5);
            if (!status.contains(st)) {
                continue;
            }
            count++;
            out.add(count + "^" + node);
        }
        if (out.isEmpty()) {
            out.add("0^No consults found");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // DIETINFO^ORACCES2
    private VistaRpc.RpcResponse dietInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("DIETETICS");
        // S DIET=$O(^ORD(100.98,"B","DIETETICS",0))
        String diet = null;
        for (String ien : store.orderIens("ORD10098")) {
            String node = store.get("ORD10098", ien, "0");
            if (node == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(node, "^", 1);
            if ("DIETETICS".equals(name)) {
                diet = ien;
                break;
            }
        }
        if (diet == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // F IEN=$O(^ORD(100.98,DIET,1,IEN))
        List<String> subIens = store.getSubEntries("ORD10098", diet, "1");
        if (subIens == null) {
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        for (String ien : subIens) {
            String sub = store.getSub("ORD10098", diet, "1", ien);
            if (sub == null) {
                continue;
            }
            String dg = VistaGlobalStore.pieceOf(sub, "^", 1);
            if (dg.isEmpty() || !isNumeric(dg) || parseIntSafe(dg) <= 0) {
                continue;
            }
            // FINDTYP^ORWDFH
            String dgNode = store.get("ORD10098", dg, "0");
            String type = dgNode == null ? "" : VistaGlobalStore.pieceOf(dgNode, "^", 3);
            if ("D AO".equals(type)) {
                type = "A";
            }
            if (!type.isEmpty()) {
                type = type.substring(0, 1);
            }
            if (type.isEmpty()) {
                continue;
            }
            String name = dgNode == null ? "" : VistaGlobalStore.pieceOf(dgNode, "^", 3);
            if ("D CON".equals(name)) {
                continue;
            }
            out.add(dg + "^" + type + "^" + name);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse labsByXref(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dgsName = req.arg(0);
        if (dgsName.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        String xref = "S." + dgsName;
        if (!"S.LAB".equals(xref) && !"S.AP".equals(xref)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^");
        }
        Map<String, String> codes = new LinkedHashMap<>();
        for (String ien : store.orderIens("ORD10143")) {
            String lr = store.get("ORD10143", ien, "LR");
            String code = lr == null ? "" : VistaGlobalStore.pieceOf(lr, "^", 6);
            if (code.isEmpty()) {
                code = "CH";
            }
            codes.putIfAbsent(code, code);
        }
        StringBuilder sb = new StringBuilder("^");
        for (String c : codes.keySet()) {
            sb.append(c).append("^");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse ehrActive(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String v = store.get("XTV898951", "ONEHR", "0");
        if (v == null || v.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), VistaGlobalStore.pieceOf(v, "^", 1));
    }

    // GETNOTES^ORACCESS -> ACCESS^ORACCES2 with GETNOTES=2
    private VistaRpc.RpcResponse getNotes(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);

        // ORTABS table (from ORACCESS routine)
        // 1:Parameter, 2:Code, 3:Internal Name, 4:Display Name, 5=1=Template access
        String[][] orTabs = new String[][] {
                { "OR CPRS TABS WRITE ACCESS", "O", "ORDERS", "Orders", "1" },
                { "OR CPRS TABS WRITE ACCESS", "N", "NOTES", "Notes", "1" },
                { "OR CPRS TABS WRITE ACCESS", "C", "CONSULTS", "Consults", "1" },
                { "OR CPRS TABS WRITE ACCESS", "D", "DCSM", "Discharge Summaries", "1" },
                { "OR CPRS TABS WRITE ACCESS", "S", "SURGERY", "Surgery", "1" },
                { "OR CPRS OTHER WRITE ACCESS", "P", "PROBLEMS", "Problems", "0" },
                { "OR CPRS OTHER WRITE ACCESS", "M", "MEDS", "Meds", "0" },
                { "OR CPRS OTHER WRITE ACCESS", "A", "ALLERGIES", "Allergies", "0" },
                { "OR CPRS OTHER WRITE ACCESS", "I", "IMMUNIZATIONS", "Immunizations", "0" },
                { "OR CPRS OTHER WRITE ACCESS", "E", "ENCOUNTERS", "Encounters", "0" },
                { "OR CPRS OTHER WRITE ACCESS", "D", "DELAYED ORDERS", "Delayed Orders", "0" }
        };

        // Determine which tabs have write access
        List<String> notes = new ArrayList<>();
        for (String[] tab : orTabs) {
            String param = tab[0];
            String code = tab[1];
            String internalName = tab[2];
            String displayName = tab[3];
            String templateFlag = tab[4];

            String value = k.xparGet("ALL", param, code);
            if (value == null || value.isEmpty()) {
                value = "0";
            }
            if (!"1".equals(value)) {
                continue;
            }
            // Skip Orders and Delayed Orders for notes
            if ("O".equals(code) && "ORDERS".equals(internalName)) {
                continue;
            }
            if ("D".equals(code) && "DELAYED ORDERS".equals(internalName)) {
                continue;
            }
            String desc = displayName;
            if ("1".equals(templateFlag)) {
                desc = desc + ", template access allowed";
            }
            notes.add(desc);
        }

        List<String> out = new ArrayList<>();
        out.add("Write access allowed for the following tabs:");
        for (String n : notes) {
            out.add("   " + n);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // REPORT^ORALEAPI
    private VistaRpc.RpcResponse alertReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdt = req.arg(0);
        String edt = req.arg(1);
        String typ = req.arg(2);
        if (!typ.isEmpty() && !"OR".equals(typ) && !"TIU".equals(typ)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("ORY"));
        }

        // Default EDT to now with .99999
        if (edt.isEmpty()) {
            edt = VistaKernelLib.nowFm() + ".99999";
        } else if (!edt.contains(".")) {
            edt = edt + ".999999";
        }
        // Default SDT to EDT-30
        if (sdt.isEmpty()) {
            sdt = VistaKernelLib.fmAdd(edt, -30);
        }

        List<String> out = new ArrayList<>();
        int count = 0;

        List<String> dates = store.getSubEntries("XTV89921", "D", null);
        if (dates == null) {
            dates = new ArrayList<>();
        }
        TreeMap<String, List<String>> byDate = new TreeMap<>();
        for (String d : dates) {
            List<String> iens = store.getSubEntries("XTV89921", "D", d);
            if (iens != null) {
                byDate.put(d, iens);
            }
        }

        for (Map.Entry<String, List<String>> e : byDate.entrySet()) {
            String date = e.getKey();
            if (date.compareTo(sdt) < 0) {
                continue;
            }
            if (date.compareTo(edt) >= 0) {
                break;
            }
            for (String ien : e.getValue()) {
                String node = store.get("XTV89921", ien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String f01 = VistaGlobalStore.pieceOf(node, "^", 1);
                if (!f01.contains("OR") && !f01.contains("TIU")) {
                    continue;
                }
                if (f01.contains("ERR")) {
                    continue;
                }
                if (!typ.isEmpty() && !f01.contains(typ)) {
                    continue;
                }
                List<String> recips = store.getSubEntries("XTV89921", ien, "20");
                if (recips == null) {
                    continue;
                }
                for (String recip : recips) {
                    count++;
                    out.add(ien + "^" + recip);
                }
            }
        }
        if (out.isEmpty()) {
            out.add("ORY");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // APPTMTCH^ORAM -> GETAPPT^ORAM
    private VistaRpc.RpcResponse apptMatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cl = req.arg(1);
        String result = getAppt(store, dfn, cl);
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private String getAppt(VistaGlobalStore store, String dfn, String cl) {
        VistaKernelLib k = new VistaKernelLib(store);
        String now = VistaKernelLib.nowFm();
        int clNum = parseIntSafe(cl);
        if (clNum <= 0) {
            return now;
        }
        String lbd = k.xparGet(cl + ";SC(^ALL", "ORAM APPT MATCH LOOK-BACK", "1");
        int diff;
        if (lbd != null && !lbd.isEmpty()) {
            diff = -parseIntSafe(lbd);
        } else {
            diff = -1;
        }
        String edt = VistaKernelLib.fmAdd(VistaKernelLib.dtFm(), diff);
        String lad = k.xparGet(cl + ";SC(^ALL", "ORAM APPT MATCH LOOK-AHEAD", "1");
        int diff2;
        if (lad != null && !lad.isEmpty()) {
            diff2 = parseIntSafe(lad);
        } else {
            diff2 = 1;
        }
        String ldt = VistaKernelLib.fmAdd(VistaKernelLib.dtFm(), diff2) + ".2359";
        String vcl = k.xparGet(cl + ";SC(", "ORAM VISIT LOCATION", "1");
        String tcl = k.xparGet(cl + ";SC(", "ORAM PHONE CLINIC", "1");

        String best = null;
        for (String clinic : new String[] { vcl, tcl }) {
            if (clinic == null || clinic.isEmpty()) {
                continue;
            }
            List<String> dates = store.getSubEntries("SC", clinic, "S");
            if (dates == null) {
                continue;
            }
            for (String date : dates) {
                if (date.compareTo(edt) < 0 || date.compareTo(ldt) > 0) {
                    continue;
                }
                String apptNode = store.getSub("SC", clinic, "S", date);
                if (apptNode != null && apptNode.contains(dfn)) {
                    if (best == null || date.compareTo(best) > 0) {
                        best = date;
                    }
                }
            }
        }
        if (best != null) {
            return best;
        }
        return now;
    }

    // HCT^ORAM
    private VistaRpc.RpcResponse hct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String lr = store.get("DPT", dfn, "LR");
        if (lr == null || lr.isEmpty() || parseIntSafe(lr) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "Patient has no VistA Lab Data.");
        }
        String oramHct = k.xparGet("ALL", "ORAM HCT/HGB REFERENCE", "1");
        if (oramHct == null || oramHct.isEmpty() || parseIntSafe(VistaGlobalStore.pieceOf(oramHct, "^", 1)) <= 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "HCT Param not set.");
        }
        String oramHctN = VistaGlobalStore.pieceOf(oramHct, "^", 2);
        String hctIen = VistaGlobalStore.pieceOf(oramHct, "^", 1);
        // Get lab data name from ^LAB(60,IEN,0) piece 5
        String labNode = store.get("LAB60", hctIen, "0");
        String oramDnm = "";
        if (labNode != null) {
            String p5 = VistaGlobalStore.pieceOf(labNode, "^", 5);
            String[] parts = p5.split(";", -1);
            oramDnm = parts.length > 1 ? parts[1] : "";
        }
        if (oramDnm.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "Data Name not defined for " + oramHctN + " in Lab Test File.");
        }
        // Iterate ^LR(LRDFN,"CH",LDATE)
        List<String> dates = store.getSubEntries("LR", lr, "CH");
        String hct = "";
        String hctDate = "";
        if (dates != null) {
            for (String ldate : dates) {
                String node = store.getSub("LR", lr, "CH", ldate);
                if (node == null) {
                    continue;
                }
                String val = VistaGlobalStore.pieceOf(node, "^", 1);
                if (val.isEmpty()) {
                    continue;
                }
                hct = val;
                hctDate = ldate;
                break;
            }
        }
        if (hct.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NONE");
        }
        String fmtDate = "";
        if (!hctDate.isEmpty()) {
            fmtDate = VistaKernelLib.fmte(hctDate.substring(0, Math.min(7, hctDate.length())), "2");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), hct + "^" + fmtDate + "^" + oramHctN);
    }

    private VistaRpc.RpcResponse order(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String np = req.arg(1);
        String loc = req.arg(2);
        String qo = req.arg(3);
        String cdt = req.arg(4);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Patient id");
        }
        if (np.isEmpty() || "0".equals(np)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Provider id");
        }
        if (loc.isEmpty() || "0".equals(loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Location id");
        }
        if (qo.isEmpty() || "0".equals(qo)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Quick Order id");
        }
        if (cdt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Collection Date/Time");
        }
        String qoNode = store.get("ORD10143", qo, "0");
        if (qoNode == null || qoNode.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Quick Order id");
        }
        String dlg = VistaGlobalStore.pieceOf(qoNode, "^", 1);
        String dg = VistaGlobalStore.pieceOf(qoNode, "^", 5);
        if (dlg.isEmpty() || dg.isEmpty() || "0".equals(dg)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^invalid Quick Order id - no Display Group");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^Order placed for " + dlg);
    }

    // PATIENT^ORAM
    private VistaRpc.RpcResponse patient(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || parseIntSafe(dfn) < 1) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("DPT", dfn, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String curAdm = store.get("DPT", dfn, ".105");
        if (curAdm == null) {
            curAdm = "";
        }
        String ptName = VistaGlobalStore.pieceOf(node, "^", 1);
        String gender = VistaGlobalStore.pieceOf(node, "^", 2);
        String ssn = VistaGlobalStore.pieceOf(node, "^", 9);
        String now = VistaKernelLib.nowFm();
        String rd = VistaKernelLib.fmte(now.substring(0, Math.min(12, now.length())), "2");
        // ORAMPLOC from ^ORAM(103,DFN,6) piece 2
        String plocNode = store.get("ORAM103", dfn, "6");
        String ploc = plocNode == null ? "" : VistaGlobalStore.pieceOf(plocNode, "^", 2);
        String vdt = "";
        if (parseIntSafe(ploc) > 0) {
            vdt = getAppt(store, dfn, ploc);
        }
        if (vdt == null || vdt.isEmpty() || parseIntSafe(vdt) <= 0) {
            vdt = now;
        }
        // Pad month/day
        String[] rdParts = rd.split("/", -1);
        if (rdParts.length >= 2) {
            if (rdParts[0].length() == 1) {
                rdParts[0] = "0" + rdParts[0];
            }
            if (rdParts[1].length() == 1) {
                rdParts[1] = "0" + rdParts[1];
            }
            rd = String.join("/", rdParts);
        }
        String dtime = "";
        return VistaRpc.RpcResponse.single(req.rpcName(),
                dfn + "^" + ptName + "^" + gender + "^" + curAdm + "^" + now + "^" + ssn + "^" + rd
                        + "^" + ploc + "^" + dtime + "^" + vdt);
    }

    private VistaRpc.RpcResponse provider(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^^");
        }
        String node = store.get("VA200", duz, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), duz + "^^");
        }
        String name = VistaGlobalStore.pieceOf(node, "^", 1);
        String init = VistaGlobalStore.pieceOf(node, "^", 2);
        return VistaRpc.RpcResponse.single(req.rpcName(), duz + "^" + name + "^" + init);
    }

    private VistaRpc.RpcResponse outInr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String inr = req.arg(0);
        if (inr.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^^"));
        }
        String[] parts = inr.split("\\^", -1);
        List<String> out = new ArrayList<>();
        for (int i = 0; i + 1 < parts.length; i += 2) {
            String val = parts[i];
            String dt = parts[i + 1];
            if (dt.isEmpty()) {
                out.add("^^");
            } else {
                out.add(val + "^" + dt + "^" + VistaKernelLib.fmte(dt, ""));
            }
        }
        if (out.isEmpty()) {
            out.add("^^");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pcGoal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cmplx = req.arg(1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^0");
        }
        int r = 0;
        int good = 0;
        String lastDate = "";
        for (String sno : store.orderIens("OR100")) {
            String node = store.get("OR100", sno, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            if ("1".equals(cmplx) && node.contains("COMPLEX PATIENT")) {
                continue;
            }
            String nd = VistaGlobalStore.pieceOf(node, "^", 1);
            String inrStr = VistaGlobalStore.pieceOf(node, "^", 3);
            String goal = VistaGlobalStore.pieceOf(node, "^", 12);
            if (inrStr.isEmpty() || goal.isEmpty()) {
                continue;
            }
            if (nd.equals(lastDate)) {
                continue;
            }
            double inr;
            double low;
            double high;
            try {
                inr = Double.parseDouble(inrStr);
                String[] g = goal.split("-", -1);
                low = Double.parseDouble(g[0].trim());
                high = g.length > 1 ? Double.parseDouble(g[1].trim().split(" ")[0]) : low;
            } catch (NumberFormatException e) {
                continue;
            }
            low = low - (0.1 * low);
            high = high + (0.1 * high);
            r++;
            lastDate = nd;
            if (inr >= low && inr <= high) {
                good++;
            }
        }
        String pc = r > 0 ? String.format("%.4s", (good * 100.0 / r)) : "";
        return VistaRpc.RpcResponse.single(req.rpcName(), pc + "^" + r);
    }

    private VistaRpc.RpcResponse ptCheck(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("OR100", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        String loc = store.get("OR100", dfn, "6");
        String ptLoc = loc == null ? "" : VistaGlobalStore.pieceOf(loc, "^", 2);
        if (ptLoc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "2");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    // NOACT^ORAM2
    private VistaRpc.RpcResponse noAct(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String days = req.arg(0);
        String clinic = req.arg(1);
        int d;
        try {
            d = days.isEmpty() ? 0 : Integer.parseInt(days.trim());
        } catch (NumberFormatException e) {
            d = 0;
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String dfn : store.orderIens("ORAM103")) {
            String node = store.get("ORAM103", dfn, "6");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String clin = VistaGlobalStore.pieceOf(node, "^", 2);
            if (!clinic.isEmpty() && !clinic.equals(clin)) {
                continue;
            }
            String last = store.get("ORAM103", dfn, "LAST");
            if (last == null || last.isEmpty()) {
                continue;
            }
            count++;
            out.add(count + "^" + dfn + "^" + clin + "^" + last + "^" + d);
        }
        if (out.isEmpty()) {
            out.add("No patients lost to follow-up " + days + " days or longer.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // SHOWRATE^ORAM2
    private VistaRpc.RpcResponse showRate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^0");
        }
        int r = 0;
        int onTime = 0;
        List<String> fsdts = store.getSubEntries("ORAM103", dfn, "3");
        if (fsdts != null) {
            for (String fsdt : fsdts) {
                List<String> fss = store.getSubEntries("ORAM103", dfn, "3");
                if (fss == null) {
                    continue;
                }
                for (String fs : fss) {
                    String node = store.get("ORAM103", dfn, "3");
                    if (node == null) {
                        continue;
                    }
                    String scr = VistaGlobalStore.pieceOf(node, "^", 13);
                    if (scr.isEmpty()) {
                        continue;
                    }
                    r++;
                    if ("1".equals(scr)) {
                        onTime++;
                    }
                }
            }
        }
        String pc = r > 0 ? String.format("%.4s", (onTime * 100.0 / r)) : "";
        return VistaRpc.RpcResponse.single(req.rpcName(), pc + "^" + r);
    }

    private VistaRpc.RpcResponse ptAdr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NONE");
        }
        String node = store.get("DPT", dfn, ".11");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NONE");
        }
        String add = VistaGlobalStore.pieceOf(node, "^", 1);
        String add2 = VistaGlobalStore.pieceOf(node, "^", 2);
        String add3 = VistaGlobalStore.pieceOf(node, "^", 3);
        String city = VistaGlobalStore.pieceOf(node, "^", 4);
        String code = VistaGlobalStore.pieceOf(node, "^", 5);
        String zip = VistaGlobalStore.pieceOf(node, "^", 6);
        String bad = VistaGlobalStore.pieceOf(node, "^", 16);
        String st = "";
        if (!code.isEmpty()) {
            String stNode = store.get("DIC5", code, "0");
            if (stNode != null && !stNode.isEmpty()) {
                st = VistaGlobalStore.pieceOf(stNode, "^", 2);
            }
        }
        if (bad.isEmpty()) {
            bad = "0";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(),
                add + "^" + add2 + "^" + add3 + "^" + city + "^" + st + "^" + zip + "^" + bad + "^.11");
    }

    private VistaRpc.RpcResponse ptFone(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "NONE");
        }
        String node = store.get("DPT", dfn, ".13");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^^^^^0");
        }
        String home = VistaGlobalStore.pieceOf(node, "^", 1);
        String work = VistaGlobalStore.pieceOf(node, "^", 2);
        String cell = VistaGlobalStore.pieceOf(node, "^", 4);
        String pager = VistaGlobalStore.pieceOf(node, "^", 5);
        String email = VistaGlobalStore.pieceOf(node, "^", 3);
        return VistaRpc.RpcResponse.single(req.rpcName(),
                home + "^" + work + "^" + cell + "^" + pager + "^" + email + "^0");
    }

    // GETCLINS^ORAMSET
    private VistaRpc.RpcResponse getClins(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        List<String> out = new ArrayList<>();
        // ENVAL^XPAR(.LIST,"ORAM CLINIC NAME",1,.ERR)
        List<String> list = k.xparGetList("ALL", "ORAM CLINIC NAME");
        if (list == null || list.isEmpty()) {
            out.add("0^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int count = 0;
        for (String entry : list) {
            String name = VistaGlobalStore.pieceOf(entry, "^", 1);
            if (name.isEmpty()) {
                continue;
            }
            count++;
            out.add(count + "^" + name + "^" + VistaGlobalStore.pieceOf(entry, "^", 2));
        }
        if (count == 0) {
            out.add("0^0");
        } else {
            out.add(0, "0^" + count);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // INDICS^ORAMSET
    private VistaRpc.RpcResponse indics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String orvdt = req.arg(0);
        if (orvdt.isEmpty()) {
            orvdt = VistaKernelLib.dtFm();
        }
        // IMPLDT=$$IMPDATE^LEXU("10D") - get implementation date from ^LEX(757.03,"B","10D",0) piece 11
        String implDt = "";
        for (String ien : store.orderIens("LEX75703")) {
            String node = store.get("LEX75703", ien, "0");
            if (node == null) {
                continue;
            }
            String sab = VistaGlobalStore.pieceOf(node, "^", 1);
            if ("10D".equals(sab)) {
                implDt = VistaGlobalStore.pieceOf(node, "^", 11);
                break;
            }
        }
        List<String> list;
        if (!implDt.isEmpty() && implDt.compareTo(orvdt) > 0) {
            list = k.xparGetList("SYS^PKG", "ORAM INDICATIONS FOR CARE");
        } else {
            list = k.xparGetList("SYS^PKG", "ORAM I10 INDICATIONS FOR CARE");
        }
        List<String> out = new ArrayList<>();
        if (list == null || list.isEmpty()) {
            out.add("0^0");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int count = 0;
        for (String entry : list) {
            count++;
            out.add(count + "^" + entry);
        }
        if (count == 0) {
            out.add("0^0");
        } else {
            out.add(0, "0^" + count);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // CONSULT^ORAMX
    private VistaRpc.RpcResponse consult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String cname = req.arg(1);
        if (dfn.isEmpty() || "0".equals(dfn) || cname.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
        }
        List<String> out = new ArrayList<>();
        int count = 0;
        List<String> dates = store.getSubEntries("GMR123", "AD", dfn);
        if (dates != null) {
            for (String date : dates) {
                List<String> iens = store.getSubEntries("GMR123", "AD", dfn);
                if (iens == null) {
                    continue;
                }
                for (String ien : iens) {
                    String node = store.get("GMR123", ien, "0");
                    if (node == null || node.isEmpty()) {
                        continue;
                    }
                    String svc = VistaGlobalStore.pieceOf(node, "^", 3);
                    if (!cname.equals(svc)) {
                        continue;
                    }
                    String sts = VistaGlobalStore.pieceOf(node, "^", 5);
                    if (!"PENDING".equals(sts) && !"ACTIVE".equals(sts) && !"SCHEDULED".equals(sts)) {
                        continue;
                    }
                    count++;
                    String dt = VistaGlobalStore.pieceOf(node, "^", 2);
                    out.add(count + "^" + VistaKernelLib.fmte(dt, "2P") + ":  " + svc + "  ^"
                            + VistaGlobalStore.pieceOf(node, "^", 1));
                }
            }
        }
        if (out.isEmpty()) {
            out.add("0");
        } else {
            out.add(0, "0^" + count);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse pceSet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String data1 = req.arg(1);
        String loc = req.arg(2);
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99");
        }
        if (loc.isEmpty() || "0".equals(loc)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99");
        }
        if (data1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99");
        }
        String ppr = VistaGlobalStore.pieceOf(VistaGlobalStore.pieceOf(data1, "|", 1), "~", 1);
        String cpt = VistaGlobalStore.pieceOf(data1, "|", 3);
        if (ppr.isEmpty() || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "99");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse renewAlert(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xqaid = req.arg(0);
        if (xqaid.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String node = store.get("XTV898951", xqaid, duz);
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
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
}