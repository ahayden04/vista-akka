package io.vistaakka.estate.common;

import java.util.Set;

/**
 * Contract for every translated MUMPS -> Akka Java VistA RPC service shard.
 */
public interface VistaRpcService {
  String packagePrefix();
  int packageIen();
  Set<String> supportedRpcs();
  VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store);
}
