package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MC2E434EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMC2E434() {
    var testKit = EventSourcedTestKit.of("va-east-434", MC2E434Entity::new);

    var typed = new MC2E434Entity.PrimaryRecord("1001", "va-east", "691.5", "3261204", "101", "S", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, "C", "101", "VAL_ID", "N", 42.0, 42.0, "VAL_COMPARISONSTATEMENT", Map.of("station", "500"));
    var r1 = testKit.method(MC2E434Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MC2E434Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MC2E434Entity::recordRpcCall)
        .invoke(new MC2E434Entity.RpcCommand("MC2E_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MC2E");
    assertThat(state.packageIen()).isEqualTo(434);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MC2E434Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-434", MC2E434Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^S^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^C^101");
    var r = testKit.method(MC2E434Entity::ingestRawFileManNodes)
        .invoke(new MC2E434Entity.RawFileManNodeCommand("691.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.medicalPatient()).isEqualTo("101");
    assertThat(parsed.typeOfEkg()).isEqualTo("S");
    assertThat(parsed.ventRate()).isEqualTo(42.0);
    assertThat(parsed.prInterval()).isEqualTo(42.0);
    assertThat(parsed.qrsDuration()).isEqualTo(42.0);
    assertThat(parsed.qt()).isEqualTo(42.0);
    assertThat(parsed.qtc()).isEqualTo(42.0);
    assertThat(parsed.pAxis()).isEqualTo(42.0);
    assertThat(parsed.rAxis()).isEqualTo(42.0);
    assertThat(parsed.tAxis()).isEqualTo(42.0);
    assertThat(parsed.confirmationStatus()).isEqualTo("C");
    assertThat(parsed.interpretedBy()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-434", MC2E434Entity::new);
    var res = testKit.method(MC2E434Entity::upsertRecord)
        .invoke(new MC2E434Entity.RecordEntry("691.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
