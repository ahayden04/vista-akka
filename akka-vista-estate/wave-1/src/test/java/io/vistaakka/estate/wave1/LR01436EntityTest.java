package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LR01436EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLR01436() {
    var testKit = EventSourcedTestKit.of("va-east-436", LR01436Entity::new);

    var typed = new LR01436Entity.PrimaryRecord("1001", "va-east", "63", 42.0, "101", 42.0, "1", "A", "POS", "VAL_PATINFO", "C", "VAL_REPORTROUTINGLOCATION", "101", "3261204", "101", "VAL_AGEATDEATH", "3261204", "VAL_AUTOPSYTYPIST", "3261204", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(LR01436Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LR01436Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LR01436Entity::recordRpcCall)
        .invoke(new LR01436Entity.RpcCommand("LR01_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LR01");
    assertThat(state.packageIen()).isEqualTo(436);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LR01436Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-436", LR01436Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^42.0^1^A^POS");
    var r = testKit.method(LR01436Entity::ingestRawFileManNodes)
        .invoke(new LR01436Entity.RawFileManNodeCommand("63", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.lrdfn()).isEqualTo(42.0);
    assertThat(parsed.parentFile()).isEqualTo("101");
    assertThat(parsed.name()).isEqualTo(42.0);
    assertThat(parsed.doNotTransfuse()).isEqualTo("1");
    assertThat(parsed.aboGroup()).isEqualTo("A");
    assertThat(parsed.rhType()).isEqualTo("POS");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-436", LR01436Entity::new);
    var res = testKit.method(LR01436Entity::upsertRecord)
        .invoke(new LR01436Entity.RecordEntry("63", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
