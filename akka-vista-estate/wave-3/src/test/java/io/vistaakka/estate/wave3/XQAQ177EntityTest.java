package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class XQAQ177EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForXQAQ177() {
    var testKit = EventSourcedTestKit.of("va-east-177", XQAQ177Entity::new);

    var typed = new XQAQ177Entity.PrimaryRecord("1001", "va-east", "740", "101", "VAL_EWSMAILGROUPSERVER", "VAL_EWSDOMAIN", "VAL_NQADBMAILGROUPSERVER", "VAL_NQADBDOMAIN", "101", "101", "1", 42.0, "VAL_VERSIONQAQ", 42.0, 42.0, "0", "0", "VAL_DEFAULTOSDEVICE", 42.0, "1", "1", Map.of("station", "500"));
    var r1 = testKit.method(XQAQ177Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(XQAQ177Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(XQAQ177Entity::recordRpcCall)
        .invoke(new XQAQ177Entity.RpcCommand("XQAQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("XQAQ");
    assertThat(state.packageIen()).isEqualTo(177);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(XQAQ177Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-177", XQAQ177Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_EWSMAILGROUPSERVER^VAL_EWSDOMAIN^VAL_NQADBMAILGROUPSERVER^VAL_NQADBDOMAIN^101^101^1");
    var r = testKit.method(XQAQ177Entity::ingestRawFileManNodes)
        .invoke(new XQAQ177Entity.RawFileManNodeCommand("740", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.ewsMailGroupServer()).isEqualTo("VAL_EWSMAILGROUPSERVER");
    assertThat(parsed.ewsDomain()).isEqualTo("VAL_EWSDOMAIN");
    assertThat(parsed.nqadbMailGroupServer()).isEqualTo("VAL_NQADBMAILGROUPSERVER");
    assertThat(parsed.nqadbDomain()).isEqualTo("VAL_NQADBDOMAIN");
    assertThat(parsed.ewsLocalMailGroup()).isEqualTo("101");
    assertThat(parsed.mailGroupIrm()).isEqualTo("101");
    assertThat(parsed.irmMailGroupSwitch()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-177", XQAQ177Entity::new);
    var res = testKit.method(XQAQ177Entity::upsertRecord)
        .invoke(new XQAQ177Entity.RecordEntry("740", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
