package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class USR515EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForUSR515() {
    var testKit = EventSourcedTestKit.of("va-east-515", USR515Entity::new);

    var typed = new USR515Entity.PrimaryRecord("1001", "va-east", "8930.3", "101", "101", "3261204", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(USR515Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(USR515Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(USR515Entity::recordRpcCall)
        .invoke(new USR515Entity.RpcCommand("USR_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("USR");
    assertThat(state.packageIen()).isEqualTo(515);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(USR515Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-515", USR515Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^3261204");
    var r = testKit.method(USR515Entity::ingestRawFileManNodes)
        .invoke(new USR515Entity.RawFileManNodeCommand("8930.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.member()).isEqualTo("101");
    assertThat(parsed.userClass()).isEqualTo("101");
    assertThat(parsed.effectiveDate()).isEqualTo("3261204");
    assertThat(parsed.expirationDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-515", USR515Entity::new);
    var res = testKit.method(USR515Entity::upsertRecord)
        .invoke(new USR515Entity.RecordEntry("8930.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
