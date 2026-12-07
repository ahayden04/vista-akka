package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RTYA362EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRTYA362() {
    var testKit = EventSourcedTestKit.of("va-east-362", RTYA362Entity::new);

    var typed = new RTYA362Entity.PrimaryRecord("1001", "va-east", "195.4", "VAL_NAME", 42.0, "VAL_NULLQUEUINGDEVICE", "n", "0", 42.0, "y", "y", "y", 42.0, "VAL_INSTITUTIONSTATIONNUMBER", "0", "101", "101", "0", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(RTYA362Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RTYA362Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RTYA362Entity::recordRpcCall)
        .invoke(new RTYA362Entity.RpcCommand("RTYA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RTYA");
    assertThat(state.packageIen()).isEqualTo(362);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RTYA362Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-362", RTYA362Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^VAL_NULLQUEUINGDEVICE^n^0^42.0^^y^^y^^y");
    var r = testKit.method(RTYA362Entity::ingestRawFileManNodes)
        .invoke(new RTYA362Entity.RawFileManNodeCommand("195.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.queueThreshold()).isEqualTo(42.0);
    assertThat(parsed.nullQueuingDevice()).isEqualTo("VAL_NULLQUEUINGDEVICE");
    assertThat(parsed.operatingConditions()).isEqualTo("n");
    assertThat(parsed.batchRecordXrayRequests()).isEqualTo("0");
    assertThat(parsed.batchRequestsCutoffDays()).isEqualTo(42.0);
    assertThat(parsed.okToPurgeRequests()).isEqualTo("y");
    assertThat(parsed.okToPurgePullLists()).isEqualTo("y");
    assertThat(parsed.okToPurgeMovementLogs()).isEqualTo("y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-362", RTYA362Entity::new);
    var res = testKit.method(RTYA362Entity::upsertRecord)
        .invoke(new RTYA362Entity.RecordEntry("195.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
