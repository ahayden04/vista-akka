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
)

// Working Akka Specify MUMPS/VistA Discovery & Conformance Probe Extension (closes SPEC-05!).
// Bridges live YottaDB/MUMPS parity, [XWB] TCP proxy, FHIR R4, HIPAA JWT RBAC, and /mcp into Akka Specify.
func main() {
	proxyURL := flag.String("proxy", "http://127.0.0.1:8095", "Go Strangler Proxy URL")
	akkaURL := flag.String("akka", "http://127.0.0.1:9000", "Live Akka SDK 3.7.3 URL")
	jsonOut := flag.Bool("json", false, "Emit structured JSON for Akka Specify exit-condition runner")
	flag.Parse()

	type Check struct {
		ID     string `json:"id"`
		Passed bool   `json:"passed"`
		Detail string `json:"detail"`
	}
	c := &http.Client{Timeout: 8 * time.Second}
	var checks []Check
	add := func(id string, ok bool, detail string) {
		checks = append(checks, Check{ID: id, Passed: ok, Detail: detail})
	}

	// 1. Live 4-facility [XWB] + HL7 wire probe
	if resp, err := c.Get(*proxyURL + "/api/wire/probe"); err == nil {
		b, _ := io.ReadAll(resp.Body)
		resp.Body.Close()
		cnt := strings.Count(string(b), `"rpc_broker_ok":true`)
		add("VISTA-WIRE-XWB-HL7", cnt == 4, fmt.Sprintf("%d/4 live VA+IHS facilities answered [XWB] accept", cnt))
	} else {
		add("VISTA-WIRE-XWB-HL7", false, err.Error())
	}

	// 2. Live Akka durable 469-package registry
	if resp, err := c.Get(*akkaURL + "/api/packages"); err == nil {
		b, _ := io.ReadAll(resp.Body)
		resp.Body.Close()
		cnt := strings.Count(string(b), `"prefix"`)
		add("VISTA-DIC94-ESTATE", cnt == 469, fmt.Sprintf("%d/469 ^DIC(9.4) packages persisted in Akka ledger", cnt))
	} else {
		add("VISTA-DIC94-ESTATE", false, err.Error())
	}

	// 3. HIPAA JWT RBAC enforcement (unauthenticated write MUST return 401)
	req401, _ := http.NewRequest("POST", *akkaURL+"/api/clinical/1000000101V420101/allergies", bytes.NewReader([]byte(`{}`)))
	req401.Header.Set("Content-Type", "application/json")
	if resp, err := c.Do(req401); err == nil {
		resp.Body.Close()
		add("VISTA-HIPAA-JWT-401", resp.StatusCode == 401, fmt.Sprintf("unauthenticated clinical write -> HTTP %d", resp.StatusCode))
	} else {
		add("VISTA-HIPAA-JWT-401", false, err.Error())
	}

	// 4. Live HL7 FHIR R4 Patient endpoint
	if resp, err := c.Get(*akkaURL + "/fhir/r4/Patient/1000000101V420101"); err == nil {
		b, _ := io.ReadAll(resp.Body)
		resp.Body.Close()
		ok := resp.StatusCode == 200 && strings.Contains(string(b), `"resourceType":"Patient"`)
		add("VISTA-FHIR-R4", ok, fmt.Sprintf("GET /fhir/r4/Patient/1000000101V420101 -> HTTP %d", resp.StatusCode))
	} else {
		add("VISTA-FHIR-R4", false, err.Error())
	}

	// 5. Live JSON-RPC 2.0 /mcp tools/list check
	mcpReq, _ := http.NewRequest("POST", *akkaURL+"/mcp", bytes.NewReader([]byte(`{"jsonrpc":"2.0","id":1,"method":"tools/list","params":{}}`)))
	mcpReq.Header.Set("Content-Type", "application/json")
	mcpReq.Header.Set("Accept", "application/json, text/event-stream")
	if resp, err := c.Do(mcpReq); err == nil {
		b, _ := io.ReadAll(resp.Body)
		resp.Body.Close()
		ok := resp.StatusCode == 200 && strings.Contains(string(b), "check_order_safety")
		add("VISTA-MCP-JSONRPC", ok, fmt.Sprintf("POST /mcp tools/list -> HTTP %d (check_order_safety)", resp.StatusCode))
	} else {
		add("VISTA-MCP-JSONRPC", false, err.Error())
	}

	passed := 0
	for _, ch := range checks {
		if ch.Passed {
			passed++
		}
	}
	if *jsonOut {
		b, _ := json.MarshalIndent(map[string]any{
			"probe":     "akka-specify-vista-probe",
			"version":   "1.0.0",
			"timestamp": time.Now().UTC().Format(time.RFC3339),
			"passed":    passed,
			"total":     len(checks),
			"ok":        passed == len(checks),
			"checks":    checks,
		}, "", "  ")
		fmt.Println(string(b))
	} else {
		for _, ch := range checks {
			mark := "PASS"
			if !ch.Passed {
				mark = "FAIL"
			}
			fmt.Printf("[%s] %-22s | %s\n", mark, ch.ID, ch.Detail)
		}
		fmt.Printf("AKKA-SPECIFY-VISTA-PROBE: %d/%d PASSED\n", passed, len(checks))
	}
	if passed != len(checks) {
		os.Exit(1)
	}
}
