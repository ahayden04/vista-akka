package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Query;
import akka.javasdk.view.TableUpdater;
import akka.javasdk.view.View;
import java.util.List;

/**
 * Durable Akka View projecting all reactive SafetyAlertEntity instances into a queryable
 * Reactive Safety Inbox (GET /api/safety/alerts).
 */
@Component(id = "safety-alerts-view")
public class SafetyAlertsView extends View {

  public record AlertRow(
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
      String acknowledgeNote) {}

  public record AlertList(List<AlertRow> alerts) {}

  @Consume.FromEventSourcedEntity(SafetyAlertEntity.class)
  public static class SafetyAlertsUpdater extends TableUpdater<AlertRow> {

    public Effect<AlertRow> onEvent(SafetyAlertEntity.AlertEvent event) {
      String id = updateContext().eventSubject().orElse("");
      AlertRow cur = rowState();
      return switch (event) {
        case SafetyAlertEntity.AlertEvent.AlertRecorded e -> effects().updateRow(new AlertRow(
            id, e.canonicalPatientId(), e.patientName(), e.triggerEvent(), e.proposedItem(),
            e.severity(), e.category(), e.citation(), e.message(), "", "", "OPEN", e.createdAt(), "", ""));
        case SafetyAlertEntity.AlertEvent.TriageBriefAttached e -> {
          if (cur == null) yield effects().ignore();
          yield effects().updateRow(new AlertRow(
              cur.alertId(), cur.canonicalPatientId(), cur.patientName(), cur.triggerEvent(), cur.proposedItem(),
              cur.severity(), cur.category(), cur.citation(), cur.message(),
              e.triageBrief(), e.modelBackend(), cur.status(), cur.createdAt(), cur.acknowledgedBy(), cur.acknowledgeNote()));
        }
        case SafetyAlertEntity.AlertEvent.AlertAcknowledged e -> {
          if (cur == null) yield effects().ignore();
          yield effects().updateRow(new AlertRow(
              cur.alertId(), cur.canonicalPatientId(), cur.patientName(), cur.triggerEvent(), cur.proposedItem(),
              cur.severity(), cur.category(), cur.citation(), cur.message(),
              cur.triageBrief(), cur.modelBackend(), "ACKNOWLEDGED", cur.createdAt(), e.clinician(), e.note()));
        }
      };
    }
  }

  @Query("SELECT * AS alerts FROM safety_alerts ORDER BY createdAt DESC LIMIT 100")
  public QueryEffect<AlertList> getAllAlerts() {
    return queryResult();
  }
}
