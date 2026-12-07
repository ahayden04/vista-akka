package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LEX512EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLEX512() {
    var testKit = EventSourcedTestKit.of("va-east-512", LEX512Entity::new);

    var typed = new LEX512Entity.PrimaryRecord("1001", "va-east", "757.001", "101", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(LEX512Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LEX512Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LEX512Entity::recordRpcCall)
        .invoke(new LEX512Entity.RpcCommand("LEX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LEX");
    assertThat(state.packageIen()).isEqualTo(512);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LEX512Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-512", LEX512Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^42.0^42.0");
    var r = testKit.method(LEX512Entity::ingestRawFileManNodes)
        .invoke(new LEX512Entity.RawFileManNodeCommand("757.001", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.majorConcept()).isEqualTo("101");
    assertThat(parsed.originatingValue()).isEqualTo(42.0);
    assertThat(parsed.frequency()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-512", LEX512Entity::new);
    var res = testKit.method(LEX512Entity::upsertRecord)
        .invoke(new LEX512Entity.RecordEntry("757.001", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
