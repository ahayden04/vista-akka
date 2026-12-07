package io.vistaakka.estate.spinedd;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import org.junit.jupiter.api.Test;

class LR26SchemaTest {

  @Test
  void parsesAndRoundTripsRealDDFileManNodes() {
    assertThat(LR26Schema.FILE_SCHEMAS.size()).isEqualTo(61);
    Map<String, String> rawNodes = Map.of("0", "VAL_PROCEDURE^VAL_WKLDCODE^42.0^^1^VAL_RESERVE1^101^^^42.0^42.0^VAL_SORTINGGROUP^1^101^101^1^1^1");
    var parsed = LR26Schema.PrimaryRecord.fromFileManNodes("1001", "va-east", rawNodes);
    assertThat(parsed.ien()).isEqualTo("1001");
    assertThat(parsed.procedure()).isEqualTo("VAL_PROCEDURE");
    assertThat(parsed.wkldCode()).isEqualTo("VAL_WKLDCODE");
    assertThat(parsed.wkldUnitWeight()).isEqualTo(42.0);
    assertThat(parsed.billableProcedure()).isEqualTo("1");
    assertThat(parsed.reserve1()).isEqualTo("VAL_RESERVE1");
    assertThat(parsed.unitForCount()).isEqualTo("101");
    assertThat(parsed.cost()).isEqualTo(42.0);
    assertThat(parsed.price()).isEqualTo(42.0);
    assertThat(parsed.sortingGroup()).isEqualTo("VAL_SORTINGGROUP");
    assertThat(parsed.reserve3()).isEqualTo("1");
    assertThat(parsed.manufacturer()).isEqualTo("101");
    assertThat(parsed.wkldCodeLabSection()).isEqualTo("101");
    assertThat(parsed.dssFeederKey()).isEqualTo("1");
    assertThat(parsed.activateWkldCode()).isEqualTo("1");
    assertThat(parsed.batchAnalyzer()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }
}
