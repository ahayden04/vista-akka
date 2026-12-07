package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRXP490EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRXP490() {
    var testKit = EventSourcedTestKit.of("va-east-490", PRXP490Entity::new);

    var typed = new PRXP490Entity.PrimaryRecord("1001", "va-east", "442", "VAL_PURCHASEORDERNUMBER", "101", "VAL_FCP", "VAL_APPROPRIATION", "VAL_COSTCENTER", "101", 42.0, "101", 42.0, "3261204", 42.0, "101", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRXP490Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRXP490Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRXP490Entity::recordRpcCall)
        .invoke(new PRXP490Entity.RpcCommand("PRXP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRXP");
    assertThat(state.packageIen()).isEqualTo(490);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRXP490Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-490", PRXP490Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PURCHASEORDERNUMBER^101^VAL_FCP^VAL_APPROPRIATION^VAL_COSTCENTER^101^42.0^101^42.0^3261204^42.0^101^42.0^42.0^42.0^42.0^42.0^42.0");
    var r = testKit.method(PRXP490Entity::ingestRawFileManNodes)
        .invoke(new PRXP490Entity.RawFileManNodeCommand("442", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.purchaseOrderNumber()).isEqualTo("VAL_PURCHASEORDERNUMBER");
    assertThat(parsed.methodOfProcessing()).isEqualTo("101");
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
    var testKit = EventSourcedTestKit.of("va-east-neg-490", PRXP490Entity::new);
    var res = testKit.method(PRXP490Entity::upsertRecord)
        .invoke(new PRXP490Entity.RecordEntry("442", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
