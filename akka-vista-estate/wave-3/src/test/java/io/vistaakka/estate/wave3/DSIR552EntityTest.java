package io.vistaakka.estate.wave3;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DSIR552EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDSIR552() {
    var testKit = EventSourcedTestKit.of("va-east-552", DSIR552Entity::new);

    var typed = new DSIR552Entity.PrimaryRecord("1001", "va-east", "19620.87", "VAL_FIELDNAME", "Y", "Y", "Y", "Y", 42.0, "Y", "VAL_SOURCEGLOBAL", "VAL_SOURCEFIELD", "VAL_FIELDINDEX", Map.of("station", "500"));
    var r1 = testKit.method(DSIR552Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DSIR552Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DSIR552Entity::recordRpcCall)
        .invoke(new DSIR552Entity.RpcCommand("DSIR GET STATUS CODES", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DSIR");
    assertThat(state.packageIen()).isEqualTo(552);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DSIR552Entity.FILE_SCHEMAS.size()).isEqualTo(28);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-552", DSIR552Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_FIELDNAME");
    var r = testKit.method(DSIR552Entity::ingestRawFileManNodes)
        .invoke(new DSIR552Entity.RawFileManNodeCommand("19620.87", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.fieldName()).isEqualTo("VAL_FIELDNAME");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-552", DSIR552Entity::new);
    var res = testKit.method(DSIR552Entity::upsertRecord)
        .invoke(new DSIR552Entity.RecordEntry("19620.87", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
