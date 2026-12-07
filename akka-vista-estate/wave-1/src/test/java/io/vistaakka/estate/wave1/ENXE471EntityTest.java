package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXE471EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXE471() {
    var testKit = EventSourcedTestKit.of("va-east-471", ENXE471Entity::new);

    var typed = new ENXE471Entity.PrimaryRecord("1001", "va-east", "6922", "VAL_ENGINEERINGSECTION", "VAL_ABBREVIATION", "101", "0", "0", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(ENXE471Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXE471Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXE471Entity::recordRpcCall)
        .invoke(new ENXE471Entity.RpcCommand("ENXE_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXE");
    assertThat(state.packageIen()).isEqualTo(471);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXE471Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-471", ENXE471Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ENGINEERINGSECTION^VAL_ABBREVIATION^101^0^0");
    var r = testKit.method(ENXE471Entity::ingestRawFileManNodes)
        .invoke(new ENXE471Entity.RawFileManNodeCommand("6922", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.engineeringSection()).isEqualTo("VAL_ENGINEERINGSECTION");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.device()).isEqualTo("101");
    assertThat(parsed.askConditionCode()).isEqualTo("0");
    assertThat(parsed.expandedWorkOrderCloseout()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-471", ENXE471Entity::new);
    var res = testKit.method(ENXE471Entity::upsertRecord)
        .invoke(new ENXE471Entity.RecordEntry("6922", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
