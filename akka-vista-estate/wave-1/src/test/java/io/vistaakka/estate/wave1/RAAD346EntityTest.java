package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RAAD346EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRAAD346() {
    var testKit = EventSourcedTestKit.of("va-east-346", RAAD346Entity::new);

    var typed = new RAAD346Entity.PrimaryRecord("1001", "va-east", "70", "101", "O", "101", "VAL_NARRATIVE", "Y", Map.of("station", "500"));
    var r1 = testKit.method(RAAD346Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RAAD346Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RAAD346Entity::recordRpcCall)
        .invoke(new RAAD346Entity.RpcCommand("RAAD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RAAD");
    assertThat(state.packageIen()).isEqualTo(346);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RAAD346Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-346", RAAD346Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^^^O^^101");
    var r = testKit.method(RAAD346Entity::ingestRawFileManNodes)
        .invoke(new RAAD346Entity.RawFileManNodeCommand("70", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.usualCategory()).isEqualTo("O");
    assertThat(parsed.userWhoEnteredPatient()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-346", RAAD346Entity::new);
    var res = testKit.method(RAAD346Entity::upsertRecord)
        .invoke(new RAAD346Entity.RecordEntry("70", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
