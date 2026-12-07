package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYH285EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYH285() {
    var testKit = EventSourcedTestKit.of("va-east-285", DGYH285Entity::new);

    var typed = new DGYH285Entity.PrimaryRecord("1001", "va-east", "408.21", "3261204", "101", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, "1", 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DGYH285Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYH285Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYH285Entity::recordRpcCall)
        .invoke(new DGYH285Entity.RpcCommand("DGYH_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYH");
    assertThat(state.packageIen()).isEqualTo(285);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYH285Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-285", DGYH285Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^^^^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^1^42.0^42.0^42.0");
    var r = testKit.method(DGYH285Entity::ingestRawFileManNodes)
        .invoke(new DGYH285Entity.RawFileManNodeCommand("408.21", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.year()).isEqualTo("3261204");
    assertThat(parsed.patientRelation()).isEqualTo("101");
    assertThat(parsed.retirementAndPension()).isEqualTo(42.0);
    assertThat(parsed.vaPension()).isEqualTo(42.0);
    assertThat(parsed.socialSecurityNotSsi()).isEqualTo(42.0);
    assertThat(parsed.uSCivilService()).isEqualTo(42.0);
    assertThat(parsed.uSRailroadRetirement()).isEqualTo(42.0);
    assertThat(parsed.militaryRetirement()).isEqualTo(42.0);
    assertThat(parsed.unemploymentCompensation()).isEqualTo(42.0);
    assertThat(parsed.otherRetirement()).isEqualTo(42.0);
    assertThat(parsed.totalIncomeFromEmployment()).isEqualTo(42.0);
    assertThat(parsed.interestDividendOrAnnuity()).isEqualTo(42.0);
    assertThat(parsed.workersCompOrBlackLung()).isEqualTo(42.0);
    assertThat(parsed.allOtherIncome()).isEqualTo(42.0);
    assertThat(parsed.copiedData()).isEqualTo("1");
    assertThat(parsed.spouseVaDisabilityComp()).isEqualTo(42.0);
    assertThat(parsed.courtMandated()).isEqualTo(42.0);
    assertThat(parsed.yearsEstimatedTaxableIncome()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-285", DGYH285Entity::new);
    var res = testKit.method(DGYH285Entity::upsertRecord)
        .invoke(new DGYH285Entity.RecordEntry("408.21", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
