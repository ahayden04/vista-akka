package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class HDI559EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForHDI559() {
    var testKit = EventSourcedTestKit.of("va-east-559", HDI559Entity::new);

    var typed = new HDI559Entity.PrimaryRecord("1001", "va-east", "7118.25", "101", "101", "101", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(HDI559Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(HDI559Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(HDI559Entity::recordRpcCall)
        .invoke(new HDI559Entity.RpcCommand("HDI_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("HDI");
    assertThat(state.packageIen()).isEqualTo(559);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(HDI559Entity.FILE_SCHEMAS.size()).isEqualTo(10);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-559", HDI559Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^101^3261204");
    var r = testKit.method(HDI559Entity::ingestRawFileManNodes)
        .invoke(new HDI559Entity.RawFileManNodeCommand("7118.25", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.system()).isEqualTo("101");
    assertThat(parsed.fileField()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("101");
    assertThat(parsed.statusDateTime()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-559", HDI559Entity::new);
    var res = testKit.method(HDI559Entity::upsertRecord)
        .invoke(new HDI559Entity.RecordEntry("7118.25", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
