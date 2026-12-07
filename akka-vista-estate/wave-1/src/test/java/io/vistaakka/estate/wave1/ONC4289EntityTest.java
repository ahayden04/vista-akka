package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ONC4289EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForONC4289() {
    var testKit = EventSourcedTestKit.of("va-east-289", ONC4289Entity::new);

    var typed = new ONC4289Entity.PrimaryRecord("1001", "va-east", "160.2", "VAL_NAME", "Y", Map.of("station", "500"));
    var r1 = testKit.method(ONC4289Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ONC4289Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ONC4289Entity::recordRpcCall)
        .invoke(new ONC4289Entity.RpcCommand("ONC4_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ONC4");
    assertThat(state.packageIen()).isEqualTo(289);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ONC4289Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-289", ONC4289Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^^Y");
    var r = testKit.method(ONC4289Entity::ingestRawFileManNodes)
        .invoke(new ONC4289Entity.RawFileManNodeCommand("160.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.protection()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-289", ONC4289Entity::new);
    var res = testKit.method(ONC4289Entity::upsertRecord)
        .invoke(new ONC4289Entity.RecordEntry("160.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
