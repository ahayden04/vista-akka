package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXF446EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXF446() {
    var testKit = EventSourcedTestKit.of("va-east-446", ENXF446Entity::new);

    var typed = new ENXF446Entity.PrimaryRecord("1001", "va-east", "7336.6", "VAL_NAME", "VAL_CODE", "BU", "1", "VAL_FACILITYTYPE", Map.of("station", "500"));
    var r1 = testKit.method(ENXF446Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXF446Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXF446Entity::recordRpcCall)
        .invoke(new ENXF446Entity.RpcCommand("ENXF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXF");
    assertThat(state.packageIen()).isEqualTo(446);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXF446Entity.FILE_SCHEMAS.size()).isEqualTo(8);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-446", ENXF446Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CODE^BU^1^VAL_FACILITYTYPE");
    var r = testKit.method(ENXF446Entity::ingestRawFileManNodes)
        .invoke(new ENXF446Entity.RawFileManNodeCommand("7336.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.group()).isEqualTo("BU");
    assertThat(parsed.inactiveFlag()).isEqualTo("1");
    assertThat(parsed.facilityType()).isEqualTo("VAL_FACILITYTYPE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-446", ENXF446Entity::new);
    var res = testKit.method(ENXF446Entity::upsertRecord)
        .invoke(new ENXF446Entity.RecordEntry("7336.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
