package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBY4364EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBY4364() {
    var testKit = EventSourcedTestKit.of("va-east-364", IBY4364Entity::new);

    var typed = new IBY4364Entity.PrimaryRecord("1001", "va-east", "356", 42.0, "101", "101", "101", "101", "3261204", "1", "101", "101", 42.0, "101", "1", "1", "1", "3261204", "101", "101", "0", Map.of("station", "500"));
    var r1 = testKit.method(IBY4364Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBY4364Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBY4364Entity::recordRpcCall)
        .invoke(new IBY4364Entity.RpcCommand("IBY4_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBY4");
    assertThat(state.packageIen()).isEqualTo(364);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBY4364Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-364", IBY4364Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^101^101^3261204^1^101^101^42.0^101^1^^1^1^^3261204^101^101^0");
    var r = testKit.method(IBY4364Entity::ingestRawFileManNodes)
        .invoke(new IBY4364Entity.RawFileManNodeCommand("356", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-364", IBY4364Entity::new);
    var res = testKit.method(IBY4364Entity::upsertRecord)
        .invoke(new IBY4364Entity.RecordEntry("356", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
