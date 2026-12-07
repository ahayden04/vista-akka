package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SROA450EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSROA450() {
    var testKit = EventSourcedTestKit.of("va-east-450", SROA450Entity::new);

    var typed = new SROA450Entity.PrimaryRecord("1001", "va-east", "130", "101", "101", "J", "101", "C", "Y", "101", "A", "3261204", "EM", "VAL_CASESCHEDULEORDER", "I", "T", "101", "101", "1", "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(SROA450Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SROA450Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SROA450Entity::recordRpcCall)
        .invoke(new SROA450Entity.RpcCommand("SROA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SROA");
    assertThat(state.packageIen()).isEqualTo(450);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SROA450Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-450", SROA450Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^J^101^C^Y^101^A^3261204^EM^VAL_CASESCHEDULEORDER^I^T^101^101^1^1^1");
    var r = testKit.method(SROA450Entity::ingestRawFileManNodes)
        .invoke(new SROA450Entity.RawFileManNodeCommand("130", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.opRoomProcedurePerformed()).isEqualTo("101");
    assertThat(parsed.majorMinor()).isEqualTo("J");
    assertThat(parsed.surgerySpecialty()).isEqualTo("101");
    assertThat(parsed.preoperativeInfection()).isEqualTo("C");
    assertThat(parsed.requestBloodAvailability()).isEqualTo("Y");
    assertThat(parsed.preopSkinInteg()).isEqualTo("101");
    assertThat(parsed.preopSkinColor()).isEqualTo("A");
    assertThat(parsed.dateOfOperation()).isEqualTo("3261204");
    assertThat(parsed.caseScheduleType()).isEqualTo("EM");
    assertThat(parsed.caseScheduleOrder()).isEqualTo("VAL_CASESCHEDULEORDER");
    assertThat(parsed.hospitalAdmissionStatus()).isEqualTo("I");
    assertThat(parsed.crossmatchScreenAutologous()).isEqualTo("T");
    assertThat(parsed.orderNumber()).isEqualTo("101");
    assertThat(parsed.visit()).isEqualTo("101");
    assertThat(parsed.serviceConnected()).isEqualTo("1");
    assertThat(parsed.agentOrangeExposure()).isEqualTo("1");
    assertThat(parsed.ionizingRadiationExposure()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-450", SROA450Entity::new);
    var res = testKit.method(SROA450Entity::upsertRecord)
        .invoke(new SROA450Entity.RecordEntry("130", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
