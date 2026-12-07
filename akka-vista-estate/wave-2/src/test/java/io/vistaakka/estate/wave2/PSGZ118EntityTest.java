package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSGZ118EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSGZ118() {
    var testKit = EventSourcedTestKit.of("va-east-118", PSGZ118Entity::new);

    var typed = new PSGZ118Entity.PrimaryRecord("1001", "va-east", "58.1", "VAL_AREAOFUSEAOU", "A", "0", "0", "0", "101", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(PSGZ118Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSGZ118Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSGZ118Entity::recordRpcCall)
        .invoke(new PSGZ118Entity.RpcCommand("PSGZ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSGZ");
    assertThat(state.packageIen()).isEqualTo(118);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSGZ118Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-118", PSGZ118Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_AREAOFUSEAOU^A^0^0^0^101");
    var r = testKit.method(PSGZ118Entity::ingestRawFileManNodes)
        .invoke(new PSGZ118Entity.RawFileManNodeCommand("58.1", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-118", PSGZ118Entity::new);
    var res = testKit.method(PSGZ118Entity::upsertRecord)
        .invoke(new PSGZ118Entity.RecordEntry("58.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
