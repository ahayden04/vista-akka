package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DENB381EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDENB381() {
    var testKit = EventSourcedTestKit.of("va-east-381", DENB381Entity::new);

    var typed = new DENB381Entity.PrimaryRecord("1001", "va-east", "221", "3261204", "VAL_SSN", "101", "101", "C", "101", "S", "1", 42.0, "VAL_PROVIDERNUMBER", 42.0, "1", "1", "1", 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DENB381Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DENB381Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DENB381Entity::recordRpcCall)
        .invoke(new DENB381Entity.RpcCommand("DENB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DENB");
    assertThat(state.packageIen()).isEqualTo(381);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DENB381Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-381", DENB381Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^VAL_SSN^101^101^C^101^S^1^42.0^VAL_PROVIDERNUMBER^42.0^1^1^1^42.0^42.0^42.0^42.0");
    var r = testKit.method(DENB381Entity::ingestRawFileManNodes)
        .invoke(new DENB381Entity.RawFileManNodeCommand("221", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.ssn()).isEqualTo("VAL_SSN");
    assertThat(parsed.dentalProvider()).isEqualTo("101");
    assertThat(parsed.patientPointer()).isEqualTo("101");
    assertThat(parsed.changeDelete()).isEqualTo("C");
    assertThat(parsed.bedSection()).isEqualTo("101");
    assertThat(parsed.screeningCompleteExam()).isEqualTo("S");
    assertThat(parsed.adminProcedure()).isEqualTo("1");
    assertThat(parsed.xRaysExtraoral()).isEqualTo(42.0);
    assertThat(parsed.providerNumber()).isEqualTo("VAL_PROVIDERNUMBER");
    assertThat(parsed.xRaysIntraoral()).isEqualTo(42.0);
    assertThat(parsed.prophyNaturalDentition()).isEqualTo("1");
    assertThat(parsed.prophyDenture()).isEqualTo("1");
    assertThat(parsed.operatingRoom()).isEqualTo("1");
    assertThat(parsed.neoplasmConfirmedMalignant()).isEqualTo(42.0);
    assertThat(parsed.neoplasmRemoved()).isEqualTo(42.0);
    assertThat(parsed.biopsySmear()).isEqualTo(42.0);
    assertThat(parsed.fracture()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-381", DENB381Entity::new);
    var res = testKit.method(DENB381Entity::upsertRecord)
        .invoke(new DENB381Entity.RecordEntry("221", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
