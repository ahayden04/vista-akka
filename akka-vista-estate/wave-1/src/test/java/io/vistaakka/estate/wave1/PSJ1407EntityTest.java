package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSJ1407EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSJ1407() {
    var testKit = EventSourcedTestKit.of("va-east-407", PSJ1407Entity::new);

    var typed = new PSJ1407Entity.PrimaryRecord("1001", "va-east", "57.1", "VAL_NAME", "101", "1", "101", "101", "VAL_SCHEDULE", "VAL_DOSAGEORDERED", "VAL_INFUSIONRATE", "1", Map.of("station", "500"));
    var r1 = testKit.method(PSJ1407Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSJ1407Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSJ1407Entity::recordRpcCall)
        .invoke(new PSJ1407Entity.RpcCommand("PSJ1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSJ1");
    assertThat(state.packageIen()).isEqualTo(407);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSJ1407Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-407", PSJ1407Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^1");
    var r = testKit.method(PSJ1407Entity::ingestRawFileManNodes)
        .invoke(new PSJ1407Entity.RawFileManNodeCommand("57.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.protocol()).isEqualTo("101");
    assertThat(parsed.type()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-407", PSJ1407Entity::new);
    var res = testKit.method(PSJ1407Entity::upsertRecord)
        .invoke(new PSJ1407Entity.RecordEntry("57.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
