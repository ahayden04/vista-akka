package main

import (
	"archive/zip"
	"bufio"
	"bytes"
	"compress/gzip"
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
}

type CandidateRPC struct {
	Trace          LiveRPCTrace
	GlobalsRead    []string
	RoutinesCalled []string
	Steps          int
}

type GraduatedRPCInfo struct {
	RPCName        string   `json:"rpc_name"`
	PkgPrefix      string   `json:"pkg_prefix"`
	ShardClass     string   `json:"shard_class"`
	TagRoutine     string   `json:"tag_routine"`
	GlobalsRead    []string `json:"globals_read"`
	RoutinesCalled []string `json:"routines_called"`
	TailStepsSaved int      `json:"tail_steps_saved"`
}

type ShardGradStat struct {
	ShardClass     string   `json:"shard_class"`
	PkgPrefix      string   `json:"pkg_prefix"`
	Candidates     int      `json:"candidates"`
	Graduated      int      `json:"graduated"`
	GraduatedRPCs  []string `json:"graduated_rpcs"`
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

func extractJavaBlock(raw string) string {
	if idx := strings.Index(raw, "```java"); idx >= 0 {
		sub := raw[idx+7:]
		if end := strings.Index(sub, "```"); end >= 0 {
			return strings.TrimSpace(sub[:end])
		}
		return strings.TrimSpace(sub)
	}
	if idx := strings.Index(raw, "```"); idx >= 0 {
		sub := raw[idx+3:]
		if nl := strings.Index(sub, "\n"); nl >= 0 {
			sub = sub[nl+1:]
		}
		if end := strings.Index(sub, "```"); end >= 0 {
			return strings.TrimSpace(sub[:end])
		}
		return strings.TrimSpace(sub)
	}
	if idx := strings.Index(raw, "package io.vistaakka"); idx >= 0 {
		return strings.TrimSpace(raw[idx:])
	}
	return strings.TrimSpace(raw)
}

func callLocalLLM(client *http.Client, baseURL, model, systemPrompt, userPrompt string, maxTokens int) (string, error) {
	payload := map[string]any{
		"model": model,
		"messages": []map[string]string{
			{"role": "system", "content": systemPrompt},
			{"role": "user", "content": userPrompt},
		},
		"temperature": 0.1,
		"max_tokens":  maxTokens,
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
		return "", fmt.Errorf("llm-node HTTP %d: %s", resp.StatusCode, string(body[:min(200, len(body))]))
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

func readRoutineFromZip(zr *zip.ReadCloser, name string) string {
	clean := strings.TrimPrefix(strings.TrimSpace(name), "^")
	cands := []string{clean + ".m", strings.ToUpper(clean) + ".m"}
	if strings.HasPrefix(clean, "%") {
		u := "_" + clean[1:]
		cands = append(cands, u+".m", strings.ToUpper(u)+".m")
	}
	for _, want := range cands {
		for _, f := range zr.File {
			if f.Name == want {
				rc, err := f.Open()
				if err != nil {
					return ""
				}
				b, _ := io.ReadAll(rc)
				rc.Close()
				return string(b)
			}
		}
	}
	return ""
}

func extractEntrySlice(src, tag string, maxLines int) string {
	if src == "" {
		return ""
	}
	lines := strings.Split(strings.ReplaceAll(src, "\r\n", "\n"), "\n")
	start := 0
	if tag != "" {
		for i, ln := range lines {
			if strings.HasPrefix(ln, tag+"(") || strings.HasPrefix(ln, tag+" ") || strings.HasPrefix(ln, tag+"\t") || strings.HasPrefix(ln, tag+";") || ln == tag {
				start = i
				break
			}
		}
	}
	end := min(len(lines), start+maxLines)
	return strings.Join(lines[start:end], "\n")
}

func loadGlobalSamples(treeTsvPath string, maxPerRoot int) map[string][]string {
	out := map[string][]string{}
	f, err := os.Open(treeTsvPath)
	if err != nil {
		return out
	}
	defer f.Close()
	var r io.Reader = f
	if strings.HasSuffix(strings.ToLower(treeTsvPath), ".gz") {
		gz, err := gzip.NewReader(f)
		if err != nil {
			return out
		}
		defer gz.Close()
		r = gz
	}
	sc := bufio.NewScanner(r)
	sc.Buffer(make([]byte, 1024*1024), 4*1024*1024)
	for sc.Scan() {
		cols := strings.SplitN(sc.Text(), "\t", 3)
		if len(cols) < 3 {
			continue
		}
		root := "^" + cols[0]
		if len(out[root]) >= maxPerRoot {
			continue
		}
		subs := strings.ReplaceAll(cols[1], "\x1f", ",")
		val := cols[2]
		if len(val) > 90 {
			val = val[:90] + "..."
		}
		out[root] = append(out[root], fmt.Sprintf("%s(%s) = %s", root, subs, val))
	}
	return out
}

func syncAndCompileOnPrecision() (bool, string) {
	syncCmd := exec.Command("rsync", "-az",
		"akka-vista-estate/common/src/main/java/",
		"build-node:~/vista-akka/akka-vista-estate/common/src/main/java/")
	if out, err := syncCmd.CombinedOutput(); err != nil {
		return false, "rsync common: " + err.Error() + "\n" + string(out)
	}
	syncCmd2 := exec.Command("rsync", "-az", "--delete",
		"akka-vista-estate/rpc-services/src/main/java/io/vistaakka/estate/rpc/",
		"build-node:~/vista-akka/akka-vista-estate/rpc-services/src/main/java/io/vistaakka/estate/rpc/")
	if out, err := syncCmd2.CombinedOutput(); err != nil {
		return false, "rsync rpc-services: " + err.Error() + "\n" + string(out)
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

func runTier1OnlyOnPrecision(reqFile, outFile string) (map[string]RunnerOut, error) {
	if out, err := exec.Command("scp", "-q", reqFile, "build-node:/tmp/grad_requests.jsonl").CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp req: %v %s", err, string(out))
	}
	script := `set -euo pipefail
cd ~/vista-akka/akka-vista-estate
export JAVA_HOME=~/tools/jdk21
export PATH=~/tools/jdk21/bin:~/tools/maven/bin:$PATH
JC=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-core/*/jackson-core-*.jar | grep -v sources | sort -V | tail -n 1)
JD=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-databind/*/jackson-databind-*.jar | grep -v sources | sort -V | tail -n 1)
JA=$(ls ~/.m2/repository/com/fasterxml/jackson/core/jackson-annotations/*/jackson-annotations-*.jar | grep -v sources | sort -V | tail -n 1)
java -Xmx6g -cp "common/target/classes:rpc-services/target/classes:$JC:$JD:$JA" \
  io.vistaakka.estate.rpc.ShadowCliRunner \
  $HOME/vista-akka/docs/data/va_east_globals_full.tsv /tmp/grad_requests.jsonl /tmp/grad_outputs.jsonl \
  --data-dir=$HOME/vista-akka/docs/data --tier1-only
`
	cmd := exec.Command("ssh", "-o", "BatchMode=yes", "build-node", "bash -s")
	cmd.Stdin = strings.NewReader(script)
	out, err := cmd.CombinedOutput()
	if err != nil {
		return nil, fmt.Errorf("precision tier1-only: %v\n%s", err, string(out))
	}
	fmt.Printf("[rpc-graduate] build-node: %s\n", strings.TrimSpace(string(out)))
	if out2, err := exec.Command("scp", "-q", "build-node:/tmp/grad_outputs.jsonl", outFile).CombinedOutput(); err != nil {
		return nil, fmt.Errorf("scp out: %v %s", err, string(out2))
	}
	f, err := os.Open(outFile)
	if err != nil {
		return nil, err
	}
	defer f.Close()
	res := map[string]RunnerOut{}
	sc := bufio.NewScanner(f)
	sc.Buffer(make([]byte, 2*1024*1024), 8*1024*1024)
	for sc.Scan() {
		var item RunnerOut
		if json.Unmarshal(sc.Bytes(), &item) == nil {
			res[item.Name] = item
		}
	}
	return res, nil
}

const gradSystemPrompt = `You are a Principal Java 21 / Akka SDK & VA VistA MUMPS Systems Architect graduating Tier-2 MUMPS Tail Shim RPCs into clean, pure, idiomatic Tier-1 Java 21 Akka VistaRpcService implementations.

STRICT RULES (NON-NEGOTIABLE):
1. Return ONLY one complete, compilable Java 21 source file in a single ` + "```java" + ` block, keeping the EXACT package, class name, packagePrefix(), packageIen(), and supportedRpcs() set intact.
2. DO NOT MODIFY OR BREAK any already-working Tier-1 RPCs in the class! Only rewrite the specific GRADUATION CANDIDATE RPC methods listed in the prompt.
3. NEVER hardcode live oracle output strings, patient names, IEN lists, or canned responses! Every graduated RPC MUST dynamically read real FileMan data from VistaGlobalStore / VistaKernelLib so it generalizes identically to unseen patients (DFN=103, 104, 999999) and arguments.
4. NEVER import or call io.vistaakka.estate.mumps.* (NO MumpsInterpreter, NO AkkaMumpsTailRuntime). Tier-1 code MUST be 100% pure compiled Java 21.
5. Available pure-Java Akka data & Kernel APIs:
   - Multi-subscript Akka-projected FileMan tree on VistaGlobalStore store (EXACT MUMPS global structure, 927k+ nodes loaded!):
     * store.treeGet(String globalNoCaret, String... subs) -> e.g. store.treeGet("VA", "200", "1", "0"), store.treeGet("ORD", "101.43", "12", "0"), store.treeGet("XTV", "8989.5", ien, "1")
     * store.treeData(String globalNoCaret, String... subs) -> exact MUMPS $D (0, 1, 10, 11)
     * store.treeOrder(String globalNoCaret, int dir, String... subs) -> exact MUMPS $O where the LAST element of subs is the current subscript (pass "" to start, dir=1 forward or -1 reverse); e.g.:
       String name = "";
       while (!(name = store.treeOrder("ORD", 1, "101.43", "S.DIET", name)).isEmpty()) { ... }
     * store.treePiece(String globalNoCaret, int piece1Based, String... subs) -> $P($G(^G(subs)), "^", piece)
     * store.treePieceDelim(String globalNoCaret, String delim, int piece1Based, String... subs)
   - Flat VistaGlobalStore helpers: store.get(gKey, ien, node), store.piece(gKey, ien, node, p), VistaGlobalStore.pieceOf(str, delim, p), store.exists(gKey, ien), store.orderIens(gKey).
   - VistaKernelLib k = new VistaKernelLib(store):
     * k.xparGet(entity, paramName, inst) — full USR->LOC->SRV->DIV->SYS->PKG precedence (supports USR.` + "`1" + `, ALL, SYS, PKG, DIV, etc.)
     * k.xparGetListWinningEntity(entity, paramName) — exact GETLST^XPAR (stops at first matching entity level; returns List<"inst^val">)
     * k.xparGetList(entity, paramName), k.xparGetWP(entity, paramName, inst)
     * k.diqGet1(fileNum, ien, fieldNum, flags), k.vadptDem(dfn), k.vadptAdd(dfn), k.vadptElig(dfn), k.vadptIn5(dfn), k.dicFind(fileNum, prefix, limit)
     * VistaKernelLib.fmte(fm, flags), VistaKernelLib.fmAdd(fm, days), VistaKernelLib.fmDiff(d1, d2), VistaKernelLib.nowFm(), VistaKernelLib.dtFm(), VistaKernelLib.up(s), VistaKernelLib.low(s), VistaKernelLib.trim(s)
   - VistaRpc.RpcResponse: single(rpc, val), array(rpc, lines), empty(rpc), unsupported(rpc, reason).
   - Request context: req.arg(0), req.arg(1), req.duz() (default "1"), req.duz2() (default "500").
6. Use ONLY java.util.*, java.time.*, io.vistaakka.estate.common.{VistaGlobalStore, VistaKernelLib, VistaRpc, VistaRpcService}. Ensure ZERO compilation errors and ZERO null-pointer/runtime exceptions.`

func main() {
	oraclePath := flag.String("oracle", "docs/data/rpc_live_oracle.json", "Path to rpc_live_oracle.json")
	tailOutPath := flag.String("tail-out", "/tmp/tail_hyb_outputs.jsonl", "Path to latest 2-tier hybrid runner outputs JSONL")
	certPath := flag.String("cert", "docs/data/tier1_certified_rpcs.txt", "Path to tier1_certified_rpcs.txt")
	zipPath := flag.String("routines-zip", "docs/data/vehu_tail_routines.zip", "Path to vehu_tail_routines.zip")
	treeTsvPath := flag.String("tree-tsv", "docs/data/va_east_global_tree.tsv.gz", "Path to va_east_global_tree.tsv.gz")
	rpcSrcDir := flag.String("rpc-src", "akka-vista-estate/rpc-services/src/main/java/io/vistaakka/estate/rpc", "Path to Java RPC shard sources")
	reportPath := flag.String("report", "docs/data/graduation_report.json", "Output graduation_report.json")
	llmNodeURL := flag.String("llm-node", "http://127.0.0.1:30000/v1", "Local LLM OpenAI-compatible base URL")
	modelName := flag.String("model", "deepseek-v4.1-flash", "Model on Local LLM")
	workers := flag.Int("workers", 6, "Parallel Local LLM workers")
	maxTokens := flag.Int("max-tokens", 16384, "Max tokens per Local LLM completion")
	maxShards := flag.Int("max-shards", 48, "Maximum top candidate shards to graduate in this wave")
	maxStepsFilter := flag.Int("max-steps", 15000, "Prefer Tier-2 0-diff RPCs with <= maxSteps dynamic steps")
	flag.Parse()

	tStart := time.Now()

	// 1. Load live oracle
	bOr, err := os.ReadFile(*oraclePath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read oracle: %v\n", err)
		os.Exit(1)
	}
	var oracle struct {
		Traces []LiveRPCTrace `json:"traces"`
	}
	_ = json.Unmarshal(bOr, &oracle)
	oracleByName := map[string]LiveRPCTrace{}
	var liveCallable []LiveRPCTrace
	for _, tr := range oracle.Traces {
		if tr.LiveStatus == "LIVE_OK_NONEMPTY" || tr.LiveStatus == "LIVE_OK_EMPTY" {
			oracleByName[tr.Name] = tr
			liveCallable = append(liveCallable, tr)
		}
	}

	// 2. Load current Tier-1 certified RPCs
	certSet := map[string]bool{}
	if cb, err := os.ReadFile(*certPath); err == nil {
		for _, ln := range strings.Split(string(cb), "\n") {
			t := strings.TrimSpace(ln)
			if t != "" {
				certSet[t] = true
			}
		}
	}
	tier1Before := len(certSet)

	// 3. Map every RPC name -> owning Java shard class by scanning *RpcService.java
	rpcToShard := map[string]string{}
	shardFiles, _ := filepath.Glob(filepath.Join(*rpcSrcDir, "*RpcService.java"))
	strRe := regexp.MustCompile(`"([^"]+)"`)
	for _, fp := range shardFiles {
		cls := strings.TrimSuffix(filepath.Base(fp), ".java")
		b, err := os.ReadFile(fp)
		if err != nil {
			continue
		}
		src := string(b)
		idx := strings.Index(src, "supportedRpcs()")
		if idx < 0 {
			continue
		}
		sub := src[idx:]
		if end := strings.Index(sub, "}"); end > 0 {
			sub = sub[:end]
		}
		for _, m := range strRe.FindAllStringSubmatch(sub, -1) {
			if len(m) > 1 {
				rpcToShard[m[1]] = cls
			}
		}
	}

	// 4. Read dynamic ExecutionTrace from latest 2-tier hybrid sweep to collect ALL Tier-2 0-diff candidates
	fTail, err := os.Open(*tailOutPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "open tail outputs %s: %v\n", *tailOutPath, err)
		os.Exit(1)
	}
	defer fTail.Close()
	sc := bufio.NewScanner(fTail)
	sc.Buffer(make([]byte, 2*1024*1024), 8*1024*1024)

	tier2ZeroBefore := 0
	candsByShard := map[string][]CandidateRPC{}
	candByName := map[string]CandidateRPC{}
	for sc.Scan() {
		var o RunnerOut
		if json.Unmarshal(sc.Bytes(), &o) != nil {
			continue
		}
		tr, ok := oracleByName[o.Name]
		if !ok {
			continue
		}
		if o.ExecutionTier != "AKKA_TAIL_SHIM" {
			continue
		}
		if !sameLines(tr.Output, o.Lines) {
			continue
		}
		tier2ZeroBefore++
		if o.Steps > *maxStepsFilter {
			continue
		}
		shard := rpcToShard[o.Name]
		if shard == "" {
			continue
		}
		cand := CandidateRPC{
			Trace:          tr,
			GlobalsRead:    o.GlobalsRead,
			RoutinesCalled: o.RoutinesCalled,
			Steps:          o.Steps,
		}
		candsByShard[shard] = append(candsByShard[shard], cand)
		candByName[o.Name] = cand
	}

	type shardRank struct {
		cls   string
		cands []CandidateRPC
	}
	var ranked []shardRank
	for cls, cs := range candsByShard {
		sort.Slice(cs, func(i, j int) bool { return cs[i].Steps < cs[j].Steps })
		ranked = append(ranked, shardRank{cls: cls, cands: cs})
	}
	sort.Slice(ranked, func(i, j int) bool {
		if len(ranked[i].cands) != len(ranked[j].cands) {
			return len(ranked[i].cands) > len(ranked[j].cands)
		}
		return ranked[i].cls < ranked[j].cls
	})
	if len(ranked) > *maxShards {
		ranked = ranked[:*maxShards]
	}
	totalCandRPCs := 0
	for _, r := range ranked {
		totalCandRPCs += len(r.cands)
	}
	fmt.Printf("[rpc-graduate] Baseline: Tier-1=%d/2470 (%.1f%%), Tier-2 0-diff=%d, Combined=%d/2470 (%.1f%%)\n",
		tier1Before, 100.0*float64(tier1Before)/float64(len(liveCallable)),
		tier2ZeroBefore, tier1Before+tier2ZeroBefore,
		100.0*float64(tier1Before+tier2ZeroBefore)/float64(len(liveCallable)))
	fmt.Printf("[rpc-graduate] Selected top %d shards covering %d dynamic-traced Tier-2 0-diff RPCs for llm-node graduation (workers=%d, max_tokens=%d)\n",
		len(ranked), totalCandRPCs, *workers, *maxTokens)

	// 5. Open routine zip + load sample global paths
	zr, err := zip.OpenReader(*zipPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "open zip: %v\n", err)
		os.Exit(1)
	}
	defer zr.Close()
	globalSamples := loadGlobalSamples(*treeTsvPath, 4)

	// 6. Backup target shards & run parallel trace-guided llm-node graduation
	backups := map[string]string{}
	shardPkg := map[string]string{}
	for _, r := range ranked {
		fp := filepath.Join(*rpcSrcDir, r.cls+".java")
		b, err := os.ReadFile(fp)
		if err != nil {
			continue
		}
		backups[r.cls] = string(b)
		if len(r.cands) > 0 {
			shardPkg[r.cls] = r.cands[0].Trace.PkgPrefix
		}
	}

	client := &http.Client{Timeout: 240 * time.Second}
	jobs := make(chan shardRank, len(ranked))
	for _, r := range ranked {
		jobs <- r
	}
	close(jobs)

	var doneCount atomic.Int32
	var updatedCount atomic.Int32
	var mu sync.Mutex
	var wg sync.WaitGroup
	for w := 0; w < *workers; w++ {
		wg.Add(1)
		go func() {
			defer wg.Done()
			for r := range jobs {
				origSrc := backups[r.cls]
				if origSrc == "" {
					continue
				}
				var pb strings.Builder
				fmt.Fprintf(&pb, "Graduate %d Tier-2 0-diff RPCs inside `%s` into pure, idiomatic Tier-1 Java 21 Akka code.\n", len(r.cands), r.cls)
				fmt.Fprintf(&pb, "Keep ALL other already-working RPCs in `%s` untouched!\n\n", r.cls)

				seenRtns := map[string]bool{}
				seenGlobals := map[string]bool{}
				maxPerShard := min(len(r.cands), 10)
				for i := 0; i < maxPerShard; i++ {
					c := r.cands[i]
					tr := c.Trace
					argb, _ := json.Marshal(tr.ArgsUsed)
					sampleOut := tr.Output
					if len(sampleOut) > 5 {
						sampleOut = sampleOut[:5]
					}
					outb, _ := json.Marshal(sampleOut)
					fmt.Fprintf(&pb, "### CANDIDATE %d: RPC \"%s\" (%s^%s, returnType=%s, dynamicSteps=%d)\n",
						i+1, tr.Name, tr.Tag, tr.Routine, tr.ReturnType, c.Steps)
					fmt.Fprintf(&pb, "- Sample call args=%s -> reference shape (%d lines): %s\n", string(argb), len(tr.Output), string(outb))
					fmt.Fprintf(&pb, "- Dynamic routines_called: %v\n", c.RoutinesCalled)
					fmt.Fprintf(&pb, "- Dynamic globals_read: %v\n", c.GlobalsRead)

					// Include exact MUMPS source of entrypoint routine + dynamically called helper routines
					entrySrc := readRoutineFromZip(zr, tr.Routine)
					if entrySrc != "" {
						fmt.Fprintf(&pb, "- Entrypoint `%s^%s` MUMPS:\n```mumps\n%s\n```\n", tr.Tag, tr.Routine, extractEntrySlice(entrySrc, tr.Tag, 70))
						seenRtns[tr.Routine] = true
					}
					helpersAdded := 0
					for _, hr := range c.RoutinesCalled {
						if seenRtns[hr] || helpersAdded >= 2 {
							continue
						}
						if hr == "XLFDT" || hr == "XLFSTR" || hr == "XPAR" || hr == "DIQ" || hr == "DIC" || hr == "VADPT" || hr == "DIEFU" || hr == "DICRW" || hr == "DII" || hr == "%DTC" {
							continue
						}
						hsrc := readRoutineFromZip(zr, hr)
						if hsrc != "" {
							fmt.Fprintf(&pb, "- Helper `%s.m` (dynamically called):\n```mumps\n%s\n```\n", hr, extractEntrySlice(hsrc, "", 45))
							seenRtns[hr] = true
							helpersAdded++
						}
					}
					for _, g := range c.GlobalsRead {
						if g != "^TMP" && g != "^UTILITY" && g != "^XTMP" {
							seenGlobals[g] = true
						}
					}
				}
				if len(seenGlobals) > 0 {
					fmt.Fprintf(&pb, "\n### LIVE FILEMAN GLOBAL TREE NODE FORMAT EXAMPLES (use store.treeGet/treeOrder/treeData!):\n")
					for g := range seenGlobals {
						for _, ex := range globalSamples[g] {
							fmt.Fprintf(&pb, "  %s\n", ex)
						}
					}
				}
				fmt.Fprintf(&pb, "\n### CURRENT JAVA SHARD (`%s.java`):\n```java\n%s\n```\n", r.cls, origSrc)

				gen, err := callLocalLLM(client, *llmNodeURL, *modelName, gradSystemPrompt, pb.String(), *maxTokens)
				if err == nil && strings.Contains(gen, "class "+r.cls) && strings.HasSuffix(strings.TrimSpace(gen), "}") &&
					!strings.Contains(gen, "io.vistaakka.estate.mumps") {
					mu.Lock()
					_ = os.WriteFile(filepath.Join(*rpcSrcDir, r.cls+".java"), []byte(gen+"\n"), 0o644)
					mu.Unlock()
					updatedCount.Add(1)
				}
				n := doneCount.Add(1)
				if n%6 == 0 || int(n) == len(ranked) {
					fmt.Printf("[rpc-graduate] Local LLM trace-guided rewrites: %d/%d shards (%d accepted) in %.1fs\n",
						n, len(ranked), updatedCount.Load(), time.Since(tStart).Seconds())
				}
			}
		}()
	}
	wg.Wait()

	// 7. Compile & JUnit 5 test on parallel build node; revert only broken shards
	badRe := regexp.MustCompile(`([A-Za-z0-9_]+RpcService)(?:Test)?`)
	revertedCompile := map[string]bool{}
	for attempt := 0; attempt < 8; attempt++ {
		ok, buildLog := syncAndCompileOnPrecision()
		if ok {
			fmt.Printf("[rpc-graduate] Maven compile + JUnit 5 test GREEN on build-node (reverted %d broken shards)\n", len(revertedCompile))
			break
		}
		newlyReverted := 0
		for _, ln := range strings.Split(buildLog, "\n") {
			if strings.Contains(ln, "[ERROR]") || strings.Contains(ln, "FAILURE") || strings.Contains(ln, "error:") {
				if m := badRe.FindStringSubmatch(ln); len(m) > 1 {
					cls := m[1]
					if orig, exists := backups[cls]; exists && !revertedCompile[cls] {
						revertedCompile[cls] = true
						_ = os.WriteFile(filepath.Join(*rpcSrcDir, cls+".java"), []byte(orig), 0o644)
						newlyReverted++
					}
				}
			}
		}
		fmt.Printf("[rpc-graduate] Compile attempt %d failed; reverted %d shard(s)\n", attempt+1, newlyReverted)
		if newlyReverted == 0 {
			// Fallback: revert all modified shards that weren't verified
			fmt.Fprintf(os.Stderr, "Unattributed build error:\n%s\n", buildLog[max(0, len(buildLog)-1200):])
			os.Exit(1)
		}
	}

	// 8. Run pure Tier-1 (--tier1-only) sweep on build-node to verify exact graduations & ZERO regressions!
	var reqBuf bytes.Buffer
	for _, tr := range liveCallable {
		b, _ := json.Marshal(map[string]any{
			"pkg_prefix": tr.PkgPrefix,
			"ien":        tr.IEN,
			"name":       tr.Name,
			"args":       tr.ArgsUsed,
		})
		reqBuf.Write(b)
		reqBuf.WriteByte('\n')
	}
	_ = os.WriteFile("/tmp/grad_requests.jsonl", reqBuf.Bytes(), 0o644)

	t1Outs, err := runTier1OnlyOnPrecision("/tmp/grad_requests.jsonl", "/tmp/grad_t1_outputs.jsonl")
	if err != nil {
		fmt.Fprintf(os.Stderr, "%v\n", err)
		os.Exit(1)
	}

	// Enforce ZERO regression on any previously certified Tier-1 RPC per shard!
	revertedReg := map[string]bool{}
	for _, r := range ranked {
		if revertedCompile[r.cls] {
			continue
		}
		regressed := 0
		gained := 0
		for _, tr := range liveCallable {
			if rpcToShard[tr.Name] != r.cls {
				continue
			}
			o, ok := t1Outs[tr.Name]
			nowMatch := ok && o.Supported && sameLines(tr.Output, o.Lines)
			wasCert := certSet[tr.Name]
			if wasCert && !nowMatch {
				regressed++
			} else if !wasCert && nowMatch {
				gained++
			}
		}
		if regressed > 0 || gained == 0 {
			revertedReg[r.cls] = true
			_ = os.WriteFile(filepath.Join(*rpcSrcDir, r.cls+".java"), []byte(backups[r.cls]), 0o644)
			if regressed > 0 {
				fmt.Printf("[rpc-graduate] Reverted %s (strict zero-regression guard: %d regressed, %d gained)\n", r.cls, regressed, gained)
			}
		}
	}

	if len(revertedReg) > 0 {
		ok, buildLog := syncAndCompileOnPrecision()
		if !ok {
			fmt.Fprintf(os.Stderr, "post-revert compile failed:\n%s\n", buildLog)
			os.Exit(1)
		}
		t1Outs, err = runTier1OnlyOnPrecision("/tmp/grad_requests.jsonl", "/tmp/grad_t1_outputs.jsonl")
		if err != nil {
			fmt.Fprintf(os.Stderr, "%v\n", err)
			os.Exit(1)
		}
	}

	// 9. Compute exact newly graduated RPCs & update tier1_certified_rpcs.txt!
	newCertList := make([]string, 0, len(liveCallable))
	var graduated []GraduatedRPCInfo
	gradByShard := map[string][]string{}
	for _, tr := range liveCallable {
		o, ok := t1Outs[tr.Name]
		nowMatch := ok && o.Supported && sameLines(tr.Output, o.Lines)
		if nowMatch {
			newCertList = append(newCertList, tr.Name)
			if !certSet[tr.Name] {
				cls := rpcToShard[tr.Name]
				gradByShard[cls] = append(gradByShard[cls], tr.Name)
				cand := candByName[tr.Name]
				graduated = append(graduated, GraduatedRPCInfo{
					RPCName:        tr.Name,
					PkgPrefix:      tr.PkgPrefix,
					ShardClass:     cls,
					TagRoutine:     tr.Tag + "^" + tr.Routine,
					GlobalsRead:    cand.GlobalsRead,
					RoutinesCalled: cand.RoutinesCalled,
					TailStepsSaved: cand.Steps,
				})
			}
		}
	}
	sort.Strings(newCertList)
	_ = os.WriteFile(*certPath, []byte(strings.Join(newCertList, "\n")+"\n"), 0o644)
	_ = exec.Command("rsync", "-az", *certPath, "build-node:~/vista-akka/docs/data/tier1_certified_rpcs.txt").Run()

	var shardStats []ShardGradStat
	for _, r := range ranked {
		if gs := gradByShard[r.cls]; len(gs) > 0 {
			sort.Strings(gs)
			shardStats = append(shardStats, ShardGradStat{
				ShardClass:    r.cls,
				PkgPrefix:     shardPkg[r.cls],
				Candidates:    len(r.cands),
				Graduated:     len(gs),
				GraduatedRPCs: gs,
			})
		}
	}
	sort.Slice(shardStats, func(i, j int) bool { return shardStats[i].Graduated > shardStats[j].Graduated })

	tier1After := len(newCertList)
	tier2After := max(0, (tier1Before+tier2ZeroBefore)-tier1After)
	totalLive := len(liveCallable)

	// Preserve cumulative graduation history if a prior wave report exists
	var prevWaves []map[string]any
	cumulativeBefore := tier1Before
	cumulativeGrad := len(graduated)
	cumulativeShards := len(shardStats)
	if oldBytes, err := os.ReadFile(*reportPath); err == nil {
		var oldRep map[string]any
		if json.Unmarshal(oldBytes, &oldRep) == nil {
			if ws, ok := oldRep["waves"].([]any); ok {
				for _, w := range ws {
					if wm, ok := w.(map[string]any); ok {
						prevWaves = append(prevWaves, wm)
					}
				}
			} else if bef, ok := oldRep["before"].(map[string]any); ok {
				if aft, ok := oldRep["after"].(map[string]any); ok {
					prevWaves = append(prevWaves, map[string]any{
						"wave":                      1,
						"generated_at":              oldRep["generated_at"],
						"shards_attempted":          oldRep["shards_attempted"],
						"shards_graduated":          oldRep["shards_graduated"],
						"rpcs_graduated_tier2_to_1": oldRep["rpcs_graduated_tier2_to_1"],
						"tier1_before":              bef["tier1_idiomatic_0diff"],
						"tier1_after":               aft["tier1_idiomatic_0diff"],
						"combined_after":            aft["combined_0diff"],
					})
				}
			}
			if len(prevWaves) > 0 {
				if v, ok := prevWaves[0]["tier1_before"].(float64); ok && int(v) > 0 {
					cumulativeBefore = int(v)
				}
				cumulativeGrad = max(0, tier1After-cumulativeBefore)
				if prevShards, ok := oldRep["cumulative_shards_graduated"].(float64); ok {
					cumulativeShards = int(prevShards) + len(shardStats)
				} else if ps, ok := oldRep["shards_graduated"].(float64); ok {
					cumulativeShards = int(ps) + len(shardStats)
				}
			}
		}
	}
	thisWaveNum := len(prevWaves) + 1
	prevWaves = append(prevWaves, map[string]any{
		"wave":                      thisWaveNum,
		"generated_at":              time.Now().UTC().Format(time.RFC3339),
		"shards_attempted":          len(ranked),
		"shards_graduated":          len(shardStats),
		"rpcs_graduated_tier2_to_1": len(graduated),
		"tier1_before":              tier1Before,
		"tier1_after":               tier1After,
		"combined_after":            tier1After + tier2After,
	})

	report := map[string]any{
		"generated_at":                time.Now().UTC().Format(time.RFC3339),
		"wall_seconds":                time.Since(tStart).Seconds(),
		"model":                       *modelName,
		"wave":                        thisWaveNum,
		"shards_attempted":            len(ranked),
		"shards_graduated":            len(shardStats),
		"candidate_rpcs_traced":       totalCandRPCs,
		"rpcs_graduated_tier2_to_1":   len(graduated),
		"cumulative_tier1_before":     cumulativeBefore,
		"cumulative_graduated_rpcs":   cumulativeGrad,
		"cumulative_shards_graduated": cumulativeShards,
		"total_live_callable":         totalLive,
		"waves":                       prevWaves,
		"before": map[string]any{
			"tier1_idiomatic_0diff": tier1Before,
			"tier1_pct":             100.0 * float64(tier1Before) / float64(totalLive),
			"tier2_tail_shim_0diff": tier2ZeroBefore,
			"tier2_pct":             100.0 * float64(tier2ZeroBefore) / float64(totalLive),
			"combined_0diff":        tier1Before + tier2ZeroBefore,
			"combined_pct":          100.0 * float64(tier1Before+tier2ZeroBefore) / float64(totalLive),
		},
		"after": map[string]any{
			"tier1_idiomatic_0diff": tier1After,
			"tier1_pct":             100.0 * float64(tier1After) / float64(totalLive),
			"tier2_tail_shim_0diff": tier2After,
			"tier2_pct":             100.0 * float64(tier2After) / float64(totalLive),
			"combined_0diff":        tier1After + tier2After,
			"combined_pct":          100.0 * float64(tier1After+tier2After) / float64(totalLive),
		},
		"shard_graduations": shardStats,
		"graduated_rpcs":    graduated,
	}
	rb, _ := json.MarshalIndent(report, "", "  ")
	_ = os.WriteFile(*reportPath, rb, 0o644)

	fmt.Printf("\n=== AUTOMATED TRACE-GUIDED SELF-SHRINKING GRADUATION COMPLETE (%.1fs) ===\n", time.Since(tStart).Seconds())
	fmt.Printf("  Graduated Tier 2 -> Tier 1: +%d RPCs across %d shards (ZERO regressions!)\n", len(graduated), len(shardStats))
	fmt.Printf("  BEFORE: Tier 1 = %d/%d (%.1f%%) | Tier 2 = +%d (+%.1f%%) | Combined = %d/%d (%.1f%%)\n",
		tier1Before, totalLive, 100.0*float64(tier1Before)/float64(totalLive),
		tier2ZeroBefore, 100.0*float64(tier2ZeroBefore)/float64(totalLive),
		tier1Before+tier2ZeroBefore, totalLive, 100.0*float64(tier1Before+tier2ZeroBefore)/float64(totalLive))
	fmt.Printf("  AFTER:  Tier 1 = %d/%d (%.1f%%) | Tier 2 = +%d (+%.1f%%) | Combined = %d/%d (%.1f%%)\n",
		tier1After, totalLive, 100.0*float64(tier1After)/float64(totalLive),
		tier2After, 100.0*float64(tier2After)/float64(totalLive),
		tier1After+tier2After, totalLive, 100.0*float64(tier1After+tier2After)/float64(totalLive))
	fmt.Printf("  Report written: %s\n", *reportPath)
}
