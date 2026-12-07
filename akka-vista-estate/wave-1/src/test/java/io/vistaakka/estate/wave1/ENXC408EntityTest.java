package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXC408EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXC408() {
    var testKit = EventSourcedTestKit.of("va-east-408", ENXC408Entity::new);

    var typed = new ENXC408Entity.PrimaryRecord("1001", "va-east", "6914.1", "VAL_NAME", "101", "VAL_PHONERESPOFFICIAL", "3261204", "101", "Y", "VAL_STATIONNUMBER", "VAL_BRIEFDESCRIPTION", "1", "101", 42.0, "VAL_LOANFORMPHONE", Map.of("station", "500"));
    var r1 = testKit.method(ENXC408Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXC408Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXC408Entity::recordRpcCall)
        .invoke(new ENXC408Entity.RpcCommand("ENXC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXC");
    assertThat(state.packageIen()).isEqualTo(408);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXC408Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-408", ENXC408Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^VAL_PHONERESPOFFICIAL^3261204^101^Y^VAL_STATIONNUMBER^VAL_BRIEFDESCRIPTION^1");
    var r = testKit.method(ENXC408Entity::ingestRawFileManNodes)
        .invoke(new ENXC408Entity.RawFileManNodeCommand("6914.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.responsibleOfficial()).isEqualTo("101");
    assertThat(parsed.phoneRespOfficial()).isEqualTo("VAL_PHONERESPOFFICIAL");
    assertThat(parsed.lastReconciled()).isEqualTo("3261204");
    assertThat(parsed.service()).isEqualTo("101");
    assertThat(parsed.research()).isEqualTo("Y");
    assertThat(parsed.stationNumber()).isEqualTo("VAL_STATIONNUMBER");
    assertThat(parsed.briefDescription()).isEqualTo("VAL_BRIEFDESCRIPTION");
    assertThat(parsed.itTracking()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-408", ENXC408Entity::new);
    var res = testKit.method(ENXC408Entity::upsertRecord)
        .invoke(new ENXC408Entity.RecordEntry("6914.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
