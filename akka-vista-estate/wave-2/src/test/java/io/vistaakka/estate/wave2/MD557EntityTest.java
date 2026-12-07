package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MD557EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMD557() {
    var testKit = EventSourcedTestKit.of("va-east-557", MD557Entity::new);

    var typed = new MD557Entity.PrimaryRecord("1001", "va-east", "704.103", "101", 42.0, "101", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(MD557Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MD557Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MD557Entity::recordRpcCall)
        .invoke(new MD557Entity.RpcCommand("MD TMDUSER", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MD");
    assertThat(state.packageIen()).isEqualTo(557);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MD557Entity.FILE_SCHEMAS.size()).isEqualTo(43);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-557", MD557Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^42.0^101^42.0");
    var r = testKit.method(MD557Entity::ingestRawFileManNodes)
        .invoke(new MD557Entity.RawFileManNodeCommand("704.103", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.termId()).isEqualTo("101");
    assertThat(parsed.qualifierOrder()).isEqualTo(42.0);
    assertThat(parsed.qualifierId()).isEqualTo("101");
    assertThat(parsed.ranking()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-557", MD557Entity::new);
    var res = testKit.method(MD557Entity::upsertRecord)
        .invoke(new MD557Entity.RecordEntry("704.103", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
