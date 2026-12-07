package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SDAC232EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSDAC232() {
    var testKit = EventSourcedTestKit.of("va-east-232", SDAC232Entity::new);

    var typed = new SDAC232Entity.PrimaryRecord("1001", "va-east", "409.5", "3261204", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(SDAC232Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SDAC232Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SDAC232Entity::recordRpcCall)
        .invoke(new SDAC232Entity.RpcCommand("SDAC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SDAC");
    assertThat(state.packageIen()).isEqualTo(232);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SDAC232Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-232", SDAC232Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101");
    var r = testKit.method(SDAC232Entity::ingestRawFileManNodes)
        .invoke(new SDAC232Entity.RawFileManNodeCommand("409.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-232", SDAC232Entity::new);
    var res = testKit.method(SDAC232Entity::upsertRecord)
        .invoke(new SDAC232Entity.RecordEntry("409.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
