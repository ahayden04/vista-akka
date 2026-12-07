package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MC171EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMC171() {
    var testKit = EventSourcedTestKit.of("va-east-171", MC171Entity::new);

    var typed = new MC171Entity.PrimaryRecord("1001", "va-east", "697.5", "VAL_DIAGNOSIS", "101", "H", Map.of("station", "500"));
    var r1 = testKit.method(MC171Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MC171Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MC171Entity::recordRpcCall)
        .invoke(new MC171Entity.RpcCommand("MC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MC");
    assertThat(state.packageIen()).isEqualTo(171);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MC171Entity.FILE_SCHEMAS.size()).isEqualTo(30);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-171", MC171Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_DIAGNOSIS^101");
    var r = testKit.method(MC171Entity::ingestRawFileManNodes)
        .invoke(new MC171Entity.RawFileManNodeCommand("697.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.diagnosis()).isEqualTo("VAL_DIAGNOSIS");
    assertThat(parsed.integratorIcdCode()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-171", MC171Entity::new);
    var res = testKit.method(MC171Entity::upsertRecord)
        .invoke(new MC171Entity.RecordEntry("697.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
