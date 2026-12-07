package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class YSA481EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForYSA481() {
    var testKit = EventSourcedTestKit.of("va-east-481", YSA481Entity::new);

    var typed = new YSA481Entity.PrimaryRecord("1001", "va-east", "601", "VAL_INSTRUMENT", "I", 42.0, "VAL_TESTCLERICALENTRYSTRING", 42.0, "101", "3261204", "V", "I", "Y", 42.0, 42.0, "N", "N", "101", 42.0, "VAL_ADMINISTRATIONCODE", "VAL_REPORTCODE", Map.of("station", "500"));
    var r1 = testKit.method(YSA481Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(YSA481Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(YSA481Entity::recordRpcCall)
        .invoke(new YSA481Entity.RpcCommand("YSRP ASI NARRATIVE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("YSA");
    assertThat(state.packageIen()).isEqualTo(481);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(YSA481Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-481", YSA481Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_INSTRUMENT^I^42.0^VAL_TESTCLERICALENTRYSTRING^42.0^101^3261204^V^I^Y^42.0^42.0^N^N^101^42.0");
    var r = testKit.method(YSA481Entity::ingestRawFileManNodes)
        .invoke(new YSA481Entity.RawFileManNodeCommand("601", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.instrument()).isEqualTo("VAL_INSTRUMENT");
    assertThat(parsed.testEntryMode()).isEqualTo("I");
    assertThat(parsed.testClericalEntryNumber()).isEqualTo(42.0);
    assertThat(parsed.testClericalEntryString()).isEqualTo("VAL_TESTCLERICALENTRYSTRING");
    assertThat(parsed.testUnitPrice()).isEqualTo(42.0);
    assertThat(parsed.testCopyrightHolder()).isEqualTo("101");
    assertThat(parsed.testCopyrightDate()).isEqualTo("3261204");
    assertThat(parsed.testType()).isEqualTo("V");
    assertThat(parsed.instrumentType()).isEqualTo("I");
    assertThat(parsed.exemptTest()).isEqualTo("Y");
    assertThat(parsed.numberOfItems()).isEqualTo(42.0);
    assertThat(parsed.numberOfTestScales()).isEqualTo(42.0);
    assertThat(parsed.operational()).isEqualTo("N");
    assertThat(parsed.licenseStatus()).isEqualTo("N");
    assertThat(parsed.exemptBy()).isEqualTo("101");
    assertThat(parsed.dayLimitForRestart()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-481", YSA481Entity::new);
    var res = testKit.method(YSA481Entity::upsertRecord)
        .invoke(new YSA481Entity.RecordEntry("601", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
