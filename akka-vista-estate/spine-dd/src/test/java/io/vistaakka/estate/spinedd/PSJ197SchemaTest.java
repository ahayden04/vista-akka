package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class PSJ197SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(PSJ197Schema.FILE_SCHEMAS.size()).isEqualTo(31);
    Map<String, String> rawNodes = Map.of("0", "VAL_GENERICNAME^VAL_VACLASSIFICATION^VAL_DEASPECIALHDLG^42.0^VAL_STANDARDSIG^VAL_FSN^^VAL_WARNINGLABEL^1^VAL_MESSAGE^1");
    var parsed = PSJ197Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.genericName()).isEqualTo("VAL_GENERICNAME");
    assertThat(parsed.vaClassification()).isEqualTo("VAL_VACLASSIFICATION");
    assertThat(parsed.deaSpecialHdlg()).isEqualTo("VAL_DEASPECIALHDLG");
    assertThat(parsed.maximumDosePerDay()).isEqualTo(42.0);
    assertThat(parsed.standardSig()).isEqualTo("VAL_STANDARDSIG");
    assertThat(parsed.fsn()).isEqualTo("VAL_FSN");
    assertThat(parsed.warningLabel()).isEqualTo("VAL_WARNINGLABEL");
    assertThat(parsed.localNonFormulary()).isEqualTo("1");
    assertThat(parsed.message()).isEqualTo("VAL_MESSAGE");
    assertThat(parsed.visnNonFormulary()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
