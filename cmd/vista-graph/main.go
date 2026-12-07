package main

import (
	"encoding/csv"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"os"
	"path/filepath"
	"regexp"
	"runtime"
	"sort"
	"strconv"
	"strings"
	"sync"
)

type FileInfo struct {
	FileNum     string `json:"file_num"`
	Name        string `json:"name"`
	Global      string `json:"global"`
	FieldCount  int    `json:"field_count"`
	RecordCount int    `json:"record_count"`
}

type RPCInfo struct {
	IEN     string `json:"ien"`
	Name    string `json:"name"`
	Tag     string `json:"tag"`
	Routine string `json:"routine"`
	Desc    string `json:"desc"`
}

type PkgRef struct {
	IEN    int    `json:"ien"`
	Prefix string `json:"prefix"`
	Name   string `json:"name"`
}

type PackageNode struct {
	IEN                 int        `json:"ien"`
	Name                string     `json:"name"`
	Prefix              string     `json:"prefix"`
	AddlPrefixes        []string   `json:"addl_prefixes"`
	Description         string     `json:"description"`
	Version             string     `json:"version"`
	Tier                string     `json:"tier"`
	Wave                int        `json:"wave"`
	ParityStatus        string     `json:"parity_status"`
	AkkaModule          string     `json:"akka_module,omitempty"`
	Files               []FileInfo `json:"files"`
	RPCs                []RPCInfo  `json:"rpcs"`
	RoutineCount        int        `json:"routine_count"`
	DependsOn           []int      `json:"depends_on"`
	DependedOnBy        []int      `json:"depended_on_by"`
	DependsOnResolved   []PkgRef   `json:"depends_on_resolved"`
	DependedOnByRes     []PkgRef   `json:"depended_on_by_resolved"`
}

type GraphSummary struct {
	TotalPackages         int `json:"total_packages"`
	ActivePackages        int `json:"active_packages"`
	ZeroFootprintStubs    int `json:"zero_footprint_stubs"`
	Tier1ClinicalSpine    int `json:"tier1_clinical_spine"`
	FactoryWave           int `json:"factory_wave"`
	PlatformReplaced      int `json:"platform_replaced"`
	TotalFiles            int `json:"total_files"`
	TotalRPCs             int `json:"total_rpcs"`
	TotalDDPointerEdges   int `json:"total_dd_pointer_edges"`
	TotalRoutineCallEdges int `json:"total_routine_call_edges"`
	TotalEdges            int `json:"total_edges"`
	TotalRoutinesMapped   int `json:"total_routines_mapped"`
}

type PackageGraph struct {
	Summary  GraphSummary  `json:"summary"`
	Packages []PackageNode `json:"packages"`
}

var clinicalSpinePrefixes = map[string]bool{
	"DG": true, "MPIF": true, "VAF": true, "GMRA": true, "GMRV": true,
	"LR": true, "PS": true, "PSO": true, "PSJ": true, "PSS": true, "OR": true, "TIU": true,
}

var platformReplacedPrefixes = map[string]bool{
	"DI": true, "XU": true, "XPD": true, "XT": true, "XM": true, "XWB": true,
	"ZTM": true, "ZOSF": true, "ZOSV": true, "XOBU": true, "XOBV": true, "XOBW": true,
	"HL": true, "HLO": true, "KMPR": true, "KMPD": true, "KMPS": true, "KMPV": true,
	"XPAR": true, "XLF": true, "XQ": true, "ZI": true, "ZT": true, "ZU": true,
	"XDR": true, "XG": true, "XW": true, "ZZ": true, "DD": true, "DIP": true, "DIB": true, "DIL": true,
}

var platformKeywords = []string{
	"FILEMAN", "KERNEL", "MAILMAN", "RPC BROKER", "TOOLKIT", "TASKMAN",
	"CAPACITY MANAGEMENT", "VISTALINK", "HL7", "HEALTH LEVEL SEVEN",
	"NETWORK HEALTH", "WEB SERVICES CLIENT", "FOUNDATIONS", "INSTALLER", "KIDS", "POLLING",
}

func readTSV(path string) []map[string]string {
	f, err := os.Open(path)
	if err != nil {
		return nil
	}
	defer f.Close()
	r := csv.NewReader(f)
	r.Comma = '\t'
	r.LazyQuotes = true
	r.FieldsPerRecord = -1
	headers, err := r.Read()
	if err != nil {
		return nil
	}
	var rows []map[string]string
	for {
		rec, err := r.Read()
		if err == io.EOF {
			break
		}
		if err != nil {
			continue
		}
		row := make(map[string]string, len(headers))
		for i, h := range headers {
			if i < len(rec) {
				row[h] = rec[i]
			}
		}
		rows = append(rows, row)
	}
	return rows
}

func classifyTier(pfx, name string) string {
	up := strings.ToUpper(pfx)
	un := strings.ToUpper(name)
	if clinicalSpinePrefixes[up] {
		return "tier1_clinical_spine"
	}
	if platformReplacedPrefixes[up] {
		return "retire"
	}
	for _, kw := range platformKeywords {
		if strings.Contains(un, kw) {
			return "retire"
		}
	}
	return "factory_wave"
}

type edge struct{ u, v int }

func scanRoutinesParallel(routinesDir string, sortedPrefixes []string, prefixToPkg map[string]int) (map[int]int, map[edge]int) {
	resolve := func(name string) (int, bool) {
		up := strings.ToUpper(name)
		for _, p := range sortedPrefixes {
			if p != "" && strings.HasPrefix(up, p) {
				return prefixToPkg[p], true
			}
		}
		return 0, false
	}

	entries, err := os.ReadDir(routinesDir)
	if err != nil {
		return map[int]int{}, map[edge]int{}
	}
	var files []string
	for _, e := range entries {
		if !e.IsDir() && strings.HasSuffix(e.Name(), ".m") {
			files = append(files, filepath.Join(routinesDir, e.Name()))
		}
	}

	callRe := regexp.MustCompile(`(?:\$\$|\b[DGJ]\s+)[A-Za-z0-9%]*\^([A-Za-z%][A-Za-z0-9]{1,15})`)
	workers := runtime.NumCPU()
	ch := make(chan string, 256)

	var mu sync.Mutex
	rtnCounts := map[int]int{}
	callEdges := map[edge]int{}
	var wg sync.WaitGroup

	for i := 0; i < workers; i++ {
		wg.Add(1)
		go func() {
			defer wg.Done()
			localCounts := map[int]int{}
			localEdges := map[edge]int{}
			for path := range ch {
				stem := strings.TrimSuffix(filepath.Base(path), ".m")
				src, ok := resolve(stem)
				if !ok {
					continue
				}
				localCounts[src]++
				data, err := os.ReadFile(path)
				if err != nil {
					continue
				}
				seen := map[int]bool{}
				for _, m := range callRe.FindAllSubmatch(data, -1) {
					if dst, ok := resolve(string(m[1])); ok && dst != src {
						seen[dst] = true
					}
				}
				for dst := range seen {
					localEdges[edge{src, dst}]++
				}
			}
			mu.Lock()
			for k, v := range localCounts {
				rtnCounts[k] += v
			}
			for k, v := range localEdges {
				callEdges[k] += v
			}
			mu.Unlock()
		}()
	}
	for _, f := range files {
		ch <- f
	}
	close(ch)
	wg.Wait()
	return rtnCounts, callEdges
}

func computeWaves(nodes []int, deps map[int]map[int]bool) map[int]int {
	index := 0
	indices := map[int]int{}
	lowlink := map[int]int{}
	onStack := map[int]bool{}
	var stack []int
	var sccs [][]int

	var sc func(int)
	sc = func(v int) {
		indices[v] = index
		lowlink[v] = index
		index++
		stack = append(stack, v)
		onStack[v] = true
		for w := range deps[v] {
			if _, visited := indices[w]; !visited {
				sc(w)
				if lowlink[w] < lowlink[v] {
					lowlink[v] = lowlink[w]
				}
			} else if onStack[w] && indices[w] < lowlink[v] {
				lowlink[v] = indices[w]
			}
		}
		if lowlink[v] == indices[v] {
			var comp []int
			for {
				w := stack[len(stack)-1]
				stack = stack[:len(stack)-1]
				onStack[w] = false
				comp = append(comp, w)
				if w == v {
					break
				}
			}
			sccs = append(sccs, comp)
		}
	}
	for _, n := range nodes {
		if _, visited := indices[n]; !visited {
			sc(n)
		}
	}

	nodeToSCC := map[int]int{}
	for cid, comp := range sccs {
		for _, n := range comp {
			nodeToSCC[n] = cid
		}
	}
	sccDeps := make([]map[int]bool, len(sccs))
	sccRev := make([]map[int]bool, len(sccs))
	for i := range sccs {
		sccDeps[i] = map[int]bool{}
		sccRev[i] = map[int]bool{}
	}
	for _, u := range nodes {
		cu := nodeToSCC[u]
		for v := range deps[u] {
			cv := nodeToSCC[v]
			if cu != cv {
				sccDeps[cu][cv] = true
				sccRev[cv][cu] = true
			}
		}
	}

	indeg := make([]int, len(sccs))
	wave := make([]int, len(sccs))
	var q []int
	for cid := range sccs {
		indeg[cid] = len(sccDeps[cid])
		if indeg[cid] == 0 {
			q = append(q, cid)
		}
	}
	for len(q) > 0 {
		cid := q[0]
		q = q[1:]
		for nxt := range sccRev[cid] {
			if wave[cid]+1 > wave[nxt] {
				wave[nxt] = wave[cid] + 1
			}
			indeg[nxt]--
			if indeg[nxt] == 0 {
				q = append(q, nxt)
			}
		}
	}
	out := map[int]int{}
	for _, n := range nodes {
		out[n] = wave[nodeToSCC[n]]
	}
	return out
}

func main() {
	extractDir := flag.String("extract", "/tmp/extract", "Directory containing TSVs from ZVISTAEXT")
	routinesDir := flag.String("routines", "/home/vehu/r", "Directory containing *.m MUMPS routines")
	outPath := flag.String("out", "/tmp/extract/package_graph.json", "Output JSON path")
	flag.Parse()

	pkgsRows := readTSV(filepath.Join(*extractDir, "packages.tsv"))
	pkgFilesRows := readTSV(filepath.Join(*extractDir, "pkg_files.tsv"))
	filesRows := readTSV(filepath.Join(*extractDir, "files.tsv"))
	ptrsRows := readTSV(filepath.Join(*extractDir, "dd_pointers.tsv"))
	rpcsRows := readTSV(filepath.Join(*extractDir, "rpcs.tsv"))

	filesByNum := map[string]FileInfo{}
	for _, r := range filesRows {
		fc, _ := strconv.Atoi(r["field_count"])
		rc, _ := strconv.Atoi(r["record_count"])
		filesByNum[r["file_num"]] = FileInfo{
			FileNum: r["file_num"], Name: r["name"], Global: r["global"],
			FieldCount: fc, RecordCount: rc,
		}
	}

	pkgs := map[int]*PackageNode{}
	prefixToPkg := map[string]int{}
	for _, r := range pkgsRows {
		ien, err := strconv.Atoi(r["ien"])
		if err != nil {
			continue
		}
		pfx := strings.TrimSpace(r["prefix"])
		var addl []string
		for _, ap := range strings.Split(r["addl_prefixes"], ",") {
			if s := strings.TrimSpace(ap); s != "" {
				addl = append(addl, s)
			}
		}
		tier := classifyTier(pfx, r["name"])
		status := "pending"
		if tier == "retire" {
			status = "platform_replaced"
		}
		pkgs[ien] = &PackageNode{
			IEN: ien, Name: r["name"], Prefix: pfx, AddlPrefixes: addl,
			Description: r["short_desc"], Version: r["version"], Tier: tier,
			ParityStatus: status, Files: []FileInfo{}, RPCs: []RPCInfo{},
			DependsOn: []int{}, DependedOnBy: []int{},
		}
		if pfx != "" {
			if _, exists := prefixToPkg[strings.ToUpper(pfx)]; !exists {
				prefixToPkg[strings.ToUpper(pfx)] = ien
			}
		}
		for _, ap := range addl {
			if _, exists := prefixToPkg[strings.ToUpper(ap)]; !exists {
				prefixToPkg[strings.ToUpper(ap)] = ien
			}
		}
	}

	sortedPfx := make([]string, 0, len(prefixToPkg))
	for p := range prefixToPkg {
		sortedPfx = append(sortedPfx, p)
	}
	sort.Slice(sortedPfx, func(i, j int) bool {
		if len(sortedPfx[i]) != len(sortedPfx[j]) {
			return len(sortedPfx[i]) > len(sortedPfx[j])
		}
		return sortedPfx[i] < sortedPfx[j]
	})

	fileToPkg := map[string]int{}
	for _, r := range pkgFilesRows {
		pien, _ := strconv.Atoi(r["pkg_ien"])
		fnum := r["file_num"]
		if p, ok := pkgs[pien]; ok {
			if fi, fok := filesByNum[fnum]; fok {
				p.Files = append(p.Files, fi)
				if _, exists := fileToPkg[fnum]; !exists {
					fileToPkg[fnum] = pien
				}
			}
		}
	}

	// Link orphan FileMan files by global root prefix (e.g. ^TIU( -> TIU, ^MAG( -> MAG)
	glbRe := regexp.MustCompile(`^\^([A-Za-z%][A-Za-z0-9]*)`)
	for fnum, fi := range filesByNum {
		if _, mapped := fileToPkg[fnum]; mapped {
			continue
		}
		m := glbRe.FindStringSubmatch(fi.Global)
		if len(m) < 2 {
			continue
		}
		root := strings.ToUpper(m[1])
		for _, p := range sortedPfx {
			if len(p) >= 2 && strings.HasPrefix(root, p) {
				pien := prefixToPkg[p]
				pkgs[pien].Files = append(pkgs[pien].Files, fi)
				fileToPkg[fnum] = pien
				break
			}
		}
	}

	for _, r := range rpcsRows {
		rn := strings.ToUpper(r["name"])
		rtn := strings.ToUpper(r["routine"])
		for _, p := range sortedPfx {
			if p != "" && (strings.HasPrefix(rn, p) || strings.HasPrefix(rtn, p)) {
				pien := prefixToPkg[p]
				pkgs[pien].RPCs = append(pkgs[pien].RPCs, RPCInfo{
					IEN: r["ien"], Name: r["name"], Tag: r["tag"], Routine: r["routine"], Desc: r["desc"],
				})
				break
			}
		}
	}

	ddEdges := map[edge]int{}
	for _, r := range ptrsRows {
		sp, sok := fileToPkg[r["src_file"]]
		dp, dok := fileToPkg[r["dst_file"]]
		if sok && dok && sp != dp {
			ddEdges[edge{sp, dp}]++
		}
	}

	rtnCounts, callEdges := scanRoutinesParallel(*routinesDir, sortedPfx, prefixToPkg)
	totalRtns := 0
	for pien, cnt := range rtnCounts {
		if p, ok := pkgs[pien]; ok {
			p.RoutineCount = cnt
			totalRtns += cnt
		}
	}

	allDeps := map[int]map[int]bool{}
	domainDeps := map[int]map[int]bool{}
	revDeps := map[int]map[int]bool{}
	uniqueEdges := map[edge]bool{}
	addEdge := func(e edge) {
		uniqueEdges[e] = true
		if allDeps[e.u] == nil {
			allDeps[e.u] = map[int]bool{}
		}
		allDeps[e.u][e.v] = true
		if revDeps[e.v] == nil {
			revDeps[e.v] = map[int]bool{}
		}
		revDeps[e.v][e.u] = true
		if pkgs[e.u].Tier != "retire" && pkgs[e.v].Tier != "retire" {
			if domainDeps[e.u] == nil {
				domainDeps[e.u] = map[int]bool{}
			}
			domainDeps[e.u][e.v] = true
		}
	}
	for e := range ddEdges {
		addEdge(e)
	}
	for e := range callEdges {
		addEdge(e)
	}

	allNodes := make([]int, 0, len(pkgs))
	for pien := range pkgs {
		allNodes = append(allNodes, pien)
	}
	waves := computeWaves(allNodes, domainDeps)

	pkgList := make([]PackageNode, 0, len(pkgs))
	var sum GraphSummary
	sum.TotalFiles = len(filesByNum)
	sum.TotalRPCs = len(rpcsRows)
	sum.TotalDDPointerEdges = len(ddEdges)
	sum.TotalRoutineCallEdges = len(callEdges)
	sum.TotalEdges = len(uniqueEdges)
	sum.TotalRoutinesMapped = totalRtns

	for _, p := range pkgs {
		if p.Tier == "retire" {
			p.Wave = 0
		} else {
			p.Wave = waves[p.IEN] + 1
		}
		if len(p.Files) == 0 && len(p.RPCs) == 0 && p.RoutineCount == 0 && p.Tier != "retire" {
			p.Tier = "stub_retired"
			p.ParityStatus = "stub_retired"
			sum.ZeroFootprintStubs++
		} else {
			sum.ActivePackages++
		}
		switch p.Tier {
		case "tier1_clinical_spine":
			sum.Tier1ClinicalSpine++
		case "factory_wave":
			sum.FactoryWave++
		case "retire":
			sum.PlatformReplaced++
		}
		for d := range allDeps[p.IEN] {
			p.DependsOn = append(p.DependsOn, d)
		}
		sort.Ints(p.DependsOn)
		for _, d := range p.DependsOn {
			p.DependsOnResolved = append(p.DependsOnResolved, PkgRef{IEN: d, Prefix: pkgs[d].Prefix, Name: pkgs[d].Name})
		}
		for d := range revDeps[p.IEN] {
			p.DependedOnBy = append(p.DependedOnBy, d)
		}
		sort.Ints(p.DependedOnBy)
		for _, d := range p.DependedOnBy {
			p.DependedOnByRes = append(p.DependedOnByRes, PkgRef{IEN: d, Prefix: pkgs[d].Prefix, Name: pkgs[d].Name})
		}
		sort.Slice(p.Files, func(i, j int) bool { return p.Files[i].FileNum < p.Files[j].FileNum })
		pkgList = append(pkgList, *p)
	}
	sum.TotalPackages = len(pkgList)

	tierOrder := map[string]int{"tier1_clinical_spine": 0, "factory_wave": 1, "retire": 2, "stub_retired": 3}
	sort.Slice(pkgList, func(i, j int) bool {
		ti, tj := tierOrder[pkgList[i].Tier], tierOrder[pkgList[j].Tier]
		if ti != tj {
			return ti < tj
		}
		if pkgList[i].Wave != pkgList[j].Wave {
			return pkgList[i].Wave < pkgList[j].Wave
		}
		ri := len(pkgList[i].RPCs) + len(pkgList[i].Files)*2 + pkgList[i].RoutineCount/50
		rj := len(pkgList[j].RPCs) + len(pkgList[j].Files)*2 + pkgList[j].RoutineCount/50
		if ri != rj {
			return ri > rj
		}
		return pkgList[i].Prefix < pkgList[j].Prefix
	})

	_ = os.MkdirAll(filepath.Dir(*outPath), 0o755)
	b, _ := json.MarshalIndent(PackageGraph{Summary: sum, Packages: pkgList}, "", "  ")
	if err := os.WriteFile(*outPath, b, 0o644); err != nil {
		fmt.Fprintf(os.Stderr, "write failed: %v\n", err)
		os.Exit(1)
	}
	sb, _ := json.MarshalIndent(sum, "", "  ")
	fmt.Println(string(sb))
}
