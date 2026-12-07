package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class OOPS523EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForOOPS523() {
    var testKit = EventSourcedTestKit.of("va-east-523", OOPS523Entity::new);

    var typed = new OOPS523Entity.PrimaryRecord("1001", "va-east", "2263.6", 42.0, "VAL_VASTATIONNAME", "VAL_VASTATIONNUMBER", "VAL_VAREGION", "VAL_VAORGANIZATION", Map.of("station", "500"));
    var r1 = testKit.method(OOPS523Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(OOPS523Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(OOPS523Entity::recordRpcCall)
        .invoke(new OOPS523Entity.RpcCommand("OOPS REMOTE GET USER OPTIONS", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("OOPS");
    assertThat(state.packageIen()).isEqualTo(523);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(OOPS523Entity.FILE_SCHEMAS.size()).isEqualTo(32);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-523", OOPS523Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_VASTATIONNAME^VAL_VASTATIONNUMBER^VAL_VAREGION^VAL_VAORGANIZATION");
    var r = testKit.method(OOPS523Entity::ingestRawFileManNodes)
        .invoke(new OOPS523Entity.RawFileManNodeCommand("2263.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.owcpChargebackCode()).isEqualTo(42.0);
    assertThat(parsed.vaStationName()).isEqualTo("VAL_VASTATIONNAME");
    assertThat(parsed.vaStationNumber()).isEqualTo("VAL_VASTATIONNUMBER");
    assertThat(parsed.vaRegion()).isEqualTo("VAL_VAREGION");
    assertThat(parsed.vaOrganization()).isEqualTo("VAL_VAORGANIZATION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-523", OOPS523Entity::new);
    var res = testKit.method(OOPS523Entity::upsertRecord)
        .invoke(new OOPS523Entity.RecordEntry("2263.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
