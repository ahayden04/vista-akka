package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class QAR1297EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForQAR1297() {
    var testKit = EventSourcedTestKit.of("va-east-297", QAR1297Entity::new);

    var typed = new QAR1297Entity.PrimaryRecord("1001", "va-east", "200", "VAL_NAME", "VAL_INITIAL", "VAL_ACCESSCODE", "VAL_FILEMANAGERACCESSCODE", "y", "y", "0", "0", "101", "3261204", "VAL_PROHIBITEDTIMESFORSIGNON", "VAL_TERMINATIONREASON", "101", "VAL_STREETADDRESS1", "VAL_STREETADDRESS2", "VAL_STREETADDRESS3", "VAL_CITY", "101", Map.of("station", "500"));
    var r1 = testKit.method(QAR1297Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(QAR1297Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(QAR1297Entity::recordRpcCall)
        .invoke(new QAR1297Entity.RpcCommand("QAR1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("QAR1");
    assertThat(state.packageIen()).isEqualTo(297);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(QAR1297Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-297", QAR1297Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_INITIAL^VAL_ACCESSCODE^VAL_FILEMANAGERACCESSCODE^y^y^0^0^101^^3261204^VAL_PROHIBITEDTIMESFORSIGNON^VAL_TERMINATIONREASON^^^101");
    var r = testKit.method(QAR1297Entity::ingestRawFileManNodes)
        .invoke(new QAR1297Entity.RawFileManNodeCommand("200", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.initial()).isEqualTo("VAL_INITIAL");
    assertThat(parsed.accessCode()).isEqualTo("VAL_ACCESSCODE");
    assertThat(parsed.fileManagerAccessCode()).isEqualTo("VAL_FILEMANAGERACCESSCODE");
    assertThat(parsed.deleteAllMailAccess()).isEqualTo("y");
    assertThat(parsed.deleteKeysAtTermination()).isEqualTo("y");
    assertThat(parsed.disuser()).isEqualTo("0");
    assertThat(parsed.verifyCodeNeverExpires()).isEqualTo("0");
    assertThat(parsed.title()).isEqualTo("101");
    assertThat(parsed.terminationDate()).isEqualTo("3261204");
    assertThat(parsed.prohibitedTimesForSignOn()).isEqualTo("VAL_PROHIBITEDTIMESFORSIGNON");
    assertThat(parsed.terminationReason()).isEqualTo("VAL_TERMINATIONREASON");
    assertThat(parsed.personFilePointer()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-297", QAR1297Entity::new);
    var res = testKit.method(QAR1297Entity::upsertRecord)
        .invoke(new QAR1297Entity.RecordEntry("200", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
