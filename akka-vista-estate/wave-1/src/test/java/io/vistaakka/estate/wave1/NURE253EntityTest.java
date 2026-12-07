package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NURE253EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNURE253() {
    var testKit = EventSourcedTestKit.of("va-east-253", NURE253Entity::new);

    var typed = new NURE253Entity.PrimaryRecord("1001", "va-east", "212.4", "VAL_CLASSNAME", Map.of("station", "500"));
    var r1 = testKit.method(NURE253Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NURE253Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NURE253Entity::recordRpcCall)
        .invoke(new NURE253Entity.RpcCommand("NURE_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NURE");
    assertThat(state.packageIen()).isEqualTo(253);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NURE253Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-253", NURE253Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CLASSNAME");
    var r = testKit.method(NURE253Entity::ingestRawFileManNodes)
        .invoke(new NURE253Entity.RawFileManNodeCommand("212.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.className()).isEqualTo("VAL_CLASSNAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-253", NURE253Entity::new);
    var res = testKit.method(NURE253Entity::upsertRecord)
        .invoke(new NURE253Entity.RecordEntry("212.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
