package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

/**
 * MAG (IMAGING) package RPC service - ^DIC(9.4) IEN 530.
 * Translates the MAG* RPC entrypoints into Java 21.
 */
public final class MAG530S14RpcService implements VistaRpcService {

    private static final String U = "^";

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
                "MAGQ DFNIQ",
                "MAGQ ELOGR",
                "MAGQ FINDC",
                "MAGQ FTYPE",
                "MAGQ JBS",
                "MAGQ JH RPT",
                "MAGQ LOGV",
                "MAGQ QRNGE",
                "MAGQ SHARES",
                "MAGQB QSL",
                "MAGQBP FREF",
                "MAGQBP PARM",
                "MAGV RAD EXAM REGISTER",
                "MAGV SERIES UID CHECK",
                "MAGV SOP UID CHECK",
                "MAGV STUDY UID CHECK",
                "MAGVA GET ALL QUEUES",
                "MAG ABSJB",
                "MAG ANNOT STORE IMAGE DETAIL",
                "MAG BROKER GET VISITOR",
                "MAG BROKER SECURITY",
                "MAG CFIND QUERY",
                "MAG DICOM ADD CAMERA EQUIP RM",
                "MAG DICOM AUDIT COUNT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "MAGQ DFNIQ" -> dfniq(req, store);
            case "MAGQ ELOGR" -> elogr(req, store);
            case "MAGQ FINDC" -> findc(req, store);
            case "MAGQ FTYPE" -> ftype(req, store);
            case "MAGQ JBS" -> jbs(req, store);
            case "MAGQ JH RPT" -> jhrpt(req, store);
            case "MAGQ LOGV" -> logv(req, store);
            case "MAGQ QRNGE" -> qrnge(req, store);
            case "MAGQ SHARES" -> shares(req, store);
            case "MAGQB QSL" -> qsl(req, store);
            case "MAGQBP FREF" -> fref(req, store);
            case "MAGQBP PARM" -> parm(req, store);
            case "MAGV RAD EXAM REGISTER" -> xmregstr(req, store);
            case "MAGV SERIES UID CHECK" -> seriesUid(req, store);
            case "MAGV SOP UID CHECK" -> sopUid(req, store);
            case "MAGV STUDY UID CHECK" -> studyUid(req, store);
            case "MAGVA GET ALL QUEUES" -> getqueue(req, store);
            case "MAG ABSJB" -> absjb(req, store);
            case "MAG ANNOT STORE IMAGE DETAIL" -> annotStore(req, store);
            case "MAG BROKER GET VISITOR" -> brokerGetVisitor(req, store);
            case "MAG BROKER SECURITY" -> brokerSecurity(req, store);
            case "MAG CFIND QUERY" -> cfind(req, store);
            case "MAG DICOM ADD CAMERA EQUIP RM" -> addRoom(req, store);
            case "MAG DICOM AUDIT COUNT" -> auditCount(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- RPC 1: MAGQ DFNIQ ----
    private VistaRpc.RpcResponse dfniq(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String input = req.arg(0);
        String send = req.arg(1);
        String place = req.arg(2);
        String app = req.arg(3);
        if (input == null || input.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ DFNIQ", "0^No input message");
        }
        if ("1".equals(send)) {
            if (place == null || place.isEmpty()) {
                return VistaRpc.RpcResponse.single("MAGQ DFNIQ", "0^No place specified");
            }
            String site = store.get("DIC4", "1", "0");
            String siteName = VistaGlobalStore.pieceOf(site, U, 1);
            return VistaRpc.RpcResponse.single("MAGQ DFNIQ",
                    "1^Message queued for " + app + " at " + siteName);
        }
        return VistaRpc.RpcResponse.single("MAGQ DFNIQ", "1");
    }

    // ---- RPC 2: MAGQ ELOGR ----
    private VistaRpc.RpcResponse elogr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int limit = parseIntSafe(req.arg(1), 100);
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (cnt >= limit) {
                break;
            }
            String node = store.get("MAG2005", ien, "0");
            if (node != null && !node.isEmpty()) {
                cnt++;
                lines.add(cnt + U + node);
            }
        }
        lines.add(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array("MAGQ ELOGR", lines);
    }

    // ---- RPC 3: MAGQ FINDC ----
    private VistaRpc.RpcResponse findc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String fnum = req.arg(0);
        String fndValue = req.arg(3);
        if (fnum == null || fnum.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ FINDC", "-1^Missing file number");
        }
        if (fndValue == null || fndValue.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ FINDC", "-1^Missing find value");
        }
        String global = mapFileToGlobal(fnum);
        if (global == null) {
            return VistaRpc.RpcResponse.single("MAGQ FINDC", "-1^Unsupported file");
        }
        String firstKey = VistaGlobalStore.pieceOf(fndValue, U, 1);
        List<String> matches = store.searchByNamePrefix(global, firstKey, 1);
        if (matches.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ FINDC", "0");
        }
        return VistaRpc.RpcResponse.single("MAGQ FINDC", matches.get(0));
    }

    // ---- RPC 4: MAGQ FTYPE ----
    private VistaRpc.RpcResponse ftype(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = resolvePlace(store, req);
        if (place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGQ FTYPE", List.of());
        }
        String node = store.get("MAG2005", place, "2");
        int max = parseIntSafe(VistaGlobalStore.pieceOf(node, U, 4), 0);
        List<String> lines = new ArrayList<>();
        for (int i = 1; i <= max; i++) {
            String val = store.get("MAG2005", place, "2," + i);
            if (val != null && !val.isEmpty()) {
                lines.add((i - 1) + U + val);
            }
        }
        return VistaRpc.RpcResponse.array("MAGQ FTYPE", lines);
    }

    // ---- RPC 5: MAGQ JBS ----
    private VistaRpc.RpcResponse jbs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wstat = req.arg(0);
        if (wstat == null || wstat.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGQ JBS",
                    List.of("0^-1^This workstation is not currently setup as a Background Processor."));
        }
        String place = resolvePlace(store, req);
        List<String> lines = new ArrayList<>();
        lines.add("0^0^BP List^PID: " + req.duz() + U + wstat + U + wstat + U + place);
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String share = VistaGlobalStore.pieceOf(node, U, 2);
            if (share == null || !share.startsWith("\\\\")) {
                continue;
            }
            cnt++;
            lines.add(cnt + U + ien + U + share);
        }
        return VistaRpc.RpcResponse.array("MAGQ JBS", lines);
    }

    // ---- RPC 6: MAGQ JH RPT ----
    private VistaRpc.RpcResponse jhrpt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = resolvePlace(store, req);
        List<String> lines = new ArrayList<>();
        lines.add("0^Current JBTOHD queue: " + place);
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            cnt++;
            String pat = VistaGlobalStore.pieceOf(node, U, 7);
            lines.add(cnt + U + ien + U + pat);
        }
        return VistaRpc.RpcResponse.array("MAGQ JH RPT", lines);
    }

    // ---- RPC 7: MAGQ LOGV ----
    private VistaRpc.RpcResponse logv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        int limit = parseIntSafe(req.arg(1), 100);
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (cnt >= limit) {
                break;
            }
            String node = store.get("MAG2005", ien, "0");
            if (node != null && !node.isEmpty()) {
                cnt++;
                lines.add(cnt + U + node);
            }
        }
        lines.add(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array("MAGQ LOGV", lines);
    }

    // ---- RPC 8: MAGQ QRNGE ----
    private VistaRpc.RpcResponse qrnge(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String queue = req.arg(0);
        String proc = req.arg(1);
        String start = req.arg(2);
        String stop = req.arg(3);
        if (queue == null || queue.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ QRNGE", "0");
        }
        if (start == null || start.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQ QRNGE", "0");
        }
        int startN = parseIntSafe(start, 0);
        int stopN = parseIntSafe(stop, Integer.MAX_VALUE);
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            int ienN = parseIntSafe(ien, -1);
            if (ienN < startN || ienN > stopN) {
                continue;
            }
            cnt++;
        }
        return VistaRpc.RpcResponse.single("MAGQ QRNGE", String.valueOf(cnt));
    }

    // ---- RPC 9: MAGQ SHARES ----
    private VistaRpc.RpcResponse shares(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = resolvePlace(store, req);
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String share = VistaGlobalStore.pieceOf(node, U, 2);
            if (share == null || !share.startsWith("\\\\")) {
                continue;
            }
            String nodePlace = VistaGlobalStore.pieceOf(node, U, 10);
            if (place != null && !place.isEmpty() && !place.equals(nodePlace)) {
                continue;
            }
            if (share.endsWith("\\")) {
                share = share.substring(0, share.length() - 1);
            }
            String path = VistaGlobalStore.pieceOf(node, U, 8);
            lines.add(cnt + U + ien + U + share + U + path);
            cnt++;
        }
        return VistaRpc.RpcResponse.array("MAGQ SHARES", lines);
    }

    // ---- RPC 10: MAGQB QSL ----
    private VistaRpc.RpcResponse qsl(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGQB QSL", List.of("0^0"));
        }
        String place = resolvePlace(store, req);
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(node, U, 6);
            if (status == null || status.isEmpty()) {
                continue;
            }
            int statusN = parseIntSafe(status, 1);
            if (statusN > 0) {
                continue;
            }
            cnt++;
            lines.add(cnt + U + status);
        }
        lines.add(0, "0^" + cnt + U + place);
        return VistaRpc.RpcResponse.array("MAGQB QSL", lines);
    }

    // ---- RPC 11: MAGQBP FREF ----
    private VistaRpc.RpcResponse fref(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String filepath = req.arg(0);
        String fnam = req.arg(1);
        String ext = req.arg(2);
        String netloc = req.arg(3);
        if (filepath == null || filepath.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQBP FREF", "-3^Foreign file, do not purge");
        }
        if (netloc != null && !netloc.isEmpty() && !filepath.startsWith(netloc)) {
            return VistaRpc.RpcResponse.single("MAGQBP FREF", "3^Purge if at alternate network location");
        }
        String full = filepath + (fnam == null ? "" : fnam) + (ext == null ? "" : ext);
        if (full.contains("PACS")) {
            return VistaRpc.RpcResponse.single("MAGQBP FREF", "2^Purge given NDC if TGA present");
        }
        return VistaRpc.RpcResponse.single("MAGQBP FREF", "1^Purge given normal date criteria");
    }

    // ---- RPC 12: MAGQBP PARM ----
    private VistaRpc.RpcResponse parm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String place = resolvePlace(store, req);
        if (place == null || place.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGQBP PARM", "0^No place");
        }
        String node3 = store.get("MAG2005", place, "3");
        String abs = VistaGlobalStore.pieceOf(node3, U, 1);
        String full = VistaGlobalStore.pieceOf(node3, U, 2);
        String big = VistaGlobalStore.pieceOf(node3, U, 3);
        String prefix = VistaGlobalStore.pieceOf(node3, U, 4);
        String express = VistaGlobalStore.pieceOf(node3, U, 5);
        String purgeBy = VistaGlobalStore.pieceOf(node3, U, 6);
        String photoId = VistaGlobalStore.pieceOf(node3, U, 7);
        if (purgeBy == null || purgeBy.isEmpty()) {
            purgeBy = "DATE ACCESSED";
        }
        int minimum = parseIntSafe(full, 0);
        int a = parseIntSafe(abs, minimum);
        int b = parseIntSafe(big, minimum);
        int p = parseIntSafe(photoId, minimum);
        if (a < minimum) {
            minimum = a;
        }
        if (b < minimum) {
            minimum = b;
        }
        if (p < minimum) {
            minimum = p;
        }
        String result = "1" + U + abs + U + full + U + big + U + prefix + U + express
                + U + purgeBy + U + photoId + U + minimum;
        return VistaRpc.RpcResponse.single("MAGQBP PARM", result);
    }

    // ---- RPC 13: MAGV RAD EXAM REGISTER ----
    private VistaRpc.RpcResponse xmregstr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String raoifn = req.arg(0);
        String exmdte = req.arg(1);
        String ramsc = req.arg(2);
        if (raoifn == null || raoifn.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGV RAD EXAM REGISTER",
                    List.of("0^-1^Missing Radiology Exam pointer"));
        }
        String rodata = store.get("RA200", raoifn, "0");
        if (rodata == null || rodata.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGV RAD EXAM REGISTER",
                    List.of("0^-1^Radiology Exam not found"));
        }
        String imagLoc = VistaGlobalStore.pieceOf(rodata, U, 20);
        if (imagLoc == null || imagLoc.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAGV RAD EXAM REGISTER",
                    List.of("0^-2^Missing imaging location for exam"));
        }
        List<String> lines = new ArrayList<>();
        lines.add("0^1^" + raoifn + U + exmdte + U + ramsc + U + imagLoc);
        return VistaRpc.RpcResponse.array("MAGV RAD EXAM REGISTER", lines);
    }

    // ---- RPC 14: MAGV SERIES UID CHECK ----
    private VistaRpc.RpcResponse seriesUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String seriesUid = req.arg(5);
        if (seriesUid == null || seriesUid.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGV SERIES UID CHECK", "-1~Fatal UID missing");
        }
        if (seriesUid.length() > 96) {
            return VistaRpc.RpcResponse.single("MAGV SERIES UID CHECK", "-1~Fatal UID > 96 Characters");
        }
        if (seriesUid.length() > 64) {
            return VistaRpc.RpcResponse.single("MAGV SERIES UID CHECK", "3~Illegal UID Replacement~");
        }
        return VistaRpc.RpcResponse.single("MAGV SERIES UID CHECK", "0");
    }

    // ---- RPC 15: MAGV SOP UID CHECK ----
    private VistaRpc.RpcResponse sopUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sopUid = req.arg(6);
        if (sopUid == null || sopUid.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGV SOP UID CHECK", "-1~Fatal UID missing");
        }
        if (sopUid.length() > 96) {
            return VistaRpc.RpcResponse.single("MAGV SOP UID CHECK", "-1~Fatal UID > 96 Characters");
        }
        if (sopUid.length() > 64) {
            return VistaRpc.RpcResponse.single("MAGV SOP UID CHECK", "3~Illegal UID Replacement~");
        }
        return VistaRpc.RpcResponse.single("MAGV SOP UID CHECK", "0");
    }

    // ---- RPC 16: MAGV STUDY UID CHECK ----
    private VistaRpc.RpcResponse studyUid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String studyUid = req.arg(4);
        if (studyUid == null || studyUid.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAGV STUDY UID CHECK", "-1~Fatal UID missing");
        }
        if (studyUid.length() > 96) {
            return VistaRpc.RpcResponse.single("MAGV STUDY UID CHECK", "-1~Fatal UID > 96 Characters");
        }
        if (studyUid.length() > 64) {
            return VistaRpc.RpcResponse.single("MAGV STUDY UID CHECK", "3~Illegal UID Replacement~");
        }
        return VistaRpc.RpcResponse.single("MAGV STUDY UID CHECK", "0");
    }

    // ---- RPC 17: MAGVA GET ALL QUEUES ----
    private VistaRpc.RpcResponse getqueue(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            cnt++;
            lines.add(cnt + U + ien + U + node);
        }
        lines.add(0, "0^" + cnt);
        return VistaRpc.RpcResponse.array("MAGVA GET ALL QUEUES", lines);
    }

    // ---- RPC 18: MAG ABSJB ----
    private VistaRpc.RpcResponse absjb(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(1);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG ABSJB", "0^ERROR: Missing data");
        }
        int ienAb = parseIntSafe(VistaGlobalStore.pieceOf(data, U, 1), 0);
        int ienJb = parseIntSafe(VistaGlobalStore.pieceOf(data, U, 2), 0);
        if (ienAb > 0) {
            String node = store.get("MAG2005", String.valueOf(ienAb), "0");
            if (node == null || node.isEmpty()) {
                return VistaRpc.RpcResponse.single("MAG ABSJB", "0^Image not found");
            }
            String p11 = VistaGlobalStore.pieceOf(node, U, 11);
            String p12 = VistaGlobalStore.pieceOf(node, U, 12);
            if (parseIntSafe(p11, 0) > 0 || parseIntSafe(p12, 0) > 0) {
                return VistaRpc.RpcResponse.single("MAG ABSJB", "0^Image integrity");
            }
        }
        if (ienJb > 0) {
            String node = store.get("MAG2005", String.valueOf(ienJb), "0");
            if (node == null || node.isEmpty()) {
                return VistaRpc.RpcResponse.single("MAG ABSJB", "0^Image not found");
            }
            String p11 = VistaGlobalStore.pieceOf(node, U, 11);
            String p12 = VistaGlobalStore.pieceOf(node, U, 12);
            if (parseIntSafe(p11, 0) > 0 || parseIntSafe(p12, 0) > 0) {
                return VistaRpc.RpcResponse.single("MAG ABSJB", "0^Image integrity");
            }
        }
        return VistaRpc.RpcResponse.single("MAG ABSJB", "1^SUCCESSFUL");
    }

    // ---- RPC 19: MAG ANNOT STORE IMAGE DETAIL ----
    private VistaRpc.RpcResponse annotStore(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ien = req.arg(0);
        String xml = req.arg(1);
        String source = req.arg(2);
        String deletion = req.arg(3);
        String version = req.arg(4);
        if (ien == null || ien.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL", List.of("0^0^No IEN"));
        }
        if (xml == null || xml.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL",
                    List.of("0^0^No XML data found"));
        }
        if (req.duz() == null || req.duz().isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL",
                    List.of("0^0^No DUZ defined"));
        }
        String node = store.get("MAG2005", ien, "0");
        if (node == null || node.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL",
                    List.of("0^0^No IMAGE data found for IEN# " + ien));
        }
        String fref = VistaGlobalStore.pieceOf(node, U, 2);
        if (fref == null || fref.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL",
                    List.of("0^0^IMAGE file(" + ien + ") is missing FILEREF"));
        }
        String ver = version == null ? "" : version.toUpperCase();
        List<String> lines = new ArrayList<>();
        lines.add("0^1^" + ien + U + req.duz() + U + ver + U + source + U + deletion);
        return VistaRpc.RpcResponse.array("MAG ANNOT STORE IMAGE DETAIL", lines);
    }

    // ---- RPC 20: MAG BROKER GET VISITOR ----
    private VistaRpc.RpcResponse brokerGetVisitor(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String token = req.arg(0);
        if (token == null || token.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG BROKER GET VISITOR", "0");
        }
        String visitor = store.get("XTV898951", token, "0");
        if (visitor == null || visitor.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG BROKER GET VISITOR", "0");
        }
        return VistaRpc.RpcResponse.single("MAG BROKER GET VISITOR", visitor);
    }

    // ---- RPC 21: MAG BROKER SECURITY ----
    private VistaRpc.RpcResponse brokerSecurity(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG BROKER SECURITY", "0");
        }
        String token = store.get("XTV898951", duz, "0");
        if (token == null || token.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG BROKER SECURITY", "0");
        }
        return VistaRpc.RpcResponse.single("MAG BROKER SECURITY", token);
    }

    // ---- RPC 22: MAG CFIND QUERY ----
    private VistaRpc.RpcResponse cfind(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String tags = req.arg(0);
        String result = req.arg(1);
        String offset = req.arg(2);
        String max = req.arg(3);
        String aename = req.arg(4);
        if (tags == null || tags.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG CFIND QUERY",
                    List.of("0^-1^No permission to query whole database."));
        }
        int maxN = parseIntSafe(max, 100);
        int offsetN = parseIntSafe(offset, 0);
        List<String> lines = new ArrayList<>();
        lines.add("0^1^" + aename + U + offsetN + U + maxN);
        int cnt = 0;
        for (String ien : store.orderIens("MAG2005")) {
            if (cnt >= maxN) {
                break;
            }
            String node = store.get("MAG2005", ien, "0");
            if (node == null || node.isEmpty()) {
                continue;
            }
            cnt++;
            lines.add(cnt + U + ien + U + node);
        }
        return VistaRpc.RpcResponse.array("MAG CFIND QUERY", lines);
    }

    // ---- RPC 23: MAG DICOM ADD CAMERA EQUIP RM ----
    private VistaRpc.RpcResponse addRoom(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String raexam = req.arg(0);
        if (raexam == null || raexam.split("\\^", -1).length < 2) {
            return VistaRpc.RpcResponse.array("MAG DICOM ADD CAMERA EQUIP RM",
                    List.of("0^-1,Invalid or missing Radiology Exam pointer: \"" + raexam + "\"."));
        }
        String iens = VistaGlobalStore.pieceOf(raexam, U, 2) + ","
                + VistaGlobalStore.pieceOf(raexam, U, 1) + ",";
        String radImgLoc = store.get("RA200", VistaGlobalStore.pieceOf(raexam, U, 1), "4");
        if (radImgLoc == null || radImgLoc.isEmpty()) {
            return VistaRpc.RpcResponse.array("MAG DICOM ADD CAMERA EQUIP RM",
                    List.of("0^-2,Invalid or missing Radiology IMAGING LOCATION for Exam pointer: \""
                            + raexam + "\"."));
        }
        String locName = store.get("MAG2005", radImgLoc, "0");
        String locNameVal = VistaGlobalStore.pieceOf(locName, U, 1);
        String outsideStudy = "OUTSIDE STUDY";
        List<String> lines = new ArrayList<>();
        lines.add("0^1," + outsideStudy + " has been added for \"" + locNameVal + "\".");
        return VistaRpc.RpcResponse.array("MAG DICOM ADD CAMERA EQUIP RM", lines);
    }

    // ---- RPC 24: MAG DICOM AUDIT COUNT ----
    private VistaRpc.RpcResponse auditCount(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String location = req.arg(0);
        String message = req.arg(1);
        if (location == null || location.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG DICOM AUDIT COUNT", "-1,No Location Specified");
        }
        if (message == null || message.isEmpty()) {
            return VistaRpc.RpcResponse.single("MAG DICOM AUDIT COUNT", "-2,No Message Specified");
        }
        String node = store.get("MAG2005", location, "1");
        int count = parseIntSafe(VistaGlobalStore.pieceOf(node, U, 2), 0) + 1;
        String now = VistaGlobalStore.formatFmDate("");
        String out = message + U + count + U + now;
        return VistaRpc.RpcResponse.single("MAG DICOM AUDIT COUNT", out);
    }

    // ---- helpers ----
    private static int parseIntSafe(String s, int def) {
        if (s == null || s.isEmpty()) {
            return def;
        }
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return def;
        }
    }

    private static String resolvePlace(VistaGlobalStore store, VistaRpc.RpcRequest req) {
        String site = req.site();
        if (site != null && !site.isEmpty()) {
            return site;
        }
        String dic4 = store.get("DIC4", "1", "0");
        return VistaGlobalStore.pieceOf(dic4, U, 1);
    }

    private static String mapFileToGlobal(String fnum) {
        return switch (fnum) {
            case "2005" -> "MAG2005";
            case "2006.1" -> "MAG20061";
            case "70" -> "RA200";
            case "2" -> "DPT";
            case "200" -> "VA200";
            default -> null;
        };
    }
}