package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NUR28EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNUR28() {
    var testKit = EventSourcedTestKit.of("va-east-28", NUR28Entity::new);

    var typed = new NUR28Entity.PrimaryRecord("1001", "va-east", "214", "101", "A", "101", "101", "3261204", "3261204", "Y", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(NUR28Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NUR28Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NUR28Entity::recordRpcCall)
        .invoke(new NUR28Entity.RpcCommand("NUR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NUR");
    assertThat(state.packageIen()).isEqualTo(28);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NUR28Entity.FILE_SCHEMAS.size()).isEqualTo(13);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-28", NUR28Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^A^101^101^3261204^3261204^Y^3261204");
    var r = testKit.method(NUR28Entity::ingestRawFileManNodes)
        .invoke(new NUR28Entity.RawFileManNodeCommand("214", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.admissionStatus()).isEqualTo("A");
    assertThat(parsed.nursLocation()).isEqualTo("101");
    assertThat(parsed.nursBedSection()).isEqualTo("101");
    assertThat(parsed.dateTimeOnUnit()).isEqualTo("3261204");
    assertThat(parsed.dateTimeDischarge()).isEqualTo("3261204");
    assertThat(parsed.physicianNotified()).isEqualTo("Y");
    assertThat(parsed.physicianNotifiedDateTime()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-28", NUR28Entity::new);
    var res = testKit.method(NUR28Entity::upsertRecord)
        .invoke(new NUR28Entity.RecordEntry("214", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
