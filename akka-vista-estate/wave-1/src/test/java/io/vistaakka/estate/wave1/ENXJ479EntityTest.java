package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENXJ479EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENXJ479() {
    var testKit = EventSourcedTestKit.of("va-east-479", ENXJ479Entity::new);

    var typed = new ENXJ479Entity.PrimaryRecord("1001", "va-east", "6917", "VAL_NAME", 42.0, "VAL_BRIEFDESCRIPTION", "0", "101", "101", "VAL_ACCOUNT", "101", "VAL_ITEMNAMECODE", "3261204", "101", "3261204", "101", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(ENXJ479Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENXJ479Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENXJ479Entity::recordRpcCall)
        .invoke(new ENXJ479Entity.RpcCommand("ENXJ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENXJ");
    assertThat(state.packageIen()).isEqualTo(479);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENXJ479Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-479", ENXJ479Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^VAL_BRIEFDESCRIPTION^0^101^101^VAL_ACCOUNT^101^VAL_ITEMNAMECODE");
    var r = testKit.method(ENXJ479Entity::ingestRawFileManNodes)
        .invoke(new ENXJ479Entity.RawFileManNodeCommand("6917", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.lifeExpectancy()).isEqualTo(42.0);
    assertThat(parsed.briefDescription()).isEqualTo("VAL_BRIEFDESCRIPTION");
    assertThat(parsed.specialHandlingCode()).isEqualTo("0");
    assertThat(parsed.sku()).isEqualTo("101");
    assertThat(parsed.fscCode()).isEqualTo("101");
    assertThat(parsed.account()).isEqualTo("VAL_ACCOUNT");
    assertThat(parsed.subaccount()).isEqualTo("101");
    assertThat(parsed.itemNameCode()).isEqualTo("VAL_ITEMNAMECODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-479", ENXJ479Entity::new);
    var res = testKit.method(ENXJ479Entity::upsertRecord)
        .invoke(new ENXJ479Entity.RecordEntry("6917", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
