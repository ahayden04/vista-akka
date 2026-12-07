package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ONC150EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForONC150() {
    var testKit = EventSourcedTestKit.of("va-east-150", ONC150Entity::new);

    var typed = new ONC150Entity.PrimaryRecord("1001", "va-east", "5.11", "VAL_NUMBER", "VAL_CITY", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(ONC150Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ONC150Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ONC150Entity::recordRpcCall)
        .invoke(new ONC150Entity.RpcCommand("ONC VACCR RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ONC");
    assertThat(state.packageIen()).isEqualTo(150);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ONC150Entity.FILE_SCHEMAS.size()).isEqualTo(68);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-150", ONC150Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NUMBER^VAL_CITY^101^101");
    var r = testKit.method(ONC150Entity::ingestRawFileManNodes)
        .invoke(new ONC150Entity.RawFileManNodeCommand("5.11", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.number()).isEqualTo("VAL_NUMBER");
    assertThat(parsed.city()).isEqualTo("VAL_CITY");
    assertThat(parsed.county()).isEqualTo("101");
    assertThat(parsed.state()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-150", ONC150Entity::new);
    var res = testKit.method(ONC150Entity::upsertRecord)
        .invoke(new ONC150Entity.RecordEntry("5.11", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
