package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRCP326EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRCP326() {
    var testKit = EventSourcedTestKit.of("va-east-326", PRCP326Entity::new);

    var typed = new PRCP326Entity.PrimaryRecord("1001", "va-east", "445.6", "VAL_GROUPCATEGORYCODE", "101", "VAL_DESCRIPTION", Map.of("station", "500"));
    var r1 = testKit.method(PRCP326Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRCP326Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRCP326Entity::recordRpcCall)
        .invoke(new PRCP326Entity.RpcCommand("PRCP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRCP");
    assertThat(state.packageIen()).isEqualTo(326);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRCP326Entity.FILE_SCHEMAS.size()).isEqualTo(17);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-326", PRCP326Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_GROUPCATEGORYCODE^101^VAL_DESCRIPTION");
    var r = testKit.method(PRCP326Entity::ingestRawFileManNodes)
        .invoke(new PRCP326Entity.RawFileManNodeCommand("445.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.groupCategoryCode()).isEqualTo("VAL_GROUPCATEGORYCODE");
    assertThat(parsed.inventoryDistributionPoint()).isEqualTo("101");
    assertThat(parsed.description()).isEqualTo("VAL_DESCRIPTION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-326", PRCP326Entity::new);
    var res = testKit.method(PRCP326Entity::upsertRecord)
        .invoke(new PRCP326Entity.RecordEntry("445.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
