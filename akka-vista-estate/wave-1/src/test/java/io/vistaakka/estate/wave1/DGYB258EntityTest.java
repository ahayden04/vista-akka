package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGYB258EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGYB258() {
    var testKit = EventSourcedTestKit.of("va-east-258", DGYB258Entity::new);

    var typed = new DGYB258Entity.PrimaryRecord("1001", "va-east", "42.4", "VAL_NAME", "VAL_PRINTNAME", "M", "1", "101", 42.0, "VAL_PTFCODE", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DGYB258Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGYB258Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGYB258Entity::recordRpcCall)
        .invoke(new DGYB258Entity.RpcCommand("DGYB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGYB");
    assertThat(state.packageIen()).isEqualTo(258);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGYB258Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-258", DGYB258Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_PRINTNAME^M^1^101^42.0^VAL_PTFCODE");
    var r = testKit.method(DGYB258Entity::ingestRawFileManNodes)
        .invoke(new DGYB258Entity.RawFileManNodeCommand("42.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.printName()).isEqualTo("VAL_PRINTNAME");
    assertThat(parsed.service()).isEqualTo("M");
    assertThat(parsed.askPsychiatricQuestions()).isEqualTo("1");
    assertThat(parsed.billingRateBedsection()).isEqualTo("101");
    assertThat(parsed.mpcrAccount()).isEqualTo(42.0);
    assertThat(parsed.ptfCode()).isEqualTo("VAL_PTFCODE");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-258", DGYB258Entity::new);
    var res = testKit.method(DGYB258Entity::upsertRecord)
        .invoke(new DGYB258Entity.RecordEntry("42.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
