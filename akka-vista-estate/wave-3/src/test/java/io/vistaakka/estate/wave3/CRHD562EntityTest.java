package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class CRHD562EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForCRHD562() {
    var testKit = EventSourcedTestKit.of("va-east-562", CRHD562Entity::new);

    var typed = new CRHD562Entity.PrimaryRecord("1001", "va-east", "183.3", "VAL_TEAM", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(CRHD562Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(CRHD562Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(CRHD562Entity::recordRpcCall)
        .invoke(new CRHD562Entity.RpcCommand("CRHD SAVE TEMP FLD", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("CRHD");
    assertThat(state.packageIen()).isEqualTo(562);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(CRHD562Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-562", CRHD562Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_TEAM^3261204");
    var r = testKit.method(CRHD562Entity::ingestRawFileManNodes)
        .invoke(new CRHD562Entity.RawFileManNodeCommand("183.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.team()).isEqualTo("VAL_TEAM");
    assertThat(parsed.inactive()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-562", CRHD562Entity::new);
    var res = testKit.method(CRHD562Entity::upsertRecord)
        .invoke(new CRHD562Entity.RecordEntry("183.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
