package io.vistaakka.application;

import akka.javasdk.testkit.EventSourcedTestKit;
import io.vistaakka.domain.ClinicalModels.AllergyRecord;
import io.vistaakka.domain.ClinicalModels.SiteIdentity;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import io.vistaakka.domain.PatientChartEvent;
import java.util.List;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class PatientChartEntityInvariantTest {

  @Test
  void ingestionMustBeIdempotentAndPreserveFacilityProvenance() {
    var testKit = EventSourcedTestKit.of("1000000101V420101", PatientChartEntity::new);

    var identity =
        new SiteIdentity(
            "va-west",
            "501",
            "VA PALO ALTO HEALTH CARE SYSTEM",
            "201",
            "VETERAN,ELENA M",
            "F",
            "2780412",
            "666110101",
            "1000000101V420101",
            "PALO ALTO",
            "CA");
    var allergy =
        new AllergyRecord(
            "va-west",
            "501",
            "3001",
            "201",
            "PENICILLIN",
            "DRUG",
            "SEVERE",
            "ANAPHYLAXIS",
            "3200310");
    var batch =
        new PatientChartEntity.BatchIngestCommand(
            identity, List.of(allergy), List.of(), List.of(), List.of(), List.of(), List.of());

    var first = testKit.method(PatientChartEntity::ingestSiteBatch).invoke(batch);
    assertThat(first.isReply()).isTrue();
    assertThat(first.getAllEvents()).hasSize(2);

    // Invariant: re-ingesting identical site payload must never duplicate allergies or site links
    var second = testKit.method(PatientChartEntity::ingestSiteBatch).invoke(batch);
    assertThat(second.isReply()).isTrue();
    UnifiedChart state = testKit.getState();
    assertThat(state.siteIdentities())
        .extracting(SiteIdentity::siteKey)
        .containsExactly("va-west:201");
    assertThat(state.allergies()).hasSize(1);
    assertThat(state.allergies().get(0).site()).isEqualTo("va-west");
    assertThat(state.allergies().get(0).station()).isEqualTo("501");
    assertThat(state.allergies().get(0).ien()).isEqualTo("3001");
  }

  @Test
  void nativeClinicalWriteMustPersistWithoutMumpsAndEmitAuditEvent() {
    var testKit = EventSourcedTestKit.of("1000000101V420101", PatientChartEntity::new);

    var newAllergy =
        new AllergyRecord(
            "va-east",
            "500",
            "9001",
            "101",
            "CEPHALEXIN",
            "DRUG",
            "MODERATE",
            "URTICARIA",
            "3261204");
    var result = testKit.method(PatientChartEntity::recordAllergy).invoke(newAllergy);
    assertThat(result.isReply()).isTrue();
    assertThat(result.getNextEventOfType(PatientChartEvent.AllergyRecorded.class).allergy().reactant())
        .isEqualTo("CEPHALEXIN");
    assertThat(testKit.getState().allergies())
        .extracting(AllergyRecord::reactant)
        .containsExactly("CEPHALEXIN");
  }
}
