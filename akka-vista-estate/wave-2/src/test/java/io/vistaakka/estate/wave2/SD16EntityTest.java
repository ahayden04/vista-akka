package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SD16EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSD16() {
    var testKit = EventSourcedTestKit.of("va-east-16", SD16Entity::new);

    var typed = new SD16Entity.PrimaryRecord("1001", "va-east", "409.68", "3261204", "101", "101", "101", "101", "101", "3261204", "1", "VAL_EXTENDEDREFERENCE", "101", "101", "101", "101", "VAL_UNIQUEVISITNUMBER", "101", "3261204", "101", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(SD16Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SD16Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SD16Entity::recordRpcCall)
        .invoke(new SD16Entity.RpcCommand("SC LISTER", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SD");
    assertThat(state.packageIen()).isEqualTo(16);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SD16Entity.FILE_SCHEMAS.size()).isEqualTo(99);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-16", SD16Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^101^101^3261204^1^VAL_EXTENDEDREFERENCE^101^101^101^101^^^^^^^VAL_UNIQUEVISITNUMBER");
    var r = testKit.method(SD16Entity::ingestRawFileManNodes)
        .invoke(new SD16Entity.RawFileManNodeCommand("409.68", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.clinicStopCode()).isEqualTo("101");
    assertThat(parsed.location()).isEqualTo("101");
    assertThat(parsed.visitFileEntry()).isEqualTo("101");
    assertThat(parsed.parentEncounter()).isEqualTo("101");
    assertThat(parsed.checkOutProcessCompletion()).isEqualTo("3261204");
    assertThat(parsed.originatingProcessType()).isEqualTo("1");
    assertThat(parsed.extendedReference()).isEqualTo("VAL_EXTENDEDREFERENCE");
    assertThat(parsed.appointmentType()).isEqualTo("101");
    assertThat(parsed.medicalCenterDivision()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("101");
    assertThat(parsed.eligibilityOfEncounter()).isEqualTo("101");
    assertThat(parsed.uniqueVisitNumber()).isEqualTo("VAL_UNIQUEVISITNUMBER");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-16", SD16Entity::new);
    var res = testKit.method(SD16Entity::upsertRecord)
        .invoke(new SD16Entity.RecordEntry("409.68", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
