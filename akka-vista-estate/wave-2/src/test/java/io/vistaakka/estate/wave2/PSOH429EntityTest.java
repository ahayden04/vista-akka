package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOH429EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOH429() {
    var testKit = EventSourcedTestKit.of("va-east-429", PSOH429Entity::new);

    var typed = new PSOH429Entity.PrimaryRecord("1001", "va-east", "52.11", "101", 42.0, "101", "101", "3261204", 42.0, 42.0, "0", "0", "VAL_NAME", 42.0, 42.0, "VAL_MULTIRX", Map.of("station", "500"));
    var r1 = testKit.method(PSOH429Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOH429Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOH429Entity::recordRpcCall)
        .invoke(new PSOH429Entity.RpcCommand("PSOH_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOH");
    assertThat(state.packageIen()).isEqualTo(429);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOH429Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-429", PSOH429Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^42.0^101^101^3261204^42.0^42.0^0^0");
    var r = testKit.method(PSOH429Entity::ingestRawFileManNodes)
        .invoke(new PSOH429Entity.RawFileManNodeCommand("52.11", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.ticket()).isEqualTo(42.0);
    assertThat(parsed.displayGroup()).isEqualTo("101");
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.loginDate()).isEqualTo("3261204");
    assertThat(parsed.timeIn()).isEqualTo(42.0);
    assertThat(parsed.timeReadyHhmm()).isEqualTo(42.0);
    assertThat(parsed.pickedUp()).isEqualTo("0");
    assertThat(parsed.suspenseDivision()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-429", PSOH429Entity::new);
    var res = testKit.method(PSOH429Entity::upsertRecord)
        .invoke(new PSOH429Entity.RecordEntry("52.11", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
