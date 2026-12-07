package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class BPS553EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForBPS553() {
    var testKit = EventSourcedTestKit.of("va-east-553", BPS553Entity::new);

    var typed = new BPS553Entity.PrimaryRecord("1001", "va-east", "9002313.93", "VAL_CODE", "VAL_EXPLANATION", Map.of("station", "500"));
    var r1 = testKit.method(BPS553Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(BPS553Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(BPS553Entity::recordRpcCall)
        .invoke(new BPS553Entity.RpcCommand("BPS TAS CLAIM DATA EXTRACT", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("BPS");
    assertThat(state.packageIen()).isEqualTo(553);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(BPS553Entity.FILE_SCHEMAS.size()).isEqualTo(44);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-553", BPS553Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CODE^VAL_EXPLANATION");
    var r = testKit.method(BPS553Entity::ingestRawFileManNodes)
        .invoke(new BPS553Entity.RawFileManNodeCommand("9002313.93", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.explanation()).isEqualTo("VAL_EXPLANATION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-553", BPS553Entity::new);
    var res = testKit.method(BPS553Entity::upsertRecord)
        .invoke(new BPS553Entity.RecordEntry("9002313.93", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
