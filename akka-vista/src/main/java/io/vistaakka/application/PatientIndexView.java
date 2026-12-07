package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Query;
import akka.javasdk.view.TableUpdater;
import akka.javasdk.view.View;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import io.vistaakka.domain.PatientChartEvent;
import java.util.List;

/**
 * Cross-hospital Master Patient Index (MPI) View projecting all PatientChartEntity instances
 * for real-time federated search, site-to-canonical resolution, and clinical panel counts.
 */
@Component(id = "patient-index-view")
public class PatientIndexView extends View {

  public record PatientSummaryRow(
      String canonicalId,
      String icn,
      String primaryName,
      String sex,
      String dobFm,
      String maskedSsn,
      boolean merged,
      String mergedIntoId,
      String sitesCsv,
      int siteCount,
      int allergyCount,
      int vitalCount,
      int medicationCount,
      int labCount,
      int orderCount,
      int noteCount,
      UnifiedChart fullChart) {

    public static PatientSummaryRow from(UnifiedChart c) {
      var sites = c.sites();
      return new PatientSummaryRow(
          c.canonicalId(),
          c.icn() == null ? "" : c.icn(),
          c.primaryName() == null ? "" : c.primaryName(),
          c.sex() == null ? "" : c.sex(),
          c.dobFm() == null ? "" : c.dobFm(),
          c.maskedSsn(),
          c.merged(),
          c.mergedIntoId() == null ? "" : c.mergedIntoId(),
          String.join(",", sites),
          sites.size(),
          c.allergies().size(),
          c.vitals().size(),
          c.medications().size(),
          c.labs().size(),
          c.orders().size(),
          c.notes().size(),
          c);
    }
  }

  public record PatientSummaries(List<PatientSummaryRow> patients) {}

  @Consume.FromEventSourcedEntity(PatientChartEntity.class)
  public static class PatientIndexUpdater extends TableUpdater<PatientSummaryRow> {

    public Effect<PatientSummaryRow> onEvent(PatientChartEvent event) {
      String id = updateContext().eventSubject().orElse("");
      UnifiedChart base = rowState() != null && rowState().fullChart() != null
          ? rowState().fullChart()
          : UnifiedChart.empty(id);
      UnifiedChart updated = switch (event) {
        case PatientChartEvent.SiteIdentityLinked e -> base.linkIdentity(e.identity());
        case PatientChartEvent.AllergyRecorded e -> base.upsertAllergy(e.allergy());
        case PatientChartEvent.VitalRecorded e -> base.upsertVital(e.vital());
        case PatientChartEvent.MedicationRecorded e -> base.upsertMedication(e.medication());
        case PatientChartEvent.LabRecorded e -> base.upsertLab(e.lab());
        case PatientChartEvent.OrderPlaced e -> base.upsertOrder(e.order());
        case PatientChartEvent.NoteRecorded e -> base.upsertNote(e.note());
        case PatientChartEvent.PatientMergedInto e -> base.markMergedInto(e.targetCanonicalId());
        case PatientChartEvent.PatientAbsorbed e -> base.absorb(e.absorbedSnapshot());
      };
      return effects().updateRow(PatientSummaryRow.from(updated));
    }
  }

  @Query("SELECT * AS patients FROM patient_index ORDER BY primaryName ASC")
  public QueryEffect<PatientSummaries> getAllPatients() {
    return queryResult();
  }

  @Query("SELECT * AS patients FROM patient_index WHERE merged = false ORDER BY primaryName ASC")
  public QueryEffect<PatientSummaries> getActivePatients() {
    return queryResult();
  }

  @Query("SELECT * AS patients FROM patient_index WHERE icn = :icn")
  public QueryEffect<PatientSummaries> findByIcn(String icn) {
    return queryResult();
  }
}
