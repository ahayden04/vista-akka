package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRXF487EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRXF487() {
    var testKit = EventSourcedTestKit.of("va-east-487", PRXF487Entity::new);

    var typed = new PRXF487Entity.PrimaryRecord("1001", "va-east", "410", "VAL_TRANSACTIONNUMBER", "C", "VAL_TEMPORARYTRANSNUMBER", "101", "VAL_STATIONNUMBER", "101", "1", 42.0, "1", "101", "3261204", "E", "3261204", "3261204", "101", "3261204", "3261204", "EM", Map.of("station", "500"));
    var r1 = testKit.method(PRXF487Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRXF487Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRXF487Entity::recordRpcCall)
        .invoke(new PRXF487Entity.RpcCommand("PRXF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRXF");
    assertThat(state.packageIen()).isEqualTo(487);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRXF487Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-487", PRXF487Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_TRANSACTIONNUMBER^C^VAL_TEMPORARYTRANSNUMBER^101^VAL_STATIONNUMBER^101^1^42.0^1^101^3261204^E");
    var r = testKit.method(PRXF487Entity::ingestRawFileManNodes)
        .invoke(new PRXF487Entity.RawFileManNodeCommand("410", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.transactionNumber()).isEqualTo("VAL_TRANSACTIONNUMBER");
    assertThat(parsed.transactionType()).isEqualTo("C");
    assertThat(parsed.temporaryTransNumber()).isEqualTo("VAL_TEMPORARYTRANSNUMBER");
    assertThat(parsed.formType()).isEqualTo("101");
    assertThat(parsed.stationNumber()).isEqualTo("VAL_STATIONNUMBER");
    assertThat(parsed.inventoryDistributionPoint()).isEqualTo("101");
    assertThat(parsed.intervalIssue()).isEqualTo("1");
    assertThat(parsed.monthOf1358()).isEqualTo(42.0);
    assertThat(parsed.converted1358()).isEqualTo("1");
    assertThat(parsed.substation()).isEqualTo("101");
    assertThat(parsed.runningBalanceQuarterDate()).isEqualTo("3261204");
    assertThat(parsed.runningBalanceStatus()).isEqualTo("E");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-487", PRXF487Entity::new);
    var res = testKit.method(PRXF487Entity::upsertRecord)
        .invoke(new PRXF487Entity.RecordEntry("410", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
