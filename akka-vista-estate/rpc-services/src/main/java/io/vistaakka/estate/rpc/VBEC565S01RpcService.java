package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class VBEC565S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "VBEC";
    }

    @Override
    public int packageIen() {
        return 565;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "VBECS ACCESSION AREA LOOKUP",
                "VBECS BLOOD BANK USER LOOKUP",
                "VBECS DIVISION LOOKUP",
                "VBECS HCPCS CODES LOOKUP",
                "VBECS HOSPITAL LOCATION LOOKUP",
                "VBECS LAB ACCESSION UID LOOKUP",
                "VBECS LAB ORDER LOOKUP BY UID",
                "VBECS LAB TEST RESULTS LOOKUP",
                "VBECS LABORATORY TEST LOOKUP",
                "VBECS MED PROFILE LOOKUP",
                "VBECS PATIENT LOOKUP",
                "VBECS PROVIDER LOOKUP",
                "VBECS WORKLOAD CODES LOOKUP",
                "VBECS DSS EXTRACT"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "No RPC name");
        }
        return switch (rpc) {
            case "VBECS ACCESSION AREA LOOKUP" -> accessionAreaLookup(rpc, store);
            case "VBECS BLOOD BANK USER LOOKUP" -> bloodBankUserLookup(rpc, store);
            case "VBECS DIVISION LOOKUP" -> divisionLookup(rpc, store);
            case "VBECS HCPCS CODES LOOKUP" -> hcpcsCodesLookup(rpc, store);
            case "VBECS HOSPITAL LOCATION LOOKUP" -> hospitalLocationLookup(rpc, req, store);
            case "VBECS LAB ACCESSION UID LOOKUP" -> labAccessionUidLookup(rpc, req, store);
            case "VBECS LAB ORDER LOOKUP BY UID" -> labOrderLookupByUid(rpc, req, store);
            case "VBECS LAB TEST RESULTS LOOKUP" -> labTestResultsLookup(rpc, req, store);
            case "VBECS LABORATORY TEST LOOKUP" -> laboratoryTestLookup(rpc, req, store);
            case "VBECS MED PROFILE LOOKUP" -> medProfileLookup(rpc, req, store);
            case "VBECS PATIENT LOOKUP" -> patientLookup(rpc, req, store);
            case "VBECS PROVIDER LOOKUP" -> providerLookup(rpc, req, store);
            case "VBECS WORKLOAD CODES LOOKUP" -> workloadCodesLookup(rpc, store);
            case "VBECS DSS EXTRACT" -> dssExtract(rpc, req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private static String esc(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;");
    }

    private static String escAttr(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("'", "&apos;")
                .replace("\"", "&quot;");
    }

    private static boolean isNumericIen(String s) {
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

    private VistaRpc.RpcResponse accessionAreaLookup(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<AccessionAreas>");
        List<String> iens = store.orderIens("LRO68");
        if (iens != null) {
            for (String ien : iens) {
                if (!isNumericIen(ien)) {
                    continue;
                }
                String node0 = store.get("LRO68", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String sub = VistaGlobalStore.pieceOf(node0, "^", 2);
                if (!"BB".equals(sub)) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node0, "^", 1);
                lines.add("<AccessionArea>");
                lines.add("<AccessionAreaName>" + esc(name) + "</AccessionAreaName>");
                lines.add("<AccessionAreaId>" + esc(ien) + "</AccessionAreaId>");
                lines.add("</AccessionArea>");
            }
        }
        lines.add("</AccessionAreas>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse bloodBankUserLookup(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<BloodBankUsers>");
        Map<String, String> users = new LinkedHashMap<>();
        for (String key : new String[]{"LRBLOODBANK", "LRBLSUPER"}) {
            List<String> iens = store.orderIens("XTV898951");
            if (iens == null) {
                continue;
            }
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node = store.get("XTV898951", ien, key);
                if (node == null) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node, "^", 1);
                users.put(ien, name);
            }
        }
        lines.add("<Record count='" + users.size() + "' >");
        for (Map.Entry<String, String> e : users.entrySet()) {
            String ien = e.getKey();
            String name = e.getValue();
            String initials = "";
            String node200 = store.get("VA200", ien, "0");
            if (node200 != null) {
                initials = VistaGlobalStore.pieceOf(node200, "^", 2);
            }
            lines.add("<BloodBankUser>");
            lines.add("<UserName>" + esc(name) + "</UserName>");
            lines.add("<UserDUZ>" + esc(ien) + "</UserDUZ>");
            lines.add("<UserInitials>" + esc(initials) + "</UserInitials>");
            lines.add("<Divisions>");
            String divNode = store.get("VA200", ien, "2");
            if (divNode != null) {
                String[] divs = divNode.split("\\^", -1);
                for (String divCode : divs) {
                    if (divCode != null && !divCode.isEmpty()) {
                        lines.add("<Division divisionCode=\"" + escAttr(divCode) + "\" />");
                    }
                }
            }
            lines.add("</Divisions>");
            lines.add("</BloodBankUser>");
        }
        lines.add("</BloodBankUsers>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse divisionLookup(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<Divisions>");
        List<String> iens = store.orderIens("DG40_8");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("DG40_8", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String code = VistaGlobalStore.pieceOf(node0, "^", 1);
                String name = VistaGlobalStore.pieceOf(node0, "^", 2);
                if (code == null || code.isEmpty()) {
                    continue;
                }
                lines.add("<Division>");
                lines.add("<DivisionCode>" + esc(code) + "</DivisionCode>");
                lines.add("<DivisionName>" + esc(name) + "</DivisionName>");
                lines.add("</Division>");
            }
        }
        lines.add("</Divisions>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse hcpcsCodesLookup(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<Root>");
        List<String> iens = store.orderIens("DIC49");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("DIC49", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String category = VistaGlobalStore.pieceOf(node0, "^", 4);
                if (!"194".equals(category)) {
                    continue;
                }
                String code = VistaGlobalStore.pieceOf(node0, "^", 1);
                String name = VistaGlobalStore.pieceOf(node0, "^", 2);
                lines.add("<HCPCS>");
                lines.add("<Code>" + esc(code) + "</Code>");
                lines.add("<Name>" + esc(name) + "</Name>");
                lines.add("</HCPCS>");
            }
        }
        lines.add("</Root>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse hospitalLocationLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<HospitalLocations>");
        if (div == null || div.isEmpty()) {
            lines.add("<Error>No Division Provided</Error>");
            lines.add("</HospitalLocations>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens = store.orderIens("SC");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("SC", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String type = VistaGlobalStore.pieceOf(node0, "^", 3);
                if (!"W".equals(type) && !"C".equals(type)) {
                    continue;
                }
                String divIen = store.get("SC", ien, "1");
                if (divIen == null || divIen.isEmpty()) {
                    continue;
                }
                String divStation = store.get("DIC4", divIen, "99");
                if (divStation == null || !divStation.equals(div)) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node0, "^", 1);
                lines.add("<HospitalLocation>");
                lines.add("<LocationIEN>" + esc(ien) + "</LocationIEN>");
                lines.add("<LocationName>" + esc(name) + "</LocationName>");
                lines.add("</HospitalLocation>");
            }
        }
        lines.add("</HospitalLocations>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse labAccessionUidLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String lroien = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<UIDLookup>");
        if (lroien == null || lroien.isEmpty()) {
            lines.add("<Error>");
            lines.add("<Text>No Lab Order Number provided</Text>");
            lines.add("</Error>");
            lines.add("</UIDLookup>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        if (!store.exists("ORD10098", lroien)) {
            lines.add("<Error>");
            lines.add("<Text>Lab Order Number " + esc(lroien) + " not found in file 69</Text>");
            lines.add("</Error>");
            lines.add("</UIDLookup>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String node0 = store.get("ORD10098", lroien, "0");
        String uid = VistaGlobalStore.pieceOf(node0, "^", 1);
        lines.add("<LabTests>");
        lines.add("<LabTest>");
        lines.add("<UID>" + esc(uid) + "</UID>");
        lines.add("<OrderNumber>" + esc(lroien) + "</OrderNumber>");
        lines.add("</LabTest>");
        lines.add("</LabTests>");
        lines.add("</UIDLookup>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse labOrderLookupByUid(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String uid = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<UIDLookup>");
        if (uid == null || uid.isEmpty()) {
            lines.add("<Error>");
            lines.add("<Text>No Specimen UID provided</Text>");
            lines.add("</Error>");
            lines.add("</UIDLookup>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String accIen = null;
        List<String> iens = store.orderIens("ORD10098");
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("ORD10098", ien, "0");
                String u = VistaGlobalStore.pieceOf(node0, "^", 1);
                if (uid.equals(u)) {
                    accIen = ien;
                    break;
                }
            }
        }
        if (accIen == null) {
            lines.add("<Error>");
            lines.add("<Text>No accession associated with UID &apos;" + esc(uid) + "&apos;</Text>");
            lines.add("</Error>");
            lines.add("</UIDLookup>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String accNode = store.get("DIC4", accIen, "0");
        String area = VistaGlobalStore.pieceOf(accNode, "^", 2);
        if (!"BB".equals(area)) {
            lines.add("<Error>");
            lines.add("<Text>No Blood Bank accession area associated with UID &apos;" + esc(uid) + "&apos;</Text>");
            lines.add("</Error>");
            lines.add("</UIDLookup>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        lines.add("<LabTests>");
        lines.add("<LabTest>");
        lines.add("<UID>" + esc(uid) + "</UID>");
        lines.add("<AccessionArea>" + esc(accIen) + "</AccessionArea>");
        lines.add("</LabTest>");
        lines.add("</LabTests>");
        lines.add("</UIDLookup>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse labTestResultsLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdate = req.arg(0);
        String edate = req.arg(1);
        String div = req.arg(2);
        String tests = req.arg(3);
        String pats = req.arg(4);
        List<String> lines = new ArrayList<>();
        lines.add("<LabTests>");
        if (pats == null || pats.isEmpty()) {
            lines.add("</LabTests>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String[] patList = pats.split("\\^");
        for (String dfn : patList) {
            if (dfn == null || dfn.isEmpty()) {
                continue;
            }
            String name = store.get("DPT", dfn, "0");
            String pname = VistaGlobalStore.pieceOf(name, "^", 1);
            lines.add("<LabTest>");
            lines.add("<PatientIEN>" + esc(dfn) + "</PatientIEN>");
            lines.add("<PatientName>" + esc(pname) + "</PatientName>");
            lines.add("<BeginDate>" + esc(sdate) + "</BeginDate>");
            lines.add("<EndDate>" + esc(edate) + "</EndDate>");
            lines.add("<Division>" + esc(div) + "</Division>");
            lines.add("<Tests>" + esc(tests) + "</Tests>");
            lines.add("</LabTest>");
        }
        lines.add("</LabTests>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse laboratoryTestLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String data = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<LabTests>");
        if (data == null || data.isEmpty()) {
            lines.add("<LabTest><Name>No Lab test found for ()</Name><IEN></IEN><Specimen></Specimen></LabTest>");
            lines.add("</LabTests>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens = store.searchByNamePrefix("DIC42", data, 50);
        if (iens == null || iens.isEmpty()) {
            lines.add("<LabTest><Name>No Lab test found for (" + esc(data) + ")</Name><IEN></IEN><Specimen></Specimen></LabTest>");
            lines.add("</LabTests>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            String node0 = store.get("DIC42", ien, "0");
            String name = VistaGlobalStore.pieceOf(node0, "^", 1);
            lines.add("<LabTest>");
            lines.add("<Name>" + esc(name) + "</Name>");
            lines.add("<IEN>" + esc(ien) + "</IEN>");
            lines.add("<Specimen></Specimen>");
            lines.add("</LabTest>");
        }
        lines.add("</LabTests>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse medProfileLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String sdate = req.arg(0);
        String edate = req.arg(1);
        String dfn = req.arg(2);
        List<String> lines = new ArrayList<>();
        lines.add("<MedicationProfile>");
        String node0 = null;
        if (dfn != null && !dfn.isEmpty()) {
            node0 = store.get("DPT", dfn, "0");
        }
        String name = VistaGlobalStore.pieceOf(node0, "^", 1);
        if (name == null || name.isEmpty()) {
            lines.add("<PatientName>Invalid Patient ID (" + esc(dfn) + ")</PatientName><PatientSsn></PatientSsn><PatientDob></PatientDob><BeginningSearchDate></BeginningSearchDate><EndingSearchDate></EndingSearchDate>");
            lines.add("<Order><OrderNumber></OrderNumber><DrugName></DrugName><IssueStartDate></IssueStartDate><Status></Status><InpatientOutpatientIndicator></InpatientOutpatientIndicator></Order>");
            lines.add("</MedicationProfile>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
        String dob = VistaGlobalStore.pieceOf(node0, "^", 3);
        lines.add("<PatientName>" + esc(name) + "</PatientName>");
        lines.add("<PatientSsn>" + esc(ssn) + "</PatientSsn>");
        lines.add("<PatientDob>" + esc(VistaGlobalStore.formatFmDate(dob)) + "</PatientDob>");
        lines.add("<BeginningSearchDate>" + esc(sdate) + "</BeginningSearchDate>");
        lines.add("<EndingSearchDate>" + esc(edate) + "</EndingSearchDate>");
        List<String> rxIens = store.orderIens("PSRX");
        if (rxIens != null) {
            for (String rx : rxIens) {
                if (rx == null || rx.isEmpty()) {
                    continue;
                }
                String rxNode = store.get("PSRX", rx, "0");
                if (rxNode == null) {
                    continue;
                }
                String drug = VistaGlobalStore.pieceOf(rxNode, "^", 2);
                String issue = VistaGlobalStore.pieceOf(rxNode, "^", 15);
                lines.add("<Order>");
                lines.add("<OrderNumber>" + esc(rx) + "</OrderNumber>");
                lines.add("<DrugName>" + esc(drug) + "</DrugName>");
                lines.add("<IssueStartDate>" + esc(VistaGlobalStore.formatFmDate(issue)) + "</IssueStartDate>");
                lines.add("<Status></Status>");
                lines.add("<InpatientOutpatientIndicator></InpatientOutpatientIndicator>");
                lines.add("</Order>");
            }
        }
        lines.add("</MedicationProfile>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse patientLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> lines = new ArrayList<>();
        String searchType = "";
        String searchValue = "";
        if (params != null && !params.isEmpty()) {
            String[] parts = params.split("\\^");
            if (parts.length > 0) {
                searchType = parts[0];
            }
            if (parts.length > 1) {
                searchValue = parts[1];
            }
        }
        if (searchValue.isEmpty()) {
            lines.add("<record count='0'>");
            lines.add("<error message='Searching for patients by " + escAttr(searchType) + " not yet implemented!'></error>");
            lines.add("</record>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        lines.add("<Patients>");
        List<String> iens;
        if ("NAME".equalsIgnoreCase(searchType)) {
            iens = store.searchByNamePrefix("DPT", searchValue, 50);
        } else {
            iens = store.orderIens("DPT");
        }
        int count = 0;
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("DPT", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node0, "^", 1);
                String ssn = VistaGlobalStore.pieceOf(node0, "^", 9);
                if ("SSN".equalsIgnoreCase(searchType) && !ssn.contains(searchValue)) {
                    continue;
                }
                String dob = VistaGlobalStore.pieceOf(node0, "^", 3);
                lines.add("<Patient>");
                lines.add("<PatientIEN>" + esc(ien) + "</PatientIEN>");
                lines.add("<PatientName>" + esc(name) + "</PatientName>");
                lines.add("<PatientSsn>" + esc(ssn) + "</PatientSsn>");
                lines.add("<PatientDob>" + esc(VistaGlobalStore.formatFmDate(dob)) + "</PatientDob>");
                lines.add("</Patient>");
                count++;
                if (count >= 100) {
                    break;
                }
            }
        }
        lines.add("<Record count='" + count + "' >");
        lines.add("</Patients>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse providerLookup(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String div = req.arg(0);
        String data = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("<Providers>");
        if (div == null || div.isEmpty()) {
            lines.add("<Record count='0' >");
            lines.add("<Error>");
            lines.add("<Text>The input parameter that identifies the Lookup values is missing or invalid.</Text>");
            lines.add("</Error>");
            lines.add("</Record>");
            lines.add("</Providers>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens;
        if (data != null && !data.isEmpty()) {
            iens = store.searchByNamePrefix("VA200", data, 50);
        } else {
            iens = store.orderIens("VA200");
        }
        int count = 0;
        if (iens != null) {
            for (String ien : iens) {
                if (ien == null || ien.isEmpty()) {
                    continue;
                }
                String node0 = store.get("VA200", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String name = VistaGlobalStore.pieceOf(node0, "^", 1);
                String term = store.get("VA200", ien, "9");
                if (term != null && !term.isEmpty()) {
                    continue;
                }
                lines.add("<Provider>");
                lines.add("<ProviderIEN>" + esc(ien) + "</ProviderIEN>");
                lines.add("<ProviderName>" + esc(name) + "</ProviderName>");
                lines.add("<Division>" + esc(div) + "</Division>");
                lines.add("</Provider>");
                count++;
            }
        }
        lines.add("<Record count='" + count + "' >");
        lines.add("</Providers>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse workloadCodesLookup(String rpc, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("<Workload>");
        List<String> iens = store.orderIens("LAM");
        if (iens != null) {
            for (String ien : iens) {
                if (!isNumericIen(ien)) {
                    continue;
                }
                String node0 = store.get("LAM", ien, "0");
                if (node0 == null) {
                    continue;
                }
                String lmip = VistaGlobalStore.pieceOf(node0, "^", 1);
                String procedure = VistaGlobalStore.pieceOf(node0, "^", 2);
                String weight = VistaGlobalStore.pieceOf(node0, "^", 3);
                String cost = VistaGlobalStore.pieceOf(node0, "^", 4);
                if (weight == null || weight.isEmpty() || "0".equals(weight)) {
                    weight = "1";
                }
                if (weight.contains(".")) {
                    try {
                        double d = Double.parseDouble(weight);
                        weight = String.valueOf((long) Math.round(d));
                    } catch (NumberFormatException ex) {
                        // leave as-is
                    }
                }
                lines.add("<Code>");
                lines.add("<LMIP>" + esc(lmip) + "</LMIP>");
                lines.add("<Procedure>" + esc(procedure) + "</Procedure>");
                lines.add("<Cost>" + esc(cost) + "</Cost>");
                lines.add("<WeightMultiplier>" + esc(weight) + "</WeightMultiplier>");
                String cptNode = store.get("LAM", ien, "2");
                if (cptNode != null) {
                    String[] cpts = cptNode.split("\\^", -1);
                    for (String cpt : cpts) {
                        if (cpt != null && !cpt.isEmpty()) {
                            lines.add("<CPTCode>" + esc(cpt) + "</CPTCode>");
                        }
                    }
                }
                lines.add("</Code>");
            }
        }
        lines.add("</Workload>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    private VistaRpc.RpcResponse dssExtract(String rpc, VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("<DSSExtract>");
        String transactionId = "";
        if (params != null && !params.isEmpty()) {
            String[] parts = params.split("\\^");
            if (parts.length > 0) {
                transactionId = parts[0];
            }
        }
        if (transactionId.isEmpty()) {
            lines.add("<Result>0</Result>");
            lines.add("<Message>No Transaction ID provided</Message>");
            lines.add("</DSSExtract>");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        boolean exists = store.exists("RMPR660", transactionId);
        lines.add("<Result>1</Result>");
        lines.add("<TransactionId>" + esc(transactionId) + "</TransactionId>");
        lines.add("<Action>" + (exists ? "UPDATE" : "INSERT") + "</Action>");
        lines.add("</DSSExtract>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }
}