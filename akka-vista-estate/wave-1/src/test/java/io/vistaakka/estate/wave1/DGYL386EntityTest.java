package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYL386EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYL386() {
    var testKit = EventSourcedTestKit.of("va-east-386", DGYL386Entity::new);

    var typed = new DGYL386Entity.PrimaryRecord("1001", "va-east", "43.4", "VAL_NAME", "VAL_REGULATION", "VAL_CFR", "0", "1", "VAL_EDRCODE", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DGYL386Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYL386Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYL386Entity::recordRpcCall)
        .invoke(new DGYL386Entity.RpcCommand("DGYL_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYL");
    assertThat(state.packageIen()).isEqualTo(386);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYL386Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-386", DGYL386Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_REGULATION^VAL_CFR^0^1^VAL_EDRCODE");
    var r = testKit.method(DGYL386Entity::ingestRawFileManNodes)
        .invoke(new DGYL386Entity.RawFileManNodeCommand("43.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.regulation()).isEqualTo("VAL_REGULATION");
    assertThat(parsed.cfr()).isEqualTo("VAL_CFR");
    assertThat(parsed.active()).isEqualTo("0");
    assertThat(parsed.nursingHome()).isEqualTo("1");
    assertThat(parsed.edrCode()).isEqualTo("VAL_EDRCODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-386", DGYL386Entity::new);
    var res = testKit.method(DGYL386Entity::upsertRecord)
        .invoke(new DGYL386Entity.RecordEntry("43.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
