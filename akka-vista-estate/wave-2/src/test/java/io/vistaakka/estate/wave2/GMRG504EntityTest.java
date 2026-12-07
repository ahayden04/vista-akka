package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRG504EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMRG504() {
    var testKit = EventSourcedTestKit.of("va-east-504", GMRG504Entity::new);

    var typed = new GMRG504Entity.PrimaryRecord("1001", "va-east", "124.2", "VAL_NAME", "2", "VAL_PACKAGEVAL", "101", 42.0, 42.0, 42.0, "S", "0", "0", "VAL_LEADTEXT", "VAL_TRAILTEXT", "VAL_ACTIONONENTERINGSELECTION", "VAL_ACTIONONFILING", "VAL_ACTIONONLEAVINGSELECTION", "VAL_ACTIONONPRINTINGSELECTION", Map.of("station", "500"));
    var r1 = testKit.method(GMRG504Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMRG504Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMRG504Entity::recordRpcCall)
        .invoke(new GMRG504Entity.RpcCommand("GMRG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMRG");
    assertThat(state.packageIen()).isEqualTo(504);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMRG504Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-504", GMRG504Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^2^VAL_PACKAGEVAL^101^42.0^42.0^42.0^S^0^^^0");
    var r = testKit.method(GMRG504Entity::ingestRawFileManNodes)
        .invoke(new GMRG504Entity.RawFileManNodeCommand("124.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.typeOfTerm()).isEqualTo("2");
    assertThat(parsed.packageVal()).isEqualTo("VAL_PACKAGEVAL");
    assertThat(parsed.classification()).isEqualTo("101");
    assertThat(parsed.nodeIdentification()).isEqualTo(42.0);
    assertThat(parsed.min()).isEqualTo(42.0);
    assertThat(parsed.max()).isEqualTo(42.0);
    assertThat(parsed.formatOfOutput()).isEqualTo("S");
    assertThat(parsed.askAdditionalText()).isEqualTo("0");
    assertThat(parsed.supressMinMaxMessage()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-504", GMRG504Entity::new);
    var res = testKit.method(GMRG504Entity::upsertRecord)
        .invoke(new GMRG504Entity.RecordEntry("124.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
