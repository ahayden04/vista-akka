package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MC2172EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForMC2172() {
    var testKit = EventSourcedTestKit.of("va-east-172", MC2172Entity::new);

    var typed = new MC2172Entity.PrimaryRecord("1001", "va-east", "698.4", "VAL_MODELNUMBERNAME", "G", "101", Map.of("station", "500"));
    var r1 = testKit.method(MC2172Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(MC2172Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(MC2172Entity::recordRpcCall)
        .invoke(new MC2172Entity.RpcCommand("MC2_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("MC2");
    assertThat(state.packageIen()).isEqualTo(172);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(MC2172Entity.FILE_SCHEMAS.size()).isEqualTo(38);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-172", MC2172Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_MODELNUMBERNAME^G^101");
    var r = testKit.method(MC2172Entity::ingestRawFileManNodes)
        .invoke(new MC2172Entity.RawFileManNodeCommand("698.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.modelNumberName()).isEqualTo("VAL_MODELNUMBERNAME");
    assertThat(parsed.typeOfEquipment()).isEqualTo("G");
    assertThat(parsed.manufacturer()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-172", MC2172Entity::new);
    var res = testKit.method(MC2172Entity::upsertRecord)
        .invoke(new MC2172Entity.RecordEntry("698.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
