package vista

import (
	"bytes"
	"encoding/json"
	"fmt"
	"os/exec"
	"sort"
	"strings"
)

type Hospital struct {
	ID        string `json:"id"`
	Host      string `json:"host"`
	Container string `json:"container"`
	Station   string `json:"station"`
	Name      string `json:"name"`
	RPCPort   int    `json:"rpc_port"`
	HL7Port   int    `json:"hl7_port"`
	WebPort   int    `json:"web_port"`
}

var Hospitals = map[string]Hospital{
	"va-east":    {ID: "va-east", Host: "vista-node", Container: "va-east", Station: "500", Name: "VA BOSTON HEALTHCARE SYSTEM", RPCPort: 9431, HL7Port: 5011, WebPort: 9081},
	"va-west":    {ID: "va-west", Host: "vista-node", Container: "va-west", Station: "501", Name: "VA PALO ALTO HEALTH CARE SYSTEM", RPCPort: 9432, HL7Port: 5012, WebPort: 9082},
	"va-south":   {ID: "va-south", Host: "vista-node", Container: "va-south", Station: "502", Name: "VA CENTRAL TEXAS HEALTH CARE SYSTEM", RPCPort: 9433, HL7Port: 5013, WebPort: 9083},
	"ihs-navajo": {ID: "ihs-navajo", Host: "vista-node", Container: "ihs-navajo", Station: "600", Name: "IHS CHINLE COMPREHENSIVE HEALTH CARE FACILITY (RPMS)", RPCPort: 9434, HL7Port: 5014, WebPort: 9084},
}

type Patient struct {
	DFN   string `json:"dfn"`
	Name  string `json:"name"`
	Sex   string `json:"sex"`
	DOBFM string `json:"dob_fm"`
	SSN   string `json:"ssn"`
	ICN   string `json:"icn"`
	City  string `json:"city"`
	State string `json:"state"`
}

type Allergy struct {
	IEN        string `json:"ien"`
	DFN        string `json:"dfn"`
	Reactant   string `json:"reactant"`
	Type       string `json:"type"`
	Severity   string `json:"severity"`
	Symptom    string `json:"symptom"`
	ObservedFM string `json:"observed_fm"`
}

type Vital struct {
	IEN     string `json:"ien"`
	DFN     string `json:"dfn"`
	Type    string `json:"type"`
	Rate    string `json:"rate"`
	Units   string `json:"units"`
	TakenFM string `json:"taken_fm"`
}

type Medication struct {
	IEN      string `json:"ien"`
	DFN      string `json:"dfn"`
	RxNumber string `json:"rx_number"`
	Drug     string `json:"drug"`
	RxNorm   string `json:"rxnorm"`
	Sig      string `json:"sig"`
	Status   string `json:"status"`
}

type Order struct {
	IEN     string `json:"ien"`
	DFN     string `json:"dfn"`
	Text    string `json:"text"`
	Package string `json:"package"`
	Status  string `json:"status"`
	StartFM string `json:"start_fm"`
}

type Note struct {
	IEN    string `json:"ien"`
	DFN    string `json:"dfn"`
	Title  string `json:"title"`
	DateFM string `json:"date_fm"`
	Body   string `json:"body"`
}

type Lab struct {
	DFN      string `json:"dfn"`
	IDT      string `json:"idt"`
	Test     string `json:"test"`
	LOINC    string `json:"loinc"`
	Value    string `json:"value"`
	Units    string `json:"units"`
	Flag     string `json:"flag"`
	RefRange string `json:"ref_range"`
}

type SiteSnapshot struct {
	Site        string       `json:"site"`
	Station     string       `json:"station"`
	Facility    string       `json:"facility"`
	Patients    []Patient    `json:"patients"`
	Allergies   []Allergy    `json:"allergies"`
	Vitals      []Vital      `json:"vitals"`
	Medications []Medication `json:"medications"`
	Orders      []Order      `json:"orders"`
	Notes       []Note       `json:"notes"`
	Labs        []Lab        `json:"labs"`
}

const mumpsDumpRoutine = `ZQRYTMP ;
 N DFN,N0,N11,MPI,I,A0,V0,M0,O0,T0,IDT,SEQ,U S U="^"
 S DFN=0 F  S DFN=$O(^DPT(DFN)) Q:+DFN=0  D
 . S N0=$G(^DPT(DFN,0)),N11=$G(^DPT(DFN,.11)),MPI=$G(^DPT(DFN,"MPI"))
 . W "PAT|",DFN,"|",$P(N0,U,1),"|",$P(N0,U,2),"|",$P(N0,U,3),"|",$P(N0,U,9),"|",$P(MPI,U,1),"|",$P(N11,U,4),"|",$P(N11,U,5),!
 S I=0 F  S I=$O(^GMR(120.8,I)) Q:+I=0  D
 . S A0=$G(^GMR(120.8,I,0))
 . W "ALG|",I,"|",$P(A0,U,1),"|",$P(A0,U,2),"|",$P(A0,U,20),"|",$P($G(^GMR(120.8,I,"O",1,0)),U,2),"|",$P($G(^GMR(120.8,I,10,1,0)),U,1),"|",$P(A0,U,4),!
 S I=0 F  S I=$O(^GMR(120.5,I)) Q:+I=0  D
 . S V0=$G(^GMR(120.5,I,0))
 . W "VIT|",I,"|",$P(V0,U,2),"|",$P(V0,U,3),"|",$P(V0,U,8),"|",$P(V0,U,9),"|",$P(V0,U,1),!
 S I=0 F  S I=$O(^PSRX(I)) Q:+I=0  D
 . S M0=$G(^PSRX(I,0))
 . W "MED|",I,"|",$P(M0,U,2),"|",$P(M0,U,1),"|",$P(M0,U,6),"|",$P($G(^PSRX(I,"RXNORM")),U,1),"|",$P($G(^PSRX(I,"SIG")),U,1),"|",$G(^PSRX(I,"STA")),!
 S I=0 F  S I=$O(^OR(100,I)) Q:+I=0  D
 . S O0=$G(^OR(100,I,0))
 . W "ORD|",I,"|",+$P(O0,U,2),"|",$G(^OR(100,I,8,1,.1,1,0)),"|",$P(O0,U,14),"|",$P($G(^OR(100,I,3)),U,2),"|",$P(O0,U,7),!
 S I=0 F  S I=$O(^TIU(8925,I)) Q:+I=0  D
 . S T0=$G(^TIU(8925,I,0))
 . W "NOT|",I,"|",$P(T0,U,2),"|",$P(T0,U,1),"|",$P(T0,U,7),"|",$G(^TIU(8925,I,"TEXT",1,0)),!
 S DFN=0 F  S DFN=$O(^LR(DFN)) Q:+DFN=0  D
 . S IDT=0 F  S IDT=$O(^LR(DFN,"CH",IDT)) Q:+IDT=0  D
 . . S SEQ=1 F  S SEQ=$O(^LR(DFN,"CH",IDT,SEQ)) Q:+SEQ=0  D
 . . . N L0 S L0=$G(^LR(DFN,"CH",IDT,SEQ))
 . . . W "LAB|",DFN,"|",IDT,"|",$P(L0,U,3),"|",$P(L0,U,4),"|",$P(L0,U,1),"|",$P(L0,U,5),"|",$P(L0,U,2),"|",$P(L0,U,6),!
 Q
`

// ValidateMumpsRoutine rejects heredoc breakout markers and NUL bytes before executing MUMPS code.
func ValidateMumpsRoutine(routine string) error {
	if strings.ContainsRune(routine, '\x00') {
		return fmt.Errorf("mumps routine rejected: contains NUL byte")
	}
	if strings.Contains(routine, "CODE_EOF") || strings.Contains(routine, "MUMPS_EOF") {
		return fmt.Errorf("mumps routine rejected: contains heredoc breakout marker")
	}
	return nil
}

// RunMUMPS executes a MUMPS routine inside a VistA container (locally via podman or remotely via ssh).
func RunMUMPS(site string, localPodman bool, routine string) ([]string, error) {
	if err := ValidateMumpsRoutine(routine); err != nil {
		return nil, err
	}
	h, ok := Hospitals[site]
	if !ok {
		return nil, fmt.Errorf("unknown site: %s", site)
	}
	inner := fmt.Sprintf("podman exec -i %s bash -s <<'MUMPS_EOF'\ncat > /home/vehu/p/ZQRYTMP.m <<'CODE_EOF'\n%s\nCODE_EOF\nchown vehu:vehu /home/vehu/p/ZQRYTMP.m\nsu - vehu -c 'source /home/vehu/etc/env && yottadb -run ZQRYTMP'\nMUMPS_EOF\n", h.Container, strings.TrimSpace(routine))

	var cmd *exec.Cmd
	if localPodman {
		cmd = exec.Command("bash", "-s")
	} else {
		cmd = exec.Command("ssh", "-o", "BatchMode=yes", h.Host, "bash", "-s")
	}
	cmd.Stdin = strings.NewReader(inner)
	var out, errBuf bytes.Buffer
	cmd.Stdout = &out
	cmd.Stderr = &errBuf
	if err := cmd.Run(); err != nil {
		return nil, fmt.Errorf("mumps exec failed (%s): %w: %s", site, err, errBuf.String())
	}
	var lines []string
	for _, ln := range strings.Split(out.String(), "\n") {
		if s := strings.TrimSpace(ln); s != "" {
			lines = append(lines, s)
		}
	}
	return lines, nil
}

func SnapshotSite(site string, localPodman bool) (*SiteSnapshot, error) {
	h, ok := Hospitals[site]
	if !ok {
		return nil, fmt.Errorf("unknown site: %s", site)
	}
	lines, err := RunMUMPS(site, localPodman, mumpsDumpRoutine)
	if err != nil {
		return nil, err
	}
	snap := &SiteSnapshot{
		Site:        site,
		Station:     h.Station,
		Facility:    h.Name,
		Patients:    []Patient{},
		Allergies:   []Allergy{},
		Vitals:      []Vital{},
		Medications: []Medication{},
		Orders:      []Order{},
		Notes:       []Note{},
		Labs:        []Lab{},
	}
	for _, ln := range lines {
		p := strings.Split(ln, "|")
		switch p[0] {
		case "PAT":
			if len(p) >= 9 {
				snap.Patients = append(snap.Patients, Patient{DFN: p[1], Name: p[2], Sex: p[3], DOBFM: p[4], SSN: p[5], ICN: p[6], City: p[7], State: p[8]})
			}
		case "ALG":
			if len(p) >= 8 {
				snap.Allergies = append(snap.Allergies, Allergy{IEN: p[1], DFN: p[2], Reactant: p[3], Type: p[4], Severity: p[5], Symptom: p[6], ObservedFM: p[7]})
			}
		case "VIT":
			if len(p) >= 7 {
				snap.Vitals = append(snap.Vitals, Vital{IEN: p[1], DFN: p[2], Type: p[3], Rate: p[4], Units: p[5], TakenFM: p[6]})
			}
		case "MED":
			if len(p) >= 8 {
				snap.Medications = append(snap.Medications, Medication{IEN: p[1], DFN: p[2], RxNumber: p[3], Drug: p[4], RxNorm: p[5], Sig: p[6], Status: p[7]})
			}
		case "ORD":
			if len(p) >= 7 {
				snap.Orders = append(snap.Orders, Order{IEN: p[1], DFN: p[2], Text: p[3], Package: p[4], Status: p[5], StartFM: p[6]})
			}
		case "NOT":
			if len(p) >= 6 {
				snap.Notes = append(snap.Notes, Note{IEN: p[1], DFN: p[2], Title: p[3], DateFM: p[4], Body: p[5]})
			}
		case "LAB":
			if len(p) >= 9 {
				snap.Labs = append(snap.Labs, Lab{DFN: p[1], IDT: p[2], Test: p[3], LOINC: p[4], Value: p[5], Units: p[6], Flag: p[7], RefRange: p[8]})
			}
		}
	}
	return snap, nil
}

// DiffField represents one canonical mismatch between VistA and Akka responses.
type DiffField struct {
	Field string `json:"field"`
	Vista any    `json:"vista"`
	Akka  any    `json:"akka"`
}

type ParityResult struct {
	Matched bool        `json:"matched"`
	Diffs   []DiffField `json:"diffs"`
}

var defaultIgnoreKeys = map[string]bool{
	"timestamp":          true,
	"captured_at":        true,
	"message_control_id": true,
	"event_seq":          true,
}

func canonicalize(v any) any {
	switch x := v.(type) {
	case map[string]any:
		out := make(map[string]any, len(x))
		for k, val := range x {
			if defaultIgnoreKeys[k] {
				continue
			}
			out[k] = canonicalize(val)
		}
		return out
	case []any:
		out := make([]any, len(x))
		for i, item := range x {
			out[i] = canonicalize(item)
		}
		sort.Slice(out, func(i, j int) bool {
			bi, _ := json.Marshal(out[i])
			bj, _ := json.Marshal(out[j])
			return string(bi) < string(bj)
		})
		return out
	case string:
		return strings.TrimSpace(x)
	default:
		return v
	}
}

func toGeneric(v any) any {
	b, _ := json.Marshal(v)
	var out any
	_ = json.Unmarshal(b, &out)
	return canonicalize(out)
}

func DiffPayloads(vistaObj, akkaObj any) ParityResult {
	v := toGeneric(vistaObj)
	a := toGeneric(akkaObj)
	vb, _ := json.Marshal(v)
	ab, _ := json.Marshal(a)
	if bytes.Equal(vb, ab) {
		return ParityResult{Matched: true, Diffs: []DiffField{}}
	}
	var diffs []DiffField
	vm, vok := v.(map[string]any)
	am, aok := a.(map[string]any)
	if vok && aok {
		keys := map[string]bool{}
		for k := range vm {
			keys[k] = true
		}
		for k := range am {
			keys[k] = true
		}
		sorted := make([]string, 0, len(keys))
		for k := range keys {
			sorted = append(sorted, k)
		}
		sort.Strings(sorted)
		for _, k := range sorted {
			b1, _ := json.Marshal(vm[k])
			b2, _ := json.Marshal(am[k])
			if !bytes.Equal(b1, b2) {
				diffs = append(diffs, DiffField{Field: k, Vista: vm[k], Akka: am[k]})
			}
		}
	} else {
		diffs = append(diffs, DiffField{Field: "$root", Vista: v, Akka: a})
	}
	return ParityResult{Matched: false, Diffs: diffs}
}
