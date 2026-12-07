package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRMQ149EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRMQ149() {
    var testKit = EventSourcedTestKit.of("va-east-149", PRMQ149Entity::new);

    var typed = new PRMQ149Entity.PrimaryRecord("1001", "va-east", "513.85", "VAL_NAME", 42.0, "1", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(PRMQ149Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRMQ149Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRMQ149Entity::recordRpcCall)
        .invoke(new PRMQ149Entity.RpcCommand("PRMQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRMQ");
    assertThat(state.packageIen()).isEqualTo(149);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRMQ149Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-149", PRMQ149Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^1^101");
    var r = testKit.method(PRMQ149Entity::ingestRawFileManNodes)
        .invoke(new PRMQ149Entity.RawFileManNodeCommand("513.85", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.percentSample()).isEqualTo(42.0);
    assertThat(parsed.nextScheduledReview()).isEqualTo("1");
    assertThat(parsed.medicareCode()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-149", PRMQ149Entity::new);
    var res = testKit.method(PRMQ149Entity::upsertRecord)
        .invoke(new PRMQ149Entity.RecordEntry("513.85", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
