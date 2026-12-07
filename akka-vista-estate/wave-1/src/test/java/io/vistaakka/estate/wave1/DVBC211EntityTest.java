package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DVBC211EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDVBC211() {
    var testKit = EventSourcedTestKit.of("va-east-211", DVBC211Entity::new);

    var typed = new DVBC211Entity.PrimaryRecord("1001", "va-east", "396.6", "VAL_NAME", "VAL_PRINTNAME", "101", "VAL_REPORTINGPROGRAMNAME", "A", "VAL_AMIEWORKSHEET", Map.of("station", "500"));
    var r1 = testKit.method(DVBC211Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DVBC211Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DVBC211Entity::recordRpcCall)
        .invoke(new DVBC211Entity.RpcCommand("DVBC_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DVBC");
    assertThat(state.packageIen()).isEqualTo(211);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DVBC211Entity.FILE_SCHEMAS.size()).isEqualTo(5);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-211", DVBC211Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_PRINTNAME^101^VAL_REPORTINGPROGRAMNAME^A^^VAL_AMIEWORKSHEET");
    var r = testKit.method(DVBC211Entity::ingestRawFileManNodes)
        .invoke(new DVBC211Entity.RawFileManNodeCommand("396.6", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.printName()).isEqualTo("VAL_PRINTNAME");
    assertThat(parsed.bodySystem()).isEqualTo("101");
    assertThat(parsed.reportingProgramName()).isEqualTo("VAL_REPORTINGPROGRAMNAME");
    assertThat(parsed.status()).isEqualTo("A");
    assertThat(parsed.amieWorksheet()).isEqualTo("VAL_AMIEWORKSHEET");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-211", DVBC211Entity::new);
    var res = testKit.method(DVBC211Entity::upsertRecord)
        .invoke(new DVBC211Entity.RecordEntry("396.6", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
