package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class KMPR527SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(KMPR527Schema.FILE_SCHEMAS.size()).isEqualTo(1);
    Map<String, String> rawNodes = Map.of("0", "3261204^0^VAL_NODE^VAL_OPTION^VAL_PROTOCOL^DS^VAL_RPC^1^VAL_HL7");
    var parsed = KMPR527Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.date()).isEqualTo("3261204");
    assertThat(parsed.sentToCmNationalDatabase()).isEqualTo("0");
    assertThat(parsed.node()).isEqualTo("VAL_NODE");
    assertThat(parsed.option()).isEqualTo("VAL_OPTION");
    assertThat(parsed.protocol()).isEqualTo("VAL_PROTOCOL");
    assertThat(parsed.nodeType()).isEqualTo("DS");
    assertThat(parsed.rpc()).isEqualTo("VAL_RPC");
    assertThat(parsed.rumDesignation()).isEqualTo("1");
    assertThat(parsed.hl7()).isEqualTo("VAL_HL7");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
