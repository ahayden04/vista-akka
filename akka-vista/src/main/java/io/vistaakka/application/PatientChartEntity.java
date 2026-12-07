package io.vistaakka.application;

import akka.Done;
import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.domain.ClinicalModels;
import io.vistaakka.domain.ClinicalModels.AllergyRecord;
import io.vistaakka.domain.ClinicalModels.LabRecord;
import io.vistaakka.domain.ClinicalModels.MedicationRecord;
import io.vistaakka.domain.ClinicalModels.NoteRecord;
import io.vistaakka.domain.ClinicalModels.OrderRecord;
import io.vistaakka.domain.ClinicalModels.SiteIdentity;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import io.vistaakka.domain.ClinicalModels.VitalRecord;
import io.vistaakka.domain.PatientChartEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Event Sourced Entity representing a veteran's federated, immutable HIPAA-grade clinical chart
 * across VA hospitals (va-east, va-west, va-south, and Phase 2 IHS RPMS).
 */
@Component(id = "patient-chart")
public class PatientChartEntity extends EventSourcedEntity<UnifiedChart, PatientChartEvent> {

  public record BatchIngestCommand(
      SiteIdentity identity,
      List<AllergyRecord> allergies,
      List<VitalRecord> vitals,
      List<MedicationRecord> medications,
      List<LabRecord> labs,
      List<OrderRecord> orders,
      List<NoteRecord> notes) {}

  public record MergeOutCommand(String targetCanonicalId, String workflowId, String reason) {}

  public record AbsorbCommand(String sourceCanonicalId, UnifiedChart sourceSnapshot, String workflowId) {}

  private final String entityId;

  public PatientChartEntity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public UnifiedChart emptyState() {
    return UnifiedChart.empty(entityId);
  }

  public Effect<UnifiedChart> ingestSiteBatch(BatchIngestCommand cmd) {
    List<PatientChartEvent> events = new ArrayList<>();
    if (cmd.identity() != null) {
      events.add(new PatientChartEvent.SiteIdentityLinked(cmd.identity()));
    }
    if (cmd.allergies() != null) {
      for (var a : cmd.allergies()) events.add(new PatientChartEvent.AllergyRecorded(a));
    }
    if (cmd.vitals() != null) {
      for (var v : cmd.vitals()) events.add(new PatientChartEvent.VitalRecorded(v));
    }
    if (cmd.medications() != null) {
      for (var m : cmd.medications()) events.add(new PatientChartEvent.MedicationRecorded(m));
    }
    if (cmd.labs() != null) {
      for (var l : cmd.labs()) events.add(new PatientChartEvent.LabRecorded(l));
    }
    if (cmd.orders() != null) {
      for (var o : cmd.orders()) events.add(new PatientChartEvent.OrderPlaced(o));
    }
    if (cmd.notes() != null) {
      for (var n : cmd.notes()) events.add(new PatientChartEvent.NoteRecorded(n));
    }
    if (events.isEmpty()) {
      return effects().reply(currentState());
    }
    return effects().persistAll(events).thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> recordAllergy(AllergyRecord allergy) {
    return effects()
        .persist(new PatientChartEvent.AllergyRecorded(allergy))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> recordVital(VitalRecord vital) {
    return effects()
        .persist(new PatientChartEvent.VitalRecorded(vital))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> recordMedication(MedicationRecord med) {
    return effects()
        .persist(new PatientChartEvent.MedicationRecorded(med))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> recordLab(LabRecord lab) {
    return effects()
        .persist(new PatientChartEvent.LabRecorded(lab))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> placeOrder(OrderRecord order) {
    return effects()
        .persist(new PatientChartEvent.OrderPlaced(order))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> recordNote(NoteRecord note) {
    return effects()
        .persist(new PatientChartEvent.NoteRecorded(note))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> markMergedInto(MergeOutCommand cmd) {
    if (currentState().merged()) {
      return effects().reply(currentState());
    }
    return effects()
        .persist(new PatientChartEvent.PatientMergedInto(cmd.targetCanonicalId(), cmd.workflowId(), cmd.reason()))
        .thenReply(newState -> newState);
  }

  public Effect<UnifiedChart> absorbMergedPatient(AbsorbCommand cmd) {
    return effects()
        .persist(new PatientChartEvent.PatientAbsorbed(cmd.sourceCanonicalId(), cmd.sourceSnapshot(), cmd.workflowId()))
        .thenReply(newState -> newState);
  }

  public ReadOnlyEffect<UnifiedChart> getChart() {
    return effects().reply(currentState());
  }

  public Effect<Done> ping() {
    return effects().reply(Done.getInstance());
  }

  @Override
  public UnifiedChart applyEvent(PatientChartEvent event) {
    return switch (event) {
      case PatientChartEvent.SiteIdentityLinked e -> currentState().linkIdentity(e.identity());
      case PatientChartEvent.AllergyRecorded e -> currentState().upsertAllergy(e.allergy());
      case PatientChartEvent.VitalRecorded e -> currentState().upsertVital(e.vital());
      case PatientChartEvent.MedicationRecorded e -> currentState().upsertMedication(e.medication());
      case PatientChartEvent.LabRecorded e -> currentState().upsertLab(e.lab());
      case PatientChartEvent.OrderPlaced e -> currentState().upsertOrder(e.order());
      case PatientChartEvent.NoteRecorded e -> currentState().upsertNote(e.note());
      case PatientChartEvent.PatientMergedInto e -> currentState().markMergedInto(e.targetCanonicalId());
      case PatientChartEvent.PatientAbsorbed e -> currentState().absorb(e.absorbedSnapshot());
    };
  }
}
