package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Query;
import akka.javasdk.view.TableUpdater;
import akka.javasdk.view.View;
import java.util.List;

/**
 * Durable Akka View projecting immutable HIPAA 45 CFR § 164.312(b) audit entries into
 * a queryable PostgreSQL R2DBC audit log (GET /api/audit/events, STRANGLER_OPERATOR only).
 */
@Component(id = "hipaa-audit-view")
public class HipaaAuditView extends View {

  public record AuditEventList(List<HipaaAuditLogEntity.AuditEntry> events) {}

  @Consume.FromEventSourcedEntity(HipaaAuditLogEntity.class)
  public static class HipaaAuditUpdater extends TableUpdater<HipaaAuditLogEntity.AuditEntry> {

    public Effect<HipaaAuditLogEntity.AuditEntry> onEvent(HipaaAuditLogEntity.AuditEvent event) {
      return switch (event) {
        case HipaaAuditLogEntity.AuditEvent.AuditRecorded e -> effects().updateRow(
            new HipaaAuditLogEntity.AuditEntry(
                e.auditId(),
                e.timestamp(),
                e.actorSub(),
                e.actorRole(),
                e.station(),
                e.action(),
                e.resourceId(),
                e.decision(),
                e.traceparent(),
                e.summary()));
      };
    }
  }

  @Query("SELECT * AS events FROM hipaa_audit_events ORDER BY timestamp DESC LIMIT 200")
  public QueryEffect<AuditEventList> getRecentEvents() {
    return queryResult();
  }
}
