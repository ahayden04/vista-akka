package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.TypeName;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import java.time.Instant;

/**
 * Immutable append-only Event Sourced Entity implementing HIPAA 45 CFR § 164.312(b)
 * Audit Controls (NIST SP 800-53 AU-2 / AU-3 / AU-9). Once persisted to PostgreSQL 17 R2DBC,
 * an audit entry cannot be mutated or overwritten.
 */
@Component(id = "hipaa-audit-log")
public class HipaaAuditLogEntity
    extends EventSourcedEntity<HipaaAuditLogEntity.AuditEntry, HipaaAuditLogEntity.AuditEvent> {

  public record RecordAuditCommand(
      String actorSub,
      String actorRole,
      String station,
      String action,
      String resourceId,
      String decision,
      String traceparent,
      String summary) {}

  public record AuditEntry(
      String auditId,
      String timestamp,
      String actorSub,
      String actorRole,
      String station,
      String action,
      String resourceId,
      String decision,
      String traceparent,
      String summary) {

    public static AuditEntry empty(String id) {
      return new AuditEntry(id, "", "", "", "", "", "", "", "", "");
    }
  }

  public sealed interface AuditEvent {
    @TypeName("hipaa-audit-recorded")
    record AuditRecorded(
        String auditId,
        String timestamp,
        String actorSub,
        String actorRole,
        String station,
        String action,
        String resourceId,
        String decision,
        String traceparent,
        String summary) implements AuditEvent {}
  }

  private final String entityId;

  public HipaaAuditLogEntity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public AuditEntry emptyState() {
    return AuditEntry.empty(entityId);
  }

  public Effect<AuditEntry> record(RecordAuditCommand cmd) {
    // Append-only immutability: never overwrite an already recorded HIPAA audit entry
    if (!currentState().timestamp().isEmpty()) {
      return effects().reply(currentState());
    }
    var evt = new AuditEvent.AuditRecorded(
        entityId,
        Instant.now().toString(),
        nonNull(cmd.actorSub()),
        nonNull(cmd.actorRole()),
        nonNull(cmd.station()),
        nonNull(cmd.action()),
        nonNull(cmd.resourceId()),
        nonNull(cmd.decision()),
        nonNull(cmd.traceparent()),
        nonNull(cmd.summary()));
    return effects().persist(evt).thenReply(s -> s);
  }

  public ReadOnlyEffect<AuditEntry> get() {
    return effects().reply(currentState());
  }

  @Override
  public AuditEntry applyEvent(AuditEvent event) {
    return switch (event) {
      case AuditEvent.AuditRecorded e -> new AuditEntry(
          e.auditId(),
          e.timestamp(),
          e.actorSub(),
          e.actorRole(),
          e.station(),
          e.action(),
          e.resourceId(),
          e.decision(),
          e.traceparent(),
          e.summary());
    };
  }

  private static String nonNull(String s) {
    return s == null ? "" : s;
  }
}
