package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXG478EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXG478() {
    var testKit = EventSourcedTestKit.of("va-east-478", ENXG478Entity::new);

    var typed = new ENXG478Entity.PrimaryRecord("1001", "va-east", "6914.1", "VAL_NAME", "101", "VAL_PHONERESPOFFICIAL", "3261204", "101", "Y", "VAL_STATIONNUMBER", "VAL_BRIEFDESCRIPTION", "1", "101", 42.0, "VAL_LOANFORMPHONE", Map.of("station", "500"));
    var r1 = testKit.method(ENXG478Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXG478Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXG478Entity::recordRpcCall)
        .invoke(new ENXG478Entity.RpcCommand("ENXG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXG");
    assertThat(state.packageIen()).isEqualTo(478);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXG478Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-478", ENXG478Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^VAL_PHONERESPOFFICIAL^3261204^101^Y^VAL_STATIONNUMBER^VAL_BRIEFDESCRIPTION^1");
    var r = testKit.method(ENXG478Entity::ingestRawFileManNodes)
        .invoke(new ENXG478Entity.RawFileManNodeCommand("6914.1", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-478", ENXG478Entity::new);
    var res = testKit.method(ENXG478Entity::upsertRecord)
        .invoke(new ENXG478Entity.RecordEntry("6914.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
