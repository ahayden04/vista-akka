package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRXJ486EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRXJ486() {
    var testKit = EventSourcedTestKit.of("va-east-486", PRXJ486Entity::new);

    var typed = new PRXJ486Entity.PrimaryRecord("1001", "va-east", "443.6", "VAL_PURCHASEORDERNUMBER", "101", "VAL_FCP", "VAL_APPROPRIATION", "VAL_COSTCENTER", "101", 42.0, "101", 42.0, "3261204", 42.0, "101", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRXJ486Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRXJ486Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRXJ486Entity::recordRpcCall)
        .invoke(new PRXJ486Entity.RpcCommand("PRXJ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRXJ");
    assertThat(state.packageIen()).isEqualTo(486);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRXJ486Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-486", PRXJ486Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PURCHASEORDERNUMBER^101^VAL_FCP^VAL_APPROPRIATION^VAL_COSTCENTER^101^42.0^101^42.0^3261204^42.0^101^42.0^42.0^42.0^42.0^42.0^42.0");
    var r = testKit.method(PRXJ486Entity::ingestRawFileManNodes)
        .invoke(new PRXJ486Entity.RawFileManNodeCommand("443.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.purchaseOrderNumber()).isEqualTo("VAL_PURCHASEORDERNUMBER");
    assertThat(parsed.methodOfPayment()).isEqualTo("101");
    assertThat(parsed.fcp()).isEqualTo("VAL_FCP");
    assertThat(parsed.appropriation()).isEqualTo("VAL_APPROPRIATION");
    assertThat(parsed.costCenter()).isEqualTo("VAL_COSTCENTER");
    assertThat(parsed.subaccount1()).isEqualTo("101");
    assertThat(parsed.subamount1()).isEqualTo(42.0);
    assertThat(parsed.subaccount2()).isEqualTo("101");
    assertThat(parsed.subamount2()).isEqualTo(42.0);
    assertThat(parsed.deliveryDate()).isEqualTo("3261204");
    assertThat(parsed.estimatedCost()).isEqualTo(42.0);
    assertThat(parsed.primary2237()).isEqualTo("101");
    assertThat(parsed.estShippingAndOrHandling()).isEqualTo(42.0);
    assertThat(parsed.lineItemCount()).isEqualTo(42.0);
    assertThat(parsed.totalAmount()).isEqualTo(42.0);
    assertThat(parsed.netAmount()).isEqualTo(42.0);
    assertThat(parsed.liquidatedAmount()).isEqualTo(42.0);
    assertThat(parsed.estShippingLineItemNo()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-486", PRXJ486Entity::new);
    var res = testKit.method(PRXJ486Entity::upsertRecord)
        .invoke(new PRXJ486Entity.RecordEntry("443.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
