package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MK310EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMK310() {
    var testKit = EventSourcedTestKit.of("va-east-310", MK310Entity::new);

    var typed = new MK310Entity.PrimaryRecord("1001", "va-east", "45", "101", "3261204", 42.0, "1", "VAL_SUFFIX", "0", "101", "3261204", "101", "AS", "1", "101", "101", "3261204", 42.0, "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(MK310Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MK310Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MK310Entity::recordRpcCall)
        .invoke(new MK310Entity.RpcCommand("MK_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MK");
    assertThat(state.packageIen()).isEqualTo(310);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MK310Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-310", MK310Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^42.0^1^VAL_SUFFIX^0^101^3261204^101^AS^1^101^101^3261204");
    var r = testKit.method(MK310Entity::ingestRawFileManNodes)
        .invoke(new MK310Entity.RawFileManNodeCommand("45", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-310", MK310Entity::new);
    var res = testKit.method(MK310Entity::upsertRecord)
        .invoke(new MK310Entity.RecordEntry("45", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
