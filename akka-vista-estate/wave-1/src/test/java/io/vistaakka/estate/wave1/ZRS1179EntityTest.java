package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ZRS1179EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForZRS1179() {
    var testKit = EventSourcedTestKit.of("va-east-179", ZRS1179Entity::new);

    var typed = new ZRS1179Entity.PrimaryRecord("1001", "va-east", "420.6", "VAL_NAME", "VAL_CODEINDEX", "0", "VAL_SHORTDESC", "N", "VAL_APPLICABLEBUSTYPE", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(ZRS1179Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ZRS1179Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ZRS1179Entity::recordRpcCall)
        .invoke(new ZRS1179Entity.RpcCommand("ZRS1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ZRS1");
    assertThat(state.packageIen()).isEqualTo(179);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ZRS1179Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-179", ZRS1179Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CODEINDEX^0^VAL_SHORTDESC^N^VAL_APPLICABLEBUSTYPE");
    var r = testKit.method(ZRS1179Entity::ingestRawFileManNodes)
        .invoke(new ZRS1179Entity.RawFileManNodeCommand("420.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.codeIndex()).isEqualTo("VAL_CODEINDEX");
    assertThat(parsed.effectiveDate()).isEqualTo("0");
    assertThat(parsed.shortDesc()).isEqualTo("VAL_SHORTDESC");
    assertThat(parsed.display()).isEqualTo("N");
    assertThat(parsed.applicableBusType()).isEqualTo("VAL_APPLICABLEBUSTYPE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-179", ZRS1179Entity::new);
    var res = testKit.method(ZRS1179Entity::upsertRecord)
        .invoke(new ZRS1179Entity.RecordEntry("420.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
