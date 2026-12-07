package io.vistaakka.guardrail;

import akka.javasdk.agent.AgentResponseGuardrail;
import akka.javasdk.agent.Decision;
import java.util.regex.Pattern;

/**
 * Runtime-enforced Akka AgentResponseGuardrail (Verify-style grounded clinical output check).
 * Denies any final agent response that leaks an unmasked 9-digit SSN or makes clinical claims
 * without an explicit VA/IHS FileMan, Station, or RxNorm citation.
 */
public class ClinicalGroundingResponseGuardrail implements AgentResponseGuardrail {

  static final Pattern RAW_SSN = Pattern.compile("(?<!\\d)(\\d{3}[\\s.\\-\\u2010-\\u2015]?\\d{2}[\\s.\\-\\u2010-\\u2015]?\\d{4})(?!\\d)");
  private static final Pattern GROUNDED_CITATION = Pattern.compile(
      "(\\^GMR|\\^PSRX|\\^OR\\(|\\^TIU|\\^LR|\\^AUPN|\\^DPT|Station\\s+\\d{3}|RxCUI:|va-east|va-west|va-south|ihs-navajo|No matching|unavailable)",
      Pattern.CASE_INSENSITIVE);

  @Override
  public Decision decide(CallContext ctx) {
    String reply = ctx.reply().text();
    if (reply == null || reply.isBlank()) {
      return new Decision.Deny("GROUNDING GUARDRAIL BLOCKED: Empty clinical response.");
    }
    if (RAW_SSN.matcher(reply).find()) {
      return new Decision.Deny("PHI GUARDRAIL BLOCKED: Agent response attempted to disclose an unmasked 9-digit SSN.");
    }
    if (!GROUNDED_CITATION.matcher(reply).find()) {
      return new Decision.Deny(
          "GROUNDING GUARDRAIL BLOCKED: Clinical reply lacked an auditable FileMan global (^GMR/^PSRX/^TIU/^AUPN), VA/IHS Station, or RxNorm citation.");
    }
    return new Decision.Allow();
  }
}
