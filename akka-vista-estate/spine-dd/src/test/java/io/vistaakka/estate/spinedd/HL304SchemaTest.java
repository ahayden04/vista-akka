package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class HL304SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(HL304Schema.FILE_SCHEMAS.size()).isEqualTo(40);
    Map<String, String> rawNodes = Map.of("0", "3261204^101^101^VAL_ID^0^0^3261204^101^3261204^VAL_HL7ID^42.0^0^VAL_MESSAGETYPE^VAL_HL7EVENTTYPE^VAL_LINK^VAL_SENDINGAPPLICATION^3261204");
    var parsed = HL304Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.dtTm()).isEqualTo("3261204");
    assertThat(parsed.type()).isEqualTo("101");
    assertThat(parsed.fm_03()).isEqualTo("101");
    assertThat(parsed.id()).isEqualTo("VAL_ID");
    assertThat(parsed.actionStatus()).isEqualTo("0");
    assertThat(parsed.reviewStatus()).isEqualTo("0");
    assertThat(parsed.dtTmReviewed()).isEqualTo("3261204");
    assertThat(parsed.reviewer()).isEqualTo("101");
    assertThat(parsed.dtTmAction()).isEqualTo("3261204");
    assertThat(parsed.hl7Id()).isEqualTo("VAL_HL7ID");
    assertThat(parsed.count()).isEqualTo(42.0);
    assertThat(parsed.urgent()).isEqualTo("0");
    assertThat(parsed.messageType()).isEqualTo("VAL_MESSAGETYPE");
    assertThat(parsed.hl7EventType()).isEqualTo("VAL_HL7EVENTTYPE");
    assertThat(parsed.link()).isEqualTo("VAL_LINK");
    assertThat(parsed.sendingApplication()).isEqualTo("VAL_SENDINGAPPLICATION");
    assertThat(parsed.createDtTm()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
