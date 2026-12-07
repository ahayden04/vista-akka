package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SDYM379EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSDYM379() {
    var testKit = EventSourcedTestKit.of("va-east-379", SDYM379Entity::new);

    var typed = new SDYM379Entity.PrimaryRecord("1001", "va-east", "40.1", "101", Map.of("station", "500"));
    var r1 = testKit.method(SDYM379Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SDYM379Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SDYM379Entity::recordRpcCall)
        .invoke(new SDYM379Entity.RpcCommand("SDYM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SDYM");
    assertThat(state.packageIen()).isEqualTo(379);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SDYM379Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-379", SDYM379Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101");
    var r = testKit.method(SDYM379Entity::ingestRawFileManNodes)
        .invoke(new SDYM379Entity.RawFileManNodeCommand("40.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-379", SDYM379Entity::new);
    var res = testKit.method(SDYM379Entity::upsertRecord)
        .invoke(new SDYM379Entity.RecordEntry("40.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
