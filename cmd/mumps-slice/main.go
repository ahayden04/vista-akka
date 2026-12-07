package main

import (
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"path/filepath"
	"regexp"
	"sort"
	"strings"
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
	PkgIEN int        `json:"pkg_ien"`
	Prefix string     `json:"prefix"`
	Name   string     `json:"name"`
	RPCs   []RPCEntry `json:"rpcs"`
}

type RPCCatalog struct {
	Packages []PackageRPCSummary `json:"packages"`
}

type TwoHopSlice struct {
	RPCName      string   `json:"rpc_name"`
	EntryTag     string   `json:"entry_tag"`
	EntryRoutine string   `json:"entry_routine"`
	GlobalsRead  []string `json:"globals_read"`
	KernelCalls  []string `json:"kernel_calls"`
	FullSource   string   `json:"full_source"`
}

type TwoHopCatalog struct {
	TotalRPCsSliced int                    `json:"total_rpcs_sliced"`
	UniqueGlobals   []string               `json:"unique_globals"`
	Slices          map[string]TwoHopSlice `json:"slices"`
}

var (
	// Match global references like ^DPT(, ^GMR(120.8, ^XTV(8989.5, ^ORD(101.43, ^SC(
	globalRefRe = regexp.MustCompile(`\^([A-Z%][A-Z0-9]*)\((?:([0-9]+(?:\.[0-9]+)?),)?`)
	// Match routine calls: D TAG^RTN or $$TAG^RTN or G TAG^RTN
	extCallRe = regexp.MustCompile(`(?:\$\$|\b[DG]\s+)([A-Z%][A-Z0-9]*)\^([A-Z%][A-Z0-9]+)`)
	// Match local subroutine calls: D TAG( or $$TAG( or D TAG (space/eol)
	localCallRe = regexp.MustCompile(`(?:\$\$|\bD\s+)([A-Z%][A-Z0-9]{1,15})(?:\(|[\s,;]|$)`)
)

var kernelLibRoutines = map[string]bool{
	"XLFDT": true, "XLFSTR": true, "XLFNAME": true, "XLFNSLK": true,
	"XPAR": true, "DIQ": true, "DIC": true, "DIE": true, "DIK": true, "DILFD": true,
	"VADPT": true, "VADPT0": true, "MPIF001": true, "XUP": true, "XUS": true,
	"XUSRB": true, "XUSRB1": true, "XWB": true, "XPDUTL": true, "DID": true,
}

var skipGlobals = map[string]bool{
	"TMP": true, "UTILITY": true, "XTMP": true, "DD": true, "%ZOSF": true, "ZTSK": true,
}

type RoutineCache struct {
	dir   string
	files map[string][]string
}

func (rc *RoutineCache) getLines(rtn string) []string {
	if lines, ok := rc.files[rtn]; ok {
		return lines
	}
	b, err := os.ReadFile(filepath.Join(rc.dir, rtn+".m"))
	if err != nil {
		rc.files[rtn] = nil
		return nil
	}
	lines := strings.Split(strings.ReplaceAll(string(b), "\r\n", "\n"), "\n")
	rc.files[rtn] = lines
	return lines
}

func (rc *RoutineCache) extractLabel(rtn, tag string, maxLines int) string {
	lines := rc.getLines(rtn)
	if len(lines) == 0 {
		return ""
	}
	startIdx := -1
	if tag == "" {
		startIdx = 0
	} else {
		for i, ln := range lines {
			if len(ln) == 0 || ln[0] == ' ' || ln[0] == '\t' || ln[0] == ';' {
				continue
			}
			lbl := ln
			for j, ch := range ln {
				if ch == ' ' || ch == '\t' || ch == '(' || ch == ';' {
					lbl = ln[:j]
					break
				}
			}
			if lbl == tag {
				startIdx = i
				break
			}
		}
	}
	if startIdx < 0 {
		return ""
	}
	var out []string
	for i := startIdx; i < len(lines) && len(out) < maxLines; i++ {
		ln := lines[i]
		if i > startIdx && len(ln) > 0 && ln[0] != ' ' && ln[0] != '\t' && ln[0] != ';' {
			if len(out) > 2 {
				prev := strings.TrimSpace(lines[i-1])
				if prev == "Q" || prev == "QUIT" || strings.HasPrefix(prev, "Q ") || strings.HasPrefix(prev, "QUIT ") || prev == ";" || prev == "" {
					break
				}
			}
		}
		out = append(out, ln)
	}
	return strings.Join(out, "\n")
}

func normalizeGlobalRoot(name, sub string) string {
	u := strings.ToUpper(name)
	if skipGlobals[u] {
		return ""
	}
	if sub != "" {
		return "^" + u + "(" + sub + ","
	}
	return "^" + u + "("
}

func main() {
	catPath := flag.String("catalog", "/tmp/dd_extract/rpc_catalog.json", "Path to rpc_catalog.json")
	routinesDir := flag.String("routines", "/home/vehu/r", "Path to VistA MUMPS routines")
	outSlice := flag.String("out", "/tmp/dd_extract/rpc_mumps_2hop.json", "Output 2-hop slices JSON")
	outGlobals := flag.String("out-globals", "/tmp/dd_extract/discovered_globals.txt", "Output list of discovered FileMan globals")
	flag.Parse()

	b, err := os.ReadFile(*catPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read catalog: %v\n", err)
		os.Exit(1)
	}
	var cat RPCCatalog
	if err := json.Unmarshal(b, &cat); err != nil {
		fmt.Fprintf(os.Stderr, "parse catalog: %v\n", err)
		os.Exit(1)
	}

	rc := &RoutineCache{dir: *routinesDir, files: map[string][]string{}}
	allGlobals := map[string]int{}
	slices := map[string]TwoHopSlice{}

	for _, pkg := range cat.Packages {
		for _, r := range pkg.RPCs {
			if !r.RoutineFound || r.Routine == "" {
				continue
			}
			// Hop 0: full RPC entrypoint (up to 75 lines)
			hop0 := rc.extractLabel(r.Routine, r.Tag, 75)
			if hop0 == "" {
				hop0 = r.MumpsSource
			}

			var fullBuf strings.Builder
			fmt.Fprintf(&fullBuf, "; === ENTRY: %s^%s ===\n%s\n", r.Tag, r.Routine, hop0)

			seenTarget := map[string]bool{r.Tag + "^" + r.Routine: true}
			kernelSet := map[string]bool{}
			globalSet := map[string]bool{}

			collectGlobals := func(code string) {
				for _, m := range globalRefRe.FindAllStringSubmatch(code, -1) {
					// If /home/vehu/r/<NAME>.m exists, ^NAME( is a routine call (e.g. $$NOW^XLFDT(), ^DIE), not a global!
					if len(rc.getLines(strings.ToUpper(m[1]))) > 0 {
						continue
					}
					if g := normalizeGlobalRoot(m[1], m[2]); g != "" {
						globalSet[g] = true
						allGlobals[g]++
					}
				}
			}
			collectGlobals(hop0)

			// Queue of (tag, rtn, hop)
			type callTarget struct {
				tag, rtn string
				hop      int
			}
			var queue []callTarget
			enqueueFrom := func(code, curRtn string, nextHop int) {
				for _, m := range extCallRe.FindAllStringSubmatch(code, -1) {
					t, rt := m[1], m[2]
					if kernelLibRoutines[rt] {
						kernelSet[t+"^"+rt] = true
						continue
					}
					key := t + "^" + rt
					if !seenTarget[key] {
						seenTarget[key] = true
						queue = append(queue, callTarget{t, rt, nextHop})
					}
				}
				for _, m := range localCallRe.FindAllStringSubmatch(code, -1) {
					t := m[1]
					// Skip MUMPS commands or single letters
					if len(t) <= 1 || t == "IF" || t == "DO" || t == "FOR" || t == "SET" || t == "NEW" || t == "QUIT" || t == "KILL" {
						continue
					}
					key := t + "^" + curRtn
					if !seenTarget[key] {
						seenTarget[key] = true
						queue = append(queue, callTarget{t, curRtn, nextHop})
					}
				}
			}
			enqueueFrom(hop0, r.Routine, 1)

			// Expand up to 2 hops, max 8 helper subroutines & max 220 lines total per RPC
			helpersAdded := 0
			totalLines := strings.Count(hop0, "\n") + 1
			for len(queue) > 0 && helpersAdded < 8 && totalLines < 220 {
				cur := queue[0]
				queue = queue[1:]
				if cur.hop > 2 {
					continue
				}
				subCode := rc.extractLabel(cur.rtn, cur.tag, 35)
				if subCode == "" {
					continue
				}
				collectGlobals(subCode)
				fmt.Fprintf(&fullBuf, "\n; === HOP %d HELPER: %s^%s ===\n%s\n", cur.hop, cur.tag, cur.rtn, subCode)
				helpersAdded++
				totalLines += strings.Count(subCode, "\n") + 2
				if cur.hop < 2 {
					enqueueFrom(subCode, cur.rtn, cur.hop+1)
				}
			}

			var gl, kl []string
			for g := range globalSet {
				gl = append(gl, g)
			}
			for k := range kernelSet {
				kl = append(kl, k)
			}
			sort.Strings(gl)
			sort.Strings(kl)
			slices[r.Name] = TwoHopSlice{
				RPCName:      r.Name,
				EntryTag:     r.Tag,
				EntryRoutine: r.Routine,
				GlobalsRead:  gl,
				KernelCalls:  kl,
				FullSource:   fullBuf.String(),
			}
		}
	}

	// Sort discovered globals by reference frequency descending
	type gPair struct {
		g string
		n int
	}
	var gp []gPair
	for g, n := range allGlobals {
		gp = append(gp, gPair{g, n})
	}
	sort.Slice(gp, func(i, j int) bool {
		if gp[i].n != gp[j].n {
			return gp[i].n > gp[j].n
		}
		return gp[i].g < gp[j].g
	})
	var uniqueGlobals []string
	var gLines strings.Builder
	for _, p := range gp {
		uniqueGlobals = append(uniqueGlobals, p.g)
		fmt.Fprintf(&gLines, "%s\t%d\n", p.g, p.n)
	}
	_ = os.WriteFile(*outGlobals, []byte(gLines.String()), 0o644)

	outCat := TwoHopCatalog{
		TotalRPCsSliced: len(slices),
		UniqueGlobals:   uniqueGlobals,
		Slices:          slices,
	}
	ob, _ := json.Marshal(outCat)
	_ = os.WriteFile(*outSlice, ob, 0o644)
	fmt.Printf("[mumps-slice] Sliced %d RPCs (2-hop call graph), discovered %d unique VistA globals!\n",
		len(slices), len(uniqueGlobals))
	fmt.Println("[mumps-slice] Top 20 most-referenced VistA globals:")
	for i := 0; i < min(20, len(gp)); i++ {
		fmt.Printf("  %2d. %-20s (%d RPC refs)\n", i+1, gp[i].g, gp[i].n)
	}
}
