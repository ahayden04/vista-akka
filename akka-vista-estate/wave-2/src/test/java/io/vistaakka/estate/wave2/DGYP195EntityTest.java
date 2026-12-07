package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYP195EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYP195() {
    var testKit = EventSourcedTestKit.of("va-east-195", DGYP195Entity::new);

    var typed = new DGYP195Entity.PrimaryRecord("1001", "va-east", "405.2", "VAL_NAME", "101", "0", "0", "0", "1", 42.0, "VAL_DESCRIPTION", "1", "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(DGYP195Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYP195Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYP195Entity::recordRpcCall)
        .invoke(new DGYP195Entity.RpcCommand("DGYP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYP");
    assertThat(state.packageIen()).isEqualTo(195);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYP195Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-195", DGYP195Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^^^0^0^0^1");
    var r = testKit.method(DGYP195Entity::ingestRawFileManNodes)
        .invoke(new DGYP195Entity.RawFileManNodeCommand("405.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.transactionType()).isEqualTo("101");
    assertThat(parsed.askSpecialtyAtMovement()).isEqualTo("0");
    assertThat(parsed.askFacilityOnMovement()).isEqualTo("0");
    assertThat(parsed.moduleGeneratedSelectable()).isEqualTo("0");
    assertThat(parsed.ptfDischargeCode()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-195", DGYP195Entity::new);
    var res = testKit.method(DGYP195Entity::upsertRecord)
        .invoke(new DGYP195Entity.RecordEntry("405.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
