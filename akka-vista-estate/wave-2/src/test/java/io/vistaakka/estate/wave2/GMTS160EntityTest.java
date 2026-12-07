package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMTS160EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMTS160() {
    var testKit = EventSourcedTestKit.of("va-east-160", GMTS160Entity::new);

    var typed = new GMTS160Entity.PrimaryRecord("1001", "va-east", "142", "VAL_NAME", "VAL_LOCK", "101", "Y", "Y", "VAL_TITLE", "1", "VAL_TIMESTAMP", "0", Map.of("station", "500"));
    var r1 = testKit.method(GMTS160Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMTS160Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMTS160Entity::recordRpcCall)
        .invoke(new GMTS160Entity.RpcCommand("GMTS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMTS");
    assertThat(state.packageIen()).isEqualTo(160);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMTS160Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-160", GMTS160Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_LOCK^101^Y^Y");
    var r = testKit.method(GMTS160Entity::ingestRawFileManNodes)
        .invoke(new GMTS160Entity.RawFileManNodeCommand("142", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.lock()).isEqualTo("VAL_LOCK");
    assertThat(parsed.owner()).isEqualTo("101");
    assertThat(parsed.restrictDeletion()).isEqualTo("Y");
    assertThat(parsed.suppressCompWithoutData()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-160", GMTS160Entity::new);
    var res = testKit.method(GMTS160Entity::upsertRecord)
        .invoke(new GMTS160Entity.RecordEntry("142", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
