package io.vistaakka.estate.rpc;

import java.util.List;
import java.util.Set;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;

public final class LHS590S01RpcService implements VistaRpcService {

    @Override
    public String packagePrefix() {
        return "LHS";
    }

    @Override
    public int packageIen() {
        return 590;
    }

    @Override
    public Set<String> supportedRpcs() {
        return Set.of("LHS CHECK OPTION ACCESS");
    }

    @Override
    public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String rpc = req.rpcName();
        if (rpc == null) {
            return VistaRpc.RpcResponse.unsupported("", "null rpc name");
        }
        return switch (rpc) {
            case "LHS CHECK OPTION ACCESS" -> checkOptionAccess(req, store);
            default -> VistaRpc.RpcResponse.unsupported(rpc, "RPC not implemented");
        };
    }

    private VistaRpc.RpcResponse checkOptionAccess(VistaRpc.RpcRequest req, VistaGlobalStore store) {
        String user = req.arg(0);
        String option = req.arg(1);
        if (user == null || user.isEmpty()) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "-1");
        }
        if (option == null || option.isEmpty()) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "-3");
        }
        if (!store.exists("VA200", user)) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "-1");
        }
        String accessCode = store.piece("VA200", user, "0", 3);
        String termination = store.piece("VA200", user, "0", 9);
        if ((accessCode == null || accessCode.isEmpty())
                || (termination != null && !termination.isEmpty())) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "-2");
        }
        String optionIen = resolveOptionIen(store, option);
        if (optionIen == null) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "-3");
        }
        String primaryMenu = store.piece("VA200", user, "0", 10);
        if (primaryMenu != null && !primaryMenu.isEmpty() && primaryMenu.equals(optionIen)) {
            return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "1^" + optionIen + "^^");
        }
        List<String> menus = store.orderIens("DIC49");
        if (menus != null) {
            for (String menuIen : menus) {
                if (menuIen == null || menuIen.isEmpty()) {
                    continue;
                }
                String menuOptions = store.get("DIC49", menuIen, "1");
                if (menuOptions != null && containsIen(menuOptions, optionIen)) {
                    return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS",
                            "2^" + optionIen + "^^");
                }
            }
        }
        return VistaRpc.RpcResponse.single("LHS CHECK OPTION ACCESS", "0");
    }

    private String resolveOptionIen(VistaGlobalStore store, String option) {
        if (option == null || option.isEmpty()) {
            return null;
        }
        if (isNumeric(option) && store.exists("DIC49", option)) {
            return option;
        }
        List<String> matches = store.searchByNamePrefix("DIC49", option, 1);
        if (matches != null && !matches.isEmpty()) {
            String first = matches.get(0);
            if (first != null && !first.isEmpty()) {
                return first;
            }
        }
        return null;
    }

    private boolean containsIen(String list, String ien) {
        if (list == null || ien == null) {
            return false;
        }
        String[] parts = list.split(",");
        for (String p : parts) {
            if (p != null && p.trim().equals(ien)) {
                return true;
            }
        }
        return false;
    }

    private boolean isNumeric(String s) {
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
}