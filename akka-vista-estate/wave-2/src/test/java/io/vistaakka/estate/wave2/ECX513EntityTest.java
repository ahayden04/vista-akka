package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ECX513EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForECX513() {
    var testKit = EventSourcedTestKit.of("va-east-513", ECX513Entity::new);

    var typed = new ECX513Entity.PrimaryRecord("1001", "va-east", "728.441", "VAL_CODE", "VAL_SHORTDESCRIPTION", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(ECX513Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ECX513Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ECX513Entity::recordRpcCall)
        .invoke(new ECX513Entity.RpcCommand("ECX_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ECX");
    assertThat(state.packageIen()).isEqualTo(513);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ECX513Entity.FILE_SCHEMAS.size()).isEqualTo(37);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-513", ECX513Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_CODE^VAL_SHORTDESCRIPTION");
    var r = testKit.method(ECX513Entity::ingestRawFileManNodes)
        .invoke(new ECX513Entity.RawFileManNodeCommand("728.441", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.code()).isEqualTo("VAL_CODE");
    assertThat(parsed.shortDescription()).isEqualTo("VAL_SHORTDESCRIPTION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-513", ECX513Entity::new);
    var res = testKit.method(ECX513Entity::upsertRecord)
        .invoke(new ECX513Entity.RecordEntry("728.441", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
