package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VSIT506EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVSIT506() {
    var testKit = EventSourcedTestKit.of("va-east-506", VSIT506Entity::new);

    var typed = new VSIT506Entity.PrimaryRecord("1001", "va-east", "150.2", "VAL_NAME", "VAL_CODE", "1", Map.of("station", "500"));
    var r1 = testKit.method(VSIT506Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VSIT506Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VSIT506Entity::recordRpcCall)
        .invoke(new VSIT506Entity.RpcCommand("VSIT_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VSIT");
    assertThat(state.packageIen()).isEqualTo(506);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VSIT506Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-506", VSIT506Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CODE^1");
    var r = testKit.method(VSIT506Entity::ingestRawFileManNodes)
        .invoke(new VSIT506Entity.RawFileManNodeCommand("150.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.selectableFlag()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-506", VSIT506Entity::new);
    var res = testKit.method(VSIT506Entity::upsertRecord)
        .invoke(new VSIT506Entity.RecordEntry("150.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
