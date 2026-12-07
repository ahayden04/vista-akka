package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ONC1286EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForONC1286() {
    var testKit = EventSourcedTestKit.of("va-east-286", ONC1286Entity::new);

    var typed = new ONC1286Entity.PrimaryRecord("1001", "va-east", "164", "VAL_NAME", "VAL_CODE", "101", "101", "101", "1", "1", "101", "101", "101", "Y", "1", "101", 42.0, "101", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(ONC1286Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ONC1286Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ONC1286Entity::recordRpcCall)
        .invoke(new ONC1286Entity.RpcCommand("ONC1_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ONC1");
    assertThat(state.packageIen()).isEqualTo(286);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ONC1286Entity.FILE_SCHEMAS.size()).isEqualTo(9);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-286", ONC1286Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_CODE^101^101^101^^1^1^^^101^101^101^Y^1^101");
    var r = testKit.method(ONC1286Entity::ingestRawFileManNodes)
        .invoke(new ONC1286Entity.RawFileManNodeCommand("164", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.extensionCoding()).isEqualTo("101");
    assertThat(parsed.lymphNodeEncoding()).isEqualTo("101");
    assertThat(parsed.surgeryCoding()).isEqualTo("101");
    assertThat(parsed.pairedOrgan()).isEqualTo("1");
    assertThat(parsed.sex()).isEqualTo("1");
    assertThat(parsed.tNCodes()).isEqualTo("101");
    assertThat(parsed.ajccStagingGroup()).isEqualTo("101");
    assertThat(parsed.defaultPrimarySiteGroup()).isEqualTo("101");
    assertThat(parsed.tnmCodingApplicable()).isEqualTo("Y");
    assertThat(parsed.mmSkin()).isEqualTo("1");
    assertThat(parsed.surgeryCodeGroup5thEd()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-286", ONC1286Entity::new);
    var res = testKit.method(ONC1286Entity::upsertRecord)
        .invoke(new ONC1286Entity.RecordEntry("164", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
