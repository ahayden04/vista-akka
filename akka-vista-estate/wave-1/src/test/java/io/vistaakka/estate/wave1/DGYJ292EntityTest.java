package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYJ292EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYJ292() {
    var testKit = EventSourcedTestKit.of("va-east-292", DGYJ292Entity::new);

    var typed = new DGYJ292Entity.PrimaryRecord("1001", "va-east", "45.89", "101", "101", "3261204", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYJ292Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYJ292Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYJ292Entity::recordRpcCall)
        .invoke(new DGYJ292Entity.RpcCommand("DGYJ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYJ");
    assertThat(state.packageIen()).isEqualTo(292);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYJ292Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-292", DGYJ292Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^101^101");
    var r = testKit.method(DGYJ292Entity::ingestRawFileManNodes)
        .invoke(new DGYJ292Entity.RawFileManNodeCommand("45.89", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.category()).isEqualTo("101");
    assertThat(parsed.diagnosisProcedureCode()).isEqualTo("101");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.abusedSubstanceDefault()).isEqualTo("101");
    assertThat(parsed.icdVersion()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-292", DGYJ292Entity::new);
    var res = testKit.method(DGYJ292Entity::upsertRecord)
        .invoke(new DGYJ292Entity.RecordEntry("45.89", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
