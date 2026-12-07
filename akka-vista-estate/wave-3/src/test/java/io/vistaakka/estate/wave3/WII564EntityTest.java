package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WII564EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForWII564() {
    var testKit = EventSourcedTestKit.of("va-east-564", WII564Entity::new);

    var typed = new WII564Entity.PrimaryRecord("1001", "va-east", "987.5", "101", "VAL_PATIENT", "VAL_SSN", "3261204", "VAL_FACILITY", "VAL_ADMISSIONDATE", "VAL_DISCHARGEDATE", "VAL_ICN", "1", "3261204", "101", "3261204", "3261204", "VAL_PATIENTSZIPCODE", "VAL_DATEOFBIRTH", "VAL_GENDER", "VAL_QUALIFYINGELIGIBILITY", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(WII564Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(WII564Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(WII564Entity::recordRpcCall)
        .invoke(new WII564Entity.RpcCommand("WII ADT", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("WII");
    assertThat(state.packageIen()).isEqualTo(564);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(WII564Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-564", WII564Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_PATIENT^VAL_SSN^3261204^VAL_FACILITY^VAL_ADMISSIONDATE^VAL_DISCHARGEDATE^VAL_ICN^1^3261204^101^3261204^3261204");
    var r = testKit.method(WII564Entity::ingestRawFileManNodes)
        .invoke(new WII564Entity.RawFileManNodeCommand("987.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.movementTime()).isEqualTo("101");
    assertThat(parsed.patient()).isEqualTo("VAL_PATIENT");
    assertThat(parsed.ssn()).isEqualTo("VAL_SSN");
    assertThat(parsed.movementDate()).isEqualTo("3261204");
    assertThat(parsed.facility()).isEqualTo("VAL_FACILITY");
    assertThat(parsed.admissionDate()).isEqualTo("VAL_ADMISSIONDATE");
    assertThat(parsed.dischargeDate()).isEqualTo("VAL_DISCHARGEDATE");
    assertThat(parsed.icn()).isEqualTo("VAL_ICN");
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.dateCollected()).isEqualTo("3261204");
    assertThat(parsed.statusChangedBy()).isEqualTo("101");
    assertThat(parsed.dateStatusChanged()).isEqualTo("3261204");
    assertThat(parsed.dateTransmitted()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-564", WII564Entity::new);
    var res = testKit.method(WII564Entity::upsertRecord)
        .invoke(new WII564Entity.RecordEntry("987.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
