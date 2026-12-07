package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EAS538EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEAS538() {
    var testKit = EventSourcedTestKit.of("va-east-538", EAS538Entity::new);

    var typed = new EAS538Entity.PrimaryRecord("1001", "va-east", "712.5", "3261204", 42.0, "101", "VAL_COUNTYNAME", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(EAS538Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EAS538Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EAS538Entity::recordRpcCall)
        .invoke(new EAS538Entity.RpcCommand("EAS ESR MESSAGING", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EAS");
    assertThat(state.packageIen()).isEqualTo(538);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EAS538Entity.FILE_SCHEMAS.size()).isEqualTo(10);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-538", EAS538Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^101^VAL_COUNTYNAME^42.0");
    var r = testKit.method(EAS538Entity::ingestRawFileManNodes)
        .invoke(new EAS538Entity.RawFileManNodeCommand("712.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.gmtEffectiveYear()).isEqualTo("3261204");
    assertThat(parsed.fipsCode()).isEqualTo(42.0);
    assertThat(parsed.state()).isEqualTo("101");
    assertThat(parsed.countyName()).isEqualTo("VAL_COUNTYNAME");
    assertThat(parsed.msaCode()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-538", EAS538Entity::new);
    var res = testKit.method(EAS538Entity::upsertRecord)
        .invoke(new EAS538Entity.RecordEntry("712.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
