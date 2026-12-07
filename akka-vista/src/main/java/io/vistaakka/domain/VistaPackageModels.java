package io.vistaakka.domain;

import akka.javasdk.annotations.TypeName;
import java.util.List;

/**
 * Event-sourced domain model for tracking 100% of ^DIC(9.4) VistA packages
 * through the Agentic Migration Factory (spec -> codegen -> compile -> oracle parity -> self-repair).
 */
public final class VistaPackageModels {
  private VistaPackageModels() {}

  public record PackageRecord(
      int ien,
      String prefix,
      String name,
      String tier,
      int wave,
      int fileCount,
      int rpcCount,
      int routineCount,
      String parityStatus,      // PENDING | VERIFIED | PLATFORM_REPLACED | STUB_RETIRED | FAILED
      String akkaTarget,
      String specSummary,
      int testsPassed,
      int testsTotal,
      int repairAttempts,
      String verifiedByModel,
      List<String> auditTrail) {

    public static PackageRecord empty(String id) {
      return new PackageRecord(0, id, "", "factory_wave", 1, 0, 0, 0, "PENDING", "", "", 0, 0, 0, "", List.of());
    }
  }

  public sealed interface VistaPackageEvent {
    @TypeName("vista-pkg-registered")
    record Registered(
        int ien, String prefix, String name, String tier, int wave,
        int fileCount, int rpcCount, int routineCount, String parityStatus, String akkaTarget)
        implements VistaPackageEvent {}

    @TypeName("vista-pkg-spec-generated")
    record SpecGenerated(String specSummary, String model) implements VistaPackageEvent {}

    @TypeName("vista-pkg-parity-recorded")
    record ParityRecorded(
        String parityStatus, String akkaTarget, int testsPassed, int testsTotal,
        int repairAttempts, String model, String note) implements VistaPackageEvent {}
  }
}
