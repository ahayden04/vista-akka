package io.vistaakka.application;

import akka.javasdk.annotations.Component;
import akka.javasdk.annotations.Consume;
import akka.javasdk.client.ComponentClient;
import akka.javasdk.consumer.Consumer;
import io.vistaakka.domain.ClinicalModels.UnifiedChart;
import io.vistaakka.domain.FormularySafetyProvider;
import io.vistaakka.domain.PatientChartEvent;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Closed-loop Reactive Akka Consumer listening to persisted PatientChartEntity events:
 * 1. Evaluates cross-site drug-allergy and drug-drug hazards via pluggable OpenRxNormSafetyProvider.
 * 2. Persists every triggered hazard into durable SafetyAlertEntity (projected to SafetyAlertsView).
 * 3. On CRITICAL_BLOCK hazards, autonomously invokes the guardrail-protected Sovereign ClinicalSafetyAgent
 *    to attach a grounded clinician triage brief (with deterministic fallback if offline).
 */
@Component(id = "safety-alert-consumer")
@Consume.FromEventSourcedEntity(PatientChartEntity.class)
public class SafetyAlertConsumer extends Consumer {

  private static final Logger logger = LoggerFactory.getLogger(SafetyAlertConsumer.class);
  private final ComponentClient componentClient;
  private final FormularySafetyProvider safetyProvider = new FormularySafetyProvider.OpenRxNormSafetyProvider();

  public SafetyAlertConsumer(ComponentClient componentClient) {
    this.componentClient = componentClient;
  }

  public Effect onEvent(PatientChartEvent event) {
    String patientId = messageContext().eventSubject().orElse("");
    if (patientId.isBlank()) {
      return effects().ignore();
    }
    return switch (event) {
      case PatientChartEvent.MedicationRecorded med -> {
        var chart = componentClient.forEventSourcedEntity(patientId)
            .method(PatientChartEntity::getChart).invoke();
        var eval = safetyProvider.evaluateOrder(chart, med.medication().drug());
        persistAndTriage(patientId, chart, "MedicationRecorded", med.medication().drug(), eval);
        yield effects().done();
      }
      case PatientChartEvent.OrderPlaced ord -> {
        var chart = componentClient.forEventSourcedEntity(patientId)
            .method(PatientChartEntity::getChart).invoke();
        var eval = safetyProvider.evaluateOrder(chart, ord.order().text());
        persistAndTriage(patientId, chart, "OrderPlaced", ord.order().text(), eval);
        yield effects().done();
      }
      case PatientChartEvent.PatientAbsorbed absorbed -> {
        var chart = componentClient.forEventSourcedEntity(patientId)
            .method(PatientChartEntity::getChart).invoke();
        var eval = safetyProvider.auditActiveMedications(chart);
        persistAndTriage(patientId, chart, "PatientAbsorbed:" + absorbed.sourceCanonicalId(),
            "Post-Merge Medication Audit", eval);
        yield effects().done();
      }
      default -> effects().ignore();
    };
  }

  private void persistAndTriage(
      String patientId,
      UnifiedChart chart,
      String triggerEvent,
      String proposedItem,
      FormularySafetyProvider.SafetyEvaluation eval) {
    if (eval == null || eval.alerts() == null || eval.alerts().isEmpty()) {
      return;
    }
    for (var alert : eval.alerts()) {
      String citation = alert.sourceSite() + " Station " + alert.sourceStation() + " " + alert.filemanCitation();
      String msg = alert.conflictingFact() + " — " + alert.recommendation();
      String alertId = deterministicAlertId(patientId, triggerEvent, proposedItem, citation);
      logger.warn("[CLOSED-LOOP SAFETY ALERT] id={} patient={} ({}) severity={} item={} citation={}",
          alertId, patientId, chart.primaryName(), alert.severity(), proposedItem, citation);

      var state = componentClient.forEventSourcedEntity(alertId)
          .method(SafetyAlertEntity::recordAlert)
          .invoke(new SafetyAlertEntity.RecordAlertCommand(
              patientId,
              chart.primaryName(),
              triggerEvent,
              proposedItem,
              alert.severity(),
              alert.category(),
              citation,
              msg));

      // Closed-loop autonomous agentic triage on CRITICAL alerts (only once per alertId)
      boolean isCritical = alert.severity() != null && alert.severity().toUpperCase().contains("CRITICAL");
      if (isCritical && (state.triageBrief() == null || state.triageBrief().isBlank())) {
        String brief;
        String backend = "local-llm/deepseek-v4.1-flash (autonomous-consumer)";
        try {
          String prompt = String.format(
              "AUTONOMOUS SAFETY ALERT TRIAGE: Patient %s (canonicalId=%s) had %s for '%s' triggering %s (%s). "
                  + "Provide a concise 3-bullet clinician triage brief citing exact facility and FileMan IEN.",
              chart.primaryName(), patientId, triggerEvent, proposedItem, alert.severity(), citation);
          brief = componentClient.forAgent()
              .inSession("auto-triage-" + alertId)
              .method(ClinicalSafetyAgent::ask)
              .invoke(new ClinicalSafetyAgent.ClinicalQuery(prompt));
        } catch (Exception ex) {
          backend = "deterministic-fallback";
          brief = "CRITICAL_BLOCK — Hold '" + proposedItem + "' immediately. Grounded evidence: "
              + citation + ". " + msg;
        }
        componentClient.forEventSourcedEntity(alertId)
            .method(SafetyAlertEntity::attachTriageBrief)
            .invoke(new SafetyAlertEntity.AttachBriefCommand(brief, backend));
      }
    }
  }

  private static String deterministicAlertId(String patientId, String trigger, String item, String citation) {
    try {
      MessageDigest md = MessageDigest.getInstance("SHA-256");
      byte[] hash = md.digest((patientId + "|" + trigger + "|" + item + "|" + citation).getBytes(StandardCharsets.UTF_8));
      return "alert-" + HexFormat.of().formatHex(hash, 0, 8);
    } catch (Exception ex) {
      return "alert-" + Math.abs((patientId + trigger + item).hashCode());
    }
  }
}
