package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LA7480EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLA7480() {
    var testKit = EventSourcedTestKit.of("va-east-480", LA7480Entity::new);

    var typed = new LA7480Entity.PrimaryRecord("1001", "va-east", "61", "VAL_NAME", "VAL_SNOMEDCODE", "F", "1", "VAL_ABBREVIATION", "101", "VAL_ICDOCODE", "VAL_HL7CODE", "101", "101", "VAL_SNOMEDCTID", "P", "101", "VAL_NEGATIVEBACTERIOLOGYCOMMENT", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(LA7480Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LA7480Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LA7480Entity::recordRpcCall)
        .invoke(new LA7480Entity.RpcCommand("LA7_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LA7");
    assertThat(state.packageIen()).isEqualTo(480);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LA7480Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-480", LA7480Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_SNOMEDCODE^F^1^VAL_ABBREVIATION^101^VAL_ICDOCODE^VAL_HL7CODE^101^101");
    var r = testKit.method(LA7480Entity::ingestRawFileManNodes)
        .invoke(new LA7480Entity.RawFileManNodeCommand("61", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.snomedCode()).isEqualTo("VAL_SNOMEDCODE");
    assertThat(parsed.sexSpecific()).isEqualTo("F");
    assertThat(parsed.weigh()).isEqualTo("1");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.collectionSample()).isEqualTo("101");
    assertThat(parsed.icdoCode()).isEqualTo("VAL_ICDOCODE");
    assertThat(parsed.hl7Code()).isEqualTo("VAL_HL7CODE");
    assertThat(parsed.lediHl7()).isEqualTo("101");
    assertThat(parsed.timeAspect()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-480", LA7480Entity::new);
    var res = testKit.method(LA7480Entity::upsertRecord)
        .invoke(new LA7480Entity.RecordEntry("61", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
