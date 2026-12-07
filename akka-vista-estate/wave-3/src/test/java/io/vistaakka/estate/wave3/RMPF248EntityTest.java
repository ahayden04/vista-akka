package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RMPF248EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRMPF248() {
    var testKit = EventSourcedTestKit.of("va-east-248", RMPF248Entity::new);

    var typed = new RMPF248Entity.PrimaryRecord("1001", "va-east", "791811", "VAL_ITEMNAME", "VAL_MAKE", "101", 42.0, "VAL_NSN", 42.0, "0", 42.0, "01 A", "1", Map.of("station", "500"));
    var r1 = testKit.method(RMPF248Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RMPF248Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RMPF248Entity::recordRpcCall)
        .invoke(new RMPF248Entity.RpcCommand("RMPFDEMOG", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RMPF");
    assertThat(state.packageIen()).isEqualTo(248);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RMPF248Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-248", RMPF248Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ITEMNAME^VAL_MAKE^101^42.0^VAL_NSN^42.0^0^42.0^01 A");
    var r = testKit.method(RMPF248Entity::ingestRawFileManNodes)
        .invoke(new RMPF248Entity.RawFileManNodeCommand("791811", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.itemName()).isEqualTo("VAL_ITEMNAME");
    assertThat(parsed.make()).isEqualTo("VAL_MAKE");
    assertThat(parsed.productGroup()).isEqualTo("101");
    assertThat(parsed.cost()).isEqualTo(42.0);
    assertThat(parsed.nsn()).isEqualTo("VAL_NSN");
    assertThat(parsed.currentMarkup()).isEqualTo(42.0);
    assertThat(parsed.requiresSecondBatteryType()).isEqualTo("0");
    assertThat(parsed.unitOfIssue()).isEqualTo(42.0);
    assertThat(parsed.amisCodeForProsthetics()).isEqualTo("01 A");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-248", RMPF248Entity::new);
    var res = testKit.method(RMPF248Entity::upsertRecord)
        .invoke(new RMPF248Entity.RecordEntry("791811", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
