package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class VIAA579EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForVIAA579() {
    var testKit = EventSourcedTestKit.of("va-east-579", VIAA579Entity::new);

    var typed = new VIAA579Entity.PrimaryRecord("1001", "va-east", "6930", "VAL_SITEID", "101", "VAL_FM2", "3261204", Map.of("station", "500"));
    var r1 = testKit.method(VIAA579Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(VIAA579Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(VIAA579Entity::recordRpcCall)
        .invoke(new VIAA579Entity.RpcCommand("VIAA GET ITEM MASTER UPDATE", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("VIAA");
    assertThat(state.packageIen()).isEqualTo(579);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(VIAA579Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-579", VIAA579Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SITEID^101^VAL_FM2^3261204");
    var r = testKit.method(VIAA579Entity::ingestRawFileManNodes)
        .invoke(new VIAA579Entity.RawFileManNodeCommand("6930", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.siteId()).isEqualTo("VAL_SITEID");
    assertThat(parsed.fileId()).isEqualTo("101");
    assertThat(parsed.fm2()).isEqualTo("VAL_FM2");
    assertThat(parsed.createDate()).isEqualTo("3261204");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-579", VIAA579Entity::new);
    var res = testKit.method(VIAA579Entity::upsertRecord)
        .invoke(new VIAA579Entity.RecordEntry("6930", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
