package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ZZLL442EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForZZLL442() {
    var testKit = EventSourcedTestKit.of("va-east-442", ZZLL442Entity::new);

    var typed = new ZZLL442Entity.PrimaryRecord("1001", "va-east", "44", "VAL_NAME", "VAL_ABBREVIATION", "C", "101", "101", "VAL_VISITLOCATION", "101", "M", "VAL_CATEGORYOFVISIT", "0", "VAL_PHYSICALLOCATION", "10", "101", 42.0, "101", "Y", "Y", "101", Map.of("station", "500"));
    var r1 = testKit.method(ZZLL442Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ZZLL442Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ZZLL442Entity::recordRpcCall)
        .invoke(new ZZLL442Entity.RpcCommand("ZZLL_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ZZLL");
    assertThat(state.packageIen()).isEqualTo(442);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ZZLL442Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-442", ZZLL442Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^C^101^101^VAL_VISITLOCATION^101^M^VAL_CATEGORYOFVISIT^0^VAL_PHYSICALLOCATION^10^101^42.0^101^Y^Y^101");
    var r = testKit.method(ZZLL442Entity::ingestRawFileManNodes)
        .invoke(new ZZLL442Entity.RawFileManNodeCommand("44", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.type()).isEqualTo("C");
    assertThat(parsed.institution()).isEqualTo("101");
    assertThat(parsed.module()).isEqualTo("101");
    assertThat(parsed.visitLocation()).isEqualTo("VAL_VISITLOCATION");
    assertThat(parsed.stopCodeNumber()).isEqualTo("101");
    assertThat(parsed.service()).isEqualTo("M");
    assertThat(parsed.categoryOfVisit()).isEqualTo("VAL_CATEGORYOFVISIT");
    assertThat(parsed.dispositionAction()).isEqualTo("0");
    assertThat(parsed.physicalLocation()).isEqualTo("VAL_PHYSICALLOCATION");
    assertThat(parsed.specialAmisStop()).isEqualTo("10");
    assertThat(parsed.defaultProvider()).isEqualTo("101");
    assertThat(parsed.copies()).isEqualTo(42.0);
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.collateralVisitsYOrN()).isEqualTo("Y");
    assertThat(parsed.nonCountClinicYOrN()).isEqualTo("Y");
    assertThat(parsed.creditStopCode()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-442", ZZLL442Entity::new);
    var res = testKit.method(ZZLL442Entity::upsertRecord)
        .invoke(new ZZLL442Entity.RecordEntry("44", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
