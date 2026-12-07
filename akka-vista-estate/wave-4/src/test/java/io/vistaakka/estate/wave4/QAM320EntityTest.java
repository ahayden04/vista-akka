package io.vistaakka.estate.wave4;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAM320EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAM320() {
    var testKit = EventSourcedTestKit.of("va-east-320", QAM320Entity::new);

    var typed = new QAM320Entity.PrimaryRecord("1001", "va-east", "743.2", "101", "3261204", "3261204", 42.0, 42.0, "1", "3261204", "1", "1", "1", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(QAM320Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAM320Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAM320Entity::recordRpcCall)
        .invoke(new QAM320Entity.RpcCommand("QAM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAM");
    assertThat(state.packageIen()).isEqualTo(320);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAM320Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-320", QAM320Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^3261204^42.0^42.0^1^3261204^1^1^1^3261204");
    var r = testKit.method(QAM320Entity::ingestRawFileManNodes)
        .invoke(new QAM320Entity.RawFileManNodeCommand("743.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.monitor()).isEqualTo("101");
    assertThat(parsed.startDate()).isEqualTo("3261204");
    assertThat(parsed.endDate()).isEqualTo("3261204");
    assertThat(parsed.fallOuts()).isEqualTo(42.0);
    assertThat(parsed.sampleSize()).isEqualTo(42.0);
    assertThat(parsed.thresholdMet()).isEqualTo("1");
    assertThat(parsed.dateThresholdMet()).isEqualTo("3261204");
    assertThat(parsed.thresholdBulletinSent()).isEqualTo("1");
    assertThat(parsed.timeFrameBulletinSent()).isEqualTo("1");
    assertThat(parsed.minSampleBulletinSent()).isEqualTo("1");
    assertThat(parsed.dateSampleSizeLastEdited()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-320", QAM320Entity::new);
    var res = testKit.method(QAM320Entity::upsertRecord)
        .invoke(new QAM320Entity.RecordEntry("743.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
