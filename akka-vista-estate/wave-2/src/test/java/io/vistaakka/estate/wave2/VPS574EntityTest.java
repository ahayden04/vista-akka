package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VPS574EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVPS574() {
    var testKit = EventSourcedTestKit.of("va-east-574", VPS574Entity::new);

    var typed = new VPS574Entity.PrimaryRecord("1001", "va-east", "853.3", "VAL_INDICATORNAME", "VAL_DESCRIPTION", 42.0, "C", Map.of("station", "500"));
    var r1 = testKit.method(VPS574Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VPS574Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VPS574Entity::recordRpcCall)
        .invoke(new VPS574Entity.RpcCommand("VPS GET CLINIC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VPS");
    assertThat(state.packageIen()).isEqualTo(574);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VPS574Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-574", VPS574Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_INDICATORNAME^VAL_DESCRIPTION");
    var r = testKit.method(VPS574Entity::ingestRawFileManNodes)
        .invoke(new VPS574Entity.RawFileManNodeCommand("853.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.indicatorName()).isEqualTo("VAL_INDICATORNAME");
    assertThat(parsed.description()).isEqualTo("VAL_DESCRIPTION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-574", VPS574Entity::new);
    var res = testKit.method(VPS574Entity::upsertRecord)
        .invoke(new VPS574Entity.RecordEntry("853.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
