package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSX528EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSX528() {
    var testKit = EventSourcedTestKit.of("va-east-528", PSX528Entity::new);

    var typed = new PSX528Entity.PrimaryRecord("1001", "va-east", "550", "VAL_SYSTEM", "A", "H", "101", "101", 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSX528Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSX528Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSX528Entity::recordRpcCall)
        .invoke(new PSX528Entity.RpcCommand("PSX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSX");
    assertThat(state.packageIen()).isEqualTo(528);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSX528Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-528", PSX528Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SYSTEM^A^H^101");
    var r = testKit.method(PSX528Entity::ingestRawFileManNodes)
        .invoke(new PSX528Entity.RawFileManNodeCommand("550", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.system()).isEqualTo("VAL_SYSTEM");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.xmitStatus()).isEqualTo("H");
    assertThat(parsed.cmopDomain()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-528", PSX528Entity::new);
    var res = testKit.method(PSX528Entity::upsertRecord)
        .invoke(new PSX528Entity.RecordEntry("550", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
