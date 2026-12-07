package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GECQ202EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGECQ202() {
    var testKit = EventSourcedTestKit.of("va-east-202", GECQ202Entity::new);

    var typed = new GECQ202Entity.PrimaryRecord("1001", "va-east", "2101.2", "VAL_NAME", "VAL_GENERALPURPOSE", "VAL_EDITTEMPLATE", "101", "Y", Map.of("station", "500"));
    var r1 = testKit.method(GECQ202Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GECQ202Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GECQ202Entity::recordRpcCall)
        .invoke(new GECQ202Entity.RpcCommand("GECQ_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GECQ");
    assertThat(state.packageIen()).isEqualTo(202);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GECQ202Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-202", GECQ202Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_GENERALPURPOSE^VAL_EDITTEMPLATE^101^Y");
    var r = testKit.method(GECQ202Entity::ingestRawFileManNodes)
        .invoke(new GECQ202Entity.RawFileManNodeCommand("2101.2", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.generalPurpose()).isEqualTo("VAL_GENERALPURPOSE");
    assertThat(parsed.editTemplate()).isEqualTo("VAL_EDITTEMPLATE");
    assertThat(parsed.batchType()).isEqualTo("101");
    assertThat(parsed.activeCodeSheet()).isEqualTo("Y");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-202", GECQ202Entity::new);
    var res = testKit.method(GECQ202Entity::upsertRecord)
        .invoke(new GECQ202Entity.RecordEntry("2101.2", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
