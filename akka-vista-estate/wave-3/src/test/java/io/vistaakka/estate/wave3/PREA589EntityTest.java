package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PREA589EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPREA589() {
    var testKit = EventSourcedTestKit.of("va-east-589", PREA589Entity::new);

    var typed = new PREA589Entity.PrimaryRecord("1001", "va-east", "FILEMAN_DEFAULT", Map.of("station", "500"));
    var r1 = testKit.method(PREA589Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PREA589Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PREA589Entity::recordRpcCall)
        .invoke(new PREA589Entity.RpcCommand("PREA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PREA");
    assertThat(state.packageIen()).isEqualTo(589);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PREA589Entity.FILE_SCHEMAS.size()).isEqualTo(0);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-589", PREA589Entity::new);
    Map<String, String> rawNodes = Map.of("0", "RECORD_01^ACTIVE");
    var r = testKit.method(PREA589Entity::ingestRawFileManNodes)
        .invoke(new PREA589Entity.RawFileManNodeCommand("FILEMAN_DEFAULT", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-589", PREA589Entity::new);
    var res = testKit.method(PREA589Entity::upsertRecord)
        .invoke(new PREA589Entity.RecordEntry("FILEMAN_DEFAULT", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
