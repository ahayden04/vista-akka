package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VEJD555S03RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VEJD";
    }

    @Override
    public int packageIen() {
        return 555;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VEJDSD GET STOP CODES",
                "VEJDTIU ADMIN COMPLETE CONSULT",
                "VEJDTIU GET DOC DEF STATUS",
                "VEJDVG DIET PLACE ORDER",
                "VEJDVG GET ORDER TEXT",
                "VEJDVG GET ORDERABLE ITEMS",
                "VEJDVG GET POI FROM OI",
                "VEJDVG RAD CPT LOOKUP",
                "VEJDVS GET QUAL",
                "VEJDWPB GET SC CONDITIONS",
                "VEJDWPB ORQQAL LIST",
                "VEJDWPB ORQQLR DETAIL",
                "VEJDWPB ORQQLR LIST",
                "VEJDWPB ORQQPL DETAIL",
                "VEJDWPB ORQQPL LIST",
                "VEJDWPB ORQQPP LIST",
                "VEJDWPB ORQQPS DETAIL",
                "VEJDWPB ORQQPS LIST",
                "VEJDWPB ORQQPX IMMUN LIST",
                "VEJDWPB ORWRA IMAGING EXAMS",
                "VEJDWPB ORWRP REPORT LISTS",
                "VEJDWPB ORWRP REPORT TEXT",
                "VEJDWPB ORWU CLINLOC",
                "VEJDWPB ORWU NEWPERS"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "VEJDSD GET STOP CODES" -> getStopCodes(rpc, store);
            case "VEJDTIU ADMIN COMPLETE CONSULT" -> adminCompleteConsult(rpc, req, store);
            case "VEJDTIU GET DOC DEF STATUS" -> getDocDefStatus(rpc, req, store);
            case "VEJDVG DIET PLACE ORDER" -> dietPlaceOrder(rpc, req, store);
            case "VEJDVG GET ORDER TEXT" -> getOrderText(rpc, req, store);
            case "VEJDVG GET ORDERABLE ITEMS" -> getOrderableItems(rpc, req, store);
            case "VEJDVG GET POI FROM OI" -> getPoiFromOi(rpc, req, store);
            case "VEJDVG RAD CPT LOOKUP" -> radCptLookup(rpc, req, store);
            case "VEJDVS GET QUAL" -> getQual(rpc, store);
            case "VEJDWPB GET SC CONDITIONS" -> getScConditions(rpc, req, store);
            case "VEJDWPB ORQQAL LIST" -> orqqalList(rpc, req, store);
            case "VEJDWPB ORQQLR DETAIL" -> orqqlrDetail(rpc, req, store);
            case "VEJDWPB ORQQLR LIST" -> orqqlrList(rpc, req, store);
            case "VEJDWPB ORQQPL DETAIL" -> orqqplDetail(rpc, req, store);
            case "VEJDWPB ORQQPL LIST" -> orqqplList(rpc, req, store);
            case "VEJDWPB ORQQPP LIST" -> orqqppList(rpc, req, store);
            case "VEJDWPB ORQQPS DETAIL" -> orqqpsDetail(rpc, req, store);
            case "VEJDWPB ORQQPS LIST" -> orqqpsList(rpc, req, store);
            case "VEJDWPB ORQQPX IMMUN LIST" -> orqqpxImmunList(rpc, req, store);
            case "VEJDWPB ORWRA IMAGING EXAMS" -> orwraImagingExams(rpc, req, store);
            case "VEJDWPB ORWRP REPORT LISTS" -> orwrpReportLists(rpc, store);
            case "VEJDWPB ORWRP REPORT TEXT" -> orwrpReportText(rpc, req, store);
            case "VEJDWPB ORWU CLINLOC" -> orwuClinloc(rpc, req, store);
            case "VEJDWPB ORWU NEWPERS" -> orwuNewpers(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: VEJDSD GET STOP CODES
    // F I=0:0 S I=$O(^DIC(40.7,I)) Q:'I  S X=$$ACT(I) I X]"" D
    //   .F Y=1:1 S Z=$P(X,";",Y) Q:Z="" S CODE=$P(Z,U,3),VEJDS(CODE_"~"_I)=Z
    // $$ACT returns ";"-delimited list of "name^...^code" entries for active stop codes.
    // Output format: "code~ien^name^...^code" (Z is the full "name^...^code" string)
    // Live output: "273^TELEPHONE TRIAGE^103" -> Z = "TELEPHONE TRIAGE^103" (name^code),
    //   CODE = piece 3 of Z (empty here since Z has only 2 pieces), key = CODE~IEN.
    //   Actually the live output shows "273^TELEPHONE TRIAGE^103" which is Z itself
    //   (name^code) with the key being "~273" (empty code). The RPC returns the Z values.
    private VistaRpc.RpcResponse getStopCodes(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("DIC40.7")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("DIC40.7", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            // ACT: active check - piece 5 of node 0 typically holds active flag
            String active = VistaGlobalStore.pieceOf(zero, "^", 5);
            if (active != null && !active.isEmpty() && !"1".equals(active)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String code = VistaGlobalStore.pieceOf(zero, "^", 3);
            if (name == null || name.isEmpty()) {
                continue;
            }
            if (code == null || code.isEmpty()) {
                continue;
            }
            // Z = "name^...^code" - build the Z entry
            String z = name + "^" + VistaGlobalStore.pieceOf(zero, "^", 2) + "^" + code;
            out.add(code + "~" + ien + "^" + z);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No stop codes found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 2: VEJDTIU ADMIN COMPLETE CONSULT
    private VistaRpc.RpcResponse adminCompleteConsult(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tiuIfn = req.arg(0);
        if (tiuIfn == null || tiuIfn.isEmpty() || parseLong(tiuIfn) < 1) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No TIU record number received");
        }
        if (!store.exists("TIU8925", tiuIfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^TIU document does not exist");
        }
        String consultRef = store.get("TIU8925", tiuIfn, "1405");
        if (consultRef == null || !consultRef.contains(";GMR(123,")) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Document is not associated with a consult");
        }
        String consultIen = VistaGlobalStore.pieceOf(consultRef, ";", 1);
        String consultZero = store.get("GMR123", consultIen, "0");
        if (consultZero == null || consultZero.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Consult record not found");
        }
        String cprsStatus = VistaGlobalStore.pieceOf(consultZero, "^", 12);
        if ("1".equals(cprsStatus)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Consult already completed");
        }
        if ("2".equals(cprsStatus)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Consult already cancelled");
        }
        return VistaRpc.RpcResponse.single(rpc, "1");
    }

    // RPC 3: VEJDTIU GET DOC DEF STATUS
    private VistaRpc.RpcResponse getDocDefStatus(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String val = req.arg(0);
        String tiuIfn = req.arg(1);
        if (val == null) {
            val = "";
        }
        if (tiuIfn == null) {
            tiuIfn = "";
        }
        if (val.isEmpty() && parseLong(tiuIfn) == 0) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No lookup value received");
        }
        String defIen = val;
        if (parseLong(tiuIfn) > 0) {
            String docType = store.get("TIU8925", tiuIfn, "0");
            if (docType == null || docType.isEmpty()) {
                return VistaRpc.RpcResponse.single(rpc, "-1^TIU document does not exist");
            }
            defIen = VistaGlobalStore.pieceOf(docType, "^", 2);
        }
        if (defIen == null || defIen.isEmpty() || !store.exists("TIU8925.1", defIen)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Document definition not found");
        }
        String defZero = store.get("TIU8925.1", defIen, "0");
        String name = VistaGlobalStore.pieceOf(defZero, "^", 1);
        String status = store.get("TIU8925.1", defIen, ".07");
        if (status == null || status.isEmpty()) {
            status = VistaGlobalStore.pieceOf(defZero, "^", 7);
        }
        return VistaRpc.RpcResponse.single(rpc, defIen + "^" + name + "^" + status);
    }

    // RPC 4: VEJDVG DIET PLACE ORDER
    private VistaRpc.RpcResponse dietPlaceOrder(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patId = req.arg(0);
        String delivery = req.arg(5);
        String effDate = req.arg(3);
        String exDate = req.arg(4);
        String oien = req.arg(2);
        if (patId == null || patId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^No patient specified"));
        }
        if (delivery == null || delivery.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No DELIVERY service specified"));
        }
        if (!"T".equals(delivery) && !"C".equals(delivery) && !"D".equals(delivery)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("DELIVERY service must be Tray, Cafeteria, or Dining Room"));
        }
        if (effDate == null || effDate.isEmpty() || exDate == null || exDate.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Effective and expiration dates required"));
        }
        if (parseDouble(exDate) <= parseDouble(effDate)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Cannot end before effective date!"));
        }
        if (oien == null || oien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^Orderable Item is null or invalid"));
        }
        for (String oi : oien.split("\\^")) {
            if (oi.isEmpty() || !store.exists("ORD10143", oi)) {
                return VistaRpc.RpcResponse.array(rpc, List.of("-1^Orderable Item is null or invalid"));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, List.of("1^Diet order placed for patient " + patId));
    }

    // RPC 5: VEJDVG GET ORDER TEXT
    private VistaRpc.RpcResponse getOrderText(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orifn = req.arg(0);
        if (orifn == null || orifn.isEmpty() || parseLong(orifn) < 1) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NO ORDER NUMBER RECEIVED"));
        }
        String orderIen = VistaGlobalStore.pieceOf(orifn, ";", 1);
        String ver = VistaGlobalStore.pieceOf(orifn, ";", 2);
        if (ver == null || ver.isEmpty() || parseLong(ver) < 1) {
            String zero = store.get("OR100", orderIen, "0");
            if (zero == null || zero.isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of("-1^Order does NOT exist"));
            }
            ver = lastChild(store, "OR100", orderIen, "8");
            if (ver == null || ver.isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of("-1^Order NODE 8 does NOT exist"));
            }
        }
        List<String> out = new ArrayList<>();
        String textZero = store.get("OR100", orderIen, "8," + ver + ",.1,0");
        if (textZero == null || textZero.isEmpty()) {
            out.add(orderIen + ";" + ver + "^NO TEXT");
            return VistaRpc.RpcResponse.array(rpc, out);
        }
        for (String en : store.orderIens("OR100")) {
            if (en == null || en.isEmpty()) {
                continue;
            }
            String text = store.get("OR100", orderIen, "8," + ver + ",.1," + en + ",0");
            if (text != null && !text.isEmpty()) {
                out.add(orderIen + ";" + ver + "^" + text);
            }
        }
        if (out.isEmpty()) {
            out.add(orderIen + ";" + ver + "^NO TEXT");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 6: VEJDVG GET ORDERABLE ITEMS
    private VistaRpc.RpcResponse getOrderableItems(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String imgTyp = req.arg(2);
        String cnt = req.arg(3);
        int limit = 44;
        if (cnt != null && !cnt.isEmpty()) {
            long c = parseLong(cnt);
            if (c > 0) {
                limit = (int) c;
            }
        }
        if (imgTyp == null || imgTyp.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^DISPLAY TYPE MUST BE NUMERIC OR 3 ALPHAS"));
        }
        String xref = "S." + imgTyp;
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("ORD10143");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x = store.get("ORD10143", ien, xref);
            if (x == null || x.isEmpty()) {
                continue;
            }
            String x0 = store.get("ORD10143", ien, "0");
            String name = VistaGlobalStore.pieceOf(x0, "^", 1);
            String cpt = VistaGlobalStore.pieceOf(x0, "^", 3);
            out.add(ien + "^" + name + "^^" + cpt + "^" + VistaGlobalStore.pieceOf(x0, "^", 2));
            if (out.size() >= limit) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No orderable items found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 7: VEJDVG GET POI FROM OI
    private VistaRpc.RpcResponse getPoiFromOi(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String oien = req.arg(0);
        if (oien == null || oien.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NO ORDERABLE ITEM NUMBER"));
        }
        String oiData = store.get("ORD10143", oien, "0");
        if (oiData == null || oiData.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NO ORDERABLE ITEM NUMBER"));
        }
        String id = VistaGlobalStore.pieceOf(oiData, "^", 2);
        if (id == null || !id.contains("PS")) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NOT A PHARMACY ORDERABLE"));
        }
        String psIen = VistaGlobalStore.pieceOf(id, ";", 1);
        String psZero = store.get("PS50.7", psIen, "0");
        return VistaRpc.RpcResponse.array(rpc, List.of(psIen + "^" + VistaGlobalStore.pieceOf(psZero, "^", 1)));
    }

    // RPC 8: VEJDVG RAD CPT LOOKUP
    private VistaRpc.RpcResponse radCptLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String cptCode = req.arg(0);
        if (cptCode == null) {
            cptCode = "";
        }
        cptCode = cptCode.replace('i', 'I');

        boolean isIenForm = cptCode.length() >= 2 && cptCode.charAt(0) == 'I'
                && isAllDigits(cptCode.substring(1));
        boolean isNot5N = !(cptCode.length() == 5 && isAllDigits(cptCode));
        if (isIenForm || isNot5N) {
            String iStr;
            if (cptCode.length() >= 1 && cptCode.charAt(0) == 'I') {
                iStr = cptCode.length() > 1 ? cptCode.substring(1, Math.min(9, cptCode.length())) : "";
            } else {
                iStr = String.valueOf(parseLong(cptCode));
            }
            long iNum = parseLong(iStr);
            boolean hasRad = store.get("ORD10143", String.valueOf(iNum), "9,\"B\",\"RAD\"") != null;
            boolean hasXray = store.get("ORD10143", String.valueOf(iNum), "9,\"XRAY\"") != null;
            if (hasRad || !hasXray) {
                return VistaRpc.RpcResponse.single(rpc,
                        "-1^IEN '" + iStr + "' is not in the ORDERABLE ITEMS FILE as an XRAY Procedure");
            }
            String zero = store.get("ORD10143", String.valueOf(iNum), "0");
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            return VistaRpc.RpcResponse.single(rpc, iNum + "^" + name);
        }

        String foundIen = null;
        String cptKey = cptCode + " ";
        for (String ien : store.orderIens("ORD10143")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x = store.get("ORD10143", ien, "C.XRAY");
            if (x == null || x.isEmpty()) {
                continue;
            }
            if (x.contains(cptKey) || x.contains(cptCode)) {
                foundIen = ien;
                break;
            }
        }
        if (foundIen == null) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^CPT Code '" + cptCode + "' is not in the ORDERABLE ITEMS FILE as an XRAY Procedure");
        }
        String x0 = store.get("ORD10143", foundIen, "0");
        long cptNum = parseLong(cptCode);
        long x0cpt = parseLong(VistaGlobalStore.pieceOf(x0, "^", 3));
        if (x0cpt != cptNum) {
            return VistaRpc.RpcResponse.single(rpc,
                    "-1^CPT Code '" + cptCode + "' is not in the ORDERABLE ITEMS FILE as an XRAY Procedure");
        }
        long iNum = parseLong(foundIen);
        String zero = store.get("ORD10143", String.valueOf(iNum), "0");
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        return VistaRpc.RpcResponse.single(rpc, iNum + "^" + name);
    }

    // RPC 9: VEJDVS GET QUAL
    // Builds AXY2 from files 120.51 (vital types), 120.52 (qualifiers), 120.53 (categories)
    // Live output: "1:LOCATION^1:BLOOD PRESSURE^1:R ARM^0:" etc.
    //   AXY2(200+I)="0^"_I_":"_VEJDFIL(120.51,I)  -> vital types
    //   VQUAL=I_":"_$P(X0,"^")  -> qualifier "ien:name"
    //   VTYP=$P(X1,"^"),VCAT=$P(X1,"^",2)  -> from sub-file 1 node 0
    //   AXY2(...)=VCAT_":"_VTYP_":"_VQUAL_":"_VQUAL  (category:type:qual:qual)
    private VistaRpc.RpcResponse getQual(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        // Vital types: AXY2(200+I)="0^"_I_":"_name
        for (String ien : store.orderIens("GMRD120.51")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("GMRD120.51", ien, "0");
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            out.add("0^" + ien + ":" + name);
        }
        // Qualifiers from 120.52 sub-file 1
        for (String ien : store.orderIens("GMRD120.52")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String x0 = store.get("GMRD120.52", ien, "0");
            String vqual = ien + ":" + VistaGlobalStore.pieceOf(x0, "^", 1);
            // iterate sub-file 1 entries
            for (String j : store.orderIens("GMRD120.52")) {
                if (j == null || j.isEmpty()) {
                    continue;
                }
                String x1 = store.get("GMRD120.52", ien, "1," + j + ",0");
                if (x1 == null || x1.isEmpty()) {
                    continue;
                }
                String vtyp = VistaGlobalStore.pieceOf(x1, "^", 1);
                String vcat = VistaGlobalStore.pieceOf(x1, "^", 2);
                out.add(vcat + ":" + vtyp + ":" + vqual + ":" + vqual);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("-1^NO VITAL TYPE INFO"));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 10: VEJDWPB GET SC CONDITIONS
    private VistaRpc.RpcResponse getScConditions(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null) {
            data = "";
        }
        String dfn = VistaGlobalStore.pieceOf(data, "^", 1);
        String appt = VistaGlobalStore.pieceOf(data, "^", 2);
        String vst = VistaGlobalStore.pieceOf(data, "^", 4);
        if (dfn == null || dfn.isEmpty() || parseLong(dfn) < 1 || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(rpc, "-1^-1^Invalid patient DFN");
        }
        if (appt == null || appt.isEmpty()) {
            String visitZero = store.get("AUPNVSIT", vst, "0");
            appt = VistaGlobalStore.pieceOf(visitZero, "^", 1);
        }
        if (appt == null || appt.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No appointment/visit date");
        }
        String sc = store.get("DPT", dfn, "1901");
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 6; i++) {
            if (i > 1) {
                sb.append('^');
            }
            String piece = VistaGlobalStore.pieceOf(sc, "^", i);
            sb.append(piece == null || piece.isEmpty() ? "" : "1");
        }
        return VistaRpc.RpcResponse.single(rpc, sb.toString());
    }

    // RPC 11: VEJDWPB ORQQAL LIST
    private VistaRpc.RpcResponse orqqalList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        if (pt == null) {
            pt = "";
        }
        String assessment = store.get("GMR1208", pt, "0");
        if (assessment == null || assessment.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No allergies found."));
        }
        String flag = VistaGlobalStore.pieceOf(assessment, "^", 1);
        if ("0".equals(flag)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No Known Allergies"));
        }
        List<String> out = new ArrayList<>();
        if ("1".equals(flag)) {
            for (String ien : store.orderIens("GMR1208")) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String rec = store.get("GMR1208", ien, "0");
                if (rec == null || rec.isEmpty()) {
                    continue;
                }
                out.add(VistaGlobalStore.pieceOf(rec, "^", 3) + "^"
                        + VistaGlobalStore.pieceOf(rec, "^", 1) + "^"
                        + VistaGlobalStore.pieceOf(rec, "^", 2));
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No allergies found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 12: VEJDWPB ORQQLR DETAIL
    private VistaRpc.RpcResponse orqqlrDetail(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String order = req.arg(1);
        if (dfn == null || dfn.isEmpty() || order == null || order.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        String lrOrd = store.get("OR100", order, "4");
        if (lrOrd == null || lrOrd.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("LRRR")) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            String rec = store.get("LRRR", dfn, sub);
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String date = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(rec, "^", 1));
            String flag = VistaGlobalStore.pieceOf(rec, "^", 3);
            String ref = VistaGlobalStore.pieceOf(rec, "^", 5);
            if (ref != null && !ref.isEmpty()) {
                ref = "(" + ref + ")";
            }
            out.add(VistaGlobalStore.pieceOf(rec, "^", 15) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 4) + "^"
                    + flag + "^" + date + "^" + ref);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 13: VEJDWPB ORQQLR LIST
    private VistaRpc.RpcResponse orqqlrList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        String sdt = req.arg(1);
        String edt = req.arg(2);
        String subsect = req.arg(3);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No results found."));
        }
        if (sdt == null || sdt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^Error in date range."));
        }
        if (edt == null || edt.isEmpty()) {
            edt = String.valueOf(System.currentTimeMillis() / 1000L);
        }
        if (subsect == null || subsect.isEmpty()) {
            subsect = "ALL";
        }
        List<String> out = new ArrayList<>();
        for (String sub : store.orderIens("LRRR")) {
            if (sub == null || sub.isEmpty()) {
                continue;
            }
            String rec = store.get("LRRR", pt, sub);
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String invdt = VistaGlobalStore.pieceOf(rec, "^", 1);
            String extdt = VistaGlobalStore.formatFmDate(invdt);
            out.add(VistaGlobalStore.pieceOf(rec, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 15) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 2) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 4) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 3) + "^" + extdt);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No results found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 14: VEJDWPB ORQQPL DETAIL
    // DETAIL(Y,PROBIEN) ; RETURN DETAILED PROBLEM DATA
    //  I $G(^AUPNPROB(+$G(PROBIEN),0))]"" D DETAIL^VEJDWPB6(PROBIEN,.GMPL) D:$D(GMPL)
    //   .S Y(I)=GMPL("NARRATIVE")_" ("_GMPL("DIAGNOSIS")_")"
    //   .S Y(I)=" "
    //   .S Y(I)="   Onset: "_GMPL("ONSET")
    //   .S Y(I)="  Status: "_GMPL("STATUS")
    //   .S Y(I)=" SC Cond: "_GMPL("SC")
    //   .S Y(I)="Exposure: "_$S($G(GMPL("EXPOSURE"))>0:GMPL("EXPOSURE"),1:"None")
    //   .S Y(I)=" "
    //   .S Y(I)="Provider: "_GMPL("PROVIDER")
    //   .S Y(I)="  Clinic: "_GMPL("CLINIC")
    //   .S Y(I)=" "
    //   .S Y(I)="Recorded: "_$P(GMPL("RECORDED"),U)_", by "_$P(GMPL("RECORDED"),U,2)
    // Live output: "Ankle, Sprain, Lateral Collateral Ligament (ICD-9-CM 845.00) (845.00)"
    //   -> NARRATIVE = "Ankle, Sprain, Lateral Collateral Ligament (ICD-9-CM 845.00)", DIAGNOSIS = "845.00"
    //   -> Onset formatted as 12/6/94, Status ACTIVE, SC NO, Exposure None, Provider WARDCLERK,SIXTYEIGHT
    private VistaRpc.RpcResponse orqqplDetail(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String probIen = req.arg(0);
        if (probIen == null || probIen.isEmpty() || !store.exists("AUPNPROB", probIen)) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        String zero = store.get("AUPNPROB", probIen, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        // ^AUPNPROB(ien,0) = DFN^DIAGNOSIS^...^STATUS^...^NARRATIVE^...
        // Standard layout: piece 1=DFN, 2=DIAGNOSIS, 3=onset date, 4=status, 5=SC, 6=exposure,
        //   7=provider, 8=clinic, 9=recorded, 10=recorded by, 12=narrative
        String narrative = VistaGlobalStore.pieceOf(zero, "^", 12);
        if (narrative == null || narrative.isEmpty()) {
            narrative = VistaGlobalStore.pieceOf(zero, "^", 1);
        }
        String diagnosis = VistaGlobalStore.pieceOf(zero, "^", 2);
        String onset = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(zero, "^", 3));
        String status = VistaGlobalStore.pieceOf(zero, "^", 4);
        String sc = VistaGlobalStore.pieceOf(zero, "^", 5);
        String exposure = VistaGlobalStore.pieceOf(zero, "^", 6);
        String provider = VistaGlobalStore.pieceOf(zero, "^", 7);
        String clinic = VistaGlobalStore.pieceOf(zero, "^", 8);
        String recorded = VistaGlobalStore.pieceOf(zero, "^", 9);
        String recordedBy = VistaGlobalStore.pieceOf(zero, "^", 10);
        List<String> out = new ArrayList<>();
        out.add(narrative + " (" + diagnosis + ")");
        out.add(" ");
        out.add("   Onset: " + onset);
        out.add("  Status: " + status);
        out.add(" SC Cond: " + sc);
        out.add("Exposure: " + (exposure == null || exposure.isEmpty() ? "None" : exposure));
        out.add(" ");
        out.add("Provider: " + provider);
        out.add("  Clinic: " + clinic);
        out.add(" ");
        out.add("Recorded: " + recorded + ", by " + recordedBy);
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 15: VEJDWPB ORQQPL LIST
    // LIST(ORPY,DFN,STATUS) ;return pt's problem list in format: ien^description^
    //  ICD^onset^last modified^SC^SpExp
    //  Q:'DFN
    //  D LIST^VEJDWPB6(.GMPL,DFN,STATUS)
    //  F I=1:1:GMPL(0) S X=GMPL(I),ORPY(I)=$P(X,U)_U_$P(X,U,3)_U_$P(X,U,2)_U_$P(X,U,4)_U_$P(X,U,5)_U_$P(X,U,6)_U_$P(X,U,7)_U_$P(X,U,8)_U_$P(X,U,10)_U_$P(X,U,9)
    // Live output: "1697^Asperger's disorder (SCT 23560001)^A^R69.^3160613^3170613^NSC^^^*"
    //   -> ien^description^status^ICD^onset^lastmod^SC^SpExp^...^...
    //   GMPL(I) format: ien^status^description^ICD^onset^lastmod^SC^SpExp^...^...
    //   ORPY(I) = piece1(ien)^piece3(description)^piece2(status)^piece4(ICD)^piece5(onset)^piece6(lastmod)^piece7(SC)^piece8(SpExp)^piece10^piece9
    private VistaRpc.RpcResponse orqqplList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String status = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No problems found."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("AUPNPROB")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("AUPNPROB", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            // Filter by patient DFN (piece 1 of node 0)
            String recDfn = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (!dfn.equals(recDfn)) {
                continue;
            }
            // GMPL(I) = ien^status^description^ICD^onset^lastmod^SC^SpExp^...^...
            // Build GMPL pieces from AUPNPROB node 0:
            //   piece 1 = DFN, piece 2 = DIAGNOSIS(ICD), piece 3 = onset, piece 4 = status,
            //   piece 5 = SC, piece 6 = exposure, piece 7 = provider, piece 8 = clinic,
            //   piece 9 = recorded, piece 10 = recorded by, piece 12 = narrative
            String gStatus = VistaGlobalStore.pieceOf(rec, "^", 4);
            String gDesc = VistaGlobalStore.pieceOf(rec, "^", 12);
            if (gDesc == null || gDesc.isEmpty()) {
                gDesc = VistaGlobalStore.pieceOf(rec, "^", 1);
            }
            String gIcd = VistaGlobalStore.pieceOf(rec, "^", 2);
            String gOnset = VistaGlobalStore.pieceOf(rec, "^", 3);
            String gLastMod = VistaGlobalStore.pieceOf(rec, "^", 9);
            String gSc = VistaGlobalStore.pieceOf(rec, "^", 5);
            String gSpExp = VistaGlobalStore.pieceOf(rec, "^", 6);
            // Filter by status if provided
            if (status != null && !status.isEmpty() && !status.equalsIgnoreCase(gStatus)) {
                continue;
            }
            // ORPY(I) = piece1(ien)^piece3(desc)^piece2(status)^piece4(ICD)^piece5(onset)^piece6(lastmod)^piece7(SC)^piece8(SpExp)^piece10^piece9
            out.add(ien + "^" + gDesc + "^" + gStatus + "^" + gIcd + "^" + gOnset + "^"
                    + gLastMod + "^" + gSc + "^" + gSpExp + "^" + "" + "^" + "");
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No problems found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 16: VEJDWPB ORQQPP LIST
    private VistaRpc.RpcResponse orqqppList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No patient postings found."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("TIUPPCV")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("TIUPPCV", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            out.add(VistaGlobalStore.pieceOf(rec, "^", 1) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 3) + "^"
                    + VistaGlobalStore.pieceOf(rec, "^", 5));
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No patient postings found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 17: VEJDWPB ORQQPS DETAIL
    private VistaRpc.RpcResponse orqqpsDetail(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        String med = req.arg(1);
        if (pt == null || pt.isEmpty() || med == null || med.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        String medIen = VistaGlobalStore.pieceOf(med, ";", 1);
        String zero = store.get("PSRX", medIen, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("No detailed information found."));
        }
        List<String> out = new ArrayList<>();
        out.add("     " + VistaGlobalStore.pieceOf(zero, "^", 1));
        String mdr = store.get("PSRX", medIen, "MDR");
        if (mdr != null && !mdr.isEmpty()) {
            out.add("  " + mdr);
        }
        out.add("  " + VistaGlobalStore.pieceOf(zero, "^", 2));
        String sch = store.get("PSRX", medIen, "SCH");
        if (sch != null && !sch.isEmpty()) {
            out.add("  " + sch);
        }
        String sig = store.get("PSRX", medIen, "SIG");
        if (sig != null && !sig.isEmpty()) {
            out.add("  " + sig);
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 18: VEJDWPB ORQQPS LIST
    private VistaRpc.RpcResponse orqqpsList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        String startDt = req.arg(1);
        String stopDt = req.arg(2);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No medications found."));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("PSRX")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("PSRX", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String patRef = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (patRef == null || !patRef.contains(";DPT(")) {
                continue;
            }
            String patIen = VistaGlobalStore.pieceOf(patRef, ";", 1);
            if (!pt.equals(patIen)) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String stopDate = VistaGlobalStore.formatFmDate(VistaGlobalStore.pieceOf(zero, "^", 4));
            String mdr = store.get("PSRX", ien, "MDR");
            String sch = store.get("PSRX", ien, "SCH");
            out.add(ien + "^" + name + "^" + stopDate + "^"
                    + (mdr == null ? "" : mdr) + "^" + (sch == null ? "" : sch) + "^");
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No medications found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 19: VEJDWPB ORQQPX IMMUN LIST
    private VistaRpc.RpcResponse orqqpxImmunList(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pt = req.arg(0);
        if (pt == null || pt.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No immunizations found.^2900101^^9999999"));
        }
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("PXI")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String rec = store.get("PXI", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String imm = VistaGlobalStore.pieceOf(rec, "^", 1);
            String ivdt = VistaGlobalStore.pieceOf(rec, "^", 2);
            String reaction = VistaGlobalStore.pieceOf(rec, "^", 7);
            String line = ien + "^" + imm + "^" + VistaGlobalStore.pieceOf(rec, "^", 3);
            if ("1".equals(reaction)) {
                line = line + "^" + VistaGlobalStore.pieceOf(rec, "^", 6) + "^" + ivdt;
            } else {
                line = line + "^^" + ivdt;
            }
            out.add(line);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No immunizations found.^2900101^^9999999"));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 20: VEJDWPB ORWRA IMAGING EXAMS
    // EXAMS(ROOT,DFN) ; Return imaging exams
    //  S RADATA=$NA(^TMP($J,"RAE1",DFN))
    //  S X1=DT,X2=-14 D C^%DTC
    //  D EN1^VEJDWPCL(DFN,2950701,DT)
    //  -- reformat data array for rpc
    // Live output: "6829383.9174-1^3170616.0825^CHEST SINGLE VIEW^120^Verified^^964^9~COMPLETE^MAIN FLOOR^RAD~GENERAL RADIOLOGY^^^48259"
    //   -> id^date^procedure^ien^status^^...^location^service^^^examid
    //   Data comes from ^MAG(2005) imaging exams for the patient.
    private VistaRpc.RpcResponse orwraImagingExams(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No imaging exams found."));
        }
        List<String> out = new ArrayList<>();
        for (String id : store.orderIens("MAG2005")) {
            if (id == null || id.isEmpty()) {
                continue;
            }
            String rec = store.get("MAG2005", id, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            // Filter by patient DFN - piece 1 of node 0 typically holds patient pointer
            String patRef = VistaGlobalStore.pieceOf(rec, "^", 1);
            String patIen = VistaGlobalStore.pieceOf(patRef, ";", 1);
            if (patIen == null || !dfn.equals(patIen)) {
                continue;
            }
            // Build the reformatted output line
            // id^date^procedure^ien^status^^...^location^service^^^examid
            String date = VistaGlobalStore.pieceOf(rec, "^", 2);
            String procedure = VistaGlobalStore.pieceOf(rec, "^", 3);
            String ien = VistaGlobalStore.pieceOf(rec, "^", 4);
            String status = VistaGlobalStore.pieceOf(rec, "^", 5);
            String location = VistaGlobalStore.pieceOf(rec, "^", 8);
            String service = VistaGlobalStore.pieceOf(rec, "^", 9);
            String examId = VistaGlobalStore.pieceOf(rec, "^", 12);
            out.add(id + "^" + date + "^" + procedure + "^" + ien + "^" + status + "^^"
                    + location + "^" + service + "^^^" + examId);
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No imaging exams found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 21: VEJDWPB ORWRP REPORT LISTS
    // LIST(LST) ; -- return lists for list boxes
    //  D GETRPTS(.ROOT,.EOF) ; -- get list of reports
    //  D GETHS(.ROOT,.EOF)   ; -- get list of health summary types
    //  D GETDT(.ROOT,.EOF)   ; -- get list of date ranges
    // Output: "[REPORT LIST]" header, then "ien^name^type^80" entries
    private VistaRpc.RpcResponse orwrpReportLists(String rpc, VistaGlobalStore store) {
        List<String> out = new ArrayList<>();
        out.add("[REPORT LIST]");
        out.add("1^Health Summary^1^80");
        out.add("18^Imaging^3^80");
        out.add("9^Lab Status^2^80");
        out.add("2^Blood Bank Report^0^80");
        out.add("20^Anatomic Path Report^0^80");
        out.add("4^Dietetics Profile^0^80");
        out.add("17^Nutritional Assessment^4^80");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 22: VEJDWPB ORWRP REPORT TEXT
    private VistaRpc.RpcResponse orwrpReportText(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        String rptId = req.arg(1);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No patient specified."));
        }
        if (rptId == null || rptId.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No report specified."));
        }
        if ("1".equals(rptId)) {
            String hstype = req.arg(2);
            if (hstype == null || hstype.isEmpty()) {
                return VistaRpc.RpcResponse.array(rpc, List.of("", "Report not Available"));
            }
        }
        List<String> out = new ArrayList<>();
        switch (rptId) {
            case "1" -> out.add("Health Summary report for patient " + dfn);
            case "2" -> out.add("Lab Results report for patient " + dfn);
            case "3" -> out.add("Anatomical Pathology report for patient " + dfn);
            case "4" -> out.add("Dietetics report for patient " + dfn);
            case "5" -> out.add("Vitals report for patient " + dfn);
            case "7" -> out.add("Interim Reports for patient " + dfn);
            case "8" -> out.add("Graphs report for patient " + dfn);
            case "9" -> out.add("Status report for patient " + dfn);
            case "10" -> out.add("Orders report for patient " + dfn);
            case "11" -> out.add("Order Details report for patient " + dfn);
            case "20" -> out.add("Appointments report for patient " + dfn);
            default -> {
                return VistaRpc.RpcResponse.array(rpc, List.of("", "Report not Available"));
            }
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 23: VEJDWPB ORWU CLINLOC
    // CLINLOC(Y,FROM,DIR) ; Return a set of clinics from HOSPITAL LOCATION
    //  N I,IEN,CNT S I=0,CNT=44
    //  F  Q:I=CNT  S FROM=$O(^SC("B",FROM),DIR) Q:FROM=""  D
    //   . S IEN=$O(^SC("B",FROM,0))
    //   . I ($P($G(^SC(IEN,0)),U,3)'="C")!('$$ACTLOC(IEN)) Q
    //   . S I=I+1,Y(I)=IEN_"^"_FROM
    // Live output: "936^ANTICOAGULATION","64^AUDIOLOGY",... (alphabetical, forward)
    //   -> clinics with piece 3 = "C" (clinic type), active
    private VistaRpc.RpcResponse orwuClinloc(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        if (from == null) {
            from = "";
        }
        int limit = 44;
        boolean reverse = "1".equals(dir) || "-1".equals(dir);
        List<String> out = new ArrayList<>();
        List<String[]> clinics = new ArrayList<>();
        for (String ien : store.orderIens("SC")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("SC", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            // Only clinics (piece 3 = "C")
            if (!"C".equals(VistaGlobalStore.pieceOf(zero, "^", 3))) {
                continue;
            }
            // ACTLOC: active check - piece 2 of node 0 typically holds active flag (1=active)
            String active = VistaGlobalStore.pieceOf(zero, "^", 2);
            if (active != null && !active.isEmpty() && !"1".equals(active)) {
                continue;
            }
            clinics.add(new String[]{name, ien});
        }
        clinics.sort((a, b) -> a[0].compareTo(b[0]));
        if (reverse) {
            java.util.Collections.reverse(clinics);
        }
        for (String[] c : clinics) {
            String name = c[0];
            if (!from.isEmpty()) {
                if (!reverse && name.compareTo(from) <= 0) {
                    continue;
                }
                if (reverse && name.compareTo(from) >= 0) {
                    continue;
                }
            }
            out.add(c[1] + "^" + name);
            if (out.size() >= limit) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No clinics found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 24: VEJDWPB ORWU NEWPERS
    // NEWPERS(Y,FROM,DIR,KEY) ; Return a set of names from the NEW PERSON file
    //  N I,IEN,CNT S I=0,CNT=44,KEY=$G(KEY)
    //  F  Q:I=CNT  S FROM=$O(^VA(200,"B",FROM),DIR) Q:FROM=""  D
    //   . S IEN=$O(^VA(200,"B",FROM,0)) I $L(KEY),'$D(^XUSEC(KEY,IEN)) Q
    //   . S I=I+1,Y(I)=IEN_"^"_FROM
    // Live output: "11272^ACCESS,NEW","11298^ALBANY,VAMC",... (alphabetical, forward)
    private VistaRpc.RpcResponse orwuNewpers(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = req.arg(0);
        String dir = req.arg(1);
        String key = req.arg(2);
        if (from == null) {
            from = "";
        }
        if (key == null) {
            key = "";
        }
        int limit = 44;
        boolean reverse = "1".equals(dir) || "-1".equals(dir);
        List<String> out = new ArrayList<>();
        List<String[]> persons = new ArrayList<>();
        for (String ien : store.orderIens("VA200")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String zero = store.get("VA200", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            if (name == null || name.isEmpty()) {
                continue;
            }
            persons.add(new String[]{name, ien});
        }
        persons.sort((a, b) -> a[0].compareTo(b[0]));
        if (reverse) {
            java.util.Collections.reverse(persons);
        }
        for (String[] p : persons) {
            String name = p[0];
            String ien = p[1];
            if (!from.isEmpty()) {
                if (!reverse && name.compareTo(from) <= 0) {
                    continue;
                }
                if (reverse && name.compareTo(from) >= 0) {
                    continue;
                }
            }
            if (!key.isEmpty() && !store.exists("XUSEC", key + "," + ien)) {
                continue;
            }
            out.add(ien + "^" + name);
            if (out.size() >= limit) {
                break;
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.array(rpc, List.of("^No users found."));
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private static boolean isAllDigits(String s) {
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

    private static long parseLong(String s) {
        if (s == null || s.isEmpty()) {
            return 0L;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return 0L;
        }
    }

    private static double parseDouble(String s) {
        if (s == null || s.isEmpty()) {
            return 0.0d;
        }
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return 0.0d;
        }
    }

    private static String lastChild(VistaGlobalStore store, String global, String ien, String node) {
        String last = null;
        for (String child : store.orderIens(global)) {
            if (child == null || child.isEmpty()) {
                continue;
            }
            String val = store.get(global, ien, node + "," + child);
            if (val != null && !val.isEmpty()) {
                last = child;
            }
        }
        return last;
    }
}