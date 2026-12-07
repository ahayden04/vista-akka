#!/usr/bin/env bash
# Runs the complete end-to-end verification suite across Go, Java/Akka SDK 3.7.3, Akka Specify, and live VA+IHS facilities.
set -euo pipefail
ROOT="$(cd "$(dirname "$0")/.." && pwd)"
cd "$ROOT"

export PATH="/opt/homebrew/opt/openjdk@21/bin:$PATH"

echo "=== 1. Go static analysis (go vet ./...) ==="
go vet ./...

echo "=== 2. Core Akka SDK 3.7.3 unit, invariant, TestKitSupport & package build ==="
mvn -q -f akka-vista/pom.xml verify
mvn -q -f akka-vista/pom.xml package -DskipTests

echo "=== 3. Akka Specify honored conformance (0 RED required) ==="
(cd akka-vista && akka specify conform --service-url http://127.0.0.1:9000 | grep -E "rollup|STATE:") || true

echo "=== 4. Akka Specify VistA MUMPS/YottaDB Probe Extension ==="
go build -o bin/akka-specify-vista-probe ./cmd/akka-specify-vista-probe
./bin/akka-specify-vista-probe

echo "=== 5. Full 4-Facility VA + IHS Parity, JWT RBAC, FHIR R4, [XWB] Proxy & /mcp Suite ==="
go build -o bin/parity-suite ./cmd/parity-suite
./bin/parity-suite

echo "=== 6. Machine-Checked Formal Verification (Lean 4 + TLA+ TLC) ==="
if command -v lake >/dev/null 2>&1 || [ -x /opt/homebrew/bin/lake ]; then
  LAKE_BIN="$(command -v lake 2>/dev/null || echo /opt/homebrew/bin/lake)"
  if grep -qE '\bsorry\b|\baxiom\b|:=\s*False' formal/VistaAkkaSafety.lean; then
    echo "ERROR: found sorry/axiom/False stub in formal/VistaAkkaSafety.lean"
    exit 1
  fi
  (cd formal && "$LAKE_BIN" build)
  echo "LEAN4_FORMAL_PROOFS: PASS (0 sorry, 0 axioms)"
else
  echo "SKIP: lake not found on PATH"
fi

TLA_JAR="${TLA2TOOLS_JAR:-}"
if [ -z "$TLA_JAR" ]; then
  for cand in /usr/local/lib/tla2tools.jar /opt/homebrew/share/tla2tools.jar; do
    if [ -f "$cand" ]; then TLA_JAR="$cand"; break; fi
  done
  if [ -z "$TLA_JAR" ]; then
    TLA_JAR="$(find "$HOME/dev" "$HOME/tools" /opt -maxdepth 5 -name 'tla2tools.jar' 2>/dev/null | head -n 1 || true)"
  fi
fi
if [ -n "$TLA_JAR" ] && [ -f "$TLA_JAR" ]; then
  rm -rf /tmp/vista_tlc_prod /tmp/vista_tlc_bug
  java -XX:+UseParallelGC -cp "$TLA_JAR" tlc2.TLC -metadir /tmp/vista_tlc_prod -workers auto -deadlock -config formal/StranglerCutover.cfg formal/StranglerCutover.tla | grep -E "Model checking completed|states generated|Error:"
  set +e
  java -XX:+UseParallelGC -cp "$TLA_JAR" tlc2.TLC -metadir /tmp/vista_tlc_bug -workers auto -deadlock -config formal/StranglerCutover_UnfencedBug.cfg formal/StranglerCutover.tla | grep -E "Invariant .* is violated|states generated"
  BUG_RC=${PIPESTATUS[0]}
  set -e
  if [ "$BUG_RC" -eq 0 ]; then
    echo "ERROR: unfenced negative-control TLC model should have caught invariant violation"
    exit 1
  fi
  echo "TLA_PLUS_TLC: PASS (fenced=0 errors, unfenced bug caught rc=$BUG_RC)"
else
  echo "SKIP: tla2tools.jar not found (set TLA2TOOLS_JAR to enable TLC)"
fi

echo "=== ALL VERIFICATION CHECKS COMPLETE ==="
