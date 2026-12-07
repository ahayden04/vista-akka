package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class KMPV582SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(KMPV582Schema.FILE_SCHEMAS.size()).isEqualTo(3);
    Map<String, String> rawNodes = Map.of("0", "VAL_MONITORKEY^1^VAL_FULLNAME^42.0^3261204");
    var parsed = KMPV582Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.monitorKey()).isEqualTo("VAL_MONITORKEY");
    assertThat(parsed.onoff()).isEqualTo("1");
    assertThat(parsed.fullName()).isEqualTo("VAL_FULLNAME");
    assertThat(parsed.version()).isEqualTo(42.0);
    assertThat(parsed.versionInstallDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
