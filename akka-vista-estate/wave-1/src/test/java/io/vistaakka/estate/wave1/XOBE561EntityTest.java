package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class XOBE561EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForXOBE561() {
    var testKit = EventSourcedTestKit.of("va-east-561", XOBE561Entity::new);

    var typed = new XOBE561Entity.PrimaryRecord("1001", "va-east", "FILEMAN_DEFAULT", Map.of("station", "500"));
    var r1 = testKit.method(XOBE561Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(XOBE561Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(XOBE561Entity::recordRpcCall)
        .invoke(new XOBE561Entity.RpcCommand("XOBE ESIG GET CODE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("XOBE");
    assertThat(state.packageIen()).isEqualTo(561);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(XOBE561Entity.FILE_SCHEMAS.size()).isEqualTo(0);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-561", XOBE561Entity::new);
    Map<String, String> rawNodes = Map.of("0", "RECORD_01^ACTIVE");
    var r = testKit.method(XOBE561Entity::ingestRawFileManNodes)
        .invoke(new XOBE561Entity.RawFileManNodeCommand("FILEMAN_DEFAULT", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-561", XOBE561Entity::new);
    var res = testKit.method(XOBE561Entity::upsertRecord)
        .invoke(new XOBE561Entity.RecordEntry("FILEMAN_DEFAULT", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
