package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRSX432EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRSX432() {
    var testKit = EventSourcedTestKit.of("va-east-432", PRSX432Entity::new);

    var typed = new PRSX432Entity.PrimaryRecord("1001", "va-east", "452.1", "VAL_PROGRAMCLASSTITLE", "VAL_DESCRIPTION", 42.0, "1M", "M", "101", "1", Map.of("station", "500"));
    var r1 = testKit.method(PRSX432Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRSX432Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRSX432Entity::recordRpcCall)
        .invoke(new PRSX432Entity.RpcCommand("PRSX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRSX");
    assertThat(state.packageIen()).isEqualTo(432);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRSX432Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-432", PRSX432Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PROGRAMCLASSTITLE^VAL_DESCRIPTION^42.0^^^1M^M^101^1");
    var r = testKit.method(PRSX432Entity::ingestRawFileManNodes)
        .invoke(new PRSX432Entity.RawFileManNodeCommand("452.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.programClassTitle()).isEqualTo("VAL_PROGRAMCLASSTITLE");
    assertThat(parsed.description()).isEqualTo("VAL_DESCRIPTION");
    assertThat(parsed.prseProgramClassLengthHrs()).isEqualTo(42.0);
    assertThat(parsed.requiredFrequency()).isEqualTo("1M");
    assertThat(parsed.typeOfEducation()).isEqualTo("M");
    assertThat(parsed.service()).isEqualTo("101");
    assertThat(parsed.openClosed()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-432", PRSX432Entity::new);
    var res = testKit.method(PRSX432Entity::upsertRecord)
        .invoke(new PRSX432Entity.RecordEntry("452.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
