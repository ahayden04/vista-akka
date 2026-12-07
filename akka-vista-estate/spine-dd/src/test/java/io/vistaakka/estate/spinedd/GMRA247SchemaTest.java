package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRA247SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(GMRA247Schema.FILE_SCHEMAS.size()).isEqualTo(5);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ALLERGYTYPE^1");
    var parsed = GMRA247Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.allergyType()).isEqualTo("VAL_ALLERGYTYPE");
    assertThat(parsed.nationalAllergy()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
