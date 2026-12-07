package main

import (
	"bufio"
	"bytes"
	"crypto"
	"crypto/hmac"
	"crypto/rand"
	"crypto/rsa"
	"crypto/sha256"
	"crypto/x509"
	"encoding/base64"
	"encoding/hex"
	"encoding/json"
	"encoding/pem"
	"fmt"
	"io"
	"log"
	"math/big"
	"net"
	"net/http"
	"os"
	"os/exec"
	"regexp"
	"strconv"
	"strings"
	"sync"
	"time"
)

var (
	validMumpsIdentRe = regexp.MustCompile(`^[A-Za-z%][A-Za-z0-9]{0,15}$`)
	validRpcRtypRe    = regexp.MustCompile(`^[1-5]$`)
)

type XwbEvent struct {
	Timestamp string   `json:"ts"`
	RPCName   string   `json:"rpc_name"`
	Args      []string `json:"args"`
	Mode      string   `json:"mode"`
	Route     string   `json:"route"`
	LatencyMs float64  `json:"latency_ms"`
	Output    []string `json:"output"`
}

var (
	xwbMu        sync.RWMutex
	xwbEvents    = []XwbEvent{}
	xwbStats     = map[string]int{"handshakes": 0, "akka_routed": 0, "legacy_forwarded": 0, "shadow_compared": 0}
	jwtSecret    = envOr("VISTA_JWT_SECRET", "vista-akka-enclave-hs256-hipaa-rbac-key-2026")
	rsaKeyMu     sync.RWMutex
	rsaPublicKey *rsa.PublicKey
)

func init() {
	if raw := strings.TrimSpace(os.Getenv("VISTA_JWT_RS256_PUBLIC_PEM")); raw != "" {
		raw = strings.ReplaceAll(raw, `\n`, "\n")
		if pub, err := parseRSAPublicKeyPEM([]byte(raw)); err == nil {
			rsaPublicKey = pub
		}
	}
}

func parseRSAPublicKeyPEM(pemBytes []byte) (*rsa.PublicKey, error) {
	block, _ := pem.Decode(pemBytes)
	if block == nil {
		return nil, fmt.Errorf("invalid PEM block")
	}
	if pubAny, err := x509.ParsePKIXPublicKey(block.Bytes); err == nil {
		if rsaPub, ok := pubAny.(*rsa.PublicKey); ok {
			return rsaPub, nil
		}
		return nil, fmt.Errorf("PEM key is not RSA")
	}
	return x509.ParsePKCS1PublicKey(block.Bytes)
}

func loadRSAPublicKeyFromJWKS() *rsa.PublicKey {
	rsaKeyMu.RLock()
	if rsaPublicKey != nil {
		pub := rsaPublicKey
		rsaKeyMu.RUnlock()
		return pub
	}
	rsaKeyMu.RUnlock()

	if akkaBaseURL == "" {
		return nil
	}
	c := &http.Client{Timeout: 3 * time.Second}
	resp, err := c.Get(strings.TrimRight(akkaBaseURL, "/") + "/api/auth/jwks")
	if err != nil || resp.StatusCode != 200 {
		if resp != nil {
			resp.Body.Close()
		}
		return nil
	}
	defer resp.Body.Close()
	var jwks struct {
		Keys []struct {
			Kty string `json:"kty"`
			Alg string `json:"alg"`
			N   string `json:"n"`
			E   string `json:"e"`
		} `json:"keys"`
	}
	if err := json.NewDecoder(resp.Body).Decode(&jwks); err != nil {
		return nil
	}
	for _, k := range jwks.Keys {
		if k.Kty != "RSA" || (k.Alg != "" && k.Alg != "RS256") {
			continue
		}
		nb, err1 := base64.RawURLEncoding.DecodeString(k.N)
		eb, err2 := base64.RawURLEncoding.DecodeString(k.E)
		if err1 != nil || err2 != nil || len(nb) == 0 || len(eb) == 0 {
			continue
		}
		eVal := 0
		for _, b := range eb {
			eVal = (eVal << 8) | int(b)
		}
		pub := &rsa.PublicKey{N: new(big.Int).SetBytes(nb), E: eVal}
		rsaKeyMu.Lock()
		rsaPublicKey = pub
		rsaKeyMu.Unlock()
		return pub
	}
	return nil
}

// Verify signed HS256 or Asymmetric RS256 (OIDC/JWKS) JWT with strict per-alg key pinning.
func verifyStranglerJWT(r *http.Request, allowedRoles ...string) (int, string, string) {
	auth := r.Header.Get("Authorization")
	if !strings.HasPrefix(auth, "Bearer ") {
		return 401, "", "HIPAA RBAC: missing Authorization: Bearer <jwt> header"
	}
	token := strings.TrimSpace(strings.TrimPrefix(auth, "Bearer "))
	parts := strings.Split(token, ".")
	if len(parts) != 3 {
		return 401, "", "HIPAA RBAC: malformed JWT"
	}
	hdrRaw, err := base64.RawURLEncoding.DecodeString(parts[0])
	if err != nil {
		return 401, "", "HIPAA RBAC: invalid JWT header encoding"
	}
	var hdr struct {
		Alg string `json:"alg"`
	}
	if err := json.Unmarshal(hdrRaw, &hdr); err != nil {
		return 401, "", "HIPAA RBAC: malformed JWT header"
	}
	signingInput := parts[0] + "." + parts[1]
	// Strict per-algorithm pinning: HS256 uses ONLY symmetric jwtSecret; RS256 uses ONLY RSA public key.
	switch hdr.Alg {
	case "HS256":
		mac := hmac.New(sha256.New, []byte(jwtSecret))
		mac.Write([]byte(signingInput))
		expected := base64.RawURLEncoding.EncodeToString(mac.Sum(nil))
		if !hmac.Equal([]byte(expected), []byte(parts[2])) {
			return 401, "", "HIPAA RBAC: invalid HS256 JWT signature"
		}
	case "RS256":
		pub := loadRSAPublicKeyFromJWKS()
		if pub == nil {
			return 401, "", "HIPAA RBAC: RS256 public key not configured"
		}
		sigBytes, err := base64.RawURLEncoding.DecodeString(parts[2])
		if err != nil {
			return 401, "", "HIPAA RBAC: malformed RS256 signature encoding"
		}
		digest := sha256.Sum256([]byte(signingInput))
		if err := rsa.VerifyPKCS1v15(pub, crypto.SHA256, digest[:], sigBytes); err != nil {
			return 401, "", "HIPAA RBAC: invalid RS256 JWT signature"
		}
	default:
		return 401, "", "HIPAA RBAC: unsupported JWT alg (only RS256 and HS256 allowed)"
	}
	raw, err := base64.RawURLEncoding.DecodeString(parts[1])
	if err != nil {
		return 401, "", "HIPAA RBAC: invalid JWT payload encoding"
	}
	var claims struct {
		Sub  string `json:"sub"`
		Role string `json:"role"`
		Exp  int64  `json:"exp"`
	}
	if err := json.Unmarshal(raw, &claims); err != nil {
		return 401, "", "HIPAA RBAC: malformed JWT claims"
	}
	if claims.Exp <= 0 || claims.Exp < time.Now().Unix() {
		return 401, "", "HIPAA RBAC: expired or missing exp in JWT"
	}
	for _, role := range allowedRoles {
		if claims.Role == role || claims.Role == "ADMIN" {
			return 200, claims.Sub, ""
		}
	}
	return 403, claims.Sub, fmt.Sprintf("HIPAA RBAC FORBIDDEN: role '%s' cannot perform strangler cutover (requires %v)", claims.Role, allowedRoles)
}

func newTraceparent(incoming string) string {
	if strings.HasPrefix(incoming, "00-") && len(incoming) >= 55 {
		return incoming
	}
	var tid [16]byte
	var sid [8]byte
	_, _ = rand.Read(tid[:])
	_, _ = rand.Read(sid[:])
	return fmt.Sprintf("00-%s-%s-01", hex.EncodeToString(tid[:]), hex.EncodeToString(sid[:]))
}

// Parse VistA binary [XWB] RPC frame:
// Example: "[XWB]11302\x051.108\x11OR GET COMBAT VET50\x03101f\x04"
// Returns (isConnect, isBye, rpcName, args)
func parseXwbFrame(frame []byte) (bool, bool, string, []string) {
	s := string(frame)
	if strings.Contains(s, "#BYE#") {
		return false, true, "#BYE#", nil
	}
	if strings.Contains(s, "TCPConnect") {
		return true, false, "TCPConnect", nil
	}
	idx := strings.Index(s, "[XWB]")
	if idx < 0 || idx+10 >= len(frame) {
		return false, false, "", nil
	}
	// After [XWB] + 5 header bytes (e.g. "11302"):
	// [lenByte][version][lenByte][rpcName]['5'][params...]['f']
	pos := idx + 10
	if pos >= len(frame) {
		return false, false, "", nil
	}
	verLen := int(frame[pos])
	pos += 1 + verLen
	if pos >= len(frame) {
		return false, false, "", nil
	}
	rpcLen := int(frame[pos])
	pos++
	if pos+rpcLen > len(frame) {
		return false, false, "", nil
	}
	rpcName := string(frame[pos : pos+rpcLen])
	pos += rpcLen

	var args []string
	// Parse parameter section starting with '5'
	if pos < len(frame) && frame[pos] == '5' {
		pos++
		for pos < len(frame) && frame[pos] != 'f' && frame[pos] != 0x04 {
			ptype := frame[pos]
			pos++
			if ptype == '0' { // Literal: 3-digit ASCII length + payload + 'f'
				if pos+3 <= len(frame) {
					n, err := strconv.Atoi(string(frame[pos : pos+3]))
					if err == nil && pos+3+n <= len(frame) {
						args = append(args, string(frame[pos+3:pos+3+n]))
						pos += 3 + n
						if pos < len(frame) && frame[pos] == 'f' {
							pos++
						}
						continue
					}
				}
			}
			// Fallback: single-byte length prefix
			if pos < len(frame) {
				n := int(frame[pos])
				pos++
				if pos+n <= len(frame) {
					args = append(args, string(frame[pos:pos+n]))
					pos += n
				}
			}
		}
	}
	return false, false, rpcName, args
}

func callAkkaRpcShadow(rpcName string, args []string, traceparent string) (bool, []string, float64) {
	t0 := time.Now()
	body, _ := json.Marshal(map[string]any{
		"rpcName": rpcName,
		"site":    "va-east",
		"args":    args,
	})
	req, _ := http.NewRequest("POST", strings.TrimRight(akkaBaseURL, "/")+"/api/rpc/shadow-exec", bytes.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	if traceparent != "" {
		req.Header.Set("traceparent", traceparent)
	}
	c := &http.Client{Timeout: 5 * time.Second}
	resp, err := c.Do(req)
	ms := float64(time.Since(t0).Microseconds()) / 1000.0
	if err != nil {
		return false, []string{"AKKA_ERROR:" + err.Error()}, ms
	}
	defer resp.Body.Close()
	raw, _ := io.ReadAll(resp.Body)
	if resp.StatusCode != 200 {
		return false, []string{fmt.Sprintf("HTTP_%d:%s", resp.StatusCode, string(raw))}, ms
	}
	var out struct {
		Supported     bool           `json:"supported"`
		ExecutionTier string         `json:"execution_tier"`
		Lines         []string       `json:"lines"`
		Trace         map[string]any `json:"trace"`
	}
	if err := json.Unmarshal(raw, &out); err != nil {
		return false, []string{string(raw)}, ms
	}
	return out.Supported, out.Lines, ms
}

func callAkkaRpcShadowFull(rpcName string, args []string, traceparent string) (bool, []string, float64, string, map[string]any) {
	t0 := time.Now()
	body, _ := json.Marshal(map[string]any{
		"rpcName": rpcName,
		"site":    "va-east",
		"args":    args,
	})
	req, _ := http.NewRequest("POST", strings.TrimRight(akkaBaseURL, "/")+"/api/rpc/shadow-exec", bytes.NewReader(body))
	req.Header.Set("Content-Type", "application/json")
	if traceparent != "" {
		req.Header.Set("traceparent", traceparent)
	}
	c := &http.Client{Timeout: 5 * time.Second}
	resp, err := c.Do(req)
	ms := float64(time.Since(t0).Microseconds()) / 1000.0
	if err != nil {
		return false, []string{"AKKA_ERROR:" + err.Error()}, ms, "", nil
	}
	defer resp.Body.Close()
	raw, _ := io.ReadAll(resp.Body)
	if resp.StatusCode != 200 {
		return false, []string{fmt.Sprintf("HTTP_%d:%s", resp.StatusCode, string(raw))}, ms, "", nil
	}
	var out struct {
		Supported     bool           `json:"supported"`
		ExecutionTier string         `json:"execution_tier"`
		Lines         []string       `json:"lines"`
		Trace         map[string]any `json:"trace"`
	}
	if err := json.Unmarshal(raw, &out); err != nil {
		return false, []string{string(raw)}, ms, "", nil
	}
	return out.Supported, out.Lines, ms, out.ExecutionTier, out.Trace
}

// validateAndBuildVistaRpcXcmd strictly validates MUMPS identifiers, return type, and args
// (rejecting control characters NUL/CR/LF) before building a safe %XCMD string.
func validateAndBuildVistaRpcXcmd(tag, routine, rtyp string, args []string, outFile string) (string, error) {
	if !validMumpsIdentRe.MatchString(tag) {
		return "", fmt.Errorf("invalid MUMPS tag: %q", tag)
	}
	if !validMumpsIdentRe.MatchString(routine) {
		return "", fmt.Errorf("invalid MUMPS routine: %q", routine)
	}
	if rtyp == "" {
		rtyp = "1"
	}
	if !validRpcRtypRe.MatchString(rtyp) {
		return "", fmt.Errorf("invalid RPC return type: %q", rtyp)
	}
	for i, a := range args {
		if strings.ContainsAny(a, "\x00\r\n") {
			return "", fmt.Errorf("control characters rejected in arg[%d]", i)
		}
	}
	if strings.ContainsAny(outFile, "\x00\r\n\"'") {
		return "", fmt.Errorf("invalid output file path")
	}
	a1, a2, a3 := "", "", ""
	if len(args) > 0 {
		a1 = strings.ReplaceAll(args[0], `"`, `""`)
	}
	if len(args) > 1 {
		a2 = strings.ReplaceAll(args[1], `"`, `""`)
	}
	if len(args) > 2 {
		a3 = strings.ReplaceAll(args[2], `"`, `""`)
	}
	xcmd := fmt.Sprintf(`D RUNONE^ZVISTARPC("%s","%s",%s,%d,"%s","%s","%s","%s")`,
		tag, routine, rtyp, min(3, len(args)), a1, a2, a3, outFile)
	return xcmd, nil
}

// callVistaRpcLive executes a validated VistA RPC inside va-east without ANY shell interpolation:
// the base64-encoded %XCMD payload is passed over stdin to a constant bash script.
func callVistaRpcLive(tag, routine, rtyp string, args []string) (bool, []string, float64) {
	t0 := time.Now()
	outFile := fmt.Sprintf("/tmp/xwb_live_%d.txt", time.Now().UnixNano())
	xcmd, err := validateAndBuildVistaRpcXcmd(tag, routine, rtyp, args, outFile)
	if err != nil {
		return false, []string{"VALIDATION_ERR:" + err.Error()}, float64(time.Since(t0).Microseconds()) / 1000.0
	}
	xcmdB64 := base64.StdEncoding.EncodeToString([]byte(xcmd))
	const runner = `IFS= read -r OUTFILE
XCMD=$(base64 -d)
trap 'rm -f "$OUTFILE"' EXIT
cd /home/vehu && source /home/vehu/etc/env && mumps -run %XCMD "$XCMD" && cat "$OUTFILE"
`
	var cmd *exec.Cmd
	if localPodman {
		cmd = exec.Command("podman", "exec", "-i", "-u", "vehu", "va-east", "bash", "-lc", runner)
	} else {
		cmd = exec.Command("ssh", "-o", "BatchMode=yes", "vista-node", "podman", "exec", "-i", "-u", "vehu", "va-east", "bash", "-lc", runner)
	}
	cmd.Stdin = strings.NewReader(outFile + "\n" + xcmdB64 + "\n")
	outBytes, err := cmd.Output()
	ms := float64(time.Since(t0).Microseconds()) / 1000.0
	if err != nil {
		return false, []string{"YDB_ERR:" + err.Error()}, ms
	}
	var lines []string
	ok := false
	for _, ln := range strings.Split(strings.TrimRight(string(outBytes), "\n"), "\n") {
		if strings.HasPrefix(ln, "STATUS:OK") {
			ok = true
		} else if strings.HasPrefix(ln, "LINE:") {
			lines = append(lines, strings.TrimPrefix(ln, "LINE:"))
		}
	}
	return ok, lines, ms
}

func startXwbTcpProxy(listenAddr, legacyUpstream string) {
	ln, err := net.Listen("tcp", listenAddr)
	if err != nil {
		log.Printf("[xwb-proxy] WARN: could not bind %s: %v", listenAddr, err)
		return
	}
	log.Printf("[xwb-proxy] Binary VistA [XWB] RPC Broker TCP proxy listening on %s (legacy upstream=%s, akka=%s)",
		listenAddr, legacyUpstream, akkaBaseURL)

	for {
		conn, err := ln.Accept()
		if err != nil {
			continue
		}
		go handleXwbConn(conn, legacyUpstream)
	}
}

const maxXwbFrameBytes = 1 << 20 // 1 MiB cap against unbounded TCP frame memory exhaustion

func handleXwbConn(conn net.Conn, legacyUpstream string) {
	defer conn.Close()
	_ = conn.SetDeadline(time.Now().Add(30 * time.Second))
	rd := bufio.NewReader(io.LimitReader(conn, maxXwbFrameBytes))

	for {
		frame, err := rd.ReadBytes(0x04)
		if err != nil {
			return
		}
		isConn, isBye, rpcName, args := parseXwbFrame(frame)
		if isBye {
			_, _ = conn.Write([]byte{0x00, 0x00, '#', 'B', 'Y', 'E', '#', 0x04})
			return
		}
		if isConn {
			xwbMu.Lock()
			xwbStats["handshakes"]++
			xwbMu.Unlock()
			_, _ = conn.Write([]byte{0x00, 0x00, 'a', 'c', 'c', 'e', 'p', 't', 0x04})
			continue
		}
		if rpcName == "" {
			// Forward raw frame transparently to legacy YottaDB RPC Broker
			xwbMu.Lock()
			xwbStats["legacy_forwarded"]++
			xwbMu.Unlock()
			fwdRawXwb(conn, legacyUpstream, frame)
			return
		}

		// Route RPC via Strangler-Fig: check if Akka supports this RPC (or package mode is CUTOVER/SHADOW)
		tp := newTraceparent("")
		t0 := time.Now()
		supported, lines, _ := callAkkaRpcShadow(rpcName, args, tp)
		ms := float64(time.Since(t0).Microseconds()) / 1000.0

		if supported {
			xwbMu.Lock()
			xwbStats["akka_routed"]++
			xwbEvents = append([]XwbEvent{{
				Timestamp: time.Now().UTC().Format(time.RFC3339),
				RPCName:   rpcName,
				Args:      args,
				Mode:      "CUTOVER",
				Route:     "akka:akka-node:9000",
				LatencyMs: ms,
				Output:    lines,
			}}, xwbEvents...)
			if len(xwbEvents) > 100 {
				xwbEvents = xwbEvents[:100]
			}
			xwbMu.Unlock()

			payload := strings.Join(lines, "\r\n")
			var resp bytes.Buffer
			resp.Write([]byte{0x00, 0x00})
			resp.WriteString(payload)
			resp.WriteByte(0x04)
			_, _ = conn.Write(resp.Bytes())
		} else {
			xwbMu.Lock()
			xwbStats["legacy_forwarded"]++
			xwbMu.Unlock()
			fwdRawXwb(conn, legacyUpstream, frame)
		}
	}
}

func fwdRawXwb(client net.Conn, upstreamAddr string, frame []byte) {
	up, err := net.DialTimeout("tcp", upstreamAddr, 3*time.Second)
	if err != nil {
		_, _ = client.Write([]byte{0x00, 0x00, '0', '^', 'U', 'P', 'S', 'T', 'R', 'E', 'A', 'M', '_', 'E', 'R', 'R', 0x04})
		return
	}
	defer up.Close()
	_ = up.SetDeadline(time.Now().Add(5 * time.Second))
	_, _ = up.Write(frame)
	resp, err := bufio.NewReader(io.LimitReader(up, maxXwbFrameBytes)).ReadBytes(0x04)
	if err == nil {
		_, _ = client.Write(resp)
	}
}

// Keep unused os import valid if needed
var _ = os.Getenv
