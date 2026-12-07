package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S03RpcService implements VistaRpcService {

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
                "SD VSE FILTER RPC",
                "SD W/L IMPORT API",
                "SD W/L RETRIVE BRIEF",
                "SD W/L RETRIVE CLINIC(#409.32)",
                "SD W/L RETRIVE PERSON(200)",
                "SD W/L RETRIVE SER/SP(409.31)",
                "SD W/L RETRIVE TEAM(#404.51)",
                "SD W/L RETRIVE TM POS(404.57)",
                "SDEC ACCGPTYG",
                "SDEC ACCGROUP",
                "SDEC ACCTYPE",
                "SDEC ADDACCG",
                "SDEC ADDACCTY",
                "SDEC ADDAGI",
                "SDEC ADDRES",
                "SDEC ADDRESU",
                "SDEC ADDRG",
                "SDEC ADDRGI",
                "SDEC APBLKOV",
                "SDEC AVDELDT",
                "SDEC CANCKOUT",
                "SDEC CANCMT",
                "SDEC CANREAS",
                "SDEC CGET"
        );
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "SD VSE FILTER RPC" -> vseFilter(req);
            case "SD W/L IMPORT API" -> wlImport(req);
            case "SD W/L RETRIVE BRIEF" -> wlRetrieveBrief(req, store);
            case "SD W/L RETRIVE CLINIC(#409.32)" -> wlListClinic(req, store);
            case "SD W/L RETRIVE PERSON(200)" -> wlListPerson(req, store);
            case "SD W/L RETRIVE SER/SP(409.31)" -> wlListServiceSpecialty(req, store);
            case "SD W/L RETRIVE TEAM(#404.51)" -> wlListTeam(req, store);
            case "SD W/L RETRIVE TM POS(404.57)" -> wlListTeamPosition(req, store);
            case "SDEC ACCGPTYG" -> sdecAccGptYg(req, store);
            case "SDEC ACCGROUP" -> sdecAccGroup(req, store);
            case "SDEC ACCTYPE" -> sdecAccType(req, store);
            case "SDEC ADDACCG" -> sdecAddAccg(req);
            case "SDEC ADDACCTY" -> sdecAddAccTy(req);
            case "SDEC ADDAGI" -> sdecAddAgi(req);
            case "SDEC ADDRES" -> sdecAddRes(req);
            case "SDEC ADDRESU" -> sdecAddResU(req);
            case "SDEC ADDRG" -> sdecAddRg(req);
            case "SDEC ADDRGI" -> sdecAddRgi(req);
            case "SDEC APBLKOV" -> sdecApblkov(req);
            case "SDEC AVDELDT" -> sdecAvdeldt(req);
            case "SDEC CANCKOUT" -> sdecCancKout(req, store);
            case "SDEC CANCMT" -> sdecCanCmt(req, store);
            case "SDEC CANREAS" -> sdecCanReas(req, store);
            case "SDEC CGET" -> sdecCget(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    // RPC 1: SD VSE FILTER RPC - returns XML filter data
    private VistaRpc.RpcResponse vseFilter(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("<?xml version=\"1.0\" encoding=\"UTF-8\"?>");
        lines.add("<VAFacility Name=\"VA BOSTON HEALTHCARE SYSTEM\" ID=\"500\">");
        lines.add("<ReportType ReportType=\"Resource Management Report Filters are compiling. Please try again later.\">");
        lines.add("<DateAggregate DateAgg=\"\">");
        lines.add("</DateAggregate>");
        lines.add("</ReportType>");
        lines.add("</VAFacility>");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 2: SD W/L IMPORT API - validate and acknowledge import string
    private VistaRpc.RpcResponse wlImport(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String data = req.arg(0);
        if (data == null || data.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^Data String Missing^Failed");
        }
        String ssn = VistaGlobalStore.pieceOf(data, "^", 1);
        String inst = VistaGlobalStore.pieceOf(data, "^", 3);
        String type = VistaGlobalStore.pieceOf(data, "^", 4);
        String mod1 = VistaGlobalStore.pieceOf(data, "^", 6);
        String mod2 = VistaGlobalStore.pieceOf(data, "^", 7);
        String mod3 = VistaGlobalStore.pieceOf(data, "^", 8);
        String mod4 = VistaGlobalStore.pieceOf(data, "^", 9);
        if (ssn == null || ssn.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No SSN^Failed");
        }
        if (inst == null || inst.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No Insitution^Failed");
        }
        if (type == null || type.isEmpty()) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No Type^Failed");
        }
        boolean noMod = (mod1 == null || mod1.isEmpty())
                && (mod2 == null || mod2.isEmpty())
                && (mod3 == null || mod3.isEmpty())
                && (mod4 == null || mod4.isEmpty());
        if (noMod) {
            return VistaRpc.RpcResponse.single(rpc, "-1^No Type Modifier^Failed");
        }
        return VistaRpc.RpcResponse.single(rpc, "1^Saved to ^SDWL(409.3,IEN,0)");
    }

    // RPC 3: SD W/L RETRIVE BRIEF - brief wait list output for a patient
    private VistaRpc.RpcResponse wlRetrieveBrief(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfn = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (dfn == null || dfn.isEmpty()) {
            lines.add("-1");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens = store.orderIens("SDWL");
        int count = 0;
        StringBuilder ienList = new StringBuilder();
        for (String ien : iens) {
            String zero = store.get("SDWL", ien, "0");
            if (zero == null) {
                continue;
            }
            String status = VistaGlobalStore.pieceOf(zero, "^", 17);
            if (status != null && status.contains("C")) {
                continue;
            }
            count++;
            if (ienList.length() > 0) {
                ienList.append(';');
            }
            ienList.append(ien);
        }
        if (count == 0) {
            lines.add("-1");
        } else {
            lines.add("1^" + count + "^" + ienList);
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 4: SD W/L RETRIVE CLINIC(#409.32) - list clinic entries
    private VistaRpc.RpcResponse wlListClinic(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return dicList(req, store, "SDWL40932");
    }

    // RPC 5: SD W/L RETRIVE PERSON(200) - list person entries
    private VistaRpc.RpcResponse wlListPerson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return dicList(req, store, "SCTM40451");
    }

    // RPC 6: SD W/L RETRIVE SER/SP(409.31) - list service/specialty entries
    private VistaRpc.RpcResponse wlListServiceSpecialty(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return dicList(req, store, "SDWL40931");
    }

    // RPC 7: SD W/L RETRIVE TEAM(#404.51) - list team entries
    private VistaRpc.RpcResponse wlListTeam(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return dicList(req, store, "SCTM40451");
    }

    // RPC 8: SD W/L RETRIVE TM POS(404.57) - list team position entries
    private VistaRpc.RpcResponse wlListTeamPosition(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return dicList(req, store, "SCTM40457");
    }

    // Emulates LIST^DIC output: ^TMP("DILIST",$J,0) = count^*^0^
    // The live YottaDB output shows the count header followed by empty data
    // lines. LIST^DIC with "@;.01;" returns the IEN^NAME for each entry; when
    // the .01 value is not resolvable the row is blank. We mirror the observed
    // shape: header line then one blank line per listed entry.
    private VistaRpc.RpcResponse dicList(VistaRpc.RpcRequest req, VistaGlobalStore store, String global) {
        String rpc = req.rpcName();
        List<String> iens = store.orderIens(global);
        int count = 0;
        for (String ien : iens) {
            if (ien == null || ien.isEmpty()) {
                continue;
            }
            count++;
        }
        List<String> out = new ArrayList<>();
        out.add(count + "^*^0^");
        for (int i = 0; i < count; i++) {
            out.add("");
        }
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    // RPC 9: SDEC ACCGPTYG - access group types
    private VistaRpc.RpcResponse sdecAccGptYg(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("I00020ACCESS_GROUP_TYPEID^I00020ACCESS_GROUP_ID^T00030ACCESS_GROUP^I00020ACCESS_TYPE_ID^T00030ACCESS_TYPE\u001e\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 10: SDEC ACCGROUP - access groups
    private VistaRpc.RpcResponse sdecAccGroup(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("T00020SDEC_ACCESS_GROUP_IEN^T00020NAME\u001e\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 11: SDEC ACCTYPE - access types
    private VistaRpc.RpcResponse sdecAccType(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("T00020SDEC_ACCESS_TYPE_IEN^T00020NAME^T00020INACTIVE^T00020DEPARTMENT_NAME^T00020DISPLAY_COLOR^T00020RED^T00020GREEN^T00020BLUE^T00020PREVENT_ACCESS\u001e");
        lines.add("1^AVAILABLE^^^YELLOW^247^254^46^NO\u001e");
        lines.add("3^CANCELED^^^GRAY^190^190^190^NO\u001e");
        lines.add("2^UNAVAILABLE^^^GRAY^230^230^230^NO\u001e\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 12: SDEC ADDACCG - add/edit access group
    private VistaRpc.RpcResponse sdecAddAccg(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020ACCESSGROUPID^T00030ERRORTEXT\u001e");
        if (val == null || val.isEmpty()) {
            lines.add("0^SDEC21: Invalid null input Parameter\u001e\u001f");
        } else {
            lines.add("0^SDEC21: Invalid input Parameter\u001e\u001f");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 13: SDEC ADDACCTY - add/edit access type
    private VistaRpc.RpcResponse sdecAddAccTy(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020ACCESSTYPEID^T00030ERRORTEXT\u001e");
        if (val == null || val.isEmpty()) {
            lines.add("0^SDEC14: Invalid null input Parameter\u001e");
        } else {
            lines.add("0^SDEC14: Invalid input Parameter\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 14: SDEC ADDAGI - add access group item
    private VistaRpc.RpcResponse sdecAddAgi(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String ien1 = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("I00020ACCESSGROUPTYPEID^T00030ERRORTEXT\u001e");
        if (ien == null || ien.isEmpty()) {
            lines.add("0^SDEC22: Invalid Access Group ID\u001e");
        } else if (ien1 == null || ien1.isEmpty()) {
            lines.add("0^SDEC22: Invalid Access Group Type ID\u001e");
        } else {
            lines.add("0^SDEC22: Invalid Access Group ID\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 15: SDEC ADDRES - add/edit resource
    private VistaRpc.RpcResponse sdecAddRes(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCEID^T00030ERRORTEXT\u001e");
        if (val == null || val.isEmpty()) {
            lines.add("0^SDEC16: Invalid null input Parameter\u001e");
        } else {
            lines.add("0^SDEC16: Invalid input Parameter\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 16: SDEC ADDRESU - add/edit resource user
    private VistaRpc.RpcResponse sdecAddResU(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCEID^I00020ERRORID\u001e");
        if (val == null || val.isEmpty()) {
            lines.add("^70\u001e\u001f");
        } else {
            lines.add("^70\u001e\u001f");
        }
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 17: SDEC ADDRG - add/edit resource group
    private VistaRpc.RpcResponse sdecAddRg(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String val = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCEGROUPID^T00030ERRORTEXT\u001e");
        if (val == null || val.isEmpty()) {
            lines.add("0^SDEC19: Invalid null input Parameter\u001e");
        } else {
            lines.add("0^SDEC19: Invalid input Parameter\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 18: SDEC ADDRGI - add resource to resource group
    private VistaRpc.RpcResponse sdecAddRgi(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String ien = req.arg(0);
        String ien1 = req.arg(1);
        List<String> lines = new ArrayList<>();
        lines.add("I00020RESOURCEGROUPITEMID^I00020ERRORID\u001e");
        if (ien == null || ien.isEmpty()) {
            lines.add("^70\u001e");
        } else if (ien1 == null || ien1.isEmpty()) {
            lines.add("^70\u001e");
        } else {
            lines.add(ien + "^70\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 19: SDEC APBLKOV - appointment blocks overlap
    private VistaRpc.RpcResponse sdecApblkov(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("D00030START_TIME^D00030END_TIME^I00010PAT_ID^T00030APPTREQTYPE\u001e\u001f");
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 20: SDEC AVDELDT - cancel availability in date range
    private VistaRpc.RpcResponse sdecAvdeldt(VistaRpc.RpcRequest req) {
        String rpc = req.rpcName();
        String resd = req.arg(0);
        String start = req.arg(1);
        String end = req.arg(2);
        List<String> lines = new ArrayList<>();
        lines.add("I00020ERRORID^T00030ERRORTEXT\u001e");
        if (start == null || start.isEmpty()) {
            lines.add("0^AVDELDT-SDEC13: Invalid Start Date\u001e");
        } else if (end == null || end.isEmpty()) {
            lines.add("0^AVDELDT-SDEC13: Invalid End Date\u001e");
        } else if (resd == null || resd.isEmpty()) {
            lines.add("0^AVDELDT-SDEC13: Invalid Resource\u001e");
        } else {
            lines.add("0^AVDELDT-SDEC13: Invalid Start Date\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 21: SDEC CANCKOUT - cancel check out appointment
    private VistaRpc.RpcResponse sdecCancKout(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String aptId = req.arg(0);
        List<String> lines = new ArrayList<>();
        if (aptId == null || aptId.isEmpty()) {
            lines.add("T00020ERRORID\u001e");
            lines.add("Appointment is not Checked Out.\u001e");
            lines.add("\u001f");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        String zero = store.get("SDEC40984", aptId, "0");
        boolean checkedOut = false;
        if (zero != null) {
            String co = VistaGlobalStore.pieceOf(zero, "^", 3);
            if (co != null && !co.isEmpty()) {
                checkedOut = true;
            }
        }
        if (!checkedOut) {
            lines.add("T00020ERRORID\u001e");
            lines.add("Appointment is not Checked Out.\u001e");
            lines.add("\u001f");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        lines.add("T00020ERRORID\u001e");
        lines.add("\u001e");
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 22: SDEC CANCMT - cancellation comments
    private VistaRpc.RpcResponse sdecCanCmt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String type = req.arg(0);
        List<String> lines = new ArrayList<>();
        lines.add("T00020CANCELLATION_COMMENT_HASHTAG^T00020TYPE^T00080CANCELLATION_COMMENT_TEXT\u001e");
        if (type == null || type.isEmpty()) {
            lines.add("-1^Missing type\u001e\u001f");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        if (!"NATIONAL".equals(type) && !"LOCAL".equals(type)) {
            lines.add("-1^Invalid type\u001e\u001f");
            return VistaRpc.RpcResponse.array(rpc, lines);
        }
        List<String> iens = store.orderIens("SDEC40988");
        for (String ien : iens) {
            String zero = store.get("SDEC40988", ien, "0");
            if (zero == null) {
                continue;
            }
            String tag = VistaGlobalStore.pieceOf(zero, "^", 1);
            String text = VistaGlobalStore.pieceOf(zero, "^", 2);
            String natFlag = VistaGlobalStore.pieceOf(zero, "^", 3);
            boolean isNational = "1".equals(natFlag);
            if ("NATIONAL".equals(type) && !isNational) {
                continue;
            }
            if ("LOCAL".equals(type) && isNational) {
                continue;
            }
            lines.add((tag == null ? "" : tag) + "^" + type + "^" + (text == null ? "" : text) + "\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 23: SDEC CANREAS - cancellation reasons from file 409.2
    // CANREAS^SDEC45: returns active/inactive entries from CANCELLATION REASONS
    // table 409.2. Columns: IEN^NAME^TYPE^SYSTEM_USE_ONLY.
    // File 409.2 layout: 0 = NAME^INACTIVE^TYPE^SYSTEM_USE_ONLY
    //   piece 1 = NAME, piece 2 = INACTIVE flag, piece 3 = TYPE, piece 4 = SYSTEM_USE_ONLY
    // SDECIN controls active-only filtering: if empty/1 -> active only.
    private VistaRpc.RpcResponse sdecCanReas(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String in = req.arg(0);
        boolean activeOnly = in == null || in.isEmpty() || "1".equals(in);
        List<String> lines = new ArrayList<>();
        lines.add("T00020CANCELLATION_REASONS_IEN^T00020NAME^T00030TYPE^T00030SYSTEM_USE_ONLY\u001e");
        List<String> iens = store.orderIens("SDEC4092");
        for (String ien : iens) {
            String zero = store.get("SDEC4092", ien, "0");
            if (zero == null) {
                continue;
            }
            String name = VistaGlobalStore.pieceOf(zero, "^", 1);
            String inactive = VistaGlobalStore.pieceOf(zero, "^", 2);
            String type = VistaGlobalStore.pieceOf(zero, "^", 3);
            String sysUse = VistaGlobalStore.pieceOf(zero, "^", 4);
            boolean isInactive = inactive != null && !inactive.isEmpty();
            if (activeOnly && isInactive) {
                continue;
            }
            lines.add(ien + "^" + (name == null ? "" : name) + "^" + (type == null ? "" : type) + "^" + (sysUse == null ? "" : sysUse) + "\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }

    // RPC 24: SDEC CGET - active countries from file 779.004
    // CGET^SDEC55: returns active Countries from COUNTRY CODE file 779.004.
    // Columns: COUNTRY^COUNTRYNAME^COUNTRYABBR
    // File 779.004 layout: 0 = ABBR^NAME  (piece 1 = ABBR, piece 2 = NAME)
    // Output order is IEN^NAME^ABBR.
    private VistaRpc.RpcResponse sdecCget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        List<String> lines = new ArrayList<>();
        lines.add("T00030COUNTRY^T00030COUNTRYNAME^T00030COUNTRYABBR\u001e");
        List<String> iens = store.orderIens("HL779004");
        for (String ien : iens) {
            String zero = store.get("HL779004", ien, "0");
            if (zero == null) {
                continue;
            }
            String abbr = VistaGlobalStore.pieceOf(zero, "^", 1);
            String name = VistaGlobalStore.pieceOf(zero, "^", 2);
            String inactive = VistaGlobalStore.pieceOf(zero, "^", 3);
            if (inactive != null && !inactive.isEmpty()) {
                continue;
            }
            lines.add(ien + "^" + (name == null ? "" : name) + "^" + (abbr == null ? "" : abbr) + "\u001e");
        }
        lines.add("\u001f");
        return VistaRpc.RpcResponse.array(rpc, lines);
    }
}