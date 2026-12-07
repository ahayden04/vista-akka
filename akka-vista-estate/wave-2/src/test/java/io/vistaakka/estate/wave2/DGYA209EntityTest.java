package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYA209EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYA209() {
    var testKit = EventSourcedTestKit.of("va-east-209", DGYA209Entity::new);

    var typed = new DGYA209Entity.PrimaryRecord("1001", "va-east", "81", "VAL_CPTCODE", "VAL_SHORTNAME", "101", "1", "C", "3261204", "3261204", 42.0, 42.0, "M", Map.of("station", "500"));
    var r1 = testKit.method(DGYA209Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYA209Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYA209Entity::recordRpcCall)
        .invoke(new DGYA209Entity.RpcCommand("DGYA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYA");
    assertThat(state.packageIen()).isEqualTo(209);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYA209Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-209", DGYA209Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CPTCODE^VAL_SHORTNAME^101^1^^C^3261204^3261204");
    var r = testKit.method(DGYA209Entity::ingestRawFileManNodes)
        .invoke(new DGYA209Entity.RawFileManNodeCommand("81", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.cptCode()).isEqualTo("VAL_CPTCODE");
    assertThat(parsed.shortName()).isEqualTo("VAL_SHORTNAME");
    assertThat(parsed.cptCategory()).isEqualTo("101");
    assertThat(parsed.inactiveFlag()).isEqualTo("1");
    assertThat(parsed.source()).isEqualTo("C");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.activeDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-209", DGYA209Entity::new);
    var res = testKit.method(DGYA209Entity::upsertRecord)
        .invoke(new DGYA209Entity.RecordEntry("81", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
