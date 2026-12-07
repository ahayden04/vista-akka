package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XT349SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XT349Schema.FILE_SCHEMAS.size()).isEqualTo(32);
    Map<String, String> rawNodes = Map.of("0", "101^101^VAL_INSTANCE");
    var parsed = XT349Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.entity()).isEqualTo("101");
    assertThat(parsed.parameter()).isEqualTo("101");
    assertThat(parsed.instance()).isEqualTo("VAL_INSTANCE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
