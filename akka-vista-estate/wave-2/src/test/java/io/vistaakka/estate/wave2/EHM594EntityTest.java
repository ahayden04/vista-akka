package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EHM594EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEHM594() {
    var testKit = EventSourcedTestKit.of("va-east-594", EHM594Entity::new);

    var typed = new EHM594Entity.PrimaryRecord("1001", "va-east", "1609.1", "IFC", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(EHM594Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EHM594Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EHM594Entity::recordRpcCall)
        .invoke(new EHM594Entity.RpcCommand("EHMP DELETE ITEM", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EHM");
    assertThat(state.packageIen()).isEqualTo(594);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EHM594Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-594", EHM594Entity::new);
    Map<String, String> rawNodes = Map.of("0", "IFC^42.0");
    var r = testKit.method(EHM594Entity::ingestRawFileManNodes)
        .invoke(new EHM594Entity.RawFileManNodeCommand("1609.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.type()).isEqualTo("IFC");
    assertThat(parsed.retention()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-594", EHM594Entity::new);
    var res = testKit.method(EHM594Entity::upsertRecord)
        .invoke(new EHM594Entity.RecordEntry("1609.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
