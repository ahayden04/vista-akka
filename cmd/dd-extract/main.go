package main

import (
	"bufio"
	"encoding/json"
	"flag"
	"fmt"
	"os"
	"path/filepath"
	"regexp"
	"sort"
	"strconv"
	"strings"
)

type DDField struct {
	FieldNum    string   `json:"field_num"`
	Name        string   `json:"name"`
	JavaField   string   `json:"java_field"`
	JavaType    string   `json:"java_type"`
	FMType      string   `json:"fm_type"` // STRING, DATE_FM, NUMBER, SET_OF_CODES, POINTER, WORD_PROCESSING, MULTIPLE, COMPUTED
	TypeSpec    string   `json:"type_spec"`
	PointerFile string   `json:"pointer_file,omitempty"`
	Codes       []string `json:"codes,omitempty"`
	Node        string   `json:"node"`
	Piece       string   `json:"piece"`
	Subfile     string   `json:"subfile,omitempty"`
	Required    bool     `json:"required,omitempty"`
}

type DDFileSchema struct {
	FileNum     string    `json:"file_num"`
	Name        string    `json:"name"`
	Global      string    `json:"global"`
	RecordCount int       `json:"record_count"`
	PkgIEN      int       `json:"pkg_ien"`
	PkgPrefix   string    `json:"pkg_prefix"`
	Fields      []DDField `json:"fields"`
}

type DDSchemaCatalog struct {
	TotalFilesWithDD int                     `json:"total_files_with_dd"`
	TotalFields      int                     `json:"total_fields"`
	PackagesWithDD   int                     `json:"packages_with_dd"`
	Files            map[string]DDFileSchema `json:"files"`
}

type RPCParam struct {
	Name     string `json:"name"`
	Type     string `json:"type"` // 1=LITERAL, 2=LIST, 3=WORD_PROCESSING, 4=REFERENCE
	Required bool   `json:"required"`
	Seq      int    `json:"seq"`
}

type RPCEntry struct {
	IEN          string     `json:"ien"`
	Name         string     `json:"name"`
	Tag          string     `json:"tag"`
	Routine      string     `json:"routine"`
	ReturnType   string     `json:"return_type"` // 1=SINGLE VALUE, 2=ARRAY, 3=WORD PROCESSING, 4=GLOBAL ARRAY, 5=GLOBAL INSTANCE
	Availability string     `json:"availability"`
	Params       []RPCParam `json:"params,omitempty"`
	Desc         string     `json:"desc,omitempty"`
	Class        string     `json:"class"` // READ_QUERY, WRITE_MUTATION, KERNEL_SESSION_BOUND, MISSING_ROUTINE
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

type GraphFile struct {
	FileNum     string `json:"file_num"`
	Name        string `json:"name"`
	Global      string `json:"global"`
	RecordCount int    `json:"record_count"`
}
type GraphRPC struct {
	IEN     string `json:"ien"`
	Name    string `json:"name"`
	Tag     string `json:"tag"`
	Routine string `json:"routine"`
}
type GraphPkg struct {
	IEN    int         `json:"ien"`
	Name   string      `json:"name"`
	Prefix string      `json:"prefix"`
	Tier   string      `json:"tier"`
	Wave   int         `json:"wave"`
	Files  []GraphFile `json:"files"`
	RPCs   []GraphRPC  `json:"rpcs"`
}
type PackageGraph struct {
	Packages []GraphPkg `json:"packages"`
}

var nonAlnum = regexp.MustCompile(`[^a-zA-Z0-9]+`)
var ptrNumRe = regexp.MustCompile(`P([0-9.]+)`)
var javaReserved = map[string]bool{
	"abstract": true, "assert": true, "boolean": true, "break": true, "byte": true,
	"case": true, "catch": true, "char": true, "class": true, "const": true,
	"continue": true, "default": true, "do": true, "double": true, "else": true,
	"enum": true, "extends": true, "final": true, "finally": true, "float": true,
	"for": true, "goto": true, "if": true, "implements": true, "import": true,
	"instanceof": true, "int": true, "interface": true, "long": true, "native": true,
	"new": true, "package": true, "private": true, "protected": true, "public": true,
	"return": true, "short": true, "static": true, "strictfp": true, "super": true,
	"switch": true, "synchronized": true, "this": true, "throw": true, "throws": true,
	"transient": true, "try": true, "void": true, "volatile": true, "while": true,
	"record": true, "var": true, "yield": true, "sealed": true, "permits": true,
}

func toCamel(name string, fnum string) string {
	parts := nonAlnum.Split(strings.ToLower(strings.TrimSpace(name)), -1)
	var b strings.Builder
	for _, p := range parts {
		if p == "" {
			continue
		}
		if b.Len() == 0 {
			b.WriteString(p)
		} else {
			b.WriteString(strings.ToUpper(p[:1]) + p[1:])
		}
	}
	res := b.String()
	if res == "" || (res[0] >= '0' && res[0] <= '9') {
		res = "f" + strings.ReplaceAll(fnum, ".", "_") + "_" + res
	}
	if javaReserved[res] {
		res += "Val"
	}
	if len(res) > 42 {
		res = res[:42]
	}
	return res
}

func parseFMType(spec, p3, sub string, isWP bool) (fmType, javaType, ptrFile string, codes []string, req bool) {
	req = strings.Contains(spec, "R")
	if isWP {
		return "WORD_PROCESSING", "List<String>", "", nil, req
	}
	if sub != "" {
		return "MULTIPLE", "List<String>", "", nil, req
	}
	if strings.Contains(spec, "C") {
		return "COMPUTED", "String", "", nil, req
	}
	if strings.Contains(spec, "P") {
		if m := ptrNumRe.FindStringSubmatch(spec); len(m) > 1 {
			ptrFile = m[1]
		}
		return "POINTER", "String", ptrFile, nil, req
	}
	if strings.Contains(spec, "V") {
		return "POINTER", "String", "VARIABLE", nil, req
	}
	if strings.Contains(spec, "D") {
		return "DATE_FM", "String", "", nil, req
	}
	if strings.Contains(spec, "N") {
		return "NUMBER", "Double", "", nil, req
	}
	if strings.Contains(spec, "S") {
		for _, tok := range strings.Split(p3, ";") {
			tok = strings.TrimSpace(tok)
			if tok != "" {
				codes = append(codes, tok)
			}
		}
		return "SET_OF_CODES", "String", "", codes, req
	}
	return "STRING", "String", "", nil, req
}

func extractMumpsEntrypoint(routinesDir, routine, tag string) (string, bool) {
	if routine == "" {
		return "", false
	}
	path := filepath.Join(routinesDir, routine+".m")
	data, err := os.ReadFile(path)
	if err != nil {
		return "", false
	}
	lines := strings.Split(strings.ReplaceAll(string(data), "\r\n", "\n"), "\n")
	startIdx := -1
	if tag == "" {
		startIdx = 0
	} else {
		for i, ln := range lines {
			if len(ln) == 0 || ln[0] == ' ' || ln[0] == '\t' || ln[0] == ';' {
				continue
			}
			// Label starts at column 0, ends at space, tab, '(', or ';'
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
		// Fall back to header + first 45 lines so LLM still sees routine context
		limit := min(45, len(lines))
		return strings.Join(lines[:limit], "\n"), true
	}

	var out []string
	// Include line 0 header comment for package/ICR context
	if startIdx > 0 && len(lines) > 0 {
		out = append(out, lines[0])
	}
	// Capture entry tag + body until next unrelated top-level entry or 90 lines max
	for i := startIdx; i < len(lines) && len(out) < 95; i++ {
		ln := lines[i]
		if i > startIdx && len(ln) > 0 && ln[0] != ' ' && ln[0] != '\t' && ln[0] != ';' {
			// Stop after hitting a second top-level label if we already saw a QUIT
			if len(out) > 4 {
				prev := strings.TrimSpace(lines[i-1])
				if prev == "Q" || prev == "QUIT" || strings.HasPrefix(prev, "Q ") || strings.HasPrefix(prev, "QUIT ") || prev == ";" || prev == "" {
					break
				}
			}
		}
		out = append(out, ln)
	}
	return strings.Join(out, "\n"), true
}

var writePatterns = regexp.MustCompile(`(?i)\b(FILE\^DIE|UPDATE\^DIE|WP\^DIE|NEW|SAVE|ADD|CREATE|DELETE|DEL|EDIT|UPDATE|SET|PUT|SIGN|LOCK|UNLOCK|POST|CANCEL|DISCONTINUE|SEND|VERIFY|APPROVE|REJECT|CLOSE|FILING|KILL\s+\^)\b`)
var kernelPatterns = regexp.MustCompile(`(?i)(XUS|XWB|XUP|XPAR|XUSER|DEVICE|TASKMAN|DUZ\(2\)|%ZIS|HFS|BROKER|SIGNON|AVCODE|CCOW|INTRO|SPLASH)`)

func classifyRPC(name, tag, rtn, src string, found bool) string {
	if !found {
		return "MISSING_ROUTINE"
	}
	upperName := strings.ToUpper(name + " " + tag + " " + rtn)
	if kernelPatterns.MatchString(upperName) || strings.Contains(src, "^%ZIS") || strings.Contains(src, "XUSRB") {
		return "KERNEL_SESSION_BOUND"
	}
	// Check explicit global mutations or FileMan filing calls in extracted MUMPS body
	if strings.Contains(src, "FILE^DIE") || strings.Contains(src, "UPDATE^DIE") || strings.Contains(src, "^DIK") ||
		strings.Contains(src, "FILE^DICN") || writePatterns.MatchString(name) {
		return "WRITE_MUTATION"
	}
	return "READ_QUERY"
}

func main() {
	ddTSV := flag.String("dd", "/tmp/dd_extract/dd_fields.tsv", "Path to dd_fields.tsv")
	rpcTSV := flag.String("rpc", "/tmp/dd_extract/rpc_meta.tsv", "Path to rpc_meta.tsv")
	graphPath := flag.String("graph", "/tmp/dd_extract/package_graph.json", "Path to package_graph.json")
	routinesDir := flag.String("routines", "/home/vehu/r", "Path to VistA MUMPS routines dir")
	outDD := flag.String("out-dd", "/tmp/dd_extract/dd_schemas.json", "Output dd_schemas.json")
	outRPC := flag.String("out-rpc", "/tmp/dd_extract/rpc_catalog.json", "Output rpc_catalog.json")
	flag.Parse()

	gb, err := os.ReadFile(*graphPath)
	if err != nil {
		fmt.Fprintf(os.Stderr, "read graph: %v\n", err)
		os.Exit(1)
	}
	var graph PackageGraph
	if err := json.Unmarshal(gb, &graph); err != nil {
		fmt.Fprintf(os.Stderr, "parse graph: %v\n", err)
		os.Exit(1)
	}

	// Build file -> package ownership list & metadata
	fileMeta := map[string]GraphFile{}
	rpcOwner := map[string]GraphPkg{}
	for _, p := range graph.Packages {
		for _, f := range p.Files {
			fileMeta[f.FileNum] = f
		}
		for _, r := range p.RPCs {
			rpcOwner[r.IEN] = p
		}
	}

	// 1. Parse dd_fields.tsv for EVERY FileMan file in ^DIC
	ddCat := DDSchemaCatalog{Files: map[string]DDFileSchema{}}
	usedFieldNames := map[string]map[string]int{}

	f1, err := os.Open(*ddTSV)
	if err != nil {
		fmt.Fprintf(os.Stderr, "open dd tsv: %v\n", err)
		os.Exit(1)
	}
	sc1 := bufio.NewScanner(f1)
	sc1.Buffer(make([]byte, 1024*1024), 4*1024*1024)
	first := true
	for sc1.Scan() {
		if first {
			first = false
			continue
		}
		cols := strings.Split(sc1.Text(), "\t")
		if len(cols) < 9 {
			continue
		}
		fnum, fldNum, fname, spec, p3, node, piece, sub, wpStr := cols[0], cols[1], cols[2], cols[3], cols[4], cols[5], cols[6], cols[7], cols[8]
		fm, known := fileMeta[fnum]
		if !known {
			continue
		}
		schema, exists := ddCat.Files[fnum]
		if !exists {
			schema = DDFileSchema{
				FileNum:     fnum,
				Name:        fm.Name,
				Global:      fm.Global,
				RecordCount: fm.RecordCount,
			}
			usedFieldNames[fnum] = map[string]int{}
		}
		fmType, javaType, ptrFile, codes, req := parseFMType(spec, p3, sub, wpStr == "1")
		jField := toCamel(fname, fldNum)
		if cnt := usedFieldNames[fnum][jField]; cnt > 0 {
			usedFieldNames[fnum][jField] = cnt + 1
			jField = fmt.Sprintf("%s%d", jField, cnt+1)
		} else {
			usedFieldNames[fnum][jField] = 1
		}
		schema.Fields = append(schema.Fields, DDField{
			FieldNum:    fldNum,
			Name:        fname,
			JavaField:   jField,
			JavaType:    javaType,
			FMType:      fmType,
			TypeSpec:    spec,
			PointerFile: ptrFile,
			Codes:       codes,
			Node:        node,
			Piece:       piece,
			Subfile:     sub,
			Required:    req,
		})
		ddCat.Files[fnum] = schema
		ddCat.TotalFields++
	}
	f1.Close()
	ddCat.TotalFilesWithDD = len(ddCat.Files)
	pkgWithDD := 0
	for _, p := range graph.Packages {
		has := false
		for _, f := range p.Files {
			if _, ok := ddCat.Files[f.FileNum]; ok {
				has = true
				break
			}
		}
		if has {
			pkgWithDD++
		}
	}
	ddCat.PackagesWithDD = pkgWithDD

	// 2. Parse rpc_meta.tsv + extract real MUMPS routine source from /home/vehu/r/
	pkgRPCMap := map[int]*PackageRPCSummary{}
	f2, err := os.Open(*rpcTSV)
	if err != nil {
		fmt.Fprintf(os.Stderr, "open rpc tsv: %v\n", err)
		os.Exit(1)
	}
	sc2 := bufio.NewScanner(f2)
	sc2.Buffer(make([]byte, 1024*1024), 4*1024*1024)
	first = true
	rpcCat := RPCCatalog{}
	for sc2.Scan() {
		if first {
			first = false
			continue
		}
		cols := strings.Split(sc2.Text(), "\t")
		if len(cols) < 8 {
			continue
		}
		ien, name, tag, rtn, rtyp, avail, plist, desc := cols[0], cols[1], cols[2], cols[3], cols[4], cols[5], cols[6], cols[7]
		owner, owned := rpcOwner[ien]
		if !owned {
			continue
		}
		ps, ok := pkgRPCMap[owner.IEN]
		if !ok {
			ps = &PackageRPCSummary{
				PkgIEN: owner.IEN,
				Prefix: owner.Prefix,
				Name:   owner.Name,
				Tier:   owner.Tier,
				Wave:   owner.Wave,
			}
			pkgRPCMap[owner.IEN] = ps
		}

		var params []RPCParam
		if plist != "" {
			for _, item := range strings.Split(plist, "|") {
				pp := strings.Split(item, ":")
				if len(pp) >= 4 {
					seq, _ := strconv.Atoi(pp[3])
					params = append(params, RPCParam{
						Name:     pp[0],
						Type:     pp[1],
						Required: pp[2] == "1",
						Seq:      seq,
					})
				}
			}
		}
		src, found := extractMumpsEntrypoint(*routinesDir, rtn, tag)
		cls := classifyRPC(name, tag, rtn, src, found)
		srcLines := 0
		if src != "" {
			srcLines = strings.Count(src, "\n") + 1
		}
		ps.RPCs = append(ps.RPCs, RPCEntry{
			IEN:          ien,
			Name:         name,
			Tag:          tag,
			Routine:      rtn,
			ReturnType:   rtyp,
			Availability: avail,
			Params:       params,
			Desc:         desc,
			Class:        cls,
			RoutineFound: found,
			SourceLines:  srcLines,
			MumpsSource:  src,
		})
		ps.TotalRPCs++
		rpcCat.TotalRPCs++
		switch cls {
		case "READ_QUERY":
			ps.ReadQueries++
			rpcCat.ReadQueries++
		case "WRITE_MUTATION":
			ps.WriteMutations++
			rpcCat.WriteMutations++
		case "KERNEL_SESSION_BOUND":
			ps.KernelBound++
			rpcCat.KernelBound++
		case "MISSING_ROUTINE":
			ps.MissingRoutine++
			rpcCat.MissingRoutine++
		}
	}
	f2.Close()

	for _, ps := range pkgRPCMap {
		sort.Slice(ps.RPCs, func(i, j int) bool { return ps.RPCs[i].Name < ps.RPCs[j].Name })
		rpcCat.Packages = append(rpcCat.Packages, *ps)
	}
	sort.Slice(rpcCat.Packages, func(i, j int) bool {
		if rpcCat.Packages[i].TotalRPCs != rpcCat.Packages[j].TotalRPCs {
			return rpcCat.Packages[i].TotalRPCs > rpcCat.Packages[j].TotalRPCs
		}
		return rpcCat.Packages[i].Prefix < rpcCat.Packages[j].Prefix
	})
	rpcCat.TotalPackages = len(rpcCat.Packages)
	for i := 0; i < min(15, len(rpcCat.Packages)); i++ {
		rpcCat.Top15RPCCount += rpcCat.Packages[i].TotalRPCs
	}

	bDD, _ := json.Marshal(ddCat)
	if err := os.WriteFile(*outDD, bDD, 0o644); err != nil {
		fmt.Fprintf(os.Stderr, "write dd json: %v\n", err)
		os.Exit(1)
	}
	bRPC, _ := json.Marshal(rpcCat)
	if err := os.WriteFile(*outRPC, bRPC, 0o644); err != nil {
		fmt.Fprintf(os.Stderr, "write rpc json: %v\n", err)
		os.Exit(1)
	}

	fmt.Printf("[dd-extract] ^DD Schemas: %d packages, %d FileMan files, %d real ^DD fields -> %s\n",
		ddCat.PackagesWithDD, ddCat.TotalFilesWithDD, ddCat.TotalFields, *outDD)
	fmt.Printf("[dd-extract] RPC Catalog: %d packages, %d RPCs (top15=%d [%.1f%%], read=%d, write=%d, kernel=%d, missing=%d) -> %s\n",
		rpcCat.TotalPackages, rpcCat.TotalRPCs, rpcCat.Top15RPCCount,
		100.0*float64(rpcCat.Top15RPCCount)/float64(max(1, rpcCat.TotalRPCs)),
		rpcCat.ReadQueries, rpcCat.WriteMutations, rpcCat.KernelBound, rpcCat.MissingRoutine, *outRPC)
	fmt.Println("[dd-extract] Top 15 RPC-bearing packages:")
	for i := 0; i < min(15, len(rpcCat.Packages)); i++ {
		p := rpcCat.Packages[i]
		fmt.Printf("  %2d. %-6s %-36s total=%4d (read=%4d write=%3d kernel=%3d missing=%2d) tier=%s\n",
			i+1, p.Prefix, p.Name, p.TotalRPCs, p.ReadQueries, p.WriteMutations, p.KernelBound, p.MissingRoutine, p.Tier)
	}
}
