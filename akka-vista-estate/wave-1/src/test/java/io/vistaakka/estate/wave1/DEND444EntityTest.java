package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DEND444EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDEND444() {
    var testKit = EventSourcedTestKit.of("va-east-444", DEND444Entity::new);

    var typed = new DEND444Entity.PrimaryRecord("1001", "va-east", "220.5", "101", "VAL_DENTALPROVIDERNUMBER", "1", "VAL_NEWDENTALPROVIDERNUMBER", Map.of("station", "500"));
    var r1 = testKit.method(DEND444Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DEND444Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DEND444Entity::recordRpcCall)
        .invoke(new DEND444Entity.RpcCommand("DEND_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DEND");
    assertThat(state.packageIen()).isEqualTo(444);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DEND444Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-444", DEND444Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^VAL_DENTALPROVIDERNUMBER^1^VAL_NEWDENTALPROVIDERNUMBER");
    var r = testKit.method(DEND444Entity::ingestRawFileManNodes)
        .invoke(new DEND444Entity.RawFileManNodeCommand("220.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("101");
    assertThat(parsed.dentalProviderNumber()).isEqualTo("VAL_DENTALPROVIDERNUMBER");
    assertThat(parsed.status()).isEqualTo("1");
    assertThat(parsed.newDentalProviderNumber()).isEqualTo("VAL_NEWDENTALPROVIDERNUMBER");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-444", DEND444Entity::new);
    var res = testKit.method(DEND444Entity::upsertRecord)
        .invoke(new DEND444Entity.RecordEntry("220.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
