package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class MAG530S08RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "MAG";
    }

    @Override
    public int packageIen() {
        return 530;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
            "MAGJ STUDY_DATA",
            "MAGJ USER DATA",
            "MAGJ USER2",
            "MAGJ VIX LOG REMOTE IMG ACCESS",
            "MAGN ANNOT GET IMAGE ANNOT",
            "MAGN ANNOT GET PSTATE",
            "MAGN ANNOT GET STUDY",
            "MAGN CPRS IMAGE LIST",
            "MAGN IMAGE EXIST BY CONTEXT",
            "MAGN PARAM GET LIST",
            "MAGN PARAM GET VALUE",
            "MAGN PATIENT HAS PHOTO",
            "MAGN PATIENT IMAGE LIST",
            "MAGN PRECACHE BY CPT",
            "MAGOLUR",
            "MAGPUT",
            "MAGQ ISN",
            "MAGQ JPUD",
            "MAGQ VCUD",
            "MAGQ VOK",
            "MAGQBP ALL SHARES",
            "MAGQBP GETVAL",
            "MAGTP GET CPRS REPORT",
            "MAGTP GET NOTE"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "MAGJ STUDY_DATA" -> studyData(req, store);
            case "MAGJ USER DATA" -> userData(req, store);
            case "MAGJ USER2" -> user2(req, store);
            case "MAGJ VIX LOG REMOTE IMG ACCESS" -> logRia(req, store);
            case "MAGN ANNOT GET IMAGE ANNOT" -> annotImage(req, store);
            case "MAGN ANNOT GET PSTATE" -> annotPstate(req, store);
            case "MAGN ANNOT GET STUDY" -> annotStudy(req, store);
            case "MAGN CPRS IMAGE LIST" -> cprsImageList(req, store);
            case "MAGN IMAGE EXIST BY CONTEXT" -> imageExistByContext(req, store);
            case "MAGN PARAM GET LIST" -> paramGetList(req, store);
            case "MAGN PARAM GET VALUE" -> paramGetValue(req, store);
            case "MAGN PATIENT HAS PHOTO" -> patientHasPhoto(req, store);
            case "MAGN PATIENT IMAGE LIST" -> patientImageList(req, store);
            case "MAGN PRECACHE BY CPT" -> precacheByCpt(req, store);
            case "MAGOLUR" -> magolur(req, store);
            case "MAGPUT" -> magput(req, store);
            case "MAGQ ISN" -> magqIsn(req, store);
            case "MAGQ JPUD" -> magqJpud(req, store);
            case "MAGQ VCUD" -> magqVcud(req, store);
            case "MAGQ VOK" -> magqVok(req, store);
            case "MAGQBP ALL SHARES" -> allShares(req, store);
            case "MAGQBP GETVAL" -> getVal(req, store);
            case "MAGTP GET CPRS REPORT" -> getCprsReport(req, store);
            case "MAGTP GET NOTE" -> getNote(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse studyData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        int txid = parseIntSafe(VistaGlobalStore.pieceOf(params, "^", 1));
        if (txid < 1 || txid > 4) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^4~RPCINZ^MAGJEX3, Undefined local variable: CT,150373850,-%YDB-E-LVUNDEF");
        }
        String rarpt = VistaGlobalStore.pieceOf(params, "^", 5);
        String magien = VistaGlobalStore.pieceOf(params, "^", 6);
        int psdetail = parseIntSafe(VistaGlobalStore.pieceOf(params, "^", 7));
        List<String> out = new ArrayList<>();
        out.add("1^0");
        if (txid == 4) {
            String data = req.arg(1);
            if (data == null || data.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0~DATA required for TXID=4"));
            }
            out.set(0, "1^1");
            out.add(data);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        if (rarpt.isEmpty() && magien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0~RARPT or MAGIEN required"));
        }
        if (psdetail == 1) {
            out.add("PSDETAIL^1");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse userData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        int txid = parseIntSafe(VistaGlobalStore.pieceOf(params, "^", 1));
        int sysupdat = parseIntSafe(VistaGlobalStore.pieceOf(params, "^", 2));
        String txduz = VistaGlobalStore.pieceOf(params, "^", 3);
        int txdiv = parseIntSafe(VistaGlobalStore.pieceOf(params, "^", 4));
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^4~DUZ Undefined, Null or Zero|"));
        }
        if (txid < 1 || txid > 4) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^0~Invalid transaction (TX=" + txid + ") requested by MAGJ USER DATA rpc call."));
        }
        if (sysupdat == 1 && !txduz.isEmpty() && !txduz.equals(duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Cannot update another user's data"));
        }
        if (txdiv > 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Cannot update another division's data"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^" + txid);
        String pref = store.get("MAG2005", duz, "PREF");
        if (pref != null && !pref.isEmpty()) {
            out.add(pref);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse user2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String duz = req.duz();
        if (duz == null || duz.isEmpty() || "0".equals(duz)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^4~DUZ Undefined, Null or Zero|", "^^^"));
        }
        String vradver = VistaGlobalStore.pieceOf(data, "^", 2);
        String osver = VistaGlobalStore.pieceOf(data, "^", 3);
        String sv = store.get("MAGJ VERSION", "1", "0");
        String sversion = VistaGlobalStore.pieceOf(sv, "^", 1);
        if (sversion.isEmpty()) {
            sversion = "1.1.1.217";
        }
        if (!vradver.isEmpty() && !vradver.equals(sversion)) {
            String msg = "0^4~ISI Rad Workstation software version " + vradver
                + " is not compatible with the VistA server version " + sversion
                + ".  Contact Imaging support. (CNA)|^^^^";
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of(msg, "^^^"));
        }
        String name = store.get("VA200", duz, ".01");
        String ssn = store.get("VA200", duz, "9");
        String site = req.site();
        String line0 = "1|" + duz + "^" + safe(name) + "^" + safe(ssn) + "^1^" + safe(vradver)
            + "^0^" + safe(ssn) + "^" + safe(site);
        String line1 = safe(osver) + "^^^";
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(line0, line1));
    }

    private VistaRpc.RpcResponse logRia(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String radfn = VistaGlobalStore.pieceOf(data, "^", 1);
        if (radfn == null || radfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^LOGRIA01: NULL (RADFN).");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse annotImage(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        String ctxType = VistaGlobalStore.pieceOf(data, "^", 4);
        List<String> out = new ArrayList<>();
        if ("RA".equals(ctxType) || "TIU".equals(ctxType) || "MAG".equals(ctxType)) {
            out.add("1");
            out.add("CONTEXTID|" + safe(data) + "|0|" + ctxType);
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1");
        out.add("NEXT_CONTEXTID|" + safe(data) + "|0|Invalid ContextId Type");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse annotPstate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^^0"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String pstateId : param.split("\\^")) {
            if (pstateId.isEmpty()) {
                continue;
            }
            String studyIen = store.get("MAG2005", pstateId, "C");
            if (studyIen == null || studyIen.isEmpty()) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^Study not found for presentation ID: " + pstateId));
            }
            cnt++;
            out.add(pstateId + "^" + studyIen);
        }
        out.add(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse annotStudy(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        if (param == null || param.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String studyId : param.split("\\^")) {
            if (studyId.isEmpty()) {
                continue;
            }
            if (!store.exists("MAG2005", studyId)) {
                return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^Study " + studyId + " not found"));
            }
            cnt++;
            out.add(studyId);
        }
        out.add(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse cprsImageList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ctx : data.split("\\^")) {
            if (ctx.isEmpty()) {
                continue;
            }
            cnt++;
            out.add(ctx);
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse imageExistByContext(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        for (String ctx : data.split("\\^")) {
            if (ctx.isEmpty()) {
                continue;
            }
            cnt++;
            String prefix = VistaGlobalStore.pieceOf(ctx, "^", 1) + "^" + VistaGlobalStore.pieceOf(ctx, "^", 2);
            if (!"RPT^CPRS".equals(prefix)) {
                out.add(ctx + "^0^Unsupported ContextId Type");
                continue;
            }
            String ctxType = VistaGlobalStore.pieceOf(ctx, "^", 4);
            if ("RA".equals(ctxType) || "TIU".equals(ctxType)) {
                out.add(ctx + "^1^1");
            } else {
                out.add(ctx + "^0^Unsupported ContextId Type");
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse paramGetList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        String paramName = VistaGlobalStore.pieceOf(param, "^", 1);
        if (paramName.isEmpty()) {
            paramName = "MAG USER PREF";
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("XTV898951");
        int cnt = 0;
        for (String ien : iens) {
            String name = store.get("XTV898951", ien, "0");
            if (name != null && name.startsWith(paramName)) {
                cnt++;
                out.add(ien + "^" + name);
            }
        }
        if (cnt == 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^^0"));
        }
        out.add(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse paramGetValue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String param = req.arg(0);
        String instance = VistaGlobalStore.pieceOf(param, "^", 3);
        if (instance.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^The Instance value is missing"));
        }
        String value = store.get("XTV898951", instance, "1");
        if (value == null || value.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Instance not found"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^" + value.length());
        out.add(value);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientHasPhoto(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String photo = store.get("MAG2005", dfn, "PHOTO");
        if (photo == null || photo.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), photo);
    }

    private VistaRpc.RpcResponse patientImageList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String idtype = req.arg(0);
        String id = req.arg(1);
        if (!"DFN".equals(idtype) && !"ICN".equals(idtype)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Invalid IDTYPE " + safe(idtype)));
        }
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Invalid patient ID: " + safe(id)));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String patient = store.get("MAG2005", ien, "PATIENT");
            if (id.equals(patient)) {
                cnt++;
                out.add(ien);
            }
        }
        out.add(0, String.valueOf(cnt));
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse precacheByCpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String idtype = req.arg(0);
        String id = req.arg(1);
        String cpt = req.arg(2);
        if (!"DFN".equals(idtype) && !"ICN".equals(idtype)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Invalid IDTYPE " + safe(idtype)));
        }
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^Error: " + safe(id)));
        }
        if (cpt == null || cpt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1"));
        }
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add("CPT^" + cpt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse magolur(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mess = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(mess, "^", 1).trim();
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0"));
        }
        List<String> out = new ArrayList<>();
        int cnt = 0;
        List<String> iens = store.orderIens("MAG2005");
        for (String ien : iens) {
            String patient = store.get("MAG2005", ien, "PATIENT");
            if (dfn.equals(patient)) {
                cnt++;
                if (cnt > 250) {
                    break;
                }
                out.add("B2^" + ien);
            }
        }
        out.add(0, "1^" + cnt);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse magput(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mess = req.arg(0);
        String ien = VistaGlobalStore.pieceOf(mess, "^", 1);
        String loc = VistaGlobalStore.pieceOf(mess, "^", 2);
        if (ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^ERROR FILEPUT+6^MAGDELP1, $DATA() failed because Null subscripts are not allowed for database file: /home/vehu/g/vehu.dat'%YDB-I-GVIS' \t\tGlobal variable: ^MAG(2005.2'\"B\"'\"\"),150373498,-%YDB-E-NULSUBSC");
        }
        if (loc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                "0^ERROR: CANNOT FIND REMOTE LOCATION IN NETWORK LOCATION FILE");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1A^Queued as " + ien);
    }

    private VistaRpc.RpcResponse magqIsn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filename = req.arg(0);
        String netsize = req.arg(1);
        String jbsize = req.arg(2);
        if (filename == null || filename.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^No filename supplied");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse magqJpud(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String jptr = req.arg(0);
        String ext = req.arg(1);
        String ien = req.arg(2);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        if (!store.exists("MAG2005", ien) && !store.exists("MAG2005.1", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
        }
        if ("0".equals(jptr)) {
            String fileRef = store.get("MAG2005", ien, "0");
            if (fileRef == null || VistaGlobalStore.pieceOf(fileRef, "^", 2).isEmpty()) {
                return VistaRpc.RpcResponse.single(req.rpcName(), "-1");
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse magqVcud(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String vcptr = req.arg(0);
        String ext = req.arg(1);
        String ien = req.arg(2);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("MAG2005", ien) && !store.exists("MAG2005.1", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse magqVok(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ver = req.arg(0);
        if (ver == null || ver.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^BLANK");
        }
        String clpatch = VistaGlobalStore.pieceOf(ver, "P", 2).trim();
        if (clpatch.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + ver);
        }
        if ("331".equals(clpatch) || "347".equals(clpatch) || "355".equals(clpatch)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + ver);
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + ver);
    }

    private VistaRpc.RpcResponse allShares(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type == null || type.isEmpty()) {
            type = "ALL";
        }
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("MAG2005.2");
        for (String ien : iens) {
            String data = store.get("MAG2005.2", ien, "0");
            if (data == null || data.isEmpty()) {
                continue;
            }
            String share = VistaGlobalStore.pieceOf(data, "^", 2).toUpperCase();
            if (!share.startsWith("\\\\")) {
                continue;
            }
            if (share.endsWith("\\")) {
                share = share.substring(0, share.length() - 1);
            }
            out.add(share);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getVal(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String mfile = req.arg(0);
        String mien = req.arg(1);
        String mflds = req.arg(2);
        if (mfile == null || mfile.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^File number required"));
        }
        if (mien == null || mien.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^IEN required"));
        }
        if (mflds == null || mflds.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Success"));
        }
        List<String> out = new ArrayList<>();
        for (String fld : mflds.split(";")) {
            if (fld.isEmpty()) {
                continue;
            }
            String val = store.get(mfile, mien, fld);
            out.add(fld + "^" + safe(val) + "^" + safe(val));
        }
        out.add(0, "1^Success");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCprsReport(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lrss = req.arg(0);
        String year = req.arg(1);
        String lran = req.arg(2);
        if (lrss == null || lrss.isEmpty() || year == null || year.isEmpty()
            || lran == null || lran.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of("0^0^One or more input parameters are missing"));
        }
        List<String> out = new ArrayList<>();
        out.add("1^0");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getNote(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lrac = req.arg(0);
        if (lrac == null || lrac.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^0^No Accession Code"));
        }
        String rec = store.get("MAG2005.42", lrac, "B");
        if (rec == null || rec.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^0^Invalid Accession Code"));
        }
        String text = store.get("MAG2005.42", rec, "3");
        if (text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^0"));
        }
        List<String> out = new ArrayList<>();
        String[] lines = text.split("\n", -1);
        out.add("1^" + lines.length);
        for (String line : lines) {
            out.add(line);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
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

    private static String safe(String s) {
        return s == null ? "" : s;
    }
}