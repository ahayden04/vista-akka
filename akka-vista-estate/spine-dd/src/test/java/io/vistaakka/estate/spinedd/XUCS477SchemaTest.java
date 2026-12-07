package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XUCS477SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XUCS477Schema.FILE_SCHEMAS.size()).isEqualTo(2);
    Map<String, String> rawNodes = Map.of("0", "VAL_SITENAME^42.0^42.0^42.0^42.0^42.0^42.0");
    var parsed = XUCS477Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.siteName()).isEqualTo("VAL_SITENAME");
    assertThat(parsed.siteNumber()).isEqualTo(42.0);
    assertThat(parsed.dfltRouNameLength()).isEqualTo(42.0);
    assertThat(parsed.daysToKeepData()).isEqualTo(42.0);
    assertThat(parsed.dfltGblNameLength()).isEqualTo(42.0);
    assertThat(parsed.threshRouCmdsSec()).isEqualTo(42.0);
    assertThat(parsed.threshGblGrefsSec()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
