package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class NUPA573EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForNUPA573() {
    var testKit = EventSourcedTestKit.of("va-east-573", NUPA573Entity::new);

    var typed = new NUPA573Entity.PrimaryRecord("1001", "va-east", "1927.24", "VAL_NAME", "101", 42.0, "1", Map.of("station", "500"));
    var r1 = testKit.method(NUPA573Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(NUPA573Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(NUPA573Entity::recordRpcCall)
        .invoke(new NUPA573Entity.RpcCommand("NUPA PAST/FUTURE DATE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("NUPA");
    assertThat(state.packageIen()).isEqualTo(573);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(NUPA573Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-573", NUPA573Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^42.0^1");
    var r = testKit.method(NUPA573Entity::ingestRawFileManNodes)
        .invoke(new NUPA573Entity.RawFileManNodeCommand("1927.24", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.problem()).isEqualTo("101");
    assertThat(parsed.displayOrder()).isEqualTo(42.0);
    assertThat(parsed.active()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-573", NUPA573Entity::new);
    var res = testKit.method(NUPA573Entity::upsertRecord)
        .invoke(new NUPA573Entity.RecordEntry("1927.24", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
