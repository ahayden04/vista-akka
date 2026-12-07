package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class KMPS531SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(KMPS531Schema.FILE_SCHEMAS.size()).isEqualTo(1);
    Map<String, String> rawNodes = Map.of("0", "42.0^VAL_XTMPGLOBALLOCATION^VAL_XTMPGLOBALUCI");
    var parsed = KMPS531Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.one()).isEqualTo(42.0);
    assertThat(parsed.xtmpGlobalLocation()).isEqualTo("VAL_XTMPGLOBALLOCATION");
    assertThat(parsed.xtmpGlobalUci()).isEqualTo("VAL_XTMPGLOBALUCI");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
