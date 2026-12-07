package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RGED536EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRGED536() {
    var testKit = EventSourcedTestKit.of("va-east-536", RGED536Entity::new);

    var typed = new RGED536Entity.PrimaryRecord("1001", "va-east", "996.2", "VAL_WORD", Map.of("station", "500"));
    var r1 = testKit.method(RGED536Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RGED536Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RGED536Entity::recordRpcCall)
        .invoke(new RGED536Entity.RpcCommand("RGED_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RGED");
    assertThat(state.packageIen()).isEqualTo(536);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RGED536Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-536", RGED536Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_WORD");
    var r = testKit.method(RGED536Entity::ingestRawFileManNodes)
        .invoke(new RGED536Entity.RawFileManNodeCommand("996.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.word()).isEqualTo("VAL_WORD");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-536", RGED536Entity::new);
    var res = testKit.method(RGED536Entity::upsertRecord)
        .invoke(new RGED536Entity.RecordEntry("996.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
