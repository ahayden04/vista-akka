package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGJ554EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGJ554() {
    var testKit = EventSourcedTestKit.of("va-east-554", DGJ554Entity::new);

    var typed = new DGJ554Entity.PrimaryRecord("1001", "va-east", "405", "3261204", "101", "101", "101", "101", "101", "101", "101", "101", "VAL_DIAGNOSISSHORT", "1", "101", "3261204", "101", "101", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGJ554Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGJ554Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGJ554Entity::recordRpcCall)
        .invoke(new DGJ554Entity.RpcCommand("DGJ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGJ");
    assertThat(state.packageIen()).isEqualTo(554);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGJ554Entity.FILE_SCHEMAS.size()).isEqualTo(8);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-554", DGJ554Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^101^101^101^101^101^VAL_DIAGNOSISSHORT^1^101^3261204^101^101^101^101^101");
    var r = testKit.method(DGJ554Entity::ingestRawFileManNodes)
        .invoke(new DGJ554Entity.RawFileManNodeCommand("405", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.transaction()).isEqualTo("101");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.typeOfMovement()).isEqualTo("101");
    assertThat(parsed.transferFacility()).isEqualTo("101");
    assertThat(parsed.wardLocation()).isEqualTo("101");
    assertThat(parsed.roomBed()).isEqualTo("101");
    assertThat(parsed.primaryPhysician()).isEqualTo("101");
    assertThat(parsed.facilityTreatingSpecialty()).isEqualTo("101");
    assertThat(parsed.diagnosisShort()).isEqualTo("VAL_DIAGNOSISSHORT");
    assertThat(parsed.admittedForScCondition()).isEqualTo("1");
    assertThat(parsed.admittingRegulation()).isEqualTo("101");
    assertThat(parsed.absenceReturnDate()).isEqualTo("3261204");
    assertThat(parsed.admissionCheckInMovement()).isEqualTo("101");
    assertThat(parsed.asihAdmission()).isEqualTo("101");
    assertThat(parsed.ptfEntry()).isEqualTo("101");
    assertThat(parsed.dischargeCheckOutMovement()).isEqualTo("101");
    assertThat(parsed.masMovementType()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-554", DGJ554Entity::new);
    var res = testKit.method(DGJ554Entity::upsertRecord)
        .invoke(new DGJ554Entity.RecordEntry("405", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
