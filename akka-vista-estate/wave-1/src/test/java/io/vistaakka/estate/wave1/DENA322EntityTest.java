package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DENA322EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDENA322() {
    var testKit = EventSourcedTestKit.of("va-east-322", DENA322Entity::new);

    var typed = new DENA322Entity.PrimaryRecord("1001", "va-east", "220.6", "VAL_NAME", 42.0, "VAL_PREVIOUS", "VAL_SECURITY", "VAL_RIGHTLINKED", 42.0, "VAL_DESCRIPTION", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DENA322Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DENA322Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DENA322Entity::recordRpcCall)
        .invoke(new DENA322Entity.RpcCommand("DENA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DENA");
    assertThat(state.packageIen()).isEqualTo(322);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DENA322Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-322", DENA322Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^VAL_PREVIOUS^VAL_SECURITY^VAL_RIGHTLINKED^42.0^VAL_DESCRIPTION^42.0^42.0");
    var r = testKit.method(DENA322Entity::ingestRawFileManNodes)
        .invoke(new DENA322Entity.RawFileManNodeCommand("220.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.maxline()).isEqualTo(42.0);
    assertThat(parsed.previous()).isEqualTo("VAL_PREVIOUS");
    assertThat(parsed.security()).isEqualTo("VAL_SECURITY");
    assertThat(parsed.rightlinked()).isEqualTo("VAL_RIGHTLINKED");
    assertThat(parsed.ddNumber()).isEqualTo(42.0);
    assertThat(parsed.description()).isEqualTo("VAL_DESCRIPTION");
    assertThat(parsed.fileLevel()).isEqualTo(42.0);
    assertThat(parsed.highestNumberUsed()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-322", DENA322Entity::new);
    var res = testKit.method(DENA322Entity::upsertRecord)
        .invoke(new DENA322Entity.RecordEntry("220.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
