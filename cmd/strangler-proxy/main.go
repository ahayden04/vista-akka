package main

import (
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"log"
	"net/http"
	"net/http/httputil"
	"net/url"
	"os"
	"sort"
	"strings"
	"sync"
	"time"

	"github.com/ahayden04/vista-akka/internal/vista"
)

type ModeStats struct {
	ShadowCalls  int `json:"shadow_calls"`
	Matched      int `json:"matched"`
	Diffs        int `json:"diffs"`
	CutoverCalls int `json:"cutover_calls"`
	LegacyCalls  int `json:"legacy_calls"`
}

type ParityEvent struct {
	Timestamp string            `json:"ts"`
	Package   string            `json:"package"`
	Site      string            `json:"site"`
	Resource  string            `json:"resource"`
	DFN       string            `json:"dfn,omitempty"`
	Matched   bool              `json:"matched"`
	DiffCount int               `json:"diff_count"`
	Diffs     []vista.DiffField `json:"diffs,omitempty"`
	AkkaOK    bool              `json:"akka_ok"`
}

type cachedSite struct {
	at   time.Time
	snap *vista.SiteSnapshot
}

var (
	localPodman bool
	akkaBaseURL string
	proxyAddr   string

	mu       sync.RWMutex
	pkgModes = map[string]string{
		"DG":   "LEGACY",
		"MPIF": "LEGACY",
		"GMRA": "LEGACY",
		"GMRV": "LEGACY",
		"LR":   "LEGACY",
		"PSO":  "LEGACY",
		"OR":   "LEGACY",
		"TIU":  "LEGACY",
	}
	stats = map[string]*ModeStats{}
	events = []ParityEvent{}
	cache  = map[string]cachedSite{}

	resourceToPkg = map[string]string{
		"patients":    "DG",
		"allergies":   "GMRA",
		"vitals":      "GMRV",
		"medications": "PSO",
		"labs":        "LR",
		"orders":      "OR",
		"notes":       "TIU",
	}

	pkgToResource = map[string]string{
		"DG":   "patients",
		"GMRA": "allergies",
		"GMRV": "vitals",
		"PSO":  "medications",
		"LR":   "labs",
		"OR":   "orders",
		"TIU":  "notes",
	}

	rollbackFence = map[string]bool{}
)

func init() {
	for pkg := range pkgModes {
		stats[pkg] = &ModeStats{}
	}
}

func getSiteSnapshot(site string, force bool) (*vista.SiteSnapshot, error) {
	mu.RLock()
	c, ok := cache[site]
	mu.RUnlock()
	if ok && !force && time.Since(c.at) < 5*time.Second {
		return c.snap, nil
	}
	snap, err := vista.SnapshotSite(site, localPodman)
	if err != nil {
		return nil, err
	}
	mu.Lock()
	cache[site] = cachedSite{at: time.Now(), snap: snap}
	mu.Unlock()
	return snap, nil
}

func filterResource(snap *vista.SiteSnapshot, resource, dfn string) any {
	switch resource {
	case "patients":
		if dfn == "" {
			return snap.Patients
		}
		out := []vista.Patient{}
		for _, x := range snap.Patients {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "allergies":
		if dfn == "" {
			return snap.Allergies
		}
		out := []vista.Allergy{}
		for _, x := range snap.Allergies {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "vitals":
		if dfn == "" {
			return snap.Vitals
		}
		out := []vista.Vital{}
		for _, x := range snap.Vitals {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "medications":
		if dfn == "" {
			return snap.Medications
		}
		out := []vista.Medication{}
		for _, x := range snap.Medications {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "labs":
		if dfn == "" {
			return snap.Labs
		}
		out := []vista.Lab{}
		for _, x := range snap.Labs {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "orders":
		if dfn == "" {
			return snap.Orders
		}
		out := []vista.Order{}
		for _, x := range snap.Orders {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	case "notes":
		if dfn == "" {
			return snap.Notes
		}
		out := []vista.Note{}
		for _, x := range snap.Notes {
			if x.DFN == dfn {
				out = append(out, x)
			}
		}
		return out
	default:
		return []any{}
	}
}

func callAkka(path string) (bool, any) {
	client := &http.Client{Timeout: 4 * time.Second}
	u := strings.TrimRight(akkaBaseURL, "/") + path
	resp, err := client.Get(u)
	if err != nil {
		return false, map[string]any{"error": err.Error(), "url": u}
	}
	defer resp.Body.Close()
	body, _ := io.ReadAll(resp.Body)
	if resp.StatusCode >= 400 {
		return false, map[string]any{"status": resp.StatusCode, "body": string(body)}
	}
	var parsed any
	if err := json.Unmarshal(body, &parsed); err != nil {
		return false, map[string]any{"error": err.Error(), "raw": string(body)}
	}
	return true, parsed
}

func writeJSON(w http.ResponseWriter, code int, v any) {
	w.Header().Set("Content-Type", "application/json")
	w.Header().Set("Access-Control-Allow-Origin", "*")
	w.Header().Set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
	w.Header().Set("Access-Control-Allow-Headers", "Content-Type, Authorization, traceparent")
	w.Header().Set("Access-Control-Expose-Headers", "X-Traceparent, X-Proxy-Latency-Ms")
	w.WriteHeader(code)
	_ = json.NewEncoder(w).Encode(v)
}

func routeRead(pkg, site, resource, dfn string) (int, map[string]any) {
	mu.RLock()
	mode := pkgModes[pkg]
	if mode == "" {
		mode = "LEGACY"
	}
	mu.RUnlock()

	t0 := time.Now()
	akkaPath := fmt.Sprintf("/api/%s/%s/%s", strings.ToLower(pkg), site, resource)
	if dfn != "" {
		akkaPath += "?dfn=" + url.QueryEscape(dfn)
	}

	ensureStat := func() *ModeStats {
		st, ok := stats[pkg]
		if !ok {
			st = &ModeStats{}
			stats[pkg] = st
		}
		return st
	}

	switch mode {
	case "LEGACY":
		snap, err := getSiteSnapshot(site, false)
		if err != nil {
			return 502, map[string]any{"error": err.Error()}
		}
		data := filterResource(snap, resource, dfn)
		mu.Lock()
		ensureStat().LegacyCalls++
		mu.Unlock()
		return 200, map[string]any{
			"mode":       "LEGACY",
			"source":     "vista:" + site,
			"package":    pkg,
			"latency_ms": float64(time.Since(t0).Microseconds()) / 1000.0,
			"data":       data,
		}

	case "SHADOW":
		var (
			snap     *vista.SiteSnapshot
			vistaErr error
			akkaOK   bool
			akkaData any
			wg       sync.WaitGroup
		)
		wg.Add(2)
		go func() { defer wg.Done(); snap, vistaErr = getSiteSnapshot(site, false) }()
		go func() { defer wg.Done(); akkaOK, akkaData = callAkka(akkaPath) }()
		wg.Wait()
		if vistaErr != nil {
			return 502, map[string]any{"error": vistaErr.Error()}
		}
		vistaData := filterResource(snap, resource, dfn)
		var diff vista.ParityResult
		if akkaOK {
			diff = vista.DiffPayloads(vistaData, akkaData)
		} else {
			diff = vista.ParityResult{Matched: false, Diffs: []vista.DiffField{{Field: "$akka", Vista: "reachable", Akka: akkaData}}}
		}
		evt := ParityEvent{
			Timestamp: time.Now().UTC().Format(time.RFC3339),
			Package:   pkg,
			Site:      site,
			Resource:  resource,
			DFN:       dfn,
			Matched:   diff.Matched,
			DiffCount: len(diff.Diffs),
			Diffs:     diff.Diffs,
			AkkaOK:    akkaOK,
		}
		mu.Lock()
		st := ensureStat()
		st.ShadowCalls++
		if diff.Matched {
			st.Matched++
		} else {
			st.Diffs++
		}
		events = append([]ParityEvent{evt}, events...)
		if len(events) > 200 {
			events = events[:200]
		}
		mu.Unlock()
		return 200, map[string]any{
			"mode":           "SHADOW",
			"source":         fmt.Sprintf("vista:%s (authoritative) + akka (shadow)", site),
			"package":        pkg,
			"parity_matched": diff.Matched,
			"diff_count":     len(diff.Diffs),
			"diffs":          diff.Diffs,
			"latency_ms":     float64(time.Since(t0).Microseconds()) / 1000.0,
			"data":           vistaData,
		}

	default: // CUTOVER
		akkaOK, akkaData := callAkka(akkaPath)
		mu.Lock()
		ensureStat().CutoverCalls++
		mu.Unlock()
		if !akkaOK {
			return 503, map[string]any{
				"mode":       "CUTOVER_DEGRADED",
				"source":     "akka (unreachable)",
				"package":    pkg,
				"error":      akkaData,
				"latency_ms": float64(time.Since(t0).Microseconds()) / 1000.0,
			}
		}
		return 200, map[string]any{
			"mode":       "CUTOVER",
			"source":     "akka (system_of_record)",
			"package":    pkg,
			"latency_ms": float64(time.Since(t0).Microseconds()) / 1000.0,
			"data":       akkaData,
		}
	}
}

func main() {
	var docsDir, xwbListen, xwbUpstream string
	flag.BoolVar(&localPodman, "local-podman", false, "Run podman locally (true when running on vista-node)")
	flag.StringVar(&akkaBaseURL, "akka", envOr("AKKA_BASE_URL", "http://127.0.0.1:9000"), "Akka platform base URL")
	flag.StringVar(&proxyAddr, "listen", envOr("STRANGLER_ADDR", "127.0.0.1:8095"), "HTTP listen address")
	flag.StringVar(&docsDir, "docs", envOr("DOCS_DIR", ""), "Optional static docs/site directory to serve at /docs/")
	flag.StringVar(&xwbListen, "xwb-listen", envOr("XWB_LISTEN_ADDR", "127.0.0.1:9435"), "Binary [XWB] VistA RPC Broker TCP proxy listen address")
	flag.StringVar(&xwbUpstream, "xwb-upstream", envOr("XWB_UPSTREAM_ADDR", "127.0.0.1:9431"), "Legacy va-east [XWB] RPC Broker TCP address")
	flag.Parse()

	if xwbListen != "" {
		go startXwbTcpProxy(xwbListen, xwbUpstream)
	}

	mux := http.NewServeMux()
	// Reverse proxy /akka/* -> Akka SDK 3.7.3 with CORS + W3C traceparent waterfall headers
	if targetURL, err := url.Parse(akkaBaseURL); err == nil {
		rp := httputil.NewSingleHostReverseProxy(targetURL)
		rp.ModifyResponse = func(resp *http.Response) error {
			resp.Header.Set("Access-Control-Allow-Origin", "*")
			resp.Header.Set("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS")
			resp.Header.Set("Access-Control-Allow-Headers", "Content-Type, Authorization, traceparent")
			resp.Header.Set("Access-Control-Expose-Headers", "X-Traceparent, X-Proxy-Latency-Ms")
			return nil
		}
		mux.HandleFunc("/akka/", func(w http.ResponseWriter, r *http.Request) {
			if r.Method == http.MethodOptions {
				writeJSON(w, 200, map[string]bool{"ok": true})
				return
			}
			// Enforce rollback fence: reject cutover clinical mutations while a package is draining back to LEGACY/SHADOW
			if r.Method == http.MethodPost && strings.HasPrefix(r.URL.Path, "/akka/api/clinical/") {
				for res, p := range resourceToPkg {
					if strings.HasSuffix(r.URL.Path, "/"+res) {
						mu.RLock()
						fenced := rollbackFence[p]
						mu.RUnlock()
						if fenced {
							writeJSON(w, 503, map[string]any{
								"error":   "ROLLBACK_FENCE_ACTIVE",
								"package": p,
								"message": "Package is draining Akka->VistA rollback delta; retry after fence clears",
							})
							return
						}
					}
				}
			}
			t0 := time.Now()
			tp := newTraceparent(r.Header.Get("traceparent"))
			r.Header.Set("traceparent", tp)
			w.Header().Set("X-Traceparent", tp)
			r.URL.Path = strings.TrimPrefix(r.URL.Path, "/akka")
			if r.URL.Path == "" {
				r.URL.Path = "/"
			}
			rp.ServeHTTP(w, r)
			w.Header().Set("X-Proxy-Latency-Ms", fmt.Sprintf("%.2f", float64(time.Since(t0).Microseconds())/1000.0))
		})
	}
	if docsDir != "" {
		mux.Handle("/docs/", http.StripPrefix("/docs/", http.FileServer(http.Dir(docsDir))))
	}
	mux.HandleFunc("/health", func(w http.ResponseWriter, r *http.Request) {
		writeJSON(w, 200, map[string]any{"status": "ok", "hospitals": vista.Hospitals, "akka": akkaBaseURL, "local_podman": localPodman})
	})
	mux.HandleFunc("/api/hospitals", func(w http.ResponseWriter, r *http.Request) {
		writeJSON(w, 200, map[string]any{"hospitals": vista.Hospitals})
	})
	mux.HandleFunc("/api/snapshot/", func(w http.ResponseWriter, r *http.Request) {
		site := strings.TrimPrefix(r.URL.Path, "/api/snapshot/")
		snap, err := getSiteSnapshot(site, r.URL.Query().Get("fresh") == "1")
		if err != nil {
			writeJSON(w, 502, map[string]any{"error": err.Error()})
			return
		}
		writeJSON(w, 200, snap)
	})
	mux.HandleFunc("/api/modes", func(w http.ResponseWriter, r *http.Request) {
		if r.Method == http.MethodOptions {
			writeJSON(w, 200, map[string]bool{"ok": true})
			return
		}
		mu.RLock()
		defer mu.RUnlock()
		writeJSON(w, 200, map[string]any{"modes": pkgModes, "stats": stats})
	})
	mux.HandleFunc("/api/modes/", func(w http.ResponseWriter, r *http.Request) {
		if r.Method == http.MethodOptions {
			writeJSON(w, 200, map[string]bool{"ok": true})
			return
		}
		if r.Method != http.MethodPost {
			writeJSON(w, 405, map[string]string{"error": "POST required"})
			return
		}
		if code, _, msg := verifyStranglerJWT(r, "STRANGLER_OPERATOR"); code != 200 {
			writeJSON(w, code, map[string]string{"error": msg})
			return
		}
		tail := strings.Trim(strings.TrimPrefix(r.URL.Path, "/api/modes/"), "/")
		if strings.HasSuffix(strings.ToLower(tail), "/rollback") {
			pkg := strings.ToUpper(strings.TrimSuffix(tail, "/rollback"))
			pkg = strings.ToUpper(strings.TrimSuffix(pkg, "/ROLLBACK"))
			handlePackageRollback(w, r, pkg)
			return
		}
		pkg := strings.ToUpper(tail)
		var body struct {
			Mode string `json:"mode"`
		}
		if err := json.NewDecoder(r.Body).Decode(&body); err != nil {
			writeJSON(w, 400, map[string]string{"error": err.Error()})
			return
		}
		mode := strings.ToUpper(body.Mode)
		if mode != "LEGACY" && mode != "SHADOW" && mode != "CUTOVER" {
			writeJSON(w, 400, map[string]string{"error": "mode must be LEGACY, SHADOW, or CUTOVER"})
			return
		}
		mu.Lock()
		pkgModes[pkg] = mode
		if _, ok := stats[pkg]; !ok {
			stats[pkg] = &ModeStats{}
		}
		mu.Unlock()
		writeJSON(w, 200, map[string]string{"package": pkg, "mode": mode})
	})
	mux.HandleFunc("/metrics", renderPrometheusMetrics)
	mux.HandleFunc("/api/xwb/events", func(w http.ResponseWriter, r *http.Request) {
		xwbMu.RLock()
		defer xwbMu.RUnlock()
		writeJSON(w, 200, map[string]any{"listen": xwbListen, "stats": xwbStats, "events": xwbEvents})
	})
	mux.HandleFunc("/api/rpc/shadow-compare", func(w http.ResponseWriter, r *http.Request) {
		if r.Method == http.MethodOptions {
			writeJSON(w, 200, map[string]bool{"ok": true})
			return
		}
		if r.Method != http.MethodPost {
			writeJSON(w, 405, map[string]string{"error": "POST required"})
			return
		}
		var req struct {
			RPCName    string   `json:"rpcName"`
			Tag        string   `json:"tag"`
			Routine    string   `json:"routine"`
			ReturnType string   `json:"returnType"`
			Args       []string `json:"args"`
		}
		if err := json.NewDecoder(r.Body).Decode(&req); err != nil {
			writeJSON(w, 400, map[string]string{"error": err.Error()})
			return
		}
		tp := newTraceparent(r.Header.Get("traceparent"))
		w.Header().Set("X-Traceparent", tp)
		var (
			akkaOK, vistaOK       bool
			akkaLines, vistaLines []string
			akkaMs, vistaMs       float64
			execTier              string
			tailTrace             map[string]any
			wg                    sync.WaitGroup
		)
		wg.Add(2)
		go func() {
			defer wg.Done()
			akkaOK, akkaLines, akkaMs, execTier, tailTrace = callAkkaRpcShadowFull(req.RPCName, req.Args, tp)
		}()
		go func() { defer wg.Done(); vistaOK, vistaLines, vistaMs = callVistaRpcLive(req.Tag, req.Routine, req.ReturnType, req.Args) }()
		wg.Wait()
		matched := akkaOK && vistaOK && strings.Join(akkaLines, "\n") == strings.Join(vistaLines, "\n")
		respMap := map[string]any{
			"rpcName":        req.RPCName,
			"args":           req.Args,
			"execution_tier": execTier,
			"akka_ok":        akkaOK,
			"akka_lines":     akkaLines,
			"akka_ms":        akkaMs,
			"vista_ok":       vistaOK,
			"vista_lines":    vistaLines,
			"vista_ms":       vistaMs,
			"matched":        matched,
			"traceparent":    tp,
		}
		if tailTrace != nil {
			respMap["trace"] = tailTrace
		}
		writeJSON(w, 200, respMap)
	})
	mux.HandleFunc("/api/parity/events", func(w http.ResponseWriter, r *http.Request) {
		mu.RLock()
		defer mu.RUnlock()
		writeJSON(w, 200, map[string]any{"events": events})
	})
	mux.HandleFunc("/api/wire/probe", func(w http.ResponseWriter, r *http.Request) {
		sites := []string{"va-east", "va-west", "va-south", "ihs-navajo"}
		out := make([]vista.WireProbeResult, 0, len(sites))
		for _, s := range sites {
			out = append(out, vista.ProbeWireProtocols(s, localPodman))
		}
		writeJSON(w, 200, map[string]any{"probes": out, "ts": time.Now().UTC().Format(time.RFC3339)})
	})
	mux.HandleFunc("/api/wire/writeback-allergy", func(w http.ResponseWriter, r *http.Request) {
		if r.Method == http.MethodOptions {
			writeJSON(w, 200, map[string]bool{"ok": true})
			return
		}
		if r.Method != http.MethodPost {
			writeJSON(w, 405, map[string]string{"error": "POST required"})
			return
		}
		if code, _, errMsg := verifyStranglerJWT(r, "CLINICIAN", "STRANGLER_OPERATOR"); code != 200 {
			writeJSON(w, code, map[string]string{"error": errMsg})
			return
		}
		var req struct {
			Site        string `json:"site"`
			DFN         string `json:"dfn"`
			PatientName string `json:"patient_name"`
			Reactant    string `json:"reactant"`
			Severity    string `json:"severity"`
			Symptom     string `json:"symptom"`
		}
		if err := json.NewDecoder(r.Body).Decode(&req); err != nil {
			writeJSON(w, 400, map[string]string{"error": err.Error()})
			return
		}
		h, ok := vista.Hospitals[req.Site]
		if !ok {
			writeJSON(w, 404, map[string]string{"error": "unknown site"})
			return
		}
		ien := fmt.Sprintf("%d", 8500+time.Now().Unix()%900)
		hl7 := vista.BuildHL7AllergyAdt(h.Station, req.DFN, req.PatientName, req.Reactant, req.Severity, req.Symptom)
		err := vista.WriteAllergyToVista(req.Site, localPodman, ien, req.DFN, req.Reactant, req.Severity, req.Symptom)
		if err != nil {
			writeJSON(w, 502, map[string]any{"error": err.Error(), "hl7_frame": hl7})
			return
		}
		// Invalidate site cache so immediate reads see the write-back
		mu.Lock()
		delete(cache, req.Site)
		mu.Unlock()
		writeJSON(w, 200, map[string]any{
			"status":           "WRITEBACK_COMMITTED",
			"site":             req.Site,
			"station":          h.Station,
			"fileman_citation": fmt.Sprintf("%s Station %s ^GMR(120.8,%s)", req.Site, h.Station, ien),
			"hl7_v2_message":   hl7,
		})
	})
	mux.HandleFunc("/api/hospitals/", func(w http.ResponseWriter, r *http.Request) {
		parts := strings.Split(strings.Trim(strings.TrimPrefix(r.URL.Path, "/api/hospitals/"), "/"), "/")
		if len(parts) != 2 {
			writeJSON(w, 404, map[string]string{"error": "expected /api/hospitals/<site>/<resource>"})
			return
		}
		site, resource := parts[0], parts[1]
		if _, ok := vista.Hospitals[site]; !ok {
			writeJSON(w, 404, map[string]string{"error": "unknown site " + site})
			return
		}
		pkg, ok := resourceToPkg[resource]
		if !ok {
			writeJSON(w, 404, map[string]string{"error": "unknown resource " + resource})
			return
		}
		code, resp := routeRead(pkg, site, resource, r.URL.Query().Get("dfn"))
		writeJSON(w, code, resp)
	})

	srv := &http.Server{
		Addr:              proxyAddr,
		Handler:           mux,
		ReadHeaderTimeout: 10 * time.Second,
		ReadTimeout:       30 * time.Second,
		WriteTimeout:      120 * time.Second,
		IdleTimeout:       60 * time.Second,
	}
	log.Printf("[strangler-proxy] Go gateway listening on %s (akka=%s, localPodman=%v)", proxyAddr, akkaBaseURL, localPodman)
	log.Fatal(srv.ListenAndServe())
}

func handlePackageRollback(w http.ResponseWriter, r *http.Request, pkg string) {
	t0 := time.Now()
	resource, ok := pkgToResource[pkg]
	if !ok || (pkg != "GMRA" && pkg != "GMRV" && pkg != "OR") {
		writeJSON(w, 400, map[string]string{"error": "fenced rollback supports GMRA, GMRV, or OR (got " + pkg + ")"})
		return
	}
	var req struct {
		Site       string `json:"site"`
		DFN        string `json:"dfn"`
		TargetMode string `json:"target_mode"`
	}
	_ = json.NewDecoder(r.Body).Decode(&req)
	if req.Site == "" {
		req.Site = "va-east"
	}
	h, ok := vista.Hospitals[req.Site]
	if !ok {
		writeJSON(w, 404, map[string]string{"error": "unknown site " + req.Site})
		return
	}
	targetMode := strings.ToUpper(strings.TrimSpace(req.TargetMode))
	if targetMode == "" {
		targetMode = "SHADOW"
	}
	if targetMode != "SHADOW" && targetMode != "LEGACY" {
		writeJSON(w, 400, map[string]string{"error": "target_mode must be SHADOW or LEGACY"})
		return
	}

	// Step 1: Enter rollback fence (pause new cutover writes for this package during drain)
	mu.Lock()
	prevMode := pkgModes[pkg]
	if prevMode == "" {
		prevMode = "LEGACY"
	}
	rollbackFence[pkg] = true
	pkgModes[pkg] = "ROLLBACK_FENCE"
	mu.Unlock()
	defer func() {
		mu.Lock()
		rollbackFence[pkg] = false
		if pkgModes[pkg] == "ROLLBACK_FENCE" {
			pkgModes[pkg] = prevMode
		}
		mu.Unlock()
	}()

	// Step 2: Read authoritative Akka clinical panel for site[/dfn] from akka-node:9000
	akkaPath := fmt.Sprintf("/api/%s/%s/%s", strings.ToLower(pkg), req.Site, resource)
	if req.DFN != "" {
		akkaPath += "?dfn=" + url.QueryEscape(req.DFN)
	}
	akkaOK, akkaData := callAkka(akkaPath)
	if !akkaOK {
		writeJSON(w, 502, map[string]any{"error": "failed reading authoritative Akka delta", "details": akkaData})
		return
	}
	akkaRaw, _ := json.Marshal(akkaData)

	// Read fresh live VistA snapshot BEFORE replay
	snapBefore, err := getSiteSnapshot(req.Site, true)
	if err != nil {
		writeJSON(w, 502, map[string]any{"error": "failed snapshotting target VistA: " + err.Error()})
		return
	}

	// Step 3: Idempotently replay every Akka-only record into YottaDB FileMan globals + xrefs
	replayedCount := 0
	alreadyPresentCount := 0
	replayedIens := []string{}
	citations := []string{}
	akkaTotal := 0
	vistaBeforeCount := 0

	switch pkg {
	case "GMRA":
		var akkaList []vista.Allergy
		_ = json.Unmarshal(akkaRaw, &akkaList)
		akkaTotal = len(akkaList)
		existing := map[string]bool{}
		for _, x := range snapBefore.Allergies {
			if req.DFN == "" || x.DFN == req.DFN {
				vistaBeforeCount++
				existing[x.IEN] = true
			}
		}
		for _, rec := range akkaList {
			if existing[rec.IEN] {
				alreadyPresentCount++
				continue
			}
			didWrite, err := vista.ReplayAllergyToVista(req.Site, localPodman, rec)
			if err != nil {
				writeJSON(w, 502, map[string]any{"error": "replay GMRA failed: " + err.Error()})
				return
			}
			if didWrite {
				replayedCount++
				replayedIens = append(replayedIens, rec.IEN)
				citations = append(citations, fmt.Sprintf("%s Station %s ^GMR(120.8,%s)", req.Site, h.Station, rec.IEN))
			} else {
				alreadyPresentCount++
			}
		}
	case "GMRV":
		var akkaList []vista.Vital
		_ = json.Unmarshal(akkaRaw, &akkaList)
		akkaTotal = len(akkaList)
		existing := map[string]bool{}
		for _, x := range snapBefore.Vitals {
			if req.DFN == "" || x.DFN == req.DFN {
				vistaBeforeCount++
				existing[x.IEN] = true
			}
		}
		for _, rec := range akkaList {
			if existing[rec.IEN] {
				alreadyPresentCount++
				continue
			}
			didWrite, err := vista.ReplayVitalToVista(req.Site, localPodman, rec)
			if err != nil {
				writeJSON(w, 502, map[string]any{"error": "replay GMRV failed: " + err.Error()})
				return
			}
			if didWrite {
				replayedCount++
				replayedIens = append(replayedIens, rec.IEN)
				citations = append(citations, fmt.Sprintf("%s Station %s ^GMR(120.5,%s)", req.Site, h.Station, rec.IEN))
			} else {
				alreadyPresentCount++
			}
		}
	case "OR":
		var akkaList []vista.Order
		_ = json.Unmarshal(akkaRaw, &akkaList)
		akkaTotal = len(akkaList)
		existing := map[string]bool{}
		for _, x := range snapBefore.Orders {
			if req.DFN == "" || x.DFN == req.DFN {
				vistaBeforeCount++
				existing[x.IEN] = true
			}
		}
		for _, rec := range akkaList {
			if existing[rec.IEN] {
				alreadyPresentCount++
				continue
			}
			didWrite, err := vista.ReplayOrderToVista(req.Site, localPodman, rec)
			if err != nil {
				writeJSON(w, 502, map[string]any{"error": "replay OR failed: " + err.Error()})
				return
			}
			if didWrite {
				replayedCount++
				replayedIens = append(replayedIens, rec.IEN)
				citations = append(citations, fmt.Sprintf("%s Station %s ^OR(100,%s)", req.Site, h.Station, rec.IEN))
			} else {
				alreadyPresentCount++
			}
		}
	}

	// Step 4: Invalidate site snapshot cache, verify immediate 0-diff parity, and flip mode to targetMode
	mu.Lock()
	delete(cache, req.Site)
	mu.Unlock()

	snapAfter, err := getSiteSnapshot(req.Site, true)
	if err != nil {
		writeJSON(w, 502, map[string]any{"error": "post-rollback snapshot failed: " + err.Error()})
		return
	}
	vistaAfterData := filterResource(snapAfter, resource, req.DFN)
	diff := vista.DiffPayloads(vistaAfterData, akkaData)

	mu.Lock()
	pkgModes[pkg] = targetMode
	rollbackFence[pkg] = false
	mu.Unlock()

	writeJSON(w, 200, map[string]any{
		"status":                   "ROLLBACK_COMPLETE",
		"package":                  pkg,
		"site":                     req.Site,
		"station":                  h.Station,
		"dfn":                      req.DFN,
		"previous_mode":            prevMode,
		"fence_enforced":           true,
		"final_mode":               targetMode,
		"akka_authoritative_count": akkaTotal,
		"vista_before_count":       vistaBeforeCount,
		"replayed_count":           replayedCount,
		"already_present_count":    alreadyPresentCount,
		"replayed_iens":            replayedIens,
		"fileman_citations":        citations,
		"post_rollback_diff_count": len(diff.Diffs),
		"zero_diff_verified":       diff.Matched,
		"diffs":                    diff.Diffs,
		"elapsed_ms":               float64(time.Since(t0).Microseconds()) / 1000.0,
	})
}

func envOr(k, fallback string) string {
	if v := os.Getenv(k); v != "" {
		return v
	}
	return fallback
}

// renderPrometheusMetrics exposes live Strangler-Fig & [XWB] wire metrics in standard
// Prometheus text exposition format (text/plain; version=0.0.4).
func renderPrometheusMetrics(w http.ResponseWriter, r *http.Request) {
	mu.RLock()
	pkgs := make([]string, 0, len(stats))
	for p := range stats {
		pkgs = append(pkgs, p)
	}
	sort.Strings(pkgs)
	type snapStat struct {
		pkg    string
		s      ModeStats
		fenced int
	}
	rows := make([]snapStat, 0, len(pkgs))
	for _, p := range pkgs {
		f := 0
		if rollbackFence[p] {
			f = 1
		}
		rows = append(rows, snapStat{pkg: p, s: *stats[p], fenced: f})
	}
	mu.RUnlock()

	xwbMu.RLock()
	handshakes := xwbStats["handshakes"]
	akkaRouted := xwbStats["akka_routed"]
	legacyFwd := xwbStats["legacy_forwarded"]
	xwbMu.RUnlock()

	var b strings.Builder
	b.WriteString("# HELP vista_strangler_shadow_calls_total Total SHADOW mode clinical calls evaluated by Strangler Proxy.\n")
	b.WriteString("# TYPE vista_strangler_shadow_calls_total counter\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_shadow_calls_total{package=%q} %d\n", row.pkg, row.s.ShadowCalls)
	}
	b.WriteString("# HELP vista_strangler_shadow_matched_total Total SHADOW mode calls matching 0-diff between VistA and Akka.\n")
	b.WriteString("# TYPE vista_strangler_shadow_matched_total counter\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_shadow_matched_total{package=%q} %d\n", row.pkg, row.s.Matched)
	}
	b.WriteString("# HELP vista_strangler_shadow_diffs_total Total SHADOW mode calls with canonical parity diffs.\n")
	b.WriteString("# TYPE vista_strangler_shadow_diffs_total counter\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_shadow_diffs_total{package=%q} %d\n", row.pkg, row.s.Diffs)
	}
	b.WriteString("# HELP vista_strangler_cutover_calls_total Total CUTOVER mode calls served authoritatively by Akka.\n")
	b.WriteString("# TYPE vista_strangler_cutover_calls_total counter\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_cutover_calls_total{package=%q} %d\n", row.pkg, row.s.CutoverCalls)
	}
	b.WriteString("# HELP vista_strangler_legacy_calls_total Total LEGACY mode calls served by VistA YottaDB.\n")
	b.WriteString("# TYPE vista_strangler_legacy_calls_total counter\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_legacy_calls_total{package=%q} %d\n", row.pkg, row.s.LegacyCalls)
	}
	b.WriteString("# HELP vista_strangler_rollback_fence_active Whether emergency rollback fence is currently active (1=fenced, 0=open).\n")
	b.WriteString("# TYPE vista_strangler_rollback_fence_active gauge\n")
	for _, row := range rows {
		fmt.Fprintf(&b, "vista_strangler_rollback_fence_active{package=%q} %d\n", row.pkg, row.fenced)
	}
	b.WriteString("# HELP vista_xwb_handshakes_total Total binary [XWB] RPC Broker TCPConnect handshakes accepted.\n")
	b.WriteString("# TYPE vista_xwb_handshakes_total counter\n")
	fmt.Fprintf(&b, "vista_xwb_handshakes_total %d\n", handshakes)
	b.WriteString("# HELP vista_xwb_akka_routed_total Total binary [XWB] RPC calls served directly by Akka SDK 3.7.3.\n")
	b.WriteString("# TYPE vista_xwb_akka_routed_total counter\n")
	fmt.Fprintf(&b, "vista_xwb_akka_routed_total %d\n", akkaRouted)
	b.WriteString("# HELP vista_xwb_legacy_forwarded_total Total binary [XWB] RPC calls forwarded transparently to legacy YottaDB.\n")
	b.WriteString("# TYPE vista_xwb_legacy_forwarded_total counter\n")
	fmt.Fprintf(&b, "vista_xwb_legacy_forwarded_total %d\n", legacyFwd)

	w.Header().Set("Content-Type", "text/plain; version=0.0.4; charset=utf-8")
	w.WriteHeader(200)
	_, _ = w.Write([]byte(b.String()))
}
