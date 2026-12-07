package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAQ207EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAQ207() {
    var testKit = EventSourcedTestKit.of("va-east-207", QAQ207Entity::new);

    var typed = new QAQ207Entity.PrimaryRecord("1001", "va-east", "740.1", "VAL_NAME", "s", "101", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(QAQ207Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAQ207Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAQ207Entity::recordRpcCall)
        .invoke(new QAQ207Entity.RpcCommand("QAQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAQ");
    assertThat(state.packageIen()).isEqualTo(207);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAQ207Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-207", QAQ207Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^s^101^42.0");
    var r = testKit.method(QAQ207Entity::ingestRawFileManNodes)
        .invoke(new QAQ207Entity.RawFileManNodeCommand("740.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.type()).isEqualTo("s");
    assertThat(parsed.parentFile()).isEqualTo("101");
    assertThat(parsed.checksum()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-207", QAQ207Entity::new);
    var res = testKit.method(QAQ207Entity::upsertRecord)
        .invoke(new QAQ207Entity.RecordEntry("740.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
