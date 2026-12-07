package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRS3262EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRS3262() {
    var testKit = EventSourcedTestKit.of("va-east-262", PRS3262Entity::new);

    var typed = new PRS3262Entity.PrimaryRecord("1001", "va-east", "455.1", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRS3262Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRS3262Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRS3262Entity::recordRpcCall)
        .invoke(new PRS3262Entity.RpcCommand("PRS3_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRS3");
    assertThat(state.packageIen()).isEqualTo(262);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRS3262Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-262", PRS3262Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0");
    var r = testKit.method(PRS3262Entity::ingestRawFileManNodes)
        .invoke(new PRS3262Entity.RawFileManNodeCommand("455.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.error()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-262", PRS3262Entity::new);
    var res = testKit.method(PRS3262Entity::upsertRecord)
        .invoke(new PRS3262Entity.RecordEntry("455.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
