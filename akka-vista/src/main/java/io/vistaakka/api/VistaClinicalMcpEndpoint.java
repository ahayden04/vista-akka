package io.vistaakka.api;

import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.Description;
import akka.javasdk.annotations.mcp.McpEndpoint;
import akka.javasdk.annotations.mcp.McpTool;
import akka.javasdk.client.ComponentClient;
import io.vistaakka.application.MpiWorkflowsView;
import io.vistaakka.application.PatientChartEntity;
import io.vistaakka.application.PatientIndexView;
import io.vistaakka.application.VistaPackageView;
import io.vistaakka.domain.FormularySafetyProvider;
import java.util.List;
import java.util.Map;

/**
 * MCP Endpoint (/mcp) exposing grounded cross-hospital VistA -> Akka clinical tools
 * to external AI agents and clinician copilots.
 */
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
@McpEndpoint(serverName = "vista-akka-clinical", serverVersion = "1.0.0")
public class VistaClinicalMcpEndpoint {

  private final ComponentClient componentClient;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public VistaClinicalMcpEndpoint(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  public record MaskedChartSummary(
      String canonicalId,
      String icn,
      String primaryName,
      String dobFm,
      String maskedSsn,
      List<String> sites,
      int allergyCount,
      int medicationCount,
      int labCount,
      int orderCount,
      int noteCount) {}

  @McpTool(
      name = "get_unified_patient_chart",
      description = "Fetch a veteran's federated cross-hospital clinical chart summary (masked SSN) across va-east, va-west, and va-south")
  public MaskedChartSummary getUnifiedPatientChart(
      @Description("Canonical patient ID or national ICN (e.g. 1000000101V420101)") String canonicalPatientId) {
    var c = componentClient.forEventSourcedEntity(canonicalPatientId)
        .method(PatientChartEntity::getChart).invoke();
    return new MaskedChartSummary(
        c.canonicalId(), c.icn(), c.primaryName(), c.dobFm(), c.maskedSsn(),
        c.sites(), c.allergies().size(), c.medications().size(),
        c.labs().size(), c.orders().size(), c.notes().size());
  }

  @McpTool(
      name = "check_order_safety",
      description = "Evaluate a proposed medication or contrast order against cross-site allergies & active meds using open RxNorm/openFDA rules")
  public FormularySafetyProvider.SafetyEvaluation checkOrderSafety(
      @Description("Canonical patient ID or ICN") String canonicalPatientId,
      @Description("Proposed order or drug text (e.g. AMOXICILLIN 500MG CAP)") String proposedOrder) {
    var c = componentClient.forEventSourcedEntity(canonicalPatientId)
        .method(PatientChartEntity::getChart).invoke();
    return safetyProvider.evaluateOrder(c, proposedOrder);
  }

  @McpTool(
      name = "list_mpi_duplicate_workflows",
      description = "List cross-hospital fuzzy-duplicate patient reconciliation workflows and their match evidence")
  public MpiWorkflowsView.WorkflowList listMpiDuplicateWorkflows() {
    return componentClient.forView().method(MpiWorkflowsView::getAll).invoke();
  }

  @McpTool(
      name = "get_migration_parity_summary",
      description = "Get live parity counts across all ^DIC(9.4) VistA packages tracked in the Akka modernization ledger")
  public Map<String, Integer> getMigrationParitySummary() {
    var all = componentClient.forView().method(VistaPackageView::getAll).invoke().packages();
    int verified = 0, platformReplaced = 0, stubRetired = 0, pending = 0;
    for (var p : all) {
      switch (p.parityStatus()) {
        case "VERIFIED" -> verified++;
        case "PLATFORM_REPLACED" -> platformReplaced++;
        case "STUB_RETIRED" -> stubRetired++;
        default -> pending++;
      }
    }
    return Map.of(
        "total_packages", all.size(),
        "verified", verified,
        "platform_replaced", platformReplaced,
        "stub_retired", stubRetired,
        "pending", pending);
  }
}
