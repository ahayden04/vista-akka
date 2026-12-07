package io.vistaakka.estate.mumps;

import static org.assertj.core.api.Assertions.assertThat;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.mumps.MumpsInterpreter.CallArg;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class MumpsInterpreterTest {

  @Test
  void globalTreeCollationDataOrderQueryMergeAndOverlay() {
    MumpsGlobalTree base = new MumpsGlobalTree();
    base.set("DPT", List.of("10", "0"), "TEN");
    base.set("DPT", List.of("2", "0"), "TWO");
    base.set("DPT", List.of("-1", "0"), "NEG");
    base.set("DPT", List.of("B", "SMITH", "2"), "");
    base.set("DPT", List.of("B", "ADAMS", "10"), "");
    base.set("DPT", List.of("0"), "PATIENT^2I^2^2");

    // Exact $D codes: 0 (none), 1 (leaf value only), 10 (children only), 11 (value + children)
    assertThat(base.data("DPT", List.of("999"))).isEqualTo(0);
    assertThat(base.data("DPT", List.of("2", "0"))).isEqualTo(1);
    assertThat(base.data("DPT", List.of("2"))).isEqualTo(10);
    base.set("DPT", List.of("2"), "ROOTVAL");
    assertThat(base.data("DPT", List.of("2"))).isEqualTo(11);

    // Exact MUMPS canonical collation order: -1, 0, 2, 10, "B"
    List<String> fwd = new ArrayList<>();
    String k = "";
    while (!(k = base.order("DPT", List.of(k), 1)).isEmpty()) fwd.add(k);
    assertThat(fwd).containsExactly("-1", "0", "2", "10", "B");

    // Exact reverse $O(..., -1): "B", 10, 2, 0, -1
    List<String> rev = new ArrayList<>();
    k = "";
    while (!(k = base.order("DPT", List.of(k), -1)).isEmpty()) rev.add(k);
    assertThat(rev).containsExactly("B", "10", "2", "0", "-1");

    // $Q depth-first traversal
    assertThat(base.query("DPT", List.of("-1"), true)).isEqualTo("^DPT(-1,0)");
    assertThat(base.query("DPT", List.of("10", "0"), true)).isEqualTo("^DPT(\"B\",\"ADAMS\",10)");

    // Overlay isolates writes & kills from shared base
    MumpsGlobalTree.Overlay ov = new MumpsGlobalTree.Overlay(base);
    ov.set("DPT", List.of("5", "0"), "FIVE");
    ov.kill("DPT", List.of("10"));
    assertThat(ov.get("DPT", List.of("5", "0"))).isEqualTo("FIVE");
    assertThat(ov.data("DPT", List.of("10"))).isEqualTo(0);
    assertThat(base.data("DPT", List.of("10"))).isEqualTo(10); // base untouched!
    assertThat(base.data("DPT", List.of("5"))).isEqualTo(0);
  }

  @Test
  void leftToRightExpressionsPatternMatchAndIntrinsics() {
    MumpsInterpreter m = new MumpsInterpreter(MumpsGlobalTree.empty(), new MumpsRoutineLoader());
    m.execSnippet("S A=1+2*3,B=1+(2*3),C=10\\3,D=10#3,E=\"VA\"_\"-\"_500");
    assertThat(m.getLocal("A", List.of())).isEqualTo("9");  // MUMPS left-to-right!
    assertThat(m.getLocal("B", List.of())).isEqualTo("7");
    assertThat(m.getLocal("C", List.of())).isEqualTo("3");
    assertThat(m.getLocal("D", List.of())).isEqualTo("1");
    assertThat(m.getLocal("E", List.of())).isEqualTo("VA-500");

    // Pattern match ?
    m.execSnippet("S P1=(\"3261204\"?7N),P2=(\"ABC12\"?3U2N),P3=(\"123-45\"?3N1\"-\"2N),P4=(\"NO\"?3N)");
    assertThat(m.getLocal("P1", List.of())).isEqualTo("1");
    assertThat(m.getLocal("P2", List.of())).isEqualTo("1");
    assertThat(m.getLocal("P3", List.of())).isEqualTo("1");
    assertThat(m.getLocal("P4", List.of())).isEqualTo("0");

    // $P, SET $P, $E, $L, $F, $TR, $S, $C, $A, $J
    m.execSnippet("S X=\"A^B^C\",$P(X,\"^\",2)=\"BETA\",$P(X,\"^\",5)=\"EPS\"");
    assertThat(m.getLocal("X", List.of())).isEqualTo("A^BETA^C^^EPS");
    m.execSnippet("S L=$L(X,\"^\"),F=$F(X,\"BETA\"),TR=$TR(\"abc\",\"abc\",\"XYZ\"),SL=$S(0:\"NO\",1:\"YES\",1:\"LATE\")");
    assertThat(m.getLocal("L", List.of())).isEqualTo("5");
    assertThat(m.getLocal("F", List.of())).isEqualTo("7");
    assertThat(m.getLocal("TR", List.of())).isEqualTo("XYZ");
    assertThat(m.getLocal("SL", List.of())).isEqualTo("YES");
  }

  @Test
  void dotBlocksNewScopingPassByRefForLoopNakedRefsAndText() {
    MumpsGlobalTree g = new MumpsGlobalTree();
    g.set("SC", List.of("1", "0"), "PRIMARY CARE^C");
    g.set("SC", List.of("1", "I"), "ACTIVE");
    g.set("SC", List.of("2", "0"), "CARDIOLOGY^C");

    MumpsRoutineLoader loader = new MumpsRoutineLoader();
    loader.registerSource("ZTEST", String.join("\n",
        "ZTEST ; Unit test routine",
        " Q",
        "MAIN(OUT,LIMIT) ; Test NEW, dot-blocks, FOR+QUIT, pass-by-ref, naked ref, $$FN, $T",
        " N I,CNT,X",
        " S CNT=0,X=\"OUTER\"",
        " D HELPER(.OUT,.CNT)",
        " S I=0",
        " F  S I=$O(^SC(I)) Q:+I=0!(CNT'<LIMIT)  D",
        " . N X",
        " . S X=$P(^SC(I,0),\"^\",1)",
        " . S CNT=CNT+1",
        " . S OUT(CNT)=I_\"^\"_X_\"^\"_$$TAG(I)",
        " . I I=1 S OUT(\"NAKED\")=$G(^(\"I\"))",
        " S OUT(\"AFTER_NEW\")=X",
        " S OUT(\"TEXT\")=$P($T(DATA+1),\";;\",2)",
        " Q",
        "HELPER(ARR,N) ;",
        " S N=N+1,ARR(N)=\"HDR\"",
        " Q",
        "TAG(V) ;",
        " Q \"T\"_V",
        "DATA ;",
        " ;;INLINE-TABLE-ROW-1"
    ));

    MumpsInterpreter m = new MumpsInterpreter(g, loader);
    m.callDo("MAIN", "ZTEST", List.of(CallArg.byRef("Y"), CallArg.byVal("5")));

    assertThat(m.getLocal("Y", List.of("1"))).isEqualTo("HDR");
    assertThat(m.getLocal("Y", List.of("2"))).isEqualTo("1^PRIMARY CARE^T1");
    assertThat(m.getLocal("Y", List.of("3"))).isEqualTo("2^CARDIOLOGY^T2");
    assertThat(m.getLocal("Y", List.of("NAKED"))).isEqualTo("ACTIVE");
    assertThat(m.getLocal("Y", List.of("AFTER_NEW"))).isEqualTo("OUTER");
    assertThat(m.getLocal("Y", List.of("TEXT"))).isEqualTo("INLINE-TABLE-ROW-1");
  }

  @Test
  void instructionBudgetPreventsInfiniteLoopHang() {
    MumpsRoutineLoader loader = new MumpsRoutineLoader();
    loader.registerSource("ZLOOP", "ZLOOP ;\nRUN(Y) ;\n N I S I=0\n F  S I=I+1\n S Y=\"NEVER\"\n Q\n");
    MumpsInterpreter m = new MumpsInterpreter(MumpsGlobalTree.empty(), loader, VistaGlobalStore.empty(), 2000, 16);
    long t0 = System.nanoTime();
    m.callDo("RUN", "ZLOOP", List.of(CallArg.byRef("Y")));
    var trace = m.buildTrace(t0, "");
    assertThat(trace.budgetExceeded()).isTrue();
    assertThat(trace.stepsExecuted()).isGreaterThanOrEqualTo(2000);
    assertThat(m.getLocal("Y", List.of())).isEmpty();
  }

  @Test
  void liveBundledVistaRoutineExecutesZeroYottaDb() throws Exception {
    Path dataDir = Path.of("../../docs/data");
    if (MumpsGlobalTree.resolveTreePath(dataDir) == null) {
      dataDir = Path.of("docs/data");
    }
    if (MumpsGlobalTree.resolveTreePath(dataDir) == null) return;

    VistaGlobalStore flat = VistaGlobalStore.loadTsv(dataDir.resolve("va_east_globals_full.tsv"));
    AkkaMumpsTailRuntime rt = AkkaMumpsTailRuntime.loadFromDataDir(dataDir, flat);
    assertThat(rt.loadedGlobalRoots()).isGreaterThan(100);
    assertThat(rt.registeredEntrypoints()).isGreaterThan(4000);

    var req = new VistaRpc.RpcRequest("OR GET COMBAT VET", "va-east", "1", List.of("101"), Map.of());
    var res = rt.execute(req);
    assertThat(res.response().supported()).isTrue();
    assertThat(res.response().executionTier()).isEqualTo(VistaRpc.TIER_AKKA_TAIL_SHIM);
    assertThat(res.response().singleValue()).isEqualTo("NOTCV");
    assertThat(res.trace().routinesCalled()).isNotEmpty();
    assertThat(res.trace().budgetExceeded()).isFalse();
  }

  @Test
  void phase9AnsiMumpsAndFileManSemantics() {
    MumpsGlobalTree g = MumpsGlobalTree.empty();
    // File #999900 with output transform, computed field, and t11 boolean
    g.set("DIC", List.of("999900", "0", "GL"), "^ZT999(");
    g.set("DD", List.of("999900", ".01", "0"), "NAME^F^^0;1^K:$L(X)>30 X");
    g.set("DD", List.of("999900", "1", "0"), "FLAG^St11^^0;2^Q");
    g.set("DD", List.of("999900", "2", "0"), "CODE^F^^0;3^Q");
    g.set("DD", List.of("999900", "2", "2"), "S Y=\"FMT-\"_Y");
    g.set("DD", List.of("999900", "3", "0"), "COMP^CJ20^^ ; ^S X=$P(^ZT999(D0,0),U,1)_\"!\"");
    g.set("ZT999", List.of("1", "0"), "ALPHA^1^42");

    MumpsRoutineLoader loader = new MumpsRoutineLoader();
    String src = String.join("\n",
        "ZP9 ; Phase 9 MUMPS semantics test",
        "RUN(OUT) ;",
        " N A,B,R,PCLOG,SEX,AGE,FI",
        " S U=\"^\",B=\"x^y^z\",R=\"ARR\"",
        " S (A,$P(B,U,2),@R@(1,\"TYPE\"))=\"VAL\"",
        " S OUT(\"GRP_A\")=A,OUT(\"GRP_B\")=B,OUT(\"GRP_R\")=$G(ARR(1,\"TYPE\"))",
        " ; Expression indirection @PCLOG",
        " S SEX=1,AGE=1,FI(1)=1,FI(2)=0,PCLOG=\"(SEX)&(AGE)&FI(1)&'FI(2)\"",
        " S OUT(\"INDIR\")=$S(@PCLOG:\"TRUE\",1:\"FALSE\")",
        " ; $TEST: preserved across dot-block DO, propagated from D TAG^RTN",
        " I 1 D",
        " . I 0 S OUT(\"NEVER\")=1",
        " S OUT(\"DOT_T\")=$T",
        " D SETFALSE^ZP9",
        " S OUT(\"CALL_T\")=$T",
        " ; FileMan DIQ output transform, computed field, t11 boolean",
        " S OUT(\"BOOL\")=$$GET1^DIQ(999900,\"1,\",1)",
        " S OUT(\"OT\")=$$GET1^DIQ(999900,\"1,\",2)",
        " S OUT(\"COMP\")=$$GET1^DIQ(999900,\"1,\",3)",
        " ; 15-digit numeric precision (FileMan date-time math) and $$CREF^DILF open-paren close",
        " S OUT(\"PREC\")=(3170717.1+.0000001)",
        " S OUT(\"CREF\")=$$CREF^DILF(\"^DIC(4.2,0\")",
        " Q",
        "SETFALSE ;",
        " I 0",
        " Q");
    loader.registerSource("ZP9", src);

    MumpsInterpreter m = new MumpsInterpreter(g, loader);
    m.callDo("RUN", "ZP9", List.of(CallArg.byRef("OUT")));

    assertThat(m.getLocal("OUT", List.of("GRP_A"))).isEqualTo("VAL");
    assertThat(m.getLocal("OUT", List.of("GRP_B"))).isEqualTo("x^VAL^z");
    assertThat(m.getLocal("OUT", List.of("GRP_R"))).isEqualTo("VAL");
    assertThat(m.getLocal("OUT", List.of("INDIR"))).isEqualTo("TRUE");
    assertThat(m.getLocal("OUT", List.of("DOT_T"))).isEqualTo("1");
    assertThat(m.getLocal("OUT", List.of("CALL_T"))).isEqualTo("0");
    assertThat(m.getLocal("OUT", List.of("BOOL"))).isEqualTo("YES");
    assertThat(m.getLocal("OUT", List.of("OT"))).isEqualTo("FMT-42");
    assertThat(m.getLocal("OUT", List.of("COMP"))).isEqualTo("ALPHA!");
    assertThat(m.getLocal("OUT", List.of("PREC"))).isEqualTo("3170717.1000001");
    assertThat(m.getLocal("OUT", List.of("CREF"))).isEqualTo("^DIC(4.2,0)");
  }
}
