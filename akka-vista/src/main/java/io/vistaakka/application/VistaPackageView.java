package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Query;
import akka.javasdk.view.TableUpdater;
import akka.javasdk.view.View;
import io.vistaakka.domain.VistaPackageModels.PackageRecord;
import io.vistaakka.domain.VistaPackageModels.VistaPackageEvent;
import java.util.List;

/**
 * Live Akka View backing the 469-package VistA -> Akka Migration Parity Matrix.
 */
@Component(id = "vista-package-view")
public class VistaPackageView extends View {

  public record PackageRow(
      String id,
      int ien,
      String prefix,
      String name,
      String tier,
      int wave,
      int fileCount,
      int rpcCount,
      int routineCount,
      String parityStatus,
      String akkaTarget,
      int testsPassed,
      int testsTotal,
      int repairAttempts,
      String verifiedByModel) {}

  public record PackageRows(List<PackageRow> packages) {}

  @Consume.FromEventSourcedEntity(VistaPackageEntity.class)
  public static class VistaPackageUpdater extends TableUpdater<PackageRow> {

    public Effect<PackageRow> onEvent(VistaPackageEvent event) {
      String id = updateContext().eventSubject().orElse("");
      PackageRow cur = rowState() != null
          ? rowState()
          : new PackageRow(id, 0, id, "", "factory_wave", 1, 0, 0, 0, "PENDING", "", 0, 0, 0, "");
      return switch (event) {
        case VistaPackageEvent.Registered e -> effects().updateRow(new PackageRow(
            id, e.ien(), e.prefix(), e.name(), e.tier(), e.wave(),
            e.fileCount(), e.rpcCount(), e.routineCount(), e.parityStatus(), e.akkaTarget(),
            cur.testsPassed(), cur.testsTotal(), cur.repairAttempts(), cur.verifiedByModel()));
        case VistaPackageEvent.SpecGenerated e -> effects().updateRow(new PackageRow(
            id, cur.ien(), cur.prefix(), cur.name(), cur.tier(), cur.wave(),
            cur.fileCount(), cur.rpcCount(), cur.routineCount(), cur.parityStatus(), cur.akkaTarget(),
            cur.testsPassed(), cur.testsTotal(), cur.repairAttempts(), e.model()));
        case VistaPackageEvent.ParityRecorded e -> effects().updateRow(new PackageRow(
            id, cur.ien(), cur.prefix(), cur.name(), cur.tier(), cur.wave(),
            cur.fileCount(), cur.rpcCount(), cur.routineCount(), e.parityStatus(), e.akkaTarget(),
            e.testsPassed(), e.testsTotal(), e.repairAttempts(), e.model()));
      };
    }
  }

  @Query("SELECT * AS packages FROM vista_packages ORDER BY wave ASC, prefix ASC LIMIT 500")
  public QueryEffect<PackageRows> getAll() {
    return queryResult();
  }

  @Query("SELECT * AS packages FROM vista_packages WHERE parityStatus = :status ORDER BY prefix ASC")
  public QueryEffect<PackageRows> getByStatus(String status) {
    return queryResult();
  }
}
