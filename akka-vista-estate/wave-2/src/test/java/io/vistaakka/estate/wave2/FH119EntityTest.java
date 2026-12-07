package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class FH119EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForFH119() {
    var testKit = EventSourcedTestKit.of("va-east-119", FH119Entity::new);

    var typed = new FH119Entity.PrimaryRecord("1001", "va-east", "112", "VAL_NAME", "VAL_CODE", "VAL_COMMONUNITS", 42.0, 42.0, "Y", "E", "Y", "VAL_ALTERNATENAME", "Y", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(FH119Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(FH119Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(FH119Entity::recordRpcCall)
        .invoke(new FH119Entity.RpcCommand("FH_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("FH");
    assertThat(state.packageIen()).isEqualTo(119);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(FH119Entity.FILE_SCHEMAS.size()).isEqualTo(47);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-119", FH119Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CODE^VAL_COMMONUNITS^42.0^42.0^Y^E");
    var r = testKit.method(FH119Entity::ingestRawFileManNodes)
        .invoke(new FH119Entity.RawFileManNodeCommand("112", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.commonUnits()).isEqualTo("VAL_COMMONUNITS");
    assertThat(parsed.gramsCommonUnit()).isEqualTo(42.0);
    assertThat(parsed.asPurchased()).isEqualTo(42.0);
    assertThat(parsed.editable()).isEqualTo("Y");
    assertThat(parsed.type()).isEqualTo("E");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-119", FH119Entity::new);
    var res = testKit.method(FH119Entity::upsertRecord)
        .invoke(new FH119Entity.RecordEntry("112", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
