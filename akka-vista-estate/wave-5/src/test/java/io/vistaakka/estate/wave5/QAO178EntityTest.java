package io.vistaakka.estate.wave5;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAO178EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAO178() {
    var testKit = EventSourcedTestKit.of("va-east-178", QAO178Entity::new);

    var typed = new QAO178Entity.PrimaryRecord("1001", "va-east", "741.99", "3261204", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(QAO178Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAO178Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAO178Entity::recordRpcCall)
        .invoke(new QAO178Entity.RpcCommand("QAO_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAO");
    assertThat(state.packageIen()).isEqualTo(178);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAO178Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-178", QAO178Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0");
    var r = testKit.method(QAO178Entity::ingestRawFileManNodes)
        .invoke(new QAO178Entity.RawFileManNodeCommand("741.99", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.autoEnrollRunDate()).isEqualTo("3261204");
    assertThat(parsed.total101()).isEqualTo(42.0);
    assertThat(parsed.total102()).isEqualTo(42.0);
    assertThat(parsed.total103()).isEqualTo(42.0);
    assertThat(parsed.total1041()).isEqualTo(42.0);
    assertThat(parsed.total1042()).isEqualTo(42.0);
    assertThat(parsed.total1051()).isEqualTo(42.0);
    assertThat(parsed.total1052()).isEqualTo(42.0);
    assertThat(parsed.total1061()).isEqualTo(42.0);
    assertThat(parsed.total1062()).isEqualTo(42.0);
    assertThat(parsed.total107()).isEqualTo(42.0);
    assertThat(parsed.total108()).isEqualTo(42.0);
    assertThat(parsed.total109()).isEqualTo(42.0);
    assertThat(parsed.total1011()).isEqualTo(42.0);
    assertThat(parsed.total199()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-178", QAO178Entity::new);
    var res = testKit.method(QAO178Entity::upsertRecord)
        .invoke(new QAO178Entity.RecordEntry("741.99", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
