package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NURA255EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNURA255() {
    var testKit = EventSourcedTestKit.of("va-east-255", NURA255Entity::new);

    var typed = new NURA255Entity.PrimaryRecord("1001", "va-east", "211.2", "VAL_GRADESTEP", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(NURA255Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NURA255Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NURA255Entity::recordRpcCall)
        .invoke(new NURA255Entity.RpcCommand("NURA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NURA");
    assertThat(state.packageIen()).isEqualTo(255);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NURA255Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-255", NURA255Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_GRADESTEP^42.0");
    var r = testKit.method(NURA255Entity::ingestRawFileManNodes)
        .invoke(new NURA255Entity.RawFileManNodeCommand("211.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.gradeStep()).isEqualTo("VAL_GRADESTEP");
    assertThat(parsed.gradeStepSalary()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-255", NURA255Entity::new);
    var res = testKit.method(NURA255Entity::upsertRecord)
        .invoke(new NURA255Entity.RecordEntry("211.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
