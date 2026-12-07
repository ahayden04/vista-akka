package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EEO274EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEEO274() {
    var testKit = EventSourcedTestKit.of("va-east-274", EEO274Entity::new);

    var typed = new EEO274Entity.PrimaryRecord("1001", "va-east", "786", "VAL_NAME", "3261204", "VAL_TRANSMITFLAG", Map.of("station", "500"));
    var r1 = testKit.method(EEO274Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EEO274Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EEO274Entity::recordRpcCall)
        .invoke(new EEO274Entity.RpcCommand("EEO_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EEO");
    assertThat(state.packageIen()).isEqualTo(274);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EEO274Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-274", EEO274Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME");
    var r = testKit.method(EEO274Entity::ingestRawFileManNodes)
        .invoke(new EEO274Entity.RawFileManNodeCommand("786", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-274", EEO274Entity::new);
    var res = testKit.method(EEO274Entity::upsertRecord)
        .invoke(new EEO274Entity.RecordEntry("786", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
