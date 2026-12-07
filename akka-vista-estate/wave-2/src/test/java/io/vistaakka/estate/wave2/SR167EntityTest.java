package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SR167EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSR167() {
    var testKit = EventSourcedTestKit.of("va-east-167", SR167Entity::new);

    var typed = new SR167Entity.PrimaryRecord("1001", "va-east", "131.8", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(SR167Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SR167Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SR167Entity::recordRpcCall)
        .invoke(new SR167Entity.RpcCommand("SR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SR");
    assertThat(state.packageIen()).isEqualTo(167);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SR167Entity.FILE_SCHEMAS.size()).isEqualTo(40);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-167", SR167Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204");
    var r = testKit.method(SR167Entity::ingestRawFileManNodes)
        .invoke(new SR167Entity.RawFileManNodeCommand("131.8", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.utilizationDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-167", SR167Entity::new);
    var res = testKit.method(SR167Entity::upsertRecord)
        .invoke(new SR167Entity.RecordEntry("131.8", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
