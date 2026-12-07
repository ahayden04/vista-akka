package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYP307EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYP307() {
    var testKit = EventSourcedTestKit.of("va-east-307", DGYP307Entity::new);

    var typed = new DGYP307Entity.PrimaryRecord("1001", "va-east", "40.8", "VAL_NAME", "VAL_FACILITYNUMBER", "1", "0", "0", "0", "101", "Y", 42.0, "VAL_DEFAULT1010PRINTER", "VAL_DEFAULTDRUGPROFILEPRINTER", "VAL_DEFAULTROUTINGSLIPPRINTER", "VAL_DIVISIONPTFPRINTER", "1", "3261204", "101", "1", "VAL_OPLABTESTSTARTTIME", Map.of("station", "500"));
    var r1 = testKit.method(DGYP307Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYP307Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYP307Entity::recordRpcCall)
        .invoke(new DGYP307Entity.RpcCommand("DGYP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYP");
    assertThat(state.packageIen()).isEqualTo(307);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYP307Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-307", DGYP307Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_FACILITYNUMBER^1^0^0^0^101^Y");
    var r = testKit.method(DGYP307Entity::ingestRawFileManNodes)
        .invoke(new DGYP307Entity.RawFileManNodeCommand("40.8", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-307", DGYP307Entity::new);
    var res = testKit.method(DGYP307Entity::upsertRecord)
        .invoke(new DGYP307Entity.RecordEntry("40.8", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
