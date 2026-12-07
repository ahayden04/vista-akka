package io.vistaakka.application;

import akka.javasdk.agent.Agent;
import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Description;
import akka.javasdk.annotations.FunctionTool;
import akka.javasdk.client.ComponentClient;
import io.vistaakka.domain.FormularySafetyProvider;
import java.util.stream.Collectors;

/**
 * Sovereign On-Prem Clinical Safety & Duplicate-Patient Triage Agent.
 * Runs against the local Local LLM DeepSeek-V4.1-Flash OpenAI-compatible endpoint (zero PHI leaves LAN),
 * masks full SSNs before model exposure, and enforces grounded facility + FileMan IEN citations.
 */
@Component(id = "clinical-safety-agent")
public class ClinicalSafetyAgent extends Agent {

  public record ClinicalQuery(String question) {}

  private static final String SYSTEM_PROMPT = """
      You are the VA VistA-to-Akka Sovereign Clinical Safety & MPI Triage Assistant running 100% on-premises.
      STRICT CLINICAL GROUNDING GUARDRAILS:
      1. NEVER guess or fabricate allergies, medications, labs, or patient identities. ALWAYS call your tools first.
      2. Every clinical fact MUST cite its exact VA facility, station number, and FileMan reference (e.g., va-west Station 501 ^GMR(120.8,3001)).
      3. Never reveal full 9-digit SSNs; use only the masked format (***-**-XXXX).
      4. When evaluating a proposed medication or contrast order, ALWAYS call checkOrderSafety and clearly state CRITICAL_BLOCK or SAFE TO PROCEED at the top of your reply.
      5. Be concise, clinician-ready, and explicit about cross-hospital safety hazards that legacy single-site VistA would have missed.
      """;

  private final ComponentClient componentClient;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public ClinicalSafetyAgent(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  public Effect<String> ask(ClinicalQuery req) {
    return effects()
        .systemMessage(SYSTEM_PROMPT)
        .userMessage(req.question())
        .onFailure(err -> "Sovereign LLM endpoint unavailable (" + err.getMessage()
            + "). Deterministic RxNorm/openFDA safety guardrails remain 100% operational via /api/safety/check-order.")
        .thenReply();
  }

  @FunctionTool(description = "Search federated patients across va-east, va-west, and va-south by partial name or ICN")
  public String searchFederatedPatients(
      @Description("Partial veteran surname, first name, or ICN") String query) {
    String q = query == null ? "" : query.trim().toUpperCase();
    var all = componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
    var matches = all.patients().stream()
        .filter(p -> q.isEmpty()
            || p.primaryName().toUpperCase().contains(q)
            || p.icn().toUpperCase().contains(q)
            || p.canonicalId().toUpperCase().contains(q))
        .limit(10)
        .map(p -> String.format(
            "canonicalId=%s | name=%s | icn=%s | dob=%s | ssn=%s | sites=[%s] | allergies=%d | meds=%d | orders=%d",
            p.canonicalId(), p.primaryName(), p.icn(), p.dobFm(), p.maskedSsn(),
            p.sitesCsv(), p.allergyCount(), p.medicationCount(), p.orderCount()))
        .collect(Collectors.joining("\n"));
    return matches.isEmpty() ? "No matching veterans found for query: " + query : matches;
  }

  @FunctionTool(description = "Retrieve a veteran's complete cross-hospital clinical chart with masked SSN and FileMan IEN provenance")
  public String getUnifiedChart(
      @Description("Canonical patient ID (e.g. ICN 1000000101V420101 or site-scoped ID)") String canonicalPatientId) {
    var c = componentClient.forEventSourcedEntity(canonicalPatientId)
        .method(PatientChartEntity::getChart).invoke();
    if (c.siteIdentities().isEmpty()) {
      return "No patient chart found for ID: " + canonicalPatientId;
    }
    var sb = new StringBuilder();
    sb.append("PATIENT: ").append(c.primaryName())
        .append(" | canonicalId=").append(c.canonicalId())
        .append(" | ICN=").append(c.icn())
        .append(" | DOB(FM)=").append(c.dobFm())
        .append(" | SSN=").append(c.maskedSsn())
        .append(" | eventSeq=").append(c.eventSequence()).append("\n");
    sb.append("FACILITIES:\n");
    for (var id : c.siteIdentities()) {
      sb.append("  - ").append(id.site()).append(" (Station ").append(id.station())
          .append(", ").append(id.facility()).append(") local DFN=").append(id.dfn()).append("\n");
    }
    sb.append("ALLERGIES (^GMR(120.8)):\n");
    if (c.allergies().isEmpty()) sb.append("  - None documented across linked facilities\n");
    for (var a : c.allergies()) {
      sb.append("  - ").append(a.reactant()).append(" [").append(a.severity()).append(": ").append(a.symptom())
          .append("] @ ").append(a.site()).append(" Station ").append(a.station())
          .append(" ^GMR(120.8,").append(a.ien()).append(")\n");
    }
    sb.append("ACTIVE MEDICATIONS (^PSRX):\n");
    for (var m : c.medications()) {
      sb.append("  - ").append(m.drug()).append(" (RxNorm ").append(m.rxnorm()).append(", Sig: ").append(m.sig())
          .append(") @ ").append(m.site()).append(" Station ").append(m.station())
          .append(" ^PSRX(").append(m.ien()).append(")\n");
    }
    sb.append("ORDERS (^OR(100)):\n");
    for (var o : c.orders()) {
      sb.append("  - ").append(o.text()).append(" [pkg=").append(o.pkg())
          .append("] @ ").append(o.site()).append(" Station ").append(o.station())
          .append(" ^OR(100,").append(o.ien()).append(")\n");
    }
    sb.append("LABS (^LR):\n");
    for (var l : c.labs()) {
      sb.append("  - ").append(l.test()).append("=").append(l.value()).append(" ").append(l.units())
          .append(" (LOINC ").append(l.loinc()).append(", flag=").append(l.flag()).append(") @ ").append(l.site()).append("\n");
    }
    sb.append("CLINICAL NOTES (^TIU(8925)):\n");
    for (var n : c.notes()) {
      sb.append("  - ").append(n.title()).append(" @ ").append(n.site()).append(" ^TIU(8925,").append(n.ien())
          .append("): ").append(n.body()).append("\n");
    }
    return sb.toString();
  }

  @FunctionTool(description = "Run deterministic cross-site RxNorm/openFDA safety check for a proposed medication or contrast order")
  public String checkOrderSafety(
      @Description("Canonical patient ID") String canonicalPatientId,
      @Description("Proposed drug or order text (e.g. AMOXICILLIN 500MG CAP or CT WITH IV CONTRAST)") String proposedOrder) {
    var chart = componentClient.forEventSourcedEntity(canonicalPatientId)
        .method(PatientChartEntity::getChart).invoke();
    var eval = safetyProvider.evaluateOrder(chart, proposedOrder);
    var sb = new StringBuilder();
    sb.append("SAFETY VERDICT: ").append(eval.safeToProceed() ? "SAFE_TO_PROCEED" : "CRITICAL_BLOCK")
        .append(" | Provider: ").append(eval.providerName()).append("\n");
    if (eval.alerts().isEmpty()) {
      sb.append("No cross-site drug-allergy or drug-drug contraindications found.\n");
    }
    for (var a : eval.alerts()) {
      sb.append("  - [").append(a.severity()).append(" / ").append(a.category()).append("] ")
          .append("Proposed: ").append(a.proposedItem())
          .append(" conflicts with ").append(a.conflictingFact())
          .append(" | Citation: ").append(a.filemanCitation())
          .append(" | RxNorm: ").append(a.rxnormReference())
          .append(" | Action: ").append(a.recommendation()).append("\n");
    }
    return sb.toString();
  }

  @FunctionTool(description = "List all open or merged MPI fuzzy-duplicate patient reconciliation workflows across hospitals")
  public String listDuplicateWorkflows() {
    var list = componentClient.forView().method(MpiWorkflowsView::getAll).invoke();
    if (list.workflows().isEmpty()) {
      return "No MPI duplicate-patient reconciliation workflows exist.";
    }
    return list.workflows().stream()
        .map(w -> String.format(
            "workflowId=%s | status=%s | score=%.2f (%s) | %s (%s) <-> %s (%s) | newlyRevealedSafetyAlerts=%d | evidence=%s",
            w.workflowId(), w.status(), w.matchScore(), w.confidence(),
            w.sourceName(), w.sourcePatientId(), w.targetName(), w.targetPatientId(),
            w.newlyRevealedSafetyAlerts(), w.fullState().evidence()))
        .collect(Collectors.joining("\n"));
  }
}
