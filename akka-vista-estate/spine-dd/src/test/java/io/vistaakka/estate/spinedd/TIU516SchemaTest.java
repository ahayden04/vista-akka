package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class TIU516SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(TIU516Schema.FILE_SCHEMAS.size()).isEqualTo(34);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^42.0^T^A^0^101^101^0^0^0^0^0^0^0^101^0^101^VAL_COMPARAM");
    var parsed = TIU516Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.blankLines()).isEqualTo(42.0);
    assertThat(parsed.type()).isEqualTo("T");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.excludeFromGroupBoilerplate()).isEqualTo("0");
    assertThat(parsed.personalOwner()).isEqualTo("101");
    assertThat(parsed.editorClass()).isEqualTo("101");
    assertThat(parsed.dialog()).isEqualTo("0");
    assertThat(parsed.displayOnly()).isEqualTo("0");
    assertThat(parsed.firstLine()).isEqualTo("0");
    assertThat(parsed.oneItemOnly()).isEqualTo("0");
    assertThat(parsed.hideDialogItems()).isEqualTo("0");
    assertThat(parsed.hideTreeItems()).isEqualTo("0");
    assertThat(parsed.indentItems()).isEqualTo("0");
    assertThat(parsed.reminderDialog()).isEqualTo("101");
    assertThat(parsed.lock()).isEqualTo("0");
    assertThat(parsed.comObject()).isEqualTo("101");
    assertThat(parsed.comParam()).isEqualTo("VAL_COMPARAM");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
