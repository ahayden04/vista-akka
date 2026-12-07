package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ORRC545EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForORRC545() {
    var testKit = EventSourcedTestKit.of("va-east-545", ORRC545Entity::new);

    var typed = new ORRC545Entity.PrimaryRecord("1001", "va-east", "FILEMAN_DEFAULT", Map.of("station", "500"));
    var r1 = testKit.method(ORRC545Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ORRC545Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ORRC545Entity::recordRpcCall)
        .invoke(new ORRC545Entity.RpcCommand("ORRC AUTHENTICATE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ORRC");
    assertThat(state.packageIen()).isEqualTo(545);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ORRC545Entity.FILE_SCHEMAS.size()).isEqualTo(0);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-545", ORRC545Entity::new);
    Map<String, String> rawNodes = Map.of("0", "RECORD_01^ACTIVE");
    var r = testKit.method(ORRC545Entity::ingestRawFileManNodes)
        .invoke(new ORRC545Entity.RawFileManNodeCommand("FILEMAN_DEFAULT", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-545", ORRC545Entity::new);
    var res = testKit.method(ORRC545Entity::upsertRecord)
        .invoke(new ORRC545Entity.RecordEntry("FILEMAN_DEFAULT", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
