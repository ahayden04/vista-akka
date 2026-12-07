package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ZZRV199EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForZZRV199() {
    var testKit = EventSourcedTestKit.of("va-east-199", ZZRV199Entity::new);

    var typed = new ZZRV199Entity.PrimaryRecord("1001", "va-east", "120.52", "VAL_QUALIFIER", "VAL_SYNONYM", "0", "VAL_VUID", Map.of("station", "500"));
    var r1 = testKit.method(ZZRV199Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ZZRV199Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ZZRV199Entity::recordRpcCall)
        .invoke(new ZZRV199Entity.RpcCommand("ZZRV_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ZZRV");
    assertThat(state.packageIen()).isEqualTo(199);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ZZRV199Entity.FILE_SCHEMAS.size()).isEqualTo(6);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-199", ZZRV199Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_QUALIFIER^VAL_SYNONYM");
    var r = testKit.method(ZZRV199Entity::ingestRawFileManNodes)
        .invoke(new ZZRV199Entity.RawFileManNodeCommand("120.52", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.qualifier()).isEqualTo("VAL_QUALIFIER");
    assertThat(parsed.synonym()).isEqualTo("VAL_SYNONYM");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-199", ZZRV199Entity::new);
    var res = testKit.method(ZZRV199Entity::upsertRecord)
        .invoke(new ZZRV199Entity.RecordEntry("120.52", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
