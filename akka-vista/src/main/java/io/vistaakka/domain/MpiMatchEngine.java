package io.vistaakka.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Pure domain probabilistic Master Patient Index (MPI) duplicate-patient scorer.
 * Detects nickname matches (BOB <-> ROBERT, DAVE <-> DAVID), hyphenated surname splits,
 * exact DOB matches, and exact or single-transposition SSN collisions.
 */
public final class MpiMatchEngine {
  private MpiMatchEngine() {}

  private static final Map<String, String> NICKNAMES = Map.ofEntries(
      Map.entry("BOB", "ROBERT"),
      Map.entry("ROB", "ROBERT"),
      Map.entry("BOBBY", "ROBERT"),
      Map.entry("DAVE", "DAVID"),
      Map.entry("DAVEY", "DAVID"),
      Map.entry("BILL", "WILLIAM"),
      Map.entry("WILL", "WILLIAM"),
      Map.entry("MIKE", "MICHAEL"),
      Map.entry("JIM", "JAMES"),
      Map.entry("TOM", "THOMAS"),
      Map.entry("ELIZ", "ELIZABETH"),
      Map.entry("LIZ", "ELIZABETH"),
      Map.entry("BETH", "ELIZABETH")
  );

  public record MatchScore(
      String leftId,
      String rightId,
      double score,
      String confidence,
      List<String> evidence) {}

  public static MatchScore score(ClinicalModels.UnifiedChart a, ClinicalModels.UnifiedChart b) {
    if (a.canonicalId().equals(b.canonicalId())) {
      return new MatchScore(a.canonicalId(), b.canonicalId(), 0.0, "SELF", List.of());
    }
    double points = 0.0;
    List<String> evidence = new ArrayList<>();

    // 1. DOB comparison (strong anchor)
    if (!blank(a.dobFm()) && a.dobFm().equals(b.dobFm())) {
      points += 0.30;
      evidence.add("Exact FileMan DOB match (" + a.dobFm() + ")");
    }

    // 2. Sex comparison
    if (!blank(a.sex()) && a.sex().equalsIgnoreCase(b.sex())) {
      points += 0.05;
    }

    // 3. SSN comparison (exact vs adjacent transposition / 1-char edit)
    if (!blank(a.ssn()) && !blank(b.ssn())) {
      if (a.ssn().equals(b.ssn())) {
        points += 0.40;
        evidence.add("Exact 9-digit SSN match (***-**-" + tail4(a.ssn()) + ")");
      } else if (isAdjacentTransposition(a.ssn(), b.ssn())) {
        points += 0.32;
        evidence.add("SSN adjacent-digit transposition detected (***-**-" + tail4(a.ssn())
            + " vs ***-**-" + tail4(b.ssn()) + ")");
      } else if (hammingDistance(a.ssn(), b.ssn()) == 1) {
        points += 0.25;
        evidence.add("SSN 1-digit typo distance");
      }
    }

    // 4. Name comparison (VistA format: LAST,FIRST MIDDLE)
    String[] na = splitName(a.primaryName());
    String[] nb = splitName(b.primaryName());
    if (!blank(na[0]) && !blank(nb[0])) {
      if (na[0].equals(nb[0])) {
        points += 0.15;
        evidence.add("Exact surname match (" + na[0] + ")");
      } else if (surnameTokenOverlap(na[0], nb[0])) {
        points += 0.12;
        evidence.add("Hyphenated/compound surname overlap (" + na[0] + " ~ " + nb[0] + ")");
      }
    }
    if (!blank(na[1]) && !blank(nb[1])) {
      String fa = canonicalFirst(na[1]);
      String fb = canonicalFirst(nb[1]);
      if (na[1].equals(nb[1])) {
        points += 0.10;
        evidence.add("Exact given name match (" + na[1] + ")");
      } else if (fa.equals(fb)) {
        points += 0.09;
        evidence.add("Nickname/canonical given-name match (" + na[1] + " <-> " + nb[1] + ")");
      }
    }

    double clamped = Math.min(1.0, Math.round(points * 100.0) / 100.0);
    String conf = clamped >= 0.85 ? "HIGH" : (clamped >= 0.70 ? "MEDIUM" : "LOW");
    return new MatchScore(a.canonicalId(), b.canonicalId(), clamped, conf, List.copyOf(evidence));
  }

  private static String[] splitName(String full) {
    if (full == null) return new String[]{"", ""};
    String[] parts = full.toUpperCase().split(",", 2);
    String last = parts[0].trim();
    String first = parts.length > 1 ? parts[1].trim().split("\\s+")[0] : "";
    return new String[]{last, first};
  }

  private static String canonicalFirst(String first) {
    return NICKNAMES.getOrDefault(first, first);
  }

  private static boolean surnameTokenOverlap(String a, String b) {
    Set<String> ta = Set.of(a.split("[-\\s]+"));
    for (String tok : b.split("[-\\s]+")) {
      if (tok.length() >= 3 && ta.contains(tok)) return true;
    }
    return false;
  }

  private static boolean isAdjacentTransposition(String a, String b) {
    if (a.length() != b.length()) return false;
    List<Integer> diffs = new ArrayList<>();
    for (int i = 0; i < a.length(); i++) {
      if (a.charAt(i) != b.charAt(i)) diffs.add(i);
    }
    return diffs.size() == 2
        && diffs.get(1) == diffs.get(0) + 1
        && a.charAt(diffs.get(0)) == b.charAt(diffs.get(1))
        && a.charAt(diffs.get(1)) == b.charAt(diffs.get(0));
  }

  private static int hammingDistance(String a, String b) {
    if (a.length() != b.length()) return 99;
    int d = 0;
    for (int i = 0; i < a.length(); i++) {
      if (a.charAt(i) != b.charAt(i)) d++;
    }
    return d;
  }

  private static boolean blank(String s) {
    return s == null || s.isBlank();
  }

  private static String tail4(String s) {
    return s.length() >= 4 ? s.substring(s.length() - 4) : "****";
  }
}
