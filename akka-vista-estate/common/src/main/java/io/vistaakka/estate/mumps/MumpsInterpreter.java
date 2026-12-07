package io.vistaakka.estate.mumps;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaKernelLib;
import io.vistaakka.estate.mumps.MumpsExprEval.VarRef;
import io.vistaakka.estate.mumps.MumpsRoutineLoader.ParsedRoutine;
import io.vistaakka.estate.mumps.MumpsRoutineLoader.RoutineLine;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Sandboxed pure-Java 21 ANSI MUMPS interpreter for frozen long-tail VistA RPCs on Akka JVM
 * (zero YottaDB required). Enforces strict instruction & call-depth budgets, supports lexical NEW
 * frames, pass-by-reference (.Y), dot-blocks, FOR/IF/ELSE/DO/GOTO/QUIT/SET/KILL/MERGE/XECUTE,
 * fast-path hooks into VistaKernelLib, and emits an ExecutionTrace for future Tier-1 graduation.
 */
public final class MumpsInterpreter {

  public record CallArg(boolean isRef, boolean isOmitted, String valueOrRefName) {
    public static CallArg byVal(String v) { return new CallArg(false, false, v == null ? "" : v); }
    public static CallArg byRef(String name) { return new CallArg(true, false, name); }
    public static CallArg omitted() { return new CallArg(false, true, ""); }
  }

  public record ExecutionTrace(
      List<String> globalsRead,
      List<String> routinesCalled,
      List<String> missingRoutines,
      List<String> emptyGlobals,
      int stepsExecuted,
      long durationMicros,
      boolean budgetExceeded,
      String error) {}

  private static final class Frame {
    final String routineName;
    final Map<String, MumpsGlobalTree.Node> savedLocals = new HashMap<>();
    final Set<String> newedVars = new HashSet<>();
    final Map<String, String> refAliases = new HashMap<>();
    final Map<String, String> repointedRefs = new java.util.LinkedHashMap<>();
    boolean savedAllLocals = false;
    Map<String, MumpsGlobalTree.Node> fullBackup;

    Frame(String routineName) {
      this.routineName = routineName;
    }
  }

  private enum FlowAction { CONTINUE, QUIT_LINE, QUIT_SUB, GOTO }

  private static final class ExecSignal {
    FlowAction action = FlowAction.CONTINUE;
    String quitValue = "";
    String gotoTag = "";
    String gotoRtn = "";
    int gotoOffset = 0;
  }

  private final MumpsGlobalTree.Overlay globals;
  private final MumpsRoutineLoader loader;
  private final VistaKernelLib kernel;
  private final MumpsExprEval exprEval;
  private final int maxSteps;
  private final int maxDepth;

  // Local symbol table: rootName -> MumpsGlobalTree.Node (scalar value + subscripted children)
  private final Map<String, MumpsGlobalTree.Node> locals = new HashMap<>();
  private final Deque<Frame> callStack = new ArrayDeque<>();

  // Execution state
  private boolean testFlag = true;
  private String currentRoutine = "";
  private String lastGlobalName = "";
  private List<String> lastGlobalSubs = List.of();
  private int steps = 0;
  private boolean budgetExceeded = false;
  private int rngState = 1234567;
  private final Set<String> tracedGlobals = new LinkedHashSet<>();
  private final Set<String> tracedRoutines = new LinkedHashSet<>();
  private final Set<String> missingRoutines = new LinkedHashSet<>();
  private final Set<String> emptyGlobals = new LinkedHashSet<>();
  private final StringBuilder writeBuffer = new StringBuilder();

  public MumpsInterpreter(
      MumpsGlobalTree baseGlobals,
      MumpsRoutineLoader loader,
      VistaGlobalStore flatStore,
      int maxSteps,
      int maxDepth) {
    this.globals = new MumpsGlobalTree.Overlay(baseGlobals);
    this.loader = loader == null ? new MumpsRoutineLoader() : loader;
    this.kernel = new VistaKernelLib(flatStore == null ? VistaGlobalStore.empty() : flatStore);
    this.exprEval = new MumpsExprEval(this);
    this.maxSteps = maxSteps > 0 ? maxSteps : 150_000;
    this.maxDepth = maxDepth > 0 ? maxDepth : 128;
  }

  public MumpsInterpreter(MumpsGlobalTree baseGlobals, MumpsRoutineLoader loader) {
    this(baseGlobals, loader, VistaGlobalStore.empty(), 150_000, 128);
  }

  public boolean getTestFlag() {
    return testFlag;
  }

  public int nextDeterministicRandom() {
    rngState = rngState * 1103515245 + 12345;
    return rngState;
  }

  public String getWriteOutput() {
    return writeBuffer.toString();
  }

  public ExecutionTrace buildTrace(long startNanos, String error) {
    return new ExecutionTrace(
        List.copyOf(tracedGlobals),
        List.copyOf(tracedRoutines),
        List.copyOf(missingRoutines),
        List.copyOf(emptyGlobals),
        steps,
        (System.nanoTime() - startNanos) / 1_000L,
        budgetExceeded,
        error == null ? "" : error);
  }

  // ==================== Public Entrypoints ====================

  public void initVistaKernelEnv(String duz, String duz2) {
    setLocal("U", List.of(), "^");
    setLocal("DUZ", List.of(), (duz == null || duz.isBlank()) ? "1" : duz);
    setLocal("DUZ", List.of("0"), "@");
    setLocal("DUZ", List.of("2"), (duz2 == null || duz2.isBlank()) ? "500" : duz2);
    setLocal("DT", List.of(), VistaKernelLib.dtFm());
    setLocal("DTIME", List.of(), "300");
    setLocal("IO", List.of(), "");
    setLocal("IOM", List.of(), "80");
    setLocal("IOSL", List.of(), "24");
  }

  public void setLocal(String varName, List<String> subs, String val) {
    String resolved = resolveAlias(varName);
    MumpsGlobalTree.Node cur = locals.computeIfAbsent(resolved, k -> new MumpsGlobalTree.Node());
    if (subs != null) {
      for (String s : subs) {
        cur = cur.ensureChildren().computeIfAbsent(s, k -> new MumpsGlobalTree.Node());
      }
    }
    cur.value = val == null ? "" : val;
  }

  public String getLocal(String varName, List<String> subs) {
    MumpsGlobalTree.Node n = findLocalNode(varName, subs);
    return (n != null && n.value != null) ? n.value : "";
  }

  public MumpsGlobalTree.Node getLocalNode(String varName) {
    return locals.get(resolveAlias(varName));
  }

  public MumpsGlobalTree.Overlay getGlobals() {
    return globals;
  }

  /** Execute a top-level MUMPS line directly (useful for unit tests & XECUTE). */
  public void execSnippet(String code) {
    Frame f = new Frame(currentRoutine);
    callStack.push(f);
    try {
      ExecSignal sig = new ExecSignal();
      execLineCommands(code, sig);
    } finally {
      popFrame();
    }
  }

  /** Invoke DO TAG^RTN(args...) */
  public void callDo(String tag, String routine, List<CallArg> args) {
    String targetRtn = (routine == null || routine.isEmpty()) ? currentRoutine : routine;
    if (tryFastPathDo(tag, targetRtn, args)) {
      return;
    }
    invokeRoutine(tag, targetRtn, args, false);
  }

  /** Invoke $$TAG^RTN(args...) */
  public String callExtrinsic(String tag, String routine, List<CallArg> args) {
    String targetRtn = (routine == null || routine.isEmpty()) ? currentRoutine : routine;
    String fast = tryFastPathExtrinsic(tag, targetRtn, args);
    if (fast != null) {
      return fast;
    }
    return invokeRoutine(tag, targetRtn, args, true);
  }

  private String invokeRoutine(String tag, String routineName, List<CallArg> args, boolean expectReturn) {
    if (budgetExceeded || callStack.size() >= maxDepth) {
      budgetExceeded = true;
      return "";
    }
    ParsedRoutine pr = loader.load(routineName);
    if (pr == null) {
      if (routineName != null && !routineName.isBlank()) missingRoutines.add(routineName);
      return "";
    }
    tracedRoutines.add(pr.name);

    int startIdx = (tag == null || tag.isEmpty()) ? 0 : pr.resolveOffset(tag, 0);
    if (startIdx < 0) return "";

    String prevRtn = currentRoutine;
    currentRoutine = pr.name;
    Frame frame = new Frame(pr.name);
    RoutineLine entryLine = pr.lines.get(startIdx);

    // Bind formal parameters (with pass-by-reference aliasing & pass-by-value NEW scoping)
    List<String> formals = entryLine.formals();
    for (int i = 0; i < formals.size(); i++) {
      String formal = formals.get(i);
      CallArg ca = (args != null && i < args.size()) ? args.get(i) : CallArg.omitted();
      if (ca.isRef()) {
        // Resolve alias chain to the caller's actual local root variable
        String targetRoot = resolveAlias(ca.valueOrRefName());
        if (!formal.equals(targetRoot)) {
          frame.refAliases.put(formal, targetRoot);
        }
      } else {
        saveLocalForNew(frame, formal);
        locals.remove(formal);
        if (!ca.isOmitted()) {
          setLocalDirect(formal, List.of(), ca.valueOrRefName());
        }
      }
    }

    boolean savedTest = testFlag;
    callStack.push(frame);
    try {
      ExecSignal sig = executeBlock(pr, startIdx, 0);
      if (sig.action == FlowAction.GOTO) {
        // Tail-jump across routines inside the same call frame
        int hops = 0;
        while (sig.action == FlowAction.GOTO && hops++ < 64 && !budgetExceeded) {
          String gRtn = sig.gotoRtn.isEmpty() ? pr.name : sig.gotoRtn;
          ParsedRoutine nextPr = loader.load(gRtn);
          if (nextPr == null) break;
          tracedRoutines.add(nextPr.name);
          currentRoutine = nextPr.name;
          int nextIdx = nextPr.resolveOffset(sig.gotoTag, sig.gotoOffset);
          if (nextIdx < 0) break;
          pr = nextPr;
          sig = executeBlock(pr, nextIdx, 0);
        }
      }
      return expectReturn ? sig.quitValue : "";
    } finally {
      popFrame();
      currentRoutine = prevRtn;
      if (expectReturn) testFlag = savedTest;
    }
  }

  private ExecSignal executeBlock(ParsedRoutine pr, int startIdx, int baseDotLevel) {
    ExecSignal sig = new ExecSignal();
    int i = startIdx;
    int n = pr.lines.size();
    while (i < n && !budgetExceeded) {
      RoutineLine rl = pr.lines.get(i);
      if (rl.dotLevel() < baseDotLevel) {
        break;
      }
      if (rl.dotLevel() > baseDotLevel) {
        // Skip nested dot-block lines unless explicitly entered via argumentless DO
        i++;
        continue;
      }
      sig.action = FlowAction.CONTINUE;
      int nextIndexAfterLine = execLineWithDotContext(pr, i, baseDotLevel, rl.code(), sig);
      if (sig.action == FlowAction.QUIT_SUB || sig.action == FlowAction.GOTO) {
        // Handle intra-routine GOTO within the same dot level directly
        if (sig.action == FlowAction.GOTO && (sig.gotoRtn.isEmpty() || sig.gotoRtn.equals(pr.name)) && baseDotLevel == 0) {
          int targetIdx = pr.resolveOffset(sig.gotoTag, sig.gotoOffset);
          if (targetIdx >= 0) {
            i = targetIdx;
            sig.action = FlowAction.CONTINUE;
            continue;
          }
        }
        return sig;
      }
      i = nextIndexAfterLine;
    }
    return sig;
  }

  private int execLineWithDotContext(ParsedRoutine pr, int lineIdx, int baseDotLevel, String code, ExecSignal sig) {
    MumpsLexer lex = new MumpsLexer(code);
    int nextIdx = lineIdx + 1;
    while (!lex.eof() && !budgetExceeded) {
      lex.skipSpaces();
      if (lex.eof() || lex.peek() == ';') break;
      if (++steps > maxSteps) {
        budgetExceeded = true;
        break;
      }
      String cmd = lex.readIdent().toUpperCase(Locale.ROOT);
      if (cmd.isEmpty()) break;

      // Optional command postconditional :expr
      boolean condPass = true;
      if (lex.peek() == ':') {
        lex.pos++;
        condPass = MumpsLexer.toBool(exprEval.evalExpr(lex));
      }

      // Check for argumentless command (followed by 2+ spaces, EOL, or ';')
      boolean argless = lex.eof() || lex.peek() == ';'
          || (lex.peek() == ' ' && (lex.peek(1) == ' ' || lex.peek(1) == '\t' || lex.peek(1) == '\0' || lex.peek(1) == ';'));

      if (!condPass) {
        if (!argless) skipCommandArgs(lex);
        continue;
      }

      switch (cmd) {
        case "S", "SET" -> {
          if (!argless) {
            lex.skipSpaces();
            execSet(lex);
          }
        }
        case "K", "KILL" -> {
          if (argless) {
            locals.clear();
          } else {
            lex.skipSpaces();
            execKill(lex);
          }
        }
        case "N", "NEW" -> {
          if (argless) {
            execNewAll();
          } else {
            lex.skipSpaces();
            execNew(lex);
          }
        }
        case "I", "IF" -> {
          if (argless) {
            if (!testFlag) return nextIdx;
          } else {
            lex.skipSpaces();
            if (!execIf(lex)) return nextIdx;
          }
        }
        case "E", "ELSE" -> {
          if (testFlag) return nextIdx;
        }
        case "Q", "QUIT" -> {
          if (!argless) {
            lex.skipSpaces();
            sig.quitValue = exprEval.evalExpr(lex);
          } else {
            sig.quitValue = "";
          }
          sig.action = FlowAction.QUIT_SUB;
          return nextIdx;
        }
        case "G", "GOTO" -> {
          if (!argless) {
            lex.skipSpaces();
            if (execGoto(lex, sig)) return nextIdx;
          }
        }
        case "D", "DO" -> {
          if (argless) {
            // Enter dot-indented block immediately following this line
            int childStart = lineIdx + 1;
            if (childStart < pr.lines.size() && pr.lines.get(childStart).dotLevel() > baseDotLevel) {
              int childDot = pr.lines.get(childStart).dotLevel();
              Frame dotFrame = new Frame(pr.name);
              Frame parentFrame = callStack.peek();
              if (parentFrame != null) {
                dotFrame.refAliases.putAll(parentFrame.refAliases);
              }
              boolean savedTest = testFlag;
              callStack.push(dotFrame);
              ExecSignal childSig;
              try {
                childSig = executeBlock(pr, childStart, childDot);
              } finally {
                popFrame();
                testFlag = savedTest;
              }
              // Advance past child block lines
              int k = childStart;
              while (k < pr.lines.size() && pr.lines.get(k).dotLevel() >= childDot) k++;
              nextIdx = k;
              if (childSig.action == FlowAction.GOTO) {
                sig.action = FlowAction.GOTO;
                sig.gotoTag = childSig.gotoTag;
                sig.gotoRtn = childSig.gotoRtn;
                sig.gotoOffset = childSig.gotoOffset;
                return nextIdx;
              }
              // Note: QUIT inside a dot-block exits ONLY the dot-block, not the enclosing routine!
            }
          } else {
            lex.skipSpaces();
            execDoArgs(lex);
          }
        }
        case "F", "FOR" -> {
          // FOR consumes the rest of the line as its loop body!
          int afterFor = execFor(pr, lineIdx, baseDotLevel, lex, argless, sig);
          if (afterFor > nextIdx) nextIdx = afterFor;
          return nextIdx;
        }
        case "M", "MERGE" -> {
          if (!argless) {
            lex.skipSpaces();
            execMerge(lex);
          }
        }
        case "X", "XECUTE" -> {
          if (!argless) {
            lex.skipSpaces();
            execXecute(lex, sig);
            if (sig.action == FlowAction.QUIT_SUB || sig.action == FlowAction.GOTO) return nextIdx;
          }
        }
        case "W", "WRITE" -> {
          if (!argless) {
            lex.skipSpaces();
            execWrite(lex);
          }
        }
        case "L", "LOCK" -> {
          if (!argless) {
            lex.skipSpaces();
            int start = lex.pos;
            skipCommandArgs(lex);
            // ANSI MUMPS: LOCK with a timeout (e.g. L +^TMP:2) sets $TEST=1 on lock acquisition
            if (lex.src.substring(start, lex.pos).indexOf(':') >= 0) {
              testFlag = true;
            }
          }
        }
        case "U", "USE", "O", "OPEN", "C", "CLOSE", "H", "HANG", "B", "BREAK", "V", "VIEW", "Z", "ZT", "ZWRITE" -> {
          if (!argless) {
            lex.skipSpaces();
            skipCommandArgs(lex);
          }
        }
        default -> {
          if (!argless) {
            lex.skipSpaces();
            skipCommandArgs(lex);
          }
        }
      }
    }
    return nextIdx;
  }

  private void execLineCommands(String code, ExecSignal sig) {
    ParsedRoutine dummy = new ParsedRoutine(currentRoutine, List.of(new RoutineLine(1, "", List.of(), 0, code, code)), Map.of());
    execLineWithDotContext(dummy, 0, 0, code, sig);
  }

  // ==================== Command Implementations ====================

  private void execSet(MumpsLexer lex) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      int loopBefore = lex.pos;
      // Handle indirection SET @expr
      if (lex.peek() == '@' && !hasTopLevelEqualsBeforeComma(lex)) {
        lex.pos++;
        String ind = exprEval.evalAtom(lex);
        execSet(new MumpsLexer(ind));
      } else if (lex.peek() == '(') {
        // Grouped SET (A,B,$P(C,U,2),@D)=val (supports var, indirection, $PIECE, and $EXTRACT LHS)
        lex.pos++;
        List<SetLhsTarget> targets = new ArrayList<>();
        while (!lex.eof() && lex.peek() != ')') {
          int before = lex.pos;
          if (lex.peek() == '$') {
            lex.pos++;
            String fn = lex.readIdent().toUpperCase(Locale.ROOT);
            if ((fn.equals("P") || fn.equals("PIECE")) && lex.peek() == '(') {
              lex.pos++;
              VarRef vr = exprEval.parseVarRef(lex);
              String delim = "^";
              int from = 1, to = 1;
              if (lex.peek() == ',') { lex.pos++; delim = exprEval.evalExpr(lex); }
              if (lex.peek() == ',') { lex.pos++; from = (int) MumpsLexer.toNum(exprEval.evalExpr(lex)); to = from; }
              if (lex.peek() == ',') { lex.pos++; to = (int) MumpsLexer.toNum(exprEval.evalExpr(lex)); }
              if (lex.peek() == ')') lex.pos++;
              if (vr != null) targets.add(SetLhsTarget.piece(vr, delim, from, to));
            } else if ((fn.equals("E") || fn.equals("EXTRACT")) && lex.peek() == '(') {
              lex.pos++;
              VarRef vr = exprEval.parseVarRef(lex);
              int from = 1, to = 1;
              if (lex.peek() == ',') { lex.pos++; from = (int) MumpsLexer.toNum(exprEval.evalExpr(lex)); to = from; }
              if (lex.peek() == ',') { lex.pos++; to = (int) MumpsLexer.toNum(exprEval.evalExpr(lex)); }
              if (lex.peek() == ')') lex.pos++;
              if (vr != null) targets.add(SetLhsTarget.extract(vr, from, to));
            } else {
              if (lex.peek() == '(') lex.readBalancedParens();
            }
          } else {
            VarRef vr = exprEval.parseVarRef(lex);
            if (vr != null) targets.add(SetLhsTarget.var(vr));
          }
          if (lex.peek() == ',') lex.pos++;
          else if (lex.pos == before) lex.pos++;
        }
        if (lex.peek() == ')') lex.pos++;
        if (lex.peek() == '=') lex.pos++;
        String val = exprEval.evalExpr(lex);
        for (SetLhsTarget t : targets) {
          switch (t.kind) {
            case VAR -> writeVar(t.ref, val);
            case PIECE -> writeVar(t.ref, MumpsExprEval.setPiece(readVar(t.ref), t.delim, t.from, t.to, val));
            case EXTRACT -> writeVar(t.ref, setExtract(readVar(t.ref), t.from, t.to, val));
          }
        }
      } else if (lex.peek() == '$') {
        // SET $P(var, delim, from[, to]) = val  OR  SET $E(var, from[, to]) = val
        lex.pos++;
        String fn = lex.readIdent().toUpperCase(Locale.ROOT);
        if ((fn.equals("P") || fn.equals("PIECE")) && lex.peek() == '(') {
          lex.pos++;
          VarRef vr = exprEval.parseVarRef(lex);
          String delim = "^";
          int from = 1;
          int to = 1;
          if (lex.peek() == ',') {
            lex.pos++;
            delim = exprEval.evalExpr(lex);
          }
          if (lex.peek() == ',') {
            lex.pos++;
            from = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
            to = from;
          }
          if (lex.peek() == ',') {
            lex.pos++;
            to = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
          }
          if (lex.peek() == ')') lex.pos++;
          if (lex.peek() == '=') lex.pos++;
          String val = exprEval.evalExpr(lex);
          if (vr != null) {
            String cur = readVar(vr);
            writeVar(vr, MumpsExprEval.setPiece(cur, delim, from, to, val));
          }
        } else if ((fn.equals("E") || fn.equals("EXTRACT")) && lex.peek() == '(') {
          lex.pos++;
          VarRef vr = exprEval.parseVarRef(lex);
          int from = 1;
          int to = 1;
          if (lex.peek() == ',') {
            lex.pos++;
            from = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
            to = from;
          }
          if (lex.peek() == ',') {
            lex.pos++;
            to = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
          }
          if (lex.peek() == ')') lex.pos++;
          if (lex.peek() == '=') lex.pos++;
          String val = exprEval.evalExpr(lex);
          if (vr != null) {
            String cur = readVar(vr);
            writeVar(vr, setExtract(cur, from, to, val));
          }
        } else {
          // Special var assignment like S $ETRAP=...
          if (lex.peek() == '(') lex.readBalancedParens();
          if (lex.peek() == '=') {
            lex.pos++;
            exprEval.evalExpr(lex);
          }
        }
      } else {
        VarRef vr = exprEval.parseVarRef(lex);
        if (lex.peek() == '=') lex.pos++;
        String val = exprEval.evalExpr(lex);
        if (vr != null) writeVar(vr, val);
      }
      if (lex.peek() == ',') {
        lex.pos++;
      } else {
        break;
      }
      if (lex.pos == loopBefore) break;
    }
  }

  private boolean hasTopLevelEqualsBeforeComma(MumpsLexer lex) {
    int p = lex.pos;
    int depth = 0;
    boolean inQ = false;
    while (p < lex.len) {
      char c = lex.src.charAt(p++);
      if (inQ) {
        if (c == '"') {
          if (p < lex.len && lex.src.charAt(p) == '"') p++;
          else inQ = false;
        }
      } else {
        if (c == '"') inQ = true;
        else if (c == '(') depth++;
        else if (c == ')') depth--;
        else if (depth == 0) {
          if (c == '=') return true;
          if (c == ',' || c == ' ' || c == '\t' || c == ';') return false;
        }
      }
    }
    return false;
  }

  private static String setExtract(String cur, int from, int to, String repl) {
    if (from < 1) from = 1;
    if (to < from) to = from;
    StringBuilder sb = new StringBuilder(cur == null ? "" : cur);
    while (sb.length() < from - 1) sb.append(' ');
    int start = from - 1;
    int end = Math.min(sb.length(), to);
    sb.replace(start, end, repl == null ? "" : repl);
    return sb.toString();
  }

  private void execKill(MumpsLexer lex) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      if (lex.peek() == '(') {
        // Exclusive kill: K (A,B) keeps only A,B
        lex.pos++;
        Set<String> keep = new HashSet<>();
        while (!lex.eof() && lex.peek() != ')') {
          int before = lex.pos;
          String v = lex.readIdent();
          if (!v.isEmpty()) keep.add(resolveAlias(v));
          if (lex.peek() == ',') lex.pos++;
          else if (lex.pos == before) lex.pos++;
        }
        if (lex.peek() == ')') lex.pos++;
        locals.keySet().retainAll(keep);
      } else {
        VarRef vr = exprEval.parseVarRef(lex);
        if (vr != null) killVar(vr);
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private void execNew(MumpsLexer lex) {
    Frame frame = callStack.peek();
    if (frame == null) return;
    while (!lex.eof() && !lex.atCommandTerminator()) {
      if (lex.peek() == '(') {
        // Exclusive NEW: N (A,B) saves & clears everything EXCEPT A,B
        lex.pos++;
        Set<String> keep = new HashSet<>();
        while (!lex.eof() && lex.peek() != ')') {
          int before = lex.pos;
          String v = lex.readIdent();
          if (!v.isEmpty()) keep.add(resolveAlias(v));
          if (lex.peek() == ',') lex.pos++;
          else if (lex.pos == before) lex.pos++;
        }
        if (lex.peek() == ')') lex.pos++;
        List<String> toNew = new ArrayList<>();
        for (String k : locals.keySet()) {
          if (!keep.contains(k)) toNew.add(k);
        }
        for (String k : toNew) {
          saveLocalForNew(frame, k);
          locals.remove(k);
        }
      } else if (lex.peek() == '@') {
        // Indirect NEW: N @expr or N @(expr)
        lex.pos++;
        String ind = exprEval.evalAtom(lex);
        if (!ind.isBlank()) execNew(new MumpsLexer(ind));
      } else if (lex.peek() == '$') {
        lex.pos++;
        lex.readIdent(); // e.g. N $ETRAP -> ignore
      } else {
        String v = lex.readIdent();
        if (!v.isEmpty()) {
          saveLocalForNew(frame, v);
          locals.remove(resolveAlias(v));
        }
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private void execNewAll() {
    Frame frame = callStack.peek();
    if (frame == null || frame.savedAllLocals) return;
    frame.savedAllLocals = true;
    frame.fullBackup = new HashMap<>(locals);
    locals.clear();
  }

  private void saveLocalForNew(Frame frame, String varName) {
    // If another param in this frame is pass-by-ref aliased to varName (e.g. D DOMAIN(.X) + N X),
    // detach caller's varName into a hidden slot so S OUT=... still mutates caller's X while N X gets a fresh local!
    boolean hasIncomingRef = false;
    for (var e : frame.refAliases.entrySet()) {
      if (!e.getKey().equals(varName) && varName.equals(e.getValue())) {
        hasIncomingRef = true;
        break;
      }
    }
    if (hasIncomingRef && !frame.repointedRefs.containsKey(varName)) {
      String hidden = "%REF_" + callStack.size() + "_" + varName;
      MumpsGlobalTree.Node cur = locals.get(varName);
      if (cur != null) locals.put(hidden, cur);
      else locals.remove(hidden);
      frame.repointedRefs.put(varName, hidden);
      for (var e : frame.refAliases.entrySet()) {
        if (!e.getKey().equals(varName) && varName.equals(e.getValue())) {
          e.setValue(hidden);
        }
      }
    }
    // NEWing a variable inside a frame shadows any pass-by-ref alias of the same name in this frame
    frame.refAliases.remove(varName);
    if (frame.newedVars.add(varName)) {
      MumpsGlobalTree.Node existing = locals.get(varName);
      frame.savedLocals.put(varName, existing == null ? null : existing.deepCopy());
    }
  }

  private void popFrame() {
    Frame f = callStack.poll();
    if (f == null) return;
    if (f.savedAllLocals && f.fullBackup != null) {
      locals.clear();
      locals.putAll(f.fullBackup);
      return;
    }
    for (var e : f.savedLocals.entrySet()) {
      if (e.getValue() == null) {
        locals.remove(e.getKey());
      } else {
        locals.put(e.getKey(), e.getValue());
      }
    }
    for (var e : f.repointedRefs.entrySet()) {
      MumpsGlobalTree.Node updated = locals.remove(e.getValue());
      if (updated == null) {
        locals.remove(e.getKey());
      } else {
        locals.put(e.getKey(), updated);
      }
    }
  }

  private boolean execIf(MumpsLexer lex) {
    boolean allTrue = true;
    while (!lex.eof() && !lex.atCommandTerminator()) {
      boolean v = MumpsLexer.toBool(exprEval.evalExpr(lex));
      if (!v) {
        allTrue = false;
        skipCommandArgs(lex);
        break;
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
    testFlag = allTrue;
    return allTrue;
  }

  private boolean execGoto(MumpsLexer lex, ExecSignal sig) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      String tag = "";
      int offset = 0;
      String rtn = "";
      if (lex.peek() == '@') {
        lex.pos++;
        String ind = exprEval.evalAtom(lex);
        MumpsLexer il = new MumpsLexer(ind);
        if (il.peek() != '^') tag = il.readLabel();
        if (il.peek() == '+') {
          il.pos++;
          offset = (int) MumpsLexer.toNum(exprEval.evalExpr(il));
        }
        if (il.peek() == '^') {
          il.pos++;
          rtn = il.readIdent();
        }
      } else {
        if (lex.peek() != '^') tag = lex.readLabel();
        if (lex.peek() == '+') {
          lex.pos++;
          offset = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
        }
        if (lex.peek() == '^') {
          lex.pos++;
          rtn = lex.readIdent();
        }
      }
      boolean cond = true;
      if (lex.peek() == ':') {
        lex.pos++;
        cond = MumpsLexer.toBool(exprEval.evalExpr(lex));
      }
      if (cond) {
        sig.action = FlowAction.GOTO;
        sig.gotoTag = tag;
        sig.gotoOffset = offset;
        sig.gotoRtn = rtn;
        return true;
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
    return false;
  }

  private void execDoArgs(MumpsLexer lex) {
    while (!lex.eof() && !lex.atCommandTerminator() && !budgetExceeded) {
      String tag = "";
      String rtn = "";
      List<CallArg> args = List.of();
      if (lex.peek() == '@') {
        lex.pos++;
        String ind = exprEval.evalAtom(lex);
        MumpsLexer il = new MumpsLexer(ind);
        if (il.peek() != '^') tag = il.readLabel();
        if (il.peek() == '^') {
          il.pos++;
          rtn = il.readIdent();
        }
        if (il.peek() == '(') args = exprEval.parseCallArgs(il);
      } else {
        if (lex.peek() != '^') tag = lex.readLabel();
        if (lex.peek() == '^') {
          lex.pos++;
          rtn = lex.readIdent();
        }
        if (lex.peek() == '(') {
          args = exprEval.parseCallArgs(lex);
        }
      }
      boolean cond = true;
      if (lex.peek() == ':') {
        lex.pos++;
        cond = MumpsLexer.toBool(exprEval.evalExpr(lex));
      }
      if (cond && (!tag.isEmpty() || !rtn.isEmpty())) {
        callDo(tag, rtn, args);
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private int execFor(ParsedRoutine pr, int lineIdx, int baseDotLevel, MumpsLexer lex, boolean argless, ExecSignal outerSig) {
    int maxNextIdx = lineIdx + 1;
    if (argless) {
      lex.skipSpaces();
      String body = lex.pos < lex.len ? lex.src.substring(lex.pos) : "";
      while (!budgetExceeded) {
        ExecSignal bodySig = new ExecSignal();
        int nxt = execLineWithDotContext(pr, lineIdx, baseDotLevel, body, bodySig);
        if (nxt > maxNextIdx) maxNextIdx = nxt;
        if (bodySig.action == FlowAction.QUIT_SUB) {
          // QUIT inside FOR exits ONLY the FOR loop!
          break;
        }
        if (bodySig.action == FlowAction.GOTO) {
          outerSig.action = FlowAction.GOTO;
          outerSig.gotoTag = bodySig.gotoTag;
          outerSig.gotoRtn = bodySig.gotoRtn;
          outerSig.gotoOffset = bodySig.gotoOffset;
          return maxNextIdx;
        }
      }
      return maxNextIdx;
    }

    lex.skipSpaces();
    VarRef loopVar = exprEval.parseVarRef(lex);
    if (lex.peek() == '=') lex.pos++;

    // Collect FOR clauses until space/EOL
    List<String> clauses = new ArrayList<>();
    int clauseStart = lex.pos;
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
          depth--;
          lex.pos++;
        } else if (depth == 0 && (c == ' ' || c == '\t' || c == ';')) {
          clauses.add(lex.src.substring(clauseStart, lex.pos));
          break;
        } else if (depth == 0 && c == ',') {
          clauses.add(lex.src.substring(clauseStart, lex.pos));
          lex.pos++;
          clauseStart = lex.pos;
        } else {
          lex.pos++;
        }
      }
    }
    if (lex.eof() && clauseStart < lex.len) {
      clauses.add(lex.src.substring(clauseStart, lex.len));
    }
    lex.skipSpaces();
    String body = lex.pos < lex.len ? lex.src.substring(lex.pos) : "";

    outer:
    for (String clause : clauses) {
      if (budgetExceeded) break;
      List<String> parts = splitTopLevelColons(clause);
      if (parts.size() == 1) {
        String v = exprEval.evalString(parts.get(0));
        if (loopVar != null) writeVar(loopVar, v);
        ExecSignal bodySig = new ExecSignal();
        int nxt = execLineWithDotContext(pr, lineIdx, baseDotLevel, body, bodySig);
        if (nxt > maxNextIdx) maxNextIdx = nxt;
        if (bodySig.action == FlowAction.QUIT_SUB) break;
        if (bodySig.action == FlowAction.GOTO) {
          outerSig.action = FlowAction.GOTO;
          outerSig.gotoTag = bodySig.gotoTag;
          outerSig.gotoRtn = bodySig.gotoRtn;
          outerSig.gotoOffset = bodySig.gotoOffset;
          return maxNextIdx;
        }
      } else {
        double cur = MumpsLexer.toNum(exprEval.evalString(parts.get(0)));
        double inc = MumpsLexer.toNum(exprEval.evalString(parts.get(1)));
        boolean hasEnd = parts.size() >= 3 && !parts.get(2).isBlank();
        double end = hasEnd ? MumpsLexer.toNum(exprEval.evalString(parts.get(2))) : 0.0;
        if (loopVar != null) writeVar(loopVar, MumpsLexer.numToStr(cur));
        while (!budgetExceeded) {
          if (hasEnd) {
            if (inc > 0 && cur > end + 1e-12) break;
            if (inc < 0 && cur < end - 1e-12) break;
          }
          ExecSignal bodySig = new ExecSignal();
          int nxt = execLineWithDotContext(pr, lineIdx, baseDotLevel, body, bodySig);
          if (nxt > maxNextIdx) maxNextIdx = nxt;
          if (bodySig.action == FlowAction.QUIT_SUB) break outer;
          if (bodySig.action == FlowAction.GOTO) {
            outerSig.action = FlowAction.GOTO;
            outerSig.gotoTag = bodySig.gotoTag;
            outerSig.gotoRtn = bodySig.gotoRtn;
            outerSig.gotoOffset = bodySig.gotoOffset;
            return maxNextIdx;
          }
          if (inc == 0.0) {
            // ANSI MUMPS F I=start:0 loops infinitely; loop body mutates I directly
            continue;
          }
          cur = (loopVar != null ? MumpsLexer.toNum(readVar(loopVar)) : cur) + inc;
          if (loopVar != null) writeVar(loopVar, MumpsLexer.numToStr(cur));
        }
      }
    }
    return maxNextIdx;
  }

  private static List<String> splitTopLevelColons(String s) {
    List<String> out = new ArrayList<>(3);
    int depth = 0;
    boolean inQ = false;
    int start = 0;
    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      if (inQ) {
        if (c == '"') {
          if (i + 1 < s.length() && s.charAt(i + 1) == '"') i++;
          else inQ = false;
        }
      } else {
        if (c == '"') inQ = true;
        else if (c == '(') depth++;
        else if (c == ')') depth--;
        else if (depth == 0 && c == ':') {
          out.add(s.substring(start, i));
          start = i + 1;
        }
      }
    }
    out.add(s.substring(start));
    return out;
  }

  private void execMerge(MumpsLexer lex) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      VarRef dst = exprEval.parseVarRef(lex);
      if (lex.peek() == '=') lex.pos++;
      VarRef src = exprEval.parseVarRef(lex);
      if (dst != null && src != null) {
        mergeVars(dst, src);
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private void execXecute(MumpsLexer lex, ExecSignal sig) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      String code = exprEval.evalExpr(lex);
      boolean cond = true;
      if (lex.peek() == ':') {
        lex.pos++;
        cond = MumpsLexer.toBool(exprEval.evalExpr(lex));
      }
      if (cond && !code.isBlank()) {
        // Fast-path standard VistA ^%ZOSF("TEST") / UPPERCASE / LOWERCASE XECUTE idioms
        if (code.contains("$T(^@X)") || code.contains("$ZSEARCH") || (code.contains("X]\"\"") && code.contains("ZOSF"))) {
          String xRtn = getLocal("X", List.of());
          testFlag = !xRtn.isEmpty() && loader.load(xRtn) != null;
        } else {
          ExecSignal sub = new ExecSignal();
          execLineCommands(code, sub);
          if (sub.action == FlowAction.GOTO) {
            sig.action = FlowAction.GOTO;
            sig.gotoTag = sub.gotoTag;
            sig.gotoRtn = sub.gotoRtn;
            sig.gotoOffset = sub.gotoOffset;
            return;
          }
        }
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private void execWrite(MumpsLexer lex) {
    while (!lex.eof() && !lex.atCommandTerminator()) {
      char c = lex.peek();
      if (c == '!') {
        lex.pos++;
        writeBuffer.append('\n');
      } else if (c == '#') {
        lex.pos++;
      } else if (c == '?') {
        lex.pos++;
        exprEval.evalExpr(lex);
      } else if (c == '*') {
        lex.pos++;
        int ch = (int) MumpsLexer.toNum(exprEval.evalExpr(lex));
        if (ch >= 0 && ch <= 65535) writeBuffer.append((char) ch);
      } else {
        writeBuffer.append(exprEval.evalExpr(lex));
      }
      if (lex.peek() == ',') lex.pos++;
      else break;
    }
  }

  private void skipCommandArgs(MumpsLexer lex) {
    lex.skipSpaces();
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
        } else if (c == ' ' || c == '\t' || c == ';') {
          break;
        } else {
          lex.pos++;
        }
      }
    }
  }

  // ==================== Variable & Global Operations ====================

  private String resolveAlias(String varName) {
    String cur = varName;
    for (Frame f : callStack) {
      if (f.newedVars.contains(cur)) {
        return cur;
      }
      String mapped = f.refAliases.get(cur);
      if (mapped != null) {
        cur = mapped;
      }
    }
    return cur;
  }

  private MumpsGlobalTree.Node findLocalNode(String varName, List<String> subs) {
    MumpsGlobalTree.Node cur = locals.get(resolveAlias(varName));
    if (cur == null) return null;
    if (subs == null || subs.isEmpty()) return cur;
    for (String s : subs) {
      if (cur.children == null) return null;
      cur = cur.children.get(s);
      if (cur == null) return null;
    }
    return cur;
  }

  public VarRef resolveNaked(List<String> nakedSubs) {
    if (lastGlobalName.isEmpty()) return null;
    List<String> subs = new ArrayList<>();
    if (!lastGlobalSubs.isEmpty()) {
      subs.addAll(lastGlobalSubs.subList(0, lastGlobalSubs.size() - 1));
    }
    subs.addAll(nakedSubs);
    return new VarRef(true, lastGlobalName, subs);
  }

  private void recordGlobalRef(VarRef ref) {
    if (ref.isGlobal()) {
      lastGlobalName = ref.name();
      lastGlobalSubs = ref.subs();
      tracedGlobals.add("^" + ref.name());
      if (!"TMP".equals(ref.name()) && !"UTILITY".equals(ref.name()) && !"XTMP".equals(ref.name())) {
        if (globals.data(ref.name(), List.of()) == 0) {
          emptyGlobals.add("^" + ref.name());
        } else if (!ref.subs().isEmpty()) {
          String s0 = ref.subs().get(0);
          if (globals.data(ref.name(), List.of(s0)) == 0 && (s0.matches("[0-9]+(\\.[0-9]+)?") || s0.equals("B") || s0.equals("AC") || s0.equals("C"))) {
            emptyGlobals.add("^" + ref.name() + "(" + s0);
          }
        }
      }
    }
  }

  public String readVar(VarRef ref) {
    return readVarOrDefault(ref, "");
  }

  public String readVarOrDefault(VarRef ref, String def) {
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      int d = globals.data(ref.name(), ref.subs());
      if ((d & 1) == 0) return def;
      return globals.get(ref.name(), ref.subs());
    }
    MumpsGlobalTree.Node n = findLocalNode(ref.name(), ref.subs());
    return (n != null && n.value != null) ? n.value : def;
  }

  public void writeVar(VarRef ref, String val) {
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      globals.set(ref.name(), ref.subs(), val);
    } else {
      setLocal(ref.name(), ref.subs(), val);
    }
  }

  public void killVar(VarRef ref) {
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      globals.kill(ref.name(), ref.subs());
    } else {
      String key = resolveAlias(ref.name());
      if (ref.subs().isEmpty()) {
        locals.remove(key);
        return;
      }
      MumpsGlobalTree.Node root = locals.get(key);
      if (root == null) return;
      killLocalRec(root, ref.subs(), 0);
      if (!root.hasValue() && !root.hasChildren()) locals.remove(key);
    }
  }

  private void killLocalRec(MumpsGlobalTree.Node cur, List<String> subs, int idx) {
    if (cur.children == null) return;
    String s = subs.get(idx);
    if (idx == subs.size() - 1) {
      cur.children.remove(s);
      return;
    }
    MumpsGlobalTree.Node nxt = cur.children.get(s);
    if (nxt == null) return;
    killLocalRec(nxt, subs, idx + 1);
    if (!nxt.hasValue() && !nxt.hasChildren()) cur.children.remove(s);
  }

  public int dataVar(VarRef ref) {
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      return globals.data(ref.name(), ref.subs());
    }
    MumpsGlobalTree.Node n = findLocalNode(ref.name(), ref.subs());
    return n == null ? 0 : n.dataCode();
  }

  public String orderVar(VarRef ref, int dir) {
    if (ref.subs().isEmpty()) return "";
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      return globals.order(ref.name(), ref.subs(), dir);
    }
    List<String> parentSubs = ref.subs().subList(0, ref.subs().size() - 1);
    String curKey = ref.subs().get(ref.subs().size() - 1);
    MumpsGlobalTree.Node parent = findLocalNode(ref.name(), parentSubs);
    if (parent == null || parent.children == null || parent.children.isEmpty()) return "";
    if (dir >= 0) {
      if (curKey.isEmpty()) return parent.children.firstKey();
      String nxt = parent.children.higherKey(curKey);
      return nxt == null ? "" : nxt;
    } else {
      if (curKey.isEmpty()) return parent.children.lastKey();
      String prev = parent.children.lowerKey(curKey);
      return prev == null ? "" : prev;
    }
  }

  public String queryVar(VarRef ref) {
    if (ref.isGlobal()) {
      recordGlobalRef(ref);
      return globals.query(ref.name(), ref.subs());
    }
    MumpsGlobalTree.Node root = locals.get(resolveAlias(ref.name()));
    if (root == null) return "";
    MumpsGlobalTree tmp = new MumpsGlobalTree();
    copyNodeIntoTree(tmp, ref.name(), new ArrayList<>(), root);
    return tmp.query(ref.name(), ref.subs(), false);
  }

  private void mergeVars(VarRef dst, VarRef src) {
    if (src.isGlobal()) recordGlobalRef(src);
    if (dst.isGlobal()) recordGlobalRef(dst);

    MumpsGlobalTree.Node srcNode;
    if (src.isGlobal()) {
      MumpsGlobalTree mat = globals.materializedCopy(src.name(), src.subs());
      srcNode = mat.findNode(src.name(), src.subs());
    } else {
      srcNode = findLocalNode(src.name(), src.subs());
    }
    if (srcNode == null) return;
    MumpsGlobalTree.Node copy = srcNode.deepCopy();

    if (dst.isGlobal()) {
      writeNodeIntoGlobal(dst.name(), new ArrayList<>(dst.subs()), copy);
    } else {
      String key = resolveAlias(dst.name());
      MumpsGlobalTree.Node target = locals.computeIfAbsent(key, k -> new MumpsGlobalTree.Node());
      for (String s : dst.subs()) {
        target = target.ensureChildren().computeIfAbsent(s, k -> new MumpsGlobalTree.Node());
      }
      mergeLocalNodes(target, copy);
    }
  }

  private void writeNodeIntoGlobal(String gname, List<String> path, MumpsGlobalTree.Node node) {
    if (node.value != null) {
      globals.set(gname, path, node.value);
    }
    if (node.children != null) {
      for (var e : node.children.entrySet()) {
        path.add(e.getKey());
        writeNodeIntoGlobal(gname, path, e.getValue());
        path.remove(path.size() - 1);
      }
    }
  }

  private static void mergeLocalNodes(MumpsGlobalTree.Node dst, MumpsGlobalTree.Node src) {
    if (src.value != null) dst.value = src.value;
    if (src.children != null) {
      for (var e : src.children.entrySet()) {
        MumpsGlobalTree.Node child = dst.ensureChildren().computeIfAbsent(e.getKey(), k -> new MumpsGlobalTree.Node());
        mergeLocalNodes(child, e.getValue());
      }
    }
  }

  private static void copyNodeIntoTree(MumpsGlobalTree tree, String root, List<String> path, MumpsGlobalTree.Node node) {
    if (node.value != null) tree.set(root, path, node.value);
    if (node.children != null) {
      for (var e : node.children.entrySet()) {
        path.add(e.getKey());
        copyNodeIntoTree(tree, root, path, e.getValue());
        path.remove(path.size() - 1);
      }
    }
  }

  private void setLocalDirect(String key, List<String> subs, String val) {
    MumpsGlobalTree.Node cur = locals.computeIfAbsent(key, k -> new MumpsGlobalTree.Node());
    for (String s : subs) {
      cur = cur.ensureChildren().computeIfAbsent(s, k -> new MumpsGlobalTree.Node());
    }
    cur.value = val == null ? "" : val;
  }

  public String evalTextRef(String spec) {
    if (spec == null || spec.isEmpty()) return "";
    String tag = "";
    int offset = 0;
    String rtn = currentRoutine;
    int caret = spec.indexOf('^');
    String left = caret >= 0 ? spec.substring(0, caret) : spec;
    if (caret >= 0) {
      rtn = spec.substring(caret + 1).trim();
      if (rtn.startsWith("@")) {
        rtn = exprEval.evalString(rtn.substring(1));
      }
    }
    int plus = left.indexOf('+');
    if (plus >= 0) {
      tag = left.substring(0, plus).trim();
      String offExpr = left.substring(plus + 1).trim();
      offset = (int) MumpsLexer.toNum(exprEval.evalString(offExpr));
    } else {
      tag = left.trim();
    }
    if (tag.startsWith("@")) {
      tag = exprEval.evalString(tag.substring(1));
    }
    ParsedRoutine pr = loader.load(rtn);
    if (pr == null) return "";
    int idx = pr.resolveOffset(tag, offset);
    return (idx >= 0 && idx < pr.lines.size()) ? pr.lines.get(idx).rawLine() : "";
  }

  // ==================== Fast-Path Hooks into VistaKernelLib ====================

  private String argVal(List<CallArg> args, int idx) {
    if (args == null || idx >= args.size()) return "";
    CallArg a = args.get(idx);
    if (a.isOmitted()) return "";
    if (a.isRef()) return getLocal(a.valueOrRefName(), List.of());
    return a.valueOrRefName();
  }

  private static final String[] MONTHS_TITLE = {
      "", "Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
  };

  private static String vistaFmte(String fm, String flags) {
    if (fm == null || fm.isBlank()) return "";
    String f = flags == null ? "" : flags.trim().toUpperCase(Locale.ROOT);
    if (f.isEmpty() || f.startsWith("1")) {
      String out = VistaKernelLib.fmte(fm, flags);
      // VistA default $$FMTE^XLFDT uses Title Case month names ("Dec 05, 2026") unless "U" flag set
      if (!f.contains("U") && out.length() >= 3) {
        String pfx = out.substring(0, 3);
        for (int i = 1; i <= 12; i++) {
          if (MONTHS_TITLE[i].equalsIgnoreCase(pfx)) {
            return MONTHS_TITLE[i] + out.substring(3);
          }
        }
      }
      return out;
    }
    if (f.startsWith("5") || f.startsWith("2")) {
      return VistaKernelLib.fmte(fm, flags);
    }
    return null; // fall through to real XLFDT.m for uncommon flags
  }

  private String tryFastPathExtrinsic(String tag, String rtn, List<CallArg> args) {
    String r = rtn.toUpperCase(Locale.ROOT);
    String t = tag.toUpperCase(Locale.ROOT);
    if ("XLFDT".equals(r)) {
      return switch (t) {
        case "NOW" -> VistaKernelLib.nowFm();
        case "DT" -> VistaKernelLib.dtFm();
        case "FMTE" -> vistaFmte(argVal(args, 0), argVal(args, 1));
        case "FMTHL7" -> vistaFmToHl7(argVal(args, 0));
        case "HL7TFM" -> vistaHl7ToFm(argVal(args, 0));
        case "TZ" -> {
          String off = java.time.ZonedDateTime.now(java.time.ZoneId.of("America/New_York")).getOffset().getId().replace(":", "");
          yield "Z".equals(off) ? "+0000" : off;
        }
        case "FMADD" -> (args == null || args.size() <= 2)
            ? VistaKernelLib.fmAdd(argVal(args, 0), (int) MumpsLexer.toNum(argVal(args, 1)))
            : null;
        case "FMDIFF" -> {
          String mode = argVal(args, 2);
          if (mode.isEmpty() || "1".equals(mode)) {
            yield Long.toString(VistaKernelLib.fmDiff(argVal(args, 0), argVal(args, 1)));
          }
          yield null; // let XLFDT.m compute seconds/time-diff modes 2 & 3 accurately
        }
        default -> null;
      };
    }
    if ("XLFSTR".equals(r)) {
      return switch (t) {
        case "UP" -> VistaKernelLib.up(argVal(args, 0));
        case "LOW" -> VistaKernelLib.low(argVal(args, 0));
        case "TRIMLR" -> VistaKernelLib.trim(argVal(args, 0));
        case "REPEAT" -> VistaKernelLib.repeat(argVal(args, 0), (int) MumpsLexer.toNum(argVal(args, 1)));
        case "LJ" -> VistaKernelLib.lj(argVal(args, 0), (int) MumpsLexer.toNum(argVal(args, 1)));
        case "RJ" -> VistaKernelLib.rj(argVal(args, 0), (int) MumpsLexer.toNum(argVal(args, 1)));
        case "REPLACE" -> evalXlfstrReplace(args);
        default -> null;
      };
    }
    if ("XHDLXM".equals(r) && "ESCAPE".equals(t)) {
      String s = argVal(args, 0);
      return s.replace("&", "&amp;")
          .replace("<", "&lt;")
          .replace(">", "&gt;")
          .replace("\"", "&quot;")
          .replace("'", "&apos;");
    }
    if ("XPAR".equals(r) && "GET".equals(t)) {
      String fmt = argVal(args, 3).trim().toUpperCase(Locale.ROOT);
      String ent = argVal(args, 0);
      String param = argVal(args, 1);
      String inst = argVal(args, 2);
      String duz = getLocal("DUZ", List.of());
      String duz2 = getLocal("DUZ", List.of("2"));
      tracedGlobals.add("^XTV");
      String resolvedEnt = resolveXparEntityForParam(ent, param);
      String rawVal = kernel.withUser(duz, duz2).xparGet(resolvedEnt, param, inst.isEmpty() ? "1" : inst);
      if (rawVal.isEmpty() || fmt.isEmpty() || "I".equals(fmt) || "Q".equals(fmt)) {
        return rawVal;
      }
      String extVal = resolveXparExternal(param, rawVal);
      if ("E".equals(fmt)) return extVal;
      if ("B".equals(fmt)) return rawVal + "^" + extVal;
      return rawVal;
    }
    if ("DIQ".equals(r) && "GET1".equals(t)) {
      return evalDiqGet1Tree(
          argVal(args, 0),
          argVal(args, 1),
          argVal(args, 2),
          argVal(args, 3),
          args != null && args.size() >= 5 ? argVal(args, 4) : "");
    }
    if ("DILFD".equals(r)) {
      return switch (t) {
        case "EXTERNAL" -> resolveDdExternal(argVal(args, 0), argVal(args, 1), argVal(args, 3));
        case "ROOT" -> {
          String f = argVal(args, 0).trim();
          String gl = globals.get("DIC", List.of(f, "0", "GL"));
          if (gl.isEmpty()) yield "";
          boolean closed = MumpsLexer.toBool(argVal(args, 2));
          if (!closed) yield gl;
          yield closeGlobalRef(gl);
        }
        case "VFILE" -> {
          String f = argVal(args, 0).trim();
          boolean ok = !f.isEmpty() && (((globals.data("DIC", List.of(f, "0")) & 1) != 0)
              || ((globals.data("DD", List.of(f, "0")) & 1) != 0));
          yield ok ? "1" : "0";
        }
        case "VFIELD" -> {
          String f = argVal(args, 0).trim();
          String fld = argVal(args, 1).trim();
          boolean ok = !f.isEmpty() && !fld.isEmpty() && (((globals.data("DD", List.of(f, fld, "0")) & 1) != 0)
              || ("0".equals(f) && "0".equals(fld)));
          yield ok ? "1" : "0";
        }
        case "CREF" -> closeGlobalRef(argVal(args, 0));
        case "OREF" -> openGlobalRef(argVal(args, 0));
        default -> null;
      };
    }
    if ("DILF".equals(r)) {
      return switch (t) {
        case "CREF" -> closeGlobalRef(argVal(args, 0));
        case "OREF" -> openGlobalRef(argVal(args, 0));
        default -> null;
      };
    }
    if ("DIC".equals(r) && "FIND1".equals(t)) {
      String hit = evalDicFind1Tree(argVal(args, 0), argVal(args, 3), argVal(args, 4));
      if (hit != null) return hit;
    }
    if ("DID".equals(r) && "GET1".equals(t)) {
      String f = argVal(args, 0).trim();
      String fld = argVal(args, 1).trim();
      String attr = argVal(args, 3).trim().toUpperCase(Locale.ROOT);
      if (fld.isEmpty()) {
        if ("NAME".equals(attr)) return VistaGlobalStore.pieceOf(globals.get("DIC", List.of(f, "0")), "^", 1);
        if ("GLOBAL NAME".equals(attr)) return globals.get("DIC", List.of(f, "0", "GL"));
        return "";
      }
      String dd0 = globals.get("DD", List.of(f, fld, "0"));
      if (dd0.isEmpty()) return "";
      String spec = VistaGlobalStore.pieceOf(dd0, "^", 2);
      return switch (attr) {
        case "LABEL" -> VistaGlobalStore.pieceOf(dd0, "^", 1);
        case "TITLE" -> globals.get("DD", List.of(f, fld, ".1"));
        case "AUDIT" -> switch (globals.get("DD", List.of(f, fld, "AUDIT"))) {
          case "y" -> "YES, ALWAYS";
          case "e" -> "EDITED OR DELETED";
          case "n" -> "NO";
          default -> "";
        };
        case "SPECIFIER" -> spec;
        case "POINTER" -> VistaGlobalStore.pieceOf(dd0, "^", 3);
        case "GLOBAL SUBSCRIPT LOCATION" -> VistaGlobalStore.pieceOf(dd0, "^", 4);
        case "MULTIPLE-VALUED" -> (!spec.isEmpty() && Character.isDigit(spec.charAt(0))) ? "1" : "0";
        case "TYPE" -> {
          if (spec.contains("P")) yield "POINTER";
          if (spec.contains("S")) yield "SET";
          if (spec.contains("D")) yield "DATE/TIME";
          if (spec.contains("N")) yield "NUMERIC";
          if (spec.contains("W")) yield "WORD-PROCESSING";
          if (spec.contains("C")) yield "COMPUTED";
          if (spec.contains("V")) yield "VARIABLE-POINTER";
          yield "FREE TEXT";
        }
        default -> "";
      };
    }
    if ("ICDEX".equals(r) && "ICDDX".equals(t)) {
      String code = argVal(args, 0).trim();
      String v = evalIcdDxTree(code);
      if (v != null) return v;
    }
    if ("ICDXCODE".equals(r) && "ICDDATA".equals(t)) {
      String code = argVal(args, 1).trim();
      String v = evalIcdDxTree(code);
      if (v != null) return v;
    }
    if (("ICDXCODE".equals(r) || "ICDEX".equals(r)) && "STATCHK".equals(t)) {
      String a0 = argVal(args, 0).trim();
      String a1 = argVal(args, 1).trim();
      String code = (a0.matches("1|2|30|31|ICD|10D|ICP|10P") && !a1.isEmpty()) ? a1 : a0;
      String v = evalIcdDxTree(code);
      if (v != null) {
        String ien = VistaGlobalStore.pieceOf(v, "^", 1);
        return "1^" + ien + "^3151001";
      }
    }
    if ("LEXSRC2".equals(r) && "STATCHK".equals(t)) {
      String code = argVal(args, 0).trim();
      if (!code.isEmpty()) {
        String lien = globals.order("LEX", List.of("757.02", "CODE", code + " ", ""), 1);
        if (!lien.isEmpty()) {
          tracedGlobals.add("^LEX");
          return "1^" + lien + "^3151001^3151001";
        }
      }
    }
    if ("SDESUTIL".equals(r) && "GETTZOFFSET".equals(t)) {
      return vistaTzOffsetForDate(argVal(args, 0));
    }
    if ("XUPARAM".equals(r) && "KSP".equals(t)) {
      String what = argVal(args, 0).toUpperCase(Locale.ROOT);
      if ("INST".equals(what)) return "500";
      if ("WHERE".equals(what)) return "GOLD.VAINNOVATION.US";
      return "";
    }
    return null;
  }

  private boolean tryFastPathDo(String tag, String rtn, List<CallArg> args) {
    String r = rtn.toUpperCase(Locale.ROOT);
    String t = tag.toUpperCase(Locale.ROOT);
    if ("%DT".equals(r) && t.isEmpty()) {
      String x = getLocal("X", List.of()).trim();
      String flags = getLocal("%DT", List.of()).toUpperCase(Locale.ROOT);
      String y = parseVistaPercentDt(x, flags);
      setLocal("Y", List.of(), y);
      return true;
    }
    if ("DICRW".equals(r) && "DT".equals(t)) {
      setLocal("U", List.of(), "^");
      setLocal("DT", List.of(), VistaKernelLib.dtFm());
      return true;
    }
    if ("XPAR".equals(r) && "GETLST".equals(t) && args != null && args.size() >= 3) {
      String fmt = argVal(args, 3).trim().toUpperCase(Locale.ROOT);
      if (fmt.isEmpty()) fmt = "Q";
      String ent = argVal(args, 1);
      String param = argVal(args, 2);
      boolean isGbl = MumpsLexer.toBool(argVal(args, 5));
      String duz = getLocal("DUZ", List.of());
      String duz2 = getLocal("DUZ", List.of("2"));
      String resolvedEnt = resolveXparEntityForParam(ent, param);
      List<String> items = xparGetListFromAcTree(resolvedEnt, param, duz, duz2);
      if (items == null) {
        items = kernel.withUser(duz, duz2).xparGetListWinningEntity(resolvedEnt, param);
      }
      tracedGlobals.add("^XTV");
      // Clear ERR if passed by ref
      if (args.size() >= 5 && args.get(4).isRef()) {
        setLocal(args.get(4).valueOrRefName(), List.of(), "0");
      }
      CallArg target = args.get(0);
      VarRef outBase = null;
      if (isGbl) {
        outBase = exprEval.parseVarRefFromString(argVal(args, 0));
      } else if (target.isRef()) {
        String outVar = target.valueOrRefName();
        locals.remove(resolveAlias(outVar));
        outBase = new VarRef(false, outVar, List.of());
      }
      if (outBase != null) {
        writeVar(outBase, Integer.toString(items.size()));
        int seq = 0;
        for (String item : items) {
          seq++;
          String inst = VistaGlobalStore.pieceOf(item, "^", 1);
          String val = VistaGlobalStore.pieceOf(item, "^", 2);
          if ("I".equals(fmt)) {
            List<String> s = new ArrayList<>(outBase.subs());
            s.add(inst);
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), s), val);
          } else if ("E".equals(fmt)) {
            String extInst = resolveXparInstanceExternal(param, inst);
            String extVal = resolveXparExternal(param, val);
            List<String> s = new ArrayList<>(outBase.subs());
            s.add(Integer.toString(seq));
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), s), extInst + "^" + extVal);
          } else if ("B".equals(fmt)) {
            String extInst = resolveXparInstanceExternal(param, inst);
            String extVal = resolveXparExternal(param, val);
            List<String> sn = new ArrayList<>(outBase.subs());
            sn.addAll(List.of(Integer.toString(seq), "N"));
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), sn), inst + "^" + extInst);
            List<String> sv = new ArrayList<>(outBase.subs());
            sv.addAll(List.of(Integer.toString(seq), "V"));
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), sv), val + "^" + extVal);
          } else if ("N".equals(fmt)) {
            String extInst = resolveXparInstanceExternal(param, inst);
            String extVal = resolveXparExternal(param, val);
            List<String> s = new ArrayList<>(outBase.subs());
            s.add(extInst);
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), s), val + "^" + extVal);
          } else {
            List<String> s = new ArrayList<>(outBase.subs());
            s.add(Integer.toString(seq));
            writeVar(new VarRef(outBase.isGlobal(), outBase.name(), s), item);
          }
        }
      }
      return true;
    }
    if ("DIQ".equals(r) && "GETS".equals(t) && args != null && args.size() >= 5) {
      evalDiqGetsTree(
          argVal(args, 0),
          argVal(args, 1),
          argVal(args, 2),
          argVal(args, 3),
          argVal(args, 4),
          args.size() >= 6 ? argVal(args, 5) : "");
      return true;
    }
    if ("DID".equals(r) && "FIELD".equals(t) && args != null && args.size() >= 5) {
      if (evalDidFieldTree(args)) return true;
    }
    if ("DID".equals(r) && "FILE".equals(t) && args != null && args.size() >= 4) {
      if (evalDidFileTree(args)) return true;
    }
    if ("DIC".equals(r) && "LIST".equals(t) && args != null && args.size() >= 1) {
      if (evalDicListTree(args)) return true;
    }
    if ("DIC".equals(r) && "FIND".equals(t) && args != null && args.size() >= 5) {
      if (evalDicFindTree(args)) return true;
    }
    if ("XPAR".equals(r) && "ENVAL".equals(t) && args != null && args.size() >= 2) {
      // ENVAL^XPAR(.LIST, PARAM, INST, .ERR) -> LIST(ENT, INST) = VAL, LIST = count
      String param = argVal(args, 1);
      String wantInst = argVal(args, 2);
      tracedGlobals.add("^XTV");
      var idx = kernel.store().xparIndex();
      String pIen = idx.paramNameToIen().getOrDefault(param.trim().toUpperCase(Locale.ROOT), "");
      if (pIen.isEmpty() && kernel.store().exists("XTV898951", param.trim())) pIen = param.trim();
      CallArg target = args.get(0);
      if (target.isRef()) {
        String outVar = target.valueOrRefName();
        int count = 0;
        for (String vIen : idx.paramIenToValueIens().getOrDefault(pIen, List.of())) {
          String n0 = kernel.store().get("XTV89895", vIen, "0");
          String ent = VistaGlobalStore.pieceOf(n0, "^", 1);
          String inst = VistaGlobalStore.pieceOf(n0, "^", 3);
          if (!wantInst.isEmpty() && !wantInst.equals(inst)) continue;
          String val = kernel.store().get("XTV89895", vIen, "1");
          setLocal(outVar, List.of(ent, inst), val);
          count++;
        }
        setLocal(outVar, List.of(), Integer.toString(count));
      }
      return true;
    }
    if ("XPAR".equals(r) && "GETWP".equals(t) && args != null && args.size() >= 3) {
      String ent = argVal(args, 1);
      String param = argVal(args, 2);
      String inst = argVal(args, 3);
      String duz = getLocal("DUZ", List.of());
      String duz2 = getLocal("DUZ", List.of("2"));
      List<String> lines = kernel.withUser(duz, duz2).xparGetWP(ent, param, inst.isEmpty() ? "1" : inst);
      tracedGlobals.add("^XTV");
      CallArg target = args.get(0);
      if (target.isRef()) {
        String outVar = target.valueOrRefName();
        setLocal(outVar, List.of(), Integer.toString(lines.size()));
        for (int i = 0; i < lines.size(); i++) {
          setLocal(outVar, List.of(Integer.toString(i + 1), "0"), lines.get(i));
        }
      }
      return true;
    }
    if ("VADPT".equals(r)) {
      String dfn = getLocal("DFN", List.of());
      if ("DEM".equals(t)) {
        tracedGlobals.add("^DPT");
        var d = kernel.vadptDem(dfn);
        setLocal("VADM", List.of("1"), d.name());
        String ssnRaw = d.ssn();
        String ssnFmt = (ssnRaw != null && ssnRaw.length() == 9 && ssnRaw.matches("[0-9]{9}"))
            ? (ssnRaw.substring(0, 3) + "-" + ssnRaw.substring(3, 5) + "-" + ssnRaw.substring(5))
            : ssnRaw;
        setLocal("VADM", List.of("2"), ssnRaw + "^" + ssnFmt);
        setLocal("VADM", List.of("3"), d.dobFm() + "^" + formatFileManDiqDate(d.dobFm()));
        setLocal("VADM", List.of("4"), Integer.toString(d.age()));
        setLocal("VADM", List.of("5"), d.sexCode() + "^" + d.sexName());
        setLocal("VA", List.of("PID"), ssnFmt);
        setLocal("VA", List.of("BID"), (ssnRaw != null && ssnRaw.length() >= 4) ? ssnRaw.substring(ssnRaw.length() - 4) : "");
        return true;
      }
      if ("ADD".equals(t)) {
        tracedGlobals.add("^DPT");
        var a = kernel.vadptAdd(dfn);
        setLocal("VAPA", List.of("1"), a.getOrDefault("street1", ""));
        setLocal("VAPA", List.of("2"), a.getOrDefault("street2", ""));
        setLocal("VAPA", List.of("4"), a.getOrDefault("city", ""));
        setLocal("VAPA", List.of("5"), a.getOrDefault("state", ""));
        setLocal("VAPA", List.of("6"), a.getOrDefault("zip", ""));
        setLocal("VAPA", List.of("8"), a.getOrDefault("phone", ""));
        return true;
      }
      if ("ELIG".equals(t)) {
        tracedGlobals.add("^DPT");
        var e = kernel.vadptElig(dfn);
        setLocal("VAEL", List.of("1"), e.getOrDefault("primaryElig", ""));
        setLocal("VAEL", List.of("3"), ("Y".equals(e.get("sc")) ? "1" : "0") + "^" + e.getOrDefault("scPct", ""));
        setLocal("VAEL", List.of("4"), "Y".equals(e.get("veteran")) ? "1" : "0");
        return true;
      }
      if ("IN5".equals(t)) {
        tracedGlobals.add("^DPT");
        tracedGlobals.add("^DGPM");
        String varoot = getLocal("VAROOT", List.of()).trim();
        String root = varoot.isEmpty() ? "VAIP" : varoot;
        var in = kernel.vadptIn5(dfn);
        setLocal(root, List.of("5"), in.getOrDefault("ward", ""));
        setLocal(root, List.of("6"), in.getOrDefault("roomBed", ""));
        // Populate (1) movement IEN, (3) movement date, (13,1) admission date, (17)/(17,1) discharge from ^DGPM("ATID1"/"ATID3")
        String dMode = getLocal("VAIP", List.of("D")).trim().toUpperCase(Locale.ROOT);
        if ("LAST".equals(dMode) || "L".equals(dMode) || dMode.isEmpty()) {
          String admInv = globals.order("DGPM", List.of("ATID1", dfn, ""), 1);
          String admIen = admInv.isEmpty() ? "" : globals.order("DGPM", List.of("ATID1", dfn, admInv, ""), 1);
          if (!admIen.isEmpty()) {
            setLocal(root, List.of("1"), admIen);
            String adm0 = globals.get("DGPM", List.of(admIen, "0"));
            String admDt = VistaGlobalStore.pieceOf(adm0, "^", 1);
            String admDtPair = admDt + "^" + formatFileManDiqDate(admDt);
            setLocal(root, List.of("3"), admDtPair);
            setLocal(root, List.of("13"), admIen);
            setLocal(root, List.of("13", "1"), admDtPair);
            String disIen = VistaGlobalStore.pieceOf(adm0, "^", 17);
            if (disIen.isEmpty()) {
              String disInv = globals.order("DGPM", List.of("ATID3", dfn, ""), 1);
              disIen = disInv.isEmpty() ? "" : globals.order("DGPM", List.of("ATID3", dfn, disInv, ""), 1);
            }
            if (!disIen.isEmpty()) {
              String dis0 = globals.get("DGPM", List.of(disIen, "0"));
              String disDt = VistaGlobalStore.pieceOf(dis0, "^", 1);
              setLocal(root, List.of("17"), disIen);
              setLocal(root, List.of("17", "1"), disDt + "^" + formatFileManDiqDate(disDt));
            }
          }
        }
        return true;
      }
      if ("KVAR".equals(t) || "KVA".equals(t)) {
        for (String v : List.of("VADM", "VAPA", "VAEL", "VAIP", "VAIN", "VA", "VAERR")) {
          locals.remove(v);
        }
        return true;
      }
    }
    return false;
  }

  // ==================== Universal FileMan ^DIC / ^DD / XPAR External Resolvers ====================

  private record FileRoot(String gname, List<String> prefixSubs) {}

  private FileRoot resolveFileRoot(String fileNum) {
    return resolveFileRoot(fileNum, "");
  }

  /** Resolves both top-level FileMan files (^DIC(file,0,"GL")) AND subfiles via ^DD(sub,0,"UP") + ^DD(parent,"SB",sub,fld) + IENS. */
  private FileRoot resolveFileRoot(String fileNum, String iens) {
    if (fileNum == null || fileNum.isBlank()) return null;
    String f = fileNum.trim();
    String gl = globals.get("DIC", List.of(f, "0", "GL"));
    if (!gl.isEmpty()) {
      String trimmed = gl.trim();
      if (trimmed.endsWith(",")) trimmed = trimmed.substring(0, trimmed.length() - 1) + ")";
      else if (trimmed.endsWith("(")) trimmed = trimmed.substring(0, trimmed.length() - 1);
      VarRef vr = exprEval.parseVarRefFromString(trimmed);
      if (vr == null || !vr.isGlobal()) return null;
      return new FileRoot(vr.name(), vr.subs());
    }
    // Subfile resolution: walk ^DD(sub,0,"UP") up to top-level file
    String up = globals.get("DD", List.of(f, "0", "UP"));
    if (up.isEmpty()) return null;
    String parentFld = globals.order("DD", List.of(up, "SB", f, ""), 1);
    if (parentFld.isEmpty()) return null;
    String pdd0 = globals.get("DD", List.of(up, parentFld, "0"));
    String loc = VistaGlobalStore.pieceOf(pdd0, "^", 4);
    String subNode = loc.contains(";") ? loc.substring(0, loc.indexOf(';')) : "";
    if (subNode.isEmpty()) return null;
    // Extract parent IENS: skip first comma-piece (subfile IEN or empty for LIST^DIC ",1,")
    String parentIens = "";
    String parentIen = "";
    if (iens != null && !iens.isBlank()) {
      String[] parts = iens.split(",");
      if (parts.length >= 2) {
        parentIen = parts[1].trim();
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i < parts.length; i++) {
          if (i > 1) sb.append(',');
          sb.append(parts[i]);
        }
        parentIens = sb.toString();
      }
    }
    if (parentIen.isEmpty()) return null;
    FileRoot parentRoot = resolveFileRoot(up, parentIens);
    if (parentRoot == null) return null;
    List<String> subs = new ArrayList<>(parentRoot.prefixSubs());
    subs.add(parentIen);
    subs.add(subNode);
    return new FileRoot(parentRoot.gname(), subs);
  }

  private String evalDiqGet1Tree(String fileNum, String iens, String fieldNum, String flags) {
    return evalDiqGet1Tree(fileNum, iens, fieldNum, flags, "");
  }

  private String evalDiqGet1Tree(String fileNum, String iens, String fieldNum, String flags, String targetRoot) {
    if (fileNum == null || fileNum.isBlank() || iens == null || iens.isBlank() || fieldNum == null || fieldNum.isBlank()) return "";
    String f = fileNum.trim();
    String ien = iens.contains(",") ? iens.substring(0, iens.indexOf(',')).trim() : iens.trim();
    if (ien.isEmpty()) return "";
    String fld = fieldNum.trim();
    // FileMan $$GET1^DIQ accepts field names (e.g. "TYPE") in addition to numeric field numbers
    if (!fld.matches("[0-9]+(\\.[0-9]+)?|\\.[0-9]+")) {
      String byName = globals.order("DD", List.of(f, "B", fld, ""), 1);
      if (byName.isEmpty()) byName = globals.order("DD", List.of(f, "B", fld.toUpperCase(Locale.ROOT), ""), 1);
      if (!byName.isEmpty()) fld = byName;
    }
    String fl = flags == null ? "" : flags.toUpperCase(Locale.ROOT);
    FileRoot fr = resolveFileRoot(f, iens);
    if (fr == null) return kernel.diqGet1(f, ien, fld, fl);

    String dd0 = globals.get("DD", List.of(f, fld, "0"));
    String node = "0";
    int piece = 1;
    if (!dd0.isEmpty()) {
      String spec = VistaGlobalStore.pieceOf(dd0, "^", 2);
      String loc = VistaGlobalStore.pieceOf(dd0, "^", 4);
      // FileMan Computed Field (spec contains "C", MUMPS code in pieces 5..N of ^DD(f,fld,0))
      if (spec.contains("C") && diqExecDepth < 4) {
        String compCode = extractDdPiece5Plus(dd0);
        if (!compCode.isBlank()) {
          String computed = execScopedDdCode(compCode, ien, "", "X");
          if (computed.isEmpty() || fl.contains("I")) return computed;
          return resolveDdExternal(f, fld, computed, ien);
        }
      }
      // FileMan Word-Processing field in $$GET1^DIQ(file, iens, wpField, flags, targetRoot)
      if (!spec.isEmpty() && Character.isDigit(spec.charAt(0)) && targetRoot != null && !targetRoot.isBlank()) {
        StringBuilder sfNum = new StringBuilder();
        for (int i = 0; i < spec.length(); i++) {
          char c = spec.charAt(i);
          if ((c >= '0' && c <= '9') || c == '.') sfNum.append(c);
          else break;
        }
        String subSpec = VistaGlobalStore.pieceOf(globals.get("DD", List.of(sfNum.toString(), ".01", "0")), "^", 2);
        String subNode = loc.contains(";") ? loc.substring(0, loc.indexOf(';')) : "";
        if (subSpec.contains("W") && !subNode.isEmpty()) {
          VarRef dst = exprEval.parseVarRefFromString(targetRoot);
          if (dst != null) {
            List<String> wpPrefix = new ArrayList<>(fr.prefixSubs());
            wpPrefix.add(ien);
            wpPrefix.add(subNode);
            tracedGlobals.add("^" + fr.gname());
            String lineK = "0";
            int cnt = 0;
            while (cnt < 200) {
              List<String> probe = new ArrayList<>(wpPrefix);
              probe.add(lineK);
              lineK = globals.order(fr.gname(), probe, 1);
              if (lineK.isEmpty() || !lineK.matches("[0-9]+")) break;
              List<String> linePath = new ArrayList<>(wpPrefix);
              linePath.add(lineK);
              linePath.add("0");
              String txt = globals.get(fr.gname(), linePath);
              cnt++;
              List<String> s = new ArrayList<>(dst.subs());
              s.add(Integer.toString(cnt));
              writeVar(new VarRef(dst.isGlobal(), dst.name(), s), txt);
            }
            return cnt > 0 ? targetRoot : "";
          }
        }
      }
      if (loc.contains(";")) {
        node = loc.substring(0, loc.indexOf(';'));
        try { piece = Integer.parseInt(loc.substring(loc.indexOf(';') + 1)); } catch (NumberFormatException ignored) {}
      }
    } else if (!".01".equals(fld)) {
      return kernel.diqGet1(f, ien, fld, fl);
    }

    List<String> path = new ArrayList<>(fr.prefixSubs().size() + 2);
    path.addAll(fr.prefixSubs());
    path.add(ien);
    path.add(node);
    tracedGlobals.add("^" + fr.gname());
    String raw = VistaGlobalStore.pieceOf(globals.get(fr.gname(), path), "^", piece);
    if (raw.isEmpty() || fl.contains("I")) return raw;
    return resolveDdExternal(f, fld, raw, ien);
  }

  private void evalDiqGetsTree(String fileNum, String iens, String drList, String flags, String rootName, String errRoot) {
    if (rootName == null || rootName.isBlank()) return;
    String f = fileNum.trim();
    String ienKey = iens.endsWith(",") ? iens : (iens + ",");
    String fl = flags == null ? "" : flags.toUpperCase(Locale.ROOT);
    boolean explicitI = fl.contains("I");
    boolean explicitE = fl.contains("E");
    boolean directExternal = !explicitI && !explicitE;
    boolean omitNull = fl.contains("N");
    VarRef dst = exprEval.parseVarRefFromString(rootName);
    if (dst == null) return;

    FileRoot fr = resolveFileRoot(f, iens);
    String ien = iens.contains(",") ? iens.substring(0, iens.indexOf(',')).trim() : iens.trim();
    // FileMan GETS^DIQ sets DIERR (601) and leaves target empty when IEN is empty/"0" (header node) or record does not exist
    boolean missingRec = ien.isEmpty() || "0".equals(ien);
    if (!missingRec && fr != null) {
      boolean isSubfile = !globals.get("DD", List.of(f, "0", "UP")).isEmpty();
      boolean tableLoaded = isSubfile
          ? globals.data(fr.gname(), List.of()) != 0
          : globals.data(fr.gname(), fr.prefixSubs()) != 0;
      if (tableLoaded) {
        List<String> recPath = new ArrayList<>(fr.prefixSubs());
        recPath.add(ien);
        if (globals.data(fr.gname(), recPath) == 0) missingRec = true;
      }
    }
    if (missingRec) {
      setLocal("DIERR", List.of(), "1^1");
      if (errRoot != null && !errRoot.isBlank()) {
        VarRef er = exprEval.parseVarRefFromString(errRoot);
        if (er != null) {
          List<String> s0 = new ArrayList<>(er.subs());
          s0.add("DIERR");
          writeVar(new VarRef(er.isGlobal(), er.name(), s0), "1^1");
          List<String> s1 = new ArrayList<>(s0);
          s1.add("1");
          writeVar(new VarRef(er.isGlobal(), er.name(), s1), "601");
          List<String> st = new ArrayList<>(s1);
          st.add("TEXT");
          st.add("1");
          writeVar(new VarRef(er.isGlobal(), er.name(), st), "The entry does not exist.");
        }
      }
      return;
    }

    List<String> fields = new ArrayList<>();
    boolean includeSubfiles = false;
    for (String fld : drList.split(";")) {
      String tf = fld.trim();
      if (tf.isEmpty()) continue;
      if (tf.equals("*") || tf.equals("**")) {
        if (tf.equals("**")) includeSubfiles = true;
        String curF = "0";
        int guard = 0;
        while (guard++ < 300) {
          curF = globals.order("DD", List.of(f, curF), 1);
          if (curF.isEmpty() || !curF.matches("[0-9]*\\.?[0-9]+")) break;
          fields.add(curF);
        }
      } else if (tf.contains(":")) {
        // FileMan field range e.g. "4:8" -> all DD fields in [from, to]
        String[] bounds = tf.split(":", 2);
        double lo = MumpsLexer.toNum(bounds[0].trim());
        double hi = MumpsLexer.toNum(bounds[1].trim());
        String curF = "0";
        int guard = 0;
        while (guard++ < 300) {
          curF = globals.order("DD", List.of(f, curF), 1);
          if (curF.isEmpty() || !curF.matches("[0-9]*\\.?[0-9]+")) break;
          double fn = MumpsLexer.toNum(curF);
          if (fn >= lo - 1e-9 && fn <= hi + 1e-9) fields.add(curF);
          if (fn > hi + 1e-9) break;
        }
      } else if (tf.endsWith("*") && tf.length() > 1) {
        // FileMan subfile expansion e.g. "1*", "2600*", "21600*"
        fields.add(tf.substring(0, tf.length() - 1));
        includeSubfiles = true;
      } else {
        fields.add(tf);
      }
    }

    for (String tf : fields) {
      String dd0 = globals.get("DD", List.of(f, tf, "0"));
      String spec = VistaGlobalStore.pieceOf(dd0, "^", 2);
      // Handle Word-Processing and Multiple subfiles when "*" / "**" or explicit WP field requested
      if (!spec.isEmpty() && Character.isDigit(spec.charAt(0))) {
        StringBuilder sfNum = new StringBuilder();
        for (int i = 0; i < spec.length(); i++) {
          char c = spec.charAt(i);
          if ((c >= '0' && c <= '9') || c == '.') sfNum.append(c);
          else break;
        }
        String subFile = sfNum.toString();
        String subDd0 = globals.get("DD", List.of(subFile, ".01", "0"));
        String subSpec = VistaGlobalStore.pieceOf(subDd0, "^", 2);
        String loc = VistaGlobalStore.pieceOf(dd0, "^", 4);
        String subNode = loc.contains(";") ? loc.substring(0, loc.indexOf(';')) : "";
        if (subSpec.contains("W") && fr != null && !subNode.isEmpty() && !ien.isEmpty()) {
          // Word-processing field -> ARR(file, ienKey, fld, lineIdx) = text
          List<String> wpPrefix = new ArrayList<>(fr.prefixSubs());
          wpPrefix.add(ien);
          wpPrefix.add(subNode);
          String lineK = "0";
          int cnt = 0;
          while (cnt < 200) {
            List<String> probe = new ArrayList<>(wpPrefix);
            probe.add(lineK);
            lineK = globals.order(fr.gname(), probe, 1);
            if (lineK.isEmpty() || !lineK.matches("[0-9]+")) break;
            List<String> linePath = new ArrayList<>(wpPrefix);
            linePath.add(lineK);
            linePath.add("0");
            String txt = globals.get(fr.gname(), linePath);
            cnt++;
            List<String> s = new ArrayList<>(dst.subs());
            s.addAll(List.of(f, ienKey, tf, Integer.toString(cnt)));
            writeVar(new VarRef(dst.isGlobal(), dst.name(), s), txt);
          }
          if (cnt > 0 || !omitNull) {
            List<String> sRoot = new ArrayList<>(dst.subs());
            sRoot.addAll(List.of(f, ienKey, tf));
            writeVar(new VarRef(dst.isGlobal(), dst.name(), sRoot), rootName + "(" + f + ",\"" + ienKey + "\"," + tf + ")");
          }
        } else if (includeSubfiles && fr != null && !subNode.isEmpty() && !ien.isEmpty()) {
          List<String> mPrefix = new ArrayList<>(fr.prefixSubs());
          mPrefix.add(ien);
          mPrefix.add(subNode);
          String subIen = "0";
          int mGuard = 0;
          while (mGuard++ < 500) {
            List<String> probe = new ArrayList<>(mPrefix);
            probe.add(subIen);
            subIen = globals.order(fr.gname(), probe, 1);
            if (subIen.isEmpty() || !subIen.matches("[0-9]+(\\.[0-9]+)?")) break;
            evalDiqGetsTree(subFile, subIen + "," + ienKey, "*", flags, rootName, errRoot);
          }
        }
        continue;
      }
      if (directExternal) {
        String ev = evalDiqGet1Tree(f, iens, tf, "E");
        if (!omitNull || !ev.isEmpty()) {
          List<String> s = new ArrayList<>(dst.subs());
          s.addAll(List.of(f, ienKey, tf));
          writeVar(new VarRef(dst.isGlobal(), dst.name(), s), ev);
        }
      } else {
        if (explicitI) {
          String iv = evalDiqGet1Tree(f, iens, tf, "I");
          if (!omitNull || !iv.isEmpty()) {
            List<String> s = new ArrayList<>(dst.subs());
            s.addAll(List.of(f, ienKey, tf, "I"));
            writeVar(new VarRef(dst.isGlobal(), dst.name(), s), iv);
          }
        }
        if (explicitE) {
          String ev = evalDiqGet1Tree(f, iens, tf, "E");
          if (!omitNull || !ev.isEmpty()) {
            List<String> s = new ArrayList<>(dst.subs());
            s.addAll(List.of(f, ienKey, tf, "E"));
            writeVar(new VarRef(dst.isGlobal(), dst.name(), s), ev);
          }
        }
      }
    }
  }

  private static final String[] MONTHS_UPPER_DIQ = {
      "", "JAN", "FEB", "MAR", "APR", "MAY", "JUN", "JUL", "AUG", "SEP", "OCT", "NOV", "DEC"
  };

  /** Exact VistA FileMan Y^DIQ / DD^%DT external date: "JUN 1,2020" or "MAY 31,1996@13:59:48". */
  private static String formatFileManDiqDate(String fm) {
    if (fm == null || fm.isBlank()) return "";
    String s = fm.trim();
    String datePart = s.contains(".") ? s.substring(0, s.indexOf('.')) : s;
    String timePart = s.contains(".") ? s.substring(s.indexOf('.') + 1) : "";
    if (datePart.length() < 7) return s;
    try {
      int year = Integer.parseInt(datePart.substring(0, 3)) + 1700;
      int month = Integer.parseInt(datePart.substring(3, 5));
      int day = Integer.parseInt(datePart.substring(5, 7));
      String mon = (month >= 1 && month <= 12) ? MONTHS_UPPER_DIQ[month] : String.format("%02d", month);
      String base = (day > 0) ? (mon + " " + day + "," + year) : (mon + " " + year);
      if (timePart.isEmpty()) return base;
      String tp = (timePart + "000000").substring(0, 6);
      String hh = tp.substring(0, 2);
      String mm = tp.substring(2, 4);
      String ss = tp.substring(4, 6);
      return (timePart.length() > 4 && !"00".equals(ss))
          ? (base + "@" + hh + ":" + mm + ":" + ss)
          : (base + "@" + hh + ":" + mm);
    } catch (NumberFormatException ex) {
      return s;
    }
  }

  /** $$FMTHL7^XLFDT(fm) -> YYYYMMDD[HHMM[SS]][-0400/-0500] matching va-east America/New_York DST offset. */
  private static String vistaFmToHl7(String fm) {
    if (fm == null || fm.isBlank()) return "";
    String s = fm.trim();
    String datePart = s.contains(".") ? s.substring(0, s.indexOf('.')) : s;
    String timePart = s.contains(".") ? s.substring(s.indexOf('.') + 1) : "";
    if (datePart.length() < 7) return "";
    try {
      int year = Integer.parseInt(datePart.substring(0, 3)) + 1700;
      int month = Integer.parseInt(datePart.substring(3, 5));
      int day = Integer.parseInt(datePart.substring(5, 7));
      String ymd = String.format("%04d%02d%02d", year, month, day);
      if (timePart.isEmpty()) return ymd;
      String tp = (timePart + "000000").substring(0, 6);
      String hh = tp.substring(0, 2);
      String mm = tp.substring(2, 4);
      String ss = tp.substring(4, 6);
      String hms = (timePart.length() > 4 && !"00".equals(ss)) ? (hh + mm + ss) : (hh + mm);
      var zdt = java.time.ZonedDateTime.of(
          year, Math.max(1, Math.min(12, month)), Math.max(1, Math.min(28, day)),
          Math.min(23, Integer.parseInt(hh)), Math.min(59, Integer.parseInt(mm)), 0, 0,
          java.time.ZoneId.of("America/New_York"));
      String off = zdt.getOffset().getId().replace(":", "");
      if ("Z".equals(off)) off = "+0000";
      return ymd + hms + off;
    } catch (Exception ex) {
      return "";
    }
  }

  /** $$HL7TFM^XLFDT(hl7) -> FileMan YYYMMDD[.HHMMSS]. */
  private static String vistaHl7ToFm(String hl7) {
    if (hl7 == null || hl7.isBlank()) return "";
    String s = hl7.trim();
    int tzIdx = Math.max(s.indexOf('-'), s.indexOf('+'));
    if (tzIdx >= 8) s = s.substring(0, tzIdx);
    if (s.length() < 8) return "";
    try {
      int year = Integer.parseInt(s.substring(0, 4)) - 1700;
      String md = s.substring(4, 8);
      String fmDate = String.format("%03d%s", year, md);
      if (s.length() <= 8) return fmDate;
      String tm = s.substring(8).replaceAll("0+$", "");
      return tm.isEmpty() ? fmDate : (fmDate + "." + tm);
    } catch (NumberFormatException ex) {
      return "";
    }
  }

  /** Compute US Eastern timezone offset ("-0400" / "-0500") for a given FileMan date (matching va-east). */
  private static String vistaTzOffsetForDate(String fm) {
    try {
      String s = fm == null ? "" : fm.trim();
      String datePart = s.contains(".") ? s.substring(0, s.indexOf('.')) : s;
      if (datePart.length() >= 7) {
        int year = Integer.parseInt(datePart.substring(0, 3)) + 1700;
        int month = Math.max(1, Math.min(12, Integer.parseInt(datePart.substring(3, 5))));
        int day = Math.max(1, Math.min(28, Integer.parseInt(datePart.substring(5, 7))));
        var zdt = java.time.ZonedDateTime.of(year, month, day, 12, 0, 0, 0, java.time.ZoneId.of("America/New_York"));
        String off = zdt.getOffset().getId().replace(":", "");
        return "Z".equals(off) ? "+0000" : off;
      }
    } catch (Exception ignored) {}
    String off = java.time.ZonedDateTime.now(java.time.ZoneId.of("America/New_York")).getOffset().getId().replace(":", "");
    return "Z".equals(off) ? "+0000" : off;
  }

  private String resolveDdExternal(String fileNum, String fieldNum, String internalVal) {
    return resolveDdExternal(fileNum, fieldNum, internalVal, "");
  }

  private String resolveDdExternal(String fileNum, String fieldNum, String internalVal, String recIen) {
    if (internalVal == null || internalVal.isEmpty()) return "";
    String f = fileNum.trim();
    String fld = fieldNum.trim();
    // Execute official FileMan Output Transform ^DD(file,field,2) when present
    if (diqExecDepth < 4) {
      String ot = globals.get("DD", List.of(f, fld, "2"));
      if (!ot.isBlank()) {
        return execScopedDdCode(ot, recIen, internalVal, "Y");
      }
    }
    String dd0 = globals.get("DD", List.of(f, fld, "0"));
    if (dd0.isEmpty()) return internalVal;
    String spec = VistaGlobalStore.pieceOf(dd0, "^", 2);
    String extra = VistaGlobalStore.pieceOf(dd0, "^", 3);
    if (spec.contains("D")) {
      if ("2".equals(f) && ".03".equals(fld)) {
        return VistaKernelLib.fmte(internalVal, "5Z");
      }
      return formatFileManDiqDate(internalVal);
    }
    if (spec.contains("S")) {
      if (extra.isEmpty() && spec.contains("t11")) {
        if ("1".equals(internalVal)) return "YES";
        if ("0".equals(internalVal)) return "NO";
      }
      for (String pair : extra.split(";")) {
        int col = pair.indexOf(':');
        if (col > 0 && pair.substring(0, col).equals(internalVal)) {
          return pair.substring(col + 1);
        }
      }
      return internalVal;
    }
    int pIdx = spec.indexOf('P');
    if (pIdx >= 0) {
      StringBuilder targetFile = new StringBuilder();
      for (int i = pIdx + 1; i < spec.length(); i++) {
        char c = spec.charAt(i);
        if ((c >= '0' && c <= '9') || c == '.') targetFile.append(c);
        else break;
      }
      if (!targetFile.isEmpty()) {
        // In FileMan DIQ, a dangling pointer (missing target record) resolves to "", not the raw numeric IEN
        return evalDiqGet1Tree(targetFile.toString(), internalVal, ".01", "E");
      }
    }
    if (spec.contains("V") && internalVal.contains(";")) {
      int semi = internalVal.indexOf(';');
      String ien = internalVal.substring(0, semi).trim();
      String gRef = "^" + internalVal.substring(semi + 1).trim();
      if (gRef.endsWith(",")) gRef = gRef.substring(0, gRef.length() - 1) + ")";
      else if (gRef.endsWith("(")) gRef = gRef.substring(0, gRef.length() - 1);
      VarRef vr = exprEval.parseVarRefFromString(gRef);
      if (vr != null && vr.isGlobal() && !ien.isEmpty()) {
        List<String> p = new ArrayList<>(vr.subs());
        p.add(ien);
        p.add("0");
        String n0 = globals.get(vr.name(), p);
        String nm = VistaGlobalStore.pieceOf(n0, "^", 1);
        if (!nm.isEmpty()) return nm;
      }
    }
    return internalVal;
  }

  private String resolveXparInstanceExternal(String paramName, String rawInst) {
    if (rawInst == null || rawInst.isEmpty()) return "";
    var idx = kernel.store().xparIndex();
    String pIen = idx.paramNameToIen().getOrDefault(paramName.trim().toUpperCase(Locale.ROOT), "");
    if (pIen.isEmpty() && kernel.store().exists("XTV898951", paramName.trim())) pIen = paramName.trim();
    if (pIen.isEmpty()) return rawInst;
    String n6 = globals.get("XTV", List.of("8989.51", pIen, "6"));
    if (n6.isEmpty()) return rawInst;
    String iType = VistaGlobalStore.pieceOf(n6, "^", 1).toUpperCase(Locale.ROOT);
    String iDomain = VistaGlobalStore.pieceOf(n6, "^", 2);
    if ("P".equals(iType) && !iDomain.isEmpty()) {
      String cleanFile = iDomain.contains(":") ? iDomain.substring(0, iDomain.indexOf(':')).trim() : iDomain.trim();
      String ext = evalDiqGet1Tree(cleanFile, rawInst, ".01", "E");
      if (!ext.isEmpty()) return ext;
    } else if ("S".equals(iType)) {
      for (String pair : iDomain.split(";")) {
        int col = pair.indexOf(':');
        if (col > 0 && pair.substring(0, col).equals(rawInst)) return pair.substring(col + 1);
      }
    } else if ("D".equals(iType)) {
      String f = vistaFmte(rawInst, "");
      if (f != null) return f;
    }
    return rawInst;
  }

  private String resolveXparExternal(String paramName, String rawVal) {
    if (rawVal == null || rawVal.isEmpty()) return "";
    var idx = kernel.store().xparIndex();
    String pIen = idx.paramNameToIen().getOrDefault(paramName.trim().toUpperCase(Locale.ROOT), "");
    if (pIen.isEmpty() && kernel.store().exists("XTV898951", paramName.trim())) pIen = paramName.trim();
    if (pIen.isEmpty()) return rawVal;
    String n1 = kernel.store().get("XTV898951", pIen, "1");
    String pType = VistaGlobalStore.pieceOf(n1, "^", 1).toUpperCase(Locale.ROOT);
    String pDomain = VistaGlobalStore.pieceOf(n1, "^", 2);
    if ("Y".equals(pType)) {
      return "1".equals(rawVal) ? "YES" : ("0".equals(rawVal) ? "NO" : rawVal);
    }
    if ("S".equals(pType)) {
      for (String pair : pDomain.split(";")) {
        int col = pair.indexOf(':');
        if (col > 0 && pair.substring(0, col).equals(rawVal)) return pair.substring(col + 1);
      }
      return rawVal;
    }
    if ("D".equals(pType)) {
      String f = vistaFmte(rawVal, "");
      return f != null ? f : rawVal;
    }
    if ("P".equals(pType) && !pDomain.isEmpty()) {
      String cleanFile = pDomain.contains(":") ? pDomain.substring(0, pDomain.indexOf(':')).trim() : pDomain.trim();
      String ext = evalDiqGet1Tree(cleanFile, rawVal, ".01", "E");
      if (!ext.isEmpty()) return ext;
    }
    return rawVal;
  }

  private String evalIcdDxTree(String codeOrIen) {
    if (codeOrIen == null || codeOrIen.isEmpty()) return null;
    String ien = codeOrIen;
    String n0 = globals.get("ICD9", List.of(ien, "0"));
    if (n0.isEmpty()) {
      ien = globals.order("ICD9", List.of("BA", codeOrIen + " ", ""), 1);
      if (ien.isEmpty()) ien = globals.order("ICD9", List.of("AB", codeOrIen, ""), 1);
      if (ien.isEmpty()) return null;
      n0 = globals.get("ICD9", List.of(ien, "0"));
    }
    if (n0.isEmpty()) return null;
    tracedGlobals.add("^ICD9");
    String code = VistaGlobalStore.pieceOf(n0, "^", 1);
    String n67 = globals.get("ICD9", List.of(ien, "67", "1", "0"));
    String desc = n67.contains("^") ? VistaGlobalStore.pieceOf(n67, "^", 2) : n67;
    if (desc.isEmpty()) desc = VistaGlobalStore.pieceOf(n0, "^", 3);
    // Match 21-piece VistA $$ICDDATA^ICDXCODE / $$ICDDX^ICDEX format (piece 10=active 1, piece 17=effDate, piece 20=30 ICD-10-CM)
    return ien + "^" + code + "^^" + desc + "^^^^^^1^^^^^^^3151001^^0^30^0^";
  }

  private String evalDicFind1Tree(String fileNum, String lookupVal, String indexesArg) {
    if (fileNum == null || fileNum.isBlank() || lookupVal == null || lookupVal.isBlank()) return null;
    FileRoot fr = resolveFileRoot(fileNum.trim());
    if (fr == null) return null;
    String lv = lookupVal.trim();
    if (lv.startsWith("`")) {
      String ien = lv.substring(1).trim();
      List<String> p = new ArrayList<>(fr.prefixSubs());
      p.add(ien);
      p.add("0");
      return (globals.data(fr.gname(), p) & 1) != 0 ? ien : "0";
    }
    String idxSpec = (indexesArg == null || indexesArg.isBlank()) ? "B" : indexesArg.trim();
    for (String idx : idxSpec.split("\\^")) {
      String ix = idx.trim();
      if (ix.isEmpty()) continue;
      List<String> bPath = new ArrayList<>(fr.prefixSubs());
      bPath.add(ix);
      bPath.add(lv);
      bPath.add("");
      String ien = globals.order(fr.gname(), bPath, 1);
      if (ien.isEmpty()) {
        bPath.set(bPath.size() - 2, lv.toUpperCase(Locale.ROOT));
        ien = globals.order(fr.gname(), bPath, 1);
      }
      if (!ien.isEmpty()) return ien;
    }
    return null;
  }

  /** Fast-path FileMan FIELD^DID(FILE, FIELD, FLAGS, ATTRS, TARGET_ROOT) */
  private boolean evalDidFieldTree(List<CallArg> args) {
    String fileNum = argVal(args, 0).trim();
    String fieldNum = argVal(args, 1).trim();
    String flags = argVal(args, 2).trim().toUpperCase(Locale.ROOT);
    boolean omitNull = flags.contains("N");
    String attrs = argVal(args, 3).trim();
    String targetRoot = argVal(args, 4).trim();
    if (fileNum.isEmpty() || fieldNum.isEmpty() || targetRoot.isEmpty()) return false;
    String dd0 = globals.get("DD", List.of(fileNum, fieldNum, "0"));
    if (dd0.isEmpty()) return false;
    VarRef dst = exprEval.parseVarRefFromString(targetRoot);
    if (dst == null) return false;
    String label = VistaGlobalStore.pieceOf(dd0, "^", 1);
    String spec = VistaGlobalStore.pieceOf(dd0, "^", 2);
    String ptrOrSet = VistaGlobalStore.pieceOf(dd0, "^", 3);
    String gloc = VistaGlobalStore.pieceOf(dd0, "^", 4);
    String title = globals.get("DD", List.of(fileNum, fieldNum, ".1"));
    String audit = globals.get("DD", List.of(fileNum, fieldNum, "AUDIT"));
    String auditExt = switch (audit) {
      case "y" -> "YES, ALWAYS";
      case "e" -> "EDITED OR DELETED";
      case "n" -> "NO";
      default -> "";
    };
    String typeName = "FREE TEXT";
    if (spec.contains("P")) typeName = "POINTER";
    else if (spec.contains("S")) typeName = "SET";
    else if (spec.contains("D")) typeName = "DATE/TIME";
    else if (spec.contains("N")) typeName = "NUMERIC";
    else if (spec.contains("W")) typeName = "WORD-PROCESSING";
    else if (spec.contains("C")) typeName = "COMPUTED";
    else if (spec.contains("V")) typeName = "VARIABLE-POINTER";
    for (String a : attrs.split(";")) {
      String at = a.trim().toUpperCase(Locale.ROOT);
      if (at.isEmpty()) continue;
      String val = switch (at) {
        case "LABEL" -> label;
        case "TITLE" -> title;
        case "AUDIT" -> auditExt;
        case "TYPE" -> typeName;
        case "POINTER" -> ptrOrSet;
        case "SPECIFIER" -> spec;
        case "GLOBAL SUBSCRIPT LOCATION" -> gloc;
        case "MULTIPLE-VALUED" -> (!spec.isEmpty() && Character.isDigit(spec.charAt(0))) ? "1" : "0";
        default -> "";
      };
      if (omitNull && val.isEmpty()) continue;
      List<String> s = new ArrayList<>(dst.subs());
      s.add(at);
      writeVar(new VarRef(dst.isGlobal(), dst.name(), s), val);
    }
    return true;
  }

  /** Fast-path FileMan FILE^DID(FILE, FLAGS, ATTRS, TARGET_ROOT, ERR_ROOT) */
  private boolean evalDidFileTree(List<CallArg> args) {
    String fileNum = argVal(args, 0).trim();
    String attrs = argVal(args, 2).trim();
    String targetRoot = argVal(args, 3).trim();
    String errRoot = args.size() >= 5 ? argVal(args, 4).trim() : "";
    if (fileNum.isEmpty() || targetRoot.isEmpty()) return false;
    String dic0 = globals.get("DIC", List.of(fileNum, "0"));
    String gl = globals.get("DIC", List.of(fileNum, "0", "GL"));
    if (dic0.isEmpty() && gl.isEmpty()) {
      setLocal("DIERR", List.of(), "1^1");
      if (!errRoot.isEmpty()) {
        VarRef er = exprEval.parseVarRefFromString(errRoot);
        if (er != null) {
          List<String> s0 = new ArrayList<>(er.subs());
          s0.add("DIERR");
          writeVar(new VarRef(er.isGlobal(), er.name(), s0), "1^1");
          List<String> st = new ArrayList<>(s0);
          st.addAll(List.of("1", "TEXT", "1"));
          writeVar(new VarRef(er.isGlobal(), er.name(), st), "File #" + fileNum + " does not exist.");
        }
      }
      return true;
    }
    VarRef dst = exprEval.parseVarRefFromString(targetRoot);
    if (dst == null) return false;
    String name = VistaGlobalStore.pieceOf(dic0, "^", 1);
    for (String a : attrs.split(";")) {
      String at = a.trim().toUpperCase(Locale.ROOT);
      if (at.isEmpty()) continue;
      String val = switch (at) {
        case "NAME" -> name;
        case "GLOBAL NAME" -> gl;
        default -> "";
      };
      List<String> s = new ArrayList<>(dst.subs());
      s.add(at);
      writeVar(new VarRef(dst.isGlobal(), dst.name(), s), val);
    }
    return true;
  }

  /** Fast-path FileMan FIND^DIC(FILE, IENS, FIELDS, FLAGS, VALUE, NUMBER, INDEXES, SCREEN, ID, TARGET_ROOT, ERR_ROOT) */
  private boolean evalDicFindTree(List<CallArg> args) {
    String fileNum = argVal(args, 0).trim();
    if (fileNum.isEmpty()) return false;
    FileRoot fr = resolveFileRoot(fileNum);
    if (fr == null) return false;
    String fieldsStr = argVal(args, 2).trim();
    String flags = argVal(args, 3).trim().toUpperCase(Locale.ROOT);
    String value = argVal(args, 4);
    String errRoot = args.size() >= 11 ? argVal(args, 10).trim() : "";
    // FileMan FIND^DIC requires a non-empty lookup VALUE (DIERR 202 when missing)
    if (value.isEmpty()) {
      setLocal("DIERR", List.of(), "1^1");
      VarRef er = errRoot.isEmpty() ? exprEval.parseVarRefFromString("^TMP(\"DIERR\",10001)") : exprEval.parseVarRefFromString(errRoot);
      if (er != null) {
        List<String> base = new ArrayList<>(er.subs());
        if (!errRoot.isEmpty()) base.add("DIERR");
        writeVar(new VarRef(er.isGlobal(), er.name(), base), "1^1");
        List<String> s1 = new ArrayList<>(base);
        s1.add("1");
        writeVar(new VarRef(er.isGlobal(), er.name(), s1), "202");
        List<String> sp0 = new ArrayList<>(s1);
        sp0.addAll(List.of("PARAM", "0"));
        writeVar(new VarRef(er.isGlobal(), er.name(), sp0), "1");
        List<String> sp = new ArrayList<>(s1);
        sp.addAll(List.of("PARAM", "1"));
        writeVar(new VarRef(er.isGlobal(), er.name(), sp), "Lookup values");
        List<String> st = new ArrayList<>(s1);
        st.addAll(List.of("TEXT", "1"));
        writeVar(new VarRef(er.isGlobal(), er.name(), st), "The input parameter that identifies the Lookup values is missing or invalid.");
      }
      return true;
    }
    String numStr = argVal(args, 5).trim();
    boolean starNum = numStr.isEmpty() || "*".equals(numStr);
    int maxNum = starNum ? 5000 : Math.min(5000, Math.max(1, (int) MumpsLexer.toNum(numStr)));
    String maxNumStr = starNum ? "*" : Integer.toString(maxNum);
    String index = argVal(args, 6).trim();
    if (index.isEmpty()) index = "B";
    String screen = argVal(args, 7).trim();
    if (!screen.isEmpty()) return false;
    String targetRoot = argVal(args, 9).trim();
    boolean defaultTarget = targetRoot.isEmpty();
    if (defaultTarget) targetRoot = "^TMP(\"DILIST\",10001)";
    VarRef dst = exprEval.parseVarRefFromString(targetRoot);
    if (dst == null) return false;

    boolean packed = flags.contains("P");
    boolean exact = flags.contains("X");
    boolean allInternal = flags.contains("I");
    List<String> fieldList = parseDicFields(fieldsStr);

    List<String> idxPrefix = new ArrayList<>(fr.prefixSubs());
    idxPrefix.add(index);
    tracedGlobals.add("^" + fr.gname());

    List<String> foundIens = new ArrayList<>();
    String key = "";
    if (!value.isEmpty()) {
      List<String> seek = new ArrayList<>(idxPrefix);
      seek.add(value);
      key = globals.order(fr.gname(), seek, -1);
    }
    int guard = 0;
    while (foundIens.size() < maxNum && guard++ < 5000) {
      List<String> probe = new ArrayList<>(idxPrefix);
      probe.add(key);
      key = globals.order(fr.gname(), probe, 1);
      if (key.isEmpty()) break;
      boolean match = value.isEmpty() || (exact ? key.equals(value) : key.startsWith(value));
      if (!match) {
        if (!value.isEmpty() && key.compareTo(value) > 0 && !key.startsWith(value)) break;
        continue;
      }
      List<String> ienProbe = new ArrayList<>(idxPrefix);
      ienProbe.add(key);
      ienProbe.add("");
      String ien = "";
      while (foundIens.size() < maxNum) {
        ienProbe.set(ienProbe.size() - 1, ien);
        ien = globals.order(fr.gname(), ienProbe, 1);
        if (ien.isEmpty()) break;
        foundIens.add(ien);
      }
    }
    writeDilistOutput(dst, defaultTarget, fileNum, "", foundIens, maxNumStr, false, packed, allInternal, fieldList);
    return true;
  }

  private static List<String> parseDicFields(String fieldsStr) {
    List<String> fieldList = new ArrayList<>();
    if (fieldsStr.isEmpty()) {
      fieldList.add(".01");
    } else {
      for (String f : fieldsStr.split(";")) {
        String tf = f.trim();
        if (tf.equals("@") || tf.isEmpty()) continue;
        fieldList.add(tf);
      }
      if (fieldList.isEmpty()) fieldList.add(".01");
    }
    return fieldList;
  }

  private void writeDilistOutput(
      VarRef dst,
      boolean defaultTarget,
      String fileNum,
      String parentIens,
      List<String> foundIens,
      String maxNumStr,
      boolean hasMore,
      boolean packed,
      boolean allInternal,
      List<String> fieldList) {
    List<String> base = new ArrayList<>(dst.subs());
    if (!defaultTarget) base.add("DILIST");

    List<String> s0 = new ArrayList<>(base);
    s0.add("0");
    writeVar(new VarRef(dst.isGlobal(), dst.name(), s0), foundIens.size() + "^" + maxNumStr + "^" + (hasMore ? "1" : "0") + "^");

    // Detect fields requested in both Internal and External form (e.g. ".01I;.01") -> FileMan uses ID(seq,fld,"I") & ID(seq,fld,"E")
    java.util.Map<String, Integer> fldCounts = new java.util.HashMap<>();
    for (String fld : fieldList) {
      String cf = (fld.endsWith("I") || fld.endsWith("E")) ? fld.substring(0, fld.length() - 1) : fld;
      fldCounts.merge(cf, 1, Integer::sum);
    }

    String iensTail = (parentIens != null && parentIens.startsWith(",")) ? parentIens : ",";
    for (int i = 0; i < foundIens.size(); i++) {
      String ien = foundIens.get(i);
      String fullIens = ien + iensTail;
      String seq = Integer.toString(i + 1);
      if (packed) {
        StringBuilder row = new StringBuilder(ien);
        for (String fld : fieldList) {
          boolean internal = allInternal || fld.endsWith("I");
          String cleanFld = (fld.endsWith("I") || fld.endsWith("E")) ? fld.substring(0, fld.length() - 1) : fld;
          row.append('^').append(evalDiqGet1Tree(fileNum, fullIens, cleanFld, internal ? "I" : "E"));
        }
        List<String> sp = new ArrayList<>(base);
        sp.add(seq);
        sp.add("0");
        writeVar(new VarRef(dst.isGlobal(), dst.name(), sp), row.toString());
      } else {
        List<String> s1 = new ArrayList<>(base);
        s1.add("1");
        s1.add(seq);
        writeVar(new VarRef(dst.isGlobal(), dst.name(), s1), evalDiqGet1Tree(fileNum, fullIens, ".01", allInternal ? "I" : "E"));
        List<String> s2 = new ArrayList<>(base);
        s2.add("2");
        s2.add(seq);
        writeVar(new VarRef(dst.isGlobal(), dst.name(), s2), ien);
        for (String fld : fieldList) {
          boolean internal = allInternal || fld.endsWith("I");
          String cleanFld = (fld.endsWith("I") || fld.endsWith("E")) ? fld.substring(0, fld.length() - 1) : fld;
          boolean dual = fldCounts.getOrDefault(cleanFld, 0) > 1;
          List<String> sid = new ArrayList<>(base);
          sid.add("ID");
          sid.add(seq);
          sid.add(cleanFld);
          if (dual) sid.add(internal ? "I" : "E");
          writeVar(new VarRef(dst.isGlobal(), dst.name(), sid), evalDiqGet1Tree(fileNum, fullIens, cleanFld, internal ? "I" : "E"));
        }
      }
    }
  }

  private String evalXlfstrReplace(List<CallArg> args) {
    if (args == null || args.size() < 2) return args != null && !args.isEmpty() ? argVal(args, 0) : "";
    String s = argVal(args, 0);
    if (s.isEmpty()) return "";
    CallArg specArg = args.get(1);
    if (!specArg.isRef()) return s;
    MumpsGlobalTree.Node specNode = getLocalNode(specArg.valueOrRefName());
    if (specNode == null || specNode.children == null || specNode.children.isEmpty()) return s;
    // Standard VistA REPLACE^XLFSTR single-pass left-to-right longest-key match
    List<Map.Entry<String, String>> pairs = new ArrayList<>();
    for (var e : specNode.children.entrySet()) {
      if (!e.getKey().isEmpty() && e.getValue().value != null) {
        pairs.add(Map.entry(e.getKey(), e.getValue().value));
      }
    }
    if (pairs.isEmpty()) return s;
    StringBuilder out = new StringBuilder(s.length() + 16);
    int i = 0;
    while (i < s.length()) {
      String matchedKey = null;
      String matchedVal = null;
      for (var p : pairs) {
        String k = p.getKey();
        if (s.startsWith(k, i) && (matchedKey == null || k.length() > matchedKey.length())) {
          matchedKey = k;
          matchedVal = p.getValue();
        }
      }
      if (matchedKey != null) {
        out.append(matchedVal);
        i += matchedKey.length();
      } else {
        out.append(s.charAt(i++));
      }
    }
    return out.toString();
  }

  private static String parseVistaPercentDt(String raw, String flags) {
    if (raw == null || raw.isBlank()) return "-1";
    String x = raw.trim().toUpperCase(Locale.ROOT);
    boolean reqTime = flags.contains("R");
    boolean allowTime = flags.contains("T") || reqTime;
    String res = "-1";
    if ("T".equals(x) || "TODAY".equals(x)) {
      res = VistaKernelLib.dtFm();
    } else if ("NOW".equals(x) || "N".equals(x)) {
      res = VistaKernelLib.nowFm();
    } else if (x.startsWith("T+") || x.startsWith("T-")) {
      String[] parts = x.split("@", 2);
      try {
        int delta = Integer.parseInt(parts[0].substring(1));
        res = VistaKernelLib.fmAdd(VistaKernelLib.dtFm(), delta);
        if (parts.length == 2 && allowTime) {
          String tm = parseTimeSuffix(parts[1]);
          if (tm == null) return "-1";
          if (!tm.isEmpty()) res = res + "." + tm;
        }
      } catch (NumberFormatException ignored) { return "-1"; }
    } else if (x.matches("[0-9]{7}(\\.[0-9]+)?")) {
      res = x;
    } else {
      String[] parts = x.split("@", 2);
      String dStr = parts[0].trim();
      String tm = "";
      if (parts.length == 2) {
        if (!allowTime) return "-1";
        tm = parseTimeSuffix(parts[1].trim());
        if (tm == null) return "-1";
      }
      // 1. "MMM DD, YYYY" or "MMM D,YYYY"
      java.util.regex.Matcher m1 = java.util.regex.Pattern.compile("^([A-Z]{3})\\s+([0-9]{1,2}),\\s*([0-9]{4})$").matcher(dStr);
      // 2. "MM/DD/YYYY" or "MM-DD-YYYY" or "MM/DD/YY"
      java.util.regex.Matcher m2 = java.util.regex.Pattern.compile("^([0-9]{1,2})[/-]([0-9]{1,2})[/-]([0-9]{2,4})$").matcher(dStr);
      // 3. "YYYY-MM-DD"
      java.util.regex.Matcher m3 = java.util.regex.Pattern.compile("^([0-9]{4})-([0-9]{2})-([0-9]{2})$").matcher(dStr);
      int year = -1, month = -1, day = -1;
      if (m1.matches()) {
        String mon = m1.group(1);
        for (int mi = 1; mi <= 12; mi++) {
          if (MONTHS_UPPER_DIQ[mi].equals(mon)) { month = mi; break; }
        }
        day = Integer.parseInt(m1.group(2));
        year = Integer.parseInt(m1.group(3));
      } else if (m2.matches()) {
        month = Integer.parseInt(m2.group(1));
        day = Integer.parseInt(m2.group(2));
        year = Integer.parseInt(m2.group(3));
        if (year < 100) year += (year >= 50 ? 1900 : 2000);
      } else if (m3.matches()) {
        year = Integer.parseInt(m3.group(1));
        month = Integer.parseInt(m3.group(2));
        day = Integer.parseInt(m3.group(3));
      }
      if (year >= 1700 && month >= 1 && month <= 12 && day >= 1 && day <= 31) {
        try {
          java.time.LocalDate.of(year, month, day);
          res = String.format("%03d%02d%02d", year - 1700, month, day);
          if (!tm.isEmpty()) res = res + "." + tm;
        } catch (java.time.DateTimeException ex) {
          return "-1";
        }
      }
    }
    if ("-1".equals(res)) return "-1";
    if (reqTime && !res.contains(".")) return "-1";
    return res;
  }

  private static String parseTimeSuffix(String t) {
    if (t == null || t.isBlank()) return "";
    String clean = t.trim().replace(":", "");
    if (!clean.matches("[0-9]{2,6}")) return null;
    if (clean.length() == 2) clean += "00";
    int hh = Integer.parseInt(clean.substring(0, 2));
    int mm = Integer.parseInt(clean.substring(2, 4));
    int ss = clean.length() >= 6 ? Integer.parseInt(clean.substring(4, 6)) : 0;
    if (hh > 24 || mm > 59 || ss > 59) return null;
    String full = clean.length() >= 6 ? clean.substring(0, 6) : clean.substring(0, 4);
    // Strip trailing zeros per FileMan canonical time
    while (full.length() > 1 && full.endsWith("0")) full = full.substring(0, full.length() - 1);
    return full;
  }

  private static String closeGlobalRef(String ref) {
    if (ref == null || ref.isEmpty()) return "";
    String t = ref.trim();
    if (t.endsWith(",")) return t.substring(0, t.length() - 1) + ")";
    if (t.endsWith("(")) return t.substring(0, t.length() - 1);
    if (t.contains("(") && !t.endsWith(")")) return t + ")";
    return t;
  }

  private static String openGlobalRef(String ref) {
    if (ref == null || ref.isEmpty()) return "";
    String t = ref.trim();
    if (t.endsWith(")")) return t.substring(0, t.length() - 1) + ",";
    if (!t.endsWith("(") && !t.endsWith(",")) return t + "(";
    return t;
  }

  /** Fast-path FileMan LIST^DIC(FILE, IENS, FIELDS, FLAGS, NUMBER, .FROM, PART, INDEX, SCREEN, ID, TARGET_ROOT) */
  private boolean evalDicListTree(List<CallArg> args) {
    String fileNum = argVal(args, 0).trim();
    if (fileNum.isEmpty()) return false;
    String iensArg = argVal(args, 1).trim();
    FileRoot fr = resolveFileRoot(fileNum, iensArg);
    if (fr == null) return false;
    String fieldsStr = argVal(args, 2).trim();
    String flags = argVal(args, 3).trim().toUpperCase(Locale.ROOT);
    String numStr = argVal(args, 4).trim();
    boolean starNum = numStr.isEmpty() || "*".equals(numStr);
    int maxNum = starNum ? 5000 : Math.min(5000, Math.max(1, (int) MumpsLexer.toNum(numStr)));
    String maxNumStr = starNum ? "*" : Integer.toString(maxNum);
    String fromVal = argVal(args, 5);
    String partVal = argVal(args, 6);
    if (partVal.isEmpty() && args.size() > 6 && args.get(6).isRef()) {
      partVal = getLocal(args.get(6).valueOrRefName(), List.of("1"));
    }
    String index = argVal(args, 7).trim();
    if (index.isEmpty()) index = "B";
    String screen = argVal(args, 8).trim();
    // If complex MUMPS screen or identifier code is provided, let real DIC.m run when possible
    if (!screen.isEmpty()) return false;
    String targetRoot = argVal(args, 10).trim();
    boolean defaultTarget = targetRoot.isEmpty();
    if (defaultTarget) targetRoot = "^TMP(\"DILIST\",10001)";

    VarRef dst = exprEval.parseVarRefFromString(targetRoot);
    if (dst == null) return false;
    boolean packed = flags.contains("P");
    boolean backwards = flags.contains("B");
    boolean allInternal = flags.contains("I");
    int dir = backwards ? -1 : 1;

    List<String> fieldList = parseDicFields(fieldsStr);
    tracedGlobals.add("^" + fr.gname());

    List<String> foundIens = new ArrayList<>();
    // If requested index is not present in subfile (e.g. subfiles often lack "B"), fall back to numeric IEN scan "#"
    boolean useNumeric = "#".equals(index);
    if (!useNumeric && !iensArg.isEmpty()) {
      List<String> chk = new ArrayList<>(fr.prefixSubs());
      chk.add(index);
      if (globals.data(fr.gname(), chk) == 0) useNumeric = true;
    }
    if (useNumeric) {
      String key = fromVal;
      int guard = 0;
      boolean hasMore = false;
      String lastKey = "";
      while (guard++ < 3000) {
        List<String> probe = new ArrayList<>(fr.prefixSubs());
        probe.add(key);
        key = globals.order(fr.gname(), probe, dir);
        if (key.isEmpty()) break;
        if (!key.matches("[0-9]+(\\.[0-9]+)?") || "0".equals(key)) continue;
        if (foundIens.size() >= maxNum) {
          hasMore = true;
          break;
        }
        foundIens.add(key);
        lastKey = key;
      }
      if (hasMore && args.size() > 5 && args.get(5).isRef()) {
        setLocal(args.get(5).valueOrRefName(), List.of(), lastKey);
      }
      writeDilistOutput(dst, defaultTarget, fileNum, iensArg, foundIens, maxNumStr, hasMore, packed, allInternal, fieldList);
      return true;
    } else {
      List<String> idxPrefix = new ArrayList<>(fr.prefixSubs());
      idxPrefix.add(index);
      String key = fromVal;
      if (key.isEmpty() && !partVal.isEmpty() && dir > 0) {
        List<String> seek = new ArrayList<>(idxPrefix);
        seek.add(partVal);
        key = globals.order(fr.gname(), seek, -1);
      }
      int guard = 0;
      boolean hasMore = false;
      boolean sameKeyNext = false;
      String lastKey = "";
      String lastIen = "";
      while (guard++ < 5000) {
        List<String> probe = new ArrayList<>(idxPrefix);
        probe.add(key);
        key = globals.order(fr.gname(), probe, dir);
        if (key.isEmpty()) break;
        if (!partVal.isEmpty() && !key.startsWith(partVal)) {
          if (dir > 0 && key.compareTo(partVal) > 0) break;
          continue;
        }
        List<String> ienProbe = new ArrayList<>(idxPrefix);
        ienProbe.add(key);
        ienProbe.add("");
        String ien = "";
        while (true) {
          ienProbe.set(ienProbe.size() - 1, ien);
          ien = globals.order(fr.gname(), ienProbe, 1);
          if (ien.isEmpty()) break;
          if (foundIens.size() >= maxNum) {
            hasMore = true;
            sameKeyNext = key.equals(lastKey);
            break;
          }
          foundIens.add(ien);
          lastKey = key;
          lastIen = ien;
        }
        if (hasMore) break;
      }
      if (hasMore && args.size() > 5 && args.get(5).isRef()) {
        String fv = args.get(5).valueOrRefName();
        setLocal(fv, List.of(), lastKey);
        setLocal(fv, List.of("1"), lastKey);
        if (sameKeyNext && !lastIen.isEmpty()) setLocal(fv, List.of("IEN"), lastIen);
        else killVar(new VarRef(false, fv, List.of("IEN")));
      }
      // FileMan LIST^DIC sorts pointer "B" index entries by external .01 name unless "I" (internal) flag is passed
      if ("B".equals(index) && !allInternal && !iensArg.isEmpty() && foundIens.size() > 1) {
        String dd01 = globals.get("DD", List.of(fileNum, ".01", "0"));
        if (VistaGlobalStore.pieceOf(dd01, "^", 2).contains("P")) {
          String ienSuf = iensArg.startsWith(",") ? iensArg : ("," + iensArg);
          if (!ienSuf.endsWith(",")) ienSuf = ienSuf + ",";
          final String suf = ienSuf;
          final int d = dir;
          foundIens.sort((a, b) -> {
            String ea = evalDiqGet1Tree(fileNum, a + suf, ".01", "E");
            String eb = evalDiqGet1Tree(fileNum, b + suf, ".01", "E");
            int cmp = MumpsGlobalTree.MUMPS_COLLATOR.compare(ea, eb);
            return d >= 0 ? cmp : -cmp;
          });
        }
      }
      writeDilistOutput(dst, defaultTarget, fileNum, iensArg, foundIens, maxNumStr, hasMore, packed, allInternal, fieldList);
      return true;
    }
  }

  private int diqExecDepth = 0;

  private enum SetLhsKind { VAR, PIECE, EXTRACT }

  private record SetLhsTarget(SetLhsKind kind, VarRef ref, String delim, int from, int to) {
    static SetLhsTarget var(VarRef ref) { return new SetLhsTarget(SetLhsKind.VAR, ref, "", 0, 0); }
    static SetLhsTarget piece(VarRef ref, String delim, int from, int to) { return new SetLhsTarget(SetLhsKind.PIECE, ref, delim, from, to); }
    static SetLhsTarget extract(VarRef ref, int from, int to) { return new SetLhsTarget(SetLhsKind.EXTRACT, ref, "", from, to); }
  }

  private static String extractDdPiece5Plus(String dd0) {
    int p = 0;
    for (int i = 0; i < 4; i++) {
      int idx = dd0.indexOf('^', p);
      if (idx < 0) return "";
      p = idx + 1;
    }
    return dd0.substring(p);
  }

  /** Execute FileMan DD output-transform or computed-field MUMPS code in an isolated scoped frame. */
  private String execScopedDdCode(String code, String ien, String initialY, String outVar) {
    Frame f = new Frame(currentRoutine);
    saveLocalForNew(f, "Y");
    saveLocalForNew(f, "X");
    saveLocalForNew(f, "DA");
    saveLocalForNew(f, "D0");
    boolean savedTest = testFlag;
    diqExecDepth++;
    callStack.push(f);
    try {
      locals.remove("Y");
      locals.remove("X");
      if (!initialY.isEmpty()) setLocalDirect("Y", List.of(), initialY);
      if (!ien.isEmpty()) {
        setLocalDirect("DA", List.of(), ien);
        setLocalDirect("D0", List.of(), ien);
      }
      ExecSignal sig = new ExecSignal();
      execLineCommands(code, sig);
      return getLocal(outVar, List.of());
    } finally {
      popFrame();
      diqExecDepth--;
      testFlag = savedTest;
    }
  }

  /** Resolve XPAR "ALL" against ^XTV(8989.51,paramIen,30) allowable entities & exact precedence order. */
  private String resolveXparEntityForParam(String requestedEnt, String paramName) {
    if (requestedEnt != null && !requestedEnt.isBlank() && !"ALL".equalsIgnoreCase(requestedEnt.trim())) {
      return requestedEnt;
    }
    if (paramName == null || paramName.isBlank()) return requestedEnt;
    var idx = kernel.store().xparIndex();
    String pIen = idx.paramNameToIen().getOrDefault(paramName.trim().toUpperCase(Locale.ROOT), "");
    if (pIen.isEmpty() && kernel.store().exists("XTV898951", paramName.trim())) pIen = paramName.trim();
    if (pIen.isEmpty()) return requestedEnt;
    String seq = "";
    List<String> chain = new ArrayList<>();
    for (int guard = 0; guard < 20; guard++) {
      seq = globals.order("XTV", List.of("8989.51", pIen, "30", seq), 1);
      if (seq.isEmpty()) break;
      if (!seq.matches("[0-9]+(\\.[0-9]+)?")) continue;
      String n0 = globals.get("XTV", List.of("8989.51", pIen, "30", seq, "0"));
      String fileNum = VistaGlobalStore.pieceOf(n0, "^", 2);
      String abbr = switch (fileNum) {
        case "200" -> "USR";
        case "44" -> "LOC";
        case "49" -> "SRV";
        case "4" -> "DIV";
        case "4.2" -> "SYS";
        case "9.4" -> "PKG";
        case "404.51" -> "TEA";
        case "100.21" -> "OTL";
        case "8930" -> "CLS";
        case "405.4" -> "BED";
        case "42" -> "WRD";
        default -> "";
      };
      if (!abbr.isEmpty()) chain.add(abbr);
    }
    return chain.isEmpty() ? requestedEnt : String.join("^", chain);
  }

  /**
   * Exact VistA XPAR.m GETLST resolution using ^XTV(8989.5,"AC",PAR,ENT,INST)=VAL directly from MumpsGlobalTree.
   * Returns null if ^XTV(8989.5,"AC",paramIen) is not populated in the tree (caller falls back to flat store).
   */
  private List<String> xparGetListFromAcTree(String entityChain, String paramName, String duz, String duz2) {
    if (paramName == null || paramName.isBlank()) return null;
    String pTrim = paramName.trim();
    String pIen = "";
    if (pTrim.matches("[0-9]+")) {
      pIen = pTrim;
    } else {
      pIen = globals.order("XTV", List.of("8989.51", "B", pTrim, ""), 1);
      if (pIen.isEmpty()) {
        pIen = kernel.store().xparIndex().paramNameToIen().getOrDefault(pTrim.toUpperCase(Locale.ROOT), "");
      }
    }
    if (pIen.isEmpty()) return null;
    if (globals.data("XTV", List.of("8989.5", "AC", pIen)) == 0) return null;

    String domIen = VistaGlobalStore.pieceOf(globals.get("XTV", List.of("8989.3", "1", "0")), "^", 1);
    if (domIen.isEmpty()) domIen = "400";
    String u = (duz == null || duz.isBlank()) ? "1" : duz.trim();
    String d2 = (duz2 == null || duz2.isBlank()) ? "500" : duz2.trim();

    String rawChain = (entityChain == null || entityChain.isBlank()) ? "USR^DIV^SYS^PKG" : entityChain;
    String winningEnt = "";
    for (String tokRaw : rawChain.split("\\^")) {
      String tok = tokRaw.trim();
      if (tok.isEmpty()) continue;
      String candidate = resolveSingleXparEntityVp(tok, u, d2, domIen, pIen);
      if (!candidate.isEmpty() && globals.data("XTV", List.of("8989.5", "AC", pIen, candidate)) != 0) {
        winningEnt = candidate;
        break;
      }
    }
    if (winningEnt.isEmpty()) return List.of();

    List<String> out = new ArrayList<>();
    String inst = "";
    int guard = 0;
    while (guard++ < 5000) {
      inst = globals.order("XTV", List.of("8989.5", "AC", pIen, winningEnt, inst), 1);
      if (inst.isEmpty()) break;
      String val = globals.get("XTV", List.of("8989.5", "AC", pIen, winningEnt, inst));
      out.add(inst + "^" + val);
    }
    return out;
  }

  private String resolveSingleXparEntityVp(String tok, String duz, String duz2, String domIen, String pIen) {
    if (tok.contains(";")) return tok;
    String up = tok.toUpperCase(Locale.ROOT);
    if ("USR".equals(up)) return duz + ";VA(200,";
    if ("DIV".equals(up)) return duz2 + ";DIC(4,";
    if ("SYS".equals(up)) return domIen + ";DIC(4.2,";
    if ("SRV".equals(up)) {
      String srv = VistaGlobalStore.pieceOf(globals.get("VA", List.of("200", duz, "5")), "^", 1);
      return srv.isEmpty() ? "" : srv + ";DIC(49,";
    }
    if ("PKG".equals(up)) {
      // Find any package entity present under ^XTV(8989.5,"AC",pIen)
      String e = "";
      int g = 0;
      while (g++ < 2000) {
        e = globals.order("XTV", List.of("8989.5", "AC", pIen, e), 1);
        if (e.isEmpty()) break;
        if (e.endsWith(";DIC(9.4,")) return e;
      }
      return "";
    }
    int dot = tok.indexOf('.');
    if (dot > 0) {
      String pre = tok.substring(0, dot).toUpperCase(Locale.ROOT);
      String rest = tok.substring(dot + 1).trim();
      String fn = globals.order("XTV", List.of("8989.518", "C", pre, ""), 1);
      if (fn.isEmpty()) return "";
      String gl = globals.get("DIC", List.of(fn, "0", "GL"));
      if (gl.startsWith("^")) gl = gl.substring(1);
      if (gl.isEmpty()) return "";
      if (rest.startsWith("`")) {
        String id = rest.substring(1).trim();
        return id.isEmpty() || "0".equals(id) ? "" : id + ";" + gl;
      }
      String id = evalDicFind1Tree(fn, rest, "B");
      return (id == null || id.isEmpty() || "0".equals(id)) ? "" : id + ";" + gl;
    }
    return "";
  }
}
