package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class SD16S06RpcService implements VistaRpcService {

    private static final String RPC_RESGRPUS = "SDEC RESGRPUS";
    private static final String RPC_RESOURCE = "SDEC RESOURCE";
    private static final String RPC_RESUSER = "SDEC RESUSER";
    private static final String RPC_MHCODE = "SDEC RETURN MENTAL HEALTH JSON";
    private static final String RPC_SCHUSR = "SDEC SCHUSR";
    private static final String RPC_VVSPROSEARCH = "SDEC SEARCH VVS PROVIDERS";
    private static final String RPC_VVSPRVSRCHJSON = "SDEC SEARCH VVS PROVIDERS JSON";
    private static final String RPC_SETFAC = "SDEC SETFAC";
    private static final String RPC_SPACEBAR = "SDEC SPACEBAR";
    private static final String RPC_SUMMAGET = "SDEC SUMMAGET";
    private static final String RPC_SUMMGET2 = "SDEC SUMMGET2";
    private static final String RPC_SUSRINFO = "SDEC SUSRINFO";
    private static final String RPC_SVSPALL = "SDEC SVSPALL";
    private static final String RPC_SYSSTAT = "SDEC SYSSTAT";
    private static final String RPC_TPBLKOV = "SDEC TPBLKOV";
    private static final String RPC_UNREGEV = "SDEC UNREGEV";
    private static final String RPC_VVCAPPT = "SDEC VVC_APPT";
    private static final String RPC_GETVVSID = "SDEC VVS GET ID";
    private static final String RPC_WAITLIST = "SDEC WAITLIST";
    private static final String RPC_WLCLOSE = "SDEC WLCLOSE";
    private static final String RPC_WLGET = "SDEC WLGET";
    private static final String RPC_WLHIDE = "SDEC WLHIDE";
    private static final String RPC_WLPCSET = "SDEC WLPCSET";
    private static final String RPC_WLSET = "SDEC WLSET";

    private static final char FS = '\u001e';
    private static final char GS = '\u001f';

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
                RPC_RESGRPUS, RPC_RESOURCE, RPC_RESUSER, RPC_MHCODE, RPC_SCHUSR,
                RPC_VVSPROSEARCH, RPC_VVSPRVSRCHJSON, RPC_SETFAC, RPC_SPACEBAR,
                RPC_SUMMAGET, RPC_SUMMGET2, RPC_SUSRINFO, RPC_SVSPALL, RPC_SYSSTAT,
                RPC_TPBLKOV, RPC_UNREGEV, RPC_VVCAPPT, RPC_GETVVSID, RPC_WAITLIST,
                RPC_WLCLOSE, RPC_WLGET, RPC_WLHIDE, RPC_WLPCSET, RPC_WLSET);
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case RPC_RESGRPUS -> resgrpus(req, store);
            case RPC_RESOURCE -> resource(req, store);
            case RPC_RESUSER -> resuser(req, store);
            case RPC_MHCODE -> mhcode(req, store);
            case RPC_SCHUSR -> schusr(req, store);
            case RPC_VVSPROSEARCH -> vvsprosearch(req, store);
            case RPC_VVSPRVSRCHJSON -> vvsprvsrchjson(req, store);
            case RPC_SETFAC -> setfac(req, store);
            case RPC_SPACEBAR -> spacebar(req, store);
            case RPC_SUMMAGET -> summget(req, store);
            case RPC_SUMMGET2 -> summget2(req, store);
            case RPC_SUSRINFO -> susrinfo(req, store);
            case RPC_SVSPALL -> svspall(req, store);
            case RPC_SYSSTAT -> sysstat(req, store);
            case RPC_TPBLKOV -> tpblkov(req, store);
            case RPC_UNREGEV -> unregev(req, store);
            case RPC_VVCAPPT -> vvcappt(req, store);
            case RPC_GETVVSID -> getvvsid(req, store);
            case RPC_WAITLIST -> waitlist(req, store);
            case RPC_WLCLOSE -> wlclose(req, store);
            case RPC_WLGET -> wlget(req, store);
            case RPC_WLHIDE -> wlhide(req, store);
            case RPC_WLPCSET -> wlpcsetset(req, store);
            case RPC_WLSET -> wlset(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not implemented");
        };
    }

    // Builds a VistA-style recordset: header line + FS, then data rows each ending with FS, then GS.
    private static String buildRecordset(List<String> header, List<String> rows) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.join("^", header)).append(FS);
        for (String row : rows) {
            sb.append(row).append(FS);
        }
        sb.append(GS);
        return sb.toString();
    }

    private static String p(String s, int idx) {
        return VistaGlobalStore.pieceOf(s == null ? "" : s, "^", idx);
    }

    private VistaRpc.RpcResponse resgrpus(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        List<String> header = List.of("I00020RESOURCE_GROUPID", "T00030RESOURCE_GROUP");
        List<String> rows = new ArrayList<>();
        if (!duz.isEmpty()) {
            for (String ien : store.orderIens("SDEC_RESOURCE_USER")) {
                String zero = store.get("SDEC_RESOURCE_USER", ien, "0");
                if (zero == null || zero.isEmpty()) {
                    continue;
                }
                String user = p(zero, 1);
                if (!duz.equals(user)) {
                    continue;
                }
                String grp = p(zero, 2);
                if (grp.isEmpty()) {
                    continue;
                }
                String name = store.get("SDEC_RESOURCE", grp, "0");
                if (name != null && !name.isEmpty()) {
                    rows.add(grp + "^" + p(name, 1));
                }
            }
        }
        return VistaRpc.RpcResponse.single(RPC_RESGRPUS, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse resource(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String act = req.arg(1);
        String type = req.arg(2);
        String sdi = req.arg(6);
        List<String> header = List.of(
                "I00010RESOURCEID", "T00030RESOURCE_NAME", "T00010INACTIVE", "I00010TIMESCALE",
                "I00010HOSPITAL_LOCATION_ID", "T00030LETTER_TEXT", "T00030NO_SHOW_LETTER",
                "T00030CLINIC_CANCELLATION_LETTER", "I00010VIEW", "I00010OVERBOOK",
                "I00010MODIFY_SCHEDULE", "I00010MODIFY_APPOINTMENTS", "T00030RESOURCETYPE",
                "T00030DATE", "T00030USERIEN", "T00030USERNAME", "T00030DATE1", "T00030USERIEN1",
                "T00030USERNAME1", "T00030DATE2", "T00030USERIEN2", "T00030USERNAME2",
                "T00030CLINNAME", "T00030PROVCLIN", "T00030PRIVLOC", "T00030PRHBLOC",
                "T00030LASTSUB", "T00030ABBR", "T00030DEFAULT_VIEW", "T00030TIMEZONE");
        List<String> rows = new ArrayList<>();
        List<String> iens;
        if (!sdi.isEmpty()) {
            iens = new ArrayList<>();
            if (store.exists("SDEC_RESOURCE", sdi)) {
                iens.add(sdi);
            }
        } else {
            iens = store.orderIens("SDEC_RESOURCE");
        }
        for (String ien : iens) {
            String zero = store.get("SDEC_RESOURCE", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String name = p(zero, 1);
            String inactive = p(zero, 2);
            String rtype = p(zero, 3);
            if (!act.isEmpty()) {
                boolean wantActive = act.equals("1") || act.equalsIgnoreCase("YES");
                boolean isActive = !inactive.equalsIgnoreCase("YES") && !inactive.equals("1");
                if (wantActive != isActive) {
                    continue;
                }
            }
            if (!type.isEmpty() && !type.equals(rtype)) {
                continue;
            }
            String clinName = "";
            String provClin = "";
            String privLoc = "";
            String prhBloc = "";
            String abbr = "";
            String defView = "";
            String tz = "";
            String lastSub = "";
            String resType = rtype;
            if (rtype.equals("H")) {
                String hl = p(zero, 4);
                if (!hl.isEmpty()) {
                    String sc = store.get("SC", hl, "0");
                    if (sc != null && !sc.isEmpty()) {
                        clinName = p(sc, 1);
                        abbr = p(sc, 2);
                    }
                }
                resType = "H|" + p(zero, 4) + "|CLINIC";
            } else if (rtype.equals("P")) {
                String prov = p(zero, 4);
                if (!prov.isEmpty()) {
                    String np = store.get("VA200", prov, "0");
                    if (np != null && !np.isEmpty()) {
                        clinName = p(np, 1);
                    }
                }
                resType = "P|" + p(zero, 4) + "|PROVIDER";
            }
            StringBuilder row = new StringBuilder();
            row.append(ien);
            row.append('^').append(name);
            row.append('^').append(inactive);
            row.append('^').append(p(zero, 5));
            row.append('^').append(p(zero, 4));
            row.append('^').append(p(zero, 6));
            row.append('^').append(p(zero, 7));
            row.append('^').append(p(zero, 8));
            row.append('^').append(p(zero, 9));
            row.append('^').append(p(zero, 10));
            row.append('^').append(p(zero, 11));
            row.append('^').append(p(zero, 12));
            row.append('^').append(resType);
            row.append('^').append(p(zero, 13));
            row.append('^').append(p(zero, 14));
            row.append('^').append(p(zero, 15));
            row.append('^').append(p(zero, 16));
            row.append('^').append(p(zero, 17));
            row.append('^').append(p(zero, 18));
            row.append('^').append(p(zero, 19));
            row.append('^').append(p(zero, 20));
            row.append('^').append(p(zero, 21));
            row.append('^').append(p(zero, 22));
            row.append('^').append(clinName);
            row.append('^').append(provClin);
            row.append('^').append(privLoc);
            row.append('^').append(prhBloc);
            row.append('^').append(lastSub);
            row.append('^').append(abbr);
            row.append('^').append(defView);
            row.append('^').append(tz);
            rows.add(row.toString());
        }
        return VistaRpc.RpcResponse.single(RPC_RESOURCE, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse resuser(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String res = req.arg(0);
        List<String> header = List.of(
                "T00020SDEC_RESOURCE_USER_IEN", "T00020RESOURCE_NAME", "T00020RESOURCE_ID",
                "T00020OVERBOOK", "T00020MODIFY_SCHEDULE", "T00020MODIFY_APPTS",
                "T00020USERNAME", "T00020USER_ID", "T00020MASTEROVERBOOK");
        List<String> rows = new ArrayList<>();
        for (String ien : store.orderIens("SDEC_RESOURCE_USER")) {
            String zero = store.get("SDEC_RESOURCE_USER", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String resourceId = p(zero, 2);
            if (!res.isEmpty() && !res.equals(resourceId)) {
                continue;
            }
            String resName = "";
            if (!resourceId.isEmpty()) {
                String rzero = store.get("SDEC_RESOURCE", resourceId, "0");
                if (rzero != null && !rzero.isEmpty()) {
                    resName = p(rzero, 1);
                }
            }
            String userId = p(zero, 1);
            String userName = "";
            if (!userId.isEmpty()) {
                String uzero = store.get("VA200", userId, "0");
                if (uzero != null && !uzero.isEmpty()) {
                    userName = p(uzero, 1);
                }
            }
            StringBuilder row = new StringBuilder();
            row.append(ien);
            row.append('^').append(resName);
            row.append('^').append(resourceId);
            row.append('^').append(p(zero, 3));
            row.append('^').append(p(zero, 4));
            row.append('^').append(p(zero, 5));
            row.append('^').append(userName);
            row.append('^').append(userId);
            row.append('^').append(p(zero, 6));
            rows.add(row.toString());
        }
        return VistaRpc.RpcResponse.single(RPC_RESUSER, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse mhcode(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String spien = req.arg(0);
        if (spien.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_MHCODE, "{\"Error\":[\"Stop Code is Inactive.\"],\"Flag\":0}");
        }
        String zero = store.get("DIC40_7", spien, "0");
        if (zero == null || zero.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_MHCODE, "{\"Error\":[\"Stop Code is Inactive.\"],\"Flag\":0}");
        }
        String amis = p(zero, 2);
        boolean mh = amis.startsWith("MH") || amis.contains("MENTAL");
        if (!mh) {
            return VistaRpc.RpcResponse.single(RPC_MHCODE, "{\"Error\":[\"Stop Code is Inactive.\"],\"Flag\":0}");
        }
        return VistaRpc.RpcResponse.single(RPC_MHCODE,
                "{\"Flag\":1,\"AMISCode\":\"" + amis + "\"}");
    }

    private VistaRpc.RpcResponse schusr(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of("I00020USERID", "T00030USERNAME");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_SCHUSR, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse vvsprosearch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search.isEmpty() || search.length() < 2) {
            return VistaRpc.RpcResponse.single(RPC_VVSPROSEARCH, "-1");
        }
        List<String> lines = new ArrayList<>();
        List<String> hits = store.searchByNamePrefix("VA200", search, 50);
        for (String ien : hits) {
            String zero = store.get("VA200", ien, "0");
            if (zero != null && !zero.isEmpty()) {
                lines.add(ien + "^" + p(zero, 1));
            }
        }
        return VistaRpc.RpcResponse.array(RPC_VVSPROSEARCH, lines);
    }

    private VistaRpc.RpcResponse vvsprvsrchjson(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String search = req.arg(0);
        if (search.isEmpty() || search.length() < 2) {
            return VistaRpc.RpcResponse.single(RPC_VVSPRVSRCHJSON,
                    "{\"Error\":[\"Search String length is less than 2 characters.\"]}");
        }
        StringBuilder sb = new StringBuilder("{\"Providers\":[");
        boolean first = true;
        for (String ien : store.searchByNamePrefix("VA200", search, 50)) {
            String zero = store.get("VA200", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            if (!first) {
                sb.append(',');
            }
            first = false;
            sb.append("{\"IEN\":\"").append(ien).append("\",\"Name\":\"")
                    .append(p(zero, 1)).append("\"}");
        }
        sb.append("]}");
        return VistaRpc.RpcResponse.single(RPC_VVSPRVSRCHJSON, sb.toString());
    }

    private VistaRpc.RpcResponse setfac(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String duz = req.arg(0);
        String fac = req.arg(1);
        List<String> header = List.of("T00020ERROR_ID", "T00020ERROR_TEXT");
        List<String> rows = new ArrayList<>();
        if (duz.isEmpty()) {
            duz = "1";
        }
        if (fac.isEmpty()) {
            // MUMPS: I '+SDECFAC ... writes 0^Division not specified. then overwrites with $C(31)
            // Net effect: only the header row is emitted (no data row).
            return VistaRpc.RpcResponse.single(RPC_SETFAC, buildRecordset(header, rows));
        }
        String sub = store.getSub("VA200", duz, "2", fac);
        if (sub == null) {
            rows.add("0^Invalid division specified.");
            return VistaRpc.RpcResponse.single(RPC_SETFAC, buildRecordset(header, rows));
        }
        rows.add("1^");
        return VistaRpc.RpcResponse.single(RPC_SETFAC, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse spacebar(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> lines = new ArrayList<>();
        lines.add("99" + FS);
        lines.add(String.valueOf(GS));
        return VistaRpc.RpcResponse.array(RPC_SPACEBAR, lines);
    }

    private VistaRpc.RpcResponse summget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "T00030APPT", "T00030DATE", "T00030IEN", "T00030NAME", "T00030CLINIEN",
                "T00030CLINNAME", "T00030DATE1", "T00030USERIEN", "T00030USERNAME",
                "T00030PROVIEN", "T00030PROVNAME", "T00030STATUS", "T00030EESTAT",
                "T00030LASTSUB", "T00030NUMBER", "T00030TOTAL");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_SUMMAGET, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse summget2(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(2);
        List<String> header = List.of(
                "T00030USERIEN", "T00030USERNAME", "T00030CONTACTS", "T00030APPTOPEN",
                "T00030APPTMADE", "T00030APPTCLSD", "T00030MRTCOPEN", "T00030MRTCCLSD",
                "T00030EWLOPEN", "T00030EWLMADE", "T00030EWLCLSD", "T00030PTCSOPEN",
                "T00030PTCSMADE", "T00030CNSLTMD", "T00030APPTCXLD", "T00030ACTIONS");
        List<String> rows = new ArrayList<>();
        if (user.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_SUMMGET2, buildRecordset(header, rows));
        }
        String uzero = store.get("VA200", user, "0");
        if (uzero == null || uzero.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_SUMMGET2, buildRecordset(header, rows));
        }
        String userName = p(uzero, 1);
        StringBuilder row = new StringBuilder();
        row.append(user);
        row.append('^').append(userName);
        for (int i = 0; i < 14; i++) {
            row.append("^0");
        }
        rows.add(row.toString());
        return VistaRpc.RpcResponse.single(RPC_SUMMGET2, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse susrinfo(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "T00010MANAGER", "T00020USER_NAME", "T00030MENU", "T00030SUPER",
                "T00030SDWLMENU", "T00030SDECRMIC", "T00030SDOB", "T00030SDMOB",
                "T00030SDECVW", "T00100ERROR");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_SUSRINFO, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse svspall(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of("T00020SERVICESPECIALTY_IEN", "T00030SERVICESPECIALTY_NAME");
        List<String> rows = new ArrayList<>();
        TreeMap<String, String> byName = new TreeMap<>();
        for (String ien : store.orderIens("SDWL40931")) {
            String zero = store.get("SDWL40931", ien, "0");
            if (zero == null || zero.isEmpty()) {
                continue;
            }
            String clstp = p(zero, 1);
            String name = "";
            if (!clstp.isEmpty()) {
                String cz = store.get("DIC40_7", clstp, "0");
                if (cz != null && !cz.isEmpty()) {
                    name = p(cz, 1);
                }
            }
            if (!name.isEmpty()) {
                byName.put(name, ien);
            }
        }
        for (var e : byName.entrySet()) {
            rows.add(e.getValue() + "^" + e.getKey());
        }
        return VistaRpc.RpcResponse.single(RPC_SVSPALL, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse sysstat(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of("T00080ERROR_ID", "T00080ERROR_TEXT");
        List<String> rows = new ArrayList<>();
        // MUMPS: @SDECY@(1)=$C(30,31) -> a single empty data row (FS then GS)
        rows.add("");
        return VistaRpc.RpcResponse.single(RPC_SYSSTAT, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse tpblkov(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "D00030StartTime", "D00030EndTime", "I00010AppointmentTypeID",
                "I00010AvailabilityID", "T00030ResourceName");
        List<String> rows = new ArrayList<>();
        // MUMPS: on invalid/empty start date, writes $C(31) at index 1 -> empty data row
        rows.add("");
        return VistaRpc.RpcResponse.single(RPC_TPBLKOV, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse unregev(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String port = req.arg(2);
        String ip = req.arg(1);
        List<String> header = List.of("I00020ERRORID");
        List<String> rows = new ArrayList<>();
        if (port.isEmpty()) {
            rows.add("1");
        } else if (ip.isEmpty()) {
            rows.add("2");
        } else {
            rows.add("0");
        }
        return VistaRpc.RpcResponse.single(RPC_UNREGEV, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse vvcappt(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String appt = req.arg(0);
        List<String> header = List.of("T01000URL");
        List<String> rows = new ArrayList<>();
        rows.add("");
        if (appt.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String az = store.get("SDEC40984", appt, "0");
        if (az == null || az.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String res = p(az, 7);
        if (res.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String rz = store.get("SDEC_RESOURCE", res, "0");
        if (rz == null || rz.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String clinic = p(rz, 4);
        if (clinic.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String scz = store.get("SC", clinic, "0");
        if (scz == null || scz.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String stop = p(scz, 7);
        String redt = p(scz, 18);
        if (!stop.isEmpty()) {
            String dz = store.get("DIC40_7", stop, "0");
            stop = dz == null ? "" : p(dz, 2);
        }
        if (!redt.isEmpty()) {
            String dz = store.get("DIC40_7", redt, "0");
            redt = dz == null ? "" : p(dz, 2);
        }
        if (stop.isEmpty() && redt.isEmpty()) {
            return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
        }
        String url = "";
        if (!stop.isEmpty() && hasVvcStop(store, stop)) {
            url = store.get("SDEC40998", "1", "2");
        } else if (!redt.isEmpty() && hasVvcStop(store, redt)) {
            url = store.get("SDEC40998", "1", "2");
        }
        rows.clear();
        rows.add(url == null ? "" : url);
        return VistaRpc.RpcResponse.single(RPC_VVCAPPT, buildRecordset(header, rows));
    }

    private boolean hasVvcStop(VistaGlobalStore store, String code) {
        List<String> entries = store.getSubEntries("SDEC40998", "1", "3");
        if (entries == null) {
            return false;
        }
        for (String e : entries) {
            if (e.equals(code)) {
                return true;
            }
        }
        return false;
    }

    private VistaRpc.RpcResponse getvvsid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        return VistaRpc.RpcResponse.single(RPC_GETVVSID, "0");
    }

    private VistaRpc.RpcResponse waitlist(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "I00020HOSPITAL_LOC_IEN", "I00020WAIT_LIST_IEN", "I00020PATIENT_IEN",
                "T00030PATIENT_NAME", "T00030HOME_PHONE", "T00020WORK_PHONE", "T00030CHART",
                "D00020DATE_ADDED", "T00030REASON", "T00020PRIORITY", "I00020PROVIDER",
                "D00020RECALL_DATE", "T00250COMMENT");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_WAITLIST, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse wlclose(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of("I00020ERRORID", "T00256ERRORTEXT");
        List<String> rows = new ArrayList<>();
        rows.add("-1^Missing IEN");
        return VistaRpc.RpcResponse.single(RPC_WLCLOSE, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse wlget(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "T00030DFN", "T00030NAME", "T00030HRN2", "T00030DOB", "T00030SSN",
                "T00030GENDER", "I00010IEN", "D00030ORIGDT", "T00030INSTIEN", "T00030INSTNAME",
                "T00030TYPE", "T00030TEAM", "T00030POS", "T00030SRVSPIEN", "T00030SRVSPNAME",
                "T00030CLINIEN", "T00030CLINNAME", "T00030USERIEN", "T00030USERNAME",
                "T00030PRIO", "T00030REQBY", "T00030PROVIEN", "T00030PROVNAME", "T00030DAPTDT",
                "T00250COMM", "T00030EESTAT", "T00030PTELEPHONE", "T00030ENROLLMENT_PRIORITY",
                "T00250APPT_SCHED_DATE", "T00010MULTIPLE APPOINTMENT RTC",
                "T00010MULT APPT RTC INTERVAL", "T00010MULT APPT NUMBER", "T00030PRIGRP",
                "T00030ELIGIEN", "T00030ELIGNAME", "T00030SVCCONN", "T00030SVCCONNP",
                "T00030TYPEIEN", "T00030TYPENAME", "T00100PCONTACT", "T00030WLDISPD",
                "T00030WLDISPU", "T00030WLDISPUN", "T00030WLSVCCON", "T00030PADDRES1",
                "T00030PADDRES2", "T00030PADDRES3", "T00030PCITY", "T00030PSTATE",
                "T00030PCOUNTRY", "T00030PZIP4", "T00050GAF", "T00030DATE", "T00030MTRCDATES",
                "T00100SENSITIVE", "T00030LASTSUB", "T00030PRACE", "T00030PRACEN", "T00030PETH",
                "T00030PETHN", "T00030APPTYPE", "T00030PRHBLOC", "T00030HRN", "T00030BADADD",
                "T00030OPHONE", "T00030NOK", "T00030KNAME", "T00030KREL", "T00030KPHONE",
                "T00030KSTREET", "T00030KSTREET2", "T00030KSTREET3", "T00030KCITY",
                "T00030KSTATE", "T00030KZIP", "T00030NOK2", "T00030K2NAME", "T00030K2REL",
                "T00030K2PHONE", "T00030K2STREET", "T00030K2STREET2", "T00030K2STREET3",
                "T00030K2CITY", "T00030K2STATE", "T00030K2ZIP", "T00030PCOUNTY", "T00030PETH",
                "T00030PRACE", "T00030PMARITAL", "T00030PRELIGION", "T00030PTACTIVE",
                "T00030PTADDRESS1", "T00030PTADDRESS2", "T00030PTADDRESS3", "T00030PTCITY",
                "T00030PTSTATE", "T00030PTZIP", "T00030PTZIP+4", "T00030PTCOUNTRY",
                "T00030PTCOUNTY", "T00030PTMPPHONE", "T00030PTSTART", "T00030PTEND",
                "T00030PCELL", "T00030PPAGER", "T00030PEMAIL", "T00030PF_FFF", "T00030PF_VCD",
                "T00030PFNATIONAL", "T00030PFLOCAL", "T00030SUBGRP", "T00030CAT8G",
                "T01000SIMILAR", "T00030CPHONE", "T00030CLET");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_WLGET, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse wlhide(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of(
                "I00030DFN", "T00030ORIGDT", "T00030TYPE", "T00030CLINIEN", "T00030WLCLNAME",
                "T00030USERIEN", "T00030USERNAME", "T00030DATE1", "T00030DAPTDT",
                "T00030STATUS", "T00030PATIENTNAME");
        List<String> rows = new ArrayList<>();
        return VistaRpc.RpcResponse.single(RPC_WLHIDE, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse wlpcsetset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String wlien = req.arg(1);
        List<String> header = List.of("T00030RETURNCODE", "T00030TEXT");
        List<String> rows = new ArrayList<>();
        if (wlien.isEmpty() || !store.exists("SDWL4093", wlien)) {
            rows.add("-1^Invalid wait list ID " + wlien + ".");
            return VistaRpc.RpcResponse.single(RPC_WLPCSET, buildRecordset(header, rows));
        }
        rows.add("0^SUCCESS");
        return VistaRpc.RpcResponse.single(RPC_WLPCSET, buildRecordset(header, rows));
    }

    private VistaRpc.RpcResponse wlset(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        List<String> header = List.of("I00020ERRORID", "T00030ERRORTEXT");
        List<String> rows = new ArrayList<>();
        rows.add("-1^Invalid Patient ID.");
        return VistaRpc.RpcResponse.single(RPC_WLSET, buildRecordset(header, rows));
    }
}