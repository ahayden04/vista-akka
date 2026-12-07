package io.vistaakka.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.TestKitSupport;
import io.vistaakka.wave2.Wave2Domain.*;
import java.util.List;
import org.junit.jupiter.api.Test;

class Wave2ModulesIntegrationTest extends TestKitSupport {

  @Test
  void allEightWave2EventSourcedEntitiesPersistAndReplayCleanly() {
    var appt = componentClient.forEventSourcedEntity("sd-101")
        .method(SchedulingEntity::book)
        .invoke(new Appointment("sd-101", "1000000101V420101", "va-east", "PRIMARY CARE", "3261205.0900", "BOOKED"));
    assertThat(appt.status()).isEqualTo("BOOKED");
    var checkedIn = componentClient.forEventSourcedEntity("sd-101")
        .method(SchedulingEntity::checkIn).invoke("3261205.0855");
    assertThat(checkedIn.status()).isEqualTo("CHECKED_IN");

    var exam = componentClient.forEventSourcedEntity("ra-206")
        .method(RadiologyEntity::register)
        .invoke(new RadiologyExam("ra-206", "1000000606V310606", "va-west", "CT ABDOMEN IV CONTRAST", true, "ORDERED", ""));
    assertThat(exam.usesIvContrast()).isTrue();

    var consult = componentClient.forEventSourcedEntity("gmrc-401")
        .method(ConsultsEntity::request)
        .invoke(new Consult("gmrc-401", "1000000707V610707", "ihs-navajo", "OPHTHALMOLOGY", "ROUTINE", "PENDING", "Diabetic retinal exam"));
    assertThat(consult.toService()).isEqualTo("OPHTHALMOLOGY");

    var study = componentClient.forEventSourcedEntity("mag-302")
        .method(ImagingEntity::capture)
        .invoke(new ImagingStudy("mag-302", "1000000202V880202", "va-south", "XR", "object://imaging/knee-302.dcm", "Right knee 3 views"));
    assertThat(study.modality()).isEqualTo("XR");

    var claim = componentClient.forEventSourcedEntity("ib-501")
        .method(BillingEntity::create)
        .invoke(new BillingClaim("ib-501", "1000000101V420101", "va-east", "J01.90", 18500L, "SUBMITTED"));
    assertThat(claim.amountCents()).isEqualTo(18500L);

    var pros = componentClient.forEventSourcedEntity("rmpr-601")
        .method(ProstheticsEntity::create)
        .invoke(new ProstheticsOrder("rmpr-601", "1000000202V880202", "va-south", "L1832", "HINGED KNEE ORTHOSIS", "ORDERED"));
    var disp = componentClient.forEventSourcedEntity("rmpr-601").method(ProstheticsEntity::dispense).invoke();
    assertThat(disp.status()).isEqualTo("DISPENSED");

    var surg = componentClient.forEventSourcedEntity("sro-701")
        .method(SurgeryEntity::schedule)
        .invoke(new SurgeryCase("sro-701", "1000000303V190303", "va-west", "LAPAROSCOPIC CHOLECYSTECTOMY", "OR-2", "SCHEDULED", List.of("CONSENT_SIGNED")));
    assertThat(surg.orRoom()).isEqualTo("OR-2");

    var enc = componentClient.forEventSourcedEntity("px-ihs-4010")
        .method(EncounterEntity::record)
        .invoke(new Encounter("px-ihs-4010", "1000000707V610707", "ihs-navajo", "600", "PCC PRIMARY CARE", "3261201.0900", "E11.9", "IHS_RPMS"));
    assertThat(enc.sourceSystem()).isEqualTo("IHS_RPMS");
  }
}
