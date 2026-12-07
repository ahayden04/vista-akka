package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MCE315EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMCE315() {
    var testKit = EventSourcedTestKit.of("va-east-315", MCE315Entity::new);

    var typed = new MCE315Entity.PrimaryRecord("1001", "va-east", "694", "3261204", "101", "101", "101", "101", "VAL_BIOPSYCOMMENTS", "3261204", "3261204", "Y", "N", "VAL_PROVISIONALDXREMARKS", 42.0, "N", "SL", "VAL_MERATIO", "0", "N", "SL", Map.of("station", "500"));
    var r1 = testKit.method(MCE315Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MCE315Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MCE315Entity::recordRpcCall)
        .invoke(new MCE315Entity.RpcCommand("MCE_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MCE");
    assertThat(state.packageIen()).isEqualTo(315);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MCE315Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-315", MCE315Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^101^101^VAL_BIOPSYCOMMENTS^3261204^3261204^Y");
    var r = testKit.method(MCE315Entity::ingestRawFileManNodes)
        .invoke(new MCE315Entity.RawFileManNodeCommand("694", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.medicalPatient()).isEqualTo("101");
    assertThat(parsed.procedure()).isEqualTo("101");
    assertThat(parsed.wardClinic()).isEqualTo("101");
    assertThat(parsed.anatomicSite()).isEqualTo("101");
    assertThat(parsed.biopsyComments()).isEqualTo("VAL_BIOPSYCOMMENTS");
    assertThat(parsed.originalConsultDate()).isEqualTo("3261204");
    assertThat(parsed.datePerformed()).isEqualTo("3261204");
    assertThat(parsed.releaseReport()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-315", MCE315Entity::new);
    var res = testKit.method(MCE315Entity::upsertRecord)
        .invoke(new MCE315Entity.RecordEntry("694", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
