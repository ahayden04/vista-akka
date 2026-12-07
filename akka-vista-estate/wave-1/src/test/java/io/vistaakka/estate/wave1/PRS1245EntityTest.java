package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRS1245EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRS1245() {
    var testKit = EventSourcedTestKit.of("va-east-245", PRS1245Entity::new);

    var typed = new PRS1245Entity.PrimaryRecord("1001", "va-east", "450", "VAL_EMPLOYEENAME", "VAL_ADDNLLIFEINSURANCE", "3261204", "VAL_ASSIGNMENT", "VAL_CITIZENSHIP", "VAL_INSTRUCTIONALPROGRAM", "VAL_STATIONNUMBER", "VAL_TLUNIT", "VAL_SSN", "VAL_DUTYBASIS", "VAL_EDUCATION", "VAL_FLSA", "VAL_FUNCTIONALCODE", "VAL_GRADE", "VAL_LEAVEGROUP", 42.0, "VAL_OCCUPATIONSERIESTITLE", "VAL_LABORDISTCODE1COSTCENTER", Map.of("station", "500"));
    var r1 = testKit.method(PRS1245Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRS1245Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRS1245Entity::recordRpcCall)
        .invoke(new PRS1245Entity.RpcCommand("PRS1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRS1");
    assertThat(state.packageIen()).isEqualTo(245);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRS1245Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-245", PRS1245Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_EMPLOYEENAME^VAL_ADDNLLIFEINSURANCE^3261204^VAL_ASSIGNMENT^VAL_CITIZENSHIP^VAL_INSTRUCTIONALPROGRAM^VAL_STATIONNUMBER^VAL_TLUNIT^VAL_SSN^VAL_DUTYBASIS^VAL_EDUCATION^VAL_FLSA^VAL_FUNCTIONALCODE^VAL_GRADE^VAL_LEAVEGROUP^42.0^VAL_OCCUPATIONSERIESTITLE^VAL_LABORDISTCODE1COSTCENTER");
    var r = testKit.method(PRS1245Entity::ingestRawFileManNodes)
        .invoke(new PRS1245Entity.RawFileManNodeCommand("450", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.employeeName()).isEqualTo("VAL_EMPLOYEENAME");
    assertThat(parsed.addnlLifeInsurance()).isEqualTo("VAL_ADDNLLIFEINSURANCE");
    assertThat(parsed.stationEod()).isEqualTo("3261204");
    assertThat(parsed.assignment()).isEqualTo("VAL_ASSIGNMENT");
    assertThat(parsed.citizenship()).isEqualTo("VAL_CITIZENSHIP");
    assertThat(parsed.instructionalProgram()).isEqualTo("VAL_INSTRUCTIONALPROGRAM");
    assertThat(parsed.stationNumber()).isEqualTo("VAL_STATIONNUMBER");
    assertThat(parsed.tLUnit()).isEqualTo("VAL_TLUNIT");
    assertThat(parsed.ssn()).isEqualTo("VAL_SSN");
    assertThat(parsed.dutyBasis()).isEqualTo("VAL_DUTYBASIS");
    assertThat(parsed.education()).isEqualTo("VAL_EDUCATION");
    assertThat(parsed.flsa()).isEqualTo("VAL_FLSA");
    assertThat(parsed.functionalCode()).isEqualTo("VAL_FUNCTIONALCODE");
    assertThat(parsed.grade()).isEqualTo("VAL_GRADE");
    assertThat(parsed.leaveGroup()).isEqualTo("VAL_LEAVEGROUP");
    assertThat(parsed.f15_8bNormalHours()).isEqualTo(42.0);
    assertThat(parsed.occupationSeriesTitle()).isEqualTo("VAL_OCCUPATIONSERIESTITLE");
    assertThat(parsed.laborDistCode1CostCenter()).isEqualTo("VAL_LABORDISTCODE1COSTCENTER");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-245", PRS1245Entity::new);
    var res = testKit.method(PRS1245Entity::upsertRecord)
        .invoke(new PRS1245Entity.RecordEntry("450", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
