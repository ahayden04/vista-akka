package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ROR540EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForROR540() {
    var testKit = EventSourcedTestKit.of("va-east-540", ROR540Entity::new);

    var typed = new ROR540Entity.PrimaryRecord("1001", "va-east", "798", "101", "101", "3261204", "3261204", "0", "0", "0", "3261204", "3261204", "101", "3261204", "101", "3261204", "3261204", "VAL_MESSAGEID", "0", "VAL_PENDINGPATIENTCOMMENT", Map.of("station", "500"));
    var r1 = testKit.method(ROR540Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ROR540Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ROR540Entity::recordRpcCall)
        .invoke(new ROR540Entity.RpcCommand("ROR GET M VERSION", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ROR");
    assertThat(state.packageIen()).isEqualTo(540);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ROR540Entity.FILE_SCHEMAS.size()).isEqualTo(20);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-540", ROR540Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^3261204^0^0^0^3261204^3261204^101^3261204^101");
    var r = testKit.method(ROR540Entity::ingestRawFileManNodes)
        .invoke(new ROR540Entity.RawFileManNodeCommand("798", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.registry()).isEqualTo("101");
    assertThat(parsed.dateEntered()).isEqualTo("3261204");
    assertThat(parsed.dateConfirmed()).isEqualTo("3261204");
    assertThat(parsed.status()).isEqualTo("0");
    assertThat(parsed.updateDemographics()).isEqualTo("0");
    assertThat(parsed.updateLocalRegistryData()).isEqualTo("0");
    assertThat(parsed.demographicsUpdated()).isEqualTo("3261204");
    assertThat(parsed.localDataUpdated()).isEqualTo("3261204");
    assertThat(parsed.confirmedBy()).isEqualTo("101");
    assertThat(parsed.dateDeleted()).isEqualTo("3261204");
    assertThat(parsed.deletedBy()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-540", ROR540Entity::new);
    var res = testKit.method(ROR540Entity::upsertRecord)
        .invoke(new ROR540Entity.RecordEntry("798", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
