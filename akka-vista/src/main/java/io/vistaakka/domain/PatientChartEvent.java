package io.vistaakka.domain;

import akka.javasdk.annotations.TypeName;

public sealed interface PatientChartEvent {
  @TypeName("site-identity-linked")
  record SiteIdentityLinked(ClinicalModels.SiteIdentity identity) implements PatientChartEvent {}

  @TypeName("allergy-recorded")
  record AllergyRecorded(ClinicalModels.AllergyRecord allergy) implements PatientChartEvent {}

  @TypeName("vital-recorded")
  record VitalRecorded(ClinicalModels.VitalRecord vital) implements PatientChartEvent {}

  @TypeName("medication-recorded")
  record MedicationRecorded(ClinicalModels.MedicationRecord medication) implements PatientChartEvent {}

  @TypeName("lab-recorded")
  record LabRecorded(ClinicalModels.LabRecord lab) implements PatientChartEvent {}

  @TypeName("order-placed")
  record OrderPlaced(ClinicalModels.OrderRecord order) implements PatientChartEvent {}

  @TypeName("note-recorded")
  record NoteRecorded(ClinicalModels.NoteRecord note) implements PatientChartEvent {}

  @TypeName("patient-merged-into")
  record PatientMergedInto(String targetCanonicalId, String workflowId, String reason) implements PatientChartEvent {}

  @TypeName("patient-absorbed")
  record PatientAbsorbed(String sourceCanonicalId, ClinicalModels.UnifiedChart absorbedSnapshot, String workflowId)
      implements PatientChartEvent {}
}
