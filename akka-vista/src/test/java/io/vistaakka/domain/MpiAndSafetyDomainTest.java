package io.vistaakka.domain;

import static org.assertj.core.api.Assertions.assertThat;

import io.vistaakka.domain.ClinicalModels.AllergyRecord;
import io.vistaakka.domain.ClinicalModels.MedicationRecord;
import io.vistaakka.domain.ClinicalModels.SiteIdentity;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import org.junit.jupiter.api.Test;

class MpiAndSafetyDomainTest {

  private final FormularySafetyProvider safety = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  @Test
  void detectsCrossSitePenicillinAnaphylaxisOnAmoxicillinOrder() {
    var chart = UnifiedChart.empty("1000000101V420101")
        .linkIdentity(new SiteIdentity("va-east", "500", "VA BOSTON", "101", "VETERAN,ELENA M", "F", "2650314", "666110101", "1000000101V420101", "BOSTON", "MA"))
        .linkIdentity(new SiteIdentity("va-west", "501", "VA PALO ALTO", "201", "VETERAN,ELENA M", "F", "2650314", "666110101", "1000000101V420101", "PALO ALTO", "CA"))
        .upsertAllergy(new AllergyRecord("va-west", "501", "3001", "201", "PENICILLIN", "D", "SEVERE", "ANAPHYLAXIS AND URTICARIA", "3240612.1400"));

    var eval = safety.evaluateOrder(chart, "AMOXICILLIN 500MG CAP TID");
    assertThat(eval.safeToProceed()).isFalse();
    assertThat(eval.alerts()).hasSize(1);
    assertThat(eval.alerts().get(0).severity()).isEqualTo("CRITICAL_BLOCK");
    assertThat(eval.alerts().get(0).filemanCitation()).contains("va-west Station 501 ^GMR(120.8,3001)");
  }

  @Test
  void detectsCrossSiteWarfarinAndIbuprofenMajorBleedingInteraction() {
    var chart = UnifiedChart.empty("1000000202V880202")
        .upsertMedication(new MedicationRecord("va-west", "501", "6002", "202", "5012002", "WARFARIN SODIUM 5MG TAB", "855332", "DAILY", "0"))
        .upsertMedication(new MedicationRecord("va-south", "502", "7002", "302", "5023002", "IBUPROFEN 800MG TAB", "197807", "Q8H", "0"));

    var audit = safety.auditActiveMedications(chart);
    assertThat(audit.safeToProceed()).isFalse();
    assertThat(audit.alerts()).anyMatch(a -> "DRUG_DRUG".equals(a.category()) && "CRITICAL_BLOCK".equals(a.severity()));
  }

  @Test
  void scoresFuzzyDuplicatesAcrossNicknamesHyphensAndSsnTransposition() {
    var robert = UnifiedChart.empty("1000000404V550404")
        .linkIdentity(new SiteIdentity("va-east", "500", "VA BOSTON", "104", "SMITH,ROBERT J", "M", "2580415", "666440404", "1000000404V550404", "BOSTON", "MA"));
    var bob = UnifiedChart.empty("va-south-dfn-304")
        .linkIdentity(new SiteIdentity("va-south", "502", "VA CENTRAL TEXAS", "304", "SMITH,BOB JAMES", "M", "2580415", "666440404", "", "ROUND ROCK", "TX"));

    var score1 = MpiMatchEngine.score(robert, bob);
    assertThat(score1.score()).isGreaterThanOrEqualTo(0.90);
    assertThat(score1.confidence()).isEqualTo("HIGH");

    var david = UnifiedChart.empty("1000000606V310606")
        .linkIdentity(new SiteIdentity("va-east", "500", "VA BOSTON", "106", "CHEN,DAVID K", "M", "2760603", "666660606", "1000000606V310606", "PROVIDENCE", "RI"));
    var dave = UnifiedChart.empty("va-west-dfn-206")
        .linkIdentity(new SiteIdentity("va-west", "501", "VA PALO ALTO", "206", "CHEN,DAVE", "M", "2760603", "666660660", "", "OAKLAND", "CA"));

    var score2 = MpiMatchEngine.score(david, dave);
    assertThat(score2.score()).isGreaterThanOrEqualTo(0.85);
    assertThat(score2.evidence()).anyMatch(e -> e.contains("transposition"));
    assertThat(david.maskedSsn()).isEqualTo("***-**-0606");
  }
}
