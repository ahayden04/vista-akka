package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSW271EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSW271() {
    var testKit = EventSourcedTestKit.of("va-east-271", PSW271Entity::new);

    var typed = new PSW271Entity.PrimaryRecord("1001", "va-east", "58.1", "VAL_AREAOFUSEAOU", "A", "0", "0", "0", "101", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(PSW271Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSW271Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSW271Entity::recordRpcCall)
        .invoke(new PSW271Entity.RpcCommand("PSW_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSW");
    assertThat(state.packageIen()).isEqualTo(271);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSW271Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-271", PSW271Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_AREAOFUSEAOU^A^0^0^0^101");
    var r = testKit.method(PSW271Entity::ingestRawFileManNodes)
        .invoke(new PSW271Entity.RawFileManNodeCommand("58.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.areaOfUseAou()).isEqualTo("VAL_AREAOFUSEAOU");
    assertThat(parsed.returnsCreditedTo()).isEqualTo("A");
    assertThat(parsed.countOnAmis()).isEqualTo("0");
    assertThat(parsed.askExpirationDate()).isEqualTo("0");
    assertThat(parsed.crashCartFlag()).isEqualTo("0");
    assertThat(parsed.crashCartLocation()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-271", PSW271Entity::new);
    var res = testKit.method(PSW271Entity::upsertRecord)
        .invoke(new PSW271Entity.RecordEntry("58.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
