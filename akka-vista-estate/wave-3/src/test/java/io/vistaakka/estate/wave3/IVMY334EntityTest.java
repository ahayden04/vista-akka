package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IVMY334EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIVMY334() {
    var testKit = EventSourcedTestKit.of("va-east-334", IVMY334Entity::new);

    var typed = new IVMY334Entity.PrimaryRecord("1001", "va-east", "301.5", "101", "3261204", "1", "1", "3261204", "101", "101", "3261204", "3261204", "3261204", "3261204", "101", "1", "3261204", "0", "0", "0", Map.of("station", "500"));
    var r1 = testKit.method(IVMY334Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IVMY334Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IVMY334Entity::recordRpcCall)
        .invoke(new IVMY334Entity.RpcCommand("IVMY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IVMY");
    assertThat(state.packageIen()).isEqualTo(334);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IVMY334Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-334", IVMY334Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^1^1^3261204^101^101^3261204^3261204^3261204^3261204");
    var r = testKit.method(IVMY334Entity::ingestRawFileManNodes)
        .invoke(new IVMY334Entity.RawFileManNodeCommand("301.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.incomeYear()).isEqualTo("3261204");
    assertThat(parsed.transmissionStatus()).isEqualTo("1");
    assertThat(parsed.stopFlag()).isEqualTo("1");
    assertThat(parsed.queryTransmissionDateTime()).isEqualTo("3261204");
    assertThat(parsed.futureMeansTest()).isEqualTo("101");
    assertThat(parsed.futureRxCopayTest()).isEqualTo("101");
    assertThat(parsed.meansTestDeletionTestDate()).isEqualTo("3261204");
    assertThat(parsed.rxTestDeletionTestDate()).isEqualTo("3261204");
    assertThat(parsed.hardshipDeletionTestDate()).isEqualTo("3261204");
    assertThat(parsed.ltcCopayExmptTestDeleteDt()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-334", IVMY334Entity::new);
    var res = testKit.method(IVMY334Entity::upsertRecord)
        .invoke(new IVMY334Entity.RecordEntry("301.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
