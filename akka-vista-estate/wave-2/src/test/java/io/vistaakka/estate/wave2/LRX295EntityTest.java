package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LRX295EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLRX295() {
    var testKit = EventSourcedTestKit.of("va-east-295", LRX295Entity::new);

    var typed = new LRX295Entity.PrimaryRecord("1001", "va-east", "69.9", "VAL_SITENAME", "1", "1", "1", "1", "0", 42.0, "1", 42.0, "0", "I", 42.0, 42.0, "1", "1", "1", "1", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(LRX295Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LRX295Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LRX295Entity::recordRpcCall)
        .invoke(new LRX295Entity.RpcCommand("LRX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LRX");
    assertThat(state.packageIen()).isEqualTo(295);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LRX295Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-295", LRX295Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SITENAME^1^1^1^1^0^42.0^1^42.0^0^I^42.0^42.0^1^1^1^1^42.0");
    var r = testKit.method(LRX295Entity::ingestRawFileManNodes)
        .invoke(new LRX295Entity.RawFileManNodeCommand("69.9", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.siteName()).isEqualTo("VAL_SITENAME");
    assertThat(parsed.askProvider()).isEqualTo("1");
    assertThat(parsed.queChHeEtcVerifiedTestS()).isEqualTo("1");
    assertThat(parsed.printLabels()).isEqualTo("1");
    assertThat(parsed.queMicroVerifiedTestsS()).isEqualTo("1");
    assertThat(parsed.allowLabToAddPatients()).isEqualTo("0");
    assertThat(parsed.daysBackForDeltaChecks()).isEqualTo(42.0);
    assertThat(parsed.choiceOfAccessionNumbers()).isEqualTo("1");
    assertThat(parsed.gracePeriodForOrders()).isEqualTo(42.0);
    assertThat(parsed.ignoreHolidays()).isEqualTo("0");
    assertThat(parsed.microReportFormat()).isEqualTo("I");
    assertThat(parsed.gracePeriodForCumulative()).isEqualTo(42.0);
    assertThat(parsed.gracePeriodForInactivity()).isEqualTo(42.0);
    assertThat(parsed.wkldStatsOn()).isEqualTo("1");
    assertThat(parsed.amisCapDefault()).isEqualTo("1");
    assertThat(parsed.defaultProvider()).isEqualTo("1");
    assertThat(parsed.combineTestDuringOrder()).isEqualTo("1");
    assertThat(parsed.bloodDonorUnitIdPrefix()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-295", LRX295Entity::new);
    var res = testKit.method(LRX295Entity::upsertRecord)
        .invoke(new LRX295Entity.RecordEntry("69.9", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
