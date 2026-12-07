package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class ECT189EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForECT189() {
    var testKit = EventSourcedTestKit.of("va-east-189", ECT189Entity::new);

    var typed = new ECT189Entity.PrimaryRecord("1001", "va-east", "49", "VAL_NAME", "VAL_ABBREVIATION", "101", "101", "101", "VAL_LOCATION", "VAL_MAILSYMBOL", "C", "VAL_MISCOSTINGCODE", "VAL_COSTCENTER", "A", "Y", "101", "101", Map.of("station", "500"));
    var r1 = testKit.method(ECT189Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(ECT189Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(ECT189Entity::recordRpcCall)
        .invoke(new ECT189Entity.RpcCommand("ECT_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("ECT");
    assertThat(state.packageIen()).isEqualTo(189);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(ECT189Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-189", ECT189Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^101^101^101^^VAL_LOCATION^VAL_MAILSYMBOL^C");
    var r = testKit.method(ECT189Entity::ingestRawFileManNodes)
        .invoke(new ECT189Entity.RawFileManNodeCommand("49", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.chief()).isEqualTo("101");
    assertThat(parsed.parentService()).isEqualTo("101");
    assertThat(parsed.asstChief()).isEqualTo("101");
    assertThat(parsed.location()).isEqualTo("VAL_LOCATION");
    assertThat(parsed.mailSymbol()).isEqualTo("VAL_MAILSYMBOL");
    assertThat(parsed.typeOfService()).isEqualTo("C");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-189", ECT189Entity::new);
    var res = testKit.method(ECT189Entity::upsertRecord)
        .invoke(new ECT189Entity.RecordEntry("49", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
