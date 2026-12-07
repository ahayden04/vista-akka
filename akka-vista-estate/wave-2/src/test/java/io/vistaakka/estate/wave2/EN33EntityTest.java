package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class EN33EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForEN33() {
    var testKit = EventSourcedTestKit.of("va-east-33", EN33Entity::new);

    var typed = new EN33Entity.PrimaryRecord("1001", "va-east", "6912", "VAL_MFGDIV", "VAL_MFGSFULLLENGTHNAME", "VAL_DIVISION", 42.0, "VAL_STREET", "VAL_CITY", "VAL_STATE", "VAL_ZIP", "VAL_PHONE", Map.of("station", "500"));
    var r1 = testKit.method(EN33Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(EN33Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(EN33Entity::recordRpcCall)
        .invoke(new EN33Entity.RpcCommand("EN_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("EN");
    assertThat(state.packageIen()).isEqualTo(33);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(EN33Entity.FILE_SCHEMAS.size()).isEqualTo(44);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-33", EN33Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_MFGDIV^VAL_MFGSFULLLENGTHNAME^VAL_DIVISION");
    var r = testKit.method(EN33Entity::ingestRawFileManNodes)
        .invoke(new EN33Entity.RawFileManNodeCommand("6912", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.mfgDiv()).isEqualTo("VAL_MFGDIV");
    assertThat(parsed.mfgSFullLengthName()).isEqualTo("VAL_MFGSFULLLENGTHNAME");
    assertThat(parsed.division()).isEqualTo("VAL_DIVISION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-33", EN33Entity::new);
    var res = testKit.method(EN33Entity::upsertRecord)
        .invoke(new EN33Entity.RecordEntry("6912", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
