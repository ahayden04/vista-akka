package io.vistaakka.estate.mumps;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Faithful ANSI MUMPS left-to-right expression evaluator (NO operator precedence except parentheses!).
 * Supports all MUMPS unary/binary operators, pattern matching, intrinsic functions ($G/$P/$O/$D/$E/$L/$F/
 * $TR/$S/$C/$A/$J/$H/$T/$NA/$Q/$QL/$QS/$RE/$FN/$R), indirection (@), naked globals (^(sub)), and $$FN calls.
 */
public final class MumpsExprEval {

  public record VarRef(boolean isGlobal, String name, List<String> subs) {}

  private final MumpsInterpreter interp;
  private int indirectionDepth = 0;

  public MumpsExprEval(MumpsInterpreter interp) {
    this.interp = interp;
  }

  public String evalString(String expr) {
    MumpsLexer lex = new MumpsLexer(expr);
    return evalExpr(lex);
  }

  /** Evaluate a full MUMPS expression left-to-right until delimiter/EOF. */
  public String evalExpr(MumpsLexer lex) {
    String acc = evalAtom(lex);
    while (!lex.eof()) {
      char c = lex.peek();
      if (c == ' ' || c == '\t' || c == ',' || c == ')' || c == ':' || c == ';') break;

      boolean negated = false;
      int save = lex.pos;
      if (c == '\'') {
        char next = lex.peek(1);
        if (next == '=' || next == '<' || next == '>' || next == '[' || next == ']' || next == '?' || next == '&' || next == '!') {
          negated = true;
          lex.pos++;
          c = lex.peek();
        } else {
          break;
        }
      }

      // 2-char operators first
      if (c == '*' && lex.peek(1) == '*') {
        lex.pos += 2;
        String rhs = evalAtom(lex);
        acc = MumpsLexer.numToStr(Math.pow(MumpsLexer.toNum(acc), MumpsLexer.toNum(rhs)));
        continue;
      }
      if (c == ']' && lex.peek(1) == ']') {
        lex.pos += 2;
        String rhs = evalAtom(lex);
        boolean res = MumpsGlobalTree.MUMPS_COLLATOR.compare(acc, rhs) > 0;
        acc = MumpsLexer.fromBool(negated ? !res : res);
        continue;
      }

      switch (c) {
        case '+' -> {
          lex.pos++;
          acc = MumpsLexer.numToStr(MumpsLexer.toNum(acc) + MumpsLexer.toNum(evalAtom(lex)));
        }
        case '-' -> {
          lex.pos++;
          acc = MumpsLexer.numToStr(MumpsLexer.toNum(acc) - MumpsLexer.toNum(evalAtom(lex)));
        }
        case '*' -> {
          lex.pos++;
          acc = MumpsLexer.numToStr(MumpsLexer.toNum(acc) * MumpsLexer.toNum(evalAtom(lex)));
        }
        case '/' -> {
          lex.pos++;
          double rhs = MumpsLexer.toNum(evalAtom(lex));
          acc = rhs == 0.0 ? "0" : MumpsLexer.numToStr(MumpsLexer.toNum(acc) / rhs);
        }
        case '\\' -> {
          lex.pos++;
          double rhs = MumpsLexer.toNum(evalAtom(lex));
          acc = rhs == 0.0 ? "0" : MumpsLexer.numToStr(Math.floor(MumpsLexer.toNum(acc) / rhs));
        }
        case '#' -> {
          lex.pos++;
          double a = MumpsLexer.toNum(acc);
          double b = MumpsLexer.toNum(evalAtom(lex));
          if (b == 0.0) {
            acc = "0";
          } else {
            double rem = a - b * Math.floor(a / b);
            acc = MumpsLexer.numToStr(rem);
          }
        }
        case '_' -> {
          lex.pos++;
          acc = acc + evalAtom(lex);
        }
        case '=' -> {
          lex.pos++;
          boolean eq = acc.equals(evalAtom(lex));
          acc = MumpsLexer.fromBool(negated ? !eq : eq);
        }
        case '<' -> {
          lex.pos++;
          boolean cmp;
          if (lex.peek() == '=') {
            lex.pos++;
            cmp = MumpsLexer.toNum(acc) <= MumpsLexer.toNum(evalAtom(lex));
          } else {
            cmp = MumpsLexer.toNum(acc) < MumpsLexer.toNum(evalAtom(lex));
          }
          acc = MumpsLexer.fromBool(negated ? !cmp : cmp);
        }
        case '>' -> {
          lex.pos++;
          boolean cmp;
          if (lex.peek() == '=') {
            lex.pos++;
            cmp = MumpsLexer.toNum(acc) >= MumpsLexer.toNum(evalAtom(lex));
          } else {
            cmp = MumpsLexer.toNum(acc) > MumpsLexer.toNum(evalAtom(lex));
          }
          acc = MumpsLexer.fromBool(negated ? !cmp : cmp);
        }
        case '[' -> {
          lex.pos++;
          boolean contains = acc.contains(evalAtom(lex));
          acc = MumpsLexer.fromBool(negated ? !contains : contains);
        }
        case ']' -> {
          lex.pos++;
          boolean follows;
          if (lex.peek() == ']') {
            lex.pos++;
            follows = MumpsGlobalTree.MUMPS_COLLATOR.compare(acc, evalAtom(lex)) > 0;
          } else {
            follows = acc.compareTo(evalAtom(lex)) > 0;
          }
          acc = MumpsLexer.fromBool(negated ? !follows : follows);
        }
        case '&' -> {
          lex.pos++;
          String rhs = evalAtom(lex);
          boolean res = MumpsLexer.toBool(acc) && MumpsLexer.toBool(rhs);
          acc = MumpsLexer.fromBool(negated ? !res : res);
        }
        case '!' -> {
          lex.pos++;
          String rhs = evalAtom(lex);
          boolean res = MumpsLexer.toBool(acc) || MumpsLexer.toBool(rhs);
          acc = MumpsLexer.fromBool(negated ? !res : res);
        }
        case '?' -> {
          lex.pos++;
          String pat = readPatternLiteral(lex);
          boolean res = MumpsLexer.matchPattern(acc, pat);
          acc = MumpsLexer.fromBool(negated ? !res : res);
        }
        default -> {
          lex.pos = save;
          return acc;
        }
      }
    }
    return acc;
  }

  private String readPatternLiteral(MumpsLexer lex) {
    if (lex.peek() == '@') {
      lex.pos++;
      return evalAtom(lex);
    }
    int start = lex.pos;
    int depth = 0;
    boolean inQ = false;
    while (!lex.eof()) {
      char c = lex.peek();
      if (inQ) {
        lex.pos++;
        if (c == '"') {
          if (lex.peek() == '"') lex.pos++;
          else inQ = false;
        }
      } else {
        if (c == '"') {
          inQ = true;
          lex.pos++;
        } else if (c == '(') {
          depth++;
          lex.pos++;
        } else if (c == ')') {
          if (depth == 0) break;
          depth--;
          lex.pos++;
        } else if (depth == 0 && (c == ' ' || c == '\t' || c == ',' || c == ':' || c == ';'
            || c == '&' || c == '!' || c == '_' || c == '=' || c == '<' || c == '>'
            || c == '+' || c == '-' || c == '*' || c == '/' || c == '\\' || c == '#'
            || c == '[' || c == ']' || c == '\'')) {
          break;
        } else {
          lex.pos++;
        }
      }
    }
    return lex.src.substring(start, lex.pos);
  }

  /** Evaluate a single MUMPS expression atom (literal, parenthesized expr, unary op, intrinsic, $$fn, @indirection, var/global). */
  public String evalAtom(MumpsLexer lex) {
    if (lex.eof()) return "";
    char c = lex.peek();
    // Unary operators
    if (c == '+') {
      lex.pos++;
      return MumpsLexer.numToStr(MumpsLexer.toNum(evalAtom(lex)));
    }
    if (c == '-') {
      lex.pos++;
      return MumpsLexer.numToStr(-MumpsLexer.toNum(evalAtom(lex)));
    }
    if (c == '\'') {
      lex.pos++;
      return MumpsLexer.fromBool(!MumpsLexer.toBool(evalAtom(lex)));
    }
    // Parenthesized sub-expression
    if (c == '(') {
      lex.pos++;
      String v = evalExpr(lex);
      if (lex.peek() == ')') lex.pos++;
      return v;
    }
    // Quoted string literal
    if (c == '"') {
      return lex.readStringLiteral();
    }
    // Number literal
    if ((c >= '0' && c <= '9') || c == '.') {
      String num = lex.readNumberLiteral();
      return MumpsLexer.numToStr(MumpsLexer.toNum(num));
    }
    // Indirection @expr or @expr@(subs)
    if (c == '@') {
      lex.pos++;
      String target = evalAtom(lex);
      if (lex.peek() == '@' && lex.peek(1) == '(') {
        lex.pos++; // skip @
        List<String> extraSubs = evalSubscripts(lex);
        VarRef base = parseVarRefFromString(target);
        if (base != null) {
          List<String> merged = new ArrayList<>(base.subs().size() + extraSubs.size());
          merged.addAll(base.subs());
          merged.addAll(extraSubs);
          return interp.readVar(new VarRef(base.isGlobal(), base.name(), merged));
        }
        return "";
      }
      if (target == null || target.isBlank()) return "";
      if (indirectionDepth >= 16) return "";
      indirectionDepth++;
      try {
        return evalString(target);
      } finally {
        indirectionDepth--;
      }
    }
    // Intrinsic function / Special variable / Extrinsic function $$
    if (c == '$') {
      if (lex.peek(1) == '$') {
        return evalExtrinsic(lex);
      }
      return evalDollar(lex);
    }
    // Global or Local variable reference
    if (c == '^' || MumpsLexer.isIdentStart(c)) {
      VarRef ref = parseVarRef(lex);
      if (ref != null) {
        return interp.readVar(ref);
      }
    }
    return "";
  }

  /** Parse a local or global variable reference (including naked ^(sub) and @indirection@(sub)). */
  public VarRef parseVarRef(MumpsLexer lex) {
    if (lex.eof()) return null;
    char c = lex.peek();
    if (c == '@') {
      lex.pos++;
      String target = evalAtom(lex);
      List<String> extraSubs = List.of();
      if (lex.peek() == '@' && lex.peek(1) == '(') {
        lex.pos++; // skip @
        extraSubs = evalSubscripts(lex);
      }
      VarRef base = parseVarRefFromString(target);
      if (base == null) return null;
      if (extraSubs.isEmpty()) return base;
      List<String> merged = new ArrayList<>(base.subs().size() + extraSubs.size());
      merged.addAll(base.subs());
      merged.addAll(extraSubs);
      return new VarRef(base.isGlobal(), base.name(), merged);
    }
    if (c == '^') {
      lex.pos++;
      // Naked global reference: ^(sub1, sub2)
      if (lex.peek() == '(') {
        List<String> nakedSubs = evalSubscripts(lex);
        return interp.resolveNaked(nakedSubs);
      }
      // Extended global syntax ^|"NS"|G or ^[NS]G -> skip namespace prefix
      if (lex.peek() == '|') {
        lex.pos++;
        while (!lex.eof() && lex.peek() != '|') lex.pos++;
        if (lex.peek() == '|') lex.pos++;
      } else if (lex.peek() == '[') {
        lex.pos++;
        while (!lex.eof() && lex.peek() != ']') lex.pos++;
        if (lex.peek() == ']') lex.pos++;
      }
      String gname = lex.readIdent();
      List<String> subs = lex.peek() == '(' ? evalSubscripts(lex) : List.of();
      return new VarRef(true, gname, subs);
    }
    if (MumpsLexer.isIdentStart(c)) {
      String vname = lex.readIdent();
      List<String> subs = lex.peek() == '(' ? evalSubscripts(lex) : List.of();
      return new VarRef(false, vname, subs);
    }
    return null;
  }

  public VarRef parseVarRefFromString(String refStr) {
    if (refStr == null || refStr.isBlank()) return null;
    MumpsLexer subLex = new MumpsLexer(refStr.trim());
    return parseVarRef(subLex);
  }

  public List<String> evalSubscripts(MumpsLexer lex) {
    List<String> subs = new ArrayList<>(4);
    if (lex.peek() != '(') return subs;
    lex.pos++; // skip '('
    if (lex.peek() == ')') {
      lex.pos++;
      return subs;
    }
    while (!lex.eof()) {
      int before = lex.pos;
      subs.add(evalExpr(lex));
      if (lex.peek() == ',') {
        lex.pos++;
      } else {
        if (lex.peek() == ')') lex.pos++;
        break;
      }
      if (lex.pos == before) break;
    }
    return subs;
  }

  /** Evaluate $$TAG^RTN(args...) or $$TAG(args...) */
  private String evalExtrinsic(MumpsLexer lex) {
    lex.pos += 2; // skip $$
    String tag = "";
    String rtn = "";
    if (lex.peek() == '^') {
      lex.pos++;
      rtn = lex.readIdent();
    } else {
      tag = lex.readLabel();
      if (lex.peek() == '^') {
        lex.pos++;
        rtn = lex.readIdent();
      }
    }
    List<MumpsInterpreter.CallArg> args = List.of();
    if (lex.peek() == '(') {
      args = parseCallArgs(lex);
    }
    return interp.callExtrinsic(tag, rtn, args);
  }

  public List<MumpsInterpreter.CallArg> parseCallArgs(MumpsLexer lex) {
    List<MumpsInterpreter.CallArg> args = new ArrayList<>();
    if (lex.peek() != '(') return args;
    lex.pos++; // skip '('
    if (lex.peek() == ')') {
      lex.pos++;
      return args;
    }
    while (!lex.eof()) {
      int before = lex.pos;
      if (lex.peek() == ',' || lex.peek() == ')') {
        args.add(MumpsInterpreter.CallArg.omitted());
      } else if (lex.peek() == '.' && MumpsLexer.isIdentStart(lex.peek(1))) {
        lex.pos++; // skip '.'
        String refName = lex.readIdent();
        args.add(MumpsInterpreter.CallArg.byRef(refName));
      } else {
        String val = evalExpr(lex);
        args.add(MumpsInterpreter.CallArg.byVal(val));
      }
      if (lex.peek() == ',') {
        lex.pos++;
      } else {
        if (lex.peek() == ')') lex.pos++;
        break;
      }
      if (lex.pos == before) break;
    }
    return args;
  }

  /** Evaluate $FUNC(...) or $SPECIALVAR */
  private String evalDollar(MumpsLexer lex) {
    lex.pos++; // skip '$'
    String fn = lex.readIdent().toUpperCase(Locale.ROOT);
    if (lex.peek() != '(') {
      // Special variables
      return switch (fn) {
        case "T", "TEST" -> MumpsLexer.fromBool(interp.getTestFlag());
        case "H", "HOROLOG" -> currentHorolog();
        case "J", "JOB" -> "10001";
        case "I", "IO" -> "";
        case "D", "DEVICE" -> "0";
        case "EC", "ECODE" -> "";
        case "ET", "ETRAP" -> "";
        case "S", "STORAGE" -> "999999";
        case "ZEOF" -> "0";
        case "X", "Y" -> "0";
        default -> "";
      };
    }
    // Intrinsic function with (...)
    return switch (fn) {
      case "G", "GET" -> evalGet(lex);
      case "P", "PIECE" -> evalPiece(lex);
      case "O", "ORDER" -> evalOrder(lex);
      case "D", "DATA" -> evalData(lex);
      case "E", "EXTRACT" -> evalExtract(lex);
      case "L", "LENGTH" -> evalLength(lex);
      case "F", "FIND" -> evalFind(lex);
      case "TR", "TRANSLATE" -> evalTranslate(lex);
      case "S", "SELECT" -> evalSelect(lex);
      case "C", "CHAR" -> evalChar(lex);
      case "A", "ASCII" -> evalAscii(lex);
      case "J", "JUSTIFY" -> evalJustify(lex);
      case "T", "TEXT" -> evalText(lex);
      case "NA", "NAME" -> evalName(lex);
      case "Q", "QUERY" -> evalQuery(lex);
      case "QL", "QLENGTH" -> evalQLength(lex);
      case "QS", "QSUBSCRIPT" -> evalQSubscript(lex);
      case "RE", "REVERSE" -> evalReverse(lex);
      case "FN", "FNUMBER" -> evalFNumber(lex);
      case "R", "RANDOM" -> evalRandom(lex);
      case "I", "INCREMENT" -> evalIncrement(lex);
      case "ZCO", "ZCONVERT" -> evalZConvert(lex);
      default -> {
        lex.readBalancedParens();
        yield "";
      }
    };
  }

  private String evalIncrement(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    double delta = 1.0;
    if (lex.peek() == ',') {
      lex.pos++;
      delta = MumpsLexer.toNum(evalExpr(lex));
    }
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return "0";
    double cur = MumpsLexer.toNum(interp.readVar(ref));
    String next = MumpsLexer.numToStr(cur + delta);
    interp.writeVar(ref, next);
    return next;
  }

  private String evalZConvert(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    String s = args.size() > 0 ? args.get(0) : "";
    String mode = args.size() > 1 ? args.get(1).toUpperCase(Locale.ROOT) : "";
    if ("U".equals(mode)) return s.toUpperCase(Locale.ROOT);
    if ("L".equals(mode)) return s.toLowerCase(Locale.ROOT);
    return s;
  }

  private String evalGet(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    String def = "";
    if (lex.peek() == ',') {
      lex.pos++;
      def = evalExpr(lex);
    }
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return def;
    return interp.readVarOrDefault(ref, def);
  }

  private String evalData(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return "0";
    return Integer.toString(interp.dataVar(ref));
  }

  private String evalOrder(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    int dir = 1;
    if (lex.peek() == ',') {
      lex.pos++;
      dir = MumpsLexer.toNum(evalExpr(lex)) < 0 ? -1 : 1;
    }
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return "";
    return interp.orderVar(ref, dir);
  }

  private String evalQuery(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    if (lex.peek() == ',') {
      lex.pos++;
      evalExpr(lex); // optional direction
    }
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return "";
    return interp.queryVar(ref);
  }

  private String evalName(MumpsLexer lex) {
    lex.pos++; // '('
    VarRef ref = parseVarRef(lex);
    int depth = Integer.MAX_VALUE;
    if (lex.peek() == ',') {
      lex.pos++;
      depth = (int) MumpsLexer.toNum(evalExpr(lex));
    }
    if (lex.peek() == ')') lex.pos++;
    if (ref == null) return "";
    List<String> subs = ref.subs();
    if (depth < subs.size()) {
      subs = subs.subList(0, Math.max(0, depth));
    }
    return MumpsGlobalTree.formatName((ref.isGlobal() ? "^" : "") + ref.name(), subs);
  }

  private String evalQLength(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.isEmpty()) return "0";
    VarRef ref = parseVarRefFromString(args.get(0));
    return ref == null ? "0" : Integer.toString(ref.subs().size());
  }

  private String evalQSubscript(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return "";
    VarRef ref = parseVarRefFromString(args.get(0));
    if (ref == null) return "";
    int idx = (int) MumpsLexer.toNum(args.get(1));
    if (idx == 0) return (ref.isGlobal() ? "^" : "") + ref.name();
    if (idx >= 1 && idx <= ref.subs().size()) return ref.subs().get(idx - 1);
    return "";
  }

  private String evalPiece(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return "";
    String str = args.get(0);
    String delim = args.get(1);
    if (delim.isEmpty()) return "";
    int from = args.size() >= 3 ? (int) MumpsLexer.toNum(args.get(2)) : 1;
    int to = args.size() >= 4 ? (int) MumpsLexer.toNum(args.get(3)) : from;
    return piece(str, delim, from, to);
  }

  public static String piece(String str, String delim, int from, int to) {
    if (str == null || delim == null || delim.isEmpty()) return "";
    if (to < from || to < 1) return "";
    if (from < 1) from = 1;
    String[] parts = splitLiteral(str, delim);
    if (from > parts.length) return "";
    int end = Math.min(to, parts.length);
    if (from == end) return parts[from - 1];
    StringBuilder sb = new StringBuilder();
    for (int i = from - 1; i < end; i++) {
      if (i > from - 1) sb.append(delim);
      sb.append(parts[i]);
    }
    return sb.toString();
  }

  public static String setPiece(String orig, String delim, int from, int to, String replacement) {
    if (delim == null || delim.isEmpty()) return orig == null ? "" : orig;
    if (from < 1) from = 1;
    if (to < from) to = from;
    String s = orig == null ? "" : orig;
    String[] parts = splitLiteral(s, delim);
    int newLen = Math.max(parts.length, to);
    StringBuilder sb = new StringBuilder();
    for (int i = 1; i <= newLen; i++) {
      if (i > 1) sb.append(delim);
      if (i == from) {
        sb.append(replacement == null ? "" : replacement);
        i = to; // skip replaced range
      } else if (i <= parts.length) {
        sb.append(parts[i - 1]);
      }
    }
    return sb.toString();
  }

  private static String[] splitLiteral(String s, String delim) {
    if (delim.length() == 1) {
      char d = delim.charAt(0);
      List<String> out = new ArrayList<>();
      int start = 0;
      int idx;
      while ((idx = s.indexOf(d, start)) >= 0) {
        out.add(s.substring(start, idx));
        start = idx + 1;
      }
      out.add(s.substring(start));
      return out.toArray(new String[0]);
    }
    List<String> out = new ArrayList<>();
    int start = 0;
    int idx;
    while ((idx = s.indexOf(delim, start)) >= 0) {
      out.add(s.substring(start, idx));
      start = idx + delim.length();
    }
    out.add(s.substring(start));
    return out.toArray(new String[0]);
  }

  private String evalExtract(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.isEmpty()) return "";
    String s = args.get(0);
    int from = args.size() >= 2 ? (int) MumpsLexer.toNum(args.get(1)) : 1;
    int to = args.size() >= 3 ? (int) MumpsLexer.toNum(args.get(2)) : from;
    if (to < from || to < 1 || from > s.length()) return "";
    int a = Math.max(0, from - 1);
    int b = Math.min(s.length(), to);
    return s.substring(a, b);
  }

  private String evalLength(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.isEmpty()) return "0";
    String s = args.get(0);
    if (args.size() == 1) return Integer.toString(s.length());
    String delim = args.get(1);
    if (delim.isEmpty()) return "0";
    return Integer.toString(splitLiteral(s, delim).length);
  }

  private String evalFind(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return "0";
    String s = args.get(0);
    String sub = args.get(1);
    int start = args.size() >= 3 ? Math.max(1, (int) MumpsLexer.toNum(args.get(2))) : 1;
    if (sub.isEmpty()) return Integer.toString(start);
    int idx = s.indexOf(sub, start - 1);
    return idx < 0 ? "0" : Integer.toString(idx + sub.length() + 1);
  }

  private String evalTranslate(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return args.isEmpty() ? "" : args.get(0);
    String s = args.get(0);
    String from = args.get(1);
    String to = args.size() >= 3 ? args.get(2) : "";
    StringBuilder sb = new StringBuilder(s.length());
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      int pos = from.indexOf(c);
      if (pos < 0) {
        sb.append(c);
      } else if (pos < to.length()) {
        sb.append(to.charAt(pos));
      }
    }
    return sb.toString();
  }

  private String evalSelect(MumpsLexer lex) {
    lex.pos++; // '('
    String result = "";
    boolean found = false;
    while (!lex.eof()) {
      int before = lex.pos;
      if (!found) {
        boolean cond = MumpsLexer.toBool(evalExpr(lex));
        if (lex.peek() == ':') lex.pos++;
        if (cond) {
          result = evalExpr(lex);
          found = true;
        } else {
          skipExpr(lex);
        }
      } else {
        skipExpr(lex);
        if (lex.peek() == ':') {
          lex.pos++;
          skipExpr(lex);
        }
      }
      if (lex.peek() == ',') {
        lex.pos++;
      } else {
        if (lex.peek() == ')') lex.pos++;
        break;
      }
      if (lex.pos == before) break;
    }
    return result;
  }

  private void skipExpr(MumpsLexer lex) {
    int depth = 0;
    boolean inQ = false;
    while (!lex.eof()) {
      char c = lex.peek();
      if (inQ) {
        lex.pos++;
        if (c == '"') {
          if (lex.peek() == '"') lex.pos++;
          else inQ = false;
        }
      } else {
        if (c == '"') {
          inQ = true;
          lex.pos++;
        } else if (c == '(') {
          depth++;
          lex.pos++;
        } else if (c == ')') {
          if (depth == 0) break;
          depth--;
          lex.pos++;
        } else if (depth == 0 && (c == ',' || c == ':')) {
          break;
        } else {
          lex.pos++;
        }
      }
    }
  }

  private String evalChar(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    StringBuilder sb = new StringBuilder(args.size());
    for (String a : args) {
      int code = (int) MumpsLexer.toNum(a);
      if (code >= 0 && code <= 65535) sb.append((char) code);
    }
    return sb.toString();
  }

  private String evalAscii(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.isEmpty()) return "-1";
    String s = args.get(0);
    int pos = args.size() >= 2 ? (int) MumpsLexer.toNum(args.get(1)) : 1;
    if (pos < 1 || pos > s.length()) return "-1";
    return Integer.toString(s.charAt(pos - 1));
  }

  private String evalJustify(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return args.isEmpty() ? "" : args.get(0);
    String val = args.get(0);
    int width = (int) MumpsLexer.toNum(args.get(1));
    if (args.size() >= 3) {
      int dec = Math.max(0, (int) MumpsLexer.toNum(args.get(2)));
      val = String.format(Locale.ROOT, "%." + dec + "f", MumpsLexer.toNum(val));
    }
    if (val.length() >= width) return val;
    return " ".repeat(width - val.length()) + val;
  }

  private String evalText(MumpsLexer lex) {
    String raw = lex.readBalancedParens();
    if (raw.length() < 2) return "";
    String spec = raw.substring(1, raw.length() - 1).trim();
    if (spec.startsWith("@") && !spec.contains("+") && !spec.contains("^")) {
      spec = evalString(spec.substring(1));
    }
    return interp.evalTextRef(spec);
  }

  private String evalReverse(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.isEmpty()) return "";
    return new StringBuilder(args.get(0)).reverse().toString();
  }

  private String evalFNumber(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    if (args.size() < 2) return args.isEmpty() ? "" : args.get(0);
    double num = MumpsLexer.toNum(args.get(0));
    String fmt = args.get(1).toUpperCase(Locale.ROOT);
    int dec = args.size() >= 3 ? (int) MumpsLexer.toNum(args.get(2)) : -1;
    String s = dec >= 0 ? String.format(Locale.ROOT, "%." + dec + "f", Math.abs(num)) : MumpsLexer.numToStr(Math.abs(num));
    if (fmt.contains(",")) {
      int dot = s.indexOf('.');
      String intPart = dot >= 0 ? s.substring(0, dot) : s;
      String frac = dot >= 0 ? s.substring(dot) : "";
      StringBuilder sb = new StringBuilder();
      for (int i = 0; i < intPart.length(); i++) {
        if (i > 0 && (intPart.length() - i) % 3 == 0) sb.append(',');
        sb.append(intPart.charAt(i));
      }
      s = sb + frac;
    }
    if (num < 0) {
      if (fmt.contains("P")) return "(" + s + ")";
      if (fmt.contains("T")) return s + "-";
      return "-" + s;
    }
    if (fmt.contains("+") && num > 0) return "+" + s;
    return s;
  }

  private String evalRandom(MumpsLexer lex) {
    List<String> args = evalArgList(lex);
    int bound = args.isEmpty() ? 1 : Math.max(1, (int) MumpsLexer.toNum(args.get(0)));
    return Integer.toString(Math.abs(interp.nextDeterministicRandom()) % bound);
  }

  public List<String> evalArgList(MumpsLexer lex) {
    List<String> out = new ArrayList<>(4);
    if (lex.peek() != '(') return out;
    lex.pos++; // '('
    if (lex.peek() == ')') {
      lex.pos++;
      return out;
    }
    while (!lex.eof()) {
      if (lex.peek() == ',' || lex.peek() == ')') {
        out.add("");
      } else {
        out.add(evalExpr(lex));
      }
      if (lex.peek() == ',') {
        lex.pos++;
      } else {
        if (lex.peek() == ')') lex.pos++;
        break;
      }
    }
    return out;
  }

  /** MUMPS $HOROLOG = days since Dec 31, 1840 + "," + seconds since midnight */
  public static String currentHorolog() {
    long days = ChronoUnit.DAYS.between(LocalDate.of(1840, 12, 31), LocalDate.now());
    long secs = LocalTime.now().toSecondOfDay();
    return days + "," + secs;
  }
}
