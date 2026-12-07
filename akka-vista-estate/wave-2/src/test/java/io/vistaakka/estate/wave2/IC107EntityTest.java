package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IC107EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIC107() {
    var testKit = EventSourcedTestKit.of("va-east-107", IC107Entity::new);

    var typed = new IC107Entity.PrimaryRecord("1001", "va-east", "80", "VAL_CODENUMBER", "101", "101", "VAL_IDENTIFIER", "1", 42.0, "0", "1", "1", "0", Map.of("station", "500"));
    var r1 = testKit.method(IC107Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IC107Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IC107Entity::recordRpcCall)
        .invoke(new IC107Entity.RpcCommand("IC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IC");
    assertThat(state.packageIen()).isEqualTo(107);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IC107Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-107", IC107Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CODENUMBER");
    var r = testKit.method(IC107Entity::ingestRawFileManNodes)
        .invoke(new IC107Entity.RawFileManNodeCommand("80", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.codeNumber()).isEqualTo("VAL_CODENUMBER");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-107", IC107Entity::new);
    var res = testKit.method(IC107Entity::upsertRecord)
        .invoke(new IC107Entity.RecordEntry("80", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
