package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RTYD468EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRTYD468() {
    var testKit = EventSourcedTestKit.of("va-east-468", RTYD468Entity::new);

    var typed = new RTYD468Entity.PrimaryRecord("1001", "va-east", "194.2", "VAL_PULLLIST", "3261204", "101", "101", "101", "c", "3261204", "101", "101", "1", "A", "101", "3261204", "3261204", "101", "101", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(RTYD468Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RTYD468Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RTYD468Entity::recordRpcCall)
        .invoke(new RTYD468Entity.RpcCommand("RTYD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RTYD");
    assertThat(state.packageIen()).isEqualTo(468);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RTYD468Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-468", RTYD468Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_PULLLIST^3261204^101^101^101^c^3261204^101^101^1^A^101^3261204^3261204^101^101");
    var r = testKit.method(RTYD468Entity::ingestRawFileManNodes)
        .invoke(new RTYD468Entity.RawFileManNodeCommand("194.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.pullList()).isEqualTo("VAL_PULLLIST");
    assertThat(parsed.dateRecordsNeeded()).isEqualTo("3261204");
    assertThat(parsed.userEnteringRequest()).isEqualTo("101");
    assertThat(parsed.recordTypeRestriction()).isEqualTo("101");
    assertThat(parsed.borrower()).isEqualTo("101");
    assertThat(parsed.pullListStatus()).isEqualTo("c");
    assertThat(parsed.dateTimeCurrentStatus()).isEqualTo("3261204");
    assertThat(parsed.userResponsibleForStatus()).isEqualTo("101");
    assertThat(parsed.cancelReason()).isEqualTo("101");
    assertThat(parsed.typeOfList()).isEqualTo("1");
    assertThat(parsed.volumesRequested()).isEqualTo("A");
    assertThat(parsed.institutionOfBorrower()).isEqualTo("101");
    assertThat(parsed.dateTimePullListPrinted()).isEqualTo("3261204");
    assertThat(parsed.dateTimeLastUpdated()).isEqualTo("3261204");
    assertThat(parsed.application()).isEqualTo("101");
    assertThat(parsed.holdingArea()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-468", RTYD468Entity::new);
    var res = testKit.method(RTYD468Entity::upsertRecord)
        .invoke(new RTYD468Entity.RecordEntry("194.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
