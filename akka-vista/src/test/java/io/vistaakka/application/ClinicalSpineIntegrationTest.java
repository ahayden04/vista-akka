package io.vistaakka.application;

import static java.util.concurrent.TimeUnit.SECONDS;
import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.TestKit;
import akka.javasdk.testkit.TestKitSupport;
import akka.javasdk.testkit.TestModelProvider;
import io.vistaakka.domain.ClinicalModels.AllergyRecord;
import io.vistaakka.domain.ClinicalModels.OrderRecord;
import io.vistaakka.domain.ClinicalModels.SiteIdentity;
import java.util.List;
import org.awaitility.Awaitility;
import org.junit.jupiter.api.Test;

class ClinicalSpineIntegrationTest extends TestKitSupport {

  private final TestModelProvider mockLlmModel = new TestModelProvider();

  @Override
  protected TestKit.Settings testKitSettings() {
    return TestKit.Settings.DEFAULT
        .withModelProvider(ClinicalSafetyAgent.class, mockLlmModel);
  }

  @Test
  void endToEndMpiWorkflowMergesFuzzyDuplicateAndRevealsHiddenContrastAllergy() {
    // 1. Ingest CHEN,DAVID K at va-east with severe Iodinated Contrast allergy
    componentClient.forEventSourcedEntity("1000000606V310606")
        .method(PatientChartEntity::ingestSiteBatch)
        .invoke(new PatientChartEntity.BatchIngestCommand(
            new SiteIdentity("va-east", "500", "VA BOSTON", "106", "CHEN,DAVID K", "M", "2760603", "666660606", "1000000606V310606", "PROVIDENCE", "RI"),
            List.of(new AllergyRecord("va-east", "500", "3106", "106", "IODINATED CONTRAST", "D", "SEVERE", "LARYNGEAL EDEMA", "3210815.0900")),
            List.of(), List.of(), List.of(), List.of(), List.of()));

    // 2. Ingest CHEN,DAVE at va-west (transposed SSN, no ICN) with Contrast CT order
    componentClient.forEventSourcedEntity("va-west-dfn-206")
        .method(PatientChartEntity::ingestSiteBatch)
        .invoke(new PatientChartEntity.BatchIngestCommand(
            new SiteIdentity("va-west", "501", "VA PALO ALTO", "206", "CHEN,DAVE", "M", "2760603", "666660660", "", "OAKLAND", "CA"),
            List.of(), List.of(), List.of(), List.of(),
            List.of(new OrderRecord("va-west", "501", "9206", "206", "CT ABDOMEN PELVIS WITH IV CONTRAST", "RA", "5", "3261203.1100")),
            List.of()));

    // 3. Launch durable MPI reconciliation workflow
    String wfId = "test-wf-chen";
    componentClient.forWorkflow(wfId)
        .method(MpiReconciliationWorkflow::start)
        .invoke(new MpiReconciliationWorkflow.StartRequest("va-west-dfn-206", "1000000606V310606"));

    Awaitility.await().atMost(10, SECONDS).untilAsserted(() -> {
      var st = componentClient.forWorkflow(wfId).method(MpiReconciliationWorkflow::getState).invoke();
      assertThat(st.status()).isEqualTo(MpiReconciliationWorkflow.Status.PENDING_REVIEW);
      assertThat(st.matchScore()).isGreaterThanOrEqualTo(0.85);
      assertThat(st.newlyRevealedSafetyAlerts()).isGreaterThanOrEqualTo(1);
    });

    // 4. Approve merge and verify atomic unification
    componentClient.forWorkflow(wfId)
        .method(MpiReconciliationWorkflow::approve)
        .invoke(new MpiReconciliationWorkflow.DecisionRequest("Dr. Hayden", "Verified transposed SSN with veteran"));

    Awaitility.await().atMost(10, SECONDS).untilAsserted(() -> {
      var st = componentClient.forWorkflow(wfId).method(MpiReconciliationWorkflow::getState).invoke();
      assertThat(st.status()).isEqualTo(MpiReconciliationWorkflow.Status.MERGED);
      var merged = componentClient.forEventSourcedEntity("1000000606V310606")
          .method(PatientChartEntity::getChart).invoke();
      assertThat(merged.sites()).containsExactly("va-east", "va-west");
      assertThat(merged.allergies()).hasSize(1);
      assertThat(merged.orders()).hasSize(1);
    });
  }

  @Test
  void clinicalSafetyAgentRespondsWithGroundedCitations() {
    mockLlmModel.fixedResponse(
        "CRITICAL_BLOCK: Do not prescribe Amoxicillin. Cited va-west Station 501 ^GMR(120.8,3001) PENICILLIN (SEVERE ANAPHYLAXIS).");

    var reply = componentClient.forAgent()
        .inSession("test-session-elena")
        .method(ClinicalSafetyAgent::ask)
        .invoke(new ClinicalSafetyAgent.ClinicalQuery("Can I prescribe Amoxicillin for Elena Veteran?"));

    assertThat(reply).contains("CRITICAL_BLOCK").contains("^GMR(120.8,3001)");
  }

  @Test
  void runtimeGuardrailBlocksUnmaskedSsnInputAndUncitedReplies() {
    // 1. ModelCallGuardrail blocks unmasked 9-digit SSN (dashed, bare, space, dot, Unicode en-dash) before model invocation
    for (String variant : List.of("666-11-0101", "123456789", "123 45 6789", "123.45.6789", "123\u201345\u20136789")) {
      var ssnReply = componentClient.forAgent()
          .inSession("test-guardrail-ssn-" + variant.hashCode())
          .method(ClinicalSafetyAgent::ask)
          .invoke(new ClinicalSafetyAgent.ClinicalQuery("Check patient SSN " + variant));
      assertThat(ssnReply).as("Guardrail must deny SSN variant: %s", variant).contains("PHI GUARDRAIL BLOCKED");
    }

    // 2. AgentResponseGuardrail blocks uncited clinical hallucinations
    mockLlmModel.fixedResponse("Sure, go ahead and give the patient whatever antibiotic looks fine.");
    var uncitedReply = componentClient.forAgent()
        .inSession("test-guardrail-uncited")
        .method(ClinicalSafetyAgent::ask)
        .invoke(new ClinicalSafetyAgent.ClinicalQuery("Is antibiotic safe?"));
    assertThat(uncitedReply).contains("GROUNDING GUARDRAIL BLOCKED");
  }
}
