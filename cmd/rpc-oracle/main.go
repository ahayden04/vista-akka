package main

import (
	"context"
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"os/exec"
	"path/filepath"
	"regexp"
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
	TotalPackages  int                 `json:"total_packages"`
	TotalRPCs      int                 `json:"total_rpcs"`
	ReadQueries    int                 `json:"read_queries"`
	WriteMutations int                 `json:"write_mutations"`
	KernelBound    int                 `json:"kernel_bound"`
	MissingRoutine int                 `json:"missing_routine"`
	Top15RPCCount  int                 `json:"top15_rpc_count"`
	Packages       []PackageRPCSummary `json:"packages"`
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
	LiveStatus string   `json:"live_status"` // LIVE_OK_NONEMPTY, LIVE_OK_EMPTY, YDB_ERROR, TIMEOUT, SKIPPED_NON_READ
	ErrorMsg   string   `json:"error_msg,omitempty"`
	Output     []string `json:"output,omitempty"`
	ElapsedMs  int64    `json:"elapsed_ms"`
}

type LiveOracleReport struct {
	GeneratedAt    string         `json:"generated_at"`
	TotalRPCs      int            `json:"total_rpcs"`
	ProbedLive     int            `json:"probed_live"`
	LiveOKNonEmpty int            `json:"live_ok_nonempty"`
	LiveOKEmpty    int            `json:"live_ok_empty"`
	YDBErrors      int            `json:"ydb_errors"`
	Timeouts       int            `json:"timeouts"`
	SkippedNonRead int            `json:"skipped_non_read"`
	Traces         []LiveRPCTrace `json:"traces"`
}

// Guard against any MUMPS routine that directly mutates non-^TMP globals or deletes records
var unsafeGlobalMut = regexp.MustCompile(`(?i)(S\s+\^([A-Z%][A-Z0-9]*)|K\s+\^([A-Z%][A-Z0-9]*)|LOCK\s+|L\s+[+-]|\^DIK|\^DIE|\^DICN)`)

func isSafeReadOnly(r RPCEntry) bool {
	if r.Class != "READ_QUERY" || !r.RoutineFound || r.Tag == "" || r.Routine == "" {
		return false
	}
	// Check MUMPS source for global writes outside ^TMP / ^UTILITY / ^XTMP
	for _, m := range unsafeGlobalMut.FindAllStringSubmatch(r.MumpsSource, -1) {
		g := strings.ToUpper(m[2] + m[3])
		if g == "TMP" || g == "UTILITY" || g == "XTMP" {
			continue
		}
		return false
	}
	return true
}

func inferArgs(r RPCEntry) []string {
	if len(r.Params) == 0 {
		// Check MUMPS signature on entry line TAG(OUT,A1,A2)
		lines := strings.Split(r.MumpsSource, "\n")
		for _, ln := range lines {
			if strings.HasPrefix(ln, r.Tag+"(") {
				if idx := strings.Index(ln, ")"); idx > len(r.Tag)+1 {
					sig := ln[len(r.Tag)+1 : idx]
					parts := strings.Split(sig, ",")
					if len(parts) <= 1 {
						return nil
					}
					var args []string
					for _, p := range parts[1:] {
						args = append(args, guessArgValue(p))
						if len(args) >= 3 {
							break
						}
					}
					return args
				}
			}
		}
		return nil
	}
	var args []string
	for _, p := range r.Params {
		if len(args) >= 3 {
			break
		}
		if p.Type == "2" || p.Type == "3" {
			// Array/WP input — skip passing literal
			args = append(args, "")
			continue
		}
		args = append(args, guessArgValue(p.Name))
	}
	return args
}

func guessArgValue(name string) string {
	u := strings.ToUpper(strings.TrimSpace(name))
	switch {
	case strings.Contains(u, "DFN") || strings.Contains(u, "PAT"):
		return "101"
	case strings.Contains(u, "DUZ") || strings.Contains(u, "USER") || strings.Contains(u, "PROV") || strings.Contains(u, "DOC"):
		return "1"
	case strings.Contains(u, "DIR") || strings.Contains(u, "ORDER") || strings.Contains(u, "SORT"):
		return "1"
	case strings.Contains(u, "FROM") || strings.Contains(u, "START") || strings.Contains(u, "SEED") || strings.Contains(u, "SEARCH") || strings.Contains(u, "TARGET"):
		return ""
	case strings.Contains(u, "LOC") || strings.Contains(u, "CLIN") || strings.Contains(u, "WARD") || strings.Contains(u, "HOSP"):
		return "1"
	case strings.Contains(u, "IEN") || strings.Contains(u, "ID") || strings.Contains(u, "NUM") || strings.Contains(u, "FILE"):
		return "1"
	case strings.Contains(u, "DT") || strings.Contains(u, "DATE"):
		return "3261204"
	default:
		return ""
	}
}

func escMumps(s string) string {
	return strings.ReplaceAll(s, `"`, `""`)
}

func probeOne(tmpDir string, idx int, p PackageRPCSummary, r RPCEntry) LiveRPCTrace {
	t := LiveRPCTrace{
		PkgPrefix:  p.Prefix,
		PkgIEN:     p.PkgIEN,
		IEN:        r.IEN,
		Name:       r.Name,
		Tag:        r.Tag,
		Routine:    r.Routine,
		ReturnType: r.ReturnType,
		Class:      r.Class,
	}
	if !isSafeReadOnly(r) {
		t.LiveStatus = "SKIPPED_NON_READ"
		return t
	}
	args := inferArgs(r)
	t.ArgsUsed = args
	a1, a2, a3 := "", "", ""
	if len(args) > 0 {
		a1 = args[0]
	}
	if len(args) > 1 {
		a2 = args[1]
	}
	if len(args) > 2 {
		a3 = args[2]
	}
	outFile := filepath.Join(tmpDir, fmt.Sprintf("rpc_%d.txt", idx))
	defer os.Remove(outFile)

	rtyp := r.ReturnType
	if rtyp == "" {
		rtyp = "1"
	}
	xcmd := fmt.Sprintf(`D RUNONE^ZVISTARPC("%s","%s",%s,%d,"%s","%s","%s","%s")`,
		escMumps(r.Tag), escMumps(r.Routine), rtyp, len(args),
		escMumps(a1), escMumps(a2), escMumps(a3), escMumps(outFile))

	t0 := time.Now()
	ctx, cancel := context.WithTimeout(context.Background(), 1500*time.Millisecond)
	defer cancel()
	cmd := exec.CommandContext(ctx, "bash", "-lc", fmt.Sprintf(`cd /home/vehu && source /home/vehu/etc/env && mumps -run %%XCMD '%s'`, xcmd))
	_ = cmd.Run()
	t.ElapsedMs = time.Since(t0).Milliseconds()

	if ctx.Err() == context.DeadlineExceeded {
		t.LiveStatus = "TIMEOUT"
		t.ErrorMsg = "exceeded 1500ms timeout"
		return t
	}
	data, err := os.ReadFile(outFile)
	if err != nil {
		t.LiveStatus = "YDB_ERROR"
		t.ErrorMsg = "no output file (process terminated)"
		return t
	}
	lines := strings.Split(strings.TrimRight(string(data), "\n"), "\n")
	status := ""
	for _, ln := range lines {
		if strings.HasPrefix(ln, "STATUS:") {
			status = strings.TrimPrefix(ln, "STATUS:")
		} else if strings.HasPrefix(ln, "ERR:") {
			t.ErrorMsg = strings.TrimPrefix(ln, "ERR:")
		} else if strings.HasPrefix(ln, "LINE:") {
			t.Output = append(t.Output, strings.TrimPrefix(ln, "LINE:"))
		}
	}
	if status == "OK" {
		hasNonEmpty := false
		for _, o := range t.Output {
			if strings.TrimSpace(o) != "" {
				hasNonEmpty = true
				break
			}
		}
		if hasNonEmpty {
			t.LiveStatus = "LIVE_OK_NONEMPTY"
		} else {
			t.LiveStatus = "LIVE_OK_EMPTY"
		}
	} else {
		t.LiveStatus = "YDB_ERROR"
	}
	return t
}

func main() {
	inPath := flag.String("catalog", "/tmp/dd_extract/rpc_catalog.json", "Path to rpc_catalog.json")
	outPath := flag.String("out", "/tmp/dd_extract/rpc_live_oracle.json", "Output live oracle JSON")
	workers := flag.Int("workers", 12, "Parallel MUMPS probe workers")
	flag.Parse()

	raw, err := os.ReadFile(*inPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read catalog: %v\n", err)
		os.Exit(1)
	}
	var cat RPCCatalog
	if err := json.Unmarshal(raw, &cat); err != nil {
		fmt.Fprintf(os.Stderr, "parse catalog: %v\n", err)
		os.Exit(1)
	}

	tmpDir, _ := os.MkdirTemp("/tmp", "rpc_oracle_*")
	defer os.RemoveAll(tmpDir)

	type job struct {
		idx int
		pkg PackageRPCSummary
		rpc RPCEntry
	}
	var jobs []job
	idx := 0
	for _, p := range cat.Packages {
		for _, r := range p.RPCs {
			jobs = append(jobs, job{idx: idx, pkg: p, rpc: r})
			idx++
		}
	}

	traces := make([]LiveRPCTrace, len(jobs))
	ch := make(chan job, len(jobs))
	for _, j := range jobs {
		ch <- j
	}
	close(ch)

	var done atomic.Int32
	var wg sync.WaitGroup
	tStart := time.Now()
	for w := 0; w < *workers; w++ {
		wg.Add(1)
		go func() {
			defer wg.Done()
			for j := range ch {
				traces[j.idx] = probeOne(tmpDir, j.idx, j.pkg, j.rpc)
				n := done.Add(1)
				if n%500 == 0 || int(n) == len(jobs) {
					fmt.Printf("[rpc-oracle] Progress: %d/%d RPCs processed (%.1fs)\n", n, len(jobs), time.Since(tStart).Seconds())
				}
			}
		}()
	}
	wg.Wait()

	rep := LiveOracleReport{
		GeneratedAt: time.Now().UTC().Format(time.RFC3339),
		TotalRPCs:   len(traces),
		Traces:      traces,
	}
	for _, t := range traces {
		switch t.LiveStatus {
		case "LIVE_OK_NONEMPTY":
			rep.ProbedLive++
			rep.LiveOKNonEmpty++
		case "LIVE_OK_EMPTY":
			rep.ProbedLive++
			rep.LiveOKEmpty++
		case "YDB_ERROR":
			rep.ProbedLive++
			rep.YDBErrors++
		case "TIMEOUT":
			rep.ProbedLive++
			rep.Timeouts++
		default:
			rep.SkippedNonRead++
		}
	}

	outBytes, _ := json.Marshal(rep)
	if err := os.WriteFile(*outPath, outBytes, 0o644); err != nil {
		fmt.Fprintf(os.Stderr, "write out: %v\n", err)
		os.Exit(1)
	}
	fmt.Printf("[rpc-oracle] DONE in %.1fs: total=%d probed_live=%d (ok_nonempty=%d ok_empty=%d ydb_err=%d timeout=%d) skipped_non_read=%d\n",
		time.Since(tStart).Seconds(), rep.TotalRPCs, rep.ProbedLive, rep.LiveOKNonEmpty, rep.LiveOKEmpty, rep.YDBErrors, rep.Timeouts, rep.SkippedNonRead)
}
