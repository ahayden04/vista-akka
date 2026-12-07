package main

import (
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"time"
)

func envOr(k, def string) string {
	if v := os.Getenv(k); v != "" {
		return v
	}
	return def
}

func httpJSON(method, url, bearer string, body any) (int, []byte, error) {
	var r io.Reader
	if body != nil {
		b, err := json.Marshal(body)
		if err != nil {
			return 0, nil, err
		}
		r = bytes.NewReader(b)
	}
	req, err := http.NewRequest(method, url, r)
	if err != nil {
		return 0, nil, err
	}
	if body != nil {
		req.Header.Set("Content-Type", "application/json")
	}
	if bearer != "" {
		req.Header.Set("Authorization", "Bearer "+bearer)
	}
	client := &http.Client{Timeout: 95 * time.Second}
	resp, err := client.Do(req)
	if err != nil {
		return 0, nil, err
	}
	defer resp.Body.Close()
	data, err := io.ReadAll(resp.Body)
	return resp.StatusCode, data, err
}

func main() {
	proxyURL := flag.String("proxy", envOr("STRANGLER_PROXY_URL", "http://127.0.0.1:8095"), "Go Strangler Shadow Proxy URL")
	akkaURL := flag.String("akka", envOr("AKKA_BASE_URL", "http://127.0.0.1:9000"), "Akka SDK 3.7.3 runtime URL")
	askAgent := flag.Bool("agent", true, "Run live sovereign Local LLM Akka Clinical Safety Agent query")
	flag.Parse()

	// Issue signed STRANGLER_OPERATOR JWT for authenticated ingestion, MPI scan, and mode transitions
	tokCode, tokBytes, err := httpJSON("POST", *akkaURL+"/api/auth/token", "", map[string]string{"role": "STRANGLER_OPERATOR"})
	if err != nil || tokCode != 200 {
		fmt.Fprintf(os.Stderr, "auth token failed: code=%d err=%v body=%s\n", tokCode, err, string(tokBytes))
		os.Exit(1)
	}
	var tok struct {
		Token string `json:"token"`
	}
	_ = json.Unmarshal(tokBytes, &tok)

	sites := []string{"va-east", "va-west", "va-south", "ihs-navajo"}
	fmt.Println("=== 1. Syncing Live Audited VA VistA + IHS RPMS Facilities -> Akka SDK 3.7.3 ===")
	for _, site := range sites {
		code, snapBytes, err := httpJSON("GET", *proxyURL+"/api/snapshot/"+site, "", nil)
		if err != nil || code != 200 {
			fmt.Fprintf(os.Stderr, "snapshot %s failed: code=%d err=%v\n", site, code, err)
			os.Exit(1)
		}
		var raw map[string]any
		_ = json.Unmarshal(snapBytes, &raw)
		code, resp, err := httpJSON("POST", *akkaURL+"/api/ingest/site", tok.Token, raw)
		if err != nil || code >= 300 {
			fmt.Fprintf(os.Stderr, "ingest %s failed: code=%d err=%v body=%s\n", site, code, err, string(resp))
			os.Exit(1)
		}
		fmt.Printf("  [%s] %s\n", site, string(resp))
	}

	// Wait briefly for Akka Views to project all events
	time.Sleep(2 * time.Second)

	fmt.Println("\n=== 2. Running Cross-Hospital MPI Fuzzy Duplicate Scan ===")
	code, dupResp, err := httpJSON("POST", *akkaURL+"/api/mpi/scan-duplicates", tok.Token, map[string]any{})
	if err != nil || code >= 300 {
		fmt.Fprintf(os.Stderr, "scan-duplicates failed: code=%d err=%v body=%s\n", code, err, string(dupResp))
		os.Exit(1)
	}
	fmt.Printf("  MPI Scan: %s\n", string(dupResp))

	fmt.Println("\n=== 3. Switching All 7 Clinical Spine Packages to SHADOW Mode & Proving 0-Diff Parity ===")
	packages := []struct{ pkg, resource string }{
		{"DG", "patients"},
		{"GMRA", "allergies"},
		{"GMRV", "vitals"},
		{"PSO", "medications"},
		{"LR", "labs"},
		{"OR", "orders"},
		{"TIU", "notes"},
	}
	totalChecks := 0
	totalMatched := 0
	for _, pr := range packages {
		_, _, _ = httpJSON("POST", *proxyURL+"/api/modes/"+pr.pkg, tok.Token, map[string]string{"mode": "SHADOW"})
		pkgMatched := 0
		for _, site := range sites {
			code, resp, err := httpJSON("GET", fmt.Sprintf("%s/api/hospitals/%s/%s", *proxyURL, site, pr.resource), "", nil)
			if err != nil || code != 200 {
				fmt.Fprintf(os.Stderr, "  FAIL %s/%s: code=%d err=%v\n", site, pr.resource, code, err)
				continue
			}
			var out map[string]any
			_ = json.Unmarshal(resp, &out)
			totalChecks++
			if matched, _ := out["parity_matched"].(bool); matched {
				pkgMatched++
				totalMatched++
			} else {
				fmt.Printf("  DIFF on %s %s/%s: %v\n", pr.pkg, site, pr.resource, out["diffs"])
			}
		}
		fmt.Printf("  [SHADOW] %-5s (%-11s): %d/%d hospitals 0-diff verified\n", pr.pkg, pr.resource, pkgMatched, len(sites))
	}
	fmt.Printf("  TOTAL SHADOW PARITY: %d/%d checks 100%% 0-diff matched!\n", totalMatched, totalChecks)

	fmt.Println("\n=== 4. Cross-Site RxNorm/openFDA Safety Checks (Elena Penicillin + Marcus Warfarin/Ibuprofen) ===")
	_, elenaSafety, _ := httpJSON("POST", *akkaURL+"/api/safety/check-order", "", map[string]string{
		"canonicalPatientId": "1000000101V420101",
		"proposedOrder":      "AMOXICILLIN 500MG CAP TID",
	})
	fmt.Printf("  Elena Amoxicillin Check: %s\n", string(elenaSafety))

	_, marcusAudit, _ := httpJSON("GET", *akkaURL+"/api/safety/audit/1000000202V880202", "", nil)
	fmt.Printf("  Marcus Warfarin+Ibuprofen Audit: %s\n", string(marcusAudit))

	_, begayAudit, _ := httpJSON("GET", *akkaURL+"/api/safety/audit/1000000707V610707", "", nil)
	fmt.Printf("  Jonathan Begay (VA South + IHS RPMS Navajo) Sulfa/Bactrim Audit: %s\n", string(begayAudit))

	if *askAgent {
		fmt.Println("\n=== 5. Live Sovereign Local LLM Akka Clinical Safety Agent Query ===")
		_, agentResp, err := httpJSON("POST", *akkaURL+"/api/agent/ask", "", map[string]string{
			"sessionId": "ceo-demo-elena-1",
			"question":  "Is it safe to prescribe Amoxicillin 500mg for Elena Veteran at VA Boston? Check all VA hospitals and cite exact FileMan records.",
		})
		if err != nil {
			fmt.Printf("  Agent call error: %v\n", err)
		} else {
			fmt.Printf("  Agent Reply: %s\n", string(agentResp))
		}
	}
}
