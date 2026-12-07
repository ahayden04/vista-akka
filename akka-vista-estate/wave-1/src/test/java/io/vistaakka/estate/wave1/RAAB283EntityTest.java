package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RAAB283EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRAAB283() {
    var testKit = EventSourcedTestKit.of("va-east-283", RAAB283Entity::new);

    var typed = new RAAB283Entity.PrimaryRecord("1001", "va-east", "75.1", "101", "101", "101", "I", "1", "1", "101", "101", "101", "101", "y", "3261204", "y", "101", "101", "3261204", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(RAAB283Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RAAB283Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RAAB283Entity::recordRpcCall)
        .invoke(new RAAB283Entity.RpcCommand("RAAB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RAAB");
    assertThat(state.packageIen()).isEqualTo(283);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RAAB283Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-283", RAAB283Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^101^I^1^1^101^101^101^101^y^3261204^y^101^101^3261204^3261204^3261204");
    var r = testKit.method(RAAB283Entity::ingestRawFileManNodes)
        .invoke(new RAAB283Entity.RawFileManNodeCommand("75.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.procedure()).isEqualTo("101");
    assertThat(parsed.typeOfImaging()).isEqualTo("101");
    assertThat(parsed.categoryOfExam()).isEqualTo("I");
    assertThat(parsed.requestStatus()).isEqualTo("1");
    assertThat(parsed.requestUrgency()).isEqualTo("1");
    assertThat(parsed.order()).isEqualTo("101");
    assertThat(parsed.approvingRadNucMedPhys()).isEqualTo("101");
    assertThat(parsed.contractSharingSource()).isEqualTo("101");
    assertThat(parsed.reason()).isEqualTo("101");
    assertThat(parsed.originalRequestChanged()).isEqualTo("y");
    assertThat(parsed.preOpScheduledDateTime()).isEqualTo("3261204");
    assertThat(parsed.pregnant()).isEqualTo("y");
    assertThat(parsed.requestingPhysician()).isEqualTo("101");
    assertThat(parsed.userEnteringRequest()).isEqualTo("101");
    assertThat(parsed.requestEnteredDateTime()).isEqualTo("3261204");
    assertThat(parsed.pastVisitDateTime()).isEqualTo("3261204");
    assertThat(parsed.lastActivityDateTime()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-283", RAAB283Entity::new);
    var res = testKit.method(RAAB283Entity::upsertRecord)
        .invoke(new RAAB283Entity.RecordEntry("75.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
