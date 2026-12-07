package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class RMPR249EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForRMPR249() {
    var testKit = EventSourcedTestKit.of("va-east-249", RMPR249Entity::new);

    var typed = new RMPR249Entity.PrimaryRecord("1001", "va-east", "661.1", "VAL_HCPCS", "VAL_SHORTNAME", "101", "101", "1", "VAL_NPPDREPAIRCODE", "VAL_NPPDNEWCODE", "VAL_CALCULATIONFLAG", "1", 42.0, "3261204", "VAL_LASTUPDATE", "VAL_CPTMODIFIER", "1", "3261204", "1", Map.of("station", "500"));
    var r1 = testKit.method(RMPR249Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(RMPR249Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(RMPR249Entity::recordRpcCall)
        .invoke(new RMPR249Entity.RpcCommand("RMPR NPPD LIST", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("RMPR");
    assertThat(state.packageIen()).isEqualTo(249);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(RMPR249Entity.FILE_SCHEMAS.size()).isEqualTo(37);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-249", RMPR249Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_HCPCS^VAL_SHORTNAME^101^101^1^VAL_NPPDREPAIRCODE^VAL_NPPDNEWCODE^VAL_CALCULATIONFLAG^1^42.0^3261204^VAL_LASTUPDATE");
    var r = testKit.method(RMPR249Entity::ingestRawFileManNodes)
        .invoke(new RMPR249Entity.RawFileManNodeCommand("661.1", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.hcpcs()).isEqualTo("VAL_HCPCS");
    assertThat(parsed.shortName()).isEqualTo("VAL_SHORTNAME");
    assertThat(parsed.newHcpcCode()).isEqualTo("101");
    assertThat(parsed.cpt()).isEqualTo("101");
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.nppdRepairCode()).isEqualTo("VAL_NPPDREPAIRCODE");
    assertThat(parsed.nppdNewCode()).isEqualTo("VAL_NPPDNEWCODE");
    assertThat(parsed.calculationFlag()).isEqualTo("VAL_CALCULATIONFLAG");
    assertThat(parsed.inventoryFlag()).isEqualTo("1");
    assertThat(parsed.preDeterminedLabTime()).isEqualTo(42.0);
    assertThat(parsed.dateTimeLastUpdate()).isEqualTo("3261204");
    assertThat(parsed.lastUpdate()).isEqualTo("VAL_LASTUPDATE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-249", RMPR249Entity::new);
    var res = testKit.method(RMPR249Entity::upsertRecord)
        .invoke(new RMPR249Entity.RecordEntry("661.1", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
