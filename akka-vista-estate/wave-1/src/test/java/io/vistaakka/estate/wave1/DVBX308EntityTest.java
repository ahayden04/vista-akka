package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVBX308EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVBX308() {
    var testKit = EventSourcedTestKit.of("va-east-308", DVBX308Entity::new);

    var typed = new DVBX308Entity.PrimaryRecord("1001", "va-east", "395.5", "101", "101", "3261204", "A", "Y", "1", "101", "3261204", "101", "VAL_DATASTRINGOUT", Map.of("station", "500"));
    var r1 = testKit.method(DVBX308Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVBX308Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVBX308Entity::recordRpcCall)
        .invoke(new DVBX308Entity.RpcCommand("DVBX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVBX");
    assertThat(state.packageIen()).isEqualTo(308);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVBX308Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-308", DVBX308Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^A^Y^1^101^3261204^101");
    var r = testKit.method(DVBX308Entity::ingestRawFileManNodes)
        .invoke(new DVBX308Entity.RawFileManNodeCommand("395.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.recipient()).isEqualTo("101");
    assertThat(parsed.timeOfStatusChange()).isEqualTo("3261204");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.updated()).isEqualTo("Y");
    assertThat(parsed.alertSet()).isEqualTo("1");
    assertThat(parsed.messageId()).isEqualTo("101");
    assertThat(parsed.messageInTime()).isEqualTo("3261204");
    assertThat(parsed.medicalCenterDivision()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-308", DVBX308Entity::new);
    var res = testKit.method(DVBX308Entity::upsertRecord)
        .invoke(new DVBX308Entity.RecordEntry("395.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
