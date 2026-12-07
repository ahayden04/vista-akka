package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class A2AP317EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForA2AP317() {
    var testKit = EventSourcedTestKit.of("va-east-317", A2AP317Entity::new);

    var typed = new A2AP317Entity.PrimaryRecord("1001", "va-east", "1200036", "VAL_NAME", "VAL_CURRENTVERSION", "VAL_NAMESPACE", "VAL_NONSPACENAME1", "3261204", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(A2AP317Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(A2AP317Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(A2AP317Entity::recordRpcCall)
        .invoke(new A2AP317Entity.RpcCommand("A2AP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("A2AP");
    assertThat(state.packageIen()).isEqualTo(317);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(A2AP317Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-317", A2AP317Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CURRENTVERSION^VAL_NAMESPACE^VAL_NONSPACENAME1^3261204");
    var r = testKit.method(A2AP317Entity::ingestRawFileManNodes)
        .invoke(new A2AP317Entity.RawFileManNodeCommand("1200036", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.currentVersion()).isEqualTo("VAL_CURRENTVERSION");
    assertThat(parsed.nameSpace()).isEqualTo("VAL_NAMESPACE");
    assertThat(parsed.nonspaceName1()).isEqualTo("VAL_NONSPACENAME1");
    assertThat(parsed.releaseDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-317", A2AP317Entity::new);
    var res = testKit.method(A2AP317Entity::upsertRecord)
        .invoke(new A2AP317Entity.RecordEntry("1200036", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
