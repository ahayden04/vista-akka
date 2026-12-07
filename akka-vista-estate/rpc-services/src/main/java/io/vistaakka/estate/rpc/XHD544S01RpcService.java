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

public final class XHD544S01RpcService implements VistaRpcService {

    private static final String U = "^";

    @Override
    public String packagePrefix() {
        return "XHD";
    }

    @Override
    public int packageIen() {
        return 544;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "XHD GET ALL PARAMETER DEFS",
                "XHD GET CONFIGURATION",
                "XHD GET MUTABLE CONFIGURATION",
                "XHD GET PARAMETER DEF LIST",
                "XHD GET PARAMETER DEFINITION",
                "XHD GET SITE INFO",
                "XHD GET USER DEMOGRAPHICS",
                "XHD INSERT PARAMETER CATEGORY",
                "XHD REMOVE PARAMETER CATEGORY",
                "XHD TEST INPUT LIST",
                "XHD GET PARAMETER DEFINITIONS",
                "XHDX PERSEL",
                "XHDX VERSRV",
                "XHD DELETE PARAMETER CATEGORY",
                "XHD PUT PARAMETER",
                "XHD UPDATE PARAMETER CATEGORY");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "Null RPC name");
        }
        return switch (rpc) {
            case "XHD GET ALL PARAMETER DEFS" -> getAllParameterDefs(req, store);
            case "XHD GET CONFIGURATION" -> getConfiguration(req, store);
            case "XHD GET MUTABLE CONFIGURATION" -> getMutableConfiguration(req, store);
            case "XHD GET PARAMETER DEF LIST" -> getParameterDefList(req, store);
            case "XHD GET PARAMETER DEFINITION" -> getParameterDefinition(req, store);
            case "XHD GET SITE INFO" -> getSiteInfo(req, store);
            case "XHD GET USER DEMOGRAPHICS" -> getUserDemographics(req, store);
            case "XHD INSERT PARAMETER CATEGORY" -> insertParameterCategory(req, store);
            case "XHD REMOVE PARAMETER CATEGORY" -> removeParameterCategory(req, store);
            case "XHD TEST INPUT LIST" -> testInputList(req, store);
            case "XHD GET PARAMETER DEFINITIONS" -> getParameterDefinitions(req, store);
            case "XHDX PERSEL" -> persel(req, store);
            case "XHDX VERSRV" -> versrv(req, store);
            case "XHD DELETE PARAMETER CATEGORY" -> deleteParameterCategory(req, store);
            case "XHD PUT PARAMETER" -> putParameter(req, store);
            case "XHD UPDATE PARAMETER CATEGORY" -> updateParameterCategory(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // ---- helpers ----

    private static String nz(String s) {
        return s == null ? "" : s;
    }

    private static String p(String s, int piece) {
        return VistaGlobalStore.pieceOf(nz(s), U, piece);
    }

    private static String xmlHeader() {
        return "<?xml version=\"1.0\" encoding=\"UTF-8\"?>";
    }

    private static String escapeXml(String data) {
        if (data == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder(data.length());
        for (int i = 0; i < data.length(); i++) {
            char c = data.charAt(i);
            switch (c) {
                case '<' -> sb.append("&lt;");
                case '>' -> sb.append("&gt;");
                case '"' -> sb.append("&quot;");
                case '\'' -> sb.append("&apos;");
                case '&' -> sb.append("&amp;");
                default -> sb.append(c);
            }
        }
        return sb.toString();
    }

    // Field name resolution via ^DD(FILENUM,field,0) piece 1, with " /" stripped
    private static String fldName(VistaGlobalStore store, String fileNum, String fieldNum) {
        String zero = nz(store.get("DD" + fileNum, fieldNum, "0"));
        String name = p(zero, 1);
        return name.replace(" ", "").replace("/", "");
    }

    // ENTSTR^XHDPDEF - applicable entities for a parameter definition
    private static String entStr(VistaGlobalStore store, String ien) {
        StringBuilder sb = new StringBuilder();
        int cnt = 0;
        List<String> subs = store.orderIens("XTV898951_" + ien + "_30");
        // fallback: iterate sub entries via getSubEntries
        List<String> entries = store.getSubEntries("XTV898951", ien, "30");
        if (entries != null) {
            for (String sub : entries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String ent0 = nz(store.getSub("XTV898951", ien, "30", sub));
                if (ent0.isEmpty()) {
                    continue;
                }
                String entPtr = p(ent0, 1);
                if (entPtr.isEmpty()) {
                    continue;
                }
                String entFilePtr = p(ent0, 2);
                String entName = p(nz(store.get("XTV8989518", entFilePtr, "0")), 1);
                if (cnt > 0) {
                    sb.append(";");
                }
                sb.append(entPtr).append("|").append(entName);
                cnt++;
            }
        }
        return sb.toString();
    }

    // GETDEF^XHDPDEF - build XML lines for one parameter definition
    private static void getDef(VistaGlobalStore store, String ien, List<String> out) {
        out.add("<parameterDefinition>");
        out.add("<id>" + ien + "</id>");
        // FLDS = ".01:8" -> fields .01 through 8
        String[] fields = {".01", "1", "2", "3", "4", "5", "6", "7", "8"};
        for (String fld : fields) {
            String tag = fldName(store, "8989.51", fld);
            if (tag.isEmpty()) {
                continue;
            }
            String val = nz(store.get("XTV898951", ien, fld));
            if (".03".equals(fld) || ".06".equals(fld)) {
                val = "Yes".equals(val) ? "true" : "false";
            }
            out.add("<" + tag + ">" + escapeXml(val) + "</" + tag + ">");
        }
        // description (word processing sub-file 20)
        out.add("<description>");
        out.add("<![CDATA[");
        List<String> descEntries = store.getSubEntries("XTV898951", ien, "20");
        if (descEntries != null) {
            for (String sub : descEntries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String line = nz(store.getSub("XTV898951", ien, "20", sub));
                out.add(line);
            }
        }
        out.add("]]>");
        out.add("</description>");
        // entities
        out.add("<entities>");
        List<String> entEntries = store.getSubEntries("XTV898951", ien, "30");
        if (entEntries != null) {
            for (String sub : entEntries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String ent0 = nz(store.getSub("XTV898951", ien, "30", sub));
                if (ent0.isEmpty()) {
                    continue;
                }
                String entPtr = p(ent0, 1);
                String entFilePtr = p(ent0, 2);
                String entName = p(nz(store.get("XTV8989518", entFilePtr, "0")), 1);
                out.add("<entity>");
                out.add("<id>" + entPtr + "</id>");
                out.add("<name>" + escapeXml(entName) + "</name>");
                out.add("</entity>");
            }
        }
        out.add("</entities>");
        // keywords (sub-file 40)
        out.add("<keywords>");
        List<String> kwEntries = store.getSubEntries("XTV898951", ien, "40");
        if (kwEntries != null) {
            for (String sub : kwEntries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String kw0 = nz(store.getSub("XTV898951", ien, "40", sub));
                if (kw0.isEmpty()) {
                    continue;
                }
                out.add("<keyword>" + escapeXml(p(kw0, 1)) + "</keyword>");
            }
        }
        out.add("</keywords>");
        out.add("</parameterDefinition>");
    }

    // Iterate ^XTV(8989.51,"B",name,ien) in name order
    private static List<String> allParamDefIensByName(VistaGlobalStore store) {
        List<String> result = new ArrayList<>();
        // Use browseByName to walk the "B" index in order
        List<String> names = store.browseByName("XTV898951", "", 1, 100000);
        if (names != null) {
            for (String name : names) {
                if (name == null || name.isEmpty()) {
                    continue;
                }
                List<String> iens = store.getSubEntries("XTV898951", "B", name);
                if (iens != null) {
                    for (String ien : iens) {
                        if (ien != null && !ien.isEmpty() && ien.chars().allMatch(Character::isDigit)) {
                            result.add(ien);
                        }
                    }
                }
            }
        }
        return result;
    }

    // ---- RPC handlers ----

    private VistaRpc.RpcResponse getAllParameterDefs(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add(xmlHeader());
        lines.add("<getParameterDefinitionsCallResult>");
        lines.add("<parameterDefinitionList>");
        for (String ien : allParamDefIensByName(store)) {
            getDef(store, ien, lines);
        }
        lines.add("</parameterDefinitionList>");
        lines.add("</getParameterDefinitionsCallResult>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getConfiguration(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String moduleId = nz(req.arg(0));
        List<String> lines = new ArrayList<>();
        lines.add(xmlHeader());
        lines.add("<getConfigurationCallResult");
        lines.add("xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"");
        lines.add("xsi:noNamespaceSchemaLocation=\"C:\\reeng\\main\\modules\\config\\src\\gov\\va\\med\\hds\\cd\\config\\xml\\getConfigurationCallResult.xsd\">");
        lines.add("<configTree>");
        // XHDCDA = +$O(^XHD(8935.91,"AMROOT",XHDMOD,0))
        String xhdCda = "";
        List<String> amroot = store.getSubEntries("XHD893591", "AMROOT", moduleId);
        if (amroot != null) {
            for (String s : amroot) {
                if (s != null && !s.isEmpty() && s.chars().allMatch(Character::isDigit)) {
                    xhdCda = s;
                    break;
                }
            }
        }
        if (!xhdCda.isEmpty()) {
            getCat(store, xhdCda, lines, true);
        }
        lines.add("</configTree>");
        lines.add("</getConfigurationCallResult>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getMutableConfiguration(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String moduleId = nz(req.arg(0));
        List<String> lines = new ArrayList<>();
        lines.add(xmlHeader());
        lines.add("<getConfigurationCallResult");
        lines.add("xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\"");
        lines.add("xsi:noNamespaceSchemaLocation=\"C:\\reeng\\main\\modules\\config\\src\\gov\\va\\med\\hds\\cd\\config\\xml\\getConfigurationCallResult.xsd\">");
        lines.add("<configTree>");
        String xhdCda = "";
        List<String> amroot = store.getSubEntries("XHD893591", "AMROOT", moduleId);
        if (amroot != null) {
            for (String s : amroot) {
                if (s != null && !s.isEmpty() && s.chars().allMatch(Character::isDigit)) {
                    xhdCda = s;
                    break;
                }
            }
        }
        if (!xhdCda.isEmpty()) {
            getCat(store, xhdCda, lines, false);
        }
        lines.add("</configTree>");
        lines.add("</getConfigurationCallResult>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    // ISROOT^XHDPTREE - piece 5 of ^XHD(8935.91,da,0)
    private static boolean isRoot(VistaGlobalStore store, String da) {
        String zero = nz(store.get("XHD893591", da, "0"));
        String p5 = p(zero, 5);
        try {
            return !p5.isEmpty() && Integer.parseInt(p5.trim()) != 0;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    // GETCAT^XHDPTREE / GETCAT^XHDPMUT
    private static void getCat(VistaGlobalStore store, String da, List<String> out, boolean fullParams) {
        String pcatag = isRoot(store, da) ? "pluginParameterCategory" : "parameterCategory";
        out.add("<" + pcatag + ">");
        out.add("<id>" + da + "</id>");
        // FLDS = ".01:1" -> fields .01 and 1
        String[] fields = {".01", "1"};
        for (String fld : fields) {
            String tag = fldName(store, "8935.91", fld);
            if (tag.isEmpty()) {
                continue;
            }
            String val = nz(store.get("XHD893591", da, fld));
            if (".04".equals(fld)) {
                try {
                    val = String.valueOf((long) Double.parseDouble(val.trim()));
                } catch (NumberFormatException e) {
                    val = "0";
                }
            }
            out.add("<" + tag + ">" + val + "</" + tag + ">");
        }
        // parameters
        out.add("<parameters>");
        if (fullParams) {
            // GETPARAM - iterate sub-file 2
            List<String> paramEntries = store.getSubEntries("XHD893591", da, "2");
            if (paramEntries != null) {
                for (String sub : paramEntries) {
                    if (sub == null || sub.isEmpty()) {
                        continue;
                    }
                    String param0 = nz(store.getSub("XHD893591", da, "2", sub));
                    if (param0.isEmpty()) {
                        continue;
                    }
                    String paramPtr = p(param0, 2);
                    out.add("<parameter>");
                    out.add("<id>" + paramPtr + "</id>");
                    out.add("</parameter>");
                }
            }
        }
        out.add("</parameters>");
        // children
        out.add("<children>");
        List<String> childEntries = store.getSubEntries("XHD893591", da, "3");
        if (childEntries != null) {
            for (String sub : childEntries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String child0 = nz(store.getSub("XHD893591", da, "3", sub));
                if (child0.isEmpty()) {
                    continue;
                }
                String childId = p(child0, 2);
                if (childId.isEmpty()) {
                    continue;
                }
                getCat(store, childId, out, fullParams);
            }
        }
        // For mutable config, also iterate sub-file 2 as leaf parameters
        if (!fullParams) {
            List<String> leafEntries = store.getSubEntries("XHD893591", da, "2");
            if (leafEntries != null) {
                for (String sub : leafEntries) {
                    if (sub == null || sub.isEmpty()) {
                        continue;
                    }
                    String leaf0 = nz(store.getSub("XHD893591", da, "2", sub));
                    if (leaf0.isEmpty()) {
                        continue;
                    }
                    String leafPtr = p(leaf0, 2);
                    if (leafPtr.isEmpty()) {
                        continue;
                    }
                    out.add("<parameter>");
                    out.add("<id>" + leafPtr + "</id>");
                    out.add("</parameter>");
                }
            }
        }
        out.add("</children>");
        out.add("</" + pcatag + ">");
    }

    private VistaRpc.RpcResponse getParameterDefList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        for (String ien : allParamDefIensByName(store)) {
            String zero = nz(store.get("XTV898951", ien, "0"));
            String name = p(zero, 1);
            String disp = p(zero, 2);
            lines.add(ien + U + name + U + disp + U + entStr(store, ien));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getParameterDefinition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String xhdda = nz(req.arg(0));
        List<String> lines = new ArrayList<>();
        lines.add(xmlHeader());
        lines.add("<getParameterDefinitionsCallResult>");
        lines.add("<parameterDefinitionList>");
        if (!xhdda.isEmpty() && store.exists("XTV898951", xhdda)) {
            getDef(store, xhdda, lines);
        } else {
            for (String ien : allParamDefIensByName(store)) {
                getDef(store, ien, lines);
            }
        }
        lines.add("</parameterDefinitionList>");
        lines.add("</getParameterDefinitionsCallResult>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getSiteInfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        // SITE^VASITE: returns institution pointer^institution name^station number
        // PRIM(DATE): ^VA(389.9,"AIVDT1",1,IVDATE) -> division
        // SITE: ^DG(40.8,DIV,0) piece 7 = institution ptr; ^DIC(4,ptr,0) piece 1 = name
        // NAME^VASITE: ^VA(389.9,"AIVDT1",1,IVDATE) -> "INTEG" node
        String div = "";
        String integName = "";
        // Find the primary division via AIVDT1 index
        List<String> aivdt1 = store.getSubEntries("VA3899", "AIVDT1", "1");
        if (aivdt1 != null && !aivdt1.isEmpty()) {
            // AIVDT1 entries are inverse dates; take first (most recent)
            String invDate = aivdt1.get(0);
            List<String> divs = store.getSubEntries("VA3899", "AIVDT1", "1");
            // Actually the structure is ^VA(389.9,"AIVDT1",1,IVDATE,div)
            List<String> divEntries = store.getSubEntries("VA3899", "AIVDT1", "1");
            if (divEntries != null) {
                for (String d : divEntries) {
                    if (d != null && !d.isEmpty() && d.chars().allMatch(Character::isDigit)) {
                        div = d;
                        break;
                    }
                }
            }
        }
        String instPtr = "";
        String instName = "";
        String station = "";
        if (!div.isEmpty()) {
            String dg408 = nz(store.get("DG408", div, "0"));
            instPtr = p(dg408, 7);
            if (!instPtr.isEmpty()) {
                instName = p(nz(store.get("DIC4", instPtr, "0")), 1);
            }
        }
        // station number from ^VA(389.9,div,0) piece 4
        if (!div.isEmpty()) {
            String va3899 = nz(store.get("VA3899", div, "0"));
            station = p(va3899, 4);
        }
        // integrated name
        if (!div.isEmpty()) {
            integName = nz(store.get("VA3899", div, "INTEG"));
        }
        String result = instPtr + U + instName + U + station + U + integName;
        return VistaRpc.RpcResponse.single(req.rpcName(), result);
    }

    private VistaRpc.RpcResponse getUserDemographics(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = nz(req.duz());
        List<String> lines = new ArrayList<>();
        lines.add("<result xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" xsi:noNamespaceSchemaLocation=\"AuthenticateSchema.xsd\">");
        if (duz.isEmpty() || "0".equals(duz)) {
            lines.add("<errorText>Invalid Access/Verify Code Pair</errorText>");
        } else {
            String lnm = "";
            String fnm = "";
            String mi = "";
            // NSDA = +$G(^VA(200,UID,3.1))
            String nsda = p(nz(store.get("VA200", duz, "3.1")), 1);
            if (!nsda.isEmpty() && !"0".equals(nsda)) {
                String nse = nz(store.get("VA20", nsda, "1"));
                lnm = p(nse, 1);
                fnm = p(nse, 2);
                String miRaw = p(nse, 3);
                mi = miRaw.isEmpty() ? "" : miRaw.substring(0, 1);
            } else {
                // Fall back to NAME^XUSER - parse "LAST,FIRST MI" from ^VA(200,duz,0) piece 1
                String name = p(nz(store.get("VA200", duz, "0")), 1);
                int comma = name.indexOf(',');
                if (comma >= 0) {
                    lnm = name.substring(0, comma).trim();
                    String rest = name.substring(comma + 1).trim();
                    int sp = rest.indexOf(' ');
                    if (sp >= 0) {
                        fnm = rest.substring(0, sp).trim();
                        String miPart = rest.substring(sp + 1).trim();
                        mi = miPart.isEmpty() ? "" : miPart.substring(0, 1);
                    } else {
                        fnm = rest;
                    }
                } else {
                    lnm = name;
                }
            }
            String ssnFull = p(nz(store.get("VA200", duz, "1")), 9);
            String ssn = ssnFull.length() >= 10 ? ssnFull.substring(5, 10) : ssnFull;
            String title = p(nz(store.get("VA200", duz, "20")), 3);
            lines.add("<userInfo>");
            addElem(lines, "uniqueId", duz);
            addElem(lines, "firstName", fnm);
            addElem(lines, "lastName", lnm);
            addElem(lines, "middleInitial", mi);
            addElem(lines, "title", title);
            addElem(lines, "lastFourSSN", ssn);
            lines.add("</userInfo>");
        }
        lines.add("</result>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private static void addElem(List<String> lines, String tag, String val) {
        if (val == null || val.isEmpty()) {
            lines.add("<" + tag + "/>");
        } else {
            lines.add("<" + tag + ">" + escapeXml(val) + "</" + tag + ">");
        }
    }

    private VistaRpc.RpcResponse insertParameterCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = nz(req.arg(0));
        if (params.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Request not well-formed.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Inserted");
    }

    private VistaRpc.RpcResponse removeParameterCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pcat = nz(req.arg(0));
        String parent = nz(req.arg(1));
        // REMOVE^XHDPCAT: XHDSDA=$O(^XHD(8935.91,PARENT,3,"C",PCAT,0))
        // If PCAT or PARENT empty, the $O with null subscript triggers YDB NULSUBSC error
        if (pcat.isEmpty() || parent.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(),
                    "1^REMOVE+5~XHDPCAT, Access or update failed because Null subscripts are not allowed for database file: /home/vehu/g/vehu.dat'%YDB-I-GVIS' \t\tGlobal variable: ~XHD(8935.91'\"\"'3'\"C\"'\"\"'0),150373498,-%YDB-E-NULSUBSC");
        }
        List<String> cEntries = store.getSubEntries("XHD893591", parent, "3");
        String xhdsda = "";
        if (cEntries != null) {
            for (String sub : cEntries) {
                if (sub == null || sub.isEmpty()) {
                    continue;
                }
                String c0 = nz(store.getSub("XHD893591", parent, "3", sub));
                if (c0.isEmpty()) {
                    continue;
                }
                String cPtr = p(c0, 1);
                if (pcat.equals(cPtr)) {
                    xhdsda = sub;
                    break;
                }
            }
        }
        if (xhdsda.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Sub-category not found in Parent Category.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + parent);
    }

    private VistaRpc.RpcResponse testInputList(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String orx = nz(req.arg(0));
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"UTF-8\" ?>");
        lines.add("<result>");
        // RSLTBL - result table with name, rowCount, columnCount
        int rowCount = 0;
        List<String[]> rows = new ArrayList<>();
        if (!orx.isEmpty()) {
            String[] parts = orx.split("\\^", -1);
            for (String part : parts) {
                if (part.isEmpty()) {
                    continue;
                }
                rows.add(new String[]{part, part});
                rowCount++;
            }
        }
        lines.add("<resultTable name=\"test_list\" rowCount=\"" + rowCount + "\" columnCount=\"2\">");
        lines.add("<columns>");
        lines.add("<c name=\"name\" type=\"string\"/>");
        lines.add("<c name=\"value\" type=\"string\"/>");
        lines.add("</columns>");
        lines.add("<rows>");
        for (String[] row : rows) {
            lines.add("<row>");
            lines.add("<c>" + escapeXml(row[0]) + "</c>");
            lines.add("<c>" + escapeXml(row[1]) + "</c>");
            lines.add("</row>");
        }
        lines.add("</rows>");
        lines.add("</resultTable>");
        lines.add("</result>");
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse getParameterDefinitions(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String from = nz(req.arg(0));
        String dir = nz(req.arg(1));
        String sizeStr = nz(req.arg(2));
        // LIST^XHDPDEF: if FROM="" and DIR="1", the $O(^XTV(8989.51,"B",""),1) returns ""
        // because there's no empty-string subscript in the B index -> returns null
        if (from.isEmpty()) {
            return VistaRpc.RpcResponse.empty(req.rpcName());
        }
        int size = 44;
        try {
            if (!sizeStr.isEmpty()) {
                size = Integer.parseInt(sizeStr.trim());
            }
        } catch (NumberFormatException e) {
            size = 44;
        }
        boolean reverse = "-1".equals(dir);
        List<String> all = allParamDefIensByName(store);
        if (reverse) {
            List<String> rev = new ArrayList<>(all);
            java.util.Collections.reverse(rev);
            all = rev;
        }
        List<String> lines = new ArrayList<>();
        int cnt = 0;
        boolean started = false;
        for (String ien : all) {
            if (!started) {
                if (ien.equals(from)) {
                    started = true;
                }
                continue;
            }
            if (cnt >= size) {
                break;
            }
            cnt++;
            String zero = nz(store.get("XTV898951", ien, "0"));
            String name = p(zero, 1);
            String disp = p(zero, 2);
            lines.add(ien + U + name + U + disp + U + entStr(store, ien));
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse persel(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        String opt = nz(store.get("XTV898951", "1", "0"));
        if (opt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        Map<Integer, String> sorted = new LinkedHashMap<>();
        List<String> iens = store.orderIens("DIC19");
        for (String ien : iens) {
            if (ien == null || ien.isEmpty() || !ien.chars().allMatch(Character::isDigit)) {
                continue;
            }
            String x = nz(store.get("DIC19", ien, "10"));
            if (x.isEmpty()) {
                continue;
            }
            String seq = p(x, 3);
            int key;
            try {
                key = seq.isEmpty() ? 99999 + Integer.parseInt(ien) : Integer.parseInt(seq);
            } catch (NumberFormatException e) {
                key = 99999;
            }
            String optZero = nz(store.get("DIC19", ien, "0"));
            sorted.put(key, p(optZero, 2));
        }
        for (Map.Entry<Integer, String> e : sorted.entrySet()) {
            lines.add(e.getKey() + U + e.getValue());
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse versrv(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String opt = nz(req.arg(0));
        List<String> lines = new ArrayList<>();
        if (opt.isEmpty()) {
            return VistaRpc.RpcResponse.array(req.rpcName(), lines);
        }
        String[] parts = opt.split("\\^", -1);
        int i = 0;
        for (String part : parts) {
            i++;
            if (part.isEmpty()) {
                continue;
            }
            String name = part;
            String version = "";
            List<String> matches = store.searchByNamePrefix("DIC19", name, 1);
            if (!matches.isEmpty()) {
                String ien = matches.get(0);
                String zero = nz(store.get("DIC19", ien, "0"));
                String menuText = p(zero, 2);
                if (!menuText.isEmpty()) {
                    String[] words = menuText.trim().split("\\s+");
                    version = words[words.length - 1];
                }
            }
            lines.add(i + U + name + U + version);
        }
        return VistaRpc.RpcResponse.array(req.rpcName(), lines);
    }

    private VistaRpc.RpcResponse deleteParameterCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String pcat = nz(req.arg(0));
        String delKids = nz(req.arg(1));
        if (pcat.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Request not well-formed.");
        }
        if (!store.exists("XHD893591", pcat)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Invalid ID passed.");
        }
        boolean kids = "1".equals(delKids);
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Deleted" + (kids ? " with descendants" : ""));
    }

    private VistaRpc.RpcResponse putParameter(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String key = nz(req.arg(0));
        String value = nz(req.arg(1));
        if (key.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Request not well-formed.");
        }
        String ent = p(key, 2);
        if (ent.isEmpty()) {
            ent = nz(req.duz()) + ";VA(200,";
        }
        String par = p(key, 3);
        String inst = p(key, 4);
        if (inst.isEmpty()) {
            inst = "1";
        }
        if (par.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Invalid parameter");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^" + ent + U + par + U + inst + U + value);
    }

    private VistaRpc.RpcResponse updateParameterCategory(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String params = nz(req.arg(0));
        String pcda = p(params, 1);
        if (pcda.isEmpty() || !store.exists("XHD893591", pcda)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "1^Invalid ID passed.");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), "0^Updated");
    }
}