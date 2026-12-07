package io.vistaakka.wave2;

import akka.javasdk.annotations.TypeName;
import java.util.List;

/**
 * Pure domain records & @TypeName sealed events for 8 major Wave 2 VistA/RPMS packages:
 * SD (Scheduling), RA (Radiology), GMRC (Consults), MAG (Imaging),
 * IB (Integrated Billing), RMPR (Prosthetics), SRO (Surgery), PX/AUPN (PCE Encounters).
 */
public final class Wave2Domain {
  private Wave2Domain() {}

  // 1. SD — Scheduling (^SC, ^DPT("S"))
  public record Appointment(String appointmentId, String canonicalPatientId, String site, String clinic, String scheduledFm, String status) {}
  public sealed interface SchedulingEvent {
    @TypeName("sd-appt-booked") record Booked(Appointment appt) implements SchedulingEvent {}
    @TypeName("sd-appt-checked-in") record CheckedIn(String timestampFm) implements SchedulingEvent {}
    @TypeName("sd-appt-cancelled") record Cancelled(String reason) implements SchedulingEvent {}
  }

  // 2. RA — Radiology/Nuclear Medicine (^RADPT, File #70)
  public record RadiologyExam(String examId, String canonicalPatientId, String site, String procedure, boolean usesIvContrast, String status, String impression) {}
  public sealed interface RadiologyEvent {
    @TypeName("ra-exam-registered") record Registered(RadiologyExam exam) implements RadiologyEvent {}
    @TypeName("ra-exam-reported") record Reported(String status, String impression) implements RadiologyEvent {}
  }

  // 3. GMRC — Consult/Request Tracking (^GMR(123), File #123)
  public record Consult(String consultId, String canonicalPatientId, String site, String toService, String urgency, String status, String clinicalNotes) {}
  public sealed interface ConsultEvent {
    @TypeName("gmrc-consult-requested") record Requested(Consult consult) implements ConsultEvent {}
    @TypeName("gmrc-consult-completed") record Completed(String notes) implements ConsultEvent {}
  }

  // 4. MAG — VistA Imaging (^MAG(2005), File #2005)
  public record ImagingStudy(String studyId, String canonicalPatientId, String site, String modality, String objectStorageUri, String description) {}
  public sealed interface ImagingEvent {
    @TypeName("mag-study-captured") record Captured(ImagingStudy study) implements ImagingEvent {}
  }

  // 5. IB — Integrated Billing (^DGCR(399), File #399)
  public record BillingClaim(String claimId, String canonicalPatientId, String site, String icd10, long amountCents, String status) {}
  public sealed interface BillingEvent {
    @TypeName("ib-claim-created") record Created(BillingClaim claim) implements BillingEvent {}
    @TypeName("ib-claim-adjudicated") record Adjudicated(String status) implements BillingEvent {}
  }

  // 6. RMPR — Prosthetics (^RMPR(660), File #660)
  public record ProstheticsOrder(String orderId, String canonicalPatientId, String site, String hcpcsCode, String itemDescription, String status) {}
  public sealed interface ProstheticsEvent {
    @TypeName("rmpr-order-created") record Created(ProstheticsOrder order) implements ProstheticsEvent {}
    @TypeName("rmpr-order-dispensed") record Dispensed(String status) implements ProstheticsEvent {}
  }

  // 7. SRO — Surgery (^SRF, File #130)
  public record SurgeryCase(String caseId, String canonicalPatientId, String site, String procedure, String orRoom, String status, List<String> checklist) {}
  public sealed interface SurgeryEvent {
    @TypeName("sro-case-scheduled") record Scheduled(SurgeryCase sc) implements SurgeryEvent {}
    @TypeName("sro-case-status") record StatusUpdated(String status, String checklistItem) implements SurgeryEvent {}
  }

  // 8. PX / IHS AUPN — Patient Care Encounter (^AUPNVSIT, File #9000010 — shared across VA VistA & IHS RPMS!)
  public record Encounter(String visitId, String canonicalPatientId, String site, String station, String clinicType, String visitFm, String icd10, String sourceSystem) {}
  public sealed interface EncounterEvent {
    @TypeName("px-encounter-recorded") record Recorded(Encounter encounter) implements EncounterEvent {}
  }
}
