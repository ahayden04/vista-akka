package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOC157EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOC157() {
    var testKit = EventSourcedTestKit.of("va-east-157", PSOC157Entity::new);

    var typed = new PSOC157Entity.PrimaryRecord("1001", "va-east", "50", "VAL_GENERICNAME", "VAL_VACLASSIFICATION", "VAL_DEASPECIALHDLG", 42.0, "VAL_STANDARDSIG", "VAL_FSN", "VAL_WARNINGLABEL", "1", "VAL_MESSAGE", "1", 42.0, "101", "VAL_NEWWARNINGLABELLIST", "Y", 42.0, "101", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSOC157Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOC157Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOC157Entity::recordRpcCall)
        .invoke(new PSOC157Entity.RpcCommand("PSOC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOC");
    assertThat(state.packageIen()).isEqualTo(157);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOC157Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-157", PSOC157Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_GENERICNAME^VAL_VACLASSIFICATION^VAL_DEASPECIALHDLG^42.0^VAL_STANDARDSIG^VAL_FSN^^VAL_WARNINGLABEL^1^VAL_MESSAGE^1");
    var r = testKit.method(PSOC157Entity::ingestRawFileManNodes)
        .invoke(new PSOC157Entity.RawFileManNodeCommand("50", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-157", PSOC157Entity::new);
    var res = testKit.method(PSOC157Entity::upsertRecord)
        .invoke(new PSOC157Entity.RecordEntry("50", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
