package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVBZ175EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVBZ175() {
    var testKit = EventSourcedTestKit.of("va-east-175", DVBZ175Entity::new);

    var typed = new DVBZ175Entity.PrimaryRecord("1001", "va-east", "395", 42.0, "VAL_INSTITUTIONSTATIONNUMBER", "1", "1", "y", "3261204", "3261204", 42.0, "1", "1", "1", 42.0, 42.0, "1", 42.0, "1", "DMS.BDNE", "VAL_IDCUUSERNAMEPASSWORD", Map.of("station", "500"));
    var r1 = testKit.method(DVBZ175Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVBZ175Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVBZ175Entity::recordRpcCall)
        .invoke(new DVBZ175Entity.RpcCommand("DVBZ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVBZ");
    assertThat(state.packageIen()).isEqualTo(175);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVBZ175Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-175", DVBZ175Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_INSTITUTIONSTATIONNUMBER^1^1^y");
    var r = testKit.method(DVBZ175Entity::ingestRawFileManNodes)
        .invoke(new DVBZ175Entity.RawFileManNodeCommand("395", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.one()).isEqualTo(42.0);
    assertThat(parsed.institutionStationNumber()).isEqualTo("VAL_INSTITUTIONSTATIONNUMBER");
    assertThat(parsed.useHighIntensity()).isEqualTo("1");
    assertThat(parsed.hinqMailMessages()).isEqualTo("1");
    assertThat(parsed.useHinqScreens()).isEqualTo("y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-175", DVBZ175Entity::new);
    var res = testKit.method(DVBZ175Entity::upsertRecord)
        .invoke(new DVBZ175Entity.RecordEntry("395", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
