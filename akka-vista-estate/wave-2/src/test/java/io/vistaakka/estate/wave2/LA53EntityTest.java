package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class LA53EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForLA53() {
    var testKit = EventSourcedTestKit.of("va-east-53", LA53Entity::new);

    var typed = new LA53Entity.PrimaryRecord("1001", "va-east", "95.3", 42.0, "101", "101", "101", "101", "101", "101", "101", "101", "101", "101", "VAL_SOURCE", "VAL_NORMALRANGE", "101", 42.0, "VAL_MOLARMASS", "101", "1", Map.of("station", "500"));
    var r1 = testKit.method(LA53Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(LA53Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(LA53Entity::recordRpcCall)
        .invoke(new LA53Entity.RpcCommand("LA_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("LA");
    assertThat(state.packageIen()).isEqualTo(53);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(LA53Entity.FILE_SCHEMAS.size()).isEqualTo(30);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-53", LA53Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^101^101^101^101^101^101^101^101^VAL_SOURCE^VAL_NORMALRANGE^101^42.0^VAL_MOLARMASS^101^1");
    var r = testKit.method(LA53Entity::ingestRawFileManNodes)
        .invoke(new LA53Entity.RawFileManNodeCommand("95.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.code()).isEqualTo(42.0);
    assertThat(parsed.component()).isEqualTo("101");
    assertThat(parsed.challenge()).isEqualTo("101");
    assertThat(parsed.adjustment()).isEqualTo("101");
    assertThat(parsed.nonPatientSpecimen()).isEqualTo("101");
    assertThat(parsed.property()).isEqualTo("101");
    assertThat(parsed.timeAspect()).isEqualTo("101");
    assertThat(parsed.system()).isEqualTo("101");
    assertThat(parsed.scaleType()).isEqualTo("101");
    assertThat(parsed.methodType()).isEqualTo("101");
    assertThat(parsed.classVal()).isEqualTo("101");
    assertThat(parsed.source()).isEqualTo("VAL_SOURCE");
    assertThat(parsed.normalRange()).isEqualTo("VAL_NORMALRANGE");
    assertThat(parsed.units()).isEqualTo("101");
    assertThat(parsed.checkDigit()).isEqualTo(42.0);
    assertThat(parsed.molarMass()).isEqualTo("VAL_MOLARMASS");
    assertThat(parsed.timeModifier()).isEqualTo("101");
    assertThat(parsed.unitsRequired()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-53", LA53Entity::new);
    var res = testKit.method(LA53Entity::upsertRecord)
        .invoke(new LA53Entity.RecordEntry("95.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
