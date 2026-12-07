package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class UP77EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForUP77() {
    var testKit = EventSourcedTestKit.of("va-east-77", UP77Entity::new);

    var typed = new UP77Entity.PrimaryRecord("1001", "va-east", "2", "VAL_NAME", "M", "3261204", "101", "101", "VAL_OCCUPATION", "101", "VAL_SOCIALSECURITYNUMBER", "VAL_REMARKS", "VAL_PLACEOFBIRTHCITY", "101", "101", "101", "3261204", "1", "0", "101", "1", Map.of("station", "500"));
    var r1 = testKit.method(UP77Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(UP77Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(UP77Entity::recordRpcCall)
        .invoke(new UP77Entity.RpcCommand("UPDATE Z RPC DIE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("UP");
    assertThat(state.packageIen()).isEqualTo(77);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(UP77Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-77", UP77Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^M^3261204^^101^101^VAL_OCCUPATION^101^VAL_SOCIALSECURITYNUMBER^VAL_REMARKS^VAL_PLACEOFBIRTHCITY^101^^101^101^3261204^1^0^101^1");
    var r = testKit.method(UP77Entity::ingestRawFileManNodes)
        .invoke(new UP77Entity.RawFileManNodeCommand("2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.sex()).isEqualTo("M");
    assertThat(parsed.dateOfBirth()).isEqualTo("3261204");
    assertThat(parsed.maritalStatus()).isEqualTo("101");
    assertThat(parsed.race()).isEqualTo("101");
    assertThat(parsed.occupation()).isEqualTo("VAL_OCCUPATION");
    assertThat(parsed.religiousPreference()).isEqualTo("101");
    assertThat(parsed.socialSecurityNumber()).isEqualTo("VAL_SOCIALSECURITYNUMBER");
    assertThat(parsed.remarks()).isEqualTo("VAL_REMARKS");
    assertThat(parsed.placeOfBirthCity()).isEqualTo("VAL_PLACEOFBIRTHCITY");
    assertThat(parsed.placeOfBirthState()).isEqualTo("101");
    assertThat(parsed.currentMeansTestStatus()).isEqualTo("101");
    assertThat(parsed.whoEnteredPatient()).isEqualTo("101");
    assertThat(parsed.dateEnteredIntoFile()).isEqualTo("3261204");
    assertThat(parsed.howWasPatientEntered()).isEqualTo("1");
    assertThat(parsed.duplicateStatus()).isEqualTo("0");
    assertThat(parsed.patientMergedTo()).isEqualTo("101");
    assertThat(parsed.checkForDuplicate()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-77", UP77Entity::new);
    var res = testKit.method(UP77Entity::upsertRecord)
        .invoke(new UP77Entity.RecordEntry("2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
