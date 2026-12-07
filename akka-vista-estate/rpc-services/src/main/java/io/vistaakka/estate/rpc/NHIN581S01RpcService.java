package io.vistaakka.estate.rpc;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class NHIN581S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "NHIN";
    }

    @Override
    public int packageIen() {
        return 581;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("NHIN GET VISTA DATA");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "NHIN GET VISTA DATA" -> getVistaData(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse getVistaData(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        String dfnArg = req.arg(0);
        String type = req.arg(1);
        String startArg = req.arg(2);
        String stopArg = req.arg(3);
        String maxArg = req.arg(4);
        String id = req.arg(5);

        // parse & validate input parameters
        long icn = parseIcn(dfnArg);
        long dfn = parseDfn(dfnArg);
        if (dfn < 1) {
            dfn = icn;
        }
        if (dfn < 1 || !store.exists("DPT", Long.toString(dfn))) {
            return VistaRpc.RpcResponse.array(rpc, List.of("<error code='1' dfn='" + dfn + "' />"));
        }
        if (type == null || type.isEmpty()) {
            type = "ALL";
        }
        long start = parseLong(startArg, 1410101L);
        long stop = parseLong(stopArg, 9999998L);
        long max = parseLong(maxArg, 9999L);
        if (start > 0 && stop > 0 && stop < start) {
            long tmp = start;
            start = stop;
            stop = tmp;
        }
        if (stop > 0 && stopArg != null && !stopArg.isEmpty() && stopArg.indexOf('.') < 0) {
            stop = stop * 100L + 24L;
        }
        if (id == null) {
            id = "";
        }

        List<String> out = new ArrayList<>();
        out.add("<results>");
        String[] types = type.split(";", -1);
        for (String t : types) {
            if (t == null || t.isEmpty()) {
                continue;
            }
            String rtn = resolveRtn(t);
            if (rtn == null) {
                continue;
            }
            appendType(out, rtn, dfn, start, stop, max, id, store);
        }
        out.add("</results>");
        return VistaRpc.RpcResponse.array(rpc, out);
    }

    private void appendType(List<String> out, String rtn, long dfn, long start, long stop,
                            long max, String id, VistaGlobalStore store) {
        switch (rtn) {
            case "ALL" -> {
                out.add("<all dfn='" + dfn + "' />");
            }
            case "DEM" -> {
                String name = store.get("DPT", Long.toString(dfn), "0");
                if (name != null && !name.isEmpty()) {
                    out.add("<demographics name='" + escape(name) + "' />");
                }
            }
            case "LAB" -> {
                List<String> iens = store.orderIens("VA200");
                int count = 0;
                for (String ien : iens) {
                    if (count >= max) {
                        break;
                    }
                    String val = store.get("VA200", ien, "0");
                    if (val != null && !val.isEmpty()) {
                        out.add("<lab ien='" + escape(ien) + "' value='" + escape(val) + "' />");
                        count++;
                    }
                }
            }
            case "MED" -> {
                List<String> iens = store.orderIens("PSRX");
                int count = 0;
                for (String ien : iens) {
                    if (count >= max) {
                        break;
                    }
                    String val = store.get("PSRX", ien, "0");
                    if (val != null && !val.isEmpty()) {
                        out.add("<med ien='" + escape(ien) + "' value='" + escape(val) + "' />");
                        count++;
                    }
                }
            }
            case "CONS" -> {
                List<String> iens = store.orderIens("GMR1208");
                int count = 0;
                for (String ien : iens) {
                    if (count >= max) {
                        break;
                    }
                    String val = store.get("GMR1208", ien, "0");
                    if (val != null && !val.isEmpty()) {
                        out.add("<consult ien='" + escape(ien) + "' value='" + escape(val) + "' />");
                        count++;
                    }
                }
            }
            default -> {
                // unknown type: no output
            }
        }
    }

    private String resolveRtn(String type) {
        return switch (type) {
            case "ALL" -> "ALL";
            case "DEM" -> "DEM";
            case "LAB" -> "LAB";
            case "MED" -> "MED";
            case "CONS" -> "CONS";
            default -> null;
        };
    }

    private long parseIcn(String dfnArg) {
        if (dfnArg == null || dfnArg.isEmpty()) {
            return 0L;
        }
        int semi = dfnArg.indexOf(';');
        String part = semi >= 0 ? dfnArg.substring(semi + 1) : "";
        return parseLong(part, 0L);
    }

    private long parseDfn(String dfnArg) {
        if (dfnArg == null || dfnArg.isEmpty()) {
            return 0L;
        }
        int semi = dfnArg.indexOf(';');
        String part = semi >= 0 ? dfnArg.substring(0, semi) : dfnArg;
        return parseLong(part, 0L);
    }

    private long parseLong(String s, long dflt) {
        if (s == null || s.isEmpty()) {
            return dflt;
        }
        try {
            return Long.parseLong(s.trim());
        } catch (NumberFormatException e) {
            return dflt;
        }
    }

    private String escape(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
                .replace("'", "&apos;").replace("\"", "&quot;");
    }
}