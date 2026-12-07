package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBYA430EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBYA430() {
    var testKit = EventSourcedTestKit.of("va-east-430", IBYA430Entity::new);

    var typed = new IBYA430Entity.PrimaryRecord("1001", "va-east", "355.3", "101", "1", "VAL_GROUPNAME", "VAL_GROUPNUMBER", "1", "1", "1", "1", "101", "101", "0", "1", "VAL_PLANFILINGTIMEFRAME", "A", "16", "101", 42.0, "3261204", Map.of("station", "500"));
    var r1 = testKit.method(IBYA430Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBYA430Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBYA430Entity::recordRpcCall)
        .invoke(new IBYA430Entity.RpcCommand("IBYA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBYA");
    assertThat(state.packageIen()).isEqualTo(430);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBYA430Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-430", IBYA430Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^1^VAL_GROUPNAME^VAL_GROUPNUMBER^1^1^1^1^101^101^0^1^VAL_PLANFILINGTIMEFRAME^A^16^101^42.0");
    var r = testKit.method(IBYA430Entity::ingestRawFileManNodes)
        .invoke(new IBYA430Entity.RawFileManNodeCommand("355.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.insuranceCompany()).isEqualTo("101");
    assertThat(parsed.isThisAGroupPolicy()).isEqualTo("1");
    assertThat(parsed.groupName()).isEqualTo("VAL_GROUPNAME");
    assertThat(parsed.groupNumber()).isEqualTo("VAL_GROUPNUMBER");
    assertThat(parsed.isUtilizationReviewRequired()).isEqualTo("1");
    assertThat(parsed.isPreCertificationRequired()).isEqualTo("1");
    assertThat(parsed.excludePreExistingCondition()).isEqualTo("1");
    assertThat(parsed.benefitsAssignable()).isEqualTo("1");
    assertThat(parsed.typeOfPlan()).isEqualTo("101");
    assertThat(parsed.individualPolicyPatient()).isEqualTo("101");
    assertThat(parsed.inactive()).isEqualTo("0");
    assertThat(parsed.ambulatoryCareCertification()).isEqualTo("1");
    assertThat(parsed.planFilingTimeFrame()).isEqualTo("VAL_PLANFILINGTIMEFRAME");
    assertThat(parsed.planCategory()).isEqualTo("A");
    assertThat(parsed.electronicPlanType()).isEqualTo("16");
    assertThat(parsed.planStandardFtf()).isEqualTo("101");
    assertThat(parsed.planStandardFtfValue()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-430", IBYA430Entity::new);
    var res = testKit.method(IBYA430Entity::upsertRecord)
        .invoke(new IBYA430Entity.RecordEntry("355.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
