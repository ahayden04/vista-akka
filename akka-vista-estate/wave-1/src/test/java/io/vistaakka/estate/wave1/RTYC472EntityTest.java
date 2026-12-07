package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RTYC472EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRTYC472() {
    var testKit = EventSourcedTestKit.of("va-east-472", RTYC472Entity::new);

    var typed = new RTYC472Entity.PrimaryRecord("1001", "va-east", "190", "101", "VAL_SITENUMBER", "101", "101", "101", "101", 42.0, "3261204", "101", "t", "VAL_CONTENTDESCRIPTOR", "y", 42.0, "3261204", "VAL_TEMPORARYCOMMENT", "101", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(RTYC472Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RTYC472Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RTYC472Entity::recordRpcCall)
        .invoke(new RTYC472Entity.RpcCommand("RTYC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RTYC");
    assertThat(state.packageIen()).isEqualTo(472);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RTYC472Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-472", RTYC472Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_SITENUMBER^101^101^101^101^42.0^3261204^101^^t^VAL_CONTENTDESCRIPTOR^y");
    var r = testKit.method(RTYC472Entity::ingestRawFileManNodes)
        .invoke(new RTYC472Entity.RawFileManNodeCommand("190", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.associatedEntityOrItem()).isEqualTo("101");
    assertThat(parsed.siteNumber()).isEqualTo("VAL_SITENUMBER");
    assertThat(parsed.typeOfRecord()).isEqualTo("101");
    assertThat(parsed.application()).isEqualTo("101");
    assertThat(parsed.parentRecord()).isEqualTo("101");
    assertThat(parsed.homeLocation()).isEqualTo("101");
    assertThat(parsed.volumeNumber()).isEqualTo(42.0);
    assertThat(parsed.barcodeLastPrinted()).isEqualTo("3261204");
    assertThat(parsed.patientFilePointer()).isEqualTo("101");
    assertThat(parsed.reasonNotToRetireRecord()).isEqualTo("t");
    assertThat(parsed.contentDescriptor()).isEqualTo("VAL_CONTENTDESCRIPTOR");
    assertThat(parsed.looseFilingIndicator()).isEqualTo("y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-472", RTYC472Entity::new);
    var res = testKit.method(RTYC472Entity::upsertRecord)
        .invoke(new RTYC472Entity.RecordEntry("190", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
