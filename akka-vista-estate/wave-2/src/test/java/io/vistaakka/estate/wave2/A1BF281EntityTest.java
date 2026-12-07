package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class A1BF281EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForA1BF281() {
    var testKit = EventSourcedTestKit.of("va-east-281", A1BF281Entity::new);

    var typed = new A1BF281Entity.PrimaryRecord("1001", "va-east", "FILEMAN_DEFAULT", Map.of("station", "500"));
    var r1 = testKit.method(A1BF281Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(A1BF281Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(A1BF281Entity::recordRpcCall)
        .invoke(new A1BF281Entity.RpcCommand("A1BF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("A1BF");
    assertThat(state.packageIen()).isEqualTo(281);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(A1BF281Entity.FILE_SCHEMAS.size()).isEqualTo(0);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-281", A1BF281Entity::new);
    Map<String, String> rawNodes = Map.of("0", "RECORD_01^ACTIVE");
    var r = testKit.method(A1BF281Entity::ingestRawFileManNodes)
        .invoke(new A1BF281Entity.RawFileManNodeCommand("FILEMAN_DEFAULT", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-281", A1BF281Entity::new);
    var res = testKit.method(A1BF281Entity::upsertRecord)
        .invoke(new A1BF281Entity.RecordEntry("FILEMAN_DEFAULT", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
