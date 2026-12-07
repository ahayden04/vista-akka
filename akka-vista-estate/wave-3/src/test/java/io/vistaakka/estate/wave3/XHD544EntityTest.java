package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class XHD544EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForXHD544() {
    var testKit = EventSourcedTestKit.of("va-east-544", XHD544Entity::new);

    var typed = new XHD544Entity.PrimaryRecord("1001", "va-east", "8935.91", "VAL_FULLNAME", "VAL_PLUGINID", "VAL_NAME", "101", "0", "0", "VAL_PREFERENCEPAGEID", Map.of("station", "500"));
    var r1 = testKit.method(XHD544Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(XHD544Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(XHD544Entity::recordRpcCall)
        .invoke(new XHD544Entity.RpcCommand("XHD DELETE PARAMETER CATEGORY", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("XHD");
    assertThat(state.packageIen()).isEqualTo(544);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(XHD544Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-544", XHD544Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_FULLNAME^VAL_PLUGINID^VAL_NAME^101^0^0");
    var r = testKit.method(XHD544Entity::ingestRawFileManNodes)
        .invoke(new XHD544Entity.RawFileManNodeCommand("8935.91", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.fullName()).isEqualTo("VAL_FULLNAME");
    assertThat(parsed.pluginId()).isEqualTo("VAL_PLUGINID");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.parentId()).isEqualTo("101");
    assertThat(parsed.packageRoot()).isEqualTo("0");
    assertThat(parsed.okToTransport()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-544", XHD544Entity::new);
    var res = testKit.method(XHD544Entity::upsertRecord)
        .invoke(new XHD544Entity.RecordEntry("8935.91", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
