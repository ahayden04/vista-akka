package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBQL456EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBQL456() {
    var testKit = EventSourcedTestKit.of("va-east-456", IBQL456Entity::new);

    var typed = new IBQL456Entity.PrimaryRecord("1001", "va-east", "356", 42.0, "101", "101", "101", "101", "3261204", "1", "101", "101", 42.0, "101", "1", "1", "1", "3261204", "101", "101", "0", Map.of("station", "500"));
    var r1 = testKit.method(IBQL456Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBQL456Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBQL456Entity::recordRpcCall)
        .invoke(new IBQL456Entity.RpcCommand("IBQL_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBQL");
    assertThat(state.packageIen()).isEqualTo(456);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBQL456Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-456", IBQL456Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^101^101^3261204^1^101^101^42.0^101^1^^1^1^^3261204^101^101^0");
    var r = testKit.method(IBQL456Entity::ingestRawFileManNodes)
        .invoke(new IBQL456Entity.RawFileManNodeCommand("356", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.entryId()).isEqualTo(42.0);
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.visit()).isEqualTo("101");
    assertThat(parsed.outpatientEncounter()).isEqualTo("101");
    assertThat(parsed.admission()).isEqualTo("101");
    assertThat(parsed.episodeDate()).isEqualTo("3261204");
    assertThat(parsed.admissionType()).isEqualTo("1");
    assertThat(parsed.prescription()).isEqualTo("101");
    assertThat(parsed.prostheticItem()).isEqualTo("101");
    assertThat(parsed.refillDate()).isEqualTo(42.0);
    assertThat(parsed.initialBillNumber()).isEqualTo("101");
    assertThat(parsed.otherTypeOfBill()).isEqualTo("1");
    assertThat(parsed.secondOpinionRequired()).isEqualTo("1");
    assertThat(parsed.secondOpinionObtained()).isEqualTo("1");
    assertThat(parsed.earliestAutoBillDate()).isEqualTo("3261204");
    assertThat(parsed.eventType()).isEqualTo("101");
    assertThat(parsed.reasonNotBillable()).isEqualTo("101");
    assertThat(parsed.inactive()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-456", IBQL456Entity::new);
    var res = testKit.method(IBQL456Entity::upsertRecord)
        .invoke(new IBQL456Entity.RecordEntry("356", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
