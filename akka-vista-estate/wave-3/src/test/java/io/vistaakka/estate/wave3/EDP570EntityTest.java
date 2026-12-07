package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EDP570EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEDP570() {
    var testKit = EventSourcedTestKit.of("va-east-570", EDP570Entity::new);

    var typed = new EDP570Entity.PrimaryRecord("1001", "va-east", "233.1", "VAL_NAME", "VAL_DISPLAYNAME", "VAL_ABBREVIATION", "101", "VAL_FLAGS", Map.of("station", "500"));
    var r1 = testKit.method(EDP570Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EDP570Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EDP570Entity::recordRpcCall)
        .invoke(new EDP570Entity.RpcCommand("EDPCTRL RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EDP");
    assertThat(state.packageIen()).isEqualTo(570);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EDP570Entity.FILE_SCHEMAS.size()).isEqualTo(20);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-570", EDP570Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_DISPLAYNAME^VAL_ABBREVIATION^101^VAL_FLAGS");
    var r = testKit.method(EDP570Entity::ingestRawFileManNodes)
        .invoke(new EDP570Entity.RawFileManNodeCommand("233.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.displayName()).isEqualTo("VAL_DISPLAYNAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.nationalCode()).isEqualTo("101");
    assertThat(parsed.flags()).isEqualTo("VAL_FLAGS");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-570", EDP570Entity::new);
    var res = testKit.method(EDP570Entity::upsertRecord)
        .invoke(new EDP570Entity.RecordEntry("233.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
