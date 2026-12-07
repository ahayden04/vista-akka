package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PSOD188EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPSOD188() {
    var testKit = EventSourcedTestKit.of("va-east-188", PSOD188Entity::new);

    var typed = new PSOD188Entity.PrimaryRecord("1001", "va-east", "50.0732", "VAL_TEXT", "1", 42.0, 42.0, 42.0, 42.0, "0", Map.of("station", "500"));
    var r1 = testKit.method(PSOD188Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PSOD188Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PSOD188Entity::recordRpcCall)
        .invoke(new PSOD188Entity.RpcCommand("PSOD_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PSOD");
    assertThat(state.packageIen()).isEqualTo(188);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PSOD188Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-188", PSOD188Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_TEXT^1^42.0^42.0^42.0^42.0^0");
    var r = testKit.method(PSOD188Entity::ingestRawFileManNodes)
        .invoke(new PSOD188Entity.RawFileManNodeCommand("50.0732", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.text()).isEqualTo("VAL_TEXT");
    assertThat(parsed.typeOfAnswerRequired()).isEqualTo("1");
    assertThat(parsed.lowerLimitForNumerics()).isEqualTo(42.0);
    assertThat(parsed.upperLimitForNumerics()).isEqualTo(42.0);
    assertThat(parsed.fractionalDigits()).isEqualTo(42.0);
    assertThat(parsed.freeTextLength()).isEqualTo(42.0);
    assertThat(parsed.locked()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-188", PSOD188Entity::new);
    var res = testKit.method(PSOD188Entity::upsertRecord)
        .invoke(new PSOD188Entity.RecordEntry("50.0732", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
