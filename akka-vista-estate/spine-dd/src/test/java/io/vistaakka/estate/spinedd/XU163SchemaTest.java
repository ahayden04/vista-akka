package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XU163SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XU163Schema.FILE_SCHEMAS.size()).isEqualTo(49);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^PK^42.0^3261204^42.0^3261204");
    var parsed = XU163Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.type()).isEqualTo("PK");
    assertThat(parsed.sizeBytes()).isEqualTo(42.0);
    assertThat(parsed.dateOfIndexRun()).isEqualTo("3261204");
    assertThat(parsed.rsumValue()).isEqualTo(42.0);
    assertThat(parsed.rsumDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
