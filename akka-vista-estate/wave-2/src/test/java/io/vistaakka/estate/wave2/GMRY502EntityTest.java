package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRY502EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMRY502() {
    var testKit = EventSourcedTestKit.of("va-east-502", GMRY502Entity::new);

    var typed = new GMRY502Entity.PrimaryRecord("1001", "va-east", "126", "101", Map.of("station", "500"));
    var r1 = testKit.method(GMRY502Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMRY502Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMRY502Entity::recordRpcCall)
        .invoke(new GMRY502Entity.RpcCommand("GMRY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMRY");
    assertThat(state.packageIen()).isEqualTo(502);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMRY502Entity.FILE_SCHEMAS.size()).isEqualTo(11);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-502", GMRY502Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101");
    var r = testKit.method(GMRY502Entity::ingestRawFileManNodes)
        .invoke(new GMRY502Entity.RawFileManNodeCommand("126", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-502", GMRY502Entity::new);
    var res = testKit.method(GMRY502Entity::upsertRecord)
        .invoke(new GMRY502Entity.RecordEntry("126", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
