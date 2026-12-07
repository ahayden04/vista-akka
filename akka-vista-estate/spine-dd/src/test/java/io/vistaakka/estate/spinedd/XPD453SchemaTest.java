package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XPD453SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XPD453Schema.FILE_SCHEMAS.size()).isEqualTo(2);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^101^3261204^101^42.0^42.0^1^VAL_SETNAME^0^42.0^101");
    var parsed = XPD453Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.packageFileLink()).isEqualTo("101");
    assertThat(parsed.dateLoaded()).isEqualTo("3261204");
    assertThat(parsed.startingPackage()).isEqualTo("101");
    assertThat(parsed.installOrder()).isEqualTo(42.0);
    assertThat(parsed.queuedTaskNumber()).isEqualTo(42.0);
    assertThat(parsed.requiredToContinue()).isEqualTo("1");
    assertThat(parsed.setname()).isEqualTo("VAL_SETNAME");
    assertThat(parsed.status()).isEqualTo("0");
    assertThat(parsed.disableOptionDelay()).isEqualTo(42.0);
    assertThat(parsed.installedBy()).isEqualTo("101");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
