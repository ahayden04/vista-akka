package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class DIPK185EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForDIPK185() {
    var testKit = EventSourcedTestKit.of("va-east-185", DIPK185Entity::new);

    var typed = new DIPK185Entity.PrimaryRecord("1001", "va-east", "9.4", "VAL_NAME", "VAL_PREFIX", "VAL_SHORTDESCRIPTION", "VAL_DEVELOPERPERSONSITE", 42.0, 42.0, "VAL_DEVELOPMENTISC", "I", "VAL_CURRENTVERSION", "VAL_ENVIRONMENTCHECKROUTINE", "3261204", "VAL_POSTINITIALIZATIONROUTINE", "3261204", "VAL_PREINITAFTERUSERCOMMIT", "3261204", "101", Map.of("station", "500"));
    var r1 = testKit.method(DIPK185Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(DIPK185Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(DIPK185Entity::recordRpcCall)
        .invoke(new DIPK185Entity.RpcCommand("DIPK_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("DIPK");
    assertThat(state.packageIen()).isEqualTo(185);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(DIPK185Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-185", DIPK185Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_NAME^VAL_PREFIX^VAL_SHORTDESCRIPTION");
    var r = testKit.method(DIPK185Entity::ingestRawFileManNodes)
        .invoke(new DIPK185Entity.RawFileManNodeCommand("9.4", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.name()).isEqualTo("VAL_NAME");
    assertThat(parsed.prefix()).isEqualTo("VAL_PREFIX");
    assertThat(parsed.shortDescription()).isEqualTo("VAL_SHORTDESCRIPTION");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-185", DIPK185Entity::new);
    var res = testKit.method(DIPK185Entity::upsertRecord)
        .invoke(new DIPK185Entity.RecordEntry("9.4", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
