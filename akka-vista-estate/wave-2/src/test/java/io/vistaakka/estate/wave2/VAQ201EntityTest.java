package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VAQ201EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVAQ201() {
    var testKit = EventSourcedTestKit.of("va-east-201", VAQ201Entity::new);

    var typed = new VAQ201Entity.PrimaryRecord("1001", "va-east", "394.71", "VAL_DATASEGMENTNAME", "VAL_ABBREVIATION", "1", "101", "VAL_MAXIMUMTIMELIMIT", 42.0, "VAL_EXTRACTIONMETHOD", "VAL_DISPLAYMETHOD", Map.of("station", "500"));
    var r1 = testKit.method(VAQ201Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VAQ201Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VAQ201Entity::recordRpcCall)
        .invoke(new VAQ201Entity.RpcCommand("VAQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VAQ");
    assertThat(state.packageIen()).isEqualTo(201);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VAQ201Entity.FILE_SCHEMAS.size()).isEqualTo(19);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-201", VAQ201Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_DATASEGMENTNAME^VAL_ABBREVIATION^1^101^VAL_MAXIMUMTIMELIMIT^42.0");
    var r = testKit.method(VAQ201Entity::ingestRawFileManNodes)
        .invoke(new VAQ201Entity.RawFileManNodeCommand("394.71", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dataSegmentName()).isEqualTo("VAL_DATASEGMENTNAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.extractIsDisplayReady()).isEqualTo("1");
    assertThat(parsed.healthSummaryComponent()).isEqualTo("101");
    assertThat(parsed.maximumTimeLimit()).isEqualTo("VAL_MAXIMUMTIMELIMIT");
    assertThat(parsed.maximumOccurrenceLimit()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-201", VAQ201Entity::new);
    var res = testKit.method(VAQ201Entity::upsertRecord)
        .invoke(new VAQ201Entity.RecordEntry("394.71", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
