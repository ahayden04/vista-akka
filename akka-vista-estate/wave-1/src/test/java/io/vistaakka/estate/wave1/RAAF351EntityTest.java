package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RAAF351EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRAAF351() {
    var testKit = EventSourcedTestKit.of("va-east-351", RAAF351Entity::new);

    var typed = new RAAF351Entity.PrimaryRecord("1001", "va-east", "70", "101", "O", "101", "VAL_NARRATIVE", "Y", Map.of("station", "500"));
    var r1 = testKit.method(RAAF351Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RAAF351Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RAAF351Entity::recordRpcCall)
        .invoke(new RAAF351Entity.RpcCommand("RAAF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RAAF");
    assertThat(state.packageIen()).isEqualTo(351);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RAAF351Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-351", RAAF351Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^^^O^^101");
    var r = testKit.method(RAAF351Entity::ingestRawFileManNodes)
        .invoke(new RAAF351Entity.RawFileManNodeCommand("70", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-351", RAAF351Entity::new);
    var res = testKit.method(RAAF351Entity::upsertRecord)
        .invoke(new RAAF351Entity.RecordEntry("70", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
