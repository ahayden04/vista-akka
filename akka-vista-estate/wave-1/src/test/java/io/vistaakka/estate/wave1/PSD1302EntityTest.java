package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSD1302EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSD1302() {
    var testKit = EventSourcedTestKit.of("va-east-302", PSD1302Entity::new);

    var typed = new PSD1302Entity.PrimaryRecord("1001", "va-east", "58.81", 42.0, "101", "101", "3261204", "101", 42.0, "101", "101", "101", 42.0, "101", "101", "VAL_MANUFACTURER", "VAL_LOT", "3261204", "VAL_REASON", "VAL_PHARMACYDISPENSING", "101", Map.of("station", "500"));
    var r1 = testKit.method(PSD1302Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSD1302Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSD1302Entity::recordRpcCall)
        .invoke(new PSD1302Entity.RpcCommand("PSD1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSD1");
    assertThat(state.packageIen()).isEqualTo(302);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSD1302Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-302", PSD1302Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^3261204^101^42.0^101^101^101^42.0^101^101^VAL_MANUFACTURER^VAL_LOT^3261204^VAL_REASON^VAL_PHARMACYDISPENSING^101");
    var r = testKit.method(PSD1302Entity::ingestRawFileManNodes)
        .invoke(new PSD1302Entity.RawFileManNodeCommand("58.81", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.transactionNumber()).isEqualTo(42.0);
    assertThat(parsed.type()).isEqualTo("101");
    assertThat(parsed.pharmacyLocation()).isEqualTo("101");
    assertThat(parsed.dateTime()).isEqualTo("3261204");
    assertThat(parsed.drug()).isEqualTo("101");
    assertThat(parsed.quantity()).isEqualTo(42.0);
    assertThat(parsed.transactor()).isEqualTo("101");
    assertThat(parsed.controlPointActivity()).isEqualTo("101");
    assertThat(parsed.purchaseOrderNumber()).isEqualTo("101");
    assertThat(parsed.balanceForward()).isEqualTo(42.0);
    assertThat(parsed.orderStatus()).isEqualTo("101");
    assertThat(parsed.completionStatus()).isEqualTo("101");
    assertThat(parsed.manufacturer()).isEqualTo("VAL_MANUFACTURER");
    assertThat(parsed.lot()).isEqualTo("VAL_LOT");
    assertThat(parsed.expirationDate()).isEqualTo("3261204");
    assertThat(parsed.reason()).isEqualTo("VAL_REASON");
    assertThat(parsed.pharmacyDispensing()).isEqualTo("VAL_PHARMACYDISPENSING");
    assertThat(parsed.naou()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-302", PSD1302Entity::new);
    var res = testKit.method(PSD1302Entity::upsertRecord)
        .invoke(new PSD1302Entity.RecordEntry("58.81", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
