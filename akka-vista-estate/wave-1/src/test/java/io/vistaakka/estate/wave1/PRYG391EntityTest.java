package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRYG391EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRYG391() {
    var testKit = EventSourcedTestKit.of("va-east-391", PRYG391Entity::new);

    var typed = new PRYG391Entity.PrimaryRecord("1001", "va-east", "343", "VAL_NAME", "VAL_DESCRIPTION", Map.of("station", "500"));
    var r1 = testKit.method(PRYG391Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRYG391Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRYG391Entity::recordRpcCall)
        .invoke(new PRYG391Entity.RpcCommand("PRYG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRYG");
    assertThat(state.packageIen()).isEqualTo(391);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRYG391Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-391", PRYG391Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME");
    var r = testKit.method(PRYG391Entity::ingestRawFileManNodes)
        .invoke(new PRYG391Entity.RawFileManNodeCommand("343", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-391", PRYG391Entity::new);
    var res = testKit.method(PRYG391Entity::upsertRecord)
        .invoke(new PRYG391Entity.RecordEntry("343", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
