package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HBHY338EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForHBHY338() {
    var testKit = EventSourcedTestKit.of("va-east-338", HBHY338Entity::new);

    var typed = new HBHY338Entity.PrimaryRecord("1001", "va-east", "631", "101", "3261204", "101", 42.0, "VAL_ZIPCODE", "01", "101", "1", "1", "1", "1", "1", "101", "1", "3261204", "101", "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(HBHY338Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(HBHY338Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(HBHY338Entity::recordRpcCall)
        .invoke(new HBHY338Entity.RpcCommand("HBHY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("HBHY");
    assertThat(state.packageIen()).isEqualTo(338);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(HBHY338Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-338", HBHY338Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^101^42.0^VAL_ZIPCODE^01^^101^^^1^1^1^1^1^101^1^3261204^101^1^1");
    var r = testKit.method(HBHY338Entity::ingestRawFileManNodes)
        .invoke(new HBHY338Entity.RawFileManNodeCommand("631", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.evaluationDate()).isEqualTo("3261204");
    assertThat(parsed.stateCode()).isEqualTo("101");
    assertThat(parsed.countyCode()).isEqualTo(42.0);
    assertThat(parsed.zipCode()).isEqualTo("VAL_ZIPCODE");
    assertThat(parsed.eligibilityEvaluation()).isEqualTo("01");
    assertThat(parsed.periodOfService()).isEqualTo("101");
    assertThat(parsed.maritalStatusEvaluation()).isEqualTo("1");
    assertThat(parsed.livingArrangementsEval()).isEqualTo("1");
    assertThat(parsed.lastAgencyProvidingCare()).isEqualTo("1");
    assertThat(parsed.typeOfLastCareAgency()).isEqualTo("1");
    assertThat(parsed.admitRejectAction()).isEqualTo("1");
    assertThat(parsed.rejectWithdrawReason()).isEqualTo("101");
    assertThat(parsed.rejectWithdrawDisposition()).isEqualTo("1");
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.primaryDiagnosisAdmission()).isEqualTo("101");
    assertThat(parsed.visionAdmission()).isEqualTo("1");
    assertThat(parsed.hearingAdmission()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-338", HBHY338Entity::new);
    var res = testKit.method(HBHY338Entity::upsertRecord)
        .invoke(new HBHY338Entity.RecordEntry("631", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
