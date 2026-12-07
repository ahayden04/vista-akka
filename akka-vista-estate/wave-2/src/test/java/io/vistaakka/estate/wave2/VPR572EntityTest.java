package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VPR572EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVPR572() {
    var testKit = EventSourcedTestKit.of("va-east-572", VPR572Entity::new);

    var typed = new VPR572Entity.PrimaryRecord("1001", "va-east", "560.1", "VAL_NAME", "VAL_DISPLAYNAME", "101", Map.of("station", "500"));
    var r1 = testKit.method(VPR572Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VPR572Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VPR572Entity::recordRpcCall)
        .invoke(new VPR572Entity.RpcCommand("VPR GET PATIENT DATA", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VPR");
    assertThat(state.packageIen()).isEqualTo(572);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VPR572Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-572", VPR572Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_DISPLAYNAME^101");
    var r = testKit.method(VPR572Entity::ingestRawFileManNodes)
        .invoke(new VPR572Entity.RawFileManNodeCommand("560.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.displayName()).isEqualTo("VAL_DISPLAYNAME");
    assertThat(parsed.entity()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-572", VPR572Entity::new);
    var res = testKit.method(VPR572Entity::upsertRecord)
        .invoke(new VPR572Entity.RecordEntry("560.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
