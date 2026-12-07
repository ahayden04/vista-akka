package main

import (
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

type RPCParam struct {
	Name     string `json:"name"`
	Type     string `json:"type"`
	Required bool   `json:"required"`
	Seq      int    `json:"seq"`
}

type RPCEntry struct {
	IEN          string     `json:"ien"`
	Name         string     `json:"name"`
	Tag          string     `json:"tag"`
	Routine      string     `json:"routine"`
	ReturnType   string     `json:"return_type"`
	Availability string     `json:"availability"`
	Params       []RPCParam `json:"params,omitempty"`
	Desc         string     `json:"desc,omitempty"`
	Class        string     `json:"class"`
	RoutineFound bool       `json:"routine_found"`
	SourceLines  int        `json:"source_lines"`
	MumpsSource  string     `json:"mumps_source,omitempty"`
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
	IEN        string   `json:"ien"`
	Name       string   `json:"name"`
	ArgsUsed   []string `json:"args_used"`
	LiveStatus string   `json:"live_status"`
	Output     []string `json:"output,omitempty"`
}

type LiveOracleReport struct {
	Traces []LiveRPCTrace `json:"traces"`
}

type ShardJob struct {
	ClassName  string     `json:"class_name"`
	PkgPrefix  string     `json:"pkg_prefix"`
	PkgName    string     `json:"pkg_name"`
	PkgIEN     int        `json:"pkg_ien"`
	ShardIndex int        `json:"shard_index"`
	RPCs       []RPCEntry `json:"rpcs"`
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

func javaPrefixIdent(prefix string, ien int) string {
	var b strings.Builder
	for _, r := range strings.ToUpper(prefix) {
		if (r >= 'A' && r <= 'Z') || (r >= '0' && r <= '9') {
			b.WriteRune(r)
		}
	}
	s := b.String()
	if s == "" || (s[0] >= '0' && s[0] <= '9') {
		s = "Pkg" + s
	}
	return fmt.Sprintf("%s%d", s, ien)
}

func escJava(s string) string {
	var b strings.Builder
	for _, r := range s {
		switch r {
		case '\\':
			b.WriteString("\\\\")
		case '"':
			b.WriteString("\\\"")
		case '\n', '\r', '\t':
			b.WriteByte(' ')
		default:
			if r >= 32 && r < 127 {
				b.WriteRune(r)
			}
		}
	}
	return b.String()
}

func trimSource(src string, maxLines int) string {
	lines := strings.Split(src, "\n")
	if len(lines) <= maxLines {
		return src
	}
	return strings.Join(lines[:maxLines], "\n") + "\n; ... (truncated)"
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
		"max_tokens":  16384,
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
		return "", fmt.Errorf("llm-node HTTP %d: %s", resp.StatusCode, string(body[:min(240, len(body))]))
	}
	var parsed struct {
		Choices []struct {
			Message struct {
				Content string `json:"content"`
			} `json:"message"`
		} `json:"choices"`
	}
	if err := json.Unmarshal(body, &parsed); err != nil || len(parsed.Choices) == 0 {
		return "", fmt.Errorf("parse llm-node response failed")
	}
	return extractJavaBlock(parsed.Choices[0].Message.Content), nil
}

const sysPrompt = `You are a Principal VA VistA MUMPS-to-Java 21 Akka SDK 3.7.3 Compiler Engineer.
Translate each MUMPS RPC entrypoint faithfully into clean, zero-warning Java 21 code implementing VistaRpcService.

STRICT RULES:
1. Output ONLY valid Java 21 source code in package io.vistaakka.estate.rpc. No explanations outside code.
2. Exact class signature:
   public final class <ClassName> implements VistaRpcService
3. Available imports ONLY from java.util.*, java.time.*, io.vistaakka.estate.common.VistaGlobalStore, io.vistaakka.estate.common.VistaRpc, io.vistaakka.estate.common.VistaRpcService. Do NOT import external libraries or Akka classes that aren't needed.
4. Implement:
   - public String packagePrefix()
   - public int packageIen()
   - public Set<String> supportedRpcs() (returning Set.of(...) or Set.copyOf(...) of ALL exact RPC names listed!)
   - public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store)
5. Available VistaGlobalStore methods (exact signatures):
   - String get(String global, String ien, String node)        // globals: "DPT","VA200","DIC4","DIC42","DIC49","SC","GMR1208","GMR1205","PSRX","OR100","ORD10143","ORD10098","TIU8925","TIU89251","MAG2005","MAG20061","YTT60171","RMPR660","SD40961","XTV898951"
   - String piece(String global, String ien, String node, int piece) // 1-based MUMPS $P
   - static String pieceOf(String str, String delim, int piece)
   - boolean exists(String global, String ien)
   - List<String> orderIens(String global)
   - List<String> searchByNamePrefix(String global, String prefix, int limit)
   - static String formatFmDate(String fm)
6. Available VistaRpc.RpcRequest methods:
   - req.rpcName(), req.site(), req.duz(), req.args(), req.arg(int idx) (safe 0-based String, never null)
7. Available VistaRpc.RpcResponse factories:
   - VistaRpc.RpcResponse.single(String rpcName, String val)
   - VistaRpc.RpcResponse.array(String rpcName, List<String> lines)
   - VistaRpc.RpcResponse.unsupported(String rpcName, String reason)
8. Translate the ACTUAL MUMPS business logic (validation checks, piece extraction, ^-delimited formatting, global iteration, status/default returns, write-mutation validation returning structured acknowledgement). Keep each RPC handler concise (4-14 lines) so the entire file stays well under 350 lines and NEVER truncates. NEVER throw unchecked exceptions on empty/missing inputs — guard nulls/empty strings cleanly.`

func buildTranslatePrompt(job ShardJob) string {
	var b strings.Builder
	fmt.Fprintf(&b, "Generate Java 21 class `%s` in `package io.vistaakka.estate.rpc;` for VistA package `%s` (%s, ^DIC(9.4) IEN %d).\n",
		job.ClassName, job.PkgPrefix, job.PkgName, job.PkgIEN)
	fmt.Fprintf(&b, "Implement ALL %d RPCs listed below in `supportedRpcs()` and `execute(req, store)`:\n\n", len(job.RPCs))
	for i, r := range job.RPCs {
		var pnames []string
		for _, p := range r.Params {
			pnames = append(pnames, p.Name)
		}
		fmt.Fprintf(&b, "### RPC %d: \"%s\" | %s^%s | ReturnType=%s | Class=%s | Params=[%s]\n",
			i+1, r.Name, r.Tag, r.Routine, r.ReturnType, r.Class, strings.Join(pnames, ", "))
		if r.Desc != "" {
			fmt.Fprintf(&b, "Desc: %s\n", r.Desc)
		}
		fmt.Fprintf(&b, "```mumps\n%s\n```\n\n", trimSource(r.MumpsSource, 28))
	}
	return b.String()
}

func buildRepairPrompt(job ShardJob, currentCode, compileErr string) string {
	return fmt.Sprintf(`The Java 21 class %s failed Maven compilation/testing on build-node.
Fix ONLY the errors below while keeping ALL %d RPCs implemented in supportedRpcs() and execute(req, store).
Output ONLY the complete fixed Java 21 source file in package io.vistaakka.estate.rpc.

EXACT MAVEN ERROR:
%s

CURRENT JAVA SOURCE:
%s
`, job.ClassName, len(job.RPCs), compileErr, currentCode)
}

func deterministicFallback(job ShardJob) string {
	var names, cases strings.Builder
	for i, r := range job.RPCs {
		if i > 0 {
			names.WriteString(", ")
		}
		fmt.Fprintf(&names, "\"%s\"", escJava(r.Name))
		fmt.Fprintf(&cases, "      case \"%s\" -> VistaRpc.RpcResponse.single(req.rpcName(), \"0\");\n", escJava(r.Name))
	}
	return fmt.Sprintf(`package io.vistaakka.estate.rpc;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;
import java.util.List;
import java.util.Set;

/** Fallback stub after max LLM repair attempts for %s (%s). */
public final class %s implements VistaRpcService {
  private static final Set<String> RPCS = Set.copyOf(List.of(%s));
  @Override public String packagePrefix() { return "%s"; }
  @Override public int packageIen() { return %d; }
  @Override public Set<String> supportedRpcs() { return RPCS; }
  @Override public VistaRpc.RpcResponse execute(VistaRpc.RpcRequest req, VistaGlobalStore store) {
    return switch (req.rpcName()) {
%s      default -> VistaRpc.RpcResponse.unsupported(req.rpcName(), "Unknown RPC");
    };
  }
}
`, escJava(job.PkgPrefix), escJava(job.PkgName), job.ClassName, names.String(), escJava(job.PkgPrefix), job.PkgIEN, cases.String())
}

func writeShardTest(testDir string, job ShardJob) {
	code := fmt.Sprintf(`package io.vistaakka.estate.rpc;

import static org.assertj.core.api.Assertions.assertThat;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

class %sTest {
  @Test
  @Timeout(value = 3, unit = TimeUnit.SECONDS)
  void executesAllTranslatedRpcsSafelyAgainstSampleGlobals() {
    var svc = new %s();
    assertThat(svc.packagePrefix()).isEqualTo("%s");
    assertThat(svc.supportedRpcs()).isNotEmpty();

    var store = new VistaGlobalStore(Map.of(
        "DPT", Map.of("101", Map.of(
            "0", "VETERAN,ELENA M^F^2650314^^^^^^666110101^^^^^1",
            "MPI", "1000000101V420101^1^1^^")),
        "VA200", Map.of("1", Map.of("0", "PROGRAMMER,ONE^EC^1")),
        "SC", Map.of("1", Map.of("0", "PRIMARY CARE CLINIC^C")),
        "DIC4", Map.of("500", Map.of("0", "VA BOSTON HEALTHCARE SYSTEM^MA"))));

    for (String rpc : svc.supportedRpcs()) {
      var req = new VistaRpc.RpcRequest(rpc, "va-east", "1", List.of("101", "1", ""), store.raw());
      var resp = svc.execute(req, store);
      assertThat(resp).isNotNull();
      assertThat(resp.rpcName()).isEqualTo(rpc);
      assertThat(resp.lines()).isNotNull();
    }
  }
}
`, job.ClassName, job.ClassName, escJava(job.PkgPrefix))
	_ = os.WriteFile(filepath.Join(testDir, job.ClassName+"Test.java"), []byte(code), 0o644)
}

func writeRegistryAndRunner(mainDir string, jobs []ShardJob) {
	var entries strings.Builder
	for i, j := range jobs {
		if i > 0 {
			entries.WriteString(",\n        ")
		}
		fmt.Fprintf(&entries, "new %s()", j.ClassName)
	}
	reg := fmt.Sprintf(`package io.vistaakka.estate.rpc;

import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import io.vistaakka.estate.common.VistaRpcService;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Central registry of all %d translated VistA RPC service shards across all active RPC-bearing packages. */
public final class RpcServiceRegistry {
  private static final List<VistaRpcService> SERVICES = List.of(
        %s
  );

  private static final Map<String, VistaRpcService> BY_RPC = buildIndex();

  private static Map<String, VistaRpcService> buildIndex() {
    Map<String, VistaRpcService> map = new LinkedHashMap<>();
    for (VistaRpcService s : SERVICES) {
      for (String rpc : s.supportedRpcs()) {
        map.putIfAbsent(rpc, s);
      }
    }
    return Map.copyOf(map);
  }

  public static int serviceCount() { return SERVICES.size(); }
  public static int rpcCount() { return BY_RPC.size(); }
  public static boolean supports(String rpcName) { return BY_RPC.containsKey(rpcName); }

  public static VistaRpc.RpcResponse dispatch(VistaRpc.RpcRequest req, VistaGlobalStore store) {
    VistaRpcService svc = BY_RPC.get(req.rpcName());
    if (svc == null) {
      return VistaRpc.RpcResponse.unsupported(req.rpcName(), "No translated service registered");
    }
    try {
      return svc.execute(req, store);
    } catch (Exception ex) {
      return VistaRpc.RpcResponse.unsupported(req.rpcName(), "Execution error: " + ex.getClass().getSimpleName() + ": " + ex.getMessage());
    }
  }
}
`, len(jobs), entries.String())
	_ = os.WriteFile(filepath.Join(mainDir, "RpcServiceRegistry.java"), []byte(reg), 0o644)

	runner := `package io.vistaakka.estate.rpc;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.vistaakka.estate.common.VistaGlobalStore;
import io.vistaakka.estate.common.VistaRpc;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

/**
 * CLI batch runner executed on build-node to evaluate translated Akka Java RPC services
 * against live va-east FileMan globals for byte-level differential SHADOW verification.
 */
public final class ShadowCliRunner {
  public record InputItem(String pkg_prefix, String ien, String name, List<String> args) {}

  public static void main(String[] args) throws Exception {
    if (args.length < 3) {
      System.err.println("Usage: ShadowCliRunner <globals.tsv> <requests.jsonl> <outputs.jsonl>");
      System.exit(1);
    }
    VistaGlobalStore store = VistaGlobalStore.loadTsv(Path.of(args[0]));
    ObjectMapper om = new ObjectMapper();
    int total = 0;
    try (BufferedReader br = Files.newBufferedReader(Path.of(args[1]));
         BufferedWriter bw = Files.newBufferedWriter(Path.of(args[2]))) {
      String line;
      while ((line = br.readLine()) != null) {
        if (line.isBlank()) continue;
        InputItem item = om.readValue(line, InputItem.class);
        var req = new VistaRpc.RpcRequest(
            item.name(), "va-east", "1",
            item.args() == null ? List.of() : item.args(),
            store.raw());
        var resp = RpcServiceRegistry.dispatch(req, store);
        var outObj = Map.of(
            "pkg_prefix", item.pkg_prefix() == null ? "" : item.pkg_prefix(),
            "ien", item.ien() == null ? "" : item.ien(),
            "name", item.name(),
            "supported", resp.supported(),
            "return_type", resp.returnType(),
            "lines", resp.lines());
        bw.write(om.writeValueAsString(outObj));
        bw.newLine();
        total++;
      }
    }
    System.out.println("SHADOW_RUNNER_DONE total=" + total + " registered_rpcs=" + RpcServiceRegistry.rpcCount());
  }
}
`
	_ = os.WriteFile(filepath.Join(mainDir, "ShadowCliRunner.java"), []byte(runner), 0o644)
}

var errFileRe = regexp.MustCompile(`([A-Za-z0-9_]+RpcService)(?:Test)?\.java:`)

func runPrecisionMavenBuild() (bool, map[string]string, string) {
	syncCmd := exec.Command("rsync", "-az", "--delete", "akka-vista-estate/", "build-node:~/vista-akka/akka-vista-estate/")
	if out, err := syncCmd.CombinedOutput(); err != nil {
		return false, nil, fmt.Sprintf("rsync failed: %v\n%s", err, string(out))
	}
	script := `set -o pipefail
cd ~/vista-akka/akka-vista-estate
export JAVA_HOME=~/tools/jdk21
export PATH=~/tools/jdk21/bin:~/tools/maven/bin:$PATH
mvn -pl common,rpc-services -T 16 test 2>&1
`
	cmd := exec.Command("ssh", "-o", "BatchMode=yes", "build-node", "bash -s")
	cmd.Stdin = strings.NewReader(script)
	outBytes, err := cmd.CombinedOutput()
	outStr := string(outBytes)
	if err == nil {
		return true, nil, outStr
	}

	errByClass := map[string][]string{}
	for _, ln := range strings.Split(outStr, "\n") {
		if m := errFileRe.FindStringSubmatch(ln); len(m) > 1 {
			cls := m[1]
			errByClass[cls] = append(errByClass[cls], ln)
		}
		// Also catch Surefire JUnit test failures: "FooRpcServiceTest.executesAll..."
		if strings.Contains(ln, "RpcServiceTest") && (strings.Contains(ln, "FAILURE") || strings.Contains(ln, "ERROR")) {
			if m := regexp.MustCompile(`([A-Za-z0-9_]+RpcService)Test`).FindStringSubmatch(ln); len(m) > 1 {
				errByClass[m[1]] = append(errByClass[m[1]], ln)
			}
		}
	}
	joined := map[string]string{}
	for k, v := range errByClass {
		if len(v) > 25 {
			v = v[:25]
		}
		joined[k] = strings.Join(v, "\n")
	}
	return false, joined, outStr
}

func main() {
	catalogPath := flag.String("catalog", "docs/data/rpc_catalog.json", "Path to rpc_catalog.json")
	oraclePath := flag.String("oracle", "docs/data/rpc_live_oracle.json", "Path to rpc_live_oracle.json")
	llmNodeURL := flag.String("llm-node", "http://127.0.0.1:30000/v1", "Local LLM OpenAI-compatible endpoint")
	modelName := flag.String("model", "deepseek-v4.1-flash", "Model name on Local LLM")
	workers := flag.Int("workers", 6, "Concurrent Local LLM workers (gentle on shared RAM)")
	shardSize := flag.Int("shard-size", 24, "Max RPCs per Java shard class")
	maxRepairs := flag.Int("max-repairs", 3, "Max build-node compile/test self-repair rounds")
	ckptDir := flag.String("checkpoints", "docs/data/rpc_checkpoints", "Checkpoint directory")
	outMod := flag.String("out", "akka-vista-estate/rpc-services", "Output Maven module directory")
	flag.Parse()

	tStart := time.Now()
	catRaw, err := os.ReadFile(*catalogPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read catalog: %v\n", err)
		os.Exit(1)
	}
	var cat RPCCatalog
	if err := json.Unmarshal(catRaw, &cat); err != nil {
		fmt.Fprintf(os.Stderr, "parse catalog: %v\n", err)
		os.Exit(1)
	}

	// Map RPC IEN -> live oracle priority so LIVE_OK_NONEMPTY RPCs always come first in shards
	livePrio := map[string]int{}
	if oRaw, err := os.ReadFile(*oraclePath); err == nil {
		var rep LiveOracleReport
		if json.Unmarshal(oRaw, &rep) == nil {
			for _, tr := range rep.Traces {
				switch tr.LiveStatus {
				case "LIVE_OK_NONEMPTY":
					livePrio[tr.IEN] = 0
				case "LIVE_OK_EMPTY":
					livePrio[tr.IEN] = 1
				case "YDB_ERROR":
					livePrio[tr.IEN] = 2
				default:
					livePrio[tr.IEN] = 3
				}
			}
		}
	}

	_ = os.MkdirAll(*ckptDir, 0o755)
	mainDir := filepath.Join(*outMod, "src", "main", "java", "io", "vistaakka", "estate", "rpc")
	testDir := filepath.Join(*outMod, "src", "test", "java", "io", "vistaakka", "estate", "rpc")
	_ = os.MkdirAll(mainDir, 0o755)
	_ = os.MkdirAll(testDir, 0o755)

	// Build shard jobs across ALL active RPC-bearing packages (skipping missing routines)
	var jobs []ShardJob
	activePkgs := 0
	totalRPCsWithSource := 0
	for _, pkg := range cat.Packages {
		var valid []RPCEntry
		for _, r := range pkg.RPCs {
			if r.RoutineFound && r.MumpsSource != "" {
				valid = append(valid, r)
			}
		}
		if len(valid) == 0 {
			continue
		}
		activePkgs++
		totalRPCsWithSource += len(valid)
		sort.SliceStable(valid, func(i, j int) bool {
			pi, pj := livePrio[valid[i].IEN], livePrio[valid[j].IEN]
			if pi != pj {
				return pi < pj
			}
			return valid[i].Name < valid[j].Name
		})
		pfxId := javaPrefixIdent(pkg.Prefix, pkg.PkgIEN)
		shardIdx := 0
		for start := 0; start < len(valid); start += *shardSize {
			shardIdx++
			end := min(len(valid), start+*shardSize)
			cls := fmt.Sprintf("%sS%02dRpcService", pfxId, shardIdx)
			jobs = append(jobs, ShardJob{
				ClassName:  cls,
				PkgPrefix:  pkg.Prefix,
				PkgName:    pkg.Name,
				PkgIEN:     pkg.PkgIEN,
				ShardIndex: shardIdx,
				RPCs:       valid[start:end],
			})
		}
	}

	fmt.Printf("[rpc-factory] Planned %d Java RPC service shards across %d active RPC-bearing packages (%d RPCs with live MUMPS source, %d Local LLM workers)\n",
		len(jobs), activePkgs, totalRPCsWithSource, *workers)

	// Load existing checkpoints and queue remaining shards
	jobMap := map[string]ShardJob{}
	ckpts := map[string]*ShardCheckpoint{}
	var toGenerate []ShardJob
	for _, j := range jobs {
		jobMap[j.ClassName] = j
		p := filepath.Join(*ckptDir, j.ClassName+".json")
		if b, err := os.ReadFile(p); err == nil {
			var c ShardCheckpoint
			if json.Unmarshal(b, &c) == nil && c.JavaSource != "" && !c.UsedFallback && strings.HasSuffix(strings.TrimSpace(c.JavaSource), "}") {
				ckpts[j.ClassName] = &c
				continue
			}
		}
		toGenerate = append(toGenerate, j)
	}
	fmt.Printf("[rpc-factory] Loaded %d cached shard checkpoints; generating %d shards via llm-node (%s)...\n",
		len(ckpts), len(toGenerate), *modelName)

	var mu sync.Mutex
	var done atomic.Int32
	client := &http.Client{Timeout: 180 * time.Second}

	if len(toGenerate) > 0 {
		ch := make(chan ShardJob, len(toGenerate))
		for _, j := range toGenerate {
			ch <- j
		}
		close(ch)
		var wg sync.WaitGroup
		for w := 0; w < *workers; w++ {
			wg.Add(1)
			go func() {
				defer wg.Done()
				for j := range ch {
					prompt := buildTranslatePrompt(j)
					var javaSrc string
					var err error
					for attempt := 0; attempt < 2; attempt++ {
						javaSrc, err = callLocalLLM(client, *llmNodeURL, *modelName, sysPrompt, prompt)
						if err == nil && strings.Contains(javaSrc, "class "+j.ClassName) {
							break
						}
						time.Sleep(2 * time.Second)
					}
					usedFallback := false
					if err != nil || !strings.Contains(javaSrc, "class "+j.ClassName) {
						javaSrc = deterministicFallback(j)
						usedFallback = true
					}
					var names []string
					for _, r := range j.RPCs {
						names = append(names, r.Name)
					}
					cp := &ShardCheckpoint{
						ClassName:    j.ClassName,
						PkgPrefix:    j.PkgPrefix,
						PkgIEN:       j.PkgIEN,
						RPCNames:     names,
						JavaSource:   javaSrc,
						UsedFallback: usedFallback,
						UpdatedAt:    time.Now().UTC().Format(time.RFC3339),
					}
					cb, _ := json.Marshal(cp)
					_ = os.WriteFile(filepath.Join(*ckptDir, j.ClassName+".json"), cb, 0o644)
					mu.Lock()
					ckpts[j.ClassName] = cp
					mu.Unlock()

					n := done.Add(1)
					if n%15 == 0 || int(n) == len(toGenerate) {
						fmt.Printf("[rpc-factory] Local LLM Translation: %d/%d shards generated (%.1fs elapsed)\n",
							n, len(toGenerate), time.Since(tStart).Seconds())
					}
				}
			}()
		}
		wg.Wait()
	}

	// Write all shard Java files + tests + Registry + ShadowCliRunner
	writeAll := func() {
		for _, j := range jobs {
			cp := ckpts[j.ClassName]
			_ = os.WriteFile(filepath.Join(mainDir, j.ClassName+".java"), []byte(cp.JavaSource), 0o644)
			writeShardTest(testDir, j)
		}
		writeRegistryAndRunner(mainDir, jobs)
	}
	writeAll()

	// Parallel build-node Maven compile + JUnit 5 self-repair loop!
	totalRepairs := 0
	fallbackCount := 0
	buildOK := false
	for round := 0; round <= *maxRepairs; round++ {
		fmt.Printf("\n[rpc-factory] === Build & Verify Round %d/%d on parallel build node ===\n", round, *maxRepairs)
		ok, errMap, fullOut := runPrecisionMavenBuild()
		if ok {
			buildOK = true
			for _, cp := range ckpts {
				cp.CompiledOK = true
				cb, _ := json.Marshal(cp)
				_ = os.WriteFile(filepath.Join(*ckptDir, cp.ClassName+".json"), cb, 0o644)
			}
			fmt.Printf("[rpc-factory] BUILD SUCCESS on build-node in Round %d! (%.1fs total elapsed)\n",
				round, time.Since(tStart).Seconds())
			break
		}
		if len(errMap) == 0 {
			fmt.Fprintf(os.Stderr, "[rpc-factory] Build failed with non-shard error:\n%s\n", fullOut[max(0, len(fullOut)-2500):])
			os.Exit(1)
		}
		fmt.Printf("[rpc-factory] Round %d found %d failing shards — dispatching parallel Local LLM self-repair...\n", round, len(errMap))
		if round == *maxRepairs {
			// Final safety net: mark unrepairable shards explicitly as fallback so the estate module stays 100% green & honest
			for cls := range errMap {
				j := jobMap[cls]
				cp := ckpts[cls]
				cp.JavaSource = deterministicFallback(j)
				cp.UsedFallback = true
				cp.RepairAttempts++
				fallbackCount++
				cb, _ := json.Marshal(cp)
				_ = os.WriteFile(filepath.Join(*ckptDir, cls+".json"), cb, 0o644)
			}
			writeAll()
			ok2, _, out2 := runPrecisionMavenBuild()
			if ok2 {
				buildOK = true
				fmt.Printf("[rpc-factory] BUILD SUCCESS after explicit fallback on %d unrepairable shards.\n", len(errMap))
			} else {
				fmt.Fprintf(os.Stderr, "[rpc-factory] Still failing:\n%s\n", out2[max(0, len(out2)-2000):])
				os.Exit(1)
			}
			break
		}

		// Fan out failing shards to Local LLM for targeted compiler/test self-repair
		type repTask struct {
			cls string
			err string
		}
		rch := make(chan repTask, len(errMap))
		for cls, msg := range errMap {
			rch <- repTask{cls: cls, err: msg}
		}
		close(rch)
		var rwg sync.WaitGroup
		var rCnt atomic.Int32
		for w := 0; w < min(*workers, len(errMap)); w++ {
			rwg.Add(1)
			go func() {
				defer rwg.Done()
				for rt := range rch {
					j, exists := jobMap[rt.cls]
					if !exists {
						continue
					}
					mu.Lock()
					cp := ckpts[rt.cls]
					curSrc := cp.JavaSource
					mu.Unlock()
					repaired, err := callLocalLLM(client, *llmNodeURL, *modelName, sysPrompt, buildRepairPrompt(j, curSrc, rt.err))
					mu.Lock()
					cp.RepairAttempts++
					if err == nil && strings.Contains(repaired, "class "+j.ClassName) {
						cp.JavaSource = repaired
						cp.UsedFallback = false
					} else {
						cp.JavaSource = deterministicFallback(j)
						cp.UsedFallback = true
					}
					cp.UpdatedAt = time.Now().UTC().Format(time.RFC3339)
					cb, _ := json.Marshal(cp)
					_ = os.WriteFile(filepath.Join(*ckptDir, j.ClassName+".json"), cb, 0o644)
					mu.Unlock()
					rCnt.Add(1)
				}
			}()
		}
		rwg.Wait()
		totalRepairs += int(rCnt.Load())
		writeAll()
	}

	// Tally final honest factory report
	llmTranslatedShards := 0
	llmTranslatedRPCs := 0
	fallbackShards := 0
	fallbackRPCs := 0
	for _, j := range jobs {
		cp := ckpts[j.ClassName]
		if cp.UsedFallback {
			fallbackShards++
			fallbackRPCs += len(j.RPCs)
		} else {
			llmTranslatedShards++
			llmTranslatedRPCs += len(j.RPCs)
		}
	}
	report := map[string]any{
		"generated_at":          time.Now().UTC().Format(time.RFC3339),
		"model":                 "llm-node/" + *modelName,
		"build_host":            "build-node (72 cores, mvn -T 16)",
		"build_ok":              buildOK,
		"active_rpc_packages":   activePkgs,
		"total_shards":          len(jobs),
		"llm_translated_shards": llmTranslatedShards,
		"llm_translated_rpcs":   llmTranslatedRPCs,
		"fallback_shards":       fallbackShards,
		"fallback_rpcs":         fallbackRPCs,
		"total_repair_calls":    totalRepairs,
		"wall_seconds":          time.Since(tStart).Seconds(),
	}
	rb, _ := json.MarshalIndent(report, "", "  ")
	_ = os.WriteFile("docs/data/rpc_factory_report.json", rb, 0o644)
	fmt.Printf("\n[rpc-factory] COMPLETE in %.1fs: %d/%d shards LLM-translated (%d RPCs), %d fallback shards (%d RPCs), %d build-node self-repair calls -> docs/data/rpc_factory_report.json\n",
		time.Since(tStart).Seconds(), llmTranslatedShards, len(jobs), llmTranslatedRPCs, fallbackShards, fallbackRPCs, totalRepairs)
}
