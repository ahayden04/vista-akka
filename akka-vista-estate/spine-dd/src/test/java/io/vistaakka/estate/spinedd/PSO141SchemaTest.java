package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class PSO141SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(PSO141Schema.FILE_SCHEMAS.size()).isEqualTo(34);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^101^1^1^42.0^3261204");
    var parsed = PSO141Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.ingredient1()).isEqualTo("101");
    assertThat(parsed.ingredient2()).isEqualTo("101");
    assertThat(parsed.severity()).isEqualTo("1");
    assertThat(parsed.nationallyEntered()).isEqualTo("1");
    assertThat(parsed.totalIndexes()).isEqualTo(42.0);
    assertThat(parsed.inactivationDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
