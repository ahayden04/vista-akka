package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MHV558EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMHV558() {
    var testKit = EventSourcedTestKit.of("va-east-558", MHV558Entity::new);

    var typed = new MHV558Entity.PrimaryRecord("1001", "va-east", "2275.3", "VAL_NAME", 42.0, "1", "0", "VAL_EXECUTEROUTINE", "VAL_BUILDERROUTINE", Map.of("station", "500"));
    var r1 = testKit.method(MHV558Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MHV558Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MHV558Entity::recordRpcCall)
        .invoke(new MHV558Entity.RpcCommand("MHV LOG ON", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MHV");
    assertThat(state.packageIen()).isEqualTo(558);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MHV558Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-558", MHV558Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^1^0^VAL_EXECUTEROUTINE^VAL_BUILDERROUTINE");
    var r = testKit.method(MHV558Entity::ingestRawFileManNodes)
        .invoke(new MHV558Entity.RawFileManNodeCommand("2275.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.number()).isEqualTo(42.0);
    assertThat(parsed.blocked()).isEqualTo("1");
    assertThat(parsed.realtime()).isEqualTo("0");
    assertThat(parsed.executeRoutine()).isEqualTo("VAL_EXECUTEROUTINE");
    assertThat(parsed.builderRoutine()).isEqualTo("VAL_BUILDERROUTINE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-558", MHV558Entity::new);
    var res = testKit.method(MHV558Entity::upsertRecord)
        .invoke(new MHV558Entity.RecordEntry("2275.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
