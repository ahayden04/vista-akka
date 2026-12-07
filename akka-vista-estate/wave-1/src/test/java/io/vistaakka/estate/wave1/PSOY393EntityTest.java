package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOY393EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOY393() {
    var testKit = EventSourcedTestKit.of("va-east-393", PSOY393Entity::new);

    var typed = new PSOY393Entity.PrimaryRecord("1001", "va-east", "53", "VAL_NAME", "VAL_ABBR", 42.0, 42.0, "1", "1", "0", "0", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PSOY393Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOY393Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOY393Entity::recordRpcCall)
        .invoke(new PSOY393Entity.RpcCommand("PSOY_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOY");
    assertThat(state.packageIen()).isEqualTo(393);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOY393Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-393", PSOY393Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBR^42.0^42.0^1^1^0^0");
    var r = testKit.method(PSOY393Entity::ingestRawFileManNodes)
        .invoke(new PSOY393Entity.RawFileManNodeCommand("53", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbr()).isEqualTo("VAL_ABBR");
    assertThat(parsed.daysSupply()).isEqualTo(42.0);
    assertThat(parsed.refills()).isEqualTo(42.0);
    assertThat(parsed.renewable()).isEqualTo("1");
    assertThat(parsed.scAAOtherInpatientNva()).isEqualTo("1");
    assertThat(parsed.exemptFromCopayment()).isEqualTo("0");
    assertThat(parsed.exemptFromChampusBilling()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-393", PSOY393Entity::new);
    var res = testKit.method(PSOY393Entity::upsertRecord)
        .invoke(new PSOY393Entity.RecordEntry("53", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
