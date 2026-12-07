package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBQY466EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBQY466() {
    var testKit = EventSourcedTestKit.of("va-east-466", IBQY466Entity::new);

    var typed = new IBQY466Entity.PrimaryRecord("1001", "va-east", "356.1", "3261204", "101", 42.0, "101", "101", "1", "101", "101", "101", "1", "1", "101", "101", "1", "1", "3261204", "0", "101", Map.of("station", "500"));
    var r1 = testKit.method(IBQY466Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBQY466Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBQY466Entity::recordRpcCall)
        .invoke(new IBQY466Entity.RpcCommand("IBQY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBQY");
    assertThat(state.packageIen()).isEqualTo(466);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBQY466Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-466", IBQY466Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^42.0^101^101^1^101^101^101^1^1^101^101^1^^^^^1^3261204^0^101");
    var r = testKit.method(IBQY466Entity::ingestRawFileManNodes)
        .invoke(new IBQY466Entity.RawFileManNodeCommand("356.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.reviewDate()).isEqualTo("3261204");
    assertThat(parsed.trackingId()).isEqualTo("101");
    assertThat(parsed.dayForReview()).isEqualTo(42.0);
    assertThat(parsed.severityOfIllness()).isEqualTo("101");
    assertThat(parsed.intensityOfService()).isEqualTo("101");
    assertThat(parsed.criteriaMetIn24Hours()).isEqualTo("1");
    assertThat(parsed.specialtyForReview()).isEqualTo("101");
    assertThat(parsed.specializedUnitSi()).isEqualTo("101");
    assertThat(parsed.specializedUnitIs()).isEqualTo("101");
    assertThat(parsed.providerInterviewed()).isEqualTo("1");
    assertThat(parsed.admissionDecisionInfluenced()).isEqualTo("1");
    assertThat(parsed.dCScreensMet()).isEqualTo("101");
    assertThat(parsed.specialCareDCScreensMet()).isEqualTo("101");
    assertThat(parsed.siIsApplyAllDays()).isEqualTo("1");
    assertThat(parsed.active()).isEqualTo("1");
    assertThat(parsed.nextReviewDate()).isEqualTo("3261204");
    assertThat(parsed.reviewStatus()).isEqualTo("0");
    assertThat(parsed.typeOfReview()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-466", IBQY466Entity::new);
    var res = testKit.method(IBQY466Entity::upsertRecord)
        .invoke(new IBQY466Entity.RecordEntry("356.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
