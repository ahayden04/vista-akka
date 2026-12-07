package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBY6385EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBY6385() {
    var testKit = EventSourcedTestKit.of("va-east-385", IBY6385Entity::new);

    var typed = new IBY6385Entity.PrimaryRecord("1001", "va-east", "357", "VAL_NAME", "0", "VAL_BRIEFDESCRIPTION", "0", "0", "0", "0", 42.0, 42.0, 42.0, "0", 42.0, "1", "p", "1", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(IBY6385Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBY6385Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBY6385Entity::recordRpcCall)
        .invoke(new IBY6385Entity.RpcCommand("IBY6_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBY6");
    assertThat(state.packageIen()).isEqualTo(385);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBY6385Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-385", IBY6385Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^0^VAL_BRIEFDESCRIPTION^0^0^0^0^^42.0^42.0^42.0^0^42.0^1^p^1^42.0");
    var r = testKit.method(IBY6385Entity::ingestRawFileManNodes)
        .invoke(new IBY6385Entity.RawFileManNodeCommand("357", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.simplexDuplex()).isEqualTo("0");
    assertThat(parsed.briefDescription()).isEqualTo("VAL_BRIEFDESCRIPTION");
    assertThat(parsed.typeOfUse()).isEqualTo("0");
    assertThat(parsed.compiled()).isEqualTo("0");
    assertThat(parsed.useIcr()).isEqualTo("0");
    assertThat(parsed.toolkit()).isEqualTo("0");
    assertThat(parsed.rightMargin()).isEqualTo(42.0);
    assertThat(parsed.pageLength()).isEqualTo(42.0);
    assertThat(parsed.numberOfPages()).isEqualTo(42.0);
    assertThat(parsed.scannedManualDataEntry()).isEqualTo("0");
    assertThat(parsed.formTypeId()).isEqualTo(42.0);
    assertThat(parsed.paperSize()).isEqualTo("1");
    assertThat(parsed.orientation()).isEqualTo("p");
    assertThat(parsed.textSize()).isEqualTo("1");
    assertThat(parsed.version()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-385", IBY6385Entity::new);
    var res = testKit.method(IBY6385Entity::upsertRecord)
        .invoke(new IBY6385Entity.RecordEntry("357", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
