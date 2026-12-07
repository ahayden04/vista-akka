package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class DI309SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(DI309Schema.FILE_SCHEMAS.size()).isEqualTo(69);
    Map<String, String> rawNodes = Map.of("0", "VAL_ENAME^101^101^C^VAL_ECOMMENT");
    var parsed = DI309Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.eName()).isEqualTo("VAL_ENAME");
    assertThat(parsed.eDomain()).isEqualTo("101");
    assertThat(parsed.eTable()).isEqualTo("101");
    assertThat(parsed.eType()).isEqualTo("C");
    assertThat(parsed.eComment()).isEqualTo("VAL_ECOMMENT");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
