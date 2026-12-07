package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAP268EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAP268() {
    var testKit = EventSourcedTestKit.of("va-east-268", QAP268Entity::new);

    var typed = new QAP268Entity.PrimaryRecord("1001", "va-east", "748.2", "101", Map.of("station", "500"));
    var r1 = testKit.method(QAP268Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAP268Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAP268Entity::recordRpcCall)
        .invoke(new QAP268Entity.RpcCommand("QAP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAP");
    assertThat(state.packageIen()).isEqualTo(268);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAP268Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-268", QAP268Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101");
    var r = testKit.method(QAP268Entity::ingestRawFileManNodes)
        .invoke(new QAP268Entity.RawFileManNodeCommand("748.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.fileName()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-268", QAP268Entity::new);
    var res = testKit.method(QAP268Entity::upsertRecord)
        .invoke(new QAP268Entity.RecordEntry("748.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
