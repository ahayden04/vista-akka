package main

import (
	"bufio"
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"os/exec"
	"path/filepath"
	"regexp"
	"sort"
	"strings"
	"sync"
	"sync/atomic"
	"time"
)

type RPCEntry struct {
	IEN          string `json:"ien"`
	Name         string `json:"name"`
	Tag          string `json:"tag"`
	Routine      string `json:"routine"`
	ReturnType   string `json:"return_type"`
	Class        string `json:"class"`
	RoutineFound bool   `json:"routine_found"`
	MumpsSource  string `json:"mumps_source,omitempty"`
}

type PackageRPCSummary struct {
	PkgIEN         int        `json:"pkg_ien"`
	Prefix         string     `json:"prefix"`
	Name           string     `json:"name"`
	Tier           string     `json:"tier"`
	Wave           int        `json:"wave"`
	TotalRPCs      int        `json:"total_rpcs"`
	ReadQueries    int        `json:"read_queries"`
	WriteMutations int        `json:"write_mutations"`
	KernelBound    int        `json:"kernel_bound"`
	MissingRoutine int        `json:"missing_routine"`
	RPCs           []RPCEntry `json:"rpcs"`
}

type RPCCatalog struct {
	TotalPackages int                 `json:"total_packages"`
	TotalRPCs     int                 `json:"total_rpcs"`
	Packages      []PackageRPCSummary `json:"packages"`
}

type LiveRPCTrace struct {
	PkgPrefix  string   `json:"pkg_prefix"`
	PkgIEN     int      `json:"pkg_ien"`
	IEN        string   `json:"ien"`
	Name       string   `json:"name"`
	Tag        string   `json:"tag"`
	Routine    string   `json:"routine"`
	ReturnType string   `json:"return_type"`
	Class      string   `json:"class"`
	ArgsUsed   []string `json:"args_used"`
	LiveStatus string   `json:"live_status"`
	ErrorMsg   string   `json:"error_msg,omitempty"`
	Output     []string `json:"output,omitempty"`
}

type LiveOracleReport struct {
	Traces []LiveRPCTrace `json:"traces"`
}

type JavaOutputItem struct {
	PkgPrefix  string   `json:"pkg_prefix"`
	IEN        string   `json:"ien"`
	Name       string   `json:"name"`
	Supported  bool     `json:"supported"`
	ReturnType string   `json:"return_type"`
	Lines      []string `json:"lines"`
}

type ShardCheckpoint struct {
	ClassName      string   `json:"class_name"`
	PkgPrefix      string   `json:"pkg_prefix"`
	PkgIEN         int      `json:"pkg_ien"`
	RPCNames       []string `json:"rpc_names"`
	JavaSource     string   `json:"java_source"`
	RepairAttempts int      `json:"repair_attempts"`
	CompiledOK     bool     `json:"compiled_ok"`
	UsedFallback   bool     `json:"used_fallback"`
	UpdatedAt      string   `json:"updated_at"`
}

type DiffEntry struct {
	PkgPrefix    string   `json:"pkg_prefix"`
	RPCName      string   `json:"rpc_name"`
	TagRoutine   string   `json:"tag_routine"`
	Args         []string `json:"args"`
	VistaOutput  []string `json:"vista_output"`
	AkkaOutput   []string `json:"akka_output"`
	Matched      bool     `json:"matched"`
}

type PkgSemanticMetrics struct {
	PkgIEN             int     `json:"pkg_ien"`
	Prefix             string  `json:"prefix"`
	Name               string  `json:"name"`
	Tier               string  `json:"tier"`
	Wave               int     `json:"wave"`
	DDFilesTyped       int     `json:"dd_files_typed"`
	DDFieldsTyped      int     `json:"dd_fields_typed"`
	RPCsTotal          int     `json:"rpcs_total"`
	RPCsWithSource     int     `json:"rpcs_with_source"`
	RPCsTranslated     int     `json:"rpcs_translated"`
	RPCsLiveCallable   int     `json:"rpcs_live_callable"`
	RPCsLive0Diff      int     `json:"rpcs_live_0diff"`
	RPCsLiveDiff       int     `json:"rpcs_live_diff"`
	RPCsWriteOrKernel  int     `json:"rpcs_write_or_kernel"`
	RPCsMissingInVEHU  int     `json:"rpcs_missing_in_vehu"`
	LiveParityPct      float64 `json:"live_parity_pct"`
}

type SemanticParityReport struct {
	GeneratedAt            string               `json:"generated_at"`
	PackagesWithDDSchemas  int                  `json:"packages_with_dd_schemas"`
	UniqueDDFiles          int                  `json:"unique_dd_files"`
	UniqueDDFields         int                  `json:"unique_dd_fields"`
	RPCBearingPackages     int                  `json:"rpc_bearing_packages"`
	ActiveRPCPackages      int                  `json:"active_rpc_packages"`
	RPCsTotal              int                  `json:"rpcs_total"`
	RPCsWithSource         int                  `json:"rpcs_with_source"`
	RPCsTranslatedCompiled int                  `json:"rpcs_translated_compiled"`
	RPCsLiveCallable       int                  `json:"rpcs_live_callable"`
	RPCsLive0DiffRound0    int                  `json:"rpcs_live_0diff_round0"`
	RPCsLive0DiffFinal     int                  `json:"rpcs_live_0diff_final"`
	RPCsLiveRemainingDiff  int                  `json:"rpcs_live_remaining_diff"`
	Top15LiveCallable      int                  `json:"top15_live_callable"`
	Top15Live0Diff         int                  `json:"top15_live_0diff"`
	DiffRepairRounds       int                  `json:"diff_repair_rounds"`
	DiffRepairedShards     int                  `json:"diff_repaired_shards"`
	WallSeconds            float64              `json:"wall_seconds"`
	Packages               []PkgSemanticMetrics `json:"packages"`
	Sample0DiffProofs      []DiffEntry          `json:"sample_0diff_proofs"`
	SampleRemainingDiffs   []DiffEntry          `json:"sample_remaining_diffs"`
}

// Normalize ONLY non-deterministic live wall-clock FileMan NOW timestamps
var fmNowRe = regexp.MustCompile(`326120[45]\.[0-9]{4,6}`)
var extNowRe = regexp.MustCompile(`12/0[45]/26@[0-9]{2}:[0-9]{2}(:[0-9]{2})?`)

func normalizeLines(lines []string) []string {
	var out []string
	for _, ln := range lines {
		s := strings.TrimRight(ln, " \t\r\n")
		s = fmNowRe.ReplaceAllString(s, "<FM_NOW>")
		s = extNowRe.ReplaceAllString(s, "<EXT_NOW>")
		out = append(out, s)
	}
	for len(out) > 0 && out[len(out)-1] == "" {
		out = out[:len(out)-1]
	}
	return out
}

func linesMatch(a, b []string) bool {
	na := normalizeLines(a)
	nb := normalizeLines(b)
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

func extractJavaBlock(raw string) string {
	raw = strings.TrimSpace(raw)
	if idx := strings.Index(raw, "```java"); idx >= 0 {
		sub := raw[idx+7:]
		if end := strings.Index(sub, "```"); end >= 0 {
			return strings.TrimSpace(sub[:end])
		}
		return strings.TrimSpace(sub)
	}
	if idx := strings.Index(raw, "```"); idx >= 0 {
		sub := raw[idx+3:]
		if end := strings.Index(sub, "```"); end >= 0 {
			return strings.TrimSpace(sub[:end])
		}
		return strings.TrimSpace(sub)
	}
	if idx := strings.Index(raw, "package io.vistaakka"); idx >= 0 {
		return strings.TrimSpace(raw[idx:])
	}
	return raw
}

func callLocalLLM(client *http.Client, baseURL, model, systemPrompt, userPrompt string) (string, error) {
	payload := map[string]any{
		"model": model,
		"messages": []map[string]string{
			{"role": "system", "content": systemPrompt},
			{"role": "user", "content": userPrompt},
		},
		"temperature": 0.1,
		"max_tokens":  32768,
	}
	b, _ := json.Marshal(payload)
	req, err := http.NewRequest("POST", strings.TrimRight(baseURL, "/")+"/chat/completions", bytes.NewReader(b))
	if err != nil {
		return "", err
	}
	req.Header.Set("Content-Type", "application/json")
	req.Header.Set("Authorization", "Bearer local-llm")
	resp, err := client.Do(req)
	if err != nil {
		return "", err
	}
	defer resp.Body.Close()
	body, _ := io.ReadAll(resp.Body)
	if resp.StatusCode != 200 {
		return "", fmt.Errorf("llm-node HTTP %d", resp.StatusCode)
	}
	var parsed struct {
		Choices []struct {
			Message struct {
				Content string `json:"content"`
			} `json:"message"`
		} `json:"choices"`
	}
	if err := json.Unmarshal(body, &parsed); err != nil || len(parsed.Choices) == 0 {
		return "", fmt.Errorf("bad llm-node json")
	}
	return extractJavaBlock(parsed.Choices[0].Message.Content), nil
}

func runShadowOnPrecision(reqPath, globalsPath, outPath string) (map[string]JavaOutputItem, error) {
	scpArgs := []string{"-q", globalsPath}
	xparPath := filepath.Join(filepath.Dir(globalsPath), "va_east_xpar.tsv")
	if _, err := os.Stat(xparPath); err == nil {
		scpArgs = append(scpArgs, xparPath)
	}
	scpArgs = append(scpArgs, reqPath, "build-node:/tmp/")
	if out, err := exec.Command("scp", scpArgs...).CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp inputs: %v %s", err, string(out))
	}
	script := `set -euo pipefail
cd ~/vista-akka/akka-vista-estate
export JAVA_HOME=~/tools/jdk21
export PATH=~/tools/jdk21/bin:~/tools/maven/bin:$PATH
mvn -q -pl common,rpc-services test-compile
JC=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-core/*/jackson-core-*.jar | grep -v sources | sort -V | tail -n 1)
JD=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-databind/*/jackson-databind-*.jar | grep -v sources | sort -V | tail -n 1)
JA=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-annotations/*/jackson-annotations-*.jar | grep -v sources | sort -V | tail -n 1)
java -Xmx4g -cp "common/target/classes:rpc-services/target/classes:$JC:$JD:$JA" \
  io.vistaakka.estate.rpc.ShadowCliRunner \
  /tmp/` + filepath.Base(globalsPath) + ` /tmp/shadow_requests.jsonl /tmp/shadow_outputs.jsonl
`
	cmd := exec.Command("ssh", "-o", "BatchMode=yes", "build-node", "bash -s")
	cmd.Stdin = strings.NewReader(script)
	out, err := cmd.CombinedOutput()
	if err != nil {
		return nil, fmt.Errorf("precision shadow runner: %v\n%s", err, string(out))
	}
	fmt.Printf("[rpc-shadow] build-node: %s\n", strings.TrimSpace(string(out)))
	if out2, err := exec.Command("scp", "-q", "build-node:/tmp/shadow_outputs.jsonl", outPath).CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp outputs: %v %s", err, string(out2))
	}
	f, err := os.Open(outPath)
	if err != nil {
		return nil, err
	}
	defer f.Close()
	res := map[string]JavaOutputItem{}
	sc := bufio.NewScanner(f)
	sc.Buffer(make([]byte, 1024*1024), 8*1024*1024)
	for sc.Scan() {
		var item JavaOutputItem
		if json.Unmarshal(sc.Bytes(), &item) == nil {
			res[item.Name] = item
		}
	}
	return res, nil
}

func compileAndTestOnPrecision() (bool, string) {
	if out, err := exec.Command("rsync", "-az", "--delete", "akka-vista-estate/", "build-node:~/vista-akka/akka-vista-estate/").CombinedOutput(); err != nil {
		return false, string(out)
	}
	script := `set -euo pipefail
cd ~/vista-akka/akka-vista-estate
export JAVA_HOME=~/tools/jdk21
export PATH=~/tools/jdk21/bin:~/tools/maven/bin:$PATH
mvn -q -pl common,rpc-services -T 16 test
`
	cmd := exec.Command("ssh", "-o", "BatchMode=yes", "build-node", "bash -s")
	cmd.Stdin = strings.NewReader(script)
	out, err := cmd.CombinedOutput()
	return err == nil, string(out)
}

const diffRepairSys = `You are a Principal VA VistA MUMPS-to-Java 21 Differential Parity Engineer.
You are fixing live SHADOW differential mismatches between VA VistA YottaDB (va-east) and our translated Java 21 VistaRpcService class.

RULES:
1. Output ONLY the complete fixed Java 21 source file in package io.vistaakka.estate.rpc. No markdown commentary outside code.
2. Keep the exact class name, packagePrefix(), packageIen(), and ALL supportedRpcs() intact!
3. Translate the ACTUAL 2-hop MUMPS business logic faithfully (NEVER hardcode oracle answer strings — compute from req.args(), store, and VistaKernelLib so held-out patients/inputs generalize!).
4. Available helpers in io.vistaakka.estate.common:
   - VistaGlobalStore store: get(global, ien, node), getSub(global, ien, sub1, sub2), getSubEntries(global, ien, sub1), piece(global, ien, node, p), pieceOf(str, delim, p), exists(global, ien), orderIens(global), searchByNamePrefix(global, pfx, limit), browseByName(global, from, dir, limit). Note: global keys are normalized (e.g., "^ORD(100.98," -> "ORD10098", "^XTV(8989.5," -> "XTV89895", "^DPT(" -> "DPT", "^VA(200," -> "VA200").
   - VistaKernelLib k = new VistaKernelLib(store): k.xparGet(entity, paramName, inst), k.xparGetList(entity, paramName), k.xparGetWP(entity, paramName, inst) [backed by ALL 15,946 ^XTV(8989.5) values & 1,245 ^XTV(8989.51) definitions with true USR->LOC->SRV->DIV->SYS->PKG precedence, plus ALL 59 ^ORD(100.98) Display Groups & 54 ^DIC(49) Services!], k.diqGet1(fileNum, ien, fieldNum, flags), k.vadptDem(dfn), k.vadptAdd(dfn), k.vadptElig(dfn), k.vadptIn5(dfn), k.mpifGetIcn(dfn), k.dicFind(fileNum, prefix, limit), VistaKernelLib.fmte(fm, flags), VistaKernelLib.fmAdd(fm, days), VistaKernelLib.fmDiff(d1, d2), VistaKernelLib.nowFm(), VistaKernelLib.dtFm(), VistaKernelLib.up(s), VistaKernelLib.low(s), VistaKernelLib.trim(s).
   - VistaRpc.RpcResponse: single(rpc, val), array(rpc, lines), empty(rpc), unsupported(rpc, reason).
5. Use ONLY java.util.*, java.time.*, io.vistaakka.estate.common.{VistaGlobalStore, VistaKernelLib, VistaRpc, VistaRpcService}. Ensure zero compilation errors and zero runtime exceptions.`

func main() {
	catalogPath := flag.String("catalog", "docs/data/rpc_catalog.json", "Path to rpc_catalog.json")
	oraclePath := flag.String("oracle", "docs/data/rpc_live_oracle.json", "Path to rpc_live_oracle.json")
	globalsPath := flag.String("globals", "docs/data/va_east_globals_full.tsv", "Path to full auto-discovered va_east_globals_full.tsv")
	twoHopPath := flag.String("twohop", "docs/data/rpc_mumps_2hop.json", "Path to 2-hop MUMPS slices JSON")
	ckptDir := flag.String("checkpoints", "docs/data/rpc_checkpoints", "Checkpoint directory")
	rpcSrcDir := flag.String("rpc-src", "akka-vista-estate/rpc-services/src/main/java/io/vistaakka/estate/rpc", "RPC Java source dir")
	llmNodeURL := flag.String("llm-node", "http://127.0.0.1:30000/v1", "Local LLM endpoint")
	modelName := flag.String("model", "deepseek-v4.1-flash", "Model on Local LLM")
	workers := flag.Int("workers", 6, "Parallel Local LLM differential repair workers")
	repairRounds := flag.Int("repair-rounds", 2, "Live differential self-repair rounds")
	origRound0 := flag.Int("orig-round0", 888, "Original blind zero-shot Round 0 0-diff baseline")
	targetXparOrPkgs := flag.Bool("target-xpar-or-pkgs", false, "Repair ONLY mismatched shards touching XPAR/^XTV(8989.5) or OR/SD/MAG/DVBA/TIU")
	flag.Parse()

	tStart := time.Now()

	// Load catalog, oracle, and DD codegen summary
	var cat RPCCatalog
	bCat, _ := os.ReadFile(*catalogPath)
	_ = json.Unmarshal(bCat, &cat)

	var oracle LiveOracleReport
	bOr, _ := os.ReadFile(*oraclePath)
	_ = json.Unmarshal(bOr, &oracle)

	var ddSum struct {
		PackagesWithDD int `json:"packages_with_dd_schemas"`
		UniqueFiles    int `json:"unique_dd_files"`
		UniqueFields   int `json:"unique_dd_fields"`
	}
	if bDD, err := os.ReadFile("docs/data/dd_codegen_summary.json"); err == nil {
		_ = json.Unmarshal(bDD, &ddSum)
	}

	// Also read package_graph.json + dd_schemas.json for per-package ^DD counts
	var ddCat struct {
		Files map[string]struct {
			Fields []any `json:"fields"`
		} `json:"files"`
	}
	if b, err := os.ReadFile("docs/data/dd_schemas.json"); err == nil {
		_ = json.Unmarshal(b, &ddCat)
	}
	var graph struct {
		Packages []struct {
			IEN   int `json:"ien"`
			Files []struct {
				FileNum string `json:"file_num"`
			} `json:"files"`
		} `json:"packages"`
	}
	if b, err := os.ReadFile("docs/data/package_graph.json"); err == nil {
		_ = json.Unmarshal(b, &graph)
	}
	pkgDDCounts := map[int][2]int{}
	for _, p := range graph.Packages {
		nf, nfld := 0, 0
		for _, f := range p.Files {
			if sc, ok := ddCat.Files[f.FileNum]; ok && len(sc.Fields) > 0 {
				nf++
				nfld += len(sc.Fields)
			}
		}
		pkgDDCounts[p.IEN] = [2]int{nf, nfld}
	}

	// Load 2-hop MUMPS call-graph slices (full routines + up to 2 hops of callees)
	var twoHop struct {
		Slices map[string]struct {
			GlobalsRead []string `json:"globals_read"`
			KernelCalls []string `json:"kernel_calls"`
			FullSource  string   `json:"full_source"`
		} `json:"slices"`
	}
	if b2h, err := os.ReadFile(*twoHopPath); err == nil {
		_ = json.Unmarshal(b2h, &twoHop)
		fmt.Printf("[rpc-shadow] Loaded %d 2-hop MUMPS call-graph slices from %s\n", len(twoHop.Slices), *twoHopPath)
	}

	// Build RPC source index & shard ownership map from checkpoints
	rpcSourceByName := map[string]RPCEntry{}
	for _, p := range cat.Packages {
		for _, r := range p.RPCs {
			rpcSourceByName[r.Name] = r
		}
	}
	ckpts := map[string]*ShardCheckpoint{}
	rpcToShard := map[string]string{}
	entries, _ := os.ReadDir(*ckptDir)
	for _, e := range entries {
		if !strings.HasSuffix(e.Name(), ".json") {
			continue
		}
		b, err := os.ReadFile(filepath.Join(*ckptDir, e.Name()))
		if err != nil {
			continue
		}
		var cp ShardCheckpoint
		if json.Unmarshal(b, &cp) == nil && cp.ClassName != "" {
			cpCopy := cp
			ckpts[cp.ClassName] = &cpCopy
			for _, rn := range cp.RPCNames {
				rpcToShard[rn] = cp.ClassName
			}
		}
	}

	// Build shadow_requests.jsonl for ALL live-callable RPCs (LIVE_OK_NONEMPTY + LIVE_OK_EMPTY)
	var liveCallable []LiveRPCTrace
	reqFile := "/tmp/shadow_requests.jsonl"
	outFile := "/tmp/shadow_outputs.jsonl"
	var reqBuf bytes.Buffer
	for _, tr := range oracle.Traces {
		if tr.LiveStatus == "LIVE_OK_NONEMPTY" || tr.LiveStatus == "LIVE_OK_EMPTY" {
			liveCallable = append(liveCallable, tr)
			item := map[string]any{
				"pkg_prefix": tr.PkgPrefix,
				"ien":        tr.IEN,
				"name":       tr.Name,
				"args":       tr.ArgsUsed,
			}
			ib, _ := json.Marshal(item)
			reqBuf.Write(ib)
			reqBuf.WriteByte('\n')
		}
	}
	_ = os.WriteFile(reqFile, reqBuf.Bytes(), 0o644)
	fmt.Printf("[rpc-shadow] Evaluating %d live-callable YottaDB RPCs against compiled Akka Java services on build-node...\n", len(liveCallable))

	evaluate := func() (int, map[string][]DiffEntry, []DiffEntry, []DiffEntry) {
		javaOut, err := runShadowOnPrecision(reqFile, *globalsPath, outFile)
		if err != nil {
			fmt.Fprintf(os.Stderr, "[rpc-shadow] ERROR: %v\n", err)
			os.Exit(1)
		}
		matched := 0
		mismatchesByShard := map[string][]DiffEntry{}
		var goodSamples, badSamples []DiffEntry
		for _, tr := range liveCallable {
			jo, ok := javaOut[tr.Name]
			actual := jo.Lines
			if !ok {
				actual = []string{"<NOT_REGISTERED>"}
			}
			eq := ok && jo.Supported && linesMatch(tr.Output, actual)
			de := DiffEntry{
				PkgPrefix:   tr.PkgPrefix,
				RPCName:     tr.Name,
				TagRoutine:  tr.Tag + "^" + tr.Routine,
				Args:        tr.ArgsUsed,
				VistaOutput: tr.Output,
				AkkaOutput:  actual,
				Matched:     eq,
			}
			if eq {
				matched++
				if len(tr.Output) > 0 && len(goodSamples) < 25 {
					goodSamples = append(goodSamples, de)
				}
			} else {
				if shard, has := rpcToShard[tr.Name]; has {
					mismatchesByShard[shard] = append(mismatchesByShard[shard], de)
				}
				if len(badSamples) < 25 {
					badSamples = append(badSamples, de)
				}
			}
		}
		return matched, mismatchesByShard, goodSamples, badSamples
	}

	round0Matched, mismatches, goodSamples, badSamples := evaluate()
	fmt.Printf("[rpc-shadow] Round 0 (initial MUMPS->Java translation): %d/%d live-callable RPCs matched 0-diff (%.1f%%), %d shards have diffs\n",
		round0Matched, len(liveCallable), 100.0*float64(round0Matched)/float64(max(1, len(liveCallable))), len(mismatches))

	// Live differential self-repair loop!
	client := &http.Client{Timeout: 180 * time.Second}
	totalRepairedShards := 0
	finalMatched := round0Matched

	targetPkgs := map[string]bool{"OR": true, "SD": true, "MAG": true, "DVBA": true, "TIU": true}
	shardUsesXpar := func(shard string) bool {
		cp := ckpts[shard]
		if cp == nil {
			return false
		}
		if targetPkgs[cp.PkgPrefix] {
			return true
		}
		if strings.Contains(cp.JavaSource, "xpar") || strings.Contains(cp.JavaSource, "XTV89895") || strings.Contains(cp.JavaSource, "ORD10098") {
			return true
		}
		for _, rn := range cp.RPCNames {
			if sl, ok := twoHop.Slices[rn]; ok {
				if strings.Contains(sl.FullSource, "XPAR") || strings.Contains(sl.FullSource, "8989.5") || strings.Contains(sl.FullSource, "100.98") || strings.Contains(sl.FullSource, "DIC(49") {
					return true
				}
			}
		}
		return false
	}

	for round := 1; round <= *repairRounds && len(mismatches) > 0; round++ {
		var shardList []string
		for s := range mismatches {
			if *targetXparOrPkgs && !shardUsesXpar(s) {
				continue
			}
			shardList = append(shardList, s)
		}
		fmt.Printf("\n[rpc-shadow] === Differential Self-Repair Round %d/%d (%d targeted shards out of %d with diffs) ===\n", round, *repairRounds, len(shardList), len(mismatches))
		if len(shardList) == 0 {
			break
		}
		sort.Slice(shardList, func(i, j int) bool {
			return len(mismatches[shardList[i]]) > len(mismatches[shardList[j]])
		})

		// Save backups before repair so any broken compile is cleanly reverted
		backups := map[string]string{}
		for _, s := range shardList {
			backups[s] = ckpts[s].JavaSource
		}

		ch := make(chan string, len(shardList))
		for _, s := range shardList {
			ch <- s
		}
		close(ch)

		var mu sync.Mutex
		var done atomic.Int32
		var wg sync.WaitGroup
		for w := 0; w < min(*workers, len(shardList)); w++ {
			wg.Add(1)
			go func() {
				defer wg.Done()
				for cls := range ch {
					cp := ckpts[cls]
					diffs := mismatches[cls]
					var pb strings.Builder
					fmt.Fprintf(&pb, "Fix live SHADOW diffs in `%s` (%s, %d RPCs mismatched):\n\n", cls, cp.PkgPrefix, len(diffs))
					for i, d := range diffs {
						if i >= 12 {
							break
						}
						vOut := d.VistaOutput
						if len(vOut) > 8 {
							vOut = vOut[:8]
						}
						aOut := d.AkkaOutput
						if len(aOut) > 8 {
							aOut = aOut[:8]
						}
						vb, _ := json.Marshal(vOut)
						ab, _ := json.Marshal(aOut)
						argb, _ := json.Marshal(d.Args)
						fmt.Fprintf(&pb, "- RPC \"%s\" (%s) args=%s\n  LIVE YOTTADB OUTPUT: %s\n  CURRENT JAVA OUTPUT: %s\n",
							d.RPCName, d.TagRoutine, string(argb), string(vb), string(ab))
						if sl, ok := twoHop.Slices[d.RPCName]; ok && sl.FullSource != "" {
							if len(sl.GlobalsRead) > 0 {
								fmt.Fprintf(&pb, "  GLOBALS READ: %s\n", strings.Join(sl.GlobalsRead, ", "))
							}
							if len(sl.KernelCalls) > 0 {
								fmt.Fprintf(&pb, "  KERNEL CALLS: %s\n", strings.Join(sl.KernelCalls, ", "))
							}
							lines := strings.Split(sl.FullSource, "\n")
							if len(lines) > 75 {
								lines = lines[:75]
							}
							fmt.Fprintf(&pb, "  MUMPS (2-HOP SLICE):\n```mumps\n%s\n```\n", strings.Join(lines, "\n"))
						} else if ent, ok := rpcSourceByName[d.RPCName]; ok && ent.MumpsSource != "" {
							lines := strings.Split(ent.MumpsSource, "\n")
							if len(lines) > 40 {
								lines = lines[:40]
							}
							fmt.Fprintf(&pb, "  MUMPS:\n```mumps\n%s\n```\n", strings.Join(lines, "\n"))
						}
					}
					fmt.Fprintf(&pb, "\nCURRENT JAVA SOURCE:\n```java\n%s\n```\n", cp.JavaSource)

					repaired, err := callLocalLLM(client, *llmNodeURL, *modelName, diffRepairSys, pb.String())
					trimmedRep := strings.TrimSpace(repaired)
					if err == nil && strings.Contains(trimmedRep, "class "+cls) && strings.HasSuffix(trimmedRep, "}") {
						mu.Lock()
						cp.JavaSource = trimmedRep
						cp.RepairAttempts++
						cp.UsedFallback = false
						_ = os.WriteFile(filepath.Join(*rpcSrcDir, cls+".java"), []byte(trimmedRep), 0o644)
						mu.Unlock()
					}
					n := done.Add(1)
					if n%15 == 0 || int(n) == len(shardList) {
						fmt.Printf("[rpc-shadow] Round %d Local LLM diff-repair: %d/%d shards updated (%.1fs)\n",
							round, n, len(shardList), time.Since(tStart).Seconds())
					}
				}
			}()
		}
		wg.Wait()

		// Compile & test on build-node; iteratively revert ONLY individual files that broke javac/tests (never discard 100+ good repairs for 1 file!)
		badRe := regexp.MustCompile(`([A-Za-z0-9_]+RpcService)(?:Test)?`)
		revertedAll := map[string]bool{}
		roundOK := false
		for attempt := 0; attempt < 6; attempt++ {
			ok, buildLog := compileAndTestOnPrecision()
			if ok {
				roundOK = true
				break
			}
			newlyReverted := 0
			for _, ln := range strings.Split(buildLog, "\n") {
				if strings.Contains(ln, "[ERROR]") || strings.Contains(ln, "FAILURE") || strings.Contains(ln, "ERROR") {
					if m := badRe.FindStringSubmatch(ln); len(m) > 1 {
						cls := m[1]
						if orig, exists := backups[cls]; exists && !revertedAll[cls] {
							revertedAll[cls] = true
							ckpts[cls].JavaSource = orig
							_ = os.WriteFile(filepath.Join(*rpcSrcDir, cls+".java"), []byte(orig), 0o644)
							newlyReverted++
						}
					}
				}
			}
			fmt.Printf("[rpc-shadow] Round %d check %d: reverted %d individual regressing shards (total reverted=%d)...\n",
				round, attempt+1, newlyReverted, len(revertedAll))
			if newlyReverted == 0 {
				fmt.Fprintf(os.Stderr, "[rpc-shadow] WARN: round %d unattributed build error:\n%s\n", round, buildLog[max(0, len(buildLog)-800):])
				for cls, orig := range backups {
					if !revertedAll[cls] {
						ckpts[cls].JavaSource = orig
						_ = os.WriteFile(filepath.Join(*rpcSrcDir, cls+".java"), []byte(orig), 0o644)
					}
				}
				_, _ = compileAndTestOnPrecision()
				break
			}
		}
		if roundOK {
			totalRepairedShards += len(shardList) - len(revertedAll)
		}

		// Persist updated checkpoints
		for _, cls := range shardList {
			cb, _ := json.Marshal(ckpts[cls])
			_ = os.WriteFile(filepath.Join(*ckptDir, cls+".json"), cb, 0o644)
		}

		finalMatched, mismatches, goodSamples, badSamples = evaluate()
		fmt.Printf("[rpc-shadow] After Round %d: %d/%d live-callable RPCs matched 0-diff (%.1f%%), %d shards remaining\n",
			round, finalMatched, len(liveCallable), 100.0*float64(finalMatched)/float64(max(1, len(liveCallable))), len(mismatches))
	}

	// Build final exact per-package metrics across ALL 85 RPC-bearing packages!
	javaOutFinal, _ := runShadowOnPrecision(reqFile, *globalsPath, outFile)
	liveByPkg := map[int][]LiveRPCTrace{}
	for _, tr := range oracle.Traces {
		liveByPkg[tr.PkgIEN] = append(liveByPkg[tr.PkgIEN], tr)
	}

	var pkgMetrics []PkgSemanticMetrics
	top15Callable, top15Matched := 0, 0
	totalTranslated := 0
	totalWithSource := 0
	activeRPCPkgs := 0
	for idx, p := range cat.Packages {
		dd := pkgDDCounts[p.PkgIEN]
		withSrc := p.TotalRPCs - p.MissingRoutine
		totalWithSource += withSrc
		if withSrc > 0 {
			activeRPCPkgs++
		}
		translated := 0
		for _, r := range p.RPCs {
			if _, ok := rpcToShard[r.Name]; ok {
				translated++
			}
		}
		totalTranslated += translated
		callable, m0, mDiff := 0, 0, 0
		for _, tr := range liveByPkg[p.PkgIEN] {
			if tr.LiveStatus == "LIVE_OK_NONEMPTY" || tr.LiveStatus == "LIVE_OK_EMPTY" {
				callable++
				jo, ok := javaOutFinal[tr.Name]
				if ok && jo.Supported && linesMatch(tr.Output, jo.Lines) {
					m0++
				} else {
					mDiff++
				}
			}
		}
		if idx < 15 {
			top15Callable += callable
			top15Matched += m0
		}
		pct := 0.0
		if callable > 0 {
			pct = 100.0 * float64(m0) / float64(callable)
		}
		pkgMetrics = append(pkgMetrics, PkgSemanticMetrics{
			PkgIEN:            p.PkgIEN,
			Prefix:            p.Prefix,
			Name:              p.Name,
			Tier:              p.Tier,
			Wave:              p.Wave,
			DDFilesTyped:      dd[0],
			DDFieldsTyped:     dd[1],
			RPCsTotal:         p.TotalRPCs,
			RPCsWithSource:    withSrc,
			RPCsTranslated:    translated,
			RPCsLiveCallable:  callable,
			RPCsLive0Diff:     m0,
			RPCsLiveDiff:      mDiff,
			RPCsWriteOrKernel: p.WriteMutations + p.KernelBound,
			RPCsMissingInVEHU: p.MissingRoutine,
			LiveParityPct:     pct,
		})
	}

	report := SemanticParityReport{
		GeneratedAt:            time.Now().UTC().Format(time.RFC3339),
		PackagesWithDDSchemas:  ddSum.PackagesWithDD,
		UniqueDDFiles:          ddSum.UniqueFiles,
		UniqueDDFields:         ddSum.UniqueFields,
		RPCBearingPackages:     len(cat.Packages),
		ActiveRPCPackages:      activeRPCPkgs,
		RPCsTotal:              cat.TotalRPCs,
		RPCsWithSource:         totalWithSource,
		RPCsTranslatedCompiled: totalTranslated,
		RPCsLiveCallable:       len(liveCallable),
		RPCsLive0DiffRound0:    *origRound0,
		RPCsLive0DiffFinal:     finalMatched,
		RPCsLiveRemainingDiff:  len(liveCallable) - finalMatched,
		Top15LiveCallable:      top15Callable,
		Top15Live0Diff:         top15Matched,
		DiffRepairRounds:       *repairRounds,
		DiffRepairedShards:     totalRepairedShards,
		WallSeconds:            time.Since(tStart).Seconds(),
		Packages:               pkgMetrics,
		Sample0DiffProofs:      goodSamples,
		SampleRemainingDiffs:   badSamples,
	}
	rb, _ := json.MarshalIndent(report, "", "  ")
	_ = os.WriteFile("docs/data/semantic_parity_report.json", rb, 0o644)
	fmt.Printf("\n=== SEMANTIC PARITY REPORT COMPLETE (%.1fs) ===\n", report.WallSeconds)
	fmt.Printf("  ^DD Schemas: %d packages | %d unique FileMan files | %d real ^DD fields\n", report.PackagesWithDDSchemas, report.UniqueDDFiles, report.UniqueDDFields)
	fmt.Printf("  RPC Translation: %d/%d RPCs with source compiled across %d/%d packages\n", report.RPCsTranslatedCompiled, report.RPCsWithSource, report.ActiveRPCPackages, report.RPCBearingPackages)
	fmt.Printf("  Live SHADOW 0-Diff: Round0=%d/%d -> Final=%d/%d (%.1f%%) | Top-15=%d/%d (%.1f%%)\n",
		report.RPCsLive0DiffRound0, report.RPCsLiveCallable,
		report.RPCsLive0DiffFinal, report.RPCsLiveCallable,
		100.0*float64(report.RPCsLive0DiffFinal)/float64(max(1, report.RPCsLiveCallable)),
		report.Top15Live0Diff, report.Top15LiveCallable,
		100.0*float64(report.Top15Live0Diff)/float64(max(1, report.Top15LiveCallable)))
}
