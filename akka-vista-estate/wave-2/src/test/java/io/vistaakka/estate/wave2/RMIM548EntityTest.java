package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RMIM548EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRMIM548() {
    var testKit = EventSourcedTestKit.of("va-east-548", RMIM548Entity::new);

    var typed = new RMIM548Entity.PrimaryRecord("1001", "va-east", "783", 42.0, 42.0, "101", "VAL_PTID", "3261204", "VAL_FACILITYCODE", "1", "VAL_IMPAIRMENTGROUP", "3261204", "3261204", "3261204", "3261204", "3261204", "A", "0", "101", "101", "0", Map.of("station", "500"));
    var r1 = testKit.method(RMIM548Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RMIM548Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RMIM548Entity::recordRpcCall)
        .invoke(new RMIM548Entity.RpcCommand("RMIM CONVERT DATE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RMIM");
    assertThat(state.packageIen()).isEqualTo(548);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RMIM548Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-548", RMIM548Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^42.0^101^VAL_PTID^3261204^VAL_FACILITYCODE^1^VAL_IMPAIRMENTGROUP^3261204^3261204^3261204^3261204^3261204^A^0^101^101");
    var r = testKit.method(RMIM548Entity::ingestRawFileManNodes)
        .invoke(new RMIM548Entity.RawFileManNodeCommand("783", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.entryNumber()).isEqualTo(42.0);
    assertThat(parsed.siteCaseNumber()).isEqualTo(42.0);
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.ptId()).isEqualTo("VAL_PTID");
    assertThat(parsed.ptDob()).isEqualTo("3261204");
    assertThat(parsed.facilityCode()).isEqualTo("VAL_FACILITYCODE");
    assertThat(parsed.typeOfCare()).isEqualTo("1");
    assertThat(parsed.impairmentGroup()).isEqualTo("VAL_IMPAIRMENTGROUP");
    assertThat(parsed.onsetDate()).isEqualTo("3261204");
    assertThat(parsed.admitDate()).isEqualTo("3261204");
    assertThat(parsed.dischargeDate()).isEqualTo("3261204");
    assertThat(parsed.editDate()).isEqualTo("3261204");
    assertThat(parsed.xmitDate()).isEqualTo("3261204");
    assertThat(parsed.opCode()).isEqualTo("A");
    assertThat(parsed.readyForXmit()).isEqualTo("0");
    assertThat(parsed.progNoteIen()).isEqualTo("101");
    assertThat(parsed.emailId()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-548", RMIM548Entity::new);
    var res = testKit.method(RMIM548Entity::upsertRecord)
        .invoke(new RMIM548Entity.RecordEntry("783", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
