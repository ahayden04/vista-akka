package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYO398EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYO398() {
    var testKit = EventSourcedTestKit.of("va-east-398", DGYO398Entity::new);

    var typed = new DGYO398Entity.PrimaryRecord("1001", "va-east", "45.7", "VAL_NAME", "101", "VAL_ABBREVIATION", "101", Map.of("station", "500"));
    var r1 = testKit.method(DGYO398Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYO398Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYO398Entity::recordRpcCall)
        .invoke(new DGYO398Entity.RpcCommand("DGYO_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYO");
    assertThat(state.packageIen()).isEqualTo(398);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYO398Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-398", DGYO398Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^VAL_ABBREVIATION^101");
    var r = testKit.method(DGYO398Entity::ingestRawFileManNodes)
        .invoke(new DGYO398Entity.RawFileManNodeCommand("45.7", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.specialty()).isEqualTo("101");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.service()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-398", DGYO398Entity::new);
    var res = testKit.method(DGYO398Entity::upsertRecord)
        .invoke(new DGYO398Entity.RecordEntry("45.7", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
