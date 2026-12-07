package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRD342EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMRD342() {
    var testKit = EventSourcedTestKit.of("va-east-342", GMRD342Entity::new);

    var typed = new GMRD342Entity.PrimaryRecord("1001", "va-east", "120.87", "VAL_NAME", Map.of("station", "500"));
    var r1 = testKit.method(GMRD342Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMRD342Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMRD342Entity::recordRpcCall)
        .invoke(new GMRD342Entity.RpcCommand("GMRD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMRD");
    assertThat(state.packageIen()).isEqualTo(342);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMRD342Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-342", GMRD342Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME");
    var r = testKit.method(GMRD342Entity::ingestRawFileManNodes)
        .invoke(new GMRD342Entity.RawFileManNodeCommand("120.87", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-342", GMRD342Entity::new);
    var res = testKit.method(GMRD342Entity::upsertRecord)
        .invoke(new GMRD342Entity.RecordEntry("120.87", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
