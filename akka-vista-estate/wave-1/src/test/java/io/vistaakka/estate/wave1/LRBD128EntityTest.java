package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LRBD128EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLRBD128() {
    var testKit = EventSourcedTestKit.of("va-east-128", LRBD128Entity::new);

    var typed = new LRBD128Entity.PrimaryRecord("1001", "va-east", "62.5", "VAL_NAME", "VAL_EXPANSION", "VAL_SYNONYM", "L", "VAL_SORTINGGROUP", "VAL_PLURAL", Map.of("station", "500"));
    var r1 = testKit.method(LRBD128Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LRBD128Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LRBD128Entity::recordRpcCall)
        .invoke(new LRBD128Entity.RpcCommand("LRBD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LRBD");
    assertThat(state.packageIen()).isEqualTo(128);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LRBD128Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-128", LRBD128Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_EXPANSION^VAL_SYNONYM^L^VAL_SORTINGGROUP");
    var r = testKit.method(LRBD128Entity::ingestRawFileManNodes)
        .invoke(new LRBD128Entity.RawFileManNodeCommand("62.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.expansion()).isEqualTo("VAL_EXPANSION");
    assertThat(parsed.synonym()).isEqualTo("VAL_SYNONYM");
    assertThat(parsed.screen()).isEqualTo("L");
    assertThat(parsed.sortingGroup()).isEqualTo("VAL_SORTINGGROUP");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-128", LRBD128Entity::new);
    var res = testKit.method(LRBD128Entity::upsertRecord)
        .invoke(new LRBD128Entity.RecordEntry("62.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
