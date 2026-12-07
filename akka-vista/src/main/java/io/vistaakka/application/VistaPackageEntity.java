package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.eventsourcedentity.EventSourcedEntity;
import akka.javasdk.eventsourcedentity.EventSourcedEntityContext;
import io.vistaakka.domain.VistaPackageModels.PackageRecord;
import io.vistaakka.domain.VistaPackageModels.VistaPackageEvent;
import java.util.ArrayList;
import java.util.List;

/**
 * Event Sourced Entity recording the complete migration & oracle parity lifecycle
 * for every single one of the 469 ^DIC(9.4) VistA packages.
 */
@Component(id = "vista-package")
public class VistaPackageEntity extends EventSourcedEntity<PackageRecord, VistaPackageEvent> {

  public record RegisterCommand(
      int ien, String prefix, String name, String tier, int wave,
      int fileCount, int rpcCount, int routineCount, String parityStatus, String akkaTarget) {}

  public record SpecCommand(String specSummary, String model) {}

  public record ParityCommand(
      String parityStatus, String akkaTarget, int testsPassed, int testsTotal,
      int repairAttempts, String model, String note) {}

  private final String entityId;

  public VistaPackageEntity(EventSourcedEntityContext context) {
    this.entityId = context.entityId();
  }

  @Override
  public PackageRecord emptyState() {
    return PackageRecord.empty(entityId);
  }

  public Effect<PackageRecord> register(RegisterCommand cmd) {
    return effects()
        .persist(new VistaPackageEvent.Registered(
            cmd.ien(), cmd.prefix(), cmd.name(), cmd.tier(), cmd.wave(),
            cmd.fileCount(), cmd.rpcCount(), cmd.routineCount(), cmd.parityStatus(), cmd.akkaTarget()))
        .thenReply(st -> st);
  }

  public Effect<PackageRecord> recordSpec(SpecCommand cmd) {
    return effects()
        .persist(new VistaPackageEvent.SpecGenerated(cmd.specSummary(), cmd.model()))
        .thenReply(st -> st);
  }

  public Effect<PackageRecord> recordParity(ParityCommand cmd) {
    return effects()
        .persist(new VistaPackageEvent.ParityRecorded(
            cmd.parityStatus(), cmd.akkaTarget(), cmd.testsPassed(), cmd.testsTotal(),
            cmd.repairAttempts(), cmd.model(), cmd.note()))
        .thenReply(st -> st);
  }

  public ReadOnlyEffect<PackageRecord> get() {
    return effects().reply(currentState());
  }

  @Override
  public PackageRecord applyEvent(VistaPackageEvent event) {
    var cur = currentState();
    return switch (event) {
      case VistaPackageEvent.Registered e -> {
        var trail = new ArrayList<>(cur.auditTrail());
        trail.add("REGISTERED:" + e.tier() + ":wave=" + e.wave());
        yield new PackageRecord(
            e.ien(), e.prefix(), e.name(), e.tier(), e.wave(),
            e.fileCount(), e.rpcCount(), e.routineCount(), e.parityStatus(), e.akkaTarget(),
            cur.specSummary(), cur.testsPassed(), cur.testsTotal(), cur.repairAttempts(),
            cur.verifiedByModel(), List.copyOf(trail));
      }
      case VistaPackageEvent.SpecGenerated e -> {
        var trail = new ArrayList<>(cur.auditTrail());
        trail.add("SPEC_GENERATED:" + e.model());
        yield new PackageRecord(
            cur.ien(), cur.prefix(), cur.name(), cur.tier(), cur.wave(),
            cur.fileCount(), cur.rpcCount(), cur.routineCount(), cur.parityStatus(), cur.akkaTarget(),
            e.specSummary(), cur.testsPassed(), cur.testsTotal(), cur.repairAttempts(),
            e.model(), List.copyOf(trail));
      }
      case VistaPackageEvent.ParityRecorded e -> {
        var trail = new ArrayList<>(cur.auditTrail());
        trail.add("PARITY:" + e.parityStatus() + ":" + e.testsPassed() + "/" + e.testsTotal() + ":" + e.note());
        yield new PackageRecord(
            cur.ien(), cur.prefix(), cur.name(), cur.tier(), cur.wave(),
            cur.fileCount(), cur.rpcCount(), cur.routineCount(), e.parityStatus(), e.akkaTarget(),
            cur.specSummary(), e.testsPassed(), e.testsTotal(), e.repairAttempts(),
            e.model(), List.copyOf(trail));
      }
    };
  }
}
