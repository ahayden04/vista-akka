package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYX440EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYX440() {
    var testKit = EventSourcedTestKit.of("va-east-440", DGYX440Entity::new);

    var typed = new DGYX440Entity.PrimaryRecord("1001", "va-east", "45.86", "3261204", "3261204", "3261204", "0", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(DGYX440Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYX440Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYX440Entity::recordRpcCall)
        .invoke(new DGYX440Entity.RpcCommand("DGYX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYX");
    assertThat(state.packageIen()).isEqualTo(440);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYX440Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-440", DGYX440Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^3261204^3261204^0^3261204^3261204");
    var r = testKit.method(DGYX440Entity::ingestRawFileManNodes)
        .invoke(new DGYX440Entity.RawFileManNodeCommand("45.86", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.closeoutDate()).isEqualTo("3261204");
    assertThat(parsed.okToXmitPtfTransactions()).isEqualTo("3261204");
    assertThat(parsed.currentlyActive()).isEqualTo("0");
    assertThat(parsed.censusPeriodStartDate()).isEqualTo("3261204");
    assertThat(parsed.workfileLastUpdated()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-440", DGYX440Entity::new);
    var res = testKit.method(DGYX440Entity::upsertRecord)
        .invoke(new DGYX440Entity.RecordEntry("45.86", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
