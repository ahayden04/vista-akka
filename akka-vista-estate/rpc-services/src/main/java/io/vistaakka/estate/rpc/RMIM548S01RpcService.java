package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class RMIM548S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "RMIM";
    }

    @Override
    public int packageIen() {
        return 548;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "RMIM CONVERT DATE",
                "RMIM FIM PARAMETER",
                "RMIM GET CASES",
                "RMIM GET DFN",
                "RMIM GET PATIENT DME",
                "RMIM GET SELECTED CASE",
                "RMIM GET USER INFO",
                "RMIM PATIENT INFO",
                "RMIM AUTHOR LOOKUP",
                "RMIM LOCATION LOOKUP",
                "RMIM PATIENT LOOKUP",
                "RMIM CHECK DUPLICATE",
                "RMIM CONSULT LIST",
                "RMIM GET FORM",
                "RMIM RESTRICTED RECORD",
                "RMIM VERSION",
                "RMIM LOCK PATIENT",
                "RMIM SAVE FSOD",
                "RMIM SEND EMAIL");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "RMIM CONVERT DATE" -> convertDate(req);
            case "RMIM FIM PARAMETER" -> fimParameter(req, store);
            case "RMIM GET CASES" -> getCases(req, store);
            case "RMIM GET DFN" -> getDfn(req, store);
            case "RMIM GET PATIENT DME" -> getPatientDme(req, store);
            case "RMIM GET SELECTED CASE" -> getSelectedCase(req, store);
            case "RMIM GET USER INFO" -> getUserInfo(req, store);
            case "RMIM PATIENT INFO" -> patientInfo(req, store);
            case "RMIM AUTHOR LOOKUP" -> authorLookup(req, store);
            case "RMIM LOCATION LOOKUP" -> locationLookup(req, store);
            case "RMIM PATIENT LOOKUP" -> patientLookup(req, store);
            case "RMIM CHECK DUPLICATE" -> checkDuplicate(req, store);
            case "RMIM CONSULT LIST" -> consultList(req, store);
            case "RMIM GET FORM" -> getForm(req, store);
            case "RMIM RESTRICTED RECORD" -> restrictedRecord(req, store);
            case "RMIM VERSION" -> version(req, store);
            case "RMIM LOCK PATIENT" -> lockPatient(req);
            case "RMIM SAVE FSOD" -> saveFsod(req);
            case "RMIM SEND EMAIL" -> sendEmail(req);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse convertDate(VistaRpc.RpcRequest req) {
        String in = req.arg(0);
        if (in == null || in.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Date/Time");
        }
        String fm = VistaGlobalStore.formatFmDate(in);
        if (fm == null || fm.isBlank() || fm.startsWith("-")) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Date/Time");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), fm);
    }

    private VistaRpc.RpcResponse fimParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = store.get("RMIM7839", "1", "0");
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Site Parameters Not Found");
        }
        String instIen = VistaGlobalStore.pieceOf(x, "^", 1);
        String inst = "";
        String stanum = "";
        if (!instIen.isEmpty()) {
            inst = VistaGlobalStore.pieceOf(store.get("DIC4", instIen, "0"), "^", 1);
            stanum = VistaGlobalStore.pieceOf(store.get("DIC4", instIen, "99"), "^", 1);
        }
        String mgIen = VistaGlobalStore.pieceOf(x, "^", 3);
        String mg = VistaGlobalStore.pieceOf(store.get("XMB38", mgIen, "0"), "^", 1);
        String fnti = VistaGlobalStore.pieceOf(x, "^", 4);
        String nfnti = VistaGlobalStore.pieceOf(x, "^", 5);
        String cnti = VistaGlobalStore.pieceOf(x, "^", 6);
        String fnt = VistaGlobalStore.pieceOf(store.get("TIU8925", fnti, "0"), "^", 1);
        String nfnt = VistaGlobalStore.pieceOf(store.get("TIU8925", nfnti, "0"), "^", 1);
        String cnt = VistaGlobalStore.pieceOf(store.get("TIU8925", cnti, "0"), "^", 1);
        String nt = "^" + fnti + "^" + fnt + "^" + nfnti + "^" + nfnt + "^" + cnti + "^" + cnt + "^";
        List<String> lines = new ArrayList<>();
        int fac = 1;
        for (String ien : store.orderIens("RMIM7839")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String facLine = store.get("RMIM7839", "1", "10," + ien + ",0");
            if (facLine != null && !facLine.isEmpty()) {
                fac++;
                lines.add(facLine);
            }
        }
        String time = VistaGlobalStore.pieceOf(store.get("VA200", req.duz(), "200"), "^", 10);
        if (time == null || time.isEmpty()) {
            time = "";
        }
        String header = inst + "^" + stanum + "^" + mg + nt + (fac - 1) + "^" + time;
        List<String> out = new ArrayList<>();
        out.add(header);
        out.addAll(lines);
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getCases(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(x, "^", 1);
        String fac = VistaGlobalStore.pieceOf(x, "^", 2);
        List<String> out = new ArrayList<>();
        int idx = 0;
        for (String ifn : store.orderIens("RMIM783")) {
            if (ifn == null || ifn.isEmpty()) {
                continue;
            }
            String rec = store.get("RMIM783", ifn, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if (!VistaGlobalStore.pieceOf(rec, "^", 6).equals(fac)) {
                continue;
            }
            if ("D".equals(VistaGlobalStore.pieceOf(rec, "^", 14))) {
                continue;
            }
            idx++;
            String caseNum = VistaGlobalStore.pieceOf(rec, "^", 2);
            StringBuilder sb = new StringBuilder();
            sb.append(caseNum).append("^").append(dfn).append("^").append(fac);
            for (int i : new int[] { 10, 11 }) {
                String date = VistaGlobalStore.pieceOf(rec, "^", i);
                if (date != null && !date.isEmpty()) {
                    String fmt = VistaGlobalStore.formatFmDate(date);
                    date = (fmt == null || fmt.isBlank()) ? date : fmt;
                }
                sb.append("^").append(date == null ? "" : date);
            }
            out.add(sb.toString());
        }
        List<String> result = new ArrayList<>();
        result.add(String.valueOf(idx));
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse getDfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        StringBuilder ssn = new StringBuilder();
        if (x != null) {
            for (int i = 0; i < x.length(); i++) {
                char c = x.charAt(i);
                if ((c >= '0' && c <= '9') || c == 'P') {
                    ssn.append(c);
                }
            }
        }
        String s = ssn.toString();
        boolean valid = s.matches("\\d{9}P?");
        if (!valid) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid SSN");
        }
        List<String> matches = store.searchByNamePrefix("DPT", s, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^SSN Not Found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), matches.get(0));
    }

    private VistaRpc.RpcResponse getPatientDme(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String p1 = req.arg(0);
        if (p1 == null || p1.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Patient Identifier");
        }
        String dfn = VistaGlobalStore.pieceOf(p1, "^", 1);
        String ad = VistaGlobalStore.pieceOf(p1, "^", 2);
        String dc = VistaGlobalStore.pieceOf(p1, "^", 3);
        if (ad.isEmpty() || dc.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-2^Missing Required Date Range");
        }
        long adN = parseLong(ad);
        long dcN = parseLong(dc);
        List<String> out = new ArrayList<>();
        int count = 0;
        for (String ifn : store.orderIens("RMPR6641")) {
            if (ifn == null || ifn.isEmpty()) {
                continue;
            }
            String rec = store.get("RMPR6641", ifn, "0");
            String date = VistaGlobalStore.pieceOf(rec, "^", 1);
            long d = parseLong(date);
            if (d < adN || d > dcN) {
                continue;
            }
            for (String itmi : store.orderIens("RMPR6641")) {
                if (itmi == null || itmi.isEmpty()) {
                    continue;
                }
                String itm0 = store.get("RMPR6641", ifn, "2," + itmi + ",0");
                if (itm0 == null || itm0.isEmpty()) {
                    continue;
                }
                String itmIen = VistaGlobalStore.pieceOf(itm0, "^", 1);
                String tcst = VistaGlobalStore.pieceOf(itm0, "^", 11);
                String itm = VistaGlobalStore.pieceOf(store.get("RMPR661", itmIen, "0"), "^", 1);
                String name = VistaGlobalStore.pieceOf(store.get("PRC441", itm, "0"), "^", 2);
                if (name != null && !name.isEmpty()) {
                    count++;
                    out.add(name + "^" + tcst);
                }
            }
        }
        List<String> result = new ArrayList<>();
        result.add(String.valueOf(count));
        result.addAll(out);
        return VistaRpc.RpcResponse.array(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse getSelectedCase(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String caseNum = VistaGlobalStore.pieceOf(x, "^", 1);
        long caseN = parseLong(caseNum);
        if (caseN == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Missing Required Data");
        }
        String ifn = "";
        for (String i : store.orderIens("RMIM783")) {
            if (i == null || i.isEmpty()) {
                continue;
            }
            String rec = store.get("RMIM783", i, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            if ("D".equals(VistaGlobalStore.pieceOf(rec, "^", 14))) {
                continue;
            }
            ifn = i;
        }
        if (ifn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-6^Case # Not Found");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), ifn + "^" + caseNum);
    }

    private VistaRpc.RpcResponse getUserInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String duz = VistaGlobalStore.pieceOf(x, "^", 1);
        if (duz.isEmpty()) {
            duz = req.duz();
        }
        if (duz == null || duz.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^User Number Not Defined");
        }
        String name = VistaGlobalStore.pieceOf(store.get("VA200", duz, "0"), "^", 1);
        int key = 0;
        if (store.exists("XUSEC", "RMIM COORD")) {
            key = 2;
        } else if (store.exists("XUSEC", "RMIM FSOD")) {
            key = 1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), duz + "^" + name + "^" + key);
    }

    private VistaRpc.RpcResponse patientInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-8^Error Retrieving Patient Data");
        }
        VistaKernelLib k = new VistaKernelLib(store);
        String dpt = store.get("DPT", dfn, "0");
        if (dpt == null || dpt.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-8^Error Retrieving Patient Data");
        }
        // DEM^VADPT: VADM(1)=name, VADM(2)=SSN, VADM(4)=DOB, VADM(5)=sex, VADM(8)=race
        String name = VistaGlobalStore.pieceOf(dpt, "^", 1);
        String ssn = VistaGlobalStore.pieceOf(dpt, "^", 9);
        String dob = VistaGlobalStore.pieceOf(dpt, "^", 3);
        String sex = VistaGlobalStore.pieceOf(dpt, "^", 2);
        String race = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "2"), "^", 2);
        if (race == null || race.isEmpty()) {
            String r12 = store.get("DPT", dfn, "12,1,0");
            if (r12 != null && !r12.isEmpty()) {
                race = VistaGlobalStore.pieceOf(r12, "^", 2);
            }
        }
        // ELIG^VADPT: VAEL(6) piece 2 = eligibility status
        String elig = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "3"), "^", 2);
        String eligFlag = "ACTIVE DUTY".equals(elig) ? "A" : "N";
        // ADD^VADPT: VAPA(1)=street, VAPA(4)=city, VAPA(5)=state, VAPA(7)=zip
        String addr = store.get("DPT", dfn, ".11");
        String street = VistaGlobalStore.pieceOf(addr, "^", 1);
        String city = VistaGlobalStore.pieceOf(addr, "^", 4);
        String state = VistaGlobalStore.pieceOf(addr, "^", 5);
        String zip = VistaGlobalStore.pieceOf(addr, "^", 7);
        // MUMPS: Y=DFN ^ X(1) ^ X(2) ^ X(8) ^ X(4) ^ X(5) ^ X(10) ^ eligFlag ^ X(5) ^ X(7) ^ X(1) ^ X(4) ^ X(5) ^ X(6) ^ X(7) ^ X(8)
        // X(1)=name, X(2)=SSN, X(8)=race, X(4)=DOB, X(5)=sex, X(10)=? (VADM piece 10)
        // VAPA: X(5)=state, X(7)=zip, X(1)=street, X(4)=city, X(5)=state, X(6)=?, X(7)=zip, X(8)=?
        String x10 = VistaGlobalStore.pieceOf(store.get("DPT", dfn, "0"), "^", 10);
        StringBuilder sb = new StringBuilder();
        sb.append(dfn).append("^").append(name).append("^").append(ssn).append("^")
                .append(race).append("^").append(dob).append("^").append(sex).append("^")
                .append(x10).append("^").append(eligFlag).append("^")
                .append(street).append("^").append(city).append("^").append(state).append("^")
                .append(zip).append("^").append("").append("^").append("");
        return VistaRpc.RpcResponse.single(req.rpcName(), sb.toString());
    }

    private VistaRpc.RpcResponse authorLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        List<String> matches = store.searchByNamePrefix("VA200", x, 50);
        List<String> out = new ArrayList<>();
        if (matches != null) {
            for (String ien : matches) {
                String name = VistaGlobalStore.pieceOf(store.get("VA200", ien, "0"), "^", 1);
                out.add(ien + "^" + name);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse locationLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        List<String> matches = store.searchByNamePrefix("SC", x, 50);
        List<String> out = new ArrayList<>();
        if (matches != null) {
            for (String ien : matches) {
                String name = VistaGlobalStore.pieceOf(store.get("SC", ien, "0"), "^", 1);
                out.add(ien + "^" + name);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientLookup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        List<String> matches = store.searchByNamePrefix("DPT", x, 50);
        List<String> out = new ArrayList<>();
        if (matches != null) {
            for (String ien : matches) {
                String rec = store.get("DPT", ien, "0");
                String name = VistaGlobalStore.pieceOf(rec, "^", 1);
                String sex = VistaGlobalStore.pieceOf(rec, "^", 2);
                String dob = VistaGlobalStore.pieceOf(rec, "^", 3);
                String ssn = VistaGlobalStore.pieceOf(rec, "^", 9);
                out.add(ien + "^" + name + "^" + sex + "^" + dob + "^" + ssn);
            }
        }
        if (out.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse checkDuplicate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rmimd = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(rmimd, "^", 1);
        String fac = VistaGlobalStore.pieceOf(rmimd, "^", 2);
        String imp = VistaGlobalStore.pieceOf(rmimd, "^", 3);
        String admit = VistaGlobalStore.pieceOf(rmimd, "^", 4);
        String onset = VistaGlobalStore.pieceOf(rmimd, "^", 5);
        long admitN = parseLong(admit);
        long onsetN = parseLong(onset);
        int flag = 0;
        for (String aa : store.orderIens("RMIM783")) {
            if (aa == null || aa.isEmpty()) {
                continue;
            }
            String rec = store.get("RMIM783", aa, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String ffac = VistaGlobalStore.pieceOf(rec, "^", 6);
            String fimp = VistaGlobalStore.pieceOf(rec, "^", 8);
            String fadm = VistaGlobalStore.pieceOf(rec, "^", 10);
            String fons = VistaGlobalStore.pieceOf(rec, "^", 9);
            if (!fac.equals(ffac)) {
                continue;
            }
            if (!imp.equals(fimp)) {
                continue;
            }
            if (admitN != parseLong(fadm)) {
                continue;
            }
            if (onsetN != parseLong(fons)) {
                continue;
            }
            flag = 1;
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(flag));
    }

    private VistaRpc.RpcResponse consultList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        String startDate = req.arg(1);
        String stopDate = req.arg(2);
        String service = req.arg(3);
        List<String> out = new ArrayList<>();
        for (String ien : store.orderIens("GMR1235")) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            if (service != null && !service.isEmpty() && !service.equals(ien)) {
                continue;
            }
            String rec = store.get("GMR1235", ien, "0");
            if (rec == null || rec.isEmpty()) {
                continue;
            }
            String pat = VistaGlobalStore.pieceOf(rec, "^", 1);
            if (patient != null && !patient.isEmpty() && !patient.equals(pat)) {
                continue;
            }
            String date = VistaGlobalStore.pieceOf(rec, "^", 2);
            long d = parseLong(date);
            if (startDate != null && !startDate.isEmpty() && d < parseLong(startDate)) {
                continue;
            }
            if (stopDate != null && !stopDate.isEmpty() && d > parseLong(stopDate)) {
                continue;
            }
            out.add(rec);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse getForm(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String f = req.arg(0);
        String title = VistaGlobalStore.pieceOf(store.get("RMIM7839", "1", "0"), "^", 7);
        String form = (f == null ? "" : f) + "  " + title;
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^OK^" + form);
    }

    private VistaRpc.RpcResponse restrictedRecord(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(x, "^", 1);
        if (dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String sens = store.get("DGSLOCK", dfn, "0");
        String result = (sens == null || sens.isEmpty()) ? "0" : "1";
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse version(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String name = req.arg(0);
        String version = req.arg(1);
        if (name == null || name.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        List<String> matches = store.searchByNamePrefix("DIC19", name, 1);
        if (matches == null || matches.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String ien = matches.get(0);
        String val = VistaGlobalStore.pieceOf(store.get("DIC19", ien, "0"), "^", 1);
        String parsed = VistaGlobalStore.pieceOf(val, "version ", 2);
        if (version != null && version.equals(parsed)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0");
    }

    private VistaRpc.RpcResponse lockPatient(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        String dfn = VistaGlobalStore.pieceOf(x, "^", 1);
        String l = VistaGlobalStore.pieceOf(x, "^", 2);
        if (dfn.isEmpty() || parseLong(dfn) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid Patient");
        }
        if (l.isEmpty() || parseLong(l) == 0) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse saveFsod(VistaRpc.RpcRequest req) {
        String first = req.arg(0);
        if (first == null || first.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-4^No Data to Save");
        }
        String op = VistaGlobalStore.pieceOf(first, "^", 1);
        if (!"A".equals(op) && !"E".equals(op) && !"D".equals(op)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-5^Invalid Operation");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^OK");
    }

    private VistaRpc.RpcResponse sendEmail(VistaRpc.RpcRequest req) {
        String x = req.arg(0);
        String subject = VistaGlobalStore.pieceOf(x, "^", 1);
        String recip = VistaGlobalStore.pieceOf(x, "^", 2);
        String text = req.arg(1);
        if (subject.isEmpty() || recip.isEmpty() || text == null || text.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "-1^Missing Subject, Text, or Recipients for Mail Message");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1^" + recip);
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
}