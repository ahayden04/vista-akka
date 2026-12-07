package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HBH328EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForHBH328() {
    var testKit = EventSourcedTestKit.of("va-east-328", HBH328Entity::new);

    var typed = new HBH328Entity.PrimaryRecord("1001", "va-east", "632", "101", "3261204", "101", "101", "101", "VAL_COMMENTS", "VAL_CANCELLEDAPPOINTMENT", "C", "3261204", "VAL_FORM4BATCHINITIALMMMSG", "3261204", "3261204", "101", "VAL_FORM4RETRANSBATCHMMMSG", "3261204", "VAL_QAINDICATOR", "101", Map.of("station", "500"));
    var r1 = testKit.method(HBH328Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(HBH328Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(HBH328Entity::recordRpcCall)
        .invoke(new HBH328Entity.RpcCommand("HBH_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("HBH");
    assertThat(state.packageIen()).isEqualTo(328);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(HBH328Entity.FILE_SCHEMAS.size()).isEqualTo(21);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-328", HBH328Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^101^101^101^VAL_COMMENTS^VAL_CANCELLEDAPPOINTMENT^C^3261204^VAL_FORM4BATCHINITIALMMMSG^3261204^3261204^101^VAL_FORM4RETRANSBATCHMMMSG^3261204^VAL_QAINDICATOR^^^^^^101");
    var r = testKit.method(HBH328Entity::ingestRawFileManNodes)
        .invoke(new HBH328Entity.RawFileManNodeCommand("632", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.clinicNumber()).isEqualTo("101");
    assertThat(parsed.provider()).isEqualTo("101");
    assertThat(parsed.typeOfVisit()).isEqualTo("101");
    assertThat(parsed.comments()).isEqualTo("VAL_COMMENTS");
    assertThat(parsed.cancelledAppointment()).isEqualTo("VAL_CANCELLEDAPPOINTMENT");
    assertThat(parsed.form4TransmitStatus()).isEqualTo("C");
    assertThat(parsed.form4FiledInHbhc634Date()).isEqualTo("3261204");
    assertThat(parsed.form4BatchInitialMmMsg()).isEqualTo("VAL_FORM4BATCHINITIALMMMSG");
    assertThat(parsed.form4MailMessageDate()).isEqualTo("3261204");
    assertThat(parsed.form4TransmitFlagEditDate()).isEqualTo("3261204");
    assertThat(parsed.form4TransmitFlagEditDuz()).isEqualTo("101");
    assertThat(parsed.form4ReTransBatchMmMsg()).isEqualTo("VAL_FORM4RETRANSBATCHMMMSG");
    assertThat(parsed.form4ReTransmitDate()).isEqualTo("3261204");
    assertThat(parsed.qaIndicator()).isEqualTo("VAL_QAINDICATOR");
    assertThat(parsed.outpatientEncounter()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-328", HBH328Entity::new);
    var res = testKit.method(HBH328Entity::upsertRecord)
        .invoke(new HBH328Entity.RecordEntry("632", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
