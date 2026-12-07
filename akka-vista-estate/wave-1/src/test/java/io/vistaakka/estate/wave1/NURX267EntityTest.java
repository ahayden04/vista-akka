package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NURX267EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNURX267() {
    var testKit = EventSourcedTestKit.of("va-east-267", NURX267Entity::new);

    var typed = new NURX267Entity.PrimaryRecord("1001", "va-east", "210", "101", "A", "3261204", "3261204", "0", "101", "Y", "VAL_MAILINGADDRESS", "VAL_MAILINGADDRESS2", "VAL_MAILINGADDRESS3", "VAL_MAILINGCITY", "101", "VAL_MAILINGZIPCODE", "3261204", "101", "101", "Y", "VAL_INSTITUTION", Map.of("station", "500"));
    var r1 = testKit.method(NURX267Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NURX267Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NURX267Entity::recordRpcCall)
        .invoke(new NURX267Entity.RpcCommand("NURX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NURX");
    assertThat(state.packageIen()).isEqualTo(267);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NURX267Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-267", NURX267Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^A^^^3261204^3261204^^0");
    var r = testKit.method(NURX267Entity::ingestRawFileManNodes)
        .invoke(new NURX267Entity.RawFileManNodeCommand("210", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.employeeName()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.vaEmploymentStartingDate()).isEqualTo("3261204");
    assertThat(parsed.stationEntryOnDutyDate()).isEqualTo("3261204");
    assertThat(parsed.veteranPreference()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-267", NURX267Entity::new);
    var res = testKit.method(NURX267Entity::upsertRecord)
        .invoke(new NURX267Entity.RecordEntry("210", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
