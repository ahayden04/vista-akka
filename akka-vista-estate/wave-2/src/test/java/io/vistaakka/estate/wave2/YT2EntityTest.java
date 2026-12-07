package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class YT2EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForYT2() {
    var testKit = EventSourcedTestKit.of("va-east-2", YT2Entity::new);

    var typed = new YT2Entity.PrimaryRecord("1001", "va-east", "601.751", 42.0, 42.0, "101", Map.of("station", "500"));
    var r1 = testKit.method(YT2Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(YT2Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(YT2Entity::recordRpcCall)
        .invoke(new YT2Entity.RpcCommand("YTAPI LISTALL", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("YT");
    assertThat(state.packageIen()).isEqualTo(2);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(YT2Entity.FILE_SCHEMAS.size()).isEqualTo(30);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-2", YT2Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^42.0^101");
    var r = testKit.method(YT2Entity::ingestRawFileManNodes)
        .invoke(new YT2Entity.RawFileManNodeCommand("601.751", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.choicetypeId()).isEqualTo(42.0);
    assertThat(parsed.sequence()).isEqualTo(42.0);
    assertThat(parsed.choiceId()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-2", YT2Entity::new);
    var res = testKit.method(YT2Entity::upsertRecord)
        .invoke(new YT2Entity.RecordEntry("601.751", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
