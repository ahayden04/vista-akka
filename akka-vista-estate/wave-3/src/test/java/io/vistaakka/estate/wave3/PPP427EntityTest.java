package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PPP427EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPPP427() {
    var testKit = EventSourcedTestKit.of("va-east-427", PPP427Entity::new);

    var typed = new PPP427Entity.PrimaryRecord("1001", "va-east", "394.61", 42.0, "101", "101", "1", "101", 42.0, 42.0, "VAL_PATIENTSNAME", "VAL_PATIENTSSSN", "3261204", "VAL_PATIENTID", "3261204", "VAL_REQUESTOR", "VAL_REQUESTINGSITE", "VAL_REQUESTINGADDRESS", "0", "101", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(PPP427Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PPP427Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PPP427Entity::recordRpcCall)
        .invoke(new PPP427Entity.RpcCommand("PPP_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PPP");
    assertThat(state.packageIen()).isEqualTo(427);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PPP427Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-427", PPP427Entity::new);
    Map<String, String> rawNodes = Map.of("0", "42.0^101^101^1^101^42.0^42.0");
    var r = testKit.method(PPP427Entity::ingestRawFileManNodes)
        .invoke(new PPP427Entity.RawFileManNodeCommand("394.61", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.transactionNumber()).isEqualTo(42.0);
    assertThat(parsed.currentStatus()).isEqualTo("101");
    assertThat(parsed.patientPtr()).isEqualTo("101");
    assertThat(parsed.sensitivePatient()).isEqualTo("1");
    assertThat(parsed.releaseStatus()).isEqualTo("101");
    assertThat(parsed.remoteTransactionNumber()).isEqualTo(42.0);
    assertThat(parsed.remoteVersionNumber()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-427", PPP427Entity::new);
    var res = testKit.method(PPP427Entity::upsertRecord)
        .invoke(new PPP427Entity.RecordEntry("394.61", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
