package main

import (
	"crypto"
	"crypto/hmac"
	"crypto/rand"
	"crypto/rsa"
	"crypto/sha256"
	"crypto/x509"
	"encoding/base64"
	"encoding/json"
	"encoding/pem"
	"net/http"
	"net/http/httptest"
	"strings"
	"testing"
	"time"
)

func TestCallVistaRpcValidationRejectsInjection(t *testing.T) {
	badTags := []string{
		"",
		"'; id; '",
		"$(whoami)",
		"TAG\nID",
		"1BADSTART",
		"TAG;HALT",
		"TOO_LONG_IDENTIFIER_123456",
		"TAG`id`",
	}
	for _, tag := range badTags {
		if _, err := validateAndBuildVistaRpcXcmd(tag, "ORWPS", "1", []string{"101"}, "/tmp/out.txt"); err == nil {
			t.Errorf("expected error for malicious tag %q, got nil", tag)
		}
	}

	badRoutines := []string{
		"",
		"'; id; '",
		"$(whoami)",
		"RTN\nID",
		"ORWPS;HALT",
		"ORWPS|cat /etc/passwd",
	}
	for _, rtn := range badRoutines {
		if _, err := validateAndBuildVistaRpcXcmd("ACTIVE", rtn, "1", []string{"101"}, "/tmp/out.txt"); err == nil {
			t.Errorf("expected error for malicious routine %q, got nil", rtn)
		}
	}

	badRtyps := []string{"0", "6", "1;id", "$(whoami)", "1\n2", "abc"}
	for _, rtyp := range badRtyps {
		if _, err := validateAndBuildVistaRpcXcmd("ACTIVE", "ORWPS", rtyp, []string{"101"}, "/tmp/out.txt"); err == nil {
			t.Errorf("expected error for malicious rtyp %q, got nil", rtyp)
		}
	}

	// Control chars (NUL/CR/LF) in args must be rejected
	badArgs := [][]string{
		{"101\nid"},
		{"101\r\nid"},
		{"101\x00id"},
		{"ok", "bad\nline"},
	}
	for _, args := range badArgs {
		if _, err := validateAndBuildVistaRpcXcmd("ACTIVE", "ORWPS", "1", args, "/tmp/out.txt"); err == nil {
			t.Errorf("expected error for control-char args %q, got nil", args)
		}
	}

	// Shell metacharacters in args are neutralized (never shell-interpolated; safely MUMPS-quoted and base64-passed via stdin)
	xcmd, err := validateAndBuildVistaRpcXcmd("COMBAT", "ORQPTQ2", "1", []string{"'; id; '", "$(whoami)", `a"b`}, "/tmp/xwb_test.txt")
	if err != nil {
		t.Fatalf("expected valid MUMPS call with shell-metacharacter literal args to build cleanly, got: %v", err)
	}
	if !strings.Contains(xcmd, `"a""b"`) {
		t.Errorf("expected MUMPS quote escaping in xcmd, got: %s", xcmd)
	}

	// Verify callVistaRpcLive fails closed before executing any command on bad tag/routine/rtyp/arg
	ok, lines, _ := callVistaRpcLive("'; id; '", "ORWPS", "1", []string{"101"})
	if ok || len(lines) == 0 || !strings.HasPrefix(lines[0], "VALIDATION_ERR:") {
		t.Errorf("expected VALIDATION_ERR from callVistaRpcLive on injected tag, got ok=%v lines=%v", ok, lines)
	}
}

func makeRawJWT(hdr map[string]any, payload map[string]any, secret string) string {
	hb, _ := json.Marshal(hdr)
	pb, _ := json.Marshal(payload)
	h := base64.RawURLEncoding.EncodeToString(hb)
	p := base64.RawURLEncoding.EncodeToString(pb)
	mac := hmac.New(sha256.New, []byte(secret))
	mac.Write([]byte(h + "." + p))
	sig := base64.RawURLEncoding.EncodeToString(mac.Sum(nil))
	return h + "." + p + "." + sig
}

func TestVerifyStranglerJWTAlgAndExpHardening(t *testing.T) {
	exp := time.Now().Add(10 * time.Minute).Unix()

	// Valid HS256 token succeeds
	good := makeRawJWT(map[string]any{"alg": "HS256", "typ": "JWT"}, map[string]any{"sub": "op", "role": "STRANGLER_OPERATOR", "exp": exp}, jwtSecret)
	req := httptest.NewRequest(http.MethodPost, "/api/wire/writeback-allergy", nil)
	req.Header.Set("Authorization", "Bearer "+good)
	if code, _, msg := verifyStranglerJWT(req, "CLINICIAN", "STRANGLER_OPERATOR"); code != 200 {
		t.Fatalf("expected 200 for valid HS256 JWT, got %d (%s)", code, msg)
	}

	// alg=none must be rejected with 401 even if HMAC-signed
	algNone := makeRawJWT(map[string]any{"alg": "none", "typ": "JWT"}, map[string]any{"sub": "op", "role": "STRANGLER_OPERATOR", "exp": exp}, jwtSecret)
	req2 := httptest.NewRequest(http.MethodPost, "/api/wire/writeback-allergy", nil)
	req2.Header.Set("Authorization", "Bearer "+algNone)
	if code, _, _ := verifyStranglerJWT(req2, "CLINICIAN", "STRANGLER_OPERATOR"); code != 401 {
		t.Errorf("expected 401 for alg=none JWT, got %d", code)
	}

	// alg=ES256 must be rejected with 401
	algES := makeRawJWT(map[string]any{"alg": "ES256", "typ": "JWT"}, map[string]any{"sub": "op", "role": "STRANGLER_OPERATOR", "exp": exp}, jwtSecret)
	req3 := httptest.NewRequest(http.MethodPost, "/api/wire/writeback-allergy", nil)
	req3.Header.Set("Authorization", "Bearer "+algES)
	if code, _, _ := verifyStranglerJWT(req3, "CLINICIAN", "STRANGLER_OPERATOR"); code != 401 {
		t.Errorf("expected 401 for alg=ES256 JWT, got %d", code)
	}

	// Non-numeric exp must be rejected with 401 (never panic/500)
	badExp := makeRawJWT(map[string]any{"alg": "HS256", "typ": "JWT"}, map[string]any{"sub": "op", "role": "STRANGLER_OPERATOR", "exp": "not-a-number"}, jwtSecret)
	req4 := httptest.NewRequest(http.MethodPost, "/api/wire/writeback-allergy", nil)
	req4.Header.Set("Authorization", "Bearer "+badExp)
	if code, _, _ := verifyStranglerJWT(req4, "CLINICIAN", "STRANGLER_OPERATOR"); code != 401 {
		t.Errorf("expected 401 for non-numeric exp JWT, got %d", code)
	}

	// Wrong role returns 403
	steward := makeRawJWT(map[string]any{"alg": "HS256", "typ": "JWT"}, map[string]any{"sub": "st", "role": "MPI_STEWARD", "exp": exp}, jwtSecret)
	req5 := httptest.NewRequest(http.MethodPost, "/api/wire/writeback-allergy", nil)
	req5.Header.Set("Authorization", "Bearer "+steward)
	if code, _, _ := verifyStranglerJWT(req5, "CLINICIAN", "STRANGLER_OPERATOR"); code != 403 {
		t.Errorf("expected 403 for MPI_STEWARD on writeback-allergy, got %d", code)
	}
}

func signRS256TestJWT(t *testing.T, priv *rsa.PrivateKey, payload map[string]any) string {
	t.Helper()
	hb, _ := json.Marshal(map[string]any{"alg": "RS256", "typ": "JWT", "kid": "test-rsa-1"})
	pb, _ := json.Marshal(payload)
	h := base64.RawURLEncoding.EncodeToString(hb)
	p := base64.RawURLEncoding.EncodeToString(pb)
	digest := sha256.Sum256([]byte(h + "." + p))
	sig, err := rsa.SignPKCS1v15(rand.Reader, priv, crypto.SHA256, digest[:])
	if err != nil {
		t.Fatalf("rsa sign failed: %v", err)
	}
	return h + "." + p + "." + base64.RawURLEncoding.EncodeToString(sig)
}

func TestVerifyStranglerJWTRS256AndKeyConfusionDefense(t *testing.T) {
	priv, err := rsa.GenerateKey(rand.Reader, 2048)
	if err != nil {
		t.Fatalf("generate rsa key: %v", err)
	}
	rsaKeyMu.Lock()
	prev := rsaPublicKey
	rsaPublicKey = &priv.PublicKey
	rsaKeyMu.Unlock()
	defer func() {
		rsaKeyMu.Lock()
		rsaPublicKey = prev
		rsaKeyMu.Unlock()
	}()

	exp := time.Now().Add(10 * time.Minute).Unix()

	// 1. Valid RS256 token passes
	rsTok := signRS256TestJWT(t, priv, map[string]any{"sub": "piv.op@va.gov", "role": "STRANGLER_OPERATOR", "exp": exp})
	req1 := httptest.NewRequest(http.MethodPost, "/api/modes/GMRA/rollback", nil)
	req1.Header.Set("Authorization", "Bearer "+rsTok)
	if code, sub, msg := verifyStranglerJWT(req1, "STRANGLER_OPERATOR"); code != 200 || sub != "piv.op@va.gov" {
		t.Fatalf("expected 200 for valid RS256 JWT, got %d sub=%q (%s)", code, sub, msg)
	}

	// 2. Tampered RS256 payload fails 401
	parts := strings.Split(rsTok, ".")
	tamperedPayload := base64.RawURLEncoding.EncodeToString([]byte(`{"sub":"evil","role":"ADMIN","exp":9999999999}`))
	req2 := httptest.NewRequest(http.MethodPost, "/api/modes/GMRA/rollback", nil)
	req2.Header.Set("Authorization", "Bearer "+parts[0]+"."+tamperedPayload+"."+parts[2])
	if code, _, _ := verifyStranglerJWT(req2, "STRANGLER_OPERATOR"); code != 401 {
		t.Errorf("expected 401 for tampered RS256 JWT, got %d", code)
	}

	// 3. RS256 -> HS256 key-confusion attack (signing HS256 with RSA public key PEM) MUST fail 401
	pubDER, _ := x509.MarshalPKIXPublicKey(&priv.PublicKey)
	pubPEM := string(pem.EncodeToMemory(&pem.Block{Type: "PUBLIC KEY", Bytes: pubDER}))
	confused := makeRawJWT(map[string]any{"alg": "HS256", "typ": "JWT"},
		map[string]any{"sub": "attacker", "role": "ADMIN", "exp": exp}, pubPEM)
	req3 := httptest.NewRequest(http.MethodPost, "/api/modes/GMRA/rollback", nil)
	req3.Header.Set("Authorization", "Bearer "+confused)
	if code, _, _ := verifyStranglerJWT(req3, "STRANGLER_OPERATOR"); code != 401 {
		t.Errorf("expected 401 for RS256->HS256 key-confusion JWT, got %d", code)
	}
}

func TestPrometheusMetricsExposition(t *testing.T) {
	rec := httptest.NewRecorder()
	req := httptest.NewRequest(http.MethodGet, "/metrics", nil)
	renderPrometheusMetrics(rec, req)
	if rec.Code != 200 {
		t.Fatalf("expected HTTP 200 from /metrics, got %d", rec.Code)
	}
	if ct := rec.Header().Get("Content-Type"); !strings.HasPrefix(ct, "text/plain; version=0.0.4") {
		t.Errorf("unexpected Content-Type: %q", ct)
	}
	body := rec.Body.String()
	for _, metric := range []string{
		"vista_strangler_shadow_calls_total",
		"vista_strangler_shadow_matched_total",
		"vista_strangler_shadow_diffs_total",
		"vista_strangler_cutover_calls_total",
		"vista_strangler_legacy_calls_total",
		"vista_strangler_rollback_fence_active",
		"vista_xwb_handshakes_total",
		"vista_xwb_akka_routed_total",
		"vista_xwb_legacy_forwarded_total",
	} {
		if !strings.Contains(body, metric) {
			t.Errorf("expected metric %q in /metrics output", metric)
		}
	}
}
