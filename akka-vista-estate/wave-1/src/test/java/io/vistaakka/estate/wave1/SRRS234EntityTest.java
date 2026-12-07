package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SRRS234EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSRRS234() {
    var testKit = EventSourcedTestKit.of("va-east-234", SRRS234Entity::new);

    var typed = new SRRS234Entity.PrimaryRecord("1001", "va-east", "130", "101", "101", "J", "101", "C", "Y", "101", "A", "3261204", "EM", "VAL_CASESCHEDULEORDER", "I", "T", "101", "101", "1", "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(SRRS234Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SRRS234Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SRRS234Entity::recordRpcCall)
        .invoke(new SRRS234Entity.RpcCommand("SRRS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SRRS");
    assertThat(state.packageIen()).isEqualTo(234);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SRRS234Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-234", SRRS234Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^J^101^C^Y^101^A^3261204^EM^VAL_CASESCHEDULEORDER^I^T^101^101^1^1^1");
    var r = testKit.method(SRRS234Entity::ingestRawFileManNodes)
        .invoke(new SRRS234Entity.RawFileManNodeCommand("130", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-234", SRRS234Entity::new);
    var res = testKit.method(SRRS234Entity::upsertRecord)
        .invoke(new SRRS234Entity.RecordEntry("130", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
