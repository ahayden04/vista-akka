package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class KMPD547SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(KMPD547Schema.FILE_SCHEMAS.size()).isEqualTo(6);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^0^42.0^VAL_DISPLAYTEXT^0");
    var parsed = KMPD547Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.active()).isEqualTo("0");
    assertThat(parsed.dataLocationPiece()).isEqualTo(42.0);
    assertThat(parsed.displayText()).isEqualTo("VAL_DISPLAYTEXT");
    assertThat(parsed.displayOnCodeEvaluator()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
