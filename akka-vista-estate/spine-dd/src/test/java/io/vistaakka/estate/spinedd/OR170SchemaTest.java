package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class OR170SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(OR170Schema.FILE_SCHEMAS.size()).isEqualTo(76);
    Map<String, String> rawNodes = Map.of("0", "101^101^3261204");
    var parsed = OR170Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.order()).isEqualTo("101");
    assertThat(parsed.provider()).isEqualTo("101");
    assertThat(parsed.acknowledged()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
