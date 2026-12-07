package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBY5373EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBY5373() {
    var testKit = EventSourcedTestKit.of("va-east-373", IBY5373Entity::new);

    var typed = new IBY5373Entity.PrimaryRecord("1001", "va-east", "354", "101", "3261204", "1", "101", "0", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(IBY5373Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBY5373Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBY5373Entity::recordRpcCall)
        .invoke(new IBY5373Entity.RpcCommand("IBY5_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBY5");
    assertThat(state.packageIen()).isEqualTo(373);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBY5373Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-373", IBY5373Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^^3261204^1^101");
    var r = testKit.method(IBY5373Entity::ingestRawFileManNodes)
        .invoke(new IBY5373Entity.RawFileManNodeCommand("354", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.copayExemptionStatusDate()).isEqualTo("3261204");
    assertThat(parsed.copayIncomeExemptionStatus()).isEqualTo("1");
    assertThat(parsed.copayExemptionReason()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-373", IBY5373Entity::new);
    var res = testKit.method(IBY5373Entity::upsertRecord)
        .invoke(new IBY5373Entity.RecordEntry("354", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
