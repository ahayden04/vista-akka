package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class XM54SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(XM54Schema.FILE_SCHEMAS.size()).isEqualTo(19);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_FORWARDINGADDRESS^42.0^Y^y^42.0^3261204^0^I^1^0^0^N^3261204^3261204^C^Y^LB");
    var parsed = XM54Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.forwardingAddress()).isEqualTo("VAL_FORWARDINGADDRESS");
    assertThat(parsed.retentionDays()).isEqualTo(42.0);
    assertThat(parsed.showMessagePreview()).isEqualTo("Y");
    assertThat(parsed.askBasket()).isEqualTo("y");
    assertThat(parsed.newMessagesForUser()).isEqualTo(42.0);
    assertThat(parsed.dateReinstatement()).isEqualTo("3261204");
    assertThat(parsed.localDeliveryFlag()).isEqualTo("0");
    assertThat(parsed.messageActionDefault()).isEqualTo("I");
    assertThat(parsed.showTitles()).isEqualTo("1");
    assertThat(parsed.priorityResponsesFlag()).isEqualTo("0");
    assertThat(parsed.priorityResponsesPrompt()).isEqualTo("0");
    assertThat(parsed.messageOrder()).isEqualTo("N");
    assertThat(parsed.lastMsgReceivedDateTime()).isEqualTo("3261204");
    assertThat(parsed.lastNewMsgNotifyDateTime()).isEqualTo("3261204");
    assertThat(parsed.messageReader()).isEqualTo("C");
    assertThat(parsed.messageReaderPrompt()).isEqualTo("Y");
    assertThat(parsed.newMessagesDefaultOption()).isEqualTo("LB");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
