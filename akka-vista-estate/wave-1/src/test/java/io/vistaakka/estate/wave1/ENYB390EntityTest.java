package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ENYB390EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForENYB390() {
    var testKit = EventSourcedTestKit.of("va-east-390", ENYB390Entity::new);

    var typed = new ENYB390Entity.PrimaryRecord("1001", "va-east", "6916", "VAL_VAMC", 42.0, "VAL_VAMCADDRESS", 42.0, "VAL_PCYCLE", "VAL_CCYCLE", "VAL_GCYCLE", 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, 42.0, Map.of("station", "500"));
    var r1 = testKit.method(ENYB390Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ENYB390Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ENYB390Entity::recordRpcCall)
        .invoke(new ENYB390Entity.RpcCommand("ENYB_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ENYB");
    assertThat(state.packageIen()).isEqualTo(390);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ENYB390Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-390", ENYB390Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_VAMC^42.0^VAL_VAMCADDRESS^42.0");
    var r = testKit.method(ENYB390Entity::ingestRawFileManNodes)
        .invoke(new ENYB390Entity.RawFileManNodeCommand("6916", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.vamc()).isEqualTo("VAL_VAMC");
    assertThat(parsed.hospcode()).isEqualTo(42.0);
    assertThat(parsed.vamcAddress()).isEqualTo("VAL_VAMCADDRESS");
    assertThat(parsed.fyearrpt()).isEqualTo(42.0);
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-390", ENYB390Entity::new);
    var res = testKit.method(ENYB390Entity::upsertRecord)
        .invoke(new ENYB390Entity.RecordEntry("6916", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
