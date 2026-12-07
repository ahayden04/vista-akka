package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NLT457EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNLT457() {
    var testKit = EventSourcedTestKit.of("va-east-457", NLT457Entity::new);

    var typed = new NLT457Entity.PrimaryRecord("1001", "va-east", "64", "VAL_PROCEDURE", "VAL_WKLDCODE", 42.0, "1", "VAL_RESERVE1", "101", 42.0, 42.0, "VAL_SORTINGGROUP", "1", "101", "101", "1", "1", "1", "VAL_PRINTNAME", "101", "VAL_ACCAREANAME", Map.of("station", "500"));
    var r1 = testKit.method(NLT457Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NLT457Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NLT457Entity::recordRpcCall)
        .invoke(new NLT457Entity.RpcCommand("NLT_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NLT");
    assertThat(state.packageIen()).isEqualTo(457);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NLT457Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-457", NLT457Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PROCEDURE^VAL_WKLDCODE^42.0^^1^VAL_RESERVE1^101^^^42.0^42.0^VAL_SORTINGGROUP^1^101^101^1^1^1");
    var r = testKit.method(NLT457Entity::ingestRawFileManNodes)
        .invoke(new NLT457Entity.RawFileManNodeCommand("64", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.procedure()).isEqualTo("VAL_PROCEDURE");
    assertThat(parsed.wkldCode()).isEqualTo("VAL_WKLDCODE");
    assertThat(parsed.wkldUnitWeight()).isEqualTo(42.0);
    assertThat(parsed.billableProcedure()).isEqualTo("1");
    assertThat(parsed.reserve1()).isEqualTo("VAL_RESERVE1");
    assertThat(parsed.unitForCount()).isEqualTo("101");
    assertThat(parsed.cost()).isEqualTo(42.0);
    assertThat(parsed.price()).isEqualTo(42.0);
    assertThat(parsed.sortingGroup()).isEqualTo("VAL_SORTINGGROUP");
    assertThat(parsed.reserve3()).isEqualTo("1");
    assertThat(parsed.manufacturer()).isEqualTo("101");
    assertThat(parsed.wkldCodeLabSection()).isEqualTo("101");
    assertThat(parsed.dssFeederKey()).isEqualTo("1");
    assertThat(parsed.activateWkldCode()).isEqualTo("1");
    assertThat(parsed.batchAnalyzer()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-457", NLT457Entity::new);
    var res = testKit.method(NLT457Entity::upsertRecord)
        .invoke(new NLT457Entity.RecordEntry("64", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
