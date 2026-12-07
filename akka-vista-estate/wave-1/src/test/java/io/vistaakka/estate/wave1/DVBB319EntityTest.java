package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVBB319EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVBB319() {
    var testKit = EventSourcedTestKit.of("va-east-319", DVBB319Entity::new);

    var typed = new DVBB319Entity.PrimaryRecord("1001", "va-east", "396.4", 42.0, "101", "101", "O", "Y", "3261204", "VAL_EXAMININGPHYSICIAN", "Y", "C", "VAL_DOCTORSELECTRONICSIGNATURE", "101", "VAL_ORIGINALPROVIDER", "101", "3261204", "101", "3261204", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(DVBB319Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVBB319Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVBB319Entity::recordRpcCall)
        .invoke(new DVBB319Entity.RpcCommand("DVBB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVBB");
    assertThat(state.packageIen()).isEqualTo(319);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVBB319Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-319", DVBB319Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^O^Y^3261204^VAL_EXAMININGPHYSICIAN^Y^C^VAL_DOCTORSELECTRONICSIGNATURE^101^VAL_ORIGINALPROVIDER^101^3261204");
    var r = testKit.method(DVBB319Entity::ingestRawFileManNodes)
        .invoke(new DVBB319Entity.RawFileManNodeCommand("396.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.examReferenceNumber()).isEqualTo(42.0);
    assertThat(parsed.f_02_2507Request()).isEqualTo("101");
    assertThat(parsed.examType()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("O");
    assertThat(parsed.workSheetPrinted()).isEqualTo("Y");
    assertThat(parsed.dateOfExam()).isEqualTo("3261204");
    assertThat(parsed.examiningPhysician()).isEqualTo("VAL_EXAMININGPHYSICIAN");
    assertThat(parsed.feeExam()).isEqualTo("Y");
    assertThat(parsed.examPlace()).isEqualTo("C");
    assertThat(parsed.doctorSElectronicSignature()).isEqualTo("VAL_DOCTORSELECTRONICSIGNATURE");
    assertThat(parsed.insufficientReason()).isEqualTo("101");
    assertThat(parsed.originalProvider()).isEqualTo("VAL_ORIGINALPROVIDER");
    assertThat(parsed.tiuDocumentId()).isEqualTo("101");
    assertThat(parsed.dateTranscriptionComplete()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-319", DVBB319Entity::new);
    var res = testKit.method(DVBB319Entity::upsertRecord)
        .invoke(new DVBB319Entity.RecordEntry("396.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
