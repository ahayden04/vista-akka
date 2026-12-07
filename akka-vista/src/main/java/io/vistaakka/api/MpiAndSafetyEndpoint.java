package io.vistaakka.api;

import akka.http.javadsl.model.StatusCodes;
import akka.javasdk.annotations.Acl;
import akka.javasdk.annotations.http.Get;
import akka.javasdk.annotations.http.HttpEndpoint;
import akka.javasdk.annotations.http.Post;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.http.AbstractHttpEndpoint;
import akka.javasdk.http.HttpException;
import akka.javasdk.timer.TimerScheduler;
import io.vistaakka.application.ClinicalSafetyAgent;
import io.vistaakka.application.HipaaAuditLogEntity;
import io.vistaakka.application.HipaaAuditView;
import io.vistaakka.application.MpiReconciliationWorkflow;
import io.vistaakka.application.MpiWorkflowsView;
import io.vistaakka.application.PatientChartEntity;
import io.vistaakka.application.PatientIndexView;
import io.vistaakka.application.SafetyAlertEntity;
import io.vistaakka.application.SafetyAlertsView;
import io.vistaakka.application.TaskManReplacementTimedAction;
import io.vistaakka.application.VistaPackageEntity;
import io.vistaakka.application.VistaPackageView;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import io.vistaakka.domain.FormularySafetyProvider;
import io.vistaakka.domain.MpiMatchEngine;
import io.vistaakka.domain.VistaPackageModels.PackageRecord;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * HTTP Endpoint for Federated MPI, Durable Duplicate-Patient Reconciliation Workflows,
 * Pluggable RxNorm/openFDA Safety Checks, Sovereign Local LLM Clinical Agent, TaskMan Timer, and 469-Package Ledger.
 */
@HttpEndpoint("/api")
@Acl(allow = @Acl.Matcher(principal = Acl.Principal.ALL))
public class MpiAndSafetyEndpoint extends AbstractHttpEndpoint {

  private final ComponentClient componentClient;
  private final TimerScheduler timerScheduler;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public MpiAndSafetyEndpoint(ComponentClient componentClient, TimerScheduler timerScheduler) {
    this.componentClient = componentClient;
    this.timerScheduler = timerScheduler;
  }

  public record OrderSafetyRequest(String canonicalPatientId, String proposedOrder) {}

  public record AgentAskRequest(String sessionId, String question) {}

  public record AgentAskResponse(
      String sessionId, String modelBackend, String reply, String traceparent, long akkaLatencyMs) {}

  public record TokenIssueRequest(String sub, String role, String station, String alg) {
    public TokenIssueRequest(String sub, String role, String station) {
      this(sub, role, station, "HS256");
    }
  }

  public record TokenIssueResponse(
      String token, String sub, String role, String station, String alg, long expiresInSeconds) {}

  public record AlertAckRequest(String note) {}

  public record DuplicateScanResult(int workflowsCreated, List<MpiReconciliationWorkflow.State> workflows) {}

  public record BatchRegisterRequest(List<VistaPackageEntity.RegisterCommand> packages) {}

  public record BatchParityItem(String id, VistaPackageEntity.ParityCommand parity) {}

  public record BatchParityRequest(List<BatchParityItem> items) {}

  // --- HIPAA RBAC Signed HS256 JWT Demo Persona Issuer ---

  private static final Set<String> DEMO_ISSUABLE_ROLES = Set.of(
      HipaaJwtAuth.ROLE_CLINICIAN,
      HipaaJwtAuth.ROLE_MPI_STEWARD,
      HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);

  @Get("/auth/jwks")
  public Map<String, Object> getJwks() {
    return HipaaJwtAuth.jwksDocument();
  }

  @Post("/auth/token")
  public TokenIssueResponse issueDemoToken(TokenIssueRequest req) {
    if (!HipaaJwtAuth.isDemoAuthEnabled()) {
      throw HttpException.error(StatusCodes.FORBIDDEN,
          "HIPAA RBAC: demo token issuer is disabled (VISTA_DEMO_AUTH_ENABLED=false)");
    }
    String role = (req == null || req.role() == null || req.role().isBlank())
        ? HipaaJwtAuth.ROLE_CLINICIAN
        : req.role().trim().toUpperCase();
    if (!DEMO_ISSUABLE_ROLES.contains(role)) {
      throw HttpException.error(StatusCodes.FORBIDDEN,
          "HIPAA RBAC: demo issuer refuses role '" + role + "' (allowed: " + DEMO_ISSUABLE_ROLES + ")");
    }
    String alg = (req == null || req.alg() == null || req.alg().isBlank())
        ? "HS256"
        : req.alg().trim().toUpperCase();
    if (!"HS256".equals(alg) && !"RS256".equals(alg)) {
      throw HttpException.error(StatusCodes.BAD_REQUEST,
          "HIPAA RBAC: unsupported alg '" + alg + "' (supported: HS256, RS256)");
    }
    String sub = (req == null || req.sub() == null || req.sub().isBlank())
        ? switch (role) {
            case HipaaJwtAuth.ROLE_MPI_STEWARD -> "steward.kim@va.gov";
            case HipaaJwtAuth.ROLE_STRANGLER_OPERATOR -> "sre.patel@va.gov";
            default -> "dr.chen@va.gov";
          }
        : req.sub();
    String station = (req == null || req.station() == null || req.station().isBlank()) ? "500" : req.station();
    long ttl = 86400L;
    String jwt = "RS256".equals(alg)
        ? HipaaJwtAuth.issueRs256Token(sub, role, station, ttl)
        : HipaaJwtAuth.issueToken(sub, role, station, ttl);
    return new TokenIssueResponse(jwt, sub, role, station, alg, ttl);
  }

  // --- Immutable HIPAA 45 CFR § 164.312(b) Audit Ledger ---

  @Get("/audit/events")
  public HipaaAuditView.AuditEventList listAuditEvents() {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    return componentClient.forView().method(HipaaAuditView::getRecentEvents).invoke();
  }

  private void recordAudit(
      HipaaJwtAuth.PrincipalClaims claims, String action, String resourceId, String summary) {
    String tp = requestContext().requestHeader("traceparent").map(h -> h.value()).orElse("");
    String auditId = "audit-" + UUID.randomUUID();
    componentClient.forEventSourcedEntity(auditId)
        .method(HipaaAuditLogEntity::record)
        .invoke(new HipaaAuditLogEntity.RecordAuditCommand(
            claims.sub(), claims.role(), claims.station(), action, resourceId, "ALLOW", tp, summary));
  }

  // --- Federated MPI ---

  @Get("/mpi/patients")
  public PatientIndexView.PatientSummaries listActivePatients() {
    return componentClient.forView().method(PatientIndexView::getActivePatients).invoke();
  }

  @Get("/mpi/chart/{canonicalId}")
  public UnifiedChart getUnifiedChart(String canonicalId) {
    return componentClient.forEventSourcedEntity(canonicalId)
        .method(PatientChartEntity::getChart).invoke();
  }

  @Post("/mpi/scan-duplicates")
  public DuplicateScanResult scanAndLaunchDuplicateWorkflows() {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_MPI_STEWARD, HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    var active = componentClient.forView().method(PatientIndexView::getActivePatients).invoke().patients();
    List<MpiReconciliationWorkflow.State> created = new ArrayList<>();

    for (int i = 0; i < active.size(); i++) {
      for (int j = i + 1; j < active.size(); j++) {
        var a = active.get(i).fullChart();
        var b = active.get(j).fullChart();
        var match = MpiMatchEngine.score(a, b);
        if (match.score() >= 0.70) {
          // Prefer patient with real national ICN (starts with 1000) as target
          String targetId = a.icn().startsWith("1000") ? a.canonicalId() : b.canonicalId();
          String sourceId = targetId.equals(a.canonicalId()) ? b.canonicalId() : a.canonicalId();
          String wfId = "mpi-dup-" + sanitize(sourceId) + "-to-" + sanitize(targetId);
          var st = componentClient.forWorkflow(wfId)
              .method(MpiReconciliationWorkflow::start)
              .invoke(new MpiReconciliationWorkflow.StartRequest(sourceId, targetId));
          created.add(st);
        }
      }
    }
    return new DuplicateScanResult(created.size(), created);
  }

  @Get("/mpi/workflows")
  public MpiWorkflowsView.WorkflowList listWorkflows() {
    return componentClient.forView().method(MpiWorkflowsView::getAll).invoke();
  }

  @Post("/mpi/workflows/{workflowId}/approve")
  public MpiReconciliationWorkflow.State approveMerge(
      String workflowId, MpiReconciliationWorkflow.DecisionRequest req) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_MPI_STEWARD);
    var auditedReq = new MpiReconciliationWorkflow.DecisionRequest(
        claims.sub(), req == null || req.notes() == null ? "Approved by " + claims.sub() : req.notes());
    var res = componentClient.forWorkflow(workflowId)
        .method(MpiReconciliationWorkflow::approve)
        .invoke(auditedReq);
    recordAudit(claims, "MPI_MERGE_APPROVE", workflowId, auditedReq.notes());
    return res;
  }

  @Post("/mpi/workflows/{workflowId}/reject")
  public MpiReconciliationWorkflow.State rejectMerge(
      String workflowId, MpiReconciliationWorkflow.DecisionRequest req) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_MPI_STEWARD);
    var auditedReq = new MpiReconciliationWorkflow.DecisionRequest(
        claims.sub(), req == null || req.notes() == null ? "Rejected by " + claims.sub() : req.notes());
    var res = componentClient.forWorkflow(workflowId)
        .method(MpiReconciliationWorkflow::reject)
        .invoke(auditedReq);
    recordAudit(claims, "MPI_MERGE_REJECT", workflowId, auditedReq.notes());
    return res;
  }

  // --- Closed-Loop Reactive Safety Inbox (SafetyAlertEntity + SafetyAlertsView) ---

  @Get("/safety/alerts")
  public SafetyAlertsView.AlertList listSafetyAlerts() {
    return componentClient.forView().method(SafetyAlertsView::getAllAlerts).invoke();
  }

  @Post("/safety/alerts/{alertId}/acknowledge")
  public SafetyAlertEntity.AlertState acknowledgeSafetyAlert(String alertId, AlertAckRequest req) {
    var claims = HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN);
    String note = req == null ? "Reviewed by clinician" : req.note();
    var res = componentClient.forEventSourcedEntity(alertId)
        .method(SafetyAlertEntity::acknowledge)
        .invoke(new SafetyAlertEntity.AcknowledgeCommand(claims.sub(), note));
    recordAudit(claims, "SAFETY_ALERT_ACKNOWLEDGE", alertId, note);
    return res;
  }

  // --- Pluggable RxNorm / openFDA Clinical Safety ---

  @Post("/safety/check-order")
  public FormularySafetyProvider.SafetyEvaluation checkOrder(OrderSafetyRequest req) {
    var chart = componentClient.forEventSourcedEntity(req.canonicalPatientId())
        .method(PatientChartEntity::getChart).invoke();
    return safetyProvider.evaluateOrder(chart, req.proposedOrder());
  }

  @Get("/safety/audit/{canonicalId}")
  public FormularySafetyProvider.SafetyEvaluation auditChart(String canonicalId) {
    var chart = componentClient.forEventSourcedEntity(canonicalId)
        .method(PatientChartEntity::getChart).invoke();
    return safetyProvider.auditActiveMedications(chart);
  }

  // --- Sovereign On-Prem Clinical Safety Agent (Local LLM DeepSeek-V4.1-Flash) ---

  @Post("/agent/ask")
  public AgentAskResponse askClinicalAgent(AgentAskRequest req) {
    long t0 = System.nanoTime();
    String tp = requestContext().requestHeader("traceparent").map(h -> h.value()).orElse(
        "00-" + UUID.randomUUID().toString().replace("-", "") + "-"
            + UUID.randomUUID().toString().replace("-", "").substring(0, 16) + "-01");
    String sessionId = (req.sessionId() == null || req.sessionId().isBlank())
        ? UUID.randomUUID().toString()
        : req.sessionId();
    String reply = componentClient.forAgent()
        .inSession(sessionId)
        .method(ClinicalSafetyAgent::ask)
        .invoke(new ClinicalSafetyAgent.ClinicalQuery(req.question()));
    long ms = (System.nanoTime() - t0) / 1_000_000L;
    return new AgentAskResponse(sessionId, "local-llm/deepseek-v4.1-flash (sovereign on-prem)", reply, tp, ms);
  }

  // --- TaskMan (ZTM) Replacement Timer ---

  @Post("/timers/schedule-safety-sweep")
  public Map<String, String> scheduleSafetySweep() {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_CLINICIAN, HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    String triggerId = "sweep-" + UUID.randomUUID().toString().substring(0, 8);
    timerScheduler.createSingleTimer(
        "taskman-safety-sweep-" + triggerId,
        Duration.ofSeconds(1),
        componentClient.forTimedAction()
            .method(TaskManReplacementTimedAction::runScheduledSafetySweep)
            .deferred(triggerId));
    return Map.of("status", "SCHEDULED", "triggerId", triggerId, "replaces", "VistA TaskMan (ZTM)");
  }

  // --- 100% ^DIC(9.4) Package Estate Parity Ledger ---

  @Get("/packages")
  public VistaPackageView.PackageRows listPackages() {
    return componentClient.forView().method(VistaPackageView::getAll).invoke();
  }

  @Get("/packages/{id}")
  public PackageRecord getPackage(String id) {
    return componentClient.forEventSourcedEntity(id).method(VistaPackageEntity::get).invoke();
  }

  @Post("/packages/register-batch")
  public int registerPackages(BatchRegisterRequest req) {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    int count = 0;
    for (var cmd : req.packages()) {
      String id = sanitize(cmd.prefix() + "-" + cmd.ien());
      componentClient.forEventSourcedEntity(id).method(VistaPackageEntity::register).invoke(cmd);
      count++;
    }
    return count;
  }

  @Post("/packages/parity-batch")
  public int recordParityBatch(BatchParityRequest req) {
    HipaaJwtAuth.requireAnyRole(requestContext(), HipaaJwtAuth.ROLE_STRANGLER_OPERATOR);
    int count = 0;
    for (var item : req.items()) {
      componentClient.forEventSourcedEntity(item.id())
          .method(VistaPackageEntity::recordParity)
          .invoke(item.parity());
      count++;
    }
    return count;
  }

  private static String sanitize(String s) {
    return s.toLowerCase().replaceAll("[^a-z0-9-]+", "-").replaceAll("^-|-$", "");
  }
}
