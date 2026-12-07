package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENPL387EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENPL387() {
    var testKit = EventSourcedTestKit.of("va-east-387", ENPL387Entity::new);

    var typed = new ENPL387Entity.PrimaryRecord("1001", "va-east", "6925", "VAL_PROJECTNUMBER", "3261204", "VAL_PROJECTTITLE", "101", "Y", "MA", 42.0, "CA", "CA", 42.0, 42.0, 42.0, "101", "1", "1", 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(ENPL387Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENPL387Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENPL387Entity::recordRpcCall)
        .invoke(new ENPL387Entity.RpcCommand("ENPL_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENPL");
    assertThat(state.packageIen()).isEqualTo(387);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENPL387Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-387", ENPL387Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PROJECTNUMBER^3261204^VAL_PROJECTTITLE^101^Y^MA^42.0^CA");
    var r = testKit.method(ENPL387Entity::ingestRawFileManNodes)
        .invoke(new ENPL387Entity.RawFileManNodeCommand("6925", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.projectNumber()).isEqualTo("VAL_PROJECTNUMBER");
    assertThat(parsed.reportingPeriodMonthYear()).isEqualTo("3261204");
    assertThat(parsed.projectTitle()).isEqualTo("VAL_PROJECTTITLE");
    assertThat(parsed.medicalCenter()).isEqualTo("101");
    assertThat(parsed.monthlyUpdates()).isEqualTo("Y");
    assertThat(parsed.program()).isEqualTo("MA");
    assertThat(parsed.fundingYearConst()).isEqualTo(42.0);
    assertThat(parsed.approvalLevel()).isEqualTo("CA");
    assertThat(parsed.approvalLevel2()).isEqualTo("CA");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-387", ENPL387Entity::new);
    var res = testKit.method(ENPL387Entity::upsertRecord)
        .invoke(new ENPL387Entity.RecordEntry("6925", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
