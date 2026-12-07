package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ZRS2203EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForZRS2203() {
    var testKit = EventSourcedTestKit.of("va-east-203", ZRS2203Entity::new);

    var typed = new ZRS2203Entity.PrimaryRecord("1001", "va-east", "423", "VAL_ID", "VAL_STATIONNUMBER", "VAL_EDITTEMPLATE", "VAL_TRANSACTIONTYPE", "VAL_TRANSACTIONDATE", "VAL_REFERENCENUMBER", "VAL_APPROVEDBY", "101", "VAL_DELIVERYMONTH92160", "LOG", "VAL_DELIVERYDATE920", "VAL_RECEIVINGSTATION", "VAL_CONTROLPOINTNOTALLOWED", "VAL_DOCUMENTNUMBER", "VAL_APPROPRIATIONCODE1", "VAL_ACCOUNTCODE", "VAL_FROMSECTION", "VAL_TOSECTION", Map.of("station", "500"));
    var r1 = testKit.method(ZRS2203Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ZRS2203Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ZRS2203Entity::recordRpcCall)
        .invoke(new ZRS2203Entity.RpcCommand("ZRS2_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ZRS2");
    assertThat(state.packageIen()).isEqualTo(203);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ZRS2203Entity.FILE_SCHEMAS.size()).isEqualTo(2);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-203", ZRS2203Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_ID^VAL_STATIONNUMBER^VAL_EDITTEMPLATE^VAL_TRANSACTIONTYPE^VAL_TRANSACTIONDATE^VAL_REFERENCENUMBER^VAL_APPROVEDBY^101^VAL_DELIVERYMONTH92160^LOG^VAL_DELIVERYDATE920^VAL_RECEIVINGSTATION^VAL_CONTROLPOINTNOTALLOWED^VAL_DOCUMENTNUMBER^VAL_APPROPRIATIONCODE1^VAL_ACCOUNTCODE^VAL_FROMSECTION^VAL_TOSECTION");
    var r = testKit.method(ZRS2203Entity::ingestRawFileManNodes)
        .invoke(new ZRS2203Entity.RawFileManNodeCommand("423", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.id()).isEqualTo("VAL_ID");
    assertThat(parsed.stationNumber()).isEqualTo("VAL_STATIONNUMBER");
    assertThat(parsed.editTemplate()).isEqualTo("VAL_EDITTEMPLATE");
    assertThat(parsed.transactionType()).isEqualTo("VAL_TRANSACTIONTYPE");
    assertThat(parsed.transactionDate()).isEqualTo("VAL_TRANSACTIONDATE");
    assertThat(parsed.referenceNumber()).isEqualTo("VAL_REFERENCENUMBER");
    assertThat(parsed.approvedBy()).isEqualTo("VAL_APPROVEDBY");
    assertThat(parsed.completedBy()).isEqualTo("101");
    assertThat(parsed.deliveryMonth92160()).isEqualTo("VAL_DELIVERYMONTH92160");
    assertThat(parsed.systemIdentifier()).isEqualTo("LOG");
    assertThat(parsed.deliveryDate920()).isEqualTo("VAL_DELIVERYDATE920");
    assertThat(parsed.receivingStation()).isEqualTo("VAL_RECEIVINGSTATION");
    assertThat(parsed.controlPointNotAllowed()).isEqualTo("VAL_CONTROLPOINTNOTALLOWED");
    assertThat(parsed.documentNumber()).isEqualTo("VAL_DOCUMENTNUMBER");
    assertThat(parsed.appropriationCode1()).isEqualTo("VAL_APPROPRIATIONCODE1");
    assertThat(parsed.accountCode()).isEqualTo("VAL_ACCOUNTCODE");
    assertThat(parsed.fromSection()).isEqualTo("VAL_FROMSECTION");
    assertThat(parsed.toSection()).isEqualTo("VAL_TOSECTION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-203", ZRS2203Entity::new);
    var res = testKit.method(ZRS2203Entity::upsertRecord)
        .invoke(new ZRS2203Entity.RecordEntry("423", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
