package io.vistaakka.estate.wave2;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DGPW464EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDGPW464() {
    var testKit = EventSourcedTestKit.of("va-east-464", DGPW464Entity::new);

    var typed = new DGPW464Entity.PrimaryRecord("1001", "va-east", "42", "VAL_NAME", "VAL_BEDSECTION", "M", "Y", "1", 42.0, 42.0, "101", "101", "1", "VAL_PRIMARYLOCATION", "1", "1", "101", 42.0, "VAL_GLHEADER", Map.of("station", "500"));
    var r1 = testKit.method(DGPW464Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DGPW464Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DGPW464Entity::recordRpcCall)
        .invoke(new DGPW464Entity.RpcCommand("DGPW_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DGPW");
    assertThat(state.packageIen()).isEqualTo(464);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DGPW464Entity.FILE_SCHEMAS.size()).isEqualTo(4);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-464", DGPW464Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_BEDSECTION^M^Y^^^1^^42.0^42.0^101^101^^1^VAL_PRIMARYLOCATION^1^1");
    var r = testKit.method(DGPW464Entity::ingestRawFileManNodes)
        .invoke(new DGPW464Entity.RawFileManNodeCommand("42", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.bedsection()).isEqualTo("VAL_BEDSECTION");
    assertThat(parsed.service()).isEqualTo("M");
    assertThat(parsed.printWardOnWristband()).isEqualTo("Y");
    assertThat(parsed.nserv()).isEqualTo("1");
    assertThat(parsed.fyTarget()).isEqualTo(42.0);
    assertThat(parsed.terminal()).isEqualTo(42.0);
    assertThat(parsed.division()).isEqualTo("101");
    assertThat(parsed.specialty()).isEqualTo("101");
    assertThat(parsed.seriouslyIll()).isEqualTo("1");
    assertThat(parsed.primaryLocation()).isEqualTo("VAL_PRIMARYLOCATION");
    assertThat(parsed.raiMdsWard()).isEqualTo("1");
    assertThat(parsed.intermediateMedicineLtc()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-464", DGPW464Entity::new);
    var res = testKit.method(DGPW464Entity::upsertRecord)
        .invoke(new DGPW464Entity.RecordEntry("42", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
