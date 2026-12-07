package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMAA422EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMAA422() {
    var testKit = EventSourcedTestKit.of("va-east-422", GMAA422Entity::new);

    var typed = new GMAA422Entity.PrimaryRecord("1001", "va-east", "120.82", "VAL_NAME", "VAL_ALLERGYTYPE", "1", "1", "VAL_VUID", Map.of("station", "500"));
    var r1 = testKit.method(GMAA422Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMAA422Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMAA422Entity::recordRpcCall)
        .invoke(new GMAA422Entity.RpcCommand("GMAA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMAA");
    assertThat(state.packageIen()).isEqualTo(422);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMAA422Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-422", GMAA422Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ALLERGYTYPE^1");
    var r = testKit.method(GMAA422Entity::ingestRawFileManNodes)
        .invoke(new GMAA422Entity.RawFileManNodeCommand("120.82", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.allergyType()).isEqualTo("VAL_ALLERGYTYPE");
    assertThat(parsed.nationalAllergy()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-422", GMAA422Entity::new);
    var res = testKit.method(GMAA422Entity::upsertRecord)
        .invoke(new GMAA422Entity.RecordEntry("120.82", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
