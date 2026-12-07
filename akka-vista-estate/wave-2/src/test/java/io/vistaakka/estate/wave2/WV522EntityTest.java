package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class WV522EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForWV522() {
    var testKit = EventSourcedTestKit.of("va-east-522", WV522Entity::new);

    var typed = new WV522Entity.PrimaryRecord("1001", "va-east", "790.404", "VAL_NOTIFICATIONPURPOSE", "1", "VAL_SYNONYM", "1", "BR", "1", "101", "VAL_BRTXDUEDATE", "101", "VAL_CXTXDUEDATE", Map.of("station", "500"));
    var r1 = testKit.method(WV522Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(WV522Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(WV522Entity::recordRpcCall)
        .invoke(new WV522Entity.RpcCommand("WVRPCOR COVER", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("WV");
    assertThat(state.packageIen()).isEqualTo(522);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(WV522Entity.FILE_SCHEMAS.size()).isEqualTo(25);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-522", WV522Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NOTIFICATIONPURPOSE^1^VAL_SYNONYM^1^BR^1^101^VAL_BRTXDUEDATE^101^VAL_CXTXDUEDATE");
    var r = testKit.method(WV522Entity::ingestRawFileManNodes)
        .invoke(new WV522Entity.RawFileManNodeCommand("790.404", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.notificationPurpose()).isEqualTo("VAL_NOTIFICATIONPURPOSE");
    assertThat(parsed.priority()).isEqualTo("1");
    assertThat(parsed.synonym()).isEqualTo("VAL_SYNONYM");
    assertThat(parsed.active()).isEqualTo("1");
    assertThat(parsed.associateWithBrCxTx()).isEqualTo("BR");
    assertThat(parsed.resultOrReminderLetter()).isEqualTo("1");
    assertThat(parsed.brTxNeed()).isEqualTo("101");
    assertThat(parsed.brTxDueDate()).isEqualTo("VAL_BRTXDUEDATE");
    assertThat(parsed.cxTxNeed()).isEqualTo("101");
    assertThat(parsed.cxTxDueDate()).isEqualTo("VAL_CXTXDUEDATE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-522", WV522Entity::new);
    var res = testKit.method(WV522Entity::upsertRecord)
        .invoke(new WV522Entity.RecordEntry("790.404", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
