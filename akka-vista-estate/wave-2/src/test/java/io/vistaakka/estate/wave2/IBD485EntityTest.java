package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBD485EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBD485() {
    var testKit = EventSourcedTestKit.of("va-east-485", IBD485Entity::new);

    var typed = new IBD485Entity.PrimaryRecord("1001", "va-east", "357.3", "VAL_SELECTIONID", "0", "101", "101", 42.0, "VAL_PLACEHOLDERTEXT", "0", "0", 42.0, "VAL_NARRATIVETOSENDTOPCE", "101", "VAL_SECONDCODE", "VAL_THIRDCODE", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(IBD485Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBD485Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBD485Entity::recordRpcCall)
        .invoke(new IBD485Entity.RpcCommand("IBD EXPAND FORMID", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBD");
    assertThat(state.packageIen()).isEqualTo(485);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBD485Entity.FILE_SCHEMAS.size()).isEqualTo(43);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-485", IBD485Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SELECTIONID^0^101^101^42.0^VAL_PLACEHOLDERTEXT^0^0^42.0");
    var r = testKit.method(IBD485Entity::ingestRawFileManNodes)
        .invoke(new IBD485Entity.RawFileManNodeCommand("357.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.selectionId()).isEqualTo("VAL_SELECTIONID");
    assertThat(parsed.placeHolderOnly()).isEqualTo("0");
    assertThat(parsed.selectionList()).isEqualTo("101");
    assertThat(parsed.selectionGroup()).isEqualTo("101");
    assertThat(parsed.printOrderWithinGroup()).isEqualTo(42.0);
    assertThat(parsed.placeHolderText()).isEqualTo("VAL_PLACEHOLDERTEXT");
    assertThat(parsed.useAsSubheader()).isEqualTo("0");
    assertThat(parsed.stopUsingSubheader()).isEqualTo("0");
    assertThat(parsed.quantity()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-485", IBD485Entity::new);
    var res = testKit.method(IBD485Entity::upsertRecord)
        .invoke(new IBD485Entity.RecordEntry("357.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
