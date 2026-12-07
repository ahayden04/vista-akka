package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RT72EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRT72() {
    var testKit = EventSourcedTestKit.of("va-east-72", RT72Entity::new);

    var typed = new RT72Entity.PrimaryRecord("1001", "va-east", "190.3", "101", "3261204", "101", "3261204", "101", "3261204", "101", "101", "3261204", "101", "101", "y", Map.of("station", "500"));
    var r1 = testKit.method(RT72Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RT72Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RT72Entity::recordRpcCall)
        .invoke(new RT72Entity.RpcCommand("RT_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RT");
    assertThat(state.packageIen()).isEqualTo(72);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RT72Entity.FILE_SCHEMAS.size()).isEqualTo(14);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-72", RT72Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^3261204^101^3261204^101^3261204^101^101^3261204^101^^^^101^y");
    var r = testKit.method(RT72Entity::ingestRawFileManNodes)
        .invoke(new RT72Entity.RawFileManNodeCommand("190.3", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.dateTimeRecordWasRequested()).isEqualTo("3261204");
    assertThat(parsed.userThatRequestedRecord()).isEqualTo("101");
    assertThat(parsed.dateTimeRecordWasNeeded()).isEqualTo("3261204");
    assertThat(parsed.borrower()).isEqualTo("101");
    assertThat(parsed.dateTimeChargedToBorrower()).isEqualTo("3261204");
    assertThat(parsed.userThatChargedRecord()).isEqualTo("101");
    assertThat(parsed.typeOfMovement()).isEqualTo("101");
    assertThat(parsed.dateTimeOfNextMovement()).isEqualTo("3261204");
    assertThat(parsed.userResponForNextMovement()).isEqualTo("101");
    assertThat(parsed.associatedBorrower()).isEqualTo("101");
    assertThat(parsed.selectionByBarcode()).isEqualTo("y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-72", RT72Entity::new);
    var res = testKit.method(RT72Entity::upsertRecord)
        .invoke(new RT72Entity.RecordEntry("190.3", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
