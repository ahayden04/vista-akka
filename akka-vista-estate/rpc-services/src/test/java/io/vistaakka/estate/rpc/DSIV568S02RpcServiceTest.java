package io.vistaakka.estate.rpc;

import static org.assertj.core.api.Assertions.assertThat;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class DSIV568S02RpcServiceTest {
  @Test
  @Timeout(value = 3, unit = TimeUnit.SECONDS)
  void executesAllTranslatedRpcsSafelyAgainstSampleGlobals() {
    var svc = new DSIV568S02RpcService();
    assertThat(svc.packagePrefix()).isEqualTo("DSIV");
    assertThat(svc.supportedRpcs()).isNotEmpty();

    var store = new VistaGlobalStore(Map.of(
        "DPT", Map.of("101", Map.of(
            "0", "VETERAN,ELENA M^F^2650314^^^^^^666110101^^^^^1",
            "MPI", "1000000101V420101^1^1^^")),
        "VA200", Map.of("1", Map.of("0", "PROGRAMMER,ONE^EC^1")),
        "SC", Map.of("1", Map.of("0", "PRIMARY CARE CLINIC^C")),
        "DIC4", Map.of("500", Map.of("0", "VA BOSTON HEALTHCARE SYSTEM^MA"))));

    for (String rpc : svc.supportedRpcs()) {
      var req = new VistaRpc.RpcRequest(rpc, "va-east", "1", List.of("101", "1", ""), store.raw());
      var resp = svc.execute(req, store);
      assertThat(resp).isNotNull();
      assertThat(resp.rpcName()).isEqualTo(rpc);
      assertThat(resp.lines()).isNotNull();
    }
  }
}
