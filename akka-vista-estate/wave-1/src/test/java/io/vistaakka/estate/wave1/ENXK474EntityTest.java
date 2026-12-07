package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXK474EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXK474() {
    var testKit = EventSourcedTestKit.of("va-east-474", ENXK474Entity::new);

    var typed = new ENXK474Entity.PrimaryRecord("1001", "va-east", "6914", 42.0, "VAL_MFGREQUIPMENTNAME", "101", "NX", "0", "101", "3261204", "101", "VAL_MODEL", "VAL_MODELC", "VAL_SERIAL", "VAL_SERIALC", "101", "101", "101", "VAL_PURCHASEORDER", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(ENXK474Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXK474Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXK474Entity::recordRpcCall)
        .invoke(new ENXK474Entity.RpcCommand("ENXK_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXK");
    assertThat(state.packageIen()).isEqualTo(474);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXK474Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-474", ENXK474Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_MFGREQUIPMENTNAME^101^NX^0^101^3261204");
    var r = testKit.method(ENXK474Entity::ingestRawFileManNodes)
        .invoke(new ENXK474Entity.RawFileManNodeCommand("6914", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.entryNumber()).isEqualTo(42.0);
    assertThat(parsed.mfgrEquipmentName()).isEqualTo("VAL_MFGREQUIPMENTNAME");
    assertThat(parsed.parentSystem()).isEqualTo("101");
    assertThat(parsed.typeOfEntry()).isEqualTo("NX");
    assertThat(parsed.lockoutRequired()).isEqualTo("0");
    assertThat(parsed.enteredBy()).isEqualTo("101");
    assertThat(parsed.dateEntered()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-474", ENXK474Entity::new);
    var res = testKit.method(ENXK474Entity::upsertRecord)
        .invoke(new ENXK474Entity.RecordEntry("6914", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
