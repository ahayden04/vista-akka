package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBYC465EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBYC465() {
    var testKit = EventSourcedTestKit.of("va-east-465", IBYC465Entity::new);

    var typed = new IBYC465Entity.PrimaryRecord("1001", "va-east", "354.1", "3261204", "101", "1", "1", "101", "1", "101", "3261204", "101", "1", "VAL_ELECTRONICSIGNATURE", "VAL_SECONDELECTRONICSIGNATURE", "3261204", "3261204", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(IBYC465Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBYC465Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBYC465Entity::recordRpcCall)
        .invoke(new IBYC465Entity.RpcCommand("IBYC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBYC");
    assertThat(state.packageIen()).isEqualTo(465);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBYC465Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-465", IBYC465Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^1^1^101^1^101^3261204^101^1^VAL_ELECTRONICSIGNATURE^VAL_SECONDELECTRONICSIGNATURE^3261204^3261204^3261204^3261204");
    var r = testKit.method(IBYC465Entity::ingestRawFileManNodes)
        .invoke(new IBYC465Entity.RawFileManNodeCommand("354.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.effectiveDate()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.type()).isEqualTo("1");
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.exemptionReason()).isEqualTo("101");
    assertThat(parsed.howAdded()).isEqualTo("1");
    assertThat(parsed.userAddingEntry()).isEqualTo("101");
    assertThat(parsed.dateTimeAdded()).isEqualTo("3261204");
    assertThat(parsed.alert()).isEqualTo("101");
    assertThat(parsed.active()).isEqualTo("1");
    assertThat(parsed.electronicSignature()).isEqualTo("VAL_ELECTRONICSIGNATURE");
    assertThat(parsed.secondElectronicSignature()).isEqualTo("VAL_SECONDELECTRONICSIGNATURE");
    assertThat(parsed.retroCancelBillsStartDate()).isEqualTo("3261204");
    assertThat(parsed.retroCancelBillsEndDate()).isEqualTo("3261204");
    assertThat(parsed.priorYearThresholds()).isEqualTo("3261204");
    assertThat(parsed.reminderLetterDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-465", IBYC465Entity::new);
    var res = testKit.method(IBYC465Entity::upsertRecord)
        .invoke(new IBYC465Entity.RecordEntry("354.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
