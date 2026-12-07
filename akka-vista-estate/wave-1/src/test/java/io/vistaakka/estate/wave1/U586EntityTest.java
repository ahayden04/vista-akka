package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class U586EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForU586() {
    var testKit = EventSourcedTestKit.of("va-east-586", U586Entity::new);

    var typed = new U586Entity.PrimaryRecord("1001", "va-east", "17.9001", "VAL_NAME", Map.of("station", "500"));
    var r1 = testKit.method(U586Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(U586Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(U586Entity::recordRpcCall)
        .invoke(new U586Entity.RpcCommand("utMUNIT-TEST GROUP LOAD", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("%u");
    assertThat(state.packageIen()).isEqualTo(586);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(U586Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-586", U586Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME");
    var r = testKit.method(U586Entity::ingestRawFileManNodes)
        .invoke(new U586Entity.RawFileManNodeCommand("17.9001", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-586", U586Entity::new);
    var res = testKit.method(U586Entity::upsertRecord)
        .invoke(new U586Entity.RecordEntry("17.9001", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
