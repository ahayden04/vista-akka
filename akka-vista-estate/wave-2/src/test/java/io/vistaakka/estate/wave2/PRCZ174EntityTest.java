package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRCZ174EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRCZ174() {
    var testKit = EventSourcedTestKit.of("va-east-174", PRCZ174Entity::new);

    var typed = new PRCZ174Entity.PrimaryRecord("1001", "va-east", "430", "VAL_BILLNO", "101", 42.0, "VAL_GLNO", "101", "101", "101", "101", "101", "3261204", "3261204", "101", "101", "3261204", "VAL_STATUSREMARK", "101", "101", "VAL_APPROPRIATIONSYMBOL", Map.of("station", "500"));
    var r1 = testKit.method(PRCZ174Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRCZ174Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRCZ174Entity::recordRpcCall)
        .invoke(new PRCZ174Entity.RpcCommand("PRCZ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRCZ");
    assertThat(state.packageIen()).isEqualTo(174);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRCZ174Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-174", PRCZ174Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_BILLNO^101^42.0^VAL_GLNO^101^101^101^101^101^3261204^3261204^101^101^3261204^VAL_STATUSREMARK^101^101^VAL_APPROPRIATIONSYMBOL");
    var r = testKit.method(PRCZ174Entity::ingestRawFileManNodes)
        .invoke(new PRCZ174Entity.RawFileManNodeCommand("430", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.billNo()).isEqualTo("VAL_BILLNO");
    assertThat(parsed.category()).isEqualTo("101");
    assertThat(parsed.originalAmount()).isEqualTo(42.0);
    assertThat(parsed.glNo()).isEqualTo("VAL_GLNO");
    assertThat(parsed.billResultingFrom()).isEqualTo("101");
    assertThat(parsed.accountReceivableSection()).isEqualTo("101");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.currentStatus()).isEqualTo("101");
    assertThat(parsed.debtor()).isEqualTo("101");
    assertThat(parsed.dateBillPrepared()).isEqualTo("3261204");
    assertThat(parsed.dateCalmDone()).isEqualTo("3261204");
    assertThat(parsed.fm12()).isEqualTo("101");
    assertThat(parsed.agentCashier()).isEqualTo("101");
    assertThat(parsed.dateStatusUpdated()).isEqualTo("3261204");
    assertThat(parsed.statusRemark()).isEqualTo("VAL_STATUSREMARK");
    assertThat(parsed.typeOfCare()).isEqualTo("101");
    assertThat(parsed.statusUpdatedBy()).isEqualTo("101");
    assertThat(parsed.appropriationSymbol()).isEqualTo("VAL_APPROPRIATIONSYMBOL");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-174", PRCZ174Entity::new);
    var res = testKit.method(PRCZ174Entity::upsertRecord)
        .invoke(new PRCZ174Entity.RecordEntry("430", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
