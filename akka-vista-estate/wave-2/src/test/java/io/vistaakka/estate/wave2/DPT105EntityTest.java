package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DPT105EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDPT105() {
    var testKit = EventSourcedTestKit.of("va-east-105", DPT105Entity::new);

    var typed = new DPT105Entity.PrimaryRecord("1001", "va-east", "5", "VAL_NAME", "VAL_ABBREVIATION", "VAL_VASTATECODE", "VAL_CAPITAL", "1", "0", 42.0, Map.of("station", "500"));
    var r1 = testKit.method(DPT105Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DPT105Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DPT105Entity::recordRpcCall)
        .invoke(new DPT105Entity.RpcCommand("DG CHK BS5 XREF Y/N", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DPT");
    assertThat(state.packageIen()).isEqualTo(105);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DPT105Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-105", DPT105Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_ABBREVIATION^VAL_VASTATECODE^VAL_CAPITAL^1^0");
    var r = testKit.method(DPT105Entity::ingestRawFileManNodes)
        .invoke(new DPT105Entity.RawFileManNodeCommand("5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.abbreviation()).isEqualTo("VAL_ABBREVIATION");
    assertThat(parsed.vaStateCode()).isEqualTo("VAL_VASTATECODE");
    assertThat(parsed.capital()).isEqualTo("VAL_CAPITAL");
    assertThat(parsed.aacRecognized()).isEqualTo("1");
    assertThat(parsed.usStateOrPossession()).isEqualTo("0");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-105", DPT105Entity::new);
    var res = testKit.method(DPT105Entity::upsertRecord)
        .invoke(new DPT105Entity.RecordEntry("5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
