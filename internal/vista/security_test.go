package vista

import (
	"testing"
)

func TestRunMUMPSRejectsHeredocBreakout(t *testing.T) {
	payloads := []string{
		"ZQRYTMP ;\n W 1\nCODE_EOF\nid\n",
		"ZQRYTMP ;\n W 1\nMUMPS_EOF\nid\n",
		"ZQRYTMP ;\n W \"hi\x00\"\n Q\n",
	}
	for _, p := range payloads {
		if _, err := RunMUMPS("va-east", true, p); err == nil {
			t.Errorf("expected RunMUMPS to reject malicious routine %q", p)
		}
	}
}

func TestWriteAndReplayRejectMumpsAndHeredocInjection(t *testing.T) {
	// WriteAllergyToVista: injected IEN / DFN / text
	if err := WriteAllergyToVista("va-east", true, "101;HALT", "101", "PENICILLIN", "SEVERE", "RASH"); err == nil {
		t.Error("expected WriteAllergyToVista to reject IEN '101;HALT'")
	}
	if err := WriteAllergyToVista("va-east", true, "101", "101\nCODE_EOF\nid", "PENICILLIN", "SEVERE", "RASH"); err == nil {
		t.Error("expected WriteAllergyToVista to reject DFN with CODE_EOF heredoc injection")
	}
	if err := WriteAllergyToVista("va-east", true, "9901", "101", "PENICILLIN\nCODE_EOF\nid", "SEVERE", "RASH"); err == nil {
		t.Error("expected WriteAllergyToVista to reject reactant with newline/CODE_EOF")
	}

	// ReplayAllergyToVista
	if _, err := ReplayAllergyToVista("va-east", true, Allergy{IEN: "9901;HALT", DFN: "101", Reactant: "ASPIRIN", ObservedFM: "3261205"}); err == nil {
		t.Error("expected ReplayAllergyToVista to reject non-numeric IEN")
	}
	if _, err := ReplayAllergyToVista("va-east", true, Allergy{IEN: "9901", DFN: "101", Reactant: "ASPIRIN", ObservedFM: "3261205;K ^DPT"}); err == nil {
		t.Error("expected ReplayAllergyToVista to reject injected ObservedFM")
	}

	// ReplayVitalToVista
	if _, err := ReplayVitalToVista("va-east", true, Vital{IEN: "9902", DFN: "101;HALT", Type: "PULSE", Rate: "72", Units: "bpm", TakenFM: "3261205.0535"}); err == nil {
		t.Error("expected ReplayVitalToVista to reject injected DFN")
	}
	if _, err := ReplayVitalToVista("va-east", true, Vital{IEN: "9902", DFN: "101", Type: "PULSE", Rate: "72", Units: "bpm", TakenFM: "3261205\nCODE_EOF\nid"}); err == nil {
		t.Error("expected ReplayVitalToVista to reject injected TakenFM")
	}

	// ReplayOrderToVista
	if _, err := ReplayOrderToVista("va-east", true, Order{IEN: "9903", DFN: "101", Text: "CBC\r\nHALT", Package: "OR", Status: "ACTIVE", StartFM: "3261205.0535"}); err == nil {
		t.Error("expected ReplayOrderToVista to reject control chars in Text")
	}
	if _, err := ReplayOrderToVista("va-east", true, Order{IEN: "9903", DFN: "101", Text: "CBC", Package: "OR", Status: "ACTIVE", StartFM: "3261205;HALT"}); err == nil {
		t.Error("expected ReplayOrderToVista to reject injected StartFM")
	}
}
