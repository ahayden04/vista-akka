package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class DG114S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "DG";
    }

    @Override
    public int packageIen() {
        return 114;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "DG PATIENT ADMISSIONS",
                "DG PATIENT TREATMENT DATA",
                "DG SENSITIVE RECORD ACCESS",
                "DGRR GET LOOKUP TYPE LIST",
                "DGRR GET PATIENT SERVICES DATA",
                "DGRR GET PTLK BUSINESS DATA",
                "DGRR PATIENT LKUP PREFERENCES",
                "DGRR PATIENT LOOKUP SEARCH",
                "DGWPT BYWARD",
                "DGWPT CLINRNG",
                "DGWPT DFLTSRC",
                "DGWPT DIEDON",
                "DGWPT SELCHK",
                "DGWPT TOP",
                "DGWPT1 PRCARE",
                "DG DEATH SOURCE/DOC UPDATE",
                "DG FULL ICN SHOW/UPDATE",
                "DG SENSITIVE RECORD BULLETIN",
                "DG UPDATE NAME COMPONENTS",
                "DGRR CANCEL SEARCH",
                "DGRR SET PTLK PREFERENCES",
                "DGRR SET SENSITIVE ACCESS LOG",
                "DGWPT SAVDFLT",
                "DGWPT SELECT");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Missing RPC name");
        }
        return switch (rpc) {
            case "DG PATIENT ADMISSIONS" -> patientAdmissions(req, store);
            case "DG PATIENT TREATMENT DATA" -> patientTreatmentData(req, store);
            case "DG SENSITIVE RECORD ACCESS" -> sensitiveRecordAccess(req, store);
            case "DGRR GET LOOKUP TYPE LIST" -> getLookupTypeList(req, store);
            case "DGRR GET PATIENT SERVICES DATA" -> getPatientServicesData(req, store);
            case "DGRR GET PTLK BUSINESS DATA" -> getPtlkBusinessData(req, store);
            case "DGRR PATIENT LKUP PREFERENCES" -> patientLkupPreferences(req, store);
            case "DGRR PATIENT LOOKUP SEARCH" -> patientLookupSearch(req, store);
            case "DGWPT BYWARD" -> byWard(req, store);
            case "DGWPT CLINRNG" -> clinRange(req, store);
            case "DGWPT DFLTSRC" -> dfltSrc(req, store);
            case "DGWPT DIEDON" -> diedOn(req, store);
            case "DGWPT SELCHK" -> selChk(req, store);
            case "DGWPT TOP" -> top(req, store);
            case "DGWPT1 PRCARE" -> prCare(req, store);
            case "DG DEATH SOURCE/DOC UPDATE" -> deathSourceDocUpdate(req, store);
            case "DG FULL ICN SHOW/UPDATE" -> fullIcnShowUpdate(req, store);
            case "DG SENSITIVE RECORD BULLETIN" -> sensitiveRecordBulletin(req, store);
            case "DG UPDATE NAME COMPONENTS" -> updateNameComponents(req, store);
            case "DGRR CANCEL SEARCH" -> cancelSearch(req, store);
            case "DGRR SET PTLK PREFERENCES" -> setPtlkPreferences(req, store);
            case "DGRR SET SENSITIVE ACCESS LOG" -> setSensitiveAccessLog(req, store);
            case "DGWPT SAVDFLT" -> savDflt(req, store);
            case "DGWPT SELECT" -> select(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ADMITS^DGRPCLV
    private VistaRpc.RpcResponse patientAdmissions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank() || parseLong(dfn) <= 0) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^DFN Missing"));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0^Not a patient at this facility"));
        }
        // ^DGPM("APTT1",DFN,MOVEDT,REC) index: admission date -> movement record
        List<String> movedts = store.getSubEntries("DGPM", "APTT1", dfn);
        if (movedts == null || movedts.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("0^Patient has not been admitted at this facility"));
        }
        List<String> out = new ArrayList<>();
        int inc = 1;
        for (String movedt : movedts) {
            if (movedt == null || movedt.isBlank() || parseDouble(movedt) <= 0) {
                continue;
            }
            List<String> recs = store.getSubEntries("DGPM", "APTT1", dfn + "," + movedt);
            if (recs == null) {
                continue;
            }
            for (String rec : recs) {
                if (rec == null || rec.isBlank() || parseLong(rec) <= 0) {
                    continue;
                }
                String node = store.get("DGPM", rec, "0");
                if (node == null) {
                    continue;
                }
                String adflg = "0";
                String ward = "";
                String rmbed = "";
                String trspclty = "";
                String provider = "";
                String attending = "";
                String staylen = "";
                String disdate = "";
                String typedis = "";

                String w1 = VistaGlobalStore.pieceOf(node, "^", 6);
                if (w1 != null && !w1.isBlank() && parseLong(w1) > 0) {
                    String wname = store.get("DIC42", w1, "0");
                    ward = VistaGlobalStore.pieceOf(wname, "^", 1);
                    if (ward == null) {
                        ward = "";
                    }
                }
                String rm1 = VistaGlobalStore.pieceOf(node, "^", 7);
                if (rm1 != null && !rm1.isBlank() && parseLong(rm1) > 0) {
                    String rb = store.get("DG405.4", rm1, "0");
                    rmbed = VistaGlobalStore.pieceOf(rb, "^", 1);
                    if (rmbed == null) {
                        rmbed = "";
                    }
                }

                // TS1: walk ^DGPM("ATS",DFN,REC,I,J,IFN) to find primary/attending provider
                String dgpp = "";
                String dgap = "";
                List<String> is = store.getSubEntries("DGPM", "ATS", dfn + "," + rec);
                if (is != null) {
                    for (String i : is) {
                        if (i == null || i.isBlank()) {
                            continue;
                        }
                        List<String> js = store.getSubEntries("DGPM", "ATS", dfn + "," + rec + "," + i);
                        if (js == null) {
                            continue;
                        }
                        for (String j : js) {
                            if (j == null || j.isBlank()) {
                                continue;
                            }
                            List<String> ifns = store.getSubEntries("DGPM", "ATS",
                                    dfn + "," + rec + "," + i + "," + j);
                            if (ifns == null) {
                                continue;
                            }
                            for (String ifn : ifns) {
                                if (ifn == null || ifn.isBlank()) {
                                    continue;
                                }
                                String dgx = store.get("DGPM", ifn, "0");
                                if (dgx == null) {
                                    continue;
                                }
                                String p8 = VistaGlobalStore.pieceOf(dgx, "^", 8);
                                if (dgpp.isEmpty() && p8 != null && !p8.isBlank()) {
                                    String p8ien = VistaGlobalStore.pieceOf(p8, "^", 1);
                                    if (p8ien != null && !p8ien.isBlank() && store.exists("VA200", p8ien)) {
                                        String pname = VistaGlobalStore.pieceOf(store.get("VA200", p8ien, "0"), "^", 1);
                                        dgpp = p8 + "|" + safe(pname);
                                    }
                                }
                                String p19 = VistaGlobalStore.pieceOf(dgx, "^", 19);
                                if (dgap.isEmpty() && p19 != null && !p19.isBlank()) {
                                    String p19ien = VistaGlobalStore.pieceOf(p19, "^", 1);
                                    if (p19ien != null && !p19ien.isBlank() && store.exists("VA200", p19ien)) {
                                        String pname = VistaGlobalStore.pieceOf(store.get("VA200", p19ien, "0"), "^", 1);
                                        dgap = p19 + "|" + safe(pname);
                                    }
                                }
                            }
                        }
                    }
                }
                provider = dgpp;
                attending = dgap;

                String s1 = VistaGlobalStore.pieceOf(node, "^", 9);
                if (s1 != null && !s1.isBlank() && parseLong(s1) > 0) {
                    String tsn = store.get("DIC45.7", s1, "0");
                    trspclty = VistaGlobalStore.pieceOf(tsn, "^", 1);
                    if (trspclty == null) {
                        trspclty = "";
                    }
                }
                String shrtdiag = VistaGlobalStore.pieceOf(node, "^", 10);
                if (shrtdiag == null) {
                    shrtdiag = "";
                }
                String disflag = VistaGlobalStore.pieceOf(node, "^", 17);
                if (disflag != null && !disflag.isBlank() && parseLong(disflag) > 0) {
                    adflg = "1";
                    String dnode = store.get("DGPM", disflag, "0");
                    disdate = VistaGlobalStore.pieceOf(dnode, "^", 1);
                    if (disdate == null) {
                        disdate = "";
                    }
                    String r1 = VistaGlobalStore.pieceOf(dnode, "^", 4);
                    if (r1 != null && !r1.isBlank()) {
                        String tdn = store.get("DG405.1", r1, "0");
                        typedis = VistaGlobalStore.pieceOf(tdn, "^", 1);
                        if (typedis == null) {
                            typedis = "";
                        }
                    }
                    staylen = String.valueOf(fmDiffDays(disdate, movedt));
                }

                String recLine = adflg
                        + "^" + movedt
                        + "^" + shrtdiag
                        + "^" + provider
                        + "^" + attending
                        + "^" + staylen
                        + "^" + ward
                        + "^" + rmbed
                        + "^" + trspclty
                        + "^" + disdate
                        + "^" + typedis;
                out.add(recLine);
                inc++;
            }
        }
        if (out.isEmpty()) {
            out.add("0^No admissions");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse patientTreatmentData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ptf = req.arg(0);
        if (ptf == null || ptf.isBlank() || !store.exists("DGPT", ptf)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1"));
        }
        String n70 = store.get("DGPT", ptf, "70");
        String disp = VistaGlobalStore.pieceOf(n70, "^", 6);
        String distyp = VistaGlobalStore.pieceOf(n70, "^", 3);
        String dxls = VistaGlobalStore.pieceOf(n70, "^", 10);
        String distypName = switch (distyp) {
            case "1" -> "REGULAR";
            case "2" -> "NBC OR WHILE ASIH";
            case "3" -> "EXPIRATION 6 MONTH LIMIT";
            case "4" -> "IRREGULAR";
            case "5" -> "TRANSFER";
            case "6" -> "DEATH WITH AUTOPSY";
            case "7" -> "DEATH WITHOUT AUTOPSY";
            default -> "";
        };
        List<String> out = new ArrayList<>();
        out.add("1");
        out.add(distypName + "^" + disp + "^" + dxls + "^");
        out.add("^^^^^^^^^^^^^^^^^^^^^^^^");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse sensitiveRecordAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1", "Required variable missing."));
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1", "Patient not found."));
        }
        String sensitive = store.get("DPT", dfn, ".1");
        if (sensitive != null && !sensitive.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("2", "Sensitive record access."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("0"));
    }

    private VistaRpc.RpcResponse getLookupTypeList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String type = req.arg(0);
        String value = req.arg(1);
        String maxNum = req.arg(2);
        int max = parseInt(maxNum, 50);
        if (max <= 0) {
            max = 50;
        }
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        String t = type == null ? "" : type.toUpperCase();
        String global = switch (t) {
            case "WARD" -> "DIC42";
            case "CLINIC" -> "SC";
            case "PROVIDER" -> "VA200";
            case "SPECIALTY" -> "DIC42";
            default -> null;
        };
        if (global == null) {
            lines.add("<unspecified>");
            lines.add("<error message='List type not supported or not specified!'>");
            lines.add("</unspecified>");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("<filterlist type='" + t.toLowerCase() + "'>");
        List<String> iens = value == null || value.isBlank()
                ? store.orderIens(global)
                : store.searchByNamePrefix(global, value, max);
        int cnt = 0;
        for (String ien : iens) {
            if (cnt >= max) {
                break;
            }
            String name = store.get(global, ien, "0");
            lines.add("<item ien='" + ien + "'>" + safe(name) + "</item>");
            cnt++;
        }
        lines.add("</filterlist>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPatientServicesData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String icn = req.arg(0);
        String ptIdType = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        lines.add("<Patient>");
        if (icn == null || icn.isBlank()) {
            lines.add("<Error Message='Unknown PatientId_Type' PatientId=''>" + "</Error>");
            lines.add("</Patient>");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("<icn>" + icn + "</icn>");
        lines.add("<services/>");
        lines.add("</Patient>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getPtlkBusinessData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String idType = req.arg(0);
        String id = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        if (id == null || id.isBlank()) {
            lines.add("<error message=PATIENT_ID_TYPE:    PATIENT_ID:  does not exist.'>"
                    + "</error>");
            lines.add("</businessRules>");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        lines.add("<businessRules>");
        lines.add("<patientIdType>" + safe(idType) + "</patientIdType>");
        lines.add("<patientId>" + id + "</patientId>");
        lines.add("<checks/>");
        lines.add("</businessRules>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // START^DGRRLU4
    private VistaRpc.RpcResponse patientLkupPreferences(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        VistaKernelLib k = new VistaKernelLib(store);
        String station = req.arg(0);
        if (station == null) {
            station = "";
        }
        // DGRRDIV=$$IEN^XUAF4(DGRRDIVN) -> $O(^DIC(4,"D",STA,0))
        String divIen = "";
        if (!station.isBlank()) {
            String hit = store.get("DIC4", "D", station);
            if (hit == null) {
                // try sub-index lookup
                List<String> sub = store.getSubEntries("DIC4", "D", station);
                if (sub != null && !sub.isEmpty()) {
                    divIen = sub.get(0);
                }
            } else {
                divIen = hit;
            }
        }

        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        lines.add("<preferences>");
        lines.add("<error/>");
        lines.add("<institutionPreferences>");
        lines.add("<stationNumber>" + charChk(station) + "</stationNumber>");

        // PREF table: parameter name ^ xml attribute
        String[][] prefs = {
                {"ORLP MAX PATIENTS", "maxNumPatients"},
                {"ORLP PATIENTS PER PAGE", "patientsPerPage"},
                {"ORLP PATIENT TYPE", "patientType"}
        };
        String entity = "ALL^DIV.`" + divIen;
        for (String[] p : prefs) {
            String val = k.xparGet(entity, p[0], 1);
            if (val == null) {
                val = "";
            }
            lines.add("<" + p[1] + ">" + charChk(val) + "</" + p[1] + ">");
        }
        lines.add("</institutionPreferences>");
        lines.add("</preferences>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse patientLookupSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String searchType = req.arg(0);
        String value = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        lines.add("<record count='0'>");
        String t = searchType == null ? "" : searchType.toUpperCase();
        if (value == null || value.isBlank()) {
            lines.add("<error message='Searching for patients by Empty String not yet implemented!'>"
                    + "</error>");
            lines.add("<institution name='VA BOSTON HEALTHCARE SYSTEM' number='500' "
                    + "productiondatabase='1' domain='GOLD.VAINNOVATION.US' ></institution>");
            lines.add("</record>");
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        if ("DFN".equals(t)) {
            if (store.exists("DPT", value)) {
                lines.add("<patient dfn='" + value + "'>" + safe(store.get("DPT", value, "0")) + "</patient>");
            }
        } else if ("NAME".equals(t)) {
            List<String> iens = store.searchByNamePrefix("DPT", value, 50);
            for (String ien : iens) {
                lines.add("<patient dfn='" + ien + "'>" + safe(store.get("DPT", ien, "0")) + "</patient>");
            }
        } else {
            lines.add("<error message='Unsupported search type'>" + "</error>");
        }
        lines.add("</record>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse byWard(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String ward = req.arg(0);
        if (ward == null || ward.isBlank() || parseLong(ward) < 1) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("^No ward identified"));
        }
        String wardName = store.get("DIC42", ward, "0");
        List<String> out = new ArrayList<>();
        List<String> iens = store.orderIens("DPT");
        int cnt = 0;
        for (String dfn : iens) {
            String w = store.get("DPT", dfn, ".101");
            if (w != null && w.equals(wardName)) {
                cnt++;
                out.add(dfn + "^" + safe(store.get("DPT", dfn, "0")) + "^" + safe(w));
            }
        }
        if (cnt < 1) {
            out.add("^No patients found.");
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse clinRange(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of(
                "T;T^Today",
                "T+1;T+1^Tomorrow",
                "T-1;T-1^Yesterday",
                "T-7;T^Past Week",
                "T-31;T^Past Month",
                "S^Specify Date Range..."));
    }

    private VistaRpc.RpcResponse dfltSrc(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        String src = null;
        if (duz != null && !duz.isBlank()) {
            String srv = store.get("VA200", duz, "5");
            String srvIen = VistaGlobalStore.pieceOf(srv, "^", 1);
            if (srvIen != null && !srvIen.isBlank()) {
                src = store.get("XPAR", "ORLP DEFAULT LIST SOURCE", srvIen);
            }
        }
        if (src == null || src.isBlank()) {
            src = "E";
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), safe(src));
    }

    private VistaRpc.RpcResponse diedOn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String dod = store.get("DPT", dfn, ".35");
        if (dod == null || dod.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dod);
    }

    private VistaRpc.RpcResponse selChk(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String sensitive = store.get("DPT", dfn, ".1");
        return VistaRpc.RpcResponse.single(req.rpcName(), sensitive != null && !sensitive.isBlank() ? "1" : "0");
    }

    private VistaRpc.RpcResponse top(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.duz();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String ien = store.get("DISV", duz, "^DPT(");
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of());
        }
        String node0 = store.get("DPT", ien, "0");
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        return VistaRpc.RpcResponse.array(req.rpcName(),
                List.of(ien + "^" + safe(name)));
    }

    private VistaRpc.RpcResponse prCare(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String patient = req.arg(0);
        if (patient == null || patient.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "^^");
        }
        String pct = store.get("DPT", patient, ".1041");
        String pcp = store.get("DPT", patient, ".1042");
        String att = store.get("DPT", patient, ".1041");
        return VistaRpc.RpcResponse.single(req.rpcName(), safe(pct) + "^" + safe(pcp) + "^" + safe(att));
    }

    private VistaRpc.RpcResponse deathSourceDocUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> out = new ArrayList<>();
        if (data == null || data.isBlank()) {
            out.add("-1^No data passed");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        String ien = VistaGlobalStore.pieceOf(data, "^", 1);
        String active = VistaGlobalStore.pieceOf(data, "^", 2);
        String typeCode = VistaGlobalStore.pieceOf(data, "^", 3);
        if (typeCode == null || typeCode.isBlank()) {
            out.add("-1^Document Type NOT FOUND!!");
            return VistaRpc.RpcResponse.array(req.rpcName(), out);
        }
        out.add("1^Source " + safe(ien) + " updated (active=" + safe(active) + ")");
        return VistaRpc.RpcResponse.array(req.rpcName(), out);
    }

    private VistaRpc.RpcResponse fullIcnShowUpdate(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        if (data == null || data.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^No data passed");
        }
        String param = VistaGlobalStore.pieceOf(data, "^", 1);
        String dfn = VistaGlobalStore.pieceOf(data, "^", 3);
        String mpiFicn = VistaGlobalStore.pieceOf(data, "^", 4);
        if (dfn == null || dfn.isBlank() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String mpiNode = store.get("DPT", dfn, "MPI");
        String vicn = VistaGlobalStore.pieceOf(mpiNode, "^", 1);
        String vchk = VistaGlobalStore.pieceOf(mpiNode, "^", 2);
        String vfull = VistaGlobalStore.pieceOf(mpiNode, "^", 10);
        if ("S".equals(param)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), safe(vfull) + "^" + safe(vicn) + "^" + safe(vchk));
        }
        if ("U".equals(param)) {
            String mpiIcn = mpiFicn == null ? "" : mpiFicn.split("V", -1)[0];
            String mpiChk = mpiFicn == null ? "" : (mpiFicn.split("V", -1).length > 1 ? mpiFicn.split("V", -1)[1] : "");
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    safe(mpiFicn) + "^" + safe(mpiIcn) + "^" + safe(mpiChk));
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Invalid parameter");
    }

    private VistaRpc.RpcResponse sensitiveRecordBulletin(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String action = req.arg(0);
        String dfn = req.arg(1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String act = (action == null || action.isBlank()) ? "3" : action;
        if (!"1".equals(act) && !"2".equals(act) && !"3".equals(act)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse updateNameComponents(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String flag = req.arg(0);
        String ien = req.arg(1);
        if (flag != null && flag.contains("G")) {
            if (ien == null || ien.isBlank() || !store.exists("DPT", ien)) {
                return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Patient not found"));
            }
            String name = store.get("DPT", ien, "0");
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^" + safe(name)));
        }
        if (ien == null || ien.isBlank()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), List.of("-1^Name Components IEN not passed."));
        }
        if (!store.exists("VA20", ien)) {
            return VistaRpc.RpcResponse.array(req.rpcName(),
                    List.of("-1^Name Components entry IEN " + ien + " not found."));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), List.of("1^Name Components updated"));
    }

    private VistaRpc.RpcResponse cancelSearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String job = req.arg(0);
        if (job == null || job.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse setPtlkPreferences(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String station = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"utf-8\" ?>");
        lines.add("<preferences>");
        if (station == null || station.isBlank()) {
            lines.add("<error>Invalid stationNumber</error>");
            lines.add("<updated>false</updated>");
        } else {
            lines.add("<stationNumber>" + station + "</stationNumber>");
            lines.add("<updated>true</updated>");
        }
        lines.add("</preferences>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse setSensitiveAccessLog(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String action = req.arg(0);
        String dfn = req.arg(1);
        if (dfn == null || dfn.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        if (!store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String duz = req.duz();
        if (duz == null || duz.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        String act = (action == null || action.isBlank()) ? "3" : action;
        if (!"1".equals(act) && !"2".equals(act) && !"3".equals(act)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse savDflt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String x = req.arg(0);
        if (x == null || x.isBlank()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "0");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "1");
    }

    private VistaRpc.RpcResponse select(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isBlank() || !store.exists("DPT", dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "-1^Patient not found");
        }
        String node0 = store.get("DPT", dfn, "0");
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        String sex = VistaGlobalStore.pieceOf(node0, "^", 2);
        String dob = VistaGlobalStore.pieceOf(node0, "^", 3);
        String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
        String loc = store.get("DPT", dfn, ".1");
        String rmbed = store.get("DPT", dfn, ".101");
        String sensitive = store.get("DPT", dfn, ".1");
        String admitted = store.get("DPT", dfn, ".105");
        String ts = store.get("DPT", dfn, ".103");
        String rec = safe(name) + "^" + safe(sex) + "^" + safe(dob) + "^" + safe(ssn)
                + "^^" + safe(loc) + "^" + safe(rmbed) + "^^"
                + (sensitive != null && !sensitive.isBlank() ? "1" : "0") + "^"
                + safe(admitted) + "^0^^^" + safe(ts);
        return VistaRpc.RpcResponse.single(req.rpcName(), rec);
    }

    // CHARCHK^DGRRUTL: XML entity escaping
    private static String charChk(String str) {
        if (str == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char c = str.charAt(i);
            switch (c) {
                case '&' -> sb.append("&amp;");
                case '<' -> sb.append("&lt;");
                case '>' -> sb.append("&gt;");
                case '\'' -> sb.append("&apos;");
                case '"' -> sb.append("&quot;");
                default -> {
                    if (c >= 31) {
                        sb.append(c);
                    }
                }
            }
        }
        return sb.toString();
    }

    // FMDIFF^XLFDT(d1,d2,1) -> whole days difference
    private static long fmDiffDays(String d1, String d2) {
        double a = parseDouble(d1);
        double b = parseDouble(d2);
        if (a <= 0 || b <= 0) {
            return 0L;
        }
        return (long) Math.floor(a - b);
    }

    private static String safe(String s) {
        return s == null ? "" : s;
    }

    private static long parseLong(String s) {
        try {
            return Long.parseLong(s.trim());
        } catch (RuntimeException e) {
            return 0L;
        }
    }

    private static double parseDouble(String s) {
        try {
            return Double.parseDouble(s.trim());
        } catch (RuntimeException e) {
            return 0.0;
        }
    }

    private static int parseInt(String s, int def) {
        try {
            return Integer.parseInt(s.trim());
        } catch (RuntimeException e) {
            return def;
        }
    }
}