package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYG325EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYG325() {
    var testKit = EventSourcedTestKit.of("va-east-325", DGYG325Entity::new);

    var typed = new DGYG325Entity.PrimaryRecord("1001", "va-east", "392.3", "VAL_ACCOUNT", "VAL_ACCOUNTNUMBER", "3261204", "3261204", "1", Map.of("station", "500"));
    var r1 = testKit.method(DGYG325Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYG325Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYG325Entity::recordRpcCall)
        .invoke(new DGYG325Entity.RpcCommand("DGYG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYG");
    assertThat(state.packageIen()).isEqualTo(325);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYG325Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-325", DGYG325Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ACCOUNT^VAL_ACCOUNTNUMBER^3261204^3261204^1");
    var r = testKit.method(DGYG325Entity::ingestRawFileManNodes)
        .invoke(new DGYG325Entity.RawFileManNodeCommand("392.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.account()).isEqualTo("VAL_ACCOUNT");
    assertThat(parsed.accountNumber()).isEqualTo("VAL_ACCOUNTNUMBER");
    assertThat(parsed.activeDate()).isEqualTo("3261204");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.accountType()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-325", DGYG325Entity::new);
    var res = testKit.method(DGYG325Entity::upsertRecord)
        .invoke(new DGYG325Entity.RecordEntry("392.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
