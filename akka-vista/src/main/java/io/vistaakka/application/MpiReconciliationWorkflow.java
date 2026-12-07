package io.vistaakka.application;

import static java.time.Duration.ofSeconds;

import akka.Done;
import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.StepName;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.workflow.Workflow;
import io.vistaakka.domain.FormularySafetyProvider;
import io.vistaakka.domain.MpiMatchEngine;
import java.util.List;

/**
 * Durable Akka Workflow orchestrating cross-hospital duplicate-patient reconciliation (MPIF):
 *   1. assessMatchStep   : Loads both hospital charts, computes probabilistic MPI score &
 *                          cross-site clinical safety preview (e.g. hidden Contrast/Aspirin allergies!)
 *   2. pause             : Holds durably in PENDING_REVIEW awaiting clinician sign-off
 *   3. executeMergeStep  : Atomically absorbs source chart into target chart and marks source merged
 *   4. compensateStep    : Records failure cleanly if merge cannot complete
 */
@Component(id = "mpi-reconciliation")
public class MpiReconciliationWorkflow extends Workflow<MpiReconciliationWorkflow.State> {

  public enum Status {
    ASSESSING,
    PENDING_REVIEW,
    MERGING,
    MERGED,
    REJECTED,
    FAILED
  }

  public record StartRequest(String sourcePatientId, String targetPatientId) {}

  public record DecisionRequest(String reviewer, String notes) {}

  public record State(
      String workflowId,
      String sourcePatientId,
      String targetPatientId,
      String sourceName,
      String targetName,
      List<String> sourceSites,
      List<String> targetSites,
      double matchScore,
      String confidence,
      List<String> evidence,
      int newlyRevealedSafetyAlerts,
      Status status,
      String reviewer,
      String decisionNotes) {

    public State withAssessment(
        String srcName, String tgtName, List<String> srcSites, List<String> tgtSites,
        double score, String conf, List<String> ev, int revealedAlerts) {
      return new State(
          workflowId, sourcePatientId, targetPatientId, srcName, tgtName, srcSites, tgtSites,
          score, conf, ev, revealedAlerts, Status.PENDING_REVIEW, reviewer, decisionNotes);
    }

    public State withDecision(Status newStatus, String rev, String notes) {
      return new State(
          workflowId, sourcePatientId, targetPatientId, sourceName, targetName, sourceSites, targetSites,
          matchScore, confidence, evidence, newlyRevealedSafetyAlerts, newStatus, rev, notes);
    }
  }

  private final ComponentClient componentClient;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public MpiReconciliationWorkflow(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  @Override
  public WorkflowSettings settings() {
    return WorkflowSettings.builder()
        .defaultStepTimeout(ofSeconds(15))
        .stepRecovery(
            MpiReconciliationWorkflow::executeMergeStep,
            RecoverStrategy.maxRetries(2).failoverTo(MpiReconciliationWorkflow::compensateStep))
        .build();
  }

  public Effect<State> start(StartRequest req) {
    if (currentState() != null) {
      return effects().reply(currentState());
    }
    var init = new State(
        commandContext().workflowId(),
        req.sourcePatientId(),
        req.targetPatientId(),
        "", "", List.of(), List.of(),
        0.0, "PENDING", List.of(), 0,
        Status.ASSESSING, "", "");
    return effects()
        .updateState(init)
        .transitionTo(MpiReconciliationWorkflow::assessMatchStep)
        .thenReply(init);
  }

  public Effect<State> approve(DecisionRequest req) {
    if (currentState() == null) {
      return effects().error("Reconciliation workflow not found");
    }
    if (currentState().status() == Status.MERGED) {
      return effects().reply(currentState());
    }
    var updated = currentState().withDecision(Status.MERGING, req.reviewer(), req.notes());
    return effects()
        .updateState(updated)
        .transitionTo(MpiReconciliationWorkflow::executeMergeStep)
        .thenReply(updated);
  }

  public Effect<State> reject(DecisionRequest req) {
    if (currentState() == null) {
      return effects().error("Reconciliation workflow not found");
    }
    var updated = currentState().withDecision(Status.REJECTED, req.reviewer(), req.notes());
    return effects()
        .updateState(updated)
        .end()
        .thenReply(updated);
  }

  public ReadOnlyEffect<State> getState() {
    if (currentState() == null) {
      return effects().error("Reconciliation workflow not found");
    }
    return effects().reply(currentState());
  }

  @StepName("assess-match")
  private StepEffect assessMatchStep() {
    var src = componentClient.forEventSourcedEntity(currentState().sourcePatientId())
        .method(PatientChartEntity::getChart).invoke();
    var tgt = componentClient.forEventSourcedEntity(currentState().targetPatientId())
        .method(PatientChartEntity::getChart).invoke();

    var match = MpiMatchEngine.score(src, tgt);
    var previewMerged = tgt.absorb(src);
    var audit = safetyProvider.auditActiveMedications(previewMerged);

    var assessed = currentState().withAssessment(
        src.primaryName(), tgt.primaryName(), src.sites(), tgt.sites(),
        match.score(), match.confidence(), match.evidence(), audit.alerts().size());

    return stepEffects()
        .updateState(assessed)
        .thenPause();
  }

  @StepName("execute-merge")
  private StepEffect executeMergeStep() {
    var src = componentClient.forEventSourcedEntity(currentState().sourcePatientId())
        .method(PatientChartEntity::getChart).invoke();

    componentClient.forEventSourcedEntity(currentState().targetPatientId())
        .method(PatientChartEntity::absorbMergedPatient)
        .invoke(new PatientChartEntity.AbsorbCommand(
            currentState().sourcePatientId(), src, currentState().workflowId()));

    componentClient.forEventSourcedEntity(currentState().sourcePatientId())
        .method(PatientChartEntity::markMergedInto)
        .invoke(new PatientChartEntity.MergeOutCommand(
            currentState().targetPatientId(),
            currentState().workflowId(),
            "Approved by " + currentState().reviewer() + ": " + currentState().decisionNotes()));

    return stepEffects()
        .updateState(currentState().withDecision(Status.MERGED, currentState().reviewer(), currentState().decisionNotes()))
        .thenEnd();
  }

  @StepName("compensate")
  private StepEffect compensateStep() {
    return stepEffects()
        .updateState(currentState().withDecision(Status.FAILED, currentState().reviewer(), "Merge failed after retries"))
        .thenEnd();
  }
}
