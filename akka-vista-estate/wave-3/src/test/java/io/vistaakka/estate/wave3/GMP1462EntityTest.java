package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMP1462EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMP1462() {
    var testKit = EventSourcedTestKit.of("va-east-462", GMP1462Entity::new);

    var typed = new GMP1462Entity.PrimaryRecord("1001", "va-east", "125.99", "VAL_NAME", "1", "1", "1", "C", "1", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(GMP1462Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMP1462Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMP1462Entity::recordRpcCall)
        .invoke(new GMP1462Entity.RpcCommand("GMP1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMP1");
    assertThat(state.packageIen()).isEqualTo(462);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMP1462Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-462", GMP1462Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^1^1^1^C^1");
    var r = testKit.method(GMP1462Entity::ingestRawFileManNodes)
        .invoke(new GMP1462Entity.RawFileManNodeCommand("125.99", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.verifyTranscribedProblems()).isEqualTo("1");
    assertThat(parsed.promptForChartCopy()).isEqualTo("1");
    assertThat(parsed.useClinicalLexicon()).isEqualTo("1");
    assertThat(parsed.displayOrder()).isEqualTo("C");
    assertThat(parsed.screenDuplicateEntries()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-462", GMP1462Entity::new);
    var res = testKit.method(GMP1462Entity::upsertRecord)
        .invoke(new GMP1462Entity.RecordEntry("125.99", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
