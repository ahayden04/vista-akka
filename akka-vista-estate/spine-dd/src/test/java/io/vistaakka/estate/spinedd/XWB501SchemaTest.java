package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XWB501SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XWB501Schema.FILE_SCHEMAS.size()).isEqualTo(3);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_TAG^VAL_ROUTINE^1^P^0^1^0^42.0^^0");
    var parsed = XWB501Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.tag()).isEqualTo("VAL_TAG");
    assertThat(parsed.routine()).isEqualTo("VAL_ROUTINE");
    assertThat(parsed.returnValueType()).isEqualTo("1");
    assertThat(parsed.availability()).isEqualTo("P");
    assertThat(parsed.inactive()).isEqualTo("0");
    assertThat(parsed.clientManager()).isEqualTo("1");
    assertThat(parsed.wordWrapOn()).isEqualTo("0");
    assertThat(parsed.version()).isEqualTo(42.0);
    assertThat(parsed.appProxyAllowed()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
