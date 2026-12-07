package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PXRM534EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPXRM534() {
    var testKit = EventSourcedTestKit.of("va-east-534", PXRM534Entity::new);

    var typed = new PXRM534Entity.PrimaryRecord("1001", "va-east", "801.41", "VAL_NAME", "101", "0", "P", "VAL_CAPTION", "Y", 42.0, "1", "1", "1", "1", "1", "VAL_RESULTCONDITION", "1", "VAL_IDENTIFY", "1", "0", "101", Map.of("station", "500"));
    var r1 = testKit.method(PXRM534Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PXRM534Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PXRM534Entity::recordRpcCall)
        .invoke(new PXRM534Entity.RpcCommand("PXRM REMINDER DIALOG (TIU)", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PXRM");
    assertThat(state.packageIen()).isEqualTo(534);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PXRM534Entity.FILE_SCHEMAS.size()).isEqualTo(29);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-534", PXRM534Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^0^P^VAL_CAPTION^Y^42.0^1^1^1^1^1^VAL_RESULTCONDITION^1^^VAL_IDENTIFY^1^0");
    var r = testKit.method(PXRM534Entity::ingestRawFileManNodes)
        .invoke(new PXRM534Entity.RawFileManNodeCommand("801.41", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.sourceReminder()).isEqualTo("101");
    assertThat(parsed.disable()).isEqualTo("0");
    assertThat(parsed.type()).isEqualTo("P");
    assertThat(parsed.caption()).isEqualTo("VAL_CAPTION");
    assertThat(parsed.box()).isEqualTo("Y");
    assertThat(parsed.numberOfIndents()).isEqualTo(42.0);
    assertThat(parsed.shareCommonPrompts()).isEqualTo("1");
    assertThat(parsed.groupEntry()).isEqualTo("1");
    assertThat(parsed.hideShowGroup()).isEqualTo("1");
    assertThat(parsed.suppressCheckbox()).isEqualTo("1");
    assertThat(parsed.indentProgressNoteText()).isEqualTo("1");
    assertThat(parsed.resultCondition()).isEqualTo("VAL_RESULTCONDITION");
    assertThat(parsed.excludeMhTestFromPnText()).isEqualTo("1");
    assertThat(parsed.identify()).isEqualTo("VAL_IDENTIFY");
    assertThat(parsed.patientSpecific()).isEqualTo("1");
    assertThat(parsed.mhTestRequired()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-534", PXRM534Entity::new);
    var res = testKit.method(PXRM534Entity::upsertRecord)
        .invoke(new PXRM534Entity.RecordEntry("801.41", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
