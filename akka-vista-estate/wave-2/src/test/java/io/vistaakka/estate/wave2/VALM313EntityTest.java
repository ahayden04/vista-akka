package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VALM313EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVALM313() {
    var testKit = EventSourcedTestKit.of("va-east-313", VALM313Entity::new);

    var typed = new VALM313Entity.PrimaryRecord("1001", "va-east", "409.61", "VAL_NAME", "1", 42.0, 42.0, 42.0, 42.0, "0", "0", "VAL_ENTITYNAME", "VAL_PROTOCOLMENU", "VAL_SCREENTITLE", 42.0, 42.0, "0", "VAL_PRINTLISTPROTOCOL", "VAL_HIDDENACTIONMENU", "VAL_HEADERCODE", "VAL_EXPANDCODE", Map.of("station", "500"));
    var r1 = testKit.method(VALM313Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VALM313Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VALM313Entity::recordRpcCall)
        .invoke(new VALM313Entity.RpcCommand("VALM_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VALM");
    assertThat(state.packageIen()).isEqualTo(313);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VALM313Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-313", VALM313Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^1^42.0^42.0^42.0^42.0^0^0^VAL_ENTITYNAME^VAL_PROTOCOLMENU^VAL_SCREENTITLE^42.0^42.0^0");
    var r = testKit.method(VALM313Entity::ingestRawFileManNodes)
        .invoke(new VALM313Entity.RawFileManNodeCommand("409.61", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.typeOfList()).isEqualTo("1");
    assertThat(parsed.leftMargin()).isEqualTo(42.0);
    assertThat(parsed.rightMargin()).isEqualTo(42.0);
    assertThat(parsed.topMargin()).isEqualTo(42.0);
    assertThat(parsed.bottomMargin()).isEqualTo(42.0);
    assertThat(parsed.okToTransport()).isEqualTo("0");
    assertThat(parsed.useCursorControl()).isEqualTo("0");
    assertThat(parsed.entityName()).isEqualTo("VAL_ENTITYNAME");
    assertThat(parsed.protocolMenu()).isEqualTo("VAL_PROTOCOLMENU");
    assertThat(parsed.screenTitle()).isEqualTo("VAL_SCREENTITLE");
    assertThat(parsed.allowableNumberOfActions()).isEqualTo(42.0);
    assertThat(parsed.dateRangeLimit()).isEqualTo(42.0);
    assertThat(parsed.automaticDefaults()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-313", VALM313Entity::new);
    var res = testKit.method(VALM313Entity::upsertRecord)
        .invoke(new VALM313Entity.RecordEntry("409.61", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
