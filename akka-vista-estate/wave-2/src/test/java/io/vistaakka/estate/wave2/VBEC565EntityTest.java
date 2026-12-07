package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VBEC565EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVBEC565() {
    var testKit = EventSourcedTestKit.of("va-east-565", VBEC565Entity::new);

    var typed = new VBEC565Entity.PrimaryRecord("1001", "va-east", "6002.04", "VAL_NAME", "VAL_CHECKSUM", Map.of("station", "500"));
    var r1 = testKit.method(VBEC565Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VBEC565Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VBEC565Entity::recordRpcCall)
        .invoke(new VBEC565Entity.RpcCommand("VBECS PATIENT LOOKUP", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VBEC");
    assertThat(state.packageIen()).isEqualTo(565);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VBEC565Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-565", VBEC565Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CHECKSUM");
    var r = testKit.method(VBEC565Entity::ingestRawFileManNodes)
        .invoke(new VBEC565Entity.RawFileManNodeCommand("6002.04", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.checksum()).isEqualTo("VAL_CHECKSUM");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-565", VBEC565Entity::new);
    var res = testKit.method(VBEC565Entity::upsertRecord)
        .invoke(new VBEC565Entity.RecordEntry("6002.04", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
