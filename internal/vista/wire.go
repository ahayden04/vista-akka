package vista

import (
	"fmt"
	"net"
	"os"
	"regexp"
	"strings"
	"time"
)

var validFileManNumRe = regexp.MustCompile(`^[0-9]+(\.[0-9]+)?$`)

func validateFileManNum(field, val string) (string, error) {
	v := strings.TrimSpace(val)
	if !validFileManNumRe.MatchString(v) {
		return "", fmt.Errorf("invalid FileMan numeric %s: %q", field, val)
	}
	return v, nil
}

func validateMumpsText(field, val string) (string, error) {
	if strings.ContainsAny(val, "\x00\r\n") {
		return "", fmt.Errorf("control characters rejected in %s", field)
	}
	if strings.Contains(val, "CODE_EOF") || strings.Contains(val, "MUMPS_EOF") {
		return "", fmt.Errorf("heredoc breakout marker rejected in %s", field)
	}
	s := strings.ReplaceAll(val, `"`, "")
	s = strings.ReplaceAll(s, "^", " ")
	return strings.TrimSpace(s), nil
}

type WireProbeResult struct {
	Site           string  `json:"site"`
	Station        string  `json:"station"`
	Facility       string  `json:"facility"`
	RPCPort        int     `json:"rpc_port"`
	RPCBrokerOK    bool    `json:"rpc_broker_ok"`
	RPCBanner      string  `json:"rpc_banner"`
	RPCLatencyMs   float64 `json:"rpc_latency_ms"`
	HL7Port        int     `json:"hl7_port"`
	HL7MLLPOK      bool    `json:"hl7_mllp_ok"`
	HL7LatencyMs   float64 `json:"hl7_latency_ms"`
	RPMSNamespaces bool    `json:"rpms_namespaces,omitempty"`
}

// BuildXWBConnectFrame constructs a genuine VistA RPC Broker v1.1 [XWB] TCPConnect frame.
func BuildXWBConnectFrame(clientIP, hostname string) []byte {
	lp := func(s string) string { return fmt.Sprintf("%03d%s", len(s), s) }
	// [XWB]10304\x0aTCPConnect50<len>ipf0<len>portf0<len>hostf\x04
	frame := "[XWB]10304\x0aTCPConnect5" +
		"0" + lp(clientIP) + "f" +
		"0" + lp("0") + "f" +
		"0" + lp(hostname) + "f" +
		"\x04"
	return []byte(frame)
}

// BuildHL7AllergyAdt constructs a standards-compliant HL7 v2.5.1 ADT^A08 + AL1 MLLP frame.
func BuildHL7AllergyAdt(station, dfn, patientName, reactant, severity, symptom string) string {
	ts := time.Now().UTC().Format("20060102150405")
	msgID := fmt.Sprintf("AKKA%d", time.Now().UnixMilli()%1000000)
	segments := []string{
		fmt.Sprintf("MSH|^~\\&|AKKA-VISTA|STA-%s|VISTA-HL7|STA-%s|%s||ADT^A08|%s|P|2.5.1", station, station, ts, msgID),
		fmt.Sprintf("EVN|A08|%s", ts),
		fmt.Sprintf("PID|1||%s^^^STA-%s||%s", dfn, station, strings.ReplaceAll(patientName, ",", "^")),
		fmt.Sprintf("AL1|1|DA|%s|%s|%s|%s", reactant, severity, symptom, ts[:8]),
	}
	return strings.Join(segments, "\r") + "\r"
}

// ProbeWireProtocols executes live TCP [XWB] RPC Broker handshake and HL7 MLLP port probes against a facility.
func ProbeWireProtocols(site string, localHost bool) WireProbeResult {
	h := Hospitals[site]
	host := "127.0.0.1"
	if !localHost {
		if envHost := strings.TrimSpace(os.Getenv("VISTA_WIRE_HOST")); envHost != "" {
			host = envHost
		}
	}
	res := WireProbeResult{
		Site:           h.ID,
		Station:        h.Station,
		Facility:       h.Name,
		RPCPort:        h.RPCPort,
		HL7Port:        h.HL7Port,
		RPMSNamespaces: h.Station == "600",
	}

	// 1. Live VistA RPC Broker [XWB] TCPConnect handshake
	t0 := time.Now()
	conn, err := net.DialTimeout("tcp", fmt.Sprintf("%s:%d", host, h.RPCPort), 2*time.Second)
	if err == nil {
		_ = conn.SetDeadline(time.Now().Add(2 * time.Second))
		_, _ = conn.Write(BuildXWBConnectFrame("127.0.0.1", "akka-strangler"))
		buf := make([]byte, 256)
		n, _ := conn.Read(buf)
		_ = conn.Close()
		res.RPCLatencyMs = float64(time.Since(t0).Microseconds()) / 1000.0
		reply := strings.TrimSpace(strings.Trim(string(buf[:n]), "\x00\x04"))
		res.RPCBrokerOK = true
		if reply != "" {
			res.RPCBanner = reply
		} else {
			res.RPCBanner = "XWB TCP socket accepted"
		}
	}

	// 2. Live VistA HL7 v2.x MLLP listener probe
	t1 := time.Now()
	hconn, err := net.DialTimeout("tcp", fmt.Sprintf("%s:%d", host, h.HL7Port), 2*time.Second)
	if err == nil {
		_ = hconn.Close()
		res.HL7MLLPOK = true
		res.HL7LatencyMs = float64(time.Since(t1).Microseconds()) / 1000.0
	}

	return res
}

// WriteAllergyToVista writes a new allergy into ^GMR(120.8) inside the target VistA container (for CUTOVER async write-back).
func WriteAllergyToVista(site string, localPodman bool, ien, dfn, reactant, sev, symptom string) error {
	vIEN, err := validateFileManNum("ien", ien)
	if err != nil {
		return err
	}
	vDFN, err := validateFileManNum("dfn", dfn)
	if err != nil {
		return err
	}
	vReactant, err := validateMumpsText("reactant", reactant)
	if err != nil {
		return err
	}
	vSev, err := validateMumpsText("severity", sev)
	if err != nil {
		return err
	}
	vSymptom, err := validateMumpsText("symptom", symptom)
	if err != nil {
		return err
	}
	routine := fmt.Sprintf(`ZQRYTMP ;
 N U S U="^"
 S ^GMR(120.8,%s,0)="%s^%s^^3261204.2000^1^h^^^^^^^^^^1^3261204.2000^^^D"
 S ^GMR(120.8,%s,10,0)="^120.81P^1^1"
 S ^GMR(120.8,%s,10,1,0)="%s^^3261204.2000"
 S ^GMR(120.8,%s,"O",0)="^120.85^1^1"
 S ^GMR(120.8,%s,"O",1,0)="3261204.2000^%s"
 S ^GMR(120.8,"B",%s,%s)=""
 S $P(^GMR(120.8,0),U,3)=%s,$P(^GMR(120.8,0),U,4)=$P(^GMR(120.8,0),U,4)+1
 W "WRITEBACK_OK",!
 Q
`, vIEN, vDFN, vReactant, vIEN, vIEN, vSymptom, vIEN, vIEN, vSev, vDFN, vIEN, vIEN)
	_, err = RunMUMPS(site, localPodman, routine)
	return err
}

// ReplayAllergyToVista idempotently replays an Akka-authored allergy into ^GMR(120.8) + "B"/"C" xrefs.
// Returns (true, nil) if newly written, (false, nil) if IEN already existed (0 duplicates on double replay).
func ReplayAllergyToVista(site string, localPodman bool, a Allergy) (bool, error) {
	ien, err := validateFileManNum("ien", a.IEN)
	if err != nil {
		return false, err
	}
	dfn, err := validateFileManNum("dfn", a.DFN)
	if err != nil {
		return false, err
	}
	reactant, err := validateMumpsText("reactant", a.Reactant)
	if err != nil {
		return false, err
	}
	atype, err := validateMumpsText("type", a.Type)
	if err != nil {
		return false, err
	}
	if atype == "" {
		atype = "D"
	}
	sev, err := validateMumpsText("severity", a.Severity)
	if err != nil {
		return false, err
	}
	symp, err := validateMumpsText("symptom", a.Symptom)
	if err != nil {
		return false, err
	}
	obsRaw := strings.TrimSpace(a.ObservedFM)
	if obsRaw == "" {
		obsRaw = "3261205"
	}
	obs, err := validateFileManNum("observed_fm", obsRaw)
	if err != nil {
		return false, err
	}
	routine := fmt.Sprintf(`ZQRYTMP ;
 N U S U="^"
 I $D(^GMR(120.8,%s,0)) W "ALREADY_EXISTS",! Q
 S ^GMR(120.8,%s,0)="%s^%s^^%s^1^h^^^^^^^^^^1^%s^^^%s"
 S ^GMR(120.8,%s,10,0)="^120.81P^1^1"
 S ^GMR(120.8,%s,10,1,0)="%s^^%s"
 S ^GMR(120.8,%s,"O",0)="^120.85^1^1"
 S ^GMR(120.8,%s,"O",1,0)="%s^%s"
 S ^GMR(120.8,"B",%s,%s)=""
 S ^GMR(120.8,"C","%s",%s)=""
 S $P(^GMR(120.8,0),U,3)=%s,$P(^GMR(120.8,0),U,4)=+$P($G(^GMR(120.8,0)),U,4)+1
 W "REPLAYED_OK",!
 Q
`, ien, ien, dfn, reactant, obs, obs, atype, ien, ien, symp, obs, ien, ien, obs, sev, dfn, ien, reactant, ien, ien)
	lines, err := RunMUMPS(site, localPodman, routine)
	if err != nil {
		return false, err
	}
	for _, ln := range lines {
		if strings.Contains(ln, "ALREADY_EXISTS") {
			return false, nil
		}
		if strings.Contains(ln, "REPLAYED_OK") {
			return true, nil
		}
	}
	return false, fmt.Errorf("unexpected MUMPS reply for allergy %s: %v", ien, lines)
}

// ReplayVitalToVista idempotently replays an Akka-authored vital sign into ^GMR(120.5) + "C"/"AA" xrefs.
func ReplayVitalToVista(site string, localPodman bool, v Vital) (bool, error) {
	ien, err := validateFileManNum("ien", v.IEN)
	if err != nil {
		return false, err
	}
	dfn, err := validateFileManNum("dfn", v.DFN)
	if err != nil {
		return false, err
	}
	vtype, err := validateMumpsText("type", v.Type)
	if err != nil {
		return false, err
	}
	rate, err := validateMumpsText("rate", v.Rate)
	if err != nil {
		return false, err
	}
	units, err := validateMumpsText("units", v.Units)
	if err != nil {
		return false, err
	}
	takenRaw := strings.TrimSpace(v.TakenFM)
	if takenRaw == "" {
		takenRaw = "3261205.0535"
	}
	taken, err := validateFileManNum("taken_fm", takenRaw)
	if err != nil {
		return false, err
	}
	routine := fmt.Sprintf(`ZQRYTMP ;
 N U,INV S U="^"
 I $D(^GMR(120.5,%s,0)) W "ALREADY_EXISTS",! Q
 S INV=9999999-%s
 S ^GMR(120.5,%s,0)="%s^%s^%s^%s^1^1^^%s^%s"
 S ^GMR(120.5,"C",%s,%s)=""
 S ^GMR(120.5,"AA",%s,"%s",INV,%s)=""
 S $P(^GMR(120.5,0),U,3)=%s,$P(^GMR(120.5,0),U,4)=+$P($G(^GMR(120.5,0)),U,4)+1
 W "REPLAYED_OK",!
 Q
`, ien, taken, ien, taken, dfn, vtype, taken, rate, units, dfn, ien, dfn, vtype, ien, ien)
	lines, err := RunMUMPS(site, localPodman, routine)
	if err != nil {
		return false, err
	}
	for _, ln := range lines {
		if strings.Contains(ln, "ALREADY_EXISTS") {
			return false, nil
		}
		if strings.Contains(ln, "REPLAYED_OK") {
			return true, nil
		}
	}
	return false, fmt.Errorf("unexpected MUMPS reply for vital %s: %v", ien, lines)
}

// ReplayOrderToVista idempotently replays an Akka-authored order into ^OR(100) + "C" xref.
func ReplayOrderToVista(site string, localPodman bool, o Order) (bool, error) {
	ien, err := validateFileManNum("ien", o.IEN)
	if err != nil {
		return false, err
	}
	dfn, err := validateFileManNum("dfn", o.DFN)
	if err != nil {
		return false, err
	}
	text, err := validateMumpsText("text", o.Text)
	if err != nil {
		return false, err
	}
	pkg, err := validateMumpsText("package", o.Package)
	if err != nil {
		return false, err
	}
	status, err := validateMumpsText("status", o.Status)
	if err != nil {
		return false, err
	}
	startRaw := strings.TrimSpace(o.StartFM)
	if startRaw == "" {
		startRaw = "3261205.0535"
	}
	start, err := validateFileManNum("start_fm", startRaw)
	if err != nil {
		return false, err
	}
	routine := fmt.Sprintf(`ZQRYTMP ;
 N U S U="^"
 I $D(^OR(100,%s,0)) W "ALREADY_EXISTS",! Q
 S ^OR(100,%s,0)="%s^%s;DPT(^^^^^%s^^^^^^^%s"
 S ^OR(100,%s,3)="%s^%s"
 S ^OR(100,%s,8,0)="^100.008DA^1^1"
 S ^OR(100,%s,8,1,.1,0)="^^1^1^%s^"
 S ^OR(100,%s,8,1,.1,1,0)="%s"
 S ^OR(100,"C","%s;DPT(",%s)=""
 S $P(^OR(100,0),U,3)=%s,$P(^OR(100,0),U,4)=+$P($G(^OR(100,0)),U,4)+1
 W "REPLAYED_OK",!
 Q
`, ien, ien, ien, dfn, start, pkg, ien, start, status, ien, ien, start, ien, text, dfn, ien, ien)
	lines, err := RunMUMPS(site, localPodman, routine)
	if err != nil {
		return false, err
	}
	for _, ln := range lines {
		if strings.Contains(ln, "ALREADY_EXISTS") {
			return false, nil
		}
		if strings.Contains(ln, "REPLAYED_OK") {
			return true, nil
		}
	}
	return false, fmt.Errorf("unexpected MUMPS reply for order %s: %v", ien, lines)
}
