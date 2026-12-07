package main

import (
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/ahayden04/vista-akka/internal/vista"
)

type RollbackPackageProof struct {
	Package                 string   `json:"package"`
	Resource                string   `json:"resource"`
	TestIEN                 string   `json:"test_ien"`
	RecordSummary           string   `json:"record_summary"`
	AkkaWriteHTTP           int      `json:"akka_write_http"`
	AbsentInVistaPreDrill   bool     `json:"absent_in_vista_pre_rollback"`
	FirstRollbackReplayed   int      `json:"first_rollback_replayed"`
	FirstRollbackZeroDiff   bool     `json:"first_rollback_zero_diff"`
	DoubleReplayNewWrites   int      `json:"double_replay_new_writes"`
	DoubleReplayAlreadyPres int      `json:"double_replay_already_present"`
	IdempotentZeroDup       bool     `json:"idempotent_zero_duplicates"`
	VistaGlobalVerification string   `json:"vista_global_verification"`
	VistaXrefVerified       bool     `json:"vista_xref_verified"`
	ShadowParityMatched     bool     `json:"shadow_parity_matched"`
	ShadowDiffCount         int      `json:"shadow_diff_count"`
	FileManCitations        []string `json:"fileman_citations"`
	RollbackElapsedMs       float64  `json:"rollback_elapsed_ms"`
	Passed                  bool     `json:"passed"`
}

type RollbackDrillReport struct {
	ExecutedAt          string                 `json:"executed_at"`
	ProxyURL            string                 `json:"proxy_url"`
	Site                string                 `json:"site"`
	Station             string                 `json:"station"`
	CanonicalPatientID  string                 `json:"canonical_patient_id"`
	DFN                 string                 `json:"dfn"`
	RbacUnauthBlocked   int                    `json:"rbac_unauth_status"`
	RbacClinicianDenied int                    `json:"rbac_clinician_denied_status"`
	PackagesTested      int                    `json:"packages_tested"`
	PackagesPassed      int                    `json:"packages_passed"`
	AllPassed           bool                   `json:"all_passed"`
	TotalElapsedMs      float64                `json:"total_elapsed_ms"`
	Packages            []RollbackPackageProof `json:"packages"`
}

func httpJSON(method, url, bearer string, body any) (int, []byte, error) {
	var r io.Reader
	if body != nil {
		b, _ := json.Marshal(body)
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
	resp, err := (&http.Client{Timeout: 20 * time.Second}).Do(req)
	if err != nil {
		return 0, nil, err
	}
	defer resp.Body.Close()
	data, err := io.ReadAll(resp.Body)
	return resp.StatusCode, data, err
}

func mintToken(proxyURL, role string) (string, error) {
	code, raw, err := httpJSON("POST", proxyURL+"/akka/api/auth/token", "", map[string]string{"role": role})
	if err != nil || code != 200 {
		return "", fmt.Errorf("mint %s token failed: http=%d err=%v body=%s", role, code, err, string(raw))
	}
	var out struct {
		Token string `json:"token"`
	}
	_ = json.Unmarshal(raw, &out)
	return out.Token, nil
}

func main() {
	proxyURL := flag.String("proxy", "http://127.0.0.1:8095", "Go Strangler Proxy base URL")
	site := flag.String("site", "va-east", "Target VistA facility")
	canonicalID := flag.String("icn", "1000000101V420101", "Canonical patient ICN (Elena)")
	dfn := flag.String("dfn", "101", "Site-local DFN")
	outPath := flag.String("out", "docs/data/rollback_drill_report.json", "Report output path")
	flag.Parse()

	tStart := time.Now()
	fmt.Println("=== PHASE 10: EMERGENCY ZERO-LOSS ROLLBACK DRILL (CUTOVER -> ROLLBACK_FENCE -> SHADOW) ===")

	clinTok, err := mintToken(*proxyURL, "CLINICIAN")
	if err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}
	opTok, err := mintToken(*proxyURL, "STRANGLER_OPERATOR")
	if err != nil {
		fmt.Fprintln(os.Stderr, err)
		os.Exit(1)
	}

	// 1. Verify HIPAA RBAC on rollback endpoint: unauthenticated -> 401, CLINICIAN -> 403
	unauthCode, _, _ := httpJSON("POST", *proxyURL+"/api/modes/GMRA/rollback", "", map[string]any{"site": *site, "dfn": *dfn})
	clinCode, _, _ := httpJSON("POST", *proxyURL+"/api/modes/GMRA/rollback", clinTok, map[string]any{"site": *site, "dfn": *dfn})
	fmt.Printf("[RBAC] Unauth rollback -> HTTP %d (expect 401) | CLINICIAN rollback -> HTTP %d (expect 403)\n", unauthCode, clinCode)
	if unauthCode != 401 || clinCode != 403 {
		fmt.Fprintf(os.Stderr, "RBAC check failed: unauth=%d clin=%d\n", unauthCode, clinCode)
		os.Exit(1)
	}

	// Unique drill IENs (9811, 9812, 9813) so we cleanly test Akka-only writes absent from YottaDB pre-rollback
	// First ensure none of 9811/9812/9813 exist in YottaDB yet (clean idempotent drill start)
	_, _ = vista.RunMUMPS(*site, false, `ZQRYTMP ;
 K ^GMR(120.8,9811),^GMR(120.8,"B",101,9811),^GMR(120.8,"C","CODEINE PHOSPHATE",9811)
 K ^GMR(120.5,9812),^GMR(120.5,"C",101,9812),^GMR(120.5,"AA",101,"PULSE OXIMETRY")
 K ^OR(100,9813),^OR(100,"C","101;DPT(",9813)
 W "PRECLEAN_OK",!
 Q
`)

	type drillSpec struct {
		pkg        string
		resource   string
		ien        string
		summary    string
		payload    map[string]any
		mumpsProbe string
		expectSub  string
	}
	specs := []drillSpec{
		{
			pkg:      "GMRA",
			resource: "allergies",
			ien:      "9811",
			summary:  "Allergy CODEINE PHOSPHATE (MODERATE / NAUSEA) -> ^GMR(120.8,9811)",
			payload: map[string]any{
				"site": *site, "station": "500", "ien": "9811", "dfn": *dfn,
				"reactant": "CODEINE PHOSPHATE", "type": "D", "severity": "MODERATE",
				"symptom": "NAUSEA", "observed_fm": "3261205",
			},
			mumpsProbe: `ZQRYTMP ;
 N U S U="^"
 W "ALG|",$P($G(^GMR(120.8,9811,0)),U,2),"|B=",$D(^GMR(120.8,"B",101,9811)),"|C=",$D(^GMR(120.8,"C","CODEINE PHOSPHATE",9811)),!
 Q`,
			expectSub: "ALG|CODEINE PHOSPHATE|B=1|C=1",
		},
		{
			pkg:      "GMRV",
			resource: "vitals",
			ien:      "9812",
			summary:  "Vital PULSE OXIMETRY 99 % -> ^GMR(120.5,9812)",
			payload: map[string]any{
				"site": *site, "station": "500", "ien": "9812", "dfn": *dfn,
				"type": "PULSE OXIMETRY", "rate": "99", "units": "%", "taken_fm": "3261205.0535",
			},
			mumpsProbe: `ZQRYTMP ;
 N U S U="^"
 W "VIT|",$P($G(^GMR(120.5,9812,0)),U,3),"=",$P($G(^GMR(120.5,9812,0)),U,8),"|C=",$D(^GMR(120.5,"C",101,9812)),!
 Q`,
			expectSub: "VIT|PULSE OXIMETRY=99|C=1",
		},
		{
			pkg:      "OR",
			resource: "orders",
			ien:      "9813",
			summary:  "Order PULSE OXIMETRY MONITORING Q4H -> ^OR(100,9813)",
			payload: map[string]any{
				"site": *site, "station": "500", "ien": "9813", "dfn": *dfn,
				"text": "PULSE OXIMETRY MONITORING Q4H", "package": "OR", "status": "2", "start_fm": "3261205.0535",
			},
			mumpsProbe: `ZQRYTMP ;
 N U S U="^"
 W "ORD|",$G(^OR(100,9813,8,1,.1,1,0)),"|C=",$D(^OR(100,"C","101;DPT(",9813)),!
 Q`,
			expectSub: "ORD|PULSE OXIMETRY MONITORING Q4H|C=1",
		},
	}

	// 2. Flip GMRA, GMRV, OR to CUTOVER
	for _, s := range specs {
		c, b, err := httpJSON("POST", *proxyURL+"/api/modes/"+s.pkg, opTok, map[string]string{"mode": "CUTOVER"})
		if err != nil || c != 200 {
			fmt.Fprintf(os.Stderr, "CUTOVER %s failed: http=%d err=%v body=%s\n", s.pkg, c, err, string(b))
			os.Exit(1)
		}
		fmt.Printf("[CUTOVER] %s -> CUTOVER (Akka durable PostgreSQL 17 R2DBC journal is system of record)\n", s.pkg)
	}

	// 3. Commit 3 real clinician writes purely to Akka's durable PostgreSQL 17 R2DBC journal (HIPAA CLINICIAN JWT)
	writeCodes := map[string]int{}
	for _, s := range specs {
		c, b, err := httpJSON("POST", fmt.Sprintf("%s/akka/api/clinical/%s/%s", *proxyURL, *canonicalID, s.resource), clinTok, s.payload)
		if err != nil || c != 200 {
			fmt.Fprintf(os.Stderr, "Akka clinical write %s failed: http=%d err=%v body=%s\n", s.pkg, c, err, string(b))
			os.Exit(1)
		}
		writeCodes[s.pkg] = c
		fmt.Printf("[AKKA WRITE] %s committed to durable PostgreSQL 17 R2DBC journal (HTTP %d): %s\n", s.pkg, c, s.summary)
	}

	// Wait briefly for Akka PatientIndexView projection to reflect all 3 writes
	time.Sleep(1500 * time.Millisecond)

	// 4. Verify live va-east YottaDB does NOT have any of the 3 CUTOVER writes yet
	_, snapRaw, err := httpJSON("GET", *proxyURL+"/api/snapshot/"+*site+"?fresh=1", "", nil)
	if err != nil {
		fmt.Fprintf(os.Stderr, "pre-rollback snapshot failed: %v\n", err)
		os.Exit(1)
	}
	var preSnap vista.SiteSnapshot
	_ = json.Unmarshal(snapRaw, &preSnap)

	hasPre := func(pkg, ien string) bool {
		switch pkg {
		case "GMRA":
			for _, x := range preSnap.Allergies {
				if x.IEN == ien {
					return true
				}
			}
		case "GMRV":
			for _, x := range preSnap.Vitals {
				if x.IEN == ien {
					return true
				}
			}
		case "OR":
			for _, x := range preSnap.Orders {
				if x.IEN == ien {
					return true
				}
			}
		}
		return false
	}

	// 5. Execute fenced rollback + idempotent double-replay + direct YottaDB xref check + immediate SHADOW 0-diff
	var proofs []RollbackPackageProof
	passedCnt := 0
	for _, s := range specs {
		absentPre := !hasPre(s.pkg, s.ien)
		fmt.Printf("\n[DRILL %s] Pre-rollback absent in va-east YottaDB: %v\n", s.pkg, absentPre)

		// First rollback (CUTOVER -> ROLLBACK_FENCE -> replay -> SHADOW)
		c1, b1, err := httpJSON("POST", *proxyURL+"/api/modes/"+s.pkg+"/rollback", opTok, map[string]any{
			"site": *site, "dfn": *dfn, "target_mode": "SHADOW",
		})
		if err != nil || c1 != 200 {
			fmt.Fprintf(os.Stderr, "rollback #1 %s failed: http=%d err=%v body=%s\n", s.pkg, c1, err, string(b1))
			os.Exit(1)
		}
		var rb1 struct {
			ReplayedCount   int      `json:"replayed_count"`
			AlreadyPresent  int      `json:"already_present_count"`
			ZeroDiff        bool     `json:"zero_diff_verified"`
			PostDiffCount   int      `json:"post_rollback_diff_count"`
			Citations       []string `json:"fileman_citations"`
			ElapsedMs       float64  `json:"elapsed_ms"`
			FinalMode       string   `json:"final_mode"`
		}
		_ = json.Unmarshal(b1, &rb1)
		fmt.Printf("[ROLLBACK #1 %s] replayed=%d already=%d zero_diff=%v final_mode=%s (%.1fms) citations=%v\n",
			s.pkg, rb1.ReplayedCount, rb1.AlreadyPresent, rb1.ZeroDiff, rb1.FinalMode, rb1.ElapsedMs, rb1.Citations)

		// Second rollback (idempotency check -> 0 new writes, 0 duplicates!)
		c2, b2, err := httpJSON("POST", *proxyURL+"/api/modes/"+s.pkg+"/rollback", opTok, map[string]any{
			"site": *site, "dfn": *dfn, "target_mode": "SHADOW",
		})
		if err != nil || c2 != 200 {
			fmt.Fprintf(os.Stderr, "rollback #2 %s failed: http=%d err=%v body=%s\n", s.pkg, c2, err, string(b2))
			os.Exit(1)
		}
		var rb2 struct {
			ReplayedCount  int  `json:"replayed_count"`
			AlreadyPresent int  `json:"already_present_count"`
			ZeroDiff       bool `json:"zero_diff_verified"`
		}
		_ = json.Unmarshal(b2, &rb2)
		idempOK := rb2.ReplayedCount == 0 && rb2.AlreadyPresent >= 1 && rb2.ZeroDiff
		fmt.Printf("[ROLLBACK #2 %s] IDEMPOTENCY: replayed=%d already=%d zero_diff=%v -> idempotent=%v\n",
			s.pkg, rb2.ReplayedCount, rb2.AlreadyPresent, rb2.ZeroDiff, idempOK)

		// Direct live YottaDB FileMan global + xref verification
		lines, err := vista.RunMUMPS(*site, false, s.mumpsProbe)
		probeOut := strings.Join(lines, " ")
		xrefOK := err == nil && strings.Contains(probeOut, s.expectSub)
		fmt.Printf("[YOTTADB XREF %s] %q (verified=%v)\n", s.pkg, probeOut, xrefOK)

		// Immediate SHADOW parity read across full site
		c3, b3, err := httpJSON("GET", fmt.Sprintf("%s/api/hospitals/%s/%s", *proxyURL, *site, s.resource), "", nil)
		var sh struct {
			Mode          string `json:"mode"`
			ParityMatched bool   `json:"parity_matched"`
			DiffCount     int    `json:"diff_count"`
		}
		_ = json.Unmarshal(b3, &sh)
		shadowOK := err == nil && c3 == 200 && sh.Mode == "SHADOW" && sh.ParityMatched && sh.DiffCount == 0
		fmt.Printf("[SHADOW PARITY %s] mode=%s matched=%v diff_count=%d\n", s.pkg, sh.Mode, sh.ParityMatched, sh.DiffCount)

		pkgOK := absentPre && rb1.ReplayedCount == 1 && rb1.ZeroDiff && idempOK && xrefOK && shadowOK
		if pkgOK {
			passedCnt++
		}
		proofs = append(proofs, RollbackPackageProof{
			Package:                 s.pkg,
			Resource:                s.resource,
			TestIEN:                 s.ien,
			RecordSummary:           s.summary,
			AkkaWriteHTTP:           writeCodes[s.pkg],
			AbsentInVistaPreDrill:   absentPre,
			FirstRollbackReplayed:   rb1.ReplayedCount,
			FirstRollbackZeroDiff:   rb1.ZeroDiff,
			DoubleReplayNewWrites:   rb2.ReplayedCount,
			DoubleReplayAlreadyPres: rb2.AlreadyPresent,
			IdempotentZeroDup:       idempOK,
			VistaGlobalVerification: probeOut,
			VistaXrefVerified:       xrefOK,
			ShadowParityMatched:     shadowOK,
			ShadowDiffCount:         sh.DiffCount,
			FileManCitations:        rb1.Citations,
			RollbackElapsedMs:       rb1.ElapsedMs,
			Passed:                  pkgOK,
		})
	}

	rep := RollbackDrillReport{
		ExecutedAt:          time.Now().UTC().Format(time.RFC3339),
		ProxyURL:            *proxyURL,
		Site:                *site,
		Station:             "500",
		CanonicalPatientID:  *canonicalID,
		DFN:                 *dfn,
		RbacUnauthBlocked:   unauthCode,
		RbacClinicianDenied: clinCode,
		PackagesTested:      len(proofs),
		PackagesPassed:      passedCnt,
		AllPassed:           passedCnt == len(proofs),
		TotalElapsedMs:      float64(time.Since(tStart).Microseconds()) / 1000.0,
		Packages:            proofs,
	}
	bOut, _ := json.MarshalIndent(rep, "", "  ")
	if err := os.WriteFile(*outPath, append(bOut, '\n'), 0644); err != nil {
		fmt.Fprintf(os.Stderr, "write report: %v\n", err)
		os.Exit(1)
	}
	fmt.Printf("\n=== ROLLBACK DRILL VERDICT: %d/%d PACKAGES PASSED (%.1fms) -> %s ===\n",
		passedCnt, len(proofs), rep.TotalElapsedMs, *outPath)
	if !rep.AllPassed {
		os.Exit(1)
	}
}
