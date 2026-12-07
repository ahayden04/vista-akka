package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class YS166EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForYS166() {
    var testKit = EventSourcedTestKit.of("va-east-166", YS166Entity::new);

    var typed = new YS166Entity.PrimaryRecord("1001", "va-east", "627.7", "VAL_CODE", "3", 42.0, "VAL_DSM3SPECIFICATION", "9", "VAL_ICDANUMBER", "VAL_SHORTNAME", "VAL_COMMENT", "VAL_DISORDERNAME", "VAL_KEYWORDS", Map.of("station", "500"));
    var r1 = testKit.method(YS166Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(YS166Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(YS166Entity::recordRpcCall)
        .invoke(new YS166Entity.RpcCommand("YS GAF API", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("YS");
    assertThat(state.packageIen()).isEqualTo(166);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(YS166Entity.FILE_SCHEMAS.size()).isEqualTo(43);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-166", YS166Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CODE^3^42.0^VAL_DSM3SPECIFICATION^^^^9^VAL_ICDANUMBER^^^^^^VAL_SHORTNAME");
    var r = testKit.method(YS166Entity::ingestRawFileManNodes)
        .invoke(new YS166Entity.RawFileManNodeCommand("627.7", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.dsmVersion()).isEqualTo("3");
    assertThat(parsed.sourceIen()).isEqualTo(42.0);
    assertThat(parsed.dsm3Specification()).isEqualTo("VAL_DSM3SPECIFICATION");
    assertThat(parsed.icdVersion()).isEqualTo("9");
    assertThat(parsed.icdaNumber()).isEqualTo("VAL_ICDANUMBER");
    assertThat(parsed.shortName()).isEqualTo("VAL_SHORTNAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-166", YS166Entity::new);
    var res = testKit.method(YS166Entity::upsertRecord)
        .invoke(new YS166Entity.RecordEntry("627.7", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
