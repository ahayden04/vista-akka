package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IVM312EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIVM312() {
    var testKit = EventSourcedTestKit.of("va-east-312", IVM312Entity::new);

    var typed = new IVM312Entity.PrimaryRecord("1001", "va-east", "301.62", "101", "3261204", "0", "101", "VAL_HL7MESSAGECONTROLID", "3261204", "101", "0", "101", "3261204", "1", Map.of("station", "500"));
    var r1 = testKit.method(IVM312Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IVM312Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IVM312Entity::recordRpcCall)
        .invoke(new IVM312Entity.RpcCommand("IVM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IVM");
    assertThat(state.packageIen()).isEqualTo(312);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IVM312Entity.FILE_SCHEMAS.size()).isEqualTo(16);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-312", IVM312Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^0^101^VAL_HL7MESSAGECONTROLID^3261204^101^0");
    var r = testKit.method(IVM312Entity::ingestRawFileManNodes)
        .invoke(new IVM312Entity.RawFileManNodeCommand("301.62", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.queryTransmissionDateTime()).isEqualTo("3261204");
    assertThat(parsed.queryStatus()).isEqualTo("0");
    assertThat(parsed.transmittedBy()).isEqualTo("101");
    assertThat(parsed.hl7MessageControlId()).isEqualTo("VAL_HL7MESSAGECONTROLID");
    assertThat(parsed.queryResponseRecDDateTime()).isEqualTo("3261204");
    assertThat(parsed.dhcpOption()).isEqualTo("101");
    assertThat(parsed.notifyFlag()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-312", IVM312Entity::new);
    var res = testKit.method(IVM312Entity::upsertRecord)
        .invoke(new IVM312Entity.RecordEntry("301.62", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
