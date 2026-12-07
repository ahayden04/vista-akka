package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NURX146EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNURX146() {
    var testKit = EventSourcedTestKit.of("va-east-146", NURX146Entity::new);

    var typed = new NURX146Entity.PrimaryRecord("1001", "va-east", "120.5", "3261204", "101", "101", "3261204", "101", "101", "VAL_RATE", "VAL_SUPPLEMENTALO2", "1", "101", Map.of("station", "500"));
    var r1 = testKit.method(NURX146Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NURX146Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NURX146Entity::recordRpcCall)
        .invoke(new NURX146Entity.RpcCommand("NURX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NURX");
    assertThat(state.packageIen()).isEqualTo(146);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NURX146Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-146", NURX146Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^3261204^101^101^^VAL_RATE^^VAL_SUPPLEMENTALO2");
    var r = testKit.method(NURX146Entity::ingestRawFileManNodes)
        .invoke(new NURX146Entity.RawFileManNodeCommand("120.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTimeVitalsTaken()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.vitalType()).isEqualTo("101");
    assertThat(parsed.dateTimeVitalsEntered()).isEqualTo("3261204");
    assertThat(parsed.hospitalLocation()).isEqualTo("101");
    assertThat(parsed.enteredBy()).isEqualTo("101");
    assertThat(parsed.rate()).isEqualTo("VAL_RATE");
    assertThat(parsed.supplementalO2()).isEqualTo("VAL_SUPPLEMENTALO2");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-146", NURX146Entity::new);
    var res = testKit.method(NURX146Entity::upsertRecord)
        .invoke(new NURX146Entity.RecordEntry("120.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
