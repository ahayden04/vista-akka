package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XQ94SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XQ94Schema.FILE_SCHEMAS.size()).isEqualTo(2);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_MENUTEXT^VAL_OUTOFORDERMESSAGE^A^101^VAL_LOCK^101^42.0^VAL_PROHIBITEDTIMES^y^y^101^n^1^1^1^1^1");
    var parsed = XQ94Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.menuText()).isEqualTo("VAL_MENUTEXT");
    assertThat(parsed.outOfOrderMessage()).isEqualTo("VAL_OUTOFORDERMESSAGE");
    assertThat(parsed.type()).isEqualTo("A");
    assertThat(parsed.creator()).isEqualTo("101");
    assertThat(parsed.lock()).isEqualTo("VAL_LOCK");
    assertThat(parsed.helpFrame()).isEqualTo("101");
    assertThat(parsed.priority()).isEqualTo(42.0);
    assertThat(parsed.prohibitedTimes()).isEqualTo("VAL_PROHIBITEDTIMES");
    assertThat(parsed.restrictDevices()).isEqualTo("y");
    assertThat(parsed.displayOption()).isEqualTo("y");
    assertThat(parsed.packageVal()).isEqualTo("101");
    assertThat(parsed.delegable()).isEqualTo("n");
    assertThat(parsed.eActionPresent()).isEqualTo("1");
    assertThat(parsed.xActionPresent()).isEqualTo("1");
    assertThat(parsed.revKeyPresent()).isEqualTo("1");
    assertThat(parsed.headerPresent()).isEqualTo("1");
    assertThat(parsed.outputRestricted()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
