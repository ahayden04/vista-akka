package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class A1A3155EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForA1A3155() {
    var testKit = EventSourcedTestKit.of("va-east-155", A1A3155Entity::new);

    var typed = new A1A3155Entity.PrimaryRecord("1001", "va-east", "45", "101", "3261204", 42.0, "1", "VAL_SUFFIX", "0", "101", "3261204", "101", "AS", "1", "101", "101", "3261204", 42.0, "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(A1A3155Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(A1A3155Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(A1A3155Entity::recordRpcCall)
        .invoke(new A1A3155Entity.RpcCommand("A1A3_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("A1A3");
    assertThat(state.packageIen()).isEqualTo(155);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(A1A3155Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-155", A1A3155Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^42.0^1^VAL_SUFFIX^0^101^3261204^101^AS^1^101^101^3261204");
    var r = testKit.method(A1A3155Entity::ingestRawFileManNodes)
        .invoke(new A1A3155Entity.RawFileManNodeCommand("45", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.admissionDate()).isEqualTo("3261204");
    assertThat(parsed.facility()).isEqualTo(42.0);
    assertThat(parsed.feeBasis()).isEqualTo("1");
    assertThat(parsed.suffix()).isEqualTo("VAL_SUFFIX");
    assertThat(parsed.status()).isEqualTo("0");
    assertThat(parsed.closedOutBy()).isEqualTo("101");
    assertThat(parsed.firstClosedOutAt()).isEqualTo("3261204");
    assertThat(parsed.closeOutFile()).isEqualTo("101");
    assertThat(parsed.meansTestIndicator()).isEqualTo("AS");
    assertThat(parsed.typeOfRecord()).isEqualTo("1");
    assertThat(parsed.correspondingPtfRecord()).isEqualTo("101");
    assertThat(parsed.censusDate()).isEqualTo("101");
    assertThat(parsed.initialDateOfService()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-155", A1A3155Entity::new);
    var res = testKit.method(A1A3155Entity::upsertRecord)
        .invoke(new A1A3155Entity.RecordEntry("45", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
