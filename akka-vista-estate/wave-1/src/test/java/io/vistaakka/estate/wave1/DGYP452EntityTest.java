package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYP452EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYP452() {
    var testKit = EventSourcedTestKit.of("va-east-452", DGYP452Entity::new);

    var typed = new DGYP452Entity.PrimaryRecord("1001", "va-east", "408.31", "3261204", "101", "101", 42.0, 42.0, "101", "3261204", "101", "3261204", "3261204", "1", 42.0, 42.0, "1", 42.0, "1", "3261204", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DGYP452Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYP452Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYP452Entity::recordRpcCall)
        .invoke(new DGYP452Entity.RpcCommand("DGYP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYP");
    assertThat(state.packageIen()).isEqualTo(452);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYP452Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-452", DGYP452Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^42.0^42.0^101^3261204^101^3261204^3261204^1^42.0^42.0^1^42.0^1^3261204^42.0");
    var r = testKit.method(DGYP452Entity::ingestRawFileManNodes)
        .invoke(new DGYP452Entity.RawFileManNodeCommand("408.31", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateOfTest()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("101");
    assertThat(parsed.income()).isEqualTo(42.0);
    assertThat(parsed.netWorth()).isEqualTo(42.0);
    assertThat(parsed.completedBy()).isEqualTo("101");
    assertThat(parsed.dateTimeCompleted()).isEqualTo("3261204");
    assertThat(parsed.categoryChangedBy()).isEqualTo("101");
    assertThat(parsed.dateTimeCategoryChanged()).isEqualTo("3261204");
    assertThat(parsed.adjudicationDateTime()).isEqualTo("3261204");
    assertThat(parsed.agreedToPayDeductible()).isEqualTo("1");
    assertThat(parsed.thresholdA()).isEqualTo(42.0);
    assertThat(parsed.thresholdB()).isEqualTo(42.0);
    assertThat(parsed.declinesToGiveIncomeInfo()).isEqualTo("1");
    assertThat(parsed.deductibleExpenses()).isEqualTo(42.0);
    assertThat(parsed.previousYearsThreshold()).isEqualTo("1");
    assertThat(parsed.noLongerRequiredDate()).isEqualTo("3261204");
    assertThat(parsed.totalDependents()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-452", DGYP452Entity::new);
    var res = testKit.method(DGYP452Entity::upsertRecord)
        .invoke(new DGYP452Entity.RecordEntry("408.31", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
