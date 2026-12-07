package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IB192EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIB192() {
    var testKit = EventSourcedTestKit.of("va-east-192", IB192Entity::new);

    var typed = new IB192Entity.PrimaryRecord("1001", "va-east", "363.2", "101", "101", "3261204", "3261204", 42.0, "101", "101", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(IB192Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IB192Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IB192Entity::recordRpcCall)
        .invoke(new IB192Entity.RpcCommand("IBARXM QUERY ONLY", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IB");
    assertThat(state.packageIen()).isEqualTo(192);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IB192Entity.FILE_SCHEMAS.size()).isEqualTo(252);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-192", IB192Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204^3261204^42.0^101^101^42.0");
    var r = testKit.method(IB192Entity::ingestRawFileManNodes)
        .invoke(new IB192Entity.RawFileManNodeCommand("363.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.chargeSet()).isEqualTo("101");
    assertThat(parsed.effectiveDate()).isEqualTo("3261204");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.unitCharge()).isEqualTo(42.0);
    assertThat(parsed.revenueCode()).isEqualTo("101");
    assertThat(parsed.cptModifier()).isEqualTo("101");
    assertThat(parsed.baseCharge()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-192", IB192Entity::new);
    var res = testKit.method(IB192Entity::upsertRecord)
        .invoke(new IB192Entity.RecordEntry("363.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
