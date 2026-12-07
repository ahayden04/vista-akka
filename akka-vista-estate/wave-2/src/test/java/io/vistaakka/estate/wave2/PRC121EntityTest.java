package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class PRC121EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForPRC121() {
    var testKit = EventSourcedTestKit.of("va-east-121", PRC121Entity::new);

    var typed = new PRC121Entity.PrimaryRecord("1001", "va-east", "420.18", "101", "101", "101", "Y", Map.of("station", "500"));
    var r1 = testKit.method(PRC121Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(PRC121Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(PRC121Entity::recordRpcCall)
        .invoke(new PRC121Entity.RpcCommand("PRCHL LIST", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("PRC");
    assertThat(state.packageIen()).isEqualTo(121);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(PRC121Entity.FILE_SCHEMAS.size()).isEqualTo(121);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-121", PRC121Entity::new);
    Map<String, String> rawNodes = Map.of("0", "101^101^101^Y");
    var r = testKit.method(PRC121Entity::ingestRawFileManNodes)
        .invoke(new PRC121Entity.RawFileManNodeCommand("420.18", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.fund()).isEqualTo("101");
    assertThat(parsed.documentType()).isEqualTo("101");
    assertThat(parsed.dataElement()).isEqualTo("101");
    assertThat(parsed.dataRequired()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-121", PRC121Entity::new);
    var res = testKit.method(PRC121Entity::upsertRecord)
        .invoke(new PRC121Entity.RecordEntry("420.18", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
