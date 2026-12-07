package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENWA314EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENWA314() {
    var testKit = EventSourcedTestKit.of("va-east-314", ENWA314Entity::new);

    var typed = new ENWA314Entity.PrimaryRecord("1001", "va-east", "6920.1", "VAL_NAME", "VAL_HISTORYCODE", Map.of("station", "500"));
    var r1 = testKit.method(ENWA314Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENWA314Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENWA314Entity::recordRpcCall)
        .invoke(new ENWA314Entity.RpcCommand("ENWA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENWA");
    assertThat(state.packageIen()).isEqualTo(314);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENWA314Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-314", ENWA314Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_HISTORYCODE");
    var r = testKit.method(ENWA314Entity::ingestRawFileManNodes)
        .invoke(new ENWA314Entity.RawFileManNodeCommand("6920.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.historyCode()).isEqualTo("VAL_HISTORYCODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-314", ENWA314Entity::new);
    var res = testKit.method(ENWA314Entity::upsertRecord)
        .invoke(new ENWA314Entity.RecordEntry("6920.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
