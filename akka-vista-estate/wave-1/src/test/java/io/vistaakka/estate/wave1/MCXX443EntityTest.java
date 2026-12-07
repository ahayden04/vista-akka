package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MCXX443EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMCXX443() {
    var testKit = EventSourcedTestKit.of("va-east-443", MCXX443Entity::new);

    var typed = new MCXX443Entity.PrimaryRecord("1001", "va-east", "700", "3261204", "101", 42.0, 42.0, 42.0, 42.0, 42.0, "Y", "Y", "101", "101", 42.0, "101", "N", 42.0, "101", "101", "F", Map.of("station", "500"));
    var r1 = testKit.method(MCXX443Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MCXX443Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MCXX443Entity::recordRpcCall)
        .invoke(new MCXX443Entity.RpcCommand("MCXX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MCXX");
    assertThat(state.packageIen()).isEqualTo(443);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MCXX443Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-443", MCXX443Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^42.0^42.0^42.0^42.0^42.0^Y^Y^101^101^42.0^101");
    var r = testKit.method(MCXX443Entity::ingestRawFileManNodes)
        .invoke(new MCXX443Entity.RawFileManNodeCommand("700", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.medicalPatient()).isEqualTo("101");
    assertThat(parsed.heightCm()).isEqualTo(42.0);
    assertThat(parsed.heightInchesTenths()).isEqualTo(42.0);
    assertThat(parsed.weightPoundsTenths()).isEqualTo(42.0);
    assertThat(parsed.weightKg()).isEqualTo(42.0);
    assertThat(parsed.barometricPressure()).isEqualTo(42.0);
    assertThat(parsed.smoker()).isEqualTo("Y");
    assertThat(parsed.currentBronchodilator()).isEqualTo("Y");
    assertThat(parsed.wardClinic()).isEqualTo("101");
    assertThat(parsed.referringPhysician()).isEqualTo("101");
    assertThat(parsed.roomTemperatureCentigrade()).isEqualTo(42.0);
    assertThat(parsed.technician()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-443", MCXX443Entity::new);
    var res = testKit.method(MCXX443Entity::upsertRecord)
        .invoke(new MCXX443Entity.RecordEntry("700", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
