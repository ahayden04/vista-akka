package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ICD152EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForICD152() {
    var testKit = EventSourcedTestKit.of("va-east-152", ICD152Entity::new);

    var typed = new ICD152Entity.PrimaryRecord("1001", "va-east", "83.51", "VAL_PDXEXCLUSIONID", "101", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(ICD152Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ICD152Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ICD152Entity::recordRpcCall)
        .invoke(new ICD152Entity.RpcCommand("ICD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ICD");
    assertThat(state.packageIen()).isEqualTo(152);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ICD152Entity.FILE_SCHEMAS.size()).isEqualTo(26);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-152", ICD152Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PDXEXCLUSIONID^101^3261204^3261204");
    var r = testKit.method(ICD152Entity::ingestRawFileManNodes)
        .invoke(new ICD152Entity.RawFileManNodeCommand("83.51", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.pdxExclusionId()).isEqualTo("VAL_PDXEXCLUSIONID");
    assertThat(parsed.principalDiagnosis()).isEqualTo("101");
    assertThat(parsed.effective()).isEqualTo("3261204");
    assertThat(parsed.inactive()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-152", ICD152Entity::new);
    var res = testKit.method(ICD152Entity::upsertRecord)
        .invoke(new ICD152Entity.RecordEntry("83.51", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
