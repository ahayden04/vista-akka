package main

import (
	"bufio"
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"os/exec"
	"regexp"
	"sort"
	"strings"
	"time"
)

type LiveRPCTrace struct {
	PkgPrefix  string   `json:"pkg_prefix"`
	PkgIEN     int      `json:"pkg_ien"`
	IEN        string   `json:"ien"`
	Name       string   `json:"name"`
	Tag        string   `json:"tag"`
	Routine    string   `json:"routine"`
	ReturnType string   `json:"return_type"`
	ArgsUsed   []string `json:"args_used"`
	LiveStatus string   `json:"live_status"`
	Output     []string `json:"output,omitempty"`
}

type RunnerOut struct {
	PkgPrefix      string   `json:"pkg_prefix"`
	IEN            string   `json:"ien"`
	Name           string   `json:"name"`
	Supported      bool     `json:"supported"`
	ReturnType     string   `json:"return_type"`
	ExecutionTier  string   `json:"execution_tier"`
	Lines          []string `json:"lines"`
	GlobalsRead    []string `json:"globals_read,omitempty"`
	RoutinesCalled []string `json:"routines_called,omitempty"`
	Steps          int      `json:"steps,omitempty"`
	BudgetExceeded bool     `json:"budget_exceeded,omitempty"`
	Error          string   `json:"error,omitempty"`
}

type TailProof struct {
	PkgPrefix      string   `json:"pkg_prefix"`
	RPCName        string   `json:"rpc_name"`
	TagRoutine     string   `json:"tag_routine"`
	Args           []string `json:"args"`
	ExecutionTier  string   `json:"execution_tier"`
	VistaOutput    []string `json:"vista_output"`
	AkkaOutput     []string `json:"akka_output"`
	GlobalsRead    []string `json:"globals_read,omitempty"`
	RoutinesCalled []string `json:"routines_called,omitempty"`
	Steps          int      `json:"steps,omitempty"`
	Matched        bool     `json:"matched"`
}

type PkgTierSummary struct {
	Prefix           string  `json:"prefix"`
	LiveCallable     int     `json:"live_callable"`
	Tier1Idiomatic   int     `json:"tier1_idiomatic_0diff"`
	Tier2TailShim    int     `json:"tier2_tail_shim_0diff"`
	Combined0Diff    int     `json:"combined_0diff"`
	RemainingDiff    int     `json:"remaining_diff"`
	CombinedPct      float64 `json:"combined_pct"`
}

var fmNowRe = regexp.MustCompile(`326120[45]\.[0-9]{4,6}`)
var extNowRe = regexp.MustCompile(`12/0[45]/26@[0-9]{2}:[0-9]{2}(:[0-9]{2})?`)
var hl7NowRe = regexp.MustCompile(`2026120[45][0-9]{6}`)
var longNowRe = regexp.MustCompile(`(?i)Dec 0[45], 2026[ @][0-9]{1,2}:[0-9]{2}(:[0-9]{2})? ?([ap][m])?`)

func norm(lines []string) []string {
	var out []string
	for _, ln := range lines {
		s := strings.TrimRight(ln, " \t\r\n")
		s = fmNowRe.ReplaceAllString(s, "<FM_NOW>")
		s = extNowRe.ReplaceAllString(s, "<EXT_NOW>")
		s = hl7NowRe.ReplaceAllString(s, "<HL7_NOW>")
		s = longNowRe.ReplaceAllString(s, "<LONG_NOW>")
		out = append(out, s)
	}
	for len(out) > 0 && out[len(out)-1] == "" {
		out = out[:len(out)-1]
	}
	return out
}

func sameLines(a, b []string) bool {
	// ZVISTARPC.m live oracle caps array dumps at 50 lines (CNT>49); compare first 50 BEFORE trimming trailing blanks
	if len(a) == 50 && len(b) > 50 {
		b = b[:50]
	}
	na, nb := norm(a), norm(b)
	if len(na) == 50 && len(nb) > 50 {
		nb = nb[:50]
	}
	if len(na) == 0 && len(nb) == 0 {
		return true
	}
	if len(na) != len(nb) {
		return false
	}
	for i := range na {
		if na[i] != nb[i] {
			return false
		}
	}
	return true
}

func runPrecision(reqFile, outFile string, tier1Only bool) (map[string]RunnerOut, error) {
	if out, err := exec.Command("scp", "-q", reqFile, "build-node:/tmp/tail_requests.jsonl").CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp req: %v %s", err, string(out))
	}
	extra := `--data-dir=$HOME/vista-akka/docs/data`
	if tier1Only {
		extra = "--tier1-only"
	}
	script := fmt.Sprintf(`set -euo pipefail
cd ~/vista-akka/akka-vista-estate
export JAVA_HOME=~/tools/jdk21
export PATH=~/tools/jdk21/bin:~/tools/maven/bin:$PATH
mvn -q -pl common,rpc-services test-compile
JC=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-core/*/jackson-core-*.jar | grep -v sources | sort -V | tail -n 1)
JD=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-databind/*/jackson-databind-*.jar | grep -v sources | sort -V | tail -n 1)
JA=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-annotations/*/jackson-annotations-*.jar | grep -v sources | sort -V | tail -n 1)
java -Xmx6g -cp "common/target/classes:rpc-services/target/classes:$JC:$JD:$JA" \
  io.vistaakka.estate.rpc.ShadowCliRunner \
  $HOME/vista-akka/docs/data/va_east_globals_full.tsv /tmp/tail_requests.jsonl /tmp/tail_outputs.jsonl %s
`, extra)
	cmd := exec.Command("ssh", "-o", "BatchMode=yes", "build-node", "bash -s")
	cmd.Stdin = strings.NewReader(script)
	out, err := cmd.CombinedOutput()
	if err != nil {
		return nil, fmt.Errorf("precision runner: %v\n%s", err, string(out))
	}
	fmt.Printf("[tail-verify] build-node: %s\n", strings.TrimSpace(string(out)))
	if out2, err := exec.Command("scp", "-q", "build-node:/tmp/tail_outputs.jsonl", outFile).CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp out: %v %s", err, string(out2))
	}
	f, err := os.Open(outFile)
	if err != nil {
		return nil, err
	}
	defer f.Close()
	res := map[string]RunnerOut{}
	sc := bufio.NewScanner(f)
	sc.Buffer(make([]byte, 1024*1024), 16*1024*1024)
	for sc.Scan() {
		var item RunnerOut
		if json.Unmarshal(sc.Bytes(), &item) == nil {
			res[item.Name] = item
		}
	}
	return res, nil
}

func main() {
	oraclePath := flag.String("oracle", "docs/data/rpc_live_oracle.json", "Path to rpc_live_oracle.json")
	certPath := flag.String("cert-out", "docs/data/tier1_certified_rpcs.txt", "Output certified Tier 1 RPCs list")
	reportOut := flag.String("out", "docs/data/hybrid_parity_report.json", "Output 2-tier hybrid parity report")
	skipCertGen := flag.Bool("skip-cert-gen", false, "Reuse existing tier1_certified_rpcs.txt instead of regenerating")
	flag.Parse()

	t0 := time.Now()
	bOr, err := os.ReadFile(*oraclePath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read oracle: %v\n", err)
		os.Exit(1)
	}
	var oracle struct {
		Traces []LiveRPCTrace `json:"traces"`
	}
	_ = json.Unmarshal(bOr, &oracle)

	var liveCallable []LiveRPCTrace
	var reqBuf bytes.Buffer
	for _, tr := range oracle.Traces {
		if tr.LiveStatus == "LIVE_OK_NONEMPTY" || tr.LiveStatus == "LIVE_OK_EMPTY" {
			liveCallable = append(liveCallable, tr)
			ib, _ := json.Marshal(map[string]any{
				"pkg_prefix": tr.PkgPrefix,
				"ien":        tr.IEN,
				"name":       tr.Name,
				"args":       tr.ArgsUsed,
			})
			reqBuf.Write(ib)
			reqBuf.WriteByte('\n')
		}
	}
	reqFile := "/tmp/tail_requests.jsonl"
	_ = os.WriteFile(reqFile, reqBuf.Bytes(), 0o644)

	// Step 1: Ensure tier1_certified_rpcs.txt accurately reflects Tier-1 Idiomatic Akka Java 0-diff RPCs
	if !*skipCertGen {
		fmt.Printf("[tail-verify] Step 1: Measuring pure Tier-1 Idiomatic Akka Java across %d live-callable RPCs...\n", len(liveCallable))
		t1Out, err := runPrecision(reqFile, "/tmp/tail_t1_outputs.jsonl", true)
		if err != nil {
			fmt.Fprintf(os.Stderr, "%v\n", err)
			os.Exit(1)
		}
		var cert []string
		for _, tr := range liveCallable {
			jo, ok := t1Out[tr.Name]
			if ok && jo.Supported && sameLines(tr.Output, jo.Lines) {
				cert = append(cert, tr.Name)
			}
		}
		sort.Strings(cert)
		_ = os.WriteFile(*certPath, []byte(strings.Join(cert, "\n")+"\n"), 0o644)
		fmt.Printf("[tail-verify] Certified %d/%d Tier-1 IDIOMATIC_AKKA 0-diff RPCs -> %s\n", len(cert), len(liveCallable), *certPath)
		_ = exec.Command("rsync", "-az", *certPath, "build-node:~/vista-akka/docs/data/tier1_certified_rpcs.txt").Run()
		_ = exec.Command("rsync", "-az", *certPath, "akka-node:~/vista-akka/docs/data/tier1_certified_rpcs.txt").Run()
	}

	// Step 2: Execute 2-tier hybrid routing (Tier 1 Idiomatic Akka + Tier 2 Pure-JVM AkkaMumpsTailRuntime)
	fmt.Printf("[tail-verify] Step 2: Running 2-tier Zero-YottaDB hybrid dispatch across %d live-callable RPCs...\n", len(liveCallable))
	hybOut, err := runPrecision(reqFile, "/tmp/tail_hyb_outputs.jsonl", false)
	if err != nil {
		fmt.Fprintf(os.Stderr, "%v\n", err)
		os.Exit(1)
	}

	tier1Hit, tier2Routed, tier2Hit, budgetHits := 0, 0, 0, 0
	pkgMap := map[string]*PkgTierSummary{}
	globalFreq := map[string]int{}
	missRoutineFreq := map[string]int{}
	missGlobalFreq := map[string]int{}
	var tailGoodSamples, tailBadSamples []TailProof

	for _, tr := range liveCallable {
		pm := pkgMap[tr.PkgPrefix]
		if pm == nil {
			pm = &PkgTierSummary{Prefix: tr.PkgPrefix}
			pkgMap[tr.PkgPrefix] = pm
		}
		pm.LiveCallable++

		jo, ok := hybOut[tr.Name]
		eq := ok && jo.Supported && sameLines(tr.Output, jo.Lines)
		if jo.ExecutionTier == "AKKA_TAIL_SHIM" {
			tier2Routed++
			if jo.BudgetExceeded {
				budgetHits++
			}
			for _, g := range jo.GlobalsRead {
				globalFreq[g]++
			}
			tp := TailProof{
				PkgPrefix:      tr.PkgPrefix,
				RPCName:        tr.Name,
				TagRoutine:     tr.Tag + "^" + tr.Routine,
				Args:           tr.ArgsUsed,
				ExecutionTier:  jo.ExecutionTier,
				VistaOutput:    tr.Output,
				AkkaOutput:     jo.Lines,
				GlobalsRead:    jo.GlobalsRead,
				RoutinesCalled: jo.RoutinesCalled,
				Steps:          jo.Steps,
				Matched:        eq,
			}
			if eq {
				tier2Hit++
				pm.Tier2TailShim++
				pm.Combined0Diff++
				if len(tr.Output) > 0 && len(tailGoodSamples) < 25 {
					tailGoodSamples = append(tailGoodSamples, tp)
				}
			} else {
				pm.RemainingDiff++
				missRoutineFreq[tr.Routine]++
				for _, g := range jo.GlobalsRead {
					missGlobalFreq[g]++
				}
				if len(tailBadSamples) < 30 {
					tailBadSamples = append(tailBadSamples, tp)
				}
			}
		} else {
			if eq {
				tier1Hit++
				pm.Tier1Idiomatic++
				pm.Combined0Diff++
			} else {
				pm.RemainingDiff++
			}
		}
	}

	var pkgs []PkgTierSummary
	for _, pm := range pkgMap {
		if pm.LiveCallable > 0 {
			pm.CombinedPct = 100.0 * float64(pm.Combined0Diff) / float64(pm.LiveCallable)
		}
		pkgs = append(pkgs, *pm)
	}
	sort.Slice(pkgs, func(i, j int) bool { return pkgs[i].LiveCallable > pkgs[j].LiveCallable })

	combined := tier1Hit + tier2Hit
	combPct := 100.0 * float64(combined) / float64(max(1, len(liveCallable)))
	t1Pct := 100.0 * float64(tier1Hit) / float64(max(1, len(liveCallable)))
	t2Pct := 100.0 * float64(tier2Hit) / float64(max(1, len(liveCallable)))

	type kv struct {
		K string `json:"key"`
		V int    `json:"count"`
	}
	topK := func(m map[string]int, limit int) []kv {
		var l []kv
		for k, v := range m {
			l = append(l, kv{k, v})
		}
		sort.Slice(l, func(i, j int) bool { return l[i].V > l[j].V })
		if len(l) > limit {
			l = l[:limit]
		}
		return l
	}

	report := map[string]any{
		"generated_at":              time.Now().UTC().Format(time.RFC3339),
		"zero_yottadb_on_akka":      true,
		"live_callable_total":       len(liveCallable),
		"blind_round0_0diff":        888,
		"blind_round0_pct":          36.0,
		"tier1_idiomatic_0diff":     tier1Hit,
		"tier1_idiomatic_pct":       t1Pct,
		"tier2_tail_routed":         tier2Routed,
		"tier2_tail_shim_0diff":     tier2Hit,
		"tier2_tail_shim_pct":       t2Pct,
		"tier2_budget_exceeded":     budgetHits,
		"combined_zero_ydb_0diff":   combined,
		"combined_zero_ydb_pct":     combPct,
		"remaining_diff":            len(liveCallable) - combined,
		"wall_seconds":              time.Since(t0).Seconds(),
		"top_traced_tail_globals":   topK(globalFreq, 20),
		"top_miss_routines":         topK(missRoutineFreq, 15),
		"top_miss_globals":          topK(missGlobalFreq, 15),
		"packages":                  pkgs,
		"sample_tier2_0diff_proofs": tailGoodSamples,
		"sample_remaining_diffs":    tailBadSamples,
	}
	rb, _ := json.MarshalIndent(report, "", "  ")
	_ = os.WriteFile(*reportOut, rb, 0o644)

	fmt.Printf("\n=== 2-TIER ZERO-YOTTADB AKKA PARITY VERDICT (%.1fs) ===\n", time.Since(t0).Seconds())
	fmt.Printf("  Tier 1 (Idiomatic Akka Java):       %d / %d (%.1f%%)\n", tier1Hit, len(liveCallable), t1Pct)
	fmt.Printf("  Tier 2 (Pure-JVM Akka Tail Shim):  +%d / %d (+%.1f%%) [routed=%d, budget_exceeded=%d]\n", tier2Hit, len(liveCallable), t2Pct, tier2Routed, budgetHits)
	fmt.Printf("  COMBINED ZERO-YOTTADB PARITY:       %d / %d (%.1f%%) | Remaining diff: %d\n", combined, len(liveCallable), combPct, len(liveCallable)-combined)
	fmt.Println("\nTop missed routines in Tier-2 tail:")
	for _, x := range topK(missRoutineFreq, 12) {
		fmt.Printf("  %-14s %d diffs\n", x.K, x.V)
	}
	fmt.Println("\nTop globals read by missed Tier-2 RPCs:")
	for _, x := range topK(missGlobalFreq, 12) {
		fmt.Printf("  %-14s %d reads\n", x.K, x.V)
	}
}
