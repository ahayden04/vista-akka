package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RTY336EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRTY336() {
    var testKit = EventSourcedTestKit.of("va-east-336", RTY336Entity::new);

    var typed = new RTY336Entity.PrimaryRecord("1001", "va-east", "194.3", "VAL_SORT", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(RTY336Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RTY336Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RTY336Entity::recordRpcCall)
        .invoke(new RTY336Entity.RpcCommand("RTY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RTY");
    assertThat(state.packageIen()).isEqualTo(336);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RTY336Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-336", RTY336Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SORT^3261204^3261204");
    var r = testKit.method(RTY336Entity::ingestRawFileManNodes)
        .invoke(new RTY336Entity.RawFileManNodeCommand("194.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.sort()).isEqualTo("VAL_SORT");
    assertThat(parsed.startCompile()).isEqualTo("3261204");
    assertThat(parsed.finishCompile()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-336", RTY336Entity::new);
    var res = testKit.method(RTY336Entity::upsertRecord)
        .invoke(new RTY336Entity.RecordEntry("194.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
