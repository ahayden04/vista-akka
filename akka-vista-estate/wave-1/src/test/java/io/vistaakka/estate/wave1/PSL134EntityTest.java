package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSL134EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSL134() {
    var testKit = EventSourcedTestKit.of("va-east-134", PSL134Entity::new);

    var typed = new PSL134Entity.PrimaryRecord("1001", "va-east", "59", "VAL_NAME", "VAL_MAILINGFRANKSTREETADDRESS", 42.0, "VAL_PHONENUMBER", "VAL_MAILINGFRANKZIP4CODE", "VAL_SITENUMBER", "VAL_MAILINGFRANKCITY", "101", 42.0, "VAL_MAILINGCOMMENTS", "1", "1", "1", "1", "1", "1", "0", "1", Map.of("station", "500"));
    var r1 = testKit.method(PSL134Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSL134Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSL134Entity::recordRpcCall)
        .invoke(new PSL134Entity.RpcCommand("PSL_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSL");
    assertThat(state.packageIen()).isEqualTo(134);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSL134Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-134", PSL134Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_MAILINGFRANKSTREETADDRESS^42.0^VAL_PHONENUMBER^VAL_MAILINGFRANKZIP4CODE^VAL_SITENUMBER^VAL_MAILINGFRANKCITY^101^42.0");
    var r = testKit.method(PSL134Entity::ingestRawFileManNodes)
        .invoke(new PSL134Entity.RawFileManNodeCommand("59", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.mailingFrankStreetAddress()).isEqualTo("VAL_MAILINGFRANKSTREETADDRESS");
    assertThat(parsed.areaCode()).isEqualTo(42.0);
    assertThat(parsed.phoneNumber()).isEqualTo("VAL_PHONENUMBER");
    assertThat(parsed.mailingFrankZip4Code()).isEqualTo("VAL_MAILINGFRANKZIP4CODE");
    assertThat(parsed.siteNumber()).isEqualTo("VAL_SITENUMBER");
    assertThat(parsed.mailingFrankCity()).isEqualTo("VAL_MAILINGFRANKCITY");
    assertThat(parsed.mailingFrankState()).isEqualTo("101");
    assertThat(parsed.labelProfileMonitorMax()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-134", PSL134Entity::new);
    var res = testKit.method(PSL134Entity::upsertRecord)
        .invoke(new PSL134Entity.RecordEntry("59", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
