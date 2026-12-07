package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYK378EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYK378() {
    var testKit = EventSourcedTestKit.of("va-east-378", DGYK378Entity::new);

    var typed = new DGYK378Entity.PrimaryRecord("1001", "va-east", "13", "VAL_NAME", "VAL_ABBREVIATION", "1", 42.0, "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYK378Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYK378Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYK378Entity::recordRpcCall)
        .invoke(new DGYK378Entity.RpcCommand("DGYK_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYK");
    assertThat(state.packageIen()).isEqualTo(378);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYK378Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-378", DGYK378Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^1^42.0");
    var r = testKit.method(DGYK378Entity::ingestRawFileManNodes)
        .invoke(new DGYK378Entity.RawFileManNodeCommand("13", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.classification()).isEqualTo("1");
    assertThat(parsed.code()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-378", DGYK378Entity::new);
    var res = testKit.method(DGYK378Entity::upsertRecord)
        .invoke(new DGYK378Entity.RecordEntry("13", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
