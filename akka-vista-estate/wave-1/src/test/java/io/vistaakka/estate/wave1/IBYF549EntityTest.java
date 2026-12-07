package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class IBYF549EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForIBYF549() {
    var testKit = EventSourcedTestKit.of("va-east-549", IBYF549Entity::new);

    var typed = new IBYF549Entity.PrimaryRecord("1001", "va-east", "36", "VAL_NAME", "Y", "0", "0", "0", "VAL_DIFFERENTREVENUECODESTOUSE", "0", "101", "VAL_ATTENDINGPHYSICIANID", "VAL_HOSPITALPROVIDERNUMBER", "VAL_FILINGTIMEFRAME", "101", "101", "101", "VAL_PROFESSIONALPROVIDERNUMBER", "101", 42.0, "VAL_STREETADDRESSLINE1", Map.of("station", "500"));
    var r1 = testKit.method(IBYF549Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(IBYF549Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(IBYF549Entity::recordRpcCall)
        .invoke(new IBYF549Entity.RpcCommand("IBYF_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("IBYF");
    assertThat(state.packageIen()).isEqualTo(549);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(IBYF549Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-549", IBYF549Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^Y^0^^0^0^VAL_DIFFERENTREVENUECODESTOUSE^0^101^VAL_ATTENDINGPHYSICIANID^VAL_HOSPITALPROVIDERNUMBER^VAL_FILINGTIMEFRAME^101^^101^101^VAL_PROFESSIONALPROVIDERNUMBER^101^42.0");
    var r = testKit.method(IBYF549Entity::ingestRawFileManNodes)
        .invoke(new IBYF549Entity.RawFileManNodeCommand("36", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.reimburse()).isEqualTo("Y");
    assertThat(parsed.signatureRequiredOnBill()).isEqualTo("0");
    assertThat(parsed.inactive()).isEqualTo("0");
    assertThat(parsed.allowMultipleBedsections()).isEqualTo("0");
    assertThat(parsed.differentRevenueCodesToUse()).isEqualTo("VAL_DIFFERENTREVENUECODESTOUSE");
    assertThat(parsed.oneOptVisitOnBillOnly()).isEqualTo("0");
    assertThat(parsed.ambulatorySurgRevCode()).isEqualTo("101");
    assertThat(parsed.attendingPhysicianId()).isEqualTo("VAL_ATTENDINGPHYSICIANID");
    assertThat(parsed.hospitalProviderNumber()).isEqualTo("VAL_HOSPITALPROVIDERNUMBER");
    assertThat(parsed.filingTimeFrame()).isEqualTo("VAL_FILINGTIMEFRAME");
    assertThat(parsed.typeOfCoverage()).isEqualTo("101");
    assertThat(parsed.prescriptionRefillRevCode()).isEqualTo("101");
    assertThat(parsed.repointPatientsTo()).isEqualTo("101");
    assertThat(parsed.professionalProviderNumber()).isEqualTo("VAL_PROFESSIONALPROVIDERNUMBER");
    assertThat(parsed.standardFtf()).isEqualTo("101");
    assertThat(parsed.standardFtfValue()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-549", IBYF549Entity::new);
    var res = testKit.method(IBYF549Entity::upsertRecord)
        .invoke(new IBYF549Entity.RecordEntry("36", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
