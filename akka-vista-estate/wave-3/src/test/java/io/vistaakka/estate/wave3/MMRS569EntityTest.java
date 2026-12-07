package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MMRS569EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMMRS569() {
    var testKit = EventSourcedTestKit.of("va-east-569", MMRS569Entity::new);

    var typed = new MMRS569Entity.PrimaryRecord("1001", "va-east", "104", "101", "0", "0", "0", "0", Map.of("station", "500"));
    var r1 = testKit.method(MMRS569Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MMRS569Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MMRS569Entity::recordRpcCall)
        .invoke(new MMRS569Entity.RpcCommand("MMRS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MMRS");
    assertThat(state.packageIen()).isEqualTo(569);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MMRS569Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-569", MMRS569Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^0^0^0^0");
    var r = testKit.method(MMRS569Entity::ingestRawFileManNodes)
        .invoke(new MMRS569Entity.RawFileManNodeCommand("104", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.receivingUnitScreen()).isEqualTo("0");
    assertThat(parsed.dischargingUnitScreen()).isEqualTo("0");
    assertThat(parsed.screenPosOnTransferIn()).isEqualTo("0");
    assertThat(parsed.screenPosOnDischarge()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-569", MMRS569Entity::new);
    var res = testKit.method(MMRS569Entity::upsertRecord)
        .invoke(new MMRS569Entity.RecordEntry("104", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
