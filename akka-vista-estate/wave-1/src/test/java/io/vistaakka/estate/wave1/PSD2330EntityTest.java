package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSD2330EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSD2330() {
    var testKit = EventSourcedTestKit.of("va-east-330", PSD2330Entity::new);

    var typed = new PSD2330Entity.PrimaryRecord("1001", "va-east", "58.8", "VAL_PHARMACYLOCATION", "M", "101", "101", "1", "101", "1", "1", "101", "101", "1", "3261204", "1", "1", 42.0, "3261204", "1", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSD2330Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSD2330Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSD2330Entity::recordRpcCall)
        .invoke(new PSD2330Entity.RpcCommand("PSD2_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSD2");
    assertThat(state.packageIen()).isEqualTo(330);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSD2330Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-330", PSD2330Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PHARMACYLOCATION^M^101^101^1^101^1^1^101^101^1^3261204^1^1^42.0");
    var r = testKit.method(PSD2330Entity::ingestRawFileManNodes)
        .invoke(new PSD2330Entity.RawFileManNodeCommand("58.8", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.pharmacyLocation()).isEqualTo("VAL_PHARMACYLOCATION");
    assertThat(parsed.locationType()).isEqualTo("M");
    assertThat(parsed.inpatientSite()).isEqualTo("101");
    assertThat(parsed.primaryDispensingSite()).isEqualTo("101");
    assertThat(parsed.askMfgLotExpDate()).isEqualTo("1");
    assertThat(parsed.primaryInventoryPoint()).isEqualTo("101");
    assertThat(parsed.isThisPharmWorkingStock()).isEqualTo("1");
    assertThat(parsed.primeVendor()).isEqualTo("1");
    assertThat(parsed.currentPrimeVendorPo()).isEqualTo("101");
    assertThat(parsed.outpatientSite()).isEqualTo("101");
    assertThat(parsed.receiptFailureNotification()).isEqualTo("1");
    assertThat(parsed.lastUdUpdate()).isEqualTo("3261204");
    assertThat(parsed.allowOneTimeRequests()).isEqualTo("1");
    assertThat(parsed.maintainReorderLevels()).isEqualTo("1");
    assertThat(parsed.daysToKeepInvoiceData()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-330", PSD2330Entity::new);
    var res = testKit.method(PSD2330Entity::upsertRecord)
        .invoke(new PSD2330Entity.RecordEntry("58.8", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
