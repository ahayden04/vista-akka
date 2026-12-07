package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAN1273EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAN1273() {
    var testKit = EventSourcedTestKit.of("va-east-273", QAN1273Entity::new);

    var typed = new QAN1273Entity.PrimaryRecord("1001", "va-east", "730", "VAL_NAME", "VAL_ROUTINGSYMBOL", "0", "VAL_DSSSERVICECODE", "VAL_VACOSTCENTER", Map.of("station", "500"));
    var r1 = testKit.method(QAN1273Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAN1273Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAN1273Entity::recordRpcCall)
        .invoke(new QAN1273Entity.RpcCommand("QAN1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAN1");
    assertThat(state.packageIen()).isEqualTo(273);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAN1273Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-273", QAN1273Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ROUTINGSYMBOL^0^VAL_DSSSERVICECODE^VAL_VACOSTCENTER");
    var r = testKit.method(QAN1273Entity::ingestRawFileManNodes)
        .invoke(new QAN1273Entity.RawFileManNodeCommand("730", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-273", QAN1273Entity::new);
    var res = testKit.method(QAN1273Entity::upsertRecord)
        .invoke(new QAN1273Entity.RecordEntry("730", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
