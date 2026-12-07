package io.vistaakka.estate.wave1;

import static org.assertj.core.api.Assertions.assertThat;

import akka.javasdk.testkit.EventSourcedTestKit;
import java.util.Map;
import org.junit.jupiter.api.Test;

class GMRS415EntityTest {

  @Test
  void persistsTypedDDPrimaryRecordAndTracksRpcParityForGMRS415() {
    var testKit = EventSourcedTestKit.of("va-east-415", GMRS415Entity::new);

    var typed = new GMRS415Entity.PrimaryRecord("1001", "va-east", "123.5", "VAL_SERVICENAME", "1", "VAL_DISABLEMESSAGE", "101", "101", "1", "1", "1", "O", "F", "0", "0", "0", "101", "VAL_PRINTNAME", "VAL_INTERNALNAME", "VAL_ENTRYACTION", "101", Map.of("station", "500"));
    var r1 = testKit.method(GMRS415Entity::upsertPrimary).invoke(typed);
    assertThat(r1.isReply()).isTrue();
    assertThat(r1.getNextEventOfType(GMRS415Entity.Event.PrimaryRecordUpserted.class).record().ien()).isEqualTo("1001");

    var r2 = testKit.method(GMRS415Entity::recordRpcCall)
        .invoke(new GMRS415Entity.RpcCommand("GMRS_DEFAULT_RPC", "va-east", "0-DIFF-PARITY"));
    assertThat(r2.isReply()).isTrue();

    var state = testKit.getState();
    assertThat(state.packagePrefix()).isEqualTo("GMRS");
    assertThat(state.packageIen()).isEqualTo(415);
    assertThat(state.eventSeq()).isEqualTo(2L);
    assertThat(state.primaryRecords()).containsKey("va-east:1001");
    assertThat(state.executedRpcs()).hasSize(1);
    assertThat(GMRS415Entity.FILE_SCHEMAS.size()).isEqualTo(1);
  }

  @Test
  void ingestsRawFileManNodesUsingExactDDPiecePositions() {
    var testKit = EventSourcedTestKit.of("va-east-raw-415", GMRS415Entity::new);
    Map<String, String> rawNodes = Map.of("0", "VAL_SERVICENAME^1^VAL_DISABLEMESSAGE^101^101^1^1^1");
    var r = testKit.method(GMRS415Entity::ingestRawFileManNodes)
        .invoke(new GMRS415Entity.RawFileManNodeCommand("123.5", "2002", "va-east", rawNodes));
    assertThat(r.isReply()).isTrue();
    var parsed = testKit.getState().primaryRecords().get("va-east:2002");
    assertThat(parsed).isNotNull();
    assertThat(parsed.serviceName()).isEqualTo("VAL_SERVICENAME");
    assertThat(parsed.serviceUsage()).isEqualTo("1");
    assertThat(parsed.disableMessage()).isEqualTo("VAL_DISABLEMESSAGE");
    assertThat(parsed.specialUpdatesIndividual()).isEqualTo("101");
    assertThat(parsed.creator()).isEqualTo("101");
    assertThat(parsed.unrestrictedAccess()).isEqualTo("1");
    assertThat(parsed.processParentsForUpdates()).isEqualTo("1");
    assertThat(parsed.processParentsForNotifs()).isEqualTo("1");
    assertThat(parsed.toFileManNodes()).isNotNull();
  }

  @Test
  void rejectsMissingFileManIen() {
    var testKit = EventSourcedTestKit.of("va-east-neg-415", GMRS415Entity::new);
    var res = testKit.method(GMRS415Entity::upsertRecord)
        .invoke(new GMRS415Entity.RecordEntry("123.5", "", "va-east", Map.of()));
    assertThat(res.isError()).isTrue();
  }
}
