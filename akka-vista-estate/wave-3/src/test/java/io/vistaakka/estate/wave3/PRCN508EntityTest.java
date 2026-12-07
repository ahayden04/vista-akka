package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRCN508EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRCN508() {
    var testKit = EventSourcedTestKit.of("va-east-508", PRCN508Entity::new);

    var typed = new PRCN508Entity.PrimaryRecord("1001", "va-east", "413.5", "VAL_STATUS", "E", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRCN508Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRCN508Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRCN508Entity::recordRpcCall)
        .invoke(new PRCN508Entity.RpcCommand("PRCN_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRCN");
    assertThat(state.packageIen()).isEqualTo(508);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRCN508Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-508", PRCN508Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_STATUS^E");
    var r = testKit.method(PRCN508Entity::ingestRawFileManNodes)
        .invoke(new PRCN508Entity.RawFileManNodeCommand("413.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.status()).isEqualTo("VAL_STATUS");
    assertThat(parsed.module()).isEqualTo("E");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-508", PRCN508Entity::new);
    var res = testKit.method(PRCN508Entity::upsertRecord)
        .invoke(new PRCN508Entity.RecordEntry("413.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
