package io.vistaakka.estate.wave4;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NURQ505EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNURQ505() {
    var testKit = EventSourcedTestKit.of("va-east-505", NURQ505Entity::new);

    var typed = new NURQ505Entity.PrimaryRecord("1001", "va-east", "217.3", "VAL_FREQUENCY", Map.of("station", "500"));
    var r1 = testKit.method(NURQ505Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NURQ505Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NURQ505Entity::recordRpcCall)
        .invoke(new NURQ505Entity.RpcCommand("NURQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NURQ");
    assertThat(state.packageIen()).isEqualTo(505);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NURQ505Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-505", NURQ505Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_FREQUENCY");
    var r = testKit.method(NURQ505Entity::ingestRawFileManNodes)
        .invoke(new NURQ505Entity.RawFileManNodeCommand("217.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.frequency()).isEqualTo("VAL_FREQUENCY");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-505", NURQ505Entity::new);
    var res = testKit.method(NURQ505Entity::upsertRecord)
        .invoke(new NURQ505Entity.RecordEntry("217.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
