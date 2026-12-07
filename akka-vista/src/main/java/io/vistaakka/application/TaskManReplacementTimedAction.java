package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.timedaction.TimedAction;
import io.vistaakka.domain.FormularySafetyProvider;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Akka TimedAction directly replacing VistA TaskMan (ZTM) background job queues.
 * Runs durable, at-least-once scheduled cross-hospital safety audits and stale-MPI workflow escalations.
 */
@Component(id = "taskman-replacement-timer")
public class TaskManReplacementTimedAction extends TimedAction {

  private static final Logger logger = LoggerFactory.getLogger(TaskManReplacementTimedAction.class);
  private final ComponentClient componentClient;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public TaskManReplacementTimedAction(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  public Effect runScheduledSafetySweep(String triggerId) {
    var active = componentClient.forView().method(PatientIndexView::getActivePatients).invoke().patients();
    int hazards = 0;
    for (var row : active) {
      var audit = safetyProvider.auditActiveMedications(row.fullChart());
      hazards += audit.alerts().size();
    }
    var pendingWfs = componentClient.forView()
        .method(MpiWorkflowsView::getByStatus)
        .invoke(MpiReconciliationWorkflow.Status.PENDING_REVIEW.name())
        .workflows();

    logger.info("[TASKMAN-REPLACEMENT-TIMER] trigger={} patientsAudited={} crossSiteHazards={} pendingMpiReviews={}",
        triggerId, active.size(), hazards, pendingWfs.size());
    return effects().done();
  }
}
