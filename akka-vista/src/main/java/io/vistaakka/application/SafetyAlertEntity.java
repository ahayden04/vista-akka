package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.TypeName;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import java.time.Instant;

/**
 * Durable Event Sourced Entity storing reactive cross-site clinical safety alerts emitted by
 * SafetyAlertConsumer, enriched asynchronously with grounded Sovereign ClinicalSafetyAgent triage briefs.
 */
@Component(id = "safety-alert")
public class SafetyAlertEntity
    extends EventSourcedEntity<SafetyAlertEntity.AlertState, SafetyAlertEntity.AlertEvent> {

  public record RecordAlertCommand(
      String canonicalPatientId,
      String patientName,
      String triggerEvent,
      String proposedItem,
      String severity,
      String category,
      String citation,
      String message) {}

  public record AttachBriefCommand(String triageBrief, String modelBackend) {}

  public record AcknowledgeCommand(String clinician, String note) {}

  public record AlertState(
      String alertId,
      String canonicalPatientId,
      String patientName,
      String triggerEvent,
      String proposedItem,
      String severity,
      String category,
      String citation,
      String message,
      String triageBrief,
      String modelBackend,
      String status,
      String createdAt,
      String acknowledgedBy,
      String acknowledgeNote) {

    public static AlertState empty(String id) {
      return new AlertState(id, "", "", "", "", "", "", "", "", "", "", "EMPTY", "", "", "");
    }
  }

  public sealed interface AlertEvent {
    @TypeName("safety-alert-recorded")
    record AlertRecorded(
        String canonicalPatientId,
        String patientName,
        String triggerEvent,
        String proposedItem,
        String severity,
        String category,
        String citation,
        String message,
        String createdAt) implements AlertEvent {}

    @TypeName("safety-alert-brief-attached")
    record TriageBriefAttached(String triageBrief, String modelBackend) implements AlertEvent {}

    @TypeName("safety-alert-acknowledged")
    record AlertAcknowledged(String clinician, String note) implements AlertEvent {}
  }

  private final String entityId;

  public SafetyAlertEntity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public AlertState emptyState() {
    return AlertState.empty(entityId);
  }

  public Effect<AlertState> recordAlert(RecordAlertCommand cmd) {
    if (!"EMPTY".equals(currentState().status())) {
      return effects().reply(currentState());
    }
    return effects()
        .persist(new AlertEvent.AlertRecorded(
            cmd.canonicalPatientId(),
            cmd.patientName(),
            cmd.triggerEvent(),
            cmd.proposedItem(),
            cmd.severity(),
            cmd.category(),
            cmd.citation(),
            cmd.message(),
            Instant.now().toString()))
        .thenReply(s -> s);
  }

  public Effect<AlertState> attachTriageBrief(AttachBriefCommand cmd) {
    if ("EMPTY".equals(currentState().status())) {
      return effects().error("Cannot attach brief to unrecorded alert: " + entityId);
    }
    return effects()
        .persist(new AlertEvent.TriageBriefAttached(cmd.triageBrief(), cmd.modelBackend()))
        .thenReply(s -> s);
  }

  public Effect<AlertState> acknowledge(AcknowledgeCommand cmd) {
    if ("EMPTY".equals(currentState().status())) {
      return effects().error("Alert not found: " + entityId);
    }
    return effects()
        .persist(new AlertEvent.AlertAcknowledged(
            cmd.clinician() == null ? "clinician" : cmd.clinician(),
            cmd.note() == null ? "Reviewed" : cmd.note()))
        .thenReply(s -> s);
  }

  public ReadOnlyEffect<AlertState> getAlert() {
    return effects().reply(currentState());
  }

  @Override
  public AlertState applyEvent(AlertEvent event) {
    var cur = currentState();
    return switch (event) {
      case AlertEvent.AlertRecorded e -> new AlertState(
          cur.alertId(),
          e.canonicalPatientId(),
          e.patientName(),
          e.triggerEvent(),
          e.proposedItem(),
          e.severity(),
          e.category(),
          e.citation(),
          e.message(),
          cur.triageBrief(),
          cur.modelBackend(),
          "OPEN",
          e.createdAt(),
          "",
          "");
      case AlertEvent.TriageBriefAttached e -> new AlertState(
          cur.alertId(),
          cur.canonicalPatientId(),
          cur.patientName(),
          cur.triggerEvent(),
          cur.proposedItem(),
          cur.severity(),
          cur.category(),
          cur.citation(),
          cur.message(),
          e.triageBrief(),
          e.modelBackend(),
          cur.status(),
          cur.createdAt(),
          cur.acknowledgedBy(),
          cur.acknowledgeNote());
      case AlertEvent.AlertAcknowledged e -> new AlertState(
          cur.alertId(),
          cur.canonicalPatientId(),
          cur.patientName(),
          cur.triggerEvent(),
          cur.proposedItem(),
          cur.severity(),
          cur.category(),
          cur.citation(),
          cur.message(),
          cur.triageBrief(),
          cur.modelBackend(),
          "ACKNOWLEDGED",
          cur.createdAt(),
          e.clinician(),
          e.note());
    };
  }
}
