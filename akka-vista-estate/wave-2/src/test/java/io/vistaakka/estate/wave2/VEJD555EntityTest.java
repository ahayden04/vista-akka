package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VEJD555EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVEJD555() {
    var testKit = EventSourcedTestKit.of("va-east-555", VEJD555Entity::new);

    var typed = new VEJD555Entity.PrimaryRecord("1001", "va-east", "19617", "101", "101", "3261204", "101", "3261204", "101", "3261204", "101", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(VEJD555Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VEJD555Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VEJD555Entity::recordRpcCall)
        .invoke(new VEJD555Entity.RpcCommand("VEJD TPA GET KIDS STATUS", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VEJD");
    assertThat(state.packageIen()).isEqualTo(555);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VEJD555Entity.FILE_SCHEMAS.size()).isEqualTo(7);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-555", VEJD555Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101");
    var r = testKit.method(VEJD555Entity::ingestRawFileManNodes)
        .invoke(new VEJD555Entity.RawFileManNodeCommand("19617", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-555", VEJD555Entity::new);
    var res = testKit.method(VEJD555Entity::upsertRecord)
        .invoke(new VEJD555Entity.RecordEntry("19617", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
