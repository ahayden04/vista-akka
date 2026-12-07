package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VA44EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVA44() {
    var testKit = EventSourcedTestKit.of("va-east-44", VA44Entity::new);

    var typed = new VA44Entity.PrimaryRecord("1001", "va-east", "391.71", "3261204", 42.0, "101", "1", "101", "1", "1", "0", "101", "VAL_EVENTREASONCODE", "VAL_RESULTINGMESSAGE", "VAL_FIELDSEDITED", Map.of("station", "500"));
    var r1 = testKit.method(VA44Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VA44Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VA44Entity::recordRpcCall)
        .invoke(new VA44Entity.RpcCommand("VAFCTFU CONVERT DFN TO ICN", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VA");
    assertThat(state.packageIen()).isEqualTo(44);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VA44Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-44", VA44Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^101^1^101^1^1^0^101^VAL_EVENTREASONCODE");
    var r = testKit.method(VA44Entity::ingestRawFileManNodes)
        .invoke(new VA44Entity.RawFileManNodeCommand("391.71", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.dateTimeOfEvent()).isEqualTo("3261204");
    assertThat(parsed.pivotNumber()).isEqualTo(42.0);
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.typeOfEvent()).isEqualTo("1");
    assertThat(parsed.eventPointer()).isEqualTo("101");
    assertThat(parsed.transmitted()).isEqualTo("1");
    assertThat(parsed.deleted()).isEqualTo("1");
    assertThat(parsed.requiresTransmission()).isEqualTo("0");
    assertThat(parsed.user()).isEqualTo("101");
    assertThat(parsed.eventReasonCode()).isEqualTo("VAL_EVENTREASONCODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-44", VA44Entity::new);
    var res = testKit.method(VA44Entity::upsertRecord)
        .invoke(new VA44Entity.RecordEntry("391.71", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
