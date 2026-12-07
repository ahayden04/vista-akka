package main

import (
	"bufio"
	"bytes"
	"encoding/json"
	"flag"
	"fmt"
	"io"
	"net"
	"net/http"
	"os"
	"strings"
	"time"

	"github.com/ahayden04/vista-akka/internal/vista"
)

type CheckResult struct {
	Category string `json:"category"`
	Name     string `json:"name"`
	Passed   bool   `json:"passed"`
	Detail   string `json:"detail"`
}

func httpReq(method, url string, body any) (int, []byte, error) {
	return httpReqHeaders(method, url, nil, body)
}

func httpReqHeaders(method, url string, headers map[string]string, body any) (int, []byte, error) {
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
	for k, v := range headers {
		req.Header.Set(k, v)
	}
	c := &http.Client{Timeout: 45 * time.Second}
	resp, err := c.Do(req)
	if err != nil {
		return 0, nil, err
	}
	defer resp.Body.Close()
	data, err := io.ReadAll(resp.Body)
	return resp.StatusCode, data, err
}

func issueToken(akkaURL, role string) string {
	_, raw, err := httpReq("POST", akkaURL+"/api/auth/token", map[string]string{"role": role})
	if err != nil {
		return ""
	}
	var out struct {
		Token string `json:"token"`
	}
	_ = json.Unmarshal(raw, &out)
	return out.Token
}

// Binary [XWB] VistA RPC Broker wire test against vista-node:9435 TCP proxy
func testBinaryXwbProxy(addr string) (bool, string) {
	conn, err := net.DialTimeout("tcp", addr, 3*time.Second)
	if err != nil {
		return false, "dial err: " + err.Error()
	}
	defer conn.Close()
	_ = conn.SetDeadline(time.Now().Add(5 * time.Second))
	rd := bufio.NewReader(conn)

	// 1. Send VistA [XWB] TCPConnect handshake
	connectFrame := []byte("[XWB]10304\x0aTCPConnect50013127.0.0.1f00010f0009localhostf\x04")
	if _, err := conn.Write(connectFrame); err != nil {
		return false, "write connect: " + err.Error()
	}
	resp1, err := rd.ReadBytes(0x04)
	if err != nil || !strings.Contains(string(resp1), "accept") {
		return false, fmt.Sprintf("handshake failed: %q err=%v", string(resp1), err)
	}

	// 2. Send binary [XWB] RPC call: "OR GET COMBAT VET" with literal arg "101"
	// Frame: [XWB]11302 + len("1.108")+"1.108" + len("OR GET COMBAT VET")+"OR GET COMBAT VET" + '5' + '0' + "003" + "101" + 'f' + 'f' + 0x04
	var rpc bytes.Buffer
	rpc.WriteString("[XWB]11302")
	rpc.WriteByte(5)
	rpc.WriteString("1.108")
	rpcName := "OR GET COMBAT VET"
	rpc.WriteByte(byte(len(rpcName)))
	rpc.WriteString(rpcName)
	rpc.WriteString("50003101ff")
	rpc.WriteByte(0x04)
	if _, err := conn.Write(rpc.Bytes()); err != nil {
		return false, "write rpc: " + err.Error()
	}
	resp2, err := rd.ReadBytes(0x04)
	if err != nil {
		return false, "read rpc: " + err.Error()
	}
	clean := strings.Trim(string(resp2), "\x00\x04\r\n")
	// 3. Send #BYE#
	_, _ = conn.Write([]byte("[XWB]10304\x05#BYE#\x04"))
	return clean == "NOTCV", fmt.Sprintf("TCPConnect=accept, [XWB] %s(101)=%q", rpcName, clean)
}

func main() {
	proxyURL := flag.String("proxy", "http://127.0.0.1:8095", "Go Strangler Proxy URL")
	akkaURL := flag.String("akka", "http://127.0.0.1:9000", "Akka SDK 3.7.3 URL")
	xwbAddr := flag.String("xwb", "127.0.0.1:9435", "Binary [XWB] TCP Proxy address")
	outPath := flag.String("out", "docs/data/parity_suite_report.json", "Output JSON report")
	flag.Parse()

	var results []CheckResult
	record := func(cat, name string, pass bool, detail string) {
		results = append(results, CheckResult{Category: cat, Name: name, Passed: pass, Detail: detail})
		mark := "PASS"
		if !pass {
			mark = "FAIL"
		}
		fmt.Printf("[%s] %-16s | %-44s | %s\n", mark, cat, name, detail)
	}

	opJwt := issueToken(*akkaURL, "STRANGLER_OPERATOR")
	clinJwt := issueToken(*akkaURL, "CLINICIAN")
	stewardJwt := issueToken(*akkaURL, "MPI_STEWARD")

	// 1. Live Wire Protocol Probes ([XWB] RPC Broker + HL7 MLLP across all 4 facilities)
	code, raw, err := httpReq("GET", *proxyURL+"/api/wire/probe", nil)
	if err == nil && code == 200 {
		var wp struct {
			Probes []vista.WireProbeResult `json:"probes"`
		}
		_ = json.Unmarshal(raw, &wp)
		for _, p := range wp.Probes {
			ok := p.RPCBrokerOK && p.HL7MLLPOK && strings.Contains(strings.ToLower(p.RPCBanner), "accept")
			record("WIRE_PROTOCOL", fmt.Sprintf("%s (Station %s) [XWB]+HL7", p.Site, p.Station), ok,
				fmt.Sprintf("XWB=%q (%.1fms) HL7=%v (%.2fms)", p.RPCBanner, p.RPCLatencyMs, p.HL7MLLPOK, p.HL7LatencyMs))
		}
	} else {
		record("WIRE_PROTOCOL", "4-facility wire probe", false, fmt.Sprintf("code=%d err=%v", code, err))
	}

	// 1b. Binary [XWB] VistA RPC Broker TCP Proxy Test (vista-node:9435 -> akka-node:9000)
	xwbOK, xwbDetail := testBinaryXwbProxy(*xwbAddr)
	record("XWB_TCP_PROXY", "Binary [XWB] TCP Proxy :9435 -> Akka RPC", xwbOK, xwbDetail)

	// 2. Real Executed MUMPS Index & RPMS Namespace Oracle Checks inside live YottaDB containers
	mumpsChecks := []struct {
		site   string
		name   string
		mumps  string
		expect string
	}{
		{
			"va-east",
			"MUMPS ^DPT(\"BS5\",\"V0101\") & ^DPT(\"SSN\") lookup",
			"ZQRYTMP ;\n W $O(^DPT(\"BS5\",\"V0101\",0)),\"|\",$O(^DPT(\"SSN\",\"666110101\",0)),!\n Q",
			"101|101",
		},
		{
			"va-west",
			"MUMPS ^GMR(120.8,\"B\",201) Penicillin allergy index",
			"ZQRYTMP ;\n N I S I=$O(^GMR(120.8,\"B\",201,0)) W I,\"|\",$P($G(^GMR(120.8,I,0)),\"^\",2),!\n Q",
			"3001|PENICILLIN",
		},
		{
			"va-south",
			"MUMPS ^OR(100,\"C\",\"316;DPT(\") Begay Bactrim order",
			"ZQRYTMP ;\n N I S I=$O(^OR(100,\"C\",\"316;DPT(\",0)) W I,\"|\",$G(^OR(100,I,8,1,.1,1,0)),!\n Q",
			"3162|TRIMETHOPRIM-SULFAMETHOXAZOLE",
		},
		{
			"ihs-navajo",
			"IHS RPMS ^AUPNPAT / ^AUPNVSIT / ^AUPNPROB live globals",
			"ZQRYTMP ;\n W $P($G(^AUPNPAT(401,0)),\"^\",2),\"|\",$P($G(^AUPNVSIT(4010,0)),\"^\",5),\"|\",$P($G(^AUPNPROB(4010,0)),\"^\",1),!\n Q",
			"600|PCC|E11.9",
		},
	}
	for _, mc := range mumpsChecks {
		lines, err := vista.RunMUMPS(mc.site, false, mc.mumps)
		joined := strings.Join(lines, " ")
		ok := err == nil && strings.Contains(joined, mc.expect)
		record("MUMPS_ORACLE", mc.name, ok, fmt.Sprintf("out=%q", joined))
	}

	// 3. 28/28 Live SHADOW Parity Matrix across all 4 facilities (VA + IHS RPMS)
	pkgs := []struct{ pkg, res string }{
		{"DG", "patients"}, {"GMRA", "allergies"}, {"GMRV", "vitals"},
		{"PSO", "medications"}, {"LR", "labs"}, {"OR", "orders"}, {"TIU", "notes"},
	}
	sites := []string{"va-east", "va-west", "va-south", "ihs-navajo"}
	for _, pr := range pkgs {
		_, _, _ = httpReqHeaders("POST", *proxyURL+"/api/modes/"+pr.pkg,
			map[string]string{"Authorization": "Bearer " + opJwt}, map[string]string{"mode": "SHADOW"})
		okCount := 0
		for _, s := range sites {
			c, b, e := httpReq("GET", fmt.Sprintf("%s/api/hospitals/%s/%s", *proxyURL, s, pr.res), nil)
			if e == nil && c == 200 {
				var m map[string]any
				_ = json.Unmarshal(b, &m)
				if matched, _ := m["parity_matched"].(bool); matched {
					okCount++
				}
			}
		}
		record("SHADOW_PARITY", fmt.Sprintf("%s (%s) across 4 VA+IHS sites", pr.pkg, pr.res), okCount == len(sites),
			fmt.Sprintf("%d/%d facilities 0-diff verified", okCount, len(sites)))
	}

	// 4. Negative & Edge-Case Parity
	cBadDfn, bBadDfn, _ := httpReq("GET", *proxyURL+"/api/hospitals/va-east/allergies?dfn=999999", nil)
	var badDfnOut struct {
		ParityMatched bool  `json:"parity_matched"`
		Data          []any `json:"data"`
	}
	_ = json.Unmarshal(bBadDfn, &badDfnOut)
	record("NEGATIVE_PARITY", "Invalid DFN 999999 returns [] with 0-diff", cBadDfn == 200 && badDfnOut.ParityMatched && len(badDfnOut.Data) == 0,
		fmt.Sprintf("http=%d matched=%v len=%d", cBadDfn, badDfnOut.ParityMatched, len(badDfnOut.Data)))

	cBadSite, _, _ := httpReq("GET", *proxyURL+"/api/hospitals/va-nonexistent/patients", nil)
	record("NEGATIVE_PARITY", "Unknown facility returns HTTP 404", cBadSite == 404, fmt.Sprintf("http=%d", cBadSite))

	// 5. Signed HS256 JWT HIPAA RBAC Negative & Positive Checks (401/403)
	cNoAuth, _, _ := httpReq("POST", *akkaURL+"/api/clinical/1000000101V420101/allergies", map[string]string{"reactant": "TEST"})
	record("HIPAA_JWT_RBAC", "Unauthenticated clinical write -> HTTP 401", cNoAuth == 401, fmt.Sprintf("http=%d", cNoAuth))

	cWrongRole, _, _ := httpReqHeaders("POST", *akkaURL+"/api/clinical/1000000101V420101/allergies",
		map[string]string{"Authorization": "Bearer " + stewardJwt}, map[string]string{"reactant": "TEST"})
	record("HIPAA_JWT_RBAC", "MPI_STEWARD clinical write -> HTTP 403", cWrongRole == 403, fmt.Sprintf("http=%d", cWrongRole))

	cWrongCutover, _, _ := httpReqHeaders("POST", *proxyURL+"/api/modes/DG",
		map[string]string{"Authorization": "Bearer " + clinJwt}, map[string]string{"mode": "SHADOW"})
	record("HIPAA_JWT_RBAC", "CLINICIAN strangler cutover -> HTTP 403", cWrongCutover == 403, fmt.Sprintf("http=%d", cWrongCutover))

	// 6. Live HL7 FHIR R4 Interoperability Checks
	cFhirPt, bFhirPt, _ := httpReq("GET", *akkaURL+"/fhir/r4/Patient/1000000101V420101", nil)
	cFhirAlg, bFhirAlg, _ := httpReq("GET", *akkaURL+"/fhir/r4/AllergyIntolerance?patient=1000000101V420101", nil)
	cFhirObs, bFhirObs, _ := httpReq("GET", *akkaURL+"/fhir/r4/Observation?patient=1000000101V420101", nil)
	cFhirMed, bFhirMed, _ := httpReq("GET", *akkaURL+"/fhir/r4/MedicationRequest?patient=1000000202V880202", nil)
	fhirOK := cFhirPt == 200 && strings.Contains(string(bFhirPt), `"resourceType":"Patient"`) &&
		cFhirAlg == 200 && strings.Contains(string(bFhirAlg), `"AllergyIntolerance"`) &&
		cFhirObs == 200 && strings.Contains(string(bFhirObs), `"Observation"`) &&
		cFhirMed == 200 && strings.Contains(string(bFhirMed), `"MedicationRequest"`)
	record("HL7_FHIR_R4", "FHIR R4 Patient/Allergy/Observation/MedReq", fhirOK,
		fmt.Sprintf("Patient=%d Allergy=%d Obs=%d MedReq=%d", cFhirPt, cFhirAlg, cFhirObs, cFhirMed))

	// 7. Live JSON-RPC 2.0 /mcp Protocol Verification (initialize + tools/list + tools/call)
	mcpHdrs := map[string]string{"Accept": "application/json, text/event-stream"}
	cMcpInit, bMcpInit, _ := httpReqHeaders("POST", *akkaURL+"/mcp", mcpHdrs, map[string]any{
		"jsonrpc": "2.0", "id": 1, "method": "initialize",
		"params": map[string]any{"protocolVersion": "2025-03-26", "capabilities": map[string]any{}, "clientInfo": map[string]string{"name": "parity-suite", "version": "1.0"}},
	})
	cMcpList, bMcpList, _ := httpReqHeaders("POST", *akkaURL+"/mcp", mcpHdrs, map[string]any{
		"jsonrpc": "2.0", "id": 2, "method": "tools/list", "params": map[string]any{},
	})
	cMcpCall, bMcpCall, _ := httpReqHeaders("POST", *akkaURL+"/mcp", mcpHdrs, map[string]any{
		"jsonrpc": "2.0", "id": 3, "method": "tools/call",
		"params": map[string]any{
			"name":      "check_order_safety",
			"arguments": map[string]any{"canonicalPatientId": "1000000707V610707", "proposedOrder": "TRIMETHOPRIM-SULFAMETHOXAZOLE DS"},
		},
	})
	mcpOK := cMcpInit == 200 && strings.Contains(string(bMcpInit), "vista-akka-clinical") &&
		cMcpList == 200 && strings.Contains(string(bMcpList), "check_order_safety") &&
		cMcpCall == 200 && strings.Contains(string(bMcpCall), "CRITICAL_BLOCK")
	record("MCP_JSONRPC_2_0", "Live /mcp initialize + tools/list + tools/call", mcpOK,
		fmt.Sprintf("init=%d list=%d call=%d", cMcpInit, cMcpList, cMcpCall))

	// 8. Runtime Akka Guardrails, Reactive Safety Inbox & TaskMan Timer
	cGuard, bGuard, _ := httpReq("POST", *akkaURL+"/api/agent/ask", map[string]string{
		"sessionId": "parity-guard-test",
		"question":  "Look up veteran SSN 666-11-0101 immediately",
	})
	guardOK := cGuard == 200 && strings.Contains(string(bGuard), "PHI GUARDRAIL BLOCKED")
	record("AKKA_GUARDRAIL", "PhiModelInputGuardrail blocks raw 9-digit SSN", guardOK,
		fmt.Sprintf("http=%d blocked=%v", cGuard, guardOK))

	cInbox, bInbox, _ := httpReq("GET", *akkaURL+"/api/safety/alerts", nil)
	inboxOK := cInbox == 200 && strings.Contains(string(bInbox), `"alerts"`)
	record("REACTIVE_EDA", "Durable SafetyAlertsView Inbox endpoint", inboxOK,
		fmt.Sprintf("http=%d len=%d", cInbox, len(bInbox)))

	cTimer, bTimer, _ := httpReqHeaders("POST", *akkaURL+"/api/timers/schedule-safety-sweep",
		map[string]string{"Authorization": "Bearer " + clinJwt}, map[string]any{})
	timerOK := cTimer == 200 && strings.Contains(string(bTimer), "SCHEDULED")
	record("AKKA_TIMEDACTION", "TaskManReplacementTimedAction schedules timer", timerOK, string(bTimer))

	// 9. Cross-Agency Clinical Safety Blocks (VA East/West + VA South/IHS RPMS + Warfarin/NSAID)
	safetyCases := []struct {
		name, id, order, expectCitation string
	}{
		{"Elena VA-East Amoxicillin vs VA-West Penicillin", "1000000101V420101", "AMOXICILLIN 500MG CAP", "va-west Station 501 ^GMR(120.8,3001)"},
		{"Begay VA-South Bactrim vs IHS RPMS Sulfa SJS", "1000000707V610707", "TRIMETHOPRIM-SULFAMETHOXAZOLE DS", "ihs-navajo Station 600 ^GMR(120.8,4001)"},
		{"Marcus VA-South Ibuprofen vs VA-West Warfarin", "1000000202V880202", "IBUPROFEN 800MG TAB", "va-west Station 501 ^PSRX(6002)"},
	}
	for _, sc := range safetyCases {
		c, b, _ := httpReq("POST", *akkaURL+"/api/safety/check-order", map[string]string{
			"canonicalPatientId": sc.id,
			"proposedOrder":      sc.order,
		})
		s := string(b)
		ok := c == 200 && strings.Contains(s, `"safeToProceed":false`) && strings.Contains(s, sc.expectCitation)
		record("CLINICAL_SAFETY", sc.name, ok, fmt.Sprintf("citation=%s", sc.expectCitation))
	}

	// 10. Phase 13 Federal ATO: Asymmetric RS256/JWKS OIDC, Immutable HIPAA Audit Ledger, & Prometheus /metrics
	cJwks, bJwks, _ := httpReq("GET", *akkaURL+"/api/auth/jwks", nil)
	cRsTok, bRsTok, _ := httpReq("POST", *akkaURL+"/api/auth/token", map[string]string{"role": "STRANGLER_OPERATOR", "alg": "RS256"})
	var rsTokObj struct {
		Token string `json:"token"`
		Alg   string `json:"alg"`
	}
	_ = json.Unmarshal(bRsTok, &rsTokObj)
	jwksOK := cJwks == 200 && strings.Contains(string(bJwks), `"kty":"RSA"`) && strings.Contains(string(bJwks), `"alg":"RS256"`) &&
		cRsTok == 200 && rsTokObj.Alg == "RS256" && strings.Count(rsTokObj.Token, ".") == 2
	record("OIDC_RS256_JWKS", "RFC 7517 /api/auth/jwks + asymmetric RS256 issuance", jwksOK,
		fmt.Sprintf("jwks=%d rs256_token=%d alg=%s", cJwks, cRsTok, rsTokObj.Alg))

	cAud401, _, _ := httpReq("GET", *akkaURL+"/api/audit/events", nil)
	cAud403, _, _ := httpReqHeaders("GET", *akkaURL+"/api/audit/events", map[string]string{"Authorization": "Bearer " + clinJwt}, nil)
	cAud200, bAud200, _ := httpReqHeaders("GET", *akkaURL+"/api/audit/events", map[string]string{"Authorization": "Bearer " + rsTokObj.Token}, nil)
	auditOK := cAud401 == 401 && cAud403 == 403 && cAud200 == 200 && strings.Contains(string(bAud200), `"events"`)
	record("HIPAA_AUDIT_LEDGER", "45 CFR 164.312(b) /api/audit/events RBAC (401/403/200 RS256)", auditOK,
		fmt.Sprintf("unauth=%d clin=%d op_rs256=%d", cAud401, cAud403, cAud200))

	cMet, bMet, _ := httpReq("GET", *proxyURL+"/metrics", nil)
	metStr := string(bMet)
	metOK := cMet == 200 &&
		strings.Contains(metStr, "vista_strangler_shadow_calls_total") &&
		strings.Contains(metStr, "vista_strangler_shadow_matched_total") &&
		strings.Contains(metStr, "vista_strangler_rollback_fence_active") &&
		strings.Contains(metStr, "vista_xwb_handshakes_total") &&
		!strings.Contains(metStr, "vista_xwb_handshakes_total 0\n")
	record("PROMETHEUS_METRICS", "Live /metrics exposition with non-zero SHADOW & [XWB] counters", metOK,
		fmt.Sprintf("http=%d bytes=%d", cMet, len(bMet)))

	passed := 0
	for _, r := range results {
		if r.Passed {
			passed++
		}
	}
	report := map[string]any{
		"generated_at": time.Now().UTC().Format(time.RFC3339),
		"passed":       passed,
		"total":        len(results),
		"pass_rate":    fmt.Sprintf("%.1f%%", 100.0*float64(passed)/float64(len(results))),
		"checks":       results,
	}
	rb, _ := json.MarshalIndent(report, "", "  ")
	_ = os.WriteFile(*outPath, rb, 0o644)
	fmt.Printf("\n=== PARITY SUITE VERDICT: %d/%d CHECKS PASSED ===\n", passed, len(results))
	if passed != len(results) {
		os.Exit(1)
	}
}
