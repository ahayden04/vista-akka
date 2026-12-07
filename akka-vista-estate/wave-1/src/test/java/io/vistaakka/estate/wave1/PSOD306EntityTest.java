package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOD306EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOD306() {
    var testKit = EventSourcedTestKit.of("va-east-306", PSOD306Entity::new);

    var typed = new PSOD306Entity.PrimaryRecord("1001", "va-east", "52", "VAL_RX", "101", "101", "101", "101", "101", 42.0, 42.0, 42.0, "M", "3261204", "1", "101", 42.0, 42.0, "1", "VAL_TRADENAME", "VAL_SIG", Map.of("station", "500"));
    var r1 = testKit.method(PSOD306Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOD306Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOD306Entity::recordRpcCall)
        .invoke(new PSOD306Entity.RpcCommand("PSOD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOD");
    assertThat(state.packageIen()).isEqualTo(306);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOD306Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-306", PSOD306Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_RX^101^101^101^101^101^42.0^42.0^42.0^^M^^3261204^^1^101^42.0^42.0^1");
    var r = testKit.method(PSOD306Entity::ingestRawFileManNodes)
        .invoke(new PSOD306Entity.RawFileManNodeCommand("52", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.rx()).isEqualTo("VAL_RX");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.patientStatus()).isEqualTo("101");
    assertThat(parsed.provider()).isEqualTo("101");
    assertThat(parsed.clinic()).isEqualTo("101");
    assertThat(parsed.drug()).isEqualTo("101");
    assertThat(parsed.qty()).isEqualTo(42.0);
    assertThat(parsed.daysSupply()).isEqualTo(42.0);
    assertThat(parsed.ofRefills()).isEqualTo(42.0);
    assertThat(parsed.mailWindowPark()).isEqualTo("M");
    assertThat(parsed.issueDate()).isEqualTo("3261204");
    assertThat(parsed.administeredInClinic()).isEqualTo("1");
    assertThat(parsed.enteredBy()).isEqualTo("101");
    assertThat(parsed.unitPriceOfDrug()).isEqualTo(42.0);
    assertThat(parsed.copies()).isEqualTo(42.0);
    assertThat(parsed.orderConverted()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-306", PSOD306Entity::new);
    var res = testKit.method(PSOD306Entity::upsertRecord)
        .invoke(new PSOD306Entity.RecordEntry("52", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
