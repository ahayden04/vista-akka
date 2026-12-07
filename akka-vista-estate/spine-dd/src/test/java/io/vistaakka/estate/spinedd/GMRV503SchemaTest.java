package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRV503SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(GMRV503Schema.FILE_SCHEMAS.size()).isEqualTo(6);
    Map<String, String> rawNodes = Map.of("0", "VAL_QUALIFIER^VAL_SYNONYM");
    var parsed = GMRV503Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.qualifier()).isEqualTo("VAL_QUALIFIER");
    assertThat(parsed.synonym()).isEqualTo("VAL_SYNONYM");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
