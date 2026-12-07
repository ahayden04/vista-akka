package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYN389EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYN389() {
    var testKit = EventSourcedTestKit.of("va-east-389", DGYN389Entity::new);

    var typed = new DGYN389Entity.PrimaryRecord("1001", "va-east", "40.8", "VAL_NAME", "VAL_FACILITYNUMBER", "1", "0", "0", "0", "101", "Y", 42.0, "VAL_DEFAULT1010PRINTER", "VAL_DEFAULTDRUGPROFILEPRINTER", "VAL_DEFAULTROUTINGSLIPPRINTER", "VAL_DIVISIONPTFPRINTER", "1", "3261204", "101", "1", "VAL_OPLABTESTSTARTTIME", Map.of("station", "500"));
    var r1 = testKit.method(DGYN389Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYN389Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYN389Entity::recordRpcCall)
        .invoke(new DGYN389Entity.RpcCommand("DGYN_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYN");
    assertThat(state.packageIen()).isEqualTo(389);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYN389Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-389", DGYN389Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_FACILITYNUMBER^1^0^0^0^101^Y");
    var r = testKit.method(DGYN389Entity::ingestRawFileManNodes)
        .invoke(new DGYN389Entity.RawFileManNodeCommand("40.8", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.facilityNumber()).isEqualTo("VAL_FACILITYNUMBER");
    assertThat(parsed.outpatientOnly()).isEqualTo("1");
    assertThat(parsed.printAa96OnGL()).isEqualTo("0");
    assertThat(parsed.printAaOnGL()).isEqualTo("0");
    assertThat(parsed.nhcuDomHospGL()).isEqualTo("0");
    assertThat(parsed.institutionFilePointer()).isEqualTo("101");
    assertThat(parsed.printWristbands()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-389", DGYN389Entity::new);
    var res = testKit.method(DGYN389Entity::upsertRecord)
        .invoke(new DGYN389Entity.RecordEntry("40.8", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
