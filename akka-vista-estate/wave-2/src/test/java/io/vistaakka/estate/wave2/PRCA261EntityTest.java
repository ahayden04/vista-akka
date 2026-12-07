package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRCA261EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRCA261() {
    var testKit = EventSourcedTestKit.of("va-east-261", PRCA261Entity::new);

    var typed = new PRCA261Entity.PrimaryRecord("1001", "va-east", "346", "VAL_CODE", "3261204", "3261204", "3261204", "3261204", "VAL_NOTES", Map.of("station", "500"));
    var r1 = testKit.method(PRCA261Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRCA261Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRCA261Entity::recordRpcCall)
        .invoke(new PRCA261Entity.RpcCommand("RCTAS 835EFT", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRCA");
    assertThat(state.packageIen()).isEqualTo(261);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRCA261Entity.FILE_SCHEMAS.size()).isEqualTo(61);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-261", PRCA261Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CODE^3261204^3261204^3261204^3261204");
    var r = testKit.method(PRCA261Entity::ingestRawFileManNodes)
        .invoke(new PRCA261Entity.RawFileManNodeCommand("346", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.startDate()).isEqualTo("3261204");
    assertThat(parsed.stopDate()).isEqualTo("3261204");
    assertThat(parsed.modifiedDate()).isEqualTo("3261204");
    assertThat(parsed.recordChangeDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-261", PRCA261Entity::new);
    var res = testKit.method(PRCA261Entity::upsertRecord)
        .invoke(new PRCA261Entity.RecordEntry("346", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
