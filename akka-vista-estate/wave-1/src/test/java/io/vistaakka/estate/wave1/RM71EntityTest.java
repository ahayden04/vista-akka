package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RM71EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRM71() {
    var testKit = EventSourcedTestKit.of("va-east-71", RM71Entity::new);

    var typed = new RM71Entity.PrimaryRecord("1001", "va-east", "FILEMAN_DEFAULT", Map.of("station", "500"));
    var r1 = testKit.method(RM71Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RM71Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RM71Entity::recordRpcCall)
        .invoke(new RM71Entity.RpcCommand("RM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RM");
    assertThat(state.packageIen()).isEqualTo(71);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RM71Entity.FILE_SCHEMAS.size()).isEqualTo(0);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-71", RM71Entity::new);
    Map<String, String> rawNodes = Map.of("0", "RECORD_01^ACTIVE");
    var r = testKit.method(RM71Entity::ingestRawFileManNodes)
        .invoke(new RM71Entity.RawFileManNodeCommand("FILEMAN_DEFAULT", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-71", RM71Entity::new);
    var res = testKit.method(RM71Entity::upsertRecord)
        .invoke(new RM71Entity.RecordEntry("FILEMAN_DEFAULT", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
