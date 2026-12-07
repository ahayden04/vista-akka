package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RG525EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRG525() {
    var testKit = EventSourcedTestKit.of("va-east-525", RG525Entity::new);

    var typed = new RG525Entity.PrimaryRecord("1001", "va-east", "991.1", 42.0, "3261204", "3261204", "0", 42.0, "101", "VAL_PARAMETER", Map.of("station", "500"));
    var r1 = testKit.method(RG525Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RG525Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RG525Entity::recordRpcCall)
        .invoke(new RG525Entity.RpcCommand("RG REMOTE HL7 TASK", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RG");
    assertThat(state.packageIen()).isEqualTo(525);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RG525Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-525", RG525Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^3261204^3261204^0^42.0^101");
    var r = testKit.method(RG525Entity::ingestRawFileManNodes)
        .invoke(new RG525Entity.RawFileManNodeCommand("991.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.number()).isEqualTo(42.0);
    assertThat(parsed.start()).isEqualTo("3261204");
    assertThat(parsed.stop()).isEqualTo("3261204");
    assertThat(parsed.completionStatus()).isEqualTo("0");
    assertThat(parsed.message()).isEqualTo(42.0);
    assertThat(parsed.eventClass()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-525", RG525Entity::new);
    var res = testKit.method(RG525Entity::upsertRecord)
        .invoke(new RG525Entity.RecordEntry("991.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
