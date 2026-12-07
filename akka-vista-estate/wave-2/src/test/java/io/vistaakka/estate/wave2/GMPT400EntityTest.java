package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMPT400EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMPT400() {
    var testKit = EventSourcedTestKit.of("va-east-400", GMPT400Entity::new);

    var typed = new GMPT400Entity.PrimaryRecord("1001", "va-east", "757.01", "VAL_DISPLAYABLETEXT", "101", "101", "D", "101", "1", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(GMPT400Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMPT400Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMPT400Entity::recordRpcCall)
        .invoke(new GMPT400Entity.RpcCommand("GMPT_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMPT");
    assertThat(state.packageIen()).isEqualTo(400);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMPT400Entity.FILE_SCHEMAS.size()).isEqualTo(15);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-400", GMPT400Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_DISPLAYABLETEXT");
    var r = testKit.method(GMPT400Entity::ingestRawFileManNodes)
        .invoke(new GMPT400Entity.RawFileManNodeCommand("757.01", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.displayableText()).isEqualTo("VAL_DISPLAYABLETEXT");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-400", GMPT400Entity::new);
    var res = testKit.method(GMPT400Entity::upsertRecord)
        .invoke(new GMPT400Entity.RecordEntry("757.01", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
