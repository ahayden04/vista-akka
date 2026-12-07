package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EC499EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEC499() {
    var testKit = EventSourcedTestKit.of("va-east-499", EC499Entity::new);

    var typed = new EC499Entity.PrimaryRecord("1001", "va-east", "725", "VAL_NAME", "VAL_NATIONALNUMBER", "3261204", "VAL_SYNONYM", "101", Map.of("station", "500"));
    var r1 = testKit.method(EC499Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EC499Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EC499Entity::recordRpcCall)
        .invoke(new EC499Entity.RpcCommand("EC GETDSSUNITUSRS", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EC");
    assertThat(state.packageIen()).isEqualTo(499);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EC499Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-499", EC499Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_NATIONALNUMBER^3261204^VAL_SYNONYM^101");
    var r = testKit.method(EC499Entity::ingestRawFileManNodes)
        .invoke(new EC499Entity.RawFileManNodeCommand("725", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.nationalNumber()).isEqualTo("VAL_NATIONALNUMBER");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.synonym()).isEqualTo("VAL_SYNONYM");
    assertThat(parsed.cpt()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-499", EC499Entity::new);
    var res = testKit.method(EC499Entity::upsertRecord)
        .invoke(new EC499Entity.RecordEntry("725", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
