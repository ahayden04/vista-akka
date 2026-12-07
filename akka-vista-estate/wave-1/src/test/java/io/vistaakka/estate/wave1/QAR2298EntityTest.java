package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAR2298EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAR2298() {
    var testKit = EventSourcedTestKit.of("va-east-298", QAR2298Entity::new);

    var typed = new QAR2298Entity.PrimaryRecord("1001", "va-east", "730", "VAL_NAME", "VAL_ROUTINGSYMBOL", "0", "VAL_DSSSERVICECODE", "VAL_VACOSTCENTER", Map.of("station", "500"));
    var r1 = testKit.method(QAR2298Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAR2298Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAR2298Entity::recordRpcCall)
        .invoke(new QAR2298Entity.RpcCommand("QAR2_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAR2");
    assertThat(state.packageIen()).isEqualTo(298);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAR2298Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-298", QAR2298Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ROUTINGSYMBOL^0^VAL_DSSSERVICECODE^VAL_VACOSTCENTER");
    var r = testKit.method(QAR2298Entity::ingestRawFileManNodes)
        .invoke(new QAR2298Entity.RawFileManNodeCommand("730", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.routingSymbol()).isEqualTo("VAL_ROUTINGSYMBOL");
    assertThat(parsed.localService()).isEqualTo("0");
    assertThat(parsed.dssServiceCode()).isEqualTo("VAL_DSSSERVICECODE");
    assertThat(parsed.vaCostCenter()).isEqualTo("VAL_VACOSTCENTER");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-298", QAR2298Entity::new);
    var res = testKit.method(QAR2298Entity::upsertRecord)
        .invoke(new QAR2298Entity.RecordEntry("730", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
