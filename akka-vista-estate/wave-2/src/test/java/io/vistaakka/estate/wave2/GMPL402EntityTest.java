package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMPL402EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMPL402() {
    var testKit = EventSourcedTestKit.of("va-east-402", GMPL402Entity::new);

    var typed = new GMPL402Entity.PrimaryRecord("1001", "va-east", "9000011", "101", "101", "3261204", "P", "101", "101", 42.0, "3261204", "A", "3261204", "101", "T", "101", "101", "101", "101", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(GMPL402Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMPL402Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMPL402Entity::recordRpcCall)
        .invoke(new GMPL402Entity.RpcCommand("GMPLSPECAUTH SPECAUTHDEF", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMPL");
    assertThat(state.packageIen()).isEqualTo(402);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMPL402Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-402", GMPL402Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^P^101^101^42.0^3261204^^^^A^3261204");
    var r = testKit.method(GMPL402Entity::ingestRawFileManNodes)
        .invoke(new GMPL402Entity.RawFileManNodeCommand("9000011", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.diagnosis()).isEqualTo("101");
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.dateLastModified()).isEqualTo("3261204");
    assertThat(parsed.classVal()).isEqualTo("P");
    assertThat(parsed.providerNarrative()).isEqualTo("101");
    assertThat(parsed.facility()).isEqualTo("101");
    assertThat(parsed.nmbr()).isEqualTo(42.0);
    assertThat(parsed.dateEntered()).isEqualTo("3261204");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.dateOfOnset()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-402", GMPL402Entity::new);
    var res = testKit.method(GMPL402Entity::upsertRecord)
        .invoke(new GMPL402Entity.RecordEntry("9000011", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
