package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MAG530EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMAG530() {
    var testKit = EventSourcedTestKit.of("va-east-530", MAG530Entity::new);

    var typed = new MAG530Entity.PrimaryRecord("1001", "va-east", "2006.95", 42.0, "VAL_ACCESSTYPE", "101", "101", "VAL_USERINTERFACESOFTWARE", "VAL_WORKSTATION", "3261204", "101", 42.0, 42.0, "101", "VAL_ADDITIONALDATA", Map.of("station", "500"));
    var r1 = testKit.method(MAG530Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MAG530Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MAG530Entity::recordRpcCall)
        .invoke(new MAG530Entity.RpcCommand("MAGGLKP", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MAG");
    assertThat(state.packageIen()).isEqualTo(530);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MAG530Entity.FILE_SCHEMAS.size()).isEqualTo(165);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-530", MAG530Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_ACCESSTYPE^101^101^VAL_USERINTERFACESOFTWARE^VAL_WORKSTATION^3261204^101^42.0^42.0^101");
    var r = testKit.method(MAG530Entity::ingestRawFileManNodes)
        .invoke(new MAG530Entity.RawFileManNodeCommand("2006.95", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.imageAccessIen()).isEqualTo(42.0);
    assertThat(parsed.accessType()).isEqualTo("VAL_ACCESSTYPE");
    assertThat(parsed.user()).isEqualTo("101");
    assertThat(parsed.image()).isEqualTo("101");
    assertThat(parsed.userInterfaceSoftware()).isEqualTo("VAL_USERINTERFACESOFTWARE");
    assertThat(parsed.workstation()).isEqualTo("VAL_WORKSTATION");
    assertThat(parsed.accessDateTime()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.imageCount()).isEqualTo(42.0);
    assertThat(parsed.session()).isEqualTo(42.0);
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-530", MAG530Entity::new);
    var res = testKit.method(MAG530Entity::upsertRecord)
        .invoke(new MAG530Entity.RecordEntry("2006.95", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
