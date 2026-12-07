package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SDYP424EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSDYP424() {
    var testKit = EventSourcedTestKit.of("va-east-424", SDYP424Entity::new);

    var typed = new SDYP424Entity.PrimaryRecord("1001", "va-east", "404.51", "VAL_NAME", "VAL_TEAMPHONENUMBER", "101", "101", "1", "101", "101", 42.0, 42.0, "1", "1", "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(SDYP424Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SDYP424Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SDYP424Entity::recordRpcCall)
        .invoke(new SDYP424Entity.RpcCommand("SDYP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SDYP");
    assertThat(state.packageIen()).isEqualTo(424);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SDYP424Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-424", SDYP424Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_TEAMPHONENUMBER^101^101^1^101^101^42.0^42.0^1^1^1^1");
    var r = testKit.method(SDYP424Entity::ingestRawFileManNodes)
        .invoke(new SDYP424Entity.RawFileManNodeCommand("404.51", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.teamPhoneNumber()).isEqualTo("VAL_TEAMPHONENUMBER");
    assertThat(parsed.teamPurpose()).isEqualTo("101");
    assertThat(parsed.defaultTeamPrinter()).isEqualTo("101");
    assertThat(parsed.canActAsAPcTeam()).isEqualTo("1");
    assertThat(parsed.serviceDepartment()).isEqualTo("101");
    assertThat(parsed.institution()).isEqualTo("101");
    assertThat(parsed.maxNumberOfPatients()).isEqualTo(42.0);
    assertThat(parsed.maxOfPrimaryCarePatients()).isEqualTo(42.0);
    assertThat(parsed.closeToFurtherAssignment()).isEqualTo("1");
    assertThat(parsed.autoAssignFromAsscClinics()).isEqualTo("1");
    assertThat(parsed.dischargeFromAssocClinics()).isEqualTo("1");
    assertThat(parsed.restrictConsults()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-424", SDYP424Entity::new);
    var res = testKit.method(SDYP424Entity::upsertRecord)
        .invoke(new SDYP424Entity.RecordEntry("404.51", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
