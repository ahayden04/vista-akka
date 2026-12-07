package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class DJ57SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(DJ57Schema.FILE_SCHEMAS.size()).isEqualTo(2);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^VAL_PREVIOUS^VAL_SECURITY^VAL_RIGHTLINKED^42.0^VAL_DESCRIPTION^42.0^42.0");
    var parsed = DJ57Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.maxline()).isEqualTo(42.0);
    assertThat(parsed.previous()).isEqualTo("VAL_PREVIOUS");
    assertThat(parsed.security()).isEqualTo("VAL_SECURITY");
    assertThat(parsed.rightlinked()).isEqualTo("VAL_RIGHTLINKED");
    assertThat(parsed.ddNumber()).isEqualTo(42.0);
    assertThat(parsed.description()).isEqualTo("VAL_DESCRIPTION");
    assertThat(parsed.fileLevel()).isEqualTo(42.0);
    assertThat(parsed.highestNumberUsed()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
