package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYU431EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYU431() {
    var testKit = EventSourcedTestKit.of("va-east-431", DGYU431Entity::new);

    var typed = new DGYU431Entity.PrimaryRecord("1001", "va-east", "45", "101", "3261204", 42.0, "1", "VAL_SUFFIX", "0", "101", "3261204", "101", "AS", "1", "101", "101", "3261204", 42.0, "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYU431Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYU431Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYU431Entity::recordRpcCall)
        .invoke(new DGYU431Entity.RpcCommand("DGYU_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYU");
    assertThat(state.packageIen()).isEqualTo(431);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYU431Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-431", DGYU431Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^42.0^1^VAL_SUFFIX^0^101^3261204^101^AS^1^101^101^3261204");
    var r = testKit.method(DGYU431Entity::ingestRawFileManNodes)
        .invoke(new DGYU431Entity.RawFileManNodeCommand("45", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-431", DGYU431Entity::new);
    var res = testKit.method(DGYU431Entity::upsertRecord)
        .invoke(new DGYU431Entity.RecordEntry("45", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
