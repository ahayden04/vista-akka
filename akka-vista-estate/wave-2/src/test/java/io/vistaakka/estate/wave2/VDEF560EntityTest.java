package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VDEF560EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVDEF560() {
    var testKit = EventSourcedTestKit.of("va-east-560", VDEF560Entity::new);

    var typed = new VDEF560Entity.PrimaryRecord("1001", "va-east", "577", "VAL_EVENTID", "101", "101", "101", "101", "101", "A", "VAL_EXTRACTIONPROGRAM", "VAL_EVENTDESCRIPTION", Map.of("station", "500"));
    var r1 = testKit.method(VDEF560Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VDEF560Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VDEF560Entity::recordRpcCall)
        .invoke(new VDEF560Entity.RpcCommand("VDEF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VDEF");
    assertThat(state.packageIen()).isEqualTo(560);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VDEF560Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-560", VDEF560Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_EVENTID^101^101^^^101^101^^101^^A^VAL_EXTRACTIONPROGRAM");
    var r = testKit.method(VDEF560Entity::ingestRawFileManNodes)
        .invoke(new VDEF560Entity.RawFileManNodeCommand("577", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.eventId()).isEqualTo("VAL_EVENTID");
    assertThat(parsed.eventType()).isEqualTo("101");
    assertThat(parsed.eventSubtype()).isEqualTo("101");
    assertThat(parsed.messageType()).isEqualTo("101");
    assertThat(parsed.vistaHl7Protocol()).isEqualTo("101");
    assertThat(parsed.custodialPackage()).isEqualTo("101");
    assertThat(parsed.apiEventActiveFlag()).isEqualTo("A");
    assertThat(parsed.extractionProgram()).isEqualTo("VAL_EXTRACTIONPROGRAM");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-560", VDEF560Entity::new);
    var res = testKit.method(VDEF560Entity::upsertRecord)
        .invoke(new VDEF560Entity.RecordEntry("577", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
