package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOA116EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOA116() {
    var testKit = EventSourcedTestKit.of("va-east-116", PSOA116Entity::new);

    var typed = new PSOA116Entity.PrimaryRecord("1001", "va-east", "55", "101", "1", "0", "0", "3261204", "0", "3261204", "A", 42.0, "VAL_NARRATIVE", "101", "1", "1", "3261204", "3261204", "3261204", "VAL_CLOZAPINEREGISTRATIONNUMBER", "P", Map.of("station", "500"));
    var r1 = testKit.method(PSOA116Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOA116Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOA116Entity::recordRpcCall)
        .invoke(new PSOA116Entity.RpcCommand("PSOA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOA");
    assertThat(state.packageIen()).isEqualTo(116);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOA116Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-116", PSOA116Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^1^0^0^3261204^0^3261204^A");
    var r = testKit.method(PSOA116Entity::ingestRawFileManNodes)
        .invoke(new PSOA116Entity.RawFileManNodeCommand("55", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.cap()).isEqualTo("1");
    assertThat(parsed.mail()).isEqualTo("0");
    assertThat(parsed.dialysisPatient()).isEqualTo("0");
    assertThat(parsed.mailStatusExpirationDate()).isEqualTo("3261204");
    assertThat(parsed.rxUpdate()).isEqualTo("0");
    assertThat(parsed.firstServiceDate()).isEqualTo("3261204");
    assertThat(parsed.actualHistoricalFlag()).isEqualTo("A");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-116", PSOA116Entity::new);
    var res = testKit.method(PSOA116Entity::upsertRecord)
        .invoke(new PSOA116Entity.RecordEntry("55", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
