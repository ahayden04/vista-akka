package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class ORRC545S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "ORRC";
    }

    @Override
    public int packageIen() {
        return 545;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of(
                "ORRC SYSID",
                "ORRCQLPT PTDEMOS",
                "ORRCQLPT PTDFN");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "ORRC SYSID" -> sysid(req, store);
            case "ORRCQLPT PTDEMOS" -> ptdemos(req, store);
            case "ORRCQLPT PTDFN" -> ptdfn(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "not supported");
        };
    }

    // SYS^ORRCLNP - determine if current system is PROD or TEST
    private VistaRpc.RpcResponse sysid(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String prod = store.get("XTV898951", "1", "0");
        String flag = VistaGlobalStore.pieceOf(prod == null ? "" : prod, "^", 1);
        int val = 0;
        if (flag != null && !flag.isEmpty()) {
            try {
                val = Integer.parseInt(flag.trim());
            } catch (NumberFormatException e) {
                val = 0;
            }
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), String.valueOf(val));
    }

    // PTDEMOS^ORRCQLPT - return patient demographics: <dfn>^<name>^<ssn>^<dob>^<age>
    // ORY=DFN_U_VADM(1)_U_VA("PID")_U_$$FMTHL7^XLFDT(+VADM(3))_U_VADM(4)
    private VistaRpc.RpcResponse ptdemos(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String dfn = req.arg(0);
        if (dfn == null || dfn.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String ien = dfn.trim();
        if (!store.exists("DPT", ien)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String zero = store.get("DPT", ien, "0");
        if (zero == null) {
            zero = "";
        }
        // VADM(1) = name (piece 1)
        String name = VistaGlobalStore.pieceOf(zero, "^", 1);
        if (name == null) {
            name = "";
        }
        // VA("PID") = SSN (piece 9), formatted with dashes (XXX-XX-XXXX)
        String ssnRaw = VistaGlobalStore.pieceOf(zero, "^", 9);
        String ssn = formatSsn(ssnRaw);
        // VADM(3) = DOB in FM format (piece 3)
        String dobFm = VistaGlobalStore.pieceOf(zero, "^", 3);
        // $$FMTHL7^XLFDT -> YYYYMMDD
        String dob = fmthl7(dobFm);
        // VADM(4) = age (piece 4)
        String age = VistaGlobalStore.pieceOf(zero, "^", 4);
        if (age == null) {
            age = "";
        }
        String out = ien + "^" + name + "^" + ssn + "^" + dob + "^" + age;
        return VistaRpc.RpcResponse.single(req.rpcName(), out);
    }

    // Format SSN as XXX-XX-XXXX (VADPT VA("PID") format)
    private String formatSsn(String ssnRaw) {
        if (ssnRaw == null) {
            return "";
        }
        String digits = ssnRaw.replace("-", "").trim();
        if (digits.isEmpty()) {
            return "";
        }
        if (digits.length() == 9) {
            return digits.substring(0, 3) + "-" + digits.substring(3, 5) + "-" + digits.substring(5);
        }
        return ssnRaw;
    }

    // $$FMTHL7^XLFDT - convert FM date to HL7 (YYYYMMDD)
    private String fmthl7(String fmDate) {
        if (fmDate == null || fmDate.isEmpty()) {
            return "";
        }
        try {
            long fm = Long.parseLong(fmDate.trim());
            if (fm <= 0) {
                return "";
            }
            java.time.LocalDate d = java.time.LocalDate.of(1840, 12, 31).plusDays(fm);
            return String.format("%04d%02d%02d", d.getYear(), d.getMonthValue(), d.getDayOfMonth());
        } catch (NumberFormatException e) {
            return "";
        }
    }

    // PTDFN^ORRCQLPT - return DFN given a report line identifier
    private VistaRpc.RpcResponse ptdfn(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String id = req.arg(0);
        if (id == null || id.isEmpty()) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        String type = VistaGlobalStore.pieceOf(id, ":", 1);
        String ien = VistaGlobalStore.pieceOf(id, ":", 2);
        String dfn = "";
        if ("ORD".equals(type) || "CST".equals(type)) {
            String zero = store.get("OR100", ien, "0");
            dfn = VistaGlobalStore.pieceOf(zero == null ? "" : zero, "^", 2);
        } else if ("DOC".equals(type)) {
            String zero = store.get("TIU8925", ien, "0");
            dfn = VistaGlobalStore.pieceOf(zero == null ? "" : zero, "^", 2);
        } else if ("PTC".equals(type)) {
            dfn = ien;
        }
        if (dfn == null) {
            dfn = "";
        }
        dfn = dfn.trim();
        if (dfn.isEmpty() || "0".equals(dfn)) {
            return VistaRpc.RpcResponse.single(req.rpcName(), "");
        }
        return VistaRpc.RpcResponse.single(req.rpcName(), dfn);
    }
}