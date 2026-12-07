package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ES366EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForES366() {
    var testKit = EventSourcedTestKit.of("va-east-366", ES366Entity::new);

    var typed = new ES366Entity.PrimaryRecord("1001", "va-east", "200", "VAL_NAME", "VAL_INITIAL", "VAL_ACCESSCODE", "VAL_FILEMANAGERACCESSCODE", "y", "y", "0", "0", "101", "3261204", "VAL_PROHIBITEDTIMESFORSIGNON", "VAL_TERMINATIONREASON", "101", "VAL_STREETADDRESS1", "VAL_STREETADDRESS2", "VAL_STREETADDRESS3", "VAL_CITY", "101", Map.of("station", "500"));
    var r1 = testKit.method(ES366Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ES366Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ES366Entity::recordRpcCall)
        .invoke(new ES366Entity.RpcCommand("ES_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ES");
    assertThat(state.packageIen()).isEqualTo(366);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ES366Entity.FILE_SCHEMAS.size()).isEqualTo(19);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-366", ES366Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_INITIAL^VAL_ACCESSCODE^VAL_FILEMANAGERACCESSCODE^y^y^0^0^101^^3261204^VAL_PROHIBITEDTIMESFORSIGNON^VAL_TERMINATIONREASON^^^101");
    var r = testKit.method(ES366Entity::ingestRawFileManNodes)
        .invoke(new ES366Entity.RawFileManNodeCommand("200", "2002", "va-east", rawNodes));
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
    var testKit = EventSourcedTestKit.of("va-east-neg-366", ES366Entity::new);
    var res = testKit.method(ES366Entity::upsertRecord)
        .invoke(new ES366Entity.RecordEntry("200", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
