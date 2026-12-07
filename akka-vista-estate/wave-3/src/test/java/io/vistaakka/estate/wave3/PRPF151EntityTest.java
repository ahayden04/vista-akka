package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRPF151EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRPF151() {
    var testKit = EventSourcedTestKit.of("va-east-151", PRPF151Entity::new);

    var typed = new PRPF151Entity.PrimaryRecord("1001", "va-east", "470.1", "VAL_TRANSACTIONID", "101", 42.0, 42.0, "3261204", "3261204", "VAL_REFERENCE", "D", "1", "P", "101", 42.0, 42.0, "101", "VAL_ELECTRONICSIGNATURE", "VAL_REMARKS", 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(PRPF151Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRPF151Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRPF151Entity::recordRpcCall)
        .invoke(new PRPF151Entity.RpcCommand("PRPF DATABASE DIAG", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRPF");
    assertThat(state.packageIen()).isEqualTo(151);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRPF151Entity.FILE_SCHEMAS.size()).isEqualTo(8);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-151", PRPF151Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_TRANSACTIONID^101^42.0^42.0^3261204^3261204^VAL_REFERENCE^D^1^P^101^42.0^42.0^101^VAL_ELECTRONICSIGNATURE^VAL_REMARKS^42.0^42.0");
    var r = testKit.method(PRPF151Entity::ingestRawFileManNodes)
        .invoke(new PRPF151Entity.RawFileManNodeCommand("470.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.transactionId()).isEqualTo("VAL_TRANSACTIONID");
    assertThat(parsed.patientName()).isEqualTo("101");
    assertThat(parsed.patientTransaction()).isEqualTo(42.0);
    assertThat(parsed.amount()).isEqualTo(42.0);
    assertThat(parsed.transactionDate()).isEqualTo("3261204");
    assertThat(parsed.dateTransactionEntered()).isEqualTo("3261204");
    assertThat(parsed.reference()).isEqualTo("VAL_REFERENCE");
    assertThat(parsed.depositWithdrawal()).isEqualTo("D");
    assertThat(parsed.cashCheckOther()).isEqualTo("1");
    assertThat(parsed.source()).isEqualTo("P");
    assertThat(parsed.form()).isEqualTo("101");
    assertThat(parsed.privateSourceAmt()).isEqualTo(42.0);
    assertThat(parsed.gratuitousAmount()).isEqualTo(42.0);
    assertThat(parsed.patientFundsClerk()).isEqualTo("101");
    assertThat(parsed.electronicSignature()).isEqualTo("VAL_ELECTRONICSIGNATURE");
    assertThat(parsed.remarks()).isEqualTo("VAL_REMARKS");
    assertThat(parsed.validationCode()).isEqualTo(42.0);
    assertThat(parsed.balanceCarriedForwardAmt()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-151", PRPF151Entity::new);
    var res = testKit.method(PRPF151Entity::upsertRecord)
        .invoke(new PRPF151Entity.RecordEntry("470.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
