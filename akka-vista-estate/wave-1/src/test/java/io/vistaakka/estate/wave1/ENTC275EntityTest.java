package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENTC275EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENTC275() {
    var testKit = EventSourcedTestKit.of("va-east-275", ENTC275Entity::new);

    var typed = new ENTC275Entity.PrimaryRecord("1001", "va-east", "440", "VAL_NAME", "VAL_ORDERINGADDRESS1", "VAL_ORDERINGADDRESS2", "VAL_ORDERINGADDRESS3", "VAL_ORDERINGADDRESS4", "VAL_ORDERINGCITY", "101", "VAL_ORDERINGZIPCODE", "VAL_PROCUREMENTCONTACTPERSON", "VAL_VENDORPHONENUMBER", "S", 42.0, "101", "Y", "VAL_VENDORIDNUMBER", "VAL_COUNTY", "VAL_ACCOUNTNO", "Y", Map.of("station", "500"));
    var r1 = testKit.method(ENTC275Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENTC275Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENTC275Entity::recordRpcCall)
        .invoke(new ENTC275Entity.RpcCommand("ENTC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENTC");
    assertThat(state.packageIen()).isEqualTo(275);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENTC275Entity.FILE_SCHEMAS.size()).isEqualTo(12);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-275", ENTC275Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ORDERINGADDRESS1^VAL_ORDERINGADDRESS2^VAL_ORDERINGADDRESS3^VAL_ORDERINGADDRESS4^VAL_ORDERINGCITY^101^VAL_ORDERINGZIPCODE^VAL_PROCUREMENTCONTACTPERSON^VAL_VENDORPHONENUMBER^S");
    var r = testKit.method(ENTC275Entity::ingestRawFileManNodes)
        .invoke(new ENTC275Entity.RawFileManNodeCommand("440", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.orderingAddress1()).isEqualTo("VAL_ORDERINGADDRESS1");
    assertThat(parsed.orderingAddress2()).isEqualTo("VAL_ORDERINGADDRESS2");
    assertThat(parsed.orderingAddress3()).isEqualTo("VAL_ORDERINGADDRESS3");
    assertThat(parsed.orderingAddress4()).isEqualTo("VAL_ORDERINGADDRESS4");
    assertThat(parsed.orderingCity()).isEqualTo("VAL_ORDERINGCITY");
    assertThat(parsed.orderingState()).isEqualTo("101");
    assertThat(parsed.orderingZipCode()).isEqualTo("VAL_ORDERINGZIPCODE");
    assertThat(parsed.procurementContactPerson()).isEqualTo("VAL_PROCUREMENTCONTACTPERSON");
    assertThat(parsed.vendorPhoneNumber()).isEqualTo("VAL_VENDORPHONENUMBER");
    assertThat(parsed.supplyWhseIndicator()).isEqualTo("S");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-275", ENTC275Entity::new);
    var res = testKit.method(ENTC275Entity::upsertRecord)
        .invoke(new ENTC275Entity.RecordEntry("440", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
