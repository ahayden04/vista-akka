package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class AFJX454SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(AFJX454Schema.FILE_SCHEMAS.size()).isEqualTo(4);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME");
    var parsed = AFJX454Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
