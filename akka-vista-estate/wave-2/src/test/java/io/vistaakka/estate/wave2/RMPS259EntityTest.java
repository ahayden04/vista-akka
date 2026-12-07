package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RMPS259EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRMPS259() {
    var testKit = EventSourcedTestKit.of("va-east-259", RMPS259Entity::new);

    var typed = new RMPS259Entity.PrimaryRecord("1001", "va-east", "664", "3261204", "101", "VAL_OBLIGATIONNUMBER", "101", "3261204", "101", "VAL_REFERENCE", "3261204", "101", 42.0, 42.0, "101", "VAL_PICKUPDELIVERYREMARKS", "101", "101", "101", "101", "VAL_CANCELLATIONREMARKS", Map.of("station", "500"));
    var r1 = testKit.method(RMPS259Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RMPS259Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RMPS259Entity::recordRpcCall)
        .invoke(new RMPS259Entity.RpcCommand("RMPS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RMPS");
    assertThat(state.packageIen()).isEqualTo(259);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RMPS259Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-259", RMPS259Entity::new);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^VAL_OBLIGATIONNUMBER^101^3261204^101^VAL_REFERENCE^3261204^101^42.0^42.0^101^VAL_PICKUPDELIVERYREMARKS^101^101^101^101");
    var r = testKit.method(RMPS259Entity::ingestRawFileManNodes)
        .invoke(new RMPS259Entity.RawFileManNodeCommand("664", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.patient()).isEqualTo("101");
    assertThat(parsed.obligationNumber()).isEqualTo("VAL_OBLIGATIONNUMBER");
    assertThat(parsed.vendor()).isEqualTo("101");
    assertThat(parsed.cancellationDate()).isEqualTo("3261204");
    assertThat(parsed.cP()).isEqualTo("101");
    assertThat(parsed.reference()).isEqualTo("VAL_REFERENCE");
    assertThat(parsed.closeOutDate()).isEqualTo("3261204");
    assertThat(parsed.initiator()).isEqualTo("101");
    assertThat(parsed.estShippingCharge()).isEqualTo(42.0);
    assertThat(parsed.actShippingCharge()).isEqualTo(42.0);
    assertThat(parsed.shippingEntry()).isEqualTo("101");
    assertThat(parsed.pickupDeliveryRemarks()).isEqualTo("VAL_PICKUPDELIVERYREMARKS");
    assertThat(parsed.stationName()).isEqualTo("101");
    assertThat(parsed.workOrderNumber()).isEqualTo("101");
    assertThat(parsed.labTechnician()).isEqualTo("101");
    assertThat(parsed.f24_25293()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-259", RMPS259Entity::new);
    var res = testKit.method(RMPS259Entity::upsertRecord)
        .invoke(new RMPS259Entity.RecordEntry("664", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
