package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class FHY190EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForFHY190() {
    var testKit = EventSourcedTestKit.of("va-east-190", FHY190Entity::new);

    var typed = new FHY190Entity.PrimaryRecord("1001", "va-east", "117.1", "3261204", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(FHY190Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(FHY190Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(FHY190Entity::recordRpcCall)
        .invoke(new FHY190Entity.RpcCommand("FHY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("FHY");
    assertThat(state.packageIen()).isEqualTo(190);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(FHY190Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-190", FHY190Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0");
    var r = testKit.method(FHY190Entity::ingestRawFileManNodes)
        .invoke(new FHY190Entity.RawFileManNodeCommand("117.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.dailyFtee()).isEqualTo(42.0);
    assertThat(parsed.clinicalFtee()).isEqualTo(42.0);
    assertThat(parsed.administrativeFtee()).isEqualTo(42.0);
    assertThat(parsed.supportStaffFtee()).isEqualTo(42.0);
    assertThat(parsed.cfwsFtee()).isEqualTo(42.0);
    assertThat(parsed.daysOffHours()).isEqualTo(42.0);
    assertThat(parsed.lwopAwolHours()).isEqualTo(42.0);
    assertThat(parsed.overtimeHours()).isEqualTo(42.0);
    assertThat(parsed.unscheduledHours()).isEqualTo(42.0);
    assertThat(parsed.intermittentHours()).isEqualTo(42.0);
    assertThat(parsed.copHours()).isEqualTo(42.0);
    assertThat(parsed.annualLeaveHours()).isEqualTo(42.0);
    assertThat(parsed.sickLeaveHours()).isEqualTo(42.0);
    assertThat(parsed.otherLeaveHours()).isEqualTo(42.0);
    assertThat(parsed.loanedUnionHours()).isEqualTo(42.0);
    assertThat(parsed.compHours()).isEqualTo(42.0);
    assertThat(parsed.traineeHours()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-190", FHY190Entity::new);
    var res = testKit.method(FHY190Entity::upsertRecord)
        .invoke(new FHY190Entity.RecordEntry("117.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
