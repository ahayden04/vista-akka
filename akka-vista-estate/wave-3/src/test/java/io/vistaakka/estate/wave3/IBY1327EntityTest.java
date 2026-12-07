package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBY1327EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBY1327() {
    var testKit = EventSourcedTestKit.of("va-east-327", IBY1327Entity::new);

    var typed = new IBY1327Entity.PrimaryRecord("1001", "va-east", "399", "VAL_BILLNUMBER", "101", "3261204", "1", "1", "1", "101", "101", "4", "p", "0", "3261204", "101", "3261204", "101", "VAL_SCATTIMEOFCARE", "101", "0", Map.of("station", "500"));
    var r1 = testKit.method(IBY1327Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBY1327Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBY1327Entity::recordRpcCall)
        .invoke(new IBY1327Entity.RpcCommand("IBY1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBY1");
    assertThat(state.packageIen()).isEqualTo(327);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBY1327Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-327", IBY1327Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_BILLNUMBER^101^3261204^1^1^1^101^101^4^^p^^0^3261204^101^3261204^101^VAL_SCATTIMEOFCARE^101^0");
    var r = testKit.method(IBY1327Entity::ingestRawFileManNodes)
        .invoke(new IBY1327Entity.RawFileManNodeCommand("399", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.billNumber()).isEqualTo("VAL_BILLNUMBER");
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.eventDate()).isEqualTo("3261204");
    assertThat(parsed.locationOfCare()).isEqualTo("1");
    assertThat(parsed.billClassification()).isEqualTo("1");
    assertThat(parsed.timeframeOfBill()).isEqualTo("1");
    assertThat(parsed.rateType()).isEqualTo("101");
    assertThat(parsed.ptfEntryNumber()).isEqualTo("101");
    assertThat(parsed.procedureCodingMethod()).isEqualTo("4");
    assertThat(parsed.whoSResponsibleForBill()).isEqualTo("p");
    assertThat(parsed.status()).isEqualTo("0");
    assertThat(parsed.statusDate()).isEqualTo("3261204");
    assertThat(parsed.billCopiedFrom()).isEqualTo("101");
    assertThat(parsed.nonVaDischargeDate()).isEqualTo("3261204");
    assertThat(parsed.primaryBill()).isEqualTo("101");
    assertThat(parsed.scAtTimeOfCare()).isEqualTo("VAL_SCATTIMEOFCARE");
    assertThat(parsed.formType()).isEqualTo("101");
    assertThat(parsed.auto()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-327", IBY1327Entity::new);
    var res = testKit.method(IBY1327Entity::upsertRecord)
        .invoke(new IBY1327Entity.RecordEntry("399", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
