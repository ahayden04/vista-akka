package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSB533EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSB533() {
    var testKit = EventSourcedTestKit.of("va-east-533", PSB533Entity::new);

    var typed = new PSB533Entity.PrimaryRecord("1001", "va-east", "53.79", "101", "VAL_PATIENTLOCATION", "101", "3261204", "101", "3261204", "101", "101", "G", "VAL_IVUNIQUEID", "VAL_INFUSIONRATE", 42.0, "3261204", "101", "VAL_ORDERREFERENCENUMBER", "C", "3261204", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSB533Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSB533Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSB533Entity::recordRpcCall)
        .invoke(new PSB533Entity.RpcCommand("PSB SCANPT", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSB");
    assertThat(state.packageIen()).isEqualTo(533);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSB533Entity.FILE_SCHEMAS.size()).isEqualTo(6);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-533", PSB533Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_PATIENTLOCATION^101^3261204^101^3261204^101^101^G^VAL_IVUNIQUEID^VAL_INFUSIONRATE^42.0^3261204^101");
    var r = testKit.method(PSB533Entity::ingestRawFileManNodes)
        .invoke(new PSB533Entity.RawFileManNodeCommand("53.79", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.patientLocation()).isEqualTo("VAL_PATIENTLOCATION");
    assertThat(parsed.patientDivision()).isEqualTo("101");
    assertThat(parsed.enteredDateTime()).isEqualTo("3261204");
    assertThat(parsed.enteredBy()).isEqualTo("101");
    assertThat(parsed.actionDateTime()).isEqualTo("3261204");
    assertThat(parsed.actionBy()).isEqualTo("101");
    assertThat(parsed.administrationMedication()).isEqualTo("101");
    assertThat(parsed.actionStatus()).isEqualTo("G");
    assertThat(parsed.ivUniqueId()).isEqualTo("VAL_IVUNIQUEID");
    assertThat(parsed.infusionRate()).isEqualTo("VAL_INFUSIONRATE");
    assertThat(parsed.prnReasonFlag()).isEqualTo(42.0);
    assertThat(parsed.witnessDateTime()).isEqualTo("3261204");
    assertThat(parsed.adminWitnessedBy()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-533", PSB533Entity::new);
    var res = testKit.method(PSB533Entity::upsertRecord)
        .invoke(new PSB533Entity.RecordEntry("53.79", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
