package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Query;
import akka.javasdk.view.TableUpdater;
import akka.javasdk.view.View;
import java.util.List;

/**
 * View projecting all MpiReconciliationWorkflow instances for cross-hospital duplicate triage.
 */
@Component(id = "mpi-workflows-view")
public class MpiWorkflowsView extends View {

  public record WorkflowRow(
      String workflowId,
      String sourcePatientId,
      String targetPatientId,
      String sourceName,
      String targetName,
      double matchScore,
      String confidence,
      int newlyRevealedSafetyAlerts,
      String status,
      String reviewer,
      MpiReconciliationWorkflow.State fullState) {}

  public record WorkflowList(List<WorkflowRow> workflows) {}

  @Consume.FromWorkflow(MpiReconciliationWorkflow.class)
  public static class MpiWorkflowsUpdater extends TableUpdater<WorkflowRow> {
    public Effect<WorkflowRow> onUpdate(MpiReconciliationWorkflow.State st) {
      return effects().updateRow(new WorkflowRow(
          st.workflowId(),
          st.sourcePatientId(),
          st.targetPatientId(),
          st.sourceName(),
          st.targetName(),
          st.matchScore(),
          st.confidence(),
          st.newlyRevealedSafetyAlerts(),
          st.status().name(),
          st.reviewer(),
          st));
    }
  }

  @Query("SELECT * AS workflows FROM mpi_workflows ORDER BY matchScore DESC")
  public QueryEffect<WorkflowList> getAll() {
    return queryResult();
  }

  @Query("SELECT * AS workflows FROM mpi_workflows WHERE status = :status ORDER BY matchScore DESC")
  public QueryEffect<WorkflowList> getByStatus(String status) {
    return queryResult();
  }
}
