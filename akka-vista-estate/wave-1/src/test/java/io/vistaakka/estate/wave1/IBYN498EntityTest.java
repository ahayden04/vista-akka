package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBYN498EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBYN498() {
    var testKit = EventSourcedTestKit.of("va-east-498", IBYN498Entity::new);

    var typed = new IBYN498Entity.PrimaryRecord("1001", "va-east", "356.9", "101", "101", "3261204", "1", "Y", Map.of("station", "500"));
    var r1 = testKit.method(IBYN498Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBYN498Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBYN498Entity::recordRpcCall)
        .invoke(new IBYN498Entity.RpcCommand("IBYN_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBYN");
    assertThat(state.packageIen()).isEqualTo(498);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBYN498Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-498", IBYN498Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^1^Y");
    var r = testKit.method(IBYN498Entity::ingestRawFileManNodes)
        .invoke(new IBYN498Entity.RawFileManNodeCommand("356.9", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.diagnosis()).isEqualTo("101");
    assertThat(parsed.admissionMovement()).isEqualTo("101");
    assertThat(parsed.onsetDateThisVisit()).isEqualTo("3261204");
    assertThat(parsed.type()).isEqualTo("1");
    assertThat(parsed.poaIndicator()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-498", IBYN498Entity::new);
    var res = testKit.method(IBYN498Entity::upsertRecord)
        .invoke(new IBYN498Entity.RecordEntry("356.9", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
