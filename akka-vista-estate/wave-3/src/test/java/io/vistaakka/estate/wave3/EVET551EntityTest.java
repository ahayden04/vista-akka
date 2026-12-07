package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EVET551EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEVET551() {
    var testKit = EventSourcedTestKit.of("va-east-551", EVET551Entity::new);

    var typed = new EVET551Entity.PrimaryRecord("1001", "va-east", "2275", "101", "3261204", "Y", "VAL_EVAULTUSERNAME", "VAL_EVAULTPASSWORD", "VAL_EMAILADDRESS", "VAL_ENTEREDBY", "Y", "Y", "3261204", "VAL_BLOCKEDBY", "VAL_REASON", "VAL_ACTIVATERESPONSE", Map.of("station", "500"));
    var r1 = testKit.method(EVET551Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EVET551Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EVET551Entity::recordRpcCall)
        .invoke(new EVET551Entity.RpcCommand("EVET_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EVET");
    assertThat(state.packageIen()).isEqualTo(551);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EVET551Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-551", EVET551Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^Y^VAL_EVAULTUSERNAME^VAL_EVAULTPASSWORD^VAL_EMAILADDRESS^VAL_ENTEREDBY^Y^Y^3261204^VAL_BLOCKEDBY");
    var r = testKit.method(EVET551Entity::ingestRawFileManNodes)
        .invoke(new EVET551Entity.RawFileManNodeCommand("2275", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.veteran()).isEqualTo("101");
    assertThat(parsed.enrollmentDate()).isEqualTo("3261204");
    assertThat(parsed.active()).isEqualTo("Y");
    assertThat(parsed.evaultUsername()).isEqualTo("VAL_EVAULTUSERNAME");
    assertThat(parsed.evaultPassword()).isEqualTo("VAL_EVAULTPASSWORD");
    assertThat(parsed.emailAddress()).isEqualTo("VAL_EMAILADDRESS");
    assertThat(parsed.enteredBy()).isEqualTo("VAL_ENTEREDBY");
    assertThat(parsed.otherSiteReg()).isEqualTo("Y");
    assertThat(parsed.blockDownload()).isEqualTo("Y");
    assertThat(parsed.blockDate()).isEqualTo("3261204");
    assertThat(parsed.blockedBy()).isEqualTo("VAL_BLOCKEDBY");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-551", EVET551Entity::new);
    var res = testKit.method(EVET551Entity::upsertRecord)
        .invoke(new EVET551Entity.RecordEntry("2275", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
