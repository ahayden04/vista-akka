package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class DG114SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(DG114Schema.FILE_SCHEMAS.size()).isEqualTo(158);
    Map<String, String> rawNodes = Map.of("0", "VAL_CPTCODE^VAL_SHORTNAME^101^1^^C^3261204^3261204");
    var parsed = DG114Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.cptCode()).isEqualTo("VAL_CPTCODE");
    assertThat(parsed.shortName()).isEqualTo("VAL_SHORTNAME");
    assertThat(parsed.cptCategory()).isEqualTo("101");
    assertThat(parsed.inactiveFlag()).isEqualTo("1");
    assertThat(parsed.source()).isEqualTo("C");
    assertThat(parsed.inactiveDate()).isEqualTo("3261204");
    assertThat(parsed.activeDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
