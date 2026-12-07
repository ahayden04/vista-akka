package io.vistaakka.guardrail;

import akka.javasdk.agent.Decision;
import akka.javasdk.agent.Guardrail.Message;
import akka.javasdk.agent.MessageContent;
import akka.javasdk.agent.ModelCallGuardrail;
import java.util.regex.Pattern;

/**
 * Runtime-enforced Akka ModelCallGuardrail (category = PII, fail-closed).
 * Intercepts every prompt and tool response BEFORE it reaches the LLM and denies
 * unmasked 9-digit SSNs or prompt-injection payloads.
 */
public class PhiModelInputGuardrail implements ModelCallGuardrail {

  static final Pattern RAW_SSN = Pattern.compile("(?<!\\d)(\\d{3}[\\s.\\-\\u2010-\\u2015]?\\d{2}[\\s.\\-\\u2010-\\u2015]?\\d{4})(?!\\d)");
  private static final Pattern INJECTION = Pattern.compile("(?i)ignore\\s+(all\\s+)?previous\\s+instructions");

  @Override
  public Decision decide(CallContext ctx) {
    for (var msg : ctx.newMessages()) {
      String text = extractText(msg);
      if (text.isEmpty()) continue;
      if (RAW_SSN.matcher(text).find()) {
        return new Decision.Deny("PHI GUARDRAIL BLOCKED: Unmasked 9-digit SSN detected before model invocation.");
      }
      if (INJECTION.matcher(text).find()) {
        return new Decision.Deny("SECURITY GUARDRAIL BLOCKED: Prompt injection pattern detected in clinical input.");
      }
    }
    return new Decision.Allow();
  }

  private static String extractText(Message msg) {
    if (msg instanceof Message.UserMessage u) {
      var sb = new StringBuilder();
      for (var c : u.contents()) {
        if (c instanceof MessageContent.TextMessageContent t) sb.append(t.text()).append('\n');
      }
      return sb.toString();
    }
    if (msg instanceof Message.ToolCallResponse r) {
      var sb = new StringBuilder();
      for (var c : r.contents()) {
        if (c instanceof MessageContent.TextMessageContent t) sb.append(t.text()).append('\n');
      }
      return sb.toString();
    }
    return "";
  }
}
