package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class XVVM518EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForXVVM518() {
    var testKit = EventSourcedTestKit.of("va-east-518", XVVM518Entity::new);

    var typed = new XVVM518Entity.PrimaryRecord("1001", "va-east", "19200.114", "VAL_NAME", "n", "VAL_IDENTIFIER", "VAL_DEFAULTVAL", Map.of("station", "500"));
    var r1 = testKit.method(XVVM518Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(XVVM518Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(XVVM518Entity::recordRpcCall)
        .invoke(new XVVM518Entity.RpcCommand("XVVM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("XVVM");
    assertThat(state.packageIen()).isEqualTo(518);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(XVVM518Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-518", XVVM518Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^n");
    var r = testKit.method(XVVM518Entity::ingestRawFileManNodes)
        .invoke(new XVVM518Entity.RawFileManNodeCommand("19200.114", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.active()).isEqualTo("n");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-518", XVVM518Entity::new);
    var res = testKit.method(XVVM518Entity::upsertRecord)
        .invoke(new XVVM518Entity.RecordEntry("19200.114", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
