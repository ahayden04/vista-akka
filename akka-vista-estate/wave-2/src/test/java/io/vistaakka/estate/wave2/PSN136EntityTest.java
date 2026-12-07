package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSN136EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSN136() {
    var testKit = EventSourcedTestKit.of("va-east-136", PSN136Entity::new);

    var typed = new PSN136Entity.PrimaryRecord("1001", "va-east", "50.67", 42.0, "VAL_NDC", "VAL_UPN", "101", "VAL_TRADENAME", "101", "3261204", "101", "101", "O", Map.of("station", "500"));
    var r1 = testKit.method(PSN136Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSN136Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSN136Entity::recordRpcCall)
        .invoke(new PSN136Entity.RpcCommand("PSN FDA MED GUIDE PRINT QUEUE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSN");
    assertThat(state.packageIen()).isEqualTo(136);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSN136Entity.FILE_SCHEMAS.size()).isEqualTo(16);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-136", PSN136Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_NDC^VAL_UPN^101^VAL_TRADENAME^101^3261204^101^101^O");
    var r = testKit.method(PSN136Entity::ingestRawFileManNodes)
        .invoke(new PSN136Entity.RawFileManNodeCommand("50.67", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.sequenceNumber()).isEqualTo(42.0);
    assertThat(parsed.ndc()).isEqualTo("VAL_NDC");
    assertThat(parsed.upn()).isEqualTo("VAL_UPN");
    assertThat(parsed.manufacturer()).isEqualTo("101");
    assertThat(parsed.tradeName()).isEqualTo("VAL_TRADENAME");
    assertThat(parsed.vaProductName()).isEqualTo("101");
    assertThat(parsed.inactivationDate()).isEqualTo("3261204");
    assertThat(parsed.packageSize()).isEqualTo("101");
    assertThat(parsed.packageType()).isEqualTo("101");
    assertThat(parsed.otxRxIndicator()).isEqualTo("O");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-136", PSN136Entity::new);
    var res = testKit.method(PSN136Entity::upsertRecord)
        .invoke(new PSN136Entity.RecordEntry("50.67", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
