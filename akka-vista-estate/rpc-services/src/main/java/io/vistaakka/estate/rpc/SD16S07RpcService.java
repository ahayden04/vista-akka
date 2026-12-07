package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S07RpcService implements VistaRpcService {

    private static final String GS = "\u001e";
    private static final String FS = "\u001f";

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
                "SDEC01 CLINICS",
                "SDEC57 OBM",
                "SDECAPP GETYPE",
                "SDECAR ARAPPT",
                "SDECAR ARMRTC",
                "SDECAR ARMULT",
                "SDECAR AUDITGET",
                "SDECDEM MARITAL",
                "SDECDEM RELIGION",
                "SDECDEM ZIPLINK",
                "SDECDIS DISABIL",
                "SDECIDX RECCNT",
                "SDECRMG2 URGENCY",
                "SDECRMGP GETRMGUP",
                "SDECSTNG HELPLINK",
                "SDECU4 GETFONT",
                "SDECU4 PUTFONT",
                "SDECWL AUDITGET",
                "SDES ADDEDIT CLINIC GRP",
                "SDES CHECKIN",
                "SDES CHECKOUT",
                "SDES DISPLAY CONTACT",
                "SDES DISPOSITION APPT REQ",
                "SDES DISPOSITION RECALL REQ");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc");
        }
        return switch (rpc) {
            case "SDEC01 CLINICS" -> clinics(req, store);
            case "SDEC57 OBM" -> obm(req, store);
            case "SDECAPP GETYPE" -> getype(req, store);
            case "SDECAR ARAPPT" -> arappt(req, store);
            case "SDECAR ARMRTC" -> armrtc(req, store);
            case "SDECAR ARMULT" -> armult(req, store);
            case "SDECAR AUDITGET" -> arAuditGet(req, store);
            case "SDECDEM MARITAL" -> marital(req, store);
            case "SDECDEM RELIGION" -> religion(req, store);
            case "SDECDEM ZIPLINK" -> ziplink(req, store);
            case "SDECDIS DISABIL" -> disabil(req, store);
            case "SDECIDX RECCNT" -> reccnt(req, store);
            case "SDECRMG2 URGENCY" -> urgency(req, store);
            case "SDECRMGP GETRMGUP" -> getrmgup(req, store);
            case "SDECSTNG HELPLINK" -> helplink(req, store);
            case "SDECU4 GETFONT" -> getfont(req, store);
            case "SDECU4 PUTFONT" -> putfont(req, store);
            case "SDECWL AUDITGET" -> wlAuditGet(req, store);
            case "SDES ADDEDIT CLINIC GRP" -> rgAddEdit(req, store);
            case "SDES CHECKIN" -> checkin(req, store);
            case "SDES CHECKOUT" -> checkout(req, store);
            case "SDES DISPLAY CONTACT" -> displayContact(req, store);
            case "SDES DISPOSITION APPT REQ" -> dispositionApptReq(req, store);
            case "SDES DISPOSITION RECALL REQ" -> dispositionRecallReq(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDEC01 CLINICS (CLINICS^SDEC01)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse clinics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String stop = req.arg(0);
        String sc = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("T00030CLINSTOP^T00030CLINIEN^T00030CLINNAME" + GS);

        String stpl = "";
        // validate SC -> derive stop code from clinic
        if (!sc.isEmpty() && store.treeData("SC", sc) > 0) {
            stpl = store.treePiece("SC", 8, sc, "0");
        }
        // validate STOP
        if (stpl.isEmpty() && isNumeric(stop) && store.treeData("DIC", "40.7", stop) == 0) {
            out.add("-1^Invalid Clinic Stop id " + stop + "." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (stpl.isEmpty() && isNumeric(stop)) {
            stpl = stop;
        }
        // Amis reporting stop code "A"999
        if (stpl.isEmpty() && stop.startsWith("A")) {
            String amis = stop.substring(1);
            String ien = "";
            while (!(ien = store.treeOrder("DIC", 1, "40.7", "C", amis, ien)).isEmpty()) {
                if (store.treeData("DIC", "40.7", ien) > 0) {
                    stpl = stpl.isEmpty() ? ien : stpl + "|" + ien;
                }
            }
        }
        // partial clinic stop name lookup
        if (stpl.isEmpty() && !stop.isEmpty() && !isNumeric(stop)) {
            String stp = "";
            while (!(stp = store.treeOrder("DIC", 1, "40.7", "B", stp)).isEmpty()) {
                if (!stop.isEmpty() && !stp.contains(stop)) {
                    break;
                }
                String ien = "";
                while (!(ien = store.treeOrder("DIC", 1, "40.7", "B", stp, ien)).isEmpty()) {
                    if (store.treeData("DIC", "40.7", ien) > 0) {
                        stpl = stpl.isEmpty() ? ien : stpl + "|" + ien;
                    }
                }
            }
        }

        for (String stopIen : stpl.split("\\|", -1)) {
            if (stopIen.isEmpty()) {
                continue;
            }
            String sdcl = "";
            while (!(sdcl = store.treeOrder("SC", 1, "AST", stopIen, sdcl)).isEmpty()) {
                if (store.treeData("SC", sdcl) == 0) {
                    continue;
                }
                if (isInactiveClinic(store, sdcl)) {
                    continue;
                }
                String name = store.treePiece("SC", 1, sdcl, "0");
                out.add(stopIen + "^" + sdcl + "^" + name + GS);
            }
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private boolean isInactiveClinic(VistaGlobalStore store, String sdcl) {
        // INACTIVE^SDEC32 - clinic inactive flag; field 2505 in file 44 (piece 1 of node 2505)
        String inact = store.treePiece("SC", 1, sdcl, "2505");
        return "1".equals(inact);
    }

    private VistaRpc.RpcResponse obm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdcl = req.arg(0);
        String sdt = req.arg(1);
        String mrtc = req.arg(2);
        String usr = req.arg(3);
        List<String> out = new ArrayList<>();
        out.add("T00030CONTINUE^T00200MESSAGE^T00200PROMPT^T00030DEFAULT" + GS);
        if (sdcl.isEmpty()) {
            out.add("-1^Clinic ID is required." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("SC", sdcl)) {
            out.add("-1^Invalid Clinic ID." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (sdt.isEmpty()) {
            out.add("-1^Invalid appointment date/time." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!mrtc.isEmpty() && !"01".contains(mrtc)) {
            out.add("-1^Invalid MRTC flag." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!usr.isEmpty() && !store.exists("VA200", usr)) {
            out.add("-1^Invalid user ID." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Overbook allowed^Overbook this appointment?^N" + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECAPP GETYPE (GETYPE^SDECAPP)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse getype(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdien = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00020APPTTYPE_IEN^T00030APPTTYPE_NAME" + GS);
        if (sdien.isEmpty() || store.treeData("SDEC", "409.84", sdien) == 0) {
            out.add("-1^Invalid Appointment ID" + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // field .06 = APPOINTMENT TYPE pointer to file 409.1
        String typeIen = store.treePiece("SDEC", 6, "409.84", sdien, "0");
        String typeName = "";
        if (!typeIen.isEmpty()) {
            typeName = store.treePiece("SD", 1, "409.1", typeIen, "0");
        }
        out.add(typeIen + "^" + typeName + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse arappt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdappt = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030SDAPTYP" + GS);
        if (sdappt.isEmpty()) {
            out.add("-1^SDEC APPOINTMENT id is required." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (!store.exists("SDEC", sdappt)) {
            out.add("-1^Invalid SDEC APPOINTMENT ID." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sdX = store.piece("SDEC", sdappt, "0", 22);
        String file = VistaGlobalStore.pieceOf(sdX, ";", 2);
        String ien = VistaGlobalStore.pieceOf(sdX, ";", 1);
        String typ = switch (file) {
            case "SDWL(409.3," -> "E|";
            case "GMR(123," -> "C|";
            case "SD(403.5," -> "R|";
            case "SDEC(409.85," -> "A|";
            default -> "";
        };
        out.add(typ + ien + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECAR ARMRTC (ARMRTC^SDECAR)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse armrtc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030COUNT" + GS);
        if (arien.isEmpty() || store.treeData("SDEC", "409.85", arien) == 0) {
            out.add("-1^Invalid ID" + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int count = 0;
        String sdi = "";
        while (!(sdi = store.treeOrder("SDEC", 1, "409.85", arien, "2", sdi)).isEmpty()) {
            if (isNumeric(sdi) && Integer.parseInt(sdi) > 0) {
                count++;
            }
        }
        out.add(count + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECAR ARMULT (ARMULT^SDECAR)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse armult(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String mult = req.arg(1);
        List<String> out = new ArrayList<>();
        out.add("T00030ERRORCODE^T00030MESSAGE" + GS);
        if (arien.isEmpty()) {
            out.add("-1^SDEC APPT REQUEST id is required." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (store.treeData("SDEC", "409.85", arien) == 0) {
            out.add("-1^Invalid SDEC APPT REQUEST id." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (mult.isEmpty()) {
            out.add("0^SUCCESS" + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^SUCCESS" + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECAR AUDITGET (AUDITGET^SDECAR)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse arAuditGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030IEN^T00030ID^T00030DATE^T00030USERIEN^T00030USERNAME^T00030CLINIEN^T00030CLINNAME^T00030STOPIEN^T00030STOPNAME" + GS);
        if (arien.isEmpty() || store.treeData("SDEC", "409.85", arien) == 0) {
            out.add("-1^Invalid SDEC APPT REQUEST id." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sdi = "";
        while (!(sdi = store.treeOrder("SDEC", 1, "409.85", arien, "6", sdi)).isEmpty()) {
            if (!isNumeric(sdi) || Integer.parseInt(sdi) <= 0) {
                continue;
            }
            // file 409.8545 subfile: .01=DATE, 1=USER, 2=CLINIC, 3=STOP
            String date = store.treePiece("SDEC", 1, "409.8545", sdi, arien, "0");
            String userIen = store.treePiece("SDEC", 1, "409.8545", sdi, arien, "1");
            String userNam = "";
            if (!userIen.isEmpty()) {
                userNam = store.treePiece("VA", 1, "200", userIen, "0");
            }
            String clinIen = store.treePiece("SDEC", 1, "409.8545", sdi, arien, "2");
            String clinNam = "";
            if (!clinIen.isEmpty()) {
                clinNam = store.treePiece("SC", 1, clinIen, "0");
            }
            String stopIen = store.treePiece("SDEC", 1, "409.8545", sdi, arien, "3");
            String stopNam = "";
            if (!stopIen.isEmpty()) {
                stopNam = store.treePiece("DIC", 1, "40.7", stopIen, "0");
            }
            out.add(arien + "^" + sdi + "^" + date + "^" + userIen + "^" + userNam
                    + "^" + clinIen + "^" + clinNam + "^" + stopIen + "^" + stopNam + GS);
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECDEM MARITAL (MARITAL^SDECDEM)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse marital(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("T00030MIEN^T00030MNAME^T00030MABB^T00030MCODE" + GS);
        String mname = "";
        while (!(mname = store.treeOrder("DIC", 1, "11", "B", mname)).isEmpty()) {
            String mien = "";
            while (!(mien = store.treeOrder("DIC", 1, "11", "B", mname, mien)).isEmpty()) {
                String node = store.treeGet("DIC", "11", mien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                String abb = VistaGlobalStore.pieceOf(node, "^", 2);
                String code = VistaGlobalStore.pieceOf(node, "^", 3);
                out.add(mien + "^" + name + "^" + abb + "^" + code + GS);
            }
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECDEM RELIGION (RELIGION^SDECDEM)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse religion(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("T00030RIEN^T00030RNAME^T00030RABB^T00030RCLASS^T00030RCLASSN^T00030RCODE" + GS);
        String rname = "";
        while (!(rname = store.treeOrder("DIC", 1, "13", "B", rname)).isEmpty()) {
            String rien = "";
            while (!(rien = store.treeOrder("DIC", 1, "13", "B", rname, rien)).isEmpty()) {
                String node = store.treeGet("DIC", "13", rien, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                String abb = VistaGlobalStore.pieceOf(node, "^", 2);
                String cls = VistaGlobalStore.pieceOf(node, "^", 3);
                String code = VistaGlobalStore.pieceOf(node, "^", 4);
                // RCLASSN = external form of field 2 (classification name)
                String clsName = store.treePiece("DIC", 1, "13", rien, "2");
                out.add(rien + "^" + name + "^" + abb + "^" + cls + "^" + clsName + "^" + code + GS);
            }
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECDEM ZIPLINK (ZIPLINK^SDECDEM)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse ziplink(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String zip = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030CITYNAME^T00030CITY_ABB^T00030CITY_KEY^T00030COUNTYNAME^T00030COUNTY_IEN^T00030FIPS^T00030ZIP^T00030P_CITY_KEY^T00030STATENAME^T00030STATE_IEN^T00030UID" + GS);
        if (zip.isEmpty()) {
            out.add(FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // validate: 5 or 9 numeric digits
        String digits = zip.replace("-", "");
        if (digits.length() < 5 || digits.length() > 9 || !isNumeric(digits)) {
            out.add("-1^Zip code must be 5 or 9 numeric digits " + zip + "." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // POSTALB^XIPUTIL - iterate ^DIC(5,"C",zip) -> city entries
        String cityIen = "";
        boolean any = false;
        while (!(cityIen = store.treeOrder("DIC", 1, "5", "C", zip, cityIen)).isEmpty()) {
            String node = store.treeGet("DIC", "5", cityIen, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            any = true;
            String cityName = VistaGlobalStore.pieceOf(node, "^", 1);
            String cityAbb = VistaGlobalStore.pieceOf(node, "^", 2);
            String countyName = VistaGlobalStore.pieceOf(node, "^", 3);
            String countyIen = VistaGlobalStore.pieceOf(node, "^", 4);
            String fips = VistaGlobalStore.pieceOf(node, "^", 5);
            String postal = VistaGlobalStore.pieceOf(node, "^", 6);
            if (postal.isEmpty()) {
                postal = zip;
            }
            String prefCity = VistaGlobalStore.pieceOf(node, "^", 7);
            String stateIen = VistaGlobalStore.pieceOf(node, "^", 8);
            String stateName = "";
            if (!stateIen.isEmpty()) {
                String sn = store.treePiece("DIC", 1, "5", stateIen, "0");
                if (sn != null && !sn.isEmpty()) {
                    stateName = VistaGlobalStore.pieceOf(sn, "^", 1);
                }
            }
            String uid = VistaGlobalStore.pieceOf(node, "^", 9);
            out.add(cityName + "^" + cityAbb + "^" + cityIen + "^" + countyName + "^" + countyIen
                    + "^" + fips + "^" + postal + "^" + prefCity + "^" + stateName + "^" + stateIen
                    + "^" + uid + GS);
        }
        if (!any) {
            out.add("-1^Invalid zip code " + zip + "." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse disabil(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030DFN^T00100DISABILITIES^T00030SVCCONN^T00030SVCCONNP^T00030PRIMARY^T00030PRIMARY_NAME^T00030SECONDARY" + GS);
        if (dfn.isEmpty() || !store.exists("DPT", dfn)) {
            out.add("-1^Invalid patient ID." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String svcConn = store.piece("DPT", dfn, "0", 301);
        String svcConnP = store.piece("DPT", dfn, "0", 302);
        String primary = store.piece("DPT", dfn, "0", 361);
        out.add(dfn + "^^" + svcConn + "^" + svcConnP + "^" + primary + "^^" + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse reccnt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cnt = store.get("XTMP", "SDEC", "IDX");
        String val = "0";
        if (cnt != null && !cnt.isEmpty()) {
            val = VistaGlobalStore.pieceOf(cnt, "^", 1);
            if (val.isEmpty()) {
                val = "0";
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), val);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECRMG2 URGENCY (URGENCY^SDECRMG2)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse urgency(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("T00030IEN^T00030NAME^T00030SYNONYM" + GS);
        // ^ORD(101,"B",NAME,IEN) - iterate names starting with GMRCURGENCY
        String name = "GMRCURGENCY";
        while (!(name = store.treeOrder("ORD", 1, "101", "B", name)).isEmpty()) {
            if (!name.startsWith("GMRCURGENCY")) {
                break;
            }
            String ien = "";
            while (!(ien = store.treeOrder("ORD", 1, "101", "B", name, ien)).isEmpty()) {
                if (!isNumeric(ien)) {
                    continue;
                }
                String node = store.treeGet("ORD", "101", ien, "0");
                String pname = "";
                if (node != null && !node.isEmpty()) {
                    pname = VistaGlobalStore.pieceOf(node, "^", 1);
                }
                // synonyms from subfile 101.02 (node 2)
                StringBuilder syn = new StringBuilder();
                String sk = "";
                while (!(sk = store.treeOrder("ORD", 1, "101", ien, "2", sk)).isEmpty()) {
                    if (!isNumeric(sk) || Integer.parseInt(sk) <= 0) {
                        continue;
                    }
                    String synNode = store.treeGet("ORD", "101", ien, "2", sk, "0");
                    String synName = "";
                    if (synNode != null && !synNode.isEmpty()) {
                        synName = VistaGlobalStore.pieceOf(synNode, "^", 1);
                    }
                    if (syn.length() > 0) {
                        syn.append("|");
                    }
                    syn.append(synName);
                }
                out.add(ien + "^" + pname + "^" + syn + GS);
            }
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getrmgup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        if (user.isEmpty()) {
            user = req.duz();
        }
        String filter = store.get("XTV898951", user, "SDEC REQ MGR GRID FILTER");
        if (filter == null || filter.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1: NO USER PREFERENCE SET");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), filter);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECSTNG HELPLINK (HELPLINK^SDECSTNG)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse helplink(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("T00030ID^T00030TEXT^T00255URL" + GS);
        int ctr = 0;
        // SITE 1 = national, SITE 2 = local
        for (String site : new String[] { "1", "2" }) {
            String da = "";
            while (!(da = store.treeOrder("SDEC", 1, "409.98", site, "1", da)).isEmpty()) {
                if (!isNumeric(da) || Integer.parseInt(da) <= 0) {
                    continue;
                }
                String node = store.treeGet("SDEC", "409.98", site, "1", da, "0");
                if (node == null || node.isEmpty()) {
                    continue;
                }
                String text = VistaGlobalStore.pieceOf(node, "^", 1);
                String type = VistaGlobalStore.pieceOf(node, "^", 2);
                String addr = store.treeGet("SDEC", "409.98", site, "1", da, "1");
                if (addr == null) {
                    addr = "";
                }
                String prefix = switch (type) {
                    case "1" -> "http://";
                    case "2" -> "https://";
                    case "3" -> "mailto:";
                    default -> "";
                };
                ctr++;
                String url = prefix + addr;
                String subj = store.treeGet("SDEC", "409.98", site, "1", da, "2");
                if (subj != null && !subj.isEmpty()) {
                    url = url + "?subject=" + urlEncode(subj);
                }
                out.add(ctr + "^" + text + "^" + url + GS);
            }
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getfont(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        if (ent.isEmpty()) {
            ent = "DIV";
        }
        String fnt = store.get("XTV898951", ent, "SDEC DEFAULT FONT SIZE");
        if (fnt == null || fnt.isEmpty()) {
            fnt = "0";
        }
        List<String> out = new ArrayList<>();
        out.add("T00030RETURNCODE^T00050TEXT" + GS);
        out.add(fnt + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse putfont(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ent = req.arg(0);
        String val = req.arg(1);
        if (ent.isEmpty()) {
            ent = "DIV";
        }
        List<String> out = new ArrayList<>();
        out.add("T00030RETURNCODE^T00050TEXT" + GS);
        if (val.isEmpty()) {
            out.add("-1^Default font size not provided" + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("0^SUCCESS" + GS + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDECWL AUDITGET (AUDITGET^SDECWL)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse wlAuditGet(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wlien = req.arg(0);
        List<String> out = new ArrayList<>();
        out.add("T00030IEN^T00030ID^T00030DATE^T00030USERIEN^T00030USERNAME^T00030WLCINIEN^T00030WLCINNAME^T00030CLINIEN^T00030CLINNAME^T00030STOPIEN^T00030STOPNAME" + GS);
        if (wlien.isEmpty() || store.treeData("SDWL", "409.3", wlien) == 0) {
            out.add("-1^Invalid SD WAIT LIST id." + GS + FS);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String sdi = "";
        while (!(sdi = store.treeOrder("SDWL", 1, "409.3", wlien, "6", sdi)).isEmpty()) {
            if (!isNumeric(sdi) || Integer.parseInt(sdi) <= 0) {
                continue;
            }
            // file 409.345 subfile: .01=DATE, 1=USER, 2=WLCIN, 3=CLIN, 4=STOP
            String date = store.treePiece("SDWL", 1, "409.345", sdi, wlien, "0");
            String userIen = store.treePiece("SDWL", 1, "409.345", sdi, wlien, "1");
            String userNam = "";
            if (!userIen.isEmpty()) {
                userNam = store.treePiece("VA", 1, "200", userIen, "0");
            }
            String wlcinIen = store.treePiece("SDWL", 1, "409.345", sdi, wlien, "2");
            String wlcinNam = "";
            if (!wlcinIen.isEmpty()) {
                wlcinNam = store.treePiece("SC", 1, wlcinIen, "0");
            }
            String clinIen = store.treePiece("SDWL", 1, "409.345", sdi, wlien, "3");
            String clinNam = "";
            if (!clinIen.isEmpty()) {
                clinNam = store.treePiece("SC", 1, clinIen, "0");
            }
            String stopIen = store.treePiece("SDWL", 1, "409.345", sdi, wlien, "4");
            String stopNam = "";
            if (!stopIen.isEmpty()) {
                stopNam = store.treePiece("DIC", 1, "40.7", stopIen, "0");
            }
            out.add(wlien + "^" + sdi + "^" + date + "^" + userIen + "^" + userNam
                    + "^" + wlcinIen + "^" + wlcinNam + "^" + clinIen + "^" + clinNam
                    + "^" + stopIen + "^" + stopNam + GS);
        }
        int last = out.size() - 1;
        out.set(last, out.get(last) + FS);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse rgAddEdit(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String groupIen = req.arg(0);
        String groupName = req.arg(1);
        List<String> errors = new ArrayList<>();
        if (!groupIen.isEmpty() && !store.exists("SD409832", groupIen)) {
            errors.add("Invalid Clinic\\/Resource Group IEN.");
        }
        if (groupName.isEmpty()) {
            errors.add("Missing Clinic\\/Resource Group name.");
        }
        if (!errors.isEmpty()) {
            StringBuilder sb = new StringBuilder("{\"Error\":[");
            for (int i = 0; i < errors.size(); i++) {
                if (i > 0) {
                    sb.append(",");
                }
                sb.append("\"").append(errors.get(i)).append("\"");
            }
            sb.append("]}");
            List<String> out = new ArrayList<>();
            out.add(sb.toString());
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("{\"Success\":\"Resource group saved\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDES CHECKIN (CHECKIN^SDESCHECKIN)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse checkin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String checkinDt = req.arg(1);
        String provider = req.arg(2);
        List<String> errors = new ArrayList<>();
        // VALIDATEAPPT
        if (apptIen.isEmpty()) {
            errors.add("Invalid appointment ID");
        } else if (store.treeData("SDEC", "409.84", apptIen) == 0) {
            errors.add("Invalid appointment ID");
        }
        // VALIDATECHKINDT
        if (checkinDt.isEmpty()) {
            errors.add("Invalid Check In Date.");
        } else if (!isValidIsoDateTime(checkinDt)) {
            errors.add("Invalid Check In Date.");
        }
        // VALIDATEPROV
        if (!provider.isEmpty() && store.treeData("VA", "200", provider) == 0) {
            errors.add("Invalid provider ID");
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("{\"Checkin\":\"Checked in\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDES CHECKOUT (CHECKOUT^SDESCHECKOUT)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse checkout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String apptIen = req.arg(0);
        String chkoutDt = req.arg(1);
        List<String> errors = new ArrayList<>();
        // VALAPPTIEN^SDESVALUTIL
        if (apptIen.isEmpty()) {
            errors.add("Invalid appointment ID");
        } else if (!isNumeric(apptIen) || store.treeData("SDEC", "409.84", apptIen) == 0) {
            errors.add("Invalid appointment ID");
        }
        // VALCHKOUTDT - validate checkout date
        if (chkoutDt.isEmpty()) {
            errors.add("Invalid Check Out Date.");
        } else if (!isValidIsoDateTime(chkoutDt)) {
            errors.add("Invalid Check Out Date.");
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildCheckoutErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("{\"CheckOut\":[\"Checked Out.\"]}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDES DISPLAY CONTACT (DISPLAY^SDESCONTACTS)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse displayContact(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String reqType = req.arg(0);
        String reqIen = req.arg(1);
        List<String> errors = new ArrayList<>();
        // VALREQTYPE - valid types: R, A, RTC, C, P, V
        boolean validType = switch (reqType) {
            case "R", "A", "RTC", "C", "P", "V" -> true;
            default -> false;
        };
        if (reqType.isEmpty()) {
            errors.add("Missing contact request type.");
        } else if (!validType) {
            errors.add("Invalid contact request type.");
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildContactErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // VALREQIEN - validate request IEN against the appropriate file
        if (reqIen.isEmpty()) {
            errors.add("Missing contact request ID.");
        } else {
            String file = switch (reqType) {
                case "R" -> "403.5";   // RECALL REQUEST
                case "A" -> "409.85";  // APPT REQUEST
                case "RTC" -> "409.5"; // RTC REQUEST
                case "C" -> "123";     // CONSULT
                case "P" -> "409.85";  // PATIENT
                case "V" -> "409.85";  // VAOS
                default -> "";
            };
            if (!file.isEmpty() && !isNumeric(reqIen)) {
                errors.add("Invalid contact request ID.");
            } else if (!file.isEmpty() && store.treeData("SDEC", file, reqIen) == 0
                    && store.treeData("SD", file, reqIen) == 0
                    && store.treeData("GMR", file, reqIen) == 0) {
                errors.add("Invalid contact request ID.");
            }
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildContactErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // GETCONTIEN - find contact IEN in file 409.86 by request pointer (field 2.3)
        String contactIen = findContactIen(store, reqIen, reqType);
        if (contactIen.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add("{\"Contact\":[\"\"]}");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        // BLDCONTACT + DISPMULT -> build JSON
        String json = buildContactJson(store, contactIen);
        List<String> out = new ArrayList<>();
        out.add(json);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private String findContactIen(VistaGlobalStore store, String reqIen, String reqType) {
        // Iterate ^SDEC(409.86,"B",...) or scan entries; field 2.3 = request pointer
        String ien = "";
        while (!(ien = store.treeOrder("SDEC", 1, "409.86", ien)).isEmpty()) {
            if (!isNumeric(ien)) {
                continue;
            }
            String ptr = store.treePiece("SDEC", 1, "409.86", ien, "0");
            // field 2.3 is piece 23 of node 0
            String vptr = VistaGlobalStore.pieceOf(ptr, "^", 23);
            if (vptr.isEmpty()) {
                continue;
            }
            String ptrIen = VistaGlobalStore.pieceOf(vptr, ";", 1);
            if (ptrIen.equals(reqIen)) {
                return ien;
            }
        }
        return "";
    }

    private String buildContactJson(VistaGlobalStore store, String contactIen) {
        StringBuilder sb = new StringBuilder("{\"Contact\":{");
        String node = store.treeGet("SDEC", "409.86", contactIen, "0");
        String patient = "";
        String clinic = "";
        String prefDate = "";
        String reqType = "";
        String mainSeq = "";
        String reqPtr = "";
        if (node != null && !node.isEmpty()) {
            patient = VistaGlobalStore.pieceOf(node, "^", 1);
            clinic = VistaGlobalStore.pieceOf(node, "^", 2);
            prefDate = VistaGlobalStore.pieceOf(node, "^", 3);
            reqType = VistaGlobalStore.pieceOf(node, "^", 22);
            mainSeq = VistaGlobalStore.pieceOf(node, "^", 23);
            reqPtr = VistaGlobalStore.pieceOf(node, "^", 24);
        }
        sb.append("\"ID\":\"").append(contactIen).append("\",");
        sb.append("\"Patient\":\"").append(patient).append("\",");
        sb.append("\"Clinic\":\"").append(clinic).append("\",");
        sb.append("\"PreferredDate\":\"").append(prefDate).append("\",");
        sb.append("\"RequestType\":\"").append(reqType).append("\",");
        sb.append("\"MainSequence\":\"").append(mainSeq).append("\",");
        sb.append("\"RequestPointer\":\"").append(reqPtr).append("\"");
        sb.append("},\"ContactAttempts\":[");
        // iterate subfile 409.863 (node 1)
        String ci = "";
        boolean first = true;
        while (!(ci = store.treeOrder("SDEC", 1, "409.86", contactIen, "1", ci)).isEmpty()) {
            if (!isNumeric(ci) || Integer.parseInt(ci) <= 0) {
                continue;
            }
            String cnode = store.treeGet("SDEC", "409.86", contactIen, "1", ci, "0");
            if (cnode == null || cnode.isEmpty()) {
                continue;
            }
            String dt = VistaGlobalStore.pieceOf(cnode, "^", 1);
            String type = VistaGlobalStore.pieceOf(cnode, "^", 2);
            String comments = VistaGlobalStore.pieceOf(cnode, "^", 3);
            String leftMsg = VistaGlobalStore.pieceOf(cnode, "^", 4);
            String seq = VistaGlobalStore.pieceOf(cnode, "^", 5);
            String enteredBy = VistaGlobalStore.pieceOf(cnode, "^", 6);
            String dtEntered = VistaGlobalStore.pieceOf(cnode, "^", 7);
            if (!first) {
                sb.append(",");
            }
            first = false;
            sb.append("{\"DateTimeOfContact\":\"").append(dt).append("\",");
            sb.append("\"Type\":\"").append(type).append("\",");
            sb.append("\"Comments\":\"").append(comments).append("\",");
            sb.append("\"LeftMessage\":\"").append(leftMsg).append("\",");
            sb.append("\"Sequence\":\"").append(seq).append("\",");
            sb.append("\"EnteredByIEN\":\"").append(enteredBy).append("\",");
            sb.append("\"DateTimeEntered\":\"").append(dtEntered).append("\"}");
        }
        sb.append("]}");
        return sb.toString();
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDES DISPOSITION APPT REQ (DISPOSITION^SDES)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dispositionApptReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String arien = req.arg(0);
        String disp = req.arg(1);
        String dispBy = req.arg(2);
        String dispDt = req.arg(3);
        List<String> errors = new ArrayList<>();
        // ARIEN validation
        if (arien.isEmpty()) {
            errors.add("Missing Appointment Request ID.");
        } else if (!isNumeric(arien) || store.treeData("SDEC", "409.85", arien) == 0) {
            errors.add("Invalid Appointment Request ID.");
        }
        // DISP validation
        if (disp.isEmpty()) {
            errors.add("Missing Disposition.");
        } else {
            int dispNum = mapDisposition(disp);
            if (dispNum < 1 || dispNum > 12) {
                errors.add("Invalid Disposition.");
            }
        }
        // DISPBY validation
        if (!dispBy.isEmpty() && !isNumeric(dispBy)) {
            errors.add("Invalid Dispositioned By.");
        } else if (!dispBy.isEmpty() && store.treeData("VA", "200", dispBy) == 0) {
            errors.add("Invalid Dispositioned By.");
        }
        // DISPDT validation
        if (dispDt.isEmpty()) {
            errors.add("Missing Disposition Date.");
        } else if (!isValidIsoDateTime(dispDt)) {
            errors.add("Invalid Disposition Date.");
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildApptReqDispositionErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("{\"ApptReqDisposition\":[\"Success\"]}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private int mapDisposition(String disp) {
        if (isNumeric(disp)) {
            try {
                return Integer.parseInt(disp);
            } catch (NumberFormatException e) {
                return -1;
            }
        }
        return switch (disp) {
            case "DEATH" -> 1;
            case "REMOVED/NON-VA CARE" -> 2;
            case "REMOVED/SCHEDULED-ASSIGNED" -> 3;
            case "REMOVED/VA CONTRACT CARE" -> 4;
            case "REMOVED/NO LONGER NECESSARY" -> 5;
            case "ENTERED IN ERROR" -> 6;
            case "TRANSFERRED TO EWL" -> 7;
            case "CHANGED CLINIC" -> 8;
            case "MRTC PARENT CLOSED" -> 9;
            case "REMOVED/EXTERNAL APP" -> 10;
            case "FAILURE TO RESPOND" -> 11;
            case "VET SELF-CANCEL" -> 12;
            default -> -1;
        };
    }

    // ------------------------------------------------------------------
    // GRADUATED: SDES DISPOSITION RECALL REQ (DISPRECALL^SDES)
    // ------------------------------------------------------------------
    private VistaRpc.RpcResponse dispositionRecallReq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String recallIen = req.arg(0);
        String reason = req.arg(1);
        String comment = req.arg(2);
        List<String> errors = new ArrayList<>();
        // VALIDATE: RECALLIEN required + must exist in ^SD(403.5)
        if (recallIen.isEmpty()) {
            errors.add("Invalid Recall ID.");
        } else if (store.treeData("SD", "403.5", recallIen) == 0) {
            errors.add("Invalid Recall ID.");
        }
        // REASON optional; if provided must be a valid disposition
        if (!reason.isEmpty() && !isValidRecallReason(reason)) {
            errors.add("Invalid Recall Disposition.");
        }
        if (!errors.isEmpty()) {
            List<String> out = new ArrayList<>();
            out.add(buildErrorJson(errors));
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        List<String> out = new ArrayList<>();
        out.add("{\"Disposition\":\"Success\"}");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private boolean isValidRecallReason(String reason) {
        return switch (reason) {
            case "FAILURE TO RESPOND",
                 "MOVED",
                 "DECEASED",
                 "DOESN'T WANT VA SERVICES",
                 "RECEIVED CARE AT ANOTHER VA",
                 "OTHER",
                 "APPT SCHEDULED",
                 "VET SELF-CANCEL" -> true;
            default -> false;
        };
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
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

    private static boolean isValidIsoDateTime(String s) {
        // Accept ISO 8601 date or date-time (YYYY-MM-DD or YYYY-MM-DDTHH:MM:SS)
        if (s == null || s.length() < 10) {
            return false;
        }
        if (s.charAt(4) != '-' || s.charAt(7) != '-') {
            return false;
        }
        String yyyy = s.substring(0, 4);
        String mm = s.substring(5, 7);
        String dd = s.substring(8, 10);
        if (!isNumeric(yyyy) || !isNumeric(mm) || !isNumeric(dd)) {
            return false;
        }
        int m = Integer.parseInt(mm);
        int d = Integer.parseInt(dd);
        return m >= 1 && m <= 12 && d >= 1 && d <= 31;
    }

    private static String buildErrorJson(List<String> errors) {
        StringBuilder sb = new StringBuilder("{\"Error\":[");
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(errors.get(i)).append("\"");
        }
        sb.append("]}");
        return sb.toString();
    }

    private static String buildCheckoutErrorJson(List<String> errors) {
        StringBuilder sb = new StringBuilder("{\"CheckOut\":[\"\"],\"Error\":[");
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(errors.get(i)).append("\"");
        }
        sb.append("]}");
        return sb.toString();
    }

    private static String buildContactErrorJson(List<String> errors) {
        StringBuilder sb = new StringBuilder("{\"Contact\":[\"\"],\"Error\":[");
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(errors.get(i)).append("\"");
        }
        sb.append("]}");
        return sb.toString();
    }

    private static String buildApptReqDispositionErrorJson(List<String> errors) {
        StringBuilder sb = new StringBuilder("{\"ApptReqDisposition\":[\"\"],\"Error\":[");
        for (int i = 0; i < errors.size(); i++) {
            if (i > 0) {
                sb.append(",");
            }
            sb.append("\"").append(errors.get(i)).append("\"");
        }
        sb.append("]}");
        return sb.toString();
    }

    private static String urlEncode(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9')
                    || c == '-' || c == '_' || c == '.' || c == '~') {
                sb.append(c);
            } else if (c == ' ') {
                sb.append("%20");
            } else {
                sb.append('%').append(String.format("%02X", (int) c));
            }
        }
        return sb.toString();
    }
}
