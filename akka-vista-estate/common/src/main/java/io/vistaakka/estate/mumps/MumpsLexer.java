package io.vistaakka.estate.mumps;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Low-level MUMPS lexical cursor, canonical number coercion, and pattern matching (? / '?) utilities.
 */
public final class MumpsLexer {

  public final String src;
  public final int len;
  public int pos;

  public MumpsLexer(String src) {
    this.src = src == null ? "" : src;
    this.len = this.src.length();
    this.pos = 0;
  }

  public MumpsLexer(String src, int pos) {
    this.src = src == null ? "" : src;
    this.len = this.src.length();
    this.pos = pos;
  }

  public boolean eof() {
    return pos >= len;
  }

  public char peek() {
    return pos < len ? src.charAt(pos) : '\0';
  }

  public char peek(int offset) {
    int p = pos + offset;
    return (p >= 0 && p < len) ? src.charAt(p) : '\0';
  }

  public char next() {
    return pos < len ? src.charAt(pos++) : '\0';
  }

  public void skipSpaces() {
    while (pos < len && (src.charAt(pos) == ' ' || src.charAt(pos) == '\t')) {
      pos++;
    }
  }

  public boolean atCommandTerminator() {
    if (pos >= len) return true;
    char c = src.charAt(pos);
    return c == ' ' || c == '\t' || c == ';';
  }

  /** Read a MUMPS quoted string literal starting at '"' with "" escaped quotes. */
  public String readStringLiteral() {
    if (peek() != '"') return "";
    pos++; // skip opening "
    StringBuilder sb = new StringBuilder();
    while (pos < len) {
      char c = src.charAt(pos++);
      if (c == '"') {
        if (pos < len && src.charAt(pos) == '"') {
          sb.append('"');
          pos++;
        } else {
          break;
        }
      } else {
        sb.append(c);
      }
    }
    return sb.toString();
  }

  /** Read a MUMPS identifier (may start with % and contain letters/digits). */
  public String readIdent() {
    int start = pos;
    if (pos < len && (isIdentStart(src.charAt(pos)))) {
      pos++;
      while (pos < len && isIdentPart(src.charAt(pos))) {
        pos++;
      }
    }
    return src.substring(start, pos);
  }

  /** Read a MUMPS label (may be numeric like "10" or alphanumeric like "EN1"). */
  public String readLabel() {
    int start = pos;
    if (pos < len && (isIdentPart(src.charAt(pos)) || src.charAt(pos) == '%')) {
      pos++;
      while (pos < len && isIdentPart(src.charAt(pos))) {
        pos++;
      }
    }
    return src.substring(start, pos);
  }

  /** Read a MUMPS numeric literal (e.g. 42, 3.14, .5, 1E-3). */
  public String readNumberLiteral() {
    int start = pos;
    boolean hasDot = false;
    while (pos < len) {
      char c = src.charAt(pos);
      if (c >= '0' && c <= '9') {
        pos++;
      } else if (c == '.' && !hasDot) {
        hasDot = true;
        pos++;
      } else {
        break;
      }
    }
    if (pos < len && (src.charAt(pos) == 'E' || src.charAt(pos) == 'e')) {
      int save = pos;
      pos++;
      if (pos < len && (src.charAt(pos) == '+' || src.charAt(pos) == '-')) pos++;
      int digStart = pos;
      while (pos < len && src.charAt(pos) >= '0' && src.charAt(pos) <= '9') pos++;
      if (pos == digStart) pos = save;
    }
    return src.substring(start, pos);
  }

  /** Scan balanced (...) raw text without evaluating, advancing past closing ')'. */
  public String readBalancedParens() {
    if (peek() != '(') return "";
    int start = pos;
    int depth = 0;
    boolean inQ = false;
    while (pos < len) {
      char c = src.charAt(pos++);
      if (inQ) {
        if (c == '"') {
          if (pos < len && src.charAt(pos) == '"') pos++;
          else inQ = false;
        }
      } else {
        if (c == '"') inQ = true;
        else if (c == '(') depth++;
        else if (c == ')') {
          depth--;
          if (depth == 0) break;
        }
      }
    }
    return src.substring(start, pos);
  }

  public static boolean isIdentStart(char c) {
    return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || c == '%';
  }

  public static boolean isIdentPart(char c) {
    return (c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') || (c >= '0' && c <= '9');
  }

  // ==================== MUMPS Number & Truth Coercion ====================

  /** ANSI MUMPS leading-numeric coercion (e.g. "123ABC" -> 123, "" -> 0, "--5" -> 5, ".5" -> 0.5). */
  public static double toNum(String s) {
    if (s == null || s.isEmpty()) return 0.0;
    int i = 0;
    int n = s.length();
    int sign = 1;
    while (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
      if (s.charAt(i) == '-') sign = -sign;
      i++;
    }
    int start = i;
    boolean hasDot = false;
    boolean hasDigit = false;
    while (i < n) {
      char c = s.charAt(i);
      if (c >= '0' && c <= '9') {
        hasDigit = true;
        i++;
      } else if (c == '.' && !hasDot) {
        hasDot = true;
        i++;
      } else {
        break;
      }
    }
    if (!hasDigit) return 0.0;
    if (i < n && (s.charAt(i) == 'E' || s.charAt(i) == 'e')) {
      int save = i;
      i++;
      if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) i++;
      int ds = i;
      while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') i++;
      if (i == ds) i = save;
    }
    try {
      double v = Double.parseDouble(s.substring(start, i)) * sign;
      return v == -0.0 ? 0.0 : v;
    } catch (NumberFormatException ex) {
      return 0.0;
    }
  }

  public static boolean toBool(String s) {
    return toNum(s) != 0.0;
  }

  public static String fromBool(boolean b) {
    return b ? "1" : "0";
  }

  /** Format a number in canonical MUMPS representation (e.g. 0 -> "0", 1.0 -> "1", 0.5 -> ".5", -0.5 -> "-.5"). */
  public static String numToStr(double d) {
    if (Double.isNaN(d) || Double.isInfinite(d) || d == 0.0) return "0";
    if (d == Math.rint(d) && Math.abs(d) < 1e15) {
      return Long.toString((long) d);
    }
    BigDecimal bd = BigDecimal.valueOf(d).round(new java.math.MathContext(15, java.math.RoundingMode.HALF_UP)).stripTrailingZeros();
    String s = bd.toPlainString();
    if (s.startsWith("0.")) return s.substring(1);
    if (s.startsWith("-0.")) return "-" + s.substring(2);
    return s;
  }

  // ==================== MUMPS Pattern Matching (? / '?) ====================

  private record PatAtom(int min, int max, String codes, String literal, List<List<PatAtom>> alts) {}

  public static boolean matchPattern(String input, String pattern) {
    if (input == null) input = "";
    if (pattern == null || pattern.isEmpty()) return input.isEmpty();
    try {
      List<PatAtom> atoms = parsePattern(pattern, new int[]{0}, false);
      return matchSeq(input, 0, atoms, 0, new Boolean[input.length() + 1][atoms.size() + 1]);
    } catch (Exception ex) {
      return false;
    }
  }

  private static List<PatAtom> parsePattern(String p, int[] idx, boolean inAlt) {
    List<PatAtom> list = new ArrayList<>();
    int n = p.length();
    while (idx[0] < n) {
      char c = p.charAt(idx[0]);
      if (inAlt && (c == ',' || c == ')')) break;
      // Parse repeat count: N, .N, N., N.M, .
      int min = 0;
      int max = Integer.MAX_VALUE;
      int startNum = idx[0];
      while (idx[0] < n && p.charAt(idx[0]) >= '0' && p.charAt(idx[0]) <= '9') idx[0]++;
      String minStr = p.substring(startNum, idx[0]);
      if (idx[0] < n && p.charAt(idx[0]) == '.') {
        idx[0]++;
        min = minStr.isEmpty() ? 0 : Integer.parseInt(minStr);
        int maxStart = idx[0];
        while (idx[0] < n && p.charAt(idx[0]) >= '0' && p.charAt(idx[0]) <= '9') idx[0]++;
        String maxStr = p.substring(maxStart, idx[0]);
        max = maxStr.isEmpty() ? Integer.MAX_VALUE : Integer.parseInt(maxStr);
      } else if (!minStr.isEmpty()) {
        min = Integer.parseInt(minStr);
        max = min;
      } else {
        break;
      }
      if (idx[0] >= n) break;
      char next = p.charAt(idx[0]);
      if (next == '"') {
        idx[0]++;
        StringBuilder lit = new StringBuilder();
        while (idx[0] < n) {
          char ch = p.charAt(idx[0]++);
          if (ch == '"') {
            if (idx[0] < n && p.charAt(idx[0]) == '"') {
              lit.append('"');
              idx[0]++;
            } else break;
          } else lit.append(ch);
        }
        list.add(new PatAtom(min, max, null, lit.toString(), null));
      } else if (next == '(') {
        idx[0]++;
        List<List<PatAtom>> alts = new ArrayList<>();
        while (idx[0] < n) {
          alts.add(parsePattern(p, idx, true));
          if (idx[0] < n && p.charAt(idx[0]) == ',') {
            idx[0]++;
          } else {
            if (idx[0] < n && p.charAt(idx[0]) == ')') idx[0]++;
            break;
          }
        }
        list.add(new PatAtom(min, max, null, null, alts));
      } else {
        StringBuilder codes = new StringBuilder();
        while (idx[0] < n) {
          char ch = Character.toUpperCase(p.charAt(idx[0]));
          if ("ACELNPU".indexOf(ch) >= 0) {
            codes.append(ch);
            idx[0]++;
          } else break;
        }
        if (codes.isEmpty()) break;
        list.add(new PatAtom(min, max, codes.toString(), null, null));
      }
    }
    return list;
  }

  private static boolean matchSeq(String s, int pos, List<PatAtom> atoms, int ai, Boolean[][] memo) {
    if (ai == atoms.size()) return pos == s.length();
    if (memo != null && memo[pos][ai] != null) return memo[pos][ai];
    PatAtom a = atoms.get(ai);
    boolean ok = false;
    if (a.codes != null) {
      int maxPossible = Math.min(a.max, s.length() - pos);
      int matched = 0;
      while (matched < maxPossible && matchCharCode(s.charAt(pos + matched), a.codes)) {
        matched++;
      }
      for (int count = matched; count >= a.min; count--) {
        if (matchSeq(s, pos + count, atoms, ai + 1, memo)) {
          ok = true;
          break;
        }
      }
    } else if (a.literal != null) {
      String lit = a.literal;
      if (lit.isEmpty()) {
        ok = matchSeq(s, pos, atoms, ai + 1, memo);
      } else {
        int count = 0;
        int cur = pos;
        while (count < a.max && s.startsWith(lit, cur)) {
          cur += lit.length();
          count++;
        }
        for (int c = count; c >= a.min; c--) {
          if (matchSeq(s, pos + c * lit.length(), atoms, ai + 1, memo)) {
            ok = true;
            break;
          }
        }
      }
    } else if (a.alts != null) {
      ok = matchAlts(s, pos, a, 0, atoms, ai, memo);
    }
    if (memo != null) memo[pos][ai] = ok;
    return ok;
  }

  private static boolean matchAlts(String s, int pos, PatAtom a, int reps, List<PatAtom> atoms, int ai, Boolean[][] memo) {
    if (reps >= a.min && matchSeq(s, pos, atoms, ai + 1, memo)) return true;
    if (reps >= a.max) return false;
    for (List<PatAtom> alt : a.alts) {
      for (int end = pos + 1; end <= s.length(); end++) {
        String sub = s.substring(pos, end);
        if (matchSeq(sub, 0, alt, 0, null)) {
          if (matchAlts(s, end, a, reps + 1, atoms, ai, memo)) return true;
        }
      }
    }
    return false;
  }

  private static boolean matchCharCode(char c, String codes) {
    for (int i = 0; i < codes.length(); i++) {
      switch (codes.charAt(i)) {
        case 'E' -> { return true; }
        case 'N' -> { if (c >= '0' && c <= '9') return true; }
        case 'U' -> { if (c >= 'A' && c <= 'Z') return true; }
        case 'L' -> { if (c >= 'a' && c <= 'z') return true; }
        case 'A' -> { if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) return true; }
        case 'C' -> { if (c < 32 || c == 127) return true; }
        case 'P' -> { if ((c >= 32 && c <= 47) || (c >= 58 && c <= 64) || (c >= 91 && c <= 96) || (c >= 123 && c <= 126)) return true; }
        default -> {}
      }
    }
    return false;
  }
}
