package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DENG354EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDENG354() {
    var testKit = EventSourcedTestKit.of("va-east-354", DENG354Entity::new);

    var typed = new DENG354Entity.PrimaryRecord("1001", "va-east", "224", "3261204", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, "VAL_STATIONDIVISION", "C", "101", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(DENG354Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DENG354Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DENG354Entity::recordRpcCall)
        .invoke(new DENG354Entity.RpcCommand("DENG_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DENG");
    assertThat(state.packageIen()).isEqualTo(354);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DENG354Entity.FILE_SCHEMAS.size()).isEqualTo(3);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-354", DENG354Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^42.0^42.0^42.0^42.0^42.0^42.0^42.0^42.0^VAL_STATIONDIVISION^C");
    var r = testKit.method(DENG354Entity::ingestRawFileManNodes)
        .invoke(new DENG354Entity.RawFileManNodeCommand("224", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.staffDentistDays()).isEqualTo(42.0);
    assertThat(parsed.residentDays()).isEqualTo(42.0);
    assertThat(parsed.hygienistDays()).isEqualTo(42.0);
    assertThat(parsed.efdasDays()).isEqualTo(42.0);
    assertThat(parsed.dentalAssistDays()).isEqualTo(42.0);
    assertThat(parsed.dentalTechDays()).isEqualTo(42.0);
    assertThat(parsed.clericalDays()).isEqualTo(42.0);
    assertThat(parsed.consultAttendVisits()).isEqualTo(42.0);
    assertThat(parsed.stationDivision()).isEqualTo("VAL_STATIONDIVISION");
    assertThat(parsed.changeDelete()).isEqualTo("C");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-354", DENG354Entity::new);
    var res = testKit.method(DENG354Entity::upsertRecord)
        .invoke(new DENG354Entity.RecordEntry("224", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
