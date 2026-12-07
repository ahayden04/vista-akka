package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSG117EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSG117() {
    var testKit = EventSourcedTestKit.of("va-east-117", PSG117Entity::new);

    var typed = new PSG117Entity.PrimaryRecord("1001", "va-east", "50", "VAL_GENERICNAME", "VAL_VACLASSIFICATION", "VAL_DEASPECIALHDLG", 42.0, "VAL_STANDARDSIG", "VAL_FSN", "VAL_WARNINGLABEL", "1", "VAL_MESSAGE", "1", 42.0, "101", "VAL_NEWWARNINGLABELLIST", "Y", 42.0, "101", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSG117Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSG117Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSG117Entity::recordRpcCall)
        .invoke(new PSG117Entity.RpcCommand("PSG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSG");
    assertThat(state.packageIen()).isEqualTo(117);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSG117Entity.FILE_SCHEMAS.size()).isEqualTo(16);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-117", PSG117Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_GENERICNAME^VAL_VACLASSIFICATION^VAL_DEASPECIALHDLG^42.0^VAL_STANDARDSIG^VAL_FSN^^VAL_WARNINGLABEL^1^VAL_MESSAGE^1");
    var r = testKit.method(PSG117Entity::ingestRawFileManNodes)
        .invoke(new PSG117Entity.RawFileManNodeCommand("50", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.genericName()).isEqualTo("VAL_GENERICNAME");
    assertThat(parsed.vaClassification()).isEqualTo("VAL_VACLASSIFICATION");
    assertThat(parsed.deaSpecialHdlg()).isEqualTo("VAL_DEASPECIALHDLG");
    assertThat(parsed.maximumDosePerDay()).isEqualTo(42.0);
    assertThat(parsed.standardSig()).isEqualTo("VAL_STANDARDSIG");
    assertThat(parsed.fsn()).isEqualTo("VAL_FSN");
    assertThat(parsed.warningLabel()).isEqualTo("VAL_WARNINGLABEL");
    assertThat(parsed.localNonFormulary()).isEqualTo("1");
    assertThat(parsed.message()).isEqualTo("VAL_MESSAGE");
    assertThat(parsed.visnNonFormulary()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-117", PSG117Entity::new);
    var res = testKit.method(PSG117Entity::upsertRecord)
        .invoke(new PSG117Entity.RecordEntry("50", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
