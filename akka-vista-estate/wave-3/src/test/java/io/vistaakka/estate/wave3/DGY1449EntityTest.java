package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGY1449EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGY1449() {
    var testKit = EventSourcedTestKit.of("va-east-449", DGY1449Entity::new);

    var typed = new DGY1449Entity.PrimaryRecord("1001", "va-east", "408.12", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGY1449Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGY1449Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGY1449Entity::recordRpcCall)
        .invoke(new DGY1449Entity.RpcCommand("DGY1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGY1");
    assertThat(state.packageIen()).isEqualTo(449);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGY1449Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-449", DGY1449Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^101");
    var r = testKit.method(DGY1449Entity::ingestRawFileManNodes)
        .invoke(new DGY1449Entity.RawFileManNodeCommand("408.12", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.relationship()).isEqualTo("101");
    assertThat(parsed.person()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-449", DGY1449Entity::new);
    var res = testKit.method(DGY1449Entity::upsertRecord)
        .invoke(new DGY1449Entity.RecordEntry("408.12", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
