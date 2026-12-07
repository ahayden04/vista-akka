package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HMP578EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForHMP578() {
    var testKit = EventSourcedTestKit.of("va-east-578", HMP578Entity::new);

    var typed = new HMP578Entity.PrimaryRecord("1001", "va-east", "800000.21", "VAL_NAME", "VAL_ABBREVIATION", "VAL_DISPLAYNAME", Map.of("station", "500"));
    var r1 = testKit.method(HMP578Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(HMP578Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(HMP578Entity::recordRpcCall)
        .invoke(new HMP578Entity.RpcCommand("HMP PATIENT ACTIVITY", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("HMP");
    assertThat(state.packageIen()).isEqualTo(578);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(HMP578Entity.FILE_SCHEMAS.size()).isEqualTo(10);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-578", HMP578Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^VAL_DISPLAYNAME");
    var r = testKit.method(HMP578Entity::ingestRawFileManNodes)
        .invoke(new HMP578Entity.RawFileManNodeCommand("800000.21", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.displayName()).isEqualTo("VAL_DISPLAYNAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-578", HMP578Entity::new);
    var res = testKit.method(HMP578Entity::upsertRecord)
        .invoke(new HMP578Entity.RecordEntry("800000.21", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
