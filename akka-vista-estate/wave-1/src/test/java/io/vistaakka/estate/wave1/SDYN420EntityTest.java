package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class SDYN420EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForSDYN420() {
    var testKit = EventSourcedTestKit.of("va-east-420", SDYN420Entity::new);

    var typed = new SDYN420Entity.PrimaryRecord("1001", "va-east", "409.44", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(SDYN420Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(SDYN420Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(SDYN420Entity::recordRpcCall)
        .invoke(new SDYN420Entity.RpcCommand("SDYN_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("SDYN");
    assertThat(state.packageIen()).isEqualTo(420);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(SDYN420Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-420", SDYN420Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^101");
    var r = testKit.method(SDYN420Entity::ingestRawFileManNodes)
        .invoke(new SDYN420Entity.RawFileManNodeCommand("409.44", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.provider()).isEqualTo("101");
    assertThat(parsed.outpatientEncounter()).isEqualTo("101");
    assertThat(parsed.providerTypeCode()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-420", SDYN420Entity::new);
    var res = testKit.method(SDYN420Entity::upsertRecord)
        .invoke(new SDYN420Entity.RecordEntry("409.44", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
